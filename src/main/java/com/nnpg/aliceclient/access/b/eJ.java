package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class eJ {
   private static final String a;
   private static volatile boolean b;
private eJ() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12FreeLookStep.linkage", var0);
   }

   public static float c(double var0) {
      if (!a()) {
         return Float.NaN;
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         b(var3);
         return Float.NaN;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("FreeLookMath.arrowTurn native", var4);
         return Float.NaN;
      }
   }

   public static float d(float var0, boolean var1, boolean var2) {
      if (!a()) {
         return Float.NaN;
      }

      try {
         return b(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return Float.NaN;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("FreeLookMath.signedTurn native", var5);
         return Float.NaN;
      }
   }

   public static float e(double var0, double var2) {
      if (!a()) {
         return Float.NaN;
      }

      try {
         return c(var0, var2);
      } catch (LinkageError var5) {
         b(var5);
         return Float.NaN;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("FreeLookMath.mouseStep native", var6);
         return Float.NaN;
      }
   }

   public static float f(float var0, float var1) {
      if (!a()) {
         return Float.NaN;
      }

      try {
         return d(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return Float.NaN;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("FreeLookMath.add native", var4);
         return Float.NaN;
      }
   }

   public static float g(float var0) {
      if (a() && !Float.isNaN(var0)) {
         try {
            return e(var0);
         } catch (LinkageError var2) {
            b(var2);
            return Float.NaN;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("FreeLookMath.clampPitch native", var3);
            return Float.NaN;
         }
      } else {
         return Float.NaN;
      }
   }

   public static float h(double var0) {
      return a(var0);
   }

   public static float i(float var0, boolean var1, boolean var2) {
      return b(var0, var1, var2);
   }

   public static float j(double var0, double var2) {
      return c(var0, var2);
   }

   public static float k(float var0, float var1) {
      return d(var0, var1);
   }

   public static float l(float var0) {
      return e(var0);
   }

   private static native float a(double var0);

   private static native float b(float var0, boolean var1, boolean var2);

   private static native float c(double var0, double var2);

   private static native float d(float var0, float var1);

   private static native float e(float var0);

   static {
      String[] var10000 = new String[1];
      _u("֨ݤڈݽމԃֹٞܥ٨شׄԏ߇ӈձؿ֒\u0604ӏڨЮވرѮҵݎޒѯؒ", var10000, 0, 1, -76315670);
      _s = var10000;
      a = _s[0];
}

}
