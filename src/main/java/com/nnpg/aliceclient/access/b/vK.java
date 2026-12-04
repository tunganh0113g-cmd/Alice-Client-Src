package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class vK {
   public static final int a = 4096;
   public static final int b = 16777215;
   private static volatile boolean c;
private vK() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12TracerGeom.linkage", var0);
   }

   public static int[] c(double var0) {
      if (!a()) {
         return null;
      }

      try {
         int[] var2 = a(var0);
         return var2 != null && var2.length == 4 ? var2 : null;
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("TracersMath.distanceColor native", var4);
         return null;
      }
   }

   public static Integer d(int var0, double var1, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var3);
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("TracersMath.blinkAlpha native", var7);
         return null;
      }
   }

   public static Integer e(int[] var0, int[] var1) {
      if (a() && g(var0, var1)) {
         try {
            return c(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("TracersMath.dominantTeamRgb native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] f(double[] var0, double var1) {
      if (a() && var0 != null && var0.length == 6) {
         try {
            double[] var3 = d(var0, var1);
            return var3 != null && (var3.length == 0 || var3.length == 2) ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("TracersMath.rowSpan native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean g(int[] var0, int[] var1) {
      return var0 != null && var1 != null ? var0.length == var1.length && var0.length <= 4096 : false;
   }

   public static int[] h(double var0) {
      return a(var0);
   }

   public static int i(int var0, double var1, double var3) {
      return b(var0, var1, var3);
   }

   public static int j(int[] var0, int[] var1) {
      return c(var0, var1);
   }

   public static double[] k(double[] var0, double var1) {
      return d(var0, var1);
   }

   private static native int[] a(double var0);

   private static native int b(int var0, double var1, double var3);

   private static native int c(int[] var0, int[] var1);

   private static native double[] d(double[] var0, double var1);

}
