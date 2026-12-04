package com.nnpg.aliceclient.access.b;

import com.google.gson.JsonObject;

public record aj(
   JsonObject lease, long leaseExpiresAtMillis, long leaseIssuedAtSeconds, long serverTimeMillis, String leaseSubKey, long nextSequence, String leaseToken
) {
   private final JsonObject a;
   private final long b;
   private final long c;
   private final long d;
   private final String e;
   private final long f;
   private final String g;

   public aj(
      JsonObject lease, long leaseExpiresAtMillis, long leaseIssuedAtSeconds, long serverTimeMillis, String leaseSubKey, long nextSequence, String leaseToken
   ) {
      this.a = lease;
      this.b = leaseExpiresAtMillis;
      this.c = leaseIssuedAtSeconds;
      this.d = serverTimeMillis;
      this.e = leaseSubKey;
      this.f = nextSequence;
      this.g = leaseToken;
   }
}
