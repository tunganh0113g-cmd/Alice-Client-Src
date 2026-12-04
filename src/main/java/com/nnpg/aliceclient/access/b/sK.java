package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record sK(BlockPos target, BlockPos support, int expiresAtTick) {
   private final BlockPos a;
   private final BlockPos b;
   private final int c;

   private sK(BlockPos target, BlockPos support, int expiresAtTick) {
      this.a = target;
      this.b = support;
      this.c = expiresAtTick;
   }
}
