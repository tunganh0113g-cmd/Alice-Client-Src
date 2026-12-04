package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class jT {
   public static final int a = 16384;
   public static final int b = 0;
   public static final int c = 1;
   public static final int d = 2;
   public static final int e = 3;
   public static final int f = 4;
   public static final int g = 5;
   public static final int h = 6;
   public static final int i = 7;
   private static volatile boolean j;
private jT() {
   }

   public static boolean a() {
      return !j && dk.b();
   }

   private static void b(LinkageError var0) {
      j = true;
      ReportOnce.report("NativeN12W2ListWidget.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length <= 16384;
   }

   public static boolean d(int[] var0, int[] var1) {
      return var0 != null && var1 != null && var0.length <= 16384 && var0.length == var1.length;
   }

   public static int[] e(int var0, int var1, int var2, int var3, int var4, int[] var5, int var6, int var7) {
      if (a() && c(var5)) {
         int var8 = 7 + var5.length;

         try {
            int[] var9 = a(var0, var1, var2, var3, var4, var5, var6, var7);
            if (var9 != null && var9.length == var8) {
               return var9;
            }

            ReportOnce.report("NativeN12W2ListWidget.layoutPlan.result", new IllegalStateException("layout plan length " + (var9 == null ? -1 : var9.length)));
            return null;
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (VirtualMachineError var11) {
            throw var11;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("NativeN12W2ListWidget.layoutPlan", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] f(int[] var0, int[] var1, int var2, int var3) {
      if (a() && d(var0, var1)) {
         try {
            int[] var4 = b(var0, var1, var2, var3);
            if (var4 != null && var4.length == 3) {
               return var4;
            }

            ReportOnce.report("NativeN12W2ListWidget.cullRange.result", new IllegalStateException("cull range length " + (var4 == null ? -1 : var4.length)));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (VirtualMachineError var6) {
            throw var6;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12W2ListWidget.cullRange", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int g(int var0, double var1, int var3, int var4, int var5) {
      if (!a()) {
         return k(var0, var1, var3, var4, var5);
      }

      try {
         return c(var0, var1, var3, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
         return k(var0, var1, var3, var4, var5);
      } catch (VirtualMachineError var8) {
         throw var8;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("NativeN12W2ListWidget.wheelScroll", var9);
         return k(var0, var1, var3, var4, var5);
      }
   }

   public static int h(int var0, int var1) {
      if (!a()) {
         return Math.max(0, var0 - var1);
      }

      try {
         return d(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return Math.max(0, var0 - var1);
      } catch (VirtualMachineError var4) {
         throw var4;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2ListWidget.maxScroll", var5);
         return Math.max(0, var0 - var1);
      }
   }

   public static int i(int var0, int var1, int var2) {
      if (!a()) {
         return l(var0, var1, var2);
      }

      try {
         return e(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return l(var0, var1, var2);
      } catch (VirtualMachineError var5) {
         throw var5;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12W2ListWidget.clampScroll", var6);
         return l(var0, var1, var2);
      }
   }

   public static int[] j(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         int[] var4 = f(var0, var1, var2, var3);
         if (var4 != null && var4.length == 5) {
            return var4;
         }

         ReportOnce.report("NativeN12W2ListWidget.scrollbarMetrics.result", new IllegalStateException("scrollbar metrics length " + (var4 == null ? -1 : var4.length)));
         return null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (VirtualMachineError var6) {
         throw var6;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12W2ListWidget.scrollbarMetrics", var7);
         return null;
      }
   }

   public static int k(int var0, double var1, int var3, int var4, int var5) {
      int var6 = var0;
      if (var1 > 0.0) {
         var6 = var0 - var3;
      } else if (var1 < 0.0) {
         var6 = var0 + var3;
      }

      return l(var6, var4, var5);
   }

   public static int l(int var0, int var1, int var2) {
      return Math.max(0, Math.min(var0, Math.max(0, var1 - var2)));
   }

   public static int[] m(int var0, int var1, int var2, int var3, int var4, int[] var5, int var6, int var7) {
      return a(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int[] n(int[] var0, int[] var1, int var2, int var3) {
      return b(var0, var1, var2, var3);
   }

   public static int o(int var0, double var1, int var3, int var4, int var5) {
      return c(var0, var1, var3, var4, var5);
   }

   public static int p(int var0, int var1) {
      return d(var0, var1);
   }

   public static int q(int var0, int var1, int var2) {
      return e(var0, var1, var2);
   }

   public static int[] r(int var0, int var1, int var2, int var3) {
      return f(var0, var1, var2, var3);
   }

   private static native int[] a(int var0, int var1, int var2, int var3, int var4, int[] var5, int var6, int var7);

   private static native int[] b(int[] var0, int[] var1, int var2, int var3);

   private static native int c(int var0, double var1, int var3, int var4, int var5);

   private static native int d(int var0, int var1);

   private static native int e(int var0, int var1, int var2);

   private static native int[] f(int var0, int var1, int var2, int var3);

}
