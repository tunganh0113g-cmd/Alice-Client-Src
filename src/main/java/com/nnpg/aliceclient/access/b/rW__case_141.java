package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.nio.charset.StandardCharsets;

public final class rW {
   public static final int a = 2;
   public static final int b = 4096;
   public static final int c = 4096;
   public static final int d = 1;
   public static final int e = 2;
   public static final int f = 4;
   public static final int g = 8;
   public static final int h = 16;
   public static final int i = 32;
   public static final int j = 64;
   public static final int k = 128;
   public static final int l = 256;
   public static final int m = 512;
   public static final int n = 1024;
   public static final int o = 2048;
   public static final int p = 4096;
   public static final int q = 8192;
   public static final int r = 16384;
   public static final int s = 32768;
   public static final int t = 65536;
   public static final int u = 1;
   public static final int v = 2;
   public static final int w = 4;
   public static final int x = 8;
   public static final int y = 16;
   public static final int z = 32;
   public static final int A = 63;
   private static volatile boolean B;
private rW() {
   }

   public static boolean a() {
      return !B && dk.b();
   }

   private static void b(LinkageError var0) {
      B = true;
      ReportOnce.report("NativeN12Excavation.linkage", var0);
   }

   public static Boolean c(int var0, int var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12Excavation.eligibleYRange", var5);
         return null;
      }
   }

   public static Boolean d(int var0, int var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12Excavation.sealEligibleYRange", var5);
         return null;
      }
   }

   public static Boolean e(String var0) {
      if (var0 == null) {
         return Boolean.FALSE;
      }

      if (!a()) {
         return null;
      }

      byte[] var1 = var0.getBytes(StandardCharsets.UTF_8);
      if (!h(var1)) {
         return null;
      }

      try {
         return c(var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12Excavation.dropsItself", var4);
         return null;
      }
   }

   public static int[] f(int[] var0, int[] var1, int[] var2, int var3) {
      if (a() && i(var0, var1, var2)) {
         try {
            int[] var4 = d(var0, var1, var2, var3);
            if (j(var4, var0.length)) {
               return var4;
            }

            ReportOnce.report("NativeN12Excavation.evaluateBatchResult", new IllegalStateException("invalid native batch output"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12Excavation.evaluateBatch", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int g(
      boolean var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16
   ) {
      int var17 = 0;
      if (var0) {
         var17 |= 1;
      }

      if (var1) {
         var17 |= 2;
      }

      if (var2) {
         var17 |= 4;
      }

      if (var3) {
         var17 |= 8;
      }

      if (var4) {
         var17 |= 16;
      }

      if (var5) {
         var17 |= 32;
      }

      if (var6) {
         var17 |= 64;
      }

      if (var7) {
         var17 |= 128;
      }

      if (var8) {
         var17 |= 256;
      }

      if (var9) {
         var17 |= 512;
      }

      if (var10) {
         var17 |= 1024;
      }

      if (var11) {
         var17 |= 2048;
      }

      if (var12) {
         var17 |= 4096;
      }

      if (var13) {
         var17 |= 8192;
      }

      if (var14) {
         var17 |= 16384;
      }

      if (var15) {
         var17 |= 32768;
      }

      if (var16) {
         var17 |= 65536;
      }

      return var17;
   }

   public static boolean h(byte[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static boolean i(int[] var0, int[] var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         return var3 <= 4096 && var1.length == var3 && var2.length == var3;
      } else {
         return false;
      }
   }

   public static boolean j(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 4096 && var0.length == var1) {
         for (int var5 : var0) {
            if ((var5 & -64) != 0) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean k(int var0, int var1, int var2) {
      return a(var0, var1, var2);
   }

   public static boolean l(int var0, int var1, int var2) {
      return b(var0, var1, var2);
   }

   public static boolean m(byte[] var0) {
      return c(var0);
   }

   public static int[] n(int[] var0, int[] var1, int[] var2, int var3) {
      return d(var0, var1, var2, var3);
   }

   public static native boolean a(int var0, int var1, int var2);

   public static native boolean b(int var0, int var1, int var2);

   public static native boolean c(byte[] var0);

   public static native int[] d(int[] var0, int[] var1, int[] var2, int var3);

}
