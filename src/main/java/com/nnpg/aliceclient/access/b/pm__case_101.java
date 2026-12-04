package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public record pm(Vec3d pos, Box box, Vec3d velocity, boolean onGround) {
   private final Vec3d a;
   private final Box b;
   private final Vec3d c;
   private final boolean d;

   public pm(Vec3d pos, Box box, Vec3d velocity, boolean onGround) {
      this.a = pos;
      this.b = box;
      this.c = velocity;
      this.d = onGround;
   }
}
