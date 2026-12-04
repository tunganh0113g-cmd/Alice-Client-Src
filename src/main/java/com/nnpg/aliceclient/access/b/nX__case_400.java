package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class nX {
   public static final int a = 4096;
   public static final int b = 4096;
   public static final int c = 64;
   public static final double d = 64.0;
   public static final int e = 9;
   private static volatile boolean f;
   private static volatile rc g;
private nX() {
   }

   public static void a(rc var0) {
      if (!cU.a()) {
         g = var0;
      }
   }

   public static boolean b() {
      return !f && dk.b() || !cU.a() && g != null;
   }

   private static void c(LinkageError var0) {
      f = true;
      ReportOnce.report("NativeN12W2Farm.linkage", var0);
   }

   public static boolean d(int[] var0, double var1, double var3, double var5, double var7) {
      if (!Double.isFinite(var1) || !Double.isFinite(var3) || !Double.isFinite(var5) || !Double.isFinite(var7)) {
         return false;
      } else {
         return !(var7 < 0.0) && !(var7 > 64.0) ? var0 != null && var0.length % 3 == 0 && var0.length / 3 <= 4096 : false;
      }
   }

   public static boolean e(int[] var0, boolean[] var1, int[] var2, double var3, double var5, double var7, int var9) {
      if (!Double.isFinite(var3) || !Double.isFinite(var5) || !Double.isFinite(var7)) {
         return false;
      }

      if (var9 < 0) {
         return false;
      }

      if (var0 != null && var1 != null && var2 != null) {
         if (var0.length % 3 == 0 && var2.length % 3 == 0 && var2.length != 0) {
            int var10 = var0.length / 3;
            int var11 = var2.length / 3;
            return var1.length == var10 && var10 <= 4096 && var11 <= 64;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static Integer f(int var0) {
      if (!f && dk.b()) {
         try {
            return a(var0);
         } catch (LinkageError var2) {
            c(var2);
            return null;
         }
      } else {
         if (!cU.a()) {
            rc var1 = g;
            if (var1 != null) {
               return var1.slotId(var0);
            }
         }

         return null;
      }
   }

   public static Integer g(int var0, int var1) {
      if (!f && dk.b()) {
         try {
            return b(var0, var1);
         } catch (LinkageError var3) {
            c(var3);
            return null;
         }
      } else {
         if (!cU.a()) {
            rc var2 = g;
            if (var2 != null) {
               return var2.remainingDurability(var0, var1);
            }
         }

         return null;
      }
   }

   public static int[] h(int[] var0, double var1, double var3, double var5, double var7) {
      if (!d(var0, var1, var3, var5, var7)) {
         return null;
      }

      if (!f && dk.b()) {
         try {
            int[] var13 = c(var0, var1, var3, var5, var7);
            if (var13 != null && var13.length % 3 == 0) {
               return var13;
            }

            ReportOnce.report("FarmModule.filterAndSort native result", new IllegalStateException("invalid coords array"));
            return null;
         } catch (LinkageError var11) {
            c(var11);
            return null;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("FarmModule.filterAndSort native input", var12);
            return null;
         }
      } else {
         if (!cU.a()) {
            rc var9 = g;
            if (var9 != null) {
               int[] var10 = var9.filterAndSortNearBreakTargets(var0, var1, var3, var5, var7);
               return var10 != null && var10.length % 3 == 0 ? var10 : null;
            }
         }

         return null;
      }
   }

   public static int[] i(int[] var0, boolean[] var1, int[] var2, double var3, double var5, double var7, int var9) {
      if (!e(var0, var1, var2, var3, var5, var7, var9)) {
         return null;
      }

      if (!f && dk.b()) {
         try {
            int[] var14 = d(var0, var1, var2, var3, var5, var7, var9);
            if (var14 != null && var14.length % 3 == 0) {
               return var14;
            }

            ReportOnce.report("FarmModule.sortAndSelect native result", new IllegalStateException("invalid spots array"));
            return null;
         } catch (LinkageError var12) {
            c(var12);
            return null;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("FarmModule.sortAndSelect native input", var13);
            return null;
         }
      } else {
         if (!cU.a()) {
            rc var10 = g;
            if (var10 != null) {
               int[] var11 = var10.sortAndSelectSpots(var0, var1, var2, var3, var5, var7, var9);
               return var11 != null && var11.length % 3 == 0 ? var11 : null;
            }
         }

         return null;
      }
   }

   public static native int a(int var0);

   public static native int b(int var0, int var1);

   public static native int[] c(int[] var0, double var1, double var3, double var5, double var7);

   public static native int[] d(int[] var0, boolean[] var1, int[] var2, double var3, double var5, double var7, int var9);

}
