package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.event.events.SafeWalkClipAtLedgeEvent;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.CodeSource;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.ProtectionDomain;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Objects;

public final class qU {
   public static final String a;
   public static final long b = 1048576L;
   private static final String c;
   private final String d;
   private final Path e;
private qU(String var1, Path var2) {
      this.d = Objects.requireNonNull(var1, "loaderSha256");
      this.e = var2;
   }

   public static qU a() {
      return new qU("DEV", null);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static qU b(Class<?> var0) throws IOException {
      int var5 = 879241884;
      var5 = ko.C(var5, 1327979867);

      while (true) {
         switch (var5) {
            case 851361178:
               cB.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e93s5f9p496ka", 32) ^ 2636722867798317706L),
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("7j8228nb9ndvs", 32) ^ -4161253187969632260L)
               );
               var5 = -942049306;
               var5 = ko.o(var5, -962154208);
               break;
            case 851361179:
            default:
               Objects.requireNonNull(var0, "anchor");
               ProtectionDomain var1 = var0.getProtectionDomain();
               if (var1 == null) {
                  var5 = 1835146622;
                  var5 = ko.q(var5, 959022833);
               } else {
                  var5 = (-1835024846) * 1070760661 - (-2045231060);
               }

               CodeSource var10000;
               switch (var5) {
                  case -362126482:
                     var10000 = var1.getCodeSource();
                     var5 = -1325511510;
                     var5 = ko.r(var5, -1517150164);
                     break;
                  case -362126481:
                     throw null;
                  case -362126480:
                  default:
                     var10000 = null;
                     var5 = (-1325511510 / 15 ^ 489752787 ^ 1050992417)
                        - (170418774);
               }

               while (true) {
                  switch (var5) {
                     case -821696787:
                        dt.i(
                           Float.intBitsToFloat(-1050673152),
                           Float.intBitsToFloat(1073741824),
                           (boolean)((int)1941334018L ^ true)
                        );
                        eH.s(Long.parseUnsignedLong("fjdtgc8ljvbq5", 32) ^ -452699301848567996L);
                        var5 = -47554654;
                        var5 = ko.p(var5, 1302781657);
                        break;
                     case -821696786:
                     default:
                        CodeSource var2 = var10000;
                        var5 = -71758289;
                        var5 = ko.s(var5, -988963861);

                        label102:
                        while (true) {
                           URI var33;
                           switch (var5) {
                              case 513627036:
                              default:
                                 label97: {
                                    try {
                                       if (var2 == null) {
                                          break label97;
                                       }
                                    } catch (URISyntaxException var10) {
                                       var32 = var10;
                                       var5 = 2071017492 / 6
                                          + (-820265188);
                                       break label102;
                                    }

                                    var5 = 335965515 + (784297251) - 606635726;
                                    continue;
                                 }

                                 var5 = 200127712 - -313499326;
                                 continue;
                              case 513627037:
                                 try {
                                    var33 = var2.getLocation().toURI();
                                 } catch (URISyntaxException var7) {
                                    var32 = var7;
                                    var5 = 2071017492 / 6
                                       + (-820265188);
                                    break label102;
                                 }

                                 var5 = 1060427960;
                                 var5 = ko.v(var5, -1807822120);
                                 break;
                              case 513627038:
                                 try {
                                    var33 = null;
                                 } catch (URISyntaxException var8) {
                                    var32 = var8;
                                    var5 = 2071017492 / 6
                                       + (-820265188);
                                    break label102;
                                 }

                                 var5 = 1060427960;
                                 var5 = ko.u(var5, -1001537671);
                                 break;
                              case 513627039:
                                 throw null;
                              case 513627040:
                                 label91: {
                                    try {
                                       if (var2.getLocation() != null) {
                                          break label91;
                                       }
                                    } catch (URISyntaxException var9) {
                                       var32 = var9;
                                       var5 = 2071017492 / 6
                                          + (-820265188);
                                       break label102;
                                    }

                                    var5 = 1214910006;
                                    var5 = ko.t(var5, 1095419986);
                                    continue;
                                 }

                                 var5 = Math.max(
                                       ((1557626343) - 657008022) / 11,
                                       -822705456
                                    )
                                    ^ 444341829;
                                 continue;
                           }

                           switch (var5) {
                              case -608625952:
                                 av.a();
                                 SafeWalkClipAtLedgeEvent.get((boolean)((int)341073007L ^ true));
                                 return null;
                              case -608625951:
                              default:
                                 URI var3;
                                 try {
                                    var3 = var33;
                                 } catch (URISyntaxException var6) {
                                    var32 = var6;
                                    var5 = 2071017492 / 6
                                       + (-820265188);
                                    break label102;
                                 }

                                 var5 = -1306446472;
                                 var5 = ko.w(var5, -811542880);

                                 while (true) {
                                    switch (var5) {
                                       case 1156099984:
                                       default:
                                          var5 = 486843879;
                                          var5 = ko.x(var5, -1165874257);
                                          break;
                                       case 1156099985:
                                          G.n(1);
                                          jV.d(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("a54q5vdgqcko4", 32) ^ -7101255241455742204L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("filp7upa1ehrq", 32) ^ -5083675615444908166L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9ur0kn2j23cu7", 32) ^ -2347478522473106489L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5rajookj9iqs9", 32) ^ 7082606152145005449L),
                                             (boolean)((int)2135141330L ^ true)
                                          );
                                       case 1156099989:
                                          if (!"file".equalsIgnoreCase(var3.getScheme())) {
                                             var5 = -2011744605;
                                             var5 = ko.B(var5, 1255517814);
                                          } else {
                                             var5 = 1233960238;
                                             var5 = ko.A(var5, -547488999);
                                          }
                                          break;
                                       case 1156099986:
                                          return c(Path.of(var3));
                                       case 1156099987:
                                          if (var3 != null) {
                                             var5 = 1344780081;
                                             var5 = ko.z(var5, -1664631080);
                                          } else {
                                             var5 = -2011744605;
                                             var5 = ko.y(var5, -295299540);
                                          }
                                          break;
                                       case 1156099988:
                                          return a();
                                    }
                                 }
                           }
                        }

                        while (true) {
                           switch (var5) {
                              case -475095606:
                              default:
                                 URISyntaxException var4 = var32;
                                 throw new IOException("Loader code source path is invalid", var4);
                              case -475095605:
                                 nA.a();
                                 var5 = (-737316392) * (450535989) ^ 1548767255;
                           }
                        }
                  }
               }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static qU c(Path var0) throws IOException {
      int var7 = -1114206746 / (5) - 1845991465 - 769883604;
      Path var1;

      var7 = switch (var7) {
         case 1456250877 -> throw null;
         default -> {
            var1 = Objects.requireNonNull(var0, "path").toAbsolutePath().normalize();
            if (Files.isRegularFile(var1)) {
               yield Math.max(1269886358, 1598831338) + (1839457614);
            } else {
               var7 = 116101204;
               yield ko.G(var7, -507383043);
            }
         }
      };

      while (true) {
         switch (var7) {
            case -856678345:
               throw null;
            case -856678344:
            default:
               if (!var1.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar")) {
                  var7 = 116101204;
                  var7 = ko.I(var7, 47663025);
               } else {
                  var7 = 1740660458;
                  var7 = ko.H(var7, -697003469);
               }
               break;
            case -856678343:
               MessageDigest var2 = h();
               byte[] var3 = new byte[16384];
               InputStream var4 = Files.newInputStream(var1);
               var7 = (484006458) * (1218687033) ^ -370829130;

               while (true) {
                  switch (var7) {
                     case 1958702683:
                        return null;
                     case 1958702684:
                  }

                  label116: {
                     Throwable var10000;
                     label117: {
                        int var5;
                        label101: {
                           label100: {
                              try {
                                 if ((var5 = var4.read(var3)) == -1) {
                                    break label100;
                                 }
                              } catch (Throwable var10) {
                                 var10000 = var10;
                                 var7 = -1482097952;
                                 var7 = ko.O(var7, 530354281);
                                 switch (var7) {
                                    case -711171269:
                                       return a();
                                    case -711171268:
                                    default:
                                       break label117;
                                 }
                              }

                              var7 = (1631724756) - (-1710503496) - (-450605585);
                              break label101;
                           }

                           var7 = (1122521630 + (464074262)) / 14
                              ^ -455914054;
                        }

                        label83:
                        while (true) {
                           switch (var7) {
                              case -502133462:
                                 return new qU(HexFormat.of().formatHex(var2.digest()), var1);
                              case -502133461:
                                 tV.a();
                                 ct.D(
                                    11,
                                    2,
                                    8,
                                    -4,
                                    1000,
                                    -1
                                 );
                              case -502133463:
                                 var4.close();
                                 var7 = -392406060;
                                 var7 = ko.K(var7, 109445682);
                                 break;
                              case -502133460:
                                 if (var4 != null) {
                                    var7 = 1978906249 - -355468555 + (1458459029);
                                 } else {
                                    var7 = -392406060;
                                    var7 = ko.J(var7, -1264643383);
                                 }
                                 break;
                              case -502133459:
                              default:
                                 try {
                                    var2.update(var3, 0, var5);
                                    break label116;
                                 } catch (Throwable var9) {
                                    var10000 = var9;
                                    var7 = -1482097952;
                                    var7 = ko.O(var7, 530354281);
                                    switch (var7) {
                                       case -711171269:
                                          return a();
                                       case -711171268:
                                       default:
                                          break label83;
                                    }
                                 }
                           }
                        }
                     }

                     Throwable var11 = var10000;
                     if (var4 != null) {
                        var7 = -278907948;
                        var7 = ko.L(var7, 42261697);
                     } else {
                        var7 = Math.max((821753656) / (16), -1253303972)
                           + 1398814939;
                     }

                     while (true) {
                        switch (var7) {
                           case 1450174540:
                           default:
                              try {
                                 var4.close();
                              } catch (Throwable var8) {
                                 var7 = -1084341039;
                                 var7 = ko.P(var7, 2018691811);
                                 switch (var7) {
                                    case -1347195557:
                                       throw null;
                                    case -1347195556:
                                    default:
                                       var11.addSuppressed(var8);
                                       var7 = 821753656;
                                       var7 = ko.N(var7, -832780599);
                                       continue;
                                 }
                              }

                              var7 = 2086228816;
                              var7 = ko.M(var7, -1366243245);
                              break;
                           case 1450174541:
                              var7 = Math.max((821753656) / 16, -1253303972)
                                 + (1398814939);
                              break;
                           case 1450174542:
                              throw var11;
                           case 1450174543:
                              gt.n(
                                 (boolean)((int)-407800587L ^ true),
                                 (boolean)((int)-29561379L ^ true),
                                 (boolean)((int)-1396631293L ^ true),
                                 (boolean)((int)-1022863541L ^ true),
                                 (boolean)((int)1157259680L ^ true),
                                 (boolean)(0),
                                 (boolean)(1)
                              );
                              qk.c(Double.longBitsToDouble(Long.parseUnsignedLong("e4nftpnf235gv", 32) ^ -2135271587666880993L));
                              var7 = 651937774;
                              var7 = ko.F(var7, 1944290402);
                        }
                     }
                  }

                  var7 = (484006458) * 1218687033 ^ -370829130;
               }
            case -856678342:
               return a();
         }
      }
   }

