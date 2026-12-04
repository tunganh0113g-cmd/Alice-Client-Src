package com.nnpg.aliceclient.utils;

import net.minecraft.block.AbstractPressurePlateBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CartographyTableBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.GrindstoneBlock;
import net.minecraft.block.LoomBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;

public final class BlockUtils {
   private BlockUtils() {
   }

   public static boolean canBreak(BlockPos var0) {
      ClientWorld var1 = MinecraftClient.getInstance().world;
      return var1 != null && canBreak(var0, var1.getBlockState(var0));
   }

   public static boolean canBreak(BlockPos var0, BlockState var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.world != null && var2.player != null) {
         return !var2.player.isCreative() && var1.getHardness(var2.world, var0) < 0.0F ? false : !var1.getOutlineShape(var2.world, var0).isEmpty();
      } else {
         return false;
      }
   }

   public static boolean isClickable(Block var0) {
      return var0 instanceof CraftingTableBlock
         || var0 instanceof AnvilBlock
         || var0 instanceof LoomBlock
         || var0 instanceof CartographyTableBlock
         || var0 instanceof GrindstoneBlock
         || var0 instanceof StonecutterBlock
         || var0 instanceof ButtonBlock
         || var0 instanceof AbstractPressurePlateBlock
         || var0 instanceof BlockWithEntity
         || var0 instanceof BedBlock
         || var0 instanceof FenceGateBlock
         || var0 instanceof DoorBlock
         || var0 instanceof NoteBlock
         || var0 instanceof TrapdoorBlock;
   }
}
