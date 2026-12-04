package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class dM {
   public static final int a = 4096;
   public static final int b = 4096;
private dM() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(byte[] var0, byte[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         if (var2 <= 4096 && var1.length == var2) {
            for (int var3 = 0; var3 < var2; var3++) {
               byte var4 = var0[var3];
               byte var5 = var1[var3];
               if (var4 != 0 && var4 != 1 || var5 != 0 && var5 != 1) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length == 5 ? (var0[0] == 0 || var0[0] == 1) && (var0[4] == 0 || var0[4] == 1) : false;
   }

   public static boolean d(long[] var0, int[] var1, long[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         int var5 = var2.length;
         return var4 <= 4096 && var1.length == var4 && var5 <= 4096 && var3.length == var5;
      } else {
         return false;
      }
   }

   public static boolean e(long[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         return var2 <= 4096 && var1.length == var2;
      } else {
         return false;
      }
   }

   public static int f(int var0, boolean var1, byte[] var2, byte[] var3) {
      if (a() && b(var2, var3)) {
         try {
            int var4 = a(var0, var1, var2, var3);
            return var4 != -1 && (var4 < Math.max(0, var0) || var4 >= var2.length) ? Integer.MIN_VALUE : var4;
         } catch (LinkageError | IllegalArgumentException var5) {
            ReportOnce.report("WaterExit.exitIndex native", var5);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static int[] g(int var0, int var1, long var2, boolean var4, long var5, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         int[] var9 = b(var0, var1, var2, var4, var5, var7, var8);
         if (var9 != null && var9.length == 6) {
            return (var9[0] == 0 || var9[0] == 1) && (var9[5] == 0 || var9[5] == 1) ? var9 : null;
         } else {
            return null;
         }
      } catch (LinkageError | IllegalArgumentException var10) {
         ReportOnce.report("WaterExit.tickStep native", var10);
         return null;
      }
   }

   public static long[] h(long var0, int var2, long[] var3, int[] var4, long[] var5, int[] var6) {
      if (a() && d(var3, var4, var5, var6)) {
         try {
            long[] var7 = c(var0, var2, var3, var4, var5, var6);
            return !i(var7, var3.length + 1, var5.length + 1) ? null : var7;
         } catch (LinkageError | IllegalArgumentException var8) {
            ReportOnce.report("WaterExit.failStep native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean i(long[] var0, int var1, int var2) {
      if (var0 != null && var0.length >= 4) {
         long var3 = var0[0];
         long var5 = var0[1];
         long var7 = var0[2];
         long var9 = var0[3];
         if (var3 != (int)var3) {
            return false;
         } else if (var5 != 0L && var5 != 1L) {
            return false;
         } else if (var7 >= 0L && var7 <= var1 && var9 >= 0L && var9 <= var2) {
            long var11 = 4L + var7 * 2L + var9 * 2L;
            return var0.length == var11;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int[] j(long[] var0, int[] var1, int var2) {
      if (a() && e(var0, var1)) {
         try {
            int[] var3 = d(var0, var1, var2);
            return !k(var3, var0.length) ? null : var3;
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("WaterExit.pruneAbandoned native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean k(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 4096 && var0.length <= var1) {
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

   public static int l(int var0, boolean var1, byte[] var2, byte[] var3) {
      return a(var0, var1, var2, var3);
   }

   public static int[] m(int var0, int var1, long var2, boolean var4, long var5, int var7, int var8) {
      return b(var0, var1, var2, var4, var5, var7, var8);
   }

   public static long[] n(long var0, int var2, long[] var3, int[] var4, long[] var5, int[] var6) {
      return c(var0, var2, var3, var4, var5, var6);
   }

   public static int[] o(long[] var0, int[] var1, int var2) {
      return d(var0, var1, var2);
   }

   public static native int a(int var0, boolean var1, byte[] var2, byte[] var3);

   public static native int[] b(int var0, int var1, long var2, boolean var4, long var5, int var7, int var8);

   public static native long[] c(long var0, int var2, long[] var3, int[] var4, long[] var5, int[] var6);

   public static native int[] d(long[] var0, int[] var1, int var2);

}
