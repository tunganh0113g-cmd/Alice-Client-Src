package com.nnpg.aliceclient.modules.autobuild;

import com.nnpg.aliceclient.access.b.gP;
import com.nnpg.aliceclient.access.b.gn;
import com.nnpg.aliceclient.access.b.nY;
import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
public final class FluidWork {
   private static volatile boolean active;
   private static volatile boolean preferIce = true;
   private static volatile boolean waterEvaporates;
   private static volatile boolean iceUnobtainable;
   private static volatile boolean bucketUnobtainable;
   public static final int MAX_ICE_PER_CELL = 3;
   private static final Map<BlockPos, Integer> iceSent = new ConcurrentHashMap<>();
   public static final long ICE_SETTLE_NANOS = 750000000L;
   private static final Map<BlockPos, Long> icePlacedAt = new ConcurrentHashMap<>();
   public static final int ICE_MELT_REACH = 4;
   public static final int POUR_FROM_ABOVE_BLOCKS = 1;
   private static final FluidWork.Step[] STEPS = FluidWork.Step.values();
private FluidWork() {
   }

   public static boolean setSupplyShortage(boolean var0, boolean var1) {
      boolean var2 = iceUnobtainable != var0 || bucketUnobtainable != var1;
      iceUnobtainable = var0;
      bucketUnobtainable = var1;
      return var2;
   }

   public static boolean iceUnobtainable() {
      return iceUnobtainable;
   }

   public static boolean bucketUnobtainable() {
      return bucketUnobtainable;
   }

   public static void noteIcePlaced(BlockPos var0) {
      if (var0 != null) {
         BlockPos var1 = var0.toImmutable();
         iceSent.merge(var1, 1, Integer::sum);
         icePlacedAt.put(var1, System.nanoTime());
      }
   }

   public static boolean iceSettling(BlockPos var0) {
      Long var1 = var0 == null ? null : icePlacedAt.get(var0);
      if (var1 == null) {
         return false;
      }

      if (System.nanoTime() - var1 < 750000000L) {
         return true;
      }

      icePlacedAt.remove(var0, var1);
      return false;
   }

   public static boolean iceBudgetLeft(BlockPos var0) {
      return var0 == null || iceSent.getOrDefault(var0, 0) < 3;
   }

   public static boolean flowingFluid(BlockState var0) {
      return var0 != null && (var0.isOf(Blocks.WATER) || var0.isOf(Blocks.LAVA)) && !var0.getFluidState().isStill();
   }

   public static boolean active() {
      return active;
   }

   public static boolean preferIce() {
      return preferIce;
   }

   public static boolean configure(boolean var0, boolean var1, boolean var2) {
      preferIce = var1;
      boolean var3 = active != var0 || var0 && waterEvaporates != var2;
      waterEvaporates = var2;
      if (!var3) {
         return false;
      }

      active = var0;
      setSupplyShortage(false, false);
      iceSent.clear();
      icePlacedAt.clear();
      nY.e(var0 ? FluidWork::overlay : null);
      gP.a(var0 ? FluidWork::refusesTool : null);
      return true;
   }

   private static SchematicWork overlay(BlockState var0, BlockState var1, SchematicWork var2) {
      if (!flowingFluid(var0) || var1 == null || !var1.isReplaceable() && var1.getBlock() != var0.getBlock()) {
         FluidWork.Kind var3 = activeKind(var0);
         return var3 == FluidWork.Kind.NONE ? var2 : classify(var3, found(var3, var0, var1, var2), var2);
      } else {
         return SchematicWork.COMPLETE;
      }
   }

   public static FluidWork.Step plan(FluidWork.Kind var0, FluidWork.Found var1, boolean var2, boolean var3, boolean var4, FluidWork.Carry var5) {
      return plan(var0, var1, var2, var3, var4, var5, true);
   }

   public static FluidWork.Step plan(FluidWork.Kind var0, FluidWork.Found var1, boolean var2, boolean var3, boolean var4, FluidWork.Carry var5, boolean var6) {
      return var0 != null && var0 != FluidWork.Kind.NONE && var1 != null && var5 != null
         ? step(gn.d(var0.ordinal(), var1.ordinal(), var2, var3, var4, var5.ice(), var5.waterBucket(), var5.lavaBucket(), var5.block(), var6))
         : FluidWork.Step.DONE;
   }

