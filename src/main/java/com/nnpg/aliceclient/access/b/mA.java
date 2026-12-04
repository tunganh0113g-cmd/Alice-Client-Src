package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record mA(BlockPos target, BlockPos support, Direction face, float yaw, float pitch, Vec3d eye) {
   private final BlockPos a;
   private final BlockPos b;
   private final Direction c;
   private final float d;
   private final float e;
   private final Vec3d f;

   public mA(BlockPos target, BlockPos support, Direction face, float yaw, float pitch, Vec3d eye) {
      this.a = target;
      this.b = support;
      this.c = face;
      this.d = yaw;
      this.e = pitch;
      this.f = eye;
   }
}
