package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class x {
   public static final int a = 384;
   public static final double b = 2.0;
private x() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 <= 384;
   }

   public static boolean c(int var0) {
      return var0 >= -1 && var0 <= 3;
   }

   public static boolean d(int[] var0) {
      return var0 != null && var0.length == 3;
   }

   public static Double e(int var0, boolean var1, int var2) {
      if (a() && b(var2)) {
         try {
            return a(var0, var1, var2);
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("NavBubbleColumn.surface native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean f(double var0, int var2, double var3) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2, var3);
      } catch (LinkageError | IllegalArgumentException var6) {
         ReportOnce.report("NavBubbleColumn.holds native", var6);
         return null;
      }
   }

   public static Boolean g(int var0, boolean var1, int var2, double var3) {
      if (a() && b(var2)) {
         try {
            return c(var0, var1, var2, var3);
         } catch (LinkageError | IllegalArgumentException var6) {
            ReportOnce.report("NavBubbleColumn.holdsColumn native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         int[] var6 = d(var0, var2, var4);
         return d(var6) ? var6 : null;
      } catch (LinkageError | IllegalArgumentException var7) {
         ReportOnce.report("NavBubbleColumn.floorBlockPos native", var7);
         return null;
      }
   }

   public static Integer i(double var0, int var2, boolean var3, int var4) {
      if (a() && c(var4)) {
         try {
            return e(var0, var2, var3, var4);
         } catch (LinkageError | IllegalArgumentException var6) {
            ReportOnce.report("NavBubbleColumn.resolveHeldCellY native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double j(int var0, boolean var1, int var2) {
      return a(var0, var1, var2);
   }

   public static boolean k(double var0, int var2, double var3) {
      return b(var0, var2, var3);
   }

   public static boolean l(int var0, boolean var1, int var2, double var3) {
      return c(var0, var1, var2, var3);
   }

   public static int[] m(double var0, double var2, double var4) {
      return d(var0, var2, var4);
   }

   public static int n(double var0, int var2, boolean var3, int var4) {
      return e(var0, var2, var3, var4);
   }

   public static native double a(int var0, boolean var1, int var2);

   public static native boolean b(double var0, int var2, double var3);

   public static native boolean c(int var0, boolean var1, int var2, double var3);

   public static native int[] d(double var0, double var2, double var4);

   public static native int e(double var0, int var2, boolean var3, int var4);

}
