package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import com.nnpg.aliceclient.bridge.builtin.FovBridge;
import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import com.nnpg.aliceclient.core.event.events.PlayerTickMovementEvent;
import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;

public final class st {
   public static final int a = 3;
   public static final int b = 3;
   private static final int c = 201;
   private static final int d = 200;
   private static final int e = -1;
   private static final long f = 1048576L;
   private static final Duration g = Duration.ofMillis(Long.parseUnsignedLong("3hevq1nbb77gm", 32) ^ 4088136024112471774L);
   private static final Pattern h = Pattern.compile("[A-Za-z0-9_-]{40,128}");
   private static final Pattern i = Pattern.compile("[A-Za-z0-9_-]{1,128}");
   private static final Pattern j = Pattern.compile("[A-Za-z0-9_-]{40,128}");
   private static final Pattern k = Pattern.compile("[A-Za-z0-9-]{1,32}");
   private static final String l;
   private final rD m;
   private final hf n;
   private volatile qM o;
   private final qU p;
   private final String q;
   private final Clock r;
public st(rD var1, hf var2, qM var3, qU var4, String var5) {
      this(var1, var2, var3, var4, var5, Clock.systemUTC());
   }

   public st(rD var1, hf var2, qM var3, qU var4, String var5, Clock var6) {
      this.m = Objects.requireNonNull(var1, "api");
      this.n = Objects.requireNonNull(var2, "verifier");
      this.o = Objects.requireNonNull(var3, "installationKey");
      this.p = Objects.requireNonNull(var4, "loaderIdentity");
      this.q = Objects.requireNonNull(var5, "machineFingerprint");
      this.r = Objects.requireNonNull(var6, "clock");
   }

