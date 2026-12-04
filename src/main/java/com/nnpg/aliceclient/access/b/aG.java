package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class aG {
   public static final double a = 0.2873;
   public static final double b = 0.40123128;
   public static final double c = 0.1;
   public static final long d = 2500L;
   public static final long e = 1250L;
   public static final double f = 0.44;
   public static final double g = 0.43;
   public static final int h = 4096;
   private static final int i = 256;
   private static final String j;
private aG() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static Double b(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      try {
         double[] var8 = new double[2];
         long var9 = mj.h(34, n(var0), n(var2), new long[]{n(var4), n(var6)}, null, var8);
         return var9 != 0L ? Math.hypot(var8[0], var8[1]) : null;
      } catch (LinkageError | RuntimeException var11) {
         ReportOnce.report("NativeN12W2SpeedStrafe.horizontalDistance", var11);
         return null;
      }
   }

   public static Double c(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return o(mj.f(35, var0, var1, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12W2SpeedStrafe.defaultSpeed", var3);
         return null;
      }
   }

   public static Double d(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return mj.g(36, var0, var2, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12W2SpeedStrafe.postHopSpeed", var5);
         return null;
      }
   }

   public static Double e(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return mj.g(37, var0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12W2SpeedStrafe.airSpeed", var3);
         return null;
      }
   }

   public static Long f(long var0, long var2) {
      if (!a()) {
         return null;
      }

      try {
         return mj.f(38, var0, var2, 0L, 0L, 0L, 0L, 0L, 0L);
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12W2SpeedStrafe.nextLimitTimer", var5);
         return null;
      }
   }

   public static Double g(long var0, long var2) {
      if (!a()) {
         return null;
      }

      try {
         return o(mj.f(39, var0, var2, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12W2SpeedStrafe.limitCap", var5);
         return null;
      }
   }

   public static Double h(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return o(mj.f(40, var0, 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      } catch (LinkageError | RuntimeException var2) {
         ReportOnce.report("NativeN12W2SpeedStrafe.jumpBoost", var2);
         return null;
      }
   }

   public static double[] i(double var0, double var2, int var4, int var5) {
      if (!a()) {
         return null;
      }

      try {
         double var6 = 0.0;
         double var8 = 0.0;
         if (var4 != 0 || var5 != 0) {
            double var10 = m(var2, var4, var5);
            var6 = Math.sin(var10);
            var8 = Math.cos(var10);
         }

         double[] var16 = new double[2];
         long var11 = (long)var4 << 32 | Integer.toUnsignedLong(var5);
         long var13 = mj.h(41, var11, n(var0), new long[]{n(var6), n(var8)}, null, var16);
         return var13 != 0L ? var16 : null;
      } catch (LinkageError | RuntimeException var15) {
         ReportOnce.report("NativeN12W2SpeedStrafe.strafeVector", var15);
         return null;
      }
   }

   public static boolean j(
      int var0,
      double var1,
      double var3,
      double var5,
      boolean var7,
      boolean var8,
      boolean var9,
      double var10,
      double var12,
      boolean var14,
      long var15,
      long var17,
      double var19,
      int var21,
      int var22,
      double var23,
      double[] var25
   ) {
      if (var25 != null && var25.length >= 6 && a()) {
         try {
            double var26 = 0.0;
            double var28 = 0.0;
            if (var21 != 0 || var22 != 0) {
               double var30 = m(var19, var21, var22);
               var26 = Math.sin(var30);
               var28 = Math.cos(var30);
            }

            long var38 = (var7 ? 1L : 0L) | (var8 ? 2L : 0L) | (var9 ? 4L : 0L) | (var14 ? 8L : 0L);
            long var32 = (long)var0 << 32 | var38;
            long var34 = (long)var21 << 32 | Integer.toUnsignedLong(var22);
            long[] var36 = new long[]{var15, var17, n(var1), n(var3), n(var5), n(var10), n(var12), n(var23), n(var26), n(var28)};
            return mj.h(42, var32, var34, var36, null, var25) != 0L;
         } catch (LinkageError | RuntimeException var37) {
            ReportOnce.report("NativeN12W2SpeedStrafe.strafeStep", var37);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean k(double[] var0, double[] var1, int[] var2, int[] var3, double[] var4) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null) {
         int var5 = var0.length;
         return var5 <= 4096 && var1.length == var5 && var2.length == var5 && var3.length == var5 && var4.length >= var5 * 2;
      } else {
         return false;
      }
   }

   public static boolean l(double[] var0, double[] var1, int[] var2, int[] var3, double[] var4) {
      if (k(var0, var1, var2, var3, var4) && a()) {
         try {
            int var5 = var0.length;
            if (var5 == 0) {
               return mj.h(43, 0L, 0L, new long[0], null, new double[0]) != 0L;
            }

            for (short var6 = 0; var6 < var5; var6 += 256) {
               int var7 = Math.min(256, var5 - var6);
               long[] var8 = new long[var7];
               double[] var9 = new double[5 * var7];

               for (int var10 = 0; var10 < var7; var10++) {
                  int var11 = var2[var6 + var10];
                  int var12 = var3[var6 + var10];
                  var8[var10] = (long)var11 << 32 | Integer.toUnsignedLong(var12);
                  var9[var10] = var0[var6 + var10];
                  if (var11 != 0 || var12 != 0) {
                     double var13 = m(var1[var6 + var10], var11, var12);
                     var9[var7 + var10] = Math.sin(var13);
                     var9[2 * var7 + var10] = Math.cos(var13);
                  }
               }

               if (mj.h(43, var7, 0L, var8, null, var9) == 0L) {
                  return false;
               }

               System.arraycopy(var9, 3 * var7, var4, 2 * var6, 2 * var7);
            }

            return true;
         } catch (LinkageError | RuntimeException var15) {
            ReportOnce.report("NativeN12W2SpeedStrafe.strafeVectorBatch", var15);
            return false;
         }
      } else {
         return false;
      }
   }

   private static double m(double var0, int var2, int var3) {
      double var4 = 90.0 * var3;
      if (var2 != 0) {
         var4 = var4 * var2 * 0.5;
      }

      double var6 = var0 - var4;
      if (var2 < 0) {
         var6 -= 180.0;
      }

      return Math.toRadians(var6);
   }

   private static long n(double var0) {
      return Double.doubleToRawLongBits(var0);
   }

   private static double o(long var0) {
      return Double.longBitsToDouble(var0);
   }

   static {
      String[] var10000 = new String[1];
      _u("ރٻ\u0601٭ӹіғܬݭЂԅԮޖЌޕݏ܅ցٟѢߣչЩ", var10000, 0, 1, 322819017);
      _s = var10000;
      j = _s[0];
}

}
