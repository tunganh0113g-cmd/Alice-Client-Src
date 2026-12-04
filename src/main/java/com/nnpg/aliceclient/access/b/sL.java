package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class sL {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 1;
   public static final int e = 2;
   public static final int f = 4;
   public static final int g = 8;
   public static final int h = 16;
   public static final int i = 32;
   public static final int j = 64;
   public static final int k = 127;
   private static final String l;
   private static final AtomicBoolean m = new AtomicBoolean(false);
private sL() {
   }

   public static boolean a() {
      return !m.get() && dk.b();
   }

   public static int b(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (!a()) {
         return -1;
      }

      try {
         int var7 = a(var0, var1, var2, var3, var4, var5, var6);
         if (var7 >= 0 && var7 <= 2) {
            return var7;
         }

         ReportOnce.report("NativeN12SafeWalk.decide", new IllegalStateException("unexpected native action: " + var7));
         return -1;
      } catch (UnsatisfiedLinkError var8) {
         f("decide", var8);
         return -1;
      } catch (LinkageError | RuntimeException var9) {
         ReportOnce.report("NativeN12SafeWalk.decide", var9);
         return -1;
      }
   }

   public static double[] c(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double[] var16) {
      if (var16 != null && var16.length >= 6 && a()) {
         try {
            return !b(var0, var2, var4, var6, var8, var10, var12, var14, var16) ? null : var16;
         } catch (UnsatisfiedLinkError var18) {
            f("edgeBoxBounds", var18);
            return null;
         } catch (LinkageError | RuntimeException var19) {
            ReportOnce.report("NativeN12SafeWalk.edgeBoxBounds", var19);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean d(boolean var0, int var1, int var2, double var3, double var5, int var7, int[] var8) {
      if (var8 != null && var8.length >= 2 && a()) {
         try {
            return c(var0, var1, var2, var3, var5, var7, var8);
         } catch (UnsatisfiedLinkError var10) {
            f("evaluateFall", var10);
            return false;
         } catch (LinkageError | RuntimeException var11) {
            ReportOnce.report("NativeN12SafeWalk.evaluateFall", var11);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int e(int var0) {
      if (!a()) {
         return -1;
      }

      try {
         int var1 = d(var0);
         if ((var1 & -128) == 0 && (var1 & 32) != 0) {
            return var1;
         }

         ReportOnce.report("NativeN12SafeWalk.withSneakMask", new IllegalStateException("unexpected native input mask: " + var1));
         return -1;
      } catch (UnsatisfiedLinkError var2) {
         f("withSneakMask", var2);
         return -1;
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12SafeWalk.withSneakMask", var3);
         return -1;
      }
   }

   private static void f(String var0, UnsatisfiedLinkError var1) {
      m.set(true);
      ReportOnce.report("NativeN12SafeWalk." + var0, var1);
   }

   public static int g(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean h(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double[] var16) {
      return b(var0, var2, var4, var6, var8, var10, var12, var14, var16);
   }

   public static boolean i(boolean var0, int var1, int var2, double var3, double var5, int var7, int[] var8) {
      return c(var0, var1, var2, var3, var5, var7, var8);
   }

   public static int j(int var0) {
      return d(var0);
   }

   public static native int a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6);

   public static native boolean b(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double[] var16);

   public static native boolean c(boolean var0, int var1, int var2, double var3, double var5, int var7, int[] var8);

   public static native int d(int var0);

   static {
      String[] var10000 = new String[1];
      _u("דў߽׆ݮۙ߉ԔҢڡݗՕׅ֓ތֽѼ\u0602", var10000, 0, 1, -1202456130);
      _s = var10000;
      l = _s[0];
}

}
