package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class K extends DelegatingInput {
   private final pG a;
   private final MinecraftClient b;
public K(Input var1, pG var2, MinecraftClient var3) {
      super(var1);
      this.a = var2;
      this.b = var3;
   }

   public void a() {
      this.setState(PlayerInput.DEFAULT, Vec2f.ZERO);
   }

   @Override
   public void tick() {
      int var1 = Math.max(62712881, 346385942) ^ 270563333;

      while (true) {
         switch (var1) {
            case 75830802:
               jE.e(
                  -1,
                  1,
                  -1,
                  5,
                  -1
               );
               nu.k(
                  -2,
                  10,
                  -1,
                  -1,
                  -6,
                  0,
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("t96viu29ebam", 32) ^ 1055214054569094486L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("60242ghdageku", 32) ^ 2318371413157231262L)
               );
               var1 = (684102227) - 843594627 ^ -132069811;
               break;
            case 75830803:
            default:
               this.a.U(this.b);
               pG var10000 = this.a;
               if (this.b.player == null) {
                  var1 = (
                        (-880270588 / 8 + (154904882)) / 10
                           ^ 1463299406
                     )
                     + -2016579511;
               } else {
                  var1 = -39423143;
                  var1 = cX.g(var1, -1664409823);
               }

               while (true) {
                  float var10001;
                  switch (var1) {
                     case -548812072:
                     default:
                        var10001 = Float.intBitsToFloat(0);
                        var1 = 1438196438 * -1064278913
                           ^ 15088709;
                        break;
                     case -548812071:
                        var10001 = this.b.player.getYaw();
                        var1 = 1438196438 * (-1064278913) ^ 15088709;
                        break;
                     case -548812070:
                        var10001 = this.b.player.getPitch();
                        var1 = -2040763564;
                        var1 = cX.k(var1, 502984276);
                        break;
                     case -548812069:
                        var10001 = Float.intBitsToFloat(0);
                        var1 = -2040763564;
                        var1 = cX.j(var1, -1582855761);
                        break;
                     case -548812068:
                        gc.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("v5uhvjlk66c2", 32) ^ -5735384716224030334L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4s5gbj8udqh1o", 32) ^ 8211763727630681144L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cdhkh0cptuvok", 32) ^ -8727253684949385452L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("18cs4kejr8khe", 32) ^ 1455652942998950446L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c2mh3am0vmbaj", 32) ^ 9127146444979645779L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9prtq5iac5puo", 32) ^ 2530946216242636760L)
                        );
                        return;
                  }

                  switch (var1) {
                     case -264905617:
                     default:
                        var10000.V = var10001;
                        var10000 = this.a;
                        if (this.b.player == null) {
                           var1 = 353990027;
                           var1 = cX.i(var1, 966128924);
                        } else {
                           var1 = -2008975015;
                           var1 = cX.h(var1, -1922306028);
                        }
                        break;
                     case -264905616:
                        return;
                     case -264905615:
                        var10000.W = var10001;
                        super.tick();
                        return;
                  }
               }
         }
      }
   }

   private boolean b() {
      int var1 = 331071101
            / 8
            * -1032533967
            * (-429302397)
         - (-2141947330);

      while (true) {
         int var10000;
         switch (var1) {
            case 1225296924:
               return (boolean)((int)229918091L ^ true);
            case 1225296925:
               var10000 = 1;
               var1 = -353278948;
               var1 = cX.e(var1, -705127371);
               break;
            case 1225296926:
               var10000 = 0;
               var1 = -353278948;
               var1 = cX.f(var1, 171156471);
               break;
            case 1225296927:
            default:
               if (this.b.player != null) {
                  var1 = -2038557691;
                  var1 = cX.a(var1, 655448575);
               } else {
                  var1 = (Math.max(1563179504, 19508806) ^ -300535954)
                     + (-1519759411)
                     - -1934541966
                     + 2098553125;
               }
               continue;
            case 1225296928:
               if (Float.compare(this.b.player.getPitch(), this.a.W) != 0) {
                  var1 = 565259865 / (16)
                     - (-164139044)
                     - -1025829140;
               } else {
                  var1 = 1563179504;
                  var1 = cX.d(var1, -1712014527);
               }
               continue;
            case 1225296929:
               if (Float.compare(this.b.player.getYaw(), this.a.V) == 0) {
                  var1 = -449061980;
                  var1 = cX.c(var1, 815557727);
               } else {
                  var1 = -1468515478;
                  var1 = cX.b(var1, -1617248784);
               }
               continue;
         }

         switch (var1) {
            case -535121314:
            default:
               return (boolean)var10000;
            case -535121313:
               pq.y(Double.longBitsToDouble(Long.parseUnsignedLong("fjdifupbpvu7i", 32) ^ -5048728737808385806L));
               return (boolean)dz.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7eg2askdmo6ri", 32) ^ 5233265114872552306L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ale9dcoralag2", 32) ^ -1541025580463773182L),
                  0
               );
         }
      }
   }

   @Override
   public void onActiveTick() {
      int var8 = Math.max(
            ((434587522) - (-548236091) - 20434321) / 15,
            1447330164
         )
         - (-47528487);

      while (true) {
         int var10000;
         switch (var8) {
            case 1494858651:
            default:
               if (this.b.player == this.a.C) {
                  var8 = 1038857978;
                  var8 = cX.Y(var8, -698764272);
               } else {
                  var8 = 817710759;
                  var8 = cX.X(var8, 952201668);
               }
               continue;
            case 1494858652:
               this.a.q(this.b);
               this.copyDelegateState();
               return;
            case 1494858653:
               var10000 = 0;
               var8 = 1328246138;
               var8 = cX.af(var8, -1717762207);
               break;
            case 1494858654:
               if (pG.T(this.a.I, this.a.J, this.b.player.age)) {
                  var8 = 716467557;
                  var8 = cX.ab(var8, 274407908);
               } else {
                  var8 = 1173046179 - -1589437849 + (-1267625375);
               }
               continue;
            case 1494858655:
               if (this.b.world != this.a.D) {
                  var8 = 817710759;
                  var8 = cX.Z(var8, -62438449);
               } else {
                  var8 = (((1431113456) - (1428105658)) * (-870587833) - -1704869421)
                        / 3
                     + 1252190102;
               }
               continue;
            case 1494858656:
               if (!this.a.O) {
                  var8 = -1106524126;
                  var8 = cX.ad(var8, -1663093442);
               } else {
                  var8 = 1173046179;
                  var8 = cX.ac(var8, 1541233145);
               }
               continue;
            case 1494858657:
               oV.e(1, -1, 1);
               return;
            case 1494858658:
               var10000 = 1;
               var8 = 1328246138;
               var8 = cX.ae(var8, 1528408650);
               break;
            case 1494858659:
               if (this.a.b()) {
                  var8 = (
                        ((-799259323) - 827403887) / (9) ^ -856239666
                     )
                     + 525134956;
               } else {
                  var8 = 1173046179;
                  var8 = cX.aa(var8, -1138950609);
               }
               continue;
         }

         int var1;
         switch (var8) {
            case -1506255682:
            default:
               var1 = var10000;
               if (var1 == 0) {
                  var8 = -1582517032;
                  var8 = cX.ah(var8, -82085734);
               } else {
                  var8 = -631745550;
                  var8 = cX.ag(var8, 1779568347);
               }
               break;
            case -1506255681:
               throw null;
         }

         while (true) {
            PlayerInput var2;
            switch (var8) {
               case -303009978:
                  return;
               case -303009977:
                  var2 = this.b.player.getLastPlayerInput();
                  if (var1 == 0) {
                     var8 = -706356041 / 10 / (5)
                        ^ -103883094;
                  } else {
                     var8 = 808379005;
                     var8 = cX.ak(var8, 1692606305);
                  }
                  break;
               case -303009976:
               default:
                  if (this.a.b()) {
                     var8 = -768583313 / (14) - 845216961 - -597105794;
                  } else {
                     var8 = -631745550;
                     var8 = cX.ai(var8, -1494248827);
                  }
                  continue;
               case -303009975:
                  this.a.Z = (boolean)(1);
                  this.a.aa++;
                  var8 = -631745550;
                  var8 = cX.aj(var8, -990192821);
                  continue;
            }

            while (true) {
               switch (var8) {
                  case 115781977:
                     if (var1 != 0) {
                        var8 = 918826511;
                        var8 = cX.az(var8, -921671448);
                     } else {
                        var8 = -303512538;
                        var8 = cX.ay(var8, 254075904);
                     }
                     continue;
                  case 115781978:
                  default:
                     if (var2 != null) {
                        var8 = Math.max((1901549817) - 895314720, -1641503712)
                           + -890453117;
                     } else {
                        var8 = (
                              808379005 * -414808255 * -1747044607 * (-852791745)
                                 ^ -1962701257
                           )
                           - -647437738;
                     }
                     continue;
                  case 115781979:
                     if (this.b()) {
                        var8 = -192482011 + (308263992);
                     } else {
                        var8 = 1594221608;
                        var8 = cX.ao(var8, 2124609138);
                     }
                     continue;
                  case 115781980:
                     if (var2.sneak()) {
                        var8 = (Math.max(-1512811621, -673836018) + (1000698990))
                              * (-871597769)
                              / 5
                           - -300791001;
                     } else {
                        var8 = 808379005;
                        var8 = cX.al(var8, -950598275);
                     }
                     continue;
                  case 115781981:
                     if (!this.a.aa(this.b)) {
                        var8 = -1166312562 - 1487888186 + (-1524984564);
                     } else {
                        var8 = ((1594221608) + 1958343331) * (1530611793)
                           - -486849276
                           + 1274865698;
                     }
                     continue;
                  case 115781982:
                     if (var1 != 0) {
                        var8 = -1550352338;
                        var8 = cX.an(var8, -127062559);
                     } else {
                        var8 = 1594221608;
                        var8 = cX.am(var8, 581872621);
                     }
                     continue;
                  case 115781983:
                     var10000 = 0;
                     var8 = 1121619915;
                     var8 = cX.aA(var8, -145979083);
                     break;
                  case 115781984:
                     if (this.a.Y(this.b)) {
                        var8 = -136967880;
                        var8 = cX.aq(var8, -136345150);
                     } else {
                        var8 = 967942584;
                        var8 = cX.ap(var8, 2064593647);
                     }
                     continue;
                  case 115781985:
                     this.a.ab.a(this.b.player.age);
                     var8 = (
                           808379005 * (-414808255) * (-1747044607) * -852791745
                              ^ -1962701257
                        )
                        - (-647437738);
                     continue;
                  case 115781986:
                     this.a.X = (boolean)(1);
                     this.a.Y += 1;
                     return;
                  case 115781987:
                     vS.s((boolean)((int)258119327L ^ true), false, Double.longBitsToDouble(Long.parseUnsignedLong("7atao7h3j15jg", 32) ^ 3852082072200975984L));
                     var8 = 1417090027;
                     var8 = cX.l(var8, -21700195);
                     continue;
                  case 115781988:
                     if (this.a.P > 0) {
                        var8 = Math.max(383193437, -123112985) / 7
                           + (61040070);
                     } else {
                        var8 = Math.max(-303512538 / (14) - 558213816, -579927295)
                              * (2054633243)
                           + 1010295312;
                     }
                     continue;
                  case 115781989:
                     var10000 = 1;
                     var8 = (1121619915) * -462858667 - 819923622 + 313966509
                        ^ 1656746027;
                     break;
                  case 115781990:
                     int[] var3 = pG.Z(this.a.E, this.a.P, this.a.Q, this.b.player.getYaw());
                     if (this.a.L) {
                        var8 = (-66748003 ^ -334209460 ^ 2120801841)
                              / (3)
                           - -1895874812;
                     } else {
                        var8 = 637727680;
                        var8 = cX.ar(var8, 1624601292);
                     }

                     label428:
                     while (true) {
                        switch (var8) {
                           case -1781284454:
                              var10000 = 0;
                              var8 = 109443275;
                              var8 = cX.au(var8, -1632014081);
                              break label428;
                           case -1781284453:
                              return;
                           case -1781284452:
                           default:
                              if (var3[0] > 0) {
                                 var8 = 11381031;
                                 var8 = cX.as(var8, 482610494);
                              } else {
                                 var8 = (
                                       Math.max((637727680) * -1950736113 ^ 276648383, 456894556)
                                          ^ 1490053892
                                    )
                                    - -1374158402;
                              }
                              break;
                           case -1781284451:
                              var10000 = 1;
                              var8 = 109443275;
                              var8 = cX.at(var8, -1088460602);
                              break label428;
                        }
                     }

                     int var4;
                     PlayerInput var10001;
                     switch (var8) {
                        case -2069976178:
                        default:
                           var4 = var10000;
                           this.b.player.setSprinting((boolean)var4);
                           this.a.K += 1;
                           this.a.ad += 1;
                           var10001 = new PlayerInput;
                           if (var3[0] > 0) {
                              var8 = (
                                    Math.max(349149113 ^ 993296011, -1394020057)
                                       ^ -1364186101
                                 )
                                 + 2092625194
                                 + (988982661);
                           } else {
                              var8 = ((-542279011) + (1841915966) ^ -869050438)
                                 - 1212962168;
                           }
                           break;
                        case -2069976177:
                           uJ.g(
                              Double.longBitsToDouble(Long.parseUnsignedLong("36bpv7ejl343u", 32) ^ 927529573704372350L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("di65vsrbc9t0o", 32) ^ -7414965788298906600L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6rjb6kk3sjvta", 32) ^ 5926005543675756458L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6j900gmp2psbc", 32) ^ -3002774477329338004L)
                           );
                           return;
                     }

                     int var10003;
                     label367:
                     while (true) {
                        switch (var8) {
                           case 955867112:
                           default:
                              var10003 = 1;
                              var8 = 670820215 - 581365440 ^ 821377963;
                              break label367;
                           case 955867113:
                              var10003 = 0;
                              var8 = 670820215 - 581365440 ^ 821377963;
                              break label367;
                           case 955867114:
                              kx.p(
                                 2,
                                 -0.5,
                                 -12284,
                                 -1,
                                 1
                              );
                              var8 = 456737894;
                              var8 = cX.m(var8, 1331301253);
                        }
                     }

                     while (true) {
                        int var10004;
                        switch (var8) {
                           case 899793690:
                              var10004 = 0;
                              var8 = Math.max(-971379043 ^ -2102019302, 187402047)
                                 + -690040278;
                              break;
                           case 899793691:
                              var10004 = 1;
                              var8 = Math.max(-971379043 ^ -2102019302, 187402047)
                                 + (-690040278);
                              break;
                           case 899793692:
                           default:
                              if (var3[0] < 0) {
                                 var8 = (
                                          ((-1840646604) + 25646346) * (247592511)
                                             ^ -672986964
                                       )
                                       + -702884422
                                    ^ 338240947;
                              } else {
                                 var8 = 141670012
                                    - (1399035460)
                                    + 47746841
                                    + (2109412297);
                              }
                              continue;
                           case 899793693:
                              throw null;
                        }

                        int var10005;
                        label359:
                        while (true) {
                           switch (var8) {
                              case 462104494:
                                 var10005 = 0;
                                 var8 = (-874667599) - (-1788138018) ^ 1605068455;
                                 break label359;
                              case 462104495:
                                 var10005 = 1;
                                 var8 = -874667599;
                                 var8 = cX.aw(var8, 2113924276);
                                 break label359;
                              case 462104496:
                                 jV.e(
                                    2.0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8lchg07an4i50", 32) ^ -3824910674086967136L),
                                    Float.intBitsToFloat(1073741824)
                                 );
                                 var8 = ((1328757714) + (481447374) ^ -582509940) - -386237471;
                                 break;
                              case 462104497:
                              default:
                                 if (var3[1] > 0) {
                                    var8 = 894561822;
                                    var8 = cX.av(var8, 1445581172);
                                 } else {
                                    var8 = Math.max(-1492113867, 1355487233) + -893382739;
                                 }
                           }
                        }

                        int var10006;
                        label355:
                        while (true) {
                           switch (var8) {
                              case 1775834482:
                                 var10006 = 0;
                                 var8 = Math.max(1837113347, 770331298) + -2044427771;
                                 break label355;
                              case 1775834483:
                                 var10006 = 1;
                                 var8 = 1837113347;
                                 var8 = cX.ax(var8, -2037766455);
                                 break label355;
                              case 1775834484:
                              default:
                                 if (var3[1] < 0) {
                                    var8 = Math.max((-1932367561) - -1001672412, 1710150204)
                                       - 2031229683
                                       + -888764250
                                       - 1309289084;
                                 } else {
                                    var8 = (1258648090) * 771460455 / 12
                                       ^ -1848487534;
                                 }
                                 break;
                              case 1775834485:
                                 sO.c(
                                    0,
                                    2,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bppuhndk7id14", 32) ^ -9000494727434783708L)
                                 );
                                 ci.v(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("4oagaaug6bff8", 32) ^ -875375806100685336L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5i3hu5mo5sm5u", 32) ^ 7421437601906579646L),
                                    10.0,
                                    Float.intBitsToFloat(0),
                                    Float.intBitsToFloat(1056964608),
                                    100.0
                                 );
                                 var8 = (-774537320) + (-517388019) + (-2092541033);
                           }
                        }

                        switch (var8) {
                           case -207314425:
                              throw null;
                           case -207314424:
                           default:
                              var10001./* $VF: Unable to resugar constructor */<init>(
                                 (boolean)var10003,
                                 (boolean)var10004,
                                 (boolean)var10005,
                                 (boolean)var10006,
                                 (boolean)(0),
                                 (boolean)(0),
                                 (boolean)var4
                              );
                              this.setState(var10001, pG.ag(var3[1], var3[0]));
                              return;
                        }
                     }
               }

               int var9;

               var8 = switch (var8) {
                  case 608523588 -> throw null;
                  default -> {
                     var9 = var10000;
                     if (var1 != 0) {
                        yield (-2067357528) - -1851077044 + (360944398);
                     } else {
                        var8 = 1647713499;
                        yield cX.aB(var8, -909898858);
                     }
                  }
               };

               label415:
               while (true) {
                  switch (var8) {
                     case 144663914:
                     default:
                        if (this.a.P < 0) {
                           var8 = -919403605;
                           var8 = cX.n(var8, -1386412178);
                        } else {
                           var8 = 1647713499;
                           var8 = cX.aC(var8, 574063235);
                        }
                        break;
                     case 144663915:
                        var10000 = 0;
                        var8 = 1971064486;
                        var8 = cX.p(var8, 1519811484);
                        break label415;
                     case 144663917:
                        GrimCombatCoordinator.serverAttackProgress();
                        iC.B(
                           Double.longBitsToDouble(Long.parseUnsignedLong("6h02surrveb2o", 32) ^ 2943486047255211096L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("h2s2te98hn2t", 32) ^ 5227415740780960861L),
                           1,
                           4,
                           1,
                           31,
                           13,
                           15
                        );
                     case 144663916:
                        var10000 = 1;
                        var8 = 1971064486;
                        var8 = cX.o(var8, 1677175222);
                        break label415;
                  }
               }

               int var10;

               var8 = switch (var8) {
                  case 2013770344 -> throw null;
                  default -> {
                     var10 = var10000;
                     if (var1 != 0) {
                        var8 = -430755633;
                        yield cX.q(var8, -1740757958);
                     } else {
                        yield Math.max(
                                 1493503415 * (979041173),
                                 -1651149290
                              )
                              + -1562682687
                           ^ 1464897839;
                     }
                  }
               };

               while (true) {
                  switch (var8) {
                     case -121351575:
                        FluidWork.configure(
                           (boolean)((int)1834041231L ^ true), (boolean)(1), (boolean)(1)
                        );
                        return;
                     case -121351574:
                        var10000 = 1;
                        var8 = Math.max(1562190365, -2078214284) * (2013819025)
                           - 1265944397;
                        break;
                     case -121351573:
                        var10000 = 0;
                        var8 = 1562190365;
                        var8 = cX.s(var8, -973128360);
                        break;
                     case -121351572:
                     default:
                        if (this.a.L) {
                           var8 = -1384512502;
                           var8 = cX.r(var8, -19089413);
                        } else {
                           var8 = Math.max(1493503415 * (979041173), -1651149290)
                                 + -1562682687
                              ^ 1464897839;
                        }
                        continue;
                  }

                  int var5;
                  switch (var8) {
                     case -639616224:
                     default:
                        var5 = var10000;
                        if (var1 != 0) {
                           var8 = 2046456241;
                           var8 = cX.t(var8, -1219303171);
                        } else {
                           var8 = Math.max(-1165204737, -519444369) ^ -336030267;
                        }
                        break;
                     case -639616223:
                        uJ.h(
                           5,
                           0,
                           -4,
                           8,
                           10,
                           3,
                           (boolean)((int)154547208L ^ true)
                        );
                        return;
                  }

                  label405:
                  while (true) {
                     switch (var8) {
                        case 183598506:
                           var10000 = 0;
                           var8 = 1896370294;
                           var8 = cX.v(var8, -308884583);
                           break label405;
                        case 183598507:
                        default:
                           if (this.a.M) {
                              var8 = -1360255004;
                              var8 = cX.u(var8, 1229474171);
                           } else {
                              var8 = Math.max(-1165204737, -519444369) ^ -336030267;
                           }
                           break;
                        case 183598508:
                           tj.g(100, 2);
                        case 183598509:
                           var10000 = 1;
                           var8 = Math.max(Math.max(1896370294, -1289874101), -1331496149)
                                 / (13)
                              + 1513717502
                              + -916206317;
                           break label405;
                     }
                  }

                  while (true) {
                     switch (var8) {
                        case 743385823:
                        default:
                           int var6 = var10000;
                           if (var1 != 0) {
                              var8 = -1355542538;
                              var8 = cX.w(var8, 1309507410);
                           } else {
                              var8 = Math.max(
                                    Math.max((-736899645) / (13), -1653288492),
                                    -1145766700
                                 )
                                 - -1933733098;
                           }

                           label395:
                           while (true) {
                              switch (var8) {
                                 case 1877048508:
                                    var10000 = 1;
                                    var8 = 511766159;
                                    var8 = cX.y(var8, 1612593378);
                                    break label395;
                                 case 1877048509:
                                    mu.a();
                                    iC.h(
                                       1000,
                                       -4,
                                       0,
                                       0,
                                       13601,
                                       -1
                                    );
                                    var8 = -1827853209;
                                    var8 = cX.W(var8, -1887658672);
                                    break;
                                 case 1877048510:
                                    var10000 = 0;
                                    var8 = Math.max(511766159, -1988584591) + (-1671139852);
                                    break label395;
                                 case 1877048511:
                                 default:
                                    if (this.a.N) {
                                       var8 = -566017651;
                                       var8 = cX.x(var8, 1478462134);
                                    } else {
                                       var8 = Math.max(
                                             Math.max((-736899645) / 13, -1653288492),
                                             -1145766700
                                          )
                                          - -1933733098;
                                    }
                              }
                           }

                           int var7;
                           switch (var8) {
                              case -1159373694:
                                 throw null;
                              case -1159373693:
                              default:
                                 var7 = var10000;
                                 if (var1 != 0) {
                                    var8 = -1791072451;
                                    var8 = cX.A(var8, -870704751);
                                 } else {
                                    var8 = 866780887;
                                    var8 = cX.z(var8, -18685150);
                                 }
                           }

                           label391:
                           while (true) {
                              oH var114;
                              switch (var8) {
                                 case -1730578843:
                                    if (var1 != 0) {
                                       var8 = 329981587;
                                       var8 = cX.I(var8, 1935241787);
                                    } else {
                                       var8 = 1226627178;
                                       var8 = cX.H(var8, -1061194317);
                                    }
                                    continue;
                                 case -1730578842:
                                    jk.i(
                                       -11.0,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("cg9guobqrti4", 32) ^ 450695271231125060L),
                                       Float.intBitsToFloat(1073741824)
                                    );
                                    vE.p(1, 1, -2);
                                    var8 = Math.max((1002093912) - (1310575033), 1835170005)
                                       - (317130066)
                                       + 114593606;
                                    continue;
                                 case -1730578841:
                                    this.a.U(this.b);
                                    this.a.F = this.a.V;
                                    this.a.G = pG.af(this.a.V, this.a.E);
                                    this.a.H = (boolean)(1);
                                    this.b.player.setYaw(this.a.G);
                                    this.b.player.setSprinting((boolean)var5);
                                    this.a.K += 1;
                                    if (var6 != 0) {
                                       var8 = Math.max(Math.max(-1379002996, -550189840), 450403458)
                                             + (-345844988)
                                             + -628986476
                                          ^ 2019863409;
                                    } else {
                                       var8 = 1226627178;
                                       var8 = cX.J(var8, 1520977629);
                                    }
                                    continue;
                                 case -1730578840:
                                 default:
                                    var114 = this.a.ab;
                                    if (var2 != null) {
                                       var8 = 151048101;
                                       var8 = cX.B(var8, 209709388);
                                    } else {
                                       var8 = Math.max(Math.max(-129831686, -1028313626), 1105722688)
                                             * -73345945
                                          - (-320390056);
                                    }
                                    break;
                                 case -1730578839:
                                    this.a.R = (boolean)(1);
                                    this.a.T = 0;
                                    var8 = (1226627178) * (-452698275) ^ -274169112;
                                    continue;
                                 case -1730578838:
                                    PlayerInput var115 = new PlayerInput;
                                    if (var1 != 0) {
                                       var8 = Math.max(976673551 * 358496149, -1964379063)
                                          - (-125475173)
                                          + (421195476);
                                    } else {
                                       var8 = -1738355357;
                                       var8 = cX.M(var8, -1896761827);
                                    }

                                    while (true) {
                                       int var117;
                                       switch (var8) {
                                          case 1981104371:
                                             var117 = 0;
                                             var8 = 385613638 / (16) ^ 1305322536;
                                             break;
                                          case 1981104372:
                                          default:
                                             if (this.a.Q > 0) {
                                                var8 = -137987682 * 386206233 - 253938552;
                                             } else {
                                                var8 = Math.max(-1738355357 + -1022626767, 831623366)
                                                      * 1659250787
                                                      / (5)
                                                   + 1776265243;
                                             }
                                             continue;
                                          case 1981104373:
                                             throw null;
                                          case 1981104374:
                                             var117 = 1;
                                             var8 = 385613638;
                                             var8 = cX.N(var8, -579721025);
                                       }

                                       while (true) {
                                          int var118;
                                          switch (var8) {
                                             case 1285692376:
                                                return;
                                             case 1285692377:
                                                var118 = 1;
                                                var8 = -974762753;
                                                var8 = cX.Q(var8, 1161747904);
                                                break;
                                             case 1285692378:
                                                var118 = 0;
                                                var8 = -974762753;
                                                var8 = cX.R(var8, 552725992);
                                                break;
                                             case 1285692379:
                                                if (this.a.Q < 0) {
                                                   var8 = 748048128;
                                                   var8 = cX.P(var8, 513762716);
                                                } else {
                                                   var8 = -1003190650 ^ 583338658 ^ -1437362178;
                                                }
                                                continue;
                                             case 1285692380:
                                             default:
                                                if (var1 != 0) {
                                                   var8 = -932085940;
                                                   var8 = cX.O(var8, -2021391481);
                                                } else {
                                                   var8 = -1003190650 ^ 583338658 ^ -1437362178;
                                                }
                                                continue;
                                          }

                                          while (true) {
                                             switch (var8) {
                                                case -1748432905:
                                                default:
                                                   var115./* $VF: Unable to resugar constructor */<init>(
                                                      (boolean)var9,
                                                      (boolean)var10,
                                                      (boolean)var117,
                                                      (boolean)var118,
                                                      (boolean)var6,
                                                      (boolean)var7,
                                                      (boolean)var5
                                                   );
                                                   if (var1 != 0) {
                                                      var8 = -616281097;
                                                      var8 = cX.T(var8, -1746403288);
                                                   } else {
                                                      var8 = 121593330;
                                                      var8 = cX.S(var8, -1802175689);
                                                   }

                                                   Vec2f var10002;
                                                   switch (var8) {
                                                      case -1778008376:
                                                         var10002 = Vec2f.ZERO;
                                                         var8 = (
                                                               Math.max(358163383, -1195182250)
                                                                  ^ 443585539
                                                            )
                                                            - (1504361931);
                                                         break;
                                                      case -1778008375:
                                                         return;
                                                      case -1778008374:
                                                      default:
                                                         var10002 = pG.ag(this.a.Q, this.a.P);
                                                         var8 = 358163383;
                                                         var8 = cX.U(var8, -1287550781);
                                                   }

                                                   switch (var8) {
                                                      case -1249969688:
                                                         ul.d(
                                                            1, 0, 2
                                                         );
                                                      case -1249969687:
                                                      default:
                                                         this.setState(var115, var10002);
                                                         return;
                                                   }
                                                case -1748432904:
                                                   py.o(0);
                                                   eH.a();
                                                   var8 = (
                                                            -1735533287 - -1120017023 + (-1531173390)
                                                               ^ 2091382629
                                                         )
                                                         - (353150999)
                                                      ^ 1185453070;
                                             }
                                          }
                                       }
                                    }
                                 case -1730578837:
                                    if (this.a.h().c() == com.nnpg.aliceclient.access.b.b.d) {
                                       var8 = 129893439;
                                       var8 = cX.L(var8, -1147678016);
                                    } else {
                                       var8 = 1226627178;
                                       var8 = cX.K(var8, -620777143);
                                    }
                                    continue;
                                 case -1730578836:
                                    this.a.Z = true;
                                    this.a.aa += 1;
                                    this.b.player.setSprinting(false);
                                    this.setState(PlayerInput.DEFAULT, Vec2f.ZERO);
                                    return;
                              }

                              while (true) {
                                 int var116;
                                 switch (var8) {
                                    case -1121408922:
                                       var116 = 1;
                                       var8 = 1614942738;
                                       var8 = cX.E(var8, 249165281);
                                       break;
                                    case -1121408921:
                                    default:
                                       if (var2.sneak()) {
                                          var8 = 312168435;
                                          var8 = cX.D(var8, -25684906);
                                       } else {
                                          var8 = -129831686;
                                          var8 = cX.C(var8, 1650549560);
                                       }
                                       continue;
                                    case -1121408920:
                                       var116 = 0;
                                       var8 = 1614942738
                                          - (-1824651556)
                                          + -1751277495
                                          - (-781554236);
                                       break;
                                    case -1121408919:
                                       return;
                                 }

                                 switch (var8) {
                                    case -1825096261:
                                    default:
                                       if (var114.b((boolean)var116, (boolean)var7, this.b.player.age)) {
                                          var8 = -934032416;
                                          var8 = cX.G(var8, 990768131);
                                       } else {
                                          var8 = 866780887;
                                          var8 = cX.F(var8, -2083673002);
                                       }
                                       continue label391;
                                    case -1825096260:
                                       ci.p(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5757euotofn3p", 32) ^ 1422837273623780473L),
                                          100.0,
                                          1.0,
                                          Float.intBitsToFloat(1073741824),
                                          0.0F,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5dldcs5q2v4h3", 32) ^ 7576652032437621283L)
                                       );
                                       ny.w(
                                          false,
                                          (boolean)(1),
                                          (boolean)(0),
                                          (boolean)((int)1971492230L ^ true),
                                          (boolean)(1),
                                          Float.intBitsToFloat(1056964608)
                                       );
                                       return;
                                 }
                              }
                           }
                        case 743385824:
                           vS.w((boolean)((int)1400420158L ^ true), true, (boolean)((int)417218226L ^ true));
                           ct.f(100, -2, 2);
                           var8 = 1577340423;
                           var8 = cX.V(var8, -1217607919);
                     }
                  }
               }
            }
         }
      }
   }

}
