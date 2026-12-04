package com.nnpg.aliceclient.access.b;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.CrafterBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SignBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.WallSignBlock;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class nk {
   public static final Set<Block> a = new HashSet<>(
      Arrays.asList(
         Blocks.CHEST,
         Blocks.TRAPPED_CHEST,
         Blocks.ENDER_CHEST,
         Blocks.SHULKER_BOX,
         Blocks.BARREL,
         Blocks.RESPAWN_ANCHOR,
         Blocks.CRAFTER,
         Blocks.WHITE_SHULKER_BOX,
         Blocks.ORANGE_SHULKER_BOX,
         Blocks.MAGENTA_SHULKER_BOX,
         Blocks.LIGHT_BLUE_SHULKER_BOX,
         Blocks.YELLOW_SHULKER_BOX,
         Blocks.LIME_SHULKER_BOX,
         Blocks.PINK_SHULKER_BOX,
         Blocks.GRAY_SHULKER_BOX,
         Blocks.LIGHT_GRAY_SHULKER_BOX,
         Blocks.CYAN_SHULKER_BOX,
         Blocks.PURPLE_SHULKER_BOX,
         Blocks.BLUE_SHULKER_BOX,
         Blocks.BROWN_SHULKER_BOX,
         Blocks.GREEN_SHULKER_BOX,
         Blocks.RED_SHULKER_BOX,
         Blocks.BLACK_SHULKER_BOX,
         Blocks.ANVIL,
         Blocks.CHIPPED_ANVIL,
         Blocks.DAMAGED_ANVIL,
         Blocks.BELL,
         Blocks.OAK_BUTTON,
         Blocks.ACACIA_BUTTON,
         Blocks.BIRCH_BUTTON,
         Blocks.DARK_OAK_BUTTON,
         Blocks.JUNGLE_BUTTON,
         Blocks.SPRUCE_BUTTON,
         Blocks.STONE_BUTTON,
         Blocks.COMPARATOR,
         Blocks.REPEATER,
         Blocks.OAK_FENCE_GATE,
         Blocks.SPRUCE_FENCE_GATE,
         Blocks.BIRCH_FENCE_GATE,
         Blocks.JUNGLE_FENCE_GATE,
         Blocks.DARK_OAK_FENCE_GATE,
         Blocks.ACACIA_FENCE_GATE,
         Blocks.BREWING_STAND,
         Blocks.DISPENSER,
         Blocks.DROPPER,
         Blocks.LEVER,
         Blocks.NOTE_BLOCK,
         Blocks.JUKEBOX,
         Blocks.BEACON,
         Blocks.BLACK_BED,
         Blocks.BLUE_BED,
         Blocks.BROWN_BED,
         Blocks.CYAN_BED,
         Blocks.GRAY_BED,
         Blocks.GREEN_BED,
         Blocks.LIGHT_BLUE_BED,
         Blocks.LIGHT_GRAY_BED,
         Blocks.LIME_BED,
         Blocks.MAGENTA_BED,
         Blocks.ORANGE_BED,
         Blocks.PINK_BED,
         Blocks.PURPLE_BED,
         Blocks.RED_BED,
         Blocks.WHITE_BED,
         Blocks.YELLOW_BED,
         Blocks.FURNACE,
         Blocks.OAK_DOOR,
         Blocks.SPRUCE_DOOR,
         Blocks.BIRCH_DOOR,
         Blocks.JUNGLE_DOOR,
         Blocks.ACACIA_DOOR,
         Blocks.DARK_OAK_DOOR,
         Blocks.CAKE,
         Blocks.ENCHANTING_TABLE,
         Blocks.DRAGON_EGG,
         Blocks.HOPPER,
         Blocks.REPEATING_COMMAND_BLOCK,
         Blocks.COMMAND_BLOCK,
         Blocks.CHAIN_COMMAND_BLOCK,
         Blocks.CRAFTING_TABLE,
         Blocks.ACACIA_TRAPDOOR,
         Blocks.BIRCH_TRAPDOOR,
         Blocks.DARK_OAK_TRAPDOOR,
         Blocks.JUNGLE_TRAPDOOR,
         Blocks.OAK_TRAPDOOR,
         Blocks.SPRUCE_TRAPDOOR,
         Blocks.CAKE,
         Blocks.ACACIA_SIGN,
         Blocks.ACACIA_WALL_SIGN,
         Blocks.BIRCH_SIGN,
         Blocks.BIRCH_WALL_SIGN,
         Blocks.DARK_OAK_SIGN,
         Blocks.DARK_OAK_WALL_SIGN,
         Blocks.JUNGLE_SIGN,
         Blocks.JUNGLE_WALL_SIGN,
         Blocks.OAK_SIGN,
         Blocks.OAK_WALL_SIGN,
         Blocks.SPRUCE_SIGN,
         Blocks.SPRUCE_WALL_SIGN,
         Blocks.CRIMSON_SIGN,
         Blocks.CRIMSON_WALL_SIGN,
         Blocks.WARPED_SIGN,
         Blocks.WARPED_WALL_SIGN,
         Blocks.BLAST_FURNACE,
         Blocks.SMOKER,
         Blocks.CARTOGRAPHY_TABLE,
         Blocks.GRINDSTONE,
         Blocks.LECTERN,
         Blocks.LOOM,
         Blocks.STONECUTTER,
         Blocks.SMITHING_TABLE
      )
   );
   private static final Map<BlockPos, Long> b = new ConcurrentHashMap<>();
   public static volatile long c = 0L;
private nk() {
   }

   public static boolean a(BlockState var0) {
      if (var0 != null && !var0.isAir()) {
         Block var1 = var0.getBlock();
         return a.contains(var1)
            ? true
            : var1 instanceof BlockEntityProvider
               || var1 instanceof ShulkerBoxBlock
               || var1 instanceof ChestBlock
               || var1 instanceof EnderChestBlock
               || var1 instanceof AnvilBlock
               || var1 instanceof CraftingTableBlock
               || var1 instanceof DoorBlock
               || var1 instanceof TrapdoorBlock
               || var1 instanceof FenceGateBlock
               || var1 instanceof ButtonBlock
               || var1 instanceof LeverBlock
               || var1 instanceof AbstractFurnaceBlock
               || var1 instanceof BedBlock
               || var1 instanceof SignBlock
               || var1 instanceof WallSignBlock
               || var1 instanceof CrafterBlock
               || var1 instanceof RespawnAnchorBlock
               || var1 instanceof BarrelBlock;
      } else {
         return false;
      }
   }

   public static boolean b(BlockPos var0, Direction var1, Hand var2, String var3, boolean var4) {
      return c(var0, var1, var2, var3, var4, false);
   }

   public static boolean c(BlockPos var0, Direction var1, Hand var2, String var3, boolean var4, boolean var5) {
      if (cG.g()) {
         cG.i("PLACE_ATTEMPT", var0, "direction=" + var1 + " rotate=" + var3 + " hand=" + var2);
      }

      if (var0 != null && var1 != null) {
         BlockPos var6 = var0.offset(var1);
         if (C.a.world != null && C.a.player != null) {
            boolean var7 = a(C.a.world.getBlockState(var6)) || a(C.a.world.getBlockState(var0));
            if (var7) {
               c = System.currentTimeMillis();
            }

            Vec3d var8 = Vec3d.ofCenter(var6).add(-var1.getVector().getX() * 0.45, -var1.getVector().getY() * 0.45, -var1.getVector().getZ() * 0.45);
            boolean var9 = var3 != null && !var3.equalsIgnoreCase("None") && !var3.equalsIgnoreCase("false");
            float var10;
            float var11;
            if (var9) {
               var10 = (float)pa.e(C.a.player, var8);
               var11 = (float)pa.f(C.a.player, var8);
            } else {
               var10 = C.a.player.getYaw();
               var11 = C.a.player.getPitch();
            }

            if (!uq.c(var6, var1.getOpposite(), var8, var10, var11)) {
               return cG.j(var0, "place-gate-rejected", false);
            }

            if (var9) {
               dt.l(var10, var11, true);
            } else {
               dt.p();
            }

            if (var4 && p(var0, C.a.player.getEyePos(), var8, var3)) {
               return cG.j(var0, "crystal-destruction-deferred-place", false);
            }

            boolean var12 = (a(C.a.world.getBlockState(var6)) || a(C.a.world.getBlockState(var0))) && !C.a.player.isSneaking();
            if (var12) {
               PlayerInput var13 = C.a.player.input != null ? C.a.player.input.playerInput : new PlayerInput(false, false, false, false, false, false, false);
               PlayerInput var14 = new PlayerInput(var13.forward(), var13.backward(), var13.left(), var13.right(), var13.jump(), true, var13.sprint());
               C.c(new PlayerInputC2SPacket(var14));
            }

            BlockHitResult var15 = new BlockHitResult(var8, var1.getOpposite(), var6, false);
            C.d(var2x -> new PlayerInteractBlockC2SPacket(var2, var15, var2x));
            C.c(new HandSwingC2SPacket(var2));
            if (var12) {
               PlayerInput var16 = C.a.player.input != null ? C.a.player.input.playerInput : new PlayerInput(false, false, false, false, false, false, false);
               C.c(new PlayerInputC2SPacket(var16));
            }

            return cG.j(var0, "place-helper-return-not-confirmation", true);
         } else {
            return false;
         }
      } else {
         return cG.j(var0, "missing-position-or-direction", false);
      }
   }

   public static void d(BlockPos var0, Hand var1, String var2, boolean var3) {
      if (cG.g()) {
         cG.i("AIR_ATTEMPT", var0, "rotate=" + var2);
      }

      if (var0 != null && C.a.player != null && C.a.world != null && C.a.getNetworkHandler() != null) {
         long var4 = System.currentTimeMillis();
         long var6 = Math.max(50L, C.h() * 2L);
         Long var8 = b.get(var0);
         if (var8 != null) {
            if (var4 - var8 < var6) {
               cG.j(var0, "air-cooldown", false);
               return;
            }

            b.remove(var0);
         }

         if (b.size() > 256) {
            b.entrySet().removeIf(var4x -> var4 - var4x.getValue() >= var6);
         }

         b.put(var0, var4);
         Vec3d var9 = Vec3d.ofCenter(var0).add(0.0, 0.5, 0.0);
         boolean var10 = var2 != null && !var2.equalsIgnoreCase("None") && !var2.equalsIgnoreCase("false");
         float var11;
         float var12;
         if (var10) {
            var11 = (float)pa.e(C.a.player, var9);
            var12 = (float)pa.f(C.a.player, var9);
         } else {
            var11 = C.a.player.getYaw();
            var12 = C.a.player.getPitch();
         }

         float[] var13 = new float[]{var11, var12};
         if (!uq.c(var0, Direction.UP, var9, var13[0], var13[1])) {
            cG.j(var0, "air-gate-rejected", false);
         } else {
            if (var10) {
               dt.l(var13[0], var13[1], true);
            } else {
               dt.p();
            }

            BlockHitResult var14 = new BlockHitResult(var9, Direction.UP, var0, false);
            C.d(var2x -> new PlayerInteractBlockC2SPacket(var1, var14, var2x));
            C.c(new HandSwingC2SPacket(var1));
         }
      }
   }

   public static boolean e(BlockPos var0) {
      return f(var0, false);
   }

   public static boolean f(BlockPos var0, boolean var1) {
      if (C.a.world == null || C.a.player == null) {
         return false;
      }

      if (!C.a.world.isInBuildLimit(var0)) {
         return cG.j(var0, "build-limit", false);
      }

      if (!C.a.world.getBlockState(var0).isReplaceable()) {
         return cG.j(var0, "not-replaceable", false);
      }

      boolean var2 = var0.getY() < Math.floor(C.a.player.getBoundingBox().minY + 0.01);
      boolean var3 = new Box(var0).contains(C.a.player.getEntityPos().x, C.a.player.getBoundingBox().minY + 0.1, C.a.player.getEntityPos().z);
      boolean var4 = !var2 && var0.getY() == (int)Math.floor(C.a.player.getBoundingBox().minY);
      double var5 = var4 ? 0.05 : 0.25;
      boolean var7 = !var1 && !var2 && (var3 || !u(C.a.player) && C.a.player.getBoundingBox().shrink(var5, var5, var5).intersects(new Box(var0)));
      if (var7) {
         return cG.j(var0, "self-collision", false);
      }

      boolean var8 = C.a
         .world
         .getEntitiesByType(TypeFilter.instanceOf(Entity.class), new Box(var0), var0x -> true)
         .stream()
         .noneMatch(
            var3x -> !(var3x instanceof EndCrystalEntity)
               && !(var3x instanceof ExperienceOrbEntity)
               && !(var3x instanceof ItemEntity)
               && !(var3x instanceof PersistentProjectileEntity)
               && (!var3x.equals(C.a.player) || !var1 && !var2 && var7)
               && !w(var3x)
         );
      return cG.j(var0, "entity-collision-test", var8);
   }

   public static boolean g(BlockPos var0) {
      if (C.a.world == null) {
         return false;
      }

      BlockState var1 = C.a.world.getBlockState(var0);
      return !var1.isAir() && !var1.isReplaceable() ? var1.getHardness(C.a.world, var0) == 0.0F : false;
   }

   public static void h(BlockPos var0, Direction var1) {
      if (C.a.world != null && C.a.player != null) {
         C.c(new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, var0, var1 != null ? var1 : Direction.UP));
         C.c(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, var0, var1 != null ? var1 : Direction.UP));
         C.c(new HandSwingC2SPacket(Hand.MAIN_HAND));
      }
   }

   public static Direction i(BlockPos var0) {
      return k(var0, null, false);
   }

   public static Direction j(BlockPos var0, boolean var1) {
      return k(var0, null, var1);
   }

   public static Direction k(BlockPos var0, List<BlockPos> var1, boolean var2) {
      List var3 = m(var0, var1, var2);
      return var3.isEmpty() ? null : (Direction)var3.get(0);
   }

   public static BlockPos l(BlockPos var0, List<BlockPos> var1, boolean var2, int var3) {
      if (C.a.world != null && C.a.player != null && var0 != null) {
         for (int var4 = 1; var4 <= var3; var4++) {
            for (Direction var8 : Direction.values()) {
               BlockPos var10 = var0.offset(var8, var4);
               if (C.a.player.canInteractWithBlockAt(var10, 0.0) && f(var10, false) && k(var10, var1, var2) != null) {
                  return var10;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static List<Direction> m(BlockPos var0, List<BlockPos> var1, boolean var2) {
      if (C.a.world != null && C.a.player != null) {
         Vec3d var3 = C.a.player.getEyePos();
         ArrayList var4 = new ArrayList();

         for (Direction var8 : Direction.values()) {
            BlockPos var9 = var0.offset(var8);
            BlockState var10 = C.a.world.getBlockState(var9);
            if (!var10.isReplaceable() || var1 != null && var1.contains(var9)) {
               if (!var10.getFluidState().isEmpty()) {
                  cG.j(var9, "neighbor-fluid", false);
               } else if (!C.a.player.canInteractWithBlockAt(var9, 0.0)) {
                  cG.j(var9, "neighbor-interaction-reach", false);
               } else {
                  Vec3d var11 = Vec3d.ofCenter(var0).add(var8.getVector().getX() * 0.5, var8.getVector().getY() * 0.5, var8.getVector().getZ() * 0.5);
                  if (var2) {
                     if (var8 == Direction.DOWN
                        ? var3.y < var9.getY() + 1.0
                        : (var8 == Direction.UP ? var3.y > var9.getY() : !n(var3, Vec3d.ofCenter(var9)).contains(var8.getOpposite()))) {
                        cG.j(var9, "neighbor-strict-direction", false);
                        continue;
                     }

                     Direction var12 = var8.getOpposite();
                     int[] var13 = new int[]{var12.getVector().getX(), var12.getVector().getY(), var12.getVector().getZ()};
                     double[][] var14 = new double[][]{{0.5, 0.5}, {0.25, 0.5}, {0.75, 0.5}, {0.5, 0.25}, {0.5, 0.75}};
                     boolean var15 = false;

                     for (double[] var19 : var14) {
                        double[] var20 = new double[]{var9.getX(), var9.getY(), var9.getZ()};
                        int var21 = 0;

                        for (int var22 = 0; var22 < 3; var22++) {
                           var20[var22] += var13[var22] != 0 ? 0.5 + var13[var22] * 0.48 : var19[var21++];
                        }

                        BlockHitResult var27 = C.a
                           .world
                           .raycast(new RaycastContext(var3, new Vec3d(var20[0], var20[1], var20[2]), ShapeType.COLLIDER, FluidHandling.NONE, C.a.player));
                        if (var27.getType() == Type.BLOCK && var27.getBlockPos().equals(var9) && var27.getSide() == var12) {
                           var15 = true;
                           break;
                        }
                     }

                     if (!var15) {
                        cG.j(var9, "neighbor-strict-ray", false);
                        continue;
                     }
                  }

                  double var26 = var3.squaredDistanceTo(var11);
                  if (!uq.b(var9, var8.getOpposite())) {
                     cG.j(var9, "neighbor-gate-face", false);
                  } else {
                     if (a.contains(var10.getBlock())) {
                        var26 += 20.0;
                     }

                     if (var8 == Direction.DOWN) {
                        var26 -= 50.0;
                     }

                     var4.add(new ra(var8, var26));
                  }
               }
            } else {
               cG.j(var9, "neighbor-missing-support", false);
            }
         }

         var4.sort(Comparator.comparingDouble(var0x -> var0x.b()));
         ArrayList var23 = new ArrayList();

         for (ra var25 : var4) {
            var23.add(var25.a());
         }

         if (cG.g()) {
            cG.i("DIRECTIONS", var0, "available=" + var23 + " strict=" + var2 + " predictedSupports=" + var1);
         }

         return var23;
      } else {
         return Collections.emptyList();
      }
   }

   public static List<Direction> n(Vec3d var0, Vec3d var1) {
      ArrayList var2 = new ArrayList();
      double var3 = var0.x - var1.x;
      double var5 = var0.y - var1.y;
      double var7 = var0.z - var1.z;
      if (var5 > 0.5) {
         var2.add(Direction.UP);
      } else if (var5 < -0.5) {
         var2.add(Direction.DOWN);
      }

      if (var3 > 0.5) {
         var2.add(Direction.EAST);
      } else if (var3 < -0.5) {
         var2.add(Direction.WEST);
      }

      if (var7 > 0.5) {
         var2.add(Direction.SOUTH);
      } else if (var7 < -0.5) {
         var2.add(Direction.NORTH);
      }

      return var2;
   }

   public static boolean o(BlockPos var0) {
      return p(var0, null, null, "None");
   }

   public static boolean p(BlockPos var0, Vec3d var1, Vec3d var2, String var3) {
      Box var5 = var1 != null && var2 != null ? new Box(var1, var2).expand(0.5) : new Box(var0);

      List var4;
      try {
         var4 = C.a
            .world
            .getEntitiesByType(
               TypeFilter.instanceOf(EndCrystalEntity.class),
               var5,
               var3x -> var1 == null || var2 == null || new Box(var0).intersects(var3x.getBoundingBox()) || y(var1, var2, var3x.getBoundingBox())
            );
      } catch (ConcurrentModificationException var10) {
         return false;
      }

      if (var4.isEmpty()) {
         return false;
      }

      boolean var6 = var3 != null && !var3.equalsIgnoreCase("None") && !var3.equalsIgnoreCase("false");

      for (Entity var8 : var4) {
         if (var8.isAlive() && !var8.isRemoved() && !(C.a.player.getEyePos().squaredDistanceTo(var8.getEntityPos()) > 36.0)) {
            if (var6) {
               float[] var9 = pa.b(var8.getBoundingBox().getCenter());
               dt.k(var9[0], var9[1]);
            }

            C.f(var8);
            C.c(new HandSwingC2SPacket(Hand.MAIN_HAND));
         }
      }

      return true;
   }

   public static boolean q(Vec3d var0, Vec3d var1) {
      return C.a.world.raycast(new RaycastContext(var0, var1, ShapeType.COLLIDER, FluidHandling.NONE, C.a.player)).getType() == Type.MISS;
   }

   public static boolean r(Vec3d var0) {
      return s(var0.x, var0.y, var0.z);
   }

   public static boolean s(double var0, double var2, double var4) {
      return C.a
            .world
            .raycast(
               new RaycastContext(
                  new Vec3d(C.a.player.getX(), C.a.player.getEyeY(), C.a.player.getZ()),
                  new Vec3d(var0, var2, var4),
                  ShapeType.COLLIDER,
                  FluidHandling.NONE,
                  C.a.player
               )
            )
            .getType()
         == Type.MISS;
   }

   public static List<AbstractClientPlayerEntity> t(BlockPos var0) {
      ArrayList var1 = new ArrayList();

      for (AbstractClientPlayerEntity var3 : C.a.world.getPlayers()) {
         if (var3 != null && !var3.isRemoved() && !w(var3) && var3.getBoundingBox().intersects(new Box(var0))) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public static boolean u(Entity var0) {
      if (var0 != null && C.a.world != null) {
         Box var1 = var0.getBoundingBox();
         int var2 = (int)Math.floor(var1.minX);
         int var3 = (int)Math.ceil(var1.maxX);
         int var4 = (int)Math.floor(var1.minY);
         int var5 = (int)Math.ceil(var1.maxY);
         int var6 = (int)Math.floor(var1.minZ);
         int var7 = (int)Math.ceil(var1.maxZ);

         for (int var8 = var2; var8 < var3; var8++) {
            for (int var9 = var4; var9 < var5; var9++) {
               for (int var10 = var6; var10 < var7; var10++) {
                  BlockPos var11 = new BlockPos(var8, var9, var10);
                  VoxelShape var12 = C.a.world.getBlockState(var11).getCollisionShape(C.a.world, var11);
                  if (!var12.isEmpty() && var12.getBoundingBox().offset(var11).intersects(var1)) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean v() {
      if (C.a.player == null) {
         return false;
      }

      if (C.a.player.isUsingItem()) {
         return true;
      }

      if (C.a.options.useKey.isPressed()) {
         ItemStack var0 = C.a.player.getMainHandStack();
         ItemStack var1 = C.a.player.getOffHandStack();
         if (!var0.isEmpty() && var0.getMaxUseTime(C.a.player) > 0) {
            return true;
         }

         if (!var1.isEmpty() && var1.getMaxUseTime(C.a.player) > 0) {
            return true;
         }
      }

      return false;
   }

   public static boolean w(Entity var0) {
      return false;
   }

   public static double x(Box var0, Vec3d var1) {
      double var2 = Math.max(Math.max(var0.minX - var1.x, 0.0), var1.x - var0.maxX);
      double var4 = Math.max(Math.max(var0.minY - var1.y, 0.0), var1.y - var0.maxY);
      double var6 = Math.max(Math.max(var0.minZ - var1.z, 0.0), var1.z - var0.maxZ);
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public static boolean y(Vec3d var0, Vec3d var1, Box var2) {
      double var3 = var1.x - var0.x;
      double var5 = var1.y - var0.y;
      double var7 = var1.z - var0.z;
      double var9 = 0.0;
      double var11 = 1.0;
      if (Math.abs(var3) < 1.0E-12) {
         if (var0.x < var2.minX || var0.x > var2.maxX) {
            return false;
         }
      } else {
         double var13 = (var2.minX - var0.x) / var3;
         double var15 = (var2.maxX - var0.x) / var3;
         if (var13 > var15) {
            double var17 = var13;
            var13 = var15;
            var15 = var17;
         }

         var9 = Math.max(var9, var13);
         var11 = Math.min(var11, var15);
         if (var9 > var11) {
            return false;
         }
      }

      if (Math.abs(var5) < 1.0E-12) {
         if (var0.y < var2.minY || var0.y > var2.maxY) {
            return false;
         }
      } else {
         double var21 = (var2.minY - var0.y) / var5;
         double var23 = (var2.maxY - var0.y) / var5;
         if (var21 > var23) {
            double var25 = var21;
            var21 = var23;
            var23 = var25;
         }

         var9 = Math.max(var9, var21);
         var11 = Math.min(var11, var23);
         if (var9 > var11) {
            return false;
         }
      }

      if (Math.abs(var7) < 1.0E-12) {
         if (var0.z < var2.minZ || var0.z > var2.maxZ) {
            return false;
         }
      } else {
         double var22 = (var2.minZ - var0.z) / var7;
         double var24 = (var2.maxZ - var0.z) / var7;
         if (var22 > var24) {
            double var26 = var22;
            var22 = var24;
            var24 = var26;
         }

         var9 = Math.max(var9, var22);
         var11 = Math.min(var11, var24);
         if (var9 > var11) {
            return false;
         }
      }

      return true;
   }

}
