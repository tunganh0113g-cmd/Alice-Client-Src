package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record dd(double length, BlockPos end) {
   private final double a;
   private final BlockPos b;

   public dd(double length, BlockPos end) {
      this.a = length;
      this.b = end;
   }
}
