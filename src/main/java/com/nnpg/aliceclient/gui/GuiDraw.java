package com.nnpg.aliceclient.gui;

import com.nnpg.aliceclient.access.b.ey;
import com.nnpg.aliceclient.access.b.hS;
import com.nnpg.aliceclient.access.b.mb;
import com.nnpg.aliceclient.access.b.og;
import com.nnpg.aliceclient.gui.sketch.SketchDraw;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.hud.HudDraw;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
public final class GuiDraw {
   public static final String ELLIPSIS = "…";
   public static final int KNOB = -855308;
   public static final int FAVOURITE = -1920952;
   private static final int TOOLTIP_PAD = 5;
   private static final int TOOLTIP_LINE_GAP = 2;
   private static final int TOOLTIP_OFFSET = 10;
   private static final int KEYCAP_PAD = 3;
   private static boolean sketch;
   @GeneratedField
   private static String[] dO0XeDNuvKFmB54y = new String[3];

   private GuiDraw() {
   }

   public static boolean useStyle(GuiTheme var0) {
      boolean var1 = sketch;
      sketch = var0 != null && var0.sketch();
      return var1;
   }

   public static void restoreStyle(boolean var0) {
      sketch = var0;
   }

   public static boolean sketch() {
      return sketch;
   }

   public static int mix(int var0, int var1, float var2) {
      return ey.c(var0, var1, var2);
   }

   public static int mixJava(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = var0 >>> 24;
      int var5 = var0 >> 16 & 0xFF;
      int var6 = var0 >> 8 & 0xFF;
      int var7 = var0 & 0xFF;
      int var8 = var1 >>> 24;
      int var9 = var1 >> 16 & 0xFF;
      int var10 = var1 >> 8 & 0xFF;
      int var11 = var1 & 0xFF;
      return Math.round(var4 + (var8 - var4) * var3) << 24
         | Math.round(var5 + (var9 - var5) * var3) << 16
         | Math.round(var6 + (var10 - var6) * var3) << 8
         | Math.round(var7 + (var11 - var7) * var3);
   }

   public static int fade(int var0, float var1) {
      return ey.e(var0, var1);
   }

