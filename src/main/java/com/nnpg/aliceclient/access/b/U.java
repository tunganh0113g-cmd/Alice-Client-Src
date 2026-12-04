package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class U {
   public static final int a = 12;
   public static final int b = 7;
   public static final int c = 4;
   public static final int d = 16384;
   public static final int e = 1000000;
   public static final int f = -2;
   public static final int g = 0;
   public static final int h = 1;
   public static final int i = 2;
   public static final int j = 3;
   public static final int k = 4;
   public static final int l = 5;
   public static final int m = 6;
   public static final int n = 0;
   public static final int o = 1;
   public static final int p = 2;
   public static final int q = 3;
   private static volatile boolean r;
private U() {
   }

   public static boolean a() {
      return !r && dk.b();
   }

   private static void b(LinkageError var0) {
      r = true;
      ReportOnce.report("NativeN12W2StringList.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= -1000000 && var0 <= 1000000;
   }

   public static boolean d(int var0) {
      return var0 >= 0 && var0 <= 16384;
   }

   public static boolean e(int var0, int var1, int var2, int var3, int var4) {
      return c(var0) && c(var1) && c(var2) && c(var3) && var3 > 0 && d(var4);
   }

   public static boolean f(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return c(var0) && c(var1) && c(var2) && c(var3) && c(var4) && c(var5) && var4 > 0 && d(var6);
   }

   public static int[] g(int var0, int var1, int var2, int var3, int var4) {
      if (a() && e(var0, var1, var2, var3, var4)) {
         try {
            int[] var5 = a(var0, var1, var2, var3, var4);
            if (var5 != null && var5.length == 7) {
               return var5;
            }

            ReportOnce.report("NativeN12W2StringList.computeMetrics", new IllegalStateException("unexpected metrics array size"));
            return null;
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12W2StringList.computeMetrics", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int h(int var0, int var1) {
      int[] var2 = g(0, 0, 0, var0, var1);
      return var2 != null ? var2[0] : -2;
   }

   public static int[] i(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8, int var10) {
      if (a() && f(var0, var1, var2, var3, var4, var5, var10)) {
         try {
            int[] var11 = b(var0, var1, var2, var3, var4, var5, var6, var8, var10);
            int var12 = 7 + var10 * 4;
            if (var11 != null && var11.length == var12) {
               return var11;
            }

            ReportOnce.report("NativeN12W2StringList.computeLayout", new IllegalStateException("unexpected layout array size: " + (var11 == null ? -1 : var11.length)));
            return null;
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (IllegalArgumentException var14) {
            ReportOnce.report("NativeN12W2StringList.computeLayout", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int j(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (a() && c(var4) && c(var5) && c(var6) && c(var7) && c(var8) && d(var9) && var8 > 0 && Double.isFinite(var0) && Double.isFinite(var2)) {
         try {
            int var11 = c(var0, var2, var4, var5, var6, var7, var8, var9, var10);
            if (var11 == -2) {
               return -2;
            } else if (var11 != -1 && (var11 < 0 || var11 >= var9)) {
               ReportOnce.report("NativeN12W2StringList.hitRemoveIndex", new IllegalStateException("unexpected hit index: " + var11));
               return -2;
            } else {
               return var11;
            }
         } catch (LinkageError var12) {
            b(var12);
            return -2;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("NativeN12W2StringList.hitRemoveIndex", var13);
            return -2;
         }
      } else {
         return -2;
      }
   }

   private static native int[] a(int var0, int var1, int var2, int var3, int var4);

   private static native int[] b(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8, int var10);

   private static native int c(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9, int var10);

   public static int[] k(int var0, int var1, int var2, int var3, int var4) {
      return a(var0, var1, var2, var3, var4);
   }

   public static int[] l(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8, int var10) {
      return b(var0, var1, var2, var3, var4, var5, var6, var8, var10);
   }

   public static int m(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      return c(var0, var2, var4, var5, var6, var7, var8, var9, var10);
   }

}
