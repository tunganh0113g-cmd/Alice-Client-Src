package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.nio.charset.StandardCharsets;

public final class cR {
   public static final int a = 65536;
   public static final int b = 262144;
   private static volatile boolean c;
private cR() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12W2ColorPicker.linkage", var0);
   }

   public static String c(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         byte[] var4 = c(var0, var1, var2, var3);
         if (var4 != null && var4.length == 9) {
            return new String(var4, StandardCharsets.US_ASCII);
         }

         ReportOnce.report("WColorPicker.toHex native result", new IllegalStateException("unexpected formatHexRgbaNative length: " + (var4 == null ? -1 : var4.length)));
         return null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (RuntimeException var6) {
         ReportOnce.report("WColorPicker.toHex native", var6);
         return null;
      }
   }

   public static int[] d(String var0) {
      if (var0 != null && a()) {
         if (var0.length() > 262144) {
            return null;
         }

         try {
            return a(var0.toCharArray());
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (RuntimeException var3) {
            ReportOnce.report("WColorPicker.parseHexRgba native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Long e(String var0) {
      if (var0 != null && a()) {
         if (var0.length() > 262144) {
            return null;
         }

         try {
            return b(var0.toCharArray());
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (RuntimeException var3) {
            ReportOnce.report("WColorPicker.parseHexPacked native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] f(int var0, int var1, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return d(var0, var1, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (RuntimeException var5) {
         ReportOnce.report("WColorPicker.swatchCheckerRects native", var5);
         return null;
      }
   }

   public static int[] g(int var0, int var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         int[] var3 = e(var0, var1, var2);
         if (var3 != null && var3.length == 12) {
            return var3;
         }

         ReportOnce.report("WColorPicker.chevronRects native result", new IllegalStateException("unexpected chevronRectsNative length: " + (var3 == null ? -1 : var3.length)));
         return null;
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (RuntimeException var5) {
         ReportOnce.report("WColorPicker.chevronRects native", var5);
         return null;
      }
   }

   public static int[] h(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         int[] var4 = f(var0, var1, var2, var3);
         if (var4 != null && var4.length == 20) {
            return var4;
         }

         ReportOnce.report("WColorPicker.layoutSubWidgetBounds native result", new IllegalStateException("unexpected layoutSubWidgetBoundsNative length: " + (var4 == null ? -1 : var4.length)));
         return null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (RuntimeException var6) {
         ReportOnce.report("WColorPicker.layoutSubWidgetBounds native", var6);
         return null;
      }
   }

   public static byte[] i(int[] var0) {
      if (!a() || var0 == null || (var0.length & 3) != 0) {
         return null;
      }

      if (var0.length >>> 2 > 65536) {
         return null;
      }

      try {
         return g(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (RuntimeException var3) {
         ReportOnce.report("WColorPicker.formatHexRgbaBatch native", var3);
         return null;
      }
   }

   public static int[] j(char[] var0, int[] var1) {
      if (!a() || var0 == null || var1 == null || var1.length < 1) {
         return null;
      }

      if (var1.length - 1 <= 65536 && var0.length <= 262144) {
         try {
            return h(var0, var1);
         } catch (LinkageError var3) {
            b(var3);
            return null;
         } catch (RuntimeException var4) {
            ReportOnce.report("WColorPicker.parseHexBatch native", var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(char[] var0) {
      return a(var0);
   }

   public static long l(char[] var0) {
      return b(var0);
   }

   public static byte[] m(int var0, int var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static int[] n(int var0, int var1, int var2) {
      return d(var0, var1, var2);
   }

   public static int[] o(int var0, int var1, boolean var2) {
      return e(var0, var1, var2);
   }

   public static int[] p(int var0, int var1, int var2, int var3) {
      return f(var0, var1, var2, var3);
   }

   public static byte[] q(int[] var0) {
      return g(var0);
   }

   public static int[] r(char[] var0, int[] var1) {
      return h(var0, var1);
   }

   public static native int[] a(char[] var0);

   public static native long b(char[] var0);

   public static native byte[] c(int var0, int var1, int var2, int var3);

   public static native int[] d(int var0, int var1, int var2);

   public static native int[] e(int var0, int var1, boolean var2);

   public static native int[] f(int var0, int var1, int var2, int var3);

   public static native byte[] g(int[] var0);

   public static native int[] h(char[] var0, int[] var1);

}
