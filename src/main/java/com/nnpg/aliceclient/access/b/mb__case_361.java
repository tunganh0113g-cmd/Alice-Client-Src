package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.Rotations;
import net.minecraft.client.gui.DrawContext;

public final class mb {
   private static final int a = 705697830;
private mb() {
   }

   public static void a(DrawContext var0, int var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      int var9 = 1159021072;
      var9 = dV.l(var9, -1470075657);

      while (true) {
         switch (var9) {
            case -841722619:
            default:
               if (var3 > 0) {
                  var9 = 1715578814;
                  var9 = dV.e(var9, 393294667);
               } else {
                  var9 = -1678580014;
                  var9 = dV.d(var9, -2106391714);
               }
               break;
            case -841722618:
               int[] var8 = uL.c(var1, var2, var3, var4, var5, var6, var7);
               if (var8 == null) {
                  var9 = 158027400;
                  var9 = dV.h(var9, 613634085);
               } else {
                  var9 = -1519035035;
                  var9 = dV.g(var9, 1973500828);
               }

               while (true) {
                  switch (var9) {
                     case 1348940380:
                        ma.f(Long.parseUnsignedLong("7jjtfi4crftl6", 32) ^ -8777427236504991399L, 1, (boolean)(0));
                        var9 = (
                              1252394476 / (11)
                                 ^ 828637810
                           )
                           - -1803730864
                           - (573910123);
                        break;
                     case 1348940381:
                     default:
                        var8 = b(var1, var2, var3, var4, var5, var6, var7);
                        var9 = -1519035035;
                        var9 = dV.i(var9, 1923348247);
                        break;
                     case 1348940382:
                        var0.fill(
                           var8[6],
                           var8[7],
                           var8[8],
                           var8[9],
                           var8[4]
                        );
                        var9 = 313090029;
                        var9 = dV.k(var9, -226679021);
                        break;
                     case 1348940383:
                        HudDraw.roundedRect(var0, var1, var2, var3, var4, var5, var8[0]);
                        f(var0, var1, var2, var3, var4, var5, var8[1], var8[2]);
                        HudDraw.roundedBorder(var0, var1, var2, var3, var4, var5, 1, var8[3]);
                        if (var8[5] != 0) {
                           var9 = 783806031 / 7
                              - 1784506584
                              + 1999674948
                              - -1021799728;
                        } else {
                           var9 = 313090029;
                           var9 = dV.j(var9, 1898622576);
                        }
                        break;
                     case 1348940384:
                        return;
                  }
               }
            case -841722616:
               br.q(2);
            case -841722617:
               return;
            case -841722615:
               if (var4 <= 0) {
                  var9 = -1678580014;
                  var9 = dV.f(var9, 954284226);
               } else {
                  var9 = ((-1121816284) - 1986677929 + (-2040934551)) * -1233526767
                     ^ 2139678498;
               }
         }
      }
   }

   private static int[] b(int var0, int var1, int var2, int var3, int var4, float var5, float var6) {
      int var10 = -272532961;
      var10 = dV.c(var10, 733927716);

      while (true) {
         switch (var10) {
            case -82624712:
               iC.m(14, 0);
               var10 = Math.max(1141491703, 115309959) + (1513659395);
               break;
            case -82624711:
            default:
               int var7 = GuiDraw.fade(
                  GuiDraw.withAlpha(16777215, Math.round(Float.intBitsToFloat(1113063424) * var5)), var6
               );
               int var8 = GuiDraw.fade(
                  GuiDraw.withAlpha(16777215, Math.round(Float.intBitsToFloat(1098907648) * var5)), var6
               );
               int var9 = Math.max(var4, 2);
               int[] var10000 = new int[10];
               var10000[0] = GuiDraw.fade(705697830, var6);
               var10000[1] = var7;
               var10000[2] = var8;
               var10000[3] = GuiDraw.fade(1308622847, var6);
               var10000[4] = GuiDraw.fade(1728053247, var6);
               int var10002 = 5;
               if (var2 > (2) * var9) {
                  var10 = 1104744763;
                  var10 = dV.a(var10, 2065307942);
               } else {
                  var10 = (
                        Math.max(474726780 * (534111863), -2132010507)
                           ^ 1902597509
                     )
                     + -1835064979;
               }

               int var10003;
               switch (var10) {
                  case -654430580:
                     iC.g(
                        -1,
                        1,
                        10,
                        -5,
                        1,
                        0
                     );
                     dA.u(0, 1000);
                     return ai.q(
                        -7,
                        (boolean)((int)-1711509336L ^ true),
                        2,
                        10,
                        12,
                        1,
                        1000
                     );
                  case -654430579:
                  default:
                     var10003 = 1;
                     var10 = -263465936;
                     var10 = dV.b(var10, 727900385);
                     break;
                  case -654430578:
                     var10003 = 0;
                     var10 = (-263465936) / (13) - (-1125939387);
               }

               switch (var10) {
                  case 1105672778:
                     FreecamBridge.blocksBreaking();
                  case 1105672777:
                  default:
                     var10000[var10002] = var10003;
                     var10000[6] = var0 + var9;
                     var10000[7] = var1 + 1;
                     var10000[8] = var0 + var2 - var9;
                     var10000[9] = var1 + 2;
                     return var10000;
               }
         }
      }
   }

