package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class aX {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   private static volatile boolean d;
private aX() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12ElytraSteer.linkage", var0);
   }

   public static Float c(float var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("ElytraFollowLogic.clampPitch native", var3);
         return null;
      }
   }

   public static Float d(float var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("ElytraFollowLogic.wrapDegrees native", var3);
         return null;
      }
   }

   public static Float e(float var0, float var1, float var2) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("ElytraFollowLogic.stepAngle native", var5);
         return null;
      }
   }

   public static Float f(float var0, boolean var1, boolean var2, boolean var3, double var4, double var6, boolean var8, boolean var9) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var1, var2, var3, var4, var6, var8, var9);
      } catch (LinkageError var11) {
         b(var11);
         return null;
      } catch (IllegalArgumentException var12) {
         ReportOnce.report("ElytraFollowLogic.resolvePitch native", var12);
         return null;
      }
   }

   public static Boolean g(boolean var0, int var1, boolean var2, int var3, int var4, double var5, double var7, double var9, double var11, boolean var13) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1, var2, var3, var4, var5, var7, var9, var11, var13);
      } catch (LinkageError var15) {
         b(var15);
         return null;
      } catch (IllegalArgumentException var16) {
         ReportOnce.report("ElytraFollowLogic.shouldFireRocket native", var16);
         return null;
      }
   }

   public static Integer h(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, int var5, int var6, int var7) {
      if (!a()) {
         return null;
      }

      try {
         int var8 = f(var0, var1, var2, var3, var4, var5, var6, var7);
         if (var8 >= 0 && var8 <= 2) {
            return var8;
         }

         ReportOnce.report("ElytraFollowLogic.takeoffAction native result", new IllegalStateException("unexpected takeoff ordinal: " + var8));
         return null;
      } catch (LinkageError var9) {
         b(var9);
         return null;
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("ElytraFollowLogic.takeoffAction native", var10);
         return null;
      }
   }

   public static float i(float var0) {
      return a(var0);
   }

   public static float j(float var0) {
      return b(var0);
   }

   public static float k(float var0, float var1, float var2) {
      return c(var0, var1, var2);
   }

   public static float l(float var0, boolean var1, boolean var2, boolean var3, double var4, double var6, boolean var8, boolean var9) {
      return d(var0, var1, var2, var3, var4, var6, var8, var9);
   }

   public static boolean m(boolean var0, int var1, boolean var2, int var3, int var4, double var5, double var7, double var9, double var11, boolean var13) {
      return e(var0, var1, var2, var3, var4, var5, var7, var9, var11, var13);
   }

   public static int n(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, int var5, int var6, int var7) {
      return f(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private static native float a(float var0);

   private static native float b(float var0);

   private static native float c(float var0, float var1, float var2);

   private static native float d(float var0, boolean var1, boolean var2, boolean var3, double var4, double var6, boolean var8, boolean var9);

   private static native boolean e(boolean var0, int var1, boolean var2, int var3, int var4, double var5, double var7, double var9, double var11, boolean var13);

   private static native int f(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, int var5, int var6, int var7);

}
