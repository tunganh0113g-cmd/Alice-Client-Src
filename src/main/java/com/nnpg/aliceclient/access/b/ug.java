package com.nnpg.aliceclient.access.b;

public record ug(double progress, float scale, int argb, double yOffset) {
   private final double a;
   private final float b;
   private final int c;
   private final double d;

   public ug(double progress, float scale, int argb, double yOffset) {
      this.a = progress;
      this.b = scale;
      this.c = argb;
      this.d = yOffset;
   }
}
