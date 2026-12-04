package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import net.minecraft.util.math.BlockPos;

public record vY(BlockPos base, BlockPos xAxis, BlockPos zAxis) {
   private final BlockPos a;
   private final BlockPos b;
   private final BlockPos c;
public vY(BlockPos base, BlockPos xAxis, BlockPos zAxis) {
      this.a = base;
      this.b = xAxis;
      this.c = zAxis;
   }

   public BlockPos a(int var1, int var2, int var3) {
      int var5 = (379214633) * -2139346281 + 196087123;
      switch (var5) {
         case 1535937666:
         default:
            int[] var4 = eT.k(this.a.getX(), this.a.getY(), this.a.getZ(), this.b.getX(), this.b.getZ(), this.c.getX(), this.c.getZ(), var1, var2, var3);
            if (var4 != null) {
               var5 = ((584414412) - 1348378982) / 2 ^ -1162226544;
            } else {
               var5 = -1278490666;
               var5 = uI.c(var5, 2101046375);
            }

            switch (var5) {
               case 1401077026:
                  return new BlockPos(
                     this.a.getX() + this.b.getX() * var1 + this.c.getX() * var3,
                     this.a.getY() + var2,
                     this.a.getZ() + this.b.getZ() * var1 + this.c.getZ() * var3
                  );
               case 1401077027:
               default:
                  return new BlockPos(var4[0], var4[1], var4[2]);
               case 1401077028:
                  GameJoinedEvent.get();
                  t.p(
                     -6,
                     Double.longBitsToDouble(Long.parseUnsignedLong("3g3snkilgtmbi", 32) ^ -8647026026027755150L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("o4f0hlrl3scr", 32) ^ 869723101256085915L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("fq7b7mckjqs05", 32) ^ -4811700707679965179L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("bovlru68c5jue", 32) ^ 256348874996895694L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9o8vn1mguc3ls", 32) ^ -6641693387518505284L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("d55bfhkv27udj", 32) ^ 7882829375205538227L),
                     (boolean)(0),
                     -1
                  );
                  return null;
            }
         case 1535937667:
            throw null;
      }
   }

   public int b(int var1, int var2) {
      int var4 = 1897898518 * 2099568107 - -1528604402 - -1609618879;
      switch (var4) {
         case 1797014755:
         default:
            int[] var3 = eT.k(
               this.a.getX(),
               this.a.getY(),
               this.a.getZ(),
               this.b.getX(),
               this.b.getZ(),
               this.c.getX(),
               this.c.getZ(),
               var1,
               0,
               var2
            );
            if (var3 != null) {
               var4 = 688812204;
               var4 = uI.a(var4, 158693051);
            } else {
               var4 = Math.max(
                        Math.max((-623366787) * (-1190348821), -931788157),
                        762947942
                     )
                     * -901405313
                  ^ 63289;
            }

            switch (var4) {
               case 503787683:
                  return (var1 - this.a.getX()) * this.b.getX() + (var2 - this.a.getZ()) * this.b.getZ();
               case 503787684:
               default:
                  return var3[3];
               case 503787685:
                  mn.b(
                     Float.intBitsToFloat(0),
                     Float.intBitsToFloat(1120403456),
                     Float.intBitsToFloat(-1082130432),
                     Float.intBitsToFloat(1073741824)
                  );
                  return fl.a();
            }
         case 1797014756:
            return 1;
      }
   }

   public int c(int var1, int var2) {
      int var4 = ((1500426658) - (2059657515)) * 2078103039 - -2044013705;
      switch (var4) {
         case 552424977:
            cw.f(
               5,
               -4,
               1,
               0,
               1,
               Double.longBitsToDouble(Long.parseUnsignedLong("br68sl76ju1pg", 32) ^ -173075595058542800L),
               1
            );
            tU.values();
         case 552424978:
         default:
            int[] var3 = eT.k(
               this.a.getX(),
               this.a.getY(),
               this.a.getZ(),
               this.b.getX(),
               this.b.getZ(),
               this.c.getX(),
               this.c.getZ(),
               var1,
               0,
               var2
            );
            if (var3 != null) {
               var4 = (-721400181 - -1098295337) / 14 + (-1729893156);
            } else {
               var4 = 1011585291;
               var4 = uI.b(var4, -1122749399);
            }

            switch (var4) {
               case -1702972076:
                  GrimCombatCoordinator.pp$2ef9c39d$bridgeSlot(1);
                  return 2;
               case -1702972075:
                  return (var1 - this.a.getX()) * this.c.getX() + (var2 - this.a.getZ()) * this.c.getZ();
               case -1702972074:
               default:
                  return var3[4];
            }
      }
   }

   public BlockPos d() {
      return this.a;
   }

   public BlockPos e() {
      return this.b;
   }

   public BlockPos f() {
      return this.c;
   }

}
