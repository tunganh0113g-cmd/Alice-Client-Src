package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class nu {
   public static final int a = 6;
   public static final int b = 8;
   public static final int c = 4;
   public static final int d = 400;
   public static final int e = 8;
   public static final int f = 3;
   public static final int g = 9;
   public static final int h = 6;
   public static final int i = 30;
   public static final int j = 12;
   public static final int k = 7;
   public static final int l = 4;
   public static final float m = 0.96F;
   public static final int n = 0;
   public static final int o = 1;
   public static final int p = 2;
   public static final int q = 3;
   public static final int r = 4;
   public static final int s = 5;
   public static final int t = 6;
   public static final int u = 7;
   public static final int v = 8;
   public static final int w = 9;
   public static final int x = 10;
   public static final int y = 11;
   public static final int z = 12;
   public static final int A = 13;
   public static final int B = 14;
   public static final int C = 15;
   public static final int D = 16;
   public static final int E = 0;
   public static final int F = 1;
   public static final int G = 2;
   public static final int H = 3;
   public static final int I = 4;
   public static final int J = 5;
   public static final int K = 6;
   public static final int L = 7;
   public static final int M = 1000000;
   public static final int N = 100000;
   public static final int O = 4096;
   public static final int P = 256;
   private static volatile boolean Q;
private nu() {
   }

   public static boolean a() {
      return !Q && dk.b();
   }

   private static void b(LinkageError var0) {
      Q = true;
      ReportOnce.report("NativeN12W2CommandPalette.linkage", var0);
   }

   public static boolean c(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8) {
      if (Math.abs(var0) > 1000000 || Math.abs(var1) > 1000000) {
         return false;
      } else if (var2 < 0 || var2 > 1000000 || var3 < 0 || var3 > 1000000) {
         return false;
      } else {
         return var4 >= 0 && var4 <= 100000 ? Double.isFinite(var6) && Double.isFinite(var8) : false;
      }
   }

   public static boolean d(int[] var0) {
      return var0 != null && var0.length == 16;
   }

   public static boolean e(int var0, int var1, int var2, int var3, float var4) {
      if (Math.abs(var0) > 1000000 || Math.abs(var1) > 1000000) {
         return false;
      } else {
         return var2 >= 0 && var2 <= 1000000 && var3 >= 0 && var3 <= 1000000 ? Float.isFinite(var4) : false;
      }
   }

   public static boolean f(float[] var0) {
      return var0 != null && var0.length == 3;
   }

   public static boolean g(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (Math.abs(var0) > 1000000 || Math.abs(var3) > 1000000) {
         return false;
      } else if (var1 < 0 || var1 > 1000000 || var2 < 0 || var2 > 1000000) {
         return false;
      } else {
         return var4 >= 0 && var4 <= 1000000 && var5 >= 0 && var5 <= 1000000 ? var6 >= 0 && var6 <= 1000000 : false;
      }
   }

   public static boolean h(int[] var0) {
      return var0 != null && var0.length == 7;
   }

   public static boolean i(String var0, String var1) {
      return var0 != null && var1 != null ? var0.length() <= 4096 && var1.length() <= 256 : false;
   }

   public static boolean j(int[] var0, int var1) {
      if (var0 != null && var0.length == 3) {
         int var2 = var0[0];
         int var3 = var0[1];
         int var4 = var0[2];
         return var2 >= 0 && var3 >= var2 && var3 <= var1 && var4 >= 0 ? var4 <= var3 - var2 : false;
      } else {
         return false;
      }
   }

   public static int[] k(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, double var7, double var9) {
      if (a() && c(var0, var1, var2, var3, var4, var5, var7, var9)) {
         try {
            int[] var11 = a(var0, var1, var2, var3, var4, var5, var6, var7, var9);
            if (d(var11)) {
               return var11;
            }

            ReportOnce.report("CommandPalette.computeLayout native result", new IllegalStateException("invalid native layout array"));
            return null;
         } catch (LinkageError var12) {
            b(var12);
            return null;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("CommandPalette.computeLayout native input", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] l(int var0, int var1, int var2, int var3, float var4) {
      if (a() && e(var0, var1, var2, var3, var4)) {
         try {
            float[] var5 = b(var0, var1, var2, var3, var4);
            if (f(var5)) {
               return var5;
            }

            ReportOnce.report("CommandPalette.openTransform native result", new IllegalStateException("invalid native transform array"));
            return null;
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("CommandPalette.openTransform native input", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int m(int var0, int var1, int var2) {
      if (var2 <= 0) {
         return var0;
      }

      if (a() && var2 <= 100000) {
         try {
            return c(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return Math.floorMod(var0 + var1, var2);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("CommandPalette.moveIndex native input", var5);
            return Math.floorMod(var0 + var1, var2);
         }
      } else {
         return Math.floorMod(var0 + var1, var2);
      }
   }

   public static int[] n(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (a() && g(var0, var1, var2, var3, var4, var5, var6)) {
         try {
            int[] var7 = d(var0, var1, var2, var3, var4, var5, var6);
            if (h(var7)) {
               return var7;
            }

            ReportOnce.report("CommandPalette.rowMetrics native result", new IllegalStateException("invalid native row metrics array"));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("CommandPalette.rowMetrics native input", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] o(String var0, String var1) {
      if (a() && i(var0, var1)) {
         char[] var2 = var0.toCharArray();
         char[] var3 = var1.toCharArray();

         try {
            int[] var4 = e(var2, var3);
            if (j(var4, var2.length)) {
               return var4;
            }

            ReportOnce.report("CommandPalette.parseQueryOffsets native result", new IllegalStateException("invalid native query offsets array"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("CommandPalette.parseQueryOffsets native input", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] p(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, double var7, double var9) {
      return a(var0, var1, var2, var3, var4, var5, var6, var7, var9);
   }

   public static float[] q(int var0, int var1, int var2, int var3, float var4) {
      return b(var0, var1, var2, var3, var4);
   }

   public static int r(int var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static int[] s(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return d(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] t(char[] var0, char[] var1) {
      return e(var0, var1);
   }

   public static native int[] a(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, double var7, double var9);

   public static native float[] b(int var0, int var1, int var2, int var3, float var4);

   public static native int c(int var0, int var1, int var2);

   public static native int[] d(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static native int[] e(char[] var0, char[] var1);

}
