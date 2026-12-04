package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class jU {
   private static final String a;
   private static volatile boolean b;
private jU() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12FovStep.linkage", var0);
   }

   public static Float c(float var0, float var1, float var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (RuntimeException var5) {
         ReportOnce.report("FovMath.approach native", var5);
         return null;
      }
   }

   public static Float d(float var0, float var1, int var2, boolean var3) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (RuntimeException var6) {
         ReportOnce.report("FovMath.apply native", var6);
         return null;
      }
   }

   public static float e(float var0, float var1, float var2) {
      return a(var0, var1, var2);
   }

   public static float f(float var0, float var1, int var2, boolean var3) {
      return b(var0, var1, var2, var3);
   }

   private static native float a(float var0, float var1, float var2);

   private static native float b(float var0, float var1, int var2, boolean var3);

   static {
      String[] var10000 = new String[1];
      _u("Ցԋўٽٺٖکثְ֑\u058bݠӒ݄\u05f5جոՍӥڸٽհڍݰۈ", var10000, 0, 1, 1782754132);
      _s = var10000;
      a = _s[0];
}

}
