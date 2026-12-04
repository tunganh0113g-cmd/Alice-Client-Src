package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class oy {
   public static final int a = 65536;
   public static final int b = 1024;
   private static volatile boolean c;
private oy() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12W2Radar.linkage", var0);
   }

   public static boolean c(double[] var0, double[] var1) {
      return var0 != null && var1 != null && var0.length == var1.length && var0.length <= 65536;
   }

   public static boolean d(double[] var0, double[] var1, boolean[] var2) {
      return var0 != null && var1 != null && var2 != null && var0.length == var1.length && var0.length == var2.length && var0.length <= 65536;
   }

   public static double[] e(double var0, double var2, float var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         double[] var6 = a(var0, var2, var4, var5);
         if (var6 != null && var6.length == 2) {
            return var6;
         }

         ReportOnce.report("NativeN12W2Radar.project result", new IllegalStateException("unexpected projectNative length: " + (var6 == null ? -1 : var6.length)));
         return null;
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NativeN12W2Radar.project", var8);
         return null;
      }
   }

   public static int[] f(double var0, double var2, float var4, boolean var5, double var6, double var8, float var10, boolean var11) {
      if (!a()) {
         return null;
      }

      try {
         int[] var12 = b(var0, var2, var4, var5, var6, var8, var10, var11);
         if (var12 == null || var12.length != 0 && var12.length != 2) {
            ReportOnce.report("NativeN12W2Radar.transformBlip result", new IllegalStateException("unexpected transformBlipNative length: " + (var12 == null ? -1 : var12.length)));
            return null;
         } else {
            return var12;
         }
      } catch (LinkageError var13) {
         b(var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("NativeN12W2Radar.transformBlip", var14);
         return null;
      }
   }

   public static int[] g(float var0, int var1, int var2) {
      if (a() && var2 >= 0 && var2 <= 1024) {
         try {
            int[] var3 = c(var0, var1, var2);
            if (var3 != null && var3.length == var2 << 1) {
               return var3;
            }

            ReportOnce.report("NativeN12W2Radar.gridPoints result", new IllegalStateException("unexpected gridPointsNative length: " + (var3 == null ? -1 : var3.length)));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2Radar.gridPoints", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] h(double[] var0, double[] var1, float var2, boolean var3) {
      if (a() && c(var0, var1)) {
         try {
            double[] var4 = d(var0, var1, var2, var3);
            if (var4 != null && var4.length == var0.length << 1) {
               return var4;
            }

            ReportOnce.report("NativeN12W2Radar.projectBatch result", new IllegalStateException("unexpected projectBatchNative length: " + (var4 == null ? -1 : var4.length)));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2Radar.projectBatch", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(double[] var0, double[] var1, float var2, boolean var3, double var4, double var6, float var8, boolean[] var9) {
      if (a() && d(var0, var1, var9)) {
         try {
            int[] var10 = e(var0, var1, var2, var3, var4, var6, var8, var9);
            if (var10 != null && var10.length == var0.length * 3) {
               return var10;
            }

            ReportOnce.report("NativeN12W2Radar.transformBlipsBatch result", new IllegalStateException("unexpected transformBlipsBatchNative length: " + (var10 == null ? -1 : var10.length)));
            return null;
         } catch (LinkageError var11) {
            b(var11);
            return null;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("NativeN12W2Radar.transformBlipsBatch", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] j(double var0, double var2, float var4, boolean var5) {
      return a(var0, var2, var4, var5);
   }

   public static int[] k(double var0, double var2, float var4, boolean var5, double var6, double var8, float var10, boolean var11) {
      return b(var0, var2, var4, var5, var6, var8, var10, var11);
   }

   public static int[] l(float var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static double[] m(double[] var0, double[] var1, float var2, boolean var3) {
      return d(var0, var1, var2, var3);
   }

   public static int[] n(double[] var0, double[] var1, float var2, boolean var3, double var4, double var6, float var8, boolean[] var9) {
      return e(var0, var1, var2, var3, var4, var6, var8, var9);
   }

   public static native double[] a(double var0, double var2, float var4, boolean var5);

   public static native int[] b(double var0, double var2, float var4, boolean var5, double var6, double var8, float var10, boolean var11);

   public static native int[] c(float var0, int var1, int var2);

   public static native double[] d(double[] var0, double[] var1, float var2, boolean var3);

   public static native int[] e(double[] var0, double[] var1, float var2, boolean var3, double var4, double var6, float var8, boolean[] var9);

}
