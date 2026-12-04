package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class sg {
   public static final int a = 65536;
   public static final int b = 65536;
   public static final int c = 16384;
   public static final int d = 524288;
   public static final int e = -1;
private sg() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(String var0) {
      if (var0 == null) {
         return false;
      }

      int var1 = var0.length();
      if (var1 > 65536) {
         return false;
      }

      for (int var2 = 0; var2 < var1; var2++) {
         if (var0.charAt(var2) > 127) {
            return false;
         }
      }

      return true;
   }

   public static boolean c(float[] var0) {
      return var0 != null && var0.length <= 131072;
   }

   public static boolean d(float[] var0) {
      if (var0 != null && var0.length != 0 && var0.length <= 524288) {
         int var1 = Float.floatToRawIntBits(var0[0]);
         if (var1 == -1) {
            return var0.length == 1;
         }

         if (var1 >= 0 && var1 <= 16384) {
            int var2 = 1;

            for (int var3 = 0; var3 < var1; var3++) {
               if (var2 + 2 > var0.length) {
                  return false;
               }

               int var4 = Float.floatToRawIntBits(var0[var2++]);
               int var5 = Float.floatToRawIntBits(var0[var2++]);
               if (var4 < 4 || (var4 & 1) != 0 || var4 > 131072) {
                  return false;
               }

               if (var5 != 0 && var5 != 1) {
                  return false;
               }

               if (var2 + var4 > var0.length) {
                  return false;
               }

               var2 += var4;
            }

            return var2 == var0.length;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean e(float[] var0, int var1) {
      if (var0 != null && (var0.length & 1) == 0 && var0.length <= var1 * 2) {
         for (int var2 = 1; var2 < var0.length; var2++) {
            if (Float.compare(var0[var2 - 1], var0[var2]) > 0) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static float[] f(String var0) {
      if (var0 != null && a() && b(var0)) {
         try {
            float[] var1 = a(var0.toCharArray());
            if (!d(var1)) {
               ReportOnce.report("SketchPath.parse native result", new IllegalStateException("invalid packed native path"));
               return null;
            } else {
               return Float.floatToRawIntBits(var1[0]) == -1 ? null : var1;
            }
         } catch (LinkageError | IllegalArgumentException var2) {
            ReportOnce.report("SketchPath.parse native", var2);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] g(float[] var0, float var1) {
      if (var0 != null && a() && c(var0)) {
         int var2 = var0.length / 2;

         try {
            float[] var3 = b(var0, var1);
            if (!e(var3, var2 / 2)) {
               ReportOnce.report("SketchPath.spans native result", new IllegalStateException("invalid native spans array"));
               return null;
            } else {
               return var3;
            }
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("SketchPath.spans native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static float[] h(char[] var0) {
      return a(var0);
   }

   public static float[] i(float[] var0, float var1) {
      return b(var0, var1);
   }

   public static native float[] a(char[] var0);

   public static native float[] b(float[] var0, float var1);

}
