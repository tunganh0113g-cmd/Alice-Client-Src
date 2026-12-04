package com.nnpg.aliceclient.access.b;

public final class mj {
   private static final long a = 4705209787293718578L;
   private static volatile th b;

   private mj() {
   }

   public static void a(th var0) {
      if (!cU.a()) {
         b = var0;
      }
   }

   public static boolean b() {
      return dk.b() && c() || !cU.a() && b != null;
   }

   private static boolean c() {
      try {
         return dk.d();
      } catch (UnsatisfiedLinkError var1) {
         return false;
      }
   }

   public static long d(long var0) {
      var0 += -7046029254386353131L;
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return var0 ^ var0 >>> 31;
   }

   public static long e(int var0) {
      long var1 = var0 & 255L;
      long var3 = var1 * 197L + 93L & 255L;
      long var5 = d(4705209787293718578L ^ var1) >>> 8;
      return var5 << 8 | var3;
   }

   public static long f(int var0, long var1, long var3, long var5, long var7, long var9, long var11, long var13, long var15) {
      if (dk.b() && c()) {
         return a(e(var0), var1, var3, var5, var7, var9, var11, var13, var15);
      }

      if (!cU.a()) {
         th var17 = b;
         if (var17 != null) {
            return var17.dJ8(var0, var1, var3, var5, var7, var9, var11, var13, var15);
         }
      }

      return 0L;
   }

   public static double g(int var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      if (dk.b() && c()) {
         return b(e(var0), var1, var3, var5, var7, var9, var11, var13, var15);
      }

      if (!cU.a()) {
         th var17 = b;
         if (var17 != null) {
            return var17.dD8(var0, var1, var3, var5, var7, var9, var11, var13, var15);
         }
      }

      return 0.0;
   }

   public static long h(int var0, long var1, long var3, long[] var5, float[] var6, double[] var7) {
      if (dk.b() && c()) {
         return c(e(var0), var1, var3, var5, var6, var7);
      }

      if (!cU.a()) {
         th var8 = b;
         if (var8 != null) {
            return var8.dJFDA(var0, var1, var3, var5, var6, var7);
         }
      }

      return 0L;
   }

   public static native long a(long var0, long var2, long var4, long var6, long var8, long var10, long var12, long var14, long var16);

   public static native double b(long var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16);

   public static native long c(long var0, long var2, long var4, long[] var6, float[] var7, double[] var8);
}
