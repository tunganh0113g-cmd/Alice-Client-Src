package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class tj {
   public static final int a = 16;
   public static final int b = 40;
   public static final int c = 0;
   public static final int d = 1;
   public static final int e = 2;
   public static final int f = 3;
   public static final int g = 4;
   public static final int h = 0;
   public static final int i = 1;
   public static final int j = 2;
   public static final int k = 0;
   public static final int l = 1;
   public static final int m = 2;
   public static final int n = 3;
   public static final int o = 65536;
   public static final int p = 16384;
   private static volatile boolean q;
private tj() {
   }

   public static boolean a() {
      return !q && dk.b();
   }

   private static void b(LinkageError var0, String var1) {
      q = true;
      ReportOnce.report("NativeN12W2MaterialReport." + var1, var0);
   }

   private static void c(RuntimeException var0, String var1) {
      ReportOnce.report("NativeN12W2MaterialReport." + var1, var0);
   }

   public static Integer d(int var0, int var1) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1);
      } catch (LinkageError var3) {
         b(var3, "unchecked");
         return null;
      } catch (RuntimeException var4) {
         c(var4, "unchecked");
         return null;
      }
   }

   public static int e(char[] var0, int var1) {
      if (a() && var0 != null && var0.length <= 16384 && var1 > 0) {
         try {
            int var2 = b(var0, var1);
            return var2 >= -1 && var2 <= var0.length ? var2 : -2;
         } catch (LinkageError var3) {
            b(var3, "truncateCodePoints");
            return -2;
         } catch (RuntimeException var4) {
            c(var4, "truncateCodePoints");
            return -2;
         }
      } else {
         return -2;
      }
   }

   public static String f(long var0) {
      if (!a()) {
         return null;
      }

      char[] var2 = new char[32];

      try {
         int var3 = c(var0, var2);
         return var3 > 0 && var3 <= var2.length ? new String(var2, 0, var3) : null;
      } catch (LinkageError var4) {
         b(var4, "formatCount");
         return null;
      } catch (RuntimeException var5) {
         c(var5, "formatCount");
         return null;
      }
   }

   public static Boolean g(int var0, int var1) {
      if (a() && var0 >= 0) {
         try {
            return d(var0, var1);
         } catch (LinkageError var3) {
            b(var3, "canFitBoxed");
            return null;
         } catch (RuntimeException var4) {
            c(var4, "canFitBoxed");
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] h(int[] var0, int var1) {
      if (a() && var0 != null && var0.length <= 65536) {
         try {
            return e(var0, var1);
         } catch (LinkageError var3) {
            b(var3, "planMissing");
            return null;
         } catch (RuntimeException var4) {
            c(var4, "planMissing");
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] i(int[] var0, int var1, int var2) {
      if (a() && var0 != null && var0.length <= 65536 && var1 >= 0 && var1 <= 2) {
         try {
            return f(var0, var1, var2);
         } catch (LinkageError var4) {
            b(var4, "filterGroup");
            return null;
         } catch (RuntimeException var5) {
            c(var5, "filterGroup");
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] j(int var0, int var1) {
      if (a() && var0 >= 0 && var0 <= 65536) {
         try {
            return g(var0, var1);
         } catch (LinkageError var3) {
            b(var3, "planTable");
            return null;
         } catch (RuntimeException var4) {
            c(var4, "planTable");
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(boolean var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      if (!a()) {
         return null;
      }

      try {
         return h(var0, var1, var2, var3, var4, var5, var6);
      } catch (LinkageError var8) {
         b(var8, "classifySupply");
         return null;
      } catch (RuntimeException var9) {
         c(var9, "classifySupply");
         return null;
      }
   }

   public static int[] l(int var0, int var1, int var2, int var3, boolean var4) {
      if (!a()) {
         return null;
      }

      try {
         return i(var0, var1, var2, var3, var4);
      } catch (LinkageError var6) {
         b(var6, "classifySurvey");
         return null;
      } catch (RuntimeException var7) {
         c(var7, "classifySurvey");
         return null;
      }
   }

   private static native int a(int var0, int var1);

   private static native int b(char[] var0, int var1);

   private static native int c(long var0, char[] var2);

   private static native boolean d(int var0, int var1);

   private static native int[] e(int[] var0, int var1);

   private static native int[] f(int[] var0, int var1, int var2);

   private static native int[] g(int var0, int var1);

   private static native int[] h(boolean var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6);

   private static native int[] i(int var0, int var1, int var2, int var3, boolean var4);

   public static int m(int var0, int var1) {
      return a(var0, var1);
   }

   public static int n(char[] var0, int var1) {
      return b(var0, var1);
   }

   public static int o(long var0, char[] var2) {
      return c(var0, var2);
   }

   public static boolean p(int var0, int var1) {
      return d(var0, var1);
   }

   public static int[] q(int[] var0, int var1) {
      return e(var0, var1);
   }

   public static int[] r(int[] var0, int var1, int var2) {
      return f(var0, var1, var2);
   }

   public static int[] s(int var0, int var1) {
      return g(var0, var1);
   }

   public static int[] t(boolean var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      return h(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int[] u(int var0, int var1, int var2, int var3, boolean var4) {
      return i(var0, var1, var2, var3, var4);
   }

}
