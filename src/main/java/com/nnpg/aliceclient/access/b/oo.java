package com.nnpg.aliceclient.access.b;

public record oo(String mode, String axis, int min, int max, long gate) {
   private final String a;
   private final String b;
   private final int c;
   private final int d;
   private final long e;

   private oo(String mode, String axis, int min, int max, long gate) {
      this.a = mode;
      this.b = axis;
      this.c = min;
      this.d = max;
      this.e = gate;
   }
}
