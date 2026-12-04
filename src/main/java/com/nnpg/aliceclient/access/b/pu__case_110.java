package com.nnpg.aliceclient.access.b;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public record pu(BlockPos stand, BlockPos target, BlockState state, Double feetY, Double feetX, Double feetZ) {
   private final BlockPos a;
   private final BlockPos b;
   private final BlockState c;
   private final Double d;
   private final Double e;
   private final Double f;

   private pu(BlockPos var1, BlockPos var2, BlockState var3, Double var4) {
      this(var1, var2, var3, var4, null, null);
   }

   private pu(BlockPos stand, BlockPos target, BlockState state, Double feetY, Double feetX, Double feetZ) {
      this.a = stand;
      this.b = target;
      this.c = state;
      this.d = feetY;
      this.e = feetX;
      this.f = feetZ;
   }
}
