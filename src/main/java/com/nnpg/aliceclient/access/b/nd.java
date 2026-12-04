package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class nd {
   public static final int a = 65536;
   public static final int b = 4096;
   public static final int c = 262144;
   private static volatile boolean d;
private nd() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12PlacementDrop.linkage", var0);
   }

   public static boolean c(char[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static boolean d(char[] var0, int[] var1, int[] var2, boolean[] var3, long[] var4) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null) {
         int var5 = var0.length;
         if (var5 > 262144) {
            return false;
         }

         int var6 = var4.length;
         if (var6 <= 4096 && var1.length == var6 && var2.length == var6 && var3.length == var6) {
            for (int var7 = 0; var7 < var6; var7++) {
               int var8 = var1[var7];
               int var9 = var2[var7];
               if (var8 < 0 || var9 < 0 || var9 > 65536) {
                  return false;
               }

               if ((long)var8 + var9 > var5) {
                  return false;
               }

               if (!var3[var7] && var9 != 0) {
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

   public static boolean e(int[] var0, int var1) {
      if (var0 != null && var0.length == var1) {
         for (int var5 : var0) {
            if (var5 != 0 && var5 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static long f(long var0) {
      if (a()) {
         try {
            long var2 = a(var0);
            if (var2 >= 0L) {
               return var2;
            }
         } catch (LinkageError var4) {
            b(var4);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12PlacementDrop.normalizeIntervalMs", var5);
         }
      }

      return k(var0);
   }

   public static int g(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = var0.length();
         if (a() && var1 <= 65536) {
            try {
               int var2 = b(var0.toCharArray());
               if (var2 >= -1 && var2 < var1) {
                  return var2;
               }
            } catch (LinkageError var3) {
               b(var3);
            } catch (IllegalArgumentException var4) {
               ReportOnce.report("NativeN12PlacementDrop.firstSpaceIndex", var4);
            }
         }

         return var0.indexOf(32);
      } else {
         return -1;
      }
   }

   public static char[] h(char[] var0) {
      if (a() && c(var0)) {
         try {
            char[] var1 = c(var0);
            return var1 != null && var1.length <= var0.length ? var1 : null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12PlacementDrop.extractLabelChars", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean i(boolean var0, long var1, long var3, long var5) {
      if (a()) {
         try {
            return d(var0, var1, var3, var5);
         } catch (LinkageError var8) {
            b(var8);
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12PlacementDrop.isDue", var9);
         }
      }

      return m(var0, var1, var3, var5);
   }

   public static int[] j(long var0, char[] var2, int[] var3, int[] var4, boolean[] var5, long[] var6) {
      if (a() && d(var2, var3, var4, var5, var6)) {
         try {
            int[] var7 = e(var0, var2, var3, var4, var5, var6);
            return e(var7, var6.length) ? var7 : null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12PlacementDrop.evaluateBatch", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static long k(long var0) {
      return Math.max(0L, var0);
   }

   public static int l(char[] var0) {
      if (var0 == null) {
         return -1;
      }

      for (int var1 = 0; var1 < var0.length; var1++) {
         if (var0[var1] == ' ') {
            return var1;
         }
      }

      return -1;
   }

   public static boolean m(boolean var0, long var1, long var3, long var5) {
      long var7 = Math.max(0L, var5);
      return !var0 || var3 - var1 >= var7 || var3 < var1;
   }

   public static long n(long var0) {
      return a(var0);
   }

   public static int o(char[] var0) {
      return b(var0);
   }

   public static char[] p(char[] var0) {
      return c(var0);
   }

   public static boolean q(boolean var0, long var1, long var3, long var5) {
      return d(var0, var1, var3, var5);
   }

   public static int[] r(long var0, char[] var2, int[] var3, int[] var4, boolean[] var5, long[] var6) {
      return e(var0, var2, var3, var4, var5, var6);
   }

   public static native long a(long var0);

   public static native int b(char[] var0);

   public static native char[] c(char[] var0);

   public static native boolean d(boolean var0, long var1, long var3, long var5);

   public static native int[] e(long var0, char[] var2, int[] var3, int[] var4, boolean[] var5, long[] var6);

}
