package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.nio.charset.StandardCharsets;

public final class fI {
   public static final long a = 5000L;
   public static final long b = 5000L;
   public static final long c = 21600000L;
   public static final int d = 4096;
   public static final int e = 65536;
   public static final int f = 65536;
   public static final int g = 1048576;
   public static final int h = 1;
   public static final int i = 2;
   private static volatile boolean j;
private fI() {
   }

   public static boolean a() {
      return !j && dk.b();
   }

   private static void b(LinkageError var0) {
      j = true;
      ReportOnce.report("NativeN12TeamSkips.linkage", var0);
   }

   public static long c(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public static long d(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public static int e(long var0) {
      return (int)(var0 >>> 32);
   }

   public static int f(long var0) {
      return (int)var0;
   }

   public static int g(long var0) {
      return (int)(var0 >>> 32);
   }

   public static int h(long var0) {
      return (int)var0;
   }

   public static boolean i(long[] var0, long[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         return var2 <= 65536 && var1.length == var2;
      } else {
         return false;
      }
   }

   public static boolean j(long[] var0) {
      return var0 != null && (var0.length & 3) == 0 && var0.length >>> 2 <= 65536;
   }

   public static boolean k(int[] var0, int[] var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         int var4 = var1.length;
         if (var3 <= 1048576 && var4 <= 65536 && var2.length == var4) {
            for (int var8 : var0) {
               if (var8 < 0 || var8 > 65535) {
                  return false;
               }

               if (var8 > 127 && Character.isDigit((char)var8)) {
                  return false;
               }
            }

            for (int var9 = 0; var9 < var4; var9++) {
               int var10 = var1[var9];
               int var11 = var2[var9];
               if (var10 < 0 || var11 < 0 || (long)var10 + var11 > var3) {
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

   public static int l(boolean var0, boolean var1, long var2, long var4, long var6) {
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

   public static Boolean m(long var0, long var2, long var4) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2, var4);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      }
   }

   public static byte[] n(long[] var0, long[] var1, long var2) {
      if (a() && i(var0, var1)) {
         try {
            byte[] var4 = c(var0, var1, var2);
            if (var4 != null && var4.length == var0.length) {
               for (byte var8 : var4) {
                  if (var8 != 0 && var8 != 1) {
                     return null;
                  }
               }

               return var4;
            } else {
               return null;
            }
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12TeamSkips.filterRetained", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static long[] o(boolean var0, boolean var1, boolean var2, int var3, long var4, int var6, long var7, long var9, int var11, long var12) {
      if (!a()) {
         return null;
      }

      try {
         long[] var14 = d(var0, var1, var2, var3, var4, var6, var7, var9, var11, var12);
         return var14 != null && (var14.length == 0 || var14.length == 3) ? var14 : null;
      } catch (LinkageError var15) {
         b(var15);
         return null;
      }
   }

   public static Boolean p(boolean var0, boolean var1, boolean var2, long var3, boolean var5, long var6, long var8) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1, var2, var3, var5, var6, var8);
      } catch (LinkageError var11) {
         b(var11);
         return null;
      }
   }

   public static Integer q(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1, var2, var3, var5, var6);
      } catch (LinkageError var9) {
         b(var9);
         return null;
      }
   }

   public static Integer r(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6, boolean var8, long var9, int var11, long var12) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1, var2, var3, var5, var6, var8, var9, var11, var12);
      } catch (LinkageError var15) {
         b(var15);
         return null;
      }
   }

   public static Integer s(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6, boolean var8, long var9, int var11, long var12, long var14) {
      if (!a()) {
         return null;
      }

      try {
         return h(var0, var1, var2, var3, var5, var6, var8, var9, var11, var12, var14);
      } catch (LinkageError var17) {
         b(var17);
         return null;
      }
   }

   public static long[] t(long[] var0, long var1) {
      if (a() && j(var0)) {
         try {
            long[] var3 = i(var0, var1);
            return var3 != null && (var3.length & 3) == 0 && var3.length <= var0.length ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12TeamSkips.mergeRetainedCells", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static String u(long[] var0) {
      if (a() && j(var0)) {
         try {
            byte[] var1 = j(var0);
            return var1 == null ? null : new String(var1, StandardCharsets.UTF_8);
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12TeamSkips.formatRecords", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static long[] v(int[] var0, int[] var1, int[] var2) {
      if (a() && k(var0, var1, var2)) {
         try {
            long[] var3 = k(var0, var1, var2);
            return var3 != null && (var3.length & 3) == 0 && var3.length >>> 2 <= var1.length ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12TeamSkips.parseLines", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int w(boolean var0, boolean var1, long var2, long var4, long var6) {
      return a(var0, var1, var2, var4, var6);
   }

   public static boolean x(long var0, long var2, long var4) {
      return b(var0, var2, var4);
   }

   public static byte[] y(long[] var0, long[] var1, long var2) {
      return c(var0, var1, var2);
   }

   public static long[] z(boolean var0, boolean var1, boolean var2, int var3, long var4, int var6, long var7, long var9, int var11, long var12) {
      return d(var0, var1, var2, var3, var4, var6, var7, var9, var11, var12);
   }

   public static boolean A(boolean var0, boolean var1, boolean var2, long var3, boolean var5, long var6, long var8) {
      return e(var0, var1, var2, var3, var5, var6, var8);
   }

   public static int B(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6) {
      return f(var0, var1, var2, var3, var5, var6);
   }

   public static int C(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6, boolean var8, long var9, int var11, long var12) {
      return g(var0, var1, var2, var3, var5, var6, var8, var9, var11, var12);
   }

   public static int D(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6, boolean var8, long var9, int var11, long var12, long var14) {
      return h(var0, var1, var2, var3, var5, var6, var8, var9, var11, var12, var14);
   }

   public static long[] E(long[] var0, long var1) {
      return i(var0, var1);
   }

   public static byte[] F(long[] var0) {
      return j(var0);
   }

   public static long[] G(int[] var0, int[] var1, int[] var2) {
      return k(var0, var1, var2);
   }

   public static native int a(boolean var0, boolean var1, long var2, long var4, long var6);

   public static native boolean b(long var0, long var2, long var4);

   public static native byte[] c(long[] var0, long[] var1, long var2);

   public static native long[] d(boolean var0, boolean var1, boolean var2, int var3, long var4, int var6, long var7, long var9, int var11, long var12);

   public static native boolean e(boolean var0, boolean var1, boolean var2, long var3, boolean var5, long var6, long var8);

   public static native int f(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6);

   public static native int g(boolean var0, boolean var1, boolean var2, long var3, int var5, long var6, boolean var8, long var9, int var11, long var12);

   public static native int h(
      boolean var0, boolean var1, boolean var2, long var3, int var5, long var6, boolean var8, long var9, int var11, long var12, long var14
   );

   public static native long[] i(long[] var0, long var1);

   public static native byte[] j(long[] var0);

   public static native long[] k(int[] var0, int[] var1, int[] var2);

}
