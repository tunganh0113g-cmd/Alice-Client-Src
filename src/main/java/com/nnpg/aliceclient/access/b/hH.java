package com.nnpg.aliceclient.access.b;

import java.util.List;

public record hH(String accessToken, String runtimeId, String payloadRevision, String entrypoint, List<String> watermarks, String sha256, long size) {
   private final String a;
   private final String b;
   private final String c;
   private final String d;
   private final List<String> e;
   private final String f;
   private final long g;

   public hH(String accessToken, String runtimeId, String payloadRevision, String entrypoint, List<String> watermarks, String sha256, long size) {
      this.a = accessToken;
      this.b = runtimeId;
      this.c = payloadRevision;
      this.d = entrypoint;
      this.e = watermarks;
      this.f = sha256;
      this.g = size;
   }
}
