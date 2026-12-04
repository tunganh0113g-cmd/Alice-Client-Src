package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class aA {
   private static final int a = 6;
   private static final int b = 5;
   private static final int c = 25;
   private static volatile boolean d;
private aA() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 < 6;
   }

   public static boolean c(double[] var0, boolean var1, boolean var2) {
      if (var0 == null) {
         return false;
      }

      int var3 = (var1 ? 1 : 0) + (var2 ? 25 : 5);
      return var0.length == var3 * 3;
   }

   public static Boolean d(
      int var0,
      int var1,
      int var2,
      int var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      int var16,
      int var17,
      int var18,
      int var19,
      double var20
   ) {
      if (a() && b(var3) && b(var19)) {
         try {
            return a(var0, var1, var2, var3, var4, var6, var8, var10, var12, var14, var16, var17, var18, var19, var20);
         } catch (LinkageError var23) {
            d = true;
            ReportOnce.report("StrictRaytraceRule.accepts native", var23);
            return null;
         } catch (RuntimeException var24) {
            ReportOnce.report("StrictRaytraceRule.accepts native", var24);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] e(int var0, int var1, int var2, int var3, boolean var4, double var5, double var7, double var9, boolean var11) {
      if (a() && b(var3)) {
         try {
            double[] var12 = b(var0, var1, var2, var3, var4, var5, var7, var9, var11);
            return c(var12, var4, var11) ? var12 : null;
         } catch (LinkageError var13) {
            d = true;
            ReportOnce.report("StrictRaytraceRule.faceAimPoints native", var13);
            return null;
         } catch (RuntimeException var14) {
            ReportOnce.report("StrictRaytraceRule.faceAimPoints native", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] f(int var0, int var1, int var2, int var3, double var4, double var6) {
      if (a() && b(var3)) {
         try {
            double[] var8 = c(var0, var1, var2, var3, var4, var6);
            return var8 != null && var8.length == 3 ? var8 : null;
         } catch (LinkageError var9) {
            d = true;
            ReportOnce.report("StrictRaytraceRule.facePoint native", var9);
            return null;
         } catch (RuntimeException var10) {
            ReportOnce.report("StrictRaytraceRule.facePoint native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean g(
      int var0,
      int var1,
      int var2,
      int var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      int var16,
      int var17,
      int var18,
      int var19,
      double var20
   ) {
      return a(var0, var1, var2, var3, var4, var6, var8, var10, var12, var14, var16, var17, var18, var19, var20);
   }

   public static double[] h(int var0, int var1, int var2, int var3, boolean var4, double var5, double var7, double var9, boolean var11) {
      return b(var0, var1, var2, var3, var4, var5, var7, var9, var11);
   }

   public static double[] i(int var0, int var1, int var2, int var3, double var4, double var6) {
      return c(var0, var1, var2, var3, var4, var6);
   }

   public static native boolean a(
      int var0,
      int var1,
      int var2,
      int var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      int var16,
      int var17,
      int var18,
      int var19,
      double var20
   );

   public static native double[] b(int var0, int var1, int var2, int var3, boolean var4, double var5, double var7, double var9, boolean var11);

   public static native double[] c(int var0, int var1, int var2, int var3, double var4, double var6);

}
