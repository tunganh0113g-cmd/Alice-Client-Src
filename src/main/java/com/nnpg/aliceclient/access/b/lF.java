package com.nnpg.aliceclient.access.b;

public record lF(ub state, String reason, String verificationUrl, String deviceFingerprint, np payload, vI bootstrap) {
   private final ub a;
   private final String b;
   private final String c;
   private final String d;
   private final np e;
   private final vI f;

   public lF(ub state, String reason, String verificationUrl, String deviceFingerprint, np payload, vI bootstrap) {
      reason = reason == null ? "" : reason;
      bootstrap = bootstrap == null ? vI.a : bootstrap;
      this.a = state;
      this.b = reason;
      this.c = verificationUrl;
      this.d = deviceFingerprint;
      this.e = payload;
      this.f = bootstrap;
   }

   public lF(ub var1, String var2, String var3, String var4, np var5) {
      this(var1, var2, var3, var4, var5, vI.e);
   }

   public lF(ub var1, String var2, String var3, String var4) {
      this(var1, var2, var3, var4, null);
   }
}
