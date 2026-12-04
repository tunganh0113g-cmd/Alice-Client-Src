package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class dq {
   public static final int a = 32;
   public static final int b = 18;
   public static final int c = 10;
   public static final int d = 11;
   public static final int e = 4096;
   public static final int f = 1000000;
   public static final int g = 10000;
   public static final int h = 1000;
   private static volatile boolean i;
private dq() {
   }

   public static boolean a() {
      return !i && dk.b();
   }

   private static void b(LinkageError var0) {
      i = true;
      ReportOnce.report("NativeN12W2ModuleScreen.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= -1000000 && var0 <= 1000000;
   }

   public static int[] d(int var0, int var1) {
      if (a() && c(var0) && c(var1)) {
         try {
            int[] var2 = a(var0, var1);
            if (var2 != null && var2.length == 4) {
               return var2;
            }

            ReportOnce.report("NativeN12W2ModuleScreen.windowBounds.result", new IllegalStateException("invalid window bounds"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12W2ModuleScreen.windowBounds", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int e(int var0, int var1, int var2, int var3, double var4, double var6) {
      if (a() && c(var0) && c(var1) && c(var2) && c(var3) && !Double.isNaN(var4) && !Double.isNaN(var6)) {
         try {
            return b(var0, var1, var2, var3, var4, var6) ? 1 : 0;
         } catch (LinkageError var9) {
            b(var9);
            return -1;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2ModuleScreen.pillHovered", var10);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] f(int var0, int var1, int var2) {
      if (a() && var2 >= 0 && var2 <= 4096 && c(var0) && c(var1)) {
         try {
            int[] var3 = c(var0, var1, var2);
            if (var3 != null && var3.length == var2) {
               return var3;
            }

            ReportOnce.report("NativeN12W2ModuleScreen.stripInsets.result", new IllegalStateException("invalid strip insets"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2ModuleScreen.stripInsets", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] g(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a() && var5 >= 0 && var5 <= 4096 && c(var0) && c(var1) && c(var2) && c(var3) && c(var4)) {
         try {
            int[] var6 = d(var0, var1, var2, var3, var4, var5);
            if (var6 != null && var6.length == var5 * 4) {
               return var6;
            }

            ReportOnce.report("NativeN12W2ModuleScreen.stripSpans.result", new IllegalStateException("invalid strip spans"));
            return null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2ModuleScreen.stripSpans", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2, int var3, int var4) {
      if (a() && c(var0) && c(var1) && c(var2) && c(var3) && var4 >= 0 && var4 <= 1000) {
         try {
            int[] var5 = e(var0, var1, var2, var3, var4);
            if (var5 != null && var5.length == 4) {
               return var5;
            }

            ReportOnce.report("NativeN12W2ModuleScreen.titleLayout.result", new IllegalStateException("invalid title layout"));
            return null;
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12W2ModuleScreen.titleLayout", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (a() && c(var0) && c(var1) && c(var2) && c(var3) && c(var4) && var5 >= 0 && var5 <= 10000 && var6 >= 0 && var6 <= 1000) {
         try {
            int[] var7 = f(var0, var1, var2, var3, var4, var5, var6);
            if (var7 != null && var7.length == 4) {
               return var7;
            }

            ReportOnce.report("NativeN12W2ModuleScreen.panelLayout.result", new IllegalStateException("invalid panel layout"));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12W2ModuleScreen.panelLayout", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int j(int var0, int var1, int var2) {
      if (a() && c(var1) && c(var2)) {
         try {
            return g(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return -1;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2ModuleScreen.rowInset", var5);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] k(int var0, int var1) {
      return a(var0, var1);
   }

   public static boolean l(int var0, int var1, int var2, int var3, double var4, double var6) {
      return b(var0, var1, var2, var3, var4, var6);
   }

   public static int[] m(int var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static int[] n(int var0, int var1, int var2, int var3, int var4, int var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   public static int[] o(int var0, int var1, int var2, int var3, int var4) {
      return e(var0, var1, var2, var3, var4);
   }

   public static int[] p(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return f(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int q(int var0, int var1, int var2) {
      return g(var0, var1, var2);
   }

   public static native int[] a(int var0, int var1);

   public static native boolean b(int var0, int var1, int var2, int var3, double var4, double var6);

   public static native int[] c(int var0, int var1, int var2);

   public static native int[] d(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native int[] e(int var0, int var1, int var2, int var3, int var4);

   public static native int[] f(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static native int g(int var0, int var1, int var2);

}
