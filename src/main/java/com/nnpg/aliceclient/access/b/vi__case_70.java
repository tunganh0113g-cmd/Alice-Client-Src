package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class vi {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   public static final int g = 6;
   public static final int h = 7;
   public static final int i = 8;
   public static final int j = 9;
   public static final int k = 10;
   public static final int l = 11;
   public static final int m = 12;
   public static final int n = 13;
   public static final int o = 14;
   public static final int p = 15;
   public static final int q = 4096;
   private static final String[] r = new String[]{
      "star", "gear", "pvp", "eye", "sword", "wind", "globe", "user", "sparkle", "mask", "heart", "cube", "bolt", "folder", "grid"
   };
   private static volatile boolean s;
private vi() {
   }

   public static boolean a() {
      return !s && dk.b();
   }

   private static void b(LinkageError var0) {
      s = true;
      ReportOnce.report("NativeN12DoodlePage.linkage", var0);
   }

   public static boolean c(char[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static String d(int var0) {
      return var0 >= 0 && var0 < r.length ? r[var0] : null;
   }

   public static Integer e(char[] var0) {
      if (a() && c(var0)) {
         try {
            int var1 = a(var0);
            if (var1 >= 0 && var1 < 15) {
               return var1;
            }

            ReportOnce.report("Doodles.forPage native result", new IllegalStateException("unexpected doodle icon: " + var1));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("Doodles.forPage native input", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static String f(String var0) {
      if (a() && var0 != null && var0.length() <= 4096) {
         Integer var1 = e(var0.toCharArray());
         return var1 == null ? null : d(var1);
      } else {
         return null;
      }
   }

   public static int g(char[] var0) {
      return a(var0);
   }

   private static native int a(char[] var0);

}
