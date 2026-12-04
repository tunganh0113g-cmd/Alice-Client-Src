package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class bi {
   public static final int a = 9;
   public static final int b = 512;
   public static final int c = 64;
   public static final long d = 200L;
   public static final int e = 60;
   public static final int f = 600;
   public static final double g = 0.12;
   public static final double h = 1.0E-6;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   public static final int l = 3;
   public static final int m = 4;
   public static final int n = 0;
   public static final int o = 1;
   public static final int p = 2;
   private static volatile boolean q;
private bi() {
   }

   public static boolean a() {
      return !q && dk.b();
   }

   private static void b(LinkageError var0) {
      q = true;
      ReportOnce.report("NativeN12BuildRepair.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 <= 4;
   }

   public static boolean d(int var0) {
      return var0 >= -1 && var0 <= 4;
   }

   public static boolean e(int var0, byte[] var1, byte[] var2, byte[] var3, float[] var4) {
      return var0 >= 0
         && var0 < 9
         && var1 != null
         && var1.length == 9
         && var2 != null
         && var2.length == 9
         && var3 != null
         && var3.length == 9
         && var4 != null
         && var4.length == 9;
   }

   public static boolean f(double[] var0) {
      return var0 != null && var0.length % 6 == 0 && var0.length <= 3072;
   }

   public static boolean g(long[] var0, byte[] var1, byte[] var2, byte[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         return var4 <= 64 && var1.length == var4 && var2.length == var4 && var3.length == var4;
      } else {
         return false;
      }
   }

   public static boolean h(int[] var0, int[] var1) {
      return var0 != null && var1 != null && var0.length <= 64 && var1.length == var0.length;
   }

   public static boolean i(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 64 && var0.length <= var1) {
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

   public static int j(int var0, boolean var1, boolean var2, byte[] var3, byte[] var4, byte[] var5, float[] var6) {
      if (!e(var0, var3, var4, var5, var6)) {
         return -1;
      }

      if (a()) {
         try {
            int var7 = a(var0, var1, var2, var3, var4, var5, var6);
            if (var7 >= -1 && var7 < 9) {
               return var7;
            }
         } catch (LinkageError var8) {
            b(var8);
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12BuildRepair.selectToolSlot", var9);
         }
      }

      return t(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean k(int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13, double[] var15) {
      if (a() && f(var15)) {
         try {
            return b(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15);
         } catch (LinkageError var17) {
            b(var17);
         } catch (IllegalArgumentException var18) {
            ReportOnce.report("NativeN12BuildRepair.targetBoxesClearOfPlayer", var18);
         }
      }

      return u(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15);
   }

   public static boolean l(long var0, long var2) {
      if (a()) {
         try {
            return c(var0, var2);
         } catch (LinkageError var5) {
            b(var5);
         }
      }

      return v(var0, var2);
   }

   public static byte[] m(long[] var0, byte[] var1, byte[] var2, byte[] var3, long var4) {
      if (a() && g(var0, var1, var2, var3)) {
         try {
            byte[] var6 = d(var0, var1, var2, var3, var4);
            return var6 != null && var6.length == var0.length ? var6 : null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12BuildRepair.filterUncertainRemovals", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] n(int[] var0, int[] var1, int var2, int var3) {
      if (a() && h(var0, var1)) {
         try {
            int[] var4 = e(var0, var1, var2, var3);
            return i(var4, var0.length) ? var4 : null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12BuildRepair.matchChunkPositions", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean o(int var0) {
      if (a() && c(var0)) {
         try {
            return f(var0);
         } catch (LinkageError var2) {
            b(var2);
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12BuildRepair.removalConfirmedWork", var3);
         }
      }

      return x(var0);
   }

   public static int p(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7) {
      boolean var8 = d(var7) && (!var2 || var3 || c(var7));
      if (a() && var8) {
         try {
            int var9 = g(var0, var1, var2, var3, var4, var5, var6, var7);
            if (var9 >= 0 && var9 <= 2) {
               return var9;
            }
         } catch (LinkageError var10) {
            b(var10);
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12BuildRepair.evaluatePendingStep", var11);
         }
      }

      return y(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static boolean q(float var0, float var1) {
      if (a()) {
         try {
            return h(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         }
      }

      return z(var0, var1);
   }

   public static boolean r(int var0, int var1) {
      if (a()) {
         try {
            return i(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         }
      }

      return A(var0, var1);
   }

   public static boolean s(int var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (a() && var0 >= 0 && var0 <= 5 && var1 >= 0 && var1 <= 5) {
         try {
            return j(var0, var1, var2, var4, var6, var8, var10, var12);
         } catch (LinkageError var15) {
            b(var15);
         } catch (IllegalArgumentException var16) {
            ReportOnce.report("NativeN12BuildRepair.hitMismatch", var16);
         }
      }

      return B(var0, var1, var2, var4, var6, var8, var10, var12);
   }

   public static int t(int var0, boolean var1, boolean var2, byte[] var3, byte[] var4, byte[] var5, float[] var6) {
      if (!e(var0, var3, var4, var5, var6)) {
         return -1;
      }

      int var7 = -1;
      float var8 = -1.0F;
      boolean var9 = false;

      for (int var10 = 0; var10 < 9; var10++) {
         int var11 = (var0 + var10) % 9;
         if (var3[var11] != 0 && var4[var11] == 0) {
            boolean var12 = var1 || !var2 || var5[var11] != 0;
            float var13 = var1 ? 1.0F : var6[var11];
            if (var7 < 0 || var12 && !var9 || var12 == var9 && var13 > var8) {
               var8 = var13;
               var7 = var11;
               var9 = var12;
            }
         }
      }

      return var7;
   }

   public static boolean u(int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13, double[] var15) {
      if (var15 == null) {
         return true;
      }

      double var16 = var5 - 0.12;
      int var18 = var15.length / 6;

      for (int var19 = 0; var19 < var18; var19++) {
         int var20 = var19 * 6;
         double var21 = var15[var20] + var0;
         double var23 = var15[var20 + 1] + var1;
         double var25 = var15[var20 + 2] + var2;
         double var27 = var15[var20 + 3] + var0;
         double var29 = var15[var20 + 4] + var1;
         double var31 = var15[var20 + 5] + var2;
         if (var21 < var9 && var27 > var3 && var23 < var11 && var29 > var16 && var25 < var13 && var31 > var7) {
            return false;
         }
      }

      return true;
   }

   public static boolean v(long var0, long var2) {
      return var2 - var0 >= 200L;
   }

   public static byte[] w(long[] var0, byte[] var1, byte[] var2, byte[] var3, long var4) {
      byte[] var6 = new byte[var0.length];

      for (int var7 = 0; var7 < var0.length; var7++) {
         boolean var8 = var1[var7] != 0 && var2[var7] != 0 && var3[var7] != 0 || v(var0[var7], var4);
         var6[var7] = (byte)(var8 ? 1 : 0);
      }

      return var6;
   }

   public static boolean x(int var0) {
      return var0 == 2 || var0 == 0 || var0 == 4;
   }

   public static int y(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7) {
      boolean var8 = var2 && (var3 ? var4 && var5 && var6 : x(var7));
      if (var8) {
         return 1;
      } else {
         return var0 - var1 >= 60 ? 2 : 0;
      }
   }

   public static boolean z(float var0, float var1) {
      return Float.isFinite(var0) && var0 > var1;
   }

   public static boolean A(int var0, int var1) {
      return var0 - var1 >= 600;
   }

   public static boolean B(int var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (var0 != var1) {
         return true;
      }

      double var14 = var8 - var2;
      double var16 = var10 - var4;
      double var18 = var12 - var6;
      return var14 * var14 + var16 * var16 + var18 * var18 > 1.0E-6;
   }

   public static int C(int var0, boolean var1, boolean var2, byte[] var3, byte[] var4, byte[] var5, float[] var6) {
      return a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean D(int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13, double[] var15) {
      return b(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15);
   }

   public static boolean E(long var0, long var2) {
      return c(var0, var2);
   }

   public static byte[] F(long[] var0, byte[] var1, byte[] var2, byte[] var3, long var4) {
      return d(var0, var1, var2, var3, var4);
   }

   public static int[] G(int[] var0, int[] var1, int var2, int var3) {
      return e(var0, var1, var2, var3);
   }

   public static boolean H(int var0) {
      return f(var0);
   }

   public static int I(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7) {
      return g(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static boolean J(float var0, float var1) {
      return h(var0, var1);
   }

   public static boolean K(int var0, int var1) {
      return i(var0, var1);
   }

   public static boolean L(int var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      return j(var0, var1, var2, var4, var6, var8, var10, var12);
   }

   public static native int a(int var0, boolean var1, boolean var2, byte[] var3, byte[] var4, byte[] var5, float[] var6);

   public static native boolean b(int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13, double[] var15);

   public static native boolean c(long var0, long var2);

   public static native byte[] d(long[] var0, byte[] var1, byte[] var2, byte[] var3, long var4);

   public static native int[] e(int[] var0, int[] var1, int var2, int var3);

   public static native boolean f(int var0);

   public static native int g(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7);

   public static native boolean h(float var0, float var1);

   public static native boolean i(int var0, int var1);

   public static native boolean j(int var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12);

}
