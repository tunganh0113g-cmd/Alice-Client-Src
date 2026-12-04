package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ha {
   private static final String a;
private ha() {
   }

   public static boolean a() {
      return mj.b();
   }

   public static Long b(double var0, double var2, double var4) {
      if (!a()) {
         return null;
      }

      try {
         return mj.f(33, Double.doubleToRawLongBits(var0), Double.doubleToRawLongBits(var2), Double.doubleToRawLongBits(var4), 0L, 0L, 0L, 0L, 0L);
      } catch (LinkageError | RuntimeException var7) {
         ReportOnce.report("NativeN12MineDuration.duration", var7);
         return null;
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ԩӻӟחܝԷАֱ׃ߌܑ\u07baӘۣӛڥޮ߅Ъ۪ݴј", var10000, 0, 1, 1185138817);
      _s = var10000;
      a = _s[0];
}

}
