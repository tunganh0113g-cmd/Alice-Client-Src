package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class rp {
   public static final int a = -1;
   public static final int b = 4096;
   public static final int c = 1;
   public static final int d = 2;
   public static final int e = 4;
   public static final int f = 8;
   public static final int g = 16;
   public static final int h = 32;
   public static final int i = 64;
   public static final int j = 128;
   public static final int k = 256;
   public static final int l = 512;
   public static final int m = 1024;
   public static final int n = 2048;
   public static final int o = 4096;
   public static final int p = 1;
   public static final int q = 2;
   public static final int r = 4;
   public static final int s = 8;
   private static volatile boolean t;
private rp() {
   }

   public static boolean a() {
      return !t && dk.b();
   }

   private static void b(LinkageError var0) {
      t = true;
      ReportOnce.report("NativeN12Xray.linkage", var0);
   }

   public static int c(boolean var0, boolean var1, boolean var2, int var3, int var4, boolean var5, boolean var6) {
      if (a()) {
         try {
            return a(var0, var1, var2, var3, var4, var5, var6);
         } catch (LinkageError var8) {
            b(var8);
         }
      }

      return q(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean d(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (a()) {
         try {
            return b(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         }
      }

      return r(var0, var1, var2, var3);
   }

   public static boolean e(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (a()) {
         try {
            return c(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError var7) {
            b(var7);
         }
      }

      return s(var0, var1, var2, var3, var4, var5);
   }

   public static boolean f(int var0) {
      if (a()) {
         try {
            return d(var0);
         } catch (LinkageError var2) {
            b(var2);
         }
      }

      return t(var0);
   }

   public static int g(int var0, int var1) {
      if (a()) {
         try {
            return e(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         }
      }

      return u(var0, var1);
   }

   public static int[] h(int[] var0, int var1) {
      if (!j(var0)) {
         return null;
      }

      if (a()) {
         try {
            int[] var2 = f(var0, var1);
            if (var2 != null && var2.length == var0.length) {
               return var2;
            }
         } catch (LinkageError var3) {
            b(var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12Xray.withAlphaBatch", var4);
         }
      }

      return v(var0, var1);
   }

   public static int[] i(int[] var0, int var1, int var2) {
      if (!k(var0)) {
         return null;
      }

      if (a()) {
         try {
            int[] var3 = g(var0, var1, var2);
            if (var3 != null && var3.length == var0.length) {
               return var3;
            }
         } catch (LinkageError var4) {
            b(var4);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12Xray.evaluateRulesBatch", var5);
         }
      }

      return w(var0, var1, var2);
   }

   public static boolean j(int[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static boolean k(int[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static int l(
      boolean var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12
   ) {
      short var13 = 0;
      if (var0) {
         var13 |= 1;
      }

      if (var1) {
         var13 |= 2;
      }

      if (var2) {
         var13 |= 4;
      }

      if (var3) {
         var13 |= 8;
      }

      if (var4) {
         var13 |= 16;
      }

      if (var5) {
         var13 |= 32;
      }

      if (var6) {
         var13 |= 64;
      }

      if (var7) {
         var13 |= 128;
      }

      if (var8) {
         var13 |= 256;
      }

      if (var9) {
         var13 |= 512;
      }

      if (var10) {
         var13 |= 1024;
      }

      if (var11) {
         var13 |= 2048;
      }

      if (var12) {
         var13 |= 4096;
      }

      return var13;
   }

   public static boolean m(int var0) {
      return (var0 & 1) != 0;
   }

   public static boolean n(int var0) {
      return (var0 & 2) != 0;
   }

   public static boolean o(int var0) {
      return (var0 & 4) != 0;
   }

   public static int p(int var0) {
      return var0 >> 8;
   }

   public static int q(boolean var0, boolean var1, boolean var2, int var3, int var4, boolean var5, boolean var6) {
      if (var1 && var2) {
         if (var5) {
            return 0;
         } else {
            return var0 ? var4 : var3;
         }
      } else if (var0 && !var1 && var6) {
         return var5 ? 0 : var4;
      } else {
         return -1;
      }
   }

   public static boolean r(boolean var0, boolean var1, boolean var2, boolean var3) {
      return !var0 || var1 && var2 && !var3;
   }

   public static boolean s(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return !var0 && !var1 ? var2 || var3 || var4 || var5 : var0;
   }

   public static boolean t(int var0) {
      return var0 > 0 && var0 < 255;
   }

   public static int u(int var0, int var1) {
      return var0 & 16777215 | Math.clamp(var1, 0, 255) << 24;
   }

   public static int[] v(int[] var0, int var1) {
      if (!j(var0)) {
         return null;
      }

      int var2 = Math.clamp(var1, 0, 255) << 24;
      int[] var3 = new int[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         var3[var4] = var0[var4] & 16777215 | var2;
      }

      return var3;
   }

   public static int[] w(int[] var0, int var1, int var2) {
      if (!k(var0)) {
         return null;
      }

      int[] var3 = new int[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         int var5 = var0[var4];
         boolean var6 = (var5 & 1) != 0;
         boolean var7 = (var5 & 2) != 0;
         boolean var8 = (var5 & 4) != 0;
         boolean var9 = (var5 & 8) != 0;
         boolean var10 = (var5 & 16) != 0;
         boolean var11 = (var5 & 32) != 0;
         boolean var12 = (var5 & 64) != 0;
         boolean var13 = (var5 & 128) != 0;
         boolean var14 = (var5 & 256) != 0;
         boolean var15 = (var5 & 512) != 0;
         boolean var16 = (var5 & 1024) != 0;
         boolean var17 = (var5 & 2048) != 0;
         boolean var18 = (var5 & 4096) != 0;
         boolean var19 = r(var10, var11, var12, var13);
         int var20 = q(var6, var7, var8, var1, var2, var9, var19);
         boolean var21 = s(var14, var19, var15, var16, var17, var18);
         boolean var22 = t(var20);
         int var23 = var20 << 8;
         if (var19) {
            var23 |= 1;
         }

         if (var21) {
            var23 |= 2;
         }

         if (var22) {
            var23 |= 4;
         }

         var3[var4] = var23;
      }

      return var3;
   }

   public static int x(boolean var0, boolean var1, boolean var2, int var3, int var4, boolean var5, boolean var6) {
      return a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean y(boolean var0, boolean var1, boolean var2, boolean var3) {
      return b(var0, var1, var2, var3);
   }

   public static boolean z(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   public static boolean A(int var0) {
      return d(var0);
   }

   public static int B(int var0, int var1) {
      return e(var0, var1);
   }

   public static int[] C(int[] var0, int var1) {
      return f(var0, var1);
   }

   public static int[] D(int[] var0, int var1, int var2) {
      return g(var0, var1, var2);
   }

   public static native int a(boolean var0, boolean var1, boolean var2, int var3, int var4, boolean var5, boolean var6);

   public static native boolean b(boolean var0, boolean var1, boolean var2, boolean var3);

   public static native boolean c(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5);

   public static native boolean d(int var0);

   public static native int e(int var0, int var1);

   public static native int[] f(int[] var0, int var1);

   public static native int[] g(int[] var0, int var1, int var2);

}
