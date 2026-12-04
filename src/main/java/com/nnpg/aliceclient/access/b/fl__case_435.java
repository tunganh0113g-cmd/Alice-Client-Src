package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class fl {
   public static final int a = 65536;
   private static volatile boolean b;
private fl() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2GuiAnim.linkage", var0);
   }

   public static boolean c(float[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static float d(float var0, float var1, float var2, float var3) {
      if (a()) {
         try {
            return a(var0, var1, var2, var3);
         } catch (LinkageError var5) {
            b(var5);
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeN12W2GuiAnim.approach", var6);
         }
      }

      return e(var0, var1, var2, var3);
   }

   public static float e(float var0, float var1, float var2, float var3) {
      if (var3 <= 0.0F) {
         return var0;
      }

      float var4 = 1.0F - (float)Math.exp(-var2 * var3);
      float var5 = var0 + (var1 - var0) * var4;
      return Math.abs(var1 - var5) < 0.001F ? var1 : var5;
   }

   public static float[] f(float[] var0, float[] var1, float var2, float var3) {
      if (c(var0) && c(var1) && var0.length == var1.length && a()) {
         try {
            float[] var4 = b(var0, var1, var2, var3);
            if (var4 != null && var4.length == var0.length) {
               return var4;
            }

            ReportOnce.report("NativeN12W2GuiAnim.approachBatch native result", new IllegalStateException("invalid native batch"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2GuiAnim.approachBatch native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] g(float[] var0, float[] var1, float[] var2, float var3) {
      if (c(var0) && c(var1) && c(var2) && var0.length == var1.length && var0.length == var2.length && a()) {
         try {
            float[] var4 = c(var0, var1, var2, var3);
            if (var4 != null && var4.length == var0.length) {
               return var4;
            }

            ReportOnce.report("NativeN12W2GuiAnim.approachBatchSpeeds native result", new IllegalStateException("invalid native batch"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2GuiAnim.approachBatchSpeeds native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float h(float var0, float var1, float var2, float var3) {
      return a(var0, var1, var2, var3);
   }

   public static float[] i(float[] var0, float[] var1, float var2, float var3) {
      return b(var0, var1, var2, var3);
   }

   public static float[] j(float[] var0, float[] var1, float[] var2, float var3) {
      return c(var0, var1, var2, var3);
   }

   public static native float a(float var0, float var1, float var2, float var3);

   public static native float[] b(float[] var0, float[] var1, float var2, float var3);

   public static native float[] c(float[] var0, float[] var1, float[] var2, float var3);

}
