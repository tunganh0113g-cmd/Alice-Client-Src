package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class bX {
   public static final int a = 65536;
   public static final int b = 64;
   public static final int c = 4096;
   public static final int d = 128;
   public static final int e = 4096;
   public static final int f = 262144;
   public static final int g = 32768;
   public static final int h = 64;
   public static final int i = 6;
   public static final int j = 0;
   public static final int k = 1;
   public static final int l = 2;
   public static final int m = 3;
   public static final int n = 4;
   public static final int o = 5;
   private static volatile boolean p;
private bX() {
   }

   public static boolean a() {
      return !p && dk.b();
   }

   private static void b(LinkageError var0) {
      p = true;
      ReportOnce.report("NativeN12PlacementTrace.linkage", var0);
   }

   public static String c(String var0, int var1) {
      if (var0 == null) {
         return "null";
      }

      if (var1 < 0) {
         throw new IllegalArgumentException("limit must be non-negative: " + var1);
      }

      if (var1 == 0) {
         return "";
      }

      if (a() && var0.length() <= 65536) {
         try {
            char[] var2 = var0.toCharArray();
            char[] var3 = a(var2, var1);
            if (var3 != null) {
               return new String(var3);
            }
         } catch (LinkageError var4) {
            b(var4);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12PlacementTrace.clean", var5);
         }
      }

      return p(var0, var1);
   }

   public static char[] d(char[] var0, int var1) {
      if (var0 == null) {
         return new char[]{'n', 'u', 'l', 'l'};
      }

      if (var1 < 0) {
         throw new IllegalArgumentException("limit must be non-negative: " + var1);
      }

      if (var1 == 0) {
         return new char[0];
      }

      if (a() && var0.length <= 65536) {
         try {
            char[] var2 = a(var0, var1);
            if (var2 != null) {
               return var2;
            }
         } catch (LinkageError var3) {
            b(var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12PlacementTrace.cleanChars", var4);
         }
      }

      return q(var0, var1);
   }

   public static long e(long var0, long var2) {
      if (a()) {
         try {
            return c(var0, var2);
         } catch (LinkageError var5) {
            b(var5);
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12PlacementTrace.elapsedMillis", var6);
         }
      }

      return r(var0, var2);
   }

   public static boolean f(int var0, boolean var1) {
      if (a()) {
         try {
            return d(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12PlacementTrace.shouldCount", var4);
         }
      }

      return s(var0, var1);
   }

   public static boolean g(int var0, int var1, int var2, int var3, int var4) {
      if (a()) {
         try {
            return e(var0, var1, var2, var3, var4);
         } catch (LinkageError var6) {
            b(var6);
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12PlacementTrace.admitLine", var7);
         }
      }

      return t(var0, var1, var2, var3, var4);
   }

   public static boolean h(int var0, int var1, int var2) {
      if (a()) {
         try {
            return f(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12PlacementTrace.admitImportant", var5);
         }
      }

      return u(var0, var1, var2);
   }

   public static int i(long var0) {
      if (a()) {
         try {
            return g(var0);
         } catch (LinkageError var3) {
            b(var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12PlacementTrace.decimalLength", var4);
         }
      }

      return v(var0);
   }

   public static int j(long var0, int var2, int var3) {
      if (a()) {
         try {
            return h(var0, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12PlacementTrace.lineLength", var6);
         }
      }

      return w(var0, var2, var3);
   }

   public static String k(long var0, String var2, String var3) {
      String var4 = var2 != null ? var2 : "null";
      String var5 = var3 != null ? var3 : "null";
      if (a() && var4.length() <= 64 && var5.length() <= 4096) {
         try {
            char[] var6 = b(var0, var4.toCharArray(), var5.toCharArray());
            if (var6 != null) {
               return new String(var6);
            }
         } catch (LinkageError var7) {
            b(var7);
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12PlacementTrace.formatLine", var8);
         }
      }

      return x(var0, var4, var5);
   }

   public static int[] l(
      int var0,
      int var1,
      long var2,
      long[] var4,
      char[] var5,
      int[] var6,
      int[] var7,
      boolean[] var8,
      char[] var9,
      int[] var10,
      int[] var11,
      boolean[] var12,
      boolean[] var13
   ) {
      if (a() && n(var4, var5, var6, var7, var8, var9, var10, var11, var12, var13)) {
         try {
            int[] var14 = i(var0, var1, var2, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
            return o(var14, var4.length) ? var14 : null;
         } catch (LinkageError var15) {
            b(var15);
            return null;
         } catch (IllegalArgumentException var16) {
            ReportOnce.report("NativeN12PlacementTrace.evaluateBatch", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean m(char[] var0, int var1) {
      return var0 != null && var0.length <= 65536 && var1 >= 0;
   }

   public static boolean n(
      long[] var0, char[] var1, int[] var2, int[] var3, boolean[] var4, char[] var5, int[] var6, int[] var7, boolean[] var8, boolean[] var9
   ) {
      if (var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && var4 != null
         && var5 != null
         && var6 != null
         && var7 != null
         && var8 != null
         && var9 != null) {
         int var10 = var1.length;
         int var11 = var5.length;
         if (var10 <= 262144 && var11 <= 262144) {
            int var12 = var0.length;
            if (var12 <= 4096
               && var2.length == var12
               && var3.length == var12
               && var4.length == var12
               && var6.length == var12
               && var7.length == var12
               && var8.length == var12
               && var9.length == var12) {
               int var13 = 0;

               while (var13 < var12) {
                  int var14 = var2[var13];
                  int var15 = var3[var13];
                  if (var14 >= 0 && var15 >= 0 && var15 <= 65536) {
                     if ((long)var14 + var15 > var10) {
                        return false;
                     }

                     if (!var4[var13] && var15 != 0) {
                        return false;
                     }

                     int var16 = var6[var13];
                     int var17 = var7[var13];
                     if (var16 >= 0 && var17 >= 0 && var17 <= 65536) {
                        if ((long)var16 + var17 > var11) {
                           return false;
                        }

                        if (!var8[var13] && var17 != 0) {
                           return false;
                        }

                        var13++;
                        continue;
                     }

                     return false;
                  }

                  return false;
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

   public static boolean o(int[] var0, int var1) {
      if (var0 != null && var0.length == var1 + 6) {
         for (int var2 = 0; var2 < var1; var2++) {
            int var3 = var0[var2];
            if (var3 != 0 && var3 != 1) {
               return false;
            }
         }

         for (int var4 = var1; var4 < var0.length; var4++) {
            if (var0[var4] < 0) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static String p(String var0, int var1) {
      if (var0 == null) {
         return "null";
      }

      if (var1 < 0) {
         throw new IllegalArgumentException("limit must be non-negative: " + var1);
      }

      String var2 = var0.substring(0, Math.min(var0.length(), var1));
      return var2.replaceAll("[\\p{Cntrl}]", " ");
   }

   public static char[] q(char[] var0, int var1) {
      if (var0 == null) {
         return new char[]{'n', 'u', 'l', 'l'};
      }

      if (var1 < 0) {
         throw new IllegalArgumentException("limit must be non-negative: " + var1);
      }

      int var2 = Math.min(var0.length, var1);
      char[] var3 = new char[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         char var5 = var0[var4];
         var3[var4] = var5 > 31 && var5 != 127 ? var5 : ' ';
      }

      return var3;
   }

   public static long r(long var0, long var2) {
      return (var0 - var2) / 1000000L;
   }

   public static boolean s(int var0, boolean var1) {
      return var0 < 64 || var1;
   }

   public static boolean t(int var0, int var1, int var2, int var3, int var4) {
      return var0 < var1 && var2 + var3 <= var4;
   }

   public static boolean u(int var0, int var1, int var2) {
      return var0 + var1 <= var2;
   }

   public static int v(long var0) {
      return Long.toString(var0).length();
   }

   public static int w(long var0, int var2, int var3) {
      return v(var0) + 3 + var2 + 1 + var3 + 1;
   }

   public static String x(long var0, String var2, String var3) {
      return var0 + "ms " + (var2 != null ? var2 : "null") + " " + (var3 != null ? var3 : "null") + "\n";
   }

   public static char[] y(char[] var0, int var1) {
      return a(var0, var1);
   }

   public static char[] z(long var0, char[] var2, char[] var3) {
      return b(var0, var2, var3);
   }

   public static long A(long var0, long var2) {
      return c(var0, var2);
   }

   public static boolean B(int var0, boolean var1) {
      return d(var0, var1);
   }

   public static boolean C(int var0, int var1, int var2, int var3, int var4) {
      return e(var0, var1, var2, var3, var4);
   }

   public static boolean D(int var0, int var1, int var2) {
      return f(var0, var1, var2);
   }

   public static int E(long var0) {
      return g(var0);
   }

   public static int F(long var0, int var2, int var3) {
      return h(var0, var2, var3);
   }

   public static int[] G(
      int var0,
      int var1,
      long var2,
      long[] var4,
      char[] var5,
      int[] var6,
      int[] var7,
      boolean[] var8,
      char[] var9,
      int[] var10,
      int[] var11,
      boolean[] var12,
      boolean[] var13
   ) {
      return i(var0, var1, var2, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   public static native char[] a(char[] var0, int var1);

   public static native char[] b(long var0, char[] var2, char[] var3);

   public static native long c(long var0, long var2);

   public static native boolean d(int var0, boolean var1);

   public static native boolean e(int var0, int var1, int var2, int var3, int var4);

   public static native boolean f(int var0, int var1, int var2);

   public static native int g(long var0);

   public static native int h(long var0, int var2, int var3);

   public static native int[] i(
      int var0,
      int var1,
      long var2,
      long[] var4,
      char[] var5,
      int[] var6,
      int[] var7,
      boolean[] var8,
      char[] var9,
      int[] var10,
      int[] var11,
      boolean[] var12,
      boolean[] var13
   );

}
