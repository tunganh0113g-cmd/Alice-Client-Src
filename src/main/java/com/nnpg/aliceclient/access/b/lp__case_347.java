package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.SkyBridge;
import com.nnpg.aliceclient.render.NametagUtils;
import net.minecraft.block.BlockState;
import net.minecraft.block.HopperBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public record lp(MinecraftClient mc) implements cC {
   private final MinecraftClient a;
private lp(MinecraftClient mc) {
      this.a = mc;
   }

   @Override
   public boolean loaded(BlockPos var1) {
      return this.a.world.isPosLoaded(var1);
   }

   @Override
   public boolean support(BlockPos var1) {
      int var3 = -648957982;
      var3 = o.a(var3, -1510856930);

      while (true) {
         switch (var3) {
            case -157607677:
               SkyBridge.lastSky();
               x.g(
                  32,
                  (boolean)((int)1619153117L ^ true),
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("2diehjqngiclp", 32) ^ 2794995523231756985L)
               );
               var3 = 200925586 + (-1969992660) - (1088799101);
               break;
            case -157607676:
            default:
               BlockState var2 = this.a.world.getBlockState(var1);
               if (!var2.isAir()) {
                  var3 = (-1452570330) / (13) / (14)
                     - (-2062369671)
                     - -914406768;
               } else {
                  var3 = Math.max(
                        Math.max(1304578517 ^ 728573147, 1864179283), 903963663
                     )
                     - (817068476)
                     - (-1921684475);
               }

               int var10000;
               label27:
               while (true) {
                  switch (var3) {
                     case -1326172014:
                        var10000 = 0;
                        var3 = Math.max(2091908096, 1569942592) / 14
                              - 1630640356
                           ^ -381019201;
                        break label27;
                     case -1326172012:
                     default:
                        if (!var2.isReplaceable()) {
                           var3 = (1068840247 + 1712396017)
                                    * -1462862403
                                 - (-145194607)
                              ^ 2006517604;
                        } else {
                           var3 = Math.max(
                                 Math.max(1304578517 ^ 728573147, 1864179283),
                                 903963663
                              )
                              - 817068476
                              - -1921684475;
                        }
                        break;
                     case -1326172011:
                        vS.h(-6);
                        eU.b(
                           (boolean)(1),
                           (boolean)((int)773913917L ^ true),
                           (boolean)(0),
                           (boolean)((int)386725899L ^ true)
                        );
                     case -1326172013:
                        var10000 = 1;
                        var3 = Math.max(2091908096, 1569942592) / 14
                              - (1630640356)
                           ^ -381019201;
                        break label27;
                  }
               }

               switch (var3) {
                  case 1325170029:
                  default:
                     return (boolean)var10000;
                  case 1325170030:
                     throw null;
               }
         }
      }
   }

   @Override
   public VoxelShape outline(BlockPos var1) {
      return this.a.world.getBlockState(var1).getOutlineShape(this.a.world, var1);
   }

   @Override
   public boolean blocksTarget(BlockPos var1, Box var2) {
      return qY.z(this.a, var1, var2);
   }

   @Override
   public boolean allowsSupport(BlockPos var1, BlockPos var2, BlockPos var3) {
      int var6 = (-1587387058 * (694270097) - 1353748052) * (1647190213)
         - (-2110912205);
      BlockState var4;

      var6 = switch (var6) {
         default -> {
            var4 = qY.l(var1);
            if (var4 != null) {
               yield Math.max(Math.max(-1564235026, 1339664472), -122594970)
                     * (236262215)
                     * -1858444853
                  + -519771700;
            } else {
               yield ((1661601931) / 16 * 1503649899 ^ -1131633717)
                  + -902934220;
            }
         }
         case 1460652176 -> throw null;
      };

      Direction var10000;
      label28:
      while (true) {
         switch (var6) {
            case 1845300292:
            default:
               if (var4.getBlock() instanceof HopperBlock) {
                  var6 = (
                        Math.max(284446069 * (1614929881) ^ 495780810, 1716298034)
                           ^ -207644555
                     )
                     + -668347649;
               } else {
                  var6 = (
                        (1661601931) / 16 * (1503649899) ^ -1131633717
                     )
                     + (-902934220);
               }
               break;
            case 1845300293:
               iz.m(Double.longBitsToDouble(Long.parseUnsignedLong("9e7e5e2rho1pp", 32) ^ -7557667511758747847L), -1);
               bB.f(
                  -14230,
                  0,
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)507894791L ^ true)
               );
               var6 = 1380394013;
               var6 = o.b(var6, 775762932);
               break;
            case 1845300294:
               var10000 = (Direction)var4.get(HopperBlock.FACING);
               var6 = Math.max(-1276261558, 455305682) * -661630489 / 16
                  + (831884292)
                  + (1407568228);
               break label28;
            case 1845300295:
               var10000 = null;
               var6 = Math.max(-1276261558, 455305682) * -661630489 / 16
                  + 831884292
                  + (1407568228);
               break label28;
         }
      }

      switch (var6) {
         case -1946921904:
            NametagUtils.end();
         case -1946921905:
         default:
            Direction var5 = var10000;
            return uD.c(var1, var5, var2, var3);
      }
   }

   @Override
   public boolean allowsPlacementHit(BlockPos var1, Vec3d var2, Vec3d var3) {
      return ok.b(qY.l(var1), var2, var3);
   }

   @Override
   public bJ geometry() {
      return R.c(this.a);
   }

   @Override
   public boolean hopper(BlockPos var1) {
      return this.a.world.getBlockState(var1).getBlock() instanceof HopperBlock;
   }

   @Override
   public BlockHitResult raycast(Vec3d var1, Vec3d var2) {
      return this.a.world.raycast(new RaycastContext(var1, var2, ShapeType.OUTLINE, FluidHandling.NONE, this.a.player));
   }

}
