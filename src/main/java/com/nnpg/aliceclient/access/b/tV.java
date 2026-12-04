package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class tV {
   public static final int a = 65536;
   private static volatile boolean b;
private tV() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12Projection.linkage", var0);
   }

   public static boolean c(float[] var0, float[] var1, float[] var2) {
      return var0 != null && var1 != null && var2 != null && var0.length == var1.length && var0.length == var2.length && var0.length <= 65536;
   }

   public static boolean d(double[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static double[] e(float var0, float var1, float var2, double var3, double var5, boolean var7) {
      if (!a()) {
         return null;
      }

      try {
         double[] var8 = a(var0, var1, var2, var3, var5, var7);
         if (var8 == null || var8.length != 0 && var8.length != 3) {
            ReportOnce.report("Projection.toScreen native result", new IllegalStateException("unexpected toScreenFromClipNative length: " + (var8 == null ? -1 : var8.length)));
            return null;
         } else {
            return var8;
         }
      } catch (LinkageError var9) {
         b(var9);
         return null;
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("Projection.toScreen native", var10);
         return null;
      }
   }

   public static Double f(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("Projection.distanceScale native", var4);
         return null;
      }
   }

   public static double[] g(float[] var0, float[] var1, float[] var2, double var3, double var5, boolean var7) {
      if (a() && c(var0, var1, var2)) {
         try {
            double[] var8 = c(var0, var1, var2, var3, var5, var7);
            if (var8 != null && var8.length == var0.length << 2) {
               return var8;
            }

            ReportOnce.report("Projection.clipToScreenBatch native result", new IllegalStateException("unexpected toScreenFromClipBatchNative length: " + (var8 == null ? -1 : var8.length)));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("Projection.clipToScreenBatch native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] h(double[] var0) {
      if (a() && d(var0)) {
         try {
            double[] var1 = d(var0);
            if (var1 != null && var1.length == var0.length) {
               return var1;
            }

            ReportOnce.report("Projection.distanceScaleBatch native result", new IllegalStateException("unexpected distanceScaleBatchNative length: " + (var1 == null ? -1 : var1.length)));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("Projection.distanceScaleBatch native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] i(float var0, float var1, float var2, double var3, double var5, boolean var7) {
      return a(var0, var1, var2, var3, var5, var7);
   }

   public static double j(double var0) {
      return b(var0);
   }

   public static double[] k(float[] var0, float[] var1, float[] var2, double var3, double var5, boolean var7) {
      return c(var0, var1, var2, var3, var5, var7);
   }

   public static double[] l(double[] var0) {
      return d(var0);
   }

   public static native double[] a(float var0, float var1, float var2, double var3, double var5, boolean var7);

   public static native double b(double var0);

   public static native double[] c(float[] var0, float[] var1, float[] var2, double var3, double var5, boolean var7);

   public static native double[] d(double[] var0);

}
