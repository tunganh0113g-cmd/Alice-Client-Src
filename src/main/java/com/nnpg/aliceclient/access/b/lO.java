package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.GameTimerBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class lO {
   private static final double a = 0.6;
   private static final double b = 4.0;
   private static final int c = 12;
   private static final int d = 5;
   private static final double e = 1.0E-7;
   private static final double f = 0.08;
   private static final double g = 0.98;
   private final HashMap<Integer, ip> h = new HashMap<>();
public void a() {
      this.h.clear();
   }

   public void b(int var1) {
      this.h.remove(var1);
   }

   public Vec3d c(int var1) {
      int var3 = -1690862999 + 578456568;
      switch (var3) {
         case -1112406430:
            vl.i(-2, 1);
            eb.c((char)(49));
         case -1112406431:
         default:
            ip var2 = this.h.get(var1);
            if (var2 == null) {
               var3 = 1422365891;
               var3 = dg.I(var3, 454554307);
            } else {
               var3 = (830658453 - (-1113496320)) / 12
                  ^ -364282121
                  ^ -1873513728;
            }

            Vec3d var10000;
            switch (var3) {
               case 1941246742:
                  var10000 = new Vec3d(var2.c, var2.d, var2.e);
                  var3 = 120596765;
                  var3 = dg.J(var3, 914746011);
                  break;
               case 1941246743:
                  uY.a();
                  wa.i(Double.longBitsToDouble(Long.parseUnsignedLong("8lqlstqj7g1l9", 32) ^ 3822074966958409385L));
               case 1941246741:
               default:
                  var10000 = Vec3d.ZERO;
                  var3 = (1024221665 + -738736279)
                        * -1859881383
                        * -1161543583
                     - 1867118614;
            }

            switch (var3) {
               case -73694107:
                  bX.j(Long.parseUnsignedLong("2gp934osfqheg", 32) ^ 2910771381236745681L, 100, 10);
                  kz.a();
               case -73694108:
               default:
                  return var10000;
            }
      }
   }

   public void d(PlayerEntity var1, long var2) {
      int var29 = Math.max(-1425514045 * (-1936730475) + (308742159), -1506472178)
         - (788776694)
         - (157456567);

      while (true) {
         switch (var29) {
            case -1484287776:
               return;
            case -1484287775:
            default:
               if (var1 == null) {
                  var29 = 1301627192 * (-300617627) + (-165653048);
               } else {
                  var29 = -1689023886;
                  var29 = dg.K(var29, -1965609179);
               }
               break;
            case -1484287774:
               gn.h(16);
            case -1484287773:
               ip var4 = this.h.computeIfAbsent(var1.getId(), var0 -> new ip());
               if (var4.h == var2) {
                  var29 = -1142462188 - -52384948 + -146668037;
               } else {
                  var29 = -808331018 + 1677517547 + 1993791963 - (-195243525);
               }

               while (true) {
                  switch (var29) {
                     case -1236745279:
                        Vec3d var5 = var1.getEntityPos();
                        Vec3d var6 = var5;
                        Box var7 = var1.getBoundingBox();
                        if (!(var1 instanceof ClientPlayerEntity)) {
                           var29 = Math.max(-503368569, 1057759519) - (1222740154);
                        } else {
                           var29 = 1094914568;
                           var29 = dg.L(var29, 2139592724);
                        }

                        label85:
                        while (true) {
                           double var14;
                           double var16;
                           double var18;
                           double var21;
                           double var23;
                           double var25;
                           label80:
                           switch (var29) {
                              case -164980640:
                                 if (var2 - var4.h <= (Long.parseUnsignedLong("be35hr4amc09", 32) ^ 412191029830823948L)) {
                                    var29 = (
                                          1422907599 - (-2019562908)
                                             ^ 2125195652
                                       )
                                       - (-1118212215);
                                 } else {
                                    var29 = (1915538636 - 165505230 ^ -1427374919)
                                          + (938301059)
                                       ^ 213609899;
                                 }
                                 continue;
                              case -164980639:
                                 var4.c = Double.longBitsToDouble(Long.parseUnsignedLong("drcir66k3baoa", 32) ^ -2471812976639366390L);
                                 var4.d = Double.longBitsToDouble(Long.parseUnsignedLong("6koebcn9oftbt", 32) ^ 7665631678962333053L);
                                 var4.e = Double.longBitsToDouble(Long.parseUnsignedLong("efe2pdgaqe01o", 32) ^ -1749550134478831560L);
                                 var29 = -1363422324;
                                 var29 = dg.N(var29, 1556636284);
                                 continue;
                              case -164980638:
                                 throw null;
                              case -164980637:
                                 var4.a = var6;
                                 var4.b = var7;
                                 var4.f = var1.isOnGround();
                                 var4.g = var1.isGliding();
                                 var4.h = var2;
                                 return;
                              case -164980636:
                                 double var30 = var4.a.x;
                                 double var10 = var4.a.y;
                                 double var12 = var4.a.z;
                                 var14 = var4.c;
                                 var16 = var4.d;
                                 var18 = var4.e;
                                 double[] var20 = new double[3];
                                 if (!gC.f(var2 - var4.h, var6.x, var6.y, var6.z, var30, var10, var12, var14, var16, var18, var20)) {
                                    var29 = (-1595369204)
                                          * -459956613
                                          / 9
                                          / 5
                                          / 6
                                       - (2011664805);
                                 } else {
                                    var29 = 436352515 + 601750358 + (1239371027);
                                 }

                                 switch (var29) {
                                    case -2017493398:
                                       ol.g(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("m2qg01bgpodg", 32) ^ 5427488463325553072L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("fdg6u302q9pat", 32) ^ -3949412678448650915L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("atkbp563adjvt", 32) ^ -1227942104128892931L),
                                          100,
                                          100,
                                          12
                                       );
                                    case -2017493397:
                                    default:
                                       var21 = var6.x - var30;
                                       var23 = var6.y - var10;
                                       var25 = var6.z - var12;
                                       if (var21 * var21 + var23 * var23 + var25 * var25
                                          > Double.longBitsToDouble(Long.parseUnsignedLong("99r7di93fhvst", 32) ^ -3099341231026012259L)) {
                                          var29 = 867927205;
                                          var29 = dg.P(var29, -1663151776);
                                       } else {
                                          var29 = 871946557;
                                          var29 = dg.O(var29, 102872263);
                                       }
                                       break label80;
                                    case -2017493396:
                                       var4.c = var20[0];
                                       var4.d = var20[1];
                                       var4.e = var20[2];
                                       var29 = -1363422324;
                                       var29 = dg.R(var29, 315742110);
                                       continue;
                                 }
                              case -164980635:
                              default:
                                 Vec3d var8 = var1.getTrackedPosition().getPos();
                                 if (var8 != null) {
                                    var29 = (Math.max(-1200725039, 1381685444) + -774426285)
                                          / (10)
                                       - (1001790223);
                                    switch (var29) {
                                       case -941064308:
                                       default:
                                          var6 = var8;
                                          var7 = var7.offset(var8.x - var5.x, var8.y - var5.y, var8.z - var5.z);
                                          var29 = 1094914568;
                                          var29 = dg.M(var29, 1368027667);
                                          continue;
                                       case -941064307:
                                          aX.a();
                                          return;
                                    }
                                 } else {
                                    var29 = 1094914568 + (26524812) + -1514766208
                                       ^ 514119539;
                                    continue;
                                 }
                              case -164980634:
                                 if (var2 < var4.h) {
                                    var29 = (1915538636 - (165505230) ^ -1427374919)
                                          + (938301059)
                                       ^ 213609899;
                                 } else {
                                    var29 = Math.max(2019305144, -1743619720) + (2110681516);
                                 }
                                 continue;
                              case -164980633:
                                 if (var4.a != null) {
                                    var29 = (109097706) - -1794746946 - 2068825292;
                                 } else {
                                    var29 = ((1915538636) - 165505230 ^ -1427374919)
                                          + 938301059
                                       ^ 213609899;
                                 }
                                 continue;
                           }

                           while (true) {
                              switch (var29) {
                                 case 552717186:
                                 default:
                                    var4.c = Double.longBitsToDouble(Long.parseUnsignedLong("fj8dccku43v57", 32) ^ -458896136212448089L);
                                    var4.d = Double.longBitsToDouble(Long.parseUnsignedLong("a128n8jhf7poh", 32) ^ -6878941371198871791L);
                                    var4.e = Double.longBitsToDouble(Long.parseUnsignedLong("fb13nr9f20mlo", 32) ^ -755347057725646152L);
                                    var29 = (
                                          3692684
                                             ^ 1519489428
                                             ^ -176240628
                                             ^ 1112447640
                                       )
                                       - (-861417463);
                                    break;
                                 case 552717187:
                                    var29 = (-1363422324) * (-1797691769) - (1188544113);
                                    continue label85;
                                 case 552717188:
                                    BetterChatBridge.chatInputLimit(0);
                                    return;
                                 case 552717189:
                                    double var27 = Math.max(Long.parseUnsignedLong("68ec6vh09sgkl", 32) ^ 7221951895439295124L, var2 - var4.h);
                                    var4.c = 0.6 * (var21 / var27) + Double.longBitsToDouble(Long.parseUnsignedLong("82saea87g1asg", 32) ^ -4708276141010898422L) * var14;
                                    var4.d = Double.longBitsToDouble(Long.parseUnsignedLong("2piki31mpk1sm", 32) ^ 1380811968409580709L) * (var23 / var27)
                                       + Double.longBitsToDouble(Long.parseUnsignedLong("374mg1t7cb2d", 32) ^ 4487009207617304023L) * var16;
                                    var4.e = Double.longBitsToDouble(Long.parseUnsignedLong("lkv7t24pkada", 32) ^ 3832797323086863001L) * (var25 / var27)
                                       + Double.longBitsToDouble(Long.parseUnsignedLong("cu6f8gi2pf19o", 32) ^ -1098753939239723870L) * var18;
                                    var29 = 3692684;
                                    var29 = dg.Q(var29, -1120944534);
                              }
                           }
                        }
                     case -1236745278:
                        gC.i(2, (boolean)(0), 4, 0);
                        gc.c(
                           Double.longBitsToDouble(Long.parseUnsignedLong("fnqdg9elttnpm", 32) ^ -4320728528432734410L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cb99bu7qt774e", 32) ^ 8810496564231642254L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7kngrppk33ouq", 32) ^ -4197887229337410598L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("emh3o337r45e2", 32) ^ -1493937128421059134L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2q7r5ui796ti7", 32) ^ -7854447124072401337L)
                        );
                        var29 = ((-360757348) - (-696656812)) / (9)
                              - 1987938911
                           ^ 600936267;
                        break;
                     case -1236745277:
                     default:
                        return;
                  }
               }
         }
      }
   }

   public pm e(PlayerEntity var1, int var2, long var3) {
      int var12 = -1979589328;
      var12 = dg.H(var12, -1647151437);

      while (true) {
         switch (var12) {
            case -1812576710:
               ip var5 = this.h.get(var1.getId());
               if (var5 != null) {
                  var12 = 1163104599;
                  var12 = dg.w(var12, 1620562977);
               } else {
                  var12 = Math.max(
                        Math.max(334502204 + 177207142, 6112207),
                        -1179442922
                     )
                     + -2068075350;
               }

               while (true) {
                  switch (var12) {
                     case -1556366007:
                        int var6 = Math.max(0, Math.min(12, var2));
                        if (var5.i != var3) {
                           var12 = 176917654 / (14) - -1811393051;
                        } else {
                           var12 = 567148625 * 898227611 ^ 1390502720;
                        }

                        while (true) {
                           switch (var12) {
                              case 1824030027:
                                 pm var7 = var5.j[var6];
                                 if (var7 != null) {
                                    var12 = Math.max(-1947562462, 374451450) + -1239668055;
                                 } else {
                                    var12 = Math.max(
                                          (-1095033429) + 248254858 ^ -1895554637,
                                          -1645442880
                                       )
                                       + -1981101796;
                                 }

                                 while (true) {
                                    switch (var12) {
                                       case -865216607:
                                          df.g(
                                             (boolean)(0),
                                             (boolean)((int)1454799976L ^ true),
                                             (boolean)((int)-327644662L ^ true),
                                             5
                                          );
                                          rp.s(
                                             (boolean)(1),
                                             (boolean)((int)-1481130561L ^ true),
                                             (boolean)(0),
                                             (boolean)(1),
                                             (boolean)((int)-1021990317L ^ true),
                                             (boolean)((int)-1736751658L ^ true)
                                          );
                                          var12 = -1997653052;
                                          var12 = dg.u(var12, -805860182);
                                          break;
                                       case -865216606:
                                          int var8 = var6;
                                          var12 = -803613415;
                                          var12 = dg.B(var12, -245306045);

                                          while (true) {
                                             switch (var12) {
                                                case -1113341135:
                                                   throw null;
                                                case -1113341134:
                                                   pm var9 = var5.j[var8];
                                                   if (var9 == null) {
                                                      var12 = (731025519 - (-1948415774) - (-207309209))
                                                            / (3)
                                                         ^ -163928070;
                                                   } else {
                                                      var12 = -1889490917 / 9 * -55672837 ^ -1502724575;
                                                   }

                                                   while (true) {
                                                      switch (var12) {
                                                         case 306173846:
                                                            World var10 = var1.getEntityWorld();
                                                            int var11 = var8 + (1);
                                                            var12 = (
                                                                  (1885744536) / (12)
                                                                     ^ -1648468218
                                                               )
                                                               + 1775128100;

                                                            while (true) {
                                                               switch (var12) {
                                                                  case -21900217:
                                                                     return var9;
                                                                  case -21900216:
                                                                  default:
                                                                     if (var11 <= var6) {
                                                                        var12 = -1106954496;
                                                                        var12 = dg.G(var12, -912910258);
                                                                     } else {
                                                                        var12 = Math.max(447616350, 924197920)
                                                                              * (-1623892933)
                                                                           ^ -23362159
                                                                           ^ 27230902;
                                                                     }
                                                                     break;
                                                                  case -21900215:
                                                                     var9 = f(var1, var10, var9, var5.g);
                                                                     var5.j[var11] = var9;
                                                                     var11++;
                                                                     var12 = (
                                                                           1885744536 / 12
                                                                              ^ -1648468218
                                                                        )
                                                                        + 1775128100;
                                                                     break;
                                                                  case -21900214:
                                                                     jE.g(0);
                                                                     return null;
                                                               }
                                                            }
                                                         case 306173847:
                                                            fl.h(
                                                               Float.intBitsToFloat(1065353216),
                                                               Float.intBitsToFloat(1120403456),
                                                               Float.intBitsToFloat(1073741824),
                                                               Float.intBitsToFloat(1092616192)
                                                            );
                                                            eH.S(4, 11, -1);
                                                            var12 = -2057520052
                                                                  * -1696866083
                                                                  / (3)
                                                               + (-1582181786)
                                                               + 577529527;
                                                            break;
                                                         case 306173848:
                                                         default:
                                                            var9 = new pm(var5.a, var5.b, new Vec3d(var5.c, var5.d, var5.e), var5.f);
                                                            var5.j[0] = var9;
                                                            var8 = 0;
                                                            var12 = -1889490917
                                                                  / 9
                                                                  * (-55672837)
                                                               ^ -1502724575;
                                                      }
                                                   }
                                                case -1113341133:
                                                   var8--;
                                                   var12 = -803613415;
                                                   var12 = dg.F(var12, 1904779834);
                                                   break;
                                                case -1113341132:
                                                default:
                                                   if (var8 > 0) {
                                                      var12 = (1077268723) - -1661998682 ^ 518399096;
                                                   } else {
                                                      var12 = 838703474;
                                                      var12 = dg.C(var12, -226995676);
                                                   }
                                                   break;
                                                case -1113341131:
                                                   if (var5.j[var8] == null) {
                                                      var12 = -302459580;
                                                      var12 = dg.E(var12, -1040363331);
                                                   } else {
                                                      var12 = 838703474;
                                                      var12 = dg.D(var12, 1047358613);
                                                   }
                                             }
                                          }
                                       case -865216605:
                                       default:
                                          return var7;
                                    }
                                 }
                              case 1824030028:
                                 lN.a();
                              case 1824030026:
                              default:
                                 Arrays.fill(var5.j, null);
                                 var5.i = var3;
                                 var12 = 567148625;
                                 var12 = dg.A(var12, -1771113399);
                           }
                        }
                     case -1556366006:
                     default:
                        if (var5.h == (Long.parseUnsignedLong("dfmg5030vt44g", 32) ^ 6330377727035478160L)) {
                           var12 = 334502204;
                           var12 = dg.y(var12, 1111980079);
                        } else {
                           var12 = 202393859;
                           var12 = dg.x(var12, -1612964579);
                        }
                        break;
                     case -1556366005:
                        return null;
                     case -1556366004:
                        this.d(var1, var3);
                        var5 = this.h.get(var1.getId());
                        var12 = 202393859;
                        var12 = dg.z(var12, -1703594771);
                  }
               }
            case -1812576709:
               iC.a();
               hI.i(4);
            case -1812576708:
               return null;
            case -1812576707:
            default:
               if (var1 == null) {
                  var12 = 1628660167;
                  var12 = dg.v(var12, 332075707);
               } else {
                  var12 = 943957709 - (429145542) + -1566020857 + (-761368020);
               }
         }
      }
   }

   private static pm f(Entity var0, World var1, pm var2, boolean var3) {
      int var27 = 39966278;
      var27 = dg.s(var27, 1676787508);
      double var5;
      double var7;
      double var9;
      boolean var11;
      switch (var27) {
         case -1005977484:
            return null;
         case -1005977483:
         default:
            Vec3d var4 = var2.c();
            var5 = var4.x;
            var7 = var4.y;
            var9 = var4.z;
            var11 = var2.d();
            if (!var3) {
               var27 = 88812180 + 44968678 + (1399054385);
            } else {
               var27 = 2070445692 + -1696195644 - (-1782553595) ^ -606927978;
            }
      }

      while (true) {
         int var10000;
         switch (var27) {
            case 1532835243:
            default:
               if (var11) {
                  var27 = 1751012279;
                  var27 = dg.f(var27, 247412545);
               } else {
                  var27 = 2070445692 + (-1696195644) - -1782553595 ^ -606927978;
               }
               continue;
            case 1532835244:
               var10000 = 1;
               var27 = -1449884826 / (13) + 779243043
                  ^ -13195917
                  ^ 2029664785;
               break;
            case 1532835245:
               var10000 = 0;
               var27 = (-1449884826) / 13 + (779243043)
                  ^ -13195917
                  ^ 2029664785;
               break;
            case 1532835246:
               return null;
            case 1532835247:
               if (var7 <= Double.longBitsToDouble(Long.parseUnsignedLong("acg98tocf63kf", 32) ^ -6466842586841411953L)) {
                  var27 = Math.max(-1896951470, 1765641662)
                     - -1443812371
                     + -1676618789;
               } else {
                  var27 = 2070445692 + -1696195644 - -1782553595 ^ -606927978;
               }
               continue;
         }

         while (true) {
            switch (var27) {
               case -1610555197:
               default:
                  int var12 = var10000;
                  if (var3) {
                     var27 = (-1049038546 * 1871144673 / (15) ^ -1289216821)
                           - (1978426267)
                        ^ -722378540;
                  } else {
                     var27 = (967529609 / 12 - (513995626))
                           * (-1290463693)
                        + (-387768044);
                  }

                  double var13;
                  label172:
                  while (true) {
                     switch (var27) {
                        case -337010651:
                           var13 = k(var7);
                           var27 = -1831124258;
                           var27 = dg.h(var27, -1169414278);
                           break label172;
                        case -337010650:
                           return null;
                        case -337010649:
                           if (var12 != 0) {
                              var27 = (-1031507242) * -607107593 * 464267595 - 203017109;
                           } else {
                              var27 = (-1110104139) - 152565863
                                 ^ -1961221251
                                 ^ -733041642;
                           }
                           break;
                        case -337010648:
                        default:
                           var13 = var7;
                           var27 = (-1831124258 - 767820906 ^ 61838281) * 1097868963
                              + -950178306;
                           break label172;
                        case -337010647:
                           var13 = k(Double.longBitsToDouble(Long.parseUnsignedLong("abe6hsi4sff6t", 32) ^ -6505218882242364195L));
                           var27 = -1831124258;
                           var27 = dg.g(var27, 607263783);
                           break label172;
                     }
                  }

                  while (true) {
                     switch (var27) {
                        case -1737614508:
                           bY.g(Double.longBitsToDouble(Long.parseUnsignedLong("27c6gp2dtair9", 32) ^ 2035856591597947753L));
                           eM.l(-1);
                           var27 = 1834512408;
                           var27 = dg.d(var27, -1988817768);
                           break;
                        case -1737614507:
                        default:
                           Vec3d var15 = new Vec3d(var5, var13, var9);
                           Vec3d var16 = Entity.adjustMovementForCollisions(var0, var15, var2.b(), var1, List.of());
                           if (Math.abs(var16.x - var15.x) > Double.longBitsToDouble(Long.parseUnsignedLong("ekpmi7hg13q1s", 32) ^ -3162646451793868940L)) {
                              var27 = -537568194;
                              var27 = dg.i(var27, -488968996);
                           } else {
                              var27 = 723201240 ^ 1597857467 ^ -1780265655;
                           }

                           double var59;
                           switch (var27) {
                              case -507166936:
                                 return null;
                              case -507166935:
                              default:
                                 var59 = Double.longBitsToDouble(Long.parseUnsignedLong("9aubuir05otrd", 32) ^ -7675964903938820243L);
                                 var27 = -2037567289;
                                 var27 = dg.j(var27, -679479057);
                                 break;
                              case -507166934:
                                 var59 = var5;
                                 var27 = -2037567289 / 4 * (529559541) ^ 961153677;
                           }

                           double var17;
                           double var19;
                           int var21;

                           var27 = switch (var27) {
                              default -> {
                                 var17 = var59;
                                 if (Math.abs(var16.z - var15.z) > Double.longBitsToDouble(Long.parseUnsignedLong("eqn8ik59emdas", 32) ^ -3231397243980899820L)) {
                                    var27 = -639951467 - (1192627002);
                                 } else {
                                    var27 = 1049144429
                                          / (7)
                                          / 9
                                       - 1849231556;
                                 }

                                 double var60;
                                 switch (var27) {
                                    case -1832578470:
                                       var60 = var9;
                                       var27 = (132234315 / (11) ^ 78358453)
                                          + -837779694
                                          + -1500348094
                                          - 1739445820;
                                       break;
                                    case -1832578469:
                                    default:
                                       var60 = Double.longBitsToDouble(Long.parseUnsignedLong("fm41h193qig5e", 32) ^ -355730450340560722L);
                                       var27 = (132234315 / 11 ^ 78358453)
                                          + (-837779694)
                                          + -1500348094
                                          - 1739445820;
                                       break;
                                    case -1832578468:
                                       throw null;
                                 }

                                 switch (var27) {
                                    case 286389143:
                                       throw null;
                                    case 286389144:
                                    default:
                                       var19 = var60;
                                       if (Math.abs(var16.y - var15.y) > Double.longBitsToDouble(Long.parseUnsignedLong("6798dh99f52gh", 32) ^ 6764365377625269593L)) {
                                          var27 = -1103364474;
                                          var27 = dg.k(var27, 1063210988);
                                       } else {
                                          var27 = 1922113031
                                             - (-653397140)
                                             + -1970398495
                                             - -1964146353;
                                       }

                                       switch (var27) {
                                          case -1725709269:
                                             ed.j(
                                                -1,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("cp0k4glh4ebrd", 32) ^ -909018466361069715L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("9rpmjhg3s1kl8", 32) ^ -2464362297699544408L),
                                                -1.0,
                                                (boolean)(0),
                                                (boolean)(0)
                                             );
                                             ct.C(
                                                0,
                                                1,
                                                -1,
                                                2,
                                                1,
                                                -1,
                                                2
                                             );
                                          case -1725709267:
                                             var10000 = 0;
                                             var27 = ((1503483211) + (13832345)) * (-1676930693)
                                                + 1484261579;
                                             break;
                                          case -1725709268:
                                          default:
                                             var10000 = 1;
                                             var27 = 1503483211;
                                             var27 = dg.l(var27, 1065361750);
                                       }

                                       switch (var27) {
                                          case -101899946:
                                             throw null;
                                          case -101899945:
                                          default:
                                             var21 = var10000;
                                             if (var3) {
                                                yield (
                                                      Math.max(
                                                            -147645353 / (12) + 1426636038,
                                                            1396196180
                                                         )
                                                         ^ -1024979403
                                                   )
                                                   - (-306329841);
                                             } else {
                                                yield -779512472 * 1647978447 + -1688960214;
                                             }
                                       }
                                 }
                              }
                              case -1875143848 -> throw null;
                           };

                           double var22;
                           int var24;
                           label153:
                           while (true) {
                              label150:
                              while (true) {
                                 double var62;
                                 switch (var27) {
                                    case -1461245376:
                                       var10000 = 1;
                                       var27 = -1022559437;
                                       var27 = dg.p(var27, -1099491766);
                                       break label150;
                                    case -1461245375:
                                       var10000 = 0;
                                       var27 = -1022559437;
                                       var27 = dg.q(var27, 1340455165);
                                       break label150;
                                    case -1461245374:
                                       if (var21 != 0) {
                                          var27 = (1788436854)
                                             + -1262592312
                                             - (439230746)
                                             - 1547859167;
                                       } else {
                                          var27 = ((1700397476) - (397758807) ^ -648230938)
                                             + 334410397;
                                       }
                                       continue;
                                    case -1461245373:
                                       J.s(8, -3, 0, 13);
                                       var27 = Math.max(
                                             608286217 * -2083145145,
                                             -1129508146
                                          )
                                          + 447471262;
                                       continue;
                                    case -1461245372:
                                       var62 = Double.longBitsToDouble(Long.parseUnsignedLong("cv2pdvb4gdb1b", 32) ^ -3491646530957956053L);
                                       var27 = -1668176837;
                                       var27 = dg.n(var27, -285349352);
                                       break;
                                    case -1461245371:
                                       if (var13 < Double.longBitsToDouble(Long.parseUnsignedLong("e2ue3hjthrsm3", 32) ^ -2199511932717894973L)) {
                                          var27 = -256821269;
                                          var27 = dg.o(var27, 923528141);
                                       } else {
                                          var27 = (
                                                   Math.max(1875560202, 731526819) / 2
                                                      ^ 340252199
                                                )
                                                / 8
                                             + (-1535978611);
                                       }
                                       continue;
                                    case -1461245370:
                                       var62 = var13;
                                       var27 = -1668176837 - -898263892 - (-542520848);
                                       break;
                                    case -1461245369:
                                    default:
                                       if (var21 != 0) {
                                          var27 = (1175342951) / 10 * 113864583
                                             - (1409334941);
                                       } else {
                                          var27 = 1349302134;
                                          var27 = dg.m(var27, 191830151);
                                       }
                                       continue;
                                    case -1461245368:
                                       var24 = 0;
                                       var22 = var13;
                                       var27 = -303469743;
                                       var27 = dg.r(var27, -1588752068);
                                       break label153;
                                 }

                                 while (true) {
                                    switch (var27) {
                                       case -227392098:
                                          gD.X(Double.longBitsToDouble(Long.parseUnsignedLong("83od239ilonfq", 32) ^ 4472534139209014778L));
                                          var27 = 1486072184;
                                          var27 = dg.e(var27, -204505862);
                                          break;
                                       case -227392097:
                                       default:
                                          var22 = var62;
                                          var24 = 0;
                                          var27 = Math.max(
                                                -303469743 - 1172364959 + 1709784837,
                                                1636806337
                                             )
                                             ^ 660600990;
                                          break label153;
                                    }
                                 }
                              }

                              switch (var27) {
                                 case -391453353:
                                 default:
                                    var24 = var10000;
                                    var22 = Double.longBitsToDouble(Long.parseUnsignedLong("ainji26ceirgp", 32) ^ -6242426613583483367L);
                                    var27 = Math.max(
                                          (-303469743) - 1172364959 + 1709784837,
                                          1636806337
                                       )
                                       ^ 660600990;
                                    break label153;
                                 case -391453352:
                                    mK.k(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5fe7d1uda4k1r", 32) ^ 7514516629542293563L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("cqaoscq5qlket", 32) ^ -947132069875887651L),
                                       (boolean)((int)434388281L ^ true),
                                       14
                                    );
                                    return null;
                              }
                           }

                           switch (var27) {
                              case 1188058718:
                                 oU.a();
                                 rp.m(0);
                                 return null;
                              case 1188058719:
                              default:
                                 Vec3d var25 = var2.a().add(var16);
                                 Box var26 = var2.b().offset(var16);
                                 return new pm(var25, var26, new Vec3d(var17, var22, var19), (boolean)var24);
                           }
                     }
                  }
               case -1610555196:
                  SafeWalkBridge.endMove();
                  var27 = 1128819558;
                  var27 = dg.c(var27, -1565706284);
            }
         }
      }
   }

   public static int g(int var0) {
      int var1 = -1073531143;
      var1 = dg.U(var1, -1501356246);

      while (true) {
         switch (var1) {
            case -1064852109:
               throw null;
            case -1064852108:
            default:
               if (gC.a()) {
                  var1 = Math.max(-14939533, -1997098386) * -655856189
                     + -41895715;
               } else {
                  var1 = 184146934 * (-1228582185) * (1988851109)
                     + 408345907;
               }
               break;
            case -1064852107:
               return l(var0);
            case -1064852106:
               return gC.b(var0);
         }
      }
   }

   public static int h(int var0, int var1, int var2) {
      int var3 = 510639384
            * -174797011
            / 7
            * (413014175)
         + (-698008699);

      while (true) {
         switch (var3) {
            case -1194149518:
               return gC.c(var0, var1, var2);
            case -1194149517:
            default:
               if (gC.a()) {
                  var3 = Math.max((206681413) / (7), 1295266378)
                     - (-1805551400);
               } else {
                  var3 = (Math.max(2048157675, -1379749831) ^ 1572820215)
                     - 1996527475
                     - (-136846795);
               }
               break;
            case -1194149516:
               return m(l(var0) + var1, var2);
            case -1194149515:
               uK.b(-1);
               pq.w(Double.longBitsToDouble(Long.parseUnsignedLong("5aijuj60eadv3", 32) ^ 6145863839258064867L));
               var3 = Math.max(
                     (1916501891) / 11 - -479875815, 2115116444
                  )
                  - 156921505;
         }
      }
   }

   public static int i(int var0, boolean var1, int var2, int var3) {
      int var5 = (-653086675 ^ 97897603 ^ 1362449447) - (1791177302) ^ -1984774414;

      while (true) {
         switch (var5) {
            case -1432598335:
            default:
               if (gC.a()) {
                  var5 = 1582426993 / 11 + (-1576455335);
               } else {
                  var5 = (-643522072) * -839490291 - (-1444497522) - (162119800);
               }
               break;
            case -1432598334:
               int var4 = l(var0);
               if (var1) {
                  var5 = -1374416257;
                  var5 = dg.S(var5, -1275903849);
               } else {
                  var5 = (Math.max(-1432740073, 625784330) ^ 1969360251)
                     - -1624438995;
               }

               int var10000;
               switch (var5) {
                  case -1325288382:
                  default:
                     var10000 = var4;
                     var5 = -1463604679;
                     var5 = dg.T(var5, 840018048);
                     break;
                  case -1325288381:
                     GameTimerBridge.multiplier();
                     return gn.B(10, 1, 2);
                  case -1325288380:
                     var10000 = 2 * var4;
                     var5 = -1511956594 + (776877433) - -740399977
                        ^ -608560193;
               }

               switch (var5) {
                  case -605344818:
                     sC.k();
                  case -605344817:
                  default:
                     return m(var10000 + 1 + var2, var3);
               }
            case -1432598333:
               oY.a();
               jg.a(
                  (boolean)((int)-1716950660L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("baorkpms123e9", 32) ^ -5376325103244997175L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fdeo4717fn2k7", 32) ^ -667935479844599161L)
               );
            case -1432598336:
               return gC.d(var0, var1, var2, var3);
         }
      }
   }

   public static double[] j(double var0) {
      int var3 = 1926250499 - 1709258433 - 903090096 - (1159575620);
      double[] var2;
      switch (var3) {
         case -1845673651:
            kF.q(
               1899,
               2,
               2,
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(0),
               5,
               9,
               1,
               1,
               10,
               1000
            );
            return new double[0];
         case -1845673650:
         default:
            var2 = new double[2];
            if (!gC.e(var0, var2)) {
               var3 = (
                     (-417808471 / (8) + (-1941709812)) * (1887963585)
                        ^ -105839675
                  )
                  - 1053865612;
            } else {
               var3 = (
                     (-859861593 / 10 ^ -1135814480) * 289728485
                        ^ -739499752
                  )
                  + 1964108828;
            }
      }

      while (true) {
         switch (var3) {
            case -2132652615:
               return var2;
            case -2132652614:
               ci.x(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f6lio0ru4vgot", 32) ^ -5524131105897200867L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5sve5hgcovft0", 32) ^ 6808815417169002400L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7lclom7efiv4k", 32) ^ 4990754411135990932L),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1120403456),
                  Double.longBitsToDouble(Long.parseUnsignedLong("813tlcsgg2t2g", 32) ^ 4575575200971715664L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4krdr0quhln0u", 32) ^ 735418276785085470L)
               );
               oh.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1828m8igjo3e4", 32) ^ 6075380381341453764L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c67jsumvvh7go", 32) ^ 9006773699717144088L)
               );
               var3 = -441432709;
               var3 = dg.a(var3, 2046379115);
               break;
            case -2132652613:
            default:
               var2[0] = var0;
               var2[1] = (var0 - Double.longBitsToDouble(Long.parseUnsignedLong("disi5pis4d70f", 32) ^ -1817695932797908876L))
                  * Double.longBitsToDouble(Long.parseUnsignedLong("6j6g6r27k62q8", 32) ^ 6229985648430908436L);
               var3 = -859861593;
               var3 = dg.b(var3, 2000438956);
         }
      }
   }

   private static double k(double var0) {
      int var3 = -826287635 / 11 + 22837506;
      switch (var3) {
         case -52279552:
            ob.c(
               -7,
               -1,
               0,
               -1,
               -5,
               1,
               256
            );
         case -52279551:
         default:
            double[] var2 = new double[2];
            if (gC.e(var0, var2)) {
               var3 = 1298742408;
               var3 = dg.t(var3, 1631479159);
            } else {
               var3 = Math.max(-932132379 ^ 1780740151 ^ -1744237682, 388647226)
                  ^ -1458388986;
            }

            switch (var3) {
               case -1823935910:
                  return (var0 - Double.longBitsToDouble(Long.parseUnsignedLong("77gtm973fhqlo", 32) ^ 5510097693207625411L))
                     * Double.longBitsToDouble(Long.parseUnsignedLong("7a5cs6370v4t9", 32) ^ 5402841913299377397L);
               case -1823935909:
                  oY.q(1, (boolean)(0), (boolean)(0));
                  mj.g(
                     1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("bjjgclpcqkpm5", 32) ^ -438524070747019579L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("52vuvjlgd7be7", 32) ^ -1256539903985734201L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3ecgmi7fq9i06", 32) ^ 631091713563478022L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("eb81s3eqgvdl2", 32) ^ -2720108085232290142L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("8ipf9c0nufn9", 32) ^ 309392998599180009L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("dhrtf6u5gtme8", 32) ^ -7426524607419590200L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3nefmnrsaqens", 32) ^ -8914322687326864644L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("d8defs54jq32f", 32) ^ 7765841698973617231L)
                  );
                  return fH.u(
                     1,
                     5,
                     0,
                     true,
                     1,
                     (boolean)(0),
                     -4,
                     0,
                     13,
                     2,
                     (boolean)((int)962145026L ^ true),
                     (boolean)((int)-1906343055L ^ true),
                     1,
                     2,
                     -1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("2chhfcmr8002", 32) ^ 4522231380950908930L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("f7mrv3ijacsaq", 32) ^ 5488620331912819034L),
                     (boolean)((int)876957946L ^ true),
                     1000,
                     -1,
                     256
                  );
               case -1823935908:
               default:
                  return var2[1];
            }
      }
   }

   public static int l(int var0) {
      int var3 = Math.max(1666828834 - (-1533363670) + -607522491, 1594766990)
         + (1272605891);

      while (true) {
         switch (var3) {
            case -1427594417:
               return 1;
            case -1427594416:
               throw null;
            case -1427594415:
            default:
               if (var0 < 0) {
                  var3 = ((1874389626) - (-1494164353))
                        / 12
                        / 12
                        * 359869741
                     + (29924300);
               } else {
                  var3 = (Math.max(-275417133, 439338156) ^ 1240980022)
                     - -1460700344;
               }
               break;
            case -1427594414:
               long var1 = Math.round(var0 / Double.longBitsToDouble(Long.parseUnsignedLong("f9oo9b6tftge6", 32) ^ -5428516119847714362L));
               return (int)Math.max(
                  Long.parseUnsignedLong("6glem6r5o8ci1", 32) ^ 7518150683795927617L, Math.min(Long.parseUnsignedLong("61ivqu1d1as92", 32) ^ 6974944358123794742L, var1)
               );
         }
      }
   }

   private static int m(int var0, int var1) {
      return Math.max(0, Math.min(Math.max(0, var1), var0));
   }

}
