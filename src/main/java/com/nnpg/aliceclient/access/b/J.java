package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class J {
   public static final int a = 380;
   public static final int b = 760;
   public static final int c = 220;
   public static final int d = 430;
   public static final int e = 36;
   public static final int f = 38;
   public static final int g = 25;
   public static final int h = 12;
   public static final int i = 24;
   public static final int j = 34;
   public static final int k = 4;
   public static final int l = 16;
   public static final int m = 9;
   public static final int n = 5;
   public static final int o = 4;
   public static final int p = 40;
   public static final int q = 6;
   public static final int r = 14;
   public static final int s = 6;
   public static final int t = 22;
   public static final int u = 18;
   public static final int v = 10;
   public static final int w = 7;
   public static final int x = 1;
   public static final int y = 4;
   public static final int z = 48;
   public static final int A = 52;
   public static final int B = 14;
   public static final int C = 7;
   public static final int D = 24;
   public static final int E = 29;
   public static final int F = 0;
   public static final int G = 1;
   public static final int H = 2;
   public static final int I = 3;
   public static final int J = 4;
   public static final int K = 5;
   public static final int L = 6;
   public static final int M = 7;
   public static final int N = 8;
   public static final int O = 9;
   public static final int P = 10;
   public static final int Q = 11;
   public static final int R = 12;
   public static final int S = 13;
   public static final int T = 14;
   public static final int U = 15;
   public static final int V = 16;
   public static final int W = 17;
   public static final int X = 18;
   public static final int Y = 19;
   public static final int Z = 20;
   public static final int aa = 21;
   public static final int ab = 22;
   public static final int ac = 23;
   public static final int ad = 24;
   public static final int ae = 25;
   public static final int af = 26;
   public static final int ag = 27;
   public static final int ah = 28;
   public static final int ai = 0;
   public static final int aj = 1;
   public static final int ak = 2;
   public static final int al = 3;
   public static final int am = 4;
   public static final int an = 4;
   public static final int ao = 8;
   public static final int ap = Integer.MIN_VALUE;
   private static volatile boolean aq;
private J() {
   }

   public static boolean a() {
      return !aq && dk.b();
   }

   private static void b(LinkageError var0) {
      aq = true;
      ReportOnce.report("NativeN12W2ClickScreen.linkage", var0);
   }

   public static int c(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static boolean d(int var0, int var1, int[] var2) {
      if (var2 != null && var2.length >= 4) {
         if (a()) {
            try {
               if (a(var0, var1, var2)) {
                  return true;
               }
            } catch (LinkageError var9) {
               b(var9);
            } catch (IllegalArgumentException var10) {
               ReportOnce.report("NativeN12W2ClickScreen.computeWindowBounds", var10);
            }
         }

         int var3 = c(var0 - 36, 380, 760);
         int var4 = Math.max(0, Math.min(var0, var3));
         int var5 = c(var1 - 36, 220, 430);
         int var6 = Math.max(0, Math.min(var1, var5));
         int var7 = (var0 - var4) / 2;
         int var8 = (var1 - var6) / 2;
         var2[0] = var7;
         var2[1] = var8;
         var2[2] = var4;
         var2[3] = var6;
         return true;
      } else {
         return false;
      }
   }

   public static int e(int var0, int var1, int var2, int var3) {
      return c(var0 * var1 / 100, var2, var3);
   }

   public static boolean f(int var0, int var1, int var2, int var3, int var4, boolean var5, int[] var6) {
      if (var6 != null && var6.length >= 29) {
         if (a()) {
            try {
               if (b(var0, var1, var2, var3, var4, var5, var6)) {
                  return true;
               }
            } catch (LinkageError var32) {
               b(var32);
            } catch (IllegalArgumentException var33) {
               ReportOnce.report("NativeN12W2ClickScreen.computeLayoutMetrics", var33);
            }
         }

         int var7 = var0 + var2;
         int var8 = var1 + var3;
         int var9 = var1 + 38 + 1;
         int var10 = Math.min(var7, var0 + e(var2, 22, 86, 142));
         int var11 = var10;
         int var12 = var5 ? Math.min(var7, var11 + e(var2, 36, 132, 264)) : var11;
         int var13 = var9 + var4 + 19;
         int var14 = var8 - 24 - var4;
         int var15 = var0 + 4;
         int var16 = var10 - 1 - 4;
         int var17 = var15 + 6 + 12 + 4;
         int var18 = Math.max(0, var16 - 5 - var17);
         int var19 = var9 + var4 + 19;
         byte var20 = 23;
         int var21 = var19 + var20 + 8;
         int var22 = var8 - 24 - var4;
         int var23 = var11 + 4;
         int var24 = var12 - 1 - 4;
         int var25 = var23 + 10;
         int var26 = var24 - 16 - 14;
         int var27 = Math.max(0, var26 - var25);
         int var28 = var7 - 88;
         int var29 = var8 - 24 + 4;
         byte var30 = 78;
         byte var31 = 16;
         var6[0] = var0;
         var6[1] = var1;
         var6[2] = var2;
         var6[3] = var3;
         var6[4] = var7;
         var6[5] = var8;
         var6[6] = var9;
         var6[7] = var10;
         var6[8] = var11;
         var6[9] = var12;
         var6[10] = var13;
         var6[11] = var14;
         var6[12] = var15;
         var6[13] = var16;
         var6[14] = var17;
         var6[15] = var18;
         var6[16] = var19;
         var6[17] = var20;
         var6[18] = var21;
         var6[19] = var22;
         var6[20] = var23;
         var6[21] = var24;
         var6[22] = var25;
         var6[23] = var26;
         var6[24] = var27;
         var6[25] = var28;
         var6[26] = var29;
         var6[27] = var30;
         var6[28] = var31;
         return true;
      } else {
         return false;
      }
   }

   public static boolean g(int var0, int var1, int[] var2, int var3, int var4, int var5, int var6, int[] var7) {
      if (var2 != null && var2.length >= 29 && var7 != null && var7.length >= 2) {
         if (a()) {
            try {
               if (c(var0, var1, var2, var3, var4, var5, var6, var7)) {
                  return true;
               }
            } catch (LinkageError var24) {
               b(var24);
            } catch (IllegalArgumentException var25) {
               ReportOnce.report("NativeN12W2ClickScreen.hitTest", var25);
            }
         }

         int var8 = var2[0];
         int var9 = var2[1];
         int var10 = var2[4];
         int var11 = var2[5];
         if (var0 >= var8 && var0 < var10 && var1 >= var9 && var1 < var11) {
            int var12 = var2[25];
            int var13 = var2[26];
            int var14 = var2[27];
            int var15 = var2[28];
            if (var0 >= var12 && var0 < var12 + var14 && var1 >= var13 && var1 < var13 + var15) {
               var7[0] = 1;
               var7[1] = 0;
               return true;
            } else {
               int var16 = var2[7];
               int var17 = var2[10];
               int var18 = var2[11];
               if (var0 >= var8 && var0 < var16 && var1 >= var17 && var1 < var18) {
                  int var26 = (int)Math.floor((var1 - var17 + var4) / 25.0);
                  var7[0] = 2;
                  var7[1] = var26 >= 0 && var26 < var3 ? var26 : -1;
                  return true;
               } else {
                  int var19 = var2[8];
                  int var20 = var2[9];
                  int var21 = var2[18];
                  int var22 = var2[19];
                  if (var0 >= var19 && var0 < var20 && var1 >= var21 && var1 < var22) {
                     int var23 = (int)Math.floor((var1 - var21 + var6) / 34.0);
                     var7[0] = 3;
                     var7[1] = var23 >= 0 && var23 < var5 ? var23 : -1;
                     return true;
                  } else {
                     var7[0] = 4;
                     var7[1] = -1;
                     return true;
                  }
               }
            }
         } else {
            var7[0] = 0;
            var7[1] = -1;
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean h(int var0, int var1, int var2, int[] var3, int[] var4) {
      if (var3 != null && var3.length == 4 && var4 != null && var4.length >= 8) {
         if (a()) {
            try {
               if (d(var0, var1, var2, var3, var4)) {
                  return true;
               }
            } catch (LinkageError var8) {
               b(var8);
            } catch (IllegalArgumentException var9) {
               ReportOnce.report("NativeN12W2ClickScreen.computeThemePill", var9);
            }
         }

         int var5 = 2;

         for (int var6 = 0; var6 < 4; var6++) {
            int var7 = var3[var6] + 14;
            var4[4 + var6] = var7;
            var5 += var7;
         }

         byte var10 = 20;
         var4[0] = var0 - var1 - var5;
         var4[1] = var2 + (38 - var10) / 2;
         var4[2] = var5;
         var4[3] = var10;
         return true;
      } else {
         return false;
      }
   }

   public static int[] i(int[] var0, int var1) {
      if (var0 != null && var0.length >= 8 && var1 >= 0 && var1 < 4) {
         int var2 = var0[0] + 1;

         for (int var3 = 0; var3 < var1; var3++) {
            var2 += var0[4 + var3];
         }

         return new int[]{var2, var0[1] + 1, var0[4 + var1], var0[3] - 2};
      } else {
         return new int[]{0, 0, 0, 0};
      }
   }

   public static int j(int var0, int var1, int[] var2) {
      if (var2 != null && var2.length >= 8) {
         if (a()) {
            try {
               int var3 = e(var0, var1, var2);
               if (var3 >= -1 && var3 < 4) {
                  return var3;
               }
            } catch (LinkageError var5) {
               b(var5);
            } catch (IllegalArgumentException var6) {
               ReportOnce.report("NativeN12W2ClickScreen.hitTestThemeSegment", var6);
            }
         }

         for (int var7 = 0; var7 < 4; var7++) {
            int[] var4 = i(var2, var7);
            if (var0 >= var4[0] && var0 < var4[0] + var4[2] && var1 >= var4[1] && var1 < var4[1] + var4[3]) {
               return var7;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static boolean k(int var0, int var1, int var2, int[] var3) {
      if (var3 != null && var3.length >= 4) {
         if (a()) {
            try {
               if (f(var0, var1, var2, var3)) {
                  return true;
               }
            } catch (LinkageError var5) {
               b(var5);
            } catch (IllegalArgumentException var6) {
               ReportOnce.report("NativeN12W2ClickScreen.computeAccentSwatch", var6);
            }
         }

         var3[0] = var1 + 52 + var0 * 21;
         var3[1] = var2 + 5 - 1;
         var3[2] = 14;
         var3[3] = 14;
         return true;
      } else {
         return false;
      }
   }

   public static int l(int var0, int var1, int var2, int var3, int var4) {
      if (a()) {
         try {
            int var5 = g(var0, var1, var2, var3, var4);
            if (var5 >= -1 && var5 < var2) {
               return var5;
            }
         } catch (LinkageError var7) {
            b(var7);
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2ClickScreen.hitTestAccentSwatch", var8);
         }
      }

      int[] var9 = new int[4];

      for (int var6 = 0; var6 < var2; var6++) {
         if (!k(var6, var3, var4, var9)) {
            return -1;
         }

         if (var0 >= var9[0] && var0 < var9[0] + var9[2] && var1 >= var9[1] && var1 < var9[1] + var9[3]) {
            return var6;
         }
      }

      return -1;
   }

   public static boolean m(int var0, int var1, int var2, int var3, int[] var4) {
      if (var4 == null || var4.length < 4) {
         return false;
      }

      if (a()) {
         try {
            return h(var0, var1, var2, var3, var4);
         } catch (LinkageError var6) {
            b(var6);
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12W2ClickScreen.computeHeaderToggle", var7);
         }
      }

      int var5 = var0 - var1 - 18;
      if (var5 < var2 + var1 + 20) {
         return false;
      }

      var4[0] = var5;
      var4[1] = var3 + var1 + 4 + 6;
      var4[2] = 18;
      var4[3] = 10;
      return true;
   }

   public static int n(int var0, int var1, int var2, int var3) {
      if (a()) {
         try {
            return i(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2ClickScreen.clampScroll", var6);
         }
      }

      int var4 = Math.max(0, var1 * var2 - var3);
      return Math.max(0, Math.min(var0, var4));
   }

   public static int o(int var0, int var1, int var2) {
      if (a()) {
         try {
            return j(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2ClickScreen.revealPageScroll", var5);
         }
      }

      int var3 = var0 * 25;
      if (var3 < var1) {
         return var3;
      } else {
         return var3 + 25 > var1 + var2 ? var3 + 25 - var2 : var1;
      }
   }

   public static boolean p(int var0, int var1, int var2, int var3, int var4, int var5, int[] var6) {
      if (var6 == null || var6.length < 2) {
         return false;
      }

      if (a()) {
         try {
            return k(var0, var1, var2, var3, var4, var5, var6);
         } catch (LinkageError var9) {
            b(var9);
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2ClickScreen.computeRowCenter", var10);
         }
      }

      byte var7 = 34;
      int var8 = var1 + var0 * var7 - var5;
      if (var8 >= var1 && var8 + var7 <= var2) {
         var6[0] = (var3 + var4) / 2;
         var6[1] = var8 + var7 / 2;
         return true;
      } else {
         return false;
      }
   }

   public static boolean q(int var0, boolean var1, int var2, boolean var3, int var4, int[] var5) {
      if (var5 != null && var5.length >= 3) {
         if (a()) {
            try {
               if (l(var0, var1, var2, var3, var4, var5)) {
                  return true;
               }
            } catch (LinkageError var10) {
               b(var10);
            } catch (IllegalArgumentException var11) {
               ReportOnce.report("NativeN12W2ClickScreen.computeRowTextBudget", var11);
            }
         }

         int var6 = var1 ? 9 : 0;
         int var7 = Math.max(0, var0 - var6);
         int var8 = 0;
         if (var3 && var4 > 0) {
            int var9 = Math.min(var7 * 40 / 100, var7 - var2 - 6);
            if (var9 >= 14) {
               var8 = var9;
            }
         }

         var5[0] = var6;
         var5[1] = var7;
         var5[2] = var8;
         return true;
      } else {
         return false;
      }
   }

   public static boolean r(int var0, int var1, int var2, int[] var3) {
      if (var3 != null && var3.length >= 2) {
         if (a()) {
            try {
               if (m(var0, var1, var2, var3)) {
                  return true;
               }
            } catch (LinkageError var8) {
               b(var8);
            } catch (IllegalArgumentException var9) {
               ReportOnce.report("NativeN12W2ClickScreen.computeSidebarLabelBudget", var9);
            }
         }

         boolean var4 = var1 > 0;
         int var5 = var0 + 6 + var1;
         boolean var6 = var4 && var5 <= var2;
         int var7 = Math.max(0, var2 - (var6 ? var1 + 6 : 0));
         var3[0] = var6 ? 1 : 0;
         var3[1] = var7;
         return true;
      } else {
         return false;
      }
   }

   public static int s(int var0, int var1, int var2, int var3) {
      if (a()) {
         try {
            int var4 = o(var0, var1, var2, var3);
            if (var4 >= 0 && var4 <= 3) {
               return var4;
            }
         } catch (LinkageError var5) {
            b(var5);
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2ClickScreen.computeMaxDescriptionLines", var6);
         }
      }

      if (var3 <= 0) {
         return 0;
      }

      int var7 = (var0 - 24 - var1 - 48 - 4 - 2 - var2) / var3;
      return Math.max(0, Math.min(3, var7));
   }

   public static boolean t(int var0, int var1, int[] var2) {
      return a(var0, var1, var2);
   }

   public static boolean u(int var0, int var1, int var2, int var3, int var4, boolean var5, int[] var6) {
      return b(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean v(int var0, int var1, int[] var2, int var3, int var4, int var5, int var6, int[] var7) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static boolean w(int var0, int var1, int var2, int[] var3, int[] var4) {
      return d(var0, var1, var2, var3, var4);
   }

   public static int x(int var0, int var1, int[] var2) {
      return e(var0, var1, var2);
   }

   public static boolean y(int var0, int var1, int var2, int[] var3) {
      return f(var0, var1, var2, var3);
   }

   public static int z(int var0, int var1, int var2, int var3, int var4) {
      return g(var0, var1, var2, var3, var4);
   }

   public static boolean A(int var0, int var1, int var2, int var3, int[] var4) {
      return h(var0, var1, var2, var3, var4);
   }

   public static int B(int var0, int var1, int var2, int var3) {
      return i(var0, var1, var2, var3);
   }

   public static int C(int var0, int var1, int var2) {
      return j(var0, var1, var2);
   }

   public static boolean D(int var0, int var1, int var2, int var3, int var4, int var5, int[] var6) {
      return k(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean E(int var0, boolean var1, int var2, boolean var3, int var4, int[] var5) {
      return l(var0, var1, var2, var3, var4, var5);
   }

   public static boolean F(int var0, int var1, int var2, int[] var3) {
      return m(var0, var1, var2, var3);
   }

   public static int G(int var0, int var1, int var2, int var3) {
      return o(var0, var1, var2, var3);
   }

   public static native boolean a(int var0, int var1, int[] var2);

   public static native boolean b(int var0, int var1, int var2, int var3, int var4, boolean var5, int[] var6);

   public static native boolean c(int var0, int var1, int[] var2, int var3, int var4, int var5, int var6, int[] var7);

   public static native boolean d(int var0, int var1, int var2, int[] var3, int[] var4);

   public static native int e(int var0, int var1, int[] var2);

   public static native boolean f(int var0, int var1, int var2, int[] var3);

   public static native int g(int var0, int var1, int var2, int var3, int var4);

   public static native boolean h(int var0, int var1, int var2, int var3, int[] var4);

   public static native int i(int var0, int var1, int var2, int var3);

   public static native int j(int var0, int var1, int var2);

   public static native boolean k(int var0, int var1, int var2, int var3, int var4, int var5, int[] var6);

   public static native boolean l(int var0, boolean var1, int var2, boolean var3, int var4, int[] var5);

   public static native boolean m(int var0, int var1, int var2, int[] var3);

   public static native int o(int var0, int var1, int var2, int var3);

}
