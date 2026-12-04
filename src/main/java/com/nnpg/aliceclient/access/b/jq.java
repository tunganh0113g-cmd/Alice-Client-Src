package com.nnpg.aliceclient.access.b;

public record jq(String accessToken, a grant, String runtimeId) {
   private final String a;
   private final a b;
   private final String c;

   public jq(String accessToken, a grant, String runtimeId) {
      this.a = accessToken;
      this.b = grant;
      this.c = runtimeId;
   }
}
