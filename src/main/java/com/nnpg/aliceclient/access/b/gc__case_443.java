package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class gc {
   public static final int a = 8;
   public static final int b = 9;
   private static volatile boolean c;
private gc() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   public static boolean b(int[] var0) {
      return var0 != null && var0.length > 0 && var0.length <= 72 && var0.length % 8 == 0;
   }

   public static Boolean c(double var0, double var2, double var4, double var6, double var8) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var4, var6, var8);
      } catch (LinkageError var11) {
         c = true;
         ReportOnce.report("NavExecutor.landingNeedsWalk native", var11);
         return null;
      } catch (IllegalArgumentException var12) {
         ReportOnce.report("NavExecutor.landingNeedsWalk native", var12);
         return null;
      }
   }

   public static Boolean d(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2, var4, var6, var8, var10);
      } catch (LinkageError var13) {
         c = true;
         ReportOnce.report("NavExecutor.coastsToStop native", var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("NavExecutor.coastsToStop native", var14);
         return null;
      }
   }

   public static Double e(int[] var0, int var1) {
      if (a() && b(var0)) {
         try {
            return c(var0, var1);
         } catch (LinkageError var3) {
            c = true;
            ReportOnce.report("NavExecutor.runAhead native", var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NavExecutor.runAhead native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean f(double var0, double var2, double var4, double var6, double var8) {
      return a(var0, var2, var4, var6, var8);
   }

   public static boolean g(double var0, double var2, double var4, double var6, double var8, double var10) {
      return b(var0, var2, var4, var6, var8, var10);
   }

   public static double h(int[] var0, int var1) {
      return c(var0, var1);
   }

   private static native boolean a(double var0, double var2, double var4, double var6, double var8);

   private static native boolean b(double var0, double var2, double var4, double var6, double var8, double var10);

   private static native double c(int[] var0, int var1);

}
