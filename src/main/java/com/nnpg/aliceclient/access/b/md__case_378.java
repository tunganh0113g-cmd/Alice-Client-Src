package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.GrimCombatCoordinator;

public record md(Object value) {
   private final Object a;

   private md(Object value) {
      this.a = value;
   }

   @Override
   public boolean equals(Object var1) {
      int var3 = -1046117912 - 1314045906;

      while (true) {
         int var10000;
         label32:
         switch (var3) {
            case 1934803478:
            default:
               if (var1 instanceof md) {
                  var3 = -1388593574;
                  var3 = oM.b(var3, 588979798);
               } else {
                  var3 = Math.max(
                        Math.max((-1697694594) + 1418114914, -110462223),
                        1182102867
                     )
                     ^ 891795268;
               }
               continue;
            case 1934803479:
               var10000 = 0;
               var3 = -500829003;
               var3 = oM.f(var3, -1456161578);
               break;
            case 1934803480:
               md var2 = (md)var1;
               if (this.a != var2.a) {
                  var3 = -1697694594;
                  var3 = oM.c(var3, -48150315);
                  continue;
               }

               var3 = -915125225;
               var3 = oM.d(var3, 364800720);
               switch (var3) {
                  case -1867715690:
                  default:
                     var10000 = 1;
                     var3 = -500829003;
                     var3 = oM.e(var3, 1611537646);
                     break label32;
                  case -1867715689:
                     uL.o(
                        1,
                        31,
                        255,
                        1,
                        15,
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(-1082130432),
                        Float.intBitsToFloat(1065353216)
                     );
                     GrimCombatCoordinator.tryCloseMovedEpochForEmergencyOffhandSwap();
                     return (boolean)((int)-1447746979L ^ true);
               }
            case 1934803481:
               return az.i(
                  2,
                  -1,
                  1,
                  5,
                  16
               );
         }

         while (true) {
            switch (var3) {
               case -626668657:
                  fS.values();
                  fd.a();
                  var3 = 969195677;
                  var3 = oM.a(var3, -398883312);
                  break;
               case -626668656:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   @Override
   public int hashCode() {
      return System.identityHashCode(this.a);
   }
}
