package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class Y {
   public static final int a = 4096;
   public static final int b = 1024;
   public static final int c = 64;
   private static final String d;
   private static final AtomicBoolean e = new AtomicBoolean();
private Y() {
   }

   public static boolean a() {
      return dk.b() && !e.get();
   }

   private static void b(LinkageError var0) {
      e.set(true);
      ReportOnce.report("n12_night_holes.native", var0);
   }

   public static boolean c(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6) && Double.isFinite(var8) && Double.isFinite(var10)) {
         int var12 = (int)Math.floor(var0);
         int var13 = (int)Math.floor(var6);
         int var14 = (int)Math.floor(var4);
         int var15 = (int)Math.floor(var10);
         if (var13 >= var12 && var15 >= var14) {
            long var16 = (long)var13 - var12 + 1L;
            long var18 = (long)var15 - var14 + 1L;
            return var16 <= 64L && var18 <= 64L && var16 * var18 <= 4096L;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean d(int[] var0) {
      if (var0 != null && var0.length >= 3 && (var0.length - 1 & 1) == 0) {
         int var1 = var0.length - 1 >>> 1;
         return var1 >= 1 && var1 <= 4096;
      } else {
         return false;
      }
   }

   public static int[] e(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14) {
      if (!a() || !c(var0, var2, var4, var6, var8, var10)) {
         return null;
      }

      if (var12 != 0 && var12 != 1 && var12 != 2) {
         return null;
      }

      try {
         int[] var15 = a(var0, var2, var4, var6, var8, var10, var12, var13, var14);
         if (d(var15)) {
            return var15;
         }

         ReportOnce.report("n12_night_holes.native.computeFeetYAndBaseBlacklist.result", new IllegalStateException("invalid native base blacklist result"));
         return null;
      } catch (LinkageError var16) {
         b(var16);
         return null;
      } catch (IllegalArgumentException var17) {
         ReportOnce.report("n12_night_holes.native.computeFeetYAndBaseBlacklist", var17);
         return null;
      }
   }

   public static boolean f(int[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         if ((var0.length & 1) == 0 && (var1.length & 3) == 0) {
            int var2 = var0.length >>> 1;
            int var3 = var1.length >>> 2;
            if (var2 <= 4096 && var3 <= 1024) {
               long var4 = var2;

               for (byte var6 = 0; var6 < var1.length; var6 += 4) {
                  int var7 = var1[var6];
                  int var8 = var1[var6 + 1];
                  int var9 = var1[var6 + 2];
                  int var10 = var1[var6 + 3];
                  if (var8 >= var7 && var10 >= var9) {
                     long var11 = (long)var8 - var7 + 1L;
                     long var13 = (long)var10 - var9 + 1L;
                     if (var11 > 64L || var13 > 64L) {
                        return false;
                     }

                     var4 += var11 * var13;
                     if (var4 > 4096L) {
                        return false;
                     }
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

   public static int[] g(int[] var0, int[] var1) {
      if (a() && f(var0, var1)) {
         try {
            int[] var2 = b(var0, var1);
            if (var2 != null && (var2.length & 1) == 0 && var2.length >>> 1 <= 4096) {
               return var2;
            }

            ReportOnce.report("n12_night_holes.native.expandBlacklistSpans.result", new IllegalStateException("invalid native expanded blacklist result"));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("n12_night_holes.native.expandBlacklistSpans", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean h(int[] var0) {
      return var0 != null && (var0.length & 1) == 0 && var0.length >>> 1 <= 4096;
   }

   public static int[] i(int[] var0) {
      if (a() && h(var0)) {
         try {
            int[] var1 = c(var0);
            if (var1 != null && (var1.length & 1) == 0 && var1.length >>> 1 <= 16384) {
               return var1;
            }

            ReportOnce.report("n12_night_holes.native.buildPerimeterCandidates.result", new IllegalStateException("invalid native perimeter candidates result"));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("n12_night_holes.native.buildPerimeterCandidates", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean j(int[] var0, int[] var1, byte[] var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      if (var0 != null && var1 != null && var2 != null) {
         if ((var0.length & 1) == 0 && (var1.length & 1) == 0) {
            int var15 = var0.length >>> 1;
            int var16 = var1.length >>> 1;
            if (var15 <= 4096 && var16 <= 16384 && var2.length == var16) {
               for (byte var20 : var2) {
                  if (var20 != 0 && var20 != 1) {
                     return false;
                  }
               }

               return Double.isFinite(var3)
                  && Double.isFinite(var5)
                  && Double.isFinite(var7)
                  && Double.isFinite(var9)
                  && Double.isFinite(var11)
                  && Double.isFinite(var13);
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

   public static int[] k(
      int[] var0,
      int var1,
      boolean var2,
      boolean var3,
      int[] var4,
      byte[] var5,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16
   ) {
      if (a() && j(var0, var4, var5, var6, var8, var10, var12, var14, var16)) {
         try {
            int[] var18 = d(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12, var14, var16);
            if (var18 != null && var18.length % 3 == 0) {
               return var18;
            }

            ReportOnce.report("n12_night_holes.native.finalizeFeetPositions.result", new IllegalStateException("invalid native finalized feet positions result"));
            return null;
         } catch (LinkageError var19) {
            b(var19);
            return null;
         } catch (IllegalArgumentException var20) {
            ReportOnce.report("n12_night_holes.native.finalizeFeetPositions", var20);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean l(double var0, double var2, double var4, double var6) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6)) {
         int var8 = (int)Math.floor(var0);
         double var9 = Math.ceil(var4);
         int var11 = (int)Math.floor(var2);
         double var12 = Math.ceil(var6);
         if (!(var8 >= var9) && !(var11 >= var12)) {
            double var14 = var9 - var8;
            double var16 = var12 - var11;
            return var14 <= 64.0 && var16 <= 64.0 && var14 * var16 <= 4096.0;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static int[] m(int var0, int var1, int var2, double var3, double var5, double var7, double var9) {
      if (a() && l(var3, var5, var7, var9)) {
         try {
            int[] var11 = e(var0, var1, var2, var3, var5, var7, var9);
            if (var11 != null && var11.length >= 3 && var11.length % 3 == 0 && var11.length / 3 <= 4096) {
               return var11;
            }

            ReportOnce.report("n12_night_holes.native.occupiedFloorCells.result", new IllegalStateException("invalid native occupied floor cells result"));
            return null;
         } catch (LinkageError var12) {
            b(var12);
            return null;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("n12_night_holes.native.occupiedFloorCells", var13);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean n(int[] var0, int[] var1, byte[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         if (var0.length % 3 != 0) {
            return false;
         }

         int var3 = var0.length / 3;
         if (var3 <= 4096 && var1.length == var3 && var2.length == var3) {
            int var4 = 0;

            while (var4 < var3) {
               int var5 = var1[var4];
               if (var5 >= 2 && var5 <= 5) {
                  byte var6 = var2[var4];
                  if (var6 >= 0 && var6 <= 2) {
                     var4++;
                     continue;
                  }

                  return false;
               }

               return false;
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int[] o(int[] var0, int[] var1, byte[] var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (a() && n(var0, var1, var2)) {
         try {
            int[] var8 = f(var0, var1, var2, var3, var4, var5, var6, var7);
            if (var8 != null && var8.length % 3 == 0) {
               return var8;
            }

            ReportOnce.report("n12_night_holes.native.buildTrapPositions.result", new IllegalStateException("invalid native trap positions result"));
            return null;
         } catch (LinkageError var9) {
            b(var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("n12_night_holes.native.buildTrapPositions", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] p(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14) {
      return a(var0, var2, var4, var6, var8, var10, var12, var13, var14);
   }

   public static int[] q(int[] var0, int[] var1) {
      return b(var0, var1);
   }

   public static int[] r(int[] var0) {
      return c(var0);
   }

   public static int[] s(
      int[] var0,
      int var1,
      boolean var2,
      boolean var3,
      int[] var4,
      byte[] var5,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16
   ) {
      return d(var0, var1, var2, var3, var4, var5, var6, var8, var10, var12, var14, var16);
   }

   public static int[] t(int var0, int var1, int var2, double var3, double var5, double var7, double var9) {
      return e(var0, var1, var2, var3, var5, var7, var9);
   }

   public static int[] u(int[] var0, int[] var1, byte[] var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      return f(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static native int[] a(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14);

   public static native int[] b(int[] var0, int[] var1);

   public static native int[] c(int[] var0);

   public static native int[] d(
      int[] var0,
      int var1,
      boolean var2,
      boolean var3,
      int[] var4,
      byte[] var5,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16
   );

   public static native int[] e(int var0, int var1, int var2, double var3, double var5, double var7, double var9);

   public static native int[] f(int[] var0, int[] var1, byte[] var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7);

   static {
      String[] var10000 = new String[1];
      _u("ۥՍыٕнـߓԗڦܩѽުѠސޘлѨۮثЍіߖ۞", var10000, 0, 1, -1084888476);
      _s = var10000;
      d = _s[0];
}

}
