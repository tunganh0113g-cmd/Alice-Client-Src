package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.math.BigInteger;
import java.util.function.LongFunction;

public final class eH {
   public static final int a = 10;
   public static final int b = 8;
   public static final int c = 9;
   public static final int d = 6;
   public static final int e = 5;
   public static final int f = 65536;
   public static final int g = 4096;
   public static final int h = 4096;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   public static final int l = 3;
   public static final int m = 4;
   private static final String[] n = new String[]{"k", "M", "G", "T", "P", "E"};
   private static volatile boolean o;
private eH() {
   }

   public static boolean a() {
      return !o && dk.b();
   }

   private static void b(String var0, Throwable var1) {
      o = true;
      ReportOnce.report(var0, var1);
   }

   public static int c(long var0) {
      if (a()) {
         try {
            return ft.a(var0);
         } catch (LinkageError var3) {
            b("NativeMaterialLedger.clamp linkage", var3);
         } catch (RuntimeException var4) {
            ReportOnce.report("NativeMaterialLedger.clamp native", var4);
         }
      }

      return t(var0);
   }

   public static double d(long var0, long var2) {
      if (a()) {
         try {
            return ft.b(var0, var2);
         } catch (LinkageError var5) {
            b("NativeMaterialLedger.ratio linkage", var5);
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeMaterialLedger.ratio native", var6);
         }
      }

      return u(var0, var2);
   }

   public static int e(long var0, long var2, long var4) {
      if (a()) {
         try {
            return ft.c(var0, var2, var4);
         } catch (LinkageError var7) {
            b("NativeMaterialLedger.split linkage", var7);
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeMaterialLedger.split native", var8);
         }
      }

      return v(var0, var2, var4);
   }

   public static int f(int var0) {
      if (a()) {
         try {
            return ft.d(var0);
         } catch (LinkageError var2) {
            b("NativeMaterialLedger.rank linkage", var2);
         } catch (RuntimeException var3) {
            ReportOnce.report("NativeMaterialLedger.rank native", var3);
         }
      }

      return w(var0);
   }

   public static int g(long var0, long var2) {
      if (a()) {
         try {
            return ft.e(var0, var2);
         } catch (LinkageError var5) {
            b("NativeMaterialLedger.percentValue linkage", var5);
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeMaterialLedger.percentValue native", var6);
         }
      }

      return x(var0, var2);
   }

   public static boolean h(long[] var0, long[] var1, long var2, boolean var4, long[] var5, boolean var6, long[] var7) {
      int var8 = y(var0, var1, var5, var6, var7);
      if (var8 < 0) {
         return false;
      }

      if (a()) {
         try {
            if (a(var0, var1, var2, var4, var5, var6, var7)) {
               return true;
            }
         } catch (LinkageError var10) {
            b("NativeN12W2MaterialLedger.shareLayer linkage", var10);
         } catch (RuntimeException var11) {
            ReportOnce.report("NativeN12W2MaterialLedger.shareLayer native", var11);
         }
      }

      return z(var0, var1, var2, var4, var5, var6, var7);
   }

   public static boolean i(long var0, long var2, long var4, long[] var6) {
      if (var6 == null || var6.length < 10) {
         return false;
      }

      if (a()) {
         try {
            return b(var0, var2, var4, var6);
         } catch (LinkageError var8) {
            b("NativeN12W2MaterialLedger.allocateStep linkage", var8);
         } catch (RuntimeException var9) {
            ReportOnce.report("NativeN12W2MaterialLedger.allocateStep native", var9);
         }
      }

      return A(var0, var2, var4, var6);
   }

