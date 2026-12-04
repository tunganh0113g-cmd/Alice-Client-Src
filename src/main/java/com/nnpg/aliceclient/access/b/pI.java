package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class pI {
   public static final int a = 2;
   public static final int b = Integer.MIN_VALUE;
   private static final String c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
private pI() {
   }

   public static boolean a() {
      return !d.get() && dk.b();
   }

   private static void b(String var0, LinkageError var1) {
      d.set(true);
      ReportOnce.report("NativeN12CrouchRelease." + var0, var1);
   }

   public static Long c(int var0, int var1, boolean var2, boolean var3, int var4) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var1, var2, var3, var4);
      } catch (LinkageError var6) {
         b("holdStillStep", var6);
         return null;
      } catch (IllegalArgumentException var7) {
         ReportOnce.report("NativeN12CrouchRelease.holdStillStep", var7);
         return null;
      }
   }

   public static long d(int var0, int var1, boolean var2, boolean var3, int var4) {
      return a(var0, var1, var2, var3, var4);
   }

   public static native long a(int var0, int var1, boolean var2, boolean var3, int var4);

   static {
      String[] var10000 = new String[1];
      _u("ە\u07bfѼ݇ؓӽՅՐݵѱݞٯߛޣԒֽڑӆԣܼפڢ׳", var10000, 0, 1, -1398720171);
      _s = var10000;
      c = _s[0];
}

}
