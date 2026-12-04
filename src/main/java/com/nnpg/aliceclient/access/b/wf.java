package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public record wf(BlockPos support, Direction face, double bound) {
   private final BlockPos a;
   private final Direction b;
   private final double c;

   private wf(BlockPos support, Direction face, double bound) {
      this.a = support;
      this.b = face;
      this.c = bound;
   }
}
