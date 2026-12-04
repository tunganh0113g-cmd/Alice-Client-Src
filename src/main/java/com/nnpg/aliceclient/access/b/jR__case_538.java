package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.util.math.BlockPos;

public final class jR {
   private final Map<Long, Long2ByteOpenHashMap> a = new HashMap<>();
   private static final SchematicWork[] b = SchematicWork.values();
   private static final byte c = (byte)SchematicWork.COMPLETE.ordinal();
   public static final int d = 524288;
   private final int e;
   private int f;
   private final LinkedHashSet<Long> g = new LinkedHashSet<>();
   private final LinkedHashSet<BlockPos> h = new LinkedHashSet<>();
   private final Set<BlockPos> i = new LinkedHashSet<>();
   private final Set<BlockPos> j = new LinkedHashSet<>();
   private int k;
   private int l = Integer.MAX_VALUE;
   private boolean m;
private static Long2ByteOpenHashMap a() {
      Long2ByteOpenHashMap var0 = new Long2ByteOpenHashMap(4);
      var0.defaultReturnValue((byte)(-1));
      return var0;
   }

   public jR() {
      this(524288);
   }

   public jR(int var1) {
      this.e = var1;
   }

   public void b(int var1) {
      this.d(var1, var0 -> (boolean)((int)-1909944272L ^ true));
   }

   public int c() {
      return this.l;
   }

   public List<Long> d(int var1, Predicate<BlockPos> var2) {
      int var7 = Math.max(-1935525100 ^ 2189701, 970255793) / (12)
         - (-85940341)
         + (-1792937215);

      label97:
      while (true) {
         List var10000;
         switch (var7) {
            case -1626142226:
               break label97;
            case -1626142225:
            default:
               if (this.f > this.e) {
                  var7 = 1322166992;
                  var7 = fw.ar(var7, 207730541);
               } else {
                  var7 = Math.max(-1134254241 + (-1346100777), 1495685012)
                     + (854212794);
               }
               continue;
            case -1626142224:
               var10000 = List.of();
               var7 = (-1960262375) / (10) * -1097849937 + -1149499456;
               break;
            case -1626142223:
               var10000 = this.e(var2);
               var7 = -1960262375 / (10) * (-1097849937) + (-1149499456);
         }

         List var3;
         int var4;
         int var5;
         switch (var7) {
            case 1361537613:
            default:
               var3 = var10000;
               this.f(var2);
               var4 = Math.max(0, var1);
               this.i.clear();
               this.j.clear();
               var5 = var4 / (2);
               if (var4 == (1)) {
                  var7 = -253710344;
                  var7 = fw.at(var7, -63068272);
               } else {
                  var7 = 899682663;
                  var7 = fw.as(var7, -1259172635);
               }
               break;
            case 1361537614:
               aX.c(Float.intBitsToFloat(-1082130432));
               return null;
         }

         while (true) {
            int var28;
            switch (var7) {
               case 1677136981:
                  jV.p(
                     1,
                     -1,
                     1,
                     0,
                     2,
                     2
                  );
                  ZoomBridge.renderHands();
                  return null;
               case 1677136982:
                  Iterator var6 = this.h.iterator();
                  var7 = 739235905;
                  var7 = fw.az(var7, 911988162);

                  while (true) {
                     switch (var7) {
                        case 535872478:
                           break label97;
                        case 535872479:
                           if (this.i.size() < var5) {
                              var7 = 711119416;
                              var7 = fw.aD(var7, 1534789502);
                           } else {
                              var7 = -473530914;
                              var7 = fw.aC(var7, 1524217009);
                           }
                           break;
                        case 535872480:
                        default:
                           if (var6.hasNext()) {
                              var7 = 1322681409;
                              var7 = fw.aB(var7, 1774831148);
                           } else {
                              var7 = -473530914;
                              var7 = fw.aA(var7, 35709447);
                           }
                           break;
                        case 535872481:
                           this.i.add((BlockPos)var6.next());
                           var6.remove();
                           var7 = 739235905;
                           var7 = fw.aE(var7, 958486909);
                           break;
                        case 535872482:
                           this.h.addAll(this.i);
                           this.k = var4 - this.i.size();
                           this.l = Integer.MAX_VALUE;
                           return var3;
                     }
                  }
               case 1677136983:
                  var28 = 1;
                  var7 = -255667179;
                  var7 = fw.ax(var7, 1401094146);
                  break;
               case 1677136984:
               default:
                  if (!this.h.isEmpty()) {
                     var7 = 1769889823;
                     var7 = fw.au(var7, -594683095);
                  } else {
                     var7 = (899682663 - (-879793705)) * -1153386981 / (8)
                        - (-1620759248);
                  }
                  continue;
               case 1677136985:
                  if (!this.m) {
                     var7 = 1320678849 + -1050600552 + (1908228714) ^ -588057223;
                  } else {
                     var7 = -1305624425;
                     var7 = fw.av(var7, 1986273608);
                  }

                  int var10001;
                  switch (var7) {
                     case 1562683064:
                        ub.values();
                        jT.r(-1, 8, 255, -1);
                     case 1562683065:
                        var10001 = 0;
                        var7 = ((-298008922) - (919130711))
                                 * (-1384010061)
                                 * 1850703129
                              - -1876968806
                           ^ 393590470;
                        break;
                     case 1562683066:
                     default:
                        var10001 = 1;
                        var7 = ((-298008922) - (919130711))
                                 * (-1384010061)
                                 * (1850703129)
                              - (-1876968806)
                           ^ 393590470;
                  }

                  switch (var7) {
                     case 201232284:
                        throw null;
                     case 201232285:
                     default:
                        this.m = (boolean)var10001;
                        if (this.m) {
                           var7 = -1339073223;
                           var7 = fw.aw(var7, 1355326745);
                        } else {
                           var7 = Math.max(-84907171 / 10, 1550295035)
                              - (-126841951);
                        }
                        continue;
                  }
               case 1677136986:
                  var28 = 0;
                  var7 = Math.max(-255667179 + (1900905785), 1044243075)
                     + (-1179033053)
                     - (1380189267)
                     + (-1378382881);
            }

            switch (var7) {
               case 2002600702:
                  hD.i(
                     (boolean)((int)708506771L ^ true),
                     (boolean)(1),
                     (boolean)((int)1097249121L ^ true),
                     (boolean)((int)1228327234L ^ true),
                     1,
                     Float.intBitsToFloat(0),
                     Float.intBitsToFloat(0),
                     Double.longBitsToDouble(Long.parseUnsignedLong("e4k45u9dmsv09", 32) ^ -6740615466304242679L),
                     true,
                     (boolean)(1)
                  );
                  cg.o(
                     -1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("2v3lpi7choplj", 32) ^ 3426880402539439795L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("v0sqcpc4er0j", 32) ^ 3491303900500683795L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3iiqcr7680ffl", 32) ^ 8724119926492642805L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("68tvej561g1l4", 32) ^ 7239517268195411620L)
                  );
               case 2002600701:
               default:
                  var5 = var28;
                  var7 = 899682663;
                  var7 = fw.ay(var7, 1910766858);
            }
         }
      }

      ei.f(Double.longBitsToDouble(Long.parseUnsignedLong("8ffg0sek0jc83", 32) ^ 4057181292084179203L), (boolean)((int)-1189660588L ^ true));
      return null;
   }

