package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.ThudamBridge;
import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.proxy.Proxy;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.LongSupplier;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;

public final class ls implements eu {
   public static final int a = 4096;
   public static final long b = 30000000000L;
   private static final int c = 4096;
   private static final Direction[] d;
   private final cz e;
   private final Function<BlockPos, BlockState> f;
   private final Function<BlockPos, BlockState> g;
   private final ConcurrentLinkedQueue<BlockPos> h = new ConcurrentLinkedQueue<>();
   private final AtomicInteger i = new AtomicInteger();
   private volatile boolean j;
   private final LongSupplier k;
   private final ConcurrentHashMap<Long, Long> l = new ConcurrentHashMap<>();
public ls(cz var1) {
      this(var1, null, null);
   }

   public ls(cz var1, Function<BlockPos, BlockState> var2, Function<BlockPos, BlockState> var3) {
      this(var1, var2, var3, System::nanoTime);
   }

   public ls(cz var1, Function<BlockPos, BlockState> var2, Function<BlockPos, BlockState> var3, LongSupplier var4) {
      this.e = var1;
      this.f = var2;
      this.g = var3;
      this.k = var4;
   }

   public cz a() {
      return this.e;
   }

   public static int b(BlockState var0) {
      return Registries.BLOCK.getRawId(var0.getBlock());
   }

