package com.nnpg.aliceclient.access.b;

public record kh(int index, String label, int x, int width) {
   private final int a;
   private final String b;
   private final int c;
   private final int d;

   public kh(int index, String label, int x, int width) {
      this.a = index;
      this.b = label;
      this.c = x;
      this.d = width;
   }
}
