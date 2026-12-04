package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class vE {
   public static final int a = 4096;
   public static final int b = 4096;
   public static final int c = 4096;
   public static final int d = 512;
   public static final int e = 512;
   private static volatile boolean f;
private vE() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      f = true;
      ReportOnce.report(var0, var1);
   }

   public static boolean c(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var0 <= var3 && var1 <= var4 && var2 <= var5) {
         long var8 = (long)var3 - var0 + 1L;
         long var10 = (long)var4 - var1 + 1L;
         long var12 = (long)var5 - var2 + 1L;
         if (var8 <= 0L || var8 > 4096L) {
            return false;
         } else if (var10 <= 0L || var10 > 4096L) {
            return false;
         } else if (var12 <= 0L || var12 > 4096L) {
            return false;
         } else {
            return var6 >= 0 && var6 <= 512 ? var7 > 0 && var7 <= 512 : false;
         }
      } else {
         return false;
      }
   }

   public static boolean d(int var0, int var1, int var2, int var3, int var4) {
      if (var0 <= var2 && var1 <= var3) {
         long var5 = (long)var2 - var0 + 1L;
         long var7 = (long)var3 - var1 + 1L;
         if (var5 <= 0L || var5 > 4096L) {
            return false;
         } else {
            return var7 > 0L && var7 <= 4096L ? var4 >= 0 && var4 <= 512 : false;
         }
      } else {
         return false;
      }
   }

   public static boolean e(int var0, int var1, int var2) {
      if (var0 > var1) {
         return false;
      }

      long var3 = (long)var1 - var0 + 1L;
      return var3 > 0L && var3 <= 4096L ? var2 > 0 && var2 <= 512 : false;
   }

   public static int[] f(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (a() && var0 <= var3 && var1 <= var4 && var2 <= var5 && var9 > 0) {
         try {
            return a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         } catch (LinkageError var11) {
            b("NativeN12W2DiggerZigzag.planLayout linkage", var11);
            return null;
         } catch (RuntimeException var12) {
            ReportOnce.report("NativeN12W2DiggerZigzag.planLayout native", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] g(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (a() && d(var0, var1, var2, var3, var6)) {
         try {
            return b(var0, var1, var2, var3, var4, var5, var6);
         } catch (LinkageError var8) {
            b("NativeN12W2DiggerZigzag.planRoute linkage", var8);
            return null;
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2DiggerZigzag.planRoute native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2) {
      if (a() && e(var0, var1, var2)) {
         try {
            return c(var0, var1, var2);
         } catch (LinkageError var4) {
            b("NativeN12W2DiggerZigzag.planSlices linkage", var4);
            return null;
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2DiggerZigzag.planSlices native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean i(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      } catch (LinkageError var11) {
         b("NativeN12W2DiggerZigzag.strikeAllowed linkage", var11);
         return null;
      } catch (RuntimeException var12) {
         ReportOnce.report("NativeN12W2DiggerZigzag.strikeAllowed native", var12);
         return null;
      }
   }

   public static Integer j(int var0, int var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1, var2);
      } catch (LinkageError var4) {
         b("NativeN12W2DiggerZigzag.rowTop linkage", var4);
         return null;
      } catch (RuntimeException var5) {
         ReportOnce.report("NativeN12W2DiggerZigzag.rowTop native", var5);
         return null;
      }
   }

   public static Boolean k(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      } catch (LinkageError var10) {
         b("NativeN12W2DiggerZigzag.contains linkage", var10);
         return null;
      } catch (RuntimeException var11) {
         ReportOnce.report("NativeN12W2DiggerZigzag.contains native", var11);
         return null;
      }
   }

   public static int[] l(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      return a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static int[] m(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return b(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] n(int var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static boolean o(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static int p(int var0, int var1, int var2) {
      return e(var0, var1, var2);
   }

   public static boolean q(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return f(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static native int[] a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9);

   private static native int[] b(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   private static native int[] c(int var0, int var1, int var2);

   private static native boolean d(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9);

   private static native int e(int var0, int var1, int var2);

   private static native boolean f(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

}
