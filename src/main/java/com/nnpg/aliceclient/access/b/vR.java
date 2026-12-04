package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class vR {
   public static final int a = 16384;
private vR() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static int b(double var0, int var2) {
      if (!a()) {
         return -2;
      }

      try {
         return a(var0, var2);
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12HopperGeometry.sweepRadius linkage", var4);
         return -2;
      }
   }

   public static int[] c(
      int[] var0, double[] var1, int[] var2, byte[] var3, long[] var4, long[] var5, double var6, double var8, double var10, double[] var12, boolean var13
   ) {
      if (a() && e(var0, var1, var2, var3, var4, var5, var12)) {
         try {
            int[] var14 = b(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12, var13);
            return g(var14, var0.length) ? var14 : null;
         } catch (LinkageError var15) {
            ReportOnce.report("NativeN12HopperGeometry.planCandidateFeet linkage", var15);
            return null;
         } catch (RuntimeException var16) {
            ReportOnce.report("NativeN12HopperGeometry.planCandidateFeet invalid", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static long[] d(int[] var0, long[] var1, byte[] var2, int var3) {
      if (a() && f(var0, var1, var2, var3)) {
         try {
            return c(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            ReportOnce.report("NativeN12HopperGeometry.selectAcceptedStands linkage", var5);
            return null;
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeN12HopperGeometry.selectAcceptedStands invalid", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean e(int[] var0, double[] var1, int[] var2, byte[] var3, long[] var4, long[] var5, double[] var6) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null) {
         int var7 = var0.length;
         if (var7 <= 16384 && var1.length == var7 && var2.length == var7 && var3.length == var7 && var4.length == var7) {
            if (var5.length <= 16384 && var6.length <= 98304 && var6.length % 6 == 0) {
               for (byte var11 : var3) {
                  if (var11 != 0 && var11 != 1) {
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
      } else {
         return false;
      }
   }

   public static boolean f(int[] var0, long[] var1, byte[] var2, int var3) {
      if (var0 != null && var1 != null && var2 != null && var3 > 0) {
         int var4 = var0.length;
         int var5 = var1.length;
         if (var4 <= 16384 && var5 <= 16384 && var2.length == var4) {
            for (int var9 : var0) {
               if (var9 < 0 || var9 >= var5) {
                  return false;
               }
            }

            for (byte var13 : var2) {
               if (var13 != 0 && var13 != 1) {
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

   public static boolean g(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 16384 && var0.length <= var1) {
         for (int var5 : var0) {
            if (var5 < 0 || var5 >= var1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int h(double var0, int var2) {
      return a(var0, var2);
   }

   public static int[] i(
      int[] var0, double[] var1, int[] var2, byte[] var3, long[] var4, long[] var5, double var6, double var8, double var10, double[] var12, boolean var13
   ) {
      return b(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12, var13);
   }

   public static long[] j(int[] var0, long[] var1, byte[] var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static native int a(double var0, int var2);

   public static native int[] b(
      int[] var0, double[] var1, int[] var2, byte[] var3, long[] var4, long[] var5, double var6, double var8, double var10, double[] var12, boolean var13
   );

   public static native long[] c(int[] var0, long[] var1, byte[] var2, int var3);

}
