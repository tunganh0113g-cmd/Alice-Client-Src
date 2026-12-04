package com.nnpg.aliceclient.gui.sketch;

import com.nnpg.aliceclient.access.b.eh;
import com.nnpg.aliceclient.access.b.hS;
import com.nnpg.aliceclient.access.b.sM;
import com.nnpg.aliceclient.access.b.uw;
import com.nnpg.aliceclient.access.b.wc;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.hud.HudDraw;
import java.util.Arrays;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

public final class SketchDraw {
   public static final int INK = -14737633;
   public static final int MUTED = -8027526;
   public static final int PAPER = -263434;
   public static final int WHITE = -1;
   public static final int BLUE = -6501889;
   public static final int BLUE_SOFT = -3152641;
   public static final int INK_BLUE = -13672496;
   public static final int YELLOW = -3917;
   public static final int GREEN = -2690084;
   public static final int INK_GREEN = -13923765;
   public static final int PINK = -9758;
   public static final int LILAC = -1252353;
   public static final int TRACK = -1052951;
   public static final int FAINT = -3553862;
   public static final int STAR = -10163;
   public static final int HEART = -28760;
   public static final float LINE = 0.85F;
   private static final float FEATHER = 0.7F;
   private static final float FEATHER_ALPHA = 0.28F;
   private static final float EDGE_STEP = 9.0F;
   private static final float ARC_STEP = 2.5F;
   private static final float WOBBLE_PERIOD = 20.0F;
   private static final float OVERSHOOT = 3.5F;
   private static float[] buf = new float[1280];
   private static int count;
   private static float[] quadCorners = new float[2048];
   private static int[] quadColors = new int[256];
   private static int quadCount;
   private static int depth;

   private SketchDraw() {
   }

   public static void seg(DrawContext var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (var6 >>> 24 != 0 && !(var5 <= 0.0F)) {
         float var7 = var3 - var1;
         float var8 = var4 - var2;
         float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
         if (!(var9 < 0.001F)) {
            float var10 = var7 / var9;
            float var11 = var8 / var9;
            float var12 = var5 * 0.5F;
            float var13 = -var11 * var5 * 0.5F;
            float var14 = var10 * var5 * 0.5F;
            float var15 = var1 - var10 * var12;
            float var16 = var2 - var11 * var12;
            float var17 = var3 + var10 * var12;
            float var18 = var4 + var11 * var12;
            quad(var15 - var13, var16 - var14, var15 + var13, var16 + var14, var17 + var13, var18 + var14, var17 - var13, var18 - var14, var6);
            if (depth == 0) {
               flush(var0);
            }
         }
      }
   }

   public static void inkSeg(DrawContext var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      begin();
      seg(var0, var1, var2, var3, var4, var5 + 0.7F, GuiDraw.fade(var6, 0.28F));
      seg(var0, var1, var2, var3, var4, var5, var6);
      end(var0);
   }

   private static void begin() {
      depth++;
   }

   private static void end(DrawContext var0) {
      if (--depth <= 0) {
         depth = 0;
         flush(var0);
      }
   }

   private static void ensureQuads(int var0) {
      int var1 = quadCount + var0;
      if (var1 > quadColors.length) {
         int var2 = Math.max(var1, quadColors.length * 2);
         quadColors = Arrays.copyOf(quadColors, var2);
         quadCorners = Arrays.copyOf(quadCorners, var2 * 8);
      }
   }

