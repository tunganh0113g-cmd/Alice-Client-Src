package com.nnpg.aliceclient.access.b;

public final class jS {
   private jS() {
   }

   public static int[] a(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (!b(var0, var1, var2, var3)) {
         return null;
      }

      int var4 = var0.length;
      int[] var5 = (int[])var0.clone();
      int[] var6 = (int[])var1.clone();
      int[] var7 = (int[])var2.clone();
      int[] var8 = (int[])var3.clone();
      int[] var9 = new int[Math.max(0, 2 * (var4 - 1))];
      int var10 = 0;

      for (int var11 = 0; var11 < var4; var11++) {
         int var12 = var11;

         for (int var13 = var11 + 1; var13 < var4; var13++) {
            if (d(var13, var12, var5, var6, var7, var8)) {
               var12 = var13;
            }
         }

         if (var12 != var11 && var8[var12] == 0) {
            var9[var10++] = var12;
            var9[var10++] = var11;
            e(var5, var12, var11);
            e(var6, var12, var11);
            e(var7, var12, var11);
            e(var8, var12, var11);
         }
      }

      int[] var15 = new int[var10];
      System.arraycopy(var9, 0, var15, 0, var10);
      return var15;
   }

   private static boolean b(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         if (var4 <= 1000000 && var1.length == var4 && var2.length == var4 && var3.length == var4) {
            for (int var8 : var3) {
               if (var8 != 0 && var8 != 1) {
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

   public static boolean c(int[] var0, int var1) {
      if (var0 != null && (var0.length & 1) == 0 && var1 >= 0 && var1 <= 1000000 && var0.length <= Math.max(0, 2 * (var1 - 1))) {
         int var2 = -1;

         for (byte var3 = 0; var3 < var0.length; var3 += 2) {
            int var4 = var0[var3];
            int var5 = var0[var3 + 1];
            if (var5 <= var2 || var4 <= var5 || var4 >= var1) {
               return false;
            }

            var2 = var5;
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean d(int var0, int var1, int[] var2, int[] var3, int[] var4, int[] var5) {
      if (var5[var1] != 0) {
         return var5[var0] == 0;
      } else if (var5[var0] != 0) {
         return false;
      } else if (var2[var0] != var2[var1]) {
         return var2[var0] < var2[var1];
      } else {
         return var3[var0] != var3[var1] ? var3[var0] > var3[var1] : var4[var0] > var4[var1];
      }
   }

   private static void e(int[] var0, int var1, int var2) {
      int var3 = var0[var1];
      var0[var1] = var0[var2];
      var0[var2] = var3;
   }
}
