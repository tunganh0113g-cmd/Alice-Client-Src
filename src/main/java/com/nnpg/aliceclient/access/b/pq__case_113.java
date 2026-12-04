package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class pq {
   public static final int a = 17;
   public static final int b = 7;
   public static final int c = 2;
   public static final int d = 6;
   public static final int[] e = new int[]{-25164, -6501889, -11654, -3558401, -6561620};
   public static final double f = 0.18;
   public static final double g = 16.0;
   public static final int h = 15;
   public static final int i = 4096;
   public static final int j = 1000000;
   private static volatile boolean k;
private pq() {
   }

   public static boolean a() {
      return !k && dk.b();
   }

   private static void b(LinkageError var0) {
      k = true;
      ReportOnce.report("NativeN12W2Arraylist.linkage", var0);
   }

   public static boolean c(double var0) {
      return Double.isFinite(var0);
   }

   public static boolean d(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var2 >= 0.0 && var2 <= 10.0;
   }

   public static boolean e(int[] var0, double[] var1) {
      if (var0 == null || var1 == null || var0.length != var1.length) {
         return false;
      }

      if (var0.length > 4096) {
         return false;
      }

      for (int var5 : var0) {
         if (var5 < 0 || var5 > 1000000) {
            return false;
         }
      }

      for (double var10 : var1) {
         if (!Double.isFinite(var10)) {
            return false;
         }
      }

      return true;
   }

   public static boolean f(int var0, int var1, int var2, int var3, int var4, int var5, float var6) {
      return var0 >= 0
         && var0 <= 256
         && var1 >= 0
         && var1 <= 256
         && var2 > 0
         && var2 <= 1000000
         && var3 >= -1000000
         && var3 <= 1000000
         && var4 >= -1000000
         && var4 <= 1000000
         && var5 >= 0
         && var5 <= 1000000
         && Float.isFinite(var6)
         && var6 > 0.0F
         && var6 <= 32.0F;
   }

   public static boolean g(double var0, double var2, double var4) {
      return Double.isFinite(var0)
         && var0 >= 0.0
         && var0 <= 10000.0
         && Double.isFinite(var2)
         && var2 >= 0.0
         && var2 <= 10000.0
         && Double.isFinite(var4)
         && var4 >= 0.0
         && var4 <= 10.0;
   }

   public static boolean h(double[] var0, double[] var1, double var2) {
      if (var0 == null || var1 == null || var0.length != var1.length) {
         return false;
      }

      if (var0.length > 4096) {
         return false;
      }

      if (Double.isFinite(var2) && !(var2 < 0.0) && !(var2 > 10.0)) {
         for (double var7 : var1) {
            if (!Double.isFinite(var7)) {
               return false;
            }
         }

         for (double var12 : var0) {
            if (!Double.isNaN(var12) && (!Double.isFinite(var12) || Math.abs(var12) > 1000000.0)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean i(double[] var0, double[] var1, int[] var2, int var3, int var4) {
      if (var0 != null && var1 != null && var2 != null) {
         int var5 = var0.length;
         if (var5 != var1.length || var5 != var2.length || var5 > 4096) {
            return false;
         }

         if (var3 >= 0 && var3 <= 1000000 && var4 >= -1000000 && var4 <= 1000000) {
            for (int var9 : var2) {
               if (var9 < 0 || var9 > 1000000) {
                  return false;
               }
            }

            for (double var17 : var1) {
               if (!Double.isFinite(var17)) {
                  return false;
               }
            }

            for (double var18 : var0) {
               if (!Double.isFinite(var18) || Math.abs(var18) > 1000000.0) {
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

   public static Double j(double var0) {
      if (a() && c(var0)) {
         try {
            return d(var0);
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalStateException var4) {
            ReportOnce.report("NativeN12W2Arraylist.panic", var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2Arraylist.ease", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double k(double var0) {
      Double var2 = j(var0);
      return var2 != null ? var2 : 1.0 - Math.pow(1.0 - var0, 3.0);
   }

   public static Double l(double var0, boolean var2, double var3) {
      if (a() && d(var0, var3)) {
         try {
            return e(var0, var2, var3);
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalStateException var7) {
            ReportOnce.report("NativeN12W2Arraylist.panic", var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2Arraylist.stepProgress", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double m(double var0, boolean var2, double var3) {
      Double var5 = l(var0, var2, var3);
      if (var5 != null) {
         return var5;
      }

      double var6 = (var2 ? var3 : -var3) / 0.18;
      return Math.max(0.0, Math.min(1.0, var0 + var6));
   }

   public static int[] n(int[] var0, double[] var1) {
      if (a() && e(var0, var1)) {
         try {
            int[] var2 = f(var0, var1);
            if (var2 != null && var2.length == 2 && var2[0] >= 0 && var2[1] >= 17) {
               return var2;
            }

            ReportOnce.report("NativeN12W2Arraylist.contentDimensions result", new IllegalStateException("invalid dimension array"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalStateException var4) {
            ReportOnce.report("NativeN12W2Arraylist.panic", var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2Arraylist.contentDimensions", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double o(int var0, int var1, boolean var2, int var3, int var4, int var5, int var6, float var7) {
      if (a() && f(var0, var1, var3, var4, var5, var6, var7)) {
         try {
            return g(var0, var1, var2, var3, var4, var5, var6, var7);
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalStateException var10) {
            ReportOnce.report("NativeN12W2Arraylist.panic", var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12W2Arraylist.targetIconReserve", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double p(double var0, double var2, double var4) {
      if (a() && g(var0, var2, var4)) {
         try {
            return h(var0, var2, var4);
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalStateException var8) {
            ReportOnce.report("NativeN12W2Arraylist.panic", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12W2Arraylist.stepIconReserve", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double q(double var0, double var2, double var4) {
      Double var6 = p(var0, var2, var4);
      if (var6 != null) {
         return var6;
      }

      double var7 = 1.0 - Math.exp(-var4 * 16.0);
      double var9 = var0 + (var2 - var0) * var7;
      if (Math.abs(var2 - var9) < 0.05) {
         var9 = var2;
      }

      return var9;
   }

   public static Integer r(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalStateException var3) {
         ReportOnce.report("NativeN12W2Arraylist.panic", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2Arraylist.sketchDotColor", var4);
         return null;
      }
   }

   public static int s(int var0) {
      Integer var1 = r(var0);
      if (var1 != null) {
         return var1;
      }

      int var2 = Math.floorMod(var0, e.length);
      return e[var2];
   }

   public static double[] t(double[] var0, double[] var1, double var2) {
      if (a() && h(var0, var1, var2)) {
         try {
            double[] var4 = j(var0, var1, var2);
            if (var4 != null && var4.length == var0.length) {
               return var4;
            }

            ReportOnce.report("NativeN12W2Arraylist.stepRowYs result", new IllegalStateException("invalid stepped row array"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalStateException var6) {
            ReportOnce.report("NativeN12W2Arraylist.panic", var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12W2Arraylist.stepRowYs", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] u(double[] var0, double[] var1, int[] var2, int var3, int var4, boolean var5) {
      if (a() && i(var0, var1, var2, var3, var4)) {
         try {
            int[] var6 = k(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == var0.length * 15) {
               return var6;
            }

            ReportOnce.report("NativeN12W2Arraylist.computeRowLayouts result", new IllegalStateException("invalid row layout array"));
            return null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalStateException var8) {
            ReportOnce.report("NativeN12W2Arraylist.panic", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12W2Arraylist.computeRowLayouts", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int v(double var0) {
      return a(var0);
   }

   public static int w(double var0) {
      return b(var0);
   }

   public static int x(double var0) {
      return c(var0);
   }

   public static double y(double var0) {
      return d(var0);
   }

   public static double z(double var0, boolean var2, double var3) {
      return e(var0, var2, var3);
   }

   public static int[] A(int[] var0, double[] var1) {
      return f(var0, var1);
   }

   public static double B(int var0, int var1, boolean var2, int var3, int var4, int var5, int var6, float var7) {
      return g(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static double C(double var0, double var2, double var4) {
      return h(var0, var2, var4);
   }

   public static int D(int var0) {
      return i(var0);
   }

   public static double[] E(double[] var0, double[] var1, double var2) {
      return j(var0, var1, var2);
   }

   public static int[] F(double[] var0, double[] var1, int[] var2, int var3, int var4, boolean var5) {
      return k(var0, var1, var2, var3, var4, var5);
   }

   public static native int a(double var0);

   public static native int b(double var0);

   public static native int c(double var0);

   public static native double d(double var0);

   public static native double e(double var0, boolean var2, double var3);

   public static native int[] f(int[] var0, double[] var1);

   public static native double g(int var0, int var1, boolean var2, int var3, int var4, int var5, int var6, float var7);

   public static native double h(double var0, double var2, double var4);

   public static native int i(int var0);

   public static native double[] j(double[] var0, double[] var1, double var2);

   public static native int[] k(double[] var0, double[] var1, int[] var2, int var3, int var4, boolean var5);

}
