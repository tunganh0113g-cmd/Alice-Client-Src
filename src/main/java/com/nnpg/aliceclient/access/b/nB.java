package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.render.Render2DContext;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;

public final class nB implements gs, BlockView {
   private PalettedContainer<BlockState>[] a;
   private int h;
   private int i;
   private final Map<BlockPos, BlockState> j = new HashMap<>();
   private final Set<BlockPos> k = new HashSet<>();
   private final IdentityHashMap<BlockState, Integer> l = new IdentityHashMap<>();
   private final int m;
   private final int n;
   private final int o;
   private final int p;
   private final int q;
   private final int r;
   private final int s;
   private int t;
   private boolean[] u;
   private int v;
   private int w;
   private int x;
   public static final int y = 256;
public int a() {
      return this.t;
   }

   private nB(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.m = var1;
      this.n = var2;
      this.o = var3;
      this.p = var4;
      this.q = var5;
      this.r = var6;
      this.s = var7;
   }

   public static nB b(Map<BlockPos, BlockState> var0, BlockPos var1, BlockPos var2) {
      nB var3 = new nB(var1.getX(), var1.getY(), var1.getZ(), var2.getX(), var2.getY(), var2.getZ(), var1.getY());
      var3.j.putAll(var0);
      return var3;
   }

   public static nB c(ClientWorld var0, BlockPos var1, BlockPos var2, int var3) {
      int var4 = 1513760360;
      var4 = gz.au(var4, -484161196);
      switch (var4) {
         case 706956879:
            ey.j(-1, 0);
            iD.a();
            return null;
         case 706956880:
         default:
            if (var2 == null) {
               var4 = (1723059634) + -558233863 + (-1015991174) + 1391008578
                  ^ -1615271178;
            } else {
               var4 = Math.max(
                     (-1051389903 + -1169206352) * 922076125, 508933990
                  )
                  - -1869037851
                  - -917755409;
            }

            List var10002;
            switch (var4) {
               case -999240047:
               default:
                  var10002 = List.of();
                  var4 = -1779286386;
                  var4 = gz.at(var4, -1803789996);
                  break;
               case -999240046:
                  var10002 = List.of(var2);
                  var4 = Math.max(
                        Math.max(
                           -1779286386 - 18282273 + (1481361476), -932072075
                        ),
                        -1736386253
                     )
                     + -1037496568;
                  break;
               case -999240045:
                  as.a();
                  return null;
            }

            switch (var4) {
               case -1353703752:
                  iD.l(1, -1, (boolean)((int)177107532L ^ true));
                  mu.h(
                     Long.parseUnsignedLong("c1l9fdehddob2", 32) ^ -4551679709048020627L,
                     Long.parseUnsignedLong("9bqenthum330l", 32) ^ -7644341481768907756L,
                     Long.parseUnsignedLong("ekerqr2snl19c", 32) ^ 1568524973965146835L
                  );
               case -1353703751:
               default:
                  return d(var0, var1, var10002, var3);
            }
      }
   }

   public static nB d(ClientWorld var0, BlockPos var1, List<BlockPos> var2, int var3) {
      return e(var0, var1, var2, var3, var3);
   }

   public static nB e(World var0, BlockPos var1, List<BlockPos> var2, int var3, int var4) {
      int var35 = 860994109;
      var35 = gz.t(var35, 1237357820);
      int var5;
      int var6;
      int var7;
      int var8;
      int var9;
      int var10;
      switch (var35) {
         case 120939422:
         default:
            var5 = var1.getX();
            var6 = var1.getX();
            var7 = var1.getY();
            var8 = var1.getY();
            var9 = var1.getZ();
            var10 = var1.getZ();
            if (var2 != null) {
               var35 = -2080301533;
               var35 = gz.w(var35, 434248231);
            } else {
               var35 = -2106746215;
               var35 = gz.v(var35, -991187402);
            }
            break;
         case 120939423:
            aA.e(
               1,
               0,
               4,
               0,
               (boolean)(1),
               100.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("97jg9d9514bkf", 32) ^ -3180093934763102577L),
               Double.longBitsToDouble(Long.parseUnsignedLong("24b1kekp14br1", 32) ^ 2462400774220689249L),
               (boolean)(0)
            );
            return null;
      }

      label295:
      while (true) {
         switch (var35) {
            case -2140705337:
            default:
               Iterator var46 = var2.iterator();
               var35 = -2006675116;
               var35 = gz.x(var35, 813669498);

               label293:
               while (true) {
                  switch (var35) {
                     case 85372692:
                        qY.g();
                     case 85372693:
                        break;
                     case 85372694:
                     default:
                        if (!var46.hasNext()) {
                           var35 = (-2106746215) * 1766541045 / 5
                                 + -2064353111
                              ^ -56116848;
                           continue label295;
                        }

                        var35 = Math.max(
                              Math.max((-1537747562) / 5, -1012762097),
                              1877782637
                           )
                           ^ 1794776952;
                        continue;
                  }

                  BlockPos var47 = (BlockPos)var46.next();
                  if (var47 == null) {
                     var35 = -1754698980 / 3 * (433400115) ^ 1638825366;
                  } else {
                     var35 = 791850105;
                     var35 = gz.y(var35, 720792797);
                  }

                  while (true) {
                     switch (var35) {
                        case -1764389568:
                           if (var47.getX() < var5) {
                              var35 = 567664637;
                              var35 = gz.A(var35, 359748384);
                           } else {
                              var35 = Math.max((19510937) / 6, 304319934)
                                 + (-2068709499);
                           }
                           break;
                        case -1764389567:
                           var5 = var47.getX();
                           var35 = Math.max(19510937 / 6, 304319934)
                              + (-2068709499);
                           break;
                        case -1764389566:
                           if (var47.getY() < var7) {
                              var35 = Math.max(
                                    -113160234 - (834645773) - (-326567487),
                                    -1307042951
                                 )
                                 - 1143151035;
                           } else {
                              var35 = Math.max(590495416, -1386374025)
                                    / 7
                                    * (-1751289977)
                                 + 1445412441
                                 + 1488933943;
                           }
                           break;
                        case -1764389565:
                           if (var47.getX() > var6) {
                              var35 = Math.max(
                                    (1819291971 - -1417009389 ^ -1101904727)
                                       + (638946886),
                                    -706898575
                                 )
                                 + (-1057490979);
                           } else {
                              var35 = 1270493187;
                              var35 = gz.B(var35, 640211563);
                           }
                           break;
                        case -1764389564:
                           var35 = -2006675116;
                           var35 = gz.J(var35, -1104360368);
                           continue label293;
                        case -1764389563:
                           var10 = var47.getZ();
                           var35 = 1230051110;
                           var35 = gz.I(var35, -972623294);
                           break;
                        case -1764389562:
                           if (var47.getZ() > var10) {
                              var35 = -367532389;
                              var35 = gz.H(var35, -1379720073);
                           } else {
                              var35 = 1230051110;
                              var35 = gz.G(var35, 2109877454);
                           }
                           break;
                        case -1764389561:
                           var9 = var47.getZ();
                           var35 = -1289746169 - 1376437657 ^ -138359256;
                           break;
                        case -1764389560:
                           if (var47.getY() > var8) {
                              var35 = ((1362212584) + 2021020544)
                                    * 65781105
                                    * (1543588665)
                                 + (1061436068);
                           } else {
                              var35 = 263806688;
                              var35 = gz.D(var35, 1909566991);
                           }
                           break;
                        case -1764389559:
                           if (var47.getZ() < var9) {
                              var35 = (-435598007) * -481377971 ^ -308557134;
                           } else {
                              var35 = -1876907248;
                              var35 = gz.F(var35, 2145685274);
                           }
                           break;
                        case -1764389557:
                           VelocityPlusPlusBridge.shouldCancelExplosionVelocity();
                        case -1764389558:
                        default:
                           var35 = -2006675116;
                           var35 = gz.z(var35, 1211309664);
                           continue label293;
                        case -1764389556:
                           var8 = var47.getY();
                           var35 = 263806688;
                           var35 = gz.E(var35, 508992192);
                           break;
                        case -1764389555:
                           var7 = var47.getY();
                           var35 = 590495416;
                           var35 = gz.C(var35, 2144518996);
                           break;
                        case -1764389554:
                           var6 = var47.getX();
                           var35 = 1270493187 - -386308221 - (-873776322);
                     }
                  }
               }
            case -2140705336:
               pa.m(
                  1.0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ibc5va7u0sei", 32) ^ -6422830182358289966L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6dol8o8ovvf0g", 32) ^ -2804994065882432496L)
               );
               var35 = -843738620;
               var35 = gz.o(var35, -1919299085);
               break;
            case -2140705335:
               var5 = Math.max(var5, var1.getX() - 256);
               var6 = Math.min(var6, var1.getX() + (256));
               var9 = Math.max(var9, var1.getZ() - 256);
               var10 = Math.min(var10, var1.getZ() + 256);
               var5 -= var3;
               var6 += var3;
               var7 = Math.max(var0.getBottomY(), var7 - var4);
               var8 = Math.min(var0.getTopYInclusive(), var8 + var4);
               var9 -= var3;
               var10 += var3;
               nB var11 = new nB(var5, var7, var9, var6, var8, var10, var0.getBottomY());
               int var12 = ChunkSectionPos.getSectionCoord(var5);
               int var13 = ChunkSectionPos.getSectionCoord(var6);
               int var14 = ChunkSectionPos.getSectionCoord(var7);
               int var15 = ChunkSectionPos.getSectionCoord(var8);
               int var16 = ChunkSectionPos.getSectionCoord(var9);
               int var17 = ChunkSectionPos.getSectionCoord(var10);
               var11.v = var12;
               var11.w = var16;
               var11.x = var17 - var16 + (1);
               var11.u = new boolean[(var13 - var12 + (1)) * var11.x];
               var11.h = var14;
               var11.i = var15 - var14 + (1);
               PalettedContainer[] var18 = new PalettedContainer[var11.u.length * var11.i];
               var11.a = var18;
               int var19 = var12;
               var35 = 1519738866;
               var35 = gz.K(var35, 1013516279);

