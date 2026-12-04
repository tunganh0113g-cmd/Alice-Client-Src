package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import net.minecraft.util.hit.BlockHitResult;

public final class mS {
   private long a;
   private jo b;
   private long c;
public void a() {
      this.a = this.a + (Long.parseUnsignedLong("8saed9moiahev", 32) ^ -8202799512710461986L);
   }

   public boolean b(BlockHitResult var1) {
      int var2 = -1282056505;
      var2 = jC.d(var2, -1463338198);

      while (true) {
         switch (var2) {
            case 1294109154:
            default:
               break;
            case 1294109155:
               return this.e(new qw(var1.getBlockPos().toImmutable()));
            case 1294109156:
               this.d();
               return (boolean)((int)1370801294L ^ true);
            case 1294109157:
               nk.v();
               GrimExperimentalContract.predictedIdAirborne();
         }

         if (var1 == null) {
            var2 = -87423484;
            var2 = jC.c(var2, -1145715389);
         } else {
            var2 = 920598805;
            var2 = jC.b(var2, 1607559108);
         }
      }
   }

   public boolean c(int var1) {
      return this.e(new eB(var1));
   }

   public void d() {
      this.b = null;
   }

   private boolean e(jo var1) {
      int var2 = (
            ((1520774158) + (1156478803)) * (1321866729)
               ^ 1974370254
               ^ 321858284
         )
         + -361062311;

      while (true) {
         switch (var2) {
            case -1622368830:
               return (boolean)(1);
            case -1622368829:
               if (this.a <= this.c) {
                  var2 = 1765814807 / 7 ^ -1874479491;
               } else {
                  var2 = -2145431473;
                  var2 = jC.a(var2, -1499657785);
               }
               break;
            case -1622368828:
            default:
               if (!var1.equals(this.b)) {
                  var2 = (-576574978) * (1298928887) + (-10075725);
               } else {
                  var2 = Math.max((2091412183) + (-1262834361), 1061181949)
                     - -1611416518;
               }
               break;
            case -1622368827:
               this.b = var1;
               this.c = this.a;
               return (boolean)((int)609997119L ^ true);
            case -1622368826:
               this.b = null;
               return (boolean)(1);
            case -1622368825:
               return (boolean)((int)-1991307068L ^ true);
         }
      }
   }

}
