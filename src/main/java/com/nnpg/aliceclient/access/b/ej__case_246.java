package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ej {
   public static final int a = 2;
   public static final int b = 4;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private ej() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   public static boolean b(double var0, double var2, double var4, double var6, double var8, double var10, float[] var12) {
      if (var12 != null && var12.length >= 2 && a()) {
         try {
            return a(var0, var2, var4, var6, var8, var10, var12);
         } catch (UnsatisfiedLinkError var14) {
            e("lookAt", var14);
            return false;
         } catch (LinkageError | RuntimeException var15) {
            ReportOnce.report("NativeN12W2BuildMobGuard.lookAt", var15);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean c(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double[] var18
   ) {
      if (var18 != null && var18.length >= 1 && a()) {
         try {
            var18[0] = b(var0, var2, var4, var6, var8, var10, var12, var14, var16);
            return true;
         } catch (UnsatisfiedLinkError var20) {
            e("boxDistance", var20);
            return false;
         } catch (LinkageError | RuntimeException var21) {
            ReportOnce.report("NativeN12W2BuildMobGuard.boxDistance", var21);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean d(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float var13, double var14, float[] var16) {
      if (var16 != null && var16.length >= 4 && a()) {
         try {
            return c(var0, var2, var4, var6, var8, var10, var12, var13, var14, var16);
         } catch (UnsatisfiedLinkError var18) {
            e("aimStep", var18);
            return false;
         } catch (LinkageError | RuntimeException var19) {
            ReportOnce.report("NativeN12W2BuildMobGuard.aimStep", var19);
            return false;
         }
      } else {
         return false;
      }
   }

   private static void e(String var0, UnsatisfiedLinkError var1) {
      d.set(true);
      ReportOnce.report("NativeN12W2BuildMobGuard." + var0, var1);
   }

   public static boolean f(double var0, double var2, double var4, double var6, double var8, double var10, float[] var12) {
      return a(var0, var2, var4, var6, var8, var10, var12);
   }

   public static double g(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      return b(var0, var2, var4, var6, var8, var10, var12, var14, var16);
   }

   public static boolean h(double var0, double var2, double var4, double var6, double var8, double var10, float var12, float var13, double var14, float[] var16) {
      return c(var0, var2, var4, var6, var8, var10, var12, var13, var14, var16);
   }

   private static native boolean a(double var0, double var2, double var4, double var6, double var8, double var10, float[] var12);

   private static native double b(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16);

   private static native boolean c(
      double var0, double var2, double var4, double var6, double var8, double var10, float var12, float var13, double var14, float[] var16
   );

   static {
      String[] var10000 = new String[1];
      _u("ӅՖڛҀܹݠУԴ־ۂԐѩ߯֨ӭܟظӀܺӃњڤՒՠߓ", var10000, 0, 1, 1743964013);
      _s = var10000;
      c = _s[0];
}

}
