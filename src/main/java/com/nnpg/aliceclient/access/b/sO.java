package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class sO {
   public static final int a = 3;
   private static final String b;
private sO() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static boolean b(int[] var0, int var1, int var2, int var3, int[] var4) {
      if (var0 != null && var0.length == 3 && var4 != null && var4.length >= 2 && a()) {
         try {
            long var5 = (long)var1 << 32 | Integer.toUnsignedLong(var2);
            long[] var7 = new long[]{var0[0], var0[1], var0[2]};
            long var8 = mj.h(7, var5, var3, var7, null, null);
            var4[0] = (int)(var8 >>> 32);
            var4[1] = (int)var8;
            return true;
         } catch (LinkageError | RuntimeException var10) {
            ReportOnce.report("NativeN12GrimBoost.record", var10);
            return false;
         }
      } else {
         return false;
      }
   }

   public static Double c(int var0, int var1, double var2) {
      if (!a()) {
         return null;
      }

      try {
         long var4 = mj.f(8, var0, var1, Double.doubleToRawLongBits(var2), 0L, 0L, 0L, 0L, 0L);
         return Double.longBitsToDouble(var4);
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12GrimBoost.budget", var6);
         return null;
      }
   }

   public static boolean d(double var0, double var2, double var4, double[] var6) {
      if (var6 != null && var6.length >= 2 && a()) {
         try {
            long[] var7 = new long[]{Double.doubleToRawLongBits(var4)};
            return mj.h(9, Double.doubleToRawLongBits(var0), Double.doubleToRawLongBits(var2), var7, null, var6) != 0L;
         } catch (LinkageError | RuntimeException var8) {
            ReportOnce.report("NativeN12GrimBoost.boost", var8);
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("з܇ٕՓܖӪҒѓיөҫקޛ\u07b8جݹ֜ԇҲ", var10000, 0, 1, 1238619917);
      _s = var10000;
      b = _s[0];
}

}
