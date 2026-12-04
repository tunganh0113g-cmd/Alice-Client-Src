package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class ma {
   private static final String a;
   public static final int b = 1;
   public static final int c = 2;
   private static volatile boolean d;
private ma() {
   }

   public static boolean a() {
      return !d && dk.b();
   }

   private static void b(LinkageError var0) {
      d = true;
      ReportOnce.report("NativeN12NoRenderFlags.linkage", var0);
   }

   public static Long c(long var0, int var2, boolean var3) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var3);
      } catch (LinkageError var5) {
         b(var5);
         return null;
      } catch (IllegalArgumentException var6) {
         ReportOnce.report("NoRender.withFlag native", var6);
         return null;
      }
   }

   public static Boolean d(long var0, int var2) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2);
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NoRender.hasFlag native", var5);
         return null;
      }
   }

   public static Integer e(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (!a()) {
         return null;
      }

      try {
         return c(var0, var1, var2, var3, var4, var5);
      } catch (LinkageError var7) {
         b(var7);
         return null;
      } catch (IllegalArgumentException var8) {
         ReportOnce.report("NoRender.skyFog native", var8);
         return null;
      }
   }

   public static long f(long var0, int var2, boolean var3) {
      return a(var0, var2, var3);
   }

   public static boolean g(long var0, int var2) {
      return b(var0, var2);
   }

   public static int h(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return c(var0, var1, var2, var3, var4, var5);
   }

   private static native long a(long var0, int var2, boolean var3);

   private static native boolean b(long var0, int var2);

   private static native int c(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5);

   static {
      String[] var10000 = new String[1];
      _u("ٸ\u07b5\u05ecЙݑ\u070fӺҺשжܡ؆Ԇߪљӟߢމ\u05f7ֿԮןԙߺޑۂԸ\u05f6ѬԶӃ", var10000, 0, 1, -556526499);
      _s = var10000;
      a = _s[0];
}

}
