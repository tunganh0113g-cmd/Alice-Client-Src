package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record vb(BlockPos shore, int failures, boolean abandoned) {
   private final BlockPos a;
   private final int b;
   private final boolean c;

   public vb(BlockPos shore, int failures, boolean abandoned) {
      this.a = shore;
      this.b = failures;
      this.c = abandoned;
   }
}
