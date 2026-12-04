package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class uY {
   public static final long a = 1000L;
   public static final int b = 32;
   public static final int c = 65536;
   private static final String d;
   private static final AtomicBoolean e = new AtomicBoolean(false);
private uY() {
   }

   public static boolean a() {
      return !e.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      e.set(true);
      ReportOnce.report("NativeN12CrystalGuard." + var0, var1);
   }

   public static boolean c(long[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static boolean d(long[] var0) {
      return var0 != null && var0.length <= 32;
   }

   public static boolean e(int var0, int var1) {
      return var0 >= 0 && var0 <= var1;
   }

   public static boolean f(int[] var0, int var1, int var2) {
      return var0 != null && var0.length == 3 && e(var0[0], var1) && e(var0[1], var2) && (var0[2] == 0 || var0[2] == 1);
   }

   public static boolean g(int var0, int var1) {
      if (var1 < 0 || var1 > 32) {
         return false;
      }

      if (var1 == 32) {
         return true;
      }

      int var2 = (1 << var1) - 1;
      return (var0 & ~var2) == 0;
   }

   public static int h(long[] var0, long var1) {
      if (a() && c(var0)) {
         try {
            int var3 = a(var0, var1);
            return e(var3, var0.length) ? var3 : -1;
         } catch (UnsatisfiedLinkError var4) {
            b("prunePrefixCount", var4);
            return -1;
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("NativeN12CrystalGuard.prunePrefixCount", var5);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] i(long[] var0, long[] var1, long var2, int var4, int var5) {
      if (a() && c(var0) && c(var1)) {
         try {
            int[] var6 = b(var0, var1, var2, var4, var5);
            return f(var6, var0.length, var1.length) ? var6 : null;
         } catch (UnsatisfiedLinkError var7) {
            b("pruneAndCheckAllows", var7);
            return null;
         } catch (LinkageError | RuntimeException var8) {
            ReportOnce.report("NativeN12CrystalGuard.pruneAndCheckAllows", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer j(long[] var0, int var1, int var2) {
      if (a() && d(var0)) {
         try {
            int var3 = c(var0, var1, var2);
            return g(var3, var0.length) ? var3 : null;
         } catch (UnsatisfiedLinkError var4) {
            b("expireUnconfirmedMask", var4);
            return null;
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("NativeN12CrystalGuard.expireUnconfirmedMask", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int k(long[] var0, long var1) {
      return a(var0, var1);
   }

   public static int[] l(long[] var0, long[] var1, long var2, int var4, int var5) {
      return b(var0, var1, var2, var4, var5);
   }

   public static int m(long[] var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   private static native int a(long[] var0, long var1);

   private static native int[] b(long[] var0, long[] var1, long var2, int var4, int var5);

   private static native int c(long[] var0, int var1, int var2);

   static {
      String[] var10000 = new String[1];
      _u("ߘݤұԘҘۈՅ\u0601ݏ݊\u05edӛӲ؇ߤЇԂߏӔڢ٢ߤ", var10000, 0, 1, 1891708247);
      _s = var10000;
      d = _s[0];
}

}
