package com.nnpg.aliceclient.access.b;

public record mU(int key, int held, long time) {
   private final int a;
   private final int b;
   private final long c;

   private mU(int key, int held, long time) {
      this.a = key;
      this.b = held;
      this.c = time;
   }
}
