package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record li(BlockPos support, Direction face, Vec3d eye, double reach) {
   private final BlockPos a;
   private final Direction b;
   private final Vec3d c;
   private final double d;

   private li(BlockPos support, Direction face, Vec3d eye, double reach) {
      this.a = support;
      this.b = face;
      this.c = eye;
      this.d = reach;
   }
}
