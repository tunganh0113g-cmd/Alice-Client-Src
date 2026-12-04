package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.Arrays;

public final class uJ {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final double e = 4096.0;
   public static final double f = 32768.0;
   public static final int g = 32768;
   public static final int h = 1024;
   public static final int i = 256;
   public static final int j = 1024;
   private static volatile boolean k;
private uJ() {
   }

   public static boolean a() {
      return !k && dk.b();
   }

   private static void b(LinkageError var0) {
      k = true;
      ReportOnce.report("NativeN12W2CustomCrosshair.linkage", var0);
   }

   public static boolean c(double var0, double var2, double var4, double var6) {
      if (!Double.isFinite(var0) || !Double.isFinite(var2) || !Double.isFinite(var4) || !Double.isFinite(var6)) {
         return false;
      } else if (var4 < 0.0 || var4 > 4096.0 || var6 < 0.0 || var6 > 4096.0) {
         return false;
      } else if (!(var0 < -32768.0) && !(var0 > 32768.0) && !(var2 < -32768.0) && !(var2 > 32768.0)) {
         double var8 = Math.floor(var2 - var4);
         double var10 = Math.ceil(var2 + var4);
         return var10 - var8 <= 8196.0;
      } else {
         return false;
      }
   }

   public static boolean d(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var0 >= 0
         && var0 <= 3
         && var1 >= -32768
         && var1 <= 32768
         && var2 >= -32768
         && var2 <= 32768
         && var3 >= 0
         && var3 <= 1024
         && var4 >= 0
         && var4 <= 1024
         && var5 >= 0
         && var5 <= 256;
   }

