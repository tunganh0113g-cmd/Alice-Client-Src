package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoPushBridge;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.event.events.ResourcePacksReloadedEvent;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class qZ {
   public static final double a = 10.0;
   public static final int b = 200;
   public static final int c = 600;
   public static final int d = 40;
   public static final int e = 80;
   private final List<List<BlockPos>> f = new ArrayList<>();
   private final List<Map<BlockPos, List<Vec3d>>> g = new ArrayList<>();
   private final Set<BlockPos> h = new HashSet<>();
   private final Set<qA> i = new HashSet<>();
   private BlockPos j;
   private int k;
   private final int[] l = new int[3];
   private final int[] m = new int[3];
   private boolean n;
   private boolean o;
   private boolean p;
public void a() {
      this.j = null;
      this.f.clear();
      this.g.clear();
      this.h.clear();
      this.i.clear();
      this.k = 0;
      Arrays.fill(this.l, 0);
      Arrays.fill(this.m, 0);
      this.n = this.o = this.p = (boolean)(0);
   }

   public void b(BlockPos var1, List<bE> var2, Vec3d var3, int var4) {
      this.a();
      this.j = var1.toImmutable();
      this.c(var2, var3, var4);
   }

   public void c(List<bE> var1, Vec3d var2, int var3) {
      int var4 = 1387905843;
      var4 = jc.bt(var4, 1896124392);

      while (true) {
         switch (var4) {
            case -1063010530:
            default:
               if (this.d(var1, var2, var3)) {
                  var4 = Math.max(
                        Math.max(
                           (-140544606) * -2006343005 ^ -953389399, 911901302
                        ),
                        1900960173
                     )
                     + (1330996595);
               } else {
                  var4 = -1717820752;
                  var4 = jc.bs(var4, -1851528507);
               }
               break;
            case -1063010529:
               throw null;
            case -1063010528:
               return;
            case -1063010527:
               this.e(var1, var2, var3);
               return;
         }
      }
   }

   private boolean d(List<bE> var1, Vec3d var2, int var3) {
      int var16 = (1750625801 * -798006243 ^ -731228316)
         + 148268002
         - -1361433648;

      while (true) {
         switch (var16) {
            case 277406833:
               int var4 = var1.size();
               if (var4 > 16384) {
                  var16 = -293798407;
                  var16 = jc.aD(var16, 1042742685);
               } else {
                  var16 = 1022775582;
                  var16 = jc.aC(var16, 1953806067);
               }

               label177: {
                  double[] var5;
                  double[] var6;
                  double[] var7;
                  byte[] var8;
                  byte[] var9;
                  int var10;
                  switch (var16) {
                     case -691110076:
                        break label177;
                     case -691110075:
                     default:
                        return (boolean)(0);
                     case -691110074:
                        var5 = new double[var4];
                        var6 = new double[var4];
                        var7 = new double[var4];
                        var8 = new byte[var4];
                        var9 = new byte[var4];
                        var10 = 0;
                        var16 = -573616178;
                        var16 = jc.aE(var16, -885762862);
                  }

                  label176:
                  while (true) {
                     bE var18;
                     switch (var16) {
                        case 1433353700:
                        default:
                           if (var10 < var4) {
                              var16 = -2042469816 / 7 * (-1993532781)
                                 ^ 457152523
                                 ^ -913323521;
                           } else {
                              var16 = 1812358033;
                              var16 = jc.aF(var16, 1067844778);
                           }
                           continue;
                        case 1433353701:
                           fg.x(-1);
                           return (boolean)((int)1121215764L ^ true);
                        case 1433353702:
                           var18 = (bE)var1.get(var10);
                           if (var18 != null) {
                              var16 = -654338211;
                              var16 = jc.aG(var16, -424308440);
                           } else {
                              var16 = (
                                    Math.max(-353227436 + -994545238, 684683656) + -2100752726
                                       ^ -543374800
                                 )
                                 + -67678147;
                           }
                           break;
                        case 1433353703:
                           int[] var17 = iz.i(var5, var6, var7, var8, var9, var2.x, var2.y, var2.z, var3, this.l, this.m);
                           if (var17 == null) {
                              var16 = 1840670408;
                              var16 = jc.aR(var16, 844061706);
                           } else {
                              var16 = 655414552;
                              var16 = jc.aQ(var16, -1035261313);
                           }

                           switch (var16) {
                              case -1380914884:
                                 U.m(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5ih68pkjgaqfe", 32) ^ 6432486951240428014L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("a8iba89vkvq1l", 32) ^ 1993241143924484149L),
                                    2,
                                    -1,
                                    100,
                                    10,
                                    2,
                                    64,
                                    0
                                 );
                                 Modules.GateHolder.pp$fcdfc3c7$take();
                              case -1380914883:
                                 this.f.clear();
                                 this.g.clear();
                                 this.n = (boolean)(0);
                                 qZ var10000 = this;
                                 if (var17[0] != 0) {
                                    var16 = -1183794093;
                                    var16 = jc.aT(var16, -496592129);
                                 } else {
                                    var16 = 836913000;
                                    var16 = jc.aS(var16, -887552115);
                                 }

                                 while (true) {
                                    int var10001;
                                    switch (var16) {
                                       case -1596098494:
                                          throw null;
                                       case -1596098493:
                                          var10001 = 0;
                                          var16 = 111133728;
                                          var16 = jc.aV(var16, 650119800);
                                          break;
                                       case -1596098492:
                                       default:
                                          var10001 = 1;
                                          var16 = 111133728;
                                          var16 = jc.aU(var16, -295268175);
                                          break;
                                       case -1596098491:
                                          var10001 = 1;
                                          var16 = -12015173;
                                          var16 = jc.aY(var16, 58186275);
                                          break;
                                       case -1596098490:
                                          var10001 = 0;
                                          var16 = (
                                                   -2142844241 + (-123751951)
                                                      ^ -93823362
                                                )
                                                / (15)
                                             - -1222182325;
                                    }

                                    switch (var16) {
                                       case 1081874714:
                                          var10000.p = (boolean)var10001;
                                          this.l[0] = var17[2];
                                          int var11 = var17[4];
                                          int var12 = var17[5];
                                          int var13 = var17[6];
                                          int var14 = var17[7];
                                          int var15 = 8;
                                          this.g(var1, var17, var15, var11);
                                          var15 += var11;
                                          this.g(var1, var17, var15, var12);
                                          var15 += var12;
                                          this.g(var1, var17, var15, var13);
                                          var15 += var13;
                                          this.g(var1, var17, var15, var14);
                                          this.k = var17[3];
                                          return (boolean)(1);
                                       case 1081874715:
                                          throw null;
                                       case 1081874716:
                                    }

                                    var10000.o = (boolean)var10001;
                                    var10000 = this;
                                    if (var17[1] != 0) {
                                       var16 = -2136538669;
                                       var16 = jc.aX(var16, -902388482);
                                    } else {
                                       var16 = 1527371984;
                                       var16 = jc.aW(var16, -1442293908);
                                    }
                                 }
                              case -1380914882:
                              default:
                                 return (boolean)((int)1497269636L ^ true);
                           }
                     }

                     label173:
                     while (true) {
                        switch (var16) {
                           case 1878757950:
                           default:
                              if (var18.b() != null) {
                                 var16 = -1630922058 / 5 ^ -2089467801;
                              } else {
                                 var16 = -353227436;
                                 var16 = jc.aH(var16, 1682979315);
                              }
                              break;
                           case 1878757951:
                              return (boolean)((int)-1793455869L ^ true);
                           case 1878757952:
                              break label173;
                           case 1878757953:
                              dO.m(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6t32c0q7ejp6h", 32) ^ -3351720431619283759L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("o8vu0o0v9t58", 32) ^ 5486508072823485608L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("590nn6avj1466", 32) ^ 7742522506731360454L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3mrjipl52764", 32) ^ 4745513722230938820L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("de3lcesvp19et", 32) ^ 7565674052196541917L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3glr9akml88qo", 32) ^ 8680522621333545816L)
                              );
                              break label173;
                           case 1878757954:
                              if (var18.a() == null) {
                                 var16 = -353227436;
                                 var16 = jc.aI(var16, -576246129);
                              } else {
                                 var16 = Math.max(-1975508644, 2113846890) + -235088938;
                              }
                        }
                     }

                     Vec3d var19 = var18.b();
                     BlockPos var20 = var18.a();
                     var5[var10] = var19.x;
                     var6[var10] = var19.y;
                     var7[var10] = var19.z;
                     if (var18.c()) {
                        var16 = (390924415) / (16)
                           ^ -1263031082
                           ^ -960989808;
                     } else {
                        var16 = ((-1498032079) * (2140134857) ^ -147060307)
                              / 5
                           - -1917467750;
                     }

                     int var10002;
                     switch (var16) {
                        case 1937443265:
                        default:
                           var10002 = 1;
                           var16 = -564639276;
                           var16 = jc.aJ(var16, 1350897233);
                           break;
                        case 1937443266:
                           throw null;
                        case 1937443267:
                           var10002 = 0;
                           var16 = -564639276;
                           var16 = jc.aK(var16, 271186474);
                     }

                     switch (var16) {
                        case -1828824945:
                           iO.s(Float.intBitsToFloat(1065353216));
                           dt.d();
                           return (boolean)((int)-1650269932L ^ true);
                        case -1828824944:
                        default:
                           var8[var10] = (byte)var10002;
                           if (!this.h.contains(var20)) {
                              var16 = -1013142544;
                              var16 = jc.aL(var16, 670400450);
                           } else {
                              var16 = 1014152131 / (7) - 1921144515
                                 ^ -875495248;
                           }
                     }

                     int var63;
                     label164:
                     while (true) {
                        switch (var16) {
                           case 1576097511:
                           default:
                              if (!this.i.contains(new qA(var20, var19))) {
                                 var16 = Math.max(
                                       (214078892) / 8 - -594322367,
                                       -1460369150
                                    )
                                    + (955015286);
                              } else {
                                 var16 = (1014152131) / (7) - (1921144515)
                                    ^ -875495248;
                              }
                              break;
                           case 1576097512:
                              var63 = 0;
                              var16 = (557149683) / (11) / (16)
                                    - -566471214
                                 ^ -1396238902
                                 ^ -616147634;
                              break label164;
                           case 1576097513:
                              break label176;
                           case 1576097514:
                              var63 = 1;
                              var16 = 557149683;
                              var16 = jc.aM(var16, 1558259502);
                              break label164;
                        }
                     }

                     switch (var16) {
                        case 1450358626:
                           GrimCombatCoordinator.observedServerSlot();
                           as.k(100);
                        case 1450358625:
                        default:
                           int var21 = var63;
                           if (var21 != 0) {
                              var16 = -537055339;
                              var16 = jc.aO(var16, -1001603054);
                           } else {
                              var16 = -1801649832;
                              var16 = jc.aN(var16, -1309371518);
                           }

                           switch (var16) {
                              case 975558943:
                                 throw null;
                              case 975558944:
                                 var10002 = 0;
                                 var16 = Math.max(-1335408572, 613152701) / (14)
                                       + -35797996
                                    ^ 1339770180;
                                 break;
                              case 975558945:
                              default:
                                 var10002 = 1;
                                 var16 = Math.max(-1335408572, 613152701) / 14 + -35797996
                                    ^ 1339770180;
                           }

                           switch (var16) {
                              case 1335970276:
                                 du.a();
                                 aq.c(31, 31, (boolean)(0));
                              case 1335970277:
                              default:
                                 var9[var10] = (byte)var10002;
                                 var10++;
                                 var16 = -573616178;
                                 var16 = jc.aP(var16, 1504318778);
                           }
                     }
                  }
               }

               kF.o(1, -4);
               return (boolean)((int)-1137742175L ^ true);
            case 277406834:
               throw null;
            case 277406835:
            default:
               if (iz.a()) {
                  var16 = Math.max(
                           Math.max(-282546824, -895484205) - -238657313,
                           633817836
                        )
                        / (2)
                     - (39502082);
               } else {
                  var16 = -1136185765;
                  var16 = jc.az(var16, -1409407843);
               }
               break;
            case 277406836:
               if (var1 != null) {
                  var16 = -1500234310;
                  var16 = jc.aA(var16, 755400399);
               } else {
                  var16 = -2096479196 - 1921081262;
               }
               break;
            case 277406837:
               if (var2 == null) {
                  var16 = -2096479196 - 1921081262;
               } else {
                  var16 = 1646729413;
                  var16 = jc.aB(var16, -1587629413);
               }
               break;
            case 277406838:
               return (boolean)((int)2106612093L ^ true);
         }
      }
   }

   private void e(List<bE> var1, Vec3d var2, int var3) {
      int var10 = (-569954634) * (-1650935301) - (-1961693568);
      switch (var10) {
         case -1328978959:
            throw null;
         case -1328978958:
         default:
            this.f.clear();
            this.g.clear();
            this.k = 0;
            this.n = false;
            if (!this.H(3)) {
               var10 = -482019585;
               var10 = jc.bT(var10, 574250055);
            } else {
               var10 = 1244737865;
               var10 = jc.bS(var10, 1634877269);
            }
      }

      label161:
      while (true) {
         int var10001;
         switch (var10) {
            case -607607212:
               var10001 = 1;
               var10 = -1726925285;
               var10 = jc.bW(var10, 821510043);
               break;
            case -607607211:
               var10001 = 0;
               var10 = (-1726925285 / 7 * 1037498861 + (-701112727))
                     / (14)
                  + (1367462783);
               break;
            case -607607210:
               break label161;
            case -607607209:
            default:
               if (var1.stream()
                  .anyMatch(
                     var2x -> (boolean)(var2x.c() && !E(var2x, var3) && !this.h.contains(var2x.a()) && !this.i.contains(new qA(var2x.a(), var2x.b()))
                        ? 1
                        : (int)1090581761L ^ true)
                  )) {
                  var10 = 1549494607;
                  var10 = jc.bV(var10, -152757677);
               } else {
                  var10 = 1244737865;
                  var10 = jc.bU(var10, 2082425665);
               }
               continue;
         }

         while (true) {
            switch (var10) {
               case 1508090606:
               default:
                  this.o = (boolean)var10001;
                  ArrayList var4 = new ArrayList();
                  ArrayList var5 = new ArrayList();
                  ArrayList var6 = new ArrayList();
                  ArrayList var7 = new ArrayList();
                  Iterator var8 = var1.iterator();
                  var10 = 372163206;
                  var10 = jc.bX(var10, -1962482190);

                  label153:
                  while (true) {
                     bE var9;
                     switch (var10) {
                        case -1102173440:
                           this.l[0] = Math.max(this.l[0], 40);
                           var10 = 582940064;
                           var10 = jc.co(var10, -559472746);
                           continue;
                        case -1102173439:
                           if (var2 != null) {
                              var10 = (-1048166238) * 941720239 * -725970169 ^ 319166006;
                           } else {
                              var10 = 582940064;
                              var10 = jc.cl(var10, -1208061833);
                           }
                           continue;
                        case -1102173438:
                           this.I();
                           return;
                        case -1102173437:
                           var9 = (bE)var8.next();
                           if (E(var9, var3)) {
                              var10 = (
                                    (224732827) * (745180807) + -145145139
                                       ^ -1605981511
                                 )
                                 - -1842629963;
                           } else {
                              var10 = 651783111;
                              var10 = jc.ca(var10, -512281352);
                           }
                           break;
                        case -1102173436:
                           if (var2.y
                              <= var3 - 2 + Double.longBitsToDouble(Long.parseUnsignedLong("bfjclkai19amv", 32) ^ -8602447105343814877L)) {
                              var10 = 1925841557;
                              var10 = jc.cm(var10, 770969137);
                           } else {
                              var10 = 582940064
                                 + (1015370998)
                                 - (-637196767)
                                 + 957286029;
                           }
                           continue;
                        case -1102173435:
                           if (Stream.<bE>concat(var6.stream(), var7.stream())
                              .anyMatch(
                                 var1x -> (boolean)(var1x.b().y
                                       <= var3 - 2
                                          + Double.longBitsToDouble(Long.parseUnsignedLong("c970i98skivlg", 32) ^ -302743895618824372L)
                                    ? (int)-1626784643L ^ true
                                    : 0)
                              )) {
                              var10 = -1821724254;
                              var10 = jc.cn(var10, -1834677174);
                           } else {
                              var10 = 582940064
                                 + (1015370998)
                                 - (-637196767)
                                 + 957286029;
                           }
                           continue;
                        case -1102173434:
                           throw null;
                        case -1102173433:
                           this.f(var4);
                           this.f(var5);
                           var6.sort(
                              Comparator.comparingLong(
                                 var0 -> -Math.round(var0.b().y * Double.longBitsToDouble(Long.parseUnsignedLong("2ij1poq6ujdhl", 32) ^ 7592006596787025461L))
                              )
                           );
                           this.f(var6);
                           this.f(var7);
                           if (var6.isEmpty()) {
                              var10 = (-747828333) / 10
                                 - (-1182370101)
                                 - (1011255074);
                           } else {
                              var10 = (1075784703) / (14) / (16)
                                 ^ 99918226;
                           }

                           label150:
                           while (true) {
                              switch (var10) {
                                 case 96332190:
                                    if (!var5.isEmpty()) {
                                       var10 = (819480490)
                                          + (-647877680)
                                          - -513020889
                                          + (-588291506);
                                    } else {
                                       var10 = 1075784703 / (14) / 16 ^ 99918226;
                                    }
                                    break;
                                 case 96332191:
                                    break label161;
                                 case 96332192:
                                    var10001 = 0;
                                    var10 = -2041302733 + 702640044 - (602745570);
                                    break label150;
                                 case 96332193:
                                    var10001 = 1;
                                    var10 = (-2041302733) + (702640044) - 602745570;
                                    break label150;
                                 case 96332194:
                                 default:
                                    if (var7.isEmpty()) {
                                       var10 = -1307600033
                                          + -1944092118
                                          - (1755025651)
                                          + 808082701;
                                    } else {
                                       var10 = 1075784703;
                                       var10 = jc.cj(var10, 204171929);
                                    }
                                    break;
                                 case 96332195:
                                    if (var4.isEmpty()) {
                                       var10 = 1342188074;
                                       var10 = jc.ck(var10, -174301516);
                                    } else {
                                       var10 = (819480490)
                                          + -647877680
                                          - -513020889
                                          + (-588291506);
                                    }
                              }
                           }

                           switch (var10) {
                              case -1941408260:
                                 throw null;
                              case -1941408259:
                              default:
                                 this.p = (boolean)var10001;
                                 if (!this.p) {
                                    var10 = ((-109250389) * -707722873 ^ 412343685) - (-2103777881);
                                 } else {
                                    var10 = (582940064)
                                       + 1015370998
                                       - (-637196767)
                                       + (957286029);
                                 }
                                 continue;
                           }
                        case -1102173432:
                        default:
                           if (var8.hasNext()) {
                              var10 = 1093178968;
                              var10 = jc.bZ(var10, -462209097);
                           } else {
                              var10 = 2114425484;
                              var10 = jc.bY(var10, -1468249126);
                           }
                           continue;
                     }

                     while (true) {
                        ArrayList var10000;
                        switch (var10) {
                           case -790462602:
                              var10 = Math.max((372163206) * 1898751511, -2051563651)
                                 - 655373058;
                              continue label153;
                           case -790462601:
                              var10 = 372163206;
                              var10 = jc.ci(var10, -1597941120);
                              continue label153;
                           case -790462600:
                              if (var9.b().distanceTo(var2) > Double.longBitsToDouble(Long.parseUnsignedLong("3egvirqpvl3m9", 32) ^ 8604112651430825673L)) {
                                 var10 = -310306156;
                                 var10 = jc.cg(var10, 1101804721);
                              } else {
                                 var10 = (1778695899) / (12)
                                    + (-1302132975)
                                    - -363445719;
                              }
                              continue;
                           case -790462599:
                              eH.H(
                                 2,
                                 2,
                                 1,
                                 1,
                                 1000,
                                 2
                              );
                           case -790462592:
                              var10000 = var5;
                              var10 = -526147428 / (14)
                                 ^ -2142282107;
                              break;
                           case -790462598:
                              var6.add(var9);
                              var10 = 930046015;
                              var10 = jc.ch(var10, -2128985202);
                              continue;
                           case -790462597:
                              var10000 = var4;
                              var10 = -1969837205;
                              var10 = jc.cb(var10, 887602501);
                              break;
                           case -790462596:
                              var7.add(var9);
                              var10 = 372163206;
                              var10 = jc.ce(var10, -1702364691);
                              continue label153;
                           case -790462595:
                              if (var9.c()) {
                                 var10 = (-346250595) / 2
                                    - (1361134870)
                                    - (1671918305)
                                    - (1879251420);
                              } else {
                                 var10 = 1148321493;
                                 var10 = jc.cd(var10, -1571186357);
                              }
                              continue;
                           case -790462594:
                           default:
                              if (var9.c()) {
                                 var10 = (2061859605 + 1977029688 ^ -726575346)
                                    - (1395349699);
                              } else {
                                 var10 = -226646039 * (-1547860843) - 1859739426;
                              }
                              continue;
                           case -790462593:
                              if (this.o) {
                                 var10 = Math.max(-1512134507, 416949148) ^ -935830300;
                              } else {
                                 var10 = 1778695899;
                                 var10 = jc.cf(var10, -300069689);
                              }
                              continue;
                        }

                        switch (var10) {
                           case 2106447356:
                           default:
                              var10000.add(var9);
                              var10 = 930046015;
                              var10 = jc.cc(var10, -1197606403);
                              break;
                           case 2106447357:
                              throw null;
                        }
                     }
                  }
               case 1508090607:
                  ow.g(
                     Double.longBitsToDouble(Long.parseUnsignedLong("938omlupvme9s", 32) ^ -3340801554684102340L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("86ch0omvbbrik", 32) ^ -4365359380125323692L)
                  );
                  eH.S(1000, 2, 2);
                  var10 = (-1072634563 * 545405631 - -462045192 ^ 1430236587)
                        * -724750449
                     ^ -1879397072;
            }
         }
      }

      ResourcePacksReloadedEvent.get();
   }

   private void f(List<bE> var1) {
      int var6 = -293669349;
      var6 = jc.bc(var6, 121272440);
      switch (var6) {
         case -868178660:
         default:
            LinkedHashMap var2 = new LinkedHashMap();
            Iterator var3 = var1.iterator();
            var6 = 1222501378;
            var6 = jc.aZ(var6, 2067353507);

            label42:
            while (true) {
               bE var4;
               List var5;
               switch (var6) {
                  case 1130264950:
                  default:
                     if (var3.hasNext()) {
                        var6 = 1727677427 + -1004552729 - (-407140253);
                     } else {
                        var6 = (-1186172839) / 16 + (-243927142)
                           ^ -1370175527;
                     }
                     continue;
                  case 1130264951:
                     var4 = (bE)var3.next();
                     var5 = var2.computeIfAbsent(var4.a(), var0 -> new ArrayList());
                     if (!var5.contains(var4.b())) {
                        var6 = Math.max(
                              Math.max(Math.max(855336051, 1456703117), -740535279),
                              -864805615
                           )
                           - (870893181);
                     } else {
                        var6 = 819846713;
                        var6 = jc.ba(var6, -1492371295);
                     }
                     break;
                  case 1130264952:
                     cF.e(
                        2,
                        -1,
                        -2,
                        10,
                        1,
                        1,
                        (boolean)(0)
                     );
                     bi.a();
                     var6 = 757276751 * (1639916475) - (1741071546);
                     continue;
                  case 1130264953:
                     var2.replaceAll((var0, var1x) -> List.copyOf(var1x));
                     this.f.add(List.copyOf(var2.keySet()));
                     this.g.add(Map.copyOf(var2));
                     return;
               }

               while (true) {
                  switch (var6) {
                     case 585809936:
                     default:
                        var5.add(var4.b());
                        var6 = Math.max(819846713, -1111062098) + (-234036775);
                        break;
                     case 585809937:
                        throw null;
                     case 585809938:
                        var6 = 1222501378;
                        var6 = jc.bb(var6, -1845820927);
                        continue label42;
                  }
               }
            }
         case -868178659:
            throw null;
      }
   }

   private void g(List<bE> var1, int[] var2, int var3, int var4) {
      int var9 = 1000800515;
      var9 = jc.ay(var9, -1210083280);
      switch (var9) {
         case -1576496434:
         default:
            LinkedHashMap var5 = new LinkedHashMap();
            int var6 = 0;
            var9 = ((-1177869397) - 2002281506) * 1644841447 - 416524324;

            label33:
            while (true) {
               bE var7;
               List var8;
               switch (var9) {
                  case -2102444679:
                     var7 = (bE)var1.get(var2[var3 + var6]);
                     var8 = var5.computeIfAbsent(var7.a(), var0 -> new ArrayList());
                     if (!var8.contains(var7.b())) {
                        var9 = -444425120;
                        var9 = jc.ax(var9, -734478618);
                     } else {
                        var9 = Math.max(-796541307 + 360651271, 1948432943)
                           - 1166122720
                           + (-474727593);
                     }
                     break;
                  case -2102444678:
                     throw null;
                  case -2102444677:
                  default:
                     if (var6 < var4) {
                        var9 = 2098775702;
                        var9 = jc.aw(var9, 1071439911);
                     } else {
                        var9 = Math.max(-2144862067, -2101881791) ^ 1632573;
                     }
                     continue;
                  case -2102444676:
                     var5.replaceAll((var0, var1x) -> List.copyOf(var1x));
                     this.f.add(List.copyOf(var5.keySet()));
                     this.g.add(Map.copyOf(var5));
                     return;
               }

               while (true) {
                  switch (var9) {
                     case 307582629:
                     default:
                        var8.add(var7.b());
                        var9 = Math.max((-796541307) + 360651271, 1948432943)
                           - 1166122720
                           + -474727593;
                        break;
                     case 307582630:
                        var6++;
                        var9 = ((-1177869397) - 2002281506) * 1644841447
                           - 416524324;
                        continue label33;
                     case 307582631:
                        nk.v();
                        var9 = ((-1808081573) + -1762342079)
                              * (1407809979)
                              * (-1181941961)
                              * (1053770069)
                           + 1072944592;
                  }
               }
            }
         case -1576496433:
      }
   }

   public Vec3d h(BlockPos var1) {
      int var2 = 968100149 + 899093135;

      Vec3d var10000;
      label35:
      while (true) {
         switch (var2) {
            case 1867193278:
               if (!this.s()) {
                  var2 = 1095651783;
                  var2 = jc.d(var2, -273842267);
               } else {
                  var2 = (-1267761947) / 7 + 2048302131;
               }
               break;
            case 1867193279:
               var10000 = this.i(this.k, var1);
               var2 = Math.max(2029421533, -199403501) - -1006313363;
               break label35;
            case 1867193280:
               G.o(3);
               var2 = -1382689969;
               var2 = jc.a(var2, 294172444);
               break;
            case 1867193281:
               if (this.j != null) {
                  var2 = (1714337034) / (16) + (827521860) + 932525354;
               } else {
                  var2 = -1267761947 / 7 + 2048302131;
               }
               break;
            case 1867193282:
               var10000 = null;
               var2 = Math.max(2029421533, -199403501) - (-1006313363);
               break label35;
            case 1867193283:
               if (this.h.contains(var1)) {
                  var2 = -1267761947;
                  var2 = jc.e(var2, -1679148046);
               } else {
                  var2 = (
                        Math.max(928781115 + -1855535238, -1999417835)
                              + (949571143)
                           ^ 27081461
                     )
                     + (1854540214);
               }
               break;
            case 1867193284:
            default:
               this.I();
               if (var1 != null) {
                  var2 = 1041090346;
                  var2 = jc.c(var2, 1198377521);
               } else {
                  var2 = -1267761947;
                  var2 = jc.b(var2, 1321793716);
               }
         }
      }

      switch (var2) {
         case -1259232401:
            nV.e(
               (boolean)(0),
               (boolean)(0),
               (boolean)((int)-764159743L ^ true),
               (boolean)(1),
               (boolean)((int)2120668364L ^ true),
               false
            );
            return null;
         case -1259232400:
         default:
            return var10000;
      }
   }

   private Vec3d i(int var1, BlockPos var2) {
      int var4 = -1307562866
            / 3
            * (-1579885571)
            * -92378093
            / (5)
         - (-951883724);

      while (true) {
         switch (var4) {
            case 553420815:
               mJ.h(
                  3,
                  1,
                  2,
                  -6,
                  32,
                  -1,
                  1000,
                  2
               );
               var4 = Math.max(687241693, 976683881) / 10
                  - (-1529128987);
               break;
            case 553420816:
            default:
               List var3 = this.g.get(var1).get(var2);
               if (var3 != null) {
                  var4 = 1536310601;
                  var4 = jc.J(var4, 93248710);
               } else {
                  var4 = Math.max(1329710559, -239033986)
                        + (-910438697)
                        - (-1614410187)
                        - -1436438233
                     ^ -2069787401;
               }

               while (true) {
                  switch (var4) {
                     case 1249139114:
                     default:
                        if (this.h.contains(var2)) {
                           var4 = Math.max(1329710559, -239033986)
                                 + (-910438697)
                                 - -1614410187
                                 - (-1436438233)
                              ^ -2069787401;
                        } else {
                           var4 = (
                                    -696145146 * -2139313703 - (1426195671)
                                       ^ 325064072
                                 )
                                 / 10
                              ^ -1243922198;
                        }
                        break;
                     case 1249139115:
                        throw null;
                     case 1249139116:
                        return var3.stream()
                           .filter(var2x -> (boolean)(!this.i.contains(new qA(var2, var2x)) ? 1 : 0))
                           .findFirst()
                           .orElse(null);
                     case 1249139117:
                        return null;
                  }
               }
         }
      }
   }

   public boolean j(BlockPos var1) {
      int var2 = 624749493;
      var2 = jc.bh(var2, 794747041);

      while (true) {
         int var10000;
         switch (var2) {
            case -94257631:
               var10000 = 0;
               var2 = 1135023865 / (14) + (110599961);
               break;
            case -94257630:
               if (this.j.equals(var1)) {
                  var2 = 1836712919;
                  var2 = jc.bf(var2, -1489424533);
               } else {
                  var2 = (1235536799) * (-1506557703) * (1671698219) + -1809534444;
               }
               continue;
            case -94257629:
            default:
               if (this.j != null) {
                  var2 = 592275601;
                  var2 = jc.be(var2, -1809592526);
               } else {
                  var2 = 1235536799;
                  var2 = jc.bd(var2, -322293107);
               }
               continue;
            case -94257628:
               var10000 = 1;
               var2 = 1135023865;
               var2 = jc.bg(var2, 1504973987);
               break;
            case -94257627:
               throw null;
         }

         while (true) {
            switch (var2) {
               case 191673094:
               default:
                  return (boolean)var10000;
               case 191673095:
                  ai.v(1, 2);
                  var2 = 269085074 * -2039127297 + 1366550471;
            }
         }
      }
   }

   public void k() {
      int var2 = (-1767376681) - (-448524518) ^ 1440223615;

      while (true) {
         switch (var2) {
            case -457443138:
               GuiSettings.SortMode.values();
               cg.c(-4);
            case -457443134:
            default:
               if (this.j != null) {
                  var2 = -2075393558 * -537073741 * (-376740219)
                     - 1451800915;
               } else {
                  var2 = -262742263;
                  var2 = jc.cy(var2, 2090074634);
               }
               break;
            case -457443137:
               int[] var1 = iz.k(this.k, this.p, (boolean)((int)930009086L ^ true), this.l, this.m, this.K());
               if (var1 != null) {
                  var2 = 285692142 / 5 - (-1666443240);
                  switch (var2) {
                     case 1723581668:
                     default:
                        this.k = var1[0];
                        this.l[0] = var1[1];
                        return;
                     case 1723581669:
                        qY.h();
                        FluidWork.setSupplyShortage((boolean)(1), (boolean)((int)1574117680L ^ true));
                        return;
                  }
               }

               var2 = 1317135753;
               var2 = jc.cC(var2, 984911656);
               break;
            case -457443136:
               this.l[0] = 40;
               this.J();
               return;
            case -457443135:
               if (iz.a()) {
                  var2 = Math.max((346467511) / (7), 1868557427)
                        - (-855056252)
                     ^ 1189933904;
               } else {
                  var2 = 1317135753;
                  var2 = jc.cB(var2, 617141252);
               }
               break;
            case -457443133:
               if (this.p) {
                  var2 = -262742263;
                  var2 = jc.cA(var2, -647206251);
               } else {
                  var2 = -1842196820;
                  var2 = jc.cz(var2, -260412517);
               }
               break;
            case -457443132:
               return;
         }
      }
   }

   public int l() {
      int var1 = (508496137 - -230540846) / (14) - 82427029;

      int var10000;
      label20:
      while (true) {
         switch (var1) {
            case -29638674:
            default:
               this.I();
               if (this.j == null) {
                  var1 = Math.max((2108849572) * 194945569 ^ 1180353860, -375067456)
                        / (7)
                     - 12573544;
               } else {
                  var1 = -1187021945;
                  var1 = jc.dd(var1, 1228904520);
               }
               break;
            case -29638673:
               var10000 = -1;
               var1 = Math.max(
                     Math.max(485788295 - (174072604), -1666759444),
                     -1491799468
                  )
                  + 2039525200
                  + -655234061;
               break label20;
            case -29638672:
               kN.a();
               var1 = -331923408;
               var1 = jc.dc(var1, 1438460151);
               break;
            case -29638671:
               var10000 = this.k;
               var1 = 485788295;
               var1 = jc.de(var1, 902789755);
               break label20;
         }
      }

      switch (var1) {
         case 1696006831:
            fl.d(
               Float.intBitsToFloat(1065353216),
               Float.intBitsToFloat(-1069547520),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1073741824)
            );
         case 1696006830:
         default:
            return var10000;
      }
   }

   public boolean m() {
      int var1 = 1784223072;
      var1 = jc.cx(var1, -385808755);

      while (true) {
         int var10000;
         switch (var1) {
            case -672429198:
            default:
               this.I();
               if (this.j != null) {
                  var1 = -929228030;
                  var1 = jc.ct(var1, -1476352200);
               } else {
                  var1 = 1524825466;
                  var1 = jc.cs(var1, 533876342);
               }
               continue;
            case -672429197:
               if (this.k < (2)) {
                  var1 = 1712074795;
                  var1 = jc.cv(var1, -1130360154);
               } else {
                  var1 = 1524825466;
                  var1 = jc.cu(var1, 1774841984);
               }
               continue;
            case -672429196:
               var10000 = 1;
               var1 = -1878444221 / (5)
                  + (1375262057)
                  - -245583275
                  + 221426225;
               break;
            case -672429195:
               return (boolean)(1);
            case -672429194:
               var10000 = 0;
               var1 = -1878444221;
               var1 = jc.cw(var1, -2123560063);
         }

         switch (var1) {
            case 1466582712:
               throw null;
            case 1466582713:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean n() {
      int var2 = 2082393102;
      var2 = jc.cH(var2, 1564723945);

      label51:
      while (true) {
         switch (var2) {
            case 2126473886:
               return this.o();
            case 2126473887:
               break label51;
            case 2126473888:
            default:
               if (this.j == null) {
                  var2 = 1139409585;
                  var2 = jc.cD(var2, -929748705);
               } else {
                  var2 = ((-4463938) - (157090305)) * (-630323815) ^ -487494825;
               }
               break;
            case 2126473889:
               int[] var1 = iz.k(this.k, this.p, (boolean)(0), this.l, this.m, this.K());
               if (var1 == null) {
                  var2 = Math.max(
                           96362489 ^ -1271560928 ^ -870638102, -2060614935
                        )
                        / (10)
                     + (1915809869);
                  break;
               }

               var2 = 1984199642;
               var2 = jc.cF(var2, -1794933055);

               int var10000;
               label48:
               while (true) {
                  switch (var2) {
                     case 721691377:
                        var10000 = 0;
                        var2 = (-1982933927) * -789361659
                           + -843453357
                           + (-529037119);
                        break label48;
                     case 721691378:
                        var10000 = 1;
                        var2 = -1982933927 * -789361659
                           + -843453357
                           + -529037119;
                        break label48;
                     case 721691379:
                        break label51;
                     case 721691380:
                     default:
                        if (var1[2] != 0) {
                           var2 = -1626506675;
                           var2 = jc.cG(var2, 1857754120);
                        } else {
                           var2 = -1858444441 * (76555107) ^ -2145409244;
                        }
                  }
               }

               switch (var2) {
                  case -1497299248:
                     throw null;
                  case -1497299247:
                  default:
                     return (boolean)var10000;
               }
            case 2126473890:
               if (iz.a()) {
                  var2 = (Math.max(379217852, -967282048) + (1430932027))
                        / (14)
                     ^ 2030797442;
               } else {
                  var2 = 96362489;
                  var2 = jc.cE(var2, -1320840744);
               }
               break;
            case 2126473891:
               return (boolean)((int)1267154076L ^ true);
         }
      }

      wk.b(
         Float.intBitsToFloat(0),
         Double.longBitsToDouble(Long.parseUnsignedLong("28seupk24ielr", 32) ^ -7241261753713476933L),
         Double.longBitsToDouble(Long.parseUnsignedLong("4enivbfvnk9ua", 32) ^ 538847954157053898L)
      );
      oV.g(1, 12);
      return (boolean)GrimCombatCoordinator.sentUtilityItemCount();
   }

   private boolean o() {
      int var4 = -1008015398;
      var4 = jc.aq(var4, -1020671591);
      switch (var4) {
         case 418738529:
         default:
            int var1 = 2;
            var4 = 1048655718;
            var4 = jc.ai(var4, -1655123755);

            label57:
            while (true) {
               switch (var4) {
                  case 1446611094:
                     var4 = -465572387;
                     var4 = jc.al(var4, -1414227016);
                     break;
                  case 1446611095:
                     if (this.H(var1)) {
                        var4 = 697956432 * (-608324073)
                           + (1607162214);
                     } else {
                        var4 = 1850620175;
                        var4 = jc.ak(var4, -1953038940);
                     }
                     break;
                  case 1446611096:
                  default:
                     if (var1 < this.f.size()) {
                        var4 = Math.max(81250687, -341702671) + 1265942901
                           ^ -597787183
                           ^ -1716036345
                           ^ 1134305973;
                     } else {
                        var4 = 1022886223;
                        var4 = jc.aj(var4, 2123112956);
                     }
                     break;
                  case 1446611097:
                     return (boolean)((int)263937750L ^ true);
                  case 1446611098:
                     Iterator var2 = this.f.get(var1).iterator();
                     var4 = 252650847;
                     var4 = jc.am(var4, 330031647);

                     while (true) {
                        switch (var4) {
                           case 1083155017:
                              BlockPos var3 = (BlockPos)var2.next();
                              if (this.i(var1, var3) != null) {
                                 var4 = -796769390;
                                 var4 = jc.ao(var4, 952450476);
                              } else {
                                 var4 = Math.max(
                                       -1915905629 / (11) ^ -1878464155,
                                       1014775378
                                    )
                                    + (-1337030905);
                              }

                              switch (var4) {
                                 case 367346099:
                                    var4 = ((252650847) + (1092193155)) / (8)
                                          + (49139885)
                                          - (-1957171898)
                                       ^ -1055564856;
                                    continue;
                                 case 367346100:
                                 default:
                                    return (boolean)(1);
                                 case 367346101:
                                    throw null;
                              }
                           case 1083155018:
                              U.m(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("daa1v1940cjbl", 32) ^ -7698834249599267467L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7ijehdlde4mpq", 32) ^ 4129186700975037242L),
                                 64,
                                 31,
                                 1,
                                 -4,
                                 100,
                                 1,
                                 2
                              );
                              var4 = (240004422) * (758404521)
                                 + (567591221)
                                 - -615761819;
                              break;
                           case 1083155019:
                           default:
                              if (!var2.hasNext()) {
                                 var4 = -465572387;
                                 var4 = jc.an(var4, -1448390867);
                                 continue label57;
                              }

                              var4 = 1862321292
                                 - -1639986372
                                 - -1875814649;
                        }
                     }
                  case 1446611099:
                     var1++;
                     var4 = 1048655718;
                     var4 = jc.ap(var4, -1548726513);
                     break;
                  case 1446611100:
                     throw null;
               }
            }
         case 418738530:
            qk.h(Double.longBitsToDouble(Long.parseUnsignedLong("ocpj191v0ndc", 32) ^ 5506269613596368300L));
            td.a();
            return (boolean)(1);
      }
   }

   public boolean p(BlockPos var1) {
      int var2 = (23064554 - (-1875140122) ^ 1446454810)
            * (-1368617653)
            * 1899542005
         ^ 91504675;

      int var10000;
      label29:
      while (true) {
         switch (var2) {
            case -687402641:
               GuiDraw.mix(-1, -1, Float.intBitsToFloat(1092616192));
               nd.m(
                  (boolean)(1),
                  Long.parseUnsignedLong("akuiovma8rn1o", 32) ^ -6162515293960807367L,
                  Long.parseUnsignedLong("fscjg5hu878b7", 32) ^ -129918102870449817L,
                  Long.parseUnsignedLong("1dita63igptnh", 32) ^ 1642593616084662003L
               );
            case -687402642:
               if (!this.m()) {
                  var2 = 1813124756;
                  var2 = jc.at(var2, 1004298938);
               } else {
                  var2 = -848580918;
                  var2 = jc.as(var2, 1933875244);
               }
               break;
            case -687402640:
               var10000 = 1;
               var2 = -63967161;
               var2 = jc.au(var2, 965927344);
               break label29;
            case -687402639:
            default:
               if (this.j(var1)) {
                  var2 = 1894336791;
                  var2 = jc.ar(var2, -1961127826);
               } else {
                  var2 = ((-848580918) * (-1196486129) ^ 1808343775 ^ 115627080)
                        * (1077225209)
                     + 1896176953;
               }
               break;
            case -687402638:
               var10000 = 0;
               var2 = -63967161;
               var2 = jc.av(var2, 63607638);
               break label29;
         }
      }

      while (true) {
         switch (var2) {
            case 2069306133:
            default:
               return (boolean)var10000;
            case 2069306134:
               oX.q(
                  16,
                  0,
                  2,
                  1,
                  1,
                  0
               );
               var2 = ((1606944370) - (-987394629)) * 819987711 + 657224090;
         }
      }
   }

   public boolean q(BlockPos var1) {
      int var2 = 200861911;
      var2 = jc.dm(var2, -1194818405);

      while (true) {
         int var10000;
         switch (var2) {
            case -904879412:
               if (!this.n) {
                  var2 = -1449592027;
                  var2 = jc.dk(var2, 872573881);
               } else {
                  var2 = (-219683410 + 1091772980) / 3 + -1195575929;
               }
               continue;
            case -904879411:
               hu.c();
               return (boolean)((int)-1724395798L ^ true);
            case -904879410:
               var10000 = 1;
               var2 = -1332450847;
               var2 = jc.dl(var2, 585265702);
               break;
            case -904879409:
               if (this.k == (3)) {
                  var2 = -992636517;
                  var2 = jc.dj(var2, 284052466);
               } else {
                  var2 = (-219683410 + 1091772980) / (3) + (-1195575929);
               }
               continue;
            case -904879408:
               if (this.k != 1) {
                  var2 = 1715914557;
                  var2 = jc.di(var2, -77493065);
               } else {
                  var2 = -992636517;
                  var2 = jc.dh(var2, 1077124239);
               }
               continue;
            case -904879407:
            default:
               if (this.j(var1)) {
                  var2 = Math.max(
                        ((2112095831) - (809423703)) * (1786854615) + -397266237,
                        784567689
                     )
                     + (-1689447097);
               } else {
                  var2 = -219683410;
                  var2 = jc.dg(var2, -1195537345);
               }
               continue;
            case -904879406:
               var10000 = 0;
               var2 = -2051109978 - (-1288706588)
                  ^ 917963463
                  ^ -1867610527;
         }

         while (true) {
            switch (var2) {
               case 1956061540:
               default:
                  return (boolean)var10000;
               case 1956061541:
                  du.a();
                  wa.b(Double.longBitsToDouble(Long.parseUnsignedLong("2afo70dc72oa4", 32) ^ 2683871613886226756L));
                  var2 = 304489422;
                  var2 = jc.df(var2, -1642649710);
            }
         }
      }
   }

   public boolean r() {
      int var1 = -1255169389;
      var1 = jc.bN(var1, 664751010);

      while (true) {
         int var10000;
         switch (var1) {
            case -684141988:
               if (this.k == 2) {
                  var1 = -552611615;
                  var1 = jc.bL(var1, 421159851);
               } else {
                  var1 = (1310292450 * 1266854997 - 1282765355) / 9
                     + (-1268775958)
                     - -654248741;
               }
               continue;
            case -684141987:
               var10000 = 1;
               var1 = -38862936 / (6) + 1031697890 ^ 1247756281;
               break;
            case -684141986:
               if (this.k != 0) {
                  var1 = -1598948611;
                  var1 = jc.bK(var1, -2046648766);
               } else {
                  var1 = -552611615;
                  var1 = jc.bJ(var1, -1664894569);
               }
               continue;
            case -684141985:
            default:
               if (this.j != null) {
                  var1 = -741862640;
                  var1 = jc.bI(var1, 1038661689);
               } else {
                  var1 = ((1310292450) * (1266854997) - 1282765355)
                        / 9
                     + (-1268775958)
                     - -654248741;
               }
               continue;
            case -684141984:
               throw null;
            case -684141983:
               var10000 = 0;
               var1 = -38862936;
               var1 = jc.bM(var1, 84928429);
         }

         switch (var1) {
            case 2000985990:
               qk.o(Double.longBitsToDouble(Long.parseUnsignedLong("3mr4ndnbhgvp2", 32) ^ 327803370907139874L));
            case 2000985991:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean s() {
      int var1 = -294919132;
      var1 = jc.ab(var1, 106513270);

      while (true) {
         int var10000;
         switch (var1) {
            case 1475713742:
               var10000 = 1;
               var1 = -373348903;
               var1 = jc.aa(var1, -556656883);
               break;
            case 1475713743:
               var10000 = 0;
               var1 = Math.max(
                     Math.max(-373348903, 644995204) + (1636826733), -913566703
                  )
                  ^ 1214309652;
               break;
            case 1475713744:
               if (this.k >= this.f.size()) {
                  var1 = 1816831934;
                  var1 = jc.Z(var1, 316273783);
               } else {
                  var1 = Math.max(-1098125139, -767509248) / (11) - -1545487311;
               }
               continue;
            case 1475713745:
            default:
               if (this.j != null) {
                  var1 = 927515828;
                  var1 = jc.Y(var1, 165717441);
               } else {
                  var1 = Math.max(-1098125139, -767509248) / 11
                     - (-1545487311);
               }
               continue;
            case 1475713746:
               gQ.f();
               return (boolean)(0);
         }

         switch (var1) {
            case -2115178236:
               return (boolean)dA.A((boolean)(1), -1);
            case -2115178235:
            default:
               return (boolean)var10000;
         }
      }
   }

   public Set<BlockPos> t() {
      return Set.copyOf(this.h);
   }

   public List<BlockPos> u() {
      int var1 = Math.max(Math.max(-1338846600, -1208408541), 717959095)
            / 7
         ^ -1742885081;

      while (true) {
         List var10000;
         switch (var1) {
            case -1644123658:
            default:
               this.I();
               if (!this.s()) {
                  var1 = (661618964)
                     - (661946879)
                     + (866773023)
                     - (230799384)
                     - (-2047108996)
                     - (31911079);
               } else {
                  var1 = -106635285;
                  var1 = jc.cp(var1, 1751456127);
               }
               continue;
            case -1644123657:
               return null;
            case -1644123656:
               var10000 = this.f
                  .get(this.k)
                  .stream()
                  .filter(var1x -> (boolean)(this.i(this.k, var1x) != null ? 1 : (int)-1424725296L ^ true))
                  .limit(Long.parseUnsignedLong("2qrqqqnd1eald", 32) ^ 3273935328655125157L)
                  .toList();
               var1 = 1990412729;
               var1 = jc.cr(var1, -2121979052);
               break;
            case -1644123655:
               if (this.j == null) {
                  var1 = -106635285 / (14) * 764644807 + 2057634948;
               } else {
                  var1 = 874248067;
                  var1 = jc.cq(var1, 905935122);
               }
               continue;
            case -1644123654:
               var10000 = List.of();
               var1 = 1440905070
                  + (316032692)
                  - 217474854
                  + (-1077230675);
         }

         switch (var1) {
            case 462232232:
               gT.m(100);
               my.q(-5);
               return null;
            case 462232233:
            default:
               return var10000;
         }
      }
   }

   public void v(List<BlockPos> var1) {
      this.h.addAll(var1);
      this.n = (boolean)(0);
      this.I();
   }

   public boolean w(BlockPos var1, Vec3d var2) {
      int var3 = -204246922;
      var3 = jc.bH(var3, -665790042);

      while (true) {
         switch (var3) {
            case 33603190:
               this.i.add(new qA(var1.toImmutable(), var2));
               this.n = (boolean)(0);
               this.I();
               return (boolean)(1);
            case 33603191:
               if (!var2.equals(this.h(var1))) {
                  var3 = 1415556099;
                  var3 = jc.bG(var3, -1210535914);
               } else {
                  var3 = Math.max(-107982896, -1071334204) ^ -74387034;
               }
               break;
            case 33603192:
               return (boolean)((int)1887232651L ^ true);
            case 33603193:
               vS.w((boolean)((int)778602039L ^ true), (boolean)((int)795104268L ^ true), (boolean)(0));
               ja.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fh6e6mdos3q52", 32) ^ -5144862625284101982L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d31l54p92ih6a", 32) ^ -7960493707324996406L)
               );
               return (boolean)((int)-339839861L ^ true);
            case 33603194:
            default:
               if (var2 != null) {
                  var3 = 1946449607;
                  var3 = jc.bF(var3, -412670215);
               } else {
                  var3 = 1415556099;
                  var3 = jc.bE(var3, 309281990);
               }
         }
      }
   }

   public boolean x(List<BlockPos> var1) {
      int var6 = 547919627;
      var6 = jc.X(var6, -2127167229);

      while (true) {
         switch (var6) {
            case -1067313185:
               if (var1 != null) {
                  var6 = -1963627037;
                  var6 = jc.O(var6, 2089189780);
               } else {
                  var6 = Math.max(185597342, 1213655524) / 11
                     ^ 1398102867
                     ^ -1784363754;
               }
               break;
            case -1067313184:
               if (!this.s()) {
                  var6 = 666618788;
                  var6 = jc.N(var6, 805327811);
               } else {
                  var6 = 185597342;
                  var6 = jc.M(var6, -467820130);
               }
               break;
            case -1067313183:
               ar.c(
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(1120403456),
                  -1.0,
                  (boolean)((int)1250860900L ^ true),
                  (boolean)(1)
               );
               dA.u(31, 2);
               return (boolean)(1);
            case -1067313182:
               ArrayList var2 = new ArrayList();
               Iterator var3 = var1.iterator();
               var6 = 533344289;
               var6 = jc.P(var6, 845139166);

               label92:
               while (true) {
                  BlockPos var4;
                  switch (var6) {
                     case -1213687381:
                        var4 = (BlockPos)var3.next();
                        if (var4 == null) {
                           var6 = -553399923 * (686599539)
                              - (2073380420);
                        } else {
                           var6 = 1152600064;
                           var6 = jc.S(var6, -449254082);
                        }
                        break;
                     case -1213687380:
                     default:
                        if (var3.hasNext()) {
                           var6 = 1714126791;
                           var6 = jc.R(var6, -1286699110);
                        } else {
                           var6 = 941973991;
                           var6 = jc.Q(var6, -268109568);
                        }
                        continue;
                     case -1213687379:
                        boolean var7 = this.i.addAll(var2);
                        if (var7) {
                           var6 = Math.max(-294959448 - (-1567065685), 1030241842)
                                 - 333641179
                              ^ -1822627195
                              ^ 1604430031;
                        } else {
                           var6 = (1376869959 * -689243755 ^ 1260891866)
                              + -1770040098;
                        }

                        label73:
                        while (true) {
                           switch (var6) {
                              case -82668186:
                                 bR.q(10, Double.longBitsToDouble(Long.parseUnsignedLong("3srb7dmkc1qml", 32) ^ -9107009150792963371L));
                                 dP.w(-6, Double.longBitsToDouble(Long.parseUnsignedLong("9u23n7hhg45al", 32) ^ -2375517702195112619L));
                              case -82668185:
                                 break label73;
                              case -82668184:
                              default:
                                 this.n = (boolean)(0);
                                 var6 = 1376869959;
                                 var6 = jc.W(var6, -2112839704);
                           }
                        }

                        this.I();
                        return var7;
                     case -1213687378:
                        uw.d(
                           Float.intBitsToFloat(1120403456),
                           Float.intBitsToFloat(1120403456),
                           Float.intBitsToFloat(0)
                        );
                        return (boolean)(0);
                  }

                  Vec3d var10000;
                  label89:
                  while (true) {
                     switch (var6) {
                        case 407801105:
                           iu.F(Long.parseUnsignedLong("aera4vkovdt7p", 32) ^ -6382369242658441991L);
                           dP.d(0);
                           var6 = ((-791914162) * -1526443283 ^ 1126353084)
                              + 125453080;
                           break;
                        case 407801106:
                           var10000 = this.i(this.k, var4);
                           var6 = -453049242 ^ -122298173 ^ 1831839284;
                           break label89;
                        case 407801107:
                        default:
                           var10000 = null;
                           var6 = -453049242;
                           var6 = jc.T(var6, -672609774);
                           break label89;
                     }
                  }

                  while (true) {
                     switch (var6) {
                        case 1902461584:
                           gt.n(
                              (boolean)(1),
                              (boolean)((int)1820810635L ^ true),
                              (boolean)((int)1963719665L ^ true),
                              (boolean)((int)-892662358L ^ true),
                              (boolean)((int)-845736149L ^ true),
                              (boolean)((int)214622387L ^ true),
                              (boolean)((int)-1367900526L ^ true)
                           );
                           var6 = Math.max(
                                 -425968854 * 948687491,
                                 -1595944289
                              )
                              - (-1126695270);
                           break;
                        case 1902461585:
                        default:
                           Vec3d var5 = var10000;
                           if (var5 != null) {
                              var6 = 250897601;
                              var6 = jc.U(var6, -474205048);
                           } else {
                              var6 = -595975931 - (36551157) ^ 1147674522;
                           }

                           while (true) {
                              switch (var6) {
                                 case -1641777016:
                                    aG.b(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("3snngaflanu1v", 32) ^ 4494293721372424255L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("90itufrtnnu3r", 32) ^ -3427311338811295621L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5512h8hk7lk1d", 32) ^ 1336532543674699821L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("2a6b4uejqnu71", 32) ^ -7279676325014800159L)
                                    );
                                    fe.real();
                                    var6 = 445543596;
                                    var6 = jc.K(var6, 1542548932);
                                    break;
                                 case -1641777015:
                                 default:
                                    var2.add(new qA(var4.toImmutable(), var5));
                                    var6 = -595975931;
                                    var6 = jc.V(var6, 757414550);
                                    break;
                                 case -1641777014:
                                    var6 = (533344289) / 13 + (-1254713863);
                                    continue label92;
                              }
                           }
                     }
                  }
               }
            case -1067313181:
            default:
               this.I();
               if (this.j != null) {
                  var6 = (1430977822) * (975872509) ^ 123343686;
               } else {
                  var6 = 185597342;
                  var6 = jc.L(var6, 1316262282);
               }
               break;
            case -1067313180:
               if (var1.isEmpty()) {
                  var6 = Math.max(185597342, 1213655524) / 11
                     ^ 1398102867
                     ^ -1784363754;
               } else {
                  var6 = (1784774306) - -479221283 + (963658525);
               }
               break;
            case -1067313179:
               return (boolean)((int)900860903L ^ true);
         }
      }
   }

   public boolean y(dd var1) {
      int var11 = -2124399431;
      var11 = jc.H(var11, 2046885081);

      label227:
      while (true) {
         int var10000;
         switch (var11) {
            case -255361583:
               var10000 = 1;
               var11 = (-1342898086) * -745914949 + (-1405133834);
               break;
            case -255361582:
               break label227;
            case -255361581:
            default:
               if (this.j != null) {
                  var11 = 964191762 / 2
                     + 899128542
                     + 1028155559
                     + (926452991)
                     - (-703772740);
               } else {
                  var11 = Math.max((-358957549 + (1348076268)) / (5), -81157763)
                     ^ -82972373;
               }
               continue;
            case -255361580:
               var10000 = 0;
               var11 = -1342898086 * -745914949 + (-1405133834);
         }

         int var2;
         int var3;
         switch (var11) {
            case -204468299:
               uw.n(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1065353216),
                  2
               );
               t.e(0);
            case -204468300:
            default:
               var2 = var10000;
               var3 = this.k;
               if (var2 != 0) {
                  var11 = Math.max(-731944370, -1846082425)
                        / 5
                        / 12
                     ^ 657324839;
               } else {
                  var11 = 876885637;
                  var11 = jc.g(var11, -1815624610);
               }
         }

         while (true) {
            switch (var11) {
               case -664264637:
                  if (var3 == (2)) {
                     var11 = Math.max(
                           Math.max(1156073376, -775743850) + (1211888163),
                           633832317
                        )
                        - 1298096951;
                  } else {
                     var11 = 876885637;
                     var11 = jc.i(var11, 2147281104);
                  }
                  break;
               case -664264636:
                  break label227;
               case -664264635:
                  int var4 = this.k;
                  if (var1 != null) {
                     var11 = Math.max(
                           Math.max(2050426573, -1867037572) ^ 2078503214,
                           2064538939
                        )
                        ^ -1649302575;
                  } else {
                     var11 = (1412096901 * (1489906515) ^ -1637009716) + -353069784
                        ^ 646134800;
                  }

                  switch (var11) {
                     case -423624982:
                     default:
                        var10000 = 1;
                        var11 = -804851014;
                        var11 = jc.k(var11, 1418168040);
                        break;
                     case -423624981:
                        var10000 = 0;
                        var11 = Math.max(-804851014 + (2023413369), -1350041118)
                              + -1671263075
                              + (833486065)
                           ^ -149693165;
                        break;
                     case -423624980:
                        throw null;
                  }

                  int var5;
                  double var6;
                  switch (var11) {
                     case -509505583:
                        nu.k(
                           8,
                           0,
                           5,
                           2,
                           1,
                           1,
                           (boolean)(1),
                           12.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("1a65us209p9ds", 32) ^ -6126937421597858372L)
                        );
                        uJ.s(
                           100,
                           0,
                           255,
                           0,
                           2,
                           -8,
                           (boolean)(0)
                        );
                     case -509505582:
                     default:
                        var5 = var10000;
                        if (var5 != 0) {
                           var11 = 2126985798;
                           var11 = jc.l(var11, 245523877);
                        } else {
                           var11 = Math.max(-440381525, 13618616) * (-695808391)
                              + 688874143
                              + (1694481161);
                        }

                        double var53;
                        switch (var11) {
                           case -1507759713:
                           default:
                              var53 = var1.a();
                              var11 = Math.max(115478498, -1788838331)
                                 - 426045123
                                 + 881469869;
                              break;
                           case -1507759712:
                              var53 = Double.longBitsToDouble(Long.parseUnsignedLong("k54m0738fbo9", 32) ^ 8497331531311197961L);
                              var11 = Math.max(115478498, -1788838331)
                                 - 426045123
                                 + (881469869);
                              break;
                           case -1507759711:
                              throw null;
                        }

                        switch (var11) {
                           case 570903243:
                              throw null;
                           case 570903244:
                           default:
                              var6 = var53;
                              if (var2 != 0) {
                                 var11 = -1203357072;
                                 var11 = jc.m(var11, -271048310);
                              } else {
                                 var11 = Math.max(Math.max(463902851, -412180439), -1003983428)
                                    ^ -1769184490;
                              }
                        }
                  }

                  label210:
                  while (true) {
                     switch (var11) {
                        case -1926562926:
                           if (Double.isFinite(var6)) {
                              var11 = ((335425859) + (-716859240))
                                    / 11
                                    * (-1519932087)
                                    / (10)
                                 - 1893603867;
                           } else {
                              var11 = Math.max(Math.max(463902851, -412180439), -1003983428)
                                 ^ -1769184490;
                           }
                           break;
                        case -1926562925:
                           if (var5 != 0) {
                              var11 = -879676937;
                              var11 = jc.r(var11, -1060284388);
                           } else {
                              var11 = Math.max(Math.max(463902851, -412180439), -1003983428)
                                 ^ -1769184490;
                           }
                           break;
                        case -1926562924:
                           if (var4 >= 2) {
                              var11 = (1195741821 - -1684960399 ^ 625702784 ^ 1951373538)
                                 + (-1837493459);
                           } else {
                              var11 = 463902851;
                              var11 = jc.p(var11, -609458487);
                           }
                           break;
                        case -1926562923:
                           var10000 = 0;
                           var11 = (-942977713 - 621288465) / (10)
                              - -73791051
                              + 990380026
                              - -189121836;
                           break label210;
                        case -1926562922:
                        default:
                           if (var3 != 0) {
                              var11 = 1031876191 * (803945897) ^ -375143377;
                           } else {
                              var11 = -707591245;
                              var11 = jc.n(var11, -899385765);
                           }
                           break;
                        case -1926562921:
                           if (this.u().contains(var1.b())) {
                              var11 = Math.max(
                                    1177073137 * (-1205946047) ^ 299727240,
                                    54160737
                                 )
                                 - 1980723653;
                           } else {
                              var11 = Math.max(Math.max(463902851, -412180439), -1003983428)
                                 ^ -1769184490;
                           }
                           break;
                        case -1926562920:
                           if (var3 == 2) {
                              var11 = -707591245;
                              var11 = jc.o(var11, -1108145911);
                           } else {
                              var11 = Math.max(Math.max(463902851, -412180439), -1003983428)
                                 ^ -1769184490;
                           }
                           break;
                        case -1926562919:
                           if (var6 > Double.longBitsToDouble(Long.parseUnsignedLong("aeh4srb6thphq", 32) ^ -1774245789102175877L)) {
                              var11 = (Math.max(-154342603, -1590232749) ^ -457563012)
                                 + (2058628174);
                           } else {
                              var11 = 463902851;
                              var11 = jc.s(var11, -1483575238);
                           }
                           break;
                        case -1926562918:
                           ct.k(
                              0,
                              -1,
                              2,
                              1,
                              -1,
                              -1285
                           );
                           eH.a();
                        case -1926562916:
                           var10000 = 1;
                           var11 = -942977713;
                           var11 = jc.t(var11, 795134369);
                           break label210;
                        case -1926562917:
                           if (this.o) {
                              var11 = 961360557;
                              var11 = jc.q(var11, 1786866539);
                           } else {
                              var11 = Math.max(Math.max(463902851, -412180439), -1003983428)
                                 ^ -1769184490;
                           }
                     }
                  }

                  int var8;
                  Boolean var9;
                  switch (var11) {
                     case 1096866296:
                     default:
                        var8 = var10000;
                        var9 = iz.l((boolean)var2, var3, var4, this.o, (boolean)var5, var6, (boolean)var8);
                        if (var9 != null) {
                           var11 = 376738995;
                           var11 = jc.v(var11, 1491483171);
                        } else {
                           var11 = 1572853975;
                           var11 = jc.u(var11, -1391828877);
                        }
                        break;
                     case 1096866297:
                        return (boolean)(0);
                  }

                  label205:
                  while (true) {
                     switch (var11) {
                        case 1789993142:
                           if (this.o) {
                              var11 = 1442033827;
                              var11 = jc.B(var11, 1957224288);
                           } else {
                              var11 = 911758371 * -1543563021 ^ -1624701565;
                           }
                           break;
                        case 1789993143:
                           var10000 = 1;
                           var11 = -2088259528;
                           var11 = jc.F(var11, 1420481165);
                           break label205;
                        case 1789993144:
                           throw null;
                        case 1789993145:
                        default:
                           var10000 = var9;
                           var11 = -2088259528;
                           var11 = jc.w(var11, -1798353107);
                           break label205;
                        case 1789993146:
                           var10000 = 0;
                           var11 = (-2088259528 ^ -1911686768 ^ 692053169) / (12)
                              - -802195510;
                           break label205;
                        case 1789993147:
                           if (Double.isFinite(var6)) {
                              var11 = -437318067;
                              var11 = jc.D(var11, -1649645548);
                           } else {
                              var11 = 911758371 * -1543563021 ^ -1624701565;
                           }
                           break;
                        case 1789993148:
                           if (var8 != 0) {
                              var11 = 1145835616 + 524937811 + 119219716;
                           } else {
                              var11 = (911758371) * (-1543563021) ^ -1624701565;
                           }
                           break;
                        case 1789993149:
                           if (var3 == (2)) {
                              var11 = 1975655961;
                              var11 = jc.y(var11, -1838902288);
                           } else {
                              var11 = 911758371 * -1543563021 ^ -1624701565;
                           }
                           break;
                        case 1789993150:
                           if (var6 > Double.longBitsToDouble(Long.parseUnsignedLong("79npav7c2ol0p", 32) ^ 3817692362249976664L)) {
                              var11 = -1829207200;
                              var11 = jc.E(var11, -1071678538);
                           } else {
                              var11 = (911758371) * -1543563021 ^ -1624701565;
                           }
                           break;
                        case 1789993151:
                           if (var4 >= (2)) {
                              var11 = -1515205841;
                              var11 = jc.A(var11, 1902013017);
                           } else {
                              var11 = 911758371;
                              var11 = jc.z(var11, -508934079);
                           }
                           break;
                        case 1789993152:
                           if (var2 != 0) {
                              var11 = ((-660684391) - (740915348)) / (10)
                                 + (-1287882574)
                                 - (855973096)
                                 - (220958499);
                           } else {
                              var11 = 911758371;
                              var11 = jc.x(var11, -1086266263);
                           }
                           break;
                        case 1789993153:
                           if (var5 != 0) {
                              var11 = 9193060;
                              var11 = jc.C(var11, 2043926200);
                           } else {
                              var11 = 911758371 * (-1543563021) ^ -1624701565;
                           }
                           break;
                        case 1789993154:
                           if (var3 != 0) {
                              var11 = (-992693149 * (-1948600673) - 2024696840) / (12)
                                 ^ 1829658441;
                           } else {
                              var11 = Math.max(1975655961 ^ -1766067774, -1206205267)
                                 - (2026426140);
                           }
                     }
                  }

                  while (true) {
                     switch (var11) {
                        case 853519352:
                        default:
                           int var10 = var10000;
                           if (var10 == 0) {
                              var11 = (-1339877095)
                                 - -785996998
                                 + (-2035871262)
                                 - 590403671
                                 + 800550681;
                           } else {
                              var11 = 773311474;
                              var11 = jc.G(var11, -1651548347);
                           }

                           switch (var11) {
                              case 1915362946:
                                 this.v(List.of(var1.b()));
                                 return (boolean)((int)-719326477L ^ true);
                              case 1915362947:
                              default:
                                 return (boolean)(0);
                              case 1915362948:
                                 return (boolean)iD.h(
                                    100,
                                    (boolean)((int)768128481L ^ true),
                                    -1,
                                    0
                                 );
                           }
                        case 853519353:
                           ai.l(-1, 0, (boolean)((int)-1260768741L ^ true));
                           rX.a();
                           var11 = 1928113360;
                           var11 = jc.f(var11, -539009874);
                     }
                  }
               case -664264634:
                  this.I();
                  var11 = 876885637;
                  var11 = jc.j(var11, 1314171956);
                  break;
               case -664264633:
               default:
                  if (var3 != 0) {
                     var11 = Math.max(
                           ((-1218370428) + -1912517580) * 2111807769 + -547634554,
                           -820823031
                        )
                        - -156558394;
                  } else {
                     var11 = 1156073376;
                     var11 = jc.h(var11, 773216655);
                  }
            }
         }
      }

      pq.k(Double.longBitsToDouble(Long.parseUnsignedLong("7adskupto4004", 32) ^ -3834932771327705084L));
      return cg.o(
         -3,
         Double.longBitsToDouble(Long.parseUnsignedLong("c3g6s8m7cjtr3", 32) ^ 9093009838967486307L),
         Double.longBitsToDouble(Long.parseUnsignedLong("9k5secatdtd7s", 32) ^ -6487560183510813444L),
         Double.longBitsToDouble(Long.parseUnsignedLong("bq7fiiitr79sk", 32) ^ -9012280558680299628L),
         Double.longBitsToDouble(Long.parseUnsignedLong("1jnd3rmdk0uhm", 32) ^ 1863825992989047350L)
      );
   }

   public boolean z(boolean var1, boolean var2) {
      return this.A(var1, var2, (boolean)((int)-292594651L ^ true));
   }

   public boolean A(boolean var1, boolean var2, boolean var3) {
      int var5 = ((381805143) - -613799481) / (13) / 7
         - (1572842792);

      while (true) {
         switch (var5) {
            case -1561902082:
            default:
               if (this.j != null) {
                  var5 = -1082724539;
                  var5 = jc.bx(var5, 1471991518);
               } else {
                  var5 = (1868707083 * (1465778095) ^ 1412105295 ^ 489076091) + -252920495;
               }
               break;
            case -1561902081:
               return (boolean)(0);
            case -1561902080:
               if (iz.a()) {
                  var5 = -1455215466;
                  var5 = jc.bB(var5, 433776297);
               } else {
                  var5 = -2050823183;
                  var5 = jc.bA(var5, 418543494);
               }
               break;
            case -1561902079:
               if (var2) {
                  var5 = (1868707083 * (1465778095) ^ 1412105295 ^ 489076091)
                     + -252920495;
               } else {
                  var5 = 266506658;
                  var5 = jc.bz(var5, -22068004);
               }
               break;
            case -1561902078:
               return (boolean)((int)580177942L ^ true);
            case -1561902077:
               int[] var4 = iz.j((boolean)((int)26997603L ^ true), this.k, this.f.size(), var1, var2, var3, this.p, this.l, this.m, this.K());
               if (var4 != null) {
                  var5 = 1688110607 / 7 * -1798789683
                     + 440344784;

                  while (true) {
                     int var10000;
                     switch (var5) {
                        case 1404513896:
                           var10000 = 1;
                           var5 = (443404048 / (14) ^ 683383975)
                                 + (1704547024)
                              ^ -1606072299;
                           break;
                        case 1404513897:
                           throw null;
                        case 1404513898:
                        default:
                           this.k = var4[1];
                           this.l[0] = var4[2];
                           this.l[1] = var4[3];
                           this.l[2] = var4[4];
                           this.m[0] = var4[5];
                           this.m[1] = var4[6];
                           this.m[2] = var4[7];
                           if (var4[0] != 0) {
                              var5 = 1280295667;
                              var5 = jc.bC(var5, -49222927);
                           } else {
                              var5 = ((1928843438) + (-1109244525)) * -42916145
                                    - (-644665923)
                                    + 1455447961
                                 ^ 1060435968;
                           }
                           continue;
                        case 1404513899:
                           var10000 = 0;
                           var5 = 443404048;
                           var5 = jc.bD(var5, -1819502033);
                     }

                     switch (var5) {
                        case 783770567:
                        default:
                           return (boolean)var10000;
                        case 783770568:
                           lr.a();
                           return (boolean)((int)-681118222L ^ true);
                     }
                  }
               }

               var5 = -1471984071 / 3
                  - 273973998
                  - (797266719);
               break;
            case -1561902076:
               if (!this.s()) {
                  var5 = Math.max(-1915176369, -1967165164) ^ 792723018;
               } else {
                  var5 = (1868707083 * (1465778095) ^ 1412105295 ^ 489076091)
                     + (-252920495);
               }
               break;
            case -1561902075:
               if (var1) {
                  var5 = Math.max(Math.max(1504444966, 33458409), -326251176)
                     + (1228620251);
               } else {
                  var5 = 1868707083;
                  var5 = jc.by(var5, 603469126);
               }
               break;
            case -1561902074:
               return this.B(var1, var2, var3);
         }
      }
   }

   private boolean B(boolean var1, boolean var2, boolean var3) {
      int var5 = 2128804514;
      var5 = jc.br(var5, -1709589579);

      while (true) {
         switch (var5) {
            case 836315750:
               if (var2) {
                  var5 = -1816970495 + (-1032457333) - (609223717);
               } else {
                  var5 = 1297232546;
                  var5 = jc.bm(var5, 326587323);
               }
               break;
            case 836315751:
               return (boolean)((int)1957644879L ^ true);
            case 836315752:
               eK.b(
                  (boolean)((int)-1041411901L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("67ucaj325nk23", 32) ^ 7203941467689832515L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("41tebn2ak26mu", 32) ^ -70426225515881762L)
               );
               mK.a();
               return py.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("tl2qohpoas8i", 32) ^ 5688146129167151378L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5044ucm0vl009", 32) ^ 1156473363136937993L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bf8375mljpite", 32) ^ -578317631296320594L),
                  1,
                  2,
                  0
               );
            case 836315753:
            default:
               if (this.j != null) {
                  var5 = -1531906789;
                  var5 = jc.bj(var5, -1286142406);
               } else {
                  var5 = -1816970495;
                  var5 = jc.bi(var5, -375742937);
               }
               break;
            case 836315754:
               if (var1) {
                  var5 = 334699101;
                  var5 = jc.bl(var5, 517136500);
               } else {
                  var5 = -1816970495;
                  var5 = jc.bk(var5, 1387856825);
               }
               break;
            case 836315755:
               if (!this.s()) {
                  var5 = -1577886863 * 1706785183 - -888141371;
               } else {
                  var5 = -1816970495 + (-1032457333) - (609223717);
               }
               break;
            case 836315756:
               int var4 = F(this.k);
               this.m[var4] = this.m[var4] + (1);
               if (var3) {
                  var5 = -1707880487 + (1282008201) - 599070815;
               } else {
                  var5 = -878832958;
                  var5 = jc.bn(var5, 1975733776);
               }

               while (true) {
                  switch (var5) {
                     case -1024943102:
                        fh.c(Double.longBitsToDouble(Long.parseUnsignedLong("1fj0fgk7s8bp3", 32) ^ 6326448640718286627L));
                        fV.f(
                           (boolean)(0),
                           (boolean)(1),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bvg5faondqbh0", 32) ^ -28799137912902112L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("buotm5bqd2q9v", 32) ^ -55531749776463553L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ffu6f6v5v30l3", 32) ^ 5195130008723620515L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5cdrj5kun2a77", 32) ^ 1594119431253993703L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("733g3vmdkglu", 32) ^ -4864890215046954306L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("84n67t7bmfi4i", 32) ^ -4433574025991042926L),
                           2,
                           1000,
                           0
                        );
                     case -1024943101:
                     default:
                        this.l[var4] = 0;
                        var5 = -343401298;
                        var5 = jc.bo(var5, -959423127);
                        break;
                     case -1024943100:
                        this.l[var4] = this.l[var4] + 1;
                        var5 = -343401298;
                        var5 = jc.bp(var5, 1582271153);
                        break;
                     case -1024943099:
                        this.k += 1;
                        this.J();
                        return (boolean)((int)1811898562L ^ true);
                     case -1024943098:
                        if (!this.H(this.k)) {
                           var5 = Math.max(Math.max(369898455, 1146184079), -1934117917)
                              + (2123840120);
                        } else {
                           var5 = -918373359;
                           var5 = jc.bq(var5, 1197714054);
                        }
                        break;
                     case -1024943097:
                        return (boolean)(0);
                  }
               }
         }
      }
   }

   public void C(BlockPos var1) {
      int var2 = Math.max(-401304502 * -776152529, 2070448937)
            + (1642632891)
         ^ -1940806715;

      while (true) {
         switch (var2) {
            case 1358987809:
            default:
               if (this.j(var1)) {
                  var2 = ((-1109952355) - 1295277941) * -312561739 - (355639078);
               } else {
                  var2 = (1239376784 - -1451579302 ^ -504611135)
                     - 596396827
                     - -855918407;
               }
               break;
            case 1358987810:
               this.n = (boolean)(1);
               var2 = (1239376784 - -1451579302 ^ -504611135)
                  - 596396827
                  - (-855918407);
               break;
            case 1358987811:
               return;
            case 1358987812:
               iC.k(-1, 4, 0);
               t.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1u4t10mj55q7m", 32) ^ 6861129602959599862L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3me5gsu54pr9h", 32) ^ 4267355155437776177L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6p48ne54l9827", 32) ^ 6008109153217978439L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1dfojt6dsrk6c", 32) ^ 6250736701875802316L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cccdooulpnoeq", 32) ^ -4165345012623875622L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fragcmt17f833", 32) ^ -4779994073266675613L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cb6el1jhp26tp", 32) ^ -402556440338687047L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("607fapegsrrqg", 32) ^ 2306382644504293200L),
                  1.0
               );
               var2 = ((1235193797) - -1396981889 ^ 1646857323)
                  - 1987157424
                  - (-1529309551);
         }
      }
   }

   public boolean D() {
      return this.n;
   }

   private static boolean E(bE var0, int var1) {
      int var3 = 1502144324 * 318096197 - 1906754321 ^ 136377126;
      switch (var3) {
         case 475835749:
         default:
            Boolean var2 = iz.m(var0.b().y, var1);
            if (var2 != null) {
               var3 = -958217922 * 583818407 + (1426154997);
            } else {
               var3 = -280387792;
               var3 = jc.I(var3, -1892958651);
            }

            switch (var3) {
               case -909656731:
                  return R.ae(var0.b().y, var1 + 1);
               case -909656730:
                  throw null;
               case -909656729:
               default:
                  return var2;
            }
         case 475835750:
            throw null;
      }
   }

   private static int F(int var0) {
      int var1 = 570145362;
      var1 = jc.cK(var1, -1903586267);

      int var10000;
      label20:
      while (true) {
         switch (var1) {
            case 1151674412:
               lO.l(32);
            case 1151674411:
            default:
               if (var0 < 2) {
                  var1 = -1648419258 * (-1191551395) ^ 524458819;
               } else {
                  var1 = Math.max(Math.max(-1131762492, -2113260306), 2001114802)
                        / 7
                     - -865800871;
               }
               break;
            case 1151674413:
               var10000 = 0;
               var1 = 187628642;
               var1 = jc.cI(var1, 397250979);
               break label20;
            case 1151674414:
               var10000 = var0 - (1);
               var1 = 187628642;
               var1 = jc.cJ(var1, 2039427407);
               break label20;
         }
      }

      switch (var1) {
         case -540852788:
            throw null;
         case -540852787:
         default:
            return var10000;
      }
   }

   public boolean G() {
      int var1 = 454291660;
      var1 = jc.cM(var1, 655720491);

      while (true) {
         int var10000;
         switch (var1) {
            case 768811430:
               var10000 = 0;
               var1 = -1555822310 - (1165865466);
               break;
            case 768811431:
               var10000 = 1;
               var1 = -1555822310 - 1165865466;
               break;
            case 768811432:
               if (this.p) {
                  var1 = Math.max(-570423460, 1248257282) - 479445851;
               } else {
                  var1 = -1154296731 * (1801632411) - 1503326807 - 1146349354;
               }
               continue;
            case 768811433:
            default:
               if (this.j != null) {
                  var1 = -1595446439;
                  var1 = jc.cL(var1, 1387800692);
               } else {
                  var1 = -1154296731 * 1801632411 - 1503326807 - 1146349354;
               }
               continue;
            case 768811434:
               return (boolean)((int)836388933L ^ true);
         }

         while (true) {
            switch (var1) {
               case 1573279520:
               default:
                  return (boolean)var10000;
               case 1573279521:
                  rb.m(
                     -3,
                     16,
                     7,
                     Float.intBitsToFloat(1120403456),
                     -1
                  );
                  var1 = -512380365 - -1709152167 + (-331893707);
            }
         }
      }
   }

   private boolean H(int var1) {
      int var4 = 1870903463;
      var4 = jc.db(var4, 366798435);
      int var2;
      switch (var4) {
         case 1545613109:
            iu.q(Double.longBitsToDouble(Long.parseUnsignedLong("46l8jakjnhj1a", 32) ^ 240119411589565482L));
            rp.y(
               (boolean)((int)1691508561L ^ true),
               (boolean)(0),
               (boolean)((int)-1741040836L ^ true),
               (boolean)(1)
            );
         case 1545613108:
         default:
            var2 = F(var1);
            if (var2 == 0) {
               var4 = ((2051301226) + (1987960582)) / 3 + (1381518795);
            } else {
               var4 = Math.max(-1652454642 / (4), 1988065040)
                  - (691781406);
            }
      }

      int var10000;
      label73:
      while (true) {
         switch (var4) {
            case 1296283633:
            default:
               if (!this.p) {
                  var4 = 691140967;
                  var4 = jc.cO(var4, -1767999588);
               } else {
                  var4 = -1652454642;
                  var4 = jc.cN(var4, -692388711);
               }
               break;
            case 1296283634:
               var10000 = 0;
               var4 = -388130489;
               var4 = jc.cP(var4, -72121243);
               break label73;
            case 1296283635:
               var10000 = 1;
               var4 = -388130489
                     * (-723876681)
                     / (11)
                     * (2031769903)
                  ^ -1008251435;
               break label73;
            case 1296283636:
               com.nnpg.aliceclient.access.b.b.values();
               iO.k(Float.intBitsToFloat(-1082130432), Double.longBitsToDouble(Long.parseUnsignedLong("dsos2pq1gah26", 32) ^ -2196768369753635770L));
               var4 = (-724096470 + (-1080105705)) * (791594383)
                     - (2048686503)
                  ^ 274192772;
         }
      }

      switch (var4) {
         case 381347468:
            GuiDraw.fade(0, Float.intBitsToFloat(1120403456));
            ua.w(
               Double.longBitsToDouble(Long.parseUnsignedLong("fisdo1kti6mqr", 32) ^ 5080544221616888667L),
               Double.longBitsToDouble(Long.parseUnsignedLong("55fe177canptg", 32) ^ 7876163777533306800L),
               (boolean)((int)-289965704L ^ true)
            );
         case 381347469:
         default:
            int var3 = var10000;
            var10000 = this.l[var2];
            if (var3 != 0) {
               var4 = 1836807759;
               var4 = jc.cR(var4, 1277691393);
            } else {
               var4 = 1225289153;
               var4 = jc.cQ(var4, 791648311);
            }

            while (true) {
               int var10001;
               switch (var4) {
                  case -907627171:
                     return (boolean)var10000;
                  case -907627170:
                     GrimCombatCoordinator.pp$2ef9c39d$externalActionAvailable();
                  case -907627168:
                  default:
                     var10001 = 40;
                     var4 = Math.max((-883172737) - 1328060383, 953037271)
                        + (1163925276);
                     break;
                  case -907627169:
                     var10001 = 80;
                     var4 = 1626712344;
                     var4 = jc.cW(var4, -1120900034);
                     break;
                  case -907627167:
                     var10001 = 200;
                     var4 = -883172737;
                     var4 = jc.cS(var4, 579964688);
                     break;
                  case -907627166:
                     var10001 = 600;
                     var4 = Math.max(
                           1626712344 - -1428281597 ^ -769180537 ^ 937719267,
                           -1659475453
                        )
                        - (-1841204813);
               }
               switch (switch (var4) {
                  default -> {
                     if (var10000 < var10001) {
                        yield (2054204164 + (119177085)) / 7 * -509700059
                           + (-225983418)
                           - (-1903544687);
                     } else {
                        var4 = -740367482;
                        yield jc.cT(var4, -1669562196);
                     }
                  }
                  case -1047307843 -> throw null;
                  case -1047307842 -> {
                     if (var10000 >= var10001) {
                        var4 = -740367482;
                        yield jc.cY(var4, -556541736);
                     } else {
                        var4 = -548958189;
                        yield jc.cX(var4, 283458303);
                     }
                  }
               }) {
                  case 428779687:
                     var10000 = 0;
                     var4 = -1898490607;
                     var4 = jc.da(var4, -361258108);
                     break;
                  case 428779688:
                  default:
                     var10000 = this.m[var2];
                     if (var3 != 0) {
                        var4 = 159738143;
                        var4 = jc.cV(var4, -1155079351);
                     } else {
                        var4 = 108882496;
                        var4 = jc.cU(var4, 2098301826);
                     }
                     break;
                  case 428779689:
                     return (boolean)uw.c(Float.intBitsToFloat(1077936128));
                  case 428779690:
                     var10000 = 1;
                     var4 = -1898490607;
                     var4 = jc.cZ(var4, 1557231443);
               }
            }
      }
   }

   private void I() {
      int var2 = -1162257150;
      var2 = jc.bw(var2, 565010617);

      while (true) {
         switch (var2) {
            case 2067340616:
               sk.f(1, 11);
               kF.a();
               var2 = -1596089931;
               var2 = jc.bu(var2, -1614596765);
               break;
            case 2067340617:
               return;
            case 2067340618:
               int[] var1 = iz.k(this.k, this.p, (boolean)((int)1883162398L ^ true), this.l, this.m, this.K());
               if (var1 != null) {
                  var2 = -281990203 / (8) + (-609426696)
                     ^ 1435139080;
                  switch (var2) {
                     case -1944488840:
                        vE.k(
                           1,
                           0,
                           3,
                           1,
                           1,
                           2,
                           1,
                           5,
                           7
                        );
                        return;
                     case -1944488839:
                     default:
                        this.k = var1[0];
                        return;
                  }
               }

               var2 = -304755472 * (1087462883) + -498024444 ^ -1183730273;
               break;
            case 2067340619:
               this.J();
               return;
            case 2067340620:
            default:
               if (this.f.isEmpty()) {
                  var2 = (-1489811825 / (4) * 1089702099 ^ 541627617)
                     + -643457412;
               } else {
                  var2 = -945002702;
                  var2 = jc.bv(var2, 941403464);
               }
               break;
            case 2067340621:
               if (iz.a()) {
                  var2 = Math.max(
                        (-1611849329) - (1461097092) + (-1595038367), -1299635891
                     )
                     + (1912880318)
                     + 527477792;
               } else {
                  var2 = (-304755472) * 1087462883 + -498024444 ^ -1183730273;
               }
         }
      }
   }

   private void J() {
      int var1 = -1126267454
            * (1066710081)
            * -561847041
            / 2
            / (15)
         + -859450149;

      while (true) {
         switch (var1) {
            case -865530424:
            default:
               if (this.k < this.f.size()) {
                  var1 = -1876839921;
                  var1 = jc.bP(var1, 1582804390);
               } else {
                  var1 = (1584702068 + (-1284852214)) * -248250763
                     ^ -43549815
                     ^ 854852562;
               }
               break;
            case -865530423:
               if (!this.H(this.k)) {
                  var1 = Math.max(748427645, 1717194437) ^ -1439481073;
               } else {
                  var1 = 1628548688;
                  var1 = jc.bQ(var1, -537841638);
               }
               break;
            case -865530422:
               if (this.f.get(this.k).stream().noneMatch(var1x -> (boolean)(this.i(this.k, var1x) != null ? (int)179317343L ^ true : (int)1037878042L ^ true))) {
                  var1 = 1628548688 / 5 / 6
                        + -590331715
                        + (-360483597)
                     ^ 116983168;
               } else {
                  var1 = (1584702068 + (-1284852214)) * (-248250763)
                     ^ -43549815
                     ^ 854852562;
               }
               break;
            case -865530421:
               ac.d();
               var1 = 587819319;
               var1 = jc.bO(var1, -1577296773);
               break;
            case -865530420:
               this.k += 1;
               var1 = -1126267454;
               var1 = jc.bR(var1, 197200315);
               break;
            case -865530419:
               return;
         }
      }
   }

   private byte[] K() {
      int var7 = (Math.max(-2048900533, -1373144060) ^ -1742320320) + (787179360);
      switch (var7) {
         case 1693227172:
         default:
            int var1 = this.f.size();
            byte[] var2 = new byte[var1];
            int var3 = 0;
            var7 = -1886270722 / 11 - 1284271306;

            label62:
            while (true) {
               switch (var7) {
                  case -1455750464:
                     Commands.get();
                     oY.v(
                        0,
                        Double.longBitsToDouble(Long.parseUnsignedLong("sjracd2ifmem", 32) ^ 5626801759040559574L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7v1acre50tji9", 32) ^ 4577149102089752137L),
                        (boolean)((int)-1457366837L ^ true),
                        1,
                        0,
                        (boolean)((int)-539415484L ^ true)
                     );
                     return new byte[0];
                  case -1455750463:
                     int var4 = 0;
                     Iterator var5 = this.f.get(var3).iterator();
                     var7 = 969902461 * (-1781313373) * 685037873
                        + (-1588074286);

                     while (true) {
                        switch (var7) {
                           case -955416903:
                           default:
                              if (var5.hasNext()) {
                                 var7 = -1162776730 * (-94238217) + 669281618;
                              } else {
                                 var7 = (-2026219938) * (-1816036199) + -1669572468;
                              }
                              break;
                           case -955416902:
                              if (var4 != 0) {
                                 var7 = (
                                          (785308099 + 1609871331 ^ 1407654609)
                                             + 2118310150
                                       )
                                       * (-40304945)
                                    ^ -1783240605;
                              } else {
                                 var7 = 48504750;
                                 var7 = jc.af(var7, -1143749357);
                              }

                              int var10002;
                              switch (var7) {
                                 case -322349200:
                                 default:
                                    var10002 = 1;
                                    var7 = 556182977;
                                    var7 = jc.ag(var7, -811826006);
                                    break;
                                 case -322349199:
                                    var10002 = 0;
                                    var7 = 556182977 - (-518471344) - (-1740220939);
                                    break;
                                 case -322349198:
                                    NoPushBridge.isEnabled();
                                    FluidWork.configure(
                                       (boolean)(1), (boolean)((int)1274976506L ^ true), (boolean)(0)
                                    );
                                    return new byte[0];
                              }

                              switch (var7) {
                                 case -1480092037:
                                    return new byte[0];
                                 case -1480092036:
                                 default:
                                    var2[var3] = (byte)var10002;
                                    var3++;
                                    var7 = -1886270722;
                                    var7 = jc.ah(var7, 1540932807);
                                    continue label62;
                              }
                           case -955416901:
                              az.i(
                                 100,
                                 1000,
                                 3,
                                 1,
                                 2
                              );
                              return hF.c();
                           case -955416900:
                              BlockPos var6 = (BlockPos)var5.next();
                              if (this.i(var3, var6) != null) {
                                 var7 = -1411975759;
                                 var7 = jc.ad(var7, -531937199);
                              } else {
                                 var7 = -1710162713;
                                 var7 = jc.ac(var7, -355319255);
                              }

                              switch (var7) {
                                 case -612057530:
                                    var7 = 969902461;
                                    var7 = jc.ae(var7, -1774885785);
                                    break;
                                 case -612057529:
                                 default:
                                    var4 = 1;
                                    var7 = -2026219938 * -1816036199 + -1669572468;
                                    break;
                                 case -612057528:
                                    az.i(
                                       1,
                                       -4,
                                       2,
                                       2,
                                       -1
                                    );
                                    return new byte[0];
                              }
                        }
                     }
                  case -1455750462:
                  default:
                     if (var3 < var1) {
                        var7 = Math.max(Math.max(1065486835, 1011954797), -317915792)
                           ^ -1766257870;
                     } else {
                        var7 = ((1641189668) - (1596469013)) / 7
                           ^ -1453688454;
                     }
                     break;
                  case -1455750461:
                     return var2;
               }
            }
         case 1693227173:
            throw null;
      }
   }

}