   private List<Long> e(Predicate<BlockPos> var1) {
      int var13 = 701317545;
      var13 = fw.j(var13, -1918423389);
      switch (var13) {
         case 465249647:
            throw null;
         case 465249648:
         default:
            ArrayList var2 = new ArrayList();
            int var3 = this.e / (2);
            ArrayList var4 = new ArrayList<>(this.a.keySet());
            boolean[] var10000 = new boolean[2];
            var10000[0] = (boolean)(1);
            var10000[1] = (boolean)(0);
            boolean[] var5 = var10000;
            int var6 = var5.length;
            int var7 = 0;
            var13 = 1997735384 - (1877684417);

            label72:
            while (true) {
               boolean var8;
               Iterator var9;
               switch (var13) {
                  case 120050967:
                  default:
                     if (var7 < var6) {
                        var13 = 1091338481;
                        var13 = fw.b(var13, 204274080);
                     } else {
                        var13 = -711791634;
                        var13 = fw.a(var13, 1382348975);
                     }
                     continue;
                  case 120050968:
                     return var2;
                  case 120050969:
                     throw null;
                  case 120050970:
                     var8 = var5[var7];
                     var9 = var4.iterator();
                     var13 = (-53371821 * -1903918807 + (1597850161)) * (-1789271439)
                        ^ -1703018237
                        ^ -897776832;
               }

               label70:
               while (true) {
                  long var10;
                  Long2ByteOpenHashMap var12;
                  label65:
                  switch (var13) {
                     case 1843457788:
                        var10 = (Long)var9.next();
                        if (this.f <= var3) {
                           var13 = (-510406869 + -2024776229 ^ 1065508614)
                              - (-1987422117);
                        } else {
                           var13 = 421605874;
                           var13 = fw.c(var13, 1097422452);
                        }

                        switch (var13) {
                           case -841213532:
                              var12 = this.a.get(var10);
                              if (var12 == null) {
                                 var13 = -1925530485;
                                 var13 = fw.d(var13, 1176478293);
                              } else {
                                 var13 = (-1864507818) - 310889042 - (-1518947646);
                              }
                              break label65;
                           case -841213531:
                           default:
                              return var2;
                           case -841213530:
                              return hW.m(
                                 16,
                                 2,
                                 0,
                                 -1,
                                 -2
                              );
                        }
                     case 1843457789:
                        throw null;
                     case 1843457790:
                        var7++;
                        var13 = 1997735384 - (1877684417);
                        continue label72;
                     case 1843457791:
                     default:
                        if (var9.hasNext()) {
                           var13 = Math.max(
                                 Math.max(
                                    Math.max((-1027201) - (-1315588386), -409297430),
                                    -1824325552
                                 ),
                                 6882499
                              )
                              - -528896603;
                        } else {
                           var13 = 2114727339
                                 / 8
                                 * (-390333599)
                              + (205035631)
                              + -133876230;
                        }
                        continue;
                  }

                  while (true) {
                     switch (var13) {
                        case -656449220:
                           this.m(var10);
                           var2.add(var10);
                           var13 = ((-53371821) * (-1903918807) + 1597850161) * -1789271439
                              ^ -1703018237
                              ^ -897776832;
                           continue label70;
                        case -656449219:
                        default:
                           var13 = -53371821;
                           var13 = fw.e(var13, 2090874334);
                           continue label70;
                        case -656449218:
                           if (var1.test(BlockPos.fromLong(var12.keySet().iterator().nextLong())) != var8) {
                              var13 = 139834880 + 404311917 + -1200596012;
                           } else {
                              var13 = -1299921039;
                              var13 = fw.h(var13, 1691266438);
                           }
                           break;
                        case -656449217:
                           this.a.remove(var10);
                           var13 = -53371821;
                           var13 = fw.g(var13, 1292619141);
                           continue label70;
                        case -656449216:
                           gC.a();
                           return null;
                        case -656449215:
                           var13 = -53371821;
                           var13 = fw.i(var13, 1734249441);
                           continue label70;
                        case -656449214:
                           if (var12.isEmpty()) {
                              var13 = ((1023113775) - (-801472623) + 1747703788)
                                    / (7)
                                 ^ -51223520
                                 ^ -571099838;
                           } else {
                              var13 = 1477246070;
                              var13 = fw.f(var13, 1405930366);
                           }
                     }
                  }
               }
            }
      }
   }