   private static boolean strokePolyline(DrawContext var0, float[] var1, float var2, int var3) {
      if (var1 != null && var1.length >= 4) {
         float[] var4 = uw.t(var1, var2, 0.7F);
         if (var4 != null && var4.length % 8 == 0) {
            int var5 = var4.length / 8;
            if (var5 > 0 && var5 <= 65536) {
               int var9 = GuiDraw.fade(var3, 0.28F);
               ensureQuads(var5);
               System.arraycopy(var4, 0, quadCorners, quadCount * 8, var4.length);

               for (byte var7 = 0; var7 < var5; var7 += 2) {
                  quadColors[quadCount + var7] = var9;
                  quadColors[quadCount + var7 + 1] = var3;
               }

               quadCount += var5;
               if (depth == 0) {
                  flush(var0);
               }

               return true;
            }
         }

         int var8 = var1.length / 2;

         for (int var6 = 1; var6 < var8; var6++) {
            inkSeg(var0, var1[(var6 - 1) * 2], var1[(var6 - 1) * 2 + 1], var1[var6 * 2], var1[var6 * 2 + 1], var2, var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private static void quad(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      if (quadCount == quadColors.length) {
         quadColors = Arrays.copyOf(quadColors, quadCount * 2);
         quadCorners = Arrays.copyOf(quadCorners, quadCount * 16);
      }

      int var9 = quadCount * 8;
      quadCorners[var9] = var0;
      quadCorners[var9 + 1] = var1;
      quadCorners[var9 + 2] = var2;
      quadCorners[var9 + 3] = var3;
      quadCorners[var9 + 4] = var4;
      quadCorners[var9 + 5] = var5;
      quadCorners[var9 + 6] = var6;
      quadCorners[var9 + 7] = var7;
      quadColors[quadCount++] = var8;
   }

   private static void flush(DrawContext var0) {
      int var1 = quadCount;
      quadCount = 0;
      if (var1 != 0) {
         float var2 = Float.MAX_VALUE;
         float var3 = Float.MAX_VALUE;
         float var4 = -Float.MAX_VALUE;
         float var5 = -Float.MAX_VALUE;

         for (int var6 = 0; var6 < var1 * 4; var6++) {
            float var7 = quadCorners[2 * var6];
            float var8 = quadCorners[2 * var6 + 1];
            var2 = Math.min(var2, var7);
            var4 = Math.max(var4, var7);
            var3 = Math.min(var3, var8);
            var5 = Math.max(var5, var8);
         }

         Matrix3x2f var11 = new Matrix3x2f(var0.getMatrices());
         int var12 = (int)Math.floor(var2);
         int var13 = (int)Math.floor(var3);
         ScreenRect var9 = new ScreenRect(var12, var13, (int)Math.ceil(var4) - var12 + 1, (int)Math.ceil(var5) - var13 + 1).transformEachVertex(var11);
         ScreenRect var10 = var0.scissorStack.peekLast();
         if (var10 != null) {
            var9 = var9.intersection(var10);
            if (var9 == null) {
               return;
            }
         }

         var0.state.addSimpleElement(new wc(var11, Arrays.copyOf(quadCorners, var1 * 8), Arrays.copyOf(quadColors, var1), var1, var10, var9));
      }
   }

   public static void wave(DrawContext var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      begin();

      try {
         waveInner(var0, var1, var2, var3, var4, var5, var6);
      } finally {
         end(var0);
      }
   }

   private static void waveInner(DrawContext var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      waveInnerJava(var0, var1, var2, var3, var4, var5, var6);
   }

   private static void waveInnerJava(DrawContext var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      int var7 = Math.max(2, Math.round(var3 / 3.0F));
      float var8 = var1;
      float var9 = var2;

      for (int var10 = 1; var10 <= var7; var10++) {
         float var11 = (float)var10 / var7;
         float var12 = var1 + var3 * var11;
         float var13 = var2 + (float)Math.sin(var11 * var3 / 4.5F) * 0.9F + Wobble.at(var6, var12 / 12.0F) * 0.4F;
         inkSeg(var0, var8, var9, var12, var13, var4, var5);
         var8 = var12;
         var9 = var13;
      }
   }

   public static void box(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (var3 > 0 && var4 > 0) {
         if (var8 > 0 && var9 >>> 24 != 0) {
            HudDraw.roundedRect(var0, var1 + var8, var2 + var8, var3, var4, var5, var9);
         }

         if (var6 >>> 24 != 0) {
            HudDraw.roundedRect(var0, var1, var2, var3, var4, var5, var6);
         }

         if (var7 >>> 24 != 0) {
            outline(var0, var1, var2, var3, var4, var5, var7, 0.85F, var10);
         }
      }
   }

   public static void box(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      box(var0, var1, var2, var3, var4, var5, var6, var7, var8, var7, var9);
   }

   public static void outline(DrawContext var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7, int var8) {
      if (!(var3 <= 1.0F) && !(var4 <= 1.0F) && var6 >>> 24 != 0) {
         var5 = Math.max(0.0F, Math.min(var5, Math.min(var3, var4) / 2.0F));
         float var9 = Math.min(0.55F, 0.05F * Math.min(var3, var4) + 0.12F);
         roundRectPoints(var1, var2, var3, var4, var5);
         begin();

         try {
            strokeWobbly(var0, var9, var7, var6, var8, true);
            strokeWobbly(var0, var9 * 0.8F, var7 * 0.65F, GuiDraw.fade(var6, 0.55F), var8 + 7919, true);
         } finally {
            end(var0);
         }
      }
   }

   public static void ellipse(DrawContext var0, float var1, float var2, float var3, float var4, int var5, int var6, float var7, int var8) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         if (var5 >>> 24 != 0) {
            int var9 = Math.round(Math.min(var3, var4) * 2.0F);
            if (Math.abs(var3 - var4) < 0.5F) {
               HudDraw.roundedRect(var0, Math.round(var1 - var3), Math.round(var2 - var4), var9, var9, var9 / 2, var5);
            } else {
               HudDraw.roundedRect(
                  var0,
                  Math.round(var1 - var3),
                  Math.round(var2 - var4),
                  Math.round(var3 * 2.0F),
                  Math.round(var4 * 2.0F),
                  Math.round(Math.min(var3, var4)),
                  var5
               );
            }
         }

         if (var6 >>> 24 != 0) {
            float var13 = Math.min(0.45F, 0.06F * Math.min(var3, var4) + 0.1F);
            ellipsePoints(var1, var2, var3, var4, var8);
            begin();

            try {
               strokeWobbly(var0, var13, var7, var6, var8, true);
            } finally {
               end(var0);
            }
         }
      }
   }

   public static void toggle(DrawContext var0, int var1, int var2, int var3, int var4, float var5, int var6, int var7, float var8) {
      float var9 = Math.max(0.0F, Math.min(1.0F, var5));
      int var10 = GuiDraw.fade(-14737633, var8);
      int var11 = var4 / 2;
      HudDraw.roundedRect(var0, var1, var2, var3, var4, var11, GuiDraw.fade(GuiDraw.mix(var7, var6, var9), var8));
      outline(var0, var1, var2, var3, var4, var11, var10, 0.75F, Wobble.seed(var3, var4, 3));
      float var12 = var4 - 4.0F;
      float var13 = var1 + 2 + (var3 - 4 - var12) * var9 + var12 / 2.0F;
      ellipse(var0, var13, var2 + var4 / 2.0F, var12 / 2.0F, var12 / 2.0F, GuiDraw.fade(-1, var8), var10, 0.7F, Wobble.seed(var3, var4, 5));
   }

   public static void check(DrawContext var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.max(1.1F, var3 / 7.0F);
      begin();
      inkSeg(var0, var1 + var3 * 0.12F, var2 + var3 * 0.55F, var1 + var3 * 0.4F, var2 + var3 * 0.82F, var5, var4);
      inkSeg(var0, var1 + var3 * 0.4F, var2 + var3 * 0.82F, var1 + var3 * 0.92F, var2 + var3 * 0.12F, var5, var4);
      end(var0);
   }

   public static void doodle(DrawContext var0, String var1, float var2, float var3, float var4, int var5, int var6, float var7, int var8) {
      eh var9 = hS.a(var1);
      if (var9 != null && !(var4 <= 0.0F)) {
         begin();

         try {
            doodleInner(var0, var9, var2, var3, var4, var5, var6, var7, var8, Math.min(0.5F, var4 * 0.012F + 0.1F));
         } finally {
            end(var0);
         }
      }
   }

   public static void icon(DrawContext var0, String var1, float var2, float var3, float var4, int var5, int var6, float var7) {
      eh var8 = hS.a(var1);
      if (var8 != null && !(var4 <= 0.0F)) {
         begin();

         try {
            doodleInner(var0, var8, var2, var3, var4, var5, var6, var7, 0, 0.0F);
         } finally {
            end(var0);
         }
      }
   }

   private static void doodleInner(DrawContext var0, eh var1, float var2, float var3, float var4, int var5, int var6, float var7, int var8, float var9) {
      float var10 = var4 / 64.0F;
      if (var6 >>> 24 != 0) {
         float var11 = Math.max(0.5F, 0.5F / var10);

         for (sM var13 : var1.a()) {
            if (var13.e()) {
               float var14 = Float.MAX_VALUE;
               float var15 = -Float.MAX_VALUE;

               for (int var16 = 0; var16 < var13.a(); var16++) {
                  var14 = Math.min(var14, var13.c(var16));
                  var15 = Math.max(var15, var13.c(var16));
               }

               float var28 = var11 * var10 + 0.08F;

               for (float var17 = var14 + var11 / 2.0F; var17 < var15; var17 += var11) {
                  float[] var18 = eh.h(var13, var17);

                  for (byte var19 = 0; var19 + 1 < var18.length; var19 += 2) {
                     float var20 = var2 + var18[var19] * var10;
                     float var21 = var2 + var18[var19 + 1] * var10;
                     float var22 = var3 + var17 * var10;
                     if (var21 - var20 > 0.05F) {
                        seg(var0, var20 + var28 / 2.0F, var22, var21 - var28 / 2.0F, var22, var28, var6);
                     }
                  }
               }
            }
         }
      }

      if (var5 >>> 24 != 0) {
         int var23 = 0;

         for (sM var25 : var1.a()) {
            int var26 = var8 + 31 * var23++;
            float[] var27 = uw.r(var25.d(), var25.e(), var2, var3, var10, var9, var26);
            if (var27 != null) {
               if (var27.length >= 4) {
                  strokePolyline(var0, var27, var7, var5);
               }
            } else {
               polyPoints(var25, var2, var3, var10);
               strokeWobbly(var0, var9, var7, var5, var26, false);
            }
         }
      }
   }

   public static void logo(DrawContext var0, String var1, float var2, float var3, float var4, float var5) {
      int var6 = GuiDraw.fade(-14737633, var5);
      int var7 = GuiDraw.fade(-1, var5);
      if (var6 >>> 24 >= 8) {
         Matrix3x2fStack var8 = var0.getMatrices();
         var8.pushMatrix();
         var8.translate(var2, var3);
         var8.scale(var4, var4);
         float var9 = 0.75F / var4 * 1.4F;
         float[][] var10 = new float[][]{
            {-var9, 0.0F},
            {var9, 0.0F},
            {0.0F, -var9},
            {0.0F, var9},
            {-var9, -var9},
            {var9, var9},
            {-var9, var9},
            {var9, -var9},
            {2.0F * var9, 2.0F * var9},
            {2.6F * var9, 2.6F * var9},
            {1.6F * var9, 2.6F * var9},
            {2.6F * var9, 1.6F * var9}
         };

         for (float[] var14 : var10) {
            var8.pushMatrix();
            var8.translate(var14[0], var14[1]);
            UiFont.drawMagnified(var0, var1, 0, 0, var6, true, var4);
            var8.popMatrix();
         }

         UiFont.drawMagnified(var0, var1, 0, 0, var7, true, var4);
         var8.popMatrix();
      }
   }

   private static void ensure(int var0) {
      if (buf.length < var0 * 5) {
         buf = new float[var0 * 5 * 2];
      }
   }

   private static void put(float var0, float var1, float var2, float var3) {
      ensure(count + 1);
      float var4 = 0.0F;
      if (count > 0) {
         int var5 = (count - 1) * 5;
         float var6 = var0 - buf[var5];
         float var7 = var1 - buf[var5 + 1];
         var4 = buf[var5 + 4] + (float)Math.sqrt(var6 * var6 + var7 * var7);
      }

      int var8 = count * 5;
      buf[var8] = var0;
      buf[var8 + 1] = var1;
      buf[var8 + 2] = var2;
      buf[var8 + 3] = var3;
      buf[var8 + 4] = var4;
      count++;
   }

   private static void edge(float var0, float var1, float var2, float var3, float var4, float var5, boolean var6) {
      float var7 = (float)Math.hypot(var2 - var0, var3 - var1);
      int var8 = Math.max(1, (int)Math.ceil(var7 / 9.0F));

      for (int var9 = var6 ? 0 : 1; var9 <= var8; var9++) {
         float var10 = (float)var9 / var8;
         put(var0 + (var2 - var0) * var10, var1 + (var3 - var1) * var10, var4, var5);
      }
   }

   private static void corner(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 <= 0.01F)) {
         int var5 = Math.max(2, Math.round(var2 * (float) Math.PI / 2.0F / 2.5F));

         for (int var6 = 1; var6 <= var5; var6++) {
            double var7 = var3 + (double)((var4 - var3) * var6) / var5;
            float var9 = (float)Math.cos(var7);
            float var10 = (float)Math.sin(var7);
            put(var0 + var9 * var2, var1 + var10 * var2, var9, var10);
         }
      }
   }

