package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class rR {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean(false);
private rR() {
   }

   public static boolean a() {
      return !b.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      b.set(true);
      ReportOnce.report("NativeN12FakeNumbers." + var0, var1);
   }

   public static Double c(int var0) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0);
      } catch (UnsatisfiedLinkError var2) {
         b("parseMultiplier", var2);
         return null;
      } catch (LinkageError | RuntimeException var3) {
         ReportOnce.report("NativeN12FakeNumbers.parseMultiplier", var3);
         return null;
      }
   }

   public static double[] d(double var0) {
      if (!a()) {
         return null;
      }

      try {
         double[] var2 = b(var0);
         return var2 != null && var2.length == 3 ? var2 : null;
      } catch (UnsatisfiedLinkError var3) {
         b("trimParts", var3);
         return null;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12FakeNumbers.trimParts", var4);
         return null;
      }
   }

   public static double[] e(double var0) {
      if (!a()) {
         return null;
      }

      try {
         double[] var2 = c(var0);
         return var2 != null && var2.length == 5 ? var2 : null;
      } catch (UnsatisfiedLinkError var3) {
         b("formatParts", var3);
         return null;
      } catch (LinkageError | RuntimeException var4) {
         ReportOnce.report("NativeN12FakeNumbers.formatParts", var4);
         return null;
      }
   }

   public static double f(int var0) {
      return a(var0);
   }

   public static double[] g(double var0) {
      return b(var0);
   }

   public static double[] h(double var0) {
      return c(var0);
   }

   private static native double a(int var0);

   private static native double[] b(double var0);

   private static native double[] c(double var0);

   static {
      String[] var10000 = new String[1];
      _u("ۀЯܪ۽ѵޤ߃\u0600ߢޣҁܟؠӠԓߵ߭ұޯԏ\u05ce", var10000, 0, 1, 542394584);
      _s = var10000;
      a = _s[0];
}

}
