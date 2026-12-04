package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ur {
   public static final int a = 4096;
   public static final int b = 65536;
   public static final int c = Integer.MIN_VALUE;
   private static volatile boolean d;
private ur() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12VisualInset.linkage", var0);
   }

   public static Integer c(int var0, int var1, int var2) {
      if (a() && var2 <= 4096) {
         try {
            int var3 = a(var0, var1, var2);
            return var3 == Integer.MIN_VALUE ? null : var3;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] d(int var0, int var1) {
      if (a() && var0 >= 0 && var0 <= 65536 && var1 >= 0 && var1 <= 4096) {
         try {
            int[] var2 = b(var0, var1);
            if (var2 != null && var2.length == var0) {
               return var2;
            }

            ReportOnce.report("VisualDraw.insets native result", new IllegalStateException("unexpected insetsExactNative length: " + (var2 == null ? -1 : var2.length)));
            return null;
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("VisualDraw.insets native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static native int a(int var0, int var1, int var2);

   public static native int[] b(int var0, int var1);

}
