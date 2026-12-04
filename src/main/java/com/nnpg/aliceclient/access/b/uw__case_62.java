package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class uw {
   public static final int a = 65536;
   public static final int b = 65536;
   private static volatile boolean c;
private uw() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12W2SketchDraw.linkage", var0);
   }

   public static int c(float var0) {
      if (Float.isFinite(var0) && !(var0 >= 2.1474836E9F) && var0 > -2.1474836E9F) {
         return Math.round(var0);
      } else {
         throw new IllegalArgumentException("float round out of int range");
      }
   }

   public static boolean d(float var0, float var1, float var2) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2) && !(var2 <= 0.0F)) {
         float var3 = var2 / 3.0F;
         if (Float.isFinite(var3) && !(var3 >= 2.1474836E9F)) {
            int var4 = Math.max(2, Math.round(var3));
            return var4 > 0 && var4 + 1L <= 65536L;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean e(float var0, float var1, float var2, float var3, float var4, float var5) {
      return Float.isFinite(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && Float.isFinite(var4)
         && Float.isFinite(var5)
         && var2 > 1.0F
         && var3 > 1.0F
         && var4 >= 0.0F
         && var5 >= 0.0F
         && g(var0, var1, var2, var3, var4) <= 65536;
   }

   public static boolean f(float var0, float var1, float var2, float var3, float var4) {
      return Float.isFinite(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && Float.isFinite(var4)
         && var2 > 0.0F
         && var3 > 0.0F
         && var4 >= 0.0F
         && h(var2, var3) <= 65536;
   }

   public static int g(float var0, float var1, float var2, float var3, float var4) {
      if (Float.isFinite(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && Float.isFinite(var4)
         && !(var2 <= 1.0F)
         && !(var3 <= 1.0F)
         && !(var4 < 0.0F)) {
         long var5 = 0L;
         var5 = i(var5, var0 + var4, var1, var0 + var2 - var4, var1, true);
         var5 = j(var5, var4);
         var5 = i(var5, var0 + var2, var1 + var4, var0 + var2, var1 + var3 - var4, false);
         var5 = j(var5, var4);
         var5 = i(var5, var0 + var2 - var4, var1 + var3, var0 + var4, var1 + var3, false);
         var5 = j(var5, var4);
         var5 = i(var5, var0, var1 + var3 - var4, var0, var1 + var4, false);
         var5 = j(var5, var4);
         float var7 = Math.min(3.5F, Math.max(0.0F, var2 - 2.0F * var4));
         if (var7 > 0.0F) {
            var5 = i(var5, var0 + var4, var1, var0 + var4 + var7, var1, false);
         }

         return var5 > 65536L ? 65537 : (int)var5;
      } else {
         return 65537;
      }
   }

   public static int h(float var0, float var1) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && !(var0 <= 0.0F) && !(var1 <= 0.0F)) {
         float var2 = 3.0F * (var0 + var1);
         float var3 = (3.0F * var0 + var1) * (var0 + 3.0F * var1);
         if (Float.isFinite(var2) && Float.isFinite(var3) && !(var3 < 0.0F)) {
            float var4 = (float)(Math.PI * (var2 - Math.sqrt(var3)));
            if (!Float.isFinite(var4)) {
               return 65537;
            }

            float var5 = var4 / 2.5F;
            if (Float.isFinite(var5) && !(var5 >= 2.1474836E9F) && !(var5 <= -2.1474836E9F)) {
               int var6 = Math.max(10, Math.round(var5));
               if (var6 <= 0) {
                  return 65537;
               } else {
                  float var7 = 1.0557042F;
                  float var8 = var6 * var7;
                  if (Float.isFinite(var8) && !(var8 >= 2.1474836E9F) && !(var8 <= -2.1474836E9F)) {
                     int var9 = Math.round(var8);
                     long var10 = var9 + 1L;
                     return var10 > 65536L ? 65537 : (int)var10;
                  } else {
                     return 65537;
                  }
               }
            } else {
               return 65537;
            }
         } else {
            return 65537;
         }
      } else {
         return 65537;
      }
   }

   private static long i(long var0, float var2, float var3, float var4, float var5, boolean var6) {
      if (var0 > 65536L) {
         return var0;
      } else {
         float var7 = var4 - var2;
         float var8 = var5 - var3;
         float var9 = (float)Math.hypot(var7, var8);
         if (!Float.isFinite(var9)) {
            return 65537L;
         } else {
            double var10 = var9 / 9.0;
            if (Double.isFinite(var10) && !(var10 > 2.147483647E9)) {
               int var12 = Math.max(1, (int)Math.ceil(var10));
               long var13 = var6 ? var12 + 1L : var12;
               return var0 + var13;
            } else {
               return 65537L;
            }
         }
      }
   }

   private static long j(long var0, float var2) {
      if (var0 <= 65536L && !(var2 <= 0.01F)) {
         float var3 = var2 * (float) Math.PI / 2.0F / 2.5F;
         if (Float.isFinite(var3) && !(var3 >= 2.1474836E9F) && !(var3 <= -2.1474836E9F)) {
            int var4 = Math.max(2, Math.round(var3));
            return var4 <= 0 ? 65537L : var0 + var4;
         } else {
            return 65537L;
         }
      } else {
         return var0;
      }
   }

   public static boolean k(float[] var0, float var1, float var2, float var3, float var4) {
      if (var0 != null
         && var0.length >= 4
         && (var0.length & 1) == 0
         && var0.length <= 131072
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && Float.isFinite(var4)
         && !(var4 < 0.0F)) {
         int var5 = var0.length / 2;
         return var5 <= 65535;
      } else {
         return false;
      }
   }

   public static boolean l(float[] var0, int var1, float var2) {
      return var0 != null && var1 >= 0 && var1 <= 65536 && var0.length >= var1 * 5 && var0.length <= 327680 && Float.isFinite(var2) && var2 >= 0.0F;
   }

   public static boolean m(float[] var0, float var1, float var2) {
      if (var0 != null
         && var0.length >= 4
         && (var0.length & 1) == 0
         && var0.length <= 131072
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && !(var1 <= 0.0F)
         && !(var2 < 0.0F)) {
         long var3 = (var0.length / 2L - 1L) * (var2 > 0.0F ? 2L : 1L);
         return var3 <= 65536L;
      } else {
         return false;
      }
   }

   public static float[] n(float var0, float var1, float var2, int var3) {
      if (d(var0, var1, var2) && a()) {
         try {
            float[] var4 = a(var0, var1, var2, var3);
            int var5 = Math.max(2, c(var2 / 3.0F)) + 1;
            if (var4 != null && (var4.length & 1) == 0 && var4.length == var5 * 2 && var4.length <= 131072) {
               return var4;
            }

            ReportOnce.report("NativeN12W2SketchDraw.wavePoints result", new IllegalStateException("invalid wave points"));
            return null;
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12W2SketchDraw.wavePoints", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] o(float var0, float var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      if (e(var0, var1, var2, var3, var4, var5) && a()) {
         try {
            float[] var8 = b(var0, var1, var2, var3, var4, var5, var6, var7);
            int var9 = g(var0, var1, var2, var3, var4);
            if (var8 != null && var9 <= 65536 && (var8.length & 1) == 0 && var8.length == var9 * 2) {
               return var8;
            }

            ReportOnce.report("NativeN12W2SketchDraw.roundRectStroke result", new IllegalStateException("invalid round rect points"));
            return null;
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12W2SketchDraw.roundRectStroke", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] p(float var0, float var1, float var2, float var3, float var4, int var5, boolean var6) {
      if (f(var0, var1, var2, var3, var4) && a()) {
         try {
            float[] var7 = c(var0, var1, var2, var3, var4, var5, var6);
            int var8 = h(var2, var3);
            if (var7 != null && var8 <= 65536 && (var7.length & 1) == 0 && var7.length == var8 * 2) {
               return var7;
            }

            ReportOnce.report("NativeN12W2SketchDraw.ellipseStroke result", new IllegalStateException("invalid ellipse points"));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2SketchDraw.ellipseStroke", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] q(float[] var0, boolean var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      if (k(var0, var2, var3, var4, var5) && a()) {
         try {
            float[] var8 = d(var0, var1, var2, var3, var4, var5, var6, var7);
            int var9 = var0.length / 2 + (var1 ? 1 : 0);
            if (var8 != null && (var8.length & 1) == 0 && var8.length == var9 * 2 && var8.length <= 131072) {
               return var8;
            }

            ReportOnce.report("NativeN12W2SketchDraw.polyStroke result", new IllegalStateException("invalid poly points"));
            return null;
         } catch (LinkageError var10) {
            b(var10);
            return null;
         } catch (IllegalArgumentException var11) {
            ReportOnce.report("NativeN12W2SketchDraw.polyStroke", var11);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] r(float[] var0, boolean var1, float var2, float var3, float var4, float var5, int var6) {
      if (k(var0, var2, var3, var4, var5) && a()) {
         try {
            float[] var7 = e(var0, var1, var2, var3, var4, var5, var6);
            int var8 = var0.length / 2 + (var1 ? 1 : 0);
            if (var8 >= 2 && var7 != null && (var7.length & 1) == 0 && var7.length == var8 * 2 && var7.length <= 131072) {
               return var7;
            }

            ReportOnce.report("NativeN12W2SketchDraw.doodlePolyStroke result", new IllegalStateException("invalid doodle poly points"));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12W2SketchDraw.doodlePolyStroke", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] s(float[] var0, int var1, float var2, int var3, boolean var4) {
      if (l(var0, var1, var2) && a()) {
         try {
            float[] var5 = f(var0, var1, var2, var3, var4);
            int var6 = var1 < 2 ? 0 : var1 * 2;
            if (var5 != null && var5.length == var6 && (var5.length & 1) == 0 && var5.length <= 131072) {
               return var5;
            }

            ReportOnce.report("NativeN12W2SketchDraw.wobblyStroke result", new IllegalStateException("invalid stroke points"));
            return null;
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2SketchDraw.wobblyStroke", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] t(float[] var0, float var1, float var2) {
      if (m(var0, var1, var2) && a()) {
         try {
            float[] var3 = g(var0, var1, var2);
            int var4 = var0.length / 2 - 1;
            int var5 = var2 > 0.0F ? 2 : 1;
            long var6 = (long)var4 * var5 * 8L;
            if (var3 != null && var3.length % 8 == 0 && var3.length <= var6 && var3.length / 8 <= 65536) {
               return var3;
            }

            ReportOnce.report("NativeN12W2SketchDraw.strokeQuads result", new IllegalStateException("invalid quad corners"));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12W2SketchDraw.strokeQuads", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] u(float var0, float var1, float var2, int var3) {
      return a(var0, var1, var2, var3);
   }

   public static float[] v(float var0, float var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static float[] w(float var0, float var1, float var2, float var3, float var4, int var5, boolean var6) {
      return c(var0, var1, var2, var3, var4, var5, var6);
   }

   public static float[] x(float[] var0, boolean var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static float[] y(float[] var0, boolean var1, float var2, float var3, float var4, float var5, int var6) {
      return e(var0, var1, var2, var3, var4, var5, var6);
   }

   public static float[] z(float[] var0, int var1, float var2, int var3, boolean var4) {
      return f(var0, var1, var2, var3, var4);
   }

   public static float[] A(float[] var0, float var1, float var2) {
      return g(var0, var1, var2);
   }

   public static native float[] a(float var0, float var1, float var2, int var3);

   public static native float[] b(float var0, float var1, float var2, float var3, float var4, float var5, int var6, boolean var7);

   public static native float[] c(float var0, float var1, float var2, float var3, float var4, int var5, boolean var6);

   public static native float[] d(float[] var0, boolean var1, float var2, float var3, float var4, float var5, int var6, boolean var7);

   public static native float[] e(float[] var0, boolean var1, float var2, float var3, float var4, float var5, int var6);

   public static native float[] f(float[] var0, int var1, float var2, int var3, boolean var4);

   public static native float[] g(float[] var0, float var1, float var2);

}
