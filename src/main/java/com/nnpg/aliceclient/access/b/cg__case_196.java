package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class cg {
   public static final int a = 6;
   public static final int b = 4096;
private cg() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 < 6;
   }

   public static boolean c(int var0) {
      return var0 >= 2 && var0 < 6;
   }

   public static boolean d(double[] var0) {
      return var0 != null && var0.length % 3 == 0 && var0.length / 3 <= 4096;
   }

   public static boolean e(byte[] var0, int var1) {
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

   public static Boolean f(int var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      if (a() && b(var0)) {
         try {
            return a(var0, var1, var3, var5, var7, var9, var11);
         } catch (LinkageError | IllegalArgumentException var14) {
            ReportOnce.report("RedstonePlacementFacing.known native", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean g(int var0, double var1, double var3, double var5, double var7) {
      if (a() && b(var0)) {
         try {
            return b(var0, var1, var3, var5, var7);
         } catch (LinkageError | IllegalArgumentException var10) {
            ReportOnce.report("RedstonePlacementFacing.allowsDirection native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean h(int var0, boolean var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (a() && b(var0)) {
         try {
            return c(var0, var1, var2, var4, var6, var8, var10, var12);
         } catch (LinkageError | IllegalArgumentException var15) {
            ReportOnce.report("RedstonePlacementFacing.allowsGate native", var15);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean i(int var0, double var1, double var3, double var5, double var7) {
      if (a() && c(var0)) {
         try {
            return d(var0, var1, var3, var5, var7);
         } catch (LinkageError | IllegalArgumentException var10) {
            ReportOnce.report("RedstonePlacementFacing.needsHandshake native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Float j(int var0) {
      if (a() && c(var0)) {
         try {
            float var1 = e(var0);
            return Float.isFinite(var1) ? var1 : null;
         } catch (LinkageError | IllegalArgumentException var2) {
            ReportOnce.report("RedstonePlacementFacing.facingYaw native", var2);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] k(int var0, boolean var1, boolean var2, double var3, double var5, double var7, double[] var9) {
      if (a() && b(var0) && d(var9)) {
         try {
            byte[] var10 = f(var0, var1, var2, var3, var5, var7, var9);
            return e(var10, var9.length / 3) ? var10 : null;
         } catch (LinkageError | IllegalArgumentException var11) {
            ReportOnce.report("RedstonePlacementFacing.allowsBatch native", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean l(int var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      return a(var0, var1, var3, var5, var7, var9, var11);
   }

   public static boolean m(int var0, double var1, double var3, double var5, double var7) {
      return b(var0, var1, var3, var5, var7);
   }

   public static boolean n(int var0, boolean var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      return c(var0, var1, var2, var4, var6, var8, var10, var12);
   }

   public static boolean o(int var0, double var1, double var3, double var5, double var7) {
      return d(var0, var1, var3, var5, var7);
   }

   public static float p(int var0) {
      return e(var0);
   }

   public static byte[] q(int var0, boolean var1, boolean var2, double var3, double var5, double var7, double[] var9) {
      return f(var0, var1, var2, var3, var5, var7, var9);
   }

   public static native boolean a(int var0, double var1, double var3, double var5, double var7, double var9, double var11);

   public static native boolean b(int var0, double var1, double var3, double var5, double var7);

   public static native boolean c(int var0, boolean var1, double var2, double var4, double var6, double var8, double var10, double var12);

   public static native boolean d(int var0, double var1, double var3, double var5, double var7);

   public static native float e(int var0);

   public static native byte[] f(int var0, boolean var1, boolean var2, double var3, double var5, double var7, double[] var9);

}
