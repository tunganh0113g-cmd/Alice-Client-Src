package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class pa {
private pa() {
   }

   public static float[] a(Entity var0) {
      return c(
         var0.getX(),
         var0.getY() + var0.getEyeHeight(var0.getPose()) / Double.longBitsToDouble(Long.parseUnsignedLong("2uv2q9j7tg37q", 32) ^ 8033395121273179386L),
         var0.getZ()
      );
   }

   public static float[] b(Vec3d var0) {
      return c(var0.x, var0.y, var0.z);
   }

   public static float[] c(double var0, double var2, double var4) {
      return d(C.a.player, var0, var2, var4);
   }

   public static float[] d(Entity var0, double var1, double var3, double var5) {
      Vec3d var7 = var0.getEntityPos()
         .add(
            Double.longBitsToDouble(Long.parseUnsignedLong("27lm9t9ams382", 32) ^ 2582473444636364034L),
            var0.getEyeHeight(var0.getPose()),
            Double.longBitsToDouble(Long.parseUnsignedLong("cj6rnistuum89", 32) ^ -3919407559266576119L)
         );
      double var8 = var1 - var7.x;
      double var10 = (var3 - var7.y) * Double.longBitsToDouble(Long.parseUnsignedLong("ad8j63flnl7v8", 32) ^ 1824633069139304424L);
      double var12 = var5 - var7.z;
      double var14 = MathHelper.sqrt((float)(var8 * var8 + var12 * var12));
      float var16 = (float)MathHelper.wrapDegrees(
         Math.toDegrees(Math.atan2(var12, var8)) - Double.longBitsToDouble(Long.parseUnsignedLong("7v9i449nvlhsr", 32) ^ 4607398070986655643L)
      );
      float var17 = (float)MathHelper.clamp(
         MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var10, var14))),
         Double.longBitsToDouble(Long.parseUnsignedLong("cv9arks1f1hqm", 32) ^ 1149503840264963926L),
         Double.longBitsToDouble(Long.parseUnsignedLong("9f4sujmoe6nes", 32) ^ -2898877122516656676L)
      );
      float[] var10000 = new float[2];
      var10000[0] = var16
         + ((float)Math.random() - Float.intBitsToFloat(1056964608)) * Float.intBitsToFloat(1082130432);
      var10000[1] = var17
         + ((float)Math.random() - Float.intBitsToFloat(1056964608)) * Float.intBitsToFloat(1082130432);
      return var10000;
   }

   public static double e(Entity var0, Vec3d var1) {
      double var2 = var1.x - var0.getX();
      double var4 = var1.z - var0.getZ();
      return MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var4, var2)) - Double.longBitsToDouble(Long.parseUnsignedLong("7m15dav2tb8qj", 32) ^ 4274528851332539219L));
   }

   public static double f(Entity var0, Vec3d var1) {
      double var2 = var1.x - var0.getX();
      double var4 = var1.y - (var0.getY() + var0.getEyeHeight(var0.getPose()));
      double var6 = var1.z - var0.getZ();
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return MathHelper.clamp(
         MathHelper.wrapDegrees(-Math.toDegrees(Math.atan2(var4, var8))),
         Double.longBitsToDouble(Long.parseUnsignedLong("fd39fhj51l1rk", 32) ^ 3952946117168760692L),
         Double.longBitsToDouble(Long.parseUnsignedLong("42b00asipq045", 32) ^ 106538652978184325L)
      );
   }

   public static float[] g(Entity var0, Vec3d var1) {
      double var2 = var1.x - var0.getX();
      double var4 = var1.y - (var0.getY() + var0.getEyeHeight(var0.getPose()));
      double var6 = var1.z - var0.getZ();
      double var8 = MathHelper.wrapDegrees(
         Math.toDegrees(Math.atan2(var6, var2)) - Double.longBitsToDouble(Long.parseUnsignedLong("944epb4dh6st8", 32) ^ -3294566363157007448L)
      );
      double var10 = Math.sqrt(var2 * var2 + var6 * var6);
      double var12 = MathHelper.clamp(
         MathHelper.wrapDegrees(-Math.toDegrees(Math.atan2(var4, var10))),
         Double.longBitsToDouble(Long.parseUnsignedLong("6vgvq4pn9duur", 32) ^ -5794591040059540517L),
         Double.longBitsToDouble(Long.parseUnsignedLong("a4191kmbn4eb1", 32) ^ -2138187665488332447L)
      );
      float[] var10000 = new float[2];
      var10000[0] = (float)var8;
      var10000[1] = (float)var12;
      return var10000;
   }

   public static float h(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.z - var0.z;
      return (float)MathHelper.wrapDegrees(
         Math.toDegrees(Math.atan2(var4, var2)) - Double.longBitsToDouble(Long.parseUnsignedLong("cnhrepn3q6ub3", 32) ^ -8389662063229437597L)
      );
   }

   public static float i(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      return (float)(-Math.toDegrees(Math.atan2(var4, Math.sqrt(var2 * var2 + var6 * var6))));
   }

   public static Vec3d j(Vec3d var0, Box var1) {
      int var27 = 2103952726;
      var27 = ns.r(var27, 1864230071);

      while (true) {
         switch (var27) {
            case 1209653882:
               sC.Z();
               cg.b(-1);
               var27 = (1773921429 + -127928869 + (-1181714355) ^ 1835010902)
                     / (15)
                  - -1183212169;
               break;
            case 1209653883:
            default:
               double var2 = var0.x;
               double var4 = var0.y;
               double var6 = var0.z;
               double var8 = var1.minX;
               double var10 = var1.minY;
               double var12 = var1.minZ;
               double var14 = var1.maxX;
               double var16 = var1.maxY;
               double var18 = var1.maxZ;
               double[] var20 = pc.i(var2, var4, var6, var8, var10, var12, var14, var16, var18);
               if (var20 != null) {
                  var27 = -105946046;
                  var27 = ns.a(var27, -1029368115);
               } else {
                  var27 = (1658995745 / (8) ^ -1223799484)
                        * (-230539403)
                     ^ -913225072;
               }

               double var21;
               double var23;
               double var25;
               switch (var27) {
                  case 251112015:
                     vE.p(-1, 100, 0);
                     cF.o(
                        Double.longBitsToDouble(Long.parseUnsignedLong("eqbfd80e41spf", 32) ^ -3252182496283921617L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("f89mul497ikmg", 32) ^ -5475569379188321584L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("d87btqvv7v40d", 32) ^ -1446361538674847731L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("fbarvfdm4c7hj", 32) ^ 5358016349761576499L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7egho8idr13gh", 32) ^ 8593492906297298449L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eok9masl1bs2m", 32) ^ 3197896958405898326L),
                        1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("8didpu1td3lcd", 32) ^ 4119027776710890893L)
                     );
                  case 251112017:
                  default:
                     return new Vec3d(var20[0], var20[1], var20[2]);
                  case 251112016:
                     var21 = var2;
                     var23 = var4;
                     var25 = var6;
                     if (var2 < var8) {
                        var27 = 1207196576 - -1581481091;
                     } else {
                        var27 = -370800103;
                        var27 = ns.b(var27, -318728846);
                     }
               }

               while (true) {
                  switch (var27) {
                     case -1506289649:
                        if (Math.abs(var21 - var8) < Double.longBitsToDouble(Long.parseUnsignedLong("90o4smg1gibsj", 32) ^ -5876719501387499258L)) {
                           var27 = 754719318;
                           var27 = ns.l(var27, -484341976);
                        } else {
                           var27 = (
                                 (1320201177) * 376473179 + (1092991324)
                                    ^ -1372190961
                              )
                              - 1142320165
                              + -1016208943;
                        }
                        break;
                     case -1506289648:
                        if (var4 > var16) {
                           var27 = 1563303368 - -1225374295;
                        } else {
                           var27 = (1658713975) * -2028940011
                              + 1563563810
                              - -1165652275;
                        }
                        break;
                     case -1506289647:
                        var21 = Math.min(
                           var8 + Double.longBitsToDouble(Long.parseUnsignedLong("6rkd2r7lit8c0", 32) ^ 5936204840688329088L),
                           var14 - Double.longBitsToDouble(Long.parseUnsignedLong("2iiso5n76gkei", 32) ^ 1682857685743994695L)
                        );
                        var27 = (1678565205) / 11 * (-2096932725)
                           - 825497911;
                        break;
                     case -1506289646:
                        return null;
                     case -1506289645:
                        var25 = var18;
                        var27 = 1344259378;
                        var27 = ns.k(var27, -1872699997);
                        break;
                     case -1506289644:
                        if (var4 < var10) {
                           var27 = Math.max(
                                 Math.max(-41425929, 1585244203) * 446645997 + (1886599218),
                                 -713589601
                              )
                              + -792700029;
                        } else {
                           var27 = Math.max((-867968037) * -304526961 / 16, 166337892)
                              ^ -1344420492;
                        }
                        break;
                     case -1506289643:
                        if (Math.abs(var25 - var12) < Double.longBitsToDouble(Long.parseUnsignedLong("22ns4da9of262", 32) ^ 2255927799021919831L)) {
                           var27 = 1628728161;
                           var27 = ns.o(var27, 781096793);
                        } else {
                           var27 = Math.max(-1349122116 ^ -1946587962, -757704816)
                                 / 15
                              - 1547041760;
                        }
                        break;
                     case -1506289642:
                        if (var6 > var18) {
                           var27 = (630795417) - -1588997569 + (568884665);
                        } else {
                           var27 = 1344259378;
                           var27 = ns.j(var27, -1707434855);
                        }
                        break;
                     case -1506289641:
                        if (Math.abs(var25 - var18) < Double.longBitsToDouble(Long.parseUnsignedLong("8j0n9qlji67d3", 32) ^ -5218607784496084170L)) {
                           var27 = 1200495303;
                           var27 = ns.p(var27, -1144661461);
                        } else {
                           var27 = -813052720
                                 * (-1867489885)
                                 / (6)
                                 / (16)
                              - 1506839161;
                        }
                        break;
                     case -1506289640:
                        if (var6 < var12) {
                           var27 = -2102042002;
                           var27 = ns.h(var27, 2073893469);
                        } else {
                           var27 = -431137768;
                           var27 = ns.g(var27, -203606263);
                        }
                        break;
                     case -1506289639:
                        var21 = var14;
                        var27 = -1181696690;
                        var27 = ns.e(var27, -2124131177);
                        break;
                     case -1506289638:
                        var21 = Math.max(
                           var14 - Double.longBitsToDouble(Long.parseUnsignedLong("6mdrimf3upc28", 32) ^ 6090963137520775240L),
                           var8 + Double.longBitsToDouble(Long.parseUnsignedLong("5uf4cr1frum7s", 32) ^ 7002432025833082473L)
                        );
                        var27 = 1678565205;
                        var27 = ns.n(var27, -1539619605);
                        break;
                     case -1506289637:
                        var25 = Math.min(
                           var12 + Double.longBitsToDouble(Long.parseUnsignedLong("6861lqe1bn5me", 32) ^ 6604588036086535886L),
                           var18 - Double.longBitsToDouble(Long.parseUnsignedLong("atimf74m4oaik", 32) ^ -8008559904188334911L)
                        );
                        var27 = (-813052720) * -1867489885 / 6 / 16
                           - (1506839161);
                        break;
                     case -1506289636:
                        if (Math.abs(var21 - var14) < Double.longBitsToDouble(Long.parseUnsignedLong("i5g90kk2ctdg", 32) ^ 3965180941227303717L)) {
                           var27 = 872607449;
                           var27 = ns.m(var27, 1107193203);
                        } else {
                           var27 = (1678565205) / (11) * -2096932725
                              - 825497911;
                        }
                        break;
                     case -1506289635:
                        return new Vec3d(var21, var23, var25);
                     case -1506289634:
                        var25 = Math.max(var18 - 0.0625, var12 + Double.longBitsToDouble(Long.parseUnsignedLong("5jmbdfisvhqml", 32) ^ 7478301361002396736L));
                        var27 = -813052720;
                        var27 = ns.q(var27, -1591145521);
                        break;
                     case -1506289633:
                        var23 = var16;
                        var27 = (1658713975) * (-2028940011)
                           + 1563563810
                           - (-1165652275);
                        break;
                     case -1506289632:
                        if (var2 > var14) {
                           var27 = 1628750984 / 6
                              + -446207183
                              - (-554178979)
                              + -1471523216
                              + (-414196716);
                        } else {
                           var27 = -1181696690;
                           var27 = ns.d(var27, 2032375768);
                        }
                        break;
                     case -1506289631:
                        var25 = var12;
                        var27 = 1344259378;
                        var27 = ns.i(var27, -279585080);
                        break;
                     case -1506289630:
                        var23 = var10;
                        var27 = 1658713975;
                        var27 = ns.f(var27, 386929333);
                        break;
                     case -1506289629:
                     default:
                        var21 = var8;
                        var27 = -1181696690;
                        var27 = ns.c(var27, -198767372);
                  }
               }
         }
      }
   }

   public static Vec3d k(Vec3d var0, Box var1) {
      int var27 = 2071488596;
      var27 = ns.u(var27, 1567143109);

      while (true) {
         switch (var27) {
            case -50819752:
            default:
               double var2 = var0.x;
               double var4 = var0.y;
               double var6 = var0.z;
               double var8 = var1.minX;
               double var10 = var1.minY;
               double var12 = var1.minZ;
               double var14 = var1.maxX;
               double var16 = var1.maxY;
               double var18 = var1.maxZ;
               double[] var20 = pc.j(var2, var4, var6, var8, var10, var12, var14, var16, var18);
               if (var20 != null) {
                  var27 = (2023551654) / (3) - -1483017583 - -914905239;
               } else {
                  var27 = -1566812165;
                  var27 = ns.t(var27, -474541563);
               }

               switch (var27) {
                  case -1222527257:
                     gt.i(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1090519040));
                  case -1222527256:
                  default:
                     return new Vec3d(var20[0], var20[1], var20[2]);
                  case -1222527255:
                     double var21 = MathHelper.clamp(var2, var8, var14);
                     double var23 = MathHelper.clamp(var4, var10, var16);
                     double var25 = MathHelper.clamp(var6, var12, var18);
                     return new Vec3d(var21, var23, var25);
               }
            case -50819751:
               J.n(8, -1, -15908, 2);
               nh.values();
               var27 = 1177010961;
               var27 = ns.s(var27, 1368051987);
         }
      }
   }

   public static Vec3d l(float var0, float var1) {
      float var2 = var1 * Float.intBitsToFloat(1016003125);
      float var3 = -var0 * Float.intBitsToFloat(1016003125);
      float var4 = MathHelper.cos(var3);
      float var5 = MathHelper.sin(var3);
      float var6 = MathHelper.cos(var2);
      float var7 = MathHelper.sin(var2);
      return new Vec3d(var5 * var6, -var7, var4 * var6);
   }

   public static BlockPos m(double var0, double var2, double var4) {
      int var7 = Math.max(-693173693, 358933413) - 2088631589;
      switch (var7) {
         case -1729698176:
         default:
            int[] var6 = pc.m(var0, var2, var4);
            if (var6 != null) {
               var7 = 1661752011;
               var7 = ns.v(var7, 204101291);
            } else {
               var7 = 1173046392 - (-850143615);
            }

            switch (var7) {
               case 2023190005:
                  VelocityPlusPlusBridge.shouldCancelExplosionVelocity();
                  oy.a();
               case 2023190006:
               default:
                  return new BlockPos(var6[0], var6[1], var6[2]);
               case 2023190007:
                  return BlockPos.ofFloored(var0, var2, var4);
            }
         case -1729698175:
            U.j(
               Double.longBitsToDouble(Long.parseUnsignedLong("9lrtoa1prrr60", 32) ^ -6548312677494690624L),
               Double.longBitsToDouble(Long.parseUnsignedLong("enuqudu1kr45c", 32) ^ -3162830480260362068L),
               2,
               8,
               1,
               3,
               12,
               0,
               -1
            );
            return null;
      }
   }

}
