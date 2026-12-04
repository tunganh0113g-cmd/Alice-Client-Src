package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class bt {
   public static final float a = 0.06F;
   private static volatile boolean b;
private bt() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12SkyRecolor.linkage", var0);
   }

   public static Integer c(int var0, int var1, float var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("SkyMath.recolor native", var5);
         return null;
      }
   }

   public static Integer d(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("SkyMath.channelMax native", var3);
         return null;
      }
   }

   public static Integer e(int var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("SkyMath.scale native", var4);
         return null;
      }
   }

   public static Integer f(int var0, int var1, float var2) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("SkyMath.mix native", var5);
         return null;
      }
   }

   public static int g(int var0, int var1, float var2) {
      return a(var0, var1, var2);
   }

   public static int h(int var0) {
      return b(var0);
   }

   public static int i(int var0, float var1) {
      return c(var0, var1);
   }

   public static int j(int var0, int var1, float var2) {
      return d(var0, var1, var2);
   }

   private static native int a(int var0, int var1, float var2);

   private static native int b(int var0);

   private static native int c(int var0, float var1);

   private static native int d(int var0, int var1, float var2);

}
