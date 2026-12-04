package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class tz {
   public static final int a = 12;
   public static final int b = 14;
   public static final long c = 150000000L;
   public static final int d = 256;
   private static final String e;
   private static final AtomicBoolean f = new AtomicBoolean(false);
   private static volatile dl g;
private tz() {
   }

   public static void a(dl var0) {
      if (!cU.a()) {
         g = var0;
      }
   }

   public static boolean b() {
      return !f.get() && dk.b() || !cU.a() && g != null;
   }

   private static void c(String var0, UnsatisfiedLinkError var1) {
      f.set(true);
      ReportOnce.report("NativeN12ExpRepair." + var0, var1);
   }

   public static boolean d(long[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 <= 256 && var0.length >= var1 * 3;
   }

   public static Integer e(int var0, int var1, long var2) {
      if (!f.get() && dk.b()) {
         try {
            return a(var0, var1, var2);
         } catch (UnsatisfiedLinkError var5) {
            c("bottlesFor", var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12ExpRepair.bottlesFor", var6);
            return null;
         }
      } else {
         if (!cU.a()) {
            dl var4 = g;
            if (var4 != null) {
               return var4.bottlesFor(var0, var1, var2);
            }
         }

         return null;
      }
   }

   public static Integer f(long[] var0, int var1, int var2, long var3) {
      if (!d(var0, var1)) {
         return null;
      }

      if (!f.get() && dk.b()) {
         try {
            int var9 = b(var0, var1, var2, var3);
            return var9 >= 0 && var9 <= var1 ? var9 : null;
         } catch (UnsatisfiedLinkError var7) {
            c("settleAndExpire", var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12ExpRepair.settleAndExpire", var8);
            return null;
         }
      } else {
         if (!cU.a()) {
            dl var5 = g;
            if (var5 != null) {
               int var6 = var5.settleAndExpire(var0, var1, var2, var3);
               return var6 >= 0 && var6 <= var1 ? var6 : null;
            }
         }

         return null;
      }
   }

   private static native int a(int var0, int var1, long var2);

   private static native int b(long[] var0, int var1, int var2, long var3);

   static {
      String[] var10000 = new String[1];
      _u("ש؊ֈ݀ܒڂץݥߥݐز܊ӟ\u0530ܹفۓՈڞ", var10000, 0, 1, -62475443);
      _s = var10000;
      e = _s[0];
}

}
