package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class vl {
   public static final int a = 0;
   public static final int b = 1;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private vl() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      d.set(true);
      ReportOnce.report("NativeN12CrystalRemap." + var0, var1);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length == 2 && var0[0] >= -1 && var0[0] <= 1 && var0[1] >= -1 && var0[1] <= 1;
   }

   public static float[] d(float var0, float var1, float var2, float var3) {
      if (!a()) {
         return null;
      }

      try {
         float[] var4 = a(var0, var1, var2, var3);
         return var4 != null && var4.length == 2 ? var4 : null;
      } catch (UnsatisfiedLinkError var5) {
         b("rotateMovementFromTrig", var5);
         return null;
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12CrystalRemap.rotateMovementFromTrig", var6);
         return null;
      }
   }

   public static int[] e(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         int[] var2 = b(var0, var1);
         return c(var2) ? var2 : null;
      } catch (UnsatisfiedLinkError var3) {
         b("clampRoundedAxes", var3);
         return null;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12CrystalRemap.clampRoundedAxes", var4);
         return null;
      }
   }

   public static int[] f(float var0, float var1, float var2, float var3) {
      if (!a()) {
         return null;
      }

      try {
         int[] var4 = c(var0, var1, var2, var3);
         return c(var4) ? var4 : null;
      } catch (UnsatisfiedLinkError var5) {
         b("remapAxesFromTrig", var5);
         return null;
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12CrystalRemap.remapAxesFromTrig", var6);
         return null;
      }
   }

   public static int[] g(float var0, float var1, float var2, float var3) {
      if (!a()) {
         return null;
      }

      try {
         int[] var4 = d(var0, var1, var2, var3);
         return c(var4) ? var4 : null;
      } catch (UnsatisfiedLinkError var5) {
         b("remapAxes", var5);
         return null;
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12CrystalRemap.remapAxes", var6);
         return null;
      }
   }

   public static float[] h(float var0, float var1, float var2, float var3) {
      return a(var0, var1, var2, var3);
   }

   public static int[] i(int var0, int var1) {
      return b(var0, var1);
   }

   public static int[] j(float var0, float var1, float var2, float var3) {
      return c(var0, var1, var2, var3);
   }

   public static int[] k(float var0, float var1, float var2, float var3) {
      return d(var0, var1, var2, var3);
   }

   public static void l(float var0, float var1, float var2, float var3, int[] var4) {
      e(var0, var1, var2, var3, var4);
   }

   private static native float[] a(float var0, float var1, float var2, float var3);

   private static native int[] b(int var0, int var1);

   private static native int[] c(float var0, float var1, float var2, float var3);

   private static native int[] d(float var0, float var1, float var2, float var3);

   private static native void e(float var0, float var1, float var2, float var3, int[] var4);

   static {
      String[] var10000 = new String[1];
      _u("ژդ֤В٣ۄڗעֈԭ۾ѓڐ܂ܷպڃ۸Ѓ\u0605ӓ\u05f6", var10000, 0, 1, -1126382866);
      _s = var10000;
      c = _s[0];
}

}
