package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class gn {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 0;
   public static final int g = 1;
   public static final int h = 2;
   public static final int i = 3;
   public static final int j = 4;
   public static final int k = 5;
   public static final int l = 6;
   public static final int m = 0;
   public static final int n = 1;
   public static final int o = 2;
   public static final int p = 3;
   public static final int q = 4;
   public static final int r = 5;
   public static final int s = 6;
   public static final int t = 7;
   public static final int u = 8;
   public static final int v = 9;
   public static final int w = 10;
   public static final int x = 11;
   public static final int y = 12;
   public static final int z = 0;
   public static final int A = 1;
   public static final int B = 0;
   public static final int C = 1;
   public static final int D = 2;
   public static final int E = 3;
   public static final int F = 4;
   public static final int G = 4;
   public static final int H = 1;
   public static final int I = 3;
   public static final int J = -1;
   public static final int K = 1;
   public static final int L = 2;
   public static final int M = 4;
   public static final int N = 8;
   public static final int O = 16;
   private static final String P;
   private static volatile boolean Q;
private gn() {
   }

   public static boolean a() {
      return !Q && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      Q = true;
      ReportOnce.report("NativeN12W2FluidWork." + var0 + ".link", var1);
   }

   private static void c(String var0, Throwable var1) {
      ReportOnce.report("NativeN12W2FluidWork." + var0, var1);
   }

   public static int d(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      if (var0 >= 0 && var1 >= 0) {
         if (a()) {
            try {
               int var10 = a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
               if (var10 >= 0) {
                  return var10;
               }
            } catch (UnsatisfiedLinkError var11) {
               b("plan", var11);
            } catch (LinkageError | RuntimeException var12) {
               c("plan", var12);
            }
         }

         return w(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      } else {
         return 0;
      }
   }

   public static int e(
      int var0,
      int var1,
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
      boolean var12
   ) {
      if (var0 >= 0 && var1 >= 0) {
         if (a()) {
            try {
               int var13 = b(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
               if (var13 >= 0) {
                  return var13;
               }
            } catch (UnsatisfiedLinkError var14) {
               b("planContained", var14);
            } catch (LinkageError | RuntimeException var15) {
               c("planContained", var15);
            }
         }

         return x(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
      } else {
         return 0;
      }
   }

   public static boolean f(int var0) {
      return k(var0, 1);
   }

   public static boolean g(int var0) {
      return k(var0, 2);
   }

   public static boolean h(int var0) {
      return k(var0, 4);
   }

   public static boolean i(int var0) {
      return k(var0, 8);
   }

   public static boolean j(int var0) {
      return k(var0, 16);
   }

   private static boolean k(int var0, int var1) {
      if (var0 >= 0 && var0 <= 12) {
         int var2 = l(var0);
         return var2 < 0 ? false : (var2 & var1) != 0;
      } else {
         return false;
      }
   }

   public static int l(int var0) {
      if (var0 >= 0 && var0 <= 12) {
         if (a()) {
            try {
               int var1 = c(var0);
               if (var1 >= 0) {
                  return var1;
               }
            } catch (UnsatisfiedLinkError var2) {
               b("stepFlags", var2);
            } catch (LinkageError | RuntimeException var3) {
               c("stepFlags", var3);
            }
         }

         return y(var0);
      } else {
         return 0;
      }
   }

   public static int m(int var0, boolean var1) {
      if (var0 >= 0 && var0 <= 12) {
         if (a()) {
            try {
               int var2 = d(var0, var1);
               if (var2 >= 0) {
                  return var2;
               }
            } catch (UnsatisfiedLinkError var3) {
               b("contained", var3);
            } catch (LinkageError | RuntimeException var4) {
               c("contained", var4);
            }
         }

         return var1 && j(var0) ? 12 : var0;
      } else {
         return var0;
      }
   }

   public static boolean n(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a()) {
         try {
            return e(var0, var1, var2, var3, var4, var5);
         } catch (UnsatisfiedLinkError var7) {
            b("meltsIce", var7);
         } catch (LinkageError | RuntimeException var8) {
            c("meltsIce", var8);
         }
      }

      return z(var0, var1, var2, var3, var4, var5);
   }

   public static int o(int var0, boolean var1) {
      if (var0 >= 0 && var0 <= 12) {
         if (a()) {
            try {
               int var2 = f(var0, var1);
               if (var2 >= 0) {
                  return var2;
               }
            } catch (UnsatisfiedLinkError var3) {
               b("keptFromWater", var3);
            } catch (LinkageError | RuntimeException var4) {
               c("keptFromWater", var4);
            }
         }

         return var0 == 4 && var1 ? 12 : var0;
      } else {
         return var0;
      }
   }

   public static boolean p(boolean var0, boolean var1, boolean var2) {
      if (a()) {
         try {
            return g(var0, var1, var2);
         } catch (UnsatisfiedLinkError var4) {
            b("containmentGap", var4);
         } catch (LinkageError | RuntimeException var5) {
            c("containmentGap", var5);
         }
      }

      return var0 && var1 && var2;
   }

   public static boolean q(boolean var0, boolean var1, boolean var2) {
      if (a()) {
         try {
            return h(var0, var1, var2);
         } catch (UnsatisfiedLinkError var4) {
            b("fluidObtainable", var4);
         } catch (LinkageError | RuntimeException var5) {
            c("fluidObtainable", var5);
         }
      }

      return !var2 || var0 && !var1;
   }

   public static int r(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (a()) {
         try {
            int var4 = i(var0, var1, var2, var3);
            if (var4 >= 0) {
               return var4;
            }
         } catch (UnsatisfiedLinkError var5) {
            b("demandChoice", var5);
         } catch (LinkageError | RuntimeException var6) {
            c("demandChoice", var6);
         }
      }

      return A(var0, var1, var2, var3);
   }

   public static boolean s(int var0) {
      return var0 == 2;
   }

   public static boolean t(int var0, int var1, double var2) {
      if (var0 < 0 || var0 > 4) {
         return true;
      }

      if (a()) {
         try {
            return j(var0, var1, var2);
         } catch (UnsatisfiedLinkError var5) {
            b("poursFromFeet", var5);
         } catch (LinkageError | RuntimeException var6) {
            c("poursFromFeet", var6);
         }
      }

      return !s(var0) || var2 >= var1 + 1 - 0.001;
   }

   public static int u(int var0, int var1, int var2) {
      if (var0 >= 0 && var1 >= 0) {
         if (a()) {
            try {
               int var3 = k(var0, var1, var2);
               if (var3 >= 0) {
                  return var3;
               }
            } catch (UnsatisfiedLinkError var4) {
               b("classify", var4);
            } catch (LinkageError | RuntimeException var5) {
               c("classify", var5);
            }
         }

         return B(var0, var1, var2);
      } else {
         return var2;
      }
   }

   public static boolean v(int var0) {
      return var0 < 3;
   }

   public static int w(int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      if (var0 == 0 || var1 < 0) {
         return 0;
      }

      if (var1 == 0) {
         return 0;
      }

      boolean var10 = var5 && var2;
      if (var1 == 6 && !var3) {
         return 9;
      }

      if (var1 != 5 && var1 != 6) {
         switch (var0) {
            case 1:
               if (var3) {
                  return 11;
               } else if (var1 == 3) {
                  return 2;
               } else if (var1 != 1) {
                  return 0;
               } else if (var4 && var10) {
                  return 1;
               } else {
                  if (var6) {
                     return 3;
                  }

                  return var10 ? 1 : 10;
               }
            case 2:
               if (var1 == 3) {
                  return var7 ? 8 : 10;
               }

               return var7 ? 4 : 10;
            case 3:
            case 4:
               if (var3) {
                  return 11;
               } else if (!var8 && var1 != 4) {
                  return 10;
               } else {
                  return switch (var1) {
                     case 1 -> var4 && var10 ? 1 : (var6 ? (var0 == 4 ? 3 : 5) : (var10 ? 1 : (var0 == 3 && !var9 ? 5 : 10)));
                     case 2 -> 6;
                     case 3 -> 2;
                     case 4 -> var6 ? 7 : 10;
                     default -> 0;
                  };
               }
            default:
               return 0;
         }
      } else {
         return (var0 != 2 || var7) && (var0 != 1 || var3 || var6 || var10) ? 8 : 10;
      }
   }

   public static int x(
      int var0,
      int var1,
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
      boolean var12
   ) {
      int var13 = w(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      int var14 = var13 == 10 && var10 ? w(var0, var1, var2, var3, var4, true, true, true, var8, var9) : var13;
      if (j(var14) && var12) {
         return var11 ? 12 : var13;
      } else {
         return var13;
      }
   }

   public static int y(int var0) {
      byte var1 = 0;
      if (var0 == 1 || var0 == 3 || var0 == 4 || var0 == 5 || var0 == 6) {
         var1 |= 1;
      }

      if ((var1 & 1) != 0 || var0 == 7 || var0 == 2 || var0 == 8 || var0 == 9) {
         var1 |= 2;
      }

      if (var0 == 2 || var0 == 3 || var0 == 7 || var0 == 9) {
         var1 |= 4;
      }

      if ((var1 & 4) != 0 || var0 == 4) {
         var1 |= 8;
      }

      if ((var1 & 8) != 0 || var0 == 1) {
         var1 |= 16;
      }

      return var1;
   }

   public static boolean z(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var4 > var1 ? false : Math.abs(var0 - var3) + var1 - var4 + Math.abs(var2 - var5) <= 4;
   }

   public static int A(boolean var0, boolean var1, boolean var2, boolean var3) {
      boolean var4 = !var0 || !var1;
      if (!var4) {
         return var2 && !var3 ? 1 : 0;
      } else {
         return var3 && var1 && !var2 ? 0 : 1;
      }
   }

   public static int B(int var0, int var1, int var2) {
      if (var0 != 0 && var2 != 1 && var2 != 4) {
         return switch (var1) {
            case 0 -> 0;
            case 1, 2 -> 2;
            case 3, 5, 6 -> 3;
            case 4 -> 4;
            default -> var2;
         };
      } else {
         return var2;
      }
   }

   public static native int a(
      int var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9
   );

   public static native int b(
      int var0,
      int var1,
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
      boolean var12
   );

   public static native int c(int var0);

   public static native int d(int var0, boolean var1);

   public static native boolean e(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native int f(int var0, boolean var1);

   public static native boolean g(boolean var0, boolean var1, boolean var2);

   public static native boolean h(boolean var0, boolean var1, boolean var2);

   public static native int i(boolean var0, boolean var1, boolean var2, boolean var3);

   public static native boolean j(int var0, int var1, double var2);

   public static native int k(int var0, int var1, int var2);

   static {
      String[] var10000 = new String[1];
      _u("ׯԾݷ؎Зߟۉ܁ңд֣۞ԭܓ҃ڡСڠمהڣ", var10000, 0, 1, 1766791460);
      _s = var10000;
      P = _s[0];
}

}
