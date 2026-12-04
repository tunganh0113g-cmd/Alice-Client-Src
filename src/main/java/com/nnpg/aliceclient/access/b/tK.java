package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;

public record tK(AttachmentScope.Reference<Module> module, int left, int top, int right, int bottom) {
   private final AttachmentScope.Reference<Module> a;
   private final int b;
   private final int c;
   private final int d;
   private final int e;

   private tK(AttachmentScope.Reference<Module> module, int left, int top, int right, int bottom) {
      this.a = module;
      this.b = left;
      this.c = top;
      this.d = right;
      this.e = bottom;
   }
}
