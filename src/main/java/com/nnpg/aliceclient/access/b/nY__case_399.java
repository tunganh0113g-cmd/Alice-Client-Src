package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.SmpPaymentBridge;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.PistonBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class nY {
   private static volatile qF a;
   private static volatile Set<BlockPos> b = Set.of();
   private static volatile Set<BlockPos> c = Set.of();
   private static volatile eu d;
   private static volatile cf e;
private nY() {
   }

   public static void a(Set<BlockPos> var0) {
      int var1 = -1353540806 / 11 + 613949600;

      while (true) {
         Set var10000;
         switch (var1) {
            case 490900432:
               throw null;
            case 490900433:
               var10000 = Set.copyOf(var0);
               var1 = 574551102;
               var1 = tO.P(var1, -961517400);
               break;
            case 490900434:
               var10000 = Set.of();
               var1 = 574551102;
               var1 = tO.O(var1, 1520062422);
               break;
            case 490900435:
               if (var0.isEmpty()) {
                  var1 = -279334321 - -770234755;
               } else {
                  var1 = Math.max(1433351577 / 3, 1301649630) - 1040748460
                     ^ 315589347;
               }
               continue;
            case 490900436:
            default:
               if (var0 != null) {
                  var1 = 2096996147 - (1363138320) + (-242957392);
               } else {
                  var1 = 1718893382;
                  var1 = tO.N(var1, -488636793);
               }
               continue;
         }

         switch (var1) {
            case -106232384:
               lI.valuecase -106232383:
            default:
               b = var10000;
               return;
         }
      }
   }

   public static boolean b(BlockPos var0) {
      int var1 = ((-1436683210) + (1611671041))
            / (16)
            / 6
            * -1656433623
         - (1560828577);

      while (true) {
         int var10000;
         switch (var1) {
            case 1396253800:
               var10000 = 1;
               var1 = -1357919316 - -2144311723 ^ 1741909528;
               break;
            case 1396253801:
               throw null;
            case 1396253802:
               if (b.contains(var0)) {
                  var1 = 527913211 / 12 + -2017324221
                     ^ -648511894;
               } else {
                  var1 = 915834412;
                  var1 = tO.E(var1, -1307131167);
               }
               continue;
            case 1396253803:
               var10000 = 0;
               var1 = -1357919316;
               var1 = tO.F(var1, 234476174);
               break;
            case 1396253804:
            default:
               if (var0 != null) {
                  var1 = 4077545;
                  var1 = tO.D(var1, 578719896);
               } else {
                  var1 = (915834412 + (-1225962016) ^ 775697339)
                     + (-2033964174)
                     - -146084162;
               }
               continue;
         }

         switch (var1) {
            case 1225526094:
               throw null;
            case 1225526095:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static void c(Set<BlockPos> var0) {
      int var1 = 1529389139 - 12200438;

      Set var10000;
      label29:
      while (true) {
         switch (var1) {
            case 1517188699:
               if (var0.isEmpty()) {
                  var1 = (-445437937) * (50500917) ^ 1579708485;
               } else {
                  var1 = ((-2140712324) - (313807929)) / 7 / (14)
                     ^ -49892296
                     ^ -1502196285;
               }
               break;
            case 1517188700:
               var10000 = Set.copyOf(var0);
               var1 = -1304349541 - (492060946) + -526337936;
               break label29;
            case 1517188701:
            default:
               if (var0 != null) {
                  var1 = (1730990334) + (-1670563523) - (-1456761888);
               } else {
                  var1 = -445437937 * 50500917 ^ 1579708485;
               }
               break;
            case 1517188703:
               jI.n(
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bfru7bjd5snft", 32) ^ -5192712643720356355L),
                  0
               );
               J.B(1, 0, 2, 8);
            case 1517188702:
               var10000 = Set.of();
               var1 = -1304349541 - (492060946) + (-526337936);
               break label29;
         }
      }

      while (true) {
         switch (var1) {
            case 1972218873:
            default:
               c = var10000;
               return;
            case 1972218874:
               iO.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("60j18elolt748", 32) ^ 2327279592322014344L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("44codm9v3iqi3", 32) ^ -161270101382174141L)
               );
               mK.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3343e3cq1jjgr", 32) ^ 8183161586049469979L),
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d1t1cpr06h14e", 32) ^ -8001721371427568498L)
               );
               var1 = 577450019 * 1040823703 / (7) + (-1087347595);
         }
      }
   }

   public static boolean d(BlockPos var0) {
      int var1 = ((-1232619206) / 14 ^ -756694075 ^ -113120566)
            - (-84581231)
         ^ 1797650986;

      while (true) {
         int var10000;
         switch (var1) {
            case -1119173242:
               U.e(
                  0,
                  100,
                  10,
                  10,
                  0
               );
               mD.n(
                  (boolean)((int)1967058433L ^ true),
                  (boolean)((int)581360904L ^ true),
                  true,
                  (boolean)((int)-279360054L ^ true),
                  (boolean)(1),
                  Float.intBitsToFloat(-1082130432)
               );
               return bi.o(256);
            case -1119173241:
               var10000 = 0;
               var1 = -190369840;
               var1 = tO.c(var1, -1174682381);
               break;
            case -1119173240:
               if (c.contains(var0)) {
                  var1 = Math.max(-1436038348, 287222147) - (1406395385);
               } else {
                  var1 = 852134444;
                  var1 = tO.a(var1, -1402868721);
               }
               continue;
            case -1119173239:
            default:
               if (var0 != null) {
                  var1 = (1311746959 + (115026227)) / 8 + -1297519888;
               } else {
                  var1 = Math.max(
                        Math.max(852134444 ^ 2035783082, 873504726), 1360329526
                     )
                     - 547192916
                     + (-1932309851);
               }
               continue;
            case -1119173238:
               var10000 = 1;
               var1 = -190369840;
               var1 = tO.b(var1, -2130435098);
         }

         switch (var1) {
            case 2116967297:
            default:
               return (boolean)var10000;
            case 2116967298:
               throw null;
         }
      }
   }

   public static void e(qF var0) {
      a = var0;
   }

   public static void f(eu var0) {
      d = var0;
   }

   public static void g(cf var0) {
      e = var0;
   }

   public static cf h() {
      return e;
   }

   public static SchematicWork i(BlockState var0, BlockView var1, BlockPos var2) {
      return l(var0, var1, var2, j(var0, var1, var2), (boolean)(1));
   }

   public static SchematicWork j(BlockState var0, BlockView var1, BlockPos var2) {
      int var5 = 982598142;
      var5 = tO.az(var5, 1389528319);

      while (true) {
         switch (var5) {
            case -365679324:
               gn.m(-1, (boolean)(1));
               var5 = -1473398309 / 16 / (16) * 712418283
                  ^ 1039782588;
               break;
            case -365679323:
            default:
               SchematicWork var3 = o(var0, var1, var2);
               qF var4 = a;
               if (var4 != null) {
                  var5 = Math.max(-1144447276, -547314450)
                     - (1057840560)
                     - 296134467;
               } else {
                  var5 = -1035964280;
                  var5 = tO.aw(var5, 996435439);
               }

               SchematicWork var10000;
               label32:
               while (true) {
                  switch (var5) {
                     case -1901289480:
                        var10000 = var3;
                        var5 = -430430482 + -1723988168;
                        break label32;
                     case -1901289479:
                        var10000 = var4.classify(var0, var1.getBlockState(var2), var3);
                        var5 = 1558918163;
                        var5 = tO.ay(var5, 1247344416);
                        break label32;
                     case -1901289478:
                        tM.n(
                           0,
                           8,
                           64,
                           0,
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("3slpm669pidel", 32) ^ 9083257085010458069L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8g6sr3rsmjvso", 32) ^ -5193887187905937512L)
                        );
                     case -1901289477:
                     default:
                        if (var1 != null) {
                           var5 = Math.max(1620745506 * (2142111371), -2078338021)
                                 * -63501895
                                 * (1641114695)
                              ^ 622867606;
                        } else {
                           var5 = -1035964280;
                           var5 = tO.ax(var5, 1984802840);
                        }
                        break;
                     case -1901289476:
                        if (var2 == null) {
                           var5 = (
                                    (-1035964280)
                                       - (-1055774541)
                                       + (-979005609)
                                       - (-1946382000)
                                 )
                                 / (10)
                              + (-2000008145);
                        } else {
                           var5 = (-1405183547 / (7) ^ 1430705902)
                              + (-312575887);
                        }
                  }
               }

               switch (var5) {
                  case 2140548646:
                  default:
                     return var10000;
                  case 2140548647:
                     eM.e(-2);
                     return null;
               }
         }
      }
   }

   public static SchematicWork k(BlockState var0, BlockView var1, BlockPos var2) {
      return l(var0, var1, var2, o(var0, var1, var2), (boolean)(0));
   }

   private static SchematicWork l(BlockState var0, BlockView var1, BlockPos var2, SchematicWork var3, boolean var4) {
      int var7 = -339783401;
      var7 = tO.i(var7, -1167809717);

      while (true) {
         switch (var7) {
            case -1866503815:
            default:
               eu var5 = d;
               if (var5 != null) {
                  var7 = Math.max(
                        (-278381863) * 1168322701 * 1707405893, 1649932204
                     )
                     ^ 1098955614;
               } else {
                  var7 = 1006862066 / (3) ^ 936797861;
               }

               while (true) {
                  switch (var7) {
                     case 601312495:
                        if (var2 != null) {
                           var7 = 606764914 - 5452415;
                        } else {
                           var7 = (1006862066) / 3 ^ 936797861;
                        }
                        break;
                     case 601312496:
                        if (var0.isAir()) {
                           var7 = 1006862066;
                           var7 = tO.g(var7, 2134263735);
                        } else {
                           var7 = 2072955119 - (1471642619);
                        }
                        break;
                     case 601312497:
                        throw null;
                     case 601312498:
                     default:
                        if (var1 != null) {
                           var7 = (
                                 -1715736544 + -1604523737 - (-400492695)
                                    ^ -1820166602
                              )
                              + 1633793287;
                        } else {
                           var7 = 1006862066;
                           var7 = tO.e(var7, 1080531559);
                        }
                        break;
                     case 601312499:
                        if (var0 != null) {
                           var7 = 2100638678 - (1182686474) - (316639708);
                        } else {
                           var7 = 1006862066;
                           var7 = tO.f(var7, 1727724277);
                        }
                        break;
                     case 601312500:
                        BlockState var6 = var1.getBlockState(var2);
                        if (m(var0, var6, var2)) {
                           var7 = 1335342474;
                           var7 = tO.h(var7, -1899723606);
                        } else {
                           var7 = (-1571147846) + (1029865568) ^ -388100242;
                        }

                        while (true) {
                           switch (var7) {
                              case 929218418:
                                 nq.m(
                                    Long.parseUnsignedLong("4icglafcfe53u", 32) ^ 5274301563470812286L,
                                    Long.parseUnsignedLong("9q813vj016e44", 32) ^ -7124655042038908794L,
                                    11
                                 );
                                 jT.p(10, 2);
                                 var7 = -451273052 + (-755227558) + (288098207);
                                 break;
                              case 929218419:
                              default:
                                 return var3;
                              case 929218420:
                                 return var5.apply(var0, var6, var2, var3, var4, c.contains(var2));
                           }
                        }
                     case 601312501:
                        return var3;
                  }
               }
            case -1866503814:
               InvUtils.move();
               pG.H(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1vkta94atv6au", 32) ^ -6907490172579899042L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e3iggluc20dii", 32) ^ -2433614302282762670L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a52v46dt4fi0u", 32) ^ 2124542558981310494L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1pb3okcj4qep9", 32) ^ 6677844989601200937L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1854u8ldqd1la", 32) ^ 6066522718795630250L)
               );
               var7 = -219754613;
               var7 = tO.d(var7, 669721356);
         }
      }
   }

   public static boolean m(BlockState var0, BlockState var1, BlockPos var2) {
      int var4 = (-1316368592) / (3) - -1445216824;
      cf var3;
      switch (var4) {
         case 1006427294:
         default:
            var3 = e;
            if (var3 != null) {
               var4 = 1643363202;
               var4 = tO.H(var4, 835948432);
            } else {
               var4 = -210219392;
               var4 = tO.G(var4, 1561584264);
            }
            break;
         case 1006427295:
            ai.k(
               -1,
               0,
               0,
               5,
               11,
               2,
               -1
            );
            SmpPaymentBridge.completionCommand();
            return (boolean)(1);
      }

      int var10000;
      label42:
      while (true) {
         switch (var4) {
            case 675607134:
               var10000 = 0;
               var4 = (((-1833149618) + (1006291189)) / (9) ^ -1460863766)
                  + 545478817;
               break label42;
            case 675607135:
               var10000 = 1;
               var4 = -1833149618;
               var4 = tO.M(var4, 1344298465);
               break label42;
            case 675607137:
               dM.a();
               uw.n(
                  Float.intBitsToFloat(1097859072),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1090519040),
                  3
               );
            case 675607136:
               if (!c.contains(var2)) {
                  var4 = (((1980583916) - -1217044803) * (446967509) ^ -1835396918)
                     - 1557746483
                     + -908446012;
               } else {
                  var4 = ((-210219392) - (-1282810848) ^ 624753399)
                        / (13)
                     - -640991354;
               }
               break;
            case 675607138:
               if (var3.product(var0, var1, var2)) {
                  var4 = 452589278;
                  var4 = tO.L(var4, -129099826);
               } else {
                  var4 = -210219392;
                  var4 = tO.K(var4, 1757675248);
               }
               break;
            case 675607139:
            default:
               if (var2 != null) {
                  var4 = 139550998;
                  var4 = tO.J(var4, -385893714);
               } else {
                  var4 = -210219392;
                  var4 = tO.I(var4, -690697077);
               }
         }
      }

      while (true) {
         switch (var4) {
            case 1928213809:
            default:
               return (boolean)var10000;
            case 1928213810:
               jA.l(2);
               var4 = Math.max(
                     ((76751003) + -526513435) / (8) * -681006301,
                     271176146
                  )
                  ^ -639977288;
         }
      }
   }

   public static boolean n(BlockState var0, BlockView var1, BlockPos var2) {
      int var4 = 1493188753;
      var4 = tO.C(var4, 1560159396);

      while (true) {
         switch (var4) {
            case 1735895624:
               return (boolean)((int)1017417759L ^ true);
            case 1735895625:
            default:
               if (var0 != null) {
                  var4 = (-1270807025 / 10 ^ -423979073) - (-1218525581);
               } else {
                  var4 = ((1664349368) * (1871473397) - 82482866)
                        * (-1119996939)
                     ^ 2054835926;
               }
               break;
            case 1735895626:
               if (!var0.isAir()) {
                  var4 = Math.max(Math.max(-212538478, 453525303), -615021875)
                     ^ 2088736124;
               } else {
                  var4 = (1664349368 * 1871473397 - 82482866) * (-1119996939)
                     ^ 2054835926;
               }
               break;
            case 1735895627:
               if (var1 != null) {
                  var4 = -326653791 * (1604572139) ^ 1769002119;
               } else {
                  var4 = 1664349368;
                  var4 = tO.u(var4, -1662418423);
               }
               break;
            case 1735895628:
               if (var2 == null) {
                  var4 = 1664349368;
                  var4 = tO.v(var4, -889936401);
               } else {
                  var4 = (-800602898) - (524194895) + (-1925198870) - (-690924997);
               }
               break;
            case 1735895629:
               bp.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("38l7ovgaavers", 32) ^ 8390479867353742204L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cdu8f4a4ooegg", 32) ^ -4109236543987893744L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("11suf6ngvdaso", 32) ^ 1221547754278792088L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("98drv25f58jqv", 32) ^ 3154629776570077023L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dfia92icb4ikb", 32) ^ 1727492284883290763L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2ogjvapqb1ln3", 32) ^ 3189251495433393891L)
               );
               return (boolean)FullbrightBridge.block(64);
            case 1735895630:
               BlockState var3 = var1.getBlockState(var2);
               if (!m(var0, var3, var2)) {
                  var4 = -1900054827;
                  var4 = tO.x(var4, -327892647);
               } else {
                  var4 = -1898379249;
                  var4 = tO.w(var4, -1218208688);
               }

               boolean var10000;
               label53:
               while (true) {
                  switch (var4) {
                     case -1864347581:
                        var10000 = false;
                        var4 = 1201878776;
                        var4 = tO.B(var4, 453227382);
                        break label53;
                     case -1864347580:
                        BuildRepairBridge.suppressVanillaMining();
                        iC.j(2, 0, 32, 5);
                     case -1864347578:
                     default:
                        if (ls.d(var0, var3)) {
                           var4 = 891843233;
                           var4 = tO.z(var4, 1852634112);
                        } else {
                           var4 = -1898379249;
                           var4 = tO.y(var4, -1773117265);
                        }
                        break;
                     case -1864347579:
                        if (j(var0, var1, var2) == SchematicWork.COMPLETE) {
                           var4 = (131417281 ^ -868246193 ^ -264791035)
                              + (1426262716);
                        } else {
                           var4 = -1898379249;
                           var4 = tO.A(var4, -1103510029);
                        }
                        break;
                     case -1864347577:
                        var10000 = true;
                        var4 = 1201878776 * (-642026703) + -1516572240;
                        break label53;
                  }
               }

               switch (var4) {
                  case 212983591:
                     throw null;
                  case 212983592:
                  default:
                     return var10000;
               }
         }
      }
   }

   private static SchematicWork o(BlockState var0, BlockView var1, BlockPos var2) {
      int var7 = 122245951;
      var7 = tO.ar(var7, 1204852074);

      while (true) {
         switch (var7) {
            case -58881340:
               jT.o(
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("30s988n4bet69", 32) ^ -8106153574104861495L),
                  0,
                  2,
                  0
               );
            case -58881339:
               return SchematicWork.WAIT;
            case -58881338:
               BlockState var3 = var1.getBlockState(var2);
               if (var0 != null) {
                  var7 = -2128677291;
                  var7 = tO.S(var7, 2139025843);
               } else {
                  var7 = -2110466720 * (153098151) * 1418009757
                     - (1153129541);
               }

               while (true) {
                  switch (var7) {
                     case 86815444:
                        if (m(var0, var3, var2)) {
                           var7 = -352237842;
                           var7 = tO.X(var7, 186117738);
                        } else {
                           var7 = -55779090 - (-30511116) ^ -78462419;
                        }
                        break;
                     case 86815446:
                        jA.f(Float.intBitsToFloat(1065353216), -5092);
                     case 86815445:
                        return SchematicWork.COMPLETE;
                     case 86815447:
                        SchematicWork var4 = SchematicWork.classify(var0, var3);
                        if (var4 == SchematicWork.COMPLETE) {
                           var7 = -1050635618;
                           var7 = tO.Z(var7, 1261394359);
                        } else {
                           var7 = -988374391;
                           var7 = tO.Y(var7, 1787511922);
                        }

                        while (true) {
                           switch (var7) {
                              case -1372430608:
                                 return SchematicWork.BREAK_REPLACE;
                              case -1372430607:
                              default:
                                 if (var0 != null) {
                                    var7 = (
                                          Math.max(-101347113 - (2049974942), -178108316)
                                                / (10)
                                             ^ -1730719328
                                       )
                                       + (438353448);
                                 } else {
                                    var7 = -988374391;
                                    var7 = tO.aa(var7, 296509633);
                                 }
                                 break;
                              case -1372430606:
                                 if (var4 == SchematicWork.WAIT) {
                                    var7 = (
                                             -2106738434 / (2)
                                                - -931906541
                                          )
                                          / 9
                                       - (1358934749);
                                 } else {
                                    var7 = -1303891435;
                                    var7 = tO.ah(var7, -1094487928);
                                 }
                                 break;
                              case -1372430605:
                                 if (!var0.isOf(Blocks.STICKY_PISTON)) {
                                    var7 = -1303891435;
                                    var7 = tO.ak(var7, -108249721);
                                 } else {
                                    var7 = 1810884968 - 1026848763 + 2138500497;
                                 }
                                 break;
                              case -1372430604:
                                 if (!var0.isAir()) {
                                    var7 = Math.max(
                                          Math.max(-160936920 ^ -892548668, 1188549082),
                                          360681525
                                       )
                                       ^ -387608797;
                                 } else {
                                    var7 = Math.max(
                                          Math.max(-988374391, -522487459) * -1473308779
                                             + 1841198017,
                                          1426053702
                                       )
                                       - (-1488710932);
                                 }
                                 break;
                              case -1372430603:
                                 if (!var0.isOf(Blocks.PISTON)) {
                                    var7 = -471829160;
                                    var7 = tO.aj(var7, 1954343621);
                                 } else {
                                    var7 = (1810884968) - (1026848763) + (2138500497);
                                 }
                                 break;
                              case -1372430602:
                                 if (var4 == SchematicWork.COMPLETE) {
                                    var7 = (-1988863768) * -520098683 / (10)
                                       + (373536538)
                                       + (-1844114270);
                                 } else {
                                    var7 = (
                                             Math.max(-1590778123, -508344981) / 14
                                                - (-236496591)
                                          )
                                          / 3
                                       + -1439159351;
                                 }
                                 break;
                              case -1372430601:
                                 if (var0 != null) {
                                    var7 = -1052442734 - 563147695 + -2056718567 - (1995088903);
                                 } else {
                                    var7 = -1303891435;
                                    var7 = tO.ai(var7, 887744608);
                                 }
                                 break;
                              case -1372430600:
                                 return SchematicWork.BREAK_REPLACE;
                              case -1372430599:
                                 if (!var3.isAir()) {
                                    var7 = 1973464029;
                                    var7 = tO.ac(var7, -1255419683);
                                 } else {
                                    var7 = -988374391;
                                    var7 = tO.ab(var7, 1323849747);
                                 }
                                 break;
                              case -1372430598:
                                 as.k(-11646);
                                 ct.s(10, -1, 7);
                              case -1372430597:
                                 if (c.contains(var2)) {
                                    var7 = 894655182;
                                    var7 = tO.ae(var7, 797415477);
                                 } else {
                                    var7 = -988374391;
                                    var7 = tO.ad(var7, 292164846);
                                 }
                                 break;
                              case -1372430596:
                                 if (!p(var0, var3, var1, var2)) {
                                    var7 = -418591695;
                                    var7 = tO.ag(var7, 645220999);
                                 } else {
                                    var7 = -1590778123;
                                    var7 = tO.af(var7, 1194906675);
                                 }
                                 break;
                              case -1372430595:
                                 return var4;
                              case -1372430594:
                                 BlockEntity var6 = var1.getBlockEntity(var2);
                                 if (var6 instanceof PistonBlockEntity) {
                                    var7 = -1912974725;
                                    var7 = tO.am(var7, -1516048552);
                                 } else {
                                    var7 = 122660232;
                                    var7 = tO.al(var7, 254551790);
                                 }

                                 label156:
                                 while (true) {
                                    switch (var7) {
                                       case 1155989028:
                                          return SchematicWork.WAIT;
                                       case 1155989029:
                                       default:
                                          PistonBlockEntity var5 = (PistonBlockEntity)var6;
                                          if (var5.isSource()) {
                                             var7 = 593400362;
                                             var7 = tO.ao(var7, 1205764003);

                                             while (true) {
                                                switch (var7) {
                                                   case 1762831502:
                                                      if (!SchematicWork.sameConstructionIntent(var0, var5.getPushedBlock())) {
                                                         var7 = 122660232;
                                                         var7 = tO.aq(var7, -1130185572);
                                                         continue label156;
                                                      }

                                                      var7 = (
                                                            Math.max(
                                                                  -1977174115 / (15)
                                                                     + -2069273377,
                                                                  871106699
                                                               )
                                                               ^ -1245375713
                                                         )
                                                         + -1610112071;
                                                      break;
                                                   case 1762831503:
                                                      ar.g(
                                                         1,
                                                         14,
                                                         0,
                                                         13,
                                                         1,
                                                         100
                                                      );
                                                      tZ.a();
                                                   case 1762831501:
                                                   default:
                                                      if (var5.isExtending()) {
                                                         var7 = 122660232;
                                                         var7 = tO.ap(var7, 745931612);
                                                         continue label156;
                                                      }

                                                      var7 = (1468693879 + 540072703 ^ 597706927)
                                                         - -351771573;
                                                      break;
                                                   case 1762831504:
                                                      return SchematicWork.COMPLETE;
                                                }
                                             }
                                          }

                                          var7 = 122660232;
                                          var7 = tO.an(var7, -1948699015);
                                          break;
                                       case 1155989030:
                                          FluidWork.Step.valuenJ.e(8);
                                          return null;
                                    }
                                 }
                           }
                        }
                     case 86815448:
                        if (!var3.isReplaceable()) {
                           var7 = -947316711;
                           var7 = tO.V(var7, -346572872);
                        } else {
                           var7 = 625663690;
                           var7 = tO.U(var7, -1030680996);
                        }
                        break;
                     case 86815449:
                        return SchematicWork.BREAK_REPLACE;
                     case 86815450:
                     default:
                        if (var0.isAir()) {
                           var7 = -2110466720
                                 * (153098151)
                                 * 1418009757
                              - 1153129541;
                        } else {
                           var7 = (
                                    (625663690 - (-873640241) ^ -1688367792)
                                       - 1570364038
                                 )
                                 / (13)
                              + (-42755059);
                        }
                        break;
                     case 86815451:
                        if (!var3.isAir()) {
                           var7 = 1813160570;
                           var7 = tO.T(var7, -1561818483);
                        } else {
                           var7 = (
                                    ((625663690) - -873640241 ^ -1688367792)
                                       - (1570364038)
                                 )
                                 / 13
                              + (-42755059);
                        }
                        break;
                     case 86815452:
                        if (b.contains(var2)) {
                           var7 = (
                                    -238130014
                                       - (-1905264458)
                                       + (1232711152)
                                 )
                                 / 16
                              ^ -2019129;
                        } else {
                           var7 = 625663690;
                           var7 = tO.W(var7, 918929546);
                        }
                  }
               }
            case -58881337:
            default:
               if (var1 != null) {
                  var7 = -2061719322
                        * (-1642672013)
                        * 1517423285
                        * -1761655305
                        / (3)
                     ^ 613628277;
               } else {
                  var7 = (-590812728 - 313513847 + (1588270960) - 557138879)
                        * 1377489671
                     - (3302729);
               }
               break;
            case -58881336:
               if (var2 == null) {
                  var7 = -590812728;
                  var7 = tO.R(var7, -670612269);
               } else {
                  var7 = -65326334;
                  var7 = tO.Q(var7, -975720033);
               }
         }
      }
   }

   private static boolean p(BlockState var0, BlockState var1, BlockView var2, BlockPos var3) {
      int var8 = 34168627;
      var8 = tO.t(var8, 1835258776);

      while (true) {
         switch (var8) {
            case -1190428450:
               if (var0.contains(Properties.CHEST_TYPE)) {
                  var8 = Math.max(
                        Math.max(Math.max(304322559, 85547511), 1182903715),
                        107657918
                     )
                     - -1921635132;
               } else {
                  var8 = -692157609;
                  var8 = tO.k(var8, 765345025);
               }
               break;
            case -1190428449:
               if (!var1.contains(Properties.CHEST_TYPE)) {
                  var8 = Math.max(
                        Math.max(
                           (-692157609 - (-2096622122)) / 3, 2004935510
                        ),
                        356058604
                     )
                     ^ -829725772;
               } else {
                  var8 = Math.max(Math.max(-771578635, 807565085), 1015547632)
                        * (798241003)
                     ^ -1646207308;
               }
               break;
            case -1190428448:
               if (var1 != null) {
                  var8 = (-1285976769) + (-606684229) + (702232548);
               } else {
                  var8 = Math.max(
                        Math.max(
                           (-692157609 - (-2096622122)) / (3),
                           2004935510
                        ),
                        356058604
                     )
                     ^ -829725772;
               }
               break;
            case -1190428447:
               InvUtils.move();
               df.a();
               return (boolean)((int)37215383L ^ true);
            case -1190428446:
               return (boolean)((int)1492633551L ^ true);
            case -1190428445:
            default:
               if (var0 != null) {
                  var8 = -209420588;
                  var8 = tO.j(var8, 2043150491);
               } else {
                  var8 = Math.max(
                        Math.max(
                           (-692157609 - -2096622122) / (3), 2004935510
                        ),
                        356058604
                     )
                     ^ -829725772;
               }
               break;
            case -1190428444:
               ChestType var4 = (ChestType)var0.get(Properties.CHEST_TYPE);
               ChestType var5 = (ChestType)var1.get(Properties.CHEST_TYPE);
               if (var4 == var5) {
                  var8 = -1466936546 - (716763504) + 971744549;
               } else {
                  var8 = -1136676583;
                  var8 = tO.l(var8, 1889487432);
               }

               while (true) {
                  switch (var8) {
                     case -1211955506:
                        as.k(-7);
                        fl.a();
                     case -1211955502:
                        if (var5 != ChestType.SINGLE) {
                           var8 = (
                                 (-395969545 ^ -175016404 ^ -869466831)
                                       + -1786146280
                                    ^ -1731432504
                              )
                              + (-1206609402);
                        } else {
                           var8 = 1143191252;
                           var8 = tO.n(var8, -318013491);
                        }
                        break;
                     case -1211955505:
                        BlockPos var6 = var3.offset(ChestBlock.getFacing(var0));
                        BlockState var7 = q(var2, var6);
                        if (var7 != null) {
                           var8 = -1361688387;
                           var8 = tO.o(var8, 929601061);
                        } else {
                           var8 = 159906651
                                 / 5
                                 * (-2128675327)
                                 * (-1527382181)
                              + (417411981);
                        }

                        while (true) {
                           int var10000;
                           switch (var8) {
                              case -238223117:
                                 var10000 = 1;
                                 var8 = 1785675042;
                                 var8 = tO.r(var8, -908269600);
                                 break;
                              case -238223116:
                                 kN.o(1);
                                 af.c(1000);
                                 return (boolean)((int)-344284691L ^ true);
                              case -238223115:
                                 var10000 = 0;
                                 var8 = 1785675042;
                                 var8 = tO.s(var8, -2124026580);
                                 break;
                              case -238223114:
                              default:
                                 if (var7.getBlock() != var0.getBlock()) {
                                    var8 = -909948728;
                                    var8 = tO.q(var8, -985609955);
                                 } else {
                                    var8 = -1217645167;
                                    var8 = tO.p(var8, -1779545154);
                                 }
                                 continue;
                           }

                           switch (var8) {
                              case -1864853137:
                                 cG.g();
                              case -1864853138:
                              default:
                                 return (boolean)var10000;
                           }
                        }
                     case -1211955504:
                        return (boolean)(0);
                     case -1211955503:
                        if (var4 != ChestType.SINGLE) {
                           var8 = 206807561 - (1418763063);
                        } else {
                           var8 = -395969545;
                           var8 = tO.m(var8, 1929023065);
                        }
                        break;
                     case -1211955501:
                     default:
                        return (boolean)(1);
                  }
               }
         }
      }
   }

   private static BlockState q(BlockView var0, BlockPos var1) {
      int var3 = 1760998026;
      var3 = tO.av(var3, 1797328453);

      while (true) {
         switch (var3) {
            case -1646248846:
            default:
               if (var0 instanceof World) {
                  var3 = Math.max((-2042818834) + (-1813940490), 2036564551)
                     ^ -461128142;
               } else {
                  var3 = -2140169981;
                  var3 = tO.at(var3, -909847683);
               }
               break;
            case -1646248845:
               return var0.getBlockState(var1);
            case -1646248844:
               throw null;
            case -1646248843:
               World var2 = (World)var0;
               if (!var2.isPosLoaded(var1)) {
                  var3 = Math.max(
                           ((837729578) + (-601975801)) / (13), 1396899086
                        )
                        * -882979921
                     ^ -1059590907;

                  while (true) {
                     switch (var3) {
                        case -833684586:
                           dt.p();
                           uA.i(
                              Double.longBitsToDouble(Long.parseUnsignedLong("vrlnu07upjf3", 32) ^ 5749610115979070947L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("45oahrqs8k2ic", 32) ^ -215801290116429236L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6fhcnp1a8ujt", 32) ^ 233673426343328381L),
                              1,
                              0,
                              10
                           );
                           var3 = 1663618247;
                           var3 = tO.as(var3, -1615309207);
                           break;
                        case -833684585:
                        default:
                           return null;
                     }
                  }
               }

               var3 = -2140169981;
               var3 = tO.au(var3, 311213400);
         }
      }
   }

}
