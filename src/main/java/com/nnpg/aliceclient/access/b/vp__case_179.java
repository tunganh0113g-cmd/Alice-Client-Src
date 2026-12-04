package com.nnpg.aliceclient.access.b;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public interface vp {
   boolean fluid(BlockState var1);

   boolean ready(BlockPos var1, BlockState var2);

   default boolean waitsForItems(BlockPos var1, BlockState var2) {
      return (boolean)((int)1311450155L ^ true);
   }

   default boolean waitsForContainment(BlockPos var1, BlockState var2) {
      return (boolean)(0);
   }

   default boolean waitsForWater(BlockPos var1, BlockState var2) {
      return (boolean)((int)-978528692L ^ true);
   }
}
