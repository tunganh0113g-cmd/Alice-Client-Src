package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class jA {
   private static final int a = 4;
   private static final int b = 3;
private jA() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 < 4;
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 < 3;
   }

   public static Float d(float var0, double var1, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return p(mj.f(23, o(var0), n(var1), n(var3), 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("DamageMath.explosion native", var6);
         return null;
      }
   }

   public static Float e(float var0, double var1, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return p(mj.f(24, o(var0), n(var1), n(var3), 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("DamageMath.explosionAddon native", var6);
         return null;
      }
   }

   public static Float f(float var0, int var1) {
      if (a() && b(var1)) {
         try {
            return p(mj.f(25, o(var0), var1, 0L, 0L, 0L, 0L, 0L, 0L));
         } catch (LinkageError | RuntimeException var3) {
            ReportOnce.report("DamageMath.difficulty native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Float g(float var0, float var1, float var2) {
      if (!a()) {
         return null;
      }

      try {
         return p(mj.f(26, o(var0), o(var1), o(var2), 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("DamageMath.armor native", var4);
         return null;
      }
   }

   public static Float h(float var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return p(mj.f(27, o(var0), var1, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("DamageMath.resistance native", var3);
         return null;
      }
   }

   public static Float i(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return p(mj.f(28, o(var0), o(var1), 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("DamageMath.protection native", var3);
         return null;
      }
   }

   public static Integer j(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return q(mj.f(29, n(var0), n(var2), n(var4), 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var7) {
         ReportOnce.report("DamageMath.fall native", var7);
         return null;
      }
   }

   public static Float k(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return p(mj.f(30, var0, 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var2) {
         ReportOnce.report("DamageMath.sharpness native", var2);
         return null;
      }
   }

   public static Float l(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return p(mj.f(31, var0, 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var2) {
         ReportOnce.report("DamageMath.typeBonus native", var2);
         return null;
      }
   }

   public static Float m(float var0, int var1, int var2, boolean var3, float var4, float var5, boolean var6, int var7, int var8, boolean var9, float var10) {
      if (a() && c(var1) && (var6 || c(var7))) {
         if (var1 != 0 && !b(var2)) {
            return null;
         }

         try {
            long var11 = o(var0);
            long var13 = (long)var1 << 32 | Integer.toUnsignedLong(var2);
            long var15 = var3 ? 1L : 0L;
            long var17 = o(var4) << 32 | o(var5);
            long var19 = (var6 ? 1L : 0L) << 32 | Integer.toUnsignedLong(var7);
            long var21 = var8;
            long var23 = (var9 ? 1L : 0L) << 32 | o(var10);
            return p(mj.f(32, var11, var13, var15, var17, var19, var21, var23, 0L));
         } catch (LinkageError | RuntimeException var25) {
            ReportOnce.report("DamageMath.reduceDamage native", var25);
            return null;
         }
      } else {
         return null;
      }
   }

   private static long n(double var0) {
      return Double.doubleToRawLongBits(var0);
   }

   private static long o(float var0) {
      return Integer.toUnsignedLong(Float.floatToRawIntBits(var0));
   }

   private static Float p(long var0) {
      return var0 >>> 32 != 0L ? Float.intBitsToFloat((int)var0) : null;
   }

   private static Integer q(long var0) {
      return var0 >>> 32 != 0L ? (int)var0 : null;
   }

}
