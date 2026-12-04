package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class lZ {
   public static final int a = 6;
   public static final int b = 16384;
private lZ() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int[] var0) {
      return var0 != null && var0.length == 6;
   }

   public static boolean c(int[] var0, int[] var1) {
      if (b(var0) && var1 != null) {
         int var2 = var1.length;
         return var2 <= 49152 && var2 % 3 == 0;
      } else {
         return false;
      }
   }

   public static boolean d(int[] var0, int[] var1, byte[] var2) {
      if (b(var0) && var1 != null && var2 != null) {
         int var3 = var2.length;
         if (var3 <= 16384 && var1.length == var3 * 3) {
            for (byte var7 : var2) {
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
   }

   public static boolean e(byte[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 16384 && var0.length == var1) {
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

   public static Boolean f(int[] var0, int var1, int var2, int var3) {
      if (a() && b(var0)) {
         try {
            return a(var1, var2, var3, var0[0], var0[1], var0[2], var0[3], var0[4], var0[5]);
         } catch (LinkageError | IllegalArgumentException var5) {
            ReportOnce.report("SupplyZone.glassForbidden native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean g(int[] var0, int var1, int var2, int var3) {
      if (a() && b(var0)) {
         try {
            return b(var1, var2, var3, var0[0], var0[1], var0[2], var0[3], var0[4], var0[5]);
         } catch (LinkageError | IllegalArgumentException var5) {
            ReportOnce.report("SupplyZone.isSupplyFloor native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean h(int[] var0, int[] var1) {
      if (a() && b(var0) && b(var1)) {
         try {
            return c(var0[0], var0[1], var0[2], var0[3], var0[4], var0[5], var1[0], var1[1], var1[2], var1[3], var1[4], var1[5]);
         } catch (LinkageError | IllegalArgumentException var3) {
            ReportOnce.report("SupplyZone.boundsEqual native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] i(int[] var0, int[] var1) {
      if (a() && c(var0, var1)) {
         try {
            byte[] var2 = d(var0, var1);
            return e(var2, var1.length / 3) ? var2 : null;
         } catch (LinkageError | IllegalArgumentException var3) {
            ReportOnce.report("SupplyZone.glassForbiddenBatch native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] j(int[] var0, int[] var1, byte[] var2) {
      if (a() && d(var0, var1, var2)) {
         try {
            byte[] var3 = e(var0, var1, var2);
            return e(var3, var2.length) ? var3 : null;
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("SupplyZone.standsOnSupplyBatch native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean k(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return a(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean l(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean m(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public static byte[] n(int[] var0, int[] var1) {
      return d(var0, var1);
   }

   public static byte[] o(int[] var0, int[] var1, byte[] var2) {
      return e(var0, var1, var2);
   }

   public static native boolean a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

   public static native boolean b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

   public static native boolean c(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11);

   public static native byte[] d(int[] var0, int[] var1);

   public static native byte[] e(int[] var0, int[] var1, byte[] var2);

}
