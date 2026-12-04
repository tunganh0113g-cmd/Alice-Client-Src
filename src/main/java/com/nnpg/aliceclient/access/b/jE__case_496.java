package com.nnpg.aliceclient.access.b;

import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class jE {
   public static final int a = 64;
   public static final int b = -1;
   public static final int c = 0;
   public static final int d = 1;
   public static final int e = 2;
   public static final int f = 3;
   public static final int g = 4;
   public static final int h = 5;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   private static final Logger l = System.getLogger("ALICE Access/NativeN12StorageEsp");
   private static volatile boolean m;
   private static final AtomicBoolean n = new AtomicBoolean(false);
   private static final AtomicBoolean o = new AtomicBoolean(false);
   private static final AtomicReference<Throwable> p = new AtomicReference<>();
private jE() {
   }

   public static boolean a() {
      return !m && dk.b();
   }

   public static Throwable b() {
      return p.get() == null ? null : p.getAndSet(null);
   }

   public static boolean c(int var0, double var1, byte[] var3, double[] var4) {
      if (var4 != null && var4.length >= 1 && a() && f(var0, var3)) {
         try {
            var4[0] = a(var0, var1, var3);
            return true;
         } catch (LinkageError var6) {
            k(var6);
            return false;
         } catch (RuntimeException var7) {
            l(var7);
            return false;
         }
      } else {
         return false;
      }
   }

   public static double[] d(double var0, double var2, double var4, boolean var6, int var7) {
      if (a() && g(var7)) {
         try {
            double[] var8 = b(var0, var2, var4, var6, var7);
            if (!h(var8)) {
               l(new IllegalStateException("invalid chestBounds native output"));
               return null;
            } else {
               return var8;
            }
         } catch (LinkageError var9) {
            k(var9);
            return null;
         } catch (RuntimeException var10) {
            l(var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] e(int var0, int var1, int var2, int var3, int var4) {
      if (a() && i(var3, var4)) {
         try {
            int[] var5 = c(var0, var1, var2, var3, var4);
            if (!j(var5)) {
               l(new IllegalStateException("invalid otherChestHalf native output"));
               return null;
            } else {
               return var5;
            }
         } catch (LinkageError var6) {
            k(var6);
            return null;
         } catch (RuntimeException var7) {
            l(var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean f(int var0, byte[] var1) {
      if (var1 != null && var0 <= 64) {
         if (var0 <= 0) {
            return var1.length == 0;
         }

         int var2 = 2 * var0 + 1;
         if (var1.length != var2 * var2) {
            return false;
         }

         for (byte var6 : var1) {
            if (var6 != 0 && var6 != 1) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean g(int var0) {
      return var0 >= -1 && var0 <= 5;
   }

   public static boolean h(double[] var0) {
      return var0 != null && var0.length == 6;
   }

   public static boolean i(int var0, int var1) {
      return var0 >= 2 && var0 <= 5 && (var1 == 1 || var1 == 2);
   }

   public static boolean j(int[] var0) {
      return var0 != null && var0.length == 3;
   }

   private static void k(LinkageError var0) {
      m = true;
      p.compareAndSet(null, var0);
      if (n.compareAndSet(false, true)) {
         l.log(Level.WARNING, "NativeN12StorageEsp export unavailable; latching Java fallback", var0);
      }
   }

   private static void l(RuntimeException var0) {
      p.compareAndSet(null, var0);
      if (o.compareAndSet(false, true)) {
         l.log(Level.WARNING, "NativeN12StorageEsp native call failed; using Java fallback", var0);
      }
   }

   public static double m(int var0, double var1, byte[] var3) {
      return a(var0, var1, var3);
   }

   public static double[] n(double var0, double var2, double var4, boolean var6, int var7) {
      return b(var0, var2, var4, var6, var7);
   }

   public static int[] o(int var0, int var1, int var2, int var3, int var4) {
      return c(var0, var1, var2, var3, var4);
   }

   public static native double a(int var0, double var1, byte[] var3);

   public static native double[] b(double var0, double var2, double var4, boolean var6, int var7);

   public static native int[] c(int var0, int var1, int var2, int var3, int var4);

}
