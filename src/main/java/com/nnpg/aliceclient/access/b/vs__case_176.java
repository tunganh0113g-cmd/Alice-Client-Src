package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;

public final class vs {
   public static final int a = Integer.MIN_VALUE;
   public static final int b = 40;
   public static final int c = 0;
   public static final int d = 1;
   public static final int e = 2;
   public static final int f = 3;
   public static final int g = 8;
   private static volatile boolean h;
private vs() {
   }

   public static boolean a() {
      return !h && dk.b();
   }

   private static void b(LinkageError var0) {
      h = true;
      ReportOnce.report("NativeN12LayerPolicy.linkage", var0);
   }

   public static boolean c(int[] var0) {
      return var0 != null && var0.length == 3;
   }

   public static boolean d(int[] var0) {
      return var0 != null
         && var0.length == 8
         && (var0[3] == 0 || var0[3] == 1)
         && (var0[4] == 0 || var0[4] == 1)
         && (var0[5] == 0 || var0[5] == 1)
         && (var0[6] == 0 || var0[6] == 1);
   }

   public static boolean e(int[] var0, int var1) {
      if (a() && c(var0)) {
         try {
            int var2 = a(var0, var1);
            return var2 == 1;
         } catch (LinkageError var3) {
            b(var3);
            return false;
         } catch (IllegalArgumentException var4) {
            ReportOnce.report("NativeN12LayerPolicy.displayStep", var4);
            return false;
         }
      } else {
         return false;
      }
   }

   public static long f(int[] var0, int var1, boolean var2, boolean var3, int var4) {
      if (a() && d(var0)) {
         try {
            return b(var0, var1, var2, var3, var4);
         } catch (LinkageError var6) {
            b(var6);
            return -1L;
         } catch (IllegalArgumentException var7) {
            ReportOnce.report("NativeN12LayerPolicy.sessionTick", var7);
            return -1L;
         }
      } else {
         return -1L;
      }
   }

   public static int g(int[] var0, int var1) {
      return a(var0, var1);
   }

   public static long h(int[] var0, int var1, boolean var2, boolean var3, int var4) {
      return b(var0, var1, var2, var3, var4);
   }

   private static native int a(int[] var0, int var1);

   private static native long b(int[] var0, int var1, boolean var2, boolean var3, int var4);

}
