package com.nnpg.aliceclient.access.b;

public record ez(int forward, int sideways) {
   private final int a;
   private final int b;

   public ez(int forward, int sideways) {
      this.a = forward;
      this.b = sideways;
   }
}
