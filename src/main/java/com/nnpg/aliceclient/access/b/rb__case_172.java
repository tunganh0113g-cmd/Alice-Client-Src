package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class rb {
   public static final int a = 5;
   public static final int b = 8;
   public static final int c = 40;
   public static final int d = 12;
   public static final int e = 16;
   public static final int f = 5;
   public static final int g = 60;
   public static final int h = 80;
   private static volatile boolean i;
private rb() {
   }

   public static boolean a() {
      return !i && dk.b();
   }

   private static void b(LinkageError var0) {
      i = true;
      ReportOnce.report("NativeN12W2EspPlus.linkage", var0);
   }

   public static double[] c(double var0, double var2, double var4, double var6, double var8, double var10, int var12) {
      if (a() && h(var0, var2, var4, var6, var8, var10)) {
         try {
            double[] var13 = a(var0, var2, var4, var6, var8, var10, var12);
            return var13 != null && var13.length == 40 ? var13 : null;
         } catch (LinkageError var14) {
            b(var14);
            return null;
         } catch (VirtualMachineError var15) {
            throw var15;
         } catch (Exception var16) {
            ReportOnce.report("NativeN12W2EspPlus.glowLayers", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Float d(float var0, float var1) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (VirtualMachineError var4) {
         throw var4;
      } catch (Exception var5) {
         ReportOnce.report("NativeN12W2EspPlus.healthFraction", var5);
         return null;
      }
   }

   public static double e(int var0, float var1, int var2) {
      if (!a()) {
         return Double.NaN;
      }

      try {
         return c(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return Double.NaN;
      } catch (VirtualMachineError var5) {
         throw var5;
      } catch (Exception var6) {
         ReportOnce.report("NativeN12W2EspPlus.hurtBlend", var6);
         return Double.NaN;
      }
   }

   public static int[] f(int var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (!a()) {
         return null;
      }

      try {
         int[] var8 = d(var0, var1, var2, var3, var4, var5, var6, var7);
         int var9 = var7 ? 80 : 60;
         return var8 != null && var8.length == var9 ? var8 : null;
      } catch (LinkageError var10) {
         b(var10);
         return null;
      } catch (VirtualMachineError var11) {
         throw var11;
      } catch (Exception var12) {
         ReportOnce.report("NativeN12W2EspPlus.box2d", var12);
         return null;
      }
   }

   public static int[] g(int var0, int var1, int var2, float var3, int var4) {
      if (!a()) {
         return null;
      }

      try {
         int[] var5 = e(var0, var1, var2, var3, var4);
         return var5 != null && var5.length == 10 ? var5 : null;
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (VirtualMachineError var7) {
         throw var7;
      } catch (Exception var8) {
         ReportOnce.report("NativeN12W2EspPlus.healthBar", var8);
         return null;
      }
   }

   private static boolean h(double var0, double var2, double var4, double var6, double var8, double var10) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && Double.isFinite(var10);
   }

   public static double[] i(double var0, double var2, double var4, double var6, double var8, double var10, int var12) {
      return a(var0, var2, var4, var6, var8, var10, var12);
   }

   public static float j(float var0, float var1) {
      return b(var0, var1);
   }

   public static double k(int var0, float var1, int var2) {
      return c(var0, var1, var2);
   }

   public static int[] l(int var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static int[] m(int var0, int var1, int var2, float var3, int var4) {
      return e(var0, var1, var2, var3, var4);
   }

   private static native double[] a(double var0, double var2, double var4, double var6, double var8, double var10, int var12);

   private static native float b(float var0, float var1);

   private static native double c(int var0, float var1, int var2);

   private static native int[] d(int var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7);

   private static native int[] e(int var0, int var1, int var2, float var3, int var4);

}
