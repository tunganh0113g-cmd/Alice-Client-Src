package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class gt {
   public static final int a = 4096;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 4;
   public static final int e = 8;
   public static final int f = 16;
   public static final int g = 32;
   public static final int h = 64;
   public static final int i = 128;
   public static final int j = 256;
   public static final int k = 512;
   public static final int l = 1024;
   public static final int m = 2048;
   public static final int n = 4096;
   public static final int o = 8192;
   public static final int p = 16384;
   public static final int q = 32768;
   public static final int r = 1;
   public static final int s = 2;
   public static final int t = 4;
   public static final int u = 8;
   public static final int v = 16;
   private static volatile boolean w;
private gt() {
   }

   public static boolean a() {
      return !w && dk.b();
   }

   private static void b(LinkageError var0) {
      w = true;
      ReportOnce.report("NativeN12JesusMath.linkage", var0);
   }

   public static boolean c(double[] var0, float[] var1, float[] var2, float[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         return var4 <= 4096 && var1.length == var4 && var2.length == var4 && var3.length == var4;
      } else {
         return false;
      }
   }

   public static boolean d(int[] var0, int[] var1, double[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         return var3 <= 4096 && var1.length == var3 && var2.length == var3;
      } else {
         return false;
      }
   }

   public static Boolean e(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2, var3, var4, var5, var6);
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("JesusMath.waterSolid native", var9);
         return null;
      }
   }

   public static Boolean f(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("JesusMath.lavaSolid native", var8);
         return null;
      }
   }

   public static Boolean g(boolean var0, boolean var1, int var2, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3);
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("JesusMath.lavaDangerous native", var7);
         return null;
      }
   }

   public static int h(boolean var0, boolean var1, boolean var2) {
      if (!a()) {
         return -1;
      }

      try {
         int var3 = d(var0, var1, var2);
         return (var3 & -4) == 0 ? var3 : -1;
      } catch (LinkageError var4) {
         b(var4);
         return -1;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("JesusMath.liquidContact native", var5);
         return -1;
      }
   }

   public static Boolean i(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("JesusMath.isMoving native", var4);
         return null;
      }
   }

   public static double[] j(double var0, float var2, float var3, float var4) {
      if (!a()) {
         return null;
      }

      try {
         double[] var5 = f(var0, var2, var3, var4);
         return var5 != null && var5.length == 2 ? var5 : null;
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("JesusMath.strafe native", var7);
         return null;
      }
   }

   public static Double k(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("JesusMath.ncpDrop native", var3);
         return null;
      }
   }

   public static double[] l(double[] var0, float[] var1, float[] var2, float[] var3) {
      if (a() && c(var0, var1, var2, var3)) {
         try {
            double[] var4 = h(var0, var1, var2, var3);
            return var4 != null && var4.length == var0.length * 2 ? var4 : null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("JesusMath.strafeBatch native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] m(int[] var0, int[] var1, double[] var2) {
      if (a() && d(var0, var1, var2)) {
         try {
            byte[] var3 = i(var0, var1, var2);
            return var3 != null && var3.length == var0.length ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("JesusMath.evaluateSurfaceBatch native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean n(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean o(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return b(var0, var1, var2, var3, var4, var5);
   }

   public static boolean p(boolean var0, boolean var1, int var2, double var3) {
      return c(var0, var1, var2, var3);
   }

   public static int q(boolean var0, boolean var1, boolean var2) {
      return d(var0, var1, var2);
   }

   public static boolean r(float var0, float var1) {
      return e(var0, var1);
   }

   public static double[] s(double var0, float var2, float var3, float var4) {
      return f(var0, var2, var3, var4);
   }

   public static double t(int var0) {
      return g(var0);
   }

   public static double[] u(double[] var0, float[] var1, float[] var2, float[] var3) {
      return h(var0, var1, var2, var3);
   }

   public static byte[] v(int[] var0, int[] var1, double[] var2) {
      return i(var0, var1, var2);
   }

   public static native boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6);

   public static native boolean b(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5);

   public static native boolean c(boolean var0, boolean var1, int var2, double var3);

   public static native int d(boolean var0, boolean var1, boolean var2);

   public static native boolean e(float var0, float var1);

   public static native double[] f(double var0, float var2, float var3, float var4);

   public static native double g(int var0);

   public static native double[] h(double[] var0, float[] var1, float[] var2, float[] var3);

   public static native byte[] i(int[] var0, int[] var1, double[] var2);

}
