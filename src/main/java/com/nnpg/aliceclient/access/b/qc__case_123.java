package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.BlockPos;

public record qc(BlockPos placePos, BlockPos standPos, double distanceSq, int stage, List<BlockPos> standPositions) {
   private final BlockPos a;
   private final BlockPos b;
   private final double c;
   private final int d;
   private final List<BlockPos> e;

   public qc(BlockPos placePos, BlockPos standPos, double distanceSq, int stage, List<BlockPos> standPositions) {
      this.a = placePos;
      this.b = standPos;
      this.c = distanceSq;
      this.d = stage;
      this.e = standPositions;
   }
}
