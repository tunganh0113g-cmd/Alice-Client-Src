package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.Arrays;

public final class iu {
   public static final int a = 512;
   public static final int b = 256;
   public static final int c = 64;
   private static final long d = 1000000000L;
   private static final long e = 250000000L;
   private static volatile boolean f;
private iu() {
   }

   public static boolean a() {
      return !f && dk.b();
   }

   private static void b(LinkageError var0) {
      f = true;
      ReportOnce.report("NativeN12W2CombatStats.linkage", var0);
   }

   public static double c(double var0) {
      return Double.isFinite(var0) ? Math.max(0.0, Math.min(1000.0, var0)) : 0.0;
   }

   public static double d(double var0, double var2, double var4) {
      return Double.isFinite(var0) ? Math.max(var2, Math.min(var4, var0)) : var2;
   }

   public static double e(double var0) {
      return Double.isFinite(var0) && !(var0 < 0.0) ? Math.min(1.0, var0) : 0.0;
   }

   public static void f(
      long var0, long var2, double var4, double var6, double var8, double var10, double var12, long var14, double var16, double[] var18, long[] var19
   ) {
      var18[0] = var16;
      var18[1] = var12;
      var18[2] = 0.0;
      var19[0] = var14;
      if (var2 != 0L) {
         long var20 = var0 - var2;
         double var22 = var8 - var4;
         double var24 = var10 - var6;
         double var26 = Math.sqrt(var22 * var22 + var24 * var24);
         if (!Double.isFinite(var26) || var26 > 8.0) {
            var18[0] = 0.0;
            var18[1] = 0.0;
            var19[0] = 0L;
         } else if (var20 >= 0L && var20 <= 1000000000L) {
            double var28 = var12 + var26;
            long var30 = var14 + var20;
            if (var30 >= 250000000L) {
               var18[0] = d(var28 / (var30 / 1.0E9), 0.0, 40.0);
               var18[1] = 0.0;
               var18[2] = 1.0;
               var19[0] = 0L;
            } else {
               var18[1] = var28;
               var19[0] = var30;
            }
         } else {
            var18[1] = 0.0;
            var19[0] = 0L;
         }
      }
   }

   public static double g(int var0, int var1) {
      double var2 = Math.max(0.25, var1);
      return Math.min(1000.0, var0 / var2);
   }

   public static double h(double[] var0, int var1) {
      double var2 = 0.0;
      if (var0 != null) {
         for (double var7 : var0) {
            var2 += var7;
         }
      }

      double var9 = Math.max(0.25, var1);
      return Math.min(1000.0, Math.min(1000000.0, var2) / var9);
   }

   public static void i(double[] var0, double[] var1) {
      double var2 = 0.0;
      double var4 = 0.0;
      if (var0 != null) {
         for (double var9 : var0) {
            var2 += var9;
            var4 = Math.max(var4, var9);
         }
      }

      var1[0] = var0 != null && var0.length != 0 ? var2 / var0.length : 0.0;
      var1[1] = var4;
   }

   public static double j(long[] var0, double var1) {
      if (var0 != null && var0.length != 0) {
         long[] var3 = (long[])var0.clone();
         Arrays.sort(var3);
         double var4 = d(var1, 0.0, 1.0) * (var3.length - 1);
         int var6 = (int)Math.floor(var4);
         int var7 = (int)Math.ceil(var4);
         if (var6 == var7) {
            return var3[var6];
         }

         double var8 = var4 - var6;
         return var3[var6] + (var3[var7] - var3[var6]) * var8;
      } else {
         return -1.0;
      }
   }

   public static double k(double[] var0, double var1) {
      if (var0 != null && var0.length != 0) {
         long[] var3 = new long[var0.length];

         for (int var4 = 0; var4 < var0.length; var4++) {
            var3[var4] = Math.round(var0[var4]);
         }

         return j(var3, var1);
      } else {
         return -1.0;
      }
   }

