package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.Module;

public record nl(Module module, int x, int y, int w, int h) {
   private final Module a;
   private final int b;
   private final int c;
   private final int d;
   private final int e;

   private nl(Module module, int x, int y, int w, int h) {
      this.a = module;
      this.b = x;
      this.c = y;
      this.d = w;
      this.e = h;
   }
}
