package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class rO {
   public static final int a = 64;
private rO() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static boolean b(float[] var0) {
      return var0 != null && var0.length <= 64;
   }

   public static Integer c(float[] var0, int var1) {
      if (a() && b(var0)) {
         try {
            long var2 = mj.h(53, var0.length, var1, null, var0, null);
            if (var2 >>> 32 == 0L) {
               return null;
            } else {
               int var4 = (int)var2;
               if (var4 != -1 && (var4 < 0 || var4 >= var0.length)) {
                  ReportOnce.report("KillAuraPlusPlusHvhLogic.bestIndex native result", new IllegalStateException("unexpected bestIndex: " + var4));
                  return null;
               } else {
                  return var4;
               }
            }
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("KillAuraPlusPlusHvhLogic.bestIndex native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer d(double var0) {
      if (!a()) {
         return null;
      }

      try {
         long var2 = mj.f(54, i(var0), 0L, 0L, 0L, 0L, 0L, 0L, 0L);
         if (var2 >>> 32 == 0L) {
            return null;
         }

         int var4 = (int)var2;
         if (var4 >= 0 && var4 <= 40) {
            return var4;
         }

         ReportOnce.report("KillAuraPlusPlusHvhLogic.ticksUntilFall native result", new IllegalStateException("unexpected fall ticks: " + var4));
         return null;
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("KillAuraPlusPlusHvhLogic.ticksUntilFall native", var5);
         return null;
      }
   }

   public static Boolean e(boolean var0, double var1, double var3, int var5) {
      if (!a()) {
         return null;
      }

      try {
         return mj.f(55, var0 ? 1L : 0L, i(var1), i(var3), var5, 0L, 0L, 0L, 0L) != 0L;
      } catch (LinkageError | RuntimeException var7) {
         ReportOnce.report("KillAuraPlusPlusHvhLogic.shouldWaitForFall native", var7);
         return null;
      }
   }

   public static Integer f(
      int var0,
      float var1,
      float var2,
      double var3,
      double var5,
      boolean var7,
      float var8,
      int var9,
      float var10,
      float var11,
      double var12,
      double var14,
      boolean var16,
      float var17,
      int var18
   ) {
      if (!a()) {
         return null;
      }

      try {
         long var19 = (long)var0 << 32 | Integer.toUnsignedLong(var9);
         long var21 = (long)var18 << 2 | (var7 ? 2L : 0L) | (var16 ? 1L : 0L);
         long[] var23 = new long[]{i(var3), i(var5), i(var12), i(var14)};
         float[] var24 = new float[]{var1, var2, var8, var10, var11, var17};
         long var25 = mj.h(56, var19, var21, var23, var24, null);
         if (var25 >>> 32 == 0L) {
            return null;
         } else {
            int var27 = (int)var25;
            if (var27 != -1 && var27 != 0 && var27 != 1) {
               ReportOnce.report("KillAuraPlusPlusHvhLogic.compare native result", new IllegalStateException("unexpected compare: " + var27));
               return null;
            } else {
               return var27;
            }
         }
      } catch (LinkageError | RuntimeException var28) {
         ReportOnce.report("KillAuraPlusPlusHvhLogic.compare native", var28);
         return null;
      }
   }

   public static Float g(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return k(mj.f(57, j(var0), j(var1), 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("KillAuraPlusPlusHvhLogic.chargeScaled native", var3);
         return null;
      }
   }

   public static Float h(float var0, float var1, float var2, float var3, boolean var4) {
      if (!a()) {
         return null;
      }

      try {
         return k(mj.f(58, j(var0), j(var1), j(var2), j(var3), var4 ? 1L : 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("KillAuraPlusPlusHvhLogic.composeDamage native", var6);
         return null;
      }
   }

   private static long i(double var0) {
      return Double.doubleToRawLongBits(var0);
   }

   private static long j(float var0) {
      return Integer.toUnsignedLong(Float.floatToRawIntBits(var0));
   }

   private static Float k(long var0) {
      return var0 >>> 32 != 0L ? Float.intBitsToFloat((int)var0) : null;
   }

}
