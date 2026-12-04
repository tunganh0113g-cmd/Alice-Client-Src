package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class mu {
   public static final int a = 20;
   public static final int b = 4096;
private mu() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static Float b(long var0, long var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2);
      } catch (LinkageError var5) {
         ReportOnce.report("TickRate.sampleFromUpdate native linkage", var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("TickRate.sampleFromUpdate native input", var6);
         return null;
      }
   }

   public static Float c(long var0, long var2, float[] var4) {
      if (a() && e(var4)) {
         try {
            return b(var0, var2, var4);
         } catch (LinkageError var6) {
            ReportOnce.report("TickRate.estimateTickRate native linkage", var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("TickRate.estimateTickRate native input", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Float d(long var0, long var2, long var4) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var2, var4);
      } catch (LinkageError var7) {
         ReportOnce.report("TickRate.timeSinceLastTick native linkage", var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("TickRate.timeSinceLastTick native input", var8);
         return null;
      }
   }

   public static boolean e(float[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static float f(long var0, long var2) {
      return a(var0, var2);
   }

   public static float g(long var0, long var2, float[] var4) {
      return b(var0, var2, var4);
   }

   public static float h(long var0, long var2, long var4) {
      return c(var0, var2, var4);
   }

   public static native float a(long var0, long var2);

   public static native float b(long var0, long var2, float[] var4);

   public static native float c(long var0, long var2, long var4);

}
