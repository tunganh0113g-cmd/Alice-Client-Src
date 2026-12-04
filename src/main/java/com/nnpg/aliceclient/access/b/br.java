package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class br {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   public static final int g = 4096;
   public static final int h = 1;
   public static final int i = 2;
   public static final int j = 4;
   public static final int k = 7;
   public static final int l = 1;
   public static final int m = 2;
   public static final int n = 4;
   public static final int o = 7;
   public static final int p = Integer.MIN_VALUE;
   private static final String q;
   private static final AtomicBoolean r = new AtomicBoolean(false);
private br() {
   }

   public static boolean a() {
      return !r.get() && dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 <= 5;
   }

   public static int c(boolean var0, int var1) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var2 = a(var0 ? 1 : 0, var1);
         if (var2 >= 1) {
            return var2;
         }

         ReportOnce.report("NativeN12Nuker.maxBlocks", new IllegalStateException("invalid native maxBlocks result: " + var2));
         return Integer.MIN_VALUE;
      } catch (UnsatisfiedLinkError var3) {
         l("maxBlocks", var3);
         return Integer.MIN_VALUE;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12Nuker.maxBlocks", var4);
         return Integer.MIN_VALUE;
      }
   }

   public static int d(boolean var0, boolean var1) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var2 = b(var0 ? 1 : 0, var1 ? 1 : 0);
         if (var2 != 0 && var2 != 1) {
            ReportOnce.report("NativeN12Nuker.rotates", new IllegalStateException("invalid native boolean result: " + var2));
            return Integer.MIN_VALUE;
         } else {
            return var2;
         }
      } catch (UnsatisfiedLinkError var3) {
         l("rotates", var3);
         return Integer.MIN_VALUE;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12Nuker.rotates", var4);
         return Integer.MIN_VALUE;
      }
   }

   public static boolean e(double var0, double[] var2) {
      if (var2 != null && var2.length >= 1 && a()) {
         try {
            return c(var0, var2);
         } catch (UnsatisfiedLinkError var4) {
            l("reach", var4);
            return false;
         } catch (LinkageError | RuntimeException var5) {
            ReportOnce.report("NativeN12Nuker.reach", var5);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int f(int var0, boolean var1) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var2 = d(var0, var1 ? 1 : 0);
         if (var2 != 0 && var2 != 1) {
            ReportOnce.report("NativeN12Nuker.mayStartBreak", new IllegalStateException("invalid native boolean result: " + var2));
            return Integer.MIN_VALUE;
         } else {
            return var2;
         }
      } catch (UnsatisfiedLinkError var3) {
         l("mayStartBreak", var3);
         return Integer.MIN_VALUE;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12Nuker.mayStartBreak", var4);
         return Integer.MIN_VALUE;
      }
   }

   public static int g(int var0) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var1 = e(var0);
         if (var1 != 0 && var1 != 1) {
            ReportOnce.report("NativeN12Nuker.mayInteract", new IllegalStateException("invalid native boolean result: " + var1));
            return Integer.MIN_VALUE;
         } else {
            return var1;
         }
      } catch (UnsatisfiedLinkError var2) {
         l("mayInteract", var2);
         return Integer.MIN_VALUE;
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12Nuker.mayInteract", var3);
         return Integer.MIN_VALUE;
      }
   }

   public static int h(double var0, double var2, double var4, double var6, boolean var8, boolean var9, int var10, int var11) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var12 = f(var0, var2, var4, var6, var8 ? 1 : 0, var9 ? 1 : 0, var10, var11);
         if (b(var12)) {
            return var12;
         }

         ReportOnce.report("NativeN12Nuker.breakDirectionOrdinal", new IllegalStateException("invalid native direction ordinal: " + var12));
         return Integer.MIN_VALUE;
      } catch (UnsatisfiedLinkError var13) {
         l("breakDirectionOrdinal", var13);
         return Integer.MIN_VALUE;
      } catch (LinkageError | RuntimeException var14) {
         ReportOnce.report("NativeN12Nuker.breakDirectionOrdinal", var14);
         return Integer.MIN_VALUE;
      }
   }

   public static int i(int var0, double var1) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var3 = g(var0, var1);
         if (var3 >= 0 && var3 <= 255) {
            return var3;
         }

         ReportOnce.report("NativeN12Nuker.fadedAlpha", new IllegalStateException("invalid native fadedAlpha result: " + var3));
         return Integer.MIN_VALUE;
      } catch (UnsatisfiedLinkError var4) {
         l("fadedAlpha", var4);
         return Integer.MIN_VALUE;
      } catch (LinkageError | RuntimeException var5) {
         ReportOnce.report("NativeN12Nuker.fadedAlpha", var5);
         return Integer.MIN_VALUE;
      }
   }

   public static int[] j(int var0, int var1, double[] var2) {
      if (var2 != null && var2.length <= 4096 && a()) {
         try {
            int[] var3 = h(var0, var1, var2);
            if (var3 != null && var3.length == var2.length * 2) {
               for (int var7 : var3) {
                  if (var7 < 0 || var7 > 255) {
                     ReportOnce.report("NativeN12Nuker.fadedAlphaBatch", new IllegalStateException("out-of-range fadedAlphaBatch value: " + var7));
                     return null;
                  }
               }

               return var3;
            } else {
               ReportOnce.report("NativeN12Nuker.fadedAlphaBatch", new IllegalStateException("unexpected fadedAlphaBatch length"));
               return null;
            }
         } catch (UnsatisfiedLinkError var8) {
            l("fadedAlphaBatch", var8);
            return null;
         } catch (LinkageError | RuntimeException var9) {
            ReportOnce.report("NativeN12Nuker.fadedAlphaBatch", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean k(int var0, int var1, int var2, int var3, double var4, int[] var6, double[] var7) {
      if ((var0 & -8) == 0 && var6 != null && var6.length >= 2 && var7 != null && var7.length >= 1 && a()) {
         try {
            if (!i(var0, var1, var2, var3, var4, var6, var7)) {
               return false;
            }

            if ((var6[0] & -8) == 0 && var6[1] >= 1) {
               return true;
            }

            ReportOnce.report("NativeN12Nuker.evaluateTickRules", new IllegalStateException("unexpected native tick rules output"));
            return false;
         } catch (UnsatisfiedLinkError var9) {
            l("evaluateTickRules", var9);
            return false;
         } catch (LinkageError | RuntimeException var10) {
            ReportOnce.report("NativeN12Nuker.evaluateTickRules", var10);
            return false;
         }
      } else {
         return false;
      }
   }

   private static void l(String var0, UnsatisfiedLinkError var1) {
      r.set(true);
      ReportOnce.report("NativeN12Nuker." + var0, var1);
   }

   public static int m(int var0, int var1) {
      return a(var0, var1);
   }

   public static int n(int var0, int var1) {
      return b(var0, var1);
   }

   public static boolean o(double var0, double[] var2) {
      return c(var0, var2);
   }

   public static int p(int var0, int var1) {
      return d(var0, var1);
   }

   public static int q(int var0) {
      return e(var0);
   }

   public static int r(double var0, double var2, double var4, double var6, int var8, int var9, int var10, int var11) {
      return f(var0, var2, var4, var6, var8, var9, var10, var11);
   }

   public static int s(int var0, double var1) {
      return g(var0, var1);
   }

   public static int[] t(int var0, int var1, double[] var2) {
      return h(var0, var1, var2);
   }

   public static boolean u(int var0, int var1, int var2, int var3, double var4, int[] var6, double[] var7) {
      return i(var0, var1, var2, var3, var4, var6, var7);
   }

   public static native int a(int var0, int var1);

   public static native int b(int var0, int var1);

   public static native boolean c(double var0, double[] var2);

   public static native int d(int var0, int var1);

   public static native int e(int var0);

   public static native int f(double var0, double var2, double var4, double var6, int var8, int var9, int var10, int var11);

   public static native int g(int var0, double var1);

   public static native int[] h(int var0, int var1, double[] var2);

   public static native boolean i(int var0, int var1, int var2, int var3, double var4, int[] var6, double[] var7);

   static {
      String[] var10000 = new String[1];
      _u("\u070eޏ٥њ֢څղҨܳھۢߩןӒԨ", var10000, 0, 1, 1302968780);
      _s = var10000;
      q = _"NativeN12Nuker.mayInteract";
}

}
