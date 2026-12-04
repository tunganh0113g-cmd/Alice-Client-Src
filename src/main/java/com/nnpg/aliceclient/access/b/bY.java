package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class bY {
   public static final int a = 1024;
   private static volatile boolean b;
private bY() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2NumberWidget.linkage", var0);
   }

   public static int[] c(int var0, int var1, int var2, int var3, boolean var4) {
      if (!a()) {
         return null;
      }

      try {
         int[] var5 = a(var0, var1, var2, var3, var4);
         if (var5 != null && var5.length == 8) {
            return var5;
         }

         ReportOnce.report("NativeN12W2NumberWidget.layoutBounds result", new IllegalStateException("invalid native layout array"));
         return null;
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12W2NumberWidget.layoutBounds input", var7);
         return null;
      }
   }

   public static double[] d(double var0, int var2) {
      if (var2 >= 0 && var2 <= 22 && a()) {
         try {
            double[] var3 = b(var0, var2);
            if (var3 != null && var3.length == 3) {
               return var3;
            }

            ReportOnce.report("NativeN12W2NumberWidget.abbreviateParts result", new IllegalStateException("invalid native abbreviate parts array"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2NumberWidget.abbreviateParts input", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Long e(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2NumberWidget.round input", var4);
         return null;
      }
   }

   public static String f(String var0) {
      if (var0 == null) {
         return null;
      }

      if (a() && var0.length() <= 1024) {
         char[] var1 = var0.toCharArray();

         try {
            char[] var2 = d(var1);
            if (var2 != null && var2.length <= 1024) {
               return new String(var2);
            }

            ReportOnce.report("NativeN12W2NumberWidget.stripTrailingZeros result", new IllegalStateException("invalid native stripped chars array"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12W2NumberWidget.stripTrailingZeros input", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean g(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2NumberWidget.compactEligible input", var4);
         return null;
      }
   }

   private static native int[] a(int var0, int var1, int var2, int var3, boolean var4);

   private static native double[] b(double var0, int var2);

   private static native long c(double var0);

   private static native char[] d(char[] var0);

   private static native boolean e(double var0);

   public static int[] h(int var0, int var1, int var2, int var3, boolean var4) {
      return a(var0, var1, var2, var3, var4);
   }

   public static double[] i(double var0, int var2) {
      return b(var0, var2);
   }

   public static long j(double var0) {
      return c(var0);
   }

   public static char[] k(char[] var0) {
      return d(var0);
   }

   public static boolean l(double var0) {
      return e(var0);
   }

}
