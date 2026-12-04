package com.nnpg.aliceclient.access.b;

import java.lang.invoke.MethodHandles.Lookup;

public final class nJ {
   private static volatile int a = 1;

   private nJ() {
   }

   public static boolean a() {
      return dk.a();
   }

   public static void b(int var0) {
      if (var0 > 0) {
         a = var0;
      }
   }

   public static int c(Class<?> var0) {
      return var0 != null && var0.getClassLoader() instanceof qj var1 ? var1.shardTablesEpoch() : a;
   }

   public static void d(int var0, long var1, byte[] var3) {
      if (var0 > 0 && var3 != null) {
         a = var0;
         if (a()) {
            try {
               a(var0, var1, var3);
            } catch (UnsatisfiedLinkError var5) {
            }
         }
      }
   }

   public static void e(int var0) {
      if (var0 > 0 && a()) {
         try {
            c(var0);
         } catch (UnsatisfiedLinkError var2) {
         }
      }
   }

   public static native void a(int var0, long var1, byte[] var3);

   public static native byte[] b(Lookup var0, int var1, int var2, int var3);

   public static native void c(int var0);
}
