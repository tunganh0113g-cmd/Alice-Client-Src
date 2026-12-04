package com.nnpg.aliceclient.access.b;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.nnpg.aliceclient.bridge.BuildInventoryBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class nA {
   private static final SecureRandom a = new SecureRandom();
   private static final byte[] b;
private nA() {
   }

   public static KeyPair a() throws GeneralSecurityException {
      return KeyPairGenerator.getInstance("Ed25519").generateKeyPai}

   public static KeyPair b() throws GeneralSecurityException {
      return KeyPairGenerator.getInstance("X25519").generateKeyPai}

   public static String c() {
      byte[] var0 = new byte[32];
      a.nextBytes(var0);
      return p(var0);
   }

   public static PrivateKey d(String var0) throws GeneralSecurityException {
      return KeyFactory.getInstance("Ed25519").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(var0)));
   }

   public static PublicKey e(String var0) throws GeneralSecurityException {
      return f(Base64.getDecoder().decode(var0));
   }

   public static PublicKey f(byte[] var0) throws GeneralSecurityException {
      return KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(var0));
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] g(byte[] var0, PrivateKey var1, String var2, String var3) throws GeneralSecurityException {
      int var17 = 1090466342 + -545160878 + -753253395 - 150558410;

      while (true) {
         switch (var17) {
            case -358506341:
            default:
               if (var0 != null) {
                  var17 = (-59150931 - (-1397580934) ^ 1837106376) - (933574236);
               } else {
                  var17 = 38356195;
                  var17 = rm.M(var17, -986244655);
               }
               break;
            case -358506340:
               ByteBuffer var4 = ByteBuffer.wrap(var0);
               byte[] var5 = new byte[b.length];
               var4.get(var5);
               if (!MessageDigest.isEqual(var5, b)) {
                  var17 = (2049456608 - 1094239372 + (-1131474584)) / (8)
                     - (712622061);
               } else {
                  var17 = (-1322589512) * (734765695) - -479143844;
               }

               label297: {
                  int var6;
                  switch (var17) {
                     case -734654229:
                     default:
                        throw new GeneralSecurityException("Unexpected encrypted payload envelope");
                     case -734654228:
                        var6 = Short.toUnsignedInt(var4.getShort());
                        if (var6 >= (32)) {
                           var17 = -140009048;
                           var17 = rm.O(var17, 683312067);
                        } else {
                           var17 = (986687153 + (1370394724)) * -851365005
                              - (-371576000);
                        }
                        break;
                     case -734654227:
                        break label297;
                  }

                  label284:
                  while (true) {
                     switch (var17) {
                        case 623295020:
                           rp.o(-1);
                           GrimExperimentalContract.predictedIdAirborne();
                           var17 = (-701256478 + 1812040085) * 256457603
                              - (-1741627842);
                           break;
                        case 623295021:
                           byte[] var7 = new byte[var6];
                           var4.get(var7);
                           byte[] var8 = new byte[12];
                           var4.get(var8);
                           byte[] var9 = new byte[var4.remaining()];
                           var4.get(var9);
                           byte[] var10 = null;
                           byte[] var11 = null;
                           var17 = Math.max(
                                 Math.max(
                                    Math.max(1767762525 ^ 664105523, -999088917),
                                    1317648487
                                 ),
                                 -302092021
                              )
                              ^ 2004582201;

                           while (true) {
                              switch (var17) {
                                 case 968091478:
                                    ed.c(Double.longBitsToDouble(Long.parseUnsignedLong("b29229l10iat5", 32) ^ -8154820125673313371L), 0.5);
                                    var17 = 950634888 + -20539961 - (-1578512203) - -1914424163;
                                    break;
                                 case 968091479:
                                 default:
                                    byte[] var15;
                                    try {
                                       PublicKey var12 = KeyFactory.getInstance("X25519").generatePublic(new X509EncodedKeySpec(var7));
                                       KeyAgreement var13 = KeyAgreement.getInstance("X25519");
                                       var13.init(var1);
                                       var13.doPhase(var12, (boolean)((int)1123890748L ^ true));
                                       var10 = var13.generateSecret();
                                       var11 = h(var10, var2.getBytes(StandardCharsets.UTF_8), ("ALICE-PAYLOAD-E2\n" + var3).getBytes(StandardCharsets.UTF_8));
                                       Cipher var14 = Cipher.getInstance("AES/GCM/NoPadding");
                                       var14.init(
                                          2,
                                          new SecretKeySpec(var11, "AES"),
                                          new GCMParameterSpec(128, var8)
                                       );
                                       var14.updateAAD(("ALICE-PAYLOAD-E2\n" + var3 + "\n" + var2).getBytes(StandardCharsets.UTF_8));
                                       var15 = var14.doFinal(var9);
                                    } catch (Throwable var24) {
                                       Throwable var10000 = var24;
                                       var17 = -267223321;
                                       var17 = rm.Y(var17, 121290190);
                                       switch (var17) {
                                          case 865970958:
                                          default:
                                             while (true) {
                                                boolean var20 = false /* VF: Semaphore variable */;

                                                Throwable var16;
                                                try {
                                                   var20 = true;
                                                   var16 = var10000;
                                                   var20 = false;
                                                } finally {
                                                   if (var20) {
                                                      var17 = -267223321;
                                                      var17 = rm.Y(var17, 121290190);
                                                      switch (var17) {
                                                         case 865970958:
                                                         default:
                                                            continue;
                                                         case 865970959:
                                                            throw null;
                                                      }
                                                   }
                                                }

                                                var17 = -141093299;
                                                var17 = rm.V(var17, -1078296310);

                                                while (true) {
                                                   switch (var17) {
                                                      case -1042154312:
                                                         if (var11 != null) {
                                                            var17 = (
                                                                     (
                                                                           -441935056
                                                                              ^ 961653741
                                                                              ^ -152113119
                                                                        )
                                                                        - 906900284
                                                                  )
                                                                  * (263220481)
                                                               - -142454523;
                                                         } else {
                                                            var17 = -366259432 * 423397849 / 13
                                                                  - (-263287295)
                                                                  - (994493368)
                                                               ^ 534663033;
                                                         }
                                                         break;
                                                      case -1042154311:
                                                      default:
                                                         Arrays.fill(var5, (byte)(0));
                                                         Arrays.fill(var7, (byte)(0));
                                                         Arrays.fill(var8, (byte)(0));
                                                         Arrays.fill(var9, (byte)(0));
                                                         if (var10 != null) {
                                                            var17 = -1848316979;
                                                            var17 = rm.W(var17, -1680586795);
                                                         } else {
                                                            var17 = (224908722)
                                                                  / 11
                                                                  * (-1869854799)
                                                                  / 11
                                                               - (1121418055);
                                                         }
                                                         break;
                                                      case -1042154310:
                                                         throw var16;
                                                      case -1042154309:
                                                         Arrays.fill(var11, (byte)(0));
                                                         var17 = -366259432;
                                                         var17 = rm.X(var17, 593475726);
                                                         break;
                                                      case -1042154308:
                                                         Arrays.fill(var10, (byte)(0));
                                                         var17 = 224908722
                                                               / (11)
                                                               * (-1869854799)
                                                               / 11
                                                            - (1121418055);
                                                         break;
                                                      case -1042154307:
                                                         break label284;
                                                   }
                                                }
                                             }
                                          case 865970959:
                                             throw null;
                                       }
                                    }

                                    var17 = -525976720;
                                    var17 = rm.Q(var17, -275959789);

                                    while (true) {
                                       switch (var17) {
                                          case 1899773435:
                                          default:
                                             Arrays.fill(var5, (byte)(0));
                                             Arrays.fill(var7, (byte)(0));
                                             Arrays.fill(var8, (byte)(0));
                                             Arrays.fill(var9, (byte)(0));
                                             if (var10 != null) {
                                                var17 = Math.max(
                                                      (842752120) / 6 + (50468272),
                                                      2035828844
                                                   )
                                                   ^ 978660505
                                                   ^ 842095349;
                                             } else {
                                                var17 = -849706057;
                                                var17 = rm.R(var17, -1024202117);
                                             }
                                             continue;
                                          case 1899773436:
                                             Arrays.fill(var11, (byte)(0));
                                             var17 = ((1785704673) - -1456632018) / 14
                                                ^ -1967618885;
                                             continue;
                                          case 1899773437:
                                             break label284;
                                          case 1899773438:
                                             if (var11 != null) {
                                                var17 = -770437848;
                                                var17 = rm.U(var17, 1533554536);
                                             } else {
                                                var17 = 1785704673;
                                                var17 = rm.T(var17, 1498233909);
                                             }
                                             continue;
                                          case 1899773439:
                                             return var15;
                                          case 1899773440:
                                       }

                                       Arrays.fill(var10, (byte)(0));
                                       var17 = -849706057;
                                       var17 = rm.S(var17, -1363139180);
                                    }
                              }
                           }
                        case 623295022:
                           if (var4.remaining() < var6 + (28)) {
                              var17 = 986687153;
                              var17 = rm.P(var17, 367844205);
                           } else {
                              var17 = (1485469803 / 12 ^ -1995685988)
                                 + (-1766205077);
                           }
                           break;
                        case 623295023:
                           throw new GeneralSecurityException("Invalid payload agreement key");
                        case 623295024:
                        default:
                           if (var6 <= (256)) {
                              var17 = (972103786 * -423507663 ^ -1439271622) + (665914865)
                                 ^ -1035627697;
                           } else {
                              var17 = (986687153 + 1370394724) * -851365005
                                 - (-371576000);
                           }
                     }
                  }
               }

               tS.n();
               return mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("7ikdquqfnuipf", 32) ^ 4130287901676096303L));
            case -358506339:
               throw null;
            case -358506338:
               throw new GeneralSecurityException("Invalid encrypted payload envelope");
            case -358506337:
               if (var0.length < b.length + 2 + (12) + 16) {
                  var17 = 38356195;
                  var17 = rm.N(var17, 808603091);
               } else {
                  var17 = Math.max(1681480981 ^ -968596250, 98901842)
                     ^ -301380660
                     ^ 21885954;
               }
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] h(byte[] var0, byte[] var1, byte[] var2) throws GeneralSecurityException {
      int var8 = -638321302 ^ -227801145 ^ -784718382;

      while (true) {
         switch (var8) {
            case -89792641:
            default:
               Mac var3 = Mac.getInstance("HmacSHA256");
               var3.init(new SecretKeySpec(var1, "HmacSHA256"));
               byte[] var4 = var3.doFinal(var0);
               var8 = -1790148232;
               var8 = rm.x(var8, -639969415);
               switch (var8) {
                  case -29735770:
                  default:
                     byte[] var6;
                     try {
                        Mac var5 = Mac.getInstance("HmacSHA256");
                        var5.init(new SecretKeySpec(var4, "HmacSHA256"));
                        var5.update(var2);
                        var5.update((byte)(1));
                        var6 = var5.doFinal();
                     } catch (Throwable var15) {
                        Throwable var10000 = var15;
                        var8 = -1565315792;
                        var8 = rm.A(var8, 1294374753);

                        Throwable var7;
                        label101:
                        while (true) {
                           switch (var8) {
                              case -766478320:
                              default:
                                 boolean var11 = false /* VF: Semaphore variable */;

                                 try {
                                    var11 = true;
                                    var7 = var10000;
                                    var11 = false;
                                    break label101;
                                 } finally {
                                    if (var11) {
                                       var8 = -1565315792;
                                       var8 = rm.A(var8, 1294374753);
                                       break;
                                    }
                                 }
                              case -766478319:
                                 AutoTotemContract.module();
                                 vS.w((boolean)((int)-1922020841L ^ true), (boolean)((int)739993024L ^ true), (boolean)(0));
                                 var8 = -104891310 + (-1941582804) - 2004476195;
                           }
                        }

                        var8 = -851184129;
                        var8 = rm.z(var8, 1652038838);
                        switch (var8) {
                           case -192361947:
                           default:
                              Arrays.fill(var4, (byte)(0));
                              throw var7;
                           case -192361946:
                              return mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("fk37pu24ddugr", 32) ^ 5043180494231370267L));
                        }
                     }

                     var8 = 269129259;
                     var8 = rm.y(var8, -299230052);
                     switch (var8) {
                        case 179307913:
                           BuildInventoryBridge.rejectNativeTransfecase 179307914:
                        default:
                           Arrays.fill(var4, (byte)(0));
                           return var6;
                     }
                  case -29735771:
                     return mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("fk37pu24ddugr", 32) ^ 5043180494231370267L));
               }
            case -89792640:
               mZ.values();
               sL.b(
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)((int)402365325L ^ true),
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(0)
               );
               var8 = (
                        Math.max(1694265232, -886992911)
                           + 1075285280
                           - (-1794893808)
                     )
                     / 6
                  - 1495855649;
         }
      }
   }

   public static boolean i(PublicKey var0, byte[] var1, byte[] var2) {
      int var4 = Math.max(-529062840, 292146417)
         + -1534430058
         - (-1662481396)
         + (395721338);

      while (true) {
         switch (var4) {
            case 815919090:
               return (boolean)(0);
            case 815919091:
               if (var2.length == 0) {
                  var4 = -1580751319;
                  var4 = rm.d(var4, 1362912784);
               } else {
                  var4 = 927506225 - -152465114 ^ 1895752189;
               }
               break;
            case 815919092:
               if (var1 != null) {
                  var4 = -1052786259;
                  var4 = rm.a(var4, 1566541967);
               } else {
                  var4 = Math.max(
                        Math.max(-1580751319, -874908514)
                           + (-2115859925)
                           + (-57810692),
                        -829299640
                     )
                     ^ 2062266423;
               }
               break;
            case 815919093:
            default:
               if (var0 != null) {
                  var4 = Math.max(
                        Math.max(Math.max(545128927, -1736308683), -2105581140),
                        -113491403
                     )
                     + 1084097246
                     + -813307081;
               } else {
                  var4 = Math.max(
                        Math.max(-1580751319, -874908514)
                           + (-2115859925)
                           + (-57810692),
                        -829299640
                     )
                     ^ 2062266423;
               }
               break;
            case 815919095:
               J.B(-8, -1, 1, 842);
            case 815919094:
               boolean var10000;
               try {
                  Signature var3 = Signature.getInstance("Ed25519");
                  var3.initVerify(var0);
                  var3.update(var1);
                  var10000 = var3.verify(var2);
               } catch (GeneralSecurityException | RuntimeException var5) {
                  var4 = -141953265;
                  var4 = rm.e(var4, -1167341781);
                  switch (var4) {
                     case -333676550:
                     default:
                        break;
                     case -333676549:
                        aX.n(
                           (boolean)((int)-1770349418L ^ true),
                           (boolean)(1),
                           (boolean)((int)-371090248L ^ true),
                           (boolean)(0),
                           (boolean)((int)-42394251L ^ true),
                           2,
                           2,
                           0
                        );
                  }

                  return (boolean)((int)997986522L ^ true);
               }

               var4 = -293570493 + (1642478831) + 2037881452;
               switch (var4) {
                  case -908177507:
                     rp.m(-1);
                  case -908177506:
                  default:
                     return var10000;
               }
            case 815919096:
               if (var2 != null) {
                  var4 = 725268070;
                  var4 = rm.c(var4, -1504391744);
               } else {
                  var4 = -1580751319;
                  var4 = rm.b(var4, -1394905965);
               }
         }
      }
   }

   public static String j(PrivateKey var0, String var1) throws GeneralSecurityException {
      Signature var2 = Signature.getInstance("Ed25519");
      var2.initSign(var0);
      var2.update(var1.getBytes(StandardCharsets.UTF_8));
      return p(var2.sign());
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static JsonObject k(String var0, Map<String, PublicKey> var1) throws GeneralSecurityException {
      int var6 = 1492863056 / 14 * (2075598527) - (727306245);

      GeneralSecurityException var109;
      label299: {
         label298:
         while (true) {
            label296:
            switch (var6) {
               case 1133586630:
                  String[] var2;
                  label288: {
                     label287: {
                        try {
                           var2 = var0.split("\\.");
                           if (var2.length == 3) {
                              break label287;
                           }
                        } catch (GeneralSecurityException var41) {
                           var109 = var41;
                           var6 = -1737732882;
                           var6 = rm.w(var6, 1156268313);
                           switch (var6) {
                              case -2034421755:
                                 break label298;
                              case -2034421754:
                              default:
                                 break label299;
                           }
                        } catch (RuntimeException var42) {
                           var10000 = var42;
                           var6 = Math.max(
                                 Math.max(1196939642, -661201401) / (4),
                                 260748775
                              )
                              + -811700918;
                           break;
                        }

                        var6 = 1603860288;
                        var6 = rm.m(var6, 144900873);
                        break label288;
                     }

                     var6 = 1944294780;
                     var6 = rm.l(var6, -448985151);
                  }

                  while (true) {
                     switch (var6) {
                        case -1222178889:
                           JsonObject var3;
                           label275: {
                              label274: {
                                 try {
                                    var3 = JsonParser.parseString(new String(Base64.getUrlDecoder().decode(var2[0]), StandardCharsets.UTF_8)).getAsJsonObject();
                                    if (!var3.has("alg")) {
                                       break label274;
                                    }
                                 } catch (GeneralSecurityException var37) {
                                    var109 = var37;
                                    var6 = -1737732882;
                                    var6 = rm.w(var6, 1156268313);
                                    switch (var6) {
                                       case -2034421755:
                                          break label298;
                                       case -2034421754:
                                       default:
                                          break label299;
                                    }
                                 } catch (RuntimeException var38) {
                                    var10000 = var38;
                                    var6 = Math.max(
                                          Math.max(1196939642, -661201401) / (4),
                                          260748775
                                       )
                                       + -811700918;
                                    break label296;
                                 }

                                 var6 = (Math.max(-352795850, 1591987807) * 2065863109 ^ -375676169)
                                    - -1707411942;
                                 break label275;
                              }

                              var6 = (
                                       (434669056 * (2084472469) ^ -2046532161)
                                          - (994343021)
                                    )
                                    * -958656939
                                 + (-558231397);
                           }

                           while (true) {
                              PublicKey var110;
                              switch (var6) {
                                 case 1494828749:
                                    bt.h(0);
                                    var6 = 365836611;
                                    var6 = rm.f(var6, -224837190);
                                    continue;
                                 case 1494828750:
                                    label259: {
                                       try {
                                          if (var3.has("kid")) {
                                             break label259;
                                          }
                                       } catch (GeneralSecurityException var33) {
                                          var109 = var33;
                                          var6 = -1737732882;
                                          var6 = rm.w(var6, 1156268313);
                                          switch (var6) {
                                             case -2034421755:
                                                break label298;
                                             case -2034421754:
                                             default:
                                                break label299;
                                          }
                                       } catch (RuntimeException var34) {
                                          var10000 = var34;
                                          var6 = Math.max(
                                                Math.max(1196939642, -661201401) / (4),
                                                260748775
                                             )
                                             + -811700918;
                                          break label296;
                                       }

                                       var6 = 434669056;
                                       var6 = rm.q(var6, -111724377);
                                       continue;
                                    }

                                    var6 = 876723215 * -1516181689 - -1439471018;
                                    continue;
                                 case 1494828751:
                                    label253: {
                                       try {
                                          if (!"GLAZED+JWT".equals(var3.get("typ").getAsString())) {
                                             break label253;
                                          }
                                       } catch (GeneralSecurityException var31) {
                                          var109 = var31;
                                          var6 = -1737732882;
                                          var6 = rm.w(var6, 1156268313);
                                          switch (var6) {
                                             case -2034421755:
                                                break label298;
                                             case -2034421754:
                                             default:
                                                break label299;
                                          }
                                       } catch (RuntimeException var32) {
                                          var10000 = var32;
                                          var6 = Math.max(
                                                Math.max(1196939642, -661201401) / (4),
                                                260748775
                                             )
                                             + -811700918;
                                          break label296;
                                       }

                                       var6 = ((933532079) - (184402937)) * 1993257309
                                          + 1469456396
                                          + (-862841646)
                                          - (-1000964306);
                                       continue;
                                    }

                                    var6 = 434669056;
                                    var6 = rm.p(var6, 1661188882);
                                    continue;
                                 case 1494828752:
                                    try {
                                       var110 = (PublicKey)var1.get(var3.get("kid").getAsString());
                                    } catch (GeneralSecurityException var23) {
                                       var109 = var23;
                                       var6 = -1737732882;
                                       var6 = rm.w(var6, 1156268313);
                                       switch (var6) {
                                          case -2034421755:
                                             break label298;
                                          case -2034421754:
                                          default:
                                             break label299;
                                       }
                                    } catch (RuntimeException var24) {
                                       var10000 = var24;
                                       var6 = Math.max(
                                             Math.max(1196939642, -661201401) / (4),
                                             260748775
                                          )
                                          + -811700918;
                                       break label296;
                                    }

                                    var6 = (-621809256) - (-1945703537) - -522207613;
                                    break;
                                 case 1494828753:
                                    label247: {
                                       try {
                                          if (!var3.has("typ")) {
                                             break label247;
                                          }
                                       } catch (GeneralSecurityException var29) {
                                          var109 = var29;
                                          var6 = -1737732882;
                                          var6 = rm.w(var6, 1156268313);
                                          switch (var6) {
                                             case -2034421755:
                                                break label298;
                                             case -2034421754:
                                             default:
                                                break label299;
                                          }
                                       } catch (RuntimeException var30) {
                                          var10000 = var30;
                                          var6 = Math.max(
                                                Math.max(1196939642, -661201401) / (4),
                                                260748775
                                             )
                                             + -811700918;
                                          break label296;
                                       }

                                       var6 = 1384849077;
                                       var6 = rm.o(var6, 1330983906);
                                       continue;
                                    }

                                    var6 = 434669056;
                                    var6 = rm.n(var6, -306144037);
                                    continue;
                                 case 1494828754:
                                 default:
                                    label265: {
                                       try {
                                          if (!"EdDSA".equals(var3.get("alg").getAsString())) {
                                             break label265;
                                          }
                                       } catch (GeneralSecurityException var35) {
                                          var109 = var35;
                                          var6 = -1737732882;
                                          var6 = rm.w(var6, 1156268313);
                                          switch (var6) {
                                             case -2034421755:
                                                break label298;
                                             case -2034421754:
                                             default:
                                                break label299;
                                          }
                                       } catch (RuntimeException var36) {
                                          var10000 = var36;
                                          var6 = Math.max(
                                                Math.max(1196939642, -661201401) / (4),
                                                260748775
                                             )
                                             + -811700918;
                                          break label296;
                                       }

                                       var6 = Math.max(-2135721157, -1972091731)
                                          - (1955506959)
                                          + (1127460147);
                                       continue;
                                    }

                                    var6 = (
                                             ((434669056) * 2084472469 ^ -2046532161)
                                                - (994343021)
                                          )
                                          * (-958656939)
                                       + -558231397;
                                    continue;
                                 case 1494828755:
                                    label241: {
                                       try {
                                          if (var1 != null) {
                                             break label241;
                                          }
                                       } catch (GeneralSecurityException var27) {
                                          var109 = var27;
                                          var6 = -1737732882;
                                          var6 = rm.w(var6, 1156268313);
                                          switch (var6) {
                                             case -2034421755:
                                                break label298;
                                             case -2034421754:
                                             default:
                                                break label299;
                                          }
                                       } catch (RuntimeException var28) {
                                          var10000 = var28;
                                          var6 = Math.max(
                                                Math.max(1196939642, -661201401) / (4),
                                                260748775
                                             )
                                             + -811700918;
                                          break label296;
                                       }

                                       var6 = -1044207657;
                                       var6 = rm.s(var6, 801515876);
                                       continue;
                                    }

                                    var6 = -211055730;
                                    var6 = rm.r(var6, 1780918345);
                                    continue;
                                 case 1494828756:
                                    try {
                                       var110 = null;
                                    } catch (GeneralSecurityException var25) {
                                       var109 = var25;
                                       var6 = -1737732882;
                                       var6 = rm.w(var6, 1156268313);
                                       switch (var6) {
                                          case -2034421755:
                                             break label298;
                                          case -2034421754:
                                          default:
                                             break label299;
                                       }
                                    } catch (RuntimeException var26) {
                                       var10000 = var26;
                                       var6 = Math.max(
                                             Math.max(1196939642, -661201401) / (4),
                                             260748775
                                          )
                                          + -811700918;
                                       break label296;
                                    }

                                    var6 = -621809256 - (-1945703537) - -522207613;
                                    break;
                                 case 1494828757:
                                    try {
                                       throw new GeneralSecurityException("Unexpected signed token header");
                                    } catch (GeneralSecurityException var11) {
                                       var109 = var11;
                                       var6 = -1737732882;
                                       var6 = rm.w(var6, 1156268313);
                                       switch (var6) {
                                          case -2034421755:
                                             break label298;
                                          case -2034421754:
                                          default:
                                             break label299;
                                       }
                                    } catch (RuntimeException var12) {
                                       var10000 = var12;
                                       var6 = Math.max(
                                             Math.max(1196939642, -661201401) / (4),
                                             260748775
                                          )
                                          + -811700918;
                                       break label296;
                                    }
                              }

                              switch (var6) {
                                 case 1846101894:
                                 default:
                                    PublicKey var4;
                                    label228: {
                                       label227: {
                                          try {
                                             var4 = var110;
                                             if (var4 != null) {
                                                break label227;
                                             }
                                          } catch (GeneralSecurityException var21) {
                                             var109 = var21;
                                             var6 = -1737732882;
                                             var6 = rm.w(var6, 1156268313);
                                             switch (var6) {
                                                case -2034421755:
                                                   break label298;
                                                case -2034421754:
                                                default:
                                                   break label299;
                                             }
                                          } catch (RuntimeException var22) {
                                             var10000 = var22;
                                             var6 = Math.max(
                                                   Math.max(1196939642, -661201401) / (4),
                                                   260748775
                                                )
                                                + -811700918;
                                             break label296;
                                          }

                                          var6 = (1886341312 / 12 - -1820565195)
                                                * (-1911140599)
                                             ^ -2035954716;
                                          break label228;
                                       }

                                       var6 = 444586634;
                                       var6 = rm.t(var6, -1382127316);
                                    }

                                    switch (var6) {
                                       case 330109010:
                                          label217: {
                                             label216: {
                                                try {
                                                   Signature var5 = Signature.getInstance("Ed25519");
                                                   var5.initVerify(var4);
                                                   var5.update(
                                                      (var2[0] + "." + var2[1])
                                                         .getBytes(StandardCharsets.US_ASCII)
                                                   );
                                                   if (var5.verify(Base64.getUrlDecoder().decode(var2[2]))) {
                                                      break label216;
                                                   }
                                                } catch (GeneralSecurityException var17) {
                                                   var109 = var17;
                                                   var6 = -1737732882;
                                                   var6 = rm.w(var6, 1156268313);
                                                   switch (var6) {
                                                      case -2034421755:
                                                         break label298;
                                                      case -2034421754:
                                                      default:
                                                         break label299;
                                                   }
                                                } catch (RuntimeException var18) {
                                                   var10000 = var18;
                                                   var6 = Math.max(
                                                         Math.max(1196939642, -661201401)
                                                            / (4),
                                                         260748775
                                                      )
                                                      + -811700918;
                                                   break label296;
                                                }

                                                var6 = 1499107509;
                                                var6 = rm.v(var6, -1064015367);
                                                break label217;
                                             }

                                             var6 = 484317626;
                                             var6 = rm.u(var6, -259879460);
                                          }

                                          switch (var6) {
                                             case 1308794700:
                                                return null;
                                             case 1308794701:
                                             default:
                                                try {
                                                   throw new GeneralSecurityException("Invalid token signature");
                                                } catch (GeneralSecurityException var15) {
                                                   var109 = var15;
                                                   var6 = -1737732882;
                                                   var6 = rm.w(var6, 1156268313);
                                                   switch (var6) {
                                                      case -2034421755:
                                                         break label298;
                                                      case -2034421754:
                                                      default:
                                                         break label299;
                                                   }
                                                } catch (RuntimeException var16) {
                                                   var10000 = var16;
                                                   var6 = Math.max(
                                                         Math.max(1196939642, -661201401)
                                                            / (4),
                                                         260748775
                                                      )
                                                      + -811700918;
                                                   break label296;
                                                }
                                             case 1308794702:
                                                try {
                                                   var111 = JsonParser.parseString(
                                                         new String(Base64.getUrlDecoder().decode(var2[1]), StandardCharsets.UTF_8)
                                                      )
                                                      .getAsJsonObject();
                                                } catch (GeneralSecurityException var13) {
                                                   var109 = var13;
                                                   var6 = -1737732882;
                                                   var6 = rm.w(var6, 1156268313);
                                                   switch (var6) {
                                                      case -2034421755:
                                                         break label298;
                                                      case -2034421754:
                                                      default:
                                                         break label299;
                                                   }
                                                } catch (RuntimeException var14) {
                                                   var10000 = var14;
                                                   var6 = Math.max(
                                                         Math.max(1196939642, -661201401)
                                                            / (4),
                                                         260748775
                                                      )
                                                      + -811700918;
                                                   break label296;
                                                }

                                                var6 = (Math.max(104334404, -877738766) ^ 919114030)
                                                      / (12)
                                                   - 1971495363;

                                                while (true) {
                                                   switch (var6) {
                                                      case -1903072593:
                                                         FluidWork.bucketUnobtainable();
                                                         jn.y(4, 0);
                                                         var6 = -1679314799;
                                                         var6 = rm.g(var6, 2066933514);
                                                         break;
                                                      case -1903072592:
                                                      default:
                                                         return var111;
                                                   }
                                                }
                                          }
                                       case 330109011:
                                          bX.j(
                                             Long.parseUnsignedLong("f99a8c31bgdjg", 32) ^ -818168176876964238L,
                                             -2,
                                             0
                                          );
                                          hi.values();
                                          return null;
                                       case 330109012:
                                       default:
                                          try {
                                             throw new GeneralSecurityException("Unexpected signed token header");
                                          } catch (GeneralSecurityException var19) {
                                             var109 = var19;
                                             var6 = -1737732882;
                                             var6 = rm.w(var6, 1156268313);
                                             switch (var6) {
                                                case -2034421755:
                                                   break label298;
                                                case -2034421754:
                                                default:
                                                   break label299;
                                             }
                                          } catch (RuntimeException var20) {
                                             var10000 = var20;
                                             var6 = Math.max(
                                                   Math.max(1196939642, -661201401) / (4),
                                                   260748775
                                                )
                                                + -811700918;
                                             break label296;
                                          }
                                    }
                                 case 1846101895:
                                    throw null;
                              }
                           }
                        case -1222178888:
                        default:
                           try {
                              throw new GeneralSecurityException("Malformed signed token");
                           } catch (GeneralSecurityException var39) {
                              var109 = var39;
                              var6 = -1737732882;
                              var6 = rm.w(var6, 1156268313);
                              switch (var6) {
                                 case -2034421755:
                                    break label298;
                                 case -2034421754:
                                 default:
                                    break label299;
                              }
                           } catch (RuntimeException var40) {
                              var10000 = var40;
                              var6 = Math.max(
                                    Math.max(1196939642, -661201401) / (4),
                                    260748775
                                 )
                                 + -811700918;
                              break label296;
                           }
                        case -1222178887:
                           Y.a();
                           rb.f(
                              0,
                              32,
                              -1,
                              2,
                              7,
                              2,
                              255,
                              (boolean)((int)571863507L ^ true)
                           );
                           var6 = Math.max(
                                    (1069543294) / 9 / 8,
                                    1758949034
                                 )
                                 / 6
                              + (1499021423);
                     }
                  }
               case 1133586631:
                  label201: {
                     try {
                        if (var0.length() <= 8192) {
                           break label201;
                        }
                     } catch (GeneralSecurityException var9) {
                        var109 = var9;
                        var6 = -1737732882;
                        var6 = rm.w(var6, 1156268313);
                        switch (var6) {
                           case -2034421755:
                              break label298;
                           case -2034421754:
                           default:
                              break label299;
                        }
                     } catch (RuntimeException var10) {
                        var10000 = var10;
                        var6 = Math.max(
                              Math.max(1196939642, -661201401) / (4),
                              260748775
                           )
                           + -811700918;
                        break;
                     }

                     var6 = -1439730122;
                     var6 = rm.k(var6, -658947997);
                     continue;
                  }

                  var6 = 1256598443;
                  var6 = rm.j(var6, 1095795184);
                  continue;
               case 1133586632:
               default:
                  label294: {
                     try {
                        if (var0 == null) {
                           break label294;
                        }
                     } catch (GeneralSecurityException var43) {
                        var109 = var43;
                        var6 = -1737732882;
                        var6 = rm.w(var6, 1156268313);
                        switch (var6) {
                           case -2034421755:
                              break label298;
                           case -2034421754:
                           default:
                              break label299;
                        }
                     } catch (RuntimeException var44) {
                        var10000 = var44;
                        var6 = Math.max(
                              Math.max(1196939642, -661201401) / (4),
                              260748775
                           )
                           + -811700918;
                        break;
                     }

                     var6 = 1357195333;
                     var6 = rm.i(var6, 240099825);
                     continue;
                  }

                  var6 = -1439730122;
                  var6 = rm.h(var6, -750919541);
                  continue;
               case 1133586633:
                  try {
                     throw new GeneralSecurityException("Invalid signed token");
                  } catch (GeneralSecurityException var7) {
                     var109 = var7;
                     var6 = -1737732882;
                     var6 = rm.w(var6, 1156268313);
                     switch (var6) {
                        case -2034421755:
                           break label298;
                        case -2034421754:
                        default:
                           break label299;
                     }
                  } catch (RuntimeException var8) {
                     var10000 = var8;
                     var6 = Math.max(
                           Math.max(1196939642, -661201401) / (4), 260748775
                        )
                        + -811700918;
                     break;
                  }
               case 1133586634:
                  throw null;
            }

            while (true) {
               switch (var6) {
                  case -512466008:
                  default:
                     RuntimeException var45 = var10000;
                     throw new GeneralSecurityException("Malformed signed token", var45);
                  case -512466007:
                     nQ.y(
                        Double.longBitsToDouble(Long.parseUnsignedLong("dscb1q70nosu3", 32) ^ -7047744388335897661L),
                        1,
                        2,
                        Double.longBitsToDouble(Long.parseUnsignedLong("bqigq6n5se0ub", 32) ^ -195314815482788917L),
                        -1.0,
                        7
                     );
                     var6 = ((-286634086) + (-712810896) ^ -1509508271) + -1507985928;
               }
            }
         }

         jT.i(0, -1, 0);
      }

      GeneralSecurityException var46 = var109;
      throw var46;
   }

   public static Map<String, PublicKey> l(List<byte[]> var0) throws GeneralSecurityException {
      int var6 = (-415305266) + (-2021856752) ^ -883704521 ^ -1332820428;
      HashMap var1;
      switch (var6) {
         case 359047388:
            return null;
         case 359047389:
         default:
            var1 = new HashMap();
            if (var0 != null) {
               var6 = -1239322444 * -1382812583 - (-292089082);
            } else {
               var6 = -512482232 - (1185907679) ^ 118754274;
            }
      }

      label98:
      while (true) {
         Iterator var2;
         switch (var6) {
            case -1647268982:
               throw new GeneralSecurityException("No usable server verifier keys");
            case -1647268981:
               if (var1.isEmpty()) {
                  var6 = 1581030882;
                  var6 = rm.L(var6, 1631160083);
               } else {
                  var6 = Math.max(-570871835, -1711873225) + -1076397145;
               }
               continue;
            case -1647268980:
               return Collections.unmodifiableMap(var1);
            case -1647268979:
               uK.a();
               throw new GeneralSecurityException("No usable server verifier keys");
            case -1647268978:
            default:
               var2 = var0.iteratovar6 = 1338450535;
               var6 = rm.B(var6, 1279658703);
         }

         label95:
         while (true) {
            switch (var6) {
               case -1208741358:
                  GuiDraw.withAlpha(100, -3);
               case -1208741356:
               default:
                  if (!var2.hasNext()) {
                     var6 = -512482232;
                     var6 = rm.C(var6, -1604019404);
                     continue label98;
                  }

                  var6 = Math.max(
                        Math.max(Math.max(-219929169, 495044296), -2071566938),
                        -389269147
                     )
                     + (-1703785653);
                  continue;
               case -1208741357:
            }

            byte[] var3 = (byte[])var2.next();
            if (var3 != null) {
               var6 = 617467968;
               var6 = rm.D(var6, 2049518299);

               while (true) {
                  switch (var6) {
                     case -573518062:
                        label88: {
                           try {
                              PublicKey var4 = f(var3);
                              String var5 = m(var4.getEncoded()).substring(0, 16);
                              var1.putIfAbsent(var5, var4);
                           } catch (RuntimeException | GeneralSecurityException var7) {
                              var6 = (
                                    Math.max(949394970, 1652070764) / (10)
                                       ^ 336522593
                                 )
                                 + (1689926296);
                              switch (var6) {
                                 case -2104464419:
                                 default:
                                    var6 = -1882025691;
                                    var6 = rm.J(var6, 1598059307);
                                    break label88;
                                 case -2104464418:
                                    return null;
                              }
                           }

                           var6 = -105096278;
                           var6 = rm.H(var6, -1205439837);
                           switch (var6) {
                              case -419104883:
                                 return null;
                              case -419104882:
                              default:
                                 var6 = -1882025691;
                                 var6 = rm.I(var6, 1463511499);
                           }
                        }

                        switch (var6) {
                           case 1810037015:
                              cg.a();
                              rO.g(Float.intBitsToFloat(1120403456), Float.intBitsToFloat(1092616192));
                           case 1810037014:
                           default:
                              var6 = 1338450535;
                              var6 = rm.K(var6, 1786857230);
                              continue label95;
                        }
                     case -573518061:
                        throw null;
                     case -573518060:
                        var6 = 1338450535;
                        var6 = rm.G(var6, 1357200773);
                        continue label95;
                     case -573518059:
                     default:
                        if (var3.length == 0) {
                           var6 = 1620491134;
                           var6 = rm.F(var6, -1241922686);
                        } else {
                           var6 = 64949403;
                           var6 = rm.E(var6, -578717969);
                        }
                  }
               }
            } else {
               var6 = ((1338450535) - (-332423230) + 2116340080) * (368591151)
                     - (478660955)
                  ^ 642224532;
            }
         }
      }
   }

   public static String m(byte[] var0) throws GeneralSecurityException {
      return p(MessageDigest.getInstance("SHA-256").digest(var0));
   }

   public static String n(String var0) throws GeneralSecurityException {
      return m(var0.getBytes(StandardCharsets.UTF_8));
   }

   public static String o(byte[] var0) {
      return Base64.getEncoder().encodeToString(var0);
   }

   private static String p(byte[] var0) {
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var0);
   }

   static {
byte[] var10000 = new byte[8];
      var10000[0] = (byte)(65);
      var10000[1] = (byte)(76);
      var10000[2] = (byte)(73);
      var10000[3] = (byte)(67);
      var10000[4] = (byte)(69);
      var10000[5] = (byte)(69);
      var10000[6] = (byte)(50);
      var10000[7] = (byte)(0);
      b = var10000;
   }

}
