package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class jV {
   public static final int a = 4096;
   public static final int b = 36;
   public static final int c = 0;
   public static final int d = 1;
   public static final int e = 2;
   public static final int f = 3;
   public static final int g = 4;
   public static final int h = 5;
   public static final int i = 6;
   public static final int j = 7;
   public static final int k = 8;
   public static final int l = 0;
   public static final int m = 1;
   public static final int n = 2;
   public static final int o = 3;
   public static final int p = 4;
   public static final int q = 0;
   public static final int r = 1;
   public static final int s = 2;
   public static final int t = 3;
   public static final int u = 4;
   public static final int v = 5;
   public static final int w = 6;
   private static final String x;
   private static final AtomicBoolean y = new AtomicBoolean(false);
private jV() {
   }

   public static boolean a() {
      return !y.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      y.set(true);
      ReportOnce.report("NativeN12GlassClimb." + var0, var1);
   }

   public static Boolean c(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2, var3, var4, var5);
      } catch (UnsatisfiedLinkError var7) {
         b("canBeginFrom", var7);
         return null;
      } catch (LinkageError | RuntimeException var8) {
         ReportOnce.report("NativeN12GlassClimb.canBeginFrom", var8);
         return null;
      }
   }

   public static Boolean d(double var0, double var2, double var4, double var6, boolean var8) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2, var4, var6, var8);
      } catch (UnsatisfiedLinkError var10) {
         b("settled", var10);
         return null;
      } catch (LinkageError | RuntimeException var11) {
         ReportOnce.report("NativeN12GlassClimb.settled", var11);
         return null;
      }
   }

   public static int[] e(double var0, double var2, float var4) {
      if (!a()) {
         return null;
      }

      try {
         int[] var5 = c(var0, var2, var4);
         return var5 != null && var5.length == 2 ? var5 : null;
      } catch (UnsatisfiedLinkError var6) {
         b("keysToward", var6);
         return null;
      } catch (LinkageError | RuntimeException var7) {
         ReportOnce.report("NativeN12GlassClimb.keysToward", var7);
         return null;
      }
   }

   public static int[] f(int var0, int var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         int[] var3 = d(var0, var1, var2);
         return var3 != null && var3.length == 3 ? var3 : null;
      } catch (UnsatisfiedLinkError var4) {
         b("holdInputState", var4);
         return null;
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12GlassClimb.holdInputState", var5);
         return null;
      }
   }

   public static Boolean g(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var2, var4, var6, var8, var10, var12, var13, var14);
      } catch (UnsatisfiedLinkError var16) {
         b("bodyBlocksPlacement", var16);
         return null;
      } catch (LinkageError | RuntimeException var17) {
         ReportOnce.report("NativeN12GlassClimb.bodyBlocksPlacement", var17);
         return null;
      }
   }

   public static Boolean h(boolean var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1, var2, var3, var5, var7, var9, var11, var13, var14, var15);
      } catch (UnsatisfiedLinkError var17) {
         b("atDestination", var17);
         return null;
      } catch (LinkageError | RuntimeException var18) {
         ReportOnce.report("NativeN12GlassClimb.atDestination", var18);
         return null;
      }
   }

   public static double[] i(int var0, int var1, int var2, int var3, double[] var4) {
      if (a() && var4 != null && var4.length != 0 && var4.length % 6 == 0 && var4.length <= 24576) {
         try {
            return g(var0, var1, var2, var3, var4);
         } catch (UnsatisfiedLinkError var6) {
            b("anchorHitPoints", var6);
            return null;
         } catch (LinkageError | RuntimeException var7) {
            ReportOnce.report("NativeN12GlassClimb.anchorHitPoints", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] j(int var0, int var1, int var2, int var3, boolean var4, boolean var5, boolean var6, boolean var7, byte[] var8) {
      if (a() && var8 != null && var8.length == 36) {
         try {
            int[] var9 = h(var0, var1, var2, var3, var4, var5, var6, var7, var8);
            return var9 != null && var9.length == 3 ? var9 : null;
         } catch (UnsatisfiedLinkError var10) {
            b("evaluateSelectGlass", var10);
            return null;
         } catch (LinkageError | RuntimeException var11) {
            ReportOnce.report("NativeN12GlassClimb.evaluateSelectGlass", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean k(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      } catch (UnsatisfiedLinkError var10) {
         b("matchesInventoryClick", var10);
         return null;
      } catch (LinkageError | RuntimeException var11) {
         ReportOnce.report("NativeN12GlassClimb.matchesInventoryClick", var11);
         return null;
      }
   }

   public static Boolean l(boolean var0, boolean var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         return j(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      } catch (UnsatisfiedLinkError var10) {
         b("matchesInventorySlotAck", var10);
         return null;
      } catch (LinkageError | RuntimeException var11) {
         ReportOnce.report("NativeN12GlassClimb.matchesInventorySlotAck", var11);
         return null;
      }
   }

   public static int[] m(
      int var0,
      boolean var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      boolean var15,
      int var16,
      int var17,
      int var18,
      int var19
   ) {
      if (!a()) {
         return null;
      }

      try {
         int[] var20 = k(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15, var16, var17, var18, var19);
         return var20 != null && var20.length == 5 ? var20 : null;
      } catch (UnsatisfiedLinkError var21) {
         b("advanceTickKinematics", var21);
         return null;
      } catch (LinkageError | RuntimeException var22) {
         ReportOnce.report("NativeN12GlassClimb.advanceTickKinematics", var22);
         return null;
      }
   }

   public static int[] n(
      int var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      int var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      int var20,
      int var21,
      int var22,
      int var23,
      int var24,
      int var25,
      float var26
   ) {
      if (!a()) {
         return null;
      }

      try {
         int[] var27 = l(
            var0, var1, var2, var3, var4, var5, var6, var7, var8, var10, var12, var14, var16, var18, var20, var21, var22, var23, var24, var25, var26
         );
         return var27 != null && var27.length == 5 ? var27 : null;
      } catch (UnsatisfiedLinkError var28) {
         b("evaluatePrePlacementGate", var28);
         return null;
      } catch (LinkageError | RuntimeException var29) {
         ReportOnce.report("NativeN12GlassClimb.evaluatePrePlacementGate", var29);
         return null;
      }
   }

   public static int[] o(boolean var0, boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, float var10) {
      if (!a()) {
         return null;
      }

      try {
         int[] var11 = m(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
         return var11 != null && var11.length == 4 ? var11 : null;
      } catch (UnsatisfiedLinkError var12) {
         b("evaluatePostHitGate", var12);
         return null;
      } catch (LinkageError | RuntimeException var13) {
         ReportOnce.report("NativeN12GlassClimb.evaluatePostHitGate", var13);
         return null;
      }
   }

   public static boolean p(int var0, int var1, int var2, int var3, int var4, int var5) {
      return a(var0, var1, var2, var3, var4, var5);
   }

   public static boolean q(double var0, double var2, double var4, double var6, boolean var8) {
      return b(var0, var2, var4, var6, var8);
   }

   public static int[] r(double var0, double var2, float var4) {
      return c(var0, var2, var4);
   }

   public static int[] s(int var0, int var1, boolean var2) {
      return d(var0, var1, var2);
   }

   public static boolean t(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14) {
      return e(var0, var2, var4, var6, var8, var10, var12, var13, var14);
   }

   public static boolean u(boolean var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15) {
      return f(var0, var1, var2, var3, var5, var7, var9, var11, var13, var14, var15);
   }

   public static double[] v(int var0, int var1, int var2, int var3, double[] var4) {
      return g(var0, var1, var2, var3, var4);
   }

   public static int[] w(int var0, int var1, int var2, int var3, boolean var4, boolean var5, boolean var6, boolean var7, byte[] var8) {
      return h(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean x(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return i(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean y(boolean var0, boolean var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8) {
      return j(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int[] z(
      int var0,
      boolean var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      boolean var15,
      int var16,
      int var17,
      int var18,
      int var19
   ) {
      return k(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15, var16, var17, var18, var19);
   }

   public static int[] A(
      int var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      int var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      int var20,
      int var21,
      int var22,
      int var23,
      int var24,
      int var25,
      float var26
   ) {
      return l(var0, var1, var2, var3, var4, var5, var6, var7, var8, var10, var12, var14, var16, var18, var20, var21, var22, var23, var24, var25, var26);
   }

   public static int[] B(boolean var0, boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, float var10) {
      return m(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static native boolean a(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native boolean b(double var0, double var2, double var4, double var6, boolean var8);

   public static native int[] c(double var0, double var2, float var4);

   public static native int[] d(int var0, int var1, boolean var2);

   public static native boolean e(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14);

   public static native boolean f(
      boolean var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15
   );

   public static native double[] g(int var0, int var1, int var2, int var3, double[] var4);

   public static native int[] h(int var0, int var1, int var2, int var3, boolean var4, boolean var5, boolean var6, boolean var7, byte[] var8);

   public static native boolean i(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

   public static native boolean j(boolean var0, boolean var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8);

   public static native int[] k(
      int var0,
      boolean var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      boolean var15,
      int var16,
      int var17,
      int var18,
      int var19
   );

   public static native int[] l(
      int var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      int var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      int var20,
      int var21,
      int var22,
      int var23,
      int var24,
      int var25,
      float var26
   );

   public static native int[] m(boolean var0, boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, float var10);

   static {
      String[] var10000 = new String[1];
      _u("ЄۼՋ݇۷ԜёРԪڲҴܡݧѤީԟҥޒئޅ", var10000, 0, 1, -1003538745);
      _s = var10000;
      x = _s[0];
}

}
