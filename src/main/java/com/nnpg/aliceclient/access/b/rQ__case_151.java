package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class rQ {
   public static final int a = 9;
   public static final int b = 35;
   public static final int c = 36;
   public static final int d = 44;
   public static final int e = 4096;
   public static final int f = -2;
private rQ() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(byte[] var0, byte[] var1, int[] var2, int[] var3, int var4) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var5 = var0.length;
         if (var5 <= 4096 && var1.length == var5 && var2.length == var5 && var3.length == var5) {
            for (int var6 = 0; var6 < var5; var6++) {
               byte var7 = var0[var6];
               byte var8 = var1[var6];
               if (var7 != 0 && var7 != 1 || var8 != 0 && var8 != 1) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean c(int var0, int var1) {
      if (var0 == -1) {
         return true;
      } else {
         return var0 >= 0 && var0 < var1 ? var0 >= 9 && var0 <= 35 || var0 >= 36 && var0 <= 44 : false;
      }
   }

   public static int d(byte[] var0, byte[] var1, int[] var2, int[] var3, int var4) {
      if (a() && b(var0, var1, var2, var3, var4)) {
         try {
            int var5 = a(var0, var1, var2, var3, var4);
            return c(var5, var0.length) ? var5 : -2;
         } catch (LinkageError | IllegalArgumentException var6) {
            ReportOnce.report("StrayCursor.depositSlot native", var6);
            return -2;
         }
      } else {
         return -2;
      }
   }

   public static int e(byte[] var0, byte[] var1, int[] var2, int[] var3, int var4) {
      return a(var0, var1, var2, var3, var4);
   }

   public static native int a(byte[] var0, byte[] var1, int[] var2, int[] var3, int var4);

}
