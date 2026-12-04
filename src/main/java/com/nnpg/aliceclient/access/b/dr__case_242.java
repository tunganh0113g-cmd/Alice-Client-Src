package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.BlockPos;

public record dr(List<BlockPos> cells, int lowestMissingY, int missingCount) {
   private final List<BlockPos> a;
   private final int b;
   private final int c;
public dr(List<BlockPos> cells, int lowestMissingY, int missingCount) {
      this.a = cells;
      this.b = lowestMissingY;
      this.c = missingCount;
   }

   public boolean a() {
      int var1 = Math.max(
            ((1323203674) / 15 ^ 1754592994) + (-1530954147),
            -1219059119
         )
         + (-1395064135);

      int var10000;
      label20:
      while (true) {
         switch (var1) {
            case -1083211842:
            default:
               if (this.c == 0) {
                  var1 = (-1465357833 - 1685301280)
                        * 1169912477
                        / (4)
                     ^ 1208031240;
               } else {
                  var1 = Math.max(
                        Math.max(2110176043, -594924306) - (-149151701),
                        517473231
                     )
                     + -1600685071;
               }
               break;
            case -1083211841:
               var10000 = 1;
               var1 = (978231676 - (-624229260) ^ -1323416904 ^ 1233305393)
                  + (-624046680);
               break label20;
            case -1083211839:
               ai.t(
                  2,
                  1,
                  -2,
                  -1,
                  -7,
                  9,
                  0
               );
            case -1083211840:
               var10000 = 0;
               var1 = 978231676;
               var1 = mG.a(var1, 1655125345);
               break label20;
         }
      }

      switch (var1) {
         case -2115162584:
            bR.q(1, Double.longBitsToDouble(Long.parseUnsignedLong("f9up1glq37ik8", 32) ^ -794004052236842360L));
            rD.a();
         case -2115162583:
         default:
            return (boolean)var10000;
      }
   }

   public List<BlockPos> b() {
      return this.a;
   }

   public int c() {
      return this.b;
   }

   public int d() {
      return this.c;
   }

}
