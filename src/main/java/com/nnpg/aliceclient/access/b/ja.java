package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ja {
   public static final double a = 0.6;
   public static final double b = 0.91;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private ja() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      d.set(true);
      ReportOnce.report("NativeN12NavCoast." + var0, var1);
   }

   public static Boolean c(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         b("slippery", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12NavCoast.slippery", var4);
         return null;
      }
   }

   public static Double d(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2);
      } catch (LinkageError var5) {
         b("distance", var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12NavCoast.distance", var6);
         return null;
      }
   }

   public static Double e(double var0, double var2) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var2);
      } catch (LinkageError var5) {
         b("displacement", var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NativeN12NavCoast.displacement", var6);
         return null;
      }
   }

   public static Boolean f(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18
   ) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18);
      } catch (LinkageError var21) {
         b("endsWithin", var21);
         return null;
      } catch (IllegalArgumentException var22) {
         ReportOnce.report("NativeN12NavCoast.endsWithin", var22);
         return null;
      }
   }

   public static boolean g(double var0) {
      return a(var0);
   }

   public static double h(double var0, double var2) {
      return b(var0, var2);
   }

   public static double i(double var0, double var2) {
      return c(var0, var2);
   }

   public static boolean j(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18
   ) {
      return d(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18);
   }

   public static native boolean a(double var0);

   public static native double b(double var0, double var2);

   public static native double c(double var0, double var2);

   public static native boolean d(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18
   );

   static {
      String[] var10000 = new String[1];
      _u("ՑӖզԲݰܜܸܵԢЪՍٿ\u07b2ђӨ٨նێ", var10000, 0, 1, -1171699248);
      _s = var10000;
      c = _s[0];
}

}
