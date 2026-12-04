package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class oV {
   public static final int a = 1000000;
   public static final int b = 65536;
   public static final int c = 32768;
   public static final int d = 32768;
   public static final int e = 4096;
   public static final int f = Integer.MIN_VALUE;
   private static volatile boolean g;
private oV() {
   }

   public static boolean a() {
      return !g && dk.b();
   }

   private static void b(LinkageError var0) {
      g = true;
      ReportOnce.report("NativeN12W2HudDraw.linkage", var0);
   }

   public static boolean c(int var0, int var1, int var2, int var3, int var4) {
      return var0 >= -1000000
         && var0 <= 1000000
         && var1 >= -1000000
         && var1 <= 1000000
         && var2 >= 0
         && var2 <= 65536
         && var3 >= 0
         && var3 <= 65536
         && var4 >= 0
         && var4 <= 32768;
   }

   public static boolean d(int var0, int var1, int var2, int var3, int var4, int var5) {
      return c(var0, var1, var2, var3, var4) && var5 >= 0 && var5 <= 32768;
   }

   public static native int a(int var0, int var1, int var2);

   public static native int b(int var0, int var1, int var2);

   public static native int[] c(int var0, int var1);

   public static native int[] d(int var0, int var1, int var2, int var3, int var4);

   public static native int[] e(int var0, int var1, int var2, int var3, int var4, int var5);

   public static native int f(int var0, int var1);

   public static Integer e(int var0, int var1, int var2) {
      if (a() && var2 <= 4096) {
         try {
            int var3 = b(var0, var1, var2);
            return var3 == Integer.MIN_VALUE ? null : var3;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer f(int var0, int var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2HudDraw.inset", var5);
         return null;
      }
   }

   public static int[] g(int var0, int var1) {
      if (a() && var0 >= 0 && var0 <= 65536 && var1 >= 0 && var1 <= 32768) {
         try {
            return c(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12W2HudDraw.insetsBatch", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2, int var3, int var4) {
      if (a() && c(var0, var1, var2, var3, var4)) {
         try {
            return d(var0, var1, var2, var3, var4);
         } catch (LinkageError var6) {
            b(var6);
            return null;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12W2HudDraw.roundedRectSpans", var7);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (a() && d(var0, var1, var2, var3, var4, var5)) {
         try {
            return e(var0, var1, var2, var3, var4, var5);
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (IllegalArgumentException var8) {
            ReportOnce.report("NativeN12W2HudDraw.roundedBorderSpans", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer j(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2HudDraw.withAlpha", var4);
         return null;
      }
   }

}
