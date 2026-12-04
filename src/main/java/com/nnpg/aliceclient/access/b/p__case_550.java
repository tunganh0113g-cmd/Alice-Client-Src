package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class p {
   public static final int a = 6;
   public static final int b = 1;
   public static final long c = 10000L;
   public static final long d = 500L;
   public static final long e = 500L;
   public static final long f = 2000L;
   public static final long g = 60000L;
   public static final long h = 600000L;
   public static final int i = 4096;
   public static final int j = 16384;
   public static final int k = 65536;
   private static volatile boolean l;
private p() {
   }

   public static boolean a() {
      return !l && dk.b();
   }

   private static void b(LinkageError var0) {
      l = true;
      ReportOnce.report("NativeN12TeamClaims.linkage", var0);
   }

   public static boolean c(byte[] var0, int[] var1, byte[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         if (var4 <= 4096 && var2.length == var4 && var1.length == var4 * 3 && var3.length == var4 * 3) {
            for (int var5 = 0; var5 < var4; var5++) {
               byte var6 = var0[var5];
               byte var7 = var2[var5];
               if (var6 != 0 && var6 != 1 || var7 != 0 && var7 != 1) {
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

   public static boolean d(int[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static boolean e(long[] var0) {
      return var0 != null && var0.length <= 16384;
   }

   public static boolean f(int[] var0, byte[] var1, int[] var2, byte[] var3, int[] var4, long[] var5) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         int var6 = var0.length;
         int var7 = var3.length;
         if (var6 <= 4096 && var7 <= 4096 && var1.length == var6 && var2.length == var6 * 3 && var4.length == var7 * 3 && var5.length == var7) {
            for (int var8 = 0; var8 < var6; var8++) {
               int var9 = var0[var8];
               byte var10 = var1[var8];
               if (var9 < 0 || var9 >= var7 || var10 != 0 && var10 != 1) {
                  return false;
               }
            }

            for (int var11 = 0; var11 < var7; var11++) {
               byte var12 = var3[var11];
               if (var12 != 0 && var12 != 1) {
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

   public static boolean g(int[] var0) {
      if (var0 != null && var0.length <= 65536) {
         for (int var4 : var0) {
            if (var4 < 0 || var4 > 65535) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean h(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (g(var0) && var1 != null && var2 != null && var3 != null) {
         if (var1.length <= 65536 && var2.length <= 4096 && var3.length == var2.length) {
            for (int var7 : var1) {
               if (var7 < 0 || var7 > 127) {
                  return false;
               }
            }

            int var8 = var1.length;

            for (int var9 = 0; var9 < var2.length; var9++) {
               int var10 = var3[var9];
               if (var10 >= 0) {
                  int var11 = var2[var9];
                  if (var11 < 0 || (long)var11 + var10 > var8) {
                     return false;
                  }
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

   public static Boolean i(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2, var3, var4, var5, var6, var7);
      } catch (LinkageError var9) {
         b(var9);
         return null;
      }
   }

   public static Boolean j(byte[] var0, int[] var1, byte[] var2, int[] var3, int var4, int var5, int var6) {
      if (a() && c(var0, var1, var2, var3)) {
         try {
            return b(var0, var1, var2, var3, var4, var5, var6);
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12TeamClaims.claimedByOtherBatch", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int k(int var0, int var1) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         return c(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return Integer.MIN_VALUE;
      }
   }

   public static int l(int[] var0) {
      if (a() && d(var0)) {
         try {
            return d(var0);
         } catch (LinkageError var2) {
            b(var2);
            return Integer.MIN_VALUE;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12TeamClaims.sumCarriedSaturated", var3);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static byte[] m(long[] var0, long var1, long var3) {
      if (a() && e(var0)) {
         try {
            byte[] var5 = e(var0, var1, var3);
            if (var5 != null && var5.length == var0.length) {
               for (byte var9 : var5) {
                  if (var9 != 0 && var9 != 1) {
                     return null;
                  }
               }

               return var5;
            } else {
               return null;
            }
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12TeamClaims.filterByMaxAge", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] n(int[] var0, byte[] var1, int[] var2, byte[] var3, int[] var4, long[] var5, long var6) {
      if (a() && f(var0, var1, var2, var3, var4, var5)) {
         try {
            byte[] var8 = f(var0, var1, var2, var3, var4, var5, var6);
            if (var8 != null && var8.length == var0.length) {
               for (byte var12 : var8) {
                  if (var12 != 0 && var12 != 1) {
                     return null;
                  }
               }

               return var8;
            } else {
               return null;
            }
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (IllegalArgumentException var14) {
            ReportOnce.report("NativeN12TeamClaims.evaluateStalledTargets", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static String o(String var0) {
      if (!a()) {
         return null;
      }

      if (var0 == null) {
         return "_";
      }

      int var1 = var0.length();
      if (var1 > 65536) {
         return null;
      }

      int[] var2 = new int[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = var0.charAt(var3);
      }

      try {
         int[] var9 = g(var2);
         if (var9 != null && var9.length <= var1) {
            char[] var4 = new char[var9.length];

            for (int var5 = 0; var5 < var9.length; var5++) {
               int var6 = var9[var5];
               if (var6 < 0 || var6 > 65535) {
                  return null;
               }

               var4[var5] = (char)var6;
            }

            return new String(var4);
         } else {
            return null;
         }
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NativeN12TeamClaims.sanitize", var8);
         return null;
      }
   }

   public static Boolean p(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (a() && h(var0, var1, var2, var3)) {
         try {
            return i(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12TeamClaims.isLeaderAscii", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean q(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      return a(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static boolean r(byte[] var0, int[] var1, byte[] var2, int[] var3, int var4, int var5, int var6) {
      return b(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int s(int var0, int var1) {
      return c(var0, var1);
   }

   public static int t(int[] var0) {
      return d(var0);
   }

   public static byte[] u(long[] var0, long var1, long var3) {
      return e(var0, var1, var3);
   }

   public static byte[] v(int[] var0, byte[] var1, int[] var2, byte[] var3, int[] var4, long[] var5, long var6) {
      return f(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] w(int[] var0) {
      return g(var0);
   }

   public static boolean x(int[] var0, int[] var1, int[] var2, int[] var3) {
      return i(var0, var1, var2, var3);
   }

   public static native boolean a(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7);

   public static native boolean b(byte[] var0, int[] var1, byte[] var2, int[] var3, int var4, int var5, int var6);

   public static native int c(int var0, int var1);

   public static native int d(int[] var0);

   public static native byte[] e(long[] var0, long var1, long var3);

   public static native byte[] f(int[] var0, byte[] var1, int[] var2, byte[] var3, int[] var4, long[] var5, long var6);

   public static native int[] g(int[] var0);

   public static native boolean i(int[] var0, int[] var1, int[] var2, int[] var3);

}
