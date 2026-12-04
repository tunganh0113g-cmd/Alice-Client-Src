package com.nnpg.aliceclient.access.b;

public record la(double min, double max) {
   private final double a;
   private final double b;

   private la(double min, double max) {
      this.a = min;
      this.b = max;
   }
}
