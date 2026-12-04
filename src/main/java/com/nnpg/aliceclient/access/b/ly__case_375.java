package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ly {
   public static final int a = 1024;
   public static final int b = 64;
   public static final int c = 64;
   public static final int d = 64;
   public static final int e = 64;
   public static final int f = 1024;
   private static volatile boolean g;
private ly() {
   }

   public static boolean a() {
      return !g && dk.b();
   }

   private static void b(LinkageError var0) {
      g = true;
      ReportOnce.report("NativeN12W2TargetEsp.linkage", var0);
   }

   public static boolean c(int[] var0, int[] var1) {
      return var0 != null && var1 != null && var0.length == var1.length && var0.length <= 1024;
   }

   public static boolean d(double var0, double var2, double var4, double[] var6) {
      return var6 != null && var6.length >= 5 && Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4);
   }

   public static boolean e(double var0, double var2, double var4, int var6, double[] var7) {
      if (var7 != null && var6 >= 1 && var6 <= 1024) {
         int var8 = (var6 + 1) * 2;
         return var7.length >= var8 && Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4);
      } else {
         return false;
      }
   }

   public static boolean f(double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, double[] var16) {
      if (var16 != null && var14 >= 1 && var14 <= 64 && var15 >= 1 && var15 <= 64) {
         int var17 = var14 * var15 * 8;
         return var16.length >= var17
            && Double.isFinite(var0)
            && Double.isFinite(var2)
            && Double.isFinite(var4)
            && Double.isFinite(var6)
            && Double.isFinite(var8)
            && Double.isFinite(var10)
            && Double.isFinite(var12);
      } else {
         return false;
      }
   }

   public static boolean g(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double[] var22
   ) {
      return var22 != null
         && var22.length >= 6
         && Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && Double.isFinite(var10)
         && Double.isFinite(var12)
         && Double.isFinite(var14)
         && Double.isFinite(var16)
         && Double.isFinite(var18)
         && Double.isFinite(var20);
   }

   public static boolean h(double var0, double var2, double var4, double var6, int var8, int var9, double[] var10) {
      if (var10 != null && var8 >= 1 && var8 <= 64 && var9 >= 1 && var9 <= 64) {
         int var11 = var8 * var9 * 5;
         return var10.length >= var11 && Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6);
      } else {
         return false;
      }
   }

   public static double i(double var0, double var2, boolean var4, double var5) {
      if (a() && Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var5) && !(var5 <= 0.0)) {
         try {
            return a(var0, var2, var4, var5);
         } catch (LinkageError var8) {
            b(var8);
            return t(var0, var2, var4, var5);
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("TargetEsp.updateVisibility native", var9);
            return t(var0, var2, var4, var5);
         }
      } else {
         return t(var0, var2, var4, var5);
      }
   }

   public static double j(double var0) {
      if (a() && Double.isFinite(var0)) {
         try {
            return b(var0);
         } catch (LinkageError var3) {
            b(var3);
            return u(var0);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("TargetEsp.smooth native", var4);
            return u(var0);
         }
      } else {
         return u(var0);
      }
   }

   public static double k(int var0, float var1) {
      if (a() && Float.isFinite(var1)) {
         try {
            return c(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
            return v(var0, var1);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("TargetEsp.hurtProgress native", var4);
            return v(var0, var1);
         }
      } else {
         return v(var0, var1);
      }
   }

   public static double l(boolean var0, int var1, float var2) {
      if (a() && Float.isFinite(var2)) {
         try {
            return d(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return w(var0, var1, var2);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("TargetEsp.flashAmount native", var5);
            return w(var0, var1, var2);
         }
      } else {
         return w(var0, var1, var2);
      }
   }

   public static int m(int var0, int var1, double var2) {
      if (a() && Double.isFinite(var2)) {
         try {
            return e(var0, var1, var2);
         } catch (LinkageError var5) {
            b(var5);
            return x(var0, var1, var2);
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("TargetEsp.blendHit native", var6);
            return x(var0, var1, var2);
         }
      } else {
         return x(var0, var1, var2);
      }
   }

   public static boolean n(int[] var0, int var1, double var2, int[] var4) {
      if (!c(var0, var4)) {
         return false;
      }

      if (a() && Double.isFinite(var2)) {
         try {
            return f(var0, var1, var2, var4);
         } catch (LinkageError var6) {
            b(var6);
            return y(var0, var1, var2, var4);
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("TargetEsp.blendHitBatch native", var7);
            return y(var0, var1, var2, var4);
         }
      } else {
         return y(var0, var1, var2, var4);
      }
   }

   public static boolean o(double var0, double var2, double var4, double[] var6) {
      if (!d(var0, var2, var4, var6)) {
         return false;
      }

      if (!a()) {
         return z(var0, var2, var4, var6);
      }

      try {
         return g(var0, var2, var4, var6);
      } catch (LinkageError var8) {
         b(var8);
         return z(var0, var2, var4, var6);
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("TargetEsp.computeRingMetrics native", var9);
         return z(var0, var2, var4, var6);
      }
   }

   public static boolean p(double var0, double var2, double var4, int var6, double[] var7) {
      if (!e(var0, var2, var4, var6, var7)) {
         return false;
      }

      if (!a()) {
         return A(var0, var2, var4, var6, var7);
      }

      try {
         return h(var0, var2, var4, var6, var7);
      } catch (LinkageError var9) {
         b(var9);
         return A(var0, var2, var4, var6, var7);
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("TargetEsp.computeCirclePoints native", var10);
         return A(var0, var2, var4, var6, var7);
      }
   }

   public static boolean q(double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, double[] var16) {
      if (!f(var0, var2, var4, var6, var8, var10, var12, var14, var15, var16)) {
         return false;
      }

      if (!a()) {
         return B(var0, var2, var4, var6, var8, var10, var12, var14, var15, var16);
      }

      try {
         return i(var0, var2, var4, var6, var8, var10, var12, var14, var15, var16);
      } catch (LinkageError var18) {
         b(var18);
         return B(var0, var2, var4, var6, var8, var10, var12, var14, var15, var16);
      } catch (IllegalArgumentException var19) {
         ReportOnce.report("TargetEsp.computeGhosts native", var19);
         return B(var0, var2, var4, var6, var8, var10, var12, var14, var15, var16);
      }
   }

   public static boolean r(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double[] var22
   ) {
      if (!g(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22)) {
         return false;
      }

      if (!a()) {
         return C(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22);
      }

      try {
         return j(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22);
      } catch (LinkageError var24) {
         b(var24);
         return C(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22);
      } catch (IllegalArgumentException var25) {
         ReportOnce.report("TargetEsp.computeBoxBounds native", var25);
         return C(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22);
      }
   }

   public static boolean s(double var0, double var2, double var4, double var6, int var8, int var9, double[] var10) {
      if (!h(var0, var2, var4, var6, var8, var9, var10)) {
         return false;
      }

      if (!a()) {
         return D(var0, var2, var4, var6, var8, var9, var10);
      }

      try {
         return k(var0, var2, var4, var6, var8, var9, var10);
      } catch (LinkageError var12) {
         b(var12);
         return D(var0, var2, var4, var6, var8, var9, var10);
      } catch (IllegalArgumentException var13) {
         ReportOnce.report("TargetEsp.computeDiscArcs native", var13);
         return D(var0, var2, var4, var6, var8, var9, var10);
      }
   }

   public static double t(double var0, double var2, boolean var4, double var5) {
      if (!(var5 <= 0.0) && !Double.isNaN(var5) && !Double.isNaN(var2) && !Double.isNaN(var0)) {
         double var7 = var2 / var5;
         return var4 ? Math.min(1.0, var0 + var7) : Math.max(0.0, var0 - var7);
      } else {
         return var0;
      }
   }

   public static double u(double var0) {
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   public static double v(int var0, float var1) {
      return var0 > 0 ? Math.max(0.0F, var0 - var1) / 10.0 : 0.0;
   }

   public static double w(boolean var0, int var1, float var2) {
      return var0 ? v(var1, var2) : 0.0;
   }

   public static int x(int var0, int var1, double var2) {
      int var4 = var0 >> 16 & 0xFF;
      int var5 = var0 >> 8 & 0xFF;
      int var6 = var0 & 0xFF;
      int var7 = var1 >> 16 & 0xFF;
      int var8 = var1 >> 8 & 0xFF;
      int var9 = var1 & 0xFF;
      var4 = (int)(var4 + (var7 - var4) * var2);
      var5 = (int)(var5 + (var8 - var5) * var2);
      var6 = (int)(var6 + (var9 - var6) * var2);
      return var4 << 16 | var5 << 8 | var6;
   }

   public static boolean y(int[] var0, int var1, double var2, int[] var4) {
      if (var0 == null || var4 == null || var0.length != var4.length) {
         return false;
      }

      if (var2 <= 0.0) {
         System.arraycopy(var0, 0, var4, 0, var0.length);
         return true;
      }

      for (int var5 = 0; var5 < var0.length; var5++) {
         var4[var5] = x(var0[var5], var1, var2);
      }

      return true;
   }

   public static boolean z(double var0, double var2, double var4, double[] var6) {
      if (var6 != null && var6.length >= 5) {
         double var7 = Math.PI * var4 * 0.9;
         double var9 = var0 + (0.5 - 0.5 * Math.cos(var7)) * var2;
         double var11 = -Math.sin(var7) * Math.min(0.45, var2 * 0.25);
         double var13 = var9 + var11;
         double var15 = Math.min(var9, var13);
         double var17 = Math.max(var9, var13);
         boolean var19 = var9 >= var13;
         var6[0] = var9;
         var6[1] = var15;
         var6[2] = var17;
         var6[3] = var11;
         var6[4] = var19 ? 1.0 : 0.0;
         return true;
      } else {
         return false;
      }
   }

   public static boolean A(double var0, double var2, double var4, int var6, double[] var7) {
      if (var7 != null && var6 >= 1) {
         int var8 = (var6 + 1) * 2;
         if (var7.length < var8) {
            return false;
         }

         for (int var9 = 0; var9 <= var6; var9++) {
            double var10 = (Math.PI * 2) * var9 / var6;
            var7[2 * var9] = var0 + Math.cos(var10) * var4;
            var7[2 * var9 + 1] = var2 + Math.sin(var10) * var4;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean B(double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, double[] var16) {
      if (var16 != null && var14 >= 1 && var15 >= 1) {
         int var17 = var14 * var15 * 8;
         if (var16.length < var17) {
            return false;
         }

         int var18 = 0;

         for (int var19 = 0; var19 < var14; var19++) {
            for (int var20 = var15 - 1; var20 >= 0; var20--) {
               double var21 = var12 - var20 * 0.045;
               double var23 = var21 * 2.4 + var19 * ((Math.PI * 2) / var14);
               double var25 = var0 + Math.cos(var23) * var6;
               double var27 = var4 + Math.sin(var23) * var6;
               double var29 = var2 + var8 * (0.5 + 0.38 * Math.sin(var21 * 1.7 + var19 * 2.1));
               double var31 = 1.0 - (double)var20 / var15;
               double var33 = var10 * (0.35 + 0.65 * var31);
               double var35 = (double)var19 / var14 + var20 * 0.02;
               var16[var18++] = var25 - var33;
               var16[var18++] = var29 - var33;
               var16[var18++] = var27 - var33;
               var16[var18++] = var25 + var33;
               var16[var18++] = var29 + var33;
               var16[var18++] = var27 + var33;
               var16[var18++] = var35;
               var16[var18++] = var31;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean C(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double[] var22
   ) {
      if (var22 != null && var22.length >= 6) {
         double var23 = 0.05 * var18 + var20 * 0.08;
         var22[0] = var0 + var12 - var23;
         var22[1] = var2 + var14;
         var22[2] = var4 + var16 - var23;
         var22[3] = var6 + var12 + var23;
         var22[4] = var8 + var14 + var23;
         var22[5] = var10 + var16 + var23;
         return true;
      } else {
         return false;
      }
   }

   public static boolean D(double var0, double var2, double var4, double var6, int var8, int var9, double[] var10) {
      if (var10 != null && var8 >= 1 && var9 >= 1) {
         int var11 = var8 * var9 * 5;
         if (var10.length < var11) {
            return false;
         }

         int var12 = 0;

         for (int var13 = 0; var13 < var8; var13++) {
            double var14 = var6 * 2.0 + var13 * ((Math.PI * 2) / var8);

            for (int var16 = 0; var16 < var9; var16++) {
               double var17 = var14 + (Math.PI / 3) * var16 / var9;
               double var19 = var14 + (Math.PI / 3) * (var16 + 1) / var9;
               var10[var12++] = var0 + Math.cos(var17) * var4;
               var10[var12++] = var2 + Math.sin(var17) * var4;
               var10[var12++] = var0 + Math.cos(var19) * var4;
               var10[var12++] = var2 + Math.sin(var19) * var4;
               var10[var12++] = (double)var13 / var8 + var16 * 0.01;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static double E(double var0, double var2, boolean var4, double var5) {
      return a(var0, var2, var4, var5);
   }

   public static double F(double var0) {
      return b(var0);
   }

   public static double G(int var0, float var1) {
      return c(var0, var1);
   }

   public static double H(boolean var0, int var1, float var2) {
      return d(var0, var1, var2);
   }

   public static int I(int var0, int var1, double var2) {
      return e(var0, var1, var2);
   }

   public static boolean J(int[] var0, int var1, double var2, int[] var4) {
      return f(var0, var1, var2, var4);
   }

   public static boolean K(double var0, double var2, double var4, double[] var6) {
      return g(var0, var2, var4, var6);
   }

   public static boolean L(double var0, double var2, double var4, int var6, double[] var7) {
      return h(var0, var2, var4, var6, var7);
   }

   public static boolean M(double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, double[] var16) {
      return i(var0, var2, var4, var6, var8, var10, var12, var14, var15, var16);
   }

   public static boolean N(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double[] var22
   ) {
      return j(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22);
   }

   public static boolean O(double var0, double var2, double var4, double var6, int var8, int var9, double[] var10) {
      return k(var0, var2, var4, var6, var8, var9, var10);
   }

   public static native double a(double var0, double var2, boolean var4, double var5);

   public static native double b(double var0);

   public static native double c(int var0, float var1);

   public static native double d(boolean var0, int var1, float var2);

   public static native int e(int var0, int var1, double var2);

   public static native boolean f(int[] var0, int var1, double var2, int[] var4);

   public static native boolean g(double var0, double var2, double var4, double[] var6);

   public static native boolean h(double var0, double var2, double var4, int var6, double[] var7);

   public static native boolean i(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, double[] var16
   );

   public static native boolean j(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double[] var22
   );

   public static native boolean k(double var0, double var2, double var4, double var6, int var8, int var9, double[] var10);

}
