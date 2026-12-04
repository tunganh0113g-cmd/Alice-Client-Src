package com.nnpg.aliceclient.access.b;

public record z(int forward, int sideways, double x, double z) {
   private final int a;
   private final int b;
   private final double c;
   private final double d;

   public z(int forward, int sideways, double x, double z) {
      this.a = forward;
      this.b = sideways;
      this.c = x;
      this.d = z;
   }
}
