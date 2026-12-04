package com.nnpg.aliceclient.access.b;

public record ir<K>(K key, int remaining, int placed, int bag, int supply, int boxed, int fetch, int missing, int focusNeed, mg status) {
   private final K a;
   private final int b;
   private final int c;
   private final int d;
   private final int e;
   private final int f;
   private final int g;
   private final int h;
   private final int i;
   private final mg j;

   public ir(K key, int remaining, int placed, int bag, int supply, int boxed, int fetch, int missing, int focusNeed, mg status) {
      this.a = (K)key;
      this.b = remaining;
      this.c = placed;
      this.d = bag;
      this.e = supply;
      this.f = boxed;
      this.g = fetch;
      this.h = missing;
      this.i = focusNeed;
      this.j = status;
   }
}
