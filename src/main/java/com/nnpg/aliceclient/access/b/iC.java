package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class iC {
   public static final int a = 400;
   public static final int b = 720;
   public static final int c = 230;
   public static final int d = 410;
   public static final int e = 12;
   public static final int f = 40;
   public static final int g = 20;
   public static final int h = 16;
   public static final int i = 30;
   public static final int j = 7;
   public static final int k = 22;
   public static final int l = 24;
   public static final int m = 13;
   public static final int n = 16384;
   public static final int o = 4096;
   public static final int p = 1000000;
   public static final int q = Integer.MIN_VALUE;
   private static volatile boolean r;
private iC() {
   }

   public static boolean a() {
      return !r && dk.b();
   }

   private static void b(LinkageError var0) {
      r = true;
      ReportOnce.report("NativeN12W2SketchScreen.linkage", var0);
   }

   public static int c(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static boolean d(int var0) {
      return var0 >= -1000000 && var0 <= 1000000;
   }

   public static int[] e(int var0, int var1) {
      if (a() && d(var0) && d(var1)) {
         try {
            int[] var2 = a(var0, var1);
            if (var2 != null && var2.length == 4) {
               return var2;
            }

            ReportOnce.report("NativeN12W2SketchScreen.windowBounds", new IllegalStateException("invalid array length"));
         } catch (LinkageError var3) {
            b(var3);
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeN12W2SketchScreen.windowBounds", var4);
         }
      }

      return m(var0, var1);
   }

   public static int[] f(int var0, int var1, int var2, int var3) {
      if (a() && d(var0) && d(var1) && d(var2) && d(var3)) {
         try {
            int[] var4 = b(var0, var1, var2, var3);
            if (var4 != null && var4.length == 10) {
               return var4;
            }

            ReportOnce.report("NativeN12W2SketchScreen.layoutRegions", new IllegalStateException("invalid array length"));
         } catch (LinkageError var5) {
            b(var5);
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeN12W2SketchScreen.layoutRegions", var6);
         }
      }

      return n(var0, var1, var2, var3);
   }

   public static int[] g(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a() && d(var0) && d(var1) && var2 >= 0 && var2 <= 4096 && var3 >= 0 && var3 <= 16384) {
         try {
            int[] var6 = c(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == 6) {
               return var6;
            }

            ReportOnce.report("NativeN12W2SketchScreen.scrollMetrics", new IllegalStateException("invalid array length"));
         } catch (LinkageError var7) {
            b(var7);
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2SketchScreen.scrollMetrics", var8);
         }
      }

      return o(var0, var1, var2, var3, var4, var5);
   }

   public static int[] h(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a() && var0 >= 0 && var0 < 16384 && d(var1) && d(var2) && d(var3) && d(var4)) {
         try {
            int[] var6 = d(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == 4) {
               return var6;
            }

            ReportOnce.report("NativeN12W2SketchScreen.cardBox", new IllegalStateException("invalid array length"));
         } catch (LinkageError var7) {
            b(var7);
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2SketchScreen.cardBox", var8);
         }
      }

      return p(var0, var1, var2, var3, var4, var5);
   }

   public static int[] i(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a() && var0 >= 0 && var0 < 16384 && d(var1) && d(var2) && d(var3) && d(var4)) {
         try {
            int[] var6 = e(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == 3) {
               return var6[0] == 0 ? null : new int[]{var6[1], var6[2]};
            }

            ReportOnce.report("NativeN12W2SketchScreen.cardRowCenter", new IllegalStateException("invalid array length"));
         } catch (LinkageError var7) {
            b(var7);
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2SketchScreen.cardRowCenter", var8);
         }
      }

      return q(var0, var1, var2, var3, var4, var5);
   }

   public static int[] j(int var0, int var1, int var2, int var3) {
      if (a() && var0 >= 0 && var0 <= 2 && d(var1) && d(var2) && d(var3)) {
         try {
            int[] var4 = g(var0, var1, var2, var3);
            if (var4 != null && var4.length == 4) {
               return var4;
            }

            ReportOnce.report("NativeN12W2SketchScreen.headerButton", new IllegalStateException("invalid array length"));
         } catch (LinkageError var5) {
            b(var5);
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeN12W2SketchScreen.headerButton", var6);
         }
      }

      return r(var0, var1, var2, var3);
   }

   public static int[] k(int var0, int var1, int var2) {
      if (a() && d(var0) && d(var1) && d(var2)) {
         try {
            int[] var3 = h(var0, var1, var2);
            if (var3 != null && var3.length == 4) {
               return var3;
            }

            ReportOnce.report("NativeN12W2SketchScreen.headerToggle", new IllegalStateException("invalid array length"));
         } catch (LinkageError var4) {
            b(var4);
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2SketchScreen.headerToggle", var5);
         }
      }

      return s(var0, var1, var2);
   }

   public static int l(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (a() && var4 >= 0 && var4 <= 16384 && d(var5) && d(var6) && d(var7) && d(var8)) {
         try {
            int var10 = i(var0, var2, var4, var5, var6, var7, var8, var9);
            if (var10 != Integer.MIN_VALUE) {
               return var10;
            }

            ReportOnce.report("NativeN12W2SketchScreen.cardIndexAt", new IllegalStateException("rejected"));
         } catch (LinkageError var11) {
            b(var11);
         } catch (RuntimeException var12) {
            ReportOnce.report("NativeN12W2SketchScreen.cardIndexAt", var12);
         }
      }

      return t(var0, var2, var4, var5, var6, var7, var8, var9);
   }

   public static int[] m(int var0, int var1) {
      int var2 = Math.max(0, Math.min(var0 - 8, c(var0 - 40, 400, 720)));
      int var3 = Math.max(0, Math.min(var1 - 8, c(var1 - 64, 230, 410)));
      int var4 = (var0 - var2) / 2;
      int var5 = Math.max(4, (var1 - var3) / 2 - 6);
      return new int[]{var4, var5, var2, var3};
   }

   public static int[] n(int var0, int var1, int var2, int var3) {
      int var4 = var1 + 40 + 4;
      int var5 = var1 + var3 - 12 - 2;
      int var6 = var0 + 12;
      int var7 = var6 + c(var2 * 16 / 100, 88, 122);
      int var8 = var0 + var2 - 12 - 4;
      int var9 = var8 - c(var2 * 35 / 100, 160, 252);
      int var10 = var7 + 14;
      int var11 = var9 - 16;
      int var12 = var4 + 40;
      int var13 = var11 - var10 >= 220 ? 2 : 1;
      return new int[]{var4, var5, var6, var7, var9, var8, var10, var11, var12, var13};
   }

   public static int[] o(int var0, int var1, int var2, int var3, int var4, int var5) {
      byte var6 = 44;
      int var7 = var1 - 12 - 2;
      int var8 = var7 - var6;
      int var9 = var2 * 20 + 16 + 3;
      int var10 = Math.max(0, var9 - var8);
      int var11 = c(var4, 0, var10);
      int[] var12 = n(0, 0, var0, var1);
      int var13 = var12[9];
      int var14 = var6 + 40;
      int var15 = var7 - var14;
      int var16 = var3 <= 0 ? 0 : (var3 + var13 - 1) / var13;
      int var17 = var16 == 0 ? 0 : var16 * 37 - 7 + 4;
      int var18 = Math.max(0, var17 - var15);
      int var19 = c(var5, 0, var18);
      return new int[]{var11, var10, var9, var19, var18, var17};
   }

   public static int[] p(int var0, int var1, int var2, int var3, int var4, int var5) {
      int[] var6 = n(var1, var2, var3, var4);
      int var7 = var6[6];
      int var8 = var6[7];
      int var9 = var6[8];
      int var10 = var6[9];
      int var11 = (var8 - var7 - 7 * (var10 - 1)) / var10;
      int var12 = var0 % var10;
      int var13 = var0 / var10;
      return new int[]{var7 + var12 * (var11 + 7), var9 + var13 * 37 - var5, var11, 30};
   }

   public static int[] q(int var0, int var1, int var2, int var3, int var4, int var5) {
      int[] var6 = p(var0, var1, var2, var3, var4, var5);
      int var7 = var2 + 40 + 4 + 40;
      int var8 = var2 + var4 - 12 - 2;
      return var6[1] >= var7 && var6[1] + var6[3] <= var8 ? new int[]{var6[0] + var6[2] / 2, var6[1] + var6[3] / 2} : null;
   }

   public static int[] r(int var0, int var1, int var2, int var3) {
      int var4 = var1 + var3 - 12 - 4 - 22 - (2 - var0) * 29;
      return new int[]{var4, var2 + 10, 22, 22};
   }

   public static int[] s(int var0, int var1, int var2) {
      int var3 = var0 + var2 - 12 - 4;
      return new int[]{var3 - 10 - 24, var1 + 40 + 4 + 10, 24, 13};
   }

   public static int t(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9) {
      int[] var10 = n(var5, var6, var7, var8);
      if (var4 > 0 && !(var0 < var10[6]) && !(var0 >= var10[7] + 2) && !(var2 < var10[8]) && !(var2 >= var10[1])) {
         int var11 = var10[9];
         int var12 = (var10[7] - var10[6] - 7 * (var11 - 1)) / var11;

         for (int var13 = 0; var13 < var4; var13++) {
            int var14 = var13 % var11;
            int var15 = var13 / var11;
            int var16 = var10[6] + var14 * (var12 + 7);
            int var17 = var10[8] + var15 * 37 - var9;
            if (var0 >= var16 && var0 < var16 + var12 && var2 >= var17 && var2 < var17 + 30) {
               return var13;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static int[] u(int var0, int var1) {
      return a(var0, var1);
   }

   public static int[] v(int var0, int var1, int var2, int var3) {
      return b(var0, var1, var2, var3);
   }

   public static int[] w(int var0, int var1, int var2, int var3, int var4, int var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   public static int[] x(int var0, int var1, int var2, int var3, int var4, int var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   public static int[] y(int var0, int var1, int var2, int var3, int var4, int var5) {
      return e(var0, var1, var2, var3, var4, var5);
   }

   public static int[] z(int var0, int var1, int var2, int var3) {
      return g(var0, var1, var2, var3);
   }

   public static int[] A(int var0, int var1, int var2) {
      return h(var0, var1, var2);
   }

   public static int B(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9) {
      return i(var0, var2, var4, var5, var6, var7, var8, var9);
   }

   private static native int[] a(int var0, int var1);

   private static native int[] b(int var0, int var1, int var2, int var3);

   private static native int[] c(int var0, int var1, int var2, int var3, int var4, int var5);

   private static native int[] d(int var0, int var1, int var2, int var3, int var4, int var5);

   private static native int[] e(int var0, int var1, int var2, int var3, int var4, int var5);

   private static native int[] g(int var0, int var1, int var2, int var3);

   private static native int[] h(int var0, int var1, int var2);

   private static native int i(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9);

}
