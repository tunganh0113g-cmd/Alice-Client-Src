package com.nnpg.aliceclient.hud;

import com.nnpg.aliceclient.access.b.oV;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import java.util.function.IntSupplier;
import net.minecraft.client.gui.DrawContext;

public final class HudDraw {
   public static final HudDraw.BorderPainter ACCENT_BORDER = (var0, var1, var2, var3, var4, var5, var6) -> {
      int var7 = GuiSettings.get().accent.get().getPacked();
      int var8 = (var7 >>> 24 & 0xFF) * Math.max(0, Math.min(255, var6)) / 255;
      roundedBorder(var0, var1, var2, var3, var4, var5, 1, withAlpha(var7 & 16777215, var8));
   };
   public static final int DEFAULT_BACKGROUND = 1119515;
   private static final IntSupplier DEFAULT_BACKGROUND_SUPPLIER = () -> 1119515;
   private static volatile HudDraw.BorderPainter borderPainter = ACCENT_BORDER;
   private static volatile HudDraw.FramePainter framePainter;
   private static volatile IntSupplier background = DEFAULT_BACKGROUND_SUPPLIER;

   private HudDraw() {
   }

   public static void setBorderPainter(HudDraw.BorderPainter var0) {
      borderPainter = var0 == null ? ACCENT_BORDER : var0;
   }

   public static void setFramePainter(HudDraw.FramePainter var0) {
      framePainter = var0;
   }

   public static void setBackground(IntSupplier var0) {
      background = var0 == null ? DEFAULT_BACKGROUND_SUPPLIER : var0;
   }

   public static int background() {
      return background.getAsInt() & 16777215;
   }

   public static int inset(int var0, int var1, int var2) {
      if (var2 > 0 && var2 <= 4096) {
         Integer var3 = oV.e(var0, var1, var2);
         if (var3 != null) {
            return var3;
         }
      }

      return insetJava(var0, var1, var2);
   }

   public static int insetJava(int var0, int var1, int var2) {
      if (var2 > 0 && var1 > 0) {
         var2 = Math.min(var2, var1 / 2);
         int var3;
         if (var0 < var2) {
            var3 = var2 - var0;
         } else {
            if (var0 < var1 - var2) {
               return 0;
            }

            var3 = var0 - (var1 - var2) + 1;
         }

         double var4 = var2 - Math.sqrt(Math.max(0.0, var2 * var2 - (var3 - 0.5) * (var3 - 0.5)));
         return (int)Math.round(var4);
      } else {
         return 0;
      }
   }

   public static void roundedRect(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 > 0 && var4 > 0 && var6 >>> 24 != 0) {
         var5 = Math.min(var5, Math.min(var3, var4) / 2);
         if (var5 <= 0) {
            var0.fill(var1, var2, var1 + var3, var2 + var4, var6);
         } else {
            var0.fill(var1, var2 + var5, var1 + var3, var2 + var4 - var5, var6);

            for (int var7 = 0; var7 < var5; var7++) {
               int var8 = inset(var7, var4, var5);
               var0.fill(var1 + var8, var2 + var7, var1 + var3 - var8, var2 + var7 + 1, var6);
               int var9 = var4 - 1 - var7;
               var0.fill(var1 + var8, var2 + var9, var1 + var3 - var8, var2 + var9 + 1, var6);
            }
         }
      }
   }

   public static void roundedBorder(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var3 > 0 && var4 > 0 && var6 > 0 && var7 >>> 24 != 0) {
         if (var3 > var6 * 2 && var4 > var6 * 2) {
            var5 = Math.min(var5, Math.min(var3, var4) / 2);
            int var8 = var4 - 2 * var6;
            int var9 = Math.max(0, var5 - var6);

            for (int var10 = 0; var10 < var4; var10++) {
               int var11 = Math.max(var5, var6);
               if (var10 >= var11 && var10 < var4 - var11) {
                  var0.fill(var1, var2 + var10, var1 + var6, var2 + var4 - var11, var7);
                  var0.fill(var1 + var3 - var6, var2 + var10, var1 + var3, var2 + var4 - var11, var7);
                  var10 = var4 - var11 - 1;
               } else {
                  int var12 = inset(var10, var4, var5);
                  if (var10 >= var6 && var10 < var4 - var6 && var8 > 0) {
                     int var13 = var6 + inset(var10 - var6, var8, var9);
                     var0.fill(var1 + var12, var2 + var10, var1 + var13, var2 + var10 + 1, var7);
                     var0.fill(var1 + var3 - var13, var2 + var10, var1 + var3 - var12, var2 + var10 + 1, var7);
                  } else {
                     var0.fill(var1 + var12, var2 + var10, var1 + var3 - var12, var2 + var10 + 1, var7);
                  }
               }
            }
         } else {
            roundedRect(var0, var1, var2, var3, var4, var5, var7);
         }
      }
   }

   public static void panel(DrawContext var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6, int var7) {
      HudDraw.FramePainter var8 = framePainter;
      if (var8 == null || !var8.paint(var0, var1, var2, var3, var4, var6, var7)) {
         int var9 = var7 * Math.max(0, Math.min(255, var4)) / 255;
         if (var6 && var9 > 0) {
            GuiDraw.shadow(var0, 0, 1, var1, var2, var3, var9 / 255.0F * 0.7F);
         }

         roundedRect(var0, 0, 0, var1, var2, var3, withAlpha(background(), var9));
         if (var9 > 0) {
            roundedBorder(var0, 1, 1, var1 - 2, var2 - 2, Math.max(0, var3 - 1), 1, withAlpha(16777215, var9 * 12 / 255));
         }

         if (var5) {
            borderPainter.paint(var0, 0, 0, var1, var2, var3, var7);
         }
      }
   }

   public static int withAlpha(int var0, int var1) {
      return Math.max(0, Math.min(255, var1)) << 24 | var0 & 16777215;
   }

   @FunctionalInterface
   public interface BorderPainter {
      void paint(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7);
   }

   @FunctionalInterface
   public interface FramePainter {
      boolean paint(DrawContext var1, int var2, int var3, int var4, int var5, boolean var6, int var7);
   }
}
