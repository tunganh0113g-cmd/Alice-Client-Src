package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public record dE(BlockPos target, BlockPos support, Direction face, BlockPos follow) {
   private final BlockPos a;
   private final BlockPos b;
   private final Direction c;
   private final BlockPos d;

   public dE(BlockPos target, BlockPos support, Direction face, BlockPos follow) {
      this.a = target;
      this.b = support;
      this.c = face;
      this.d = follow;
   }
}
