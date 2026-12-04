package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class oX {
   public static final int a = 18;
   public static final int b = 17;
   public static final int c = 9;
   public static final int d = 162;
   public static final int e = 8;
   public static final int f = 6;
   public static final int g = 178;
   public static final double h = 0.25;
   public static final int i = 1024;
   private static volatile boolean j;
private oX() {
   }

   public static boolean a() {
      return !j && dk.b();
   }

   private static void b(LinkageError var0) {
      j = true;
      ReportOnce.report("NativeN12W2PlayerHud.linkage", var0);
   }

   public static double c(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

   public static int d(boolean var0, boolean var1, boolean var2, boolean var3) {
      boolean var4 = var0 || var1;
      byte var5 = 0;
      int var6 = 0;
      if (var4) {
         var5 += 18;
         var6++;
      }

      if (var2) {
         var5 += 54;
         var6++;
      }

      if (var3) {
         var5 += 18;
         var6++;
      }

      return var5 + Math.max(0, var6 - 1) * 6;
   }

   public static int e(int var0) {
      return var0 + 16;
   }

   public static double[] f(int var0, int var1, double var2, double var4, double var6, int var8) {
      int var9 = e(var8);
      double var10 = var2;
      if (var0 > 0 && var1 > 0) {
         var10 = Math.max(0.1, Math.min(var10, Math.min(var0 / 178.0, (double)var1 / var9)));
      }

      int var12 = (int)Math.round(178.0 * var10);
      int var13 = (int)Math.round(var9 * var10);
      int var14 = Math.max(0, var0 - var12);
      int var15 = Math.max(0, var1 - var13);
      int var16 = (int)Math.round(c(var4) * var14);
      int var17 = (int)Math.round(c(var6) * var15);
      return new double[]{var16, var17, var12, var13, var10};
   }

   public static int[] g(boolean var0, double var1, double var3, int var5) {
      int var6 = var0 ? 18 : 72;
      int var7 = 162 - var6;
      int var8 = Math.max(0, var5 - 18);
      int var9 = (int)Math.round(c(var1) * var7);
      int var10 = (int)Math.round(c(var3) * var8);
      return new int[]{var9, var10};
   }

   public static int[] h(boolean var0, boolean var1, double var2, double var4, int var6, double var7) {
      if (!var1) {
         return new int[]{0, 0, 0, 0};
      }

      int var9 = var0 ? 18 : 72;
      int var10 = 162 - var9;
      int var11 = Math.max(0, var6 - 18);
      int var12 = 8 + (int)Math.round(c(var2) * var10);
      int var13 = 8 + (int)Math.round(c(var4) * var11);
      return new int[]{(int)Math.round(var12 * var7), (int)Math.round(var13 * var7), (int)Math.round(var9 * var7), (int)Math.round(18.0 * var7)};
   }

   public static double[] i(int var0, int var1, int var2, int var3, int var4, int var5) {
      var4 = Math.max(1, var4);
      var5 = Math.max(1, var5);
      int var6 = Math.max(0, var2 - var4);
      int var7 = Math.max(0, var3 - var5);
      var0 = Math.max(0, Math.min(var0, var6));
      var1 = Math.max(0, Math.min(var1, var7));
      double var8 = var6 > 0 ? (double)var0 / var6 : 0.0;
      double var10 = var7 > 0 ? (double)var1 / var7 : 0.0;
      return new double[]{var8, var10};
   }

   public static double[] j(boolean var0, int var1, int var2, int var3) {
      var1 -= 8;
      var2 -= 8;
      int var4 = var0 ? 144 : 90;
      int var5 = Math.max(0, var3 - 18);
      double var6 = var4 > 0 ? (double)Math.max(0, Math.min(var1, var4)) / var4 : 0.0;
      double var8 = var5 > 0 ? (double)Math.max(0, Math.min(var2, var5)) / var5 : 0.0;
      return new double[]{var6, var8};
   }

   public static boolean k(int var0, int var1) {
      return var1 <= 0 ? false : (double)(var1 - var0) / var1 < 0.25;
   }

   public static int l(int[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = Math.min(Math.min(var0.length, var1.length), 32);
         int var3 = 0;

         for (int var4 = 0; var4 < var2; var4++) {
            if (k(var0[var4], var1[var4])) {
               var3 |= 1 << var4;
            }
         }

         return var3;
      } else {
         return 0;
      }
   }

   public static int m(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (!a()) {
         return d(var0, var1, var2, var3);
      }

      try {
         return a(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return d(var0, var1, var2, var3);
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2PlayerHud.contentHeight", var6);
         return d(var0, var1, var2, var3);
      }
   }

   public static double[] n(int var0, int var1, double var2, double var4, double var6, int var8) {
      if (!a()) {
         return f(var0, var1, var2, var4, var6, var8);
      }

      double[] var9 = new double[5];

      try {
         return b(var0, var1, var2, var4, var6, var8, var9) ? var9 : f(var0, var1, var2, var4, var6, var8);
      } catch (LinkageError var11) {
         b(var11);
         return f(var0, var1, var2, var4, var6, var8);
      } catch (IllegalArgumentException var12) {
         ReportOnce.report("NativeN12W2PlayerHud.panelLayout", var12);
         return f(var0, var1, var2, var4, var6, var8);
      }
   }

   public static int[] o(boolean var0, double var1, double var3, int var5) {
      if (!a()) {
         return g(var0, var1, var3, var5);
      }

      int[] var6 = new int[2];

      try {
         return c(var0, var1, var3, var5, var6) ? var6 : g(var0, var1, var3, var5);
      } catch (LinkageError var8) {
         b(var8);
         return g(var0, var1, var3, var5);
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("NativeN12W2PlayerHud.clusterOffset", var9);
         return g(var0, var1, var3, var5);
      }
   }

   public static int[] p(boolean var0, boolean var1, double var2, double var4, int var6, double var7) {
      if (!a()) {
         return h(var0, var1, var2, var4, var6, var7);
      }

      int[] var9 = new int[4];

      try {
         return d(var0, var1, var2, var4, var6, var7, var9) ? var9 : h(var0, var1, var2, var4, var6, var7);
      } catch (LinkageError var11) {
         b(var11);
         return h(var0, var1, var2, var4, var6, var7);
      } catch (IllegalArgumentException var12) {
         ReportOnce.report("NativeN12W2PlayerHud.itemBounds", var12);
         return h(var0, var1, var2, var4, var6, var7);
      }
   }

   public static double[] q(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (!a()) {
         return i(var0, var1, var2, var3, var4, var5);
      }

      double[] var6 = new double[2];

      try {
         return e(var0, var1, var2, var3, var4, var5, var6) ? var6 : i(var0, var1, var2, var3, var4, var5);
      } catch (LinkageError var8) {
         b(var8);
         return i(var0, var1, var2, var3, var4, var5);
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("NativeN12W2PlayerHud.computeTopLeft", var9);
         return i(var0, var1, var2, var3, var4, var5);
      }
   }

   public static double[] r(boolean var0, int var1, int var2, int var3) {
      if (!a()) {
         return j(var0, var1, var2, var3);
      }

      double[] var4 = new double[2];

      try {
         return f(var0, var1, var2, var3, var4) ? var4 : j(var0, var1, var2, var3);
      } catch (LinkageError var6) {
         b(var6);
         return j(var0, var1, var2, var3);
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12W2PlayerHud.computeItemTopLeft", var7);
         return j(var0, var1, var2, var3);
      }
   }

   public static boolean s(int var0, int var1) {
      if (!a()) {
         return k(var0, var1);
      }

      try {
         return g(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return k(var0, var1);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2PlayerHud.isLowDurability", var4);
         return k(var0, var1);
      }
   }

   public static int t(int[] var0, int[] var1) {
      if (var0 == null || var1 == null) {
         return l(var0, var1);
      }

      if (!a()) {
         return l(var0, var1);
      }

      try {
         return h(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return l(var0, var1);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2PlayerHud.armorDurabilityMask", var4);
         return l(var0, var1);
      }
   }

   public static int u(boolean var0, boolean var1, boolean var2, boolean var3) {
      return a(var0, var1, var2, var3);
   }

   public static boolean v(int var0, int var1, double var2, double var4, double var6, int var8, double[] var9) {
      return b(var0, var1, var2, var4, var6, var8, var9);
   }

   public static boolean w(boolean var0, double var1, double var3, int var5, int[] var6) {
      return c(var0, var1, var3, var5, var6);
   }

   public static boolean x(boolean var0, boolean var1, double var2, double var4, int var6, double var7, int[] var9) {
      return d(var0, var1, var2, var4, var6, var7, var9);
   }

   public static boolean y(int var0, int var1, int var2, int var3, int var4, int var5, double[] var6) {
      return e(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean z(boolean var0, int var1, int var2, int var3, double[] var4) {
      return f(var0, var1, var2, var3, var4);
   }

   public static boolean A(int var0, int var1) {
      return g(var0, var1);
   }

   public static int B(int[] var0, int[] var1) {
      return h(var0, var1);
   }

   public static native int a(boolean var0, boolean var1, boolean var2, boolean var3);

   public static native boolean b(int var0, int var1, double var2, double var4, double var6, int var8, double[] var9);

   public static native boolean c(boolean var0, double var1, double var3, int var5, int[] var6);

   public static native boolean d(boolean var0, boolean var1, double var2, double var4, int var6, double var7, int[] var9);

   public static native boolean e(int var0, int var1, int var2, int var3, int var4, int var5, double[] var6);

   public static native boolean f(boolean var0, int var1, int var2, int var3, double[] var4);

   public static native boolean g(int var0, int var1);

   public static native int h(int[] var0, int[] var1);

}
