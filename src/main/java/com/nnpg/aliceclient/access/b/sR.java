package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class sR {
   public static final int a = 16384;
   public static final int b = 1000000;
   private static volatile boolean c;
private sR() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12ClassicLayout.linkage", var0);
   }

   public static boolean c(int[] var0, int[] var1) {
      return var0 != null && var1 != null && var0.length <= 16384 && var0.length == var1.length;
   }

   public static boolean d(int var0, int[] var1, int[] var2, int[] var3) {
      return c(var1, var2) && var3 != null && var3.length == var1.length ? var0 >= -1 && (var0 < 0 || var0 < var1.length) : false;
   }

   public static boolean e(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var6 = var0.length;
         int var7 = var3.length;
         if (var6 > 16384 || var7 > 16384 || var6 + var7 > 16384) {
            return false;
         }

         if (var1.length == var6 && var2.length == var6) {
            if (f(var4) && f(var5)) {
               for (int var11 : var2) {
                  if (!f(var11)) {
                     return false;
                  }
               }

               for (int var15 : var3) {
                  if (!f(var15)) {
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

   private static boolean f(int var0) {
      return var0 >= -1000000 && var0 <= 1000000;
   }

   public static int g(int[] var0, int[] var1) {
      if (a() && c(var0, var1)) {
         try {
            return a(var0, var1) ? 1 : 0;
         } catch (LinkageError var3) {
            b(var3);
            return -1;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12ClassicLayout.headersOverlap", var4);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] h(int var0, int var1, int var2, int[] var3, int[] var4, int[] var5, int var6, int var7) {
      if (a() && d(var0, var3, var4, var5)) {
         try {
            long var8 = b(var0, var1, var2, var3, var4, var5, var6, var7);
            return new int[]{(int)(var8 >>> 32), (int)var8};
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12ClassicLayout.settle", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(int[] var0, int[] var1, int var2, int var3) {
      if (a() && c(var0, var1)) {
         try {
            int[] var4 = c(var0, var1, var2, var3);
            if (var4 != null && var4.length == var0.length * 2) {
               return var4;
            }

            ReportOnce.report("NativeN12ClassicLayout.clampAll.result", new IllegalStateException("invalid clampAll result"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12ClassicLayout.clampAll", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] j(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5) {
      if (a() && e(var0, var1, var2, var3, var4, var5)) {
         int var6 = (var0.length + var3.length) * 2;

         try {
            int[] var7 = d(var0, var1, var2, var3, var4, var5);
            if (var7 != null && var7.length == var6) {
               return var7;
            }

            ReportOnce.report("NativeN12ClassicLayout.placeMissing.result", new IllegalStateException("invalid placeMissing plan"));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12ClassicLayout.placeMissing", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(int var0, int var1, int var2, int[] var3, int[] var4, int var5) {
      if (a() && c(var3, var4)) {
         if (var0 >= -1 && (var0 < 0 || var0 < var3.length)) {
            try {
               int var6 = e(var0, var1, var2, var3, var4, var5);
               return new int[]{var6};
            } catch (LinkageError var7) {
               b(var7);
               return null;
            } catch (IllegalArgumentException var8) {
               ReportOnce.report("NativeN12ClassicLayout.bottomOf", var8);
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] l(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         int[] var9 = f(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         if (var9 != null && var9.length == 8) {
            return var9;
         }

         ReportOnce.report("NativeN12ClassicLayout.metrics.result", new IllegalStateException("invalid metrics length"));
         return null;
      } catch (LinkageError var10) {
         b(var10);
         return null;
      } catch (IllegalArgumentException var11) {
         ReportOnce.report("NativeN12ClassicLayout.metrics", var11);
         return null;
      }
   }

   public static boolean m(int[] var0, int[] var1) {
      return a(var0, var1);
   }

   public static long n(int var0, int var1, int var2, int[] var3, int[] var4, int[] var5, int var6, int var7) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int[] o(int[] var0, int[] var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static int[] p(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   public static int q(int var0, int var1, int var2, int[] var3, int[] var4, int var5) {
      return e(var0, var1, var2, var3, var4, var5);
   }

   public static int[] r(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8) {
      return f(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static native boolean a(int[] var0, int[] var1);

   public static native long b(int var0, int var1, int var2, int[] var3, int[] var4, int[] var5, int var6, int var7);

   public static native int[] c(int[] var0, int[] var1, int var2, int var3);

   public static native int[] d(int[] var0, int[] var1, int[] var2, int[] var3, int var4, int var5);

   public static native int e(int var0, int var1, int var2, int[] var3, int[] var4, int var5);

   public static native int[] f(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8);

}