   public static boolean j(int var0, long[] var1, long[] var2, long[] var3, long[] var4, long[] var5, long[] var6, long[] var7, int[] var8) {
      if (var0 >= 0 && var0 <= 65536) {
         if (var7 == null || var7.length < 8) {
            return false;
         }

         if (var8 == null || var8.length < var0 * 9) {
            return false;
         }

         if (var0 == 0) {
            for (int var9 = 0; var9 < 8; var9++) {
               var7[var9] = 0L;
            }

            return true;
         } else {
            if (var1 == null || var2 == null || var3 == null || var4 == null || var5 == null || var6 == null) {
               return false;
            }

            if (var1.length < var0 || var2.length < var0 || var3.length < var0 || var4.length < var0 || var5.length < var0 || var6.length < var0) {
               return false;
            }

            if (a()) {
               try {
                  return c(var0, var1, var2, var3, var4, var5, var6, var7, var8);
               } catch (LinkageError var10) {
                  b("NativeN12W2MaterialLedger.computeRowsBatch linkage", var10);
               } catch (RuntimeException var11) {
                  ReportOnce.report("NativeN12W2MaterialLedger.computeRowsBatch native", var11);
               }
            }

            return B(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         }
      } else {
         return false;
      }
   }

   public static boolean k(long var0, int var2, long[] var3) {
      if (var3 == null || var3.length < 2) {
         return false;
      }

      if (var2 <= 1 || var0 < var2) {
         return false;
      }

      if (a()) {
         try {
            return d(var0, var2, var3);
         } catch (LinkageError var5) {
            b("NativeN12W2MaterialLedger.stackParts linkage", var5);
         } catch (RuntimeException var6) {
            ReportOnce.report("NativeN12W2MaterialLedger.stackParts native", var6);
         }
      }

      return C(var0, var2, var3);
   }

   public static void l(long var0, long[] var2) {
      if (var2 != null && var2.length >= 5) {
         if (a()) {
            try {
               if (e(var0, var2)) {
                  return;
               }
            } catch (LinkageError var4) {
               b("NativeN12W2MaterialLedger.shortCountParts linkage", var4);
            } catch (RuntimeException var5) {
               ReportOnce.report("NativeN12W2MaterialLedger.shortCountParts native", var5);
            }
         }

         D(var0, var2);
      }
   }

   public static int m(int var0, int var1, int var2) {
      if (a()) {
         try {
            return f(var0, var1, var2);
         } catch (LinkageError var4) {
            b("NativeN12W2MaterialLedger.compareClosest linkage", var4);
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2MaterialLedger.compareClosest native", var5);
         }
      }

      return E(var0, var1, var2);
   }

   public static int n(int var0, int var1, int var2) {
      if (a()) {
         try {
            return g(var0, var1, var2);
         } catch (LinkageError var4) {
            b("NativeN12W2MaterialLedger.compareFocusFirst linkage", var4);
         } catch (RuntimeException var5) {
            ReportOnce.report("NativeN12W2MaterialLedger.compareFocusFirst native", var5);
         }
      }

      return F(var0, var1, var2);
   }

   public static int o(int var0, boolean var1, int var2, int var3, boolean var4, int var5) {
      if (a()) {
         try {
            return h(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError var7) {
            b("NativeN12W2MaterialLedger.compareOpenRows linkage", var7);
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2MaterialLedger.compareOpenRows native", var8);
         }
      }

      return G(var0, var1, var2, var3, var4, var5);
   }

   public static int p(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a()) {
         try {
            return i(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError var7) {
            b("NativeN12W2MaterialLedger.compareFocusRows linkage", var7);
         } catch (RuntimeException var8) {
            ReportOnce.report("NativeN12W2MaterialLedger.compareFocusRows native", var8);
         }
      }

      return H(var0, var1, var2, var3, var4, var5);
   }

   public static String q(long var0, long var2) {
      int var4 = g(var0, var2);
      return var4 + "%";
   }

   public static String r(long var0, int var2, LongFunction<String> var3) {
      long[] var4 = new long[2];
      if (!k(var0, var2, var4)) {
         return "";
      }

      long var5 = var4[0];
      long var7 = var4[1];
      String var9 = var3 != null ? (String)var3.apply(var5) : Long.toString(var5);
      return var7 == 0L ? var9 + "s" : var9 + "s+" + var7;
   }

   public static String s(long var0) {
      long[] var2 = new long[5];
      l(var0, var2);
      boolean var3 = var2[0] != 0L;
      if (var2[1] != 0L) {
         return (var3 ? "-" : "") + var2[2];
      }

      String var4 = var3 ? "-" : "";
      int var5 = (int)var2[4];
      String var6 = var5 >= 0 && var5 < n.length ? n[var5] : "";
      long var7 = var2[2];
      long var9 = var2[3];
      return var7 < 10L && var9 != 0L ? var4 + var7 + "," + var9 + var6 : var4 + var7 + var6;
   }

   public static int t(long var0) {
      return (int)Math.max(0L, Math.min(2147483647L, var0));
   }

   public static double u(long var0, long var2) {
      long var4 = var0 + var2;
      return var4 <= 0L ? 1.0 : (double)var0 / var4;
   }

   public static int v(long var0, long var2, long var4) {
      if (var0 <= 0L) {
         return 4;
      } else if (var2 >= var0) {
         return 0;
      } else if (var2 + var4 >= var0) {
         return 1;
      } else {
         return var2 + var4 > 0L ? 2 : 3;
      }
   }

   public static int w(int var0) {
      return switch (var0) {
         case 0 -> 3;
         case 1 -> 2;
         case 2 -> 1;
         case 3 -> 0;
         default -> 4;
      };
   }

   public static int x(long var0, long var2) {
      if (var2 <= 0L || var0 >= var2) {
         return 100;
      }

      if (var0 <= 0L) {
         return 0;
      }

      long var4 = var0 <= 92233720368547758L
         ? var0 * 100L / var2
         : BigInteger.valueOf(var0).multiply(BigInteger.valueOf(100L)).divide(BigInteger.valueOf(var2)).longValue();
      return (int)Math.min(99L, var4);
   }

   private static int y(long[] var0, long[] var1, long[] var2, boolean var3, long[] var4) {
      if (var0 != null && var1 != null && var2 != null) {
         int var5 = var0.length;
         if (var5 > 4096) {
            return -1;
         } else if (var1.length >= var5 * 4 && var2.length >= 6) {
            return !var3 || var4 != null && var4.length >= var5 * 5 ? var5 : -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static boolean z(long[] var0, long[] var1, long var2, boolean var4, long[] var5, boolean var6, long[] var7) {
      int var8 = y(var0, var1, var5, var6, var7);
      if (var8 < 0) {
         return false;
      }

      long var9 = 0L;
      long var11 = 0L;
      long var13 = 0L;
      long var15 = 0L;

      for (int var17 = 0; var17 < var8; var17++) {
         long var18 = var0[var17];
         int var20 = var17 * 4;
         long var21 = var1[var20 + 2];
         long var23 = var1[var20 + 3];
         long var25 = Math.min(var18, var21);
         long var27 = var18 - var25;
         long var29 = Math.min(var27, var23);
         var1[var20] += var18;
         var1[var20 + 2] = var21 - var25;
         var1[var20 + 3] = var23 - var29;
         long var31 = var27 - var29;
         var9 += var18;
         var11 += var25;
         var13 += var29;
         var15 += var31;
         if (var6) {
            int var33 = var17 * 5;
            var7[var33] = t(var18);
            var7[var33 + 1] = t(var25);
            var7[var33 + 2] = t(var29);
            var7[var33 + 3] = t(var31);
            var7[var33 + 4] = v(var18, var25, var29);
         }
      }

      var5[0] = var9;
      var5[1] = var2;
      var5[2] = var11;
      var5[3] = var13;
      var5[4] = var15;
      var5[5] = var4 ? 1L : 0L;
      return true;
   }

   public static boolean A(long var0, long var2, long var4, long[] var6) {
      long var7 = Math.min(var0, var2);
      long var9 = var2 - var7;
      long var11 = var0 - var7;
      long var13 = Math.min(var11, var4);
      long var15 = var4 - var13;
      long var17 = var11 - var13;
      int var19 = v(var0, var7, var13);
      var6[0] = var7;
      var6[1] = var13;
      var6[2] = var17;
      var6[3] = var9;
      var6[4] = var15;
      var6[5] = var19;
      var6[6] = t(var0);
      var6[7] = t(var7);
      var6[8] = t(var13);
      var6[9] = t(var17);
      return true;
   }

   public static boolean B(int var0, long[] var1, long[] var2, long[] var3, long[] var4, long[] var5, long[] var6, long[] var7, int[] var8) {
      long var9 = 0L;
      long var11 = 0L;
      long var13 = 0L;
      long var15 = 0L;
      int var17 = 0;
      int var18 = 0;
      int var19 = 0;
      int var20 = 0;

      for (int var21 = 0; var21 < var0; var21++) {
         long var22 = var1[var21];
         long var24 = var2[var21];
         long var26 = var3[var21];
         long var28 = var4[var21];
         long var30 = var5[var21];
         long var32 = var6[var21];
         long var34 = Math.min(var22, var24);
         long var36 = Math.min(var26, var22 - var34);
         long var38 = var22 - var34 - var36;
         int var40 = v(var22, var34, var36);
         int var41 = var21 * 9;
         var8[var41 + 0] = t(var22);
         var8[var41 + 1] = t(var28);
         var8[var41 + 2] = t(var24);
         var8[var41 + 3] = t(var26);
         var8[var41 + 4] = t(var30);
         var8[var41 + 5] = t(var36);
         var8[var41 + 6] = t(var38);
         var8[var41 + 7] = t(var32);
         var8[var41 + 8] = var40;
         var9 += var22;
         var11 += var28;
         var13 += var36;
         var15 += var38;
         switch (var40) {
            case 0:
               var17++;
               break;
            case 1:
               var18++;
               break;
            case 2:
               var19++;
               break;
            case 3:
               var20++;
         }
      }

      var7[0] = var9;
      var7[1] = var11;
      var7[2] = var13;
      var7[3] = var15;
      var7[4] = var17;
      var7[5] = var18;
      var7[6] = var19;
      var7[7] = var20;
      return true;
   }

   public static boolean C(long var0, int var2, long[] var3) {
      if (var2 > 1 && var0 >= var2) {
         var3[0] = var0 / var2;
         var3[1] = var0 % var2;
         return true;
      } else {
         return false;
      }
   }

   public static void D(long var0, long[] var2) {
      boolean var3 = var0 < 0L;
      long var4 = var0 < 0L ? (var0 == Long.MIN_VALUE ? Long.MAX_VALUE : -var0) : var0;
      var2[0] = var3 ? 1L : 0L;
      if (var4 < 1000L) {
         var2[1] = 1L;
         var2[2] = var4;
         var2[3] = 0L;
         var2[4] = 0L;
      } else {
         var2[1] = 0L;
         long var6 = 1000L;

         int var8;
         for (var8 = 0; var8 < n.length - 1 && var4 / var6 >= 1000L; var8++) {
            var6 *= 1000L;
         }

         long var9 = var4 / var6;
         long var11 = var4 / (var6 / 10L) % 10L;
         var2[2] = var9;
         var2[3] = var11;
         var2[4] = var8;
      }
   }

   public static int E(int var0, int var1, int var2) {
      if (var2 == Integer.MIN_VALUE) {
         return Integer.compare(var0, var1);
      }

      long var3 = Math.abs((long)var0 - var2);
      long var5 = Math.abs((long)var1 - var2);
      int var7 = Long.compare(var3, var5);
      return var7 != 0 ? var7 : Integer.compare(var0, var1);
   }

   public static int F(int var0, int var1, int var2) {
      if (var2 == Integer.MIN_VALUE) {
         return Integer.compare(var0, var1);
      }

      boolean var3 = var0 != var2;
      boolean var4 = var1 != var2;
      int var5 = Boolean.compare(var3, var4);
      return var5 != 0 ? var5 : Integer.compare(var0, var1);
   }

   public static int G(int var0, boolean var1, int var2, int var3, boolean var4, int var5) {
      int var6 = Integer.compare(w(var0), w(var3));
      if (var6 == 0) {
         var6 = Boolean.compare(!var1, !var4);
      }

      if (var6 == 0) {
         var6 = Integer.compare(var5, var2);
      }

      return var6;
   }

   public static int H(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Integer.compare(w(var0), w(var3));
      if (var6 == 0) {
         var6 = Integer.compare(var4, var1);
      }

      if (var6 == 0) {
         var6 = Integer.compare(var5, var2);
      }

      return var6;
   }

   public static int I(long var0) {
      return ft.a(var0);
   }

   public static double J(long var0, long var2) {
      return ft.b(var0, var2);
   }

   public static int K(long var0, long var2, long var4) {
      return ft.c(var0, var2, var4);
   }

   public static int L(int var0) {
      return ft.d(var0);
   }

   public static int M(long var0, long var2) {
      return ft.e(var0, var2);
   }

   public static boolean N(long[] var0, long[] var1, long var2, boolean var4, long[] var5, boolean var6, long[] var7) {
      return a(var0, var1, var2, var4, var5, var6, var7);
   }

   public static boolean O(long var0, long var2, long var4, long[] var6) {
      return b(var0, var2, var4, var6);
   }

   public static boolean P(int var0, long[] var1, long[] var2, long[] var3, long[] var4, long[] var5, long[] var6, long[] var7, int[] var8) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean Q(long var0, int var2, long[] var3) {
      return d(var0, var2, var3);
   }

   public static boolean R(long var0, long[] var2) {
      return e(var0, var2);
   }

   public static int S(int var0, int var1, int var2) {
      return f(var0, var1, var2);
   }

   public static int T(int var0, int var1, int var2) {
      return g(var0, var1, var2);
   }

   public static int U(int var0, boolean var1, int var2, int var3, boolean var4, int var5) {
      return h(var0, var1, var2, var3, var4, var5);
   }

   public static int V(int var0, int var1, int var2, int var3, int var4, int var5) {
      return i(var0, var1, var2, var3, var4, var5);
   }

   private static native boolean a(long[] var0, long[] var1, long var2, boolean var4, long[] var5, boolean var6, long[] var7);

   private static native boolean b(long var0, long var2, long var4, long[] var6);

   private static native boolean c(int var0, long[] var1, long[] var2, long[] var3, long[] var4, long[] var5, long[] var6, long[] var7, int[] var8);

   private static native boolean d(long var0, int var2, long[] var3);

   private static native boolean e(long var0, long[] var2);

   private static native int f(int var0, int var1, int var2);

   private static native int g(int var0, int var1, int var2);

   private static native int h(int var0, boolean var1, int var2, int var3, boolean var4, int var5);

   private static native int i(int var0, int var1, int var2, int var3, int var4, int var5);

}
