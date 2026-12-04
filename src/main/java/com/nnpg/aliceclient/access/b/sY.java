package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.ReportOnce;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public final class sY {
   public static final long a = 10000L;
   public static final long b = 10000L;
   public static final long c = 21600000L;
   private static final int d = 1095521347;
   private static final int e = 2000000;
   private static final int f = 8;
   private static final int g = 16000008;
   private static final LongOpenHashSet h = new LongOpenHashSet();
   private static final LongOpenHashSet i = new LongOpenHashSet();
   private static final Map<Path, Long> j = new HashMap<>();
   private static final Map<Path, LongOpenHashSet> k = new HashMap<>();
   private static Path l;
   private static String m;
;
private sY() {
   }

   public static void a(String var0, String var1) {
      int var3 = -20301204;
      var3 = bM.bD(var3, -66639688);

      while (true) {
         switch (var3) {
            case -1705710448:
            default:
               if (var0 != null) {
                  var3 = -263685166;
                  var3 = bM.by(var3, 877453138);
               } else {
                  var3 = -294358737;
                  var3 = bM.bx(var3, -1463621127);
               }
               break;
            case -1705710447:
               sZ.F(2);
               iO.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6vel2840ecpo3", 32) ^ 3439239665522468611L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4si4frv6rgsei", 32) ^ 1037112005593952722L),
                  100,
                  (boolean)((int)2041915862L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("69rdiqh027ctm", 32) ^ 2660979579524723638L)
               );
               return;
            case -1705710446:
               Path var2 = sW.E(var0);
               if (var2.equals(l)) {
                  var3 = 1704058586 / (9) - (-1768777831);
               } else {
                  var3 = -1668125230;
                  var3 = bM.bA(var3, 685195828);
               }

               while (true) {
                  switch (var3) {
                     case 1958117673:
                     default:
                        if (var1.equals(m)) {
                           var3 = 1838457440;
                           var3 = bM.bC(var3, -391133756);
                        } else {
                           var3 = -1668125230;
                           var3 = bM.bB(var3, -72784809);
                        }
                        break;
                     case 1958117674:
                        return;
                     case 1958117675:
                        AutoTotemContract.needsOffhandRefill();
                        return;
                     case 1958117676:
                        b();
                        l = var2;
                        m = var1;
                        return;
                  }
               }
            case -1705710445:
               if (var1 == null) {
                  var3 = (-294358737) - 985190685 - (426161022);
               } else {
                  var3 = -2093699938;
                  var3 = bM.bz(var3, 2030822023);
               }
               break;
            case -1705710444:
               b();
               return;
         }
      }
   }

   public static void b() {
      l = null;
      m = null;
      h.clear();
      i.clear();
      j.clear();
      k.clear();
      n = (boolean)(0);
      p = Long.parseUnsignedLong("5ajf5p9ltp729", 32) ^ 6146821723986369609L;
      q = Long.parseUnsignedLong("732mqurmj5cs2", 32) ^ 8181592427148260226L;
   }

   public static void c(BlockPos var0, boolean var1) {
      int var7 = -28653687;
      var7 = bM.o(var7, -1132621769);

      while (true) {
         switch (var7) {
            case -1206518494:
               long var2 = var0.asLonif (var1) {
                  var7 = -749506894;
                  var7 = bM.d(var7, 1613774101);
               } else {
                  var7 = -346053599;
                  var7 = bM.c(var7, -1463263404);
               }

               int var4;
               label100:
               switch (var7) {
                  case 2118991998:
                     var4 = h.remove(var2);
                     var7 = -437795227;
                     var7 = bM.l(var7, 400862844);
                     break;
                  case 2118991999:
                  default:
                     Boolean var5 = fd.g((boolean)(1), (boolean)(1), h.size());
                     if (var5 != null) {
                        var7 = 1431762683 * (-553057853) - -1632524839;
                     } else {
                        var7 = -1583048431;
                        var7 = bM.e(var7, -765360634);
                     }

                     int var10000;
                     label91:
                     while (true) {
                        switch (var7) {
                           case 223770199:
                              throw null;
                           case 223770200:
                           default:
                              var10000 = var5;
                              var7 = (
                                       Math.max(-830899609, -434807953)
                                          + (164914170)
                                          - (1737616505)
                                    )
                                    / 11
                                 + -343738074;
                              break label91;
                           case 223770201:
                              var10000 = 1;
                              var7 = -830899609;
                              var7 = bM.g(var7, 1462994538);
                              break label91;
                           case 223770202:
                              var10000 = 0;
                              var7 = (
                                       Math.max(-830899609, -434807953)
                                          + (164914170)
                                          - (1737616505)
                                    )
                                    / 11
                                 + (-343738074);
                              break label91;
                           case 223770203:
                              if (h.size() < 2000000) {
                                 var7 = 1183053111;
                                 var7 = bM.f(var7, 828646853);
                              } else {
                                 var7 = Math.max(-1585243452 + -2019844937, 192559265)
                                    - 1697910207
                                    + (-1068983165)
                                    + -1994182629;
                              }
                        }
                     }

                     while (true) {
                        switch (var7) {
                           case -526239010:
                              aX.e(
                                 Float.intBitsToFloat(1065353216),
                                 Float.intBitsToFloat(1073741824),
                                 Float.intBitsToFloat(-1082130432)
                              );
                              SafeWalkBridge.beginMove();
                              var7 = -1458133795;
                              var7 = bM.a(var7, -827479032);
                              break;
                           case -526239009:
                           default:
                              int var6 = var10000;
                              if (var6 != 0) {
                                 var7 = 1878565215;
                                 var7 = bM.h(var7, 1718001291);
                              } else {
                                 var7 = (-1742972819 + (1569323431) ^ -1362698426) - -1094650694
                                    ^ 902636056;
                              }

                              label84:
                              while (true) {
                                 switch (var7) {
                                    case -1454196096:
                                       var10000 = 0;
                                       var7 = -186585009;
                                       var7 = bM.k(var7, 1755139279);
                                       break label84;
                                    case -1454196095:
                                       throw null;
                                    case -1454196094:
                                    default:
                                       if (h.add(var2)) {
                                          var7 = 75157296;
                                          var7 = bM.j(var7, -630558350);
                                       } else {
                                          var7 = -1742972819;
                                          var7 = bM.i(var7, -375377335);
                                       }
                                       break;
                                    case -1454196093:
                                       var10000 = 1;
                                       var7 = ((-186585009) + (1515293791)) / 10
                                          + 1237577365;
                                       break label84;
                                 }
                              }

                              switch (var7) {
                                 case 1370448242:
                                    FluidWork.Found.values();
                                    uJ.s(
                                       10,
                                       6,
                                       11,
                                       64,
                                       255,
                                       -5,
                                       (boolean)(0)
                                    );
                                 case 1370448243:
                                 default:
                                    var4 = var10000;
                                    var7 = (-437795227) + -101393359 - (-191669956);
                                    break label100;
                              }
                        }
                     }
                  case 2118992000:
                     throw null;
               }

               while (true) {
                  switch (var7) {
                     case -347518632:
                        iC.l(
                           Double.longBitsToDouble(Long.parseUnsignedLong("crgusd5pgu5vk", 32) ^ -8243033822488225804L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e3llkkhnf3smo", 32) ^ 6784308507009217240L),
                           1,
                           1,
                           -2,
                           2,
                           16,
                           0
                        );
                        return;
                     case -347518631:
                        n = (boolean)(1);
                        var7 = (-532637051) / 16 / (4)
                           + (1238303915)
                           + (-1859699910)
                           + (282199819);
                        break;
                     case -347518630:
                     default:
                        if (var4 != 0) {
                           var7 = 1933743734;
                           var7 = bM.n(var7, 1520938087);
                        } else {
                           var7 = -532637051;
                           var7 = bM.m(var7, 1929179992);
                        }
                        break;
                     case -347518629:
                        return;
                  }
               }
            case -1206518493:
               throw null;
            case -1206518492:
               return;
            case -1206518491:
               if (var0 == null) {
                  var7 = 1648242027;
                  var7 = bM.b(var7, -1814075540);
               } else {
                  var7 = Math.max((1455439552) - -1911601067, 1035949785)
                     ^ -2052412421;
               }
               break;
            case -1206518490:
            default:
               if (l != null) {
                  var7 = 1033446309 / 6 - 1378759542;
               } else {
                  var7 = Math.max(1648242027, -1089877174) * (383474421)
                     ^ 1444407363;
               }
         }
      }
   }

   public static boolean d(BlockPos var0) {
      int var1 = 306983412;
      var1 = bM.bu(var1, -1673472863);

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case 817368375:
               var10000 = 1;
               var1 = Math.max(
                        Math.max(-1161629339 ^ -1551459404, -928404660),
                        -696013819
                     )
                     * 1369771519
                  + -1818411552;
               break label30;
            case 817368376:
               if (var0 != null) {
                  var1 = 669818477 * (381669045) - (40020949);
               } else {
                  var1 = (-1896048536) * (1147222473) + (1326267281);
               }
               break;
            case 817368377:
               var10000 = 0;
               var1 = Math.max(
                        Math.max(-1161629339 ^ -1551459404, -928404660),
                        -696013819
                     )
                     * 1369771519
                  + (-1818411552);
               break label30;
            case 817368378:
            default:
               if (l != null) {
                  var1 = 1618922528 * (192046585) + 450628823 + (-306260671);
               } else {
                  var1 = -1896048536;
                  var1 = bM.bs(var1, 948193813);
               }
               break;
            case 817368379:
               lO.h(0, -2, 7);
            case 817368380:
               if (i.contains(var0.asLong())) {
                  var1 = 638589907;
                  var1 = bM.bt(var1, -1964510519);
               } else {
                  var1 = -1896048536 * 1147222473 + (1326267281);
               }
         }
      }

      switch (var1) {
         case 837107983:
         default:
            return (boolean)var10000;
         case 837107984:
            return (boolean)((int)8846189L ^ true);
      }
   }

   public static boolean e(BlockPos var0) {
      int var1 = 1374197896;
      var1 = bM.aB(var1, 344026894);

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case 1254309868:
               if (r.test(var0)) {
                  var1 = (231709726 + (-1422632767)) * 897763035
                        + (1459495391)
                     ^ 2076191049;
               } else {
                  var1 = Math.max(
                        (-437440700) - (-2003411537) - -762140140 - (1358817258),
                        -84625622
                     )
                     - -285016152;
               }
               break;
            case 1254309869:
               var10000 = 1;
               var1 = (-1511528081)
                  - 1638993536
                  - (-2019260115)
                  + (730027489)
                  - (-1238122271);
               break label25;
            case 1254309870:
            default:
               if (d(var0)) {
                  var1 = -1041372782;
                  var1 = bM.az(var1, 135049141);
               } else {
                  var1 = -437440700;
                  var1 = bM.ay(var1, -1567393593);
               }
               break;
            case 1254309872:
               uz.h(2, -1);
            case 1254309871:
               var10000 = 0;
               var1 = -1511528081;
               var1 = bM.aA(var1, -1789841678);
               break label25;
         }
      }

      switch (var1) {
         case 836888257:
            GrimCombatCoordinator.finishEmergencyMainhandBridgeClick(
               Long.parseUnsignedLong("fvibfhmipf2j0", 32) ^ -15358469559842193L, (boolean)((int)1092018104L ^ true)
            );
            return (boolean)((int)-1549958958L ^ true);
         case 836888258:
         default:
            return (boolean)var10000;
      }
   }

   public static void f(long var0) {
      int var3 = 1220625646;
      var3 = bM.aq(var3, -1176950465);

      while (true) {
         switch (var3) {
            case -1527605018:
               J.c(9, -1, 1);
               return;
            case -1527605017:
               return;
            case -1527605016:
               int var2 = fd.f((boolean)(1), n, var0, p, q);
               if (var2 >= 0) {
                  var3 = Math.max(
                        Math.max(-2015097986, -2019207983)
                           * (1255368971)
                           / 6,
                        639006397
                     )
                     - -1114199561;
               } else {
                  var3 = (
                           (-1591636892 + 717002590) / (5)
                              + (2047004121)
                        )
                        / 2
                     ^ 1605704739;
               }

               while (true) {
                  switch (var3) {
                     case 1753205953:
                        q = var0;
                        h(var0);
                        var3 = (-1283487519 - (1882200654) + -1602958133)
                              / (7)
                           ^ -1819755791;
                        break;
                     case 1753205954:
                        p = var0;
var3 = Math.max(-408175958, -826369823)
                              / (5)
                              / (6)
                           - -1766811827;
                        break;
                     case 1753205955:
                        return;
                     case 1753205956:
                        if ((var2 & 2) != 0) {
                           var3 = 78226050;
                           var3 = bM.al(var3, -1852051967);
                        } else {
                           var3 = -1283487519;
                           var3 = bM.ak(var3, -1746050654);
                        }
                        break;
                     case 1753205957:
                        if (n) {
                           var3 = Math.max(
                                 Math.max(Math.max(-1298464089, -1606067036), 816993893)
                                    * (1470470117),
                                 -397787340
                              )
                              ^ -2143947777;
                        } else {
                           var3 = -408175958;
                           var3 = bM.am(var3, -2048158745);
                        }
                        break;
                     case 1753205958:
                     default:
                        if ((var2 & (1)) != 0) {
                           var3 = 1847945940;
                           var3 = bM.aj(var3, -1190309337);
                        } else {
                           var3 = Math.max(
                                 (-719573234) * 1576469621
                                    + -1404197095
                                    + -497192840,
                                 1017013536
                              )
                              - -736192420;
                        }
                        break;
                     case 1753205959:
                        p = var0;
var3 = Math.max(
                              (-719573234) * 1576469621
                                 + -1404197095
                                 + -497192840,
                              1017013536
                           )
                           - -736192420;
                        break;
                     case 1753205960:
                        return;
                     case 1753205961:
                        q = var0;
                        h(var0);
                        var3 = 254912673 * (661576995)
                              + (-961789851)
                           ^ -582449248;
                        break;
                     case 1753205962:
                        if (var0 - q >= (Long.parseUnsignedLong("8t795kcqicd7v", 32) ^ -8170332766078626833L)) {
                           var3 = -834153045;
                           var3 = bM.ap(var3, 694784085);
                        } else {
                           var3 = 254912673 * 661576995 + (-961789851)
                              ^ -582449248;
                        }
                        break;
                     case 1753205963:
                        if (var0 - p >= (Long.parseUnsignedLong("21uo5m0fhn3rm", 32) ^ 2376499482362357862L)) {
                           var3 = -1337298413;
                           var3 = bM.ao(var3, 793444968);
                        } else {
                           var3 = -408175958;
                           var3 = bM.an(var3, 224594935);
                        }
                        break;
                     case 1753205964:
                        kk.a();
                        return;
                  }
               }
            case -1527605015:
            default:
               if (l == null) {
                  var3 = (-315285884) * (1340093737) - (-949969347);
               } else {
                  var3 = -2011686090;
                  var3 = bM.ai(var3, 1715965451);
               }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
// $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void h(long var0) {
      int var21 = 1564995472;
      var21 = bM.aE(var21, 463562287);

      while (true) {
         switch (var21) {
            case -1446064666:
               int var2 = 0;
               HashMap var3 = new HashMap();
               String var4 = sW.F(m) + ".done";
               ArrayList var5 = new ArrayList();
               var21 = (((-798755243) - -892727204 ^ 1618841789) - (569574732))
                     / 16
                  - -109288151;
               switch (var21) {
                  case 180531670:
                  default:
                     IOException var10000;
                     label951: {
                        DirectoryStream var6;
                        try {
                           var6 = Files.newDirectoryStream(l, "*.done");
                        } catch (IOException | RuntimeException var98) {
                           var10000 = var98;
                           var21 = 1274671985;
                           var21 = bM.bm(var21, -367367472);
                           switch (var21) {
                              case -982131225:
                                 throw null;
                              case -982131224:
                              default:
                                 break label951;
                           }
                        }

                        var21 = (541333299 / 8 + (1575782864))
                              * (1221175055)
                           ^ 1500360796;
                        switch (var21) {
                           case -1696478987:
                              G.f(1);
                           case -1696478986:
                        }

                        label782: {
                           Iterator var7;
                           try {
                              var7 = var6.iterator();
                           } catch (Throwable var96) {
                              var10000 = var96;
                              var21 = 1699827956;
                              var21 = bM.bk(var21, -1857624220);
                              switch (var21) {
                                 case -1913118212:
                                    return;
                                 case -1913118211:
                                 default:
                                    break label782;
                              }
                           } catch (IOException | RuntimeException var97) {
                              var10000 = var97;
                              var21 = 1274671985;
                              var21 = bM.bm(var21, -367367472);
                              switch (var21) {
                                 case -982131225:
                                    throw null;
                                 case -982131224:
                                 default:
                                    break label951;
                              }
                           }

                           var21 = 1778614011;
                           var21 = bM.aD(var21, 26696453);

                           label752:
                           while (true) {
                              switch (var21) {
                                 case -2112739780:
                                    try {
                                       Path var105 = (Path)var7.next();
                                       var5.add(var105);
                                    } catch (Throwable var92) {
                                       var10000 = var92;
                                       var21 = 1699827956;
                                       var21 = bM.bk(var21, -1857624220);
                                       switch (var21) {
                                          case -1913118212:
                                             return;
                                          case -1913118211:
                                          default:
                                             break label752;
                                       }
                                    } catch (IOException | RuntimeException var93) {
                                       var10000 = var93;
                                       var21 = 1274671985;
                                       var21 = bM.bm(var21, -367367472);
                                       switch (var21) {
                                          case -982131225:
                                             throw null;
                                          case -982131224:
                                          default:
                                             break label951;
                                       }
                                    }

                                    var21 = (1778614011) / 8
                                       - 1002869594
                                       - (1332196936);
                                    break;
                                 case -2112739779:
                                 default:
                                    label749: {
                                       try {
                                          if (!var7.hasNext()) {
                                             break label749;
                                          }
                                       } catch (Throwable var94) {
                                          var10000 = var94;
                                          var21 = 1699827956;
                                          var21 = bM.bk(var21, -1857624220);
                                          switch (var21) {
                                             case -1913118212:
                                                return;
                                             case -1913118211:
                                             default:
                                                break label752;
                                          }
                                       } catch (IOException | RuntimeException var95) {
                                          var10000 = var95;
                                          var21 = 1274671985;
                                          var21 = bM.bm(var21, -367367472);
                                          switch (var21) {
                                             case -982131225:
                                                throw null;
                                             case -982131224:
                                             default:
                                                break label951;
                                          }
                                       }

                                       var21 = 1931068331;
                                       var21 = bM.aG(var21, -1933646769);
                                       break;
                                    }

                                    var21 = -835697774;
                                    var21 = bM.aF(var21, 819183492);
                                    break;
                                 case -2112739778:
                                    throw null;
                                 case -2112739777:
                                    label735: {
                                       label734: {
                                          try {
                                             var101 = var5.size();
                                             if (var101 <= 0) {
                                                break label734;
                                             }
                                          } catch (Throwable var90) {
                                             var10000 = var90;
                                             var21 = 1699827956;
                                             var21 = bM.bk(var21, -1857624220);
                                             switch (var21) {
                                                case -1913118212:
                                                   return;
                                                case -1913118211:
                                                default:
                                                   break label752;
                                             }
                                          } catch (IOException | RuntimeException var91) {
                                             var10000 = var91;
                                             var21 = 1274671985;
                                             var21 = bM.bm(var21, -367367472);
                                             switch (var21) {
                                                case -982131225:
                                                   throw null;
                                                case -982131224:
                                                default:
                                                   break label951;
                                             }
                                          }

                                          var21 = 249265994;
                                          var21 = bM.aI(var21, 942354217);
                                          break label735;
                                       }

                                       var21 = -1889508434;
                                       var21 = bM.aH(var21, 294025699);
                                    }

                                    label728:
                                    while (true) {
                                       switch (var21) {
                                          case -420417742:
                                             try {
                                                var6.close();
                                             } catch (IOException | RuntimeException var24) {
                                                var10000 = var24;
                                                var21 = 1274671985;
                                                var21 = bM.bm(var21, -367367472);
                                                switch (var21) {
                                                   case -982131225:
                                                      throw null;
                                                   case -982131224:
                                                   default:
                                                      break label951;
                                                }
                                             }

                                             var21 = 1518577957;
                                             var21 = bM.bg(var21, 1647787439);
                                             break;
                                          case -420417741:
                                             byte[] var8;
                                             long[] var9;
                                             byte[] var10;
                                             long[] var11;
                                             int var12;
                                             try {
                                                var8 = new byte[var101];
                                                var9 = new long[var101];
                                                var10 = new byte[var101];
                                                var11 = new long[var101];
                                                var12 = 0;
                                             } catch (Throwable var44) {
                                                var10000 = var44;
                                                var21 = 1699827956;
                                                var21 = bM.bk(var21, -1857624220);
                                                switch (var21) {
                                                   case -1913118212:
                                                      return;
                                                   case -1913118211:
                                                   default:
                                                      break label752;
                                                }
                                             } catch (IOException | RuntimeException var45) {
                                                var10000 = var45;
                                                var21 = 1274671985;
                                                var21 = bM.bm(var21, -367367472);
                                                switch (var21) {
                                                   case -982131225:
                                                      throw null;
                                                   case -982131224:
                                                   default:
                                                      break label951;
                                                }
                                             }

                                             var21 = Math.max(
                                                      (-1349966478) * -1928347437 / (10),
                                                      1522935886
                                                   )
                                                   - (-1763698354)
                                                ^ 1463363325;

                                             label713:
                                             while (true) {
                                                switch (var21) {
                                                   case -1797314052:
                                                      label681: {
                                                         label680: {
                                                            try {
                                                               var106 = fd.h(var8, var9, var10, var11, var0);
                                                               if (var106 == null) {
                                                                  break label680;
                                                               }
                                                            } catch (Throwable var80) {
                                                               var10000 = var80;
                                                               var21 = 1699827956;
                                                               var21 = bM.bk(var21, -1857624220);
                                                               switch (var21) {
                                                                  case -1913118212:
                                                                     return;
                                                                  case -1913118211:
                                                                  default:
                                                                     break label752;
                                                               }
                                                            } catch (IOException | RuntimeException var81) {
                                                               var10000 = var81;
                                                               var21 = 1274671985;
                                                               var21 = bM.bm(var21, -367367472);
                                                               switch (var21) {
                                                                  case -982131225:
                                                                     throw null;
                                                                  case -982131224:
                                                                  default:
                                                                     break label951;
                                                               }
                                                            }

                                                            var21 = (
                                                                  618312587
                                                                        * 1383841167
                                                                        / (16)
                                                                        * (-2017854895)
                                                                     ^ -805332137
                                                               )
                                                               + -1703877994;
                                                            break label681;
                                                         }

                                                         var21 = 3942795;
                                                         var21 = bM.aR(var21, 2060361337);
                                                      }

                                                      label675:
                                                      while (true) {
                                                         switch (var21) {
                                                            case 1933461744:
                                                               try {
                                                                  var2 = i(var5, var4, var0, var3);
                                                               } catch (Throwable var30) {
                                                                  var10000 = var30;
                                                                  var21 = 1699827956;
                                                                  var21 = bM.bk(var21, -1857624220);
                                                                  switch (var21) {
                                                                     case -1913118212:
                                                                        return;
                                                                     case -1913118211:
                                                                     default:
                                                                        break label752;
                                                                  }
                                                               } catch (IOException | RuntimeException var31) {
                                                                  var10000 = var31;
                                                                  var21 = 1274671985;
                                                                  var21 = bM.bm(var21, -367367472);
                                                                  switch (var21) {
                                                                     case -982131225:
                                                                        throw null;
                                                                     case -982131224:
                                                                     default:
                                                                        break label951;
                                                                  }
                                                               }

                                                               var21 = 1238414175
                                                                  + (746615744)
                                                                  + -200747850
                                                                  - (954767957)
                                                                  - -1103947633;
                                                               break;
                                                            case 1933461745:
                                                               var21 = -572698353
                                                                  + 1308867936
                                                                  - (1156587322);
                                                               continue label728;
                                                            case 1933461746:
                                                            default:
                                                               int var107;
                                                               try {
                                                                  var107 = 0;
                                                               } catch (Throwable var36) {
                                                                  var10000 = var36;
                                                                  var21 = 1699827956;
                                                                  var21 = bM.bk(var21, -1857624220);
                                                                  switch (var21) {
                                                                     case -1913118212:
                                                                        return;
                                                                     case -1913118211:
                                                                     default:
                                                                        break label752;
                                                                  }
                                                               } catch (IOException | RuntimeException var37) {
                                                                  var10000 = var37;
                                                                  var21 = 1274671985;
                                                                  var21 = bM.bm(var21, -367367472);
                                                                  switch (var21) {
                                                                     case -982131225:
                                                                        throw null;
                                                                     case -982131224:
                                                                     default:
                                                                        break label951;
                                                                  }
                                                               }

                                                               var21 = 1577002706;
                                                               var21 = bM.aS(var21, -1421119383);

                                                               label673:
                                                               while (true) {
                                                                  switch (var21) {
                                                                     case 1639399231:
                                                                        var21 = 1238414175
                                                                           + 746615744
                                                                           + -200747850
                                                                           - 954767957
                                                                           - (-1103947633);
                                                                        continue label675;
                                                                     case 1639399232:
                                                                     default:
                                                                        label670: {
                                                                           try {
                                                                              if (var107 >= var101) {
                                                                                 break label670;
                                                                              }
                                                                           } catch (Throwable var78) {
                                                                              var10000 = var78;
                                                                              var21 = 1699827956;
                                                                              var21 = bM.bk(var21, -1857624220);
                                                                              switch (var21) {
                                                                                 case -1913118212:
                                                                                    return;
                                                                                 case -1913118211:
                                                                                 default:
                                                                                    break label752;
                                                                              }
                                                                           } catch (IOException | RuntimeException var79) {
                                                                              var10000 = var79;
                                                                              var21 = 1274671985;
                                                                              var21 = bM.bm(var21, -367367472);
                                                                              switch (var21) {
                                                                                 case -982131225:
                                                                                    throw null;
                                                                                 case -982131224:
                                                                                 default:
                                                                                    break label951;
                                                                              }
                                                                           }

                                                                           var21 = 1893595650;
                                                                           var21 = bM.aT(var21, 711061409);
                                                                           break;
                                                                        }

                                                                        var21 = (-1991913387 * -926616455 ^ -1867948888)
                                                                           - (1666572614);
                                                                        break;
                                                                     case 1639399233:
                                                                        byte var108;
                                                                        label661: {
                                                                           label660: {
                                                                              try {
                                                                                 var108 = var106[var107];
                                                                                 if (var108 == 0) {
                                                                                    break label660;
                                                                                 }
                                                                              } catch (Throwable var76) {
                                                                                 var10000 = var76;
                                                                                 var21 = 1699827956;
                                                                                 var21 = bM.bk(var21, -1857624220);
                                                                                 switch (var21) {
                                                                                    case -1913118212:
                                                                                       return;
                                                                                    case -1913118211:
                                                                                    default:
                                                                                       break label752;
                                                                                 }
                                                                              } catch (IOException | RuntimeException var77) {
                                                                                 var10000 = var77;
                                                                                 var21 = 1274671985;
                                                                                 var21 = bM.bm(var21, -367367472);
                                                                                 switch (var21) {
                                                                                    case -982131225:
                                                                                       throw null;
                                                                                    case -982131224:
                                                                                    default:
                                                                                       break label951;
                                                                                 }
                                                                              }

                                                                              var21 = (
                                                                                       Math.max(
                                                                                             -1854344781 * -1182210349,
                                                                                             1735881341
                                                                                          )
                                                                                          - -1001341668
                                                                                    )
                                                                                    / 6
                                                                                 + 1246893261;
                                                                              break label661;
                                                                           }

                                                                           var21 = (1650308687)
                                                                              - 1990124516
                                                                              - 1485982481
                                                                              + (-1481899774);
                                                                        }

                                                                        label655:
                                                                        while (true) {
                                                                           switch (var21) {
                                                                              case 987269212:
                                                                                 try {
                                                                                    var107++;
                                                                                 } catch (Throwable var32) {
                                                                                    var10000 = var32;
                                                                                    var21 = 1699827956;
                                                                                    var21 = bM.bk(var21, -1857624220);
                                                                                    switch (var21) {
                                                                                       case -1913118212:
                                                                                          return;
                                                                                       case -1913118211:
                                                                                       default:
                                                                                          break label752;
                                                                                    }
                                                                                 } catch (IOException | RuntimeException var33) {
                                                                                    var10000 = var33;
                                                                                    var21 = 1274671985;
                                                                                    var21 = bM.bm(var21, -367367472);
                                                                                    switch (var21) {
                                                                                       case -982131225:
                                                                                          throw null;
                                                                                       case -982131224:
                                                                                       default:
                                                                                          break label951;
                                                                                    }
                                                                                 }

                                                                                 var21 = 1577002706;
                                                                                 var21 = bM.be(var21, 516329996);
                                                                                 continue label673;
                                                                              case 987269213:
                                                                                 var21 = 1650308687;
                                                                                 var21 = bM.aW(var21, -1331041856);
                                                                                 break;
                                                                              case 987269214:
                                                                              default:
                                                                                 label652: {
                                                                                    try {
                                                                                       if (var108 != (1)) {
                                                                                          break label652;
                                                                                       }
                                                                                    } catch (Throwable var74) {
                                                                                       var10000 = var74;
                                                                                       var21 = 1699827956;
                                                                                       var21 = bM.bk(var21, -1857624220);
                                                                                       switch (var21) {
                                                                                          case -1913118212:
                                                                                             return;
                                                                                          case -1913118211:
                                                                                          default:
                                                                                             break label752;
                                                                                       }
                                                                                    } catch (IOException | RuntimeException var75) {
                                                                                       var10000 = var75;
                                                                                       var21 = 1274671985;
                                                                                       var21 = bM.bm(var21, -367367472);
                                                                                       switch (var21) {
                                                                                          case -982131225:
                                                                                             throw null;
                                                                                          case -982131224:
                                                                                          default:
                                                                                             break label951;
                                                                                       }
                                                                                    }

                                                                                    var21 = 740982433;
                                                                                    var21 = bM.aV(var21, -223705225);
                                                                                    break;
                                                                                 }

                                                                                 var21 = -2035268874;
                                                                                 var21 = bM.aU(var21, -1825405950);
                                                                                 break;
                                                                              case 987269215:
                                                                                 long var16;
                                                                                 Path var109;
                                                                                 label644: {
                                                                                    label643: {
                                                                                       try {
                                                                                          var109 = (Path)var5.get(var107);
                                                                                          var16 = var9[var107];
                                                                                          var3.put(var109, var16);
                                                                                          if (var108 != (2)) {
                                                                                             break label643;
                                                                                          }
                                                                                       } catch (Throwable var72) {
                                                                                          var10000 = var72;
                                                                                          var21 = 1699827956;
                                                                                          var21 = bM.bk(var21, -1857624220);
                                                                                          switch (var21) {
                                                                                             case -1913118212:
                                                                                                return;
                                                                                             case -1913118211:
                                                                                             default:
                                                                                                break label752;
                                                                                          }
                                                                                       } catch (IOException | RuntimeException var73) {
                                                                                          var10000 = var73;
                                                                                          var21 = 1274671985;
                                                                                          var21 = bM.bm(var21, -367367472);
                                                                                          switch (var21) {
                                                                                             case -982131225:
                                                                                                throw null;
                                                                                             case -982131224:
                                                                                             default:
                                                                                                break label951;
                                                                                          }
                                                                                       }

                                                                                       var21 = -1557457499;
                                                                                       var21 = bM.aX(var21, 926409241);
                                                                                       break label644;
                                                                                    }

                                                                                    var21 = Math.max(
                                                                                          Math.max(
                                                                                                -425970399 + -150477904,
                                                                                                -1618415811
                                                                                             )
                                                                                             + (-1063769430),
                                                                                          -1087644963
                                                                                       )
                                                                                       + (-1949393652);
                                                                                 }

                                                                                 while (true) {
                                                                                    switch (var21) {
                                                                                       case 1257928680:
                                                                                          vl.d(
                                                                                             0.0F,
                                                                                             Float.intBitsToFloat(1096810496),
                                                                                             Float.intBitsToFloat(1120403456),
                                                                                             Float.intBitsToFloat(1065353216)
                                                                                          );
                                                                                          InvUtils.swapBack();
                                                                                          var21 = Math.max(
                                                                                                Math.max(
                                                                                                   1466874317,
                                                                                                   -1088718537
                                                                                                ),
                                                                                                -489882885
                                                                                             )
                                                                                             + (1515838085);
                                                                                          break;
                                                                                       case 1257928681:
                                                                                          label790: {
                                                                                             label633: {
                                                                                                label791: {
                                                                                                   BufferedInputStream var18;
                                                                                                   try {
                                                                                                      var18 = new BufferedInputStream(
                                                                                                         Files.newInputStream(var109)
                                                                                                      );
                                                                                                   } catch (IOException | RuntimeException var69) {
                                                                                                      var21 = -924296459;
                                                                                                      var21 = bM.bj(var21, -2116713012);
                                                                                                      switch (var21) {
                                                                                                         case 1702394766:
                                                                                                         default:
                                                                                                            break label633;
                                                                                                         case 1702394767:
                                                                                                            break label791;
                                                                                                      }
                                                                                                   } catch (Throwable var70) {
                                                                                                      var10000 = var70;
                                                                                                      var21 = 1699827956;
                                                                                                      var21 = bM.bk(var21, -1857624220);
                                                                                                      switch (var21) {
                                                                                                         case -1913118212:
                                                                                                            return;
                                                                                                         case -1913118211:
                                                                                                         default:
                                                                                                            break label752;
                                                                                                      }
                                                                                                   } catch (IOException | RuntimeException var71) {
                                                                                                      var10000 = var71;
                                                                                                      var21 = 1274671985;
                                                                                                      var21 = bM.bm(var21, -367367472);
                                                                                                      switch (var21) {
                                                                                                         case -982131225:
                                                                                                            throw null;
                                                                                                         case -982131224:
                                                                                                         default:
                                                                                                            break label951;
                                                                                                      }
                                                                                                   }

                                                                                                   var21 = Math.max(
                                                                                                         (-1910395529)
                                                                                                            / (4),
                                                                                                         -2048017189
                                                                                                      )
                                                                                                      + 238816815;

                                                                                                   label628:
                                                                                                   while (true) {
                                                                                                      switch (var21) {
                                                                                                         case -238782067:
                                                                                                         default:
                                                                                                            try {
                                                                                                               k.put(var109, l(var18));
                                                                                                               j.put(var109, var16);
                                                                                                               var2 = 1;
                                                                                                            } catch (Throwable var65) {
                                                                                                               var10000 = var65;
                                                                                                               var21 = (
                                                                                                                     (1390478734)
                                                                                                                              * (2099875803)
                                                                                                                           + (-1234160877)
                                                                                                                           - (1338905529)
                                                                                                                        ^ 1149051301
                                                                                                                  )
                                                                                                                  + 1935231748;
                                                                                                               switch (var21) {
                                                                                                                  case -270509195:
                                                                                                                  default:
                                                                                                                     break;
                                                                                                                  case -270509194:
                                                                                                                     jn.C(
                                                                                                                        100,
                                                                                                                        1,
                                                                                                                        8,
                                                                                                                        -1,
                                                                                                                        14
                                                                                                                     );
                                                                                                               }

                                                                                                               Throwable var19;
                                                                                                               try {
                                                                                                                  var19 = var10000;
                                                                                                               } catch (IOException | RuntimeException var59) {
                                                                                                                  var21 = -924296459;
                                                                                                                  var21 = bM.bj(
                                                                                                                     var21, -2116713012
                                                                                                                  );
                                                                                                                  switch (var21) {
                                                                                                                     case 1702394766:
                                                                                                                     default:
                                                                                                                        break label633;
                                                                                                                     case 1702394767:
                                                                                                                        break label628;
                                                                                                                  }
                                                                                                               } catch (Throwable var60) {
                                                                                                                  var10000 = var60;
                                                                                                                  var21 = 1699827956;
                                                                                                                  var21 = bM.bk(
                                                                                                                     var21, -1857624220
                                                                                                                  );
                                                                                                                  switch (var21) {
                                                                                                                     case -1913118212:
                                                                                                                        return;
                                                                                                                     case -1913118211:
                                                                                                                     default:
                                                                                                                        break label752;
                                                                                                                  }
                                                                                                               } catch (IOException | RuntimeException var61) {
                                                                                                                  var10000 = var61;
                                                                                                                  var21 = 1274671985;
                                                                                                                  var21 = bM.bm(var21, -367367472);
                                                                                                                  switch (var21) {
                                                                                                                     case -982131225:
                                                                                                                        throw null;
                                                                                                                     case -982131224:
                                                                                                                     default:
                                                                                                                        break label951;
                                                                                                                  }
                                                                                                               }

                                                                                                               var21 = -1889824745;
                                                                                                               var21 = bM.ba(
                                                                                                                  var21, 1416525734
                                                                                                               );

                                                                                                               while (true) {
                                                                                                                  switch (var21) {
                                                                                                                     case -376368457:
                                                                                                                     default:
                                                                                                                        try {
                                                                                                                           var18.close();
                                                                                                                        } catch (Throwable var55) {
                                                                                                                           var10000 = var55;
                                                                                                                           var21 = (
                                                                                                                                 (
                                                                                                                                          1527664611
                                                                                                                                             - 731873390
                                                                                                                                       )
                                                                                                                                       / 13
                                                                                                                                    ^ -1341674084
                                                                                                                              )
                                                                                                                              - (1484112555)
                                                                                                                              - 1687967911;
                                                                                                                           switch (var21) {
                                                                                                                              case -158365929:
                                                                                                                              default:
                                                                                                                                 break;
                                                                                                                              case -158365928:
                                                                                                                                 nh.values();
                                                                                                                           }

                                                                                                                           try {
                                                                                                                              Throwable var20 = var10000;
                                                                                                                              var19.addSuppressed(var20);
                                                                                                                           } catch (IOException | RuntimeException var52) {
                                                                                                                              var21 = -924296459;
                                                                                                                              var21 = bM.bj(
                                                                                                                                 var21,
                                                                                                                                 -2116713012
                                                                                                                              );
                                                                                                                              switch (var21) {
                                                                                                                                 case 1702394766:
                                                                                                                                 default:
                                                                                                                                    break label633;
                                                                                                                                 case 1702394767:
                                                                                                                                    break label628;
                                                                                                                              }
                                                                                                                           } catch (Throwable var53) {
                                                                                                                              var10000 = var53;
                                                                                                                              var21 = 1699827956;
                                                                                                                              var21 = bM.bk(
                                                                                                                                 var21,
                                                                                                                                 -1857624220
                                                                                                                              );
                                                                                                                              switch (var21) {
                                                                                                                                 case -1913118212:
                                                                                                                                    return;
                                                                                                                                 case -1913118211:
                                                                                                                                 default:
                                                                                                                                    break label752;
                                                                                                                              }
                                                                                                                           } catch (IOException | RuntimeException var54) {
                                                                                                                              var10000 = var54;
                                                                                                                              var21 = 1274671985;
                                                                                                                              var21 = bM.bm(var21, -367367472);
                                                                                                                              switch (var21) {
                                                                                                                                 case -982131225:
                                                                                                                                    throw null;
                                                                                                                                 case -982131224:
                                                                                                                                 default:
                                                                                                                                    break label951;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           var21 = 1671280566;
                                                                                                                           var21 = bM.bc(
                                                                                                                              var21,
                                                                                                                              680081967
                                                                                                                           );
                                                                                                                           break;
                                                                                                                        } catch (IOException | RuntimeException var56) {
                                                                                                                           var21 = -924296459;
                                                                                                                           var21 = bM.bj(
                                                                                                                              var21,
                                                                                                                              -2116713012
                                                                                                                           );
                                                                                                                           switch (var21) {
                                                                                                                              case 1702394766:
                                                                                                                              default:
                                                                                                                                 break label633;
                                                                                                                              case 1702394767:
                                                                                                                                 break label628;
                                                                                                                           }
                                                                                                                        } catch (Throwable var57) {
                                                                                                                           var10000 = var57;
                                                                                                                           var21 = 1699827956;
                                                                                                                           var21 = bM.bk(
                                                                                                                              var21,
                                                                                                                              -1857624220
                                                                                                                           );
                                                                                                                           switch (var21) {
                                                                                                                              case -1913118212:
                                                                                                                                 return;
                                                                                                                              case -1913118211:
                                                                                                                              default:
                                                                                                                                 break label752;
                                                                                                                           }
                                                                                                                        } catch (IOException | RuntimeException var58) {
                                                                                                                           var10000 = var58;
                                                                                                                           var21 = 1274671985;
                                                                                                                           var21 = bM.bm(var21, -367367472);
                                                                                                                           switch (var21) {
                                                                                                                              case -982131225:
                                                                                                                                 throw null;
                                                                                                                              case -982131224:
                                                                                                                              default:
                                                                                                                                 break label951;
                                                                                                                           }
                                                                                                                        }

                                                                                                                        var21 = -561559116;
                                                                                                                        var21 = bM.bb(
                                                                                                                           var21, 1475071551
                                                                                                                        );
                                                                                                                        break;
                                                                                                                     case -376368456:
                                                                                                                        try {
                                                                                                                           throw var19;
                                                                                                                        } catch (IOException | RuntimeException var49) {
                                                                                                                           var21 = -924296459;
                                                                                                                           var21 = bM.bj(
                                                                                                                              var21,
                                                                                                                              -2116713012
                                                                                                                           );
                                                                                                                           switch (var21) {
                                                                                                                              case 1702394766:
                                                                                                                              default:
                                                                                                                                 break label633;
                                                                                                                              case 1702394767:
                                                                                                                                 break label628;
                                                                                                                           }
                                                                                                                        } catch (Throwable var50) {
                                                                                                                           var10000 = var50;
                                                                                                                           var21 = 1699827956;
                                                                                                                           var21 = bM.bk(
                                                                                                                              var21,
                                                                                                                              -1857624220
                                                                                                                           );
                                                                                                                           switch (var21) {
                                                                                                                              case -1913118212:
                                                                                                                                 return;
                                                                                                                              case -1913118211:
                                                                                                                              default:
                                                                                                                                 break label752;
                                                                                                                           }
                                                                                                                        } catch (IOException | RuntimeException var51) {
                                                                                                                           var10000 = var51;
                                                                                                                           var21 = 1274671985;
                                                                                                                           var21 = bM.bm(var21, -367367472);
                                                                                                                           switch (var21) {
                                                                                                                              case -982131225:
                                                                                                                                 throw null;
                                                                                                                              case -982131224:
                                                                                                                              default:
                                                                                                                                 break label951;
                                                                                                                           }
                                                                                                                        }
                                                                                                                     case -376368455:
                                                                                                                        aA.e(
                                                                                                                           -1,
                                                                                                                           2,
                                                                                                                           14,
                                                                                                                           12,
                                                                                                                           (boolean)(0),
                                                                                                                           Double.longBitsToDouble(
                                                                                                                              Long.parseUnsignedLong("7gsb6ksru2n2u", 32)
                                                                                                                                 ^ -4070859719783130018L
                                                                                                                           ),
                                                                                                                           Double.longBitsToDouble(
                                                                                                                              Long.parseUnsignedLong("auksvnh80lvp2", 32)
                                                                                                                                 ^ -8019890880271155422L
                                                                                                                           ),
                                                                                                                           Double.longBitsToDouble(
                                                                                                                              Long.parseUnsignedLong("7opup7ejgjt9b", 32)
                                                                                                                                 ^ 8964372433533007147L
                                                                                                                           ),
                                                                                                                           (boolean)(0)
                                                                                                                        );
                                                                                                                        fI.l(
                                                                                                                           (boolean)((int)1048139335L ^ true),
                                                                                                                           (boolean)(0),
                                                                                                                           Long.parseUnsignedLong("5p91st348s1mi", 32)
                                                                                                                              ^ 6675527518164747984L,
                                                                                                                           Long.parseUnsignedLong("d7hs6vvumghc1", 32)
                                                                                                                              ^ 3186429777315084926L,
                                                                                                                           Long.parseUnsignedLong("3uqdpvdbsrge8", 32)
                                                                                                                              ^ -4569387786105110981L
                                                                                                                        );
                                                                                                                     case -376368454:
                                                                                                                        var21 = Math.max(
                                                                                                                              (
                                                                                                                                    1671280566
                                                                                                                                       - -1038261082
                                                                                                                                 )
                                                                                                                                 * -319103093
                                                                                                                                 * (
                                                                                                                                    -629710465
                                                                                                                                 ),
                                                                                                                              -575490626
                                                                                                                           )
                                                                                                                           + -541551512;
                                                                                                                  }
                                                                                                               }
                                                                                                            } catch (IOException | RuntimeException var66) {
                                                                                                               var21 = -924296459;
                                                                                                               var21 = bM.bj(
                                                                                                                  var21, -2116713012
                                                                                                               );
                                                                                                               switch (var21) {
                                                                                                                  case 1702394766:
                                                                                                                  default:
                                                                                                                     break label633;
                                                                                                                  case 1702394767:
                                                                                                                     break label628;
                                                                                                               }
                                                                                                            } catch (Throwable var67) {
                                                                                                               var10000 = var67;
                                                                                                               var21 = 1699827956;
                                                                                                               var21 = bM.bk(
                                                                                                                  var21, -1857624220
                                                                                                               );
                                                                                                               switch (var21) {
                                                                                                                  case -1913118212:
                                                                                                                     return;
                                                                                                                  case -1913118211:
                                                                                                                  default:
                                                                                                                     break label752;
                                                                                                               }
                                                                                                            } catch (IOException | RuntimeException var68) {
                                                                                                               var10000 = var68;
                                                                                                               var21 = 1274671985;
                                                                                                               var21 = bM.bm(var21, -367367472);
                                                                                                               switch (var21) {
                                                                                                                  case -982131225:
                                                                                                                     throw null;
                                                                                                                  case -982131224:
                                                                                                                  default:
                                                                                                                     break label951;
                                                                                                               }
                                                                                                            }

                                                                                                            var21 = 669745953;
                                                                                                            var21 = bM.aZ(var21, 562966405);
                                                                                                            break;
                                                                                                         case -238782066:
                                                                                                            try {
                                                                                                               var18.close();
                                                                                                            } catch (IOException | RuntimeException var62) {
                                                                                                               var21 = -924296459;
                                                                                                               var21 = bM.bj(
                                                                                                                  var21, -2116713012
                                                                                                               );
                                                                                                               switch (var21) {
                                                                                                                  case 1702394766:
                                                                                                                  default:
                                                                                                                     break label633;
                                                                                                                  case 1702394767:
                                                                                                                     break label628;
                                                                                                               }
                                                                                                            } catch (Throwable var63) {
                                                                                                               var10000 = var63;
                                                                                                               var21 = 1699827956;
                                                                                                               var21 = bM.bk(
                                                                                                                  var21, -1857624220
                                                                                                               );
                                                                                                               switch (var21) {
                                                                                                                  case -1913118212:
                                                                                                                     return;
                                                                                                                  case -1913118211:
                                                                                                                  default:
                                                                                                                     break label752;
                                                                                                               }
                                                                                                            } catch (IOException | RuntimeException var64) {
                                                                                                               var10000 = var64;
                                                                                                               var21 = 1274671985;
                                                                                                               var21 = bM.bm(var21, -367367472);
                                                                                                               switch (var21) {
                                                                                                                  case -982131225:
                                                                                                                     throw null;
                                                                                                                  case -982131224:
                                                                                                                  default:
                                                                                                                     break label951;
                                                                                                               }
                                                                                                            }

                                                                                                            var21 = Math.max(
                                                                                                                  (-1046806944)
                                                                                                                        - -1629841457
                                                                                                                     ^ -265336803,
                                                                                                                  -1940850479
                                                                                                               )
                                                                                                               ^ 590042908;
                                                                                                            break;
                                                                                                         case -238782065:
                                                                                                            wd.c(0);
                                                                                                         case -238782064:
                                                                                                            break label790;
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                uK.d();
                                                                                                ma.g(
                                                                                                   Long.parseUnsignedLong("aeemls68brhas", 32) ^ -6396565155953654435L,
                                                                                                   1
                                                                                                );
                                                                                             }

                                                                                             try {
                                                                                                ;
                                                                                             } catch (Throwable var34) {
                                                                                                var10000 = var34;
                                                                                                var21 = 1699827956;
                                                                                                var21 = bM.bk(var21, -1857624220);
                                                                                                switch (var21) {
                                                                                                   case -1913118212:
                                                                                                      return;
                                                                                                   case -1913118211:
                                                                                                   default:
                                                                                                      break label752;
                                                                                                }
                                                                                             } catch (IOException | RuntimeException var35) {
                                                                                                var10000 = var35;
                                                                                                var21 = 1274671985;
                                                                                                var21 = bM.bm(var21, -367367472);
                                                                                                switch (var21) {
                                                                                                   case -982131225:
                                                                                                      throw null;
                                                                                                   case -982131224:
                                                                                                   default:
                                                                                                      break label951;
                                                                                                }
                                                                                             }

                                                                                             var21 = 1650308687;
                                                                                             var21 = bM.bd(var21, 392273219);
                                                                                             continue label655;
                                                                                          }

                                                                                          var21 = 1650308687
                                                                                             - 1990124516
                                                                                             - 1485982481
                                                                                             + (-1481899774);
                                                                                          continue label655;
                                                                                       case 1257928682:
                                                                                       default:
                                                                                          var21 = 1650308687;
                                                                                          var21 = bM.aY(var21, -1380096560);
                                                                                          continue label655;
                                                                                    }
                                                                                 }
                                                                              case 987269216:
                                                                                 bB.e(-3);
                                                                                 ny.p(Float.intBitsToFloat(1092616192));
                                                                                 var21 = 229390444
                                                                                    - (-456189079);
                                                                           }
                                                                        }
                                                                     case 1639399234:
                                                                        return;
                                                                  }
                                                               }
                                                            case 1933461747:
                                                               throw null;
                                                         }
                                                      }
                                                   case -1797314051:
                                                   default:
                                                      label710: {
                                                         try {
                                                            if (var12 >= var101) {
                                                               break label710;
                                                            }
                                                         } catch (Throwable var86) {
                                                            var10000 = var86;
                                                            var21 = 1699827956;
                                                            var21 = bM.bk(var21, -1857624220);
                                                            switch (var21) {
                                                               case -1913118212:
                                                                  return;
                                                               case -1913118211:
                                                               default:
                                                                  break label752;
                                                            }
                                                         } catch (IOException | RuntimeException var87) {
                                                            var10000 = var87;
                                                            var21 = 1274671985;
                                                            var21 = bM.bm(var21, -367367472);
                                                            switch (var21) {
                                                               case -982131225:
                                                                  throw null;
                                                               case -982131224:
                                                               default:
                                                                  break label951;
                                                            }
                                                         }

                                                         var21 = 879952138;
                                                         var21 = bM.aN(var21, -276200665);
                                                         break;
                                                      }

                                                      var21 = -1252008163;
                                                      var21 = bM.aM(var21, 681374912);
                                                      break;
                                                   case -1797314050:
                                                      return;
                                                   case -1797314049:
                                                      Path var13;
                                                      label700: {
                                                         label699: {
                                                            try {
                                                               var13 = (Path)var5.get(var12);
                                                               String var14 = var13.getFileName().toStrinif (!var14.equals(var4)) {
                                                                  break label699;
                                                               }
                                                            } catch (Throwable var84) {
                                                               var10000 = var84;
                                                               var21 = 1699827956;
                                                               var21 = bM.bk(var21, -1857624220);
                                                               switch (var21) {
                                                                  case -1913118212:
                                                                     return;
                                                                  case -1913118211:
                                                                  default:
                                                                     break label752;
                                                               }
                                                            } catch (IOException | RuntimeException var85) {
                                                               var10000 = var85;
                                                               var21 = 1274671985;
                                                               var21 = bM.bm(var21, -367367472);
                                                               switch (var21) {
                                                                  case -982131225:
                                                                     throw null;
                                                                  case -982131224:
                                                                  default:
                                                                     break label951;
                                                               }
                                                            }

                                                            var21 = -1328553366;
                                                            var21 = bM.aP(var21, -2026509350);
                                                            break label700;
                                                         }

                                                         var21 = -77451638;
                                                         var21 = bM.aO(var21, -380201159);
                                                      }

                                                      while (true) {
                                                         switch (var21) {
                                                            case 1788579300:
                                                            default:
                                                               try {
                                                                  var8[var12] = (byte)(1);
                                                               } catch (Throwable var42) {
                                                                  var10000 = var42;
                                                                  var21 = 1699827956;
                                                                  var21 = bM.bk(var21, -1857624220);
                                                                  switch (var21) {
                                                                     case -1913118212:
                                                                        return;
                                                                     case -1913118211:
                                                                     default:
                                                                        break label752;
                                                                  }
                                                               } catch (IOException | RuntimeException var43) {
                                                                  var10000 = var43;
                                                                  var21 = 1274671985;
                                                                  var21 = bM.bm(var21, -367367472);
                                                                  switch (var21) {
                                                                     case -982131225:
                                                                        throw null;
                                                                     case -982131224:
                                                                     default:
                                                                        break label951;
                                                                  }
                                                               }

                                                               var21 = (1559715369)
                                                                     * -1330446901
                                                                     * -1639664107
                                                                     * 1274375081
                                                                  + 1498778097
                                                                  + -1112403491;
                                                               break;
                                                            case 1788579301:
                                                               try {
                                                                  var12++;
                                                               } catch (Throwable var38) {
                                                                  var10000 = var38;
                                                                  var21 = 1699827956;
                                                                  var21 = bM.bk(var21, -1857624220);
                                                                  switch (var21) {
                                                                     case -1913118212:
                                                                        return;
                                                                     case -1913118211:
                                                                     default:
                                                                        break label752;
                                                                  }
                                                               } catch (IOException | RuntimeException var39) {
                                                                  var10000 = var39;
                                                                  var21 = 1274671985;
                                                                  var21 = bM.bm(var21, -367367472);
                                                                  switch (var21) {
                                                                     case -982131225:
                                                                        throw null;
                                                                     case -982131224:
                                                                     default:
                                                                        break label951;
                                                                  }
                                                               }

                                                               var21 = -1349966478;
                                                               var21 = bM.aQ(var21, 108100955);
                                                               continue label713;
                                                            case 1788579302:
                                                               label691: {
                                                                  Long var17;
                                                                  try {
                                                                     long var15 = Files.getLastModifiedTime(var13).toMillis();
                                                                     var9[var12] = var15;
                                                                     var17 = j.get(var13);
                                                                     if (var17 == null) {
                                                                        break label691;
                                                                     }
                                                                  } catch (Throwable var82) {
                                                                     var10000 = var82;
                                                                     var21 = 1699827956;
                                                                     var21 = bM.bk(var21, -1857624220);
                                                                     switch (var21) {
                                                                        case -1913118212:
                                                                           return;
                                                                        case -1913118211:
                                                                        default:
                                                                           break label752;
                                                                     }
                                                                  } catch (IOException | RuntimeException var83) {
                                                                     var10000 = var83;
                                                                     var21 = 1274671985;
                                                                     var21 = bM.bm(var21, -367367472);
                                                                     switch (var21) {
                                                                        case -982131225:
                                                                           throw null;
                                                                        case -982131224:
                                                                        default:
                                                                           break label951;
                                                                     }
                                                                  }

                                                                  var21 = 923714411
                                                                           * 1846389437
                                                                           * -1446733775
                                                                        + (-1997616741)
                                                                     ^ -871691972;
                                                                  switch (var21) {
                                                                     case -601928618:
                                                                     default:
                                                                        try {
                                                                           var10[var12] = (byte)(1);
                                                                           var11[var12] = var17;
                                                                        } catch (Throwable var40) {
                                                                           var10000 = var40;
                                                                           var21 = 1699827956;
                                                                           var21 = bM.bk(var21, -1857624220);
                                                                           switch (var21) {
                                                                              case -1913118212:
                                                                                 return;
                                                                              case -1913118211:
                                                                              default:
                                                                                 break label752;
                                                                           }
                                                                        } catch (IOException | RuntimeException var41) {
                                                                           var10000 = var41;
                                                                           var21 = 1274671985;
                                                                           var21 = bM.bm(var21, -367367472);
                                                                           switch (var21) {
                                                                              case -982131225:
                                                                                 throw null;
                                                                              case -982131224:
                                                                              default:
                                                                                 break label951;
                                                                           }
                                                                        }

                                                                        var21 = (1559715369)
                                                                              * -1330446901
                                                                              * -1639664107
                                                                              * (1274375081)
                                                                           + 1498778097
                                                                           + -1112403491;
                                                                        continue;
                                                                     case -601928617:
                                                                        throw null;
                                                                  }
                                                               }

                                                               var21 = 1559715369
                                                                     * (-1330446901)
                                                                     * (-1639664107)
                                                                     * 1274375081
                                                                  + (1498778097)
                                                                  + (-1112403491);
                                                               break;
                                                            case 1788579303:
                                                               iO.s(Float.intBitsToFloat(1073741824));
                                                               var21 = 58768891
                                                                  + 653065386
                                                                  - (-1961803424);
                                                         }
                                                      }
                                                }
                                             }
                                          case -420417740:
                                             i.clear();
                                             Iterator var99 = k.values().iterator();
                                             var21 = 1327932453 + (1830553773) - (-1405338612);

                                             while (true) {
                                                switch (var21) {
                                                   case 268857539:
                                                      return;
                                                   case 268857540:
                                                      LongOpenHashSet var102 = (LongOpenHashSet)var99.next();
                                                      i.addAll(var102);
                                                      var21 = (1327932453)
                                                         + (1830553773)
                                                         - (-1405338612);
                                                      break;
                                                   case 268857541:
                                                      bB.r(
                                                         1000,
                                                         11,
                                                         (boolean)(0),
                                                         Float.intBitsToFloat(1073741824),
                                                         -1
                                                      );
                                                      hE.a();
                                                      var21 = -1597285221;
                                                      var21 = bM.aC(var21, -639766328);
                                                      break;
                                                   case 268857542:
                                                   default:
                                                      if (var99.hasNext()) {
                                                         var21 = 676158883;
                                                         var21 = bM.bi(var21, 1282520589);
                                                      } else {
                                                         var21 = Math.max(138640604, -1919359633)
                                                               + (480165224)
                                                               + -1308753246
                                                            ^ -957985755;
                                                      }
                                                }
                                             }
                                          case -420417739:
                                             label569: {
                                                try {
                                                   if (var6 == null) {
                                                      break label569;
                                                   }
                                                } catch (IOException | RuntimeException var48) {
                                                   var10000 = var48;
                                                   var21 = 1274671985;
                                                   var21 = bM.bm(var21, -367367472);
                                                   switch (var21) {
                                                      case -982131225:
                                                         throw null;
                                                      case -982131224:
                                                      default:
                                                         break label951;
                                                   }
                                                }

                                                var21 = -1890913335 * 1535313719 - 565112829;
                                                break;
                                             }

                                             var21 = (
                                                   Math.max(1518577957 ^ -1731638190, 1357149418)
                                                      ^ -550078376
                                                )
                                                - -1461641868;
                                             break;
                                          case -420417738:
                                             ua.l(Float.intBitsToFloat(1073741824));
                                             return;
                                          case -420417737:
                                             if (k.keySet().retainAll(var3.keySet())) {
                                                var21 = 510338483;
                                                var21 = bM.bh(var21, -1689410617);
                                             } else {
                                                var21 = (874098738 ^ 1238850934 ^ 733127885)
                                                   - 1871403597;
                                             }
                                             break;
                                          case -420417736:
                                             return;
                                          case -420417735:
                                             var2 = 1;
                                             var21 = (874098738 ^ 1238850934 ^ 733127885)
                                                - 1871403597;
                                             break;
                                          case -420417734:
                                             try {
                                                var2 = i(var5, var4, var0, var3);
                                             } catch (Throwable var28) {
                                                var10000 = var28;
                                                var21 = 1699827956;
                                                var21 = bM.bk(var21, -1857624220);
                                                switch (var21) {
                                                   case -1913118212:
                                                      return;
                                                   case -1913118211:
                                                   default:
                                                      break label752;
                                                }
                                             } catch (IOException | RuntimeException var29) {
                                                var10000 = var29;
                                                var21 = 1274671985;
                                                var21 = bM.bm(var21, -367367472);
                                                switch (var21) {
                                                   case -982131225:
                                                      throw null;
                                                   case -982131224:
                                                   default:
                                                      break label951;
                                                }
                                             }

                                             var21 = -572698353;
                                             var21 = bM.bf(var21, 1161770611);
                                             break;
                                          case -420417733:
                                          default:
                                             label725: {
                                                try {
                                                   if (var101 > 4096) {
                                                      break label725;
                                                   }
                                                } catch (Throwable var88) {
                                                   var10000 = var88;
                                                   var21 = 1699827956;
                                                   var21 = bM.bk(var21, -1857624220);
                                                   switch (var21) {
                                                      case -1913118212:
                                                         return;
                                                      case -1913118211:
                                                      default:
                                                         break label752;
                                                   }
                                                } catch (IOException | RuntimeException var89) {
                                                   var10000 = var89;
                                                   var21 = 1274671985;
                                                   var21 = bM.bm(var21, -367367472);
                                                   switch (var21) {
                                                      case -982131225:
                                                         throw null;
                                                      case -982131224:
                                                      default:
                                                         break label951;
                                                   }
                                                }

                                                var21 = -1275011026 * (1293672947) ^ -95955305;
                                                break;
                                             }

                                             var21 = -1889508434;
                                             var21 = bM.aJ(var21, 1364781087);
                                             break;
                                          case -420417732:
                                             j.keySet().retainAll(var3.keySet());
                                             if (var2 == 0) {
                                                var21 = Math.max(
                                                      (2128639977 / 10 ^ 406207981) - 499674597,
                                                      -788987392
                                                   )
                                                   - (265083123);
                                             } else {
                                                var21 = (-268173793 ^ 1263716638 ^ -1962606717)
                                                   + -1231345998;
                                             }
                                             break;
                                          case -420417731:
                                             label563: {
                                                try {
                                                   if (!fd.a()) {
                                                      break label563;
                                                   }
                                                } catch (Throwable var46) {
                                                   var10000 = var46;
                                                   var21 = 1699827956;
                                                   var21 = bM.bk(var21, -1857624220);
                                                   switch (var21) {
                                                      case -1913118212:
                                                         return;
                                                      case -1913118211:
                                                      default:
                                                         break label752;
                                                   }
                                                } catch (IOException | RuntimeException var47) {
                                                   var10000 = var47;
                                                   var21 = 1274671985;
                                                   var21 = bM.bm(var21, -367367472);
                                                   switch (var21) {
                                                      case -982131225:
                                                         throw null;
                                                      case -982131224:
                                                      default:
                                                         break label951;
                                                   }
                                                }

                                                var21 = 1483280119;
                                                var21 = bM.aL(var21, -629890236);
                                                break;
                                             }

                                             var21 = -1889508434;
                                             var21 = bM.aK(var21, 2043992878);
                                             break;
                                          case -420417730:
                                             var21 = (384755300) * -1730293551 - 832465005;
                                       }
                                    }
                              }
                           }
                        }

                        Throwable var103;
                        label437: {
                           label436: {
                              try {
                                 var103 = var10000;
                                 if (var6 == null) {
                                    break label436;
                                 }
                              } catch (IOException | RuntimeException var27) {
                                 var10000 = var27;
                                 var21 = 1274671985;
                                 var21 = bM.bm(var21, -367367472);
                                 switch (var21) {
                                    case -982131225:
                                       throw null;
                                    case -982131224:
                                    default:
                                       break label951;
                                 }
                              }

                              var21 = Math.max(724555690, -1541544376) * (-1476816247) - 396978276
                                 ^ 195700054;
                              break label437;
                           }

                           var21 = ((-279665786) + 1058861102) / 15
                              - 255120048;
                        }

                        label431:
                        while (true) {
                           switch (var21) {
                              case -203173697:
                                 throw null;
                              case -203173696:
                              default:
                                 try {
                                    var6.close();
                                 } catch (Throwable var25) {
                                    var10000 = var25;
                                    var21 = -897519568;
                                    var21 = bM.bl(var21, -1944142106);
                                    switch (var21) {
                                       case -1177602078:
                                          aA.h(
                                             127,
                                             3,
                                             1000,
                                             2,
                                             (boolean)((int)2002886160L ^ true),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("bb8vgf59e6kj1", 32) ^ -8479169269536173471L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1hkt0k9cl1dgn", 32) ^ -6403097626047105513L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3ltlcd8nff2on", 32) ^ 8860458888952515351L),
                                             (boolean)((int)384568637L ^ true)
                                          );
                                          rj.j(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("21t1bla3l3qdj", 32) ^ -6988412710357440077L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("65ogpegb35c4", 32) ^ 4849832315485001092L),
                                             2.0,
                                             (boolean)(1),
                                             false,
                                             8
                                          );
                                       case -1177602077:
                                    }

                                    try {
                                       Throwable var104 = var10000;
                                       var103.addSuppressed(var104);
                                    } catch (IOException | RuntimeException var23) {
                                       var10000 = var23;
                                       var21 = 1274671985;
                                       var21 = bM.bm(var21, -367367472);
                                       switch (var21) {
                                          case -982131225:
                                             throw null;
                                          case -982131224:
                                          default:
                                             break label431;
                                       }
                                    }

                                    var21 = (-279665786 + 1058861102) / 15
                                       - 255120048;
                                    break;
                                 } catch (IOException | RuntimeException var26) {
                                    var10000 = var26;
                                    var21 = 1274671985;
                                    var21 = bM.bm(var21, -367367472);
                                    switch (var21) {
                                       case -982131225:
                                          throw null;
                                       case -982131224:
                                       default:
                                          break label431;
                                    }
                                 }

                                 var21 = (1524252038)
                                    - -1902495392
                                    - 1830872153
                                    - (1785789269)
                                    + -10196947
                                    - 3062756;
                                 break;
                              case -203173695:
                                 var21 = ((-279665786) + 1058861102) / 15 - 255120048;
                                 break;
                              case -203173694:
                                 try {
                                    throw var103;
                                 } catch (IOException | RuntimeException var22) {
                                    var10000 = var22;
                                    var21 = 1274671985;
                                    var21 = bM.bm(var21, -367367472);
                                    switch (var21) {
                                       case -982131225:
                                          throw null;
                                       case -982131224:
                                       default:
                                          break label431;
                                    }
                                 }
                           }
                        }
                     }

                     IOException var100 = var10000;
                     ReportOnce.report("AutoBuild team completion read", var100);
                     return;
                  case 180531671:
                     return;
               }
            case -1446064665:
               return;
            case -1446064664:
            default:
               if (!Files.isDirectory(l)) {
                  var21 = Math.max(-1828523336 / 15, 1466910673)
                     - (-1165621726)
                     - (-567810705)
                     - (351440473);
               } else {
                  var21 = 1546411478 * (-605590701) * 1945825583 - (-747354088);
               }
               break;
            case -1446064663:
               VelocityPlusPlusBridge.shouldCancelExplosionKnockback();
               aG.g(Long.parseUnsignedLong("fcopjr89t4v34", 32) ^ -692652905956475803L, Long.parseUnsignedLong("4pd0ssk9niumn", 32) ^ 5527074412890258134L);
               var21 = ((1547185068) / (14) - (-331470443)) / 4
                  + (408177841)
                  + -1910033441;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static boolean i(List<Path> var0, String var1, long var2, Map<Path, Long> var4) throws IOException {
      int var15 = 1470820255;
      var15 = bM.ah(var15, 1255493570);
      switch (var15) {
         case -375603837:
         default:
            int var5 = 0;
            Iterator var6 = var0.iterator();
            var15 = -663129454;
            var15 = bM.Q(var15, -35047494);

            label181:
            while (true) {
               Path var7;
               switch (var15) {
                  case -1195680693:
                     return (boolean)var5;
                  case -1195680692:
                     var7 = (Path)var6.next();
                     String var8 = var7.getFileName().toStrinif (var8.equals(var1)) {
                        var15 = ((893845069) + 392672181 ^ -2111939273)
                              - (1587598808)
                           ^ 1373050520;
                     } else {
                        var15 = -1601803289;
                        var15 = bM.T(var15, -46611945);
                     }
                     break;
                  case -1195680691:
                  default:
                     if (var6.hasNext()) {
                        var15 = 1117706786;
                        var15 = bM.S(var15, 804617360);
                     } else {
                        var15 = 673998204;
                        var15 = bM.R(var15, -1443152687);
                     }
                     continue;
                  case -1195680690:
                     ua.e(
                        Double.longBitsToDouble(Long.parseUnsignedLong("ej7qv5p6542ou", 32) ^ -6216270208201258210L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1jmlge37qun0i", 32) ^ 2750204521030310930L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("aaf7fo46adf1f", 32) ^ -1937410127256175569L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("40lcd9tqgv6rm", 32) ^ 34776794541300598L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("th1sgs1slkfv", 32) ^ 3541021757601927679L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6scqelovi5vhv", 32) ^ 5891639247821274687L)
                     );
                     var15 = -1008803598;
                     var15 = bM.M(var15, 1858910243);
                     continue;
               }

               while (true) {
                  switch (var15) {
                     case 566693827:
                        long var9 = Files.getLastModifiedTime(var7).toMillis();
                        if (var2 - var9 > (Long.parseUnsignedLong("c26s6jg24o352", 32) ^ -4531880595360998494L)) {
                           var15 = Math.max(
                                    -2035690974 + 1607973931 ^ -985567297,
                                    -481818117
                                 )
                                 * -260727673
                              + -289118137;
                        } else {
                           var15 = 1862471758;
                           var15 = bM.V(var15, -647717928);
                        }

                        Long var11;
                        switch (var15) {
                           case 1992623844:
                              throw null;
                           case 1992623845:
                           default:
                              var15 = -663129454;
                              var15 = bM.W(var15, 1358392757);
                              continue label181;
                           case 1992623846:
                              var4.put(var7, var9);
                              var11 = j.get(var7);
                              if (var11 != null) {
                                 var15 = 2114745328;
                                 var15 = bM.Y(var15, -1061117037);
                              } else {
                                 var15 = -537277024;
                                 var15 = bM.X(var15, 1845704156);
                              }
                        }

                        while (true) {
                           switch (var15) {
                              case -1177137226:
                                 var15 = -663129454;
                                 var15 = bM.aa(var15, 268471022);
                                 continue label181;
                              case -1177137225:
                                 label206: {
                                    label167: {
                                       label184: {
                                          BufferedInputStream var12;
                                          try {
                                             var12 = new BufferedInputStream(Files.newInputStream(var7));
                                          } catch (IOException | RuntimeException var24) {
                                             var15 = 992410454;
                                             var15 = bM.ag(var15, -519256302);
                                             switch (var15) {
                                                case -686727989:
                                                default:
                                                   break label184;
                                                case -686727988:
                                                   return (boolean)(1);
                                             }
                                          }

                                          var15 = -72386415;
                                          var15 = bM.ab(var15, 1755608636);

                                          label162:
                                          while (true) {
                                             switch (var15) {
                                                case -1654130549:
                                                   try {
                                                      var12.close();
                                                   } catch (IOException | RuntimeException var21) {
                                                      var15 = 992410454;
                                                      var15 = bM.ag(var15, -519256302);
                                                      switch (var15) {
                                                         case -686727989:
                                                         default:
                                                            break label162;
                                                         case -686727988:
                                                            return (boolean)(1);
                                                      }
                                                   }

                                                   var15 = -1407846085;
                                                   var15 = bM.ac(var15, -1864128341);
                                                   break;
                                                case -1654130548:
                                                default:
                                                   try {
                                                      k.put(var7, l(var12));
                                                      j.put(var7, var9);
                                                      var5 = 1;
                                                   } catch (Throwable var22) {
                                                      Throwable var10000 = var22;
                                                      var15 = (
                                                               1729480946 - (957184899) - (332854324)
                                                                  ^ 492300425
                                                            )
                                                            * -210535963
                                                         ^ 1395347478;

                                                      while (true) {
                                                         switch (var15) {
                                                            case -1560590805:
                                                               gt.n(
                                                                  (boolean)(0),
                                                                  (boolean)((int)-1307193278L ^ true),
                                                                  (boolean)((int)1256918285L ^ true),
                                                                  (boolean)(0),
                                                                  (boolean)((int)6198236L ^ true),
                                                                  (boolean)((int)-722493831L ^ true),
                                                                  (boolean)((int)-1052321822L ^ true)
                                                               );
                                                               var15 = 722151261;
                                                               var15 = bM.P(var15, -1380379056);
                                                               break;
                                                            case -1560590804:
                                                            default:
                                                               Throwable var13;
                                                               try {
                                                                  var13 = var10000;
                                                               } catch (IOException | RuntimeException var20) {
                                                                  var15 = 992410454;
                                                                  var15 = bM.ag(var15, -519256302);
                                                                  switch (var15) {
                                                                     case -686727989:
                                                                     default:
                                                                        break label162;
                                                                     case -686727988:
                                                                        return (boolean)(1);
                                                                  }
                                                               }

                                                               var15 = -862417640;
                                                               var15 = bM.ad(var15, 1148595061);

                                                               while (true) {
                                                                  switch (var15) {
                                                                     case -1077293340:
                                                                        var15 = 1436199843;
                                                                        var15 = bM.ae(var15, -1530457706);
                                                                        break;
                                                                     case -1077293339:
                                                                        break label206;
                                                                     case -1077293338:
                                                                        try {
                                                                           throw var13;
                                                                        } catch (IOException | RuntimeException var16) {
                                                                           var15 = 992410454;
                                                                           var15 = bM.ag(var15, -519256302);
                                                                           switch (var15) {
                                                                              case -686727989:
                                                                              default:
                                                                                 break label162;
                                                                              case -686727988:
                                                                                 return (boolean)(1);
                                                                           }
                                                                        }
                                                                     case -1077293337:
                                                                     default:
                                                                        try {
                                                                           var12.close();
                                                                        } catch (Throwable var18) {
                                                                           var10000 = var18;
                                                                           var15 = (404916117) * 76282227
                                                                              ^ 137170259;
                                                                           switch (var15) {
                                                                              case 1466227132:
                                                                              default:
                                                                                 try {
                                                                                    Throwable var14 = var10000;
                                                                                    var13.addSuppressed(var14);
                                                                                 } catch (IOException | RuntimeException var17) {
                                                                                    var15 = 992410454;
                                                                                    var15 = bM.ag(var15, -519256302);
                                                                                    switch (var15) {
                                                                                       case -686727989:
                                                                                       default:
                                                                                          break label162;
                                                                                       case -686727988:
                                                                                          return (boolean)(1);
                                                                                    }
                                                                                 }

                                                                                 var15 = 1436199843;
                                                                                 var15 = bM.af(var15, 2057441901);
                                                                                 continue;
                                                                              case 1466227133:
                                                                                 throw null;
                                                                           }
                                                                        } catch (IOException | RuntimeException var19) {
                                                                           var15 = 992410454;
                                                                           var15 = bM.ag(var15, -519256302);
                                                                           switch (var15) {
                                                                              case -686727989:
                                                                              default:
                                                                                 break label162;
                                                                              case -686727988:
                                                                                 return (boolean)(1);
                                                                           }
                                                                        }

                                                                        var15 = Math.max(
                                                                              (2047380462)
                                                                                 - -1918144971
                                                                                 - -1755401277,
                                                                              976790756
                                                                           )
                                                                           - -1791714542;
                                                                  }
                                                               }
                                                         }
                                                      }
                                                   } catch (IOException | RuntimeException var23) {
                                                      var15 = 992410454;
                                                      var15 = bM.ag(var15, -519256302);
                                                      switch (var15) {
                                                         case -686727989:
                                                         default:
                                                            break label162;
                                                         case -686727988:
                                                            return (boolean)(1);
                                                      }
                                                   }

                                                   var15 = (
                                                            Math.max(1195125474, -1766348463)
                                                               + (-1003581045)
                                                         )
                                                         * (23191079)
                                                      + (731725136)
                                                      - (-1389658272);
                                                   break;
                                                case -1654130547:
                                                   break label206;
                                                case -1654130546:
                                                   var15 = Math.max(316157094, -1191208432) + 564618534;
                                                   break label167;
                                             }
                                          }
                                       }

                                       var15 = Math.max(316157094, -1191208432) + 564618534;
                                    }

                                    switch (var15) {
                                       case 880775627:
                                          vi.a();
                                       case 880775628:
                                       default:
                                          var15 = (-663129454 + (-1777931444) + (730793357))
                                                / (11)
                                             - (1040201824);
                                          continue label181;
                                    }
                                 }

                                 uJ.u(
                                    8,
                                    2,
                                    1,
                                    10,
                                    0,
                                    Float.intBitsToFloat(-1073741824)
                                 );
                                 aA.d(
                                    6,
                                    1,
                                    1,
                                    100,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6vdh1opfkko3g", 32) ^ 8049658519857291376L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7e76p60hi9bmv", 32) ^ 5254813666005790431L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bob6e7988ppti", 32) ^ -4887304745748994126L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5f96c3tp5jqis", 32) ^ 1703710994487437916L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("887bhqdgmmgcv", 32) ^ -4307286415916711521L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("9oa15e8mbng3c", 32) ^ 2582855558603980908L),
                                    1,
                                    3,
                                    1000,
                                    0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("akcg2g6592fbb", 32) ^ -6182876583027458709L)
                                 );
                                 return (boolean)(1);
                              case -1177137224:
                              default:
                                 if (var11 == var9) {
                                    var15 = 1073886398;
                                    var15 = bM.Z(var15, 140145520);
                                 } else {
                                    var15 = Math.max(
                                          -894864060 / (10),
                                          -1469589973
                                       )
                                       ^ 1132250125;
                                 }
                                 break;
                              case -1177137223:
                                 ja.j(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("eqvn44rq8t5eg", 32) ^ 5948943013765879248L),
                                    2.0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("4tui1fd9acral", 32) ^ 1054758735658249557L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("2djgeiqm8scic", 32) ^ 7410126277187613260L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8n3c1c71ap55k", 32) ^ -5445554117543160652L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("c6m7ea5q304en", 32) ^ -240680546455252521L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8pjlh7ki03hvo", 32) ^ -5530788416209172488L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("an3roa8rb61o1", 32) ^ -6084512277053896959L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6vgm3p09dt22q", 32) ^ -3444475500907558822L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d505jru5rmaqf", 32) ^ -7890108774449730737L)
                                 );
                                 gM.l(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("dkh1hmff8od2i", 32) ^ -2718993626422299566L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d449eh3bgje7l", 32) ^ -3309813085882435339L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3j1gq9c1imdfu", 32) ^ -8757783515897317890L),
                                    1
                                 );
                                 var15 = 1242717961;
                                 var15 = bM.O(var15, -1797901450);
                           }
                        }
                     case 566693828:
                        br.c((boolean)((int)790417574L ^ true), 1);
                        var15 = -1804684758;
                        var15 = bM.N(var15, 1838017439);
                        break;
                     case 566693829:
                     default:
                        var15 = -663129454;
                        var15 = bM.U(var15, 77658010);
                        continue label181;
                  }
               }
            }
         case -375603836:
            throw null;
      }
   }

   public static void j(LongOpenHashSet var0, OutputStream var1) throws IOException {
      int var3 = -1828142934;
      var3 = bM.bw(var3, 880779128);

      while (true) {
         switch (var3) {
            case 530773943:
               if (var0.size() <= 2000000) {
                  var3 = (Math.max(1130789525 * 1027344273, 999485535) ^ -1318145589)
                     - -899057925
                     - (-1594895648);
               } else {
                  var3 = (-382414171) * (902963735) * (689399511)
                     ^ 1209768687
                     ^ -1964634015;
               }
               break;
            case 530773944:
            default:
               if (fd.a()) {
                  var3 = Math.max(-2071020054, 1556387583) / 6
                     + (-402151351)
                     + (673527364);
               } else {
                  var3 = (-382414171) * (902963735) * (689399511)
                     ^ 1209768687
                     ^ -1964634015;
               }
               break;
            case 530773945:
               byte[] var2 = fd.i(var0.toLongArray());
               if (var2 != null) {
                  var3 = (1811967064 - (1258456587) - (570191838))
                        * (-1193774521)
                     - (-47952916);
                  switch (var3) {
                     case 413727452:
                        bB.l(11);
                        nd.a();
                     case 413727453:
                     default:
                        var1.write(var2);
                        var1.flush();
                        return;
                  }
               }

               var3 = -382414171;
               var3 = bM.bv(var3, 570524055);
               break;
            case 530773946:
               throw null;
            case 530773947:
               k(var0, var1);
               return;
         }
      }
   }

   private static void k(LongOpenHashSet var0, OutputStream var1) throws IOException {
      int var4 = -401080383;
      var4 = bM.t(var4, 1784921396);

      while (true) {
         switch (var4) {
            case -2137976459:
               nq.e(
                  31,
                  2,
                  2,
                  2,
                  100,
                  6
               );
               var4 = -311596683;
               var4 = bM.p(var4, 280684159);
               break;
            case -2137976458:
            default:
               DataOutputStream var2 = new DataOutputStream(var1);
               var2.writeInt(1095521347);
               var2.writeInt(var0.size());
               LongIterator var3 = var0.iterator();
               var4 = -1176155991 * (-1053875015) - 1377762646;

               while (true) {
                  switch (var4) {
                     case 47270091:
                     default:
                        if (var3.hasNext()) {
                           var4 = 1989200709;
                           var4 = bM.r(var4, 2048611733);
                        } else {
                           var4 = -1591576757;
                           var4 = bM.q(var4, 897047930);
                        }
                        break;
                     case 47270092:
                        return;
                     case 47270093:
                        var2.flush();
                        return;
                     case 47270094:
                        var2.writeLong(var3.nextLong());
                        var4 = -1176155991;
                        var4 = bM.s(var4, 1691934856);
                  }
               }
         }
      }
   }

   public static LongOpenHashSet l(InputStream var0) throws IOException {
      int var15 = (((-547885573) - (-818310575)) * (-728350091) ^ -207381775)
            / 3
         + -890580106;

      while (true) {
         switch (var15) {
            case -371925282:
               byte[] var1 = var0.readNBytes(8);
               if (var1.length == (8)) {
                  var15 = (
                           Math.max(1809300993 - (-460814216), -1484825398)
                              + 1987105934
                        )
                        * (-967905705)
                     ^ -732523973;
               } else {
                  var15 = Math.max(
                        -1895911646 / (2), 223948741
                     )
                     - (-967628560);
               }

               int var2;
               switch (var15) {
                  case 1191577299:
                  default:
                     var2 = fd.j(var1);
                     if (var2 != -2147483648) {
                        var15 = -2034151906;
                        var15 = bM.v(var15, -1359873879);
                     } else {
                        var15 = 251248046 + 617785880 - (484992779);
                     }
                     break;
                  case 1191577300:
                     throw null;
                  case 1191577301:
                     return m(new ByteArrayInputStream(var1));
               }

               while (true) {
                  switch (var15) {
                     case 384041142:
                        vE.a();
                        av.a();
                     case 384041146:
                     default:
                        if (var2 == (-2)) {
                           var15 = 1370944101;
                           var15 = bM.x(var15, 1677660715);
                        } else {
                           var15 = -1586618455;
                           var15 = bM.w(var15, -534400222);
                        }
                        break;
                     case 384041143:
                        if (var2 == (-3)) {
                           var15 = Math.max(Math.max(300841020, -60981409), -32653532)
                              - (-83200124);
                        } else {
                           var15 = 251248046;
                           var15 = bM.y(var15, 343309382);
                        }
                        break;
                     case 384041144:
                        int var16 = (var1[4] & (255)) << (24)
                           | (var1[5] & (255)) << 16
                           | (var1[6] & (255)) << 8
                           | var1[7] & 255;
                        throw new IOException("bad entry count " + var16);
                     case 384041145:
                        throw new IOException("not a team completion file");
                     case 384041147:
                        int var3 = (var1[0] & (255)) << 24
                           | (var1[1] & (255)) << 16
                           | (var1[2] & 255) << 8
                           | var1[3] & 255;
                        if (var3 != 1095521347) {
                           var15 = 655258199;
                           var15 = bM.z(var15, -1293474150);
                        } else {
                           var15 = Math.max(Math.max(1638749185, -1450483533), -496738767) - (1085911011);
                        }

                        int var4;
                        switch (var15) {
                           case 552838172:
                           default:
                              throw new IOException("not a team completion file");
                           case 552838173:
                              oU.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bmo80gokadffr", 32) ^ -332984321241072133L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3rsp5fbrfrk9g", 32) ^ 145000823066054960L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("blsqddcbiobe4", 32) ^ 361217517465382340L)
                              );
                              return null;
                           case 552838174:
                              var4 = (var1[4] & 255) << (24)
                                 | (var1[5] & 255) << (16)
                                 | (var1[6] & (255)) << (8)
                                 | var1[7] & 255;
                              if (var4 >= 0) {
                                 var15 = (
                                       Math.max(
                                             -1532513925 / (2) + -2000096817,
                                             -1953754882
                                          )
                                          ^ 60354620
                                    )
                                    + -1222504974;
                              } else {
                                 var15 = -989332251 / (5) ^ -74283893;
                              }
                        }

                        while (true) {
                           switch (var15) {
                              case 262555810:
                                 throw null;
                              case 262555811:
                              default:
                                 if (var4 > (2000000)) {
                                    var15 = -989332251;
                                    var15 = bM.A(var15, 1388653236);
                                 } else {
                                    var15 = Math.max((-1068496468) - -1132390237, 1841219830) / 8
                                       + 2065622658
                                       - (2033219324);
                                 }
                                 break;
                              case 262555812:
                                 int var5 = var4 * (8);
                                 byte[] var6 = new byte[(8) + var5];
                                 System.arraycopy(var1, 0, var6, 0, 8);
                                 int var7 = var0.readNBytes(var6, 8, var5);
                                 if (var7 < var5) {
                                    var15 = 797183842;
                                    var15 = bM.C(var15, -1939451934);
                                 } else {
                                    var15 = 632096896;
                                    var15 = bM.B(var15, -898928950);
                                 }

                                 long[] var8;
                                 switch (var15) {
                                    case -878511056:
                                    default:
                                       throw new EOFException();
                                    case -878511055:
                                       lo.j(10, 1, 13);
                                    case -878511054:
                                       var8 = fd.k(var6);
                                       if (var8 != null) {
                                          var15 = -744581518
                                             - (-11993126)
                                             + (515099925);
                                       } else {
                                          var15 = -2017920562;
                                          var15 = bM.D(var15, -1717828528);
                                       }
                                 }

                                 while (true) {
                                    switch (var15) {
                                       case -217488467:
                                       default:
                                          if (var8.length == var4) {
                                             var15 = -1878893361;
                                             var15 = bM.F(var15, -1842763977);
                                          } else {
                                             var15 = -2017920562;
                                             var15 = bM.E(var15, -397017964);
                                          }
                                          break;
                                       case -217488466:
                                          return null;
                                       case -217488465:
                                          LongOpenHashSet var17 = new LongOpenHashSet(Math.max(16, var4));
                                          long[] var18 = var8;
                                          int var19 = var18.length;
                                          int var20 = 0;
                                          var15 = -975019677;
                                          var15 = bM.G(var15, -1969022610);

                                          while (true) {
                                             switch (var15) {
                                                case 1081148518:
                                                   throw null;
                                                case 1081148519:
                                                   return var17;
                                                case 1081148520:
                                                default:
                                                   if (var20 < var19) {
                                                      var15 = -1470770191 / 2 + (1816533616);
                                                   } else {
                                                      var15 = -370870134;
                                                      var15 = bM.H(var15, -1535749280);
                                                   }
                                                   break;
                                                case 1081148521:
                                                   long var13 = var18[var20];
                                                   var17.add(var13);
                                                   var20++;
                                                   var15 = ((-975019677) / 9 ^ -1093222016)
                                                      + (-116075385);
                                             }
                                          }
                                       case -217488464:
                                          LongOpenHashSet var9 = new LongOpenHashSet(Math.max(16, var4));
                                          int var10 = 0;
                                          var15 = -1791508750;
                                          var15 = bM.I(var15, -231052065);

                                          while (true) {
                                             switch (var15) {
                                                case 1025749098:
                                                   return var9;
                                                case 1025749099:
                                                   int var11 = 8 + var10 * 8;
                                                   long var12 = (long)(var6[var11] & (255)) << 56
                                                      | (long)(var6[var11 + 1] & 255) << 48
                                                      | (long)(var6[var11 + 2] & (255))
                                                         << 40
                                                      | (long)(var6[var11 + (3)] & 255)
                                                         << 32
                                                      | (long)(var6[var11 + 4] & (255))
                                                         << (24)
                                                      | (long)(var6[var11 + (5)] & (255))
                                                         << (16)
                                                      | (long)(var6[var11 + 6] & (255))
                                                         << 8
                                                      | var6[var11 + 7] & (255);
                                                   var9.add(var12);
                                                   var10++;
                                                   var15 = -1791508750;
                                                   var15 = bM.L(var15, 1306554294);
                                                   break;
                                                case 1025749100:
                                                   iC.w(
                                                      15,
                                                      -1,
                                                      -1,
                                                      0,
                                                      2,
                                                      5
                                                   );
                                                   return var9;
                                                case 1025749101:
                                                default:
                                                   if (var10 < var4) {
                                                      var15 = -1493981880;
                                                      var15 = bM.K(var15, -843312101);
                                                   } else {
                                                      var15 = 2053413530;
                                                      var15 = bM.J(var15, -1506225515);
                                                   }
                                             }
                                          }
                                    }
                                 }
                              case 262555813:
                                 throw new IOException("bad entry count " + var4);
                           }
                        }
                  }
               }
            case -371925281:
               return m(var0);
            case -371925280:
               throw null;
            case -371925279:
            default:
               if (fd.a()) {
                  var15 = 779772412;
                  var15 = bM.u(var15, -766804260);
               } else {
                  var15 = Math.max(-245867989, 729229475) + -1101154756;
               }
         }
      }
   }

   private static LongOpenHashSet m(InputStream var0) throws IOException {
      DataInputStream var1;
      int var2;
      int var9;
      var9 = (-22310468) / 15 - (515558873);
      label41:
      switch (var9) {
         case -517046237:
         default:
            var1 = new DataInputStream(var0);
            if (var1.readInt() != (1095521347)) {
               var9 = -1803756390;
               var9 = bM.bn(var9, 1746818826);
            } else {
               var9 = (494633693 - 1421913938) / (13)
                  + (787797686)
                  - 1388174935;
            }

            switch (var9) {
               case -671706499:
               default:
                  throw new IOException("not a team completion file");
               case -671706497:
                  sZ.v();
                  FluidWork.Supply.values();
               case -671706498:
                  var2 = var1.readInt();
                  if (var2 >= 0) {
                     var9 = -1904183675;
                     var9 = bM.bp(var9, -1596231200);
                  } else {
                     var9 = -1505998170;
                     var9 = bM.bo(var9, -325773084);
                  }
                  break label41;
            }
         case -517046236:
            throw null;
      }

      while (true) {
         switch (var9) {
            case -21540414:
               return null;
            case -21540413:
               throw new IOException("bad entry count " + var2);
            case -21540412:
               LongOpenHashSet var3 = new LongOpenHashSet(Math.max(16, var2));
               int var4 = 0;
               var9 = -410469373;
               var9 = bM.bq(var9, -1957050659);

               while (true) {
                  switch (var9) {
                     case -18768799:
                        return var3;
                     case -18768798:
                     default:
                        if (var4 < var2) {
                           var9 = Math.max(1629676612 ^ -339673870, -1153723095)
                                 * 152302407
                              ^ 29807932;
                        } else {
                           var9 = -1373370205;
                           var9 = bM.br(var9, -450773996);
                        }
                        break;
                     case -18768797:
                        var3.add(var1.readLong());
                        var4++;
                        var9 = Math.max(
                              -410469373 / (11) / (8)
                                 - (1961159698),
                              226049242
                           )
                           - (244818040);
                        break;
                     case -18768796:
                        throw null;
                  }
               }
            case -21540411:
            default:
               if (var2 > 2000000) {
                  var9 = ((-1505998170) - 240768273) * 1175655239 - (779786261)
                     ^ -961920259;
               } else {
                  var9 = Math.max(
                        Math.max(
                           (-1414364680) / 4 / 15, -1452454686
                        ),
                        1722179354
                     )
                     ^ -1743712546;
               }
         }
      }
   }

}