   public String d() {
      return this.d;
   }

   public boolean e() {
      int var1 = Math.max((-872827070) - -2134062829 - (-1860231894), -1659110601)
         + (314583780);

      while (true) {
         int var10000;
         switch (var1) {
            case -858915865:
               throw null;
            case -858915864:
               var10000 = 1;
               var1 = 1310051427;
               var1 = ko.R(var1, 992694369);
               break;
            case -858915863:
            default:
               if (this.e == null) {
                  var1 = 2005436703;
                  var1 = ko.Q(var1, -100581408);
               } else {
                  var1 = (10468685) - (-1645559269) + (1780023480);
               }
               continue;
            case -858915862:
               var10000 = 0;
               var1 = Math.max(1310051427, -1517843643) ^ 461171774;
         }

         switch (var1) {
            case 1432952926:
               oV.f(0, -1, 0);
            case 1432952925:
            default:
               return (boolean)var10000;
         }
      }
   }

   public String f(String var1, long var2, long var4) throws IOException {
      int var10 = 1891194801;
      var10 = ko.n(var10, -195162485);

      while (true) {
         switch (var10) {
            case 1673724921:
            default:
               Objects.requireNonNull(var1, "challengeId");
               if (this.e == null) {
                  var10 = -1126170702;
                  var10 = ko.a(var10, 513654409);
               } else {
                  var10 = (-1438364513 - (439976132) - -1014375799)
                        * (112182293)
                     + (22966341);
               }
               break;
            case 1673724922:
               if (var2 >= (Long.parseUnsignedLong("ce0s9ti9i1edk", 32) ^ -4106286786058077772L)) {
                  var10 = (
                           (1582751018) * -852021809 / (13)
                              ^ -2141469332
                        )
                        - -2102711487
                     ^ -1805550745;
               } else {
                  var10 = 839520072;
                  var10 = ko.c(var10, -308251748);
               }
               break;
            case 1673724923:
               if (var4 > (Long.parseUnsignedLong("86e3n7odhk5sn", 32) ^ -8991305547418822761L)) {
                  var10 = 261234695 * (851586481) * -1462306523 - (-1074793193);
               } else {
                  var10 = ((839520072 - 613866649) / (15) - (1719533366))
                        * 718160473
                     + (1836250051);
               }
               break;
            case 1673724924:
               if (var4 <= (Long.parseUnsignedLong("b3rjsqcjg2scn", 32) ^ -5625421638203772521L)) {
                  var10 = -185606416;
                  var10 = ko.e(var10, -374168730);
               } else {
                  var10 = 839520072;
                  var10 = ko.d(var10, -1514478116);
               }
               break;
            case 1673724926:
               throw new IOException("Loader proof range falls outside the loader JAR");
            case 1673724927:
               if (!Files.isRegularFile(this.e)) {
                  var10 = 254683958;
                  var10 = ko.b(var10, 1384164836);
               } else {
                  var10 = Math.max(-2101494211 ^ -263308353, -434395085)
                     + -254837128;
               }
               break;
            case 1673724928:
               InputStream var7 = Files.newInputStream(this.e);
               var10 = -1782779223 ^ -1633966423 ^ -218077315;
               switch (var10) {
                  case -131648644:
                     break;
                  case -131648643:
                  default:
                     byte[] var6;
                     try {
                        var7.skipNBytes(var2);
                        var6 = var7.readNBytes((int)var4);
                     } catch (Throwable var12) {
                        var10 = -1403732985 ^ 1246766645 ^ 1702783896;
                        switch (var10) {
                           case -2089094742:
                           default:
                              Throwable var8 = var12;
                              if (var7 != null) {
                                 var10 = (839550310) * -8249205 ^ -1279050186;
                              } else {
                                 var10 = 1123670669;
                                 var10 = ko.i(var10, -1154411904);
                              }

                              label95:
                              while (true) {
                                 switch (var10) {
                                    case 1743523921:
                                       qk.w(Double.longBitsToDouble(Long.parseUnsignedLong("6pn5vteeiikj7", 32) ^ 7844355669647512167L));
                                       vK.d(
                                          -1,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("2o11034dsjjph", 32) ^ 3171695329788153649L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5q055g5ej0p7r", 32) ^ 6701538220560114939L)
                                       );
                                       return "value";
                                    case 1743523922:
                                       throw var8;
                                    case 1743523923:
                                       var10 = 1123670669;
                                       var10 = ko.k(var10, 2006718443);
                                       continue;
                                    case 1743523924:
                                 }

                                 try {
                                    var7.close();
                                 } catch (Throwable var11) {
                                    var10 = (1616253143) / 10 * (-1978918509)
                                       - 1920097320;
                                    switch (var10) {
                                       case 997462942:
                                       default:
                                          var8.addSuppressed(var11);
                                          var10 = 1123670669;
                                          var10 = ko.l(var10, 1659287142);
                                          continue;
                                       case 997462943:
                                          break label95;
                                    }
                                 }

                                 var10 = 835324924;
                                 var10 = ko.j(var10, 1041225235);
                              }
                           case -2089094741:
                              bR.h(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4379v9f5kbuju", 32) ^ -113364820848936322L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("c1tcqse7k2fup", 32) ^ 9152892119852072921L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9q5eqkkpgl2p5", 32) ^ 2514656370017078053L),
                                 -5
                              );
                              AutoTotemContract.needsOffhandRefill();
                              return "1";
                        }
                     }

                     var10 = (403716539) * -335152817
                        + (-233601129)
                        - (-1508634732);

                     while (true) {
                        switch (var10) {
                           case 97463223:
                              py.E(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4joo5e3bigib6", 32) ^ 8508150103237216614L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("dcpe84fg4na0u", 32) ^ 7603703602297415710L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8f4k6ji4uik2h", 32) ^ 4062957820728397905L),
                                 -10398,
                                 2,
                                 -723
                              );
                           case 97463224:
                           default:
                              if (var7 != null) {
                                 var10 = -988586952;
                                 var10 = ko.g(var10, 727807166);
                              } else {
                                 var10 = (Math.max(-1053064831, 1468294317) ^ -1582243954)
                                       * -1893134103
                                    ^ -494622366;
                              }
                              break;
                           case 97463225:
                              if (var6.length != var4) {
                                 var10 = -955953310;
                                 var10 = ko.m(var10, -886430060);
                              } else {
                                 var10 = (-1498236404 - -353991883) * (-97849461)
                                       - (-444215690)
                                    ^ -1424254213;
                              }
                              break;
                           case 97463226:
                              throw new IOException("Loader JAR is shorter than the proof range");
                           case 97463227:
                              var7.close();
                              var10 = -1053064831;
                              var10 = ko.h(var10, 149837846);
                              break;
                           case 97463228:
                              return g(var1, var6);
                        }
                     }
               }
            case 1673724925:
               ol.q(
                  Double.longBitsToDouble(Long.parseUnsignedLong("c1ot30osodv3r", 32) ^ -4547611951583789957L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2d6gsbeugait5", 32) ^ 2781566900193545125L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fvg3gvc83it3s", 32) ^ 4620817441293431932L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a7i2pkn89kldb", 32) ^ 2028970200834659755L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("62pbmu43vhjbj", 32) ^ -2407887648166720141L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("emhr7jt20knjk", 32) ^ -3123413882819158412L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("me6sbgpfg7qm", 32) ^ 5431864914135752534L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ab8hs0m10b0pm", 32) ^ -6511576116870413514L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7ug0nf5mhoe9m", 32) ^ 4661251424617511222L)
               );
               as.L(-1, Float.intBitsToFloat(-1082130432));
               return "value";
            case 1673724929:
               throw new IOException("Loader JAR is not a regular file");
            case 1673724930:
               if (var2 > Files.size(this.e) - var4) {
                  var10 = 839520072;
                  var10 = ko.f(var10, 997423641);
               } else {
                  var10 = (-2092133728) * 1287064007 ^ 1909366368;
               }
               break;
            case 1673724931:
               throw new IOException("No loader JAR to prove in a dev identity");
         }
      }
   }

   public static String g(String var0, byte[] var1) {
      MessageDigest var2 = h();
      var2.update("alice-loader-range-v1|".getBytes(StandardCharsets.UTF_8));
      var2.update(var0.getBytes(StandardCharsets.UTF_8));
      var2.update((byte)(124));
      var2.update(var1);
      return HexFormat.of().formatHex(var2.digest());
   }

   private static MessageDigest h() {
      int var1 = 1548960518;
      var1 = ko.E(var1, 660557518);
      switch (var1) {
         case 173344249:
            lN.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("2c6b7fsvmhcv5", 32) ^ 7368002786600465381L),
               Double.longBitsToDouble(Long.parseUnsignedLong("etc620m8t6pm6", 32) ^ -5866851085379737914L),
               Double.longBitsToDouble(Long.parseUnsignedLong("46os2m0cevr11", 32) ^ 252063797000268833L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c0sj1i0k31s5m", 32) ^ 9192517061194084534L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6d63nu4avv46m", 32) ^ 2781104647241175254L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2h4fo7oc46db7", 32) ^ 2923390578718881127L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f83ocs2j6f1n3", 32) ^ 5471606231282452195L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2u6paan825blv", 32) ^ 1219114672186371775L)
            );
         case 173344248:
         default:
            MessageDigest var10000;
            try {
               var10000 = MessageDigest.getInstance("SHA-256");
            } catch (GeneralSecurityException var2) {
               var1 = -887179679;
               var1 = ko.D(var1, 2115268232);
               switch (var1) {
                  case -2052203210:
                     throw null;
                  case -2052203209:
                  default:
                     throw new IllegalStateException("SHA-256 is unavailable", var2);
               }
            }

            var1 = -686358602 - (-1122049240);
            switch (var1) {
               case 435690637:
                  rQ.c(1, 3);
               case 435690638:
               default:
                  return var10000;
            }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("ҰԒؒڶݡߎԯѯ݉\u07bbڊщшХԑՉظّ֝ߥմՍԌܬўԠз", var10000, 0, 2, -309811952);
      _s = var10000;
      a = _s[0];
      c = _s[1];
}

}
