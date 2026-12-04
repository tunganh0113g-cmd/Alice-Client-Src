package com.nnpg.aliceclient.access.b;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public record kJ(BlockState state, BlockPos owner, long sentTick) {
   private final BlockState a;
   private final BlockPos b;
   private final long c;

   private kJ(BlockState state, BlockPos owner, long sentTick) {
      this.a = state;
      this.b = owner;
      this.c = sentTick;
   }
}
