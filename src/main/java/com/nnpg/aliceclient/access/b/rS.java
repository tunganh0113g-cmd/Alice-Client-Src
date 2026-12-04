package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class rS {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean(false);
   public static final int c = -1;
   public static final int d = 4096;
private rS() {
   }

   public static boolean a() {
      return !b.get() && dk.b();
   }

   public static int b(double[] var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, int var16) {
      if (a() && var1 >= 0 && var1 <= 4096) {
         if (var1 <= 0 || var0 != null && var0.length >= var1 * 6) {
            try {
               int var17 = a(var0, var1, var2, var4, var6, var8, var10, var12, var14, var16);
               return var17 >= 0 && var17 <= 15 ? var17 : -1;
            } catch (UnsatisfiedLinkError var18) {
               c("supportMaskBatch", var18);
               return -1;
            } catch (LinkageError | RuntimeException var19) {
               ReportOnce.report("NativeN12W2CombatMovement.supportMaskBatch", var19);
               return -1;
            }
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private static void c(String var0, UnsatisfiedLinkError var1) {
      b.set(true);
      ReportOnce.report("NativeN12W2CombatMovement." + var0, var1);
   }

   public static int d(double[] var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, int var16) {
      return a(var0, var1, var2, var4, var6, var8, var10, var12, var14, var16);
   }

   private static native int a(double[] var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, int var16);

   static {
      String[] var10000 = new String[1];
      _u("эۇݠ߰ܔѠ֭ՀݒЪг҇ݹ։ӊӸۖڝӺ۸߲ԘӍҦޛѣ", var10000, 0, 1, -814815647);
      _s = var10000;
      a = _s[0];
}

}
