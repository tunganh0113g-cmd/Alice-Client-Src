package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class nV {
   public static final int a = 4096;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 4;
   public static final int e = 8;
   public static final int f = 16;
   public static final int g = 32;
   private static volatile boolean h;
private nV() {
   }

   public static boolean a() {
      return !h && dk.b();
   }

   private static void b(LinkageError var0) {
      h = true;
      ReportOnce.report("NativeN12PistonFooting.linkage", var0);
   }

   public static long c(int var0, int var1, long var2) {
      if (a() && var2 != Long.MIN_VALUE) {
         try {
            return a(var0, var1, var2);
         } catch (LinkageError var5) {
            b(var5);
            return Long.MIN_VALUE;
         }
      } else {
         return Long.MIN_VALUE;
      }
   }

   public static Boolean d(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var4);
      } catch (LinkageError var6) {
         b(var6);
         return null;
      }
   }

   public static Boolean e(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      }
   }

   public static byte[] f(int[] var0) {
      if (a() && h(var0)) {
         try {
            byte[] var1 = d(var0);
            return i(var1, var0.length) ? var1 : null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12PistonFooting.forbidsSupportBatch", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int g(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      byte var6 = 0;
      if (var0) {
         var6 |= 1;
      }

      if (var1) {
         var6 |= 2;
      }

      if (var2) {
         var6 |= 4;
      }

      if (var3) {
         var6 |= 8;
      }

      if (var4) {
         var6 |= 16;
      }

      if (var5) {
         var6 |= 32;
      }

      return var6;
   }

   public static boolean h(int[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static boolean i(byte[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 4096 && var0.length == var1) {
         for (byte var5 : var0) {
            if (var5 != 0 && var5 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static long j(int var0, int var1, long var2) {
      return a(var0, var1, var2);
   }

   public static boolean k(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return b(var0, var1, var2, var3, var4);
   }

   public static boolean l(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   public static byte[] m(int[] var0) {
      return d(var0);
   }

   public static native long a(int var0, int var1, long var2);

   public static native boolean b(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4);

   public static native boolean c(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5);

   public static native byte[] d(int[] var0);

}
