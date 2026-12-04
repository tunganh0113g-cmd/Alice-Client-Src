package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class dP {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 0;
   public static final int e = 1;
   public static final int f = 2;
   public static final int g = 3;
   public static final int h = 0;
   public static final int i = 1;
   public static final int j = 2;
   public static final int k = 3;
   public static final int l = 4;
   public static final int m = 5;
   public static final int n = 65536;
   private static final String o;
   private static final AtomicBoolean p = new AtomicBoolean(false);
private dP() {
   }

   public static boolean a() {
      return !p.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      if (p.compareAndSet(false, true)) {
         ReportOnce.report("NativeN12W2NukerShape." + var0, var1);
      }
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 <= 2;
   }

   public static boolean d(int var0) {
      return var0 >= 0 && var0 <= 3;
   }

   public static boolean e(int var0) {
      return var0 >= 0 && var0 <= 5;
   }

   public static boolean f(int var0, double var1, double[] var3) {
      if (var3 != null && var3.length >= 1 && c(var0) && a()) {
         try {
            return a(var0, var1, var3);
         } catch (UnsatisfiedLinkError var5) {
            b("effectiveRange", var5);
            return false;
         } catch (LinkageError | RuntimeException var6) {
            ReportOnce.report("NativeN12W2NukerShape.effectiveRange", var6);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean g(int var0, double var1, int var3, int var4, int var5, int var6, int var7, int var8, int[] var9) {
      if (var9 != null && var9.length >= 2 && c(var0) && a()) {
         try {
            return b(var0, var1, var3, var4, var5, var6, var7, var8, var9);
         } catch (UnsatisfiedLinkError var11) {
            b("sweep", var11);
            return false;
         } catch (LinkageError | RuntimeException var12) {
            ReportOnce.report("NativeN12W2NukerShape.sweep", var12);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean h(
      int var0, double var1, double var3, double var5, int var7, int var8, int var9, int var10, int var11, int var12, boolean var13, int[] var14
   ) {
      if (var14 != null && var14.length >= 6 && a()) {
         try {
            return c(var0, var1, var3, var5, var7, var8, var9, var10, var11, var12, var13 ? 1 : 0, var14);
         } catch (UnsatisfiedLinkError var16) {
            b("cubeFrame", var16);
            return false;
         } catch (LinkageError | RuntimeException var17) {
            ReportOnce.report("NativeN12W2NukerShape.cubeFrame", var17);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean i(double var0, double var2, double var4, double var6, boolean var8, int[] var9) {
      if (var9 != null && var9.length >= 6 && a()) {
         try {
            return d(var0, var2, var4, var6, var8 ? 1 : 0, var9);
         } catch (UnsatisfiedLinkError var11) {
            b("uniformFrame", var11);
            return false;
         } catch (LinkageError | RuntimeException var12) {
            ReportOnce.report("NativeN12W2NukerShape.uniformFrame", var12);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int[] j(int[] var0, int[] var1, int[] var2, int var3, double var4, double var6, double var8) {
      if (var0 != null && var1 != null && var2 != null) {
         int var10 = var0.length;
         if (var1.length != var10 || var2.length != var10 || var10 > 65536) {
            return null;
         }

         if (!d(var3)) {
            return null;
         }

         if (!a()) {
            return null;
         }

         try {
            int[] var11 = e(var0, var1, var2, var3, var4, var6, var8);
            if (var11 != null && var11.length == var10) {
               return var11;
            }

            ReportOnce.report("NativeN12W2NukerShape.sortIndices", new IllegalStateException("unexpected native sortIndices result length"));
            return null;
         } catch (UnsatisfiedLinkError var12) {
            b("sortIndices", var12);
            return null;
         } catch (LinkageError | RuntimeException var13) {
            ReportOnce.report("NativeN12W2NukerShape.sortIndices", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double k(int var0, int var1, int var2, double var3, double var5, double var7) {
      if (!a()) {
         return Double.NaN;
      }

      try {
         return f(var0, var1, var2, var3, var5, var7);
      } catch (UnsatisfiedLinkError var10) {
         b("distanceSq", var10);
         return Double.NaN;
      } catch (LinkageError | RuntimeException var11) {
         ReportOnce.report("NativeN12W2NukerShape.distanceSq", var11);
         return Double.NaN;
      }
   }

   public static int l(double var0, double var2) {
      if (!a()) {
         return -1;
      }

      try {
         return g(var0, var2);
      } catch (UnsatisfiedLinkError var5) {
         b("withinSphere", var5);
         return -1;
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12W2NukerShape.withinSphere", var6);
         return -1;
      }
   }

   public static int m(int var0, int var1, int var2, double var3) {
      if (!a()) {
         return -1;
      }

      try {
         return h(var0, var1, var2, var3);
      } catch (UnsatisfiedLinkError var6) {
         b(q[18], var6);
         return -1;
      } catch (LinkageError | RuntimeException var7) {
         ReportOnce.report("NativeN12W2NukerShape.withinChebyshev", var7);
         return -1;
      }
   }

   public static int n(int var0, double var1) {
      if (!a()) {
         return -1;
      }

      try {
         return i(var0, var1);
      } catch (UnsatisfiedLinkError var4) {
         b("notBelowFeet", var4);
         return -1;
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12W2NukerShape.notBelowFeet", var5);
         return -1;
      }
   }

   public static boolean o(int var0, double var1, double[] var3) {
      return a(var0, var1, var3);
   }

   public static boolean p(int var0, double var1, int var3, int var4, int var5, int var6, int var7, int var8, int[] var9) {
      return b(var0, var1, var3, var4, var5, var6, var7, var8, var9);
   }

   public static boolean q(
      int var0, double var1, double var3, double var5, int var7, int var8, int var9, int var10, int var11, int var12, int var13, int[] var14
   ) {
      return c(var0, var1, var3, var5, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public static boolean r(double var0, double var2, double var4, double var6, int var8, int[] var9) {
      return d(var0, var2, var4, var6, var8, var9);
   }

   public static int[] s(int[] var0, int[] var1, int[] var2, int var3, double var4, double var6, double var8) {
      return e(var0, var1, var2, var3, var4, var6, var8);
   }

   public static double t(int var0, int var1, int var2, double var3, double var5, double var7) {
      return f(var0, var1, var2, var3, var5, var7);
   }

   public static int u(double var0, double var2) {
      return g(var0, var2);
   }

   public static int v(int var0, int var1, int var2, double var3) {
      return h(var0, var1, var2, var3);
   }

   public static int w(int var0, double var1) {
      return i(var0, var1);
   }

   public static native boolean a(int var0, double var1, double[] var3);

   public static native boolean b(int var0, double var1, int var3, int var4, int var5, int var6, int var7, int var8, int[] var9);

   public static native boolean c(
      int var0, double var1, double var3, double var5, int var7, int var8, int var9, int var10, int var11, int var12, int var13, int[] var14
   );

   public static native boolean d(double var0, double var2, double var4, double var6, int var8, int[] var9);

   public static native int[] e(int[] var0, int[] var1, int[] var2, int var3, double var4, double var6, double var8);

   public static native double f(int var0, int var1, int var2, double var3, double var5, double var7);

   public static native int g(double var0, double var2);

   public static native int h(int var0, int var1, int var2, double var3);

   public static native int i(int var0, double var1);

   static {
      String[] var10000 = new String[1];
      _u("ֹҐ܀ړ߶܃ވҦӻӆүաղсۘЏќۡݙӢ߷ء", var10000, 0, 1, 345237134);
      _s = var10000;
      o = _s[0];
}

}
