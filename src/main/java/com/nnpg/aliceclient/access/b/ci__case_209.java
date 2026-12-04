package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ci {
   public static final double a = 0.5;
   public static final int b = 204;
   public static final int c = 84;
   public static final int d = 288;
   public static final int e = 516;
   public static final int f = 12;
   public static final double g = 1.0E8;
   public static final double h = 100.0;
   private static volatile boolean i;
private ci() {
   }

   public static boolean a() {
      return !i && dk.b();
   }

   private static void b(LinkageError var0) {
      i = true;
      ReportOnce.report("NativeN12W2Accessories.linkage", var0);
   }

   public static boolean c(double var0, double var2, double var4, float var6, float var7, double var8) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Math.abs(var0) <= 1.0E8
         && Math.abs(var2) <= 1.0E8
         && Math.abs(var4) <= 1.0E8
         && Float.isFinite(var6)
         && Float.isFinite(var7)
         && Double.isFinite(var8)
         && var8 > 0.0
         && var8 <= 100.0;
   }

   public static boolean d(double[] var0) {
      if (var0 != null && var0.length == 12) {
         for (double var4 : var0) {
            if (!Double.isFinite(var4) || Math.abs(var4) > 1.0E8) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean e(double var0) {
      return Double.isFinite(var0);
   }

   public static double[] f(double var0, double var2, double var4, float var6, float var7, double var8) {
      if (a() && c(var0, var2, var4, var6, var7, var8)) {
         try {
            double[] var10 = a(var0, var2, var4, var6, var7, var8);
            return var10 != null && var10.length == 12 ? var10 : null;
         } catch (LinkageError var11) {
            b(var11);
            return null;
         } catch (RuntimeException var12) {
            ReportOnce.report("NativeN12W2Accessories.computeFrame", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] g(double[] var0, double var1) {
      if (a() && d(var0) && e(var1)) {
         try {
            double[] var3 = b(var0, var1);
            return var3 != null && var3.length == 204 ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2Accessories.computeCrownGeometry", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] h(double var0, double var2, double var4, float var6, float var7, double var8, double var10) {
      if (a() && c(var0, var2, var4, var6, var7, var8) && e(var10)) {
         try {
            double[] var12 = c(var0, var2, var4, var6, var7, var8, var10);
            return var12 != null && var12.length == 204 ? var12 : null;
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (RuntimeException var14) {
            ReportOnce.report("NativeN12W2Accessories.computeCrownGeometryDirect", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] i(double[] var0) {
      if (a() && d(var0)) {
         try {
            double[] var1 = d(var0);
            return var1 != null && var1.length == 84 ? var1 : null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (RuntimeException var3) {
            ReportOnce.report("NativeN12W2Accessories.computeEarsGeometry", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] j(double var0, double var2, double var4, float var6, float var7, double var8) {
      if (a() && c(var0, var2, var4, var6, var7, var8)) {
         try {
            double[] var10 = e(var0, var2, var4, var6, var7, var8);
            return var10 != null && var10.length == 84 ? var10 : null;
         } catch (LinkageError var11) {
            b(var11);
            return null;
         } catch (RuntimeException var12) {
            ReportOnce.report("NativeN12W2Accessories.computeEarsGeometryDirect", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] k(double[] var0) {
      if (a() && d(var0)) {
         try {
            double[] var1 = f(var0);
            return var1 != null && var1.length == 288 ? var1 : null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (RuntimeException var3) {
            ReportOnce.report("NativeN12W2Accessories.computeHornsGeometry", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] l(double var0, double var2, double var4, float var6, float var7, double var8) {
      if (a() && c(var0, var2, var4, var6, var7, var8)) {
         try {
            double[] var10 = g(var0, var2, var4, var6, var7, var8);
            return var10 != null && var10.length == 288 ? var10 : null;
         } catch (LinkageError var11) {
            b(var11);
            return null;
         } catch (RuntimeException var12) {
            ReportOnce.report("NativeN12W2Accessories.computeHornsGeometryDirect", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] m(double[] var0, double var1) {
      if (a() && d(var0) && e(var1)) {
         try {
            double[] var3 = h(var0, var1);
            return var3 != null && var3.length == 516 ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2Accessories.computeWingsGeometry", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] n(double var0, double var2, double var4, float var6, float var7, double var8, double var10) {
      if (a() && c(var0, var2, var4, var6, var7, var8) && e(var10)) {
         try {
            double[] var12 = i(var0, var2, var4, var6, var7, var8, var10);
            return var12 != null && var12.length == 516 ? var12 : null;
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (RuntimeException var14) {
            ReportOnce.report("NativeN12W2Accessories.computeWingsGeometryDirect", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] o(double[] var0, double var1, double var3, double var5) {
      if (a() && d(var0) && Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5)) {
         try {
            double[] var7 = j(var0, var1, var3, var5);
            return var7 != null && var7.length == 3 ? var7 : null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2Accessories.transformPoint", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] p(double var0, double var2, double var4, float var6, float var7, double var8) {
      return a(var0, var2, var4, var6, var7, var8);
   }

   public static double[] q(double[] var0, double var1) {
      return b(var0, var1);
   }

   public static double[] r(double var0, double var2, double var4, float var6, float var7, double var8, double var10) {
      return c(var0, var2, var4, var6, var7, var8, var10);
   }

   public static double[] s(double[] var0) {
      return d(var0);
   }

   public static double[] t(double var0, double var2, double var4, float var6, float var7, double var8) {
      return e(var0, var2, var4, var6, var7, var8);
   }

   public static double[] u(double[] var0) {
      return f(var0);
   }

   public static double[] v(double var0, double var2, double var4, float var6, float var7, double var8) {
      return g(var0, var2, var4, var6, var7, var8);
   }

   public static double[] w(double[] var0, double var1) {
      return h(var0, var1);
   }

   public static double[] x(double var0, double var2, double var4, float var6, float var7, double var8, double var10) {
      return i(var0, var2, var4, var6, var7, var8, var10);
   }

   public static double[] y(double[] var0, double var1, double var3, double var5) {
      return j(var0, var1, var3, var5);
   }

   private static native double[] a(double var0, double var2, double var4, float var6, float var7, double var8);

   private static native double[] b(double[] var0, double var1);

   private static native double[] c(double var0, double var2, double var4, float var6, float var7, double var8, double var10);

   private static native double[] d(double[] var0);

   private static native double[] e(double var0, double var2, double var4, float var6, float var7, double var8);

   private static native double[] f(double[] var0);

   private static native double[] g(double var0, double var2, double var4, float var6, float var7, double var8);

   private static native double[] h(double[] var0, double var1);

   private static native double[] i(double var0, double var2, double var4, float var6, float var7, double var8, double var10);

   private static native double[] j(double[] var0, double var1, double var3, double var5);

}
