package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;

public final class po {
   public static final int a = 60;
   public static final int b = 20;
   public static final int c = 2;
   public static final int d = 2400;
   private final Map<BlockPos, Integer> e = new HashMap<>();
   private final Map<BlockPos, Integer> f = new HashMap<>();
   private BlockPos g;
   private int h;
   private int i;
public static int a(List<sv> var0, int var1, boolean var2, Predicate<BlockPos> var3) {
      int var14 = 1445495621;
      var14 = lU.aq(var14, 1892830056);

      label167:
      while (true) {
         int var4;
         int var5;
         switch (var14) {
            case 1734569247:
            default:
               if (var0 == null) {
                  var14 = 1427993904;
                  var14 = lU.V(var14, -921814810);
               } else {
                  var14 = 1726343913;
                  var14 = lU.U(var14, 778703291);
               }
               continue;
            case 1734569248:
               var4 = var0.size();
               var5 = Math.max(0, var1);
               if (var5 >= var4) {
                  var14 = Math.max(985202153, 1596057998) + -258444467;
               } else {
                  var14 = -2053640882;
                  var14 = lU.W(var14, 1225895129);
               }
               break;
            case 1734569249:
               return -1;
            case 1734569250:
               break label167;
         }

         while (true) {
            switch (var14) {
               case 1337613527:
                  if (dM.a()) {
                     var14 = 1657042133 / (6) - -527891474 + 533548367;
                  } else {
                     var14 = 748347645;
                     var14 = lU.X(var14, 353804663);
                  }
                  break;
               case 1337613528:
                  byte[] var6 = new byte[var4];
                  byte[] var7 = new byte[var4];
                  boolean var8 = var2;
                  int var9 = var5;
                  var14 = (-760714512) * 1026181459 ^ 1273659630;

                  while (true) {
                     int var52;
                     switch (var14) {
                        case 1167301433:
                           var52 = -1;
                           var14 = 1433060905 - (1825159028);
                           break;
                        case 1167301434:
                           var52 = var9;
                           var14 = 1433060905 - 1825159028;
                           break;
                        case 1167301435:
                           var9 = dM.f(var1, var2, var6, var7);
                           if (var9 != -2147483648) {
                              var14 = (1709273070) / 13 ^ 1111873685;
                           } else {
                              var14 = -1722508725;
                              var14 = lU.ap(var14, 875567995);
                           }
                           continue;
                        case 1167301436:
                           break label167;
                        case 1167301437:
                           sv var10 = (sv)var0.get(var9);
                           boolean var11 = var3.test(var10.a());
                           if (var11) {
                              var14 = -1449623588;
                              var14 = lU.ab(var14, -954152565);
                           } else {
                              var14 = (
                                    Math.max(
                                          483516179 * (353660375),
                                          -99440161
                                       )
                                       ^ 2084722779
                                 )
                                 + -1730175760;
                           }

                           int var10002;
                           switch (var14) {
                              case 523275890:
                                 jA.g(
                                    Float.intBitsToFloat(1056964608),
                                    Float.intBitsToFloat(1073741824),
                                    Float.intBitsToFloat(1073741824)
                                 );
                                 return 31;
                              case 523275891:
                              default:
                                 var10002 = 1;
                                 var14 = ((-927189036) + (323415566) + 679425716)
                                       * (1289107581)
                                    - 1706383648;
                                 break;
                              case 523275892:
                                 var10002 = 0;
                                 var14 = -927189036;
                                 var14 = lU.ac(var14, -359312614);
                           }

                           switch (var14) {
                              case 1066839070:
                              default:
                                 var6[var9] = (byte)var10002;
                                 var8 |= var11;
                                 if (!var8) {
                                    var14 = -2052967629;
                                    var14 = lU.ae(var14, 188425577);
                                 } else {
                                    var14 = 2100886838;
                                    var14 = lU.ad(var14, 1871358713);
                                 }

                                 int var12;
                                 switch (var14) {
                                    case 192811813:
                                       gt.s(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("1rumrm6t0e1cv", 32) ^ -6765853933794032225L),
                                          Float.intBitsToFloat(-1090519040),
                                          Float.intBitsToFloat(-1082130432),
                                          Float.intBitsToFloat(-1082130432)
                                       );
                                    case 192811815:
                                    default:
                                       var12 = dM.f(var1, var2, var6, var7);
                                       if (var12 != Integer.MIN_VALUE) {
                                          var14 = Math.max(1283725433, -816273518)
                                                * (1958095771)
                                                / (8)
                                             - 470050231;
                                       } else {
                                          var14 = (Math.max(165387550, -704693292) ^ 2039871959)
                                                   / 14
                                                + 1862026231
                                             ^ -1396776030;
                                       }
                                       break;
                                    case 192811814:
                                       var12 = var3.test(var10.b());
                                       if (var12 != 0) {
                                          var14 = -1670865063;
                                          var14 = lU.ai(var14, -1078709631);
                                       } else {
                                          var14 = -1452925028;
                                          var14 = lU.ah(var14, -421938199);
                                       }

                                       label139:
                                       while (true) {
                                          switch (var14) {
                                             case -903557822:
                                                oy.f(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("ffq8baetihgci", 32) ^ -582922222517567086L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("65kurif10n6u", 32) ^ -4835002479553782562L),
                                                   Float.intBitsToFloat(-1082130432),
                                                   (boolean)(1),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("394utob6b28ba", 32) ^ -8402628651015659158L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("didh1ri94v8p2", 32) ^ 1808795431573889826L),
                                                   Float.intBitsToFloat(1065353216),
                                                   (boolean)((int)-586507920L ^ true)
                                                );
                                                oi.a();
                                                var14 = -660940135;
                                                var14 = lU.T(var14, 1457882491);
                                                break;
                                             case -903557821:
                                                var10002 = 0;
                                                var14 = 465053128;
                                                var14 = lU.aj(var14, -504707303);
                                                break label139;
                                             case -903557820:
                                             default:
                                                var10002 = 1;
                                                var14 = (465053128) + (1591360883) - -1547515557;
                                                break label139;
                                          }
                                       }

                                       label145:
                                       while (true) {
                                          switch (var14) {
                                             case -691037729:
                                                GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
                                                bi.H(2);
                                                var14 = 984987056 + 1576674868 - (848992635);
                                                break;
                                             case -691037728:
                                             default:
                                                var7[var9] = (byte)var10002;
                                                if (var12 == 0) {
                                                   var14 = -1215911491
                                                      - (-2112865788)
                                                      + (350175719)
                                                      + -1855353548;
                                                } else {
                                                   var14 = -167427210;
                                                   var14 = lU.ak(var14, 1377435856);
                                                }
                                                break label145;
                                          }
                                       }
                                 }

                                 switch (var14) {
                                    case -608223536:
                                       var9++;
                                       var14 = (-760714512) * 1026181459 ^ 1273659630;
                                       continue;
                                    case -608223534:
                                    default:
                                       var52 = var12;
                                       var14 = -198985849;
                                       var14 = lU.af(var14, 1246746179);
                                       break;
                                    case -608223533:
                                       nQ.x(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("44q9iqgmhpls7", 32) ^ 9050320813049042823L),
                                          -1,
                                          10,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("60rg76uvkg77", 32) ^ -4835898181563039513L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("4d2onc4brf49o", 32) ^ 8753616006501863736L)
                                       );
                                    case -608223535:
                                       var52 = -1;
                                       var14 = -198985849;
                                       var14 = lU.ag(var14, 1200947617);
                                       break;
                                    case -608223532:
                                       int var13 = dM.f(var1, var2, var6, var7);
                                       if (var13 != (-2147483648)) {
                                          var14 = 1140795513;
                                          var14 = lU.am(var14, -1155084306);
                                       } else {
                                          var14 = -1807086425;
                                          var14 = lU.al(var14, 1205336488);
                                       }

                                       switch (var14) {
                                          case -671195794:
                                             throw null;
                                          case -671195793:
                                          default:
                                             var52 = var13;
                                             var14 = -790699897;
                                             var14 = lU.an(var14, -277943050);
                                             break;
                                          case -671195792:
                                             var52 = var9;
                                             var14 = -790699897;
                                             var14 = lU.ao(var14, -620449461);
                                       }

                                       switch (var14) {
                                          case -1902242741:
                                             hF.c();
                                          case -1902242742:
                                          default:
                                             return var52;
                                       }
                                 }

                                 switch (var14) {
                                    case 408653158:
                                    default:
                                       return var52;
                                    case 408653159:
                                       throw null;
                                 }
                              case 1066839071:
                                 nu.s(
                                    100,
                                    6,
                                    1,
                                    0,
                                    -1,
                                    -3,
                                    -8
                                 );
                                 return 1;
                           }
                        case 1167301438:
                        default:
                           if (var9 < var4) {
                              var14 = 80430401;
                              var14 = lU.aa(var14, -1152009088);
                           } else {
                              var14 = (
                                       Math.max((-1914515828) - (644254939), 343827922)
                                          + (-385005027)
                                    )
                                    * -652273177
                                 ^ -484057127;
                           }
                           continue;
                     }

