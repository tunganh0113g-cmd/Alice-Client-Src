package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.Locale;

public final class ai {
   public static final int a = 65536;
   private static volatile boolean b;
private ai() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2ClassicPanel.linkage", var0);
   }

   public static int[] c(int var0, boolean var1, int var2, int var3, int var4, int var5, int var6) {
      if (!a()) {
         return null;
      }

      try {
         int[] var7 = a(var0, var1, var2, var3, var4, var5, var6);
         if (var7 != null && var7.length == 6) {
            return var7;
         }

         ReportOnce.report("NativeN12W2ClassicPanel.computeLayout.result", new IllegalStateException("invalid layout array"));
         return null;
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("NativeN12W2ClassicPanel.computeLayout", var9);
         return null;
      }
   }

   public static int[] d(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (!a()) {
         return null;
      }

      try {
         int[] var10 = b(var0, var2, var4, var5, var6, var7, var8, var9);
         if (var10 != null && var10.length == 4) {
            return var10;
         }

         ReportOnce.report("NativeN12W2ClassicPanel.hitTest.result", new IllegalStateException("invalid hit test array"));
         return null;
      } catch (LinkageError var11) {
         b(var11);
         return null;
      } catch (IllegalArgumentException var12) {
         ReportOnce.report("NativeN12W2ClassicPanel.hitTest", var12);
         return null;
      }
   }

   public static Boolean e(double var0, double var2, int var4, int var5) {
      int[] var6 = d(var0, var2, var4, var5, 0, 0, 1, 0);
      return var6 != null ? var6[0] != 0 : null;
   }

   public static Boolean f(double var0, double var2, int var4, int var5, int var6) {
      int[] var7 = d(var0, var2, var4, var5, var6, 0, 1, 0);
      return var7 != null ? var7[1] != 0 : null;
   }

   public static Boolean g(double var0, double var2, int var4, int var5, int var6) {
      int[] var7 = d(var0, var2, var4, var5, var6, 0, 1, 0);
      return var7 != null ? var7[2] != 0 : null;
   }

   public static Integer h(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9) {
      int[] var10 = d(var0, var2, var4, var5, var6, var7, var8, var9);
      return var10 != null ? var10[3] : null;
   }

   public static int[] i(int var0, int var1, int var2, int var3, boolean var4, int var5, boolean var6, int var7, int var8, boolean var9, int var10) {
      if (!a()) {
         return null;
      }

      try {
         int[] var11 = c(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
         if (var11 != null && var11.length == 10) {
            return var11;
         }

         ReportOnce.report("NativeN12W2ClassicPanel.planRowGeometry.result", new IllegalStateException("invalid row geometry array"));
         return null;
      } catch (LinkageError var12) {
         b(var12);
         return null;
      } catch (IllegalArgumentException var13) {
         ReportOnce.report("NativeN12W2ClassicPanel.planRowGeometry", var13);
         return null;
      }
   }

   public static int[] j(int var0, int var1, int var2, int var3, int var4) {
      if (!a()) {
         return null;
      }

      try {
         int[] var5 = k(var0, var1, var2, var3, var4);
         if (var5 != null && var5.length == 3) {
            return var5;
         }

         ReportOnce.report("NativeN12W2ClassicPanel.visibleRowSpan.result", new IllegalStateException("invalid visible row span"));
         return null;
      } catch (LinkageError var6) {
         b(var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12W2ClassicPanel.visibleRowSpan", var7);
         return null;
      }
   }

   public static int[] k(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (!a()) {
         return null;
      }

      try {
         int[] var7 = d(var0, var1, var2, var3, var4, var5, var6);
         if (var7 != null && var7.length == 9) {
            return var7;
         }

         ReportOnce.report("NativeN12W2ClassicPanel.headerMetrics.result", new IllegalStateException("invalid header metrics array"));
         return null;
      } catch (LinkageError var8) {
         b(var8);
         return null;
      } catch (IllegalArgumentException var9) {
         ReportOnce.report("NativeN12W2ClassicPanel.headerMetrics", var9);
         return null;
      }
   }

   public static int[] l(int var0, int var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         int[] var3 = e(var0, var1, var2);
         if (var3 != null && var3.length == 12) {
            return var3;
         }

         ReportOnce.report("NativeN12W2ClassicPanel.chevronRects.result", new IllegalStateException("invalid chevron rects array"));
         return null;
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2ClassicPanel.chevronRects", var5);
         return null;
      }
   }

   public static int[] m(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         int[] var2 = f(var0, var1);
         if (var2 != null && var2.length == 20) {
            return var2;
         }

         ReportOnce.report("NativeN12W2ClassicPanel.favouriteDiamondRects.result", new IllegalStateException("invalid diamond rects array"));
         return null;
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2ClassicPanel.favouriteDiamondRects", var4);
         return null;
      }
   }

   public static Boolean n(String var0, String var1, String var2, String var3) {
      if (var0 == null) {
         return Boolean.TRUE;
      }

      String var4 = var0.trim();
      if (var4.isEmpty()) {
         return Boolean.TRUE;
      }

      if (!a()) {
         return null;
      }

      if (o(var0) && o(var1) && o(var2) && o(var3)) {
         if (var0.length() <= 65536
            && (var1 == null || var1.length() <= 65536)
            && (var2 == null || var2.length() <= 65536)
            && (var3 == null || var3.length() <= 65536)) {
            try {
               return g(
                  var0.toCharArray(),
                  var1 != null ? var1.toCharArray() : null,
                  var2 != null ? var2.toCharArray() : null,
                  var3 != null ? var3.toCharArray() : null
               );
            } catch (LinkageError var10) {
               b(var10);
               return null;
            } catch (IllegalArgumentException var11) {
               ReportOnce.report("NativeN12W2ClassicPanel.matchesAscii", var11);
               return null;
            }
         } else {
            return null;
         }
      } else {
         String var5 = var4.toLowerCase(Locale.ROOT);
         String var6 = var1 != null ? var1.toLowerCase(Locale.ROOT) : null;
         String var7 = var2 != null ? var2.toLowerCase(Locale.ROOT) : null;
         String var8 = var3 != null ? var3.toLowerCase(Locale.ROOT) : null;
         if (var5.length() <= 65536
            && (var6 == null || var6.length() <= 65536)
            && (var7 == null || var7.length() <= 65536)
            && (var8 == null || var8.length() <= 65536)) {
            try {
               return h(
                  var5.toCharArray(),
                  var6 != null ? var6.toCharArray() : null,
                  var7 != null ? var7.toCharArray() : null,
                  var8 != null ? var8.toCharArray() : null
               );
            } catch (LinkageError var12) {
               b(var12);
               return null;
            } catch (IllegalArgumentException var13) {
               ReportOnce.report("NativeN12W2ClassicPanel.matchesPrepared", var13);
               return null;
            }
         } else {
            return null;
         }
      }
   }

   private static boolean o(String var0) {
      if (var0 == null) {
         return true;
      }

      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (var0.charAt(var1) > 127) {
            return false;
         }
      }

      return true;
   }

   public static int p(int var0, int var1, int var2) {
      if (a()) {
         try {
            return i(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4);
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12W2ClassicPanel.clampScroll", var5);
         }
      }

      int var3 = Math.max(0, var1 - var2);
      return Math.max(0, Math.min(var0, var3));
   }

   public static int[] q(int var0, boolean var1, int var2, int var3, int var4, int var5, int var6) {
      return a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] r(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9) {
      return b(var0, var2, var4, var5, var6, var7, var8, var9);
   }

   public static int[] s(int var0, int var1, int var2, int var3, boolean var4, int var5, boolean var6, int var7, int var8, boolean var9, int var10) {
      return c(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static int[] t(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      return d(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] u(int var0, int var1, boolean var2) {
      return e(var0, var1, var2);
   }

   public static int[] v(int var0, int var1) {
      return f(var0, var1);
   }

   public static boolean w(char[] var0, char[] var1, char[] var2, char[] var3) {
      return g(var0, var1, var2, var3);
   }

   public static boolean x(char[] var0, char[] var1, char[] var2, char[] var3) {
      return h(var0, var1, var2, var3);
   }

   public static int y(int var0, int var1, int var2) {
      return i(var0, var1, var2);
   }

   public static int[] z(int var0, int var1, int var2, int var3, int var4) {
      return k(var0, var1, var2, var3, var4);
   }

   public static native int[] a(int var0, boolean var1, int var2, int var3, int var4, int var5, int var6);

   public static native int[] b(double var0, double var2, int var4, int var5, int var6, int var7, int var8, int var9);

   public static native int[] c(int var0, int var1, int var2, int var3, boolean var4, int var5, boolean var6, int var7, int var8, boolean var9, int var10);

   public static native int[] d(int var0, int var1, int var2, int var3, int var4, int var5, int var6);

   public static native int[] e(int var0, int var1, boolean var2);

   public static native int[] f(int var0, int var1);

   public static native boolean g(char[] var0, char[] var1, char[] var2, char[] var3);

   public static native boolean h(char[] var0, char[] var1, char[] var2, char[] var3);

   public static native int i(int var0, int var1, int var2);

   public static native int[] k(int var0, int var1, int var2, int var3, int var4);

}
