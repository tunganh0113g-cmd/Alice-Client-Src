package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record sX(boolean transformed, BlockPos first, BlockPos second) {
   private final boolean a;
   private final BlockPos b;
   private final BlockPos c;

   public sX(boolean transformed, BlockPos first, BlockPos second) {
      this.a = transformed;
      this.b = first;
      this.c = second;
   }
}
