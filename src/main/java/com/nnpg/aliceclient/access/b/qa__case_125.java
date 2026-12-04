package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class qa {
   private static volatile boolean a;
private qa() {
   }

   public static boolean a() {
      return !a && dk.b();
   }

   public static Boolean b(double var0, int var2, boolean var3) {
      if (a() && Double.isFinite(var0)) {
         try {
            return a(var0, var2, var3);
         } catch (LinkageError var5) {
            a = true;
            ReportOnce.report("NavFallPolicy.survivable native", var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NavFallPolicy.survivable native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double c(int var0, boolean var1) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1);
      } catch (LinkageError var3) {
         a = true;
         ReportOnce.report("NavFallPolicy.fallDamage native", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NavFallPolicy.fallDamage native", var4);
         return null;
      }
   }

   public static boolean d(double var0, int var2, boolean var3) {
      return a(var0, var2, var3);
   }

   public static double e(int var0, boolean var1) {
      return b(var0, var1);
   }

   private static native boolean a(double var0, int var2, boolean var3);

   private static native double b(int var0, boolean var1);

}
