package com.nnpg.aliceclient.access.b;

public final class bg {
private bg() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static native float a(float var0);

   public static native float b(int var0);

   public static native int c(int var0);

   public static native double d(int var0, double var1, double var3, double var5);

   public static native boolean e(int var0, int var1, int var2, int var3, double var4, double var6, double var8);

   public static native double f(int var0, int var1);

   public static native long g(int var0, int var1, int var2);

   public static native boolean h(float var0, float var1, float var2, float var3, float var4, float var5);

   public static native boolean i(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static void main(String[] var0) {
      if (!a()) {
         throw new AssertionError("native stage2 not ready");
      }

      System.out.println("wrapDegrees(370)=" + a(370.0F));
      System.out.println("axis(WEST=4)=" + c(4));
      System.out.println("standKey(1,2,3)=" + g(1, 2, 3));
   }

}
