package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class E {
   public static final int a = 1024;
   public static final int b = 65536;
   public static final int c = 4096;
   public static final int d = 4096;
   private static volatile boolean e;
private E() {
   }

   public static boolean a() {
      return !e && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      e = true;
      ReportOnce.report(var0, var1);
   }

   public static Long c(char[] var0, int[] var1) {
      if (a() && d(var0, var1)) {
         try {
            return a(var0, var1);
         } catch (LinkageError var3) {
            b("NativeN12AuctionBuy.parsePrice linkage", var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12AuctionBuy.parsePrice invalid", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean d(char[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length <= 65536 && var1.length >= 1 && var1.length <= 1025) {
            int var2 = var1.length - 1;
            if (var1[0] == 0 && var1[var2] == var0.length) {
               for (int var3 = 0; var3 < var2; var3++) {
                  if (var1[var3] < 0 || var1[var3] > var1[var3 + 1]) {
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

   public static Long e(char[] var0, char[] var1) {
      if (a() && f(var0, var1)) {
         try {
            return b(var0, var1);
         } catch (LinkageError var3) {
            b("NativeN12AuctionBuy.amount linkage", var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12AuctionBuy.amount invalid", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean f(char[] var0, char[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length <= 65536 && var1.length <= 65536) {
            for (char var5 : var0) {
               if ((var5 < '0' || var5 > '9') && var5 != '.' && var5 != ',' && var5 > ' ') {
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

   public static int[] g(char[] var0) {
      if (a() && h(var0)) {
         try {
            int[] var1 = c(var0);
            return i(var1) ? var1 : null;
         } catch (LinkageError var2) {
            b("NativeN12AuctionBuy.page linkage", var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12AuctionBuy.page invalid", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean h(char[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static boolean i(int[] var0) {
      return var0 != null && (var0.length == 0 || var0.length == 2);
   }

   public static Double j(int[] var0, long[] var1, long var2, int var4) {
      if (a() && k(var0, var1)) {
         try {
            return d(var0, var1, var2, var4);
         } catch (LinkageError var6) {
            b("NativeN12AuctionBuy.unitThreshold linkage", var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12AuctionBuy.unitThreshold invalid", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean k(int[] var0, long[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         return var2 <= 4096 && var1.length == var2;
      } else {
         return false;
      }
   }

   public static Integer l(int[] var0, long[] var1, byte[] var2, double var3, long var5) {
      if (a() && m(var0, var1, var2)) {
         try {
            int var7 = e(var0, var1, var2, var3, var5);
            return var7 >= -1 && var7 < var0.length ? var7 : null;
         } catch (LinkageError var8) {
            b("NativeN12AuctionBuy.pick linkage", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12AuctionBuy.pick invalid", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean m(int[] var0, long[] var1, byte[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         if (var3 <= 4096 && var1.length == var3 && var2.length == var3) {
            for (byte var7 : var2) {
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

   public static long[] n(int[] var0, long[] var1, byte[] var2, int var3, int var4, long var5, int var7) {
      if (a() && o(var0, var1, var2)) {
         try {
            long[] var8 = f(var0, var1, var2, var3, var4, var5, var7);
            return p(var8, var0.length) ? var8 : null;
         } catch (LinkageError var9) {
            b("NativeN12AuctionBuy.settleLedger linkage", var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12AuctionBuy.settleLedger invalid", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean o(int[] var0, long[] var1, byte[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         if (var3 <= 4096 && var1.length == var3 && var2.length == var3) {
            for (byte var7 : var2) {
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

   public static boolean p(long[] var0, int var1) {
      if (var0 != null && var0.length >= 3 && (var0.length - 3) % 5 == 0) {
         int var2 = (var0.length - 3) / 5;
         if (var2 > var1) {
            return false;
         }

         for (byte var3 = 3; var3 < var0.length; var3 += 5) {
            long var4 = var0[var3];
            long var6 = var0[var3 + 2];
            if (var4 < 0L || var4 >= var1 || var6 != 0L && var6 != 1L) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static long q(char[] var0, int[] var1) {
      return a(var0, var1);
   }

   public static long r(char[] var0, char[] var1) {
      return b(var0, var1);
   }

   public static int[] s(char[] var0) {
      return c(var0);
   }

   public static double t(int[] var0, long[] var1, long var2, int var4) {
      return d(var0, var1, var2, var4);
   }

   public static int u(int[] var0, long[] var1, byte[] var2, double var3, long var5) {
      return e(var0, var1, var2, var3, var5);
   }

   public static long[] v(int[] var0, long[] var1, byte[] var2, int var3, int var4, long var5, int var7) {
      return f(var0, var1, var2, var3, var4, var5, var7);
   }

   public static native long a(char[] var0, int[] var1);

   public static native long b(char[] var0, char[] var1);

   public static native int[] c(char[] var0);

   public static native double d(int[] var0, long[] var1, long var2, int var4);

   public static native int e(int[] var0, long[] var1, byte[] var2, double var3, long var5);

   public static native long[] f(int[] var0, long[] var1, byte[] var2, int var3, int var4, long var5, int var7);

}
