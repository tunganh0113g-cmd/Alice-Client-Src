package com.nnpg.aliceclient.access.b;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public final class ec {
private ec() {
   }

   public static BlockPos a(Entity var0) {
      int var6 = Math.max(-663188269 / (4) * (564340185), -398035372)
            / (4)
         ^ -419891506;
      switch (var6) {
         case -396323084:
            eG.a();
            fH.s(
               5,
               31,
               2,
               0,
               0,
               16,
               Double.longBitsToDouble(Long.parseUnsignedLong("6rog8c047qnkl", 32) ^ 3295236760903966357L)
            );
         case -396323083:
         default:
            double var1 = var0.getY();
            double var3 = Math.floor(var1);
            if (var1 - var3 > Double.longBitsToDouble(Long.parseUnsignedLong("b7tk9hd9jauld", 32) ^ -8349937511225826505L)) {
               var6 = Math.max(-1007450851, 1091941759)
                  + (1666965546)
                  - (831970748);
            } else {
               var6 = 1555030667;
               var6 = bU.a(var6, -1418675338);
            }

            double var10000;
            switch (var6) {
               case 1926936555:
                  throw null;
               case 1926936556:
                  var10000 = var3;
                  var6 = Math.max(1759669604, -174722640) ^ -476480426 ^ -913673461;
                  break;
               case 1926936557:
               default:
                  var10000 = var3 + Double.longBitsToDouble(Long.parseUnsignedLong("bneku1e8o7a05", 32) ^ -8914138739903322107L);
                  var6 = Math.max(1759669604, -174722640)
                     ^ -476480426
                     ^ -913673461;
            }

            switch (var6) {
               case 1123115578:
                  gn.e(
                     -2,
                     16,
                     (boolean)((int)714950144L ^ true),
                     (boolean)((int)-756679444L ^ true),
                     (boolean)(0),
                     (boolean)((int)-568319025L ^ true),
                     (boolean)((int)336436615L ^ true),
                     (boolean)(0),
                     (boolean)((int)1873228995L ^ true),
                     (boolean)(0),
                     (boolean)((int)-1354672898L ^ true),
                     (boolean)((int)-1807314188L ^ true),
                     (boolean)((int)-1265119583L ^ true)
                  );
                  mJ.j(
                     -1,
                     100,
                     -8,
                     1,
                     2,
                     100,
                     -1,
                     -1,
                     -1,
                     31
                  );
               case 1123115577:
               default:
                  int var5 = (int)var10000;
                  return new BlockPos(var0.getBlockX(), var5, var0.getBlockZ());
            }
      }
   }

}
