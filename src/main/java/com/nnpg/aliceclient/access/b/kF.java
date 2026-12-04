package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class kF {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 9;
   public static final int e = 1;
   public static final int f = 2;
   public static final int g = 4;
   public static final int h = 8;
   public static final int i = 16;
   public static final int j = 32;
   public static final int k = 64;
   public static final int l = 1;
   public static final int m = 2;
   public static final int n = 4;
   public static final int o = 8;
   public static final int p = 16;
   private static final int q = 31;
   public static final int r = Integer.MIN_VALUE;
private kF() {
   }

   public static boolean a() {
      return dk.b();
   }

   public static boolean b(int var0) {
      return var0 >= 0 && var0 <= 2;
   }

   public static boolean c(int[] var0) {
      if (var0 != null && var0.length == 9) {
         for (int var4 : var0) {
            if (!b(var4)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int d(int var0, boolean var1, boolean var2) {
      if (a() && b(var0)) {
         try {
            int var3 = a(var0, var1 ? 1 : 0, var2 ? 1 : 0);
            if (var3 != 0 && var3 != 1) {
               ReportOnce.report("AutoGap native isCandidate result", new IllegalStateException("invalid native boolean result: " + var3));
               return Integer.MIN_VALUE;
            } else {
               return var3;
            }
         } catch (UnsatisfiedLinkError var4) {
            ReportOnce.report("AutoGap native linkage", var4);
            return Integer.MIN_VALUE;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("AutoGap native isCandidate input", var5);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static int e(float var0, float var1, int var2) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var3 = b(var0, var1, var2);
         if (var3 != 0 && var3 != 1) {
            ReportOnce.report("AutoGap native healthBelow result", new IllegalStateException("invalid native boolean result: " + var3));
            return Integer.MIN_VALUE;
         } else {
            return var3;
         }
      } catch (UnsatisfiedLinkError var4) {
         ReportOnce.report("AutoGap native linkage", var4);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("AutoGap native healthBelow input", var5);
         return Integer.MIN_VALUE;
      }
   }

   public static int f(boolean var0, int var1, boolean var2, int var3) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var4 = c(var0 ? 1 : 0, var1, var2 ? 1 : 0, var3);
         if (var4 != 0 && var4 != 1) {
            ReportOnce.report("AutoGap native effectWanted result", new IllegalStateException("invalid native boolean result: " + var4));
            return Integer.MIN_VALUE;
         } else {
            return var4;
         }
      } catch (UnsatisfiedLinkError var5) {
         ReportOnce.report("AutoGap native linkage", var5);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("AutoGap native effectWanted input", var6);
         return Integer.MIN_VALUE;
      }
   }

   public static int g(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var4 = d(var0 ? 1 : 0, var1 ? 1 : 0, var2 ? 1 : 0, var3 ? 1 : 0);
         if (var4 != 0 && var4 != 1) {
            ReportOnce.report("AutoGap native mayEat result", new IllegalStateException("invalid native boolean result: " + var4));
            return Integer.MIN_VALUE;
         } else {
            return var4;
         }
      } catch (UnsatisfiedLinkError var5) {
         ReportOnce.report("AutoGap native linkage", var5);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("AutoGap native mayEat input", var6);
         return Integer.MIN_VALUE;
      }
   }

   public static int h(int var0, int var1) {
      if (!a()) {
         return Integer.MIN_VALUE;
      }

      try {
         int var2 = e(var0, var1);
         if (var2 != 0 && var2 != 1) {
            ReportOnce.report("AutoGap native serverSlotAgrees result", new IllegalStateException("invalid native boolean result: " + var2));
            return Integer.MIN_VALUE;
         } else {
            return var2;
         }
      } catch (UnsatisfiedLinkError var3) {
         ReportOnce.report("AutoGap native linkage", var3);
         return Integer.MIN_VALUE;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("AutoGap native serverSlotAgrees input", var4);
         return Integer.MIN_VALUE;
      }
   }

   public static int i(int[] var0, boolean var1, boolean var2) {
      if (a() && c(var0)) {
         try {
            int var3 = f(var0, var1 ? 1 : 0, var2 ? 1 : 0);
            if (var3 >= -1 && var3 < 9) {
               return var3;
            }

            ReportOnce.report("AutoGap native findSlotSnapshot result", new IllegalStateException("invalid native slot: " + var3));
            return Integer.MIN_VALUE;
         } catch (UnsatisfiedLinkError var4) {
            ReportOnce.report("AutoGap native linkage", var4);
            return Integer.MIN_VALUE;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("AutoGap native findSlotSnapshot input", var5);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static int j(int var0, boolean var1, boolean var2, float var3, float var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (a() && b(var0) && (var10 & -128) == 0) {
         try {
            int var11 = g(var0, var1 ? 1 : 0, var2 ? 1 : 0, var3, var4, var5, var6, var7, var8, var9, var10);
            if ((var11 & -32) == 0) {
               return var11;
            }

            ReportOnce.report("AutoGap native evaluateScalars result", new IllegalStateException("invalid native mask: " + var11));
            return Integer.MIN_VALUE;
         } catch (UnsatisfiedLinkError var12) {
            ReportOnce.report("AutoGap native linkage", var12);
            return Integer.MIN_VALUE;
         } catch (IllegalArgumentException var13) {
            ReportOnce.report("AutoGap native evaluateScalars input", var13);
            return Integer.MIN_VALUE;
         }
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public static int k(int var0, int var1, int var2) {
      return a(var0, var1, var2);
   }

   public static int l(float var0, float var1, int var2) {
      return b(var0, var1, var2);
   }

   public static int m(int var0, int var1, int var2, int var3) {
      return c(var0, var1, var2, var3);
   }

   public static int n(int var0, int var1, int var2, int var3) {
      return d(var0, var1, var2, var3);
   }

   public static int o(int var0, int var1) {
      return e(var0, var1);
   }

   public static int p(int[] var0, int var1, int var2) {
      return f(var0, var1, var2);
   }

   public static int q(int var0, int var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      return g(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static native int a(int var0, int var1, int var2);

   public static native int b(float var0, float var1, int var2);

   public static native int c(int var0, int var1, int var2, int var3);

   public static native int d(int var0, int var1, int var2, int var3);

   public static native int e(int var0, int var1);

   public static native int f(int[] var0, int var1, int var2);

   public static native int g(int var0, int var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8, int var9, int var10);

}
