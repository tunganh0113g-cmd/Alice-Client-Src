package com.nnpg.aliceclient.access.b;

import net.minecraft.item.Item;

public final class H {
   public static final int a = -1;
   public static final int b = -2;
   private final ba c;

   public H(Object var1) {
      this.c = new ba(var1);
   }

   public int a(Item var1, int var2) {
      return k(this.c.d(var1, var2));
   }

   public int b(Item var1, int var2) {
      return k(this.c.e(var1, var2));
   }

   public int c(Item var1, int var2) {
      return k(this.c.f(var1, var2));
   }

   public int d(Item var1, int var2) {
      return k(this.c.g(var1, var2));
   }

   public int e(Item var1, int var2, int var3) {
      return k(this.c.h(var1, var2, var3));
   }

   public void f() {
      this.c.k();
   }

   public void g() {
      this.c.l();
   }

   public void h() {
      this.c.m();
   }

   public int i() {
      return this.c.o();
   }

   public static void j() {
      ba.c();
   }

   private static int k(sU var0) {
      int var2 = Math.max(295876275, 171814857) - 1258585171 - (-1930067236);

      while (true) {
         switch (var2) {
            case 967358340:
            default:
               if (var0 instanceof un) {
                  var2 = 1755244245;
                  var2 = rL.b(var2, -1333702331);
               } else {
                  var2 = -2091595757;
                  var2 = rL.a(var2, 1053831380);
               }
               break;
            case 967358341:
               return -2;
            case 967358342:
               return -1;
            case 967358343:
               if (var0 == sU.a) {
                  var2 = ((-1197787023) * 314540093 + (1020515278)) / 7
                     ^ -979092066;
               } else {
                  var2 = Math.max(
                        Math.max((-1244275584 - 1887173119) / 12, -1268700199),
                        -1333514207
                     )
                     + (870398460);
               }
               break;
            case 967358344:
               un var1 = (un)var0;
               return var1.a();
            case 967358345:
               return 0;
         }
      }
   }
}
