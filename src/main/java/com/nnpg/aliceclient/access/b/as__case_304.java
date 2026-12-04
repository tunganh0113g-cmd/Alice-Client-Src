package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class as {
   public static final int a = 8192;
   public static final long b = 30000000000L;
   public static final int c = 4096;
   public static final int d = 0;
   public static final int e = 1;
   public static final int f = 2;
   public static final int g = 3;
   public static final int h = 4;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   public static final int l = 3;
   public static final int m = 4;
   public static final int n = 0;
   public static final int o = 1;
   public static final int p = 2;
   public static final int q = 3;
   public static final int r = 4;
   public static final int s = 1;
   public static final int t = 1;
   public static final int u = 7;
   public static final int v = 4;
   public static final int w = 7;
   public static final int x = 128;
   public static final int y = 256;
   public static final int z = 512;
   public static final int A = 1024;
   public static final int B = 11;
   public static final int C = 7;
   public static final int D = 16384;
   public static final int E = 15;
   public static final int F = 7;
   public static final int G = 262144;
   public static final int H = 524288;
   public static final int I = 1048576;
   public static final int J = 2097152;
   public static final int K = 4194304;
   public static final int L = 8388608;
   public static final int M = 16777215;
   public static final int N = 0;
   public static final int O = 1;
   public static final int P = 2;
   public static final int Q = 3;
   public static final int R = 4;
   public static final int S = 5;
   public static final int T = 6;
   public static final int U = 7;
   public static final int V = 0;
   public static final int W = 1;
   public static final int X = 2;
   private static volatile boolean Y;
private as() {
   }

   public static boolean a() {
      return !Y && dk.b();
   }

   private static void b(LinkageError var0) {
      Y = true;
      ReportOnce.report("NativeN12PlaceOnce.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 <= 4;
   }

   public static boolean d(int var0) {
      return var0 >= 0 && var0 <= 4;
   }

   public static boolean e(int var0) {
      return var0 >= -1 && var0 <= 4;
   }

   public static boolean f(int var0) {
      return var0 >= 0 && var0 <= 4;
   }

   public static boolean g(int var0) {
      if ((var0 & 0xFF000000) != 0) {
         return false;
      }

      int var1 = var0 >>> 1 & 7;
      int var2 = var0 >>> 4 & 7;
      int var3 = var0 >>> 11 & 7;
      int var4 = var0 >>> 15 & 7;
      return c(var1) && d(var2) && var3 >= 0 && var3 <= 5 && f(var4);
   }

   public static boolean h(int[] var0, float[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         if (var2 <= 8192 && var1.length == var2) {
            for (int var6 : var0) {
               if (!g(var6)) {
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

   public static boolean i(long[] var0) {
      return var0 != null && var0.length <= 8192;
   }

   public static int j(
      boolean var0,
      int var1,
      int var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      int var7,
      boolean var8,
      int var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15
   ) {
      int var16 = 0;
      if (var0) {
         var16 |= 1;
      }

      var16 |= (var1 & 7) << 1;
      var16 |= (var2 & 7) << 4;
      if (var3) {
         var16 |= 128;
      }

      if (var4) {
         var16 |= 256;
      }

      if (var5) {
         var16 |= 512;
      }

      if (var6) {
         var16 |= 1024;
      }

      var16 |= (var7 + 1 & 7) << 11;
      if (var8) {
         var16 |= 16384;
      }

      var16 |= (var9 & 7) << 15;
      if (var10) {
         var16 |= 262144;
      }

      if (var11) {
         var16 |= 524288;
      }

      if (var12) {
         var16 |= 1048576;
      }

      if (var13) {
         var16 |= 2097152;
      }

      if (var14) {
         var16 |= 4194304;
      }

      if (var15) {
         var16 |= 8388608;
      }

      return var16;
   }

   public static boolean k(int var0) {
      if (a() && c(var0)) {
         try {
            return a(var0);
         } catch (LinkageError var2) {
            b(var2);
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12PlaceOnce.isFluidSource", var3);
         }
      }

      return w(var0);
   }

   public static boolean l(boolean var0, boolean var1, boolean var2) {
      if (a()) {
         try {
            return b(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
         }
      }

      return x(var0, var1, var2);
   }

   public static boolean m(boolean var0, boolean var1, int var2, int var3) {
      if (a() && c(var2) && e(var3)) {
         try {
            return c(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12PlaceOnce.isRealMatch", var6);
         }
      }

      return y(var0, var1, var2, var3);
   }

   public static boolean n(boolean var0, int var1, boolean var2, float var3, boolean var4) {
      if (a() && f(var1)) {
         try {
            return d(var0, var1, var2, var3, var4);
         } catch (LinkageError var6) {
            b(var6);
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12PlaceOnce.isImmovable", var7);
         }
      }

      return z(var0, var1, var2, var3, var4);
   }

   public static boolean o(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (a()) {
         try {
            return e(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         }
      }

      return A(var0, var1, var2, var3);
   }

   public static int p(int var0, float var1) {
      if (a() && g(var0)) {
         try {
            int var2 = f(var0, var1);
            if (var2 >= 0 && var2 <= 7) {
               return var2;
            }
         } catch (LinkageError var3) {
            b(var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12PlaceOnce.evaluateApplyStep", var4);
         }
      }

      return B(var0, var1);
   }

   public static int[] q(int[] var0, float[] var1) {
      if (!h(var0, var1)) {
         return null;
      }

      if (a()) {
         try {
            int[] var2 = g(var0, var1);
            if (var2 != null && var2.length == var0.length) {
               return var2;
            }
         } catch (LinkageError var3) {
            b(var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12PlaceOnce.evaluateApplyBatch", var4);
         }
      }

      return C(var0, var1);
   }

   public static int[] r(int var0, int var1, int var2) {
      if (a()) {
         try {
            int[] var3 = h(var0, var1, var2);
            if (var3 != null && var3.length == 15) {
               return var3;
            }
         } catch (LinkageError var4) {
            b(var4);
         }
      }

      return D(var0, var1, var2);
   }

   public static boolean s(int var0, boolean var1, boolean var2, boolean var3, boolean var4, int var5) {
      if (a() && c(var0) && e(var5)) {
         try {
            return i(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError var7) {
            b(var7);
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12PlaceOnce.isNeighbourFluidPending", var8);
         }
      }

      return E(var0, var1, var2, var3, var4, var5);
   }

   public static int t(boolean var0, long var1, long var3, int var5) {
      if (a() && var5 >= 0) {
         try {
            int var6 = j(var0, var1, var3, var5);
            if (var6 >= 0 && var6 <= 2) {
               return var6;
            }
         } catch (LinkageError var7) {
            b(var7);
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12PlaceOnce.decideHolderForget", var8);
         }
      }

      return F(var0, var1, var3, var5);
   }

   public static int[] u(long[] var0, long var1) {
      if (a() && i(var0)) {
         try {
            int[] var3 = k(var0, var1);
            return v(var3, var0.length) ? var3 : null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12PlaceOnce.filterExpiredHolderIndices", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean v(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 8192 && var0.length <= var1) {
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

   public static boolean w(int var0) {
      return var0 == 2 || var0 == 1;
   }

   public static boolean x(boolean var0, boolean var1, boolean var2) {
      return var0 && var1 && !var2;
   }

   public static boolean y(boolean var0, boolean var1, int var2, int var3) {
      return var0 && var1 && !w(var2) && var3 == 0;
   }

   public static boolean z(boolean var0, int var1, boolean var2, float var3, boolean var4) {
      return var0 && var1 != 1 ? var2 || var3 < 0.0F || var1 == 2 || var4 : false;
   }

   public static boolean A(boolean var0, boolean var1, boolean var2, boolean var3) {
      return var0 && var1 && !var2 && var3;
   }

   public static int B(int var0, float var1) {
      if ((var0 & 1) != 0) {
         return 0;
      }

      int var2 = var0 >>> 1 & 7;
      boolean var3 = (var0 & 512) != 0;
      if (w(var2)) {
         return var3 ? 1 : 0;
      }

      int var4 = var0 >>> 4 & 7;
      boolean var5 = (var0 & 128) != 0;
      boolean var6 = (var0 & 1024) != 0;
      int var7 = (var0 >>> 11 & 7) - 1;
      if (var4 == 0) {
         return var5 && y(true, var6, var2, var7) ? 2 : 0;
      }

      boolean var8 = (var0 & 256) != 0;
      boolean var9 = (var0 & 2097152) != 0;
      boolean var10 = (var0 & 4194304) != 0;
      boolean var11 = x(var6, var9, var10);
      if (!var8 && var3) {
         boolean var12 = (var0 & 16384) != 0;
         int var13 = var0 >>> 15 & 7;
         boolean var14 = (var0 & 262144) != 0;
         boolean var15 = (var0 & 524288) != 0;
         if (z(var12, var13, var14, var1, var15)) {
            return 3;
         }

         boolean var16 = (var0 & 1048576) != 0;
         boolean var17 = (var0 & 8388608) != 0;
         if (A(var6, var16, var10, var17)) {
            return var11 ? 7 : 4;
         }
      }

      return var11 ? 6 : 5;
   }

   public static int[] C(int[] var0, float[] var1) {
      if (!h(var0, var1)) {
         return null;
      }

      int[] var2 = new int[var0.length];

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2[var3] = B(var0[var3], var1[var3]);
      }

      return var2;
   }

   public static int[] D(int var0, int var1, int var2) {
      return new int[]{var0, var1 + 1, var2, var0, var1, var2 - 1, var0, var1, var2 + 1, var0 - 1, var1, var2, var0 + 1, var1, var2};
   }

   public static boolean E(int var0, boolean var1, boolean var2, boolean var3, boolean var4, int var5) {
      if (!var1) {
         return false;
      }

      return switch (var0) {
         case 0 -> false;
         case 1 -> !var2;
         case 2 -> !var3;
         case 3 -> var5 != 0 || !var4;
         case 4 -> var5 != 0;
         default -> false;
      };
   }

   public static int F(boolean var0, long var1, long var3, int var5) {
      if (var0 && var3 - var1 < 30000000000L) {
         return 0;
      } else {
         return var5 < 4096 ? 1 : 2;
      }
   }

   public static boolean G(int var0) {
      return a(var0);
   }

   public static boolean H(boolean var0, boolean var1, boolean var2) {
      return b(var0, var1, var2);
   }

   public static boolean I(boolean var0, boolean var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static boolean J(boolean var0, int var1, boolean var2, float var3, boolean var4) {
      return d(var0, var1, var2, var3, var4);
   }

   public static boolean K(boolean var0, boolean var1, boolean var2, boolean var3) {
      return e(var0, var1, var2, var3);
   }

   public static int L(int var0, float var1) {
      return f(var0, var1);
   }

   public static int[] M(int[] var0, float[] var1) {
      return g(var0, var1);
   }

   public static int[] N(int var0, int var1, int var2) {
      return h(var0, var1, var2);
   }

   public static boolean O(int var0, boolean var1, boolean var2, boolean var3, boolean var4, int var5) {
      return i(var0, var1, var2, var3, var4, var5);
   }

   public static int P(boolean var0, long var1, long var3, int var5) {
      return j(var0, var1, var3, var5);
   }

   public static int[] Q(long[] var0, long var1) {
      return k(var0, var1);
   }

   public static native boolean a(int var0);

   public static native boolean b(boolean var0, boolean var1, boolean var2);

   public static native boolean c(boolean var0, boolean var1, int var2, int var3);

   public static native boolean d(boolean var0, int var1, boolean var2, float var3, boolean var4);

   public static native boolean e(boolean var0, boolean var1, boolean var2, boolean var3);

   public static native int f(int var0, float var1);

   public static native int[] g(int[] var0, float[] var1);

   public static native int[] h(int var0, int var1, int var2);

   public static native boolean i(int var0, boolean var1, boolean var2, boolean var3, boolean var4, int var5);

   public static native int j(boolean var0, long var1, long var3, int var5);

   public static native int[] k(long[] var0, long var1);

}
