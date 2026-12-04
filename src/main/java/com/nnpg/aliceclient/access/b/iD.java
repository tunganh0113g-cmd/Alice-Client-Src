package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class iD {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 5;
   public static final int f = 12;
   public static final int g = 12;
   public static final int h = 4;
   public static final int i = 65536;
   public static final int j = Integer.MIN_VALUE;
   private static volatile boolean k;
private iD() {
   }

   public static boolean a() {
      return !k && dk.b();
   }

   private static void b(LinkageError var0) {
      k = true;
      ReportOnce.report("NativeN12W2Dropdown.linkage", var0);
   }

   public static int c(int var0, boolean var1, int var2, int var3) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         return a(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return Integer.MIN_VALUE;
      } catch (RuntimeException var6) {
         ReportOnce.report("WDropdown.preferredHeight native", var6);
         return Integer.MIN_VALUE;
      }
   }

   public static int d(int var0, double var1, int var3, int var4) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         return b(var0, var1, var3, var4);
      } catch (LinkageError var6) {
         b(var6);
         return Integer.MIN_VALUE;
      } catch (RuntimeException var7) {
         ReportOnce.report("WDropdown.computeScroll native", var7);
         return Integer.MIN_VALUE;
      }
   }

   public static int[] e(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, double var7, double var9, int var11, int var12, int var13) {
      if (!a()) {
         return null;
      }

      try {
         int[] var14 = c(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var12, var13);
         if (var14 != null && var14.length == 5) {
            return var14;
         }

         ReportOnce.report("WDropdown.click native result", new IllegalStateException("invalid click result length"));
         return null;
      } catch (LinkageError var15) {
         b(var15);
         return null;
      } catch (RuntimeException var16) {
         ReportOnce.report("WDropdown.click native", var16);
         return null;
      }
   }

   public static int[] f(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (!a()) {
         return null;
      }

      try {
         int[] var11 = d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
         if (var11 != null && var11.length >= 12 && var11.length <= 262156 && (var11.length - 12) % 4 == 0) {
            return var11;
         }

         ReportOnce.report("WDropdown.layout native result", new IllegalStateException("invalid layout result length"));
         return null;
      } catch (LinkageError var12) {
         b(var12);
         return null;
      } catch (RuntimeException var13) {
         ReportOnce.report("WDropdown.layout native", var13);
         return null;
      }
   }

   public static int[] g(int var0, int var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         int[] var3 = e(var0, var1, var2);
         if (var3 != null && var3.length == 12) {
            return var3;
         }

         ReportOnce.report("WDropdown.chevronBars native result", new IllegalStateException("invalid chevron bars length"));
         return null;
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (RuntimeException var5) {
         ReportOnce.report("WDropdown.chevronBars native", var5);
         return null;
      }
   }

   public static int h(int var0, boolean var1, int var2, int var3) {
      return a(var0, var1, var2, var3);
   }

   public static int i(int var0, double var1, int var3, int var4) {
      return b(var0, var1, var3, var4);
   }

   public static int[] j(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, double var7, double var9, int var11, int var12, int var13) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var9, var11, var12, var13);
   }

   public static int[] k(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static int[] l(int var0, int var1, boolean var2) {
      return e(var0, var1, var2);
   }

   public static native int a(int var0, boolean var1, int var2, int var3);

   public static native int b(int var0, double var1, int var3, int var4);

   public static native int[] c(
      boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, double var7, double var9, int var11, int var12, int var13
   );

   public static native int[] d(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10);

   public static native int[] e(int var0, int var1, boolean var2);

}
