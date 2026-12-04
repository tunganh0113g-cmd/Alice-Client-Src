package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.bridge.builtin.BlockSelectionBridge;
import com.nnpg.aliceclient.bridge.builtin.FarmBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import java.util.Arrays;
import java.util.Comparator;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public final class hP {
   public static final double a = 0.05;
   public static final float b = 0.5F;
   public static final int c = 3;
private hP() {
   }

   public static Vec3d a(float var0, float var1) {
      float var2 = var1 * Float.intBitsToFloat(1016003125);
      float var3 = -var0 * Float.intBitsToFloat(1016003125);
      float var4 = MathHelper.cos(var3);
      float var5 = MathHelper.sin(var3);
      float var6 = MathHelper.cos(var2);
      float var7 = MathHelper.sin(var2);
      return new Vec3d(var5 * var6, -var7, var4 * var6);
   }

   public static boolean b(Vec3d var0, float var1, float var2, Box var3, double var4) {
      int var7 = -1763819997 - (1253789778) - (-1130015574);

      while (true) {
         switch (var7) {
            case -1887594202:
               Vec3d var6 = var0.add(a(var1, var2).multiply(var4));
               return var3.raycast(var0, var6).isPresent();
            case -1887594201:
            default:
               break;
            case -1887594200:
               sZ.J(
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1059061760)
               );
               vE.a();
               break;
            case -1887594199:
               return (boolean)(1);
         }

         if (var3.contains(var0)) {
            var7 = (Math.max(-1954178317, 769245680) / 16 ^ 1264416955)
                  * 1237689579
               - (847337827);
         } else {
            var7 = -2117642422;
            var7 = lv.aq(var7, -1819728345);
         }
      }
   }

   public static boolean c(Vec3d var0, float var1, float var2, double var3, Box... var5) {
      int var10 = 2040829717;
      var10 = lv.ap(var10, 670088070);
      switch (var10) {
         case 1390417927:
         default:
            Box[] var6 = var5;
            int var7 = var6.length;
            int var8 = 0;
            var10 = (
                  Math.max(
                        Math.max(120647817, 206901222) * 1710587187,
                        1092738086
                     )
                     ^ -1437332421
               )
               - -464859268;

            label33:
            while (true) {
               switch (var10) {
                  case 120258718:
                     return (boolean)((int)-993844370L ^ true);
                  case 120258719:
                     fV.d(
                        (boolean)(0),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3aandjv7h6c9d", 32) ^ 3831135703661752621L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("gseo2qfvu7ik", 32) ^ 608505016356904532L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("bgahuapp3c55r", 32) ^ -5176256280704707397L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("bt4n0tsnvb0qs", 32) ^ -102772523569675428L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("dinerfd7vil39", 32) ^ 7398811085508793449L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ctohn1827nje0", 32) ^ -1080240444451074624L),
                        2,
                        2,
                        0
                     );
                     var10 = -942449597;
                     var10 = lv.aj(var10, -836630889);
                     continue;
                  case 120258720:
                     Box var9 = var6[var8];
                     if (!b(var0, var1, var2, var9, var3)) {
                        var10 = Math.max(
                              Math.max(-265461365, 88459426) + (112447240),
                              -344991650
                           )
                           + (790760093)
                           + (-684408562);
                     } else {
                        var10 = 1347263329;
                        var10 = lv.an(var10, 319512181);
                     }
                     break;
                  case 120258721:
                  default:
                     if (var8 < var7) {
                        var10 = -149304499;
                        var10 = lv.am(var10, 1473188872);
                     } else {
                        var10 = -1441791471;
                        var10 = lv.al(var10, 357742419);
                     }
                     continue;
               }

               while (true) {
                  switch (var10) {
                     case 307258197:
                     default:
                        return (boolean)(0);
                     case 307258198:
                        vR.h(Double.longBitsToDouble(Long.parseUnsignedLong("aroso2194cpj0", 32) ^ -1312913570487966112L), 2);
                        var10 = 355181812;
                        var10 = lv.ak(var10, 1062983337);
                        break;
                     case 307258199:
                        var8++;
                        var10 = 120647817;
                        var10 = lv.ao(var10, -929022318);
                        continue label33;
                  }
               }
            }
         case 1390417928:
            FreecamBridge.y(Float.intBitsToFloat(1056964608));
            return fH.s(
               31,
               1,
               1,
               2,
               0,
               1,
               Double.longBitsToDouble(Long.parseUnsignedLong("1lkp49q8ijo69", 32) ^ 6544614603360952521L)
            );
      }
   }

   public static float d(Vec3d var0, float var1, Box var2, double var3) {
      float var10003 = Float.intBitsToFloat(0);
      float var10004 = Float.intBitsToFloat(1119092736);
      Box[] var10005 = new Box[1];
      var10005[0] = var2;
      return e(var0, var1, var3, var10003, var10004, var10005);
   }

   public static float e(Vec3d var0, float var1, double var2, float var4, float var5, Box... var6) {
      int var14 = 1466532832;
      var14 = lv.aN(var14, -104384368);

      while (true) {
         switch (var14) {
            case -7878290:
               pq.a();
               var14 = ((1334686626) + 580528238 + -1375474334 + 1331528083)
                     / 13
                  - (666907204);
               break;
            case -7878289:
            default:
               Box[] var7 = var6;
               int var8 = var7.length;
               int var9 = 0;
               var14 = ((582572095) * (-560004183) - -1627671271)
                     / 16
                     * -1734121753
                  + (-310286788);

               label110:
               while (true) {
                  switch (var14) {
                     case -1080292510:
                        int var15 = Math.round((var5 - var4) / Float.intBitsToFloat(1056964608)) + 1;
                        var8 = -1;
                        var9 = 0;
                        int var18 = -1;
                        int var11 = 0;
                        var14 = -1322920733;
                        var14 = lv.ay(var14, 868715422);

                        label102:
                        while (true) {
                           int var10000;
                           switch (var14) {
                              case 1654071979:
                                 return Float.intBitsToFloat(2143289344);
                              case 1654071980:
                              default:
                                 if (var11 <= var15) {
                                    var14 = 1614632924 + (39439059);
                                 } else {
                                    var14 = 1401125558;
                                    var14 = lv.az(var14, 620055181);
                                 }
                                 continue;
                              case 1654071981:
                                 return var4
                                    + (var8 + (var9 - 1) * Float.intBitsToFloat(1056964608))
                                       * Float.intBitsToFloat(1056964608);
                              case 1654071982:
                                 var10000 = 0;
                                 var14 = 789960657;
                                 var14 = lv.aD(var14, 604705833);
                                 break;
                              case 1654071983:
                                 if (var11 < var15) {
                                    var14 = -2129604084;
                                    var14 = lv.aB(var14, -1189373491);
                                 } else {
                                    var14 = 880211783;
                                    var14 = lv.aA(var14, -790932091);
                                 }
                                 continue;
                              case 1654071984:
                                 if (c(var0, var1, var4 + var11 * Float.intBitsToFloat(1056964608), var2, var6)) {
                                    var14 = -636527250;
                                    var14 = lv.aC(var14, 1181692954);
                                 } else {
                                    var14 = 880211783 ^ 1386161977 ^ 75428560;
                                 }
                                 continue;
                              case 1654071985:
                                 ga.a();
                                 var14 = (432331762) / 5
                                    - -13423670
                                    - -432952136;
                                 continue;
                              case 1654071986:
                                 var10000 = 1;
                                 var14 = (789960657) + -1364141253 - (633527947);
                                 break;
                              case 1654071987:
                                 if (var9 < (3)) {
                                    var14 = 1677667801;
                                    var14 = lv.aM(var14, -295370060);
                                 } else {
                                    var14 = 418839666;
                                    var14 = lv.aL(var14, -917659960);
                                 }
                                 continue;
                           }

                           switch (var14) {
                              case -1207708544:
                                 px.values();
                                 uw.p(
                                    Float.intBitsToFloat(1056964608),
                                    Float.intBitsToFloat(-1082130432),
                                    Float.intBitsToFloat(-1082130432),
                                    Float.intBitsToFloat(1073741824),
                                    Float.intBitsToFloat(1094713344),
                                    -1,
                                    (boolean)(1)
                                 );
                              case -1207708543:
                              default:
                                 int var12 = var10000;
                                 if (var12 != 0) {
                                    var14 = -1994989414;
                                    var14 = lv.aF(var14, -830693634);
                                 } else {
                                    var14 = -141481170;
                                    var14 = lv.aE(var14, -1084988409);
                                 }
                           }

                           label100:
                           while (true) {
                              int var13;
                              switch (var14) {
                                 case -1043717276:
                                    var11++;
                                    var14 = -1322920733 + (-322921147) ^ -9351036;
                                    continue label102;
                                 case -1043717274:
                                    var13 = var11 - var18;
                                    if (var13 > var9) {
                                       var14 = (1207796407 - -1737961504 ^ -1536933049)
                                          - (-2127260099)
                                          + 1873832315
                                          - (472208511);
                                    } else {
                                       var14 = Math.max(-528609541, -1920405968) + (-37133994);
                                    }
                                    break;
                                 case -1043717273:
                                    var18 = var11;
                                    var14 = 1889201471;
                                    var14 = lv.aH(var14, 2039925205);
                                    continue;
                                 case -1043717272:
                                    if (var18 >= 0) {
                                       var14 = -209319060;
                                       var14 = lv.aI(var14, -400716551);
                                    } else {
                                       var14 = (1889201471)
                                          - 1411913356
                                          - (1822334010)
                                          - (-301328619);
                                    }
                                    continue;
                                 case -1043717271:
                                    pk.h(2);
                                 case -1043717275:
                                 default:
                                    if (var18 < 0) {
                                       var14 = 1892972896;
                                       var14 = lv.aG(var14, -669333159);
                                    } else {
                                       var14 = 1889201471
                                          - 1411913356
                                          - 1822334010
                                          - (-301328619);
                                    }
                                    continue;
                              }

                              while (true) {
                                 switch (var14) {
                                    case -565743537:
                                    default:
                                       var9 = var13;
                                       var8 = var18;
                                       var14 = -528609541;
                                       var14 = lv.aJ(var14, -372416266);
                                       break;
                                    case -565743536:
                                       throw null;
                                    case -565743535:
                                       var18 = -1;
                                       var14 = 1889201471;
                                       var14 = lv.aK(var14, 1038165482);
                                       continue label100;
                                 }
                              }
                           }
                        }
                     case -1080292509:
                        gT.i(
                           6,
                           1,
                           -1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("10dp2i0iaf1sp", 32) ^ 5780126649238914969L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ieq8grqa451c", 32) ^ 5269009833513849900L)
                        );
                        return wk.i(16);
                     case -1080292508:
                     default:
                        if (var9 < var8) {
                           var14 = 976468724;
                           var14 = lv.av(var14, -1010225398);
                        } else {
                           var14 = (-1355016447 - (1868197193) + -1217841676)
                                 / 16
                                 * (-1738837173)
                              - (1643359783);
                        }
                        continue;
                     case -1080292507:
                        Box var10 = var7[var9];
                        if (!f(var0, var1, var10)) {
                           var14 = -395015401;
                           var14 = lv.aw(var14, -924063721);
                        } else {
                           var14 = (
                                    -331715762 / (3)
                                       + -558664028
                                 )
                                 / (10)
                              + -637805077;
                        }
                  }

                  while (true) {
                     switch (var14) {
                        case -704728673:
                           rd.c();
                           var14 = (1820158332 / 12 - (-1616435988))
                                 / (3)
                              + 136765155;
                           break;
                        case -704728672:
                        default:
                           return Float.intBitsToFloat(2143289344);
                        case -704728671:
                           var9++;
                           var14 = 582572095;
                           var14 = lv.ax(var14, -436594273);
                           continue label110;
                     }
                  }
               }
         }
      }
   }

   public static boolean f(Vec3d var0, float var1, Box var2) {
      int var20 = Math.max((-1027974523) + 524969706, 1607828057)
         ^ 1199625960;

      while (true) {
         switch (var20) {
            case 408245425:
            default:
               if (var0.x >= var2.minX) {
                  var20 = -755831825 + 742587106 - -421490146;
               } else {
                  var20 = Math.max(Math.max(-487485277 ^ 459969194, 983714031), -1186515995)
                     + -575468600;
               }
               break;
            case 408245426:
               if (var0.z >= var2.minZ) {
                  var20 = (432663163) / (2) / (4) - -354162534;
               } else {
                  var20 = -487485277;
                  var20 = lv.g(var20, -1501962534);
               }
               break;
            case 408245427:
               if (var0.x <= var2.maxX) {
                  var20 = -1659824826
                     - 1193956932
                     - 1757919975
                     - -226645960
                     - (-498333903);
               } else {
                  var20 = Math.max(Math.max(-487485277 ^ 459969194, 983714031), -1186515995)
                     + -575468600;
               }
               break;
            case 408245428:
               eJ.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ep8djpeq8v7bg", 32) ^ -3224098170731520656L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("hlbepp87uute", 32) ^ 636536754735643566L)
               );
            case 408245430:
               return (boolean)((int)-347987084L ^ true);
            case 408245429:
               if (var0.z <= var2.maxZ) {
                  var20 = (
                        Math.max(238040318 ^ 247823706 ^ -946596768, -463145819)
                           ^ -1700826917
                     )
                     - 1722167240;
               } else {
                  var20 = -487485277;
                  var20 = lv.h(var20, 1424233504);
               }
               break;
            case 408245431:
               double var3 = -MathHelper.sin(var1 * Float.intBitsToFloat(1016003125));
               double var5 = MathHelper.cos(var1 * (float) (Math.PI / 180.0));
               double var7 = 0.0;
               double var9 = Double.longBitsToDouble(Long.parseUnsignedLong("4mfro8enside3", 32) ^ 3805690927997438524L);
               double[] var10000 = new double[2];
               var10000[0] = var0.x;
               var10000[1] = var0.z;
               double[] var11 = var10000;
               var10000 = new double[2];
               var10000[0] = var3;
               var10000[1] = var5;
               double[] var12 = var10000;
               var10000 = new double[2];
               var10000[0] = var2.minX;
               var10000[1] = var2.minZ;
               double[] var13 = var10000;
               var10000 = new double[2];
               var10000[0] = var2.maxX;
               var10000[1] = var2.maxZ;
               double[] var14 = var10000;
               int var15 = 0;
               var20 = 1873614899;
               var20 = lv.i(var20, 320672835);

               while (true) {
                  switch (var20) {
                     case 1548201603:
                        return (boolean)((int)-1448890220L ^ true);
                     case 1548201604:
                     default:
                        if (var15 < 2) {
                           var20 = Math.max(
                                 1878995528 * 97818629,
                                 -1771696076
                              )
                              - (188313957)
                              + -1509268348;
                        } else {
                           var20 = -1874555572;
                           var20 = lv.j(var20, 2063748713);
                        }
                        break;
                     case 1548201605:
                        if (var11[var15] > var14[var15]) {
                           var20 = -1946198791;
                           var20 = lv.n(var20, -173247241);
                        } else {
                           var20 = -995547673;
                           var20 = lv.m(var20, 1758443927);
                        }
                        break;
                     case 1548201606:
                        return (boolean)((int)-1992297589L ^ true);
                     case 1548201607:
                        if (Math.abs(var12[var15]) < Double.longBitsToDouble(Long.parseUnsignedLong("6c2u5g6o0797", 32) ^ 4404925227204004786L)) {
                           var20 = -1753192210
                                 + 1341296081
                                 + (1239581521)
                              ^ 1829950617;
                        } else {
                           var20 = -339733307 / 8 - -1590668274;
                        }
                        break;
                     case 1548201608:
                        var15++;
                        var20 = (
                              Math.max(
                                    Math.max(Math.max(1873614899, -243149294), -53845533),
                                    147217632
                                 )
                                 ^ -1316421535
                           )
                           + (2116261426);
                        break;
                     case 1548201609:
                        if (!(var11[var15] < var13[var15])) {
                           var20 = 504375172;
                           var20 = lv.l(var20, 661374071);
                        } else {
                           var20 = -1946198791;
                           var20 = lv.k(var20, 1691042805);
                        }
                        break;
                     case 1548201610:
                        AutoTotemContract.module();
                        qN.i(
                           Double.longBitsToDouble(Long.parseUnsignedLong("5tmltsm6o2p3h", 32) ^ -7005703376709000079L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3shbrcqfmcura", 32) ^ -9104735390968415382L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("feu0qodd6mjr7", 32) ^ -3996915242953388185L)
                        );
                        return (boolean)((int)-476991208L ^ true);
                     case 1548201611:
                        double var16 = (var13[var15] - var11[var15]) / var12[var15];
                        double var18 = (var14[var15] - var11[var15]) / var12[var15];
                        var7 = Math.max(var7, Math.min(var16, var18));
                        var9 = Math.min(var9, Math.max(var16, var18));
                        if (var7 > var9) {
                           var20 = 548546159;
                           var20 = lv.o(var20, 397090442);
                           switch (var20) {
                              case 1692594916:
                                 fd.f(
                                    (boolean)((int)-1628414315L ^ true),
                                    (boolean)((int)-1069692214L ^ true),
                                    13L,
                                    Long.parseUnsignedLong("9dsvvce5vfu2o", 32) ^ 7569425745664542636L,
                                    Long.parseUnsignedLong("6q6u28g5jffkn", 32) ^ 7862091172007100053L
                                 );
                              case 1692594915:
                              default:
                                 return (boolean)(0);
                           }
                        }

                        var20 = 1451488725 + (166138288) - 908053709
                           ^ 1977704058
                           ^ 65915466;
                  }
               }
         }
      }
   }

   public static float g(Vec3d var0, Vec3d var1) {
      return (float)Math.toDegrees(Math.atan2(var1.z - var0.z, var1.x - var0.x)) - Float.intBitsToFloat(1119092736);
   }

   public static float[] h(float var0, float var1, boolean var2) {
      int var7 = -696718088;
      var7 = lv.ag(var7, 752679722);

      while (true) {
         switch (var7) {
            case 1522866126:
               oX.p(
                  (boolean)((int)1173562069L ^ true),
                  (boolean)((int)-1595590373L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1uldmq3nsafj3", 32) ^ -6870884647991689629L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1kmetsm74uvgi", 32) ^ -6504924208755147246L),
                  7,
                  Double.longBitsToDouble(Long.parseUnsignedLong("bkeifn3o1i10l", 32) ^ -404391885812464619L)
               );
               sZ.B();
               var7 = Math.max((1076533039) + (-1542849751), 54759802)
                  - (-2060579768);
               break;
            case 1522866127:
            default:
               Float[] var3 = new Float[7];
               int var4 = 0;
               int var5 = -3;
               var7 = 697315544;
               var7 = lv.U(var7, 938918690);

               int var10000;
               label63:
               while (true) {
                  switch (var7) {
                     case -1879499616:
                        var10000 = 9;
                        var7 = (1505563542 - -2021149315) / (15) ^ -521102513;
                        break label63;
                     case -1879499614:
                        td.e(
                           Float.intBitsToFloat(1092616192),
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(1092616192),
                           Float.intBitsToFloat(1065353216),
                           Double.longBitsToDouble(Long.parseUnsignedLong("86uihqdv3gku4", 32) ^ -8972769338784721980L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cn3balg685p8b", 32) ^ -8383051944196643573L),
                           Float.intBitsToFloat(-1056964608),
                           Float.intBitsToFloat(1073741824),
                           7,
                           1
                        );
                        oY.j(1, 0, Float.intBitsToFloat(1073741824));
                     case -1879499615:
                        var5++;
                        var7 = 697315544;
                        var7 = lv.Y(var7, 98993798);
                        break;
                     case -1879499613:
                        var10000 = 8;
                        var7 = 1505563542;
                        var7 = lv.Z(var7, -1277883304);
                        break label63;
                     case -1879499612:
                        if (var5 != 0) {
                           var7 = 716546053;
                           var7 = lv.X(var7, -1532307801);
                        } else {
                           var7 = 1073323596;
                           var7 = lv.W(var7, 398054966);
                        }
                        break;
                     case -1879499611:
                     default:
                        if (var5 <= (4)) {
                           var7 = -1820693429
                              + (-1830801392)
                              + (1771995209);
                        } else {
                           var7 = -1977127024;
                           var7 = lv.V(var7, -1415293181);
                        }
                        break;
                     case -1879499610:
                        var3[var4++] = var0 + var5 * Float.intBitsToFloat(1110704128);
                        var7 = Math.max(1073323596, -512055758)
                           - (670133321)
                           + 2012277406;
                        break;
                     case -1879499609:
                        Arrays.sort(var3, Comparator.comparingDouble(var1x -> Math.abs(MathHelper.wrapDegrees(var1x - var1))));
                        if (var2) {
                           var7 = Math.max(
                                    Math.max(-1400535058, -770615102) + -514929023,
                                    1500075720
                                 )
                                 / 8
                              + (-2067009081);
                        } else {
                           var7 = (1882633080 ^ 259117305 ^ -561720073)
                              + (-298490579);
                        }
                  }
               }

               switch (var7) {
                  case 469952240:
                     qN.a();
                     nV.d(
                        (boolean)(1),
                        (boolean)((int)-204451313L ^ true),
                        (boolean)(1),
                        (boolean)(1),
                        (boolean)((int)138031833L ^ true)
                     );
                  case 469952241:
                  default:
                     float[] var8 = new float[var10000];
                     var8[0] = var0;
                     int var6 = 0;
                     var7 = -1196112106;
                     var7 = lv.aa(var7, -835671702);

                     while (true) {
                        switch (var7) {
                           case 1889081607:
                              if (var2) {
                                 var7 = -282402851;
                                 var7 = lv.ae(var7, 860133786);
                              } else {
                                 var7 = ((-187857492) + (-363105558) - (1581871424))
                                       * -390722291
                                    - (-1681644458);
                              }
                              break;
                           case 1889081608:
                              return var8;
                           case 1889081609:
                              ha.b(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("67ej7d9rh57mm", 32) ^ 7186169862384950998L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1mv1i42733q98", 32) ^ -6589837039343900376L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("n3tph8mkmjo1", 32) ^ 5444774477630754561L)
                              );
                           case 1889081610:
                              var8[var6 + 1] = var3[var6];
                              var6++;
                              var7 = -1196112106;
                              var7 = lv.ad(var7, 534326668);
                              break;
                           case 1889081611:
                           default:
                              if (var6 < var3.length) {
                                 var7 = 1767975884;
                                 var7 = lv.ac(var7, -976203877);
                              } else {
                                 var7 = 1340933318;
                                 var7 = lv.ab(var7, 631363790);
                              }
                              break;
                           case 1889081612:
                              var8[8] = var0 + MathHelper.wrapDegrees(var1 - var0);
                              var7 = -187857492;
                              var7 = lv.af(var7, 858407009);
                        }
                     }
               }
         }
      }
   }

   public static float[] i(float var0, float var1) {
      return h(var0, var1, (boolean)(0));
   }

   public static Vec3d j(BlockPos var0, Direction var1) {
      return var0.toCenterPos().add(Vec3d.of(var1.getVector()).multiply(Double.longBitsToDouble(Long.parseUnsignedLong("5qv15ljdcueck", 32) ^ 7108294523823235086L)));
   }

   public static Vec3d k(BlockPos var0, Direction var1) {
      return var0.toCenterPos().add(Vec3d.of(var1.getVector()).multiply(Double.longBitsToDouble(Long.parseUnsignedLong("8ccbfjl5frset", 32) ^ -5057138185201651235L)));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean l(Vec3d var0, BlockPos var1, Direction var2) {
      int var3 = -228710146;
      var3 = lv.T(var3, -1223467561);

      while (true) {
         int var10000;
         switch (var3) {
            case -2063585583:
               var10000 = 0;
               var3 = 216105976 - 6219579 ^ 60136360;
               break;
            case -2063585582:
               throw null;
            case -2063585581:
               if (var0.y <= var1.getY()) {
                  var3 = (-373213624) / (16) - 2040259729;
               } else {
                  var3 = -1926402094;
                  var3 = lv.R(var3, 1735759466);
               }
               continue;
            case -2063585580:
               var10000 = 1;
               var3 = 216105976 - 6219579 ^ 60136360;
               break;
            case -2063585579:
               var10000 = 0;
               var3 = -1009268911;
               var3 = lv.S(var3, -1798788337);
               break;
            case -2063585578:
               if (var0.x >= var1.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("ceqf94a1qtprs", 32) ^ -533138746419255428L)) {
                  var3 = 1408797511 + (-1880993223) - (1591389852);
               } else {
                  var3 = (7197097 + 2032250351 ^ -1130114630) * -743506237
                        + (-858866803)
                     ^ 918107560;
               }
               continue;
            case -2063585577:
               var10000 = 0;
               var3 = -1009268911;
               var3 = lv.Q(var3, 1391577066);
               break;
            case -2063585576:
               var10000 = 0;
               var3 = -1009268911;
               var3 = lv.L(var3, 65305432);
               break;
            case -2063585575:
               var10000 = 1;
               var3 = 216105976 - 6219579 ^ 60136360;
               break;
            case -2063585574:
               if (var0.z >= var1.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("5l33m1hp26alr", 32) ^ 7312849690769435323L)) {
                  var3 = (117126368 - (-64974719) ^ -1722646958)
                        * 375763095
                     ^ -977099954;
               } else {
                  var3 = 1395387660;
                  var3 = lv.K(var3, 910029035);
               }
               continue;
            case -2063585573:
               var10000 = 0;
               var3 = -1009268911;
               var3 = lv.H(var3, 1619647439);
               break;
            case -2063585572:
               if (var0.x <= var1.getX()) {
                  var3 = -804777;
                  var3 = lv.J(var3, 915130875);
               } else {
                  var3 = 1885306280;
                  var3 = lv.I(var3, -1344761323);
               }
               continue;
            case -2063585571:
               var10000 = 1;
               var3 = -1009268911;
               var3 = lv.P(var3, 1351905406);
               break;
            case -2063585570:
               var10000 = 0;
               var3 = -1009268911;
               var3 = lv.N(var3, 1480503937);
               break;
            case -2063585569:
               var10000 = 1;
               var3 = 216105976 - 6219579 ^ 60136360;
               break;
            case -2063585568:
            default:
               switch (<unrepresentable>.a[var2.ordinal()]) {
                  case 1:
                     var3 = -600375116;
                     var3 = lv.D(var3, -275084196);
                     continue;
                  case 2:
                     var3 = -1346292741;
                     var3 = lv.E(var3, -2048146993);
                     continue;
                  case 3:
                     var3 = -750150498;
                     var3 = lv.F(var3, -1085129392);
                     continue;
                  case 4:
                     var3 = -1822284700 + (-1840025160) + (1625112455)
                        ^ 229279646
                        ^ 238583006;
                     continue;
                  case 5:
                     var3 = ((93333771) - (-494822869) - 125594131) * (-1472277463)
                        + (574317722)
                        - (2143477390);
                     continue;
                  case 6:
                     var3 = (
                              (-401627895)
                                 - (1724510131)
                                 - (244789370)
                                 - -24375336
                           )
                           * (2039054573)
                        ^ -997426585;
                     continue;
                  default:
                     var3 = -243851092;
                     var3 = lv.G(var3, -217026133);
                     continue;
               }
            case -2063585567:
               if (var0.y >= var1.getY() + Double.longBitsToDouble(Long.parseUnsignedLong("739u311783ti4", 32) ^ 5645195098376500804L)) {
                  var3 = -93554571;
                  var3 = lv.O(var3, 1882696253);
               } else {
                  var3 = 1242635417 ^ 770001307 ^ -487293995;
               }
               continue;
            case -2063585566:
               throw new MatchException(null, null);
            case -2063585565:
               if (var0.z <= var1.getZ()) {
                  var3 = ((-646777875) / (3) * -943454773 ^ 648182025)
                        / 5
                     ^ -2094319621;
               } else {
                  var3 = 1929514939;
                  var3 = lv.M(var3, 553885594);
               }
               continue;
            case -2063585564:
               var10000 = 1;
               var3 = 216105976 - 6219579 ^ 60136360;
               break;
            case -2063585563:
               var10000 = 1;
               var3 = 216105976 - (6219579) ^ 60136360;
         }

         switch (var3) {
            case 253167381:
            default:
               return (boolean)var10000;
            case 253167382:
               oy.g(Float.intBitsToFloat(-1082130432), 1, 1);
               return (boolean)((int)867426251L ^ true);
         }
      }
   }

   public static boolean m(Vec3d var0, BlockPos var1, double var2) {
      int var12 = Math.max((716150452) - 1574290722, -259434135)
         + -1154411567
         - (-1639874731);

      while (true) {
         switch (var12) {
            case 226029029:
            default:
               double var4 = n(var0.x, var1.getX(), var1.getX() + Double.longBitsToDouble(Long.parseUnsignedLong("aru3tqj9tnl1n", 32) ^ -7923945191317449673L));
               double var6 = n(var0.y, var1.getY(), var1.getY() + Double.longBitsToDouble(Long.parseUnsignedLong("cfmjd3b7hm65k", 32) ^ -564518841370339148L));
               double var8 = n(var0.z, var1.getZ(), var1.getZ() + Double.longBitsToDouble(Long.parseUnsignedLong("ap1sr16jh5aah", 32) ^ -7820611762145547951L));
               double var10 = var2 - Double.longBitsToDouble(Long.parseUnsignedLong("60m08gg1fm6dg", 32) ^ 6913466459337424938L);
               if (var4 * var4 + var6 * var6 + var8 * var8 <= var10 * var10) {
                  var12 = -557496273 / (2) - -337452689;
               } else {
                  var12 = 704543393;
                  var12 = lv.ah(var12, 1827251154);
               }

               int var10000;
               switch (var12) {
                  case 58704552:
                     return (boolean)G.r(
                        2, 2, (boolean)((int)939368401L ^ true), 0
                     );
                  case 58704553:
                  default:
                     var10000 = 1;
                     var12 = Math.max(402203340, 520070339) - (574441980);
                     break;
                  case 58704554:
                     var10000 = 0;
                     var12 = 402203340;
                     var12 = lv.ai(var12, 200004991);
               }

               switch (var12) {
                  case -54371641:
                  default:
                     return (boolean)var10000;
                  case -54371640:
                     throw null;
               }
            case 226029030:
               gC.o(31, 1, 0);
               jV.s(-1, 4, (boolean)((int)1432137019L ^ true));
               var12 = 1473110318 - -372333574;
         }
      }
   }

   private static double n(double var0, double var2, double var4) {
      int var6 = 1580965271;
      var6 = lv.au(var6, 1931724977);

      while (true) {
         switch (var6) {
            case 681544890:
               return var2 - var0;
            case 681544891:
               return var0 - var4;
            case 681544892:
               return Double.longBitsToDouble(Long.parseUnsignedLong("ehurof5qj2kun", 32) ^ -1658599574703352873L);
            case 681544893:
               G.r(100, 255, (boolean)(1), 10);
               eK.a();
               var6 = -1907466714;
               var6 = lv.ar(var6, -1608695406);
               break;
            case 681544894:
            default:
               if (var0 < var2) {
                  var6 = 498815206;
                  var6 = lv.at(var6, -1445044683);
               } else {
                  var6 = -282909333;
                  var6 = lv.as(var6, 1671159004);
               }
               break;
            case 681544895:
               if (var0 > var4) {
                  var6 = -663612875
                     - (-806064930)
                     - -1550949122
                     - (1011856286);
               } else {
                  var6 = (-419481064 + (-1766085496) - 827459288 + -1418262340)
                        / (5)
                     + 708809070;
               }
         }
      }
   }

   public static PlayerInput o(PlayerInput var0, Vec2f var1, float var2, float var3) {
      int var11 = 74099757;
      var11 = lv.C(var11, -1270330671);

      PlayerInput var10000;
      label137:
      while (true) {
         switch (var11) {
            case 960466512:
               var10000 = var0;
               var11 = 1803382208;
               var11 = lv.r(var11, 534144810);
               break label137;
            case 960466513:
               cw.g(
                  2,
                  -1,
                  0,
                  2,
                  -5,
                  Double.longBitsToDouble(Long.parseUnsignedLong("dpok99n5mb1cq", 32) ^ -2530309073410882150L),
                  2
               );
            case 960466515:
            default:
               if (var0 == null) {
                  var11 = ((-82495985) / 8 - 2043498405) / 8
                     - -937120696
                     - (-280072118);
               } else {
                  var11 = -2057913263 + -665929537 - (-1058562828) + (-1916702147)
                     ^ 323011593;
               }
               break;
            case 960466514:
               var10000 = PlayerInput.DEFAULT;
               var11 = 1803382208;
               var11 = lv.q(var11, 977476561);
               break label137;
         }
      }

      PlayerInput var4;
      int var9;
      int var10;
      int var10002;
      label110:
      switch (var11) {
         case 889937859:
         default:
            var4 = var10000;
            if (var1 == null) {
               var11 = -1496449789;
               var11 = lv.s(var11, -1390892678);
            } else {
               var11 = -1572166940 / 16 + -248300265
                  ^ -1206833829
                  ^ -1652307590;
            }

            Vec2f var37;
            switch (var11) {
               case -825949337:
                  var37 = var1;
                  var11 = -1393228482;
                  var11 = lv.u(var11, -430235032);
                  break;
               case -825949336:
               default:
                  var37 = Vec2f.ZERO;
                  var11 = -1393228482;
                  var11 = lv.t(var11, -2120744504);
                  break;
               case -825949335:
                  uL.s(Float.intBitsToFloat(0), Float.intBitsToFloat(1056964608));
                  return null;
            }

            switch (var11) {
               case -502323316:
                  throw null;
               case -502323315:
               default:
                  Vec2f var5 = var37;
                  if (var5.lengthSquared() <= Float.intBitsToFloat(925353388)) {
                     var11 = Math.max(-1283020924 / (16), 894756791)
                        + (1007241496);
                  } else {
                     var11 = 1953244720;
                     var11 = lv.v(var11, -1435624972);
                  }

                  switch (var11) {
                     case 1901998285:
                        float var6 = (var2 - var3) * Float.intBitsToFloat(1016003125);
                        float var7 = MathHelper.cos(var6);
                        float var8 = MathHelper.sin(var6);
                        var9 = MathHelper.clamp(Math.round(var5.x * var7 - var5.y * var8), -1, 1);
                        var10 = MathHelper.clamp(Math.round(var5.y * var7 + var5.x * var8), -1, 1);
                        var10000 = new PlayerInput;
                        if (var10 > 0) {
                           var11 = 1586595245;
                           var11 = lv.x(var11, -1940489114);
                        } else {
                           var11 = -1265053159;
                           var11 = lv.w(var11, 458453206);
                        }

                        switch (var11) {
                           case -1372631614:
                              var10002 = 0;
                              var11 = Math.max(1530408557, 572016024)
                                    * (829612207)
                                    / (6)
                                 ^ 1871951044;
                              break label110;
                           case -1372631613:
                              dP.t(
                                 -1,
                                 256,
                                 0,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2tgjmgf55clcl", 32) ^ 1239183155887756693L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("10977j8mropaj", 32) ^ -5781241372258572973L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("22dc8co7nbm1v", 32) ^ 7004654767372097599L)
                              );
                              return null;
                           case -1372631612:
                           default:
                              var10002 = 1;
                              var11 = Math.max(1530408557, 572016024)
                                    * (829612207)
                                    / (6)
                                 ^ 1871951044;
                              break label110;
                        }
                     case 1901998286:
                        oY.i(2, (boolean)(1));
                        hU.c(10);
                        return null;
                     case 1901998287:
                     default:
                        return new PlayerInput(
                           (boolean)(0),
                           (boolean)(0),
                           (boolean)((int)1619557695L ^ true),
                           (boolean)(0),
                           var4.jump(),
                           var4.sneak(),
                           (boolean)(0)
                        );
                  }
            }
         case 889937860:
            throw null;
      }

      int var10003;
      label132:
      while (true) {
         switch (var11) {
            case 1842441935:
               var10003 = 0;
               var11 = (-1626556938) / (2) + (-1957543802);
               break label132;
            case 1842441936:
               var10003 = 1;
               var11 = -1626556938 / (2) + -1957543802;
               break label132;
            case 1842441937:
            default:
               if (var10 < 0) {
                  var11 = -1763874168;
                  var11 = lv.y(var11, 735019130);
               } else {
                  var11 = (Math.max(1574488883, 759156387) + (-511264718))
                        / 3
                     - (-1488033880);
               }
               break;
            case 1842441938:
               dj.c();
               var11 = 1139308741;
               var11 = lv.p(var11, 999358438);
         }
      }

      int var10004;
      label128:
      while (true) {
         switch (var11) {
            case 1524145023:
               var10004 = 1;
               var11 = 1111707097 + (-1264635221) + -1876854028;
               break label128;
            case 1524145024:
               var10004 = 0;
               var11 = 1111707097 + -1264635221 + -1876854028;
               break label128;
            case 1524145025:
            default:
               if (var9 > 0) {
                  var11 = 2043661898;
                  var11 = lv.z(var11, -2123163961);
               } else {
                  var11 = Math.max((1390260328) / 4, -406292619)
                     + 1176579942;
               }
               break;
            case 1524145026:
               VisualBridge.aspectRatio();
               var11 = Math.max(-694734926, -1470951902) - -1144853051;
         }
      }

      int var10005;
      label124:
      while (true) {
         switch (var11) {
            case -2029782155:
               ej.a();
               nq.h(
                  Long.parseUnsignedLong("c1skohuvoes60", 32) ^ -4543401330902339385L,
                  Long.parseUnsignedLong("2dt1s3lgs8p18", 32) ^ 2806934564650640427L,
                  (boolean)(0),
                  -8,
                  2,
                  16,
                  3,
                  -1,
                  1
               );
               var11 = (
                        Math.max(-277973093, 418677501) * -1082872865
                           + (1596954544)
                     )
                     * (-1246696871)
                  - (159414589);
               break;
            case -2029782154:
               var10005 = 0;
               var11 = Math.max(
                     Math.max(3543510, 1822370783) ^ -572589430, 480747810
                  )
                  - -502635484;
               break label124;
            case -2029782153:
               var10005 = 1;
               var11 = Math.max(Math.max(3543510, 1822370783) ^ -572589430, 480747810)
                  - -502635484;
               break label124;
            case -2029782152:
            default:
               if (var9 < 0) {
                  var11 = -697869843 / (8) ^ 2110722121;
               } else {
                  var11 = 612294732 - (-1847899492) - 195009082;
               }
         }
      }

      boolean var10006;
      boolean var10007;
      switch (var11) {
         case 983383293:
            return null;
         case 983383294:
         default:
            var10006 = var4.jump();
            var10007 = var4.sneak();
            if (var4.sprint()) {
               var11 = 287315427;
               var11 = lv.A(var11, -1629575497);
            } else {
               var11 = (1940526173) * -273484777 - 1474849987;
            }
      }

      while (true) {
         int var10008;
         switch (var11) {
            case 594676629:
               BlockSelectionBridge.cancelsVanillaOutline();
               return null;
            case 594676630:
               var10008 = 1;
               var11 = (
                        Math.max(Math.max(1293207097, -676179860), 1702659416)
                           - 2134664755
                     )
                     / 3
                  - (1768994089);
               break;
            case 594676631:
            default:
               if (var10 > 0) {
                  var11 = (424717545 + -1257427395) / (10)
                     + (677947615);
               } else {
                  var11 = 1940526173;
                  var11 = lv.B(var11, 1818451320);
               }
               continue;
            case 594676632:
               var10008 = 0;
               var11 = (
                        Math.max(Math.max(1293207097, -676179860), 1702659416)
                           - 2134664755
                     )
                     / 3
                  - 1768994089;
         }

         while (true) {
            switch (var11) {
               case -1912995869:
                  iC.k(12, 4, 1);
                  var11 = (Math.max(561078145, 940549290) + (411653334) ^ 1914205056)
                     + 1864272478;
                  break;
               case -1912995868:
               default:
                  var10000./* $VF: Unable to resugar constructor */<init>(
                     (boolean)var10002, (boolean)var10003, (boolean)var10004, (boolean)var10005, var10006, var10007, (boolean)var10008
                  );
                  return var10000;
            }
         }
      }
   }

   public static Vec2f p(PlayerInput var0) {
      int var3 = -416056016;
      var3 = lv.f(var3, -583278100);

      float var10000;
      label67:
      while (true) {
         switch (var3) {
            case -1957879100:
               rb.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5sd3a0s1g5dqn", 32) ^ -2178499741392652457L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("35mho4qh30kak", 32) ^ 8284996203082436948L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("584ntr9ocna03", 32) ^ -1449317015422785533L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9qtkopojj24g0", 32) ^ -7100319751314796032L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8aqledu5q98dp", 32) ^ 4218375795093316025L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fm3i5aca5fr3b", 32) ^ -4251884775065260949L),
                  4
               );
               FarmBridge.keepsBreaking();
               var3 = (677293064) - (-994493950) - -1895354879 ^ 198660610;
               break;
            case -1957879099:
               var10000 = Float.intBitsToFloat(0);
               var3 = 591325857;
               var3 = lv.b(var3, 579530224);
               break label67;
            case -1957879098:
            default:
               if (var0.left()) {
                  var3 = 1960103801 / (9) - (-2119298888);
               } else {
                  var3 = 420876742;
                  var3 = lv.a(var3, -1046587149);
               }
               break;
            case -1957879097:
               var10000 = Float.intBitsToFloat(1065353216);
               var3 = Math.max(
                        ((591325857) + (-204468184)) / (11),
                        -1553382103
                     )
                     - (-1143657862)
                  ^ -906657111;
               break label67;
         }
      }

      float var10001;
      label63:
      while (true) {
         switch (var3) {
            case -1883835043:
               var10001 = Float.intBitsToFloat(1065353216);
               var3 = (
                     ((-449728005) + (1344685329)) * (-1734914389)
                        ^ -619496228
                        ^ -1935927447
                  )
                  + -1529673249;
               break label63;
            case -1883835042:
               VelocityPlusPlusBridge.shouldScaleVelocity();
            case -1883835044:
            default:
               if (var0.right()) {
                  var3 = (-1375015380 - 215770280) * (1182525223)
                     ^ 1722876714
                     ^ 1604254059;
               } else {
                  var3 = 588129027 / 3 * (-990398587) + -1018504998;
               }
               break;
            case -1883835041:
               var10001 = Float.intBitsToFloat(0);
               var3 = -449728005;
               var3 = lv.c(var3, 985005098);
               break label63;
         }
      }

      float var1;
      switch (var3) {
         case -1251503985:
            mD.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("amlf4k6ur3du6", 32) ^ 1487846635239225286L),
               Double.longBitsToDouble(Long.parseUnsignedLong("d1cd7pb3hnoj2", 32) ^ -3408758953577029022L),
               Double.longBitsToDouble(Long.parseUnsignedLong("59jnermp9ugm2", 32) ^ 1499398361912918722L),
               Double.longBitsToDouble(Long.parseUnsignedLong("adq1f0c3rrcp1", 32) ^ -1808143560327974111L)
            );
            jT.a();
            return null;
         case -1251503984:
         default:
            var1 = var10000 - var10001;
            if (var0.forward()) {
               var3 = (-1844653580 / (5) - -772453757) / 6
                  - -866455448;
            } else {
               var3 = 973255118;
               var3 = lv.d(var3, -1215894922);
            }

            switch (var3) {
               case 933709286:
                  uJ.i(
                     Double.longBitsToDouble(Long.parseUnsignedLong("37ha1rhlugded", 32) ^ 3730460281305314765L),
                     (boolean)(1),
                     Double.longBitsToDouble(Long.parseUnsignedLong("8v1rrk78j3vq3", 32) ^ -3468198728099037373L),
                     Float.intBitsToFloat(1056964608),
                     (boolean)(1),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3dtrjll2a65ba", 32) ^ 8572447603741103466L)
                  );
                  as.c(0);
                  return null;
               case 933709287:
                  var10000 = Float.intBitsToFloat(0);
                  var3 = -1330403025;
                  var3 = lv.e(var3, 1280292574);
                  break;
               case 933709288:
               default:
                  var10000 = Float.intBitsToFloat(1065353216);
                  var3 = -679707233 / (15) + -1735775970;
            }
      }

      label58:
      while (true) {
         switch (var3) {
            case -1781089786:
               var10001 = Float.intBitsToFloat(1065353216);
               var3 = Math.max(
                     (Math.max(-2115469168, 215213851) + -1141912037)
                        / (8),
                     920211002
                  )
                  + 249500608;
               break label58;
            case -1781089785:
            default:
               if (var0.backward()) {
                  var3 = (-767802887 + (-1592674836) - 128308691)
                        * (-133268603)
                        / 12
                     ^ -1785086604;
               } else {
                  var3 = (
                        (-2057600520) * 28389885 + -737833366 - 201042060
                           ^ -2106106593
                     )
                     - -741353248;
               }
               break;
            case -1781089784:
               dz.u(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8r420t63r8jr2", 32) ^ -5588895765818486942L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dl26tmvfglg5v", 32) ^ 7311837776826777791L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3sm8f4ksl4ce7", 32) ^ 119643517651923399L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("71f31919afqva", 32) ^ -3504819446748812310L)
               );
               iC.c(0, 0, -1);
            case -1781089783:
               var10001 = Float.intBitsToFloat(0);
               var3 = Math.max(
                     (Math.max(-2115469168, 215213851) + -1141912037)
                        / 8,
                     920211002
                  )
                  + 249500608;
               break label58;
         }
      }

      switch (var3) {
         case 1169711609:
            throw null;
         case 1169711610:
         default:
            float var2 = var10000 - var10001;
            return new Vec2f(var1, var2).normalize();
      }
   }

}
