package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class kz {
   public static final int a = 4096;
   private static volatile boolean b;
private kz() {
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

   public static boolean d(double[] var0) {
      return var0 != null && var0.length == 6;
   }

   public static boolean e(double[] var0) {
      return var0 != null && var0.length == 2;
   }

   public static double[] f(int var0, int var1, int var2, double[] var3, boolean var4, double var5) {
      if (a() && b(var3)) {
         try {
            double[] var7 = a(var0, var1, var2, var3, var4, var5);
            return c(var7) ? var7 : null;
         } catch (LinkageError var8) {
            b = true;
            ReportOnce.report("NavTerrain.resolveSupport native", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NavTerrain.resolveSupport native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] g(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         double[] var12 = b(var0, var2, var4, var6, var8, var10);
         return d(var12) ? var12 : null;
      } catch (LinkageError var13) {
         b = true;
         ReportOnce.report("NavTerrain.expandPaneBox native", var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("NavTerrain.expandPaneBox native", var14);
         return null;
      }
   }

   public static double[] h(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         double[] var12 = c(var0, var2, var4, var6, var8, var10);
         return d(var12) ? var12 : null;
      } catch (LinkageError var13) {
         b = true;
         ReportOnce.report("NavTerrain.sweptEnvelope native", var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("NavTerrain.sweptEnvelope native", var14);
         return null;
      }
   }

   public static double[] i(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      try {
         double[] var8 = d(var0, var2, var4, var6);
         return e(var8) ? var8 : null;
      } catch (LinkageError var9) {
         b = true;
         ReportOnce.report("NavTerrain.supportCenter native", var9);
         return null;
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("NavTerrain.supportCenter native", var10);
         return null;
      }
   }

   public static Boolean j(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2, var4, var6, var8, var10);
      } catch (LinkageError var13) {
         b = true;
         ReportOnce.report("NavTerrain.supportContains native", var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("NavTerrain.supportContains native", var14);
         return null;
      }
   }

   public static double[] k(int var0, int var1, int var2, double[] var3, boolean var4, double var5) {
      return a(var0, var1, var2, var3, var4, var5);
   }

   public static double[] l(double var0, double var2, double var4, double var6, double var8, double var10) {
      return b(var0, var2, var4, var6, var8, var10);
   }

   public static double[] m(double var0, double var2, double var4, double var6, double var8, double var10) {
      return c(var0, var2, var4, var6, var8, var10);
   }

   public static double[] n(double var0, double var2, double var4, double var6) {
      return d(var0, var2, var4, var6);
   }

   public static boolean o(double var0, double var2, double var4, double var6, double var8, double var10) {
      return e(var0, var2, var4, var6, var8, var10);
   }

   public static native double[] a(int var0, int var1, int var2, double[] var3, boolean var4, double var5);

   public static native double[] b(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native double[] c(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native double[] d(double var0, double var2, double var4, double var6);

   public static native boolean e(double var0, double var2, double var4, double var6, double var8, double var10);

}
