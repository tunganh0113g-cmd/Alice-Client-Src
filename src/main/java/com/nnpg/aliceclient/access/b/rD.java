package com.nnpg.aliceclient.access.b;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.render.Projection;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Builder;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest.BodyPublishers;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.OptionalLong;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

public final class rD {
   private static final gi a = new gi() {};
   private static final AtomicLong b = new AtomicLong();
   public static final int c = 32768;
   public static final Pattern d = Pattern.compile("^[0-9a-f]{32}$");
   public static final Pattern e = Pattern.compile("^[A-Za-z0-9_-]{144}$");
   private static final String f;
   private static final Gson g = new GsonBuilder().disableHtmlEscaping().create();
   private static final Pattern h = Pattern.compile("[A-Za-z0-9_]{1,64}");
   private static final int i = -1;
   private final me j;
   private final HttpClient k;
   private final String l;
   private final String m;
public static long a() {
      return b.get();
   }

   private static void b(Runnable var0) {
      int var2 = -1025337903;
      var2 = ml.f(var2, -921410420);

      label27:
      while (true) {
         switch (var2) {
            case 139150211:
            default:
               try {
                  var0.run();
               } catch (Throwable var3) {
                  var2 = 596266138;
                  var2 = ml.e(var2, 490337457);

                  while (true) {
                     switch (var2) {
                        case -1243502611:
                        default:
                           b.updateAndGet(
                              var0x -> var0x == (Long.parseUnsignedLong("dtvbim9m57b5a", 32) ^ -6844753119320190123L)
                                 ? var0x
                                 : var0x + (Long.parseUnsignedLong("12eh4lru3bv24", 32) ^ 1241344981268298821L)
                           );
                           var2 = Math.max((-1367381854) + 1743353018, 487744862)
                              ^ 358164187;
                           continue label27;
                        case -1243502610:
                           iC.h(
                              -14155,
                              -1,
                              10,
                              2,
                              2,
                              5
                           );
                           nX.f(100);
                           var2 = (
                                 Math.max(781528386, 1409067882)
                                    ^ 1617603858
                                    ^ 1788229323
                              )
                              + (-684465590)
                              - 2144727747;
                     }
                  }
               }

               var2 = (780939004)
                  + (-992223650)
                  + 314847690
                  - 2087014541
                  + (2122601711);
               break;
            case 139150212:
               throw null;
            case 139150213:
               return;
            case 139150214:
               var2 = -1367381854;
               var2 = ml.d(var2, 1543713550);
         }
      }
   }

   public rD(me var1) {
      this(var1, null);
   }

   public rD(me var1, HttpClient var2) {
      this.j = Objects.requireNonNull(var1, "config");
      this.k = var2 != null ? var2 : c(var1);
      String var3 = var1.c().toString();

      while (var3.endsWith("/")) {
         var3 = var3.substring(0, var3.length() - 1);
      }

      this.l = var3;
      this.m = "ALICE-Loader/" + var1.e();
   }

