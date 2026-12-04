package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record vj(BlockPos position, Direction face, Vec3d cursor, Vec3d aim) {
   private final BlockPos a;
   private final Direction b;
   private final Vec3d c;
   private final Vec3d d;

   public vj(BlockPos position, Direction face, Vec3d cursor, Vec3d aim) {
      this.a = position;
      this.b = face;
      this.c = cursor;
      this.d = aim;
   }
}
