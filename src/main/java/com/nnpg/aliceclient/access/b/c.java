package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class c {
   public static final int a = 4096;
   public static final int b = 8192;
   public static final int c = 262144;
   private static volatile boolean d;
private c() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12W2TracersTriangles.linkage", var0);
   }

   public static int[] c(double[] var0, int[] var1, int var2) {
      if (a() && h(var0, var1, var2)) {
         try {
            return a(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2TracersTriangles.rasterizeBatch", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] d(double[] var0, int[] var1, int var2) {
      return a(var0, var1, var2);
   }

   public static double[] e(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
      return b(var0, var2, var4, var6, var8, var10, var12);
   }

   public static int[] f(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
      return c(var0, var2, var4, var6, var8, var10, var12);
   }

   public static int[] g(double var0, double var2, double var4) {
      return d(var0, var2, var4);
   }

   private static boolean h(double[] var0, int[] var1, int var2) {
      if (var0 == null || var1 == null) {
         return false;
      } else if (var2 >= 0 && var2 <= 4096) {
         return var1.length < var2 ? false : var2 <= var0.length / 6;
      } else {
         return false;
      }
   }

   private static native int[] a(double[] var0, int[] var1, int var2);

   private static native double[] b(double var0, double var2, double var4, double var6, double var8, double var10, double var12);

   private static native int[] c(double var0, double var2, double var4, double var6, double var8, double var10, double var12);

   private static native int[] d(double var0, double var2, double var4);

}
