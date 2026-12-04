package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class sn {
   public static final int a = 4096;
   public static final int b = 4096;
   public static final int c = 1024;
   public static final int d = 0;
   public static final int e = 1;
   public static final int f = 2;
   public static final int g = 3;
   public static final int h = -1;
   public static final int i = 0;
   public static final int j = 1;
   public static final int k = 2;
   public static final int l = 3;
   public static final int m = -1;
   public static final int n = 0;
   public static final int o = 1;
   public static final int p = 2;
   public static final int q = 3;
   private static volatile boolean r;
private sn() {
   }

   public static boolean a() {
      return !r && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      r = true;
      ReportOnce.report("NativeN12UpperSupport." + var0, var1);
   }

   private static boolean c(int var0) {
      return var0 >= 0 && var0 <= 3;
   }

   private static boolean d(int var0) {
      return var0 >= -1 && var0 <= 3;
   }

   private static boolean e(int var0) {
      return var0 >= -1 && var0 <= 3;
   }

   public static boolean f(int[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length == var1.length && var0.length <= 4096) {
            for (int var5 : var1) {
               if (!d(var5)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean g(int[] var0) {
      if (var0 != null && var0.length <= 4096) {
         for (int var4 : var0) {
            if (!e(var4)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int h(int var0, int[] var1, int[] var2) {
      if (a() && f(var1, var2)) {
         try {
            int var3 = a(var0, var1, var2);
            return c(var3) ? var3 : -1;
         } catch (LinkageError var4) {
            b("required", var4);
            return -1;
         } catch (IllegalArgumentException var5) {
            ReportOnce.report("NativeN12UpperSupport.required", var5);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int i(int[] var0) {
      if (a() && g(var0)) {
         try {
            int var1 = b(var0);
            return c(var1) ? var1 : -1;
         } catch (LinkageError var2) {
            b("stateFace", var2);
            return -1;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("NativeN12UpperSupport.stateFace", var3);
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static int[] j(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (a() && l(var0, var1, var2, var3)) {
         try {
            int[] var4 = c(var0, var1, var2, var3);
            if (var4 != null && var4.length == var0.length) {
               for (int var8 : var4) {
                  if (!c(var8)) {
                     return null;
                  }
               }

               return var4;
            } else {
               return null;
            }
         } catch (LinkageError var9) {
            b("requiredBatch", var9);
            return null;
         } catch (IllegalArgumentException var10) {
            ReportOnce.report("NativeN12UpperSupport.requiredBatch", var10);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] k(int[] var0, int[] var1) {
      if (a() && m(var0, var1)) {
         int var2 = var0.length - 1;

         try {
            int[] var3 = d(var0, var1);
            if (var3 != null && var3.length == var2) {
               for (int var7 : var3) {
                  if (!c(var7)) {
                     return null;
                  }
               }

               return var3;
            } else {
               return null;
            }
         } catch (LinkageError var8) {
            b("stateFaceBatch", var8);
            return null;
         } catch (IllegalArgumentException var9) {
            ReportOnce.report("NativeN12UpperSupport.stateFaceBatch", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean l(int[] var0, int[] var1, int[] var2, int[] var3) {
      if (var0 != null && var1 != null && f(var2, var3)) {
         return var0.length <= 1024 && var1.length == var0.length + 1 ? n(var1, var2.length) : false;
      } else {
         return false;
      }
   }

   private static boolean m(int[] var0, int[] var1) {
      if (var0 != null && var0.length != 0 && g(var1)) {
         int var2 = var0.length - 1;
         return var2 > 1024 ? false : n(var0, var1.length);
      } else {
         return false;
      }
   }

   private static boolean n(int[] var0, int var1) {
      if (var0[0] == 0 && var0[var0.length - 1] == var1) {
         int var2 = 0;

         for (int var6 : var0) {
            if (var6 < var2 || var6 > var1) {
               return false;
            }

            var2 = var6;
         }

         return true;
      } else {
         return false;
      }
   }

   public static int o(int var0, int[] var1, int[] var2) {
      return a(var0, var1, var2);
   }

   public static int p(int[] var0) {
      return b(var0);
   }

   public static int[] q(int[] var0, int[] var1, int[] var2, int[] var3) {
      return c(var0, var1, var2, var3);
   }

   public static int[] r(int[] var0, int[] var1) {
      return d(var0, var1);
   }

   private static native int a(int var0, int[] var1, int[] var2);

   private static native int b(int[] var0);

   private static native int[] c(int[] var0, int[] var1, int[] var2, int[] var3);

   private static native int[] d(int[] var0, int[] var1);

}
