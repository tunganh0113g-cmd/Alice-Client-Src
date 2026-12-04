package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class eD {
   public static final int a = 65536;
   public static final int b = 4096;
   public static final int c = 0;
   public static final int d = 1;
   public static final int e = 2;
private eD() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 <= 2;
   }

   public static boolean c(long[] var0, double[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         if (var4 <= 65536 && var1.length == var4 && var2.length == var4 && var3.length == var4) {
            for (int var8 : var2) {
               if (!b(var8)) {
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

   public static boolean d(long[] var0, double[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         return var2 <= 65536 && var1.length == var2;
      } else {
         return false;
      }
   }

   public static boolean e(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var0.length <= var1) {
         boolean[] var2 = new boolean[var1];

         for (int var6 : var0) {
            if (var6 < 0 || var6 >= var1 || var2[var6]) {
               return false;
            }

            var2[var6] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean f(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null) {
         int var7 = var0.length;
         if (var7 <= 4096
            && var1.length == var7
            && var2.length == var7
            && var3.length == var7
            && var4.length == var7
            && var5.length == var7
            && var6.length == var7) {
            for (int var11 : var5) {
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
   }

   public static boolean g(int[] var0, int var1) {
      if (var0 != null && var0.length == var1) {
         for (int var5 : var0) {
            if (var5 != 0 && var5 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] h(long[] var0, double[] var1, int[] var2, int[] var3) {
      if (a() && c(var0, var1, var2, var3)) {
         try {
            int[] var4 = a(var0, var1, var2, var3);
            return e(var4, var0.length) ? var4 : null;
         } catch (LinkageError | IllegalArgumentException var5) {
            ReportOnce.report("SupplyTrip.rank native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(long[] var0, double[] var1, int[] var2, int[] var3, int var4) {
      if (a() && c(var0, var1, var2, var3)) {
         try {
            int[] var5 = b(var0, var1, var2, var3, var4);
            return e(var5, var0.length) ? var5 : null;
         } catch (LinkageError | IllegalArgumentException var6) {
            ReportOnce.report("SupplyTrip.rankDeposit native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] j(long[] var0, double[] var1) {
      if (a() && d(var0, var1)) {
         try {
            int[] var2 = c(var0, var1);
            return e(var2, var0.length) && var2.length == var0.length ? var2 : null;
         } catch (LinkageError | IllegalArgumentException var3) {
            ReportOnce.report("SupplyTrip.selectSurvey native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean k(int[] var0) {
      if (a() && var0 != null && var0.length <= 65536) {
         try {
            return d(var0);
         } catch (LinkageError | IllegalArgumentException var2) {
            ReportOnce.report("SupplyTrip.sweepOnly native", var2);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean l(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         return var4 <= 4096 && var1.length == var4 && var2.length == var4 && var3.length == var4;
      } else {
         return false;
      }
   }

   public static Boolean m(boolean var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5) {
      if (a() && l(var1, var2, var3, var4)) {
         try {
            return e(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError | IllegalArgumentException var7) {
            ReportOnce.report("SupplyTrip.canReceiveSlots native", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] n(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6, int var7) {
      if (a() && f(var0, var1, var2, var3, var4, var5, var6)) {
         try {
            int[] var8 = f(var0, var1, var2, var3, var4, var5, var6, var7);
            return g(var8, var0.length) ? var8 : null;
         } catch (LinkageError | IllegalArgumentException var9) {
            ReportOnce.report("SupplyTrip.canReceive native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] o(long[] var0, double[] var1, int[] var2, int[] var3) {
      return a(var0, var1, var2, var3);
   }

   public static int[] p(long[] var0, double[] var1, int[] var2, int[] var3, int var4) {
      return b(var0, var1, var2, var3, var4);
   }

   public static int[] q(long[] var0, double[] var1) {
      return c(var0, var1);
   }

   public static boolean r(int[] var0) {
      return d(var0);
   }

   public static boolean s(boolean var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5) {
      return e(var0, var1, var2, var3, var4, var5);
   }

   public static int[] t(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6, int var7) {
      return f(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static native int[] a(long[] var0, double[] var1, int[] var2, int[] var3);

   public static native int[] b(long[] var0, double[] var1, int[] var2, int[] var3, int var4);

   public static native int[] c(long[] var0, double[] var1);

   public static native boolean d(int[] var0);

   public static native boolean e(boolean var0, int[] var1, int[] var2, int[] var3, int[] var4, int var5);

   public static native int[] f(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6, int var7);

}
