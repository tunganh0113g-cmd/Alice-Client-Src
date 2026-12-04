package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class t {
   public static final int a = 300;
   public static final double b = -128.0;
   public static final int c = 7;
   public static final int d = 4096;
   private static volatile boolean e;
private t() {
   }

   public static boolean a() {
      return !e && dk.b();
   }

   private static void b(LinkageError var0) {
      e = true;
      ReportOnce.report("NativeN12Trajectory.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 < 7;
   }

   public static boolean d(int var0) {
      return var0 >= 0 && var0 <= 300;
   }

   public static boolean e(int var0) {
      return var0 >= 0 && var0 <= 4096;
   }

   public static double[] f(float var0, float var1, float var2, double var3, boolean var5, double var6, double var8, double var10, boolean var12, boolean var13) {
      if (!a()) {
         return null;
      }

      try {
         double[] var14 = a(var0, var1, var2, var3, var5, var6, var8, var10, var12, var13);
         return var14 != null && var14.length == 3 ? var14 : null;
      } catch (LinkageError var15) {
         b(var15);
         return null;
      } catch (IllegalArgumentException var16) {
         ReportOnce.report("NativeN12Trajectory.launch", var16);
         return null;
      }
   }

   public static double[] g(
      double var0, double var2, double var4, double var6, double var8, boolean var10, double var11, double var13, double var15, boolean var17, boolean var18
   ) {
      if (!a()) {
         return null;
      }

      try {
         double[] var19 = b(var0, var2, var4, var6, var8, var10, var11, var13, var15, var17, var18);
         return var19 != null && var19.length == 3 ? var19 : null;
      } catch (LinkageError var20) {
         b(var20);
         return null;
      } catch (IllegalArgumentException var21) {
         ReportOnce.report("NativeN12Trajectory.launchFromTrig", var21);
         return null;
      }
   }

   public static boolean h(int var0, double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, double[] var14) {
      if (a() && c(var0) && var14 != null && var14.length >= 7) {
         try {
            return c(var0, var1, var3, var5, var7, var9, var11, var13, var14);
         } catch (LinkageError var16) {
            b(var16);
            return false;
         } catch (IllegalArgumentException var17) {
            ReportOnce.report("NativeN12Trajectory.stepTickInto", var17);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] i(int var0, double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, int var14) {
      if (a() && c(var0) && d(var14)) {
         try {
            double[] var15 = d(var0, var1, var3, var5, var7, var9, var11, var13, var14);
            return var15 != null && var15.length >= 6 && var15.length % 3 == 0 && var15.length <= (var14 + 2) * 3 ? var15 : null;
         } catch (LinkageError var16) {
            b(var16);
            return null;
         } catch (IllegalArgumentException var17) {
            ReportOnce.report("NativeN12Trajectory.simulateBallistic", var17);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int j(
      double var0, double var2, double var4, boolean var6, double var7, double var9, double var11, boolean var13, double var14, double var16, double var18
   ) {
      if (!a()) {
         return -1;
      }

      try {
         int var20 = e(var0, var2, var4, var6, var7, var9, var11, var13, var14, var16, var18);
         return var20 >= 0 && var20 <= 2 ? var20 : -1;
      } catch (LinkageError var21) {
         b(var21);
         return -1;
      } catch (IllegalArgumentException var22) {
         ReportOnce.report("NativeN12Trajectory.selectNearestHit", var22);
         return -1;
      }
   }

   public static Double k(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12Trajectory.handBlend", var4);
         return null;
      }
   }

   public static double[] l(int var0, int var1) {
      if (a() && e(var0)) {
         try {
            double[] var2 = g(var0, var1);
            return var2 != null && var2.length == var0 ? var2 : null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12Trajectory.handBlendSeries", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] m(float var0, float var1, float var2, double var3, boolean var5, double var6, double var8, double var10, boolean var12, boolean var13) {
      return a(var0, var1, var2, var3, var5, var6, var8, var10, var12, var13);
   }

   public static double[] n(
      double var0, double var2, double var4, double var6, double var8, boolean var10, double var11, double var13, double var15, boolean var17, boolean var18
   ) {
      return b(var0, var2, var4, var6, var8, var10, var11, var13, var15, var17, var18);
   }

   public static boolean o(int var0, double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, double[] var14) {
      return c(var0, var1, var3, var5, var7, var9, var11, var13, var14);
   }

   public static double[] p(int var0, double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, int var14) {
      return d(var0, var1, var3, var5, var7, var9, var11, var13, var14);
   }

   public static int q(
      double var0, double var2, double var4, boolean var6, double var7, double var9, double var11, boolean var13, double var14, double var16, double var18
   ) {
      return e(var0, var2, var4, var6, var7, var9, var11, var13, var14, var16, var18);
   }

   public static double r(int var0, int var1) {
      return f(var0, var1);
   }

   public static double[] s(int var0, int var1) {
      return g(var0, var1);
   }

   public static native double[] a(
      float var0, float var1, float var2, double var3, boolean var5, double var6, double var8, double var10, boolean var12, boolean var13
   );

   public static native double[] b(
      double var0, double var2, double var4, double var6, double var8, boolean var10, double var11, double var13, double var15, boolean var17, boolean var18
   );

   public static native boolean c(int var0, double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, double[] var14);

   public static native double[] d(int var0, double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, int var14);

   public static native int e(
      double var0, double var2, double var4, boolean var6, double var7, double var9, double var11, boolean var13, double var14, double var16, double var18
   );

   public static native double f(int var0, int var1);

   public static native double[] g(int var0, int var1);

}
