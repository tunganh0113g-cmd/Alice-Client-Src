package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class gM {
   private static final String a;
   public static final int b = -518448641;
   public static final int c = -513205761;
   public static final int d = 434182655;
   private static volatile boolean e;
private gM() {
   }

   public static boolean a() {
      return !e && dk.b();
   }

   private static void b(LinkageError var0) {
      e = true;
      ReportOnce.report("NativeN12LogoutSpot.linkage", var0);
   }

   public static Integer c(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("LogoutSpotsMath.timer native", var3);
         return null;
      }
   }

   public static Integer d(float var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("LogoutSpotsMath.roundHealth native", var3);
         return null;
      }
   }

   public static double e(double var0, double var2) {
      if (a() && Double.isFinite(var0) && Double.isFinite(var2)) {
         try {
            return c(var0, var2);
         } catch (LinkageError var5) {
            b(var5);
            return Double.NaN;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("LogoutSpotsMath.labelHalfWidth native", var6);
            return Double.NaN;
         }
      } else {
         return Double.NaN;
      }
   }

   public static Integer f(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("LogoutSpotsMath.healthColor native", var4);
         return null;
      }
   }

   public static Boolean g(double var0, double var2, double var4, int var6) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2, var4, var6);
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("LogoutSpotsMath.inCullRange native", var9);
         return null;
      }
   }

   public static int h(int var0) {
      return a(var0);
   }

   public static int i(float var0) {
      return b(var0);
   }

   public static double j(double var0, double var2) {
      return c(var0, var2);
   }

   public static int k(int var0, int var1) {
      return d(var0, var1);
   }

   public static boolean l(double var0, double var2, double var4, int var6) {
      return e(var0, var2, var4, var6);
   }

   private static native int a(int var0);

   private static native int b(float var0);

   private static native double c(double var0, double var2);

   private static native int d(int var0, int var1);

   private static native boolean e(double var0, double var2, double var4, int var6);

   static {
      String[] var10000 = new String[1];
      _u("ҵڀޏׯוܴжз۹߽ԁڔӋ߳ե\u05fdۏ֖؍צ҅\u06dd֨аӦҠڮՃ", var10000, 0, 1, 1869487230);
      _s = var10000;
      a = _s[0];
}

}
