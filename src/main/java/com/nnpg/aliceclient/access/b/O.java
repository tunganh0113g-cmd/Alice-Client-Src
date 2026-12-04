package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.concurrent.atomic.AtomicBoolean;

public final class O {
   private static final String a;
   private static final AtomicBoolean b = new AtomicBoolean();
private O() {
   }

   public static boolean a() {
      return dk.b() && !b.get();
   }

   private static void b(LinkageError var0) {
      b.set(true);
      ReportOnce.report("n12w2_auto_trap_aim.native", var0);
   }

   public static Float c(
      double var0,
      double var2,
      double var4,
      float var6,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      int var19,
      double var20
   ) {
      if (!a()) {
         return null;
      }

      try {
         return a(var0, var2, var4, var6, var7, var9, var11, var13, var15, var17, var19, var20);
      } catch (LinkageError var23) {
         b(var23);
         return null;
      } catch (IllegalArgumentException var24) {
         ReportOnce.report("n12w2_auto_trap_aim.native.solvePitch", var24);
         return null;
      }
   }

   public static Integer d(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24
   ) {
      if (!a()) {
         return null;
      }

      try {
         return b(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24);
      } catch (LinkageError var27) {
         b(var27);
         return null;
      } catch (IllegalArgumentException var28) {
         ReportOnce.report("n12w2_auto_trap_aim.native.entryFace", var28);
         return null;
      }
   }

   public static native float a(
      double var0,
      double var2,
      double var4,
      float var6,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      int var19,
      double var20
   );

   public static native int b(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24
   );

   static {
      String[] var10000 = new String[1];
      _u("ܺҖ֓߷ԋܛү֏Ӥݜבܖ٠ߩӽجӡ\u07b5Щոӳܿݖڒх߳ڻ", var10000, 0, 1, -339321685);
      _s = var10000;
      a = _s[0];
}

}
