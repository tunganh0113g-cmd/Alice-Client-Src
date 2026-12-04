package com.nnpg.aliceclient.access.b;

public record gk(float health, float absorption) {
   private final float a;
   private final float b;

   public gk(float health, float absorption) {
      this.a = health;
      this.b = absorption;
   }
}
