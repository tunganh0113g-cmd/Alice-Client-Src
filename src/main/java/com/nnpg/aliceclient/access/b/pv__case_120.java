package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.fallback.AimPathFallback;
import java.util.Random;

public final class pv {
private pv() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static native long a(long var0);

   public static native void b(long var0, int var2, long var3);

   public static native double c(long var0);

   public static native double d(long var0);

   public static native double e(long var0);

   public static native void f(long var0);

   public static native void g(long var0);

   public static void main(String[] var0) {
      if (!a()) {
         throw new AssertionError("native library did not load");
      }

      Random var1 = new Random(24189509924L);
      int var2 = 0;
      int var3 = 0;
      byte var4 = 60;

      for (int var5 = 0; var5 < var4; var5++) {
         long var6 = var1.nextLong();
         long var8 = a(var6);

         try {
            AimPathFallback var10 = new AimPathFallback(var6);
            long var11 = 1000L + var1.nextInt(4096);
            int var13 = var1.nextInt(8);

            for (int var14 = 0; var14 < 2000; var14++) {
               int var15 = var1.nextInt(100);
               if (var15 < 70) {
                  var11++;
               } else if (var15 < 82) {
                  var11 += 0L;
               } else if (var15 < 90) {
                  var13 = var1.nextInt(8);
               } else if (var15 < 96) {
                  var11 += 30 + var1.nextInt(40);
               } else {
                  var11 -= 1 + var1.nextInt(3);
               }

               b(var8, var13, var11);
               double[] var16 = var10.sample(var13, var11);
               double var17 = c(var8);
               double var19 = d(var8);
               double var21 = e(var8);
               var2++;
               if (!b(var17, var16[0]) || !b(var19, var16[1]) || !b(var21, var16[2])) {
                  if (++var3 <= 5) {
                     System.out.printf("MISMATCH seed=%d i=%d tgt=%d tick=%d -> native=(%s,%s,%s) java=(%s,%s,%s)%n", var6, var14, var13, var11, var17, var19, var21, var16[0], var16[1], var16[2]);
                  }
               }

               if ((var14 & 511) == 0 && var1.nextInt(10) == 0) {
                  f(var8);
                  var10.reset();
               }
            }
         } finally {
            g(var8);
         }
      }

      if (var3 > 0) {
         throw new AssertionError(var3 + "/" + var2 + " native != java");
      }

      System.out.println("NativeAimPath smoke PASS: " + var2 + " sample points native==java (bit-identical) across " + var4 + " seeds");
   }

   private static boolean b(double var0, double var2) {
      return Double.doubleToRawLongBits(var0) == Double.doubleToRawLongBits(var2);
   }

}
