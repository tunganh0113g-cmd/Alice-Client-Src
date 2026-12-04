package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class my {
   public static final int a = 16384;
   public static final int b = 486;
private my() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int var0) {
      return (var0 & -32) == 0;
   }

   public static boolean c(int[] var0, int var1) {
      if (var0 != null && b(var1)) {
         int var2 = Integer.bitCount(var1);
         if (var0.length != var2) {
            return false;
         }

         int var3 = 0;
         int[] var4 = var0;
         int var5 = var4.length;
         int var6 = 0;

         while (var6 < var5) {
            int var7 = var4[var6];
            if (var7 >= 0 && var7 < 5) {
               int var8 = 1 << var7;
               if ((var1 & var8) != 0 && (var3 & var8) == 0) {
                  var3 |= var8;
                  var6++;
                  continue;
               }

               return false;
            }

            return false;
         }

         return var3 == var1;
      } else {
         return false;
      }
   }

   public static int[] d(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (a() && b(var6)) {
         try {
            int[] var7 = a(var0, var1, var2, var3, var4, var5, var6);
            return c(var7, var6) ? var7 : null;
         } catch (LinkageError | IllegalArgumentException var8) {
            ReportOnce.report("FloatingSupportPlanner.supportCandidates native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean e(byte[] var0, byte[] var1) {
      if (var0 != null && var1 != null && var0.length == 486 && var1.length == 486) {
         for (int var2 = 0; var2 < 486; var2++) {
            byte var3 = var0[var2];
            byte var4 = var1[var2];
            if (var3 != 0 && var3 != 1 || var4 != 0 && var4 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean f(int[] var0, int var1) {
      if (var0 != null && var0.length % 3 == 0) {
         int var2 = var0.length / 3;
         int var3 = var1 >= 4 ? 4 : Math.max(0, Math.min(var1, 3));
         return var2 <= var3;
      } else {
         return false;
      }
   }

   public static int[] g(int var0, int var1, int var2, int var3, int var4, int var5, int var6, byte[] var7, byte[] var8) {
      if (a() && e(var7, var8)) {
         try {
            int[] var9 = b(var0, var1, var2, var3, var4, var5, var6, var7, var8);
            return f(var9, var6) ? var9 : null;
         } catch (LinkageError | IllegalArgumentException var10) {
            ReportOnce.report("FloatingSupportPlanner.supportChain native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean h(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         return var4 <= 16384 && var1.length == var4 && var2.length == var4 && var3.length == var4;
      } else {
         return false;
      }
   }

   public static boolean i(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 16384 && var0.length == var1) {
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

   public static int[] j(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5, int var6) {
      if (a() && h(var0, var1, var2, var3)) {
         try {
            int[] var7 = c(var0, var1, var2, var3, var4, var5, var6);
            return i(var7, var0.length) ? var7 : null;
         } catch (LinkageError | IllegalArgumentException var8) {
            ReportOnce.report("FloatingSupportPlanner.rankCells native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean k(int[] var0) {
      return var0 != null && var0.length <= 49152 && var0.length % 3 == 0;
   }

   public static Boolean l(double var0, double var2, double var4, int[] var6, double var7) {
      if (a() && k(var6)) {
         try {
            return d(var0, var2, var4, var6, var7);
         } catch (LinkageError | IllegalArgumentException var10) {
            ReportOnce.report("FloatingSupportPlanner.linksWithinReach native", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean m(byte[] var0) {
      if (var0 != null && var0.length <= 16384) {
         for (byte var4 : var0) {
            if (var4 != -1 && (var4 < 0 || var4 > 3)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Integer n(byte[] var0) {
      if (a() && m(var0)) {
         try {
            int var1 = e(var0);
            return var1 >= -1 && var1 < var0.length ? var1 : null;
         } catch (LinkageError | IllegalArgumentException var2) {
            ReportOnce.report("FloatingSupportPlanner.temporaryGlass native", var2);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean o(int[] var0) {
      return var0 != null && var0.length <= 16384;
   }

   public static Integer p(int[] var0) {
      if (a() && o(var0)) {
         try {
            int var1 = f(var0);
            return var1 >= -1 && var1 < var0.length ? var1 : null;
         } catch (LinkageError | IllegalArgumentException var2) {
            ReportOnce.report("FloatingSupportPlanner.mostCarried native", var2);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Long q(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0);
      } catch (LinkageError | IllegalArgumentException var2) {
         ReportOnce.report("FloatingSupportPlanner.backoff native", var2);
         return null;
      }
   }

   public static Boolean r(int var0, long var1, long var3, long var5, long var7) {
      if (!a()) {
         return null;
      }

      try {
         return h(var0, var1, var3, var5, var7);
      } catch (LinkageError | IllegalArgumentException var10) {
         ReportOnce.report("FloatingSupportPlanner.Ledger.mayStart native", var10);
         return null;
      }
   }

   public static long[] s(int var0, long var1) {
      if (!a()) {
         return null;
      }

      try {
         long[] var3 = i(var0, var1);
         return var3 != null && var3.length == 2 ? var3 : null;
      } catch (LinkageError | IllegalArgumentException var4) {
         ReportOnce.report("FloatingSupportPlanner.Ledger.probeMissed native", var4);
         return null;
      }
   }

   public static long[] t(int var0, long var1, long var3, long var5, long var7, boolean var9) {
      if (!a()) {
         return null;
      }

      try {
         long[] var10 = j(var0, var1, var3, var5, var7, var9);
         return var10 != null && var10.length == 2 ? var10 : null;
      } catch (LinkageError | IllegalArgumentException var11) {
         ReportOnce.report("FloatingSupportPlanner.Ledger.ended native", var11);
         return null;
      }
   }

   public static Boolean u(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (!a()) {
         return null;
      }

      try {
         return k(var0, var1, var2, var3, var4, var5, var6);
      } catch (LinkageError | IllegalArgumentException var8) {
         ReportOnce.report("FloatingSupportPlanner.Ledger.clearMissesNear native", var8);
         return null;
      }
   }

   public static int[] v(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] w(int var0, int var1, int var2, int var3, int var4, int var5, int var6, byte[] var7, byte[] var8) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int[] x(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5, int var6) {
      return c(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean y(double var0, double var2, double var4, int[] var6, double var7) {
      return d(var0, var2, var4, var6, var7);
   }

   public static int z(byte[] var0) {
      return e(var0);
   }

   public static int A(int[] var0) {
      return f(var0);
   }

   public static long B(int var0) {
      return g(var0);
   }

   public static boolean C(int var0, long var1, long var3, long var5, long var7) {
      return h(var0, var1, var3, var5, var7);
   }

   public static long[] D(int var0, long var1) {
      return i(var0, var1);
   }

   public static long[] E(int var0, long var1, long var3, long var5, long var7, boolean var9) {
      return j(var0, var1, var3, var5, var7, var9);
   }

   public static boolean F(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return k(var0, var1, var2, var3, var4, var5, var6);
   }

   public static native int[] a(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static native int[] b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, byte[] var7, byte[] var8);

   public static native int[] c(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5, int var6);

   public static native boolean d(double var0, double var2, double var4, int[] var6, double var7);

   public static native int e(byte[] var0);

   public static native int f(int[] var0);

   public static native long g(int var0);

   public static native boolean h(int var0, long var1, long var3, long var5, long var7);

   public static native long[] i(int var0, long var1);

   public static native long[] j(int var0, long var1, long var3, long var5, long var7, boolean var9);

   public static native boolean k(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

}