   private static void roundRectPoints(float var0, float var1, float var2, float var3, float var4) {
      count = 0;
      float var5 = (float) (Math.PI / 2);
      edge(var0 + var4, var1, var0 + var2 - var4, var1, 0.0F, -1.0F, true);
      corner(var0 + var2 - var4, var1 + var4, var4, -var5, 0.0F);
      edge(var0 + var2, var1 + var4, var0 + var2, var1 + var3 - var4, 1.0F, 0.0F, false);
      corner(var0 + var2 - var4, var1 + var3 - var4, var4, 0.0F, var5);
      edge(var0 + var2 - var4, var1 + var3, var0 + var4, var1 + var3, 0.0F, 1.0F, false);
      corner(var0 + var4, var1 + var3 - var4, var4, var5, 2.0F * var5);
      edge(var0, var1 + var3 - var4, var0, var1 + var4, -1.0F, 0.0F, false);
      corner(var0 + var4, var1 + var4, var4, 2.0F * var5, 3.0F * var5);
      float var6 = Math.min(3.5F, Math.max(0.0F, var2 - 2.0F * var4));
      if (var6 > 0.0F) {
         edge(var0 + var4, var1, var0 + var4 + var6, var1, 0.0F, -1.0F, false);
      }
   }

   private static void ellipsePoints(float var0, float var1, float var2, float var3, int var4) {
      count = 0;
      float var5 = (float)(Math.PI * (3.0F * (var2 + var3) - Math.sqrt((3.0F * var2 + var3) * (var2 + 3.0F * var3))));
      int var6 = Math.max(10, Math.round(var5 / 2.5F));
      double var7 = (Wobble.lattice(var4, 99) + 1.0F) * Math.PI;
      double var9 = 6.633185307179586;
      int var11 = Math.round(var6 * (float)(var9 / (Math.PI * 2)));

      for (int var12 = 0; var12 <= var11; var12++) {
         double var13 = var7 + var9 * var12 / var11;
         float var15 = (float)Math.cos(var13);
         float var16 = (float)Math.sin(var13);
         put(var0 + var15 * var2, var1 + var16 * var3, var15, var16);
      }
   }

