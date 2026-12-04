package com.nnpg.aliceclient.access.b;

public record qH<T>(T item, int score) {
   private final T a;
   private final int b;

   private qH(T item, int score) {
      this.a = (T)item;
      this.b = score;
   }
}
