package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class qk {
   public static final int a = 65536;
   private static volatile boolean b;
private qk() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2BreakProgress.linkage", var0);
   }

   public static Double c(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2BreakProgress.clampProgress native", var4);
         return null;
      }
   }

   public static double d(int var0) {
      if (!a()) {
         return Double.NaN;
      }

      try {
         return i(var0);
      } catch (LinkageError var2) {
         b(var2);
         return Double.NaN;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("NativeN12W2BreakProgress.stageToProgress native", var3);
         return Double.NaN;
      }
   }

   public static double e(int var0) {
      return var0 >= 0 && var0 <= 9 ? (var0 + 1) / 10.0 : -1.0;
   }

   public static double f(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }

   public static Integer g(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2BreakProgress.progressColor native", var4);
         return null;
      }
   }

   public static int h(double var0) {
      double var2 = Math.max(0.0, Math.min(1.0, var0));
      int var4 = var2 < 0.5 ? 255 : (int)Math.round(255.0 * (1.0 - var2) * 2.0);
      int var5 = var2 < 0.5 ? (int)Math.round(255.0 * var2 * 2.0) : 255;
      return var4 << 16 | var5 << 8 | 64;
   }

   public static Double i(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2BreakProgress.easeOut native", var4);
         return null;
      }
   }

   public static double j(double var0) {
      return 1.0 - Math.pow(1.0 - Math.max(0.0, Math.min(1.0, var0)), 2.0);
   }

   public static Double k(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2BreakProgress.smoothingFactor native", var4);
         return null;
      }
   }

   public static double l(double var0) {
      return 1.0 - Math.pow(0.75, Math.max(0.0, Math.min(var0, 0.25)) * 60.0);
   }

   public static Double m(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2, var4);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NativeN12W2BreakProgress.advanceShown native", var8);
         return null;
      }
   }

   public static double n(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static Double o(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2BreakProgress.boxInset native", var4);
         return null;
      }
   }

   public static double p(double var0) {
      double var2 = j(var0);
      return 0.5 * (1.0 - var2);
   }

   public static Double q(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return h(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2BreakProgress.spatialThemeOffset native", var4);
         return null;
      }
   }

   public static double r(int var0, int var1) {
      return (var0 * 7 + var1 * 3 & 15) / 16.0;
   }

   public static int[] s(double[] var0) {
      if (a() && var0 != null && var0.length <= 65536) {
         try {
            int[] var1 = j(var0);
            if (var1 != null && var1.length == var0.length) {
               return var1;
            }

            ReportOnce.report("NativeN12W2BreakProgress.progressColorBatch native result", new IllegalStateException("unexpected progressColorBatchNative length"));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12W2BreakProgress.progressColorBatch native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] t(double[] var0, double[] var1, double var2) {
      if (a() && var0 != null && var1 != null && var0.length == var1.length && var0.length <= 65536) {
         try {
            double[] var4 = k(var0, var1, var2);
            if (var4 != null && var4.length == var0.length * 2) {
               return var4;
            }

            ReportOnce.report("NativeN12W2BreakProgress.stepBatch native result", new IllegalStateException("unexpected stepBatchNative length"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2BreakProgress.stepBatch native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] u(double[] var0, double[] var1, double var2) {
      if (a() && var0 != null && var1 != null && var0.length == var1.length && var0.length <= 65536) {
         try {
            int[] var4 = l(var0, var1, var2);
            if (var4 != null && var4.length == var0.length) {
               return var4;
            }

            ReportOnce.report("NativeN12W2BreakProgress.stepColorsBatch native result", new IllegalStateException("unexpected stepColorsBatchNative length"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2BreakProgress.stepColorsBatch native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double v(double var0) {
      return a(var0);
   }

   public static int w(double var0) {
      return b(var0);
   }

   public static double x(double var0) {
      return c(var0);
   }

   public static double y(double var0) {
      return d(var0);
   }

   public static double z(double var0, double var2, double var4) {
      return e(var0, var2, var4);
   }

   public static double A(double var0) {
      return g(var0);
   }

   public static double B(int var0, int var1) {
      return h(var0, var1);
   }

   public static double C(int var0) {
      return i(var0);
   }

   public static int[] D(double[] var0) {
      return j(var0);
   }

   public static double[] E(double[] var0, double[] var1, double var2) {
      return k(var0, var1, var2);
   }

   public static int[] F(double[] var0, double[] var1, double var2) {
      return l(var0, var1, var2);
   }

   private static native double a(double var0);

   private static native int b(double var0);

   private static native double c(double var0);

   private static native double d(double var0);

   private static native double e(double var0, double var2, double var4);

   private static native double g(double var0);

   private static native double h(int var0, int var1);

   private static native double i(int var0);

   private static native int[] j(double[] var0);

   private static native double[] k(double[] var0, double[] var1, double var2);

   private static native int[] l(double[] var0, double[] var1, double var2);

}
