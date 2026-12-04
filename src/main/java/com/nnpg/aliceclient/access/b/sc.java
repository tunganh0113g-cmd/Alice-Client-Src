package com.nnpg.aliceclient.access.b;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class sc {
public static cM a(MinecraftClient var0, BlockPos var1) {
      int var12 = (1773268047) * (-146238841) * (2111252783) / 10
         + 1118914175;

      while (true) {
         switch (var12) {
            case 1168803992:
               return null;
            case 1168803993:
            default:
               if (var1 == null) {
                  var12 = 1213447549;
                  var12 = bv.l(var12, 19745774);
               } else {
                  var12 = -147953856;
                  var12 = bv.k(var12, -2113753003);
               }
               break;
            case 1168803994:
               BlockPos var2 = var1.down();
               if (!var0.world.isPosLoaded(var2)) {
                  var12 = 2047074743;
                  var12 = bv.n(var12, 56434268);
               } else {
                  var12 = 1139002647;
                  var12 = bv.m(var12, 602643590);
               }

               switch (var12) {
                  case -1752218880:
                     BlockState var3 = var0.world.getBlockState(var2);
                     if (cd.b(var0.world, var2, var3)) {
                        var12 = Math.max(
                                 Math.max((275088341) - 239734079, 1098276867),
                                 632582863
                              )
                              / (10)
                           - 997171417;
                     } else {
                        var12 = (-84659977 - (1344321062)) * -1135474471 + -1894739358;
                     }

                     label195: {
                        switch (var12) {
                           case -887343733:
                              FluidState var4 = var3.getFluidState();
                              if (!var4.isIn(FluidTags.LAVA)) {
                                 var12 = -660544538;
                                 var12 = bv.p(var12, 769325363);
                              } else {
                                 var12 = 418964571;
                                 var12 = bv.o(var12, 543080284);
                              }
                              break;
                           case -887343732:
                              break label195;
                           case -887343731:
                           default:
                              return null;
                        }

                        label171:
                        while (true) {
                           switch (var12) {
                              case 132550274:
                                 if (!var3.isOf(Blocks.CAMPFIRE)) {
                                    var12 = -515558098;
                                    var12 = bv.B(var12, -1444789963);
                                 } else {
                                    var12 = (-1287021770) * (-697422183)
                                          - -1856696472
                                          - (-614085315)
                                       ^ -826534874;
                                 }
                                 break;
                              case 132550275:
                                 VoxelShape var5 = var3.getCollisionShape(var0.world, var2);
                                 List var6 = var5.getBoundingBoxes();
                                 double[] var7 = c(var6);
                                 if (var7 != null) {
                                    var12 = Math.max(1425851401 ^ -1207143740, 1826645424) * 2072714813
                                       + (-1770430625)
                                       + (882614967);
                                 } else {
                                    var12 = -1300360747;
                                    var12 = bv.F(var12, 1507072386);
                                 }

                                 while (true) {
                                    switch (var12) {
                                       case -821568250:
                                       default:
                                          boolean var13 = hU.s(var3);
                                          double var9 = var3.getBlock().getSlipperiness();
                                          double[] var11 = kz.f(var2.getX(), var2.getY(), var2.getZ(), var7, var13, var9);
                                          if (var11 != null) {
                                             var12 = 2107071966;
                                             var12 = bv.H(var12, -1868936307);

                                             while (true) {
                                                switch (var12) {
                                                   case 1591398421:
                                                      return new cM(
                                                         var11[0],
                                                         var11[1],
                                                         var11[2],
                                                         var11[3],
                                                         var11[4],
                                                         var11[5]
                                                      );
                                                   case 1591398422:
                                                      break label171;
                                                   case 1591398423:
                                                   default:
                                                      if (var11.length == 0) {
                                                         var12 = (-2083059344) / 11
                                                            - (776898347)
                                                            - 1737301494;
                                                      } else {
                                                         var12 = ((-618704624) + -340476244)
                                                               * 1823442831
                                                            + (1754653201);
                                                      }
                                                      break;
                                                   case 1591398424:
                                                      return null;
                                                }
                                             }
                                          }

                                          var12 = -1300360747;
                                          var12 = bv.G(var12, -916051116);
                                          break;
                                       case -821568249:
                                          throw null;
                                       case -821568248:
                                          Box var8 = hU.v(var6);
                                          if (var8 == null) {
                                             var12 = Math.max(
                                                      Math.max(-642067321, 784657626), -1645059290
                                                   )
                                                   * (618182553)
                                                ^ -1447509410;
                                          } else {
                                             var12 = 875872609;
                                             var12 = bv.I(var12, -504855455);
                                          }

                                          while (true) {
                                             switch (var12) {
                                                case -1857444332:
                                                default:
                                                   return null;
                                                case -1857444331:
                                                   var8 = new Box(
                                                      Math.max(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("9nd5ta8mnkrrv", 32) ^ -7226943341374836865L),
                                                         Math.min(var8.minX, Double.longBitsToDouble(Long.parseUnsignedLong("fd3vijg22p4hv", 32) ^ -3931657197772303809L))
                                                            - Double.longBitsToDouble(Long.parseUnsignedLong("96am850uoh5i0", 32) ^ -5982249079851674048L)
                                                      ),
                                                      var8.minY,
                                                      Math.max(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("9qvknftbujnve", 32) ^ -7098069389497737234L),
                                                         Math.min(var8.minZ, Double.longBitsToDouble(Long.parseUnsignedLong("fsvjbmr3dv9ik", 32) ^ -4495036945304410540L))
                                                            - Double.longBitsToDouble(Long.parseUnsignedLong("3nmbkh3mvbmrm", 32) ^ 290891782398794614L)
                                                      ),
                                                      Math.min(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("c2uspanqgcmso", 32) ^ -104821571850970216L),
                                                         Math.max(var8.maxX, Double.longBitsToDouble(Long.parseUnsignedLong("2u6af0hq54uht", 32) ^ 1223095654357826109L))
                                                            + Double.longBitsToDouble(Long.parseUnsignedLong("a0dj5a0edcri5", 32) ^ -6924735982279954875L)
                                                      ),
                                                      var8.maxY,
                                                      Math.min(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("9ck01a9dp654f", 32) ^ -6223973231790713713L),
                                                         Math.max(var8.maxZ, Double.longBitsToDouble(Long.parseUnsignedLong("1hhulcv53p32r", 32) ^ 2821458333322218587L))
                                                            + Double.longBitsToDouble(Long.parseUnsignedLong("fspskm8rdd0i9", 32) ^ -4487955010506292663L)
                                                      )
                                                   );
                                                   var12 = 202929194;
                                                   var12 = bv.K(var12, -469754496);
                                                   break;
                                                case -1857444330:
                                                   if (hU.s(var3)) {
                                                      var12 = 263623544;
                                                      var12 = bv.J(var12, 1978649126);
                                                   } else {
                                                      var12 = (202929194 - (-1880039649))
                                                            / (3)
                                                            * -552356159
                                                         + -1345537323;
                                                   }
                                                   break;
                                                case -1857444329:
                                                   break label171;
                                                case -1857444328:
                                                   return new cM(
                                                      var2.getY() + var8.maxY,
                                                      var2.getX() + var8.minX,
                                                      var2.getX() + var8.maxX,
                                                      var2.getZ() + var8.minZ,
                                                      var2.getZ() + var8.maxZ,
                                                      var3.getBlock().getSlipperiness()
                                                   );
                                             }
                                          }
                                    }
                                 }
                              case 132550276:
                                 if (var3.isOf(Blocks.HONEY_BLOCK)) {
                                    var12 = 418964571;
                                    var12 = bv.A(var12, 89848421);
                                 } else {
                                    var12 = (
                                          36506568 / 16 - (-448074106)
                                             ^ -1640990604
                                             ^ -1718425160
                                       )
                                       - (361686392);
                                 }
                                 break;
                              case 132550277:
                                 if (!var3.isOf(Blocks.COBWEB)) {
                                    var12 = -744855696;
                                    var12 = bv.v(var12, -1725990365);
                                 } else {
                                    var12 = 418964571;
                                    var12 = bv.u(var12, 276671804);
                                 }
                                 break;
                              case 132550278:
                                 throw null;
                              case 132550279:
                                 if ((Boolean)var3.get(CampfireBlock.LIT)) {
                                    var12 = -669619430;
                                    var12 = bv.E(var12, -1355830921);
                                 } else {
                                    var12 = Math.max(
                                          (1663327572 / (3) ^ 2146965686)
                                             / (8),
                                          -1406758521
                                       )
                                       ^ 205000310;
                                 }
                                 break;
                              case 132550280:
                                 return null;
                              case 132550281:
                                 if (!var3.isOf(Blocks.SWEET_BERRY_BUSH)) {
                                    var12 = 354025863;
                                    var12 = bv.w(var12, 33154964);
                                 } else {
                                    var12 = (418964571 ^ -1238020787 ^ -1871108064) - -1290074598
                                       ^ -1937771120;
                                 }
                                 break;
                              case 132550282:
                                 if (!var3.isOf(Blocks.POINTED_DRIPSTONE)) {
                                    var12 = -1878662151;
                                    var12 = bv.z(var12, 858513129);
                                 } else {
                                    var12 = 418964571;
                                    var12 = bv.y(var12, 1316706086);
                                 }
                                 break;
                              case 132550283:
                                 if (!var3.isOf(Blocks.CACTUS)) {
                                    var12 = (-336454758) / (12) * (-495117741)
                                          - 22086206
                                          - 1604554450
                                       ^ -2112242217;
                                 } else {
                                    var12 = 418964571;
                                    var12 = bv.s(var12, -1786596804);
                                 }
                                 break;
                              case 132550284:
                                 return null;
                              case 132550285:
                                 if (var3.isOf(Blocks.SOUL_CAMPFIRE)) {
                                    var12 = -1287021770;
                                    var12 = bv.D(var12, 1951403453);
                                 } else {
                                    var12 = 1663327572;
                                    var12 = bv.C(var12, 311410870);
                                 }
                                 break;
                              case 132550286:
                              default:
                                 if (!var3.isOf(Blocks.MAGMA_BLOCK)) {
                                    var12 = 1063027652;
                                    var12 = bv.r(var12, 161064338);
                                 } else {
                                    var12 = 418964571;
                                    var12 = bv.q(var12, 922419493);
                                 }
                                 break;
                              case 132550287:
                                 if (!var3.isOf(Blocks.POWDER_SNOW)) {
                                    var12 = -57800953;
                                    var12 = bv.t(var12, 604405419);
                                 } else {
                                    var12 = (418964571 ^ -1238020787 ^ -1871108064)
                                          - -1290074598
                                       ^ -1937771120;
                                 }
                                 break;
                              case 132550288:
                                 if (!var3.isOf(Blocks.WITHER_ROSE)) {
                                    var12 = 334548972;
                                    var12 = bv.x(var12, 982148581);
                                 } else {
                                    var12 = (418964571 ^ -1238020787 ^ -1871108064)
                                          - -1290074598
                                       ^ -1937771120;
                                 }
                           }
                        }
                     }

                     ey.n(
                        2,
                        -3,
                        8,
                        4,
                        -3.0F,
                        1000,
                        13,
                        0
                     );
                     return null;
                  case -1752218879:
                  default:
                     return null;
                  case -1752218878:
                     throw null;
               }
            case 1168803995:
               return null;
         }
      }
   }

   public static boolean b(MinecraftClient var0, Vec3d var1, Vec3d var2) {
      int var5 = -187238235;
      var5 = bv.g(var5, 1440555274);
      switch (var5) {
         case 307048547:
            ql.a();
         case 307048548:
         default:
            double[] var3 = kz.h(var1.x, var1.y, var1.z, var2.x, var2.y, var2.z);
            if (var3 != null) {
               var5 = 1073683910;
               var5 = bv.e(var5, -672204631);
            } else {
               var5 = 330171479;
               var5 = bv.d(var5, -1012378598);
            }

            Box var10000;
            switch (var5) {
               case -127356250:
               default:
                  var10000 = new Box(
                     var3[0],
                     var3[1],
                     var3[2],
                     var3[3],
                     var3[4],
                     var3[5]
                  );
                  var5 = 1779505410 - -428114986 ^ 510656028;
                  break;
               case -127356249:
                  py.A(1);
                  return aA.b(2);
               case -127356248:
                  var10000 = new Box(
                     Math.min(var1.x, var2.x) - Double.longBitsToDouble(Long.parseUnsignedLong("26qt8k2rh5p8d", 32) ^ 2069575086656050750L),
                     Math.min(var1.y, var2.y) + Double.longBitsToDouble(Long.parseUnsignedLong("4lfmidvp9u8mi", 32) ^ 8497923207514196782L),
                     Math.min(var1.z, var2.z) - Double.longBitsToDouble(Long.parseUnsignedLong("3rblifltbl478", 32) ^ 179441733405877211L),
                     Math.max(var1.x, var2.x) + Double.longBitsToDouble(Long.parseUnsignedLong("eetm5evhpndji", 32) ^ -2835589614940945087L),
                     Math.max(var1.y, var2.y) + Double.longBitsToDouble(Long.parseUnsignedLong("1c05tid8bp5d", 32) ^ 4561241663343241312L),
                     Math.max(var1.z, var2.z) + Double.longBitsToDouble(Long.parseUnsignedLong("bar0hvhf8ak1c", 32) ^ -8448996101629517025L)
                  );
                  var5 = 1779505410;
                  var5 = bv.f(var5, 323646566);
            }

            switch (var5) {
               case -1644534993:
                  py.C(12, 0);
                  return (boolean)(1);
               case -1644534992:
               default:
                  Box var4 = var10000;
                  return var0.world.isSpaceEmpty(var0.player, var4);
            }
      }
   }

   private static double[] c(List<Box> var0) {
      int var6 = 527745321;
      var6 = bv.j(var6, -2032304890);

      while (true) {
         switch (var6) {
            case 120072374:
            default:
               if (!kz.a()) {
                  var6 = Math.max(1887751037 + -1529233683, 1520634542)
                        + (-633650011)
                     ^ 871786475;
               } else {
                  var6 = Math.max(-1835578481, 1508065283) + -1387992906;
               }
               break;
            case 120072375:
               my.r(
                  1000,
                  Long.parseUnsignedLong("5apqas8805dbv", 32) ^ -6153969750616749440L,
                  Long.parseUnsignedLong("ah5ire8sesm5c", 32) ^ -6298746482691516242L,
                  Long.parseUnsignedLong("50h4klihifpc9", 32) ^ 5783911290643146123L,
                  Long.parseUnsignedLong("2lmr1tqbsnkf6", 32) ^ -3088169646869434863L
               );
            case 120072376:
               return null;
            case 120072377:
               int var1 = var0.size();
               if (var1 > 4096) {
                  var6 = 70646737 * 2125233739 + (-847895279);
               } else {
                  var6 = -477688854;
                  var6 = bv.h(var6, 1798485000);
               }

               while (true) {
                  switch (var6) {
                     case -1448883892:
                     default:
                        return null;
                     case -1448883891:
                        double[] var2 = new double[var1 * (6)];
                        int var3 = 0;
                        Iterator var4 = var0.iterator();
                        var6 = -1184693393 * 347686049 * (-1752361657) ^ 699446211;

                        while (true) {
                           switch (var6) {
                              case 1997013927:
                                 Box var5 = (Box)var4.next();
                                 var2[var3++] = var5.minX;
                                 var2[var3++] = var5.minY;
                                 var2[var3++] = var5.minZ;
                                 var2[var3++] = var5.maxX;
                                 var2[var3++] = var5.maxY;
                                 var2[var3++] = var5.maxZ;
                                 var6 = -1184693393;
                                 var6 = bv.i(var6, -1802243933);
                                 break;
                              case 1997013928:
                                 return new double[0];
                              case 1997013929:
                                 return var2;
                              case 1997013930:
                              default:
                                 if (var4.hasNext()) {
                                    var6 = (2058874360) * (-1266465019) - (393701937);
                                 } else {
                                    var6 = (143893682) - 1912207735 - -1100632320
                                       ^ -1355022446;
                                 }
                           }
                        }
                     case -1448883890:
                        oh.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3h26t3lh2d842", 32) ^ 8685434999654490242L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4ocsob2bec90o", 32) ^ -881693595778276328L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("oa37hbl0n03b", 32) ^ 5508297665580597355L)
                        );
                        dz.l(1, 2);
                        var6 = ((238616232) - -1147996463 ^ -999273315)
                           - (449468860);
                  }
               }
         }
      }
   }

   public static boolean d(MinecraftClient var0, BlockPos var1) {
      int var2 = (-1409443960) / (8) - (1633472919);

      while (true) {
         int var10000;
         switch (var2) {
            case -1809653415:
               var10000 = 0;
               var2 = (827051895) / (5) + (-1283689881);
               break;
            case -1809653414:
            default:
               if (var1 != null) {
                  var2 = 46813581 * (595152103) - (-750284578);
               } else {
                  var2 = 1077487844;
                  var2 = bv.L(var2, -1195307789);
               }
               continue;
            case -1809653413:
               x.b(2);
               return (boolean)(0);
            case -1809653412:
               var10000 = 1;
               var2 = 827051895 / (5) + -1283689881;
               break;
            case -1809653411:
               if (!var0.world.getFluidState(var1).isEmpty()) {
                  var2 = -788225526;
                  var2 = bv.N(var2, -895857857);
               } else {
                  var2 = 1077487844;
                  var2 = bv.M(var2, -1475481071);
               }
               continue;
         }

         switch (var2) {
            case -1118279502:
            default:
               return (boolean)var10000;
            case -1118279501:
               throw null;
         }
      }
   }

   public static boolean e(MinecraftClient var0, BlockPos var1, double var2) {
      int var4 = -2006199851;
      var4 = bv.R(var4, 118999626);

      int var10000;
      label30:
      while (true) {
         switch (var4) {
            case 1880556894:
            default:
               if (var1 != null) {
                  var4 = 2121602798;
                  var4 = bv.O(var4, -1829738689);
               } else {
                  var4 = Math.max(-1278192302 ^ -1373289029, 1456622523)
                        * (-174097481)
                     + -5043621
                     + 1434976088;
               }
               break;
            case 1880556895:
               if (var0.world.isPosLoaded(var1)) {
                  var4 = Math.max(418264541 - (625318582), -1694276972)
                     - -2087610938;
               } else {
                  var4 = Math.max(-1278192302 ^ -1373289029, 1456622523)
                        * -174097481
                     + -5043621
                     + 1434976088;
               }
               break;
            case 1880556896:
               var10000 = 0;
               var4 = -1702858083;
               var4 = bv.Q(var4, -1228644246);
               break label30;
            case 1880556898:
               oV.j(-1, -1);
            case 1880556897:
               if (cB.g(var0.world, var1, var2)) {
                  var4 = -1084127934;
                  var4 = bv.P(var4, -197125575);
               } else {
                  var4 = Math.max(-1278192302 ^ -1373289029, 1456622523)
                        * (-174097481)
                     + -5043621
                     + 1434976088;
               }
               break;
            case 1880556899:
               var10000 = 1;
               var4 = (-1702858083) - -1674719020 - -497676995 ^ 227175615;
               break label30;
         }
      }

      switch (var4) {
         case 376895539:
         default:
            return (boolean)var10000;
         case 376895540:
            return (boolean)gC.o(1000, -1, 5);
      }
   }

   public static BlockPos f(MinecraftClient var0) {
      int var1 = (Math.max(1158135637, 1658386775) ^ 1745871051)
         - (187976692);

      while (true) {
         switch (var1) {
            case -6107738:
               return null;
            case -6107737:
               return cB.f(var0.world, var0.player.getX(), var0.player.getY(), var0.player.getZ());
            case -6107736:
            default:
               if (var0.player != null) {
                  var1 = Math.max(370427131, -338846977) - 376534866;
               } else {
                  var1 = Math.max(-1032798403 ^ -206962153, 1776845354) ^ -1773514868;
               }
               break;
            case -6107735:
               if (var0.world != null) {
                  var1 = -1974167571;
                  var1 = bv.a(var1, 1337006954);
               } else {
                  var1 = Math.max(-1032798403 ^ -206962153, 1776845354)
                     ^ -1773514868;
               }
               break;
            case -6107734:
               throw null;
            case -6107733:
               if (!var0.world.isPosLoaded(var0.player.getBlockPos())) {
                  var1 = -1032798403;
                  var1 = bv.c(var1, 567179706);
               } else {
                  var1 = -1495506790;
                  var1 = bv.b(var1, -347195070);
               }
         }
      }
   }

}
