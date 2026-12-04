package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ob {
   public static final int a = 16384;
   public static final int b = 262144;
   public static final int c = 262144;
   public static final int d = 65536;
   public static final int e = 4096;
private ob() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static Boolean b(int var0, int var1, int var2, int var3, int var4) {
      if (a() && var4 >= 0) {
         try {
            return a(var0, var1, var2, var3, var4);
         } catch (LinkageError | IllegalArgumentException var6) {
            ReportOnce.report("SupplyContainerIndex.regionScanned native", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] c(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (!a()) {
         return null;
      }

      try {
         int[] var7 = b(var0, var1, var2, var3, var4, var5, var6);
         return i(var7) ? var7 : null;
      } catch (LinkageError | IllegalArgumentException var8) {
         ReportOnce.report("SupplyContainerIndex.computePassBounds native", var8);
         return null;
      }
   }

   public static Integer d(int[] var0, byte[] var1, int[] var2) {
      if (a() && j(var0, var1, var2)) {
         try {
            return c(var0, var1, var2);
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("SupplyContainerIndex.coverage native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer e(int[] var0, byte[] var1, byte[] var2, int[] var3, int[] var4, int[] var5) {
      if (a() && k(var0, var1, var2, var3, var4, var5)) {
         try {
            return d(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError | IllegalArgumentException var7) {
            ReportOnce.report("SupplyContainerIndex.depositRoom native", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Boolean f(byte[] var0, int[] var1, byte[] var2, byte[] var3, long[] var4, byte[] var5, long var6) {
      if (a() && l(var0, var1, var2, var3, var4, var5)) {
         try {
            return e(var0, var1, var2, var3, var4, var5, var6);
         } catch (LinkageError | IllegalArgumentException var9) {
            ReportOnce.report("SupplyContainerIndex.provenLacking native", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Long g(long[] var0, long var1) {
      if (a() && m(var0)) {
         try {
            return f(var0, var1);
         } catch (LinkageError | IllegalArgumentException var4) {
            ReportOnce.report("SupplyContainerIndex.nextCooldownEnd native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(
      byte[] var0, byte[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6, int[] var7, int[] var8, int[] var9, int[] var10, int var11
   ) {
      if (a() && n(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11)) {
         try {
            int[] var12 = g(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
            return o(var12, var11) ? var12 : null;
         } catch (LinkageError | IllegalArgumentException var13) {
            ReportOnce.report("SupplyContainerIndex.tally native", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean i(int[] var0) {
      return var0 != null && var0.length == 5 && (var0[4] == 0 || var0[4] == 1);
   }

   public static boolean j(int[] var0, byte[] var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         int var4 = var2.length;
         if (var3 <= 262144 && var4 <= 4096) {
            if ((long)var3 * var4 != var1.length) {
               return false;
            }

            for (byte var8 : var1) {
               if (var8 != 0 && var8 != 1) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean k(int[] var0, byte[] var1, byte[] var2, int[] var3, int[] var4, int[] var5) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         int var6 = var0.length;
         int var7 = var1.length;
         if (var6 <= 4096 && var7 <= 262144) {
            if (var2.length == var7 && var3.length == var7 && var4.length == var7 && var5.length == var7) {
               for (int var8 = 0; var8 < var7; var8++) {
                  if (var1[var8] != 0 && var1[var8] != 1 || var2[var8] != 0 && var2[var8] != 1 || var5[var8] < 0) {
                     return false;
                  }
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean l(byte[] var0, int[] var1, byte[] var2, byte[] var3, long[] var4, byte[] var5) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         int var6 = var0.length;
         if (var6 <= 16384 && var1.length == var6 && var2.length == var6 && var3.length == var6 && var4.length == var6 && var5.length == var6) {
            for (int var7 = 0; var7 < var6; var7++) {
               if (var0[var7] != 0 && var0[var7] != 1
                  || var2[var7] != 0 && var2[var7] != 1
                  || var3[var7] != 0 && var3[var7] != 1
                  || var5[var7] != 0 && var5[var7] != 1) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean m(long[] var0) {
      return var0 != null && var0.length <= 16384;
   }

   public static boolean n(
      byte[] var0, byte[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6, int[] var7, int[] var8, int[] var9, int[] var10, int var11
   ) {
      if (var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && var4 != null
         && var5 != null
         && var6 != null
         && var7 != null
         && var8 != null
         && var9 != null
         && var10 != null) {
         int var12 = var0.length;
         int var13 = var5.length;
         int var14 = var9.length;
         if (var12 <= 16384 && var13 <= 262144 && var14 <= 262144 && var11 >= 0 && var11 <= 65536) {
            if (var1.length == var12 && var2.length == var12 && var3.length == var12 && var4.length == var12) {
               if (var6.length == var13 && var7.length == var13 && var8.length == var13) {
                  if (var10.length != var14) {
                     return false;
                  }

                  int var15 = 0;

                  while (var15 < var12) {
                     if ((var0[var15] == 0 || var0[var15] == 1) && (var1[var15] == 0 || var1[var15] == 1)) {
                        int var16 = var3[var15];
                        int var17 = var4[var15];
                        if (var16 >= 0 && var17 >= 0 && (long)var16 + var17 <= var13) {
                           var15++;
                           continue;
                        }

                        return false;
                     }

                     return false;
                  }

                  var15 = 0;

                  while (var15 < var13) {
                     int var21 = var5[var15];
                     if (var21 >= -1 && var21 < var11) {
                        int var23 = var7[var15];
                        int var18 = var8[var15];
                        if (var23 >= 0 && var18 >= 0 && (long)var23 + var18 <= var14) {
                           var15++;
                           continue;
                        }

                        return false;
                     }

                     return false;
                  }

                  for (int var20 = 0; var20 < var14; var20++) {
                     int var22 = var9[var20];
                     if (var22 < -1 || var22 >= var11) {
                        return false;
                     }
                  }

                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean o(int[] var0, int var1) {
      if (var0 != null && var0.length >= 6 && var1 >= 0 && var1 <= 65536) {
         int var2 = var0[4];
         int var3 = var0[5];
         if (var2 >= 0 && var2 <= var1 && var3 >= 0 && var3 <= var1) {
            int var4 = 6 + (var2 + var3) * 2;
            if (var0.length != var4) {
               return false;
            }

            for (int var5 = 0; var5 < var2 + var3; var5++) {
               int var6 = var0[6 + var5 * 2];
               int var7 = var0[6 + var5 * 2 + 1];
               if (var6 < 0 || var6 >= var1 || var7 <= 0) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean p(int var0, int var1, int var2, int var3, int var4) {
      return a(var0, var1, var2, var3, var4);
   }

   public static int[] q(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return b(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int r(int[] var0, byte[] var1, int[] var2) {
      return c(var0, var1, var2);
   }

   public static int s(int[] var0, byte[] var1, byte[] var2, int[] var3, int[] var4, int[] var5) {
      return d(var0, var1, var2, var3, var4, var5);
   }

   public static boolean t(byte[] var0, int[] var1, byte[] var2, byte[] var3, long[] var4, byte[] var5, long var6) {
      return e(var0, var1, var2, var3, var4, var5, var6);
   }

   public static long u(long[] var0, long var1) {
      return f(var0, var1);
   }

   public static int[] v(
      byte[] var0, byte[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6, int[] var7, int[] var8, int[] var9, int[] var10, int var11
   ) {
      return g(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public static native boolean a(int var0, int var1, int var2, int var3, int var4);

   public static native int[] b(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static native int c(int[] var0, byte[] var1, int[] var2);

   public static native int d(int[] var0, byte[] var1, byte[] var2, int[] var3, int[] var4, int[] var5);

   public static native boolean e(byte[] var0, int[] var1, byte[] var2, byte[] var3, long[] var4, byte[] var5, long var6);

   public static native long f(long[] var0, long var1);

   public static native int[] g(
      byte[] var0, byte[] var1, int[] var2, int[] var3, int[] var4, int[] var5, int[] var6, int[] var7, int[] var8, int[] var9, int[] var10, int var11
   );

}
