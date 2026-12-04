package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ny {
   public static final int a = 4096;
   private static volatile boolean b;
private ny() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   public static boolean b(long[] var0) {
      return var0 != null && var0.length == 2;
   }

   public static boolean c(double[] var0) {
      return var0 != null && var0.length <= 12288 && var0.length % 3 == 0;
   }

   public static Boolean d(float var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (UnsatisfiedLinkError var2) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.sprintBonusReady native link", var2);
         return null;
      } catch (LinkageError | IllegalArgumentException var3) {
         ReportOnce.report("KnockbackDirectionLogic.sprintBonusReady native", var3);
         return null;
      }
   }

   public static Float e(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2, var4, var6);
      } catch (UnsatisfiedLinkError var9) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.yaw native link", var9);
         return null;
      } catch (LinkageError | IllegalArgumentException var10) {
         ReportOnce.report("KnockbackDirectionLogic.yaw native", var10);
         return null;
      }
   }

   public static Double f(double var0, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var2);
      } catch (UnsatisfiedLinkError var4) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.directedStrength native link", var4);
         return null;
      } catch (LinkageError | IllegalArgumentException var5) {
         ReportOnce.report("KnockbackDirectionLogic.directedStrength native", var5);
         return null;
      }
   }

   public static Float g(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var2, var4, var6, var8, var10, var12);
      } catch (UnsatisfiedLinkError var15) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.compensatedYaw native link", var15);
         return null;
      } catch (LinkageError | IllegalArgumentException var16) {
         ReportOnce.report("KnockbackDirectionLogic.compensatedYaw native", var16);
         return null;
      }
   }

   public static Float h(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1);
      } catch (UnsatisfiedLinkError var3) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.continuousYaw native link", var3);
         return null;
      } catch (LinkageError | IllegalArgumentException var4) {
         ReportOnce.report("KnockbackDirectionLogic.continuousYaw native", var4);
         return null;
      }
   }

   public static Float i(double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, float var15) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var2, var4, var6, var8, var10, var12, var14, var15);
      } catch (UnsatisfiedLinkError var17) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.directedContinuousYaw native link", var17);
         return null;
      } catch (LinkageError | IllegalArgumentException var18) {
         ReportOnce.report("KnockbackDirectionLogic.directedContinuousYaw native", var18);
         return null;
      }
   }

   public static Boolean j(boolean var0, boolean var1, boolean var2, int var3, int var4, int var5, double var6, boolean var8, boolean var9, float var10) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1, var2, var3, var4, var5, var6, var8, var9, var10);
      } catch (UnsatisfiedLinkError var12) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.boostAllowed native link", var12);
         return null;
      } catch (LinkageError | IllegalArgumentException var13) {
         ReportOnce.report("KnockbackDirectionLogic.boostAllowed native", var13);
         return null;
      }
   }

   public static int k(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, float var5) {
      if (!a()) {
         return -1;
      }

      try {
         int var6 = h(var0, var1, var2, var3, var4, var5);
         if (var6 >= 0 && var6 <= 2) {
            return var6;
         }

         ReportOnce.report("KnockbackDirectionLogic.sprintPlan native result", new IllegalStateException("invalid SprintPlan ordinal: " + var6));
         return -1;
      } catch (UnsatisfiedLinkError var7) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.sprintPlan native link", var7);
         return -1;
      } catch (LinkageError | IllegalArgumentException var8) {
         ReportOnce.report("KnockbackDirectionLogic.sprintPlan native", var8);
         return -1;
      }
   }

   public static Double l(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0, var2, var4);
      } catch (UnsatisfiedLinkError var7) {
         b = true;
         ReportOnce.report("KnockbackDirectionLogic.baseScore native link", var7);
         return null;
      } catch (LinkageError | IllegalArgumentException var8) {
         ReportOnce.report("KnockbackDirectionLogic.baseScore native", var8);
         return null;
      }
   }

   public static Boolean m(long[] var0, boolean var1, float var2) {
      if (a() && b(var0)) {
         try {
            return j(var0, var1, var2);
         } catch (UnsatisfiedLinkError var4) {
            b = true;
            ReportOnce.report("KnockbackDirectionLogic.AttackHold.holds native link", var4);
            return null;
         } catch (LinkageError | IllegalArgumentException var5) {
            ReportOnce.report("KnockbackDirectionLogic.AttackHold.holds native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] n(double[] var0) {
      if (a() && c(var0)) {
         try {
            double[] var1 = k(var0);
            if (var1 != null && var1.length == var0.length / 3) {
               return var1;
            }

            ReportOnce.report("KnockbackDirectionLogic.baseScoreBatch native result", new IllegalStateException("invalid native baseScoreBatch output"));
            return null;
         } catch (UnsatisfiedLinkError var2) {
            b = true;
            ReportOnce.report("KnockbackDirectionLogic.baseScoreBatch native link", var2);
            return null;
         } catch (LinkageError | IllegalArgumentException var3) {
            ReportOnce.report("KnockbackDirectionLogic.baseScoreBatch native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer o(double[] var0) {
      if (a() && c(var0)) {
         try {
            int var1 = l(var0);
            int var2 = var0.length / 3;
            if (var1 >= -1 && var1 < var2) {
               return var1;
            }

            ReportOnce.report("KnockbackDirectionLogic.bestBaseIndex native result", new IllegalStateException("invalid native bestBaseIndex: " + var1));
            return null;
         } catch (UnsatisfiedLinkError var3) {
            b = true;
            ReportOnce.report("KnockbackDirectionLogic.bestBaseIndex native link", var3);
            return null;
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("KnockbackDirectionLogic.bestBaseIndex native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean p(float var0) {
      return a(var0);
   }

   public static float q(double var0, double var2, double var4, double var6) {
      return b(var0, var2, var4, var6);
   }

   public static double r(double var0, int var2) {
      return c(var0, var2);
   }

   public static float s(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
      return d(var0, var2, var4, var6, var8, var10, var12);
   }

   public static float t(float var0, float var1) {
      return e(var0, var1);
   }

   public static float u(double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, float var15) {
      return f(var0, var2, var4, var6, var8, var10, var12, var14, var15);
   }

   public static boolean v(boolean var0, boolean var1, boolean var2, int var3, int var4, int var5, double var6, boolean var8, boolean var9, float var10) {
      return g(var0, var1, var2, var3, var4, var5, var6, var8, var9, var10);
   }

   public static int w(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, float var5) {
      return h(var0, var1, var2, var3, var4, var5);
   }

   public static double x(double var0, double var2, double var4) {
      return i(var0, var2, var4);
   }

   public static boolean y(long[] var0, boolean var1, float var2) {
      return j(var0, var1, var2);
   }

   public static double[] z(double[] var0) {
      return k(var0);
   }

   public static int A(double[] var0) {
      return l(var0);
   }

   public static native boolean a(float var0);

   public static native float b(double var0, double var2, double var4, double var6);

   public static native double c(double var0, int var2);

   public static native float d(double var0, double var2, double var4, double var6, double var8, double var10, double var12);

   public static native float e(float var0, float var1);

   public static native float f(double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, float var15);

   public static native boolean g(boolean var0, boolean var1, boolean var2, int var3, int var4, int var5, double var6, boolean var8, boolean var9, float var10);

   public static native int h(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, float var5);

   public static native double i(double var0, double var2, double var4);

   public static native boolean j(long[] var0, boolean var1, float var2);

   public static native double[] k(double[] var0);

   public static native int l(double[] var0);

}
