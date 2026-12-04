package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class py {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 3;
   public static final int d = 9;
   public static final int e = 65536;
   public static final int f = 1024;
   public static final double g = 2.0;
   private static volatile boolean h;
private py() {
   }

   public static boolean a() {
      return !h && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      h = true;
      ReportOnce.report(var0, var1);
   }

   public static boolean c(int var0) {
      return var0 == 0 || var0 == 1;
   }

   public static boolean d(double[] var0, double[] var1, double[] var2, int var3) {
      if (var0 != null && var1 != null && var2 != null && var3 >= 0) {
         int var4 = var0.length;
         return var4 <= 65536 && var1.length == var4 && var2.length == var4;
      } else {
         return false;
      }
   }

   public static boolean e(int[] var0, int var1, int var2) {
      if (var0 != null && var1 >= 0 && var2 >= 0) {
         int var3 = Math.min(var1, var2);
         if (var0.length != var3) {
            return false;
         }

         boolean[] var4 = new boolean[var1];

         for (int var8 : var0) {
            if (var8 < 0 || var8 >= var1 || var4[var8]) {
               return false;
            }

            var4[var8] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean f(int[] var0, int[] var1, int var2) {
      if (var0 != null && var1 != null && var2 >= 0 && var2 <= 65536) {
         int var3 = var0.length;
         if (var3 <= 65536 && var1.length == var3) {
            for (int var4 = 0; var4 < var3; var4++) {
               int var5 = var0[var4];
               if (!c(var5)) {
                  return false;
               }

               int var6 = var1[var4];
               if (var6 < 0 || var6 >= var2) {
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

   public static boolean g(int[] var0, int var1) {
      if (var0 != null && var0.length % 2 == 0 && var0.length / 2 <= var1) {
         boolean[] var2 = new boolean[var1];

         for (byte var3 = 0; var3 < var0.length; var3 += 2) {
            int var4 = var0[var3];
            int var5 = var0[var3 + 1];
            if (var4 < 0 || var4 >= var1 || var2[var4] || var5 < 1 || var5 > 9) {
               return false;
            }

            var2[var4] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean h(int[] var0, long[] var1, int[] var2, long[] var3, int var4, int var5) {
      if (var0 == null || var1 == null || var2 == null || var3 == null) {
         return false;
      }

      if (var4 >= 0 && var5 >= 0) {
         int var6 = var0.length;
         int var7 = var2.length;
         if (var6 <= 65536 && var7 <= 65536 && var1.length == var6 && var3.length == var7) {
            for (int var11 : var0) {
               if (!c(var11)) {
                  return false;
               }
            }

            for (int var15 : var2) {
               if (!c(var15)) {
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

   public static boolean i(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var0.length <= var1) {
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

   public static boolean j(int[] var0, double[] var1, double[] var2, double[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         if (var4 <= 65536 && var1.length == var4 && var2.length == var4 && var3.length == var4) {
            for (int var8 : var0) {
               if (!c(var8)) {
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

   public static boolean k(int var0, int var1) {
      return var0 >= 0 && var0 <= 16 && var1 >= 0 && var1 <= 65536;
   }

   public static boolean l(int var0) {
      return var0 >= 0 && var0 <= 16;
   }

   public static boolean m(int var0) {
      return var0 >= 0 && var0 <= 1024;
   }

   public static boolean n(double var0, double var2, double var4, int var6, int var7, int var8) {
      if (a()) {
         try {
            return a(var0, var2, var4, var6, var7, var8);
         } catch (LinkageError var10) {
            b("NativeN12SchematicExtras.answers linkage", var10);
         }
      }

      return z(var0, var2, var4, var6, var7, var8);
   }

   public static int o(int var0) {
      if (a()) {
         try {
            return b(var0);
         } catch (LinkageError var2) {
            b("NativeN12SchematicExtras.confirmTicks linkage", var2);
         }
      }

      return A(var0);
   }

   public static int p(int var0, int var1) {
      if (a() && c(var0)) {
         try {
            return c(var0, var1);
         } catch (LinkageError var3) {
            b("NativeN12SchematicExtras.cycleLimit linkage", var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12SchematicExtras.cycleLimit", var4);
         }
      }

      return B(var0, var1);
   }

   public static int q(int var0, int var1) {
      if (a()) {
         try {
            return d(var0, var1);
         } catch (LinkageError var3) {
            b("NativeN12SchematicExtras.retryFailedStep linkage", var3);
         }
      }

      return C(var0, var1);
   }

   public static boolean r(boolean var0, boolean var1, long var2, long var4, int var6, int var7) {
      if (a()) {
         try {
            return e(var0, var1, var2, var4, var6, var7);
         } catch (LinkageError var9) {
            b("NativeN12SchematicExtras.isDue linkage", var9);
         }
      }

      return D(var0, var1, var2, var4, var6, var7);
   }

   public static int[] s(double[] var0, double[] var1, double[] var2, double var3, double var5, double var7, int var9) {
      if (a() && d(var0, var1, var2, var9)) {
         try {
            int[] var10 = f(var0, var1, var2, var3, var5, var7, var9);
            return e(var10, var0.length, var9) ? var10 : null;
         } catch (LinkageError var11) {
            b("NativeN12SchematicExtras.nearestIndices linkage", var11);
            return null;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("NativeN12SchematicExtras.nearestIndices", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] t(int[] var0, int[] var1, int var2) {
      if (a() && f(var0, var1, var2)) {
         try {
            int[] var3 = g(var0, var1, var2);
            return g(var3, var2) ? var3 : null;
         } catch (LinkageError var4) {
            b("NativeN12SchematicExtras.demandOf linkage", var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12SchematicExtras.demandOf", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] u(int[] var0, long[] var1, int[] var2, long[] var3, int var4, int var5) {
      if (a() && h(var0, var1, var2, var3, var4, var5)) {
         try {
            int[] var6 = h(var0, var1, var2, var3, var4, var5);
            return i(var6, var2.length) ? var6 : null;
         } catch (LinkageError var7) {
            b("NativeN12SchematicExtras.filterUnseenPreviousIndices linkage", var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12SchematicExtras.filterUnseenPreviousIndices", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] v(int var0, int var1, int var2) {
      if (a() && m(var2)) {
         try {
            int[] var3 = i(var0, var1, var2);
            return var3 != null && var3.length % 2 == 0 ? var3 : null;
         } catch (LinkageError var4) {
            b("NativeN12SchematicExtras.sortedChunkCoords linkage", var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12SchematicExtras.sortedChunkCoords", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] w(int var0, int var1, int var2, double var3, double var5, double var7, int var9) {
      if (a() && l(var9)) {
         try {
            int[] var10 = j(var0, var1, var2, var3, var5, var7, var9);
            return var10 != null && var10.length % 3 == 0 ? var10 : null;
         } catch (LinkageError var11) {
            b("NativeN12SchematicExtras.railCandidatesSorted linkage", var11);
            return null;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("NativeN12SchematicExtras.railCandidatesSorted", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] x(int var0, int var1, int var2, double var3, double var5, int var7, int var8, int var9, int var10) {
      if (a() && k(var10, 65536)) {
         try {
            int[] var11 = k(var0, var1, var2, var3, var5, var7, var8, var9, var10);
            return var11 != null && var11.length % 3 == 0 ? var11 : null;
         } catch (LinkageError var12) {
            b("NativeN12SchematicExtras.standCandidatesSorted linkage", var12);
            return null;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("NativeN12SchematicExtras.standCandidatesSorted", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] y(int[] var0, double[] var1, double[] var2, double[] var3, double var4, double var6, double var8, double var10) {
      if (a() && j(var0, var1, var2, var3)) {
         try {
            int[] var12 = l(var0, var1, var2, var3, var4, var6, var8, var10);
            return i(var12, var0.length) ? var12 : null;
         } catch (LinkageError var13) {
            b("NativeN12SchematicExtras.minecartGroupIndices linkage", var13);
            return null;
         } catch (IllegalArgumentException var14) {
            ReportOnce.report("NativeN12SchematicExtras.minecartGroupIndices", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean z(double var0, double var2, double var4, int var6, int var7, int var8) {
      double var9 = var0 - (var6 + 0.5);
      double var11 = var2 - (var7 + 0.0625);
      double var13 = var4 - (var8 + 0.5);
      return var9 * var9 + var11 * var11 + var13 * var13 <= 4.0;
   }

   public static int A(int var0) {
      int var1 = var0 > 0 ? var0 : 150;
      return Math.max(40, (int)Math.ceil(var1 * 2 / 50.0) + 10);
   }

   public static int B(int var0, int var1) {
      return var0 == 1 && var1 > 0 ? 1 : 3;
   }

   public static int C(int var0, int var1) {
      int var2 = var0 <= 0 ? 1 : var0 + 1;
      boolean var3 = var2 >= var1;
      return var2 << 1 | (var3 ? 1 : 0);
   }

   public static boolean D(boolean var0, boolean var1, long var2, long var4, int var6, int var7) {
      if (var0) {
         return false;
      } else {
         return var1 && var2 > var4 ? false : var6 < var7;
      }
   }

   public static boolean E(double var0, double var2, double var4, int var6, int var7, int var8) {
      return a(var0, var2, var4, var6, var7, var8);
   }

   public static int F(int var0) {
      return b(var0);
   }

   public static int G(int var0, int var1) {
      return c(var0, var1);
   }

   public static int H(int var0, int var1) {
      return d(var0, var1);
   }

   public static boolean I(boolean var0, boolean var1, long var2, long var4, int var6, int var7) {
      return e(var0, var1, var2, var4, var6, var7);
   }

   public static int[] J(double[] var0, double[] var1, double[] var2, double var3, double var5, double var7, int var9) {
      return f(var0, var1, var2, var3, var5, var7, var9);
   }

   public static int[] K(int[] var0, int[] var1, int var2) {
      return g(var0, var1, var2);
   }

   public static int[] L(int[] var0, long[] var1, int[] var2, long[] var3, int var4, int var5) {
      return h(var0, var1, var2, var3, var4, var5);
   }

   public static int[] M(int var0, int var1, int var2) {
      return i(var0, var1, var2);
   }

   public static int[] N(int var0, int var1, int var2, double var3, double var5, double var7, int var9) {
      return j(var0, var1, var2, var3, var5, var7, var9);
   }

   public static int[] O(int var0, int var1, int var2, double var3, double var5, int var7, int var8, int var9, int var10) {
      return k(var0, var1, var2, var3, var5, var7, var8, var9, var10);
   }

   public static int[] P(int[] var0, double[] var1, double[] var2, double[] var3, double var4, double var6, double var8, double var10) {
      return l(var0, var1, var2, var3, var4, var6, var8, var10);
   }

   public static native boolean a(double var0, double var2, double var4, int var6, int var7, int var8);

   public static native int b(int var0);

   public static native int c(int var0, int var1);

   public static native int d(int var0, int var1);

   public static native boolean e(boolean var0, boolean var1, long var2, long var4, int var6, int var7);

   public static native int[] f(double[] var0, double[] var1, double[] var2, double var3, double var5, double var7, int var9);

   public static native int[] g(int[] var0, int[] var1, int var2);

   public static native int[] h(int[] var0, long[] var1, int[] var2, long[] var3, int var4, int var5);

   public static native int[] i(int var0, int var1, int var2);

   public static native int[] j(int var0, int var1, int var2, double var3, double var5, double var7, int var9);

   public static native int[] k(int var0, int var1, int var2, double var3, double var5, int var7, int var8, int var9, int var10);

   public static native int[] l(int[] var0, double[] var1, double[] var2, double[] var3, double var4, double var6, double var8, double var10);

}