   public static int l(int[] var0, int[] var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = Math.min(4, Math.min(var0.length, Math.min(var1.length, var2.length)));
         int var4 = 100;
         boolean var5 = false;

         for (int var6 = 0; var6 < var3; var6++) {
            if (var2[var6] != 0 && var0[var6] > 0) {
               var5 = true;
               int var7 = Math.max(0, var0[var6] - var1[var6]);
               var4 = Math.min(var4, var7 * 100 / var0[var6]);
            }
         }

         return var5 ? var4 : 0;
      } else {
         return 0;
      }
   }

   public static int m(long var0, int var2, int var3, int var4, long[] var5, int[] var6) {
      if (var5 != null && var6 != null) {
         int var7 = -1;
         long var8 = 0L;
         int var10 = Math.min(var5.length, var6.length / 3);

         for (int var11 = 0; var11 < var10; var11++) {
            if (var0 - var5[var11] <= 2000000000L
               && var6[var11 * 3] == var2
               && var6[var11 * 3 + 1] == var3
               && var6[var11 * 3 + 2] == var4
               && (var7 < 0 || var5[var11] < var8)) {
               var7 = var11;
               var8 = var5[var11];
            }
         }

         return var7;
      } else {
         return -1;
      }
   }

   public static void n(int var0, int var1, double var2, double var4, double var6, int var8, int var9, double[] var10) {
      double var11 = d(var2, 0.75, 1.5);
      if (var0 > 0 && var1 > 0) {
         var11 = Math.max(0.1, Math.min(var11, Math.min((double)var0 / var8, (double)var1 / var9)));
      }

      int var13 = Math.max(1, (int)Math.round(var8 * var11));
      int var14 = Math.max(1, (int)Math.round(var9 * var11));
      int var15 = Math.max(0, var0 - var13);
      int var16 = Math.max(0, var1 - var14);
      var10[0] = (int)Math.round(e(var4) * var15);
      var10[1] = (int)Math.round(e(var6) * var16);
      var10[2] = var13;
      var10[3] = var14;
      var10[4] = var11;
   }

   private static boolean o(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (Character.isSurrogate(var0.charAt(var1))) {
            return true;
         }
      }

      return false;
   }

   public static String p(String var0) {
      if (var0 != null && !var0.isBlank()) {
         return var0.length() <= 14 ? var0 : var0.substring(0, 13) + "\u2026";
      } else {
         return "Unknown";
      }
   }

   public static String q(double var0) {
      if (!Double.isFinite(var0)) {
         return "\u2014";
      }

      long var2 = Math.round(var0 * 10.0);
      long var4 = Math.abs(var2);
      return (var2 < 0L ? "-" : "") + var4 / 10L + "." + var4 % 10L;
   }

   public static String r(double var0) {
      if (Double.isFinite(var0) && !(var0 < 0.0)) {
         return var0 >= 1000.0 ? q(var0 / 1000.0) + "s" : Math.round(var0) + "ms";
      } else {
         return "\u2014";
      }
   }

   public static String s(long var0) {
      if (var0 < 0L) {
         return "\u2014";
      }

      double var2 = var0 / 1.0E9;
      return var2 < 10.0 ? q(var2) + "s" : Math.round(var2) + "s";
   }

   public static void t(
      long var0, long var2, double var4, double var6, double var8, double var10, double var12, long var14, double var16, double[] var18, long[] var19
   ) {
      if (var18 == null || var18.length < 3 || var19 == null || var19.length < 1) {
         throw new IllegalArgumentException("out length must be >= 3 and outNanos >= 1");
      }

      if (!a()) {
         f(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var19);
      } else {
         try {
            if (!a(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var19)) {
               f(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var19);
            }
         } catch (LinkageError var21) {
            b(var21);
            f(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var19);
         } catch (IllegalArgumentException var22) {
            ReportOnce.report("NativeN12W2CombatStats.stepMovement", var22);
            f(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var19);
         }
      }
   }

   public static double u(int var0, int var1) {
      if (!a()) {
         return g(var0, var1);
      }

      try {
         return b(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return g(var0, var1);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2CombatStats.countRate", var4);
         return g(var0, var1);
      }
   }

   public static double v(double[] var0, int var1) {
      if (var0 == null || var0.length > 512) {
         return h(var0, var1);
      }

      if (!a()) {
         return h(var0, var1);
      }

      try {
         return c(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return h(var0, var1);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2CombatStats.damageRate", var4);
         return h(var0, var1);
      }
   }

   public static void w(double[] var0, double[] var1) {
      if (var1 == null || var1.length < 2) {
         throw new IllegalArgumentException("out length must be >= 2");
      }

      if (var0 == null || var0.length > 512) {
         i(var0, var1);
      } else if (!a()) {
         i(var0, var1);
      } else {
         try {
            if (!d(var0, var1)) {
               i(var0, var1);
            }
         } catch (LinkageError var3) {
            b(var3);
            i(var0, var1);
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12W2CombatStats.sampleStats", var4);
            i(var0, var1);
         }
      }
   }

   public static double x(double[] var0, double var1) {
      if (var0 == null || var0.length > 512) {
         return k(var0, var1);
      }

      if (!a()) {
         return k(var0, var1);
      }

      try {
         return e(var0, var1);
      } catch (LinkageError var4) {
         b(var4);
         return k(var0, var1);
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2CombatStats.percentileDoubles", var5);
         return k(var0, var1);
      }
   }

   public static double y(long[] var0, double var1) {
      if (var0 == null || var0.length > 512) {
         return j(var0, var1);
      }

      if (!a()) {
         return j(var0, var1);
      }

      try {
         return f(var0, var1);
      } catch (LinkageError var4) {
         b(var4);
         return j(var0, var1);
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2CombatStats.percentileLongs", var5);
         return j(var0, var1);
      }
   }

   public static int z(int[] var0, int[] var1, int[] var2) {
      if (var0 == null || var1 == null || var2 == null || var0.length > 4 || var1.length > 4 || var2.length > 4) {
         return l(var0, var1, var2);
      }

      if (!a()) {
         return l(var0, var1, var2);
      }

      try {
         return g(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return l(var0, var1, var2);
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2CombatStats.armorPercent", var5);
         return l(var0, var1, var2);
      }
   }

   public static int A(long var0, int var2, int var3, int var4, long[] var5, int[] var6) {
      if (var5 == null || var6 == null || var5.length > 256 || var6.length > 768) {
         return m(var0, var2, var3, var4, var5, var6);
      }

      if (!a()) {
         return m(var0, var2, var3, var4, var5, var6);
      }

      try {
         return h(var0, var2, var3, var4, var5, var6);
      } catch (LinkageError var8) {
         b(var8);
         return m(var0, var2, var3, var4, var5, var6);
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("NativeN12W2CombatStats.matchPlace", var9);
         return m(var0, var2, var3, var4, var5, var6);
      }
   }

   public static void B(int var0, int var1, double var2, double var4, double var6, int var8, int var9, double[] var10) {
      if (var10 == null || var10.length < 5) {
         throw new IllegalArgumentException("out length must be >= 5");
      }

      if (!a()) {
         n(var0, var1, var2, var4, var6, var8, var9, var10);
      } else {
         try {
            if (!i(var0, var1, var2, var4, var6, var8, var9, var10)) {
               n(var0, var1, var2, var4, var6, var8, var9, var10);
            }
         } catch (LinkageError var12) {
            b(var12);
            n(var0, var1, var2, var4, var6, var8, var9, var10);
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("NativeN12W2CombatStats.placePanel", var13);
            n(var0, var1, var2, var4, var6, var8, var9, var10);
         }
      }
   }

   public static String C(String var0) {
      if (var0 == null || var0.length() <= 64 && !o(var0)) {
         if (!a()) {
            return p(var0);
         }

         try {
            String var1 = j(var0);
            return var1 != null ? var1 : p(var0);
         } catch (LinkageError var2) {
            b(var2);
            return p(var0);
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12W2CombatStats.shortName", var3);
            return p(var0);
         }
      } else {
         return p(var0);
      }
   }

   public static String D(double var0) {
      if (!a()) {
         return q(var0);
      }

      try {
         String var2 = k(var0);
         return var2 != null ? var2 : q(var0);
      } catch (LinkageError var3) {
         b(var3);
         return q(var0);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2CombatStats.formatOne", var4);
         return q(var0);
      }
   }

   public static String E(double var0) {
      if (!a()) {
         return r(var0);
      }

      try {
         String var2 = l(var0);
         return var2 != null ? var2 : r(var0);
      } catch (LinkageError var3) {
         b(var3);
         return r(var0);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2CombatStats.formatMs", var4);
         return r(var0);
      }
   }

   public static String F(long var0) {
      if (!a()) {
         return s(var0);
      }

      try {
         String var2 = m(var0);
         return var2 != null ? var2 : s(var0);
      } catch (LinkageError var3) {
         b(var3);
         return s(var0);
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2CombatStats.formatAge", var4);
         return s(var0);
      }
   }

   public static boolean G(
      long var0, long var2, double var4, double var6, double var8, double var10, double var12, long var14, double var16, double[] var18, long[] var19
   ) {
      return a(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var19);
   }

   public static double H(int var0, int var1) {
      return b(var0, var1);
   }

   public static double I(double[] var0, int var1) {
      return c(var0, var1);
   }

   public static boolean J(double[] var0, double[] var1) {
      return d(var0, var1);
   }

   public static double K(double[] var0, double var1) {
      return e(var0, var1);
   }

   public static double L(long[] var0, double var1) {
      return f(var0, var1);
   }

   public static int M(int[] var0, int[] var1, int[] var2) {
      return g(var0, var1, var2);
   }

   public static int N(long var0, int var2, int var3, int var4, long[] var5, int[] var6) {
      return h(var0, var2, var3, var4, var5, var6);
   }

   public static boolean O(int var0, int var1, double var2, double var4, double var6, int var8, int var9, double[] var10) {
      return i(var0, var1, var2, var4, var6, var8, var9, var10);
   }

   public static String P(String var0) {
      return j(var0);
   }

   public static String Q(double var0) {
      return k(var0);
   }

   public static String R(double var0) {
      return l(var0);
   }

   public static String S(long var0) {
      return m(var0);
   }

   private static native boolean a(
      long var0, long var2, double var4, double var6, double var8, double var10, double var12, long var14, double var16, double[] var18, long[] var19
   );

   private static native double b(int var0, int var1);

   private static native double c(double[] var0, int var1);

   private static native boolean d(double[] var0, double[] var1);

   private static native double e(double[] var0, double var1);

   private static native double f(long[] var0, double var1);

   private static native int g(int[] var0, int[] var1, int[] var2);

   private static native int h(long var0, int var2, int var3, int var4, long[] var5, int[] var6);

   private static native boolean i(int var0, int var1, double var2, double var4, double var6, int var8, int var9, double[] var10);

   private static native String j(String var0);

   private static native String k(double var0);

   private static native String l(double var0);

   private static native String m(long var0);

}
