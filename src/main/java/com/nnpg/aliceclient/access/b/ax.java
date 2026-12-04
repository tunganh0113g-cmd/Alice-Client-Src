package com.nnpg.aliceclient.access.b;

public record ax<S>(rT bounds, vY transform, cP<S> source) {
   private final rT a;
   private final vY b;
   private final cP<S> c;

   public ax(rT bounds, vY transform, cP<S> source) {
      this.a = bounds;
      this.b = transform;
      this.c = source;
   }
}