               label273:
               while (true) {
                  int var20;
                  switch (var35) {
                     case -965605815:
                        GrimCombatCoordinator.tryCloseMovedEpochForEmergencyOffhandSwaua.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3vc6lngpj47sh", 32) ^ 9193207743659515793L),
                           10.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("a8g1u1jf1pp8u", 32) ^ -7228209176942680802L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("f1ml748fh385j", 32) ^ 5709059242637500595L),
                           2.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("5j1tpplopivmr", 32) ^ 6451329283256843995L)
                        );
                        return null;
                     case -965605814:
                     default:
                        if (var19 <= var13) {
                           var35 = Math.max(497694471, -495165501) / (7)
                              + 1960081793
                              - (-391394540)
                              - -906785941;
                        } else {
                           var35 = Math.max(
                                    (-616358231) + -2055092045 ^ 614055315,
                                    -1813715945
                                 )
                                 / 3
                              - 1347928740;
                        }
                        continue;
                     case -965605813:
                        return var11;
                     case -965605812:
                        var20 = var16;
                        var35 = 2005793102;
                        var35 = gz.L(var35, 71248333);
                  }

                  label271:
                  while (true) {
                     switch (var35) {
                        case 213890547:
                           var11.u[(var19 - var12) * var11.x + (var20 - var16)] = (boolean)(1);
                           WorldChunk var21 = var0.getChunk(var19, var20);
                           ChunkSection[] var22 = var21.getSectionArray();
                           int var23 = var14;
                           var35 = -2095963120 + (1747974679) ^ -1384316607;

                           label265:
                           while (true) {
                              int var24;
                              switch (var35) {
                                 case 1178541924:
                                    var24 = var21.getSectionIndex(ChunkSectionPos.getBlockCoord(var23));
                                    if (var24 >= 0) {
                                       var35 = -140196969 + 1991189092 - 2094284275;
                                    } else {
                                       var35 = 1703031701;
                                       var35 = gz.O(var35, -659432136);
                                    }
                                    break;
                                 case 1178541925:
                                    dP.u(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6ku8grkv342u1", 32) ^ -6169631472103584831L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4i4kh98v5tb78", 32) ^ 8566569189272104168L)
                                    );
                                    var35 = -1851368323;
                                    var35 = gz.p(var35, -1385819795);
                                    continue;
                                 case 1178541926:
                                 default:
                                    if (var23 > var15) {
                                       var35 = Math.max(
                                             1493199655 / 4 - -710361228, 375488296
                                          )
                                          - 869770593;
                                       continue label271;
                                    }

                                    var35 = Math.max(350838046, -1720428382)
                                       - (-696504889)
                                       + 131198989;
                                    continue;
                              }

                              label263:
                              while (true) {
                                 switch (var35) {
                                    case -243292152:
                                    default:
                                       if (var24 >= var22.length) {
                                          var35 = (Math.max(-115122732, -671511281) + 1685958883)
                                                / (12)
                                             + 363674378
                                             + -737869540;
                                       } else {
                                          var35 = -958429000;
                                          var35 = gz.P(var35, -129723426);
                                       }
                                       break;
                                    case -243292151:
                                       throw null;
                                    case -243292150:
                                       var35 = 1703031701;
                                       var35 = gz.Q(var35, 1448735949);
                                       break;
                                    case -243292149:
                                       ChunkSection var25 = var22[var24];
                                       if (var25 == null) {
                                          var35 = 1703031701 * 1421084963 + 1411276205;
                                          break;
                                       } else {
                                          var35 = (-1246511542) / 5 + 565056165 + (-1863146336);

                                          while (true) {
                                             switch (var35) {
                                                case -1547392479:
                                                default:
                                                   if (var25.isEmpty()) {
                                                      var35 = -1827837600;
                                                      var35 = gz.R(var35, 832623372);
                                                   } else {
                                                      var35 = (-127864999)
                                                            * 861885243
                                                            * (-1430935543)
                                                         + (-1317566073);
                                                   }
                                                   break;
                                                case -1547392478:
                                                   int var26 = ChunkSectionPos.getBlockCoord(var19);
                                                   int var27 = ChunkSectionPos.getBlockCoord(var23);
                                                   int var28 = ChunkSectionPos.getBlockCoord(var20);
                                                   var11.a[var11.g(var26, var27, var28)] = var25.getBlockStateContainer().copy();
                                                   var11.t += 1;
                                                   if (var0 instanceof ClientWorld) {
                                                      var35 = 287327929;
                                                      var35 = gz.S(var35, -1342726199);
                                                      switch (var35) {
                                                         case 854667418:
                                                            throw null;
                                                         case 854667419:
                                                      }

                                                      ClientWorld var29 = (ClientWorld)var0;
                                                      if (!var25.hasAny(nB::f)) {
                                                         var35 = 1703031701;
                                                         var35 = gz.T(var35, 204243282);
                                                         continue label263;
                                                      }

                                                      var35 = (1714123342)
                                                         - -1280040928
                                                         - (-1852588579)
                                                         + (-1905019132);
                                                      switch (var35) {
                                                         case -1353233579:
                                                         default:
                                                            int var30 = 0;
                                                            var35 = -1900087079;
                                                            var35 = gz.U(var35, -224426139);

                                                            label253:
                                                            while (true) {
                                                               switch (var35) {
                                                                  case -1880990789:
                                                                     int var31 = 0;
                                                                     var35 = Math.max(
                                                                              Math.max(-636495514, 1277590438),
                                                                              535070243
                                                                           )
                                                                           + -2038721915
                                                                        ^ 908685405;

                                                                     label250:
                                                                     while (true) {
                                                                        switch (var35) {
                                                                           case -460620171:
                                                                              throw null;
                                                                           case -460620170:
                                                                           default:
                                                                              if (var31 < 16) {
                                                                                 var35 = -180182110;
                                                                                 var35 = gz.Y(var35, 1321516081);
                                                                              } else {
                                                                                 var35 = 427452290;
                                                                                 var35 = gz.X(var35, -208990489);
                                                                              }
                                                                              continue;
                                                                           case -460620169:
                                                                              var30++;
                                                                              var35 = -1900087079;
                                                                              var35 = gz.s(var35, -1050398456);
                                                                              continue label253;
                                                                           case -460620168:
                                                                        }

                                                                        int var32 = 0;
                                                                        var35 = Math.max(
                                                                              2057432014
                                                                                 * (-242131467)
                                                                                 * (-115755593),
                                                                              -213950235
                                                                           )
                                                                           + 594472413;

                                                                        label247:
                                                                        while (true) {
                                                                           BlockState var33;
                                                                           switch (var35) {
                                                                              case 877188357:
                                                                                 var33 = var25.getBlockState(var30, var31, var32);
                                                                                 if (!f(var33)) {
                                                                                    var35 = (-1212216699 - (-1322765929))
                                                                                          / (6)
                                                                                          * -1755066669
                                                                                       - (1393723217);
                                                                                 } else {
                                                                                    var35 = 1218188516;
                                                                                    var35 = gz.aa(var35, 1389744499);
                                                                                 }
                                                                                 break;
                                                                              case 877188358:
                                                                                 var31++;
                                                                                 var35 = -636495514;
                                                                                 var35 = gz.r(var35, 1676467995);
                                                                                 continue label250;
                                                                              case 877188359:
                                                                              default:
                                                                                 if (var32 < (16)) {
                                                                                    var35 = Math.max(
                                                                                             1476868007
                                                                                                / 2
                                                                                                * (-2143601575),
                                                                                             -694462170
                                                                                          )
                                                                                          / (5)
                                                                                       ^ -1007649173;
                                                                                 } else {
                                                                                    var35 = 143826502;
                                                                                    var35 = gz.Z(var35, 1678036593);
                                                                                 }
                                                                                 continue;
                                                                              case 877188360:
                                                                                 ai.s(
                                                                                    -1,
                                                                                    0,
                                                                                    -1,
                                                                                    16,
                                                                                    (boolean)((int)-1283769394L ^ true),
                                                                                    -5,
                                                                                    (boolean)(0),
                                                                                    11,
                                                                                    2,
                                                                                    (boolean)(0),
                                                                                    0
                                                                                 );
                                                                                 CrystalAuraPlusPlusContract.hvhTarget();
                                                                                 var35 = -1175260318;
                                                                                 var35 = gz.u(var35, 1537632101);
                                                                                 continue;
                                                                           }

                                                                           while (true) {
                                                                              switch (var35) {
                                                                                 case -875387181:
                                                                                    var32++;
                                                                                    var35 = Math.max(
                                                                                          2057432014
                                                                                             * -242131467
                                                                                             * (-115755593),
                                                                                          -213950235
                                                                                       )
                                                                                       + (594472413);
                                                                                    continue label247;
                                                                                 case -875387180:
                                                                                 default:
                                                                                    var35 = 2850158 / 5
                                                                                       ^ -874900356;
                                                                                    break;
                                                                                 case -875387178:
                                                                                    dq.c(-1);
                                                                                 case -875387179:
                                                                                    BlockPos var34 = new BlockPos(var26 + var30, var27 + var31, var28 + var32);
                                                                                    if (cd.b(var29, var34, var33)) {
                                                                                       var35 = -1103934374;
                                                                                       var35 = gz.ab(var35, 1459511887);
                                                                                       switch (var35) {
                                                                                          case -1093615884:
                                                                                          default:
                                                                                             var11.k.add(var34);
                                                                                             var35 = 48156567;
                                                                                             var35 = gz.q(var35, -121060309);
                                                                                             break;
                                                                                          case -1093615883:
                                                                                             return null;
                                                                                       }
                                                                                    } else {
                                                                                       var35 = 2850158
                                                                                             / (5)
                                                                                          ^ -874900356;
                                                                                    }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  case -1880990788:
                                                                  default:
                                                                     if (var30 >= 16) {
                                                                        var35 = 1703031701;
                                                                        var35 = gz.V(var35, 1962865701);
                                                                        continue label263;
                                                                     }

                                                                     var35 = 368997420;
                                                                     var35 = gz.W(var35, -907204876);
                                                                     break;
                                                                  case -1880990787:
                                                                     throw null;
                                                               }
                                                            }
                                                         case -1353233578:
                                                            return null;
                                                      }
                                                   }

                                                   var35 = 1703031701 * (1421084963) + 1411276205;
                                                   continue label263;
                                                case -1547392477:
                                                   dq.l(
                                                      16,
                                                      3,
                                                      255,
                                                      10,
                                                      -0.5,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("8bo48vp4lkc5t", 32) ^ -5039377357293866819L)
                                                   );
                                                case -1547392476:
                                                   var35 = 1703031701 * 1421084963 + 1411276205;
                                                   continue label263;
                                             }
                                          }
                                       }
                                    case -243292148:
                                       var23++;
                                       var35 = (-2095963120) + 1747974679 ^ -1384316607;
                                       continue label265;
                                 }
                              }
                           }
                        case 213890548:
                           var20++;
                           var35 = Math.max(2005793102 * 1593697135, 1024385539) ^ 833705974;
                           break;
                        case 213890549:
                        default:
                           if (var20 <= var17) {
                              var35 = -948782635;
                              var35 = gz.M(var35, -1718613923);
                           } else {
                              var35 = -272869139
                                    / 11
                                    * -1633255375
                                 + -362322956;
                           }
                           break;
                        case 213890550:
                           if (!var0.isChunkLoaded(var19, var20)) {
                              var35 = 28987772;
                              var35 = gz.N(var35, 17065789);
                           } else {
                              var35 = 1326245925 * (-790692975) * -1242357135
                                 - (1486705458);
                           }
                           break;
                        case 213890551:
                           var19++;
                           var35 = (1519738866) - (-1062903693) ^ 1604188469;
                           continue label273;
                        case 213890552:
                           throw null;
                        case 213890553:
                           var35 = Math.max(1493199655 / 4 - -710361228, 375488296)
                              - (869770593);
                     }
                  }
               }
         }
      }
   }

   private static boolean f(BlockState var0) {
      int var1 = 2043933638;
      var1 = gz.an(var1, 391618186);

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case 1558567884:
               if (var0.isOf(Blocks.MOVING_PISTON)) {
                  var1 = -493576289;
                  var1 = gz.ak(var1, 2030367712);
               } else {
                  var1 = -1377551037;
                  var1 = gz.aj(var1, 1133231624);
               }
               break;
            case 1558567885:
               var10000 = 1;
               var1 = 719998106;
               var1 = gz.al(var1, 194967005);
               break label30;
            case 1558567886:
            default:
               if (!(var0.getBlock() instanceof PistonBlock)) {
                  var1 = -151378290;
                  var1 = gz.ah(var1, 717913934);
               } else {
                  var1 = -493576289;
                  var1 = gz.ag(var1, -93594740);
               }
               break;
            case 1558567887:
               cg.p(10);
               as.H((boolean)((int)576679843L ^ true), (boolean)((int)1214517279L ^ true), (boolean)((int)1349136043L ^ true));
            case 1558567883:
               var10000 = 0;
               var1 = 719998106;
               var1 = gz.am(var1, 1779635872);
               break label30;
            case 1558567888:
               if (!var0.isOf(Blocks.PISTON_HEAD)) {
                  var1 = Math.max(-1972572211 - 871674199, -2033786811)
                     ^ 178120122;
               } else {
                  var1 = -493576289;
                  var1 = gz.ai(var1, 1957334622);
               }
         }
      }

      switch (var1) {
         case 1093733204:
         default:
            return (boolean)var10000;
         case 1093733205:
            throw null;
      }
   }

   private int g(int var1, int var2, int var3) {
      return (((var1 >> 4) - this.v) * this.x + ((var3 >> (4)) - this.w)) * this.i
         + ((var2 >> 4) - this.h);
   }

   public boolean h(BlockPos var1) {
      return this.isOutside(var1.getX(), var1.getY(), var1.getZ());
   }

   @Override
   public boolean isOutside(int var1, int var2, int var3) {
      int var4 = Math.max(632016047, -1183159899) + (-620281967) ^ -225642765;

      while (true) {
         int var10000;
         switch (var4) {
            case -230688081:
               var10000 = 0;
               var4 = -1674278128;
               var4 = gz.j(var4, -788871317);
               break;
            case -230688080:
               if (var3 > this.r) {
                  var4 = (1460546205) + (-1483003314) ^ 211201617;
               } else {
                  var4 = 80524978;
                  var4 = gz.g(var4, -1357969088);
               }
               continue;
            case -230688079:
               if (var2 <= this.q) {
                  var4 = ((-950092656) / 6 ^ 281296082 ^ -830462815)
                     + (-915134390);
               } else {
                  var4 = 1460546205;
                  var4 = gz.e(var4, -207552591);
               }
               continue;
            case -230688078:
               dt.d();
               Commands.get();
               var4 = Math.max(-1402408338 * 1732895243, -1058902917) ^ 777983218;
               continue;
            case -230688077:
            default:
               if (var1 >= this.m) {
                  var4 = ((679098937 - (1834938268)) * (-2110127751) ^ 186535610)
                        * (1867364365)
                     + 2128169076;
               } else {
                  var4 = 1460546205;
                  var4 = gz.b(var4, 319872796);
               }
               continue;
            case -230688076:
               if (this.u != null) {
                  var4 = 1017967743 + 1331618209 ^ 2117348505;
               } else {
                  var4 = (979754108) + (1842762703) + 1241762404;
               }
               continue;
            case -230688075:
               if (var3 >= this.o) {
                  var4 = Math.max(
                        (356195757) * (210899809) / (15) / (5),
                        1655956508
                     )
                     - (1886644588);
               } else {
                  var4 = 1460546205;
                  var4 = gz.f(var4, 1965023228);
               }
               continue;
            case -230688074:
               var10000 = 1;
               var4 = -1674278128;
               var4 = gz.i(var4, -1547786207);
               break;
            case -230688073:
               if (var1 <= this.p) {
                  var4 = Math.max(
                        1965891318 ^ -1325085864 ^ 714854891 ^ 656163584,
                        -71045859
                     )
                     ^ 167516069;
               } else {
                  var4 = 1460546205;
                  var4 = gz.c(var4, 1706914136);
               }
               continue;
            case -230688072:
               if (var2 >= this.n) {
                  var4 = 1172345041 ^ 544097221 ^ -1749997147;
               } else {
                  var4 = 1460546205;
                  var4 = gz.d(var4, -665552042);
               }
               continue;
            case -230688071:
               if (!this.u[((var1 >> 4) - this.v) * this.x + ((var3 >> 4) - this.w)]) {
                  var4 = (
                        Math.max(39840003 ^ 341869835, 1536101875)
                           ^ 1441608703
                     )
                     - (472007510);
               } else {
                  var4 = 979754108;
                  var4 = gz.h(var4, -1745473057);
               }
               continue;
            case -230688070:
               return (boolean)(1);
         }

         while (true) {
            switch (var4) {
               case 656095101:
               default:
                  return (boolean)var10000;
               case 656095102:
                  ej.a();
                  rb.a();
                  var4 = 410818802;
                  var4 = gz.a(var4, 2004261347);
            }
         }
      }
   }

   @Override
   public int[] bounds() {
      int[] var10000 = new int[6];
      var10000[0] = this.m;
      var10000[1] = this.n;
      var10000[2] = this.o;
      var10000[3] = this.p;
      var10000[4] = this.q;
      var10000[5] = this.r;
      return var10000;
   }

   public BlockState i(int var1, int var2, int var3) {
      int var5 = -2025484825;
      var5 = gz.az(var5, 920948998);

      while (true) {
         switch (var5) {
            case 1478627567:
            default:
               if (!this.j.isEmpty()) {
                  var5 = (
                        ((266810936) / (9) ^ -1182161719) - -871811850
                           ^ 1733408946
                     )
                     + (-854810940);
               } else {
                  var5 = 1010531282;
                  var5 = gz.av(var5, -1929245172);
               }
               break;
            case 1478627568:
               PalettedContainer var6 = this.a[this.g(var1, var2, var3)];
               if (var6 == null) {
                  var5 = -1702957083;
                  var5 = gz.ay(var5, 967866622);
               } else {
                  var5 = Math.max(
                        ((-546067242) + 207706824) / (11), -1964974874
                     )
                     ^ 1904033655;
               }

               while (true) {
                  switch (var5) {
                     case -1890083603:
                        return (BlockState)var6.get(
                           var1 & (15), var2 & 15, var3 & (15)
                        );
                     case -1890083602:
                     default:
                        return null;
                     case -1890083601:
                        tj.j(1, 4);
                        dY.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("ett96our04js4", 32) ^ -3385256905705107580L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("94869lb506k15", 32) ^ -7917106409546493915L),
                           1000,
                           Double.longBitsToDouble(Long.parseUnsignedLong("ecuo3r7qie2qm", 32) ^ 6452255125794130774L)
                        );
                        var5 = -221864872 + (1862536356) + (-1447396089);
                  }
               }
            case 1478627569:
               if (this.a != null) {
                  var5 = 1657429900 / 10 * (-838974561) - -519632836;
               } else {
                  var5 = 651973856;
                  var5 = gz.aw(var5, 32963969);
               }
               break;
            case 1478627570:
               BlockState var4 = this.j.get(new BlockPos(var1, var2, var3));
               if (var4 != null) {
                  var5 = (587147165 ^ -1139681216 ^ 744617030)
                        * (401851649)
                        / 12
                     ^ -1886335383;
                  switch (var5) {
                     case 1986466384:
                        throw null;
                     case 1986466385:
                     default:
                        return var4;
                  }
               }

               var5 = 1010531282 - (331893399) + (594758202) - (1246458767)
                  ^ 1505302295;
               break;
            case 1478627571:
               if (var2 < this.s) {
                  var5 = 651973856;
                  var5 = gz.ax(var5, -794690010);
               } else {
                  var5 = Math.max(1743551706, -2104391376) ^ 1070492714;
               }
               break;
            case 1478627572:
               return null;
            case 1478627573:
               ed.d(Double.longBitsToDouble(Long.parseUnsignedLong("1gh15cvf53t4c", 32) ^ 2860952791328879756L));
               qk.k(Double.longBitsToDouble(Long.parseUnsignedLong("f87g4dvii3cbv", 32) ^ -3752056560920972929L));
               var5 = (1498325150 + 82507079) / 9
                  - 902356510
                  - 541438045;
               break;
            case 1478627574:
               if (!this.isOutside(var1, var2, var3)) {
                  var5 = Math.max(-1309950668, 148261648) / 10
                     + 1463801407;
               } else {
                  var5 = (651973856) - (-1568288618) - (741634902);
               }
         }
      }
   }

   public BlockState j(BlockPos var1) {
      return this.i(var1.getX(), var1.getY(), var1.getZ());
   }

   public BlockState getBlockState(BlockPos pos) {
      int var3 = (1364845595) + (225290473) - (-1533945633);
      switch (var3) {
         case -1170885595:
         default:
            BlockState var2 = this.j(pos);
            if (var2 == null) {
               var3 = -713421162;
               var3 = gz.aM(var3, 180004545);
            } else {
               var3 = (1499605401 - 759365744 ^ -1874735658)
                     / 12
                     * -365495119
                  ^ -1750179105;
            }

            BlockState var10000;
            switch (var3) {
               case -26291427:
               default:
                  var10000 = Blocks.AIR.getDefaultState();
                  var3 = 736471516;
                  var3 = gz.aN(var3, 382127138);
                  break;
               case -26291426:
                  return null;
               case -26291425:
                  var10000 = var2;
                  var3 = 736471516;
                  var3 = gz.aO(var3, 1395032379);
            }

            while (true) {
               switch (var3) {
                  case -2094072170:
                  default:
                     return var10000;
                  case -2094072169:
                     my.d(
                        -1,
                        2,
                        64,
                        0,
                        100,
                        1,
                        0
                     );
                     aX.d(Float.intBitsToFloat(1073741824));
                     var3 = 1678165595;
                     var3 = gz.aL(var3, -2074770748);
               }
            }
         case -1170885594:
            return null;
      }
   }

   public FluidState getFluidState(BlockPos pos) {
      return this.getBlockState(pos).getFluidState();
   }

   public BlockEntity getBlockEntity(BlockPos pos) {
      return null;
   }

   public int getHeight() {
      return this.q - this.s + 1;
   }

   public int getBottomY() {
      return this.s;
   }

   public boolean k(int var1, int var2, int var3) {
      int var5 = 1070262786;
      var5 = gz.bI(var5, -1151188662);
      BlockState var4;
      switch (var5) {
         case 1403854062:
            return oY.d(-1);
         case 1403854063:
         default:
            var4 = this.i(var1, var2, var3);
            if (var4 != null) {
               var5 = 2133567646;
               var5 = gz.bG(var5, 1491486736);
            } else {
               var5 = -49206296;
               var5 = gz.bF(var5, -126027709);
            }
      }

      int var10000;
      label32:
      while (true) {
         switch (var5) {
            case 422730520:
               var10000 = 0;
               var5 = ((1146101191) - (960911836) ^ -1158815334) + -1944882837;
               break label32;
            case 422730521:
            default:
               if (var4.isAir()) {
                  var5 = 651092685 + (-228362162);
               } else {
                  var5 = (851665665 ^ -451234777 ^ -922207447) - (94343415);
               }
               break;
            case 422730522:
               dq.p(
                  1,
                  0,
                  0,
                  1,
                  0,
                  5,
                  0
               );
               iC.j(1, 0, 0, 1000);
               var5 = -1539262799;
               var5 = gz.bD(var5, -903398907);
               break;
            case 422730523:
               var10000 = 1;
               var5 = 1146101191;
               var5 = gz.bH(var5, -1636367886);
               break label32;
         }
      }

      while (true) {
         switch (var5) {
            case 1039635420:
            default:
               return (boolean)var10000;
            case 1039635421:
               gD.Y(Double.longBitsToDouble(Long.parseUnsignedLong("ap2f35bfgmm37", 32) ^ -1392206936517420953L), (boolean)(0));
               dz.x(-2146, 13, 0);
               var5 = -1770377254;
               var5 = gz.bE(var5, 1911563623);
         }
      }
   }

   @Override
   public boolean passable(int var1, int var2, int var3) {
      int var5 = -542103396;
      var5 = gz.bC(var5, 1718816421);
      switch (var5) {
         case -1477863113:
            he.b();
            gt.f(
               (boolean)(0),
               (boolean)(0),
               (boolean)((int)1715803990L ^ true),
               (boolean)(0),
               (boolean)(0),
               (boolean)(0)
            );
            return (boolean)((int)1774494923L ^ true);
         case -1477863112:
         default:
            BlockState var4 = this.i(var1, var2, var3);
            if (var4 == null) {
               var5 = -307635535;
               var5 = gz.bz(var5, 1073469662);
            } else {
               var5 = Math.max((-1764314837) * 754581279, 1717335441)
                     / (10)
                  ^ -871196123;
            }

            while (true) {
               switch (var5) {
                  case -970004467:
                     if (var4.isAir()) {
                        var5 = 1317242419;
                        var5 = gz.bB(var5, 720552663);
                     } else {
                        var5 = -1017389737;
                        var5 = gz.bA(var5, 2015332391);
                     }
                     break;
                  case -970004466:
                     return var4.getCollisionShape(this, new BlockPos(var1, var2, var3)).isEmpty();
                  case -970004465:
                     eT.C(
                        -1,
                        (boolean)((int)2041872979L ^ true),
                        (boolean)((int)-1999214180L ^ true),
                        (boolean)((int)-1230112970L ^ true),
                        (boolean)(0),
                        (boolean)((int)-449775313L ^ true)
                     );
                     bB.j(11, 3, (boolean)(0));
                     return (boolean)((int)511716733L ^ true);
                  case -970004464:
                     return (boolean)(1);
                  case -970004463:
                  default:
                     return (boolean)((int)-1253154252L ^ true);
               }
            }
      }
   }

   @Override
   public boolean standable(int var1, int var2, int var3) {
      int var6 = 1433271597 + (-166541);
      BlockState var4;
      switch (var6) {
         case 1433105055:
            return (boolean)((int)-97842298L ^ true);
         case 1433105056:
         default:
            var4 = this.i(var1, var2, var3);
            if (var4 != null) {
               var6 = -803787016;
               var6 = gz.bK(var6, -1338317713);
            } else {
               var6 = -408301417;
               var6 = gz.bJ(var6, -2051200901);
            }
      }

      while (true) {
         switch (var6) {
            case -1392387513:
               if (n(var4)) {
                  var6 = -238171801;
                  var6 = gz.bM(var6, 1613467885);
               } else {
                  var6 = 1908927396 - -993652391;
               }
               break;
            case -1392387512:
               return (boolean)(0);
            case -1392387511:
               return (boolean)((int)-97842298L ^ true);
            case -1392387510:
               return (boolean)((int)-562414833L ^ true);
            case -1392387509:
               VoxelShape var5 = var4.getCollisionShape(this, new BlockPos(var1, var2, var3));
               return this.l(var4, var5, var1, var2, var3);
            case -1392387508:
            default:
               if (var4.isAir()) {
                  var6 = -408301417;
                  var6 = gz.bL(var6, 93679471);
               } else {
                  var6 = Math.max(
                        -984178019 * -1907886383 - -995520129,
                        -1436133171
                     )
                     + (-433927271);
               }
         }
      }
   }

   private boolean l(BlockState var1, VoxelShape var2, int var3, int var4, int var5) {
      int var8 = -978148368;
      var8 = gz.aK(var8, 1657596776);

      while (true) {
         double var10000;
         switch (var8) {
            case 558016383:
               if (this.k.contains(new BlockPos(var3, var4, var5))) {
                  var8 = 624343706;
                  var8 = gz.aE(var8, -1178246588);
               } else {
                  var8 = 144655272;
                  var8 = gz.aD(var8, 576553931);
               }
               continue;
            case 558016384:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("cfb19rvbq8on9", 32) ^ -552770817112729374L);
               var8 = 2030973284;
               var8 = gz.aH(var8, 583852941);
               break;
            case 558016385:
            default:
               if (!var1.isOf(Blocks.IRON_BARS)) {
                  var8 = 60631964 + (-1096966048) + (1594350471);
               } else {
                  var8 = 624343706;
                  var8 = gz.aA(var8, 911408380);
               }
               continue;
            case 558016387:
               if (!var1.isOf(Blocks.MOVING_PISTON)) {
                  var8 = -124617479;
                  var8 = gz.aC(var8, 102921422);
               } else {
                  var8 = 624343706;
                  var8 = gz.aB(var8, 1285617210);
               }
               continue;
            case 558016388:
               sk.f(14, -1);
               Render2DContext.current();
            case 558016386:
               return (boolean)(0);
            case 558016389:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("cf26fg6t72rm3", 32) ^ -542455603379956536L);
               var8 = 2030973284;
               var8 = gz.aI(var8, -493591534);
               break;
            case 558016390:
               if (hU.p(var1)) {
                  var8 = -159219002;
                  var8 = gz.aG(var8, -1949293939);
               } else {
                  var8 = -187177262;
                  var8 = gz.aF(var8, 824714306);
               }
               continue;
         }

         switch (var8) {
            case -499501599:
               GrimCombatCoordinator.serverPitch();
               du.a();
            case -499501600:
            default:
               double var6 = var10000;
               if (!var2.isEmpty()) {
                  var8 = 479739405 + 216701410 + 1868409959;
               } else {
                  var8 = Math.max(
                           -527946431 ^ 570819473 ^ 1778125164, -21793799
                        )
                        * (1208924829)
                     + (-1561232736);
               }

               while (true) {
                  switch (var8) {
                     case -1730116523:
                        return (boolean)(0);
                     case -1730116522:
                     default:
                        if (var2.getMax(Axis.Y) > var6) {
                           var8 = -527946431;
                           var8 = gz.aJ(var8, -447019521);
                        } else {
                           var8 = Math.max(
                                 -798445516 - (-690710572) ^ -2076091608,
                                 -666091900
                              )
                              + (-357789441)
                              + 811511825;
                        }
                        break;
                     case -1730116521:
                        rj.c(
                           Float.intBitsToFloat(-1082130432),
                           Double.longBitsToDouble(Long.parseUnsignedLong("998h2rgd60kco", 32) ^ 6100726973957427608L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5cgp11rskk89a", 32) ^ 1592621766424535338L),
                           (boolean)((int)408428238L ^ true),
                           2,
                           -1,
                           (boolean)((int)669420082L ^ true),
                           Float.intBitsToFloat(-1090519040),
                           Float.intBitsToFloat(-1082130432),
                           (boolean)(1),
                           3,
                           2,
                           (boolean)(0),
                           Float.intBitsToFloat(1065353216)
                        );
                        return (boolean)((int)709442529L ^ true);
                     case -1730116520:
                        return hU.o(var1, var2);
                  }
               }
         }
      }
   }

   @Override
   public int flags(int var1, int var2, int var3) {
      int var7 = 1029091358 / (14) + -1033099637;
      boolean var4;
      BlockState var5;

      var7 = switch (var7) {
         default -> {
            var4 = this.isOutside(var1, var2, var3);
            var5 = this.i(var1, var2, var3);
            if (var5 == null) {
               var7 = -1172723607;
               yield gz.ap(var7, 1302731458);
            } else {
               yield 1512871321 * -573238165 - 1547394864 ^ -1735271255;
            }
         }
         case -959593111 -> throw null;
      };

      while (true) {
         int var17;
         switch (var7) {
            case -973748378:
               var17 = 1;
               var7 = -671444151;
               var7 = gz.ar(var7, -1204817301);
               break;
            case -973748377:
               var17 = 2;
               var7 = (
                     (-671444151 - -603341434) * (-874373045) / (9)
                        ^ 17676923
                  )
                  + 1356056443;
               break;
            case -973748376:
               c.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("81nv7b2retk9r", 32) ^ -4670259920347672261L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("pnqicpd7q7vg", 32) ^ -5535114817456758800L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2rhpleien6mks", 32) ^ 3298664027046238876L)
               );
               var7 = -616073263;
               var7 = gz.ao(var7, -1981625157);
               continue;
            case -973748375:
            default:
               if (var4) {
                  var7 = 1799690552 - -1521528366;
               } else {
                  var7 = -134369688;
                  var7 = gz.aq(var7, 1546778535);
               }
               continue;
            case -973748374:
               int var6 = this.m(var5, var1, var2, var3);
               if (var4) {
                  var7 = Math.max(820444534, 547315224)
                     - 51814443
                     - -163217291;
               } else {
                  var7 = Math.max(
                        -508484577 - (-1641222935) - 1751262206 - 585845723,
                        -912237440
                     )
                     ^ -30769067;
               }

               switch (var7) {
                  case 931847380:
                     throw null;
                  case 931847381:
                     var17 = var6;
                     var7 = 462078399;
                     var7 = gz.as(var7, 1935373962);
                     break;
                  case 931847382:
                  default:
                     var17 = 1 | var6 & (568);
                     var7 = (Math.max(462078399, -1996864316) + (785771269) - 492740204)
                           / (5)
                        + -803134135;
               }

               switch (var7) {
                  case -652112244:
                     an.a();
                     return lo.l(12252, 1, 1);
                  case -652112243:
                  default:
                     return var17;
               }
         }

         switch (var7) {
            case 1461486068:
               nq.h(
                  Long.parseUnsignedLong("efja0vv1oh4rs", 32) ^ -1743666013481168001L,
                  Long.parseUnsignedLong("63t5kbvuso68d", 32) ^ 7058464840369314061L,
                  (boolean)((int)-125559723L ^ true),
                  0,
                  0,
                  -5,
                  2,
                  0,
                  1
               );
               ow.x(-1, 1);
            case 1461486067:
            default:
               return var17;
         }
      }
   }

   private int m(BlockState var1, int var2, int var3, int var4) {
      int var10 = Math.max(
            Math.max(-155105562, 220824864) ^ -975049462, -1216032671
         )
         + 1352334994;
      Integer var5;
      switch (var10) {
         case 425944764:
         default:
            var5 = this.l.get(var1);
            if (var5 != null) {
               var10 = 1566226261;
               var10 = gz.aQ(var10, 1074035761);
            } else {
               var10 = 755175614;
               var10 = gz.aP(var10, -1110538150);
            }
            break;
         case 425944765:
            throw null;
      }

      while (true) {
         switch (var10) {
            case 982170629:
               pv.a();
               var10 = (-503105029) - -1322604322 ^ 1447897782;
               break;
            case 982170630:
            default:
               return var5;
            case 982170631:
               int var6 = 0;
               if (!var1.getFluidState().isEmpty()) {
                  var10 = -1374317045
                        * (1429718721)
                        * (1979640389)
                        * (-1010134417)
                     ^ 544233371;
               } else {
                  var10 = (-1607357350 ^ 167281921 ^ -1865066947 ^ -677718600)
                     - (-1107499365);
               }

               int var10000;
               switch (var10) {
                  case 814335043:
                     var10000 = 0;
                     var10 = -1656418847;
                     var10 = gz.aS(var10, 1362734201);
                     break;
                  case 814335044:
                     bB.g(0, 1);
                     eH.H(
                        1,
                        9,
                        0,
                        14,
                        2,
                        2
                     );
                  case 814335042:
                  default:
                     var10000 = 1;
                     var10 = -1656418847;
                     var10 = gz.aR(var10, 478845167);
               }

               switch (var10) {
                  case -432710706:
                     vE.e(10, 3, 1000);
                     return nq.f(
                        5,
                        13781,
                        10,
                        1,
                        2,
                        3
                     );
                  case -432710705:
                  default:
                     int var7 = var10000;
                     if (var7 != 0) {
                        var10 = Math.max(538606492, -1839041041) + (-297843622);
                     } else {
                        var10 = 236661024;
                        var10 = gz.aT(var10, 1885226943);
                     }
               }

               while (true) {
                  switch (var10) {
                     case 240762869:
                        oV.g(0, 4);
                        kF.e(
                           Float.intBitsToFloat(1092616192), Float.intBitsToFloat(0), 2
                        );
                        return ln.w(
                           Double.longBitsToDouble(Long.parseUnsignedLong("95frhtfqlfrkc", 32) ^ -7872448365372903796L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("s93h9kt1gam3", 32) ^ 3590619379422210755L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d9c1j1skeo76u", 32) ^ -7738816869478687522L)
                        );
                     case 240762870:
                     default:
                        var6 |= 16;
                        var10 = 236661024;
                        var10 = gz.aU(var10, 1822729509);
                        break;
                     case 240762871:
                        boolean var8 = n(var1);
                        if (var8) {
                           var10 = -1633720476;
                           var10 = gz.aW(var10, -1904972912);
                        } else {
                           var10 = 109149082;
                           var10 = gz.aV(var10, -1309717878);
                        }

                        label118:
                        while (true) {
                           VoxelShape var9;
                           switch (var10) {
                              case 1499144229:
                                 if (hU.r(var1)) {
                                    var10 = Math.max(1609898585, -1015699404)
                                          * -2002343105
                                          * 81749515
                                       + -888679876;
                                 } else {
                                    var10 = -790037577;
                                    var10 = gz.ba(var10, 603185205);
                                 }
                                 continue;
                              case 1499144230:
                                 var6 |= 32;
                                 var10 = -2141475236;
                                 var10 = gz.aZ(var10, -1440558731);
                                 continue;
                              case 1499144231:
                              default:
                                 var6 |= 4;
                                 var10 = 109149082 + -124316726 ^ -1505513652;
                                 continue;
                              case 1499144232:
                                 if (!(var1.getBlock().getVelocityMultiplier() < 1.0F)) {
                                    var10 = -1727203752 * (141199507)
                                       - -1328051528
                                       + -2072873382;
                                 } else {
                                    var10 = Math.max(Math.max(1550371536, 98066246), -484551206)
                                          * (-325017837)
                                       - (17121497)
                                       - 425581681;
                                 }
                                 continue;
                              case 1499144233:
                                 var6 |= 512;
                                 var10 = -790037577;
                                 var10 = gz.bb(var10, 1676190652);
                                 continue;
                              case 1499144234:
                                 if (var1.isOf(Blocks.SLIME_BLOCK)) {
                                    var10 = 1550371536;
                                    var10 = gz.aY(var10, -428982079);
                                 } else {
                                    var10 = -2141475236;
                                    var10 = gz.aX(var10, 1337515472);
                                 }
                                 continue;
                              case 1499144235:
                                 var9 = var1.getCollisionShape(this, new BlockPos(var2, var3, var4));
                                 if (var9.isEmpty()) {
                                    var10 = Math.max(-397054973 ^ 321725489, 264699303)
                                       ^ 1009962537;
                                 } else {
                                    var10 = (1567090436) + (-889758134) + 194309694;
                                 }
                                 break;
                              case 1499144236:
                                 if (!(var1.getBlock() instanceof PistonBlock)) {
                                    var10 = (
                                          Math.max(
                                                (536419107) / 2 * (-308441983),
                                                -401731469
                                             )
                                             ^ 547006349
                                       )
                                       + (1062869651);
                                 } else {
                                    var10 = Math.max(
                                          Math.max(-775303561 + (1165412793), 2028404769),
                                          -1451482830
                                       )
                                       ^ 1903758295
                                       ^ 1355099096;
                                 }
                                 continue;
                              case 1499144237:
                                 if (!var1.getBlock().hasDynamicBounds()) {
                                    var10 = (1570914497 * -1048312185 + -558704042) / 16
                                       ^ -1777806332
                                       ^ 809978954;
                                 } else {
                                    var10 = Math.max(
                                          Math.max((-775303561) + (1165412793), 2028404769),
                                          -1451482830
                                       )
                                       ^ 1903758295
                                       ^ 1355099096;
                                 }
                                 continue;
                              case 1499144238:
                                 return var6;
                              case 1499144239:
                                 this.l.put(var1, var6);
                                 var10 = Math.max(
                                       Math.max((-775303561) + (1165412793), 2028404769),
                                       -1451482830
                                    )
                                    ^ 1903758295
                                    ^ 1355099096;
                                 continue;
                              case 1499144240:
                                 return 6;
                              case 1499144241:
                                 var6 |= 2;
                                 var10 = 1149345709;
                                 var10 = gz.be(var10, 1804146893);
                                 continue;
                              case 1499144242:
                                 if (var1.isAir()) {
                                    var10 = -1050337924;
                                    var10 = gz.bd(var10, -481747243);
                                 } else {
                                    var10 = -170095111;
                                    var10 = gz.bc(var10, 578412963);
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var10) {
                                 case 871641994:
                                    if (!this.l(var1, var9, var2, var3, var4)) {
                                       var10 = 1149345709;
                                       var10 = gz.bg(var10, 724274739);
                                       continue label118;
                                    }

                                    var10 = 11828601;
                                    var10 = gz.bh(var10, 1343324907);
                                    break;
                                 case 871641995:
                                    var6 |= 8;
                                    var10 = (
                                          1149345709 / (8) * 1001187979 * 333496675
                                             ^ 1151246651
                                       )
                                       + 134922143;
                                    continue label118;
                                 case 871641996:
                                    if (var8) {
                                       var10 = 1149345709;
                                       var10 = gz.bf(var10, -810718843);
                                       continue label118;
                                    }

                                    var10 = Math.max(2099939332, -1535527274) + (-1228297338);
                                    break;
                                 case 871641997:
                                    throw null;
                                 case 871641998:
                                 default:
                                    var6 |= 2;
                                    var10 = (1567090436) + (-889758134) + (194309694);
                              }
                           }
                        }
                  }
               }
         }
      }
   }

   @Override
   public boolean hazardous(int var1, int var2, int var3) {
      int var5 = (-2121425342 - (1244458337) ^ 1544942267)
         + -1017121379
         + (-1995885914);
      BlockState var4;
      switch (var5) {
         case -1210160484:
            vS.g(Double.longBitsToDouble(Long.parseUnsignedLong("bqn1vhld42vs0", 32) ^ -190207207919222912L), (boolean)(0));
            EventBus.pp$a4d8f9a5$isPowerOfTen(Long.parseUnsignedLong("6r27t9mr5p0am", 32) ^ 7892836857180619454L);
            return gn.f(-1);
         case -1210160483:
         default:
            var4 = this.i(var1, var2, var3);
            if (var4 != null) {
               var5 = -243633259;
               var5 = gz.bN(var5, 1969504641);
            } else {
               var5 = (-1183691522) - 1088488585 ^ 1043325120;
            }
      }

      while (true) {
         int var10000;
         switch (var5) {
            case 1186900147:
               var10000 = 1;
               var5 = 741612138 / 12
                  + (-1729014680)
                  - -1808318197
                  + 112886489
                  - (817004344);
               break;
            case 1186900148:
               return (boolean)(0);
            case 1186900149:
               var10000 = 0;
               var5 = 741612138;
               var5 = gz.bO(var5, -1370756581);
               break;
            case 1186900150:
            default:
               if (n(var4)) {
                  var5 = (1268881283) * (1628429361) - -1794053280;
               } else {
                  var5 = -1183691522 - (1088488585) ^ 1043325120;
               }
               continue;
         }

         switch (var5) {
            case -563013327:
            default:
               return (boolean)var10000;
            case -563013326:
               ja.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("au0uami1sg30i", 32) ^ -5835597815488181230L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a63r4f8k931de", 32) ^ -2078019277225359954L)
               );
               return ob.a();
         }
      }
   }

   public static boolean n(BlockState var0) {
      int var2 = (-1215172195 ^ -59574081 ^ -1953371341) - (-962804059);

      while (true) {
         switch (var2) {
            case -103408789:
               XrayBridge.noCaveCulling();
               var2 = -1180661679;
               var2 = gz.bi(var2, -595052792);
               break;
            case -103408788:
            default:
               FluidState var1 = var0.getFluidState();
               if (!var1.isIn(FluidTags.LAVA)) {
                  var2 = 1961998932;
                  var2 = gz.bj(var2, 1451579665);
               } else {
                  var2 = Math.max(
                        352963481 * (1883639015) + -1547057784, 528706154
                     )
                     - -278470556;
               }

               while (true) {
                  int var10000;
                  switch (var2) {
                     case 807176704:
                        if (!var0.isOf(Blocks.HONEY_BLOCK)) {
                           var2 = Math.max(-657988969, 1891194778) + (-1084018070);
                        } else {
                           var2 = Math.max(
                                 (352963481) * 1883639015 + (-1547057784),
                                 528706154
                              )
                              - -278470556;
                        }
                        continue;
                     case 807176705:
                        if (!var0.isOf(Blocks.COBWEB)) {
                           var2 = Math.max(
                                 Math.max(610288425, 1925979220) + (1440538178),
                                 -2097226689
                              )
                              ^ 1585367564
                              ^ -1496663393;
                        } else {
                           var2 = 352963481;
                           var2 = gz.bo(var2, 1806556728);
                        }
                        continue;
                     case 807176706:
                        if (!var0.isOf(Blocks.END_GATEWAY)) {
                           var2 = -1064021433;
                           var2 = gz.bu(var2, -1565270711);
                        } else {
                           var2 = 352963481;
                           var2 = gz.bt(var2, 592235694);
                        }
                        continue;
                     case 807176707:
                        var10000 = 0;
                        var2 = -1296743136;
                        var2 = gz.by(var2, -450073363);
                        break;
                     case 807176708:
                        if (!var0.isOf(Blocks.POINTED_DRIPSTONE)) {
                           var2 = Math.max(13370444 / 13, -845167074)
                                 / 2
                              - (-806662458);
                        } else {
                           var2 = 352963481;
                           var2 = gz.bn(var2, -1160113160);
                        }
                        continue;
                     case 807176709:
                        if (!var0.isOf(Blocks.NETHER_PORTAL)) {
                           var2 = -627405371;
                           var2 = gz.bq(var2, 1631827576);
                        } else {
                           var2 = 352963481;
                           var2 = gz.bp(var2, -1556909267);
                        }
                        continue;
                     case 807176710:
                        var10000 = 1;
                        var2 = Math.max(-1296743136, -4155128) + 979244897;
                        break;
                     case 807176711:
                        if (!var0.isOf(Blocks.MAGMA_BLOCK)) {
                           var2 = Math.max(1119598060, -1622796000)
                                 / (6)
                                 / (4)
                              + (760526785);
                        } else {
                           var2 = 352963481;
                           var2 = gz.bm(var2, 1894283930);
                        }
                        continue;
                     case 807176712:
                        if (!var0.isOf(Blocks.SOUL_FIRE)) {
                           var2 = Math.max(
                                 (2110266535) * 1759123935 * (1046744307),
                                 146909664
                              )
                              ^ 954016746;
                        } else {
                           var2 = Math.max(
                                 (352963481) * 1883639015 + (-1547057784),
                                 528706154
                              )
                              - -278470556;
                        }
                        continue;
                     case 807176713:
                        if (!var0.isOf(Blocks.END_PORTAL)) {
                           var2 = -1716810841;
                           var2 = gz.bs(var2, 555731838);
                        } else {
                           var2 = 352963481;
                           var2 = gz.br(var2, -709590025);
                        }
                        continue;
                     case 807176714:
                        if (!var0.isOf(Blocks.CACTUS)) {
                           var2 = (2034954734) - -1504198798 + (1562990480);
                        } else {
                           var2 = Math.max(
                                 (352963481) * (1883639015) + -1547057784,
                                 528706154
                              )
                              - -278470556;
                        }
                        continue;
                     case 807176715:
                     default:
                        if (!var0.isOf(Blocks.FIRE)) {
                           var2 = (
                                 (1591784865) + -980496564 - -1877096954
                                    ^ 1295537167
                              )
                              + 1454546720;
                        } else {
                           var2 = Math.max(
                                 (352963481) * (1883639015) + -1547057784,
                                 528706154
                              )
                              - -278470556;
                        }
                        continue;
                     case 807176716:
                        if (!var0.isOf(Blocks.SWEET_BERRY_BUSH)) {
                           var2 = -79154094;
                           var2 = gz.bk(var2, -1377506135);
                        } else {
                           var2 = Math.max(
                                 (352963481) * (1883639015) + (-1547057784),
                                 528706154
                              )
                              - -278470556;
                        }
                        continue;
                     case 807176717:
                        if (!var0.isOf(Blocks.POWDER_SNOW)) {
                           var2 = Math.max(
                                 -53625302 / (6) - (-1868956033),
                                 1380325209
                              )
                              ^ 1589717812;
                        } else {
                           var2 = Math.max((352963481) * 1883639015 + -1547057784, 528706154)
                              - -278470556;
                        }
                        continue;
                     case 807176718:
                        eJ.g(Float.intBitsToFloat(-1082130432));
                        return (boolean)(1);
                     case 807176719:
                        if (var0.isOf(Blocks.SOUL_CAMPFIRE)) {
                           var2 = Math.max(-1565393309, -1994151233) + -1922397266;
                        } else {
                           var2 = 135420737;
                           var2 = gz.bx(var2, -1936199464);
                        }
                        continue;
                     case 807176720:
                        if (!var0.isOf(Blocks.CAMPFIRE)) {
                           var2 = 1725750546;
                           var2 = gz.bw(var2, 1557842324);
                        } else {
                           var2 = -1565393309;
                           var2 = gz.bv(var2, 521451436);
                        }
                        continue;
                     case 807176721:
                        if ((Boolean)var0.get(Properties.LIT)) {
                           var2 = Math.max(
                                 352963481 * 1883639015 + -1547057784,
                                 528706154
                              )
                              - -278470556;
                        } else {
                           var2 = Math.max(135420737, -782018001) + -1854252280 + -1768959046;
                        }
                        continue;
                     case 807176722:
                        if (!var0.isOf(Blocks.WITHER_ROSE)) {
                           var2 = 1952514750;
                           var2 = gz.bl(var2, 1890339969);
                        } else {
                           var2 = Math.max(
                                 (352963481) * 1883639015 + (-1547057784), 528706154
                              )
                              - (-278470556);
                        }
                        continue;
                  }

                  switch (var2) {
                     case 975089769:
                     default:
                        return (boolean)var10000;
                     case 975089770:
                        throw null;
                  }
               }
         }
      }
   }

   @Override
   public double supportHeight(int var1, int var2, int var3) {
      int var6 = (-727069501 + (1612502429) ^ 1821881069) * 1875858305
         ^ -1537412531;
      BlockState var4;
      switch (var6) {
         case -362349505:
            uw.p(
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1088421888),
               Float.intBitsToFloat(1065353216),
               0,
               (boolean)((int)597883473L ^ true)
            );
         case -362349504:
         default:
            var4 = this.i(var1, var2, var3);
            if (var4 != null) {
               var6 = 428973317;
               var6 = gz.ac(var6, 1968049385);
            } else {
               var6 = Math.max(1938728698 ^ 440043956, 1687667961) / 9
                  + (-527656176);
            }
      }

      while (true) {
         switch (var6) {
            case -330609927:
               if (n(var4)) {
                  var6 = 1938728698;
                  var6 = gz.ae(var6, 287636288);
               } else {
                  var6 = Math.max(-1258186955, 976860998) * -2040624539
                     - 419020707;
               }
               break;
            case -330609926:
            default:
               if (!var4.isAir()) {
                  var6 = 242710314;
                  var6 = gz.ad(var6, 135082483);
               } else {
                  var6 = Math.max(1938728698 ^ 440043956, 1687667961)
                        / 9
                     + (-527656176);
               }
               break;
            case -330609925:
               VoxelShape var5 = var4.getCollisionShape(this, new BlockPos(var1, var2, var3));
               if (var5.isEmpty()) {
                  var6 = Math.max(-208042110 - 1848889613, -1707620058)
                     - -565303537;
               } else {
                  var6 = -1229456220;
                  var6 = gz.af(var6, 186173565);
               }

               double var10000;
               switch (var6) {
                  case -1142316521:
                  default:
                     var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("9j5s4d26n2m1r", 32) ^ -1842108137986762693L);
                     var6 = (508563493 ^ -1678835420 ^ 1659798451) + -441712432;
                     break;
                  case -1142316520:
                     var10000 = var5.getMax(Axis.Y) + var2;
                     var6 = (508563493 ^ -1678835420 ^ 1659798451) + (-441712432);
                     break;
                  case -1142316519:
                     throw null;
               }

               switch (var6) {
                  case -855796862:
                  default:
                     return var10000;
                  case -855796861:
                     eJ.d(Float.intBitsToFloat(0), (boolean)((int)-331311290L ^ true), (boolean)(0));
                     return Double.longBitsToDouble(Long.parseUnsignedLong("dn7d4vbik4i9v", 32) ^ -7233444028992042689L);
               }
            case -330609924:
               return Double.longBitsToDouble(Long.parseUnsignedLong("7mddqmvbvanj8", 32) ^ 346138045142359656L);
            case -330609923:
               bX.g(
                  0,
                  8,
                  2,
                  -1,
                  2
               );
               var6 = (1444950122) + (-2055780235) ^ -798409281;
         }
      }
   }

   @Override
   public boolean liquid(int var1, int var2, int var3) {
      int var5 = -255324824;
      var5 = gz.n(var5, 807689167);

      while (true) {
         switch (var5) {
            case -1005913494:
            default:
               BlockState var4 = this.i(var1, var2, var3);
               if (var4 != null) {
                  var5 = (-1763419270 * (-1694222875) ^ -918012406) - (1409775434);
               } else {
                  var5 = Math.max(267091343, 1194419903) ^ -1216358816;
               }

               while (true) {
                  int var10000;
                  switch (var5) {
                     case -263278371:
                        var10000 = 1;
                        var5 = -664432984;
                        var5 = gz.m(var5, -1300832390);
                        break;
                     case -263278370:
                     default:
                        if (!var4.getFluidState().isEmpty()) {
                           var5 = (
                                 (Math.max(-574728544, 2114806857) ^ -1025339042)
                                       * (842620505)
                                    ^ -1769778366
                              )
                              - (1555842272);
                        } else {
                           var5 = 267091343;
                           var5 = gz.l(var5, -699916324);
                        }
                        continue;
                     case -263278369:
                        var10000 = 0;
                        var5 = -664432984 - -1451891357 - (-1737314366);
                        break;
                     case -263278368:
                        AutoTotemContract.wantsReserveRefill();
                        return (boolean)kF.q(
                           -1,
                           2,
                           32,
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(1120403456),
                           -7,
                           2,
                           -1,
                           -1,
                           -1,
                           15
                        );
                  }

                  switch (var5) {
                     case -1770194558:
                        throw null;
                     case -1770194557:
                     default:
                        return (boolean)var10000;
                  }
               }
            case -1005913493:
               ed.d(Double.longBitsToDouble(Long.parseUnsignedLong("2h0n7hc3cd3ic", 32) ^ 2919150092789648972L));
               var5 = 220104608;
               var5 = gz.k(var5, 1015507242);
         }
      }
   }

}
