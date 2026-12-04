package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class iO {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean();
private iO() {
   }

   public static boolean a() {
      return dk.b() && !b.get();
   }

   private static void b(LinkageError var0) {
      b.set(true);
      ReportOnce.report("n12_freecam.native", var0);
   }

   public static double[] c(double var0, int var2, boolean var3, double var4) {
      if (!a()) {
         return null;
      }

      try {
         double[] var6 = a(var0, var2, var3, var4);
         return var6 != null && var6.length == 3 ? var6 : null;
      } catch (LinkageError var7) {
         b(var7);
         return null;
      }
   }

   public static double[] d(double var0, double var2, int var4, boolean var5, double var6) {
      if (!a()) {
         return null;
      }

      try {
         double[] var8 = b(var0, var2, var4, var5, var6);
         return var8 != null && var8.length == 3 ? var8 : null;
      } catch (LinkageError var9) {
         b(var9);
         return null;
      }
   }

   public static boolean e(double var0, int var2, boolean var3, double var4, double[] var6) {
      if (a() && var6 != null && var6.length >= 3) {
         try {
            c(var0, var2, var3, var4, var6);
            return true;
         } catch (LinkageError var8) {
            b(var8);
            return false;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("n12_freecam.native.motionInto", var9);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] f(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         double[] var4 = d(var0, var2);
         return var4 != null && var4.length == 3 ? var4 : null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      }
   }

   public static double[] g(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      try {
         double[] var8 = e(var0, var2, var4, var6);
         return var8 != null && var8.length == 3 ? var8 : null;
      } catch (LinkageError var9) {
         b(var9);
         return null;
      }
   }

   public static boolean h(double var0, double var2, double[] var4) {
      if (a() && var4 != null && var4.length >= 3) {
         try {
            f(var0, var2, var4);
            return true;
         } catch (LinkageError var6) {
            b(var6);
            return false;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("n12_freecam.native.directionInto", var7);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double i(double var0, double var2, double var4) {
      if (!a()) {
         return var2 + var0 * (var4 - var2);
      }

      try {
         return g(var0, var2, var4);
      } catch (LinkageError var7) {
         b(var7);
         return var2 + var0 * (var4 - var2);
      }
   }

   public static float j(float var0, double var1) {
      if (!a()) {
         return var0 + (float)var1 * 0.15F;
      }

      try {
         return h(var0, var1);
      } catch (LinkageError var4) {
         b(var4);
         return var0 + (float)var1 * 0.15F;
      }
   }

   public static float k(float var0, double var1) {
      if (!a()) {
         return Math.max(-90.0F, Math.min(90.0F, var0 + (float)var1 * 0.15F));
      }

      try {
         return i(var0, var1);
      } catch (LinkageError var4) {
         b(var4);
         return Math.max(-90.0F, Math.min(90.0F, var0 + (float)var1 * 0.15F));
      }
   }

   public static float l(float var0) {
      if (!a()) {
         return Math.max(-90.0F, Math.min(90.0F, var0));
      }

      try {
         return j(var0);
      } catch (LinkageError var2) {
         b(var2);
         return Math.max(-90.0F, Math.min(90.0F, var0));
      }
   }

   public static double m(double var0, double var2, double var4) {
      if (!a()) {
         double var6 = var0 + var4 * 0.25 * (var2 * var0);
         return !Double.isFinite(var6) ? var0 : Math.max(0.1, var6);
      }

      try {
         return k(var0, var2, var4);
      } catch (LinkageError var9) {
         b(var9);
         double var7 = var0 + var4 * 0.25 * (var2 * var0);
         return !Double.isFinite(var7) ? var0 : Math.max(0.1, var7);
      }
   }

   public static boolean n(double var0, boolean var2) {
      if (a()) {
         try {
            return l(var0, var2);
         } catch (LinkageError var4) {
            b(var4);
            return var0 > 0.0 && !var2;
         }
      } else {
         return var0 > 0.0 && !var2;
      }
   }

   public static boolean o(float var0, float var1) {
      if (!a()) {
         return var0 - var1 > 0.0F;
      }

      try {
         return m(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return var0 - var1 > 0.0F;
      }
   }

   public static boolean p(boolean var0, long var1, long var3) {
      if (a()) {
         try {
            return n(var0, var1, var3);
         } catch (LinkageError var6) {
            b(var6);
            return !var0 || var3 - var1 <= 500L;
         }
      } else {
         return !var0 || var3 - var1 <= 500L;
      }
   }

   public static float q(float var0, float var1, float var2) {
      if (!a()) {
         if (!(var2 > 0.0F)) {
            return var0;
         }

         float var3 = (var1 - var0) % 360.0F;
         if (var3 >= 180.0F) {
            var3 -= 360.0F;
         }

         if (var3 < -180.0F) {
            var3 += 360.0F;
         }

         return var0 + Math.max(-var2, Math.min(var2, var3));
      } else {
         try {
            return o(var0, var1, var2);
         } catch (LinkageError var5) {
            b(var5);
            if (!(var2 > 0.0F)) {
               return var0;
            }

            float var4 = (var1 - var0) % 360.0F;
            if (var4 >= 180.0F) {
               var4 -= 360.0F;
            }

            if (var4 < -180.0F) {
               var4 += 360.0F;
            }

            return var0 + Math.max(-var2, Math.min(var2, var4));
         }
      }
   }

   public static float r(float var0, float var1, float var2) {
      if (!a()) {
         if (!(var2 > 0.0F)) {
            return var0;
         }

         float var3 = var1 - var0;
         return Math.max(-90.0F, Math.min(90.0F, var0 + Math.max(-var2, Math.min(var2, var3))));
      } else {
         try {
            return p(var0, var1, var2);
         } catch (LinkageError var5) {
            b(var5);
            if (!(var2 > 0.0F)) {
               return var0;
            }

            float var4 = var1 - var0;
            return Math.max(-90.0F, Math.min(90.0F, var0 + Math.max(-var2, Math.min(var2, var4))));
         }
      }
   }

   public static float s(float var0) {
      if (!a()) {
         float var1 = var0 % 360.0F;
         if (var1 >= 180.0F) {
            var1 -= 360.0F;
         }

         if (var1 < -180.0F) {
            var1 += 360.0F;
         }

         return var1;
      } else {
         try {
            return q(var0);
         } catch (LinkageError var3) {
            b(var3);
            float var2 = var0 % 360.0F;
            if (var2 >= 180.0F) {
               var2 -= 360.0F;
            }

            if (var2 < -180.0F) {
               var2 += 360.0F;
            }

            return var2;
         }
      }
   }

   public static double t(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return Math.atan2(var6 - var2, var4 - var0) / (Math.PI * 2);
      }

      try {
         return r(var0, var2, var4, var6);
      } catch (LinkageError var9) {
         b(var9);
         return Math.atan2(var6 - var2, var4 - var0) / (Math.PI * 2);
      }
   }

   public static native double[] a(double var0, int var2, boolean var3, double var4);

   public static native double[] b(double var0, double var2, int var4, boolean var5, double var6);

   public static native void c(double var0, int var2, boolean var3, double var4, double[] var6);

   public static native double[] d(double var0, double var2);

   public static native double[] e(double var0, double var2, double var4, double var6);

   public static native void f(double var0, double var2, double[] var4);

   public static native double g(double var0, double var2, double var4);

   public static native float h(float var0, double var1);

   public static native float i(float var0, double var1);

   public static native float j(float var0);

   public static native double k(double var0, double var2, double var4);

   public static native boolean l(double var0, boolean var2);

   public static native boolean m(float var0, float var1);

   public static native boolean n(boolean var0, long var1, long var3);

   public static native float o(float var0, float var1, float var2);

   public static native float p(float var0, float var1, float var2);

   public static native float q(float var0);

   public static native double r(double var0, double var2, double var4, double var6);

   static {
      String[] var10000 = new String[1];
      _u("״Ҁӵݲڙډ߁פЪӒ٤ۗцИШؘܟоԏ", var10000, 0, 1, -1152517885);
      _s = var10000;
      a = _s[0];
}

}
