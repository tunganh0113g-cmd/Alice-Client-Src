package com.nnpg.aliceclient.access.b;

import java.nio.charset.StandardCharsets;

public final class ui {
   private ui() {
   }

   public static native long a(long var0);

   public static native boolean b(long var0, long var2, long var4);

   public static native void c(long var0);

   public static long a(String var0) {
      long var1 = -3750763034362895579L;
      if (var0 != null) {
         byte[] var3 = var0.getBytes(StandardCharsets.UTF_8);

         for (byte var7 : var3) {
            var1 ^= var7 & 255L;
            var1 *= 1099511628211L;
         }
      }

      return var1;
   }
}
