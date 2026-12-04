package com.nnpg.aliceclient.access.b;

public record np(long attemptId, bI phase, long receivedBytes, long totalBytes, String reason) {
   private final long a;
   private final bI b;
   private final long c;
   private final long d;
   private final String e;

   public np(long attemptId, bI phase, long receivedBytes, long totalBytes, String reason) {
      this.a = attemptId;
      this.b = phase;
      this.c = receivedBytes;
      this.d = totalBytes;
      this.e = reason;
   }
}