   public static boolean c(BlockState var0, BlockState var1) {
      int var4 = -808686247;
      var4 = vh.by(var4, -1404644976);

      while (true) {
         int var10000;
         switch (var4) {
            case 1561977905:
               var10000 = 0;
               var4 = -1540690000 * (-337215119) + (-1048461689) ^ 2083584252;
               break;
            case 1561977906:
               var10000 = 1;
               var4 = (-1540690000) * -337215119 + -1048461689 ^ 2083584252;
               break;
            case 1561977907:
               throw null;
            case 1561977908:
               if (var1.getBlock() instanceof StainedGlassBlock) {
                  var4 = 2036367148;
                  var4 = vh.bu(var4, 1427148431);
               } else {
                  var4 = (
                        1284129438 / 16 ^ -436721188
                     )
                     + 2078889532;
               }
               continue;
            case 1561977909:
            default:
               if (var1 == null) {
                  var4 = (375771173 - (1682381739) ^ -459373693) - (-110734398);
               } else {
                  var4 = 1786516360;
                  var4 = vh.bs(var4, -927582870);
               }
               continue;
            case 1561977910:
               if (!var1.isOf(Blocks.GLASS)) {
                  var4 = Math.max(-1089172351 ^ -1788547491, -1991542499)
                        - (-764362589)
                     ^ -533795056
                     ^ -355948259;
               } else {
                  var4 = 2036367148;
                  var4 = vh.bt(var4, 1410114218);
               }
               continue;
            case 1561977911:
               return (boolean)(0);
         }

         while (true) {
            switch (var4) {
               case -1083325494:
                  GrimCombatCoordinator.pp$2ef9c39d$miningCooperationActive();
                  rO.e(
                     (boolean)((int)2118220355L ^ true),
                     Double.longBitsToDouble(Long.parseUnsignedLong("b2qrfc928omvp", 32) ^ -5662309638640739335L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("4t3qviknmpjbg", 32) ^ 8178360542678535536L),
                     4
                  );
                  var4 = 924294710;
                  var4 = vh.br(var4, 1049358476);
                  break;
               case -1083325493:
               default:
                  int var2 = var10000;
                  if (var2 != 0) {
                     var4 = 213910659;
                     var4 = vh.bw(var4, 181765364);
                  } else {
                     var4 = -1722892601;
                     var4 = vh.bv(var4, -1386847168);
                  }

                  while (true) {
                     switch (var4) {
                        case -997409919:
                        default:
                           if (var1.isOf(var0.getBlock())) {
                              var4 = (678630844 * (1247975083) + (-73254609))
                                    / (8)
                                 - (1050280246);
                           } else {
                              var4 = -1722892601;
                              var4 = vh.bx(var4, 377069457);
                           }
                           continue;
                        case -997409918:
                           var10000 = 1;
                           var4 = (-1016210229)
                              + (2120651892)
                              - 2066584894
                              - (-1216261205)
                              + -891561836
                              + -509054380;
                           break;
                        case -997409917:
                           throw null;
                        case -997409916:
                           var10000 = 0;
                           var4 = (-1016210229)
                              + 2120651892
                              - (2066584894)
                              - -1216261205
                              + -891561836
                              + -509054380;
                     }

                     while (true) {
                        switch (var4) {
                           case -1146498243:
                              ai.h(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("et17pr2hg6q4r", 32) ^ -5871293305341122405L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("43nf6f05n1leb", 32) ^ 9092176625993307595L),
                                 2,
                                 1,
                                 1,
                                 -1,
                                 0,
                                 5
                              );
                              var4 = (611392100 - (-636528292)) / 13
                                 - (-744766544);
                              break;
                           case -1146498242:
                           default:
                              int var3 = var10000;
                              return as.l((boolean)(1), (boolean)var2, (boolean)var3);
                        }
                     }
                  }
            }
         }
      }
   }

   public static boolean d(BlockState var0, BlockState var1) {
      int var4 = 1541520363;
      var4 = vh.t(var4, 88418470);

      while (true) {
         switch (var4) {
            case -1809558241:
            default:
               if (var0 != null) {
                  var4 = 628455069;
                  var4 = vh.p(var4, 589773622);
               } else {
                  var4 = (981850891 * (151583357) - (1269785653)) / (12)
                        + 321433387
                     ^ -1942643168;
               }
               break;
            case -1809558240:
               if (var1 == null) {
                  var4 = 981850891;
                  var4 = vh.q(var4, -2016453873);
               } else {
                  var4 = (
                        Math.max(-474198521, 735024191) - 311146780 + (-246341531)
                           ^ 1229653681
                     )
                     - (-1346656232);
               }
               break;
            case -1809558239:
               int var2 = FluidWork.activeKind(var0).ordinal();
               if (!as.k(var2)) {
                  var4 = (-1359968713) / (7) - 1556029168 - -2057008135;
               } else {
                  var4 = -1873355070 - (2114914504);
               }

               int var10000;
               switch (var4) {
                  case 306697722:
                     var10000 = -1;
                     var4 = 1743658285;
                     var4 = vh.s(var4, -2018062481);
                     break;
                  case 306697723:
                  default:
                     var10000 = SchematicWork.classify(var0, var1).ordinal();
                     var4 = 1743658285;
                     var4 = vh.r(var4, -1700241579);
                     break;
                  case 306697724:
                     return (boolean)((int)457154056L ^ true);
               }

               switch (var4) {
                  case 838847008:
                  default:
                     int var3 = var10000;
                     return as.m((boolean)(1), (boolean)(1), var2, var3);
                  case 838847009:
                     throw null;
               }
            case -1809558238:
               throw null;
            case -1809558237:
               return (boolean)(0);
         }
      }
   }

   public static boolean e(BlockState var0) {
      FluidWork.Kind var1 = FluidWork.activeKind(var0);
      return as.k(var1.ordinal());
   }

   @Override
   public SchematicWork apply(BlockState var1, BlockState var2, BlockPos var3, SchematicWork var4, boolean var5, boolean var6) {
      int var29 = -1572578755;
      var29 = vh.aJ(var29, -760702286);

      while (true) {
         switch (var29) {
            case 108608570:
            default:
               if (var1.isOf(Blocks.STRUCTURE_VOID)) {
                  var29 = -516134648;
                  var29 = vh.aK(var29, 1012874281);
               } else {
                  var29 = (-88541034 / (8) - (192264569))
                        * (-1225338487)
                     - -1626022611;
               }
               break;
            case 108608571:
               ThudamBridge.pose(-3);
            case 108608572:
               return var4;
            case 108608573:
               long var7 = var3.asLong();
               int var9 = b(var1);
               int var10 = FluidWork.activeKind(var1).ordinal();
               if (var10 != FluidWork.Kind.WATER.ordinal()) {
                  var29 = (874789566) / 5 ^ -2109429916;
               } else {
                  var29 = -270906717;
                  var29 = vh.aL(var29, 2076291818);
               }

               int var10000;
               label534:
               while (true) {
                  switch (var29) {
                     case -2010578371:
                     default:
                        if (var10 == FluidWork.Kind.LAVA.ordinal()) {
                           var29 = (-589362834 - -1301563787 - (1521196156))
                                 / (13)
                              ^ 1952674496;
                        } else {
                           var29 = 390872776;
                           var29 = vh.aM(var29, 684363506);
                        }
                        break;
                     case -2010578370:
                        jV.x(
                           (boolean)(1),
                           100,
                           2,
                           3,
                           8,
                           2,
                           -1,
                           2,
                           -7
                        );
                     case -2010578368:
                        var10000 = 1;
                        var29 = Math.max(
                              (1408198232 / (12) + (1817284526))
                                 / (7),
                              -708510557
                           )
                           + 1292121370;
                        break label534;
                     case -2010578369:
                        var10000 = 0;
                        var29 = Math.max(
                              (1408198232 / (12) + 1817284526) / (7),
                              -708510557
                           )
                           + 1292121370;
                        break label534;
                  }
               }

               int var11;
               switch (var29) {
                  case 1568497710:
                     tm.u(2, 32, (boolean)(0), 3);
                     aA.e(
                        0,
                        0,
                        0,
                        -1,
                        (boolean)((int)3877083L ^ true),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1qs04avq7plk6", 32) ^ 2485991770119001734L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ajfd5go80occ2", 32) ^ -1603943897060593278L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6r8hdheacgm20", 32) ^ 3288240755453745216L),
                        true
                     );
                  case 1568497709:
                  default:
                     var11 = var10000;
                     if (var2 != null) {
                        var29 = -730238402;
                        var29 = vh.aO(var29, 861082864);
                     } else {
                        var29 = -1695023240;
                        var29 = vh.aN(var29, -666315289);
                     }

                     switch (var29) {
                        case -1624411764:
                        default:
                           var10000 = 1;
                           var29 = Math.max(
                                 (-1159128747 - (1429937799)) / 7 * -474554943,
                                 1386060690
                              )
                              - 2010719102;
                           break;
                        case -1624411763:
                           Proxy.Status.values();
                        case -1624411762:
                           var10000 = 0;
                           var29 = Math.max(
                                 ((-1159128747) - 1429937799) / (7) * (-474554943),
                                 1386060690
                              )
                              - 2010719102;
                     }
               }

               while (true) {
                  switch (var29) {
                     case -624658413:
                        tn.e(2, 2, 2, false);
                        br.r(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3rd3i39dcocsp", 32) ^ 9057990208066958233L),
                           -6.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("djcdqk5petvj0", 32) ^ 7372879267562978912L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("76q9tlmoe822p", 32) ^ -3703861402329151399L),
                           -5,
                           1,
                           2,
                           6
                        );
                        var29 = Math.max(
                              ((91599839) * -821296031 ^ 2044733583) - -1250662831,
                              1742903763
                           )
                           + (546422843);
                        break;
                     case -624658412:
                     default:
                        int var12 = var10000;
                        if (var11 == 0) {
                           var29 = 812479282;
                           var29 = vh.aQ(var29, 346193295);
                        } else {
                           var29 = -908681813;
                           var29 = vh.aP(var29, 1884155029);
                        }

                        label523:
                        while (true) {
                           switch (var29) {
                              case 1836586989:
                                 if (var5) {
                                    var29 = 722643907 * (-906279723) + 505307825;
                                 } else {
                                    var29 = -908681813;
                                    var29 = vh.aT(var29, -518605731);
                                 }
                                 continue;
                              case 1836586990:
                                 break label523;
                              case 1836586991:
                                 var10000 = SchematicWork.classify(var1, var2).ordinal();
                                 var29 = 2053312484;
                                 var29 = vh.aV(var29, -1224490502);
                                 break;
                              case 1836586992:
                                 if (var12 != 0) {
                                    var29 = (-1629930432) / (6) - (-2108242063);
                                 } else {
                                    var29 = -908681813;
                                    var29 = vh.aU(var29, 373402938);
                                 }
                                 continue;
                              case 1836586993:
                              default:
                                 if (var4 == SchematicWork.COMPLETE) {
                                    var29 = 223686902;
                                    var29 = vh.aS(var29, -35062105);
                                 } else {
                                    var29 = -908681813;
                                    var29 = vh.aR(var29, 1028013593);
                                 }
                                 continue;
                              case 1836586994:
                                 var10000 = -1;
                                 var29 = Math.max(2053312484, 1264993438) + -1997797315;
                           }

                           int var13;
                           switch (var29) {
                              case 55515170:
                                 as.c(1);
                              case 55515169:
                              default:
                                 var13 = var10000;
                                 if (var11 == 0) {
                                    var29 = -971104861;
                                    var29 = vh.aX(var29, 2128951202);
                                 } else {
                                    var29 = -1687255627;
                                    var29 = vh.aW(var29, 1759417130);
                                 }
                           }

                           label520:
                           while (true) {
                              switch (var29) {
                                 case -362707785:
                                    if (this.e.a(var7, var9)) {
                                       var29 = -1294964895;
                                       var29 = vh.bb(var29, -572877228);
                                    } else {
                                       var29 = 1945692967;
                                       var29 = vh.ba(var29, -1015412765);
                                    }
                                    break;
                                 case -362707784:
                                    var10000 = 0;
                                    var29 = -1238273435
                                          / (10)
                                          * 1154992437
                                          * (-1059913329)
                                       + (1286366875);
                                    break label520;
                                 case -362707783:
                                    break label523;
                                 case -362707782:
                                 default:
                                    if (var4 != SchematicWork.COMPLETE) {
                                       var29 = -1687255627;
                                       var29 = vh.aZ(var29, -307266777);
                                    } else {
                                       var29 = 1945692967;
                                       var29 = vh.aY(var29, -1644178610);
                                    }
                                    break;
                                 case -362707781:
                                    var10000 = 1;
                                    var29 = (-1238273435) / (10) * 1154992437 * -1059913329
                                       + (1286366875);
                                    break label520;
                              }
                           }

                           label543: {
                              int var14;
                              switch (var29) {
                                 case 1416781062:
                                 default:
                                    var14 = var10000;
                                    if (var11 == 0) {
                                       var29 = 1028483675;
                                       var29 = vh.bd(var29, -558144460);
                                    } else {
                                       var29 = 588406706;
                                       var29 = vh.bc(var29, -265114426);
                                    }
                                    break;
                                 case 1416781063:
                                    break label543;
                              }

                              label513:
                              while (true) {
                                 switch (var29) {
                                    case -1938420874:
                                    default:
                                       if (var4 != SchematicWork.COMPLETE) {
                                          var29 = (1409032873 * -1290809757 ^ -213354319) / (9) / 9
                                             + (-1958722563);
                                       } else {
                                          var29 = ((588406706) / 9 ^ 1731796636) / 8
                                             + 2145024691;
                                       }
                                       continue;
                                    case -1938420873:
                                       if (!var6) {
                                          var29 = 1657349474 / 3 ^ -1399079848;
                                       } else {
                                          var29 = 588406706;
                                          var29 = vh.be(var29, 1249469039);
                                       }
                                       continue;
                                    case -1938420872:
                                       if (var14 != 0) {
                                          var29 = Math.max(922297761, 1326837072) + 1029709354;
                                       } else {
                                          var29 = 588406706;
                                          var29 = vh.bf(var29, 1673630165);
                                       }
                                       continue;
                                    case -1938420871:
                                       throw null;
                                    case -1938420870:
                                       var10000 = 1;
                                       var29 = Math.max(2022068280, 1930732713)
                                          + (-1597418539)
                                          + (-241122437)
                                          - (1014567709);
                                       break;
                                    case -1938420869:
                                       var10000 = 0;
                                       var29 = 2022068280;
                                       var29 = vh.bg(var29, -1884907165);
                                 }

                                 int var15;
                                 switch (var29) {
                                    case -831040405:
                                    default:
                                       var15 = var10000;
                                       if (var15 != 0) {
                                          var29 = -236529650;
                                          var29 = vh.bh(var29, 617685982);
                                       } else {
                                          var29 = 1276167906 / 15 / 10 - -1672048443;
                                       }
                                       break;
                                    case -831040404:
                                       break label513;
                                 }

                                 label510:
                                 while (true) {
                                    switch (var29) {
                                       case 1680556226:
                                       default:
                                          if (var1.blocksMovement()) {
                                             var29 = 2036572125;
                                             var29 = vh.bj(var29, 1906986967);
                                          } else {
                                             var29 = 1276167906;
                                             var29 = vh.bi(var29, 1223688165);
                                          }
                                          break;
                                       case 1680556227:
                                          var10000 = 1;
                                          var29 = Math.max(1131097505 - 1501381468, -2036916011)
                                             ^ 1943314059;
                                          break label510;
                                       case 1680556228:
                                          throw null;
                                       case 1680556229:
                                          var10000 = 0;
                                          var29 = 1131097505;
                                          var29 = vh.bk(var29, -1150208114);
                                          break label510;
                                    }
                                 }

                                 int var16;
                                 int var17;
                                 switch (var29) {
                                    case -1707510579:
                                       eH.S(0, 2, 2);
                                       af.j();
                                    case -1707510578:
                                    default:
                                       var16 = var10000;
                                       if (var16 != 0) {
                                          var29 = 1340076027 ^ 1018922619 ^ -900565964;
                                       } else {
                                          var29 = -1799308812;
                                          var29 = vh.bl(var29, 821437837);
                                       }

                                       switch (var29) {
                                          case -1187635790:
                                             var10000 = 0;
                                             var29 = (-245005883) - -382700004 + 2045584122;
                                             break;
                                          case -1187635789:
                                             break label523;
                                          case -1187635788:
                                          default:
                                             var10000 = var1.getPistonBehavior().ordinal();
                                             var29 = -245005883;
                                             var29 = vh.bm(var29, 2117462972);
                                       }

                                       switch (var29) {
                                          case -2111689053:
                                          default:
                                             var17 = var10000;
                                             if (var16 != 0) {
                                                var29 = Math.max(
                                                      873759906 - -1684076657 + -437303248,
                                                      -592173700
                                                   )
                                                   ^ -1752346127
                                                   ^ 1651015266;
                                             } else {
                                                var29 = -1917989299 * (978186343)
                                                   - -436386264;
                                             }
                                             break;
                                          case -2111689052:
                                             throw null;
                                       }
                                 }

                                 label504:
                                 while (true) {
                                    switch (var29) {
                                       case -1954420016:
                                       default:
                                          if (g(var1)) {
                                             var29 = Math.max(-436072751, -315839797) / 15
                                                + -1933364029;
                                          } else {
                                             var29 = -1142626755;
                                             var29 = vh.bn(var29, -149942813);
                                          }
                                          break;
                                       case -1954420014:
                                          oX.i(
                                             1,
                                             0,
                                             1,
                                             0,
                                             0,
                                             8
                                          );
                                       case -1954420015:
                                          var10000 = 1;
                                          var29 = -1803583482;
                                          var29 = vh.bo(var29, 24527973);
                                          break label504;
                                       case -1954420013:
                                          var10000 = 0;
                                          var29 = Math.max(
                                                Math.max((-1803583482) - (678690976), -1409307584),
                                                -1386412193
                                             )
                                             + 1214607849
                                             + -4052113;
                                          break label504;
                                    }
                                 }

                                 int var18;
                                 float var19;
                                 switch (var29) {
                                    case -1271718723:
                                       ny.k(
                                          (boolean)((int)-253253506L ^ true),
                                          (boolean)(0),
                                          (boolean)((int)-964400927L ^ true),
                                          (boolean)(1),
                                          (boolean)((int)-1840457017L ^ true),
                                          Float.intBitsToFloat(-1082130432)
                                       );
                                    case -1271718722:
                                    default:
                                       var18 = var10000;
                                       if (var16 != 0) {
                                          var29 = 458206848;
                                          var29 = vh.bp(var29, 2056901011);
                                       } else {
                                          var29 = (Math.max(-1572773699, 351737787) ^ -1431691027)
                                                * (-801327633)
                                             - 1814658199;
                                       }

                                       float var150;
                                       switch (var29) {
                                          case 220527282:
                                             rW.c(2, 1000, 1);
                                             return null;
                                          case 220527283:
                                             var150 = Float.intBitsToFloat(0);
                                             var29 = -1956859734;
                                             var29 = vh.T(var29, -1816072505);
                                             break;
                                          case 220527284:
                                          default:
                                             var150 = var1.getBlock().getHardness();
                                             var29 = -1956859734;
                                             var29 = vh.bq(var29, 317806231);
                                       }

                                       switch (var29) {
                                          case 1299473436:
                                          default:
                                             var19 = var150;
                                             if (var16 != 0) {
                                                var29 = 1049347355;
                                                var29 = vh.U(var29, -1337158607);
                                             } else {
                                                var29 = Math.max((602153686) / (3), -1577102968)
                                                      * (953877879)
                                                   - (-100359623)
                                                   - 1826200549;
                                             }
                                             break;
                                          case 1299473437:
                                             throw null;
                                       }
                                 }

                                 while (true) {
                                    switch (var29) {
                                       case 1897717729:
                                          throw null;
                                       case 1897717730:
                                          var10000 = 1;
                                          var29 = 1621578283;
                                          var29 = vh.W(var29, 1185179446);
                                          break;
                                       case 1897717731:
                                          var10000 = 0;
                                          var29 = 1621578283;
                                          var29 = vh.X(var29, 278460213);
                                          break;
                                       case 1897717732:
                                       default:
                                          if (var1.hasBlockEntity()) {
                                             var29 = -566977156;
                                             var29 = vh.V(var29, 2084920030);
                                          } else {
                                             var29 = Math.max(602153686 / 3, -1577102968)
                                                   * 953877879
                                                - -100359623
                                                - 1826200549;
                                          }
                                          continue;
                                    }

                                    while (true) {
                                       switch (var29) {
                                          case -1788161981:
                                          default:
                                             int var20 = var10000;
                                             if (var11 == 0) {
                                                var29 = 1661242066 * -836942599 * -1522012535 + -475244808;
                                             } else {
                                                var29 = (491686774) * 2139129507
                                                   ^ -1139425253
                                                   ^ -1177992076;
                                             }

                                             while (true) {
                                                switch (var29) {
                                                   case 249435210:
                                                   default:
                                                      if (var4 != SchematicWork.COMPLETE) {
                                                         var29 = 1583071472;
                                                         var29 = vh.Y(var29, -925632748);
                                                      } else {
                                                         var29 = 491686774 * 2139129507
                                                            ^ -1139425253
                                                            ^ -1177992076;
                                                      }
                                                      continue;
                                                   case 249435211:
                                                      kF.e(Float.intBitsToFloat(-1090519040), -1.0F, 2);
                                                      return null;
                                                   case 249435212:
                                                      var10000 = 1;
                                                      var29 = -1643333951;
                                                      var29 = vh.Z(var29, -813138969);
                                                      break;
                                                   case 249435213:
                                                      var10000 = 0;
                                                      var29 = -1643333951;
                                                      var29 = vh.aa(var29, 1823962072);
                                                }

                                                int var21;
                                                switch (var29) {
                                                   case 310460425:
                                                      break label513;
                                                   case 310460426:
                                                   default:
                                                      var21 = var10000;
                                                      if (var15 != 0) {
                                                         var29 = (
                                                                  -96377511 + (1739444728)
                                                                     ^ -13393799
                                                               )
                                                               + (169119822)
                                                            ^ 1930375696;
                                                      } else {
                                                         var29 = (-527027362 - 203796729) * -528024273 - -161108954;
                                                      }
                                                }

                                                label484:
                                                while (true) {
                                                   switch (var29) {
                                                      case -604105371:
                                                         var10000 = 0;
                                                         var29 = -2071560260;
                                                         var29 = vh.ae(var29, 588717605);
                                                         break label484;
                                                      case -604105370:
                                                      default:
                                                         if (var12 != 0) {
                                                            var29 = 124298887;
                                                            var29 = vh.ac(var29, -1505119741);
                                                         } else {
                                                            var29 = -527027362;
                                                            var29 = vh.ab(var29, 131654831);
                                                         }
                                                         break;
                                                      case -604105369:
                                                         var10000 = 1;
                                                         var29 = -2071560260;
                                                         var29 = vh.ad(var29, 956537607);
                                                         break label484;
                                                      case -604105368:
                                                         if (var2.isReplaceable()) {
                                                            var29 = 1628953162 * (151997387) * 411460047 - 205225803;
                                                         } else {
                                                            var29 = (-527027362 - (203796729))
                                                                  * (-528024273)
                                                               - -161108954;
                                                         }
                                                         break;
                                                      case -604105367:
                                                         throw null;
                                                   }
                                                }

                                                while (true) {
                                                   switch (var29) {
                                                      case 2035435379:
                                                         kx.t(16, 11);
                                                         cg.j(-1);
                                                         var29 = -1158461589
                                                            + (713480819);
                                                         break;
                                                      case 2035435380:
                                                      default:
                                                         int var22 = var10000;
                                                         if (var21 != 0) {
                                                            var29 = 2090084563;
                                                            var29 = vh.af(var29, 423447313);
                                                         } else {
                                                            var29 = ((-830992784) + 1187396410)
                                                                  / (8)
                                                               ^ 738744702;
                                                         }

                                                         label473:
                                                         while (true) {
                                                            switch (var29) {
                                                               case 783257671:
                                                                  break label523;
                                                               case 783257672:
                                                                  if (var2.getBlock() instanceof StainedGlassBlock) {
                                                                     var29 = Math.max(
                                                                           -1303849374 / (16), -724274282
                                                                        )
                                                                        ^ -712303317;
                                                                  } else {
                                                                     var29 = ((-830992784) + (1187396410))
                                                                           / (8)
                                                                        ^ 738744702;
                                                                  }
                                                                  break;
                                                               case 783257673:
                                                               default:
                                                                  if (var12 != 0) {
                                                                     var29 = 485154005;
                                                                     var29 = vh.ag(var29, -1056825561);
                                                                  } else {
                                                                     var29 = ((-830992784) + 1187396410)
                                                                           / (8)
                                                                        ^ 738744702;
                                                                  }
                                                                  break;
                                                               case 783257674:
                                                                  if (!var2.isOf(Blocks.GLASS)) {
                                                                     var29 = 1099712479;
                                                                     var29 = vh.ah(var29, -2010378042);
                                                                  } else {
                                                                     var29 = Math.max(
                                                                           -1303849374 / 16,
                                                                           -724274282
                                                                        )
                                                                        ^ -712303317;
                                                                  }
                                                                  break;
                                                               case 783257675:
                                                                  var10000 = 0;
                                                                  var29 = (Math.max(194736517, 227692775) ^ -1926025942)
                                                                     - 1702417430;
                                                                  break label473;
                                                               case 783257676:
                                                                  var10000 = 1;
                                                                  var29 = (
                                                                        Math.max(194736517, 227692775)
                                                                           ^ -1926025942
                                                                     )
                                                                     - 1702417430;
                                                                  break label473;
                                                            }
                                                         }

                                                         while (true) {
                                                            switch (var29) {
                                                               case 455649719:
                                                               default:
                                                                  int var23 = var10000;
                                                                  if (var12 != 0) {
                                                                     var29 = (
                                                                           1589827982
                                                                                 + (-449362828)
                                                                                 + (671818018)
                                                                              ^ 2058885143
                                                                        )
                                                                        - -155608971;
                                                                  } else {
                                                                     var29 = 1510244199
                                                                        - -256803336
                                                                        - 1229943472;
                                                                  }

                                                                  label462:
                                                                  while (true) {
                                                                     switch (var29) {
                                                                        case 537104058:
                                                                           var10000 = 1;
                                                                           var29 = -1839471951;
                                                                           var29 = vh.al(var29, -1512578214);
                                                                           break label462;
                                                                        case 537104059:
                                                                           if (var2.isOf(var1.getBlock())) {
                                                                              var29 = Math.max(-1286024451, 340897355)
                                                                                 - (-196206703);
                                                                           } else {
                                                                              var29 = 1510244199
                                                                                 - -256803336
                                                                                 - 1229943472;
                                                                           }
                                                                           break;
                                                                        case 537104060:
                                                                           throw null;
                                                                        case 537104061:
                                                                           if (var23 != 0) {
                                                                              var29 = -1985413516;
                                                                              var29 = vh.ak(var29, 982101180);
                                                                           } else {
                                                                              var29 = (1510244199)
                                                                                 - -256803336
                                                                                 - (1229943472);
                                                                           }
                                                                           break;
                                                                        case 537104062:
                                                                        default:
                                                                           if (var22 == 0) {
                                                                              var29 = 558423139;
                                                                              var29 = vh.aj(var29, -1018167350);
                                                                           } else {
                                                                              var29 = -1985413516;
                                                                              var29 = vh.ai(var29, 1221480575);
                                                                           }
                                                                           break;
                                                                        case 537104063:
                                                                           var10000 = 0;
                                                                           var29 = -1839471951 * (1444227215)
                                                                              ^ -1430907198;
                                                                           break label462;
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     switch (var29) {
                                                                        case -2114822627:
                                                                        default:
                                                                           int var24 = var10000;
                                                                           if (var22 != 0) {
                                                                              var29 = (1652813001 / 2 ^ -1293983643)
                                                                                 - 1258096537;
                                                                           } else {
                                                                              var29 = 687003807 + (458907029)
                                                                                 ^ 1941882212
                                                                                 ^ 257064251;
                                                                           }

                                                                           label440:
                                                                           while (true) {
                                                                              switch (var29) {
                                                                                 case 950111847:
                                                                                    var10000 = 1;
                                                                                    var29 = Math.max(
                                                                                             -1974380074 ^ -1418815658,
                                                                                             -1324850591
                                                                                          )
                                                                                          * (196857141)
                                                                                       + (1147412681)
                                                                                       + -219017078;
                                                                                    break label440;
                                                                                 case 950111848:
                                                                                 default:
                                                                                    if (var24 == 0) {
                                                                                       var29 = (1874497032) / 2
                                                                                          + 12863334;
                                                                                    } else {
                                                                                       var29 = 687003807;
                                                                                       var29 = vh.am(var29, -1644239406);
                                                                                    }
                                                                                    break;
                                                                                 case 950111849:
                                                                                    break label523;
                                                                                 case 950111850:
                                                                                    if (FluidWork.holdsWater(var1)) {
                                                                                       var29 = -348769001;
                                                                                       var29 = vh.ao(var29, 1618976228);
                                                                                    } else {
                                                                                       var29 = 687003807;
                                                                                       var29 = vh.an(var29, -1566723408);
                                                                                    }
                                                                                    break;
                                                                                 case 950111851:
                                                                                    var10000 = 0;
                                                                                    var29 = Math.max(
                                                                                             -1974380074 ^ -1418815658,
                                                                                             -1324850591
                                                                                          )
                                                                                          * 196857141
                                                                                       + (1147412681)
                                                                                       + -219017078;
                                                                                    break label440;
                                                                              }
                                                                           }

                                                                           switch (var29) {
                                                                              case -1989643821:
                                                                              default:
                                                                                 int var25 = var10000;
                                                                                 int var26 = as.j(
                                                                                    (boolean)((int)-1779892205L ^ true),
                                                                                    var10,
                                                                                    var4.ordinal(),
                                                                                    var5,
                                                                                    var6,
                                                                                    (boolean)var14,
                                                                                    (boolean)var12,
                                                                                    var13,
                                                                                    (boolean)var16,
                                                                                    var17,
                                                                                    (boolean)var18,
                                                                                    (boolean)var20,
                                                                                    (boolean)var22,
                                                                                    (boolean)var23,
                                                                                    (boolean)var24,
                                                                                    (boolean)var25
                                                                                 );
                                                                                 int var27 = as.p(var26, var19);

                                                                                 var29 = switch (var27) {
                                                                                    case 0 -> {
                                                                                       var29 = 1730879066;
                                                                                       yield vh.ap(var29, -976213206);
                                                                                    }
                                                                                    case 1 -> (
                                                                                             758748015
                                                                                                - (-498333364)
                                                                                                + 87589534
                                                                                          )
                                                                                          / (9)
                                                                                       - 571831099;
                                                                                    case 2 -> (-1409260165) * -557017811
                                                                                       + (2128249309)
                                                                                       - -1758553564;
                                                                                    case 3 -> {
                                                                                       var29 = 756257666;
                                                                                       yield vh.aq(var29, -302628063);
                                                                                    }
                                                                                    case 4 -> Math.max(
                                                                                          725153633
                                                                                             / (9)
                                                                                             * -48408957
                                                                                             * 912883681,
                                                                                          1225736874
                                                                                       )
                                                                                       - 1648160092;
                                                                                    case 5 -> (
                                                                                          (1640673780) / (14)
                                                                                             ^ 616493098
                                                                                             ^ 539307259
                                                                                       )
                                                                                       - (462788667);
                                                                                    case 6 -> {
                                                                                       var29 = 1640673780;
                                                                                       yield vh.ar(var29, 1682605462);
                                                                                    }
                                                                                    case 7 -> {
                                                                                       var29 = 725153633;
                                                                                       yield vh.as(var29, -627935101);
                                                                                    }
                                                                                    default -> (
                                                                                          (1640673780) / (14)
                                                                                             ^ 616493098
                                                                                             ^ 539307259
                                                                                       )
                                                                                       - (462788667);
                                                                                 };

                                                                                 while (true) {
                                                                                    switch (var29) {
                                                                                       case -422423221:
                                                                                          this.e.c(var7);
                                                                                          var29 = Math.max(
                                                                                                -572093559 - 702069868, 817965635
                                                                                             )
                                                                                             - (1240388850);
                                                                                          continue;
                                                                                       case -422423220:
                                                                                          this.l(var7, var3);
                                                                                          return var4;
                                                                                       case -422423219:
                                                                                          var10000 = 0;
                                                                                          var29 = -297653053;
                                                                                          var29 = vh.aF(var29, 916125851);
                                                                                          break;
                                                                                       case -422423218:
                                                                                          if (var5) {
                                                                                             var29 = (1726044365) * -245462011
                                                                                                + 261455182;
                                                                                          } else {
                                                                                             var29 = -1505705868;
                                                                                             var29 = vh.av(var29, 988175215);
                                                                                          }
                                                                                          continue;
                                                                                       case -422423217:
                                                                                          this.e.c(var7);
                                                                                          var29 = (-1505705868)
                                                                                             + -160956048
                                                                                             + (1244238709);
                                                                                          continue;
                                                                                       case -422423216:
                                                                                          var10000 = 1;
                                                                                          var29 = Math.max(
                                                                                                -297653053 / (16),
                                                                                                1397043293
                                                                                             )
                                                                                             + -1009350732
                                                                                             + -1319818194;
                                                                                          break;
                                                                                       case -422423215:
                                                                                          this.l(var7, var3);
                                                                                          return var4;
                                                                                       case -422423214:
                                                                                          if (this.j(var7)) {
                                                                                             var29 = 465389229;
                                                                                             var29 = vh.ay(var29, 1373071190);
                                                                                          } else {
                                                                                             var29 = -1121681881;
                                                                                             var29 = vh.ax(var29, -1471002334);
                                                                                          }
                                                                                          continue;
                                                                                       case -422423213:
                                                                                          var10000 = 1;
                                                                                          var29 = Math.max(
                                                                                                   Math.max(
                                                                                                      -1407249968,
                                                                                                      787634037
                                                                                                   ),
                                                                                                   -437873282
                                                                                                )
                                                                                                - -1412668121
                                                                                             ^ 1263867507;
                                                                                          break;
                                                                                       case -422423212:
                                                                                          this.e.c(var7);
                                                                                          var29 = Math.max(
                                                                                                -542886004 / 7
                                                                                                   - (-255253390),
                                                                                                1344124196
                                                                                             )
                                                                                             ^ 250628993
                                                                                             ^ -1203786766;
                                                                                          continue;
                                                                                       case -422423211:
                                                                                       default:
                                                                                          return var4;
                                                                                       case -422423210:
                                                                                          this.l(var7, var3);
                                                                                          return var4;
                                                                                       case -422423209:
                                                                                          if (var27 == (6)) {
                                                                                             var29 = 1404386410
                                                                                                   - (1971275487)
                                                                                                   + (47354653)
                                                                                                ^ 131784184;
                                                                                          } else {
                                                                                             var29 = (-308814804)
                                                                                                   - (-943401999)
                                                                                                ^ -1023320714;
                                                                                          }
                                                                                          continue;
                                                                                       case -422423208:
                                                                                          this.e.b(var7, var9, System.nanoTime());
                                                                                          return var4;
                                                                                       case -422423207:
                                                                                          if (this.i(var3)) {
                                                                                             var29 = 1191131673
                                                                                                   * (2133198215)
                                                                                                + (1935815971);
                                                                                          } else {
                                                                                             var29 = -1121681881;
                                                                                             var29 = vh.aw(var29, -296795357);
                                                                                          }
                                                                                          continue;
                                                                                       case -422423206:
                                                                                          var10000 = 0;
                                                                                          var29 = -1407249968;
                                                                                          var29 = vh.az(var29, -1346139575);
                                                                                          break;
                                                                                       case -422423205:
                                                                                          if (var5) {
                                                                                             var29 = -31682234;
                                                                                             var29 = vh.au(var29, -519098255);
                                                                                          } else {
                                                                                             var29 = -572093559;
                                                                                             var29 = vh.at(var29, -2146273669);
                                                                                          }
                                                                                          continue;
                                                                                       case -422423204:
                                                                                          ey.v(
                                                                                             -7,
                                                                                             Float.intBitsToFloat(-1090519040)
                                                                                          );
                                                                                          var29 = 583557363;
                                                                                          var29 = vh.aD(var29, 1219643394);
                                                                                          continue;
                                                                                       case -422423203:
                                                                                          if (var27 == 7) {
                                                                                             var29 = (-1809664832)
                                                                                                   / (7)
                                                                                                - -335018922
                                                                                                - (498918588);
                                                                                          } else {
                                                                                             var29 = Math.max(
                                                                                                   (1158899093)
                                                                                                      * (-1926061521),
                                                                                                   -1321665085
                                                                                                )
                                                                                                + (165700863);
                                                                                          }
                                                                                          continue;
                                                                                       case -422423202:
                                                                                          if (var5) {
                                                                                             var29 = Math.max(
                                                                                                   Math.max(
                                                                                                      -1475501855,
                                                                                                      210522101
                                                                                                   ),
                                                                                                   -233871558
                                                                                                )
                                                                                                + (-632945313);
                                                                                          } else {
                                                                                             var29 = Math.max(
                                                                                                   (-542886004)
                                                                                                         / (7)
                                                                                                      - (-255253390),
                                                                                                   1344124196
                                                                                                )
                                                                                                ^ 250628993
                                                                                                ^ -1203786766;
                                                                                          }
                                                                                          continue;
                                                                                    }

                                                                                    switch (var29) {
                                                                                       case -932125635:
                                                                                       default:
                                                                                          int var30 = var10000;
                                                                                          if (this.e.f(var7, var9, var6, (boolean)var30)) {
                                                                                             var29 = -1003676867;
                                                                                             var29 = vh.aB(var29, 2088678096);
                                                                                          } else {
                                                                                             var29 = 219546767;
                                                                                             var29 = vh.aA(var29, 526236681);
                                                                                          }
                                                                                          break;
                                                                                       case -932125634:
                                                                                          cb.b(
                                                                                             Double.longBitsToDouble(
                                                                                                Long.parseUnsignedLong("8638tjmhcnh1g", 32) ^ -4828670662592969680L
                                                                                             ),
                                                                                             1.0
                                                                                          );
                                                                                          FluidWork.Supply.values();
                                                                                          return null;
                                                                                       case -932125633:
                                                                                          int var28 = var10000;
                                                                                          if (this.e.f(var7, var9, var6, (boolean)var28)) {
                                                                                             var29 = 1910779419;
                                                                                             var29 = vh.aH(var29, -1956887079);
                                                                                          } else {
                                                                                             var29 = 520994350;
                                                                                             var29 = vh.aG(var29, -1138093553);
                                                                                          }
                                                                                    }

                                                                                    SchematicWork var158;
                                                                                    switch (var29) {
                                                                                       case -1464661676:
                                                                                       default:
                                                                                          var158 = SchematicWork.COMPLETE;
                                                                                          var29 = 2010755512;
                                                                                          var29 = vh.aC(var29, 1549182560);
                                                                                          break;
                                                                                       case -1464661675:
                                                                                          var158 = var4;
                                                                                          var29 = 2010755512;
                                                                                          var29 = vh.aE(var29, 2022343850);
                                                                                          break;
                                                                                       case -1464661674:
                                                                                          var158 = var4;
                                                                                          var29 = 1222304928;
                                                                                          var29 = vh.aI(var29, -230182547);
                                                                                          break;
                                                                                       case -1464661673:
                                                                                          jV.d(
                                                                                             0.0,
                                                                                             -1.0,
                                                                                             Double.longBitsToDouble(
                                                                                                Long.parseUnsignedLong("2h9bpaub6bs24", 32) ^ 2928880549766754372L
                                                                                             ),
                                                                                             -8.0,
                                                                                             false
                                                                                          );
                                                                                          uw.c(Float.intBitsToFloat(-1082130432));
                                                                                       case -1464661677:
                                                                                          var158 = SchematicWork.COMPLETE;
                                                                                          var29 = -1563167893
                                                                                                * 1259297577
                                                                                             - (1463885080);
                                                                                    }

                                                                                    switch (var29) {
                                                                                       case -1333991415:
                                                                                       default:
                                                                                          return var158;
                                                                                       case -1333991414:
                                                                                          return null;
                                                                                       case -1333991413:
                                                                                          return var158;
                                                                                    }
                                                                                 }
                                                                              case -1989643820:
                                                                                 break label513;
                                                                           }
                                                                        case -2114822626:
                                                                           gn.t(
                                                                              -1,
                                                                              2,
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("a8ad5vbk27dbs", 32) ^ 2006817606025327996L)
                                                                           );
                                                                           var29 = -1811913496;
                                                                           var29 = vh.S(var29, -1163943675);
                                                                     }
                                                                  }
                                                               case 455649720:
                                                                  bt.d(2);
                                                                  KeyAction.values();
                                                                  var29 = Math.max(
                                                                           -1514279859 - (-1128052774) + 129846844,
                                                                           -954016655
                                                                        )
                                                                        - (1535775018)
                                                                     ^ 1501002235;
                                                            }
                                                         }
                                                   }
                                                }
                                             }
                                          case -1788161980:
                                             tm.q(
                                                (boolean)((int)553868934L ^ true),
                                                6,
                                                -7,
                                                2,
                                                1,
                                                (boolean)((int)-1486643434L ^ true),
                                                -1,
                                                1,
                                                -1,
                                                (boolean)((int)708126208L ^ true),
                                                2,
                                                1,
                                                -1
                                             );
                                             var29 = 1265692278;
                                             var29 = vh.R(var29, -589998061);
                                       }
                                    }
                                 }
                              }
                           }

                           uL.v(
                              8,
                              2,
                              100,
                              1,
                              127,
                              10,
                              -1
                           );
                           return null;
                        }

                        ar.m(Float.intBitsToFloat(1065353216), -1.0F);
                        return null;
                  }
               }
         }
      }
   }

   public static boolean f(BlockState var0) {
      int var2 = -350541737;
      var2 = vh.L(var2, 55789420);

      while (true) {
         switch (var2) {
            case 10494856:
               PistonBehavior var1 = var0.getPistonBehavior();
               if (var1 == PistonBehavior.DESTROY) {
                  var2 = 1572639840;
                  var2 = vh.K(var2, 70006554);
               } else {
                  var2 = 1139153800;
                  var2 = vh.J(var2, 1892308300);
               }

               switch (var2) {
                  case -251827133:
                  default:
                     return (boolean)(0);
                  case -251827132:
                     return as.n((boolean)((int)-1802028748L ^ true), var1.ordinal(), g(var0), var0.getBlock().getHardness(), var0.hasBlockEntity());
                  case -251827131:
                     fy.return nV.l(
                        (boolean)(0),
                        (boolean)(1),
                        (boolean)(0),
                        (boolean)((int)-103207238L ^ true),
                        (boolean)(0),
                        (boolean)((int)-207643035L ^ true)
                     );
               }
            case 10494857:
               throw null;
            case 10494858:
               return (boolean)(0);
            case 10494859:
            default:
               if (var0 != null) {
                  var2 = -1495152485;
                  var2 = vh.H(var2, -1097786163);
               } else {
                  var2 = 170571061;
                  var2 = vh.G(var2, 1702125754);
               }
               break;
            case 10494860:
               if (!var0.blocksMovement()) {
                  var2 = 170571061;
                  var2 = vh.I(var2, 867231806);
               } else {
                  var2 = Math.max(1620414528, -364647281) ^ 1614132168;
               }
         }
      }
   }

   private static boolean g(BlockState var0) {
      int var1 = 829636496 * 1656567155 * -1133882731 * 218407931
         + 738731015
         - (1568678215);

      while (true) {
         int var10000;
         switch (var1) {
            case 983645578:
               if (!var0.isOf(Blocks.RESPAWN_ANCHOR)) {
                  var1 = 1792337209;
                  var1 = vh.O(var1, 294522904);
               } else {
                  var1 = -1770713245;
                  var1 = vh.N(var1, 513223630);
               }
               continue;
            case 983645579:
               throw null;
            case 983645580:
               if (var0.isOf(Blocks.REINFORCED_DEEPSLATE)) {
                  var1 = (
                        (-1770713245) * (1717948597) - -184549033 - 2108504350
                           ^ 1485961919
                     )
                     - -1684623705;
               } else {
                  var1 = 953061479;
                  var1 = vh.P(var1, -830220912);
               }
               continue;
            case 983645581:
               var10000 = 0;
               var1 = 1206068779;
               var1 = vh.Q(var1, -1570755236);
               break;
            case 983645582:
               var10000 = 1;
               var1 = Math.max(1206068779, -2110065290) - -1973338528;
               break;
            case 983645583:
               if (!var0.isOf(Blocks.CRYING_OBSIDIAN)) {
                  var1 = -846307600;
                  var1 = vh.M(var1, -1423932768);
               } else {
                  var1 = (
                        -1770713245 * (1717948597) - -184549033 - (2108504350)
                           ^ 1485961919
                     )
                     - -1684623705;
               }
               continue;
            case 983645584:
            default:
               if (!var0.isOf(Blocks.OBSIDIAN)) {
                  var1 = -706609054 * (-1418736641)
                     + (-1170201483)
                     + (-72840430)
                     + -1580304790;
               } else {
                  var1 = (
                        -1770713245 * 1717948597 - -184549033 - (2108504350)
                           ^ 1485961919
                     )
                     - -1684623705;
               }
               continue;
         }

         switch (var1) {
            case -1115559989:
            default:
               return (boolean)var10000;
            case -1115559988:
               throw null;
         }
      }
   }

   public static boolean h(BlockState var0, BlockState var1) {
      int var4 = 833355455 ^ -2129911434 ^ -563478796;

      while (true) {
         switch (var4) {
            case 1859002681:
               return (boolean)(0);
            case 1859002682:
               boolean var2 = var1.isOf(var0.getBlock());
               if (!var2) {
                  var4 = -720972125;
                  var4 = vh.x(var4, -1856307504);
               } else {
                  var4 = -1490537369;
                  var4 = vh.w(var4, 392895655);
               }

               int var10000;
               label38:
               while (true) {
                  switch (var4) {
                     case 351068214:
                        var10000 = 1;
                        var4 = 1150311727 / (15)
                           - 763276690;
                        break label38;
                     case 351068215:
                        iO.q(
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1120403456),
                           Float.intBitsToFloat(1090519040)
                        );
                        bB.j(0, 100, (boolean)(0));
                     case 351068216:
                        var10000 = 0;
                        var4 = 1150311727 / 15
                           - 763276690;
                        break label38;
                     case 351068217:
                     default:
                        if (FluidWork.holdsWater(var0)) {
                           var4 = Math.max(
                                 (1943092961) + (-1902514755) + -1247997126,
                                 193321507
                              )
                              - (-157746707);
                        } else {
                           var4 = -1490537369;
                           var4 = vh.y(var4, -1796343488);
                        }
                  }
               }

               switch (var4) {
                  case -686589243:
                     gv.values();
                  case -686589242:
                  default:
                     int var3 = var10000;
                     return as.o((boolean)(1), (boolean)((int)1688230870L ^ true), var2, (boolean)var3);
               }
            case 1859002683:
               br.n(-1, 1);
            case 1859002684:
               if (!var1.isReplaceable()) {
                  var4 = 44774040;
                  var4 = vh.v(var4, 653863596);
               } else {
                  var4 = 1471447993;
                  var4 = vh.u(var4, 1312565996);
               }
               break;
            case 1859002685:
            default:
               if (var1 != null) {
                  var4 = 550299015 * 1617318295 / (11) ^ 1797333864;
               } else {
                  var4 = 44774040 / (7) + 808179335 + (1044427055);
               }
         }
      }
   }

   private boolean i(BlockPos var1) {
      int var13 = (781066256) + (2064645692) ^ 1478085894;

      while (true) {
         switch (var13) {
            case -242756791:
               if (this.g == null) {
                  var13 = Math.max(
                        Math.max(-1780238502, 1014549376) * 1100115673,
                        -1030407220
                     )
                     + (450786000)
                     + (336864433);
               } else {
                  var13 = 797725783 / 11 * -1377654753 ^ 941853983;
               }
               break;
            case -242756790:
            default:
               if (this.f != null) {
                  var13 = Math.max(
                        1394460486 * -1758329391 + 1288618929, -372396455
                     )
                     - (19332750);
               } else {
                  var13 = Math.max(Math.max(-1780238502, 1014549376) * 1100115673, -1030407220)
                     + 450786000
                     + (336864433);
               }
               break;
            case -242756789:
               throw null;
            case -242756788:
               int[] var2 = as.r(var1.getX(), var1.getY(), var1.getZ());
               Mutable var3 = new Mutable();
               int var4 = 0;
               var13 = -1288244741;
               var13 = vh.bB(var13, -1118856500);

               label148:
               while (true) {
                  BlockState var6;
                  FluidWork.Kind var7;
                  switch (var13) {
                     case -1887791866:
                        EventBus.pp$a4d8f9a5$logAction(Long.parseUnsignedLong("6c1giudmuu1nf", 32) ^ 7351584278459647695L);
                     case -1887791865:
                     default:
                        if (var4 < d.length) {
                           var13 = -150004885;
                           var13 = vh.bC(var13, 2090855747);
                        } else {
                           var13 = 1968907043 * 465967983 ^ -768575451;
                        }
                        continue;
                     case -1887791864:
                        return (boolean)((int)1061964829L ^ true);
                     case -1887791863:
                        int var5 = var4 * 3;
                        var3.set(var2[var5], var2[var5 + (1)], var2[var5 + 2]);
                        var6 = this.f.apply(var3);
                        var7 = FluidWork.activeKind(var6);
                        if (var7 == FluidWork.Kind.NONE) {
                           var13 = 161447736 / 11 * 350214707 - -344438684;
                        } else {
                           var13 = -1357606898 + (113855536)
                              ^ -394165924
                              ^ -687981766;
                        }
                  }

                  label146:
                  while (true) {
                     BlockState var8;
                     SchematicWork var9;
                     label125:
                     switch (var13) {
                        case -1952291240:
                           var8 = this.g.apply(var3);
                           if (var8 == null) {
                              var13 = -68107993;
                              var13 = vh.bF(var13, 1240899005);
                           } else {
                              var13 = 769778568;
                              var13 = vh.bE(var13, -602864549);
                           }

                           switch (var13) {
                              case -76294509:
                                 var9 = SchematicWork.classify(var6, var8);
                                 if (var8.isOf(Blocks.WATER)) {
                                    var13 = -1821027079;
                                    var13 = vh.bH(var13, 1451199899);
                                 } else {
                                    var13 = 2109470451;
                                    var13 = vh.bG(var13, -643327787);
                                 }
                                 break label125;
                              case -76294508:
                                 throw null;
                              case -76294507:
                              default:
                                 var13 = (-313767328)
                                       + (-2027757622)
                                       + -1709800990
                                       - -1672142644
                                    ^ -107811557;
                                 continue;
                           }
                        case -1952291239:
                           pc.e(
                              Double.longBitsToDouble(Long.parseUnsignedLong("8uihsnuno08ca", 32) ^ -3509926165601050230L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("27ut4l4vsq4rl", 32) ^ 2020889904632632181L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("btf19iumlfj6u", 32) ^ -101285260190823202L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6jb64bsejguc3", 32) ^ -3000307338944415357L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6svil3fhngg45", 32) ^ 5876728142033862789L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("frgeun9jruoek", 32) ^ -4784829711895273004L)
                           );
                           as.K(
                              (boolean)((int)-354585794L ^ true),
                              (boolean)(0),
                              (boolean)(0),
                              (boolean)((int)1100422432L ^ true)
                           );
                           var13 = -630144561;
                           var13 = vh.bz(var13, 623718720);
                           continue;
                        case -1952291238:
                        default:
                           var13 = -313767328;
                           var13 = vh.bD(var13, -1621461763);
                           continue;
                        case -1952291237:
                           var4++;
                           var13 = -1288244741;
                           var13 = vh.bP(var13, -1879559773);
                           continue label148;
                     }

                     int var10000;
                     label143:
                     while (true) {
                        switch (var13) {
                           case -125602611:
                              var10000 = 1;
                              var13 = 1806988355;
                              var13 = vh.bJ(var13, -1051741552);
                              break label143;
                           case -125602609:
                           default:
                              if (var8.getFluidState().isStill()) {
                                 var13 = (
                                       1798115902
                                          ^ 508210052
                                          ^ -1436230426
                                          ^ -614282126
                                    )
                                    - (-1984215907)
                                    + (2111639612);
                              } else {
                                 var13 = 2109470451;
                                 var13 = vh.bI(var13, -1901230516);
                              }
                              break;
                           case -125602608:
                              tM.e(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("flcoroblli9ca", 32) ^ -4232508700812040822L),
                                 6819,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("dt0n8hr53anru", 32) ^ -7024796768769056898L)
                              );
                              ly.m(
                                 2,
                                 -3,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("e098hm8elbc4q", 32) ^ -6914976296156680038L)
                              );
                           case -125602610:
                              var10000 = 0;
                              var13 = 1806988355;
                              var13 = vh.bK(var13, -917419590);
                              break label143;
                        }
                     }

                     int var10;
                     switch (var13) {
                        case 1848726492:
                           VisualBridge.aspectRatikF.n(1000, 15, 1, 5387);
                           return true;
                        case 1848726493:
                        default:
                           var10 = var10000;
                           if (var8.isOf(Blocks.LAVA)) {
                              var13 = (-101983362) - (1914589696) + -180127561
                                 ^ -1590824467;
                           } else {
                              var13 = (
                                       Math.max(1679457257 * (1842287133), 778224263)
                                          - 577266968
                                    )
                                    / (4)
                                 + (-650224512);
                           }
                     }

                     label138:
                     while (true) {
                        switch (var13) {
                           case -599985192:
                           default:
                              if (var8.getFluidState().isStill()) {
                                 var13 = -171410855;
                                 var13 = vh.bM(var13, -2106262872);
                              } else {
                                 var13 = 1679457257;
                                 var13 = vh.bL(var13, 1494561183);
                              }
                              break;
                           case -599985191:
                              eG.a();
                              gc.f(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5kj069tfgqqdt", 32) ^ 7326237631791851965L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("23pskml0k885l", 32) ^ -7055006785047617355L),
                                 0.0,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("pip0akj5miog", 32) ^ 5533552117242612496L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("57hbt5ji72op7", 32) ^ 1413142014852162343L)
                              );
                           case -599985190:
                              var10000 = 1;
                              var13 = Math.max((1840453901) + (-628502935), 598814324)
                                 + (565534515);
                              break label138;
                           case -599985189:
                              var10000 = 0;
                              var13 = Math.max((1840453901) + (-628502935), 598814324)
                                 + (565534515);
                              break label138;
                        }
                     }

                     while (true) {
                        switch (var13) {
                           case 1777485480:
                              kf.values();
                              var13 = ((-1800116397) / (6) ^ 1160217119)
                                 + (2088555218)
                                 - (574613031);
                              break;
                           case 1777485481:
                           default:
                              int var11 = var10000;
                              if (var8.contains(Properties.WATERLOGGED)) {
                                 var13 = 2061872186;
                                 var13 = vh.bN(var13, 592771398);
                              } else {
                                 var13 = Math.max(-1155493662, -1232138737) + -1933452925;
                              }

                              while (true) {
                                 switch (var13) {
                                    case 1206020708:
                                       jE.n(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5rct04mnfrfik", 32) ^ 7085182722494021204L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("220dp7mb94n0a", 32) ^ 2229766964695424010L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("fn7l6u3hqt4f9", 32) ^ -4935198688102411799L),
                                          true,
                                          1
                                       );
                                       iD.d(
                                          4,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("51ch5ivsnbern", 32) ^ 5814751403544263543L),
                                          1,
                                          -1
                                       );
                                    case 1206020711:
                                    default:
                                       if (Boolean.TRUE.equals(var8.get(Properties.WATERLOGGED))) {
                                          var13 = 1888884342 - 682863632;
                                       } else {
                                          var13 = Math.max(-1155493662, -1232138737) + -1933452925;
                                       }
                                       continue;
                                    case 1206020709:
                                       var10000 = 0;
                                       var13 = (
                                             Math.max(-38164464 - -640304172, -794429767)
                                                ^ 802412149
                                          )
                                          - 1259079766;
                                       break;
                                    case 1206020710:
                                       var10000 = 1;
                                       var13 = (
                                             Math.max(-38164464 - (-640304172), -794429767)
                                                ^ 802412149
                                          )
                                          - (1259079766);
                                 }

                                 switch (var13) {
                                    case -1054592526:
                                       x.c(-5);
                                       gn.e(
                                          2,
                                          2,
                                          (boolean)((int)-1168914546L ^ true),
                                          (boolean)((int)2060775068L ^ true),
                                          (boolean)((int)-883105266L ^ true),
                                          (boolean)((int)-794503800L ^ true),
                                          (boolean)(0),
                                          (boolean)(1),
                                          (boolean)(0),
                                          (boolean)((int)513631397L ^ true),
                                          (boolean)((int)281947395L ^ true),
                                          (boolean)(0),
                                          (boolean)((int)98407579L ^ true)
                                       );
                                    case -1054592525:
                                 }

                                 int var12 = var10000;
                                 if (as.s(var7.ordinal(), (boolean)((int)526167646L ^ true), (boolean)var10, (boolean)var11, (boolean)var12, var9.ordinal())) {
                                    var13 = -498186706;
                                    var13 = vh.bO(var13, 766682801);

                                    while (true) {
                                       switch (var13) {
                                          case -1138246871:
                                             my.E(
                                                0,
                                                Long.parseUnsignedLong("do5as7hq2gr50", 32) ^ -2588060996137882463L,
                                                Long.parseUnsignedLong("d4gjpsjk45rus", 32) ^ -3295937953225576483L,
                                                Long.parseUnsignedLong("5jlc3ohlfbrhp", 32) ^ 6473224919046286905L,
                                                Long.parseUnsignedLong("95t9eouhj0u6c", 32) ^ -7857322539906729180L,
                                                (boolean)(1)
                                             );
                                             var13 = 362275070;
                                             var13 = vh.bA(var13, -291226114);
                                             break;
                                          case -1138246870:
                                          default:
                                             return (boolean)(1);
                                       }
                                    }
                                 }

                                 var13 = (-313767328)
                                       + -2027757622
                                       + -1709800990
                                       - (-1672142644)
                                    ^ -107811557;
                                 continue label146;
                              }
                        }
                     }
                  }
               }
            case -242756787:
               return (boolean)((int)-1052563951L ^ true);
         }
      }
   }

   private boolean j(long var1) {
      int var7 = (819979775) + 309681393 + 1630568757;
      switch (var7) {
         case -1534737371:
         default:
            long var3 = this.k.getAsLong();
            Long var5 = this.l.get(var1);
            if (var5 != null) {
               var7 = Math.max(1570644983, -1542976105) + 1140402757;
            } else {
               var7 = Math.max(
                     Math.max((362928084) - 404706717, 1986806164)
                        * (-1530516649),
                     1874633302
                  )
                  - -836414436;
            }

            int var10000;
            switch (var7) {
               case -1583919558:
                  var10000 = 0;
                  var7 = -565968235;
                  var7 = vh.h(var7, 824308196);
                  break;
               case -1583919557:
                  throw null;
               case -1583919556:
               default:
                  var10000 = 1;
                  var7 = -565968235;
                  var7 = vh.g(var7, -634912143);
            }

            while (true) {
               long var10001;
               switch (var7) {
                  case -134447994:
                  default:
                     if (var5 != null) {
                        var7 = (-719250335) * 1970487485 * (-496405845) ^ 924720982;
                     } else {
                        var7 = -1061039911;
                        var7 = vh.i(var7, 31750296);
                     }
                     continue;
                  case -134447993:
                     InvUtils.swapBack();
                     jA.l(9);
                     return (boolean)((int)-1717921295L ^ true);
                  case -134447992:
                     var10001 = Long.parseUnsignedLong("33p3q14uqnq44", 32) ^ 3595132582656469124L;
                     var7 = -2040079294 - (-330232520) - 454662182 - -272970981
                        ^ 476546918
                        ^ -1286088322;
                     break;
                  case -134447991:
                     var10001 = var5;
                     var7 = (-2040079294)
                           - (-330232520)
                           - 454662182
                           - -272970981
                        ^ 476546918
                        ^ -1286088322;
               }

               int var6;
               switch (var7) {
                  case 544290256:
                     ln.l(
                        Double.longBitsToDouble(Long.parseUnsignedLong("96skruiuoh4h0", 32) ^ 6006847478459568672L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("31fc6p52jvfag", 32) ^ 8123797501854596432L)
                     );
                     return (boolean)(0);
                  case 544290257:
                  default:
                     var6 = as.t((boolean)var10000, var10001, var3, this.l.size());
                     if (var6 == 0) {
                        var7 = -2029473442;
                        var7 = vh.j(var7, -472777926);
                     } else {
                        var7 = (855457117) * (-91106881) ^ -1464469821;
                     }
               }

               while (true) {
                  switch (var7) {
                     case -184335456:
                        if (var6 == (2)) {
                           var7 = -1050107424;
                           var7 = vh.k(var7, -1843043452);
                        } else {
                           var7 = (-1917722544)
                              - (726448727)
                              + (-1547653844)
                              + -287477631;
                        }
                        continue;
                     case -184335455:
                     default:
                        return (boolean)((int)-702393683L ^ true);
                     case -184335454:
                        this.l.put(var1, var3);
                        var7 = 1526828114;
                        var7 = vh.o(var7, -1117861830);
                        continue;
                     case -184335453:
                        this.k(var3);
                        var7 = -1917722544;
                        var7 = vh.l(var7, 1448042200);
                        continue;
                     case -184335452:
                        throw null;
                     case -184335451:
                        return (boolean)((int)475394839L ^ true);
                     case -184335450:
                  }

                  if (this.l.size() < (4096)) {
                     var7 = 1716817294;
                     var7 = vh.n(var7, -1530379304);
                  } else {
                     var7 = 1526828114;
                     var7 = vh.m(var7, 1080952288);
                  }
               }
            }
         case -1534737370:
            return (boolean)(1);
      }
   }

   private void k(long var1) {
      int var12 = 683049484 * 754161915 + -60597841;
      ArrayList var3;
      int var4;
      switch (var12) {
         case -974128269:
         default:
            var3 = new ArrayList<>(this.l.entrySet());
            var4 = var3.size();
            if (var4 > 0) {
               var12 = (689880397 / (9) / 7 ^ -117380542)
                  + -990030540;
            } else {
               var12 = -415252182;
               var12 = vh.z(var12, -1179398326);
            }
            break;
         case -974128268:
            FluidWork.active();
            return;
      }

      label77:
      while (true) {
         switch (var12) {
            case -1096461756:
            default:
               if (var4 <= (8192)) {
                  var12 = -1533632879;
                  var12 = vh.A(var12, -1567239590);
               } else {
                  var12 = (-415252182) * 2120855277 * (431975303) - -1291537433;
               }
               break;
            case -1096461755:
               if (as.a()) {
                  var12 = ((-6695693) * 1187366779 ^ 855109094) / 16
                        + (969536656)
                     ^ -1936248752;
               } else {
                  var12 = -415252182;
                  var12 = vh.B(var12, -1615420079);
               }
               break;
            case -1096461754:
               az.i(
                  1,
                  0,
                  8,
                  -1,
                  10
               );
               iD.j(
                  (boolean)(0),
                  13,
                  100,
                  3,
                  0,
                  -3,
                  9,
                  Double.longBitsToDouble(Long.parseUnsignedLong("5vetl5v74dgdi", 32) ^ 2286620452749492658L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eh06q8lnfqntj", 32) ^ -1693113468141609037L),
                  -3,
                  -2,
                  2
               );
            case -1096461757:
               long[] var5 = new long[var4];
               int var6 = 0;
               var12 = -1066559661;
               var12 = vh.C(var12, -541710039);

               while (true) {
                  switch (var12) {
                     case -1852437540:
                        int[] var13 = as.u(var5, var1);
                        if (var13 != null) {
                           var12 = 2109841798;
                           var12 = vh.E(var12, 41367236);
                           switch (var12) {
                              case 426222177:
                              default:
                                 int[] var7 = var13;
                                 int var8 = var7.length;
                                 int var9 = 0;
                                 var12 = (-1640194790 + -1082104053) * 998925617
                                    - -1740800767
                                    + (-1738507110);

                                 label65:
                                 while (true) {
                                    switch (var12) {
                                       case 1189438382:
                                       default:
                                          if (var9 < var8) {
                                             var12 = 1708993118
                                                - -271219164
                                                + (1777535518)
                                                - 190405385
                                                + 1917063266;
                                          } else {
                                             var12 = -225695198;
                                             var12 = vh.F(var12, 692922820);
                                          }
                                          continue;
                                       case 1189438383:
                                          break label65;
                                       case 1189438384:
                                          return;
                                       case 1189438385:
                                    }

                                    int var10 = var7[var9];
                                    Entry var11 = (Entry)var3.get(var10);
                                    this.l.remove(var11.getKey(), var11.getValue());
                                    var9++;
                                    var12 = (-1640194790 + -1082104053) * 998925617
                                       - (-1740800767)
                                       + (-1738507110);
                                 }
                              case 426222178:
                           }

                           iu.c(Double.longBitsToDouble(Long.parseUnsignedLong("f29lh5d4q7q52", 32) ^ -5681659080404113246L));
                           return;
                        }

                        var12 = (-415252182) * 2120855277 * 431975303 - -1291537433;
                        continue label77;
                     case -1852437539:
                     default:
                        if (var6 < var4) {
                           var12 = Math.max(
                                    -779371387 / (10),
                                    793905129
                                 )
                                 / 9
                              - 1940649218;
                        } else {
                           var12 = (2118224737) + (-1203055486) ^ -1491446721;
                        }
                        break;
                     case -1852437538:
                        throw null;
                     case -1852437537:
                        var5[var6] = (Long)((Entry)var3.get(var6)).getValue();
                        var6++;
                        var12 = -1066559661;
                        var12 = vh.D(var12, 2119314370);
                  }
               }
            case -1096461753:
               this.l
                  .values()
                  .removeIf(
                     var2 -> (boolean)(var1 - var2 >= (Long.parseUnsignedLong("6uidll6oof8ei", 32) ^ 8019140376036380114L)
                        ? (int)-1812373311L ^ true
                        : (int)-1368313468L ^ true)
                  );
               return;
         }
      }
   }

   private void l(long var1, BlockPos var3) {
      int var4 = -47894052 + -2069673394 ^ -1309549284;

      while (true) {
         switch (var4) {
            case 809083184:
               return;
            case 809083186:
               return;
            case 809083187:
               ci.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f2ret85r6mruh", 32) ^ -3558444857323458607L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2qkkkklrtal87", 32) ^ -7880572959543962361L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f5nrsg4gp4qt7", 32) ^ -5582637794023281753L),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1073741824),
                  Double.longBitsToDouble(Long.parseUnsignedLong("duhgqf3g27df", 32) ^ 4114654895691341231L)
               );
            case 809083185:
               this.j = (boolean)(1);
               var4 = -253265353 + -1386151131 + (-1846467626);
               break;
            case 809083188:
               if (this.i.incrementAndGet() <= (4096)) {
                  var4 = 631384907;
                  var4 = vh.bR(var4, 718105613);
               } else {
                  var4 = (-742901147) / 3 ^ -1056650756;
               }
               break;
            case 809083189:
               this.h.add(var3.toImmutable());
               var4 = -253265353;
               var4 = vh.bS(var4, 896053087);
               break;
            case 809083190:
            default:
               if (!this.e.g(var1)) {
                  var4 = 1639067128;
                  var4 = vh.bQ(var4, 1592629352);
               } else {
                  var4 = ((-2114601861) - (1695012186)) * 1614700397
                        - 1432134057
                        - -61573597
                     ^ -1838927499;
               }
         }
      }
   }

   public List<BlockPos> m() {
      int var3 = (-237961520 - 292458917 ^ 143252533) + 705211845;

      while (true) {
         switch (var3) {
            case 318004959:
               ArrayList var1 = new ArrayList();
               var3 = 1463134488;
               var3 = vh.c(var3, 2111598765);

               label44:
               while (true) {
                  BlockPos var2;
                  switch (var3) {
                     case -2070052733:
                     default:
                        if ((var2 = this.h.poll()) != null) {
                           var3 = Math.max(-352450751, -417038697)
                              ^ 70127076
                              ^ 410373875;
                        } else {
                           var3 = 354390204;
                           var3 = vh.d(var3, -87769467);
                        }
                        break;
                     case -2070052732:
                        return null;
                  }

                  while (true) {
                     switch (var3) {
                        case -156908459:
                           qk.n(
                              Double.longBitsToDouble(Long.parseUnsignedLong("1l9drcfa96mie", 32) ^ 6521699772851771982L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("ahiongdedlhti", 32) ^ -7549414497390508110L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("79bnovp38lqg1", 32) ^ 3796245306908797441L)
                           );
                           ct.u(
                              0,
                              1,
                              1000,
                              6,
                              -1,
                              31
                           );
                        case -156908460:
                           this.j = (boolean)(0);
                           this.i.set(this.h.size());
                           return null;
                        case -156908458:
                        default:
                           var1.add(var2);
                           var3 = 1463134488;
                           var3 = vh.e(var3, 2051444660);
                           continue label44;
                        case -156908457:
                           return var1;
                        case -156908456:
                           this.i.addAndGet(-var1.size());
                           if (this.j) {
                              var3 = (-28006746)
                                 + -1509068328
                                 - (-1353464221)
                                 - (-26702393);
                           } else {
                              var3 = -1374871417;
                              var3 = vh.f(var3, 1602135190);
                           }
                     }
                  }
               }
            case 318004960:
               return List.of();
            case 318004961:
               if (!this.j) {
                  var3 = -495503610 - (-813508570);
               } else {
                  var3 = 49392777;
                  var3 = vh.b(var3, 1457163991);
               }
               break;
            case 318004962:
               de.values();
               var3 = 318636104;
               var3 = vh.a(var3, -1931624439);
               break;
            case 318004963:
            default:
               if (this.h.isEmpty()) {
                  var3 = Math.max(209565830 / (8), 245765850)
                     + 487958534
                     - 415719423;
               } else {
                  var3 = 49392777 / 16 ^ 316359703;
               }
         }
      }
   }

   static {
Direction[] var10000 = new Direction[5];
      var10000[0] = Direction.UP;
      var10000[1] = Direction.NORTH;
      var10000[2] = Direction.SOUTH;
      var10000[3] = Direction.WEST;
      var10000[4] = Direction.EAST;
      d = var10000;
   }

}
