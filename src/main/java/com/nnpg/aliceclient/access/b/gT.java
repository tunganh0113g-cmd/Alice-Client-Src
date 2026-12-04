package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class gT {
   public static final int a = 16384;
   public static final int b = 128;
   public static final int c = 25;
   public static final int d = 6;
   public static final int e = 32;
   public static final int f = 22;
   public static final int g = 3;
   public static final int h = 8;
   public static final int i = 220;
   public static final int j = 6;
   public static final int k = 4;
   public static final int l = 6;
   public static final int m = 20;
   public static final int n = 8;
   public static final int o = 58;
   public static final float p = 1.2E8F;
   public static final int q = 0;
   public static final int r = 1;
   public static final int s = 2;
   public static final int t = 0;
   public static final int u = 1;
   public static final int v = 2;
   private static volatile boolean w;
private gT() {
   }

   public static boolean a() {
      return !w && dk.b();
   }

   private static void b(LinkageError var0) {
      w = true;
      ReportOnce.report("NativeN12W2ClassicScreen.linkage", var0);
   }

   public static float c(long var0) {
      if (a()) {
         try {
            return a(var0);
         } catch (LinkageError var3) {
            b(var3);
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeN12W2ClassicScreen.openProgress", var4);
         }
      }

      return d(var0);
   }

   public static float d(long var0) {
      float var2 = Math.min(1.0F, (float)var0 / 1.2E8F);
      float var3 = 1.0F - var2;
      return 1.0F - var3 * var3 * var3;
   }

   public static int[] e(int var0, int var1, int var2, int[] var3, int var4, int var5, boolean var6, boolean var7) {
      if (var3 != null && var3.length <= 16384) {
         if (a()) {
            try {
               int[] var8 = b(var0, var1, var2, var3, var4, var5, var6, var7);
               if (var8 != null && var8.length == 14 + 2 * var3.length) {
                  return var8;
               }
            } catch (LinkageError var9) {
               b(var9);
            } catch (RuntimeException var10) {
               ReportOnce.report("NativeN12W2ClassicScreen.topBarMetrics", var10);
            }
         }

         return f(var0, var1, var2, var3, var4, var5, var6, var7);
      } else {
         return f(var0, var1, var2, var3 == null ? new int[0] : var3, var4, var5, var6, var7);
      }
   }

   public static int[] f(int var0, int var1, int var2, int[] var3, int var4, int var5, boolean var6, boolean var7) {
      int var8 = var1 + 20 + 6;
      int var9 = 6 + var8 + 8;
      int var10 = 0;

      for (int var14 : var3) {
         var10 += var14 + 12;
      }

      int var26 = var0 - 6 - var10;
      byte var27 = 26;
      int var28 = var9 + var2 + 8;
      int var29 = Math.max(0, var26 - 8 - var28);
      int var15 = Math.min(220, var29);
      int var16 = var28 + (var29 - var15) / 2;
      byte var17 = 3;
      boolean var18 = var6 && !var7 && var15 >= var4 + var5 + 12;
      int var19 = var16 + var15 - 3 - var5;
      byte var20 = 5;
      int var21 = var27 - 4;
      int[] var22 = new int[14 + 2 * var3.length];
      var22[0] = var8;
      var22[1] = var9;
      var22[2] = var10;
      var22[3] = var26;
      var22[4] = var27;
      var22[5] = var28;
      var22[6] = var29;
      var22[7] = var16;
      var22[8] = var17;
      var22[9] = var15;
      var22[10] = var18 ? 1 : 0;
      var22[11] = var19;
      var22[12] = var20;
      var22[13] = var21;
      int var23 = var26;

      for (int var24 = 0; var24 < var3.length; var24++) {
         int var25 = var3[var24] + 12;
         var22[14 + 2 * var24] = var23;
         var22[14 + 2 * var24 + 1] = var25;
         var23 += var25;
      }

      return var22;
   }

   public static int g(double var0, double var2, int var4, int[] var5) {
      if (var5 == null || var5.length > 16384) {
         return -1;
      }

      if (a()) {
         try {
            return c(var0, var2, var4, var5);
         } catch (LinkageError var7) {
            b(var7);
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2ClassicScreen.segmentAt", var8);
         }
      }

      return h(var0, var2, var4, var5);
   }

   public static int h(double var0, double var2, int var4, int[] var5) {
      byte var6 = 3;
      byte var7 = 26;
      if (!(var2 < var6) && !(var2 >= var6 + var7)) {
         int var8 = 0;

         for (int var12 : var5) {
            var8 += var12 + 12;
         }

         int var13 = var4 - 6 - var8;

         for (int var14 = 0; var14 < var5.length; var14++) {
            int var15 = var5[var14] + 12;
            if (var0 >= var13 && var0 < var13 + var15) {
               return var14;
            }

            var13 += var15;
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static int[] i(int var0, int var1, int var2, double var3, double var5) {
      if (a()) {
         try {
            int[] var7 = d(var0, var1, var2, var3, var5);
            if (var7 != null && var7.length == 11) {
               return var7;
            }
         } catch (LinkageError var8) {
            b(var8);
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2ClassicScreen.bottomBarMetrics", var9);
         }
      }

      return j(var0, var1, var2, var3, var5);
   }

   public static int[] j(int var0, int var1, int var2, double var3, double var5) {
      int var7 = var0 - 6 - 58;
      int var8 = var1 - 22 + 2;
      byte var9 = 58;
      byte var10 = 18;
      boolean var11 = var3 >= var7 && var3 < var7 + var9 && var5 >= var8 && var5 < var8 + var10;
      int var12 = var0 - 12 - 12 - 124;
      int var13 = var2 + 12;
      int var14 = (var0 - var13) / 2;
      int var15 = var8;
      byte var16 = var10;
      byte var17;
      if (var5 >= var1 - 22) {
         var17 = (byte)(var11 ? 1 : 2);
      } else {
         var17 = 0;
      }

      return new int[]{var7, var8, var9, var10, var11 ? 1 : 0, var12, var14, var15, var13, var16, var17};
   }

   public static int[] k(int var0, int var1) {
      return new int[]{var0 - 6 - 58, var1 - 22 + 2, 58, 18};
   }

   public static boolean l(double var0, double var2, int var4, int var5, int var6, int var7) {
      return var0 >= var4 && var0 < var4 + var6 && var2 >= var5 && var2 < var5 + var7;
   }

   public static int m(int var0) {
      return var0 - 12 - 12 - 124;
   }

   public static int[] n(int var0, int var1, int var2) {
      int var3 = var2 + 12;
      int var4 = (var0 - var3) / 2;
      int var5 = var1 - 22 + 2;
      byte var6 = 18;
      return new int[]{var4, var5, var3, var6};
   }

   public static int[] o(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5, double var6, double var8) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null) {
         int var10 = var0.length;
         if (var1.length == var10 && var2.length == var10 && var3.length == var10 && var4.length == var10 && var10 <= 16384) {
            if (a()) {
               try {
                  int[] var11 = e(var0, var1, var2, var3, var4, var5, var6, var8);
                  if (var11 != null && var11.length == 3) {
                     return var11;
                  }
               } catch (LinkageError var12) {
                  b(var12);
               } catch (RuntimeException var13) {
                  ReportOnce.report("NativeN12W2ClassicScreen.hitTestPanels", var13);
               }
            }

            return p(var0, var1, var2, var3, var4, var5, var6, var8);
         } else {
            return new int[]{-1, 0, -1};
         }
      } else {
         return new int[]{-1, 0, -1};
      }
   }

   public static int[] p(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5, double var6, double var8) {
      int var10 = Math.max(1, var5);

      for (int var11 = var0.length - 1; var11 >= 0; var11--) {
         int var12 = var0[var11];
         int var13 = var1[var11];
         if (var6 >= var12 && var6 < var12 + 128 && var8 >= var13 && var8 < var13 + 25) {
            return new int[]{var11, 1, -1};
         }

         int var14 = var2[var11];
         if (var14 > 0) {
            int var15 = var13 + 25;
            if (var6 >= var12 && var6 < var12 + 128 && var8 >= var15 && var8 < var15 + var14) {
               double var16 = var8 - var15 + var3[var11];
               int var18 = (int)Math.floor(var16 / var10);
               if (var18 < 0 || var18 >= var4[var11]) {
                  var18 = -1;
               }

               return new int[]{var11, 2, var18};
            }
         }
      }

      return new int[]{-1, 0, -1};
   }

   public static int[] q(int[] var0, int var1) {
      if (var0 != null && var0.length <= 16384) {
         if (a()) {
            try {
               int[] var2 = f(var0, var1);
               if (var2 != null && var2.length == var0.length) {
                  return var2;
               }
            } catch (LinkageError var3) {
               b(var3);
            } catch (RuntimeException var4) {
               ReportOnce.report("NativeN12W2ClassicScreen.calculateHeights", var4);
            }
         }

         return r(var0, var1);
      } else {
         return r(var0 == null ? new int[0] : var0, var1);
      }
   }

   public static int[] r(int[] var0, int var1) {
      int var2 = Math.max(1, var1);
      int[] var3 = new int[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         int var5 = Math.max(1, var0[var4]);
         var3[var4] = 25 + var5 * var2;
      }

      return var3;
   }

   public static float s(long var0) {
      return a(var0);
   }

   public static int[] t(int var0, int var1, int var2, int[] var3, int var4, int var5, boolean var6, boolean var7) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int u(double var0, double var2, int var4, int[] var5) {
      return c(var0, var2, var4, var5);
   }

   public static int[] v(int var0, int var1, int var2, double var3, double var5) {
      return d(var0, var1, var2, var3, var5);
   }

   public static int[] w(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5, double var6, double var8) {
      return e(var0, var1, var2, var3, var4, var5, var6, var8);
   }

   public static int[] x(int[] var0, int var1) {
      return f(var0, var1);
   }

   public static native float a(long var0);

   public static native int[] b(int var0, int var1, int var2, int[] var3, int var4, int var5, boolean var6, boolean var7);

   public static native int c(double var0, double var2, int var4, int[] var5);

   public static native int[] d(int var0, int var1, int var2, double var3, double var5);

   public static native int[] e(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5, double var6, double var8);

   public static native int[] f(int[] var0, int var1);

}
