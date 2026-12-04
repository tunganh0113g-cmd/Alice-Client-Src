package com.nnpg.aliceclient.access.b;

public record iM(long holdUntil, int round, long roundUntil) {
   private final long a;
   private final int b;
   private final long c;

   public iM(long holdUntil, int round, long roundUntil) {
      this.a = holdUntil;
      this.b = round;
      this.c = roundUntil;
   }

   public long a() {
      return Math.max(this.a, this.c);
   }

   public long b() {
      return this.a;
   }

   public int c() {
      return this.b;
   }

   public long d() {
      return this.c;
   }
}
