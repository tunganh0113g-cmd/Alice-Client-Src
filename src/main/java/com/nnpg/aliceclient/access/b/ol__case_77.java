package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ol {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   public static final double g = 0.001;
   public static final double h = 0.05;
   public static final int i = 4096;
   public static final int j = -1;
   private static volatile boolean k;
private ol() {
   }

   public static boolean a() {
      return !k && dk.b();
   }

   private static void b(LinkageError var0) {
      k = true;
      ReportOnce.report("NativeN12W2SleepyRange.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 <= 5;
   }

   public static boolean d(int[] var0) {
      return var0 != null && var0.length % 3 == 0 && var0.length / 3 <= 4096;
   }

   public static boolean e(double[] var0) {
      return var0 != null && var0.length % 6 == 0 && var0.length / 6 <= 4096;
   }

   public static boolean f(double[] var0) {
      return var0 != null && var0.length == 5 && c((int)var0[0]);
   }

   public static int g(double var0, double var2, double var4, int var6, int var7, int var8) {
      if (!a()) {
         return -1;
      }

      try {
         int var9 = a(var0, var2, var4, var6, var7, var8);
         return c(var9) ? var9 : -1;
      } catch (LinkageError var10) {
         b(var10);
         return -1;
      } catch (RuntimeException var11) {
         ReportOnce.report("NativeN12W2SleepyRange.bestMineDirectionToBlock native", var11);
         return -1;
      }
   }

   public static double[] h(double var0, double var2, double var4, int var6, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         double[] var9 = b(var0, var2, var4, var6, var7, var8);
         return f(var9) ? var9 : null;
      } catch (LinkageError var10) {
         b(var10);
         return null;
      } catch (RuntimeException var11) {
         ReportOnce.report("NativeN12W2SleepyRange.bestHitToBlock native", var11);
         return null;
      }
   }

   public static int i(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      if (!a()) {
         return -1;
      }

      try {
         int var18 = c(var0, var2, var4, var6, var8, var10, var12, var14, var16);
         return c(var18) ? var18 : -1;
      } catch (LinkageError var19) {
         b(var19);
         return -1;
      } catch (RuntimeException var20) {
         ReportOnce.report("NativeN12W2SleepyRange.bestMineDirectionToBox native", var20);
         return -1;
      }
   }

   public static double[] j(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      if (!a()) {
         return null;
      }

      try {
         double[] var18 = d(var0, var2, var4, var6, var8, var10, var12, var14, var16);
         return f(var18) ? var18 : null;
      } catch (LinkageError var19) {
         b(var19);
         return null;
      } catch (RuntimeException var20) {
         ReportOnce.report("NativeN12W2SleepyRange.closestHitToBox native", var20);
         return null;
      }
   }

   public static double[] k(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, int var18) {
      if (a() && c(var18)) {
         try {
            double[] var19 = e(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18);
            return var19 != null && var19.length == 4 ? var19 : null;
         } catch (LinkageError var20) {
            b(var20);
            return null;
         } catch (RuntimeException var21) {
            ReportOnce.report("NativeN12W2SleepyRange.hitOnFace native", var21);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] l(double var0, double var2, double var4, int[] var6) {
      if (a() && d(var6)) {
         try {
            int[] var7 = f(var0, var2, var4, var6);
            return var7 != null && var7.length == var6.length / 3 ? var7 : null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2SleepyRange.bestMineDirectionsToBlocks native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] m(double var0, double var2, double var4, int[] var6) {
      if (a() && d(var6)) {
         try {
            double[] var7 = g(var0, var2, var4, var6);
            return var7 != null && var7.length == var6.length / 3 * 5 ? var7 : null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2SleepyRange.bestHitsToBlocks native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] n(double var0, double var2, double var4, double[] var6) {
      if (a() && e(var6)) {
         try {
            double[] var7 = h(var0, var2, var4, var6);
            return var7 != null && var7.length == var6.length / 6 * 5 ? var7 : null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2SleepyRange.closestHitsToBoxes native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int o(double var0, double var2, double var4, int var6, int var7, int var8) {
      return a(var0, var2, var4, var6, var7, var8);
   }

   public static double[] p(double var0, double var2, double var4, int var6, int var7, int var8) {
      return b(var0, var2, var4, var6, var7, var8);
   }

   public static int q(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      return c(var0, var2, var4, var6, var8, var10, var12, var14, var16);
   }

   public static double[] r(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      return d(var0, var2, var4, var6, var8, var10, var12, var14, var16);
   }

   public static double[] s(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, int var18) {
      return e(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18);
   }

   public static int[] t(double var0, double var2, double var4, int[] var6) {
      return f(var0, var2, var4, var6);
   }

   public static double[] u(double var0, double var2, double var4, int[] var6) {
      return g(var0, var2, var4, var6);
   }

   public static double[] v(double var0, double var2, double var4, double[] var6) {
      return h(var0, var2, var4, var6);
   }

   public static native int a(double var0, double var2, double var4, int var6, int var7, int var8);

   public static native double[] b(double var0, double var2, double var4, int var6, int var7, int var8);

   public static native int c(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16);

   public static native double[] d(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16);

   public static native double[] e(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, int var18
   );

   public static native int[] f(double var0, double var2, double var4, int[] var6);

   public static native double[] g(double var0, double var2, double var4, int[] var6);

   public static native double[] h(double var0, double var2, double var4, double[] var6);

}
