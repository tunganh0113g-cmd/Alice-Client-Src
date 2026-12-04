package com.nnpg.aliceclient.access.b;

public record hT(byte[] compressed, int method, int expandedBytes, long checksum, int maskSalt) {
   private final byte[] a;
   private final int b;
   private final int c;
   private final long d;
   private final int e;

   private hT(byte[] compressed, int method, int expandedBytes, long checksum, int maskSalt) {
      this.a = compressed;
      this.b = method;
      this.c = expandedBytes;
      this.d = checksum;
      this.e = maskSalt;
   }
}
