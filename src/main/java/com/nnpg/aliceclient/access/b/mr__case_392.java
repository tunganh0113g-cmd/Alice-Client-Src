package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.builtin.FlightBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.TimerBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;

public final class mr {
private mr() {
   }

   public static boolean a(PlayerEntity var0) {
      return b(var0, (boolean)(1), (boolean)((int)-530714909L ^ true), (boolean)(0))
         .stream()
         .noneMatch(var0x -> C.a.world.getBlockState(var0x).isReplaceable());
   }

   public static HashSet<BlockPos> b(PlayerEntity var0, boolean var1, boolean var2, boolean var3) {
      return c(var0, var1, var2, var2, var3);
   }

   public static HashSet<BlockPos> c(PlayerEntity var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      int var7 = Math.max((875932631) - (366617108), -867407848)
         ^ 1470357170
         ^ 711412631;
      Box var5;

      var7 = switch (var7) {
         default -> {
            var5 = var0.getBoundingBox();
            if (Y.a()) {
               yield (-783981683) + (1708009766) + (404020824);
            } else {
               var7 = 1055714776;
               yield dc.cU(var7, -1513898228);
            }
         }
         case 1671372007 -> throw null;
      };

      while (true) {
         switch (var7) {
            case 1328048905:
               FreecamBridge.isRunning();
               return null;
            case 1328048906:
               HashSet var6 = d(var0, var5, var1, var2, var3, var4);
               if (var6 != null) {
                  var7 = Math.max((-2028099750) + (-841903566), -999904579)
                     + (-720302171)
                     - (-528011057)
                     - (-1974443924);
                  switch (var7) {
                     case -1087850506:
                     default:
                        return var6;
                     case -1087850505:
                        throw null;
                  }
               }

               var7 = 1055714776;
               var7 = dc.cV(var7, -435752579);
               break;
            case 1328048907:
            default:
               if (Y.c(var5.minX, var5.minY, var5.minZ, var5.maxX, var5.maxY, var5.maxZ)) {
                  var7 = (2071609540) / (16)
                     ^ 1025265177
                     ^ 1971552543;
               } else {
                  var7 = ((1055714776) - (672563839) - 1944341060)
                        / 4
                     ^ -1483414710;
               }
               break;
            case 1328048908:
               return e(var0, var5, var1, var2, var3, var4);
         }
      }
   }

   private static HashSet<BlockPos> d(PlayerEntity var0, Box var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      int var35 = -450722715;
      var35 = dc.cl(var35, 1420792734);
      BlockPos var9;
      int var10;
      switch (var35) {
         case 918448398:
            ol.j(
               Double.longBitsToDouble(Long.parseUnsignedLong("di1lplc6s5b23", 32) ^ -1808554056021267389L),
               Double.longBitsToDouble(Long.parseUnsignedLong("afcspgulrbs8c", 32) ^ 1748409888330346764L),
               Double.longBitsToDouble(Long.parseUnsignedLong("b9q3a0lcrpodh", 32) ^ -799272362645331535L),
               -1.0,
               10.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("17nnmfelugq5t", 32) ^ 1431852742575941821L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fnhd1dsc1els8", 32) ^ -4312863569619757176L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4kv370h6fphng", 32) ^ 747710806312666864L),
               Double.longBitsToDouble(Long.parseUnsignedLong("960ak5p81n5t0", 32) ^ 3238462164945311648L)
            );
            return null;
         case 918448399:
         default:
            double var6 = var1.minY - Math.floor(var1.minY);
            if (var6 > Double.longBitsToDouble(Long.parseUnsignedLong("djf2q92d73jtf", 32) ^ -1849356769484581323L)) {
               var35 = Math.max(1758552999 * 176027381 * 348353129, 320268071)
                  ^ 813807578;
            } else {
               var35 = (1838286996 - (-1920190757)) / (8)
                  + 664180420;
            }

            double var10000;
            switch (var35) {
               case 597119228:
                  var10000 = Math.floor(var1.minY);
                  var35 = -724735343
                     + (-354485617)
                     - 1067053320
                     - 276378812
                     + -1551416678;
                  break;
               case 597119229:
               default:
                  var10000 = Math.floor(var1.minY) + 1.0;
                  var35 = -724735343
                     + (-354485617)
                     - 1067053320
                     - 276378812
                     + -1551416678;
                  break;
               case 597119230:
                  throw null;
            }

