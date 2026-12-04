package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class jI {
   public static final int a = 8;
   public static final int b = 256;
   public static final int c = 200;
   public static final int d = 600;
   public static final int e = 40;
   public static final int f = 196608;
   private static volatile boolean g;
private jI() {
   }

   public static boolean a() {
      return !g && dk.b();
   }

   private static void b(LinkageError var0) {
      g = true;
      ReportOnce.report("NativeN12UpperLayer.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length <= 196608 && var0.length % 3 == 0;
   }

   public static boolean d(int[] var0, int var1, int var2, int var3) {
      if (var0 != null && var1 >= 0 && var3 >= 0) {
         int var4 = Math.max(0, Math.min(8, var2));
         int var5 = Math.max(0, 256 - var3);
         if (var0.length > Math.min(var4, var5)) {
            return false;
         }

         int var6 = -1;

         for (int var10 : var0) {
            if (var10 <= var6 || var10 >= var1) {
               return false;
            }

            var6 = var10;
         }

         return true;
      } else {
         return false;
      }
   }

   public static Boolean e(boolean var0, boolean var1, boolean var2, boolean var3, int var4, int var5, long var6, long var8, double var10, double var12) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12);
      } catch (LinkageError var15) {
         b(var15);
         return null;
      }
   }

   public static Boolean f(boolean var0, boolean var1, boolean var2, double var3, int var5) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var5);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      }
   }

   public static Boolean g(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      }
   }

   public static int[] h(int[] var0, int var1, int var2, int var3, boolean var4, int var5, int var6, int var7) {
      if (a() && c(var0)) {
         try {
            int[] var8 = d(var0, var1, var2, var3, var4, var5, var6, var7);
            return c(var8) && var8.length <= var0.length ? var8 : null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12UpperLayer.filterUnaffectedCoords", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(int[] var0, int[] var1, int[] var2, int var3, int var4) {
      if (a() && var3 >= 0 && c(var0) && c(var1) && c(var2)) {
         try {
            int[] var5 = e(var0, var1, var2, var3, var4);
            return d(var5, var0.length / 3, var4, var3) ? var5 : null;
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12UpperLayer.selectNextBatch", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean j(boolean var0, boolean var1, int var2, boolean var3, int[] var4, int[] var5, int[] var6) {
      if (a() && var2 >= 0 && c(var4) && c(var5) && c(var6)) {
         try {
            return f(var0, var1, var2, var3, var4, var5, var6);
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12UpperLayer.searchComplete", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static long[] k(
      boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, long var7, long var9, int var11, int var12, int var13
   ) {
      if (a() && var11 >= 0 && var12 >= 0 && var13 >= 0) {
         try {
            long[] var14 = g(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var12, var13);
            return var14 != null && var14.length == 6 ? var14 : null;
         } catch (LinkageError var15) {
            b(var15);
            return null;
         } catch (IllegalArgumentException var16) {
            ReportOnce.report("NativeN12UpperLayer.stepTick", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean l(boolean var0, boolean var1, int var2) {
      if (a() && var2 >= 0) {
         try {
            return h(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12UpperLayer.shouldRearmOnCompletion", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean m(boolean var0, boolean var1, boolean var2, boolean var3, int var4, int var5, long var6, long var8, double var10, double var12) {
      return a(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12);
   }

   public static boolean n(boolean var0, boolean var1, boolean var2, double var3, int var5) {
      return b(var0, var1, var2, var3, var5);
   }

   public static boolean o(int var0, int var1, int var2, int var3, int var4, int var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   public static int[] p(int[] var0, int var1, int var2, int var3, boolean var4, int var5, int var6, int var7) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int[] q(int[] var0, int[] var1, int[] var2, int var3, int var4) {
      return e(var0, var1, var2, var3, var4);
   }

   public static boolean r(boolean var0, boolean var1, int var2, boolean var3, int[] var4, int[] var5, int[] var6) {
      return f(var0, var1, var2, var3, var4, var5, var6);
   }

   public static long[] s(
      boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, long var7, long var9, int var11, int var12, int var13
   ) {
      return g(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var12, var13);
   }

   public static boolean t(boolean var0, boolean var1, int var2) {
      return h(var0, var1, var2);
   }

   public static native boolean a(boolean var0, boolean var1, boolean var2, boolean var3, int var4, int var5, long var6, long var8, double var10, double var12);

   public static native boolean b(boolean var0, boolean var1, boolean var2, double var3, int var5);

   public static native boolean c(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native int[] d(int[] var0, int var1, int var2, int var3, boolean var4, int var5, int var6, int var7);

   public static native int[] e(int[] var0, int[] var1, int[] var2, int var3, int var4);

   public static native boolean f(boolean var0, boolean var1, int var2, boolean var3, int[] var4, int[] var5, int[] var6);

   public static native long[] g(
      boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, long var7, long var9, int var11, int var12, int var13
   );

   public static native boolean h(boolean var0, boolean var1, int var2);

}
