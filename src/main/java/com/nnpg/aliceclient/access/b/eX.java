package com.nnpg.aliceclient.access.b;

public record eX(String installationKeyHash, String loaderSha256, String runtimeId, String payloadRevision, long nowSeconds, String expectedBootNonce) {
   private final String a;
   private final String b;
   private final String c;
   private final String d;
   private final long e;
   private final String f;

   public eX(String var1, String var2, String var3, String var4, long var5) {
      this(var1, var2, var3, var4, var5, null);
   }

   public eX(String installationKeyHash, String loaderSha256, String runtimeId, String payloadRevision, long nowSeconds, String expectedBootNonce) {
      this.a = installationKeyHash;
      this.b = loaderSha256;
      this.c = runtimeId;
      this.d = payloadRevision;
      this.e = nowSeconds;
      this.f = expectedBootNonce;
   }
}
