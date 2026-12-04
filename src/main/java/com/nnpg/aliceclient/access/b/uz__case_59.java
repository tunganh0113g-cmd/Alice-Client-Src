package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class uz {
   public static final int a = 65536;
   public static final int b = 196608;
   public static final int c = 64;
   public static final int d = 4194304;
   public static final int e = 12582912;
   private static volatile boolean f;
private uz() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(LinkageError var0) {
      f = true;
      ReportOnce.report("NativeN12ScreenMesh.linkage", var0);
   }

   public static boolean c(int var0, int var1, boolean var2, int var3, boolean var4, int var5) {
      if (var0 >= 8 && var0 <= 64) {
         if (var1 >= 0 && var1 + 8 <= var0) {
            if (var2) {
               if (var3 < 0 || var3 + 8 > var0) {
                  return false;
               }

               if (d(var1, 8, var3, 8)) {
                  return false;
               }
            }

            if (var4) {
               if (var5 < 0 || var5 + 4 > var0) {
                  return false;
               }

               if (d(var1, 8, var5, 4)) {
                  return false;
               }

               if (var2 && d(var3, 8, var5, 4)) {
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

   private static boolean d(int var0, int var1, int var2, int var3) {
      return var0 < var2 + var3 && var2 < var0 + var1;
   }

   public static boolean e(byte[] var0, int var1, int var2, int[] var3, int var4) {
      if (var0 == null || var3 == null) {
         return false;
      }

      if (var2 < 8 || var2 > 64) {
         return false;
      }

      if (var1 < 0 || var1 > 65536) {
         return false;
      }

      if (var4 >= 0 && var4 <= 196608 && var4 <= var3.length) {
         int var5 = var1 * var2;
         if (var0.length >= var5 && var0.length <= 4194304) {
            int var6 = var4 * var2;
            if (var6 > 12582912) {
               return false;
            }

            for (int var7 = 0; var7 < var4; var7++) {
               int var8 = var3[var7];
               if (var8 < 0 || var8 >= var1) {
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

   public static boolean f(int var0, int var1, boolean var2, int var3, boolean var4, int var5, double[] var6, float[] var7, int[] var8) {
      if (!c(var0, var1, var2, var3, var4, var5)) {
         return false;
      }

      if (var6 != null && (var6.length & 1) == 0) {
         int var9 = var6.length >>> 1;
         if (var9 > 65536) {
            return false;
         } else {
            return !var2 || var7 != null && var7.length == var9 * 2 ? !var4 || var8 != null && var8.length == var9 * 4 : false;
         }
      } else {
         return false;
      }
   }

   public static boolean g(int var0, int var1, boolean var2, int var3, boolean var4, int var5, double[] var6, float[] var7, int[] var8, int[] var9, int var10) {
      if (!f(var0, var1, var2, var3, var4, var5, var6, var7, var8)) {
         return false;
      }

      if (var9 != null && var10 >= 0 && var10 <= 196608 && var10 <= var9.length) {
         int var11 = var6.length >>> 1;

         for (int var12 = 0; var12 < var10; var12++) {
            int var13 = var9[var12];
            if (var13 < 0 || var13 >= var11) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static double[] h(int var0, int var1) {
      if (var0 > 0 && var1 > 0 && a()) {
         try {
            double[] var2 = a(var0, var1);
            if (var2 != null && var2.length == 2) {
               return var2;
            }

            ReportOnce.report("ScreenMesh.begin native result", new IllegalStateException("unexpected pixelsToNdcFactorsNative length: " + (var2 == null ? -1 : var2.length)));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("ScreenMesh.begin native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Long i(boolean var0, double var1, double var3, double var5, double var7) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var3, var5, var7);
      } catch (LinkageError var10) {
         b(var10);
         return null;
      } catch (IllegalArgumentException var11) {
         ReportOnce.report("ScreenMesh.pos native", var11);
         return null;
      }
   }

   public static byte[] j(byte[] var0, int var1, int var2, int[] var3, int var4) {
      if (a() && e(var0, var1, var2, var3, var4)) {
         int var5 = var4 * var2;

         try {
            byte[] var6 = c(var0, var1, var2, var3, var4);
            if (var6 != null && var6.length == var5) {
               return var6;
            }

            ReportOnce.report("ScreenMesh.drawData native result", new IllegalStateException("unexpected gatherDrawDataNative length: " + (var6 == null ? -1 : var6.length)));
            return null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("ScreenMesh.drawData native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] k(
      int var0, int var1, boolean var2, int var3, boolean var4, int var5, boolean var6, double var7, double var9, double[] var11, float[] var12, int[] var13
   ) {
      if (a() && f(var0, var1, var2, var3, var4, var5, var11, var12, var13)) {
         int var14 = (var11.length >>> 1) * var0;
         float[] var15 = var2 ? var12 : new float[0];
         int[] var16 = var4 ? var13 : new int[0];

         try {
            byte[] var17 = d(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var15, var16);
            if (var17 != null && var17.length == var14) {
               return var17;
            }

            ReportOnce.report("ScreenMesh.packVerticesBatch native result", new IllegalStateException("unexpected packVerticesBatchNative length: " + (var17 == null ? -1 : var17.length)));
            return null;
         } catch (LinkageError var18) {
            b(var18);
            return null;
         } catch (IllegalArgumentException var19) {
            ReportOnce.report("ScreenMesh.packVerticesBatch native", var19);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] l(
      int var0,
      int var1,
      boolean var2,
      int var3,
      boolean var4,
      int var5,
      boolean var6,
      double var7,
      double var9,
      double[] var11,
      float[] var12,
      int[] var13,
      int[] var14,
      int var15
   ) {
      if (a() && g(var0, var1, var2, var3, var4, var5, var11, var12, var13, var14, var15)) {
         int var16 = var15 * var0;
         float[] var17 = var2 ? var12 : new float[0];
         int[] var18 = var4 ? var13 : new int[0];

         try {
            byte[] var19 = e(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var17, var18, var14, var15);
            if (var19 != null && var19.length == var16) {
               return var19;
            }

            ReportOnce.report("ScreenMesh.buildDrawData native result", new IllegalStateException("unexpected buildDrawDataNative length: " + (var19 == null ? -1 : var19.length)));
            return null;
         } catch (LinkageError var20) {
            b(var20);
            return null;
         } catch (IllegalArgumentException var21) {
            ReportOnce.report("ScreenMesh.buildDrawData native", var21);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] m(int var0, int var1) {
      return a(var0, var1);
   }

   public static long n(boolean var0, double var1, double var3, double var5, double var7) {
      return b(var0, var1, var3, var5, var7);
   }

   public static byte[] o(byte[] var0, int var1, int var2, int[] var3, int var4) {
      return c(var0, var1, var2, var3, var4);
   }

   public static byte[] p(
      int var0, int var1, boolean var2, int var3, boolean var4, int var5, boolean var6, double var7, double var9, double[] var11, float[] var12, int[] var13
   ) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var12, var13);
   }

   public static byte[] q(
      int var0,
      int var1,
      boolean var2,
      int var3,
      boolean var4,
      int var5,
      boolean var6,
      double var7,
      double var9,
      double[] var11,
      float[] var12,
      int[] var13,
      int[] var14,
      int var15
   ) {
      return e(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var12, var13, var14, var15);
   }

   public static native double[] a(int var0, int var1);

   public static native long b(boolean var0, double var1, double var3, double var5, double var7);

   public static native byte[] c(byte[] var0, int var1, int var2, int[] var3, int var4);

   public static native byte[] d(
      int var0, int var1, boolean var2, int var3, boolean var4, int var5, boolean var6, double var7, double var9, double[] var11, float[] var12, int[] var13
   );

   public static native byte[] e(
      int var0,
      int var1,
      boolean var2,
      int var3,
      boolean var4,
      int var5,
      boolean var6,
      double var7,
      double var9,
      double[] var11,
      float[] var12,
      int[] var13,
      int[] var14,
      int var15
   );

}
