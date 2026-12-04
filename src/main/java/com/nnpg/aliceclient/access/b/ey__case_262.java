package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ey {
   public static final int a = 65536;
   private static volatile boolean b;
private ey() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2GuiDraw.linkage", var0);
   }

   public static int c(int var0, int var1, float var2) {
      if (a()) {
         try {
            return a(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2GuiDraw.mix", var5);
         }
      }

      return d(var0, var1, var2);
   }

   public static int d(int var0, int var1, float var2) {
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

   public static int e(int var0, float var1) {
      if (a()) {
         try {
            return b(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeN12W2GuiDraw.fade", var4);
         }
      }

      return f(var0, var1);
   }

   public static int f(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   public static int g(int var0, int var1) {
      if (a()) {
         try {
            return c(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeN12W2GuiDraw.withAlpha", var4);
         }
      }

      return h(var0, var1);
   }

   public static int h(int var0, int var1) {
      return Math.max(0, Math.min(255, var1)) << 24 | var0 & 16777215;
   }

   public static int i(int var0, int var1) {
      if (a()) {
         try {
            return d(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeN12W2GuiDraw.scrollbarThumb", var4);
         }
      }

      return j(var0, var1);
   }

   public static int j(int var0, int var1) {
      return var1 > var0 && var0 > 4 ? Math.max(12, var0 * var0 / var1) : 0;
   }

   public static int k(int var0, int var1, int var2, int var3) {
      if (a()) {
         try {
            return e(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeN12W2GuiDraw.scrollbarThumbY", var6);
         }
      }

      return l(var0, var1, var2, var3);
   }

   public static int l(int var0, int var1, int var2, int var3) {
      if (var2 > var1 && var1 > 4) {
         int var4 = Math.max(12, var1 * var1 / var2);
         int var5 = var1 - var4;
         int var6 = var2 - var1;
         return var0 + (var6 <= 0 ? 0 : Math.round((float)var5 * var3 / var6));
      } else {
         return var0;
      }
   }

   public static int[] m(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         int[] var4 = f(var0, var1, var2, var3);
         if (var4 != null && var4.length == 3) {
            return var4;
         }

         ReportOnce.report("GuiDraw.scrollbarLayout native result", new IllegalStateException("unexpected scrollbarLayoutNative length: " + (var4 == null ? -1 : var4.length)));
         return null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (RuntimeException var6) {
         ReportOnce.report("GuiDraw.scrollbarLayout native", var6);
         return null;
      }
   }

   public static int[] n(int var0, int var1, int var2, int var3, float var4, int var5, int var6, int var7) {
      if (!a()) {
         return null;
      }

      try {
         int[] var8 = g(var0, var1, var2, var3, var4, var5, var6, var7);
         if (var8 != null && var8.length == 7) {
            return var8;
         }

         ReportOnce.report("GuiDraw.toggleLayout native result", new IllegalStateException("unexpected toggleLayoutNative length: " + (var8 == null ? -1 : var8.length)));
         return null;
      } catch (LinkageError var9) {
         b(var9);
         return null;
      } catch (RuntimeException var10) {
         ReportOnce.report("GuiDraw.toggleLayout native", var10);
         return null;
      }
   }

   public static int[] o(int var0, int var1, int var2, int var3, int var4, float var5) {
      if (!a()) {
         return null;
      }

      try {
         int[] var6 = h(var0, var1, var2, var3, var4, var5);
         if (var6 == null || var6.length != 24 && var6.length != 0) {
            ReportOnce.report("GuiDraw.shadowLayers native result", new IllegalStateException("unexpected shadowLayersNative length: " + (var6 == null ? -1 : var6.length)));
            return null;
         } else {
            return var6;
         }
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (RuntimeException var8) {
         ReportOnce.report("GuiDraw.shadowLayers native", var8);
         return null;
      }
   }

   public static int p(int var0) {
      if (a()) {
         try {
            return i(var0);
         } catch (LinkageError var2) {
            b(var2);
         } catch (RuntimeException var3) {
            ReportOnce.report("NativeN12W2GuiDraw.tooltipMaxWidth", var3);
         }
      }

      return q(var0);
   }

   public static int q(int var0) {
      return Math.max(120, Math.min(260, var0 * 45 / 100));
   }

   public static int[] r(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (!a()) {
         return null;
      }

      try {
         int[] var7 = j(var0, var1, var2, var3, var4, var5, var6);
         if (var7 != null && var7.length == 4) {
            return var7;
         }

         ReportOnce.report("GuiDraw.tooltipBounds native result", new IllegalStateException("unexpected tooltipBoundsNative length: " + (var7 == null ? -1 : var7.length)));
         return null;
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (RuntimeException var9) {
         ReportOnce.report("GuiDraw.tooltipBounds native", var9);
         return null;
      }
   }

   public static int[] s(int[] var0, int[] var1, float var2) {
      if (a() && var0 != null && var1 != null && var0.length == var1.length && var0.length <= 65536) {
         try {
            return k(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2GuiDraw.mixBatch", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] t(int[] var0, float var1) {
      if (a() && var0 != null && var0.length <= 65536) {
         try {
            return l(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeN12W2GuiDraw.fadeBatch", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static native int a(int var0, int var1, float var2);

   public static native int b(int var0, float var1);

   public static native int c(int var0, int var1);

   public static native int d(int var0, int var1);

   public static native int e(int var0, int var1, int var2, int var3);

   public static native int[] f(int var0, int var1, int var2, int var3);

   public static native int[] g(int var0, int var1, int var2, int var3, float var4, int var5, int var6, int var7);

   public static native int[] h(int var0, int var1, int var2, int var3, int var4, float var5);

   public static native int i(int var0);

   public static native int[] j(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static native int[] k(int[] var0, int[] var1, float var2);

   public static native int[] l(int[] var0, float var1);

   public static int u(int var0, int var1, float var2) {
      return a(var0, var1, var2);
   }

   public static int v(int var0, float var1) {
      return b(var0, var1);
   }

   public static int w(int var0, int var1) {
      return c(var0, var1);
   }

   public static int x(int var0, int var1) {
      return d(var0, var1);
   }

   public static int y(int var0, int var1, int var2, int var3) {
      return e(var0, var1, var2, var3);
   }

   public static int[] z(int var0, int var1, int var2, int var3) {
      return f(var0, var1, var2, var3);
   }

   public static int[] A(int var0, int var1, int var2, int var3, float var4, int var5, int var6, int var7) {
      return g(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int[] B(int var0, int var1, int var2, int var3, int var4, float var5) {
      return h(var0, var1, var2, var3, var4, var5);
   }

   public static int C(int var0) {
      return i(var0);
   }

   public static int[] D(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return j(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] E(int[] var0, int[] var1, float var2) {
      return k(var0, var1, var2);
   }

   public static int[] F(int[] var0, float var1) {
      return l(var0, var1);
   }

}
