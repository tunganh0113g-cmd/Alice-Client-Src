package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class lG {
   public static final int a = 7;
   public static final int b = 0;
   public static final int c = 1;
   public static final int d = 2;
   public static final int e = 3;
   public static final int f = 4;
   public static final int g = 5;
   public static final int h = 6;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   public static final int l = 65536;
   private static volatile boolean m;
private lG() {
   }

   public static boolean a() {
      return !m && dk.b();
   }

   private static void b(LinkageError var0) {
      m = true;
      ReportOnce.report("NativeN12W2Renderer2D.linkage", var0);
   }

   public static boolean c(double[] var0, int[] var1, int var2) {
      if (var0 == null || var1 == null) {
         return false;
      } else if (var2 >= 0 && var2 <= 65536) {
         int var3 = var2 * 4;
         return var0.length >= var3 && var1.length >= var3;
      } else {
         return false;
      }
   }

   public static boolean d(int[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 <= 65536 && var0.length % 7 == 0 && var0.length / 7 <= var1;
   }

   public static int[] e(double[] var0, int[] var1, int var2) {
      if (a() && c(var0, var1, var2)) {
         try {
            int[] var3 = a(var0, var1, var2);
            if (d(var3, var2)) {
               return var3;
            }

            ReportOnce.report("Renderer2D.prepareCommands native result", new IllegalStateException("unexpected prepareCommandsNative length: " + (var3 == null ? -1 : var3.length)));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("Renderer2D.prepareCommands native", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] f(double[] var0, int[] var1, int var2) {
      return a(var0, var1, var2);
   }

   private static native int[] a(double[] var0, int[] var1, int var2);

}
