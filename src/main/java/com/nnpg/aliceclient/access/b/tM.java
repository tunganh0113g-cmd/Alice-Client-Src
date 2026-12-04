package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class tM {
   private static final int a = 6;
   private static final int b = 4096;
private tM() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 < 6;
   }

   public static boolean c(double[] var0, boolean var1) {
      if (var0 != null && var0.length % 6 == 0) {
         int var2 = var0.length / 6;
         return (var1 || var2 > 0) && var2 <= 4096;
      } else {
         return false;
      }
   }

   public static boolean d(double[] var0) {
      return var0 != null && var0.length == 6;
   }

   public static Boolean e(double var0, int var2, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var3);
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("EdgePlacementGeometry.feetAtNominalHeight native", var6);
         return null;
      }
   }

   public static Boolean f(int var0, int var1, int var2, int var3, int var4, double var5, double var7) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var4, var5, var7);
      } catch (LinkageError | RuntimeException var10) {
         ReportOnce.report("EdgePlacementGeometry.shouldInvalidateSearch native", var10);
         return null;
      }
   }

   public static double[] g(double[] var0, double var1, double var3, double var5) {
      if (a() && c(var0, true)) {
         try {
            double[] var7 = c(var0, var1, var3, var5);
            return var7 == null || var7.length != 0 && var7.length != 2 ? null : var7;
         } catch (LinkageError | RuntimeException var8) {
            ReportOnce.report("EdgePlacementGeometry.reachableFeetHeights native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean h(double[] var0, double var1, double var3, double var5, double var7, boolean var9) {
      if (a() && c(var0, true)) {
         try {
            return d(var0, var1, var3, var5, var7, var9);
         } catch (LinkageError | RuntimeException var11) {
            ReportOnce.report("EdgePlacementGeometry.nearSupportBounds native", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] i(double[] var0, int var1, int var2, int var3, double var4, boolean var6, boolean var7, double var8, int var10, int var11) {
      if (a() && c(var0, true) && var10 >= 0 && var11 >= 0 && var10 <= 169 && var11 <= 169) {
         try {
            double[] var12 = e(var0, var1, var2, var3, var4, var6, var7, var8, var10, var11);
            return var12 != null && var12.length % 6 == 0 ? var12 : null;
         } catch (LinkageError | RuntimeException var13) {
            ReportOnce.report("EdgePlacementGeometry.planSweepColumns native", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] j(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10, double var12, double[] var14) {
      if (a() && d(var14)) {
         try {
            double[] var15 = f(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12, var14);
            return var15 == null || var15.length != 0 && var15.length != 10 ? null : var15;
         } catch (LinkageError | RuntimeException var16) {
            ReportOnce.report("EdgePlacementGeometry.creepPlanStep native", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] k(double[] var0, double[] var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10, double var12) {
      if (a() && d(var0) && c(var1, true) && b(var5)) {
         try {
            double[] var14 = g(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12);
            return var14 != null && var14.length % 3 == 0 ? var14 : null;
         } catch (LinkageError | RuntimeException var15) {
            ReportOnce.report("EdgePlacementGeometry.exposedFaceHits native", var15);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] l(double[] var0, int var1, int var2, int var3, int var4, int var5) {
      if (a() && c(var0, true) && b(var4) && (var5 == 0 || var5 == 1)) {
         try {
            double[] var6 = h(var0, var1, var2, var3, var4, var5);
            int var7 = var5 == 0 ? 5 : 20;
            int var8 = var0.length / 6 * var7 * 4;
            return var6 != null && var6.length == var8 ? var6 : null;
         } catch (LinkageError | RuntimeException var9) {
            ReportOnce.report("EdgePlacementGeometry.visibleFaceSamples native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean m(double var0, int var2, double var3) {
      return a(var0, var2, var3);
   }

   public static boolean n(int var0, int var1, int var2, int var3, int var4, double var5, double var7) {
      return b(var0, var1, var2, var3, var4, var5, var7);
   }

   public static double[] o(double[] var0, double var1, double var3, double var5) {
      return c(var0, var1, var3, var5);
   }

   public static boolean p(double[] var0, double var1, double var3, double var5, double var7, boolean var9) {
      return d(var0, var1, var3, var5, var7, var9);
   }

   public static double[] q(double[] var0, int var1, int var2, int var3, double var4, boolean var6, boolean var7, double var8, int var10, int var11) {
      return e(var0, var1, var2, var3, var4, var6, var7, var8, var10, var11);
   }

   public static double[] r(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10, double var12, double[] var14) {
      return f(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12, var14);
   }

   public static double[] s(double[] var0, double[] var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10, double var12) {
      return g(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12);
   }

   public static double[] t(double[] var0, int var1, int var2, int var3, int var4, int var5) {
      return h(var0, var1, var2, var3, var4, var5);
   }

   public static native boolean a(double var0, int var2, double var3);

   public static native boolean b(int var0, int var1, int var2, int var3, int var4, double var5, double var7);

   public static native double[] c(double[] var0, double var1, double var3, double var5);

   public static native boolean d(double[] var0, double var1, double var3, double var5, double var7, boolean var9);

   public static native double[] e(double[] var0, int var1, int var2, int var3, double var4, boolean var6, boolean var7, double var8, int var10, int var11);

   public static native double[] f(
      int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10, double var12, double[] var14
   );

   public static native double[] g(double[] var0, double[] var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10, double var12);

   public static native double[] h(double[] var0, int var1, int var2, int var3, int var4, int var5);

}
