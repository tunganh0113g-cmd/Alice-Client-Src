package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class mC {
   private static final String a;
   private static volatile boolean b;
private mC() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12AfkYaw.linkage", var0);
   }

   public static double c(double var0) {
      if (!a()) {
         return Double.NaN;
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         b(var3);
         return Double.NaN;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("AntiAFKMath.wrapYaw native", var4);
         return Double.NaN;
      }
   }

   public static double d(double var0, int var2) {
      if (!a()) {
         return Double.NaN;
      }

      try {
         return b(var0, var2);
      } catch (LinkageError var4) {
         b(var4);
         return Double.NaN;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("AntiAFKMath.spin native", var5);
         return Double.NaN;
      }
   }

   public static Integer e(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("AntiAFKMath.delayTicks native", var3);
         return null;
      }
   }

   public static double f(double var0) {
      return a(var0);
   }

   public static double g(double var0, int var2) {
      return b(var0, var2);
   }

   public static int h(int var0) {
      return c(var0);
   }

   private static native double a(double var0);

   private static native double b(double var0, int var2);

   private static native int c(int var0);

   static {
      String[] var10000 = new String[1];
      _u("݊܋߲كؕ\u0590Ьٮќޒւڒֵ٤ަ\u05f5ւ܆اӷٜ٣֒ڋ", var10000, 0, 1, -557445881);
      _s = var10000;
      a = _s[0];
}

}