   public static int fadeJava(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   public static int withAlpha(int var0, int var1) {
      return ey.g(var0, var1);
   }

   public static int withAlphaJava(int var0, int var1) {
      return Math.max(0, Math.min(255, var1)) << 24 | var0 & 16777215;
   }

   public static void brandMark(DrawContext var0, int var1, int var2, int var3) {
      for (int var4 = 0; var4 < 10; var4++) {
         int var5 = var4 / 2;
         var0.fill(var1 + 4 - var5, var2 + var4, var1 + 6 - var5, var2 + var4 + 1, var3);
         var0.fill(var1 + 4 + var5, var2 + var4, var1 + 6 + var5, var2 + var4 + 1, var3);
      }

      var0.fill(var1 + 2, var2 + 6, var1 + 8, var2 + 8, var3);
   }

   public static void categoryIcon(DrawContext var0, String var1, int var2, int var3, int var4) {
      SketchDraw.icon(var0, hS.c(var1), var2 - 1, var3 - 1, 14.0F, var4, 0, 1.0F);
   }

   public static void roundedRect(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      HudDraw.roundedRect(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void roundedBorder(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (sketch) {
         SketchDraw.outline(var0, var1, var2, var3, var4, var5, var6, 0.8F, Wobble.seed(var3, var4, var1));
      } else {
         HudDraw.roundedBorder(var0, var1, var2, var3, var4, var5, 1, var6);
      }
   }

   public static void shadow(DrawContext var0, int var1, int var2, int var3, int var4, int var5, float var6) {
      if (!(var6 <= 0.0F)) {
         if (sketch) {
            int var11 = var6 >= 0.9F ? 4 : 2;
            roundedRect(var0, var1 + var11, var2 + var11, var3, var4, var5, fade(-14737633, Math.min(1.0F, var6)));
         } else {
            int[] var7 = ey.o(var1, var2, var3, var4, var5, var6);
            if (var7 != null) {
               int var12 = var7.length / 6;

               for (int var13 = 0; var13 < var12; var13++) {
                  int var10 = var13 * 6;
                  roundedRect(var0, var7[var10], var7[var10 + 1], var7[var10 + 2], var7[var10 + 3], var7[var10 + 4], var7[var10 + 5]);
               }
            } else {
               for (int var8 = 4; var8 >= 1; var8--) {
                  int var9 = Math.round(var6 * (34 - var8 * 6));
                  roundedRect(var0, var1 - var8, var2 - var8 + 2, var3 + 2 * var8, var4 + 2 * var8, var5 + var8, withAlpha(0, var9));
               }
            }
         }
      }
   }

   public static void toggle(DrawContext var0, int var1, int var2, int var3, int var4, float var5, int var6, int var7, int var8) {
      if (sketch) {
         SketchDraw.toggle(var0, var1, var2, var3, var4, var5, var6 | 0xFF000000, var7 | 0xFF000000, (var8 >>> 24) / 255.0F);
      } else {
         int[] var9 = ey.n(var1, var2, var3, var4, var5, var6, var7, var8);
         if (var9 != null) {
            roundedRect(var0, var1, var2, var3, var4, var9[0], var9[1]);
            roundedRect(var0, var9[3], var9[4], var9[2], var9[2], var9[5], var9[6]);
         } else {
            int var10 = var4 / 2;
            float var11 = Math.max(0.0F, Math.min(1.0F, var5));
            roundedRect(var0, var1, var2, var3, var4, var10, mix(var7, var6, var11));
            int var12 = var4 - 2;
            int var13 = var1 + 1 + Math.round((var3 - 2 - var12) * var11);
            roundedRect(var0, var13, var2 + 1, var12, var12, var12 / 2, mix(mix(var8, var7, 0.45F), var8, var11));
         }
      }
   }

   public static void toggle(DrawContext var0, int var1, int var2, int var3, int var4, float var5, GuiTheme var6, float var7) {
      if (var6 instanceof og) {
         mb.h(var0, var1, var2, var3, var4, var5, var7);
      } else if (var6.sketch()) {
         SketchDraw.toggle(var0, var1, var2, var3, var4, var5, var6.moduleOn(), var6.moduleOff(), var7);
      } else {
         toggle(var0, var1, var2, var3, var4, var5, fade(var6.moduleOn(), var7), fade(var6.moduleOff(), var7), fade(-855308, var7));
      }
   }

   public static void scrollbar(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var4 > var3 && var3 > 4) {
         int[] var7 = ey.m(var2, var3, var4, var5);
         int var8;
         int var9;
         if (var7 != null) {
            if (var7[0] == 0) {
               return;
            }

            var9 = var7[1];
            var8 = var7[2];
         } else {
            var8 = Math.max(12, var3 * var3 / var4);
            int var10 = var3 - var8;
            int var11 = var4 - var3;
            var9 = var2 + (var11 <= 0 ? 0 : Math.round((float)var10 * var5 / var11));
         }

         if (sketch) {
            SketchDraw.inkSeg(var0, var1 + 1, var9 + 1, var1 + 1.4F, var9 + var8 - 1, 1.3F, var6);
         } else {
            roundedRect(var0, var1, var9, 2, var8, 1, var6);
         }
      }
   }

   public static int keycapWidth(String var0) {
      return UiFont.width(var0) + 6;
   }

   public static int keycap(DrawContext var0, String var1, int var2, int var3, int var4, GuiTheme var5, float var6) {
      int var7 = keycapWidth(var1);
      roundedBorder(var0, var2, var3, var7, var4, Math.min(2, var5.controlRadius()), fade(var5.border(), var6));
      int var8 = fade(var5.textMuted(), var6);
      if (var8 >>> 24 >= 8) {
         UiFont.draw(var0, var1, var2 + 3, var3 + (var4 - UiFont.lineHeight()) / 2 + 1, var8, false);
      }

      return var7;
   }

   public static List<String[]> pp$04bd8b2c$tooltipLines(String var0, int var1) {
      ArrayList var2 = new ArrayList();
      if (var0 != null && !var0.isEmpty()) {
         String[] var3 = var0.split(dO0XeDNuvKFmB54y[0]);

         for (int var4 = 0; var4 < var3.length; var4++) {
            List var5 = UiFont.wrap(var3[var4], Math.max(20, var1));
            if (var5.isEmpty()) {
               var5 = List.of("");
            }

            for (String var7 : var5) {
               var2.add(new String[]{Integer.toString(var4), var7});
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public static void tooltip(DrawContext var0, String var1, int var2, int var3, int var4, int var5, GuiTheme var6) {
      int var7 = ey.p(var4);
      List var8 = pp$04bd8b2c$tooltipLines(var1, var7);
      if (!var8.isEmpty()) {
         int var9 = UiFont.lineHeight();
         int var10 = 0;

         for (String[] var12 : var8) {
            var10 = Math.max(var10, UiFont.width(var12[1]));
         }

         int[] var15 = ey.r(var2, var3, var4, var5, var10, var8.size(), var9);
         int var13;
         int var14;
         int var20;
         int var22;
         if (var15 != null) {
            var20 = var15[0];
            var22 = var15[1];
            var13 = var15[2];
            var14 = var15[3];
         } else {
            var13 = var10 + 10;
            var14 = var8.size() * var9 + (var8.size() - 1) * 2 + 10;
            var20 = var2 + 10;
            if (var20 + var13 > var4 - 2) {
               var20 = var2 - 10 - var13;
            }

            var20 = Math.max(2, Math.min(var20, var4 - 2 - var13));
            var22 = Math.max(2, Math.min(var3 - 4, var5 - 2 - var14));
         }

         var0.createNewRootLayer();
         boolean var16 = useStyle(var6);

         try {
            drawTooltip(var0, var8, var20, var22, var13, var14, var6);
         } finally {
            restoreStyle(var16);
         }
      }
   }

   private static void drawTooltip(DrawContext var0, List<String[]> var1, int var2, int var3, int var4, int var5, GuiTheme var6) {
      int var7 = UiFont.lineHeight();
      int var8 = var6.controlRadius() + 1;
      shadow(var0, var2, var3, var4, var5, var8, 0.5F);
      roundedRect(var0, var2, var3, var4, var5, var8, withAlpha(var6.titleBar(), 255));
      roundedBorder(var0, var2, var3, var4, var5, var8, var6.border());
      int var9 = var3 + 5 + 1;

      for (String[] var11 : var1) {
         int var12 = dO0XeDNuvKFmB54y[2].equals(var11[0]) ? var6.text() : var6.textMuted();
         UiFont.draw(var0, var11[1], var2 + 5, var9, var12, false);
         var9 += var7 + 2;
      }
   }

   public static String ellipsize(String var0, int var1) {
      return ellipsize(var0, var1, false);
   }

   public static String ellipsize(String var0, int var1, boolean var2) {
      if (var0 != null && !var0.isEmpty() && var1 > 0) {
         if (UiFont.width(var0, var2) <= var1) {
            return var0;
         }

         int var3 = var1 - UiFont.width(dO0XeDNuvKFmB54y[1], var2);
         return var3 <= 0 ? "" : UiFont.trimToWidth(var0, var3, var2).stripTrailing() + dO0XeDNuvKFmB54y[1];
      } else {
         return "";
      }
   }

   static {
      _uTVvY1W7zpn6zxc/* $VF was: 6uTVvY1W7zpn6zxc */();
   }

   @GeneratedMethod
   private static String _iLyvw1SPLC6RIkZ/* $VF was: 0iLyvw1SPLC6RIkZ */(char[] var0, long var1, int var3) {
      int var4 = 870821696 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   @GeneratedMethod
   private static void _uTVvY1W7zpn6zxc/* $VF was: 6uTVvY1W7zpn6zxc */() {
      dO0XeDNuvKFmB54y[0] = _iLyvw1SPLC6RIkZ/* $VF was: 0iLyvw1SPLC6RIkZ */(new char[]{'ീ'}, 6214L, -1969800218);
      dO0XeDNuvKFmB54y[1] = _iLyvw1SPLC6RIkZ/* $VF was: 0iLyvw1SPLC6RIkZ */(new char[]{'౮'}, 68081L, -2004109628);
      dO0XeDNuvKFmB54y[2] = _iLyvw1SPLC6RIkZ/* $VF was: 0iLyvw1SPLC6RIkZ */(new char[]{'⅄'}, 9513L, 1395934994);
   }
}
