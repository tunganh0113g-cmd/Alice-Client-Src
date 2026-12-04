package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class nf {
   public static final double a = 1.2;
   public static final int b = 0;
   public static final int c = 1;
   public static final int d = 2;
   private static final String e;
private nf() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static boolean b(double var0, double var2, double var4, double var6, double[] var8) {
      if (var8 != null && var8.length >= 2 && a()) {
         try {
            return mj.h(47, h(var0), h(var2), new long[]{h(var4), h(var6)}, null, var8) != 0L;
         } catch (LinkageError | RuntimeException var10) {
            ReportOnce.report("NativeN12StepProbe.probeOffset", var10);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean c(double var0, double var2, double[] var4) {
      if (var4 != null && var4.length >= 2 && a()) {
         try {
            return mj.h(48, h(var0), h(var2), null, null, var4) != 0L;
         } catch (LinkageError | RuntimeException var6) {
            ReportOnce.report("NativeN12StepProbe.horizontalLook", var6);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean d(double var0, double var2, double var4, double var6, double[] var8) {
      if (var8 != null && var8.length >= 2 && a()) {
         try {
            return mj.h(49, h(var0), h(var2), new long[]{h(var4), h(var6)}, null, var8) != 0L;
         } catch (LinkageError | RuntimeException var10) {
            ReportOnce.report("NativeN12StepProbe.movementOffset", var10);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean e(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return false;
      }

      try {
         return mj.g(50, var0, var2, var4, var6, 0.0, 0.0, 0.0, 0.0) != 0.0;
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("NativeN12StepProbe.isSaferThan", var9);
         return false;
      }
   }

   public static boolean f(int var0, boolean var1) {
      if (!a()) {
         return false;
      }

      try {
         return mj.f(51, var0, var1 ? 1L : 0L, 0L, 0L, 0L, 0L, 0L, 0L) != 0L;
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12StepProbe.worksNow", var3);
         return false;
      }
   }

   public static double g(boolean var0, double var1, double var3) {
      if (!a()) {
         return var3;
      }

      try {
         long var5 = mj.f(52, var0 ? 1L : 0L, h(var1), h(var3), 0L, 0L, 0L, 0L, 0L);
         return Double.longBitsToDouble(var5);
      } catch (LinkageError | RuntimeException var7) {
         ReportOnce.report("NativeN12StepProbe.baseValue", var7);
         return var3;
      }
   }

   private static long h(double var0) {
      return Double.doubleToRawLongBits(var0);
   }

   static {
      String[] var10000 = new String[1];
      _u("ݦװҢ҃ݰֺݪЪ֡زۜݑҦӪЏיѸحݦ", var10000, 0, 1, 1973734565);
      _s = var10000;
      e = _s[0];
}

}
