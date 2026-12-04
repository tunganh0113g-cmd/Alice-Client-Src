package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.fallback.BypassFallback;
import java.util.Arrays;
import java.util.Random;

public final class kR {
private kR() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static native long a(long var0);

   public static native int b(long var0);

   public static native void c(long var0);

   public static void main(String[] var0) {
      if (!a()) {
         throw new AssertionError("native library did not load");
      }

      Random var1 = new Random(24189514878L);
      short var2 = 200;
      long var3 = 0L;
      long var5 = 0L;
      long var7 = 0L;
      long[] var9 = new long[16];

      for (int var10 = 0; var10 < var2; var10++) {
         long var11 = var1.nextLong();
         long var13 = a(var11);

         try {
            BypassFallback var15 = new BypassFallback(var11);

            for (int var16 = 0; var16 < 20000; var16++) {
               int var17 = b(var13);
               int var18 = var15.nextDelay();
               var3++;
               if (var17 != var18) {
                  var5++;
                  var7 = Math.max(var7, Math.abs(var17 - var18));
                  if (var5 <= 5L) {
                     System.out.printf("diff seed=%d i=%d native=%d java=%d%n", var11, var16, var17, var18);
                  }
               }

               if (var17 >= 0 && var17 < var9.length) {
                  var9[var17]++;
               }
            }
         } finally {
            c(var13);
         }
      }

      double var22 = (double)var5 / var3;
      System.out.printf("NativeBypass smoke: %d checks, %d mismatches (max diff %d), rate %.2e%n", var3, var5, var7, var22);
      System.out.println("extra-tick histogram [0..15]: " + Arrays.toString(var9));
      if (var7 > 1L) {
         throw new AssertionError("native differs from java by more than 1 tick");
      }

      if (var22 > 1.0E-4) {
         throw new AssertionError("too many mismatches: " + var5 + "/" + var3);
      }

      System.out.println("NativeBypass smoke PASS: native==java within <=1 tick (rate " + var22 + ")");
   }

}
