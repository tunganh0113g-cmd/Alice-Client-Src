package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class v {
   public static final int a = 65536;
   public static final int b = 256;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private v() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   public static char[] b(char[] var0, char[] var1, int[] var2) {
      if (a() && d(var0, var1, var2)) {
         try {
            return a(var0, var1, var2);
         } catch (UnsatisfiedLinkError var4) {
            i("protect", var4);
            return null;
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("NativeN12NameMask.protect", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static char[] c(char[] var0, char[] var1, int[] var2) {
      if (var0.length != 0 && var2.length != 0) {
         char[] var3 = var0;
         int var4 = var2.length / 4;

         for (int var5 = 0; var5 < var4; var5++) {
            var3 = g(var3, e(var1, var2[var5 * 4], var2[var5 * 4 + 1]), f(var5));
         }

         for (int var6 = 0; var6 < var4; var6++) {
            var3 = h(var3, f(var6), e(var1, var2[var6 * 4 + 2], var2[var6 * 4 + 3]));
         }

         return var3;
      } else {
         return (char[])var0.clone();
      }
   }

   public static boolean d(char[] var0, char[] var1, int[] var2) {
      return var0 != null && var1 != null && var2 != null && var0.length <= 65536 && var1.length <= 65536 && var2.length % 4 == 0 && var2.length / 4 <= 256;
   }

   private static char[] e(char[] var0, int var1, int var2) {
      char[] var3 = new char[var2];
      System.arraycopy(var0, var1, var3, 0, var2);
      return var3;
   }

   private static char[] f(int var0) {
      return new char[]{'\u0000', '\ue000', (char)(var0 >>> 16), (char)var0, '\ue001', '\u0000'};
   }

   private static char[] g(char[] var0, char[] var1, char[] var2) {
      if (var1.length != 0 && var1.length <= var0.length) {
         StringBuilder var3 = null;
         int var4 = 0;
         int var5 = 0;
         String var6 = new String(var0);
         String var7 = new String(var1);

         while (var5 <= var0.length - var1.length) {
            if (!var6.regionMatches(true, var5, var7, 0, var1.length)) {
               var5++;
            } else {
               if (var3 == null) {
                  var3 = new StringBuilder(var0.length);
               }

               var3.append(var6, var4, var5);
               var3.append(var2);
               var5 += var1.length;
               var4 = var5;
            }
         }

         if (var3 == null) {
            return var0;
         }

         var3.append(var6, var4, var0.length);
         return var3.toString().toCharArray();
      } else {
         return var0;
      }
   }

   private static char[] h(char[] var0, char[] var1, char[] var2) {
      String var3 = new String(var0);
      return var3.replace(new String(var1), new String(var2)).toCharArray();
   }

   private static void i(String var0, UnsatisfiedLinkError var1) {
      if (d.compareAndSet(false, true)) {
         ReportOnce.report("NativeN12NameMask." + var0, var1);
      }
   }

   public static char[] j(char[] var0, char[] var1, int[] var2) {
      return a(var0, var1, var2);
   }

   private static native char[] a(char[] var0, char[] var1, int[] var2);

   static {
      String[] var10000 = new String[1];
      _u("ލֻܸӪԕ߯Өқح؍В\u07b4܅ОՈфߙ݂", var10000, 0, 1, 993084946);
      _s = var10000;
      c = _s[0];
}

}
