package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class uA {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 6;
   public static final int e = 262144;
   public static final int f = 4096;
   public static final int g = Integer.MAX_VALUE;
   private static final String h;
   private static volatile boolean i;
private uA() {
   }

   public static boolean a() {
      return !i && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      i = true;
      ReportOnce.report("NativeN12SchematicSelect." + var0 + ".link", var1);
   }

   private static void c(String var0, Throwable var1) {
      ReportOnce.report("NativeN12SchematicSelect." + var0, var1);
   }

   public static int d(int var0, double var1, double var3, double var5, int[] var7) {
      if (var0 >= 0 && var0 <= 2) {
         if (var7 != null && var7.length != 0 && var7.length % 3 == 0 && var7.length / 3 <= 262144) {
            if (a()) {
               try {
                  int var8 = a(var0, var1, var3, var5, var7);
                  if (var8 != Integer.MIN_VALUE) {
                     return var8;
                  }
               } catch (UnsatisfiedLinkError var9) {
                  b("selectMaterialLayer", var9);
               } catch (LinkageError | RuntimeException var10) {
                  c("selectMaterialLayer", var10);
               }
            }

            return o(var0, var1, var3, var5, var7);
         } else {
            return Integer.MAX_VALUE;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   public static boolean e(int var0, double var1, int var3, double var4, int var6, double var7) {
      if (var0 < 0 || var0 > 2) {
         return false;
      }

      if (a()) {
         try {
            return b(var0, var1, var3, var4, var6, var7);
         } catch (UnsatisfiedLinkError var10) {
            b("materialCellPrecedes", var10);
         } catch (LinkageError | RuntimeException var11) {
            c("materialCellPrecedes", var11);
         }
      }

      return p(var0, var1, var3, var4, var6, var7);
   }

   public static int[] f(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int[] var7 = new int[]{var1, var2, var3, var4, var5, var6};
      if (var0 != null && var0.length % 6 == 0 && var0.length / 6 <= 4096) {
         if (a() && var0.length > 0) {
            try {
               int[] var8 = c(var0, var1, var2, var3, var4, var5, var6);
               if (var8 != null && var8.length == 6) {
                  return var8;
               }
            } catch (UnsatisfiedLinkError var9) {
               b("clipToBoxes", var9);
            } catch (LinkageError | RuntimeException var10) {
               c("clipToBoxes", var10);
            }
         }

         return q(var0, var1, var2, var3, var4, var5, var6);
      } else {
         return var7;
      }
   }

   public static boolean g(int var0, int var1, int var2, int[] var3, byte[] var4) {
      if (var3 != null && var4 != null) {
         if (var3.length % 6 != 0 || var4.length != var3.length / 6) {
            return false;
         }

         if (var4.length > 4096) {
            return false;
         }

         if (var4.length == 0) {
            return false;
         }

         if (a()) {
            try {
               return d(var0, var1, var2, var3, var4);
            } catch (UnsatisfiedLinkError var6) {
               b("insideAny", var6);
            } catch (LinkageError | RuntimeException var7) {
               c("insideAny", var7);
            }
         }

         return r(var0, var1, var2, var3, var4);
      } else {
         return false;
      }
   }

   public static double h(int[] var0, int var1, int var2, int var3) {
      if (var0 != null && var0.length == 6) {
         if (a()) {
            try {
               double var4 = e(var0, var1, var2, var3);
               if (var4 == var4) {
                  return var4;
               }
            } catch (UnsatisfiedLinkError var6) {
               b("bucketDistSq", var6);
            } catch (LinkageError | RuntimeException var7) {
               c("bucketDistSq", var7);
            }
         }

         return s(var0, var1, var2, var3);
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }

   public static double i(double var0, double var2, double var4, int var6, int var7, int var8) {
      double var9 = var0 - (var6 + 0.5);
      double var11 = var2 - (var7 + 0.5);
      double var13 = var4 - (var8 + 0.5);
      return var9 * var9 + var11 * var11 + var13 * var13;
   }

   public static int j(int var0, double var1, double var3, double var5, int[] var7) {
      return a(var0, var1, var3, var5, var7);
   }

   public static boolean k(int var0, double var1, int var3, double var4, int var6, double var7) {
      return b(var0, var1, var3, var4, var6, var7);
   }

   public static int[] l(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return c(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean m(int var0, int var1, int var2, int[] var3, byte[] var4) {
      return d(var0, var1, var2, var3, var4);
   }

   public static double n(int[] var0, int var1, int var2, int var3) {
      return e(var0, var1, var2, var3);
   }

   private static native int a(int var0, double var1, double var3, double var5, int[] var7);

   private static native boolean b(int var0, double var1, int var3, double var4, int var6, double var7);

   private static native int[] c(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6);

   private static native boolean d(int var0, int var1, int var2, int[] var3, byte[] var4);

   private static native double e(int[] var0, int var1, int var2, int var3);

   public static int o(int var0, double var1, double var3, double var5, int[] var7) {
      if (var7 != null && var7.length != 0 && var7.length % 3 == 0) {
         if (var0 >= 0 && var0 <= 2) {
            boolean var8 = false;
            int var9 = 0;
            double var10 = Double.POSITIVE_INFINITY;

            for (byte var12 = 0; var12 < var7.length; var12 += 3) {
               int var13 = var7[var12 + 1];
               double var14 = i(var1, var3, var5, var7[var12], var13, var7[var12 + 2]);
               if (!var8 || p(var0, var3, var13, var14, var9, var10)) {
                  var8 = true;
                  var9 = var13;
                  var10 = var14;
               }
            }

            return var8 ? var9 : Integer.MAX_VALUE;
         } else {
            return Integer.MAX_VALUE;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   public static boolean p(int var0, double var1, int var3, double var4, int var6, double var7) {
      return switch (var0) {
         case 0 -> var4 < var7;
         case 1 -> var3 < var6 || var3 == var6 && var4 < var7;
         case 2 -> {
            int var9 = Math.abs(var3 - (int)var1);
            int var10 = Math.abs(var6 - (int)var1);
            yield var9 < var10 || var9 == var10 && var3 < var6 || var9 == var10 && var3 == var6 && var4 < var7;
         }
         default -> false;
      };
   }

   public static int[] q(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      boolean var7 = false;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      int var11 = 0;
      int var12 = 0;
      int var13 = 0;
      if (var0 != null) {
         for (byte var14 = 0; var14 + 6 <= var0.length; var14 += 6) {
            int var15 = Math.max(var1, var0[var14]);
            int var16 = Math.max(var2, var0[var14 + 1]);
            int var17 = Math.max(var3, var0[var14 + 2]);
            int var18 = Math.min(var4, var0[var14 + 3]);
            int var19 = Math.min(var5, var0[var14 + 4]);
            int var20 = Math.min(var6, var0[var14 + 5]);
            if (var15 <= var18 && var16 <= var19 && var17 <= var20) {
               if (!var7) {
                  var8 = var15;
                  var9 = var16;
                  var10 = var17;
                  var11 = var18;
                  var12 = var19;
                  var13 = var20;
                  var7 = true;
               } else {
                  var8 = Math.min(var8, var15);
                  var9 = Math.min(var9, var16);
                  var10 = Math.min(var10, var17);
                  var11 = Math.max(var11, var18);
                  var12 = Math.max(var12, var19);
                  var13 = Math.max(var13, var20);
               }
            }
         }
      }

      return !var7 ? new int[]{var1, var2, var3, var4, var5, var6} : new int[]{var8, var9, var10, var11, var12, var13};
   }

   public static boolean r(int var0, int var1, int var2, int[] var3, byte[] var4) {
      if (var3 != null && var4 != null) {
         int var5 = Math.min(var4.length, var3.length / 6);

         for (int var6 = 0; var6 < var5; var6++) {
            if (var4[var6] == 0) {
               int var7 = var6 * 6;
               int var8 = var3[var7];
               int var9 = var3[var7 + 1];
               int var10 = var3[var7 + 2];
               int var11 = var3[var7 + 3];
               int var12 = var3[var7 + 4];
               int var13 = var3[var7 + 5];
               if (var0 >= Math.min(var8, var11)
                  && var0 <= Math.max(var8, var11)
                  && var1 >= Math.min(var9, var12)
                  && var1 <= Math.max(var9, var12)
                  && var2 >= Math.min(var10, var13)
                  && var2 <= Math.max(var10, var13)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static double s(int[] var0, int var1, int var2, int var3) {
      int var4 = Math.max(var0[0] - var1, Math.max(0, var1 - var0[3]));
      int var5 = Math.max(var0[1] - var2, Math.max(0, var2 - var0[4]));
      int var6 = Math.max(var0[2] - var3, Math.max(0, var3 - var0[5]));
      return (double)var4 * var4 + var5 * var5 + var6 * var6;
   }

   static {
      String[] var10000 = new String[1];
      _u("סЭгٟقҞҌ܅ގвݚ؏߿ѯюѬ؇ՕݪُԠ֊܁ҸҼ", var10000, 0, 1, -547668105);
      _s = var10000;
      h = _s[0];
}

}
