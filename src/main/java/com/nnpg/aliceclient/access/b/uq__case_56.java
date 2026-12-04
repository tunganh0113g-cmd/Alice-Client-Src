package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.proxy.Proxy;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class uq {
   private static final double a = 4.5;
   private static final double b = 2.0E-4;
   private static final double c = 1.0E-7;
   private static final double d = Math.ulp(Double.longBitsToDouble(Long.parseUnsignedLong("31b85ojucb1dn", 32) ^ 8201505708269995447L))
      * Double.longBitsToDouble(Long.parseUnsignedLong("4ril7l416po4d", 32) ^ 993791012120617101L);
   private static final double e = Math.ulp(Float.intBitsToFloat(1065353216));
   private static final double[] f;
   private static final double g = 0.4;
   private static final double h = 1.62;
private uq() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static double a() {
      int var2 = (-1747467121 - -2062743875 ^ 620793569)
         + -1252485671
         + 1721104458
         + (-416666562);

      while (true) {
         label89: {
            label88:
            while (true) {
               switch (var2) {
                  case 987950481:
                     var2 = (1161626678) * (835327183) - (-1433265603) ^ -2074711809;
                     break;
                  case 987950482:
                     return Double.longBitsToDouble(Long.parseUnsignedLong("27t7ut4ul7vc6", 32) ^ 7198721332108066182L);
                  case 987950483:
                     label94: {
                        double var0;
                        try {
                           var0 = C.a.player.getBlockInteractionRange();
                           if (!(var0 > Double.longBitsToDouble(Long.parseUnsignedLong("9a8r5pr5r5cj", 32) ^ 335829533584102803L))) {
                              break label94;
                           }
                        } catch (Exception var6) {
                           var2 = 1179570844;
                           var2 = nF.E(var2, 1174022446);
                           switch (var2) {
                              case 991414901:
                              default:
                                 break label89;
                              case 991414902:
                                 break label88;
                           }
                        }

                        var2 = 2108601327;
                        var2 = nF.B(var2, 803712137);

                        label78:
                        while (true) {
                           switch (var2) {
                              case 1901134980:
                              default:
                                 try {
                                    if (!Double.isFinite(var0)) {
                                       break label78;
                                    }
                                 } catch (Exception var5) {
                                    var2 = 1179570844;
                                    var2 = nF.E(var2, 1174022446);
                                    switch (var2) {
                                       case 991414901:
                                       default:
                                          break label89;
                                       case 991414902:
                                          break label88;
                                    }
                                 }

                                 var2 = Math.max(657849281, 492713367) / (8)
                                    + (-1078233541)
                                    - (1397829934);
                                 break;
                              case 1901134981:
                                 double var10000;
                                 try {
                                    var10000 = var0;
                                 } catch (Exception var3) {
                                    var2 = 1179570844;
                                    var2 = nF.E(var2, 1174022446);
                                    switch (var2) {
                                       case 991414901:
                                       default:
                                          break label89;
                                       case 991414902:
                                          break label88;
                                    }
                                 }

                                 var2 = 1888880005;
                                 var2 = nF.C(var2, 989901811);

                                 while (true) {
                                    switch (var2) {
                                       case -1326134825:
                                          GameJoinedEvent.get();
                                          var2 = 534365106;
                                          var2 = nF.y(var2, 1542509575);
                                          break;
                                       case -1326134824:
                                       default:
                                          return var10000;
                                    }
                                 }
                              case 1901134982:
                                 FreecamBridge.hidesHands();
                                 FreecamBridge.y(Float.intBitsToFloat(0));
                                 return qN.i(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("dbdkuho56qpd2", 32) ^ 7657982549287593378L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("a0oqqi3bcc92i", 32) ^ 2270758215249962066L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("34roial8p6lun", 32) ^ 8235696501227214807L)
                                 );
                           }
                        }

                        var2 = Math.max(332904186, 758694496) ^ 400175089;
                        break;
                     }

                     var2 = 332904186;
                     var2 = nF.A(var2, -1850108901);
                     break;
                  case 987950484:
                  default:
                     label66: {
                        try {
                           if (C.a.player == null) {
                              break label66;
                           }
                        } catch (Exception var4) {
                           var2 = 1179570844;
                           var2 = nF.E(var2, 1174022446);
                           switch (var2) {
                              case 991414901:
                              default:
                                 break label89;
                              case 991414902:
                                 break label88;
                           }
                        }

                        var2 = -1786976647 + 245297047 + (-1765337213);
                        break;
                     }

                     var2 = 332904186;
                     var2 = nF.z(var2, -116022715);
                     break;
                  case 987950485:
                     throw null;
               }
            }

            gC.c(4714, 64, 8);
         }

         var2 = 1161626678;
         var2 = nF.D(var2, -65446753);
      }
   }

   public static boolean b(BlockPos var0, Direction var1) {
      int var8 = -571395533;
      var8 = nF.am(var8, 1167575315);

      while (true) {
         switch (var8) {
            case -1031389567:
               if (C.a.world == null) {
                  var8 = ((-173047776) / (5) - -1842933362 + 133045789)
                        / 10
                     - (1225526522);
               } else {
                  var8 = 1074681419;
                  var8 = nF.ak(var8, 90634575);
               }
               break;
            case -1031389566:
               cb.b(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5chsl8pu08is9", 32) ^ 6217101940569164681L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e3kjo88ai97dg", 32) ^ -6806214186622476880L)
               );
               var8 = 1888484874;
               var8 = nF.ah(var8, -1164816672);
               break;
            case -1031389565:
            default:
               if (C.a.player != null) {
                  var8 = -348178873;
                  var8 = nF.aj(var8, 550188702);
               } else {
                  var8 = -173047776;
                  var8 = nF.ai(var8, -1490476559);
               }
               break;
            case -1031389564:
               double var2 = C.a.player.getX();
               double var4 = C.a.player.getY();
               double var6 = C.a.player.getZ();
               if (!d(var2, var4, var6, var0, var1)) {
                  var8 = (-1590664653 + -1633125489) / (14)
                     - (1533900119)
                     + (1065713797);
               } else {
                  var8 = 805028833 / 2 ^ -10852020;
               }

               int var10000;
               switch (var8) {
                  case -391673669:
                  default:
                     var10000 = 1;
                     var8 = (Math.max(1915435941, -841519730) - 1612868107)
                           / 16
                           / 15
                        ^ 1777223576;
                     break;
                  case -391673668:
                     var10000 = 0;
                     var8 = 1915435941;
                     var8 = nF.al(var8, 886818928);
                     break;
                  case -391673667:
                     throw null;
               }

               switch (var8) {
                  case 1778219778:
                     throw null;
                  case 1778219779:
                  default:
                     return (boolean)var10000;
               }
            case -1031389563:
               return (boolean)((int)-1617004722L ^ true);
         }
      }
   }

   public static boolean c(BlockPos var0, Direction var1, Vec3d var2, float var3, float var4) {
      int var24 = -809389767;
      var24 = nF.u(var24, -1876787579);

      while (true) {
         switch (var24) {
            case -185583576:
               Proxy.Status.values();
               jI.l((boolean)((int)-1475435905L ^ true), (boolean)(0), -8);
               var24 = -1462030508;
               var24 = nF.a(var24, 1200258612);
               break;
            case -185583575:
               cG.i("GATE", var0, "face=" + var1 + " cursor=" + var2 + " yaw=" + var3 + " pitch=" + var4);
               var24 = -1621967971;
               var24 = nF.c(var24, 625602744);
               break;
            case -185583574:
               if (C.a.player != null) {
                  var24 = -438591035 / (6) ^ 257204954;
               } else {
                  var24 = (1073510675) + (-13739190) - (1245355058);
               }
               break;
            case -185583573:
               return (boolean)((int)2118573155L ^ true);
            case -185583572:
               double var5 = C.a.player.getX();
               double var7 = C.a.player.getY();
               double var9 = C.a.player.getZ();
               double var11 = var2.x - var0.getX();
               double var13 = var2.y - var0.getY();
               double var15 = var2.z - var0.getZ();
               if (!(var11 < -d)) {
                  var24 = (
                        Math.max((1588884431) + (-176497572), -1711024663)
                              * (516681387)
                           ^ -1898618993
                     )
                     - (-1760515452);
               } else {
                  var24 = -1233100791 - -781249766 ^ 651125337;
               }

               while (true) {
                  switch (var24) {
                     case -1008849232:
                        if (!(var11 > Double.longBitsToDouble(Long.parseUnsignedLong("ble21414fo1cb", 32) ^ -8842746261422733941L) + e)) {
                           var24 = 1520145419 * (428413167)
                                 + 1751028552
                                 + (-24963325)
                              ^ -946160092;
                        } else {
                           var24 = -1233100791 - -781249766 ^ 651125337;
                        }
                        break;
                     case -1008849231:
                        double var17 = a()
                           + Math.hypot(
                              Double.longBitsToDouble(Long.parseUnsignedLong("25uheu52rbe52", 32) ^ 2148243495069547407L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("elh6ep93bltkh", 32) ^ -3031212645578000964L)
                           );
                        double[] var19 = f;
                        int var20 = var19.length;
                        int var21 = 0;
                        var24 = Math.max((1727157599) - (-1203524687), 2007430185)
                           - (1711036408)
                           + 629908904;

                        label119:
                        while (true) {
                           double var22;
                           switch (var24) {
                              case 926302679:
                                 var22 = var19[var21];
                                 if (j(var5, var7 + var22, var9, var0, var17)) {
                                    var24 = Math.max(
                                             (1209526043) * -1906684719 ^ -501614986,
                                             1051399902
                                          )
                                          * 987415793
                                       ^ 648047803;
                                 } else {
                                    var24 = 1748725271;
                                    var24 = nF.m(var24, 641817025);
                                 }
                                 break;
                              case 926302680:
                                 throw null;
                              case 926302681:
                              default:
                                 if (var21 < var20) {
                                    var24 = 562183946;
                                    var24 = nF.l(var24, 1160098298);
                                 } else {
                                    var24 = 2092100022;
                                    var24 = nF.k(var24, 293450349);
                                 }
                                 continue;
                              case 926302682:
                                 boolean var25 = l(var5, var7, var9, var0);
                                 if (!var25) {
                                    var24 = Math.max(
                                             1514228438 - 1314035583,
                                             -458226410
                                          )
                                          * (-535296183)
                                       + (-1401906220);
                                 } else {
                                    var24 = 338626136;
                                    var24 = nF.q(var24, 696775094);
                                 }

                                 while (true) {
                                    switch (var24) {
                                       case -1970200416:
                                          if (!f(var5, var7, var9, var0, var3, var4)) {
                                             var24 = -1184314448 * (1803779179) + 2114633233;
                                          } else {
                                             var24 = 1294016880 + (1228407515) - -1469889783
                                                ^ 2073913920
                                                ^ 486124454;
                                          }
                                          break;
                                       case -1970200414:
                                          return cG.j(var0, "gate-face-plane", (boolean)(0));
                                       case -1970200413:
                                       default:
                                          if (d(var5, var7, var9, var0, var1)) {
                                             var24 = -1518723648;
                                             var24 = nF.s(var24, -1542755541);
                                          } else {
                                             var24 = 338626136;
                                             var24 = nF.r(var24, -617337071);
                                          }
                                          break;
                                       case -1970200412:
                                          return cG.j(var0, "gate-passed", (boolean)(1));
                                       case -1970200411:
                                          ol.s(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("2p313o617g9i0", 32) ^ 3209979948432893504L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("2k6j1klt70cl4", 32) ^ 7645530680766509732L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("a1m100j07k7nt", 32) ^ -2245009209463005443L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1pse8408ika01", 32) ^ 6697354160929122305L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("arf64el5r7sva", 32) ^ -1326094082200308758L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("eiublmgdafl7s", 32) ^ 6240148175100302588L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("e3d5gq85rbvhm", 32) ^ -2182925503181750730L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8qbeepdcua5o1", 32) ^ -3662043549200476415L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7tmgs7bsr33a1", 32) ^ -4527775435744768703L),
                                             -1
                                          );
                                       case -1970200415:
                                          return cG.j(var0, "gate-rotation-ray", (boolean)((int)248020038L ^ true));
                                       case -1970200410:
                                          if (!var25) {
                                             var24 = (297065602 + 971965013 ^ -450892964)
                                                   * -1438178453
                                                + -1626882425;
                                          } else {
                                             var24 = 1294016880;
                                             var24 = nF.t(var24, 36965075);
                                          }
                                    }
                                 }
                           }

                           while (true) {
                              switch (var24) {
                                 case -415362493:
                                    nJ.e(5);
                                    return (boolean)py.H(2, 7);
                                 case -415362492:
                                    var21++;
                                    var24 = 1727157599;
                                    var24 = nF.p(var24, 1793545095);
                                    continue label119;
                                 case -415362491:
                                 default:
                                    var24 = Math.max(
                                          661595779 + (-536842189)
                                             ^ -1111576627,
                                          211680129
                                       )
                                       + (714622553);
                                    continue label119;
                                 case -415362490:
                                    return cG.j(var0, "gate-reach", (boolean)((int)-1723451800L ^ true));
                                 case -415362489:
                                    if (var22 == f[f.length - 1]) {
                                       var24 = -1162592837;
                                       var24 = nF.o(var24, -1405484690);
                                    } else {
                                       var24 = -1888444433;
                                       var24 = nF.n(var24, -1529015747);
                                    }
                              }
                           }
                        }
                     case -1008849230:
                     default:
                        if (!(var13 < -d)) {
                           var24 = 1755259580;
                           var24 = nF.f(var24, -462571793);
                        } else {
                           var24 = -1233100791 - (-781249766) ^ 651125337;
                        }
                        break;
                     case -1008849229:
                        if (var15 > Double.longBitsToDouble(Long.parseUnsignedLong("9a6q7omokrhr4", 32) ^ -6130727553326004380L) + e) {
                           var24 = (-1233100791) - -781249766 ^ 651125337;
                        } else {
                           var24 = -823079136 / (7) + -891266498;
                        }
                        break;
                     case -1008849228:
                        if (!(var13 > 1.0 + e)) {
                           var24 = 1378912796;
                           var24 = nF.j(var24, 1611380315);
                        } else {
                           var24 = -1233100791;
                           var24 = nF.i(var24, 2077104380);
                        }
                        break;
                     case -1008849227:
                        if (!(var15 < -d)) {
                           var24 = -895981641;
                           var24 = nF.h(var24, -1436368015);
                        } else {
                           var24 = -1233100791;
                           var24 = nF.g(var24, -80701469);
                        }
                        break;
                     case -1008849226:
                        return cG.j(var0, "gate-cursor", (boolean)(0));
                     case -1008849225:
                        qk.p(Double.longBitsToDouble(Long.parseUnsignedLong("f96v02c76q62e", 32) ^ -3788688289051109298L));
                        return (boolean)((int)764061927L ^ true);
                  }
               }
            case -185583571:
               if (C.a.world == null) {
                  var24 = 1073510675;
                  var24 = nF.e(var24, 2012202645);
               } else {
                  var24 = 1363040101;
                  var24 = nF.d(var24, 821590212);
               }
               break;
            case -185583570:
            default:
               if (cG.g()) {
                  var24 = 1875392357;
                  var24 = nF.b(var24, 430826158);
               } else {
                  var24 = -1621967971 / (12) * -1247593481
                     + -102567209
                     + (-1136196923)
                     + -1529799863;
               }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean d(double var0, double var2, double var4, BlockPos var6, Direction var7) {
      int var33 = Math.max(-1347010769, -886223118)
            - 91703632
            - 1342650343
            + -738066874
         ^ -1677850232;

      while (true) {
         switch (var33) {
            case -766589560:
               VelocityPlusPlusBridge.shouldCancelLiquids();
               jA.m(
                  Float.intBitsToFloat(1065353216),
                  1,
                  10,
                  (boolean)(0),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(0),
                  (boolean)((int)1979126250L ^ true),
                  -1,
                  -1,
                  (boolean)((int)-1852251327L ^ true),
                  Float.intBitsToFloat(1086324736)
               );
               return ln.v(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ba6gcsgeafu3d", 32) ^ -785301011149883283L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8kgpqu2f7sose", 32) ^ -3872186449482849394L)
               );
            case -766589559:
            default:
               if (m(var6)) {
                  var33 = -966207839 / 3 / 7 + (-720579661);
               } else {
                  var33 = Math.max(-901242532, 1252739359)
                     ^ -1228504102
                     ^ 774049614;
               }
               break;
            case -766589558:
               return (boolean)(0);
            case -766589557:
               Box var8 = e(var6);
               double var9 = var8.minX;
               double var11 = var8.minY;
               double var13 = var8.minZ;
               double var15 = var8.maxX;
               double var17 = var8.maxY;
               double var19 = var8.maxZ;
               double var21 = var0 - Double.longBitsToDouble(Long.parseUnsignedLong("6ak6sagig6niv", 32) ^ 6519781481435307378L);
               double var23 = var0 + Double.longBitsToDouble(Long.parseUnsignedLong("rutt6r99r4kn", 32) ^ 3661861715643060666L);
               double var25 = var2
                  + Double.longBitsToDouble(Long.parseUnsignedLong("6bi35ridgb45b", 32) ^ 6490245911344318769L)
                  - Double.longBitsToDouble(Long.parseUnsignedLong("6uhrv486429rf", 32) ^ 5795369388359902274L);
               double var27 = var2
                  + Double.longBitsToDouble(Long.parseUnsignedLong("6t05jclmdr5s8", 32) ^ 5870821310269343332L)
                  + Double.longBitsToDouble(Long.parseUnsignedLong("1ngko9aq17gsa", 32) ^ 2659567618134868135L);
               double var29 = var4 - Double.longBitsToDouble(Long.parseUnsignedLong("3f8fvaiibl1a4", 32) ^ 615807558923765353L);
               double var31 = var4 + Double.longBitsToDouble(Long.parseUnsignedLong("5tspbehgrp45o", 32) ^ 7050699224033317781L);
               if (var23 - Double.longBitsToDouble(Long.parseUnsignedLong("1fg03rh46e75h", 32) ^ 3006948998794425337L) > var9) {
                  var33 = -1117937730;
                  var33 = nF.G(var33, -544945514);
               } else {
                  var33 = (595255715) + (-2011945031) + -1561479654;
               }

               while (true) {
                  int var10000;
                  switch (var33) {
                     case 1316798304:
                        var10000 = 1;
                        var33 = Math.max(
                              2041782007 - (1375090224) ^ 796803422, 1260150373
                           )
                           + 1468157617
                           + (-677347105);
                        break;
                     case 1316798305:
                        var10000 = 0;
                        var33 = Math.max(
                              (2041782007) - 1375090224 ^ 796803422, 1260150373
                           )
                           + (1468157617)
                           + -677347105;
                        break;
                     case 1316798306:
                        if (var31 < var19) {
                           var33 = -2067103288;
                           var33 = nF.V(var33, 1485211792);
                        } else {
                           var33 = -417671122;
                           var33 = nF.U(var33, -1824492986);
                        }
                        continue;
                     case 1316798307:
                        if (var25 + Double.longBitsToDouble(Long.parseUnsignedLong("cqm0ks5dukr99", 32) ^ -926964083669417375L) < var17) {
                           var33 = -1387115671;
                           var33 = nF.J(var33, -1290636923);
                        } else {
                           var33 = 595255715;
                           var33 = nF.I(var33, 886932552);
                        }
                        continue;
                     case 1316798308:
                        if (var23 < var15) {
                           var33 = 660102713;
                           var33 = nF.Y(var33, -1767425623);
                        } else {
                           var33 = 317651210;
                           var33 = nF.X(var33, 527864643);
                        }
                        continue;
                     case 1316798309:
                     default:
                        if (var21 + Double.longBitsToDouble(Long.parseUnsignedLong("agb5fofp583vg", 32) ^ -7613765966414438216L) < var15) {
                           var33 = (112276619) + (2006899279) + (-802377577);
                        } else {
                           var33 = 595255715;
                           var33 = nF.H(var33, -488592993);
                        }
                        continue;
                     case 1316798310:
                        var10000 = 1;
                        var33 = 2041782007;
                        var33 = nF.W(var33, -1602463601);
                        break;
                     case 1316798311:
                        throw new MatchException(null, null);
                     case 1316798312:
                        if (var29 > var13) {
                           var33 = 289257846 - -1027540483;
                        } else {
                           var33 = 2121044283;
                           var33 = nF.R(var33, 621300175);
                        }
                        continue;
                     case 1316798313:
                        if (var31 - Double.longBitsToDouble(Long.parseUnsignedLong("bi1v3h27hjg2m", 32) ^ -8683726807546630370L) > var13) {
                           var33 = 2139311676;
                           var33 = nF.L(var33, -66808869);
                        } else {
                           var33 = 595255715;
                           var33 = nF.K(var33, -1656514405);
                        }
                        continue;
                     case 1316798314:
                        return (boolean)(0);
                     case 1316798315:
                        var10000 = 0;
                        var33 = Math.max(2041782007 - (1375090224) ^ 796803422, 1260150373)
                           + 1468157617
                           + (-677347105);
                        break;
                     case 1316798316:
                        if (var21 > var9) {
                           var33 = 1744582310;
                           var33 = nF.aa(var33, 721713014);
                        } else {
                           var33 = -1502354030;
                           var33 = nF.Z(var33, -615430210);
                        }
                        continue;
                     case 1316798317:
                        if (var25 > var11) {
                           var33 = 189339804;
                           var33 = nF.ag(var33, -1512125461);
                        } else {
                           var33 = 1699109154;
                           var33 = nF.af(var33, -1693247461);
                        }
                        continue;
                     case 1316798318:
                        var10000 = 1;
                        var33 = Math.max(
                              2041782007 - 1375090224 ^ 796803422, 1260150373
                           )
                           + (1468157617)
                           + -677347105;
                        break;
                     case 1316798319:
                        var10000 = 0;
                        var33 = 2041782007;
                        var33 = nF.T(var33, 1373248632);
                        break;
                     case 1316798320:
                        C.e();
                        ny.u(
                           Double.longBitsToDouble(Long.parseUnsignedLong("avvsn852qv2o7", 32) ^ -1153036672985756921L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bveg57qp756s3", 32) ^ -9202537121738220669L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bktt1dir7tgeg", 32) ^ -398672553708699184L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("jb740alsomci", 32) ^ 5311120560700021138L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2to0qbq77bcfq", 32) ^ 1229511691691471354L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("acdonn4p0vvq7", 32) ^ -7361388981737488569L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fn51v1l8b4u9c", 32) ^ -4930246365642852052L),
                           9,
                           Float.intBitsToFloat(1092616192)
                        );
                        var33 = -927669128;
                        var33 = nF.F(var33, -1519039482);
                        continue;
                     case 1316798321:
                        if (var27 - Double.longBitsToDouble(Long.parseUnsignedLong("2vurhqomsmnt", 32) ^ 4541049526723737013L) > var11) {
                           var33 = Math.max(1385409852, -2077098725) - 68611545;
                        } else {
                           var33 = 595255715 + -2011945031 + (-1561479654);
                        }
                        continue;
                     case 1316798322:
                        if (var27 < var17) {
                           var33 = 951593060;
                           var33 = nF.ad(var33, 2109615270);
                        } else {
                           var33 = -858657272;
                           var33 = nF.ac(var33, 1572805638);
                        }
                        continue;
                     case 1316798323:
                        var10000 = 0;
                        var33 = Math.max(
                              (2041782007) - (1375090224) ^ 796803422,
                              1260150373
                           )
                           + 1468157617
                           + (-677347105);
                        break;
                     case 1316798324:
                        var10000 = 1;
                        var33 = 2041782007;
                        var33 = nF.ae(var33, 68948212);
                        break;
                     case 1316798325:
                        if (var29 + Double.longBitsToDouble(Long.parseUnsignedLong("b1qf9ja5pi2m4", 32) ^ -8173120282062117492L) < var19) {
                           var33 = 2048433522;
                           var33 = nF.M(var33, 1541151052);
                        } else {
                           var33 = (595255715) + (-2011945031) + (-1561479654);
                        }
                        continue;
                     case 1316798326:
                        switch (<unrepresentable>.a[var7.ordinal()]) {
                           case 1:
                              var33 = -1006998728;
                              var33 = nF.N(var33, -1028974722);
                              continue;
                           case 2:
                              var33 = 279879316;
                              var33 = nF.O(var33, 1884920761);
                              continue;
                           case 3:
                              var33 = -1383550645
                                    / (13)
                                    * -1159809121
                                    * (-1810846167)
                                 + 1117405224;
                              continue;
                           case 4:
                              var33 = 1069931581;
                              var33 = nF.P(var33, 693852802);
                              continue;
                           case 5:
                              var33 = (-931899239) / 16 + 1375042024;
                              continue;
                           case 6:
                              var33 = Math.max(
                                    Math.max((1683802190) + 1251521343, 1044180240),
                                    1314967035
                                 )
                                 + (1831282);
                              continue;
                           default:
                              var33 = -756150551;
                              var33 = nF.Q(var33, -780257993);
                              continue;
                        }
                     case 1316798327:
                        var10000 = 1;
                        var33 = Math.max(2041782007 - (1375090224) ^ 796803422, 1260150373)
                           + (1468157617)
                           + (-677347105);
                        break;
                     case 1316798328:
                        var10000 = 0;
                        var33 = Math.max(
                              (2041782007) - 1375090224 ^ 796803422, 1260150373
                           )
                           + 1468157617
                           + (-677347105);
                        break;
                     case 1316798329:
                        var10000 = 1;
                        var33 = 2041782007;
                        var33 = nF.S(var33, -920782274);
                        break;
                     case 1316798330:
                        var10000 = 0;
                        var33 = 2041782007;
                        var33 = nF.ab(var33, 1039451412);
                  }

                  switch (var33) {
                     case 2050960885:
                     default:
                        return (boolean)var10000;
                     case 2050960886:
                        iC.A(-8, 2, 0);
                        return bY.l(Double.longBitsToDouble(Long.parseUnsignedLong("4ogslil6cv28h", 32) ^ 893847519527667985L));
                  }
               }
         }
      }
   }

   private static Box e(BlockPos var0) {
      Box var1;
      double var5;
      double var7;
      double var9;
      double var11;
      double var13;
      double var15;
      int var23;
      var23 = -1977306377 - -126704630 + (-230980860);
      label50:
      switch (var23) {
         case -2081582607:
         default:
            var1 = new Box(
               var0.getX(),
               var0.getY(),
               var0.getZ(),
               var0.getX() + (1),
               var0.getY() + 1,
               var0.getZ() + (1)
            );
            BlockState var2 = C.a.world.getBlockState(var0);
            if (var2.isAir()) {
               var23 = -1562739930;
               var23 = nF.an(var23, 1974851681);
            } else {
               var23 = ((635697738) - -367635174 + 947223067) * -2019270453
                  ^ -1060973054;
            }

            switch (var23) {
               case 918759033:
               default:
                  return var1;
               case 918759034:
                  return R.ag(
                     Double.longBitsToDouble(Long.parseUnsignedLong("5gph58h931giq", 32) ^ -1759177629074668966L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3js3nehjfok4a", 32) ^ -8786391531172114294L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3frmemnofqdjo", 32) ^ -8638239754422503816L)
                  );
               case 918759035:
                  VoxelShape var3 = var2.getCollisionShape(C.a.world, var0);
                  if (var3.isEmpty()) {
                     var23 = ((2022930141) - -1716105947 - (-30978927) ^ 1704016735)
                           / 6
                        - (1173905517);
                  } else {
                     var23 = 648465186;
                     var23 = nF.ao(var23, -1891929249);
                  }

                  switch (var23) {
                     case -1517435397:
                        throw null;
                     case -1517435396:
                        Box var4 = var3.getBoundingBox().offset(var0);
                        var5 = Math.max(var4.minX, var0.getX());
                        var7 = Math.max(var4.minY, var0.getY());
                        var9 = Math.max(var4.minZ, var0.getZ());
                        var11 = Math.min(var4.maxX, var0.getX() + 1);
                        var13 = Math.min(var4.maxY, var0.getY() + 1);
                        var15 = Math.min(var4.maxZ, var0.getZ() + 1);
                        if (!(var5 >= var11)) {
                           var23 = 727768399;
                           var23 = nF.ap(var23, -287577697);
                        } else {
                           var23 = (
                                    (828450593) * (-691201549) * -1404945329
                                       - -180405148
                                 )
                                 * (-1716189643)
                              + (2092097137);
                        }
                        break label50;
                     case -1517435395:
                     default:
                        return var1;
                  }
            }
         case -2081582606:
            return R.ag(
               Double.longBitsToDouble(Long.parseUnsignedLong("5gph58h931giq", 32) ^ -1759177629074668966L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3js3nehjfok4a", 32) ^ -8786391531172114294L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3frmemnofqdjo", 32) ^ -8638239754422503816L)
            );
      }

      while (true) {
         switch (var23) {
            case 1218843709:
               return R.ag(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5gph58h931giq", 32) ^ -1759177629074668966L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3js3nehjfok4a", 32) ^ -8786391531172114294L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3frmemnofqdjo", 32) ^ -8638239754422503816L)
               );
            case 1218843710:
               return var1;
            case 1218843711:
               if (var9 >= var15) {
                  var23 = 828450593;
                  var23 = nF.ar(var23, -1058232406);
               } else {
                  var23 = (1050731422) + -1399371288 ^ -1549911610;
               }
               break;
            case 1218843712:
               return new Box(var5, var7, var9, var11, var13, var15);
            case 1218843713:
            default:
               if (!(var7 >= var13)) {
                  var23 = 1303617741;
                  var23 = nF.aq(var23, 1057391391);
               } else {
                  var23 = ((828450593) * (-691201549) * (-1404945329) - (-180405148))
                        * -1716189643
                     + 2092097137;
               }
         }
      }
   }

   private static boolean f(double var0, double var2, double var4, BlockPos var6, float var7, float var8) {
      int var17 = -732513594;
      var17 = nF.be(var17, -1345823084);
      switch (var17) {
         case -1737800519:
         default:
            Vec3d var9 = g(var7, var8);
            double var10 = a();
            double[] var12 = f;
            int var13 = var12.length;
            int var14 = 0;
            var17 = (1171370571 + -1306022456 ^ 1342147422)
               + -356188151
               - (-1538048918);

            label33:
            while (true) {
               switch (var17) {
                  case -25645334:
                     return (boolean)(0);
                  case -25645333:
                     double var15 = var12[var14];
                     if (h(var0, var2 + var15, var4, var9, var6, var10)) {
                        var17 = 334733298;
                        var17 = nF.bd(var17, 1625306767);
                     } else {
                        var17 = Math.max(1895002547, 1730182460) - (601670970);
                     }
                     break;
                  case -25645332:
                  default:
                     if (var14 < var13) {
                        var17 = 1488783043;
                        var17 = nF.bc(var17, -735374956);
                     } else {
                        var17 = 338437163;
                        var17 = nF.bb(var17, -708034479);
                     }
                     continue;
                  case -25645331:
                     return (boolean)fI.h(Long.parseUnsignedLong("6ear48cdjojn6", 32) ^ 7434145849287659236L);
               }

               while (true) {
                  switch (var17) {
                     case 1293331575:
                     default:
                        return (boolean)((int)1397546264L ^ true);
                     case 1293331576:
                        nQ.x(
                           Double.longBitsToDouble(Long.parseUnsignedLong("8nv39ivmhh06r", 32) ^ -3748004688640311077L),
                           -1,
                           3,
                           Double.longBitsToDouble(Long.parseUnsignedLong("c9dh8o9pqhsdj", 32) ^ -4272182380885118541L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("f6pn5f9k96u5", 32) ^ 548092441023257541L)
                        );
                        iC.a();
                        var17 = (
                                 (-1358552725) * 1763982505 + -1002838953
                                    ^ 1511513287
                              )
                              * -587582377
                           - (-1392992292);
                        break;
                     case 1293331577:
                        var14++;
                        var17 = (1171370571 + -1306022456 ^ 1342147422)
                           + (-356188151)
                           - -1538048918;
                        continue label33;
                  }
               }
            }
         case -1737800518:
            throw null;
      }
   }

   private static Vec3d g(float var0, float var1) {
      float var2 = var1 * Float.intBitsToFloat(1016003125);
      float var3 = -var0 * Float.intBitsToFloat(1016003125);
      float var4 = (float)Math.cos(var3);
      float var5 = (float)Math.sin(var3);
      float var6 = (float)Math.cos(var2);
      float var7 = (float)Math.sin(var2);
      return new Vec3d(var5 * var6, -var7, var4 * var6);
   }

   private static boolean h(double var0, double var2, double var4, Vec3d var6, BlockPos var7, double var8) {
      return i(
         var0,
         var2,
         var4,
         var6.x,
         var6.y,
         var6.z,
         var7.getX(),
         var7.getY(),
         var7.getZ(),
         var7.getX() + (1),
         var7.getY() + (1),
         var7.getZ() + 1,
         var8
      );
   }

   private static boolean i(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24
   ) {
      int var44 = Math.max(-1016141308, 1550482264) + 1826000276;

      while (true) {
         double var26;
         double var28;
         switch (var44) {
            case -918484756:
            default:
               if (var6 != Double.longBitsToDouble(Long.parseUnsignedLong("c3b7urhhru9f6", 32) ^ -4490934505875495450L)) {
                  var44 = Math.max(
                        Math.max(-18765405 - -803258828, -1066304390)
                           ^ -1535268178,
                        -1438250579
                     )
                     ^ 1661403456;
               } else {
                  var44 = 744084955;
                  var44 = nF.as(var44, -90551168);
               }
               continue;
            case -918484755:
               double var38 = Double.longBitsToDouble(Long.parseUnsignedLong("de30as4iceoqq", 32) ^ -1658438600678218918L) / var6;
               double var40 = (var12 - var0) * var38;
               double var42 = (var18 - var0) * var38;
               var26 = Math.min(var40, var42);
               var28 = Math.max(var40, var42);
               var44 = Math.max(Math.max(-821248923, 833698764), 1191113102)
                     * 660051433
                  + (1965356656);
               break;
            case -918484754:
               return (boolean)((int)1441448394L ^ true);
            case -918484753:
               var26 = Double.longBitsToDouble(Long.parseUnsignedLong("dqu2pq640lu58", 32) ^ 2488337550587656360L);
               var28 = Double.longBitsToDouble(Long.parseUnsignedLong("6j7sc7843lqql", 32) ^ 1616664972123368277L);
               var44 = Math.max(Math.max(-821248923, 833698764), 1191113102)
                     * 660051433
                  + (1965356656);
               break;
            case -918484752:
               if (!(var0 < var12)) {
                  var44 = -202379897 * (-1519247609) + (1188049217);
               } else {
                  var44 = 1069223833;
                  var44 = nF.at(var44, -1235676213);
               }
               continue;
            case -918484751:
               throw null;
            case -918484750:
               if (var0 > var18) {
                  var44 = 1069223833;
                  var44 = nF.av(var44, -183100175);
               } else {
                  var44 = 260178991;
                  var44 = nF.au(var44, 1842602087);
               }
               continue;
         }

         while (true) {
            double var30;
            double var32;
            switch (var44) {
               case 789083822:
               default:
                  if (var8 != Double.longBitsToDouble(Long.parseUnsignedLong("22oc7rnsvmvlt", 32) ^ 2405353063444086461L)) {
                     var44 = (-1772622993) * -2118536591 ^ -1078890674;
                  } else {
                     var44 = 1378093509;
                     var44 = nF.aw(var44, -1096110080);
                  }
                  continue;
               case 789083823:
                  vl.i(2, -7);
                  ey.k(-1, 1, 11737, 0);
               case 789083826:
                  if (!(var2 < var14)) {
                     var44 = (576072027 - 676494958 ^ 591281363)
                        + 1987147133
                        - (547788040);
                  } else {
                     var44 = -378291489;
                     var44 = nF.ay(var44, 1157464530);
                  }
                  continue;
               case 789083824:
                  return (boolean)((int)882407552L ^ true);
               case 789083825:
                  double var45 = Double.longBitsToDouble(Long.parseUnsignedLong("cou0b1e84fdbi", 32) ^ -898455981367249550L) / var8;
                  double var47 = (var14 - var2) * var45;
                  double var49 = (var20 - var2) * var45;
                  var30 = Math.min(var47, var49);
                  var32 = Math.max(var47, var49);
                  var44 = 136792027;
                  var44 = nF.ax(var44, 2146712306);
                  break;
               case 789083827:
                  if (var2 > var20) {
                     var44 = -378291489;
                     var44 = nF.az(var44, -1506742144);
                  } else {
                     var44 = (1619680304 / (6) ^ -466036463) * (1975136281)
                        ^ 1863998424;
                  }
                  continue;
               case 789083828:
                  var30 = Double.longBitsToDouble(Long.parseUnsignedLong("6cebqf7o5jcuk", 32) ^ -7365221051445693484L);
                  var32 = Double.longBitsToDouble(Long.parseUnsignedLong("a97oe5pqdhmk5", 32) ^ -2634871664296797563L);
                  var44 = Math.max(136792027, 970252598) - (-1319268440);
            }

            while (true) {
               double var34;
               double var36;
               switch (var44) {
                  case -2005446262:
                     if (!(var4 < var16)) {
                        var44 = -1830872442;
                        var44 = nF.aC(var44, 1899378758);
                     } else {
                        var44 = Math.max(-642947217, -1564055164)
                           + 2031759293
                           - -458802557
                           + 441906404;
                     }
                     continue;
                  case -2005446261:
                     if (var4 > var22) {
                        var44 = -642947217;
                        var44 = nF.aE(var44, 1434703224);
                     } else {
                        var44 = -5462415;
                        var44 = nF.aD(var44, 1014597359);
                     }
                     continue;
                  case -2005446260:
                     jE.b();
                  case -2005446259:
                     return (boolean)(0);
                  case -2005446258:
                  default:
                     if (var10 != Double.longBitsToDouble(Long.parseUnsignedLong("3h4h6lfrcn5pl", 32) ^ 4076363132745520949L)) {
                        var44 = -810544466;
                        var44 = nF.aB(var44, 2093311209);
                     } else {
                        var44 = -780627758;
                        var44 = nF.aA(var44, -1093259681);
                     }
                     continue;
                  case -2005446257:
                     var34 = Double.longBitsToDouble(Long.parseUnsignedLong("dj1v2sfhumo5r", 32) ^ 2771933564079136955L);
                     var36 = Double.longBitsToDouble(Long.parseUnsignedLong("5gevt3r8hch5b", 32) ^ 2867663896550196395L);
                     var44 = Math.max(-1893782260, -1684719720)
                           - (-1838717156)
                           + -600917147
                        ^ -866046461;
                     break;
                  case -2005446256:
                     double var46 = Double.longBitsToDouble(Long.parseUnsignedLong("4i59rsdoovdgg", 32) ^ 8567319714191095312L) / var10;
                     double var48 = (var16 - var4) * var46;
                     double var50 = (var22 - var4) * var46;
                     var34 = Math.min(var48, var50);
                     var36 = Math.max(var48, var50);
                     var44 = Math.max(-1893782260, -1684719720)
                           - (-1838717156)
                           + -600917147
                        ^ -866046461;
               }

               while (true) {
                  int var10000;
                  switch (var44) {
                     case 691906000:
                        if (var36 < var28) {
                           var44 = 1669860918;
                           var44 = nF.aQ(var44, 701191444);
                        } else {
                           var44 = 2030475788;
                           var44 = nF.aP(var44, -1224010368);
                        }
                        continue;
                     case 691906001:
                        if (var30 > var28) {
                           var44 = Math.max(
                                 954743074 - -1232326487 + (99641637) - (-418472843),
                                 1433944231
                              )
                              - (742038219);
                        } else {
                           var44 = -534504309;
                           var44 = nF.aH(var44, 1149051907);
                        }
                        continue;
                     case 691906002:
                        return (boolean)((int)1194181747L ^ true);
                     case 691906003:
                        if (var32 < var28) {
                           var44 = (Math.max(1545046794, 666305400) ^ 769468612)
                                 * -1657037131
                                 / 14
                              + 811926039;
                        } else {
                           var44 = -666077747;
                           var44 = nF.aK(var44, -1686785361);
                        }
                        continue;
                     case 691906004:
                        return (boolean)((int)2063226755L ^ true);
                     case 691906005:
                        if (var28 > Double.longBitsToDouble(Long.parseUnsignedLong("1ko5vpb3hecio", 32) ^ 1900729920394834520L)) {
                           var44 = -51651845;
                           var44 = nF.aT(var44, -1532534027);
                        } else {
                           var44 = -125239765;
                           var44 = nF.aS(var44, -333901952);
                        }
                        continue;
                     case 691906006:
                        if (var34 > var26) {
                           var44 = -1408356124;
                           var44 = nF.aN(var44, -384669654);
                        } else {
                           var44 = Math.max(1047638976 + -536009715 + -1957196617, 1359813137)
                              - (667907137);
                        }
                        continue;
                     case 691906007:
                        var26 = var30;
                        var44 = Math.max(-1753437816, 1248389807) - 556483804;
                        continue;
                     case 691906008:
                        var28 = var36;
                        var44 = 2030475788;
                        var44 = nF.aR(var44, -2021000619);
                        continue;
                     case 691906009:
                        if (!(var26 > var36)) {
                           var44 = 1415108142
                                 / (16)
                                 * (1474736705)
                              ^ 775859260;
                        } else {
                           var44 = (1153141759)
                              + -192715872
                              - (-1346026594)
                              + -1614546479;
                        }
                        continue;
                     case 691906010:
                        var28 = var32;
                        var44 = -666077747;
                        var44 = nF.aL(var44, -225022066);
                        continue;
                     case 691906011:
                        var10000 = 0;
                        var44 = Math.max(1083218902 ^ -767479391, -1224018975)
                           ^ 500788492;
                        break;
                     case 691906012:
                        return (boolean)(0);
                     case 691906013:
                        var10000 = 1;
                        var44 = 1083218902;
                        var44 = nF.aU(var44, -1326100694);
                        break;
                     case 691906014:
                        if (var34 > var28) {
                           var44 = 1153141759;
                           var44 = nF.aM(var44, 314065037);
                        } else {
                           var44 = (-1811535918 * (1880003831) - -1809621346 + (1079393888))
                                 / (11)
                              ^ 726775192;
                        }
                        continue;
                     case 691906015:
                        var26 = var34;
                        var44 = 1047638976;
                        var44 = nF.aO(var44, 1678759552);
                        continue;
                     case 691906016:
                        if (var30 > var26) {
                           var44 = -1428857275;
                           var44 = nF.aJ(var44, -231025992);
                        } else {
                           var44 = -1753437816;
                           var44 = nF.aI(var44, 1630002088);
                        }
                        continue;
                     case 691906017:
                        if (var26 < var24) {
                           var44 = -660253744 + (12081040) ^ -262140235;
                        } else {
                           var44 = Math.max((-125239765) + (489096465), 362671639)
                              - -328049311;
                        }
                        continue;
                     case 691906018:
                     default:
                        if (!(var26 > var32)) {
                           var44 = -1835333126;
                           var44 = nF.aG(var44, -1368633955);
                        } else {
                           var44 = 954743074;
                           var44 = nF.aF(var44, -230782712);
                        }
                        continue;
                  }

                  switch (var44) {
                     case -1428971795:
                     default:
                        return (boolean)var10000;
                     case -1428971794:
                        return FluidWork.containmentGap(
                           (boolean)((int)-750701113L ^ true), (boolean)(0), (boolean)((int)1129028463L ^ true)
                        );
                  }
               }
            }
         }
      }
   }

   private static boolean j(double var0, double var2, double var4, BlockPos var6, double var7) {
      int var27 = 391612398;
      var27 = nF.x(var27, -415110264);
      switch (var27) {
         case -1235048938:
            ed.n(Long.parseUnsignedLong("78qvkcjbjvq1m", 32) ^ 8389067444852877334L, Long.parseUnsignedLong("85t1beqshsbdi", 32) ^ -9010529165549621838L);
         case -1235048937:
         default:
            double var9 = var6.getX();
            double var11 = var6.getY();
            double var13 = var6.getZ();
            double var15 = k(var0, var9, var9 + Double.longBitsToDouble(Long.parseUnsignedLong("2nek7508k55d8", 32) ^ 1462129635193165224L));
            double var17 = k(var2, var11, var11 + Double.longBitsToDouble(Long.parseUnsignedLong("d9otp27cmpslh", 32) ^ -1507657963925605711L));
            double var19 = k(var4, var13, var13 + Double.longBitsToDouble(Long.parseUnsignedLong("4eadilq2993m9", 32) ^ 8708187817115946697L));
            double var21 = var15 - var0;
            double var23 = var17 - var2;
            double var25 = var19 - var4;
            if (var21 * var21 + var23 * var23 + var25 * var25 <= var7 * var7) {
               var27 = Math.max(-432171484, -1891885645) / 5 - (-247548902);
            } else {
               var27 = 1426389594 - -1821313717 + (1208378589);
            }

            int var10000;
            switch (var27) {
               case 161114604:
                  var10000 = 0;
                  var27 = -1948083628;
                  var27 = nF.w(var27, -1120208038);
                  break;
               case 161114605:
                  cF.e(
                     -1,
                     2,
                     1,
                     -1,
                     1,
                     2,
                     (boolean)(1)
                  );
                  oV.f(1, 0, 2);
               case 161114606:
               default:
                  var10000 = 1;
                  var27 = -1948083628;
                  var27 = nF.v(var27, -2062164055);
            }

            switch (var27) {
               case 1010108313:
                  O.c(
                     Double.longBitsToDouble(Long.parseUnsignedLong("be75d6tsmae6g", 32) ^ -8575789136648783664L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("6r97lslj467t4", 32) ^ -3290735062088999004L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("egkmqfo4gv6ee", 32) ^ 2916883943528569294L),
                     Float.intBitsToFloat(-1082130432),
                     Double.longBitsToDouble(Long.parseUnsignedLong("2d8d7429nadp2", 32) ^ 1824423082416486178L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("4921cddmt2gef", 32) ^ 8892406304158597583L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9vhi4p6r77m1a", 32) ^ -6933778943150139350L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("8r75u05ib0qh7", 32) ^ -3630818286373934553L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("11uni8ehdsnb0", 32) ^ 5810754316547284320L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("4dps05afjvtqb", 32) ^ 487374105234896715L),
                     8,
                     Double.longBitsToDouble(Long.parseUnsignedLong("edho5frmvjkin", 32) ^ -2799262600670883241L)
                  );
                  tm.o(2);
               case 1010108312:
               default:
                  return (boolean)var10000;
            }
      }
   }

   private static double k(double var0, double var2, double var4) {
      int var6 = (-1998066629) - (-751013845) - (1489948636) - (-820537257);

      while (true) {
         double var10000;
         switch (var6) {
            case -1916464166:
               var10000 = var2;
               var6 = (1804722438 + -391699370) / 5 / (4)
                  + (-1723438152)
                  + 1834710278;
               break;
            case -1916464165:
               var10000 = Math.min(var0, var4);
               var6 = ((1804722438) + (-391699370)) / 5 / 4
                  + -1723438152
                  + (1834710278);
               break;
            case -1916464164:
               hQ.a();
               return Double.longBitsToDouble(Long.parseUnsignedLong("3850ub2dn61po", 32) ^ 8372225073195714360L);
            case -1916464163:
            default:
               if (var0 < var2) {
                  var6 = Math.max(
                        Math.max(-100445501, -212825386) + (160984772) ^ 608238112,
                        223452615
                     )
                     - (-1709824051);
               } else {
                  var6 = 1113053929;
                  var6 = nF.bf(var6, -406787267);
               }
               continue;
         }

         switch (var6) {
            case 181923279:
            default:
               return var10000;
            case 181923280:
               uj.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3iv71evdm0c06", 32) ^ -8751372070989844474L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("12jbfh15s6l1o", 32) ^ 5866342620804109368L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b8dtvg6ah8f29", 32) ^ -859132540624815031L),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1120403456),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a7v9di460sghc", 32) ^ -2043458229923593684L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c3d4m023kl8be", 32) ^ 9103065675836596590L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("faj4sel08b0h1", 32) ^ 5380847682208498209L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("kbth7e1fjl2k", 32) ^ 734000133443277908L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3rpvlvp2sn9c3", 32) ^ 4460804428375238019L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("727315j895bg1", 32) ^ 8150496270739484161L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b4k26pn7kjk44", 32) ^ -986210468634177404L)
               );
               oY.a();
               return Double.longBitsToDouble(Long.parseUnsignedLong("7bh2mc1hdq43r", 32) ^ -3876378407283650437L);
         }
      }
   }

   private static boolean l(double var0, double var2, double var4, BlockPos var6) {
      int var13 = (
            1195241902 / 4 * -369558649 - -534893933
               ^ -1948350229
         )
         - (1802071873);
      double var7;
      double var9;
      double var11;
      switch (var13) {
         case -356097297:
            return (boolean)(1);
         case -356097296:
         default:
            var7 = var6.getX();
            var9 = var6.getY();
            var11 = var6.getZ();
            if (var0 + Double.longBitsToDouble(Long.parseUnsignedLong("fml1v6ajnt4lo", 32) ^ -4238194286941553168L) > var7) {
               var13 = -209683560;
               var13 = nF.aX(var13, -466943022);
            } else {
               var13 = 152556971;
               var13 = nF.aW(var13, -1290128943);
            }
      }

      while (true) {
         int var10000;
         switch (var13) {
            case -730589883:
               return (boolean)((int)1357559863L ^ true);
            case -730589882:
            default:
               if (var0 - 1.0E-7 < var7 + Double.longBitsToDouble(Long.parseUnsignedLong("dbget3c94qjsb", 32) ^ -1571231686634680437L)) {
                  var13 = Math.max(980078306 * (-1754347767), -87931350)
                     + -1933237928;
               } else {
                  var13 = Math.max(
                        Math.max(152556971 ^ 2064896685, 1348220479), 1782031303
                     )
                     - (-1651510853);
               }
               continue;
            case -730589881:
               if (var4 + Double.longBitsToDouble(Long.parseUnsignedLong("9q4psl72eadgi", 32) ^ -6671542595315197606L) > var11) {
                  var13 = Math.max(-423826419, 1026966044) ^ -381528235;
               } else {
                  var13 = Math.max(
                        Math.max(152556971 ^ 2064896685, 1348220479), 1782031303
                     )
                     - (-1651510853);
               }
               continue;
            case -730589880:
               var10000 = 1;
               var13 = -857017968;
               var13 = nF.aZ(var13, 607921701);
               break;
            case -730589879:
               if (var4 - Double.longBitsToDouble(Long.parseUnsignedLong("dljakdq97f9sp", 32) ^ -1965958006138271535L) < var11 + 1.0) {
                  var13 = 1566244247 * 1610172181 ^ 1105115947;
               } else {
                  var13 = Math.max(
                        Math.max(152556971 ^ 2064896685, 1348220479),
                        1782031303
                     )
                     - -1651510853;
               }
               continue;
            case -730589878:
               if (var2
                     + Double.longBitsToDouble(Long.parseUnsignedLong("904lnjhkg5gh5", 32) ^ -5770417233092504631L)
                     + Double.longBitsToDouble(Long.parseUnsignedLong("u09bfbtggb27", 32) ^ 3470900476761108330L)
                  > var9) {
                  var13 = -1822972609 / 4
                     + 36819364
                     + -534663369
                     + 222997281;
               } else {
                  var13 = Math.max(
                        Math.max(152556971 ^ 2064896685, 1348220479), 1782031303
                     )
                     - -1651510853;
               }
               continue;
            case -730589877:
               var10000 = 0;
               var13 = -857017968;
               var13 = nF.ba(var13, 13289164);
               break;
            case -730589876:
               if (var2 + 0.4 - Double.longBitsToDouble(Long.parseUnsignedLong("65r45je3e6loi", 32) ^ 6757285625033856063L)
                  < var9 + Double.longBitsToDouble(Long.parseUnsignedLong("9e3rfrk1gg65t", 32) ^ -6269169161247123267L)) {
                  var13 = Math.max(Math.max(1445527698, 1430674923), 242305061) - (1910413714)
                     ^ 809398855;
               } else {
                  var13 = 152556971;
                  var13 = nF.aY(var13, 151202777);
               }
               continue;
         }

         while (true) {
            switch (var13) {
               case 1599571125:
               default:
                  return (boolean)var10000;
               case 1599571126:
                  lo.b(2);
                  iu.F(Long.parseUnsignedLong("4aa3djkmqg1dh", 32) ^ 4983353509528733117L);
                  var13 = 473459084;
                  var13 = nF.aV(var13, 55259339);
            }
         }
      }
   }

   private static boolean m(BlockPos var0) {
      int var2 = Math.max(-970699231 * (685053013), -618594780) - -1284474024;
      Block var1;
      switch (var2) {
         case 665879243:
            throw null;
         case 665879244:
         default:
            var1 = C.a.world.getBlockState(var0).getBlock();
            if (!(var1 instanceof FenceBlock)) {
               var2 = -1696128100;
               var2 = nF.bh(var2, 132026638);
            } else {
               var2 = 1310231742;
               var2 = nF.bg(var2, -1824168886);
            }
      }

      int var10000;
      label93:
      while (true) {
         switch (var2) {
            case -1224512776:
               if (var1 != Blocks.TRAPPED_CHEST) {
                  var2 = Math.max(667919817, -1820896646) / (4)
                     + (-1391492715);
               } else {
                  var2 = 1310231742;
                  var2 = nF.bn(var2, 1866819754);
               }
               break;
            case -1224512775:
               if (var1 != Blocks.LECTERN) {
                  var2 = (-58156711) * (-745369533) ^ 180836675;
               } else {
                  var2 = 1310231742;
                  var2 = nF.bj(var2, 1740576627);
               }
               break;
            case -1224512774:
               var10000 = 0;
               var2 = -312645864 + 1271827949 + (1367329626);
               break label93;
            case -1224512773:
               if (!(var1 instanceof StairsBlock)) {
                  var2 = Math.max(
                        Math.max(-938039116, -320479113) + 312348880, 728373486
                     )
                     - 1952886251;
               } else {
                  var2 = ((1310231742) + (223546386) - 353167417 + (-498736152))
                        * (311863195)
                     ^ 1609411303;
               }
               break;
            case -1224512772:
               if (var1 != Blocks.WEEPING_VINES) {
                  var2 = -769371954;
                  var2 = nF.bw(var2, 1775085786);
               } else {
                  var2 = 1310231742;
                  var2 = nF.bv(var2, -2056017210);
               }
               break;
            case -1224512771:
               if (var1 != Blocks.WEEPING_VINES_PLANT) {
                  var2 = -1503190187 / (14)
                     + (490914996)
                     + (1710568669)
                     + (976341594);
               } else {
                  var2 = (1310231742 + 223546386 - (353167417) + -498736152)
                        * 311863195
                     ^ 1609411303;
               }
               break;
            case -1224512770:
               if (var1 != Blocks.TWISTING_VINES) {
                  var2 = 1877807914;
                  var2 = nF.bt(var2, -1344762355);
               } else {
                  var2 = (1310231742 + 223546386 - (353167417) + -498736152)
                        * (311863195)
                     ^ 1609411303;
               }
               break;
            case -1224512769:
               if (var1 != Blocks.KELP_PLANT) {
                  var2 = 774463040;
                  var2 = nF.bs(var2, -568494122);
               } else {
                  var2 = ((1310231742) + (223546386) - (353167417) + (-498736152))
                        * 311863195
                     ^ 1609411303;
               }
               break;
            case -1224512768:
               if (var1 != Blocks.TWISTING_VINES_PLANT) {
                  var2 = -449387196;
                  var2 = nF.bu(var2, -1509958956);
               } else {
                  var2 = (1310231742 + 223546386 - 353167417 + (-498736152))
                        * (311863195)
                     ^ 1609411303;
               }
               break;
            case -1224512767:
            default:
               if (!(var1 instanceof WallBlock)) {
                  var2 = 1458873431;
                  var2 = nF.bi(var2, -464958973);
               } else {
                  var2 = (1310231742 + 223546386 - 353167417 + -498736152)
                        * 311863195
                     ^ 1609411303;
               }
               break;
            case -1224512766:
               var10000 = 1;
               var2 = (-312645864) + (1271827949) + (1367329626);
               break label93;
            case -1224512765:
               if (var1 != Blocks.CHEST) {
                  var2 = 1762819236;
                  var2 = nF.bm(var2, 627457849);
               } else {
                  var2 = (1310231742 + (223546386) - (353167417) + -498736152)
                        * 311863195
                     ^ 1609411303;
               }
               break;
            case -1224512764:
               if (var1 == Blocks.REDSTONE_WIRE) {
                  var2 = 1310231742;
                  var2 = nF.bx(var2, -402864996);
               } else {
                  var2 = -1067876513 * -166364933 + -412083453 - 2024544814;
               }
               break;
            case -1224512763:
               gp.i(100, -8, 5, 1);
               gQ.o(100);
            case -1224512761:
               if (var1 != Blocks.CHORUS_PLANT) {
                  var2 = -200271816;
                  var2 = nF.bp(var2, -104457605);
               } else {
                  var2 = 1310231742;
                  var2 = nF.bo(var2, 1522457477);
               }
               break;
            case -1224512762:
               if (var1 != Blocks.KELP) {
                  var2 = 615255621;
                  var2 = nF.br(var2, 661504411);
               } else {
                  var2 = 1310231742;
                  var2 = nF.bq(var2, 1662173326);
               }
               break;
            case -1224512760:
               if (!(var1 instanceof DoorBlock)) {
                  var2 = -503178148;
                  var2 = nF.bl(var2, 2106378513);
               } else {
                  var2 = 1310231742;
                  var2 = nF.bk(var2, -198907979);
               }
         }
      }

      switch (var2) {
         case -1968455585:
         default:
            return (boolean)var10000;
         case -1968455584:
            throw null;
      }
   }

   static {
double[] var10000 = new double[3];
      var10000[0] = Double.longBitsToDouble(Long.parseUnsignedLong("ehdv3b7bcmh34", 32) ^ -2932396563022801528L);
      var10000[1] = Double.longBitsToDouble(Long.parseUnsignedLong("dhjktumsh133v", 32) ^ -1784889872070331347L);
      var10000[2] = Double.longBitsToDouble(Long.parseUnsignedLong("f2kdf5v2s6mcs", 32) ^ -3564538948202348538L);
      f = var10000;
   }

}
