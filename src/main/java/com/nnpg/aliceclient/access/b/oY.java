package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class oY {
   public static final int a = 20;
   public static final double b = 2.0;
   public static final double c = 1.0E-4;
   public static final int d = 0;
   public static final int e = 1;
   public static final int f = 2;
   public static final int g = 3;
   public static final int h = 0;
   public static final int i = 1;
   public static final int j = 2;
   public static final int k = 4096;
   private static volatile boolean l;
private oY() {
   }

   public static boolean a() {
      return !l && dk.b();
   }

   private static void b(LinkageError var0) {
      l = true;
      ReportOnce.report("NativeN12AutoEat.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 <= 3;
   }

   public static boolean d(int var0) {
      return var0 >= 0 && var0 <= 2;
   }

   public static boolean e(int var0, byte[] var1, int[] var2, float[] var3) {
      if (d(var0) && var1 != null && var2 != null && var3 != null) {
         int var4 = var1.length;
         if (var4 <= 4096 && var2.length == var4 && var3.length == var4) {
            for (byte var8 : var1) {
               if (var8 != 0 && var8 != 1) {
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

   public static Boolean f(double var0, double var2, boolean var4) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var4);
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("AutoEatRules.healthLow native", var7);
         return null;
      }
   }

   public static Boolean g(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("AutoEatRules.hungerLow native", var4);
         return null;
      }
   }

   public static Boolean h(int var0, boolean var1, boolean var2) {
      if (a() && c(var0)) {
         try {
            return c(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("AutoEatRules.thresholdsMet native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean i(int var0, boolean var1) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("AutoEatRules.hasRoom native", var4);
         return null;
      }
   }

   public static Double j(int var0, int var1, float var2) {
      if (a() && d(var0)) {
         try {
            return e(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("AutoEatRules.score native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean k(boolean var0, boolean var1) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("AutoEatRules.mainHandIdle native", var4);
         return null;
      }
   }

   public static Boolean l(boolean var0, double var1) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("AutoEatRules.standingStill native", var5);
         return null;
      }
   }

   public static Boolean m(int var0, double var1, double var3, boolean var5, int var6, int var7, boolean var8) {
      if (a() && c(var0)) {
         try {
            return h(var0, var1, var3, var5, var6, var7, var8);
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("AutoEatRules.shouldEat native", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer n(int var0, byte[] var1, int[] var2, float[] var3) {
      if (a() && e(var0, var1, var2, var3)) {
         try {
            int var4 = i(var0, var1, var2, var3);
            if (var4 >= -1 && var4 < var1.length) {
               return var4;
            }

            ReportOnce.report("AutoEatRules.bestFoodIndex native result", new IllegalStateException("unexpected native index: " + var4));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("AutoEatRules.bestFoodIndex native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean o(double var0, double var2, boolean var4) {
      return a(var0, var2, var4);
   }

   public static boolean p(int var0, int var1) {
      return b(var0, var1);
   }

   public static boolean q(int var0, boolean var1, boolean var2) {
      return c(var0, var1, var2);
   }

   public static boolean r(int var0, boolean var1) {
      return d(var0, var1);
   }

   public static double s(int var0, int var1, float var2) {
      return e(var0, var1, var2);
   }

   public static boolean t(boolean var0, boolean var1) {
      return f(var0, var1);
   }

   public static boolean u(boolean var0, double var1) {
      return g(var0, var1);
   }

   public static boolean v(int var0, double var1, double var3, boolean var5, int var6, int var7, boolean var8) {
      return h(var0, var1, var3, var5, var6, var7, var8);
   }

   public static int w(int var0, byte[] var1, int[] var2, float[] var3) {
      return i(var0, var1, var2, var3);
   }

   public static native boolean a(double var0, double var2, boolean var4);

   public static native boolean b(int var0, int var1);

   public static native boolean c(int var0, boolean var1, boolean var2);

   public static native boolean d(int var0, boolean var1);

   public static native double e(int var0, int var1, float var2);

   public static native boolean f(boolean var0, boolean var1);

   public static native boolean g(boolean var0, double var1);

   public static native boolean h(int var0, double var1, double var3, boolean var5, int var6, int var7, boolean var8);

   public static native int i(int var0, byte[] var1, int[] var2, float[] var3);

}
