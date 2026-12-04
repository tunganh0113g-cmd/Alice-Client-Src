package com.nnpg.aliceclient.access.b;

import java.util.List;

public record hN(List<kh> items, int hidden, String more, int moreX, int moreWidth, int width) {
   private final List<kh> a;
   private final int b;
   private final String c;
   private final int d;
   private final int e;
   private final int f;

   public hN(List<kh> items, int hidden, String more, int moreX, int moreWidth, int width) {
      this.a = items;
      this.b = hidden;
      this.c = more;
      this.d = moreX;
      this.e = moreWidth;
      this.f = width;
   }
}