   private void f(Predicate<BlockPos> var1) {
      int var9 = 1450493891;
      var9 = fw.aq(var9, 62127088);
      switch (var9) {
         case -521652663:
         default:
            Iterator var2 = this.g.iterator();
            var9 = (88190270) / (14) - -494096392 + (1494941158);

            label75:
            while (true) {
               Long2ByteOpenHashMap var5;
               switch (var9) {
                  case 1995336854:
                     return;
                  case 1995336855:
                  default:
                     if (var2.hasNext()) {
                        var9 = Math.max(
                                 -38261180 + -982550527 ^ 1799736107,
                                 369119048
                              )
                              / (15)
                           + (1970728921);
                     } else {
                        var9 = -360197553;
                        var9 = fw.ak(var9, -1671435728);
                     }
                     continue;
                  case 1995336856:
                     return;
                  case 1995336857:
                     long var3 = (Long)var2.next();
                     var5 = this.a.get(var3);
                     if (var5 != null) {
                        var9 = ((-1497419153) + 2057144563)
                              * 353007389
                              * -392522085
                           + 1112897333
                           + 712802401;
                     } else {
                        var9 = (-1290912628) / (9) + (-1309671614);
                     }
               }

               while (true) {
                  switch (var9) {
                     case -1453106353:
                        var2.remove();
                        LongIterator var6 = var5.keySet().iterator();
                        var9 = -1157400028;
                        var9 = fw.an(var9, -1338717164);

                        label69:
                        while (true) {
                           long var7;
                           switch (var9) {
                              case -1411191505:
                              default:
                                 if (var6.hasNext()) {
                                    var9 = (127667479 ^ 1230327127 ^ 1656729021)
                                             * (971236507)
                                          - 1516669708
                                       ^ 1912933395;
                                 } else {
                                    var9 = 2091007803 * 335604445 + (705063235);
                                 }
                                 continue;
                              case -1411191504:
                                 var7 = (Long)var6.next();
                                 if (var5.get(var7) == c) {
                                    var9 = -45507809;
                                    var9 = fw.ao(var9, 904829991);
                                 } else {
                                    var9 = Math.max(1564686978, -1024449122) / 9
                                       - -1000632368;
                                 }
                                 break;
                              case -1411191503:
                                 iC.q(
                                    100,
                                    1,
                                    1,
                                    13,
                                    2,
                                    -1
                                 );
                                 kz.n(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("17u7rptno4rmv", 32) ^ -6045805631397269793L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("95kaghh5tuict", 32) ^ -3245599392952006243L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5as1k6ac4p3k9", 32) ^ 1544792064096243337L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("43q41u0i2ve9h", 32) ^ 137502657034041649L)
                                 );
                                 var9 = (Math.max(-1382129928, -358078721) ^ 270620471)
                                    + -1131892719;
                                 continue;
                              case -1411191502:
                                 var9 = 88190270;
                                 var9 = fw.ap(var9, 1263533989);
                                 continue label75;
                           }

                           while (true) {
                              switch (var9) {
                                 case 1174486475:
                                    kM.k();
                                 case 1174486477:
                                 default:
                                    this.h.add(BlockPos.fromLong(var7));
                                    var9 = Math.max(1564686978, -1024449122) / 9
                                       - (-1000632368);
                                    break;
                                 case 1174486476:
                                    var9 = (
                                          ((-1157400028) - -291328248) * (-182553197)
                                             ^ 658855437
                                             ^ 992800263
                                       )
                                       - -2114525201;
                                    continue label69;
                              }
                           }
                        }
                     case -1453106352:
                        var9 = (88190270) / (14)
                           - (-494096392)
                           + (1494941158);
                        continue label75;
                     case -1453106351:
                        aA.f(
                           1,
                           1,
                           10,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("cf8rho0nt08tn", 32) ^ 8670398777868166071L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4kobdu8dnp70g", 32) ^ 8467169661043907600L)
                        );
                        return;
                     case -1453106350:
                        var2.remove();
                        var9 = (88190270) / (14)
                           - (-494096392)
                           + (1494941158);
                        continue label75;
                     case -1453106349:
                        if (!var1.test(BlockPos.fromLong(var5.keySet().iterator().nextLong()))) {
                           var9 = -334079302;
                           var9 = fw.am(var9, -245209418);
                        } else {
                           var9 = Math.max(
                                 Math.max(869073565, -1798790283) - 1239744615,
                                 821851299
                              )
                              - (-2020009644);
                        }
                        break;
                     case -1453106348:
                     default:
                        if (var5.isEmpty()) {
                           var9 = -1290912628 / 9 + (-1309671614);
                        } else {
                           var9 = 1953856987;
                           var9 = fw.al(var9, -704426700);
                        }
                  }
               }
            }
         case -521652662:
      }
   }

