package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class fH {
   public static final int a = 16384;
private fH() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int[] var0) {
      return var0 != null && var0.length <= 49152 && var0.length % 3 == 0;
   }

   public static boolean c(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 16384) {
         if (var0.length != 0 && var0.length <= var1) {
            for (int var5 : var0) {
               if (var5 < 0 || var5 >= var1) {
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

   public static Long d(int var0, int var1, int var2) {
      if (var2 != 0 && a()) {
         try {
            return a(var0, var1, var2);
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("LargeBuildMovement.tileKey native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer e(int var0, int var1, int var2, int var3, int var4) {
      if (var4 != 0 && a()) {
         try {
            return b(var0, var1, var2, var3, var4);
         } catch (LinkageError | IllegalArgumentException var6) {
            ReportOnce.report("LargeBuildMovement.tileDistance native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean f(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3, var4, var5, var6, var8);
      } catch (LinkageError | IllegalArgumentException var11) {
         ReportOnce.report("LargeBuildMovement.reaches native", var11);
         return null;
      }
   }

   public static int g(int var0, int var1, int var2, int[] var3, double var4, double var6) {
      if (a() && b(var3)) {
         try {
            int var8 = d(var0, var1, var2, var3, var4, var6);
            return var8 >= 0 ? var8 : -1;
         } catch (LinkageError | IllegalArgumentException var9) {
            ReportOnce.report("LargeBuildMovement.coverage native", var9);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] h(int[] var0, int[] var1, double var2, double var4, double var6) {
      if (a() && b(var0) && b(var1)) {
         int var8 = var0.length / 3;
         if (var8 >= 2 && var1.length != 0) {
            try {
               int[] var9 = e(var0, var1, var2, var4, var6);
               if (var9 != null && var9.length == 0) {
                  return var9;
               }

               if (c(var9, var8)) {
                  return var9;
               }

               ReportOnce.report("LargeBuildMovement.rankByCoverage result", new IllegalStateException("invalid native stand order"));
               return null;
            } catch (LinkageError | IllegalArgumentException var10) {
               ReportOnce.report("LargeBuildMovement.rankByCoverage native", var10);
               return null;
            }
         } else {
            return new int[0];
         }
      } else {
         return null;
      }
   }

   public static Boolean i(int var0, int var1, int var2, int var3, int var4, int var5, int[] var6, double var7, double var9) {
      if (a() && b(var6)) {
         try {
            return f(var0, var1, var2, var3, var4, var5, var6, var7, var9);
         } catch (LinkageError | IllegalArgumentException var12) {
            ReportOnce.report("LargeBuildMovement.retainEndpoint native", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean j(int var0, int var1, int var2, int var3, int var4, int var5, double var6) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1, var2, var3, var4, var5, var6);
      } catch (LinkageError | IllegalArgumentException var9) {
         ReportOnce.report("LargeBuildMovement.nearChange native", var9);
         return null;
      }
   }

   public static int k(int var0, int var1, int var2, int var3, boolean var4, int var5, int var6, int var7, int var8, boolean var9) {
      if (!a()) {
         return -1;
      }

      try {
         int var10 = h(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         return var10 >= 0 && var10 <= 2 ? var10 : -1;
      } catch (LinkageError | IllegalArgumentException var11) {
         ReportOnce.report("LargeBuildMovement.zoneTierLocal native", var11);
         return -1;
      }
   }

   public static Double l(
      int var0,
      int var1,
      int var2,
      boolean var3,
      int var4,
      boolean var5,
      int var6,
      int var7,
      int var8,
      int var9,
      boolean var10,
      boolean var11,
      int var12,
      int var13,
      int var14,
      double var15,
      double var17,
      boolean var19,
      int var20,
      int var21,
      int var22
   ) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var17, var19, var20, var21, var22);
      } catch (LinkageError | IllegalArgumentException var24) {
         ReportOnce.report("LargeBuildMovement.planBiasKey native", var24);
         return null;
      }
   }

   public static long m(int var0, int var1, int var2) {
      return a(var0, var1, var2);
   }

   public static int n(int var0, int var1, int var2, int var3, int var4) {
      return b(var0, var1, var2, var3, var4);
   }

   public static boolean o(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8) {
      return c(var0, var1, var2, var3, var4, var5, var6, var8);
   }

   public static int p(int var0, int var1, int var2, int[] var3, double var4, double var6) {
      return d(var0, var1, var2, var3, var4, var6);
   }

   public static int[] q(int[] var0, int[] var1, double var2, double var4, double var6) {
      return e(var0, var1, var2, var4, var6);
   }

   public static boolean r(int var0, int var1, int var2, int var3, int var4, int var5, int[] var6, double var7, double var9) {
      return f(var0, var1, var2, var3, var4, var5, var6, var7, var9);
   }

   public static boolean s(int var0, int var1, int var2, int var3, int var4, int var5, double var6) {
      return g(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int t(int var0, int var1, int var2, int var3, boolean var4, int var5, int var6, int var7, int var8, boolean var9) {
      return h(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static double u(
      int var0,
      int var1,
      int var2,
      boolean var3,
      int var4,
      boolean var5,
      int var6,
      int var7,
      int var8,
      int var9,
      boolean var10,
      boolean var11,
      int var12,
      int var13,
      int var14,
      double var15,
      double var17,
      boolean var19,
      int var20,
      int var21,
      int var22
   ) {
      return i(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var17, var19, var20, var21, var22);
   }

   public static native long a(int var0, int var1, int var2);

   public static native int b(int var0, int var1, int var2, int var3, int var4);

   public static native boolean c(int var0, int var1, int var2, int var3, int var4, int var5, double var6, double var8);

   public static native int d(int var0, int var1, int var2, int[] var3, double var4, double var6);

   public static native int[] e(int[] var0, int[] var1, double var2, double var4, double var6);

   public static native boolean f(int var0, int var1, int var2, int var3, int var4, int var5, int[] var6, double var7, double var9);

   public static native boolean g(int var0, int var1, int var2, int var3, int var4, int var5, double var6);

   public static native int h(int var0, int var1, int var2, int var3, boolean var4, int var5, int var6, int var7, int var8, boolean var9);

   public static native double i(
      int var0,
      int var1,
      int var2,
      boolean var3,
      int var4,
      boolean var5,
      int var6,
      int var7,
      int var8,
      int var9,
      boolean var10,
      boolean var11,
      int var12,
      int var13,
      int var14,
      double var15,
      double var17,
      boolean var19,
      int var20,
      int var21,
      int var22
   );

}
