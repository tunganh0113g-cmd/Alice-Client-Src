package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.List;

public final class du {
   public static final int a = 12;
   public static final int b = 4096;
   public static final int c = 512;
   public static final int d = 1024;
   public static final int e = 8;
   public static final int f = 4096;
   public static final int g = 16384;
   public static final int h = 524288;
   public static final int i = 16384;
   public static final int j = 131072;
   public static final int k = 524288;
   public static final int l = 16384;
   public static final int m = 65536;
   public static final int n = 1;
   public static final int o = 2;
   public static final int p = 4;
   public static final int q = 8;
   public static final int r = 16;
   public static final int s = 32;
   public static final int t = 64;
   public static final int u = 128;
   public static final int v = 256;
   public static final int w = -1;
   public static final int x = 0;
   public static final int y = 1;
   public static final int z = 2;
   public static final int A = 3;
   public static final int B = 4;
   public static final int C = 5;
   public static final int D = 6;
   public static final int E = 7;
   public static final int F = 8;
   public static final int G = 9;
   public static final int H = 10;
   public static final int I = 11;
   public static final int J = 12;
   public static final int K = 13;
   public static final int L = 14;
   public static final int M = 15;
   public static final int N = -1;
   public static final int O = 0;
   public static final int P = 1;
   public static final int Q = 2;
   public static final int R = 3;
   public static final int S = 4;
   public static final int T = 5;
   private static volatile boolean U;
private du() {
   }

   public static boolean a() {
      return !U && dk.b();
   }

   private static void b(LinkageError var0) {
      U = true;
      ReportOnce.report("NativeN12MachineMap.linkage", var0);
   }

