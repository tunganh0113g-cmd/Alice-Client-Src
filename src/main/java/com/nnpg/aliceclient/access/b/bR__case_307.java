package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class bR {
   public static final double a = 4096.0;
   public static final long b = 8196L;
   public static final long c = 67174416L;
   public static final int d = 4096;
   public static final int e = Integer.MIN_VALUE;
   private static volatile boolean f;
private bR() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(LinkageError var0) {
      f = true;
      ReportOnce.report("NativeN12RadialGeometry.linkage", var0);
   }

   public static boolean c(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!Double.isFinite(var0)
         || !Double.isFinite(var2)
         || !Double.isFinite(var4)
         || !Double.isFinite(var6)
         || !Double.isFinite(var8)
         || !Double.isFinite(var10)) {
         return false;
      }

      if (var6 <= 0.0 || var6 < var4 || var10 <= 0.0) {
         return true;
      }

      if (!(var6 > 4096.0) && !(var4 < -4096.0)) {
         double var12 = Math.floor(var0 - var6);
         double var14 = Math.ceil(var0 + var6);
         double var16 = Math.floor(var2 - var6);
         double var18 = Math.ceil(var2 + var6);
         double var20 = -2.147483646E9;
         double var22 = 2.147483645E9;
         if (var12 >= var20 && var14 <= var22 && var16 >= var20 && var18 <= var22) {
            long var24 = (long)((int)var14) - (int)var12;
            long var26 = (long)((int)var18) - (int)var16;
            return var24 >= 0L && var26 >= 0L && var24 <= 8196L && var26 <= 8196L ? var24 * var26 <= 67174416L : false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean d(int var0, double var1) {
      return var0 >= 0 && var0 <= 4096 && Double.isFinite(var1);
   }

   public static Double e(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("RadialGeometry.normalize native", var4);
         return null;
      }
   }

   public static Double f(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("RadialGeometry.angleOf native", var6);
         return null;
      }
   }

   public static int g(double var0, int var2) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var3 = c(var0, var2);
         if (var2 < 1 ? var3 != -1 : var3 < 0 || var3 >= var2) {
            ReportOnce.report("RadialGeometry.sliceFromAngle native result", new IllegalStateException("out-of-range slice index: " + var3));
            return Integer.MIN_VALUE;
         } else {
            return var3;
         }
      } catch (LinkageError var4) {
         b(var4);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("RadialGeometry.sliceFromAngle native", var5);
         return Integer.MIN_VALUE;
      }
   }

   public static int h(double var0, double var2, double var4, int var6) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var7 = d(var0, var2, var4, var6);
         if (var7 != -1 && (var6 < 1 || var7 < 0 || var7 >= var6)) {
            ReportOnce.report("RadialGeometry.slice native result", new IllegalStateException("out-of-range slice index: " + var7));
            return Integer.MIN_VALUE;
         } else {
            return var7;
         }
      } catch (LinkageError var8) {
         b(var8);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("RadialGeometry.slice native", var9);
         return Integer.MIN_VALUE;
      }
   }

   public static double[] i(int var0, int var1, double var2) {
      if (!a()) {
         return null;
      }

      try {
         double[] var4 = e(var0, var1, var2);
         if (var4 != null && var4.length == 2) {
            return var4;
         }

         ReportOnce.report("RadialGeometry.sliceCentreOffset native result", new IllegalStateException("invalid offset array"));
         return null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("RadialGeometry.sliceCentreOffset native", var6);
         return null;
      }
   }

   public static double[] j(int var0, double var1) {
      if (a() && d(var0, var1)) {
         try {
            double[] var3 = f(var0, var1);
            if (var3 != null && var3.length == var0 * 2) {
               return var3;
            }

            ReportOnce.report("RadialGeometry.allSliceCentreOffsets native result", new IllegalStateException("invalid batch offset array"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("RadialGeometry.allSliceCentreOffsets native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (a() && c(var0, var2, var4, var6, var8, var10)) {
         try {
            int[] var12 = g(var0, var2, var4, var6, var8, var10);
            if (var12 != null && var12.length % 3 == 0) {
               return var12;
            }

            ReportOnce.report("RadialGeometry.sectorSpans native result", new IllegalStateException("invalid sectorSpans triple array"));
            return null;
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (IllegalArgumentException var14) {
            ReportOnce.report("RadialGeometry.sectorSpans native", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double l(double var0) {
      return a(var0);
   }

   public static double m(double var0, double var2) {
      return b(var0, var2);
   }

   public static int n(double var0, int var2) {
      return c(var0, var2);
   }

   public static int o(double var0, double var2, double var4, int var6) {
      return d(var0, var2, var4, var6);
   }

   public static double[] p(int var0, int var1, double var2) {
      return e(var0, var1, var2);
   }

   public static double[] q(int var0, double var1) {
      return f(var0, var1);
   }

   public static int[] r(double var0, double var2, double var4, double var6, double var8, double var10) {
      return g(var0, var2, var4, var6, var8, var10);
   }

   public static native double a(double var0);

   public static native double b(double var0, double var2);

   public static native int c(double var0, int var2);

   public static native int d(double var0, double var2, double var4, int var6);

   public static native double[] e(int var0, int var1, double var2);

   public static native double[] f(int var0, double var1);

   public static native int[] g(double var0, double var2, double var4, double var6, double var8, double var10);

}