   public void g() {
      int var3 = 1894829008;
      var3 = fw.H(var3, -867660141);

      while (true) {
         switch (var3) {
            case -1797279602:
            default:
               Iterator var1 = this.a.entrySet().iterator();
               var3 = -1710032974 * (990786245) * (49514947) - 1360812577
                  ^ 701082091;

               label34:
               while (true) {
                  Entry var2;
                  switch (var3) {
                     case 1887380132:
                        var2 = (Entry)var1.next();
                        if (((Long2ByteOpenHashMap)var2.getValue()).containsValue(c)) {
                           var3 = (1464336006)
                                 + -2011313749
                                 + 302027045
                                 + (10951514)
                              ^ 2053261176;
                        } else {
                           var3 = -204788361;
                           var3 = fw.F(var3, -1860654698);
                        }
                        break;
                     case 1887380133:
                        return;
                     case 1887380134:
                     default:
                        if (var1.hasNext()) {
                           var3 = -848267702;
                           var3 = fw.E(var3, 1749900837);
                        } else {
                           var3 = 614337079;
                           var3 = fw.D(var3, 1397475770);
                        }
                        continue;
                     case 1887380135:
                        return;
                  }

                  while (true) {
                     switch (var3) {
                        case -2005978169:
                           aX.e(
                              Float.intBitsToFloat(1065353216),
                              Float.intBitsToFloat(-1052770304),
                              Float.intBitsToFloat(1056964608)
                           );
                        case -2005978167:
                           var3 = -1710032974;
                           var3 = fw.G(var3, 843443158);
                           continue label34;
                        case -2005978168:
                        default:
                           this.g.add((Long)var2.getKey());
                           var3 = (-204788361 ^ 1794821832 ^ 1930681351)
                                 * 1098663855
                                 * -962235495
                              - (-616840769);
                     }
                  }
               }
            case -1797279601:
               uR.b(
                  5,
                  -1,
                  2,
                  -1,
                  1,
                  2
               );
               var3 = 1531134540;
               var3 = fw.C(var3, -67792343);
         }
      }
   }

   public tU h(BlockPos var1, boolean var2, boolean var3, BooleanSupplier var4) {
      return this.i(var1, var2, var3, () -> var4.getAsBoolean() ? SchematicWork.PLACE : SchematicWork.COMPLETE);
   }