   public static void c(DrawContext var0, int var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      int var11 = -504933736 - (15364900) - (-935877541) - (620454009);

      while (true) {
         switch (var11) {
            case -204875108:
               throw null;
            case -204875107:
               if (var4 <= 0) {
                  var11 = -1695741466;
                  var11 = dV.Q(var11, -1421087455);
               } else {
                  var11 = (2032960475 / (14) ^ 154798568)
                        / (5)
                     - (210298705);
               }
               break;
            case -204875106:
               int[] var8 = uL.d(var6, var7);
               if (var8 == null) {
                  var11 = Math.max(
                        (-1004095708 + 529514839) * 1935544169 ^ 1796930992,
                        265450598
                     )
                     ^ 511639697;
               } else {
                  var11 = 1462709373;
                  var11 = dV.R(var11, -2040440901);
               }

               int var10000;
               switch (var11) {
                  case 296580343:
                  default:
                     var10000 = GuiDraw.fade(GuiDraw.mix(318767103, 620756991, var6), var7);
                     var11 = -64080969;
                     var11 = dV.S(var11, 1582717940);
                     break;
                  case 296580344:
                     var10000 = var8[0];
                     var11 = -64080969;
                     var11 = dV.T(var11, 367531928);
                     break;
                  case 296580345:
                     return;
               }

               switch (var11) {
                  case 1720031451:
                     return;
                  case 1720031452:
                  default:
                     int var9 = var10000;
                     if (var8 == null) {
                        var11 = 128251872;
                        var11 = dV.U(var11, -398908987);
                     } else {
                        var11 = Math.max(-1490926160, -1108195073)
                           - 953709175
                           + 1450809846
                           - (1033887776);
                     }

                     switch (var11) {
                        case -1644982178:
                           var10000 = var8[1];
                           var11 = -2138349173;
                           var11 = dV.V(var11, 1436193136);
                           break;
                        case -1644982177:
                        default:
                           var10000 = GuiDraw.fade(GuiDraw.mix(452984831, 872415231, var6), var7);
                           var11 = (-2138349173 + 1732209272)
                                 / 13
                                 / (8)
                                 * (-1513946795)
                              ^ -167647633;
                           break;
                        case -1644982176:
                           return;
                     }

                     while (true) {
                        switch (var11) {
                           case -1167411743:
                              aA.e(
                                 9,
                                 64,
                                 -1,
                                 13,
                                 (boolean)((int)1524615315L ^ true),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ekmsep7fk8elf", 32) ^ -3045683725300647249L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7opv6e6f0mqrv", 32) ^ 4352700940534115199L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cljugkj0tbgrt", 32) ^ -8460345443923672195L),
                                 (boolean)(0)
                              );
                              uJ.f(
                                 -1,
                                 -1,
                                 4,
                                 0,
                                 3,
                                 Float.intBitsToFloat(-1056964608)
                              );
                              var11 = 1860994273;
                              var11 = dV.N(var11, -445106609);
                              break;
                           case -1167411742:
                           default:
                              int var10 = var10000;
                              HudDraw.roundedRect(var0, var1, var2, var3, var4, var5, var9);
                              HudDraw.roundedBorder(var0, var1, var2, var3, var4, var5, 1, var10);
                              return;
                        }
                     }
               }
            case -204875105:
               return;
            case -204875104:
            default:
               if (var3 > 0) {
                  var11 = 1038966108;
                  var11 = dV.P(var11, -429425340);
               } else {
                  var11 = -1695741466;
                  var11 = dV.O(var11, -1545150495);
               }
         }
      }
   }

   public static void d(DrawContext var0, int var1, int var2, int var3, int var4, int var5, float var6, float var7, float var8) {
      int var10 = 1946025464;
      var10 = dV.p(var10, -1062641661);

      while (true) {
         switch (var10) {
            case 1862284841:
            default:
               if (var3 > 0) {
                  var10 = (431461495) * -769225675 * -1285480793
                     - (21102123);
               } else {
                  var10 = (-1923954359 * (-1971923713) ^ -1724323995 ^ -263606738)
                     - -1399349945
                     - (19261322);
               }
               break;
            case 1862284842:
               if (var4 <= 0) {
                  var10 = -1923954359;
                  var10 = dV.m(var10, -996737810);
               } else {
                  var10 = (-1970184241 + 840203647) / (6) + 2050614943;
               }
               break;
            case 1862284843:
               return;
            case 1862284844:
               int[] var9 = uL.e(var1, var2, var3, var4, var5, var6, var7, var8);
               if (var9 == null) {
                  var10 = ((-2093827630) + (-2070092784)) * (-2077418133) - 1513521838;
               } else {
                  var10 = 601296242;
                  var10 = dV.n(var10, -1312919672);
               }

               while (true) {
                  switch (var10) {
                     case -1221782331:
                        return;
                     case -1221782330:
                        var0.fill(
                           var9[5],
                           var9[6],
                           var9[7],
                           var9[8],
                           var9[3]
                        );
                        var10 = (732841279 + (1856198243))
                              / 10
                           + -1051189554;
                        break;
                     case -1221782329:
                        oV.i(
                           0,
                           1,
                           0,
                           2,
                           16,
                           8
                        );
                        var10 = (-810153912) - (500867321) - (1340727249);
                        break;
                     case -1221782328:
                     default:
                        var9 = e(var1, var2, var3, var4, var5, var6, var7, var8);
                        var10 = (601296242) + (1209651709) ^ -589444186;
                        break;
                     case -1221782327:
                        f(var0, var1, var2, var3, var4, var5, var9[0], var9[1]);
                        HudDraw.roundedBorder(var0, var1, var2, var3, var4, var5, 1, var9[2]);
                        if (var9[4] != 0) {
                           var10 = (
                                 -1002396080 * (-1447872713) + 1133401555
                                    ^ 710152663
                              )
                              - (-1977861106);
                        } else {
                           var10 = 2028724543;
                           var10 = dV.o(var10, -928606063);
                        }
                  }
               }
            case 1862284845:
               throw null;
         }
      }
   }

   private static int[] e(int var0, int var1, int var2, int var3, int var4, float var5, float var6, float var7) {
      int var13 = (410388462 / 16 ^ 1424007731) - -1561118596;
      switch (var13) {
         case -1300985392:
            InvUtils.move();
            ga.a();
         case -1300985391:
         default:
            int var8 = GuiDraw.mix(GuiDraw.mix(335544319, 536870911, var6), 697234896, var5);
            int var9 = GuiDraw.mix(GuiDraw.mix(150994943, 234881023, var6), 311412991, var5);
            int var10 = GuiDraw.mix(GuiDraw.mix(352321535, 704643071, var6), 1636758992, var5);
            int var11 = GuiDraw.mix(452984831, 952696811, var5);
            int var12 = Math.max(var4, 2);
            int[] var10000 = new int[9];
            var10000[0] = GuiDraw.fade(var8, var7);
            var10000[1] = GuiDraw.fade(var9, var7);
            var10000[2] = GuiDraw.fade(var10, var7);
            var10000[3] = GuiDraw.fade(var11, var7);
            int var10002 = 4;
            if (var2 > (2) * var12) {
               var13 = -1417484856 - (-1304977339) - 1413828658;
            } else {
               var13 = -924925237;
               var13 = dV.H(var13, 83624838);
            }

            int var10003;
            switch (var13) {
               case -1526336176:
                  var10003 = 0;
                  var13 = (741971826) / 13 ^ -1640591538 ^ -620866184;
                  break;
               case -1526336175:
               default:
                  var10003 = 1;
                  var13 = 741971826;
                  var13 = dV.I(var13, -376656197);
                  break;
               case -1526336174:
                  Wobble.at(11, Float.intBitsToFloat(-1090519040));
                  kq.e(
                     Double.longBitsToDouble(Long.parseUnsignedLong("3npa2raumpplt", 32) ^ -293504893460879683L),
                     2,
                     Double.longBitsToDouble(Long.parseUnsignedLong("avdejqvq6vtmg", 32) ^ -8050795834382485808L)
                  );
                  return iC.g(
                     1,
                     100,
                     2,
                     -8472,
                     -4989,
                     1000
                  );
            }

            switch (var13) {
               case 1202601588:
                  throw null;
               case 1202601589:
               default:
                  var10000[var10002] = var10003;
                  var10000[5] = var0 + var12;
                  var10000[6] = var1 + 1;
                  var10000[7] = var0 + var2 - var12;
                  var10000[8] = var1 + 2;
                  return var10000;
            }
      }
   }

   public static void f(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var13 = -1331451019;
      var13 = dV.u(var13, 1308176287);
      int[] var8;
      switch (var13) {
         case -1381853580:
            ja.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("5opue6lcptk45", 32) ^ -2051444376711802747L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7ffe6r53nn33r", 32) ^ 4016585079193832571L)
            );
         case -1381853579:
         default:
            var8 = uL.g(var1, var2, var3, var4, var5, var6, var7);
            if (var8 == null) {
               var13 = ((-41345709) + (1255912639) ^ -1718702579 ^ -2134834191)
                  - (380438340)
                  - -437191034;
            } else {
               var13 = 152129114;
               var13 = dV.r(var13, 1101916012);
            }
      }

      while (true) {
         switch (var13) {
            case 1418557987:
               iO.p(
                  (boolean)(0),
                  Long.parseUnsignedLong("7kumb3v6argt", 32) ^ -275799679913258526L,
                  Long.parseUnsignedLong("6u5pp965l669t", 32) ^ -8004929850707220798L
               );
               aq.c(-1, -1, (boolean)(0));
               var13 = -528515857;
               var13 = dV.q(var13, -576163234);
               break;
            case 1418557988:
            default:
               var8 = g(var1, var2, var3, var4, var5);
               var13 = 152129114;
               var13 = dV.s(var13, -1205264109);
               break;
            case 1418557989:
               int var9 = var8[0];
               if (var8[1] != 0) {
                  var13 = (-485130645 + (-19833091) ^ -979805141)
                        + (686475801)
                     ^ -702585176;
               } else {
                  var13 = -1879512256 * -735580977 / 12
                     ^ 1633501844;
               }

               while (true) {
                  switch (var13) {
                     case -1686819342:
                        int var10 = 0;
                        var13 = (
                                 1497961722
                                    + (162741128)
                                    - (139821586)
                              )
                              / (10)
                           ^ 631703860;

                        while (true) {
                           switch (var13) {
                              case 750233352:
                                 br.g(-1);
                              case 750233353:
                                 int var11 = HudDraw.inset(var10, var4, var9);
                                 var0.fill(
                                    var1 + var11,
                                    var2 + var10,
                                    var1 + var3 - var11,
                                    var2 + var10 + 1,
                                    GuiDraw.mix(var6, var7, (float)var10 / var4)
                                 );
                                 int var12 = var4 - (1) - var10;
                                 var0.fill(
                                    var1 + var11,
                                    var2 + var12,
                                    var1 + var3 - var11,
                                    var2 + var12 + 1,
                                    GuiDraw.mix(var6, var7, (float)var12 / var4)
                                 );
                                 var10++;
                                 var13 = (
                                          1497961722
                                             + 162741128
                                             - 139821586
                                       )
                                       / 10
                                    ^ 631703860;
                                 break;
                              case 750233354:
                              default:
                                 if (var10 < var9) {
                                    var13 = -257155696;
                                    var13 = dV.t(var13, -1958512088);
                                 } else {
                                    var13 = (674204894 + -1039522607) / 7
                                       - (-802421599);
                                 }
                                 break;
                              case 750233355:
                                 return;
                           }
                        }
                     case -1686819341:
                        oX.e(10);
                        var13 = Math.max(
                              Math.max(-1223285213, -1094346950) / (6)
                                 + 1551297666,
                              -2114554300
                           )
                           ^ 146665564;
                        break;
                     case -1686819340:
                     default:
                        var0.fillGradient(
                           var8[2],
                           var8[3],
                           var8[4],
                           var8[5],
                           GuiDraw.mix(var6, var7, Float.intBitsToFloat(var8[6])),
                           GuiDraw.mix(var6, var7, Float.intBitsToFloat(var8[7]))
                        );
                        var13 = -1879512256
                              * (-735580977)
                              / (12)
                           ^ 1633501844;
                  }
               }
         }
      }
   }

   private static int[] g(int var0, int var1, int var2, int var3, int var4) {
      int var5 = 1880502670;
      var5 = dV.M(var5, -474130905);

      while (true) {
         switch (var5) {
            case -1998650245:
            default:
               var4 = Math.min(var4, Math.min(var2, var3) / (2));
               int[] var10000 = new int[8];
               var10000[0] = var4;
               int var10002 = 1;
               if (var3 - 2 * var4 > 0) {
                  var5 = -370794938;
                  var5 = dV.K(var5, 1631981102);
               } else {
                  var5 = 438406200;
                  var5 = dV.J(var5, 1996012965);
               }

               int var10003;
               switch (var5) {
                  case 1291596651:
                  default:
                     var10003 = 1;
                     var5 = 1963511200;
                     var5 = dV.L(var5, -696496060);
                     break;
                  case 1291596652:
                     return new int[0];
                  case 1291596653:
                     var10003 = 0;
                     var5 = Math.max(1963511200, 859862228) + -2089052986;
               }

               switch (var5) {
                  case -125541785:
                     FreecamBridge.blocksBreaking();
                  case -125541786:
                  default:
                     var10000[var10002] = var10003;
                     var10000[2] = var0;
                     var10000[3] = var1 + var4;
                     var10000[4] = var0 + var2;
                     var10000[5] = var1 + var3 - var4;
                     var10000[6] = Float.floatToRawIntBits((float)var4 / var3);
                     var10000[7] = Float.floatToRawIntBits((float)(var3 - var4) / var3);
                     return var10000;
               }
            case -1998650244:
               Rotations.claimsNextLoovar5 = -916676456 / (5) ^ -1955997215;
         }
      }
   }

   public static void h(DrawContext var0, int var1, int var2, int var3, int var4, float var5, float var6) {
      int var10 = 640585212;
      var10 = dV.G(var10, -582139514);

      while (true) {
         switch (var10) {
            case -312780174:
            default:
               int[] var7 = uL.f(var1, var2, var3, var4, var5, var6);
               if (var7 == null) {
                  var10 = 659396678;
                  var10 = dV.D(var10, 765666994);
               } else {
                  var10 = (-1847800482) - 1847952926 - (-1142293435);
               }

               while (true) {
                  switch (var10) {
                     case 1741507323:
                        int var8 = var7[0];
                        HudDraw.roundedRect(var0, var1, var2, var3, var4, var8, var7[1]);
                        if (var7[2] != 0) {
                           var10 = ((716844576) + (-1839278435)) * 1398341865
                              ^ 1832489964;
                        } else {
                           var10 = 671754179;
                           var10 = dV.E(var10, 567362355);
                        }

                        while (true) {
                           switch (var10) {
                              case 1698939878:
                                 int var9 = var7[11];
                                 HudDraw.roundedRect(
                                    var0,
                                    var7[10],
                                    var2 + 3,
                                    var9,
                                    var9,
                                    var9 / (2),
                                    GuiDraw.fade(1073741824, var6)
                                 );
                                 HudDraw.roundedRect(
                                    var0,
                                    var7[10],
                                    var2 + (2),
                                    var9,
                                    var9,
                                    var9 / 2,
                                    GuiDraw.fade(-1, var6)
                                 );
                                 return;
                              case 1698939879:
                                 if (var7[8] != 0) {
                                    var10 = (
                                             -790340399 * (-1890370855) * -1190026649
                                                + -577734552
                                          )
                                          * 1309818005
                                       ^ -1734569319;
                                 } else {
                                    var10 = -1523844681;
                                    var10 = dV.F(var10, -612842800);
                                 }
                                 break;
                              case 1698939880:
                                 pq.c(Double.longBitsToDouble(Long.parseUnsignedLong("51m6nq8oabthd", 32) ^ 1213957397335635501L));
                                 return;
                              case 1698939881:
                              default:
                                 var0.fillGradient(
                                    var7[4],
                                    var7[5],
                                    var7[6],
                                    var7[7],
                                    0,
                                    var7[3]
                                 );
                                 var10 = Math.max(671754179, -599510154)
                                    + -1605551913
                                    + (-1662229683);
                                 break;
                              case 1698939882:
                                 HudDraw.roundedBorder(var0, var1, var2, var3, var4, var8, 1, var7[9]);
                                 var10 = -1523844681 ^ -1176534133 ^ 2042083802;
                           }
                        }
                     case 1741507324:
                     default:
                        var7 = i(var1, var2, var3, var4, var5, var6);
                        var10 = (-1847800482) - (1847952926) - -1142293435;
                        break;
                     case 1741507325:
                        throw null;
                  }
               }
            case -312780173:
               iu.a();
               ua.k(13, 100);
               var10 = -1620562226;
               var10 = dV.C(var10, 1856472205);
         }
      }
   }

   private static int[] i(int var0, int var1, int var2, int var3, float var4, float var5) {
      int var10 = -832700301;
      var10 = dV.B(var10, -359358295);
      float var6;
      int var7;
      int var8;
      int var9;
      int[] var10000;
      int[] var10001;
      int var10002;
      switch (var10) {
         case 1934742419:
            return py.N(
               -1,
               2,
               0,
               Double.longBitsToDouble(Long.parseUnsignedLong("65v8a2tkat350", 32) ^ 6705026515881331872L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2v6d527or35gg", 32) ^ -8040714163205335536L),
               Double.longBitsToDouble(Long.parseUnsignedLong("crq7l2fensft5", 32) ^ 8217086985806692261L),
               2
            );
         case 1934742420:
         default:
            var6 = Math.max(Float.intBitsToFloat(0), Math.min(Float.intBitsToFloat(1065353216), var4));
            var7 = var3 / 2;
            var8 = GuiDraw.fade(
               GuiDraw.withAlpha(9423103, Math.round(Float.intBitsToFloat(1126170624) * var6)), var5
            );
            var9 = var3 - 4;
            var10000 = new int[12];
            var10000[0] = var7;
            var10000[1] = GuiDraw.fade(GuiDraw.mix(704643071, -7408176, var6), var5);
            var10001 = var10000;
            var10002 = 2;
            if (var6 > Float.intBitsToFloat(1017370378)) {
               var10 = 246886135;
               var10 = dV.w(var10, -475546103);
            } else {
               var10 = Math.max(-1457992306 * -216495095, 124651259)
                     - (2016373612)
                  ^ 1683096249;
            }
      }

      while (true) {
         int var10003;
         switch (var10) {
            case -345204428:
            default:
               var10003 = 1;
               var10 = -1374845877;
               var10 = dV.x(var10, 1036930738);
               break;
            case -345204427:
               oY.v(
                  1000,
                  Double.longBitsToDouble(Long.parseUnsignedLong("33mubl6h5dsvc", 32) ^ 1021133669963068396L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a8hf9958nkapd", 32) ^ -7226613525937247443L),
                  (boolean)((int)790167566L ^ true),
                  15,
                  -1,
                  false
               );
               var10 = -46415801;
               var10 = dV.v(var10, -1340563159);
               continue;
            case -345204426:
               var10003 = 0;
               var10 = ((-1374845877) / (14) + -1239266284)
                     / (13)
                     / 16
                  + -39525028;
               break;
            case -345204425:
               var10003 = 0;
               var10 = 1350120976;
               var10 = dV.A(var10, 1894826529);
               break;
            case -345204424:
               var10003 = 1;
               var10 = 1350120976;
               var10 = dV.z(var10, -1347017242);
         }

         switch (var10) {
            case -45955171:
               var10001[var10002] = var10003;
               var10000[9] = GuiDraw.fade(
                  GuiDraw.fade(452984831, Float.intBitsToFloat(1065353216) - var6), var5
               );
               var10000[10] = var0
                  + (2)
                  + Math.round((var2 - (4) - var9) * var6);
               var10000[11] = var9;
               return var10000;
            case -45955170:
            default:
               break;
            case -45955169:
               cF.q(
                  2,
                  2,
                  15,
                  9,
                  256,
                  1,
                  (boolean)(0)
               );
               oY.a();
         }

         var10001[var10002] = var10003;
         var10000[3] = var8;
         var10000[4] = var0 + var7;
         var10000[5] = var1 + 1;
         var10000[6] = var0 + var2 - var7;
         var10000[7] = var1 + var3 - (1);
         var10001 = var10000;
         var10002 = 8;
         if (var6 < Float.intBitsToFloat(1065017672)) {
            var10 = -1856442857;
            var10 = dV.y(var10, 1104679499);
         } else {
            var10 = 1689823152 + (-2035027577);
         }
      }
   }

}
