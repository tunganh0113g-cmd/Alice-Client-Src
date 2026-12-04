package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class av {
   public static final int a = 3000;
   public static final int b = 4;
   public static final int c = 262144;
   public static final int d = 0;
   public static final int e = 1;
   public static final int f = 2;
   private static volatile boolean g;
private av() {
   }

   public static boolean a() {
      return !g && dk.b();
   }

   private static void b(LinkageError var0) {
      g = true;
      ReportOnce.report("NativeN12WalkAstar.linkage", var0);
   }

   public static int[] c(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8) {
      if (a() && d(var0, var6, var7, var8)) {
         try {
            int[] var10 = a(var0, var1, var2, var3, var4, var5, var6, var7, var8);
            return var10 != null && var10.length % 3 == 0 ? var10 : null;
         } catch (LinkageError var11) {
            b(var11);
            return null;
         } catch (IllegalArgumentException var12) {
            ReportOnce.report("AutoWalkPathfinder.find native", var12);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean d(int[] var0, int var1, int var2, double var3) {
      if (var0 == null || var1 <= 0 || var1 > 3000 || var2 < 0) {
         return false;
      } else if (!Double.isNaN(var3) && !(var3 <= 1.0) && !(var3 >= 2.0)) {
         byte var5 = 7;
         return var0.length % var5 == 0 && var0.length / var5 <= 262144;
      } else {
         return false;
      }
   }

   public static int[] e(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8) {
      return a(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static native int[] a(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8);

}
