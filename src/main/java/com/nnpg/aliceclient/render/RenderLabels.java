package com.nnpg.aliceclient.render;

import java.util.function.Supplier;

public final class RenderLabels {
   private RenderLabels() {
   }

   public static Supplier<String> fixed(String var0) {
      return () -> var0;
   }
}
