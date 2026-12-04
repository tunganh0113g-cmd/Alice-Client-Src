package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class wd {
   private static final String a;
private wd() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static boolean b(double var0, boolean var2, boolean var3, boolean var4, boolean var5, double var6, double[] var8) {
      if (var8 != null && var8.length >= 2 && a()) {
         try {
            double var9 = Math.toRadians(var0);
            double var11 = Math.sin(var9);
            double var13 = Math.cos(var9);
            long var15 = (var2 ? 1L : 0L) | (var3 ? 2L : 0L) | (var4 ? 4L : 0L) | (var5 ? 8L : 0L);
            return mj.h(
                  44, var15, Double.doubleToRawLongBits(var6), new long[]{Double.doubleToRawLongBits(var11), Double.doubleToRawLongBits(var13)}, null, var8
               )
               != 0L;
         } catch (LinkageError | RuntimeException var17) {
            ReportOnce.report("NativeN12W2SpeedVanilla.direction", var17);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double c(int var0) {
      if (!a()) {
         return 0.0;
      }

      try {
         long var1 = mj.f(45, var0, 0L, 0L, 0L, 0L, 0L, 0L, 0L);
         return Double.longBitsToDouble(var1);
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12W2SpeedVanilla.speedEffectFactor", var3);
         return 0.0;
      }
   }

   public static boolean d(double var0, boolean var2, boolean var3, boolean var4, boolean var5, double var6, int var8, double[] var9) {
      if (var9 != null && var9.length >= 2 && a()) {
         try {
            double var10 = Math.toRadians(var0);
            double var12 = Math.sin(var10);
            double var14 = Math.cos(var10);
            long var16 = (var2 ? 1L : 0L) | (var3 ? 2L : 0L) | (var4 ? 4L : 0L) | (var5 ? 8L : 0L);
            long var18 = (long)var8 << 32 | var16;
            return mj.h(
                  46, var18, Double.doubleToRawLongBits(var6), new long[]{Double.doubleToRawLongBits(var12), Double.doubleToRawLongBits(var14)}, null, var9
               )
               != 0L;
         } catch (LinkageError | RuntimeException var20) {
            ReportOnce.report("NativeN12W2SpeedVanilla.vanillaVelocity", var20);
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ځՏӡځܓّײ֓ڻޕԍޘڔݢւ٘ݡԋҪ׆ٜآކާ", var10000, 0, 1, 116570218);
      _s = var10000;
      a = _s[0];
}

}
