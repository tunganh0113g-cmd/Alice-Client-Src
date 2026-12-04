package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class rX {
   public static final int a = 4096;
   public static final int b = 4096;
   public static final int c = 6;
   private static final String d;
   private static final AtomicBoolean e = new AtomicBoolean(false);
private rX() {
   }

   public static boolean a() {
      return !e.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      e.set(true);
      ReportOnce.report("NativeN12W2PistonPlanner." + var0 + ".link", var1);
   }

   public static Integer c(double var0, double var2, double var4, double var6) {
      if (!a()) {
         return null;
      }

      int[] var8 = new int[1];

      try {
         if (!a(var0, var2, var4, var6, var8)) {
            return null;
         } else {
            return var8[0] >= 0 ? var8[0] : null;
         }
      } catch (UnsatisfiedLinkError var10) {
         b("primaryLook", var10);
         return null;
      } catch (LinkageError | RuntimeException var11) {
         ReportOnce.report("NativeN12W2PistonPlanner.primaryLook", var11);
         return null;
      }
   }

   public static Double d(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14, int var15) {
      if (a() && var15 >= 0 && var15 < 6) {
         double[] var16 = new double[1];

         try {
            return !b(var0, var2, var4, var6, var8, var10, var12, var13, var14, var15, var16) ? null : var16[0];
         } catch (UnsatisfiedLinkError var18) {
            b("pushDistance", var18);
            return null;
         } catch (LinkageError | RuntimeException var19) {
            ReportOnce.report("NativeN12W2PistonPlanner.pushDistance", var19);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean e(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22
   ) {
      if (!a()) {
         return null;
      }

      int[] var24 = new int[1];

      try {
         return !c(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24) ? null : var24[0] != 0;
      } catch (UnsatisfiedLinkError var26) {
         b("intersects", var26);
         return null;
      } catch (LinkageError | RuntimeException var27) {
         ReportOnce.report("NativeN12W2PistonPlanner.intersects", var27);
         return null;
      }
   }

   public static Boolean f(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      int var24
   ) {
      if (a() && var24 >= 0 && var24 < 6) {
         int[] var25 = new int[1];

         try {
            return !d(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24, var25) ? null : var25[0] != 0;
         } catch (UnsatisfiedLinkError var27) {
            b("overlapsAcross", var27);
            return null;
         } catch (LinkageError | RuntimeException var28) {
            ReportOnce.report("NativeN12W2PistonPlanner.overlapsAcross", var28);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double g(double var0, double var2, double var4, double var6, double var8, double var10, int var12, double var13, double[] var15) {
      if (a() && var12 >= 0 && var12 < 6 && var15 != null && var15.length % 6 == 0 && var15.length / 6 <= 4096) {
         double[] var16 = new double[1];

         try {
            return !e(var0, var2, var4, var6, var8, var10, var12, var13, var15, var16) ? null : var16[0];
         } catch (UnsatisfiedLinkError var18) {
            b("clipTravelShapes", var18);
            return null;
         } catch (LinkageError | RuntimeException var19) {
            ReportOnce.report("NativeN12W2PistonPlanner.clipTravelShapes", var19);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean h(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12) {
      if (a() && var12 != null && var12.length % 6 == 0 && var12.length / 6 <= 4096) {
         int[] var13 = new int[1];

         try {
            return !f(var0, var2, var4, var6, var8, var10, var12, var13) ? null : var13[0] != 0;
         } catch (UnsatisfiedLinkError var15) {
            b("overlapsShapes", var15);
            return null;
         } catch (LinkageError | RuntimeException var16) {
            ReportOnce.report("NativeN12W2PistonPlanner.overlapsShapes", var16);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var2, var4, var6, var8, var10);
      } catch (UnsatisfiedLinkError var13) {
         b("cells", var13);
         return null;
      } catch (LinkageError | RuntimeException var14) {
         ReportOnce.report("NativeN12W2PistonPlanner.cells", var14);
         return null;
      }
   }

   public static native boolean a(double var0, double var2, double var4, double var6, int[] var8);

   public static native boolean b(
      double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14, int var15, double[] var16
   );

   public static native boolean c(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      int[] var24
   );

   public static native boolean d(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      int var24,
      int[] var25
   );

   public static native boolean e(
      double var0, double var2, double var4, double var6, double var8, double var10, int var12, double var13, double[] var15, double[] var16
   );

   public static native boolean f(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12, int[] var13);

   public static native int[] g(double var0, double var2, double var4, double var6, double var8, double var10);

   static {
      String[] var10000 = new String[1];
      _u("מڝԨՀ܇ԼݬߓѮ؆׆Կқݐъ҇թ܊֡ҝݞԤս۲\u0603", var10000, 0, 1, -1257513963);
      _s = var10000;
      d = _s[0];
}

}
