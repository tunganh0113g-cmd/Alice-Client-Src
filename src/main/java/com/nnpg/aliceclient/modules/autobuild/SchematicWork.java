package com.nnpg.aliceclient.modules.autobuild;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ComparatorBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.enums.ComparatorMode;
import net.minecraft.block.enums.SlabType;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
public enum SchematicWork {
   COMPLETE,
   WAIT,
   PLACE,
   BREAK_REPLACE,
   ADJUST;

public static SchematicWork classify(BlockState var0, BlockState var1) {
      if (var0 == null || var1 == null || var0.isAir() || var0.isOf(Blocks.STRUCTURE_VOID)) {
         return COMPLETE;
      } else if (var1.isOf(Blocks.MOVING_PISTON)) {
         return WAIT;
      } else if (samePlantColumn(var0.getBlock(), var1.getBlock())) {
         return COMPLETE;
      } else if (var0.getBlock() != var1.getBlock()) {
         return var1.isReplaceable() ? PLACE : BREAK_REPLACE;
      } else if (var0.contains(SlabBlock.TYPE)
         && var1.contains(SlabBlock.TYPE)
         && var0.get(SlabBlock.TYPE) == SlabType.DOUBLE
         && var1.get(SlabBlock.TYPE) != SlabType.DOUBLE) {
         return PLACE;
      } else if (!sameOrientation(var0, var1)) {
         return BREAK_REPLACE;
      } else if (var0.getBlock() instanceof RepeaterBlock && !((Integer)var0.get(RepeaterBlock.DELAY)).equals(var1.get(RepeaterBlock.DELAY))) {
         return ADJUST;
      } else {
         return var0.getBlock() instanceof ComparatorBlock && !((ComparatorMode)var0.get(ComparatorBlock.MODE)).equals(var1.get(ComparatorBlock.MODE))
            ? ADJUST
            : COMPLETE;
      }
   }

   public static boolean sameConstructionIntent(BlockState var0, BlockState var1) {
      if (var0 == null || var1 == null || var0.getBlock() != var1.getBlock()) {
         return false;
      }

      if (!sameOrientation(var0, var1)) {
         return false;
      }

      if (!var0.contains(SlabBlock.TYPE) || var1.contains(SlabBlock.TYPE) && var0.get(SlabBlock.TYPE) == var1.get(SlabBlock.TYPE)) {
         if (var0.getBlock() instanceof RepeaterBlock) {
            return ((Integer)var0.get(RepeaterBlock.DELAY)).equals(var1.get(RepeaterBlock.DELAY));
         } else {
            return var0.getBlock() instanceof ComparatorBlock ? ((ComparatorMode)var0.get(ComparatorBlock.MODE)).equals(var1.get(ComparatorBlock.MODE)) : true;
         }
      } else {
         return false;
      }
   }

   public static boolean samePlantColumn(Block var0, Block var1) {
      Block var2 = plantHead(var0);
      return var2 != null && var2 == plantHead(var1);
   }

   private static Block plantHead(Block var0) {
      if (var0 == Blocks.KELP || var0 == Blocks.KELP_PLANT) {
         return Blocks.KELP;
      } else if (var0 == Blocks.TWISTING_VINES || var0 == Blocks.TWISTING_VINES_PLANT) {
         return Blocks.TWISTING_VINES;
      } else if (var0 == Blocks.WEEPING_VINES || var0 == Blocks.WEEPING_VINES_PLANT) {
         return Blocks.WEEPING_VINES;
      } else {
         return var0 != Blocks.CAVE_VINES && var0 != Blocks.CAVE_VINES_PLANT ? null : Blocks.CAVE_VINES;
      }
   }

   private static boolean sameOrientation(BlockState var0, BlockState var1) {
      for (Property var5 : SchematicWork.OrientationProperties.ALL) {
         if (var0.contains(var5) != var1.contains(var5) || var0.contains(var5) && !var0.get(var5).equals(var1.get(var5))) {
            return false;
         }
      }

      return true;
   }

   public static boolean mayAdjust(BlockState var0) {
      return var0 != null && (var0.getBlock() instanceof RepeaterBlock || var0.getBlock() instanceof ComparatorBlock);
   }

   public boolean requiresItem() {
      return this == PLACE || this == BREAK_REPLACE;
   }

private static final class OrientationProperties {
      private static final Property<?>[] ALL = new Property[]{
         Properties.FACING,
         Properties.HORIZONTAL_FACING,
         Properties.HOPPER_FACING,
         Properties.VERTICAL_DIRECTION,
         Properties.AXIS,
         Properties.HORIZONTAL_AXIS,
         Properties.ROTATION,
         Properties.ORIENTATION,
         Properties.BLOCK_FACE,
         Properties.BLOCK_HALF
      };
   }
}
