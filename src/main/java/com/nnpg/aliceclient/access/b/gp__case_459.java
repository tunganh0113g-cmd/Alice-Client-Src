package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class gp {
   public static final int a = 512;
   public static final int b = 262144;
   private static final String c;
   private static volatile boolean d;
private gp() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      d = true;
      ReportOnce.report("NativeN12W2DiggerStrike." + var0 + ".link", var1);
   }

   public static int[] c(int var0, int var1) {
      if (a() && f(var0, var1)) {
         try {
            int[] var2 = a(var0, var1);
            return var2 != null && var2.length != 0 ? var2 : null;
         } catch (UnsatisfiedLinkError var3) {
            b("sliceFeet", var3);
            return null;
         } catch (LinkageError | RuntimeException var4) {
            ReportOnce.report("NativeN12W2DiggerStrike.sliceFeet", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] d(int var0, int var1, int var2, int var3) {
      if (a() && var3 >= 0 && var3 <= 5) {
         try {
            int[] var4 = b(var0, var1, var2, var3);
            return var4 != null && var4.length == 27 ? var4 : null;
         } catch (UnsatisfiedLinkError var5) {
            b("planeCells", var5);
            return null;
         } catch (LinkageError | RuntimeException var6) {
            ReportOnce.report("NativeN12W2DiggerStrike.planeCells", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] e(int var0, int var1, int[] var2) {
      if (a() && g(var0, var1, var2)) {
         try {
            int[] var3 = c(var0, var1, var2);
            return var3 != null && var3.length == var0 * var1 ? var3 : null;
         } catch (UnsatisfiedLinkError var4) {
            b("reachMap", var4);
            return null;
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("NativeN12W2DiggerStrike.reachMap", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean f(int var0, int var1) {
      long var2 = (long)var0 - var1 + 1L;
      return var2 >= 1L && var2 <= 512L;
   }

   public static boolean g(int var0, int var1, int[] var2) {
      if (var0 > 0 && var1 > 0 && var0 <= 512 && var1 <= 512) {
         long var3 = (long)var0 * var1;
         return var3 > 0L && var3 <= 262144L ? var2 != null && var2.length <= 262144 : false;
      } else {
         return false;
      }
   }

   public static int[] h(int var0, int var1) {
      return a(var0, var1);
   }

   public static int[] i(int var0, int var1, int var2, int var3) {
      return b(var0, var1, var2, var3);
   }

   public static int[] j(int var0, int var1, int[] var2) {
      return c(var0, var1, var2);
   }

   private static native int[] a(int var0, int var1);

   private static native int[] b(int var0, int var1, int var2, int var3);

   private static native int[] c(int var0, int var1, int[] var2);

   static {
      String[] var10000 = new String[1];
      _u("تьפӵӱߜӈڂԈӬԎރ\u074bۣڭݯݱ\u05fd܍Ӽٌهۊڪ", var10000, 0, 1, -401060599);
      _s = var10000;
      c = _s[0];
}

}
