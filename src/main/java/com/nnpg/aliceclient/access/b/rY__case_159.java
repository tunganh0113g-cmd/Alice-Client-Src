package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class rY {
   public static final int a = 12;
   public static final int b = 72;
   public static final int c = 6;
   public static final int d = 4096;
   public static final byte e = 0;
   public static final byte f = 1;
   public static final byte g = 2;
   public static final byte h = 3;
   public static final byte i = 4;
   private static volatile boolean j;
private rY() {
   }

   public static boolean a() {
      return !j && dk.b();
   }

   private static void b(LinkageError var0) {
      j = true;
      ReportOnce.report("NativeN12MachineProduct.linkage", var0);
   }

   public static boolean c(byte[] var0) {
      return var0 != null && var0.length == 72 && e(var0);
   }

   public static boolean d(byte[] var0) {
      return var0 != null && var0.length == 6;
   }

   private static boolean e(byte[] var0) {
      for (byte var4 : var0) {
         if (var4 < 0 || var4 > 4) {
            return false;
         }
      }

      return true;
   }

   public static int f(byte[] var0) {
      if (a() && c(var0)) {
         try {
            int var1 = a(var0);
            return var1 != 0 && var1 != 1 ? -1 : var1;
         } catch (LinkageError var2) {
            b(var2);
            return -1;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12MachineProduct.inPushLane", var3);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int g(byte[] var0) {
      if (a() && d(var0)) {
         try {
            int var1 = b(var0);
            return var1 != 0 && var1 != 1 ? -1 : var1;
         } catch (LinkageError var2) {
            b(var2);
            return -1;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12MachineProduct.holdsFluid", var3);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static byte[] h(byte[] var0, byte[] var1) {
      if (!a() || var0 == null || var1 == null) {
         return null;
      }

      if (var0.length == 0 && var1.length == 0) {
         return new byte[0];
      }

      if (var0.length % 72 == 0 && var1.length % 6 == 0) {
         int var2 = var0.length / 72;
         if (var2 <= 4096 && var1.length / 6 == var2 && e(var0)) {
            try {
               byte[] var3 = c(var0, var1);
               if (var3 != null && var3.length == var2 * 2) {
                  for (byte var7 : var3) {
                     if (var7 != 0 && var7 != 1) {
                        return null;
                     }
                  }

                  return var3;
               } else {
                  return null;
               }
            } catch (LinkageError var8) {
               b(var8);
               return null;
            } catch (IllegalArgumentException var9) {
               ReportOnce.report("NativeN12MachineProduct.batch", var9);
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static int i(byte[] var0) {
      return a(var0);
   }

   public static int j(byte[] var0) {
      return b(var0);
   }

   public static byte[] k(byte[] var0, byte[] var1) {
      return c(var0, var1);
   }

   private static native int a(byte[] var0);

   private static native int b(byte[] var0);

   private static native byte[] c(byte[] var0, byte[] var1);

}