   public static boolean placementStep(FluidWork.Step var0) {
      return var0 != null && gn.f(var0.ordinal());
   }

   public static boolean actionable(FluidWork.Step var0) {
      return var0 != null && gn.g(var0.ordinal());
   }

   public static boolean opensWater(FluidWork.Step var0) {
      return var0 != null && gn.h(var0.ordinal());
   }

   public static boolean spreadsFluid(FluidWork.Step var0) {
      return var0 != null && gn.i(var0.ordinal());
   }

   public static FluidWork.Step contained(FluidWork.Step var0, boolean var1) {
      return var0 == null ? null : step(gn.m(var0.ordinal(), var1));
   }

   public static boolean needsContainment(FluidWork.Step var0) {
      return var0 != null && gn.j(var0.ordinal());
   }

   public static FluidWork.Step planContained(
      FluidWork.Kind var0, FluidWork.Found var1, boolean var2, boolean var3, boolean var4, FluidWork.Carry var5, boolean var6, BooleanSupplier var7
   ) {
      if (var0 != null && var1 != null && var5 != null) {
         FluidWork.Step var8 = plan(var0, var1, var2, var3, var4, var5, var6);
         FluidWork.Step var9 = var8 == FluidWork.Step.NEED_ITEMS
            ? plan(var0, var1, var2, var3, var4, new FluidWork.Carry(true, true, true, var5.block()), var6)
            : var8;
         if (!needsContainment(var9)) {
            return var8;
         } else {
            return var7.getAsBoolean() ? FluidWork.Step.CONTAIN : var8;
         }
      } else {
         return FluidWork.Step.DONE;
      }
   }

   public static boolean meltsIce(BlockPos var0, BlockPos var1) {
      return var1 != null && meltsIce(var0, var1.getX(), var1.getY(), var1.getZ());
   }

   public static boolean meltsIce(BlockPos var0, int var1, int var2, int var3) {
      return var0 == null ? false : gn.n(var0.getX(), var0.getY(), var0.getZ(), var1, var2, var3);
   }

   public static FluidWork.Step keptFromWater(FluidWork.Step var0, boolean var1) {
      return var0 == null ? null : step(gn.o(var0.ordinal(), var1));
   }

   public static boolean containmentGap(boolean var0, boolean var1, boolean var2) {
      return gn.p(var0, var1, var2);
   }

   public static boolean fluidObtainable(boolean var0, boolean var1, boolean var2) {
      return gn.q(var0, var1, var2);
   }

   public static FluidWork.Supply demandChoice(boolean var0, boolean var1, boolean var2, boolean var3) {
      return gn.r(var0, var1, var2, var3) == 0 ? FluidWork.Supply.ICE : FluidWork.Supply.WATER_BUCKET;
   }

   public static boolean holdsWater(BlockState var0) {
      return var0 != null && !var0.isAir() && !var0.isOf(Blocks.WATER) && !var0.isOf(Blocks.LAVA) && !var0.isOf(Blocks.STRUCTURE_VOID)
         ? var0.contains(Properties.WATERLOGGED) || var0.blocksMovement()
         : false;
   }

   public static FluidWork.Kind kind(BlockState var0) {
      if (var0 == null || var0.isAir()) {
         return FluidWork.Kind.NONE;
      } else if (var0.isOf(Blocks.WATER)) {
         return var0.getFluidState().isStill() ? FluidWork.Kind.WATER : FluidWork.Kind.NONE;
      } else if (var0.isOf(Blocks.LAVA)) {
         return var0.getFluidState().isStill() ? FluidWork.Kind.LAVA : FluidWork.Kind.NONE;
      } else if (var0.contains(Properties.WATERLOGGED)) {
         return var0.get(Properties.WATERLOGGED) ? FluidWork.Kind.WATERLOGGED : FluidWork.Kind.NONE;
      } else {
         return !var0.isOf(Blocks.BUBBLE_COLUMN) && var0.getFluidState().isStill() && var0.getFluidState().getFluid() == Fluids.WATER
            ? FluidWork.Kind.SUBMERGED
            : FluidWork.Kind.NONE;
      }
   }

   public static boolean refillsWhenCleared(BlockState var0) {
      return var0 != null && var0.isOf(Blocks.BUBBLE_COLUMN);
   }

