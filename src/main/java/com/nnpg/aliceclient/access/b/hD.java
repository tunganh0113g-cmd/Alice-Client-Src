package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class hD {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final double d = 1.0E-4;
   public static final int e = 65536;
   public static final int f = 4096;
   public static final int g = 3;
   public static final int h = 4;
   public static final int i = 8;
   public static final int j = 15;
   private static volatile boolean k;
private hD() {
   }

   public static boolean a() {
      return !k && dk.b();
   }

   private static void b(LinkageError var0) {
      k = true;
      ReportOnce.report("NativeN12MiddleClick.linkage", var0);
   }

   public static boolean c(String var0, String var1) {
      return var0 != null && var1 != null && var0.length() <= 65536 && var1.length() <= 65536;
   }

   public static boolean d(int[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static int e(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (!a()) {
         return -1;
      }

      try {
         int var4 = a(var0, var1, var2, var3);
         if (var4 >= 0 && var4 <= 2) {
            return var4;
         }

         ReportOnce.report("MiddleClickExtraRules.restoreFor native result", new IllegalStateException("unexpected native restore code: " + var4));
         return -1;
      } catch (LinkageError var5) {
         b(var5);
         return -1;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("MiddleClickExtraRules.restoreFor native", var6);
         return -1;
      }
   }

   public static Boolean f(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("MiddleClickExtraRules.bowStillDrawing native", var3);
         return null;
      }
   }

   public static Boolean g(float var0, float var1, double var2, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("MiddleClickExtraRules.standingStill native", var8);
         return null;
      }
   }

   public static String h(String var0, String var1) {
      if (a() && c(var0, var1)) {
         try {
            char[] var2 = d(var0.toCharArray(), var1.toCharArray());
            if (var2 != null && var2.length <= 65536) {
               return new String(var2);
            }

            ReportOnce.report("MiddleClickExtraRules.message native result", new IllegalStateException("null or oversized native UTF-16 output"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("MiddleClickExtraRules.message native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer i(boolean var0, boolean var1, boolean var2, boolean var3, int var4, float var5, float var6, double var7, boolean var9, boolean var10) {
      if (!a()) {
         return null;
      }

      try {
         int var11 = e(var0, var1, var2, var3, var4, var5, var6, var7, var9, var10);
         int var12 = var11 & 3;
         if ((var11 & -16) == 0 && var12 <= 2) {
            return var11;
         }

         ReportOnce.report("MiddleClickExtraRules.evaluateTickState native result", new IllegalStateException("unexpected native packed state: " + var11));
         return null;
      } catch (LinkageError var13) {
         b(var13);
         return null;
      } catch (IllegalArgumentException var14) {
         ReportOnce.report("MiddleClickExtraRules.evaluateTickState native", var14);
         return null;
      }
   }

   public static int[] j(int[] var0) {
      if (a() && d(var0)) {
         try {
            int[] var1 = f(var0);
            if (var1 != null && var1.length == var0.length) {
               for (int var5 : var1) {
                  if (var5 != 0 && var5 != 1) {
                     ReportOnce.report("MiddleClickExtraRules.bowStillDrawingBatch native result", new IllegalStateException("unexpected batch flag: " + var5));
                     return null;
                  }
               }

               return var1;
            } else {
               ReportOnce.report("MiddleClickExtraRules.bowStillDrawingBatch native result", new IllegalStateException("null or mismatched native batch result"));
               return null;
            }
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("MiddleClickExtraRules.bowStillDrawingBatch native", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int k(boolean var0, boolean var1, boolean var2, boolean var3) {
      return a(var0, var1, var2, var3);
   }

   public static boolean l(int var0) {
      return b(var0);
   }

   public static boolean m(float var0, float var1, double var2, boolean var4, boolean var5) {
      return c(var0, var1, var2, var4, var5);
   }

   public static char[] n(char[] var0, char[] var1) {
      return d(var0, var1);
   }

   public static int o(boolean var0, boolean var1, boolean var2, boolean var3, int var4, float var5, float var6, double var7, boolean var9, boolean var10) {
      return e(var0, var1, var2, var3, var4, var5, var6, var7, var9, var10);
   }

   public static int[] p(int[] var0) {
      return f(var0);
   }

   public static native int a(boolean var0, boolean var1, boolean var2, boolean var3);

   public static native boolean b(int var0);

   public static native boolean c(float var0, float var1, double var2, boolean var4, boolean var5);

   public static native char[] d(char[] var0, char[] var1);

   public static native int e(
      boolean var0, boolean var1, boolean var2, boolean var3, int var4, float var5, float var6, double var7, boolean var9, boolean var10
   );

   public static native int[] f(int[] var0);

}
