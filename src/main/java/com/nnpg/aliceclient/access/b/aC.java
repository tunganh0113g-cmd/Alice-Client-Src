package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class aC {
   public static final int a = 65536;
   private static volatile boolean b;
private aC() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12RenderGate.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length % 6 == 0 && var0.length / 6 <= 65536;
   }

   public static int d(boolean var0, boolean var1, int[] var2, int var3, int var4, int var5) {
      if (a() && c(var2)) {
         try {
            int var6 = a(var0, var1, var2, var3, var4, var5);
            return var6 != 0 && var6 != 1 ? -1 : var6;
         } catch (LinkageError var7) {
            b(var7);
            return -1;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12RenderGate.allows", var8);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static Long e(boolean var0, boolean var1, int[] var2) {
      if (a() && c(var2)) {
         try {
            return b(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12RenderGate.signature", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] f(boolean var0, boolean var1, int[] var2, int var3, int var4) {
      if (a() && c(var2)) {
         int var5 = var2.length / 6;

         try {
            int[] var6 = c(var0, var1, var2, var3, var4);
            if (var6 != null && var6.length <= var5) {
               int var7 = var4 > 0 && var0 && var1 ? Math.min(var4, var5) : 0;
               if (var6.length > var7) {
                  return null;
               }

               int var8 = -1;

               for (int var12 : var6) {
                  if (var12 <= var8 || var12 >= var5) {
                     return null;
                  }

                  var8 = var12;
               }

               return var6;
            } else {
               return null;
            }
         } catch (LinkageError var13) {
            b(var13);
            return null;
         } catch (IllegalArgumentException var14) {
            ReportOnce.report("NativeN12RenderGate.boxesAtLayer", var14);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int g(boolean var0, boolean var1, int[] var2, int var3, int var4, int var5) {
      return a(var0, var1, var2, var3, var4, var5);
   }

   public static long h(boolean var0, boolean var1, int[] var2) {
      return b(var0, var1, var2);
   }

   public static int[] i(boolean var0, boolean var1, int[] var2, int var3, int var4) {
      return c(var0, var1, var2, var3, var4);
   }

   private static native int a(boolean var0, boolean var1, int[] var2, int var3, int var4, int var5);

   private static native long b(boolean var0, boolean var1, int[] var2);

   private static native int[] c(boolean var0, boolean var1, int[] var2, int var3, int var4);

}
