package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class uK {
   public static final int a = -1;
   private static final String b;
   private static final AtomicBoolean c = new AtomicBoolean(false);
private uK() {
   }

   public static boolean a() {
      return !c.get() && dk.b();
   }

   public static Integer b(int var0) {
      if (!a()) {
         return null;
      }

      try {
         int var1 = a(var0);
         return var1 != -1 && (var1 & 0xFF000000) == 0 ? var1 : null;
      } catch (UnsatisfiedLinkError var2) {
         e("vivid", var2);
         return null;
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12W2BlockColors.vivid", var3);
         return null;
      }
   }

   public static int c(int var0) {
      return a(var0);
   }

   public static boolean d() {
      return b();
   }

   private static void e(String var0, UnsatisfiedLinkError var1) {
      c.set(true);
      ReportOnce.report("NativeN12W2BlockColors." + var0, var1);
   }

   private static native int a(int var0);

   private static native boolean b();

   static {
      String[] var10000 = new String[1];
      _u("ԾѶܻԘԚҸזߟӅДԯֵաғۛЎۃݛޗנֿդژ", var10000, 0, 1, -253757999);
      _s = var10000;
      b = _s[0];
}

}
