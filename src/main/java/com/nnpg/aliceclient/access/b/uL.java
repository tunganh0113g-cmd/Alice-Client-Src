package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class uL {
   public static final int a = 16384;
   public static final int b = 4096;
   public static final int c = 10;
   public static final int d = 2;
   public static final int e = 9;
   public static final int f = 12;
   public static final int g = 8;
   private static final int h = 705697830;
   private static final int i = -7408176;
   private static final int j = -7354113;
   private static volatile boolean k;
private uL() {
   }

   public static boolean a() {
      return !k && dk.b();
   }

   private static void b(LinkageError var0) {
      k = true;
      ReportOnce.report("NativeN12W2FrostDraw.linkage", var0);
   }

   public static int[] c(int var0, int var1, int var2, int var3, int var4, float var5, float var6) {
      if (h(var5) && h(var6) && i(var2, var3, var4) && a()) {
         try {
            int[] var7 = a(var0, var1, var2, var3, var4, var5, var6);
            if (var7 != null && var7.length == 10) {
               return var7;
            }

            ReportOnce.report("NativeN12W2FrostDraw.glassPlan", new IllegalStateException("length " + (var7 == null ? -1 : var7.length)));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2FrostDraw.glassPlan", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] d(float var0, float var1) {
      if (h(var0) && h(var1) && a()) {
         try {
            int[] var2 = b(var0, var1);
            if (var2 != null && var2.length == 2) {
               return var2;
            }

            ReportOnce.report("NativeN12W2FrostDraw.softColors", new IllegalStateException("length " + (var2 == null ? -1 : var2.length)));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeN12W2FrostDraw.softColors", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] e(int var0, int var1, int var2, int var3, int var4, float var5, float var6, float var7) {
      if (h(var5) && h(var6) && h(var7) && i(var2, var3, var4) && a()) {
         try {
            int[] var8 = c(var0, var1, var2, var3, var4, var5, var6, var7);
            if (var8 != null && var8.length == 9) {
               return var8;
            }

            ReportOnce.report("NativeN12W2FrostDraw.cardPlan", new IllegalStateException("length " + (var8 == null ? -1 : var8.length)));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (RuntimeException var10) {
            ReportOnce.report("NativeN12W2FrostDraw.cardPlan", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] f(int var0, int var1, int var2, int var3, float var4, float var5) {
      if (h(var4) && h(var5) && var2 >= 0 && var3 >= 0 && var2 <= 16384 && var3 <= 16384 && a()) {
         try {
            int[] var6 = d(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == 12) {
               return var6;
            }

            ReportOnce.report("NativeN12W2FrostDraw.togglePlan", new IllegalStateException("length " + (var6 == null ? -1 : var6.length)));
            return null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2FrostDraw.togglePlan", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] g(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (i(var2, var3, var4) && a()) {
         try {
            int[] var7 = e(var0, var1, var2, var3, var4, var5, var6);
            if (var7 != null && var7.length == 8) {
               return var7;
            }

            ReportOnce.report("NativeN12W2FrostDraw.gradientGeom", new IllegalStateException("length " + (var7 == null ? -1 : var7.length)));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2FrostDraw.gradientGeom", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean h(float var0) {
      return !Float.isNaN(var0) && !Float.isInfinite(var0);
   }

   private static boolean i(int var0, int var1, int var2) {
      return var0 > 0 && var1 > 0 && var0 <= 16384 && var1 <= 16384 && var2 >= 0 && var2 <= 4096;
   }

   public static int j(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = var0 >>> 24;
      int var5 = var0 >> 16 & 0xFF;
      int var6 = var0 >> 8 & 0xFF;
      int var7 = var0 & 0xFF;
      int var8 = var1 >>> 24;
      int var9 = var1 >> 16 & 0xFF;
      int var10 = var1 >> 8 & 0xFF;
      int var11 = var1 & 0xFF;
      return Math.round(var4 + (var8 - var4) * var3) << 24
         | Math.round(var5 + (var9 - var5) * var3) << 16
         | Math.round(var6 + (var10 - var6) * var3) << 8
         | Math.round(var7 + (var11 - var7) * var3);
   }

   public static int k(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   public static int l(int var0, int var1) {
      return Math.max(0, Math.min(255, var1)) << 24 | var0 & 16777215;
   }

   public static int[] m(int var0, int var1, int var2, int var3, int var4, float var5, float var6) {
      int var7 = k(705697830, var6);
      int var8 = k(l(16777215, Math.round(54.0F * var5)), var6);
      int var9 = k(l(16777215, Math.round(16.0F * var5)), var6);
      int var10 = k(1308622847, var6);
      int var11 = k(1728053247, var6);
      int var12 = Math.max(var4, 2);
      return new int[]{var7, var8, var9, var10, var11, var2 > 2 * var12 ? 1 : 0, var0 + var12, var1 + 1, var0 + var2 - var12, var1 + 2};
   }

   public static int[] n(float var0, float var1) {
      return new int[]{k(j(318767103, 620756991, var0), var1), k(j(452984831, 872415231, var0), var1)};
   }

   public static int[] o(int var0, int var1, int var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = j(j(335544319, 536870911, var6), 697234896, var5);
      int var9 = j(j(150994943, 234881023, var6), 311412991, var5);
      int var10 = j(j(352321535, 704643071, var6), 1636758992, var5);
      int var11 = j(452984831, 952696811, var5);
      int var12 = Math.max(var4, 2);
      return new int[]{
         k(var8, var7), k(var9, var7), k(var10, var7), k(var11, var7), var2 > 2 * var12 ? 1 : 0, var0 + var12, var1 + 1, var0 + var2 - var12, var1 + 2
      };
   }

   public static int[] p(int var0, int var1, int var2, int var3, float var4, float var5) {
      float var6 = Math.max(0.0F, Math.min(1.0F, var4));
      int var7 = var3 / 2;
      int var8 = k(j(704643071, -7408176, var6), var5);
      int var9 = var6 > 0.02F ? 1 : 0;
      int var10 = k(l(9423103, Math.round(160.0F * var6)), var5);
      int var11 = var6 < 0.98F ? 1 : 0;
      int var12 = k(k(452984831, 1.0F - var6), var5);
      int var13 = var3 - 4;
      int var14 = var0 + 2 + Math.round((var2 - 4 - var13) * var6);
      return new int[]{var7, var8, var9, var10, var0 + var7, var1 + 1, var0 + var2 - var7, var1 + var3 - 1, var11, var12, var14, var13};
   }

   public static int[] q(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var4 = Math.min(var4, Math.min(var2, var3) / 2);
      int var7 = var3 - 2 * var4 > 0 ? 1 : 0;
      return new int[]{
         var4,
         var7,
         var0,
         var1 + var4,
         var0 + var2,
         var1 + var3 - var4,
         Float.floatToRawIntBits((float)var4 / var3),
         Float.floatToRawIntBits((float)(var3 - var4) / var3)
      };
   }

   public static native int[] a(int var0, int var1, int var2, int var3, int var4, float var5, float var6);

   public static native int[] b(float var0, float var1);

   public static native int[] c(int var0, int var1, int var2, int var3, int var4, float var5, float var6, float var7);

   public static native int[] d(int var0, int var1, int var2, int var3, float var4, float var5);

   public static native int[] e(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static int[] r(int var0, int var1, int var2, int var3, int var4, float var5, float var6) {
      return a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] s(float var0, float var1) {
      return b(var0, var1);
   }

   public static int[] t(int var0, int var1, int var2, int var3, int var4, float var5, float var6, float var7) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int[] u(int var0, int var1, int var2, int var3, float var4, float var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   public static int[] v(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return e(var0, var1, var2, var3, var4, var5, var6);
   }

}
