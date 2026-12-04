package com.nnpg.aliceclient.access.b;

public record en(int y, S fact) {
   private final int a;
   private final S b;

   public en(int y, S fact) {
      this.a = y;
      this.b = fact;
   }
}
