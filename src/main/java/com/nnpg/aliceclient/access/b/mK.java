package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.nio.charset.StandardCharsets;

public final class mK {
   public static final int a = 32;
   private static volatile boolean b;
private mK() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2HitEffects.linkage", var0);
   }

   public static byte[] c(double var0) {
      if (!a()) {
         return null;
      }

      try {
         byte[] var2 = a(var0);
         return var2 != null && var2.length != 0 && var2.length <= 32 ? var2 : null;
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (VirtualMachineError var4) {
         throw var4;
      } catch (RuntimeException var5) {
         ReportOnce.report("NativeN12W2HitEffects.formatDamage", var5);
         return null;
      }
   }

   public static String d(double var0) {
      byte[] var2 = c(var0);
      return var2 == null ? null : new String(var2, StandardCharsets.US_ASCII);
   }

   public static int[] e(int var0, int var1, double var2, int var4) {
      if (a() && Double.isFinite(var2)) {
         try {
            int[] var5 = b(var0, var1, var2, var4);
            return var5 != null && var5.length == 65 ? var5 : null;
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (VirtualMachineError var7) {
            throw var7;
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2HitEffects.markerFrame", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static ug f(double var0, double var2, boolean var4, int var5) {
      if (a() && Double.isFinite(var0) && Double.isFinite(var2)) {
         try {
            int[] var6 = c(var0, var2, var4, var5);
            if (var6 != null && var6.length == 6) {
               long var7 = (long)var6[0] << 32 | var6[1] & 4294967295L;
               if (var7 != Double.doubleToRawLongBits(var0)) {
                  return null;
               }

               float var9 = Float.intBitsToFloat(var6[2]);
               int var10 = var6[3];
               double var11 = Double.longBitsToDouble((long)var6[4] << 32 | var6[5] & 4294967295L);
               return Double.isFinite(var11) && Float.isFinite(var9) ? new ug(var0, var9, var10, var11) : null;
            } else {
               return null;
            }
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (VirtualMachineError var14) {
            throw var14;
         } catch (RuntimeException var15) {
            ReportOnce.report("NativeN12W2HitEffects.numberStyle", var15);
            return null;
         }
      } else {
         return null;
      }
   }

   public static double g(double var0, boolean var2, double var3) {
      double var5 = var2 ? var0 : var3;
      if (a() && Double.isFinite(var5) && Double.isFinite(var3)) {
         try {
            double var7 = e(var0, var2, var3);
            if (!Double.isFinite(var7)) {
               ReportOnce.report("NativeN12W2HitEffects.watchHealth", new IllegalStateException("native returned non-finite health baseline"));
               return Math.max(var5, var3);
            } else {
               return var7;
            }
         } catch (LinkageError var9) {
            b(var9);
            return Math.max(var5, var3);
         } catch (VirtualMachineError var10) {
            throw var10;
         } catch (RuntimeException var11) {
            ReportOnce.report("NativeN12W2HitEffects.watchHealth", var11);
            return Math.max(var5, var3);
         }
      } else {
         return Math.max(var5, var3);
      }
   }

   public static double[] h(double var0, double var2, double var4) {
      return d(var0, var2, var4);
   }

   public static byte[] i(double var0) {
      return a(var0);
   }

   public static int[] j(int var0, int var1, double var2, int var4) {
      return b(var0, var1, var2, var4);
   }

   public static int[] k(double var0, double var2, boolean var4, int var5) {
      return c(var0, var2, var4, var5);
   }

   public static double l(double var0, boolean var2, double var3) {
      return e(var0, var2, var3);
   }

   private static native byte[] a(double var0);

   private static native int[] b(int var0, int var1, double var2, int var4);

   private static native int[] c(double var0, double var2, boolean var4, int var5);

   private static native double[] d(double var0, double var2, double var4);

   private static native double e(double var0, boolean var2, double var3);

}
