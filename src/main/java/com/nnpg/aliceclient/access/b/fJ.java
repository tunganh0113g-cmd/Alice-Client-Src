package com.nnpg.aliceclient.access.b;

public final class fJ {
private fJ() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static native long a(long var0);

   public static void main(String[] var0) {
      if (!a()) {
         throw new AssertionError("native stage2 not ready");
      }

      long[] var1 = new long[]{0L, 41L, -1L, 4294967296L, Long.MAX_VALUE, Long.MIN_VALUE};
      long[] var2 = new long[]{1L, 42L, 0L, 4294967297L, Long.MIN_VALUE, -9223372036854775807L};

      for (int var3 = 0; var3 < var1.length; var3++) {
         long var4 = a(var1[var3]);
         if (var4 != var2[var3]) {
            throw new AssertionError("JNI increment(" + var1[var3] + "): expected " + var2[var3] + ", got " + var4);
         }
      }

      System.out.println("NativeProbe smoke PASS: " + var1.length + " JNI round-trips");
   }

}
