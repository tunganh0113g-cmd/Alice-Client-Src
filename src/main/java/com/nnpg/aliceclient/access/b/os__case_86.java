package com.nnpg.aliceclient.access.b;

public record os(String name, int method, int dataOffset, int compressedSize, int size, long checksum, int localOffset, int localEnd) {
   private final String a;
   private final int b;
   private final int c;
   private final int d;
   private final int e;
   private final long f;
   private final int g;
   private final int h;

   public os(String name, int method, int dataOffset, int compressedSize, int size, long checksum, int localOffset, int localEnd) {
      this.a = name;
      this.b = method;
      this.c = dataOffset;
      this.d = compressedSize;
      this.e = size;
      this.f = checksum;
      this.g = localOffset;
      this.h = localEnd;
   }
}
