package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ap {
   public static final double a = 1.0E-6;
   public static final double b = 3.5E7;
   public static final int c = 1024;
   public static final int d = 4096;
   public static final int e = 0;
   public static final int f = 1;
   public static final int g = 2;
   public static final int h = 3;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   public static final int l = 3;
   private static volatile boolean m;
private ap() {
   }

   public static boolean a() {
      return !m && dk.b();
   }

   private static void b(LinkageError var0) {
      m = true;
      ReportOnce.report("NativeN12W2AutoTrapCells.linkage", var0);
   }

   public static boolean c(double var0, double var2, double var4, double var6, double var8, double var10) {
      return j(var0) && j(var2) && j(var4) && j(var6) && j(var8) && j(var10);
   }

   public static boolean d(double var0, double var2, double var4) {
      return j(var0) && j(var2) && j(var4);
   }

   public static boolean e(int var0, int var1) {
      return var0 >= 0 && var0 <= 3 && var1 >= 0 && var1 <= 3;
   }

   public static boolean f(int[] var0, int var1) {
      return var0 != null && var0.length % 3 == 0 && var0.length / 3 <= var1;
   }

   public static int[] g(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (a() && c(var0, var2, var4, var6, var8, var10)) {
         try {
            int[] var12 = b(var0, var2, var4, var6, var8, var10);
            if (k(var12, 4)) {
               return var12;
            }

            ReportOnce.report("AutoTrapCells.footprint native result", new IllegalStateException("unexpected footprint length"));
            return null;
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (IllegalArgumentException var14) {
            ReportOnce.report("AutoTrapCells.footprint native input", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(int[] var0, int var1, int var2) {
      if (a() && e(var1, var2) && f(var0, 1024)) {
         try {
            int[] var3 = c(var0, var1, var2);
            if (k(var3, 10240)) {
               return var3;
            }

            ReportOnce.report("AutoTrapCells.candidates native result", new IllegalStateException("unexpected candidate length"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("AutoTrapCells.candidates native input", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(int[] var0, double var1, double var3, double var5) {
      if (a() && d(var1, var3, var5) && f(var0, 4096)) {
         int var7 = var0.length / 3;

         try {
            int[] var8 = d(var0, var1, var3, var5);
            if (l(var8, var7)) {
               return var8;
            }

            ReportOnce.report("AutoTrapCells.sortFarthestFirst native result", new IllegalStateException("unexpected sort permutation"));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("AutoTrapCells.sortFarthestFirst native input", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean j(double var0) {
      return Double.isFinite(var0) && Math.abs(var0) <= 3.5E7;
   }

   private static boolean k(int[] var0, int var1) {
      return var0 != null && var0.length % 3 == 0 && var0.length / 3 <= var1;
   }

   private static boolean l(int[] var0, int var1) {
      if (var0 != null && var0.length == var1) {
         boolean[] var2 = new boolean[var1];

         for (int var6 : var0) {
            if (var6 < 0 || var6 >= var1 || var2[var6]) {
               return false;
            }

            var2[var6] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] m(double var0, double var2, double var4, double var6, double var8, double var10) {
      return b(var0, var2, var4, var6, var8, var10);
   }

   public static int[] n(int[] var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static int[] o(int[] var0, double var1, double var3, double var5) {
      return d(var0, var1, var3, var5);
   }

   public static double p(int var0, int var1, int var2, double var3, double var5, double var7) {
      return a(var0, var1, var2, var3, var5, var7);
   }

   private static native double a(int var0, int var1, int var2, double var3, double var5, double var7);

   private static native int[] b(double var0, double var2, double var4, double var6, double var8, double var10);

   private static native int[] c(int[] var0, int var1, int var2);

   private static native int[] d(int[] var0, double var1, double var3, double var5);

}
