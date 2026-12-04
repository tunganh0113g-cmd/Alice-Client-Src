package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class td {
   public static final double a = 1.0;
   public static final double b = 1.0E-4;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private td() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   public static int b(float var0, float var1, float var2, float var3, double var4, double var6, float var8, float var9, int var10, int var11) {
      if (!a()) {
         return -1;
      }

      try {
         int var12 = a(var0, var1, var2, var3, var4, var6, var8, var9, var10, var11);
         return var12 >= 0 && var12 < 16 ? var12 : -1;
      } catch (UnsatisfiedLinkError var13) {
         d("bestKeyNative", var13);
         return -1;
      } catch (LinkageError | RuntimeException var14) {
         ReportOnce.report("NativeN12BhopScore.bestKey", var14);
         return -1;
      }
   }

   public static int c(float var0, float var1, float var2, float var3, double var4, double var6, float var8, float var9, int var10, int var11) {
      int var12 = 0;
      double var13 = Double.NEGATIVE_INFINITY;

      for (int var15 = 1; var15 < 16; var15++) {
         if (Integer.bitCount(var15 & 3) <= 1 && Integer.bitCount(var15 & 12) <= 1) {
            float var16 = ((var15 & 4) != 0 ? 1.0F : 0.0F) - ((var15 & 8) != 0 ? 1.0F : 0.0F);
            float var17 = ((var15 & 1) != 0 ? 1.0F : 0.0F) - ((var15 & 2) != 0 ? 1.0F : 0.0F);
            double var18 = (double)var16 * var16 + (double)var17 * var17;
            if (!(var18 < 1.0E-7)) {
               double var20 = var18 > 1.0 ? 1.0 / Math.sqrt(var18) : 1.0;
               double var22 = var16 * var20;
               double var24 = var17 * var20;
               float var26 = (float)(var22 * var3 - var24 * var2);
               float var27 = (float)(var24 * var3 + var22 * var2);
               if (!(var26 * var26 + var27 * var27 < 1.0E-7F)) {
                  double var28 = var4 + (double)var8 * var26;
                  double var30 = var6 + (double)var8 * var27;
                  double var32 = var28 * var9;
                  double var34 = var30 * var9;
                  double var36 = var32 * var0 + var34 * var1;
                  double var38 = var32 - var36 * var0;
                  double var40 = var34 - var36 * var1;
                  double var42 = var36 - 1.0 * Math.sqrt(var38 * var38 + var40 * var40);
                  if (var15 == var10) {
                     var42 += 1.0E-4;
                  }

                  if (var15 == var11) {
                     var42 += 1.0E-4;
                  }

                  if (var42 > var13) {
                     var13 = var42;
                     var12 = var15;
                  }
               }
            }
         }
      }

      return var12;
   }

   private static void d(String var0, UnsatisfiedLinkError var1) {
      if (d.compareAndSet(false, true)) {
         ReportOnce.report("NativeN12BhopScore." + var0, var1);
      }
   }

   public static int e(float var0, float var1, float var2, float var3, double var4, double var6, float var8, float var9, int var10, int var11) {
      return a(var0, var1, var2, var3, var4, var6, var8, var9, var10, var11);
   }

   private static native int a(float var0, float var1, float var2, float var3, double var4, double var6, float var8, float var9, int var10, int var11);

   static {
      String[] var10000 = new String[1];
      _u("ۭ\u05cbԓܠހԒ߫ޏݮ״؝\u0557ѝݦ߾ܔщ܍ס", var10000, 0, 1, -1108155247);
      _s = var10000;
      c = _s[0];
}

}
