package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class oU {
   public static final int a = 2;
   private static final String b;
private oU() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static boolean b(double[] var0) {
      return var0 != null && var0.length == 2;
   }

   public static double c(double var0, double var2, double var4) {
      if (!a()) {
         return Double.NaN;
      }

      try {
         double var6 = mj.g(10, var0, var2, var4, 0.0, 0.0, 0.0, 0.0, 0.0);
         return -Math.toDegrees(Math.atan(var6));
      } catch (LinkageError | RuntimeException var8) {
         ReportOnce.report("NativeN12BowMath.ballisticPitch", var8);
         return Double.NaN;
      }
   }

   public static double d(double var0) {
      if (!a()) {
         return 0.0;
      }

      try {
         return mj.g(11, var0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12BowMath.mouseStep", var3);
         return 0.0;
      }
   }

   public static double e(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return var0;
      }

      try {
         return mj.g(12, var0, var2, var4, var6, 0.0, 0.0, 0.0, 0.0);
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("NativeN12BowMath.steppedYaw", var9);
         return var0;
      }
   }

   public static double f(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return var0;
      }

      try {
         return mj.g(13, var0, var2, var4, var6, 0.0, 0.0, 0.0, 0.0);
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("NativeN12BowMath.steppedPitch", var9);
         return var0;
      }
   }

   public static boolean g(double var0, double var2, double var4, double var6, double var8, double[] var10) {
      if (a() && b(var10)) {
         try {
            long[] var11 = new long[]{Double.doubleToRawLongBits(var4), Double.doubleToRawLongBits(var6), Double.doubleToRawLongBits(var8)};
            return mj.h(14, Double.doubleToRawLongBits(var0), Double.doubleToRawLongBits(var2), var11, null, var10) != 0L;
         } catch (LinkageError | RuntimeException var12) {
            ReportOnce.report("NativeN12BowMath.grimLook", var12);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double h(double var0) {
      if (!a()) {
         return 0.0;
      }

      try {
         return mj.g(15, var0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12BowMath.clampPitch", var3);
         return 0.0;
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ԦیޣիޝԜٻԛնҵۭҭکкҭؓ҉", var10000, 0, 1, -160664263);
      _s = var10000;
      b = _s[0];
}

}
