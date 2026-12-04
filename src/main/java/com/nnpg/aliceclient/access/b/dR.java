package com.nnpg.aliceclient.access.b;

public record dR(int x, int z, double minY, double maxY) {
   private final int a;
   private final int b;
   private final double c;
   private final double d;

   private dR(int x, int z, double minY, double maxY) {
      this.a = x;
      this.b = z;
      this.c = minY;
      this.d = maxY;
   }
}
