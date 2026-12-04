package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.TimerBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;

public final class sy<S> {
   private final List<ax<S>> a;
   private final TreeMap<Integer, Map<BlockPos, sA<S>>> b = new TreeMap<>();
   private final Map<Integer, List<sA<S>>> c = new HashMap<>();
   private final Set<Integer> d = new HashSet<>();
   private BlockPos e;
   private int f;
   private int g;
   private long h;
   private boolean i;
public sy(List<ax<S>> var1) {
      this.a = List.copyOf(var1);
      this.f = var1.stream().mapToInt(var0 -> var0.a().e()).min().orElse(Integer.MAX_VALUE);
      this.i = var1.isEmpty();
   }

   public fn<S> a(BlockPos var1, int var2, int var3, Predicate<S> var4, Predicate<sA<S>> var5, Predicate<BlockPos> var6, Predicate<BlockPos> var7) throws ReflectiveOperationException {
      return this.b(var1, var2, var3, var4, var5, var6, var7, null);
   }

   public fn<S> b(
      BlockPos var1, int var2, int var3, Predicate<S> var4, Predicate<sA<S>> var5, Predicate<BlockPos> var6, Predicate<BlockPos> var7, Predicate<sA<S>> var8
   ) throws ReflectiveOperationException {
      return this.c(var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public fn<S> c(
      BlockPos var1,
      int var2,
      int var3,
      Predicate<S> var4,
      Predicate<sA<S>> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9
   ) throws ReflectiveOperationException {
      return this.d(var1, var2, var3, var4, var5, var6, var7, var8, var9, null);
   }

   public fn<S> d(
      BlockPos var1,
      int var2,
      int var3,
      Predicate<S> var4,
      Predicate<sA<S>> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9,
      Predicate<sA<S>> var10
   ) throws ReflectiveOperationException {
      return this.e(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, null);
   }

   public fn<S> e(
      BlockPos var1,
      int var2,
      int var3,
      Predicate<S> var4,
      Predicate<sA<S>> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9,
      Predicate<sA<S>> var10,
      Predicate<sA<S>> var11
   ) throws ReflectiveOperationException {
      return this.f(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, null);
   }

   public fn<S> f(
      BlockPos var1,
      int var2,
      int var3,
      Predicate<S> var4,
      Predicate<sA<S>> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9,
      Predicate<sA<S>> var10,
      Predicate<sA<S>> var11,
      Predicate<sA<S>> var12
   ) throws ReflectiveOperationException {
      return this.g(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, null, null);
   }

   public fn<S> g(
      BlockPos var1,
      int var2,
      int var3,
      Predicate<S> var4,
      Predicate<sA<S>> var5,
      Predicate<BlockPos> var6,
      Predicate<BlockPos> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9,
      Predicate<sA<S>> var10,
      Predicate<sA<S>> var11,
      Predicate<sA<S>> var12,
      Predicate<sA<S>> var13,
      Predicate<sA<S>> var14
   ) throws ReflectiveOperationException {
      int var16 = 1553206752 * 320164205 * -1425358207
         ^ -1874366777;
      fn var15;
      switch (var16) {
         case -1022503257:
         default:
            var15 = this.p(var1, var2, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
            if (!var15.d()) {
               var16 = Math.max(
                        2080878126 * (1204741133), -1000718513
                     )
                     + (-1878186670)
                  ^ -866272031;
            } else {
               var16 = (771164512) * (-240625649) - (-789953706);
            }
            break;
         case -1022503256:
            dz.m(
               -10542,
               2,
               1000,
               2,
               15
            );
            return null;
      }

      while (true) {
         switch (var16) {
            case 1388857672:
               TimerBridge.scale(Float.intBitsToFloat(-1082130432));
               return null;
            case 1388857673:
            default:
               this.h(var3, var4);
               var15 = this.p(var1, var2, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
               var16 = 771164512;
               var16 = mz.Q(var16, 1411287216);
               break;
            case 1388857674:
               return var15;
         }
      }
   }

   public void h(int var1, Predicate<S> var2) throws ReflectiveOperationException {
      int var16 = (565990234) + (-558892344) ^ 722919677;
      switch (var16) {
         case 729460447:
         default:
            int var3 = Math.max(0, var1);
            var16 = 1632868887 / 16 + 1399118936;

            label163:
            while (true) {
               int var4;
               Iterator var5;
               switch (var16) {
                  case 1501173235:
                     if (var3 > 0) {
                        var16 = 614223555;
                        var16 = mz.ag(var16, -355491156);
                     } else {
                        var16 = 1930174034;
                        var16 = mz.af(var16, -505278156);
                     }
                     continue;
                  case 1501173236:
                     this.i();
                     return;
                  case 1501173237:
                     if (this.g == this.a.size()) {
                        var16 = 891821151;
                        var16 = mz.ah(var16, 568876054);
                     } else {
                        var16 = (
                              Math.max(971527366 ^ -1053954443, 1045998979)
                                 ^ -1486190391
                           )
                           - (-331025731)
                           + -1400052886;
                     }
                     continue;
                  case 1501173238:
                     lo.a();
                  case 1501173241:
                  default:
                     if (!this.i) {
                        var16 = -584173628;
                        var16 = mz.ae(var16, -1940562335);
                     } else {
                        var16 = 1930174034;
                        var16 = mz.ad(var16, -1672538813);
                     }
                     continue;
                  case 1501173239:
                     ax var17 = this.a.get(this.g);
                     rT var18 = var17.a();
                     if (this.f >= var18.e()) {
                        var16 = -1451676683;
                        var16 = mz.ao(var16, 571695135);
                     } else {
                        var16 = -1412526969;
                        var16 = mz.an(var16, 1203746814);
                     }

                     while (true) {
                        switch (var16) {
                           case 1984182859:
                           default:
                              if (this.f > var18.h()) {
                                 var16 = -1412526969;
                                 var16 = mz.ap(var16, -1044239893);
                              } else {
                                 var16 = -2121370097
                                       / 8
                                       * (354839241)
                                       / (3)
                                       / 11
                                    + 2007816204;
                              }
                              break;
                           case 1984182861:
                              long var19 = (long)var18.g() - var18.d() + (Long.parseUnsignedLong("4hn1bdp3jffa", 32) ^ 164066219320262123L);
                              long var8 = var19 * ((long)var18.i() - var18.f() + (Long.parseUnsignedLong("b9hqdjqk4m69s", 32) ^ -5420278282693437123L));
                              if (this.h >= var8) {
                                 var16 = -954878758;
                                 var16 = mz.ar(var16, 1476050799);
                              } else {
                                 var16 = (-1167226668 ^ 1666097765 ^ 1076736711)
                                       - 372790286
                                       - -1495196701
                                    ^ -1190191918;
                              }

                              switch (var16) {
                                 case 1660564566:
                                 default:
                                    this.h = Long.parseUnsignedLong("bfjhnjcv0rbdi", 32) ^ -5202159379665801806L;
                                    this.g += 1;
                                    var16 = (1632868887) / 16 + 1399118936;
                                    continue label163;
                                 case 1660564567:
                                    int var10 = var18.d() + (int)(this.h % var19);
                                    int var11 = var18.f() + (int)(this.h / var19);
                                    vY var12 = var17.b();
                                    Object var13 = var17.c().get(var12.b(var10, var11), this.f - var12.d().getY(), var12.c(var10, var11));
                                    if (!var2.test(var13)) {
                                       var16 = -875157982 * 2050298023 ^ 894911640;
                                    } else {
                                       var16 = Math.max(
                                             -2071872842 + 2050199659 ^ 905337669,
                                             -385902978
                                          )
                                          - (-1481158201);
                                    }

                                    int var10000;
                                    switch (var16) {
                                       case 1095255221:
                                          lZ.m(
                                             -3,
                                             2,
                                             1,
                                             32,
                                             1000,
                                             -1,
                                             -8,
                                             14,
                                             -7,
                                             2,
                                             256,
                                             127
                                          );
                                       case 1095255223:
                                          var10000 = 0;
                                          var16 = Math.max(
                                                (1864171587 ^ -1852024458 ^ 1783681745)
                                                   + -863944932,
                                                -588427170
                                             )
                                             + 1515967515;
                                          break;
                                       case 1095255222:
                                       default:
                                          var10000 = 1;
                                          var16 = Math.max(
                                                (1864171587 ^ -1852024458 ^ 1783681745) + -863944932,
                                                -588427170
                                             )
                                             + 1515967515;
                                    }

                                    while (true) {
                                       switch (var16) {
                                          case -1146183910:
                                             x.c(0);
                                             var16 = 188977976;
                                             var16 = mz.ac(var16, 638361459);
                                             break;
                                          case -1146183909:
                                          default:
                                             int var14 = var10000;
                                             if (var14 != 0) {
                                                var16 = -755761665;
                                                var16 = mz.at(var16, -595908854);
                                             } else {
                                                var16 = -730242273;
                                                var16 = mz.as(var16, 561785747);
                                             }

                                             while (true) {
                                                switch (var16) {
                                                   case 2028934040:
                                                      throw null;
                                                   case 2028934041:
                                                      this.h = this.h + (Long.parseUnsignedLong("ano08am25skm7", 32) ^ -6061835935054671162L);
                                                      var3--;
                                                      if (var14 != 0) {
                                                         var16 = Math.max(
                                                                  1780022539 / (4),
                                                                  313319441
                                                               )
                                                               / (8)
                                                            - (-1973308340);
                                                      } else {
                                                         var16 = -1824366208;
                                                         var16 = mz.au(var16, -565391456);
                                                      }
                                                      break;
                                                   case 2028934042:
                                                      var16 = (1632868887) / (16) + (1399118936);
                                                      continue label163;
                                                   case 2028934043:
                                                   default:
                                                      sC.M(var10, this.f, var11);
                                                      var16 = (-730242273) / (14)
                                                         + (-371309527)
                                                         - 1842563566;
                                                      break;
                                                   case 2028934044:
                                                      BlockPos var15 = new BlockPos(var10, this.f, var11);
                                                      this.b.computeIfAbsent(this.f, var0 -> new LinkedHashMap<>()).put(var15, new sA<>(var15, (S)var13));
                                                      this.c.remove(this.f);
                                                      this.d.remove(this.f);
                                                      var16 = -1824366208 + -675684716 - -348130312
                                                         ^ 122904454;
                                                }
                                             }
                                       }
                                    }
                                 case 1660564568:
                              }
                           case 1984182860:
                              throw null;
                           case 1984182862:
                              this.g += 1;
                              var16 = 1632868887;
                              var16 = mz.aq(var16, 1814999294);
                              continue label163;
                        }
                     }
                  case 1501173240:
                     var4 = Integer.MAX_VALUE;
                     var5 = this.a.iterator();
                     var16 = (Math.max(1582062724, 130378457) ^ 783369560)
                           / (10)
                        ^ 1612308993;
               }

               label140:
               while (true) {
                  rT var7;
                  switch (var16) {
                     case 1800757397:
                        ax var6 = (ax)var5.next();
                        var7 = var6.a();
                        if (var7.h() > this.f) {
                           var16 = (-702473418) * (-1952459257)
                                 + -544193747
                                 - (-1892629811)
                              ^ 639435938
                              ^ -684444286;
                        } else {
                           var16 = 291478554;
                           var16 = mz.ai(var16, -1721320348);
                        }
                        break;
                     case 1800757398:
                        this.f = var4;
                        this.g = 0;
                        this.h = Long.parseUnsignedLong("cqgbbv7iq5ivp", 32) ^ -3656522701404451847L;
                        if (this.f == Integer.MAX_VALUE) {
                           var16 = 1656695636;
                           var16 = mz.ak(var16, -407321982);
                        } else {
                           var16 = -2001463451;
                           var16 = mz.aj(var16, 233771856);
                        }

                        int var10001;
                        label128:
                        while (true) {
                           switch (var16) {
                              case -459489317:
                                 var10001 = 0;
                                 var16 = 2104868778 + -1262399402 ^ -231950879;
                                 break label128;
                              case -459489316:
                                 nu.k(
                                    0,
                                    0,
                                    0,
                                    7,
                                    -1,
                                    2,
                                    (boolean)((int)-1028978485L ^ true),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("fi6it67gmlhs8", 32) ^ 5109999196021901192L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("71is2fq1m0gss", 32) ^ 5709300432503849884L)
                                 );
                                 var16 = -1046123276;
                                 var16 = mz.ab(var16, 703361328);
                                 break;
                              case -459489315:
                              default:
                                 var10001 = 1;
                                 var16 = 2104868778;
                                 var16 = mz.al(var16, 1349840078);
                                 break label128;
                           }
                        }

                        while (true) {
                           switch (var16) {
                              case -1071929887:
                              default:
                                 this.i = (boolean)var10001;
                                 var16 = 1632868887;
                                 var16 = mz.am(var16, 1921051154);
                                 continue label163;
                              case -1071929886:
                                 jV.r(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("avcg2n44g81ub", 32) ^ -8047366590414190645L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5mcdlra6e7ub3", 32) ^ 1959547263154125155L),
                                    Float.intBitsToFloat(-1082130432)
                                 );
                                 var16 = (566535850 + (2108376699) + 1898904293 ^ -123778215)
                                    + 825873182
                                    + -1245332923;
                           }
                        }
                     case 1800757399:
                     default:
                        if (var5.hasNext()) {
                           var16 = -790797796 ^ -1034882490 ^ 2044260559;
                        } else {
                           var16 = Math.max(
                                 (304527156) + -1803138815 - -551506020, -684570907
                              )
                              ^ -1134090637;
                        }
                        continue;
                     case 1800757400:
                        return;
                  }

                  while (true) {
                     switch (var16) {
                        case -507948039:
                           var16 = (Math.max(1582062724, 130378457) ^ 783369560)
                                 / 10
                              ^ 1612308993;
                           continue label140;
                        case -507948038:
                        default:
                           var4 = Math.min(var4, Math.max(this.f + 1, var7.e()));
                           var16 = Math.max(
                                 Math.max(291478554, 756069189) - (1136012270),
                                 493515999
                              )
                              ^ -53270746;
                           break;
                        case -507948037:
                           return;
                     }
                  }
               }
            }
         case 729460448:
      }
   }

   private void i() {
      int var5 = -1723607999 * 2114554595 ^ -316697444;

      label92:
      while (true) {
         switch (var5) {
            case 113683262:
               int var6 = Integer.MAX_VALUE;
               Iterator var7 = this.a.iterator();
               var5 = (-1325665190) / (6) / (3) * (1233257919)
                  ^ -1259730055;

               label90:
               while (true) {
                  rT var4;
                  switch (var5) {
                     case -1328994501:
                     default:
                        if (var7.hasNext()) {
                           var5 = ((1856401472) * 1757789641 + (1288431265))
                                 * (559493889)
                              - (-1618086749);
                        } else {
                           var5 = -138730030;
                           var5 = mz.aD(var5, 882549362);
                        }
                        continue;
                     case -1328994500:
                        this.f = var6;
                        this.g = 0;
                        if (this.f == Integer.MAX_VALUE) {
                           var5 = -1982795973;
                           var5 = mz.aG(var5, -461112114);
                        } else {
                           var5 = Math.max(
                                 (-1763723417) - (1137778730) ^ -196289061,
                                 927693380
                              )
                              ^ 592897332;
                        }

                        int var10001;
                        label81:
                        while (true) {
                           switch (var5) {
                              case 337485679:
                              default:
                                 var10001 = 1;
                                 var5 = 18602839 * (1931303839) - (897299951);
                                 break label81;
                              case 337485680:
                                 var10001 = 0;
                                 var5 = 18602839;
                                 var5 = mz.aH(var5, -1630520685);
                                 break label81;
                              case 337485681:
                                 uJ.a();
                                 ar.a();
                                 var5 = -256044584;
                                 var5 = mz.av(var5, 949234002);
                           }
                        }

                        while (true) {
                           switch (var5) {
                              case 1336177177:
                                 vE.a();
                                 var5 = -1922804173;
                                 var5 = mz.aw(var5, 70028294);
                                 break;
                              case 1336177178:
                              default:
                                 this.i = (boolean)var10001;
                                 var5 = (-1723607999) * (2114554595) ^ -316697444;
                                 continue label92;
                           }
                        }
                     case -1328994499:
                        tk.O(2);
                        return;
                     case -1328994498:
                        ax var3 = (ax)var7.next();
                        var4 = var3.a();
                        if (var4.h() > this.f) {
                           var5 = (
                                 (1409220023) - (-39745783) - (-1993418648)
                                    ^ -921063115
                              )
                              + 1004824065
                              + -535459589;
                        } else {
                           var5 = -189076321;
                           var5 = mz.aE(var5, 506331542);
                        }
                  }

                  while (true) {
                     switch (var5) {
                        case 540089965:
                           jn.c(Double.longBitsToDouble(Long.parseUnsignedLong("femri19buss7m", 32) ^ -622778734710198026L), 1);
                        case 540089967:
                        default:
                           var6 = Math.min(var6, Math.max(this.f + (1), var4.e()));
                           var5 = ((-189076321) - (178951156))
                                 * 764698073
                                 * (445906807)
                              + -1208981301
                              - -297809582;
                           break;
                        case 540089966:
                           var5 = -1325665190;
                           var5 = mz.aF(var5, 1252434974);
                           continue label90;
                     }
                  }
               }
            case 113683263:
            default:
               if (!this.i) {
                  var5 = 2141602878;
                  var5 = mz.ax(var5, -1672931954);
               } else {
                  var5 = (403963613 / (12) ^ 1561511763)
                     + -1740291498
                     - (-258865964);
               }
               break;
            case 113683264:
               if (this.g < this.a.size()) {
                  var5 = -7439867;
                  var5 = mz.az(var5, -1156227636);
               } else {
                  var5 = 301064372;
                  var5 = mz.ay(var5, 1905174639);
               }
               break;
            case 113683265:
               throw null;
            case 113683266:
               rT var1 = this.a.get(this.g).a();
               long var2 = ((long)var1.g() - var1.d() + (Long.parseUnsignedLong("app7b42vvh58g", 32) ^ -5988403078603696879L))
                  * ((long)var1.i() - var1.f() + (Long.parseUnsignedLong("7on3jkr1fafhv", 32) ^ 8961164518633061950L));
               if (this.f >= var1.e()) {
                  var5 = 844074959;
                  var5 = mz.aB(var5, -390326283);
               } else {
                  var5 = -365961887;
                  var5 = mz.aA(var5, -614307753);
               }

               while (true) {
                  switch (var5) {
                     case 466570295:
                        throw null;
                     case 466570296:
                        this.g += 1;
                        this.h = Long.parseUnsignedLong("fmqackkebo1c", 32) ^ 566127976503435308L;
                        var5 = (-1723607999) * 2114554595 ^ -316697444;
                        continue label92;
                     case 466570297:
                     default:
                        if (this.f <= var1.h()) {
                           var5 = Math.max(810382399, 1277987937) * 1334142357
                              ^ -579095218;
                        } else {
                           var5 = (
                                    Math.max(-365961887, 2085003729)
                                       ^ 904044748
                                       ^ -1227116462
                                 )
                                 / 16
                              - (-467095843);
                        }
                        break;
                     case 466570298:
                        return;
                     case 466570299:
                        if (this.h < var2) {
                           var5 = -1662538593;
                           var5 = mz.aC(var5, 952075527);
                        } else {
                           var5 = (
                                    Math.max(-365961887, 2085003729)
                                       ^ 904044748
                                       ^ -1227116462
                                 )
                                 / 16
                              - -467095843;
                        }
                  }
               }
            case 113683267:
               return;
         }
      }
   }

   public fn<S> j(BlockPos var1, int var2, Predicate<sA<S>> var3, Predicate<BlockPos> var4, Predicate<BlockPos> var5) {
      return this.k(var1, var2, var3, var4, var5, null);
   }

   public fn<S> k(BlockPos var1, int var2, Predicate<sA<S>> var3, Predicate<BlockPos> var4, Predicate<BlockPos> var5, Predicate<sA<S>> var6) {
      return this.l(var1, var2, var3, var4, var5, var6, null);
   }

   public fn<S> l(
      BlockPos var1, int var2, Predicate<sA<S>> var3, Predicate<BlockPos> var4, Predicate<BlockPos> var5, Predicate<sA<S>> var6, Predicate<sA<S>> var7
   ) {
      return this.m(var1, var2, var3, var4, var5, var6, var7, null);
   }

   public fn<S> m(
      BlockPos var1,
      int var2,
      Predicate<sA<S>> var3,
      Predicate<BlockPos> var4,
      Predicate<BlockPos> var5,
      Predicate<sA<S>> var6,
      Predicate<sA<S>> var7,
      Predicate<sA<S>> var8
   ) {
      return this.n(var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public fn<S> n(
      BlockPos var1,
      int var2,
      Predicate<sA<S>> var3,
      Predicate<BlockPos> var4,
      Predicate<BlockPos> var5,
      Predicate<sA<S>> var6,
      Predicate<sA<S>> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9
   ) {
      return this.o(var1, var2, var3, var4, var5, var6, var7, var8, var9, null);
   }

   public fn<S> o(
      BlockPos var1,
      int var2,
      Predicate<sA<S>> var3,
      Predicate<BlockPos> var4,
      Predicate<BlockPos> var5,
      Predicate<sA<S>> var6,
      Predicate<sA<S>> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9,
      Predicate<sA<S>> var10
   ) {
      return this.p(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, null, null);
   }

   public fn<S> p(
      BlockPos var1,
      int var2,
      Predicate<sA<S>> var3,
      Predicate<BlockPos> var4,
      Predicate<BlockPos> var5,
      Predicate<sA<S>> var6,
      Predicate<sA<S>> var7,
      Predicate<sA<S>> var8,
      Predicate<sA<S>> var9,
      Predicate<sA<S>> var10,
      Predicate<sA<S>> var11,
      Predicate<sA<S>> var12
   ) {
      Comparator var13 = Comparator.<BlockPos>comparingDouble(var1x -> var1x.getSquaredDistance(var1))
         .thenComparingInt(Vec3i::getX)
         .thenComparingInt(Vec3i::getZ);
      if (!var1.equals(this.e)) {
         this.c.clear();
         this.e = var1.toImmutable();
      }

      int var14 = Math.max(1, var2);
      int var15 = 0;
      sA var16 = null;
      Comparator var17 = Comparator.comparingInt(Vec3i::getY).thenComparing(var13);
      PriorityQueue var18 = new PriorityQueue(32, var17.reversed());

      for (Entry var20 : this.b.entrySet()) {
         if (!this.i && (Integer)var20.getKey() > this.f) {
            break;
         }

         if (!this.i && (Integer)var20.getKey() == this.f) {
            return new fn<>(
               List.of(),
               (Integer)var20.getKey(),
               0,
               false,
               (boolean)(0),
               null,
               null,
               var15,
               var16,
               s(var18, var17, var1),
               (boolean)((int)1259151895L ^ true)
            );
         }

         int var21 = 0;
         int var22 = 0;
         int var23 = 0;
         int var24 = 0;
         int var25 = 0;
         int var26 = 0;
         int var27 = 0;
         int var28 = 0;
         int var29 = 0;
         String var30 = null;
         BlockPos var31 = null;
         BlockPos var32 = null;
         BlockPos var33 = null;
         sA var34 = null;
         sA var35 = null;
         sA var36 = null;
         PriorityQueue var37 = new PriorityQueue(Math.min(var14, 64), var13.reversed());
         PriorityQueue var38 = new PriorityQueue(Math.min(var14, 64), var13.reversed());
         PriorityQueue var39 = new PriorityQueue(Math.min(var14, 64), var13.reversed());
         boolean var40 = this.d.contains(var20.getKey());
         Iterable var41 = var40
            ? ((Map)var20.getValue()).values()
            : this.c.computeIfAbsent((Integer)var20.getKey(), var3x -> q(((Map)var20.getValue()).values(), var1, var13));
         ArrayList var42 = new ArrayList();
         int[] var43 = new int[Math.min(((Map)var20.getValue()).size(), 64)];

         for (sA var45 : var41) {
            BlockPos var46 = var45.a();
            if (!var3.test(var45)) {
               if (var11 != null && var11.test(var45)) {
                  if (var6 != null && var6.test(var45)) {
                     var15++;
                  } else {
                     var29++;
                  }
               } else if (var12 != null && var12.test(var45)) {
                  if (var6 != null && var6.test(var45)) {
                     var15++;
                  }
               } else if (var9 != null && var9.test(var45)) {
                  if (var6 != null && var6.test(var45)) {
                     var15++;
                  } else if (var7 != null && var4.test(var46) && var7.test(var45)) {
                     var28++;
                  } else if (var10 != null && var10.test(var45)) {
                     var24++;
                  } else {
                     var25++;
                     if (var30 == null) {
                        var30 = "short " + var46 + "=" + var45.b();
                     }
                  }
               }
            } else if (var6 != null && var6.test(var45)) {
               var15++;
               if (var16 == null) {
                  var16 = var45;
               }

               int var58 = var8 != null && var8.test(var45) ? 1 : 0;
               if (var58 != 0) {
                  if (var10 != null && var10.test(var45)) {
                     var27++;
                  } else {
                     var26++;
                  }
               }

               if ((var18.size() < (32) || var17.compare(var46, (BlockPos)var18.peek()) < 0) && (var8 == null || var58 != 0)) {
                  if (var18.size() == 32) {
                     var18.poll();
                  }

                  var18.add(var46);
               }
            } else {
               int var47 = var21++;
               int var48 = var7 != null && var7.test(var45) ? 1 : 0;
               int var49 = var48 == 0 && var10 != null && var10.test(var45) ? 1 : 0;
               if (var48 == 0 && var49 == 0 && var30 == null) {
                  var30 = var46 + "=" + var45.b();
               }

               if (var48 != 0) {
                  var22++;
               }

               if (var49 != 0) {
                  var23++;
               }

               boolean var50 = var5.test(var46);
               int var51 = var50 && var4.test(var46) ? 1 : 0;
               var42.add(var45);
               if (var47 >= var43.length) {
                  var43 = Arrays.copyOf(var43, Math.max(16, var43.length * 2));
               }

               int var52 = var48 != 0 ? 2 : (var49 != 0 ? 1 : 0);
               var43[var47] = var52
                  | (var50 ? 4 : 0)
                  | (var51 != 0 ? 8 : 0);
               if (!var50) {
                  if (var48 != 0) {
                     if (var35 == null || var13.compare(var46, var35.a()) < 0) {
                        var35 = var45;
                     }
                  } else if (var49 != 0) {
                     if (var36 == null || var13.compare(var46, var36.a()) < 0) {
                        var36 = var45;
                     }
                  } else if (var34 == null || var13.compare(var46, var34.a()) < 0) {
                     var34 = var45;
                  }
               } else {
                  PriorityQueue var53 = var48 != 0 ? var39 : (var49 != 0 ? var37 : var38);
                  if (var51 == 0) {
                     if (var48 != 0) {
                        if (var33 == null || var13.compare(var46, var33) < 0) {
                           var33 = var46;
                        }
                     } else if (var49 != 0) {
                        if (var32 == null || var13.compare(var46, var32) < 0) {
                           var32 = var46;
                        }
                     } else if (var31 == null || var13.compare(var46, var31) < 0) {
                        var31 = var46;
                     }
                  } else if (var53.size() < var14) {
                     var53.add(var46);
                  } else if (var13.compare(var46, (BlockPos)var53.peek()) < 0) {
                     var53.poll();
                     var53.add(var46);
                  }
               }
            }
         }

         int var54 = var21 <= 0 && var25 <= 0 && var24 <= 0 && var28 <= 0 && var26 <= 0 && var27 <= 0 && var29 <= 0 ? 0 : 1;
         if (var54 == 0) {
            if (this.d.add((Integer)var20.getKey())) {
               this.c.remove(var20.getKey());
            }
         } else {
            this.d.remove(var20.getKey());
         }

         if (var54 != 0) {
            int[] var55 = r(var42, var43, var1, var14, var25, var24, var26, var27);
            if (var55 != null) {
               int var57 = var55[0] != 0 ? 1 : 0;
               int var60 = var55[1] != 0 ? 1 : 0;
               sC.L = "layer="
                  + var20.getKey()
                  + " missing="
                  + var21
                  + " late="
                  + var22
                  + " middle="
                  + var23
                  + " dryShort="
                  + var25
                  + " middleShort="
                  + var24
                  + " fluidShort="
                  + var28
                  + " containShort="
                  + var29
                  + " bootstrapHeld="
                  + var26
                  + " bootstrapMiddle="
                  + var27
                  + " deferred="
                  + var15
                  + " firstOrdinary="
                  + var30;
               ArrayList var62 = new ArrayList(var55.length - 7);

               for (int var64 = 7; var64 < var55.length; var64++) {
                  var62.add(((sA)var42.get(var55[var64])).a());
               }

               BlockPos var65 = var55[5] >= 0 ? ((sA)var42.get(var55[5])).a() : null;
               sA var67 = var55[6] >= 0 ? (sA)var42.get(var55[6]) : null;
               return new fn<>(
                  List.copyOf(var62),
                  (Integer)var20.getKey(),
                  var21,
                  (boolean)(!this.i && this.f <= var20.getKey() ? 0 : 1),
                  (boolean)((int)-1753327425L ^ true),
                  var65,
                  var67,
                  var15,
                  var16,
                  s(var18, var17, var1),
                  (boolean)var57,
                  var25 + var24 + var28,
                  (boolean)var60,
                  var29
               );
            }

            int var56 = var25 <= 0 && var26 <= 0 && var21 - var22 - var23 <= 0 ? 0 : 1;
            int var59 = var56 != 0 || var24 <= 0 && var23 <= 0 && var27 <= 0 ? 0 : 1;
            int var61 = var56 == 0 && var59 == 0 && var22 == var21 ? 1 : 0;
            sC.L = "layer="
               + var20.getKey()
               + " missing="
               + var21
               + " late="
               + var22
               + " middle="
               + var23
               + " dryShort="
               + var25
               + " middleShort="
               + var24
               + " fluidShort="
               + var28
               + " containShort="
               + var29
               + " bootstrapHeld="
               + var26
               + " bootstrapMiddle="
               + var27
               + " deferred="
               + var15
               + " firstOrdinary="
               + var30;
            ArrayList var63 = new ArrayList(var61 != 0 ? var39 : (var59 != 0 ? var37 : var38));
            var63.sort(var13);
            BlockPos var66 = var61 != 0 ? var33 : (var59 != 0 ? var32 : var31);
            return new fn<>(
               List.copyOf(var63),
               (Integer)var20.getKey(),
               var21,
               (boolean)(!this.i && this.f <= var20.getKey() ? 0 : 1),
               (boolean)(0),
               var66,
               var61 != 0 ? var35 : (var59 != 0 ? var36 : var34),
               var15,
               var16,
               s(var18, var17, var1),
               (boolean)var61,
               var25 + var24 + var28,
               (boolean)var59,
               var29
            );
         }
      }

      return new fn<>(
         List.of(),
         this.i ? Integer.MAX_VALUE : this.f,
         0,
         this.i,
         (boolean)(this.i && var15 == 0 ? 1 : 0),
         null,
         null,
         var15,
         var16,
         s(var18, var17, var1),
         (boolean)(0)
      );
   }

   private static <S> List<sA<S>> q(Collection<sA<S>> var0, BlockPos var1, Comparator<BlockPos> var2) {
      int var14 = -1967662662 + (1926464319) ^ -1426982448;
      ArrayList var3;
      int var4;
      switch (var14) {
         case 1467655465:
         default:
            var3 = new ArrayList(var0);
            var4 = var3.size();
            if (var4 > (1)) {
               var14 = Math.max(-1860052413 * (1662222621), 1858577637) ^ -482723575;
            } else {
               var14 = ((370336620) + -1247679007) / 13 * (853472075)
                     - 345651220
                  ^ 1161309539;
            }
            break;
         case 1467655466:
            dk.e();
            com.nnpg.aliceclient.access.b.c.f(
               Double.longBitsToDouble(Long.parseUnsignedLong("93b8q9jfvqq9", 32) ^ 4939719619175770953L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4te0ru892cr63", 32) ^ 5672314457173683395L),
               Double.longBitsToDouble(Long.parseUnsignedLong("25tm6t906bdaf", 32) ^ -7131794250489547441L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4slmfifi698e8", 32) ^ 1033241398627049928L),
               Double.longBitsToDouble(Long.parseUnsignedLong("qjaoqi8lgh71", 32) ^ -5567195894365272863L),
               Double.longBitsToDouble(Long.parseUnsignedLong("e2g8b2e20bto8", 32) ^ -6814778482694424824L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1rqddf1ng2hnk", 32) ^ 6767130647870916340L)
            );
            return null;
      }

      label67:
      while (true) {
         switch (var14) {
            case -1912758808:
               var3.sort((var1x, var2x) -> var2.compare(var1x.a(), var2x.a()));
               return var3;
            case -1912758807:
               if (eT.a()) {
                  var14 = -1507218301;
                  var14 = mz.K(var14, -1722309901);
               } else {
                  var14 = 370336620;
                  var14 = mz.J(var14, -987217479);
               }
               break;
            case -1912758806:
               throw null;
            case -1912758805:
               int[] var5 = new int[var4];
               int[] var6 = new int[var4];
               int[] var7 = new int[var4];
               int var8 = 0;
               var14 = 1774182126;
               var14 = mz.L(var14, 1021028658);

               while (true) {
                  switch (var14) {
                     case 1587771227:
                        pK.f(-1, Float.intBitsToFloat(1073741824));
                     case 1587771229:
                        BlockPos var16 = ((sA)var3.get(var8)).a();
                        var5[var8] = var16.getX();
                        var6[var8] = var16.getY();
                        var7[var8] = var16.getZ();
                        var8++;
                        var14 = 1774182126;
                        var14 = mz.M(var14, -574267287);
                        break;
                     case 1587771228:
                     default:
                        if (var8 < var4) {
                           var14 = (
                                    1203248893 * -1473727009 / 12
                                       - -1117441697
                                 )
                                 / (15)
                              + 1524569200;
                        } else {
                           var14 = (-1206298386) - (-495482866) ^ -1962760258;
                        }
                        break;
                     case 1587771230:
                        int[] var15 = eT.l(var5, var6, var7, var1.getX(), var1.getY(), var1.getZ());
                        if (var15 != null) {
                           var14 = (614468393) - -1284253287
                              ^ -1244632128
                              ^ -1736906898;
                           switch (var14) {
                              case 1552203069:
                                 oX.j(
                                    (boolean)((int)1272690783L ^ true),
                                    2,
                                    1,
                                    1
                                 );
                                 return pt.a();
                              case 1552203070:
                              default:
                                 ArrayList var9 = new ArrayList(var4);
                                 int[] var10 = var15;
                                 int var11 = var10.length;
                                 int var12 = 0;
                                 var14 = 984111277;
                                 var14 = mz.O(var14, -1302716976);

                                 while (true) {
                                    switch (var14) {
                                       case 46954370:
                                          return null;
                                       case 46954371:
                                          return var9;
                                       case 46954372:
                                          int var13 = var10[var12];
                                          var9.add((sA)var3.get(var13));
                                          var12++;
                                          var14 = (984111277) / 6
                                             - (-2000983987)
                                             - 2118048160;
                                          break;
                                       case 46954373:
                                       default:
                                          if (var12 < var11) {
                                             var14 = 1491043025;
                                             var14 = mz.P(var14, -1010161937);
                                          } else {
                                             var14 = (
                                                      (-933868022) / (11) + (-203698617)
                                                         ^ -2019590371
                                                   )
                                                   / (7)
                                                - 205482040;
                                          }
                                    }
                                 }
                           }
                        }

                        var14 = 370336620;
                        var14 = mz.N(var14, -346052998);
                        continue label67;
                  }
               }
            case -1912758804:
            default:
               if (var4 <= 262144) {
                  var14 = Math.max(
                        Math.max(Math.max(-1364987937, -980581372), 383247812) - 9341194,
                        -1679481947
                     )
                     - -2008301871;
               } else {
                  var14 = (370336620 + -1247679007) / 13 * 853472075
                        - (345651220)
                     ^ 1161309539;
               }
         }
      }
   }

   private static <S> int[] r(List<sA<S>> var0, int[] var1, BlockPos var2, int var3, int var4, int var5, int var6, int var7) {
      int var18 = 66030541;
      var18 = mz.l(var18, -998185112);

      while (true) {
         switch (var18) {
            case -1402088528:
            default:
               int var8 = var0.size();
               if (var8 <= (262144)) {
                  var18 = Math.max(
                        Math.max(
                           1985189672 + 936950270 ^ -2051801976, -132799082
                        ),
                        988054444
                     )
                     - (-1018871);
               } else {
                  var18 = 1364793329;
                  var18 = mz.c(var18, 769159061);
               }

               while (true) {
                  switch (var18) {
                     case 989073314:
                        return null;
                     case 989073315:
                     default:
                        if (!eT.a()) {
                           var18 = 1364793329;
                           var18 = mz.d(var18, 1797204988);
                        } else {
                           var18 = (
                                    Math.max((1213532410) - -195294144, 1271278271)
                                       ^ -1506117257
                                 )
                                 - (-107127735)
                              ^ -959371744;
                        }
                        break;
                     case 989073317:
                        CrystalAuraPlusPlusContract.cancelDtapMelee();
                        dt.l(
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(0),
                           (boolean)((int)-89592684L ^ true)
                        );
                     case 989073316:
                        int[] var9 = new int[var8];
                        int[] var10 = new int[var8];
                        int[] var11 = new int[var8];
                        byte[] var12 = new byte[var8];
                        byte[] var13 = new byte[var8];
                        byte[] var14 = new byte[var8];
                        int var15 = 0;
                        var18 = -1113625248 * -128203213 * (-1986824913)
                           + 2104368707;

                        label59:
                        while (true) {
                           switch (var18) {
                              case -368731613:
                              default:
                                 if (var15 < var8) {
                                    var18 = -10227802;
                                    var18 = mz.f(var18, -420452013);
                                 } else {
                                    var18 = -1848740234;
                                    var18 = mz.e(var18, -933221181);
                                 }
                                 break;
                              case -368731612:
                                 return eT.n(var9, var10, var11, var12, var13, var14, var2.getX(), var2.getY(), var2.getZ(), var3, var4, var5, var6, var7);
                              case -368731611:
                                 BlockPos var16 = ((sA)var0.get(var15)).a();
                                 var9[var15] = var16.getX();
                                 var10[var15] = var16.getY();
                                 var11[var15] = var16.getZ();
                                 int var17 = var1[var15];
                                 var12[var15] = (byte)(var17 & 3);
                                 byte[] var10000 = var13;
                                 int var10001 = var15;
                                 if ((var17 & 4) != 0) {
                                    var18 = 1042337310
                                          / 9
                                          * -1062849799
                                          / 2
                                       + 2062971852;
                                 } else {
                                    var18 = (-834100217 ^ -1484020904 ^ -783954908)
                                          * (1258088233)
                                       + -27552309
                                       + (-2024777059);
                                 }

                                 while (true) {
                                    int var10002;
                                    switch (var18) {
                                       case -1879931881:
                                          var10002 = 0;
                                          var18 = 1833813638;
                                          var18 = mz.j(var18, 1897788645);
                                          break;
                                       case -1879931879:
                                          ar.e(
                                             Float.intBitsToFloat(0),
                                             Float.intBitsToFloat(1092616192),
                                             (boolean)((int)-513936555L ^ true),
                                             Float.intBitsToFloat(0),
                                             Float.intBitsToFloat(-1082130432),
                                             (boolean)(0)
                                          );
                                       case -1879931880:
                                       default:
                                          var10002 = 1;
                                          var18 = 1173657829;
                                          var18 = mz.g(var18, 855708004);
                                          break;
                                       case -1879931878:
                                          var10002 = 1;
                                          var18 = Math.max(
                                                Math.max(1833813638, 1775478450) / (7)
                                                   ^ -575655765,
                                                1811633155
                                             )
                                             - (2054514577);
                                          break;
                                       case -1879931877:
                                          var10002 = 0;
                                          var18 = 1173657829;
                                          var18 = mz.h(var18, -780529721);
                                    }

                                    switch (var18) {
                                       case -242881423:
                                       default:
                                          var10000[var10001] = (byte)var10002;
                                          var10000 = var14;
                                          var10001 = var15;
                                          if ((var17 & 8) != 0) {
                                             var18 = -192151485 / (13) - (1865150995);
                                          } else {
                                             var18 = -2067128209;
                                             var18 = mz.i(var18, -584138887);
                                          }
                                          break;
                                       case -242881421:
                                          dt.s(Float.intBitsToFloat(0), Float.intBitsToFloat(0));
                                       case -242881422:
                                          var10000[var10001] = (byte)var10002;
                                          var15++;
                                          var18 = -1113625248;
                                          var18 = mz.k(var18, -967407388);
                                          continue label59;
                                    }
                                 }
                              case -368731610:
                                 u.b();
                                 var18 = 2105962991;
                                 var18 = mz.b(var18, -629857812);
                           }
                        }
                  }
               }
            case -1402088527:
               gn.i(0);
               qk.B(12, 1);
               var18 = 1521075253;
               var18 = mz.a(var18, -1401679679);
         }
      }
   }

   private static List<BlockPos> s(PriorityQueue<BlockPos> var0, Comparator<BlockPos> var1, BlockPos var2) {
      label89: {
         int var14 = (Math.max(1591348372, -1703450012) + 1601447932)
               * 1693674757
            - (-1171871704);
         ArrayList var3;
         int var4;
         switch (var14) {
            case 1852944040:
            default:
               var3 = new ArrayList(var0);
               var4 = var3.size();
               if (var4 > 1) {
                  var14 = -103814984;
                  var14 = mz.S(var14, 61333492);
               } else {
                  var14 = (-1767708757 + 1455932690 + -1978245043) / 6
                     ^ 1463835607;
               }
               break;
            case 1852944041:
               break label89;
         }

         label88:
         while (true) {
            switch (var14) {
               case 1152027733:
                  int[] var5 = new int[var4];
                  int[] var6 = new int[var4];
                  int[] var7 = new int[var4];
                  int var8 = 0;
                  var14 = 1640153102;
                  var14 = mz.U(var14, 1875049330);

                  while (true) {
                     switch (var14) {
                        case 731949791:
                           jn.e(-4, 0, 1, 0);
                           var14 = 215890870;
                           var14 = mz.R(var14, -847084310);
                           break;
                        case 731949792:
                           int[] var15 = eT.m(var5, var6, var7, var2.getX(), var2.getY(), var2.getZ(), var4);
                           if (var15 != null) {
                              var14 = (-87341805 - 1401241061 ^ -2023490578)
                                 + (1646825782);

                              while (true) {
                                 switch (var14) {
                                    case -2108781068:
                                       nQ.p(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("30e18airdal3l", 32) ^ 1137203250220848245L),
                                          0,
                                          1
                                       );
                                       break;
                                    case -2108781067:
                                       ArrayList var16 = new ArrayList(var4);
                                       int[] var10 = var15;
                                       int var11 = var10.length;
                                       int var12 = 0;
                                       var14 = -1965619369;
                                       var14 = mz.X(var14, 1957404898);

                                       while (true) {
                                          switch (var14) {
                                             case 1473987439:
                                             default:
                                                if (var12 < var11) {
                                                   var14 = -718820555;
                                                   var14 = mz.Z(var14, 1499944058);
                                                } else {
                                                   var14 = -1010598975;
                                                   var14 = mz.Y(var14, -264380682);
                                                }
                                                break;
                                             case 1473987440:
                                                return List.copyOf(var16);
                                             case 1473987441:
                                                mJ.d(
                                                   -6958,
                                                   2,
                                                   0,
                                                   100,
                                                   3,
                                                   2,
                                                   -2,
                                                   1
                                                );
                                                var14 = ((-552752717) / (7) ^ 391485408)
                                                   + -1550190554;
                                                break;
                                             case 1473987442:
                                                int var13 = var10[var12];
                                                var16.add((BlockPos)var3.get(var13));
                                                var12++;
                                                var14 = -1965619369;
                                                var14 = mz.aa(var14, 1977771427);
                                          }
                                       }
                                    case -2108781066:
                                 }

                                 if (var15.length != var4) {
                                    var14 = -1767708757;
                                    var14 = mz.W(var14, -1230788439);
                                    continue label88;
                                 }

                                 var14 = (-625672631)
                                    + 774670453
                                    - (-847411192)
                                    + -416570469
                                    + (-1628071500)
                                    - 1060548112;
                              }
                           } else {
                              var14 = (-1767708757 + (1455932690) + (-1978245043)) / 6 ^ 1463835607;
                              continue label88;
                           }
                        case 731949793:
                           BlockPos var9 = (BlockPos)var3.get(var8);
                           var5[var8] = var9.getX();
                           var6[var8] = var9.getY();
                           var7[var8] = var9.getZ();
                           var8++;
                           var14 = 1640153102;
                           var14 = mz.V(var14, 1799497298);
                           break;
                        case 731949794:
                        default:
                           if (var8 < var4) {
                              var14 = -1812540908 / (2) + 1638220247;
                           } else {
                              var14 = (
                                       (-422918643 + (-1372618822)) / 9
                                          - 982364687
                                    )
                                    * -368295495
                                 + (1860782665);
                           }
                     }
                  }
               case 1152027734:
                  var3.sort(var1);
                  return List.copyOf(var3);
               case 1152027735:
               default:
                  if (var4 <= (262144)) {
                     var14 = 1023878170;
                     var14 = mz.T(var14, -308431201);
                  } else {
                     var14 = (-1767708757 + (1455932690) + -1978245043) / 6
                        ^ 1463835607;
                  }
                  break;
               case 1152027736:
                  if (eT.a()) {
                     var14 = (1752634529) + (1355516182) + -1956122978;
                  } else {
                     var14 = (-1767708757 + (1455932690) + -1978245043) / (6)
                        ^ 1463835607;
                  }
                  break;
               case 1152027737:
                  break label88;
            }
         }
      }

      ow.v(5, -8);
      return uC.d();
   }

   public sI<S> t(Predicate<sA<S>> var1, Predicate<sA<S>> var2, Predicate<sA<S>> var3, Predicate<sA<S>> var4) {
      int var12 = 1908692189;
      var12 = mz.I(var12, 640242107);
      switch (var12) {
         case 1594885416:
         default:
            Iterator var5 = this.b.entrySet().iterator();
            var12 = (Math.max(1580935674 + (1948070514), 1110195008) ^ -1086684252)
               - 1389754326;

            label172:
            while (true) {
               Entry var6;
               switch (var12) {
                  case -1438596852:
                     throw null;
                  case -1438596851:
                     sI var46 = new sI;
                     Map var47 = Map.of();
                     if (this.i) {
                        var12 = 1913147329;
                        var12 = mz.G(var12, -113385799);
                     } else {
                        var12 = -906517940;
                        var12 = mz.F(var12, 1666811176);
                     }

                     int var48;
                     switch (var12) {
                        case -1558757088:
                           bX.v(Long.parseUnsignedLong("404tmk47ejlr0", 32) ^ 4617234845841086307L);
                           J.n(2, 15, 0, 100);
                           return null;
                        case -1558757087:
                        default:
                           var48 = Integer.MAX_VALUE;
                           var12 = -1324465102;
                           var12 = mz.H(var12, -140606421);
                           break;
                        case -1558757086:
                           var48 = this.f;
                           var12 = (-1324465102) * 1618981413 + (-1274641526);
                     }

                     switch (var12) {
                        case -884006204:
                        default:
                           var46./* $VF: Unable to resugar constructor */<init>(var47, var48, this.i);
                           return var46;
                        case -884006203:
                           jI.l((boolean)((int)-1502888764L ^ true), (boolean)((int)1184899923L ^ true), 0);
                           ly.j(Double.longBitsToDouble(Long.parseUnsignedLong("che87gvv3f488", 32) ^ -8599333732820217592L));
                           return null;
                     }
                  case -1438596850:
                  default:
                     if (var5.hasNext()) {
                        var12 = -700965576;
                        var12 = mz.n(var12, 1756932553);
                     } else {
                        var12 = 308257007;
                        var12 = mz.m(var12, -1742538395);
                     }
                     continue;
                  case -1438596849:
                     var6 = (Entry)var5.next();
                     if (!this.i) {
                        var12 = Math.max(1766654806, 146373653) ^ -815138156;
                     } else {
                        var12 = 503361512;
                        var12 = mz.o(var12, -303717043);
                     }
               }

               while (true) {
                  switch (var12) {
                     case -1507526209:
                        if (!this.i) {
                           var12 = Math.max(
                                 700286171 + 1764738924 + -860157576, -1351262214
                              )
                              - -1182573572;
                        } else {
                           var12 = 187592622;
                           var12 = mz.r(var12, 1661043038);
                        }
                        break;
                     case -1507526208:
                        var12 = 308257007;
                        var12 = mz.q(var12, 566557339);
                        continue label172;
                     case -1507526207:
                        int var7 = 0;
                        int var8 = 0;
                        LinkedHashMap var9 = new LinkedHashMap();
                        Iterator var10 = ((Map)var6.getValue()).values().iterator();
                        var12 = -13508971 / 7 * -261833407
                           - (-1817970477);

                        label164:
                        while (true) {
                           sA var11;
                           switch (var12) {
                              case -1098404754:
                                 rR.g(0.0);
                                 gM.c(7);
                              case -1098404753:
                                 var12 = (
                                       Math.max((1580935674) + (1948070514), 1110195008)
                                          ^ -1086684252
                                    )
                                    - 1389754326;
                                 continue label172;
                              case -1098404752:
                              default:
                                 if (var10.hasNext()) {
                                    var12 = Math.max(-631521969, -1741409404)
                                          / 11
                                          * 1914937595
                                       - -218182219
                                       - (2073400360);
                                 } else {
                                    var12 = Math.max(-865904729, 1096547253) * -767940831
                                       + -850286819;
                                 }
                                 continue;
                              case -1098404751:
                                 sI var10000 = new sI;
                                 if (var8 != 0) {
                                    var12 = 2078762101;
                                    var12 = mz.B(var12, 1140870314);
                                 } else {
                                    var12 = 1257152663;
                                    var12 = mz.A(var12, 260237820);
                                 }

                                 Map var10002;
                                 switch (var12) {
                                    case -1455983862:
                                    default:
                                       var10002 = Map.of();
                                       var12 = Math.max(-785628186, -1635076991) - -87861345;
                                       break;
                                    case -1455983861:
                                       v.a();
                                       return null;
                                    case -1455983860:
                                       var10002 = Map.copyOf(var9);
                                       var12 = -785628186;
                                       var12 = mz.C(var12, 2039154224);
                                 }

                                 int var10003;
                                 int var10004;
                                 switch (var12) {
                                    case -697766842:
                                       tm.q(
                                          (boolean)((int)1334041686L ^ true),
                                          1,
                                          0,
                                          100,
                                          4,
                                          false,
                                          64,
                                          -1,
                                          1000,
                                          (boolean)((int)1594585637L ^ true),
                                          5,
                                          2,
                                          2
                                       );
                                       dM.m(
                                          -1,
                                          -1,
                                          Long.parseUnsignedLong("8roadtmgivpe7", 32) ^ -8223205761594956345L,
                                          (boolean)(1),
                                          Long.parseUnsignedLong("bnknthg5i3iu1", 32) ^ -4912585465583776829L,
                                          0,
                                          1
                                       );
                                    case -697766841:
                                    default:
                                       var10003 = (Integer)var6.getKey();
                                       if (var8 == 0) {
                                          var12 = 682592233;
                                          var12 = mz.D(var12, -574664443);
                                       } else {
                                          var12 = (730368032) / (16) * (1725065277)
                                             - (-593230161)
                                             + (-1481571226);
                                       }

                                       switch (var12) {
                                          case 790516911:
                                          default:
                                             var10004 = 1;
                                             var12 = -783151912;
                                             var12 = mz.E(var12, -379595512);
                                             break;
                                          case 790516912:
                                             ai.h(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("akon2u65jagq6", 32) ^ 1554554348446761798L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("t5574q9k6c8d", 32) ^ 3563656989278155021L),
                                                0,
                                                1000,
                                                0,
                                                -1,
                                                -7,
                                                1000
                                             );
                                             gt.i(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(1094713344));
                                             return null;
                                          case 790516913:
                                             var10004 = 0;
                                             var12 = 2058797410 / 13
                                                ^ 1414791537;
                                       }
                                 }

                                 while (true) {
                                    switch (var12) {
                                       case 1562674293:
                                          iB.g(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9heasl8u95qin", 32) ^ 2835399326636894807L),
                                             2.0,
                                             1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5uqoqaufkjj8l", 32) ^ 2247888127648189717L)
                                          );
                                          var12 = -843225730 * (281178969)
                                             - (973972753);
                                          break;
                                       case 1562674294:
                                       default:
                                          var10000./* $VF: Unable to resugar constructor */<init>(var10002, var10003, (boolean)var10004);
                                          return var10000;
                                    }
                                 }
                              case -1098404750:
                                 if (var7 != 0) {
                                    var12 = Math.max(
                                          -2096013287 ^ -1494774596 ^ -363292391,
                                          980285394
                                       )
                                       - 2078690145;
                                 } else {
                                    var12 = (
                                          ((1591116819) + -1919035077 + (-1654040398))
                                                / (14)
                                             ^ -856140172
                                       )
                                       + (-2096092130);
                                 }
                                 continue;
                              case -1098404749:
                                 var11 = (sA)var10.next();
                                 if (!var1.test(var11)) {
                                    var12 = -13508971 / 7 * -261833407 - -1817970477;
                                    continue;
                                 }

                                 var12 = -1983116874;
                                 var12 = mz.t(var12, 1485991367);
                           }

                           while (true) {
                              switch (var12) {
                                 case 1981771258:
                                    var7 = 1;
                                    if (var3 != null) {
                                       var12 = -332081505 / 12 ^ -2008624784;
                                    } else {
                                       var12 = (685431930)
                                             * -284739039
                                             * -1103510071
                                             * (-180055827)
                                          - 721427011;
                                    }
                                    break;
                                 case 1981771259:
                                    var8 = 1;
                                    var12 = -148375511;
                                    var12 = mz.x(var12, 1009440330);
                                    break;
                                 case 1981771260:
                                    var9.merge(var11.b(), 1, Integer::sum);
                                    var12 = (-148375511)
                                       - -1411271980
                                       + (1708968173)
                                       - 990093378;
                                    break;
                                 case 1981771261:
                                 default:
                                    if (var2 != null) {
                                       var12 = 1317873453;
                                       var12 = mz.v(var12, 1190363688);
                                    } else {
                                       var12 = 1036054045;
                                       var12 = mz.u(var12, 807284552);
                                    }
                                    break;
                                 case 1981771262:
                                    if (var3.test(var11)) {
                                       var12 = Math.max(-1627881772 + 1226116752, -1854092260)
                                             * (1245750009)
                                          + (-327704649);
                                    } else {
                                       var12 = (685431930) * (-284739039) * -1103510071 * -180055827
                                          - 721427011;
                                    }
                                    break;
                                 case 1981771263:
                                    if (var4.test(var11)) {
                                       var12 = -1851189626;
                                       var12 = mz.y(var12, 1368025670);
                                    } else {
                                       var12 = -148375511
                                          - (-1411271980)
                                          + 1708968173
                                          - 990093378;
                                    }
                                    break;
                                 case 1981771264:
                                    var12 = -13508971;
                                    var12 = mz.z(var12, 975223820);
                                    continue label164;
                                 case 1981771265:
                                    if (var2.test(var11)) {
                                       var12 = -782816649 + (-2083743381) ^ 591179232;
                                    } else {
                                       var12 = -820954807 + -1492241231;
                                    }
                                    break;
                                 case 1981771266:
                                    var12 = -13508971;
                                    var12 = mz.w(var12, 1520019354);
                                    continue label164;
                                 case 1981771267:
                                    ja.c(Double.longBitsToDouble(Long.parseUnsignedLong("cep994vudv8n1", 32) ^ -8702035128263662879L));
                                    var12 = ((1750387024) - -1360806276 ^ 1982728110)
                                       + (-358909859);
                              }
                           }
                        }
                     case -1507526206:
                     default:
                        if ((Integer)var6.getKey() > this.f) {
                           var12 = 1185892942 / (2) / (4)
                              - (1655762825);
                        } else {
                           var12 = 503361512;
                           var12 = mz.p(var12, 2039184831);
                        }
                        break;
                     case -1507526205:
                        if ((Integer)var6.getKey() == this.f) {
                           var12 = (
                                    1066266239 * (286088393)
                                       - 1877754299
                                 )
                                 * 1745121949
                              - 1806815176;
                        } else {
                           var12 = 187592622;
                           var12 = mz.s(var12, 329082904);
                        }
                        break;
                     case -1507526204:
                        return new sI<>(Map.of(), (Integer)var6.getKey(), (boolean)(0));
                     case -1507526203:
                        throw null;
                  }
               }
            }
         case 1594885417:
            throw null;
      }
   }

}