   public tU i(BlockPos var1, boolean var2, boolean var3, Supplier<SchematicWork> var4) {
      int var10 = 1041348445;
      var10 = fw.ah(var10, -1551754918);

      while (true) {
         switch (var10) {
            case 451321330:
               this.l(var1);
               return tU.b;
            case 451321331:
               throw null;
            case 451321332:
               Long2ByteOpenHashMap var5 = this.a.get(sC.ac(var1));
               if (var5 == null) {
                  var10 = -1325633075;
                  var10 = fw.R(var10, -1617976212);
               } else {
                  var10 = 1170354792;
                  var10 = fw.Q(var10, -1414096956);
               }

               label189: {
                  int var10000;
                  switch (var10) {
                     case 55077640:
                        var10000 = var5.get(var1.asLong());
                        var10 = (
                                 ((-1997750816) + -425318387) * 610275365
                                    ^ -1754772547
                              )
                              / 5
                           + -1421448982;
                        break;
                     case 55077641:
                     default:
                        var10000 = -1;
                        var10 = (
                                 ((-1997750816) + -425318387) * 610275365
                                    ^ -1754772547
                              )
                              / (5)
                           + -1421448982;
                        break;
                     case 55077642:
                        break label189;
                  }

                  int var6;
                  switch (var10) {
                     case -1166196043:
                        dz.v(1, 5);
                        return null;
                     case -1166196042:
                     default:
                        var6 = var10000;
                        if (var6 < 0) {
                           var10 = -1539299110;
                           var10 = fw.T(var10, 301856501);
                        } else {
                           var10 = 1234377468;
                           var10 = fw.S(var10, 121334453);
                        }
                  }

                  label175:
                  while (true) {
                     switch (var10) {
                        case -230004162:
                           eH.S(13, 10, 2);
                           var10 = (-1491033222) + (1224917203) + (317717802);
                           break;
                        case -230004161:
                        default:
                           var40 = null;
                           var10 = Math.max(
                                 Math.max((1536553530) / (7), -55701542),
                                 -1946632101
                              )
                              ^ 220182619
                              ^ 1128267041;
                           break label175;
                        case -230004160:
                           var40 = b[var6];
                           var10 = Math.max(
                                 Math.max((1536553530) / 7, -55701542),
                                 -1946632101
                              )
                              ^ 220182619
                              ^ 1128267041;
                           break label175;
                     }
                  }

                  SchematicWork var7;
                  switch (var10) {
                     case 1127558852:
                        hP.h(
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(-1082130432),
                           (boolean)((int)-1141238583L ^ true)
                        );
                     case 1127558853:
                     default:
                        var7 = var40;
                        if (var7 == SchematicWork.COMPLETE) {
                           var10 = 1074069492;
                           var10 = fw.U(var10, 1101428745);
                        } else {
                           var10 = 512217865 - 755584990 + 1301717798;
                        }
                  }

                  label171:
                  while (true) {
                     tU var41;
                     switch (var10) {
                        case 1058350665:
                           return j(var1, var7);
                        case 1058350666:
                           this.k -= 1;
                           var10 = -933438422 / (2) - -1525069880;
                           continue;
                        case 1058350668:
                           jn.v(
                              Long.parseUnsignedLong("auff23pr84f2q", 32) ^ 5819246523027669927L,
                              Long.parseUnsignedLong("2tuvsalpcrejh", 32) ^ 3385576988827564641L,
                              Long.parseUnsignedLong("7n81rqp0nf9j5", 32) ^ 8908185854346241639L,
                              Long.parseUnsignedLong("9l9cmkf443up5", 32) ^ -7303265590527788249L
                           );
                           qk.i(Double.longBitsToDouble(Long.parseUnsignedLong("db44jemmtvqfi", 32) ^ -1558083337432602126L));
                        case 1058350667:
                           if (var7 != SchematicWork.COMPLETE) {
                              var10 = 1323450119;
                              var10 = fw.W(var10, 1456494962);
                           } else {
                              var10 = 1449450507 / (2) - -333625421;
                           }
                           continue;
                        case 1058350669:
                           SchematicWork var8 = (SchematicWork)var4.get();
                           if (var8 != null) {
                              var10 = Math.max(1537933329 ^ -1138314403, 396771393)
                                 - 1450366383;
                           } else {
                              var10 = -1137191336 * (1952488529)
                                 + 1646702696
                                 + (-1983625133);
                           }

                           while (true) {
                              switch (var10) {
                                 case -1053594991:
                                    break label171;
                                 case -1053594990:
                                 default:
                                    if (var8 == SchematicWork.WAIT) {
                                       var10 = -1137191336 * (1952488529)
                                          + (1646702696)
                                          + (-1983625133);
                                    } else {
                                       var10 = 1750465686;
                                       var10 = fw.ac(var10, -24215009);
                                    }
                                    break;
                                 case -1053594989:
                                    this.l(var1);
                                    this.j.add(var1.toImmutable());
                                    return tU.a;
                                 case -1053594988:
                                    if (var8 == SchematicWork.COMPLETE) {
                                       var10 = (1155331931 - -1939157499 ^ -2022857483)
                                             * -1285424151
                                          ^ 866013705;
                                    } else {
                                       var10 = Math.max(
                                             651619908 / 3, -1211712547
                                          )
                                          ^ -1807367830
                                          ^ -1401919913;
                                    }

                                    int var10001;
                                    switch (var10) {
                                       case 885516368:
                                          throw null;
                                       case 885516369:
                                          var10001 = 0;
                                          var10 = (253650185 / 4 + (-1725597839))
                                                / (7)
                                                * -1316919891
                                             + (-754186935);
                                          break;
                                       case 885516370:
                                       default:
                                          var10001 = 1;
                                          var10 = ((253650185) / 4 + (-1725597839))
                                                / 7
                                                * -1316919891
                                             + (-754186935);
                                    }

                                    switch (var10) {
                                       case -1420423204:
                                       default:
                                          sY.c(var1, (boolean)var10001);
                                          byte var9 = this.a.computeIfAbsent(sC.ac(var1), var0 -> a()).put(var1.asLong(), (byte)var8.ordinal());
                                          if (var9 < 0) {
                                             var10 = 2136553325;
                                             var10 = fw.ae(var10, 1750527188);
                                          } else {
                                             var10 = 1160225463;
                                             var10 = fw.ad(var10, -405589255);
                                          }
                                          break;
                                       case -1420423203:
                                          throw null;
                                    }

                                    while (true) {
                                       switch (var10) {
                                          case 1690765355:
                                             this.h.add(var1.toImmutable());
                                             var10 = (
                                                   ((-1543029038) + (-1142180858)) / 11
                                                      ^ 2014745303
                                                )
                                                + -199713773;
                                             break;
                                          case 1690765356:
                                             this.h.remove(var1);
                                             var10 = (
                                                   ((-1543029038) + -1142180858) / (11)
                                                      ^ 2014745303
                                                )
                                                + (-199713773);
                                             break;
                                          case 1690765357:
                                             return j(var1, var8);
                                          case 1690765358:
                                             if (var8 == SchematicWork.COMPLETE) {
                                                var10 = 253795146;
                                                var10 = fw.ag(var10, 711065766);
                                             } else {
                                                var10 = -726539676;
                                                var10 = fw.af(var10, -1247781385);
                                             }
                                             break;
                                          case 1690765359:
                                          default:
                                             this.f += 1;
                                             var10 = (1160225463 - -1384429586)
                                                   * -374660439
                                                   * (-1725906133)
                                                - (-1869165425)
                                                - 1366752254;
                                             break;
                                          case 1690765360:
                                             aX.f(
                                                Float.intBitsToFloat(1092616192),
                                                (boolean)((int)1926244483L ^ true),
                                                (boolean)(0),
                                                (boolean)(0),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("7q04ad9i3i1ud", 32) ^ -4399864646388348979L),
                                                2.0,
                                                false,
                                                (boolean)(1)
                                             );
                                             ua.o(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("b9gap83jv60cr", 32) ^ -800135223484153445L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("1kt9su7mtnpdd", 32) ^ 6518183045464057261L),
                                                0.0,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("as14qr180mld", 32) ^ 4215409756023577261L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("17j8cahj8sb9q", 32) ^ 3187717667885559098L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("bfrt816i3o8ij", 32) ^ -581061067543928237L)
                                             );
                                             return null;
                                       }
                                    }
                              }
                           }
                        case 1058350670:
                           if (var7 != null) {
                              var10 = Math.max(-1909745937 ^ -820058119, -211148500)
                                 - (35670718);
                           } else {
                              var10 = 1954937795;
                              var10 = fw.Z(var10, -1433911121);
                           }
                           continue;
                        case 1058350671:
                           if (this.j.contains(var1)) {
                              var10 = -2010910942;
                              var10 = fw.Y(var10, 1391164436);
                           } else {
                              var10 = (
                                    (1851270197) + (-1972993794)
                                       ^ 1526239765
                                       ^ 382669957
                                 )
                                 - -217219168
                                 - -2107212363;
                           }
                           continue;
                        case 1058350672:
                           this.l = Math.min(this.l, var1.getY());
                           return tU.a;
                        case 1058350673:
                           if (!var2) {
                              var10 = 854351100 + (-1843019548) + (2047019115);
                           } else {
                              var10 = -1350618493;
                              var10 = fw.V(var10, 970947815);
                           }
                           continue;
                        case 1058350674:
                           var41 = tU.f;
                           var10 = -439575203;
                           var10 = fw.X(var10, -529904636);
                           break;
                        case 1058350675:
                        default:
                           sY.c(var1, (boolean)(1));
                           var10 = 512217865 - 755584990 + (1301717798);
                           continue;
                        case 1058350676:
                           if (this.k == 0) {
                              var10 = (
                                       -1874405672 / 5 * (-1478933535)
                                          + (2068441146)
                                    )
                                    / 12
                                 - -1195441689;
                           } else {
                              var10 = -1971799724;
                              var10 = fw.ab(var10, 1348694116);
                           }
                           continue;
                        case 1058350677:
                           var41 = tU.a;
                           var10 = -439575203 - 72786897 ^ -1006052653;
                           break;
                        case 1058350678:
                           return tU.a;
                        case 1058350679:
                           if (sY.d(var1)) {
                              var10 = 1449450507 / (2) - -333625421;
                           } else {
                              var10 = (-2000606715) + (-146101911) - 1089907993;
                           }
                           continue;
                        case 1058350680:
                           if (!this.i.remove(var1)) {
                              var10 = 427932264;
                              var10 = fw.aa(var10, 1970121497);
                           } else {
                              var10 = (-933438422) / (2) - (-1525069880);
                           }
                           continue;
                     }

                     switch (var10) {
                        case 628958047:
                        default:
                           return var41;
                        case 628958048:
                           bX.B(-5, (boolean)((int)972702021L ^ true));
                           return null;
                     }
                  }
               }

