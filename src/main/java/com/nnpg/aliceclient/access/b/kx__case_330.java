package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class kx {
   public static final int a = 440;
   public static final int b = 620;
   public static final int c = 250;
   public static final int d = 380;
   public static final int e = 11;
   public static final int f = 40;
   public static final int g = 10;
   public static final int h = 28;
   public static final int i = 32;
   public static final int j = 7;
   public static final int k = 9;
   public static final int l = 27;
   public static final int m = 39;
   public static final int n = 6;
   public static final int o = 10;
   public static final int p = 24;
   public static final int q = 14;
   public static final float r = 0.15F;
   public static final int s = 20;
   public static final int t = 4096;
   public static final int u = 1024;
   private static volatile boolean v;
private kx() {
   }

   public static boolean a() {
      return !v && dk.b();
   }

   private static void b(LinkageError var0) {
      v = true;
      ReportOnce.report("NativeN12W2FrostScreen.linkage", var0);
   }

   public static int c(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static int[] d(int var0, int var1) {
      if (!a()) {
         return e(var0, var1);
      }

      try {
         int[] var2 = a(var0, var1);
         if (var2 != null && var2.length == 11) {
            return var2;
         }
      } catch (LinkageError var3) {
         b(var3);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2FrostScreen.computeWindowGeometry", var4);
      }

      return e(var0, var1);
   }

   public static int[] e(int var0, int var1) {
      byte var2 = 50;
      int var3 = Math.max(0, Math.min(var0 - 8 - var2, c(var0 - 60 - var2, 440, 620)));
      int var4 = Math.max(0, Math.min(var1 - 8, c(var1 - 70, 250, 380)));
      int var5 = (var0 - var3 - var2) / 2 + var2;
      int var6 = Math.max(4, (var1 - var4) / 2 - 8);
      int var7 = var5 + 11;
      int var8 = var5 + var3 - 11 - 4;
      int var9 = var6 + 11 + 27 + 12;
      int var10 = var9 + 20 + 8;
      int var11 = var6 + var4 - 11;
      int var12 = var8 - var7 >= 300 ? 2 : 1;
      int var13 = (var8 - var7 - 6 * (var12 - 1)) / var12;
      return new int[]{var5, var6, var3, var4, var7, var8, var9, var10, var11, var12, var13};
   }

   public static int[] f(int var0, int var1, int var2, int var3) {
      if (a() && var3 >= 0 && var3 <= 1024) {
         try {
            int[] var4 = b(var0, var1, var2, var3);
            if (var4 != null && var4.length == 12 + 4 * var3) {
               return var4;
            }
         } catch (LinkageError var5) {
            b(var5);
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2FrostScreen.computeDockGeometry", var6);
         }

         return g(var0, var1, var2, var3);
      } else {
         return g(var0, var1, var2, var3);
      }
   }

   public static int[] g(int var0, int var1, int var2, int var3) {
      if (var3 < 0) {
         throw new IllegalArgumentException("negative pageCount");
      }

      int var4 = var3 + 1;
      int var5 = var2 - 14 - 18;
      int var6 = c(var5 / Math.max(1, var4), 18, 32);
      int var7 = Math.min(28, var6 - 2);
      int var8 = 14 + var4 * var6 + 18;
      int var9 = Math.min(var8, var2);
      int var10 = var0 - 10 - 40;
      int var11 = var1 + (var2 - var9) / 2;
      int var12 = var10 + (40 - var7) / 2;
      int var13 = var11 + 7 + (var6 - var7) / 2;
      int var14 = var3 - 2;
      int var15 = var11 + 7 + var6 + 4;
      int var16 = var15 + 9 + var14 * var6;
      int[] var17 = new int[12 + 4 * var3];
      var17[0] = var10;
      var17[1] = var11;
      var17[2] = 40;
      var17[3] = var9;
      var17[4] = var12;
      var17[5] = var13;
      var17[6] = var7;
      var17[7] = var7;
      var17[8] = var15;
      var17[9] = var16;
      var17[10] = var6;
      var17[11] = var7;
      int var18 = var10 + (40 - var7) / 2;

      for (int var19 = 0; var19 < var3; var19++) {
         int var20 = var11 + 7 + var6 + 9 + var19 * var6;
         if (var19 >= var14) {
            var20 += 9;
         }

         int var21 = var20 + (var6 - var7) / 2;
         int var22 = 12 + 4 * var19;
         var17[var22] = var18;
         var17[var22 + 1] = var21;
         var17[var22 + 2] = var7;
         var17[var22 + 3] = var7;
      }

      return var17;
   }

   public static int h(double var0, double var2, int var4, int var5, int var6, int var7) {
      if (a() && var7 >= 0 && var7 <= 1024) {
         try {
            return c(var0, var2, var4, var5, var6, var7);
         } catch (LinkageError var9) {
            b(var9);
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2FrostScreen.dockIndexAt", var10);
         }

         return i(var0, var2, var4, var5, var6, var7);
      } else {
         return i(var0, var2, var4, var5, var6, var7);
      }
   }

   public static int i(double var0, double var2, int var4, int var5, int var6, int var7) {
      int[] var8 = g(var4, var5, var6, var7);

      for (int var9 = 0; var9 < var7; var9++) {
         int var10 = 12 + 4 * var9;
         int var11 = var8[var10];
         int var12 = var8[var10 + 1];
         int var13 = var8[var10 + 2];
         int var14 = var8[var10 + 3];
         if (var0 >= var11 && var0 < var11 + var13 && var2 >= var12 && var2 < var12 + var14) {
            return var9;
         }
      }

      return -1;
   }

   public static int[] j(int var0, int var1, int var2, int var3, int[] var4, int var5, boolean var6, int var7) {
      if (a() && var4 != null && var4.length <= 4096) {
         try {
            int[] var8 = d(var0, var1, var2, var3, var4, var5, var6, var7);
            if (var8 != null && var8.length == 2 + 4 * var4.length) {
               return var8;
            }
         } catch (LinkageError var9) {
            b(var9);
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2FrostScreen.layoutCards", var10);
         }

         return k(var0, var1, var2, var3, var4, var5, var6, var7);
      } else {
         return k(var0, var1, var2, var3, var4, var5, var6, var7);
      }
   }

   public static int[] k(int var0, int var1, int var2, int var3, int[] var4, int var5, boolean var6, int var7) {
      if (var4 == null) {
         throw new IllegalArgumentException("null cardHeights");
      }

      int var8 = var4.length;
      int var9 = var1 - var0 >= 300 ? 2 : 1;
      int var10 = (var1 - var0 - 6 * (var9 - 1)) / var9;
      int[] var11 = new int[var9];
      int[] var12 = new int[2 + 4 * var8];

      for (int var13 = 0; var13 < var8; var13++) {
         int var14 = 0;

         for (int var15 = 1; var15 < var9; var15++) {
            if (var11[var15] < var11[var14]) {
               var14 = var15;
            }
         }

         int var22 = var4[var13];
         int var16 = var0 + var14 * (var10 + 6);
         int var17 = var11[var14];
         int var18 = 2 + 4 * var13;
         var12[var18] = var16;
         var12[var18 + 1] = var17;
         var12[var18 + 2] = var10;
         var12[var18 + 3] = var22;
         var11[var14] += var22 + 6;
      }

      int var19 = 0;

      for (int var20 = 0; var20 < var9; var20++) {
         var19 = Math.max(var19, var11[var20]);
      }

      int var21 = Math.max(0, var19 - 6 + 2);
      int var23 = var3 - var2;
      int var24 = var7;
      if (var6 && var5 >= 0 && var5 < var8) {
         int var26 = var12[2 + 4 * var5 + 1];
         int var27 = var12[2 + 4 * var5 + 3];
         if (var26 < var24) {
            var24 = var26;
         } else if (var26 + var27 > var24 + var23) {
            var24 = Math.min(var26, var26 + var27 - var23);
         }
      }

      var24 = c(var24, 0, Math.max(0, var21 - var23));
      var12[0] = var21;
      var12[1] = var24;
      return var12;
   }

   public static int l(double var0, double var2, int var4, int var5, int var6, int[] var7, int var8) {
      if (a() && var7 != null && var8 > 0) {
         try {
            return e(var0, var2, var4, var5, var6, var7, var8);
         } catch (LinkageError var10) {
            b(var10);
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12W2FrostScreen.cardHeaderAt", var11);
         }

         return m(var0, var2, var4, var5, var6, var7, var8);
      } else {
         return m(var0, var2, var4, var5, var6, var7, var8);
      }
   }

   public static int m(double var0, double var2, int var4, int var5, int var6, int[] var7, int var8) {
      if (var7 != null && var8 > 0) {
         if (!(var2 < var4) && !(var2 >= var5)) {
            int var9 = var7.length >= 2 + 4 * var8 ? 2 : 0;
            if (var7.length < var9 + 4 * var8) {
               return -1;
            }

            for (int var10 = 0; var10 < var8; var10++) {
               int var11 = var7[var9 + 4 * var10];
               int var12 = var7[var9 + 4 * var10 + 1];
               int var13 = var7[var9 + 4 * var10 + 2];
               int var14 = var4 + var12 - var6;
               if (var0 >= var11 && var0 < var11 + var13 && var2 >= var14 && var2 < var14 + 39) {
                  return var10;
               }
            }

            return -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] n(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (!a()) {
         return o(var0, var1, var2, var3, var4, var5);
      }

      try {
         return f(var0, var1, var2, var3, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NativeN12W2FrostScreen.moduleRowCenter", var8);
      }

      return o(var0, var1, var2, var3, var4, var5);
   }

   public static int[] o(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var3 + var1 - var5;
      return var6 >= var3 && var6 + 39 <= var4 ? new int[]{var0 + var2 / 2, var6 + 19} : null;
   }

   public static int p(int var0, double var1, int var3, int var4, int var5) {
      if (!a()) {
         return q(var0, var1, var3, var4, var5);
      }

      try {
         return g(var0, var1, var3, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NativeN12W2FrostScreen.computeScroll", var8);
      }

      return q(var0, var1, var3, var4, var5);
   }

   public static int q(int var0, double var1, int var3, int var4, int var5) {
      int var6 = var1 > 0.0 ? -1 : (var1 < 0.0 ? 1 : 0);
      int var7 = var5 - var4;
      int var8 = Math.max(0, var3 - var7);
      return c(var0 + var6 * 45, 0, var8);
   }

   public static float r(int var0, int var1, int var2, int var3, float var4) {
      if (!a()) {
         return s(var0, var1, var2, var3, var4);
      }

      try {
         return h(var0, var1, var2, var3, var4);
      } catch (LinkageError var6) {
         b(var6);
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12W2FrostScreen.computeEdgeFade", var7);
      }

      return s(var0, var1, var2, var3, var4);
   }

   public static float s(int var0, int var1, int var2, int var3, float var4) {
      if (var1 <= 0) {
         return var4;
      }

      int var5 = Math.min(var0 + var1, var3) - Math.max(var0, var2);
      float var6 = Math.max(0.0F, Math.min(1.0F, (float)var5 / var1));
      float var7 = var6 >= 1.0F ? 1.0F : 0.15F + 0.85F * var6 * var6;
      return var4 * var7;
   }

   public static int[] t(int var0, int var1) {
      return a(var0, var1);
   }

   public static int[] u(int var0, int var1, int var2, int var3) {
      return b(var0, var1, var2, var3);
   }

   public static int v(double var0, double var2, int var4, int var5, int var6, int var7) {
      return c(var0, var2, var4, var5, var6, var7);
   }

   public static int[] w(int var0, int var1, int var2, int var3, int[] var4, int var5, boolean var6, int var7) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int x(double var0, double var2, int var4, int var5, int var6, int[] var7, int var8) {
      return e(var0, var2, var4, var5, var6, var7, var8);
   }

   public static int[] y(int var0, int var1, int var2, int var3, int var4, int var5) {
      return f(var0, var1, var2, var3, var4, var5);
   }

   public static int z(int var0, double var1, int var3, int var4, int var5) {
      return g(var0, var1, var3, var4, var5);
   }

   public static float A(int var0, int var1, int var2, int var3, float var4) {
      return h(var0, var1, var2, var3, var4);
   }

   private static native int[] a(int var0, int var1);

   private static native int[] b(int var0, int var1, int var2, int var3);

   private static native int c(double var0, double var2, int var4, int var5, int var6, int var7);

   private static native int[] d(int var0, int var1, int var2, int var3, int[] var4, int var5, boolean var6, int var7);

   private static native int e(double var0, double var2, int var4, int var5, int var6, int[] var7, int var8);

   private static native int[] f(int var0, int var1, int var2, int var3, int var4, int var5);

   private static native int g(int var0, double var1, int var3, int var4, int var5);

   private static native float h(int var0, int var1, int var2, int var3, float var4);

}
