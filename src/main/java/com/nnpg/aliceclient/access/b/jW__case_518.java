package com.nnpg.aliceclient.access.b;

public record jW(String accessToken, String runtimeId, String payloadRevision, long firstSequence, long initialDeadlineNanos) {
   private final String a;
   private final String b;
   private final String c;
   private final long d;
   private final long e;
public jW(String var1, String var2, String var3, long var4) {
      this(var1, var2, var3, var4, Long.parseUnsignedLong("aq6pqjmoub1u4", 32) ^ -5973116031807944764L);
   }

   public jW(String accessToken, String runtimeId, String payloadRevision, long firstSequence, long initialDeadlineNanos) {
      this.a = accessToken;
      this.b = runtimeId;
      this.c = payloadRevision;
      this.d = firstSequence;
      this.e = initialDeadlineNanos;
   }

}
