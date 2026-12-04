package com.nnpg.aliceclient.access.b;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public record vd(BlockPos pos, BlockState state) {
   private final BlockPos a;
   private final BlockState b;

   private vd(BlockPos pos, BlockState state) {
      this.a = pos;
      this.b = state;
   }
}
