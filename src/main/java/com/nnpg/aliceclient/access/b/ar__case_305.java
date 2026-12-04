package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ar {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean();
private ar() {
   }

   public static boolean a() {
      return dk.b() && !b.get();
   }

   private static void b(LinkageError var0) {
      b.set(true);
      ReportOnce.report("n12w2_crystal_hvh_planner.native", var0);
   }

   public static Double c(float var0, float var1, float var2, double var3, boolean var5, boolean var6) {
      if (!a()) {
         return null;
      }

      double[] var7 = new double[1];

      try {
         return !a(var0, var1, var2, var3, var5, var6, var7) ? null : var7[0];
      } catch (UnsatisfiedLinkError var9) {
         b(var9);
         return null;
      } catch (LinkageError | RuntimeException var10) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.score", var10);
         return null;
      }
   }

   public static Boolean d(double var0, float var2, double var3, int var5, boolean var6, double var7, float var9, double var10, int var12) {
      if (!a()) {
         return null;
      }

      int[] var13 = new int[1];

      try {
         return !b(var0, var2, var3, var5, var6, var7, var9, var10, var12, var13) ? null : var13[0] != 0;
      } catch (UnsatisfiedLinkError var15) {
         b(var15);
         return null;
      } catch (LinkageError | RuntimeException var16) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.better", var16);
         return null;
      }
   }

   public static Boolean e(float var0, float var1, boolean var2, float var3, float var4, boolean var5) {
      if (!a()) {
         return null;
      }

      int[] var6 = new int[1];

      try {
         return !c(var0, var1, var2, var3, var4, var5, var6) ? null : var6[0] != 0;
      } catch (UnsatisfiedLinkError var8) {
         b(var8);
         return null;
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.selfAllowed", var9);
         return null;
      }
   }

   public static Boolean f(long var0, long var2, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      int[] var6 = new int[1];

      try {
         return !d(var0, var2, var4, var5, var6) ? null : var6[0] != 0;
      } catch (UnsatisfiedLinkError var8) {
         b(var8);
         return null;
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.inFlightBlocks", var9);
         return null;
      }
   }

   public static Boolean g(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (!a()) {
         return null;
      }

      int[] var6 = new int[1];

      try {
         return !e(var0, var1, var2, var3, var4, var5, var6) ? null : var6[0] != 0;
      } catch (UnsatisfiedLinkError var8) {
         b(var8);
         return null;
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.columnOverlapsCrystal", var9);
         return null;
      }
   }

   public static Integer h(int var0, boolean var1, boolean var2) {
      if (!a()) {
         return null;
      }

      int[] var3 = new int[1];

      try {
         return !f(var0, var1, var2, var3) ? null : var3[0];
      } catch (UnsatisfiedLinkError var5) {
         b(var5);
         return null;
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.arrivalTicks", var6);
         return null;
      }
   }

   public static Double i(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      if (!a()) {
         return null;
      }

      double[] var18 = new double[1];

      try {
         return !g(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18) ? null : var18[0];
      } catch (UnsatisfiedLinkError var20) {
         b(var20);
         return null;
      } catch (LinkageError | RuntimeException var21) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.squaredDistanceToBox", var21);
         return null;
      }
   }

   public static Float j(float var0) {
      if (!a()) {
         return null;
      }

      float[] var1 = new float[1];

      try {
         return !h(var0, var1) ? null : var1[0];
      } catch (UnsatisfiedLinkError var3) {
         b(var3);
         return null;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.wrapDegrees", var4);
         return null;
      }
   }

   public static Float k(double var0, double var2) {
      return null;
   }

   public static Float l(double var0, double var2, double var4) {
      return null;
   }

   public static Float m(float var0, float var1) {
      if (!a()) {
         return null;
      }

      float[] var2 = new float[1];

      try {
         return !k(var0, var1, var2) ? null : var2[0];
      } catch (UnsatisfiedLinkError var4) {
         b(var4);
         return null;
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.continuousYaw", var5);
         return null;
      }
   }

   public static Boolean n(float var0, float var1, boolean var2, float var3, float var4, float var5) {
      if (!a()) {
         return null;
      }

      int[] var6 = new int[1];

      try {
         return !l(var0, var1, var2, var3, var4, var5, var6) ? null : var6[0] != 0;
      } catch (UnsatisfiedLinkError var8) {
         b(var8);
         return null;
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("n12w2_crystal_hvh_planner.native.lookDiffers", var9);
         return null;
      }
   }

   public static native boolean a(float var0, float var1, float var2, double var3, boolean var5, boolean var6, double[] var7);

   public static native boolean b(double var0, float var2, double var3, int var5, boolean var6, double var7, float var9, double var10, int var12, int[] var13);

   public static native boolean c(float var0, float var1, boolean var2, float var3, float var4, boolean var5, int[] var6);

   public static native boolean d(long var0, long var2, boolean var4, boolean var5, int[] var6);

   public static native boolean e(int var0, int var1, int var2, int var3, int var4, int var5, int[] var6);

   public static native boolean f(int var0, boolean var1, boolean var2, int[] var3);

   public static native boolean g(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double[] var18
   );

   public static native boolean h(float var0, float[] var1);

   public static native boolean i(double var0, double var2, float[] var4);

   public static native boolean j(double var0, double var2, double var4, float[] var6);

   public static native boolean k(float var0, float var1, float[] var2);

   public static native boolean l(float var0, float var1, boolean var2, float var3, float var4, float var5, int[] var6);

   static {
      String[] var10000 = new String[1];
      _u("ї֮\u05cfݮحԪԤۙ\u061c҈ұҍـԕڼܡ֮ؖЗ֥ػޯٻ\u07b4Иפ\u05feښְߞԫ\u05cfܺ", var10000, 0, 1, 2144748978);
      _s = var10000;
      a = _s[0];
}

}
