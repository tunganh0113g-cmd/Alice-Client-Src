package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ul {
   public static final int a = 64;
   public static final int b = 16641;
   private static volatile boolean c;
private ul() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 <= 64;
   }

   private static void c(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12W2BlockScanner.linkage", var0);
   }

   public static long[] d(int var0, int var1, int var2) {
      if (a() && b(var2)) {
         try {
            long[] var3 = a(var0, var1, var2);
            int var4 = (2 * var2 + 1) * (2 * var2 + 1);
            if (var3 != null && var3.length == var4) {
               return var3;
            }

            ReportOnce.report("NativeN12W2BlockScanner.orderAround result", new IllegalStateException("chunk ring length mismatch"));
            return null;
         } catch (LinkageError var5) {
            c(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12W2BlockScanner.orderAround input", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static long[] e(int var0, int var1, int var2) {
      return a(var0, var1, var2);
   }

   private static native long[] a(int var0, int var1, int var2);

}
