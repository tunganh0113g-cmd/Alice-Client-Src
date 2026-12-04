package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ow {
   public static final int a = 65536;
   public static final double b = 0.05;
   public static final double c = 0.2;
   private static volatile boolean d;
private ow() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12W2DynamicIsland.linkage", var0);
   }

   public static double[] c(double var0, double var2, double var4, double var6, double var8, boolean var10) {
      if (!a()) {
         return null;
      }

      try {
         double[] var11 = a(var0, var2, var4, var6, var8, var10);
         if (var11 != null && var11.length == 2) {
            return var11;
         }

         ReportOnce.report("DynamicIsland.stepSpring native result", new IllegalStateException("unexpected stepSpringNative length: " + (var11 == null ? -1 : var11.length)));
         return null;
      } catch (LinkageError var12) {
         b(var12);
         return null;
      } catch (IllegalArgumentException var13) {
         ReportOnce.report("DynamicIsland.stepSpring native", var13);
         return null;
      }
   }

   public static double[] d(double[] var0, double[] var1, double[] var2, double var3, double var5, boolean var7) {
      if (a() && var0 != null && var1 != null && var2 != null) {
         int var8 = var0.length;
         if (var8 <= 65536 && var1.length == var8 && var2.length == var8) {
            try {
               double[] var9 = b(var0, var1, var2, var3, var5, var7);
               if (var9 != null && var9.length == var8 * 2) {
                  return var9;
               }

               ReportOnce.report("DynamicIsland.stepSpringBatch native result", new IllegalStateException("unexpected stepSpringBatchNative length: " + (var9 == null ? -1 : var9.length)));
               return null;
            } catch (LinkageError var10) {
               b(var10);
               return null;
            } catch (IllegalArgumentException var11) {
               ReportOnce.report("DynamicIsland.stepSpringBatch native", var11);
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] e(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14, double var15, double var17, boolean var19
   ) {
      if (!a()) {
         return null;
      }

      try {
         double[] var20 = c(var0, var2, var4, var6, var8, var10, var12, var14, var15, var17, var19);
         if (var20 != null && var20.length == 7) {
            return var20;
         }

         ReportOnce.report("DynamicIsland.stepIslandAnimation native result", new IllegalStateException("unexpected stepIslandAnimationNative length: " + (var20 == null ? -1 : var20.length)));
         return null;
      } catch (LinkageError var21) {
         b(var21);
         return null;
      } catch (IllegalArgumentException var22) {
         ReportOnce.report("DynamicIsland.stepIslandAnimation native", var22);
         return null;
      }
   }

   public static double[] f(int var0, int var1, int var2, int var3, int var4, double var5, double var7) {
      if (!a()) {
         return null;
      }

      try {
         double[] var9 = d(var0, var1, var2, var3, var4, var5, var7);
         if (var9 != null && var9.length == 2) {
            return var9;
         }

         ReportOnce.report("DynamicIsland.stepBossAvoidance native result", new IllegalStateException("unexpected stepBossAvoidanceNative length: " + (var9 == null ? -1 : var9.length)));
         return null;
      } catch (LinkageError var10) {
         b(var10);
         return null;
      } catch (IllegalArgumentException var11) {
         ReportOnce.report("DynamicIsland.stepBossAvoidance native", var11);
         return null;
      }
   }

   public static Integer g(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("DynamicIsland.armorLevel native", var6);
         return null;
      }
   }

   public static Double h(int var0, int var1, boolean var2, boolean var3) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("DynamicIsland.durability native", var6);
         return null;
      }
   }

   public static Double i(double[] var0) {
      if (a() && var0 != null && var0.length <= 65536) {
         try {
            return g(var0);
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("DynamicIsland.averageArmor native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] j(int[] var0, int[] var1, boolean[] var2, boolean[] var3, double var4) {
      if (a() && var0 != null && var1 != null && var2 != null && var3 != null) {
         int var6 = var0.length;
         if (var6 <= 65536 && var1.length == var6 && var2.length == var6 && var3.length == var6) {
            try {
               double[] var7 = h(var0, var1, var2, var3, var4);
               if (var7 != null && var7.length == var6 * 2 + 1) {
                  return var7;
               }

               ReportOnce.report("DynamicIsland.evaluateArmor native result", new IllegalStateException("unexpected evaluateArmorNative length: " + (var7 == null ? -1 : var7.length)));
               return null;
            } catch (LinkageError var8) {
               b(var8);
               return null;
            } catch (IllegalArgumentException var9) {
               ReportOnce.report("DynamicIsland.evaluateArmor native", var9);
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer k(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("DynamicIsland.targetSkinColor native", var4);
         return null;
      }
   }

   public static Integer l(int var0, long var1, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return j(var0, var1, var3);
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("DynamicIsland.contentAlpha native", var7);
         return null;
      }
   }

   public static Double m(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return k(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("DynamicIsland.pearlProgress native", var4);
         return null;
      }
   }

   public static double[] n(double var0, double var2, double var4, double var6, double var8, boolean var10) {
      return a(var0, var2, var4, var6, var8, var10);
   }

   public static double[] o(double[] var0, double[] var1, double[] var2, double var3, double var5, boolean var7) {
      return b(var0, var1, var2, var3, var5, var7);
   }

   public static double[] p(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14, double var15, double var17, boolean var19
   ) {
      return c(var0, var2, var4, var6, var8, var10, var12, var14, var15, var17, var19);
   }

   public static double[] q(int var0, int var1, int var2, int var3, int var4, double var5, double var7) {
      return d(var0, var1, var2, var3, var4, var5, var7);
   }

   public static int r(double var0, double var2) {
      return e(var0, var2);
   }

   public static double s(int var0, int var1, boolean var2, boolean var3) {
      return f(var0, var1, var2, var3);
   }

   public static double t(double[] var0) {
      return g(var0);
   }

   public static double[] u(int[] var0, int[] var1, boolean[] var2, boolean[] var3, double var4) {
      return h(var0, var1, var2, var3, var4);
   }

   public static int v(int var0, int var1) {
      return i(var0, var1);
   }

   public static int w(int var0, long var1, double var3) {
      return j(var0, var1, var3);
   }

   public static double x(int var0, int var1) {
      return k(var0, var1);
   }

   public static native double[] a(double var0, double var2, double var4, double var6, double var8, boolean var10);

   public static native double[] b(double[] var0, double[] var1, double[] var2, double var3, double var5, boolean var7);

   public static native double[] c(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14, double var15, double var17, boolean var19
   );

   public static native double[] d(int var0, int var1, int var2, int var3, int var4, double var5, double var7);

   public static native int e(double var0, double var2);

   public static native double f(int var0, int var1, boolean var2, boolean var3);

   public static native double g(double[] var0);

   public static native double[] h(int[] var0, int[] var1, boolean[] var2, boolean[] var3, double var4);

   public static native int i(int var0, int var1);

   public static native int j(int var0, long var1, double var3);

   public static native double k(int var0, int var1);

}
