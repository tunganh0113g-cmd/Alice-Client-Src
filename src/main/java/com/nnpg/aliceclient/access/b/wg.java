package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class wg {
   public static final int a = 4096;
private wg() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(double[] var0) {
      return var0 != null && var0.length <= 24576 && var0.length % 6 == 0;
   }

   public static Boolean c(boolean var0, boolean var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2);
      } catch (LinkageError | IllegalArgumentException var4) {
         ReportOnce.report("NavFooting.passableCell native", var4);
         return null;
      }
   }

   public static Boolean d(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5, double[] var7, boolean var8, boolean var9) {
      if (a() && b(var7)) {
         try {
            return b(var0, var1, var2, var3, var4, var5, var7, var8, var9);
         } catch (LinkageError | IllegalArgumentException var11) {
            ReportOnce.report("NavFooting.standableFloor native", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean e(
      int var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      double var18,
      double[] var20,
      boolean var21,
      boolean var22,
      boolean var23,
      boolean var24,
      boolean var25,
      boolean var26,
      boolean var27
   ) {
      if (a() && b(var20)) {
         try {
            return c(
               var0,
               var1,
               var2,
               var3,
               var4,
               var5,
               var6,
               var7,
               var8,
               var9,
               var10,
               var11,
               var12,
               var13,
               var14,
               var15,
               var16,
               var17,
               var18,
               var20,
               var21,
               var22,
               var23,
               var24,
               var25,
               var26,
               var27
            );
         } catch (LinkageError | IllegalArgumentException var29) {
            ReportOnce.report("NavFooting.evaluateStand native", var29);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean f(boolean var0, boolean var1, boolean var2) {
      return a(var0, var1, var2);
   }

   public static boolean g(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5, double[] var7, boolean var8, boolean var9) {
      return b(var0, var1, var2, var3, var4, var5, var7, var8, var9);
   }

   public static boolean h(
      int var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      double var18,
      double[] var20,
      boolean var21,
      boolean var22,
      boolean var23,
      boolean var24,
      boolean var25,
      boolean var26,
      boolean var27
   ) {
      return c(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26,
         var27
      );
   }

   public static native boolean a(boolean var0, boolean var1, boolean var2);

   public static native boolean b(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5, double[] var7, boolean var8, boolean var9);

   public static native boolean c(
      int var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      double var18,
      double[] var20,
      boolean var21,
      boolean var22,
      boolean var23,
      boolean var24,
      boolean var25,
      boolean var26,
      boolean var27
   );

}
