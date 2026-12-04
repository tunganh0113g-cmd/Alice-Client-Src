package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class vS {
   public static final int a = 4096;
   public static final int b = 0;
   public static final int c = 1;
   public static final int d = 2;
   public static final int e = 3;
   public static final int f = 4;
   public static final int g = 0;
   public static final int h = 1;
   public static final int i = 2;
   public static final int j = 3;
   public static final int k = 4;
   public static final int l = 1;
   public static final int m = 2;
   public static final int n = 4;
   public static final int o = 8;
   public static final int p = 16;
   public static final int q = 32;
   public static final int r = 64;
   public static final int s = 128;
   public static final int t = 256;
   public static final int u = 512;
   public static final int v = 1;
   public static final int w = 2;
   public static final int x = 4;
   public static final int y = 8;
   public static final int z = 16;
   public static final int A = 32;
   public static final int B = 64;
   public static final int C = 8;
   public static final int D = 1792;
   public static final int E = 1;
   public static final int F = 2;
   private static volatile boolean G;
private vS() {
   }

   public static boolean a() {
      return !G && dk.b();
   }

   private static void b(LinkageError var0) {
      G = true;
      ReportOnce.report("NativeN12NoFall.linkage", var0);
   }

   public static boolean c(int[] var0, int[] var1, int[] var2, double[] var3, double[] var4, double[] var5) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         int var6 = var0.length;
         if (var6 <= 4096 && var1.length == var6 && var2.length == var6 && var3.length == var6 && var4.length == var6 && var5.length == var6) {
            for (int var10 : var1) {
               if (var10 < 0 || var10 > 4) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean d(double[] var0, int[] var1, double[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var2.length;
         return var3 <= 4096 && var0.length == var3 * 3 && var1.length == var3 * 3;
      } else {
         return false;
      }
   }

   public static Boolean e(boolean var0, boolean var1, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NoFallRules.spoofsGround native", var6);
         return null;
      }
   }

   public static Boolean f(boolean var0, double var1, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var3);
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NoFallRules.airPlaceTriggers native", var7);
         return null;
      }
   }

   public static Boolean g(double var0, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NoFallRules.placeTriggers native", var5);
         return null;
      }
   }

   public static Boolean h(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("NoFallRules.pickupTimedOut native", var3);
         return null;
      }
   }

   public static Boolean i(boolean var0, boolean var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NoFallRules.cancelsBounce native", var5);
         return null;
      }
   }

   public static Boolean j(boolean var0, boolean var1) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NoFallRules.paused native", var4);
         return null;
      }
   }

   public static int k(int var0, boolean var1) {
      if (a() && var0 >= 0 && var0 <= 4) {
         try {
            int var2 = g(var0, var1);
            if (var2 >= 0 && var2 <= 4) {
               return var2;
            }

            ReportOnce.report("NoFallRules.placedItem native", new IllegalStateException("unexpected native item kind: " + var2));
            return -1;
         } catch (LinkageError var3) {
            b(var3);
            return -1;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NoFallRules.placedItem native", var4);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static double[] l(int var0, int var1, int var2, double[] var3) {
      if (var3 != null && var3.length >= 6 && a()) {
         try {
            return h(var0, var1, var2, var3) ? var3 : null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NoFallRules.supportPoints native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean m(double var0, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NoFallRules.eyeAboveTop native", var5);
         return null;
      }
   }

   public static Boolean n(double var0, double var2, double var4, int var6, int var7, int var8, double var9) {
      if (!a()) {
         return null;
      }

      try {
         return j(var0, var2, var4, var6, var7, var8, var9);
      } catch (LinkageError var12) {
         b(var12);
         return null;
      } catch (IllegalArgumentException var13) {
         ReportOnce.report("NoFallRules.withinReach native", var13);
         return null;
      }
   }

   public static int o(double var0, double var2, double var4, int var6, int var7, int var8, double var9, double[] var11) {
      if (var11 != null && var11.length >= 6 && a()) {
         try {
            int var12 = k(var0, var2, var4, var6, var7, var8, var9, var11);
            return (var12 & -4) == 0 && var12 >= 0 ? var12 : -1;
         } catch (LinkageError var13) {
            b(var13);
            return -1;
         } catch (IllegalArgumentException var14) {
            ReportOnce.report("NoFallRules.evaluateSupportGeometry native", var14);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int p(int var0, int var1, int var2, double var3, double var5, double var7) {
      if (a() && var1 >= 0 && var1 <= 4) {
         try {
            int var9 = l(var0, var1, var2, var3, var5, var7);
            return var9 >= 0 ? var9 : -1;
         } catch (LinkageError var10) {
            b(var10);
            return -1;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NoFallRules.evaluateTickFlags native", var11);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] q(int[] var0, int[] var1, int[] var2, double[] var3, double[] var4, double[] var5) {
      if (a() && c(var0, var1, var2, var3, var4, var5)) {
         try {
            int[] var6 = m(var0, var1, var2, var3, var4, var5);
            return var6 != null && var6.length == var0.length ? var6 : null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NoFallRules.evaluateTickBatch native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] r(double[] var0, int[] var1, double[] var2) {
      if (a() && d(var0, var1, var2)) {
         try {
            double[] var3 = n(var0, var1, var2);
            return var3 != null && var3.length == var2.length * 8 ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NoFallRules.evaluateSupportBatch native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean s(boolean var0, boolean var1, double var2) {
      return a(var0, var1, var2);
   }

   public static boolean t(boolean var0, double var1, double var3) {
      return b(var0, var1, var3);
   }

   public static boolean u(double var0, boolean var2) {
      return c(var0, var2);
   }

   public static boolean v(int var0) {
      return d(var0);
   }

   public static boolean w(boolean var0, boolean var1, boolean var2) {
      return e(var0, var1, var2);
   }

   public static boolean x(boolean var0, boolean var1) {
      return f(var0, var1);
   }

   public static int y(int var0, boolean var1) {
      return g(var0, var1);
   }

   public static boolean z(int var0, int var1, int var2, double[] var3) {
      return h(var0, var1, var2, var3);
   }

   public static boolean A(double var0, int var2) {
      return i(var0, var2);
   }

   public static boolean B(double var0, double var2, double var4, int var6, int var7, int var8, double var9) {
      return j(var0, var2, var4, var6, var7, var8, var9);
   }

   public static int C(double var0, double var2, double var4, int var6, int var7, int var8, double var9, double[] var11) {
      return k(var0, var2, var4, var6, var7, var8, var9, var11);
   }

   public static int D(int var0, int var1, int var2, double var3, double var5, double var7) {
      return l(var0, var1, var2, var3, var5, var7);
   }

   public static int[] E(int[] var0, int[] var1, int[] var2, double[] var3, double[] var4, double[] var5) {
      return m(var0, var1, var2, var3, var4, var5);
   }

   public static double[] F(double[] var0, int[] var1, double[] var2) {
      return n(var0, var1, var2);
   }

   public static native boolean a(boolean var0, boolean var1, double var2);

   public static native boolean b(boolean var0, double var1, double var3);

   public static native boolean c(double var0, boolean var2);

   public static native boolean d(int var0);

   public static native boolean e(boolean var0, boolean var1, boolean var2);

   public static native boolean f(boolean var0, boolean var1);

   public static native int g(int var0, boolean var1);

   public static native boolean h(int var0, int var1, int var2, double[] var3);

   public static native boolean i(double var0, int var2);

   public static native boolean j(double var0, double var2, double var4, int var6, int var7, int var8, double var9);

   public static native int k(double var0, double var2, double var4, int var6, int var7, int var8, double var9, double[] var11);

   public static native int l(int var0, int var1, int var2, double var3, double var5, double var7);

   public static native int[] m(int[] var0, int[] var1, int[] var2, double[] var3, double[] var4, double[] var5);

   public static native double[] n(double[] var0, int[] var1, double[] var2);

}
