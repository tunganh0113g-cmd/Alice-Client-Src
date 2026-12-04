package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class oh {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean();
private oh() {
   }

   public static boolean a() {
      return dk.b() && !b.get();
   }

   private static void b(LinkageError var0) {
      b.set(true);
      ReportOnce.report("n12w2_phase.native", var0);
   }

   public static Double c(double var0, double var2) {
      if (!a()) {
         return null;
      }

      double[] var4 = new double[1];

      try {
         return !a(var0, var2, var4) ? null : var4[0];
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("n12w2_phase.native.simulatePearlYAtDist", var7);
         return null;
      }
   }

   public static Float d(double var0, double var2) {
      if (!a()) {
         return null;
      }

      float[] var4 = new float[1];

      try {
         return !c(var0, var2, var4) ? null : var4[0];
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("n12w2_phase.native.solvePitchFromDist", var7);
         return null;
      }
   }

   public static Float e(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      float[] var12 = new float[1];

      try {
         return !b(var0, var2, var4, var6, var8, var10, var12) ? null : var12[0];
      } catch (LinkageError var14) {
         b(var14);
         return null;
      } catch (IllegalArgumentException var15) {
         ReportOnce.report("n12w2_phase.native.solvePitch", var15);
         return null;
      }
   }

   public static Float f(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      float[] var8 = new float[1];

      try {
         return !d(var0, var2, var4, var6, var8) ? null : var8[0];
      } catch (LinkageError var10) {
         b(var10);
         return null;
      } catch (IllegalArgumentException var11) {
         ReportOnce.report("n12w2_phase.native.calcYaw", var11);
         return null;
      }
   }

   public static float[] g(double var0, double var2, double var4, double var6, double var8, double var10) {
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
         ReportOnce.report("n12w2_phase.native.calcAngles", var14);
         return null;
      }
   }

   public static boolean h(double var0, double var2, double var4, double var6, double var8, double var10, float[] var12) {
      if (a() && var12 != null && var12.length >= 2) {
         try {
            return f(var0, var2, var4, var6, var8, var10, var12);
         } catch (LinkageError var14) {
            b(var14);
            return false;
         } catch (IllegalArgumentException var15) {
            ReportOnce.report("n12w2_phase.native.calcAnglesInto", var15);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] i(double var0, double var2, double var4, float var6) {
      if (!a()) {
         return null;
      }

      try {
         double[] var7 = g(var0, var2, var4, var6);
         return var7 != null && var7.length == 3 ? var7 : null;
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("n12w2_phase.native.calculateKingMCStandingTarget", var9);
         return null;
      }
   }

   public static boolean j(double var0, double var2, double var4, float var6, double[] var7) {
      if (a() && var7 != null && var7.length >= 3) {
         try {
            return h(var0, var2, var4, var6, var7);
         } catch (LinkageError var9) {
            b(var9);
            return false;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("n12w2_phase.native.calculateKingMCStandingTargetInto", var10);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] k(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         double[] var6 = i(var0, var2, var4);
         return var6 != null && var6.length == 3 ? var6 : null;
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("n12w2_phase.native.calculateGrimSectorTarget", var8);
         return null;
      }
   }

   public static boolean l(double var0, double var2, double var4, double[] var6) {
      if (a() && var6 != null && var6.length >= 3) {
         try {
            return j(var0, var2, var4, var6);
         } catch (LinkageError var8) {
            b(var8);
            return false;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("n12w2_phase.native.calculateGrimSectorTargetInto", var9);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] m(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         double[] var6 = l(var0, var2, var4);
         return var6 != null && var6.length == 3 ? var6 : null;
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("n12w2_phase.native.calculateTargetPos", var8);
         return null;
      }
   }

   public static boolean n(double var0, double var2, double var4, double[] var6) {
      if (a() && var6 != null && var6.length >= 3) {
         try {
            return m(var0, var2, var4, var6);
         } catch (LinkageError var8) {
            b(var8);
            return false;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("n12w2_phase.native.calculateTargetPosInto", var9);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] o(double var0, double var2, double var4, float var6) {
      if (!a()) {
         return null;
      }

      try {
         double[] var7 = n(var0, var2, var4, var6);
         return var7 != null && var7.length == 3 ? var7 : null;
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("n12w2_phase.native.boundaryTarget", var9);
         return null;
      }
   }

   public static boolean p(double var0, double var2, double var4, float var6, double[] var7) {
      if (a() && var7 != null && var7.length >= 3) {
         try {
            return o(var0, var2, var4, var6, var7);
         } catch (LinkageError var9) {
            b(var9);
            return false;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("n12w2_phase.native.boundaryTargetInto", var10);
            return false;
         }
      } else {
         return false;
      }
   }

   public static native boolean a(double var0, double var2, double[] var4);

   public static native boolean b(double var0, double var2, double var4, double var6, double var8, double var10, float[] var12);

   public static native boolean c(double var0, double var2, float[] var4);

   public static native boolean d(double var0, double var2, double var4, double var6, float[] var8);

   public static native float[] e(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native boolean f(double var0, double var2, double var4, double var6, double var8, double var10, float[] var12);

   public static native double[] g(double var0, double var2, double var4, float var6);

   public static native boolean h(double var0, double var2, double var4, float var6, double[] var7);

   public static native double[] i(double var0, double var2, double var4);

   public static native boolean j(double var0, double var2, double var4, double[] var6);

   public static native double[] l(double var0, double var2, double var4);

   public static native boolean m(double var0, double var2, double var4, double[] var6);

   public static native double[] n(double var0, double var2, double var4, float var6);

   public static native boolean o(double var0, double var2, double var4, float var6, double[] var7);

   static {
      String[] var10000 = new String[1];
      _u("ֿۄ՛ִۣݦҤ՝ߊߗҕҷզ\u05fa٨ێѮ\u070eځ", var10000, 0, 1, 1184676384);
      _s = var10000;
      a = _s[0];
}

}
