package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ki {
   private static final int a = 4;
private ki() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static Float b(float var0) {
      if (!a()) {
         return null;
      }

      try {
         return h(mj.f(16, g(var0), 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var2) {
         ReportOnce.report("AutoWalkMath.wrap native", var2);
         return null;
      }
   }

   public static Float c(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return h(mj.f(17, g(var0), g(var1), 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("AutoWalkMath.angleBetween native", var3);
         return null;
      }
   }

   public static Float d(float var0, float var1, float var2) {
      if (!a()) {
         return null;
      }

      try {
         return h(mj.f(18, g(var0), g(var1), g(var2), 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("AutoWalkMath.stepYaw native", var4);
         return null;
      }
   }

   public static Integer e(double var0) {
      if (!a()) {
         return null;
      }

      try {
         long var2 = mj.f(19, Double.doubleToRawLongBits(var0), 0L, 0L, 0L, 0L, 0L, 0L, 0L);
         return var2 >>> 32 != 0L ? (int)var2 : null;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("AutoWalkMath.chunkOf native", var4);
         return null;
      }
   }

   public static double[] f(double var0, double var2, int var4) {
      if (a() && var4 >= 0 && var4 < 4) {
         try {
            double[] var5 = new double[2];
            long var6 = mj.h(20, Double.doubleToRawLongBits(var0), Double.doubleToRawLongBits(var2), new long[]{var4}, null, var5);
            return var6 != 0L ? var5 : null;
         } catch (LinkageError | RuntimeException var8) {
            ReportOnce.report("AutoWalkMath.keyDirection native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   private static long g(float var0) {
      return Integer.toUnsignedLong(Float.floatToRawIntBits(var0));
   }

   private static float h(long var0) {
      return Float.intBitsToFloat((int)var0);
   }

}
