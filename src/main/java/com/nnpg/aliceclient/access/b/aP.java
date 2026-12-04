package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class aP {
   public static final int a = 171;
   public static final int b = 7;
   public static final int c = 31;
   public static final int d = 1228;
   public static final int e = 0;
   public static final int f = 1;
   public static final int g = 2;
   public static final int h = 3;
   public static final int i = 4;
   public static final int j = 5;
   public static final int k = 0;
   public static final int l = 1;
   public static final int m = 2;
   private static final String n;
   private static final AtomicBoolean o = new AtomicBoolean(false);
private aP() {
   }

   public static boolean a() {
      return !o.get() && dk.b();
   }

   public static boolean b(float var0, float var1, double[] var2) {
      if (var2 != null && var2.length >= 3 && a()) {
         try {
            return a(var0, var1, var2);
         } catch (UnsatisfiedLinkError var4) {
            f("lookVector", var4);
            return false;
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("NativeN12W2PearlChase.lookVector", var5);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean c(float var0, float var1, double var2, double var4, double var6, boolean var8, double[] var9) {
      if (var9 != null && var9.length >= 3 && a()) {
         try {
            return b(var0, var1, var2, var4, var6, var8, var9);
         } catch (UnsatisfiedLinkError var11) {
            f("pearlInitialVelocity", var11);
            return false;
         } catch (LinkageError | RuntimeException var12) {
            ReportOnce.report("NativeN12W2PearlChase.pearlInitialVelocity", var12);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean d(double var0, double var2, double var4, double var6, double var8, double var10, int var12, boolean var13, int var14, double[] var15) {
      if (!Double.isFinite(var0)
         || !Double.isFinite(var2)
         || !Double.isFinite(var4)
         || !Double.isFinite(var6)
         || !Double.isFinite(var8)
         || !Double.isFinite(var10)) {
         return false;
      }

      if (var12 < 0 || var12 > 2) {
         return false;
      }

      if (var14 < 1 || var14 > 7) {
         return false;
      }

      if (!var13 && var14 != 1) {
         return false;
      }

      if (var15 != null && var15.length % 5 == 0) {
         int var16 = var15.length / 5;
         int var17 = var14 * 171;
         if (var16 != var17 && var16 != var17 + 31) {
            return false;
         }

         if (var16 > 1228) {
            return false;
         }

         for (int var18 = 0; var18 < var15.length; var18++) {
            if (!Double.isFinite(var15[var18])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean e(
      double var0, double var2, double var4, double var6, double var8, double var10, int var12, boolean var13, int var14, double[] var15, double[] var16
   ) {
      if (var16 == null || var16.length < 5) {
         return false;
      }

      if (!d(var0, var2, var4, var6, var8, var10, var12, var13, var14, var15)) {
         return false;
      }

      if (!a()) {
         return false;
      }

      try {
         return c(var0, var2, var4, var6, var8, var10, var12, var13, var14, var15, var16);
      } catch (UnsatisfiedLinkError var18) {
         f("solve", var18);
         return false;
      } catch (LinkageError | RuntimeException var19) {
         ReportOnce.report("NativeN12W2PearlChase.solve", var19);
         return false;
      }
   }

   private static void f(String var0, UnsatisfiedLinkError var1) {
      o.set(true);
      ReportOnce.report("NativeN12W2PearlChase." + var0, var1);
   }

   public static boolean g(float var0, float var1, double[] var2) {
      return a(var0, var1, var2);
   }

   public static boolean h(float var0, float var1, double var2, double var4, double var6, boolean var8, double[] var9) {
      return b(var0, var1, var2, var4, var6, var8, var9);
   }

   public static boolean i(
      double var0, double var2, double var4, double var6, double var8, double var10, int var12, boolean var13, int var14, double[] var15, double[] var16
   ) {
      return c(var0, var2, var4, var6, var8, var10, var12, var13, var14, var15, var16);
   }

   private static native boolean a(float var0, float var1, double[] var2);

   private static native boolean b(float var0, float var1, double var2, double var4, double var6, boolean var8, double[] var9);

   private static native boolean c(
      double var0, double var2, double var4, double var6, double var8, double var10, int var12, boolean var13, int var14, double[] var15, double[] var16
   );

   static {
      String[] var10000 = new String[1];
      _u("іӷٵڍњ؟ڸ\u07b9ߔޗկ߃Һ܌ܾܸԥ؟۽ԒЋݕ", var10000, 0, 1, 1407564601);
      _s = var10000;
      n = _s[0];
}

}