   private static HttpClient c(me var0) {
      int var3 = (-884877830) + 360377424 + (765739826);
      Builder var1;
      switch (var3) {
         case 241239421:
            nu.s(
               1,
               1,
               0,
               1,
               -1,
               -1,
               -1
            );
         case 241239420:
         default:
            var1 = HttpClient.newBuilder().version(Version.HTTP_1_1).followRedirects(Redirect.NEVER).connectTimeout(var0.h());
            if (!var0.d().isEmpty()) {
               var3 = (-1506619367 - (-1678130396)) * 1915843891
                  - 1931788797
                  - (-82196701);
            } else {
               var3 = -385669758;
               var3 = ml.ap(var3, 1192277426);
            }
      }

      while (true) {
         switch (var3) {
            case 1123026095:
            default:
               try {
                  var1.sslContext(tD.a(var0.d().toArray(new String[0])));
               } catch (GeneralSecurityException var4) {
                  var3 = ((1571092635) - 1186922403 ^ 71219391)
                        * (-17183965)
                     - 839213191
                     + (1583410392);
                  switch (var3) {
                     case -1822645499:
                        return null;
                     case -1822645498:
                     default:
                        throw new IllegalStateException("Invalid TLS pin configuration", var4);
                  }
               }

               var3 = 1118002655;
               var3 = ml.aq(var3, 1987111792);
               break;
            case 1123026096:
               var3 = -385669758;
               var3 = ml.ar(var3, 275249654);
               break;
            case 1123026097:
               vl.g(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1073741824)
               );
               var3 = (656304579) * (-999875581) + (-912121500) ^ 813304195;
               break;
            case 1123026098:
               return var1.build();
         }
      }
   }

   public me d() {
      return this.j;
   }

   public bL e(ae var1) throws lS {
      Objects.requireNonNull(var1, "request");
      return this.n("/v1/challenges", null, null, var1, 201, bL.class);
   }

   public eP f(String var1, String var2) throws lS {
      Objects.requireNonNull(var1, "challengeId");
      Objects.requireNonNull(var2, "pollToken");
      String var3 = "/v1/challenges/" + v(var1) + "?pollToken=" + w(var2);
      return this.n(var3, null, null, null, 200, eP.class);
   }

   public wi g(String var1, qt var2) throws lS {
      Objects.requireNonNull(var1, "challengeId");
      Objects.requireNonNull(var2, "request");
      String var3 = "/v1/challenges/" + v(var1) + "/redeem";
      return this.n(var3, null, null, var2, 200, wi.class);
   }

   public lP h(String var1, String var2, mc var3) throws lS {
      Objects.requireNonNull(var1, "accessToken");
      Objects.requireNonNull(var2, "runtimeId");
      Objects.requireNonNull(var3, "request");
      return this.n("/v1/session/refresh", var1, var2, var3, 200, lP.class);
   }

   public kX i(String var1, String var2, vo var3) throws lS {
      Objects.requireNonNull(var1, "accessToken");
      Objects.requireNonNull(var2, "runtimeId");
      Objects.requireNonNull(var3, "request");
      return this.n("/v1/session/heartbeat", var1, var2, var3, 200, kX.class);
   }

   public qm j(String var1, String var2, mO var3) throws lS {
      Objects.requireNonNull(var1, "accessToken");
      Objects.requireNonNull(var2, "runtimeId");
      Objects.requireNonNull(var3, "request");
      return this.n("/v1/download/nonce", var1, var2, var3, 200, qm.class);
   }

   public byte[] k(String var1, String var2, lQ var3) throws lS {
      return this.l(var1, var2, var3, gi.noop());
   }

   public byte[] l(String var1, String var2, lQ var3, gi var4) throws lS {
      int var7 = ((-1041775640) + (-963608392)) / (2) * 208620385
         - (-1112844231);

      gi var10000;
      label46:
      while (true) {
         switch (var7) {
            case -606398441:
            default:
               Objects.requireNonNull(var1, "accessToken");
               Objects.requireNonNull(var2, "runtimeId");
               Objects.requireNonNull(var3, "request");
               if (var4 == null) {
                  var7 = Math.max(-1170200285, -545206359) + -61192080;
               } else {
                  var7 = 1572183018 + -1658677805 + (485494322) ^ -871159817;
               }
               break;
            case -606398439:
               var10000 = gi.noop();
               var7 = ((1317281495 ^ 364997352 ^ -285589611) - 164082292)
                     / 9
                  - -731367491;
               break label46;
            case -606398438:
               ly.l((boolean)(1), 7, Float.intBitsToFloat(1073741824));
               oV.c(
                  -1,
                  -1,
                  2,
                  -1,
                  100
               );
            case -606398440:
               var10000 = var4;
               var7 = ((1317281495 ^ 364997352 ^ -285589611) - 164082292)
                     / (9)
                  - -731367491;
               break label46;
         }
      }

      switch (var7) {
         case 574718964:
         default:
            gi var5 = var10000;
            var7 = -1704007281 * (265859281) * (-540524119)
               - (-5971894)
               + (-991359092)
               - (-31373832);
            switch (var7) {
               case 623242081:
               default:
                  try {
                     byte[] var6 = this.m(var1, var2, var3, var5);
                     b(var5::onComplete);
                     var13 = var6;
                  } catch (lS var8) {
                     var7 = (1561240556) * (2055733699) + 14074945;
                     switch (var7) {
                        case 2130808069:
                        default:
                           break;
                        case 2130808070:
                           ow.r(
                              Double.longBitsToDouble(Long.parseUnsignedLong("343ea19er654b", 32) ^ 8218447040891524235L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2i4scoj5ef5vi", 32) ^ 1649316665393387506L)
                           );
                           uK.d();
                     }

                     b(() -> var5.onFailure("payload_download_failed"));
                     throw var8;
                  }

                  var7 = Math.max(
                           -63147868 * 486419553 - (-341199718), 88949331
                        )
                        * 926392731
                     + -624270167;
                  switch (var7) {
                     case -1138966551:
                        return mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("cf7u9urpsrqqk", 32) ^ 8678377069455731540L));
                     case -1138966550:
                     default:
                        return var13;
                  }
               case 623242082:
                  eH.G(
                     1,
                     (boolean)((int)-327373519L ^ true),
                     7,
                     0,
                     (boolean)((int)419981788L ^ true),
                     2
                  );
                  wg.f((boolean)(1), (boolean)((int)-1480578376L ^ true), (boolean)((int)1620139441L ^ true));
                  return cR.m(0, 1, 10, 14);
            }
         case 574718965:
            wk.a(
               Float.intBitsToFloat(-1082130432),
               Double.longBitsToDouble(Long.parseUnsignedLong("alvv2g4h2pmpt", 32) ^ -7705691393155605699L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6rvu7eq12m1k5", 32) ^ 5917667747192047237L)
            );
            jV.d(
               Double.longBitsToDouble(Long.parseUnsignedLong("crnvdbd6h3rr5", 32) ^ -8248644691091656859L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1rn0v434c9dh5", 32) ^ 2462377321932568101L),
               Double.longBitsToDouble(Long.parseUnsignedLong("76kojnbq1bj8m", 32) ^ -3701092775088501482L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3venfjcib9p5e", 32) ^ -9202279438963383122L),
               (boolean)((int)-1806502973L ^ true)
            );
            return new byte[0];
      }
   }

   private byte[] m(String var1, String var2, lQ var3, gi var4) throws lS {
      int var9 = 171586174;
      var9 = ml.aA(var9, 640530093);
      HttpResponse var6;
      int var7;
      switch (var9) {
         case -619916037:
            eD.b(1);
            pk.p(2, 1, 2);
            return hF.c();
         case -619916036:
         default:
            HttpRequest var5 = this.r(var1, var2, var3);
            var6 = this.p(var5, 41943040, vO.p.toMillis(), var4);
            var7 = var6.statusCode();
            if (var7 >= 300) {
               var9 = 290013804;
               var9 = ml.as(var9, 1611982546);
            } else {
               var9 = 1225621335 - 1781535906 ^ -131640284;
            }
      }

      while (true) {
         byte[] var8;
         switch (var9) {
            case 653934225:
               t(var6);
               var8 = (byte[])var6.body();
               if (var8.length > (41943040)) {
                  var9 = 420122722;
                  var9 = ml.av(var9, -1050982983);
               } else {
                  var9 = 260623882;
                  var9 = ml.au(var9, -1125760961);
               }
               break;
            case 653934226:
               throw null;
            case 653934227:
               throw lS.a("Unexpected redirect from the server", null);
            case 653934228:
            default:
               if (var7 < (400)) {
                  var9 = Math.max(1549988142 ^ 2064994328, 257789773)
                     + (-8217251);
               } else {
                  var9 = 1225621335;
                  var9 = ml.at(var9, 219348113);
               }
               continue;
         }

         while (true) {
            switch (var9) {
               case -104564660:
               default:
                  throw lS.a("Payload too large", null);
               case -104564659:
                  throw new lS("Empty payload body", var7, "invalid_response", null, null);
               case -104564658:
                  if (var8.length == 0) {
                     var9 = (1853913888 + -1776840163) / 4
                        ^ -119375102;
                  } else {
                     var9 = 991334796;
                     var9 = ml.az(var9, -1351353354);
                  }
                  continue;
               case -104564657:
                  throw null;
               case -104564656:
                  return var8;
               case -104564655:
                  throw u(var7, var8);
               case -104564654:
                  if (var7 >= 200) {
                     var9 = -1565641634;
                     var9 = ml.aw(var9, 760313626);
                  } else {
                     var9 = Math.max(
                           (-147023890 + (-455722242)) / 5, -1548579555
                        )
                        - -15984571;
                  }
                  continue;
               case -104564653:
            }

            if (var7 >= 300) {
               var9 = -147023890;
               var9 = ml.ay(var9, 2020463191);
            } else {
               var9 = -932264566;
               var9 = ml.ax(var9, -1243903814);
            }
         }
      }
   }

   private <T> T n(String var1, String var2, String var3, Object var4, int var5, Class<T> var6) throws lS {
      int var13 = (-1490183172) + -2060390426 - (-1887839438);
      HttpResponse var8;
      int var9;
      switch (var13) {
         case -1662734161:
            return (T)Boolean.FALSE;
         case -1662734160:
         default:
            HttpRequest var7 = this.q(var1, var2, var3, var4);
            var8 = this.o(var7, 65536, this.j.h().toMillis());
            var9 = var8.statusCode();
            if (var9 >= (300)) {
               var13 = ((-1087678583) * 1888455395 ^ -1304498404) + (-100831234);
            } else {
               var13 = Math.max(473845115 / (11), -313637294)
                     + (794461583)
                     - -2128339256
                  ^ 1323218116;
            }
      }

      while (true) {
         switch (var13) {
            case -31914140:
               throw lS.a("Unexpected redirect from the server", null);
            case -31914139:
            default:
               if (var9 < (400)) {
                  var13 = 2061787671 / (7) / (11) - 58690603;
               } else {
                  var13 = 473845115;
                  var13 = ml.q(var13, -2067155711);
               }
               break;
            case -31914138:
               gT.k(0, 5);
               GrimCombatCoordinator.combatOwnsCurrentEpoch();
               var13 = ((1539746410) - 1067210781 ^ 151510972) * -1458898337
                  - (908219789);
               break;
            case -31914137:
               s(var8);
               byte[] var10 = (byte[])var8.body();
               if (var10.length > 65536) {
                  var13 = -505758428;
                  var13 = ml.s(var13, 782972964);
               } else {
                  var13 = -596858582;
                  var13 = ml.r(var13, 391744548);
               }

               while (true) {
                  switch (var13) {
                     case -186528383:
                        if (var9 >= (300)) {
                           var13 = -1181767459 / 2 + (404355351);
                        } else {
                           var13 = 1751087600;
                           var13 = ml.v(var13, 1704604205);
                        }
                        break;
                     case -186528382:
                        if (var9 >= 200) {
                           var13 = 1564829736;
                           var13 = ml.u(var13, -1473280643);
                        } else {
                           var13 = -1181767459;
                           var13 = ml.t(var13, 274747944);
                        }
                        break;
                     case -186528381:
                     default:
                        throw lS.a("Response too large", null);
                     case -186528380:
                        throw new lS("Unexpected HTTP status " + var9, var9, "unexpected_status", null, null);
                     case -186528379:
                        if (var9 != var5) {
                           var13 = -620420392
                              - -820443794
                              + (1246522789)
                              + (445015939)
                              - 2078090510;
                        } else {
                           var13 = (
                                    Math.max(1031305059, 1968022895)
                                       + (1307499490)
                                       + 1052071814
                                 )
                                 / 12
                              - 189247284;
                        }
                        break;
                     case -186528378:
                        throw u(var9, var10);
                     case -186528377:
                        return (T)Boolean.FALSE;
                     case -186528376:
                        Object var11;
                        try {
                           var11 = g.fromJson(new String(var10, StandardCharsets.UTF_8), var6);
                        } catch (JsonParseException var14) {
                           var13 = ((2139153072) * 2099434941 ^ 1663092876) - 592662905
                              ^ -1371051925;
                           switch (var13) {
                              case 1273551463:
                                 return (T)Boolean.TRUE;
                              case 1273551464:
                              default:
                                 throw new lS("Malformed response body", var9, "invalid_response", null, var14);
                           }
                        }

                        var13 = -1194443003 / (14)
                              - (-1928900759)
                           ^ -1992195350;

                        while (true) {
                           switch (var13) {
                              case -459056323:
                                 return (T)var11;
                              case -459056322:
                                 if (var11 == null) {
                                    var13 = 2105768989;
                                    var13 = ml.y(var13, 1129145716);
                                 } else {
                                    var13 = 1485904742;
                                    var13 = ml.x(var13, -1031696066);
                                 }
                                 break;
                              case -459056321:
                                 return (T)Boolean.FALSE;
                              case -459056320:
                              default:
                                 var13 = -231776639;
                                 var13 = ml.w(var13, 1686503712);
                                 break;
                              case -459056319:
                                 throw new lS("Empty response body", var9, "invalid_response", null, null);
                           }
                        }
                  }
               }
         }
      }
   }

   private HttpResponse<byte[]> o(HttpRequest var1, int var2, long var3) throws lS {
      return this.p(var1, var2, var3, gi.noop());
   }

   private HttpResponse<byte[]> p(HttpRequest var1, int var2, long var3, gi var5) throws lS {
      int var9 = Math.max(-703485300, 731001947) - (1436029219);

      while (true) {
         switch (var9) {
            case -705027272:
            default:
               CompletableFuture var6 = this.k
                  .sendAsync(
                     var1,
                     var2x -> {
                        int var3x = var2x.statusCode() >= 200 && var2x.statusCode() < 300
                           ? 1
                           : 0;
                        gi var4 = var3x != 0 ? var5 : gi.noop();
                        if (var3x != 0) {
                           b(() -> {
                              long var2xx = Long.parseUnsignedLong("crrau4gm650ss", 32) ^ 3608124216997411939L;

                              try {
                                 var2xx = var2x.headers().firstValueAsLong("Content-Length").orElse(Long.parseUnsignedLong("90anrjsolhor1", 32) ^ 8058351922079800478L);
                              } catch (NumberFormatException var5x) {
                              }

                              var4.onHeaders(var2xx);
                           });
                        }

                        return new ty(var2, var4);
                     }
                  );
               var9 = -316392481;
               var9 = ml.k(var9, -1895998627);

               while (true) {
                  switch (var9) {
                     case 1252195535:
                        sC.g();
                        var9 = 1363718706;
                        var9 = ml.j(var9, -2012813771);
                        break;
                     case 1252195536:
                     default:
                        HttpResponse var28;
                        try {
                           var28 = (HttpResponse)var6.get(Math.max(Long.parseUnsignedLong("6nith2gjdt9eh", 32) ^ 7767496682440140240L, var3), TimeUnit.MILLISECONDS);
                        } catch (TimeoutException var10) {
                           var9 = Math.max(
                                    -1429018982 ^ -993355059 ^ 131203722,
                                    -773694398
                                 )
                                 * (-1323470681)
                              + -859876618;
                           switch (var9) {
                              case -1822309087:
                              default:
                                 var6.cancel((boolean)((int)-560272369L ^ true));
                                 throw lS.a("Network failure: timed out", var10);
                              case -1822309086:
                                 vE.d(
                                    1,
                                    10,
                                    2082,
                                    -3,
                                    1
                                 );
                                 jU.a();
                                 return null;
                           }
                        } catch (ExecutionException var11) {
                           var9 = -198424375;
                           var9 = ml.o(var9, 1942853407);
                           switch (var9) {
                              case 85002340:
                              default:
                                 if (var11.getCause() != null) {
                                    var9 = (1958230915) - 1892218697 ^ 1078373270;
                                 } else {
                                    var9 = -1295135590;
                                    var9 = ml.l(var9, -1989859801);
                                 }

                                 Throwable var10000;
                                 switch (var9) {
                                    case 1135210412:
                                    default:
                                       var10000 = var11.getCause();
                                       var9 = -392657314;
                                       var9 = ml.m(var9, -200543436);
                                       break;
                                    case 1135210413:
                                       var10000 = var11;
                                       var9 = -392657314;
                                       var9 = ml.n(var9, 339350550);
                                       break;
                                    case 1135210414:
                                       throw null;
                                 }

                                 switch (var9) {
                                    case -1074951059:
                                    default:
                                       Throwable var8 = var10000;
                                       throw lS.a("Network failure: " + var8.getClass().getSimpleName(), var8);
                                    case -1074951058:
                                       throw null;
                                 }
                              case 85002341:
                                 return null;
                           }
                        } catch (InterruptedException var12) {
                           var9 = -1057350520;
                           var9 = ml.p(var9, -1930194753);
                           switch (var9) {
                              case 1135600559:
                              default:
                                 var6.cancel((boolean)((int)-1284517518L ^ true));
                                 Thread.currentThread().interrupt();
                                 throw lS.a("Interrupted while waiting for the server", var12);
                              case 1135600560:
                                 jA.c(0);
                                 return null;
                           }
                        }

                        var9 = ((1127753404) - -1298649516 - (-1579359738))
                              / (2)
                           + 1848219557;
                        switch (var9) {
                           case 1703617238:
                           default:
                              return var28;
                           case 1703617239:
                              return null;
                        }
                  }
               }
            case -705027271:
               cg.o(
                  -2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("3ate3g393cv55", 32) ^ 8453752933601148069L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a2908msvot21c", 32) ^ -7001961937515935700L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dfou0bn5gg1gg", 32) ^ -2890255026770934256L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("80jneo30728s5", 32) ^ -4630000855260519547L)
               );
               nh.values();
               var9 = 1511227959;
               var9 = ml.i(var9, 354986774);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private HttpRequest q(String var1, String var2, String var3, Object var4) throws lS {
      int var7 = (-1831110417) - 1020849612 - -1761743084 ^ 1746914022;
      switch (var7) {
         case -686074135:
         default:
            IllegalArgumentException var10000;
            label136: {
               label135: {
                  java.net.http.HttpRequest.Builder var5;
                  label134: {
                     label133: {
                        try {
                           var5 = HttpRequest.newBuilder(URI.create(this.l + var1)).timeout(this.j.h()).header("Accept", "application/json").header("User-Agent", this.m);
                           if (var2 == null) {
                              break label133;
                           }
                        } catch (IllegalArgumentException var16) {
                           var10000 = var16;
                           var7 = 1183236444;
                           var7 = ml.G(var7, -891884748);
                           switch (var7) {
                              case 2126640551:
                              default:
                                 break label136;
                              case 2126640552:
                                 break label135;
                           }
                        }

                        var7 = -438451841;
                        var7 = ml.A(var7, 1643165839);
                        break label134;
                     }

                     var7 = -2008952977;
                     var7 = ml.z(var7, -1686879449);
                  }

                  label128:
                  while (true) {
                     switch (var7) {
                        case 664321442:
                           label125: {
                              try {
                                 if (var4 != null) {
                                    break label125;
                                 }
                              } catch (IllegalArgumentException var15) {
                                 var10000 = var15;
                                 var7 = 1183236444;
                                 var7 = ml.G(var7, -891884748);
                                 switch (var7) {
                                    case 2126640551:
                                    default:
                                       break label136;
                                    case 2126640552:
                                       break label128;
                                 }
                              }

                              var7 = -7650997;
                              var7 = ml.E(var7, 1815020093);
                              break;
                           }

                           var7 = 1368187717;
                           var7 = ml.D(var7, -691101835);
                           break;
                        case 664321443:
                           try {
                              var5.header("X-ALICE-Runtime", var3);
                           } catch (IllegalArgumentException var12) {
                              var10000 = var12;
                              var7 = 1183236444;
                              var7 = ml.G(var7, -891884748);
                              switch (var7) {
                                 case 2126640551:
                                 default:
                                    break label136;
                                 case 2126640552:
                                    break label128;
                              }
                           }

                           var7 = Math.max(829397150 - (1383684514), 1043550368)
                              + (616482105)
                              + -995711031;
                           break;
                        case 664321444:
                           label117: {
                              try {
                                 if (var3 == null) {
                                    break label117;
                                 }
                              } catch (IllegalArgumentException var14) {
                                 var10000 = var14;
                                 var7 = 1183236444;
                                 var7 = ml.G(var7, -891884748);
                                 switch (var7) {
                                    case 2126640551:
                                    default:
                                       break label136;
                                    case 2126640552:
                                       break label128;
                                 }
                              }

                              var7 = -326830736;
                              var7 = ml.C(var7, -898153177);
                              break;
                           }

                           var7 = 829397150;
                           var7 = ml.B(var7, 1220830217);
                           break;
                        case 664321445:
                           nJ.e(-1);
                           Projection.clipToScreen(
                              Float.intBitsToFloat(-1082130432),
                              Float.intBitsToFloat(-1090519040),
                              Float.intBitsToFloat(0),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2c8nfnedikkat", 32) ^ 7359708330117976413L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("e3jb9ajke7s8n", 32) ^ -6803697323644554985L),
                              (boolean)((int)-637277088L ^ true)
                           );
                           var7 = (-2035000602 + -380123864)
                                 * (1313811419)
                              + (1659294290);
                           break;
                        case 664321446:
                           byte[] var6;
                           label105: {
                              label104: {
                                 try {
                                    var6 = g.toJson(var4).getBytes(StandardCharsets.UTF_8);
                                    if (var6.length <= 32768) {
                                       break label104;
                                    }
                                 } catch (IllegalArgumentException var11) {
                                    var10000 = var11;
                                    var7 = 1183236444;
                                    var7 = ml.G(var7, -891884748);
                                    switch (var7) {
                                       case 2126640551:
                                       default:
                                          break label136;
                                       case 2126640552:
                                          break label128;
                                    }
                                 }

                                 var7 = (-1519193299) / 4 - (-391878694);
                                 break label105;
                              }

                              var7 = 395145252;
                              var7 = ml.F(var7, 282250949);
                           }

                           switch (var7) {
                              case 12080368:
                                 try {
                                    var48 = var5.header("Content-Type", "application/json").POST(BodyPublishers.ofByteArray(var6)).build();
                                 } catch (IllegalArgumentException var9) {
                                    var10000 = var9;
                                    var7 = 1183236444;
                                    var7 = ml.G(var7, -891884748);
                                    switch (var7) {
                                       case 2126640551:
                                       default:
                                          break label136;
                                       case 2126640552:
                                          break label128;
                                    }
                                 }

                                 var7 = (-269517704) - (-995292118)
                                    ^ 209313824
                                    ^ 1352938066;
                                 switch (var7) {
                                    case 2006950459:
                                       throw null;
                                    case 2006950460:
                                    default:
                                       return var48;
                                 }
                              case 12080369:
                                 throw null;
                              case 12080370:
                              default:
                                 try {
                                    throw new lS("Request body exceeds 32768 bytes", -1, "request_too_large", null, null);
                                 } catch (IllegalArgumentException var10) {
                                    var10000 = var10;
                                    var7 = 1183236444;
                                    var7 = ml.G(var7, -891884748);
                                    switch (var7) {
                                       case 2126640551:
                                       default:
                                          break label136;
                                       case 2126640552:
                                          break label128;
                                    }
                                 }
                           }
                        case 664321447:
                           try {
                              var47 = var5.GET().build();
                           } catch (IllegalArgumentException var8) {
                              var10000 = var8;
                              var7 = 1183236444;
                              var7 = ml.G(var7, -891884748);
                              switch (var7) {
                                 case 2126640551:
                                 default:
                                    break label136;
                                 case 2126640552:
                                    break label128;
                              }
                           }

                           var7 = 1633652987 - -99814341;
                           switch (var7) {
                              case 1733467328:
                              default:
                                 return var47;
                              case 1733467329:
                                 TickEvent.Post.get();
                                 return null;
                           }
                        case 664321448:
                        default:
                           try {
                              var5.header("Authorization", "Bearer " + var2);
                           } catch (IllegalArgumentException var13) {
                              var10000 = var13;
                              var7 = 1183236444;
                              var7 = ml.G(var7, -891884748);
                              switch (var7) {
                                 case 2126640551:
                                 default:
                                    break label136;
                                 case 2126640552:
                                    break label128;
                              }
                           }

                           var7 = (
                                 (-2008952977 - 2094996787) * 569284587
                                       - (1930430481)
                                    ^ -474688049
                              )
                              - 489516840;
                     }
                  }
               }

               tm.t(1, 1, 0);
               iu.c(Double.longBitsToDouble(Long.parseUnsignedLong("43chjg71o9sri", 32) ^ 114335472968594290L));
               return null;
            }

            IllegalArgumentException var17 = var10000;
            throw new lS("Invalid request", -1, "invalid_request", null, var17);
         case -686074134:
            uw.h(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(0));
            return null;
      }
   }

   private HttpRequest r(String var1, String var2, lQ var3) throws lS {
      int var5 = 258463516;
      var5 = ml.aC(var5, -1571562995);

      while (true) {
         switch (var5) {
            case 1681878877:
               tj.t(
                  (boolean)((int)-987688773L ^ true),
                  0,
                  14,
                  2,
                  8,
                  (boolean)(1),
                  (boolean)(0)
               );
               bB.g(-2, 4);
               var5 = (1122109680) * (-1583507869) * (-1471995241) - (98717684);
               break;
            case 1681878878:
            default:
               HttpRequest var10000;
               try {
                  var10000 = HttpRequest.newBuilder(URI.create(this.l + "/v1/payload/current"))
                     .timeout(vO.p)
                     .header("Accept", "application/octet-stream")
                     .header("User-Agent", this.m)
                     .header("Authorization", "Bearer " + var1)
                     .header("X-ALICE-Runtime", var2)
                     .header("x-install-timestamp", var3.d)
                     .header("x-install-nonce", var3.b)
                     .header("x-install-signature", var3.f)
                     .header("x-install-encryption-key", var3.c)
                     .header("x-payload-revision", var3.a)
                     .header("x-install-fingerprint", var3.e)
                     .GET()
                     .build();
               } catch (IllegalArgumentException var6) {
                  var5 = -1382246273;
                  var5 = ml.aB(var5, 1452272591);
                  switch (var5) {
                     case 775213992:
                     default:
                        throw new lS("Invalid request", -1, "invalid_request", null, var6);
                     case 775213993:
                        return null;
                  }
               }

               var5 = Math.max(-1868240545, -626179114) - 1807888963;
               switch (var5) {
                  case 1860899218:
                     throw null;
                  case 1860899219:
                  default:
                     return var10000;
               }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void s(HttpResponse<?> var0) throws lS {
      int var2 = -1068909418;
      var2 = ml.c(var2, -1788941097);
      switch (var2) {
         case 803792650:
            uz.m(6, -1);
            kN.a();
            return;
         case 803792651:
         default:
            NumberFormatException var10000;
            label65: {
               label64: {
                  OptionalLong var1;
                  label63: {
                     label62: {
                        try {
                           var1 = var0.headers().firstValueAsLong("Content-Length");
                           if (!var1.isPresent()) {
                              break label62;
                           }
                        } catch (NumberFormatException var5) {
                           var10000 = var5;
                           var2 = (-105484053) / 7 ^ 2055774509;
                           switch (var2) {
                              case -2053983986:
                                 break label64;
                              case -2053983985:
                              default:
                                 break label65;
                           }
                        }

                        var2 = 1826835881;
                        var2 = ml.b(var2, 2070460438);
                        break label63;
                     }

                     var2 = (-1654001648 - -324139167) / 2
                        - -1508702098;
                  }

                  label57:
                  while (true) {
                     switch (var2) {
                        case 843770854:
                           HudDraw.withAlpha(-1, 100);
                           var2 = 437216864;
                           var2 = ml.a(var2, -1573129931);
                           break;
                        case 843770855:
                           return;
                        case 843770856:
                           try {
                              throw lS.a("Response too large", null);
                           } catch (NumberFormatException var3) {
                              var10000 = var3;
                              var2 = (-105484053) / 7 ^ 2055774509;
                              switch (var2) {
                                 case -2053983986:
                                    break label57;
                                 case -2053983985:
                                 default:
                                    break label65;
                              }
                           }
                        case 843770857:
                        default:
                           label54: {
                              try {
                                 if (var1.getAsLong() <= (Long.parseUnsignedLong("cnvh8o7pfadt5", 32) ^ -3747513026455783515L)) {
                                    break label54;
                                 }
                              } catch (NumberFormatException var4) {
                                 var10000 = var4;
                                 var2 = (-105484053) / 7 ^ 2055774509;
                                 switch (var2) {
                                    case -2053983986:
                                       break label57;
                                    case -2053983985:
                                    default:
                                       break label65;
                                 }
                              }

                              var2 = Math.max((1480525781) * (2135139725), -29484642)
                                    * -1659986045
                                 - (-972467726);
                              break;
                           }

                           var2 = ((-1654001648) - (-324139167)) / (2)
                              - (-1508702098);
                           break;
                        case 843770858:
                           var2 = -1128912507
                                 * (595710779)
                                 * (1752481597)
                              - (1934509284);
                     }
                  }
               }

               ct.e(1, 0, 100);
            }

            NumberFormatException var6 = var10000;
            throw lS.a("Malformed Content-Length", var6);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void t(HttpResponse<?> var0) throws lS {
      int var2 = Math.max(
            Math.max(Math.max(1235449463, 365750970), 454407976) * (-237981331),
            -1925553416
         )
         - (-48527845);
      switch (var2) {
         case -1441386097:
            GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
            ci.t(
               Double.longBitsToDouble(Long.parseUnsignedLong("cfmpv0mlgj5el", 32) ^ -4045570546685340203L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fklhdnrh99bv3", 32) ^ -4204622904235347997L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f71ibgbpefgb7", 32) ^ -898948049820728985L),
               Float.intBitsToFloat(1065353216),
               Float.intBitsToFloat(-1082130432),
               Double.longBitsToDouble(Long.parseUnsignedLong("en2pr632st7k3", 32) ^ 6087524401984478851L)
            );
         case -1441386096:
      }

      NumberFormatException var10000;
      label61: {
         OptionalLong var1;
         label60: {
            label59: {
               try {
                  var1 = var0.headers().firstValueAsLong("Content-Length");
                  if (!var1.isPresent()) {
                     break label59;
                  }
               } catch (NumberFormatException var5) {
                  var10000 = var5;
                  var2 = -177325538;
                  var2 = ml.T(var2, -2079947385);
                  break label61;
               }

               var2 = -1844421092 / (13)
                  + (861855701)
                  - (-816518518)
                  + (-1289347655);
               break label60;
            }

            var2 = 1444115419 + -147740949 ^ 1140733751;
         }

         label54:
         while (true) {
            switch (var2) {
               case 247148016:
                  ab.a();
                  uJ.c(
                     Double.longBitsToDouble(Long.parseUnsignedLong("80a5r6njab7og", 32) ^ 4596129259908865808L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("8sf4koe9tiutf", 32) ^ 3588406570827479983L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ajt30pesjc6ml", 32) ^ 7634833696401791701L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("euab9fqiamnah", 32) ^ -3397568451224838831L)
                  );
                  return;
               case 247148017:
                  var2 = Math.max(1325914986, -774626097) - (1078766968);
                  break;
               case 247148018:
                  return;
               case 247148019:
               default:
                  label51: {
                     try {
                        if (var1.getAsLong() <= (Long.parseUnsignedLong("1fse18f6c40g2", 32) ^ 1725372629227012610L)) {
                           break label51;
                        }
                     } catch (NumberFormatException var4) {
                        var10000 = var4;
                        var2 = -177325538;
                        var2 = ml.T(var2, -2079947385);
                        break label54;
                     }

                     var2 = 1554033495;
                     var2 = ml.S(var2, -1253114081);
                     break;
                  }

                  var2 = 1444115419;
                  var2 = ml.R(var2, -1406223225);
                  break;
               case 247148020:
                  try {
                     throw lS.a("Payload too large", null);
                  } catch (NumberFormatException var3) {
                     var10000 = var3;
                     var2 = -177325538;
                     var2 = ml.T(var2, -2079947385);
                     break label54;
                  }
            }
         }
      }

      while (true) {
         switch (var2) {
            case 274351004:
            default:
               NumberFormatException var6 = var10000;
               throw lS.a("Malformed Content-Length", var6);
            case 274351005:
               bY.d(Double.longBitsToDouble(Long.parseUnsignedLong("5n01jauus33vp", 32) ^ 1991773387143352313L), 5);
               var2 = Math.max((-1593895356) - 2110851938, -1519225193)
                     * -899576995
                  ^ 1706192351;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static lS u(int var0, byte[] var1) {
      int var5 = -1130093632 - -2065679908 + (1110692250) - 240874661;
      switch (var5) {
         case 1805403866:
            U.h(3, 12);
         case 1805403865:
         default:
            String var2 = null;
            Long var3 = null;
            var5 = (-1177866537) * (-366397665) ^ -1044509596;
            switch (var5) {
               case -324546196:
                  throw null;
               case -324546195:
               default:
                  label133: {
                     label132: {
                        label131: {
                           label130: {
                              label141: {
                                 ni var4;
                                 try {
                                    var4 = (ni)g.fromJson(new String(var1, StandardCharsets.UTF_8), ni.class);
                                    if (var4 == null) {
                                       break label141;
                                    }
                                 } catch (JsonParseException var10) {
                                    var5 = Math.max(-2074686687, -1082001953) - (-1097743409);
                                    switch (var5) {
                                       case 15741455:
                                          break label130;
                                       case 15741456:
                                       default:
                                          break label131;
                                    }
                                 }

                                 var5 = 1282601266;
                                 var5 = ml.I(var5, 1753135468);

                                 label122:
                                 while (true) {
                                    switch (var5) {
                                       case 1213688712:
                                          return null;
                                       case 1213688713:
                                          try {
                                             var2 = var4.a;
                                          } catch (JsonParseException var7) {
                                             var5 = Math.max(-2074686687, -1082001953) - (-1097743409);
                                             switch (var5) {
                                                case 15741455:
                                                   break label130;
                                                case 15741456:
                                                default:
                                                   break label131;
                                             }
                                          }

                                          var5 = -892466331;
                                          var5 = ml.L(var5, 599736426);
                                          break label122;
                                       case 1213688714:
                                          label110: {
                                             try {
                                                if (!h.matcher(var4.a).matches()) {
                                                   break label110;
                                                }
                                             } catch (JsonParseException var8) {
                                                var5 = Math.max(-2074686687, -1082001953)
                                                   - (-1097743409);
                                                switch (var5) {
                                                   case 15741455:
                                                      break label130;
                                                   case 15741456:
                                                   default:
                                                      break label131;
                                                }
                                             }

                                             var5 = 1070891945;
                                             var5 = ml.K(var5, -1886990239);
                                             continue;
                                          }

                                          var5 = -892466331;
                                          var5 = ml.J(var5, -737337218);
                                          break label122;
                                       case 1213688715:
                                    }

                                    label119: {
                                       try {
                                          if (var4.a == null) {
                                             break label119;
                                          }
                                       } catch (JsonParseException var9) {
                                          var5 = Math.max(-2074686687, -1082001953) - (-1097743409);
                                          switch (var5) {
                                             case 15741455:
                                                break label130;
                                             case 15741456:
                                             default:
                                                break label131;
                                          }
                                       }

                                       var5 = Math.max(-1430828580, 1802025853) ^ 591384823;
                                       continue;
                                    }

                                    var5 = (-892466331) * (-813504097) - 1183048148;
                                    break;
                                 }

                                 switch (var5) {
                                    case -1407312154:
                                       return null;
                                    case -1407312153:
                                    default:
                                       try {
                                          var3 = var4.b;
                                       } catch (JsonParseException var6) {
                                          var5 = Math.max(-2074686687, -1082001953) - (-1097743409);
                                          switch (var5) {
                                             case 15741455:
                                                break label130;
                                             case 15741456:
                                             default:
                                                break label131;
                                          }
                                       }

                                       var5 = 439430261 / (2) + (-124665392);
                                       break label132;
                                 }
                              }

                              var5 = 439430261;
                              var5 = ml.H(var5, -1108020222);
                              break label132;
                           }

                           hu.f();
                        }

                        var5 = -119998260;
                        var5 = ml.N(var5, 756931284);
                        break label133;
                     }

                     switch (var5) {
                        case 95049738:
                        default:
                           var5 = -119998260;
                           var5 = ml.M(var5, 535094823);
                           break;
                        case 95049739:
                           eH.g(Long.parseUnsignedLong("88mr5u9cun6nk", 32) ^ -8909415346257290508L, Long.parseUnsignedLong("b036kofhru8j", 32) ^ 396429630881265938L);
                           return null;
                     }
                  }

                  lS var10000;
                  switch (var5) {
                     case -2031315113:
                        PathManagerFactory.hasGoalNavigator();
                        hD.i(
                           (boolean)(0),
                           (boolean)(0),
                           (boolean)(0),
                           (boolean)(0),
                           2,
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(1056964608),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ci6m0kb9jjn9h", 32) ^ -3955637517130539727L),
                           (boolean)(1),
                           (boolean)(1)
                        );
                     case -2031315114:
                     default:
                        var10000 = new lS;
                        if (var2 == null) {
                           var5 = 8476748;
                           var5 = ml.P(var5, -239875006);
                        } else {
                           var5 = -262374564;
                           var5 = ml.O(var5, 1793186391);
                        }
                  }

                  String var10002;
                  label73:
                  while (true) {
                     switch (var5) {
                        case 1510972362:
                           dz.m(
                              -3,
                              8,
                              0,
                              8,
                              9
                           );
                           var5 = (861772068 * -1940778913 - 1032392249)
                                 * (835159501)
                              + 253316163;
                           break;
                        case 1510972363:
                        default:
                           var10002 = "HTTP " + var0;
                           var5 = (
                                 Math.max(1843763646, -2014771934) - 434867210
                                    ^ 899883375
                              )
                              + (711053989);
                           break label73;
                        case 1510972364:
                           var10002 = "HTTP " + var0 + " " + var2;
                           var5 = 1843763646;
                           var5 = ml.Q(var5, 1515575351);
                           break label73;
                     }
                  }

                  while (true) {
                     switch (var5) {
                        case -1866793089:
                           gT.a();
                           qU.a();
                           var5 = (-1957210941) - -120216699 - (2012308007);
                           break;
                        case -1866793088:
                        default:
                           var10000./* $VF: Unable to resugar constructor */<init>(var10002, var0, var2, var3, null);
                           return var10000;
                     }
                  }
            }
      }
   }

   private static String v(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8).replace("+", "%20");
   }

   private static String w(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   public static String x(String var0) {
      int var1 = -652952207 / (16) - (2095791165) ^ -1102495871;

      while (true) {
         String var10000;
         switch (var1) {
            case 1055862810:
            default:
               if (var0 != null) {
                  var1 = (-928857267) / 6 * -311618431 ^ 311228196;
               } else {
                  var1 = (-1744592267) * -2124675207 + (-189123634);
               }
               continue;
            case 1055862811:
               var10000 = null;
               var1 = -1786822163;
               var1 = ml.aE(var1, -1531878467);
               break;
            case 1055862812:
               if (e.matcher(var0).matches()) {
                  var1 = (677541878 - (-1274791069) ^ -395753927)
                     - (1496958286)
                     - (68060479);
               } else {
                  var1 = -1744592267 * (-2124675207) + -189123634;
               }
               continue;
            case 1055862813:
               var10000 = var0;
               var1 = -1786822163;
               var1 = ml.aD(var1, 1930050805);
               break;
            case 1055862814:
               uz.i(
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("am1lp509ml4bd", 32) ^ -7712773730049814163L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6o10jcoohf3v2", 32) ^ -3178394107385507870L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fc9c0vmp4n6se", 32) ^ 5320300361914489742L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1u5v1r7p5b2uk", 32) ^ -6852259981831074860L)
               );
               return iu.s(Long.parseUnsignedLong("8shurouhvrbj4", 32) ^ -8194339346481041819L);
         }

         switch (var1) {
            case -1417167531:
            default:
               return var10000;
            case -1417167530:
               pK.k(5, Float.intBitsToFloat(-1082130432));
               return "value";
         }
      }
   }

   public static String y(String var0, String var1, String var2, String var3, String var4, String var5, String var6) {
      String[] var10000 = new String[9];
      var10000[0] = "POST";
      var10000[1] = "/v1/challenges";
      var10000[2] = var0;
      var10000[3] = var1;
      var10000[4] = var2;
      var10000[5] = var3;
      var10000[6] = var4;
      var10000[7] = var5;
      var10000[8] = var6;
      return I(var10000);
   }

   public static String z(String var0, String var1, String var2, String var3, String var4, String var5, String var6) {
      return A(var0, var1, var2, var3, var4, var5, var6, null);
   }

   public static String A(String var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      int var9 = (
            Math.max(Math.max(-125932089, 413951834) * 2029364131, 1555177840)
               ^ -963428627
         )
         + (-2119357729);

      while (true) {
         switch (var9) {
            case 466504315:
               if (var0.indexOf(47) >= 0) {
                  var9 = -1134415335;
                  var9 = ml.aH(var9, 274359735);
               } else {
                  var9 = -1034049603;
                  var9 = ml.aG(var9, -1632656564);
               }
               break;
            case 466504316:
            default:
               Objects.requireNonNull(var0, "challengeId");
               if (!var0.isEmpty()) {
                  var9 = -1862932685 + 1911636247 - -417800753;
               } else {
                  var9 = -1134415335;
                  var9 = ml.aF(var9, -837917272);
               }
               break;
            case 466504317:
               ArrayList var8 = new ArrayList(9);
               var8.add("POST");
               var8.add("/v1/challenges/" + var0 + "/redeem");
               var8.add(var1);
               var8.add(var2);
               if (var3 == null) {
                  var9 = -17470397;
                  var9 = ml.aI(var9, -279088240);
               } else {
                  var9 = (
                        -219915300 / (9) / (11)
                           ^ -1577101115
                           ^ -618027713
                     )
                     + (-184741234);
               }

               String var10001;
               switch (var9) {
                  case 2047211967:
                     dt.c();
                     pq.C(
                        Double.longBitsToDouble(Long.parseUnsignedLong("d5r0cqr3nip5a", 32) ^ -7875374256778287958L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eqj1ljpao8o3d", 32) ^ -1347643234334777235L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e8jvlmpf620ga", 32) ^ -1995105946285571574L)
                     );
                  case 2047211966:
                     var10001 = var3;
                     var9 = ((642638774) - (432885325) ^ 715979877)
                           + 1218754590
                           - 2031029969
                        ^ 182826337;
                     break;
                  case 2047211968:
                  default:
                     var10001 = "";
                     var9 = ((642638774) - (432885325) ^ 715979877)
                           + 1218754590
                           - 2031029969
                        ^ 182826337;
               }

               switch (var9) {
                  case -14178503:
                     R.b(
                        Double.longBitsToDouble(Long.parseUnsignedLong("99fd2hq27pbvc", 32) ^ -6103043187025334292L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("f7apvb54aq5a7", 32) ^ 3714131970401047879L)
                     );
                     uL.f(
                        6,
                        0,
                        1000,
                        -1,
                        Float.intBitsToFloat(-1082130432),
                        Float.intBitsToFloat(-1090519040)
                     );
                  case -14178504:
                  default:
                     var8.add(var10001);
                     var8.add(var4);
                     var8.add(var5);
                     if (var6 != null) {
                        var9 = -1038652199;
                        var9 = ml.aK(var9, 1138185223);
                     } else {
                        var9 = 476288692;
                        var9 = ml.aJ(var9, -295261413);
                     }
               }

               while (true) {
                  switch (var9) {
                     case -1983339805:
                        var8.add(var6);
                        var9 = 476288692;
                        var9 = ml.aN(var9, -1492605004);
                        break;
                     case -1983339804:
                        if (var7 != null) {
                           var9 = Math.max(-1429226370 / 10, -1790324614)
                              - (1840417163);
                        } else {
                           var9 = Math.max(1268187223, 923992577)
                              + 1052353855
                              - (8913585);
                        }
                        break;
                     case -1983339803:
                        return I(var8.toArray(new String[0]));
                     case -1983339802:
                        throw null;
                     case -1983339801:
                        var8.add(var7);
                        var9 = Math.max(1268187223, 923992577)
                           + (1052353855)
                           - 8913585;
                        break;
                     case -1983339800:
                        if (!var7.isEmpty()) {
                           var9 = Math.max((1487210543) - -2053879911, 1992559682)
                              - -319067813;
                        } else {
                           var9 = Math.max(1268187223, 923992577)
                              + (1052353855)
                              - 8913585;
                        }
                        break;
                     case -1983339799:
                     default:
                        if (!var6.isEmpty()) {
                           var9 = 873240586;
                           var9 = ml.aM(var9, 1187546970);
                        } else {
                           var9 = 476288692;
                           var9 = ml.aL(var9, -762408363);
                        }
                  }
               }
            case 466504318:
               py.a();
            case 466504319:
               throw new IllegalArgumentException("Invalid challengeId");
         }
      }
   }

   public static String B(String var0, String var1, String var2, String var3, String var4) {
      return C(var0, var1, var2, var3, var4, null);
   }

   public static String C(String var0, String var1, String var2, String var3, String var4, String var5) {
      int var7 = (
            (-2063777924 * (801224721) - -1281640200) * 536158513
               ^ -1166202560
         )
         + 489597768;
      ArrayList var6;
      switch (var7) {
         case 1466225036:
         default:
            var6 = new ArrayList(8);
            var6.add("POST");
            var6.add("/v1/session/refresh");
            var6.add(H(var0));
            var6.add(var1);
            var6.add(var2);
            var6.add(var3);
            if (var4 != null) {
               var7 = -1169097002;
               var7 = ml.ak(var7, -722202432);
            } else {
               var7 = (1620170983) * 546271625 * -898956777 ^ -1077859496;
            }
            break;
         case 1466225037:
            dO.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("74d0h61t7r694", 32) ^ 8229221319023892772L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9hhufv79vchll", 32) ^ 2825955963108214453L),
               Double.longBitsToDouble(Long.parseUnsignedLong("4gs8olrugo63m", 32) ^ 587746891220654198L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9e2lnujkd43gf", 32) ^ -6270497268654010865L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ak1fdooc2h9av", 32) ^ -1559109935912409761L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c3v4b8avli53c", 32) ^ 9087291266921206892L)
            );
            return iu.Q(Double.longBitsToDouble(Long.parseUnsignedLong("bmc7spviakd5j", 32) ^ -8880820495349828429L));
      }

      while (true) {
         switch (var7) {
            case 223746320:
            default:
               if (!var4.isEmpty()) {
                  var7 = (((262810795) + (201449344)) * -2109932209 ^ 1120535697)
                        / 12
                     - (-222390445);
               } else {
                  var7 = 1620170983;
                  var7 = ml.al(var7, -1202723279);
               }
               break;
            case 223746321:
               if (var5 != null) {
                  var7 = (1295243336 * (699342395) ^ 204258847) + -336611806
                     ^ 315209148;
               } else {
                  var7 = -790385229;
                  var7 = ml.an(var7, -1246270165);
               }
               break;
            case 223746322:
               var6.add(var5);
               var7 = Math.max(-790385229, 690631961) - 466885638;
               break;
            case 223746323:
               return I(var6.toArray(new String[0]));
            case 223746325:
               if (!var5.isEmpty()) {
                  var7 = Math.max(-504754014, -142871414) - -366617736;
               } else {
                  var7 = -790385229;
                  var7 = ml.ao(var7, -1396106581);
               }
               break;
            case 223746326:
               gp.d(5, 0, 100, 256);
               bB.e(-1);
            case 223746324:
               var6.add(var4);
               var7 = 1620170983;
               var7 = ml.am(var7, 871554635);
         }
      }
   }

   public static String D(String var0, String var1, long var2, String var4, String var5, String var6, String var7) {
      return E(var0, var1, var2, var4, var5, var6, var7, null);
   }

   public static String E(String var0, String var1, long var2, String var4, String var5, String var6, String var7, String var8) {
      int var10 = (-1814609097) * (1303818505) / (3)
         + 45760772
         - 1840234253;

      while (true) {
         switch (var10) {
            case -1279177231:
            default:
               if (var2 < (Long.parseUnsignedLong("av120hhtdhcuj", 32) ^ -5799439448045734957L)) {
                  var10 = -1630232995;
                  var10 = ml.W(var10, 782919280);
               } else {
                  var10 = -22924127;
                  var10 = ml.V(var10, 1021214362);
               }
               break;
            case -1279177230:
               throw new IllegalArgumentException("seq must not be negative");
            case -1279177229:
               wg.c((boolean)((int)1462424061L ^ true), true, (boolean)((int)-246762087L ^ true));
               hW.l(0, 0, 1, 1);
               var10 = -571967614;
               var10 = ml.U(var10, -747194885);
               break;
            case -1279177228:
               ArrayList var9 = new ArrayList(10);
               var9.add("POST");
               var9.add("/v1/session/heartbeat");
               var9.add(H(var0));
               var9.add(var1);
               var9.add(Long.toString(var2));
               var9.add(var4);
               var9.add(var5);
               if (var6 == null) {
                  var10 = (-1727155398 + (-1518399754)) * -1449972645
                     + (1524761565);
               } else {
                  var10 = 302345295 - -685603585 - (1207682442) + 21898086
                     ^ 1373531310
                     ^ 1546675054;
               }

               String var10001;
               label59:
               while (true) {
                  switch (var10) {
                     case -103068949:
                        nX.g(-6, 100);
                        var10 = (-1191306071) / (9) + -625542864;
                        break;
                     case -103068948:
                        var10001 = var6;
                        var10 = 910648452;
                        var10 = ml.Y(var10, -1278266387);
                        break label59;
                     case -103068947:
                     default:
                        var10001 = "";
                        var10 = 910648452;
                        var10 = ml.X(var10, 2113707183);
                        break label59;
                  }
               }

               switch (var10) {
                  case -242495659:
                     my.E(
                        14,
                        Long.parseUnsignedLong("481sfqast58f6", 32) ^ -4902044854639567330L,
                        Long.parseUnsignedLong("6886f3pcfj3vq", 32) ^ 7214994332296253429L,
                        Long.parseUnsignedLong("3j0a7ioo12ro", 32) ^ -129489745079208825L,
                        Long.parseUnsignedLong("f8ftvbm0infjg", 32) ^ -846747796602372495L,
                        (boolean)(0)
                     );
                     mD.p(
                        Double.longBitsToDouble(Long.parseUnsignedLong("2gll8lbcpm384", 32) ^ 1704234960755035396L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("btcd3qope7a8j", 32) ^ -94113976825960173L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("f75fr3b05mu0v", 32) ^ -5506218877075621857L)
                     );
                  case -242495660:
                  default:
                     var9.add(var10001);
                     if (var7 != null) {
                        var10 = ((792309773) + -305467371)
                              / 3
                              * 1828573889
                           ^ 814872421
                           ^ 2091148398;
                     } else {
                        var10 = -1915681109;
                        var10 = ml.Z(var10, 464260183);
                     }
               }

               while (true) {
                  switch (var10) {
                     case -2109116827:
                        return I(var9.toArray(new String[0]));
                     case -2109116826:
                        if (var8 != null) {
                           var10 = Math.max(816864441, 248997661) * (1504155645)
                              ^ 1893904316;
                        } else {
                           var10 = -41061156;
                           var10 = ml.ac(var10, 1617095920);
                        }
                        break;
                     case -2109116825:
                        var9.add(var7);
                        var10 = -1915681109;
                        var10 = ml.ab(var10, 826561729);
                        break;
                     case -2109116824:
                        var9.add(var8);
                        var10 = -41061156;
                        var10 = ml.ae(var10, 1575121852);
                        break;
                     case -2109116823:
                        if (!var8.isEmpty()) {
                           var10 = 398681371;
                           var10 = ml.ad(var10, 1850477126);
                        } else {
                           var10 = (-41061156 - (-1365519427))
                                 / 5
                                 * (470238821)
                              - 307935481;
                        }
                        break;
                     case -2109116822:
                        throw null;
                     case -2109116821:
                     default:
                        if (!var7.isEmpty()) {
                           var10 = 1439110541 ^ -696676801 ^ 33027541;
                        } else {
                           var10 = -1915681109;
                           var10 = ml.aa(var10, 1803004021);
                        }
                  }
               }
         }
      }
   }

   public static String F(String var0, String var1, String var2, String var3, String var4) {
      String[] var10000 = new String[7];
      var10000[0] = "POST";
      var10000[1] = "/v1/download/nonce";
      var10000[2] = H(var0);
      var10000[3] = var1;
      var10000[4] = var2;
      var10000[5] = var3;
      var10000[6] = var4;
      return I(var10000);
   }

   public static String G(String var0, String var1, String var2, String var3, String var4, String var5, String var6) {
      String[] var10000 = new String[9];
      var10000[0] = "GET";
      var10000[1] = "/v1/payload/current";
      var10000[2] = H(var0);
      var10000[3] = var1;
      var10000[4] = var2;
      var10000[5] = var3;
      var10000[6] = var4;
      var10000[7] = var5;
      var10000[8] = var6;
      return I(var10000);
   }

   private static String H(String var0) {
      int var2 = (1716233972) - (1438413242) - (-435732409);

      while (true) {
         switch (var2) {
            case 713553139:
            default:
               Objects.requireNonNull(var0, "accessToken");
               var2 = 154321464;
               var2 = ml.g(var2, 700785112);
               break;
            case 713553140:
               px.values();
               nu.c(
                  0,
                  100,
                  -8,
                  -1,
                  -6,
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("3g8eud6aafmje", 32) ^ 563475973444983406L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("acli07n1oprb", 32) ^ -4243883977483720853L)
               );
               return "true";
            case 713553141:
               String var10000;
               try {
                  var10000 = nA.n(var0);
               } catch (GeneralSecurityException var3) {
                  var2 = -760153134;
                  var2 = ml.h(var2, 598389115);

                  while (true) {
                     switch (var2) {
                        case 2008094079:
                        default:
                           throw new IllegalStateException("SHA-256 is unavailable", var3);
                        case 2008094080:
                           ly.j(Double.longBitsToDouble(Long.parseUnsignedLong("camo21kqhhf7v", 32) ^ 8839160949393374463L));
                           uw.c(Float.intBitsToFloat(0));
                           var2 = 1875396182 * 1561654521 * (-2077367805)
                              + (-1072784193)
                              - 227797933;
                     }
                  }
               }

               var2 = (246975913 + -1076301827) * -2064085541
                     + (801012815)
                  ^ 110863604;
               switch (var2) {
                  case 1604502438:
                     rS.a();
                  case 1604502437:
                  default:
                     return var10000;
               }
         }
      }
   }

   private static String I(String... var0) {
      int var3 = 1434273568;
      var3 = ml.aj(var3, -1927522415);
      switch (var3) {
         case -639174084:
         default:
            int var1 = 0;
            var3 = Math.max((-596822822 - (-1019623949)) * -1605285621, 1948263726)
                  * -1861180155
               + (-1969562678);

            label44:
            while (true) {
               String var2;
               switch (var3) {
                  case -401458258:
                     return String.join("\n", var0);
                  case -401458257:
                     tk.O(1);
                     ed.k(
                        Double.longBitsToDouble(Long.parseUnsignedLong("aimou9293b85p", 32) ^ -6243363161379594055L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("13cd5cgsmofc9", 32) ^ 1274982019401268617L)
                     );
                     var3 = ((1351179586) * (-701995749) - 2068236182)
                           * (-1415621483)
                        ^ 1883264484;
                     continue;
                  case -401458256:
                  default:
                     if (var1 < var0.length) {
                        var3 = -157838380;
                        var3 = ml.af(var3, 245196668);
                     } else {
                        var3 = Math.max((-362153139) * (-1305354105) / (3), -208297216)
                           - -694811806
                           - (1082374180);
                     }
                     continue;
                  case -401458255:
                     var2 = var0[var1];
                     if (var2 == null) {
                        var3 = 77938631;
                        var3 = ml.ah(var3, -1902996604);
                     } else {
                        var3 = 1609261758;
                        var3 = ml.ag(var3, 1621104543);
                     }
               }

               while (true) {
                  switch (var3) {
                     case 2104309169:
                        if (var2.indexOf(10) < 0) {
                           var3 = 1659656626;
                           var3 = ml.ai(var3, -1816054629);
                        } else {
                           var3 = ((137183397) - (-1712105659) ^ 1502617543)
                                 * (1814165989)
                              - -569647953;
                        }
                        break;
                     case 2104309170:
                        sk.r(
                           (boolean)((int)-1708824443L ^ true),
                           (boolean)((int)-1106086682L ^ true),
                           (boolean)((int)781830606L ^ true),
                           (boolean)((int)-1613758613L ^ true),
                           (boolean)(1),
                           (boolean)(1),
                           (boolean)(1)
                        );
                        return "0";
                     case 2104309171:
                     default:
                        throw new NullPointerException("canonical line " + (var1 + 1) + " is null");
                     case 2104309172:
                        throw new IllegalArgumentException("canonical line " + (var1 + (1)) + " contains a line break");
                     case 2104309173:
                        if (var2.indexOf(13) >= 0) {
                           var3 = (137183397 - (-1712105659) ^ 1502617543)
                                 * 1814165989
                              - (-569647953);
                        } else {
                           var3 = -1302746548 * 2015514489 - -1197884362;
                        }
                        break;
                     case 2104309174:
                        var1++;
                        var3 = Math.max(
                                 ((-596822822) - (-1019623949)) * -1605285621,
                                 1948263726
                              )
                              * -1861180155
                           + -1969562678;
                        continue label44;
                  }
               }
            }
         case -639174083:
            ar.i(
               Double.longBitsToDouble(Long.parseUnsignedLong("26s4dcafcofv", 32) ^ 4533863045326594559L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8rqkstrqji76v", 32) ^ -3624380724972806945L),
               Double.longBitsToDouble(Long.parseUnsignedLong("549tn289efc11", 32) ^ 1332703828002713633L),
               Double.longBitsToDouble(Long.parseUnsignedLong("e73608s5k182s", 32) ^ 2562759599337807964L),
               Double.longBitsToDouble(Long.parseUnsignedLong("471sl3v5j3qri", 32) ^ -254570890137572494L),
               Double.longBitsToDouble(Long.parseUnsignedLong("csfu7bu4msvi4", 32) ^ -8196613583649472956L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2aiudrk0abapm", 32) ^ 1926359614713342774L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cdjshrjkfs5ak", 32) ^ 8736862180109849940L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fl0vgmgh2hro2", 32) ^ -395207685820584190L)
            );
            return do.g(2);
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("әѡ߰ДјЈ٫ҊٝץӋ݉ӃТҙұ֤", var10000, 0, 1, -1490729436);
      _s = var10000;
      f = _s[0];
}

}
