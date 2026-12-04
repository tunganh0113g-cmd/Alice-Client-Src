package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class qN {
   public static final int a = 64;
   public static final int b = 1024;
   public static final int c = 65600;
   private static volatile boolean d;
private qN() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12W2Aurora.linkage", var0);
   }

   public static boolean c(
      int var0,
      int var1,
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
      double var22,
      double var24,
      double var26,
      double[] var28,
      double[] var29,
      double[] var30,
      double[] var31,
      double[] var32,
      boolean[] var33
   ) {
      if (var0 < 1 || var0 > 64) {
         return false;
      }

      if (var1 >= 1 && var1 <= 1024) {
         int var34 = var0 * (var1 + 1);
         if (var34 > 65600) {
            return false;
         } else if (var28 == null || var28.length < var34) {
            return false;
         } else if (var29 == null || var29.length < var34) {
            return false;
         } else if (var30 == null || var30.length < var34) {
            return false;
         } else if (var31 == null || var31.length < var34) {
            return false;
         } else if (var32 == null || var32.length < var34) {
            return false;
         } else if (var33 == null || var33.length < var34) {
            return false;
         } else if (Double.isNaN(var8) || Double.isInfinite(var8) || var8 <= 0.0) {
            return false;
         } else if (!Double.isFinite(var2) || !Double.isFinite(var4) || !Double.isFinite(var6)) {
            return false;
         } else {
            return !Double.isFinite(var10) || !Double.isFinite(var12) || !Double.isFinite(var14) || !Double.isFinite(var16)
               ? false
               : Double.isFinite(var18) && Double.isFinite(var20) && Double.isFinite(var22) && Double.isFinite(var24) && Double.isFinite(var26);
         }
      } else {
         return false;
      }
   }

   public static Double d(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2, var4);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("Aurora.smoothstep native", var8);
         return null;
      }
   }

   public static Double e(long var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("Aurora.nightFactor native", var4);
         return null;
      }
   }

   public static boolean f(
      int var0,
      int var1,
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
      double var22,
      double var24,
      double var26,
      double[] var28,
      double[] var29,
      double[] var30,
      double[] var31,
      double[] var32,
      boolean[] var33
   ) {
      if (a() && c(var0, var1, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var26, var28, var29, var30, var31, var32, var33)
         )
       {
         try {
            return d(
               var0, var1, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var26, var28, var29, var30, var31, var32, var33
            );
         } catch (LinkageError var35) {
            b(var35);
            return false;
         } catch (IllegalArgumentException var36) {
            ReportOnce.report("Aurora.computeColumns native", var36);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] g(
      int var0,
      int var1,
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
      double var22,
      double var24,
      double var26
   ) {
      if (a()
         && var0 >= 1
         && var0 <= 64
         && var1 >= 1
         && var1 <= 1024
         && var0 * (var1 + 1) <= 65600
         && !Double.isNaN(var8)
         && !Double.isInfinite(var8)
         && !(var8 <= 0.0)) {
         int var28 = var0 * (var1 + 1) * 6;

         try {
            double[] var29 = e(var0, var1, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var26);
            if (var29 != null && var29.length == var28) {
               return var29;
            }

            ReportOnce.report("Aurora.computeColumnsFlat native result", new IllegalStateException("unexpected flat columns array length: " + (var29 == null ? -1 : var29.length)));
            return null;
         } catch (LinkageError var30) {
            b(var30);
            return null;
         } catch (IllegalArgumentException var31) {
            ReportOnce.report("Aurora.computeColumnsFlat native", var31);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double h(long var0) {
      return a(var0);
   }

   public static double i(double var0, double var2, double var4) {
      return b(var0, var2, var4);
   }

   public static boolean j(
      int var0,
      int var1,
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
      double var22,
      double var24,
      double var26,
      double[] var28,
      double[] var29,
      double[] var30,
      double[] var31,
      double[] var32,
      boolean[] var33
   ) {
      return d(var0, var1, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var26, var28, var29, var30, var31, var32, var33);
   }

   public static double[] k(
      int var0,
      int var1,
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
      double var22,
      double var24,
      double var26
   ) {
      return e(var0, var1, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var26);
   }

   public static native double a(long var0);

   public static native double b(double var0, double var2, double var4);

   public static native boolean d(
      int var0,
      int var1,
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
      double var22,
      double var24,
      double var26,
      double[] var28,
      double[] var29,
      double[] var30,
      double[] var31,
      double[] var32,
      boolean[] var33
   );

   public static native double[] e(
      int var0,
      int var1,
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
      double var22,
      double var24,
      double var26
   );

}