   public static boolean poursFromAbove(FluidWork.Kind var0) {
      return var0 == FluidWork.Kind.LAVA;
   }

   public static boolean poursFromAbove(BlockState var0) {
      return poursFromAbove(activeKind(var0));
   }

   public static boolean poursFromFeet(FluidWork.Kind var0, int var1, double var2) {
      return gn.t(var0 == null ? -1 : var0.ordinal(), var1, var2);
   }

   public static boolean poursFromFeet(BlockState var0, int var1, double var2) {
      return poursFromFeet(activeKind(var0), var1, var2);
   }

   public static FluidWork.Kind activeKind(BlockState var0) {
      if (!active) {
         return FluidWork.Kind.NONE;
      }

      FluidWork.Kind var1 = kind(var0);
      return !waterEvaporates || var1 != FluidWork.Kind.WATERLOGGED && var1 != FluidWork.Kind.SUBMERGED ? var1 : FluidWork.Kind.NONE;
   }

   public static FluidWork.Found found(FluidWork.Kind var0, BlockState var1, BlockState var2, SchematicWork var3) {
      if (var0 != null && var0 != FluidWork.Kind.NONE && var2 != null) {
         boolean var4 = var2.isOf(Blocks.WATER) && var2.getFluidState().isStill();
         switch (var0) {
            case WATER:
               if (var4) {
                  return FluidWork.Found.DONE;
               }

               if (var2.isOf(Blocks.ICE)) {
                  return FluidWork.Found.ICE;
               }

               return var2.isReplaceable() ? FluidWork.Found.OPEN : wrongBlock(var2);
            case LAVA:
               if (var2.isOf(Blocks.LAVA) && var2.getFluidState().isStill()) {
                  return FluidWork.Found.DONE;
               }

               return var2.isReplaceable() ? FluidWork.Found.OPEN : FluidWork.Found.WRONG;
            case WATERLOGGED:
               if (var3 == SchematicWork.COMPLETE) {
                  return var2.contains(Properties.WATERLOGGED) && var2.get(Properties.WATERLOGGED) ? FluidWork.Found.DONE : FluidWork.Found.DRY_MATCH;
               }
               break;
            case SUBMERGED:
               if (var3 == SchematicWork.COMPLETE) {
                  return FluidWork.Found.DONE;
               }
               break;
            default:
               return FluidWork.Found.DONE;
         }

         if (var3 != SchematicWork.PLACE && var3 != SchematicWork.BREAK_REPLACE) {
            return FluidWork.Found.WRONG;
         } else if (var4) {
            return FluidWork.Found.STILL_WATER;
         } else if (var2.isOf(Blocks.ICE)) {
            return FluidWork.Found.ICE;
         } else {
            return var2.isReplaceable() ? FluidWork.Found.OPEN : wrongBlock(var2);
         }
      } else {
         return FluidWork.Found.DONE;
      }
   }

   private static FluidWork.Found wrongBlock(BlockState var0) {
      return var0.getFluidState().isStill() && var0.getFluidState().getFluid() == Fluids.WATER ? FluidWork.Found.WRONG_WET : FluidWork.Found.WRONG;
   }

   public static SchematicWork classify(FluidWork.Kind var0, FluidWork.Found var1, SchematicWork var2) {
      if (var2 == null) {
         return null;
      } else if (var0 != null && var1 != null) {
         int var3 = gn.u(var0.ordinal(), var1.ordinal(), var2.ordinal());
         SchematicWork[] var4 = SchematicWork.values();
         return var3 >= 0 && var3 < var4.length ? var4[var3] : var2;
      } else {
         return var2;
      }
   }

   private static FluidWork.Step step(int var0) {
      return var0 >= 0 && var0 < STEPS.length ? STEPS[var0] : FluidWork.Step.DONE;
   }

   public static boolean evaporates(World var0, BlockPos var1) {
      try {
         return var0 != null
            && var1 != null
            && Boolean.TRUE.equals(var0.getEnvironmentAttributes().getAttributeValue(EnvironmentAttributes.WATER_EVAPORATES_GAMEPLAY, var1));
      } catch (RuntimeException var3) {
         ReportOnce.report("AutoBuild water evaporation attribute", var3);
         return false;
      }
   }

