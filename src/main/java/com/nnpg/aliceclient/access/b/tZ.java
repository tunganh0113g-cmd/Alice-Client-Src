package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class tZ {
   public static final int a = 4096;
   public static final int b = 5;
   private static volatile boolean c;
private tZ() {
   }

   public static boolean a() {
      return !c && dk.b();
   }

   private static void b(LinkageError var0) {
      c = true;
      ReportOnce.report("NativeN12W2AutoTrapTargets.linkage", var0);
   }

   public static boolean c(int var0, double[] var1, boolean[] var2, double[] var3, double[] var4) {
      if (var0 < 0 || var0 >= 5) {
         return false;
      } else if (var1 != null && var2 != null && var3 != null && var4 != null) {
         int var5 = var1.length;
         return var5 <= 4096 && var2.length == var5 && var3.length == var5 && var4.length == var5;
      } else {
         return false;
      }
   }

   public static Integer d(int var0, double[] var1, boolean[] var2, double[] var3, double[] var4) {
      if (a() && c(var0, var1, var2, var3, var4)) {
         try {
            int var5 = a(var0, var1.length, var1, var2, var3, var4);
            int var6 = var1.length;
            if ((var6 != 0 || var5 != -1) && (var5 < 0 || var5 >= var6)) {
               ReportOnce.report("AutoTrapTargets.bestIndex native result", new IllegalStateException("unexpected candidate index: " + var5));
               return null;
            } else {
               return var5;
            }
         } catch (LinkageError var7) {
            b(var7);
            return null;
         } catch (RuntimeException var8) {
            ReportOnce.report("AutoTrapTargets.bestIndex native", var8);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int e(int var0, int var1, double[] var2, boolean[] var3, double[] var4, double[] var5) {
      return a(var0, var1, var2, var3, var4, var5);
   }

   private static native int a(int var0, int var1, double[] var2, boolean[] var3, double[] var4, double[] var5);

}