   public qM a() {
      return this.o;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public jq b(String var1, hs var2, BooleanSupplier var3) throws lS, GeneralSecurityException, InterruptedException {
      int var10 = -687670068;
      var10 = rr.ao(var10, 509869463);

      while (true) {
         BooleanSupplier var10000;
         switch (var10) {
            case -1989300248:
               var10000 = var3;
               var10 = -1589541377 / 15
                     + (2042596699)
                     - -948982692
                     + 2002757641
                  ^ -653423165;
               break;
            case -1989300246:
               jT.i(5, -3, 2);
               sZ.O();
            case -1989300247:
               throw new IllegalArgumentException("runtimeId must be 40 to 128 base64url characters");
            case -1989300245:
               if (var3 != null) {
                  var10 = 1100890386
                        / 10
                        * 1379024223
                        / 11
                     + -1973982697;
               } else {
                  var10 = 579437858;
                  var10 = rr.X(var10, -107636993);
               }
               continue;
            case -1989300244:
               var10000 = () -> (boolean)(0);
               var10 = -1589541377;
               var10 = rr.Y(var10, 333501707);
               break;
            case -1989300243:
            default:
               Objects.requireNonNull(var1, "runtimeId");
               if (!j.matcher(var1).matches()) {
                  var10 = -1707440227 - 281860020;
               } else {
                  var10 = ((-896051343) - -1102185765)
                        / 11
                        / (16)
                     ^ -1988333319;
               }
               continue;
         }

         switch (var10) {
            case -95216588:
            default:
               BooleanSupplier var4 = var10000;
               ao var5 = new ao();
               lS var6 = null;
               int var7 = 0;
               var10 = -180879934;
               var10 = rr.Z(var10, -1555677877);

               label130:
               while (true) {
                  lS var39;
                  switch (var10) {
                     case -1514176895:
                        if (var6 != null) {
                           var10 = -633746765 ^ 1475412625 ^ 678934180;
                        } else {
                           var10 = 364768723 * (-1096889383) + 972068263;
                        }
                        continue;
                     case -1514176894:
                        var39 = r();
                        var10 = Math.max(
                              -975125644 - (-1464055501) ^ -490705807, -1555951967
                           )
                           - (1718377227)
                           + (-916804450);
                        break;
                     case -1514176893:
                     default:
                        if (var7 < (3)) {
                           var10 = 230784771;
                           var10 = rr.aa(var10, 309514865);
                        } else {
                           var10 = 1846062436 + (934727965);
                        }
                        continue;
                     case -1514176892:
                        s(var4);
                        gS var8 = this.c(var1, var4, var5);
                        if (var8.d()) {
                           var10 = 1888165135;
                           var10 = rr.ab(var10, -816527588);
                        } else {
                           var10 = Math.max(
                                    -852246768 ^ 564540993 ^ -427168471,
                                    -63607804
                                 )
                                 * 1260303657
                              + 1978852285;
                        }

                        while (true) {
                           lS var40;
                           switch (var10) {
                              case 362271473:
                                 try {
                                    var6 = r();
                                 } catch (lS var13) {
                                    var40 = var13;
                                    var10 = 1029908084
                                       + 1103457016
                                       + -1296861207;
                                    break;
                                 }

                                 var10 = 592016469;
                                 var10 = rr.af(var10, 600256371);
                                 continue;
                              case 362271474:
                                 var7++;
                                 var10 = -180879934;
                                 var10 = rr.al(var10, 1762209715);
                                 continue label130;
                              case 362271475:
                                 ow.s(
                                    0,
                                    2,
                                    (boolean)((int)1440161295L ^ true),
                                    (boolean)((int)1882140535L ^ true)
                                 );
                                 kz.o(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("b6udl6ebl9dua", 32) ^ -8319919603403409462L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("eolk5obqieade", 32) ^ 6032155823292492206L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("cq340klqpo1o8", 32) ^ -8283104166510065912L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("2s10uag7d4t2b", 32) ^ 3315808572026287179L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("151q35hhmhhtu", 32) ^ -5947210924994017346L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ar1319vqiqs01", 32) ^ 1329794786024845313L)
                                 );
                              case 362271481:
                                 var10 = 633423850;
                                 var10 = rr.ag(var10, 833932763);
                                 continue;
                              case 362271476:
                              default:
                                 if (var2 != null) {
                                    var10 = (378978057 - (543198364) - (1881425104))
                                          * (1637743273)
                                          / (16)
                                       - (-301281296);
                                 } else {
                                    var10 = -1919350911;
                                    var10 = rr.ac(var10, -616157682);
                                 }
                                 continue;
                              case 362271477:
                                 s(var4);
                                 var10 = 304866243;
                                 var10 = rr.ai(var10, -2050058921);
                                 continue;
                              case 362271478:
                                 try {
                                    var41 = this.m(var8, var1);
                                 } catch (lS var12) {
                                    var40 = var12;
                                    var10 = 1919876936;
                                    var10 = rr.an(var10, 377930773);
                                    break;
                                 }

                                 var10 = -1808110808;
                                 var10 = rr.aj(var10, -556981259);
                                 switch (var10) {
                                    case 547963304:
                                       iO.s(Float.intBitsToFloat(1065353216));
                                       return null;
                                    case 547963305:
                                    default:
                                       return var41;
                                 }
                              case 362271479:
                                 label116: {
                                    try {
                                       if (this.j(var8, var4) != ka.b) {
                                          break label116;
                                       }
                                    } catch (lS var11) {
                                       var40 = var11;
                                       var10 = 1029908084
                                          + 1103457016
                                          + -1296861207;
                                       break;
                                    }

                                    var10 = -639471259;
                                    var10 = rr.ae(var10, 127142136);
                                    continue;
                                 }

                                 var10 = (-1934334857 / 4 ^ 1512899568)
                                       + (-954572657)
                                    ^ -1785878139;
                                 continue;
                              case 362271480:
                                 var10 = -852246768;
                                 var10 = rr.ah(var10, -1307560442);
                                 continue;
                              case 362271482:
                                 var2.onAwaitingUser(var8.e(), var8.f(), var8.h());
                                 var10 = -1919350911;
                                 var10 = rr.ad(var10, -1831176337);
                                 continue;
                           }

                           lS var9;
                           switch (var10) {
                              case 836503891:
                                 var9 = var40;
                                 if (!o(var9)) {
                                    var10 = 180144044;
                                    var10 = rr.ak(var10, 1268064495);
                                 } else {
                                    var10 = 1380254043 * (-419187747) - 243717607;
                                 }
                                 break;
                              case 836503892:
                                 return null;
                              case 836503893:
                              default:
                                 var9 = var40;
                                 if (!o(var9)) {
                                    var10 = Math.max(
                                          -1989698525 * (-399192265) / (9)
                                             ^ 1899760498,
                                          572535866
                                       )
                                       - -904839791;
                                 } else {
                                    var10 = Math.max(1916920902 - -1590917133, 1280830994)
                                          / 14
                                       - (1653679029)
                                       + -1255400537;
                                 }
                           }

                           switch (var10) {
                              case 1477375656:
                                 var6 = var9;
                                 var10 = (
                                       633423850 * (1788179337) / (3)
                                             + (-443689050)
                                          ^ 741722048
                                    )
                                    + (383396686);
                                 break;
                              case 1477375657:
                              default:
                                 throw var9;
                              case 1477375658:
                                 var6 = var9;
                                 var10 = (
                                       (633423850) * 1788179337 / (3)
                                             + (-443689050)
                                          ^ 741722048
                                    )
                                    + (383396686);
                                 break;
                              case 1477375659:
                                 return null;
                              case 1477375660:
                                 throw var9;
                           }
                        }
                     case -1514176891:
                        dA.u(2, 0);
                        cb.b(-0.5, Double.longBitsToDouble(Long.parseUnsignedLong("88jnqj390vhs1", 32) ^ -4301225059826022527L));
                        var10 = Math.max(
                              (1563220551 + (-355430586) ^ -710193925)
                                 + -1928381044,
                              1868061591
                           )
                           + (1328895706);
                        continue;
                     case -1514176890:
                        var39 = var6;
                        var10 = -975125644;
                        var10 = rr.am(var10, 2019877022);
                  }

                  switch (var10) {
                     case 1657956291:
                     default:
                        throw var39;
                     case 1657956292:
                        throw null;
                  }
               }
            case -95216587:
               iu.r(Double.longBitsToDouble(Long.parseUnsignedLong("8edog1vcpi82p", 32) ^ -8703470094608949159L));
               return null;
         }
      }
   }

   private gS c(String var1, BooleanSupplier var2, ao var3) throws lS, GeneralSecurityException, InterruptedException {
      int var9 = 1088465568;
      var9 = rr.bf(var9, -2107934725);

      label85:
      while (true) {
         label79: {
            String var8;
            label67:
            switch (var9) {
               case -839423393:
               default:
                  s(var2);
                  String var4 = nA.c();
                  ae var5 = this.d(var4, var1);
                  var9 = ((1111566213) + (1830058038)) / 5
                        + -1186616825
                        + (369897112)
                     ^ -577417894;
                  switch (var9) {
                     case 1656391683:
                        ow.m(14473, 0);
                        ai.r(
                           Double.longBitsToDouble(Long.parseUnsignedLong("5a2fqa4qgvp8g", 32) ^ -1514904572943932144L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3kacap3g7blob", 32) ^ -8806355000982382837L),
                           0,
                           11,
                           12,
                           2,
                           2,
                           2
                        );
                     case 1656391684:
                  }

                  bL var6;
                  try {
                     var6 = this.m.e(var5);
                  } catch (lS var10) {
                     var9 = -1029683534
                           * -424656635
                           / 5
                           / 15
                        + 127658495;
                     switch (var9) {
                        case 128878840:
                           aG.h(1000);
                           FreeLookBridge.overridesCamera();
                           return null;
                        case 128878841:
                        default:
                           var8 = var10.c();
                           if ("invalid_challenge_proof".equals(var8)) {
                              var9 = -440660284;
                              var9 = rr.bb(var9, -1604134348);
                           } else {
                              var9 = -538397640;
                              var9 = rr.ba(var9, -2076909730);
                           }
                           break label67;
                     }
                  }

                  var9 = Math.max(
                        (567527585) / (11) * (1577713265) * (1723664587),
                        -856038346
                     )
                     ^ -1518563307;

                  while (true) {
                     switch (var9) {
                        case 1770353698:
                           return this.e(var6, var4);
                        case 1770353699:
                        default:
                           var9 = -1082240083;
                           var9 = rr.aZ(var9, 1701197250);
                           break;
                        case 1770353700:
                           kE.values();
                           dS.g(Double.longBitsToDouble(Long.parseUnsignedLong("bo1d5muvcg8ap", 32) ^ -8938055676848496295L));
                           return null;
                     }
                  }
               case -839423392:
                  break label79;
            }

            label78:
            while (true) {
               switch (var9) {
                  case 1911323214:
                     break label78;
                  case 1911323215:
                  default:
                     if (!var3.a) {
                        var9 = ((-2136468346) + 1420190404) / 3
                           ^ -2144819137;
                     } else {
                        var9 = Math.max(-538397640, 941444847) ^ 1240544447;
                     }
                     continue;
                  case 1911323216:
                     if ("installation_revoked".equals(var8)) {
                        var9 = 2069403846;
                        var9 = rr.bc(var9, 1160614501);
                     } else {
                        var9 = Math.max(
                              130561634 * 591079613
                                 ^ -1438845000,
                              -878941904
                           )
                           + (303233136);
                     }
                     continue;
                  case 1911323217:
                     var3.a = (boolean)(1);
                     var9 = 1088465568 - (-435703073) ^ -1758487138;
                     continue label85;
                  case 1911323218:
                     throw var10;
                  case 1911323219:
                     var3.b = (boolean)(1);
                     this.o = qM.a();
                     var9 = 1088465568;
                     var9 = rr.be(var9, -968426886);
                     continue label85;
                  case 1911323220:
               }

               if (!var3.b) {
                  var9 = (-1773355319) + -213033263 - (1481664136) + 1084408641;
               } else {
                  var9 = -1195765120;
                  var9 = rr.bd(var9, -2144082337);
               }
            }
         }

         bX.F(Long.parseUnsignedLong("5c7voajbu3j2p", 32) ^ 6205951854822673496L, 2, 1);
         return null;
      }
   }

   private ae d(String var1, String var2) throws GeneralSecurityException {
      qM var3 = this.o;
      me var4 = this.m.d();
      String var5 = nA.n(var1);
      String var6 = Long.toString(this.r.instant().getEpochSecond());
      String var7 = this.p.d();
      String var8 = rD.y(var3.f(), var5, var4.e(), var7, var2, var6, this.q);
      ae var9 = new ae();
      var9.a = var3.d();
      var9.b = var5;
      var9.c = var4.e();
      var9.d = var7;
      var9.e = var2;
      var9.f = var6;
      var9.g = this.q;
      var9.h = var3.h(var8);
      return var9;
   }

   private gS e(bL var1, String var2) throws lS {
      int var7 = (-93962383) / (9) + (77788231);

      while (true) {
         switch (var7) {
            case 67347966:
               fg.q(0);
               var7 = 1250798139 - 1100525579 - (517311607);
               break;
            case 67347967:
            default:
               if (var1.a != null) {
                  var7 = Math.max(1515667614, -1099764972) / (4)
                     - -2137611988
                     + -747345841
                     + -1701835077;
               } else {
                  var7 = 832613674;
                  var7 = rr.G(var7, -1651557334);
               }
               break;
            case 67347968:
               throw q(201, "Challenge response has no usable pollToken");
            case 67347969:
               Instant var3 = p(var1.g, 201);
               if (var1.b != null) {
                  var7 = (1858294618) / (16) + (1185548431);
               } else {
                  var7 = -1593307952;
                  var7 = rr.J(var7, 924690352);
               }

               while (true) {
                  int var10000;
                  switch (var7) {
                     case 1301691842:
                        throw null;
                     case 1301691843:
                        var10000 = 1;
                        var7 = (
                              Math.max(
                                    Math.max(1331935846, -1739680012) - (-364877457),
                                    121345631
                                 )
                                 ^ -1008260670
                           )
                           + (586809073);
                        break;
                     case 1301691844:
                     default:
                        if (var1.b) {
                           var7 = -1593307952 / 6 + -1639936574
                              ^ -1006980570;
                        } else {
                           var7 = 1166471984;
                           var7 = rr.K(var7, -1185835902);
                        }
                        continue;
                     case 1301691845:
                        var10000 = 0;
                        var7 = 1331935846;
                        var7 = rr.L(var7, 2078361562);
                  }

                  while (true) {
                     switch (var7) {
                        case -910264282:
                        default:
                           int var4 = var10000;
                           String var5 = null;
                           if (var4 != 0) {
                              var7 = 1013624155;
                              var7 = rr.N(var7, -261783390);
                              switch (var7) {
                                 case -1736896146:
                                    wa.a();
                                 case -1736896145:
                                 default:
                                    var5 = this.g(var1.c);
                                    var7 = 1340567938
                                          - -1306446650
                                          - (2025346915)
                                          + 254982872
                                          - 1586161451
                                       ^ -1408674073;
                              }
                           } else {
                              var7 = 1340567938;
                              var7 = rr.M(var7, -911098099);
                           }

                           while (true) {
                              String var24;
                              switch (var7) {
                                 case 2042425311:
                                    var24 = var1.f;
                                    var7 = 1873160927 + -2050677709 ^ 908766739;
                                    break;
                                 case 2042425312:
                                    gt.t(-1);
                                    FovBridge.fov(
                                       Float.intBitsToFloat(-1082130432),
                                       Float.intBitsToFloat(0),
                                       (boolean)(1)
                                    );
                                    return null;
                                 case 2042425313:
                                 default:
                                    if (var1.f != null) {
                                       var7 = -2011826691;
                                       var7 = rr.P(var7, 239258561);
                                    } else {
                                       var7 = 394403952;
                                       var7 = rr.O(var7, 1496155960);
                                    }
                                    continue;
                                 case 2042425314:
                                    var24 = null;
                                    var7 = (1873160927) + -2050677709 ^ 908766739;
                                    break;
                                 case 2042425315:
                                    if (k.matcher(var1.f).matches()) {
                                       var7 = ((694088217) * (-301586965) ^ 672340103)
                                             * (800808985)
                                          + (1172277516)
                                          - 1843723649;
                                    } else {
                                       var7 = (394403952) + (1012951734) ^ 710829252;
                                    }
                                    continue;
                              }

                              switch (var7) {
                                 case -1019092735:
                                 default:
                                    String var6 = var24;
                                    return new gS(var1.a, var1.d, var2, (boolean)var4, var5, var6, f(var1.e), var3);
                                 case -1019092734:
                                    throw null;
                              }
                           }
                        case -910264281:
                           PlayerTickMovementEvent.get();
                           var7 = -492225374;
                           var7 = rr.F(var7, -1050185690);
                     }
                  }
               }
            case 67347970:
               if (var1.d != null) {
                  var7 = (-1112116216 * 1773782023 + (1131384317)) / (10)
                     - (50163662);
               } else {
                  var7 = -186852926 * 1174099031 - 1974731502;
               }
               break;
            case 67347971:
               throw q(201, "Challenge response has no usable challengeId");
            case 67347972:
               if (!h.matcher(var1.d).matches()) {
                  var7 = -186852926 * 1174099031 - 1974731502;
               } else {
                  var7 = Math.max(Math.max(-1188335899, -1998441272), 663153508)
                     + -595805539;
               }
               break;
            case 67347973:
               if (!i.matcher(var1.a).matches()) {
                  var7 = 832613674;
                  var7 = rr.I(var7, 1789398371);
               } else {
                  var7 = 1289192410;
                  var7 = rr.H(var7, -361071392);
               }
         }
      }
   }

   private static gb f(gb var0) {
      int var1 = Math.max(-1925350215 / 14, 106152108)
         + (1075568303)
         + (-1590886288);

      while (true) {
         switch (var1) {
            case -409165884:
               if (var0.a >= (Long.parseUnsignedLong("74md1arl2brme", 32) ^ 8239794387918646990L)) {
                  var1 = (Math.max((-1434619626) - -717661274, -102667101) ^ 486528983)
                        * (-684826969)
                     + (216252186);
               } else {
                  var1 = Math.max((-1750144331) / 7, 1809163102)
                     + (718582751)
                     - -1358055560;
               }
               break;
            case -409165883:
               return null;
            case -409165882:
               if (var0.b > (Long.parseUnsignedLong("bg5co1bu0705v", 32) ^ -5182068623274704705L)) {
                  var1 = (1818908941) + 877546480 ^ 1193556788;
               } else {
                  var1 = -1750144331;
                  var1 = rr.U(var1, 1837957733);
               }
               break;
            case -409165881:
               return var0;
            case -409165880:
               fV.k(
                  false,
                  (boolean)((int)-705536643L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("crq1h3ubt44dl", 32) ^ 8221375131525714357L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("28an6ifvbeid2", 32) ^ -7220705529227163230L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a1jq8d5vu2dmf", 32) ^ -6971774080192006449L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cpmksh00uqtmm", 32) ^ -8289828906120415530L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5f6d35tr82u0a", 32) ^ 7523724076746110986L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ahgolusen81hf", 32) ^ -7551667999074941393L),
                  2,
                  0,
                  1
               );
            case -409165878:
               if (var0.a > (Long.parseUnsignedLong("dk14pfk1knl3v", 32) ^ -6486478125525619840L) - var0.b) {
                  var1 = -1750144331;
                  var1 = rr.W(var1, -275009827);
               } else {
                  var1 = 1983010156;
                  var1 = rr.V(var1, -1805758229);
               }
               break;
            case -409165879:
               if (var0.b <= (Long.parseUnsignedLong("qmc3ho1qhlrl", 32) ^ 961944641391351669L)) {
                  var1 = (154058020) + (-339449147) - (223774751);
               } else {
                  var1 = Math.max(-1750144331 / 7, 1809163102)
                     + (718582751)
                     - -1358055560;
               }
               break;
            case -409165877:
            default:
               if (var0 != null) {
                  var1 = (470427350) + -920960116 + (41366882);
               } else {
                  var1 = -1750144331;
                  var1 = rr.T(var1, -822287482);
               }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private String g(String var1) throws lS {
      int var4 = (-475539963)
            / (9)
            / (4)
            * 935075971
            * 2093002957
         + (1311961970);

      while (true) {
         switch (var4) {
            case 807487769:
               throw q(201, "Challenge response has no verification URL");
            case 807487771:
               NoRenderBridge.BannerRenderMode.values();
               vl.e(1, 8738);
            case 807487770:
               if (var1.isEmpty()) {
                  var4 = Math.max(565321521, 696314140)
                     - (1530538451)
                     - -1995301728
                     + (-353589648);
               } else {
                  var4 = 1807343347;
                  var4 = rr.y(var4, -933257186);
               }
               break;
            case 807487772:
               URISyntaxException var10000;
               label138: {
                  label137: {
                     URI var2;
                     URI var3;
                     label136: {
                        label135: {
                           try {
                              var2 = new URI(var1);
                              var3 = this.m.d().c();
                              if (!var2.isAbsolute()) {
                                 break label135;
                              }
                           } catch (URISyntaxException var12) {
                              var10000 = var12;
                              var4 = -565543199 + (-106971356) ^ -720517655;
                              switch (var4) {
                                 case 48757739:
                                    break label137;
                                 case 48757740:
                                 default:
                                    break label138;
                              }
                           }

                           var4 = 1443622170 * -1135070975
                              + -1247104022
                              + (-2080332144);
                           break label136;
                        }

                        var4 = ((-658040303) - (-1448181179))
                              / 8
                              / 12
                           + (1888201387);
                     }

                     label130:
                     while (true) {
                        switch (var4) {
                           case 1896432016:
                              label119: {
                                 try {
                                    if (h(var2, var3)) {
                                       break label119;
                                    }
                                 } catch (URISyntaxException var10) {
                                    var10000 = var10;
                                    var4 = -565543199 + (-106971356) ^ -720517655;
                                    switch (var4) {
                                       case 48757739:
                                          break label130;
                                       case 48757740:
                                       default:
                                          break label138;
                                    }
                                 }

                                 var4 = -658040303;
                                 var4 = rr.D(var4, -1883178801);
                                 break;
                              }

                              var4 = -2027630906 + (-551007413) ^ 390355846;
                              break;
                           case 1896432017:
                              label113: {
                                 try {
                                    if (var2.getRawFragment() != null) {
                                       break label113;
                                    }
                                 } catch (URISyntaxException var9) {
                                    var10000 = var9;
                                    var4 = -565543199 + (-106971356) ^ -720517655;
                                    switch (var4) {
                                       case 48757739:
                                          break label130;
                                       case 48757740:
                                       default:
                                          break label138;
                                    }
                                 }

                                 var4 = Math.max(
                                          (1033679133) - (-343744227) + (1826420603),
                                          -365788247
                                       )
                                       + (-711399015)
                                    ^ -826135340;
                                 break;
                              }

                              var4 = -658040303;
                              var4 = rr.B(var4, -309736685);
                              break;
                           case 1896432018:
                              bi.q(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(-1082130432));
                              jn.C(
                                 -1,
                                 1,
                                 -1,
                                 31,
                                 -46
                              );
                           case 1896432023:
                              try {
                                 var32 = var1;
                              } catch (URISyntaxException var6) {
                                 var10000 = var6;
                                 var4 = -565543199 + (-106971356) ^ -720517655;
                                 switch (var4) {
                                    case 48757739:
                                       break label130;
                                    case 48757740:
                                    default:
                                       break label138;
                                 }
                              }

                              var4 = -1616381635;
                              var4 = rr.E(var4, 813894277);
                              switch (var4) {
                                 case 32020340:
                                    return "1";
                                 case 32020341:
                                 default:
                                    return var32;
                              }
                           case 1896432019:
                              label107: {
                                 try {
                                    if (var2.getRawUserInfo() != null) {
                                       break label107;
                                    }
                                 } catch (URISyntaxException var8) {
                                    var10000 = var8;
                                    var4 = -565543199 + (-106971356) ^ -720517655;
                                    switch (var4) {
                                       case 48757739:
                                          break label130;
                                       case 48757740:
                                       default:
                                          break label138;
                                    }
                                 }

                                 var4 = Math.max(1355137709, -1234865663) - (-541294308);
                                 break;
                              }

                              var4 = (-658040303 - (-1448181179))
                                    / (8)
                                    / (12)
                                 + 1888201387;
                              break;
                           case 1896432020:
                           default:
                              label127: {
                                 try {
                                    if (var2.isOpaque()) {
                                       break label127;
                                    }
                                 } catch (URISyntaxException var11) {
                                    var10000 = var11;
                                    var4 = -565543199 + (-106971356) ^ -720517655;
                                    switch (var4) {
                                       case 48757739:
                                          break label130;
                                       case 48757740:
                                       default:
                                          break label138;
                                    }
                                 }

                                 var4 = 1458385298;
                                 var4 = rr.A(var4, -1493801410);
                                 break;
                              }

                              var4 = -658040303;
                              var4 = rr.z(var4, 1828976685);
                              break;
                           case 1896432021:
                              try {
                                 throw q(201, "Verification URL is not on the API origin");
                              } catch (URISyntaxException var5) {
                                 var10000 = var5;
                                 var4 = -565543199 + (-106971356) ^ -720517655;
                                 switch (var4) {
                                    case 48757739:
                                       break label130;
                                    case 48757740:
                                    default:
                                       break label138;
                                 }
                              }
                           case 1896432022:
                              label101: {
                                 try {
                                    if (!"/v1/verify".equals(var2.getPath())) {
                                       break label101;
                                    }
                                 } catch (URISyntaxException var7) {
                                    var10000 = var7;
                                    var4 = -565543199 + (-106971356) ^ -720517655;
                                    switch (var4) {
                                       case 48757739:
                                          break label130;
                                       case 48757740:
                                       default:
                                          break label138;
                                    }
                                 }

                                 var4 = -66358549;
                                 var4 = rr.C(var4, -1830665430);
                                 continue;
                              }

                              var4 = ((-658040303) - -1448181179)
                                    / 8
                                    / 12
                                 + 1888201387;
                        }
                     }
                  }

                  bt.c(0, 256, Float.intBitsToFloat(1073741824));
                  cg.o(
                     13,
                     Double.longBitsToDouble(Long.parseUnsignedLong("d6e1a774jvoh6", 32) ^ -1380306858111147482L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7reu4kq68c6g5", 32) ^ 4777128049357756933L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("2lni8v8oq5mmm", 32) ^ -7692630874090448170L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("43o8i76kj65dm", 32) ^ -139310074610641482L)
                  );
               }

               URISyntaxException var13 = var10000;
               throw new lS("Verification URL is malformed", 201, "invalid_response", null, var13);
            case 807487773:
            default:
               if (var1 != null) {
                  var4 = Math.max((369946878) - 428621460, 1387691632)
                     ^ 1654077290;
               } else {
                  var4 = 565321521;
                  var4 = rr.x(var4, 811847500);
               }
         }
      }
   }

   private static boolean h(URI var0, URI var1) {
      int var6 = -718554096;
      var6 = rr.bo(var6, -1505524667);
      String var2;
      String var3;
      String var4;
      String var5;
      switch (var6) {
         case 1058864856:
            gc.f(
               Double.longBitsToDouble(Long.parseUnsignedLong("fo0pkdsnvclvq", 32) ^ 4896314872032548858L),
               Double.longBitsToDouble(Long.parseUnsignedLong("e99bd7agj6r5p", 32) ^ -2646589107430265671L),
               Double.longBitsToDouble(Long.parseUnsignedLong("54sk2lv0rrdk7", 32) ^ 5940954549836428935L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bphrgridgt833", 32) ^ -224774413595271069L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bknl5e217s0f3", 32) ^ -430193336746376733L)
            );
            SchematicWork.values();
         case 1058864857:
         default:
            var2 = var0.getScheme();
            var3 = var1.getScheme();
            var4 = var0.getHost();
            var5 = var1.getHost();
            if (var2 != null) {
               var6 = -534947015;
               var6 = rr.bg(var6, 1604591016);
            } else {
               var6 = (
                        Math.max(882551274, 1240456839) * (1254447071)
                           + 1236860015
                     )
                     * -2136168773
                  + (-592737242);
            }
      }

      while (true) {
         int var10000;
         switch (var6) {
            case 126679288:
               if (var4.equalsIgnoreCase(var5)) {
                  var6 = 13247004
                     + -1780302639
                     + -2025258254
                     - 1048612877
                     - (-672638759);
               } else {
                  var6 = Math.max(
                        ((-2045041166) + (1933641955)) * 1463535177 ^ 1685938889,
                        1204010763
                     )
                     - 1077331467;
               }
               continue;
            case 126679289:
               if (i(var0) == i(var1)) {
                  var6 = ((458142835) - 213311473 ^ 703139096)
                     - -166402821
                     + 882515574
                     + -1584863771;
               } else {
                  var6 = -2045041166;
                  var6 = rr.bm(var6, -399261637);
               }
               continue;
            case 126679290:
               var10000 = 1;
               var6 = (-1251547423) - (36379544) - -267292613 + -1150599801;
               break;
            case 126679291:
               return (boolean)(1);
            case 126679292:
            default:
               if (var3 != null) {
                  var6 = -917694287;
                  var6 = rr.bh(var6, -455249564);
               } else {
                  var6 = (
                           Math.max(882551274, 1240456839) * (1254447071)
                              + (1236860015)
                        )
                        * (-2136168773)
                     + (-592737242);
               }
               continue;
            case 126679293:
               if (var2.equalsIgnoreCase(var3)) {
                  var6 = (1833962810) - -876339294 + 1711344480;
               } else {
                  var6 = -2045041166;
                  var6 = rr.bl(var6, -1546003470);
               }
               continue;
            case 126679294:
               return (boolean)((int)-1294024457L ^ true);
            case 126679295:
               if (var5 == null) {
                  var6 = 882551274;
                  var6 = rr.bk(var6, 187017566);
               } else {
                  var6 = 1422811176;
                  var6 = rr.bj(var6, -1252240926);
               }
               continue;
            case 126679296:
               var10000 = 0;
               var6 = -1251547423;
               var6 = rr.bn(var6, -1309456289);
               break;
            case 126679297:
               if (var4 != null) {
                  var6 = -287858680;
                  var6 = rr.bi(var6, 1891294044);
               } else {
                  var6 = (Math.max(882551274, 1240456839) * (1254447071) + (1236860015))
                        * (-2136168773)
                     + (-592737242);
               }
               continue;
         }

         while (true) {
            switch (var6) {
               case 2123733141:
               default:
                  return (boolean)var10000;
               case 2123733142:
                  cB.d(
                     Double.longBitsToDouble(Long.parseUnsignedLong("c6kpr0g1jamlj", 32) ^ -8983771943254271309L),
                     12,
                     Double.longBitsToDouble(Long.parseUnsignedLong("6lbhjscm3q9l7", 32) ^ 7687138664760813223L)
                  );
                  var6 = Math.max(-1027385440, -2032710134)
                     + -242937430
                     + 162489622;
            }
         }
      }
   }

   private static int i(URI var0) {
      int var1 = -1565095422;
      var1 = rr.aE(var1, 963346046);

      while (true) {
         int var10000;
         switch (var1) {
            case 1659078350:
               var10000 = 443;
               var1 = 631862589;
               var1 = rr.aB(var1, 1348441725);
               break;
            case 1659078351:
               var10000 = 80;
               var1 = Math.max(631862589, 750165213) - -412940780;
               break;
            case 1659078352:
            default:
               if (var0.getPort() >= 0) {
                  var1 = Math.max(Math.max(1567084268 / 10, 1803009844), -1137208262)
                     ^ 160709093;
               } else {
                  var1 = -1103232659;
                  var1 = rr.ay(var1, 2114310183);
               }
               continue;
            case 1659078353:
               return var0.getPort();
            case 1659078354:
               var10000 = -1;
               var1 = Math.max(631862589, 750165213) - (-412940780);
               break;
            case 1659078355:
               if ("https".equalsIgnoreCase(var0.getScheme())) {
                  var1 = -9160866;
                  var1 = rr.aA(var1, -769002530);
               } else {
                  var1 = 1487808864;
                  var1 = rr.az(var1, 211419066);
               }
               continue;
            case 1659078356:
               return 0;
            case 1659078357:
               if ("http".equalsIgnoreCase(var0.getScheme())) {
                  var1 = -415914438;
                  var1 = rr.aD(var1, 1226380239);
               } else {
                  var1 = 181797056;
                  var1 = rr.aC(var1, -39355822);
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case 1163105992:
                  eH.x(Long.parseUnsignedLong("16810192sfs6", 32) ^ -43066772327120775L, Long.parseUnsignedLong("3ki0bkmatvd5o", 32) ^ 4199619458334963536L);
                  ub.values();
                  var1 = 1897462830;
                  var1 = rr.ax(var1, 1354988892);
                  break;
               case 1163105993:
               default:
                  return var10000;
            }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private ka j(gS var1, BooleanSupplier var2) throws lS, InterruptedException {
      int var8 = ((294105648) + -2771763) * (194804521) - (72628790)
         ^ -2035245690;
      switch (var8) {
         case -1007137079:
         default:
            Instant var3 = var1.h();
            int var4 = 0;
            var8 = 1594948883 / 7 - (-89678784);

            label331:
            while (true) {
               switch (var8) {
                  case 317528623:
                     nq.d(256);
                     gt.i(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1073741824));
                     break;
                  case 317528624:
                  default:
                     s(var2);
                     var8 = 1867782683
                           - (-1237181512)
                           + 724057197
                           + (435309365)
                           + (473825860)
                        ^ 143102584;
                     continue;
                  case 317528625:
               }

               ka var74;
               label347: {
                  label336: {
                     label324: {
                        eP var5;
                        label323: {
                           label322: {
                              try {
                                 var5 = this.m.f(var1.a(), var1.b());
                                 var4 = 0;
                                 if (var5.a == null) {
                                    break label322;
                                 }
                              } catch (lS var27) {
                                 var10000 = var27;
                                 var8 = Math.max(-1012924842, -301646563) * 1386931605
                                       - -2013591601
                                       + 1057795773
                                    ^ -1601259377;
                                 switch (var8) {
                                    case 1871024448:
                                    default:
                                       break label324;
                                    case 1871024449:
                                       throw null;
                                 }
                              }

                              var8 = (233501490 * (-1878587129) + (1492999930)) * 1694973429
                                 ^ 1388855140
                                 ^ -691280626;
                              break label323;
                           }

                           var8 = -201886006;
                           var8 = rr.aG(var8, 657806871);
                        }

                        label317:
                        while (true) {
                           switch (var8) {
                              case -888576691:
                                 try {
                                    throw q(200, "Poll response has no status");
                                 } catch (lS var11) {
                                    var10000 = var11;
                                    var8 = Math.max(-1012924842, -301646563) * 1386931605
                                          - -2013591601
                                          + 1057795773
                                       ^ -1601259377;
                                    switch (var8) {
                                       case 1871024448:
                                       default:
                                          break label317;
                                       case 1871024449:
                                          throw null;
                                    }
                                 }
                              case -888576690:
                                 iC.i(
                                    4,
                                    -1,
                                    1,
                                    9,
                                    10,
                                    2
                                 );
                                 as.j(
                                    (boolean)(1),
                                    2,
                                    12,
                                    (boolean)((int)1440818370L ^ true),
                                    (boolean)((int)-1227790056L ^ true),
                                    (boolean)((int)-1046384581L ^ true),
                                    (boolean)((int)-327112988L ^ true),
                                    1,
                                    true,
                                    2,
                                    (boolean)(1),
                                    (boolean)(1),
                                    (boolean)((int)-17339883L ^ true),
                                    (boolean)((int)-191273609L ^ true),
                                    (boolean)((int)-342917676L ^ true),
                                    (boolean)((int)-1278409327L ^ true)
                                 );
                                 var8 = 1128685968;
                                 var8 = rr.aF(var8, -981840040);
                                 continue;
                              case -888576689:
                                 try {
                                    throw q(200, "Poll response is for another challenge");
                                 } catch (lS var10) {
                                    var10000 = var10;
                                    var8 = Math.max(-1012924842, -301646563) * 1386931605
                                          - -2013591601
                                          + 1057795773
                                       ^ -1601259377;
                                    switch (var8) {
                                       case 1871024448:
                                       default:
                                          break label317;
                                       case 1871024449:
                                          throw null;
                                    }
                                 }
                              case -888576688:
                                 label306: {
                                    try {
                                       if (var5.b != null) {
                                          break label306;
                                       }
                                    } catch (lS var25) {
                                       var10000 = var25;
                                       var8 = Math.max(-1012924842, -301646563) * 1386931605
                                             - -2013591601
                                             + 1057795773
                                          ^ -1601259377;
                                       switch (var8) {
                                          case 1871024448:
                                          default:
                                             break label317;
                                          case 1871024449:
                                             throw null;
                                       }
                                    }

                                    var8 = 1074565192;
                                    var8 = rr.aI(var8, 336673355);
                                    continue;
                                 }

                                 var8 = -639186354;
                                 var8 = rr.aH(var8, 2046552144);
                                 continue;
                              case -888576687:
                                 String var6;
                                 int var7;
                                 label299: {
                                    label298: {
                                       label297: {
                                          label296: {
                                             label295: {
                                                try {
                                                   var6 = var5.b;
                                                   var7 = -1;
                                                   switch (var6.hashCode()) {
                                                      case -1402931637:
                                                         break label298;
                                                      case -1309235419:
                                                         break label297;
                                                      case -780218565:
                                                         break label296;
                                                      case -682587753:
                                                         break label295;
                                                   }
                                                } catch (lS var24) {
                                                   var10000 = var24;
                                                   var8 = Math.max(-1012924842, -301646563)
                                                            * 1386931605
                                                         - -2013591601
                                                         + 1057795773
                                                      ^ -1601259377;
                                                   switch (var8) {
                                                      case 1871024448:
                                                      default:
                                                         break label317;
                                                      case 1871024449:
                                                         throw null;
                                                   }
                                                }

                                                var8 = 1186933989;
                                                var8 = rr.aM(var8, -1931415512);
                                                break label299;
                                             }

                                             var8 = -185720602;
                                             var8 = rr.aL(var8, -1313100830);
                                             break label299;
                                          }

                                          var8 = 1520938534;
                                          var8 = rr.aK(var8, -1598026257);
                                          break label299;
                                       }

                                       var8 = -738107752;
                                       var8 = rr.aJ(var8, 407810890);
                                       break label299;
                                    }

                                    var8 = Math.max(815850577, -403081050) / (7)
                                       - (950282126);
                                 }

                                 while (true) {
                                    switch (var8) {
                                       case -833732057:
                                          try {
                                             var74 = ka.b;
                                          } catch (lS var13) {
                                             var10000 = var13;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }

                                          var8 = 1372191793;
                                          var8 = rr.aV(var8, -18157138);
                                          break label347;
                                       case -833732056:
                                          try {
                                             var7 = 2;
                                          } catch (lS var16) {
                                             var10000 = var16;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }

                                          var8 = (1186933989 * 1430847027 ^ 1742822417)
                                             + (-1234843996);
                                          break;
                                       case -833732055:
                                          try {
                                             var7 = 3;
                                          } catch (lS var15) {
                                             var10000 = var15;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }

                                          var8 = 1186933989;
                                          var8 = rr.aR(var8, 550151488);
                                          break;
                                       case -833732054:
                                          var8 = 1794490361;
                                          var8 = rr.aW(var8, 1354442028);
                                          break label336;
                                       case -833732053:
                                          label269: {
                                             try {
                                                if (!var6.equals("pending")) {
                                                   break label269;
                                                }
                                             } catch (lS var22) {
                                                var10000 = var22;
                                                var8 = Math.max(-1012924842, -301646563)
                                                         * 1386931605
                                                      - -2013591601
                                                      + 1057795773
                                                   ^ -1601259377;
                                                switch (var8) {
                                                   case 1871024448:
                                                   default:
                                                      break label317;
                                                   case 1871024449:
                                                      throw null;
                                                }
                                             }

                                             var8 = (Math.max(1323014220, -1013708033) ^ 739250220)
                                                   + 408652683
                                                   + (-1620378639)
                                                ^ -723759627;
                                             break;
                                          }

                                          var8 = (1186933989 * 1430847027 ^ 1742822417)
                                             + (-1234843996);
                                          break;
                                       case -833732052:
                                          try {
                                             var7 = 0;
                                          } catch (lS var18) {
                                             var10000 = var18;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }

                                          var8 = ((1186933989) * 1430847027 ^ 1742822417)
                                             + (-1234843996);
                                          break;
                                       case -833732051:
                                          lN.h(0, 16);
                                          hD.f(0);
                                       case -833732046:
                                          label263: {
                                             label262: {
                                                label261: {
                                                   label260: {
                                                      try {
                                                         switch (var7) {
                                                            case 0:
                                                               break label263;
                                                            case 1:
                                                               break label262;
                                                            case 2:
                                                               break label261;
                                                            case 3:
                                                               break label260;
                                                         }
                                                      } catch (lS var21) {
                                                         var10000 = var21;
                                                         var8 = Math.max(-1012924842, -301646563)
                                                                  * 1386931605
                                                               - -2013591601
                                                               + 1057795773
                                                            ^ -1601259377;
                                                         switch (var8) {
                                                            case 1871024448:
                                                            default:
                                                               break label317;
                                                            case 1871024449:
                                                               throw null;
                                                         }
                                                      }

                                                      var8 = -402027134 + 1465220969
                                                         ^ -250523964;
                                                      break;
                                                   }

                                                   var8 = 1854110060;
                                                   var8 = rr.aU(var8, 775157069);
                                                   break;
                                                }

                                                var8 = -1093317438;
                                                var8 = rr.aT(var8, 1783017309);
                                                break;
                                             }

                                             var8 = -1093317438;
                                             var8 = rr.aS(var8, 2066132546);
                                             break;
                                          }

                                          var8 = ((1827197265) - 881104130 - (1703341088))
                                                * -1185801861
                                             + (991306907);
                                          break;
                                       case -833732050:
                                          label245: {
                                             try {
                                                if (!var6.equals("redeemed")) {
                                                   break label245;
                                                }
                                             } catch (lS var20) {
                                                var10000 = var20;
                                                var8 = Math.max(-1012924842, -301646563)
                                                         * 1386931605
                                                      - -2013591601
                                                      + 1057795773
                                                   ^ -1601259377;
                                                switch (var8) {
                                                   case 1871024448:
                                                   default:
                                                      break label317;
                                                   case 1871024449:
                                                      throw null;
                                                }
                                             }

                                             var8 = 1110226195;
                                             var8 = rr.aQ(var8, -946096151);
                                             break;
                                          }

                                          var8 = ((1186933989) * (1430847027) ^ 1742822417)
                                             + (-1234843996);
                                          break;
                                       case -833732049:
                                          try {
                                             throw q(200, "Poll response has an unknown status");
                                          } catch (lS var9) {
                                             var10000 = var9;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }
                                       case -833732048:
                                          try {
                                             var74 = ka.a;
                                          } catch (lS var12) {
                                             var10000 = var12;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }

                                          var8 = (341020062 + (-2088526670) ^ -148576814)
                                             - (1539718869)
                                             + 7090329;
                                          break label347;
                                       case -833732047:
                                          try {
                                             var7 = 1;
                                          } catch (lS var17) {
                                             var10000 = var17;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }

                                          var8 = 1186933989;
                                          var8 = rr.aP(var8, 438982533);
                                          break;
                                       case -833732045:
                                          label239: {
                                             try {
                                                if (!var6.equals("expired")) {
                                                   break label239;
                                                }
                                             } catch (lS var19) {
                                                var10000 = var19;
                                                var8 = Math.max(-1012924842, -301646563)
                                                         * 1386931605
                                                      - -2013591601
                                                      + 1057795773
                                                   ^ -1601259377;
                                                switch (var8) {
                                                   case 1871024448:
                                                   default:
                                                      break label317;
                                                   case 1871024449:
                                                      throw null;
                                                }
                                             }

                                             var8 = 924933576 + (-1758665623);
                                             break;
                                          }

                                          var8 = 1186933989;
                                          var8 = rr.aO(var8, -1698357114);
                                          break;
                                       case -833732044:
                                       default:
                                          label278: {
                                             try {
                                                if (!var6.equals("completed")) {
                                                   break label278;
                                                }
                                             } catch (lS var23) {
                                                var10000 = var23;
                                                var8 = Math.max(-1012924842, -301646563)
                                                         * 1386931605
                                                      - -2013591601
                                                      + 1057795773
                                                   ^ -1601259377;
                                                switch (var8) {
                                                   case 1871024448:
                                                   default:
                                                      break label317;
                                                   case 1871024449:
                                                      throw null;
                                                }
                                             }

                                             var8 = Math.max(
                                                   -772098301 * (-1893827827),
                                                   -966642139
                                                )
                                                + -1890941435;
                                             break;
                                          }

                                          var8 = 1186933989;
                                          var8 = rr.aN(var8, 1686116991);
                                          break;
                                       case -833732043:
                                          try {
                                             var3 = k(var3, var5.c);
                                          } catch (lS var14) {
                                             var10000 = var14;
                                             var8 = Math.max(-1012924842, -301646563) * 1386931605
                                                   - -2013591601
                                                   + 1057795773
                                                ^ -1601259377;
                                             switch (var8) {
                                                case 1871024448:
                                                default:
                                                   break label317;
                                                case 1871024449:
                                                   throw null;
                                             }
                                          }

                                          var8 = -2093613718 - -711625367 + 548256297;
                                    }
                                 }
                              case -888576686:
                           }

                           label314: {
                              try {
                                 if (var5.a.equals(var1.a())) {
                                    break label314;
                                 }
                              } catch (lS var26) {
                                 var10000 = var26;
                                 var8 = Math.max(-1012924842, -301646563) * 1386931605
                                       - -2013591601
                                       + 1057795773
                                    ^ -1601259377;
                                 switch (var8) {
                                    case 1871024448:
                                    default:
                                       break label317;
                                    case 1871024449:
                                       throw null;
                                 }
                              }

                              var8 = 562549795
                                 + (894972984)
                                 + (1699032826)
                                 - -249835002;
                              continue;
                           }

                           var8 = -1418535278 + 529958590;
                        }
                     }

                     lS var28 = var10000;
                     if (l(var28)) {
                        var8 = (Math.max(1452308834, -618712384) - (-1764442398)) * (923110861) / 8
                           ^ 225672046;
                     } else {
                        var8 = (Math.max(1393566132, 872215848) ^ 812528945)
                           - 1417360392;
                     }

                     label146:
                     while (true) {
                        switch (var8) {
                           case 251846781:
                              throw var28;
                           case 251846782:
                           default:
                              if (++var4 <= 3) {
                                 var8 = 1794490361;
                                 var8 = rr.aX(var8, 440836805);
                                 break label146;
                              }

                              var8 = (Math.max(1393566132, 872215848) ^ 812528945)
                                 - 1417360392;
                              break;
                           case 251846783:
                              throw null;
                        }
                     }
                  }

                  while (true) {
                     switch (var8) {
                        case -567494298:
                           return ka.b;
                        case -567494297:
                           t(this.m.d().i(), var2);
                           var8 = 1594948883 / 7 - -89678784;
                           continue label331;
                        case -567494296:
                           throw null;
                        case -567494295:
                        default:
                           if (!this.r.instant().isBefore(var3)) {
                              var8 = -946850901;
                              var8 = rr.aY(var8, -1681381096);
                           } else {
                              var8 = (
                                    Math.max((1656081013) + (-1770762967), -2115612439)
                                          - (-989571244)
                                       ^ -1073467963
                                 )
                                 + (-368391208);
                           }
                     }
                  }
               }

               switch (var8) {
                  case 93962566:
                  default:
                     return var74;
                  case 93962567:
                     return null;
                  case 93962568:
                     return var74;
               }
            }
         case -1007137078:
            throw null;
      }
   }

   private static Instant k(Instant var0, String var1) {
      int var3 = (-2044910168) + (-358953171) + 165174810;

      while (true) {
         switch (var3) {
            case 2056278766:
               Instant var10000;
               try {
                  var10000 = Instant.parse(var1);
               } catch (DateTimeParseException var4) {
                  var3 = Math.max(
                        1111274898 - (868487945) + -604891374, 1891946293
                     )
                     + (-1611135317);
                  switch (var3) {
                     case 280810975:
                        iD.c(1, (boolean)((int)112786518L ^ true), 4, 2);
                        return null;
                     case 280810976:
                     default:
                        return var0;
                  }
               }

               var3 = 365816017;
               var3 = rr.aw(var3, 1235095880);
               switch (var3) {
                  case 1912834368:
                     return null;
                  case 1912834369:
                  default:
                     return var10000;
               }
            case 2056278767:
            default:
               if (var1 == null) {
                  var3 = 1131498439;
                  var3 = rr.av(var3, 250513528);
               } else {
                  var3 = 634955794;
                  var3 = rr.au(var3, -254494366);
               }
               break;
            case 2056278768:
               return var0;
            case 2056278769:
               bY.j(Double.longBitsToDouble(Long.parseUnsignedLong("dbqqlr7pu3tdc", 32) ^ -7643921547943348820L));
               iu.E(Double.longBitsToDouble(Long.parseUnsignedLong("8fps5tirki9pn", 32) ^ -4042114888807930057L));
               var3 = -1332692249;
               var3 = rr.at(var3, 1620318593);
         }
      }
   }

   private static boolean l(lS var0) {
      int var2 = -1958672441;
      var2 = rr.q(var2, 2056939933);
      int var1;

      var2 = switch (var2) {
         case 458730370 -> throw null;
         default -> {
            var1 = var0.b();
            if (!var0.e()) {
               var2 = -837614489;
               yield rr.j(var2, 56757961);
            } else {
               yield (-741390798) / 16 - (1416958895);
            }
         }
      };

      while (true) {
         int var10000;
         switch (var2) {
            case -1463295821:
               if (var1 != (502)) {
                  var2 = 1966085763;
                  var2 = rr.m(var2, 317760711);
               } else {
                  var2 = -741390798;
                  var2 = rr.l(var2, 477045639);
               }
               continue;
            case -1463295820:
               if (var1 != 503) {
                  var2 = -1682599379;
                  var2 = rr.n(var2, -1395371180);
               } else {
                  var2 = (-741390798) / (16) - (1416958895);
               }
               continue;
            case -1463295819:
               var10000 = 1;
               var2 = Math.max((-1835861897) + -553443841, 25554953)
                     / (16)
                  + (-1262545907)
                  - 1955326759;
               break;
            case -1463295818:
            default:
               if (var1 != 429) {
                  var2 = Math.max((693938624) * 100297941, 166419178)
                        / (16)
                     + -1473697019;
               } else {
                  var2 = -741390798;
                  var2 = rr.k(var2, -430110484);
               }
               continue;
            case -1463295817:
               if (var1 == (504)) {
                  var2 = -741390798 / 16 - (1416958895);
               } else {
                  var2 = 406935248;
                  var2 = rr.o(var2, -1429416847);
               }
               continue;
            case -1463295816:
               var10000 = 0;
               var2 = -1835861897;
               var2 = rr.p(var2, -1717426033);
               break;
            case -1463295815:
               return ct.a();
         }

         switch (var2) {
            case 1196198478:
               rp.l(
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)((int)2058861705L ^ true),
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)1062109385L ^ true),
                  (boolean)((int)-239461370L ^ true),
                  (boolean)((int)720775236L ^ true),
                  (boolean)((int)-538634761L ^ true),
                  (boolean)(1),
                  (boolean)(1)
               );
               iO.q(
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1082130432)
               );
            case 1196198477:
            default:
               return (boolean)var10000;
         }
      }
   }

   private jq m(gS var1, String var2) throws lS, GeneralSecurityException {
      int var13 = Math.max(1552373784 ^ -858473400, -1359031991) ^ -151158340;
      qM var3;
      String var5;
      wi var10;
      switch (var13) {
         case 1476612341:
         default:
            var3 = this.o;
            String var4 = this.n(var1);
            var5 = dk.e();
            String var6 = Long.toString(this.r.instant().getEpochSecond());
            String var7 = rD.x(dk.h((boolean)(0)));
            String var8 = rD.A(var1.a(), var1.b(), var1.c(), var4, var5, var6, this.q, var7);
            qt var9 = new qt();
            var9.a = var1.b();
            var9.b = var1.c();
            var9.c = var4;
            var9.d = var5;
            var9.e = var6;
            var9.f = this.q;
            var9.g = var7;
            var9.h = var3.h(var8);
            var10 = this.m.g(var1.a(), var9);
            if (var7 != null) {
               var13 = (891016227 - 767318430 ^ -1523377589) / 15
                  + (-1394532367)
                  + (404519165);
            } else {
               var13 = ((-566573810) - -1077355021 + (935304276) ^ 146597628)
                     - (-1705509608)
                  ^ 2062935594;
            }
            break;
         case 1476612342:
            jA.k(10);
            FullbrightBridge.gamma();
            return null;
      }

      while (true) {
         switch (var13) {
            case -1094676912:
               if (var10.a.isEmpty()) {
                  var13 = 977616446;
                  var13 = rr.t(var13, -327569825);
               } else {
                  var13 = -2040249985 / (13) + (-1140301148) - -202566546;
               }
               break;
            case -1094676911:
               if (var10.a != null) {
                  var13 = 227201793;
                  var13 = rr.s(var13, -809530547);
               } else {
                  var13 = 977616446;
                  var13 = rr.r(var13, 868722034);
               }
               break;
            case -1094676910:
            default:
               dk.h((boolean)(1));
               var13 = (-566573810 - -1077355021 + (935304276) ^ 146597628)
                     - (-1705509608)
                  ^ 2062935594;
               break;
            case -1094676909:
               throw new GeneralSecurityException("Redeem response has no access token");
            case -1094676908:
               eX var11 = new eX(var3.f(), this.p.d(), var2, null, this.r.instant().getEpochSecond(), var5);
               a var12 = this.n.a(var10, var11);
               return new jq(var10.a, var12, var2);
            case -1094676907:
               throw null;
         }
      }
   }

   private String n(gS var1) throws GeneralSecurityException {
      int var4 = 580495280;
      var4 = rr.as(var4, 2052057808);
      gb var2;
      switch (var4) {
         case 474399753:
            return "null";
         case 474399754:
         default:
            var2 = var1.g();
            if (var2 != null) {
               var4 = -1616287114;
               var4 = rr.ap(var4, -257747541);
            } else {
               var4 = (-2121166335) - (-385410589) ^ 546691973;
            }
      }

      while (true) {
         switch (var4) {
            case -1205886053:
               return null;
            case -1205886052:
               String var10000;
               try {
                  var10000 = this.p.f(var1.a(), var2.a, var2.b);
               } catch (IOException var5) {
                  var4 = 771004074;
                  var4 = rr.ar(var4, 1566767652);
                  switch (var4) {
                     case -1612344706:
                        pK.k(2, Float.intBitsToFloat(-1090519040));
                        x.e(-1, (boolean)((int)651945550L ^ true), -1);
                     case -1612344705:
                  }

                  throw new GeneralSecurityException("Loader proof could not be computed", var5);
               }

               var4 = Math.max((2058322908) * -1345577097 / (15), 961197744)
                  + (-1556207829)
                  + -432931789;
               switch (var4) {
                  case -1027941874:
                  default:
                     return var10000;
                  case -1027941873:
                     throw null;
               }
            case -1205886051:
            default:
               if (this.p.e()) {
                  var4 = -2121166335;
                  var4 = rr.aq(var4, 1680484150);
               } else {
                  var4 = Math.max(-1016254784, 484489330)
                     + (-936313495)
                     - 754061887;
               }
               break;
            case -1205886050:
               return "null";
         }
      }
   }

   private static boolean o(lS var0) {
      int var2 = 426848161;
      var2 = rr.e(var2, 1849548164);
      String var1;

      var2 = switch (var2) {
         case -209692971 -> throw null;
         default -> {
            var1 = var0.c();
            if (!"challenge_not_found".equals(var1)) {
               yield -1604210166 ^ 1364909782 ^ -929401235;
            } else {
               var2 = -772118383;
               yield rr.a(var2, -464376456);
            }
         }
      };

      while (true) {
         int var10000;
         switch (var2) {
            case 966859441:
            default:
               if ("challenge_not_redeemable".equals(var1)) {
                  var2 = -772118383;
                  var2 = rr.c(var2, 1147196687);
               } else {
                  var2 = -1617925833;
                  var2 = rr.b(var2, -1741646331);
               }
               continue;
            case 966859442:
               var10000 = 1;
               var2 = 247281235 + 1110943229 ^ -849420401;
               break;
            case 966859443:
               jT.i(12069, 1, 1);
               return (boolean)ua.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("589bcb4qpgmft", 32) ^ -1453136174350050819L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3l20772m0repb", 32) ^ 4217628991018613547L)
               );
            case 966859444:
               var10000 = 0;
               var2 = 247281235;
               var2 = rr.d(var2, -2139589720);
         }

         while (true) {
            switch (var2) {
               case -1649802273:
               default:
                  return (boolean)var10000;
               case -1649802272:
                  jn.d(7, 1000);
                  ki.b(Float.intBitsToFloat(1092616192));
                  var2 = ((-109785602) / (9) - -1185810787)
                        / (9)
                     + 1397678431;
            }
         }
      }
   }

