package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ed {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final long f = Long.MIN_VALUE;
   private static volatile boolean g;
private ed() {
   }

   public static boolean a() {
      return !g && dk.b();
   }

   private static void b(LinkageError var0) {
      g = true;
      ReportOnce.report("NativeN12ZoomCurve.linkage", var0);
   }

   public static Double c(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("ZoomMath.scaling native", var6);
         return null;
      }
   }

   public static Double d(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("ZoomMath.easeInOutCubic native", var4);
         return null;
      }
   }

   public static Double e(double var0, double var2, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var2, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("ZoomMath.advance native", var8);
         return null;
      }
   }

   public static Double f(long var0, long var2) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("ZoomMath.frameSeconds native", var6);
         return null;
      }
   }

   public static Double g(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2, var4);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("ZoomMath.scrolled native", var8);
         return null;
      }
   }

   public static Double h(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("ZoomMath.sensitivityFor native", var6);
         return null;
      }
   }

   public static Float i(float var0, double var1) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("ZoomMath.fov native", var5);
         return null;
      }
   }

   public static Double j(int var0, double var1, double var3, double var5, boolean var7, boolean var8) {
      if (a() && var0 >= 0 && var0 <= 4) {
         try {
            return h(var0, var1, var3, var5, var7, var8);
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("ZoomMath.step native", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double k(double var0, double var2) {
      return a(var0, var2);
   }

   public static double l(double var0) {
      return b(var0);
   }

   public static double m(double var0, double var2, boolean var4, boolean var5) {
      return c(var0, var2, var4, var5);
   }

   public static double n(long var0, long var2) {
      return d(var0, var2);
   }

   public static double o(double var0, double var2, double var4) {
      return e(var0, var2, var4);
   }

   public static double p(double var0, double var2) {
      return f(var0, var2);
   }

   public static float q(float var0, double var1) {
      return g(var0, var1);
   }

   public static double r(int var0, double var1, double var3, double var5, boolean var7, boolean var8) {
      return h(var0, var1, var3, var5, var7, var8);
   }

   private static native double a(double var0, double var2);

   private static native double b(double var0);

   private static native double c(double var0, double var2, boolean var4, boolean var5);

   private static native double d(long var0, long var2);

   private static native double e(double var0, double var2, double var4);

   private static native double f(double var0, double var2);

   private static native float g(float var0, double var1);

   private static native double h(int var0, double var1, double var3, double var5, boolean var7, boolean var8);

}
