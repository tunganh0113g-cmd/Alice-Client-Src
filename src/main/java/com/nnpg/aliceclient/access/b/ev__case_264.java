package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ev {
   public static final int a = 10;
   private static volatile boolean b;
private ev() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12WeaponChoice.linkage", var0);
   }

   public static Boolean c(boolean var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      }
   }

   public static Integer d(boolean var0, int var1, int var2, double var3, int var5, double var6, int var8) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var5, var6, var8);
      } catch (LinkageError var10) {
         b(var10);
         return null;
      }
   }

   public static boolean e(boolean var0, int var1) {
      return a(var0, var1);
   }

   public static int f(boolean var0, int var1, int var2, double var3, int var5, double var6, int var8) {
      return b(var0, var1, var2, var3, var5, var6, var8);
   }

   private static native boolean a(boolean var0, int var1);

   private static native int b(boolean var0, int var1, int var2, double var3, int var5, double var6, int var8);

}
