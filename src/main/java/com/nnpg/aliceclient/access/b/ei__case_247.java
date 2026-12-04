package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ei {
   public static final double a = 0.0313;
   public static final double b = 3.0;
   public static final double c = 0.003;
   private static final String d;
private ei() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static boolean b(double var0, double var2) {
      if (!a()) {
         return false;
      }

      try {
         return mj.f(0, i(var0), i(var2), 0L, 0L, 0L, 0L, 0L, 0L) != 0L;
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12FlightMotion.shouldFlyDown", var5);
         return false;
      }
   }

   public static double c(double var0) {
      if (!a()) {
         return 0.0;
      }

      try {
         return j(mj.f(1, i(var0), 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12FlightMotion.packetY", var3);
         return 0.0;
      }
   }

   public static boolean d(double var0, float var2, float var3, double var4) {
      if (!a()) {
         return false;
      }

      try {
         return mj.f(2, i(var0), k(var2), k(var3), i(var4), 0L, 0L, 0L, 0L) != 0L;
      } catch (LinkageError | RuntimeException var7) {
         ReportOnce.report("NativeN12FlightMotion.nudgeNeeded", var7);
         return false;
      }
   }

   public static float e(float var0, boolean var1) {
      if (!a()) {
         return 0.0F;
      }

      try {
         return l(mj.f(3, k(var0), var1 ? 1L : 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12FlightMotion.nudgedYaw", var3);
         return 0.0F;
      }
   }

   public static float f(double var0, boolean var2) {
      if (!a()) {
         return 0.0F;
      }

      try {
         return l(mj.f(4, i(var0), var2 ? 1L : 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12FlightMotion.offGroundSpeed", var4);
         return 0.0F;
      }
   }

   public static double g(double var0, boolean var2, boolean var3, boolean var4) {
      if (!a()) {
         return 0.0;
      }

      try {
         return j(mj.f(5, i(var0), var2 ? 1L : 0L, var3 ? 1L : 0L, var4 ? 1L : 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12FlightMotion.verticalVelocity", var6);
         return 0.0;
      }
   }

   public static boolean h(boolean var0, boolean var1, boolean var2) {
      if (!a()) {
         return false;
      }

      try {
         return mj.f(6, var0 ? 1L : 0L, var1 ? 1L : 0L, var2 ? 1L : 0L, 0L, 0L, 0L, 0L, 0L) != 0L;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12FlightMotion.wantServerFlying", var4);
         return false;
      }
   }

   private static long i(double var0) {
      return Double.doubleToRawLongBits(var0);
   }

   private static double j(long var0) {
      return Double.longBitsToDouble(var0);
   }

   private static long k(float var0) {
      return Integer.toUnsignedLong(Float.floatToRawIntBits(var0));
   }

   private static float l(long var0) {
      return Float.intBitsToFloat((int)var0);
   }

   static {
      String[] var10000 = new String[1];
      _u("۱ڊ۶ֈ\u06ddݨؙޝ\u05ffՂڴѮډܑܷ݈ۺ\u07b8ڸݏֳܑ", var10000, 0, 1, 1804157704);
      _s = var10000;
      d = _s[0];
}

}
