package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class gC {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean(false);
private gC() {
   }

   public static boolean a() {
      return !b.get() && dk.b();
   }

   public static int b(int var0) {
      if (!a()) {
         return g(var0);
      }

      try {
         return a(var0);
      } catch (UnsatisfiedLinkError var2) {
         m("roundTripTicks", var2);
         return g(var0);
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12W2CrystalPredict.roundTripTicks", var3);
         return g(var0);
      }
   }

   public static int c(int var0, int var1, int var2) {
      if (!a()) {
         return h(var0, var1, var2);
      }

      try {
         return b(var0, var1, var2);
      } catch (UnsatisfiedLinkError var4) {
         m("breakLeadTicks", var4);
         return h(var0, var1, var2);
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12W2CrystalPredict.breakLeadTicks", var5);
         return h(var0, var1, var2);
      }
   }

   public static int d(int var0, boolean var1, int var2, int var3) {
      if (!a()) {
         return i(var0, var1, var2, var3);
      }

      try {
         return c(var0, var1, var2, var3);
      } catch (UnsatisfiedLinkError var5) {
         m("placeLeadTicks", var5);
         return i(var0, var1, var2, var3);
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12W2CrystalPredict.placeLeadTicks", var6);
         return i(var0, var1, var2, var3);
      }
   }

   public static boolean e(double var0, double[] var2) {
      if (var2 != null && var2.length >= 2 && a()) {
         try {
            return d(var0, var2);
         } catch (UnsatisfiedLinkError var4) {
            m("fallStep", var4);
            return false;
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("NativeN12W2CrystalPredict.fallStep", var5);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean f(
      long var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18, double[] var20
   ) {
      if (var20 != null && var20.length >= 3 && a()) {
         try {
            return e(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20);
         } catch (UnsatisfiedLinkError var22) {
            m("updateVelocity", var22);
            return false;
         } catch (LinkageError | RuntimeException var23) {
            ReportOnce.report("NativeN12W2CrystalPredict.updateVelocity", var23);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int g(int var0) {
      if (var0 < 0) {
         return 1;
      }

      long var1 = Math.round(var0 / 50.0);
      return (int)Math.max(0L, Math.min(20L, var1));
   }

   public static int h(int var0, int var1, int var2) {
      return l(g(var0) + var1, var2);
   }

   public static int i(int var0, boolean var1, int var2, int var3) {
      int var4 = g(var0);
      return l((var1 ? var4 : 2 * var4) + 1 + var2, var3);
   }

   public static void j(double var0, double[] var2) {
      var2[0] = var0;
      var2[1] = (var0 - 0.08) * 0.98;
   }

   public static void k(
      boolean var0,
      long var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double[] var21
   ) {
      if (var0 && var1 <= 5L && var1 >= 0L) {
         double var22 = var3 - var9;
         double var24 = var5 - var11;
         double var26 = var7 - var13;
         if (var22 * var22 + var24 * var24 + var26 * var26 > 4.0) {
            var21[0] = 0.0;
            var21[1] = 0.0;
            var21[2] = 0.0;
         } else {
            double var28 = Math.max(1L, var1);
            var21[0] = 0.6 * (var22 / var28) + 0.4 * var15;
            var21[1] = 0.6 * (var24 / var28) + 0.4 * var17;
            var21[2] = 0.6 * (var26 / var28) + 0.4 * var19;
         }
      } else {
         var21[0] = 0.0;
         var21[1] = 0.0;
         var21[2] = 0.0;
      }
   }

   private static int l(int var0, int var1) {
      return Math.max(0, Math.min(Math.max(0, var1), var0));
   }

   private static void m(String var0, UnsatisfiedLinkError var1) {
      if (b.compareAndSet(false, true)) {
         ReportOnce.report("NativeN12W2CrystalPredict." + var0, var1);
      }
   }

   public static int n(int var0) {
      return a(var0);
   }

   public static int o(int var0, int var1, int var2) {
      return b(var0, var1, var2);
   }

   public static int p(int var0, boolean var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static boolean q(double var0, double[] var2) {
      return d(var0, var2);
   }

   public static boolean r(
      long var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18, double[] var20
   ) {
      return e(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20);
   }

   private static native int a(int var0);

   private static native int b(int var0, int var1, int var2);

   private static native int c(int var0, boolean var1, int var2, int var3);

   private static native boolean d(double var0, double[] var2);

   private static native boolean e(
      long var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18, double[] var20
   );

   static {
      String[] var10000 = new String[1];
      _u("Ѹӥٍ۲טޙٔҼե\u07bfފѢحذڨܿ؞֥ӖҚըӱճҵոݥ", var10000, 0, 1, -1763242288);
      _s = var10000;
      a = _s[0];
}

}
