package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class aw {
   public static final int a = 4096;
   public static final int b = 1024;
   public static final int c = 65536;
   public static final int d = 1024;
   private static volatile boolean e;
private aw() {
   }

   public static boolean a() {
      return !e && dk.b();
   }

   private static void b(LinkageError var0) {
      e = true;
      ReportOnce.report("NativeN12W2TableWidget.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length <= 1024;
   }

   public static boolean d(int[] var0) {
      if (var0 != null && var0.length <= 4096) {
         long var1 = 0L;

         for (int var6 : var0) {
            if (var6 < 0 || var6 > 1024) {
               return false;
            }

            var1 += var6;
            if (var1 > 65536L) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] e(int var0, int var1, int var2, int var3, int[] var4, int[] var5) {
      if (a() && c(var4) && d(var5)) {
         try {
            int[] var6 = a(var0, var1, var2, var3, var4, var5);
            int var7 = 0;

            for (int var11 : var5) {
               var7 += var11;
            }

            if (var6 != null && var6.length == var7 * 4) {
               return var6;
            }

            ReportOnce.report("NativeN12W2TableWidget.layoutTable", new IllegalStateException("invalid native layout length"));
            return null;
         } catch (LinkageError var12) {
            b(var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] f(int var0, int var1, int[] var2) {
      if (a() && var0 >= 0 && var0 <= 1024 && c(var2)) {
         try {
            int[] var3 = b(var0, var1, var2);
            if (var3 != null && var3.length == var0) {
               return var3;
            }

            ReportOnce.report("NativeN12W2TableWidget.computeColumnWidths", new IllegalStateException("invalid native widths length"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int g(int var0, int var1, int var2, int[] var3) {
      if (a() && c(var3) && var1 > 0 && var0 >= 0 && var0 < var1) {
         try {
            return c(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         }
      }

      return h(var0, var1, var2, var3);
   }

   public static int h(int var0, int var1, int var2, int[] var3) {
      if (var3 != null && var3.length > 0) {
         return var0 < var3.length ? var3[var0] : 0;
      }

      if (var1 <= 0) {
         return 0;
      }

      int var4 = var2 / var1;
      return var0 == var1 - 1 ? var2 - var4 * var0 : var4;
   }

   public static int i(int var0, int var1) {
      if (a()) {
         try {
            return d(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         }
      }

      return var0 * var1;
   }

   public static int[] j(int var0, int var1, int var2, int var3, int[] var4, int[] var5) {
      return a(var0, var1, var2, var3, var4, var5);
   }

   public static int[] k(int var0, int var1, int[] var2) {
      return b(var0, var1, var2);
   }

   public static int l(int var0, int var1, int var2, int[] var3) {
      return c(var0, var1, var2, var3);
   }

   public static int m(int var0, int var1) {
      return d(var0, var1);
   }

   private static native int[] a(int var0, int var1, int var2, int var3, int[] var4, int[] var5);

   private static native int[] b(int var0, int var1, int[] var2);

   private static native int c(int var0, int var1, int var2, int[] var3);

   private static native int d(int var0, int var1);

}
