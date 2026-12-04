package com.nnpg.aliceclient.access.b;

import java.util.HashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class qE {
   private final HashMap<BlockPos, Boolean> a = new HashMap<>();
   private final HashMap<BlockPos, Vec3d> b = new HashMap<>();

   public boolean a(BlockPos var1, MinecraftClient var2) {
      int var5 = 1057971241;
      var5 = lq.c(var5, 2057672003);
      switch (var5) {
         case 1333604964:
            rW.c(15, 7, 0);
         case 1333604965:
         default:
            Boolean var3 = this.a.get(var1);
            if (var3 != null) {
               var5 = 703192747;
               var5 = lq.b(var5, 245698325);
            } else {
               var5 = 1267536376;
               var5 = lq.a(var5, 1216843318);
            }

            switch (var5) {
               case -543402887:
                  return (boolean)((int)2106032131L ^ true);
               case -543402886:
               default:
                  return var3;
               case -543402885:
                  boolean var4 = hY.ah(var1, var2);
                  this.a.put(var1.toImmutable(), var4);
                  return var4;
            }
      }
   }

   public Vec3d b(BlockPos var1, MinecraftClient var2) {
      int var5 = 131337856;
      var5 = lq.f(var5, 394496908);

      while (true) {
         switch (var5) {
            case -1570184566:
            default:
               Vec3d var3 = this.b.get(var1);
               if (var3 != null) {
                  var5 = Math.max(
                        1399851947 * -116044665 ^ 680980127, -1609953112
                     )
                     + (-293346271);
               } else {
                  var5 = 577671754;
                  var5 = lq.e(var5, 759517991);
               }

               switch (var5) {
                  case -1853298221:
                  default:
                     return var3;
                  case -1853298220:
                     Vec3d var4 = hY.ae(var1, var2);
                     this.b.put(var1.toImmutable(), var4);
                     return var4;
                  case -1853298219:
                     ur.c(1000, 1, -1);
                     return null;
               }
            case -1570184565:
               nV.a();
               sC.aa((boolean)(0), -6, 3);
               var5 = 232282189;
               var5 = lq.d(var5, -75743992);
         }
      }
   }
}
