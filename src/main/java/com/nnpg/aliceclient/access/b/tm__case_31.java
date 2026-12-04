package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class tm {
   public static final int a = 4096;
   public static final int b = -1;
   public static final int c = 0;
   public static final int d = 1;
   public static final int e = 2;
   public static final int f = 3;
   public static final int g = 4;
   public static final int h = 5;
   public static final int i = Integer.MIN_VALUE;
   private static volatile boolean j;
private tm() {
   }

   public static boolean a() {
      return !j && dk.b();
   }

   private static void b(LinkageError var0) {
      j = true;
      ReportOnce.report("NativeN12HopperPlacement.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 >= -1 && var0 <= 5;
   }

   public static boolean d(int[] var0) {
      if (var0 != null && var0.length <= 2) {
         for (int var4 : var0) {
            if (var4 < 0 || var4 > 5) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean e(int[] var0) {
      return var0 != null && (var0.length == 0 || var0.length == 3 || var0.length == 6);
   }

   public static boolean f(int var0, byte[] var1, int[] var2) {
      if (c(var0) && var1 != null && var2 != null) {
         int var3 = var1.length;
         if (var3 <= 4096 && var2.length == var3 * 3) {
            for (byte var7 : var1) {
               if (var7 != 0 && var7 != 1) {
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

   public static boolean g(byte[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 4096 && var0.length == var1) {
         for (byte var5 : var0) {
            if (var5 != 0 && var5 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] h(int var0) {
      if (a() && c(var0)) {
         try {
            int[] var1 = a(var0);
            return d(var1) ? var1 : null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12HopperPlacement.directionsOrdinals", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(int var0, int var1, int var2, int var3) {
      if (a() && c(var3)) {
         try {
            int[] var4 = b(var0, var1, var2, var3);
            return e(var4) ? var4 : null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12HopperPlacement.candidateSupportCoords", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean j(
      boolean var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8, boolean var9, int var10, int var11, int var12
   ) {
      if (a() && c(var4)) {
         try {
            return c(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
         } catch (LinkageError var14) {
            b(var14);
            return null;
         } catch (IllegalArgumentException var15) {
            ReportOnce.report("NativeN12HopperPlacement.allows", var15);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] k(boolean var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8, byte[] var9, int[] var10) {
      if (a() && f(var4, var9, var10)) {
         try {
            byte[] var11 = d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
            return g(var11, var9.length) ? var11 : null;
         } catch (LinkageError var12) {
            b(var12);
            return null;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("NativeN12HopperPlacement.allowsBatch", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean l(boolean var0, boolean var1) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12HopperPlacement.awaitingSupportStep", var4);
         return null;
      }
   }

   public static Boolean m(int var0, int var1, int var2) {
      if (a() && c(var0)) {
         try {
            return f(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12HopperPlacement.awaitingSupportMask", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int n(int var0, int var1, boolean var2, int var3) {
      if (a() && var0 >= 0 && var0 <= 2) {
         try {
            int var4 = g(var0, var1, var2, var3);
            if (var0 == 0) {
               return var4 == -1 ? -1 : Integer.MIN_VALUE;
            } else {
               return var4 >= 0 && var4 < var0 ? var4 : Integer.MIN_VALUE;
            }
         } catch (LinkageError var5) {
            b(var5);
            return Integer.MIN_VALUE;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12HopperPlacement.selectSupportIndex", var6);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static int[] o(int var0) {
      return a(var0);
   }

   public static int[] p(int var0, int var1, int var2, int var3) {
      return b(var0, var1, var2, var3);
   }

   public static boolean q(
      boolean var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8, boolean var9, int var10, int var11, int var12
   ) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public static byte[] r(boolean var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8, byte[] var9, int[] var10) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static boolean s(boolean var0, boolean var1) {
      return e(var0, var1);
   }

   public static boolean t(int var0, int var1, int var2) {
      return f(var0, var1, var2);
   }

   public static int u(int var0, int var1, boolean var2, int var3) {
      return g(var0, var1, var2, var3);
   }

   public static native int[] a(int var0);

   public static native int[] b(int var0, int var1, int var2, int var3);

   public static native boolean c(
      boolean var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8, boolean var9, int var10, int var11, int var12
   );

   public static native byte[] d(boolean var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8, byte[] var9, int[] var10);

   public static native boolean e(boolean var0, boolean var1);

   public static native boolean f(int var0, int var1, int var2);

   public static native int g(int var0, int var1, boolean var2, int var3);

}
