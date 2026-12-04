package com.nnpg.aliceclient.access.b;

import java.time.Instant;

public record gS(
   String id,
   String pollToken,
   String codeVerifier,
   boolean verificationRequired,
   String verificationUrl,
   String deviceFingerprint,
   gb loaderProof,
   Instant expiresAt
) {
   private final String a;
   private final String b;
   private final String c;
   private final boolean d;
   private final String e;
   private final String f;
   private final gb g;
   private final Instant h;

   private gS(
      String id,
      String pollToken,
      String codeVerifier,
      boolean verificationRequired,
      String verificationUrl,
      String deviceFingerprint,
      gb loaderProof,
      Instant expiresAt
   ) {
      this.a = id;
      this.b = pollToken;
      this.c = codeVerifier;
      this.d = verificationRequired;
      this.e = verificationUrl;
      this.f = deviceFingerprint;
      this.g = loaderProof;
      this.h = expiresAt;
   }
}
