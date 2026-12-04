package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.keybind.KeyModifiers;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.lang.reflect.Method;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;

public final class w {
   private static final String a;
   private static final String b;
   private static final Method c;
   private static final Method d;
   private static final Method e;
   private static final Method f;
   private static final Method g;
   private static final Object h;
private w() {
   }

   public static boolean a(ClientPlayerEntity var0) {
      int var2 = Math.max(1483590715, -1497929745) - 1539503532;

      while (true) {
         PlayerInput var10000;
         switch (var2) {
            case -55912819:
               var10000 = null;
               var2 = 858885112;
               var2 = to.l(var2, -1918822046);
               break;
            case -55912818:
               var10000 = var0.getLastPlayerInput();
               var2 = 858885112;
               var2 = to.m(var2, 883921020);
               break;
            case -55912817:
            default:
               if (var0 == null) {
                  var2 = (1170722205 ^ -787633591 ^ 819673852) - -1486453093;
               } else {
                  var2 = -1318014786;
                  var2 = to.k(var2, -2033527762);
               }
               continue;
            case -55912816:
               return true;
         }

         while (true) {
            switch (var2) {
               case 437276364:
               default:
                  PlayerInput var1 = var10000;
                  if (var0 != null) {
                     var2 = 271708560;
                     var2 = to.n(var2, -2073392230);
                  } else {
                     var2 = (118917122) - -1615654566 + (-158031232);
                  }

                  while (true) {
                     int var17;
                     switch (var2) {
                        case 1576540456:
                           var17 = 0;
                           var2 = Math.max(Math.max(1838355609, 735351648), -1463490692)
                              + 155782390;
                           break;
                        case 1576540457:
                           var17 = 1;
                           var2 = Math.max(Math.max(1838355609, 735351648), -1463490692)
                              + 155782390;
                           break;
                        case 1576540458:
                           if (!var0.isSprinting()) {
                              var2 = (Math.max(-1220112063, 2027356845) - (-2040695236))
                                    / 12
                                 - (-1595450062);
                           } else {
                              var2 = 118917122;
                              var2 = to.p(var2, -1420638873);
                           }
                           continue;
                        case 1576540459:
                        default:
                           if (!var0.hasVehicle()) {
                              var2 = (1432252314 / 10 - (1646638890) - -639640838)
                                    * (1464130611)
                                 - (1773755687);
                           } else {
                              var2 = 118917122;
                              var2 = to.o(var2, -1771670007);
                           }
                           continue;
                        case 1576540460:
                           if (b()) {
                              var2 = -1743516555;
                              var2 = to.u(var2, 1480790752);
                           } else {
                              var2 = 118917122 - -1615654566 + -158031232;
                           }
                           continue;
                        case 1576540461:
                           if (var1 != null) {
                              var2 = -128644463;
                              var2 = to.r(var2, -697940405);
                           } else {
                              var2 = -193158489;
                              var2 = to.q(var2, -1429582205);
                           }
                           continue;
                        case 1576540462:
                           if (!var1.sprint()) {
                              var2 = -193158489;
                              var2 = to.t(var2, -159790115);
                           } else {
                              var2 = 118917122;
                              var2 = to.s(var2, 2032257874);
                           }
                           continue;
                        case 1576540463:
                           throw null;
                     }

                     switch (var2) {
                        case 1994137999:
                        default:
                           return (boolean)var17;
                        case 1994138000:
                           throw null;
                     }
                  }
               case 437276365:
                  KeyModifiers.normalize(-1, 1, 7);
                  aq.c(-7, 0, (boolean)(1));
                  var2 = (383097783) / 14 + (1247971627) ^ -1823712705;
            }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean b() {
      int var3 = -1226512316;
      var3 = to.O(var3, -795574267);

      while (true) {
         switch (var3) {
            case -1603106269:
               return (boolean)((int)1922206076L ^ true);
            case -1603106268:
               if (g != null) {
                  var3 = (-358196524) / (15) / (2) / 5
                     - 1600718290;
               } else {
                  var3 = 244799703;
                  var3 = to.E(var3, -1971828433);
               }
               break;
            case -1603106267:
               if (e != null) {
                  var3 = -1539896563;
                  var3 = to.D(var3, -497998241);
               } else {
                  var3 = (244799703) - (-808051482) ^ -1632390702;
               }
               break;
            case -1603106266:
               if (h == null) {
                  var3 = 244799703;
                  var3 = to.G(var3, -2028477484);
               } else {
                  var3 = -445509225;
                  var3 = to.F(var3, 2079472645);
               }
               break;
            case -1603106265:
               throw null;
            case -1603106264:
            default:
               if (c != null) {
                  var3 = (-1692019998) / 14
                     + 119402749
                     - (431589184)
                     - (1170061257);
               } else {
                  var3 = 244799703;
                  var3 = to.A(var3, 468759715);
               }
               break;
            case -1603106263:
               if (d != null) {
                  var3 = 68829110;
                  var3 = to.C(var3, -1747685678);
               } else {
                  var3 = 244799703;
                  var3 = to.B(var3, 1644812885);
               }
               break;
            case -1603106262:
               Object var0;
               label166: {
                  label165: {
                     try {
                        var0 = c.invoke(null);
                        if (var0 != null) {
                           break label165;
                        }
                     } catch (ReflectiveOperationException | LinkageError var11) {
                        var3 = (-947006568)
                           - 311397243
                           + (1919224444)
                           - (-1500781249)
                           - 2083942072;
                        switch (var3) {
                           case 77659809:
                              throw null;
                           case 77659810:
                           default:
                              return (boolean)((int)-1795386756L ^ true);
                        }
                     }

                     var3 = Math.max(Math.max(-971466915, 135981449), 2121556218)
                           * 373580061
                           / 9
                        + (-740264638);
                     break label166;
                  }

                  var3 = 1343783220;
                  var3 = to.H(var3, -165464192);
               }

               switch (var3) {
                  case -899956122:
                     Object var1;
                     label154: {
                        label153: {
                           try {
                              var1 = d.invoke(var0);
                              if (var1 != null) {
                                 break label153;
                              }
                           } catch (ReflectiveOperationException | LinkageError var9) {
                              var3 = (-947006568)
                                 - 311397243
                                 + (1919224444)
                                 - (-1500781249)
                                 - 2083942072;
                              switch (var3) {
                                 case 77659809:
                                    throw null;
                                 case 77659810:
                                 default:
                                    return (boolean)((int)-1795386756L ^ true);
                              }
                           }

                           var3 = -1054006305;
                           var3 = to.K(var3, -1709632568);
                           break label154;
                        }

                        var3 = 1486420542;
                        var3 = to.J(var3, -2142874232);
                     }

                     switch (var3) {
                        case -1766607202:
                           Object var2;
                           label142: {
                              label141: {
                                 try {
                                    var2 = e.invoke(var1);
                                    if (var2 == null) {
                                       break label141;
                                    }
                                 } catch (ReflectiveOperationException | LinkageError var7) {
                                    var3 = (-947006568)
                                       - 311397243
                                       + (1919224444)
                                       - (-1500781249)
                                       - 2083942072;
                                    switch (var3) {
                                       case 77659809:
                                          throw null;
                                       case 77659810:
                                       default:
                                          return (boolean)((int)-1795386756L ^ true);
                                    }
                                 }

                                 var3 = (920374309 + 1440135461) * 1107973197 + (199578893);
                                 break label142;
                              }

                              var3 = ((1512976502) - (1946686729)) / (11)
                                 + 1016157371;
                           }

                           while (true) {
                              int var42;
                              switch (var3) {
                                 case 976729166:
                                    try {
                                       var42 = 1;
                                    } catch (ReflectiveOperationException | LinkageError var5) {
                                       var3 = (-947006568)
                                          - 311397243
                                          + (1919224444)
                                          - (-1500781249)
                                          - 2083942072;
                                       switch (var3) {
                                          case 77659809:
                                             throw null;
                                          case 77659810:
                                          default:
                                             return (boolean)((int)-1795386756L ^ true);
                                       }
                                    }

                                    var3 = -1336148199;
                                    var3 = to.M(var3, -1567044854);
                                    break;
                                 case 976729167:
                                 default:
                                    label131: {
                                       try {
                                          Boolean var43 = Boolean.TRUE;
                                          Method var10001 = g;
                                          Object[] var10003 = new Object[1];
                                          var10003[0] = h;
                                          if (!var43.equals(var10001.invoke(var2, var10003))) {
                                             break label131;
                                          }
                                       } catch (ReflectiveOperationException | LinkageError var6) {
                                          var3 = (-947006568)
                                             - 311397243
                                             + (1919224444)
                                             - (-1500781249)
                                             - 2083942072;
                                          switch (var3) {
                                             case 77659809:
                                                throw null;
                                             case 77659810:
                                             default:
                                                return (boolean)((int)-1795386756L ^ true);
                                          }
                                       }

                                       var3 = 1193318792
                                          - (-106421379)
                                          - 323011005;
                                       continue;
                                    }

                                    var3 = 1512976502;
                                    var3 = to.L(var3, 2103585827);
                                    continue;
                                 case 976729168:
                                    iu.s(Long.parseUnsignedLong("c1tm2vgtdvobd", 32) ^ 4542228785581268630L);
                                    uC.d();
                                 case 976729169:
                                    try {
                                       var42 = 0;
                                    } catch (ReflectiveOperationException | LinkageError var4) {
                                       var3 = (-947006568)
                                          - 311397243
                                          + (1919224444)
                                          - (-1500781249)
                                          - 2083942072;
                                       switch (var3) {
                                          case 77659809:
                                             throw null;
                                          case 77659810:
                                          default:
                                             return (boolean)((int)-1795386756L ^ true);
                                       }
                                    }

                                    var3 = -1336148199;
                                    var3 = to.N(var3, 257317420);
                              }

                              while (true) {
                                 switch (var3) {
                                    case 1596910234:
                                       hI.l(-3);
                                       me.a();
                                       var3 = (Math.max(-1397344513, 1470358859) - -16640157)
                                             / (13)
                                          - (-1397505527);
                                       break;
                                    case 1596910235:
                                    default:
                                       return (boolean)var42;
                                 }
                              }
                           }
                        case -1766607201:
                        default:
                           int var41;
                           try {
                              var41 = 0;
                           } catch (ReflectiveOperationException | LinkageError var8) {
                              var3 = (-947006568)
                                 - 311397243
                                 + (1919224444)
                                 - (-1500781249)
                                 - 2083942072;
                              switch (var3) {
                                 case 77659809:
                                    throw null;
                                 case 77659810:
                                 default:
                                    return (boolean)((int)-1795386756L ^ true);
                              }
                           }

                           var3 = (290098442 + -335809772) / (6) - 1339762198
                              ^ 1485854058;
                           switch (var3) {
                              case -148845436:
                                 return (boolean)(1);
                              case -148845435:
                              default:
                                 return (boolean)var41;
                           }
                        case -1766607200:
                           return (boolean)(1);
                     }
                  case -899956121:
                     dt.case -899956120:
                  default:
                     int var10000;
                     try {
                        var10000 = 0;
                     } catch (ReflectiveOperationException | LinkageError var10) {
                        var3 = (-947006568)
                           - 311397243
                           + (1919224444)
                           - (-1500781249)
                           - 2083942072;
                        switch (var3) {
                           case 77659809:
                              throw null;
                           case 77659810:
                           default:
                              return (boolean)((int)-1795386756L ^ true);
                        }
                     }

                     var3 = -1943169279;
                     var3 = to.I(var3, -2003327002);
                     switch (var3) {
                        case -1050296023:
                           return (boolean)(1);
                        case -1050296022:
                        default:
                           return (boolean)var10000;
                     }
               }
         }
      }
   }

   public static boolean c(int var0, int var1) {
      int var2 = -1641328345;
      var2 = to.z(var2, -1454507412);

      int var10000;
      label30:
      while (true) {
         switch (var2) {
            case -1762748237:
               var10000 = 0;
               var2 = 285157514;
               var2 = to.y(var2, -717640245);
               break label30;
            case -1762748235:
               var10000 = 1;
               var2 = 285157514 / (11) - (-456766135) - (-660413662)
                  ^ -951453552;
               break label30;
            case -1762748234:
            default:
               if (var0 >= 0) {
                  var2 = ((-374992378) * -1617667745 + -1650200764 ^ -1285156400)
                     - (-260568073);
               } else {
                  var2 = 67055918;
                  var2 = to.v(var2, 519242251);
               }
               break;
            case -1762748233:
               if (var1 >= 0) {
                  var2 = -933468460;
                  var2 = to.w(var2, -168783472);
               } else {
                  var2 = 67055918 ^ -557620195 ^ 1272106368;
               }
               break;
            case -1762748232:
               tM.a();
            case -1762748236:
               if (var0 < var1) {
                  var2 = -357167926;
                  var2 = to.x(var2, 398660371);
               } else {
                  var2 = 67055918 ^ -557620195 ^ 1272106368;
               }
         }
      }

      switch (var2) {
         case -2090097034:
            return (boolean)J.B(-2, 0, 0, -1);
         case -2090097033:
         default:
            return (boolean)var10000;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static int d() {
      int var3 = 617453251 - (1245478730) - (-285422634);

      while (true) {
         switch (var3) {
            case -342602845:
            default:
               if (c != null) {
                  var3 = Math.max(-2025776338, 1817398567) * (-61393205) ^ -16700343;
               } else {
                  var3 = -885402233;
                  var3 = to.b(var3, -636772060);
               }
               break;
            case -342602844:
               if (d != null) {
                  var3 = -1529698235 / 15 ^ 310354622;
               } else {
                  var3 = -885402233;
                  var3 = to.c(var3, 661104699);
               }
               break;
            case -342602843:
               return -1;
            case -342602842:
               label126: {
                  Object var0;
                  label125: {
                     label124: {
                        try {
                           var0 = c.invoke(null);
                           if (var0 != null) {
                              break label124;
                           }
                        } catch (ReflectiveOperationException | LinkageError | ClassCastException var10) {
                           var3 = ((745367824) - -165743290) / (12)
                              + 1512593247
                              - (972241700);
                           break label126;
                        }

                        var3 = 1274432274 / (16)
                              - 1794331403
                              - -1542444414
                           ^ 1574737020;
                        break label125;
                     }

                     var3 = -411374324 * 1747214507 - (1162437549);
                  }

                  label118:
                  switch (var3) {
                     case -1469615274:
                        throw null;
                     case -1469615273:
                        Object var1;
                        label113: {
                           label112: {
                              try {
                                 var1 = d.invoke(var0);
                                 if (var1 != null) {
                                    break label112;
                                 }
                              } catch (ReflectiveOperationException | LinkageError | ClassCastException var8) {
                                 var3 = ((745367824) - -165743290) / (12)
                                    + 1512593247
                                    - (972241700);
                                 break;
                              }

                              var3 = 1052267586;
                              var3 = to.f(var3, 1890362962);
                              break label113;
                           }

                           var3 = Math.max(
                                 -2000789205 - -810057987 - (418615804), 1569835467
                              )
                              + -2076135318
                              + (-1556354887);
                        }

                        switch (var3) {
                           case -2062654740:
                           default:
                              int var29;
                              try {
                                 var29 = -1;
                              } catch (ReflectiveOperationException | LinkageError | ClassCastException var7) {
                                 var3 = ((745367824) - -165743290) / (12)
                                    + 1512593247
                                    - (972241700);
                                 break label118;
                              }

                              var3 = -444222240;
                              var3 = to.g(var3, 1250709511);
                              switch (var3) {
                                 case 1671708110:
                                 default:
                                    return var29;
                                 case 1671708111:
                                    throw null;
                              }
                           case -2062654739:
                              throw null;
                           case -2062654738:
                              Object var2;
                              label101: {
                                 label100: {
                                    try {
                                       var2 = e.invoke(var1);
                                       if (var2 != null) {
                                          break label100;
                                       }
                                    } catch (ReflectiveOperationException | LinkageError | ClassCastException var6) {
                                       var3 = ((745367824) - -165743290) / (12)
                                          + 1512593247
                                          - (972241700);
                                       break label118;
                                    }

                                    var3 = (-187005929) + (-2121860197) ^ -890842588;
                                    break label101;
                                 }

                                 var3 = -640082787;
                                 var3 = to.h(var3, -929938185);
                              }

                              int var28;
                              switch (var3) {
                                 case -1131958892:
                                    jT.i(5, 10, 2);
                                    return -11973;
                                 case -1131958891:
                                    try {
                                       var28 = ((Number)f.invoke(var2)).intValue();
                                    } catch (ReflectiveOperationException | LinkageError | ClassCastException var4) {
                                       var3 = ((745367824) - -165743290) / (12)
                                          + 1512593247
                                          - (972241700);
                                       break label118;
                                    }

                                    var3 = 511723309;
                                    var3 = to.j(var3, 1810991503);
                                    break;
                                 case -1131958890:
                                 default:
                                    try {
                                       var28 = -1;
                                    } catch (ReflectiveOperationException | LinkageError | ClassCastException var5) {
                                       var3 = ((745367824) - -165743290) / (12)
                                          + 1512593247
                                          - (972241700);
                                       break label118;
                                    }

                                    var3 = 423332337;
                                    var3 = to.i(var3, -121346273);
                              }

                              switch (var3) {
                                 case -1526804783:
                                    return var28;
                                 case -1526804782:
                                 default:
                                    return var28;
                                 case -1526804781:
                                    GrimCombatCoordinator.pp$2ef9c39d$cleanInventoryWindowAvailable();
                                    return 2;
                              }
                        }
                     case -1469615272:
                     default:
                        label117: {
                           int var10000;
                           try {
                              var10000 = -1;
                           } catch (ReflectiveOperationException | LinkageError | ClassCastException var9) {
                              var3 = ((745367824) - -165743290) / (12)
                                 + 1512593247
                                 - (972241700);
                              break label117;
                           }

                           var3 = (
                                    -2040690887 * 1320229667 / (13)
                                       + -922394712
                                 )
                                 * (1598522243)
                              ^ -654753596;
                           switch (var3) {
                              case -511448362:
                              default:
                                 return var10000;
                              case -511448361:
                                 ar.f(
                                    Long.parseUnsignedLong("cq1eljr0h8d41", 32) ^ 3673295043229895548L,
                                    Long.parseUnsignedLong("6sc08vr17823q", 32) ^ -7939856033331284084L,
                                    (boolean)(1),
                                    (boolean)(1)
                                 );
                                 return 64;
                           }
                        }
                  }
               }

               while (true) {
                  switch (var3) {
                     case 616277472:
                        kl.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("6lcdur58lb4jr", 32) ^ 7688135879479890555L),
                           -4,
                           2
                        );
                        var3 = -1709231208;
                        var3 = to.a(var3, -422806519);
                        break;
                     case 616277473:
                     default:
                        return -1;
                  }
               }
            case -342602841:
               ev.e((boolean)(0), -1);
               GuiDraw.withAlphaJava(1, 2);
               return ua.u(3, 1);
            case -342602840:
               if (e != null) {
                  var3 = ((-173832747) + -1837100128 ^ 423329472) + (1518035956);
               } else {
                  var3 = -885402233;
                  var3 = to.d(var3, -1924463154);
               }
               break;
            case -342602839:
               if (f == null) {
                  var3 = (
                        (-885402233 / (7) - (-1308303493)) / (16)
                           ^ 2016748600
                     )
                     - (-1866601990);
               } else {
                  var3 = -550489511;
                  var3 = to.e(var3, 1795230721);
               }
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u(
         "ؒѠۆ\u05cbաԹԞڦӦӻצيߒ߱\u05fdъڵ\u070f٤ݏټݼޢшѐڔ֬ՓѫۅԬݢԑڒړڡ։\u05c9խДݶґږҙڳօٲ֎߫Օѩߴߋڙٓҡݏ׆Ճ\u0590\u05ceғнԞѫӫݝܢޞԏݝӽ܍ܔѱ۔ܑј߆ѝؠЊիҘќܗ\u070eًӷ֑ٙ\u07bfӫҮܦڃܲߋۚډݒѳ\u05cbҴފьՓӳحڠԷҼקۧۄԻ՚ىߦݧӣֵ݉ٝܔУݚݚдѿ",
         var10000,
         0,
         2,
         -606185507
      );
      _s = var10000;
      a = _s[0];
      b = _s[1];
Method var0 = null;
      Method var1 = null;
      Method var2 = null;
      Method var3 = null;
      Method var4 = null;
      Object var5 = null;

      try {
         Class var6 = Class.forName("com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator");
         Class var7 = Class.forName("com.viaversion.viaversion.api.protocol.version.ProtocolVersion");
         var0 = var6.getMethod("getPlayNetworkUserConnection");
         Class var8 = Class.forName("com.viaversion.viaversion.api.connection.UserConnection");
         var1 = var8.getMethod("getProtocolInfo");
         Class var9 = Class.forName("com.viaversion.viaversion.api.connection.ProtocolInfo");
         var2 = var9.getMethod("serverProtocolVersion");
         var3 = var7.getMethod("getVersion");
         String var10001 = "olderThan";
         Class[] var10002 = new Class[1];
         var10002[0] = var7;
         var4 = var7.getMethod(var10001, var10002);
         var5 = var7.getField("v1_21_2").get(null);
      } catch (ReflectiveOperationException | LinkageError var10) {
      }

      c = var0;
      d = var1;
      e = var2;
      f = var3;
      g = var4;
      h = var5;
   }

}
