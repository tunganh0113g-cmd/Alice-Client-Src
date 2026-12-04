package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class dz {
   public static final int a = 128;
   public static final int b = 4;
   public static final int c = 8;
   public static final int d = -1;
   public static final int e = 0;
   public static final int f = 1;
   public static final int g = 2;
   public static final int h = 262;
   public static final int i = 263;
   public static final int j = 264;
   public static final int k = 265;
   public static final int l = 1;
   public static final int m = 4096;
   public static final int n = 1000000;
   private static volatile boolean o;
private dz() {
   }

   public static boolean a() {
      return !o && dk.b();
   }

   private static void b(LinkageError var0) {
      o = true;
      ReportOnce.report("NativeN12W2HudEditor.linkage", var0);
   }

   public static boolean c(int[] var0) {
      if (var0 == null) {
         return false;
      }

      int var1 = var0.length;
      if ((var1 & 3) == 0 && var1 <= 16384) {
         for (int var5 : var0) {
            if (var5 < -1000000 || var5 > 1000000) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean d(double var0) {
      return !Double.isNaN(var0) && !Double.isInfinite(var0) && var0 >= -1000000.0 && var0 <= 1000000.0;
   }

   public static int e(int[] var0, double var1, double var3) {
      if (a() && d(var1) && d(var3) && c(var0)) {
         int var5 = var0.length / 4;

         try {
            int var6 = a(var0, var1, var3);
            if (var6 >= -1 && var6 < var5) {
               return var6;
            }

            o = true;
            ReportOnce.report("NativeN12W2HudEditor.findElementAt", new IllegalStateException("hit index out of range"));
            return -2;
         } catch (LinkageError var7) {
            b(var7);
            return -2;
         } catch (IllegalArgumentException var8) {
            o = true;
            ReportOnce.report("NativeN12W2HudEditor.findElementAt", var8);
            return -2;
         }
      } else {
         return -2;
      }
   }

   public static int f(int[] var0, double var1, double var3) {
      if (a() && c(var0)) {
         try {
            return a(var0, var1, var3);
         } catch (LinkageError var6) {
            b(var6);
            return -2;
         } catch (IllegalArgumentException var7) {
            o = true;
            ReportOnce.report("NativeN12W2HudEditor.findElementAt", var7);
            return -2;
         }
      } else {
         return -2;
      }
   }

   public static int g(double var0, double var2, int var4) {
      if (a() && d(var0) && d(var2) && var4 >= -1000000 && var4 <= 1000000) {
         try {
            int var5 = b(var0, var2, var4);
            if (var5 != 0 && var5 != 1 && var5 != 2) {
               o = true;
               ReportOnce.report("NativeN12W2HudEditor.classifyTopBarClick", new IllegalStateException("click class out of range"));
               return h(var0, var2, var4);
            } else {
               return var5;
            }
         } catch (LinkageError var6) {
            b(var6);
            return h(var0, var2, var4);
         } catch (IllegalArgumentException var7) {
            o = true;
            ReportOnce.report("NativeN12W2HudEditor.classifyTopBarClick", var7);
            return h(var0, var2, var4);
         }
      } else {
         return h(var0, var2, var4);
      }
   }

   public static int h(double var0, double var2, int var4) {
      int var5 = Math.min(280, Math.max(0, var4 - 16));
      int var6 = (var4 - var5) / 2;
      if (var0 >= var6 && var0 < var6 + var5 && var2 >= 8.0 && var2 < 41.0) {
         return var0 >= var6 + var5 - 49 && var2 >= 16.0 && var2 < 33.0 ? 2 : 1;
      } else {
         return 0;
      }
   }

   public static long i(double var0, double var2, double var4, double var6) {
      if (a() && d(var0) && d(var2) && d(var4) && d(var6)) {
         try {
            return c(var0, var2, var4, var6);
         } catch (LinkageError var9) {
            b(var9);
            return j(var0, var2, var4, var6);
         } catch (IllegalArgumentException var10) {
            o = true;
            ReportOnce.report("NativeN12W2HudEditor.computeDragTarget", var10);
            return j(var0, var2, var4, var6);
         }
      } else {
         return j(var0, var2, var4, var6);
      }
   }

   public static long j(double var0, double var2, double var4, double var6) {
      int var8 = (int)Math.round(var0 - var4);
      int var9 = (int)Math.round(var2 - var6);
      return (long)var8 << 32 | var9 & 4294967295L;
   }

   public static long k(int var0, int var1) {
      if (!a()) {
         return l(var0, var1);
      }

      try {
         return d(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return l(var0, var1);
      } catch (IllegalArgumentException var4) {
         o = true;
         ReportOnce.report("NativeN12W2HudEditor.computeNudgeDelta", var4);
         return l(var0, var1);
      }
   }

   public static long l(int var0, int var1) {
      int var2 = (var1 & 1) != 0 ? 10 : 1;
      int var3 = var0 == 263 ? -var2 : (var0 == 262 ? var2 : 0);
      int var4 = var0 == 265 ? -var2 : (var0 == 264 ? var2 : 0);
      return (long)var3 << 32 | var4 & 4294967295L;
   }

   public static long m(int var0, int var1, int var2, int var3, int var4) {
      if (!a()) {
         return n(var0, var1, var2, var3, var4);
      }

      try {
         return e(var0, var1, var2, var3, var4);
      } catch (LinkageError var6) {
         b(var6);
         return n(var0, var1, var2, var3, var4);
      } catch (IllegalArgumentException var7) {
         o = true;
         ReportOnce.report("NativeN12W2HudEditor.computeLabelLayout", var7);
         return n(var0, var1, var2, var3, var4);
      }
   }

   public static long n(int var0, int var1, int var2, int var3, int var4) {
      int var5 = var1 >= 17 ? var1 - 15 : var1 + var2 + 3;
      int var6 = Math.max(2, Math.min(var0, var4 - var3 - 2));
      return (long)var6 << 32 | var5 & 4294967295L;
   }

   public static int[] o(int var0, int var1, int var2) {
      if (!a()) {
         return p(var0, var1, var2);
      }

      try {
         int[] var3 = f(var0, var1, var2);
         if (var3 != null && var3.length == 8) {
            return var3;
         }

         o = true;
         ReportOnce.report("NativeN12W2HudEditor.computeHintLayout", new IllegalStateException("invalid array length"));
         return p(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return p(var0, var1, var2);
      } catch (IllegalArgumentException var5) {
         o = true;
         ReportOnce.report("NativeN12W2HudEditor.computeHintLayout", var5);
         return p(var0, var1, var2);
      }
   }

   public static int[] p(int var0, int var1, int var2) {
      int var3 = var0 + 16;
      byte var4 = 25;
      int var5 = (var1 - var3) / 2;
      int var6 = var2 - 33;
      int var7 = Math.min(280, Math.max(0, var1 - 16));
      int var8 = (var1 - var7) / 2;
      return new int[]{var5, var6, var3, var4, var8, 8, var7, 33};
   }

   public static int[] q(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return r(var0, var1, var2, var3);
      }

      try {
         int[] var4 = g(var0, var1, var2, var3);
         if (var4 != null && var4.length == 8) {
            return var4;
         }

         o = true;
         ReportOnce.report("NativeN12W2HudEditor.computeCornerHandles", new IllegalStateException("invalid array length"));
         return r(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return r(var0, var1, var2, var3);
      } catch (IllegalArgumentException var6) {
         o = true;
         ReportOnce.report("NativeN12W2HudEditor.computeCornerHandles", var6);
         return r(var0, var1, var2, var3);
      }
   }

   public static int[] r(int var0, int var1, int var2, int var3) {
      return new int[]{var0 - 2, var1 - 2, var0 - 2, var1 + var3 - 1, var0 + var2 - 1, var1 - 2, var0 + var2 - 1, var1 + var3 - 1};
   }

   public static native int a(int[] var0, double var1, double var3);

   public static native int b(double var0, double var2, int var4);

   public static native long c(double var0, double var2, double var4, double var6);

   public static native long d(int var0, int var1);

   public static native long e(int var0, int var1, int var2, int var3, int var4);

   public static native int[] f(int var0, int var1, int var2);

   public static native int[] g(int var0, int var1, int var2, int var3);

   public static int s(int[] var0, double var1, double var3) {
      return a(var0, var1, var3);
   }

   public static int t(double var0, double var2, int var4) {
      return b(var0, var2, var4);
   }

   public static long u(double var0, double var2, double var4, double var6) {
      return c(var0, var2, var4, var6);
   }

   public static long v(int var0, int var1) {
      return d(var0, var1);
   }

   public static long w(int var0, int var1, int var2, int var3, int var4) {
      return e(var0, var1, var2, var3, var4);
   }

   public static int[] x(int var0, int var1, int var2) {
      return f(var0, var1, var2);
   }

   public static int[] y(int var0, int var1, int var2, int var3) {
      return g(var0, var1, var2, var3);
   }

}
