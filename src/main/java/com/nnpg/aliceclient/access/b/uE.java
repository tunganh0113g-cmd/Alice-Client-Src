package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record uE(double distance, BlockPos pos) {
   private final double a;
   private final BlockPos b;

   private uE(double distance, BlockPos pos) {
      this.a = distance;
      this.b = pos;
   }
}
