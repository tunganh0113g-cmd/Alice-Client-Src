package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class lY extends DelegatingInput {
   public boolean a;
   public int b;
   public int c;
public lY(jk var1, Input var2) {
      super(var2);
      this.d = var1;
   }

   @Override
   public void onActiveTick() {
      int var5 = -1172345318 / (9)
         + -1413408139
         + (1715104082);

      while (true) {
         switch (var5) {
            case 171435351:
               this.d.y.setSprinting((boolean)((int)-1119123222L ^ true));
               int[] var1 = jV.f(this.b, this.c, this.a);
               if (var1 != null) {
                  var5 = 204788305;
                  var5 = vL.e(var5, 1425149149);
               } else {
                  var5 = (-1015809330) - (412903284) + -1101676220;
               }

               while (true) {
                  float var10000;
                  switch (var5) {
                     case 1764578460:
                     default:
                        if (var1.length == (3)) {
                           var5 = Math.max(-1126070506, -989504573) * (982964021)
                              + 750686272;
                        } else {
                           var5 = -1015809330 - 412903284 + (-1101676220);
                        }
                        continue;
                     case 1764578461:
                        var10000 = (float)(
                           Double.longBitsToDouble(Long.parseUnsignedLong("90tutnhamkd5g", 32) ^ -5798422194259610448L)
                              / Math.sqrt(Double.longBitsToDouble(Long.parseUnsignedLong("12evnpu72ua65", 32) ^ 5853544611513837765L))
                        );
                        var5 = (-1156288009) / 7 ^ 1609002653;
                        break;
                     case 1764578462:
                        if (this.b != 0) {
                           var5 = (1130050079 * 202028129 ^ -453515785)
                              - (-2117544025);
                        } else {
                           var5 = -792008514;
                           var5 = vL.u(var5, -511986688);
                        }
                        continue;
                     case 1764578463:
                        float var2 = Float.intBitsToFloat(var1[0]);
                        float var3 = Float.intBitsToFloat(var1[1]);
                        int var4 = var1[2];
                        PlayerInput var10001 = new PlayerInput;
                        if ((var4 & 1) != 0) {
                           var5 = 150133499;
                           var5 = vL.g(var5, -1997791028);
                        } else {
                           var5 = -992847252;
                           var5 = vL.f(var5, -2062961498);
                        }

                        int var10003;
                        label199:
                        while (true) {
                           switch (var5) {
                              case -539399418:
                                 var10003 = 0;
                                 var5 = (
                                       Math.max(
                                             Math.max((628142542) / (15), -298511327),
                                             -323411111
                                          )
                                          ^ -1285936754
                                    )
                                    - -18189656;
                                 break label199;
                              case -539399417:
                                 as.H((boolean)((int)-600703015L ^ true), (boolean)((int)2086978837L ^ true), (boolean)((int)-497816788L ^ true));
                                 iC.e(6, 0);
                                 var5 = -662573035;
                                 var5 = vL.b(var5, -1208797652);
                                 break;
                              case -539399416:
                              default:
                                 var10003 = 1;
                                 var5 = 628142542;
                                 var5 = vL.h(var5, -325712444);
                                 break label199;
                           }
                        }

                        while (true) {
                           int var10004;
                           switch (var5) {
                              case -1304797026:
                                 var10004 = 1;
                                 var5 = -656258318;
                                 var5 = vL.k(var5, 135128852);
                                 break;
                              case -1304797025:
                              default:
                                 if ((var4 & 2) != 0) {
                                    var5 = -391975963;
                                    var5 = vL.j(var5, 30633834);
                                 } else {
                                    var5 = -1653881096;
                                    var5 = vL.i(var5, 1141193470);
                                 }
                                 continue;
                              case -1304797024:
                                 var10004 = 0;
                                 var5 = -656258318;
                                 var5 = vL.l(var5, -496378977);
                                 break;
                              case -1304797023:
                                 ar.i(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6t0tgv2jfd88q", 32) ^ 3351717129693339930L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1r6k4id3ei5t", 32) ^ 4678347366602328253L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7jnnou5e8c4a0", 32) ^ 5057253147106742592L),
                                    -1.0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6f50amkbcmmv1", 32) ^ -2849640891330896927L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7jmo7m9jmjd0v", 32) ^ 5056143469474067487L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ffhbm2b7absop", 32) ^ -4020177269209828583L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("7o9nn5fqkndbh", 32) ^ -4335005823126489743L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("c3u0jp8aj7upl", 32) ^ -4469800871505167563L)
                                 );
                                 return;
                           }

                           while (true) {
                              int var10005;
                              switch (var5) {
                                 case -1853962597:
                                 default:
                                    if ((var4 & 4) != 0) {
                                       var5 = 852981491;
                                       var5 = vL.m(var5, 1935686202);
                                    } else {
                                       var5 = (-529833538) / 4 ^ 1768169197;
                                    }
                                    continue;
                                 case -1853962596:
                                    pk.p(-1, 1, -4);
                                    return;
                                 case -1853962595:
                                    var10005 = 0;
                                    var5 = 1087108784;
                                    var5 = vL.n(var5, 235496447);
                                    break;
                                 case -1853962594:
                                    var10005 = 1;
                                    var5 = 610019589 + -1725693975;
                              }

                              int var10006;
                              label187:
                              while (true) {
                                 switch (var5) {
                                    case -1115674387:
                                       var10006 = 0;
                                       var5 = Math.max(-511579777 ^ -164829245, -833169270) + -59526934;
                                       break label187;
                                    case -1115674386:
                                    default:
                                       if ((var4 & 8) != 0) {
                                          var5 = -1800321167;
                                          var5 = vL.o(var5, 982222814);
                                       } else {
                                          var5 = (906199971) * -440730673 + (724166432);
                                       }
                                       break;
                                    case -1115674384:
                                       kx.h(
                                          1.0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("d3vmqv9jg0m9r", 32) ^ -7936790624282322629L),
                                          -1,
                                          -1,
                                          -4,
                                          1
                                       );
                                    case -1115674385:
                                       var10006 = 1;
                                       var5 = Math.max(-511579777 ^ -164829245, -833169270) + -59526934;
                                       break label187;
                                 }
                              }

                              int var10007;
                              label183:
                              while (true) {
                                 switch (var5) {
                                    case 337690532:
                                       var10007 = 0;
                                       var5 = (
                                                1450593456
                                                   + (2022761585)
                                                   - -994172515
                                                   - (1883335706)
                                             )
                                             * -1383285867
                                          - (-275611306);
                                       break label183;
                                    case 337690533:
                                       XrayBridge.running();
                                       dY.f(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("cipoul802s7ft", 32) ^ -3934142033988542979L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("ail46vqq6t7s2", 32) ^ -1633532336321683582L),
                                          1000,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("bhmfo0ebijalv", 32) ^ -515107988052530497L)
                                       );
                                    case 337690531:
                                       var10007 = 1;
                                       var5 = (
                                                (1450593456)
                                                   + 2022761585
                                                   - -994172515
                                                   - (1883335706)
                                             )
                                             * -1383285867
                                          - -275611306;
                                       break label183;
                                    case 337690534:
                                    default:
                                       if ((var4 & 16) != 0) {
                                          var5 = -2025320826
                                                / (8)
                                                / (8)
                                                / (14)
                                             - (-339950933);
                                       } else {
                                          var5 = 1120882994;
                                          var5 = vL.p(var5, 1951330855);
                                       }
                                 }
                              }

                              while (true) {
                                 int var10008;
                                 switch (var5) {
                                    case 1261832537:
                                       var10008 = 0;
                                       var5 = Math.max(
                                             Math.max(1849389586 * 202724505, 74110452)
                                                ^ -1888138589,
                                             941857835
                                          )
                                          + -1328159376;
                                       break;
                                    case 1261832538:
                                       return;
                                    case 1261832539:
                                       var10008 = 1;
                                       var5 = 1849389586;
                                       var5 = vL.r(var5, 1754599452);
                                       break;
                                    case 1261832540:
                                    default:
                                       if ((var4 & 32) != 0) {
                                          var5 = 969737930 * -1546311701 * -1199402791
                                             - (-96138013);
                                       } else {
                                          var5 = 55831870;
                                          var5 = vL.q(var5, -788871844);
                                       }
                                       continue;
                                 }

                                 while (true) {
                                    int var10009;
                                    switch (var5) {
                                       case -386301541:
                                       default:
                                          if ((var4 & (64)) != 0) {
                                             var5 = Math.max(
                                                   ((-1139879570) + 1622535896) / 10
                                                      - 2106864351,
                                                   1624582835
                                                )
                                                ^ -2010338513;
                                          } else {
                                             var5 = 622271171 / (2) + (-697437123);
                                          }
                                          continue;
                                       case -386301540:
                                          var10009 = 1;
                                          var5 = -273722836;
                                          var5 = vL.s(var5, 556811611);
                                          break;
                                       case -386301539:
                                          throw null;
                                       case -386301538:
                                          var10009 = 0;
                                          var5 = -273722836;
                                          var5 = vL.t(var5, 683758046);
                                    }

                                    while (true) {
                                       switch (var5) {
                                          case 710275280:
                                             ev.f(
                                                (boolean)(1),
                                                2,
                                                16,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("95b76hmef4ui8", 32) ^ -3276115233014121912L),
                                                1,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("7vs4ji3d3telb", 32) ^ 4607344669146135211L),
                                                0
                                             );
                                             var5 = -1831671539 - 496254995 - 1031072457;
                                             break;
                                          case 710275281:
                                          default:
                                             var10001./* $VF: Unable to resugar constructor */<init>(
                                                (boolean)var10003,
                                                (boolean)var10004,
                                                (boolean)var10005,
                                                (boolean)var10006,
                                                (boolean)var10007,
                                                (boolean)var10008,
                                                (boolean)var10009
                                             );
                                             this.setState(var10001, new Vec2f(var2, var3));
                                             return;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     case 1764578464:
                        var10000 = Float.intBitsToFloat(1065353216);
                        var5 = -1156288009;
                        var5 = vL.w(var5, 2008725446);
                        break;
                     case 1764578465:
                        if (this.c != 0) {
                           var5 = -1379323038 - (210214845) ^ -932395208;
                        } else {
                           var5 = -792008514;
                           var5 = vL.v(var5, 1660159345);
                        }
                        continue;
                     case 1764578466:
                        return;
                  }

                  while (true) {
                     switch (var5) {
                        case -1447029918:
                        default:
                           float var6 = var10000;
                           PlayerInput var50 = new PlayerInput;
                           if (this.b > 0) {
                              var5 = 282748046;
                              var5 = vL.x(var5, 1406302487);
                           } else {
                              var5 = (1137502211 - (420067263) ^ -754424987)
                                 + (1897125699);
                           }

                           int var51;
                           switch (var5) {
                              case 1793010274:
                              default:
                                 var51 = 1;
                                 var5 = 1787228134;
                                 var5 = vL.y(var5, 1499123193);
                                 break;
                              case 1793010275:
                                 return;
                              case 1793010276:
                                 var51 = 0;
                                 var5 = Math.max(
                                       Math.max(1787228134 * 724329603, -34717182), 717114304
                                    )
                                    + 929323882;
                           }

                           int var52;
                           label217:
                           while (true) {
                              switch (var5) {
                                 case 1646438184:
                                    var52 = 1;
                                    var5 = -791154640;
                                    var5 = vL.z(var5, -95119525);
                                    break label217;
                                 case 1646438185:
                                    iC.i(
                                       -2,
                                       -1,
                                       2,
                                       3,
                                       2,
                                       1
                                    );
                                    br.g(1);
                                    var5 = 1369551566;
                                    var5 = vL.d(var5, 2049481668);
                                    break;
                                 case 1646438186:
                                 default:
                                    if (this.b < 0) {
                                       var5 = (-1779500035) / (13)
                                          - (815532432)
                                          + (7006117)
                                          - (-2107650524)
                                          - -484198593;
                                    } else {
                                       var5 = (-383658224 - 124376267)
                                             / (12)
                                             * -1984252299
                                          - -1889778374;
                                    }
                                    break;
                                 case 1646438187:
                                    var52 = 0;
                                    var5 = Math.max((-791154640) / 14, 1024486486)
                                       + -972946045;
                                    break label217;
                              }
                           }

                           while (true) {
                              int var53;
                              switch (var5) {
                                 case 51540441:
                                 default:
                                    if (this.c > 0) {
                                       var5 = (361180671) / (7)
                                          + (1017845226)
                                          + (764041875)
                                          + (-1781943895);
                                    } else {
                                       var5 = (
                                                -1913893859 - (-1441199377)
                                                   ^ 1711820177
                                             )
                                             * -45741925
                                          - (539901386);
                                    }
                                    continue;
                                 case 51540442:
                                    an.l();
                                    eT.a();
                                    return;
                                 case 51540443:
                                    var53 = 0;
                                    var5 = -1704673676;
                                    var5 = vL.A(var5, -408980737);
                                    break;
                                 case 51540444:
                                    var53 = 1;
                                    var5 = -1704673676
                                          * -1790585061
                                          / (10)
                                          * -2058377107
                                       + (9306955);
                              }

                              while (true) {
                                 int var54;
                                 switch (var5) {
                                    case 293452322:
                                    default:
                                       if (this.c < 0) {
                                          var5 = -1728224131 - -803310448 - (-1194734997) ^ 23633825;
                                       } else {
                                          var5 = 1135086653 * (1479022833)
                                                + -1058367992
                                                - (1281639118)
                                             ^ -652596605;
                                       }
                                       continue;
                                    case 293452323:
                                       var54 = 1;
                                       var5 = -454478886;
                                       var5 = vL.B(var5, -396877345);
                                       break;
                                    case 293452324:
                                       var54 = 0;
                                       var5 = (-454478886) * (753353379) ^ -2075624701;
                                       break;
                                    case 293452325:
                                       return;
                                 }

                                 while (true) {
                                    switch (var5) {
                                       case -1512551219:
                                       default:
                                          var50./* $VF: Unable to resugar constructor */<init>(
                                             (boolean)var51,
                                             (boolean)var52,
                                             (boolean)var53,
                                             (boolean)var54,
                                             this.a,
                                             (boolean)((int)972564562L ^ true),
                                             (boolean)((int)-1451737540L ^ true)
                                          );
                                          this.setState(var50, new Vec2f(this.c * var6, this.b * var6));
                                          return;
                                       case -1512551218:
                                          pk.o(0);
                                          Modules.loopCategories();
                                          var5 = 1283780608 + 2003789553;
                                    }
                                 }
                              }
                           }
                        case -1447029917:
                           aA.b(1);
                           pc.f(
                              Double.longBitsToDouble(Long.parseUnsignedLong("dudrlakno3emn", 32) ^ -2245196880491201833L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("98l4du0e0jtbc", 32) ^ -7758420195650439828L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("1u3t10i7j74hv", 32) ^ 2377796169229374015L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("ei4bjdd7oi7i6", 32) ^ -1652412683535180218L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2fjif5c6hi2gf", 32) ^ 1746920751788263951L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("3o6l88h21i7i1", 32) ^ -8936645499409588671L)
                           );
                           var5 = -833585820;
                           var5 = vL.c(var5, 838773929);
                     }
                  }
               }
            case 171435352:
               return;
            case 171435353:
            default:
               if (!this.d.s()) {
                  var5 = -849461723 + (1565461848) + -544564773;
               } else {
                  var5 = Math.max(-1183898928, 646345801)
                     + -1931717573
                     + 1456807123;
               }
               break;
            case 171435354:
               gM.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8ijart5s42k9d", 32) ^ 3944409906949476653L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5mmu0cco7u3f0", 32) ^ 1946329521225403872L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("724j3r72manta", 32) ^ 5684215466665795498L),
                  -1
               );
               var5 = -364934984;
               var5 = vL.a(var5, -1180863296);
         }
      }
   }

}
