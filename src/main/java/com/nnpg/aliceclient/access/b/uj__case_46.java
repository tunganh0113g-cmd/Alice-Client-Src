package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class uj {
   public static final int a = 48;
   private static final String b;
   private static volatile boolean c;
private uj() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   public static int b(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double[] var18) {
      if (i(var0, var2, var4, var6, var8, var10) && h(var12, var14, var16) && var18 != null && var18.length >= 48 && a()) {
         try {
            int var19 = a(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18);
            if (var19 >= 0 && var19 <= 48 && var19 % 16 == 0) {
               return var19;
            }

            ReportOnce.report("NativeN12W2NukerAim.faceSamples", new IllegalStateException("count " + var19));
            return -1;
         } catch (UnsatisfiedLinkError var20) {
            j(var20);
            return -1;
         } catch (LinkageError | IllegalArgumentException var21) {
            ReportOnce.report("NativeN12W2NukerAim.faceSamples", var21);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static boolean c(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float[] var13) {
      if (h(var0, var2, var4) && h(var6, var8, var10) && var13 != null && var13.length >= 2 && a()) {
         try {
            return b(var0, var2, var4, var6, var8, var10, var12, var13);
         } catch (UnsatisfiedLinkError var15) {
            j(var15);
            return false;
         } catch (LinkageError | IllegalArgumentException var16) {
            ReportOnce.report("NativeN12W2NukerAim.anglesTo", var16);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int d(
      double var0,
      double var2,
      double var4,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20
   ) {
      if (h(var0, var2, var4) && i(var8, var10, var12, var14, var16, var18) && a()) {
         try {
            return c(var0, var2, var4, var6, var7, var8, var10, var12, var14, var16, var18, var20) ? 1 : 0;
         } catch (UnsatisfiedLinkError var23) {
            j(var23);
            return -1;
         } catch (LinkageError | IllegalArgumentException var24) {
            ReportOnce.report("NativeN12W2NukerAim.rayHitsBox", var24);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int e(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double[] var18) {
      return a(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18);
   }

   public static boolean f(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float[] var13) {
      return b(var0, var2, var4, var6, var8, var10, var12, var13);
   }

   public static boolean g(
      double var0,
      double var2,
      double var4,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20
   ) {
      return c(var0, var2, var4, var6, var7, var8, var10, var12, var14, var16, var18, var20);
   }

   private static boolean h(double var0, double var2, double var4) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4);
   }

   private static boolean i(double var0, double var2, double var4, double var6, double var8, double var10) {
      return h(var0, var2, var4) && h(var6, var8, var10) && var0 <= var6 && var2 <= var8 && var4 <= var10;
   }

   private static void j(UnsatisfiedLinkError var0) {
      c = true;
      ReportOnce.report("NativeN12W2NukerAim.linkage", var0);
   }

   private static native int a(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double[] var18
   );

   private static native boolean b(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float[] var13);

   private static native boolean c(
      double var0,
      double var2,
      double var4,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20
   );

   static {
      String[] var10000 = new String[1];
      _u("ڪջ߁ԤԊܜҦҩҊנ՛۠כݒ߆ܭٮݗԇڤ", var10000, 0, 1, -570791985);
      _s = var10000;
      b = _s[0];
}

}
