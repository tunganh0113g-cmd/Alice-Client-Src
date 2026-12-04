package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class iz {
   public static final int a = 16384;
   public static final int b = 4;
   private static final AtomicBoolean c = new AtomicBoolean(false);
private iz() {
   }

   public static boolean a() {
      return dk.b() && !c.ge}

   public static boolean b(double[] var0, double[] var1, double[] var2, byte[] var3, byte[] var4, int[] var5, int[] var6) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null) {
         int var7 = var0.length;
         if (var7 <= 16384 && var1.length == var7 && var2.length == var7 && var3.length == var7 && var4.length == var7 && var5.length == 3 && var6.length == 3) {
            for (int var8 = 0; var8 < var7; var8++) {
               byte var9 = var3[var8];
               byte var10 = var4[var8];
               if (var9 != 0 && var9 != 1 || var10 != 0 && var10 != 1) {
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

   public static boolean c(int[] var0, int var1) {
      if (var0 != null && var0.length >= 8 && var1 >= 0 && var1 <= 16384) {
         if ((var0[0] == 0 || var0[0] == 1) && (var0[1] == 0 || var0[1] == 1) && var0[3] >= 0 && var0[3] <= 4) {
            int var2 = var0[4];
            int var3 = var0[5];
            int var4 = var0[6];
            int var5 = var0[7];
            if (var2 >= 0 && var3 >= 0 && var4 >= 0 && var5 >= 0) {
               long var6 = (long)var2 + var3 + var4 + var5;
               if (var6 <= var1 && var0.length == 8 + (int)var6) {
                  for (int var8 = 8; var8 < var0.length; var8++) {
                     int var9 = var0[var8];
                     if (var9 < 0 || var9 >= var1) {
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
      } else {
         return false;
      }
   }

   public static boolean d(int var0, int var1, int[] var2, int[] var3, byte[] var4) {
      if (var2 == null || var3 == null || var4 == null) {
         return false;
      }

      if (var0 >= 0 && var0 <= 4 && var1 >= 0 && var1 <= 4) {
         if (var2.length == 3 && var3.length == 3 && var4.length == var1) {
            for (byte var8 : var4) {
               if (var8 != 0 && var8 != 1) {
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

   public static boolean e(int[] var0) {
      return var0 != null && var0.length == 8 && (var0[0] == 0 || var0[0] == 1) && var0[1] >= 0 && var0[1] <= 4;
   }

   public static boolean f(int var0, int[] var1, int[] var2, byte[] var3) {
      if (var1 != null && var2 != null && var3 != null) {
         if (var0 >= 0 && var0 <= 4 && var3.length <= 4) {
            if (var1.length == 3 && var2.length == 3) {
               for (byte var7 : var3) {
                  if (var7 != 0 && var7 != 1) {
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

   public static boolean g(int[] var0) {
      return var0 != null && var0.length == 3 && var0[0] >= 0 && var0[0] <= 4 && (var0[2] == 0 || var0[2] == 1);
   }

   public static boolean h(int var0) {
      return var0 >= -1 && var0 <= 4;
   }

   public static int[] i(
      double[] var0, double[] var1, double[] var2, byte[] var3, byte[] var4, double var5, double var7, double var9, int var11, int[] var12, int[] var13
   ) {
      if (a() && b(var0, var1, var2, var3, var4, var12, var13)) {
         try {
            int[] var14 = a(var0, var1, var2, var3, var4, var5, var7, var9, var11, var12, var13);
            return c(var14, var0.length) ? var14 : null;
         } catch (LinkageError var15) {
            c.set(true);
            ReportOnce.report("PlacementApproach.planRefresh native", var15);
            return null;
         } catch (IllegalArgumentException var16) {
            ReportOnce.report("PlacementApproach.planRefresh native", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] j(boolean var0, int var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6, int[] var7, int[] var8, byte[] var9) {
      if (a() && d(var1, var2, var7, var8, var9)) {
         try {
            int[] var10 = b(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
            return e(var10) ? var10 : null;
         } catch (LinkageError var11) {
            c.set(true);
            ReportOnce.report("PlacementApproach.advanceTick native", var11);
            return null;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("PlacementApproach.advanceTick native", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(int var0, boolean var1, boolean var2, int[] var3, int[] var4, byte[] var5) {
      if (a() && f(var0, var3, var4, var5)) {
         try {
            int[] var6 = c(var0, var1, var2, var3, var4, var5);
            return g(var6) ? var6 : null;
         } catch (LinkageError var7) {
            c.set(true);
            ReportOnce.report("PlacementApproach.evaluateStageState native", var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("PlacementApproach.evaluateStageState native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean l(boolean var0, int var1, int var2, boolean var3, boolean var4, double var5, boolean var7) {
      if (a() && h(var1) && h(var2)) {
         try {
            return d(var0, var1, var2, var3, var4, var5, var7);
         } catch (LinkageError var9) {
            c.set(true);
            ReportOnce.report("PlacementApproach.shouldRejectRoute native", var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("PlacementApproach.shouldRejectRoute native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean m(double var0, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2);
      } catch (LinkageError var4) {
         c.set(true);
         ReportOnce.report("PlacementApproach.upperStand native", var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("PlacementApproach.upperStand native", var5);
         return null;
      }
   }

   public static int[] n(
      double[] var0, double[] var1, double[] var2, byte[] var3, byte[] var4, double var5, double var7, double var9, int var11, int[] var12, int[] var13
   ) {
      return a(var0, var1, var2, var3, var4, var5, var7, var9, var11, var12, var13);
   }

   public static int[] o(boolean var0, int var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6, int[] var7, int[] var8, byte[] var9) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static int[] p(int var0, boolean var1, boolean var2, int[] var3, int[] var4, byte[] var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   public static boolean q(boolean var0, int var1, int var2, boolean var3, boolean var4, double var5, boolean var7) {
      return d(var0, var1, var2, var3, var4, var5, var7);
   }

   public static boolean r(double var0, int var2) {
      return e(var0, var2);
   }

   public static native int[] a(
      double[] var0, double[] var1, double[] var2, byte[] var3, byte[] var4, double var5, double var7, double var9, int var11, int[] var12, int[] var13
   );

   public static native int[] b(boolean var0, int var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6, int[] var7, int[] var8, byte[] var9);

   public static native int[] c(int var0, boolean var1, boolean var2, int[] var3, int[] var4, byte[] var5);

   public static native boolean d(boolean var0, int var1, int var2, boolean var3, boolean var4, double var5, boolean var7);

   public static native boolean e(double var0, int var2);

}
