package com.nnpg.aliceclient.access.b;

public record dW(float yaw, float pitch) {
   private final float a;
   private final float b;

   private dW(float yaw, float pitch) {
      this.a = yaw;
      this.b = pitch;
   }
}