   private static Instant p(String var0, int var1) throws lS {
      int var3 = 1211580642 - -2114700985 + 390390061 - 51828345
         ^ 68105107;

      while (true) {
         switch (var3) {
            case -562159141:
               throw q(var1, "Challenge response has no expiresAt");
            case -562159140:
            default:
               if (var0 == null) {
                  var3 = 1120075501;
                  var3 = rr.R(var3, 1251091928);
               } else {
                  var3 = -1903042349;
                  var3 = rr.Q(var3, 1971953183);
               }
               break;
            case -562159139:
               Instant var10000;
               try {
                  var10000 = Instant.parse(var0);
               } catch (DateTimeParseException var4) {
                  var3 = 813707926;
                  var3 = rr.S(var3, 1482076597);
                  switch (var3) {
                     case -1500552439:
                     default:
                        throw new lS("Challenge response expiresAt is malformed", var1, "invalid_response", null, var4);
                     case -1500552438:
                        throw null;
                  }
               }

               var3 = (-1263313069) / (6) * -1473765493 ^ -1342362771;
               switch (var3) {
                  case -701835658:
                     return null;
                  case -701835657:
                  default:
                     return var10000;
               }
            case -562159138:
               throw null;
         }
      }
   }

   private static lS q(int var0, String var1) {
      return new lS(var1, var0, "invalid_response", null, null);
   }

