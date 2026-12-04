package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.ThudamBridge;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;

public final class kM<K> {
   private static final int a = 0;
   private static final int b = 1;
   private static final int c = 2;
   private static final int d = 3;
   private final List<ir<K>> e;
   private final Map<K, ir<K>> f;
   private final List<rG<K>> g;
   private final NavigableMap<Integer, ch> h;
   private final Q i;
   private final int j;
   private static final String[] k;
private kM(List<ir<K>> var1, Map<K, ir<K>> var2, List<rG<K>> var3, NavigableMap<Integer, ch> var4, Q var5, int var6) {
      this.e = var1;
      this.f = var2;
      this.g = var3;
      this.h = var4;
      this.i = var5;
      this.j = var6;
   }

   public static <K> kM<K> a(
      Map<Integer, Map<K, Integer>> var0,
      Map<Integer, Map<K, Integer>> var1,
      Set<Integer> var2,
      Map<K, Integer> var3,
      Map<K, Integer> var4,
      Map<K, Integer> var5,
      int var6,
      Comparator<K> var7
   ) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7, null);
   }

   public static <K> kM<K> b(
      Map<Integer, Map<K, Integer>> var0,
      Map<Integer, Map<K, Integer>> var1,
      Set<Integer> var2,
      Map<K, Integer> var3,
      Map<K, Integer> var4,
      Map<K, Integer> var5,
      int var6,
      Comparator<K> var7,
      Comparator<Integer> var8
   ) {
      label198: {
         TreeMap var9;
         TreeMap var10;
         TreeMap var11;
         LinkedHashMap var12;
         ArrayList var13;
         int var14;
         int var66;
         TreeSet var106;
         Comparator var10002;
         var66 = 654912083;
         var66 = iT.ad(var66, -2021956468);
         label172:
         switch (var66) {
            case -416738174:
            default:
               var9 = x(var0);
               var10 = x(var1);
               var11 = new TreeMap();
               var12 = new LinkedHashMap();
               var13 = new ArrayList();
               if (var6 != -2147483648) {
                  var66 = -165595574
                        * -281628337
                        / 12
                        / 11
                     - (1891208398);
               } else {
                  var66 = -1052458227 - (-885185938) - (1709142391);
               }

               int var10000;
               switch (var66) {
                  case -1876414681:
                  default:
                     var10000 = 1;
                     var66 = ((243786461) / (10) ^ 1319222016)
                        + -450813257
                        - (-479272016);
                     break;
                  case -1876414680:
                     var10000 = 0;
                     var66 = 243786461;
                     var66 = iT.y(var66, 1068207421);
                     break;
                  case -1876414679:
                     return null;
               }

               switch (var66) {
                  case 1367639325:
                  default:
                     var14 = var10000;
                     var106 = new TreeSet;
                     if (var8 != null) {
                        var66 = -306164231;
                        var66 = iT.A(var66, -1181248708);
                     } else {
                        var66 = 874181707;
                        var66 = iT.z(var66, 864584731);
                     }

                     switch (var66) {
                        case -1006114596:
                           throw null;
                        case -1006114595:
                        default:
                           var10002 = var8;
                           var66 = 1686406695;
                           var66 = iT.B(var66, -355959827);
                           break label172;
                        case -1006114594:
                           var10002 = Comparator.naturalOrder();
                           var66 = 1686406695;
                           var66 = iT.C(var66, -1441502650);
                           break label172;
                     }
                  case 1367639326:
                     eH.K(Long.parseUnsignedLong("886243iphl7gn", 32) ^ 8928311371207369192L, 10L, Long.parseUnsignedLong("dugga5vm1ul4n", 32) ^ -2359312053847501675L);
                     return null;
               }
            case -416738173:
               break label198;
         }

         label194:
         while (true) {
            switch (var66) {
               case -872188342:
                  my.u(
                     1,
                     11,
                     0,
                     1,
                     -1,
                     10,
                     10
                  );
                  var66 = -790554096;
                  var66 = iT.v(var66, 892831255);
                  break;
               case -872188341:
               default:
                  var106./* $VF: Unable to resugar constructor */<init>(var10002);
                  TreeSet var15 = var106;
                  var15.addAll(var9.keySet());
                  var15.addAll(var10.keySet());
                  Iterator var16 = var15.iterator();
                  var66 = 320756279;
                  var66 = iT.D(var66, 735009298);

                  label189:
                  while (true) {
                     Map var107;
                     switch (var66) {
                        case 1264435082:
                           var107 = Map.of();
                           var66 = -1500684842;
                           var66 = iT.P(var66, -1174457437);
                           break;
                        case 1264435083:
                           int var17 = (Integer)var16.next();
                           Map var18 = var9.getOrDefault(var17, Map.of());
                           long var10004 = Long.parseUnsignedLong("e3njgqkfirjph", 32) ^ -2171173909692559567L;
                           int var10005 = 0;
                           if (var14 != 0) {
                              var66 = Math.max(
                                    1255540922 * -1294276911
                                       - (-1896746401)
                                       + (775742986),
                                    -1270176726
                                 )
                                 ^ -84864323;
                           } else {
                              var66 = -927622612;
                              var66 = iT.E(var66, -1166827258);
                           }

                           while (true) {
                              int var10006;
                              switch (var66) {
                                 case 1018314039:
                                    var10006 = 1;
                                    var66 = 479241351;
                                    var66 = iT.G(var66, 1261118587);
                                    break;
                                 case 1018314040:
                                 default:
                                    if (var17 == var6) {
                                       var66 = Math.max(
                                             -80509500 + (-532900408) ^ 530063830, 1511447623
                                          )
                                          ^ 1722081648;
                                    } else {
                                       var66 = -927622612;
                                       var66 = iT.F(var66, 351653415);
                                    }
                                    continue;
                                 case 1018314041:
                                    throw null;
                                 case 1018314042:
                                    var10006 = 0;
                                    var66 = 479241351;
                                    var66 = iT.H(var66, -1350823351);
                              }

                              switch (var66) {
                                 case -106436048:
                                 default:
                                    long[] var19 = r(var18, var12, var3, var4, var10004, (boolean)var10005, (boolean)var10006, var13);
                                    long var20 = Long.parseUnsignedLong("6t166b4m0kn1g", 32) ^ 7963708127391145008L;
                                    Iterator var22 = var10.getOrDefault(var17, Map.of()).entrySet().iterator();
                                    var66 = (-155538770 ^ 976306628 ^ -1621243918)
                                          / (9)
                                       + -1075334750;

                                    while (true) {
                                       int var108;
                                       switch (var66) {
                                          case -919051971:
                                             if (var2.contains(var17)) {
                                                var66 = -840883080
                                                   - -828351949
                                                   - -1839624624
                                                   - 1049587035
                                                   + -1696558426;
                                             } else {
                                                var66 = -1310953800;
                                                var66 = iT.L(var66, 235013924);
                                             }
                                             continue;
                                          case -919051970:
                                             Entry var23 = (Entry)var22.next();
                                             long[] var109 = var12.computeIfAbsent(var23.getKey(), var2x -> w(var2x, var3, var4));
                                             var109[1] = var109[1] + (Long)var23.getValue();
                                             var20 += var23.getValue();
                                             var66 = -155538770;
                                             var66 = iT.I(var66, 168098971);
                                             continue;
                                          case -919051969:
                                             var108 = 0;
                                             var66 = Math.max(
                                                   (-2119323889 + 1048614708) / (11),
                                                   2069211584
                                                )
                                                - (-1087370954);
                                             break;
                                          case -919051968:
                                             var108 = 1;
                                             var66 = -2119323889;
                                             var66 = iT.M(var66, -897854839);
                                             break;
                                          case -919051967:
                                          default:
                                             if (var22.hasNext()) {
                                                var66 = (
                                                      ((-870551897) + (-1408843778)) / 12
                                                         ^ -930415762
                                                   )
                                                   + (112216923);
                                             } else {
                                                var66 = -1712720399 ^ -1222044879 ^ -403142782;
                                             }
                                             continue;
                                          case -919051966:
                                             if (var2 != null) {
                                                var66 = 343065722;
                                                var66 = iT.K(var66, 1407565001);
                                             } else {
                                                var66 = -1310953800;
                                                var66 = iT.J(var66, 1493611012);
                                             }
                                             continue;
                                          case -919051965:
                                             break label194;
                                       }

                                       switch (var66) {
                                          case -1138384757:
                                             jn.I(
                                                Long.parseUnsignedLong("3ftmjo3vklsr8", 32) ^ 4032643342227141481L,
                                                Long.parseUnsignedLong("cfl644q8fvg2p", 32) ^ -4047394495178751912L,
                                                Long.parseUnsignedLong("94o9injak76hj", 32) ^ -7898976484817921421L,
                                                Long.parseUnsignedLong("5ehvdobp5i7fe", 32) ^ 6289256826191551980L
                                             );
                                          case -1138384758:
                                          default:
                                             int var54 = var108;
                                             var11.put(
                                                var17,
                                                new ch(
                                                   var17,
                                                   z(var19[0]),
                                                   z(var20),
                                                   z(var19[2]),
                                                   z(var19[3]),
                                                   z(var19[4]),
                                                   (boolean)var54
                                                )
                                             );
                                             var66 = 320756279;
                                             var66 = iT.N(var66, 1369513850);
                                             continue label189;
                                       }
                                    }
                                 case -106436047:
                                    throw null;
                              }
                           }
                        case 1264435084:
                           var107 = var9.getOrDefault(var6, Map.of());
                           var66 = (-1500684842) / 7 * 169327507
                              - (-463305792)
                              + -1266732760
                              - 206134284;
                           break;
                        case 1264435085:
                           break label194;
                        case 1264435086:
                        default:
                           if (var16.hasNext()) {
                              var66 = ((-1953627599) / 5 ^ -1679186094)
                                 - 801671517
                                 + 130458053;
                           } else {
                              var66 = (
                                    -1932726976
                                          + -1416233634
                                          - (-1426783988)
                                       ^ 24143401
                                 )
                                 - 1086312492;
                           }
                           continue;
                        case 1264435087:
                           if (var14 != 0) {
                              var66 = 99947020;
                              var66 = iT.O(var66, 377689830);
                           } else {
                              var66 = Math.max(
                                    (-329973383 - -1660162769) / (15)
                                       + (1649630005),
                                    -539992365
                                 )
                                 - 473874215;
                           }
                           continue;
                     }

                     while (true) {
                        switch (var66) {
                           case 786804839:
                              gn.r(
                                 (boolean)((int)-1812580442L ^ true),
                                 (boolean)(1),
                                 (boolean)((int)-547512043L ^ true),
                                 (boolean)(0)
                              );
                              kx.z(
                                 7314,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("mdlf37a2piq1", 32) ^ 3802919460829711169L),
                                 1,
                                 2,
                                 2
                              );
                              var66 = 1292386957;
                              var66 = iT.w(var66, -1906990488);
                              break;
                           case 786804840:
                           default:
                              Map var50 = var107;
                              ArrayList var51 = new ArrayList();
                              LinkedHashMap var52 = new LinkedHashMap();
                              long var53 = Long.parseUnsignedLong("eaub1vlghvqtn", 32) ^ -1911388825957962825L;
                              long var21 = 0L;
                              long var55 = Long.parseUnsignedLong("3uvjb705lv0ou", 32) ^ 4575212159908152094L;
                              long var25 = Long.parseUnsignedLong("pje1t7m3nk1c", 32) ^ 922606709115703340L;
                              int var27 = 0;
                              int var28 = 0;
                              int var29 = 0;
                              int var30 = 0;
                              Iterator var31 = var12.entrySet().iterator();
                              var66 = 372890150;
                              var66 = iT.Q(var66, 1272558102);

                              label164:
                              while (true) {
                                 Comparator var110;
                                 switch (var66) {
                                    case 636821614:
                                       var110 = Comparator.comparing(String::valueOf);
                                       var66 = 1360660868;
                                       var66 = iT.ac(var66, -416747468);
                                       break;
                                    case 636821615:
                                       throw null;
                                    case 636821616:
                                       Entry var32 = (Entry)var31.next();
                                       Object var33 = var32.getKey();
                                       long[] var34 = (long[])var32.getValue();
                                       long var35 = var34[0];
                                       long var37 = y(var3, var33);
                                       long var39 = y(var4, var33);
                                       long var41 = Math.min(var35, var37);
                                       long var43 = Math.min(var39, var35 - var41);
                                       long var45 = var35 - var41 - var43;
                                       mg var47 = u(var35, var41, var43);
                                       ir var48 = new ir<>(
                                          var33,
                                          z(var35),
                                          z(var34[1]),
                                          z(var37),
                                          z(var39),
                                          z(y(var5, var33)),
                                          z(var43),
                                          z(var45),
                                          z(var50.getOrDefault(var33, Long.parseUnsignedLong("da0arn4n9jb5n", 32) ^ -3098094217745290057L)),
                                          var47
                                       );
                                       var52.put(var33, var48);
                                       var53 += var35;
                                       var21 += var34[1];
                                       var55 += var43;
                                       var25 += var45;

                                       var66 = switch (var47) {
                                          case a -> {
                                             var66 = -285557925;
                                             yield iT.S(var66, -554206742);
                                          }
                                          case b -> {
                                             var66 = 1450468056;
                                             yield iT.T(var66, -1647577871);
                                          }
                                          case c -> {
                                             var66 = 910951890;
                                             yield iT.U(var66, -1045795360);
                                          }
                                          case d -> {
                                             var66 = -92170087;
                                             yield iT.V(var66, -513821370);
                                          }
                                          case e -> -1612371537 - 1150283105;
                                          default -> {
                                             var66 = -809589996;
                                             yield iT.W(var66, -400768693);
                                          }
                                       };

                                       while (true) {
                                          switch (var66) {
                                             case 1532312649:
                                                var28++;
                                                var66 = -1612371537 - (1150283105);
                                                break;
                                             case 1532312650:
                                                var29++;
                                                var66 = -1612371537 - (1150283105);
                                                break;
                                             case 1532312651:
                                                var30++;
                                                var66 = -809589996;
                                                var66 = iT.Y(var66, 420057900);
                                                break;
                                             case 1532312652:
                                             default:
                                                var27++;
                                                var66 = -809589996;
                                                var66 = iT.X(var66, -1029061048);
                                                break;
                                             case 1532312653:
                                                GrimCombatCoordinator.finishEmergencyMainhandBridgeClick(
                                                   Long.parseUnsignedLong("7oce20oi3add1", 32) ^ 8949147266194945441L, (boolean)(0)
                                                );
                                                return null;
                                             case 1532312654:
                                                if (var47 != mg.e) {
                                                   var66 = (
                                                         119249293 - 135645490 ^ -340535748
                                                      )
                                                      + (283230272)
                                                      + (901608873);
                                                } else {
                                                   var66 = (-1654658546 ^ -852432556 ^ 29071963)
                                                      + (528738733)
                                                      + -369313375;
                                                }
                                                break;
                                             case 1532312655:
                                                var66 = 372890150;
                                                var66 = iT.aa(var66, 157255671);
                                                continue label164;
                                             case 1532312656:
                                                var51.add(var48);
                                                var66 = -1654658546;
                                                var66 = iT.Z(var66, -1396551077);
                                          }
                                       }
                                    case 636821617:
                                    default:
                                       if (var31.hasNext()) {
                                          var66 = 276904957;
                                          var66 = iT.R(var66, -1668258758);
                                       } else {
                                          var66 = Math.max(
                                                644964276 * 486722079 + (-344327625),
                                                292708595
                                             )
                                             ^ 165001585;
                                       }
                                       continue;
                                    case 636821618:
                                       if (var7 != null) {
                                          var66 = -1821146736 / 12 - -788583847;
                                       } else {
                                          var66 = -729012778;
                                          var66 = iT.ab(var66, -715242465);
                                       }
                                       continue;
                                    case 636821619:
                                       var110 = var7;
                                       var66 = (1360660868)
                                             * -1475303709
                                             / (11)
                                             / (9)
                                          - (2036485402);
                                 }

                                 while (true) {
                                    switch (var66) {
                                       case -2035721457:
                                       default:
                                          Comparator var56 = var110;
                                          var51.sort(
                                             (var1x, var2x) -> {
                                                int var3x = Integer.compare(v(var1x.j()), v(var2x.j()));
                                                if (var3x == 0) {
                                                   var3x = Boolean.compare(
                                                      (boolean)(var1x.i() == 0 ? 1 : 0),
                                                      (boolean)(var2x.i() == 0 ? 1 : 0)
                                                   );
                                                }

                                                if (var3x == 0) {
                                                   var3x = Integer.compare(var2x.b(), var1x.b());
                                                }

                                                return var3x != 0 ? var3x : var56.compare(var1x.a(), var2x.a());
                                             }
                                          );
                                          var13.sort((var1x, var2x) -> {
                                             int var3x = Integer.compare(v(var1x.f()), v(var2x.f()));
                                             if (var3x == 0) {
                                                var3x = Integer.compare(var2x.e(), var1x.e());
                                             }

                                             if (var3x == 0) {
                                                var3x = Integer.compare(var2x.b(), var1x.b());
                                             }

                                             return var3x != 0 ? var3x : var56.compare(var1x.a(), var2x.a());
                                          });
                                          Q var57 = new Q(var52.size(), var53, var21, var27, var28, var29, var30, var55, var25);
                                          return new kM<>(
                                             List.copyOf(var51),
                                             Collections.unmodifiableMap(var52),
                                             List.copyOf(var13),
                                             Collections.unmodifiableNavigableMap(var11),
                                             var57,
                                             var6
                                          );
                                       case -2035721456:
                                          ey.l(
                                             15,
                                             256,
                                             2,
                                             -6
                                          );
                                          var66 = 1545715138;
                                          var66 = iT.x(var66, 744656100);
                                    }
                                 }
                              }
                        }
                     }
                  }
            }
         }
      }

      dq.j(0, 0, 16);
      return null;
   }

   public List<ir<K>> c() {
      return this.e;
   }

   public ir<K> d(K var1) {
      int var2 = -1964910084;
      var2 = iT.af(var2, -312967507);

      ir var10000;
      label20:
      while (true) {
         switch (var2) {
            case -1603907422:
            default:
               if (var1 == null) {
                  var2 = 1716204632;
                  var2 = iT.ae(var2, -883129667);
               } else {
                  var2 = 1007278302
                     - -302284337
                     - (-1453988897)
                     + -72491661;
               }
               break;
            case -1603907420:
               uJ.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("2ulu6dpk6a3rp", 32) ^ 8030980738031882105L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("232c7q5kbqhh7", 32) ^ 7038431126125102631L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("939jfs27itdvo", 32) ^ 3338979184007362552L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2rhuuk7oafq3c", 32) ^ 7917854407002679404L)
               );
            case -1603907421:
               var10000 = this.f.get(var1);
               var2 = (
                     ((1186894825) - -706715220) * -2076736675 + -384305738
                        ^ 1126737020
                  )
                  - -1605083147;
               break label20;
            case -1603907419:
               var10000 = null;
               var2 = (
                     (1186894825 - -706715220) * -2076736675 + (-384305738)
                        ^ 1126737020
                  )
                  - -1605083147;
               break label20;
         }
      }

      switch (var2) {
         case -13342547:
            throw null;
         case -13342546:
         default:
            return var10000;
      }
   }

   public List<rG<K>> e() {
      return this.g;
   }

   public NavigableMap<Integer, ch> f() {
      return this.h;
   }

   public ch g(int var1) {
      return this.h.get(var1);
   }

   public Q h() {
      return this.i;
   }

   public int i() {
      return this.j;
   }

   public boolean j() {
      return this.f.isEmpty();
   }

   public static Comparator<Integer> k() {
      return Comparator.naturalOrder();
   }

   public static Comparator<Integer> l(int var0) {
      int var1 = Math.max(
            Math.max((1537472914) * (269623439), -1331891765) / 16,
            120006626
         )
         + -873231518;

      while (true) {
         switch (var1) {
            case -753224893:
               return Comparator.<Integer>comparingLong(var1x -> Math.abs((long)var1x.intValue() - var0)).thenComparing(Comparator.naturalOrder());
            case -753224892:
            default:
               if (var0 == -2147483648) {
                  var1 = -1869042566;
                  var1 = iT.aN(var1, 1773208765);
               } else {
                  var1 = -1021484271;
                  var1 = iT.aM(var1, 1786548295);
               }
               break;
            case -753224891:
               return k();
            case -753224890:
               kx.a();
               var1 = Math.max(
                     Math.max(-1531351541 - 635470560, 864834365) / 3,
                     -768785906
                  )
                  ^ -1587428769;
         }
      }
   }

   public static Comparator<Integer> m(int var0) {
      int var1 = (-1310593437 - (-1455388898) ^ -1043999289)
            / (16)
         ^ -860388803;

      while (true) {
         switch (var1) {
            case 807520532:
            default:
               if (var0 == (-2147483648)) {
                  var1 = Math.max(809624896, 234787066) * (920691601)
                     + (-309108589)
                     - -1133037875
                     - 1665464817;
               } else {
                  var1 = Math.max(1892090593 ^ 691381053, 737252406)
                        - (385212892)
                     ^ 1927088407;
               }
               break;
            case 807520534:
               uC.e(0, 11);
            case 807520533:
               return k();
            case 807520535:
               return Comparator.<Integer, Boolean>comparing(
                     var1x -> Boolean.valueOf((boolean)(var1x != var0 ? 1 : 0))
                  )
                  .thenComparing(Comparator.naturalOrder());
         }
      }
   }

   public static String n(long var0) {
      int var6 = -1275242135 + -1563411671 - 776585060
         ^ 974285131
         ^ 676796695;
      switch (var6) {
         case 986097009:
            jn.w(Long.parseUnsignedLong("bj27sl2gffdgt", 32) ^ -5077530778674940388L, Long.parseUnsignedLong("pijmiu8d5b5b", 32) ^ 921679467092552875L);
            bR.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("e2f911rl3co3n", 32) ^ -6828265112081112969L),
               Double.longBitsToDouble(Long.parseUnsignedLong("74ul3g6go9s11", 32) ^ -3631410372364931039L)
            );
         case 986097010:
         default:
            String var2 = Long.toString(var0);
            if (var0 < (Long.parseUnsignedLong("cdjhmdm8trlq", 32) ^ 447670228404334266L)) {
               var6 = 1273515962;
               var6 = iT.bh(var6, -344913989);
            } else {
               var6 = -2082106004;
               var6 = iT.bg(var6, -106220581);
            }

            label62: {
               int var10000;
               switch (var6) {
                  case 1877610139:
                     var10000 = 0;
                     var6 = -1212887395;
                     var6 = iT.bj(var6, -1237443852);
                     break;
                  case 1877610140:
                     break label62;
                  case 1877610141:
                  default:
                     var10000 = 1;
                     var6 = -1212887395;
                     var6 = iT.bi(var6, -1390832060);
               }

               label58:
               switch (var6) {
                  case -176478257:
                  default:
                     int var3 = var10000;
                     if (var2.length() - var3 <= 3) {
                        var6 = (
                                 ((-544419669) - 278264606) * -1073289495
                                    - -989211062
                              )
                              * -813861703
                           ^ 1850491547;
                     } else {
                        var6 = 2040644913;
                        var6 = iT.bk(var6, -1419209362);
                     }

                     switch (var6) {
                        case 1484984935:
                           StringBuilder var4 = new StringBuilder(var2.length() + 6);
                           var4.append(var2, 0, var3);
                           int var5 = var3;
                           var6 = 1067081188;
                           var6 = iT.bl(var6, -1964320027);

                           while (true) {
                              switch (var6) {
                                 case 1890107987:
                                    return var4.toString();
                                 case 1890107988:
                                    var4.append(var2.charAt(var5));
                                    var5++;
                                    var6 = ((1067081188) - (-1913824783)) * 128401215
                                       - (-1969322993)
                                       - (-1966440600);
                                    break;
                                 case 1890107989:
                                    iu.a();
                                    ct.f(0, 10381, 1);
                                    var6 = Math.max(1927404741, 1459478771)
                                       + (-1803022521)
                                       - (1876562975)
                                       - -958450555;
                                    break;
                                 case 1890107990:
                                 default:
                                    if (var5 < var2.length()) {
                                       var6 = 1031575574;
                                       var6 = iT.bn(var6, 348067985);
                                    } else {
                                       var6 = -954670666;
                                       var6 = iT.bm(var6, 788044575);
                                    }
                                    break;
                                 case 1890107991:
                                    if ((var2.length() - var5) % (3) == 0) {
                                       var6 = 1438207013;
                                       var6 = iT.br(var6, 1528657833);
                                    } else {
                                       var6 = 1365687818;
                                       var6 = iT.bq(var6, 980087198);
                                    }
                                    break;
                                 case 1890107992:
                                    if (var5 > var3) {
                                       var6 = -297235002;
                                       var6 = iT.bp(var6, 907559908);
                                    } else {
                                       var6 = 1365687818;
                                       var6 = iT.bo(var6, -1955425509);
                                    }
                                    break;
                                 case 1890107993:
                                    var4.append((char)(46));
                                    var6 = 1365687818;
                                    var6 = iT.bs(var6, -2136229257);
                              }
                           }
                        case 1484984936:
                        default:
                           return var2;
                        case 1484984937:
                           break label58;
                     }
                  case -176478256:
                     throw null;
               }
            }

            py.E(
               Double.longBitsToDouble(Long.parseUnsignedLong("cpvjihlqkj4rn", 32) ^ 8290689915919373175L),
               Double.longBitsToDouble(Long.parseUnsignedLong("176kbake6qpqo", 32) ^ 1412594630799484760L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9rvmasuliiq33", 32) ^ -2450298050885097373L),
               -1,
               -1,
               8
            );
            return "1";
      }
   }

   public static String o(long var0, int var2) {
      int var7 = 1038171508;
      var7 = iT.t(var7, 2119890639);

      while (true) {
         switch (var7) {
            case 1297978692:
               long var3 = var0 / var2;
               long var5 = var0 % var2;
               if (var5 == (Long.parseUnsignedLong("7hfpmfs3vjr04", 32) ^ 8700732924325653508L)) {
                  var7 = -1381899388;
                  var7 = iT.r(var7, -238687531);
               } else {
                  var7 = (-9855146 / (12) * -251561763 ^ 1167067465)
                        + (760205595)
                     ^ -227543997;
               }

               String var10000;
               switch (var7) {
                  case -1166657541:
                  default:
                     var10000 = n(var3) + "s";
                     var7 = -771505089
                           / 15
                           / (7)
                           * -1102311055
                        - -2014371604;
                     break;
                  case -1166657540:
                     return iu.s(Long.parseUnsignedLong("bif5evg6dul1p", 32) ^ 5099008280519289804L);
                  case -1166657539:
                     var10000 = n(var3) + "s+" + var5;
                     var7 = -771505089;
                     var7 = iT.s(var7, -933391245);
               }

               while (true) {
                  switch (var7) {
                     case 1609871856:
                        iB.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("7vbgd94klmde8", 32) ^ 4588619678214731208L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bhkors6jsng2j", 32) ^ 514285438447108179L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2eit296eacphv", 32) ^ 2831535227776951871L),
                           0
                        );
                        cB.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("5o2ksq39ns3ho", 32) ^ -2019129062206861768L),
                           13,
                           Double.longBitsToDouble(Long.parseUnsignedLong("2nnv8n93h4qtv", 32) ^ 7773187368618716095L)
                        );
                        var7 = 1557191751;
                        var7 = iT.o(var7, 2052422315);
                        break;
                     case 1609871857:
                     default:
                        return var10000;
                  }
               }
            case 1297978693:
               return "";
            case 1297978694:
            default:
               if (var2 > (1)) {
                  var7 = -1507703162;
                  var7 = iT.q(var7, 425817818);
               } else {
                  var7 = -610000607;
                  var7 = iT.p(var7, 114850240);
               }
               break;
            case 1297978695:
               if (var0 < var2) {
                  var7 = (
                        Math.max(Math.max(-610000607, -765352567), 629425444)
                           ^ -180557809
                     )
                     - -2091182106;
               } else {
                  var7 = (
                           ((-1952627636) - (2055192661)) * (-731450853)
                              + 169324601
                        )
                        * (-347613595)
                     + 1068701862;
               }
               break;
            case 1297978696:
               mC.h(2);
               var7 = -736241441;
               var7 = iT.n(var7, 1355956320);
         }
      }
   }

   public static String p(long var0, long var2) {
      int var6 = Math.max(1807413167, -352161783) - 1919012785;

      while (true) {
         long var10000;
         switch (var6) {
            case -111599625:
               var10000 = BigInteger.valueOf(var0)
                  .multiply(BigInteger.valueOf(Long.parseUnsignedLong("1sb8i9n3ehr8c", 32) ^ 2174414320348753256L))
                  .divide(BigInteger.valueOf(var2))
                  .longValue();
               var6 = 996322709;
               var6 = iT.aL(var6, -175593056);
               break;
            case -111599624:
               if (var0 <= (Long.parseUnsignedLong("c1759gm5q4s0t", 32) ^ -4477977081090459725L)) {
                  var6 = (63607016 ^ -878294108 ^ -1640298876)
                     + (-235022559)
                     + (-1325176044);
               } else {
                  var6 = 120811211
                        / 4
                        * (-695749747)
                        / 10
                        * 1260257355
                     + (2060296959);
               }
               continue;
            case -111599623:
               hU.a(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8mj406q3um0dc", 32) ^ -3813000537802341972L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ckd91a900ug3p", 32) ^ -8487841285564055431L)
               );
               var6 = -1293556855 * 685562637 + 1602701680;
               continue;
            case -111599622:
               if (var0 >= var2) {
                  var6 = 610198789;
                  var6 = iT.aK(var6, -529141264);
               } else {
                  var6 = -989174232;
                  var6 = iT.aJ(var6, -544849029);
               }
               continue;
            case -111599621:
               if (var0 <= (Long.parseUnsignedLong("5dt77bgbjmbpg", 32) ^ 6265887364291964720L)) {
                  var6 = -1990802612 ^ -538101335 ^ -1344084711;
               } else {
                  var6 = Math.max(
                           -72330232 * -1932972961 - -908372269, -2106527119
                        )
                        * (534109799)
                     + (-288460011);
               }
               continue;
            case -111599620:
               return "0%";
            case -111599619:
               var10000 = var0 * (Long.parseUnsignedLong("3ub22uovqqg27", 32) ^ 4552086948762435619L) / var2;
               var6 = (996322709) * (-460592479) ^ 1455976591;
               break;
            case -111599618:
            default:
               if (var2 > (Long.parseUnsignedLong("2ioqmv9rtordr", 32) ^ 2982323012002147771L)) {
                  var6 = Math.max(
                        (533561471) * 753896345 / (8), 41779900
                     )
                     + -315349026;
               } else {
                  var6 = (610198789 * 1799433295 - (193626692)) / (8)
                     + (2008612748)
                     + -1974198358;
               }
               continue;
            case -111599617:
               return "100%";
         }

         switch (var6) {
            case 694692922:
            default:
               long var4 = var10000;
               return Math.min(Long.parseUnsignedLong("9g93hq28hfada", 32) ^ -7483731540181538359L, var4) + "%";
            case 694692923:
               hI.l(-4);
               return hF.a();
         }
      }
   }

   public static String q(long var0) {
      int var9 = -1169653584;
      var9 = iT.aD(var9, -1146527002);

      while (true) {
         switch (var9) {
            case -2098330845:
               return Long.toString(var0);
            case -2098330844:
               nv.a(
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1093664768),
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(0)
               );
               return "true";
            case -2098330843:
               long var2 = Long.parseUnsignedLong("6ld0hek87682o", 32) ^ 7688789658313106352L;
               int var4 = 0;
               var9 = 1788103050;
               var9 = iT.ay(var9, -263001735);

               while (true) {
                  switch (var9) {
                     case -1332720534:
                        long var5 = var0 / var2;
                        if (var5 >= (Long.parseUnsignedLong("b768nmcv4d9u5", 32) ^ -5505343010872318001L)) {
                           var9 = Math.max(1034801565, -370565371) - 964098784;
                        } else {
                           var9 = -561867875;
                           var9 = iT.aA(var9, 1896502906);
                        }

                        long var7;
                        switch (var9) {
                           case 70702779:
                              dz.h(Double.longBitsToDouble(Long.parseUnsignedLong("1qideqv1nvv3f", 32) ^ 2502223309702167663L), -1.0, 1);
                              jn.f(2, 11);
                              return kl.d(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8c1drh7avajqm", 32) ^ -8789412897069117610L),
                                 -1,
                                 2
                              );
                           case 70702780:
                              var7 = var0
                                 / (var2 / (Long.parseUnsignedLong("4bpng8e6uhn7u", 32) ^ 5036977406194801908L))
                                 % (Long.parseUnsignedLong("eo9keg195i5a8", 32) ^ -1430299149855025854L);
                              if (var7 == (Long.parseUnsignedLong("9e26jb8gmbmla", 32) ^ -7563563190107907414L)) {
                                 var9 = -646599316;
                                 var9 = iT.aB(var9, 2031386402);
                              } else {
                                 var9 = Math.max(-38484830, 1402276639) + (-218034787);
                              }
                              break;
                           case 70702781:
                           default:
                              return var5 + k[var4];
                        }

                        String var28;
                        label77:
                        while (true) {
                           switch (var9) {
                              case 1184241850:
                                 aX.k(
                                    Float.intBitsToFloat(1065353216),
                                    Float.intBitsToFloat(1073741824),
                                    Float.intBitsToFloat(1065353216)
                                 );
                                 var9 = -65197427 - 1032875389 ^ -746694792;
                                 break;
                              case 1184241851:
                              default:
                                 var28 = var5 + k[var4];
                                 var9 = -1639426000 / (16) - (-956886498);
                                 break label77;
                              case 1184241852:
                                 var28 = var5 + "," + var7 + k[var4];
                                 var9 = -1639426000;
                                 var9 = iT.aC(var9, -1184399106);
                                 break label77;
                           }
                        }

                        switch (var9) {
                           case 854422372:
                              jI.o(
                                 2,
                                 2,
                                 -1,
                                 2,
                                 4,
                                 0
                              );
                              return "1";
                           case 854422373:
                           default:
                              return var28;
                        }
                     case -1332720533:
                        throw null;
                     case -1332720532:
                     default:
                        if (var4 < k.length - 1) {
                           var9 = 243058490 - -940306126 ^ -166135194;
                        } else {
                           var9 = (-386715820 * (-1901063919) ^ 441317297)
                              - 699859643;
                        }
                        break;
                     case -1332720531:
                        var2 *= Long.parseUnsignedLong("1lif5lsmqek5r", 32) ^ 1930326455852946259L;
                        var4++;
                        var9 = 1788103050;
                        var9 = iT.az(var9, 299253712);
                        break;
                     case -1332720530:
                        if (var0 / var2 >= 1000L) {
                           var9 = (1753782710) - -221933066
                              ^ -1415474615
                              ^ 1861409252;
                        } else {
                           var9 = ((-386715820) * (-1901063919) ^ 441317297)
                              - (699859643);
                        }
                  }
               }
            case -2098330842:
               if (var0 < (Long.parseUnsignedLong("d4fqi19fod8m1", 32) ^ -3296826197706104535L)) {
                  var9 = 649622668;
                  var9 = iT.ax(var9, 1660944777);
               } else {
                  var9 = -2143918232;
                  var9 = iT.aw(var9, -795950369);
               }
               break;
            case -2098330841:
            default:
               if (var0 < (Long.parseUnsignedLong("bjug7m9rq346o", 32) ^ -5045711969422569256L)) {
                  var9 = (
                           Math.max(Math.max(1875712308, -1504766691), -2073635602)
                              - -1089796926
                        )
                        / (5)
                     + (-1832439228);
               } else {
                  var9 = -134382346;
                  var9 = iT.as(var9, 1124137213);
               }
               break;
            case -2098330840:
               StringBuilder var10000 = new StringBuilder().append("-");
               if (var0 == (Long.parseUnsignedLong("8jd31loc9ifgt", 32) ^ 699291242514169373L)) {
                  var9 = Math.max(((-695919372) + (-1137721503)) / 16, -1732603876)
                     - -2140396704
                     + 189601000;
               } else {
                  var9 = -1867855377;
                  var9 = iT.at(var9, 24295044);
               }

               long var10001;
               switch (var9) {
                  case -2079572147:
                     var10001 = -var0;
                     var9 = -1065436562;
                     var9 = iT.av(var9, 1683323726);
                     break;
                  case -2079572146:
                  default:
                     var10001 = Long.parseUnsignedLong("ov1okulsbjen", 32) ^ 8323715718494958120L;
                     var9 = -1065436562;
                     var9 = iT.au(var9, 1141350814);
                     break;
                  case -2079572145:
                     throw null;
               }

               switch (var9) {
                  case -949174793:
                     throw null;
                  case -949174792:
                  default:
                     return var10000.append(q(var10001)).toString();
               }
         }
      }
   }

   private static <K> long[] r(
      Map<K, Long> var0, Map<K, long[]> var1, Map<K, Integer> var2, Map<K, Integer> var3, long var4, boolean var6, boolean var7, List<rG<K>> var8
   ) {
      int var20 = Math.max(
            Math.max(((-634295212) - -567027091) * -378652653, -472970513),
            1693107223
         )
         - -1114316267;
      int var9;
      switch (var20) {
         case -1487543806:
         default:
            var9 = var0.size();
            if (var9 != 0) {
               var20 = 775750588;
               var20 = iT.aV(var20, 1431285222);
            } else {
               var20 = 824580892;
               var20 = iT.aU(var20, -1958777627);
            }
            break;
         case -1487543805:
            return new long[0];
      }

      while (true) {
         switch (var20) {
            case -440395230:
               return s(var0, var1, var2, var3, var4, var7, var8);
            case -440395229:
               throw null;
            case -440395228:
               ArrayList var10 = new ArrayList(var9);
               long[] var11 = new long[var9];
               long[] var12 = new long[var9 * (4)];
               int var13 = 0;
               Iterator var14 = var0.entrySet().iterator();
               var20 = -893940708;
               var20 = iT.aX(var20, -8027441);

               while (true) {
                  switch (var20) {
                     case 2057289290:
                        dt.b();
                        var20 = -978244929 * -968038925 ^ -1977356961;
                        break;
                     case 2057289291:
                        Entry var22 = (Entry)var14.next();
                        var10.add(var22.getKey());
                        var11[var13] = (Long)var22.getValue();
                        long[] var23 = var1.computeIfAbsent(var22.getKey(), var2x -> w(var2x, var2, var3));
                        int var24 = var13 * (4);
                        var12[var24] = var23[0];
                        var12[var24 + 1] = var23[1];
                        var12[var24 + 2] = var23[2];
                        var12[var24 + (3)] = var23[3];
                        var13++;
                        var20 = (-893940708 - (753492686)) * (63842539)
                           - -1093116851;
                        break;
                     case 2057289292:
                        long[] var21 = new long[6];
                        if (var7) {
                           var20 = Math.max(
                                 -1508817101 / 11
                                    - (-1610402779)
                                    - (506196008),
                                 2025604964
                              )
                              ^ -1014198562;
                        } else {
                           var20 = -636293924;
                           var20 = iT.ba(var20, -1573097881);
                        }

                        long[] var10000;
                        label89:
                        while (true) {
                           switch (var20) {
                              case -1154430535:
                                 var10000 = null;
                                 var20 = ((-752733275) * -2104454403 ^ -433633303) - (1032247211);
                                 break label89;
                              case -1154430534:
                              default:
                                 var10000 = new long[var9 * (5)];
                                 var20 = (-752733275 * -2104454403 ^ -433633303)
                                    - (1032247211);
                                 break label89;
                              case -1154430533:
                                 nA.a();
                                 var20 = 316768912;
                                 var20 = iT.aT(var20, 1476160995);
                           }
                        }

                        while (true) {
                           switch (var20) {
                              case -1448113076:
                                 fI.a();
                                 nV.e(
                                    (boolean)((int)1920733234L ^ true),
                                    (boolean)(0),
                                    (boolean)((int)-1231051053L ^ true),
                                    (boolean)(0),
                                    (boolean)(0),
                                    (boolean)(1)
                                 );
                                 var20 = Math.max(Math.max(-1859365935, 994632760), -1703449388)
                                    ^ 346416679;
                                 break;
                              case -1448113075:
                              default:
                                 long[] var15 = var10000;
                                 if (!eH.h(var11, var12, var4, var6, var21, var7, var15)) {
                                    var20 = 1657624319;
                                    var20 = iT.bb(var20, -270159295);
                                 } else {
                                    var20 = Math.max(
                                             -842833195 / 12 + (-2123288898),
                                             650552472
                                          )
                                          - (-182123645)
                                       ^ -1827165472;
                                 }

                                 switch (var20) {
                                    case 453761432:
                                       int var16 = 0;
                                       var20 = Math.max(-1490133075, 1794174222) + 910036406;

                                       label80:
                                       while (true) {
                                          switch (var20) {
                                             case -1590756670:
                                                ThudamBridge.pose(0);
                                                lo.C(16);
                                                return new long[0];
                                             case -1590756669:
                                                return var21;
                                             case -1590756668:
                                             default:
                                                if (var16 < var9) {
                                                   var20 = (
                                                            Math.max(-282076713, -1412344022)
                                                               - (1987606531)
                                                         )
                                                         / 6
                                                      + -1928304009;
                                                } else {
                                                   var20 = 1899839033;
                                                   var20 = iT.bc(var20, 828173820);
                                                }
                                                continue;
                                             case -1590756667:
                                                long[] var17 = (long[])var1.get(var10.get(var16));
                                                int var18 = var16 * (4);
                                                var17[0] = var12[var18];
                                                var17[2] = var12[var18 + 2];
                                                var17[3] = var12[var18 + (3)];
                                                if (var7) {
                                                   var20 = -1502235233;
                                                   var20 = iT.bd(var20, 314239044);
                                                } else {
                                                   var20 = ((-968604499) * -1213589377 ^ 20179751)
                                                         * (-1882488909)
                                                         / 6
                                                      + -1698602926;
                                                }
                                          }

                                          while (true) {
                                             switch (var20) {
                                                case -1970206101:
                                                   throw null;
                                                case -1970206100:
                                                   var16++;
                                                   var20 = Math.max(-1490133075, 1794174222)
                                                      + 910036406;
                                                   continue label80;
                                                case -1970206099:
                                                default:
                                                   int var19 = var16 * (5);
                                                   var8.add(
                                                      new rG<>(
                                                         var10.get(var16),
                                                         (int)var15[var19],
                                                         (int)var15[var19 + 1],
                                                         (int)var15[var19 + (2)],
                                                         (int)var15[var19 + (3)],
                                                         t((int)var15[var19 + (4)])
                                                      )
                                                   );
                                                   var20 = -968604499;
                                                   var20 = iT.be(var20, 481090553);
                                             }
                                          }
                                       }
                                    case 453761433:
                                       as.K(
                                          (boolean)((int)1481796088L ^ true),
                                          (boolean)((int)-1598074443L ^ true),
                                          (boolean)((int)23635937L ^ true),
                                          (boolean)(0)
                                       );
                                    case 453761431:
                                    default:
                                       return s(var0, var1, var2, var3, var4, var7, var8);
                                 }
                           }
                        }
                     case 2057289293:
                     default:
                        if (var14.hasNext()) {
                           var20 = 652050389;
                           var20 = iT.aZ(var20, 240934565);
                        } else {
                           var20 = -868230804;
                           var20 = iT.aY(var20, 1191433583);
                        }
                  }
               }
            case -440395227:
            default:
               if (var9 > (4096)) {
                  var20 = 824580892 * (-1337419625) + 1749908638;
               } else {
                  var20 = 1961965430;
                  var20 = iT.aW(var20, -326880097);
               }
         }
      }
   }

   private static <K> long[] s(Map<K, Long> var0, Map<K, long[]> var1, Map<K, Integer> var2, Map<K, Integer> var3, long var4, boolean var6, List<rG<K>> var7) {
      int var27 = Math.max(1077625176, 851740913) - (1890669382);
      switch (var27) {
         case -813044206:
         default:
            long var8 = Long.parseUnsignedLong("289ao488o6dd9", 32) ^ 2604584862849643945L;
            long var10 = Long.parseUnsignedLong("93b8i4iefrrt0", 32) ^ -7949677818777047136L;
            long var12 = Long.parseUnsignedLong("9t7m7ad4rfhpv", 32) ^ -7016952008863660225L;
            long var14 = Long.parseUnsignedLong("bfmqrk0moca8e", 32) ^ -5198460601352443634L;
            Iterator var16 = var0.entrySet().iterator();
            var27 = Math.max(460299818 / (8) * -704853883, -494184732)
               + (1441270464);

            label35:
            while (true) {
               Entry var17;
               long var19;
               long var21;
               long var23;
               long var25;
               switch (var27) {
                  case 947085732:
                  default:
                     if (var16.hasNext()) {
                        var27 = Math.max(-1651693555, -1067906731) + 2014992464;
                     } else {
                        var27 = -1102566275;
                        var27 = iT.bf(var27, -1743877784);
                     }
                     continue;
                  case 947085733:
                     var17 = (Entry)var16.next();
                     long[] var18 = var1.computeIfAbsent(var17.getKey(), var2x -> w(var2x, var2, var3));
                     var19 = (Long)var17.getValue();
                     var21 = Math.min(var19, var18[2]);
                     var18[2] = var18[2] - var21;
                     var23 = Math.min(var19 - var21, var18[3]);
                     var18[3] = var18[3] - var23;
                     var25 = var19 - var21 - var23;
                     var18[0] = var18[0] + var19;
                     var8 += var19;
                     var10 += var21;
                     var12 += var23;
                     var14 += var25;
                     if (var6) {
                        var27 = -1734809873 / (6) + (-1473137470);
                     } else {
                        var27 = 301843433 * (-1636584735)
                           - (2062964362);
                     }
                     break;
                  case 947085734:
                     long[] var10000 = new long[5];
                     var10000[0] = var8;
                     var10000[1] = var4;
                     var10000[2] = var10;
                     var10000[3] = var12;
                     var10000[4] = var14;
                     return var10000;
                  case 947085735:
                     throw null;
               }

               while (true) {
                  switch (var27) {
                     case -1762272450:
                        hi.values();
                        fd.l(
                           (boolean)((int)393370369L ^ true),
                           (boolean)(0),
                           Long.parseUnsignedLong("32m99elj34uvr", 32) ^ 3555918964988214266L,
                           Long.parseUnsignedLong("d6n8pscu3krvc", 32) ^ -3216386095113932826L,
                           Long.parseUnsignedLong("6lq6891l29fng", 32) ^ 7703627375961226993L
                        );
                        return my.D(12, Long.parseUnsignedLong("1l5km9kifpt2u", 32) ^ 1915883949569930335L);
                     case -1762272449:
                        var27 = Math.max(
                              460299818 / 8 * (-704853883), -494184732
                           )
                           + (1441270464);
                        continue label35;
                     case -1762272448:
                     default:
                        var7.add(new rG<>(var17.getKey(), z(var19), z(var21), z(var23), z(var25), u(var19, var21, var23)));
                        var27 = 301843433 * (-1636584735)
                           - 2062964362;
                  }
               }
            }
         case -813044205:
            throw null;
      }
   }

   private static mg t(int var0) {
      int var2 = Math.max(
            (-1129190978) - 1059548200 ^ 760458450 ^ -1550064660,
            147986205
         )
         + 1489510906;

      while (true) {
         switch (var2) {
            case 1637497111:
            default:
               mg[] var1 = mg.values();
               if (var0 >= 0) {
                  var2 = -1960715928;
                  var2 = iT.aG(var2, -974319793);
               } else {
                  var2 = -1124034731;
                  var2 = iT.aF(var2, -2025357758);
               }

               while (true) {
                  mg var10000;
                  switch (var2) {
                     case 1205442538:
                        var10000 = mg.e;
                        var2 = 1830740896 / (12) * 1745059589 ^ -1915653681;
                        break;
                     case 1205442539:
                     default:
                        if (var0 < var1.length) {
                           var2 = Math.max(
                                 Math.max(
                                    1860620625 / 6,
                                    2021280583
                                 ),
                                 1661844195
                              )
                              - (815838043);
                        } else {
                           var2 = -1124034731;
                           var2 = iT.aH(var2, 446716572);
                        }
                        continue;
                     case 1205442540:
                        var10000 = var1[var0];
                        var2 = 1830740896;
                        var2 = iT.aI(var2, 1011004188);
                        break;
                     case 1205442541:
                        throw null;
                  }

                  switch (var2) {
                     case -2024944307:
                        ua.o(
                           Double.longBitsToDouble(Long.parseUnsignedLong("fm2d6ia6h7mkt", 32) ^ 4965683212515007133L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7hdtpibgg81fo", 32) ^ 8698625245780903416L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("87quib7oh6rpo", 32) ^ -4329135333048094920L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("14n912ttii6iu", 32) ^ 5909884995751189086L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dc9rj2e7neo6j", 32) ^ 7626691021823762643L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("97lsr2hh2smqk", 32) ^ -3202451773164987564L)
                        );
                     case -2024944306:
                     default:
                        return var10000;
                  }
               }
            case 1637497112:
               sZ.F(1);
               var2 = -506201519;
               var2 = iT.aE(var2, -382198200);
         }
      }
   }

   private static mg u(long var0, long var2, long var4) {
      int var6 = 1720794676;
      var6 = iT.aS(var6, -2111298901);

      while (true) {
         mg var10000;
         switch (var6) {
            case 1505156209:
               var10000 = mg.c;
               var6 = (-673098708) + (-75870237) + (1303814892) ^ -465649189;
               break;
            case 1505156210:
               ua.c(Long.parseUnsignedLong("aksqj9o9ugq57", 32) ^ 6164491870133524312L, Long.parseUnsignedLong("ir3vg9fu679i", 32) ^ 679057841757297970L);
               uL.j(-1, 2, Float.intBitsToFloat(-1090519040));
               return null;
            case 1505156211:
            default:
               if (var0 <= (Long.parseUnsignedLong("2guvjsc7j24lp", 32) ^ 2917193340190528185L)) {
                  var6 = -10032301 - -1612867231 + -97678717;
               } else {
                  var6 = (-751216820 / (5) - (2060352466))
                        * (1273522173)
                     ^ -250886245;
               }
               continue;
            case 1505156212:
               return mg.b;
            case 1505156213:
               return mg.e;
            case 1505156214:
               return mg.a;
            case 1505156215:
               if (var2 + var4 > (Long.parseUnsignedLong("7l14vgd578bp1", 32) ^ 8828356555791675169L)) {
                  var6 = 554121386;
                  var6 = iT.aQ(var6, 26511784);
               } else {
                  var6 = 1781339214;
                  var6 = iT.aP(var6, 1266274262);
               }
               continue;
            case 1505156216:
               var10000 = mg.d;
               var6 = -673098708;
               var6 = iT.aR(var6, 595064822);
               break;
            case 1505156217:
               if (var2 >= var0) {
                  var6 = Math.max(-2059581619, 643762464) + (861393750);
               } else {
                  var6 = Math.max(-1921167617, -994822050) ^ -1660754908;
               }
               continue;
            case 1505156218:
               if (var2 + var4 >= var0) {
                  var6 = Math.max(-346761582 / (16), 1899479287)
                        * (-1193196851)
                        / 2
                     + (1148764815);
               } else {
                  var6 = Math.max(-426308456 - -1890652168, 2144994297) * (446775827)
                     - -270434303
                     + -842342659;
               }
               continue;
         }

         while (true) {
            switch (var6) {
               case -986937569:
                  iC.p(
                     -2,
                     0,
                     10,
                     -1,
                     10,
                     10283
                  );
                  var6 = 1905977984;
                  var6 = iT.aO(var6, 1616700706);
                  break;
               case -986937568:
               default:
                  return var10000;
            }
         }
      }
   }

   private static int v(mg var0) {
      int var1 = Math.max(((-988783325) + (-1102406605)) * 1681062131, 832247647)
         ^ -234276931;

      while (true) {
         int var10000;
         switch (var1) {
            case -1013833505:
               var10000 = 3;
               var1 = -1424865020 + 1550368606 - (377241250);
               break;
            case -1013833504:
               bi.J(Float.intBitsToFloat(0), Float.intBitsToFloat(-1082130432));
               return 3;
            case -1013833503:
               var10000 = 4;
               var1 = 1167512597;
               var1 = iT.ar(var1, 776270711);
               break;
            case -1013833502:
            default:
               switch (var0) {
                  case a:
                     var1 = 2061771440;
                     var1 = iT.al(var1, 713220519);
                     continue;
                  case b:
                     var1 = Math.max(-1367791585 + (-1374513669), -209617868)
                        - -1728471756;
                     continue;
                  case c:
                     var1 = -1512140103;
                     var1 = iT.am(var1, -825787686);
                     continue;
                  case d:
                     var1 = 1117521913 * 622140217
                        ^ 1545797536
                        ^ -1952249908
                        ^ -99495426;
                     continue;
                  case e:
                     var1 = -78696987;
                     var1 = iT.an(var1, 1446875164);
                     continue;
                  default:
                     var1 = -353960163;
                     var1 = iT.ao(var1, 66041218);
                     continue;
               }
            case -1013833501:
               var10000 = 0;
               var1 = -1424865020 + 1550368606 - (377241250);
               break;
            case -1013833500:
               var10000 = 1;
               var1 = 1167512597;
               var1 = iT.ap(var1, 896025491);
               break;
            case -1013833499:
               throw new MatchException(null, null);
            case -1013833498:
               var10000 = 2;
               var1 = 1167512597;
               var1 = iT.aq(var1, -2008070080);
         }

         switch (var1) {
            case -251737665:
               mu.f(Long.parseUnsignedLong("d369ab55vcd38", 32) ^ -3343594685331000215L, Long.parseUnsignedLong("f6ftu0ejctqnd", 32) ^ -918806876067534131L);
               GrimExperimentalContract.predictedIdAirborne();
            case -251737664:
            default:
               return var10000;
         }
      }
   }

   private static <K> long[] w(K var0, Map<K, Integer> var1, Map<K, Integer> var2) {
      long[] var10000 = new long[4];
      var10000[0] = Long.parseUnsignedLong("pifim26hhsre", 32) ^ 921534438869365614L;
      var10000[1] = Long.parseUnsignedLong("dqc0u7fpmugqv", 32) ^ -2508471749609307297L;
      var10000[2] = y(var1, var0);
      var10000[3] = y(var2, var0);
      return var10000;
   }

   private static <K> TreeMap<Integer, Map<K, Long>> x(Map<Integer, Map<K, Integer>> var0) {
      int var7 = 1704767021;
      var7 = iT.m(var7, 1169069386);
      switch (var7) {
         case 965890034:
            iD.d(
               -1,
               Double.longBitsToDouble(Long.parseUnsignedLong("9ag668r72l39s", 32) ^ -7691930156139901636L),
               127,
               2
            );
            return null;
         case 965890035:
         default:
            TreeMap var1 = new TreeMap();
            if (var0 == null) {
               var7 = -69601529;
               var7 = iT.a(var7, -936668916);
            } else {
               var7 = ((-2131574332) + 497851421 ^ -1457807677) - (-1931558301);
            }

            switch (var7) {
               case -1431961409:
                  Iterator var2 = var0.entrySet().iterator();
                  var7 = -908507136;
                  var7 = iT.b(var7, 572656162);

                  label110:
                  while (true) {
                     switch (var7) {
                        case -2003721335:
                           Entry var3 = (Entry)var2.next();
                           if (var3.getKey() != null) {
                              var7 = 946440848;
                              var7 = iT.d(var7, -1082538062);

                              while (true) {
                                 switch (var7) {
                                    case 1088361824:
                                       Map var4 = null;
                                       Iterator var5 = ((Map)var3.getValue()).entrySet().iterator();
                                       var7 = -1857881324 + 437869678 + (1448887204);

                                       label104:
                                       while (true) {
                                          Entry var6;
                                          switch (var7) {
                                             case 28875557:
                                                var7 = -908507136;
                                                var7 = iT.l(var7, 699273145);
                                                continue label110;
                                             case 28875558:
                                             default:
                                                if (var5.hasNext()) {
                                                   var7 = 740096568;
                                                   var7 = iT.g(var7, -1280186407);
                                                } else {
                                                   var7 = (1115621359)
                                                      + (-1544006338)
                                                      + 522325616
                                                      + 541006292
                                                      + (-606071372);
                                                }
                                                continue;
                                             case 28875559:
                                                throw null;
                                             case 28875560:
                                                var6 = (Entry)var5.next();
                                                if (var6.getKey() == null) {
                                                   var7 = -1857881324 + 437869678 + (1448887204);
                                                   continue;
                                                }

                                                var7 = 1496149035;
                                                var7 = iT.h(var7, 1714001071);
                                          }

                                          while (true) {
                                             switch (var7) {
                                                case -2113040983:
                                                   if ((Integer)var6.getValue() <= 0) {
                                                      var7 = 614665136;
                                                      var7 = iT.j(var7, 1454198465);
                                                   } else {
                                                      var7 = (
                                                            432905213 + 1757855962 - 504242059
                                                               ^ 1605137036
                                                         )
                                                         - -1189297646;
                                                   }
                                                   break;
                                                case -2113040982:
                                                   var4 = var1.computeIfAbsent((Integer)var3.getKey(), var0x -> new LinkedHashMap());
                                                   var7 = ((-1355887562) - (1109473038) ^ -1000384979)
                                                         / 5
                                                      + -1822202197;
                                                   break;
                                                case -2113040981:
                                                   return null;
                                                case -2113040980:
                                                   var4.merge(var6.getKey(), (long)((Integer)var6.getValue()).intValue(), Long::sum);
                                                   var7 = -1857881324;
                                                   var7 = iT.k(var7, -312474725);
                                                   continue label104;
                                                case -2113040979:
                                                default:
                                                   if (var6.getValue() == null) {
                                                      var7 = -1857881324;
                                                      var7 = iT.i(var7, 1713707664);
                                                      continue label104;
                                                   }

                                                   var7 = 1210531523 * 335981589
                                                      + (-1003759789)
                                                      + (-1075016617);
                                                   break;
                                                case -2113040978:
                                                   if (var4 == null) {
                                                      var7 = (-954767559 ^ -605194313 ^ -985998567)
                                                            * (993980569)
                                                         + -2090577813;
                                                   } else {
                                                      var7 = (-1355887562 - 1109473038 ^ -1000384979)
                                                            / (5)
                                                         + (-1822202197);
                                                   }
                                                   break;
                                                case -2113040977:
                                                   var7 = (-1857881324) + (437869678) + 1448887204;
                                                   continue label104;
                                             }
                                          }
                                       }
                                    case 1088361825:
                                       var7 = (-908507136) * 1924219679 - -1902766988;
                                       continue label110;
                                    case 1088361826:
                                    default:
                                       if (var3.getValue() == null) {
                                          var7 = -653861705;
                                          var7 = iT.f(var7, 940398317);
                                       } else {
                                          var7 = 1220820815;
                                          var7 = iT.e(var7, 1034808606);
                                       }
                                       break;
                                    case 1088361827:
                                       throw null;
                                 }
                              }
                           }

                           var7 = -908507136 * (1924219679) - (-1902766988);
                           break;
                        case -2003721334:
                           return null;
                        case -2003721333:
                           return var1;
                        case -2003721332:
                        default:
                           if (var2.hasNext()) {
                              var7 = Math.max(
                                    757222009 + -1723355350,
                                    -1480885962
                                 )
                                 - (633127714)
                                 - 404460280;
                           } else {
                              var7 = -741028080;
                              var7 = iT.c(var7, -906808549);
                           }
                     }
                  }
               case -1431961408:
               default:
                  return var1;
               case -1431961407:
                  return null;
            }
      }
   }

   private static <K> long y(Map<K, Integer> var0, K var1) {
      int var3 = -489445342;
      var3 = iT.ak(var3, 588320825);

      while (true) {
         switch (var3) {
            case 194328234:
               return Long.parseUnsignedLong("dvbo8oj9eifrq", 32) ^ -2328632840882143365L;
            case 194328235:
            default:
               if (var0 == null) {
                  var3 = 1258810895;
                  var3 = iT.ai(var3, 129846431);
               } else {
                  var3 = -1389370027;
                  var3 = iT.ah(var3, -1925837856);
               }
               break;
            case 194328236:
               return Long.parseUnsignedLong("72vhf13qim5nr", 32) ^ 8178025688870885115L;
            case 194328237:
               Integer var2 = (Integer)var0.get(var1);
               if (var2 == null) {
                  var3 = 137117609 / 16 ^ -715707035;
               } else {
                  var3 = Math.max(-508693864 / (6), 1346148133)
                     ^ -2048296520;
               }

               long var10000;
               label28:
               while (true) {
                  switch (var3) {
                     case -707400035:
                        var10000 = Math.max(0, var2);
                        var3 = 2056646063;
                        var3 = iT.aj(var3, 2060475494);
                        break label28;
                     case -707400034:
                        bB.i(
                           (boolean)(1),
                           Float.intBitsToFloat(-1073741824),
                           1000,
                           2
                        );
                        var3 = 463518660;
                        var3 = iT.ag(var3, -1133077878);
                        break;
                     case -707400033:
                     default:
                        var10000 = Long.parseUnsignedLong("2ih59ihj6tf01", 32) ^ 2973688108810157057L;
                        var3 = 2056646063 / (7) / 13
                           - 1705835149;
                        break label28;
                  }
               }

               switch (var3) {
                  case -1683234644:
                     EventBus.pp$a4d8f9a5$isPowerOfTen(Long.parseUnsignedLong("2rfdche3qmo68", 32) ^ 3295980217581658306L);
                     sC.a();
                     return Long.parseUnsignedLong("dvcmvbpc5lblh", 32) ^ -2327552461094867279L;
                  case -1683234643:
                  default:
                     return var10000;
               }
         }
      }
   }

   private static int z(long var0) {
      return (int)Math.max(Long.parseUnsignedLong("7n2rmm65oe7gs", 32) ^ 8902339593350094364L, Math.min(Long.parseUnsignedLong("5linh0u7v8o8s", 32) ^ 6542306425103425251L, var0));
   }

   private static double A(long var0, long var2) {
      int var6 = 141457926 + 1043586353 ^ -1229497554;
      double var10000;
      switch (var6) {
         case -267056104:
            nd.a();
            return Double.longBitsToDouble(Long.parseUnsignedLong("3048vppjv6bui", 32) ^ 8090751701938810834L);
         case -267056103:
         default:
            long var4 = var0 + var2;
            if (var4 <= (Long.parseUnsignedLong("5dqae1j8d1i1q", 32) ^ 6262622573785303098L)) {
               var6 = 859752077;
               var6 = iT.u(var6, 886966045);
            } else {
               var6 = Math.max(-1806676589 * (-480626959), -1350322553)
                  + (-2048699075);
            }

            switch (var6) {
               case -1266196832:
                  var10000 = (double)var0 / var4;
                  var6 = Math.max(-582862318 + (-560025348), 1517495953)
                     - (-453993606);
                  break;
               case -1266196831:
                  uw.u(
                     Float.intBitsToFloat(0),
                     Float.intBitsToFloat(1073741824),
                     Float.intBitsToFloat(-1082130432),
                     9
                  );
               case -1266196830:
               default:
                  var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("e7nuqs1r2nh65", 32) ^ -2580603403869895483L);
                  var6 = Math.max((-582862318) + (-560025348), 1517495953)
                     - -453993606;
            }
      }

      while (true) {
         switch (var6) {
            case 1971489558:
               uJ.u(
                  10,
                  0,
                  2,
                  3,
                  1,
                  Float.intBitsToFloat(0)
               );
               tm.i(-5, 8, 5, 10);
               var6 = (
                        Math.max(Math.max(1319312414, -962337285), 1947039507)
                           - 742346507
                     )
                     * (691037209)
                  + (1258677025);
               break;
            case 1971489559:
            default:
               return var10000;
         }
      }
   }

   static {
String[] var10000 = new String[6];
      var10000[0] = "k";
      var10000[1] = "M";
      var10000[2] = "G";
      var10000[3] = "T";
      var10000[4] = "P";
      var10000[5] = "E";
      k = var10000;
   }

}
