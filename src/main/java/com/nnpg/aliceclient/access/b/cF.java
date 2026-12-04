package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class cF {
   public static final int a = 4096;
   public static final int b = 1024;
   private static volatile boolean c;
private cF() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      c = true;
      ReportOnce.report(var0, var1);
   }

   public static Integer c(double var0, double var2, double var4, double var6, double var8, double var10, int var12, double var13) {
      if (a() && var12 >= -1 && var12 <= 3) {
         try {
            int var15 = a(var0, var2, var4, var6, var8, var10, var12, var13);
            return var15 >= 0 && var15 <= 3 ? var15 : null;
         } catch (LinkageError var16) {
            b("NativeN12OverlayLayout.corner linkage", var16);
            return null;
         } catch (IllegalArgumentException var17) {
            ReportOnce.report("NativeN12OverlayLayout.corner invalid", var17);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] d(int var0, double var1, double var3, double var5, double var7, double var9) {
      if (a() && var0 >= -1 && var0 <= 3) {
         try {
            double[] var11 = b(var0, var1, var3, var5, var7, var9);
            return var11 != null && var11.length == 2 ? var11 : null;
         } catch (LinkageError var12) {
            b("NativeN12OverlayLayout.cornerPoint linkage", var12);
            return null;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("NativeN12OverlayLayout.cornerPoint invalid", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double[] e(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (!a()) {
         return null;
      }

      try {
         double[] var7 = c(var0, var1, var2, var3, var4, var5, var6);
         return var7 != null && var7.length == 3 ? var7 : null;
      } catch (LinkageError var8) {
         b("NativeN12OverlayLayout.containerAnchor linkage", var8);
         return null;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("NativeN12OverlayLayout.containerAnchor invalid", var9);
         return null;
      }
   }

   public static Double f(double var0, int var2, double var3, boolean var5, double var6) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var2, var3, var5, var6);
      } catch (LinkageError var9) {
         b("NativeN12OverlayLayout.layerScaleLimit linkage", var9);
         return null;
      }
   }

   public static Boolean g(double var0, int var2, double var3, boolean var5, double var6) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2, var3, var5, var6);
      } catch (LinkageError var9) {
         b("NativeN12OverlayLayout.layerStagger linkage", var9);
         return null;
      }
   }

   public static double[] h(double[] var0, double[] var1, byte[] var2, int var3) {
      if (a() && i(var0, var1, var2, var3)) {
         try {
            double[] var4 = f(var0, var1, var2, var3);
            return var4 != null && var4.length == var3 * 4 ? var4 : null;
         } catch (LinkageError var5) {
            b("NativeN12OverlayLayout.secondColumn linkage", var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12OverlayLayout.secondColumn invalid", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean i(double[] var0, double[] var1, byte[] var2, int var3) {
      if (var0 != null && var1 != null && var2 != null && var3 >= 0 && var3 <= 4096) {
         if (var0.length >= var3 * 4 && var1.length >= var3 && var2.length >= var3) {
            for (int var4 = 0; var4 < var3; var4++) {
               byte var5 = var2[var4];
               if (var5 != 0 && var5 != 1) {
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

   public static byte[] j(double[] var0, int var1, double var2, byte[] var4, double var5) {
      if (a() && k(var0, var1, var4)) {
         try {
            boolean var7 = var4 != null;
            byte[] var8 = var7 ? var4 : new byte[0];
            byte[] var9 = g(var0, var1, var2, var8, var7, var5);
            return l(var9, var1) ? var9 : null;
         } catch (LinkageError var10) {
            b("NativeN12OverlayLayout.declutter linkage", var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12OverlayLayout.declutter invalid", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean k(double[] var0, int var1, byte[] var2) {
      if (var0 != null && var1 >= 0 && var1 <= 4096 && var0.length >= var1 * 4) {
         if (var2 != null) {
            if (var2.length < var1) {
               return false;
            }

            for (int var3 = 0; var3 < var1; var3++) {
               byte var4 = var2[var3];
               if (var4 != 0 && var4 != 1) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean l(byte[] var0, int var1) {
      if (var0 != null && var0.length == var1) {
         for (byte var5 : var0) {
            if (var5 != 0 && var5 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] m(long[] var0, long var1, int var3) {
      if (a() && n(var0)) {
         try {
            int[] var4 = h(var0, var1, var3);
            return var4 != null && var4.length == var0.length ? var4 : null;
         } catch (LinkageError var5) {
            b("NativeN12OverlayLayout.segments linkage", var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12OverlayLayout.segments invalid", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean n(long[] var0) {
      return var0 != null && var0.length <= 1024;
   }

   public static int o(double var0, double var2, double var4, double var6, double var8, double var10, int var12, double var13) {
      return a(var0, var2, var4, var6, var8, var10, var12, var13);
   }

   public static double[] p(int var0, double var1, double var3, double var5, double var7, double var9) {
      return b(var0, var1, var3, var5, var7, var9);
   }

   public static double[] q(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      return c(var0, var1, var2, var3, var4, var5, var6);
   }

   public static double r(double var0, int var2, double var3, boolean var5, double var6) {
      return d(var0, var2, var3, var5, var6);
   }

   public static boolean s(double var0, int var2, double var3, boolean var5, double var6) {
      return e(var0, var2, var3, var5, var6);
   }

   public static double[] t(double[] var0, double[] var1, byte[] var2, int var3) {
      return f(var0, var1, var2, var3);
   }

   public static byte[] u(double[] var0, int var1, double var2, byte[] var4, boolean var5, double var6) {
      return g(var0, var1, var2, var4, var5, var6);
   }

   public static int[] v(long[] var0, long var1, int var3) {
      return h(var0, var1, var3);
   }

   public static native int a(double var0, double var2, double var4, double var6, double var8, double var10, int var12, double var13);

   public static native double[] b(int var0, double var1, double var3, double var5, double var7, double var9);

   public static native double[] c(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6);

   public static native double d(double var0, int var2, double var3, boolean var5, double var6);

   public static native boolean e(double var0, int var2, double var3, boolean var5, double var6);

   public static native double[] f(double[] var0, double[] var1, byte[] var2, int var3);

   public static native byte[] g(double[] var0, int var1, double var2, byte[] var4, boolean var5, double var6);

   public static native int[] h(long[] var0, long var1, int var3);

}
