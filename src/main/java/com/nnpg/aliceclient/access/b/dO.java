package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class dO {
   public static final int a = 1095522353;
   public static final int b = 1000000;
   public static final int c = 65536;
   private static volatile boolean d;
private dO() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12ExtrasMemory.linkage", var0);
   }

   public static boolean c(double[] var0, double[] var1, double[] var2, int[] var3, boolean[] var4) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null) {
         int var5 = var0.length;
         return var5 <= 65536 && var1.length == var5 && var2.length == var5 && var3.length == var5 && var4.length == var5;
      } else {
         return false;
      }
   }

   public static boolean d(double[] var0, double[] var1, double[] var2, int[] var3, boolean[] var4, double[] var5, double[] var6, double[] var7, int[] var8) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null && var7 != null && var8 != null) {
         int var9 = var0.length;
         int var10 = var5.length;
         return var9 <= 65536
            && var10 <= 65536
            && var1.length == var9
            && var2.length == var9
            && var3.length == var9
            && var4.length >= var9
            && var4.length <= 65536
            && var6.length == var10
            && var7.length == var10
            && var8.length == var10;
      } else {
         return false;
      }
   }

   public static boolean e(int[] var0, int var1) {
      if (var0 != null && var0.length <= var1) {
         int var2 = -1;

         for (int var6 : var0) {
            if (var6 <= var2 || var6 >= var1) {
               return false;
            }

            var2 = var6;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean f(long[] var0, long[] var1) {
      return var0 != null && var1 != null && var0.length <= 1000000 && var1.length <= 1000000;
   }

   public static boolean g(byte[] var0, long[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var1.length;
         return var2 <= 1000000 && var0.length == var2 * 8L;
      } else {
         return false;
      }
   }

   public static Double h(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var4, var6, var8, var10);
      } catch (LinkageError var13) {
         b(var13);
         return null;
      }
   }

   public static int i(double var0, double var2, double var4, int var6, double[] var7, double[] var8, double[] var9, int[] var10, boolean[] var11, double var12) {
      if (a() && c(var7, var8, var9, var10, var11)) {
         try {
            int var14 = b(var0, var2, var4, var6, var7, var8, var9, var10, var11, var12);
            return var14 >= -1 && var14 < var7.length ? var14 : Integer.MIN_VALUE;
         } catch (LinkageError var15) {
            b(var15);
            return Integer.MIN_VALUE;
         } catch (IllegalArgumentException var16) {
            ReportOnce.report("NativeN12ExtrasMemory.nearest", var16);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static int[] j(
      double[] var0, double[] var1, double[] var2, int[] var3, boolean[] var4, double[] var5, double[] var6, double[] var7, int[] var8, double var9
   ) {
      if (a() && d(var0, var1, var2, var3, var4, var5, var6, var7, var8)) {
         try {
            int[] var11 = c(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
            return e(var11, var0.length) ? var11 : null;
         } catch (LinkageError var12) {
            b(var12);
            return null;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("NativeN12ExtrasMemory.answered", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] k(long[] var0, long[] var1) {
      if (a() && f(var0, var1)) {
         try {
            byte[] var2 = d(var0, var1);
            long var3 = 12L + ((long)var0.length + var1.length) * 8L;
            return var2 != null && var2.length == var3 ? var2 : null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12ExtrasMemory.encodeMemory", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean l(byte[] var0, long[] var1) {
      if (a() && g(var0, var1)) {
         try {
            return e(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
            return false;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12ExtrasMemory.decodeLongs", var4);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double m(double var0, double var2, double var4, double var6, double var8, double var10) {
      return a(var0, var2, var4, var6, var8, var10);
   }

   public static int n(double var0, double var2, double var4, int var6, double[] var7, double[] var8, double[] var9, int[] var10, boolean[] var11, double var12) {
      return b(var0, var2, var4, var6, var7, var8, var9, var10, var11, var12);
   }

   public static int[] o(
      double[] var0, double[] var1, double[] var2, int[] var3, boolean[] var4, double[] var5, double[] var6, double[] var7, int[] var8, double var9
   ) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static byte[] p(long[] var0, long[] var1) {
      return d(var0, var1);
   }

   public static boolean q(byte[] var0, long[] var1) {
      return e(var0, var1);
   }

   public static native double a(double var0, double var2, double var4, double var6, double var8, double var10);

   public static native int b(
      double var0, double var2, double var4, int var6, double[] var7, double[] var8, double[] var9, int[] var10, boolean[] var11, double var12
   );

   public static native int[] c(
      double[] var0, double[] var1, double[] var2, int[] var3, boolean[] var4, double[] var5, double[] var6, double[] var7, int[] var8, double var9
   );

   public static native byte[] d(long[] var0, long[] var1);

   public static native boolean e(byte[] var0, long[] var1);

}
