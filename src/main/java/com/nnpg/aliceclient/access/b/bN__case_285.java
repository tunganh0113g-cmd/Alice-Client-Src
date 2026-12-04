package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class bN {
   public static final int a = 4096;
   public static final int b = 16384;
   public static final int c = 256;
   private static final char[] d = new char[0];
   private static volatile boolean e;
private bN() {
   }

   public static boolean a() {
      return !e && dk.b();
   }

   private static void b(LinkageError var0) {
      e = true;
      ReportOnce.report("NativeN12W2TextBox.linkage", var0);
   }

   public static boolean c(char[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static boolean d(char[] var0) {
      return var0 != null && var0.length <= 16384;
   }

   public static boolean e(int[] var0) {
      return var0 != null && var0.length >= 2;
   }

   public static int f(char[] var0, int var1) {
      if (a() && c(var0)) {
         try {
            int var2 = a(var0, var1);
            if (var2 >= 0 && var2 <= var0.length) {
               return var2;
            }
         } catch (LinkageError var3) {
            b(var3);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12W2TextBox.wordStart", var4);
         }
      }

      return g(var0, var1);
   }

   public static int g(char[] var0, int var1) {
      if (var0 == null) {
         return 0;
      }

      int var2 = Math.min(Math.max(0, var1), var0.length);

      while (var2 > 0 && var0[var2 - 1] == ' ') {
         var2--;
      }

      while (var2 > 0 && var0[var2 - 1] != ' ') {
         var2--;
      }

      return var2;
   }

   public static char[] h(char[] var0) {
      if (a() && d(var0)) {
         try {
            char[] var1 = b(var0);
            if (var1 != null && var1.length <= var0.length) {
               return var1;
            }
         } catch (LinkageError var2) {
            b(var2);
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12W2TextBox.cleanText", var3);
         }
      }

      return i(var0);
   }

   public static char[] i(char[] var0) {
      if (var0 == null) {
         return new char[0];
      }

      String var1 = new String(var0).replace("\n", " ").replace("\r", "");
      return var1.toCharArray();
   }

   public static char[] j(char[] var0, int var1, boolean var2, char[] var3, int var4, int[] var5) {
      if (a() && c(var0) && d(var3) && var4 >= 0 && var4 <= 4096 && e(var5)) {
         try {
            char[] var6 = n(c(var0, var1, var2, var3, var4, var5), var5);
            if (var6 == null || var6.length <= var4) {
               return var6;
            }
         } catch (LinkageError var7) {
            b(var7);
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2TextBox.applyInsert", var8);
         }
      }

      return k(var0, var1, var2, var3, var4, var5);
   }

   public static char[] k(char[] var0, int var1, boolean var2, char[] var3, int var4, int[] var5) {
      if (var0 == null || var3 == null || var5 == null || var5.length < 2) {
         return null;
      }

      if (var3.length == 0) {
         return null;
      }

      char[] var6 = i(var3);
      char[] var7 = var2 ? d : var0;
      int var8 = var2 ? 0 : Math.min(Math.max(0, var1), var0.length);
      int var9 = var4 - var7.length;
      if (var9 > 0) {
         int var10 = Math.min(var6.length, var9);
         char[] var11 = new char[var7.length + var10];
         if (var8 > 0) {
            System.arraycopy(var7, 0, var11, 0, var8);
         }

         if (var10 > 0) {
            System.arraycopy(var6, 0, var11, var8, var10);
         }

         if (var8 < var7.length) {
            System.arraycopy(var7, var8, var11, var8 + var10, var7.length - var8);
         }

         var5[0] = var8 + var10;
         return var11;
      } else {
         if (!var2) {
            return null;
         }

         var5[0] = 0;
         return d;
      }
   }

   public static char[] l(char[] var0, int var1, boolean var2, boolean var3, boolean var4, int[] var5) {
      if (a() && c(var0) && e(var5)) {
         try {
            return n(d(var0, var1, var2, var3, var4, var5), var5);
         } catch (LinkageError var7) {
            b(var7);
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2TextBox.applyDelete", var8);
         }
      }

      return m(var0, var1, var2, var3, var4, var5);
   }

   public static char[] m(char[] var0, int var1, boolean var2, boolean var3, boolean var4, int[] var5) {
      if (var0 == null || var5 == null || var5.length < 2) {
         return null;
      }

      if (var2) {
         var5[0] = 0;
         return d;
      }

      if (var3) {
         if (var1 <= 0) {
            return null;
         }

         if (var1 <= var0.length || !var4 && var1 <= var0.length + 1L) {
            int var9 = Math.min(var1, var0.length);
            int var7 = var4 ? g(var0, var1) : var1 - 1;
            char[] var8 = new char[var0.length - (var9 - var7)];
            if (var7 > 0) {
               System.arraycopy(var0, 0, var8, 0, var7);
            }

            if (var9 < var0.length) {
               System.arraycopy(var0, var9, var8, var7, var0.length - var9);
            }

            var5[0] = var7;
            return var8;
         } else {
            throw new StringIndexOutOfBoundsException(var1);
         }
      } else if (var1 >= 0 && var1 < var0.length) {
         char[] var6 = new char[var0.length - 1];
         if (var1 > 0) {
            System.arraycopy(var0, 0, var6, 0, var1);
         }

         if (var1 + 1 < var0.length) {
            System.arraycopy(var0, var1 + 1, var6, var1, var0.length - (var1 + 1));
         }

         var5[0] = var1;
         return var6;
      } else {
         return null;
      }
   }

   private static char[] n(char[] var0, int[] var1) {
      if (var0 == null) {
         return null;
      } else {
         return var1 != null && var1.length >= 2 && var1[1] == 0 ? d : var0;
      }
   }

   public static int o(char[] var0, int var1) {
      return a(var0, var1);
   }

   public static char[] p(char[] var0) {
      return b(var0);
   }

   public static char[] q(char[] var0, int var1, boolean var2, char[] var3, int var4, int[] var5) {
      return n(c(var0, var1, var2, var3, var4, var5), var5);
   }

   public static char[] r(char[] var0, int var1, boolean var2, boolean var3, boolean var4, int[] var5) {
      return n(d(var0, var1, var2, var3, var4, var5), var5);
   }

   private static native int a(char[] var0, int var1);

   private static native char[] b(char[] var0);

   private static native char[] c(char[] var0, int var1, boolean var2, char[] var3, int var4, int[] var5);

   private static native char[] d(char[] var0, int var1, boolean var2, boolean var3, boolean var4, int[] var5);

}
