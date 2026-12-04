package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ln {
   private static final int a = 16384;
private ln() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(double[] var0) {
      return var0 != null && var0.length % 6 == 0 && var0.length <= 98304;
   }

   public static boolean c(int var0, int var1, int var2) {
      return var0 >= -1 && var0 <= 1 && var1 >= -1 && var1 <= 1 && var2 >= -1 && var2 <= 1 && Math.abs(var0) + Math.abs(var1) + Math.abs(var2) == 1;
   }

   public static Boolean d(double[] var0, double var1, double var3, double var5, double var7, double var9) {
      if (a() && b(var0)) {
         try {
            return a(var0, var1, var3, var5, var7, var9);
         } catch (LinkageError | IllegalArgumentException var12) {
            ReportOnce.report("EscapeRouteGuard.covers native", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] e(double[] var0, int var1, int var2, double var3, double var5) {
      if (a() && b(var0)) {
         try {
            return b(var0, var1, var2, var3, var5);
         } catch (LinkageError | IllegalArgumentException var8) {
            ReportOnce.report("EscapeRouteGuard.supportedHeights native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double f(double[] var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      if (a() && b(var0)) {
         try {
            return c(var0, var1, var3, var5, var7, var9, var11, var13);
         } catch (LinkageError | IllegalArgumentException var16) {
            ReportOnce.report("EscapeRouteGuard.supportedStepHeight native", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean g(double[] var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      if (a() && b(var0)) {
         try {
            return d(var0, var1, var3, var5, var7, var9, var11, var13, var15);
         } catch (LinkageError | IllegalArgumentException var18) {
            ReportOnce.report("EscapeRouteGuard.supportedContact native", var18);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean h(
      double[] var0,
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
      double var25
   ) {
      if (a() && b(var0)) {
         try {
            return e(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
         } catch (LinkageError | IllegalArgumentException var28) {
            ReportOnce.report("EscapeRouteGuard.continuousFlatContact native", var28);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean i(
      double[] var0,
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
      double var25,
      double var27,
      double var29
   ) {
      if (a() && b(var0)) {
         try {
            return f(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var27, var29);
         } catch (LinkageError | IllegalArgumentException var32) {
            ReportOnce.report("EscapeRouteGuard.retreatSupported native", var32);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] j(double[] var0, int var1, int var2, int var3, boolean var4) {
      if (a() && b(var0) && c(var1, var2, var3)) {
         try {
            double[] var5 = g(var0, var1, var2, var3, var4);
            int var6 = var0.length == 0 ? 0 : 6;
            return var5 != null && var5.length == var6 ? var5 : null;
         } catch (LinkageError | IllegalArgumentException var7) {
            ReportOnce.report("EscapeRouteGuard.movingPistonEnvelope native", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean k(double[] var0, int var1, int var2) {
      if (a() && b(var0)) {
         try {
            return h(var0, var1, var2);
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("EscapeRouteGuard.routeInfluencedByChunk native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean l(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0, var2);
      } catch (LinkageError | IllegalArgumentException var5) {
         ReportOnce.report("EscapeRouteGuard.restingHeight native", var5);
         return null;
      }
   }

   public static Boolean m(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return j(var0, var2, var4);
      } catch (LinkageError | IllegalArgumentException var7) {
         ReportOnce.report("EscapeRouteGuard.sameStandingHeight native", var7);
         return null;
      }
   }

   public static boolean n(double[] var0, double var1, double var3, double var5, double var7, double var9) {
      return a(var0, var1, var3, var5, var7, var9);
   }

   public static double[] o(double[] var0, int var1, int var2, double var3, double var5) {
      return b(var0, var1, var2, var3, var5);
   }

   public static double p(double[] var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      return c(var0, var1, var3, var5, var7, var9, var11, var13);
   }

   public static boolean q(double[] var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      return d(var0, var1, var3, var5, var7, var9, var11, var13, var15);
   }

   public static boolean r(
      double[] var0,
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
      double var25
   ) {
      return e(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
   }

   public static boolean s(
      double[] var0,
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
      double var25,
      double var27,
      double var29
   ) {
      return f(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var27, var29);
   }

   public static double[] t(double[] var0, int var1, int var2, int var3, boolean var4) {
      return g(var0, var1, var2, var3, var4);
   }

   public static boolean u(double[] var0, int var1, int var2) {
      return h(var0, var1, var2);
   }

   public static boolean v(double var0, double var2) {
      return i(var0, var2);
   }

   public static boolean w(double var0, double var2, double var4) {
      return j(var0, var2, var4);
   }

   public static native boolean a(double[] var0, double var1, double var3, double var5, double var7, double var9);

   public static native double[] b(double[] var0, int var1, int var2, double var3, double var5);

   public static native double c(double[] var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13);

   public static native boolean d(double[] var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15);

   public static native boolean e(
      double[] var0,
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
      double var25
   );

   public static native boolean f(
      double[] var0,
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
      double var25,
      double var27,
      double var29
   );

   public static native double[] g(double[] var0, int var1, int var2, int var3, boolean var4);

   public static native boolean h(double[] var0, int var1, int var2);

   public static native boolean i(double var0, double var2);

   public static native boolean j(double var0, double var2, double var4);

}
