package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class rj {
   public static final int a = 1;
   public static final int b = 2;
   public static final int c = 4;
   public static final int d = 8;
   public static final int e = 16;
   public static final int f = 32;
   public static final int g = 64;
   public static final int h = 128;
   public static final int i = 256;
   public static final int j = 512;
   public static final int k = 0;
   public static final int l = 1;
   public static final int m = 2;
   public static final int n = 0;
   public static final int o = 1;
   public static final int p = 2;
   public static final int q = 2730;
   private static final String r;
   private static final AtomicBoolean s = new AtomicBoolean(false);
private rj() {
   }

   public static boolean a() {
      return !s.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      if (s.compareAndSet(false, true)) {
         ReportOnce.report("NativeN12W2DamageQueries." + var0, var1);
      }
   }

   public static Float c(
      float var0,
      double var1,
      double var3,
      boolean var5,
      int var6,
      int var7,
      boolean var8,
      float var9,
      float var10,
      boolean var11,
      int var12,
      int var13,
      boolean var14,
      float var15
   ) {
      if (!a()) {
         return null;
      }

      if (var6 >= 0 && var6 <= 2) {
         if (var6 == 0 || var7 >= 0 && var7 <= 3) {
            if (var11 || var12 >= 0 && var12 <= 2) {
               try {
                  return a(var0, var1, var3, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
               } catch (UnsatisfiedLinkError var17) {
                  b("explosionDamageCombined", var17);
                  return null;
               } catch (LinkageError | IllegalArgumentException var18) {
                  ReportOnce.report("NativeN12W2DamageQueries.explosionDamageCombined", var18);
                  return null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static Float d(float var0, float var1, float var2, float var3, float var4, int var5, float var6, int var7) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1, var2, var3, var4, var5, var6, var7);
      } catch (UnsatisfiedLinkError var9) {
         b("meleeDamageRaw", var9);
         return null;
      } catch (LinkageError | IllegalArgumentException var10) {
         ReportOnce.report("NativeN12W2DamageQueries.meleeDamageRaw", var10);
         return null;
      }
   }

   public static Float e(double var0, double var2, double var4, boolean var6, boolean var7, int var8) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var2, var4, var6, var7, var8);
      } catch (UnsatisfiedLinkError var10) {
         b("fallDamageRaw", var10);
         return null;
      } catch (LinkageError | IllegalArgumentException var11) {
         ReportOnce.report("NativeN12W2DamageQueries.fallDamageRaw", var11);
         return null;
      }
   }

   public static Float f(int[] var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (a() && var0 != null && var0.length >= 20) {
         try {
            return d(var0, var1, var2, var3, var4, var5);
         } catch (UnsatisfiedLinkError var7) {
            b("protectionPoints", var7);
            return null;
         } catch (LinkageError | IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2DamageQueries.protectionPoints", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int g(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12) {
      if (a() && var12 != null && var12.length != 0) {
         try {
            return e(var0, var2, var4, var6, var8, var10, var12);
         } catch (UnsatisfiedLinkError var14) {
            b("exposureRayOrigins", var14);
            return 0;
         } catch (LinkageError | IllegalArgumentException var15) {
            ReportOnce.report("NativeN12W2DamageQueries.exposureRayOrigins", var15);
            return 0;
         }
      } else {
         return 0;
      }
   }

   public static float h(
      float var0,
      double var1,
      double var3,
      boolean var5,
      int var6,
      int var7,
      boolean var8,
      float var9,
      float var10,
      boolean var11,
      int var12,
      int var13,
      boolean var14,
      float var15
   ) {
      return a(var0, var1, var3, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   public static float i(float var0, float var1, float var2, float var3, float var4, int var5, float var6, int var7) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static float j(double var0, double var2, double var4, boolean var6, boolean var7, int var8) {
      return c(var0, var2, var4, var6, var7, var8);
   }

   public static float k(int[] var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   public static int l(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12) {
      return e(var0, var2, var4, var6, var8, var10, var12);
   }

   private static native float a(
      float var0,
      double var1,
      double var3,
      boolean var5,
      int var6,
      int var7,
      boolean var8,
      float var9,
      float var10,
      boolean var11,
      int var12,
      int var13,
      boolean var14,
      float var15
   );

   private static native float b(float var0, float var1, float var2, float var3, float var4, int var5, float var6, int var7);

   private static native float c(double var0, double var2, double var4, boolean var6, boolean var7, int var8);

   private static native float d(int[] var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5);

   private static native int e(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12);

   static {
      String[] var10000 = new String[1];
      _u("װܪܖإ\u07fbӦܢڊ\u074b֡АջԎܶߑԎߤԥ۽ՖچԲڍցٶ", var10000, 0, 1, -221616332);
      _s = var10000;
      r = _s[0];
}

}
