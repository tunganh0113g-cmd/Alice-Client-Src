package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class iB {
   public static final int a = 256;
   private static volatile boolean b;
private iB() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   public static Integer b(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var4);
      } catch (LinkageError var7) {
         b = true;
         ReportOnce.report("NavJumpMotion.landingTicks native", var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NavJumpMotion.landingTicks native", var8);
         return null;
      }
   }

   public static Double c(double var0, double var2, double var4, int var6) {
      if (a() && var6 <= 256) {
         try {
            return b(var0, var2, var4, var6);
         } catch (LinkageError var8) {
            b = true;
            ReportOnce.report("NavJumpMotion.displacement native", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NavJumpMotion.displacement native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer d(double var0, double var2, int var4, double var5) {
      if (a() && var4 <= 256) {
         try {
            return c(var0, var2, var4, var5);
         } catch (LinkageError var8) {
            b = true;
            ReportOnce.report("NavJumpMotion.airInput native", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NavJumpMotion.airInput native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int e(double var0, double var2, double var4) {
      return a(var0, var2, var4);
   }

   public static double f(double var0, double var2, double var4, int var6) {
      return b(var0, var2, var4, var6);
   }

   public static int g(double var0, double var2, int var4, double var5) {
      return c(var0, var2, var4, var5);
   }

   private static native int a(double var0, double var2, double var4);

   private static native double b(double var0, double var2, double var4, int var6);

   private static native int c(double var0, double var2, int var4, double var5);

}
