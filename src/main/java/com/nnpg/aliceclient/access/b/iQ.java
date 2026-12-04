package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class iQ {
   public static final long a = 2000000000L;
   public static final int b = 4096;
   public static final int c = 1095521074;
   public static final int d = 1095521073;
   public static final int e = 4000000;
   public static final int f = 4096;
   public static final int g = 0;
   public static final int h = 1;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   public static final int l = 3;
   public static final int m = 0;
   public static final int n = 1;
   public static final int o = 2;
   public static final int p = 1;
   public static final int q = 0;
   public static final int r = -1;
   public static final int s = -2;
   private static volatile boolean t;
private iQ() {
   }

   public static boolean a() {
      return !t && dk.b();
   }

   private static void b(LinkageError var0) {
      t = true;
      ReportOnce.report("NativeN12SettledCells.linkage", var0);
   }

   public static boolean c(long[] var0, long[] var1) {
      return var0 != null && var1 != null && var0.length <= 4000000 && var1.length == var0.length;
   }

   public static boolean d(long[] var0, int[] var1) {
      return var0 != null && var1 != null && var0.length <= 4000000 && var1.length == var0.length;
   }

   public static boolean e(byte[] var0, long[] var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var1.length;
         return var3 <= 4000000 && var2.length == var3 && var0.length == var3 * 12L;
      } else {
         return false;
      }
   }

   public static int f(boolean var0, int var1, boolean var2, int var3, int var4) {
      if (!a()) {
         return -1;
      }

      try {
         int var5 = a(var0, var1, var2, var3, var4);
         return var5 != 0 && var5 != 1 ? -1 : var5;
      } catch (LinkageError var6) {
         b(var6);
         return -1;
      }
   }

   public static int g(boolean var0, int var1, int var2, boolean var3, boolean var4, int var5, boolean var6) {
      if (!a()) {
         return -1;
      }

      try {
         int var7 = b(var0, var1, var2, var3, var4, var5, var6);
         return var7 >= 0 && var7 <= 3 ? var7 : -1;
      } catch (LinkageError var8) {
         b(var8);
         return -1;
      }
   }

   public static int h(boolean var0, int var1, boolean var2, int var3, int var4) {
      if (!a()) {
         return -1;
      }

      try {
         int var5 = c(var0, var1, var2, var3, var4);
         return var5 >= 0 && var5 <= 2 ? var5 : -1;
      } catch (LinkageError var6) {
         b(var6);
         return -1;
      }
   }

   public static int[] i(long[] var0, long[] var1, long var2) {
      if (a() && c(var0, var1)) {
         try {
            int[] var4 = d(var0, var1, var2);
            if (var4 != null && var4.length <= var0.length) {
               int var5 = -1;

               for (int var9 : var4) {
                  if (var9 <= var5 || var9 >= var0.length) {
                     return null;
                  }

                  var5 = var9;
               }

               return var4;
            } else {
               return null;
            }
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12SettledCells.filterDueCandidates", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int j(int var0, int var1) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var2 = e(var0, var1);
         return var2 >= -2 && var2 <= 1 ? var2 : Integer.MIN_VALUE;
      } catch (LinkageError var3) {
         b(var3);
         return Integer.MIN_VALUE;
      }
   }

   public static byte[] k(long[] var0, int[] var1) {
      if (a() && d(var0, var1)) {
         try {
            byte[] var2 = f(var0, var1);
            long var3 = 8L + var0.length * 12L;
            return var2 != null && var2.length == var3 ? var2 : null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12SettledCells.encodeEntries", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean l(byte[] var0, long[] var1, int[] var2) {
      if (a() && e(var0, var1, var2)) {
         try {
            return g(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return false;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12SettledCells.decodeEntries", var5);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int m(boolean var0, int var1, boolean var2, int var3, int var4) {
      return a(var0, var1, var2, var3, var4);
   }

   public static int n(boolean var0, int var1, int var2, boolean var3, boolean var4, int var5, boolean var6) {
      return b(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int o(boolean var0, int var1, boolean var2, int var3, int var4) {
      return c(var0, var1, var2, var3, var4);
   }

   public static int[] p(long[] var0, long[] var1, long var2) {
      return d(var0, var1, var2);
   }

   public static int q(int var0, int var1) {
      return e(var0, var1);
   }

   public static byte[] r(long[] var0, int[] var1) {
      return f(var0, var1);
   }

   public static boolean s(byte[] var0, long[] var1, int[] var2) {
      return g(var0, var1, var2);
   }

   public static native int a(boolean var0, int var1, boolean var2, int var3, int var4);

   public static native int b(boolean var0, int var1, int var2, boolean var3, boolean var4, int var5, boolean var6);

   public static native int c(boolean var0, int var1, boolean var2, int var3, int var4);

   public static native int[] d(long[] var0, long[] var1, long var2);

   public static native int e(int var0, int var1);

   public static native byte[] f(long[] var0, int[] var1);

   public static native boolean g(byte[] var0, long[] var1, int[] var2);

}
