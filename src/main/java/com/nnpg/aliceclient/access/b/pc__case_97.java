package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class pc {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean();
private pc() {
   }

   public static boolean a() {
      return dk.b() && !b.get();
   }

   private static void b(LinkageError var0) {
      b.set(true);
      ReportOnce.report("n12_night_rotation.native", var0);
   }

   public static float[] c(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float var13) {
      if (!a()) {
         return null;
      }

      try {
         float[] var14 = a(var0, var2, var4, var6, var8, var10, var12, var13);
         return var14 != null && var14.length == 2 ? var14 : null;
      } catch (LinkageError var15) {
         b(var15);
         return null;
      } catch (IllegalArgumentException var16) {
         ReportOnce.report("n12_night_rotation.native.rotationsWithRandom", var16);
         return null;
      }
   }

   public static Double d(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var2, var4, var6);
      } catch (LinkageError var9) {
         b(var9);
         return null;
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("n12_night_rotation.native.yRotToVecDouble", var10);
         return null;
      }
   }

   public static Double e(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var2, var4, var6, var8, var10);
      } catch (LinkageError var13) {
         b(var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("n12_night_rotation.native.xRotToVecDouble", var14);
         return null;
      }
   }

   public static float[] f(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         float[] var12 = e(var0, var2, var4, var6, var8, var10);
         return var12 != null && var12.length == 2 ? var12 : null;
      } catch (LinkageError var13) {
         b(var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("n12_night_rotation.native.exactRotations", var14);
         return null;
      }
   }

   public static Float g(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var2, var4, var6);
      } catch (LinkageError var9) {
         b(var9);
         return null;
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("n12_night_rotation.native.yRotToVecFloat", var10);
         return null;
      }
   }

   public static Float h(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         return h(var0, var2, var4, var6, var8, var10);
      } catch (LinkageError var13) {
         b(var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("n12_night_rotation.native.xRotToVecFloat", var14);
         return null;
      }
   }

   public static double[] i(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      if (!a()) {
         return null;
      }

      try {
         double[] var18 = k(var0, var2, var4, var6, var8, var10, var12, var14, var16);
         return var18 != null && var18.length == 3 ? var18 : null;
      } catch (LinkageError var19) {
         b(var19);
         return null;
      } catch (IllegalArgumentException var20) {
         ReportOnce.report("n12_night_rotation.native.closestPointToEye", var20);
         return null;
      }
   }

   public static double[] j(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      if (!a()) {
         return null;
      }

      try {
         double[] var18 = m(var0, var2, var4, var6, var8, var10, var12, var14, var16);
         return var18 != null && var18.length == 3 ? var18 : null;
      } catch (LinkageError var19) {
         b(var19);
         return null;
      } catch (IllegalArgumentException var20) {
         ReportOnce.report("n12_night_rotation.native.clampClosestPoint", var20);
         return null;
      }
   }

   public static double[] k(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         double[] var2 = o(var0, var1);
         return var2 != null && var2.length == 3 ? var2 : null;
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("n12_night_rotation.native.lookVectorFromYRotXRot", var4);
         return null;
      }
   }

   public static double[] l(float var0, float var1, float var2, float var3) {
      if (!a()) {
         return null;
      }

      try {
         double[] var4 = p(var0, var1, var2, var3);
         return var4 != null && var4.length == 3 ? var4 : null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("n12_night_rotation.native.lookVectorFromTrig", var6);
         return null;
      }
   }

   public static int[] m(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         int[] var6 = r(var0, var2, var4);
         return var6 != null && var6.length == 3 ? var6 : null;
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("n12_night_rotation.native.containing", var8);
         return null;
      }
   }

   public static native float[] a(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float var13);

   public static native void b(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float var13, float[] var14);

   public static native double c(double var0, double var2, double var4, double var6);

   public static native double d(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native float[] e(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native void f(double var0, double var2, double var4, double var6, double var8, double var10, float[] var12);

   public static native float g(double var0, double var2, double var4, double var6);

   public static native float h(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native double[] k(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16);

   public static native void l(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double[] var18
   );

   public static native double[] m(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16);

   public static native void n(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double[] var18
   );

   public static native double[] o(float var0, float var1);

   public static native double[] p(float var0, float var1, float var2, float var3);

   public static native void q(float var0, float var1, double[] var2);

   public static native int[] r(double var0, double var2, double var4);

   public static native void s(double var0, double var2, double var4, int[] var6);

   static {
      String[] var10000 = new String[1];
      _u("܃өؔою֧݃ز\u05eeրڪڰ܃ߧЀ۾ߖۂܢЁ҉҂ܒߞЫՎ", var10000, 0, 1, -1056344796);
      _s = var10000;
      a = _s[0];
}

}
