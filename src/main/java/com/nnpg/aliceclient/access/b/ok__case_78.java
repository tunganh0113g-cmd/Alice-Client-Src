package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.core.event.events.ResourcePacksReloadedEvent;
import com.nnpg.aliceclient.hud.BossBars;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import net.minecraft.block.BlockState;
import net.minecraft.block.ComparatorBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class ok {
   public static volatile boolean a = (boolean)(1);
private ok() {
   }

   public static boolean a(BlockState var0) {
      int var1 = -2063403565;
      var1 = rw.K(var1, 817394267);

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case 117213522:
               GrimCombatCoordinator.emergencyMainhandBridgePending(Long.parseUnsignedLong("6vk3lo0if6qn0", 32) ^ -8057069201479920365L);
            case 117213521:
               var10000 = 0;
               var1 = (
                     ((-839025580) + -1226173028) * -1226102847 + -2005219596
                        ^ 1372988825
                  )
                  - -296503360;
               break label30;
            case 117213523:
               if (!(var0.getBlock() instanceof ComparatorBlock)) {
                  var1 = -1942879122;
                  var1 = rw.G(var1, -1082987243);
               } else {
                  var1 = -2050937069 / 5 * 1182497065 * (986030469)
                     ^ -134252678;
               }
               break;
            case 117213524:
            default:
               if (var0 != null) {
                  var1 = -852149674;
                  var1 = rw.F(var1, 718439162);
               } else {
                  var1 = -123167394;
                  var1 = rw.E(var1, -1991536596);
               }
               break;
            case 117213525:
               var10000 = 1;
               var1 = -839025580;
               var1 = rw.J(var1, -664439558);
               break label30;
            case 117213526:
               if (var0.getBlock() instanceof RepeaterBlock) {
                  var1 = -2050937069;
                  var1 = rw.I(var1, 1368066110);
               } else {
                  var1 = -123167394;
                  var1 = rw.H(var1, 581138566);
               }
         }
      }

      switch (var1) {
         case -637943364:
            return (boolean)((int)828610696L ^ true);
         case -637943363:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean b(BlockState var0, Vec3d var1, Vec3d var2) {
      int var6 = -1540612480 * (-1880819227) / 13 / 2
         - (818151496)
         - 950068122;

      while (true) {
         switch (var6) {
            case -1696508659:
               nQ.y(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4h1drib0emi7h", 32) ^ -8598572824557565711L),
                  0,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("31fv7dudr3nbc", 32) ^ 3512780700911787372L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e02r9gfslp933", 32) ^ 6916237668302759011L),
                  0
               );
               O.a();
               var6 = 602231272;
               var6 = rw.T(var6, -1279671407);
               break;
            case -1696508658:
               Direction var3 = (Direction)var0.get(Properties.HORIZONTAL_FACING);
               if (var3 != null) {
                  var6 = -1909072804 + 217718518 + 58044624;
               } else {
                  var6 = Math.max(
                        Math.max((2087654868) * -2086529563, 773445941),
                        -220539498
                     )
                     - (-700986840)
                     + (1187224850);
               }

               while (true) {
                  switch (var6) {
                     case -1633309666:
                        if (var2 == null) {
                           var6 = 2087654868;
                           var6 = rw.Y(var6, 81879891);
                        } else {
                           var6 = -1203098010;
                           var6 = rw.X(var6, 867391395);
                        }
                        break;
                     case -1633309665:
                        return (boolean)(0);
                     case -1633309664:
                        return (boolean)((int)-1607767201L ^ true);
                     case -1633309663:
                        boolean var4 = a;
                        Boolean var5 = cg.h(var3.ordinal(), var4, var1.x, var1.y, var1.z, var2.x, var2.y, var2.z);
                        if (var5 != null) {
                           var6 = -1859856460;
                           var6 = rw.Z(var6, 2095068320);
                        } else {
                           var6 = ((46754650) * (1586086515) + (-988299042))
                                 * (-2085468419)
                                 / (3)
                              - -685455433;
                        }

                        while (true) {
                           boolean var10000;
                           switch (var6) {
                              case 743684943:
                                 var10000 = c(var3, var1, var2);
                                 var6 = -1783080291;
                                 var6 = rw.aa(var6, 958786931);
                                 break;
                              case 743684944:
                              default:
                                 return var5;
                              case 743684945:
                                 var10000 = g(var3, var1, var2);
                                 var6 = (
                                       ((-1783080291) / 5 ^ -201352222)
                                             * -1843519475
                                          ^ -166539170
                                    )
                                    - (119756795);
                                 break;
                              case 743684946:
                                 if (var4) {
                                    var6 = (-365772789 * (334020423) ^ -621205617)
                                          - -443869911
                                       ^ -1119031018;
                                 } else {
                                    var6 = Math.max(-2087165347, -1024795922) ^ -289840705;
                                 }
                                 continue;
                              case 743684947:
                                 return (boolean)vS.y(0, (boolean)(0));
                           }

                           switch (var6) {
                              case -1119058864:
                                 ResourcePacksReloadedEvent.get();
                                 fV.e(
                                    (boolean)((int)-1157915477L ^ true),
                                    (boolean)((int)1468480111L ^ true),
                                    (boolean)((int)-599269736L ^ true),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3adp1k25ar3be", 32) ^ 3834570581134380398L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("e563othrs8d9o", 32) ^ -6737252085529299656L),
                                    2.0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("cf1plarac0iqa", 32) ^ -542906583022023862L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("42ch48ehqg58k", 32) ^ 4697857234227959060L),
                                    100.0,
                                    2,
                                    -1,
                                    1
                                 );
                              case -1119058865:
                              default:
                                 return var10000;
                           }
                        }
                     case -1633309662:
                     default:
                        if (var1 != null) {
                           var6 = 991318582;
                           var6 = rw.W(var6, 454967363);
                        } else {
                           var6 = Math.max(
                                 Math.max(2087654868 * (-2086529563), 773445941),
                                 -220539498
                              )
                              - (-700986840)
                              + 1187224850;
                        }
                  }
               }
            case -1696508657:
            default:
               if (!a(var0)) {
                  var6 = -421556664;
                  var6 = rw.V(var6, -1591971738);
               } else {
                  var6 = -1697984159;
                  var6 = rw.U(var6, -1467602048);
               }
               break;
            case -1696508656:
               return (boolean)(1);
         }
      }
   }

   private static boolean c(Direction var0, Vec3d var1, Vec3d var2) {
      int var4 = -1744465132;
      var4 = rw.D(var4, 294561057);

      while (true) {
         switch (var4) {
            case 633385749:
               tm.s((boolean)((int)-1167976768L ^ true), (boolean)((int)-500298118L ^ true));
               var4 = (
                     -1025273238 + (1125525205) + (-1837856675)
                        ^ 971701604
                  )
                  + 2119784505;
               break;
            case 633385750:
               if (var2 == null) {
                  var4 = 1059943275;
                  var4 = rw.x(var4, 1963035468);
               } else {
                  var4 = 37071736;
                  var4 = rw.w(var4, 769629456);
               }
               break;
            case 633385751:
            default:
               if (var0 != null) {
                  var4 = -455890157;
                  var4 = rw.t(var4, -85847168);
               } else {
                  var4 = 1059943275 * (1036906399) - (1911152989);
               }
               break;
            case 633385752:
               return (boolean)(0);
            case 633385753:
               if (var1 != null) {
                  var4 = 710977433;
                  var4 = rw.v(var4, -1384204713);
               } else {
                  var4 = 1059943275;
                  var4 = rw.u(var4, 1097379338);
               }
               break;
            case 633385754:
               Boolean var3 = cg.f(var0.ordinal(), var1.x, var1.y, var1.z, var2.x, var2.y, var2.z);
               if (var3 != null) {
                  var4 = 589693189;
                  var4 = rw.y(var4, -2089340112);
               } else {
                  var4 = -421929882
                     ^ 1189492044
                     ^ -624999476
                     ^ -475855013
                     ^ 1210954099;
               }

               while (true) {
                  int var10000;
                  switch (var4) {
                     case -787604279:
                        var10000 = 1;
                        var4 = Math.max(
                              (-1327664311 / 6 ^ 202414288) * 1364993265,
                              12795263
                           )
                           - -58134203;
                        break;
                     case -787604278:
                        var10000 = 0;
                        var4 = -1327664311;
                        var4 = rw.C(var4, -9799916);
                        break;
                     case -787604277:
                        if (Double.isFinite(var1.x + var1.y + var1.z)) {
                           var4 = Math.max(Math.max(249537555, 1592516218), -1150062784)
                                 - (-1388280677)
                                 + (-1598592122)
                              ^ -2090018391;
                        } else {
                           var4 = 1285510785;
                           var4 = rw.z(var4, -1113934154);
                        }
                        continue;
                     case -787604276:
                        if (Double.isFinite(var2.x + var2.y + var2.z)) {
                           var4 = 812303323;
                           var4 = rw.B(var4, -1970046176);
                        } else {
                           var4 = 1285510785;
                           var4 = rw.A(var4, 1605097021);
                        }
                        continue;
                     case -787604275:
                     default:
                        return var3;
                     case -787604274:
                        if (var0.getAxis().isHorizontal()) {
                           var4 = Math.max(-574196564 ^ -725000045, 853764400)
                                 / 9
                              ^ -727096900;
                        } else {
                           var4 = ((1285510785) - (347640387) + (629121776))
                                 * (1736561535)
                                 * 1393341743
                              + 14017852;
                        }
                        continue;
                     case -787604273:
                        throw null;
                  }

                  switch (var4) {
                     case 70929466:
                     default:
                        return (boolean)var10000;
                     case 70929467:
                        return (boolean)((int)182730261L ^ true);
                  }
               }
         }
      }
   }

   public static boolean d(BlockState var0, Vec3d var1, Vec3d var2) {
      int var3 = 1425402698;
      var3 = rw.f(var3, 1345023933);

      int var10000;
      label25:
      while (true) {
         switch (var3) {
            case -524890073:
            default:
               if (a(var0)) {
                  var3 = 199282051;
                  var3 = rw.c(var3, 452452258);
               } else {
                  var3 = 807166454;
                  var3 = rw.b(var3, 973740497);
               }
               break;
            case -524890072:
               var10000 = 0;
               var3 = 402632902 * (45262101) - 1920603642;
               break label25;
            case -524890071:
               bR.l(Double.longBitsToDouble(Long.parseUnsignedLong("cfr7o2bae5bm1", 32) ^ 8655065343663976129L));
               var3 = -2013973528;
               var3 = rw.a(var3, 943577015);
               break;
            case -524890070:
               var10000 = 1;
               var3 = (402632902) * (45262101) - 1920603642;
               break label25;
            case -524890069:
               if (g((Direction)var0.get(Properties.HORIZONTAL_FACING), var1, var2)) {
                  var3 = 807166454;
                  var3 = rw.e(var3, 1379415234);
               } else {
                  var3 = -1541429561;
                  var3 = rw.d(var3, 1671507411);
               }
         }
      }

      switch (var3) {
         case -937752507:
            fI.m(
               Long.parseUnsignedLong("da8iavdobrd66", 32) ^ 3088823950634011449L,
               Long.parseUnsignedLong("cqkcomgc53f8r", 32) ^ -3651969923551216359L,
               Long.parseUnsignedLong("d3ad9bbq3jhou", 32) ^ -3338951440608934115L
            );
            rb.e(10, Float.intBitsToFloat(-1082130432), -5);
         case -937752508:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean e(BlockState var0, Vec3d var1, Vec3d var2) {
      int var5 = Math.max(4789734, 25968298) * 1327732943 + 1744875265
         ^ -130589787;

      while (true) {
         switch (var5) {
            case 216863186:
            default:
               if (!a(var0)) {
                  var5 = -401650250;
                  var5 = rw.N(var5, -1272766396);
               } else {
                  var5 = -1235278285;
                  var5 = rw.M(var5, 699941063);
               }
               break;
            case 216863187:
               cg.j(1);
               pq.x(Double.longBitsToDouble(Long.parseUnsignedLong("erhatjpe5jv9g", 32) ^ 5923743819611372848L));
               return (boolean)((int)-653996461L ^ true);
            case 216863188:
               Direction var3 = (Direction)var0.get(Properties.HORIZONTAL_FACING);
               if (var3 != null) {
                  var5 = -1418573302 / (7) ^ -1080708639;
               } else {
                  var5 = -1923593856
                     + (-1991619382)
                     - (53950854)
                     - (-545806571)
                     - -841319472
                     - 429574479;
               }

               int var10000;
               label57:
               while (true) {
                  switch (var5) {
                     case 1283354763:
                        if (var2 != null) {
                           var5 = -1508405016;
                           var5 = rw.P(var5, -2088410637);
                        } else {
                           var5 = (-1923593856)
                              + -1991619382
                              - (53950854)
                              - (-545806571)
                              - -841319472
                              - (429574479);
                        }
                        break;
                     case 1283354764:
                        tj.j(-1, 10);
                        var5 = -1753259855 ^ -1137941906 ^ -1240259730;
                        break;
                     case 1283354765:
                        var10000 = 1;
                        var5 = -1143087158;
                        var5 = rw.S(var5, -553983062);
                        break label57;
                     case 1283354766:
                        var10000 = 0;
                        var5 = (-1143087158) / 7 ^ 565920136;
                        break label57;
                     case 1283354767:
                        Boolean var4 = cg.i(var3.ordinal(), var1.x, var1.z, var2.x, var2.z);
                        if (var4 != null) {
                           var5 = Math.max(
                                 Math.max(-1436130863 ^ -1269780508, -796005352),
                                 -327488894
                              )
                              + 790123093;
                           switch (var5) {
                              case 1297031307:
                                 w.b();
                              case 1297031306:
                              default:
                                 return var4;
                           }
                        }

                        var5 = -1923593856;
                        var5 = rw.Q(var5, -1130006525);
                        break;
                     case 1283354768:
                        if (!g(var3, var1, var2)) {
                           var5 = Math.max(479385260, -999894490)
                              - 1595840336
                              - (-1681858082)
                              - (-717951759);
                        } else {
                           var5 = 1218692365;
                           var5 = rw.R(var5, 1724550452);
                        }
                        break;
                     case 1283354769:
                     default:
                        if (var1 != null) {
                           var5 = Math.max(-1075344504, 2138996476) ^ 855641719;
                        } else {
                           var5 = -1923593856;
                           var5 = rw.O(var5, -1758896953);
                        }
                  }
               }

               while (true) {
                  switch (var5) {
                     case -671152894:
                        w.c(100, 255);
                        var5 = -1108892025;
                        var5 = rw.L(var5, -416203902);
                        break;
                     case -671152893:
                     default:
                        return (boolean)var10000;
                  }
               }
            case 216863189:
               return (boolean)((int)1518939104L ^ true);
         }
      }
   }

   public static float f(BlockState var0) {
      int var3 = 1960850247;
      var3 = rw.s(var3, -1915837860);

      while (true) {
         switch (var3) {
            case -165981978:
               ey.k(11, 1, -1, -1);
               SafeWalkBridge.beginMove();
               var3 = (1269925134) * (438029409) - 2102552055;
               break;
            case -165981977:
            default:
               Direction var1 = (Direction)var0.get(Properties.HORIZONTAL_FACING);
               Float var2 = cg.j(var1.ordinal());
               if (var2 != null) {
                  var3 = -1342338411 ^ 1596851142 ^ 1925805469;
               } else {
                  var3 = -814099470;
                  var3 = rw.r(var3, -58904708);
               }

               switch (var3) {
                  case -2112160562:
                  default:
                     return var2;
                  case -2112160561:
                     pq.w(Double.longBitsToDouble(Long.parseUnsignedLong("9ehak4r6sr557", 32) ^ 6293028579958428839L));
                     ur.d(-3, 255);
                  case -2112160563:
                     return var1.getOpposite().getPositiveHorizontalDegrees();
               }
         }
      }
   }

   public static boolean g(Direction var0, Vec3d var1, Vec3d var2) {
      int var5 = -985145252;
      var5 = rw.q(var5, -1863960764);

      while (true) {
         switch (var5) {
            case 1897786815:
               if (var1 != null) {
                  var5 = 681349431;
                  var5 = rw.j(var5, 601501909);
               } else {
                  var5 = (1045609811) / 11 * -271955489 * -1704104089
                     + 795910944;
               }
               break;
            case 1897786816:
               cg.f(
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("7p06hdvv44rmb", 32) ^ -4363757759984668981L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3b1do33f791kr", 32) ^ 8480199040312837787L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8j14dopc007n9", 32) ^ -3925857092140785943L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2f2taj7omfr8v", 32) ^ 1759687657575148831L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9b2mkap46muu6", 32) ^ 3060992363798952902L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("56froi18b02tt", 32) ^ 5998645789905128381L)
               );
               bi.v(Long.parseUnsignedLong("65i5mg4q5991d", 32) ^ 7118139877104067631L, Long.parseUnsignedLong("1d5n4aht1lgdu", 32) ^ -1627739366817972671L);
               return (boolean)pq.w(Double.longBitsToDouble(Long.parseUnsignedLong("3antg7344bqbk", 32) ^ 3845986364722375028L));
            case 1897786817:
               Boolean var3 = cg.g(var0.ordinal(), var1.x, var1.z, var2.x, var2.z);
               if (var3 != null) {
                  var5 = 533634496;
                  var5 = rw.m(var5, -1029105427);
               } else {
                  var5 = -1904974023;
                  var5 = rw.l(var5, 1217986164);
               }

               float var4;
               switch (var5) {
                  case -2059329754:
                     throw null;
                  case -2059329753:
                     var4 = (float)Math.toDegrees(Math.atan2(var2.z - var1.z, var2.x - var1.x)) - Float.intBitsToFloat(1119092736);
                     if (Float.isFinite(var4)) {
                        var5 = -1684032988;
                        var5 = rw.o(var5, -2024954603);
                     } else {
                        var5 = -1427642916;
                        var5 = rw.n(var5, -1207318328);
                     }
                     break;
                  case -2059329752:
                  default:
                     return var3;
               }

               int var10000;
               label58:
               while (true) {
                  switch (var5) {
                     case 59025438:
                        ct.a();
                        var5 = 1755350689;
                        var5 = rw.g(var5, 674443604);
                        break;
                     case 59025439:
                        var10000 = 1;
                        var5 = -671266501;
                        var5 = rw.p(var5, -1672877499);
                        break label58;
                     case 59025440:
                        var10000 = 0;
                        var5 = (
                                 -671266501
                                    + -1376632784
                                    + (-1306208333)
                                    - (-1421150369)
                              )
                              / (8)
                           ^ -136345619;
                        break label58;
                     case 59025441:
                     default:
                        if (Direction.fromHorizontalDegrees(var4).getOpposite() == var0) {
                           var5 = (-1289036760 / 8 ^ 306099226)
                              + (522762368);
                        } else {
                           var5 = Math.max(Math.max(-1427642916, 2038346141), -1245994370)
                                 * (1107807891)
                                 / 13
                              + (43582513);
                        }
                  }
               }

               switch (var5) {
                  case 105294550:
                     BossBars.pp$4f6e420d$minTop(
                        2, -1, 1, 0, -5
                     );
                     fI.h(Long.parseUnsignedLong("1urs54m06t6aa", 32) ^ -2265175533705664843L);
                  case 105294549:
                  default:
                     return (boolean)var10000;
               }
            case 1897786818:
               if (var0.getAxis().isHorizontal()) {
                  var5 = 1328314412;
                  var5 = rw.i(var5, 1650658435);
               } else {
                  var5 = (1045609811) / 11 * (-271955489) * (-1704104089)
                     + (795910944);
               }
               break;
            case 1897786819:
            default:
               if (var0 != null) {
                  var5 = -911359479;
                  var5 = rw.h(var5, 648614478);
               } else {
                  var5 = 1045609811 / 11 * -271955489 * (-1704104089)
                     + 795910944;
               }
               break;
            case 1897786820:
               if (var2 == null) {
                  var5 = 1045609811 / 11 * -271955489 * -1704104089
                     + 795910944;
               } else {
                  var5 = -1517533801;
                  var5 = rw.k(var5, 785036733);
               }
               break;
            case 1897786821:
               return (boolean)(0);
         }
      }
   }

}
