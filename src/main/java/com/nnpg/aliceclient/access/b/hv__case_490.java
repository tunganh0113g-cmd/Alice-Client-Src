package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BuildInventoryBridge;
import com.nnpg.aliceclient.core.proxy.Proxy;
import com.nnpg.aliceclient.core.proxy.ProxyType;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public final class hv {
   public static final int a = 60000;
   private static final int b = 8;
   private static final ExecutorService c = Executors.newFixedThreadPool(8, hv::j);
private hv() {
   }

   public static CompletableFuture<in> a(Proxy var0, int var1) {
      Objects.requireNonNull(var0, "proxy");
      b(var1);
      return CompletableFuture.supplyAsync(() -> d(var0, var1), c);
   }

   public static void b(int var0) {
      int var1 = -1259082709;
      var1 = qs.h(var1, 2016741380);

      while (true) {
         switch (var1) {
            case -649206259:
               throw null;
            case -649206258:
               if (var0 > (60000)) {
                  var1 = 1872267890;
                  var1 = qs.g(var1, 483192895);
               } else {
                  var1 = 28136945;
                  var1 = qs.f(var1, 962369867);
               }
               break;
            case -649206257:
            default:
               if (var0 >= (1)) {
                  var1 = 1808871900;
                  var1 = qs.e(var1, 2012562134);
               } else {
                  var1 = (1872267890) + 1155261996 + 618231155;
               }
               break;
            case -649206256:
               return;
            case -649206255:
               throw new IllegalArgumentException("timeout must be 1 to 60000 ms: " + var0);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static in c(Proxy var0, int var1) {
      int var10 = -1630443160;
      var10 = qs.F(var10, 2087968218);

      while (true) {
         switch (var10) {
            case -832760128:
            default:
               long var2 = System.nanoTime();
               long var4 = var2 + TimeUnit.MILLISECONDS.toNanos(var1);
               InetSocketAddress var6 = new InetSocketAddress(var0.getAddress(), var0.getPort());
               if (var6.isUnresolved()) {
                  var10 = (
                        Math.max(1002749311, -21505778) - -1291215217
                           ^ -449223074
                     )
                     + (-1368709978);
               } else {
                  var10 = 1061127809 + (-592570668);
               }

               IOException var10000;
               label301:
               switch (var10) {
                  case 468557140:
                  default:
                     return in.b("cannot resolve " + var0.getAddress());
                  case 468557141:
                     label298: {
                        label316: {
                           Socket var7;
                           try {
                              var7 = new Socket();
                           } catch (SocketTimeoutException var42) {
                              var10 = 636881547;
                              var10 = qs.D(var10, 438250571);
                              switch (var10) {
                                 case -1006803389:
                                 default:
                                    return in.b("timed out after " + var1 + " ms");
                                 case -1006803388:
                                    return null;
                              }
                           } catch (IOException var43) {
                              var10000 = var43;
                              var10 = 812078695;
                              var10 = qs.E(var10, -1514661150);
                              switch (var10) {
                                 case -179953308:
                                 default:
                                    break label301;
                                 case -179953307:
                                    break label316;
                              }
                           }

                           var10 = -1417590040;
                           var10 = qs.u(var10, 19848108);

                           label293:
                           while (true) {
                              label291:
                              switch (var10) {
                                 case 509690923:
                                    String var45;
                                    label283: {
                                       label282: {
                                          try {
                                             var7.setSoTimeout(g(var4, var1));
                                             var45 = e(var7, var0);
                                             if (var45 != null) {
                                                break label282;
                                             }
                                          } catch (Throwable var36) {
                                             var10000 = var36;
                                             var10 = -1226376482 * 1999371233 / (3)
                                                ^ -1758081672;
                                             switch (var10) {
                                                case 1294170828:
                                                   break label298;
                                                case 1294170829:
                                                default:
                                                   break label291;
                                             }
                                          } catch (SocketTimeoutException var37) {
                                             var10 = 636881547;
                                             var10 = qs.D(var10, 438250571);
                                             switch (var10) {
                                                case -1006803389:
                                                default:
                                                   return in.b("timed out after " + var1 + " ms");
                                                case -1006803388:
                                                   return null;
                                             }
                                          } catch (IOException var38) {
                                             var10000 = var38;
                                             var10 = 812078695;
                                             var10 = qs.E(var10, -1514661150);
                                             switch (var10) {
                                                case -179953308:
                                                default:
                                                   break label301;
                                                case -179953307:
                                                   break label293;
                                             }
                                          }

                                          var10 = Math.max(-424388777, -1811336240)
                                             - -933408220
                                             - 238211427;
                                          break label283;
                                       }

                                       var10 = 1530074843;
                                       var10 = qs.y(var10, -52014945);
                                    }

                                    in var129;
                                    switch (var10) {
                                       case 270808014:
                                          try {
                                             var129 = in.b(var45);
                                          } catch (Throwable var30) {
                                             var10000 = var30;
                                             var10 = -1226376482 * 1999371233 / (3)
                                                ^ -1758081672;
                                             switch (var10) {
                                                case 1294170828:
                                                   break label298;
                                                case 1294170829:
                                                default:
                                                   break label291;
                                             }
                                          } catch (SocketTimeoutException var31) {
                                             var10 = 636881547;
                                             var10 = qs.D(var10, 438250571);
                                             switch (var10) {
                                                case -1006803389:
                                                default:
                                                   return in.b("timed out after " + var1 + " ms");
                                                case -1006803388:
                                                   return null;
                                             }
                                          } catch (IOException var32) {
                                             var10000 = var32;
                                             var10 = 812078695;
                                             var10 = qs.E(var10, -1514661150);
                                             switch (var10) {
                                                case -179953308:
                                                default:
                                                   break label301;
                                                case -179953307:
                                                   break label293;
                                             }
                                          }

                                          var10 = (
                                                Math.max((1564307765) - (1189923627), -1465708386)
                                                   ^ 353205481
                                             )
                                             - -2142934200
                                             + (412871296);
                                          break;
                                       case 270808015:
                                          throw null;
                                       case 270808016:
                                       default:
                                          try {
                                             var129 = in.a(h(var2), (boolean)(1));
                                          } catch (Throwable var33) {
                                             var10000 = var33;
                                             var10 = -1226376482 * 1999371233 / (3)
                                                ^ -1758081672;
                                             switch (var10) {
                                                case 1294170828:
                                                   break label298;
                                                case 1294170829:
                                                default:
                                                   break label291;
                                             }
                                          } catch (SocketTimeoutException var34) {
                                             var10 = 636881547;
                                             var10 = qs.D(var10, 438250571);
                                             switch (var10) {
                                                case -1006803389:
                                                default:
                                                   return in.b("timed out after " + var1 + " ms");
                                                case -1006803388:
                                                   return null;
                                             }
                                          } catch (IOException var35) {
                                             var10000 = var35;
                                             var10 = 812078695;
                                             var10 = qs.E(var10, -1514661150);
                                             switch (var10) {
                                                case -179953308:
                                                default:
                                                   break label301;
                                                case -179953307:
                                                   break label293;
                                             }
                                          }

                                          var10 = (
                                                Math.max(1564307765 - 1189923627, -1465708386)
                                                   ^ 353205481
                                             )
                                             - (-2142934200)
                                             + (412871296);
                                    }

                                    while (true) {
                                       switch (var10) {
                                          case -1682679269:
                                          default:
                                             in var47;
                                             try {
                                                var47 = var129;
                                             } catch (Throwable var27) {
                                                var10000 = var27;
                                                var10 = -1226376482 * 1999371233 / (3)
                                                   ^ -1758081672;
                                                switch (var10) {
                                                   case 1294170828:
                                                      break label298;
                                                   case 1294170829:
                                                   default:
                                                      break label291;
                                                }
                                             } catch (SocketTimeoutException var28) {
                                                var10 = 636881547;
                                                var10 = qs.D(var10, 438250571);
                                                switch (var10) {
                                                   case -1006803389:
                                                   default:
                                                      return in.b("timed out after " + var1 + " ms");
                                                   case -1006803388:
                                                      return null;
                                                }
                                             } catch (IOException var29) {
                                                var10000 = var29;
                                                var10 = 812078695;
                                                var10 = qs.E(var10, -1514661150);
                                                switch (var10) {
                                                   case -179953308:
                                                   default:
                                                      break label301;
                                                   case -179953307:
                                                      break label293;
                                                }
                                             }

                                             var10 = (1845018184) / (7) + (-1244256427);

                                             while (true) {
                                                switch (var10) {
                                                   case -980682401:
                                                   default:
                                                      try {
                                                         var7.close();
                                                      } catch (SocketTimeoutException var22) {
                                                         var10 = 636881547;
                                                         var10 = qs.D(var10, 438250571);
                                                         switch (var10) {
                                                            case -1006803389:
                                                            default:
                                                               return in.b("timed out after " + var1 + " ms");
                                                            case -1006803388:
                                                               return null;
                                                         }
                                                      } catch (IOException var23) {
                                                         var10000 = var23;
                                                         var10 = 812078695;
                                                         var10 = qs.E(var10, -1514661150);
                                                         switch (var10) {
                                                            case -179953308:
                                                            default:
                                                               break label301;
                                                            case -179953307:
                                                               break label293;
                                                         }
                                                      }

                                                      var10 = -665309228;
                                                      var10 = qs.z(var10, -1913072469);
                                                      break;
                                                   case -980682400:
                                                      return var47;
                                                   case -980682399:
                                                      rp.m(-4);
                                                      var10 = (
                                                            Math.max(
                                                                  -923215556 * -297958545,
                                                                  1723303128
                                                               )
                                                               ^ -931650422
                                                         )
                                                         - -532972759;
                                                }
                                             }
                                          case -1682679268:
                                             pG.J(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("98h316tjru783", 32) ^ -3143405649312932605L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5s29777slkjem", 32) ^ 2174437325039881686L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("6svnf5e2j1fqe", 32) ^ 5876897533962272590L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("dmlki9rqa1so", 32) ^ 4119303350349268888L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("2r0gq51lq7585", 32) ^ 1324650001307243781L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("apu6ees0ce94e", 32) ^ -1371119076024834930L)
                                             );
                                             oh.f(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("9nc1nbdhkl501", 32) ^ 2612148649522271233L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ade5v2p3haj21", 32) ^ -1821495946868601791L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ehtvuol0n30ce", 32) ^ -6271263832930156146L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("99f445lpqondi", 32) ^ 6101396925929250226L)
                                             );
                                             var10 = 284643344;
                                             var10 = qs.s(var10, -1197504951);
                                       }
                                    }
                                 case 509690924:
                                    in var8;
                                    try {
                                       var8 = in.a(h(var2), (boolean)((int)1674390331L ^ true));
                                    } catch (Throwable var24) {
                                       var10000 = var24;
                                       var10 = -1226376482 * 1999371233 / (3)
                                          ^ -1758081672;
                                       switch (var10) {
                                          case 1294170828:
                                             break label298;
                                          case 1294170829:
                                          default:
                                             break label291;
                                       }
                                    } catch (SocketTimeoutException var25) {
                                       var10 = 636881547;
                                       var10 = qs.D(var10, 438250571);
                                       switch (var10) {
                                          case -1006803389:
                                          default:
                                             return in.b("timed out after " + var1 + " ms");
                                          case -1006803388:
                                             return null;
                                       }
                                    } catch (IOException var26) {
                                       var10000 = var26;
                                       var10 = 812078695;
                                       var10 = qs.E(var10, -1514661150);
                                       switch (var10) {
                                          case -179953308:
                                          default:
                                             break label301;
                                          case -179953307:
                                             break label293;
                                       }
                                    }

                                    var10 = 1345149662;
                                    var10 = qs.x(var10, 1227524948);

                                    while (true) {
                                       switch (var10) {
                                          case 4682517:
                                             return var8;
                                          case 4682518:
                                             sR.l(
                                                16362,
                                                1,
                                                1,
                                                6,
                                                2,
                                                (boolean)((int)-154199103L ^ true),
                                                8,
                                                31,
                                                1
                                             );
                                             var10 = -1341206720;
                                             var10 = qs.r(var10, -545798881);
                                             continue;
                                          case 4682519:
                                       }

                                       try {
                                          var7.close();
                                       } catch (SocketTimeoutException var20) {
                                          var10 = 636881547;
                                          var10 = qs.D(var10, 438250571);
                                          switch (var10) {
                                             case -1006803389:
                                             default:
                                                return in.b("timed out after " + var1 + " ms");
                                             case -1006803388:
                                                return null;
                                          }
                                       } catch (IOException var21) {
                                          var10000 = var21;
                                          var10 = 812078695;
                                          var10 = qs.E(var10, -1514661150);
                                          switch (var10) {
                                             case -179953308:
                                             default:
                                                break label301;
                                             case -179953307:
                                                break label293;
                                          }
                                       }

                                       var10 = ((1033762367) + 55009353 ^ -317045675) * 1191726919
                                          ^ -633397922;
                                    }
                                 case 509690926:
                                    py.D(
                                       (boolean)(0),
                                       (boolean)((int)2099540029L ^ true),
                                       Long.parseUnsignedLong("71eakqds8kkdf", 32) ^ 8122616670176563631L,
                                       Long.parseUnsignedLong("40euslvmsvsh2", 32) ^ 4628535690220532259L,
                                       10,
                                       31
                                    );
                                    lN.f(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("afft7ik8mk54i", 32) ^ 7464056216120595602L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("261283djgi63e", 32) ^ 7159958265118922862L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("dokj7ivbre33d", 32) ^ -2039453779388593043L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("bhq4abe6acdh4", 32) ^ -518887731248089564L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8mpqaj7iq00vf", 32) ^ -8401664554993450001L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("9lbtopfhk79vh", 32) ^ -7300413285113550863L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8lbldu03jctnl", 32) ^ -5377669658609027339L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4h0er4bdukn89", 32) ^ 5224697985491426569L)
                                    );
                                 case 509690925:
                                 default:
                                    label290: {
                                       label289: {
                                          try {
                                             var7.connect(var6, g(var4, var1));
                                             if (var0.getType() != ProxyType.SOCKS4) {
                                                break label289;
                                             }
                                          } catch (Throwable var39) {
                                             var10000 = var39;
                                             var10 = -1226376482 * 1999371233 / (3)
                                                ^ -1758081672;
                                             switch (var10) {
                                                case 1294170828:
                                                   break label298;
                                                case 1294170829:
                                                default:
                                                   break label290;
                                             }
                                          } catch (SocketTimeoutException var40) {
                                             var10 = 636881547;
                                             var10 = qs.D(var10, 438250571);
                                             switch (var10) {
                                                case -1006803389:
                                                default:
                                                   return in.b("timed out after " + var1 + " ms");
                                                case -1006803388:
                                                   return null;
                                             }
                                          } catch (IOException var41) {
                                             var10000 = var41;
                                             var10 = 812078695;
                                             var10 = qs.E(var10, -1514661150);
                                             switch (var10) {
                                                case -179953308:
                                                default:
                                                   break label301;
                                                case -179953307:
                                                   break label293;
                                             }
                                          }

                                          var10 = -858893617;
                                          var10 = qs.w(var10, -1138047766);
                                          continue;
                                       }

                                       var10 = 2146647938;
                                       var10 = qs.v(var10, 945915579);
                                       continue;
                                    }
                              }

                              Throwable var46;
                              try {
                                 var46 = var10000;
                              } catch (SocketTimeoutException var18) {
                                 var10 = 636881547;
                                 var10 = qs.D(var10, 438250571);
                                 switch (var10) {
                                    case -1006803389:
                                    default:
                                       return in.b("timed out after " + var1 + " ms");
                                    case -1006803388:
                                       return null;
                                 }
                              } catch (IOException var19) {
                                 var10000 = var19;
                                 var10 = 812078695;
                                 var10 = qs.E(var10, -1514661150);
                                 switch (var10) {
                                    case -179953308:
                                    default:
                                       break label301;
                                    case -179953307:
                                       break label293;
                                 }
                              }

                              var10 = 84584251;
                              var10 = qs.A(var10, 1553079598);

                              label242:
                              while (true) {
                                 switch (var10) {
                                    case -1885427805:
                                    default:
                                       try {
                                          var7.close();
                                       } catch (Throwable var15) {
                                          var10000 = var15;
                                          var10 = 683912069;
                                          var10 = qs.C(var10, -618865487);

                                          while (true) {
                                             switch (var10) {
                                                case 2059814225:
                                                default:
                                                   try {
                                                      Throwable var9 = var10000;
                                                      var46.addSuppressed(var9);
                                                   } catch (SocketTimeoutException var13) {
                                                      var10 = 636881547;
                                                      var10 = qs.D(var10, 438250571);
                                                      switch (var10) {
                                                         case -1006803389:
                                                         default:
                                                            return in.b("timed out after " + var1 + " ms");
                                                         case -1006803388:
                                                            return null;
                                                      }
                                                   } catch (IOException var14) {
                                                      var10000 = var14;
                                                      var10 = 812078695;
                                                      var10 = qs.E(var10, -1514661150);
                                                      switch (var10) {
                                                         case -179953308:
                                                         default:
                                                            break label301;
                                                         case -179953307:
                                                            break label293;
                                                      }
                                                   }

                                                   var10 = (1100499257)
                                                      + 437396563
                                                      + (80908409)
                                                      + (-37934320)
                                                      - -828669584;
                                                   continue label242;
                                                case 2059814226:
                                                   ly.I(
                                                      0,
                                                      -1,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("72g90f4ahk8ep", 32) ^ 8160839704189215193L)
                                                   );
                                                   var10 = -1026454063 - (-1039319985);
                                             }
                                          }
                                       } catch (SocketTimeoutException var16) {
                                          var10 = 636881547;
                                          var10 = qs.D(var10, 438250571);
                                          switch (var10) {
                                             case -1006803389:
                                             default:
                                                return in.b("timed out after " + var1 + " ms");
                                             case -1006803388:
                                                return null;
                                          }
                                       } catch (IOException var17) {
                                          var10000 = var17;
                                          var10 = 812078695;
                                          var10 = qs.E(var10, -1514661150);
                                          switch (var10) {
                                             case -179953308:
                                             default:
                                                break label301;
                                             case -179953307:
                                                break label293;
                                          }
                                       }

                                       var10 = Math.max(
                                             1091129355 / 15 - -1771310433
                                                ^ -1929848295,
                                             533391872
                                          )
                                          + 1876147622;
                                       break;
                                    case -1885427804:
                                       BuildInventoryBridge.hookInstalled();
                                       var10 = 1542925910;
                                       var10 = qs.t(var10, 1180252144);
                                       break;
                                    case -1885427803:
                                       try {
                                          throw var46;
                                       } catch (SocketTimeoutException var11) {
                                          var10 = 636881547;
                                          var10 = qs.D(var10, 438250571);
                                          switch (var10) {
                                             case -1006803389:
                                             default:
                                                return in.b("timed out after " + var1 + " ms");
                                             case -1006803388:
                                                return null;
                                          }
                                       } catch (IOException var12) {
                                          var10000 = var12;
                                          var10 = 812078695;
                                          var10 = qs.E(var10, -1514661150);
                                          switch (var10) {
                                             case -179953308:
                                             default:
                                                break label301;
                                             case -179953307:
                                                break label293;
                                          }
                                       }
                                    case -1885427802:
                                       var10 = 1100499257;
                                       var10 = qs.B(var10, 1080436402);
                                 }
                              }
                           }
                        }

                        ow.a();
                        cg.j(2);
                        return null;
                     }

                     bR.d(-1, Double.longBitsToDouble(Long.parseUnsignedLong("5s0pgjomp66ei", 32) ^ -7050050285744219694L));
                     return null;
                  case 468557142:
                     throw null;
               }

               IOException var44 = var10000;
               return in.b(i(var44));
            case -832760127:
               ql.a();
               ed.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3lctraa3fiuju", 32) ^ 383856356382833278L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("14nvposlfn393", 32) ^ -5931247550408717021L),
                  (boolean)((int)-324806740L ^ true),
                  (boolean)(0)
               );
               var10 = -1855221790;
               var10 = qs.q(var10, -315619915);
         }
      }
   }

   private static in d(Proxy var0, int var1) {
      int var3 = Math.max(694733738, 116886448) / 6 - -1101085217;
      switch (var3) {
         case 1216874174:
            qN.h(Long.parseUnsignedLong("3q7oioc8fekpm", 32) ^ 4404259589604201268L);
         case 1216874173:
         default:
            in var10000;
            try {
               var10000 = c(var0, var1);
            } catch (RuntimeException var4) {
               var3 = (
                        (Math.max(-1969435249, -693048986) ^ -436439445)
                           + (-1401798204)
                     )
                     / (12)
                  - (1989202129);
               switch (var3) {
                  case -2034297023:
                  default:
                     return in.b("check failed: " + var4.getClass().getSimpleName());
                  case -2034297022:
                     return in.a(Long.parseUnsignedLong("7bos76esir4a0", 32) ^ 8494781978370740545L, (boolean)(0));
               }
            }

            var3 = Math.max(-494644776 / (11), -643242417)
               + (2010773083)
               + (175193945)
               + (-1640409366);
            switch (var3) {
               case 500589955:
                  dn.d();
               case 500589956:
               default:
                  return var10000;
            }
      }
   }

   private static String e(Socket var0, Proxy var1) throws IOException {
      int var7 = -1203970640;
      var7 = qs.P(var7, -1259275199);

      while (true) {
         switch (var7) {
            case -1708722357:
            default:
               DataInputStream var2 = new DataInputStream(var0.getInputStream());
               OutputStream var3 = var0.getOutputStream();
               boolean var4 = var1.hasCredentials();
               if (var4) {
                  var7 = -1416973012;
                  var7 = qs.H(var7, -1447277402);
               } else {
                  var7 = 729826378;
                  var7 = qs.G(var7, 1340920296);
               }

               byte[] var10001;
               switch (var7) {
                  case -930338415:
                     ja.c(Double.longBitsToDouble(Long.parseUnsignedLong("9i2rnlkqijdia", 32) ^ 2808970378400609866L));
                     return dn.d();
                  case -930338414:
                     var10001 = new byte[3];
                     var10001[0] = (byte)(5);
                     var10001[1] = (byte)(1);
                     var10001[2] = (byte)(0);
                     var7 = (1684423856) * -370696479 + (-469730726);
                     break;
                  case -930338413:
                  default:
                     var10001 = new byte[4];
                     var10001[0] = (byte)(5);
                     var10001[1] = (byte)(2);
                     var10001[2] = (byte)(0);
                     var10001[3] = (byte)(2);
                     var7 = 1684423856 * (-370696479) + (-469730726);
               }

               int var6;
               switch (var7) {
                  case 1796700425:
                     throw null;
                  case 1796700426:
                  default:
                     var3.write(var10001);
                     var3.flush();
                     int var5 = var2.readUnsignedByte();
                     var6 = var2.readUnsignedByte();
                     if (var5 != 5) {
                        var7 = 274571327;
                        var7 = qs.J(var7, -1938234583);
                     } else {
                        var7 = 568809173;
                        var7 = qs.I(var7, -1859790890);
                     }
               }

               while (true) {
                  switch (var7) {
                     case 812103567:
                        return null;
                     case 812103568:
                        if (var6 == 0) {
                           var7 = (
                                    (-1501015750 - (1487048095)) * 1820638949
                                       + -755195409
                                 )
                                 / (5)
                              + (568445349);
                        } else {
                           var7 = -1509755262;
                           var7 = qs.K(var7, -364402210);
                        }
                        break;
                     case 812103569:
                        return "proxy requires a username and password";
                     case 812103570:
                        if (var4) {
                           var7 = Math.max(1959439709, -750501243)
                              + -1871821301
                              + (724485163);
                        } else {
                           var7 = Math.max(
                                 -1553583330 + 548282598,
                                 -921364385
                              )
                              ^ -109924406;
                        }
                        break;
                     case 812103571:
                        return f(var2, var3, var1);
                     case 812103572:
                        return "proxy chose unsupported method " + var6;
                     case 812103573:
                        if (var6 == (2)) {
                           var7 = -1833306175 - (-2109789201) + 535620543;
                        } else {
                           var7 = -1672243678;
                           var7 = qs.M(var7, -975236891);
                        }
                        break;
                     case 812103574:
                     default:
                        return "not a SOCKS5 reply";
                     case 812103575:
                        if (var6 == 255) {
                           var7 = -1611842161;
                           var7 = qs.O(var7, -833521333);
                        } else {
                           var7 = -350611289;
                           var7 = qs.N(var7, 1084796452);
                        }
                        break;
                     case 812103576:
                        return "proxy accepted none of the offered methods";
                     case 812103577:
                        if (var6 == (2)) {
                           var7 = 965547280;
                           var7 = qs.L(var7, -1358348125);
                        } else {
                           var7 = Math.max(
                                 -1553583330 + (548282598),
                                 -921364385
                              )
                              ^ -109924406;
                        }
                        break;
                     case 812103578:
                        throw null;
                  }
               }
            case -1708722356:
               dt.f();
               tm.p(10, 2, -1, 2);
               var7 = (2134149025 - (406819247)) * (1591333509)
                  - 745989086
                  - 1580246780;
         }
      }
   }

   private static String f(DataInputStream var0, OutputStream var1, Proxy var2) throws IOException {
      int var8 = 116990649;
      var8 = qs.l(var8, 1906457401);
      int var7;

      var8 = switch (var8) {
         default -> {
            byte[] var3 = var2.getUsername().getBytes(StandardCharsets.US_ASCII);
            byte[] var4 = var2.getPassword().getBytes(StandardCharsets.US_ASCII);
            ByteArrayOutputStream var5 = new ByteArrayOutputStream((3) + var3.length + var4.length);
            var5.write(1);
            var5.write(var3.length);
            var5.write(var3);
            var5.write(var4.length);
            var5.write(var4);
            var1.write(var5.toByteArray());
            var1.flush();
            int var6 = var0.readUnsignedByte();
            var7 = var0.readUnsignedByte();
            if (var6 != 1) {
               yield Math.max((-710651067) * 354010807, 1972014864) - -1843381170
                  ^ 909155293;
            } else {
               yield Math.max(
                        Math.max(1885813759 ^ 2138071306, 1173128773),
                        -490064937
                     )
                     / 7
                  - (883060384);
            }
         }
         case 407154136 -> throw null;
      };

      while (true) {
         String var10000;
         switch (var8) {
            case -715470563:
               var10000 = null;
               var8 = Math.max(2039975253, -1597910561)
                  ^ 1571831349
                  ^ 929881523;
               break;
            case -715470562:
               jV.c(
                  1,
                  10,
                  1,
                  0,
                  -1,
                  16
               );
            case -715470564:
               var10000 = "proxy rejected the username and password";
               var8 = 2039975253;
               var8 = qs.k(var8, 31501506);
               break;
            case -715470561:
            default:
               return "not a SOCKS5 authentication reply";
            case -715470560:
               if (var7 == 0) {
                  var8 = -2057172085;
                  var8 = qs.j(var8, -144435793);
               } else {
                  var8 = 927886587;
                  var8 = qs.i(var8, -1132137893);
               }
               continue;
         }

         switch (var8) {
            case 323710674:
               ny.u(
                  Double.longBitsToDouble(Long.parseUnsignedLong("afi7iddcg0beh", 32) ^ -7477960638380102191L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("in2opf0hjml7", 32) ^ -5283750630671131993L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6lrn9lqhfmfu", 32) ^ 4860359597423581694L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3f1vth1onhlof", 32) ^ -8613136999861659889L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9sfdnl87q8tio", 32) ^ -7044272301102827944L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4jlmu350cl5bj", 32) ^ 5320684209827386739L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b52584mvim1tr", 32) ^ 970710599772866491L),
                  0,
                  Float.intBitsToFloat(-1090519040)
               );
            case 323710675:
            default:
               return var10000;
         }
      }
   }

   private static int g(long var0, int var2) throws SocketTimeoutException {
      int var5 = 1124295936;
      var5 = qs.p(var5, 1805312557);

      while (true) {
         switch (var5) {
            case -2037621904:
            default:
               long var3 = TimeUnit.NANOSECONDS.toMillis(var0 - System.nanoTime());
               if (var3 < (Long.parseUnsignedLong("33e8mvsuiam93", 32) ^ 3582920264048269602L)) {
                  var5 = -1355113797;
                  var5 = qs.o(var5, -1710580755);
               } else {
                  var5 = 1681153292;
                  var5 = qs.n(var5, 1550585646);
               }

               switch (var5) {
                  case -732471997:
                     return (int)Math.min(var3, Long.parseUnsignedLong("5jn1rcnms5drj", 32) ^ 6475115671683156108L);
                  case -732471996:
                     throw null;
                  case -732471995:
                  default:
                     throw new SocketTimeoutException("timed out after " + var2 + " ms");
               }
            case -2037621903:
               ow.l(
                  -8,
                  Long.parseUnsignedLong("9kajmr3v76i2u", 32) ^ -7337921968492819530L,
                  Double.longBitsToDouble(Long.parseUnsignedLong("fckrp06sqvihj", 32) ^ 5306217834289809971L)
               );
               cg.m(
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("enjgrm0qn9usb", 32) ^ -3157555845115085941L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cqtj5c90m885u", 32) ^ -8253297794431573826L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e1oiu81ba63e2", 32) ^ 6846138013981019586L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dtp5l7886955q", 32) ^ -6997268660039150406L)
               );
               var5 = -417799879;
               var5 = qs.m(var5, -270661119);
         }
      }
   }

   private static long h(long var0) {
      return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - var0);
   }

   private static String i(IOException var0) {
      int var2 = -222519753;
      var2 = qs.d(var2, -541788013);

      while (true) {
         switch (var2) {
            case 488517168:
               String var1 = var0.getMessage();
               if (var1 != null) {
                  var2 = -1847972287;
                  var2 = qs.b(var2, 866918363);
               } else {
                  var2 = (-904923088) - -911806782
                     ^ -1878123047
                     ^ 345669456
                     ^ -1264091255;
               }

               while (true) {
                  String var10000;
                  switch (var2) {
                     case 811209836:
                        throw null;
                     case 811209837:
                        var10000 = var1;
                        var2 = Math.max(1330095180, 1948741759)
                              * (1436634491)
                              * -1016329847
                           ^ -1163680636;
                        break;
                     case 811209838:
                        var10000 = var0.getClass().getSimpleName();
                        var2 = Math.max(1330095180, 1948741759)
                              * 1436634491
                              * (-1016329847)
                           ^ -1163680636;
                        break;
                     case 811209839:
                     default:
                        if (var1.isBlank()) {
                           var2 = -904923088;
                           var2 = qs.c(var2, -1742339724);
                        } else {
                           var2 = ((-1302350302) + (1631330066) ^ -2082180899)
                                 / 11
                              - -981271895;
                        }
                        continue;
                  }

                  switch (var2) {
                     case -507131094:
                        ua.o(
                           Double.longBitsToDouble(Long.parseUnsignedLong("o6sbh2u6kse9", 32) ^ 3745740934481605065L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4dg291ikgjevf", 32) ^ 496602177642019823L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fbp2cfja121t", 32) ^ 553699091656247357L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2iltmkg8etj59", 32) ^ 7598054862125714601L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("aiilmjgk2sopr", 32) ^ 1637822196307878715L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6k1lln7utgvi5", 32) ^ 3053358882812886597L)
                        );
                     case -507131095:
                     default:
                        return var10000;
                  }
               }
            case 488517170:
               return "connection closed by the proxy";
            case 488517171:
               aG.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("chrr6jtqlg3bq", 32) ^ 8583692249845992826L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("vs24fuvcp0tl", 32) ^ -5760028607954254923L),
                  2,
                  -7
               );
               my.E(
                  -7,
                  Long.parseUnsignedLong("ef90ih8cbnnib", 32) ^ 1755257570437898681L,
                  Long.parseUnsignedLong("49al0unhuails", 32) ^ 4947944118570797756L,
                  Long.parseUnsignedLong("b0tvqr5bcek2r", 32) ^ -5730836189434916783L,
                  Long.parseUnsignedLong("f1iusspes8hhm", 32) ^ -1095539202360850890L,
                  (boolean)(0)
               );
            case 488517169:
            default:
               if (var0 instanceof EOFException) {
                  var2 = (705133635 + (1366016450) ^ 1981688470) + 263264671;
               } else {
                  var2 = -1468776251;
                  var2 = qs.a(var2, 1470922980);
               }
         }
      }
   }

   private static Thread j(Runnable var0) {
      Thread var1 = new Thread(var0, "ALICE Proxy Check");
      var1.setDaemon((boolean)((int)1205655352L ^ true));
      return var1;
   }

}
