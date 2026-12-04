package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record sA<S>(BlockPos pos, S state) {
   private final BlockPos a;
   private final S b;

   public sA(BlockPos pos, S state) {
      this.a = pos;
      this.b = (S)state;
   }
}
