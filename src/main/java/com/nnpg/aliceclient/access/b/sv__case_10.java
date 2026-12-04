package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record sv(BlockPos from, BlockPos to, b kind, double cost, BlockPos aux) {
   private final BlockPos a;
   private final BlockPos b;
   private final b c;
   private final double d;
   private final BlockPos e;

   public sv(BlockPos from, BlockPos to, b kind, double cost, BlockPos aux) {
      this.a = from;
      this.b = to;
      this.c = kind;
      this.d = cost;
      this.e = aux;
   }
}
