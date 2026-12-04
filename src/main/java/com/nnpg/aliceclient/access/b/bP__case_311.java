package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record bP(BlockPos target, BlockPos support, Direction face, Vec3d feet) {
   private final BlockPos a;
   private final BlockPos b;
   private final Direction c;
   private final Vec3d d;

   public bP(BlockPos target, BlockPos support, Direction face, Vec3d feet) {
      this.a = target;
      this.b = support;
      this.c = face;
      this.d = feet;
   }
}
