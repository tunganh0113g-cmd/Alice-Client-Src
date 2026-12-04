package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class bB {
   public static final int a = 40;
   public static final int b = 20;
   public static final int c = 10;
   public static final int d = 20;
   public static final int e = 0;
   public static final int f = 1;
   public static final int g = 2;
   private static volatile boolean h;
private bB() {
   }

   public static boolean a() {
      return !h && dk.b();
   }

   private static void b(LinkageError var0) {
      h = true;
      ReportOnce.report("NativeN12W2BuildSurvival.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 <= 2;
   }

   public static boolean d(boolean[] var0) {
      return var0 != null && var0.length == 9;
   }

   public static Integer e(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("NativeN12W2BuildSurvival.calculateTimeoutTicks native", var3);
         return null;
      }
   }

   public static Integer f(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         int var6 = b(var0, var1, var2, var3, var4, var5);
         return c(var6) ? var6 : 2;
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NativeN12W2BuildSurvival.pollLifecycle native", var8);
         return null;
      }
   }

   public static Integer g(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         int var2 = c(var0, var1);
         return var2 >= 0 && var2 < 9 ? var2 : null;
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2BuildSurvival.findFoodHotbarDestination native", var4);
         return null;
      }
   }

   public static Integer h(boolean[] var0, int var1) {
      if (a() && d(var0)) {
         try {
            int var2 = d(var0, var1);
            return var2 >= 0 && var2 < 9 ? var2 : null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12W2BuildSurvival.findFoodHotbarDestinationArray native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean i(boolean var0, float var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2BuildSurvival.lowHealthMeal native", var6);
         return null;
      }
   }

   public static Boolean j(int var0, int var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2BuildSurvival.wantsMealThreshold native", var5);
         return null;
      }
   }

   public static Boolean k(int var0, int var1, boolean var2, float var3, int var4) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1, var2, var3, var4);
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12W2BuildSurvival.decideMealThreshold native", var7);
         return null;
      }
   }

   public static int l(int var0) {
      return a(var0);
   }

   public static int m(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return b(var0, var1, var2, var3, var4, var5);
   }

   public static int n(int var0, int var1) {
      return c(var0, var1);
   }

   public static int o(boolean[] var0, int var1) {
      return d(var0, var1);
   }

   public static boolean p(boolean var0, float var1, int var2, int var3) {
      return e(var0, var1, var2, var3);
   }

   public static boolean q(int var0, int var1, boolean var2) {
      return f(var0, var1, var2);
   }

   public static boolean r(int var0, int var1, boolean var2, float var3, int var4) {
      return g(var0, var1, var2, var3, var4);
   }

   public static native int a(int var0);

   public static native int b(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5);

   public static native int c(int var0, int var1);

   public static native int d(boolean[] var0, int var1);

   public static native boolean e(boolean var0, float var1, int var2, int var3);

   public static native boolean f(int var0, int var1, boolean var2);

   public static native boolean g(int var0, int var1, boolean var2, float var3, int var4);

}
