package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class wa {
   public static final long a = 150L;
   public static final int b = 4096;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private wa() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   public static Long b(double var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var3) {
         h("moneyLimit", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12BlazeMoney.moneyLimit", var4);
         return null;
      }
   }

   public static Long c(long var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var3) {
         h("moneyForItems", var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12BlazeMoney.moneyForItems", var4);
         return null;
      }
   }

   public static boolean d(int[] var0, long[] var1) {
      if (var0 != null && var1 != null && var1.length >= 3 && var0.length <= 4096 && a()) {
         try {
            return c(var0, var1) != 0;
         } catch (LinkageError var3) {
            h("batchTotals", var3);
            return false;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12BlazeMoney.batchTotals", var4);
            return false;
         }
      } else {
         return false;
      }
   }

   public static long e(double var0) {
      if (Double.isFinite(var0) && !(var0 <= 0.0)) {
         double var2 = var0 * 1000000.0;
         return var2 >= 9.223372E18F ? Long.MAX_VALUE : Math.round(var2);
      } else {
         return 0L;
      }
   }

   public static long f(long var0) {
      if (var0 <= 0L) {
         return 0L;
      } else {
         return var0 > 61489146912365172L ? Long.MAX_VALUE : var0 * 150L;
      }
   }

   public static void g(int[] var0, long[] var1) {
      int var2 = 0;
      long var3 = 0L;
      if (var0 != null) {
         for (int var8 : var0) {
            if (var8 > 0) {
               var2++;
               var3 += var8;
            }
         }
      }

      var1[0] = var2;
      var1[1] = var3;
      var1[2] = f(var3);
   }

   private static void h(String var0, LinkageError var1) {
      if (d.compareAndSet(false, true)) {
         ReportOnce.report("NativeN12BlazeMoney." + var0, var1);
      }
   }

   public static long i(double var0) {
      return a(var0);
   }

   public static long j(long var0) {
      return b(var0);
   }

   public static int k(int[] var0, long[] var1) {
      return c(var0, var1);
   }

   private static native long a(double var0);

   private static native long b(long var0);

   private static native int c(int[] var0, long[] var1);

   static {
      String[] var10000 = new String[1];
      _u("ҚߌުؘڔٳЬҏߺӝދ٣֏֯ن߱ӑؿտߛ", var10000, 0, 1, 341151385);
      _s = var10000;
      c = _s[0];
}

}
