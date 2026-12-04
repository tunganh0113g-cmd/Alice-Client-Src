package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record kU(int expiresAtTick, int sequence, BlockPos support) {
   private final int a;
   private final int b;
   private final BlockPos c;

   private kU(int expiresAtTick, int sequence, BlockPos support) {
      this.a = expiresAtTick;
      this.b = sequence;
      this.c = support;
   }
}