   public static boolean c(int[] var0, int var1) {
      if (var0 != null && var0.length == 7 && var1 >= 0) {
         int var2 = var0[0];
         if (var2 == -1) {
            return var0[1] == -1 && var0[2] == 0 && var0[3] == 0 && var0[4] == 0 && var0[5] == 0 && var0[6] == 0;
         }

         if (var2 >= 0 && var2 <= 15) {
            int var3 = var0[1];
            if (var3 >= -1 && var3 <= 5) {
               int var4 = var0[2];
               if (var2 == 7 ? var4 >= 1 && var4 <= 4 : var4 == 0) {
                  int var5 = var0[4];
                  int var6 = var0[5];
                  if (var5 >= 0 && var6 >= var5 && var6 <= var1) {
                     int var7 = var0[6];
                     return var7 == 0 || var7 == 1;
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
      } else {
         return false;
      }
   }

   public static boolean d(char[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         if (var1.length < 1 || var1.length > 16385) {
            return false;
         }

         if (var1[0] != 0) {
            return false;
         }

         int var2 = var1.length - 1;
         int var3 = var1[var2];
         if (var3 >= 0 && var3 == var0.length && var0.length <= 524288) {
            for (int var4 = 0; var4 < var2; var4++) {
               int var5 = var1[var4];
               int var6 = var1[var4 + 1];
               if (var5 < 0 || var6 < var5 || var6 - var5 > 4096) {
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

   public static boolean e(int[] var0) {
      return var0 != null && var0.length % 3 == 0 && var0.length <= 49152;
   }

   public static boolean f(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var0.length % 4 == 0) {
         int var2 = var0.length / 4;
         if (var1 == 0) {
            return var2 == 0;
         }

         if (var2 != 0 && var2 <= var1) {
            for (byte var3 = 0; var3 < var0.length; var3 += 4) {
               if (var0[var3 + 1] > var0[var3 + 2]) {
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

   private static boolean g(int[] var0, int var1, int[] var2, int var3) {
      if (var0 == null || var2 == null || var0.length != var1 + 1) {
         return false;
      }

      if (var2.length <= 524288 && var0[0] == 0) {
         for (int var4 = 0; var4 < var1; var4++) {
            int var5 = var0[var4];
            int var6 = var0[var4 + 1];
            if (var5 < 0 || var6 < var5) {
               return false;
            }
         }

         if (var0[var1] != var2.length) {
            return false;
         }

         for (int var7 : var2) {
            if (var7 < 0 || var7 >= var3) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean h(
      int var0,
      int[] var1,
      int[] var2,
      int[] var3,
      int[] var4,
      byte[] var5,
      int[] var6,
      int[] var7,
      int[] var8,
      int[] var9,
      int[] var10,
      byte[] var11,
      int[] var12,
      int[] var13,
      int[] var14,
      int[] var15,
      int[] var16
   ) {
      if (var0 < 0 || var0 > 131072) {
         return false;
      }

      if (var1 != null && var2 != null && var5 != null && var10 != null && var11 != null && var14 != null) {
         int var17 = var1.length;
         if (var17 <= 4096 && var2.length == var17 && var5.length == var17) {
            int var18 = var10.length;
            if (var18 <= 131072 && var11.length == var18 && var14.length == var18) {
               for (int var22 : var1) {
                  if (var22 < 0 || var22 >= var0) {
                     return false;
                  }
               }

               for (int var38 : var2) {
                  if (var38 < -1 || var38 >= var0) {
                     return false;
                  }
               }

               for (byte var39 : var5) {
                  if ((var39 & -4) != 0) {
                     return false;
                  }
               }

               for (int var40 : var10) {
                  if (var40 < 0 || var40 >= var0) {
                     return false;
                  }
               }

               for (byte var41 : var11) {
                  if (var41 != 0 && var41 != 1) {
                     return false;
                  }
               }

               for (int var42 : var14) {
                  if (var42 < -1 || var42 >= var0) {
                     return false;
                  }
               }

               return g(var3, var17, var4, var0)
                  && g(var6, var17, var7, var0)
                  && g(var8, var17, var9, var18)
                  && g(var12, var18, var13, var0)
                  && g(var15, var18, var16, var0);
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

   public static boolean i(int[] var0, int var1, int var2) {
      if (var0 != null && var0.length >= 5) {
         int var3 = var0[0];
         int var4 = var0[1];
         int var5 = var0[2];
         int var6 = var0[3];
         if (var3 != var1 || var4 < 0 || var4 > var3) {
            return false;
         }

         if (var5 >= 0 && var5 <= var3 * var3 && var6 >= 0 && var6 <= var2) {
            int var7 = 4 + var3 + var3 + var3 + 1 + 2 * var5 + var6;
            if (var0.length != var7) {
               return false;
            }

            int var8 = 4 + 2 * var3;
            if (var0[var8] == 0 && var0[var8 + var3] == var5) {
               int var9 = 0;

               while (var9 < var3) {
                  int var15 = var0[4 + var9];
                  if ((var15 & -16) != 0) {
                     return false;
                  }

                  int var17 = var0[4 + var3 + var9];
                  if (var17 >= 1 && var17 <= var4) {
                     int var19 = var0[var8 + var9];
                     int var21 = var0[var8 + var9 + 1];
                     if (var19 >= 0 && var21 >= var19 && var21 <= var5) {
                        var9++;
                        continue;
                     }

                     return false;
                  }

                  return false;
               }

               var9 = var8 + var3 + 1;
               int var10 = var9 + var5;

               for (int var11 = 0; var11 < var5; var11++) {
                  int var12 = var0[var9 + var11];
                  int var13 = var0[var10 + var11];
                  if (var12 < 0 || var12 >= var3 || var13 < 0 || var13 >= var2) {
                     return false;
                  }
               }

               int var16 = var10 + var5;

               for (int var18 = 0; var18 < var6; var18++) {
                  int var20 = var0[var16 + var18];
                  if (var20 < 0 || var20 >= var2) {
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

   public static boolean j(int var0, int[] var1, int[] var2, byte[] var3, int[] var4, int[] var5, byte[] var6) {
      if (var0 > 0 && var0 <= 16384) {
         if (var3 == null || var3.length != var0) {
            return false;
         }

         if (var2 == null || var2.length > 65536) {
            return false;
         }

         if (!g(var1, var0, var2, var0)) {
            return false;
         }

         for (byte var10 : var3) {
            if (var10 != 0 && var10 != 1) {
               return false;
            }
         }

         if (var4 != null && var5 != null && var6 != null) {
            int var12 = var4.length;
            if (var12 <= 16384 && var5.length == var12 && var6.length == var12) {
               for (int var13 = 0; var13 < var12; var13++) {
                  int var14 = var4[var13];
                  int var15 = var5[var13];
                  byte var11 = var6[var13];
                  if (var14 < 0 || var14 >= var0 || var15 != 0 && var15 != 1 || var11 != 0 && var11 != 1) {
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

   public static boolean k(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var0.length <= var1) {
         boolean[] var2 = new boolean[var1];

         for (int var6 : var0) {
            if (var6 < 0 || var6 >= var1 || var2[var6]) {
               return false;
            }

            var2[var6] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean l(int[] var0, byte[] var1, byte[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.length;
         if (var3 <= 16384 && var1.length == var3 && var2.length == var3) {
            for (int var4 = 0; var4 < var3; var4++) {
               if (var0[var4] != 0 && var0[var4] != 1 || var1[var4] != 0 && var1[var4] != 1 || var2[var4] != 0 && var2[var4] != 1) {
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

   public static boolean m(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var0.length == var1) {
         boolean[] var2 = new boolean[var1];

         for (int var6 : var0) {
            if (var6 < 0 || var6 >= var1 || var2[var6]) {
               return false;
            }

            var2[var6] = true;
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] n(String var0) {
      if (var0 != null && a()) {
         int var1 = var0.length();
         if (var1 > 4096) {
            return null;
         }

         char[] var2 = var0.toCharArray();

         try {
            int[] var3 = a(var2);
            if (c(var3, var1)) {
               return var3;
            }

            ReportOnce.report("MachineMap.classifyState native result", new IllegalStateException("invalid native state classification tuple"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("MachineMap.classifyState native input", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] o(List<String> var0) {
      if (var0 != null && a()) {
         int var1 = var0.size();
         if (var1 > 16384) {
            return null;
         }

         int var2 = 0;

         for (int var3 = 0; var3 < var1; var3++) {
            String var4 = (String)var0.get(var3);
            if (var4 == null) {
               return null;
            }

            int var5 = var4.length();
            if (var5 > 4096 || var5 > 524288 - var2) {
               return null;
            }

            var2 += var5;
         }

         char[] var11 = new char[var2];
         int[] var12 = new int[var1 + 1];
         int var13 = 0;

         for (int var6 = 0; var6 < var1; var6++) {
            var12[var6] = var13;
            String var7 = (String)var0.get(var6);
            int var8 = var7.length();
            if (var8 > 0) {
               var7.getChars(0, var8, var11, var13);
               var13 += var8;
            }
         }

         var12[var1] = var13;

         try {
            int[] var14 = b(var11, var12);
            if (var14 != null && var14.length == var1 * 7) {
               return var14;
            }

            ReportOnce.report("MachineMap.classifyStatesBatch native result", new IllegalStateException("invalid native batch state classification length"));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("MachineMap.classifyStatesBatch native input", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] p(int[] var0) {
      if (a() && e(var0)) {
         try {
            int[] var1 = c(var0);
            if (f(var1, var0.length / 3)) {
               return var1;
            }

            ReportOnce.report("MachineMap.foldVerticalRuns native result", new IllegalStateException("invalid native vertical run array"));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("MachineMap.foldVerticalRuns native input", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] q(
      int var0,
      int[] var1,
      int[] var2,
      int[] var3,
      int[] var4,
      byte[] var5,
      int[] var6,
      int[] var7,
      int[] var8,
      int[] var9,
      int[] var10,
      byte[] var11,
      int[] var12,
      int[] var13,
      int[] var14,
      int[] var15,
      int[] var16
   ) {
      if (a() && h(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16)) {
         try {
            int[] var17 = d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
            if (i(var17, var1.length, var0)) {
               return var17;
            }

            ReportOnce.report("MachineMap.solveObserverGraph native result", new IllegalStateException("invalid native observer graph solution"));
            return null;
         } catch (LinkageError var18) {
            b(var18);
            return null;
         } catch (IllegalArgumentException var19) {
            ReportOnce.report("MachineMap.solveObserverGraph native input", var19);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] r(int var0, int[] var1, int[] var2, byte[] var3, int[] var4, int[] var5, byte[] var6) {
      if (a() && j(var0, var1, var2, var3, var4, var5, var6)) {
         try {
            int[] var7 = e(var0, var1, var2, var3, var4, var5, var6);
            if (k(var7, var4.length)) {
               return var7;
            }

            ReportOnce.report("MachineMap.selectDominatingCuts native result", new IllegalStateException("invalid native dominating cuts array"));
            return null;
         } catch (LinkageError var8) {
            b(var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("MachineMap.selectDominatingCuts native input", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] s(int[] var0, byte[] var1, byte[] var2) {
      if (a() && l(var0, var1, var2)) {
         try {
            int[] var3 = f(var0, var1, var2);
            if (m(var3, var0.length)) {
               return var3;
            }

            ReportOnce.report("MachineMap.rankAcceptedCuts native result", new IllegalStateException("invalid native accepted cut ranking array"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("MachineMap.rankAcceptedCuts native input", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] t(char[] var0) {
      return a(var0);
   }

   public static int[] u(char[] var0, int[] var1) {
      return b(var0, var1);
   }

   public static int[] v(int[] var0) {
      return c(var0);
   }

   public static int[] w(
      int var0,
      int[] var1,
      int[] var2,
      int[] var3,
      int[] var4,
      byte[] var5,
      int[] var6,
      int[] var7,
      int[] var8,
      int[] var9,
      int[] var10,
      byte[] var11,
      int[] var12,
      int[] var13,
      int[] var14,
      int[] var15,
      int[] var16
   ) {
      return d(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }

   public static int[] x(int var0, int[] var1, int[] var2, byte[] var3, int[] var4, int[] var5, byte[] var6) {
      return e(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] y(int[] var0, byte[] var1, byte[] var2) {
      return f(var0, var1, var2);
   }

   public static native int[] a(char[] var0);

   public static native int[] b(char[] var0, int[] var1);

   public static native int[] c(int[] var0);

   public static native int[] d(
      int var0,
      int[] var1,
      int[] var2,
      int[] var3,
      int[] var4,
      byte[] var5,
      int[] var6,
      int[] var7,
      int[] var8,
      int[] var9,
      int[] var10,
      byte[] var11,
      int[] var12,
      int[] var13,
      int[] var14,
      int[] var15,
      int[] var16
   );

   public static native int[] e(int var0, int[] var1, int[] var2, byte[] var3, int[] var4, int[] var5, byte[] var6);

   public static native int[] f(int[] var0, byte[] var1, byte[] var2);

}
