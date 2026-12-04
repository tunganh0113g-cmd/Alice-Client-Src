package com.nnpg.aliceclient.access.b;

public record ks(int key, long since) {
   private final int a;
   private final long b;

   private ks(int key, long since) {
      this.a = key;
      this.b = since;
   }
}
