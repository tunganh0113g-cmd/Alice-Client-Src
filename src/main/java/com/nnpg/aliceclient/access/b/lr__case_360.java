package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.ArrayList;
import java.util.List;

public final class lr {
   public static final int a = 2;
   public static final int b = 3;
   public static final int c = 4096;
   public static final int d = 262144;
   private static volatile boolean e;
private lr() {
   }

   public static boolean a() {
      return !e && dk.b();
   }

   private static void b(LinkageError var0) {
      e = true;
      ReportOnce.report("NativeN12DockLayout.linkage", var0);
   }

   public static boolean c(char[] var0) {
      return var0 != null && var0.length <= 262144;
   }

   public static boolean d(int[] var0, char[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length < 1 || var0.length > 4097) {
            return false;
         }

         if (var1.length > 262144) {
            return false;
         }

         if (var0[0] == 0 && var0[var0.length - 1] == var1.length) {
            for (int var2 = 0; var2 < var0.length - 1; var2++) {
               int var3 = var0[var2];
               int var4 = var0[var2 + 1];
               if (var3 < 0 || var4 < var3 || var4 > var1.length) {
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

   public static boolean e(int[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         return var2 <= 4096 && var1.length == var2;
      } else {
         return false;
      }
   }

   public static boolean f(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var0.length >= 6) {
         int var2 = var0[0];
         int var3 = var0[1];
         int var4 = var0[2];
         if (var2 < 0 || var2 > var1 || var3 != var1 - var2) {
            return false;
         } else {
            return var4 != 0 && var4 != 1 ? false : var0.length == 6 + var2 * 2;
         }
      } else {
         return false;
      }
   }

   public static String g(String var0) {
      if (var0 == null) {
         return "";
      }

      if (a() && var0.length() <= 262144) {
         char[] var1 = var0.toCharArray();

         try {
            char[] var2 = a(var1);
            if (var2 != null && var2.length <= 3) {
               return new String(var2);
            }

            ReportOnce.report("DockLayout.initials native result", new IllegalStateException("invalid native initials output"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("DockLayout.initials native input", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static List<String> h(List<String> var0) {
      if (var0 != null && a()) {
         int var1 = var0.size();
         if (var1 > 4096) {
            return null;
         }

         int var2 = 0;

         for (int var3 = 0; var3 < var1; var3++) {
            String var4 = (String)var0.get(var3);
            if (var4 != null) {
               if (var4.length() > 262144 - var2) {
                  return null;
               }

               var2 += var4.length();
            }
         }

         int[] var11 = new int[var1 + 1];
         char[] var12 = new char[var2];
         int var5 = 0;

         for (int var6 = 0; var6 < var1; var6++) {
            var11[var6] = var5;
            String var7 = (String)var0.get(var6);
            if (var7 != null && !var7.isEmpty()) {
               int var8 = var7.length();
               var7.getChars(0, var8, var12, var5);
               var5 += var8;
            }
         }

         var11[var1] = var5;

         try {
            int[] var13 = b(var11, var12);
            return i(var13, var1);
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("DockLayout.initialsBatch native input", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static List<String> i(int[] var0, int var1) {
      if (var0 == null || var1 < 0 || var0.length < 2 + var1) {
         ReportOnce.report("DockLayout.initialsBatch native result", new IllegalStateException("invalid native batch header"));
         return null;
      }

      if (var0[0] != var1) {
         ReportOnce.report("DockLayout.initialsBatch native result", new IllegalStateException("native batch count mismatch"));
         return null;
      }

      int var2 = 2 + var1;
      int var3 = var0[1 + var1];
      if (var0[1] == 0 && var3 >= 0 && var0.length == var2 + var3) {
         char[] var4 = new char[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            var4[var5] = (char)var0[var2 + var5];
         }

         ArrayList var9 = new ArrayList(var1);

         for (int var6 = 0; var6 < var1; var6++) {
            int var7 = var0[1 + var6];
            int var8 = var0[2 + var6];
            if (var7 < 0 || var8 < var7 || var8 > var3 || var8 - var7 > 3) {
               ReportOnce.report("DockLayout.initialsBatch native result", new IllegalStateException("invalid native batch slice"));
               return null;
            }

            var9.add(var7 == var8 ? "" : new String(var4, var7, var8 - var7));
         }

         return var9;
      } else {
         ReportOnce.report("DockLayout.initialsBatch native result", new IllegalStateException("invalid native batch length"));
         return null;
      }
   }

   public static int[] j(int[] var0, int[] var1, int var2, int var3) {
      if (a() && e(var0, var1)) {
         try {
            int[] var4 = c(var0, var1, var2, var3);
            if (f(var4, var0.length)) {
               return var4;
            }

            ReportOnce.report("DockLayout.layout native result", new IllegalStateException("invalid native layout result"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("DockLayout.layout native input", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static char[] k(char[] var0) {
      return a(var0);
   }

   public static int[] l(int[] var0, char[] var1) {
      return b(var0, var1);
   }

   public static int[] m(int[] var0, int[] var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static native char[] a(char[] var0);

   public static native int[] b(int[] var0, char[] var1);

   public static native int[] c(int[] var0, int[] var1, int var2, int var3);

}
