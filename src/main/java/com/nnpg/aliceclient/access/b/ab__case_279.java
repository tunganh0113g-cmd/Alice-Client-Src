package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ab {
   public static final int a = 4096;
   private static final String b;
   private static final AtomicBoolean c = new AtomicBoolean(false);
private ab() {
   }

   public static boolean a() {
      return !c.get() && dk.b();
   }

   public static Integer b(int[] var0, int[] var1, double[] var2) {
      if (a() && h(var0, var1, var2)) {
         try {
            return a(var0, var1, var2);
         } catch (LinkageError var4) {
            i("bestSlot", var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12OrderAccount.bestSlot", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Double c(double var0, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2);
      } catch (LinkageError var4) {
         i("compactScale", var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12OrderAccount.compactScale", var5);
         return null;
      }
   }

   public static boolean d(int var0, int var1, int var2, int var3, int[] var4) {
      if (var4 != null && var4.length >= 3 && a()) {
         try {
            return c(var0, var1, var2, var3, var4);
         } catch (LinkageError var6) {
            i("reconcileStep", var6);
            return false;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12OrderAccount.reconcileStep", var7);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int e(int[] var0, int[] var1, double[] var2) {
      int var3 = -1;
      double var4 = -1.0;

      for (int var6 = 0; var6 < var0.length; var6++) {
         if (var1[var6] >= 64 && !(var2[var6] <= var4)) {
            var3 = var0[var6];
            var4 = var2[var6];
         }
      }

      return var3;
   }

   public static double f(double var0, int var2) {
      return switch (var2) {
         case 1 -> var0 * 1000.0;
         case 2 -> var0 * 1000000.0;
         case 3 -> var0 * 1.0E9;
         default -> var0;
      };
   }

   public static void g(int var0, int var1, int var2, int var3, int[] var4) {
      if (var0 == 0) {
         var4[0] = 0;
         var4[1] = var2;
         var4[2] = 0;
      } else {
         int var5 = Math.max(0, Math.min(var1, var1 - Math.max(0, var3)));
         var4[2] = 1;
         if (var5 <= var2) {
            var4[0] = 0;
            var4[1] = var2;
         } else {
            var4[0] = var5 - var2;
            var4[1] = var5;
         }
      }
   }

   public static boolean h(int[] var0, int[] var1, double[] var2) {
      return var0 != null && var1 != null && var2 != null && var0.length == var1.length && var0.length == var2.length && var0.length <= 4096;
   }

   private static void i(String var0, LinkageError var1) {
      if (c.compareAndSet(false, true)) {
         ReportOnce.report("NativeN12OrderAccount." + var0, var1);
      }
   }

   public static int j(int[] var0, int[] var1, double[] var2) {
      return a(var0, var1, var2);
   }

   public static double k(double var0, int var2) {
      return b(var0, var2);
   }

   public static boolean l(int var0, int var1, int var2, int var3, int[] var4) {
      return c(var0, var1, var2, var3, var4);
   }

   private static native int a(int[] var0, int[] var1, double[] var2);

   private static native double b(double var0, int var2);

   private static native boolean c(int var0, int var1, int var2, int var3, int[] var4);

   static {
      String[] var10000 = new String[1];
      _u("\u07bdжҼҳՌ\u0530߄۰ӝփ\u05ecڞۘنـ֟ۧݎٵվߠح", var10000, 0, 1, -2035433856);
      _s = var10000;
      b = _s[0];
}

}
