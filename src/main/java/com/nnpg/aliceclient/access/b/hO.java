package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record hO(BlockPos pos, double distSq) {
   private final BlockPos a;
   private final double b;

   private hO(BlockPos pos, double distSq) {
      this.a = pos;
      this.b = distSq;
   }
}
