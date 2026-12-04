package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class G {
   public static final int a = 0;
   public static final int b = 8;
   public static final int c = 9;
   public static final int d = 35;
   public static final int e = 36;
   public static final int f = 39;
   public static final int g = 40;
   public static final int h = 9;
   public static final int i = 27;
   public static final int j = 45;
   public static final int k = 5;
   public static final int l = -1;
   public static final int m = 0;
   public static final int n = 1;
   public static final int o = 2;
   public static final int p = 3;
   public static final int q = 4;
   public static final int r = 5;
   public static final int s = 6;
   public static final int t = 7;
   public static final int u = 8;
   public static final int v = 9;
   public static final int w = 10;
   public static final int x = 11;
   public static final int y = 12;
   public static final int z = 13;
   public static final int A = 14;
   public static final int B = 15;
   public static final int C = 16;
   public static final int D = 17;
   public static final int E = 18;
   public static final int F = 19;
   public static final int G = 20;
   public static final int H = 4096;
   private static volatile boolean I;
private G() {
   }

   public static boolean a() {
      return !I && dk.b();
   }

   private static void b(LinkageError var0) {
      I = true;
      ReportOnce.report("NativeN12SlotMapping.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length <= 4096;
   }

   public static Boolean d(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      }
   }

   public static Boolean e(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      }
   }

   public static Boolean f(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      }
   }

   public static Integer g(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      }
   }

   public static Integer h(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      }
   }

   public static Integer i(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return f(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      }
   }

   public static Integer j(int var0, int var1, boolean var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         return g(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      }
   }

   public static int[] k(int var0, int var1, boolean var2, int[] var3) {
      if (a() && c(var3)) {
         try {
            int[] var4 = h(var0, var1, var2, var3);
            if (var4 != null && var4.length == var3.length) {
               return var4;
            }

            ReportOnce.report("SlotUtils.resolveSlotIdsBatch native result", new IllegalStateException("invalid native batch length"));
            return null;
         } catch (LinkageError var5) {
            b(var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("SlotUtils.resolveSlotIdsBatch native input", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean l(int var0) {
      return a(var0);
   }

   public static boolean m(int var0) {
      return b(var0);
   }

   public static boolean n(int var0) {
      return c(var0);
   }

   public static int o(int var0) {
      return d(var0);
   }

   public static int p(int var0, int var1) {
      return e(var0, var1);
   }

   public static int q(int var0, int var1) {
      return f(var0, var1);
   }

   public static int r(int var0, int var1, boolean var2, int var3) {
      return g(var0, var1, var2, var3);
   }

   public static int[] s(int var0, int var1, boolean var2, int[] var3) {
      return h(var0, var1, var2, var3);
   }

   public static native boolean a(int var0);

   public static native boolean b(int var0);

   public static native boolean c(int var0);

   public static native int d(int var0);

   public static native int e(int var0, int var1);

   public static native int f(int var0, int var1);

   public static native int g(int var0, int var1, boolean var2, int var3);

   public static native int[] h(int var0, int var1, boolean var2, int[] var3);

}
