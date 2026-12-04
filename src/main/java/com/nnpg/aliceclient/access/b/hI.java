package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class hI {
   public static final int a = 184;
   public static final int b = 34;
   public static final int c = 5;
   public static final int d = 6;
   public static final double e = 0.22;
   public static final double f = 0.3;
   public static final double g = 14.0;
   public static final double h = 0.15;
   public static final int i = 64;
   private static volatile boolean j;
private hI() {
   }

   public static boolean a() {
      return !j && dk.b();
   }

   private static void b(LinkageError var0) {
      j = true;
      ReportOnce.report("NativeN12W2Notifications.linkage", var0);
   }

   public static boolean c(long[] var0, double[] var1) {
      if (var0 != null && var1 != null) {
         return var0.length != var1.length ? false : var0.length <= 64;
      } else {
         return false;
      }
   }

   public static boolean d(int[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         return var0.length != var1.length ? false : var0.length <= 64;
      } else {
         return false;
      }
   }

   public static int e(int[] var0, int[] var1, double var2) {
      if (var0 != null && var1 != null) {
         int var4 = 0;
         int var5 = Math.min(var0.length, var1.length);

         for (int var6 = 0; var6 < var5; var6++) {
            int var7 = var1[var6];
            if (var7 > 0 && (double)(var7 - var0[var6]) / var7 < var2) {
               var4 |= 1 << var6;
            }
         }

         return var4;
      } else {
         return 0;
      }
   }

   public static int[] f(boolean var0, boolean var1, int var2, long var3, long var5, boolean var7, double var8, long[] var10, double[] var11) {
      if (!c(var10, var11)) {
         return null;
      }

      int var12 = var10.length;
      if (var12 == 0) {
         return new int[0];
      }

      if (!a()) {
         return null;
      }

      double var13 = var5 == 0L ? 0.0 : Math.min(0.1, (var3 - var5) / 1.0E9);
      double var15 = 1.0 - Math.exp(-var13 * 14.0);

      try {
         int[] var17 = a(var0, var1, var2, var3, var5, var7, var8, var15, var10, var11);
         if (var17 != null && var17.length == var12 * 4) {
            return var17;
         }

         ReportOnce.report("NativeN12W2Notifications.layoutToasts result", new IllegalStateException("invalid layout array length"));
         return null;
      } catch (LinkageError var18) {
         b(var18);
         return null;
      } catch (IllegalArgumentException var19) {
         ReportOnce.report("NativeN12W2Notifications.layoutToasts input", var19);
         return null;
      }
   }

   public static int g(int var0) {
      if (!a()) {
         return i(var0);
      }

      try {
         return b(var0);
      } catch (LinkageError var2) {
         b(var2);
         return i(var0);
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("NativeN12W2Notifications.contentHeight input", var3);
         return i(var0);
      }
   }

   public static int h(int[] var0, int[] var1, double var2) {
      if (!d(var0, var1)) {
         return e(var0, var1, var2);
      }

      if (!a()) {
         return e(var0, var1, var2);
      }

      try {
         return c(var0, var1, var2);
      } catch (LinkageError var5) {
         b(var5);
         return e(var0, var1, var2);
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2Notifications.lowDurabilityMask input", var6);
         return e(var0, var1, var2);
      }
   }

   public static int i(int var0) {
      return Math.max(34, Math.min(229, var0));
   }

   public static int[] j(boolean var0, boolean var1, int var2, long var3, long var5, boolean var7, double var8, long[] var10, double[] var11) {
      if (var10 != null && var11 != null && var10.length == var11.length) {
         int var12 = var10.length;
         double var13 = var5 == 0L ? 0.0 : Math.min(0.1, (var3 - var5) / 1.0E9);
         double var15 = 1.0 - Math.exp(-var13 * 14.0);
         double var17 = var7 ? Double.MAX_VALUE : var8;
         int[] var19 = new int[var12 * 4];

         for (int var20 = 0; var20 < var12; var20++) {
            double var21 = var0 ? var2 - (var12 - var20) * 39 + 5 : var20 * 39;
            var11[var20] = Double.isNaN(var11[var20]) ? var21 : var11[var20] + (var21 - var11[var20]) * var15;
            double var23 = (var3 - var10[var20]) / 1.0E9;
            double var25 = Math.min(1.0, var23 / 0.22);
            double var27 = var17 == Double.MAX_VALUE ? 1.0 : Math.min(1.0, Math.max(0.0, (var17 - var23) / 0.3));
            double var29 = (1.0 - Math.pow(1.0 - var25, 3.0)) * var27;
            int var31 = (int)(255.0 * var29);
            int var32 = (int)Math.round((1.0 - var25) * 192.0) * (var1 ? 1 : -1);
            int var33 = (int)Math.round(var11[var20]);
            int var34 = -1;
            if (var17 != Double.MAX_VALUE) {
               short var35 = 170;
               var34 = (int)Math.round(var35 * Math.max(0.0, 1.0 - var23 / var17));
            }

            var19[var20 * 4] = var31;
            var19[var20 * 4 + 1] = var32;
            var19[var20 * 4 + 2] = var33;
            var19[var20 * 4 + 3] = var34;
         }

         return var19;
      } else {
         return null;
      }
   }

   public static int[] k(boolean var0, boolean var1, int var2, long var3, long var5, boolean var7, double var8, long[] var10, double[] var11) {
      double var12 = var5 == 0L ? 0.0 : Math.min(0.1, (var3 - var5) / 1.0E9);
      double var14 = 1.0 - Math.exp(-var12 * 14.0);
      return a(var0, var1, var2, var3, var5, var7, var8, var14, var10, var11);
   }

   public static int l(int var0) {
      return b(var0);
   }

   public static int m(int[] var0, int[] var1, double var2) {
      return c(var0, var1, var2);
   }

   public static native int[] a(
      boolean var0, boolean var1, int var2, long var3, long var5, boolean var7, double var8, double var10, long[] var12, double[] var13
   );

   public static native int b(int var0);

   public static native int c(int[] var0, int[] var1, double var2);

}
