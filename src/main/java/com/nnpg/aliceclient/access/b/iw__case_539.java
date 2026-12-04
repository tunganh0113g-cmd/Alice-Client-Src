package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class iw {
private iw() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static Double b(double var0) {
      if (!a()) {
         return null;
      }

      try {
         long var2 = mj.f(21, Double.doubleToRawLongBits(var0), 0L, 0L, 0L, 0L, 0L, 0L, 0L);
         return Double.longBitsToDouble(var2);
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("KillAuraMoveFix.wrap native", var4);
         return null;
      }
   }

   public static Integer c(double var0, float var2, float var3, int var4) {
      if (!a()) {
         return null;
      }

      try {
         long var5 = mj.f(
            22,
            Double.doubleToRawLongBits(var0),
            Integer.toUnsignedLong(Float.floatToRawIntBits(var2)),
            Integer.toUnsignedLong(Float.floatToRawIntBits(var3)),
            var4,
            0L,
            0L,
            0L,
            0L
         );
         if (var5 >>> 32 == 0L) {
            return null;
         }

         int var7 = (int)var5;
         if (var7 >= 0 && var7 < 8) {
            return var7;
         }

         ReportOnce.report("KillAuraMoveFix.selectOctant native result", new IllegalStateException("unexpected octant index: " + var7));
         return null;
      } catch (LinkageError | RuntimeException var8) {
         ReportOnce.report("KillAuraMoveFix.selectOctant native", var8);
         return null;
      }
   }

}
