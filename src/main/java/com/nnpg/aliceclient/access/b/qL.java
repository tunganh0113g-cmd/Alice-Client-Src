package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class qL {
   public static final int a = 5;
   public static final int b = 8;
   public static final int c = 3;
   private static final String d;
   private static final AtomicBoolean e = new AtomicBoolean(false);
private qL() {
   }

   public static boolean a() {
      return !e.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      e.set(true);
      ReportOnce.report("NativeN12CrystalIdWindow." + var0, var1);
   }

   public static boolean c(int[] var0, int var1, int var2) {
      return var0 != null && var0.length >= 3 && var0.length <= 8 && var1 > 0 && var1 <= 5 && var2 >= 0;
   }

   public static int[] d(int[] var0, int var1, int var2, int var3) {
      if (a() && c(var0, var1, var2)) {
         try {
            return a(var0, var1, var2, var3);
         } catch (UnsatisfiedLinkError var5) {
            b("selectAdaptiveWindow", var5);
            return null;
         } catch (IllegalArgumentException var6) {
            ReportOnce.report("NativeN12CrystalIdWindow.selectAdaptiveWindow", var6);
            return null;
         }
      } else {
         return null;
      }
   }

   public static int[] e(int[] var0, int var1, int var2, int var3) {
      return a(var0, var1, var2, var3);
   }

   private static native int[] a(int[] var0, int var1, int var2, int var3);

   static {
      String[] var10000 = new String[1];
      _u("٤ݱٽՅЄڃܗߋҾ\u058bٶݘܹܵݪڴߒֶؤцܮԡߖЎВ", var10000, 0, 1, -345598181);
      _s = var10000;
      d = _s[0];
}

}
