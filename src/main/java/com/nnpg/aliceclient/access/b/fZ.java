package com.nnpg.aliceclient.access.b;

import java.util.Random;

public final class fZ {
   private static final double a = 0.08;
   private static final double b = 0.98;
   private static final double c = 0.91;
   private static final int d = 10;
   private static boolean e = false;
private fZ() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static native int a(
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
      double var22,
      double var24,
      double var26,
      double var28,
      double var30,
      double var32,
      int var34
   );

   public static native double b(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16);

   public static native double c(double var0, double var2, double var4, double var6);

   public static native double d(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native double e(double var0, double var2, double var4);

   public static native double g(double var0);

   public static native double h(double var0, double var2, double var4);

   public static native boolean i(double var0, double var2, double var4, double var6);

   public static native boolean j(double var0, double var2, double var4, double var6, double var8);

   public static native double l(double var0, double var2, double var4);

   public static void main(String[] var0) {
      if (!a()) {
         throw new AssertionError("native stage2 not ready");
      }

      Random var1 = new Random(43248410349L);
      int var2 = 2000000;
      int var3 = 0;
      int var4 = 0;

      for (int var5 = 0; var5 < var2; var5++) {
         double var6 = b(var1, 64.0);
         double var8 = b(var1, 64.0);
         double var10 = b(var1, 64.0);
         double var12 = b(var1, 64.0);
         double var14 = b(var1, 64.0);
         double var16 = b(var1, 64.0);
         double var18 = var12 + Math.abs(b(var1, 4.0));
         double var20 = var14 + Math.abs(b(var1, 4.0));
         double var22 = var16 + Math.abs(b(var1, 4.0));
         var3 += c("distanceSqToBox", g(var6, var8, var10, var12, var14, var16, var18, var20, var22), b(var6, var8, var10, var12, var14, var16, var18, var20, var22));
         double var24 = b(var1, 2000.0);
         var3 += c("wrapDegrees", l(var24), g(var24));
         double var26 = b(var1, 360.0);
         double var28 = b(var1, 360.0);
         double var30 = Math.abs(b(var1, 30.0));
         var3 += c("stepAngle", k(var26, var28, var30), e(var26, var28, var30));
         double var32 = b(var1, 50.0);
         double var34 = b(var1, 50.0);
         double var36 = var34 + Math.abs(b(var1, 50.0));
         var3 += c("clamp", p(var32, var34, var36), l(var32, var34, var36));
         boolean var38 = n(b(var1, 20.0), Math.abs(b(var1, 20.0)), Math.abs(b(var1, 10.0)), Math.abs(b(var1, 10.0)));
         double var39 = b(var1, 20.0);
         double var41 = Math.abs(b(var1, 20.0));
         double var43 = Math.abs(b(var1, 10.0));
         double var45 = Math.abs(b(var1, 10.0));
         var3 += d("shouldStartDive", n(var39, var41, var43, var45), i(var39, var41, var43, var45));
         double var47 = b(var1, 64.0);
         double var49 = b(var1, 64.0);
         double var51 = Math.abs(b(var1, 8.0));
         double var53 = b(var1, 8.0);
         double var55 = Math.abs(b(var1, 6.0));
         var3 += d("freefallMissed", o(var47, var49, var51, var53, var55), j(var47, var49, var51, var53, var55));
         double[] var57 = new double[]{b(var1, 64.0), 60.0 + Math.abs(b(var1, 20.0)), b(var1, 64.0)};
         double[] var58 = new double[]{b(var1, 2.0), b(var1, 2.0), b(var1, 2.0)};
         double var59 = 1.62;
         double[] var61 = new double[]{var12, var14, var16, var18, var20, var22};
         double[] var62 = new double[]{b(var1, 1.0), b(var1, 1.0)};
         double var63 = 3.0 + Math.abs(b(var1, 3.0));
         double var65 = Math.abs(b(var1, 2.0));
         byte var67 = 40;
         int var68 = h(var57, var58, var59, var61, var62, var63, var65, var67);
         int var69 = a(
            var57[0],
            var57[1],
            var57[2],
            var58[0],
            var58[1],
            var58[2],
            var59,
            var61[0],
            var61[1],
            var61[2],
            var61[3],
            var61[4],
            var61[5],
            var62[0],
            var62[1],
            var63,
            var65,
            var67
         );
         if (var68 != var69) {
            if (++var3 <= 10) {
               System.out.printf("freefallImpactTick MISMATCH ref=%d nat=%d%n", var68, var69);
            }
         }

         var4 += e("yawTo", i(var6, var10, var18, var22), c(var6, var10, var18, var22), 2L);
         var4 += e("pitchTo", j(var6, var8, var10, var18, var20, var22), d(var6, var8, var10, var18, var20, var22), 2L);
         var4 += e("climbPitch", m(b(var1, 20.0), Math.abs(b(var1, 30.0)), Math.abs(b(var1, 40.0))), h(var39, var41, var43), 2L);
      }

      System.out.printf("done: exactFails=%d ulpFails=%d (ulp fails expected to be ~0; trig may differ)%n", var3, var4);
      if (e) {
         System.out.print("");
      }
   }

   private static double b(Random var0, double var1) {
      return (var0.nextDouble() * 2.0 - 1.0) * var1;
   }

   private static int c(String var0, double var1, double var3) {
      if (Double.doubleToRawLongBits(var1) != Double.doubleToRawLongBits(var3)) {
         System.out.printf("%s EXACT MISMATCH ref=%s nat=%s%n", var0, var1, var3);
         return 1;
      } else {
         return 0;
      }
   }

   private static int d(String var0, boolean var1, boolean var2) {
      if (var1 != var2) {
         System.out.printf("%s BOOL MISMATCH ref=%b nat=%b%n", var0, var1, var2);
         return 1;
      } else {
         return 0;
      }
   }

   private static int e(String var0, double var1, double var3, long var5) {
      long var7 = Double.doubleToLongBits(var1);
      long var9 = Double.doubleToLongBits(var3);
      long var11 = Math.abs(var7 - var9);
      if (var11 > var5) {
         System.out.printf("%s ULP MISMATCH (%d) ref=%s nat=%s%n", var0, var11, var1, var3);
         return 1;
      } else {
         return 0;
      }
   }

   private static double f(double var0) {
      return Math.toDegrees(var0);
   }

   private static double g(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      double var18 = Math.max(Math.max(var6 - var0, 0.0), var0 - var12);
      double var20 = Math.max(Math.max(var8 - var2, 0.0), var2 - var14);
      double var22 = Math.max(Math.max(var10 - var4, 0.0), var4 - var16);
      return var18 * var18 + var20 * var20 + var22 * var22;
   }

   private static int h(double[] var0, double[] var1, double var2, double[] var4, double[] var5, double var6, double var8, int var10) {
      double var11 = var0[0];
      double var13 = var0[1];
      double var15 = var0[2];
      double var17 = var1[0];
      double var19 = var1[1];
      double var21 = var1[2];
      double var23 = var13;
      double var25 = var6 * var6;

      for (int var27 = 1; var27 <= var10; var27++) {
         var11 += var17;
         var13 += var19;
         var15 += var21;
         var19 = (var19 - 0.08) * 0.98;
         var17 *= 0.91;
         var21 *= 0.91;
         if (var13 < var4[1]) {
            return -1;
         }

         int var28 = Math.min(var27, 10);
         double var29 = var5[0] * var28;
         double var31 = var5[1] * var28;
         double var33 = g(var11, var13 + var2, var15, var4[0] + var29, var4[1], var4[2] + var31, var4[3] + var29, var4[4], var4[5] + var31);
         if (var33 <= var25 && var23 - var13 >= var8) {
            return var27;
         }
      }

      return -1;
   }

   private static double i(double var0, double var2, double var4, double var6) {
      return f(Math.atan2(var6 - var2, var4 - var0)) - 90.0;
   }

   private static double j(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = Math.hypot(var6 - var0, var10 - var4);
      return -f(Math.atan2(var8 - var2, var12));
   }

   private static double k(double var0, double var2, double var4) {
      double var6 = l(var2 - var0);
      if (var4 > 0.0 && Math.abs(var6) > var4) {
         var6 = Math.copySign(var4, var6);
      }

      return var0 + var6;
   }

   private static double l(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   private static double m(double var0, double var2, double var4) {
      double var6 = -f(Math.atan2(var0, Math.max(var2, 0.001)));
      return p(var6, -Math.abs(var4), 20.0);
   }

   private static boolean n(double var0, double var2, double var4, double var6) {
      return var0 >= var4 - 1.0 && var2 <= var6;
   }

   private static boolean o(double var0, double var2, double var4, double var6, double var8) {
      return var0 < var2 + 0.25 ? true : var6 >= 0.0 && var4 > var8 && var4 > var6 + 0.05;
   }

   private static double p(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : Math.min(var0, var4);
   }

}
