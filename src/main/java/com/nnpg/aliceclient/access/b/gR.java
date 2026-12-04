package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record gR(BlockPos target, BlockPos support, Direction face, Vec3d cursor, float yaw, float pitch) {
   private final BlockPos a;
   private final BlockPos b;
   private final Direction c;
   private final Vec3d d;
   private final float e;
   private final float f;

   public gR(BlockPos target, BlockPos support, Direction face, Vec3d cursor, float yaw, float pitch) {
      this.a = target;
      this.b = support;
      this.c = face;
      this.d = cursor;
      this.e = yaw;
      this.f = pitch;
   }
}
