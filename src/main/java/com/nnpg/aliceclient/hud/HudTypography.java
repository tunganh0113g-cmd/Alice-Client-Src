package com.nnpg.aliceclient.hud;

import com.nnpg.aliceclient.gui.UiFont;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;

public final class HudTypography {
   private HudTypography() {
   }

   public static int width(String var0) {
      return UiFont.width(var0);
   }

   public static int width(StringVisitable var0) {
      return MinecraftClient.getInstance().textRenderer.getWidth(var0);
   }

   public static int width(OrderedText var0) {
      return MinecraftClient.getInstance().textRenderer.getWidth(var0);
   }

   public static String trim(String var0, int var1) {
      return UiFont.trimToWidth(var0, Math.max(0, var1), false);
   }

   public static void draw(DrawContext var0, String var1, int var2, int var3, int var4) {
      if (var4 >>> 24 >= 8) {
         UiFont.draw(var0, var1, var2, var3, var4, false);
      }
   }

   public static void draw(DrawContext var0, Text var1, int var2, int var3, int var4) {
      if (var4 >>> 24 >= 8) {
         var0.drawText(MinecraftClient.getInstance().textRenderer, var1, var2, var3, var4, false);
      }
   }

   public static void draw(DrawContext var0, OrderedText var1, int var2, int var3, int var4) {
      if (var4 >>> 24 >= 8) {
         var0.drawText(MinecraftClient.getInstance().textRenderer, var1, var2, var3, var4, false);
      }
   }

   public static void centered(DrawContext var0, String var1, int var2, int var3, int var4) {
      draw(var0, var1, var2 - width(var1) / 2, var3, var4);
   }
}