            switch (var35) {
               case 320897525:
                  throw null;
               case 320897526:
               default:
                  int var8 = (int)var10000;
                  var9 = new BlockPos((int)Math.floor(var0.getX()), var8, (int)Math.floor(var0.getZ()));
                  var10 = 0;
                  if (C.a.world != null) {
                     var35 = -203088055 + -1855020910;
                  } else {
                     var35 = Math.max(-1956810888, -220609887) ^ 2005564796;
                  }
            }
      }

      label392:
      while (true) {
         switch (var35) {
            case -2058108966:
               int var36 = 2;
               var35 = ((1618930592) + (-303330419)) * (-1772502203) ^ -417773230;

               label390:
               while (true) {
                  switch (var35) {
                     case -284741772:
                        ny.r(Double.longBitsToDouble(Long.parseUnsignedLong("4l3290cbgj6ji", 32) ^ 5371748733166393970L), 0);
                        cR.m(1, 1, 2, 1);
                     case -284741773:
                     default:
                        if (var36 > (3)) {
                           var35 = Math.max(-1956810888, -220609887) ^ 2005564796;
                           continue label392;
                        }

                        var35 = -590698524;
                        var35 = dc.cm(var35, 1205094728);
                        continue;
                     case -284741771:
                        BlockPos var37 = var9.down(var36);
                        if (C.a.world.getBlockState(var37).isReplaceable()) {
                           var35 = Math.max(-1648529830, -759393556) + -456098179;
                        } else {
                           var35 = 420417634;
                           var35 = dc.cn(var35, -1339100760);
                        }
                  }

                  while (true) {
                     switch (var35) {
                        case -1215491736:
                           var10 = var36 - (1);
                           var35 = -1956810888;
                           var35 = dc.cp(var35, 1085238960);
                           continue label392;
                        case -1215491735:
                        default:
                           var35 = -1921274875;
                           var35 = dc.co(var35, 1192515349);
                           break;
                        case -1215491734:
                           var36++;
                           var35 = ((1618930592) + -303330419) * -1772502203
                              ^ -417773230;
                           continue label390;
                        case -1215491733:
                           dO.h(
                              Double.longBitsToDouble(Long.parseUnsignedLong("3flpic0051amp", 32) ^ 8614878525109873369L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("91po1d5fske7a", 32) ^ -3390364542389569302L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("fi019m45t1es7", 32) ^ 5107127817822321543L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("e284joo45a5mt", 32) ^ 2382566681631594205L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("enkppr8c4tpf8", 32) ^ -3156115304983108120L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2qtt3ps90hh3f", 32) ^ 7887953382118835311L)
                           );
                           ar.j(Float.intBitsToFloat(0));
                           return null;
                     }
                  }
               }
            case -2058108964:
               if (C.a.world.getBlockState(var9.down()).isReplaceable()) {
                  var35 = Math.max(996108849, 1355085251)
                        / (10)
                        / (15)
                     ^ -2049284233;
               } else {
                  var35 = -1956810888;
                  var35 = dc.ca(var35, 250490808);
               }
               break;
            case -2058108963:
               BlockPos var11 = ec.a(var0);
               int[] var12 = Y.e(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var10, var11.getX(), var11.getZ());
               if (var12 == null) {
                  var35 = (Math.max(-2086986815, -1433399850) ^ -1088340362)
                     - (-971635676);
               } else {
                  var35 = 1136370787;
                  var35 = dc.cq(var35, -779473693);
               }

               while (true) {
                  switch (var35) {
                     case 1335570299:
                        int var13 = var12[0];
                        int[] var14 = Arrays.copyOfRange(var12, 1, var12.length);
                        if (var2) {
                           var35 = (268594845 + (-897912475)) * -411882123
                              - 1830993394;
                        } else {
                           var35 = (-1377134420) - (1978792301)
                              ^ -469438854
                              ^ 1135478800
                              ^ 2125893825
                              ^ -2011916946;
                        }

                        label373:
                        while (true) {
                           switch (var35) {
                              case 1727036663:
                                 return null;
                              case 1727036664:
                              default:
                                 if (C.a.world != null) {
                                    var35 = -41802716;
                                    var35 = dc.cr(var35, -743285923);
                                 } else {
                                    var35 = (-1377134420) - 1978792301
                                       ^ -469438854
                                       ^ 1135478800
                                       ^ 2125893825
                                       ^ -2011916946;
                                 }
                                 break;
                              case 1727036665:
                                 int var38 = var14.length >>> 1;
                                 ArrayList var39 = new ArrayList(var38);
                                 int var40 = 0;
                                 var35 = -186973863;
                                 var35 = dc.cs(var35, -2063126861);

                                 while (true) {
                                    switch (var35) {
                                       case -46770006:
                                       default:
                                          if (var40 < var14.length) {
                                             var35 = (
                                                   (100526833) / (12) / (16)
                                                      ^ -358624836
                                                      ^ 1754486741
                                                )
                                                + (2066406748);
                                          } else {
                                             var35 = -1094184274 / 14
                                                ^ 471061944
                                                ^ -1163249384
                                                ^ -1596400890;
                                          }
                                          break;
                                       case -46770005:
                                          Set var41 = Set.copyOf(var39);
                                          int[] var43 = new int[64];
                                          int var45 = 0;
                                          Iterator var49 = var41.iterator();
                                          var35 = -438263688;
                                          var35 = dc.cu(var35, -1710817533);

                                          label367:
                                          while (true) {
                                             switch (var35) {
                                                case -674968416:
                                                   BlockPos var52 = (BlockPos)var49.next();
                                                   Direction[] var22 = Direction.values();
                                                   int var23 = var22.length;
                                                   int var24 = 0;
                                                   var35 = -1700743087 - (-357486186);

                                                   label363:
                                                   while (true) {
                                                      Direction var27;
                                                      switch (var35) {
                                                         case -1343256903:
                                                            return null;
                                                         case -1343256902:
                                                            var35 = -438263688;
                                                            var35 = dc.cQ(var35, 1433249913);
                                                            continue label367;
                                                         case -1343256901:
                                                         default:
                                                            if (var24 < var23) {
                                                               var35 = -881044458;
                                                               var35 = dc.cx(var35, -1920158088);
                                                            } else {
                                                               var35 = -1494029590;
                                                               var35 = dc.cw(var35, 1984970298);
                                                            }
                                                            continue;
                                                         case -1343256900:
                                                            var27 = var22[var24];
                                                            if (!var27.getAxis().isVertical()) {
                                                               var35 = -472734998
                                                                  - -393501053
                                                                  + (960893775)
                                                                  - (51415920);
                                                            } else {
                                                               var35 = 247516383;
                                                               var35 = dc.cy(var35, -2008962396);
                                                            }
                                                      }

                                                      label361:
                                                      while (true) {
                                                         switch (var35) {
                                                            case 830243909:
                                                               var24++;
                                                               var35 = -347986498;
                                                               var35 = dc.cP(var35, -1961925947);
                                                               continue label363;
                                                            case 830243910:
                                                            default:
                                                               BlockPos var26;
                                                               if (!C.a.world.getBlockState(var26 = var52.offset(var27)).isReplaceable()) {
                                                                  var35 = 247516383;
                                                                  var35 = dc.cz(var35, -638904105);
                                                               } else {
                                                                  var35 = 2013958528;
                                                                  var35 = dc.cA(var35, -290560793);
                                                                  switch (var35) {
                                                                     case -840230954:
                                                                        return null;
                                                                     case -840230953:
                                                                  }

                                                                  List var25;
                                                                  if ((var25 = nk.t(var26)).isEmpty()) {
                                                                     var35 = -581760158 + -477906626;
                                                                  } else {
                                                                     var35 = (
                                                                              (778660230 - (214643116))
                                                                                    * (489940657)
                                                                                 - 1363440797
                                                                           )
                                                                           / (6)
                                                                        - 986222994;
                                                                  }

                                                                  switch (var35) {
                                                                     case -1059666786:
                                                                        Iterator var28 = var25.iterator();
                                                                        var35 = 128676507;
                                                                        var35 = dc.cB(var35, -266742881);

                                                                        label358:
                                                                        while (true) {
                                                                           switch (var35) {
                                                                              case -517334293:
                                                                                 return null;
                                                                              case -517334292:
                                                                                 AbstractClientPlayerEntity var29 = (AbstractClientPlayerEntity)var28.next();
                                                                                 if (var29 != var0) {
                                                                                    var35 = -677422361;
                                                                                    var35 = dc.cF(var35, 1652379294);

                                                                                    while (true) {
                                                                                       switch (var35) {
                                                                                          case 972989677:
                                                                                             Box var30 = var29.getBoundingBox();
                                                                                             int var31 = (int)Math.floor(
                                                                                                var30.minX
                                                                                                   + Double.longBitsToDouble(
                                                                                                      Long.parseUnsignedLong("307p5b21gp7mu", 32) ^ 1103178590624495394L
                                                                                                   )
                                                                                             );
                                                                                             int var32 = (int)Math.floor(
                                                                                                var30.maxX
                                                                                                   - Double.longBitsToDouble(
                                                                                                      Long.parseUnsignedLong("2r14cdop3d8p8", 32) ^ 1356971225607768788L
                                                                                                   )
                                                                                             );
                                                                                             int var33 = (int)Math.floor(
                                                                                                var30.minZ
                                                                                                   + Double.longBitsToDouble(
                                                                                                      Long.parseUnsignedLong("1vtrklondr44j", 32) ^ 2352874498768517487L
                                                                                                   )
                                                                                             );
                                                                                             int var34 = (int)Math.floor(
                                                                                                var30.maxZ
                                                                                                   - Double.longBitsToDouble(
                                                                                                      Long.parseUnsignedLong("2id9cpskoqdjm", 32) ^ 1613782365954154378L
                                                                                                   )
                                                                                             );
                                                                                             if (var45 + 4 > var43.length) {
                                                                                                var35 = (
                                                                                                      (-1738402291)
                                                                                                            + 1130738460
                                                                                                         ^ 1427693860
                                                                                                   )
                                                                                                   - -1233604654;
                                                                                             } else {
                                                                                                var35 = -1915135762;
                                                                                                var35 = dc.cO(var35, 310855539);
                                                                                             }

                                                                                             while (true) {
                                                                                                switch (var35) {
                                                                                                   case -664373190:
                                                                                                      var43[var45++] = var31;
                                                                                                      var43[var45++] = var32;
                                                                                                      var43[var45++] = var33;
                                                                                                      var43[var45++] = var34;
                                                                                                      var35 = (128676507)
                                                                                                         + -1894538458
                                                                                                         - -591490193
                                                                                                         - (-657037467);
                                                                                                      continue label358;
                                                                                                   case -664373188:
                                                                                                      as.I(
                                                                                                         (boolean)(0),
                                                                                                         (boolean)(0),
                                                                                                         0,
                                                                                                         1
                                                                                                      );
                                                                                                   case -664373189:
                                                                                                   default:
                                                                                                      var43 = Arrays.copyOf(
                                                                                                         var43, var43.length * (2)
                                                                                                      );
                                                                                                      var35 = -1915135762
                                                                                                            * -116690887
                                                                                                         + -1466961458
                                                                                                         - (-377769443)
                                                                                                         - (-483085195);
                                                                                                }
                                                                                             }
                                                                                          case 972989678:
                                                                                             if (var0 == C.a.player) {
                                                                                                var35 = 1216042691;
                                                                                                var35 = dc.cL(var35, 244433990);
                                                                                             } else {
                                                                                                var35 = 964558029;
                                                                                                var35 = dc.cK(var35, 1068011529);
                                                                                             }
                                                                                             break;
                                                                                          case 972989679:
                                                                                             var35 = 128676507;
                                                                                             var35 = dc.cN(var35, 1681026337);
                                                                                             continue label358;
                                                                                          case 972989680:
                                                                                             return null;
                                                                                          case 972989681:
                                                                                          default:
                                                                                             if (var29 == C.a.player) {
                                                                                                var35 = -921503748;
                                                                                                var35 = dc.cG(var35, -1222137051);
                                                                                             } else {
                                                                                                var35 = (
                                                                                                      983714650
                                                                                                         ^ -1964290841
                                                                                                         ^ 474486984
                                                                                                         ^ -639930236
                                                                                                   )
                                                                                                   + 487385851
                                                                                                   - 1491645944;
                                                                                             }
                                                                                             break;
                                                                                          case 972989682:
                                                                                             if (var29 != var0) {
                                                                                                var35 = 128676507
                                                                                                   + -1894538458
                                                                                                   - (-591490193)
                                                                                                   - -657037467;
                                                                                                continue label358;
                                                                                             }

                                                                                             var35 = -278531602;
                                                                                             var35 = dc.cJ(var35, -711972604);
                                                                                             break;
                                                                                          case 972989683:
                                                                                             if (Math.abs(var29.getY() - var0.getY())
                                                                                                > Double.longBitsToDouble(
                                                                                                   Long.parseUnsignedLong("aued90nre6d1l", 32) ^ -8013688218847071179L
                                                                                                )) {
                                                                                                var35 = (
                                                                                                         (-1849322558)
                                                                                                               / 8
                                                                                                            - -1591705896
                                                                                                      )
                                                                                                      * (-524476303)
                                                                                                   ^ -167686402;
                                                                                             } else {
                                                                                                var35 = (
                                                                                                         (-53107354)
                                                                                                               / (14)
                                                                                                            + (1265899185)
                                                                                                      )
                                                                                                      / (15)
                                                                                                   - (-888849291);
                                                                                             }
                                                                                             break;
                                                                                          case 972989684:
                                                                                             if (var5) {
                                                                                                var35 = 700973324;
                                                                                                var35 = dc.cI(var35, -75162489);
                                                                                             } else {
                                                                                                var35 = -278531602
                                                                                                      * 376859899
                                                                                                      / (14)
                                                                                                      * (-434478325)
                                                                                                      * -1445776825
                                                                                                   ^ 189040427;
                                                                                             }
                                                                                             break;
                                                                                          case 972989685:
                                                                                             if (!Friends.get().isFriend(var29)) {
                                                                                                var35 = (128676507)
                                                                                                   + (-1894538458)
                                                                                                   - (-591490193)
                                                                                                   - -657037467;
                                                                                                continue label358;
                                                                                             }

                                                                                             var35 = 964558029;
                                                                                             var35 = dc.cM(var35, -1752770073);
                                                                                             break;
                                                                                          case 972989686:
                                                                                             if (var0 == C.a.player) {
                                                                                                var35 = 128676507;
                                                                                                var35 = dc.cH(var35, 402316718);
                                                                                                continue label358;
                                                                                             }

                                                                                             var35 = (
                                                                                                   983714650
                                                                                                      ^ -1964290841
                                                                                                      ^ 474486984
                                                                                                      ^ -639930236
                                                                                                )
                                                                                                + (487385851)
                                                                                                - (1491645944);
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 var35 = 128676507;
                                                                                 var35 = dc.cE(var35, 1530664316);
                                                                                 break;
                                                                              case -517334291:
                                                                              default:
                                                                                 if (!var28.hasNext()) {
                                                                                    var35 = 247516383;
                                                                                    var35 = dc.cC(var35, 1608640277);
                                                                                    continue label361;
                                                                                 }

                                                                                 var35 = 360907088;
                                                                                 var35 = dc.cD(var35, -1812614287);
                                                                           }
                                                                        }
                                                                     case -1059666785:
                                                                        throw null;
                                                                     case -1059666784:
                                                                     default:
                                                                        var35 = (247516383) / (12)
                                                                           ^ -418962833
                                                                           ^ 1804239769
                                                                           ^ -1127506418;
                                                                  }
                                                               }
                                                               break;
                                                            case 830243911:
                                                               throw null;
                                                         }
                                                      }
                                                   }
                                                case -674968414:
                                                   throw null;
                                                case -674968415:
                                                   int[] var50 = Arrays.copyOf(var43, var45);
                                                   int[] var51 = Y.g(var14, var50);
                                                   if (var51 == null) {
                                                      var35 = (1069190979 / (8) ^ -1858277452)
                                                            * -1775140917
                                                         + -1330643960
                                                         - -2143910427;
                                                   } else {
                                                      var35 = 585623156;
                                                      var35 = dc.cS(var35, -2022834977);
                                                   }

                                                   switch (var35) {
                                                      case 789908758:
                                                         gC.h(5, 100, 16);
                                                      case 789908760:
                                                         var14 = var51;
                                                         var35 = (-1377134420) - 1978792301
                                                            ^ -469438854
                                                            ^ 1135478800
                                                            ^ 2125893825
                                                            ^ -2011916946;
                                                         continue label373;
                                                      case 789908759:
                                                      default:
                                                         return null;
                                                   }
                                                case -674968413:
                                                default:
                                                   if (var49.hasNext()) {
                                                      var35 = -2139069854;
                                                      var35 = dc.cv(var35, -1341258710);
                                                   } else {
                                                      var35 = Math.max(
                                                            (-1985901069) - (665077084),
                                                            -958142470
                                                         )
                                                         - -1976009741;
                                                   }
                                                   break;
                                                case -674968412:
                                                   if (var45 <= 0) {
                                                      var35 = (-1377134420) - 1978792301
                                                         ^ -469438854
                                                         ^ 1135478800
                                                         ^ 2125893825
                                                         ^ -2011916946;
                                                      continue label373;
                                                   }

                                                   var35 = -149989689;
                                                   var35 = dc.cR(var35, 1550782330);
                                             }
                                          }
                                       case -46770004:
                                          var39.add(new BlockPos(var14[var40], var13, var14[var40 + (1)]));
                                          var40 += 2;
                                          var35 = -186973863;
                                          var35 = dc.ct(var35, 744783925);
                                          break;
                                       case -46770003:
                                          throw null;
                                    }
                                 }
                              case 1727036666:
                                 int[] var15 = Y.i(var14);
                                 if (var15 == null) {
                                    var35 = -1388739157;
                                    var35 = dc.cb(var35, 1843492819);
                                 } else {
                                    var35 = -1652669720;
                                    var35 = dc.cT(var35, -1740146457);
                                 }

                                 int var16;
                                 byte[] var17;
                                 switch (var35) {
                                    case 347753755:
                                       var16 = var15.length >>> (1);
                                       var17 = new byte[var16];
                                       if (var3) {
                                          var35 = 1550619024;
                                          var35 = dc.cd(var35, 556710915);
                                       } else {
                                          var35 = 1965109119;
                                          var35 = dc.cc(var35, -1282735079);
                                       }
                                       break;
                                    case 347753756:
                                       kl.d(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("eufhd52u7auor", 32) ^ -3396227416007017701L),
                                          10,
                                          1
                                       );
                                    case 347753757:
                                    default:
                                       return null;
                                 }

                                 label295:
                                 while (true) {
                                    switch (var35) {
                                       case -635897895:
                                          int var42 = 0;
                                          var35 = 1987016198;
                                          var35 = dc.ce(var35, -522565599);

                                          label292:
                                          while (true) {
                                             switch (var35) {
                                                case 764979711:
                                                   return null;
                                                case 764979712:
                                                default:
                                                   if (var42 >= var16) {
                                                      var35 = 1965109119;
                                                      var35 = dc.cf(var35, 192043929);
                                                      continue label295;
                                                   }

                                                   var35 = (
                                                         Math.max(-61027847, 679608638)
                                                            ^ -1828605296
                                                      )
                                                      - (-1913976403);
                                                   continue;
                                                case 764979713:
                                             }

                                             BlockPos var44 = new BlockPos(
                                                var15[var42 * 2], var13, var15[var42 * (2) + 1]
                                             );
                                             if (C.a.world.getBlockState(var44).isReplaceable()) {
                                                var35 = (1848005060 + 1163266707 ^ 1371387027)
                                                      * -660552355
                                                   + 1874382371;
                                             } else {
                                                var35 = 1197204990
                                                      + -1650786282
                                                      - (-1594433762)
                                                      + 1387311245
                                                   ^ 1954121430;
                                             }

                                             while (true) {
                                                switch (var35) {
                                                   case -490131115:
                                                      var42++;
                                                      var35 = 1987016198;
                                                      var35 = dc.ch(var35, 433820156);
                                                      continue label292;
                                                   case -490131114:
                                                      TimerBridge.baseMultiplier();
                                                      pc.h(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("2c9h1ak36igu2", 32) ^ 7360607290047153090L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("avka1ngdtnbhk", 32) ^ 1162282455015337524L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("2scv1k4u5ids7", 32) ^ -1290314685599893625L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("e78i33324drkc", 32) ^ -2570918663623872884L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("2g6s4av2u026r", 32) ^ 7501735116832508123L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("fcsk8il01a6jr", 32) ^ -5306779036296078725L)
                                                      );
                                                      return null;
                                                   case -490131113:
                                                   default:
                                                      var17[var42] = 1;
                                                      var35 = 1197204990;
                                                      var35 = dc.cg(var35, -2016459441);
                                                }
                                             }
                                          }
                                       case -635897894:
                                       default:
                                          if (C.a.world != null) {
                                             var35 = 739925363 * (1128712113) - (-919074390);
                                          } else {
                                             var35 = Math.max((1965109119) / 12, 306008852)
                                                ^ -937057080;
                                          }
                                          break;
                                       case -635897893:
                                          hD.k(
                                             (boolean)(1),
                                             false,
                                             (boolean)(1),
                                             (boolean)(0)
                                          );
                                          return null;
                                       case -635897892:
                                          Box var18 = var0.getBoundingBox();
                                          int[] var19 = Y.k(
                                             var14, var13, var3, var4, var15, var17, var18.minX, var18.minY, var18.minZ, var18.maxX, var18.maxY, var18.maxZ
                                          );
                                          if (var19 == null) {
                                             var35 = -947929101 - (-487152510) - -1545034261;
                                          } else {
                                             var35 = -391466825;
                                             var35 = dc.ci(var35, 1844154049);
                                          }

                                          switch (var35) {
                                             case 1084257670:
                                             default:
                                                return null;
                                             case 1084257671:
                                                HashSet var20 = new HashSet(var19.length / 3);
                                                int var21 = 0;
                                                var35 = (-590964154)
                                                   - (473812394)
                                                   + (139367442);

                                                while (true) {
                                                   switch (var35) {
                                                      case -925409106:
                                                      default:
                                                         if (var21 < var19.length) {
                                                            var35 = (
                                                                     -1585329016 / 13
                                                                        + (831891536)
                                                                  )
                                                                  / (4)
                                                               + -1964541159
                                                               - (-861646269);
                                                         } else {
                                                            var35 = 361470729;
                                                            var35 = dc.cj(var35, -119338375);
                                                         }
                                                         break;
                                                      case -925409105:
                                                         throw null;
                                                      case -925409104:
                                                         return var20;
                                                      case -925409103:
                                                         var20.add(new BlockPos(var19[var21], var19[var21 + 1], var19[var21 + 2]));
                                                         var21 += 3;
                                                         var35 = -590964154;
                                                         var35 = dc.ck(var35, 21986704);
                                                   }
                                                }
                                             case 1084257672:
                                                return null;
                                          }
                                    }
                                 }
                           }
                        }
                     case 1335570300:
                     default:
                        return null;
                     case 1335570301:
                        gD.Y(Double.longBitsToDouble(Long.parseUnsignedLong("anrtm08hs0b6m", 32) ^ 1450077725342575830L), (boolean)((int)691218176L ^ true));
                        gt.a();
                        var35 = -895394364 * (1745538565)
                           + (423798528)
                           - 59815164;
                  }
               }
            case -2058108962:
               ed.r(
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("fg9km1ge7mnf0", 32) ^ -565599724426797600L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cpvie6cvmn6un", 32) ^ -8287100282300818473L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cbnu52nveh11", 32) ^ 5045436933266162721L),
                  true,
                  (boolean)((int)-2070616583L ^ true)
               );
            case -2058108965:
            default:
               if (!var0.isOnGround()) {
                  var35 = Math.max(-1391619460, 75964455) + (-2134073419);
               } else {
                  var35 = -1956810888;
                  var35 = dc.bZ(var35, 1302923017);
               }
         }
      }
   }

   private static HashSet<BlockPos> e(PlayerEntity var0, Box var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      int var35 = 28693157;
      var35 = dc.aT(var35, 310957350);
      HashSet var6;
      HashSet var7;
      switch (var35) {
         case 2091335858:
            throw null;
         case 2091335859:
         default:
            var6 = new HashSet();
            var7 = new HashSet();
            double var8 = var1.minY - Math.floor(var1.minY);
            if (var8 > Double.longBitsToDouble(Long.parseUnsignedLong("6ac454o6cedc5", 32) ^ 6546295142530067487L)) {
               var35 = -2118594889;
               var35 = dc.aW(var35, 1520409975);
            } else {
               var35 = -1203553099;
               var35 = dc.aV(var35, 944526362);
            }
      }

      double var10000;
      label450:
      while (true) {
         switch (var35) {
            case 345920235:
               kk.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("eno0vm1opj65s", 32) ^ -6069691555107989316L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9fk1q86u9bpbu", 32) ^ -2885617407226419842L),
                  1,
                  -1,
                  0,
                  127
               );
               GrimCombatCoordinator.pp$2ef9c39d$managedSlotSendInProgress();
               var35 = Math.max(Math.max(358431121 ^ -419734114, -1341185513) * 2134805721, -2044540886)
                  ^ 2131785671;
               break;
            case 345920236:
               var10000 = Math.floor(var1.minY);
               var35 = -1906907892;
               var35 = dc.aY(var35, -18982873);
               break label450;
            case 345920237:
            default:
               var10000 = Math.floor(var1.minY) + Double.longBitsToDouble(Long.parseUnsignedLong("7s4g9uhat6t7g", 32) ^ 4747367902218515696L);
               var35 = -1906907892;
               var35 = dc.aX(var35, -1802710571);
               break label450;
         }
      }

      int var10;
      int var11;
      int var12;
      int var13;
      int var14;
      BlockPos var15;
      switch (var35) {
         case 1446224549:
         default:
            var10 = (int)var10000;
            var11 = (int)Math.floor(var1.minX);
            var12 = (int)Math.floor(var1.maxX);
            var13 = (int)Math.floor(var1.minZ);
            var14 = (int)Math.floor(var1.maxZ);
            var15 = new BlockPos((int)Math.floor(var0.getX()), var10, (int)Math.floor(var0.getZ()));
            if (C.a.world != null) {
               var35 = -543256560 / (6) + -2126987940;
            } else {
               var35 = -1041978275;
               var35 = dc.aZ(var35, 205238127);
            }
            break;
         case 1446224550:
            nQ.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("92cf9bmvgrimv", 32) ^ -5854141451758351649L),
               0,
               0,
               Double.longBitsToDouble(Long.parseUnsignedLong("30oj2sdmldkka", 32) ^ -8101304050754596214L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cgrrdds3aj6gf", 32) ^ -603643501423781361L),
               2
            );
            return null;
      }

      label446:
      while (true) {
         switch (var35) {
            case 2077436594:
               pP.j(-1, 1, 2);
               FlightBridge.noSneak();
               var35 = 847744084;
               var35 = dc.av(var35, -253357795);
               break;
            case 2077436595:
               int var36 = 2;
               var35 = 1361164400 * (-1079298811) ^ 660313754;

               label444:
               while (true) {
                  BlockPos var40;
                  switch (var35) {
                     case 1962695849:
                        NoSlowBridge.crouchSlowdownSkipped();
                        return null;
                     case 1962695850:
                     default:
                        if (var36 > (3)) {
                           var35 = -1041978275;
                           var35 = dc.bb(var35, -1592779859);
                           continue label446;
                        }

                        var35 = (
                              (283602036 ^ -1976913312 ^ -1671709289)
                                    * (340919021)
                                 ^ 724476162
                           )
                           + (706925926);
                        continue;
                     case 1962695851:
                        var40 = var15.down(var36);
                        if (C.a.world.getBlockState(var40).isReplaceable()) {
                           var35 = -1392796736;
                           var35 = dc.bc(var35, 2062807828);
                        } else {
                           var35 = Math.max(1424141913 ^ 1662817758, -61584087)
                              + 577957718;
                        }
                  }

                  while (true) {
                     switch (var35) {
                        case 1517365979:
                           br.n(0, -1);
                           oV.a();
                        case 1517365982:
                           var36++;
                           var35 = (1361164400) * -1079298811 ^ 660313754;
                           continue label444;
                        case 1517365980:
                        default:
                           var35 = -1112153613;
                           var35 = dc.bd(var35, 1432706420);
                           break;
                        case 1517365981:
                           var10 = var40.up().getY();
                           var35 = -1041978275;
                           var35 = dc.be(var35, -1234318843);
                           continue label446;
                     }
                  }
               }
            case 2077436596:
            default:
               if (!var0.isOnGround()) {
                  var35 = ((-1302389799) / (16) + (1805133381) ^ -1439674684)
                     - (-575098537)
                     - (1929542331);
               } else {
                  var35 = Math.max(-1041978275 - (-1912280253), 2025763481)
                     + (51673117);
               }
               break;
            case 2077436597:
               if (C.a.world.getBlockState(var15.down()).isReplaceable()) {
                  var35 = (
                        Math.max(124934327, 1393478412) + (-1320200061)
                           ^ -3574054
                     )
                     + (2018767896)
                     + 132636998;
               } else {
                  var35 = -1041978275;
                  var35 = dc.ba(var35, 796637018);
               }
               break;
            case 2077436598:
               BlockPos var16 = ec.a(var0);
               var7.add(new BlockPos(var16.getX(), var10, var16.getZ()));
               int var17 = var11;
               var35 = -2140568466;
               var35 = dc.bf(var35, -520647084);

               label430:
               while (true) {
                  label426: {
                     Iterator var18;
                     switch (var35) {
                        case 647731418:
                           jA.a();
                           return null;
                        case 647731419:
                           if (C.a.world != null) {
                              var35 = -1217106307
                                    / 11
                                    * (1588838787)
                                    / 16
                                    * -863096857
                                 ^ -340614187;
                              continue;
                           }

                           var35 = -1838498988;
                           var35 = dc.bn(var35, -2012258299);
                           break label426;
                        case 647731420:
                        default:
                           if (var17 <= var12) {
                              var35 = -300254002;
                              var35 = dc.bh(var35, 161922134);
                           } else {
                              var35 = 1046447585;
                              var35 = dc.bg(var35, 977972328);
                           }
                           continue;
                        case 647731421:
                           if (var2) {
                              var35 = -2139564535;
                              var35 = dc.bm(var35, -484723516);
                              continue;
                           }

                           var35 = (-1838498988 ^ -55271890 ^ -391140782 ^ -1940107085)
                              + 1026498407
                              + (-601440810);
                           break label426;
                        case 647731422:
                           int var41 = var13;
                           var35 = -502550186
                              - 1877379845
                              - 1757735208
                              + (2054789706);

                           while (true) {
                              switch (var35) {
                                 case -2082875533:
                                 default:
                                    if (var41 <= var14) {
                                       var35 = Math.max(616334533, 2050391373) - -161700391;
                                    } else {
                                       var35 = -138322307 / (8) ^ 1507027953 ^ 619878230;
                                    }
                                    break;
                                 case -2082875532:
                                    if (!var1.intersects(
                                       new Box(
                                          var17,
                                          var10,
                                          var41,
                                          var17 + Double.longBitsToDouble(Long.parseUnsignedLong("e7o7ek4s65d2r", 32) ^ -2589307409534897061L),
                                          var10 + Double.longBitsToDouble(Long.parseUnsignedLong("2tj91jg44d66d", 32) ^ 1242186026261584077L),
                                          var41 + Double.longBitsToDouble(Long.parseUnsignedLong("2orngnu13c98c", 32) ^ 1413832038354920716L)
                                       )
                                    )) {
                                       var35 = Math.max(-2038938661, 1174771566) - -1037320203;
                                    } else {
                                       var35 = 2059487128
                                          + 677544385
                                          + -524939747;
                                    }
                                    break;
                                 case -2082875531:
                                    uw.n(
                                       Float.intBitsToFloat(1120403456),
                                       Float.intBitsToFloat(-1090519040),
                                       Float.intBitsToFloat(0),
                                       5
                                    );
                                 case -2082875527:
                                    var35 = -189812541;
                                    var35 = dc.bi(var35, -762521593);
                                    break;
                                 case -2082875530:
                                    var7.add(new BlockPos(var17, var10, var41));
                                    var35 = -189812541;
                                    var35 = dc.bj(var35, 1449497275);
                                    break;
                                 case -2082875529:
                                    var17++;
                                    var35 = -2140568466;
                                    var35 = dc.bl(var35, 159392009);
                                    continue label430;
                                 case -2082875528:
                                    var41++;
                                    var35 = -502550186;
                                    var35 = dc.bk(var35, 119419385);
                              }
                           }
                        case 647731423:
                           Set var37 = Set.copyOf(var7);
                           var18 = var37.iterator();
                           var35 = -750649328;
                           var35 = dc.bo(var35, 478210003);
                     }

                     label425:
                     while (true) {
                        switch (var35) {
                           case -831050609:
                              BlockPos var19 = (BlockPos)var18.next();
                              Direction[] var20 = Direction.values();
                              int var21 = var20.length;
                              int var22 = 0;
                              var35 = Math.max(
                                    (164951968 - 780963436) * 2131454711,
                                    -1986695540
                                 )
                                 + (-1878121162);

                              label422:
                              while (true) {
                                 switch (var35) {
                                    case 1874275936:
                                       gt.a();
                                       AutoTotemContract.module();
                                       var35 = ((960353311) - (-583237607))
                                             * 1717698803
                                             * (2000983995)
                                          + -1148342752;
                                       break;
                                    case 1874275937:
                                       Direction var25 = var20[var22];
                                       if (!var25.getAxis().isVertical()) {
                                          var35 = Math.max(-1492420216, -274240779) - 1899926277;
                                       } else {
                                          var35 = 2147091478;
                                          var35 = dc.br(var35, 232438043);
                                       }

                                       label419:
                                       while (true) {
                                          BlockPos var24;
                                          switch (var35) {
                                             case 2120800238:
                                                vi.d(1);
                                                gQ.var35 = 2085757031
                                                   ^ 1914860810
                                                   ^ -222071844
                                                   ^ 23302289;
                                                continue;
                                             case 2120800239:
                                                var22++;
                                                var35 = Math.max(
                                                      ((164951968) - 780963436) * (2131454711),
                                                      -1986695540
                                                   )
                                                   + -1878121162;
                                                continue label422;
                                             case 2120800240:
                                             default:
                                                if (!C.a.world.getBlockState(var24 = var19.offset(var25)).isReplaceable()) {
                                                   var35 = (2147091478) / (14)
                                                      + -893438920
                                                      + -1434091814;
                                                   continue;
                                                }

                                                var35 = -617351021 / 8 - (315244118);
                                          }

                                          while (true) {
                                             switch (var35) {
                                                case -392412996:
                                                   hu.e();
                                                   var35 = -1969720332;
                                                   var35 = dc.aw(var35, 226915277);
                                                   break;
                                                case -392412995:
                                                default:
                                                   List var23;
                                                   if ((var23 = nk.t(var24)).isEmpty()) {
                                                      var35 = (-426379153) * (624996051)
                                                         - -358911268;
                                                   } else {
                                                      var35 = Math.max(
                                                            ((-29051042) + 439697608) / 4
                                                               + (544039357),
                                                            2035460806
                                                         )
                                                         + -1085728806;
                                                   }

                                                   while (true) {
                                                      switch (var35) {
                                                         case 949732000:
                                                            Iterator var26 = var23.iterator();
                                                            var35 = -1922842708;
                                                            var35 = dc.bt(var35, 1440451543);

                                                            label405:
                                                            while (true) {
                                                               switch (var35) {
                                                                  case -1339981131:
                                                                     ua.w(
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("1925irt4uvbc7", 32) ^ 6091315168106491271L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("7q6vgq2p1b29h", 32) ^ 4413510938977995057L),
                                                                        (boolean)((int)-2062940298L ^ true)
                                                                     );
                                                                     aA.d(
                                                                        -4,
                                                                        -2,
                                                                        0,
                                                                        0,
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("21alo8llmt9pt", 32) ^ -2268485703993219267L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("8khmgdiah3egj", 32) ^ -3882155188994065901L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("6uamjvsds8m3f", 32) ^ 3398761961440434287L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("4906t6e4n6n84", 32) ^ 8890348877848468740L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("5dbduiopspmfb", 32) ^ -1635441537342187029L),
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("8e1ajjl67n0g5", 32) ^ 5123217986168783365L),
                                                                        0,
                                                                        8,
                                                                        0,
                                                                        0,
                                                                        Double.longBitsToDouble(Long.parseUnsignedLong("2su2qgn1bumbr", 32) ^ 7960211871921822075L)
                                                                     );
                                                                  case -1339981132:
                                                                  default:
                                                                     if (!var26.hasNext()) {
                                                                        var35 = (2147091478) / (14)
                                                                           + -893438920
                                                                           + (-1434091814);
                                                                        continue label419;
                                                                     }

                                                                     var35 = -525375590
                                                                              / (8)
                                                                              * (-372338143)
                                                                           + 899437523
                                                                        ^ 1170900465;
                                                                     continue;
                                                                  case -1339981130:
                                                               }

                                                               AbstractClientPlayerEntity var27 = (AbstractClientPlayerEntity)var26.next();
                                                               if (var27 != var0) {
                                                                  var35 = -1030656114;
                                                                  var35 = dc.bu(var35, -807946209);

                                                                  while (true) {
                                                                     switch (var35) {
                                                                        case -479783021:
                                                                           if (var0 == C.a.player) {
                                                                              var35 = Math.max(
                                                                                       Math.max(-1025546883, 719086788),
                                                                                       239863144
                                                                                    )
                                                                                    / 13
                                                                                    * (-1126159525)
                                                                                 + (705893980);
                                                                           } else {
                                                                              var35 = -31246879;
                                                                              var35 = dc.bx(var35, 658617117);
                                                                           }
                                                                           break;
                                                                        case -479783020:
                                                                           var35 = -1922842708;
                                                                           var35 = dc.bB(var35, -317241055);
                                                                           continue label405;
                                                                        case -479783019:
                                                                           if (var0 == C.a.player) {
                                                                              var35 = Math.max(-1922842708, 1282958762)
                                                                                 + (1054761539)
                                                                                 + 617265863;
                                                                              continue label405;
                                                                           }

                                                                           var35 = (-955339802)
                                                                              + 1087287726
                                                                              + -611730941;
                                                                           break;
                                                                        case -479783018:
                                                                        default:
                                                                           if (var27 == C.a.player) {
                                                                              var35 = Math.max(-1355093359, -520871098)
                                                                                 + (943480104)
                                                                                 + (-902392025);
                                                                           } else {
                                                                              var35 = -955339802;
                                                                              var35 = dc.bv(var35, -471665810);
                                                                           }
                                                                           break;
                                                                        case -479783017:
                                                                           if (var5) {
                                                                              var35 = Math.max(-739739542, 1716091191)
                                                                                    / 4
                                                                                 + -908805811;
                                                                           } else {
                                                                              var35 = (2074670113) - (178922736)
                                                                                 ^ -1818634078;
                                                                           }
                                                                           break;
                                                                        case -479783016:
                                                                           fH.m(
                                                                              7,
                                                                              5,
                                                                              100
                                                                           );
                                                                           jn.v(
                                                                              Long.parseUnsignedLong("4ckht04dhpug", 32) ^ 158349362678261713L,
                                                                              Long.parseUnsignedLong("alpumqcljipm8", 32) ^ -6131696165190015294L,
                                                                              Long.parseUnsignedLong("23immmrtfc6mm", 32) ^ 2434994629929999062L,
                                                                              2L
                                                                           );
                                                                           return null;
                                                                        case -479783015:
                                                                           if (Math.abs(var27.getY() - var0.getY())
                                                                              > Double.longBitsToDouble(
                                                                                 Long.parseUnsignedLong("e9ahqp8i1l2jg", 32) ^ -2640733591635850640L
                                                                              )) {
                                                                              var35 = -1675335016;
                                                                              var35 = dc.bA(var35, -1115629265);
                                                                           } else {
                                                                              var35 = (
                                                                                       (
                                                                                             -1410538060
                                                                                                ^ 1418504555
                                                                                                ^ -1722482710
                                                                                          )
                                                                                          - 994459102
                                                                                    )
                                                                                    * 399561733
                                                                                 - (-1810022632);
                                                                           }
                                                                           break;
                                                                        case -479783014:
                                                                           if (var27 != var0) {
                                                                              var35 = Math.max(-1922842708, 1282958762)
                                                                                 + 1054761539
                                                                                 + (617265863);
                                                                              continue label405;
                                                                           }

                                                                           var35 = 2074670113;
                                                                           var35 = dc.bw(var35, -1227061942);
                                                                           break;
                                                                        case -479783013:
                                                                           Box var28 = var27.getBoundingBox();
                                                                           int var29 = (int)Math.floor(var28.minX + 0.001);
                                                                           int var30 = (int)Math.floor(
                                                                              var28.maxX
                                                                                 - Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("c5iugvefqfcee", 32) ^ -172347664672352206L
                                                                                 )
                                                                           );
                                                                           int var31 = (int)Math.floor(
                                                                              var28.minZ
                                                                                 + Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("7h3114p3kagcn", 32) ^ 5178087800921450603L
                                                                                 )
                                                                           );
                                                                           int var32 = (int)Math.floor(
                                                                              var28.maxZ
                                                                                 - Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("nfrtf60bgnet", 32) ^ 3814301718985438241L
                                                                                 )
                                                                           );
                                                                           int var33 = var29;
                                                                           var35 = Math.max(-452585688, 1772148665)
                                                                                 * -505681867
                                                                                 / 13
                                                                              ^ -1438292326;

                                                                           label396:
                                                                           while (true) {
                                                                              switch (var35) {
                                                                                 case 1372479704:
                                                                                    int var34 = var31;
                                                                                    var35 = -432837158;
                                                                                    var35 = dc.ay(var35, 565049827);

                                                                                    while (true) {
                                                                                       switch (var35) {
                                                                                          case 88060733:
                                                                                             throw null;
                                                                                          case 88060734:
                                                                                             var33++;
                                                                                             var35 = Math.max(
                                                                                                      -452585688,
                                                                                                      1772148665
                                                                                                   )
                                                                                                   * (-505681867)
                                                                                                   / (13)
                                                                                                ^ -1438292326;
                                                                                             continue label396;
                                                                                          case 88060735:
                                                                                          default:
                                                                                             if (var34 <= var32) {
                                                                                                var35 = -626584616;
                                                                                                var35 = dc.aA(var35, 1381143825);
                                                                                             } else {
                                                                                                var35 = -964104250;
                                                                                                var35 = dc.az(var35, -2084169231);
                                                                                             }
                                                                                             break;
                                                                                          case 88060736:
                                                                                             var7.add(new BlockPos(var33, var10, var34));
                                                                                             var34++;
                                                                                             var35 = Math.max(
                                                                                                   Math.max(
                                                                                                         -432837158,
                                                                                                         1851622589
                                                                                                      )
                                                                                                      + 390371442,
                                                                                                   2111384791
                                                                                                )
                                                                                                - 2023324056;
                                                                                       }
                                                                                    }
                                                                                 case 1372479705:
                                                                                    t.p(
                                                                                       -1,
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("2blosev17cvbr", 32) ^ 2726679400085355899L
                                                                                       ),
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("9g76prdlpsf1t", 32) ^ -6346458238445274051L
                                                                                       ),
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("9uift0ejg0om", 32) ^ 358686978670592790L
                                                                                       ),
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("3jq7g7tpngt21", 32) ^ -8784006917875272639L
                                                                                       ),
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("26cs98d0lha10", 32) ^ 7163689079238338592L
                                                                                       ),
                                                                                       Double.longBitsToDouble(
                                                                                          Long.parseUnsignedLong("118lncg0149j6", 32) ^ 5802526810039264870L
                                                                                       ),
                                                                                       (boolean)(0),
                                                                                       -5
                                                                                    );
                                                                                    var35 = -408043926
                                                                                       + -782747211
                                                                                       + 1936123462;
                                                                                    break;
                                                                                 case 1372479706:
                                                                                    var35 = -1922842708;
                                                                                    var35 = dc.aB(var35, 1988164229);
                                                                                    continue label405;
                                                                                 case 1372479707:
                                                                                 default:
                                                                                    if (var33 <= var30) {
                                                                                       var35 = -705775866;
                                                                                       var35 = dc.ax(var35, -76821562);
                                                                                    } else {
                                                                                       var35 = Math.max(
                                                                                                -1895719522, -1795561198
                                                                                             )
                                                                                             * (-1388544431)
                                                                                          + 1674364456;
                                                                                    }
                                                                              }
                                                                           }
                                                                        case -479783012:
                                                                           if (!Friends.get().isFriend(var27)) {
                                                                              var35 = -1922842708;
                                                                              var35 = dc.by(var35, -123569744);
                                                                              continue label405;
                                                                           }

                                                                           var35 = -31246879;
                                                                           var35 = dc.bz(var35, 465622251);
                                                                     }
                                                                  }
                                                               } else {
                                                                  var35 = Math.max(-1922842708, 1282958762)
                                                                     + (1054761539)
                                                                     + 617265863;
                                                               }
                                                            }
                                                         case 949732001:
                                                         default:
                                                            var35 = 2147091478;
                                                            var35 = dc.bs(var35, 404196478);
                                                            continue label419;
                                                         case 949732002:
                                                            ua.g(Double.longBitsToDouble(Long.parseUnsignedLong("9peou96022qfu", 32) ^ 2547663315239266814L));
                                                            bB.r(
                                                               2,
                                                               -1,
                                                               (boolean)(1),
                                                               Float.intBitsToFloat(1073741824),
                                                               -1
                                                            );
                                                            var35 = 1335222310 + 2110761885;
                                                      }
                                                   }
                                             }
                                          }
                                       }
                                    case 1874275938:
                                    default:
                                       if (var22 < var21) {
                                          var35 = (Math.max(153789727, 449019720) + -530770404)
                                                * (752697963)
                                             - 348064363;
                                       } else {
                                          var35 = -950997773;
                                          var35 = dc.bq(var35, -569375884);
                                       }
                                       break;
                                    case 1874275939:
                                       var35 = 1347842833 / (12)
                                          ^ -926485892;
                                       continue label425;
                                 }
                              }
                           case -831050608:
                           default:
                              if (!var18.hasNext()) {
                                 var35 = -1838498988;
                                 var35 = dc.bp(var35, 601330354);
                                 break label425;
                              }

                              var35 = Math.max(
                                    Math.max(-881311051, 159458075) / 2,
                                    -1483903831
                                 )
                                 - (705727719)
                                 + -205051927;
                              break;
                           case -831050607:
                              throw null;
                        }
                     }
                  }

                  label462: {
                     Iterator var38;
                     switch (var35) {
                        case 595836119:
                           break label462;
                        case 595836120:
                        default:
                           var38 = var7.iterator();
                           var35 = Math.max((-1165528634) + (-720728477), -1287804424) / 8
                              - (347109754);
                     }

                     label324:
                     while (true) {
                        switch (var35) {
                           case -508085309:
                              break label324;
                           case -508085308:
                              var17 = var10;
                              var6.removeIf(
                                 var2x -> (boolean)(var2x.getY() == var17 && var0.getBoundingBox().intersects(new Box(var2x))
                                    ? 1
                                    : 0)
                              );
                              return var6;
                           case -508085307:
                           default:
                              if (var38.hasNext()) {
                                 var35 = -2018412304;
                                 var35 = dc.aD(var35, 1803780261);
                              } else {
                                 var35 = -1854713155;
                                 var35 = dc.aC(var35, 37091706);
                              }
                              continue;
                           case -508085306:
                        }

                        BlockPos var42 = (BlockPos)var38.next();
                        if (var3) {
                           var35 = ((1822804339) + (1452878764) ^ -1597098567)
                              - (-1740815488)
                              - 1317091521;
                        } else {
                           var35 = 1935805268;
                           var35 = dc.aE(var35, 880105510);
                        }

                        while (true) {
                           switch (var35) {
                              case 2100446310:
                                 Direction[] var43 = Direction.values();
                                 int var44 = var43.length;
                                 int var45 = 0;
                                 var35 = 819845312;
                                 var35 = dc.aH(var35, 121509280);

                                 label322:
                                 while (true) {
                                    Direction var46;
                                    switch (var35) {
                                       case -948659545:
                                          py.m(0);
                                          ct.s(2, 1000, 1);
                                          var35 = -48595918;
                                          var35 = dc.aU(var35, 270518484);
                                          continue;
                                       case -948659544:
                                          var46 = var43[var45];
                                          if (var46.getAxis().isHorizontal()) {
                                             var35 = -87628468;
                                             var35 = dc.aJ(var35, 526133345);
                                          } else {
                                             var35 = (
                                                   Math.max(882034340, 1550825509) ^ -136737937
                                                )
                                                + -2090027049;
                                          }
                                          break;
                                       case -948659543:
                                       default:
                                          if (var45 < var44) {
                                             var35 = -1537430010;
                                             var35 = dc.aI(var35, -1410618507);
                                          } else {
                                             var35 = -2064277398 * (-538740391) ^ 557859952;
                                          }
                                          continue;
                                       case -948659542:
                                          var35 = -1165528634;
                                          var35 = dc.aS(var35, -1196673868);
                                          continue label324;
                                    }

                                    label320:
                                    while (true) {
                                       BlockPos var47;
                                       switch (var35) {
                                          case 790817569:
                                             var45++;
                                             var35 = 819845312;
                                             var35 = dc.aR(var35, -1948024715);
                                             continue label322;
                                          case 790817570:
                                             dz.a();
                                             ct.v(
                                                1000,
                                                8,
                                                14,
                                                -1,
                                                -7,
                                                5,
                                                1,
                                                2,
                                                -1,
                                                2
                                             );
                                          case 790817571:
                                          default:
                                             if (var7.contains(var47 = var42.offset(var46))) {
                                                var35 = -1322189986
                                                   - (-633657886)
                                                   - 1345084588
                                                   - (-103847148);
                                             } else {
                                                var35 = Math.max(
                                                      Math.max(1221031860 ^ -539061451, 1150893168) + 426320735,
                                                      350837518
                                                   )
                                                   ^ -755477902;
                                             }
                                       }

                                       while (true) {
                                          switch (var35) {
                                             case -1929769543:
                                                if (C.a.world == null) {
                                                   var35 = 882034340;
                                                   var35 = dc.aN(var35, -1881020042);
                                                   continue label320;
                                                }

                                                var35 = -326161347;
                                                var35 = dc.aO(var35, -868953057);
                                                break;
                                             case -1929769542:
                                                var6.add(var47.down());
                                                var35 = (Math.max(882034340, 1550825509) ^ -136737937)
                                                   + (-2090027049);
                                                continue label320;
                                             case -1929769541:
                                                var35 = (
                                                      Math.max(882034340, 1550825509) ^ -136737937
                                                   )
                                                   + (-2090027049);
                                                continue label320;
                                             case -1929769540:
                                             default:
                                                var35 = 882034340;
                                                var35 = dc.aK(var35, 1727914288);
                                                continue label320;
                                             case -1929769539:
                                                var6.add(var47);
                                                if (!var3) {
                                                   var35 = 882034340;
                                                   var35 = dc.aL(var35, -614954575);
                                                   continue label320;
                                                }

                                                var35 = 558851701;
                                                var35 = dc.aM(var35, -652715491);
                                                break;
                                             case -1929769538:
                                                if (!C.a.world.getBlockState(var47).isReplaceable()) {
                                                   var35 = -1088010135;
                                                   var35 = dc.aQ(var35, -18979512);
                                                } else {
                                                   var35 = 1146776002;
                                                   var35 = dc.aP(var35, -850124185);
                                                }
                                                break;
                                             case -1929769537:
                                                throw null;
                                          }
                                       }
                                    }
                                 }
                              case 2100446311:
                                 var6.add(var42.down());
                                 var35 = 1935805268;
                                 var35 = dc.aG(var35, 945229883);
                                 break;
                              case 2100446312:
                                 aA.f(
                                    0,
                                    10,
                                    100,
                                    15,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8aqtijfmqlejn", 32) ^ -4228965142300542345L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7eccb29fkmc3a", 32) ^ -3976244084967002006L)
                                 );
                                 nq.e(
                                    1,
                                    1,
                                    -1,
                                    0,
                                    100,
                                    2
                                 );
                              case 2100446309:
                              default:
                                 if (var4) {
                                    var35 = Math.max(
                                          (-523019381 - 1532693185 + 1266298506) * -1773932555,
                                          1776990708
                                       )
                                       + 323455603;
                                 } else {
                                    var35 = 1935805268;
                                    var35 = dc.aF(var35, -915583525);
                                 }
                           }
                        }
                     }
                  }

                  df.d(
                     (boolean)(0),
                     (boolean)((int)-1167851574L ^ true),
                     (boolean)((int)-1126092874L ^ true),
                     12
                  );
                  return null;
               }
         }
      }
   }

   public static List<BlockPos> f(PlayerEntity var0, BlockPos var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      return g(var0, var1, var2, var3, var4, var5, var6, (boolean)((int)379682374L ^ true), var7);
   }

   public static List<BlockPos> g(
      PlayerEntity var0, BlockPos var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8
   ) {
      int var11 = (-1836270554 * (-796212989) ^ -51254324) * (-1154111089)
         - 2095598678
         + -1965845156;

      while (true) {
         Set var9;
         switch (var11) {
            case 1029210148:
               if (!var0.isOnGround()) {
                  var11 = -654487923;
                  var11 = dc.bD(var11, 1076994665);
               } else {
                  var11 = (589791488 - 14130620) / (2) ^ 746549636;
               }
               continue;
            case 1029210149:
               var9 = new HashSet();
               var9.add(var1);
               var11 = -599632897;
               var11 = dc.bE(var11, 2073397737);
               break;
            case 1029210150:
               var9 = k(var0);
               var11 = Math.max(-599632897 / (12), -615014925)
                     + (-1799504445)
                  ^ 718045582;
               break;
            case 1029210151:
               return qY.ab(6);
            case 1029210152:
            default:
               if (var1 != null) {
                  var11 = (-2065326478) * 1935899797 + 575746272 - -210558698;
               } else {
                  var11 = 589791488;
                  var11 = dc.bC(var11, 844679941);
               }
               continue;
         }

         while (true) {
            switch (var11) {
               case -1156594356:
                  return i(var9, var2, var3, var4, var5, var6, var7, var8);
               case -1156594355:
               default:
                  if (Y.a()) {
                     var11 = 780060914;
                     var11 = dc.bF(var11, -221200672);
                  } else {
                     var11 = (-284249197 ^ -1143254664 ^ 356140503) - (-2032147984);
                  }
                  continue;
               case -1156594353:
                  ey.o(
                     0,
                     10,
                     2,
                     -7,
                     1,
                     Float.intBitsToFloat(0)
                  );
                  my.t(
                     -1,
                     Long.parseUnsignedLong("4nkr18jtonnp2", 32) ^ -5463817721836461859L,
                     Long.parseUnsignedLong("511f0tgck3hco", 32) ^ 5802290999577396632L,
                     Long.parseUnsignedLong("1bokgfbogdonh", 32) ^ 1576981677237265151L,
                     1L,
                     (boolean)((int)-719668485L ^ true)
                  );
               case -1156594354:
                  if (var9.size() <= (4096)) {
                     var11 = -364744817;
                     var11 = dc.bH(var11, 1720635005);
                  } else {
                     var11 = -284249197;
                     var11 = dc.bG(var11, 906181925);
                  }
                  continue;
               case -1156594352:
            }

            List var10 = h(var9, var2, var3, var4, var5, var6, var7, var8);
            if (var10 != null) {
               var11 = 803235459;
               var11 = dc.bJ(var11, -428981848);
               switch (var11) {
                  case 1607940049:
                  default:
                     return var10;
                  case 1607940050:
                     return qY.ab(6);
               }
            }

            var11 = -284249197;
            var11 = dc.bI(var11, -1774753528);
         }
      }
   }

   private static List<BlockPos> h(Set<BlockPos> var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      int var20 = 1777437669;
      var20 = dc.au(var20, 1806022631);
      switch (var20) {
         case 773124397:
         default:
            int var8 = var0.size();
            int[] var9 = new int[var8 * 3];
            int[] var10 = new int[var8];
            byte[] var11 = new byte[var8];
            int var12 = 0;
            Iterator var13 = var0.iterator();
            var20 = 939400779;
            var20 = dc.S(var20, 762943586);

            label165:
            while (true) {
               switch (var20) {
                  case 1514540508:
                  default:
                     if (var13.hasNext()) {
                        var20 = (43473758 * 1438791141 - (-107478460))
                              / 9
                           + (1453117383);
                     } else {
                        var20 = -592209579;
                        var20 = dc.T(var20, -923013187);
                     }
                     break;
                  case 1514540509:
                     iD.i(
                        2,
                        Double.longBitsToDouble(Long.parseUnsignedLong("718dl05dmcav9", 32) ^ 3504281002503973865L),
                        3,
                        2
                     );
                  case 1514540510:
                     BlockPos var22 = (BlockPos)var13.next();
                     var9[var12 * 3] = var22.getX();
                     var9[var12 * (3) + 1] = var22.getY();
                     var9[var12 * (3) + (2)] = var22.getZ();
                     Direction var23 = null;
                     Direction[] var16 = Direction.values();
                     int var17 = var16.length;
                     int var18 = 0;
                     var20 = -1173746867;
                     var20 = dc.U(var20, -120189178);

                     label163:
                     while (true) {
                        Direction var19;
                        switch (var20) {
                           case 951228904:
                              nX.f(5);
                              var20 = 431410641 - (1268035978);
                              continue;
                           case 951228905:
                           default:
                              if (var18 < var17) {
                                 var20 = -2010740126;
                                 var20 = dc.V(var20, -687049339);
                              } else {
                                 var20 = Math.max((1414624119) - 1185246111, 770207805)
                                    - -181021103;
                              }
                              continue;
                           case 951228906:
                              var23 = Direction.EAST;
                              var20 = (-797901042) + (-1478413574) + (-1067423771);
                              continue;
                           case 951228907:
                              var19 = var16[var18];
                              if (var19.getAxis().isHorizontal()) {
                                 var20 = Math.max(
                                       Math.max(1051143894 - (-975826437), -1765185173), 764989812
                                    )
                                    + (1517475475);
                              } else {
                                 var20 = -807730862;
                                 var20 = dc.W(var20, -1545625615);
                              }
                              break;
                           case 951228908:
                              if (var23 == null) {
                                 var20 = -2110604945;
                                 var20 = dc.ad(var20, 867387481);
                              } else {
                                 var20 = -797901042;
                                 var20 = dc.ac(var20, 200792448);
                              }
                              continue;
                           case 951228909:
                              var10[var12] = var23.ordinal();
                              int var24 = 0;
                              BlockPos var25 = var22.up(2);
                              if (var1) {
                                 var20 = 316154285 / 8 - (300653198);
                              } else {
                                 var20 = (-456736801) * (643181191)
                                       - 1323465046
                                       + (-1472010822)
                                    ^ -654616223;
                              }

                              while (true) {
                                 switch (var20) {
                                    case -261133924:
                                       if (var2) {
                                          var20 = Math.max(-2035873115, 833341754) + -1094475666;
                                       } else {
                                          var20 = -38834641;
                                          var20 = dc.al(var20, -792037262);
                                       }
                                       break;
                                    case -261133923:
                                       gT.v(
                                          10,
                                          0,
                                          1,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("47to37fbmqjtm", 32) ^ -8947804479102824522L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("2l44o360o9atl", 32) ^ 3067118581553867701L)
                                       );
                                    case -261133922:
                                       var24 = 1;
                                       var20 = -38834641;
                                       var20 = dc.aj(var20, -1076621825);
                                       break;
                                    case -261133921:
                                       if (!var7) {
                                          var20 = 2038997421;
                                          var20 = dc.ah(var20, -2111686274);
                                       } else {
                                          var20 = (
                                                   Math.max(1762096023 ^ -297248832, -1025040069)
                                                      + (567346163)
                                                )
                                                * (740375723)
                                             + 1305070564;
                                       }
                                       break;
                                    case -261133920:
                                       var24 = 2;
                                       var20 = -38834641;
                                       var20 = dc.ak(var20, 70317320);
                                       break;
                                    case -261133919:
                                       var24 = 2;
                                       var20 = (-38834641) / (6) ^ 267539626;
                                       break;
                                    case -261133918:
                                       var11[var12] = (byte)var24;
                                       var12++;
                                       var20 = Math.max(939400779 ^ -1585103956, -578606788)
                                             / 2
                                             * -574509093
                                          - -1425402034;
                                       continue label165;
                                    case -261133917:
                                       if (C.a.world != null) {
                                          var20 = 638284891;
                                          var20 = dc.ao(var20, 217368223);
                                       } else {
                                          var20 = 176410140;
                                          var20 = dc.an(var20, -1249186774);
                                       }
                                       break;
                                    case -261133916:
                                       var24 = 1;
                                       var20 = -38834641;
                                       var20 = dc.aq(var20, -1730497375);
                                       break;
                                    case -261133915:
                                       if (!C.a.world.getBlockState(var25).isReplaceable()) {
                                          var20 = Math.max(
                                                (640629324) * 1452381413 * 786758871
                                                   - (1509183196),
                                                529608627
                                             )
                                             + -803982882;
                                       } else {
                                          var20 = -808252382;
                                          var20 = dc.ag(var20, -147117357);
                                       }
                                       break;
                                    case -261133914:
                                       var24 = 1;
                                       var20 = -38834641 / 6 ^ 267539626;
                                       break;
                                    case -261133913:
                                    default:
                                       if (C.a.world != null) {
                                          var20 = -114196992;
                                          var20 = dc.af(var20, -1990450146);
                                       } else {
                                          var20 = -808252382;
                                          var20 = dc.ae(var20, -114865543);
                                       }
                                       break;
                                    case -261133912:
                                       if (!var7) {
                                          var20 = Math.max((-868893763) + 1402340932, -388551357)
                                             ^ -274420830;
                                       } else {
                                          var20 = 1604730195;
                                          var20 = dc.am(var20, -273730043);
                                       }
                                       break;
                                    case -261133911:
                                       if (nk.j(var25, var5) != null) {
                                          var20 = 1762096023;
                                          var20 = dc.ai(var20, 576635944);
                                       } else {
                                          var20 = -1095898642 - (-1742154628) - (907389906);
                                       }
                                       break;
                                    case -261133910:
                                       if (C.a.world.getBlockState(var25).isReplaceable()) {
                                          var20 = (
                                                Math.max(176410140 ^ 1769734182, -1040250242)
                                                      + (-1489381652)
                                                   ^ -1069814783
                                             )
                                             - -627908730;
                                       } else {
                                          var20 = 1604730195;
                                          var20 = dc.ap(var20, -1392578727);
                                       }
                                 }
                              }
                        }

                        while (true) {
                           switch (var20) {
                              case -750521495:
                                 if (nk.j(var22.offset(var19).up(), var5) == null) {
                                    var20 = (1180117296) * -594715297 + (528824992);
                                 } else {
                                    var20 = 1268401667;
                                    var20 = dc.aa(var20, -1472579954);
                                 }
                                 break;
                              case -750521494:
                                 var23 = var19;
                                 var20 = 1372841562;
                                 var20 = dc.Z(var20, 2049074381);
                                 break;
                              case -750521493:
                                 var23 = var19;
                                 var20 = Math.max(1414624119 - (1185246111), 770207805)
                                    - (-181021103);
                                 continue label163;
                              case -750521492:
                                 return null;
                              case -750521491:
                                 var20 = (-807730862) + (1441454090) + (-1384244717);
                                 break;
                              case -750521490:
                              default:
                                 if (var0.contains(var22.offset(var19))) {
                                    var20 = -701075843;
                                    var20 = dc.X(var20, -723383786);
                                 } else {
                                    var20 = (Math.max(-1345912815, -1835933097) ^ -1986774258)
                                       + (41729525)
                                       - 1435239843;
                                 }
                                 break;
                              case -750521489:
                                 var18++;
                                 var20 = (-1173746867 ^ 1348269180 ^ 2023580649)
                                    - (1511588591);
                                 continue label163;
                              case -750521488:
                                 var20 = -807730862;
                                 var20 = dc.ab(var20, 670349948);
                                 break;
                              case -750521487:
                                 if (var23 == null) {
                                    var20 = 1785809041;
                                    var20 = dc.Y(var20, -535377890);
                                 } else {
                                    var20 = (1372841562 - -542067991) / 16 + -870203342;
                                 }
                           }
                        }
                     }
                  case 1514540511:
                     int[] var21 = Y.o(var9, var10, var11, var1, var2, var3, var4, var6);
                     if (var21 == null) {
                        var20 = -391878754;
                        var20 = dc.ar(var20, -385921856);
                     } else {
                        var20 = -218294134 + (-602599773) + (-1698537629);
                     }

                     while (true) {
                        switch (var20) {
                           case 1775535760:
                              ArrayList var14 = new ArrayList(var21.length / 3);
                              int var15 = 0;
                              var20 = -1460842767;
                              var20 = dc.as(var20, -1589110170);

                              while (true) {
                                 switch (var20) {
                                    case -1697297611:
                                    default:
                                       if (var15 < var21.length) {
                                          var20 = 2135041934 - (100702315)
                                             ^ -476789740;
                                       } else {
                                          var20 = -1378518935;
                                          var20 = dc.at(var20, -2137569909);
                                       }
                                       break;
                                    case -1697297610:
                                       throw null;
                                    case -1697297609:
                                       var14.add(
                                          new BlockPos(var21[var15], var21[var15 + 1], var21[var15 + 2])
                                       );
                                       var15 += 3;
                                       var20 = Math.max(-1460842767, 1169302629) / (6)
                                          + (-1892181382);
                                       break;
                                    case -1697297608:
                                       return var14;
                                 }
                              }
                           case 1775535761:
                              jV.m(
                                 1,
                                 (boolean)((int)901545037L ^ true),
                                 3,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("588joe5p9kh7u", 32) ^ 6062540477043459326L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("26itl8th4rqpu", 32) ^ -7152924264951321794L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("hf3fm4q7pnvp", 32) ^ 5241186873232908281L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7jejqdjer4rhn", 32) ^ 8771457832251977271L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6te54bcsiq407", 32) ^ 5861615626730934279L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("fnanos7g7tblf", 32) ^ -312163575131099473L),
                                 (boolean)(1),
                                 -5,
                                 1,
                                 15,
                                 -8
                              );
                              var20 = Math.max(-1233379528, 2074510792) / 14
                                 ^ -509405984;
                              break;
                           case 1775535762:
                           default:
                              return null;
                        }
                     }
               }
            }
         case 773124398:
            ai.c(
               255,
               (boolean)(1),
               15,
               1,
               0,
               -1,
               10
            );
            ua.c(Long.parseUnsignedLong("9v5s5237q48kd", 32) ^ -6946937592946220371L, Long.parseUnsignedLong("2mipv1t28tevb", 32) ^ 3119656501691464683L);
            return null;
      }
   }

   private static List<BlockPos> i(Set<BlockPos> var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      int var17 = Math.max(((899429281) - (1557308850)) / (16), 76035621)
            / (8)
         - 1558359585;
      switch (var17) {
         case -1548855133:
         default:
            LinkedHashSet var8 = new LinkedHashSet();
            Iterator var9 = var0.iterator();
            var17 = Math.max(-1610180226, 1755388991) * -1337931783
               ^ 1670963633
               ^ 518467773;

            label206:
            while (true) {
               switch (var17) {
                  case 471245641:
                     BlockPos var10 = (BlockPos)var9.next();
                     Direction var12 = null;
                     Direction[] var13 = Direction.values();
                     int var14 = var13.length;
                     int var15 = 0;
                     var17 = 1409285980;
                     var17 = dc.k(var17, 56062284);

                     BlockPos var11;
                     label203:
                     while (true) {
                        Direction var16;
                        switch (var17) {
                           case -368748659:
                              if (var1) {
                                 var17 = 1422783871;
                                 var17 = dc.G(var17, -183804773);
                              } else {
                                 var17 = 845455148;
                                 var17 = dc.F(var17, -1058568157);
                              }
                              continue;
                           case -368748658:
                              var13 = Direction.values();
                              var14 = var13.length;
                              var15 = 0;
                              var17 = 910887227;
                              var17 = dc.z(var17, -379801111);
                              continue;
                           case -368748657:
                              if (var15 < var14) {
                                 var17 = (
                                          Math.max(Math.max(1610766802, 601383957), 485700993)
                                             + -1217981153
                                       )
                                       * 726306573
                                    - -1208489556;
                              } else {
                                 var17 = -1809471010;
                                 var17 = dc.M(var17, 1307673443);
                              }
                              continue;
                           case -368748656:
                              var11 = var10.up(2);
                              if (C.a.world != null) {
                                 var17 = 2022780546;
                                 var17 = dc.I(var17, 237383566);
                              } else {
                                 var17 = -1053649313;
                                 var17 = dc.H(var17, 2003669524);
                              }
                              break label203;
                           case -368748655:
                              var16 = var13[var15];
                              if (var16.getAxis().isHorizontal()) {
                                 var17 = -1202688408;
                                 var17 = dc.N(var17, -17176460);
                              } else {
                                 var17 = -481686667 ^ 1342471501 ^ -1820233315;
                              }
                              break;
                           case -368748654:
                              if (var3) {
                                 var17 = (1337122016 - 85681718 - 952784799) / 12
                                    - 393636603;
                              } else {
                                 var17 = (
                                       869536155 + 911071013 - (1430327970)
                                          ^ 741321680
                                    )
                                    - 1321870900;
                              }
                              continue;
                           case -368748653:
                              var11 = var10.up(2);
                              if (!var2) {
                                 var17 = 2061120149 - -1295471616 + (-1685472615);
                              } else {
                                 var17 = (-1104798335) - (-929159091) ^ -1776503778;
                              }
                              break label203;
                           case -368748652:
                              var16 = var13[var15];
                              if (var16.getAxis().isHorizontal()) {
                                 var17 = 1873350504;
                                 var17 = dc.o(var17, -141130873);
                              } else {
                                 var17 = 1328492694;
                                 var17 = dc.n(var17, 256066382);
                              }
                              break;
                           case -368748651:
                              dS.g(Double.longBitsToDouble(Long.parseUnsignedLong("dhfecr9vbopik", 32) ^ -7440565770544978348L));
                           case -368748645:
                              j(var8, var0, var10, new Vec3i(1, 2, 0));
                              j(var8, var0, var10, new Vec3i(-1, 2, 0));
                              j(var8, var0, var10, new Vec3i(0, 2, 1));
                              j(var8, var0, var10, new Vec3i(0, 2, -1));
                              var17 = (
                                    869536155 + (911071013) - 1430327970
                                       ^ 741321680
                                 )
                                 - (1321870900);
                              continue;
                           case -368748650:
                              var8.add(var10.up(3));
                              var17 = (Math.max(484237953, -1300989619) ^ 1872865773)
                                 - (-1988627507);
                              continue;
                           case -368748649:
                           default:
                              if (var15 < var14) {
                                 var17 = -596213895;
                                 var17 = dc.m(var17, 328652395);
                              } else {
                                 var17 = -1469701478;
                                 var17 = dc.l(var17, -1116373442);
                              }
                              continue;
                           case -368748648:
                              var16 = var13[var15];
                              if (var16.getAxis().isHorizontal()) {
                                 var17 = Math.max(
                                       Math.max((-881425152) + (-1230370620) - 1559905865, -922686782),
                                       1953295082
                                    )
                                    ^ 1420029262;
                              } else {
                                 var17 = -1619277232;
                                 var17 = dc.C(var17, 1240288074);
                              }
                              break;
                           case -368748647:
                              var13 = Direction.values();
                              var14 = var13.length;
                              var15 = 0;
                              var17 = -106638325;
                              var17 = dc.L(var17, 850953193);
                              continue;
                           case -368748646:
                              if (var4) {
                                 var17 = -906922348;
                                 var17 = dc.x(var17, -2958793);
                              } else {
                                 var17 = 484237953;
                                 var17 = dc.w(var17, 464106302);
                              }
                              continue;
                           case -368748644:
                              var12 = Direction.EAST;
                              var17 = 757995637 - -2050680454 - (-1117542551);
                              continue;
                           case -368748643:
                              if (var15 < var14) {
                                 var17 = -855521128;
                                 var17 = dc.B(var17, 457035819);
                              } else {
                                 var17 = -1115357035;
                                 var17 = dc.A(var17, -1932479335);
                              }
                              continue;
                           case -368748642:
                              if (var12 == null) {
                                 var17 = 2090044537;
                                 var17 = dc.v(var17, -1631897019);
                              } else {
                                 var17 = 757995637;
                                 var17 = dc.u(var17, -2089187691);
                              }
                              continue;
                           case -368748641:
                              if (var6) {
                                 var17 = 238340053 + 1007560426 + (-1614649137);
                              } else {
                                 var17 = -1115357035;
                                 var17 = dc.y(var17, -1470525371);
                              }
                              continue;
                        }

                        while (true) {
                           switch (var17) {
                              case 550438820:
                                 if (var0.contains(var10.offset(var16))) {
                                    var17 = (
                                          Math.max(-160291947, 2114972118)
                                                + -31284198
                                                + (-597751840)
                                             ^ -339802371
                                       )
                                       + (1839232125);
                                 } else {
                                    var17 = -164375143 - -1304605354 + (-589791376);
                                 }
                                 break;
                              case 550438821:
                                 var15++;
                                 var17 = (
                                       -106638325
                                             + (420325841)
                                             + (-1598632226)
                                             + -1233872219
                                          ^ -1435634864
                                    )
                                    - -643122048;
                                 continue label203;
                              case 550438822:
                              default:
                                 if (var0.contains(var10.offset(var16))) {
                                    var17 = 406400991;
                                    var17 = dc.p(var17, -1410966826);
                                 } else {
                                    var17 = (
                                             (-353829864) - (806138844) - -639313075
                                                ^ -1231932533
                                          )
                                          / 5
                                       - (-260542006);
                                 }
                                 break;
                              case 550438823:
                                 var12 = var16;
                                 var17 = Math.max(
                                       Math.max(
                                          Math.max(-1469701478 - -739496910, -1786644145), -253396085
                                       ),
                                       -1681653237
                                    )
                                    - 115352557;
                                 continue label203;
                              case 550438824:
                                 if (nk.j(var10.offset(var16).up(), var5) == null) {
                                    var17 = -174297718;
                                    var17 = dc.s(var17, -1141453031);
                                 } else {
                                    var17 = 2094767377;
                                    var17 = dc.r(var17, -1122217262);
                                 }
                                 break;
                              case 550438825:
                                 if (var0.contains(var10.offset(var16))) {
                                    var17 = -1715578707;
                                    var17 = dc.O(var17, 557691625);
                                 } else {
                                    var17 = 1158137796 ^ -116949036 ^ -1664106564;
                                 }
                                 break;
                              case 550438826:
                                 var17 = -1619277232;
                                 var17 = dc.D(var17, 907825924);
                                 break;
                              case 550438827:
                                 var12 = var16;
                                 var17 = 1385755634 + (723008069) + 1392923132 ^ -260536421;
                                 break;
                              case 550438828:
                                 var8.add(var10.offset(var16).up());
                                 var17 = -481686667;
                                 var17 = dc.P(var17, -9847893);
                                 break;
                              case 550438829:
                                 var17 = -481686667 ^ 1342471501 ^ -1820233315;
                                 break;
                              case 550438830:
                                 var17 = (1328492694)
                                    + -1084347335
                                    - (359464249)
                                    - (-665757724);
                                 break;
                              case 550438831:
                                 var17 = 1328492694
                                    + (-1084347335)
                                    - (359464249)
                                    - (-665757724);
                                 break;
                              case 550438832:
                                 if (var12 == null) {
                                    var17 = -1368958354;
                                    var17 = dc.q(var17, -1007730035);
                                 } else {
                                    var17 = 1385755634 + 723008069 + (1392923132) ^ -260536421;
                                 }
                                 break;
                              case 550438833:
                                 throw null;
                              case 550438834:
                                 var15++;
                                 var17 = 1409285980;
                                 var17 = dc.t(var17, 1768344749);
                                 continue label203;
                              case 550438835:
                                 var8.add(var10.offset(var16));
                                 var17 = -1619277232;
                                 var17 = dc.E(var17, -1791859325);
                                 break;
                              case 550438836:
                                 var15++;
                                 var17 = 910887227 / (15) / (2)
                                    + (-399111550);
                                 continue label203;
                           }
                        }
                     }

                     while (true) {
                        switch (var17) {
                           case 1671119140:
                              var8.add(var11);
                              var17 = Math.max(-1610180226, 1755388991) * -1337931783
                                 ^ 1670963633
                                 ^ 518467773;
                              continue label206;
                           case 1671119141:
                              var8.add(var10.offset(var12).up());
                              var8.add(var10.offset(var12).up(2));
                              var8.add(var11);
                              var17 = Math.max(-1610180226, 1755388991) * (-1337931783)
                                 ^ 1670963633
                                 ^ 518467773;
                              continue label206;
                           case 1671119142:
                              if (nk.j(var11, var5) != null) {
                                 var17 = -312580733;
                                 var17 = dc.K(var17, 450510910);
                              } else {
                                 var17 = (
                                          -323507711 - (-2124338871)
                                             ^ -1325991998
                                       )
                                       / 11
                                    ^ -1624621537;
                              }
                              break;
                           case 1671119143:
                              if (C.a.world != null) {
                                 var17 = -1479862217;
                                 var17 = dc.R(var17, 1234395588);
                              } else {
                                 var17 = Math.max(-1828998379 - (-50418415), 1773814724) + (-102695573);
                              }
                              break;
                           case 1671119144:
                              var8.add(var11);
                              var17 = -1610180226;
                              var17 = dc.j(var17, 1789589170);
                              continue label206;
                           case 1671119145:
                           default:
                              if (!C.a.world.getBlockState(var11).isReplaceable()) {
                                 var17 = -284309432 * (-1040188543) - -1346496700 ^ 1926310959;
                              } else {
                                 var17 = -1053649313;
                                 var17 = dc.J(var17, 1514988818);
                              }
                              break;
                           case 1671119146:
                              if (!var7) {
                                 var17 = 924485139 + (-1006785226) - (-1753419230);
                              } else {
                                 var17 = 905732682;
                                 var17 = dc.Q(var17, -553947527);
                              }
                              break;
                           case 1671119147:
                              var8.add(var11);
                              var17 = Math.max(-1610180226, 1755388991) * (-1337931783)
                                 ^ 1670963633
                                 ^ 518467773;
                              continue label206;
                           case 1671119148:
                              throw null;
                           case 1671119149:
                              if (C.a.world.getBlockState(var11).isReplaceable()) {
                                 var17 = Math.max((-1828998379) - -50418415, 1773814724)
                                    + -102695573;
                              } else {
                                 var17 = 905732682;
                                 var17 = dc.h(var17, -1294362917);
                              }
                              break;
                           case 1671119150:
                              var17 = Math.max(-1610180226, 1755388991) * -1337931783
                                 ^ 1670963633
                                 ^ 518467773;
                              continue label206;
                           case 1671119151:
                              var8.add(var10.offset(var12).up(2));
                              var17 = 905732682;
                              var17 = dc.i(var17, -1006666513);
                              break;
                           case 1671119152:
                              if (!var7) {
                                 var17 = ((1568241587) - 1427889877 ^ 1102812266)
                                       / (3)
                                       * -1571573349
                                    - -488715474;
                              } else {
                                 var17 = ((-312580733) - -1176226659) / (8)
                                    + 1563163400;
                              }
                        }
                     }
                  case 471245642:
                     return new ArrayList<>(var8);
                  case 471245643:
                  default:
                     if (var9.hasNext()) {
                        var17 = 685737238;
                        var17 = dc.g(var17, -427822738);
                     } else {
                        var17 = -1373003076;
                        var17 = dc.f(var17, -619162214);
                     }
                     break;
                  case 471245644:
                     throw null;
               }
            }
         case -1548855132:
            dP.v(
               -5,
               -8,
               16,
               Double.longBitsToDouble(Long.parseUnsignedLong("anngaf70c2ij8", 32) ^ -7769260789126313368L)
            );
            tS.n();
            return pt.a();
      }
   }

   private static void j(Set<BlockPos> var0, Set<BlockPos> var1, BlockPos var2, Vec3i var3) {
      int var5 = (729729108 / (8) - (-317904909)) / 8
         - (-671379697);

      while (true) {
         switch (var5) {
            case 722519823:
               ny.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5h9qjjjc1u81h", 32) ^ 1776480511126872113L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4087hn02q6hgo", 32) ^ 4620958990352991768L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("70m88q8eugu3", 32) ^ 252984734491034563L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5on3ehr7kpu8i", 32) ^ 7186740665018808594L)
               );
               var5 = (
                        Math.max(794634702, 761399726)
                           + 810701921
                           + (-1172593473)
                     )
                     * 1353237893
                  ^ -1391998620;
               break;
            case 722519824:
               if (var3.getZ() != 0) {
                  var5 = 977059691;
                  var5 = dc.d(var5, -2084747770);
               } else {
                  var5 = 547757811;
                  var5 = dc.c(var5, 295328091);
               }
               break;
            case 722519825:
               if (var1.contains(var2.add(var3.getX(), 0, var3.getZ()))) {
                  var5 = (1833415503) + (1854528287) - (1489569996);
                  switch (var5) {
                     case -2096593503:
                        lO.h(-5, 1, 2);
                     case -2096593502:
                     default:
                        return;
                  }
               }

               var5 = 547757811;
               var5 = dc.e(var5, 132050254);
               break;
            case 722519826:
               var0.add(var2.add(var3));
               return;
            case 722519827:
            default:
               if (var3.getX() == 0) {
                  var5 = 1289058326;
                  var5 = dc.b(var5, 390983622);
               } else {
                  var5 = 977059691;
                  var5 = dc.a(var5, -215091493);
               }
         }
      }
   }

   private static Set<BlockPos> k(PlayerEntity var0) {
      label159: {
         int var12 = -1802374138 * 513613577 / (10) / (6)
            + (280525841);
         BlockPos var1;
         Box var2;
         switch (var12) {
            case 298801980:
            default:
               var1 = ec.a(var0);
               var2 = var0.getBoundingBox();
               if (Y.a()) {
                  var12 = -1079978853;
                  var12 = dc.bL(var12, -218447608);
               } else {
                  var12 = (
                        -404253487 * -911264165 - 443944634
                           ^ 1466801329
                     )
                     - 396336228;
               }
               break;
            case 298801981:
               break label159;
         }

         label154:
         while (true) {
            switch (var12) {
               case 1037292732:
                  HashSet var13 = new HashSet();
                  var13.add(var1);
                  Direction[] var14 = Direction.values();
                  int var15 = var14.length;
                  int var6 = 0;
                  var12 = -1051835666;
                  var12 = dc.bP(var12, -1661850260);

                  label147:
                  while (true) {
                     switch (var12) {
                        case -1329751229:
                           break label154;
                        case -1329751228:
                        default:
                           if (var6 < var15) {
                              var12 = 127926963;
                              var12 = dc.bQ(var12, -1102354517);
                           } else {
                              var12 = Math.max(-779294116, 571695352) * 1901396569
                                 + 115799309;
                           }
                           continue;
                        case -1329751227:
                           return var13;
                        case -1329751226:
                     }

                     Direction var7 = var14[var6];
                     if (var7.getAxis().isVertical()) {
                        var12 = Math.max(65919586 * (-1393183915), 197277609) ^ 194391604;
                     } else {
                        var12 = Math.max(
                              1552008066 + 1752647065 + (1064675274), -1765565334
                           )
                           ^ 2056164954;
                     }

                     label145:
                     while (true) {
                        Box var8;
                        BlockPos var9;
                        switch (var12) {
                           case 2128619196:
                              FreecamBridge.pickCrosshair(Float.intBitsToFloat(1056964608));
                              var12 = (171118013) * (1039037317)
                                 - (1320484408)
                                 - 450519778;
                              continue;
                           case 2128619197:
                              var6++;
                              var12 = -1051835666;
                              var12 = dc.bY(var12, -1517082789);
                              continue label147;
                           case 2128619198:
                           default:
                              var12 = (
                                    1728242979 * (581463473)
                                       ^ 607940110
                                       ^ -1624789691
                                 )
                                 - (1135833275);
                              continue;
                           case 2128619199:
                              var8 = var0.getBoundingBox();
                              var9 = var1.offset(var7);
                              if (!(var8.minX < var9.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("9a0phd01ddqcv", 32) ^ -6128500345127114337L))) {
                                 var12 = (
                                       1728242979 * (581463473)
                                          ^ 607940110
                                          ^ -1624789691
                                    )
                                    - (1135833275);
                                 continue;
                              }

                              var12 = Math.max(-1245708404, -1331036499)
                                 - -1818023004
                                 + (1101173305);
                        }

                        while (true) {
                           switch (var12) {
                              case 1673487904:
                                 var12 = (
                                       1728242979 * 581463473
                                          ^ 607940110
                                          ^ -1624789691
                                    )
                                    - 1135833275;
                                 continue label145;
                              case 1673487905:
                              default:
                                 if (!(var8.maxX > var9.getX())) {
                                    var12 = (
                                          1728242979 * (581463473)
                                             ^ 607940110
                                             ^ -1624789691
                                       )
                                       - 1135833275;
                                    continue label145;
                                 }

                                 var12 = (1307272385) - 1843913489 - 2084838283;
                                 break;
                              case 1673487906:
                                 int var10 = (int)Math.floor(var8.minX);
                                 var12 = 1399005463;
                                 var12 = dc.bT(var12, 819767173);

                                 while (true) {
                                    switch (var12) {
                                       case 626741010:
                                       default:
                                          if (!(var10 < Math.ceil(var8.maxX))) {
                                             var12 = (
                                                   1728242979 * (581463473)
                                                      ^ 607940110
                                                      ^ -1624789691
                                                )
                                                - (1135833275);
                                             continue label145;
                                          }

                                          var12 = 1167519181;
                                          var12 = dc.bU(var12, -1472940168);
                                          continue;
                                       case 626741011:
                                          InvUtils.move();
                                          tj.l(
                                             1,
                                             2,
                                             -1,
                                             -6,
                                             (boolean)((int)184539769L ^ true)
                                          );
                                          var12 = 955935162;
                                          var12 = dc.bK(var12, -2011333985);
                                          continue;
                                       case 626741012:
                                    }

                                    int var11 = (int)Math.floor(var8.minZ);
                                    var12 = -78432121;
                                    var12 = dc.bV(var12, 1865650736);

                                    label134:
                                    while (true) {
                                       switch (var12) {
                                          case 351973289:
                                             break label134;
                                          case 351973290:
                                             var13.add(new BlockPos(var10, var1.getY(), var11));
                                             var11++;
                                             var12 = (-78432121 / (12) ^ 1726876300)
                                                   - 1087573735
                                                ^ 1281724671;
                                             break;
                                          case 351973291:
                                             gn.x(
                                                5,
                                                0,
                                                (boolean)(1),
                                                (boolean)((int)-1377110118L ^ true),
                                                (boolean)((int)-1188456342L ^ true),
                                                (boolean)(1),
                                                (boolean)((int)1917544441L ^ true),
                                                (boolean)((int)990337727L ^ true),
                                                (boolean)(1),
                                                (boolean)(0),
                                                (boolean)((int)1801887836L ^ true),
                                                (boolean)(0),
                                                (boolean)((int)-1180264309L ^ true)
                                             );
                                             break label134;
                                          case 351973292:
                                          default:
                                             if (var11 < Math.ceil(var8.maxZ)) {
                                                var12 = -1354324156;
                                                var12 = dc.bW(var12, 2044490910);
                                             } else {
                                                var12 = Math.max(
                                                      Math.max(1213647238, 57814241)
                                                         / 8,
                                                      1479297937
                                                   )
                                                   + -1127324648;
                                             }
                                       }
                                    }

                                    var10++;
                                    var12 = 1399005463;
                                    var12 = dc.bX(var12, -1485328875);
                                 }
                              case 1673487907:
                                 mJ.h(
                                    10,
                                    0,
                                    -7,
                                    -1,
                                    -1,
                                    12,
                                    2,
                                    1
                                 );
                                 sC.a();
                                 return sC.B();
                              case 1673487908:
                                 if (!(var8.maxZ > var9.getZ())) {
                                    var12 = 616929142;
                                    var12 = dc.bS(var12, 1027771642);
                                 } else {
                                    var12 = 1618444785 + 55043121;
                                 }
                                 break;
                              case 1673487909:
                                 if (!(var8.minZ < var9.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("avdfheu362mko", 32) ^ -8050763263196964200L))) {
                                    var12 = -45594590;
                                    var12 = dc.bR(var12, -1443025590);
                                    continue label145;
                                 }

                                 var12 = 673231783 - (1183569969) + (1035425556) + (1148400538);
                           }
                        }
                     }
                  }
               case 1037292733:
                  int[] var3 = Y.m(var1.getX(), var1.getY(), var1.getZ(), var2.minX, var2.minZ, var2.maxX, var2.maxZ);
                  if (var3 != null) {
                     var12 = Math.max(1277379076 * 532016019 - (-305140745), 494874212)
                        - -12622099
                        - (1695844892);
                     switch (var12) {
                        case -326584500:
                        default:
                           HashSet var4 = new HashSet(var3.length / (3));
                           int var5 = 0;
                           var12 = (
                                    ((375183542) - (-104284470)) / (12)
                                       + 877765821
                                 )
                                 / (7)
                              - 786884926;

                           while (true) {
                              switch (var12) {
                                 case -655781860:
                                    mJ.d(
                                       255,
                                       -1150,
                                       -6,
                                       31,
                                       16,
                                       0,
                                       7,
                                       2
                                    );
                                    ua.e(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5sd9lg9u2l58n", 32) ^ -2173772410591210217L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("edi8cfve0oc3j", 32) ^ 2797030586865954931L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("cao34ifho15gl", 32) ^ -391702581241407979L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1cj9u9fsm9fnn", 32) ^ 3007628622180957943L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("618mec3835203", 32) ^ -2354592739956193277L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("en6pj97ipmlrg", 32) ^ -6081210479355930768L)
                                    );
                                    return null;
                                 case -655781859:
                                    var4.add(new BlockPos(var3[var5], var3[var5 + 1], var3[var5 + (2)]));
                                    var5 += 3;
                                    var12 = (
                                             (375183542 - (-104284470)) / (12)
                                                + 877765821
                                          )
                                          / (7)
                                       - 786884926;
                                    break;
                                 case -655781858:
                                    return var4;
                                 case -655781857:
                                 default:
                                    if (var5 < var3.length) {
                                       var12 = 1648677589;
                                       var12 = dc.bO(var12, -1369892491);
                                    } else {
                                       var12 = Math.max(-1829276132, 276183187)
                                             * (414382629)
                                             / (4)
                                          - (1983582013)
                                          + 1384231051;
                                    }
                              }
                           }
                        case -326584499:
                           return null;
                     }
                  }

                  var12 = (
                        -404253487 * (-911264165) - 443944634
                           ^ 1466801329
                     )
                     - (396336228);
                  break;
               case 1037292734:
               default:
                  if (Y.l(var2.minX, var2.minZ, var2.maxX, var2.maxZ)) {
                     var12 = 215231121;
                     var12 = dc.bN(var12, 1845228216);
                  } else {
                     var12 = -655813400;
                     var12 = dc.bM(var12, -1529911073);
                  }
                  break;
               case 1037292735:
                  break label154;
            }
         }
      }

      sk.c(-1, 1, 2);
      return sC.B();
   }

}
