package com.nnpg.aliceclient.access.b;

public record eo(
   long retryBaseMillis,
   long retryMaxMillis,
   long takeoverBackoffMillis,
   long throttleMillis,
   long longThrottleMillis,
   int maxTakeovers,
   int maxChallengeRestarts,
   double jitter
) {
   private final long a;
   private final long b;
   private final long c;
   private final long d;
   private final long e;
   private final int f;
   private final int g;
   private final double h;
public eo(
      long retryBaseMillis,
      long retryMaxMillis,
      long takeoverBackoffMillis,
      long throttleMillis,
      long longThrottleMillis,
      int maxTakeovers,
      int maxChallengeRestarts,
      double jitter
   ) {
      this.a = retryBaseMillis;
      this.b = retryMaxMillis;
      this.c = takeoverBackoffMillis;
      this.d = throttleMillis;
      this.e = longThrottleMillis;
      this.f = maxTakeovers;
      this.g = maxChallengeRestarts;
      this.h = jitter;
   }

   public static eo a() {
      return new eo(
         Long.parseUnsignedLong("5826f0ipsn934", 32) ^ 6055317318102923244L,
         Long.parseUnsignedLong("9896qf9putga8", 32) ^ -7771846837468779736L,
         Long.parseUnsignedLong("5dn0vea42dbos", 32) ^ 6258912158909127212L,
         Long.parseUnsignedLong("dse1mgafq47ph", 32) ^ -2434135663941847727L,
         Long.parseUnsignedLong("bimihp1rku86u", 32) ^ -5090666507352537314L,
         3,
         2,
         Double.longBitsToDouble(Long.parseUnsignedLong("6vrk6t1c1kf8r", 32) ^ 5775619620564345985L)
      );
   }

   public long b() {
      return this.a;
   }

   public long c() {
      return this.b;
   }

   public long d() {
      return this.c;
   }

   public long e() {
      return this.d;
   }

   public long f() {
      return this.e;
   }

   public int g() {
      return this.f;
   }

   public int h() {
      return this.g;
   }

   public double i() {
      return this.h;
   }

}
