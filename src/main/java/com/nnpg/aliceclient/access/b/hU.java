package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.core.event.events.ResourcePacksReloadedEvent;
import com.nnpg.aliceclient.hud.HudPosition;
import com.nnpg.aliceclient.utils.PathManagers;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PaneBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;

public final class hU {
   public static final double a = 0.6;
   public static final double b = 0.3;
   public static final double c = 1.8;
   public static final double d = 1.5;
   public static final double e = 1.62;
   public static final double f = 0.08;
   public static final double g = 0.98;
   public static final double h = -3.92;
   public static final double i = 0.42;
   public static final double j = 0.021600002;
   public static final double k = 0.02;
   public static final double l = 0.6;
   public static final double m = 0.91;
   public static final double n = 0.1;
   public static final double o = 0.13;
   public static final double p = 0.3;
   public static final double q = 0.6;
   public static final double r = 0.2806;
   private static final boolean[] s;
   private static final boolean[] t;
   public static final double u = 1.5;
   public static final VoxelShape v = VoxelShapes.empty();
private hU() {
   }

   public static int a(double var0, double var2) {
      int var5 = -1095788835;
      var5 = sb.U(var5, -1237514616);
      switch (var5) {
         case -817979441:
         default:
            Integer var4 = eM.d(var0, var2);
            if (var4 != null) {
               var5 = 1012343270;
               var5 = sb.T(var5, 1765417784);
            } else {
               var5 = -279835995;
               var5 = sb.S(var5, -279650142);
            }

            switch (var5) {
               case 2082422876:
               default:
                  return var4;
               case 2082422878:
                  bR.j(0, Double.longBitsToDouble(Long.parseUnsignedLong("82pmofvm0hphg", 32) ^ -4713341916064192976L));
               case 2082422877:
                  return b(var0, var2);
            }
         case -817979440:
            throw null;
      }
   }

