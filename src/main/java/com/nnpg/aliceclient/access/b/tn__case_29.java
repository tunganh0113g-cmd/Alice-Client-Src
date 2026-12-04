package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class tn {
   public static final int a = 256;
   private static final String b;
   private static final AtomicBoolean c = new AtomicBoolean(false);
private tn() {
   }

   public static boolean a() {
      return !c.get() && dk.b();
   }

   private static void b(String var0, UnsatisfiedLinkError var1) {
      c.set(true);
      ReportOnce.report("NativeN12SpawnerAccount." + var0, var1);
   }

   public static long[] c(int var0, int var1, int var2, boolean var3) {
      if (!a()) {
         return null;
      }

      try {
         long[] var4 = a(var0, var1, var2, var3);
         return var4 != null && var4.length == 4 ? var4 : null;
      } catch (UnsatisfiedLinkError var5) {
         b("reconcileSlot", var5);
         return null;
      } catch (LinkageError | RuntimeException var6) {
         ReportOnce.report("NativeN12SpawnerAccount.reconcileSlot", var6);
         return null;
      }
   }

   public static long[] d(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5) {
      if (!a()) {
         return null;
      }

      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         int var6 = var0.length;
         if (var6 <= 256 && var1.length == var6 && var2.length == var6 && var3.length == var6 && var4.length == var6 && var5.length == var6) {
            try {
               long[] var7 = b(var0, var1, var2, var3, var4, var5);
               return var7 != null && var7.length == 2 ? var7 : null;
            } catch (UnsatisfiedLinkError var8) {
               b("reconcileBatch", var8);
               return null;
            } catch (LinkageError | RuntimeException var9) {
               ReportOnce.report("NativeN12SpawnerAccount.reconcileBatch", var9);
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static long[] e(int var0, int var1, int var2, boolean var3) {
      return a(var0, var1, var2, var3);
   }

   public static long[] f(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5) {
      return b(var0, var1, var2, var3, var4, var5);
   }

   private static native long[] a(int var0, int var1, int var2, boolean var3);

   private static native long[] b(int[] var0, int[] var1, int[] var2, int[] var3, int[] var4, int[] var5);

   static {
      String[] var10000 = new String[1];
      _u("ݪڷҪݭҮٯۣڵЅҷԄߡۺݗ\u0605ҴҮ۬ۚ܉۟Ӻҟْ", var10000, 0, 1, 1334256447);
      _s = var10000;
      b = _s[0];
}

}