   public static boolean e(double var0, double var2, float var4, double var5) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Float.isFinite(var4)
         && Double.isFinite(var5)
         && Math.abs(var0) <= 100000.0
         && Math.abs(var2) <= 100000.0
         && var5 >= 0.0
         && var5 <= 100.0;
   }

   public static boolean f(int var0, int var1, int var2, int var3, int var4, float var5) {
      return var0 >= -32768
         && var0 <= 32768
         && var1 >= -32768
         && var1 <= 32768
         && var2 >= 0
         && var2 <= 1024
         && var3 >= 0
         && var3 <= 256
         && var4 >= 0
         && var4 <= 1024
         && Float.isFinite(var5)
         && var5 >= 0.0F
         && var5 <= 1.0F;
   }

   public static int[] g(double var0, double var2, double var4, double var6) {
      if (a() && c(var0, var2, var4, var6)) {
         try {
            int[] var8 = a(var0, var2, var4, var6);
            if (var8 != null && var8.length % 4 == 0) {
               return var8;
            }

            ReportOnce.report("CustomCrosshair.ringQuads native result", new IllegalStateException("invalid ring quads array"));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("CustomCrosshair.ringQuads native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (a() && d(var0, var1, var2, var3, var4, var5)) {
         try {
            int[] var7 = b(var0, var1, var2, var3, var4, var5, var6);
            if (var7 != null && var7.length % 4 == 0) {
               return var7;
            }

            ReportOnce.report("CustomCrosshair.shapeQuads native result", new IllegalStateException("invalid shape quads array"));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("CustomCrosshair.shapeQuads native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double i(double var0, boolean var2, double var3, float var5, boolean var6, double var7) {
      if (a() && e(var0, var3, var5, var7)) {
         try {
            return c(var0, var2, var3, var5, var6, var7);
         } catch (LinkageError var10) {
            b(var10);
            return k(var0, var2, var3, var5, var6, var7);
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("CustomCrosshair.stepSpread native", var11);
            return k(var0, var2, var3, var5, var6, var7);
         }
      } else {
         return k(var0, var2, var3, var5, var6, var7);
      }
   }

   public static int[] j(int var0, int var1, int var2, int var3, int var4, float var5) {
      if (a() && f(var0, var1, var2, var3, var4, var5)) {
         try {
            int[] var6 = d(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == 8) {
               return var6;
            }

            ReportOnce.report("CustomCrosshair.cooldownBarQuads native result", new IllegalStateException("invalid cooldown quads array"));
            return null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("CustomCrosshair.cooldownBarQuads native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double k(double var0, boolean var2, double var3, float var5, boolean var6, double var7) {
      double var9 = 0.0;
      if (var2) {
         var9 = Math.min(6.0, var3 * 20.0) + (1.0F - var5) * 4.0;
         if (!var6) {
            var9 += 2.0;
         }
      }

      return var0 + (var9 - var0) * Math.min(1.0, var7 * 12.0);
   }

   public static int[] l(double var0, double var2, double var4, double var6) {
      if (var4 <= 0.0) {
         return new int[0];
      }

      int var8 = (int)Math.floor(var2 - var4);
      int var9 = (int)Math.ceil(var2 + var4);
      if (var9 < var8) {
         return new int[0];
      }

      int var10 = var8;
      int var11 = 0;
      int var12 = 0;
      int var13 = 0;
      int var14 = 0;
      int var15 = Math.max(0, Math.min(4096, var9 - var8)) * 4;
      int[] var16 = new int[var15];
      int var17 = 0;

      for (int var18 = var8; var18 <= var9; var18++) {
         int var19 = 0;
         int var20 = 0;
         int var21 = 0;
         int var22 = 0;
         double var23 = var18 + 0.5 - var2;
         if (var18 < var9 && Math.abs(var23) < var4) {
            double var25 = Math.sqrt(var4 * var4 - var23 * var23);
            var19 = (int)Math.round(var0 - var25);
            var22 = (int)Math.round(var0 + var25);
            if (Math.abs(var23) < var6) {
               double var27 = Math.sqrt(var6 * var6 - var23 * var23);
               var20 = (int)Math.round(var0 - var27);
               var21 = (int)Math.round(var0 + var27);
            } else {
               var20 = var22;
               var21 = var22;
            }
         }

         if (var19 != var11 || var20 != var12 || var21 != var13 || var22 != var14) {
            if (var11 < var12 && var10 < var18) {
               if (var17 + 4 > var16.length) {
                  var16 = Arrays.copyOf(var16, Math.max(var17 + 4, var16.length * 2));
               }

               var16[var17++] = var11;
               var16[var17++] = var10;
               var16[var17++] = var12;
               var16[var17++] = var18;
            }

            if (var13 < var14 && var10 < var18) {
               if (var17 + 4 > var16.length) {
                  var16 = Arrays.copyOf(var16, Math.max(var17 + 4, var16.length * 2));
               }

               var16[var17++] = var13;
               var16[var17++] = var10;
               var16[var17++] = var14;
               var16[var17++] = var18;
            }

            var10 = var18;
            var11 = var19;
            var12 = var20;
            var13 = var21;
            var14 = var22;
         }
      }

      return Arrays.copyOf(var16, var17);
   }

   public static int[] m(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      return switch (var0) {
         case 0 -> {
            int[] var9 = new int[16];
            p(var9, 0, var1, var2, var3, var4, var5, var6);
            yield var9;
         }
         case 1 -> {
            int[] var8 = new int[4];
            q(var8, 0, var1, var2, var5 + 1, var6);
            yield var8;
         }
         default -> new int[0];
         case 3 -> {
            int[] var7 = new int[20];
            p(var7, 0, var1, var2, var3, var4, var5, var6);
            q(var7, 16, var1, var2, var5, var6);
            yield var7;
         }
      };
   }

   public static int[] n(int var0, int var1, int var2, int var3, int var4, float var5) {
      byte var6 = 16;
      int var7 = var1 + var2 + (var3 & 1) + var4 + 3;
      int var8 = Math.round(var6 * var5);
      return new int[]{var0 - var6 / 2 - 1, var7 - 1, var0 + var6 / 2 + 1, var7 + 2, var0 - var6 / 2, var7, var0 - var6 / 2 + var8, var7 + 1};
   }

   private static void o(int[] var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (var6) {
         var0[var1] = var2 - 1;
         var0[var1 + 1] = var3 - 1;
         var0[var1 + 2] = var4 + 1;
         var0[var1 + 3] = var5 + 1;
      } else {
         var0[var1] = var2;
         var0[var1 + 1] = var3;
         var0[var1 + 2] = var4;
         var0[var1 + 3] = var5;
      }
   }

   private static void p(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      int var8 = var6 & 1;
      int var9 = -var6 / 2;
      int var10 = var9 + var6;
      o(var0, var1, var2 - var4 - var5, var3 + var9, var2 - var4, var3 + var10, var7);
      o(var0, var1 + 4, var2 + var4 + var8, var3 + var9, var2 + var4 + var8 + var5, var3 + var10, var7);
      o(var0, var1 + 8, var2 + var9, var3 - var4 - var5, var2 + var10, var3 - var4, var7);
      o(var0, var1 + 12, var2 + var9, var3 + var4 + var8, var2 + var10, var3 + var4 + var8 + var5, var7);
   }

   private static void q(int[] var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = -var4 / 2;
      o(var0, var1, var2 + var6, var3 + var6, var2 + var6 + var4, var3 + var6 + var4, var5);
   }

   public static int[] r(double var0, double var2, double var4, double var6) {
      return a(var0, var2, var4, var6);
   }

   public static int[] s(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      return b(var0, var1, var2, var3, var4, var5, var6);
   }

   public static double t(double var0, boolean var2, double var3, float var5, boolean var6, double var7) {
      return c(var0, var2, var3, var5, var6, var7);
   }

   public static int[] u(int var0, int var1, int var2, int var3, int var4, float var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   private static native int[] a(double var0, double var2, double var4, double var6);

   private static native int[] b(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6);

   private static native double c(double var0, boolean var2, double var3, float var5, boolean var6, double var7);

   private static native int[] d(int var0, int var1, int var2, int var3, int var4, float var5);

}
