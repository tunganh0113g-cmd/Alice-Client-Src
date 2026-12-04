package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class df {
   public static final int a = 65536;
   public static final int b = 11;
   public static final int c = 15;
   public static final int d = 14;
   public static final int e = 2;
   public static final int f = 3;
   public static final int g = 1;
   public static final int h = 0;
   public static final int i = 1;
   public static final int j = 2;
   public static final int k = 3;
   public static final int l = 4;
   private static volatile boolean m;
private df() {
   }

   public static boolean a() {
      return !m && dk.b();
   }

   private static void b(LinkageError var0) {
      m = true;
      ReportOnce.report("NativeN12MachineFacts.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 == 11 || var0 == 15 || var0 == 14 || var0 == 2 || var0 == 3;
   }

   public static int d(boolean var0, boolean var1, boolean var2, int var3) {
      if (!a()) {
         return -1;
      }

      try {
         int var4 = a(var0, var1, var2, var3);
         return c(var4) ? var4 : -1;
      } catch (LinkageError var5) {
         b(var5);
         return -1;
      }
   }

   public static boolean e(byte[] var0, byte[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         return var4 <= 65536 && var1.length == var4 && var2.length == var4 && var3.length == var4;
      } else {
         return false;
      }
   }

   public static int[] f(byte[] var0, byte[] var1, int[] var2, int[] var3, long[] var4, byte[] var5, int[] var6, byte[] var7, byte[] var8) {
      if (a() && e(var0, var1, var2, var3)) {
         if (var4 == null || var5 == null || var4.length != var5.length) {
            return null;
         }

         if (var4.length <= 65536 && var6 != null && var6.length == 1) {
            int var9 = var6[0];
            if (var9 >= 0 && var9 <= var4.length) {
               int var10 = var0.length;
               if (var7 != null && var8 != null && var7.length == var10 && var8.length == var10) {
                  try {
                     int[] var11 = b(var0, var1, var2, var3, var4, var5, var6, var7, var8);
                     if (var11 != null && var11.length == var10) {
                        int var12 = var6[0];
                        if (var12 >= var9 && var12 <= var4.length) {
                           for (int var16 : var11) {
                              if (var16 < 0 || var16 > 4) {
                                 return null;
                              }
                           }

                           return var11;
                        } else {
                           return null;
                        }
                     } else {
                        return null;
                     }
                  } catch (LinkageError var17) {
                     b(var17);
                     return null;
                  } catch (IllegalArgumentException var18) {
                     ReportOnce.report("NativeN12MachineFacts.gate", var18);
                     return null;
                  }
               } else {
                  return null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static int g(boolean var0, boolean var1, boolean var2, int var3) {
      return a(var0, var1, var2, var3);
   }

   public static int[] h(byte[] var0, byte[] var1, int[] var2, int[] var3, long[] var4, byte[] var5, int[] var6, byte[] var7, byte[] var8) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static native int a(boolean var0, boolean var1, boolean var2, int var3);

   private static native int[] b(byte[] var0, byte[] var1, int[] var2, int[] var3, long[] var4, byte[] var5, int[] var6, byte[] var7, byte[] var8);

}
