package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.Locale;

public final class tt {
   public static final int a = 4096;
   private static volatile boolean b;
private tt() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12PrettyEnum.linkage", var0);
   }

   public static boolean c(char[] var0) {
      return var0 != null && var0.length > 0 && var0.length <= 4096;
   }

   public static boolean d(char[] var0, char[] var1, char[] var2) {
      return c(var0) && var1 != null && var2 != null ? var1.length == var0.length && var2.length == var0.length : false;
   }

   public static String e(byte[] var0) {
      if (var0 == null) {
         return null;
      }

      char[] var1 = new char[var0.length];
      int var2 = 0;
      int var3 = 0;

      while (var3 < var0.length) {
         int var4 = var0[var3++] & 255;
         if ((var4 & 128) == 0) {
            var1[var2++] = (char)var4;
         } else if (var4 >> 5 != 6) {
            if (var4 >> 4 != 14) {
               return null;
            }

            if (var3 + 1 >= var0.length) {
               return null;
            }

            int var8 = var0[var3++] & 255;
            int var6 = var0[var3++] & 255;
            if ((var8 & 192) != 128 || (var6 & 192) != 128) {
               return null;
            }

            var1[var2++] = (char)((var4 & 15) << 12 | (var8 & 63) << 6 | var6 & 63);
         } else {
            if (var3 >= var0.length) {
               return null;
            }

            int var5 = var0[var3++] & 255;
            if ((var5 & 192) != 128) {
               return null;
            }

            var1[var2++] = (char)((var4 & 31) << 6 | var5 & 63);
         }
      }

      return new String(var1, 0, var2);
   }

   public static String f(String var0) {
      if (a() && var0 != null && !var0.isEmpty() && var0.length() <= 4096) {
         char[] var1 = var0.toCharArray();
         String var2 = var0.toLowerCase(Locale.ROOT);
         if (var2.length() != var1.length) {
            return null;
         }

         char[] var3 = var2.toCharArray();
         char[] var4 = new char[var1.length];
         var4[0] = Character.toUpperCase(var3[0] == '_' ? ' ' : var3[0]);
         System.arraycopy(var1, 1, var4, 1, var1.length - 1);
         boolean var5 = var0.indexOf(95) >= 0;
         byte[] var6 = g(var1, var3, var4, var5);
         return var6 == null ? null : e(var6);
      } else {
         return null;
      }
   }

   public static byte[] g(char[] var0, char[] var1, char[] var2, boolean var3) {
      if (a() && d(var0, var1, var2)) {
         try {
            byte[] var4 = a(var0, var1, var2, var3);
            if (var4 != null && var4.length > 0 && var4.length <= var0.length * 3 + var0.length) {
               return var4;
            }

            ReportOnce.report("SettingWidgets.prettyEnum native result", new IllegalStateException("unexpected prettyEnum length: " + (var4 == null ? -1 : var4.length)));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("SettingWidgets.prettyEnum native input", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static byte[] h(char[] var0, char[] var1, char[] var2, boolean var3) {
      return a(var0, var1, var2, var3);
   }

   private static native byte[] a(char[] var0, char[] var1, char[] var2, boolean var3);

}
