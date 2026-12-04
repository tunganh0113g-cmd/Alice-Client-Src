package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class aq {
   public static final int a = 60;
   private static volatile boolean b;
private aq() {
   }

   public static boolean a() {
      return !b && dk.b();
   }

   private static void b(LinkageError var0) {
      b = true;
      ReportOnce.report("NativeN12W2SettingsPanel.linkage", var0);
   }

   public static int[] c(int var0, int var1, boolean var2) {
      if (!a()) {
         return null;
      }

      try {
         int[] var3 = a(var0, var1, var2);
         if (var3 != null && var3.length == 12) {
            return var3;
         }

         ReportOnce.report("NativeN12W2SettingsPanel.arrowRects.result", new IllegalStateException("invalid arrow rects"));
         return null;
      } catch (LinkageError var4) {
         b(var4);
         return null;
      } catch (IllegalArgumentException var5) {
         ReportOnce.report("NativeN12W2SettingsPanel.arrowRects", var5);
         return null;
      }
   }

   public static Integer d(int var0, boolean var1) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var1);
      } catch (LinkageError var3) {
         b(var3);
         return null;
      } catch (IllegalArgumentException var4) {
         ReportOnce.report("NativeN12W2SettingsPanel.actionButtonWidth", var4);
         return null;
      }
   }

   public static int[] e(int var0) {
      if (!a()) {
         return null;
      }

      try {
         int[] var1 = c(var0);
         if (var1 != null && var1.length == 2) {
            return var1;
         }

         ReportOnce.report("NativeN12W2SettingsPanel.fixedFirstColumns.result", new IllegalStateException("invalid column pair"));
         return null;
      } catch (LinkageError var2) {
         b(var2);
         return null;
      } catch (IllegalArgumentException var3) {
         ReportOnce.report("NativeN12W2SettingsPanel.fixedFirstColumns", var3);
         return null;
      }
   }

   public static int f(int var0, boolean var1) {
      return !var1 ? var0 : Math.max(Math.min(var0, 60), var0 * 58 / 100);
   }

   public static int[] g(int var0) {
      int var1 = Math.min(60, var0 / 2);
      return new int[]{var1, Math.max(0, var0 - var1)};
   }

   public static int[] h(int var0, int var1, boolean var2) {
      int[] var3 = new int[12];

      for (int var4 = 0; var4 < 3; var4++) {
         if (var2) {
            var3[var4 * 4] = var0 + var4;
            var3[var4 * 4 + 1] = var1 - 1 + var4;
            var3[var4 * 4 + 2] = var0 + 5 - var4;
            var3[var4 * 4 + 3] = var1 + var4;
         } else {
            var3[var4 * 4] = var0 + 1 + var4;
            var3[var4 * 4 + 1] = var1 - 2 + var4;
            var3[var4 * 4 + 2] = var0 + 2 + var4;
            var3[var4 * 4 + 3] = var1 + 3 - var4;
         }
      }

      return var3;
   }

   public static int[] i(int var0, int var1, boolean var2) {
      return a(var0, var1, var2);
   }

   public static int j(int var0, boolean var1) {
      return b(var0, var1);
   }

   public static int[] k(int var0) {
      return c(var0);
   }

   private static native int[] a(int var0, int var1, boolean var2);

   private static native int b(int var0, boolean var1);

   private static native int[] c(int var0);

}
