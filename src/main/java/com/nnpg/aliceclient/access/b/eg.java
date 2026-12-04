package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record eg(BlockPos target, BlockPos support, Direction face, float yaw, float pitch, Vec3d eye) {
   private final BlockPos a;
   private final BlockPos b;
   private final Direction c;
   private final float d;
   private final float e;
   private final Vec3d f;

   public eg(BlockPos target, BlockPos support, Direction face, float yaw, float pitch, Vec3d eye) {
      this.a = target;
      this.b = support;
      this.c = face;
      this.d = yaw;
      this.e = pitch;
      this.f = eye;
   }

   private mA a() {
      return new mA(this.a, this.b, this.c, this.d, this.e, this.f);
   }

   public BlockPos b() {
      return this.a;
   }

   public BlockPos c() {
      return this.b;
   }

   public Direction d() {
      return this.c;
   }

   public float e() {
      return this.d;
   }

   public float f() {
      return this.e;
   }

   public Vec3d g() {
      return this.f;
   }
}
