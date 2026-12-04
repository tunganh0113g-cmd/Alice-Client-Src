package com.nnpg.aliceclient.access.b;

public record vx(float yaw, float pitch) {
   private final float a;
   private final float b;

   public vx(float yaw, float pitch) {
      this.a = yaw;
      this.b = pitch;
   }
}
