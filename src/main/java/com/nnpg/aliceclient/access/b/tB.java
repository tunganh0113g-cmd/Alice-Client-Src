package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FovBridge;
import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import com.nnpg.aliceclient.render.Projection;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.ReportOnce;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.math.BlockPos;

public final class tB {
   public static final long a = 5000L;
   public static final long b = 5000L;
   public static final long c = 21600000L;
   private static final int d = 4096;
   private static final Map<BlockPos, iM> e = new HashMap<>();
   private static final Map<BlockPos, iM> f = new HashMap<>();
   private static final Map<Path, Long> g = new HashMap<>();
   private static final Map<Path, Map<BlockPos, iM>> h = new HashMap<>();
   private static Path i;
   private static String j;
   private static boolean k;
   private static final int[] l = new int[1];
   private static long m;
   private static long n;
private tB() {
   }

   public static void a(String var0, String var1) {
      int var7 = Math.max((-1640033932) - -625576863 + -535087462, 375266973)
         + (1499796260);

      while (true) {
         Path var2;
         switch (var7) {
            case 1875063229:
               if (var1 == null) {
                  var7 = 1171584016;
                  var7 = eE.aP(var7, 2141046792);
               } else {
                  var7 = 369300179;
                  var7 = eE.aO(var7, -999610516);
               }
               continue;
            case 1875063230:
               var2 = sW.E(var0);
               if (var2.equals(i)) {
                  var7 = Math.max(741529901 / 16, -661249601)
                        - -431115513
                     ^ 1185403994
                     ^ -1423050857;
               } else {
                  var7 = (921775572) / 8 * (-904869893) + 1732036075;
               }
               break;
            case 1875063231:
               throw null;
            case 1875063232:
               c();
               return;
            case 1875063233:
            default:
               if (var0 != null) {
                  var7 = (-1741918161) * 1418307357 - (1693497947) ^ 632197701;
               } else {
                  var7 = 1171584016;
                  var7 = eE.aN(var7, 1344655513);
               }
               continue;
         }

         while (true) {
            switch (var7) {
               case -234923706:
               default:
                  if (var1.equals(j)) {
                     var7 = (741442106) / (15) / 13 ^ -238723620;
                  } else {
                     var7 = 921775572;
                     var7 = eE.aQ(var7, -1524310652);
                  }
                  break;
               case -234923705:
                  return;
               case -234923704:
                  throw null;
               case -234923703:
                  c();
                  i = var2;
                  j = var1;
                  Path var3 = i.resolve(sW.F(j) + ".skip");
                  if (Files.isRegularFile(var3)) {
                     var7 = -1944778179;
                     var7 = eE.aS(var7, -59132548);
                  } else {
                     var7 = -511063164;
                     var7 = eE.aR(var7, -972230375);
                  }

                  label74:
                  while (true) {
                     switch (var7) {
                        case 777622101:
                        default:
                           long var4 = System.currentTimeMillis();
                           var7 = (
                                 Math.max(-1956805008 ^ 1590266287, 1058666890)
                                       / 10
                                    ^ -736380758
                              )
                              - 1448247496;

                           while (true) {
                              switch (var7) {
                                 case 2080529571:
                                 default:
                                    try {
                                       Map var6 = t(Files.readAllLines(var3, StandardCharsets.UTF_8));
                                       b(e, var6, var4);
                                    } catch (IOException | RuntimeException var8) {
                                       var7 = (-2103457502 + -1346236283 - (619513522))
                                             / (13)
                                          - -1383811931
                                          + 611529364;
                                       switch (var7) {
                                          case 2012707447:
                                             gM.d(Float.intBitsToFloat(1056964608));
                                             return;
                                          case 2012707448:
                                          default:
                                             ReportOnce.report("AutoBuild team skips load", var8);
                                             var7 = -511063164;
                                             var7 = eE.aV(var7, 245796640);
                                             continue label74;
                                       }
                                    }

                                    var7 = -500681644;
                                    var7 = eE.aT(var7, -32068458);
                                    switch (var7) {
                                       case -1163855594:
                                       default:
                                          var7 = -511063164;
                                          var7 = eE.aU(var7, 984590871);
                                          continue label74;
                                       case -1163855593:
                                          fg.j(
                                             (boolean)((int)20463883L ^ true),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("f7k3c4un9gdhq", 32) ^ -5492020827889584582L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7hnianvn8kj45", 32) ^ 4097794899154979973L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("daqqb9mbvjnos", 32) ^ 7677312786417442588L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6850h8o9kd2l4", 32) ^ 6621436344810244772L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("fppmh1qfm1rbm", 32) ^ -4845924813293687434L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("ejfmcuc1un5go", 32) ^ 6223637079187494424L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("evjtjmrcbggum", 32) ^ -1166516180564294698L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("cbicnq15594n1", 32) ^ 8807237467155763937L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("16n1jd79lejrm", 32) ^ -5999864073954046090L)
                                          );
                                          qY.i();
                                          return;
                                    }
                                 case 2080529572:
                                    lN.e(-4, 9);
                                    cg.o(
                                       11,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("2ntcsmgkta80k", 32) ^ 7779296228962279444L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("e6cntlgj5k3fd", 32) ^ -2539188324063900179L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("fcb3mrcaaig2k", 32) ^ -5319746376514846636L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("ao1qcijsphhjc", 32) ^ -6050783371622562196L)
                                    );
                                    var7 = 156348263;
                                    var7 = eE.aM(var7, -1305046801);
                              }
                           }
                        case 777622102:
                           return;
                        case 777622103:
                           throw null;
                     }
                  }
            }
         }
      }
   }

   private static void b(Map<BlockPos, iM> var0, Map<BlockPos, iM> var1, long var2) {
      int var12 = -1153686526;
      var12 = eE.bX(var12, -1912167697);
      int var4;

      var12 = switch (var12) {
         case -790518855 -> throw null;
         default -> {
            var4 = var1.size();
            if (var4 > 0) {
               yield (
                     -1687871066 - -1916369000 + -202620799
                        ^ 649117809
                  )
                  + (404993337);
            } else {
               yield (
                     -2114710362 * -1182053721 * 1005622705
                        ^ -2129777002
                  )
                  - -1620146298;
            }
         }
      };

      label110:
      while (true) {
         switch (var12) {
            case 1063112755:
               ArrayList var13 = new ArrayList(var4);
               long[] var14 = new long[var4];
               long[] var7 = new long[var4];
               int var8 = 0;
               Iterator var9 = var1.entrySet().iterator();
               var12 = 455768497;
               var12 = eE.bL(var12, -1621949761);

               while (true) {
                  switch (var12) {
                     case -1478031736:
                     default:
                        if (var9.hasNext()) {
                           var12 = -126257690;
                           var12 = eE.bM(var12, -2101248740);
                        } else {
                           var12 = (-613728661)
                              - -630112339
                              - (737930261)
                              - (756485152);
                        }
                        break;
                     case -1478031735:
                        byte[] var15 = fI.n(var14, var7, var2);
                        if (var15 != null) {
                           var12 = Math.max(-1261367872, 1798752945) - (1639608134)
                              ^ 703690692;

                           while (true) {
                              switch (var12) {
                                 case 546122926:
                                    vi.d(10);
                                    eM.m(9, 2);
                                    var12 = (-1786875510)
                                          * -1714280753
                                          / (12)
                                          * 1214086647
                                       ^ -56468631;
                                    break;
                                 case 546122927:
                                 default:
                                    int var16 = 0;
                                    var12 = -1829733947;
                                    var12 = eE.bP(var12, -717512401);

                                    while (true) {
                                       switch (var12) {
                                          case 201374593:
                                          default:
                                             if (var16 < var4) {
                                                var12 = (1712270406 - (1328771450)) * (-240578257)
                                                   - (443161583);
                                             } else {
                                                var12 = -1013593626 ^ 1362865209 ^ -1632706981;
                                             }
                                             break;
                                          case 201374594:
                                             var16++;
                                             var12 = -1829733947;
                                             var12 = eE.bS(var12, 900576115);
                                             break;
                                          case 201374595:
                                             Modules.loopCategories();
                                          case 201374592:
                                             Entry var17 = (Entry)var13.get(var16);
                                             var0.put((BlockPos)var17.getKey(), (iM)var17.getValue());
                                             var12 = 752647109;
                                             var12 = eE.bR(var12, -343870800);
                                             break;
                                          case 201374596:
                                             return;
                                          case 201374597:
                                             if (var15[var16] != 0) {
                                                var12 = (1312460322) * (-891346551) - (21345970);
                                             } else {
                                                var12 = 752647109;
                                                var12 = eE.bQ(var12, 1433659358);
                                             }
                                       }
                                    }
                              }
                           }
                        }

                        var12 = 135331522;
                        var12 = eE.bO(var12, -1869096932);
                        continue label110;
                     case -1478031734:
                        iu.u(1, 0);
                        vS.m(Double.longBitsToDouble(Long.parseUnsignedLong("a2gdpc574p2p", 32) ^ 363117885661537369L), 3);
                        return;
                     case -1478031733:
                        Entry var10 = (Entry)var9.next();
                        var13.add(var10);
                        iM var11 = (iM)var10.getValue();
                        var14[var8] = var11.b();
                        var7[var8] = var11.d();
                        var8++;
                        var12 = 455768497;
                        var12 = eE.bN(var12, 613204177);
                  }
               }
            case 1063112756:
               throw null;
            case 1063112757:
               if (fI.a()) {
                  var12 = 1261792190;
                  var12 = eE.bK(var12, -1574622254);
               } else {
                  var12 = (
                        -2114710362 * -1182053721 * 1005622705
                           ^ -2129777002
                     )
                     - -1620146298;
               }
               break;
            case 1063112758:
               Iterator var5 = var1.entrySet().iterator();
               var12 = 1309570601;
               var12 = eE.bT(var12, 1562435393);

               label88:
               while (true) {
                  Entry var6;
                  switch (var12) {
                     case 1476811459:
                        eJ.j(
                           Double.longBitsToDouble(Long.parseUnsignedLong("a6phobsjou6fu", 32) ^ 2055392261277948414L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a6ufoiogglcik", 32) ^ -2055338431234788780L)
                        );
                     case 1476811461:
                        var6 = (Entry)var5.next();
                        if (n((iM)var6.getValue(), var2)) {
                           var12 = Math.max(628530389 - 12785927, -1347980387)
                                 * (-887114153)
                              + (1173546178);
                        } else {
                           var12 = ((308045861) + 48050784 + 882148213 - -965426102)
                                 / 11
                              ^ 1513106413;
                        }
                        break;
                     case 1476811460:
                        return;
                     case 1476811462:
                     default:
                        if (var5.hasNext()) {
                           var12 = -1146157576;
                           var12 = eE.bV(var12, -109997407);
                        } else {
                           var12 = -2039410010;
                           var12 = eE.bU(var12, -243489438);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var12) {
                        case -1365564477:
                           bX.t(
                              2,
                              5,
                              -1,
                              1,
                              -3
                           );
                           dk.d(5, Double.longBitsToDouble(Long.parseUnsignedLong("3o4qs9hv7r6al", 32) ^ 8950724268031580501L));
                           return;
                        case -1365564476:
                        default:
                           var0.put((BlockPos)var6.getKey(), (iM)var6.getValue());
                           var12 = (
                                    308045861
                                       + (48050784)
                                       + (882148213)
                                       - -965426102
                                 )
                                 / (11)
                              ^ 1513106413;
                           break;
                        case -1365564475:
                           var12 = 1309570601;
                           var12 = eE.bW(var12, -249871668);
                           continue label88;
                     }
                  }
               }
            case 1063112759:
            default:
               if (var4 <= 65536) {
                  var12 = -1354444883 - 1877409656;
               } else {
                  var12 = (
                        -2114710362 * -1182053721 * 1005622705
                           ^ -2129777002
                     )
                     - -1620146298;
               }
         }
      }
   }

   public static void c() {
      i = null;
      j = null;
      e.clear();
      f.clear();
      g.clear();
      h.clear();
      k = (boolean)(0);
      m = Long.parseUnsignedLong("badrssm8l1dt3", 32) ^ -5388701103698167901L;
      n = Long.parseUnsignedLong("ce39d0jjcufu6", 32) ^ -4103574186389192762L;
   }

   public static void d(BlockPos var0, long var1, int var3) {
      f(var0, var1, var3, var1);
   }

   public static void e(BlockPos var0, long var1, int var3) {
      f(var0, Long.parseUnsignedLong("7kdnv9a6tsdt3", 32) ^ 8806506817042397091L, var3, var1);
   }

   private static void f(BlockPos var0, long var1, int var3, long var4) {
      int var12 = Math.max(1363387909, 1045997099) * (168289243) + (773893582)
         ^ -1906411946;

      while (true) {
         switch (var12) {
            case -452504255:
               if (var0 == null) {
                  var12 = 819950084;
                  var12 = eE.V(var12, 524248082);
               } else {
                  var12 = Math.max(-1564478472, -1402321840) ^ 1231884564;
               }
               break;
            case -452504254:
               ey.n(
                  14,
                  2,
                  5,
                  2,
                  Float.intBitsToFloat(-1061158912),
                  1,
                  0,
                  0
               );
               jE.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7r528nl3btk4t", 32) ^ 4453295584312217757L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3bp8et53uglvc", 32) ^ -8501372326495365140L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2olfv0um1tgvi", 32) ^ 1420321665922810866L),
                  (boolean)(0),
                  11
               );
               return;
            case -452504253:
            default:
               if (i != null) {
                  var12 = -1699229896;
                  var12 = eE.U(var12, -1670219249);
               } else {
                  var12 = (819950084 * 25195155 ^ 1572783413) * 1084511447
                     - 92174170;
               }
               break;
            case -452504252:
               BlockPos var6 = var0.toImmutable();
               iM var7 = e.get(var6);
               int var8 = e.size();
               int var10000 = 1;
               int var10001 = 1;
               if (var7 != null) {
                  var12 = (-396885542 - -1753185209)
                        * 331347849
                        / (14)
                     ^ 2125670945;
               } else {
                  var12 = 537000330;
                  var12 = eE.W(var12, -1194203828);
               }

               int var10002;
               switch (var12) {
                  case -2059159352:
                     var10002 = 0;
                     var12 = -1198267544;
                     var12 = eE.X(var12, -211371391);
                     break;
                  case -2059159350:
                     hI.a();
                     tn.a();
                  case -2059159351:
                  default:
                     var10002 = 1;
                     var12 = Math.max(
                           Math.max(-1198267544, 668016929) ^ -381791062,
                           171689076
                        )
                        - (1652315754);
               }

               long var10004;
               label118:
               switch (var12) {
                  case -1480626678:
                  default:
                     if (var7 != null) {
                        var12 = (Math.max(1575660606 - -1266520907, -634929594) - 938818818)
                              * -2016159037
                           + -1320352998;
                     } else {
                        var12 = 50665130;
                        var12 = eE.Y(var12, -315383741);
                     }

                     switch (var12) {
                        case -1494916635:
                           dq.n(
                              15179,
                              1,
                              0,
                              -1,
                              -1,
                              2
                           );
                           ue.f(-1);
                        case -1494916633:
                           var10004 = Long.parseUnsignedLong("f5lagt2f7us4d", 32) ^ -948763186469834611L;
                           var12 = ((-1154953281) - 97828724 ^ -1670951831)
                              + -1443388170
                              + 1307724948;
                           break label118;
                        case -1494916634:
                        default:
                           var10004 = var7.b();
                           var12 = (-1154953281 - 97828724 ^ -1670951831)
                              + (-1443388170)
                              + 1307724948;
                           break label118;
                     }
                  case -1480626677:
                     throw null;
               }

               while (true) {
                  int var10005;
                  switch (var12) {
                     case 555568556:
                     default:
                        if (var7 != null) {
                           var12 = 1936132156;
                           var12 = eE.Z(var12, 663653402);
                        } else {
                           var12 = (
                                 (Math.max(-1254431935, 753992423) + 2037559418)
                                       / (4)
                                    ^ -1398246398
                              )
                              + -605244206;
                        }
                        continue;
                     case 555568557:
                        var10005 = 0;
                        var12 = -1801754339;
                        var12 = eE.aa(var12, 482681506);
                        break;
                     case 555568558:
                        lV.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("dgovtqv0jkghr", 32) ^ -7465844654148533701L),
                           -8477,
                           0
                        );
                        qY.k();
                        return;
                     case 555568559:
                        var10005 = var7.c();
                        var12 = Math.max(
                              (-1801754339 - -493516885) * (-1343252931) * (1157463805),
                              -2004871567
                           )
                           ^ -1745391442;
                  }

                  while (true) {
                     long var10006;
                     switch (var12) {
                        case 1555904812:
                        default:
                           if (var7 != null) {
                              var12 = Math.max(-1627996837, 1545888905) * (307587141)
                                 ^ 1163543701
                                 ^ -1144734379;
                           } else {
                              var12 = -1920099422;
                              var12 = eE.ab(var12, -1176011844);
                           }
                           continue;
                        case 1555904813:
                           var10006 = var7.d();
                           var12 = 1166859633;
                           var12 = eE.ac(var12, 1604616250);
                           break;
                        case 1555904814:
                           var10006 = Long.parseUnsignedLong("dleosck4k5qib", 32) ^ -2685521532523713973L;
                           var12 = 1166859633 * -804319381 ^ -24967697;
                           break;
                        case 1555904815:
                           pq.f(
                              15,
                              6,
                              -1,
                              0,
                              10,
                              1,
                              Float.intBitsToFloat(-1082130432)
                           );
                           br.a();
                           return;
                     }

                     long[] var9;
                     switch (var12) {
                        case -486922028:
                        default:
                           var9 = fI.o((boolean)var10000, (boolean)var10001, (boolean)var10002, var8, var10004, var10005, var10006, var1, var3, var4);
                           if (var9 != null) {
                              var12 = 885837471;
                              var12 = eE.ae(var12, -911578755);
                           } else {
                              var12 = 961005186;
                              var12 = eE.ad(var12, -2036425263);
                           }
                           break;
                        case -486922027:
                           return;
                     }

                     while (true) {
                        switch (var12) {
                           case -1498981400:
                              e.put(
                                 var6,
                                 new iM(var9[0], (int)var9[1], var9[2])
                              );
                              k = (boolean)(1);
                              var12 = (360060378 - (-1850102693))
                                    * (1785392135)
                                    / 8
                                 ^ 1465443645;
                              break;
                           case -1498981399:
                              if (var7 == null) {
                                 var12 = Math.max(-2049018426, -1256232788) + (-242748605);
                              } else {
                                 var12 = -1723669952;
                                 var12 = eE.af(var12, 80911889);
                              }
                              break;
                           case -1498981398:
                              iM var10 = new iM(var1, Math.max(0, var3), var4);
                              if (var7 == null) {
                                 var12 = 581326443;
                                 var12 = eE.ai(var12, 1563559875);
                              } else {
                                 var12 = 2095157904 + (1393566767) ^ -348034987;
                              }

                              iM var40;
                              switch (var12) {
                                 case 615571177:
                                    lo.f(100, Double.longBitsToDouble(Long.parseUnsignedLong("ccp3tnu9vm8ho", 32) ^ 8760765436917391928L));
                                    return;
                                 case 615571178:
                                    var40 = r(var7, var10);
                                    var12 = Math.max(598589348 ^ -241983418, -2074454897)
                                       + -131299771
                                       + (-1818969004);
                                    break;
                                 case 615571179:
                                 default:
                                    var40 = var10;
                                    var12 = 598589348;
                                    var12 = eE.aj(var12, -1440456923);
                              }

                              iM var11;
                              switch (var12) {
                                 case 1577017979:
                                 default:
                                    var11 = var40;
                                    if (!var11.equals(var7)) {
                                       var12 = Math.max(212768493, 1933077903)
                                          + -2111885789
                                          - (-417548442);
                                    } else {
                                       var12 = Math.max(
                                             Math.max(1334134249, -187307702), 41246993
                                          )
                                          ^ 1103077796;
                                    }
                                    break;
                                 case 1577017980:
                                    return;
                              }

                              while (true) {
                                 switch (var12) {
                                    case 238740555:
                                       tS.n();
                                       FreeLookBridge.cameraYareturn;
                                    case 238740556:
                                    default:
                                       e.put(var6, var11);
                                       k = (boolean)(1);
                                       var12 = 1334134249;
                                       var12 = eE.ak(var12, 1204344075);
                                       break;
                                    case 238740557:
                                       return;
                                 }
                              }
                           case -1498981397:
                           default:
                              if (var9.length == (3)) {
                                 var12 = (-127398184 * (-1150326545) ^ 398330232)
                                    - -893110552;
                              } else {
                                 var12 = (360060378 - -1850102693)
                                       * 1785392135
                                       / 8
                                    ^ 1465443645;
                              }
                              break;
                           case -1498981396:
                              aA.f(
                                 100,
                                 1,
                                 1,
                                 1,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("d5mps2205pa0f", 32) ^ 7866447215703402511L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("kcmm0hnjhjn0", 32) ^ 3878397543653625568L)
                              );
                              pq.p(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2rv13oio0l5n3", 32) ^ -7922918316777498909L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("37l95kbs2o20d", 32) ^ 3734932847852259341L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ftv82p4fqboq6", 32) ^ 4687405850005201734L)
                              );
                              return;
                           case -1498981395:
                              return;
                           case -1498981394:
                              return;
                           case -1498981393:
                              if (var8 >= 4096) {
                                 var12 = -1125570811;
                                 var12 = eE.ah(var12, -333031549);
                              } else {
                                 var12 = -1723669952;
                                 var12 = eE.ag(var12, -1523728038);
                              }
                        }
                     }
                  }
               }
            case -452504251:
               return;
         }
      }
   }

   public static boolean g(BlockPos var0, long var1) {
      int var6 = 748601570;
      var6 = eE.s(var6, 349436364);

      while (true) {
         switch (var6) {
            case 1728231906:
               if (var0 == null) {
                  var6 = -436715832;
                  var6 = eE.c(var6, -522609720);
               } else {
                  var6 = (Math.max(450913697, -1469547390) ^ -1954254469) * 1123070827
                     ^ 415997178;
               }
               break;
            case 1728231907:
            default:
               if (i != null) {
                  var6 = -581900912;
                  var6 = eE.b(var6, 1917637732);
               } else {
                  var6 = -436715832;
                  var6 = eE.a(var6, -1883478574);
               }
               break;
            case 1728231908:
               iM var3 = f.get(var0);
               iM var4 = e.get(var0);
               int var10000 = 1;
               int var10001 = 1;
               if (var3 != null) {
                  var6 = 1736128935;
                  var6 = eE.d(var6, 1233403700);
               } else {
                  var6 = 783640991 - 202951517;
               }

               int var10002;
               switch (var6) {
                  case 580689473:
                  default:
                     var10002 = 1;
                     var6 = Math.max(-1311065554, -1961785676) + 554128713;
                     break;
                  case 580689474:
                     var10002 = 0;
                     var6 = -1311065554;
                     var6 = eE.e(var6, -1999348098);
                     break;
                  case 580689475:
                     oY.v(
                        2,
                        Double.longBitsToDouble(Long.parseUnsignedLong("5nsnsb8q034d6", 32) ^ 2013949447737807270L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("bnk6lcp4b7ls8", 32) ^ -321491263097153656L),
                        (boolean)((int)-469853581L ^ true),
                        0,
                        0,
                        (boolean)((int)-779125861L ^ true)
                     );
                     return uK.a();
               }

               while (true) {
                  long var10003;
                  switch (var6) {
                     case -756936844:
                        var10003 = var3.b();
                        var6 = 1329922474;
                        var6 = eE.f(var6, -68710950);
                        break;
                     case -756936843:
                        var10003 = Long.parseUnsignedLong("86gijrot7mdok", 32) ^ -8988529692349090028L;
                        var6 = 1329922474;
                        var6 = eE.g(var6, -1821646001);
                        break;
                     case -756936842:
                        t.q(
                           Double.longBitsToDouble(Long.parseUnsignedLong("5ltjbppjk2803", 32) ^ 7284127981558112259L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8pjdgs4u9p4vs", 32) ^ -3689098038315543556L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2f7tgg27dq67u", 32) ^ 1760820045524310270L),
                           (boolean)((int)800543727L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cp09o94sihkqq", 32) ^ -8322308749261221030L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("aaq4s1po090cu", 32) ^ 1911949627641594270L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cpk2uu6cgl2sj", 32) ^ 934601314427112339L),
                           (boolean)((int)1810796977L ^ true),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4r9uvgs97in4u", 32) ^ -8250067271142515554L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8qha4sj78e261", 32) ^ -5573973214292932415L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("26qmsqggl60fb", 32) ^ 2061202583125688811L)
                        );
                        ci.r(
                           Double.longBitsToDouble(Long.parseUnsignedLong("2ah5v6ceissgb", 32) ^ 1924373167047864843L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("66118ilgknasc", 32) ^ 2523186313281907596L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e7fg8o48lgn0k", 32) ^ 6655766924612885524L),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1073741824),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4uujhu2ef8afi", 32) ^ 1106884886665636338L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("79pgret0fqjlf", 32) ^ 3811764333621104303L)
                        );
                        return (boolean)((int)1448636084L ^ true);
                     case -756936841:
                     default:
                        if (var3 != null) {
                           var6 = (824104499 + (-1036819267)) / 9
                              ^ 745886870;
                        } else {
                           var6 = Math.max(-1516995014, 1606573698)
                                 / 14
                                 / 9
                              - 990460862
                              - (-220773435);
                        }
                        continue;
                  }

                  while (true) {
                     int var10004;
                     switch (var6) {
                        case -1456363157:
                           return (boolean)((int)-250687535L ^ true);
                        case -1456363156:
                           var10004 = 0;
                           var6 = (-294914653 + (949211473)) / 8 ^ -1601650508;
                           break;
                        case -1456363155:
                        default:
                           if (var4 != null) {
                              var6 = -1854832043;
                              var6 = eE.i(var6, 704370480);
                           } else {
                              var6 = -718667859;
                              var6 = eE.h(var6, 304839460);
                           }
                           continue;
                        case -1456363154:
                           var10004 = 1;
                           var6 = -294914653;
                           var6 = eE.j(var6, -1320523775);
                     }

                     long var10005;
                     label113:
                     while (true) {
                        switch (var6) {
                           case -1537787800:
                              cF.s(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3qh5fk5uidms0", 32) ^ 194973792008067968L),
                                 5,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("12d98psq7s5lv", 32) ^ 5851628161241847487L),
                                 (boolean)((int)1656798667L ^ true),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6vue2mln5sq7h", 32) ^ 5767354882321180913L)
                              );
                              rb.l(
                                 -1,
                                 2,
                                 1,
                                 2,
                                 13,
                                 -8,
                                 1,
                                 (boolean)(1)
                              );
                           case -1537787798:
                           default:
                              if (var4 != null) {
                                 var6 = 452910392 - (1538973936) + -451724253;
                              } else {
                                 var6 = 984368721;
                                 var6 = eE.k(var6, 1400862394);
                              }
                              break;
                           case -1537787799:
                              var10005 = Long.parseUnsignedLong("92bpo9j6ebts2", 32) ^ -7985101711798306942L;
                              var6 = Math.max(
                                    1028560769
                                       - 530617461
                                       - (1390751103)
                                       + 1941008723,
                                    -236348748
                                 )
                                 ^ -165281984;
                              break label113;
                           case -1537787797:
                              var10005 = var4.b();
                              var6 = Math.max(
                                    (1028560769)
                                       - (530617461)
                                       - 1390751103
                                       + (1941008723),
                                    -236348748
                                 )
                                 ^ -165281984;
                              break label113;
                        }
                     }

                     while (true) {
                        switch (var6) {
                           case -933250656:
                           default:
                              Boolean var5 = fI.p((boolean)var10000, (boolean)var10001, (boolean)var10002, var10003, (boolean)var10004, var10005, var1);
                              if (var5 != null) {
                                 var6 = 544130405;
                                 var6 = eE.l(var6, -491053650);
                              } else {
                                 var6 = (445776660 - (-1422324009))
                                       * (1310891445)
                                       / (7)
                                    ^ 1221748091;
                              }

                              while (true) {
                                 switch (var6) {
                                    case 1137635514:
                                       if (var1 < var4.b()) {
                                          var6 = 1115301546;
                                          var6 = eE.p(var6, -1732218645);
                                       } else {
                                          var6 = -2145999267 * -224363495
                                             - 721702529
                                             - (477987111)
                                             - -744846673;
                                       }
                                       continue;
                                    case 1137635515:
                                       if (var4 != null) {
                                          var6 = -67072827;
                                          var6 = eE.o(var6, -63585310);
                                       } else {
                                          var6 = -2145999267;
                                          var6 = eE.n(var6, -1402268196);
                                       }
                                       continue;
                                    case 1137635516:
                                       var10000 = 1;
                                       var6 = -181829411;
                                       var6 = eE.q(var6, 300036477);
                                       break;
                                    case 1137635517:
                                       return (boolean)((int)942944095L ^ true);
                                    case 1137635518:
                                       var10000 = 0;
                                       var6 = -181829411;
                                       var6 = eE.r(var6, -469933715);
                                       break;
                                    case 1137635519:
                                    default:
                                       return var5;
                                    case 1137635520:
                                       if (var3 != null) {
                                          var6 = (Math.max(-1152638549, 2114160205) ^ 1561788489)
                                                - (-413077977)
                                             ^ 2021484319;
                                       } else {
                                          var6 = (
                                                689015781 / 7 * 1609600857
                                                   ^ 1096536091
                                             )
                                             + 382123553;
                                       }
                                       continue;
                                    case 1137635521:
                                       return my.b(1);
                                    case 1137635522:
                                       if (var1 < var3.b()) {
                                          var6 = 1679576344 * (-1661264575) - -1834722725;
                                       } else {
                                          var6 = 689015781;
                                          var6 = eE.m(var6, 1683839043);
                                       }
                                       continue;
                                 }

                                 switch (var6) {
                                    case 783499510:
                                       mK.d(Double.longBitsToDouble(Long.parseUnsignedLong("1mc9s0bu3j1bu", 32) ^ -6574907997464984194L));
                                    case 783499509:
                                    default:
                                       return (boolean)var10000;
                                 }
                              }
                           case -933250655:
                              rj.a();
                              var6 = -1522180291
                                 + 1656321529
                                 + 462918209
                                 + -1028835957;
                        }
                     }
                  }
               }
            case 1728231909:
               return (boolean)(0);
            case 1728231910:
               throw null;
         }
      }
   }

   public static int h(BlockPos var0, long var1) {
      int var5 = 1136854621;
      var5 = eE.aD(var5, -376835487);

      while (true) {
         switch (var5) {
            case -32718525:
               throw null;
            case -32718524:
            default:
               if (i != null) {
                  var5 = Math.max(
                        Math.max(2035569994 ^ 1561527091, -1895651724)
                           + 676674405,
                        761777741
                     )
                     - (1318047896);
               } else {
                  var5 = -1824721317;
                  var5 = eE.ap(var5, 563430252);
               }
               break;
            case -32718523:
               return -1;
            case -32718522:
               if (var0 == null) {
                  var5 = -1824721317;
                  var5 = eE.aq(var5, 1870500060);
               } else {
                  var5 = ((1686419687) * (-1250727465) + (1339655308))
                        / (8)
                        / 12
                     + (-12782302);
               }
               break;
            case -32718521:
               iM var3 = f.get(var0);
               int var10000 = 1;
               int var10001 = 1;
               if (var3 != null) {
                  var5 = -1802165549;
                  var5 = eE.ar(var5, -1636056149);
               } else {
                  var5 = Math.max(-2002515281 / (16), -127584392)
                        + -861889815
                     ^ -1650580490;
               }

               int var10002;
               switch (var5) {
                  case 1488255073:
                     dk.a();
                  case 1488255072:
                  default:
                     var10002 = 1;
                     var5 = -1663845487;
                     var5 = eE.as(var5, 854237769);
                     break;
                  case 1488255074:
                     var10002 = 0;
                     var5 = (
                           Math.max((-1663845487) + (-1239176463), -1349541217)
                              ^ 998559743
                        )
                        - 2020702840;
               }

               long var10003;
               label99:
               while (true) {
                  switch (var5) {
                     case -251515130:
                        var10003 = Long.parseUnsignedLong("84dphpfteniej", 32) ^ -9063720972901955117L;
                        var5 = 1104733201 + -171372628;
                        break label99;
                     case -251515129:
                        FovBridge.fov(
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(1065353216),
                           (boolean)((int)-1958607808L ^ true)
                        );
                        tr.d();
                     case -251515131:
                     default:
                        if (var3 != null) {
                           var5 = 582863700;
                           var5 = eE.au(var5, 349797520);
                        } else {
                           var5 = 1155645047;
                           var5 = eE.at(var5, -1409618594);
                        }
                        break;
                     case -251515128:
                        var10003 = var3.b();
                        var5 = 1033713243;
                        var5 = eE.av(var5, 2082400692);
                        break label99;
                  }
               }

               int var10004;
               label95:
               while (true) {
                  switch (var5) {
                     case 933360572:
                        var10004 = 0;
                        var5 = (
                              Math.max(Math.max(531297026, 763734988), -791323062)
                                    * (1955578497)
                                 ^ -1173816688
                           )
                           - 1071307564;
                        break label95;
                     case 933360573:
                     default:
                        if (var3 != null) {
                           var5 = -231722850;
                           var5 = eE.aw(var5, 1377388303);
                        } else {
                           var5 = Math.max(Math.max(-1077537211, -1158155761), 368785988)
                              + (564574584);
                        }
                        break;
                     case 933360574:
                        InvUtils.move();
                        nV.j(0, -1, Long.parseUnsignedLong("54trd2543sk59", 32) ^ 5942338154332573862L);
                        var5 = (1138426472) - (1483950024) ^ 1272621935;
                        break;
                     case 933360575:
                        var10004 = var3.c();
                        var5 = 531297026;
                        var5 = eE.ax(var5, -1827665206);
                        break label95;
                  }
               }

               while (true) {
                  switch (var5) {
                     case -642910161:
                        eJ.j(
                           Double.longBitsToDouble(Long.parseUnsignedLong("8uj3gdr35r2d5", 32) ^ -3511558188365411931L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("anck7i5jug1e9", 32) ^ -1446913796686215735L)
                        );
                        var5 = (863014650)
                              / 2
                              / 3
                              * -1973115907
                           - 2047132014;
                        break;
                     case -642910160:
                     default:
                        Integer var4 = fI.q((boolean)var10000, (boolean)var10001, (boolean)var10002, var10003, var10004, var1);
                        if (var4 != null) {
                           var5 = -1732567758;
                           var5 = eE.az(var5, -677401967);
                        } else {
                           var5 = -625738702;
                           var5 = eE.ay(var5, -299229856);
                        }

                        while (true) {
                           switch (var5) {
                              case 578583437:
                                 GameLeftEvent.get();
                                 return ct.y(2, 0, -1);
                              case 578583438:
                                 var10000 = var3.c();
                                 var5 = -683888403;
                                 var5 = eE.aB(var5, 1401589764);
                                 break;
                              case 578583439:
                              default:
                                 return var4;
                              case 578583440:
                                 var10000 = -1;
                                 var5 = -683888403;
                                 var5 = eE.aC(var5, 128709527);
                                 break;
                              case 578583441:
                                 if (var3 != null) {
                                    var5 = ((-1996797866) - 426322902 ^ 1852243473)
                                       - (-545757441);
                                 } else {
                                    var5 = -631838396
                                       - (-1263915746)
                                       + (-53493910);
                                 }
                                 continue;
                              case 578583442:
                                 if (var1 < var3.b()) {
                                    var5 = 1636486873;
                                    var5 = eE.aA(var5, -1410171113);
                                 } else {
                                    var5 = -631838396
                                       - (-1263915746)
                                       + (-53493910);
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var5) {
                                 case 1915700459:
                                 default:
                                    return var10000;
                                 case 1915700460:
                                    ly.t(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("blnsfcdttkato", 32) ^ 373674951537470392L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("f5365phercs3u", 32) ^ -5580868356682649474L),
                                       (boolean)((int)22200804L ^ true),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("3b5kpkmfkhe2k", 32) ^ 8481009984913061972L)
                                    );
                                    rW.d(13, 0, -1);
                                    var5 = -20428466;
                                    var5 = eE.ao(var5, 1419568749);
                              }
                           }
                        }
                  }
               }
         }
      }
   }

   public static int i(BlockPos var0) {
      int var5 = -1883346220 - (1329844698) + -424029970;

      while (true) {
         switch (var5) {
            case 657746406:
               throw null;
            case 657746407:
               if (var0 == null) {
                  var5 = 618399736;
                  var5 = eE.bf(var5, 1144767295);
               } else {
                  var5 = -513605562;
                  var5 = eE.be(var5, -829475337);
               }
               break;
            case 657746408:
            default:
               if (i != null) {
                  var5 = 1588680286;
                  var5 = eE.bd(var5, 676693267);
               } else {
                  var5 = 618399736;
                  var5 = eE.bc(var5, 216062762);
               }
               break;
            case 657746409:
               return -1;
            case 657746410:
               iM var1 = f.get(var0);
               iM var2 = e.get(var0);
               int var10000 = 1;
               int var10001 = 1;
               if (var1 != null) {
                  var5 = 102347855;
                  var5 = eE.bg(var5, 720734757);
               } else {
                  var5 = 1531385384 - 205007022;
               }

               int var10002;
               label169:
               while (true) {
                  switch (var5) {
                     case 1326378360:
                     default:
                        var10002 = 1;
                        var5 = 1855475864;
                        var5 = eE.bh(var5, -783930556);
                        break label169;
                     case 1326378361:
                        AutoTotemContract.module();
                        vE.d(
                           2,
                           0,
                           0,
                           -1,
                           4
                        );
                        var5 = 872112110;
                        var5 = eE.bb(var5, -732618118);
                        break;
                     case 1326378362:
                        var10002 = 0;
                        var5 = 1855475864 * -685881267
                           - (-1759942712)
                           - (1158463856)
                           + 1181119369;
                        break label169;
                  }
               }

               while (true) {
                  long var10003;
                  switch (var5) {
                     case -1635039223:
                     default:
                        if (var1 != null) {
                           var5 = -662085207;
                           var5 = eE.bi(var5, -1678967009);
                        } else {
                           var5 = ((-278688361) - (68903144) ^ -1803539915)
                                 * -838295165
                                 / 11
                              ^ -1715076320;
                        }
                        continue;
                     case -1635039222:
                        var10003 = Long.parseUnsignedLong("341v3vfu4uggc", 32) ^ 3605100698142720524L;
                        var5 = -1564721515;
                        var5 = eE.bk(var5, 1775835532);
                        break;
                     case -1635039221:
                        var10003 = var1.b();
                        var5 = -1564721515;
                        var5 = eE.bj(var5, 1343612487);
                        break;
                     case -1635039220:
                        jU.e(
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(1120403456)
                        );
                        return 8;
                  }

                  int var10004;
                  label161:
                  while (true) {
                     switch (var5) {
                        case 410834187:
                        default:
                           if (var1 != null) {
                              var5 = Math.max(1250925848, -1899083301) * (-242500391)
                                 - 1990521934;
                           } else {
                              var5 = Math.max(
                                       Math.max(1822046369, -121446387) - -1499052219,
                                       -1062668446
                                    )
                                    * (1468226829)
                                 ^ 1784248480;
                           }
                           break;
                        case 410834188:
                           var10004 = 0;
                           var5 = (
                                 Math.max(1021342208, -101432176) * 178750411
                                    ^ 1712540091
                              )
                              - 1822724870;
                           break label161;
                        case 410834189:
                           cg.b(0);
                           Projection.distanceScale(Double.longBitsToDouble(Long.parseUnsignedLong("986rf71tq2082", 32) ^ -3151834500822925054L));
                        case 410834186:
                           var10004 = var1.c();
                           var5 = (
                                 Math.max(1021342208, -101432176) * 178750411
                                    ^ 1712540091
                              )
                              - 1822724870;
                           break label161;
                     }
                  }

                  long var10005;
                  label157:
                  while (true) {
                     switch (var5) {
                        case -1415668557:
                           var10005 = Long.parseUnsignedLong("79ve0kn9qr6sl", 32) ^ 8430105895960943509L;
                           var5 = 1344298957;
                           var5 = eE.bo(var5, 1610949965);
                           break label157;
                        case -1415668556:
                           FreecamBridge.z(Float.intBitsToFloat(1065353216));
                        case -1415668558:
                           var10005 = var1.d();
                           var5 = 1344298957;
                           var5 = eE.bn(var5, 718512304);
                           break label157;
                        case -1415668555:
                        default:
                           if (var1 != null) {
                              var5 = 197983003;
                              var5 = eE.bm(var5, 621644503);
                           } else {
                              var5 = 1967869851;
                              var5 = eE.bl(var5, -864840329);
                           }
                     }
                  }

                  while (true) {
                     int var10006;
                     switch (var5) {
                        case 1474137914:
                           var10006 = 1;
                           var5 = 1618541431;
                           var5 = eE.bp(var5, 1505399379);
                           break;
                        case 1474137915:
                           var10006 = 0;
                           var5 = 1618541431;
                           var5 = eE.bq(var5, -1131348506);
                           break;
                        case 1474137916:
                        default:
                           if (var2 != null) {
                              var5 = -677953761
                                    / (3)
                                    / (2)
                                 ^ -1365356319;
                           } else {
                              var5 = Math.max(-960762136 ^ 318279866, -1816729414)
                                    / 11
                                 ^ -1411666439;
                           }
                           continue;
                        case 1474137917:
                           aX.i(Float.intBitsToFloat(-1082130432));
                           x.a();
                           return 7;
                     }

                     while (true) {
                        long var10007;
                        switch (var5) {
                           case -167002684:
                           default:
                              if (var2 != null) {
                                 var5 = ((1083020897) - (769102077)) * -2027635249
                                    - -728517245
                                    - (-169834667)
                                    + -1085879615;
                              } else {
                                 var5 = (335164495) + 1576459531 - (1604032276)
                                    ^ 808482490
                                    ^ -730943173;
                              }
                              continue;
                           case -167002683:
                              var10007 = var2.b();
                              var5 = (1304967173) / (9) - (1935350880);
                              break;
                           case -167002682:
                              throw null;
                           case -167002681:
                              var10007 = Long.parseUnsignedLong("aa038dd8bogg0", 32) ^ -6557126247326137856L;
                              var5 = 1304967173;
                              var5 = eE.br(var5, -397277544);
                        }

                        while (true) {
                           int var10008;
                           switch (var5) {
                              case -1790354531:
                                 var10008 = 0;
                                 var5 = -236885697 * -1131545027 * 905745321
                                    + (1221741704);
                                 break;
                              case -1790354530:
                                 throw null;
                              case -1790354529:
                                 var10008 = var2.c();
                                 var5 = -236885697 * (-1131545027) * 905745321
                                    + 1221741704;
                                 break;
                              case -1790354528:
                              default:
                                 if (var2 != null) {
                                    var5 = 1188289319;
                                    var5 = eE.bt(var5, -1109070891);
                                 } else {
                                    var5 = -761910269;
                                    var5 = eE.bs(var5, 914912253);
                                 }
                                 continue;
                           }

                           while (true) {
                              long var10009;
                              switch (var5) {
                                 case -387314303:
                                    var10009 = var2.d();
                                    var5 = Math.max(
                                          178500063
                                             / (11)
                                             * -2087881421,
                                          2030728150
                                       )
                                       - 2115514574;
                                    break;
                                 case -387314302:
                                    throw null;
                                 case -387314301:
                                 default:
                                    if (var2 != null) {
                                       var5 = (
                                                Math.max(
                                                      Math.max(-2011948071, 1276289733), -2000936764
                                                   )
                                                   + -2055548250
                                             )
                                             * (-776253539)
                                          - 1648097822;
                                    } else {
                                       var5 = (-1075162173 * (-1065428799) ^ -603490154)
                                          + -1398720785;
                                    }
                                    continue;
                                 case -387314300:
                                    var10009 = Long.parseUnsignedLong("5u27prfncm079", 32) ^ 6847997956416274665L;
                                    var5 = Math.max(
                                          178500063
                                             / (11)
                                             * (-2087881421),
                                          2030728150
                                       )
                                       - 2115514574;
                              }

                              Integer var3;
                              switch (var5) {
                                 case -84786425:
                                    return 2;
                                 case -84786424:
                                 default:
                                    var3 = fI.r(
                                       (boolean)var10000,
                                       (boolean)var10001,
                                       (boolean)var10002,
                                       var10003,
                                       var10004,
                                       var10005,
                                       (boolean)var10006,
                                       var10007,
                                       var10008,
                                       var10009
                                    );
                                    if (var3 != null) {
                                       var5 = Math.max(680492668, -492065882) ^ -580289658;
                                    } else {
                                       var5 = (
                                             (-1210628966) * (-1344175787)
                                                   - 521292468
                                                   - -499225516
                                                ^ -1107227681
                                          )
                                          + 1271948340;
                                    }
                              }

                              while (true) {
                                 switch (var5) {
                                    case -169474568:
                                       kl.g(Double.longBitsToDouble(Long.parseUnsignedLong("5fs7qegk5icjs", 32) ^ 1716146834828243580L), 0);
                                       var5 = (1472228519) + (1604575556) - -1436779402;
                                       break;
                                    case -169474567:
                                       iM var4 = k(var0);
                                       if (var4 == null) {
                                          var5 = -759864041;
                                          var5 = eE.bv(var5, -159063834);
                                       } else {
                                          var5 = -10844927;
                                          var5 = eE.bu(var5, -1798361527);
                                       }

                                       label132:
                                       while (true) {
                                          switch (var5) {
                                             case -1215650265:
                                             default:
                                                var10000 = -1;
                                                var5 = -57462429;
                                                var5 = eE.bw(var5, 505390741);
                                                break label132;
                                             case -1215650264:
                                                var10000 = var4.c();
                                                var5 = (-57462429) / 16 * 579844393
                                                      - (-154966563)
                                                   ^ -2110419548;
                                                break label132;
                                             case -1215650263:
                                                ct.c(1);
                                                t.r(4, 2);
                                                var5 = Math.max(
                                                      -5918519 - -978832163,
                                                      -927331497
                                                   )
                                                   + -319464203;
                                          }
                                       }

                                       switch (var5) {
                                          case 2081417846:
                                          default:
                                             return var10000;
                                          case 2081417847:
                                             return nd.i(
                                                (boolean)(0),
                                                Long.parseUnsignedLong("5smdm5pkvecuu", 32) ^ -6798665422955033567L,
                                                Long.parseUnsignedLong("4sgn7u6mq3am3", 32) ^ -5639324708607470276L,
                                                -1L
                                             );
                                       }
                                    case -169474566:
                                    default:
                                       return var3;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
         }
      }
   }

   public static int j(BlockPos var0, long var1) {
      int var7 = -1916992778 * -1180621669 * (1224355461)
         ^ -733621346
         ^ -883689;

      label182:
      while (true) {
         iM var3;
         iM var4;
         int var10000;
         int var10001;
         int var10002;
         label147:
         switch (var7) {
            case 1746187313:
               return 0;
            case 1746187314:
               var3 = f.get(var0);
               var4 = e.get(var0);
               var10000 = 1;
               var10001 = 1;
               if (var3 != null) {
                  var7 = ((552527916) + (-1564354564)) * (2028443815)
                     ^ -594640394
                     ^ -788367016;
               } else {
                  var7 = (-262679364) * (1469885405) + 108374123;
               }

               switch (var7) {
                  case -1275993418:
                  default:
                     var10002 = 1;
                     var7 = -1242379483 + (-981679388) ^ 226550552 ^ 54392904;
                     break label147;
                  case -1275993417:
                     var10002 = 0;
                     var7 = -1242379483 + -981679388 ^ 226550552 ^ 54392904;
                     break label147;
                  case -1275993416:
                     throw null;
               }
            case 1746187315:
            default:
               if (i != null) {
                  var7 = 1337952007;
                  var7 = eE.cy(var7, -1433479935);
               } else {
                  var7 = -703592657;
                  var7 = eE.cx(var7, -705156065);
               }
               continue;
            case 1746187316:
               if (var0 == null) {
                  var7 = -703592657;
                  var7 = eE.cz(var7, 1384762720);
               } else {
                  var7 = (-1226902437) * -119803231 + 1896218871;
               }
               continue;
            case 1746187317:
               break label182;
         }

         long var10003;
         label179:
         while (true) {
            switch (var7) {
               case 1976735063:
                  jE.n(
                     Double.longBitsToDouble(Long.parseUnsignedLong("814fdt5bvdhnk", 32) ^ -4560477461183805708L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7aqn90s6kqh4u", 32) ^ 3844641448411350174L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3uiufi71s7ilv", 32) ^ 4560967272604355263L),
                     (boolean)((int)285843394L ^ true),
                     1
                  );
                  vF.values();
               case 1976735065:
               default:
                  if (var3 != null) {
                     var7 = 2093771919;
                     var7 = eE.cB(var7, 1091124680);
                  } else {
                     var7 = -577017365;
                     var7 = eE.cA(var7, -1370842531);
                  }
                  break;
               case 1976735064:
                  var10003 = var3.b();
                  var7 = Math.max((-414626815) + 515129307, 826837762)
                        * (753273725)
                        * 153506545
                     + (1121676491);
                  break label179;
               case 1976735066:
                  var10003 = Long.parseUnsignedLong("48tbooso0n9ac", 32) ^ 4932981763754141004L;
                  var7 = Math.max((-414626815) + (515129307), 826837762)
                        * 753273725
                        * 153506545
                     + 1121676491;
                  break label179;
            }
         }

         int var10004;
         label175:
         while (true) {
            switch (var7) {
               case 920195363:
                  SchematicWork.values();
                  var7 = Math.max((1949295066) * 1870408385, -868544862)
                        * (983280089)
                     + (2144513724)
                     + -408062122;
                  break;
               case 920195364:
                  var10004 = 0;
                  var7 = 2104915324;
                  var7 = eE.cE(var7, 419269753);
                  break label175;
               case 920195365:
               default:
                  if (var3 != null) {
                     var7 = -2045076379;
                     var7 = eE.cC(var7, 1837675297);
                  } else {
                     var7 = (Math.max(-1980430456, 1322908178) - (472150160))
                           * (-1066998459)
                           * (-1860170615)
                        ^ 425899646;
                  }
                  break;
               case 920195366:
                  var10004 = var3.c();
                  var7 = 2104915324;
                  var7 = eE.cD(var7, 873667539);
                  break label175;
            }
         }

         while (true) {
            long var10005;
            switch (var7) {
               case -1639033900:
               default:
                  if (var3 != null) {
                     var7 = 649867496;
                     var7 = eE.cF(var7, 1042521665);
                  } else {
                     var7 = 1403933263 * (-692761959) - (75936610);
                  }
                  continue;
               case -1639033899:
                  var10005 = Long.parseUnsignedLong("3d6fu6qonmtts", 32) ^ 3934455260344186812L;
                  var7 = (-53594723) - -1534264982 - -1675110827;
                  break;
               case -1639033898:
                  var10005 = var3.d();
                  var7 = -53594723;
                  var7 = eE.cG(var7, -2143712420);
                  break;
               case -1639033897:
                  iC.A(10, 0, 2);
                  hI.l(3);
                  return tk.S(14, 3);
            }

            while (true) {
               int var10006;
               switch (var7) {
                  case -1139186211:
                     var10006 = 0;
                     var7 = Math.max(516554043, -385817049) + (-1514355098) - (1986566112);
                     break;
                  case -1139186210:
                  default:
                     if (var4 != null) {
                        var7 = -849609351;
                        var7 = eE.cI(var7, 1276346928);
                     } else {
                        var7 = 1806439551;
                        var7 = eE.cH(var7, -1256875066);
                     }
                     continue;
                  case -1139186209:
                     var10006 = 1;
                     var7 = 516554043;
                     var7 = eE.cJ(var7, 2085946714);
                     break;
                  case -1139186208:
                     oV.h(
                        0,
                        -1,
                        14,
                        0,
                        -4
                     );
                     return 14;
               }

               while (true) {
                  long var10007;
                  switch (var7) {
                     case 1310600127:
                        var10007 = Long.parseUnsignedLong("7mb8mq4iuca49", 32) ^ 8875775528156932233L;
                        var7 = -244011841;
                        var7 = eE.cL(var7, 563612756);
                        break;
                     case 1310600128:
                        gn.A(
                           (boolean)(1),
                           (boolean)(1),
                           (boolean)((int)-1727254568L ^ true),
                           (boolean)((int)1213120467L ^ true)
                        );
                        return 1;
                     case 1310600129:
                     default:
                        if (var4 != null) {
                           var7 = 1537488830;
                           var7 = eE.cK(var7, -1815463193);
                        } else {
                           var7 = Math.max(1590445540, -1248615300)
                              - (-1163309995)
                              - (1443155408);
                        }
                        continue;
                     case 1310600130:
                        var10007 = var4.b();
                        var7 = -244011841 / (13) + 883395847;
                  }

                  while (true) {
                     int var10008;
                     switch (var7) {
                        case 864625703:
                           var10008 = var4.c();
                           var7 = 2071466188;
                           var7 = eE.cN(var7, -83710315);
                           break;
                        case 864625704:
                           var10008 = 0;
                           var7 = (2071466188 ^ 871941157 ^ 734950810)
                                 + 1254421804
                              ^ -1084174131;
                           break;
                        case 864625705:
                           throw null;
                        case 864625706:
                        default:
                           if (var4 != null) {
                              var7 = -331412799 * (-1212867539)
                                 - -902964282;
                           } else {
                              var7 = 274340861;
                              var7 = eE.cM(var7, 1454648227);
                           }
                           continue;
                     }

                     while (true) {
                        long var10009;
                        switch (var7) {
                           case 292767311:
                              var10009 = Long.parseUnsignedLong("13rmvueelojgf", 32) ^ 1292216380512030223L;
                              var7 = Math.max(-604855041, -1565634113) ^ -831506838;
                              break;
                           case 292767312:
                              dq.i(
                                 -5,
                                 -1,
                                 -1,
                                 15,
                                 127,
                                 -1,
                                 -1
                              );
                              uw.p(
                                 Float.intBitsToFloat(-1090519040),
                                 Float.intBitsToFloat(-1082130432),
                                 Float.intBitsToFloat(-1090519040),
                                 Float.intBitsToFloat(1092616192),
                                 Float.intBitsToFloat(1056964608),
                                 13,
                                 true
                              );
                              return fh.g();
                           case 292767313:
                              var10009 = var4.d();
                              var7 = -604855041;
                              var7 = eE.cP(var7, 1088791218);
                              break;
                           case 292767314:
                           default:
                              if (var4 != null) {
                                 var7 = 1781001947;
                                 var7 = eE.cO(var7, 749583326);
                              } else {
                                 var7 = Math.max(1373316058 + 1810894283, 1476727624)
                                    + 73821699
                                    + (-1257782012);
                              }
                              continue;
                        }

                        while (true) {
                           switch (var7) {
                              case 360878740:
                                 hI.l(10);
                                 ua.h(2, 8);
                                 var7 = 2093737158;
                                 var7 = eE.cw(var7, 1794725008);
                                 break;
                              case 360878741:
                              default:
                                 Integer var5 = fI.s(
                                    (boolean)var10000,
                                    (boolean)var10001,
                                    (boolean)var10002,
                                    var10003,
                                    var10004,
                                    var10005,
                                    (boolean)var10006,
                                    var10007,
                                    var10008,
                                    var10009,
                                    var1
                                 );
                                 if (var5 != null) {
                                    var7 = (356097540) + (-1320086155) + -1476899876;
                                 } else {
                                    var7 = -1594526864;
                                    var7 = eE.cQ(var7, 3514714);
                                 }

                                 switch (var7) {
                                    case 1854078805:
                                    default:
                                       return var5;
                                    case 1854078806:
                                       break label182;
                                    case 1854078807:
                                       iM var6 = k(var0);
                                       if (var6 == null) {
                                          var7 = 332229673 ^ -423067285 ^ -536322001;
                                       } else {
                                          var7 = -576996423;
                                          var7 = eE.cR(var7, -94072183);
                                       }

                                       while (true) {
                                          switch (var7) {
                                             case 353209708:
                                                if (var1 < var6.d()) {
                                                   var7 = 1986232753;
                                                   var7 = eE.cT(var7, -1415659874);
                                                } else {
                                                   var7 = 461913680;
                                                   var7 = eE.cS(var7, 431967740);
                                                }
                                                continue;
                                             case 353209709:
                                             default:
                                                return 0;
                                             case 353209710:
                                                vE.h(-1, -2688, 4);
                                             case 353209711:
                                                var10000 = var6.c() + 1;
                                                var7 = -151554093;
                                                var7 = eE.cU(var7, 324843094);
                                                break;
                                             case 353209712:
                                                var10000 = var6.c();
                                                var7 = Math.max(
                                                         -1189454684 * (-1263520089),
                                                         1748825886
                                                      )
                                                      / 5
                                                   - 1861333626;
                                          }

                                          switch (var7) {
                                             case -1511568448:
                                                x.l(
                                                   -8,
                                                   (boolean)((int)-1395617994L ^ true),
                                                   1,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("ca315aa9n3u02", 32) ^ -361372833505216510L)
                                                );
                                                wa.j(Long.parseUnsignedLong("3fq7qgntomurt", 32) ^ -4028745320040725374L);
                                             case -1511568449:
                                             default:
                                                return var10000;
                                          }
                                       }
                                 }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      bB.i(
         (boolean)((int)-333418674L ^ true),
         Float.intBitsToFloat(0),
         4,
         -2
      );
      bp.k(
         Double.longBitsToDouble(Long.parseUnsignedLong("f0g1m48bo7p1h", 32) ^ -5736400505311861711L),
         Double.longBitsToDouble(Long.parseUnsignedLong("4uvte62p1ahp5", 32) ^ -1107975459140450523L),
         Double.longBitsToDouble(Long.parseUnsignedLong("9e7lbki0b6lop", 32) ^ -2934187909186365671L),
         Double.longBitsToDouble(Long.parseUnsignedLong("brn3t8955q499", 32) ^ -146229264220614359L),
         Double.longBitsToDouble(Long.parseUnsignedLong("auqk6hel59294", 32) ^ -5806680835124590300L),
         Double.longBitsToDouble(Long.parseUnsignedLong("aoojdelujn8cv", 32) ^ -1413446981661253217L)
      );
      return 9;
   }

   private static iM k(BlockPos var0) {
      int var3 = -1062977466;
      var3 = eE.cY(var3, 2086813022);

      while (true) {
         switch (var3) {
            case -1156307711:
               return null;
            case -1156307710:
               if (var0 == null) {
                  var3 = (
                        (1428321720) * -14632959 / (14)
                           ^ -1688547553
                           ^ 2079912459
                     )
                     - 642917028;
               } else {
                  var3 = (
                        27785257 + -1037992576 + (2071891925)
                           ^ -1926424498
                           ^ -219963291
                     )
                     - -2056087470;
               }
               break;
            case -1156307709:
               iM var1 = f.get(var0);
               iM var2 = e.get(var0);
               if (var1 == null) {
                  var3 = Math.max(-1856116149, -1412287683) / 2
                     ^ -2015738268;
               } else {
                  var3 = 347874815;
                  var3 = eE.cW(var3, -1160436696);
               }

               while (true) {
                  iM var10000;
                  switch (var3) {
                     case 1379098618:
                        return null;
                     case 1379098619:
                     default:
                        return var2;
                     case 1379098620:
                        if (var2 == null) {
                           var3 = 1632876066;
                           var3 = eE.cX(var3, -328511028);
                        } else {
                           var3 = 663772495 / (16) / 15
                              - -970105737
                              + 406227167;
                        }
                        continue;
                     case 1379098621:
                        var10000 = var1;
                        var3 = -1599475799 - (-2121346411) + (1146262909);
                        break;
                     case 1379098622:
                        var10000 = r(var1, var2);
                        var3 = -1599475799 - (-2121346411) + 1146262909;
                  }

                  while (true) {
                     switch (var3) {
                        case 1668133521:
                        default:
                           return var10000;
                        case 1668133522:
                           nu.q(
                              1,
                              2,
                              1000,
                              1,
                              Float.intBitsToFloat(-1082130432)
                           );
                           rX.a();
                           var3 = (
                                 Math.max(760407118, 1056745227)
                                    ^ 1608964908
                                    ^ -145481308
                              )
                              - (977188450)
                              - (-361844535);
                     }
                  }
               }
            case -1156307708:
            default:
               if (i != null) {
                  var3 = 300421179;
                  var3 = eE.cV(var3, -2123830930);
               } else {
                  var3 = (
                        (1428321720) * -14632959 / (14)
                           ^ -1688547553
                           ^ 2079912459
                     )
                     - (642917028);
               }
               break;
            case -1156307707:
               throw null;
         }
      }
   }

   public static void l(long var0) {
      int var3 = -1950120058 * -1912572371 * (2076956947) - (126182338);

      while (true) {
         switch (var3) {
            case -375380283:
               int var2 = fI.l((boolean)(1), k, var0, m, n);
               if (var2 >= 0) {
                  var3 = (-654214735)
                     + -984777319
                     + 1289072661
                     + (-523493412)
                     + 1424762647;
               } else {
                  var3 = -1537698234 ^ -529807828 ^ 1693433394;
               }

               while (true) {
                  switch (var3) {
                     case 551349839:
                        if (var0 - m >= (Long.parseUnsignedLong("445vhgjk69h59", 32) ^ 4762540684104488737L)) {
                           var3 = 703472573;
                           var3 = eE.R(var3, -1729785410);
                        } else {
                           var3 = Math.max(-545217150, -818679887)
                              - 295906208
                              - (-1392473207);
                        }
                        break;
                     case 551349840:
                        m = var0;
var3 = 1076108002 - (1996130616) ^ -369786883;
                        break;
                     case 551349841:
                        ny.l(
                           Double.longBitsToDouble(Long.parseUnsignedLong("7hejns7nnuvp4", 32) ^ 4079830124713705252L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("20daoup2i96ou", 32) ^ -6934038236521784546L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8no35qmjpm6la", 32) ^ -3763771420260492630L)
                        );
                        var3 = (1005884772 - -2112790345)
                              / 7
                              * 268882631
                           ^ 102603451;
                        break;
                     case 551349842:
                     default:
                        if ((var2 & 1) != 0) {
                           var3 = (-1909737281) * 1862434829 - 909701987;
                        } else {
                           var3 = 1076108002;
                           var3 = eE.O(var3, 427883492);
                        }
                        break;
                     case 551349843:
                        n = var0;
                        p(var0);
                        var3 = (
                                 Math.max(124059106, 1302080893) * (1673189521)
                                    - (-1069989828)
                              )
                              / 13
                           ^ 663456840;
                        break;
                     case 551349844:
                        m = var0;
var3 = Math.max(-545217150, -818679887)
                           - (295906208)
                           - -1392473207;
                        break;
                     case 551349845:
                        return;
                     case 551349846:
                        return;
                     case 551349847:
                        if ((var2 & 2) != 0) {
                           var3 = -1892052733;
                           var3 = eE.P(var3, -2016919931);
                        } else {
                           var3 = (Math.max(124059106, 1302080893) * (1673189521) - -1069989828)
                                 / (13)
                              ^ 663456840;
                        }
                        break;
                     case 551349848:
                        if (k) {
                           var3 = Math.max((-1161663937) - -1594940487, 1466545980)
                              + -915196141;
                        } else {
                           var3 = -545217150;
                           var3 = eE.Q(var3, -1840998550);
                        }
                        break;
                     case 551349849:
                        if (var0 - n >= (Long.parseUnsignedLong("eauce4tcmj02q", 32) ^ -1911340267187104814L)) {
                           var3 = Math.max(
                                 Math.max(Math.max(-1367087599, -165240256), -658068304),
                                 148762550
                              )
                              - -402587300;
                        } else {
                           var3 = 1148880846;
                           var3 = eE.S(var3, -169946782);
                        }
                        break;
                     case 551349850:
                        n = var0;
                        p(var0);
                        var3 = 1148880846;
                        var3 = eE.T(var3, -2110866362);
                  }
               }
            case -375380282:
               if (m(e, var0)) {
                  var3 = -192715064;
                  var3 = eE.M(var3, 422318938);
               } else {
                  var3 = -1617947224;
                  var3 = eE.L(var3, 1880479526);
               }
               break;
            case -375380281:
               return;
            case -375380280:
            default:
               if (i == null) {
                  var3 = (1960874942) - (-505712516) + (1452999557);
               } else {
                  var3 = 1954616374 * 185659145 - (1177024800);
               }
               break;
            case -375380279:
               k = (boolean)(1);
               var3 = -1617947224;
               var3 = eE.N(var3, -1878978400);
               break;
            case -375380278:
               oX.m(
                  (boolean)((int)1376994942L ^ true),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)(0)
               );
               cF.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f4cf03q9o6jtd", 32) ^ -5606453639171059795L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("bjloltej2vehj", 32) ^ -435980637075162573L),
                  (boolean)((int)-1130277491L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bes8i59qvtn03", 32) ^ 612790997876661251L)
               );
               return;
         }
      }
   }

   private static boolean m(Map<BlockPos, iM> var0, long var1) {
      int var11 = 661871110;
      var11 = eE.cv(var11, 1910350881);
      int var3;
      switch (var11) {
         case -449922607:
         default:
            var3 = var0.size();
            if (var3 > 0) {
               var11 = (-1087878068) / (16) + -1975484592;
            } else {
               var11 = Math.max(924480487 + (1759744140), 1030631664)
                  ^ 1087973569
                  ^ -75228126;
            }
            break;
         case -449922606:
            return (boolean)(0);
      }

      label75:
      while (true) {
         ArrayList var4;
         long[] var5;
         long[] var6;
         int var7;
         Iterator var8;
         switch (var11) {
            case -2043476973:
               return var0.values().removeIf(var2 -> (boolean)(!n(var2, var1) ? (int)1090412299L ^ true : 0));
            case -2043476972:
               qk.c(Double.longBitsToDouble(Long.parseUnsignedLong("26a6vsji9siuv", 32) ^ 2533520964577020895L));
               cg.m(
                  127,
                  Double.longBitsToDouble(Long.parseUnsignedLong("cp2hd9orc3u4m", 32) ^ -902358961384982378L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b53a7h1bluvh2", 32) ^ -5580725712335176158L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("162ug3spivpm3", 32) ^ -5981958847610231101L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("an5vga8kk37i5", 32) ^ -1470442517643026875L)
               );
               return (boolean)py.o(3);
            case -2043476971:
            default:
               if (var3 <= 65536) {
                  var11 = ((505089670 + 1542747999) / 2 + -2104646138)
                        * 536585921
                     ^ -1024461074;
               } else {
                  var11 = Math.max((924480487) + 1759744140, 1030631664)
                     ^ 1087973569
                     ^ -75228126;
               }
               continue;
            case -2043476970:
               if (fI.a()) {
                  var11 = -1116159068;
                  var11 = eE.cq(var11, -831227103);
               } else {
                  var11 = 924480487;
                  var11 = eE.cp(var11, -1926624011);
               }
               continue;
            case -2043476969:
               var4 = new ArrayList(var3);
               var5 = new long[var3];
               var6 = new long[var3];
               var7 = 0;
               var8 = var0.entrySet().iterator();
               var11 = (976467434) + -918843935 + 736908079;
         }

         while (true) {
            switch (var11) {
               case 794531577:
                  byte[] var12 = fI.n(var5, var6, var1);
                  if (var12 != null) {
                     var11 = Math.max(
                           Math.max(1525056310 / (3), 321046640)
                              - (2115703214),
                           769627279
                        )
                        + (550127254);
                     switch (var11) {
                        case 1319754533:
                        default:
                           int var13 = 0;
                           int var14 = 0;
                           var11 = -2120122229;
                           var11 = eE.ct(var11, 1966682877);

                           while (true) {
                              switch (var11) {
                                 case 1026543126:
                                    return (boolean)var13;
                                 case 1026543127:
                                    var14++;
                                    var11 = (-2120122229) / 13 - -1189629454;
                                    break;
                                 case 1026543128:
                                    bR.e(Double.longBitsToDouble(Long.parseUnsignedLong("fnp87i3gd0o8p", 32) ^ -4907507900121849575L));
                                    GuiDraw.restoreStyle((boolean)((int)2115469940L ^ true));
                                    return (boolean)var13;
                                 case 1026543129:
                                 default:
                                    if (var14 < var3) {
                                       var11 = -985684567;
                                       var11 = eE.cu(var11, -1025377678);
                                    } else {
                                       var11 = 1556472006 ^ 1191627972 ^ 653058580;
                                    }
                                    break;
                                 case 1026543130:
                                    var0.remove(var4.get(var14));
                                    var13 = 1;
                                    var11 = (Math.max(278030895, -1980360812) + 1706644474)
                                          / (3)
                                       - (-364984671);
                                    break;
                                 case 1026543131:
                                    if (var12[var14] == 0) {
                                       var11 = (
                                             Math.max(1267093933, 678754728)
                                                   / 2
                                                   * -1115875543
                                                ^ -1548842853
                                          )
                                          + 476807485;
                                    } else {
                                       var11 = (Math.max(278030895, -1980360812) + 1706644474)
                                             / (3)
                                          - (-364984671);
                                    }
                              }
                           }
                        case 1319754534:
                           throw null;
                     }
                  }

                  var11 = 924480487;
                  var11 = eE.cs(var11, 938626243);
                  continue label75;
               case 794531578:
               default:
                  if (var8.hasNext()) {
                     var11 = ((-1051562986) * (82420267) + (-438441767) - (1970892177))
                           / (7)
                        + (924774470);
                  } else {
                     var11 = -1770576079;
                     var11 = eE.cr(var11, 1532553409);
                  }
                  break;
               case 794531579:
                  throw null;
               case 794531580:
                  Entry var9 = (Entry)var8.next();
                  var4.add((BlockPos)var9.getKey());
                  iM var10 = (iM)var9.getValue();
                  var5[var7] = var10.b();
                  var6[var7] = var10.d();
                  var7++;
                  var11 = 976467434 + (-918843935) + (736908079);
            }
         }
      }
   }

   private static boolean n(iM var0, long var1) {
      int var4 = 1907968954;
      var4 = eE.ba(var4, -786565029);
      Boolean var3;
      switch (var4) {
         case 1399753134:
         default:
            var3 = fI.m(var0.b(), var0.d(), var1);
            if (var3 != null) {
               var4 = -1002828836;
               var4 = eE.aX(var4, -1998993392);
            } else {
               var4 = (-1854785860 - -908518980 + (1055939091)) * (-2112140885)
                  + 1286021563;
            }
            break;
         case 1399753135:
            return (boolean)((int)-2065377898L ^ true);
      }

      while (true) {
         int var10000;
         switch (var4) {
            case 309270123:
            default:
               return var3;
            case 309270124:
               if (var0.a() + (Long.parseUnsignedLong("c7fiu04gm0nra", 32) ^ -4341929631810992022L) > var1) {
                  var4 = -283323688;
                  var4 = eE.aY(var4, 354176118);
               } else {
                  var4 = (
                        Math.max(Math.max(-1293789643, 1550161587), -1437730169)
                           ^ -1618375988
                     )
                     - (-1317206510);
               }
               continue;
            case 309270125:
               var10000 = 0;
               var4 = -382437775;
               var4 = eE.aZ(var4, -146247152);
               break;
            case 309270126:
               GrimCombatCoordinator.sameLook(
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1056964608),
                  Float.intBitsToFloat(1098907648)
               );
               var4 = 1870569460;
               var4 = eE.aW(var4, 194670756);
               continue;
            case 309270127:
               var10000 = 1;
               var4 = (-382437775) / (7) ^ 837456189;
         }

         switch (var4) {
            case -850080981:
               throw null;
            case -850080980:
            default:
               return (boolean)var10000;
         }
      }
   }

// $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void p(long var0) {
      int var11 = Math.max(809884866, -1827957894) * (902385579) + (-914091947);

      while (true) {
         switch (var11) {
            case 362832873:
               vI.values();
               tk.O(8);
               return;
            case 362832874:
               IOException var10000;
               label361: {
                  int var2 = 0;
                  HashMap var3 = new HashMap();
                  var11 = -1014683796;
                  var11 = eE.da(var11, -1467837988);
                  switch (var11) {
                     case -1098508339:
                        break;
                     case -1098508338:
                     default:
                        label358: {
                           label357: {
                              DirectoryStream var4;
                              try {
                                 var4 = Files.newDirectoryStream(i, "*.skip");
                              } catch (IOException | RuntimeException var34) {
                                 var10000 = var34;
                                 var11 = 283877264 * (917162271) / 14
                                       - -602043316
                                       + -1043214025
                                    ^ -1743457778;
                                 switch (var11) {
                                    case 1957214717:
                                    default:
                                       break label361;
                                    case 1957214718:
                                       break label357;
                                 }
                              }

                              var11 = 729963059;
                              var11 = eE.db(var11, -53153959);
                              switch (var11) {
                                 case 966443889:
                                    kN.q(
                                       0,
                                       -4,
                                       -1,
                                       255
                                    );
                                    return;
                                 case 966443890:
                                 default:
                                    label391: {
                                       label371: {
                                          label372: {
                                             Iterator var5;
                                             try {
                                                var5 = var4.iterator();
                                             } catch (Throwable var32) {
                                                var10000 = var32;
                                                var11 = (1461538804 ^ -472433651 ^ 1555836553)
                                                   - -1572463556;
                                                switch (var11) {
                                                   case 1177567539:
                                                      break label371;
                                                   case 1177567540:
                                                   default:
                                                      break label372;
                                                }
                                             } catch (IOException | RuntimeException var33) {
                                                var10000 = var33;
                                                var11 = 283877264 * (917162271) / 14
                                                      - -602043316
                                                      + -1043214025
                                                   ^ -1743457778;
                                                switch (var11) {
                                                   case 1957214717:
                                                   default:
                                                      break label361;
                                                   case 1957214718:
                                                      break label391;
                                                }
                                             }

                                             var11 = 818777760;
                                             var11 = eE.dc(var11, -610068095);

                                             label345:
                                             while (true) {
                                                switch (var11) {
                                                   case 687810891:
                                                      try {
                                                         var4.close();
                                                      } catch (IOException | RuntimeException var17) {
                                                         var10000 = var17;
                                                         var11 = 283877264
                                                                  * (917162271)
                                                                  / 14
                                                               - -602043316
                                                               + -1043214025
                                                            ^ -1743457778;
                                                         switch (var11) {
                                                            case 1957214717:
                                                            default:
                                                               break label361;
                                                            case 1957214718:
                                                               break label391;
                                                         }
                                                      }

                                                      var11 = (100734248 - (-829307246))
                                                            * 824881799
                                                            * (969414603)
                                                         ^ 993419469;
                                                      break;
                                                   case 687810892:
                                                      m(f, var0);
                                                      return;
                                                   case 687810893:
                                                      Path var39;
                                                      label330: {
                                                         label329: {
                                                            try {
                                                               var39 = (Path)var5.next();
                                                               if (!var39.getFileName().toString().equals(sW.F(j) + ".skip")) {
                                                                  break label329;
                                                               }
                                                            } catch (Throwable var28) {
                                                               var10000 = var28;
                                                               var11 = (1461538804 ^ -472433651 ^ 1555836553)
                                                                  - -1572463556;
                                                               switch (var11) {
                                                                  case 1177567539:
                                                                     break label371;
                                                                  case 1177567540:
                                                                  default:
                                                                     break label345;
                                                               }
                                                            } catch (IOException | RuntimeException var29) {
                                                               var10000 = var29;
                                                               var11 = 283877264
                                                                        * (917162271)
                                                                        / 14
                                                                     - -602043316
                                                                     + -1043214025
                                                                  ^ -1743457778;
                                                               switch (var11) {
                                                                  case 1957214717:
                                                                  default:
                                                                     break label361;
                                                                  case 1957214718:
                                                                     break label391;
                                                               }
                                                            }

                                                            var11 = Math.max(
                                                                     -1917611174 ^ 1244759144,
                                                                     -1497279207
                                                                  )
                                                                  - (-1131543025)
                                                               ^ -437620368;
                                                            break label330;
                                                         }

                                                         var11 = -1310172928;
                                                         var11 = eE.de(var11, 137956320);
                                                      }

                                                      switch (var11) {
                                                         case -283221933:
                                                         default:
                                                            var11 = (
                                                                     818777760
                                                                           + -614387958
                                                                           + (-90058302)
                                                                        ^ 1704110502
                                                                  )
                                                                  + 1222697460
                                                               ^ -2065948180;
                                                            continue;
                                                         case -283221932:
                                                            py.v(100, 11, 0);
                                                         case -283221931:
                                                      }

                                                      Long var9;
                                                      long var41;
                                                      label322: {
                                                         label321: {
                                                            try {
                                                               var41 = Files.getLastModifiedTime(var39).toMillis();
                                                               var3.put(var39, var41);
                                                               var9 = g.get(var39);
                                                               if (var9 == null) {
                                                                  break label321;
                                                               }
                                                            } catch (Throwable var26) {
                                                               var10000 = var26;
                                                               var11 = (1461538804 ^ -472433651 ^ 1555836553)
                                                                  - -1572463556;
                                                               switch (var11) {
                                                                  case 1177567539:
                                                                     break label371;
                                                                  case 1177567540:
                                                                  default:
                                                                     break label345;
                                                               }
                                                            } catch (IOException | RuntimeException var27) {
                                                               var10000 = var27;
                                                               var11 = 283877264
                                                                        * (917162271)
                                                                        / 14
                                                                     - -602043316
                                                                     + -1043214025
                                                                  ^ -1743457778;
                                                               switch (var11) {
                                                                  case 1957214717:
                                                                  default:
                                                                     break label361;
                                                                  case 1957214718:
                                                                     break label391;
                                                               }
                                                            }

                                                            var11 = -1395367349;
                                                            var11 = eE.df(var11, -548716266);
                                                            break label322;
                                                         }

                                                         var11 = (
                                                               (-1717558410 ^ -288689897 ^ 910493933)
                                                                     * -175800587
                                                                  ^ -175573459
                                                            )
                                                            - (762786830);
                                                      }

                                                      label316:
                                                      while (true) {
                                                         switch (var11) {
                                                            case 1427817919:
                                                               var11 = 818777760;
                                                               var11 = eE.dg(var11, 1370866621);
                                                               continue label345;
                                                            case 1427817920:
                                                               var11 = -1757240360;
                                                               var11 = eE.di(var11, -261309112);
                                                               break;
                                                            case 1427817921:
                                                            default:
                                                               label313: {
                                                                  try {
                                                                     if (var9 != var41) {
                                                                        break label313;
                                                                     }
                                                                  } catch (Throwable var24) {
                                                                     var10000 = var24;
                                                                     var11 = (1461538804 ^ -472433651 ^ 1555836553)
                                                                        - -1572463556;
                                                                     switch (var11) {
                                                                        case 1177567539:
                                                                           break label371;
                                                                        case 1177567540:
                                                                        default:
                                                                           break label345;
                                                                     }
                                                                  } catch (IOException | RuntimeException var25) {
                                                                     var10000 = var25;
                                                                     var11 = 283877264
                                                                              * (917162271)
                                                                              / 14
                                                                           - -602043316
                                                                           + -1043214025
                                                                        ^ -1743457778;
                                                                     switch (var11) {
                                                                        case 1957214717:
                                                                        default:
                                                                           break label361;
                                                                        case 1957214718:
                                                                           break label391;
                                                                     }
                                                                  }

                                                                  var11 = -117901082
                                                                     + (1545719001);
                                                                  break;
                                                               }

                                                               var11 = (
                                                                     (
                                                                              -1717558410
                                                                                 ^ -288689897
                                                                                 ^ 910493933
                                                                           )
                                                                           * (-175800587)
                                                                        ^ -175573459
                                                                  )
                                                                  - 762786830;
                                                               break;
                                                            case 1427817922:
                                                               oX.e(12);
                                                            case 1427817918:
                                                               var11 = (
                                                                        818777760 + -614387958 + -90058302
                                                                           ^ 1704110502
                                                                     )
                                                                     + (1222697460)
                                                                  ^ -2065948180;
                                                               continue label345;
                                                            case 1427817923:
                                                               try {
                                                                  h.put(var39, t(Files.readAllLines(var39, StandardCharsets.UTF_8)));
                                                                  g.put(var39, var41);
                                                                  var2 = 1;
                                                               } catch (IOException | RuntimeException var21) {
                                                                  var11 = 1012361274;
                                                                  var11 = eE.du(var11, -1867566618);

                                                                  while (true) {
                                                                     switch (var11) {
                                                                        case -228127982:
                                                                           bp.j(
                                                                              0,
                                                                              100,
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("5bc2cnsofgej3", 32) ^ 1557203955207387747L)
                                                                           );
                                                                           jI.f(
                                                                              (boolean)((int)460874991L ^ true),
                                                                              (boolean)(0),
                                                                              (boolean)(0),
                                                                              Double.longBitsToDouble(Long.parseUnsignedLong("6hc5delabffc1", 32) ^ 6287215799253319041L),
                                                                              0
                                                                           );
                                                                           var11 = 832908391
                                                                                 / 6
                                                                                 / (15)
                                                                              ^ -1359124415;
                                                                           break;
                                                                        case -228127981:
                                                                        default:
                                                                           try {
                                                                              ;
                                                                           } catch (Throwable var18) {
                                                                              var10000 = var18;
                                                                              var11 = (
                                                                                    1461538804 ^ -472433651 ^ 1555836553
                                                                                 )
                                                                                 - -1572463556;
                                                                              switch (var11) {
                                                                                 case 1177567539:
                                                                                    break label371;
                                                                                 case 1177567540:
                                                                                 default:
                                                                                    break label345;
                                                                              }
                                                                           } catch (IOException | RuntimeException var19) {
                                                                              var10000 = var19;
                                                                              var11 = 283877264
                                                                                       * (917162271)
                                                                                       / 14
                                                                                    - -602043316
                                                                                    + -1043214025
                                                                                 ^ -1743457778;
                                                                              switch (var11) {
                                                                                 case 1957214717:
                                                                                 default:
                                                                                    break label361;
                                                                                 case 1957214718:
                                                                                    break label391;
                                                                              }
                                                                           }

                                                                           var11 = Math.max(
                                                                                 -1757240360 ^ 28894662,
                                                                                 1761708242
                                                                              )
                                                                              ^ -153649810
                                                                              ^ -892588030;
                                                                           continue label316;
                                                                     }
                                                                  }
                                                               } catch (Throwable var22) {
                                                                  var10000 = var22;
                                                                  var11 = (1461538804 ^ -472433651 ^ 1555836553)
                                                                     - -1572463556;
                                                                  switch (var11) {
                                                                     case 1177567539:
                                                                        break label371;
                                                                     case 1177567540:
                                                                     default:
                                                                        break label345;
                                                                  }
                                                               } catch (IOException | RuntimeException var23) {
                                                                  var10000 = var23;
                                                                  var11 = 283877264
                                                                           * (917162271)
                                                                           / 14
                                                                        - -602043316
                                                                        + -1043214025
                                                                     ^ -1743457778;
                                                                  switch (var11) {
                                                                     case 1957214717:
                                                                     default:
                                                                        break label361;
                                                                     case 1957214718:
                                                                        break label391;
                                                                  }
                                                               }

                                                               var11 = -1030022780;
                                                               var11 = eE.dh(var11, 410585299);
                                                         }
                                                      }
                                                   case 687810894:
                                                      throw null;
                                                   case 687810895:
                                                      f.clear();
                                                      if (q(var0)) {
                                                         var11 = -72731450;
                                                         var11 = eE.do(var11, -119216577);
                                                      } else {
                                                         var11 = 1079876852
                                                            + (-894636715)
                                                            + 502570763;
                                                      }
                                                      break;
                                                   case 687810896:
                                                      return;
                                                   case 687810897:
                                                      if (h.keySet().retainAll(var3.keySet())) {
                                                         var11 = -1086121123;
                                                         var11 = eE.dl(var11, -1485341548);
                                                      } else {
                                                         var11 = -2004522269
                                                            + -1353508584
                                                            - (837993187)
                                                            - 2122118004
                                                            - 1583981645;
                                                      }
                                                      break;
                                                   case 687810898:
                                                   default:
                                                      label342: {
                                                         try {
                                                            if (!var5.hasNext()) {
                                                               break label342;
                                                            }
                                                         } catch (Throwable var30) {
                                                            var10000 = var30;
                                                            var11 = (1461538804 ^ -472433651 ^ 1555836553)
                                                               - -1572463556;
                                                            switch (var11) {
                                                               case 1177567539:
                                                                  break label371;
                                                               case 1177567540:
                                                               default:
                                                                  break label345;
                                                            }
                                                         } catch (IOException | RuntimeException var31) {
                                                            var10000 = var31;
                                                            var11 = 283877264
                                                                     * (917162271)
                                                                     / 14
                                                                  - -602043316
                                                                  + -1043214025
                                                               ^ -1743457778;
                                                            switch (var11) {
                                                               case 1957214717:
                                                               default:
                                                                  break label361;
                                                               case 1957214718:
                                                                  break label391;
                                                            }
                                                         }

                                                         var11 = (1222978796) - -1424063528 ^ -1254522791;
                                                         break;
                                                      }

                                                      var11 = -1569725332;
                                                      var11 = eE.dd(var11, 1312631047);
                                                      break;
                                                   case 687810899:
                                                      var11 = (
                                                               Math.max(-1168265322, -986577226) * -755031481
                                                                  ^ -1649052555
                                                            )
                                                            * (-1833532785)
                                                         - 694468880;
                                                      break;
                                                   case 687810900:
                                                      Iterator var35 = h.values().iterator();
                                                      var11 = (3930341)
                                                            * (-1613471893)
                                                            * (-757695607)
                                                         + (1687907869);

                                                      label259:
                                                      while (true) {
                                                         switch (var11) {
                                                            case 1132908298:
                                                               ln.v(
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("cue5kf1k38689", 32) ^ -8126547098352740087L),
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("75d4agvkm5l1j", 32) ^ 5567727355677561907L)
                                                               );
                                                               lG.a();
                                                            case 1132908301:
                                                               Map var37 = (Map)var35.next();
                                                               Iterator var6 = var37.entrySet().iterator();
                                                               var11 = 1950273472;
                                                               var11 = eE.dp(var11, -861312363);

                                                               label255:
                                                               while (true) {
                                                                  switch (var11) {
                                                                     case -10017138:
                                                                     default:
                                                                        if (var6.hasNext()) {
                                                                           var11 = -1528253387;
                                                                           var11 = eE.dr(var11, 1252050529);
                                                                        } else {
                                                                           var11 = -682859794;
                                                                           var11 = eE.dq(var11, 481551886);
                                                                        }
                                                                        break;
                                                                     case -10017137:
                                                                        Entry var7 = (Entry)var6.next();
                                                                        if (n((iM)var7.getValue(), var0)) {
                                                                           var11 = -2128456520;
                                                                           var11 = eE.ds(var11, 1187463552);
                                                                        } else {
                                                                           var11 = Math.max(
                                                                                 1080714668 * (710356415),
                                                                                 -1357555410
                                                                              )
                                                                              ^ -883837575;
                                                                        }

                                                                        while (true) {
                                                                           switch (var11) {
                                                                              case 1682238549:
                                                                                 break label358;
                                                                              case 1682238550:
                                                                              default:
                                                                                 f.merge((BlockPos)var7.getKey(), (iM)var7.getValue(), tB::r);
                                                                                 var11 = 1080714668;
                                                                                 var11 = eE.dt(var11, 718610679);
                                                                                 break;
                                                                              case 1682238551:
                                                                                 var11 = (
                                                                                          Math.max(
                                                                                                1950273472 / 2,
                                                                                                -1349279175
                                                                                             )
                                                                                             + (-1405420550)
                                                                                       )
                                                                                       * 1818890355
                                                                                    - (1907709024);
                                                                                 continue label255;
                                                                           }
                                                                        }
                                                                     case -10017136:
                                                                        break label358;
                                                                     case -10017135:
                                                                        var11 = 3930341
                                                                              * -1613471893
                                                                              * (-757695607)
                                                                           + 1687907869;
                                                                        continue label259;
                                                                  }
                                                               }
                                                            case 1132908299:
                                                               return;
                                                            case 1132908300:
                                                            default:
                                                               if (var35.hasNext()) {
                                                                  var11 = (2077374194) + -62987263 - (103036676)
                                                                     ^ 845819106;
                                                               } else {
                                                                  var11 = (1497645095) - (526741150)
                                                                     ^ 2052595330;
                                                               }
                                                         }
                                                      }
                                                   case 687810901:
                                                      var2 = 1;
                                                      var11 = -2004522269;
                                                      var11 = eE.dm(var11, 1118407982);
                                                      break;
                                                   case 687810902:
                                                      label298: {
                                                         try {
                                                            if (var4 == null) {
                                                               break label298;
                                                            }
                                                         } catch (IOException | RuntimeException var20) {
                                                            var10000 = var20;
                                                            var11 = 283877264
                                                                     * (917162271)
                                                                     / 14
                                                                  - -602043316
                                                                  + -1043214025
                                                               ^ -1743457778;
                                                            switch (var11) {
                                                               case 1957214717:
                                                               default:
                                                                  break label361;
                                                               case 1957214718:
                                                                  break label391;
                                                            }
                                                         }

                                                         var11 = 122177981
                                                               * (-1604616503)
                                                               / (8)
                                                            - (-884452318);
                                                         break;
                                                      }

                                                      var11 = (100734248 - (-829307246))
                                                            * 824881799
                                                            * 969414603
                                                         ^ 993419469;
                                                      break;
                                                   case 687810903:
                                                      g.keySet().retainAll(var3.keySet());
                                                      if (var2 == 0) {
                                                         var11 = (-1379338651)
                                                            + 2082115125
                                                            + (-14965582);
                                                      } else {
                                                         var11 = 198157541;
                                                         var11 = eE.dn(var11, 938816896);
                                                      }
                                                }
                                             }
                                          }

                                          Throwable var38;
                                          label231: {
                                             label230: {
                                                try {
                                                   var38 = var10000;
                                                   if (var4 == null) {
                                                      break label230;
                                                   }
                                                } catch (IOException | RuntimeException var16) {
                                                   var10000 = var16;
                                                   var11 = 283877264 * (917162271) / 14
                                                         - -602043316
                                                         + -1043214025
                                                      ^ -1743457778;
                                                   switch (var11) {
                                                      case 1957214717:
                                                      default:
                                                         break label361;
                                                      case 1957214718:
                                                         break label391;
                                                   }
                                                }

                                                var11 = (243195613) * 1941069737 * (-2042996791)
                                                   - (-878863475)
                                                   + (-902579895);
                                                break label231;
                                             }

                                             var11 = 513340613 / (7) + -747133849 - 722488386;
                                          }

                                          label224:
                                          while (true) {
                                             switch (var11) {
                                                case -1396287863:
                                                default:
                                                   try {
                                                      var4.close();
                                                   } catch (Throwable var14) {
                                                      var10000 = var14;
                                                      var11 = 541455003;
                                                      var11 = eE.dv(var11, 785214112);

                                                      while (true) {
                                                         switch (var11) {
                                                            case -1055618113:
                                                            default:
                                                               try {
                                                                  Throwable var40 = var10000;
                                                                  var38.addSuppressed(var40);
                                                               } catch (IOException | RuntimeException var13) {
                                                                  var10000 = var13;
                                                                  var11 = 283877264
                                                                           * (917162271)
                                                                           / 14
                                                                        - -602043316
                                                                        + -1043214025
                                                                     ^ -1743457778;
                                                                  switch (var11) {
                                                                     case 1957214717:
                                                                     default:
                                                                        break label361;
                                                                     case 1957214718:
                                                                        break label391;
                                                                  }
                                                               }

                                                               var11 = 513340613;
                                                               var11 = eE.dk(var11, 298466669);
                                                               continue label224;
                                                            case -1055618112:
                                                               pq.x(Double.longBitsToDouble(Long.parseUnsignedLong("evm2tp9mnejq6", 32) ^ 5780473245731344198L));
                                                               GrimCombatCoordinator.finishEmergencyMainhandBridgeAuthority(
                                                                  Long.parseUnsignedLong("9mpogm6nk0hh9", 32) ^ 7248806719894043092L
                                                               );
                                                               var11 = 2139647331;
                                                               var11 = eE.cZ(var11, 647589851);
                                                         }
                                                      }
                                                   } catch (IOException | RuntimeException var15) {
                                                      var10000 = var15;
                                                      var11 = 283877264 * (917162271) / 14
                                                            - -602043316
                                                            + -1043214025
                                                         ^ -1743457778;
                                                      switch (var11) {
                                                         case 1957214717:
                                                         default:
                                                            break label361;
                                                         case 1957214718:
                                                            break label391;
                                                      }
                                                   }

                                                   var11 = 1867232223;
                                                   var11 = eE.dj(var11, -192350173);
                                                   break;
                                                case -1396287862:
                                                   try {
                                                      throw var38;
                                                   } catch (IOException | RuntimeException var12) {
                                                      var10000 = var12;
                                                      var11 = 283877264 * (917162271) / 14
                                                            - -602043316
                                                            + -1043214025
                                                         ^ -1743457778;
                                                      switch (var11) {
                                                         case 1957214717:
                                                         default:
                                                            break label361;
                                                         case 1957214718:
                                                            break label391;
                                                      }
                                                   }
                                                case -1396287861:
                                                   jV.y(
                                                      (boolean)(1),
                                                      (boolean)((int)590802152L ^ true),
                                                      2,
                                                      2,
                                                      -6,
                                                      (boolean)(0),
                                                      -1,
                                                      1000,
                                                      11
                                                   );
                                                   jA.g(
                                                      Float.intBitsToFloat(1120403456),
                                                      Float.intBitsToFloat(-1082130432),
                                                      Float.intBitsToFloat(1065353216)
                                                   );
                                                   var11 = Math.max(805743062, 2094290985)
                                                         * (-452362959)
                                                      ^ -646061355;
                                                   break;
                                                case -1396287860:
                                                   var11 = 513340613 / (7)
                                                      + -747133849
                                                      - 722488386;
                                             }
                                          }
                                       }

                                       ol.a();
                                       ed.l(Double.longBitsToDouble(Long.parseUnsignedLong("37raedffadch0", 32) ^ -8350431908871097824L));
                                       return;
                                    }
                              }
                           }

                           ct.y(1, 100, 6164);
                           return;
                        }
                  }

                  ow.p(
                     Double.longBitsToDouble(Long.parseUnsignedLong("60dhuqhfb70gj", 32) ^ 6932797758226268691L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("f098ipfril310", 32) ^ -1142486263234130912L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3blu6sco2go7d", 32) ^ -8491599893315952403L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("fie12020n3huh", 32) ^ 5100363963564148689L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("c94hcq1n8q2b", 32) ^ 4167115424702687307L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("40lavcs4ektgs", 32) ^ 9202366309737330204L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7hveg2797dr6f", 32) ^ 8718353228623178959L),
                     (boolean)((int)-1680775171L ^ true),
                     Double.longBitsToDouble(Long.parseUnsignedLong("90qc4go8v1gkh", 32) ^ -3436945229252345199L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("8tee1beltgt4r", 32) ^ 3551582380627621019L),
                     (boolean)(1)
                  );
                  return;
               }

               IOException var36 = var10000;
               ReportOnce.report("AutoBuild team skips read", var36);
               return;
            case 362832875:
            default:
               if (!Files.isDirectory(i)) {
                  var11 = (
                        (Math.max(-599815744, -24866030) ^ 384087655)
                              - (1622699709)
                           ^ -777566639
                     )
                     - 1080069373;
               } else {
                  var11 = ((-1817411508) * (2045250631) ^ -1149896770)
                        / 12
                     + 540660315;
               }
               break;
            case 362832876:
               return;
         }
      }
   }

   private static boolean q(long var0) {
      int var17 = 701302630;
      var17 = eE.co(var17, -1501035188);

      while (true) {
         switch (var17) {
            case -259058621:
               return (boolean)((int)1255978568L ^ true);
            case -259058620:
               mJ.f(
                  2,
                  2,
                  15841,
                  0,
                  0,
                  1,
                  4,
                  10750,
                  1,
                  8
               );
               var17 = -808077688;
               var17 = eE.bY(var17, 980348199);
               break;
            case -259058619:
               long var2 = Long.parseUnsignedLong("f27fjap2646qv", 32) ^ -1072433584404292769L;
               Iterator var4 = h.values().iterator();
               var17 = (739869779)
                  + (-1533488022)
                  + -1153671464
                  - 996391327
                  - (960881287);

               label106:
               while (true) {
                  switch (var17) {
                     case 390404972:
                        GuiDraw.sketch();
                        break label106;
                     case 390404973:
                        Map var5 = (Map)var4.next();
                        var2 += var5.size();
                        if (var2 > (Long.parseUnsignedLong("gul9v1m8f80m", 32) ^ 610987583899869206L)) {
                           var17 = -1802763352;
                           var17 = eE.ce(var17, -1624275732);
                        } else {
                           var17 = 1630797599;
                           var17 = eE.cd(var17, -1153624034);
                        }

                        switch (var17) {
                           case 1596931657:
                           default:
                              return (boolean)((int)1921913101L ^ true);
                           case 1596931658:
                              var17 = 739869779;
                              var17 = eE.cf(var17, -1235804239);
                              continue;
                           case 1596931659:
                              return (boolean)((int)455436847L ^ true);
                        }
                     case 390404974:
                        break label106;
                     case 390404975:
                     default:
                        if (var4.hasNext()) {
                           var17 = -944086435;
                           var17 = eE.cc(var17, -48754551);
                        } else {
                           var17 = -1624891436;
                           var17 = eE.cb(var17, -680475473);
                        }
                  }
               }

               int var18 = (int)var2;
               if (var18 == 0) {
                  var17 = ((-1695417014) + -646877856) * -1485990365
                     - (-1095001329);
               } else {
                  var17 = Math.max(1097623638 / 11, 1044013782)
                        / 6
                     ^ -1310554551;
               }

               while (true) {
                  switch (var17) {
                     case -1145203153:
                     default:
                        return (boolean)((int)1531416524L ^ true);
                     case -1145203152:
                        long[] var19 = new long[var18 * 4];
                        int var6 = 0;
                        Iterator var7 = h.values().iterator();
                        var17 = -1177339415;
                        var17 = eE.cg(var17, -1270320457);

                        label96:
                        while (true) {
                           switch (var17) {
                              case -1913097337:
                                 Map var24 = (Map)var7.next();
                                 Iterator var25 = var24.entrySet().iterator();
                                 var17 = -21933782;
                                 var17 = eE.ch(var17, -980811192);

                                 while (true) {
                                    switch (var17) {
                                       case -1060022186:
                                          var17 = ((-1177339415) / 11 - (848090066))
                                                / (5)
                                                * 533718445
                                             + -1984787102;
                                          continue label96;
                                       case -1060022185:
                                          iC.w(
                                             1,
                                             -2,
                                             31,
                                             0,
                                             5,
                                             0
                                          );
                                          var17 = 386914847;
                                          var17 = eE.ca(var17, -533516367);
                                          break;
                                       case -1060022184:
                                       default:
                                          if (var25.hasNext()) {
                                             var17 = Math.max(
                                                   -2127033961 / (10),
                                                   248667005
                                                )
                                                + -1308689188;
                                          } else {
                                             var17 = -987774642;
                                             var17 = eE.ci(var17, -58128088);
                                          }
                                          break;
                                       case -1060022183:
                                          Entry var26 = (Entry)var25.next();
                                          BlockPos var27 = (BlockPos)var26.getKey();
                                          iM var28 = (iM)var26.getValue();
                                          var19[var6++] = fI.c(var27.getX(), var27.getY());
                                          var19[var6++] = fI.d(var27.getZ(), var28.c());
                                          var19[var6++] = var28.b();
                                          var19[var6++] = var28.d();
                                          var17 = -21933782;
                                          var17 = eE.cj(var17, -1149778728);
                                    }
                                 }
                              case -1913097336:
                                 break label96;
                              case -1913097335:
                                 kz.a();
                                 bY.g(Double.longBitsToDouble(Long.parseUnsignedLong("43r9hgtpqgda2", 32) ^ -140401555547867838L));
                                 break label96;
                              case -1913097334:
                              default:
                                 if (var7.hasNext()) {
                                    var17 = ((-1572107756) + 658723151 - (-768544710)) / 6
                                       - (1888957355);
                                 } else {
                                    var17 = (-689786981) / (14) - 1863826838;
                                 }
                           }
                        }

                        long[] var23 = fI.t(var19, var0);
                        if (var23 == null) {
                           var17 = 283177765;
                           var17 = eE.ck(var17, -457585535);
                        } else {
                           var17 = (1327197488 - 595735701 ^ 264893373)
                              + 882199880
                              - 1617164622;
                        }

                        switch (var17) {
                           case -125690081:
                              return (boolean)(1);
                           case -125690080:
                              int var8 = 0;
                              var17 = -1187182796;
                              var17 = eE.cl(var17, 849711517);

                              while (true) {
                                 switch (var17) {
                                    case 1876864290:
                                       return (boolean)(1);
                                    case 1876864291:
                                       throw null;
                                    case 1876864292:
                                    default:
                                       if (var8 < var23.length) {
                                          var17 = 183158846;
                                          var17 = eE.cm(var17, -730163834);
                                       } else {
                                          var17 = 1899647364 - (839751144) - (-816968070);
                                       }
                                       break;
                                    case 1876864293:
                                       int var9 = fI.e(var23[var8]);
                                       int var10 = fI.f(var23[var8]);
                                       int var11 = fI.g(var23[var8 + 1]);
                                       int var12 = fI.h(var23[var8 + (1)]);
                                       long var13 = var23[var8 + (2)];
                                       long var15 = var23[var8 + 3];
                                       f.put(new BlockPos(var9, var10, var11), new iM(var13, var12, var15));
                                       var8 += 4;
                                       var17 = -1187182796;
                                       var17 = eE.cn(var17, 747159509);
                                 }
                              }
                           case -125690079:
                           default:
                              return (boolean)((int)-874350150L ^ true);
                        }
                     case -1145203151:
                        nd.i(
                           (boolean)(0),
                           Long.parseUnsignedLong("2t684uvlm5br9", 32) ^ 3357720460033961824L,
                           Long.parseUnsignedLong("454aaf6u9pmcl", 32) ^ -4796696964842183062L,
                           Long.parseUnsignedLong("df2vckca4vn45", 32) ^ -2914976148627661689L
                        );
                        rX.c(
                           Double.longBitsToDouble(Long.parseUnsignedLong("8nv3ajsk8p60i", 32) ^ -3758136657228031982L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5k3n4dpunvpho", 32) ^ 1877689257863145016L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ast8agtff9l75", 32) ^ 1262426847077258469L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1qkn8ghgkoci4", 32) ^ 6724692848883282500L)
                        );
                        var17 = 1799647014;
                        var17 = eE.bZ(var17, 1838363099);
                  }
               }
            case -259058618:
            default:
               if (!fI.a()) {
                  var17 = (-1797264685 / (16) - (-238131655)) * -1875689219
                     + 1913202850;
               } else {
                  var17 = (
                        (Math.max(1750070181, -124468739) - 477511312)
                              / (7)
                           ^ 186163807
                     )
                     - 289293006;
               }
         }
      }
   }

   private static iM r(iM var0, iM var1) {
      int var5 = -1330698226;
      var5 = eE.an(var5, 875429432);
      long var2;
      switch (var5) {
         case -858639390:
            iu.r(Double.longBitsToDouble(Long.parseUnsignedLong("3mgbjpfiket84", 32) ^ 338178766591718660L));
         case -858639391:
         default:
            var2 = Math.max(var0.b(), var1.b());
            if (var0.c() != var1.c()) {
               var5 = Math.max(-1463976381 ^ 1636460281, -1397241917)
                  - -1365611769
                  - 661111402
                  - (1821494653);
            } else {
               var5 = -1298594466;
               var5 = eE.al(var5, 1398937938);
            }
      }

      while (true) {
         iM var10000;
         switch (var5) {
            case -2036130357:
               throw null;
            case -2036130356:
            default:
               if (var0.c() > var1.c()) {
                  var5 = Math.max(
                        (-1630568305) * (495964213) * (-905613371), -1637441400
                     )
                     ^ -534876024;
               } else {
                  var5 = 1386861132 - (1077518843) + -456228818 ^ 1906159025;
               }
               continue;
            case -2036130355:
               return new iM(var2, var0.c(), Math.max(var0.d(), var1.d()));
            case -2036130354:
               var10000 = var1;
               var5 = -1639593532 / (2) + (-1416933703);
               break;
            case -2036130353:
               var10000 = var0;
               var5 = -1639593532;
               var5 = eE.am(var5, 1803641973);
         }

         switch (var5) {
            case 2058236827:
            default:
               iM var4 = var10000;
               return new iM(var2, var4.c(), var4.d());
            case 2058236828:
               throw null;
         }
      }
   }

   public static String s(Map<BlockPos, iM> var0) {
      label65: {
         int var8 = -1799531688;
         var8 = eE.aL(var8, 1145125247);
         int var1;
         switch (var8) {
            case -1820235908:
            default:
               var1 = var0.size();
               if (var1 <= 65536) {
                  var8 = -992311958
                        * -1954130781
                        * (-1748813099)
                        / (8)
                        / (3)
                     ^ 564528797;
               } else {
                  var8 = 399442843;
                  var8 = eE.aE(var8, 2073128040);
               }
               break;
            case -1820235907:
               break label65;
         }

         label64:
         while (true) {
            long[] var2;
            int var3;
            Iterator var4;
            switch (var8) {
               case 592835796:
                  vS.v(-4);
                  mD.k(
                     Double.longBitsToDouble(Long.parseUnsignedLong("7t5la4tl4qacd", 32) ^ 4517860462469917069L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("34t9qprbcp3od", 32) ^ -981438583748653299L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("27266sqr3h30i", 32) ^ 2047104724841827346L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3nu65dc2q8rkr", 32) ^ 295202839039602331L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("drg1j2752oquv", 32) ^ -7079602462727050273L),
                     -1.0,
                     Double.longBitsToDouble(Long.parseUnsignedLong("2ekhmc2d7edqf", 32) ^ 1775040991673661263L),
                     0,
                     Float.intBitsToFloat(0)
                  );
                  return "value";
               case 592835797:
               default:
                  if (fI.a()) {
                     var8 = -1597788975;
                     var8 = eE.aF(var8, -347313400);
                  } else {
                     var8 = 399442843 / 15 / (6) - -588397545;
                  }
                  continue;
               case 592835798:
                  StringBuilder var9 = new StringBuilder();
                  Iterator var13 = var0.entrySet().iterator();
                  var8 = Math.max(
                        1891909712 + (711403023) - (1043551763),
                        1799900194
                     )
                     - 548494414;

                  while (true) {
                     switch (var8) {
                        case 1251405777:
                           return var9.toString();
                        case 1251405778:
                           Entry var15 = (Entry)var13.next();
                           BlockPos var16 = (BlockPos)var15.getKey();
                           var9.append(var16.getX())
                              .append((char)(32))
                              .append(var16.getY())
                              .append((char)(32))
                              .append(var16.getZ())
                              .append((char)(32))
                              .append(((iM)var15.getValue()).b())
                              .append((char)(32))
                              .append(((iM)var15.getValue()).c())
                              .append(' ')
                              .append(((iM)var15.getValue()).d())
                              .append((char)(10));
                           var8 = Math.max(
                                 1891909712
                                    + 711403023
                                    - 1043551763,
                                 1799900194
                              )
                              - 548494414;
                           break;
                        case 1251405779:
                           throw null;
                        case 1251405780:
                        default:
                           if (var13.hasNext()) {
                              var8 = 751361734;
                              var8 = eE.aK(var8, -1155019871);
                           } else {
                              var8 = -776599481;
                              var8 = eE.aJ(var8, 1111170687);
                           }
                     }
                  }
               case 592835799:
                  var2 = new long[var1 * 4];
                  var3 = 0;
                  var4 = var0.entrySet().iterator();
                  var8 = Math.max(629689350, -1501433942) + (1202347792);
            }

            while (true) {
               switch (var8) {
                  case 1832037143:
                     Entry var5 = (Entry)var4.next();
                     BlockPos var6 = (BlockPos)var5.getKey();
                     iM var7 = (iM)var5.getValue();
                     var2[var3++] = fI.c(var6.getX(), var6.getY());
                     var2[var3++] = fI.d(var6.getZ(), var7.c());
                     var2[var3++] = var7.b();
                     var2[var3++] = var7.d();
                     var8 = Math.max(629689350, -1501433942) + 1202347792;
                     break;
                  case 1832037144:
                     String var14 = fI.u(var2);
                     if (var14 != null) {
                        var8 = -524420290;
                        var8 = eE.aI(var8, 1404882762);
                        switch (var8) {
                           case 465815393:
                           default:
                              return var14;
                           case 465815394:
                              break label64;
                        }
                     }

                     var8 = 399442843 / (15) / (6)
                        - (-588397545);
                     continue label64;
                  case 1832037145:
                     sk.k(
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(-1090519040),
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(1092616192)
                     );
                     jT.j(2, 2, 16, 1);
                  case 1832037142:
                  default:
                     if (var4.hasNext()) {
                        var8 = -1364184823;
                        var8 = eE.aH(var8, -350163623);
                     } else {
                        var8 = 641068438;
                        var8 = eE.aG(var8, -444043890);
                     }
               }
            }
         }
      }

      gZ.h((boolean)(1));
      ur.d(2, 100);
      return "false";
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Map<BlockPos, iM> t(List<String> var0) {
      int var10 = Math.max(-1503121649 ^ -615923536 ^ -789873871, -1549657344)
         ^ 441924867;

      while (true) {
         switch (var10) {
            case -1214404213:
               if (var0.size() <= (65536)) {
                  var10 = -275993275;
                  var10 = eE.bx(var10, -857035970);
               } else {
                  var10 = 378269991 ^ -849748336 ^ -570244764 ^ -1303558307;
               }
               break;
            case -1214404212:
               if (fI.a()) {
                  var10 = (-1602501253) / 12 + -1080862437;
               } else {
                  var10 = 378269991 ^ -849748336 ^ -570244764 ^ -1303558307;
               }
               break;
            case -1214404210:
               HashMap var18 = new HashMap();
               if (var0 == null) {
                  var10 = 1926622378 / 2 - (-2000878014);
               } else {
                  var10 = 587697258;
                  var10 = eE.bA(var10, 1927462281);
               }

               List var10000;
               switch (var10) {
                  case -1330778094:
                     df.g(
                        (boolean)(0),
                        (boolean)(0),
                        (boolean)(1),
                        11
                     );
                     ol.q(
                        Double.longBitsToDouble(Long.parseUnsignedLong("5vhmpob1r63dt", 32) ^ 6901442909522038205L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("fmiafodn6tb1l", 32) ^ -339652596099797963L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2iessn1mitdda", 32) ^ -7576289632201034326L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3jgbv2evam2pd", 32) ^ 8773433271874423597L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1b2gi094a87kd", 32) ^ 1552072822600507021L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("fnpbrofe07gs3", 32) ^ -4907380137810214013L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("653jhclukqha1", 32) ^ 2490052324690314561L),
                        10.0,
                        Double.longBitsToDouble(Long.parseUnsignedLong("320jkpff1ntb9", 32) ^ 8143199495192835433L)
                     );
                     return null;
                  case -1330778093:
                  default:
                     var10000 = new ArrayList();
                     var10 = Math.max(
                           (-1334872634) / (5) ^ 821227404, 1104762914
                        )
                        ^ -1867257523;
                     break;
                  case -1330778092:
                     var10000 = var0;
                     var10 = -1334872634;
                     var10 = eE.bB(var10, 1805667673);
               }

               switch (var10) {
                  case -781536913:
                  default:
                     Iterator var2 = var10000.iterator();
                     var10 = -262419750 ^ -1247489795 ^ -2045225705;

                     label193:
                     while (true) {
                        switch (var10) {
                           case -1008251088:
                           default:
                              if (var2.hasNext()) {
                                 var10 = (
                                          Math.max(Math.max(-68302090, -1441769505), -80889350)
                                             ^ 1846250852
                                       )
                                       / (6)
                                    + (-711572669);
                              } else {
                                 var10 = Math.max((1135010524) - 618345278, -395128468)
                                    - (1524916335);
                              }
                              break;
                           case -1008251087:
                              String var3 = (String)var2.next();
                              String[] var4 = var3.trim().split(" ");
                              if (var4.length < 4) {
                                 var10 = -262419750 ^ -1247489795 ^ -2045225705;
                                 break;
                              } else {
                                 var10 = Math.max(1191085508, -317561162) - (748315498);

                                 while (true) {
                                    switch (var10) {
                                       case 442770006:
                                          label188: {
                                             label215: {
                                                long var5;
                                                label186: {
                                                   label185: {
                                                      try {
                                                         var5 = Long.parseLong(var4[3]);
                                                         if (var4.length < (5)) {
                                                            break label185;
                                                         }
                                                      } catch (NumberFormatException var17) {
                                                         var10 = 30508617;
                                                         var10 = eE.bJ(var10, -180598418);
                                                         switch (var10) {
                                                            case 832546919:
                                                            default:
                                                               break label188;
                                                            case 832546920:
                                                               break label215;
                                                         }
                                                      }

                                                      var10 = -771368166;
                                                      var10 = eE.bF(var10, -897917267);
                                                      break label186;
                                                   }

                                                   var10 = 1903363221;
                                                   var10 = eE.bE(var10, -2088608037);
                                                }

                                                int var55;
                                                switch (var10) {
                                                   case 1056802792:
                                                   default:
                                                      try {
                                                         var55 = Math.max(0, Integer.parseInt(var4[4]));
                                                      } catch (NumberFormatException var15) {
                                                         var10 = 30508617;
                                                         var10 = eE.bJ(var10, -180598418);
                                                         switch (var10) {
                                                            case 832546919:
                                                            default:
                                                               break label188;
                                                            case 832546920:
                                                               break label215;
                                                         }
                                                      }

                                                      var10 = 753042472 * (1175962171) / 10
                                                         ^ -2023415076;
                                                      break;
                                                   case 1056802793:
                                                      return ReportOnce.counts();
                                                   case 1056802794:
                                                      try {
                                                         var55 = 0;
                                                      } catch (NumberFormatException var14) {
                                                         var10 = 30508617;
                                                         var10 = eE.bJ(var10, -180598418);
                                                         switch (var10) {
                                                            case 832546919:
                                                            default:
                                                               break label188;
                                                            case 832546920:
                                                               break label215;
                                                         }
                                                      }

                                                      var10 = 753042472
                                                            * (1175962171)
                                                            / (10)
                                                         ^ -2023415076;
                                                }

                                                switch (var10) {
                                                   case 2085929561:
                                                      tm.n(
                                                         -1,
                                                         1,
                                                         (boolean)((int)1858384060L ^ true),
                                                         0
                                                      );
                                                      return null;
                                                   case 2085929562:
                                                }

                                                int var7;
                                                label167: {
                                                   label166: {
                                                      try {
                                                         var7 = var55;
                                                         if (var4.length != 6) {
                                                            break label166;
                                                         }
                                                      } catch (NumberFormatException var16) {
                                                         var10 = 30508617;
                                                         var10 = eE.bJ(var10, -180598418);
                                                         switch (var10) {
                                                            case 832546919:
                                                            default:
                                                               break label188;
                                                            case 832546920:
                                                               break label215;
                                                         }
                                                      }

                                                      var10 = (
                                                            Math.max(
                                                                  1519130213 ^ 262381302,
                                                                  2008271826
                                                               )
                                                               ^ -1963102579
                                                         )
                                                         - -1772189155;
                                                      break label167;
                                                   }

                                                   var10 = Math.max(
                                                         Math.max(-913311302, 783943783),
                                                         -1867320390
                                                      )
                                                      - -943067866;
                                                }

                                                label172:
                                                while (true) {
                                                   switch (var10) {
                                                      case 1727011649:
                                                         try {
                                                            var56 = var5;
                                                         } catch (NumberFormatException var12) {
                                                            var10 = 30508617;
                                                            var10 = eE.bJ(var10, -180598418);
                                                            switch (var10) {
                                                               case 832546919:
                                                               default:
                                                                  break label188;
                                                               case 832546920:
                                                                  break label215;
                                                            }
                                                         }

                                                         var10 = Math.max(
                                                               Math.max(2040208214, -2061996032)
                                                                  * (-1551060709),
                                                               1431100554
                                                            )
                                                            + (714366901);
                                                         break label172;
                                                      case 1727011650:
                                                      default:
                                                         try {
                                                            var56 = Long.parseLong(var4[5]);
                                                         } catch (NumberFormatException var13) {
                                                            var10 = 30508617;
                                                            var10 = eE.bJ(var10, -180598418);
                                                            switch (var10) {
                                                               case 832546919:
                                                               default:
                                                                  break label188;
                                                               case 832546920:
                                                                  break label215;
                                                            }
                                                         }

                                                         var10 = Math.max(
                                                               Math.max(2040208214, -2061996032)
                                                                  * -1551060709,
                                                               1431100554
                                                            )
                                                            + 714366901;
                                                         break label172;
                                                      case 1727011651:
                                                         af.a();
                                                         var10 = -165904620
                                                            + 76217851
                                                            - (-1638140360);
                                                   }
                                                }

                                                label153:
                                                switch (var10) {
                                                   case 2145467455:
                                                   default:
                                                      try {
                                                         long var8 = var56;
                                                         var18.put(
                                                            new BlockPos(
                                                               Integer.parseInt(var4[0]),
                                                               Integer.parseInt(var4[1]),
                                                               Integer.parseInt(var4[2])
                                                            ),
                                                            new iM(var5, var7, var8)
                                                         );
                                                      } catch (NumberFormatException var11) {
                                                         var10 = 30508617;
                                                         var10 = eE.bJ(var10, -180598418);
                                                         switch (var10) {
                                                            case 832546919:
                                                            default:
                                                               break label188;
                                                            case 832546920:
                                                               break label153;
                                                         }
                                                      }

                                                      var10 = -62873767;
                                                      var10 = eE.bG(var10, -984598732);
                                                      switch (var10) {
                                                         case -392438646:
                                                         default:
                                                            var10 = -2083514492;
                                                            var10 = eE.bH(var10, 1458457232);
                                                            continue;
                                                         case -392438645:
                                                            return ReportOnce.counts();
                                                      }
                                                   case 2145467456:
                                                      throw null;
                                                }
                                             }

                                             aX.d(Float.intBitsToFloat(-1082130432));
                                             return ReportOnce.counts();
                                          }

                                          var10 = -2083514492;
                                          var10 = eE.bI(var10, -249132809);
                                          break;
                                       case 442770007:
                                          var10 = -262419750;
                                          var10 = eE.bD(var10, -2126925337);
                                          continue label193;
                                       case 442770008:
                                          hF.c();
                                          return ReportOnce.counts();
                                       case 442770009:
                                          var10 = -262419750 ^ -1247489795 ^ -2045225705;
                                          continue label193;
                                       case 442770010:
                                       default:
                                          if (var4.length > (6)) {
                                             var10 = -795998094;
                                             var10 = eE.bC(var10, -2046462027);
                                          } else {
                                             var10 = Math.max(-168215939, -809442293)
                                                   / 8
                                                + 463796998;
                                          }
                                    }
                                 }
                              }
                           case -1008251086:
                              mK.a();
                           case -1008251089:
                              return var18;
                        }
                     }
                  case -781536912:
                     pG.H(
                        Double.longBitsToDouble(Long.parseUnsignedLong("8g7rq2215th20", 32) ^ -4026365330520619968L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5c8ftnmg42u7c", 32) ^ 6206520752372545772L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6j8cs0i8aj7hr", 32) ^ 2999850370226298427L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("f5ui9e04t1d3s", 32) ^ -5550042845230877572L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("egcjdmrlu07e3", 32) ^ 2893120443040931267L)
                     );
                     U.a();
                     return null;
               }
            case -1214404209:
               AttachmentScope.closed();
               kz.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dmss2c9nanmfl", 32) ^ 7247279584644422133L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6a0euu0u7a4gl", 32) ^ 2666657577767866901L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("36id3go9bve3g", 32) ^ 916943795382106224L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dilphi92rpvo0", 32) ^ 7401439016911699712L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7ndn8pm4uma1d", 32) ^ 4298378863851546669L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5pstkvl177ftv", 32) ^ 7134745234519605183L)
               );
            case -1214404211:
            default:
               if (var0 != null) {
                  var10 = (-1085182826 / (9) - 485739716)
                        * -499185423
                     + -1471393092;
               } else {
                  var10 = 378269991 ^ -849748336 ^ -570244764 ^ -1303558307;
               }
               break;
            case -1214404208:
               Map var1 = u(var0);
               if (var1 != null) {
                  var10 = 145874041;
                  var10 = eE.bz(var10, -101154459);
                  switch (var10) {
                     case 893500799:
                     default:
                        return var1;
                     case 893500800:
                        cR.o(2, 100, (boolean)(0));
                        ql.a();
                        return null;
                  }
               }

               var10 = 378269991;
               var10 = eE.by(var10, 946889757);
         }
      }
   }

   private static Map<BlockPos, iM> u(List<String> var0) {
      int var20 = Math.max(153893573 - (181261961), -273784286) - (-1548932734)
         ^ 331136285;

      while (true) {
         switch (var20) {
            case 1225623462:
               kN.r(4);
               var20 = -437845101;
               var20 = eE.t(var20, 1170484885);
               break;
            case 1225623463:
            default:
               int var1 = var0.size();
               long var2 = Long.parseUnsignedLong("1pcvh239u5qps", 32) ^ 2068261708469824316L;
               int var4 = 0;
               var20 = -956658692;
               var20 = eE.v(var20, -15367262);

               while (true) {
                  label144: {
                     label143:
                     while (true) {
                        switch (var20) {
                           case 361222110:
                              var4 = (int)var2;
                              int[] var22 = new int[var4];
                              int[] var23 = new int[var1];
                              int[] var24 = new int[var1];
                              int var25 = 0;
                              int var9 = 0;
                              var20 = 931420340 / (2) - (1929126438);

                              label140:
                              while (true) {
                                 switch (var20) {
                                    case -1463416269:
                                       String var27 = (String)var0.get(var9);
                                       int var28 = var27.length();
                                       var23[var9] = var25;
                                       var24[var9] = var28;
                                       int var29 = 0;
                                       var20 = 1574080292;
                                       var20 = eE.F(var20, -1912016412);

                                       while (true) {
                                          switch (var20) {
                                             case -728924965:
                                                var22[var25++] = var27.charAt(var29);
                                                var29++;
                                                var20 = 1574080292;
                                                var20 = eE.I(var20, 739012638);
                                                break;
                                             case -728924964:
                                                var9++;
                                                var20 = 931420340 / 2 - 1929126438;
                                                continue label140;
                                             case -728924963:
                                             default:
                                                if (var29 < var28) {
                                                   var20 = -1691862767;
                                                   var20 = eE.H(var20, 1835546108);
                                                } else {
                                                   var20 = 1028012732;
                                                   var20 = eE.G(var20, 400621339);
                                                }
                                                break;
                                             case -728924962:
                                                break label143;
                                          }
                                       }
                                    case -1463416268:
                                    default:
                                       if (var9 < var1) {
                                          var20 = 383570483;
                                          var20 = eE.E(var20, 1021430272);
                                       } else {
                                          var20 = Math.max(
                                                -1420594052 - -653764829
                                                   ^ 1874636471,
                                                -1685743230
                                             )
                                             ^ 355580376;
                                       }
                                       break;
                                    case -1463416267:
                                       ma.a();
                                       var20 = 1985169048;
                                       var20 = eE.u(var20, 1132621226);
                                       break;
                                    case -1463416266:
                                       long[] var26 = fI.v(var22, var23, var24);
                                       if (var26 == null) {
                                          var20 = -118281515;
                                          var20 = eE.K(var20, 1396528196);
                                       } else {
                                          var20 = 1937184261;
                                          var20 = eE.J(var20, -1410172642);
                                       }

                                       while (true) {
                                          switch (var20) {
                                             case -1695054960:
                                                HashMap var10 = new HashMap();
                                                int var11 = 0;
                                                var20 = (-875842663)
                                                      + (261998759)
                                                      - (356144325)
                                                      + (1619795964)
                                                   ^ 1460282119;

                                                while (true) {
                                                   switch (var20) {
                                                      case 1907450991:
                                                         int var12 = fI.e(var26[var11]);
                                                         int var13 = fI.f(var26[var11]);
                                                         int var14 = fI.g(var26[var11 + 1]);
                                                         int var15 = fI.h(var26[var11 + (1)]);
                                                         long var16 = var26[var11 + (2)];
                                                         long var18 = var26[var11 + 3];
                                                         var10.put(new BlockPos(var12, var13, var14), new iM(var16, var15, var18));
                                                         var11 += 4;
                                                         var20 = (-875842663)
                                                               + (261998759)
                                                               - 356144325
                                                               + 1619795964
                                                            ^ 1460282119;
                                                         break;
                                                      case 1907450992:
                                                      default:
                                                         if (var11 < var26.length) {
                                                            var20 = -164717755 + 349522434 ^ 2058518824;
                                                         } else {
                                                            var20 = Math.max(
                                                                  Math.max(2004585458, 1390850896),
                                                                  369090631
                                                               )
                                                               - (455252021)
                                                               - (-1716023912)
                                                               - 1357906356;
                                                         }
                                                         break;
                                                      case 1907450993:
                                                         return var10;
                                                      case 1907450994:
                                                         dq.m(1, 1, 10);
                                                         return var10;
                                                   }
                                                }
                                             case -1695054959:
                                                com.nnpg.aliceclient.access.b.c.g(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("4gtvbtn0hg4k9", 32) ^ 5221901699338736265L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("8hnn23cmm5qii", 32) ^ -3964607915592848814L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("6sgvtni520qqp", 32) ^ -3336043912738346151L)
                                                );
                                                var20 = (
                                                      Math.max((-246480528) + 909054705, -907959054)
                                                         ^ 1283073738
                                                         ^ -1032417276
                                                   )
                                                   + 555283580;
                                                break;
                                             case -1695054958:
                                             default:
                                                return null;
                                          }
                                       }
                                 }
                              }
                           case 361222111:
                           default:
                              if (var4 < var1) {
                                 var20 = -206892670;
                                 var20 = eE.x(var20, 351919672);
                              } else {
                                 var20 = 1774138907;
                                 var20 = eE.w(var20, -778776697);
                              }
                              break;
                           case 361222112:
                              break label143;
                           case 361222113:
                              String var5 = (String)var0.get(var4);
                              if (var5 == null) {
                                 var20 = 115919082;
                                 var20 = eE.y(var20, -364787416);
                              } else {
                                 var20 = 440947966 - -533443237;
                              }

                              switch (var20) {
                                 case 974391203:
                                    int var6 = var5.length();
                                    var2 += var6;
                                    if (var2 > (Long.parseUnsignedLong("bnl06fudhs2f", 32) ^ 422951560164208719L)) {
                                       var20 = 816599334;
                                       var20 = eE.z(var20, 195361532);
                                    } else {
                                       var20 = 1492657379 / 7 + (-971579709);
                                    }

                                    switch (var20) {
                                       case -758342942:
                                       default:
                                          return null;
                                       case -758342941:
                                          int var7 = 0;
                                          var20 = Math.max(-1805687621 / (8), -1336701480)
                                             - 2083503876;

                                          label128:
                                          while (true) {
                                             char var8;
                                             switch (var20) {
                                                case 1985752467:
                                                   ey.h(2, 1);
                                                   break label144;
                                                case 1985752468:
                                                default:
                                                   if (var7 < var6) {
                                                      var20 = Math.max(106340697, 1467772355)
                                                         + (517980115);
                                                   } else {
                                                      var20 = -99074784 + -506430197 + -1703709846;
                                                   }
                                                   continue;
                                                case 1985752469:
                                                   break label144;
                                                case 1985752470:
                                                   var8 = var5.charAt(var7);
                                                   if (var8 > (127)) {
                                                      var20 = -876793415;
                                                      var20 = eE.B(var20, 369585950);
                                                   } else {
                                                      var20 = 1530189900;
                                                      var20 = eE.A(var20, -744005702);
                                                   }
                                             }

                                             while (true) {
                                                switch (var20) {
                                                   case 1902726032:
                                                      break label143;
                                                   case 1902726033:
                                                      return null;
                                                   case 1902726034:
                                                   default:
                                                      if (Character.isDigit(var8)) {
                                                         var20 = -787684359;
                                                         var20 = eE.C(var20, -1061235516);
                                                      } else {
                                                         var20 = 1530189900 * (-1095914139)
                                                               - 990021428
                                                            ^ 2067226971;
                                                      }
                                                      break;
                                                   case 1902726035:
                                                      var7++;
                                                      var20 = Math.max(
                                                            -1805687621 / 8, -1336701480
                                                         )
                                                         - 2083503876;
                                                      continue label128;
                                                }
                                             }
                                          }
                                       case -758342940:
                                          break label143;
                                    }
                                 case 974391204:
                                    throw null;
                                 case 974391205:
                                 default:
                                    return null;
                              }
                        }
                     }

                     ua.c(Long.parseUnsignedLong("d0qg8fe4urfbt", 32) ^ -3428918839601152643L, Long.parseUnsignedLong("ct56rqr9lng7d", 32) ^ -3560979689627729683L);
                     return null;
                  }

                  var4++;
                  var20 = -956658692;
                  var20 = eE.D(var20, 1478910434);
               }
         }
      }
   }

}
