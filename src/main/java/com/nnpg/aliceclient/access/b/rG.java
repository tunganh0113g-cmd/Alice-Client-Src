package com.nnpg.aliceclient.access.b;

public record rG<K>(K key, int need, int ready, int fetch, int missing, mg status) {
   private final K a;
   private final int b;
   private final int c;
   private final int d;
   private final int e;
   private final mg f;

   public rG(K key, int need, int ready, int fetch, int missing, mg status) {
      this.a = (K)key;
      this.b = need;
      this.c = ready;
      this.d = fetch;
      this.e = missing;
      this.f = status;
   }
}
