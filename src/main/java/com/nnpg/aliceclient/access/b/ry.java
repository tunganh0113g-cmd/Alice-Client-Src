package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record ry(BlockPos pos, double score, boolean creep) {
   private final BlockPos a;
   private final double b;
   private final boolean c;

   private ry(BlockPos pos, double score, boolean creep) {
      this.a = pos;
      this.b = score;
      this.c = creep;
   }
}
