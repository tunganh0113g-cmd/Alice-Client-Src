package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class u {
   public static final int a = 4096;
   private static volatile rl b;
private u() {
   }

   public static void a(rl var0) {
      if (!cU.a()) {
         b = var0;
      }
   }

   public static boolean b() {
      return dk.b() || !cU.a() && b != null;
   }

   public static int[] c(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (!d(var0, var1, var2, var3)) {
         return null;
      }

      if (dk.b()) {
         try {
            int[] var8 = a(var0, var1, var2, var3);
            if (jS.c(var8, var0.length)) {
               return var8;
            }

            ReportOnce.report("InventoryTweaks native sort result", new IllegalStateException("invalid native swap plan"));
            return null;
         } catch (UnsatisfiedLinkError var6) {
            ReportOnce.report("InventoryTweaks native sort linkage", var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("InventoryTweaks native sort input", var7);
            return null;
         }
      } else {
         if (!cU.a()) {
            rl var4 = b;
            if (var4 != null) {
               int[] var5 = var4.selectionSwaps(var0, var1, var2, var3);
               return jS.c(var5, var0.length) ? var5 : null;
            }
         }

         return null;
      }
   }

   public static boolean d(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null) {
         int var4 = var0.length;
         if (var4 <= 4096 && var1.length == var4 && var2.length == var4 && var3.length == var4) {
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

   public static native int[] a(int[] var0, int[] var1, int[] var2, int[] var3);

}
