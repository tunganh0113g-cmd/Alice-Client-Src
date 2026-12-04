package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class eT {
   public static final int a = 262144;
   public static final int b = 4096;
   public static final int c = 32;
   public static final int d = 0;
   public static final int e = 1;
   public static final int f = 2;
   public static final int g = -1;
   public static final int h = 0;
   public static final int i = 1;
   public static final int j = 2;
   private static volatile boolean k;
private eT() {
   }

   public static boolean a() {
      return !k && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      k = true;
      ReportOnce.report(var0, var1);
   }

   public static Long c(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1);
      } catch (LinkageError var3) {
         b("RenderedSchematicIndex.chunkKey native", var3);
         return null;
      }
   }

   public static Boolean d(int var0, int var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2);
      } catch (LinkageError var4) {
         b("RenderedSchematicIndex.requirePackableCell native", var4);
         return null;
      }
   }

   public static Boolean e(boolean var0, int var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2);
      } catch (LinkageError var4) {
         b("RenderedSchematicIndex.verifiedLayer native", var4);
         return null;
      }
   }

   public static int f(int var0, boolean var1, boolean var2) {
      if (!a()) {
         return -1;
      }

      try {
         return d(var0, var1, var2);
      } catch (LinkageError var4) {
         b("RenderedSchematicIndex.statusPredicates native", var4);
         return -1;
      }
   }

   public static Boolean g(int var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1, var2, var3, var4, var5);
      } catch (LinkageError var7) {
         b("RenderedSchematicIndex.replaces native", var7);
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (!a()) {
         return null;
      }

      try {
         int[] var11 = f(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
         if (var11 != null && var11.length == 6) {
            return var11;
         }

         ReportOnce.report("RenderedSchematicIndex.clippedBounds native", new IllegalStateException("invalid clipped bounds result"));
         return null;
      } catch (LinkageError var12) {
         b("RenderedSchematicIndex.clippedBounds native", var12);
         return null;
      }
   }

   public static Boolean i(int var0, int var1, int var2, int[] var3) {
      if (a() && r(var3)) {
         try {
            return g(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b("RenderedSchematicIndex.nearSchematic native", var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("RenderedSchematicIndex.nearSchematic input", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean j(int var0, int var1, int[] var2) {
      if (a() && r(var2)) {
         try {
            return h(var0, var1, var2);
         } catch (LinkageError var4) {
            b("RenderedSchematicIndex.chunkNearSchematic native", var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("RenderedSchematicIndex.chunkNearSchematic input", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (!a()) {
         return null;
      }

      try {
         int[] var10 = i(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         if (var10 != null && var10.length == 5) {
            return var10;
         }

         ReportOnce.report("RenderedSchematicIndex.transformCoords native", new IllegalStateException("invalid transform result"));
         return null;
      } catch (LinkageError var11) {
         b("RenderedSchematicIndex.transformCoords native", var11);
         return null;
      }
   }

   public static int[] l(int[] var0, int[] var1, int[] var2, int var3, int var4, int var5) {
      if (a() && s(var0, var1, var2)) {
         try {
            int[] var6 = j(var0, var1, var2, var3, var4, var5);
            if (w(var6, var0.length)) {
               return var6;
            }

            ReportOnce.report("RenderedSchematicIndex.sortLayerNearest result", new IllegalStateException("invalid sort permutation"));
            return null;
         } catch (LinkageError var7) {
            b("RenderedSchematicIndex.sortLayerNearest native", var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("RenderedSchematicIndex.sortLayerNearest input", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] m(int[] var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6) {
      if (a() && s(var0, var1, var2) && var6 >= 0 && var6 <= 262144) {
         try {
            int[] var7 = k(var0, var1, var2, var3, var4, var5, var6);
            int var8 = Math.min(var0.length, var6);
            if (x(var7, var0.length, var8)) {
               return var7;
            }

            ReportOnce.report("RenderedSchematicIndex.selectTopDeferred result", new IllegalStateException("invalid deferred selection"));
            return null;
         } catch (LinkageError var9) {
            b("RenderedSchematicIndex.selectTopDeferred native", var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("RenderedSchematicIndex.selectTopDeferred input", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] n(
      int[] var0,
      int[] var1,
      int[] var2,
      byte[] var3,
      byte[] var4,
      byte[] var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13
   ) {
      if (a() && t(var0, var1, var2, var3, var4, var5)) {
         try {
            int[] var14 = l(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
            int var15 = Math.max(1, var9);
            if (u(var14, var0.length, var15)) {
               return var14;
            }

            ReportOnce.report("RenderedSchematicIndex.evaluateHeldLayerPass result", new IllegalStateException("invalid held layer output"));
            return null;
         } catch (LinkageError var16) {
            b("RenderedSchematicIndex.evaluateHeldLayerPass native", var16);
            return null;
         } catch (IllegalArgumentException var17) {
            ReportOnce.report("RenderedSchematicIndex.evaluateHeldLayerPass input", var17);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int o(int[] var0, int[] var1, int[] var2, byte[] var3, int var4, int var5, int var6, double var7) {
      if (a() && v(var0, var1, var2, var3)) {
         try {
            int var9 = m(var0, var1, var2, var3, var4, var5, var6, var7);
            if (var9 >= -1 && var9 < var0.length) {
               return var9;
            }

            ReportOnce.report("RenderedSchematicIndex.nearestNeededCell result", new IllegalStateException("invalid nearest index"));
            return -2;
         } catch (LinkageError var10) {
            b("RenderedSchematicIndex.nearestNeededCell native", var10);
            return -2;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("RenderedSchematicIndex.nearestNeededCell input", var11);
            return -2;
         }
      } else {
         return -2;
      }
   }

   public static int p(String var0) {
      if ("X".equals(var0)) {
         return 0;
      } else if ("Y".equals(var0)) {
         return 1;
      } else {
         return "Z".equals(var0) ? 2 : -1;
      }
   }

   public static int q(String var0) {
      if ("ALL".equals(var0)) {
         return 0;
      } else if ("NONE".equals(var0)) {
         return 1;
      } else {
         return "WITH_NON_AIR".equals(var0) ? 2 : -1;
      }
   }

   public static boolean r(int[] var0) {
      return var0 != null && var0.length % 6 == 0 && var0.length <= 24576;
   }

   public static boolean s(int[] var0, int[] var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         return var3 <= 262144 && var1.length == var3 && var2.length == var3;
      } else {
         return false;
      }
   }

   public static boolean t(int[] var0, int[] var1, int[] var2, byte[] var3, byte[] var4, byte[] var5) {
      if (s(var0, var1, var2) && var3 != null && var4 != null && var5 != null) {
         int var6 = var0.length;
         if (var3.length == var6 && var4.length == var6 && var5.length == var6) {
            for (int var7 = 0; var7 < var6; var7++) {
               byte var8 = var3[var7];
               byte var9 = var4[var7];
               byte var10 = var5[var7];
               if (var8 != 0 && var8 != 1 && var8 != 2 || var9 != 0 && var9 != 1 || var10 != 0 && var10 != 1) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean u(int[] var0, int var1, int var2) {
      if (var0 != null && var0.length >= 7 && var0.length <= 7 + Math.min(var1, Math.max(1, var2))) {
         if ((var0[0] == 0 || var0[0] == 1) && (var0[1] == 0 || var0[1] == 1)) {
            if (var0[2] != var1 || var0[3] < 0 || var0[3] > var1 || var0[4] < 0 || var0[4] > var1) {
               return false;
            }

            if (var0[5] >= -1 && var0[5] < var1 && var0[6] >= -1 && var0[6] < var1) {
               for (int var3 = 7; var3 < var0.length; var3++) {
                  if (var0[var3] < 0 || var0[var3] >= var1) {
                     return false;
                  }
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean v(int[] var0, int[] var1, int[] var2, byte[] var3) {
      if (s(var0, var1, var2) && var3 != null && var3.length == var0.length) {
         for (byte var7 : var3) {
            if (var7 != 0 && var7 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean w(int[] var0, int var1) {
      if (var0 != null && var0.length == var1) {
         boolean[] var2 = new boolean[var1];

         for (int var6 : var0) {
            if (var6 < 0 || var6 >= var1 || var2[var6]) {
               return false;
            }

            var2[var6] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean x(int[] var0, int var1, int var2) {
      if (var0 != null && var0.length <= var2) {
         boolean[] var3 = new boolean[var1];

         for (int var7 : var0) {
            if (var7 < 0 || var7 >= var1 || var3[var7]) {
               return false;
            }

            var3[var7] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static long y(int var0, int var1) {
      return a(var0, var1);
   }

   public static boolean z(int var0, int var1, int var2) {
      return b(var0, var1, var2);
   }

   public static boolean A(boolean var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static int B(int var0, boolean var1, boolean var2) {
      return d(var0, var1, var2);
   }

   public static boolean C(int var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return e(var0, var1, var2, var3, var4, var5);
   }

   public static int[] D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      return f(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static boolean E(int var0, int var1, int var2, int[] var3) {
      return g(var0, var1, var2, var3);
   }

   public static boolean F(int var0, int var1, int[] var2) {
      return h(var0, var1, var2);
   }

   public static int[] G(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      return i(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static int[] H(int[] var0, int[] var1, int[] var2, int var3, int var4, int var5) {
      return j(var0, var1, var2, var3, var4, var5);
   }

   public static int[] I(int[] var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6) {
      return k(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] J(
      int[] var0,
      int[] var1,
      int[] var2,
      byte[] var3,
      byte[] var4,
      byte[] var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13
   ) {
      return l(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   public static int K(int[] var0, int[] var1, int[] var2, byte[] var3, int var4, int var5, int var6, double var7) {
      return m(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static native long a(int var0, int var1);

   public static native boolean b(int var0, int var1, int var2);

   public static native boolean c(boolean var0, int var1, int var2);

   public static native int d(int var0, boolean var1, boolean var2);

   public static native boolean e(int var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5);

   public static native int[] f(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10);

   public static native boolean g(int var0, int var1, int var2, int[] var3);

   public static native boolean h(int var0, int var1, int[] var2);

   public static native int[] i(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9);

   public static native int[] j(int[] var0, int[] var1, int[] var2, int var3, int var4, int var5);

   public static native int[] k(int[] var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6);

   public static native int[] l(
      int[] var0,
      int[] var1,
      int[] var2,
      byte[] var3,
      byte[] var4,
      byte[] var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13
   );

   public static native int m(int[] var0, int[] var1, int[] var2, byte[] var3, int var4, int var5, int var6, double var7);

}
