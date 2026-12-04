package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class pK {
   public static final int a = 65536;
   private static volatile boolean b;
private pK() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12Wobble.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static boolean d(float[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static float e(int var0, int var1) {
      if (!a()) {
         return Float.NaN;
      }

      try {
         float var2 = a(var0, var1);
         if (!Float.isFinite(var2)) {
            ReportOnce.report("Wobble.lattice native result", new IllegalStateException("non-finite lattice result"));
            return Float.NaN;
         } else {
            return var2;
         }
      } catch (LinkageError var3) {
         b(var3);
         return Float.NaN;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("Wobble.lattice native", var4);
         return Float.NaN;
      }
   }

   public static float f(int var0, float var1) {
      if (Float.isFinite(var1) && a()) {
         try {
            float var2 = b(var0, var1);
            if (!Float.isFinite(var2)) {
               ReportOnce.report("Wobble.at native result", new IllegalStateException("non-finite wobble result"));
               return Float.NaN;
            } else {
               return var2;
            }
         } catch (LinkageError var3) {
            b(var3);
            return Float.NaN;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("Wobble.at native", var4);
            return Float.NaN;
         }
      } else {
         return Float.NaN;
      }
   }

   public static long g(int[] var0) {
      if (c(var0) && a()) {
         try {
            return c(var0) & 4294967295L;
         } catch (LinkageError var2) {
            b(var2);
            return Long.MIN_VALUE;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("Wobble.seed native", var3);
            return Long.MIN_VALUE;
         }
      } else {
         return Long.MIN_VALUE;
      }
   }

   public static float[] h(int var0, float[] var1) {
      if (d(var1) && a()) {
         try {
            float[] var2 = d(var0, var1);
            if (var2 != null && var2.length == var1.length) {
               return var2;
            }

            ReportOnce.report("Wobble.atBatch native result", new IllegalStateException("invalid native wobble batch"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("Wobble.atBatch native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] i(int var0, int[] var1) {
      if (c(var1) && a()) {
         try {
            float[] var2 = e(var0, var1);
            if (var2 != null && var2.length == var1.length) {
               return var2;
            }

            ReportOnce.report("Wobble.latticeBatch native result", new IllegalStateException("invalid native lattice batch"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("Wobble.latticeBatch native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float j(int var0, int var1) {
      return a(var0, var1);
   }

   public static float k(int var0, float var1) {
      return b(var0, var1);
   }

   public static int l(int[] var0) {
      return c(var0);
   }

   public static float[] m(int var0, float[] var1) {
      return d(var0, var1);
   }

   public static float[] n(int var0, int[] var1) {
      return e(var0, var1);
   }

   public static native float a(int var0, int var1);

   public static native float b(int var0, float var1);

   public static native int c(int[] var0);

   public static native float[] d(int var0, float[] var1);

   public static native float[] e(int var0, int[] var1);

}
