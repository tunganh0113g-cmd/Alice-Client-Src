package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ua {
   public static final double a = 0.2;
   public static final double b = 0.35;
   public static final int c = 0;
   public static final int d = 1;
   public static final int e = 2;
   private static volatile boolean f;
private ua() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(LinkageError var0) {
      f = true;
      ReportOnce.report("NativeN12W2TargetHud.linkage", var0);
   }

   public static double c(long var0, long var2) {
      return var2 == 0L ? 0.0 : Math.min(0.1, (var0 - var2) / 1.0E9);
   }

   public static double d(double var0, double var2, boolean var4) {
      return var4 ? Math.min(1.0, var0 + var2 / 0.2) : Math.max(0.0, var0 - var2 / 0.2);
   }

   public static double[] e(double var0, double var2, double var4, double var6, double var8, double var10) {
      var0 += (var6 - var0) * (1.0 - Math.exp(-14.0 * var10));
      if (Math.abs(var6 - var0) < 0.01) {
         var0 = var6;
      }

      if (var6 >= var2) {
         var2 = var6;
         var4 = 0.0;
      } else if (var4 < 0.35) {
         var4 += var10;
      } else {
         var2 = Math.max(var6, var2 - Math.max(1.0, var8) * 0.8 * var10);
      }

      return new double[]{var0, var2, var4};
   }

   public static int f(double var0, double var2) {
      if (Math.abs(var0 - var2) < 1.0) {
         return 0;
      } else {
         return var0 > var2 ? 1 : 2;
      }
   }

   public static double g(double var0) {
      return 1.0 - Math.pow(1.0 - var0, 3.0);
   }

   public static int h(int var0, int var1) {
      return Math.max(0, Math.min(255, var1)) << 24 | var0 & 16777215;
   }

   public static float i(int var0, float var1) {
      return var0 > 0 ? Math.max(0.0F, var0 - var1) / 10.0F : 0.0F;
   }

   public static int j(float var0) {
      return (int)(255.0F * (1.0F - 0.55F * var0));
   }

   public static int k(int var0, int var1) {
      return var0 << 24 | 0xFF0000 | var1 << 8 | var1;
   }

   public static float l(float var0) {
      return 1.0F - 0.12F * var0;
   }

   public static int m(int var0, float var1) {
      return var0 * (40 + (int)(120.0F * var1)) / 255;
   }

   public static double[] n(int var0, float var1, int var2) {
      float var3 = i(var0, var1);
      int var4 = j(var3);
      return new double[]{var3, var4, k(var2, var4), l(var3), m(var2, var3)};
   }

   public static double[] o(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return e(var0, var2, var4, var6, var8, var10);
      }

      double[] var12 = new double[3];

      try {
         return a(var0, var2, var4, var6, var8, var10, var12) ? var12 : e(var0, var2, var4, var6, var8, var10);
      } catch (LinkageError var14) {
         b(var14);
         return e(var0, var2, var4, var6, var8, var10);
      } catch (IllegalArgumentException var15) {
         ReportOnce.report("NativeN12W2TargetHud.stepHealth", var15);
         return e(var0, var2, var4, var6, var8, var10);
      }
   }

   public static double p(double var0, double var2, boolean var4) {
      if (!a()) {
         return d(var0, var2, var4);
      }

      try {
         return b(var0, var2, var4);
      } catch (LinkageError var6) {
         b(var6);
         return d(var0, var2, var4);
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12W2TargetHud.stepVisibility", var7);
         return d(var0, var2, var4);
      }
   }

   public static double q(double var0) {
      return g(var0);
   }

   public static int r(double var0, double var2) {
      if (!a()) {
         return f(var0, var2);
      }

      try {
         return d(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return f(var0, var2);
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2TargetHud.duel", var6);
         return f(var0, var2);
      }
   }

   public static double s(long var0, long var2) {
      if (!a()) {
         return c(var0, var2);
      }

      try {
         return e(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return c(var0, var2);
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2TargetHud.frameDt", var6);
         return c(var0, var2);
      }
   }

   public static double[] t(int var0, float var1, int var2) {
      if (!a()) {
         return n(var0, var1, var2);
      }

      double[] var3 = new double[5];

      try {
         return f(var0, var1, var2, var3) ? var3 : n(var0, var1, var2);
      } catch (LinkageError var5) {
         b(var5);
         return n(var0, var1, var2);
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2TargetHud.hurtStyle", var6);
         return n(var0, var1, var2);
      }
   }

   public static int u(int var0, int var1) {
      if (!a()) {
         return h(var0, var1);
      }

      try {
         return g(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return h(var0, var1);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2TargetHud.withAlpha", var4);
         return h(var0, var1);
      }
   }

   public static boolean v(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12) {
      return a(var0, var2, var4, var6, var8, var10, var12);
   }

   public static double w(double var0, double var2, boolean var4) {
      return b(var0, var2, var4);
   }

   public static double x(double var0) {
      return c(var0);
   }

   public static int y(double var0, double var2) {
      return d(var0, var2);
   }

   public static double z(long var0, long var2) {
      return e(var0, var2);
   }

   public static boolean A(int var0, float var1, int var2, double[] var3) {
      return f(var0, var1, var2, var3);
   }

   public static int B(int var0, int var1) {
      return g(var0, var1);
   }

   private static native boolean a(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12);

   private static native double b(double var0, double var2, boolean var4);

   private static native double c(double var0);

   private static native int d(double var0, double var2);

   private static native double e(long var0, long var2);

   private static native boolean f(int var0, double var1, int var3, double[] var4);

   private static native int g(int var0, int var1);

}
