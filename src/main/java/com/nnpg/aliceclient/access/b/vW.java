package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.VisualBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import com.nnpg.aliceclient.core.proxy.Proxy;
import com.nnpg.aliceclient.core.proxy.ProxyType;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class vW {
   private static final String a;
   private static final String b;
   private static final Pattern c = Pattern.compile("(?:([^=]+)=)?([^\\s:/@=]+):(\\d{1,5})(?:@(socks[45]))?", 2);
   private static final Pattern d = Pattern.compile("([^\\s:/@=]+):(\\d{1,5}):([^\\s:/@]+)(?::(\\S*))?");
   private static final Pattern e = Pattern.compile("(?:(socks[45]?)://)?(?:([^:@/\\s]+)(?::([^@/\\s]*))?@)?([^\\s:/@=]+):(\\d{1,5})", 2);
private vW() {
   }

   public static h a(String var0) {
      label94: {
         int var5 = 2123764103;
         var5 = nw.H(var5, -585884353);
         String var1;
         switch (var5) {
            case -1177298299:
               break label94;
            case -1177298298:
            default:
               var1 = e(var0);
               if (!var1.isEmpty()) {
                  var5 = (-1395709888 + (350097938) ^ 471141047)
                     + (-34458289);
               } else {
                  var5 = ((2008250890) * (-1908740413) ^ -1499370026)
                     - -562216610
                     - -475626315;
               }
         }

         label89:
         while (true) {
            switch (var5) {
               case -609589710:
                  Matcher var2 = c.matcher(var1);
                  if (var2.matches()) {
                     var5 = 405146367;
                     var5 = nw.B(var5, -649607411);
                  } else {
                     var5 = ((1878422079) - (985877822)) * (294613111) ^ -1195964223;
                  }

                  while (true) {
                     ProxyType var10000;
                     switch (var5) {
                        case 1865591733:
                           tM.e(
                              Double.longBitsToDouble(Long.parseUnsignedLong("afi8ndikjnaa9", 32) ^ -7477919950808831671L),
                              12,
                              Double.longBitsToDouble(Long.parseUnsignedLong("8unmo49gs2qp6", 32) ^ -3504125817867113690L)
                           );
                           var5 = -849953658;
                           var5 = nw.z(var5, -1793610462);
                           continue;
                        case 1865591734:
                           Matcher var6 = d.matcher(var1);
                           if (var6.matches()) {
                              var5 = 693320961 + -643644573 ^ -205266056;
                           } else {
                              var5 = -268189421;
                              var5 = nw.E(var5, 983980983);
                           }

                           while (true) {
                              String var23;
                              switch (var5) {
                                 case -248126695:
                                    aA.f(
                                       0,
                                       -1,
                                       1,
                                       1,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("3hflnraqkeeks", 32) ^ -8696811680433751396L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("ff6bmj4nh07kd", 32) ^ -605322274612961651L)
                                    );
                                    var5 = 85434557 / (12) ^ 140218282;
                                    continue;
                                 case -248126694:
                                    Matcher var7 = e.matcher(var1);
                                    if (var7.matches()) {
                                       var5 = (Math.max(1103033077, -2138364865) - 356725189)
                                             / (6)
                                          - (-2052800914)
                                          - (-743037606);
                                    } else {
                                       var5 = Math.max(Math.max(1928116421, -155634629), 1122759203)
                                          + (-491009590)
                                          + (1483116338);
                                    }

                                    switch (var5) {
                                       case -1374744128:
                                       default:
                                          return b(var7);
                                       case -1374744126:
                                          dq.m(1, 1, 13);
                                       case -1374744127:
                                          return h.b("unrecognised proxy format");
                                    }
                                 case -248126693:
                                    var23 = var6.group(4);
                                    var5 = Math.max(583995920, 1379129017)
                                       + (1475242477)
                                       - 1692813484;
                                    break;
                                 case -248126692:
                                 default:
                                    if (var6.group(4) == null) {
                                       var5 = 1268855423;
                                       var5 = nw.G(var5, -451879949);
                                    } else {
                                       var5 = -745102593;
                                       var5 = nw.F(var5, 1162967537);
                                    }
                                    continue;
                                 case -248126691:
                                    var23 = "";
                                    var5 = Math.max(583995920, 1379129017) + 1475242477 - (1692813484);
                              }

                              switch (var5) {
                                 case 1161558010:
                                 default:
                                    String var4 = var23;
                                    return d(
                                       null,
                                       ProxyType.SOCKS5,
                                       var6.group(1),
                                       var6.group(2),
                                       var6.group(3),
                                       var4
                                    );
                                 case 1161558011:
                                    throw null;
                              }
                           }
                        case 1865591735:
                           var10000 = ProxyType.SOCKS4;
                           var5 = 1022643585;
                           var5 = nw.D(var5, -305794067);
                           break;
                        case 1865591736:
                           var10000 = ProxyType.parse(var2.group(4)).orElseThrow();
                           var5 = (Math.max(1022643585, -207067263) ^ -570603606)
                              - (744362556);
                           break;
                        case 1865591737:
                        default:
                           if (var2.group(4) == null) {
                              var5 = 1361131358;
                              var5 = nw.C(var5, 1935128507);
                           } else {
                              var5 = Math.max(-392099111 + 1826812590, -424267023)
                                 - (-430878257);
                           }
                           continue;
                     }

                     switch (var5) {
                        case -1263863824:
                           sY.b();
                        case -1263863825:
                        default:
                           ProxyType var3 = var10000;
                           return d(
                              var2.group(1),
                              var3,
                              var2.group(2),
                              var2.group(3),
                              "",
                              ""
                           );
                     }
                  }
               case -609589709:
                  break label89;
               case -609589708:
               default:
                  if (var1.charAt(0) == (35)) {
                     var5 = ((2008250890) * (-1908740413) ^ -1499370026)
                        - (-562216610)
                        - -475626315;
                  } else {
                     var5 = 1797519004;
                     var5 = nw.A(var5, -354019970);
                  }
                  break;
               case -609589707:
                  return h.c();
            }
         }
      }

      ly.a();
      dq.o(
         2,
         2,
         14,
         100,
         11
      );
      return null;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static h b(Matcher var0) {
      int var7 = Math.max(
            Math.max(1328761732, -1681275018) * (264054987), -118427912
         )
         - (-950647971);
      switch (var7) {
         case -2036908466:
            qY.am((boolean)((int)2110395086L ^ true));
            eH.J(Long.parseUnsignedLong("421q0jnduf5o4", 32) ^ 4685784984045721348L, Long.parseUnsignedLong("3ucbg8m8udafe", 32) ^ 4553544142351149547L);
            return null;
         case -2036908465:
         default:
            String var1 = var0.group(1);
            String var2 = var0.group(2);
            String var3 = var0.group(3);
            var7 = 1518978023;
            var7 = nw.q(var7, -1738653988);

            IllegalArgumentException var10000;
            label165:
            while (true) {
               label160:
               while (true) {
                  String var42;
                  switch (var7) {
                     case -1786056741:
                        try {
                           var42 = f(var2);
                        } catch (IllegalArgumentException var14) {
                           var10000 = var14;
                           var7 = -1781892254 + (2068338365) ^ 424443538;
                           switch (var7) {
                              case 140422285:
                              default:
                                 break label165;
                              case 140422286:
                                 break label160;
                           }
                        }

                        var7 = 157290581;
                        var7 = nw.s(var7, -1733142953);
                        break;
                     case -1786056740:
                        GrimCombatCoordinator.finishEmergencyMainhandBridgeClick(
                           Long.parseUnsignedLong("2lrtc03viul7n", 32) ^ 3093880589308089589L, (boolean)((int)-1071617723L ^ true)
                        );
                        jT.q(13, 1, 2);
                        var7 = (
                                 (-846612452) / 8 * (2119939745)
                                    + (-643390909)
                              )
                              / (15)
                           - 892005778;
                        continue;
                     case -1786056739:
                        try {
                           var42 = "";
                        } catch (IllegalArgumentException var15) {
                           var10000 = var15;
                           var7 = -1781892254 + (2068338365) ^ 424443538;
                           switch (var7) {
                              case 140422285:
                              default:
                                 break label165;
                              case 140422286:
                                 break label160;
                           }
                        }

                        var7 = 157290581;
                        var7 = nw.r(var7, -2127190938);
                        break;
                     case -1786056738:
                     default:
                        label116: {
                           try {
                              if (var2 != null) {
                                 break label116;
                              }
                           } catch (IllegalArgumentException var9) {
                              var10000 = var9;
                              var7 = -1781892254 + (2068338365) ^ 424443538;
                              switch (var7) {
                                 case 140422285:
                                 default:
                                    break label165;
                                 case 140422286:
                                    break label160;
                              }
                           }

                           var7 = Math.max(913377699, 2075379559)
                              + 1454034393
                              + 1507925158
                              - (660131863)
                              - (1868296690);
                           continue;
                        }

                        var7 = (1883453041 + (-2011581764) - 839883057 ^ -693016234)
                           - -1756794640
                           + 467155489;
                        continue;
                  }

                  switch (var7) {
                     case -1374726307:
                     default:
                        String var4;
                        label157: {
                           label156: {
                              try {
                                 var4 = var42;
                                 if (var3 != null) {
                                    break label156;
                                 }
                              } catch (IllegalArgumentException var17) {
                                 var10000 = var17;
                                 var7 = -1781892254 + (2068338365) ^ 424443538;
                                 switch (var7) {
                                    case 140422285:
                                    default:
                                       break label165;
                                    case 140422286:
                                       break label160;
                                 }
                              }

                              var7 = Math.max((-1202666228) + (-1173571725), -1357713671)
                                 ^ -1938108999
                                 ^ 364295072;
                              break label157;
                           }

                           var7 = Math.max((752239680) - (-1246875744), -283767159)
                              + (1953033671);
                        }

                        String var43;
                        switch (var7) {
                           case -342818203:
                              FreecamBridge.pitch(Float.intBitsToFloat(0));
                              eG.a();
                              return null;
                           case -342818202:
                           default:
                              try {
                                 var43 = "";
                              } catch (IllegalArgumentException var13) {
                                 var10000 = var13;
                                 var7 = -1781892254 + (2068338365) ^ 424443538;
                                 switch (var7) {
                                    case 140422285:
                                    default:
                                       break label165;
                                    case 140422286:
                                       break label160;
                                 }
                              }

                              var7 = 783191917 * 1869795691 - (1478230442)
                                 ^ 1174048474;
                              break;
                           case -342818201:
                              try {
                                 var43 = f(var3);
                              } catch (IllegalArgumentException var12) {
                                 var10000 = var12;
                                 var7 = -1781892254 + (2068338365) ^ 424443538;
                                 switch (var7) {
                                    case 140422285:
                                    default:
                                       break label165;
                                    case 140422286:
                                       break label160;
                                 }
                              }

                              var7 = 783191917 * 1869795691 - (1478230442)
                                 ^ 1174048474;
                        }

                        while (true) {
                           switch (var7) {
                              case -1971231938:
                                 jA.b(-5);
                                 var7 = 2027754994;
                                 var7 = nw.p(var7, 1672509288);
                                 break;
                              case -1971231937:
                              default:
                                 String var5;
                                 label149: {
                                    label148: {
                                       try {
                                          var5 = var43;
                                          var44 = var1;
                                          if (var5.isEmpty()) {
                                             break label148;
                                          }
                                       } catch (IllegalArgumentException var16) {
                                          var10000 = var16;
                                          var7 = -1781892254 + (2068338365) ^ 424443538;
                                          switch (var7) {
                                             case 140422285:
                                             default:
                                                break label165;
                                             case 140422286:
                                                break label160;
                                          }
                                       }

                                       var7 = 277692663;
                                       var7 = nw.t(var7, 1294543649);
                                       break label149;
                                    }

                                    var7 = Math.max(
                                          (-910845337 ^ 779807689 ^ 1309281036) * -1710113299,
                                          759090392
                                       )
                                       - -1735001511;
                                 }

                                 int var10001;
                                 switch (var7) {
                                    case -1800875393:
                                       try {
                                          var10001 = 0;
                                       } catch (IllegalArgumentException var10) {
                                          var10000 = var10;
                                          var7 = -1781892254 + (2068338365) ^ 424443538;
                                          switch (var7) {
                                             case 140422285:
                                             default:
                                                break label165;
                                             case 140422286:
                                                break label160;
                                          }
                                       }

                                       var7 = ((-1069063521) * -1346677911 ^ -1518102881)
                                             / (3)
                                             * -1826526615
                                          ^ 499924123;
                                       break;
                                    case -1800875392:
                                       BuildRepairBridge.managerHookInstalled();
                                       return null;
                                    case -1800875391:
                                    default:
                                       try {
                                          var10001 = 1;
                                       } catch (IllegalArgumentException var11) {
                                          var10000 = var11;
                                          var7 = -1781892254 + (2068338365) ^ 424443538;
                                          switch (var7) {
                                             case 140422285:
                                             default:
                                                break label165;
                                             case 140422286:
                                                break label160;
                                          }
                                       }

                                       var7 = ((-1069063521) * -1346677911 ^ -1518102881)
                                             / 3
                                             * -1826526615
                                          ^ 499924123;
                                 }

                                 switch (var7) {
                                    case -1703098803:
                                       U.f(
                                          -3,
                                          1,
                                          2,
                                          2,
                                          100,
                                          -6,
                                          0
                                       );
                                       tM.f(
                                          0,
                                          1,
                                          -1,
                                          -1,
                                          100,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("14cdhahc740oe", 32) ^ 1311023942360761102L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("3ku7ef1mnlil0", 32) ^ 8825065670832736928L)
                                       );
                                    case -1703098802:
                                 }

                                 try {
                                    ProxyType var6 = c(var44, (boolean)var10001);
                                    var45 = d(null, var6, var0.group(4), var0.group(5), var4, var5);
                                 } catch (IllegalArgumentException var8) {
                                    var10000 = var8;
                                    var7 = -1781892254 + (2068338365) ^ 424443538;
                                    switch (var7) {
                                       case 140422285:
                                       default:
                                          break label165;
                                       case 140422286:
                                          break label160;
                                    }
                                 }

                                 var7 = 39087318;
                                 var7 = nw.u(var7, -846923724);
                                 switch (var7) {
                                    case -825630849:
                                       jT.j(
                                          2,
                                          -8,
                                          -1,
                                          100
                                       );
                                       bX.E(Long.parseUnsignedLong("52efe8l1s4dqo", 32) ^ 5852971172001625880L);
                                       return h.c();
                                    case -825630848:
                                    default:
                                       return var45;
                                 }
                           }
                        }
                     case -1374726306:
                        throw null;
                  }
               }

               iO.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6v05hrs7kjgqh", 32) ^ 5796328292018144081L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7haa76c63um2f", 32) ^ 8694558840189835343L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a92h8vokm4kb7", 32) ^ -7243431978590908057L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e4i5uusuff833", 32) ^ -6742804572991414173L)
               );
               VisualBridge.chatRestyled();
               return null;
            }

            IllegalArgumentException var18 = var10000;
            return h.b(var18.getMessage());
      }
   }

   private static ProxyType c(String var0, boolean var1) {
      int var2 = -608417652;
      var2 = nw.o(var2, -161846860);

      while (true) {
         ProxyType var10000;
         switch (var2) {
            case 1546985948:
               var10000 = ProxyType.SOCKS4;
               var2 = Math.max(
                        (-87912403) - -1510260002 + (-1300929849), 773412164
                     )
                     * (-1971363481)
                  + (1040261087);
               break;
            case 1546985949:
               if (var0.toLowerCase(Locale.ROOT).equals("socks4")) {
                  var2 = 487354372 + (1059631576);
               } else {
                  var2 = Math.max(-1398552756, 452759400) ^ 1187622536;
               }
               continue;
            case 1546985950:
            default:
               if (var0 == null) {
                  var2 = (-1563570215) / 12 + (343524803) + 1333758668;
               } else {
                  var2 = Math.max(-1489714653, 1680256940) + (-133270991);
               }
               continue;
            case 1546985951:
               var10000 = ProxyType.SOCKS5;
               var2 = (1448098272 / 3 ^ -215186212)
                  + 1750287808;
               break;
            case 1546985952:
               var10000 = ProxyType.SOCKS5;
               var2 = Math.max((-87912403) - (-1510260002) + (-1300929849), 773412164)
                     * (-1971363481)
                  + 1040261087;
               break;
            case 1546985953:
               var10000 = ProxyType.SOCKS4;
               var2 = 219392977;
               var2 = nw.n(var2, -1145133695);
               break;
            case 1546985954:
               if (var1) {
                  var2 = -1776976459;
                  var2 = nw.m(var2, 1888478258);
               } else {
                  var2 = 2120102338;
                  var2 = nw.l(var2, -1149350544);
               }
               continue;
            case 1546985955:
               return null;
         }

         while (true) {
            switch (var2) {
               case 1480405563:
                  return var10000;
               case 1480405564:
               default:
                  return var10000;
               case 1480405565:
                  gt.q((boolean)(1), (boolean)(0), (boolean)(0));
                  var2 = ((-1209205409 * (260639551) ^ 889655948) - -548732110)
                        / 5
                     + (1622033870);
            }
         }
      }
   }

   private static h d(String var0, ProxyType var1, String var2, String var3, String var4, String var5) {
      int var8 = -1307108807;
      var8 = nw.y(var8, 1560454513);
      switch (var8) {
         case -1294893842:
         default:
            h var18;
            try {
               var18 = h.a(new Proxy(var0, var1, var2, Integer.parseInt(var3), var4, var5));
            } catch (IllegalArgumentException var9) {
               var8 = -404408697;
               var8 = nw.x(var8, 1071023184);
               switch (var8) {
                  case -1767463504:
                     com.nnpg.aliceclient.access.b.b.values();
                     ZoomBridge.scaling();
                  case -1767463503:
               }

               String var7 = var9.getMessage();
               if (var7 == null) {
                  var8 = -1219739107;
                  var8 = nw.v(var8, 304930439);
               } else {
                  var8 = (
                        Math.max(-1960113741 / (12), -896540666) ^ 555388934
                     )
                     + 1083068616;
               }

               String var10000;
               switch (var8) {
                  case 401037033:
                     oY.d(1);
                  case 401037034:
                  default:
                     var10000 = "invalid proxy";
                     var8 = 415119903 * (1879162347) ^ -1795460069;
                     break;
                  case 401037035:
                     var10000 = var7;
                     var8 = 415119903;
                     var8 = nw.w(var8, -117809939);
               }

               switch (var8) {
                  case 1700546926:
                  default:
                     return h.b(var10000);
                  case 1700546927:
                     throw null;
               }
            }

            var8 = (Math.max(-1109899754 ^ -439156950, -1769057002) - (32102130))
                  / (5)
               - (1434929233);
            switch (var8) {
               case -1145930103:
                  t.l(100, 1);
                  iC.A(2, 2, -1);
                  return null;
               case -1145930102:
               default:
                  return var18;
            }
         case -1294893841:
            throw null;
      }
   }

   private static String e(String var0) {
      int var2 = -209469373 + 612491118 ^ 795061487;

      while (true) {
         switch (var2) {
            case 929444699:
               return "false";
            case 929444700:
               return "";
            case 929444701:
               String var1 = var0.strip();
               if (var1.startsWith("\ufeff")) {
                  var2 = Math.max(-399042632, 1323038321) / (7)
                     + -1382214147;
               } else {
                  var2 = 200128340;
                  var2 = nw.c(var2, 1159774361);
               }

               while (true) {
                  switch (var2) {
                     case -1193208674:
                        return var1;
                     case -1193208673:
                     default:
                        var1 = var1.substring(1).strip();
                        var2 = 200128340 - -91369406 + -858573290 - (626133130);
                        break;
                     case -1193208672:
                        iD.a();
                        var2 = (1351637644) + (-2095486747) ^ -277337336;
                  }
               }
            case 929444702:
            default:
               if (var0 == null) {
                  var2 = 2092997692;
                  var2 = nw.b(var2, 1557981746);
               } else {
                  var2 = 1728166051;
                  var2 = nw.a(var2, -245730488);
               }
         }
      }
   }

   public static String f(String var0) {
      int var6 = (-1802210870) - (596089225) - 626354419;

      while (true) {
         switch (var6) {
            case 1270312781:
               return "key";
            case 1270312782:
            default:
               if (var0.indexOf(37) < 0) {
                  var6 = Math.max(
                        (-1804345580 + 958157425) / 15 / 7, 1611389577
                     )
                     + (-341076793);
               } else {
                  var6 = 1862423189 - 592110406;
               }
               break;
            case 1270312783:
               ByteArrayOutputStream var1 = new ByteArrayOutputStream(var0.length());
               int var2 = 0;
               var6 = (-757007603) + (1758148295) + (857841835);

               while (true) {
                  switch (var6) {
                     case 1858982526:
                        return iu.q(Double.longBitsToDouble(Long.parseUnsignedLong("6ch412harce5e", 32) ^ 7369156814622308526L));
                     case 1858982527:
                     default:
                        if (var2 < var0.length()) {
                           var6 = (-344747472) * 1633066281 * -1719151691
                              - 1772431087;
                        } else {
                           var6 = ((-1530125441) / (10) ^ 2073354445)
                                 * 563947069
                                 / 7
                              - -1768328134;
                        }
                        continue;
                     case 1858982528:
                        String var10000;
                        try {
                           var10000 = StandardCharsets.UTF_8
                              .newDecoder()
                              .onMalformedInput(CodingErrorAction.REPORT)
                              .onUnmappableCharacter(CodingErrorAction.REPORT)
                              .decode(ByteBuffer.wrap(var1.toByteArray()))
                              .toString();
                        } catch (CharacterCodingException var7) {
                           var6 = -255448471;
                           var6 = nw.O(var6, 465430894);
                           switch (var6) {
                              case -322687578:
                              default:
                                 throw new IllegalArgumentException("username or password is not UTF-8 after %-decoding");
                              case -322687577:
                                 Wobble.lattice(1, 9);
                                 return "true";
                           }
                        }

                        var6 = 488357445;
                        var6 = nw.N(var6, -804150152);
                        switch (var6) {
                           case -1158473300:
                           default:
                              return var10000;
                           case -1158473299:
                              throw null;
                        }
                     case 1858982529:
                        char var3 = var0.charAt(var2);
                        if (var3 == 37) {
                           var6 = ((862322177) / (15) ^ 353942879)
                              - (1235339224);
                        } else {
                           var6 = -348247859 * (504197963) - 589251736;
                        }
                  }

                  label86:
                  while (true) {
                     int var4;
                     int var5;
                     switch (var6) {
                        case -858536331:
                           throw new IllegalArgumentException("incomplete %-escape in username or password");
                        case -858536330:
                        default:
                           if (var2 + (2) >= var0.length()) {
                              var6 = (
                                    (-1778980769) - -1039243432 - (-1301229654)
                                       ^ 1810772349
                                 )
                                 + (-2110110123);
                           } else {
                              var6 = 1758723688;
                              var6 = nw.J(var6, 515082648);
                           }
                           continue;
                        case -858536328:
                           rW.d(-1, 2, 2);
                           ka.values();
                        case -858536329:
                           var4 = var0.codePointAt(var2);
                           byte[] var9 = new String(Character.toChars(var4)).getBytes(StandardCharsets.UTF_8);
                           var1.write(var9, 0, var9.length);
                           var2 += Character.charCount(var4);
                           var6 = 734897685;
                           var6 = nw.M(var6, 1358132028);
                           break label86;
                        case -858536327:
                           var4 = g(var0.charAt(var2 + (1)));
                           var5 = g(var0.charAt(var2 + (2)));
                           if (var4 >= 0) {
                              var6 = Math.max(
                                    -585894235 * (1268458173)
                                       + 1543202098,
                                    -927161949
                                 )
                                 ^ 797132652;
                           } else {
                              var6 = 98446213;
                              var6 = nw.K(var6, 911720989);
                           }
                     }

                     while (true) {
                        switch (var6) {
                           case -924704659:
                              wa.c(Long.parseUnsignedLong("c9kpnponkenbb", 32) ^ -4264003063493731029L);
                              var6 = -2028930884;
                              var6 = nw.I(var6, 1873159174);
                              break;
                           case -924704658:
                              throw new IllegalArgumentException("bad %-escape in username or password");
                           case -924704657:
                           default:
                              if (var5 < 0) {
                                 var6 = 98446213;
                                 var6 = nw.L(var6, -192219650);
                              } else {
                                 var6 = Math.max(-890536351 + (-207122359), -1400799318)
                                    + (-1340958637)
                                    + 1513912691;
                              }
                              break;
                           case -924704656:
                              var1.write(var4 << 4 | var5);
                              var2 += 3;
                              var6 = 1617710494 - (158200855)
                                 ^ -1640792685
                                 ^ -958336788;
                              break label86;
                        }
                     }
                  }

                  switch (var6) {
                     case 237884664:
                     default:
                        var6 = -757007603 + 1758148295 + (857841835);
                        break;
                     case 237884665:
                        return kl.g(Double.longBitsToDouble(Long.parseUnsignedLong("cunsalsta7u85", 32) ^ -1103510898474747643L), 127);
                  }
               }
            case 1270312784:
               return var0;
         }
      }
   }

   private static int g(char var0) {
      int var1 = 828907594;
      var1 = nw.k(var1, -838037065);

      while (true) {
         switch (var1) {
            case -1724573704:
               if (var0 >= 65) {
                  var1 = (1276824417) * 1362103281 * 120349757 - 686347907
                     ^ 1376660021;
               } else {
                  var1 = 1246555291;
                  var1 = nw.i(var1, -359864744);
               }
               break;
            case -1724573703:
               throw null;
            case -1724573702:
               return var0 - (48);
            case -1724573701:
            default:
               if (var0 >= (48)) {
                  var1 = 420094853;
                  var1 = nw.d(var1, -1326931565);
               } else {
                  var1 = -300750755 * -70304393 - -1608388311 + -84157206;
               }
               break;
            case -1724573700:
               if (var0 >= (97)) {
                  var1 = 1131496102;
                  var1 = nw.f(var1, 128149679);
               } else {
                  var1 = -925849259;
                  var1 = nw.e(var1, 2048281889);
               }
               break;
            case -1724573699:
               if (var0 <= (57)) {
                  var1 = (Math.max(2064038082, 1030294904) - (-1750993119))
                        / (13)
                        * (1132203663)
                     - -263107577;
               } else {
                  var1 = (-300750755) * -70304393 - -1608388311 + (-84157206);
               }
               break;
            case -1724573698:
               return -1;
            case -1724573697:
               if (var0 <= (70)) {
                  var1 = 2116068341;
                  var1 = nw.j(var1, 1317769173);
               } else {
                  var1 = ((1246555291) - (-2070516929)) * 1666258007 - 1544031814;
               }
               break;
            case -1724573696:
               return var0 - 65 + 10;
            case -1724573695:
               if (var0 <= 102) {
                  var1 = 985831158;
                  var1 = nw.h(var1, 1483577232);
               } else {
                  var1 = -925849259;
                  var1 = nw.g(var1, 734656861);
               }
               break;
            case -1724573694:
               return var0 - (97) + (10);
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("۟܇݇دޝٜ\u0604ޣҁے֥ռҤثڈחҊ\u070eٯ", var10000, 0, 2, 1465247871);
      _s = var10000;
      a = _s[0];
      b = _s[1];
}

}
