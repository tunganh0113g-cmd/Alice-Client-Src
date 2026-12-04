package com.nnpg.aliceclient.bridge.builtin;

import com.nnpg.aliceclient.utils.ReportOnce;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
public final class ShulkerPeekBridge {
   private static volatile ShulkerPeekBridge.Renderer renderer;
   private static volatile ShulkerPeekBridge.ClickHandler clickHandler;
private ShulkerPeekBridge() {
   }

   public static void install(ShulkerPeekBridge.Renderer var0, ShulkerPeekBridge.ClickHandler var1) {
      renderer = var0;
      clickHandler = var1;
   }

   public static void uninstall(ShulkerPeekBridge.Renderer var0) {
      if (renderer == var0) {
         renderer = null;
         clickHandler = null;
      }
   }

   public static boolean click(HandledScreen<?> var0, double var1, double var3, int var5) {
      ShulkerPeekBridge.ClickHandler var6 = clickHandler;
      if (var6 == null) {
         return false;
      }

      try {
         return var6.click(var0, var1, var3, var5);
      } catch (RuntimeException var8) {
         ReportOnce.report("shulker-peek click", var8);
         return false;
      }
   }

   public static void render(HandledScreen<?> var0, DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, Slot var8) {
      ShulkerPeekBridge.Renderer var9 = renderer;
      if (var9 != null) {
         try {
            var9.render(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         } catch (RuntimeException var11) {
            ReportOnce.report("shulker-peek render", var11);
         }
      }
   }

public interface ClickHandler {
      boolean click(HandledScreen<?> var1, double var2, double var4, int var6);
   }

   public interface Renderer {
      void render(HandledScreen<?> var1, DrawContext var2, int var3, int var4, int var5, int var6, int var7, int var8, Slot var9);
   }
}
