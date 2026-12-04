package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class qR {
   public static final int a = 65536;
   private static volatile boolean b;
private qR() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12MachineEvents.linkage", var0);
   }

   public static boolean c(long[] var0, int[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         return var4 <= 65536 && var1.length == var4 && var2.length == var4 && var3.length == var4;
      } else {
         return false;
      }
   }

   public static int[] d(long var0, int var2, int var3, int var4, long var5, double var7, long[] var9, int[] var10, int[] var11, int[] var12) {
      if (a() && c(var9, var10, var11, var12)) {
         try {
            int[] var13 = a(var0, var2, var3, var4, var5, var7, var9, var10, var11, var12);
            if (var13 != null && var13.length <= var9.length) {
               int var14 = -1;

               for (int var18 : var13) {
                  if (var18 <= var14 || var18 >= var9.length) {
                     return null;
                  }

                  var14 = var18;
               }

               return var13;
            } else {
               return null;
            }
         } catch (LinkageError var19) {
            b(var19);
            return null;
         } catch (IllegalArgumentException var20) {
            ReportOnce.report("NativeN12MachineEvents.near", var20);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int e(long[] var0, long var1, int var3, long var4) {
      if (!a() || var0 == null || var0.length != 2) {
         return -1;
      }

      if (var0[1] >= -2147483648L && var0[1] <= 2147483647L) {
         long var6 = var0[0];
         long var8 = var0[1];

         try {
            int var10 = b(var0, var1, var3, var4);
            if (var10 != 0 && var10 != 1) {
               var0[0] = var6;
               var0[1] = var8;
               return -1;
            }

            if (var0[1] >= -2147483648L && var0[1] <= 2147483647L) {
               return var10;
            }

            var0[0] = var6;
            var0[1] = var8;
            return -1;
         } catch (LinkageError var11) {
            var0[0] = var6;
            var0[1] = var8;
            b(var11);
            return -1;
         } catch (IllegalArgumentException var12) {
            var0[0] = var6;
            var0[1] = var8;
            ReportOnce.report("NativeN12MachineEvents.allowTrace", var12);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] f(long var0, int var2, int var3, int var4, long var5, double var7, long[] var9, int[] var10, int[] var11, int[] var12) {
      return a(var0, var2, var3, var4, var5, var7, var9, var10, var11, var12);
   }

   public static int g(long[] var0, long var1, int var3, long var4) {
      return b(var0, var1, var3, var4);
   }

   private static native int[] a(long var0, int var2, int var3, int var4, long var5, double var7, long[] var9, int[] var10, int[] var11, int[] var12);

   private static native int b(long[] var0, long var1, int var3, long var4);

}
