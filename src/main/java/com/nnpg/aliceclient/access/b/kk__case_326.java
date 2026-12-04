package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class kk {
   public static final int a = 4096;
   private static volatile boolean b;
private kk() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2HudPosition.linkage", var0);
   }

   public static double c(double var0) {
      if (!a()) {
         return h(var0);
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         b(var3);
         return h(var0);
      }
   }

   public static int[] d(double var0, double var2, int var4, int var5, int var6, int var7) {
      if (!a()) {
         return null;
      }

      try {
         int[] var8 = b(var0, var2, var4, var5, var6, var7);
         if (var8 != null && var8.length == 2) {
            return var8;
         }

         ReportOnce.report("NativeN12W2HudPosition.place", new IllegalStateException("invalid native place result length"));
         return null;
      } catch (LinkageError var9) {
         b(var9);
         return null;
      }
   }

   public static double[] e(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (!a()) {
         return null;
      }

      try {
         double[] var6 = c(var0, var1, var2, var3, var4, var5);
         if (var6 != null && var6.length == 2) {
            return var6;
         }

         ReportOnce.report("NativeN12W2HudPosition.setTopLeft", new IllegalStateException("invalid native setTopLeft result length"));
         return null;
      } catch (LinkageError var7) {
         b(var7);
         return null;
      }
   }

   public static int[] f(double[] var0, double[] var1, int[] var2, int[] var3, int var4, int var5) {
      if (a() && g(var0, var1, var2, var3)) {
         try {
            int[] var6 = d(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == var0.length * 2) {
               return var6;
            }

            ReportOnce.report("NativeN12W2HudPosition.placeBatch", new IllegalStateException("invalid native placeBatch result length"));
            return null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2HudPosition.placeBatch input", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean g(double[] var0, double[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         return var4 > 4096 ? false : var1.length == var4 && var2.length == var4 && var3.length == var4;
      } else {
         return false;
      }
   }

   public static double h(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

   public static int[] i(double var0, double var2, int var4, int var5, int var6, int var7) {
      int var8 = (int)Math.round(h(var0) * Math.max(0, var6 - var4));
      int var9 = (int)Math.round(h(var2) * Math.max(0, var7 - var5));
      return new int[]{var8, var9};
   }

   public static double[] j(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.max(0, var4 - var2);
      int var7 = Math.max(0, var5 - var3);
      var0 = Math.max(0, Math.min(var0, var6));
      var1 = Math.max(0, Math.min(var1, var7));
      double var8 = var6 > 0 ? (double)var0 / var6 : 0.0;
      double var10 = var7 > 0 ? (double)var1 / var7 : 0.0;
      return new double[]{var8, var10};
   }

   public static double k(double var0) {
      return a(var0);
   }

   public static int[] l(double var0, double var2, int var4, int var5, int var6, int var7) {
      return b(var0, var2, var4, var5, var6, var7);
   }

   public static double[] m(int var0, int var1, int var2, int var3, int var4, int var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   public static int[] n(double[] var0, double[] var1, int[] var2, int[] var3, int var4, int var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   public static native double a(double var0);

   public static native int[] b(double var0, double var2, int var4, int var5, int var6, int var7);

   public static native double[] c(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native int[] d(double[] var0, double[] var1, int[] var2, int[] var3, int var4, int var5);

}
