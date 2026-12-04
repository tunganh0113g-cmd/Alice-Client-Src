package com.nnpg.aliceclient.core.event.events;

import net.minecraft.client.gui.DrawContext;

public final class Render2DEvent {
   private static final Render2DEvent INSTANCE = new Render2DEvent();
   public DrawContext drawContext;
   public int screenWidth;
   public int screenHeight;
   public double frameTime;
   public float tickDelta;

   private Render2DEvent() {
   }

   public static Render2DEvent get(DrawContext var0, int var1, int var2, double var3, float var5) {
      INSTANCE.drawContext = var0;
      INSTANCE.screenWidth = var1;
      INSTANCE.screenHeight = var2;
      INSTANCE.frameTime = var3;
      INSTANCE.tickDelta = var5;
      return INSTANCE;
   }
}
