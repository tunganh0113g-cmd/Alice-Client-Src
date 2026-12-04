package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class mJ {
private mJ() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int[] var0) {
      return var0 != null && var0.length == 3;
   }

   public static Boolean c(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      } catch (LinkageError | IllegalArgumentException var10) {
         ReportOnce.report("SupplyRegion.contains native", var10);
         return null;
      }
   }

   public static Integer d(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var4, var5, var6, var7);
      } catch (LinkageError | IllegalArgumentException var9) {
         ReportOnce.report("SupplyRegion.horizontalDistance native", var9);
         return null;
      }
   }

   public static Boolean e(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      } catch (LinkageError | IllegalArgumentException var10) {
         ReportOnce.report("SupplyRegion.coveredFrom native", var10);
         return null;
      }
   }

   public static int[] f(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (!a()) {
         return null;
      }

      try {
         int[] var10 = d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         return b(var10) ? var10 : null;
      } catch (LinkageError | IllegalArgumentException var11) {
         ReportOnce.report("SupplyRegion.nextUncoveredPoint native", var11);
         return null;
      }
   }

   public static boolean g(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return a(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int h(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static boolean i(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int[] j(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static native boolean a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

   public static native int b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7);

   public static native boolean c(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

   public static native int[] d(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9);

}
