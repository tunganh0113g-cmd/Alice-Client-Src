package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class fg {
   public static final int a = 256;
   public static final int b = 7;
   public static final int c = 2;
   private static volatile boolean d;
private fg() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12W2OffscreenArrows.linkage", var0);
   }

   public static boolean c(double[] var0) {
      return var0 != null && var0.length >= 7;
   }

   public static boolean d(double var0, double var2, double var4, double var6, double var8, int var10, int var11, int[] var12) {
      return var10 >= 0 && var10 <= 256 && var11 >= 0 && var11 <= 4096 && var12 != null && var12.length >= 2;
   }

   public static boolean e(int var0) {
      return var0 >= 0 && var0 <= 256;
   }

   public static double f(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   public static double g(double var0, double var2, double var4, double var6, double var8) {
      return h(var0, var2, var4, var6, var8);
   }

   public static double h(double var0, double var2, double var4, double var6, double var8) {
      double var10 = Math.toDegrees(Math.atan2(var8 - var2, var6 - var0)) - 90.0;
      return f(var10 - var4);
   }

   public static double i(boolean var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17) {
      return j(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17);
   }

   public static double j(boolean var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17) {
      double var19 = var1 - var5;
      double var21 = var3 - var7;
      return var0 && var19 * var19 + var21 * var21 > 1.0 ? Math.atan2(var19, -var21) : Math.toRadians(h(var9, var11, var13, var15, var17));
   }

   public static int k(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return l(var0, var1, var2, var3);
      }

      try {
         return c(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return l(var0, var1, var2, var3);
      }
   }

   public static int l(int var0, int var1, int var2, int var3) {
      return Math.min(var0, Math.max(10, Math.min(var1, var2) / 2 - var3 - 14));
   }

   public static boolean m(
      boolean var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      boolean var25,
      double[] var26
   ) {
      return n(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var26);
   }

   public static boolean n(
      boolean var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      boolean var25,
      double[] var26
   ) {
      if (var26 != null && var26.length >= 7) {
         double var27 = j(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17);
         double var29 = Math.sin(var27);
         double var31 = Math.cos(var27);
         float var33 = (float)var5 + (float)(var29 * var21);
         float var34 = (float)var7 - (float)(var31 * var21);
         double var35 = Math.sqrt(var19);
         int var37 = var25 ? (int)(255.0 * (1.0 - 0.7 * var35 / var23)) : 255;
         var26[0] = var27;
         var26[1] = var33;
         var26[2] = var34;
         var26[3] = var29;
         var26[4] = var31;
         var26[5] = var35;
         var26[6] = var37;
         return true;
      } else {
         return false;
      }
   }

   public static boolean o(double var0, double var2, double var4, double var6, double var8, int var10, int var11, int[] var12) {
      if (a() && d(var0, var2, var4, var6, var8, var10, var11, var12)) {
         try {
            boolean var13 = e(var0, var2, var4, var6, var8, var10, var11, var12);
            return var13 ? true : p(var0, var2, var4, var6, var8, var10, var11, var12);
         } catch (LinkageError var14) {
            b(var14);
            return p(var0, var2, var4, var6, var8, var10, var11, var12);
         } catch (IllegalArgumentException var15) {
            ReportOnce.report("NativeN12W2OffscreenArrows.labelCoords native", var15);
            return p(var0, var2, var4, var6, var8, var10, var11, var12);
         }
      } else {
         return p(var0, var2, var4, var6, var8, var10, var11, var12);
      }
   }

   public static boolean p(double var0, double var2, double var4, double var6, double var8, int var10, int var11, int[] var12) {
      if (var12 != null && var12.length >= 2) {
         double var13 = var8 + var10 + 3.0 + Math.abs(var4) * var11 / 2.0 + Math.abs(var6) * 4.5;
         double var15 = var0 + var4 * var13;
         double var17 = var2 - var6 * var13;
         var12[0] = (int)Math.round(var15 - var11 / 2.0);
         var12[1] = (int)Math.round(var17 - 4.0);
         return true;
      } else {
         return false;
      }
   }

   public static int[] q(int var0) {
      if (a() && e(var0)) {
         try {
            int[] var1 = f(var0);
            return var1 != null && var1.length == (var0 + 1) * 2 ? var1 : null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12W2OffscreenArrows.arrowSpans native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] r(int var0) {
      if (var0 >= 0 && var0 <= 256) {
         int var1 = var0 + 1;
         int[] var2 = new int[var1 * 2];

         for (int var3 = 0; var3 <= var0; var3++) {
            int var4 = Math.round(var3 * 0.65F);
            int var5 = -var0 + var3;
            var2[var3 * 2] = var4;
            var2[var3 * 2 + 1] = var5;
         }

         return var2;
      } else {
         return null;
      }
   }

   public static double s(double var0, double var2, double var4, double var6, double var8) {
      return a(var0, var2, var4, var6, var8);
   }

   public static double t(boolean var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17) {
      return b(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17);
   }

   public static int u(int var0, int var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static boolean v(
      boolean var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      boolean var25,
      double[] var26
   ) {
      return d(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var26);
   }

   public static boolean w(double var0, double var2, double var4, double var6, double var8, int var10, int var11, int[] var12) {
      return e(var0, var2, var4, var6, var8, var10, var11, var12);
   }

   public static int[] x(int var0) {
      return f(var0);
   }

   public static native double a(double var0, double var2, double var4, double var6, double var8);

   public static native double b(
      boolean var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17
   );

   public static native int c(int var0, int var1, int var2, int var3);

   public static native boolean d(
      boolean var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      boolean var25,
      double[] var26
   );

   public static native boolean e(double var0, double var2, double var4, double var6, double var8, int var10, int var11, int[] var12);

   public static native int[] f(int var0);

}
