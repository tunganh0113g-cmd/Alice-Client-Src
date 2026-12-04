package com.nnpg.aliceclient.access.b;

public record sM(float[] points, boolean closed) {
   private final float[] a;
   private final boolean b;

   public sM(float[] points, boolean closed) {
      this.a = points;
      this.b = closed;
   }

   public int a() {
      return this.a.length / 2;
   }

   public float b(int var1) {
      return this.a[(2) * var1];
   }

   public float c(int var1) {
      return this.a[(2) * var1 + (1)];
   }

   public float[] d() {
      return this.a;
   }

   public boolean e() {
      return this.b;
   }
}
