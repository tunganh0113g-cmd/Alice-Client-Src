package com.nnpg.aliceclient.access.b;

public record va(String mode, String axis, int single) {
   private final String a;
   private final String b;
   private final int c;

   public va(String mode, String axis, int single) {
      this.a = mode;
      this.b = axis;
      this.c = single;
   }
}
