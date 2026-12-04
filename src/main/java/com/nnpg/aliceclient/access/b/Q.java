package com.nnpg.aliceclient.access.b;

public record Q(int kinds, long remaining, long placed, int readyKinds, int fetchKinds, int partialKinds, int missingKinds, long fetch, long missing) {
   private final int a;
   private final long b;
   private final long c;
   private final int d;
   private final int e;
   private final int f;
   private final int g;
   private final long h;
   private final long i;

   public Q(int kinds, long remaining, long placed, int readyKinds, int fetchKinds, int partialKinds, int missingKinds, long fetch, long missing) {
      this.a = kinds;
      this.b = remaining;
      this.c = placed;
      this.d = readyKinds;
      this.e = fetchKinds;
      this.f = partialKinds;
      this.g = missingKinds;
      this.h = fetch;
      this.i = missing;
   }

   public double a() {
      return kM.A(this.c, this.b);
   }

   public int b() {
      return Math.max(0, this.a - this.d - this.e - this.f - this.g);
   }

   public int c() {
      return this.a;
   }

   public long d() {
      return this.b;
   }

   public long e() {
      return this.c;
   }

   public int f() {
      return this.d;
   }

   public int g() {
      return this.e;
   }

   public int h() {
      return this.f;
   }

   public int i() {
      return this.g;
   }

   public long j() {
      return this.h;
   }

   public long k() {
      return this.i;
   }
}