               cF.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8obnko800mmt9", 32) ^ 3737693854825667497L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3eaq5iloib1h5", 32) ^ 8587033622662710821L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("evmsiv2d49ios", 32) ^ 3454703985607625500L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cee0qmc13j57q", 32) ^ 8707739235659650298L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5knfvpnlc0t61", 32) ^ 6511641896119465153L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cc0si1mhm2knd", 32) ^ 8787527885203264237L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("242748n1n91jo", 32) ^ -7063645027247552904L)
               );
               return null;
            case 451321333:
            default:
               if (var3) {
                  var10 = (-1871399217) / 6 + (763221199);
               } else {
                  var10 = -1444654119;
                  var10 = fw.P(var10, 1139192668);
               }
         }
      }
   }

   private static tU j(BlockPos var0, SchematicWork var1) {
      int var2 = -1913867458;
      var2 = fw.s(var2, -776088713);

      while (true) {
         tU var10000;
         switch (var2) {
            case -235422274:
               if (sY.e(var0)) {
                  var2 = -2009042657;
                  var2 = fw.q(var2, 2107815918);
               } else {
                  var2 = 526170567 * 1136442739 ^ -98934284 ^ 85885779;
               }
               continue;
            case -235422273:
               FluidWork.Supply.values();
               return null;
            case -235422272:
            default:
               if (var1 == SchematicWork.PLACE) {
                  var2 = -1080186338;
                  var2 = fw.p(var2, -2071319930);
               } else {
                  var2 = 526170567;
                  var2 = fw.o(var2, -958576092);
               }
               continue;
            case -235422271:
               var10000 = tU.f;
               var2 = Math.max(1225025609 ^ 756335383, 679707145) * -1478098137
                  + (2096435145)
                  + -1107389261;
               break;
            case -235422270:
               var10000 = k(var1);
               var2 = 1225025609;
               var2 = fw.r(var2, -288900321);
         }

         switch (var2) {
            case -202122802:
            default:
               return var10000;
            case -202122801:
               throw null;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static tU k(SchematicWork var0) {
      int var1 = 1608721329;
      var1 = fw.B(var1, 267069797);

      while (true) {
         tU var10000;
         switch (var1) {
            case -204017570:
               var10000 = tU.c;
               var1 = -157783394;
               var1 = fw.y(var1, 236115152);
               break;
            case -204017569:
               var10000 = tU.f;
               var1 = -157783394;
               var1 = fw.w(var1, -1988983030);
               break;
            case -204017568:
               throw new MatchException(null, null);
            case -204017567:
               var10000 = tU.d;
               var1 = -157783394;
               var1 = fw.z(var1, -1444185276);
               break;
            case -204017566:
               J.G(2, 0, 1, 100);
               return null;
            case -204017565:
               var10000 = tU.e;
               var1 = -157783394;
               var1 = fw.A(var1, -838690335);
               break;
            case -204017564:
            default:
               switch (<unrepresentable>.a[var0.ordinal()]) {
                  case 1:
                     var1 = 549580110;
                     var1 = fw.t(var1, 158310025);
                     continue;
                  case 2:
                     var1 = -1524464884;
                     var1 = fw.u(var1, -706413214);
                     continue;
                  case 3:
                     var1 = Math.max(
                           ((-1053842525) / 13 ^ 1614802356)
                              * -546415739,
                           -225435528
                        )
                        ^ -1002661775;
                     continue;
                  case 4:
                     var1 = 1470562105
                        - (1159178121)
                        - -1395077657
                        - (782874607)
                        + (-1127604601);
                     continue;
                  case 5:
                     var1 = 1600446035;
                     var1 = fw.v(var1, -24129761);
                     continue;
                  default:
                     var1 = 1936186037 / (11) * (-106774911) ^ 1839351408;
                     continue;
               }
            case -204017563:
               var10000 = tU.a;
               var1 = -157783394;
               var1 = fw.x(var1, -1916727541);
         }

         switch (var1) {
            case -1053498563:
               throw null;
            case -1053498562:
            default:
               return var10000;
         }
      }
   }

   public void l(BlockPos var1) {
      int var3 = Math.max(Math.max(1870428685, -2137434029), -2031573327)
            * (-1386548855)
         ^ -1217444925
         ^ -1101305692;
      Long2ByteOpenHashMap var2;
      switch (var3) {
         case -2094946671:
            ey.C(1);
            fg.i(
               (boolean)((int)759029452L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("fduvih3bkvg0c", 32) ^ 5263567259054358540L),
               Double.longBitsToDouble(Long.parseUnsignedLong("59fav3hu58tl5", 32) ^ 7736444310842013349L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9ceeg43fmeqsd", 32) ^ -6212205371375260787L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f2sk9svvr5aho", 32) ^ 5661739311078484536L),
               Double.longBitsToDouble(Long.parseUnsignedLong("33ivbrs2v72ns", 32) ^ 8209477038876363516L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bcdeos9ido1d9", 32) ^ 704207383619700137L),
               Double.longBitsToDouble(Long.parseUnsignedLong("br7ke1es1hb4o", 32) ^ -163662255461192552L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fth3n37vn6a7k", 32) ^ -88815139096942348L),
               Double.longBitsToDouble(Long.parseUnsignedLong("urb0g9hbiu9", 32) ^ 4578871111396477897L)
            );
            return;
         case -2094946670:
         default:
            var2 = this.a.get(sC.ac(var1));
            if (var2 != null) {
               var3 = (-1519949118 ^ 1948266730 ^ 530725780) + (1562825854);
            } else {
               var3 = (1740744281 - -963255773) * -482018145 - (60804943);
            }
      }

      while (true) {
         switch (var3) {
            case 738997814:
               this.f -= 1;
               var3 = (1740744281 - (-963255773)) * (-482018145) - 60804943;
               break;
            case 738997815:
               this.j.remove(var1);
               return;
            case 738997816:
               ny.v(
                  (boolean)((int)-613130803L ^ true),
                  (boolean)((int)-866375793L ^ true),
                  (boolean)(1),
                  0,
                  0,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("210942bfsif4k", 32) ^ 2342192944691887252L),
                  (boolean)(1),
                  (boolean)(0),
                  10.0F
               );
               uR.c();
            case 738997819:
               this.h.remove(var1);
               if (this.i.remove(var1)) {
                  var3 = (-865258080) / 9 + 835137603;
               } else {
                  var3 = 1025940326;
                  var3 = fw.m(var3, -2006095717);
               }
               break;
            case 738997817:
               this.k += 1;
               var3 = 1025940326;
               var3 = fw.n(var3, 1512657169);
               break;
            case 738997818:
            default:
               if (var2.remove(var1.asLong()) >= 0) {
                  var3 = 1428817840;
                  var3 = fw.l(var3, -236449651);
               } else {
                  var3 = 1740744281;
                  var3 = fw.k(var3, -1226833960);
               }
         }
      }
   }

   public void m(long var1) {
      int var8 = Math.max(
            Math.max((915571714) + (-952206467), 523685345) * (125328315),
            2068172500
         )
         + 2122026877;

      while (true) {
         switch (var8) {
            case -104767919:
            default:
               this.g.remove(var1);
               Long2ByteOpenHashMap var3 = this.a.remove(var1);
               if (var3 != null) {
                  var8 = -1427955110;
                  var8 = fw.J(var8, -960610197);
               } else {
                  var8 = 980034185 / 15 + (2135380990);
               }

               label53:
               while (true) {
                  switch (var8) {
                     case -2094250696:
                        cg.n(
                           2,
                           (boolean)((int)1358133602L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ki4v65poc5mk", 32) ^ -3863350495590082860L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6k99n9eljv3mh", 32) ^ 3036894321866411729L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fajh41jgnhr68", 32) ^ 5385781842122697928L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3tt0igpgiuk9g", 32) ^ 73203862310179120L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("aarp8vv8luisr", 32) ^ -6525952255842104421L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9jhj88hks8kam", 32) ^ -2754399479048941226L)
                        );
                     case -2094250695:
                     default:
                        this.f = this.f - var3.size();
                        LongIterator var4 = var3.keySet().iterator();
                        var8 = ((-682675776 - (784811985)) / (8) ^ 134133326)
                           - 1096942264
                           - -1779345414;

                        label51:
                        while (true) {
                           switch (var8) {
                              case 463139004:
                                 throw null;
                              case 463139005:
                                 long var5 = (Long)var4.next();
                                 BlockPos var7 = BlockPos.fromLong(var5);
                                 this.h.remove(var7);
                                 if (this.i.remove(var7)) {
                                    var8 = (
                                          Math.max(
                                                776808178 / (15) - -929827769,
                                                681205987
                                             )
                                             ^ -1684673206
                                       )
                                       + (-321233016);
                                 } else {
                                    var8 = 1934621109;
                                    var8 = fw.M(var8, -1118931140);
                                 }

                                 while (true) {
                                    switch (var8) {
                                       case -1913516971:
                                          var8 = -682675776;
                                          var8 = fw.O(var8, 204965390);
                                          continue label51;
                                       case -1913516970:
                                       default:
                                          this.k += 1;
                                          var8 = 1934621109;
                                          var8 = fw.N(var8, -1103186304);
                                          break;
                                       case -1913516969:
                                          throw null;
                                    }
                                 }
                              case 463139006:
                              default:
                                 if (!var4.hasNext()) {
                                    var8 = 980034185;
                                    var8 = fw.K(var8, 48482623);
                                    continue label53;
                                 }

                                 var8 = 651626162;
                                 var8 = fw.L(var8, 2028477903);
                           }
                        }
                     case -2094250694:
                        this.j.removeIf(var2 -> (boolean)(sC.ac(var2) == var1 ? (int)-1278435777L ^ true : 0));
                        return;
                  }
               }
            case -104767918:
               G.m(-1);
               nd.f(Long.parseUnsignedLong("c8hd3ee9sh9sv", 32) ^ 4303854152086673511L);
               var8 = 138842095;
               var8 = fw.I(var8, -348768032);
         }
      }
   }

   public void n() {
      this.a.clear();
      this.g.clear();
      this.f = 0;
      this.h.clear();
      this.k = this.k + this.i.size();
      this.i.clear();
      this.j.clear();
      this.m = (boolean)(0);
   }

   public boolean o(BlockPos var1) {
      int var3 = Math.max(Math.max(-1166654688, 1019371744), -1446951947)
         ^ 1944986088;

      while (true) {
         switch (var3) {
            case 1328300295:
               lr.a();
               GrimCombatCoordinator.pp$2ef9c39d$bridgeSlot(0);
               var3 = -1009974643;
               var3 = fw.ai(var3, -1499028258);
               break;
            case 1328300296:
            default:
               Long2ByteOpenHashMap var2 = this.a.get(sC.ac(var1));
               if (var2 != null) {
                  var3 = Math.max(
                        1988724039 ^ -1475927217 ^ -810394788, -2041939555
                     )
                     + 531638301
                     - 583235472;
               } else {
                  var3 = Math.max(1768322959, 1453218454) / (13)
                     + (101587671);
               }

               while (true) {
                  int var10000;
                  switch (var3) {
                     case 237612511:
                        throw null;
                     case 237612512:
                        var10000 = 1;
                        var3 = -1354265150;
                        var3 = fw.aj(var3, -1414259791);
                        break;
                     case 237612513:
                     default:
                        if (var2.get(var1.asLong()) == c) {
                           var3 = (156814697) - 318012921 ^ -129113456;
                        } else {
                           var3 = Math.max(1768322959, 1453218454) / (13)
                              + 101587671;
                        }
                        continue;
                     case 237612514:
                        var10000 = 0;
                        var3 = Math.max(
                              (-1354265150 - (1163657549)) * (31751267),
                              268340130
                           )
                           + -942423526
                           + 516271547;
                  }

                  while (true) {
                     switch (var3) {
                        case -157811850:
                           Wobble.at(0, Float.intBitsToFloat(0));
                           var3 = (
                                 Math.max(Math.max(-123156890, -467726183), -774766091)
                                    ^ -1871014373
                              )
                              + 1086139458;
                           break;
                        case -157811849:
                        default:
                           return (boolean)var10000;
                     }
                  }
               }
         }
      }
   }

}
