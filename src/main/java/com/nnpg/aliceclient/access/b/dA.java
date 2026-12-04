package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.bridge.ThudamBridge;
import com.nnpg.aliceclient.bridge.builtin.CameraTweaksBridge;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.proxy.ProxyType;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class dA {
   public static final int a = 128;
   public static final int b = 25;
   public static final int c = 6;
   public static final int d = 8;
   public static final int e = 6;
   public static final int f = 32;
   public static final int g = 22;
   private final Map<String, hd> h = new LinkedHashMap<>();
public hd a(String var1) {
      return this.h.get(var1);
   }

   public Map<String, hd> b() {
      return Collections.unmodifiableMap(this.h);
   }

   public hd c(String var1, int var2, int var3, boolean var4) {
      hd var5 = new hd(var2, var3, var4);
      this.h.put(var1, var5);
      return var5;
   }

   public void d(Set<String> var1) {
      this.h.keySet().retainAll(var1);
   }

   public boolean e() {
      int var7 = 1414401613 / 3 - 868725853;
      int var1;
      switch (var7) {
         case -397258650:
            Wobble.lattice(13, 0);
            return (boolean)(0);
         case -397258649:
         default:
            var1 = this.h.size();
            if (var1 <= (1)) {
               var7 = (1871054307 - (-1223590050) ^ 447346857) * -1155993871
                  + -585071975;
            } else {
               var7 = -1065619026;
               var7 = oF.az(var7, -892728190);
            }
      }

      label125:
      while (true) {
         switch (var7) {
            case 319894018:
               if (var1 <= (16384)) {
                  var7 = 114965219;
                  var7 = oF.aB(var7, -1480255647);
               } else {
                  var7 = -1951425808;
                  var7 = oF.aA(var7, 1875207347);
               }
               break;
            case 319894019:
               throw null;
            case 319894020:
               if (sR.a()) {
                  var7 = -441808441;
                  var7 = oF.aC(var7, -846892359);
               } else {
                  var7 = Math.max(-1951425808, -1353255551) - (-1673149573);
               }
               break;
            case 319894021:
            default:
               return (boolean)((int)822643403L ^ true);
            case 319894022:
               hd[] var8 = this.h.values().toArray(new hd[0]);
               int var9 = 0;
               var7 = -1749470831;
               var7 = oF.aI(var7, 1018227398);

               label123:
               while (true) {
                  switch (var7) {
                     case -450875942:
                     default:
                        if (var9 < var8.length) {
                           var7 = -1049376159 - 271418063 + 869918283;
                        } else {
                           var7 = 1786042940 * 334321571 - (1201905623)
                              ^ 1364825473;
                        }
                        continue;
                     case -450875941:
                        throw null;
                     case -450875940:
                        return (boolean)((int)460136628L ^ true);
                     case -450875939:
                  }

                  int var10 = var9 + 1;
                  var7 = -205875068;
                  var7 = oF.aJ(var7, -1581064053);

                  while (true) {
                     switch (var7) {
                        case 109479211:
                           if (f(var8[var9], var8[var10])) {
                              var7 = -2032531059;
                              var7 = oF.aK(var7, 1351990941);
                           } else {
                              var7 = -1143388718 / 3 - -1510042928
                                 ^ 1171217633;
                           }
                           break;
                        case 109479212:
                           throw null;
                        case 109479213:
                           var10++;
                           var7 = -1435681276 + (1545160491);
                           break;
                        case 109479214:
                           var9++;
                           var7 = (
                                 -1749470831 / 5
                                    ^ 1813724415
                                    ^ 705871633
                              )
                              - -938714070;
                           continue label123;
                        case 109479215:
                        default:
                           if (var10 < var8.length) {
                              var7 = (-1846891919) - (-1103271723) + (-523513720)
                                 ^ -1291872497;
                           } else {
                              var7 = (
                                    (-462124678 - -623572282) * (-301105489)
                                       ^ 517520005
                                 )
                                 + (1094055333);
                           }
                           break;
                        case 109479216:
                           return (boolean)((int)1480030704L ^ true);
                     }
                  }
               }
            case 319894023:
               int[] var2 = new int[var1];
               int[] var3 = new int[var1];
               int var4 = 0;
               Iterator var5 = this.h.values().iterator();
               var7 = -99842653;
               var7 = oF.aD(var7, -66397441);

               while (true) {
                  switch (var7) {
                     case 1544322720:
                     default:
                        if (var5.hasNext()) {
                           var7 = (-1296430097 / (8) - (979484331))
                                 / 6
                              + 1734579070;
                        } else {
                           var7 = 1031436686;
                           var7 = oF.aE(var7, -764031567);
                        }
                        break;
                     case 1544322721:
                        throw null;
                     case 1544322722:
                        hd var6 = (hd)var5.next();
                        var2[var4] = var6.a;
                        var3[var4] = var6.b;
                        var4++;
                        var7 = (-99842653) + 1293272957 ^ 456012672;
                        break;
                     case 1544322723:
                        int var11 = sR.g(var2, var3);
                        if (var11 >= 0) {
                           var7 = (
                                    Math.max(1904857987, -1958725585) / 5
                                       - -74440574
                                 )
                                 * -2098897177
                              ^ -1880288756;

                           int var10000;
                           label86:
                           while (true) {
                              switch (var7) {
                                 case 2138468896:
                                    wk.h(-1);
                                    oh.f(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("2nobtrj1o061d", 32) ^ 7762092344899278893L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("bg4im3tfvscd4", 32) ^ -8655260841098202716L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("csvurt7cacvgm", 32) ^ -8178576600872878570L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("pio4k5fjbnaa", 32) ^ 5533521658288397642L)
                                    );
                                    var7 = -1097290972;
                                    var7 = oF.ay(var7, -1213759358);
                                    break;
                                 case 2138468897:
                                 default:
                                    if (var11 != 0) {
                                       var7 = 2028974113;
                                       var7 = oF.aF(var7, -711738473);
                                    } else {
                                       var7 = (867077450) * 235097903 - -1894951821;
                                    }
                                    break;
                                 case 2138468898:
                                    var10000 = 1;
                                    var7 = -146337784;
                                    var7 = oF.aG(var7, -1559541873);
                                    break label86;
                                 case 2138468899:
                                    var10000 = 0;
                                    var7 = -146337784;
                                    var7 = oF.aH(var7, -1986928184);
                                    break label86;
                              }
                           }

                           while (true) {
                              switch (var7) {
                                 case -20393246:
                                    jA.c(-1);
                                    ey.n(
                                       -1,
                                       1000,
                                       1,
                                       1,
                                       Float.intBitsToFloat(1056964608),
                                       -6269,
                                       16,
                                       -1
                                    );
                                    var7 = (1554237390 - (1489090380) ^ -450183417)
                                       + (1481821766)
                                       + (1655579277);
                                    break;
                                 case -20393245:
                                 default:
                                    return (boolean)var10000;
                              }
                           }
                        }

                        var7 = Math.max(-1951425808, -1353255551) - -1673149573;
                        continue label125;
                  }
               }
         }
      }
   }

   private static boolean f(hd var0, hd var1) {
      int var2 = 647018670 - -242500697 - -901627284;

      while (true) {
         int var10000;
         switch (var2) {
            case 1791146650:
               if (Math.abs(var0.b - var1.b) < (25)) {
                  var2 = (1031383387) - (-1118780580) - (1731992150) ^ 1915646263;
               } else {
                  var2 = ((-317539536) / 11 ^ 1400507311 ^ 623982874)
                        - -2111938104
                     ^ 1865215123;
               }
               continue;
            case 1791146651:
            default:
               if (g(var0, var1)) {
                  var2 = Math.max(
                        -352077201 + (-1131330595) - (1631277861), 281255605
                     )
                     - (-610865011);
               } else {
                  var2 = -317539536;
                  var2 = oF.ak(var2, 332723442);
               }
               continue;
            case 1791146652:
               var10000 = 0;
               var2 = Math.max(-914438656 - (2091205472), -2041955062)
                     * (-1450406311)
                  - -732564240;
               break;
            case 1791146653:
               throw null;
            case 1791146654:
               var10000 = 1;
               var2 = -1660008192;
               var2 = oF.al(var2, 2006575415);
         }

         while (true) {
            switch (var2) {
               case -1724042064:
               default:
                  return (boolean)var10000;
               case -1724042063:
                  ey.h(4, 6);
                  jT.j(1, 13, -1, 2);
                  var2 = -1623943589;
                  var2 = oF.aj(var2, -394330161);
            }
         }
      }
   }

   private static boolean g(hd var0, hd var1) {
      int var2 = -2032977934;
      var2 = oF.as(var2, 1064952870);

      while (true) {
         int var10000;
         switch (var2) {
            case -1980980150:
               var10000 = 0;
               var2 = 1080051524;
               var2 = oF.ar(var2, -239918514);
               break;
            case -1980980149:
               if (var1.a < var0.a + (128)) {
                  var2 = 1785481343;
                  var2 = oF.ap(var2, 1187883344);
               } else {
                  var2 = 998332141;
                  var2 = oF.ao(var2, -1031148664);
               }
               continue;
            case -1980980148:
            default:
               if (var0.a < var1.a + 128) {
                  var2 = 975144472;
                  var2 = oF.an(var2, -167795149);
               } else {
                  var2 = 998332141;
                  var2 = oF.am(var2, 875511182);
               }
               continue;
            case -1980980147:
               throw null;
            case -1980980146:
               var10000 = 1;
               var2 = 1080051524;
               var2 = oF.aq(var2, -844789783);
         }

         switch (var2) {
            case 848588264:
               cb.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f54eacofgojkk", 32) ^ -3647411683237015916L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("78kgkvacsetcd", 32) ^ 3770098904616891789L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c6op0im0b71nb", 32) ^ 8976554308760995563L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("15q90uptf0f8o", 32) ^ 5974342623680281880L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bnvksjobhme2s", 32) ^ 296846828259457116L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a3k68uvg34gr5", 32) ^ 2170955987336446821L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("equ9k3rk435r4", 32) ^ -5954545824963651740L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("526vukl2vpc7s", 32) ^ 5844544927240597756L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9iek16h86m4en", 32) ^ 2799692180051661271L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("194kqn7ha73gj", 32) ^ 3126231214510542355L)
               );
               XrayBridge.blockAlpha();
            case 848588265:
            default:
               return (boolean)var10000;
         }
      }
   }

   public void h(hd var1, Map<String, Integer> var2, int var3, int var4) {
      int var16 = -428259572 / 3 + 472194578;
      int var5;
      switch (var16) {
         case 329441387:
            sY.b();
            J.e(-4724, 1, 2, 0);
            return;
         case 329441388:
         default:
            var5 = this.h.size();
            if (var1 != null) {
               var16 = -1502794504;
               var16 = oF.x(var16, 1033382647);
            } else {
               var16 = (1031633547) / 12 * -2112940087 + (-1056834141);
            }
      }

      label230:
      while (true) {
         switch (var16) {
            case -414409723:
               if (sR.a()) {
                  var16 = (-173586457) - 68567572 + (-172255693);
               } else {
                  var16 = 1031633547;
                  var16 = oF.y(var16, 673573223);
               }
               break;
            case -414409722:
               int[] var18 = new int[var5];
               int[] var20 = new int[var5];
               int[] var21 = new int[var5];
               int var23 = -1;
               int var25 = 0;
               int var26 = 1;
               Iterator var12 = this.h.entrySet().iterator();
               var16 = 1034385897;
               var16 = oF.z(var16, -282285030);

               label228:
               while (true) {
                  Entry var13;
                  hd var14;
                  switch (var16) {
                     case -1673224923:
                     default:
                        if (var12.hasNext()) {
                           var16 = 741724532 / (5) * (1796644621)
                                 + (-796545827)
                              ^ -432706631;
                        } else {
                           var16 = (-205654923 - (478848744)) * 610718477 / (14)
                              - 1654894282;
                        }
                        continue;
                     case -1673224922:
                        var13 = (Entry)var12.next();
                        var14 = (hd)var13.getValue();
                        if (var14 == var1) {
                           var16 = 1135983545 * 1951703807 * 1491472939
                              - 1148726735;
                        } else {
                           var16 = 1567739362;
                           var16 = oF.A(var16, -828634468);
                        }
                        break;
                     case -1673224921:
                        if (var26 == 0) {
                           var16 = 1031633547;
                           var16 = oF.E(var16, -2103587959);
                           continue label230;
                        }

                        var16 = (
                              Math.max(Math.max(1740093852, -75807385), 290176979) * 1546607721
                                 ^ -1083895372
                           )
                           - 1871807520;
                        continue;
                     case -1673224920:
                        int[] var27 = sR.h(var23, var1.a, var1.b, var18, var20, var21, var3, var4);
                        if (var27 != null) {
                           var16 = (
                                 (-447338391) * 1158966025 - (2028720403)
                                    ^ 1404086120
                              )
                              - (-484210054)
                              - (-1558754598);
                           switch (var16) {
                              case -699857502:
                              default:
                                 var1.a = var27[0];
                                 var1.b = var27[1];
                                 return;
                              case -699857501:
                                 mJ.j(
                                    8,
                                    -1,
                                    5,
                                    -1,
                                    2,
                                    256,
                                    4,
                                    -2,
                                    2,
                                    -2
                                 );
                                 jV.n(
                                    1,
                                    (boolean)(0),
                                    (boolean)(1),
                                    (boolean)(1),
                                    (boolean)(0),
                                    (boolean)((int)277742622L ^ true),
                                    (boolean)((int)-351941715L ^ true),
                                    -7,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8e1mdtfi64bt", 32) ^ 4307752895545282941L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("cn6m7ogi23n67", 32) ^ -834635135690089273L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7frem83pq2f9j", 32) ^ 4033490515740671283L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("c4pf7cd04dbu9", 32) ^ -4438887444237602871L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("a88mn34o4h068", 32) ^ -7218470749537271608L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("dkotsnd4hpgf1", 32) ^ -1903970704876060191L),
                                    2,
                                    127,
                                    2,
                                    -2,
                                    2,
                                    2,
                                    Float.intBitsToFloat(1065353216)
                                 );
                                 return;
                           }
                        }

                        var16 = 1031633547 / 12 * (-2112940087) + (-1056834141);
                        continue label230;
                     case -1673224919:
                        throw null;
                  }

                  while (true) {
                     switch (var16) {
                        case -1010933479:
                           ev.d(
                              (boolean)((int)221580617L ^ true),
                              0,
                              2,
                              Double.longBitsToDouble(Long.parseUnsignedLong("bjho91mdrf38e", 32) ^ -440498384500454130L),
                              1,
                              Double.longBitsToDouble(Long.parseUnsignedLong("luqndbarvlfn", 32) ^ 791322275897923063L),
                              2
                           );
                           var16 = Math.max(
                                 (161108392) * (-2105821219)
                                    + -1781814267
                                    + -2139169825,
                                 1970822084
                              )
                              + (632271616);
                           break;
                        case -1010933478:
                           Integer var15 = var2.getOrDefault(var13.getKey(), 25);
                           if (var15 == null) {
                              var16 = -1149508060;
                              var16 = oF.D(var16, 1885990624);
                           } else {
                              var16 = Math.max(1502414663 ^ -2068331470, 818764500)
                                 + (244080195);
                           }

                           switch (var16) {
                              case 1062844695:
                                 var21[var25] = var15;
                                 var16 = 1254453543
                                    - (1537800640)
                                    - 727586378;
                                 continue;
                              case 1062844696:
                                 x.k(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("eu8igpa5upfda", 32) ^ 3400869499479309738L),
                                    3,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6lnjfm174sidl", 32) ^ 6142469744798615989L)
                                 );
                                 jT.o(
                                    2,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3u2cegh2guri5", 32) ^ 65740368319049285L),
                                    1,
                                    -5,
                                    7012
                                 );
                                 return;
                              case 1062844697:
                              default:
                                 var26 = 0;
                                 var16 = (-205654923 - 478848744)
                                       * (610718477)
                                       / (14)
                                    - (1654894282);
                                 continue label228;
                           }
                        case -1010933477:
                           var21[var25] = 25;
                           var16 = 806937012;
                           var16 = oF.C(var16, 701242141);
                           break;
                        case -1010933476:
                           var18[var25] = var14.a;
                           var20[var25] = var14.b;
                           if (var14.c) {
                              var16 = 376972771 - (2071085354) + -1730175345 + -1881612845;
                           } else {
                              var16 = (780157239) * -1036566763 - 1302626665;
                           }
                           break;
                        case -1010933475:
                           var25++;
                           var16 = (1034385897) - (-272223714) + (1315132762);
                           continue label228;
                        case -1010933474:
                        default:
                           var23 = var25;
                           var16 = 1567739362;
                           var16 = oF.B(var16, -1266061063);
                     }
                  }
               }
            case -414409721:
               pI.d(
                  1,
                  -4,
                  (boolean)((int)1893293610L ^ true),
                  (boolean)((int)1803907705L ^ true),
                  16
               );
               var16 = 2062144990 / (7) * (-1384205953) ^ 1387353400;
               break;
            case -414409720:
            default:
               if (var2 != null) {
                  var16 = Math.max(
                        Math.max(1005610062 * 437059461, -1648644411), 2008068266
                     )
                     + (1872489312);
               } else {
                  var16 = (1031633547) / (12) * -2112940087 + -1056834141;
               }
               break;
            case -414409719:
               Iterator var6 = this.h.values().iterator();
               var16 = (1388362042 * 938850271 ^ -855713018 ^ 2052965643)
                  + (-590716548);

               label213:
               while (true) {
                  hd var19;
                  switch (var16) {
                     case -13421820:
                        var19 = (hd)var6.next();
                        if (var19 != var1) {
                           var16 = 1696567371 / 6 ^ -1595370744;
                        } else {
                           var16 = Math.max(
                                 (1621803478 - 503756647) * -1549841887, 793080006
                              )
                              ^ -1619559484;
                        }
                        break;
                     case -13421819:
                        jV.s(100, 0, (boolean)(0));
                     case -13421818:
                        break label213;
                     case -13421817:
                     default:
                        if (var6.hasNext()) {
                           var16 = (942636748) / 7 ^ -147457028;
                        } else {
                           var16 = 4057047;
                           var16 = oF.F(var16, -257795877);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var16) {
                        case -1338897662:
                           var16 = 1388362042;
                           var16 = oF.I(var16, -1422217478);
                           continue label213;
                        case -1338897661:
                           ha.b(
                              Double.longBitsToDouble(Long.parseUnsignedLong("bep76n2tmefmm", 32) ^ -631094691669524778L),
                              10.0,
                              Double.longBitsToDouble(Long.parseUnsignedLong("17p475pgatgif", 32) ^ -6047059766391422385L)
                           );
                           BetterChatBridge.failureCount();
                        case -1338897660:
                        default:
                           if (Math.abs(var19.a - var1.a) <= (8)) {
                              var16 = -113649605;
                              var16 = oF.H(var16, 614138676);
                           } else {
                              var16 = 1621803478;
                              var16 = oF.G(var16, 1332005101);
                           }
                           break;
                        case -1338897659:
                           var1.a = var19.a;
                           var16 = 523727814
                              + (-2128365026)
                              + (1591215394);
                           continue label213;
                     }
                  }
               }

               int var17 = 0;
               var16 = (-661460058) - (514034423) - -1779295744 + 1803842316
                  ^ 451886066;

               label204:
               while (true) {
                  switch (var16) {
                     case -1787919802:
                        hd var7 = null;
                        String var8 = null;
                        Iterator var9 = this.h.entrySet().iterator();
                        var16 = -478956244;
                        var16 = oF.K(var16, 1826636735);

                        label200:
                        while (true) {
                           label196: {
                              Entry var10;
                              hd var11;
                              switch (var16) {
                                 case -1227335339:
                                    var10 = (Entry)var9.next();
                                    var11 = (hd)var10.getValue();
                                    if (var11 != var1) {
                                       var16 = (-1042293150) / 8 - 288711362;
                                    } else {
                                       var16 = Math.max(
                                             ((-727301947) / (6) - (1916835175))
                                                / (9),
                                             2081567207
                                          )
                                          ^ -1693144849;
                                    }
                                    break;
                                 case -1227335338:
                                    throw null;
                                 case -1227335337:
                                 default:
                                    if (var9.hasNext()) {
                                       var16 = 501018034;
                                       var16 = oF.M(var16, 817932435);
                                       continue;
                                    }

                                    var16 = -1999682214;
                                    var16 = oF.L(var16, -1611391727);
                                    break label196;
                              }

                              label195:
                              while (true) {
                                 switch (var16) {
                                    case -418998008:
                                       var16 = ((-478956244) / 3 ^ -926356372)
                                             * 456894235
                                          - -1018663142;
                                       continue label200;
                                    case -418998007:
                                       return;
                                    case -418998006:
                                       var7 = var11;
                                       var8 = (String)var10.getKey();
                                       var16 = -1625372270 + -1050137031;
                                       break label195;
                                    case -418998005:
                                    default:
                                       if (f(var1, var11)) {
                                          var16 = (-2068546339) / 12 + (334566574) - 581185719;
                                       } else {
                                          var16 = Math.max(
                                                ((-727301947) / 6 - (1916835175))
                                                   / 9,
                                                2081567207
                                             )
                                             ^ -1693144849;
                                       }
                                 }
                              }
                           }

                           while (true) {
                              int var10000;
                              switch (var16) {
                                 case 1619457993:
                                    var16 = 1258987143;
                                    var16 = oF.O(var16, 1714042339);
                                    continue label204;
                                 case 1619457994:
                                    var10000 = var2.getOrDefault(var8, 25);
                                    var16 = (412007624)
                                       - (685344407)
                                       - 235461287
                                       + -365209842;
                                    break;
                                 case 1619457995:
                                 default:
                                    if (var7 == null) {
                                       var16 = -308617635;
                                       var16 = oF.N(var16, -958473478);
                                    } else {
                                       var16 = (
                                             ((-917728795) - (407826424)) * 1703188357
                                                ^ -1594155731
                                          )
                                          - (-414481625)
                                          - -441550055;
                                    }
                                    continue;
                                 case 1619457996:
                                    if (var7.c) {
                                       var16 = (
                                                2093524758 - (1429002930) + (-2036352631)
                                                   ^ 2076021144
                                             )
                                             / (14)
                                          ^ -1670267563;
                                    } else {
                                       var16 = -336854548;
                                       var16 = oF.P(var16, -1026479026);
                                    }
                                    continue;
                                 case 1619457997:
                                    throw null;
                                 case 1619457998:
                                    var10000 = 25;
                                    var16 = 412007624;
                                    var16 = oF.Q(var16, 1172500008);
                              }

                              while (true) {
                                 switch (var16) {
                                    case -874007912:
                                    default:
                                       int var22 = var10000;
                                       int var24 = var7.b + B(var22, var7.b, var4) + (6);
                                       if (var24 <= var1.b) {
                                          var16 = Math.max(1965048248, 347944967) / (16)
                                             - 684842382;
                                       } else {
                                          var16 = 1342261227 + (-791149258) + (-1113138837);
                                       }

                                       switch (var16) {
                                          case -562026867:
                                          default:
                                             var16 = Math.max(
                                                   Math.max(1258987143, 1508451788) * (746316023),
                                                   787169124
                                                )
                                                + (1719878371);
                                             continue label204;
                                          case -562026866:
                                             iB.d(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("89dd174v9506r", 32) ^ 4270997088865779931L),
                                                -0.5,
                                                0,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("3er5t0rch5vba", 32) ^ 8605460825107529066L)
                                             );
                                             com.nnpg.aliceclient.access.b.c.g(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("f4pfm24eok99f", 32) ^ -980106790512745169L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("8k8jnt6v3sam9", 32) ^ 3873790475294878409L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ag829j55t34lp", 32) ^ -1715790535277309255L)
                                             );
                                          case -562026868:
                                             var1.b = var24;
                                             this.k(var1, var1.a, var1.b, var3, var4);
                                             var17++;
                                             var16 = -661460058;
                                             var16 = oF.R(var16, 1655490169);
                                             continue label204;
                                       }
                                    case -874007911:
                                       jT.i(1, 16, 0);
                                       dz.p(1, 2, 9);
                                       var16 = -1992672767 + -1957419631;
                                 }
                              }
                           }
                        }
                     case -1787919801:
                        this.k(var1, var1.a, var1.b, var3, var4);
                        return;
                     case -1787919800:
                        bB.m(
                           10,
                           10,
                           (boolean)((int)-2009897904L ^ true),
                           (boolean)((int)-1336795315L ^ true),
                           (boolean)(1),
                           (boolean)((int)1442583218L ^ true)
                        );
                        dj.e();
                     case -1787919799:
                     default:
                        if (var17 < this.h.size()) {
                           var16 = 1366586862;
                           var16 = oF.J(var16, -389424374);
                        } else {
                           var16 = Math.max(
                                 Math.max(1258987143, 1508451788) * 746316023, 787169124
                              )
                              + (1719878371);
                        }
                  }
               }
            case -414409718:
               if (var5 <= (16384)) {
                  var16 = (-180480603) * (1210509177) + 120615963 ^ 1925320221;
               } else {
                  var16 = (1031633547) / 12 * (-2112940087)
                     + (-1056834141);
               }
         }
      }
   }

   public void i() {
      this.h.clear();
   }

   public void j(hd var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.k(var1, var4 - var2, var5 - var3, var6, var7);
   }

   public void k(hd var1, int var2, int var3, int var4, int var5) {
      int var7 = Math.max((-2103628192) - -1513632604, -887422292)
         - -1354353318
         + (-121643886)
         - 325576194;
      switch (var7) {
         case 317137651:
            CrystalAuraPlusPlusContract.cancelDtapMelee();
         case 317137650:
         default:
            int[] var6 = sR.l(
               var2,
               var3,
               1,
               1,
               0,
               (boolean)(0),
               25,
               var4,
               var5
            );
            if (var6 != null) {
               var7 = 1152273531;
               var7 = oF.aL(var7, -1871410728);
            } else {
               var7 = ((841192989) * -865761351 ^ 328173398) / (5)
                  - 1599571744;
            }

            switch (var7) {
               case -1361777510:
                  var1.a = u(var2, var4);
                  var1.b = v(var3, var5);
                  return;
               case -1361777509:
                  throw null;
               case -1361777508:
               default:
                  var1.a = var6[0];
                  var1.b = var6[1];
            }
      }
   }

   public void l(int var1, int var2) {
      label101: {
         int var10 = (105944416)
            + (1626944796)
            + 328054456
            - 1703183736
            - (708527438);
         int var3;
         switch (var10) {
            case -350767507:
               break label101;
            case -350767506:
            default:
               var3 = this.h.size();
               if (var3 == 0) {
                  var10 = 2098676680;
                  var10 = oF.e(var10, 683072680);
               } else {
                  var10 = 1339410548 - (1460897301);
               }
         }

         label95:
         while (true) {
            switch (var10) {
               case -121486755:
                  if (sR.a()) {
                     var10 = 696360013;
                     var10 = oF.g(var10, 1768851454);
                  } else {
                     var10 = 217945637
                           * -1167190407
                           / 16
                           / (13)
                           / (8)
                        - (122340338);
                  }
                  break;
               case -121486754:
               default:
                  return;
               case -121486753:
                  if (var3 <= (16384)) {
                     var10 = -547628605;
                     var10 = oF.f(var10, 747087791);
                  } else {
                     var10 = (217945637)
                           * (-1167190407)
                           / 16
                           / 13
                           / (8)
                        - 122340338;
                  }
                  break;
               case -121486751:
                  aX.m(
                     (boolean)((int)1389395351L ^ true),
                     -1,
                     (boolean)(0),
                     -2,
                     -1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("23mfmnntc5rvh", 32) ^ 7025886714514305009L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("epgtkieggerti", 32) ^ 5995334075115073458L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("a74mnn6iugltj", 32) ^ -2038204588986181709L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9j1u5vaa2mdpk", 32) ^ -7383715384032282828L),
                     (boolean)(1)
                  );
               case -121486752:
                  hd[] var11 = new hd[var3];
                  int[] var12 = new int[var3];
                  int[] var6 = new int[var3];
                  int var7 = 0;
                  Iterator var8 = this.h.values().iterator();
                  var10 = -534604822;
                  var10 = oF.h(var10, -1951185947);

                  while (true) {
                     switch (var10) {
                        case 1114111111:
                           int[] var13 = sR.i(var12, var6, var1, var2);
                           if (var13 != null) {
                              var10 = (1939111555) / 6
                                 - 1745648192
                                 + -577159413;
                              switch (var10) {
                                 case -1999622347:
                                    gn.f(-1);
                                 case -1999622346:
                                 default:
                                    int var14 = 0;
                                    var10 = (
                                          (-968263469 + 1629365321)
                                                * 1169923929
                                             ^ -1964062273
                                       )
                                       - (-1198434406);

                                    while (true) {
                                       switch (var10) {
                                          case 525300583:
                                             return;
                                          case 525300584:
                                             var11[var14].a = var13[2 * var14];
                                             var11[var14].b = var13[2 * var14 + 1];
                                             var14++;
                                             var10 = -13618119;
                                             var10 = oF.n(var10, -825421087);
                                             break;
                                          case 525300585:
                                          default:
                                             if (var14 < var3) {
                                                var10 = 2011001304;
                                                var10 = oF.m(var10, -270564522);
                                             } else {
                                                var10 = 1700824933;
                                                var10 = oF.l(var10, -1795274983);
                                             }
                                             break;
                                          case 525300586:
                                             CameraTweaksBridge.onScroll(Double.longBitsToDouble(Long.parseUnsignedLong("39sb3e4brjbab", 32) ^ 793024346774416715L));
                                             ai.k(
                                                1,
                                                -1,
                                                7,
                                                -1,
                                                7,
                                                1,
                                                -1
                                             );
                                             var10 = (-1215369678)
                                                   * (-132826025)
                                                   / 9
                                                   * (498103351)
                                                   * (-217114273)
                                                - (-1692206284);
                                       }
                                    }
                              }
                           }

                           var10 = 217945637
                                 * (-1167190407)
                                 / (16)
                                 / (13)
                                 / 8
                              - (122340338);
                           continue label95;
                        case 1114111112:
                        default:
                           if (var8.hasNext()) {
                              var10 = 487694338;
                              var10 = oF.j(var10, -2014345954);
                           } else {
                              var10 = 285228651;
                              var10 = oF.i(var10, 1045502219);
                           }
                           break;
                        case 1114111113:
                           nQ.o(
                              Double.longBitsToDouble(Long.parseUnsignedLong("ktlcsbfqp7qr", 32) ^ -5366411815550148773L),
                              14,
                              9,
                              Double.longBitsToDouble(Long.parseUnsignedLong("6pvca17cb7vfi", 32) ^ -3238780782114505230L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5kfdkrtks0uhs", 32) ^ -1887653797153441220L)
                           );
                           nu.n(
                              1,
                              2,
                              10,
                              1,
                              0,
                              1,
                              1000
                           );
                        case 1114111114:
                           hd var9 = (hd)var8.next();
                           var11[var7] = var9;
                           var12[var7] = var9.a;
                           var6[var7] = var9.b;
                           var7++;
                           var10 = -534604822;
                           var10 = oF.k(var10, 465843682);
                     }
                  }
               case -121486750:
                  Iterator var4 = this.h.values().iterator();
                  var10 = 929866896;
                  var10 = oF.o(var10, -554138445);

                  while (true) {
                     switch (var10) {
                        case 981945753:
                           break label95;
                        case 981945754:
                        default:
                           if (var4.hasNext()) {
                              var10 = -79559909;
                              var10 = oF.q(var10, -235993306);
                           } else {
                              var10 = -391620926;
                              var10 = oF.p(var10, 715641748);
                           }
                           continue;
                        case 981945755:
                           return;
                        case 981945756:
                     }

                     hd var5 = (hd)var4.next();
                     this.k(var5, var5.a, var5.b, var1, var2);
                     var10 = Math.max(
                           (929866896)
                              / (16)
                              / (5)
                              / 16,
                           -907949111
                        )
                        + (981219296);
                  }
            }
         }
      }

      ua.w(
         Double.longBitsToDouble(Long.parseUnsignedLong("eneo99fj6jue9", 32) ^ -1460563432558691895L),
         Double.longBitsToDouble(Long.parseUnsignedLong("ft4bsmn01ti3g", 32) ^ -4512188231594358672L),
         (boolean)((int)-1318600732L ^ true)
      );
      lw.c(127);
   }

   public void m(Map<String, Integer> var1, int var2, int var3) {
      int var13 = -2080326638;
      var13 = oF.be(var13, -144720884);

      while (true) {
         switch (var13) {
            case 853801710:
               this.l(var2, var3);
               int var4 = this.r(var1, var2, var3);
               int var5 = D(var2, var4);
               int var6 = this.p(var1, var4, var5, var3);
               int[] var7 = this.t(var4, var5, var1, var3);
               Iterator var8 = var1.entrySet().iterator();
               var13 = 493022482;
               var13 = oF.aY(var13, -1222330282);

               label62:
               while (true) {
                  Entry var9;
                  switch (var13) {
                     case -921906146:
                        this.l(var2, var3);
                        return;
                     case -921906145:
                        FluidWork.Kind.values();
                        var13 = -1072276772;
                        var13 = oF.aT(var13, 2064617566);
                        continue;
                     case -921906144:
                     default:
                        if (var8.hasNext()) {
                           var13 = 1150387712 * 1156787769 / (10)
                              + -754939001;
                        } else {
                           var13 = -284166417;
                           var13 = oF.aZ(var13, 1921222198);
                        }
                        continue;
                     case -921906143:
                        var9 = (Entry)var8.next();
                        if (this.h.containsKey(var9.getKey())) {
                           var13 = 351967564 / (15) / (14)
                              - 760558928;
                        } else {
                           var13 = Math.max((-1002833908) + (-1247716364), 1380982402)
                              ^ -1424029261;
                        }
                  }

                  while (true) {
                     switch (var13) {
                        case -758882894:
                           J.c(-7, -1, -1);
                           iB.f(
                              Double.longBitsToDouble(Long.parseUnsignedLong("9oslkb6atlks8", 32) ^ -6664566201695677560L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2oj798qgau73o", 32) ^ 7803868743879040120L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("apic07b9hfh97", 32) ^ 1385279350531147047L),
                              2
                           );
                           var13 = Math.max(440747361 / (7), -1575879798)
                              + -355950243;
                           break;
                        case -758882893:
                           int var10 = Math.min((Integer)var9.getValue(), var6);
                           int var11 = G(var7, var10, var3);
                           if (var11 < 0) {
                              var13 = 193746735;
                              var13 = oF.bc(var13, 752746230);
                           } else {
                              var13 = -604923861;
                              var13 = oF.bb(var13, 1409404835);
                           }

                           while (true) {
                              switch (var13) {
                                 case -712479824:
                                 default:
                                    var11 = H(var7);
                                    var13 = -604923861;
                                    var13 = oF.bd(var13, -2116432905);
                                    break;
                                 case -712479823:
                                    mJ.d(
                                       4,
                                       -1,
                                       10,
                                       2,
                                       0,
                                       -1,
                                       2,
                                       0
                                    );
                                    vR.a();
                                 case -712479822:
                                    int var12 = var7[var11];
                                    this.c((String)var9.getKey(), E(var11, var5), var12, (boolean)(0));
                                    var7[var11] = var12 + B(var10, var12, var3) + 6;
                                    var13 = ((493022482) - -439185528) / (11)
                                       - (1716485188)
                                       + -171196975
                                       - (-881029837);
                                    continue label62;
                              }
                           }
                        case -758882892:
                        default:
                           var13 = 493022482;
                           var13 = oF.ba(var13, -1892470246);
                           continue label62;
                     }
                  }
               }
            case 853801711:
               if (this.n(var1, var2, var3)) {
                  var13 = 1153401813;
                  var13 = oF.aX(var13, 1398002729);
               } else {
                  var13 = -526177328;
                  var13 = oF.aW(var13, -652863621);
               }
               break;
            case 853801712:
               if (sR.a()) {
                  var13 = 654768932;
                  var13 = oF.aV(var13, 1878391453);
               } else {
                  var13 = -526177328;
                  var13 = oF.aU(var13, 338772074);
               }
               break;
            case 853801713:
               throw null;
            case 853801714:
            default:
               if (var1 != null) {
                  var13 = 1848032294 * (-1326552383) - (1109137531) ^ -323975461;
               } else {
                  var13 = Math.max(
                        (-526177328) / 2 - (1657404471), -119743991
                     )
                     - (940093674)
                     - (-1913639375);
               }
               break;
            case 853801715:
               return;
         }
      }
   }

   private boolean n(Map<String, Integer> var1, int var2, int var3) {
      int var17 = Math.max(
            (Math.max(813765635, -207818915) - (632115592)) * 426633751,
            1640375125
         )
         ^ -2021162161;
      switch (var17) {
         case -431906791:
            hu.e();
            return gQ.o(1);
         case -431906790:
         default:
            int var4 = this.h.size();
            if (var4 > (16384)) {
               var17 = (Math.max(1427582757, -892206138) ^ 19451339)
                  + -161937689;
            } else {
               var17 = ((50553748) + (-782796516) + 175972427) * 1378946801
                  - (547158135);
            }

            switch (var17) {
               case 1251535315:
                  ei.b(Double.longBitsToDouble(Long.parseUnsignedLong("fd1omjhagsic1", 32) ^ -682551957825631871L), 1.0);
                  iu.F(Long.parseUnsignedLong("95553iassds1r", 32) ^ -7884497197041520583L);
               case 1251535316:
                  hd[] var5 = new hd[var4];
                  int[] var6 = new int[var4];
                  int[] var7 = new int[var4];
                  int[] var8 = new int[var4];
                  int var9 = 0;
                  Iterator var10 = this.h.entrySet().iterator();
                  var17 = 281765191;
                  var17 = oF.S(var17, 1079700488);

                  label169:
                  while (true) {
                     Entry var19;
                     switch (var17) {
                        case -112712918:
                        default:
                           if (var10.hasNext()) {
                              var17 = 1867473450 + -1202169074 - 778017292;
                           } else {
                              var17 = -334302020
                                    / (4)
                                    * (1564345531)
                                    / 11
                                    / 12
                                 - (123363968);
                           }
                           continue;
                        case -112712917:
                           throw null;
                        case -112712916:
                           var19 = (Entry)var10.next();
                           hd var21 = (hd)var19.getValue();
                           var5[var9] = var21;
                           var6[var9] = var21.a;
                           var7[var9] = var21.b;
                           if (var21.c) {
                              var17 = (241358815 + (2091333047) - -225459290)
                                    / (12)
                                 + 78690472;
                           } else {
                              var17 = (-87744625) * (-1842420991) ^ 56808031;
                           }
                           break;
                        case -112712915:
                           ArrayList var18 = new ArrayList();
                           ArrayList var11 = new ArrayList();
                           Iterator var12 = var1.entrySet().iterator();
                           var17 = 375832161 / 8 / (5)
                              - 1722942347
                              + 1448127145;

                           while (true) {
                              switch (var17) {
                                 case -265419398:
                                 default:
                                    if (var12.hasNext()) {
                                       var17 = -476554326;
                                       var17 = oF.Y(var17, 981780159);
                                    } else {
                                       var17 = 1604318372;
                                       var17 = oF.X(var17, -1208491025);
                                    }
                                    break;
                                 case -265419397:
                                    int var20 = var18.size();
                                    if (var4 + var20 > (16384)) {
                                       var17 = Math.max(
                                             Math.max((1817318527) * (-476215051), 490753822),
                                             -37053697
                                          )
                                          ^ -1192980591
                                          ^ -430987290;
                                    } else {
                                       var17 = ((541070555) / (15) + -278085887)
                                             / (8)
                                          ^ -724739801;
                                    }

                                    switch (var17) {
                                       case 721370620:
                                       default:
                                          return (boolean)((int)-628832455L ^ true);
                                       case 721370621:
                                          int[] var22 = new int[var20];
                                          int var24 = 0;
                                          var17 = ((-1257860516) - (-1262932946)) / (12)
                                                - 1418569598
                                             ^ -1312635623;

                                          while (true) {
                                             switch (var17) {
                                                case 448401062:
                                                   ey.A(
                                                      2,
                                                      10,
                                                      15,
                                                      0,
                                                      Float.intBitsToFloat(-1082130432),
                                                      0,
                                                      2,
                                                      0
                                                   );
                                                case 448401065:
                                                default:
                                                   if (var24 < var20) {
                                                      var17 = 259137179
                                                            * -849908647
                                                            * (2093282773)
                                                            / (4)
                                                         + (611490543);
                                                   } else {
                                                      var17 = -648190392;
                                                      var17 = oF.ac(var17, -1890197138);
                                                   }
                                                   break;
                                                case 448401063:
                                                   var22[var24] = (Integer)var11.get(var24);
                                                   var24++;
                                                   var17 = -1257860516;
                                                   var17 = oF.ad(var17, 696857721);
                                                   break;
                                                case 448401064:
                                                   int[] var25 = sR.j(var6, var7, var8, var22, var2, var3);
                                                   if (var25 == null) {
                                                      var17 = 1062167646 * (816305367) + 199120862
                                                         ^ 613863030;
                                                   } else {
                                                      var17 = (
                                                               Math.max(
                                                                     -1139747425 - 1314033064,
                                                                     390940067
                                                                  )
                                                                  ^ 1065139227
                                                            )
                                                            * (-72422393)
                                                         ^ -1969764400;
                                                   }

                                                   while (true) {
                                                      switch (var17) {
                                                         case 728609956:
                                                            int var15 = 0;
                                                            var17 = 605997371;
                                                            var17 = oF.ae(var17, -1174499163);

                                                            while (true) {
                                                               switch (var17) {
                                                                  case 1850476163:
                                                                     dj.d(Long.parseUnsignedLong("3g7l4oqs90fek", 32) ^ 4043850688832224724L);
                                                                     ei.a();
                                                                     var17 = (911309514 ^ 1484339428 ^ -256822721)
                                                                        - (-574267348);
                                                                     break;
                                                                  case 1850476164:
                                                                     var15 = 0;
                                                                     var17 = -1726918441;
                                                                     var17 = oF.ah(var17, -681177288);
                                                                     break;
                                                                  case 1850476165:
                                                                  default:
                                                                     if (var15 < var4) {
                                                                        var17 = (-1188449023) * (9832907)
                                                                              - 1539318385
                                                                           ^ -1878431524;
                                                                     } else {
                                                                        var17 = 55787112;
                                                                        var17 = oF.af(var17, -1088495224);
                                                                     }
                                                                     break;
                                                                  case 1850476166:
                                                                     var5[var15].a = var25[(2) * var15];
                                                                     var5[var15].b = var25[(2) * var15
                                                                        + 1];
                                                                     var15++;
                                                                     var17 = 605997371;
                                                                     var17 = oF.ag(var17, 913859894);
                                                                     break;
                                                                  case 1850476167:
                                                                     if (var15 < var20) {
                                                                        var17 = -2038948389;
                                                                        var17 = oF.ai(var17, 1881058003);
                                                                     } else {
                                                                        var17 = Math.max(
                                                                              (-7839915) * (-1866851099)
                                                                                 + (-1116872219)
                                                                                 + 2107090170,
                                                                              184845937
                                                                           )
                                                                           - -1665630232;
                                                                     }
                                                                     break;
                                                                  case 1850476168:
                                                                     int var16 = (2) * (var4 + var15);
                                                                     this.c(
                                                                        (String)var18.get(var15),
                                                                        var25[var16],
                                                                        var25[var16 + (1)],
                                                                        (boolean)(0)
                                                                     );
                                                                     var15++;
                                                                     var17 = -1726918441
                                                                              * (-210011501)
                                                                              * (1373978475)
                                                                           - -834604778
                                                                        ^ 674750234
                                                                        ^ -2091529140;
                                                                     break;
                                                                  case 1850476169:
                                                                     return (boolean)((int)-1773354645L ^ true);
                                                               }
                                                            }
                                                         case 728609957:
                                                            ln.a();
                                                            var17 = (-1826158069)
                                                               + -1144632485
                                                               - 2011673906
                                                               + 48582413
                                                               + (-911047160);
                                                            break;
                                                         case 728609958:
                                                         default:
                                                            return (boolean)((int)-1149078930L ^ true);
                                                      }
                                                   }
                                             }
                                          }
                                       case 721370622:
                                          dX.a();
                                          return sk.c(1, 0, 0);
                                    }
                                 case -265419395:
                                    ProxyType.values();
                                    ab.a();
                                 case -265419396:
                                    Entry var13 = (Entry)var12.next();
                                    if (this.h.containsKey(var13.getKey())) {
                                       var17 = (-664375006 ^ 635311182 ^ 1283475212)
                                             - 1033024847
                                          ^ -1963956003
                                          ^ -1358146593;
                                    } else {
                                       var17 = -1235761926;
                                       var17 = oF.Z(var17, -1910325922);
                                    }

                                    switch (var17) {
                                       case 1448695315:
                                       default:
                                          var17 = 375832161 / (8) / 5
                                             - (1722942347)
                                             + (1448127145);
                                          break;
                                       case 1448695316:
                                          Integer var14 = (Integer)var13.getValue();
                                          if (var14 == null) {
                                             var17 = (1383723465) * 251016603 * (1898176603)
                                                   - (-1363150500)
                                                   + -729072433
                                                ^ -1423070213;
                                          } else {
                                             var17 = -132448385;
                                             var17 = oF.aa(var17, 1945964391);
                                          }

                                          switch (var17) {
                                             case -1100818961:
                                             default:
                                                return (boolean)((int)1808491548L ^ true);
                                             case -1100818960:
                                                throw null;
                                             case -1100818959:
                                                var18.add((String)var13.getKey());
                                                var11.add(var14);
                                                var17 = 375832161;
                                                var17 = oF.ab(var17, -1922423168);
                                                continue;
                                          }
                                       case 1448695317:
                                          jA.e(
                                             Float.intBitsToFloat(1073741824),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("98uj4t1skhum5", 32) ^ -6085940996807787835L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("4iurji7hiovje", 32) ^ 5294952857322946158L)
                                          );
                                          aX.k(
                                             Float.intBitsToFloat(1056964608),
                                             Float.intBitsToFloat(1120403456),
                                             Float.intBitsToFloat(0)
                                          );
                                          return (boolean)(0);
                                    }
                              }
                           }
                     }

                     while (true) {
                        switch (var17) {
                           case -66044208:
                              Integer var23 = var1.getOrDefault(var19.getKey(), 25);
                              if (var23 == null) {
                                 var17 = (1047270162) / 2 - (357646894) ^ 1869919441;
                              } else {
                                 var17 = -870441355;
                                 var17 = oF.U(var17, -1112255890);
                              }

                              switch (var17) {
                                 case 1720742794:
                                 default:
                                    return (boolean)((int)-1167417848L ^ true);
                                 case 1720742795:
                                    var8[var9] = var23;
                                    var17 = 1528338087;
                                    var17 = oF.V(var17, -1014745641);
                                    continue;
                                 case 1720742796:
                                    eN.a();
                                    return (boolean)(1);
                              }
                           case -66044207:
                              throw null;
                           case -66044206:
                           default:
                              var8[var9] = 25;
                              var17 = 1528338087;
                              var17 = oF.T(var17, -704378515);
                              break;
                           case -66044205:
                              var9++;
                              var17 = 281765191;
                              var17 = oF.W(var17, 937885595);
                              continue label169;
                        }
                     }
                  }
               case 1251535317:
               default:
                  return (boolean)((int)1513473825L ^ true);
            }
      }
   }

   public int o(hd var1, int var2) {
      int var10 = 911887050;
      var10 = oF.bz(var10, 1141996357);
      int var3;
      switch (var10) {
         case 799108461:
         default:
            var3 = this.h.size();
            if (var1 != null) {
               var10 = 616797531;
               var10 = oF.bl(var10, 1763294820);
            } else {
               var10 = 8881327;
               var10 = oF.bk(var10, 1514892586);
            }
            break;
         case 799108462:
            throw null;
      }

      label116:
      while (true) {
         int[] var4;
         int[] var5;
         int var6;
         int var7;
         Iterator var8;
         switch (var10) {
            case 1174935803:
               int var11 = w(var2);
               Iterator var12 = this.h.values().iterator();
               var10 = -780050539;
               var10 = oF.bu(var10, 2102696112);

               label100:
               while (true) {
                  switch (var10) {
                     case -1382775972:
                        sk.o(1, -1);
                        GrimCombatCoordinator.abortEmergencyMainhandBridge(Long.parseUnsignedLong("3sjorpvv1o8ui", 32) ^ 4489837933647111123L);
                        var10 = (71690947) / 4 + -1759617441;
                        break;
                     case -1382775971:
                        hd var13 = (hd)var12.next();
                        if (var13 == var1) {
                           var10 = Math.max(
                                 -780050539 / 5 / (12), 1754922520
                              )
                              + 1157268807;
                           break;
                        } else {
                           var10 = 1316761360;
                           var10 = oF.bw(var10, -1347683292);

                           while (true) {
                              switch (var10) {
                                 case 1448568901:
                                 default:
                                    if (var13.b <= var1.b) {
                                       var10 = -959978067;
                                       var10 = oF.bx(var10, 2110285824);
                                    } else {
                                       var10 = (-754474244 + (479619474)) / 12
                                          - (-1471473469);
                                    }
                                    break;
                                 case 1448568902:
                                    var11 = Math.min(var11, var13.b - (6));
                                    var10 = -1663183976;
                                    var10 = oF.by(var10, 155371500);
                                    break;
                                 case 1448568903:
                                    vE.h(32, 1, 1);
                                 case 1448568904:
                                    var10 = Math.max(
                                          -780050539 / (5) / 12, 1754922520
                                       )
                                       + 1157268807;
                                    continue label100;
                                 case 1448568905:
                                    if (g(var1, var13)) {
                                       var10 = Math.max(
                                                -626490102 / (14) * -1941506319,
                                                34485465
                                             )
                                             - -2019786475
                                          ^ -1688516472;
                                    } else {
                                       var10 = Math.max(-1663183976, -1793705284) * (766691003)
                                          ^ 1050910710
                                          ^ -1751787596;
                                    }
                                    break;
                                 case 1448568906:
                                    var10 = Math.max(
                                          (-780050539) / (5) / (12),
                                          1754922520
                                       )
                                       + 1157268807;
                                    continue label100;
                              }
                           }
                        }
                     case -1382775970:
                        return var11;
                     case -1382775969:
                     default:
                        if (var12.hasNext()) {
                           var10 = Math.max(
                                 348729734 - 1962897607,
                                 823108626
                              )
                              - -1697840421
                              - (-391242278);
                        } else {
                           var10 = -1529568254;
                           var10 = oF.bv(var10, 2096202824);
                        }
                  }
               }
            case 1174935804:
               return y(0, 1000, -1);
            case 1174935805:
            default:
               if (var3 <= (16384)) {
                  var10 = 1690587375;
                  var10 = oF.bn(var10, 688801373);
               } else {
                  var10 = 8881327;
                  var10 = oF.bm(var10, -217478946);
               }
               continue;
            case 1174935806:
               if (sR.a()) {
                  var10 = -31358626;
                  var10 = oF.bp(var10, -539480638);
               } else {
                  var10 = 8881327;
                  var10 = oF.bo(var10, 1239765684);
               }
               continue;
            case 1174935807:
               var4 = new int[var3];
               var5 = new int[var3];
               var6 = -1;
               var7 = 0;
               var8 = this.h.values().iterator();
               var10 = -1276671853;
               var10 = oF.bq(var10, -1806547748);
         }

         label114:
         while (true) {
            hd var9;
            switch (var10) {
               case -1338411676:
                  var9 = (hd)var8.next();
                  if (var9 == var1) {
                     var10 = -222617445;
                     var10 = oF.br(var10, -674672754);
                  } else {
                     var10 = Math.max(-368004394, -624701930)
                           * (1156681327)
                           * 953788393
                        - 434154960;
                  }
                  break;
               case -1338411675:
               default:
                  if (var8.hasNext()) {
                     var10 = (
                           (322963339 - (-1571456426)) * (-2029424625)
                              ^ -1136916138
                        )
                        - (-383448599);
                  } else {
                     var10 = 462235840 / 4 ^ -1227210921;
                  }
                  continue;
               case -1338411674:
                  p.a();
                  ob.q(
                     3,
                     2,
                     2,
                     0,
                     0,
                     -4,
                     1
                  );
                  return rp.q(
                     (boolean)(1),
                     (boolean)((int)1276819315L ^ true),
                     (boolean)((int)1959284467L ^ true),
                     -2,
                     0,
                     (boolean)((int)-934962513L ^ true),
                     (boolean)((int)-1101008308L ^ true)
                  );
               case -1338411673:
                  int[] var14 = sR.k(var6, var1.a, var1.b, var4, var5, var2);
                  if (var14 != null) {
                     var10 = (592854133) * -611126589
                        - -929243628
                        - 1118059141;

                     while (true) {
                        switch (var10) {
                           case -162558330:
                           default:
                              return var14[0];
                           case -162558329:
                              iO.p(
                                 (boolean)(0),
                                 Long.parseUnsignedLong("du932npj1lacp", 32) ^ -2367658934193706599L,
                                 Long.parseUnsignedLong("7hngum5a34bht", 32) ^ 8709432476351737407L
                              );
                              az.c(256);
                              var10 = -609354131;
                              var10 = oF.bj(var10, 1369692852);
                        }
                     }
                  }

                  var10 = 8881327 / 2 + (1170495140);
                  continue label116;
            }

            while (true) {
               switch (var10) {
                  case 2128494088:
                     return y(0, 1000, -1);
                  case 2128494089:
                  default:
                     var6 = var7;
                     var10 = -368004394;
                     var10 = oF.bs(var10, 455256386);
                     break;
                  case 2128494090:
                     var4[var7] = var9.a;
                     var5[var7] = var9.b;
                     var7++;
                     var10 = -1276671853;
                     var10 = oF.bt(var10, -1583647098);
                     continue label114;
               }
            }
         }
      }
   }

   private int p(Map<String, Integer> var1, int var2, int var3, int var4) {
      int var7 = (231534550) / (4) + (-960302187);

      while (true) {
         switch (var7) {
            case -902418550:
            default:
               int var5 = w(var4) - (38);
               int var6 = var5;
               var7 = ((-727522422) - 1026895222) * (-1770428511) - (660223220)
                  ^ 1024936758;

               while (true) {
                  switch (var7) {
                     case 1028395666:
                        if (this.q(var1, var2, var3, var4, var6)) {
                           var7 = Math.max(
                                 (74810994) / (9) / (4),
                                 -2005258613
                              )
                              - -1026317585;
                        } else {
                           var7 = Math.max(
                                 Math.max(1922287099, 2069237164)
                                    / 10
                                    / 13,
                                 -524673090
                              )
                              + 1012478461;
                        }
                        break;
                     case 1028395667:
                        vR.h(Double.longBitsToDouble(Long.parseUnsignedLong("f6dmjac8v1d1o", 32) ^ -5533002738441341896L), 1);
                        BuildRepairBridge.clientHookInstalled();
                     case 1028395670:
                     default:
                        if (var6 > 25) {
                           var7 = (-2115718212 ^ -417981512 ^ 1142019180)
                                 / (12)
                              - -782862177
                              + (196755667);
                        } else {
                           var7 = -2053751242;
                           var7 = oF.bP(var7, -861173177);
                        }
                        break;
                     case 1028395668:
                        return var6;
                     case 1028395669:
                        var6--;
                        var7 = -727522422;
                        var7 = oF.bQ(var7, -1172774915);
                        break;
                     case 1028395671:
                        return 25;
                  }
               }
            case -902418549:
               iD.l(31, 10, (boolean)((int)1208766684L ^ true));
               br.p(2, 4);
               var7 = 328466639;
               var7 = oF.bO(var7, 1446975152);
         }
      }
   }

   private boolean q(Map<String, Integer> var1, int var2, int var3, int var4, int var5) {
      int var11 = Math.max(1186770729, -1999431440) - -1538782526;
      switch (var11) {
         case -1569414041:
         default:
            int[] var6 = this.t(var2, var3, var1, var4);
            Iterator var7 = var1.entrySet().iterator();
            var11 = 1583867747 * 1890208327 + (-1642412483);

            label45:
            while (true) {
               Entry var8;
               switch (var11) {
                  case -846425934:
                  default:
                     if (var7.hasNext()) {
                        var11 = -1778116418;
                        var11 = oF.bI(var11, -1450339272);
                     } else {
                        var11 = -606320514;
                        var11 = oF.bH(var11, -639289219);
                     }
                     continue;
                  case -846425933:
                     var8 = (Entry)var7.next();
                     if (this.h.containsKey(var8.getKey())) {
                        var11 = Math.max(
                              Math.max(-1475354427 * 1344157585, -569008705),
                              -1850686700
                           )
                           ^ 973942260;
                     } else {
                        var11 = 1004574097;
                        var11 = oF.bJ(var11, 1145540967);
                     }
                     break;
                  case -846425932:
                     cw.f(
                        1,
                        16,
                        2,
                        2,
                        2,
                        Double.longBitsToDouble(Long.parseUnsignedLong("6hgfbj3re3ab8", 32) ^ 6283061997368093032L),
                        1
                     );
                     ua.d(
                        Double.longBitsToDouble(Long.parseUnsignedLong("74hjkoti6nfq0", 32) ^ -3623580450440888512L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5vd4iflmiq4bc", 32) ^ 6896297996811309420L),
                        (boolean)(1)
                     );
                     return (boolean)(1);
                  case -846425931:
                     return (boolean)(1);
               }

               while (true) {
                  switch (var11) {
                     case -468144054:
                        hP.h(
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(1073741824),
                           (boolean)((int)377696168L ^ true)
                        );
                        PathManagerFactory.isPathing();
                        var11 = Math.max((82226450) - (691389292), -1209608174)
                           - (667469505);
                        break;
                     case -468144053:
                     default:
                        var11 = 1583867747;
                        var11 = oF.bK(var11, 1925410134);
                        continue label45;
                     case -468144052:
                        int var9 = Math.min((Integer)var8.getValue(), var5);
                        int var10 = G(var6, var9, var4);
                        if (var10 < 0) {
                           var11 = Math.max(
                                 225660754 / 10 ^ 756074547,
                                 -642966694
                              )
                              ^ -1534036037;
                        } else {
                           var11 = Math.max(
                                 Math.max(1401245141, -1031760849) / (6),
                                 -1628696599
                              )
                              ^ -2060228660;
                        }

                        switch (var11) {
                           case -1999049934:
                              nQ.y(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("d56hecd2klab3", 32) ^ 7884165101564635491L),
                                 -5,
                                 -8886,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5oihmfeepbjn9", 32) ^ 7186116059975765737L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6fopfgphe23u5", 32) ^ 2874193241423548357L),
                                 15
                              );
                           case -1999049933:
                           default:
                              return (boolean)((int)-1201689470L ^ true);
                           case -1999049932:
                              var6[var10] += var9 + 6;
                              var11 = 1583867747;
                              var11 = oF.bL(var11, 208804309);
                              continue label45;
                        }
                  }
               }
            }
         case -1569414040:
            throw null;
      }
   }

   private int r(Map<String, Integer> var1, int var2, int var3) {
      int var6 = 832629954;
      var6 = oF.aO(var6, 1546041496);
      switch (var6) {
         case 1332566349:
            throw null;
         case 1332566350:
         default:
            int var4 = C(var2);
            int var5 = 1;
            var6 = 8595740;
            var6 = oF.aM(var6, 262030158);

            while (true) {
               switch (var6) {
                  case -1848422817:
                     var5++;
                     var6 = ((8595740) - (-470377246)) * (803403119)
                        - 2052925331
                        - (1210571058);
                     break;
                  case -1848422816:
                     return var4;
                  case -1848422815:
                  default:
                     if (var5 < var4) {
                        var6 = (121107892 * (-989411983) - (1787634457))
                              / (15)
                              / (12)
                           ^ -1846262225;
                     } else {
                        var6 = (
                                 ((-1585467199) - -2063104934 ^ -1447381110)
                                    + (1415681976)
                              )
                              / (5)
                           + (-1882451751);
                     }
                     break;
                  case -1848422814:
                     fI.l(
                        (boolean)((int)-1246203166L ^ true),
                        (boolean)(1),
                        Long.parseUnsignedLong("49bhvs5ho0s9l", 32) ^ 4948963277796307252L,
                        Long.parseUnsignedLong("bf3ab048ei3la", 32) ^ -5220433925101777598L,
                        Long.parseUnsignedLong("3jn860m67dn8j", 32) ^ 4169495450916150552L
                     );
                     ThudamBridge.pose(-1);
                     var6 = 1369469071 / (9)
                        - -1505591028
                        - 129863704;
                     break;
                  case -1848422813:
                     return var5;
                  case -1848422812:
                     if (this.s(var1, var5, var2, var3)) {
                        var6 = -173341994;
                        var6 = oF.aN(var6, -1566857724);
                     } else {
                        var6 = ((1603334690) - 1075351078) * (-1973132143)
                           ^ 1367105507;
                     }
               }
            }
      }
   }

   private boolean s(Map<String, Integer> var1, int var2, int var3, int var4) {
      int var10 = -56767993 + -1707355309 + -1271733852;
      switch (var10) {
         case 1259110142:
         default:
            int[] var5 = this.t(var2, D(var3, var2), var1, var4);
            Iterator var6 = var1.entrySet().iterator();
            var10 = 1594322469 / (2) * (1735049071)
               - (940726890)
               - 1144987279;

            while (true) {
               switch (var10) {
                  case 1859474902:
                     Entry var7 = (Entry)var6.next();
                     if (this.h.containsKey(var7.getKey())) {
                        var10 = -279566217 - 1910582253 + 1575037116;
                     } else {
                        var10 = (-19458377 - (-1900680919) - (1477962543))
                              * (-701415997)
                           + (961082343);
                     }

                     switch (var10) {
                        case -615111355:
                           rO.a();
                        case -615111356:
                           int var8 = (Integer)var7.getValue();
                           int var9 = G(var5, var8, var4);
                           if (var9 < 0) {
                              var10 = (1587086624)
                                 + 632869407
                                 - 936111302
                                 + -101359136;
                           } else {
                              var10 = 1513365067;
                              var10 = oF.bh(var10, 1793274952);
                           }

                           switch (var10) {
                              case 1182485593:
                              default:
                                 return (boolean)(0);
                              case 1182485594:
                                 var5[var9] += var8 + 6;
                                 var10 = 1594322469;
                                 var10 = oF.bi(var10, 166449258);
                                 continue;
                              case 1182485595:
                                 eJ.l(Float.intBitsToFloat(1073741824));
                                 return (boolean)((int)28430947L ^ true);
                           }
                        case -615111354:
                        default:
                           var10 = 1594322469;
                           var10 = oF.bg(var10, -43301347);
                           continue;
                     }
                  case 1859474903:
                     kN.r(1);
                  case 1859474901:
                  default:
                     if (var6.hasNext()) {
                        var10 = (
                              986161325 * 1568889251 * (1249676807) ^ -1500676099
                           )
                           - (1658872342);
                     } else {
                        var10 = -921275614;
                        var10 = oF.bf(var10, 1654605595);
                     }
                     break;
                  case 1859474904:
                     return (boolean)(1);
               }
            }
         case 1259110143:
            throw null;
      }
   }

   private int[] t(int var1, int var2, Map<String, Integer> var3, int var4) {
      int var11 = -1133155598;
      var11 = oF.w(var11, -1887755687);
      switch (var11) {
         case -434512440:
         default:
            int[] var5 = new int[var1];
            Arrays.fill(var5, 38);
            Iterator var6 = this.h.entrySet().iterator();
            var11 = 367233215;
            var11 = oF.r(var11, -70705311);

            while (true) {
               switch (var11) {
                  case -1640133582:
                     return var5;
                  case -1640133581:
                     kk.d(
                        Double.longBitsToDouble(Long.parseUnsignedLong("92jmmoi6npd8o", 32) ^ 3363862111368033560L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("fe2i0n15pb8ac", 32) ^ -3964785361660042932L),
                        1,
                        6,
                        2,
                        0
                     );
                  case -1640133583:
                     Entry var7 = (Entry)var6.next();
                     hd var8 = (hd)var7.getValue();
                     if (var8.c) {
                        var11 = 469108775 + (1270520275) + (1754893604);
                     } else {
                        var11 = 556756962;
                        var11 = oF.t(var11, 70190098);
                     }

                     int var10000;
                     switch (var11) {
                        case -800444642:
                        default:
                           var10000 = 25;
                           var11 = (
                                 Math.max((1299733147) * 1811505077, -931687317)
                                    ^ -24389339
                                    ^ 1067716808
                              )
                              + 1316834766;
                           break;
                        case -800444641:
                           var10000 = var3.getOrDefault(var7.getKey(), 25);
                           var11 = 1299733147;
                           var11 = oF.u(var11, -2041355396);
                           break;
                        case -800444640:
                           throw null;
                     }

                     switch (var11) {
                        case -422401209:
                           return cw.g(
                              -1,
                              11,
                              5,
                              0,
                              1,
                              Double.longBitsToDouble(Long.parseUnsignedLong("edddpkudricq2", 32) ^ -2786116664935500990L),
                              6
                           );
                        case -422401208:
                        default:
                           int var9 = var10000;
                           int var10 = F(var8.a, var1, var2);
                           var5[var10] = Math.max(var5[var10], var8.b + B(var9, var8.b, var4) + 6);
                           var11 = 367233215;
                           var11 = oF.v(var11, 1521447803);
                           continue;
                     }
                  case -1640133580:
                  default:
                     if (var6.hasNext()) {
                        var11 = ((-233154047) / 7 - (-1249225011))
                              * (-623912343)
                           ^ -335584309;
                     } else {
                        var11 = -1819225162;
                        var11 = oF.s(var11, 1182456695);
                     }
               }
            }
         case -434512439:
            throw null;
      }
   }

   public static int u(int var0, int var1) {
      int var3 = ((-325468804) - (-1453119365) + (807126112)) / (13)
         ^ -894971543;
      switch (var3) {
         case -1032248761:
         default:
            int[] var2 = sR.l(
               var0,
               32,
               1,
               1,
               0,
               (boolean)(0),
               25,
               var1,
               79
            );
            if (var2 != null) {
               var3 = -462966047;
               var3 = oF.ax(var3, 1706655239);
            } else {
               var3 = -835225667;
               var3 = oF.aw(var3, -1176556832);
            }

            switch (var3) {
               case -1797597453:
               default:
                  return var2[0];
               case -1797597452:
                  break;
               case -1797597451:
                  return Math.max(0, Math.min(var0, var1 - (128)));
            }
         case -1032248762:
            return 897;
      }
   }

   public static int v(int var0, int var1) {
      int var3 = 1900357476 + (-1530783374)
         ^ 484369641
         ^ -909813326;

      while (true) {
         switch (var3) {
            case -1021510259:
            default:
               int[] var2 = sR.l(
                  0,
                  var0,
                  1,
                  1,
                  0,
                  (boolean)(0),
                  25,
                  128,
                  var1
               );
               if (var2 != null) {
                  var3 = 1838162120;
                  var3 = oF.bN(var3, -1478914010);
               } else {
                  var3 = ((-278142021) + (-532309578)) / (4) * 89812243
                     - (1611733992);
               }

               switch (var3) {
                  case -1228500738:
                     nA.a();
                     ol.i(
                        Double.longBitsToDouble(Long.parseUnsignedLong("aopnuj4kuj7tc", 32) ^ -6023847517774831700L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e8c7fbh3t4kvr", 32) ^ -6599480599313755141L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("22hj896jkmvgi", 32) ^ -7010301104406954478L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eeogus9c2knm5", 32) ^ -1773821345739940155L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4simb7f77tdj", 32) ^ 4432199927270208947L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e1htbm5rvmmub", 32) ^ -6854008379170661429L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ddf7u3cem2u48", 32) ^ 7587718864622942344L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("as9u7v5n8o5m4", 32) ^ -7942159543729121596L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("bas98j9401o90", 32) ^ -5372468237378199264L)
                     );
                  case -1228500736:
                  default:
                     return var2[1];
                  case -1228500737:
                     return Math.max(32, Math.min(var0, var1 - (22) - 25));
               }
            case -1021510258:
               ap.a();
               ob.p(
                  0,
                  1,
                  16,
                  -1,
                  -1
               );
               var3 = 1454200926;
               var3 = oF.bM(var3, 801299567);
         }
      }
   }

   public static int w(int var0) {
      int var2 = 1705402888;
      var2 = oF.aR(var2, 381938867);
      int[] var1;
      switch (var2) {
         case -1725448671:
            gQ.o(2);
         case -1725448672:
         default:
            var1 = sR.l(
               0,
               32,
               1,
               1,
               0,
               (boolean)((int)1590967236L ^ true),
               25,
               128,
               var0
            );
            if (var1 != null) {
               var2 = 1288975804;
               var2 = oF.aQ(var2, -161504435);
            } else {
               var2 = ((1512324217 + (-762533543) ^ -1557508654) + 709224694)
                     * 110978611
                  ^ 1491477581;
            }
      }

      while (true) {
         switch (var2) {
            case 1958396238:
               J.C(1, 256, 0);
               pq.c(Double.longBitsToDouble(Long.parseUnsignedLong("d11tgm3d0ea2k", 32) ^ 8032082734057203796L));
               var2 = -992333929;
               var2 = oF.aP(var2, 318950456);
               break;
            case 1958396239:
               return var0 - (22);
            case 1958396240:
            default:
               return var1[2];
         }
      }
   }

   public static int x(int var0, int var1) {
      int var3 = Math.max(-2131073602 - 1020197083 + 1095165401, 1499547322)
            / (8)
         ^ 1963293964;
      switch (var3) {
         case 2116638170:
            return -2;
         case 2116638171:
         default:
            int[] var2 = sR.l(
               0,
               32,
               var0,
               var1,
               0,
               (boolean)(0),
               25,
               128,
               79
            );
            if (var2 != null) {
               var3 = (450358880 * (-271634769) - (1922779121))
                     / 14
                  + 1190926190;
            } else {
               var3 = 1477849688;
               var3 = oF.a(var3, 967640664);
            }

            switch (var3) {
               case 1214247270:
                  throw null;
               case 1214247271:
                  return Math.max(1, var0) * var1;
               case 1214247272:
               default:
                  return var2[3];
            }
      }
   }

   public static int y(int var0, int var1, int var2) {
      int var4 = 595709765;
      var4 = oF.aS(var4, -1312897466);
      switch (var4) {
         case 1227344510:
            jT.q(-11061, -6257, 10);
            return 7;
         case 1227344511:
         default:
            int[] var3 = sR.l(
               0,
               var1 - (25),
               1,
               var0,
               0,
               (boolean)(0),
               25,
               128,
               var2
            );
            if (var3 != null) {
               var4 = Math.max(1399477334 - (421423764), -193355907)
                     / 15
                     / (14)
                  ^ -1423334356;
            } else {
               var4 = Math.max((37972894) * (-1573753129), -1495141311)
                     + 756022772
                     - -757751877
                  ^ -1835198671;
            }

            switch (var4) {
               case -1418808104:
                  throw null;
               case -1418808103:
               default:
                  return var3[4];
               case -1418808102:
                  return Math.max(0, Math.min(var0, w(var2) - var1));
            }
      }
   }

   public static int z(int var0, int var1, int var2) {
      int var5 = 163964255;
      var5 = oF.bG(var5, -1948357901);
      int[] var3;
      switch (var5) {
         case 1682187063:
            return 10;
         case 1682187064:
         default:
            var3 = sR.l(
               0,
               32,
               1,
               var1,
               var0,
               (boolean)((int)-1042601921L ^ true),
               25,
               128,
               57 + var2 + 22
            );
            if (var3 != null) {
               var5 = 368571726;
               var5 = oF.bB(var5, -1268202134);
            } else {
               var5 = 522479080;
               var5 = oF.bA(var5, -38949230);
            }
      }

      while (true) {
         switch (var5) {
            case -1632836089:
               if (var2 <= var1) {
                  var5 = -2139785163;
                  var5 = oF.bE(var5, -1256146083);
               } else {
                  var5 = Math.max(
                        522479080 * (1234941763) / 9 ^ 1716869502,
                        -290068740
                     )
                     + (940908646);
               }
               break;
            case -1632836088:
               if ((57) + var2 + (22) > 0) {
                  var5 = 534277215;
                  var5 = oF.bF(var5, -206124047);
               } else {
                  var5 = Math.max(
                        522479080 * 1234941763 / (9) ^ 1716869502,
                        -290068740
                     )
                     + 940908646;
               }
               break;
            case -1632836087:
               return 2;
            case -1632836086:
               return var3[5];
            case -1632836085:
               int var4 = Math.max(0, var1 - var2);
               return Math.max(0, Math.min(var0, var4));
            case -1632836084:
               if (var2 >= 0) {
                  var5 = -1231588013;
                  var5 = oF.bD(var5, 769570584);
               } else {
                  var5 = 522479080;
                  var5 = oF.bC(var5, -1704612471);
               }
               break;
            case -1632836083:
            default:
               if (var1 >= 0) {
                  var5 = Math.max(395395215, -1311647437) + (-2028231299);
               } else {
                  var5 = Math.max(
                        (522479080) * 1234941763 / 9 ^ 1716869502,
                        -290068740
                     )
                     + 940908646;
               }
         }
      }
   }

   public static int A(boolean var0, int var1) {
      int var3 = Math.max(1415715967, 1994493638) * 720883907 / 5
         ^ 1610313167;

      while (true) {
         switch (var3) {
            case 1560537951:
            default:
               int[] var2 = sR.l(
                  0,
                  32,
                  1,
                  var1,
                  0,
                  var0,
                  25,
                  128,
                  57 + var1 + (22)
               );
               if (var2 != null) {
                  var3 = Math.max(
                           (-1038472381) * (1733490489) - (-524084738), -307183999
                        )
                        - -581315337
                     ^ 2122092616;
               } else {
                  var3 = -212997265;
                  var3 = oF.bU(var3, 354614310);
               }

               while (true) {
                  int var10000;
                  switch (var3) {
                     case -141113410:
                     default:
                        if (var1 >= 0) {
                           var3 = -2096085974 - 216045204 + -153075424 - 1970874101;
                        } else {
                           var3 = -212997265;
                           var3 = oF.bV(var3, -1603784807);
                        }
                        continue;
                     case -141113409:
                        if (var0) {
                           var3 = (464491991) * (1323565835) + -1388784223
                              ^ 362220830;
                        } else {
                           var3 = -439612640;
                           var3 = oF.bX(var3, 1781058853);
                        }
                        continue;
                     case -141113408:
                        var10000 = 25;
                        var3 = Math.max(697885838, -1255425404) - (999099667);
                        break;
                     case -141113407:
                        if ((57) + var1 + 22 > 0) {
                           var3 = (984594098) * (1181829891) - (-2087681447);
                        } else {
                           var3 = -212997265;
                           var3 = oF.bW(var3, 1621376916);
                        }
                        continue;
                     case -141113406:
                        var10000 = 25 + var1;
                        var3 = 697885838;
                        var3 = oF.bY(var3, -2105140005);
                        break;
                     case -141113405:
                        G.h(-1, 127);
                        kz.i(
                           Double.longBitsToDouble(Long.parseUnsignedLong("826tok77djmes", 32) ^ -9143511613346031140L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ajgaf6dpgg4q9", 32) ^ -7628729211397074103L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("can10281eno05", 32) ^ -8837153107077242875L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2i0sqtju0bcjb", 32) ^ 1649332231178924651L)
                        );
                     case -141113411:
                        return var2[6];
                  }

                  switch (var3) {
                     case -301213829:
                     default:
                        return var10000;
                     case -301213828:
                        return 15;
                  }
               }
            case 1560537952:
               nQ.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("97kjuefirqad8", 32) ^ -7795028968784189016L),
                  -7193,
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("dis8gcfn1vki5", 32) ^ -1832665551980211643L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a1bl18turh17g", 32) ^ 2260421391410562288L)
               );
               iQ.o(
                  (boolean)((int)837134959L ^ true),
                  -1,
                  (boolean)((int)668312786L ^ true),
                  64,
                  2
               );
               var3 = -568092275 * 2001439017 + (-1775532678);
         }
      }
   }

   public static int B(int var0, int var1, int var2) {
      int var4 = 1077468266;
      var4 = oF.d(var4, 334299153);

      while (true) {
         switch (var4) {
            case 1709235526:
               FluidWork.Found.values();
               pK.f(1, Float.intBitsToFloat(-1090519040));
               var4 = Math.max(-370929128 ^ -1113967178, 355895291) / 14
                  ^ 1543904226;
               break;
            case 1709235527:
            default:
               int[] var3 = sR.l(
                  0,
                  var1,
                  1,
                  1,
                  0,
                  (boolean)(0),
                  var0,
                  128,
                  var2
               );
               if (var3 != null) {
                  var4 = -1728914094 / 6 / 3
                     + 1979958669;
               } else {
                  var4 = 1216095491;
                  var4 = oF.c(var4, -1895274885);
               }

               while (true) {
                  switch (var4) {
                     case 1883907886:
                     default:
                        return var3[7];
                     case 1883907887:
                        gn.d(
                           -1,
                           0,
                           (boolean)(0),
                           (boolean)(1),
                           (boolean)(1),
                           (boolean)(1),
                           (boolean)(0),
                           (boolean)(0),
                           (boolean)(0),
                           (boolean)(0)
                        );
                        var4 = 1807448107;
                        var4 = oF.b(var4, -1845474919);
                        break;
                     case 1883907888:
                        return Math.max(25, Math.min(var0, w(var2) - var1));
                  }
               }
         }
      }
   }

   private static int C(int var0) {
      return Math.max(
         1, (var0 - 12 + (6)) / 134
      );
   }

   private static int D(int var0, int var1) {
      int var2 = var1 * (128) + (var1 - (1)) * (6);
      return Math.max(6, (var0 - var2) / 2);
   }

   private static int E(int var0, int var1) {
      return var1 + var0 * (134);
   }

   private static int F(int var0, int var1, int var2) {
      int var3 = (var0 - var2 + (67)) / 134;
      return Math.max(0, Math.min(var3, var1 - (1)));
   }

   private static int G(int[] var0, int var1, int var2) {
      int var4 = -941895854;
      var4 = oF.bT(var4, 199710032);
      switch (var4) {
         case -1986716219:
            oV.j(-1, 8);
            return my.F(
               7,
               8,
               1,
               -8608,
               12,
               1,
               -8
            );
         case -1986716218:
         default:
            int var3 = 0;
            var4 = ((1604180029) + 1503056391 ^ -255512500) + 1065334018;

            while (true) {
               switch (var4) {
                  case -1989062904:
                     if (w(var2) - var0[var3] >= var1) {
                        var4 = -362034917
                              / 12
                              / 9
                              / (3)
                              / (2)
                           + (-1988504205);
                     } else {
                        var4 = (13315816 + -1002402963 ^ 1468960473)
                           + 236325251
                           + -388624130;
                     }
                     break;
                  case -1989062903:
                     return -1;
                  case -1989062902:
                  default:
                     if (var3 < var0.length) {
                        var4 = 1408705222;
                        var4 = oF.bR(var4, -839533859);
                     } else {
                        var4 = ((-1601205805) + (1310657159) ^ 1419257717)
                              / (8)
                              * (-1930309655)
                           - 1802128845;
                     }
                     break;
                  case -1989062901:
                     throw null;
                  case -1989062900:
                     return var3;
                  case -1989062899:
                     var3++;
                     var4 = 1604180029;
                     var4 = oF.bS(var4, -1938967532);
               }
            }
      }
   }

   private static int H(int[] var0) {
      int var3 = -1098958456;
      var3 = oF.av(var3, 335516282);
      switch (var3) {
         case 1534642593:
            fg.x(10);
            py.B(2, -7);
         case 1534642592:
         default:
            int var1 = 0;
            int var2 = 1;
            var3 = Math.max(-308738386 ^ 792361612, -1487388145) + (-1799219938)
               ^ 978883149;

            while (true) {
               switch (var3) {
                  case 1832715017:
                     ct.z(
                        1,
                        1,
                        2,
                        10,
                        -1,
                        1,
                        2,
                        -1,
                        15
                     );
                     ey.c(1, -7427, Float.intBitsToFloat(1065353216));
                     return gn.B(100, 0, -1);
                  case 1832715018:
                     if (var0[var2] < var0[var1]) {
                        var3 = (
                                 ((292244369) - (298504279)) * (1238880361)
                                    + (-463652237)
                              )
                              / (10)
                           + 1763896352;
                     } else {
                        var3 = -1944257065 / (2) + -1490123742;
                     }
                     break;
                  case 1832715019:
                     return var1;
                  case 1832715020:
                     var1 = var2;
                     var3 = -1944257065;
                     var3 = oF.au(var3, 2128553983);
                     break;
                  case 1832715021:
                  default:
                     if (var2 < var0.length) {
                        var3 = 1503884627 - -328830391;
                     } else {
                        var3 = -1902623832;
                        var3 = oF.at(var3, -799210382);
                     }
                     break;
                  case 1832715022:
                     var2++;
                     var3 = Math.max(-308738386 ^ 792361612, -1487388145)
                           + -1799219938
                        ^ 978883149;
               }
            }
      }
   }

}
