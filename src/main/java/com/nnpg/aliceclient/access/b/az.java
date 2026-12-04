package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class az {
   public static final int a = 7;
   public static final int b = 5;
   public static final int c = 65536;
private az() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int var0, int var1, int var2, int var3, int var4) {
      return var0 > 0 && var1 > var0 && var2 > var1 && var3 > var2 && var4 > 0;
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 < 5;
   }

   public static boolean d(long[] var0) {
      if (var0 == null || var0.length != 7) {
         return false;
      } else if (var0[0] < -2147483648L || var0[0] > 2147483647L) {
         return false;
      } else if (var0[3] != 0L && var0[3] != 1L) {
         return false;
      } else {
         return var0[4] < 0L || var0[4] >= 5L ? false : var0[5] >= -2147483648L && var0[5] <= 2147483647L;
      }
   }

   public static boolean e(long[] var0, int var1, int var2, int var3, int var4, int var5, long[] var6, long[] var7, boolean[] var8) {
      if (!b(var1, var2, var3, var4, var5)) {
         return false;
      } else if (!d(var0)) {
         return false;
      } else if (var6 != null && var7 != null && var8 != null) {
         int var9 = var6.length;
         return var9 <= 65536 && var7.length == var9 && var8.length == var9;
      } else {
         return false;
      }
   }

   public static Boolean f(int var0, int var1, int var2, int var3, int var4) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2, var3, var4);
      } catch (LinkageError | IllegalArgumentException var6) {
         ReportOnce.report("ProgressSupervisor.validThresholds native", var6);
         return null;
      }
   }

   public static int g(long[] var0, int var1, int var2, int var3, int var4, int var5, long var6, long var8, boolean var10) {
      if (a() && b(var1, var2, var3, var4, var5) && d(var0)) {
         try {
            int var11 = b(var0, var1, var2, var3, var4, var5, var6, var8, var10);
            return c(var11) && d(var0) ? var11 : -1;
         } catch (LinkageError | IllegalArgumentException var12) {
            ReportOnce.report("ProgressSupervisor.observe native", var12);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] h(long[] var0, int var1, int var2, int var3, int var4, int var5, long[] var6, long[] var7, boolean[] var8) {
      if (a() && e(var0, var1, var2, var3, var4, var5, var6, var7, var8)) {
         try {
            int[] var9 = c(var0, var1, var2, var3, var4, var5, var6, var7, var8);
            if (var9 != null && var9.length == var6.length && d(var0)) {
               for (int var13 : var9) {
                  if (!c(var13)) {
                     return null;
                  }
               }

               return var9;
            } else {
               return null;
            }
         } catch (LinkageError | IllegalArgumentException var14) {
            ReportOnce.report("ProgressSupervisor.observeBatch native", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean i(int var0, int var1, int var2, int var3, int var4) {
      return a(var0, var1, var2, var3, var4);
   }

   public static int j(long[] var0, int var1, int var2, int var3, int var4, int var5, long var6, long var8, boolean var10) {
      return b(var0, var1, var2, var3, var4, var5, var6, var8, var10);
   }

   public static int[] k(long[] var0, int var1, int var2, int var3, int var4, int var5, long[] var6, long[] var7, boolean[] var8) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static native boolean a(int var0, int var1, int var2, int var3, int var4);

   public static native int b(long[] var0, int var1, int var2, int var3, int var4, int var5, long var6, long var8, boolean var10);

   public static native int[] c(long[] var0, int var1, int var2, int var3, int var4, int var5, long[] var6, long[] var7, boolean[] var8);

}
