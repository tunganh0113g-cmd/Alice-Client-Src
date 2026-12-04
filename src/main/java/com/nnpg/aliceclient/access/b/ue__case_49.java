package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ue {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = -1;
   public static final int f = 0;
   public static final int g = 1;
   public static final int h = 2;
   public static final int i = 7;
   public static final int j = 14;
   private static final String k;
   private static final AtomicBoolean l = new AtomicBoolean();
private ue() {
   }

   public static boolean a() {
      return dk.b() && !l.get();
   }

   private static void b(LinkageError var0) {
      l.set(true);
      ReportOnce.report("n12_hole_class.native", var0);
   }

   public static boolean c(int var0) {
      return var0 >= 0 && var0 <= 3;
   }

   public static boolean d(int[] var0) {
      if (var0 != null && var0.length == 7) {
         for (int var4 : var0) {
            if (!c(var4)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean e(int[] var0) {
      if (var0 != null && var0.length == 14) {
         for (int var4 : var0) {
            if (!c(var4)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean f(int var0) {
      return var0 == -1 || var0 == 0 || var0 == 1 || var0 == 2;
   }

   public static Integer g(int[] var0) {
      if (a() && d(var0)) {
         try {
            int var1 = a(var0);
            if (f(var1)) {
               return var1;
            }

            ReportOnce.report("n12_hole_class.native.classify.result", new IllegalStateException("invalid native hole classification"));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("n12_hole_class.native.classify", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Integer h(int[] var0) {
      if (a() && e(var0)) {
         try {
            int var1 = b(var0);
            if (f(var1)) {
               return var1;
            }

            ReportOnce.report("n12_hole_class.native.classifyDouble.result", new IllegalStateException("invalid native double-hole classification"));
            return null;
         } catch (LinkageError var2) {
            b(var2);
            return null;
         } catch (IllegalArgumentException var3) {
            ReportOnce.report("n12_hole_class.native.classifyDouble", var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int i(int[] var0) {
      return a(var0);
   }

   public static int j(int[] var0) {
      return b(var0);
   }

   private static native int a(int[] var0);

   private static native int b(int[] var0);

   static {
      String[] var10000 = new String[1];
      _u("٨֜ڳߘڱҥЖۤךіФפЂܵؠ\u07baӶԻتؐجל", var10000, 0, 1, -1587420087);
      _s = var10000;
      k = _s[0];
}

}
