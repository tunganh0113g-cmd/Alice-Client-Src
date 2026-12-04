package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record ud(Object identity, int movementIndex, int movementCount, double remainingLength, BlockPos movementStart, BlockPos movementEnd, BlockPos endpoint) {
   private final Object a;
   private final int b;
   private final int c;
   private final double d;
   private final BlockPos e;
   private final BlockPos f;
   private final BlockPos g;

   public ud(Object identity, int movementIndex, int movementCount, double remainingLength, BlockPos movementStart, BlockPos movementEnd, BlockPos endpoint) {
      this.a = identity;
      this.b = movementIndex;
      this.c = movementCount;
      this.d = remainingLength;
      this.e = movementStart;
      this.f = movementEnd;
      this.g = endpoint;
   }
}