   private static void polyPoints(sM var0, float var1, float var2, float var3) {
      count = 0;
      int var4 = var0.a();
      int var5 = var0.e() ? var4 + 1 : var4;

      for (int var6 = 0; var6 < var5; var6++) {
         int var7 = var6 % var4;
         int var8 = var0.e() ? (var7 - 1 + var4) % var4 : Math.max(0, var7 - 1);
         int var9 = var0.e() ? (var7 + 1) % var4 : Math.min(var4 - 1, var7 + 1);
         float var10 = var0.b(var9) - var0.b(var8);
         float var11 = var0.c(var9) - var0.c(var8);
         float var12 = (float)Math.sqrt(var10 * var10 + var11 * var11);
         float var13 = var12 < 1.0E-4F ? 0.0F : var11 / var12;
         float var14 = var12 < 1.0E-4F ? 0.0F : -var10 / var12;
         put(var1 + var0.b(var7) * var3, var2 + var0.c(var7) * var3, var13, var14);
      }
   }

   private static void strokeWobbly(DrawContext var0, float var1, float var2, int var3, int var4, boolean var5) {
      if (count >= 2) {
         float var6 = buf[(count - 1) * 5 + 4];
         float var7 = Math.max(1.0F, var6 - (var5 ? 3.5F : 0.0F));
         float var8 = 0.0F;
         float var9 = 0.0F;

         for (int var10 = 0; var10 < count; var10++) {
            int var11 = var10 * 5;
            float var12 = buf[var11 + 4];
            float var13 = var1 * Wobble.at(var4, var12 / 20.0F);
            if (var5 && var12 > var7) {
               var13 += (var12 - var7) / 3.5F * 0.7F;
            }

            float var14 = buf[var11] + buf[var11 + 2] * var13;
            float var15 = buf[var11 + 1] + buf[var11 + 3] * var13;
            if (var10 > 0) {
               inkSeg(var0, var8, var9, var14, var15, var2, var3);
            }

            var8 = var14;
            var9 = var15;
         }
      }
   }
}
