package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class fV {
   public static final double a = 2.0;
   public static final int b = 4096;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private fV() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      d.set(true);
      ReportOnce.report("NativeN12NoGhost." + var0, var1);
   }

   public static boolean c(int[] var0, byte[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length % 3 != 0) {
            return false;
         }

         int var2 = var0.length / 3;
         return var2 <= 4096 && var1.length >= var2;
      } else {
         return false;
      }
   }

   public static Boolean d(boolean var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var3, var5, var7, var9, var11, var13, var14, var15);
      } catch (UnsatisfiedLinkError var17) {
         b("farEnough", var17);
         return null;
      } catch (LinkageError | RuntimeException var18) {
         ReportOnce.report("NativeN12NoGhost.farEnough", var18);
         return null;
      }
   }

   public static Boolean e(
      boolean var0, boolean var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, int var16, int var17
   ) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15, var16, var17);
      } catch (UnsatisfiedLinkError var19) {
         b("breakGhost", var19);
         return null;
      } catch (LinkageError | RuntimeException var20) {
         ReportOnce.report("NativeN12NoGhost.breakGhost", var20);
         return null;
      }
   }

   public static Boolean f(
      boolean var0, boolean var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, int var16
   ) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var4, var6, var8, var10, var12, var14, var15, var16);
      } catch (UnsatisfiedLinkError var18) {
         b("placeGhost", var18);
         return null;
      } catch (LinkageError | RuntimeException var19) {
         ReportOnce.report("NativeN12NoGhost.placeGhost", var19);
         return null;
      }
   }

   public static double[] g(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double[] var14) {
      if (var14 != null && var14.length >= 6 && a()) {
         try {
            return !d(var0, var2, var4, var6, var8, var10, var12, var14) ? null : var14;
         } catch (UnsatisfiedLinkError var16) {
            b("expandedBoxBounds", var16);
            return null;
         } catch (LinkageError | RuntimeException var17) {
            ReportOnce.report("NativeN12NoGhost.expandedBoxBounds", var17);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean h(
      boolean var0,
      boolean var1,
      boolean var2,
      boolean var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      int[] var16,
      byte[] var17
   ) {
      if (a() && c(var16, var17)) {
         try {
            return e(var0, var1, var2, var3, var4, var6, var8, var10, var12, var14, var16, var17);
         } catch (UnsatisfiedLinkError var19) {
            b("evaluateBatch", var19);
            return false;
         } catch (LinkageError | RuntimeException var20) {
            ReportOnce.report("NativeN12NoGhost.evaluateBatch", var20);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean i(boolean var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15) {
      return a(var0, var1, var3, var5, var7, var9, var11, var13, var14, var15);
   }

   public static boolean j(
      boolean var0, boolean var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, int var16, int var17
   ) {
      return b(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15, var16, var17);
   }

   public static boolean k(
      boolean var0, boolean var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, int var16
   ) {
      return c(var0, var1, var2, var4, var6, var8, var10, var12, var14, var15, var16);
   }

   public static boolean l(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double[] var14) {
      return d(var0, var2, var4, var6, var8, var10, var12, var14);
   }

   public static boolean m(
      boolean var0,
      boolean var1,
      boolean var2,
      boolean var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      int[] var16,
      byte[] var17
   ) {
      return e(var0, var1, var2, var3, var4, var6, var8, var10, var12, var14, var16, var17);
   }

   public static native boolean a(boolean var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15);

   public static native boolean b(
      boolean var0, boolean var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, int var16, int var17
   );

   public static native boolean c(
      boolean var0, boolean var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, int var16
   );

   public static native boolean d(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double[] var14);

   public static native boolean e(
      boolean var0,
      boolean var1,
      boolean var2,
      boolean var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      int[] var16,
      byte[] var17
   );

   static {
      String[] var10000 = new String[1];
      _u("՝Ԥցޠ߸ےۼвԅ\u074bҐӹߍ\u05fdں٤ܽ", var10000, 0, 1, 733573340);
      _s = var10000;
      c = _s[0];
}

}
