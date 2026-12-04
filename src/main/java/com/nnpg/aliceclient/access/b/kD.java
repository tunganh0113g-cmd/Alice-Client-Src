package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class kD {
   public static final int a = 36;
   public static final int b = 256;
   private static volatile boolean c;
private kD() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12ArmorOrder.linkage", var0);
   }

   public static boolean c(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 256 && var0.length <= 256) {
         for (int var5 : var0) {
            if (var5 < 0 || var5 >= var1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Integer d(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      }
   }

   public static int[] e(int[] var0, double[] var1) {
      if (a() && var1 != null && c(var0, var1.length)) {
         try {
            int[] var2 = b(var0, var1);
            if (var2 != null && var2.length == var0.length) {
               return var2;
            }

            ReportOnce.report("NativeN12ArmorOrder.sortNative", new IllegalStateException("unexpected native sort result"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int f(int var0) {
      return a(var0);
   }

   public static int[] g(int[] var0, double[] var1) {
      return b(var0, var1);
   }

   private static native int a(int var0);

   private static native int[] b(int[] var0, double[] var1);

}
