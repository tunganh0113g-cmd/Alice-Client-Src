package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class eM {
   public static final int a = 4096;
   private static volatile boolean b;
private eM() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   public static boolean b(double[] var0) {
      return var0 != null && var0.length <= 24576 && var0.length % 6 == 0;
   }

   public static boolean c(double[] var0) {
      return var0 != null && (var0.length == 0 || var0.length == 6);
   }

   public static Integer d(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2);
      } catch (LinkageError var5) {
         b = true;
         ReportOnce.report("NavPhysics.jumpLandTick native", var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NavPhysics.jumpLandTick native", var6);
         return null;
      }
   }

   public static Boolean e(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var2) {
         b = true;
         ReportOnce.report("NavPhysics.canJumpGap native", var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("NavPhysics.canJumpGap native", var3);
         return null;
      }
   }

   public static Boolean f(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1);
      } catch (LinkageError var3) {
         b = true;
         ReportOnce.report("NavPhysics.canJumpUp native", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NavPhysics.canJumpUp native", var4);
         return null;
      }
   }

   public static Double g(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0);
      } catch (LinkageError var3) {
         b = true;
         ReportOnce.report("NavPhysics.fallDamage native", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NavPhysics.fallDamage native", var4);
         return null;
      }
   }

   public static double[] h(double[] var0) {
      if (a() && b(var0)) {
         try {
            double[] var1 = e(var0);
            if (c(var1)) {
               return var1;
            }

            IllegalStateException var2 = new IllegalStateException("native topFace returned malformed result");
            b = true;
            ReportOnce.report("NavPhysics.topFace native", var2);
            return null;
         } catch (LinkageError var3) {
            b = true;
            ReportOnce.report("NavPhysics.topFace native", var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NavPhysics.topFace native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean i(double[] var0) {
      if (a() && b(var0)) {
         try {
            return f(var0);
         } catch (LinkageError var2) {
            b = true;
            ReportOnce.report("NavPhysics.wideFooting native", var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NavPhysics.wideFooting native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean j(double[] var0) {
      if (a() && b(var0)) {
         try {
            return g(var0);
         } catch (LinkageError var2) {
            b = true;
            ReportOnce.report("NavPhysics.wallTop native", var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NavPhysics.wallTop native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int k(double var0, double var2) {
      return a(var0, var2);
   }

   public static boolean l(int var0) {
      return b(var0);
   }

   public static boolean m(int var0, int var1) {
      return c(var0, var1);
   }

   public static double n(double var0) {
      return d(var0);
   }

   public static double[] o(double[] var0) {
      return e(var0);
   }

   public static boolean p(double[] var0) {
      return f(var0);
   }

   public static boolean q(double[] var0) {
      return g(var0);
   }

   public static native int a(double var0, double var2);

   public static native boolean b(int var0);

   public static native boolean c(int var0, int var1);

   public static native double d(double var0);

   public static native double[] e(double[] var0);

   public static native boolean f(double[] var0);

   public static native boolean g(double[] var0);

}
