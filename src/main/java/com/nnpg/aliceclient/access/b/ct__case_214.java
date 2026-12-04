package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ct {
   public static final int a = 20;
   public static final int b = 3;
   public static final int c = 8;
   public static final int d = 3;
   public static final int e = 65536;
   public static final int f = 256;
   public static final int g = 1024;
   public static final int h = 1000000;
   private static volatile boolean i;
private ct() {
   }

   public static boolean a() {
      return !i && dk.b();
   }

   private static void b(LinkageError var0) {
      i = true;
      ReportOnce.report("NativeN12W2ListScreen.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= -1000000 && var0 <= 1000000;
   }

   public static int[] d(int var0, int var1) {
      if (a() && c(var0) && c(var1)) {
         try {
            int[] var2 = a(var0, var1);
            if (var2 != null && var2.length == 4) {
               return var2;
            }

            ReportOnce.report("NativeN12W2ListScreen.windowLayout.result", new IllegalStateException("invalid window layout result"));
            return m(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
            return m(var0, var1);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12W2ListScreen.windowLayout", var4);
            return m(var0, var1);
         }
      } else {
         return m(var0, var1);
      }
   }

   public static int[] e(int var0, int var1, int var2) {
      if (a() && c(var0) && c(var1) && c(var2)) {
         try {
            int[] var3 = b(var0, var1, var2);
            if (var3 != null && var3.length == 3) {
               return var3;
            }

            ReportOnce.report("NativeN12W2ListScreen.listMetrics.result", new IllegalStateException("invalid list metrics result"));
            return n(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return n(var0, var1, var2);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2ListScreen.listMetrics", var5);
            return n(var0, var1, var2);
         }
      } else {
         return n(var0, var1, var2);
      }
   }

   public static int f(int var0, int var1, int var2) {
      if (a() && c(var0) && var1 >= 0 && var1 <= 65536 && var2 >= 0 && var2 <= 65536) {
         try {
            return c(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return o(var0, var1, var2);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2ListScreen.clampScroll", var5);
            return o(var0, var1, var2);
         }
      } else {
         return o(var0, var1, var2);
      }
   }

   public static int g(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (a() && c(var0) && c(var1) && c(var2) && c(var3) && c(var4) && c(var6) && c(var7) && var8 >= 0 && var8 <= 65536 && var5 >= 0 && var5 <= 65536) {
         try {
            return d(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         } catch (LinkageError var10) {
            b(var10);
            return p(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12W2ListScreen.hitTestHoverRow", var11);
            return p(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         }
      } else {
         return p(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   public static int h(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (a()
         && Double.isFinite(var0)
         && Double.isFinite(var2)
         && c(var4)
         && c(var5)
         && c(var6)
         && c(var7)
         && c(var8)
         && c(var9)
         && var10 >= 0
         && var10 <= 65536) {
         try {
            return e(var0, var2, var4, var5, var6, var7, var8, var9, var10);
         } catch (LinkageError var12) {
            b(var12);
            return q(var0, var2, var4, var5, var6, var7, var8, var9, var10);
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("NativeN12W2ListScreen.hitTestClickedRow", var13);
            return q(var0, var2, var4, var5, var6, var7, var8, var9, var10);
         }
      } else {
         return q(var0, var2, var4, var5, var6, var7, var8, var9, var10);
      }
   }

   public static int[] i(int var0, int var1, int var2) {
      if (a() && var0 >= 0 && var0 <= 1024 && c(var1) && c(var2)) {
         try {
            int[] var3 = f(var0, var1, var2);
            if (var3 != null && var3.length == var0) {
               return var3;
            }

            ReportOnce.report("NativeN12W2ListScreen.stripInsets.result", new IllegalStateException("invalid strip insets result"));
            return s(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return s(var0, var1, var2);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2ListScreen.stripInsets", var5);
            return s(var0, var1, var2);
         }
      } else {
         return s(var0, var1, var2);
      }
   }

   public static int[] j(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (a() && var4 >= 0 && var4 <= 256 && c(var0) && c(var1) && c(var2) && c(var3) && c(var5) && c(var6)) {
         try {
            int[] var7 = g(var0, var1, var2, var3, var4, var5, var6);
            if (var7 != null && var7.length == var4 * 4) {
               return var7;
            }

            ReportOnce.report("NativeN12W2ListScreen.buttonBounds.result", new IllegalStateException("invalid button bounds result"));
            return t(var0, var1, var2, var3, var4, var5, var6);
         } catch (LinkageError var8) {
            b(var8);
            return t(var0, var1, var2, var3, var4, var5, var6);
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12W2ListScreen.buttonBounds", var9);
            return t(var0, var1, var2, var3, var4, var5, var6);
         }
      } else {
         return t(var0, var1, var2, var3, var4, var5, var6);
      }
   }

   public static int[] k(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a() && var5 >= 0 && var5 <= 65536 && c(var0) && c(var1) && c(var2) && c(var3) && c(var4)) {
         try {
            int[] var6 = h(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == var5 * 9) {
               return var6;
            }

            ReportOnce.report("NativeN12W2ListScreen.rowLayouts.result", new IllegalStateException("invalid row layouts result"));
            return u(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError var7) {
            b(var7);
            return u(var0, var1, var2, var3, var4, var5);
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2ListScreen.rowLayouts", var8);
            return u(var0, var1, var2, var3, var4, var5);
         }
      } else {
         return u(var0, var1, var2, var3, var4, var5);
      }
   }

   public static int[] l(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (a() && c(var0) && c(var1) && c(var2) && c(var3) && c(var4) && c(var5) && c(var7) && c(var8) && var6 >= 0 && var6 <= 65536 && var9 >= 0 && var9 <= 256
         )
       {
         try {
            int[] var10 = i(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
            if (var10 != null && var10.length == 24) {
               return var10;
            }

            ReportOnce.report("NativeN12W2ListScreen.renderMetrics.result", new IllegalStateException("invalid render metrics result"));
            return v(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         } catch (LinkageError var11) {
            b(var11);
            return v(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("NativeN12W2ListScreen.renderMetrics", var12);
            return v(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         }
      } else {
         return v(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   public static int[] m(int var0, int var1) {
      int var2 = Math.max(0, Math.min(380, var0 - 40));
      int var3 = Math.max(0, Math.min(260, var1 - 40));
      int var4 = (var0 - var2) / 2;
      int var5 = (var1 - var3) / 2;
      return new int[]{var2, var3, var4, var5};
   }

   public static int[] n(int var0, int var1, int var2) {
      int var3 = var0 + 20 + 4;
      int var4 = var2 <= 0 ? 1 : var2;
      int var5 = var0 + var1 - 3 * var4 - 10;
      int var6 = Math.max(1, (var5 - var3) / var4);
      return new int[]{var3, var5, var6};
   }

   public static int o(int var0, int var1, int var2) {
      int var3 = Math.max(0, var1 - var2);
      return Math.max(0, Math.min(var0, var3));
   }

   public static int p(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (var6 <= 0) {
         return -1;
      }

      int var9 = var5 * var6;
      if (var0 >= var2 && var0 < var3 && var1 >= var4 && var1 < var4 + var9) {
         int var10 = var7 + (var1 - var4) / var6;
         if (var10 >= 0 && var10 < var8) {
            return var10;
         }
      }

      return -1;
   }

   public static int q(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (var8 <= 0) {
         return -1;
      }

      if (var0 >= var4 && var0 < var5 && var2 >= var6 && var2 < var7) {
         int var11 = var9 + (int)((var2 - var6) / var8);
         if (var11 >= 0 && var11 < var10) {
            return var11;
         }
      }

      return -1;
   }

   public static int r(int var0, int var1, int var2) {
      if (var2 > 0 && var1 > 0) {
         var2 = Math.min(var2, var1 / 2);
         if (var2 <= 0) {
            return 0;
         }

         int var3;
         if (var0 < var2) {
            var3 = var2 - var0;
         } else {
            if (var0 < var1 - var2) {
               return 0;
            }

            var3 = var0 - (var1 - var2) + 1;
         }

         double var4 = var2 - Math.sqrt(Math.max(0.0, var2 * var2 - (var3 - 0.5) * (var3 - 0.5)));
         return (int)Math.round(var4);
      } else {
         return 0;
      }
   }

   public static int[] s(int var0, int var1, int var2) {
      if (var0 <= 0) {
         return new int[0];
      }

      int[] var3 = new int[var0];

      for (int var4 = 0; var4 < var0; var4++) {
         var3[var4] = r(var4, var1, var2);
      }

      return var3;
   }

   public static int[] t(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var4 <= 0) {
         return new int[0];
      }

      int var7 = Math.max(1, var4);
      int var8 = (var2 - 2 * var1 - var3 * (var7 - 1)) / var7;
      int[] var9 = new int[var4 * 4];

      for (int var10 = 0; var10 < var4; var10++) {
         var9[var10 * 4] = var0 + var1 + var10 * (var8 + var3);
         var9[var10 * 4 + 1] = var5;
         var9[var10 * 4 + 2] = var8;
         var9[var10 * 4 + 3] = var6;
      }

      return var9;
   }

   public static int[] u(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (var5 <= 0) {
         return new int[0];
      }

      int[] var6 = new int[var5 * 9];
      int var7 = var2 - var1;
      int var8 = var1 + 2;
      byte var9 = 2;
      int var10 = var3 - 8;
      int var11 = var1 + 8;
      int var12 = var2 - var11 - 4;
      int var13 = (var3 - var4) / 2;

      for (int var14 = 0; var14 < var5; var14++) {
         int var15 = var0 + var14 * var3;
         int var16 = var15 + 4;
         int var17 = var15 + var13;
         int var18 = var14 * 9;
         var6[var18] = var15;
         var6[var18 + 1] = var7;
         var6[var18 + 2] = var8;
         var6[var18 + 3] = var16;
         var6[var18 + 4] = var9;
         var6[var18 + 5] = var10;
         var6[var18 + 6] = var11;
         var6[var18 + 7] = var17;
         var6[var18 + 8] = var12;
      }

      return var6;
   }

   public static int[] v(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      int var10 = Math.max(0, Math.min(380, var0 - 40));
      int var11 = Math.max(0, Math.min(260, var1 - 40));
      int var12 = (var0 - var10) / 2;
      int var13 = (var1 - var11) / 2;
      int var14 = var13 + 20 + 4;
      int var15 = var4 <= 0 ? 1 : var4;
      int var16 = var13 + var11 - 3 * var15 - 10;
      int var17 = Math.max(1, (var16 - var14) / var15);
      int var18 = Math.max(0, var6 - var17);
      int var19 = Math.max(0, Math.min(var5, var18));
      int var20 = var12 + var10;
      int var21 = var12 + var2;
      int var22 = var20 - var2;
      int var23 = var21 + 3;
      int var24 = var22 - 3;
      int var25 = -1;
      if (var7 >= var23 && var7 < var24 && var8 >= var14 && var8 < var14 + var17 * var15) {
         int var26 = var19 + (var8 - var14) / var15;
         if (var26 >= 0 && var26 < var6) {
            var25 = var26;
         }
      }

      int var38 = var12 + var2;
      int var27 = var16 + 4;
      int var28 = var10 - 2 * var2;
      int var29 = var15;
      int var30 = var27 + var15 + 4;
      int var31 = Math.max(1, var9);
      int var32 = (var10 - 2 * var2 - 3 * (var31 - 1)) / var31;
      int var33 = var12 + var2;
      int var34 = var30 + var15 + 4;
      int var35 = var10 - 2 * var2;
      int var36 = var17 * var15;
      int var37 = var6 * var15;
      return new int[]{
         var10,
         var11,
         var12,
         var13,
         var14,
         var16,
         var17,
         var19,
         var21,
         var22,
         var23,
         var24,
         var25,
         var38,
         var27,
         var28,
         var29,
         var30,
         var32,
         var33,
         var34,
         var35,
         var36,
         var37
      };
   }

   public static int[] w(int var0, int var1) {
      return a(var0, var1);
   }

   public static int[] x(int var0, int var1, int var2) {
      return b(var0, var1, var2);
   }

   public static int y(int var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static int z(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int A(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      return e(var0, var2, var4, var5, var6, var7, var8, var9, var10);
   }

   public static int[] B(int var0, int var1, int var2) {
      return f(var0, var1, var2);
   }

   public static int[] C(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return g(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] D(int var0, int var1, int var2, int var3, int var4, int var5) {
      return h(var0, var1, var2, var3, var4, var5);
   }

   public static int[] E(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      return i(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static native int[] a(int var0, int var1);

   public static native int[] b(int var0, int var1, int var2);

   public static native int c(int var0, int var1, int var2);

   public static native int d(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

   public static native int e(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9, int var10);

   public static native int[] f(int var0, int var1, int var2);

   public static native int[] g(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static native int[] h(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native int[] i(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9);

}
