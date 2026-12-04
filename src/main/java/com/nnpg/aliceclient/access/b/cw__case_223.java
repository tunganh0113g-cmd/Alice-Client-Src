package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class cw {
   public static final int a = 9;
   public static final int b = 3;
   public static final int c = 18;
   public static final int d = 3;
   public static final int e = 11;
   public static final int f = 168;
   public static final int g = 68;
   public static final int h = 4;
   public static final int i = 4;
   public static final double j = 0.4;
   public static final int k = 0;
   public static final int l = 1;
   public static final int m = 2;
   public static final int n = 1024;
   public static final int o = 1000000;
   private static volatile boolean p;
private cw() {
   }

   public static boolean a() {
      return !p && dk.b();
   }

   private static void b(LinkageError var0) {
      p = true;
      ReportOnce.report("NativeN12W2ShulkerPeek.linkage", var0);
   }

   public static boolean c(int var0, int var1, int var2, int var3, int var4, double var5, int var7) {
      if (!Double.isFinite(var5) || var5 < 0.0 || var5 > 100.0) {
         return false;
      } else if (var4 < 0 || var4 > 1024) {
         return false;
      } else if (var7 < 0 || var7 > 2) {
         return false;
      } else {
         return !d(var0) || !d(var1) ? false : d(var2) && d(var3);
      }
   }

   private static boolean d(int var0) {
      return var0 >= -1000000 && var0 <= 1000000;
   }

   public static int[] e(int var0, int var1, int var2, int var3, int var4, double var5, int var7, double[] var8) {
      if (a() && var8 != null && var8.length >= 1 && c(var0, var1, var2, var3, var4, var5, var7)) {
         try {
            return a(var0, var1, var2, var3, var4, var5, var7, var8);
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12W2ShulkerPeek.computeLayout", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double f(int var0, int var1, int var2, int var3, int var4, double var5, int var7) {
      if (a() && c(var0, var1, var2, var3, var4, var5, var7)) {
         try {
            return b(var0, var1, var2, var3, var4, var5, var7);
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2ShulkerPeek.computeScale", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] g(int var0, int var1, int var2, int var3, int var4, double var5, int var7) {
      if (a() && c(var0, var1, var2, var3, var4, var5, var7)) {
         try {
            return c(var0, var1, var2, var3, var4, var5, var7);
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2ShulkerPeek.computePositions", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2, int var3, int var4, double var5, int var7, double[] var8) {
      return a(var0, var1, var2, var3, var4, var5, var7, var8);
   }

   public static double i(int var0, int var1, int var2, int var3, int var4, double var5, int var7) {
      return b(var0, var1, var2, var3, var4, var5, var7);
   }

   public static int[] j(int var0, int var1, int var2, int var3, int var4, double var5, int var7) {
      return c(var0, var1, var2, var3, var4, var5, var7);
   }

   private static native int[] a(int var0, int var1, int var2, int var3, int var4, double var5, int var7, double[] var8);

   private static native double b(int var0, int var1, int var2, int var3, int var4, double var5, int var7);

   private static native int[] c(int var0, int var1, int var2, int var3, int var4, double var5, int var7);

}
