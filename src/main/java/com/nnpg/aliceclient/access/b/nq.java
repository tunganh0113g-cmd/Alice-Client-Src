package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class nq {
   public static final int a = 600;
   public static final int b = 2400;
   public static final int c = 6000;
   public static final int d = 1;
   public static final int e = 128;
   public static final int f = 2;
   public static final int g = 65536;
   public static final int h = 9;
   public static final int i = 12;
   public static final int j = 5;
   public static final int k = 9;
   private static volatile boolean l;
private nq() {
   }

   public static boolean a() {
      return !l && dk.b();
   }

   private static void b(LinkageError var0) {
      l = true;
      ReportOnce.report("NativeN12W2StallPark.linkage", var0);
   }

   public static int c(int var0) {
      if (a()) {
         try {
            return a(var0);
         } catch (LinkageError var2) {
            b(var2);
         }
      }

      return d(var0);
   }

   public static int d(int var0) {
      int var1 = Math.min(Math.max(var0 - 2, 0), 2);
      return Math.min(2400, 600 << var1);
   }

   public static int e(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a()) {
         try {
            return b(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError var7) {
            b(var7);
         }
      }

      return f(var0, var1, var2, var3, var4, var5);
   }

   public static int f(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.abs(var0 - var3);
      int var7 = Math.abs(var1 - var4);
      int var8 = Math.abs(var2 - var5);
      return Math.max(var6, Math.max(var7, var8));
   }

   public static boolean g(long var0, long var2, boolean var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (a()) {
         try {
            return c(var0, var2, var4, var5, var6, var7, var8, var9, var10);
         } catch (LinkageError var12) {
            b(var12);
         }
      }

      return h(var0, var2, var4, var5, var6, var7, var8, var9, var10);
   }

   public static boolean h(long var0, long var2, boolean var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (var2 >= var0) {
         return false;
      }

      if (!var4) {
         return true;
      }

      int var11 = Math.abs(var5 - var8);
      int var12 = Math.abs(var6 - var9);
      int var13 = Math.abs(var7 - var10);
      return Math.max(var11, Math.max(var12, var13)) > 1;
   }

   public static int i(long[] var0, int[] var1, boolean var2, int var3, int var4, int var5, long var6, boolean[] var8) {
      if (var0 != null && var1 != null && var8 != null) {
         int var9 = var0.length;
         if (var1.length != var9 * 3 || var8.length != var9 || var9 > 65536) {
            throw new IllegalArgumentException("array lengths mismatch or exceed MAX_BATCH");
         }

         if (a()) {
            try {
               return d(var0, var1, var2, var3, var4, var5, var6, var8);
            } catch (LinkageError var11) {
               b(var11);
            }
         }

         return j(var0, var1, var2, var3, var4, var5, var6, var8);
      } else {
         throw new IllegalArgumentException("arrays must not be null");
      }
   }

   public static int j(long[] var0, int[] var1, boolean var2, int var3, int var4, int var5, long var6, boolean[] var8) {
      int var9 = 0;
      int var10 = var0.length;

      for (int var11 = 0; var11 < var10; var11++) {
         boolean var12 = h(var0[var11], var6, var2, var1[var11 * 3], var1[var11 * 3 + 1], var1[var11 * 3 + 2], var3, var4, var5);
         var8[var11] = var12;
         if (var12) {
            var9++;
         }
      }

      return var9;
   }

   public static int k(long[] var0) {
      if (var0 != null && var0.length != 0) {
         if (a() && var0.length <= 65536) {
            try {
               return e(var0);
            } catch (LinkageError var2) {
               b(var2);
            }
         }

         return l(var0);
      } else {
         return -1;
      }
   }

   public static int l(long[] var0) {
      if (var0 != null && var0.length != 0) {
         int var1 = -1;
         long var2 = Long.MAX_VALUE;

         for (int var4 = 0; var4 < var0.length; var4++) {
            if (var0[var4] < var2) {
               var2 = var0[var4];
               var1 = var4;
            }
         }

         return var1;
      } else {
         return -1;
      }
   }

   public static long m(long var0, long var2, int var4) {
      if (var4 <= 0) {
         return var0;
      }

      if (a()) {
         try {
            return f(var0, var2, var4);
         } catch (LinkageError var6) {
            b(var6);
         }
      }

      return n(var0, var2, var4);
   }

   public static long n(long var0, long var2, int var4) {
      return var4 <= 0 ? var0 : Math.max(var0, var2 + var4);
   }

   public static boolean o(
      boolean var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      boolean var7,
      boolean var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      long var15,
      long var17
   ) {
      if (a()) {
         try {
            return g(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var17);
         } catch (LinkageError var20) {
            b(var20);
         }
      }

      return p(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var17);
   }

   public static boolean p(
      boolean var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      boolean var7,
      boolean var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      long var15,
      long var17
   ) {
      boolean var19 = var1 == var4 && var2 == var5 && var3 == var6;
      boolean var20 = var9 == var12 && var10 == var13 && var11 == var14;
      return var0 && !var19 && var7 && var8 && var20 && var15 == var17;
   }

   public static boolean q(long[] var0, int[] var1, boolean[] var2, long[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         if (var0.length != 9 || var1.length != 12 || var2.length != 5 || var3.length != 9) {
            throw new IllegalArgumentException("array lengths mismatch");
         }

         if (a()) {
            try {
               return h(var0, var1, var2, var3);
            } catch (LinkageError var5) {
               b(var5);
            }
         }

         return r(var0, var1, var2, var3);
      } else {
         throw new IllegalArgumentException("arrays must not be null");
      }
   }

   public static boolean r(long[] var0, int[] var1, boolean[] var2, long[] var3) {
      long var4 = var0[0];
      int var6 = (int)var0[1];
      long var7 = var0[2];
      long var9 = var0[3];
      int var11 = (int)var0[4];
      long var12 = var0[5];
      long var14 = var0[6];
      int var16 = (int)var0[7];
      long var17 = var0[8];
      boolean var19 = var2[0];
      boolean var20 = var2[1];
      boolean var21 = var2[2];
      boolean var22 = var2[3];
      boolean var23 = var2[4];
      boolean var24 = var19 && var4 - var12 > 6000L;
      if (var24) {
         var19 = false;
         var11 = 0;
         var14 = Long.MIN_VALUE;
      }

      int var25 = var11 + 1;
      boolean var26 = p(
         var20, var1[0], var1[1], var1[2], var1[3], var1[4], var1[5], var21, var22, var1[6], var1[7], var1[8], var1[9], var1[10], var1[11], var7, var9
      );
      int var27 = var26 ? Math.max(var25, 2) : var25;
      int var28 = var27 <= 1 ? Math.max(0, var6) : Math.max(var6, d(var27));
      long var29 = var27 >= 2 ? var4 + var28 : (var19 ? var14 : Long.MIN_VALUE);
      boolean var31 = var26 && var23;
      int var32 = 0;
      int var33 = var16;
      long var34 = var17;
      if (var31) {
         var33 = Math.max(var16, 2);
         var32 = Math.max(var6, d(var33));
         var34 = Math.max(var17, var4 + var32);
      }

      var3[0] = var28;
      var3[1] = var27 >= 2 ? 1L : 0L;
      var3[2] = var31 ? 1L : 0L;
      var3[3] = var32;
      var3[4] = var25;
      var3[5] = var29;
      var3[6] = var33;
      var3[7] = var34;
      var3[8] = var24 ? 1L : 0L;
      return true;
   }

   public static native int a(int var0);

   public static native int b(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native boolean c(long var0, long var2, boolean var4, int var5, int var6, int var7, int var8, int var9, int var10);

   public static native int d(long[] var0, int[] var1, boolean var2, int var3, int var4, int var5, long var6, boolean[] var8);

   public static native int e(long[] var0);

   public static native long f(long var0, long var2, int var4);

   public static native boolean g(
      boolean var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      boolean var7,
      boolean var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      long var15,
      long var17
   );

   public static native boolean h(long[] var0, int[] var1, boolean[] var2, long[] var3);

}
