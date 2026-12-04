package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.nio.charset.StandardCharsets;

public final class kN {
   public static final int a = 0;
   public static final int b = 255;
   public static final int c = 65536;
   private static volatile boolean d;
private kN() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12Color.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static boolean d(int[] var0) {
      return var0 != null && (var0.length & 3) == 0 && var0.length >>> 2 <= 65536;
   }

   public static boolean e(int[] var0) {
      return var0 != null && var0.length <= 65536;
   }

   public static Integer f(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("Color.clamp native", var3);
         return null;
      }
   }

   public static int[] g(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         int[] var4 = b(var0, var1, var2, var3);
         if (var4 != null && var4.length == 4) {
            return var4;
         }

         ReportOnce.report("Color.set native result", new IllegalStateException("unexpected clampRgbaNative length: " + (var4 == null ? -1 : var4.length)));
         return null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("Color.set native", var6);
         return null;
      }
   }

   public static Integer h(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("Color.getPacked native", var6);
         return null;
      }
   }

   public static int[] i(int var0) {
      if (!a()) {
         return null;
      }

      try {
         int[] var1 = d(var0);
         if (var1 != null && var1.length == 4) {
            return var1;
         }

         ReportOnce.report("Color.fromPacked native result", new IllegalStateException("unexpected unpackArgbNative length: " + (var1 == null ? -1 : var1.length)));
         return null;
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("Color.fromPacked native", var3);
         return null;
      }
   }

   public static Boolean j(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (!a()) {
         return null;
      }

      try {
         return e(var0, var1, var2, var3, var4, var5, var6, var7);
      } catch (LinkageError var9) {
         b(var9);
         return null;
      } catch (IllegalArgumentException var10) {
         ReportOnce.report("Color.equals native", var10);
         return null;
      }
   }

   public static String k(int var0, int var1, int var2, int var3) {
      if (!a()) {
         return null;
      }

      try {
         byte[] var4 = f(var0, var1, var2, var3);
         if (var4 != null && var4.length >= 7) {
            return new String(var4, StandardCharsets.US_ASCII);
         }

         ReportOnce.report("Color.toString native result", new IllegalStateException("unexpected formatRgbaAsciiNative length: " + (var4 == null ? -1 : var4.length)));
         return null;
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("Color.toString native", var6);
         return null;
      }
   }

   public static int[] l(int[] var0) {
      if (a() && c(var0)) {
         try {
            int[] var1 = g(var0);
            if (var1 != null && var1.length == var0.length) {
               return var1;
            }

            ReportOnce.report("Color.clampBatch native result", new IllegalStateException("unexpected clampBatchNative length: " + (var1 == null ? -1 : var1.length)));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("Color.clampBatch native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] m(int[] var0) {
      if (a() && d(var0)) {
         try {
            int[] var1 = h(var0);
            if (var1 != null && var1.length == var0.length >>> 2) {
               return var1;
            }

            ReportOnce.report("Color.packRgbaBatch native result", new IllegalStateException("unexpected packRgbaBatchNative length: " + (var1 == null ? -1 : var1.length)));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("Color.packRgbaBatch native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] n(int[] var0) {
      if (a() && e(var0)) {
         try {
            int[] var1 = i(var0);
            if (var1 != null && var1.length == var0.length << 2) {
               return var1;
            }

            ReportOnce.report("Color.unpackArgbBatch native result", new IllegalStateException("unexpected unpackArgbBatchNative length: " + (var1 == null ? -1 : var1.length)));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("Color.unpackArgbBatch native", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int o(int var0) {
      return a(var0);
   }

   public static int[] p(int var0, int var1, int var2, int var3) {
      return b(var0, var1, var2, var3);
   }

   public static int q(int var0, int var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static int[] r(int var0) {
      return d(var0);
   }

   public static boolean s(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      return e(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static byte[] t(int var0, int var1, int var2, int var3) {
      return f(var0, var1, var2, var3);
   }

   public static int[] u(int[] var0) {
      return g(var0);
   }

   public static int[] v(int[] var0) {
      return h(var0);
   }

   public static int[] w(int[] var0) {
      return i(var0);
   }

   public static native int a(int var0);

   public static native int[] b(int var0, int var1, int var2, int var3);

   public static native int c(int var0, int var1, int var2, int var3);

   public static native int[] d(int var0);

   public static native boolean e(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7);

   public static native byte[] f(int var0, int var1, int var2, int var3);

   public static native int[] g(int[] var0);

   public static native int[] h(int[] var0);

   public static native int[] i(int[] var0);

}
