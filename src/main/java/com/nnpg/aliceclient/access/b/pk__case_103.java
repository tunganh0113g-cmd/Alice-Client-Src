package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class pk {
   public static final int a = -1;
   public static final int b = 0;
   public static final int c = 1;
   public static final int d = 2;
   public static final int e = 3;
   public static final int f = 4;
   public static final int g = 0;
   public static final int h = 1;
   public static final int i = 257;
   public static final int j = 262;
   public static final int k = 263;
   public static final int l = 264;
   public static final int m = 265;
   public static final int n = 335;
   public static final int o = 5;
   public static final int p = 4096;
   public static final int q = 65536;
   public static final int r = Integer.MIN_VALUE;
   private static volatile boolean s;
private pk() {
   }

   public static boolean a() {
      return !s && dk.b();
   }

   private static void b(LinkageError var0) {
      s = true;
      ReportOnce.report("NativeN12TabGui.linkage", var0);
   }

   public static boolean c(int var0) {
      return var0 == 0 || var0 == 1;
   }

   public static boolean d(int var0) {
      return var0 >= 0 && var0 <= 4;
   }

   public static boolean e(int[] var0) {
      return var0 != null && var0.length == 5 && c(var0[0]);
   }

   public static boolean f(int[] var0) {
      if (var0 != null && var0.length <= 4096) {
         for (int var4 : var0) {
            if (var4 < 0) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean g(int[] var0) {
      if (var0 != null && var0.length <= 65536) {
         for (int var4 : var0) {
            if (!d(var4)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int h(int var0) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var1 = a(var0);
         if (var1 != -1 && !d(var1)) {
            ReportOnce.report("TabGuiState.keyFor native result", new IllegalStateException("invalid native key ordinal: " + var1));
            return Integer.MIN_VALUE;
         } else {
            return var1;
         }
      } catch (LinkageError var2) {
         b(var2);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("TabGuiState.keyFor native input", var3);
         return Integer.MIN_VALUE;
      }
   }

   public static int i(int var0, int var1, int var2) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var3 = b(var0, var1, var2);
         if (var3 >= 0) {
            return var3;
         }

         ReportOnce.report("TabGuiState.firstVisible native result", new IllegalStateException("negative native firstVisible: " + var3));
         return Integer.MIN_VALUE;
      } catch (LinkageError var4) {
         b(var4);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("TabGuiState.firstVisible native input", var5);
         return Integer.MIN_VALUE;
      }
   }

   public static boolean j(int[] var0, int[] var1) {
      if (a() && e(var0) && f(var1)) {
         try {
            boolean var2 = c(var0, var1);
            if (var2 && e(var0) && m(var0, var1)) {
               return true;
            }

            ReportOnce.report("TabGuiState.sync native result", new IllegalStateException("invalid native sync state"));
            return false;
         } catch (LinkageError var3) {
            b(var3);
            return false;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("TabGuiState.sync native input", var4);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean k(int[] var0, int var1, int[] var2) {
      if (a() && e(var0) && d(var1) && f(var2)) {
         try {
            boolean var3 = d(var0, var1, var2);
            if (var3 && e(var0) && n(var0, var2)) {
               return true;
            }

            ReportOnce.report("TabGuiState.press native result", new IllegalStateException("invalid native press state"));
            return false;
         } catch (LinkageError var4) {
            b(var4);
            return false;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("TabGuiState.press native input", var5);
            return false;
         }
      } else {
         return false;
      }
   }

   public static int[] l(int[] var0, int[] var1, int[] var2) {
      if (a() && e(var0) && g(var1) && f(var2)) {
         try {
            int[] var3 = e(var0, var1, var2);
            if (var3 != null && var3.length == var1.length * 2 && e(var0) && n(var0, var2)) {
               return var3;
            }

            ReportOnce.report("TabGuiState.pressBatch native result", new IllegalStateException("invalid native pressBatch result"));
            return null;
         } catch (LinkageError var4) {
            b(var4);
            return null;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("TabGuiState.pressBatch native input", var5);
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean m(int[] var0, int[] var1) {
      int var2 = var1.length;
      if (var2 == 0) {
         return var0[0] == 0 && var0[1] == 0 && var0[2] == 0;
      }

      if (var0[1] < 0 || var0[1] >= var2) {
         return false;
      }

      if (var0[0] == 0) {
         return var0[2] == 0;
      }

      int var3 = var1[var0[1]];
      return var3 <= 0 ? var0[2] == 0 : var0[2] >= 0 && var0[2] < var3;
   }

   private static boolean n(int[] var0, int[] var1) {
      if (!m(var0, var1)) {
         return false;
      } else {
         int var2 = var0[3];
         int var3 = var0[4];
         if (var2 == -1 && var3 == -1) {
            return true;
         } else if (var2 >= 0 && var2 < var1.length) {
            int var4 = var1[var2];
            return var3 >= 0 && var3 < var4;
         } else {
            return false;
         }
      }
   }

   public static int o(int var0) {
      return a(var0);
   }

   public static int p(int var0, int var1, int var2) {
      return b(var0, var1, var2);
   }

   public static boolean q(int[] var0, int[] var1) {
      return c(var0, var1);
   }

   public static boolean r(int[] var0, int var1, int[] var2) {
      return d(var0, var1, var2);
   }

   public static int[] s(int[] var0, int[] var1, int[] var2) {
      return e(var0, var1, var2);
   }

   public static native int a(int var0);

   public static native int b(int var0, int var1, int var2);

   public static native boolean c(int[] var0, int[] var1);

   public static native boolean d(int[] var0, int var1, int[] var2);

   public static native int[] e(int[] var0, int[] var1, int[] var2);

}