   private static lS r() {
      return new lS("The challenge expired before it was completed", -1, "challenge_expired", null, null);
   }

   private static void s(BooleanSupplier var0) throws InterruptedException {
      int var1 = -1511422062;
      var1 = rr.i(var1, 1606129295);

      while (true) {
         switch (var1) {
            case -732534781:
               throw new InterruptedException("interrupted");
            case -732534780:
               return;
            case -732534779:
               if (var0.getAsBoolean()) {
                  var1 = 388769044;
                  var1 = rr.h(var1, 519061857);
               } else {
                  var1 = 1039661755;
                  var1 = rr.g(var1, 2042034619);
               }
               break;
            case -732534778:
               return;
            case -732534777:
            default:
               if (Thread.currentThread().isInterrupted()) {
                  var1 = Math.max((-480108332) / (3), -2054945973)
                     - (952554976)
                     + (-1815886264)
                     - 2099024727;
               } else {
                  var1 = -115534819;
                  var1 = rr.f(var1, -848037526);
               }
               break;
            case -732534776:
               throw new InterruptedException("cancelled");
         }
      }
   }

   private static void t(Duration var0, BooleanSupplier var1) throws InterruptedException {
      int var6 = ((-1179825095) / (3) ^ -1857580166) + -745031582;
      switch (var6) {
         case 1298154101:
         default:
            long var2 = Math.max(Long.parseUnsignedLong("ajgud19dhkvfm", 32) ^ -6213897616479322634L, var0.toMillis());
            var6 = -1022988571;
            var6 = rr.u(var6, 1186666755);

            while (true) {
               switch (var6) {
                  case 1895066913:
                     return;
                  case 1895066914:
                     qD.values();
                     return;
                  case 1895066915:
                     long var4 = Math.min(var2, g.toMillis());
                     Thread.sleep(var4);
                     var2 -= var4;
                     s(var1);
                     var6 = (-1022988571) / (10) + (-831582208)
                        ^ -1197312461;
                     break;
                  case 1895066916:
                  default:
                     if (var2 > (Long.parseUnsignedLong("fu7ej0ivqqvtl", 32) ^ -63662802364170315L)) {
                        var6 = 62283209;
                        var6 = rr.w(var6, 1334761176);
                     } else {
                        var6 = -723029766;
                        var6 = rr.v(var6, -1064582738);
                     }
               }
            }
         case 1298154102:
            throw null;
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ӧۼԑҼ݊لԗЬڍՀֱ", var10000, 0, 1, 1651211482);
      _s = var10000;
      l = _"api";
}

}