                     switch (var14) {
                        case -392098124:
                           throw null;
                        case -392098123:
                        default:
                           return var52;
                     }
                  }
               case 1337613529:
                  if (var4 <= 4096) {
                     var14 = -1930829860;
                     var14 = lU.Z(var14, 1043821818);
                  } else {
                     var14 = 748347645;
                     var14 = lU.Y(var14, -601657559);
                  }
                  break;
               case 1337613530:
                  return b(var0, var1, var2, var3);
               case 1337613531:
               default:
                  return -1;
               case 1337613532:
                  break label167;
            }
         }
      }

      bX.F(Long.parseUnsignedLong("4cjihgn2284m3", 32) ^ 5066076265801585345L, 16, 0);
      return tk.a(10);
   }

   private static int b(List<sv> var0, int var1, boolean var2, Predicate<BlockPos> var3) {
      int var7 = 814365351 / (14) + (1919221045);

      while (true) {
         switch (var7) {
            case 1977389998:
            default:
               if (var0 == null) {
                  var7 = (280405062) - 651882613 + (-60849770) - (1885249975);
               } else {
                  var7 = Math.max(
                           -1153370716 / 15 / (10), -1936486712
                        )
                        * (1570363699)
                     + (-1332731355);
               }
               break;
            case 1977390000:
               return -1;
            case 1977390001:
               t.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1saj6559uufeo", 32) ^ 6785348116274953688L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9toasamvdpdls", 32) ^ -6998210822612928836L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d2nr5kkij3l1e", 32) ^ -1247666811790306258L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c6sobfg4fo0iu", 32) ^ 247429131883250270L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("12nif5mmtm0ro", 32) ^ 5871092121839797112L),
                  (boolean)((int)-989400531L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4umdbns72pqvq", 32) ^ -1105163396477817862L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ec078q7j8ogqg", 32) ^ 6476432252372534096L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("87qgkto1tsmt9", 32) ^ -4341447028285482071L),
                  (boolean)(0),
                  (boolean)(0)
               );
            case 1977389999:
               boolean var4 = var2;
               int var5 = Math.max(0, var1);
               var7 = Math.max(1216442999, -827967562)
                  - 1943430874
                  + -1720258104
                  - -1312194253
                  - -1612084090;

               label44:
               while (true) {
                  sv var6;
                  switch (var7) {
                     case 477032362:
                        return -1;
                     case 477032363:
                        var6 = (sv)var0.get(var5);
                        var4 |= var3.test(var6.a());
                        if (!var4) {
                           var7 = 1855399437;
                           var7 = lU.au(var7, 419517417);
                        } else {
                           var7 = -224055286;
                           var7 = lU.at(var7, 1164367785);
                        }
                        break;
                     case 477032364:
                     default:
                        if (var5 < var0.size()) {
                           var7 = (-952829140) * -1710798753 ^ 904887039;
                        } else {
                           var7 = -1522612038;
                           var7 = lU.as(var7, 281232931);
                        }
                        continue;
                     case 477032365:
                        throw null;
                  }

                  while (true) {
                     switch (var7) {
                        case -1762698605:
                           var5++;
                           var7 = Math.max(1216442999, -827967562)
                              - (1943430874)
                              + -1720258104
                              - -1312194253
                              - -1612084090;
                           continue label44;
                        case -1762698604:
                           return var5;
                        case -1762698603:
                           if (!var3.test(var6.b())) {
                              var7 = 1671858169;
                              var7 = lU.aw(var7, -760147177);
                           } else {
                              var7 = 379092252;
                              var7 = lU.av(var7, 1016448487);
                           }
                           break;
                        case -1762698602:
                        default:
                           return -1;
                        case -1762698601:
                           ei.h((boolean)((int)-346900078L ^ true), (boolean)((int)-102194185L ^ true), (boolean)(1));
                           var7 = -421524951;
                           var7 = lU.ar(var7, -1452463657);
                     }
                  }
               }
         }
      }
   }

   public boolean c(List<sv> var1, int var2, boolean var3, Predicate<BlockPos> var4) {
      int var15 = 114032797;
      var15 = lU.A(var15, 77529369);
      int var5;
      switch (var15) {
         case 587634924:
            uJ.r(
               Double.longBitsToDouble(Long.parseUnsignedLong("da4946f3ot41i", 32) ^ -1521895394264575950L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dai6jnquninre", 32) ^ -3077977529131638930L),
               100.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("28a8fjglthu75", 32) ^ 2605631022835497189L)
            );
         case 587634923:
         default:
            var5 = a(var1, var2, var3, var4);
            if (var5 >= 0) {
               var15 = -1959624220 + 746028078 ^ 1806819329 ^ 208670349;
            } else {
               var15 = -1794719580;
               var15 = lU.e(var15, 175259893);
            }
      }

      BlockPos var10000;
      label197:
      while (true) {
         switch (var15) {
            case -798486371:
               var10000 = null;
               var15 = (197778150) * (1679361465)
                  - (1548502957)
                  + (1846724511)
                  + (-1516670414);
               break label197;
            case -798486370:
            default:
               var10000 = ((sv)var1.get(var5)).b();
               var15 = 197778150;
               var15 = lU.f(var15, -1281154789);
               break label197;
            case -798486369:
               ua.l(Float.intBitsToFloat(0));
               uL.u(
                  -1,
                  100,
                  -3,
                  1,
                  Float.intBitsToFloat(-1069547520),
                  Float.intBitsToFloat(1073741824)
               );
               var15 = -972067720 / 9 + 737894233;
         }
      }

      while (true) {
         switch (var15) {
            case 1710989401:
               as.L(0, Float.intBitsToFloat(0));
               var15 = (-1623407792) * -489378999 - (1162381165);
               break;
            case 1710989402:
            default:
               BlockPos var6 = var10000;
               if (dM.a()) {
                  var15 = 1119515999;
                  var15 = lU.h(var15, 187742566);
               } else {
                  var15 = 915910754;
                  var15 = lU.g(var15, -543722153);
               }

               while (true) {
                  label175:
                  while (true) {
                     long var50;
                     switch (var15) {
                        case 1277668827:
                        default:
                           if (var6 != null) {
                              var15 = -466567245;
                              var15 = lU.j(var15, -19847880);
                           } else {
                              var15 = -1696305210;
                              var15 = lU.i(var15, -174949741);
                           }
                           continue;
                        case 1277668828:
                           var50 = var6.asLong();
                           var15 = (
                                    Math.max(-1885050309 - (256900034), -1527188423)
                                       ^ 1876552195
                                 )
                                 - (-52144432)
                              ^ 870398827;
                           break;
                        case 1277668829:
                           this.g = null;
                           this.h = 0;
                           return (boolean)((int)180770616L ^ true);
                        case 1277668830:
                           if (!var6.equals(this.g)) {
                              var15 = (
                                    ((1979990312) + (-695516028) + -1881893257)
                                          * (1408500995)
                                       ^ -1796743608
                                 )
                                 + (724881604);
                           } else {
                              var15 = 1950618559;
                              var15 = lU.w(var15, 892231560);
                           }
                           continue;
                        case 1277668831:
                           if (var5 < 0) {
                              var15 = -253832291;
                              var15 = lU.v(var15, 719772409);
                           } else {
                              var15 = Math.max(Math.max(-2082914470, 649103147), 1771114110)
                                 - 493445280;
                           }
                           continue;
                        case 1277668832:
                           if ((this.h += 1) > this.i) {
                              var15 = 1605304227;
                              var15 = lU.z(var15, -1947505249);
                           } else {
                              var15 = 750841559;
                              var15 = lU.y(var15, 1412205934);
                           }
                           continue;
                        case 1277668833:
                           var51 = 1;
                           var15 = Math.max(230233051, 1560319747) * (952754627)
                              + (-1875257762);
                           break label175;
                        case 1277668834:
                           var51 = 0;
                           var15 = Math.max(230233051, 1560319747) * (952754627) + (-1875257762);
                           break label175;
                        case 1277668835:
                           var50 = Long.parseUnsignedLong("9trf8di8nlf3p", 32) ^ -6994679093241660295L;
                           var15 = (
                                    Math.max(-1885050309 - 256900034, -1527188423)
                                       ^ 1876552195
                                 )
                                 - -52144432
                              ^ 870398827;
                           break;
                        case 1277668836:
                           return (boolean)((int)1825737548L ^ true);
                        case 1277668837:
                           this.g = var6.toImmutable();
                           this.h = 0;
                           this.i = 60
                              + (20) * (var5 - Math.max(0, var2));
                           var15 = 1950618559;
                           var15 = lU.x(var15, 499160814);
                           continue;
                     }

                     switch (var15) {
                        case -35783680:
                           throw null;
                        case -35783679:
                        default:
                           long var7 = var50;
                           if (this.g != null) {
                              var15 = 520475303
                                 - (-70187903)
                                 + 1441032768
                                 + 444493346
                                 + -621870667;
                           } else {
                              var15 = Math.max(
                                    -749398910 - -1593296398,
                                    -1127638085
                                 )
                                 - -1010421166;
                           }

                           int var52;
                           switch (var15) {
                              case 1854318652:
                                 return (boolean)((int)1825737548L ^ true);
                              case 1854318653:
                              default:
                                 var52 = 1;
                                 var15 = 1485282010;
                                 var15 = lU.k(var15, -977084022);
                                 break;
                              case 1854318654:
                                 var52 = 0;
                                 var15 = 1485282010;
                                 var15 = lU.l(var15, -1591693818);
                           }

                           switch (var15) {
                              case -436745355:
                              default:
                                 int var9 = var52;
                                 if (var9 != 0) {
                                    var15 = Math.max(
                                          Math.max(1879992394 ^ -881718858, 428312668) / (10),
                                          39158879
                                       )
                                       ^ 392436924;
                                 } else {
                                    var15 = 1053310751 * (1692483665)
                                       - 797190010
                                       + (-1039466550);
                                 }

                                 long var53;
                                 switch (var15) {
                                    case 367628574:
                                    default:
                                       var53 = this.g.asLong();
                                       var15 = 951161191;
                                       var15 = lU.m(var15, 26045695);
                                       break;
                                    case 367628575:
                                       var53 = Long.parseUnsignedLong("4vgupjc1a6d8q", 32) ^ 5747676809242293530L;
                                       var15 = Math.max(
                                             (951161191) / 11 * -489013963, -406097069
                                          )
                                          - (561654217)
                                          - (-756266379);
                                       break;
                                    case 367628576:
                                       return (boolean)((int)1825737548L ^ true);
                                 }

                                 switch (var15) {
                                    case -211484908:
                                       ja.g(Double.longBitsToDouble(Long.parseUnsignedLong("7945rt0a1h92c", 32) ^ 3803777965735060556L));
                                    case -211484907:
                                 }

                                 long var10 = var53;
                                 int[] var12 = dM.g(var5, var2, var7, (boolean)var9, var10, this.h, this.i);
                                 if (var12 == null) {
                                    var15 = (
                                          13890155 / 13
                                             ^ -43047952
                                       )
                                       + (1319649174);
                                    break;
                                 } else {
                                    var15 = 1579749300;
                                    var15 = lU.n(var15, 1182386679);

                                    label141:
                                    while (true) {
                                       switch (var15) {
                                          case -782588347:
                                             this.g = null;
                                             var15 = 1976285478;
                                             var15 = lU.o(var15, -1438878785);
                                             break;
                                          case -782588346:
                                             this.g = var6.toImmutable();
                                             var15 = 1976285478;
                                             var15 = lU.r(var15, -2114307436);
                                             break;
                                          case -782588344:
                                             var54 = 0;
                                             var15 = 321457206;
                                             var15 = lU.u(var15, 735848271);
                                             break label141;
                                          case -782588343:
                                             if (!var6.equals(this.g)) {
                                                var15 = 2016823092;
                                                var15 = lU.q(var15, 509206487);
                                             } else {
                                                var15 = -601065607;
                                                var15 = lU.p(var15, -868022558);
                                             }
                                             break;
                                          case -782588342:
                                             qY.f();
                                             HudDraw.background();
                                          case -782588345:
                                             long var13 = (var12[1] & (Long.parseUnsignedLong("6ekv1f93i0fvq", 32) ^ 7445542526177492997L))
                                                   << (32)
                                                | var12[2] & (Long.parseUnsignedLong("a086sv078rqk3", 32) ^ -6908278866625555076L);
                                             this.g = BlockPos.fromLong(var13);
                                             var15 = (1976285478) * (-1364287283) ^ -2097830621;
                                             break;
                                          case -782588341:
                                             if (var6 != null) {
                                                var15 = -772521382 - -854024639 + (-864091600);
                                             } else {
                                                var15 = Math.max(
                                                         -601065607 / 13 / 10, -1058849439
                                                      )
                                                      * -407445243
                                                   ^ -1108761375;
                                             }
                                             break;
                                          case -782588340:
                                          default:
                                             if (var12[0] == 0) {
                                                var15 = (
                                                      (-1078927209) / 10 + 1012489038
                                                         ^ -348822201
                                                   )
                                                   + (-226740180);
                                             } else {
                                                var15 = (-1761945954 * (-1258657035) ^ 330163126)
                                                   + -1228573749;
                                             }
                                             break;
                                          case -782588339:
                                             this.h = var12[3];
                                             this.i = var12[4];
                                             if (var12[5] != 0) {
                                                var15 = (1200383812) * (-226937049) - 1448915213;
                                             } else {
                                                var15 = Math.max(
                                                         -1369672588 / 10,
                                                         -1921008089
                                                      )
                                                      / 11
                                                   - (770136776);
                                             }
                                             break;
                                          case -782588338:
                                             if (this.g == null) {
                                                var15 = -1160368373;
                                                var15 = lU.s(var15, -1912224705);
                                             } else {
                                                var15 = (1976285478) * (-1364287283) ^ -2097830621;
                                             }
                                             break;
                                          case -782588337:
                                             var54 = 1;
                                             var15 = 321457206;
                                             var15 = lU.t(var15, 1739085172);
                                             break label141;
                                       }
                                    }

                                    switch (var15) {
                                       case 1601337084:
                                          break;
                                       case 1601337085:
                                       default:
                                          return (boolean)var54;
                                    }
                                 }
                              case -436745354:
                                 return (boolean)(0);
                           }
                     }
                  }

                  while (true) {
                     switch (var15) {
                        case 633438375:
                        default:
                           return (boolean)var51;
                        case 633438376:
                           CrystalAuraPlusPlusContract.provider();
                           var15 = (
                                 Math.max(1649199540, -2060866529)
                                    ^ -134552894
                                    ^ 1520780974
                              )
                              + (-1288432200);
                     }
                  }
               }
         }
      }
   }

   public vb d(List<sv> var1, int var2, boolean var3, Predicate<BlockPos> var4, int var5) {
      int var31 = 1549664372;
      var31 = lU.S(var31, -1431185342);
      int var6;
      switch (var31) {
         case 26736449:
            as.A(
               (boolean)((int)-2099411843L ^ true),
               (boolean)(1),
               (boolean)(1),
               (boolean)((int)770252528L ^ true)
            );
            qY.k();
         case 26736448:
         default:
            var6 = a(var1, var2, var3, var4);
            this.g = null;
            this.h = 0;
            if (var6 < 0) {
               var31 = Math.max(
                     Math.max((2119868781) - 457688855, 1869801896)
                        * (-1581817005),
                     1268938855
                  )
                  + (-1085831702);
            } else {
               var31 = ((-1040251246) / 15 + (-1635426305)) * (2040974067)
                  ^ 1951709606;
            }
      }

      while (true) {
         switch (var31) {
            case 183107152:
               nQ.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ccksghdqvdh7e", 32) ^ -8767505120906263314L),
                  2,
                  -7
               );
               fI.d(-5, 127);
               var31 = 589544324;
               var31 = lU.B(var31, 1284799475);
               break;
            case 183107153:
            default:
               return null;
            case 183107154:
               BlockPos var7 = ((sv)var1.get(var6)).b().toImmutable();
               if (dM.a()) {
                  var31 = 360837875;
                  var31 = lU.C(var31, -271538174);
               } else {
                  var31 = -35356975
                     - (-569658856)
                     + 1040867194
                     + (1711232533);
               }

               label129:
               while (true) {
                  long[] var9;
                  int[] var10;
                  ArrayList var11;
                  int var12;
                  Iterator var13;
                  switch (var31) {
                     case -1008565688:
                        int var32 = this.e.merge(var7, 1, Integer::sum);
                        if (var32 < 2) {
                           var31 = -470639394 * (-1195672747) / 14
                              ^ -1777506225;
                        } else {
                           var31 = (1526748026) * 1239830689
                              + (-1750973552)
                              + (-624459086);
                        }

                        switch (var31) {
                           case -1857001988:
                              this.e.remove(var7);
                              this.f.put(var7, var5 + 2400);
                              return new vb(var7, var32, (boolean)((int)319827662L ^ true));
                           case -1857001987:
                              bX.r(Long.parseUnsignedLong("3q4k1qb209ksj", 32) ^ 4400722528126161911L, Long.parseUnsignedLong("dcjpl6p72hae8", 32) ^ 3004123919077037624L);
                              return null;
                           case -1857001986:
                           default:
                              return new vb(var7, var32, (boolean)((int)-206654748L ^ true));
                        }
                     case -1008565687:
                        if (this.f.size() <= 4096) {
                           var31 = 689422981;
                           var31 = lU.F(var31, 784795049);
                        } else {
                           var31 = -35356975;
                           var31 = lU.E(var31, 1272450923);
                        }
                        continue;
                     case -1008565685:
                     default:
                        if (this.e.size() <= (4096)) {
                           var31 = Math.max((-1097117091) / 13, 427760288)
                                 * -898283897
                              + 628340713;
                        } else {
                           var31 = -35356975;
                           var31 = lU.D(var31, -1746925405);
                        }
                        continue;
                     case -1008565684:
                        dq.c(0);
                     case -1008565686:
                        int var8 = this.e.size();
                        var9 = new long[var8];
                        var10 = new int[var8];
                        var11 = new ArrayList(var8);
                        var12 = 0;
                        var13 = this.e.entrySet().iterator();
                        var31 = (
                                 9450356
                                    - 1121663303
                                    + 184709748
                                    + 1960339272
                              )
                              * (-1766557441)
                           - 1088518508;
                  }

                  while (true) {
                     switch (var31) {
                        case 42718120:
                           int var33 = this.f.size();
                           long[] var34 = new long[var33];
                           int[] var35 = new int[var33];
                           ArrayList var16 = new ArrayList(var33);
                           int var17 = 0;
                           Iterator var18 = this.f.entrySet().iterator();
                           var31 = -1377437490;
                           var31 = lU.G(var31, -490177431);

                           while (true) {
                              switch (var31) {
                                 case 1090017247:
                                 default:
                                    if (var18.hasNext()) {
                                       var31 = Math.max((-823273445) / 8, 479727516)
                                             + (-811663211)
                                             + (-2121885276)
                                          ^ 759561781;
                                    } else {
                                       var31 = -1322404977;
                                       var31 = lU.H(var31, 206934039);
                                    }
                                    break;
                                 case 1090017248:
                                    Entry var19 = (Entry)var18.next();
                                    BlockPos var37 = (BlockPos)var19.getKey();
                                    var16.add(var37);
                                    var34[var17] = var37.asLong();
                                    var35[var17] = (Integer)var19.getValue();
                                    var17++;
                                    var31 = Math.max(
                                          (-1377437490) + 2064071376 - -716535267, 1736609818
                                       )
                                       + (1806804896)
                                       - (-1841569829);
                                    break;
                                 case 1090017249:
                                    sk.k(
                                       Float.intBitsToFloat(1077936128),
                                       Float.intBitsToFloat(-1082130432),
                                       Float.intBitsToFloat(-1082130432),
                                       Float.intBitsToFloat(1065353216)
                                    );
                                    eD.b(2);
                                    return null;
                                 case 1090017250:
                                    long var36 = var7.asLong();
                                    long[] var20 = dM.h(var36, var5, var9, var10, var34, var35);
                                    if (var20 != null) {
                                       var31 = -17542338;
                                       var31 = lU.J(var31, -585000741);
                                       switch (var31) {
                                          case 471522826:
                                          default:
                                             int var21 = (int)var20[0];
                                             if (var20[1] != (Long.parseUnsignedLong("29e909p14eaov", 32) ^ 2646181776548375327L)) {
                                                var31 = (1714387001) * 1732193569 / (13)
                                                      + (938550962)
                                                   ^ -1383668355;
                                             } else {
                                                var31 = Math.max(
                                                      -2043218893 / 10 * 132346807,
                                                      410547527
                                                   )
                                                   + 1792510910;
                                             }

                                             int var10000;
                                             switch (var31) {
                                                case -1792997531:
                                                   throw null;
                                                case -1792997530:
                                                default:
                                                   var10000 = 1;
                                                   var31 = -535693337 / (3)
                                                      - (-792910440);
                                                   break;
                                                case -1792997529:
                                                   var10000 = 0;
                                                   var31 = -535693337;
                                                   var31 = lU.K(var31, -283694593);
                                             }

                                             switch (var31) {
                                                case 614345995:
                                                default:
                                                   int var22 = var10000;
                                                   int var23 = (int)var20[2];
                                                   int var24 = (int)var20[3];
                                                   this.e.clear();
                                                   int var25 = 4;
                                                   int var26 = 0;
                                                   var31 = 1674480782;
                                                   var31 = lU.L(var31, 1133263288);

                                                   while (true) {
                                                      switch (var31) {
                                                         case -779472948:
                                                            long var38 = var20[var25 + var26];
                                                            int var39 = (int)var20[var25 + var24 + var26];
                                                            BlockPos var40 = e(var38, var36, var7, var34, var16);
                                                            this.f.put(var40, var39);
                                                            var26++;
                                                            var31 = 1574110911;
                                                            var31 = lU.R(var31, 85653811);
                                                            break;
                                                         case -779472947:
                                                            return new vb(var7, var21, (boolean)var22);
                                                         case -779472946:
                                                            bp.k(
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("6fnq37i1brahv", 32) ^ -2864496910813779393L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("nq79ukjdk6mh", 32) ^ 5454397862850468561L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("69go0e5r62vqo", 32) ^ 7260647511568777048L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("rlq07nptlpsg", 32) ^ -3603090542044715120L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("9ir1hke40fe7c", 32) ^ -2779792291562800916L),
                                                               Double.longBitsToDouble(Long.parseUnsignedLong("1nt1f8j8gd7kg", 32) ^ 2014286905952607888L)
                                                            );
                                                            fO.a();
                                                         case -779472942:
                                                         default:
                                                            if (var26 < var23) {
                                                               var31 = (
                                                                     (1323097554) * -330838361
                                                                           + (1800703435)
                                                                        ^ 355130359
                                                                  )
                                                                  + -899240182
                                                                  - (-1729534601);
                                                            } else {
                                                               var31 = 259769289;
                                                               var31 = lU.M(var31, 880329626);
                                                            }
                                                            break;
                                                         case -779472945:
                                                            if (var26 < var24) {
                                                               var31 = 1765109530;
                                                               var31 = lU.Q(var31, -1433245024);
                                                            } else {
                                                               var31 = -1512208505;
                                                               var31 = lU.P(var31, 724804185);
                                                            }
                                                            break;
                                                         case -779472944:
                                                            var25 += var23 * 2;
                                                            this.f.clear();
                                                            var26 = 0;
                                                            var31 = 1574110911;
                                                            var31 = lU.O(var31, -1404481916);
                                                            break;
                                                         case -779472943:
                                                            long var27 = var20[var25 + var26];
                                                            int var29 = (int)var20[var25 + var23 + var26];
                                                            BlockPos var30 = e(var27, var36, var7, var9, var11);
                                                            this.e.put(var30, var29);
                                                            var26++;
                                                            var31 = 1674480782;
                                                            var31 = lU.N(var31, -1011585320);
                                                      }
                                                   }
                                                case 614345996:
                                                   throw null;
                                             }
                                          case 471522827:
                                             uK.b(0);
                                             return null;
                                       }
                                    }

                                    var31 = -35356975;
                                    var31 = lU.I(var31, -184083694);
                                    continue label129;
                              }
                           }
                        case 42718121:
                           Entry var14 = (Entry)var13.next();
                           BlockPos var15 = (BlockPos)var14.getKey();
                           var11.add(var15);
                           var9[var12] = var15.asLong();
                           var10[var12] = (Integer)var14.getValue();
                           var12++;
                           var31 = (
                                    (9450356)
                                       - (1121663303)
                                       + 184709748
                                       + 1960339272
                                 )
                                 * -1766557441
                              - (1088518508);
                           break;
                        case 42718122:
                           nq.e(
                              0,
                              1,
                              -1,
                              10,
                              -12073,
                              256
                           );
                           return null;
                        case 42718123:
                        default:
                           if (var13.hasNext()) {
                              var31 = (62877206) / (2)
                                 + 387900147
                                 - (376620629);
                           } else {
                              var31 = (-754648747) - -1497542412 + 751857491 ^ 1536410652;
                           }
                     }
                  }
               }
         }
      }
   }

   private static BlockPos e(long var0, long var2, BlockPos var4, long[] var5, List<BlockPos> var6) {
      int var8 = 1528812781 / (6) * (-1491504837)
            + -62926773
            - 655606956
         ^ -1621402930;

      while (true) {
         switch (var8) {
            case 1405766856:
               return var4;
            case 1405766857:
               oY.r(0, (boolean)((int)722200754L ^ true));
            case 1405766859:
            default:
               if (var0 == var2) {
                  var8 = ((2092200254) * 455704713 + (402351673)) / 7
                     + 1573304944;
               } else {
                  var8 = -345732092;
                  var8 = lU.a(var8, -683959435);
               }
               break;
            case 1405766858:
               int var7 = 0;
               var8 = -317343953 / (6) * (-1712876501) - (539287948);

               while (true) {
                  switch (var8) {
                     case -2137363270:
                        return BlockPos.fromLong(var0);
                     case -2137363268:
                        return (BlockPos)var6.get(var7);
                     case -2137363267:
                        as.O(
                           64,
                           (boolean)(0),
                           (boolean)((int)2079362364L ^ true),
                           (boolean)((int)1143113120L ^ true),
                           (boolean)((int)623194740L ^ true),
                           0
                        );
                        FullbrightBridge.block(1);
                     case -2137363269:
                        if (var5[var7] == var0) {
                           var8 = -1687155682;
                           var8 = lU.c(var8, 1049069781);
                        } else {
                           var8 = Math.max((1513437756) * (-920085155), 1790418152)
                                 * (1783605001)
                                 * (1306183127)
                              - (-904249127);
                        }
                        break;
                     case -2137363266:
                     default:
                        if (var7 < var5.length) {
                           var8 = Math.max(940830622, -1545486414) / (11)
                              + (2072073971);
                        } else {
                           var8 = 1978252609;
                           var8 = lU.b(var8, -2127179348);
                        }
                        break;
                     case -2137363265:
                        var7++;
                        var8 = -317343953;
                        var8 = lU.d(var8, -1352268725);
                  }
               }
         }
      }
   }

   public void f() {
      this.e.clear();
      this.g = null;
      this.h = 0;
   }

   public Set<BlockPos> g(int var1) {
      int var14 = -502799786;
      var14 = lU.aL(var14, -1757099834);

      label82:
      while (true) {
         switch (var14) {
            case -1028269262:
               mK.c(Double.longBitsToDouble(Long.parseUnsignedLong("70mvt4b160o54", 32) ^ -3482411561109135196L));
               var14 = -432015890;
               var14 = lU.ax(var14, -4794759);
               break;
            case -1028269261:
               int var2 = this.f.size();
               long[] var3 = new long[var2];
               int[] var4 = new int[var2];
               ArrayList var5 = new ArrayList(var2);
               int var6 = 0;
               Iterator var7 = this.f.entrySet().iterator();
               var14 = Math.max(-2073901810, -1432459564) + (-1622678878);

               while (true) {
                  switch (var14) {
                     case 1239828854:
                     default:
                        if (var7.hasNext()) {
                           var14 = -1530967446
                              - (2036569056)
                              + -1994502185
                              - 1788067049;
                        } else {
                           var14 = -535729111;
                           var14 = lU.aB(var14, 269277549);
                        }
                        break;
                     case 1239828855:
                        eM.f(8, -1);
                        return null;
                     case 1239828856:
                        Entry var16 = (Entry)var7.next();
                        BlockPos var17 = (BlockPos)var16.getKey();
                        var5.add(var17);
                        var3[var6] = var17.asLong();
                        var4[var6] = (Integer)var16.getValue();
                        var6++;
                        var14 = -2073901810;
                        var14 = lU.aC(var14, -1236293358);
                        break;
                     case 1239828857:
                        int[] var15 = dM.j(var3, var4, var1);
                        if (var15 != null) {
                           var14 = -774373928;
                           var14 = lU.aD(var14, -500702954);
                           switch (var14) {
                              case -249263404:
                              default:
                                 boolean[] var8 = new boolean[var2];
                                 ArrayList var9 = new ArrayList(var15.length);
                                 int[] var10 = var15;
                                 int var11 = var10.length;
                                 int var12 = 0;
                                 var14 = -1030327059;
                                 var14 = lU.aE(var14, 936181352);

                                 while (true) {
                                    switch (var14) {
                                       case 2027127990:
                                       default:
                                          if (var12 < var11) {
                                             var14 = 624219214;
                                             var14 = lU.aG(var14, -415457239);
                                          } else {
                                             var14 = 54799472;
                                             var14 = lU.aF(var14, 181657946);
                                          }
                                          break;
                                       case 2027127991:
                                          throw null;
                                       case 2027127992:
                                          int var18 = 0;
                                          var14 = -1023993332;
                                          var14 = lU.aI(var14, -1957612001);

                                          while (true) {
                                             switch (var14) {
                                                case -2099622436:
                                                   br.h(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("dd5j73ie518l6", 32) ^ -1628500842668580186L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("1uk05fs796g77", 32) ^ -2344680512736247577L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("c59jtoi26eg1c", 32) ^ -9042526818818113492L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("rhkmsreqm6hf", 32) ^ -5605126767910381009L),
                                                      (boolean)(0),
                                                      (boolean)(0),
                                                      2,
                                                      256
                                                   );
                                                   CrystalAuraPlusPlusContract.dtapEnabledForMelee();
                                                case -2099622433:
                                                   if (!var8[var18]) {
                                                      var14 = Math.max(264135905, 260310261)
                                                            / (8)
                                                         ^ -2094169732;
                                                   } else {
                                                      var14 = 1665343257;
                                                      var14 = lU.aJ(var14, -1242209803);
                                                   }
                                                   break;
                                                case -2099622435:
                                                   var18++;
                                                   var14 = -1023993332;
                                                   var14 = lU.aK(var14, -503627630);
                                                   break;
                                                case -2099622434:
                                                   return Set.copyOf(var9);
                                                case -2099622432:
                                                   this.f.remove(var5.get(var18));
                                                   var14 = (1665343257 + -261269687)
                                                         / (2)
                                                         * (826469781)
                                                      ^ -563704367
                                                      ^ 1911820425;
                                                   break;
                                                case -2099622431:
                                                default:
                                                   if (var18 < var2) {
                                                      var14 = (
                                                               Math.max(1124651033, 1508667417)
                                                                  - -202687426
                                                            )
                                                            * -1350191489
                                                         + 1738334778;
                                                   } else {
                                                      var14 = (-1828485247) - (-436703800) ^ 802247783;
                                                   }
                                             }
                                          }
                                       case 2027127993:
                                          int var13 = var10[var12];
                                          var8[var13] = (boolean)(1);
                                          var9.add((BlockPos)var5.get(var13));
                                          var12++;
                                          var14 = -1030327059;
                                          var14 = lU.aH(var14, 537855681);
                                    }
                                 }
                              case -249263403:
                                 jV.B(
                                    (boolean)(0),
                                    (boolean)(0),
                                    5,
                                    7,
                                    -1,
                                    1,
                                    0,
                                    2,
                                    -1,
                                    0,
                                    Float.intBitsToFloat(1065353216)
                                 );
                                 return null;
                           }
                        }

                        var14 = Math.max(
                              -589983640 - (1945672438) - (-1120381617),
                              -1226154508
                           )
                           ^ 1952417472;
                        continue label82;
                  }
               }
            case -1028269260:
               this.f.entrySet().removeIf(var1x -> (boolean)(var1x.getValue() <= var1 ? 1 : (int)1471464150L ^ true));
               return Set.copyOf(this.f.keySet());
            case -1028269259:
               if (this.f.size() <= (4096)) {
                  var14 = -1639272718;
                  var14 = lU.aA(var14, -2039092809);
               } else {
                  var14 = -136911169;
                  var14 = lU.az(var14, -1175891892);
               }
               break;
            case -1028269258:
            default:
               if (dM.a()) {
                  var14 = (775665296 + 997939497 ^ -1604040945 ^ 788619882)
                        / 7
                     ^ 1054011783;
               } else {
                  var14 = -136911169;
                  var14 = lU.ay(var14, -389157038);
               }
         }
      }
   }

   public void h() {
      this.e.clear();
      this.f.clear();
      this.g = null;
      this.h = 0;
   }

}