   public static boolean iceMelts(World var0, BlockPos var1, boolean var2) {
      if (!var2 && var0 != null && var1 != null && !evaporates(var0, var1)) {
         BlockPos var3 = var1.down();
         if (!var0.isPosLoaded(var3)) {
            return false;
         }

         BlockState var4 = var0.getBlockState(var3);
         return var4.blocksMovement() || var4.isLiquid();
      } else {
         return false;
      }
   }

   public static BlockState dryState(BlockState var0) {
      return var0 != null && var0.contains(Properties.WATERLOGGED) ? (BlockState)var0.with(Properties.WATERLOGGED, false) : var0;
   }

   public static boolean refusesTool(BlockState var0, BlockState var1, ItemStack var2) {
      return var1 != null
         && var1.isOf(Blocks.ICE)
         && activeKind(var0) != FluidWork.Kind.NONE
         && var2 != null
         && EnchantmentHelper.hasAnyEnchantmentsIn(var2, EnchantmentTags.PREVENTS_ICE_MELTING);
   }

   public static Item demandItem(MinecraftClient var0, BlockPos var1, BlockState var2, BlockState var3, BlockState var4) {
      FluidWork.Kind var5 = activeKind(var2);
      if (var5 == FluidWork.Kind.NONE || var0 == null || var0.world == null) {
         return null;
      }

      if (var5 == FluidWork.Kind.LAVA) {
         FluidWork.Found var9 = var3 == null ? FluidWork.Found.OPEN : found(var5, var2, var3, SchematicWork.classify(var2, var3));
         return var9 == FluidWork.Found.OPEN ? Items.LAVA_BUCKET : null;
      }

      if (evaporates(var0.world, var1)) {
         return null;
      }

      FluidWork.Found var6 = var3 == null ? FluidWork.Found.OPEN : found(var5, var2, var3, SchematicWork.classify(var2, var3));
      if (var6 == FluidWork.Found.DRY_MATCH) {
         return Items.WATER_BUCKET;
      }

      if (var6 != FluidWork.Found.OPEN) {
         return null;
      }

      boolean var7 = var0.player != null && var0.player.getAbilities().creativeMode;
      boolean var8 = !var7 && iceBudgetLeft(var1) && (iceMelts(var0.world, var1, false) || var4 != null && (var4.blocksMovement() || var4.isLiquid()));
      return demandChoice(preferIce, var8, iceUnobtainable, bucketUnobtainable) == FluidWork.Supply.ICE ? Items.ICE : Items.WATER_BUCKET;
   }

   public static BlockState stagedState(FluidWork.Step var0, BlockState var1) {
      return switch (var0) {
         case PLACE_ICE -> Blocks.ICE.getDefaultState();
         default -> var1;
         case POUR_WATER -> Blocks.WATER.getDefaultState();
         case POUR_LAVA -> Blocks.LAVA.getDefaultState();
         case PLACE_DRY -> dryState(var1);
      };
   }

public record Carry(boolean ice, boolean waterBucket, boolean lavaBucket, boolean block) {
   }

   public enum Found {
      DONE,
      OPEN,
      STILL_WATER,
      ICE,
      DRY_MATCH,
      WRONG,
      WRONG_WET;

}

   public enum Kind {
      NONE,
      WATER,
      LAVA,
      WATERLOGGED,
      SUBMERGED;

}

   public enum Step {
      DONE,
      PLACE_ICE,
      BREAK_ICE,
      POUR_WATER,
      POUR_LAVA,
      PLACE_DRY,
      PLACE_INTO_WATER,
      WATERLOG,
      BREAK_WRONG,
      BREAK_WET,
      NEED_ITEMS,
      NEVER,
      CONTAIN;

}

   public enum Supply {
      ICE,
      WATER_BUCKET;

static {
         _ROBGiinQTvNaj1r/* $VF was: 9ROBGiinQTvNaj1r */();
      }

@GeneratedMethod
      private static void _ROBGiinQTvNaj1r/* $VF was: 9ROBGiinQTvNaj1r */() {
         "WATER_BUCKET" = l5iPnCej2D2FIwmG(new char[]{'針', 'ꊄ', '馊', 'ꑞ', 'ꗦ', '番', '罼', '艢', '杫', '䘆', '\ud9cb', '舯'}, 28258L, -373367025);
         "ICE" = l5iPnCej2D2FIwmG(new char[]{'焅', '㗨', '嫓'}, 33156L, 401102431);
      }
   }
}
