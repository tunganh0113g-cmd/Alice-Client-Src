package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class jn {
   public static final int a = 4096;
   public static final int b = 1024;
   public static final int c = 65536;
   public static final int d = 4096;
   public static final int e = 64;
   private static volatile boolean f;
private jn() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      f = true;
      ReportOnce.report(var0, var1);
   }

   public static Integer c(double var0, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2);
      } catch (LinkageError var4) {
         b("NativeN12SupplyPlan.reserveItems linkage", var4);
         return null;
      }
   }

   public static Boolean d(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1);
      } catch (LinkageError var3) {
         b("NativeN12SupplyPlan.scarce linkage", var3);
         return null;
      }
   }

   public static Boolean e(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b("NativeN12SupplyPlan.splitWanted linkage", var5);
         return null;
      }
   }

   public static Integer f(int var0, int var1) {
      if (a() && (var0 <= 0 || var1 != 0)) {
         try {
            return d(var0, var1);
         } catch (LinkageError var3) {
            b("NativeN12SupplyPlan.stacks linkage", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] g(int var0, int var1, int var2, boolean var3, int var4, int var5) {
      if (!a()) {
         return null;
      }

      try {
         int[] var6 = e(var0, var1, var2, var3, var4, var5);
         return var6 == null || var6.length != 4 || var6[0] != 0 && var6[0] != 1 ? null : var6;
      } catch (LinkageError var7) {
         b("NativeN12SupplyPlan.splitAfter linkage", var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NativeN12SupplyPlan.splitAfter invalid", var8);
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2, int var3, int var4) {
      if (!a()) {
         return null;
      }

      if (var3 <= 4096 && var4 <= 64) {
         try {
            int[] var5 = f(var0, var1, var2, var3, var4);
            return i(var5, var4) ? var5 : null;
         } catch (LinkageError var6) {
            b("NativeN12SupplyPlan.splitClicks linkage", var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12SupplyPlan.splitClicks invalid", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean i(int[] var0, int var1) {
      if (var0 == null) {
         return false;
      }

      if (var0.length == 0) {
         return true;
      }

      if (var0[0] != 1) {
         return false;
      }

      int var2 = var0.length - 1;
      if (var2 >= 1 && var2 <= var1) {
         for (int var3 = 1; var3 < var0.length; var3++) {
            int var4 = var0[var3];
            if (var4 < 0 || var4 > 3) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] j(int[] var0, int var1) {
      if (a() && k(var0)) {
         try {
            int[] var2 = g(var0, var1);
            return var2 != null && var2.length <= var0.length ? var2 : null;
         } catch (LinkageError var3) {
            b("NativeN12SupplyPlan.depositStacks linkage", var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12SupplyPlan.depositStacks invalid", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean k(int[] var0) {
      if (var0 != null && var0.length <= 4096) {
         for (int var4 : var0) {
            if (var4 <= 0) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] l(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5, int var6) {
      if (a() && m(var0, var1, var2, var3, var4)) {
         try {
            int[] var7 = h(var0, var1, var2, var3, var4, var5, var6);
            return n(var7, var4) ? var7 : null;
         } catch (LinkageError var8) {
            b("NativeN12SupplyPlan.layerDemand linkage", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12SupplyPlan.layerDemand invalid", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean m(int[] var0, int[] var1, int[] var2, int[] var3, int var4) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var5 = var0.length;
         int var6 = var2.length;
         if (var4 >= 0 && var4 <= 4096 && var5 <= 1024 && var6 <= 65536) {
            if (var1.length != var5 + 1 || var3.length != var6) {
               return false;
            }

            if (var1[0] == 0 && var1[var5] == var6) {
               for (int var7 = 0; var7 < var5; var7++) {
                  if (var1[var7] < 0 || var1[var7] > var1[var7 + 1]) {
                     return false;
                  }
               }

               for (int var10 : var2) {
                  if (var10 < 0 || var10 >= var4) {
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

   public static boolean n(int[] var0, int var1) {
      if (var0 != null && (var0.length & 1) == 0 && var0.length <= var1 * 2) {
         for (byte var2 = 0; var2 < var0.length; var2 += 2) {
            int var3 = var0[var2];
            if (var3 < 0 || var3 >= var1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Integer o(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8) {
      if (a() && p(var0, var1, var2, var3, var4, var5)) {
         try {
            return i(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         } catch (LinkageError var10) {
            b("NativeN12SupplyPlan.lookaheadTop linkage", var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12SupplyPlan.lookaheadTop invalid", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean p(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5) {
      if (var4 != null && var5 != null) {
         int var6 = var4.length;
         return var5.length != var6 ? false : m(var0, var1, var2, var3, var6);
      } else {
         return false;
      }
   }

   public static int[] q(
      int[] var0,
      int[] var1,
      int[] var2,
      int[] var3,
      byte[] var4,
      int[] var5,
      int[] var6,
      int[] var7,
      int[] var8,
      int[] var9,
      int var10,
      int var11,
      boolean var12
   ) {
      if (a() && r(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9)) {
         try {
            int[] var13 = j(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
            return s(var13, var8.length) ? var13 : null;
         } catch (LinkageError var14) {
            b("NativeN12SupplyPlan.allot linkage", var14);
            return null;
         } catch (IllegalArgumentException var15) {
            ReportOnce.report("NativeN12SupplyPlan.allot invalid", var15);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean r(int[] var0, int[] var1, int[] var2, int[] var3, byte[] var4, int[] var5, int[] var6, int[] var7, int[] var8, int[] var9) {
      if (var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && var4 != null
         && var5 != null
         && var6 != null
         && var7 != null
         && var8 != null
         && var9 != null) {
         int var10 = var8.length;
         int var11 = var0.length;
         int var12 = var5.length;
         if (var10 > 4096 || var9.length != var10 || var11 > 4096 || var12 > 4096) {
            return false;
         }

         if (var1.length != var11 || var2.length != var11 || var3.length != var11 || var4.length != var11) {
            return false;
         }

         if (var6.length == var12 && var7.length == var12) {
            for (int var13 = 0; var13 < var11; var13++) {
               if (var0[var13] < 0 || var0[var13] >= var10 || var3[var13] < 1) {
                  return false;
               }

               if (var4[var13] != 0 && var4[var13] != 1) {
                  return false;
               }
            }

            for (int var14 = 0; var14 < var12; var14++) {
               if (var5[var14] < 0 || var5[var14] >= var10 || var7[var14] < 1) {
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

   public static boolean s(int[] var0, int var1) {
      if (var0 != null && var0.length % 5 == 0 && var0.length / 5 <= var1) {
         for (byte var2 = 0; var2 < var0.length; var2 += 5) {
            int var3 = var0[var2];
            int var4 = var0[var2 + 4];
            if (var3 < 0 || var3 >= var1 || var4 != 0 && var4 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Integer t(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4) {
      if (a() && u(var0, var1, var2, var3, var4)) {
         try {
            return k(var0, var1, var2, var3, var4);
         } catch (LinkageError var6) {
            b("NativeN12SupplyPlan.requiredSlotShortfall linkage", var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12SupplyPlan.requiredSlotShortfall invalid", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean u(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null) {
         int var5 = var0.length;
         return var5 <= 4096 && var1.length == var5 && var2.length == var5 && var3.length == var5 && var4.length == var5;
      } else {
         return false;
      }
   }

   public static Boolean v(long var0, long var2, long var4, long var6) {
      if (!a()) {
         return null;
      }

      try {
         return l(var0, var2, var4, var6);
      } catch (LinkageError var9) {
         b("NativeN12SupplyPlan.markActive linkage", var9);
         return null;
      }
   }

   public static Long w(long var0, long var2) {
      if (!a()) {
         return null;
      }

      try {
         return m(var0, var2);
      } catch (LinkageError var5) {
         b("NativeN12SupplyPlan.capMarkUntil linkage", var5);
         return null;
      }
   }

   public static int x(double var0, int var2) {
      return a(var0, var2);
   }

   public static boolean y(int var0, int var1) {
      return b(var0, var1);
   }

   public static boolean z(int var0, int var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static int A(int var0, int var1) {
      return d(var0, var1);
   }

   public static int[] B(int var0, int var1, int var2, boolean var3, int var4, int var5) {
      return e(var0, var1, var2, var3, var4, var5);
   }

   public static int[] C(int var0, int var1, int var2, int var3, int var4) {
      return f(var0, var1, var2, var3, var4);
   }

   public static int[] D(int[] var0, int var1) {
      return g(var0, var1);
   }

   public static int[] E(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5, int var6) {
      return h(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int F(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8) {
      return i(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int[] G(
      int[] var0,
      int[] var1,
      int[] var2,
      int[] var3,
      byte[] var4,
      int[] var5,
      int[] var6,
      int[] var7,
      int[] var8,
      int[] var9,
      int var10,
      int var11,
      boolean var12
   ) {
      return j(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public static int H(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4) {
      return k(var0, var1, var2, var3, var4);
   }

   public static boolean I(long var0, long var2, long var4, long var6) {
      return l(var0, var2, var4, var6);
   }

   public static long J(long var0, long var2) {
      return m(var0, var2);
   }

   public static native int a(double var0, int var2);

   public static native boolean b(int var0, int var1);

   public static native boolean c(int var0, int var1, int var2, int var3);

   public static native int d(int var0, int var1);

   public static native int[] e(int var0, int var1, int var2, boolean var3, int var4, int var5);

   public static native int[] f(int var0, int var1, int var2, int var3, int var4);

   public static native int[] g(int[] var0, int var1);

   public static native int[] h(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5, int var6);

   public static native int i(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, int var8);

   public static native int[] j(
      int[] var0,
      int[] var1,
      int[] var2,
      int[] var3,
      byte[] var4,
      int[] var5,
      int[] var6,
      int[] var7,
      int[] var8,
      int[] var9,
      int var10,
      int var11,
      boolean var12
   );

   public static native int k(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4);

   public static native boolean l(long var0, long var2, long var4, long var6);

   public static native long m(long var0, long var2);

}
