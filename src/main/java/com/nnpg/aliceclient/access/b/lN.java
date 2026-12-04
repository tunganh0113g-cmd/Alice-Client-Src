package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class lN {
   public static final int a = 2;
   public static final int b = 4096;
   private static volatile boolean c;
private lN() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   public static boolean b(int[] var0) {
      return var0 != null && var0.length >= 4 && var0.length <= 8194 && var0.length % 2 == 0;
   }

   public static Double c(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var4, var6, var8, var10, var12, var14);
      } catch (LinkageError var17) {
         c = true;
         ReportOnce.report("Navigator.supportOverlap native", var17);
         return null;
      } catch (IllegalArgumentException var18) {
         ReportOnce.report("Navigator.supportOverlap native", var18);
         return null;
      }
   }

   public static Boolean d(int[] var0, int var1) {
      if (a() && b(var0) && var1 > 0) {
         try {
            return b(var0, var1);
         } catch (LinkageError var3) {
            c = true;
            ReportOnce.report("Navigator.goalsNeedWiderCapture native", var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("Navigator.goalsNeedWiderCapture native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer e(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1);
      } catch (LinkageError var3) {
         c = true;
         ReportOnce.report("Navigator.nodeBudgetFor native", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("Navigator.nodeBudgetFor native", var4);
         return null;
      }
   }

   public static double f(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14) {
      return a(var0, var2, var4, var6, var8, var10, var12, var14);
   }

   public static boolean g(int[] var0, int var1) {
      return b(var0, var1);
   }

   public static int h(int var0, int var1) {
      return c(var0, var1);
   }

   private static native double a(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14);

   private static native boolean b(int[] var0, int var1);

   private static native int c(int var0, int var1);

}
