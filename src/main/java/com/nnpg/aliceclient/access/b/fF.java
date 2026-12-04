package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.render.Color;
import com.nnpg.aliceclient.utils.BlockUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.TntBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class fF {
   private static final Direction[] a;
   private static final Direction[] b;
   public static final double c = 0.02;
   private final MinecraftClient d = MinecraftClient.getInstance();
public List<dE> a(Vec3d var1, Box var2, Vec3d var3, int var4, double var5, double var7) {
      int var17 = -2099535080 + (-358531297) + -989715720;

      while (true) {
         switch (var17) {
            case 847185198:
               rH.values();
               oX.i(
                  100,
                  0,
                  -9667,
                  1,
                  0,
                  1
               );
               var17 = -1569763320;
               var17 = pf.T(var17, 1549875114);
               break;
            case 847185199:
            default:
               ArrayList var9 = new ArrayList(8);
               BlockPos var10 = BlockPos.ofFloored(var1.x, var4, var1.z);
               if (!this.b(var10, var1)) {
                  var17 = ((1636883638) + (1480173502)) / 4
                     - 1938281361
                     - 1313203800;
               } else {
                  var17 = 1711671985;
                  var17 = pf.U(var17, -854194404);
               }

               while (true) {
                  switch (var17) {
                     case 749004595:
                        this.c(var9, var10, null, var2, var3, var5, var7);
                        if (!var9.isEmpty()) {
                           var17 = Math.max(
                                 (1098020814) - (-213217815) - 1288024099,
                                 -1815141699
                              )
                              - -725790067;
                        } else {
                           var17 = -1213325271;
                           var17 = pf.V(var17, -462361859);
                        }
                        break;
                     case 749004596:
                     default:
                        return var9;
                     case 749004597:
                        return var9;
                     case 749004598:
                        nV.a();
                        return null;
                     case 749004599:
                        Direction[] var11 = (Direction[])a.clone();
                        Arrays.sort(var11, Comparator.comparingDouble(var2x -> {
                           Vec3d var3x = var10.offset(var2x).toCenterPos();
                           return MathHelper.square(var3x.x - var1.x) + MathHelper.square(var3x.z - var1.z);
                        }));
                        Direction[] var12 = var11;
                        int var13 = var12.length;
                        int var14 = 0;
                        var17 = -1783512555;
                        var17 = pf.W(var17, 2141423901);

                        label66:
                        while (true) {
                           BlockPos var16;
                           switch (var17) {
                              case 1568751736:
                                 if (!var9.isEmpty()) {
                                    var17 = 199133006;
                                    var17 = pf.ac(var17, 64590001);
                                 } else {
                                    var17 = 2030799635;
                                    var17 = pf.ab(var17, 747954106);
                                 }
                                 continue;
                              case 1568751737:
                              default:
                                 if (var14 < var13) {
                                    var17 = -2076028837;
                                    var17 = pf.Y(var17, -254805305);
                                 } else {
                                    var17 = 595579972;
                                    var17 = pf.X(var17, 1065251098);
                                 }
                                 continue;
                              case 1568751738:
                                 return var9;
                              case 1568751739:
                                 BlockPos var18 = var10.down();
                                 if (this.p(var18)) {
                                    var17 = (179889641 + (-1449429273) ^ 1028136744)
                                       - 1156982679;
                                 } else {
                                    var17 = (-1972889612 - -99313385) / 15
                                       ^ -1129839144;
                                 }

                                 while (true) {
                                    switch (var17) {
                                       case 1143348319:
                                          return var9;
                                       case 1143348320:
                                          qk.A(Double.longBitsToDouble(Long.parseUnsignedLong("b2pbeoauogmmk", 32) ^ 1050867870743419604L));
                                          return null;
                                       case 1143348321:
                                       default:
                                          this.c(var9, var18, var10, var2, var3, var5, var7);
                                          var17 = -1972889612;
                                          var17 = pf.ad(var17, -335073204);
                                    }
                                 }
                              case 1568751740:
                                 Direction var15 = var12[var14];
                                 var16 = var10.offset(var15);
                                 if (this.p(var16)) {
                                    var17 = 260700287;
                                    var17 = pf.Z(var17, 27951734);
                                 } else {
                                    var17 = Math.max(
                                          Math.max(-689363416 * -1087857371 * 1062205125, -688946131),
                                          1233198016
                                       )
                                       + -1850517882;
                                 }
                                 break;
                              case 1568751741:
                                 throw null;
                           }

                           while (true) {
                              switch (var17) {
                                 case 71538541:
                                 default:
                                    this.c(var9, var16, var10, var2, var3, var5, var7);
                                    var17 = Math.max(
                                          Math.max(
                                             -689363416 * (-1087857371) * (1062205125),
                                             -688946131
                                          ),
                                          1233198016
                                       )
                                       + -1850517882;
                                    break;
                                 case 71538542:
                                    var14++;
                                    var17 = -1783512555;
                                    var17 = pf.aa(var17, 1426771290);
                                    continue label66;
                                 case 71538543:
                                    throw null;
                              }
                           }
                        }
                  }
               }
         }
      }
   }

   public boolean b(BlockPos var1, Vec3d var2) {
      int var5 = -735744940;
      var5 = pf.bG(var5, -467173594);

      while (true) {
         switch (var5) {
            case 131720306:
               ma.a();
               var5 = -1618841815;
               var5 = pf.bA(var5, -1547526680);
               break;
            case 131720307:
               BlockPos var3 = var1.up();
               if (var3.getY() != MathHelper.floor(var2.y)) {
                  var5 = 2081533164;
                  var5 = pf.bF(var5, 1091389457);
               } else {
                  var5 = 2098915033;
                  var5 = pf.bE(var5, -2115135969);
               }

               switch (var5) {
                  case -1160415656:
                     BlockState var4 = this.d.world.getBlockState(var3);
                     return var4.getCollisionShape(this.d.world, var3).isEmpty();
                  case -1160415654:
                     qk.h(Double.longBitsToDouble(Long.parseUnsignedLong("7l1jh6d7rnpl0", 32) ^ 4217182566274033312L));
                     uw.u(
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(1095761920),
                        Float.intBitsToFloat(1073741824),
                        2
                     );
                  case -1160415655:
                  default:
                     return (boolean)(1);
               }
            case 131720308:
               if (!this.p(var1)) {
                  var5 = 348844517;
                  var5 = pf.bD(var5, -1106520417);
               } else {
                  var5 = (-350596701 ^ -1483011644 ^ -242845589) / 16
                     - (-201945714);
               }
               break;
            case 131720309:
               return (boolean)((int)1283774755L ^ true);
            case 131720310:
            default:
               if (this.d.world != null) {
                  var5 = -289234547;
                  var5 = pf.bC(var5, 1153643779);
               } else {
                  var5 = 348844517;
                  var5 = pf.bB(var5, -1874091791);
               }
         }
      }
   }

   private void c(List<dE> var1, BlockPos var2, BlockPos var3, Box var4, Vec3d var5, double var6, double var8) {
      int var18 = (-1785669352 * 1325386855 ^ 785146653)
         - 1091749360
         + -648243542;

      while (true) {
         switch (var18) {
            case -1607734163:
               aX.i(Float.intBitsToFloat(-1082130432));
            case -1607734164:
               return;
            case -1607734162:
               ArrayList var10 = new ArrayList(5);
               var10.add(Direction.DOWN);
               Direction[] var11 = (Direction[])a.clone();
               Arrays.sort(var11, Comparator.comparingDouble(var4x -> var4x.getOffsetX() * var6 + var4x.getOffsetZ() * var8));
               var10.addAll(Arrays.asList(var11));
               double var12 = this.r();
               Iterator var14 = var10.iterator();
               var18 = -2070721132 / (16) ^ 644150529;

               label65:
               while (true) {
                  switch (var18) {
                     case -567426597:
                     default:
                        if (var14.hasNext()) {
                           var18 = -2087194245;
                           var18 = pf.az(var18, 1661182888);
                        } else {
                           var18 = -969820292;
                           var18 = pf.ay(var18, 2062705847);
                        }
                        break;
                     case -567426596:
                        Direction var15 = (Direction)var14.nexBlockPos var16 = var2.offset(var15);
                        if (var16.equals(var3)) {
                           var18 = -2070721132 / (16) ^ 644150529;
                           break;
                        } else {
                           var18 = Math.max(-1544770093, -1998704143) * (1867424853)
                              + -1150865241;

                           while (true) {
                              switch (var18) {
                                 case 1000477619:
                                    var18 = -2070721132;
                                    var18 = pf.aC(var18, -1130697091);
                                    continue label65;
                                 case 1000477621:
                                    ua.l(Float.intBitsToFloat(1120403456));
                                    ow.v(1, 1);
                                 case 1000477620:
                                    Direction var17 = var15.getOpposite();
                                    if (!hP.l(var5, var16, var17)) {
                                       var18 = (
                                             (328301089) / 6 * 312872699
                                                   - -1365657401
                                                ^ -1431244489
                                          )
                                          + -1583844128;
                                    } else {
                                       var18 = Math.max(
                                             1574209401 / (5) - -2104174368,
                                             -1677594432
                                          )
                                          ^ -1007444961;
                                    }

                                    while (true) {
                                       switch (var18) {
                                          case 1609723102:
                                          default:
                                             var18 = -2070721132 / 16 ^ 644150529;
                                             continue label65;
                                          case 1609723103:
                                             if (!hP.m(var5, var16, var12)) {
                                                var18 = -1984184694;
                                                var18 = pf.aD(var18, -1675602799);
                                             } else {
                                                var18 = (
                                                      -349968725
                                                            + (2967329)
                                                            - 928431266
                                                         ^ -1526448411
                                                   )
                                                   + 1223957778;
                                             }
                                             break;
                                          case 1609723104:
                                             var18 = -2070721132;
                                             var18 = pf.aE(var18, -468858135);
                                             continue label65;
                                          case 1609723105:
                                             var1.add(new dE(var2, var16, var17, var3));
                                             var18 = -2070721132;
                                             var18 = pf.aF(var18, 775145081);
                                             continue label65;
                                          case 1609723106:
                                             rR.a();
                                             return;
                                       }
                                    }
                                 case 1000477622:
                                 default:
                                    if (!this.q(var16)) {
                                       var18 = 1197832950;
                                       var18 = pf.aB(var18, 50760748);
                                    } else {
                                       var18 = 677741513;
                                       var18 = pf.aA(var18, -1811920965);
                                    }
                              }
                           }
                        }
                     case -567426595:
                        return;
                     case -567426594:
                        ny.l(
                           Double.longBitsToDouble(Long.parseUnsignedLong("dv1qk0bejuntu", 32) ^ -2276758715333910594L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1vc0um5ireiek", 32) ^ 2323891154987731412L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ffjrjcg9oq34b", 32) ^ -5200686271020856181L)
                        );
                        gn.s(8916);
                        return;
                  }
               }
            case -1607734161:
            default:
               if (new Box(var2).intersects(var4)) {
                  var18 = Math.max(-1943821516, -271696467)
                        * (-1148366521)
                        * 1092212929
                     + (-1802809295);
               } else {
                  var18 = (-2134915399) * (1448126059) - (-894953243);
               }
         }
      }
   }

   public Float d(Vec3d var1, Box var2, Vec3d var3, int var4, float var5, double var6, double var8) {
      int var21 = -709238573 + 1712625062;

      while (true) {
         switch (var21) {
            case 1003386489:
            default:
               if (this.d.player != null) {
                  var21 = 541489655 + 461896838;
               } else {
                  var21 = -1529558797;
                  var21 = pf.bH(var21, 1211759217);
               }
               break;
            case 1003386490:
               br.f(4, (boolean)((int)170537139L ^ true));
               return jA.g(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1092616192)
               );
            case 1003386491:
               double var10 = this.r();
               List var12 = this.a(var1, var2, var3, var4, var6, var8);
               int var13 = 0;
               var21 = Math.max(-2086234033 ^ -858634531, -257394915)
                  ^ 828558334;

               label60:
               while (true) {
                  switch (var21) {
                     case 2115376489:
                        return null;
                     case 2115376490:
                        if (var13 < (4)) {
                           var21 = Math.max(1202086136, 379101657) - (-913290355);
                        } else {
                           var21 = -1691916220;
                           var21 = pf.bM(var21, -298010686);
                        }
                        break;
                     case 2115376491:
                        dE var14 = (dE)var12.get(var13);
                        Box var15 = new Box(var14.b()).expand(Double.longBitsToDouble(Long.parseUnsignedLong("501349fkek2ml", 32) ^ -1176004847385472177L));
                        float var16 = hP.g(var3, hP.j(var14.b(), var14.c()));
                        float[] var17 = hP.i(var5, var16);
                        int var18 = var17.length;
                        int var19 = 0;
                        var21 = -1422698558;
                        var21 = pf.bN(var21, -1062322493);

                        while (true) {
                           switch (var21) {
                              case -316098946:
                                 throw null;
                              case -316098945:
                                 var13++;
                                 var21 = Math.max(-2086234033 ^ -858634531, -257394915)
                                    ^ 828558334;
                                 continue label60;
                              case -316098944:
                              default:
                                 if (var19 < var18) {
                                    var21 = 1509160616;
                                    var21 = pf.bP(var21, 1695638157);
                                 } else {
                                    var21 = 1209910531;
                                    var21 = pf.bO(var21, 1050278765);
                                 }
                                 break;
                              case -316098943:
                                 float var20 = var17[var19];
                                 if (!Float.isNaN(hP.d(var3, var20, var15, var10))) {
                                    var21 = Math.max(
                                          (-2091174660) / (12) * -1921269041,
                                          -374182215
                                       )
                                       + 2001401915;
                                 } else {
                                    var21 = ((182423200) / 13 - 2136199752)
                                          * -1085256389
                                          / 7
                                       ^ 1682253901;
                                 }

                                 switch (var21) {
                                    case 1853174838:
                                    default:
                                       return var20;
                                    case 1853174839:
                                       var19++;
                                       var21 = -1422698558;
                                       var21 = pf.bQ(var21, 1057855797);
                                       break;
                                    case 1853174840:
                                       throw null;
                                 }
                           }
                        }
                     case 2115376492:
                     default:
                        if (var13 < var12.size()) {
                           var21 = -2129109594;
                           var21 = pf.bL(var21, -2042100086);
                        } else {
                           var21 = -1691916220;
                           var21 = pf.bK(var21, -1832707338);
                        }
                        break;
                     case 2115376493:
                        tM.b(0);
                        GuiDraw.fadeJava(-1, Float.intBitsToFloat(1073741824));
                        var21 = (1460010494)
                              + (523574884)
                              - -1060252672
                              + -1194910334
                           ^ -294001540;
                  }
               }
            case 1003386492:
               return null;
            case 1003386493:
               if (this.n() < 0) {
                  var21 = -1529558797;
                  var21 = pf.bJ(var21, -1114145891);
               } else {
                  var21 = 206065220;
                  var21 = pf.bI(var21, 1136080065);
               }
         }
      }
   }

   public mA e(Vec3d var1, Box var2, Vec3d var3, int var4, float var5, double var6, double var8) {
      int var17 = (1791101102) - (-461841996) ^ 541005662;

      while (true) {
         switch (var17) {
            case -1502201439:
               if (this.n() < 0) {
                  var17 = Math.max(
                        Math.max(1440228962 + -324004537, -630351057),
                        448164117
                     )
                     + (1676541434);
               } else {
                  var17 = -1600574834;
                  var17 = pf.aJ(var17, -1307972398);
               }
               break;
            case -1502201438:
               return null;
            case -1502201437:
               return null;
            case -1502201436:
            default:
               if (this.d.player != null) {
                  var17 = 670728367;
                  var17 = pf.aI(var17, -82868407);
               } else {
                  var17 = 1440228962;
                  var17 = pf.aH(var17, 283973829);
               }
               break;
            case -1502201435:
               double var10 = this.r();
               Iterator var12 = this.a(var1, var2, var3, var4, var6, var8).iterator();
               var17 = 1088011477;
               var17 = pf.aK(var17, 1323688252);

               label65:
               while (true) {
                  dE var13;
                  Box var14;
                  float var15;
                  switch (var17) {
                     case -666023031:
                        var13 = (dE)var12.nexvar14 = new Box(var13.b()).expand(Double.longBitsToDouble(Long.parseUnsignedLong("1gp7m63f127ab", 32) ^ -6355300726309616431L));
                        var15 = Float.intBitsToFloat(2143289344);
                        if (var13.d() != null) {
                           var17 = 1239466250;
                           var17 = pf.aL(var17, -1754928404);
                        } else {
                           var17 = Math.max(
                                 -1685451360
                                    * (-25480887)
                                    * (-1649018229)
                                    * (-228038417),
                                 -813548964
                              )
                              ^ 29327829;
                        }
                        break;
                     case -666023030:
                        return null;
                     case -666023029:
                        throw null;
                     case -666023028:
                     default:
                        if (var12.hasNext()) {
                           var17 = (
                                 1702696674 * -628069955
                                    ^ -1727626842
                              )
                              - 1066191859;
                        } else {
                           var17 = Math.max(
                                 Math.max(
                                    -1453211034 * 1361500629 ^ -1863034767,
                                    1965231436
                                 ),
                                 -461586442
                              )
                              + (1519771355);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var17) {
                        case -834815096:
                           if (!hP.b(var3, var5, var15, new Box(var13.b()), var10)) {
                              var17 = -960448315;
                              var17 = pf.aP(var17, -71196417);
                           } else {
                              var17 = (
                                    Math.max(
                                          (956290457) * -378729957 - (2136087000),
                                          -1560382976
                                       )
                                       ^ -910418476
                                 )
                                 + (1369653489);
                           }
                           break;
                        case -834815095:
                           if (Float.isNaN(var15)) {
                              var17 = -79782063 - 1326885995 ^ 1645889897;
                           } else {
                              var17 = (2050827413)
                                 + -1675938102
                                 + -2136761777
                                 + (434564183)
                                 - (-492493190);
                           }
                           break;
                        case -834815094:
                           var17 = 1088011477 + (145180773)
                              ^ 906156112
                              ^ 776651690
                              ^ -1987816116;
                           continue label65;
                        case -834815093:
                           if (Float.isNaN(var15)) {
                              var17 = 598192191;
                              var17 = pf.aO(var17, 1394644616);
                           } else {
                              var17 = (1677376591) / (7) - (1074440323);
                           }
                           break;
                        case -834815092:
                           Color.clamp(2);
                           eH.e(
                              Long.parseUnsignedLong("5ldnag5dokneu", 32) ^ 6536669750482329052L,
                              Long.parseUnsignedLong("9imm4a0pvjatu", 32) ^ 7396383589254190145L,
                              Long.parseUnsignedLong("5fjk6rr4a2cdn", 32) ^ 6327142817908994455L
                           );
                           var17 = 1106563155;
                           var17 = pf.aG(var17, -2129782410);
                           break;
                        case -834815091:
                           var17 = (1088011477) + 145180773
                              ^ 906156112
                              ^ 776651690
                              ^ -1987816116;
                           continue label65;
                        case -834815090:
                        default:
                           Box var16 = new Box(var13.a()).expand(Double.longBitsToDouble(Long.parseUnsignedLong("3diel7lbdkod3", 32) ^ -8548483157958822440L));
                           float var10003 = Float.intBitsToFloat(0);
                           float var10004 = Float.intBitsToFloat(1119092736);
                           Box[] var10005 = new Box[2];
                           var10005[0] = var14;
                           var10005[1] = var16;
                           var15 = hP.e(var3, var5, var10, var10003, var10004, var10005);
                           var17 = -1685451360;
                           var17 = pf.aM(var17, 2009717294);
                           break;
                        case -834815089:
                           var15 = hP.d(var3, var5, var14, var10);
                           var17 = 2050827413;
                           var17 = pf.aN(var17, 2053193343);
                           break;
                        case -834815088:
                           return new mA(var13.a(), var13.b(), var13.c(), var5, var15, var3);
                     }
                  }
               }
         }
      }
   }

   public boolean f(mA var1) {
      int var8 = 878191870;
      var8 = pf.y(var8, -268985018);
      ClientPlayerEntity var2;
      switch (var8) {
         case 308892821:
            af.a();
            oh.f(
               Double.longBitsToDouble(Long.parseUnsignedLong("79nr2p5ffenas", 32) ^ 5417657493771214172L),
               Double.longBitsToDouble(Long.parseUnsignedLong("27veik1f86bvp", 32) ^ 7205146565084917753L),
               Double.longBitsToDouble(Long.parseUnsignedLong("d9d15uot9os8a", 32) ^ -7731512920812785398L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3inij9raa19o8", 32) ^ 8745519124439934728L)
            );
         case 308892822:
         default:
            var2 = this.d.player;
            if (var1 != null) {
               var8 = -451559546 - (1059585068) + (-2006099271) - (129104629)
                  ^ 1365900660;
            } else {
               var8 = Math.max(-1577820634, 1373307028) ^ 639360755;
            }
      }

      while (true) {
         switch (var8) {
            case 2009128549:
               float var3 = GrimCombatCoordinator.serverYaw();
               float var4 = GrimCombatCoordinator.serverPitch();
               if (!GrimCombatCoordinator.sameLook(var3, var4, var1.d(), var1.e())) {
                  var8 = -533688558;
                  var8 = pf.s(var8, -85393567);
               } else {
                  var8 = 1137693252;
                  var8 = pf.r(var8, 1387006052);
               }

               Vec3d var5;
               switch (var8) {
                  case -1979434807:
                     return rW.l(10, 0, 1);
                  case -1979434806:
                  default:
                     return (boolean)(0);
                  case -1979434805:
                     var5 = var2.getEyePos();
                     if (var5.squaredDistanceTo(var1.f()) > Double.longBitsToDouble(Long.parseUnsignedLong("4nfghbgskfa1r", 32) ^ 8561209600415253034L)) {
                        var8 = 916689564 ^ -428324443 ^ -1559779234;
                     } else {
                        var8 = -1131720424;
                        var8 = pf.t(var8, 949063203);
                     }
               }

               while (true) {
                  switch (var8) {
                     case 1943827301:
                        return (boolean)(0);
                     case 1943827302:
                        if (!this.q(var1.b())) {
                           var8 = 201859128;
                           var8 = pf.w(var8, 322241339);
                        } else {
                           var8 = -819463572;
                           var8 = pf.v(var8, 1952448085);
                        }
                        break;
                     case 1943827303:
                     default:
                        return (boolean)((int)347588731L ^ true);
                     case 1943827304:
                        if (this.p(var1.a())) {
                           var8 = -315811795 * 932273579 + (2021235341)
                              ^ -805147910;
                        } else {
                           var8 = 201859128;
                           var8 = pf.u(var8, 445084808);
                        }
                        break;
                     case 1943827305:
                        throw null;
                     case 1943827306:
                        return (boolean)((int)1289429981L ^ true);
                     case 1943827307:
                        return (boolean)(0);
                     case 1943827308:
                        if (new Box(var1.a()).intersects(var2.getBoundingBox())) {
                           var8 = (-1582470342) * 405339471 - 78640508;
                        } else {
                           var8 = (
                                 ((-2146199012) - 1643527210) / (15)
                                    ^ 841006442
                              )
                              + 1016891807
                              - (-119447926);
                        }
                        break;
                     case 1943827309:
                        if (!hP.l(var5, var1.b(), var1.c())) {
                           var8 = (-2037798462 * (1139830345) ^ 450369853)
                              - (-152147452);
                        } else {
                           var8 = (238815757 + (682053699))
                                 / 8
                              + (-191280939)
                              - -2019999567;
                        }
                        break;
                     case 1943827310:
                        double var6 = this.r();
                        if (!hP.m(var5, var1.b(), var6)) {
                           var8 = (Math.max((-1732370933) * -166740235, -1108423123) ^ -253000188)
                                 - 1899766468
                              ^ 1662579908;
                        } else {
                           var8 = -735682377;
                           var8 = pf.x(var8, 1821700843);
                        }

                        switch (var8) {
                           case -1194208863:
                           default:
                              return (boolean)((int)-819552830L ^ true);
                           case -1194208862:
                              uz.n(
                                 (boolean)(0),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7i3ouav3g59uq", 32) ^ 5115841064066000858L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("q24sqcqmjfbn", 32) ^ 3672857927068794231L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cd42hk6hsktk3", 32) ^ 8746080231033042563L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5asgelkt9ilt5", 32) ^ 7674712852168005541L)
                              );
                           case -1194208861:
                              return hP.b(var5, var3, var4, new Box(var1.b()), var6);
                        }
                  }
               }
            case 2009128550:
               nQ.n(1000);
               iO.a();
               return nq.p(
                  (boolean)((int)793818644L ^ true),
                  6,
                  1,
                  1,
                  0,
                  12,
                  -1,
                  (boolean)(1),
                  (boolean)((int)419033279L ^ true),
                  11,
                  0,
                  16,
                  -1,
                  1000,
                  -1,
                  Long.parseUnsignedLong("7120t02aqq28p", 32) ^ 8108763017428928793L,
                  Long.parseUnsignedLong("2a9282ketg6ka", 32) ^ 2676343334097132171L
               );
            case 2009128551:
               return (boolean)(0);
            case 2009128552:
               if (this.d.world == null) {
                  var8 = -1577820634;
                  var8 = pf.o(var8, -185811585);
               } else {
                  var8 = 639278319;
                  var8 = pf.n(var8, 1230646919);
               }
               break;
            case 2009128553:
               if (!GrimCombatCoordinator.serverLookKnown()) {
                  var8 = 391184402;
                  var8 = pf.q(var8, -627154085);
               } else {
                  var8 = 1325535558;
                  var8 = pf.p(var8, -1355742920);
               }
               break;
            case 2009128554:
            default:
               if (var2 != null) {
                  var8 = Math.max(
                        Math.max(2040103968 * 2134922159, -762613561),
                        377665941
                     )
                     + 1631462611;
               } else {
                  var8 = Math.max(-1577820634, 1373307028) ^ 639360755;
               }
               break;
            case 2009128555:
               return (boolean)((int)-866550020L ^ true);
         }
      }
   }

   public List<BlockPos> g(mA var1, List<BlockPos> var2, int var3, BooleanSupplier var4) {
      int var13 = 63395375 / 15 ^ -961639792 ^ -1674305444;

      while (true) {
         switch (var13) {
            case 1524291577:
               fI.m(
                  Long.parseUnsignedLong("euq582m22nhmd", 32) ^ -1195520890701625651L,
                  Long.parseUnsignedLong("amptqrdv20fo", 32) ^ 385970186092610042L,
                  Long.parseUnsignedLong("9v0410dbhmfp8", 32) ^ 6953415973313757394L
               );
               lw.c(-6083);
               var13 = -1950881203;
               var13 = pf.z(var13, 392692874);
               break;
            case 1524291578:
            default:
               ArrayList var5 = new ArrayList(var3);
               ClientPlayerEntity var6 = this.d.player;
               if (var1 != null) {
                  var13 = 1869715402;
                  var13 = pf.C(var13, -558770019);
               } else {
                  var13 = 682075691;
                  var13 = pf.B(var13, 156537876);
               }

               while (true) {
                  switch (var13) {
                     case 1214355656:
                        if (this.d.world != null) {
                           var13 = -1014274213;
                           var13 = pf.E(var13, -397462765);
                        } else {
                           var13 = Math.max((682075691 - 798291423) * (1799762161), -946305486)
                              + 616469723
                              + (791989351);
                        }
                        break;
                     case 1214355657:
                     default:
                        if (var6 != null) {
                           var13 = 2127735884 - -1126010048 + (-2039390276);
                        } else {
                           var13 = 682075691;
                           var13 = pf.D(var13, -1584700903);
                        }
                        break;
                     case 1214355658:
                        if (var3 <= 0) {
                           var13 = 682075691;
                           var13 = pf.G(var13, 1246712380);
                        } else {
                           var13 = 191522945;
                           var13 = pf.F(var13, -527302177);
                        }
                        break;
                     case 1214355659:
                        return null;
                     case 1214355660:
                        if (var6.getEyePos().squaredDistanceTo(var1.f()) > Double.longBitsToDouble(Long.parseUnsignedLong("2bgbjt3vmhbms", 32) ^ 1779173028912252109L)) {
                           var13 = 1832614236;
                           var13 = pf.H(var13, 1088442754);
                        } else {
                           var13 = (
                                 (1075825466 ^ 1380181298 ^ -1642977338)
                                       - (2070573237)
                                    ^ -48845404
                              )
                              - -1517052946;
                        }
                        break;
                     case 1214355661:
                        if (!var2.isEmpty()) {
                           var13 = Math.max((-1208372894) / (8), -707748416)
                              - (2054657866)
                              - 874907161;
                        } else {
                           var13 = Math.max(
                                 (682075691 - (798291423)) * (1799762161), -946305486
                              )
                              + (616469723)
                              + 791989351;
                        }
                        break;
                     case 1214355662:
                        return var5;
                     case 1214355663:
                        int var7 = 1;
                        var13 = Math.max(-181443177 / 12 + (-2103197265), 324081105)
                           + (549240318)
                           - -1826101032;

                        label172:
                        while (true) {
                           Iterator var8;
                           switch (var13) {
                              case -1595544841:
                              default:
                                 if (var7 != 0) {
                                    var13 = 822090465;
                                    var13 = pf.J(var13, -1615825308);
                                 } else {
                                    var13 = -2106781174;
                                    var13 = pf.I(var13, -1048605982);
                                 }
                                 continue;
                              case -1595544840:
                                 if (var5.size() < var3) {
                                    var13 = (
                                          (1705393431) / (10) - 451747686
                                             ^ -870710012
                                       )
                                       + (2109656590);
                                 } else {
                                    var13 = -2106781174;
                                    var13 = pf.K(var13, 1061294532);
                                 }
                                 continue;
                              case -1595544839:
                                 ue.c(0);
                                 bp.f(-1.0, 100);
                                 return null;
                              case -1595544838:
                                 return var5;
                              case -1595544837:
                                 var7 = 0;
                                 var8 = var2.iterator();
                                 var13 = (1762433838) * 948781247 + (-342879299);
                           }

                           label170:
                           while (true) {
                              switch (var13) {
                                 case -82224372:
                                    BlockPos var9 = (BlockPos)var8.nexif (var5.size() >= var3) {
                                       var13 = 1762433838 * 948781247 + (-342879299);
                                       break;
                                    } else {
                                       var13 = (745300963) + (1700151849) + (-648426819)
                                          ^ 2071099358;

                                       while (true) {
                                          switch (var13) {
                                             case 275646230:
                                                gP.q(
                                                   Long.parseUnsignedLong("utvf50nn79l5", 32) ^ 1114622388671325871L,
                                                   Long.parseUnsignedLong("977jfh9huhvtu", 32) ^ -7809682063641477188L
                                                );
                                                var13 = -1288213450
                                                   - 1605982892
                                                   - -410820230
                                                   + -758107985;
                                                break;
                                             case 275646231:
                                             default:
                                                if (!this.p(var9)) {
                                                   var13 = Math.max(
                                                         (-430998542) * (-1485629231) * (586361391),
                                                         -588978242
                                                      )
                                                      + (143579211);
                                                } else {
                                                   var13 = Math.max(2077089693, -1830270227)
                                                         * 1918311059
                                                         / 5
                                                         / (3)
                                                      ^ -301646275;
                                                }
                                                break;
                                             case 275646232:
                                                mA var10 = this.i(var1, var9);
                                                if (var10 != null) {
                                                   var13 = 1372118068;
                                                   var13 = pf.M(var13, 393773455);
                                                } else {
                                                   var13 = 1313588211 / 9 ^ 1843651180;
                                                }

                                                while (true) {
                                                   switch (var13) {
                                                      case 1699805094:
                                                         var13 = 1762433838 * (948781247) + (-342879299);
                                                         continue label170;
                                                      case 1699805095:
                                                         bt.a();
                                                         var13 = -1539160836;
                                                         var13 = pf.A(var13, 1664104358);
                                                         break;
                                                      case 1699805096:
                                                         mA var11 = this.j(var1, var9);
                                                         if (var11 == null) {
                                                            var13 = Math.max(
                                                                  Math.max(2140190564, -1241720209)
                                                                     * 1083575827,
                                                                  -1629312538
                                                               )
                                                               - (-1091944027);
                                                         } else {
                                                            var13 = Math.max(
                                                                     (905141506) + (-738100310) ^ 362713010,
                                                                     1205152558
                                                                  )
                                                                  - -43422641
                                                               ^ 1561947161;
                                                         }

                                                         while (true) {
                                                            switch (var13) {
                                                               case 393401027:
                                                                  throw null;
                                                               case 393401028:
                                                                  return var5;
                                                               case 393401029:
                                                                  var7 = 1;
                                                                  mA var12 = this.i(var1, var9);
                                                                  if (var12 != null) {
                                                                     var13 = Math.max(141860881, 645908851)
                                                                           * (-2010916177)
                                                                        + 538117420;
                                                                  } else {
                                                                     var13 = (-65788974) * 390084627 * (-984422351)
                                                                        - -95257620;
                                                                  }

                                                                  while (true) {
                                                                     switch (var13) {
                                                                        case -441276215:
                                                                        default:
                                                                           if (!this.h(var12, var4, var5)) {
                                                                              var13 = 125095582;
                                                                              var13 = pf.R(var13, -1791329867);
                                                                           } else {
                                                                              var13 = -65788974
                                                                                    * 390084627
                                                                                    * -984422351
                                                                                 - -95257620;
                                                                           }
                                                                           break;
                                                                        case -441276214:
                                                                           var13 = 1762433838 * (948781247)
                                                                              + -342879299;
                                                                           continue label170;
                                                                        case -441276213:
                                                                           return null;
                                                                        case -441276212:
                                                                           return var5;
                                                                     }
                                                                  }
                                                               case 393401030:
                                                                  if (!this.h(var11, var4, var5)) {
                                                                     var13 = -2128404635;
                                                                     var13 = pf.Q(var13, 1016368788);
                                                                  } else {
                                                                     var13 = -1362091263
                                                                           + (843026076)
                                                                           + (1416041377)
                                                                        ^ 70893956
                                                                        ^ 641586815;
                                                                  }
                                                                  break;
                                                               case 393401031:
                                                               default:
                                                                  var13 = (1762433838) * (948781247)
                                                                     + -342879299;
                                                                  continue label170;
                                                            }
                                                         }
                                                      case 1699805097:
                                                         if (var5.size() + (2) > var3) {
                                                            var13 = 1088186798;
                                                            var13 = pf.P(var13, 877498470);
                                                         } else {
                                                            var13 = 949906138;
                                                            var13 = pf.O(var13, -1270984489);
                                                         }
                                                         break;
                                                      case 1699805098:
                                                         var7 = 1;
                                                         var13 = (1762433838) * 948781247 + -342879299;
                                                         continue label170;
                                                      case 1699805099:
                                                      default:
                                                         if (!this.h(var10, var4, var5)) {
                                                            var13 = (-1502459942) / (6)
                                                               + (1950215090);
                                                         } else {
                                                            var13 = 1897544397;
                                                            var13 = pf.N(var13, 1379550380);
                                                         }
                                                         break;
                                                      case 1699805100:
                                                         return var5;
                                                   }
                                                }
                                             case 275646233:
                                                var13 = (1762433838) * (948781247) + (-342879299);
                                                continue label170;
                                          }
                                       }
                                    }
                                 case -82224371:
                                    var13 = -181443177;
                                    var13 = pf.S(var13, 1553146991);
                                    continue label172;
                                 case -82224370:
                                    tr.d();
                                    var13 = (1678337481 / 15 - (1385252610)) * (1365171907)
                                       - 105526400
                                       + -613075752;
                                    break;
                                 case -82224369:
                                 default:
                                    if (var8.hasNext()) {
                                       var13 = 1563152043;
                                       var13 = pf.L(var13, 663135399);
                                    } else {
                                       var13 = 1352869939 * (19504539) * 1083954663
                                          + 437694470;
                                    }
                              }
                           }
                        }
                     case 1214355664:
                        return var5;
                  }
               }
         }
      }
   }

   private boolean h(mA var1, BooleanSupplier var2, List<BlockPos> var3) {
      int var4 = -1143448037;
      var4 = pf.af(var4, -1369441738);

      while (true) {
         switch (var4) {
            case 683283132:
               var3.add(var1.a());
               return (boolean)((int)-1178522392L ^ true);
            case 683283133:
            default:
               if (!this.m(var1, var2)) {
                  var4 = -1716697564;
                  var4 = pf.ae(var4, 1095579377);
               } else {
                  var4 = (-438097988) / (5)
                     + (-862490284)
                     - (-1008864589)
                     + 624528424;
               }
               break;
            case 683283134:
               return (boolean)((int)-1954472929L ^ true);
            case 683283135:
               throw null;
         }
      }
   }

   private mA i(mA var1, BlockPos var2) {
      int var9 = (-627977441) * (-1962663117) * (-1301583771) + (-230755979);

      while (true) {
         switch (var9) {
            case 1448888114:
               return null;
            case 1448888115:
               if (new Box(var2).intersects(this.d.player.getBoundingBox())) {
                  var9 = 984546065;
                  var9 = pf.ah(var9, 145735413);
               } else {
                  var9 = 22097451;
                  var9 = pf.ag(var9, 838734710);
               }
               break;
            case 1448888116:
               ja.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7kshl9bvivl5k", 32) ^ -5015262538805291852L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8mek8h863ls5u", 32) ^ 3804002961759858878L)
               );
               return null;
            case 1448888117:
               Direction[] var3 = b;
               int var4 = var3.length;
               int var5 = 0;
               var9 = -798690069;
               var9 = pf.ai(var9, 515019593);

               label48:
               while (true) {
                  BlockPos var7;
                  Direction var8;
                  switch (var9) {
                     case 336665275:
                        throw null;
                     case 336665276:
                     default:
                        if (var5 < var4) {
                           var9 = 1760458748;
                           var9 = pf.aj(var9, -1428280721);
                        } else {
                           var9 = 667369303 / (8)
                              ^ 283770196;
                        }
                        continue;
                     case 336665277:
                        Direction var6 = var3[var5];
                        var7 = var2.offset(var6);
                        var8 = var6.getOpposite();
                        if (this.k(var1, var7, var8)) {
                           var9 = 1291252752;
                           var9 = pf.ak(var9, -1436913807);
                        } else {
                           var9 = Math.max(
                                 -1908690429 / 7
                                    + (-1656440217),
                                 1727099451
                              )
                              ^ -970685380;
                        }
                        break;
                     case 336665278:
                        return null;
                  }

                  while (true) {
                     switch (var9) {
                        case -1596590585:
                           var5++;
                           var9 = Math.max(-798690069, 700857570) + (-364192294);
                           continue label48;
                        case -1596590583:
                           oy.a();
                        case -1596590584:
                           return new mA(var2, var7, var8, var1.d(), var1.e(), var1.f());
                        case -1596590582:
                        default:
                           if (this.q(var7)) {
                              var9 = (-1985527403) / 11 / 6
                                 ^ 1591804756;
                           } else {
                              var9 = Math.max(
                                    -1908690429 / (7)
                                       + -1656440217,
                                    1727099451
                                 )
                                 ^ -970685380;
                           }
                     }
                  }
               }
            case 1448888118:
            default:
               if (this.p(var2)) {
                  var9 = 131846261 + 1317041854;
               } else {
                  var9 = Math.max(
                           Math.max(984546065, -1068437616) ^ -755567274,
                           1960956645
                        )
                        / (5)
                     + 1056696785;
               }
         }
      }
   }

   private mA j(mA var1, BlockPos var2) {
      int var9 = 1071312793;
      var9 = pf.ax(var9, 861346942);

      label73:
      while (true) {
         switch (var9) {
            case -325254064:
               break label73;
            case -325254063:
               Direction[] var3 = b;
               int var4 = var3.length;
               int var5 = 0;
               var9 = 179454174 - (1078322186) - (-1076608738);

               label71:
               while (true) {
                  switch (var9) {
                     case 177740724:
                        return null;
                     case 177740725:
                        break label73;
                     case 177740726:
                     default:
                        if (var5 < var4) {
                           var9 = 1105447593 * -1462612723 ^ 162530338;
                        } else {
                           var9 = -1974254819;
                           var9 = pf.at(var9, 151823321);
                        }
                        continue;
                     case 177740727:
                  }

                  Direction var6 = var3[var5];
                  BlockPos var7 = var2.offset(var6);
                  if (this.p(var7)) {
                     var9 = (
                           Math.max(-591805858 / 13, -1980002066)
                              ^ -1489668767
                        )
                        + (2064308594);
                  } else {
                     var9 = Math.max(
                           (-1143603882) * 1445738105 ^ 1822002875, -1536141543
                        )
                        ^ -482185898;
                  }

                  while (true) {
                     switch (var9) {
                        case -712572344:
                           break label73;
                        case -712572343:
                           var9 = -1143603882;
                           var9 = pf.av(var9, -356206436);
                           continue;
                        case -712572342:
                        default:
                           if (!this.k(var1, var7, var6.getOpposite())) {
                              var9 = -41933153;
                              var9 = pf.au(var9, -549589941);
                           } else {
                              var9 = ((1204224855) + 1467637326 + -1647125794)
                                    * (1943741361)
                                 - (1110192514)
                                 + 2069787707;
                           }
                           continue;
                        case -712572341:
                           var5++;
                           var9 = (179454174) - 1078322186 - (-1076608738);
                           continue label71;
                        case -712572340:
                     }

                     mA var8 = this.i(var1, var7);
                     if (var8 != null) {
                        var9 = (2120021017 - (-1973649275)) / 4
                              - -1021186591
                              - (-1644609729)
                           ^ 1501020378;
                        switch (var9) {
                           case -1030541537:
                           default:
                              return var8;
                           case -1030541536:
                              throw null;
                        }
                     }

                     var9 = -1143603882;
                     var9 = pf.aw(var9, -637874348);
                  }
               }
            case -325254062:
               return null;
            case -325254061:
            default:
               if (new Box(var2).intersects(this.d.player.getBoundingBox())) {
                  var9 = -66226411;
                  var9 = pf.as(var9, 873989139);
               } else {
                  var9 = 1305247171;
                  var9 = pf.ar(var9, -1502144131);
               }
         }
      }

      hI.g(1);
      return null;
   }

   private boolean k(mA var1, BlockPos var2, Direction var3) {
      int var7 = (1611262607 - -1629807409) * 129056313 + (606145693);
      Vec3d var4;
      double var5;
      switch (var7) {
         case -14590884:
            sZ.K();
            vS.i((boolean)((int)173934708L ^ true), (boolean)((int)-229614676L ^ true), (boolean)(1));
         case -14590883:
         default:
            var4 = var1.f();
            var5 = this.r();
            if (hP.l(var4, var2, var3)) {
               var7 = -446229047;
               var7 = pf.j(var7, -783981408);
            } else {
               var7 = 1648598983;
               var7 = pf.i(var7, 2100719173);
            }
      }

      int var10000;
      label37:
      while (true) {
         switch (var7) {
            case -751232167:
               var10000 = 1;
               var7 = -834573702;
               var7 = pf.m(var7, 696708846);
               break label37;
            case -751232166:
               if (hP.b(var4, var1.d(), var1.e(), new Box(var2), var5)) {
                  var7 = -1806120145;
                  var7 = pf.l(var7, -1819219476);
               } else {
                  var7 = 1648598983;
                  var7 = pf.k(var7, 1028502761);
               }
               break;
            case -751232165:
               var10000 = 0;
               var7 = (-834573702 + -1859970182 + (359577414)) / (13)
                  - -953966914;
               break label37;
            case -751232164:
               oV.j(0, -1);
            case -751232163:
            default:
               if (hP.m(var4, var2, var5)) {
                  var7 = (-311390236) + (713987117) - 1153829047;
               } else {
                  var7 = (1648598983) + 2108385216 - (213249068);
               }
         }
      }

      while (true) {
         switch (var7) {
            case 1104736207:
               pI.d(
                  0,
                  2,
                  (boolean)(0),
                  (boolean)(1),
                  2
               );
               GrimCombatCoordinator.serverLookKnown();
               var7 = (287233671 / (6) ^ -1915186825)
                  - -1858742077
                  + 814160091;
               break;
            case 1104736208:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean l(mA var1) {
      return this.m(var1, () -> (boolean)(1));
   }

   public boolean m(mA var1, BooleanSupplier var2) {
      int var14 = -153633200;
      var14 = pf.bh(var14, -1092141342);
      ClientPlayerEntity var3;
      switch (var14) {
         case 1309813866:
         default:
            var3 = this.d.player;
            if (var3 != null) {
               var14 = 44696976;
               var14 = pf.aR(var14, 233344541);
            } else {
               var14 = (1239789360) - 1745069830 - 1887544959;
            }
            break;
         case 1309813867:
            qN.i(
               Double.longBitsToDouble(Long.parseUnsignedLong("5rkstn5177j9h", 32) ^ 2128687192895376689L),
               Double.longBitsToDouble(Long.parseUnsignedLong("foq5qr1f73cn2", 32) ^ 4870848435461403362L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2viaelmrrna3t", 32) ^ 3443369898120292477L)
            );
            return (boolean)(1);
      }

      while (true) {
         switch (var14) {
            case 1902141866:
            default:
               if (this.d.world != null) {
                  var14 = Math.max((-922750576) + (-62376028), 302140167) ^ 1667377834;
               } else {
                  var14 = (1239789360) - (1745069830) - (1887544959);
               }
               break;
            case 1902141867:
               return false;
            case 1902141868:
               ki.e(Double.longBitsToDouble(Long.parseUnsignedLong("ft3vu5gbg4ub4", 32) ^ -4508105236656522908L));
               ar.h(1, (boolean)((int)227686432L ^ true), (boolean)((int)1797548643L ^ true));
            case 1902141865:
               ItemStack var4 = var3.getMainHandStack();
               if (!this.o(var4)) {
                  var14 = 563595893;
                  var14 = pf.aT(var14, -1995252769);
               } else {
                  var14 = -53518603;
                  var14 = pf.aS(var14, 361625435);
               }

               BlockItem var5;
               BlockHitResult var6;
               ItemPlacementContext var7;
               switch (var14) {
                  case -1152668765:
                     vK.h(Double.longBitsToDouble(Long.parseUnsignedLong("d6qrfn7sc4g9f", 32) ^ -1397400414835293905L));
                     gp.h(2, 1);
                  case -1152668764:
                     var5 = (BlockItem)var4.getItem();
                     var6 = new BlockHitResult(hP.k(var1.b(), var1.c()), var1.c(), var1.b(), (boolean)((int)-587883362L ^ true));
                     var7 = new ItemPlacementContext(var3, Hand.MAIN_HAND, var4, var6);
                     if (var7.canPlace()) {
                        var14 = 178820307;
                        var14 = pf.aU(var14, -1629148517);
                     } else {
                        var14 = Math.max(542203522, 1977274629)
                           ^ 1793865031
                           ^ -1448406762;
                     }
                     break;
                  case -1152668763:
                  default:
                     return (boolean)((int)-1670714110L ^ true);
               }

               while (true) {
                  switch (var14) {
                     case -1231162030:
                        BlockState var8 = var5.getBlock().getPlacementState(var7);
                        if (var8 != null) {
                           var14 = (616840544) + -1546571839 + (2063687881) - (2128721738);
                        } else {
                           var14 = 110331602;
                           var14 = pf.aW(var14, -190408981);
                        }

                        while (true) {
                           switch (var14) {
                              case -994765158:
                                 if (!this.d.world.canPlace(var8, var1.a(), ShapeContext.ofPlacement(var3))) {
                                    var14 = 480460702 + (-1475225855);
                                 } else {
                                    var14 = -1648896975;
                                    var14 = pf.aY(var14, -5692494);
                                 }
                                 break;
                              case -994765157:
                                 return (boolean)((int)221534335L ^ true);
                              case -994765156:
                                 if (!var2.getAsBoolean()) {
                                    var14 = -1169743101;
                                    var14 = pf.ba(var14, -2026535880);
                                 } else {
                                    var14 = -1464921468;
                                    var14 = pf.aZ(var14, 2036222431);
                                 }
                                 break;
                              case -994765155:
                                 BlockState var9 = this.d.world.getBlockState(var1.a());
                                 int var10 = var3.getInventory().getSelectedSloItemStack var11 = var4.copy();
                                 int var12 = GrimCombatCoordinator.sentActionCounActionResult var13 = this.d.interactionManager.interactBlock(var3, Hand.MAIN_HAND, var6);
                                 if (GrimCombatCoordinator.sentActionCount() == var12) {
                                    var14 = 1377507842;
                                    var14 = pf.bb(var14, 750423398);
                                 } else {
                                    var14 = -125410353
                                          / 11
                                          * (669926095)
                                          / (15)
                                       ^ -839154180;
                                 }

                                 while (true) {
                                    switch (var14) {
                                       case 858327405:
                                          return (boolean)(1);
                                       case 858327406:
                                          if (var13.isAccepted()) {
                                             var14 = -1905491372;
                                             var14 = pf.bg(var14, 2067417720);
                                          } else {
                                             var14 = 657064704;
                                             var14 = pf.bf(var14, 566194135);
                                          }
                                          break;
                                       case 858327407:
                                          var3.swingHand(Hand.MAIN_HAND);
                                          var14 = 657064704 ^ -651641378 ^ -852772941;
                                          break;
                                       case 858327408:
                                          hU.d(10, -6);
                                          sZ.a(
                                             Float.intBitsToFloat(-1082130432),
                                             Float.intBitsToFloat(0),
                                             (boolean)(0)
                                          );
                                       case 858327409:
                                          var3.getInventory().setStack(var10, var11);
                                          return (boolean)((int)-1945307681L ^ true);
                                       case 858327410:
                                          this.d.world.setBlockState(var1.a(), var9, 19);
                                          var14 = 1803251955;
                                          var14 = pf.bd(var14, 651435296);
                                          break;
                                       case 858327411:
                                          if (var13 != null) {
                                             var14 = ((-1988623701) * -613310563 ^ 1457117806)
                                                - 1505023106
                                                + 1954074687;
                                          } else {
                                             var14 = 657064704;
                                             var14 = pf.be(var14, -2073862736);
                                          }
                                          break;
                                       case 858327412:
                                       default:
                                          if (this.d.world.getBlockState(var1.a()) != var9) {
                                             var14 = 1208631237;
                                             var14 = pf.bc(var14, 168391957);
                                          } else {
                                             var14 = Math.max(1803251955, -1443832464) ^ 1481800066;
                                          }
                                    }
                                 }
                              case -994765154:
                                 AutoReconnectBridge.showButtons();
                                 vS.g(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("14bnpo92kh9ab", 32) ^ -5922521847164263093L),
                                    (boolean)(0)
                                 );
                              case -994765152:
                              default:
                                 if (!var8.canPlaceAt(this.d.world, var1.a())) {
                                    var14 = 110331602;
                                    var14 = pf.aX(var14, 1423900066);
                                 } else {
                                    var14 = (-390734283 ^ 939536748 ^ 1384918624)
                                       - (-1115379041);
                                 }
                                 break;
                              case -994765153:
                                 return (boolean)(0);
                              case -994765151:
                                 return (boolean)((int)-674386620L ^ true);
                           }
                        }
                     case -1231162029:
                     default:
                        if (!var7.getBlockPos().equals(var1.a())) {
                           var14 = 542203522;
                           var14 = pf.aV(var14, 746491322);
                        } else {
                           var14 = Math.max(1914714988 ^ -1583614922, 864806184)
                              + (-2095968214);
                        }
                        break;
                     case -1231162028:
                        return (boolean)(0);
                     case -1231162027:
                        ju.values();
                        var14 = 1536214688;
                        var14 = pf.aQ(var14, -1769798719);
                  }
               }
            case 1902141869:
               if (this.d.interactionManager == null) {
                  var14 = (1239789360) - 1745069830 - 1887544959;
               } else {
                  var14 = -264795766 * (-532755093) * 854034159 ^ 961133019;
               }
         }
      }
   }

   public int n() {
      int var7 = (
            1614321946 / 7 * -1794580517 / (9)
               ^ 770908996
         )
         + (-1899323923);
      ClientPlayerEntity var1;
      switch (var7) {
         case 1622504446:
            return 10;
         case 1622504447:
         default:
            var1 = this.d.player;
            if (var1 == null) {
               var7 = (-928270393) + -1680269437 ^ -734584674;
            } else {
               var7 = -89162264;
               var7 = pf.bp(var7, -1826855952);
            }
      }

      while (true) {
         switch (var7) {
            case -1330382892:
            default:
               return -1;
            case -1330382891:
               int var2 = var1.getInventory().getSelectedSloif (var2 >= 0) {
                  var7 = 2010711229;
                  var7 = pf.br(var7, 1423707008);
               } else {
                  var7 = -2146319909;
                  var7 = pf.bq(var7, 1728772496);
               }

               while (true) {
                  switch (var7) {
                     case -1224010713:
                        if (this.o(var1.getInventory().getStack(var2))) {
                           var7 = -16971298;
                           var7 = pf.bu(var7, -1908976396);
                        } else {
                           var7 = (-2146319909 - (787401730) ^ 1503695002)
                              + (-1680843004)
                              + 314068961;
                        }
                        break;
                     case -1224010712:
                        int var3 = -1;
                        int var4 = 0;
                        int var5 = 0;
                        var7 = 899070459;
                        var7 = pf.bv(var7, -1312697642);

                        label75:
                        while (true) {
                           switch (var7) {
                              case -11443847:
                              default:
                                 if (var5 <= 8) {
                                    var7 = (1956529460) * -1521093739 - -1698610742;
                                 } else {
                                    var7 = Math.max(
                                          Math.max((-922883320) / 9, 1360856956)
                                             ^ 738151393,
                                          -1256105569
                                       )
                                       + (-2073094946);
                                 }
                                 break;
                              case -11443846:
                                 ItemStack var6 = var1.getInventory().getStack(var5);
                                 if (this.o(var6)) {
                                    var7 = 437431481;
                                    var7 = pf.bw(var7, -1946042222);
                                 } else {
                                    var7 = (-43351212) - 1424851613 - -489330853;
                                 }

                                 while (true) {
                                    switch (var7) {
                                       case -978871974:
                                          return ow.v(0, -8);
                                       case -978871973:
                                          var3 = var5;
                                          var4 = var6.getCounvar7 = -43351212;
                                          var7 = pf.by(var7, 1551936571);
                                          break;
                                       case -978871972:
                                          var5++;
                                          var7 = 899070459;
                                          var7 = pf.bz(var7, -1169097740);
                                          continue label75;
                                       case -978871971:
                                       default:
                                          if (var6.getCount() > var4) {
                                             var7 = 1688126696;
                                             var7 = pf.bx(var7, 830642223);
                                          } else {
                                             var7 = (-43351212) - 1424851613 - (-489330853);
                                          }
                                    }
                                 }
                              case -11443845:
                                 return var3;
                              case -11443844:
                                 return 10;
                           }
                        }
                     case -1224010711:
                     default:
                        if (var2 <= (8)) {
                           var7 = -27294864;
                           var7 = pf.bt(var7, -1371703202);
                        } else {
                           var7 = -2146319909;
                           var7 = pf.bs(var7, -68049768);
                        }
                        break;
                     case -1224010710:
                        return var2;
                     case -1224010709:
                        fd.f(
                           (boolean)((int)-572671045L ^ true),
                           (boolean)(1),
                           Long.parseUnsignedLong("et9qbf2panmki", 32) ^ -1249947389806257512L,
                           Long.parseUnsignedLong("1l2ie0ifidinf", 32) ^ 1912426773529152233L,
                           Long.parseUnsignedLong("9eojcr8hvpn7p", 32) ^ 7538343142102344454L
                        );
                        ln.c(-4, 1, 1);
                        var7 = -534155968;
                        var7 = pf.bo(var7, -314634024);
                  }
               }
            case -1330382890:
               dz.v(10, 9687);
               var7 = 1174516378 / (12) - 222387810;
         }
      }
   }

   public boolean o(ItemStack var1) {
      int var4 = -731786720;
      var4 = pf.aq(var4, -1985009068);

      while (true) {
         switch (var4) {
            case -463871545:
               throw null;
            case -463871544:
               return (boolean)((int)-1505383300L ^ true);
            case -463871543:
               Item var3 = var1.getItem();
               if (var3 instanceof BlockItem) {
                  var4 = -931780081 - (-1130752105);
               } else {
                  var4 = ((2075262488) + -140381053) * 2131323367 ^ -530026844;
               }

               label56:
               switch (var4) {
                  case 198972024:
                  default:
                     BlockItem var2 = (BlockItem)var3;
                     var4 = 1533885043;
                     var4 = pf.an(var4, -1943642208);
                     switch (var4) {
                        case -366590741:
                        default:
                           var5 = var2.getBlock();
                           if (!(var5 instanceof FallingBlock)) {
                              var4 = -2049882967 + (-2022242418) - (-900926746);
                           } else {
                              var4 = 2135135047;
                              var4 = pf.ao(var4, -986476086);
                           }
                           break label56;
                        case -366590740:
                           return (boolean)(1);
                     }
                  case 198972025:
                     return (boolean)(0);
                  case 198972026:
                     x.f(
                        Double.longBitsToDouble(Long.parseUnsignedLong("b62rm5jrbafjq", 32) ^ 935471283099221626L),
                        10,
                        Double.longBitsToDouble(Long.parseUnsignedLong("ejkgn0toa6fdm", 32) ^ -6212127415282221642L)
                     );
                     return kF.a();
               }

               while (true) {
                  switch (var4) {
                     case 1123768654:
                        ob.c(
                           7,
                           -15959,
                           -1,
                           -1,
                           1,
                           -1,
                           2
                        );
                        var4 = (-881010197 ^ -1523331369 ^ 76400948)
                           + -1501985253
                           - (-1560687893)
                           - 1310333897;
                        break;
                     case 1123768655:
                        return (boolean)(0);
                     case 1123768656:
                        return (boolean)((int)-546476504L ^ true);
                     case 1123768657:
                     default:
                        if (var5 instanceof TntBlock) {
                           var4 = 2135135047;
                           var4 = pf.ap(var4, 917228826);
                        } else {
                           var4 = (-163872961) + (-1477267775) - (1530057901);
                        }
                        break;
                     case 1123768658:
                        return var5.getDefaultState().isFullCube(this.d.world, this.d.player.getBlockPos());
                     case 1123768659:
                        if (BlockUtils.isClickable(var5)) {
                           var4 = (634432295) / 8 + (1044464620);
                        } else {
                           var4 = 2049194878 / (15) + 987155667;
                        }
                  }
               }
            case -463871542:
            default:
               if (var1 != null) {
                  var4 = (-1801270168 * (1010475499) - (-395874410))
                        * (2075643329)
                     + (790323817);
               } else {
                  var4 = 1784981363 / 16 - (575432879);
               }
               break;
            case -463871541:
               if (!var1.isEmpty()) {
                  var4 = 1646855897;
                  var4 = pf.am(var4, 735702199);
               } else {
                  var4 = 1784981363;
                  var4 = pf.al(var4, 1593842922);
               }
               break;
            case -463871540:
               if (this.d.world != null) {
                  var4 = Math.max(
                        -1005072896 + (-365523076), -1411339284
                     )
                     + 906724433;
               } else {
                  var4 = (1784981363) / 16 - 575432879;
               }
               break;
            case -463871539:
               if (this.d.player == null) {
                  var4 = 1784981363 / 16 - 575432879;
               } else {
                  var4 = -2054080737 * 957152923 - (-1950924804);
               }
         }
      }
   }

   public boolean p(BlockPos var1) {
      int var2 = 602234361;
      var2 = pf.bn(var2, -1125868096);

      int var10000;
      label30:
      while (true) {
         switch (var2) {
            case -1548470415:
               iC.v(-8, 0, -1, 1);
               bX.h(10, 16, 8);
            case -1548470413:
               if (this.d.world.isChunkLoaded(var1)) {
                  var2 = -1604280253;
                  var2 = pf.bj(var2, 702157670);
               } else {
                  var2 = -400345134 * (-356656751) - -941551461 + (-347625445);
               }
               break;
            case -1548470414:
               var10000 = 0;
               var2 = 1847805872;
               var2 = pf.bm(var2, -1155189801);
               break label30;
            case -1548470412:
            default:
               if (this.d.world != null) {
                  var2 = ((-1146791714) + (-877568793)) / 10 - (606955263)
                     ^ 1819647068;
               } else {
                  var2 = -400345134;
                  var2 = pf.bi(var2, 2121107533);
               }
               break;
            case -1548470411:
               var10000 = 1;
               var2 = 1847805872;
               var2 = pf.bl(var2, 976211233);
               break label30;
            case -1548470410:
               if (this.d.world.getBlockState(var1).isReplaceable()) {
                  var2 = (-1188576854 + (-968538359) ^ -1435423620) + (-828894554);
               } else {
                  var2 = -400345134;
                  var2 = pf.bk(var2, -1301136235);
               }
         }
      }

      switch (var2) {
         case -223931856:
            rg.a();
            bB.p(
               (boolean)((int)893283801L ^ true),
               Float.intBitsToFloat(-1082130432),
               7,
               0
            );
            return (boolean)((int)1665567710L ^ true);
         case -223931855:
         default:
            return (boolean)var10000;
      }
   }

   public boolean q(BlockPos var1) {
      int var4 = -406398933;
      var4 = pf.h(var4, 849087454);

      while (true) {
         switch (var4) {
            case 793929679:
               if (!this.d.world.isChunkLoaded(var1)) {
                  var4 = (-946552417 - (311749667) ^ -1424678136) - (-258437468);
               } else {
                  var4 = -1779385350;
                  var4 = pf.b(var4, -140458710);
               }
               break;
            case 793929680:
               return (boolean)(0);
            case 793929681:
               return fV.k(
                  (boolean)(0),
                  (boolean)((int)-162280584L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ogb5hbv3k1f6", 32) ^ 6647706172620670438L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b0qm6r0kkrbk5", 32) ^ 1119926089063181957L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3pkupi4fbo5jf", 32) ^ 8994772098098140783L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dm2sl8n4203df", 32) ^ -7274556646144078417L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9klebrtt19nqr", 32) ^ -2714039039734522021L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3tftdf0jfl981", 32) ^ 9123076201730712833L),
                  -1,
                  -12195,
                  1000
               );
            case 793929682:
               BlockState var2 = this.d.world.getBlockState(var1);
               if (!var2.isAir()) {
                  var4 = (709796237 * (-775788083) ^ 1864017746) - -105587371;
               } else {
                  var4 = -1330754741 + (1802391861) + (-1246722988) - (125003884);
               }

               while (true) {
                  switch (var4) {
                     case -900089755:
                        sL.a();
                        Wobble.at(12, Float.intBitsToFloat(1073741824));
                     case -900089754:
                     default:
                        if (var2.isReplaceable()) {
                           var4 = (-1330754741)
                              + (1802391861)
                              + (-1246722988)
                              - 125003884;
                        } else {
                           var4 = -1118336064;
                           var4 = pf.c(var4, -89771222);
                        }
                        break;
                     case -900089753:
                        Block var3 = var2.getBlock();
                        if (!BlockUtils.isClickable(var3)) {
                           var4 = -831919078;
                           var4 = pf.d(var4, 1238504763);
                        } else {
                           var4 = -1561316177 / 11 / (4)
                              + 1000264473;
                        }

                        int var10000;
                        label51:
                        while (true) {
                           switch (var4) {
                              case 964780012:
                              default:
                                 if (!(var3 instanceof LeverBlock)) {
                                    var4 = -242366309;
                                    var4 = pf.e(var4, -1340090848);
                                 } else {
                                    var4 = -1561316177
                                          / (11)
                                          / (4)
                                       + (1000264473);
                                 }
                                 break;
                              case 964780013:
                                 as.f(16);
                                 fh.i();
                                 var4 = (1814616432 - -390093638)
                                       * (-1142920187)
                                    ^ 2053642486;
                                 break;
                              case 964780014:
                                 var10000 = 1;
                                 var4 = 1493502591;
                                 var4 = pf.f(var4, -1602348364);
                                 break label51;
                              case 964780015:
                                 var10000 = 0;
                                 var4 = 1493502591;
                                 var4 = pf.g(var4, -523737110);
                                 break label51;
                           }
                        }

                        switch (var4) {
                           case 2072538657:
                           default:
                              return (boolean)var10000;
                           case 2072538658:
                              return qY.a();
                        }
                     case -900089752:
                        return (boolean)((int)-1203774103L ^ true);
                  }
               }
            case 793929683:
            default:
               if (this.d.world != null) {
                  var4 = (1654060558) * (328451733) ^ 1466199529;
               } else {
                  var4 = -946552417;
                  var4 = pf.a(var4, 790711937);
               }
         }
      }
   }

   private double r() {
      int var1 = ((-2097982813) + 1924065085)
            * (-1489565581)
            / 13
            / 10
         - -1307561787;

      while (true) {
         double var10000;
         switch (var1) {
            case 1306633696:
            default:
               if (this.d.player == null) {
                  var1 = 125825016;
                  var1 = pf.bR(var1, 712193010);
               } else {
                  var1 = (-1542428696 - -447302522 ^ -1517142833) / (16)
                     ^ 1280515352;
               }
               continue;
            case 1306633697:
               return ua.s(Long.parseUnsignedLong("df774qiuaj8pj", 32) ^ -2910199656838749383L, Long.parseUnsignedLong("iltmanmdlg7e", 32) ^ 673207149477413100L);
            case 1306633698:
               var10000 = this.d.player.getBlockInteractionRange();
               var1 = -927208255;
               var1 = pf.bS(var1, 871547369);
               break;
            case 1306633699:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("27qo3699193ho", 32) ^ 7203792593616145976L);
               var1 = (-927208255) - (-76230308) + (-40041349);
         }

         switch (var1) {
            case -891019297:
               gC.a();
            case -891019296:
            default:
               return var10000;
         }
      }
   }

   static {
Direction[] var10000 = new Direction[4];
      var10000[0] = Direction.NORTH;
      var10000[1] = Direction.SOUTH;
      var10000[2] = Direction.WEST;
      var10000[3] = Direction.EAST;
      a = var10000;
      var10000 = new Direction[5];
      var10000[0] = Direction.DOWN;
      var10000[1] = Direction.NORTH;
      var10000[2] = Direction.SOUTH;
      var10000[3] = Direction.WEST;
      var10000[4] = Direction.EAST;
      b = var10000;
   }

}
