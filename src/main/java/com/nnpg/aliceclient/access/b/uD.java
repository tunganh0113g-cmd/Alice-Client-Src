package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class uD {
   private static final Direction[] a = Direction.values();
private uD() {
   }

   public static List<Direction> a(Direction var0) {
      int var2 = Math.max(
            (2034780252) * (1459105703) / (9) + -1107262952,
            1909978748
         )
         ^ 1472104261;

      while (true) {
         switch (var2) {
            case 644444472:
               vS.w((boolean)(0), (boolean)(0), (boolean)(0));
               var2 = (
                     Math.max(
                           -1038147122 * (-181467687), 1919959399
                        )
                        ^ -913593630
                  )
                  + -1326271249;
               break;
            case 644444473:
            default:
               int[] var1 = tm.h(k(var0));
               if (var1 != null) {
                  var2 = Math.max(
                        487398487 - 1411067211, -2109670956
                     )
                     - 318134461
                     - 233764316;
               } else {
                  var2 = 1819525825;
                  var2 = hh.a(var2, 296004078);
               }

               while (true) {
                  List var10000;
                  switch (var2) {
                     case -1475567504:
                        var10000 = List.of(a[var1[0]], a[var1[1]]);
                        var2 = (
                              1874846501 - -176156737 + (717309800) ^ -1540583513
                           )
                           + (-760988927);
                        break;
                     case -1475567503:
                        var10000 = List.of(a[var1[0]]);
                        var2 = (
                              1874846501 - (-176156737) + 717309800
                                 ^ -1540583513
                           )
                           + -760988927;
                        break;
                     case -1475567502:
                        var10000 = b(var0);
                        var2 = (
                              1874846501 - -176156737 + 717309800
                                 ^ -1540583513
                           )
                           + -760988927;
                        break;
                     case -1475567501:
                     default:
                        switch (var1.length) {
                           case 0:
                              var2 = 2106013454 + 131764918 ^ 762145200;
                              continue;
                           case 1:
                              var2 = 1104543032;
                              var2 = hh.b(var2, 2050359994);
                              continue;
                           case 2:
                              var2 = -753462082;
                              var2 = hh.c(var2, 160099816);
                              continue;
                           default:
                              var2 = -1896294857;
                              var2 = hh.d(var2, -8561890);
                              continue;
                        }
                     case -1475567500:
                        var10000 = List.of();
                        var2 = (
                              (1874846501) - (-176156737) + 717309800 ^ -1540583513
                           )
                           + (-760988927);
                        break;
                     case -1475567499:
                        return b(var0);
                     case -1475567498:
                        ct.y(5, -1, 10);
                        iu.g(-3, 4);
                        return null;
                  }

                  switch (var2) {
                     case -741224343:
                        sL.e(2);
                        ct.l(
                           -7,
                           1,
                           6,
                           1000,
                           10,
                           0,
                           0,
                           2,
                           100,
                           -2
                        );
                        return null;
                     case -741224342:
                     default:
                        return var10000;
                  }
               }
         }
      }
   }

   private static List<Direction> b(Direction var0) {
      int var1 = -487697432;
      var1 = hh.i(var1, 1047566987);

      while (true) {
         List var10000;
         switch (var1) {
            case -879058746:
               var10000 = List.of(Direction.DOWN, Direction.UP);
               var1 = -751439422;
               var1 = hh.h(var1, 1418409718);
               break;
            case -879058745:
               if (var0 == Direction.UP) {
                  var1 = 1613952867;
                  var1 = hh.g(var1, 2138911319);
               } else {
                  var1 = 1745177094;
                  var1 = hh.f(var1, -1361707017);
               }
               continue;
            case -879058744:
               if (var0 == Direction.DOWN) {
                  var1 = -1470352132 - (-591293386);
               } else {
                  var1 = -549009913 - 1519570312 + 1189521483;
               }
               continue;
            case -879058743:
               throw null;
            case -879058742:
               var10000 = List.of(var0);
               var1 = Math.max(-751439422 ^ -1550107193, -1318616478) - 2146603130;
               break;
            case -879058741:
               return List.of();
            case -879058740:
            default:
               if (var0 != null) {
                  var1 = -545394716;
                  var1 = hh.e(var1, 682228122);
               } else {
                  var1 = (
                           Math.max(1613952867 / (9), -796022052)
                              ^ 575800722
                        )
                        / 16
                     - (921928788);
               }
               continue;
         }

         switch (var1) {
            case -256099446:
               return gA.a();
            case -256099445:
            default:
               return var10000;
         }
      }
   }

   public static boolean c(BlockPos var0, Direction var1, BlockPos var2, BlockPos var3) {
      int var17 = -2021032365;
      var17 = hh.bl(var17, 502533801);

      while (true) {
         int var10000;
         switch (var17) {
            case 907819801:
               return (boolean)(0);
            case 907819802:
               var10000 = 1;
               var17 = -1482379344;
               var17 = hh.aO(var17, -569970806);
               break;
            case 907819803:
               var10000 = 0;
               var17 = -1482379344;
               var17 = hh.aP(var17, 441141857);
               break;
            case 907819804:
            default:
               if (var0 != null) {
                  var17 = 729399444 ^ -1750463243 ^ -1966082181;
               } else {
                  var17 = 85512960;
                  var17 = hh.aN(var17, 124748556);
               }
               continue;
         }

         label261: {
            int var4;
            switch (var17) {
               case 1135685700:
               default:
                  var4 = var10000;
                  if (var4 != 0) {
                     var17 = (
                           Math.max((1932421904) + (-987025181), -1251876376)
                              ^ 1259689521
                              ^ -2142395201
                        )
                        - (-2037536049);
                  } else {
                     var17 = 457543982;
                     var17 = hh.aQ(var17, 2046218375);
                  }
                  break;
               case 1135685701:
                  break label261;
            }

            label251:
            while (true) {
               switch (var17) {
                  case 1819524781:
                     var10000 = 0;
                     var17 = -2085096315;
                     var17 = hh.aS(var17, -1634523942);
                     break label251;
                  case 1819524782:
                  default:
                     var10000 = var0.getX();
                     var17 = -2085096315;
                     var17 = hh.aR(var17, -1736645537);
                     break label251;
                  case 1819524783:
                     aX.j(Float.intBitsToFloat(-1090519040));
                     var17 = -77265780;
                     var17 = hh.aI(var17, 1956312360);
               }
            }

            int var5;
            switch (var17) {
               case 295257031:
                  ny.a();
               case 295257032:
               default:
                  var5 = var10000;
                  if (var4 != 0) {
                     var17 = -463778313 / 13 + (1229350662);
                  } else {
                     var17 = (-1158896540) + (-555148564) ^ -554453537;
                  }

                  switch (var17) {
                     case 1193675406:
                        return (boolean)(0);
                     case 1193675407:
                        var10000 = 0;
                        var17 = (
                                 135907905 - (-1746069811)
                                    ^ -640550177
                                    ^ -1841492384
                              )
                              * (1272293263)
                           - (1103956618);
                        break;
                     case 1193675408:
                     default:
                        var10000 = var0.getY();
                        var17 = (135907905 - -1746069811 ^ -640550177 ^ -1841492384)
                              * (1272293263)
                           - (1103956618);
                  }
            }

            label246:
            while (true) {
               switch (var17) {
                  case -1034453798:
                     dt.d();
                     eH.m(0, 1000, 100);
                     var17 = -944216845 + (390477435) - -1780114165;
                     break;
                  case -1034453797:
                  default:
                     int var6 = var10000;
                     if (var4 != 0) {
                        var17 = -1094916569;
                        var17 = hh.aT(var17, 1598136680);
                     } else {
                        var17 = Math.max(671786127 + 1370277878, -745733413)
                              * -1612039559
                           - (-66717432);
                     }

                     switch (var17) {
                        case -422284333:
                           return (boolean)(0);
                        case -422284332:
                        default:
                           var10000 = var0.getZ();
                           var17 = (
                                 (-1155543245) * 931866563
                                    ^ 2032712246
                                    ^ 975858264
                              )
                              + 916483940
                              - (-693385129);
                           break;
                        case -422284331:
                           var10000 = 0;
                           var17 = (
                                 (-1155543245) * (931866563)
                                    ^ 2032712246
                                    ^ 975858264
                              )
                              + (916483940)
                              - -693385129;
                     }

                     int var7;
                     switch (var17) {
                        case -193794109:
                           break label246;
                        case -193794108:
                        default:
                           var7 = var10000;
                           if (var2 != null) {
                              var17 = 668234724;
                              var17 = hh.aU(var17, 881123161);
                           } else {
                              var17 = -1243745774 / 13 * -279132571
                                 - -646150461
                                 - (-530361637);
                           }

                           switch (var17) {
                              case 1340729942:
                              default:
                                 var10000 = 1;
                                 var17 = 1920213698;
                                 var17 = hh.aV(var17, 1161481128);
                                 break;
                              case 1340729944:
                                 qM.a();
                                 vE.i(
                                    1000,
                                    2,
                                    32,
                                    2,
                                    6,
                                    -1,
                                    16,
                                    5,
                                    -8,
                                    32
                                 );
                              case 1340729943:
                                 var10000 = 0;
                                 var17 = ((1920213698) - 787140270)
                                       * (1297801725)
                                       / 7
                                    + -1767402596
                                    + (-237486992);
                           }
                     }

                     while (true) {
                        switch (var17) {
                           case -1993751549:
                           default:
                              int var8 = var10000;
                              if (var8 != 0) {
                                 var17 = 838939929;
                                 var17 = hh.aX(var17, 1454102390);
                              } else {
                                 var17 = 250213820;
                                 var17 = hh.aW(var17, 1342580426);
                              }

                              switch (var17) {
                                 case 1545127748:
                                    FreecamBridge.blocksBreaking();
                                 case 1545127747:
                                    var10000 = 0;
                                    var17 = -1362282804;
                                    var17 = hh.aZ(var17, 1554609759);
                                    break;
                                 case 1545127749:
                                 default:
                                    var10000 = var2.getX();
                                    var17 = -1362282804;
                                    var17 = hh.aY(var17, 439570400);
                              }

                              while (true) {
                                 switch (var17) {
                                    case -1712125450:
                                       gn.B(1, 0, 10);
                                       td.a();
                                       var17 = 539832627;
                                       var17 = hh.aJ(var17, 186667047);
                                       break;
                                    case -1712125449:
                                    default:
                                       int var9 = var10000;
                                       if (var8 != 0) {
                                          var17 = 1328052716;
                                          var17 = hh.bb(var17, -1448108230);
                                       } else {
                                          var17 = 83028064;
                                          var17 = hh.ba(var17, 556524743);
                                       }

                                       switch (var17) {
                                          case -2076071955:
                                             throw null;
                                          case -2076071954:
                                          default:
                                             var10000 = var2.getY();
                                             var17 = (-1115474993) * -1548130815 - 495532001;
                                             break;
                                          case -2076071953:
                                             var10000 = 0;
                                             var17 = -1115474993 * (-1548130815) - (495532001);
                                       }

                                       while (true) {
                                          switch (var17) {
                                             case 607483373:
                                                bY.g(Double.longBitsToDouble(Long.parseUnsignedLong("6qeq7bos9h1o", 32) ^ 4857653619794953272L));
                                                var17 = -397978607 * (1625373181) ^ -1869572968;
                                                break;
                                             case 607483374:
                                             default:
                                                int var10 = var10000;
                                                if (var8 != 0) {
                                                   var17 = -678581147;
                                                   var17 = hh.bc(var17, -545833572);
                                                } else {
                                                   var17 = Math.max(
                                                         ((1130655613) + 1449499627)
                                                            / 13
                                                            * (786699269),
                                                         861170212
                                                      )
                                                      ^ 1846568023;
                                                }

                                                switch (var17) {
                                                   case 1564741234:
                                                   default:
                                                      var10000 = var2.getZ();
                                                      var17 = (2023694038)
                                                         - -726376797
                                                         + 1640110237
                                                         - (-165421185);
                                                      break;
                                                   case 1564741235:
                                                      var10000 = 0;
                                                      var17 = (2023694038)
                                                         - (-726376797)
                                                         + 1640110237
                                                         - (-165421185);
                                                      break;
                                                   case 1564741236:
                                                      throw null;
                                                }

                                                switch (var17) {
                                                   case 260634960:
                                                      break label246;
                                                   case 260634961:
                                                   default:
                                                      int var11 = var10000;
                                                      if (var3 != null) {
                                                         var17 = 1601356585 - (-1525303134)
                                                            ^ -253113770;
                                                      } else {
                                                         var17 = 1309047859;
                                                         var17 = hh.bd(var17, -800773192);
                                                      }

                                                      switch (var17) {
                                                         case 1253359824:
                                                            throw null;
                                                         case 1253359825:
                                                         default:
                                                            var10000 = 1;
                                                            var17 = 1443389159 / (12)
                                                               ^ -1121707679;
                                                            break;
                                                         case 1253359826:
                                                            var10000 = 0;
                                                            var17 = (1443389159) / (12)
                                                               ^ -1121707679;
                                                      }

                                                      while (true) {
                                                         switch (var17) {
                                                            case -1173404581:
                                                               oY.j(
                                                                  1,
                                                                  6,
                                                                  Float.intBitsToFloat(1073741824)
                                                               );
                                                               var17 = 1154777412;
                                                               var17 = hh.aK(var17, -1686476782);
                                                               break;
                                                            case -1173404580:
                                                            default:
                                                               int var12 = var10000;
                                                               if (var12 != 0) {
                                                                  var17 = -1313318263;
                                                                  var17 = hh.bf(var17, -434171516);
                                                               } else {
                                                                  var17 = -289324751;
                                                                  var17 = hh.be(var17, -76441511);
                                                               }

                                                               label196:
                                                               while (true) {
                                                                  switch (var17) {
                                                                     case -233778068:
                                                                        var10000 = 0;
                                                                        var17 = (1477980490)
                                                                              / 10
                                                                              / (10)
                                                                           ^ 881450570;
                                                                        break label196;
                                                                     case -233778067:
                                                                     default:
                                                                        var10000 = var3.getX();
                                                                        var17 = 1477980490 / 10 / 10
                                                                           ^ 881450570;
                                                                        break label196;
                                                                     case -233778066:
                                                                        VelocityPlusPlusBridge.shouldCancelLiquids();
                                                                        var17 = -948774443;
                                                                        var17 = hh.aL(var17, 876954985);
                                                                  }
                                                               }

                                                               switch (var17) {
                                                                  case 879254486:
                                                                  default:
                                                                     int var13 = var10000;
                                                                     if (var12 != 0) {
                                                                        var17 = -1411625049;
                                                                        var17 = hh.bg(var17, 372275630);
                                                                     } else {
                                                                        var17 = (993653954)
                                                                              * -1440138513
                                                                              / (5)
                                                                           - -1447803050;
                                                                     }

                                                                     switch (var17) {
                                                                        case 1835795271:
                                                                        default:
                                                                           var10000 = var3.getY();
                                                                           var17 = -1868295153;
                                                                           var17 = hh.bh(var17, -3294366);
                                                                           break;
                                                                        case 1835795272:
                                                                           return (boolean)(0);
                                                                        case 1835795273:
                                                                           var10000 = 0;
                                                                           var17 = (
                                                                                    -1868295153
                                                                                       - (1806888876)
                                                                                       - (-1080538804)
                                                                                 )
                                                                                 / 11
                                                                              ^ -125908886;
                                                                     }

                                                                     int var14;
                                                                     label155:
                                                                     switch (var17) {
                                                                        case -246917145:
                                                                        default:
                                                                           var14 = var10000;
                                                                           if (var12 != 0) {
                                                                              var17 = -574763749
                                                                                    / 11
                                                                                 + (-1481471125);
                                                                           } else {
                                                                              var17 = 1196322509;
                                                                              var17 = hh.bi(var17, -631532206);
                                                                           }

                                                                           switch (var17) {
                                                                              case -1533722374:
                                                                              default:
                                                                                 var10000 = var3.getZ();
                                                                                 var17 = -355663585;
                                                                                 var17 = hh.bj(var17, -595039193);
                                                                                 break label155;
                                                                              case -1533722373:
                                                                                 var10000 = 0;
                                                                                 var17 = -355663585;
                                                                                 var17 = hh.bk(var17, -862397441);
                                                                                 break label155;
                                                                              case -1533722372:
                                                                                 throw null;
                                                                           }
                                                                        case -246917144:
                                                                           throw null;
                                                                     }

                                                                     while (true) {
                                                                        switch (var17) {
                                                                           case -989431999:
                                                                              pq.k(
                                                                                 Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("2v1mna0shb2oi", 32) ^ -8036999745441002734L
                                                                                 )
                                                                              );
                                                                              hi.values();
                                                                              var17 = -1724431833;
                                                                              var17 = hh.aM(var17, 942005066);
                                                                              break;
                                                                           case -989431998:
                                                                           default:
                                                                              int var15 = var10000;
                                                                              Boolean var16 = tm.j(
                                                                                 (boolean)var4,
                                                                                 var5,
                                                                                 var6,
                                                                                 var7,
                                                                                 k(var1),
                                                                                 (boolean)var8,
                                                                                 var9,
                                                                                 var10,
                                                                                 var11,
                                                                                 (boolean)var12,
                                                                                 var13,
                                                                                 var14,
                                                                                 var15
                                                                              );
                                                                              if (var16 != null) {
                                                                                 var17 = -5004458 * -519841751
                                                                                    - (285564870);
                                                                              } else {
                                                                                 var17 = (821900063) / (5)
                                                                                       + -1862952000
                                                                                       + (850662271)
                                                                                    ^ 971486293;
                                                                              }

                                                                              switch (var17) {
                                                                                 case -191735554:
                                                                                    return d(var0, var1, var2, var3);
                                                                                 case -191735553:
                                                                                    aA.i(
                                                                                       -1,
                                                                                       0,
                                                                                       -1,
                                                                                       9916,
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("p2rj7hdb4vqj", 32) ^ -3698735965897851053L
                                                                                       ),
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("hfrjhs94b82q", 32) ^ 3985531253570248794L
                                                                                       )
                                                                                    );
                                                                                    iC.s(-4, -1, 1000);
                                                                                 case -191735552:
                                                                                 default:
                                                                                    return var16;
                                                                              }
                                                                        }
                                                                     }
                                                                  case 879254487:
                                                                     break label246;
                                                               }
                                                         }
                                                      }
                                                }
                                          }
                                       }
                                 }
                              }
                           case -1993751548:
                              GrimCombatCoordinator.releaseCleanExternalInventoryEpoch();
                              iD.e(
                                 (boolean)(1),
                                 4,
                                 -1,
                                 1,
                                 -1,
                                 -5,
                                 2,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4d3a8rq895shi", 32) ^ 5083799675116646962L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ep8jkd5mg2jr0", 32) ^ -6007110956809629856L),
                                 1,
                                 1,
                                 -1
                              );
                              var17 = (-47879790 / 10 ^ 934814168) + -95760481;
                        }
                     }
               }
            }
         }

         sC.Z();
         ny.u(
            Double.longBitsToDouble(Long.parseUnsignedLong("arvm3hqu05fc3", 32) ^ 1305695959791091075L),
            Double.longBitsToDouble(Long.parseUnsignedLong("b3vtnkvdv85l0", 32) ^ 1013230372759279264L),
            Double.longBitsToDouble(Long.parseUnsignedLong("7epfmqpfq3dps", 32) ^ 3984549695927203644L),
            Double.longBitsToDouble(Long.parseUnsignedLong("58hqmqmi8509g", 32) ^ 1461232079693054256L),
            Double.longBitsToDouble(Long.parseUnsignedLong("3u2t5jkamfafk", 32) ^ 4542906743220840948L),
            Double.longBitsToDouble(Long.parseUnsignedLong("djs46ump0evj9", 32) ^ -1873349055174181271L),
            Double.longBitsToDouble(Long.parseUnsignedLong("6s6u0sq86letb", 32) ^ -3315844604130313301L),
            256,
            Float.intBitsToFloat(0)
         );
         return bi.J(Float.intBitsToFloat(0), -1.0F);
      }
   }

   private static boolean d(BlockPos var0, Direction var1, BlockPos var2, BlockPos var3) {
      int var4 = (-644986916 + 720993848 ^ -1651205133)
            * 431079183
         ^ -1497343328;

      while (true) {
         int var10000;
         switch (var4) {
            case 1076396829:
               if (!var2.equals(var0.down())) {
                  var4 = (-246187059) - 1579465790 + (1284814172) ^ -1611925558;
               } else {
                  var4 = -1295952535;
                  var4 = hh.N(var4, -1538521247);
               }
               continue;
            case 1076396830:
               return var2.equals(var3);
            case 1076396831:
               if (var2 == null) {
                  var4 = (
                        (-2026968256) * (-1944616313) + -771576544 ^ 309182935
                     )
                     - (-1015908593);
               } else {
                  var4 = -47286508;
                  var4 = hh.J(var4, -494621511);
               }
               continue;
            case 1076396832:
               if (var3.equals(var0.up())) {
                  var4 = Math.max(1012889834 ^ 2079042859, 1236142802) ^ 159812080;
               } else {
                  var4 = (-1922513367) + (660357137) + (-1956414224);
               }
               continue;
            case 1076396833:
               if (var2.equals(var0.up())) {
                  var4 = -1295952535;
                  var4 = hh.P(var4, -1117706232);
               } else {
                  var4 = 1114497995;
                  var4 = hh.O(var4, 395226233);
               }
               continue;
            case 1076396834:
               var10000 = 1;
               var4 = (-1421631925 + (-377488646)) / 6 + 1942635208;
               break;
            case 1076396835:
               if (var0 != null) {
                  var4 = -1861518709;
                  var4 = hh.L(var4, -1603476350);
               } else {
                  var4 = 1114497995;
                  var4 = hh.K(var4, 177529621);
               }
               continue;
            case 1076396836:
               if (var1 == Direction.DOWN) {
                  var4 = 953237832;
                  var4 = hh.M(var4, -1880364683);
               } else {
                  var4 = Math.max(
                        -951852706 - (-921743407), 1295290700
                     )
                     ^ 219943506;
               }
               continue;
            case 1076396837:
               if (!var3.equals(var0.down())) {
                  var4 = (
                           Math.max((-1599496003) - (1041077662), 1250718716)
                              ^ 1644875057
                        )
                        / 9
                     + (1075298929);
               } else {
                  var4 = Math.max(1012889834 ^ 2079042859, 1236142802)
                     ^ 159812080;
               }
               continue;
            case 1076396838:
               iO.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("d9k07f0c68ngu", 32) ^ -7743649871900156386L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("pmu4pl1085nk", 32) ^ -5531611331439618316L),
                  -1,
                  (boolean)((int)1992236151L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4clgk40sak7mi", 32) ^ 436589817500409554L)
               );
               return (boolean)((int)1912306749L ^ true);
            case 1076396839:
               return (boolean)(0);
            case 1076396840:
               return (boolean)((int)-333025097L ^ true);
            case 1076396841:
            default:
               if (var3 == null) {
                  var4 = 1222702200;
                  var4 = hh.I(var4, 1155950772);
               } else {
                  var4 = -1943006594 / 13 - 585638603 - -1811497479;
               }
               continue;
            case 1076396842:
               var10000 = 0;
               var4 = (-1421631925 + -377488646) / 6 + 1942635208;
         }

         while (true) {
            switch (var4) {
               case 1642781780:
               default:
                  return (boolean)var10000;
               case 1642781781:
                  uK.d();
                  bR.i(
                     1,
                     -1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("1if2k8ahktgcq", 32) ^ 6419973914001064346L)
                  );
                  var4 = 350537223;
                  var4 = hh.H(var4, 2147472676);
            }
         }
      }
   }

   public static BlockPos e(BlockPos var0, Direction var1, Predicate<BlockPos> var2) {
      int var6 = (-1852495141) * 638645127 + (-1900020521);

      while (true) {
         switch (var6) {
            case 466057041:
               int[] var3 = tm.i(var0.getX(), var0.getY(), var0.getZ(), k(var1));
               if (var3 != null) {
                  var6 = -1328840069 ^ 1655412007 ^ 1543704905;
               } else {
                  var6 = Math.max(-523578692 - 78088621, 550696575)
                        * (537130743)
                        * -1215857773
                     - (-1856399977);
               }

               switch (var6) {
                  case -1906113005:
                     throw null;
                  case -1906113004:
                     return f(var0, var1, var2);
                  case -1906113003:
                  default:
                     int var4 = 0;
                     var6 = -1417406531;
                     var6 = hh.aE(var6, 40278005);

                     label67:
                     while (true) {
                        switch (var6) {
                           case -177870228:
                              return null;
                           case -177870227:
                              throw null;
                           case -177870226:
                              BlockPos var5 = new BlockPos(
                                 var3[var4], var3[var4 + (1)], var3[var4 + (2)]
                              );
                              if (var2.test(var5)) {
                                 var6 = 1802592181;
                                 var6 = hh.aH(var6, -83980699);
                              } else {
                                 var6 = 538699997;
                                 var6 = hh.aG(var6, -1541392686);
                              }

                              while (true) {
                                 switch (var6) {
                                    case 882762284:
                                       var4 += 3;
                                       var6 = ((-1417406531) - 659695443 ^ -416481788)
                                             * -1142765321
                                          - (1980035507);
                                       continue label67;
                                    case 882762285:
                                    default:
                                       return var5.toImmutable();
                                    case 882762286:
                                       ab.f(Double.longBitsToDouble(Long.parseUnsignedLong("93tgj4rbmvdsg", 32) ^ -5902509204078348400L), 0);
                                       uY.g(0, 2);
                                       var6 = (416591745 ^ -1913681641 ^ 2025923272)
                                          + (-1313643068);
                                 }
                              }
                           case -177870225:
                           default:
                              if (var4 < var3.length) {
                                 var6 = 279137494 + -288611420
                                    ^ -999033959
                                    ^ -830903923;
                              } else {
                                 var6 = 715097406;
                                 var6 = hh.aF(var6, 1719341734);
                              }
                        }
                     }
               }
            case 466057042:
               return null;
            case 466057043:
               iz.l(
                  (boolean)(1),
                  -1,
                  2,
                  (boolean)(0),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8rg5231bcivfn", 32) ^ -5606803310657307145L),
                  (boolean)(1)
               );
               com.nnpg.aliceclient.access.b.b.values();
               var6 = 908219127 / 3 / (11) / 2
                  - -179849459;
               break;
            case 466057044:
            default:
               if (var0 != null) {
                  var6 = 1991790015;
                  var6 = hh.aB(var6, -995878155);
               } else {
                  var6 = 1662512613;
                  var6 = hh.aA(var6, 567665744);
               }
               break;
            case 466057045:
               if (var2 == null) {
                  var6 = 1662512613;
                  var6 = hh.aD(var6, -374299067);
               } else {
                  var6 = -2045680080;
                  var6 = hh.aC(var6, 1885600289);
               }
         }
      }
   }

   private static BlockPos f(BlockPos var0, Direction var1, Predicate<BlockPos> var2) {
      int var6 = (Math.max(-21935925, -1999317074) ^ -1757426240)
         + (-307530558);

      while (true) {
         switch (var6) {
            case 1463417292:
               rb.g(
                  0,
                  4,
                  -1,
                  Float.intBitsToFloat(1120403456),
                  -1
               );
               var6 = 104722219;
               var6 = hh.j(var6, -1606256838);
               break;
            case 1463417293:
            default:
               Iterator var3 = b(var1).iterator();
               var6 = -974827886;
               var6 = hh.k(var6, 1469671229);

               while (true) {
                  switch (var6) {
                     case 1374955814:
                        return null;
                     case 1374955815:
                        Direction var4 = (Direction)var3.next();
                        BlockPos var5 = var0.offset(var4);
                        if (var2.test(var5)) {
                           var6 = -115189914;
                           var6 = hh.m(var6, -1725169327);
                        } else {
                           var6 = Math.max(
                                 Math.max((-2141146081) + 1459196959, -1990451783),
                                 -155649598
                              )
                              - 1670661660;
                        }

                        switch (var6) {
                           case -1826311258:
                              var6 = -974827886 / 5 / 6
                                 - -256737238
                                 - (-537423854)
                                 + 613288986;
                              continue;
                           case -1826311256:
                              eT.z(1, 14, 0);
                           case -1826311257:
                           default:
                              return var5.toImmutable();
                        }
                     case 1374955816:
                     default:
                        if (var3.hasNext()) {
                           var6 = ((-126784748) + (645396602) ^ -776339846)
                              + -2103211213;
                        } else {
                           var6 = 1724673100;
                           var6 = hh.l(var6, -1262013345);
                        }
                        break;
                     case 1374955817:
                        throw null;
                  }
               }
         }
      }
   }

   public static boolean g(BlockPos var0, Direction var1, Predicate<BlockPos> var2, Predicate<BlockPos> var3) {
      int var14 = 647215248;
      var14 = hh.ax(var14, -1755746633);

      while (true) {
         switch (var14) {
            case -1461902265:
               int[] var4 = tm.i(var0.getX(), var0.getY(), var0.getZ(), k(var1));
               if (var4 != null) {
                  var14 = -689739667;
                  var14 = hh.ai(var14, -147366958);
               } else {
                  var14 = -2107144724;
                  var14 = hh.ah(var14, 1873928069);
               }

               while (true) {
                  switch (var14) {
                     case 69100803:
                     default:
                        if (var4.length == 0) {
                           var14 = 436334265;
                           var14 = hh.aj(var14, -216918469);
                        } else {
                           var14 = (Math.max(-1109387418, 1693627537) ^ 583666418)
                                    * (-515894487)
                                 + 2051364284
                              ^ -1893512815;
                        }
                        break;
                     case 69100804:
                        throw null;
                     case 69100805:
                        return h(var0, var1, var2, var3);
                     case 69100806:
                        int var5 = 0;
                        int var6 = 0;
                        int var7 = var4.length / 3;
                        int var8 = 0;
                        var14 = 1854072013;
                        var14 = hh.ak(var14, -1348480634);

                        label99:
                        while (true) {
                           boolean var12;
                           Boolean var13;
                           switch (var14) {
                              case -200633293:
                                 int var9 = var8 * 3;
                                 BlockPos var10 = new BlockPos(
                                    var4[var9], var4[var9 + (1)], var4[var9 + 2]
                                 );
                                 boolean var11 = var2.test(var10);
                                 if (!var11) {
                                    var14 = 1937832506;
                                    var14 = hh.ao(var14, 456468966);
                                 } else {
                                    var14 = -73231579;
                                    var14 = hh.an(var14, 1662984356);
                                 }

                                 switch (var14) {
                                    case -1998762408:
                                       break;
                                    case -1998762407:
                                       GuiSettings.Theme.values();
                                       break;
                                    case -1998762406:
                                    default:
                                       return (boolean)(0);
                                 }

                                 var5 |= (1) << var8;
                                 var12 = var3.test(var10);
                                 var13 = tm.l((boolean)((int)1783636069L ^ true), var12);
                                 if (var13 != null) {
                                    var14 = 1485097995 + (841324388) + (842467648);
                                 } else {
                                    var14 = 376291578;
                                    var14 = hh.ap(var14, -189522812);
                                 }
                                 break;
                              case -200633292:
                                 Boolean var15 = tm.m(k(var1), var5, var6);
                                 if (var15 != null) {
                                    var14 = -761205491;
                                    var14 = hh.av(var14, -1343450624);
                                 } else {
                                    var14 = Math.max(Math.max(635801853, 1954009542), 1632166172)
                                       - -1617756245
                                       + 1357833425;
                                 }

                                 int var10000;
                                 switch (var14) {
                                    case 634631917:
                                       sY.f(Long.parseUnsignedLong("48srftjabaukl", 32) ^ -4932409079872453270L);
                                       ai.m(-1, -1);
                                    case 634631916:
                                       var10000 = 1;
                                       var14 = 904812333;
                                       var14 = hh.aw(var14, -1258490122);
                                       break;
                                    case 634631918:
                                    default:
                                       var10000 = var15;
                                       var14 = (904812333 - 1675591538 - (-1364641691))
                                             / (7)
                                          + (195758083)
                                          - (-755934291);
                                 }

                                 switch (var14) {
                                    case 1036529871:
                                       return (boolean)((int)297381446L ^ true);
                                    case 1036529872:
                                    default:
                                       return (boolean)var10000;
                                 }
                              case -200633291:
                              default:
                                 if (var8 < var7) {
                                    var14 = -582044326;
                                    var14 = hh.am(var14, 2070363993);
                                 } else {
                                    var14 = 1042614267;
                                    var14 = hh.al(var14, -869624667);
                                 }
                                 continue;
                              case -200633290:
                                 jV.n(
                                    6,
                                    (boolean)((int)249916929L ^ true),
                                    (boolean)(1),
                                    (boolean)((int)-1532666938L ^ true),
                                    (boolean)(0),
                                    (boolean)((int)-915457521L ^ true),
                                    (boolean)((int)1677349145L ^ true),
                                    -11122,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7k2abqi7ga37r", 32) ^ 4201941828641295611L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3771amle2d1nj", 32) ^ 8330580369152050931L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8merkrm8pvl3j", 32) ^ -5419109231630494605L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6q7bh107dbp1c", 32) ^ -3243311877214313428L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("khptfg1af5o3", 32) ^ 5352314284982900483L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7svf1gtm59kla", 32) ^ -4499692480918924630L),
                                    11,
                                    0,
                                    2,
                                    2,
                                    -1,
                                    1,
                                    Float.intBitsToFloat(-1055916032)
                                 );
                                 af.w(-6);
                                 return (boolean)(1);
                           }

                           while (true) {
                              switch (var14) {
                                 case -1126077267:
                                    var14 = -270369527;
                                    var14 = hh.as(var14, -288115425);
                                    break;
                                 case -1126077266:
                                    gT.k(1, 14);
                                    kM.o(Long.parseUnsignedLong("7mja5aot6kcqe", 32) ^ 8884833876521399117L, 1);
                                 case -1126077265:
                                 default:
                                    if (!var13) {
                                       var14 = 1348948358;
                                       var14 = hh.ar(var14, -186980942);
                                    } else {
                                       var14 = 991946212;
                                       var14 = hh.aq(var14, 710315527);
                                    }
                                    break;
                                 case -1126077264:
                                    if (var12) {
                                       var14 = (
                                                (-1443227480) - 1969404333 + (-241424656)
                                                   ^ 2007669308
                                             )
                                             - (-1874977219)
                                          ^ 2109369641;
                                    } else {
                                       var14 = -367234076;
                                       var14 = hh.au(var14, -1226773035);
                                    }
                                    break;
                                 case -1126077263:
                                    var8++;
                                    var14 = Math.max(
                                          Math.max(1854072013 ^ -532483430, -1549578294),
                                          -1859457203
                                       )
                                       - -1348945003;
                                    continue label99;
                                 case -1126077262:
                                    if (var12) {
                                       var14 = -270369527;
                                       var14 = hh.at(var14, 1968580684);
                                    } else {
                                       var14 = (Math.max(991946212, 285888899) - -341651385)
                                             / (14)
                                             / (10)
                                          ^ -1133496975;
                                    }
                                    break;
                                 case -1126077261:
                                    var6 |= 1 << var8;
                                    var14 = ((-367234076) + -1193189492 + (-398264717))
                                          / (6)
                                       ^ 1349230816;
                                    break;
                                 case -1126077260:
                                    return (boolean)(0);
                              }
                           }
                        }
                     case 69100807:
                        return (boolean)((int)-2048263352L ^ true);
                  }
               }
            case -1461902264:
            default:
               if (var0 == null) {
                  var14 = Math.max(1007015519 ^ 1630751631, 588099156)
                     + 1587403021
                     - (318198420);
               } else {
                  var14 = Math.max(-533786438 - -1498049946, 1209906976)
                     - (-146308419)
                     - -1476849636;
               }
               break;
            case -1461902263:
               return (boolean)(0);
            case -1461902262:
               return (boolean)bX.j(Long.parseUnsignedLong("96kr4aa0mmir8", 32) ^ -7830805021545772248L, 1, 1);
         }
      }
   }

   private static boolean h(BlockPos var0, Direction var1, Predicate<BlockPos> var2, Predicate<BlockPos> var3) {
      int var8 = -1801372802;
      var8 = hh.v(var8, 1594085012);
      List var4;
      switch (var8) {
         case -1857477943:
            pq.s(1);
         case -1857477944:
         default:
            var4 = b(var1);
            if (var0 != null) {
               var8 = -604707008;
               var8 = hh.n(var8, -544587790);
            } else {
               var8 = ((1638788532) * (-1770379535) * 1294908417 ^ 1328766073)
                  - 919744235
                  + (1589868003);
            }
      }

      while (true) {
         switch (var8) {
            case 1822636291:
               throw null;
            case 1822636292:
            default:
               if (var4.isEmpty()) {
                  var8 = 1638788532;
                  var8 = hh.p(var8, 656401807);
               } else {
                  var8 = 967630522;
                  var8 = hh.o(var8, 234593384);
               }
               break;
            case 1822636293:
               return (boolean)((int)-447414772L ^ true);
            case 1822636294:
               Iterator var5 = var4.iterator();
               var8 = (963618492) + -922197561 + 652934510;

               label52:
               while (true) {
                  BlockPos var7;
                  switch (var8) {
                     case 694355439:
                        return (boolean)((int)621412849L ^ true);
                     case 694355440:
                        ql.a();
                        lo.b(-1);
                     case 694355441:
                     default:
                        if (var5.hasNext()) {
                           var8 = -1153630837;
                           var8 = hh.r(var8, -349853824);
                        } else {
                           var8 = 1280758572;
                           var8 = hh.q(var8, 432063241);
                        }
                        continue;
                     case 694355442:
                        Direction var6 = (Direction)var5.next();
                        var7 = var0.offset(var6);
                        if (var2.test(var7)) {
                           var8 = -1201060759;
                           var8 = hh.s(var8, 1470990523);
                        } else {
                           var8 = ((1648614508) + (-219776886) + (-967407544))
                                 * -1292621909
                                 * 1223570139
                              ^ 1818379129;
                        }
                  }

                  while (true) {
                     switch (var8) {
                        case 245690327:
                           return (boolean)(0);
                        case 245690328:
                           throw null;
                        case 245690329:
                           var8 = 963618492;
                           var8 = hh.u(var8, 299887650);
                           continue label52;
                        case 245690330:
                        default:
                           if (var3.test(var7)) {
                              var8 = ((1648614508) + -219776886 + (-967407544))
                                    * -1292621909
                                    * 1223570139
                                 ^ 1818379129;
                           } else {
                              var8 = 384650429;
                              var8 = hh.t(var8, 949681735);
                           }
                     }
                  }
               }
         }
      }
   }

   public static BlockPos i(BlockPos var0, Direction var1, Predicate<BlockPos> var2, Predicate<BlockPos> var3) {
      int var13 = (-766036948 ^ -217404325 ^ 1753758885) - -184049024;

      while (true) {
         switch (var13) {
            case 1422787152:
               int[] var4 = tm.i(var0.getX(), var0.getY(), var0.getZ(), k(var1));
               if (var4 != null) {
                  var13 = 1793811353;
                  var13 = hh.V(var13, -1298730338);
               } else {
                  var13 = 2117419466;
                  var13 = hh.U(var13, 1468824287);
               }

               switch (var13) {
                  case -27747759:
                     break;
                  case -27747758:
                  default:
                     int var5 = var4.length / 3;
                     if (var5 == 0) {
                        var13 = Math.max(2054708122, -921501816)
                              + (-2127707948)
                              - 824773487
                           ^ -950845629;
                     } else {
                        var13 = 120169155;
                        var13 = hh.W(var13, -961418840);
                     }

                     label158:
                     while (true) {
                        int var6;
                        switch (var13) {
                           case 221130680:
                              if (var2 != null) {
                                 var13 = 238059116 + (-16928435);
                              } else {
                                 var13 = (
                                       (-202780196 * 1858196605 + (2126342064))
                                             * -912880881
                                          ^ -1947913236
                                    )
                                    - 339601037;
                              }
                              continue;
                           case 221130681:
                              var6 = 0;
                              var13 = -2064107671;
                              var13 = hh.X(var13, 1268437548);
                              break;
                           case 221130682:
                              sC.Z();
                              var13 = 10829661;
                              var13 = hh.Q(var13, -465987601);
                              continue;
                           case 221130683:
                              var6 = 0;
                              if (var3 != null) {
                                 var13 = (-1222031808) + (271890769) - (-94926440);
                              } else {
                                 var13 = Math.max(1364108778, 1963462312) ^ -1207010477;
                              }
                              break;
                           case 221130684:
                           default:
                              return null;
                        }

                        label156:
                        while (true) {
                           int var7;
                           label167: {
                              int var10002;
                              switch (var13) {
                                 case -855214601:
                                    tV.j(Double.longBitsToDouble(Long.parseUnsignedLong("f7necphfglar", 32) ^ 5152943047179785563L));
                                    Commands.get();
                                 case -855214598:
                                    var7 = var6 * 3;
                                    BlockPos var17 = new BlockPos(
                                       var4[var7], var4[var7 + 1], var4[var7 + 2]
                                    );
                                    if (var2.test(var17)) {
                                       var13 = (1857122758 - -886929582)
                                             * -976882077
                                          + 1155156887;
                                    } else {
                                       var13 = Math.max(-546900254, 2044216655) / (11)
                                          ^ -2101491904;
                                    }

                                    switch (var13) {
                                       case -1985057165:
                                       default:
                                          return var17.toImmutable();
                                       case -1985057164:
                                          aX.k(
                                             Float.intBitsToFloat(1056964608),
                                             Float.intBitsToFloat(1065353216),
                                             Float.intBitsToFloat(1073741824)
                                          );
                                       case -1985057163:
                                          var6++;
                                          var13 = -2064107671;
                                          var13 = hh.Y(var13, 310698157);
                                          continue;
                                    }
                                 case -855214600:
                                 default:
                                    if (var6 >= var5) {
                                       var13 = (
                                             (-202780196 * 1858196605 + 2126342064)
                                                   * -912880881
                                                ^ -1947913236
                                          )
                                          - 339601037;
                                       continue label158;
                                    }

                                    var13 = Math.max(-672245048, 2121729685) - -1318023013;
                                    continue;
                                 case -855214599:
                                    var7 = 0;
                                    var13 = -87091591;
                                    var13 = hh.Z(var13, -140561289);
                                    break label167;
                                 case -855214597:
                                    if (var3 != null) {
                                       var13 = 1620754349;
                                       var13 = hh.af(var13, -1251453254);
                                    } else {
                                       var13 = (-1426862141) / 5 - -99379945;
                                    }

                                    switch (var13) {
                                       case -185992484:
                                       default:
                                          var10002 = 1;
                                          var13 = -107612205;
                                          var13 = hh.ag(var13, 1957516630);
                                          break;
                                       case -185992483:
                                          var10002 = 0;
                                          var13 = (-107612205)
                                                * (-1538048557)
                                                / 7
                                                * 1194355001
                                                * (1990148903)
                                             + -1534360523;
                                          break;
                                       case -185992482:
                                          ow.l(
                                             64,
                                             Long.parseUnsignedLong("5cfmfse2vkfaa", 32) ^ -6214633111930158405L,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("d83gaokb23aht", 32) ^ -3166581646398739907L)
                                          );
                                          ow.s(
                                             2,
                                             2,
                                             (boolean)(0),
                                             (boolean)((int)-1619556313L ^ true)
                                          );
                                          return null;
                                    }
                              }

                              while (true) {
                                 switch (var13) {
                                    case 753934450:
                                       gA.a();
                                       wk.e(Float.intBitsToFloat(-1051721728), -1);
                                       var13 = 1635976876;
                                       var13 = hh.R(var13, 1803677262);
                                       break;
                                    case 753934451:
                                    default:
                                       var7 = tm.n(var5, 0, (boolean)var10002, var6);
                                       if (var7 >= 0) {
                                          var13 = (
                                                   ((-524447185) + (-894893204)) / (10)
                                                      ^ 1868036267
                                                )
                                                - (-1406947835)
                                             ^ 1613339290;
                                       } else {
                                          var13 = (-1906920999) * -848815751 - 921479597;
                                       }
                                       break label167;
                                 }
                              }
                           }

                           label154:
                           while (true) {
                              int var47;
                              switch (var13) {
                                 case -1936484637:
                                 default:
                                    if (var7 >= var5) {
                                       var13 = Math.max(1364108778, 1963462312) ^ -1207010477;
                                       continue label156;
                                    }

                                    var13 = -1400740002;
                                    var13 = hh.aa(var13, -1415684316);
                                    continue;
                                 case -1936484636:
                                    var47 = 0;
                                    var13 = Math.max(491211724 - (1318596736), 124240629)
                                       ^ 2031591705
                                       ^ -304580707
                                       ^ -1894594327;
                                    break;
                                 case -1936484635:
                                    var47 = var7;
                                    var13 = Math.max((491211724) - 1318596736, 124240629)
                                       ^ 2031591705
                                       ^ -304580707
                                       ^ -1894594327;
                                    break;
                                 case -1936484634:
                                    if (var7 < var5) {
                                       var13 = (-311392918) - -1729178783 ^ -669899540;
                                    } else {
                                       var13 = (-1906920999) * -848815751 - (921479597);
                                    }
                                    continue;
                                 case -1936484632:
                                    GuiDraw.fadeJava(16, Float.intBitsToFloat(-1082130432));
                                 case -1936484633:
                                    int var8 = var7 * (3);
                                    BlockPos var9 = new BlockPos(
                                       var4[var8], var4[var8 + (1)], var4[var8 + (2)]
                                    );
                                    if (var3.test(var9)) {
                                       var13 = (-580306693 + (344767447))
                                             / 9
                                          + -849564403;
                                    } else {
                                       var13 = (136542581 ^ -1357396146 ^ -1379452287)
                                             / 7
                                          ^ 1738862987
                                          ^ -1376180388;
                                    }

                                    while (true) {
                                       switch (var13) {
                                          case -875735431:
                                             rW.g(
                                                (boolean)(0),
                                                (boolean)(0),
                                                (boolean)(0),
                                                (boolean)(1),
                                                (boolean)((int)1091032308L ^ true),
                                                (boolean)(0),
                                                (boolean)(0),
                                                (boolean)(1),
                                                (boolean)((int)441494093L ^ true),
                                                (boolean)((int)-1315133389L ^ true),
                                                (boolean)((int)1313973651L ^ true),
                                                (boolean)((int)-1746074139L ^ true),
                                                (boolean)(1),
                                                (boolean)((int)451440701L ^ true),
                                                (boolean)((int)-2055260767L ^ true),
                                                (boolean)(0),
                                                (boolean)((int)939540615L ^ true)
                                             );
                                             ja.i(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("8ukc4hr3ud2on", 32) ^ 5725065300092029719L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("7d969itmvsti4", 32) ^ -3939302121819703740L)
                                             );
                                             var13 = Math.max(
                                                   Math.max(-1679981945, -1967931743), -488390242
                                                )
                                                + (2081342412);
                                             break;
                                          case -875735430:
                                          default:
                                             var6 |= 1 << var7;
                                             int var10 = tm.n(var5, 0, (boolean)((int)2100013451L ^ true), var6);
                                             if (var10 >= 0) {
                                                var13 = 1759658480;
                                                var13 = hh.ab(var13, -887314620);
                                             } else {
                                                var13 = Math.max(1306024713, -1599626017) + -1571510222;
                                             }

                                             label128:
                                             while (true) {
                                                switch (var13) {
                                                   case -265485510:
                                                      var47 = var10;
                                                      var13 = 90382708;
                                                      var13 = hh.ad(var13, 1051666497);
                                                      break label128;
                                                   case -265485509:
                                                      var47 = var7;
                                                      var13 = 90382708;
                                                      var13 = hh.ae(var13, -211274209);
                                                      break label128;
                                                   case -265485508:
                                                      oU.a();
                                                      br.c(false, 13);
                                                      var13 = -1442474215
                                                         + (-2056776842);
                                                      break;
                                                   case -265485507:
                                                   default:
                                                      if (var10 < var5) {
                                                         var13 = (157342920) - 307262836 + -115565594;
                                                      } else {
                                                         var13 = 1306024713;
                                                         var13 = hh.ac(var13, 1900866048);
                                                      }
                                                }
                                             }

                                             switch (var13) {
                                                case -2092002352:
                                                   return null;
                                                case -2092002351:
                                                default:
                                                   int var11 = var47;
                                                   int var12 = var11 * (3);
                                                   return new BlockPos(
                                                         var4[var12],
                                                         var4[var12 + 1],
                                                         var4[var12 + (2)]
                                                      )
                                                      .toImmutable();
                                             }
                                          case -875735429:
                                             var7++;
                                             var13 = -87091591 - (-613911567) - (-1831662683);
                                             continue label154;
                                       }
                                    }
                              }

                              switch (var13) {
                                 case 482008215:
                                    jn.B(
                                       15,
                                       0,
                                       4,
                                       (boolean)((int)-712740329L ^ true),
                                       1,
                                       0
                                    );
                                 case 482008216:
                                 default:
                                    int var16 = var47;
                                    int var18 = var16 * 3;
                                    return new BlockPos(
                                          var4[var18], var4[var18 + (1)], var4[var18 + 2]
                                       )
                                       .toImmutable();
                              }
                           }
                        }
                     }
                  case -27747757:
                     return j(var0, var1, var2, var3);
               }
            case 1422787155:
               throw null;
            case 1422787153:
               return null;
            case 1422787154:
            default:
               if (var0 == null) {
                  var13 = -211217174;
                  var13 = hh.T(var13, -1391968188);
               } else {
                  var13 = -1066927879;
                  var13 = hh.S(var13, -428696604);
               }
         }
      }
   }

   private static BlockPos j(BlockPos var0, Direction var1, Predicate<BlockPos> var2, Predicate<BlockPos> var3) {
      int var9 = (-1475982855 + (2010025964)) / (11) - -1031140559;

      while (true) {
         switch (var9) {
            case 1079689931:
               BlockPos var4 = f(var0, var1, var2);
               if (var4 != null) {
                  var9 = 44199954;
                  var9 = hh.y(var9, -53084931);
               } else {
                  var9 = (-803326878) / (12) / (11) / (10)
                     - -1818683892;
               }

               while (true) {
                  switch (var9) {
                     case 1818075311:
                     default:
                        return var4;
                     case 1818075312:
                        List var5 = b(var1);
                        if (var3 != null) {
                           var9 = 1102266628;
                           var9 = hh.z(var9, -1499532366);
                        } else {
                           var9 = Math.max(-2128950257 - (2028577960), -1173876392)
                              - (1343548849);
                        }

                        label74:
                        while (true) {
                           BlockPos var10000;
                           switch (var9) {
                              case -1206109774:
                                 throw null;
                              case -1206109773:
                                 var10000 = null;
                                 var9 = Math.max(
                                       Math.max(
                                          Math.max((1357949676) - (211820132), -788316178),
                                          1371353799
                                       ),
                                       -1596238988
                                    )
                                    - -1530764332;
                                 break;
                              case -1206109772:
                              default:
                                 Iterator var6 = var5.iterator();
                                 var9 = -629561633;
                                 var9 = hh.A(var9, -921227990);

                                 while (true) {
                                    switch (var9) {
                                       case 2075810137:
                                          qk.o(Double.longBitsToDouble(Long.parseUnsignedLong("dpag1r6b7tbfp", 32) ^ -7137358950407688711L));
                                          return gZ.O(Long.parseUnsignedLong("aj2qod6thnjgu", 32) ^ -6229788448402977252L);
                                       case 2075810138:
                                          Direction var7 = (Direction)var6.next();
                                          BlockPos var8 = var0.offset(var7);
                                          if (var3.test(var8)) {
                                             var9 = -2125236354;
                                             var9 = hh.E(var9, 1547372924);
                                          } else {
                                             var9 = 2004354792;
                                             var9 = hh.D(var9, -1542255215);
                                          }

                                          switch (var9) {
                                             case 2134423288:
                                                rb.k(
                                                   10,
                                                   Float.intBitsToFloat(-1082130432),
                                                   3
                                                );
                                                NoRenderBridge.BannerRenderMode.values();
                                             case 2134423289:
                                                var9 = -629561633;
                                                var9 = hh.F(var9, -607605624);
                                                continue;
                                             case 2134423290:
                                             default:
                                                return var8.toImmutable();
                                          }
                                       case 2075810139:
                                       default:
                                          if (!var6.hasNext()) {
                                             var9 = -2128950257;
                                             var9 = hh.B(var9, -1825875032);
                                             continue label74;
                                          }

                                          var9 = 1672258411;
                                          var9 = hh.C(var9, -716232420);
                                    }
                                 }
                              case -1206109771:
                                 var10000 = var0.offset((Direction)var5.getFirst()).toImmutable();
                                 var9 = Math.max(
                                       Math.max(
                                          Math.max(1357949676 - (211820132), -788316178),
                                          1371353799
                                       ),
                                       -1596238988
                                    )
                                    - (-1530764332);
                                 break;
                              case -1206109770:
                                 if (var5.isEmpty()) {
                                    var9 = -1358688411;
                                    var9 = hh.G(var9, 48368340);
                                 } else {
                                    var9 = Math.max(
                                          Math.max(1198674568 - (741711467), 573366190),
                                          1973174441
                                       )
                                       - (-1115683084);
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var9) {
                                 case -1392849165:
                                 default:
                                    return var10000;
                                 case -1392849164:
                                    iC.x(
                                       8,
                                       10,
                                       0,
                                       -7,
                                       -1,
                                       2
                                    );
                                    E.a();
                                    var9 = 1332541239;
                                    var9 = hh.x(var9, -1702093783);
                              }
                           }
                        }
                     case 1818075313:
                        GrimCombatCoordinator.emergencyMainhandBridgePending(Long.parseUnsignedLong("djpcd3c1mpvec", 32) ^ -2745633250651341362L);
                        fh.c(Double.longBitsToDouble(Long.parseUnsignedLong("etf8lm64v97oi", 32) ^ -5865633187405455598L));
                        var9 = Math.max(1323146387, -424284163)
                           ^ -1324610645
                           ^ -661714395
                           ^ -793900719;
                  }
               }
            case 1079689932:
            default:
               if (var0 == null) {
                  var9 = Math.max(
                        (82188430 + 1061181027) * -1870372733, 1470515114
                     )
                     ^ 402425188;
               } else {
                  var9 = 1628367094 * (-1074530009) ^ -1258028623;
               }
               break;
            case 1079689933:
               mu.d(
                  Long.parseUnsignedLong("dpudo6nvlmu98", 32) ^ 2523783574107490011L,
                  Long.parseUnsignedLong("3di09hq604rkm", 32) ^ 3947415581229215389L,
                  Long.parseUnsignedLong("3urh8v2nbes7r", 32) ^ 4570635720375890155L
               );
               var9 = 1369660787;
               var9 = hh.w(var9, -1309829954);
               break;
            case 1079689934:
               return null;
         }
      }
   }

   private static int k(Direction var0) {
      int var1 = (202269109) / (7) ^ -849181885;

      while (true) {
         int var10000;
         switch (var1) {
            case -858101216:
            default:
               if (var0 == null) {
                  var1 = -1473048671;
                  var1 = hh.az(var1, -1006852061);
               } else {
                  var1 = 1616127368;
                  var1 = hh.ay(var1, 214943125);
               }
               continue;
            case -858101215:
               var10000 = var0.ordinal();
               var1 = -1494847299 / 9 / 5 + 1458933375;
               break;
            case -858101214:
               var10000 = -1;
               var1 = -1494847299 / (9) / 5 + (1458933375);
               break;
            case -858101213:
               throw null;
         }

         switch (var1) {
            case 1425714546:
               return 100;
            case 1425714547:
            default:
               return var10000;
         }
      }
   }

}
