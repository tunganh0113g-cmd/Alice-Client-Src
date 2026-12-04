package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class nQ {
   public static final int a = 7;
   public static final int b = 2;
   public static final int c = 6;
   public static final int d = 10;
   public static final int e = 65536;
   private static volatile boolean f;
private nQ() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(LinkageError var0) {
      f = true;
      ReportOnce.report("NativeN12W2Slider.linkage", var0);
   }

   public static boolean c(double[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static boolean d(int[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static double e(double var0, int var2, int var3) {
      if (!a()) {
         return p(var0, var2, var3);
      }

      try {
         return a(var0, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return p(var0, var2, var3);
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2Slider.step", var6);
         return p(var0, var2, var3);
      }
   }

   public static double f(double var0, int var2, int var3, double var4, double var6) {
      if (!a()) {
         return o(var0, var2, var3, var4, var6);
      }

      try {
         return b(var0, var2, var3, var4, var6);
      } catch (LinkageError var9) {
         b(var9);
         return o(var0, var2, var3, var4, var6);
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("NativeN12W2Slider.centreOf", var10);
         return o(var0, var2, var3, var4, var6);
      }
   }

   public static double g(double var0, int var2, int var3, double var4, double var6, int var8) {
      if (!a()) {
         return q(var0, var2, var3, var4, var6, var8);
      }

      try {
         return c(var0, var2, var3, var4, var6, var8);
      } catch (LinkageError var10) {
         b(var10);
         return q(var0, var2, var3, var4, var6, var8);
      } catch (IllegalArgumentException var11) {
         ReportOnce.report("NativeN12W2Slider.valueAt", var11);
         return q(var0, var2, var3, var4, var6, var8);
      }
   }

   public static double[] h(double var0, int var2, int var3, int var4, int var5, double var6, double var8, double[] var10) {
      if (!a()) {
         double[] var14 = r(var0, var2, var3, var4, var5, var6, var8);
         return m(var14, var10);
      }

      try {
         double[] var11 = d(var0, var2, var3, var4, var5, var6, var8);
         if (var11 != null && var11.length == 5) {
            return m(var11, var10);
         }

         ReportOnce.report("NativeN12W2Slider.layoutStandard result", new IllegalStateException("invalid result"));
         return m(r(var0, var2, var3, var4, var5, var6, var8), var10);
      } catch (LinkageError var12) {
         b(var12);
         return m(r(var0, var2, var3, var4, var5, var6, var8), var10);
      } catch (IllegalArgumentException var13) {
         ReportOnce.report("NativeN12W2Slider.layoutStandard", var13);
         return m(r(var0, var2, var3, var4, var5, var6, var8), var10);
      }
   }

   public static double[] i(double var0, int var2, int var3, int var4, int var5, double var6, double var8, double[] var10) {
      if (!a()) {
         double[] var14 = s(var0, var2, var3, var4, var5, var6, var8);
         return m(var14, var10);
      }

      try {
         double[] var11 = e(var0, var2, var3, var4, var5, var6, var8);
         if (var11 != null && var11.length == 7) {
            return m(var11, var10);
         }

         ReportOnce.report("NativeN12W2Slider.layoutSketch result", new IllegalStateException("invalid result"));
         return m(s(var0, var2, var3, var4, var5, var6, var8), var10);
      } catch (LinkageError var12) {
         b(var12);
         return m(s(var0, var2, var3, var4, var5, var6, var8), var10);
      } catch (IllegalArgumentException var13) {
         ReportOnce.report("NativeN12W2Slider.layoutSketch", var13);
         return m(s(var0, var2, var3, var4, var5, var6, var8), var10);
      }
   }

   public static double[] j(double[] var0, int var1, int var2, double var3, double var5, int var7) {
      if (c(var0) && a()) {
         try {
            double[] var8 = f(var0, var1, var2, var3, var5, var7);
            if (var8 != null && var8.length == var0.length) {
               return var8;
            }

            ReportOnce.report("NativeN12W2Slider.valueAtBatch result", new IllegalStateException("invalid batch"));
            return t(var0, var1, var2, var3, var5, var7);
         } catch (LinkageError var9) {
            b(var9);
            return t(var0, var1, var2, var3, var5, var7);
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2Slider.valueAtBatch", var10);
            return t(var0, var1, var2, var3, var5, var7);
         }
      } else {
         return t(var0, var1, var2, var3, var5, var7);
      }
   }

   public static double[] k(double[] var0, int var1, int var2, double var3, double var5) {
      if (c(var0) && a()) {
         try {
            double[] var7 = g(var0, var1, var2, var3, var5);
            if (var7 != null && var7.length == var0.length) {
               return var7;
            }

            ReportOnce.report("NativeN12W2Slider.centreOfBatch result", new IllegalStateException("invalid batch"));
            return u(var0, var1, var2, var3, var5);
         } catch (LinkageError var8) {
            b(var8);
            return u(var0, var1, var2, var3, var5);
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12W2Slider.centreOfBatch", var9);
            return u(var0, var1, var2, var3, var5);
         }
      } else {
         return u(var0, var1, var2, var3, var5);
      }
   }

   public static double[] l(double[] var0, int[] var1, int[] var2) {
      if (c(var0) && d(var1) && d(var2) && a()) {
         if (var0.length == var1.length && var0.length == var2.length) {
            try {
               double[] var3 = h(var0, var1, var2);
               if (var3 != null && var3.length == var0.length) {
                  return var3;
               }

               ReportOnce.report("NativeN12W2Slider.stepBatch result", new IllegalStateException("invalid batch"));
               return v(var0, var1, var2);
            } catch (LinkageError var4) {
               b(var4);
               return v(var0, var1, var2);
            } catch (IllegalArgumentException var5) {
               ReportOnce.report("NativeN12W2Slider.stepBatch", var5);
               return v(var0, var1, var2);
            }
         } else {
            return v(var0, var1, var2);
         }
      } else {
         return v(var0, var1, var2);
      }
   }

   private static double[] m(double[] var0, double[] var1) {
      if (var1 != null && var1.length >= var0.length) {
         System.arraycopy(var0, 0, var1, 0, var0.length);
         return var1;
      } else {
         return var0;
      }
   }

   public static int n(int var0) {
      return Math.max(1, var0 - 7);
   }

   public static double o(double var0, int var2, int var3, double var4, double var6) {
      double var8 = var6 > var4 ? Math.max(0.0, Math.min(1.0, (var0 - var4) / (var6 - var4))) : 0.0;
      return var2 + 3.5 + var8 * n(var3);
   }

   public static double p(double var0, int var2, int var3) {
      double var4 = Math.pow(10.0, -Math.max(0, var3));
      double var6 = var0 / Math.max(1, var2);
      if (Double.isFinite(var6) && !(var6 <= var4)) {
         double var8 = Math.pow(10.0, Math.floor(Math.log10(var6)));

         for (double var13 : new double[]{1.0, 2.0, 5.0, 10.0}) {
            double var15 = var13 * var8;
            if (var15 >= var6 * 0.999999999) {
               return Math.max(var4, var15);
            }
         }

         return Math.max(var4, 10.0 * var8);
      } else {
         return var4;
      }
   }

   public static double q(double var0, int var2, int var3, double var4, double var6, int var8) {
      int var9 = n(var3);
      double var10 = (var0 - var2 - 3.5) / var9;
      if (!(var6 > var4) || var10 <= 0.0) {
         return var4;
      }

      if (var10 >= 1.0) {
         return var6;
      }

      double var12 = var4 + var10 * (var6 - var4);
      double var14 = p(var6 - var4, var9, var8);
      double var16 = Math.round(var12 / var14) * var14;
      double var18 = Math.pow(10.0, Math.max(0, var8));
      return Math.max(var4, Math.min(var6, Math.round(var16 * var18) / var18));
   }

   public static double[] r(double var0, int var2, int var3, int var4, int var5, double var6, double var8) {
      double var10 = o(var0, var2, var4, var6, var8);
      int var12 = var3 + (var5 - 2) / 2;
      int var13 = (int)Math.round(var10 - var2);
      int var14 = (int)Math.round(var10 - 3.5);
      var14 = Math.max(var2, Math.min(var14, var2 + var4 - 7));
      int var15 = var3 + (var5 - 7) / 2;
      return new double[]{var10, var13, var14, var15, var12};
   }

   public static double[] s(double var0, int var2, int var3, int var4, int var5, double var6, double var8) {
      double var10 = o(var0, var2, var4, var6, var8);
      int var12 = var3 + (var5 - 6) / 2;
      int var13 = (int)Math.round(var10 - var2);
      float var14 = 10.0F;
      float var15 = (float)Math.max(var2 + var14 / 2.0F, Math.min(var10, var2 + var4 - var14 / 2.0F));
      float var16 = var3 + var5 / 2.0F;
      int var17 = Math.round(var15 - var14 / 2.0F) + 1;
      int var18 = Math.round(var16 - var14 / 2.0F) + 1;
      return new double[]{var10, var13, var15, var16, var12, var17, var18};
   }

   public static double[] t(double[] var0, int var1, int var2, double var3, double var5, int var7) {
      if (var0 == null) {
         return null;
      }

      double[] var8 = new double[var0.length];

      for (int var9 = 0; var9 < var0.length; var9++) {
         var8[var9] = q(var0[var9], var1, var2, var3, var5, var7);
      }

      return var8;
   }

   public static double[] u(double[] var0, int var1, int var2, double var3, double var5) {
      if (var0 == null) {
         return null;
      }

      double[] var7 = new double[var0.length];

      for (int var8 = 0; var8 < var0.length; var8++) {
         var7[var8] = o(var0[var8], var1, var2, var3, var5);
      }

      return var7;
   }

   public static double[] v(double[] var0, int[] var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = Math.min(var0.length, Math.min(var1.length, var2.length));
         double[] var4 = new double[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            var4[var5] = p(var0[var5], var1[var5], var2[var5]);
         }

         return var4;
      } else {
         return null;
      }
   }

   public static double w(double var0, int var2, int var3) {
      return a(var0, var2, var3);
   }

   public static double x(double var0, int var2, int var3, double var4, double var6) {
      return b(var0, var2, var3, var4, var6);
   }

   public static double y(double var0, int var2, int var3, double var4, double var6, int var8) {
      return c(var0, var2, var3, var4, var6, var8);
   }

   public static double[] z(double var0, int var2, int var3, int var4, int var5, double var6, double var8) {
      return d(var0, var2, var3, var4, var5, var6, var8);
   }

   public static double[] A(double var0, int var2, int var3, int var4, int var5, double var6, double var8) {
      return e(var0, var2, var3, var4, var5, var6, var8);
   }

   public static double[] B(double[] var0, int var1, int var2, double var3, double var5, int var7) {
      return f(var0, var1, var2, var3, var5, var7);
   }

   public static double[] C(double[] var0, int var1, int var2, double var3, double var5) {
      return g(var0, var1, var2, var3, var5);
   }

   public static double[] D(double[] var0, int[] var1, int[] var2) {
      return h(var0, var1, var2);
   }

   public static native double a(double var0, int var2, int var3);

   public static native double b(double var0, int var2, int var3, double var4, double var6);

   public static native double c(double var0, int var2, int var3, double var4, double var6, int var8);

   public static native double[] d(double var0, int var2, int var3, int var4, int var5, double var6, double var8);

   public static native double[] e(double var0, int var2, int var3, int var4, int var5, double var6, double var8);

   public static native double[] f(double[] var0, int var1, int var2, double var3, double var5, int var7);

   public static native double[] g(double[] var0, int var1, int var2, double var3, double var5);

   public static native double[] h(double[] var0, int[] var1, int[] var2);

}
