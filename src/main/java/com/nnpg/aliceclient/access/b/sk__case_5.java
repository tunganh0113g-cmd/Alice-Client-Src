package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class sk {
   public static final int a = 2;
   public static final int b = 3;
   public static final int c = 6;
   public static final int d = 4096;
   public static final int[][] e = new int[][]{{0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {0, 0, 1}, {-1, 0, 0}, {1, 0, 0}};
   private static volatile boolean f;
private sk() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(LinkageError var0) {
      f = true;
      ReportOnce.report("NativeN12AutoTrap.linkage", var0);
   }

   public static boolean c(int var0, int var1, int var2) {
      return var0 >= -1 && var0 <= 1 && var1 >= -1 && var1 <= 1 && var2 >= -1 && var2 <= 1 ? Math.abs(var0) + Math.abs(var1) + Math.abs(var2) == 1 : false;
   }

   public static boolean d(byte[] var0) {
      if (var0 != null && var0.length == 6) {
         for (byte var4 : var0) {
            if (var4 != 0 && var4 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean e(byte[] var0, byte[] var1, float[] var2, double[] var3, float[] var4, float[] var5, double[] var6) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null) {
         int var7 = var0.length;
         if (var7 <= 4096
            && var1.length == var7
            && var2.length == var7
            && var3.length == var7
            && var4.length == var7
            && var5.length == var7
            && var6.length == var7) {
            for (int var8 = 0; var8 < var7; var8++) {
               byte var9 = var0[var8];
               byte var10 = var1[var8];
               if (var9 != 0 && var9 != 1 || var10 != 0 && var10 != 1) {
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

   public static Boolean f(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (RuntimeException var4) {
         ReportOnce.report("AutoTrapRules.due native", var4);
         return null;
      }
   }

   public static Integer g(int var0) {
      if (!a()) {
         return null;
      }

      try {
         int var1 = b(var0);
         if (var1 >= 2) {
            return var1;
         }

         ReportOnce.report("AutoTrapRules.confirmTicks native result", new IllegalStateException("unexpected confirmTicks: " + var1));
         return null;
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (RuntimeException var3) {
         ReportOnce.report("AutoTrapRules.confirmTicks native", var3);
         return null;
      }
   }

   public static Float h(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (RuntimeException var4) {
         ReportOnce.report("AutoTrapRules.continuousYaw native", var4);
         return null;
      }
   }

   public static Boolean i(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var1, var2, var3, var4, var5, var6);
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (RuntimeException var9) {
         ReportOnce.report("AutoTrapRules.canTurnYaw native", var9);
         return null;
      }
   }

   public static Double j(int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      if (a() && c(var0, var1, var2)) {
         try {
            return e(var0, var1, var2, var3, var5, var7, var9, var11, var13);
         } catch (LinkageError var16) {
            b(var16);
            return null;
         } catch (RuntimeException var17) {
            ReportOnce.report("AutoTrapRules.facing native", var17);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double k(float var0, float var1, float var2, float var3) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (RuntimeException var6) {
         ReportOnce.report("AutoTrapRules.angleSq native", var6);
         return null;
      }
   }

   public static Boolean l(boolean var0, boolean var1, float var2, double var3, double var5) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1, var2, var3, var5);
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (RuntimeException var9) {
         ReportOnce.report("AutoTrapRules.targetHealthy native", var9);
         return null;
      }
   }

   public static Integer m(byte[] var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      if (a() && d(var0)) {
         try {
            int var13 = h(var0, var1, var3, var5, var7, var9, var11);
            if (var13 >= -1 && var13 < 6) {
               return var13;
            }

            ReportOnce.report("AutoTrapRules.pickBestFaceIndex native result", new IllegalStateException("unexpected face index: " + var13));
            return null;
         } catch (LinkageError var14) {
            b(var14);
            return null;
         } catch (RuntimeException var15) {
            ReportOnce.report("AutoTrapRules.pickBestFaceIndex native", var15);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] n(
      byte[] var0, byte[] var1, float[] var2, double[] var3, double var4, float var6, float var7, float[] var8, float[] var9, double[] var10
   ) {
      if (a() && e(var0, var1, var2, var3, var8, var9, var10)) {
         try {
            byte[] var11 = i(var0, var1, var2, var3, var4, var6, var7, var8, var9, var10);
            if (var11 != null && var11.length == var0.length) {
               return var11;
            }

            ReportOnce.report("AutoTrapRules.evaluateTargetsBatch native result", new IllegalStateException("unexpected batch mask result"));
            return null;
         } catch (LinkageError var12) {
            b(var12);
            return null;
         } catch (RuntimeException var13) {
            ReportOnce.report("AutoTrapRules.evaluateTargetsBatch native", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean o(int var0, int var1) {
      return a(var0, var1);
   }

   public static int p(int var0) {
      return b(var0);
   }

   public static float q(float var0, float var1) {
      return c(var0, var1);
   }

   public static boolean r(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return d(var0, var1, var2, var3, var4, var5, var6);
   }

   public static double s(int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      return e(var0, var1, var2, var3, var5, var7, var9, var11, var13);
   }

   public static double t(float var0, float var1, float var2, float var3) {
      return f(var0, var1, var2, var3);
   }

   public static boolean u(boolean var0, boolean var1, float var2, double var3, double var5) {
      return g(var0, var1, var2, var3, var5);
   }

   public static int v(byte[] var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      return h(var0, var1, var3, var5, var7, var9, var11);
   }

   public static byte[] w(
      byte[] var0, byte[] var1, float[] var2, double[] var3, double var4, float var6, float var7, float[] var8, float[] var9, double[] var10
   ) {
      return i(var0, var1, var2, var3, var4, var6, var7, var8, var9, var10);
   }

   public static native boolean a(int var0, int var1);

   public static native int b(int var0);

   public static native float c(float var0, float var1);

   public static native boolean d(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6);

   public static native double e(int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13);

   public static native double f(float var0, float var1, float var2, float var3);

   public static native boolean g(boolean var0, boolean var1, float var2, double var3, double var5);

   public static native int h(byte[] var0, double var1, double var3, double var5, double var7, double var9, double var11);

   public static native byte[] i(
      byte[] var0, byte[] var1, float[] var2, double[] var3, double var4, float var6, float var7, float[] var8, float[] var9, double[] var10
   );

}
