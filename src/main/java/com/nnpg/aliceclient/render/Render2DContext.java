package com.nnpg.aliceclient.render;

import net.minecraft.client.gui.DrawContext;

public final class Render2DContext {
   private static DrawContext current;

   private Render2DContext() {
   }

   public static DrawContext current() {
      return current;
   }

   public static void set(DrawContext var0) {
      current = var0;
   }
}
