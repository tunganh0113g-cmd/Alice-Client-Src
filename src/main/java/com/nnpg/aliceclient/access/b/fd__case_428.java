package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class fd {
   public static final long a = 10000L;
   public static final long b = 10000L;
   public static final long c = 21600000L;
   public static final int d = 1095521347;
   public static final int e = 2000000;
   public static final int f = 8;
   public static final int g = 16000008;
   public static final int h = 4096;
   public static final int i = 1;
   public static final int j = 2;
   public static final int k = 0;
   public static final int l = 1;
   public static final int m = 2;
   public static final int n = 3;
   public static final int o = 0;
   public static final int p = -1;
   public static final int q = -2;
   public static final int r = -3;
   public static final int s = -4;
   private static volatile boolean t;
private fd() {
   }

   public static boolean a() {
      return !t && dk.b();
   }

   private static void b(LinkageError var0) {
      t = true;
      ReportOnce.report("NativeN12TeamCompletion.linkage", var0);
   }

   public static boolean c(long[] var0) {
      return var0 != null && var0.length <= 2000000;
   }

   public static boolean d(byte[] var0) {
      return var0 != null && var0.length <= 16000008;
   }

   public static boolean e(byte[] var0, long[] var1, byte[] var2, long[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         if (var4 <= 4096 && var1.length == var4 && var2.length == var4 && var3.length == var4) {
            for (int var5 = 0; var5 < var4; var5++) {
               byte var6 = var0[var5];
               byte var7 = var2[var5];
               if (var6 != 0 && var6 != 1 || var7 != 0 && var7 != 1) {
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

   public static int f(boolean var0, boolean var1, long var2, long var4, long var6) {
      if (!a()) {
         return -1;
      }

      try {
         int var8 = a(var0, var1, var2, var4, var6);
         return (var8 & -4) == 0 ? var8 : -1;
      } catch (LinkageError var9) {
         b(var9);
         return -1;
      }
   }

   public static Boolean g(boolean var0, boolean var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      }
   }

   public static byte[] h(byte[] var0, long[] var1, byte[] var2, long[] var3, long var4) {
      if (a() && e(var0, var1, var2, var3)) {
         try {
            byte[] var6 = c(var0, var1, var2, var3, var4);
            if (var6 != null && var6.length == var0.length) {
               for (byte var10 : var6) {
                  if (var10 < 0 || var10 > 3) {
                     return null;
                  }
               }

               return var6;
            } else {
               return null;
            }
         } catch (LinkageError var11) {
            b(var11);
            return null;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("NativeN12TeamCompletion.evaluateFiles", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] i(long[] var0) {
      if (a() && c(var0)) {
         try {
            byte[] var1 = d(var0);
            int var2 = 8 + var0.length * 8;
            return var1 != null && var1.length == var2 ? var1 : null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12TeamCompletion.encodePayload", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int j(byte[] var0) {
      if (a() && d(var0)) {
         try {
            return e(var0);
         } catch (LinkageError var2) {
            b(var2);
            return Integer.MIN_VALUE;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12TeamCompletion.inspectPayload", var3);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static long[] k(byte[] var0) {
      if (a() && d(var0)) {
         try {
            return f(var0);
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12TeamCompletion.decodePayload", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int l(boolean var0, boolean var1, long var2, long var4, long var6) {
      return a(var0, var1, var2, var4, var6);
   }

   public static boolean m(boolean var0, boolean var1, int var2) {
      return b(var0, var1, var2);
   }

   public static byte[] n(byte[] var0, long[] var1, byte[] var2, long[] var3, long var4) {
      return c(var0, var1, var2, var3, var4);
   }

   public static byte[] o(long[] var0) {
      return d(var0);
   }

   public static int p(byte[] var0) {
      return e(var0);
   }

   public static long[] q(byte[] var0) {
      return f(var0);
   }

   public static native int a(boolean var0, boolean var1, long var2, long var4, long var6);

   public static native boolean b(boolean var0, boolean var1, int var2);

   public static native byte[] c(byte[] var0, long[] var1, byte[] var2, long[] var3, long var4);

   public static native byte[] d(long[] var0);

   public static native int e(byte[] var0);

   public static native long[] f(byte[] var0);

}
