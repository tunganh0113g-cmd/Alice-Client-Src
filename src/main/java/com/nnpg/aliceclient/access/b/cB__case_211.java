package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BubbleColumnBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public final class cB {
   public static final double a = 2.0;
   public static final int b = 384;
private cB() {
   }

   public static boolean a(BlockState var0) {
      int var1 = -1002055213;
      var1 = sE.f(var1, -2025504927);

      while (true) {
         int var10000;
         switch (var1) {
            case -89539344:
               an.a();
               qN.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("h6sbg2v1pmdj", 32) ^ 620242758755211699L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8m2pnihqjqcvs", 32) ^ -5405665816966515716L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eng6r7pjiguts", 32) ^ -6070611236630266948L)
               );
               return (boolean)(1);
            case -89539343:
               var10000 = 1;
               var1 = Math.max(-1341505169 - -390967177, -1681498973) - (-277590136)
                  ^ -2122005402;
               break;
            case -89539342:
               if (var0.isOf(Blocks.BUBBLE_COLUMN)) {
                  var1 = -611143306;
                  var1 = sE.c(var1, -1521241218);
               } else {
                  var1 = -1555150500;
                  var1 = sE.b(var1, -399246893);
               }
               continue;
            case -89539341:
               var10000 = 0;
               var1 = -1341505169;
               var1 = sE.e(var1, -2040026110);
               break;
            case -89539340:
            default:
               if (var0 != null) {
                  var1 = 568234824;
                  var1 = sE.a(var1, 815258422);
               } else {
                  var1 = (-1555150500 / 16 ^ 2049259435) * -846261455
                     - -1283442502;
               }
               continue;
            case -89539339:
               if (!(Boolean)var0.get(BubbleColumnBlock.DRAG)) {
                  var1 = 1346263529
                     + -599885288
                     - 522662559
                     + 1017002346
                     - 1330257371;
               } else {
                  var1 = -1555150500;
                  var1 = sE.d(var1, 1854618967);
               }
               continue;
         }

         switch (var1) {
            case 1449616661:
               throw null;
            case 1449616662:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static y b(final BlockView var0) {
      return new y() {
         @Override
         public boolean upward(int var1, int var2, int var3) {
            return cB.a(var0.getBlockState(new BlockPos(var1, var2, var3)));
         }

         @Override
         public boolean air(int var1, int var2, int var3) {
            return var0.getBlockState(new BlockPos(var1, var2, var3)).isAir();
         }
      };
   }

   public static double c(y var0, int var1, int var2, int var3) {
      int var6 = ((-1220498162) / (13) - (1417086429) - 1833867334)
            * -697674311
         - (86495192);

      while (true) {
         switch (var6) {
            case -1310601744:
               throw null;
            case -1310601743:
               Double var7 = x.e(var2, (boolean)(0), 0);
               if (var7 != null) {
                  var6 = ((-664348110) - (-1778258066)) / 14 - 1715526370;
               } else {
                  var6 = (-1768784438) / 13 * 126436849
                     ^ -115083713
                     ^ -1745355705;
               }

               double var10000;
               label60:
               while (true) {
                  switch (var6) {
                     case -1635961374:
                     default:
                        var10000 = var7;
                        var6 = 1562699746 + 99273167 ^ 1384317896;
                        break label60;
                     case -1635961373:
                        var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("cuov3ml9r6sge", 32) ^ -5720728533711228402L);
                        var6 = 1562699746;
                        var6 = sE.m(var6, 1913153719);
                        break label60;
                     case -1635961372:
                        fh.d();
                        jn.C(
                           1000,
                           1,
                           4,
                           0,
                           -1
                        );
                        var6 = 1639996075;
                        var6 = sE.l(var6, -602038228);
                  }
               }

               switch (var6) {
                  case 831304313:
                  default:
                     return var10000;
                  case 831304314:
                     return mC.g(Double.longBitsToDouble(Long.parseUnsignedLong("9tc5rnh951vkf", 32) ^ -6827250617584386417L), 0);
               }
            case -1310601742:
               int var4 = 0;
               var6 = -1480959205;
               var6 = sE.n(var6, 474436987);

               while (true) {
                  switch (var6) {
                     case -1549783911:
                        if (var0.upward(var1, var2 + var4 + 1, var3)) {
                           var6 = ((-858779911) * -679311187 ^ -2033584927)
                              - -1993775606;
                        } else {
                           var6 = 205303649;
                           var6 = sE.q(var6, 81022209);
                        }
                        break;
                     case -1549783910:
                        var4++;
                        var6 = -1480959205;
                        var6 = sE.r(var6, -2010439840);
                        break;
                     case -1549783909:
                        throw null;
                     case -1549783908:
                        Double var5 = x.e(var2, (boolean)(1), var4);
                        if (var5 != null) {
                           var6 = 737544973 / 14 - (1331788256);
                        } else {
                           var6 = 790359992;
                           var6 = sE.s(var6, 2124538403);
                        }

                        switch (var6) {
                           case -1279106475:
                              vs.a();
                              BetterChatBridge.chatInputLimit(0);
                              return Double.longBitsToDouble(Long.parseUnsignedLong("b4qgsg1am32b6", 32) ^ -5590624649913202330L);
                           case -1279106474:
                              return var2 + var4 + Double.longBitsToDouble(Long.parseUnsignedLong("b2svrfjpgj62f", 32) ^ -8177415984302679985L);
                           case -1279106473:
                           default:
                              return var5;
                        }
                     case -1549783907:
                     default:
                        if (var4 < 384) {
                           var6 = -125257508;
                           var6 = sE.p(var6, 358229058);
                        } else {
                           var6 = 205303649;
                           var6 = sE.o(var6, -170874376);
                        }
                  }
               }
            case -1310601741:
            default:
               if (!var0.upward(var1, var2, var3)) {
                  var6 = -1333398812 / (6) - -1458556840 - (-1748041848);
               } else {
                  var6 = (Math.max(172361639, 1893412189) ^ 1785001303)
                     - -337465638
                     - (-1788865334)
                     - -409254284;
               }
         }
      }
   }

   public static boolean d(double var0, int var2, double var3) {
      int var6 = ((-1887198125) - (-498998201))
            * (-1170742029)
            / 4
            * -1259862421
         + (-1495168713);
      Boolean var5;

      var6 = switch (var6) {
         default -> {
            var5 = x.f(var0, var2, var3);
            if (var5 != null) {
               yield -2069695761 ^ 734134692 ^ -1458882242;
            } else {
               yield Math.max(
                     (-317665401) - (-952274059) + 436004684 ^ 1373755848,
                     -665333353
                  )
                  + -1741017119;
            }
         }
         case -1583864853 -> throw null;
      };

      while (true) {
         int var10000;
         switch (var6) {
            case 107727473:
               var10000 = 0;
               var6 = -365009535;
               var6 = sE.k(var6, -224227756);
               break;
            case 107727474:
               var10000 = 1;
               var6 = -365009535;
               var6 = sE.j(var6, 545968224);
               break;
            case 107727475:
               if (var3 >= var2 - Double.longBitsToDouble(Long.parseUnsignedLong("5kan0f901ucpp", 32) ^ 7312300120189344453L)) {
                  var6 = 540567865;
                  var6 = sE.i(var6, 1815721478);
               } else {
                  var6 = -628484796 * -767646267 / (3) + -40104107;
               }
               continue;
            case 107727476:
               throw null;
            case 107727477:
            default:
               return var5;
            case 107727478:
               if (var3 <= var0 + Double.longBitsToDouble(Long.parseUnsignedLong("1u2khd4o6dtth", 32) ^ 6848446064339908529L)) {
                  var6 = (-1142438825 + (-1040026692)) * 1002620443
                        - 1158110424
                     ^ 253424987;
               } else {
                  var6 = (-628484796) * (-767646267) / 3 + (-40104107);
               }
               continue;
            case 107727479:
               if (Double.isFinite(var0)) {
                  var6 = 1286944933;
                  var6 = sE.h(var6, 785125019);
               } else {
                  var6 = -628484796;
                  var6 = sE.g(var6, 429558581);
               }
               continue;
         }

         switch (var6) {
            case -206487213:
               return (boolean)iQ.q(7, 13);
            case -206487212:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static BlockPos e(y var0, double var1, double var3, double var5) {
      int var14 = (401752091 + -1824006932) * 2046877123 + 1743805850
         ^ 132589126;

      while (true) {
         switch (var14) {
            case 1369744040:
               ar.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("a9k7fmindcsgp", 32) ^ -7268546239269539303L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("85j1es8l0shog", 32) ^ 4412453283819308816L)
               );
               var14 = 758627869;
               var14 = sE.y(var14, 832783392);
               break;
            case 1369744041:
            default:
               int[] var7 = x.h(var1, var3, var5);
               if (var7 != null) {
                  var14 = 1443766420;
                  var14 = sE.A(var14, -1047995785);
               } else {
                  var14 = -1505116693 + (-1445031204) + (-650049227);
               }

               int var8;
               int var9;
               int var10;
               switch (var14) {
                  case 694770172:
                     var8 = (int)Math.floor(var1);
                     var9 = (int)Math.floor(var3);
                     var10 = (int)Math.floor(var5);
                     var14 = -1784154339;
                     var14 = sE.B(var14, -68567416);
                     break;
                  case 694770174:
                     qY.f();
                     kF.m(0, -3, -1, 1);
                  case 694770173:
                  default:
                     var8 = var7[0];
                     var9 = var7[1];
                     var10 = var7[2];
                     var14 = Math.max(
                           Math.max(-1784154339, -1461558998) * 1580051949,
                           84334816
                        )
                        - (1438480759)
                        - -1590171509;
               }

               while (true) {
                  switch (var14) {
                     case 236025563:
                        int var15 = 0;
                        var14 = 1183113808;
                        var14 = sE.F(var14, 331328777);

                        label117:
                        while (true) {
                           int var16;
                           switch (var14) {
                              case 207474062:
                              default:
                                 if (var15 <= (int)Math.ceil(Double.longBitsToDouble(Long.parseUnsignedLong("i8i5gq30ng4u", 32) ^ 5269850958053752990L))) {
                                    var14 = (
                                          Math.max(998027708 + (-1370138934), 1673506388)
                                             ^ -1581527180
                                       )
                                       - -1247374447;
                                 } else {
                                    var14 = -14778323
                                       - 1692537222
                                       - -1914789610;
                                 }
                                 continue;
                              case 207474063:
                                 var16 = var9 - (1) - var15;
                                 if (var0.upward(var8, var16, var10)) {
                                    var14 = -2132078664;
                                    var14 = sE.G(var14, 2053139308);
                                 } else {
                                    var14 = -1801804800 - (474312324) ^ -151919537;
                                 }
                                 break;
                              case 207474064:
                                 bt.e(1000, Float.intBitsToFloat(0));
                                 du.a();
                                 return null;
                              case 207474065:
                                 return null;
                           }

                           while (true) {
                              switch (var14) {
                                 case -1901801166:
                                    mD.a(Float.intBitsToFloat(1065353216));
                                    var14 = -1415674057;
                                    var14 = sE.z(var14, 534945603);
                                    break;
                                 case -1901801165:
                                    if (!var0.air(var8, var16, var10)) {
                                       var14 = -1376555342 * (-455337489) / (4)
                                          - 1721638231;
                                    } else {
                                       var14 = Math.max(
                                             2123628493 - (850753747),
                                             -419889556
                                          )
                                          - (-1120291388);
                                    }
                                    break;
                                 case -1901801164:
                                 default:
                                    Integer var13 = x.i(var3, var9, (boolean)(0), var15);
                                    if (var13 != null) {
                                       var14 = -917537416;
                                       var14 = sE.H(var14, -768817747);
                                    } else {
                                       var14 = -1417040686 * -134000849
                                          + (1407369758)
                                          - 1917952627
                                          - -446520651;
                                    }

                                    BlockPos var42;
                                    label108:
                                    while (true) {
                                       switch (var14) {
                                          case 1832912257:
                                             var42 = null;
                                             var14 = 1711755864;
                                             var14 = sE.N(var14, -564467646);
                                             break label108;
                                          case 1832912258:
                                             bt.c(
                                                4,
                                                0,
                                                Float.intBitsToFloat(1065353216)
                                             );
                                          case 1832912260:
                                             if (var3
                                                <= var16 + 1
                                                   + Double.longBitsToDouble(Long.parseUnsignedLong("5hhihmiine8tr", 32) ^ 1785204138610992059L)) {
                                                var14 = Math.max(
                                                         1776591601 + (708478882) - 1835038496,
                                                         2000057530
                                                      )
                                                      * 1144246221
                                                   + (1161045652);
                                             } else {
                                                var14 = (-992418874)
                                                      * (-345401065)
                                                      / 16
                                                      / (4)
                                                   ^ 1823951538;
                                             }
                                             break;
                                          case 1832912259:
                                          default:
                                             if (var13 == -2147483648) {
                                                var14 = 731764517;
                                                var14 = sE.J(var14, 999714781);
                                             } else {
                                                var14 = 631235510;
                                                var14 = sE.I(var14, 1222726104);
                                             }
                                             break;
                                          case 1832912261:
                                             var42 = null;
                                             var14 = -484231532;
                                             var14 = sE.K(var14, -1608784942);
                                             break label108;
                                          case 1832912262:
                                             var42 = new BlockPos(var8, var16, var10);
                                             var14 = 1711755864;
                                             var14 = sE.M(var14, -1451403825);
                                             break label108;
                                          case 1832912263:
                                             var42 = new BlockPos(var8, var13, var10);
                                             var14 = -484231532;
                                             var14 = sE.L(var14, 1135535711);
                                             break label108;
                                       }
                                    }

                                    switch (var14) {
                                       case -655546946:
                                       default:
                                          return var42;
                                       case -655546945:
                                          SafeWalkBridge.inPreMove();
                                          ct.k(
                                             -8,
                                             1,
                                             1,
                                             0,
                                             100,
                                             0
                                          );
                                          return null;
                                       case -655546944:
                                          return var42;
                                    }
                                 case -1901801163:
                                    return null;
                                 case -1901801162:
                                    var15++;
                                    var14 = 1183113808;
                                    var14 = sE.O(var14, -1182860555);
                                    continue label117;
                              }
                           }
                        }
                     case 236025564:
                        throw null;
                     case 236025565:
                        Integer var11 = x.i(var3, var9, (boolean)(1), -1);
                        if (var11 != null) {
                           var14 = 1524658551
                                 * -1940931159
                                 / (6)
                                 / (9)
                              ^ 1422812913;
                        } else {
                           var14 = (-1863349444 - (-120993716) - 1220281508)
                                 * -280188451
                              ^ 1699313415;
                        }

                        int var10000;
                        label103:
                        while (true) {
                           switch (var14) {
                              case -1439693672:
                                 var10000 = var11;
                                 var14 = Math.max(-828826264 - (1385087781), 1820119935)
                                       * (-445264549)
                                    ^ 1508202062;
                                 break label103;
                              case -1439693671:
                                 ua.a();
                                 rp.A(-6);
                              case -1439693669:
                                 var10000 = var9;
                                 var14 = Math.max((-828826264) - (1385087781), 1820119935)
                                       * (-445264549)
                                    ^ 1508202062;
                                 break label103;
                              case -1439693670:
                              default:
                                 if (var11 != -2147483648) {
                                    var14 = (-588053531) + 1378016675
                                       ^ 1043651215
                                       ^ 1551398258
                                       ^ -412529939;
                                 } else {
                                    var14 = -1863349444;
                                    var14 = sE.E(var14, 818066177);
                                 }
                           }
                        }

                        switch (var14) {
                           case -932058466:
                              jI.a();
                              sk.s(
                                 0,
                                 -3,
                                 -1,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cvimmlb3fm8hg", 32) ^ -8100895275738258896L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9ljoe025hvhoo", 32) ^ 2679375698805638936L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6e9tmd1u9evdt", 32) ^ -2826089681268539971L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("pduif442f8rb", 32) ^ 5517985385728680811L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ek4d8brj8pv7v", 32) ^ 6188412488532163839L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6q4nfknoraktv", 32) ^ 3247921777291383743L)
                              );
                              return pa.m(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4iobjodvep6ad", 32) ^ -679634785270982323L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bmp8udepb6nd8", 32) ^ 330203595590032808L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2m4t39co08n1k", 32) ^ -7713642193432060876L)
                              );
                           case -932058465:
                           default:
                              int var12 = var10000;
                              return new BlockPos(var8, var12, var10);
                        }
                     case 236025566:
                     default:
                        if (var0.upward(var8, var9, var10)) {
                           var14 = -308682977;
                           var14 = sE.D(var14, -276023677);
                        } else {
                           var14 = -246687061;
                           var14 = sE.C(var14, -1214748506);
                        }
                  }
               }
         }
      }
   }

   public static BlockPos f(BlockView var0, double var1, double var3, double var5) {
      int var7 = -1322584181;
      var7 = sE.R(var7, -1834914711);

      BlockPos var10000;
      label20:
      while (true) {
         switch (var7) {
            case -1925011609:
               ct.z(
                  100,
                  -1,
                  1,
                  0,
                  1,
                  0,
                  -2,
                  -1,
                  -8
               );
            case -1925011608:
               var10000 = e(b(var0), var1, var3, var5);
               var7 = -828282806 + (-1550370050);
               break label20;
            case -1925011607:
            default:
               if (var0 == null) {
                  var7 = -151392016;
                  var7 = sE.P(var7, -1514775878);
               } else {
                  var7 = (1897774941 - 1247629736) / (15)
                     + -1968354621;
               }
               break;
            case -1925011606:
               var10000 = null;
               var7 = -884678674;
               var7 = sE.Q(var7, -977759272);
               break label20;
         }
      }

      switch (var7) {
         case 1916314439:
            mD.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("3bn2fg6b153er", 32) ^ 8500631714648985051L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5rh6ue6c9qmfi", 32) ^ 6756769920435706354L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bjtps3n6932jv", 32) ^ 8788559296520620671L),
               Double.longBitsToDouble(Long.parseUnsignedLong("30a68armotqq4", 32) ^ 8081929806994664260L)
            );
            fg.s(
               Double.longBitsToDouble(Long.parseUnsignedLong("dk76k0h3ripv7", 32) ^ 1888930208576792551L),
               Double.longBitsToDouble(Long.parseUnsignedLong("celbq8kq1ktsr", 32) ^ -525379343873312869L),
               Double.longBitsToDouble(Long.parseUnsignedLong("b4ta8qo4llopp", 32) ^ -5587479678566079687L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6dkneikv679qu", 32) ^ -2800413693506771106L),
               Double.longBitsToDouble(Long.parseUnsignedLong("67esi6la56kj9", 32) ^ 2574812369718039145L)
            );
            return null;
         case 1916314440:
         default:
            return var10000;
      }
   }

   public static boolean g(BlockView var0, BlockPos var1, double var2) {
      int var10 = 526301459;
      var10 = sE.x(var10, 809646945);

      while (true) {
         switch (var10) {
            case -1030168081:
               gt.h((boolean)(0), (boolean)((int)-523479751L ^ true), (boolean)((int)-2026858344L ^ true));
               O.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fot92n02ftvt8", 32) ^ -255259630123417688L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("73e612hjjgb13", 32) ^ -3582401210197988317L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dpr752oco1oeh", 32) ^ -2527393407781772847L),
                  Float.intBitsToFloat(1092616192),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6jthdm9k82b6m", 32) ^ -3024679855451984682L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7cnrd3mogcuje", 32) ^ -5296394662472942994L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ftivmmt43ito", 32) ^ 573751236654910392L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1lkmstgqrn2o6", 32) ^ 2675944035683371782L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ijodc4goe3o3", 32) ^ 2960568515868167939L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dbck86mtfd16u", 32) ^ -3048224233425042210L),
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("55d40bshsm73q", 32) ^ 1347843334601383034L)
               );
            case -1030168078:
               if (var1 == null) {
                  var10 = Math.max((-1164761788) - -572652842, 361043829)
                     - (1391211906);
               } else {
                  var10 = -1136814097 * 120894421 + (-1399760106);
               }
               break;
            case -1030168080:
            default:
               if (var0 != null) {
                  var10 = -1550661932 ^ 2115854731 ^ 521619117;
               } else {
                  var10 = Math.max((-1164761788) - -572652842, 361043829)
                     - (1391211906);
               }
               break;
            case -1030168079:
               y var4 = b(var0);
               int var5 = var1.getX();
               int var6 = var1.getY();
               int var7 = var1.getZ();
               if (!var4.upward(var5, var6, var7)) {
                  var10 = ((-1165336399) + (1985447920) + (810602662))
                        * (-502843009)
                        / (3)
                     ^ -83438736;
               } else {
                  var10 = 828582901;
                  var10 = sE.t(var10, 1817576889);
               }

               switch (var10) {
                  case -317177757:
                  default:
                     Boolean var11 = x.g(var6, (boolean)(0), 0, var2);
                     if (var11 != null) {
                        var10 = Math.max(499213738, 7124773) + 572217426;
                     } else {
                        var10 = 1312930593;
                        var10 = sE.u(var10, -2040235963);
                     }

                     int var10000;
                     switch (var10) {
                        case 1071431162:
                           var10000 = 0;
                           var10 = 1583514546;
                           var10 = sE.v(var10, 1985830480);
                           break;
                        case 1071431163:
                           fd.f(
                              (boolean)(0),
                              (boolean)((int)-1586530762L ^ true),
                              Long.parseUnsignedLong("40gtv0t1a4q7c", 32) ^ 4630754879770618091L,
                              Long.parseUnsignedLong("36j98bk3aeq9l", 32) ^ -3696655249149749558L,
                              Long.parseUnsignedLong("1d4bfgcsimhgo", 32) ^ -1626203549847995929L
                           );
                           return (boolean)((int)-2008077620L ^ true);
                        case 1071431164:
                        default:
                           var10000 = var11;
                           var10 = (1583514546) + 1027365619
                              ^ 165026972
                              ^ -837372377;
                     }

                     switch (var10) {
                        case 1549693982:
                        default:
                           return (boolean)var10000;
                        case 1549693983:
                           throw null;
                     }
                  case -317177756:
                     int var8 = 0;
                     var10 = (
                           Math.max(
                                 1897921125 / 14,
                                 67761463
                              )
                              ^ 1877313247
                        )
                        - 1024941765;

                     while (true) {
                        switch (var10) {
                           case 718911608:
                           default:
                              if (var8 < (384)) {
                                 var10 = -1180704569 / 3
                                    - -651096908
                                    - -324480453
                                    + (136902438);
                              } else {
                                 var10 = 1723401159
                                    - -1765172505
                                    - (-1564932136)
                                    + -39626892;
                              }
                              break;
                           case 718911609:
                              return (boolean)(1);
                           case 718911610:
                              if (var4.upward(var5, var6 + var8 + (1), var7)) {
                                 var10 = Math.max(Math.max(-1335607219, 637031104), 1949354664)
                                       - (287144856)
                                    ^ -155152181
                                    ^ -1089837152;
                              } else {
                                 var10 = 1723401159
                                    - (-1765172505)
                                    - -1564932136
                                    + (-39626892);
                              }
                              break;
                           case 718911611:
                              var8++;
                              var10 = (
                                    Math.max(
                                          1897921125 / 14,
                                          67761463
                                       )
                                       ^ 1877313247
                                 )
                                 - (1024941765);
                              break;
                           case 718911612:
                              Boolean var9 = x.g(var6, (boolean)(1), var8, var2);
                              if (var9 != null) {
                                 var10 = 967711981 * -1114550033 * (-991046977)
                                    + (1266350712);
                              } else {
                                 var10 = 1659121101;
                                 var10 = sE.w(var10, 254489952);
                              }

                              switch (var10) {
                                 case 1239667059:
                                    throw null;
                                 case 1239667060:
                                    return d(var6 + var8 + Double.longBitsToDouble(Long.parseUnsignedLong("cfivs6esevmao", 32) ^ -559576429601236648L), var6, var2);
                                 case 1239667061:
                                 default:
                                    return var9;
                              }
                        }
                     }
                  case -317177755:
                     throw null;
               }
            case -1030168077:
               return (boolean)((int)-609517552L ^ true);
         }
      }
   }

}
