package com.nnpg.aliceclient.access.b;

public record bK(long serverTimeMillis, long recvNanos) {
   private final long a;
   private final long b;

   private bK(long serverTimeMillis, long recvNanos) {
      this.a = serverTimeMillis;
      this.b = recvNanos;
   }
}
