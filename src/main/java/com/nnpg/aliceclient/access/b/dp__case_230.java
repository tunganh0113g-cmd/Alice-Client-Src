package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class dp {
   public static final int a = 256;
   public static final int b = 6;
   private static final AtomicBoolean c = new AtomicBoolean(false);
   private static final AtomicBoolean d = new AtomicBoolean(false);
private dp() {
   }

   public static boolean a() {
      return !c.get() && dk.b();
   }

   public static double[] b(double[] var0) {
      if (a() && c(var0)) {
         try {
            double[] var1 = a(var0);
            if (!d(var1, var0.length / 6)) {
               if (d.compareAndSet(false, true)) {
                  ReportOnce.report("NativeN12BlockSelection.exposedFaces invalid output", new IllegalStateException("invalid native face buffer"));
               }

               return null;
            } else {
               return var1;
            }
         } catch (LinkageError var2) {
            if (c.compareAndSet(false, true)) {
               ReportOnce.report("NativeN12BlockSelection.exposedFaces linkage", var2);
            }

            return null;
         } catch (RuntimeException var3) {
            if (d.compareAndSet(false, true)) {
               ReportOnce.report("NativeN12BlockSelection.exposedFaces argument", var3);
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean c(double[] var0) {
      if (var0 != null && var0.length % 6 == 0) {
         int var1 = var0.length / 6;
         return var1 <= 256;
      } else {
         return false;
      }
   }

   public static boolean d(double[] var0, int var1) {
      if (var0 != null && var0.length % 6 == 0 && var1 >= 0 && var1 <= 256) {
         if (var1 == 0) {
            return var0.length == 0;
         }

         long var2 = 2L * var1 - 1L;
         long var4 = var2 * var2 * var2;
         long var6 = 6L * var4;
         if (var0.length / 6 > var6) {
            return false;
         }

         for (byte var8 = 0; var8 < var0.length; var8 += 6) {
            double var9 = var0[var8];
            double var11 = var0[var8 + 1];
            double var13 = var0[var8 + 2];
            double var15 = var0[var8 + 3];
            double var17 = var0[var8 + 4];
            double var19 = var0[var8 + 5];
            int var21 = 0;
            if (Double.compare(var9, var15) == 0) {
               var21++;
            } else if (Double.compare(var9, var15) > 0) {
               return false;
            }

            if (Double.compare(var11, var17) == 0) {
               var21++;
            } else if (Double.compare(var11, var17) > 0) {
               return false;
            }

            if (Double.compare(var13, var19) == 0) {
               var21++;
            } else if (Double.compare(var13, var19) > 0) {
               return false;
            }

            if (var21 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static double[] e(double[] var0) {
      return a(var0);
   }

   public static native double[] a(double[] var0);

}