   private static int b(double var0, double var2) {
      int var13 = Math.max(
            Math.max(-130307540 / 12 * -1046436441, -943914643),
            -1087999118
         )
         - (1131117235);

      while (true) {
         switch (var13) {
            case -784215818:
            default:
               double var4 = Double.longBitsToDouble(Long.parseUnsignedLong("egk2mlo76mk08", 32) ^ -2915315594721023255L);
               double var6 = Double.longBitsToDouble(Long.parseUnsignedLong("e88jemm0inapj", 32) ^ -2007920758018561229L);
               double var8 = Double.longBitsToDouble(Long.parseUnsignedLong("gq1r8jk0jbbc", 32) ^ 605799317018094956L);
               double var10 = Double.longBitsToDouble(Long.parseUnsignedLong("92e3un76lsjdb", 32) ^ -5843776074076191495L);
               int var12 = 0;
               var13 = Math.max(
                     (-216653600) / (9) / (11), -169974584
                  )
                  - (674829058);

               while (true) {
                  int var10000;
                  switch (var13) {
                     case -677017481:
                        if (var6 <= var2) {
                           var13 = 2089552553;
                           var13 = sb.bc(var13, 603898569);
                        } else {
                           var13 = 694449404;
                           var13 = sb.bb(var13, 1986434245);
                        }
                        continue;
                     case -677017480:
                        return -1;
                     case -677017479:
                        var6 += var4;
                        var8 += var10;
                        var4 = (var4 - Double.longBitsToDouble(Long.parseUnsignedLong("1pu5p2quvk55a", 32) ^ 2543623359381635281L))
                           * Double.longBitsToDouble(Long.parseUnsignedLong("6n4jp5etpbgan", 32) ^ 6088062967404252683L);
                        var10 = var10 * Double.longBitsToDouble(Long.parseUnsignedLong("3nnkhn4psgo65", 32) ^ 302742836068214234L)
                           + Double.longBitsToDouble(Long.parseUnsignedLong("bkvqnorng3fdj", 32) ^ -8798405876696675959L);
                        if (var4 <= Double.longBitsToDouble(Long.parseUnsignedLong("6g2itmldo4rmc", 32) ^ 7496907563217350348L)) {
                           var13 = 1587597081;
                           var13 = sb.ba(var13, -2038473068);
                        } else {
                           var13 = 284943989 - (961961466);
                        }
                        continue;
                     case -677017478:
                     default:
                        if (var12 < 80) {
                           var13 = 1905582044;
                           var13 = sb.aZ(var13, 113978908);
                        } else {
                           var13 = 787486284;
                           var13 = sb.aY(var13, -594581928);
                        }
                        continue;
                     case -677017477:
                        var12++;
                        var13 = -216653600;
                        var13 = sb.be(var13, -1009403750);
                        continue;
                     case -677017476:
                        eJ.h(Double.longBitsToDouble(Long.parseUnsignedLong("49273tkptkec7", 32) ^ 326761580901054855L));
                        return cg.m(
                           -1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("5n162gpfe2um9", 32) ^ 1982923618323102409L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5jpdd4i4c4g7f", 32) ^ 6477774011467186415L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6gbotg02snbjs", 32) ^ 6331812036796460668L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("eh9s4uifm8puv", 32) ^ -2929726846400174113L)
                        );
                     case -677017475:
                        var10000 = -1;
                        var13 = 2106173255;
                        var13 = sb.bd(var13, 1274385992);
                        break;
                     case -677017474:
                        if (var8 >= var0) {
                           var13 = ((-1601664043) + (146993421)) * (-1964087165)
                              - 1320724678
                              - (337282657);
                        } else {
                           var13 = Math.max(
                                 Math.max(25035589 + -974923422, 1157149132),
                                 -1447872708
                              )
                              ^ -1822606927;
                        }
                        continue;
                     case -677017473:
                        var10000 = var12;
                        var13 = ((2106173255) + -495262633) * (-26005985)
                           ^ 1278075632;
                  }

                  switch (var13) {
                     case -1582256430:
                     default:
                        return var10000;
                     case -1582256429:
                        throw null;
                  }
               }
            case -784215817:
               sZ.u();
               var13 = -1825056831;
               var13 = sb.aX(var13, -706075283);
         }
      }
   }

   public static boolean c(int var0) {
      int var2 = 339581171;
      var2 = sb.aa(var2, -1275928184);
      Boolean var1;
      switch (var2) {
         case -1868530860:
            tM.a();
         case -1868530861:
         default:
            var1 = eM.e(var0);
            if (var1 != null) {
               var2 = -550939034;
               var2 = sb.V(var2, 1421853195);
            } else {
               var2 = -1939094490 + (-592742164) ^ 811752996;
            }
      }

      while (true) {
         int var10000;
         switch (var2) {
            case 1500865328:
            default:
               return var1;
            case 1500865329:
               var10000 = 0;
               var2 = ((1025418266) - 803204133 ^ 746735244) + (1554256940);
               break;
            case 1500865330:
               if (var0 < s.length) {
                  var2 = Math.max(-1492867223, 74713189) / 11
                     ^ 1494401183;
               } else {
                  var2 = 1366408172;
                  var2 = sb.Y(var2, -1867886284);
               }
               continue;
            case 1500865331:
               if (s[var0]) {
                  var2 = -465368600 - -1966233933;
               } else {
                  var2 = Math.max(
                        Math.max((1366408172) - (1598781142), -1961184500),
                        -1148653729
                     )
                     ^ -1420614105;
               }
               continue;
            case 1500865332:
               gD.X(Double.longBitsToDouble(Long.parseUnsignedLong("dle51r6afuren", 32) ^ -7286364766229008937L));
               var2 = Math.max(2094638511, 552781434) + -335157761
                  ^ 250169514;
               continue;
            case 1500865333:
               var10000 = 1;
               var2 = 1025418266;
               var2 = sb.Z(var2, -1678597517);
               break;
            case 1500865334:
               if (var0 >= (1)) {
                  var2 = 390663024;
                  var2 = sb.X(var2, 2061090203);
               } else {
                  var2 = 1366408172;
                  var2 = sb.W(var2, -685150186);
               }
               continue;
         }

         switch (var2) {
            case 2120287652:
               com.nnpg.aliceclient.access.b.c.a();
               return (boolean)((int)1259190629L ^ true);
            case 2120287653:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean d(int var0, int var1) {
      int var3 = -1220594439;
      var3 = sb.o(var3, -273916670);
      Boolean var2;

      var3 = switch (var3) {
         case -1946676319 -> throw null;
         default -> {
            var2 = eM.f(var0, var1);
            if (var2 != null) {
               var3 = -752457720;
               yield sb.g(var3, 876228969);
            } else {
               yield Math.max(1470577348 * 2115413855, -2044625374) + -1814491516;
            }
         }
      };

      while (true) {
         int var10000;
         switch (var3) {
            case -1223313101:
               var10000 = 0;
               var3 = ((-1160714456) + -1387928179) / (2) ^ -50694742;
               break;
            case -1223313100:
               var10000 = 1;
               var3 = ((-1160714456) + (-1387928179)) / (2) ^ -50694742;
               break;
            case -1223313099:
               if (var0 >= 0) {
                  var3 = -1257388856;
                  var3 = sb.m(var3, -1762370911);
               } else {
                  var3 = -1875148321;
                  var3 = sb.l(var3, -1744838018);
               }
               continue;
            case -1223313098:
               if (var0 < t.length) {
                  var3 = -19411824
                     + (-614917072)
                     + (2078285131)
                     + 1627697974;
               } else {
                  var3 = -1875148321;
                  var3 = sb.n(var3, -235979513);
               }
               continue;
            case -1223313097:
               if (var1 > 1) {
                  var3 = -214584213;
                  var3 = sb.k(var3, 279724543);
               } else {
                  var3 = -2142923263;
                  var3 = sb.j(var3, -68777513);
               }
               continue;
            case -1223313096:
               ResourcePacksReloadedEvent.get();
               dz.v(1, 2);
            case -1223313090:
               return (boolean)(0);
            case -1223313095:
               var10000 = 1;
               var3 = (((-1186947260) + (1064805218)) * (-1386555391) + (1909913017))
                     / 10
                  + -1137052904;
               break;
            case -1223313094:
               var10000 = 0;
               var3 = -1186947260;
               var3 = sb.i(var3, -805406408);
               break;
            case -1223313093:
               if (s[var0]) {
                  var3 = (486073571) + -325562757 ^ -1098610073;
               } else {
                  var3 = -1404283191;
                  var3 = sb.h(var3, 152624234);
               }
               continue;
            case -1223313092:
               if (var0 < s.length) {
                  var3 = Math.max(521366913, 33897844) / 12
                     + -1266760335;
               } else {
                  var3 = (Math.max(-1404283191, -1317981120) ^ -267646023)
                        * -2083524723
                     ^ -1860629985;
               }
               continue;
            case -1223313091:
               if (var0 >= 1) {
                  var3 = (-261782423 - 852957019) / (14) * (-1284441757)
                     + -225754437;
               } else {
                  var3 = (Math.max(-1404283191, -1317981120) ^ -267646023) * -2083524723
                     ^ -1860629985;
               }
               continue;
            case -1223313089:
            default:
               return var2;
            case -1223313088:
               if (var1 <= 0) {
                  var3 = ((-319895844) * -352985415 ^ 1950189971) + -245120050;
               } else {
                  var3 = Math.max(541113038 + -1356288503, -1029764211)
                     ^ 1302045214
                     ^ 904360958;
               }
               continue;
            case -1223313087:
               if (t[var0]) {
                  var3 = Math.max(
                           (-430168912) + (-432502828) - 2047508412, -1325139120
                        )
                        / 14
                     ^ -1292831389;
               } else {
                  var3 = Math.max(-1875148321, 1856451652) * (-1923313693)
                     + -785620737
                     + (1027550167)
                     + -406530031;
               }
               continue;
         }

         switch (var3) {
            case -923724818:
            default:
               return (boolean)var10000;
            case -923724817:
               throw null;
            case -923724816:
               return (boolean)var10000;
         }
      }
   }

   public static double e(double var0) {
      int var3 = (504593963 ^ -1331878447 ^ 1099336217) * (1951688721)
         + (-2077077550);
      Double var2;
      switch (var3) {
         case -1282902044:
            return dO.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("dk3df5iurrut9", 32) ^ -2734336792047256663L),
               Double.longBitsToDouble(Long.parseUnsignedLong("80vn91ur4r53o", 32) ^ -4643517912080083848L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1ghpu2j51nvdj", 32) ^ 6369002557043113395L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cfumvhoc8gu8f", 32) ^ -4036668314594281201L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6jeotaafa8i7b", 32) ^ 3007029416886028523L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1td7okm21oqgb", 32) ^ 6824352725142891019L)
            );
         case -1282902043:
         default:
            var2 = eM.g(var0);
            if (var2 != null) {
               var3 = -409222678;
               var3 = sb.aw(var3, -2097262879);
            } else {
               var3 = Math.max(
                     (868315764) * (342884831) - 1125963887 ^ -1277066180,
                     -51357171
                  )
                  - 629080266;
            }
      }

      while (true) {
         double var10000;
         switch (var3) {
            case -537212461:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("1rmohaid22r6k", 32) ^ 2151332302060350676L);
               var3 = 282399142;
               var3 = sb.ay(var3, 869668406);
               break;
            case -537212460:
            default:
               return var2;
            case -537212459:
               return HudPosition.pp$4f6e420d$clamp01(Double.longBitsToDouble(Long.parseUnsignedLong("43g37moggskr4", 32) ^ 9092881679597327204L));
            case -537212458:
               var10000 = var0 - Double.longBitsToDouble(Long.parseUnsignedLong("8t6ok3stjf4kk", 32) ^ -3561480755949890924L);
               var3 = 282399142;
               var3 = sb.az(var3, -86566947);
               break;
            case -537212457:
               if (var0 <= Double.longBitsToDouble(Long.parseUnsignedLong("77bufrcm1noi9", 32) ^ 3722172157289816649L)) {
                  var3 = Math.max(-642477155 / (4), 1221618203)
                     ^ -1758813240;
               } else {
                  var3 = 483220326;
                  var3 = sb.ax(var3, -341074832);
               }
               continue;
         }

         switch (var3) {
            case 605024951:
            default:
               return var10000;
            case 605024952:
               throw null;
         }
      }
   }

   public static double f(CollisionView var0, int var1, int var2, double var3) {
      return g(var0, var1, var2, var3, Double.longBitsToDouble(Long.parseUnsignedLong("a3jjuf413tvm5", 32) ^ -2434619490353348923L));
   }

   public static double g(CollisionView var0, int var1, int var2, double var3, double var5) {
      int var14 = (1865526887 ^ 1552658147 ^ 1690470236) + 646029092;
      switch (var14) {
         case 2113545981:
            tm.u(6, 1, (boolean)((int)1009544327L ^ true), 1);
         case 2113545980:
         default:
            Mutable var7 = new Mutable(var1, (int)Math.floor(var3), var2);
            if (Double.isNaN(var5)) {
               var14 = Math.max(
                        1454531163 / (13) + (828427653), -1343420080
                     )
                     * (-951151339)
                  + (-1695742360);
            } else {
               var14 = -1095330447;
               var14 = sb.aB(var14, -387055403);
            }

            double var10000;
            switch (var14) {
               case 80754373:
               default:
                  var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("cl12mlo6714a9", 32) ^ 3851798886841618761L);
                  var14 = 726979889;
                  var14 = sb.aC(var14, 1623165994);
                  break;
               case 80754374:
                  return Double.longBitsToDouble(Long.parseUnsignedLong("crpd1k0k1u84", 32) ^ -5071285121517029116L);
               case 80754375:
                  var10000 = var5;
                  var14 = 726979889;
                  var14 = sb.aD(var14, -602225909);
            }

            switch (var14) {
               case 1053161784:
               default:
                  double var8 = var10000;
                  var14 = 1150258058;
                  var14 = sb.aE(var14, -1818401810);

                  label93:
                  while (true) {
                     label88: {
                        BlockState var10;
                        switch (var14) {
                           case -1183012040:
                              break label88;
                           case -1183012039:
                              return Double.longBitsToDouble(Long.parseUnsignedLong("binjh7n0tug61", 32) ^ -4132491098006273855L);
                           case -1183012038:
                           default:
                              if (var7.getY() >= var0.getBottomY()) {
                                 var14 = (-1306201722) / 13 ^ 1132362941;
                              } else {
                                 var14 = 1756229663
                                    - -329197488
                                    + (1059526531)
                                    - (1155258863)
                                    + 1122260438;
                              }
                              continue;
                           case -1183012037:
                              var10 = var0.getBlockState(var7);
                              if (!var10.isAir()) {
                                 var14 = 692472811;
                                 var14 = sb.aH(var14, 1454179908);
                              } else {
                                 var14 = ((-400336488) + -1358663651 - -1781485530 - (716498236))
                                       / (7)
                                    - (-1115796228);
                              }
                              break;
                           case -1183012036:
                              if (var7.getY() >= var8 - Double.longBitsToDouble(Long.parseUnsignedLong("891mphj69h3fm", 32) ^ -4938520742613971466L)) {
                                 var14 = -1969433771;
                                 var14 = sb.aG(var14, 1983833570);
                              } else {
                                 var14 = 1756229663;
                                 var14 = sb.aF(var14, -78497709);
                              }
                              continue;
                        }

                        label87:
                        while (true) {
                           switch (var14) {
                              case 1016651534:
                                 break label87;
                              case 1016651535:
                              default:
                                 VoxelShape var11 = var10.getCollisionShape(var0, var7);
                                 if (!var11.isEmpty()) {
                                    var14 = 2039542883 * 1780421237 ^ 539170532;

                                    while (true) {
                                       switch (var14) {
                                          case 1984475611:
                                          default:
                                             double var12 = var7.getY() + var11.getMax(Axis.Y);
                                             if (var12 <= var3 + Double.longBitsToDouble(Long.parseUnsignedLong("9r0hshamqs298", 32) ^ -6631291549750483360L)) {
                                                var14 = -1897890927;
                                                var14 = sb.aJ(var14, 973045326);
                                                switch (var14) {
                                                   case -1172780084:
                                                      uJ.r(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("2rpcbkiii9ksk", 32) ^ 1303101206455178132L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("9sgvd83h4nkbe", 32) ^ -7042524529347014290L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("cvhom5334dbmd", 32) ^ -3474784223112024371L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("6i64ldr5suj5l", 32) ^ 6262419584956976309L)
                                                      );
                                                   case -1172780083:
                                                   default:
                                                      return var12;
                                                }
                                             }

                                             var14 = -400336488;
                                             var14 = sb.aI(var14, 2083928190);
                                             continue label87;
                                          case 1984475612:
                                             hD.o(
                                                (boolean)(1),
                                                (boolean)((int)-1003213343L ^ true),
                                                (boolean)((int)-793515249L ^ true),
                                                (boolean)(1),
                                                11,
                                                Float.intBitsToFloat(1120403456),
                                                Float.intBitsToFloat(-1082130432),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5co0n6m53blj3", 32) ^ 6224000203745515107L),
                                                (boolean)((int)332494743L ^ true),
                                                (boolean)((int)-531734829L ^ true)
                                             );
                                             fI.x(
                                                Long.parseUnsignedLong("6shts2o4vhh6a", 32) ^ -7946526870361130187L,
                                                Long.parseUnsignedLong("av8842b2ldoar", 32) ^ -5791343167155019431L,
                                                Long.parseUnsignedLong("8lkccf2hhq4nn", 32) ^ -8443813376582413578L
                                             );
                                             var14 = ((-2026970212) + (2088898339)) * -1754284451
                                                + -874589043;
                                       }
                                    }
                                 }

                                 var14 = (
                                          -400336488
                                             + -1358663651
                                             - (-1781485530)
                                             - (716498236)
                                       )
                                       / (7)
                                    - -1115796228;
                                 break;
                              case 1016651536:
                                 var7.move(0, -1, 0);
                                 var14 = 1150258058;
                                 var14 = sb.aK(var14, 917752322);
                                 continue label93;
                           }
                        }
                     }

                     jV.a();
                     return ly.G(2, Float.intBitsToFloat(1065353216));
                  }
               case 1053161785:
                  throw null;
            }
      }
   }

   public static boolean h(BlockView var0, BlockPos var1) {
      int var3 = -1196531455 ^ 548243357 ^ -1934874365;
      switch (var3) {
         case 347066271:
         default:
            BlockState var2 = var0.getBlockState(var1);
            if (var2.isAir()) {
               var3 = -372788409 - (538687113) - 1225774892;
            } else {
               var3 = -1593757445 / (3) ^ 1623826286;
            }

            switch (var3) {
               case -2137250416:
                  break;
               case -2137250415:
                  return var2.getCollisionShape(var0, var1).isEmpty();
               case -2137250414:
               default:
                  return (boolean)(1);
            }
         case 347066270:
            throw null;
      }
   }

   public static boolean i(CollisionView var0, double var1, double var3, double var5) {
      return j(var0, var1, var3, var5, Double.longBitsToDouble(Long.parseUnsignedLong("v9q3gtv0r7rh", 32) ^ 3484536291985544124L));
   }

   public static boolean j(CollisionView var0, double var1, double var3, double var5, double var7) {
      int var12 = -1952177980 - -1964107421 ^ -1198279607;
      Box var9;
      switch (var12) {
         case -1205488855:
            bX.s(-1, (boolean)(0));
            XrayBridge.withAlpha(2, 5);
         case -1205488856:
         default:
            var9 = new Box(
               var1 - Double.longBitsToDouble(Long.parseUnsignedLong("cs8dgrnkvkt2", 32) ^ 4152950757198192785L),
               var3,
               var5 - Double.longBitsToDouble(Long.parseUnsignedLong("o57rq9hb5jou", 32) ^ 3731171686360415277L),
               var1 + Double.longBitsToDouble(Long.parseUnsignedLong("9ku2md0te21cl", 32) ^ -6508997394752719194L),
               var3 + var7,
               var5 + Double.longBitsToDouble(Long.parseUnsignedLong("faejg43cii9qc", 32) ^ -3825452655663508353L)
            );
            if (var0.isSpaceEmpty(var9)) {
               var12 = 1815691297;
               var12 = sb.aA(var12, 134257707);
            } else {
               var12 = ((-1674238273) * (-1307370275) - (869042037))
                     * 2099668949
                     / (5)
                  + 547456959;
            }
      }

      while (true) {
         switch (var12) {
            case 799545714:
               oX.c(Double.longBitsToDouble(Long.parseUnsignedLong("92jeoch2leaao", 32) ^ -7976481439831611048L));
               PathManagers.getPathManager();
               var12 = Math.max(
                     -625742948 / (9) - -1028434765,
                     1734147031
                  )
                  + (1118326353);
               break;
            case 799545715:
               Iterator var10 = var0.getBlockCollisions(null, var9).iterator();
               var12 = Math.max(Math.max(-254232237, -28445876), 986848319)
                     / 2
                  - 1758162434
                  - (-1462076636);

               while (true) {
                  switch (var12) {
                     case 197338360:
                        return (boolean)(1);
                     case 197338361:
                     default:
                        if (var10.hasNext()) {
                           var12 = (1272271861) * (-1565581687) * 575033193
                              - (1132862954);
                        } else {
                           var12 = (
                                    (92364147 + (-1982389470)) * (47956021)
                                       + (-808427921)
                                 )
                                 / 12
                              - (-187498463);
                        }
                        break;
                     case 197338362:
                        return (boolean)(1);
                     case 197338363:
                        VoxelShape var11 = (VoxelShape)var10.next();
                        if (!var11.isEmpty()) {
                           var12 = (-1837713404 ^ 1860450994 ^ 790017838)
                                 + (1557778990)
                              ^ 673255835;
                        } else {
                           var12 = Math.max(661776456, -1408234281) ^ 1057947159;
                        }

                        switch (var12) {
                           case 410981981:
                           default:
                              return (boolean)(0);
                           case 410981982:
                              tm.p(-1, 15, 12, -5);
                              return (boolean)(1);
                           case 410981983:
                              var12 = Math.max(Math.max(-254232237, -28445876), 986848319)
                                    / 2
                                 - (1758162434)
                                 - -1462076636;
                        }
                  }
               }
            case 799545716:
            default:
               return (boolean)(1);
         }
      }
   }

   public static boolean k(CollisionView var0, BlockPos var1) {
      return i(
         var0,
         var1.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("a7ph6spn6o7o7", 32) ^ -7204027782795616505L),
         var1.getY(),
         var1.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("ap2j1mtratp9h", 32) ^ -7824333962004732623L)
      );
   }

   public static boolean l(CollisionView var0, BlockPos var1) {
      int var6 = 2091107062;
      var6 = sb.C(var6, 38968807);

      while (true) {
         switch (var6) {
            case 1123127562:
            default:
               BlockState var2 = var0.getBlockState(var1);
               if (var2.isAir()) {
                  var6 = -1828310111;
                  var6 = sb.x(var6, -1140947561);
               } else {
                  var6 = -2062510815 * (1221475031) / (14) + -949701786;
               }

               switch (var6) {
                  case -1012893838:
                     bX.h(-1, -1, -5);
                     bi.p(
                        100,
                        0,
                        (boolean)(0),
                        (boolean)((int)975396599L ^ true),
                        (boolean)(0),
                        (boolean)(1),
                        (boolean)((int)875875621L ^ true),
                        10
                     );
                     return (boolean)(1);
                  case -1012893837:
                  default:
                     return (boolean)((int)-1967313051L ^ true);
                  case -1012893836:
                     VoxelShape var3 = var2.getCollisionShape(var0, var1);
                     if (var3.isEmpty()) {
                        var6 = 217837204;
                        var6 = sb.y(var6, -1773296242);
                     } else {
                        var6 = 1988081346 - 926283094 ^ 415930908;
                     }

                     switch (var6) {
                        case 662920047:
                        default:
                           return (boolean)(0);
                        case 662920048:
                           double var4 = var3.getMax(Axis.Y);
                           if (var4 >= Double.longBitsToDouble(Long.parseUnsignedLong("1f8qcnk7oi3te", 32) ^ 2903892959115679077L)) {
                              var6 = -1544675502;
                              var6 = sb.A(var6, -1415205624);
                           } else {
                              var6 = -1998662937;
                              var6 = sb.z(var6, -1703453127);
                           }

                           int var10000;
                           switch (var6) {
                              case -581234133:
                                 var10000 = 0;
                                 var6 = -667920298;
                                 var6 = sb.B(var6, -107993553);
                                 break;
                              case -581234132:
                                 return (boolean)((int)-5811915L ^ true);
                              case -581234131:
                              default:
                                 var10000 = 1;
                                 var6 = (-667920298) - (-1000152926)
                                    ^ 1434882189
                                    ^ 1202059142;
                           }

                           switch (var6) {
                              case 32379071:
                              default:
                                 return (boolean)var10000;
                              case 32379072:
                                 return (boolean)(0);
                           }
                        case 662920049:
                           return (boolean)ey.C(10);
                     }
               }
            case 1123127563:
               kN.f(-3);
               var6 = -1824272010;
               var6 = sb.w(var6, -1028251690);
         }
      }
   }

   public static boolean m(CollisionView var0, BlockPos var1) {
      int var2 = 312931463;
      var2 = sb.al(var2, 82924966);

      while (true) {
         int var10000;
         switch (var2) {
            case 235272138:
               var10000 = 0;
               var2 = (-485764111) * (95883405) - (-435858317);
               break;
            case 235272139:
               if (n(var0, var1)) {
                  var2 = (1802149497) / (10) / (4) - -1397319142
                     ^ 1543318211;
               } else {
                  var2 = 438841506;
                  var2 = sb.ak(var2, 1226182770);
               }
               continue;
            case 235272140:
               var10000 = 1;
               var2 = (-485764111) * 95883405 - (-435858317);
               break;
            case 235272141:
               pK.k(2, Float.intBitsToFloat(-1082130432));
               py.C(2, 1);
               return (boolean)((int)-697807037L ^ true);
            case 235272142:
            default:
               if (k(var0, var1)) {
                  var2 = 1881806490;
                  var2 = sb.aj(var2, -562561266);
               } else {
                  var2 = 438841506;
                  var2 = sb.ai(var2, -1207508605);
               }
               continue;
         }

         switch (var2) {
            case 453277513:
               return gQ.o(-1);
            case 453277514:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean n(CollisionView var0, BlockPos var1) {
      int var5 = 1329638837;
      var5 = sb.aW(var5, -746095373);
      BlockPos var2;
      VoxelShape var4;
      switch (var5) {
         case 2017884827:
            ly.v(1, Float.intBitsToFloat(-1082130432));
         case 2017884828:
         default:
            var2 = var1.down();
            BlockState var3 = var0.getBlockState(var2);
            if (var3.isAir()) {
               var5 = 606618452;
               var5 = sb.aS(var5, -741896806);
            } else {
               var5 = Math.max(-1945307883, -1443472021) - 1282080835;
            }

            switch (var5) {
               case 1569414441:
                  ey.q(-8);
                  sZ.F(-1);
               case 1569414440:
                  var4 = var3.getCollisionShape(var0, var2);
                  if (var4.isEmpty()) {
                     var5 = 254411148;
                     var5 = sb.aU(var5, -2059765771);
                  } else {
                     var5 = -975776385;
                     var5 = sb.aT(var5, -632933084);
                  }
                  break;
               case 1569414442:
               default:
                  return (boolean)(0);
            }
      }

      while (true) {
         int var10000;
         switch (var5) {
            case -912483889:
               ct.E(
                  2,
                  10,
                  0,
                  -2,
                  0,
                  2,
                  0,
                  2,
                  16,
                  5
               );
               ey.u(0, 2, Float.intBitsToFloat(-1082130432));
               return (boolean)lO.i(
                  2, (boolean)(0), 10, -1
               );
            case -912483888:
               if (var2.getY() + var4.getMax(Axis.Y) >= var1.getY() - Double.longBitsToDouble(Long.parseUnsignedLong("dabrafvfl3l9r", 32) ^ -1489075687314851213L)) {
                  var5 = (-840110758) * (580615713) - -2004864231 ^ -2134497200;
               } else {
                  var5 = 1103899225;
                  var5 = sb.aV(var5, -1465788819);
               }
               continue;
            case -912483887:
               var10000 = 1;
               var5 = -475829811 + (1532844333) + (-1055906206);
               break;
            case -912483886:
               var10000 = 0;
               var5 = (-475829811) + 1532844333 + -1055906206;
               break;
            case -912483885:
            default:
               return (boolean)((int)-1015583573L ^ true);
         }

         switch (var5) {
            case 1108315:
               throw null;
            case 1108316:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean o(BlockState var0, VoxelShape var1) {
      int var2 = 1286173043;
      var2 = sb.s(var2, -897886456);

      int var10000;
      label34:
      while (true) {
         switch (var2) {
            case 2106334408:
               nq.g(
                  Long.parseUnsignedLong("hb6is69m18kd", 32) ^ 625106314579714717L,
                  Long.parseUnsignedLong("4li9cl4j452sg", 32) ^ 5388887534128499700L,
                  (boolean)(1),
                  2,
                  8,
                  14,
                  256,
                  4,
                  10
               );
            case 2106334412:
               if (!s(var0)) {
                  var2 = 510141995 / 5 / (5)
                     - -1357490329
                     - -728438401;
               } else {
                  var2 = Math.max((-110510693) + -1948176633, 1059789035)
                     ^ 1118241830;
               }
               break;
            case 2106334409:
               if (q(var0, var1)) {
                  var2 = Math.max(-110510693 + -1948176633, 1059789035)
                     ^ 1118241830;
               } else {
                  var2 = Math.max(1865465554, -147603330)
                     - (1068307753)
                     - -1309176609;
               }
               break;
            case 2106334410:
               var10000 = 0;
               var2 = -2019580387;
               var2 = sb.r(var2, 182499079);
               break label34;
            case 2106334411:
            default:
               if (!t(var1)) {
                  var2 = -805510501;
                  var2 = sb.p(var2, -1355940356);
               } else {
                  var2 = Math.max(-110510693 + (-1948176633), 1059789035)
                     ^ 1118241830;
               }
               break;
            case 2106334413:
               var10000 = 1;
               var2 = -2019580387;
               var2 = sb.q(var2, -1514931123);
               break label34;
         }
      }

      while (true) {
         switch (var2) {
            case -396599365:
               bB.g(1, 1000);
               var2 = (-613472319) / 2 - (-1562830505);
               break;
            case -396599364:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean p(BlockState var0) {
      int var1 = -1865320993;
      var1 = sb.v(var1, 1127163576);

      while (true) {
         int var10000;
         switch (var1) {
            case -963370971:
               if (var0.getBlock() instanceof WallBlock) {
                  var1 = ((298219673) * (-1702254315) - 90644802 ^ -2112297057)
                     - -994966612;
               } else {
                  var1 = Math.max(
                        (1543963107) + (-1751763417) - 1134613605, 122016882
                     )
                     + (-1085387849);
               }
               continue;
            case -963370970:
               ow.m(-8, 10);
               ac.e(
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(0)
               );
               return com.nnpg.aliceclient.access.b.u.b();
            case -963370969:
            default:
               if (var0 != null) {
                  var1 = 928428178;
                  var1 = sb.t(var1, -1767824507);
               } else {
                  var1 = Math.max((1543963107) + -1751763417 - 1134613605, 122016882)
                     + (-1085387849);
               }
               continue;
            case -963370968:
               var10000 = 1;
               var1 = 1515251007;
               var1 = sb.u(var1, -660064847);
               break;
            case -963370967:
               var10000 = 0;
               var1 = Math.max(1515251007, 1224698741) * 314691361
                  - (-303144554)
                  + (-67432441);
         }

         switch (var1) {
            case 1582771343:
               mJ.c(
                  0,
                  1,
                  -3,
                  0,
                  8905,
                  1,
                  12,
                  -4,
                  10
               );
               dP.u(
                  Double.longBitsToDouble(Long.parseUnsignedLong("d4ja0d8tk81", 32) ^ -4623908945150422783L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3jpnf5qr6cqnc", 32) ^ 434297397995530988L)
               );
            case 1582771344:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean q(BlockState var0, VoxelShape var1) {
      int var5 = -104464761;
      var5 = sb.bk(var5, -918334629);

      label65:
      while (true) {
         List var2;
         double[] var3;
         switch (var5) {
            case 43741318:
               var2 = var1.getBoundingBoxes();
               var3 = w(var2);
               if (var3 != null) {
                  var5 = 20683099 + (736884794) ^ -2008615881;
               } else {
                  var5 = (-1749784836)
                     + (2130338725)
                     + 570422692
                     - (951292095)
                     + 945755885
                     + 1829183278;
               }
               break;
            case 43741319:
               return (boolean)((int)1537642076L ^ true);
            case 43741320:
            default:
               if (!p(var0)) {
                  var5 = -1720939619;
                  var5 = sb.bg(var5, -98096920);
               } else {
                  var5 = 331124949;
                  var5 = sb.bf(var5, -295987241);
               }
               continue;
            case 43741321:
               break label65;
         }

         while (true) {
            switch (var5) {
               case -1520343647:
                  Box var6 = x(var2);
                  if (var6 != null) {
                     var5 = 1175211166;
                     var5 = sb.bi(var5, 153659364);
                  } else {
                     var5 = Math.max(1823237458, -712130707) + 1475563050;
                  }

                  while (true) {
                     int var10000;
                     switch (var5) {
                        case -996166788:
                           var10000 = 0;
                           var5 = -1424945038 * -1065667425 + 1058540077;
                           break;
                        case -996166787:
                           var10000 = 1;
                           var5 = -1424945038;
                           var5 = sb.bj(var5, 387058450);
                           break;
                        case -996166786:
                           gt.e(
                              (boolean)((int)1355405927L ^ true),
                              (boolean)(1),
                              (boolean)((int)-1527239561L ^ true),
                              (boolean)(0),
                              (boolean)((int)-1479447727L ^ true),
                              (boolean)((int)-402999797L ^ true),
                              (boolean)((int)1567975786L ^ true)
                           );
                           return (boolean)bX.j(
                              Long.parseUnsignedLong("apq96if3276kh", 32) ^ 5987211813486093678L, -1, 0
                           );
                        case -996166785:
                        default:
                           if (Math.min(var6.maxX - var6.minX, var6.maxZ - var6.minZ)
                              >= Double.longBitsToDouble(Long.parseUnsignedLong("bf7u99ohrepf3", 32) ^ -8626584931218918864L)) {
                              var5 = (-1106144442) / 10 - (885552343);
                           } else {
                              var5 = Math.max(1823237458, -712130707) + (1475563050);
                           }
                           continue;
                     }

                     switch (var5) {
                        case 1557031162:
                           return (boolean)((int)1100768224L ^ true);
                        case 1557031163:
                        default:
                           return (boolean)var10000;
                     }
                  }
               case -1520343646:
               default:
                  Boolean var4 = eM.j(var3);
                  if (var4 != null) {
                     var5 = 229097042;
                     var5 = sb.bh(var5, 212611057);
                     switch (var5) {
                        case 1647356719:
                           com.nnpg.aliceclient.access.b.w.c(-7, 1);
                        case 1647356720:
                        default:
                           return var4;
                     }
                  }

                  var5 = (-1749784836)
                     + 2130338725
                     + (570422692)
                     - 951292095
                     + 945755885
                     + 1829183278;
                  break;
               case -1520343645:
                  break label65;
            }
         }
      }

      nV.c(0, -4, Long.parseUnsignedLong("cps3135u10ljt", 32) ^ 3679334133478173058L);
      gD.ab(Float.intBitsToFloat(0), Float.intBitsToFloat(1073741824));
      return (boolean)((int)444692856L ^ true);
   }

   public static boolean r(BlockState var0) {
      int var1 = 857256964;
      var1 = sb.aR(var1, 554064940);

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case 823901061:
            default:
               if (var0 != null) {
                  var1 = -1861231076;
                  var1 = sb.aM(var1, -1535371883);
               } else {
                  var1 = -369088069;
                  var1 = sb.aL(var1, 1142370411);
               }
               break;
            case 823901062:
               var10000 = 0;
               var1 = -1462090852;
               var1 = sb.aQ(var1, 1243341377);
               break label25;
            case 823901063:
               aG.b(
                  Double.longBitsToDouble(Long.parseUnsignedLong("eh80583pb9q0u", 32) ^ -6270975229628717026L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("13r6ptunultlp", 32) ^ 5894325635792959161L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3neafjljrffej", 32) ^ 8915244474825162195L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("frges3vbmibhd", 32) ^ -4763159001558340051L)
               );
               var1 = (-1146455461) + (925006133) ^ 12481417;
               break;
            case 823901064:
               if (var0.getBlock() instanceof AbstractChestBlock) {
                  var1 = 1318232953;
                  var1 = sb.aO(var1, -626303853);
               } else {
                  var1 = -369088069;
                  var1 = sb.aN(var1, -935228626);
               }
               break;
            case 823901065:
               var10000 = 1;
               var1 = -1462090852;
               var1 = sb.aP(var1, -937457205);
               break label25;
         }
      }

      switch (var1) {
         case 1161932413:
            bB.j(2, 1, (boolean)((int)1451119922L ^ true));
            eT.C(
               -1,
               (boolean)(0),
               (boolean)((int)996227357L ^ true),
               (boolean)(1),
               (boolean)(0),
               (boolean)(1)
            );
         case 1161932412:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean s(BlockState var0) {
      int var1 = Math.max(1280713463 * (-167590515) - (-1236131204), -1629260255)
         ^ 1645798426;

      while (true) {
         int var10000;
         switch (var1) {
            case 1609422480:
               var10000 = 1;
               var1 = -557903908 * (813879407) ^ -1746724655 ^ -1182303206;
               break;
            case 1609422481:
               rK.a();
               as.m((boolean)((int)532235324L ^ true), (boolean)((int)-1926529917L ^ true), 8, 1);
               return wg.a();
            case 1609422482:
               if (var0.getBlock() instanceof PaneBlock) {
                  var1 = -544509501;
                  var1 = sb.ao(var1, 254914320);
               } else {
                  var1 = -749355021;
                  var1 = sb.an(var1, -1312610939);
               }
               continue;
            case 1609422483:
               if (!var0.isOf(Blocks.IRON_BARS)) {
                  var1 = -1050082041;
                  var1 = sb.aq(var1, 1255185966);
               } else {
                  var1 = -749355021;
                  var1 = sb.ap(var1, 880413514);
               }
               continue;
            case 1609422484:
               var10000 = 0;
               var1 = -557903908;
               var1 = sb.ar(var1, -1878351733);
               break;
            case 1609422485:
            default:
               if (var0 != null) {
                  var1 = 1097944973;
                  var1 = sb.am(var1, -1584425036);
               } else {
                  var1 = ((-749355021) / (13) ^ 331014080)
                     + -683051933
                     - (1720077514);
               }
               continue;
         }

         switch (var1) {
            case 823575728:
               my.v(
                  100,
                  8,
                  0,
                  -1,
                  -5,
                  0,
                  -13591
               );
               iz.r(Double.longBitsToDouble(Long.parseUnsignedLong("9du3pok68vdic", 32) ^ -2956479268142467508L), 2);
            case 823575727:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean t(VoxelShape var0) {
      int var4 = 140501308 * (-1849942377) + (-649068039)
         ^ -1672534729;
      List var1;
      double[] var2;
      switch (var4) {
         case -165822103:
            return (boolean)(0);
         case -165822102:
         default:
            var1 = var0.getBoundingBoxes();
            var2 = w(var1);
            if (var2 != null) {
               var4 = 1420649267;
               var4 = sb.ab(var4, 621079963);
            } else {
               var4 = (609817677) * (-1134653917) * (1662783031)
                  - -1300701047
                  + -1093870737;
            }
      }

      while (true) {
         switch (var4) {
            case -652468761:
               Box var5 = x(var1);
               if (var5 != null) {
                  var4 = (
                        (-478960689) * 421392533 - (873222614) - (207511566)
                           ^ 632757853
                     )
                     + 1804140809;
               } else {
                  var4 = 541418999 - (-974982208) - -1540398112
                     ^ 1457234563;
               }

               while (true) {
                  int var10000;
                  switch (var4) {
                     case -521622318:
                        throw null;
                     case -521622317:
                     default:
                        if (var5.maxX - var5.minX >= Double.longBitsToDouble(Long.parseUnsignedLong("7dj9467pcrqtc", 32) ^ 5265512575995477119L)) {
                           var4 = Math.max(
                                 -188941325 + -1082995350,
                                 368413110
                              )
                              - (890035424);
                        } else {
                           var4 = 1722534095;
                           var4 = sb.ae(var4, 1128290264);
                        }
                        continue;
                     case -521622316:
                        var10000 = 0;
                        var4 = -749447882;
                        var4 = sb.ah(var4, -2010337787);
                        break;
                     case -521622315:
                        var10000 = 1;
                        var4 = -749447882;
                        var4 = sb.ag(var4, 327977739);
                        break;
                     case -521622314:
                        if (var5.maxZ - var5.minZ >= Double.longBitsToDouble(Long.parseUnsignedLong("22qcpff2ec8po", 32) ^ 2213068967019558123L)) {
                           var4 = 1459573277 * (1234769559) + 1189855162;
                        } else {
                           var4 = 1722534095;
                           var4 = sb.af(var4, -760094069);
                        }
                        continue;
                  }

                  switch (var4) {
                     case 1505907670:
                        jA.i(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(-1082130432));
                     case 1505907669:
                     default:
                        return (boolean)var10000;
                  }
               }
            case -652468760:
            default:
               Boolean var3 = eM.i(var2);
               if (var3 == null) {
                  var4 = 609817677;
                  var4 = sb.ac(var4, -194390576);
                  break;
               } else {
                  var4 = 1710563868;
                  var4 = sb.ad(var4, -1193971726);
                  switch (var4) {
                     case 891132075:
                        break;
                     case 891132076:
                     default:
                        return var3;
                  }
               }
            case -652468759:
               af.w(11);
               return (boolean)(1);
         }
      }
   }

   public static Box u(VoxelShape var0) {
      return v(var0.getBoundingBoxes());
   }

   public static Box v(List<Box> var0) {
      int var3 = -647889665;
      var3 = sb.f(var3, -2119866348);
      double[] var1;
      switch (var3) {
         case 217112732:
         default:
            var1 = w(var0);
            if (var1 != null) {
               var3 = -1939923809;
               var3 = sb.a(var3, -649063279);
            } else {
               var3 = (-1320651581 * -175125697 ^ -94381285 ^ -698199598)
                  + 1456947716;
            }
            break;
         case 217112733:
            return R.ag(
               Double.longBitsToDouble(Long.parseUnsignedLong("904n6vavg7mhc", 32) ^ -3453443999618835924L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3brb39a5vltke", 32) ^ 8497557243745203854L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9bmr9h63k9262", 32) ^ -6184733623862392638L)
            );
      }

      while (true) {
         switch (var3) {
            case 406657079:
               throw null;
            case 406657080:
               return x(var0);
            case 406657081:
         }

         double[] var2 = eM.h(var1);
         if (var2 != null) {
            var3 = -445882074;
            var3 = sb.c(var3, -878008383);

            while (true) {
               switch (var3) {
                  case 1344912376:
                     return new Box(
                        var2[0],
                        var2[1],
                        var2[2],
                        var2[3],
                        var2[4],
                        var2[5]
                     );
                  case 1344912377:
                     return null;
                  case 1344912378:
                  default:
                     if (var2.length == 0) {
                        var3 = -1027890255;
                        var3 = sb.e(var3, 1170274960);
                     } else {
                        var3 = -1214363576;
                        var3 = sb.d(var3, -479022376);
                     }
                     break;
                  case 1344912379:
                     lZ.k(
                        1,
                        0,
                        3,
                        31,
                        -1,
                        0,
                        -8417,
                        2,
                        545
                     );
                     ct.z(
                        16,
                        10,
                        0,
                        1,
                        1,
                        1,
                        16,
                        1000,
                        -1
                     );
                     var3 = ((-1267481073) - (-964303022)) / 7
                           - 1945104856
                        ^ -1588030929;
               }
            }
         }

         var3 = -1320651581;
         var3 = sb.b(var3, 1357607227);
      }
   }

   private static double[] w(List<Box> var0) {
      int var6 = (2014702522) * -843857179 ^ -435043517;

      while (true) {
         switch (var6) {
            case 727519775:
               return null;
            case 727519776:
               int var1 = var0.size();
               if (var1 > 4096) {
                  var6 = Math.max(-14252426, 1880833811) * (1356911395)
                     + (-1861532253);
               } else {
                  var6 = 1877913393;
                  var6 = sb.at(var6, -1362707734);
               }

               switch (var6) {
                  case 2053213755:
                     dz.x(1, 0, 1);
                     gc.a();
                     return ci.l(
                        Double.longBitsToDouble(Long.parseUnsignedLong("7pkt875rt49bi", 32) ^ 4383031827138487666L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("d96fq54275qcm", 32) ^ -1483379548166624874L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("agqbrc2icg73f", 32) ^ -1699691729343996817L),
                        Float.intBitsToFloat(1056964608),
                        Float.intBitsToFloat(1073741824),
                        Double.longBitsToDouble(Long.parseUnsignedLong("d5h2hotqivdf0", 32) ^ -7860380282515376672L)
                     );
                  case 2053213756:
                  default:
                     return null;
                  case 2053213757:
                     double[] var2 = new double[var1 * (6)];
                     int var3 = 0;
                     Iterator var4 = var0.iterator();
                     var6 = -1421826023;
                     var6 = sb.au(var6, 397747593);

                     while (true) {
                        switch (var6) {
                           case -1514760674:
                              return var2;
                           case -1514760672:
                              Box var5 = (Box)var4.next();
                              var2[var3++] = var5.minX;
                              var2[var3++] = var5.minY;
                              var2[var3++] = var5.minZ;
                              var2[var3++] = var5.maxX;
                              var2[var3++] = var5.maxY;
                              var2[var3++] = var5.maxZ;
                              var6 = -1421826023 * (-1523269901) - (662669212);
                              break;
                           case -1514760671:
                              XrayBridge.blockAlpha();
                           case -1514760673:
                           default:
                              if (var4.hasNext()) {
                                 var6 = (
                                          2126358218 * -1996556381 * (486172249)
                                             + -1450706570
                                       )
                                       / 14
                                    ^ -1493875673;
                              } else {
                                 var6 = 1070169634;
                                 var6 = sb.av(var6, -629592212);
                              }
                        }
                     }
               }
            case 727519777:
            default:
               if (!eM.a()) {
                  var6 = (
                        (2056361851) * -1792980687 * 1773922255 + -1239530079
                           ^ 1082237774
                     )
                     - (-1850593495);
               } else {
                  var6 = -2135742321;
                  var6 = sb.as(var6, 1175181733);
               }
               break;
            case 727519778:
               return nQ.A(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e3no6u24q13td", 32) ^ -2436721243213230163L),
                  2,
                  8,
                  -1,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("89ea2fss1uo2u", 32) ^ 4276522435334856798L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4dcq8gjehhitv", 32) ^ -485464599343608897L)
               );
         }
      }
   }

   private static Box x(List<Box> var0) {
      int var15 = -1983175062;
      var15 = sb.R(var15, -1359640985);

      while (true) {
         switch (var15) {
            case 1197120087:
               bX.D(-6, -1, -1);
               var15 = -904041185;
               var15 = sb.D(var15, -1421082917);
               break;
            case 1197120088:
            default:
               double var1 = Double.longBitsToDouble(Long.parseUnsignedLong("749muu3kv4dg5", 32) ^ -8226142543047150075L);
               Iterator var3 = var0.iterator();
               var15 = Math.max(
                     (-1202537255 - 1023691312) * (1222182153) / 15,
                     244377645
                  )
                  ^ 898547228;

               label115:
               while (true) {
                  switch (var15) {
                     case 991843885:
                        nV.g(
                           (boolean)((int)1868678631L ^ true),
                           (boolean)((int)-323152011L ^ true),
                           (boolean)((int)-1010638554L ^ true),
                           (boolean)(0),
                           (boolean)((int)-359226505L ^ true),
                           (boolean)(0)
                        );
                        qR.a();
                        return null;
                     case 991843886:
                        Box var4 = (Box)var3.next();
                        if (var4.maxY <= Double.longBitsToDouble(Long.parseUnsignedLong("e30nukb1uqk85", 32) ^ -2196913693178113787L)) {
                           var15 = Math.max(
                                 (-1202537255 - (1023691312))
                                    * 1222182153
                                    / (15),
                                 244377645
                              )
                              ^ 898547228;
                           break;
                        } else {
                           var15 = 80322428
                              ^ -7983890
                              ^ -14994729
                              ^ -914735582;

                           while (true) {
                              switch (var15) {
                                 case -852574361:
                                 default:
                                    if (var4.maxX <= 0.2) {
                                       var15 = Math.max(
                                             ((-1202537255) - 1023691312)
                                                * (1222182153)
                                                / 15,
                                             244377645
                                          )
                                          ^ 898547228;
                                       continue label115;
                                    }

                                    var15 = (-188219175 - 935837112) / 10
                                       + -1091352932
                                       - -351184203;
                                    break;
                                 case -852574360:
                                    if (var4.minZ >= Double.longBitsToDouble(Long.parseUnsignedLong("6nl1175nar7nq", 32) ^ 6070210874246956896L)) {
                                       var15 = 288666905;
                                       var15 = sb.H(var15, -1804357289);
                                    } else {
                                       var15 = -298528597;
                                       var15 = sb.G(var15, -1224331106);
                                    }
                                    break;
                                 case -852574359:
                                    eJ.h(Double.longBitsToDouble(Long.parseUnsignedLong("93mrg393jo599", 32) ^ -3324940641716398807L));
                                 case -852574357:
                                    if (var4.minX >= Double.longBitsToDouble(Long.parseUnsignedLong("354cbtf1735uk", 32) ^ 970546002075848270L)) {
                                       var15 = Math.max(
                                             (-1202537255 - 1023691312)
                                                * 1222182153
                                                / 15,
                                             244377645
                                          )
                                          ^ 898547228;
                                       continue label115;
                                    }

                                    var15 = (
                                             Math.max(-1474056117, -640526450) * 1203199557
                                                ^ 766519123
                                          )
                                          * 1458300383
                                       ^ 1471659553;
                                    break;
                                 case -852574358:
                                    if (var4.maxZ <= Double.longBitsToDouble(Long.parseUnsignedLong("com1k8561tigk", 32) ^ -895743704063061106L)) {
                                       var15 = -1202537255;
                                       var15 = sb.F(var15, 1357744770);
                                       continue label115;
                                    }

                                    var15 = (-991409330) / 14
                                       + (1689353568)
                                       + (1823854320);
                                    break;
                                 case -852574356:
                                    var15 = -1202537255;
                                    var15 = sb.I(var15, -76668506);
                                    continue label115;
                                 case -852574355:
                                    var1 = Math.max(var1, var4.maxY);
                                    var15 = -1202537255;
                                    var15 = sb.J(var15, 925848497);
                                    continue label115;
                              }
                           }
                        }
                     case 991843887:
                        return null;
                     case 991843888:
                        if (var1 == Double.longBitsToDouble(Long.parseUnsignedLong("4epch6o6iobt", 32) ^ -158984391959682691L)) {
                           var15 = Math.max(-1310641262, 295442766) + (696401121);
                        } else {
                           var15 = (1734336920 - (58654295) ^ -745723943)
                              + 421779544
                              - (-1905047874);
                        }
                        break;
                     case 991843889:
                     default:
                        if (var3.hasNext()) {
                           var15 = (-1029382581 + -585941515)
                                 / 4
                                 / 7
                                 * (-1927979041)
                              ^ -1967334836;
                        } else {
                           var15 = -175083253;
                           var15 = sb.E(var15, -598269288);
                        }
                        break;
                     case 991843890:
                        double var16 = Double.longBitsToDouble(Long.parseUnsignedLong("ceff7spgrorbr", 32) ^ -518503405409505925L);
                        double var5 = Double.longBitsToDouble(Long.parseUnsignedLong("qa5pdmhoh4jj", 32) ^ 3663882177412108915L);
                        double var7 = Double.longBitsToDouble(Long.parseUnsignedLong("f6usbejfnsglc", 32) ^ -901973966275591508L);
                        double var9 = Double.longBitsToDouble(Long.parseUnsignedLong("66obpiokfr1ns", 32) ^ 7161138568335558396L);
                        double var11 = var1;
                        Iterator var13 = var0.iterator();
                        var15 = Math.max(1357258581, 1821451157) / (13)
                           - -1407398743;

                        label99:
                        while (true) {
                           Box var14;
                           switch (var15) {
                              case 1547510369:
                                 return new Box(var16, var11, var5, var7, var1, var9);
                              case 1547510370:
                              default:
                                 if (var13.hasNext()) {
                                    var15 = -1076184710;
                                    var15 = sb.K(var15, -1929621066);
                                 } else {
                                    var15 = Math.max(
                                          496105967 - 778179663 + (1574849123),
                                          -773223819
                                       )
                                       - (145328956)
                                       - -400063898;
                                 }
                                 continue;
                              case 1547510371:
                                 throw null;
                              case 1547510372:
                                 var14 = (Box)var13.next();
                                 if (Math.abs(var14.maxY - var1) > Double.longBitsToDouble(Long.parseUnsignedLong("3i5cj8re2ed7s", 32) ^ 550940750210324849L)) {
                                    var15 = 1357258581;
                                    var15 = sb.L(var15, 55515085);
                                    continue;
                                 }

                                 var15 = (
                                       (-603108382 + (-1420108398)) * 1372754379
                                          ^ 811905601
                                    )
                                    - (-1261275231);
                           }

                           while (true) {
                              switch (var15) {
                                 case 1871489307:
                                    if (var14.maxZ <= Double.longBitsToDouble(Long.parseUnsignedLong("23qt895202vbu", 32) ^ 2171352743486743780L)) {
                                       var15 = Math.max(1357258581, 1821451157) / (13)
                                          - -1407398743;
                                       continue label99;
                                    }

                                    var15 = -780101261;
                                    var15 = sb.O(var15, -725543);
                                    break;
                                 case 1871489308:
                                 default:
                                    if (var14.maxX <= Double.longBitsToDouble(Long.parseUnsignedLong("811cdq5oj475f", 32) ^ -4662329210861550283L)) {
                                       var15 = 1357258581;
                                       var15 = sb.M(var15, 921382010);
                                       continue label99;
                                    }

                                    var15 = 1662266553 * 443207565
                                       ^ 1600950779;
                                    break;
                                 case 1871489309:
                                    var16 = Math.min(var16, var14.minX);
                                    var7 = Math.max(var7, var14.maxX);
                                    var5 = Math.min(var5, var14.minZ);
                                    var9 = Math.max(var9, var14.maxZ);
                                    var11 = Math.min(var11, var14.minY);
                                    var15 = Math.max(1357258581, 1821451157) / 13
                                       - (-1407398743);
                                    continue label99;
                                 case 1871489310:
                                    if (var14.minX >= Double.longBitsToDouble(Long.parseUnsignedLong("ei6aa0pe5cah0", 32) ^ -2958632272010431558L)) {
                                       var15 = Math.max(1357258581, 1821451157) / 13 - (-1407398743);
                                       continue label99;
                                    }

                                    var15 = 1155481983;
                                    var15 = sb.N(var15, 2095094232);
                                    break;
                                 case 1871489311:
                                    qk.h(Double.longBitsToDouble(Long.parseUnsignedLong("el20gshp7av6b", 32) ^ -6158653917070263093L));
                                    iO.f(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("flei7lffteik2", 32) ^ -5003420382488212862L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("169pabdidvvca", 32) ^ 5998559800703581578L)
                                    );
                                    return null;
                                 case 1871489312:
                                    if (var14.minZ >= Double.longBitsToDouble(Long.parseUnsignedLong("4augtlvi7vhmo", 32) ^ 8832548663779024706L)) {
                                       var15 = 1671098727;
                                       var15 = sb.Q(var15, -659706455);
                                    } else {
                                       var15 = -958294870;
                                       var15 = sb.P(var15, -1577202640);
                                    }
                                    break;
                                 case 1871489313:
                                    var15 = Math.max(1357258581, 1821451157) / 13
                                       - -1407398743;
                                    continue label99;
                              }
                           }
                        }
                  }
               }
         }
      }
   }

   public static Vec3d y(BlockPos var0) {
      return Vec3d.ofCenter(var0);
   }

   static {
boolean[] var10000 = new boolean[5];
      var10000[0] = (boolean)(0);
      var10000[1] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("aekf334gkd4t0", 32) ^ -7448422611622128736L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5nqjvfcj9k0r0", 32) ^ 6623246368907068256L)
            )
            > 0
         ? 1
         : 0);
      var10000[2] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("6f0ljpojb2n9", 32) ^ 4844771069392161513L),
               Double.longBitsToDouble(Long.parseUnsignedLong("534aa8qjufthr", 32) ^ 5877560656020371003L)
            )
            > 0
         ? 1
         : 0);
      var10000[3] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("4oe6je1gg4ph6", 32) ^ 878434406954591782L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dico3qmk9c4om", 32) ^ -2795886727475621098L)
            )
            > 0
         ? 1
         : 0);
      var10000[4] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("16hfha1hdiuek", 32) ^ 6004971005726521812L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ctafa6l02f5ab", 32) ^ -3555052916401793717L)
            )
            > 0
         ? 1
         : 0);
      s = var10000;
      var10000 = new boolean[4];
      var10000[0] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("anjggl95ul99n", 32) ^ -6066893324417325769L),
               Double.longBitsToDouble(Long.parseUnsignedLong("kt49lsie3q6o", 32) ^ 3856358566267054296L)
            )
            > 0
         ? 1
         : 0);
      var10000[1] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("2t9mb1dg4hck0", 32) ^ 1249409196362347136L),
               Double.longBitsToDouble(Long.parseUnsignedLong("232867u6djjrj", 32) ^ 2195793163335618419L)
            )
            > 0
         ? 1
         : 0);
      var10000[2] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("e8511rbcst4q9", 32) ^ -6623631928114375863L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2ch7bpidlhaus", 32) ^ 1852364610768251868L)
            )
            > 0
         ? 1
         : 0);
      var10000[3] = (boolean)(b(
               Double.longBitsToDouble(Long.parseUnsignedLong("fot3a0mk08194", 32) ^ -4864896924940761820L),
               Double.longBitsToDouble(Long.parseUnsignedLong("csamj4t5dai8h", 32) ^ -1019270199933318895L)
            )
            > 0
         ? 1
         : 0);
      t = var10000;
   }

}
