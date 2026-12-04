package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.utils.DamageUtils;
import java.util.Iterator;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class tu {
   private static final double a = 1.0E-4;
private tu() {
   }

   public static boolean a(ClientPlayerEntity var0, ClientWorld var1, z var2) {
      int var6 = ((-987790956) + (-1837215674) - (1608079465)) / (11)
         ^ 54743984;
      Vec3d var3;

      var6 = switch (var6) {
         default -> {
            var3 = var0.getVelocity();
            if (var0.isOnGround()) {
               yield ((-1563374585) + -1671981598) * -1456747653
                     - (1567742906)
                     - (1225347187)
                  ^ -327816158;
            } else {
               yield -371441038 - (672268633) + (1425870029);
            }
         }
         case -66897005 -> throw null;
      };

      double var10000;
      label23:
      while (true) {
         switch (var6) {
            case 382160356:
            default:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("aqf71bph5l2ap", 32) ^ -7865486641185012332L);
               var6 = 208165433;
               var6 = kV.b(var6, -944316566);
               break label23;
            case 382160357:
               cU.c();
               DamageUtils.Model.values();
               var6 = -1208740372;
               var6 = kV.a(var6, -1489662416);
               break;
            case 382160358:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("4rvt1i7hv872q", 32) ^ 8227972692195941466L);
               var6 = Math.max(
                     208165433 ^ 1709791713 ^ -935835440, -463539406
                  )
                  + 661038636;
               break label23;
         }
      }

      switch (var6) {
         case 197499229:
            jI.f(
               (boolean)((int)968848705L ^ true),
               (boolean)(1),
               (boolean)(0),
               Double.longBitsToDouble(Long.parseUnsignedLong("71t2qkrg1p8lv", 32) ^ 3517410981747401407L),
               -1
            );
            rp.c(
               (boolean)(0),
               (boolean)(1),
               (boolean)(1),
               -1,
               1,
               (boolean)(1),
               (boolean)(0)
            );
            return ma.g(Long.parseUnsignedLong("1umjrsiuj8pcp", 32) ^ 2259254385436812696L, 0);
         case 197499230:
         default:
            double var4 = var10000;
            return b(
               var0,
               var1,
               var3.x * Double.longBitsToDouble(Long.parseUnsignedLong("6h7qfpo00bqcc", 32) ^ 2922642429368985996L) + var2.c() * var4,
               var3.z * Double.longBitsToDouble(Long.parseUnsignedLong("e9b0ui5bt57j7", 32) ^ -6576347746275254681L) + var2.d() * var4
            );
      }
   }

   public static boolean b(ClientPlayerEntity var0, ClientWorld var1, double var2, double var4) {
      int var13 = -1387826426;
      var13 = kV.az(var13, -282304050);

      while (true) {
         switch (var13) {
            case 1952619805:
               Box var6 = var0.getBoundingBox();
               Box var7 = var6.stretch(var2, Double.longBitsToDouble(Long.parseUnsignedLong("dci7fgsh5k90d", 32) ^ -3005889387593849843L), var4)
                  .contract(Double.longBitsToDouble(Long.parseUnsignedLong("ff3u6c984au8b", 32) ^ -3993021058904409562L));
               if (c(var1, var7)) {
                  var13 = -479988116;
                  var13 = kV.ap(var13, 1600358548);
               } else {
                  var13 = Math.max(
                        -1981395622 + -2115972038 - (-1132323778) ^ -76580681,
                        181158088
                     )
                     - 1597887433;
               }

               while (true) {
                  double var10000;
                  switch (var13) {
                     case -1416729345:
                        return (boolean)(0);
                     case -1416729344:
                        throw null;
                     case -1416729343:
                        if (var0.isOnGround()) {
                           var13 = Math.max((193181322) - -393298734, -1595869278)
                                 + (499727017)
                              ^ -349152925;
                        } else {
                           var13 = 1954059200;
                           var13 = kV.aq(var13, 360986532);
                        }
                        continue;
                     case -1416729342:
                        var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("bqo3a7nheif4m", 32) ^ -9042285706644680795L);
                        var13 = -1412393415;
                        var13 = kV.ar(var13, -132525631);
                        break;
                     case -1416729341:
                     default:
                        if (!var1.isSpaceEmpty(var0, var7)) {
                           var13 = Math.max(
                                 (-1981395622) + (-2115972038) - -1132323778 ^ -76580681,
                                 181158088
                              )
                              - (1597887433);
                        } else {
                           var13 = (
                                 Math.max(-1919348343 * (-318217919), 844441174)
                                    ^ 1979572212
                              )
                              - -615167719
                              + 1705784029;
                        }
                        continue;
                     case -1416729340:
                        var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("blmvh603n9o0v", 32) ^ -8853863548392582356L);
                        var13 = -1412393415;
                        var13 = kV.as(var13, 800787051);
                  }

                  switch (var13) {
                     case -1524297007:
                     default:
                        double var8 = var10000;
                        int var10 = 0;
                        var13 = 1853780294;
                        var13 = kV.at(var13, 20278121);

                        label88:
                        while (true) {
                           Box var11;
                           Box var12;
                           switch (var13) {
                              case 151807064:
                                 return (boolean)(1);
                              case 151807065:
                              default:
                                 if (var10 <= (4)) {
                                    var13 = -1379089323;
                                    var13 = kV.au(var13, -2051171964);
                                 } else {
                                    var13 = -416457536
                                          / (15)
                                          * (-1491328043)
                                       - 1887891537;
                                 }
                                 continue;
                              case 151807066:
                                 var11 = var6.offset(
                                    var2 * var10 / Double.longBitsToDouble(Long.parseUnsignedLong("ch3u4s9q817hl", 32) ^ -8601940286358118859L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5okrtaopf49bq", 32) ^ 6652798883731744122L),
                                    var4 * var10 / Double.longBitsToDouble(Long.parseUnsignedLong("beob5nn4heb40", 32) ^ -616599808176083840L)
                                 );
                                 var12 = new Box(
                                    var11.minX,
                                    var11.minY - var8,
                                    var11.minZ,
                                    var11.maxX,
                                    var11.minY + Double.longBitsToDouble(Long.parseUnsignedLong("6md40igu7lsr", 32) ^ 4342475983513687222L),
                                    var11.maxZ
                                 );
                                 if (c(var1, var12)) {
                                    var13 = -1108033238;
                                    var13 = kV.aw(var13, 1220966220);
                                 } else {
                                    var13 = 1000951875;
                                    var13 = kV.av(var13, -1982451303);
                                 }
                                 break;
                              case 151807067:
                                 throw null;
                           }

                           while (true) {
                              switch (var13) {
                                 case 1243422370:
                                 default:
                                    if (!d(var0, var1, var12, var11)) {
                                       var13 = 1000951875;
                                       var13 = kV.ay(var13, -2141471377);
                                    } else {
                                       var13 = 1563895874;
                                       var13 = kV.ax(var13, 1922883292);
                                    }
                                    break;
                                 case 1243422371:
                                    var10++;
                                    var13 = (1853780294)
                                       - (1688851881)
                                       - 55820984
                                       + 482056271
                                       + -439356635;
                                    continue label88;
                                 case 1243422372:
                                    throw null;
                                 case 1243422373:
                                    return (boolean)(0);
                              }
                           }
                        }
                     case -1524297006:
                        throw null;
                  }
               }
            case 1952619806:
               return (boolean)(0);
            case 1952619807:
               vE.n(10, -4, -1);
               var13 = -901047421 + (418980842) ^ 1223576186;
               break;
            case 1952619808:
               if (Math.hypot(var2, var4) > Double.longBitsToDouble(Long.parseUnsignedLong("caj60np7sqt1b", 32) ^ -8843731844633627605L)) {
                  var13 = -1674953748;
                  var13 = kV.ao(var13, 1453302231);
               } else {
                  var13 = 504962999;
                  var13 = kV.an(var13, 380663678);
               }
               break;
            case 1952619809:
            default:
               if (var0 != null) {
                  var13 = (-668638585 - 1671206285) * (-945554947) - -1621286928;
               } else {
                  var13 = (-1674953748 ^ -182167868 ^ 1293874403)
                     + (1347552083);
               }
               break;
            case 1952619810:
               if (var1 != null) {
                  var13 = (993549223) / (11) + 1862297156;
               } else {
                  var13 = -1674953748;
                  var13 = kV.al(var13, 1419905604);
               }
               break;
            case 1952619811:
               if (Double.isFinite(var4)) {
                  var13 = ((-1893520504) + (260590975) ^ 790981621 ^ -706466929)
                     - (-267936675);
               } else {
                  var13 = (-1674953748 ^ -182167868 ^ 1293874403) + (1347552083);
               }
               break;
            case 1952619812:
               if (Double.isFinite(var2)) {
                  var13 = -207407295;
                  var13 = kV.am(var13, -27486902);
               } else {
                  var13 = (-1674953748 ^ -182167868 ^ 1293874403)
                     + 1347552083;
               }
         }
      }
   }

   private static boolean c(ClientWorld var0, Box var1) {
      int var5 = (236939596) * 85344663 ^ 872996205;
      switch (var5) {
         case -490489160:
            rb.m(
               1,
               8,
               100,
               Float.intBitsToFloat(1073741824),
               -1
            );
            dP.v(
               2,
               16,
               1000,
               Double.longBitsToDouble(Long.parseUnsignedLong("dnj0r4teugn85", 32) ^ -7235847370407650043L)
            );
            return (boolean)((int)-1776797270L ^ true);
         case -490489159:
         default:
            Iterator var2 = BlockPos.iterate(BlockPos.ofFloored(var1.minX, var1.minY, var1.minZ), BlockPos.ofFloored(var1.maxX, var1.maxY, var1.maxZ))
               .iterator();
            var5 = 2048910124;
            var5 = kV.i(var5, 1023547162);

            label104:
            while (true) {
               BlockState var4;
               label99:
               switch (var5) {
                  case -597669228:
                     return (boolean)(1);
                  case -597669227:
                     vl.d(
                        Float.intBitsToFloat(1092616192),
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(1073741824),
                        -0.5F
                     );
                     pq.C(
                        Double.longBitsToDouble(Long.parseUnsignedLong("8ijcsavavkpmn", 32) ^ -5278891287142308137L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("even3ebu32dhv", 32) ^ -5772520214361983425L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8guabcs79jcie", 32) ^ 5218910449190941262L)
                     );
                     return (boolean)((int)958935100L ^ true);
                  case -597669226:
                     BlockPos var3 = (BlockPos)var2.next();
                     if (!var0.isChunkLoaded(var3.getX() >> 4, var3.getZ() >> (4))) {
                        var5 = -643950269;
                        var5 = kV.l(var5, 1641595649);
                     } else {
                        var5 = 92686560;
                        var5 = kV.k(var5, 1995503374);
                     }

                     switch (var5) {
                        case 785057404:
                           var4 = var0.getBlockState(var3);
                           if (var4.getFluidState().isEmpty()) {
                              var5 = 1510547418;
                              var5 = kV.n(var5, 749474135);
                           } else {
                              var5 = 1728243797;
                              var5 = kV.m(var5, 261095261);
                           }
                           break label99;
                        case 785057405:
                        default:
                           return (boolean)(0);
                        case 785057406:
                           as.c(31);
                           return (boolean)(1);
                     }
                  case -597669225:
                  default:
                     if (var2.hasNext()) {
                        var5 = Math.max(
                              Math.max(-1001231631, -269109946) / (14),
                              -873002639
                           )
                           + -578447087;
                     } else {
                        var5 = -1506438294;
                        var5 = kV.j(var5, 1732134352);
                     }
                     continue;
               }

               while (true) {
                  switch (var5) {
                     case -530452990:
                        if (!var4.isOf(Blocks.POWDER_SNOW)) {
                           var5 = 642862915;
                           var5 = kV.w(var5, -1546532911);
                        } else {
                           var5 = 1728243797;
                           var5 = kV.v(var5, -584658549);
                        }
                        break;
                     case -530452989:
                        if (!var4.isOf(Blocks.POINTED_DRIPSTONE)) {
                           var5 = 117003026;
                           var5 = kV.y(var5, -1800762890);
                        } else {
                           var5 = -1091625921
                                 / 14
                                 * (1036388851)
                              - 1065479829;
                        }
                        break;
                     case -530452988:
                        if (!var4.isOf(Blocks.CAMPFIRE)) {
                           var5 = 1832585275;
                           var5 = kV.z(var5, -28203207);
                        } else {
                           var5 = -1091625921
                                 / 14
                                 * (1036388851)
                              - 1065479829;
                        }
                        break;
                     case -530452987:
                        if (!var4.isOf(Blocks.SWEET_BERRY_BUSH)) {
                           var5 = -69099638 - -1963842345 + (1869771599);
                        } else {
                           var5 = 1728243797;
                           var5 = kV.u(var5, 24118625);
                        }
                        break;
                     case -530452986:
                        if (!var4.isOf(Blocks.WITHER_ROSE)) {
                           var5 = (-1674996736) / 4 / 13
                              - (498241514);
                        } else {
                           var5 = 1728243797;
                           var5 = kV.x(var5, -934685172);
                        }
                        break;
                     case -530452984:
                     default:
                        if (!var4.isOf(Blocks.FIRE)) {
                           var5 = -640204209;
                           var5 = kV.o(var5, -313028059);
                        } else {
                           var5 = -1091625921
                                 / (14)
                                 * 1036388851
                              - (1065479829);
                        }
                        break;
                     case -530452983:
                        if (!var4.isOf(Blocks.COBWEB)) {
                           var5 = 1756657198 + (427573076) + 1580284035;
                        } else {
                           var5 = -1091625921
                                 / 14
                                 * (1036388851)
                              - (1065479829);
                        }
                        break;
                     case -530452982:
                        var5 = 2048910124;
                        var5 = kV.A(var5, 1822135367);
                        continue label104;
                     case -530452981:
                        return (boolean)((int)1711844897L ^ true);
                     case -530452980:
                        if (!var4.isOf(Blocks.LAVA)) {
                           var5 = Math.max(
                                 Math.max(1803717451, -301102747) + -1221610393,
                                 794787943
                              )
                              ^ -817992087;
                        } else {
                           var5 = 1728243797;
                           var5 = kV.q(var5, 1904683983);
                        }
                        break;
                     case -530452979:
                        if (var4.isOf(Blocks.SOUL_CAMPFIRE)) {
                           var5 = -1091625921
                                 / (14)
                                 * (1036388851)
                              - 1065479829;
                        } else {
                           var5 = 337463498 - (-486037406) + -1353953886;
                        }
                        break;
                     case -530452978:
                        if (!var4.isOf(Blocks.MAGMA_BLOCK)) {
                           var5 = -462213447;
                           var5 = kV.r(var5, -1823197369);
                        } else {
                           var5 = -1091625921
                                 / (14)
                                 * (1036388851)
                              - 1065479829;
                        }
                        break;
                     case -530452977:
                        if (!var4.isOf(Blocks.SOUL_FIRE)) {
                           var5 = Math.max(1069460102 ^ -495586259, -1260453478)
                                 / 16
                              - -1004884979
                              + (-1499470802);
                        } else {
                           var5 = 1728243797;
                           var5 = kV.p(var5, 1778275214);
                        }
                        break;
                     case -530452976:
                        O.c(
                           Double.longBitsToDouble(Long.parseUnsignedLong("d0osj3eud7cbg", 32) ^ -3430736743784795792L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a7jpiq3bgomjp", 32) ^ -2031349034378306951L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dvcfsr467n5m6", 32) ^ 6936102910274803398L),
                           Float.intBitsToFloat(1073741824),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9krpovut9u2i7", 32) ^ -6516927464783017401L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ffsrm3tm61rfp", 32) ^ -5191676068093694471L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dc6ku2r620mic", 32) ^ 7632086339283868236L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3hoabqds923cj", 32) ^ 8710326525944204691L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4us9f9oqhd6jn", 32) ^ 5724408614309239415L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("39ou8fdtop2ko", 32) ^ 8422796160792300184L),
                           -435,
                           Double.longBitsToDouble(Long.parseUnsignedLong("8dfv9jjn87255", 32) ^ 4129776243547801765L)
                        );
                     case -530452985:
                        if (!var4.isOf(Blocks.CACTUS)) {
                           var5 = -1937800903;
                           var5 = kV.t(var5, -2127939496);
                        } else {
                           var5 = 1728243797;
                           var5 = kV.s(var5, -236823038);
                        }
                  }
               }
            }
      }
   }

   private static boolean d(ClientPlayerEntity var0, ClientWorld var1, Box var2, Box var3) {
      int var12 = -1542605699;
      var12 = kV.X(var12, -625443347);

      while (true) {
         switch (var12) {
            case -699853588:
            default:
               if (!rS.a()) {
                  var12 = 1999871366;
                  var12 = kV.C(var12, 1173762851);
               } else {
                  var12 = Math.max(-2109267553, -611894523) / 3
                     ^ 631155367;
               }
               break;
            case -699853587:
               return f(var0, var1, var2, var3);
            case -699853586:
               cF.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("aiq5eirsf185q", 32) ^ 1628243228739281082L),
                  100,
                  Double.longBitsToDouble(Long.parseUnsignedLong("147bri8hs83db", 32) ^ 3309437168782675371L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ee09k557kr0ld", 32) ^ -2814410940101066067L)
               );
               as.a();
               var12 = Math.max(-1106957861, 706805041) ^ -489842160;
               break;
            case -699853585:
               if (cU.a()) {
                  var12 = 1623120481;
                  var12 = kV.D(var12, -726801293);
               } else {
                  var12 = -892270112 - (258898501) ^ 1831574390;
               }
               break;
            case -699853584:
               int var4 = 0;
               double[] var5 = new double[24576];
               int var6 = 0;
               Iterator var7 = var1.getBlockCollisions(var0, var2).iterator();
               var12 = -1070027735;
               var12 = kV.E(var12, -1975416457);

               int var10000;
               label168:
               while (true) {
                  label162: {
                     int var13;
                     switch (var12) {
                        case -371125858:
                           if (var4 == 0) {
                              var12 = Math.max(-847352775, -1322375312) ^ 614432153;
                              continue;
                           }

                           var12 = (2141377714) * (586003411)
                              ^ -2107621283
                              ^ 1681097077;
                           break label162;
                        case -371125857:
                           if (var6 <= 0) {
                              var12 = -852132426;
                              var12 = kV.R(var12, -1158070654);
                           } else {
                              var12 = Math.max(-847352775, -1322375312) ^ 614432153;
                           }
                           continue;
                        case -371125855:
                           VoxelShape var8 = (VoxelShape)var7.next();
                           Iterator var9 = var8.getBoundingBoxes().iterator();
                           var12 = 784361538;
                           var12 = kV.H(var12, 289314508);

                           label148:
                           while (true) {
                              Box var10;
                              switch (var12) {
                                 case -509393935:
                                    var12 = Math.max(Math.max(-1070027735, -2068905303), -532039048)
                                       + (7576971)
                                       - -153336223;
                                    continue label168;
                                 case -509393934:
                                    var10 = (Box)var9.next();
                                    if (var6 == 4096) {
                                       var12 = -1756283997;
                                       var12 = kV.J(var12, -555511523);
                                    } else {
                                       var12 = Math.max(
                                             Math.max(2082812499, 1818212125), 1676221027
                                          )
                                          - -935605023;
                                    }
                                    break;
                                 case -509393933:
                                    aX.f(
                                       Float.intBitsToFloat(1073741824),
                                       (boolean)((int)-1867637836L ^ true),
                                       (boolean)((int)386494718L ^ true),
                                       (boolean)(1),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("c9abdv10f4e70", 32) ^ -8887451476630030112L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5us5e61q2jv3m", 32) ^ 6958252947417988214L),
                                       (boolean)((int)-2013161974L ^ true),
                                       (boolean)(0)
                                    );
                                    var12 = -1638010820;
                                    var12 = kV.B(var12, 454461546);
                                    continue;
                                 case -509393932:
                                 default:
                                    if (var9.hasNext()) {
                                       var12 = Math.max(Math.max(1089403974, -1310476220), -2132688592)
                                          ^ -1588740172;
                                    } else {
                                       var12 = -629157326;
                                       var12 = kV.I(var12, -1495307968);
                                    }
                                    continue;
                              }

                              label146:
                              while (true) {
                                 int var14;
                                 switch (var12) {
                                    case -1276549776:
                                    default:
                                       var14 = e(var5, var6, var3, var2.minY, var4);
                                       if (var14 < 0) {
                                          var12 = (-627155615 + 1400442615) / 4
                                             + 1037142725
                                             + (1520774878)
                                             + 2079997486;
                                       } else {
                                          var12 = 1495094094;
                                          var12 = kV.K(var12, 792518401);
                                       }
                                       break;
                                    case -1276549775:
                                       aA.b(1);
                                       br.d((boolean)((int)805608542L ^ true), (boolean)(0));
                                       return (boolean)bX.E(Long.parseUnsignedLong("ds5eirhobckim", 32) ^ 2443815378552991145L);
                                    case -1276549774:
                                       var14 = var6 * 6;
                                       var5[var14] = var10.minX;
                                       var5[var14 + 1] = var10.minY;
                                       var5[var14 + 2] = var10.minZ;
                                       var5[var14 + 3] = var10.maxX;
                                       var5[var14 + 4] = var10.maxY;
                                       var5[var14 + 5] = var10.maxZ;
                                       var6++;
                                       var12 = Math.max(
                                                784361538 ^ 2018031422 ^ 419779963,
                                                -258639532
                                             )
                                             / 8
                                          - 676228428;
                                       continue label148;
                                 }

                                 while (true) {
                                    switch (var12) {
                                       case 536269538:
                                          return (boolean)(1);
                                       case 536269539:
                                          var4 = var14;
                                          if (var4 == (15)) {
                                             var12 = -2064669230;
                                             var12 = kV.Q(var12, -1235706269);
                                          } else {
                                             var12 = 1654994682;
                                             var12 = kV.P(var12, 860570261);
                                          }
                                          continue;
                                       case 536269540:
                                          var10000 = 1;
                                          var12 = 844399699;
                                          var12 = kV.N(var12, -830733592);
                                          break;
                                       case 536269541:
                                          var10000 = 0;
                                          var12 = 844399699;
                                          var12 = kV.O(var12, -1558384052);
                                          break;
                                       case 536269542:
                                          if (f(var0, var1, var2, var3)) {
                                             var12 = 1683509965;
                                             var12 = kV.M(var12, 810803085);
                                          } else {
                                             var12 = -312914914;
                                             var12 = kV.L(var12, 74527297);
                                          }
                                          continue;
                                       case 536269543:
                                       default:
                                          if (!cU.a()) {
                                             var12 = (1336749739 + (281072590) ^ -1778088507)
                                                - -697060138;
                                          } else {
                                             var12 = -312914914 * -2111588147 ^ -56142109;
                                          }
                                          continue;
                                       case 536269545:
                                          tm.p(
                                             -1,
                                             2,
                                             7,
                                             0
                                          );
                                          hQ.c();
                                       case 536269544:
                                          var6 = 0;
                                          var12 = Math.max(
                                                Math.max(2082812499, 1818212125), 1676221027
                                             )
                                             - (-935605023);
                                          continue label146;
                                    }

                                    switch (var12) {
                                       case -1800201172:
                                          uw.u(
                                             Float.intBitsToFloat(0),
                                             Float.intBitsToFloat(0),
                                             Float.intBitsToFloat(1065353216),
                                             127
                                          );
                                          return (boolean)((int)1004299338L ^ true);
                                       case -1800201171:
                                       default:
                                          return (boolean)var10000;
                                    }
                                 }
                              }
                           }
                        case -371125854:
                        default:
                           if (var7.hasNext()) {
                              var12 = 2057045195;
                              var12 = kV.G(var12, -1732523852);
                           } else {
                              var12 = -1684856971;
                              var12 = kV.F(var12, 1192827626);
                           }
                           continue;
                        case -371125853:
                           dq.p(
                              0,
                              -6023,
                              1,
                              0,
                              4,
                              -1,
                              6
                           );
                           iu.s(Long.parseUnsignedLong("5opotvebugspj", 32) ^ -6658323540513157939L);
                        case -371125856:
                           var13 = e(var5, var6, var3, var2.minY, var4);
                           if (var13 < 0) {
                              var12 = (-569783013)
                                    / 14
                                    * -1616369239
                                    / 6
                                 + 1029829264
                                 + 1159432852;
                           } else {
                              var12 = 524408311;
                              var12 = kV.S(var12, -2146376509);
                           }
                     }

                     label161:
                     while (true) {
                        switch (var12) {
                           case 2144912336:
                              if (f(var0, var1, var2, var3)) {
                                 var12 = 1684588527 - -1489978387 - (1029654574);
                              } else {
                                 var12 = 1639040083;
                                 var12 = kV.U(var12, -2049568892);
                              }
                              break;
                           case 2144912337:
                           default:
                              if (!cU.a()) {
                                 var12 = (
                                          (-857652498)
                                             + -336947503
                                             - (752499528)
                                             - 700779708
                                       )
                                       * -1220186175
                                    - -883413205;
                              } else {
                                 var12 = 1639040083;
                                 var12 = kV.T(var12, -1925354378);
                              }
                              break;
                           case 2144912338:
                              var10000 = 0;
                              var12 = -1021286906;
                              var12 = kV.V(var12, -2085350137);
                              break label168;
                           case 2144912339:
                              throw null;
                           case 2144912340:
                              var10000 = 1;
                              var12 = (-1021286906) + 1727043014
                                 ^ 1152126258
                                 ^ 121365087;
                              break label168;
                           case 2144912341:
                              var4 = var13;
                              var12 = (2141377714) * 586003411
                                 ^ -2107621283
                                 ^ 1681097077;
                              break label161;
                        }
                     }
                  }

                  label132:
                  while (true) {
                     switch (var12) {
                        case 2095318430:
                        default:
                           if (var4 == 15) {
                              var12 = (-594259437) - (-629854906) + (2059722963);
                           } else {
                              var12 = Math.max(1481227274, 734960728) ^ 615365035;
                           }
                           break;
                        case 2095318431:
                           nQ.x(
                              Double.longBitsToDouble(Long.parseUnsignedLong("6fci8bfcik4e1", 32) ^ 2876472346328830401L),
                              2,
                              0,
                              Double.longBitsToDouble(Long.parseUnsignedLong("dk2gj2int58vv", 32) ^ -7347038862531451905L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2d2qhmt1gu6pp", 32) ^ 7389089461177359161L)
                           );
                           kF.b(16);
                        case 2095318433:
                           var10000 = 0;
                           var12 = -946114603;
                           var12 = kV.W(var12, 1175663974);
                           break label132;
                        case 2095318432:
                           var10000 = 1;
                           var12 = (Math.max(-946114603, 1657154423) ^ -583730757)
                              + (1143594920);
                           break label132;
                     }
                  }

                  switch (var12) {
                     case 68989556:
                     default:
                        return (boolean)var10000;
                     case 68989557:
                        throw null;
                  }
               }

               switch (var12) {
                  case 1770460320:
                     return (boolean)((int)-1866046179L ^ true);
                  case 1770460321:
                  default:
                     return (boolean)var10000;
               }
            case -699853583:
               return (boolean)(0);
         }
      }
   }

   private static int e(double[] var0, int var1, Box var2, double var3, int var5) {
      return rS.b(var0, var1, var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ, var3, var5);
   }

   private static boolean f(ClientPlayerEntity var0, ClientWorld var1, Box var2, Box var3) {
      int var9 = Math.max(401273717, 1910417960) ^ 2101328348;

      while (true) {
         switch (var9) {
            case 216077299:
               BuildRepairBridge.managerHookInstalled();
               fI.e(Long.parseUnsignedLong("b7gss5ditk4ul", 32) ^ -5493375410255555619L);
               var9 = -1432831850;
               var9 = kV.c(var9, -912093757);
               break;
            case 216077300:
            default:
               int var4 = 0;
               Iterator var5 = var1.getBlockCollisions(var0, var2).iterator();
               var9 = ((-1143985624) / (10) ^ -1323373771) + (1232977909);

               label48:
               while (true) {
                  switch (var9) {
                     case -1850850912:
                     default:
                        if (var5.hasNext()) {
                           var9 = (300264721 + -525172498)
                                 / 13
                                 * 998437491
                              ^ 125324129;
                        } else {
                           var9 = -625508363;
                           var9 = kV.d(var9, 1941923112);
                        }
                        break;
                     case -1850850911:
                        mj.d(Long.parseUnsignedLong("bi3nd3re93cl6", 32) ^ -5111887810213596508L);
                        nq.c(0);
                     case -1850850913:
                        VoxelShape var6 = (VoxelShape)var5.next();
                        Iterator var7 = var6.getBoundingBoxes().iterator();
                        var9 = 1269102764;
                        var9 = kV.e(var9, -411203747);

                        label46:
                        while (true) {
                           switch (var9) {
                              case -1850058316:
                                 Box var8 = (Box)var7.next();
                                 var4 |= g(var8, var3, var2.minY);
                                 if (var4 == 15) {
                                    var9 = Math.max(
                                          Math.max(1115078840, -1319663868) - -887155379,
                                          1070363306
                                       )
                                       + -775051344;
                                 } else {
                                    var9 = -1985731140;
                                    var9 = kV.g(var9, 1373072394);
                                 }
                                 break;
                              case -1850058315:
                                 throw null;
                              case -1850058314:
                              default:
                                 if (var7.hasNext()) {
                                    var9 = (
                                          -1564233949 / (4)
                                             ^ 649254363
                                       )
                                       + -1011344478;
                                 } else {
                                    var9 = -1865639719;
                                    var9 = kV.f(var9, 839077678);
                                 }
                                 continue;
                              case -1850058313:
                                 var9 = (-1143985624 / (10) ^ -1323373771)
                                    + 1232977909;
                                 continue label48;
                           }

                           while (true) {
                              switch (var9) {
                                 case 1227182873:
                                    var9 = 1269102764;
                                    var9 = kV.h(var9, -913295742);
                                    continue label46;
                                 case 1227182874:
                                    iu.g(15, -1);
                                    var9 = (-1251495348) * 747907623
                                       - -1404949459
                                       - -2062227695
                                       - (-1068011190);
                                    break;
                                 case 1227182875:
                                 default:
                                    return (boolean)(1);
                              }
                           }
                        }
                     case -1850850910:
                        return (boolean)((int)-1502103422L ^ true);
                  }
               }
         }
      }
   }

   public static int g(Box var0, Box var1, double var2) {
      int var14 = 1256283973 + -1693656362 ^ 448244415;

      while (true) {
         switch (var14) {
            case -10907487:
               return 0;
            case -10907486:
               if (var0.maxY <= var2) {
                  var14 = -135574744 + (124667257);
               } else {
                  var14 = Math.max((909604708) / (8), 1720933894)
                     ^ -1714762077;
               }
               break;
            case -10907485:
               qk.d(-1);
               return -1;
            case -10907484:
            default:
               if (!(var0.maxY > var1.minY + Double.longBitsToDouble(Long.parseUnsignedLong("50280j1vkpuie", 32) ^ 8003800862869731683L))) {
                  var14 = 525448720 * (-306315289) / (14)
                     - (-2083276590)
                     + -2056909168;
               } else {
                  var14 = 313515918;
                  var14 = kV.aa(var14, 1774033200);
               }
               break;
            case -10907483:
               double var4 = (var1.minX + var1.maxX) * Double.longBitsToDouble(Long.parseUnsignedLong("9jqb20mdodj74", 32) ^ -6482542412399457052L);
               double var6 = (var1.minZ + var1.maxZ) * Double.longBitsToDouble(Long.parseUnsignedLong("5gjt7gn0urjpq", 32) ^ 7471374499757018938L);
               int var8 = 0;
               int var9 = 0;
               var14 = 1836673976 - (-95554959) + (-1996352241) ^ 1244684529;

               label94:
               while (true) {
                  double var10;
                  label84:
                  switch (var14) {
                     case -1239552345:
                     default:
                        if (var9 < 4) {
                           var14 = 1714356567
                                 * 1478814923
                                 / 3
                              - 1892427776;
                        } else {
                           var14 = -713054011;
                           var14 = kV.ab(var14, 257412427);
                        }
                        continue;
                     case -1239552344:
                        throw null;
                     case -1239552343:
                        if ((var9 & (1)) == 0) {
                           var14 = 717839497 / (12) - 1259636470;
                        } else {
                           var14 = 70151126 * (374992153)
                                 + (93672246)
                              ^ 1815286452
                              ^ -1659393175;
                        }

                        double var10001;
                        switch (var14) {
                           case -1199816513:
                              Y.t(
                                 -1,
                                 255,
                                 16,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("h8k6m6if9h2v", 32) ^ 3986396717711148127L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("d18lob7bu9u9n", 32) ^ -3412962871579707081L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ftbif8b5538b7", 32) ^ -4686189738974928537L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ficg8fbq987lt", 32) ^ 4117988233459277501L)
                              );
                           case -1199816511:
                              var10001 = Double.longBitsToDouble(Long.parseUnsignedLong("f9pnelvt32v29", 32) ^ -3796684885366086189L);
                              var14 = Math.max(1725675918, -1063229147)
                                 - (-1604130973)
                                 - (485409573);
                              break;
                           case -1199816512:
                           default:
                              var10001 = Double.longBitsToDouble(Long.parseUnsignedLong("3f0g398ck5pq2", 32) ^ -8634637627362148648L);
                              var14 = 1725675918;
                              var14 = kV.ac(var14, -873998271);
                        }

                        switch (var14) {
                           case -1450569978:
                           default:
                              var10 = var4 + var10001;
                              if ((var9 & 2) == 0) {
                                 var14 = (
                                       Math.max(-1164871751, -960297150) / (12)
                                          ^ -173909990
                                    )
                                    + (841871012)
                                    - (823741395);
                              } else {
                                 var14 = Math.max(2096889944, -2130770159) ^ 1934710390;
                              }
                              break label84;
                           case -1450569977:
                              x.c(1);
                              mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("a2ho1i6a2h155", 32) ^ 2213239466643457189L));
                              return Y.a();
                        }
                     case -1239552342:
                        return var8;
                  }

                  double var34;
                  label91:
                  while (true) {
                     switch (var14) {
                        case 263018028:
                           t.m(
                              Float.intBitsToFloat(1092616192),
                              Float.intBitsToFloat(1120403456),
                              Float.intBitsToFloat(1120403456),
                              Double.longBitsToDouble(Long.parseUnsignedLong("37adhv8jfafnm", 32) ^ 885434489708560118L),
                              (boolean)((int)-562964599L ^ true),
                              Double.longBitsToDouble(Long.parseUnsignedLong("e23vra4l5aeje", 32) ^ -6835906433350550930L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("mk9hlp5pjj8i", 32) ^ 3792366985885109522L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5rtg79gm1qhhl", 32) ^ 7067844688943597109L),
                              (boolean)(0),
                              (boolean)(1)
                           );
                           var14 = 1331638272;
                           var14 = kV.Y(var14, -314850653);
                           break;
                        case 263018029:
                        default:
                           var34 = Double.longBitsToDouble(Long.parseUnsignedLong("a9fq9fnrtl25e", 32) ^ 1951977168032698676L);
                           var14 = 595776922 ^ -699777245 ^ -1991998849;
                           break label91;
                        case 263018030:
                           var34 = Double.longBitsToDouble(Long.parseUnsignedLong("ajdq2ejlr6esh", 32) ^ -7629418905849912821L);
                           var14 = 595776922 ^ -699777245 ^ -1991998849;
                           break label91;
                     }
                  }

                  double var12;
                  switch (var14) {
                     case 2089576645:
                        qa.c(2, (boolean)(0));
                     case 2089576646:
                     default:
                        var12 = var6 + var34;
                        if (var10 >= var0.minX - Double.longBitsToDouble(Long.parseUnsignedLong("buqld6tadimmm", 32) ^ -9191675497115477509L)) {
                           var14 = 1959580920;
                           var14 = kV.ae(var14, -1262497742);
                        } else {
                           var14 = 1502787278;
                           var14 = kV.ad(var14, -1120338658);
                        }
                  }

                  while (true) {
                     switch (var14) {
                        case 79342941:
                           if (var12 >= var0.minZ - Double.longBitsToDouble(Long.parseUnsignedLong("9kf4gsl0342au", 32) ^ -6546362456469517709L)) {
                              var14 = -878781372;
                              var14 = kV.ai(var14, 732537248);
                           } else {
                              var14 = 1502787278;
                              var14 = kV.ah(var14, 76812576);
                           }
                           break;
                        case 79342942:
                           nq.e(
                              1000,
                              -7,
                              1,
                              15,
                              255,
                              0
                           );
                           var14 = 1358306319;
                           var14 = kV.Z(var14, -1982402059);
                           break;
                        case 79342943:
                           var8 |= (1) << var9;
                           var14 = 1502787278;
                           var14 = kV.aj(var14, 341157175);
                           break;
                        case 79342944:
                           var9++;
                           var14 = 1836673976;
                           var14 = kV.ak(var14, -1631839481);
                           continue label94;
                        case 79342945:
                        default:
                           if (var10 <= var0.maxX + Double.longBitsToDouble(Long.parseUnsignedLong("c9jmn42f4r2m1", 32) ^ -300367049818781204L)) {
                              var14 = 1872269794;
                              var14 = kV.ag(var14, -1085728193);
                           } else {
                              var14 = 1502787278;
                              var14 = kV.af(var14, 151895899);
                           }
                           break;
                        case 79342946:
                           if (var12 <= var0.maxZ + Double.longBitsToDouble(Long.parseUnsignedLong("a3levbm5qqt2e", 32) ^ -7003121887367579805L)) {
                              var14 = Math.max(2072909971 / 3 + 235880049, 564752313)
                                 - 847507096;
                           } else {
                              var14 = (1502787278)
                                    / (11)
                                    * -1377150403
                                    * -460337
                                 - (545433559)
                                 - (1147183068);
                           }
                     }
                  }
               }
         }
      }
   }

}
