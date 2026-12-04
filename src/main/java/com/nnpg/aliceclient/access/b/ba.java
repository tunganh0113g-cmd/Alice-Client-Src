package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.SlotUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class ba {
   private static ba a;
   private long b;
   private final MinecraftClient c = MinecraftClient.getInstance();
   private Object d;
   private mp e;
   private int f = -1;
   private boolean g;
   private ClientPlayerEntity h;
   private ClientPlayerEntity i;
   private ca j;
public ba(Object var1) {
      this.d = var1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void a() {
      int var4 = Math.max(224966230, 942144903) ^ -922908017;
      switch (var4) {
         case -254118136:
         default:
            Object var1 = this.d;
            var4 = -1041989148;
            var4 = dH.v(var4, -704705780);

            label89: {
               label88:
               while (true) {
                  Throwable var10000;
                  label84:
                  switch (var4) {
                     case -637230608:
                        var4 = 739321574;
                        var4 = dH.y(var4, 337966633);
                        continue;
                     case -637230607:
                     default:
                        label82: {
                           try {
                              if (var1 == null) {
                                 break label82;
                              }
                           } catch (Throwable var7) {
                              var10000 = var7;
                              var4 = -1373909367;
                              var4 = dH.E(var4, 1731211183);
                              switch (var4) {
                                 case 2115563274:
                                    break label88;
                                 case 2115563275:
                                 default:
                                    break label84;
                              }
                           }

                           var4 = -739170886;
                           var4 = dH.x(var4, -195413167);
                           continue;
                        }

                        var4 = -1184724545;
                        var4 = dH.w(var4, -417120956);
                        continue;
                     case -637230606:
                        break label89;
                     case -637230605:
                        this.b();
                        return;
                     case -637230604:
                        label77: {
                           try {
                              this.m();
                           } catch (Throwable var6) {
                              var10000 = var6;
                              var4 = -1373909367;
                              var4 = dH.E(var4, 1731211183);
                              switch (var4) {
                                 case 2115563274:
                                    break label88;
                                 case 2115563275:
                                 default:
                                    break label77;
                              }
                           }

                           var4 = Math.max(
                                 -1184724545 / (14)
                                    + (-1614011183)
                                    + (1231596506),
                                 1795826329
                              )
                              ^ -1324448919;
                           continue;
                        }
                  }

                  Throwable var2 = var10000;
                  var4 = 121923725;
                  var4 = dH.z(var4, -1698608004);

                  while (true) {
                     switch (var4) {
                        case -666104762:
                           var4 = 327116597;
                           var4 = dH.A(var4, 1422873231);
                           break;
                        case -666104761:
                           break label89;
                        case -666104760:
                        default:
                           try {
                              this.b();
                           } catch (Throwable var5) {
                              var4 = -966730715;
                              var4 = dH.F(var4, -1254567285);
                              switch (var4) {
                                 case -1878118452:
                                    kN.a();
                                    qN.k(
                                       4,
                                       2,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4a4vtdk7m19u3", 32) ^ -368172099662993469L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("fms1arub7us4b", 32) ^ -4282876105838333813L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("532bv73ivk53", 32) ^ 4430499669586464931L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("eapq68pqefa76", 32) ^ -2700112183162328858L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("f9aguvijtlunm", 32) ^ -5428492330344973578L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("7u1of6o0aa9sj", 32) ^ 4541615473839908755L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("couji9pg5r79d", 32) ^ -3712529261863789267L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("avnmramc55q63", 32) ^ -1154932143746258749L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("a37culrrmpbfo", 32) ^ -2189419369519600136L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1ccqorsbutu4s", 32) ^ 3009346691216111772L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6a1uc5417n7gp", 32) ^ 2668325780747689497L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("4unkve79gu677", 32) ^ 1115379168948721895L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("bq65thd9jmaq7", 32) ^ 209625788767218503L)
                                    );
                                 case -1878118451:
                              }

                              if (var5 != var2) {
                                 var4 = -2077185451;
                                 var4 = dH.C(var4, 1516374919);
                                 switch (var4) {
                                    case 858167961:
                                    default:
                                       var2.addSuppressed(var5);
                                       var4 = 327116597;
                                       var4 = dH.D(var4, -2146225625);
                                       continue;
                                    case 858167962:
                                       break label89;
                                 }
                              } else {
                                 var4 = 327116597;
                                 var4 = dH.B(var4, 507425338);
                                 break;
                              }
                           }

                           var4 = -1958610356 * -1696881785
                              ^ -1855885742;
                           break;
                        case -666104759:
                           throw var2;
                     }
                  }
               }

               jT.i(0, 0, -1);
               wa.a();
               return;
            }

            ai.p(0, 5, 1);
            oY.v(
               2,
               Double.longBitsToDouble(Long.parseUnsignedLong("25njp2rvo877h", 32) ^ 2102751215711689969L),
               Double.longBitsToDouble(Long.parseUnsignedLong("83fpauqjor455", 32) ^ 4489854592373067941L),
               (boolean)(1),
               -7,
               1,
               (boolean)(1)
            );
            return;
         case -254118135:
            fI.a();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b() {
      int var2 = Math.max(669079091, 1418381705) + -575584148 - (-1838215314);

      while (true) {
         switch (var2) {
            case -1613954428:
               this.j = null;
               this.i = null;
               this.h = null;
               this.e = null;
               this.f = -1;
               this.q();
               this.d = null;
               var2 = -1769427254 / 12 + 813187379 ^ -1201451710;
               break;
            case -1613954427:
               gn.j(-1);
               jI.m(
                  (boolean)((int)45964686L ^ true),
                  (boolean)(0),
                  (boolean)((int)1170508139L ^ true),
                  (boolean)(1),
                  -1,
                  13,
                  Long.parseUnsignedLong("81v3eel3icpm1", 32) ^ -9152318892739762496L,
                  Long.parseUnsignedLong("a0l0olpsja1n3", 32) ^ 6893857991960492316L,
                  Double.longBitsToDouble(Long.parseUnsignedLong("47jhn6r9g7hp5", 32) ^ -275221818615019739L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("duao9gg7ct7fp", 32) ^ -2244189526525305351L)
               );
               return;
            case -1613954426:
               return;
            case -1613954425:
            default:
               try {
                  this.z();
               } catch (Throwable var4) {
                  var2 = 1980094532;
                  var2 = dH.a(var2, 1591834998);
                  switch (var2) {
                     case 1444566652:
                        nu.m(0, 0, 1);
                        br.q(2);
                        return;
                     case 1444566653:
                     default:
                        this.j = null;
                        this.i = null;
                        this.h = null;
                        this.e = null;
                        this.f = -1;
                        this.q();
                        this.d = null;
                        throw var4;
                  }
               }

               var2 = (-532223754 - -1319336258 + 827382016) / 9
                  + (1517454083)
                  - (-984170505);
         }
      }
   }

   public static void c() {
      int var1 = -2017553168;
      var1 = dH.J(var1, 47681175);
      ba var0;
      switch (var1) {
         case 1830206828:
            uz.c(
               2,
               0,
               (boolean)((int)-1974592098L ^ true),
               2,
               (boolean)(1),
               5
            );
         case 1830206827:
         default:
            var0 = a;
            if (var0 != null) {
               var1 = 761302505;
               var1 = dH.H(var1, 2079354650);
            } else {
               var1 = ((-490886891) - (784430250)) * 289230261 - 466413147;
            }
      }

      while (true) {
         switch (var1) {
            case -1714988982:
               fg.f(Double.longBitsToDouble(Long.parseUnsignedLong("ch7jqqsh74lg3", 32) ^ -617421034488703485L));
            case -1714988981:
            default:
               var0.m();
               var1 = -490886891;
               var1 = dH.I(var1, 21632959);
               break;
            case -1714988980:
               return;
         }
      }
   }

   public sU d(Item var1, int var2) {
      return this.i(var1, var2, (boolean)((int)844073649L ^ true), (boolean)(0));
   }

   public sU e(Item var1, int var2) {
      return this.i(var1, var2, (boolean)(1), (boolean)((int)-853827797L ^ true));
   }

   public sU f(Item var1, int var2) {
      return this.i(var1, var2, (boolean)((int)-406587226L ^ true), (boolean)((int)805481394L ^ true));
   }

   public sU g(Item var1, int var2) {
      return this.i(var1, var2, (boolean)(1), (boolean)(0));
   }

   public sU h(Item var1, int var2, int var3) {
      return this.j(var1, var2, (boolean)(1), (boolean)((int)2072631056L ^ true), Math.max(1, var3));
   }

   private sU i(Item var1, int var2, boolean var3, boolean var4) {
      return this.j(var1, var2, var3, var4, 1);
   }

   private sU j(Item var1, int var2, boolean var3, boolean var4, int var5) {
      int var9 = 717851867 - 1721844748 - (-1989267946);

      while (true) {
         int var10000;
         switch (var9) {
            case 985275059:
               this.m();
               return sU.b;
            case 985275060:
               return sU.b;
            case 985275061:
               if (this.c.player != null) {
                  var9 = (-233657532) - -798061302 ^ 454952066;
               } else {
                  var9 = 596452153;
                  var9 = dH.am(var9, -335745522);
               }
               continue;
            case 985275062:
               return null;
            case 985275063:
               if (var3) {
                  var9 = ((-626254551) - 1839205465) * 1193686149 ^ 1932846763;
               } else {
                  var9 = 1418971406;
                  var9 = dH.ao(var9, 583269617);
               }
               continue;
            case 985275064:
               if (var1 == null) {
                  var9 = 596452153;
                  var9 = dH.an(var9, 927015910);
               } else {
                  var9 = (827672216 - (376731918)) / 5 * -487989597
                     ^ -137642616
                     ^ -1039978226;
               }
               continue;
            case 985275065:
            default:
               if (GrimCombatCoordinator.emergencyOffhandCorrectionPending()) {
                  var9 = -156981796;
                  var9 = dH.al(var9, -718430531);
               } else {
                  var9 = -119776405;
                  var9 = dH.ak(var9, 1287573845);
               }
               continue;
            case 985275066:
               var10000 = this.t(var1);
               var9 = ((124075358) + -1177053321) / (2) - -634137575
                  ^ -536037117
                  ^ -1370276171;
               break;
            case 985275067:
               var10000 = this.u(var1, var2, var5);
               var9 = (124075358 + (-1177053321)) / 2 - -634137575
                  ^ -536037117
                  ^ -1370276171;
         }

         while (true) {
            switch (var9) {
               case 1211437539:
                  tm.o(2);
                  gM.k(-6, -11431);
                  var9 = 654884960;
                  var9 = dH.aj(var9, -1712741788);
                  break;
               case 1211437540:
               default:
                  int var6 = var10000;
                  if (var6 >= 0) {
                     var9 = ((2052560139) + 1671302734 + (-548577721)) * -1499672225
                        + -1538432832;
                  } else {
                     var9 = 1134863598;
                     var9 = dH.ap(var9, 144563184);
                  }

                  while (true) {
                     switch (var9) {
                        case 1375640348:
                           return sU.b;
                        case 1375640349:
                           if (var2 > (8)) {
                              var9 = -231398821;
                              var9 = dH.as(var9, -1102991811);
                           } else {
                              var9 = -709366311;
                              var9 = dH.ar(var9, 1090654439);
                           }
                           break;
                        case 1375640350:
                           if (var2 >= 0) {
                              var9 = 1760398562;
                              var9 = dH.aq(var9, -134839614);
                           } else {
                              var9 = Math.max(
                                    -231398821 / 7 + 343345311 - 500770047,
                                    2091960158
                                 )
                                 ^ 760110146;
                           }
                           break;
                        case 1375640351:
                           throw null;
                        case 1375640352:
                        default:
                           this.m();
                           return new un(var6);
                        case 1375640353:
                           int var7 = this.v(var1, var2, var5);
                           if (var7 < 0) {
                              var9 = (1055863277) * (-70074169) * -1901125749 / 6
                                 ^ 1087562441;
                           } else {
                              var9 = 940412545;
                              var9 = dH.at(var9, -117528894);
                           }

                           while (true) {
                              switch (var9) {
                                 case -1227209275:
                                    if (w.a(this.c.player)) {
                                       var9 = (-1332597556) / (10)
                                             - (-1654648485)
                                             - (-808737678)
                                          ^ 1010347417;
                                    } else {
                                       var9 = -905897274;
                                       var9 = dH.aF(var9, 1585938782);
                                    }
                                    break;
                                 case -1227209274:
                                    qp var8 = tS.o(this.d);
                                    if (var8 == qp.c) {
                                       var9 = -16069993;
                                       var9 = dH.aI(var9, 1456172087);
                                    } else {
                                       var9 = Math.max(1451228854, -1369474386)
                                          + 974077878
                                          + (373926475);
                                    }

                                    while (true) {
                                       switch (var9) {
                                          case -1495734098:
                                             this.e.f = nh.b;
                                             var9 = -1786552346;
                                             var9 = dH.aO(var9, -614456466);
                                             continue;
                                          case -1495734097:
                                             if (this.e.f == nh.c) {
                                                var9 = Math.max(
                                                      Math.max(-548391628 + -710645328, -98407513)
                                                         * (920265787),
                                                      -1685616008
                                                   )
                                                   - (-1133550908);
                                             } else {
                                                var9 = 470885232;
                                                var9 = dH.aM(var9, 239033503);
                                             }
                                             continue;
                                          case -1495734096:
                                             if (this.e.f != nh.b) {
                                                var9 = 459345079;
                                                var9 = dH.aL(var9, 2053046794);
                                             } else {
                                                var9 = -548391628;
                                                var9 = dH.aK(var9, 677609944);
                                             }
                                             continue;
                                          case -1495734095:
                                             return sU.b;
                                          case -1495734094:
                                             return sU.b;
                                          case -1495734093:
                                             if (!this.p()) {
                                                var9 = -833984087;
                                                var9 = dH.aJ(var9, -1506878089);
                                             } else {
                                                var9 = Math.max(-53863976, -1131089496)
                                                      + (-1286051727)
                                                   ^ 385510137;
                                             }
                                             continue;
                                          case -1495734092:
                                             if (this.e.g) {
                                                var9 = 1270371020 - (-1786960931) - 258098739;
                                             } else {
                                                var9 = -1759854541;
                                                var9 = dH.aN(var9, -1187838102);
                                             }
                                             continue;
                                          case -1495734091:
                                             this.e.f = nh.b;
                                             return sU.b;
                                          case -1495734090:
                                             if (this.e.f == nh.d) {
                                                var9 = Math.max(-111264139 + (-258867868), 1276388408)
                                                   + 1124677927
                                                   - (-398166869);
                                             } else {
                                                var9 = (
                                                         2144823910 / 16 * 1504093817
                                                            ^ -1594906550
                                                      )
                                                      / (15)
                                                   ^ -1606447154;
                                             }
                                             continue;
                                          case -1495734089:
                                             if (var8 == qp.b) {
                                                var9 = (-2079668393 - 1551368865 ^ -1163161016)
                                                   + 161452474;
                                             } else {
                                                var9 = (-56198441 - (1777068593)) / (13)
                                                   + -1354713552;
                                             }
                                             continue;
                                          case -1495734088:
                                             return sU.b;
                                          case -1495734087:
                                             return sU.b;
                                          case -1495734086:
                                          default:
                                             this.r();
                                             return sU.b;
                                          case -1495734085:
                                             return null;
                                          case -1495734084:
                                       }

                                       this.r();
                                       var9 = (-1786552346) * -16238419 + (-957953468);
                                    }
                                 case -1227209273:
                                    if (this.e.e != var5) {
                                       var9 = 1998631986;
                                       var9 = dH.aC(var9, -1927382892);
                                    } else {
                                       var9 = 576533284;
                                       var9 = dH.aB(var9, 1244206231);
                                    }
                                    break;
                                 case -1227209272:
                                    if (!this.s()) {
                                       var9 = 523849058;
                                       var9 = dH.av(var9, -303792321);
                                    } else {
                                       var9 = -896462703;
                                       var9 = dH.au(var9, -1043837796);
                                    }
                                    break;
                                 case -1227209271:
                                    throw null;
                                 case -1227209270:
                                    this.m();
                                    return sU.b;
                                 case -1227209269:
                                 default:
                                    this.m();
                                    return sU.a;
                                 case -1227209268:
                                    if (this.e.d == var4) {
                                       var9 = -1739763285;
                                       var9 = dH.aA(var9, -20707237);
                                    } else {
                                       var9 = 1998631986
                                             - (-844218431)
                                             - (2029962489)
                                             - -714951603
                                          ^ -305479943;
                                    }
                                    break;
                                 case -1227209267:
                                    if (!this.x()) {
                                       var9 = Math.max(-1787734054 - -1583871023, 1534939441)
                                          + (1532818594);
                                    } else {
                                       var9 = -1894068637;
                                       var9 = dH.aH(var9, -1387730842);
                                    }
                                    break;
                                 case -1227209266:
                                    this.r();
                                    return sU.b;
                                 case -1227209265:
                                    if (this.e.b == var2) {
                                       var9 = -1727216485;
                                       var9 = dH.az(var9, -2041854274);
                                    } else {
                                       var9 = (1998631986)
                                             - -844218431
                                             - (2029962489)
                                             - -714951603
                                          ^ -305479943;
                                    }
                                    break;
                                 case -1227209264:
                                    if (!var4) {
                                       var9 = -1077717286;
                                       var9 = dH.aE(var9, 1920696900);
                                    } else {
                                       var9 = (
                                             -905897274 / 10
                                                ^ -2112316440
                                                ^ -749543014
                                          )
                                          + 184972867;
                                    }
                                    break;
                                 case -1227209263:
                                    this.r();
                                    return sU.b;
                                 case -1227209262:
                                    this.m();
                                    this.e = new mp(var1, var2, var3, var4, var5);
                                    var9 = 576533284;
                                    var9 = dH.aD(var9, -207039833);
                                    break;
                                 case -1227209261:
                                    return sU.b;
                                 case -1227209260:
                                    if (this.e != null) {
                                       var9 = -2061216140;
                                       var9 = dH.aw(var9, -40259848);
                                    } else {
                                       var9 = (1998631986)
                                             - (-844218431)
                                             - (2029962489)
                                             - (-714951603)
                                          ^ -305479943;
                                    }
                                    break;
                                 case -1227209259:
                                    if (this.e.a == var1) {
                                       var9 = 6347229;
                                       var9 = dH.ay(var9, 1870572135);
                                    } else {
                                       var9 = 1998631986;
                                       var9 = dH.ax(var9, -1008418028);
                                    }
                                    break;
                                 case -1227209258:
                                    if (var4) {
                                       var9 = 1399077759;
                                       var9 = dH.aG(var9, 1525553260);
                                    } else {
                                       var9 = (
                                             Math.max(987194152, 975301624)
                                                ^ 1834354902
                                                ^ 183688929
                                          )
                                          + 1499893927;
                                    }
                                    break;
                                 case -1227209257:
                                    if (this.e.c == var3) {
                                       var9 = 1251248815
                                          + -313753414
                                          - (-74514719)
                                          - (-2055747908);
                                    } else {
                                       var9 = (1998631986)
                                             - (-844218431)
                                             - (2029962489)
                                             - -714951603
                                          ^ -305479943;
                                    }
                              }
                           }
                     }
                  }
            }
         }
      }
   }

   public void k() {
      int var1 = (1168122408 / (15) - (912825549)) * (-36901359)
         - (910713872)
         + (-2028098940);

      while (true) {
         switch (var1) {
            case -2080231410:
               G.j(1000, 16, (boolean)((int)655024402L ^ true), -8);
               return;
            case -2080231409:
               if (this.e.f == nh.b) {
                  var1 = (910257675 / (2) + 1827669996) / 16
                     - 502661157
                     - (1451809723);
               } else {
                  var1 = 318169673 / (5) + (1179605559)
                     ^ -1641651417
                     ^ 1346242419;
               }
               break;
            case -2080231408:
               this.y();
               var1 = (318169673) / 5 + 1179605559
                  ^ -1641651417
                  ^ 1346242419;
               break;
            case -2080231407:
               return;
            case -2080231406:
            default:
               if (this.e != null) {
                  var1 = (-1218307116) * (-1615192563) - 792990128;
               } else {
                  var1 = -276807231;
                  var1 = dH.ad(var1, -1984995382);
               }
               break;
            case -2080231405:
               return;
            case -2080231404:
               if (a != this) {
                  var1 = -276807231;
                  var1 = dH.af(var1, 1197633198);
               } else {
                  var1 = -960316798;
                  var1 = dH.ae(var1, -794924071);
               }
               break;
            case -2080231403:
               this.e.g = (boolean)(0);
               this.e.f = nh.b;
               var1 = -115762060 - (899971281) ^ 1198986156;
               break;
            case -2080231402:
               if (this.e.f == nh.d) {
                  var1 = Math.max(
                        Math.max(-1072719000, -1119574141) ^ 34999152 ^ -998729206,
                        2049458125
                     )
                     + 165277768;
               } else {
                  var1 = -115762060 - (899971281) ^ 1198986156;
               }
         }
      }
   }

   public void l() {
      int var2 = Math.max(-527271268 ^ 24918610, 173417380) - (957348959);

      while (true) {
         int var10000;
         switch (var2) {
            case -783931585:
               if (this.e.f != nh.c) {
                  var2 = Math.max(-710967628 ^ 490325427, -1569587559) - -144665657;
               } else {
                  var2 = Math.max(681009120, 1890412925) / (15)
                     + (-909959103);
               }
               continue;
            case -783931584:
               return;
            case -783931583:
               if (this.c.player != null) {
                  var2 = (-954962856) * -2144160147 - -1599960527;
               } else {
                  var2 = -1051985162 + 268053581;
               }
               continue;
            case -783931582:
               throw null;
            case -783931581:
               var10000 = 0;
               var2 = Math.max(-1817090693 + 419589599, -1033981244) * 336677603
                  - (189433636)
                  + 1420616891;
               break;
            case -783931580:
               if (this.c.player == this.h) {
                  var2 = 1199552828;
                  var2 = dH.S(var2, 259139515);
               } else {
                  var2 = -1259177914;
                  var2 = dH.R(var2, 1725512763);
               }
               continue;
            case -783931579:
            default:
               this.g = this.x();
               if (this.e == null) {
                  var2 = -1647407456;
                  var2 = dH.P(var2, -651869011);
               } else {
                  var2 = 1666332533 / (3) * 2067308327 ^ -535185252;
               }
               continue;
            case -783931578:
               return;
            case -783931577:
               if (this.c.player.input == this.j) {
                  var2 = -898347442;
                  var2 = dH.U(var2, 1494891848);
               } else {
                  var2 = -1259177914;
                  var2 = dH.T(var2, 1879523904);
               }
               continue;
            case -783931576:
               this.z();
               this.h = null;
               return;
            case -783931575:
               if (this.g) {
                  var2 = 510114853;
                  var2 = dH.Q(var2, -1272836406);
               } else {
                  var2 = -1051985162 + (268053581);
               }
               continue;
            case -783931574:
               var10000 = 1;
               var2 = Math.max((-1817090693) + 419589599, -1033981244)
                     * 336677603
                  - (189433636)
                  + (1420616891);
               break;
            case -783931573:
               if (this.e.f == nh.b) {
                  var2 = (1295609784 / 16 / (14) ^ -1847960515)
                     - -1069812143;
               } else {
                  var2 = ((467282227) / (2) ^ 1700953152)
                        / 11
                     ^ -658030176;
               }
               continue;
         }

         switch (var2) {
            case 839616866:
               mC.e(1);
               return;
            case 839616867:
            default:
               int var1 = var10000;
               this.z();
               this.h = null;
               this.e.g = (boolean)var1;
               mp var14 = this.e;
               if (var1 != 0) {
                  var2 = 204750321;
                  var2 = dH.V(var2, 454161066);
               } else {
                  var2 = (383579268) / 13 + -356156644 + (-1337031732);
               }

               nh var10001;
               switch (var2) {
                  case -1663682281:
                     qM.a();
                     return;
                  case -1663682280:
                  default:
                     var10001 = nh.d;
                     var2 = -1762154290;
                     var2 = dH.W(var2, -752577748);
                     break;
                  case -1663682279:
                     var10001 = nh.b;
                     var2 = Math.max(
                           Math.max(-1762154290 ^ 1295985221, -1092830171),
                           263100919
                        )
                        ^ -1583924360;
               }

               switch (var2) {
                  case -1371954546:
                     throw null;
                  case -1371954545:
                  default:
                     var14.f = var10001;
                     return;
               }
         }
      }
   }

   public void m() {
      int var9 = -1629473996 ^ 1301027913 ^ 1148700644;

      while (true) {
         switch (var9) {
            case -1759778664:
               bY.i(Double.longBitsToDouble(Long.parseUnsignedLong("2e9d7cut2urb0", 32) ^ 1789520490896780640L), 1);
               HudDraw.inset(2, 0, 0);
               var9 = 1793898662;
               var9 = dH.bQ(var9, -138489898);
               break;
            case -1759778663:
            default:
               this.f = -1;
               ca var1 = this.j;
               ClientPlayerEntity var2 = this.i;
               ClientPlayerEntity var3 = this.h;
               mp var4 = this.e;
               long var5 = this.b;
               var9 = Math.max((-1489612731) / 7 * -1847814421, 344160884)
                     * (-1354628667)
                  ^ -318881337;

               while (true) {
                  switch (var9) {
                     case -882386706:
                        var9 = 1883728385;
                        var9 = dH.bS(var9, -2114598082);
                        break;
                     case -882386705:
                        lo.b(2);
                        SlotUtils.pp$5e1649ef$survivalId(-1);
                     case -882386707:
                     default:
                        try {
                           tS.p(this.d);
                        } catch (Throwable var11) {
                           var9 = 147774324;
                           var9 = dH.bV(var9, -2056484154);
                           switch (var9) {
                              case -1903858357:
                              default:
                                 Throwable var7 = var11;
                                 var9 = (1346385110) + 905777341 + 1089966223
                                    ^ 2041024264;

                                 while (true) {
                                    switch (var9) {
                                       case -1097639639:
                                          return;
                                       case -1097639638:
                                       default:
                                          try {
                                             this.n(var1, var2, var3, var4, var5);
                                          } catch (Throwable var10) {
                                             var9 = (-1280881915 * 1906423425 ^ 391763954)
                                                - -510704980;
                                             switch (var9) {
                                                case -317765174:
                                                   throw null;
                                                case -317765173:
                                                default:
                                                   if (var10 != var7) {
                                                      var9 = 2131167640
                                                         - -392454791
                                                         + 851560309
                                                         + (377002525)
                                                         - 1773723962;
                                                      switch (var9) {
                                                         case 1978461303:
                                                         default:
                                                            var7.addSuppressed(var10);
                                                            var9 = Math.max(
                                                                  (1403922872 + (-342128043)) / (9),
                                                                  -1806141149
                                                               )
                                                               + (-1215616839);
                                                            continue;
                                                         case 1978461304:
                                                            throw null;
                                                      }
                                                   } else {
                                                      var9 = 1403922872;
                                                      var9 = dH.bU(var9, -324969649);
                                                      continue;
                                                   }
                                             }
                                          }

                                          var9 = Math.max(-305545561 * -1857483355, -861443876)
                                             - (-627459993)
                                             - -584561903;
                                          break;
                                       case -1097639637:
                                          var9 = 1403922872;
                                          var9 = dH.bT(var9, -1334539767);
                                          break;
                                       case -1097639636:
                                          throw var7;
                                    }
                                 }
                              case -1903858358:
                                 throw null;
                           }
                        }

                        var9 = 21980823;
                        var9 = dH.bR(var9, 1604129663);
                        break;
                     case -882386704:
                        this.n(var1, var2, var3, var4, var5);
                        return;
                  }
               }
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void n(ca var1, ClientPlayerEntity var2, ClientPlayerEntity var3, mp var4, long var5) {
      int var8 = ((214246922) - (-1427937169) ^ -13524407)
            * 1248223285
            / 6
         - 310751756;

      while (true) {
         switch (var8) {
            case -90710949:
               return;
            case -90710948:
               this.q();
               var8 = 1581139010 / 7 + (35021028)
                  ^ -182771530;
               break;
            case -90710947:
            default:
               try {
                  this.A(var1, var2);
               } catch (Throwable var15) {
                  Throwable var10000 = var15;
                  var8 = 745576702;
                  var8 = dH.q(var8, -1371558881);
                  switch (var8) {
                     case 1492464533:
                     default:
                        while (true) {
                           boolean var11 = false /* VF: Semaphore variable */;

                           Throwable var7;
                           try {
                              var11 = true;
                              var7 = var10000;
                              var11 = false;
                           } finally {
                              if (var11) {
                                 var8 = 745576702;
                                 var8 = dH.q(var8, -1371558881);
                                 switch (var8) {
                                    case 1492464532:
                                       return;
                                    case 1492464533:
                                    default:
                                       continue;
                                 }
                              }
                           }

                           var8 = 323750200;
                           var8 = dH.j(var8, 1885617778);

                           while (true) {
                              switch (var8) {
                                 case -1411898276:
                                    if (this.b == var5) {
                                       var8 = ((-258061276) - -1483232987) * 1873296935
                                          + -1962083198
                                          + (-587820797);
                                    } else {
                                       var8 = -947862797;
                                       var8 = dH.o(var8, -1828737732);
                                    }
                                    break;
                                 case -1411898275:
                                    throw var7;
                                 case -1411898274:
                                    this.q();
                                    var8 = -947862797;
                                    var8 = dH.p(var8, 1750528636);
                                    break;
                                 case -1411898273:
                                    if (this.e == var4) {
                                       var8 = 193841522;
                                       var8 = dH.n(var8, 2083664866);
                                    } else {
                                       var8 = 1787352442;
                                       var8 = dH.m(var8, 514594111);
                                    }
                                    break;
                                 case -1411898272:
                                    this.h = null;
                                    var8 = ((1787352442) + 8047526) * (-187539943)
                                       + (924035137);
                                    break;
                                 case -1411898271:
                                    if (this.e == var4) {
                                       var8 = (706887880)
                                             / (7)
                                             * 1954171823
                                             * (-332483579)
                                          - 1846445144;
                                    } else {
                                       var8 = Math.max(
                                                Math.max((499406639) - 672876578, 1107055616),
                                                -167138980
                                             )
                                             * (776953159)
                                          ^ 1218930780;
                                    }
                                    break;
                                 case -1411898270:
                                    this.e = null;
                                    var8 = Math.max(
                                             Math.max(499406639 - (672876578), 1107055616),
                                             -167138980
                                          )
                                          * 776953159
                                       ^ 1218930780;
                                    break;
                                 case -1411898269:
                                    ue.a();
                                    jE.i(-4, -1);
                                 case -1411898268:
                                 default:
                                    if (this.h == var3) {
                                       var8 = -653786240;
                                       var8 = dH.l(var8, -64840266);
                                    } else {
                                       var8 = 1787352442;
                                       var8 = dH.k(var8, -1009511258);
                                    }
                              }
                           }
                        }
                     case 1492464532:
                        return;
                  }
               }

               var8 = -1322350504;
               var8 = dH.f(var8, -948950589);
               break;
            case -90710946:
               if (this.e == var4) {
                  var8 = Math.max(Math.max(-516642652, 539248830), 453620229)
                        / (5)
                     - (-1614016522)
                     - 1812577233;
               } else {
                  var8 = -889511153;
                  var8 = dH.i(var8, 758229993);
               }
               break;
            case -90710945:
               this.e = null;
               var8 = Math.max(-889511153, 559720441) ^ -607421542;
               break;
            case -90710944:
               throw null;
            case -90710943:
               this.h = null;
               var8 = 1444806421 / (10) + -235191588;
               break;
            case -90710942:
               if (this.e == var4) {
                  var8 = -1475824721;
                  var8 = dH.h(var8, 233814782);
               } else {
                  var8 = (1444806421) / 10 + (-235191588);
               }
               break;
            case -90710941:
               if (this.b == var5) {
                  var8 = (145760485)
                     - 62182320
                     + 1537222111
                     - 424708433
                     + -1286802791;
               } else {
                  var8 = 1581139010 / (7) + 35021028
                     ^ -182771530;
               }
               break;
            case -90710940:
               if (this.h == var3) {
                  var8 = (-1063243238)
                     - (-1128338936)
                     - (-1318492324)
                     + 959802661
                     - (-1860865671);
               } else {
                  var8 = 1444806421;
                  var8 = dH.g(var8, 2034250389);
               }
         }
      }
   }

   public int o() {
      int var1 = this.f;
      this.f = -1;
      return var1;
   }

   private boolean p() {
      int var1 = 1458089563;
      var1 = dH.bG(var1, 1911245224);

      while (true) {
         switch (var1) {
            case -1740330727:
            default:
               if (a != null) {
                  var1 = 1333873868;
                  var1 = dH.bE(var1, 1815151162);
               } else {
                  var1 = -2000637473;
                  var1 = dH.bD(var1, 583502947);
               }
               break;
            case -1740330726:
               throw null;
            case -1740330725:
               a = this;
               this.b = this.b + (Long.parseUnsignedLong("7atai36hhrq7m", 32) ^ 8463761344777021687L);
               return (boolean)(1);
            case -1740330724:
               if (a != this) {
                  var1 = (665707995 * 1146675983 - (258404109) + (-39176441))
                        * -126599551
                     - (-1713450702);
               } else {
                  var1 = -2000637473;
                  var1 = dH.bF(var1, -1071400468);
               }
               break;
            case -1740330723:
               return (boolean)(0);
         }
      }
   }

   private void q() {
      int var1 = ((579457622 - (-500592826)) / 4 - 1408707920)
            * (1573533749)
         + (1436586306);

      while (true) {
         switch (var1) {
            case 398002246:
            default:
               if (a == this) {
                  var1 = (-163466318) - (1739504749) + 305700276
                     ^ -1217225538;
               } else {
                  var1 = (-975526680) * (67975627) - (-1167613399) - (-1061174905);
               }
               break;
            case 398002247:
               a = null;
               var1 = -975526680;
               var1 = dH.u(var1, 1621289339);
               break;
            case 398002248:
               return;
            case 398002249:
               throw null;
         }
      }
   }

   private void r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:576)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:84)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 0000: ldc_w 1943997304
      // 0003: i2l
      // 0004: ldc_w 875547191
      // 0007: i2l
      // 0008: lxor
      // 0009: l2i
      // 000a: istore 15
      // 000c: iload 15
      // 000e: ldc2_w 1613399394
      // 0011: l2i
      // 0012: ldc_w 1122537096
      // 0015: ixor
      // 0016: invokestatic com/nnpg/aliceclient/access/b/dH.bu (II)I
      // 0019: istore 15
      // 001b: goto 02fb
      // 001e: aload 0
      // 001f: getfield com/nnpg/aliceclient/access/b/ba.e Lcom/nnpg/aliceclient/access/b/mp;
      // 0022: astore 1
      // 0023: aload 1
      // 0024: ifnull 0666
      // 0027: goto 0684
      // 002a: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.emergencyOffhandCorrectionPending ()Z
      // 002d: ifne 06a9
      // 0030: goto 06e9
      // 0033: aload 0
      // 0034: invokevirtual com/nnpg/aliceclient/access/b/ba.s ()Z
      // 0037: ifne 0705
      // 003a: goto 072a
      // 003d: aload 0
      // 003e: invokevirtual com/nnpg/aliceclient/access/b/ba.m ()V
      // 0041: return
      // 0042: aload 1
      // 0043: getfield com/nnpg/aliceclient/access/b/mp.c Z
      // 0046: ifeq 0741
      // 0049: goto 0758
      // 004c: aload 0
      // 004d: aload 1
      // 004e: getfield com/nnpg/aliceclient/access/b/mp.a Lnet/minecraft/item/Item;
      // 0051: aload 1
      // 0052: getfield com/nnpg/aliceclient/access/b/mp.b I
      // 0055: aload 1
      // 0056: getfield com/nnpg/aliceclient/access/b/mp.e I
      // 0059: invokevirtual com/nnpg/aliceclient/access/b/ba.u (Lnet/minecraft/item/Item;II)I
      // 005c: goto 0798
      // 005f: aload 0
      // 0060: aload 1
      // 0061: getfield com/nnpg/aliceclient/access/b/mp.a Lnet/minecraft/item/Item;
      // 0064: invokevirtual com/nnpg/aliceclient/access/b/ba.t (Lnet/minecraft/item/Item;)I
      // 0067: goto 07c2
      // 006a: istore 2
      // 006b: iload 2
      // 006c: iflt 07ea
      // 006f: goto 080a
      // 0072: aload 0
      // 0073: invokevirtual com/nnpg/aliceclient/access/b/ba.m ()V
      // 0076: aload 0
      // 0077: iload 2
      // 0078: putfield com/nnpg/aliceclient/access/b/ba.f I
      // 007b: return
      // 007c: aload 0
      // 007d: aload 1
      // 007e: getfield com/nnpg/aliceclient/access/b/mp.a Lnet/minecraft/item/Item;
      // 0081: aload 1
      // 0082: getfield com/nnpg/aliceclient/access/b/mp.b I
      // 0085: aload 1
      // 0086: getfield com/nnpg/aliceclient/access/b/mp.e I
      // 0089: invokevirtual com/nnpg/aliceclient/access/b/ba.v (Lnet/minecraft/item/Item;II)I
      // 008c: istore 3
      // 008d: iload 3
      // 008e: invokestatic com/nnpg/aliceclient/utils/SlotUtils.indexToId (I)I
      // 0091: istore 4
      // 0093: iload 3
      // 0094: ldc2_w -1343584446
      // 0097: l2i
      // 0098: ldc_w -1343584437
      // 009b: ixor
      // 009c: if_icmplt 0826
      // 009f: goto 0844
      // 00a2: iload 3
      // 00a3: ldc_w -435286928
      // 00a6: i2l
      // 00a7: ldc_w -435286956
      // 00aa: i2l
      // 00ab: lxor
      // 00ac: l2i
      // 00ad: if_icmpge 0864
      // 00b0: goto 0884
      // 00b3: iload 4
      // 00b5: iflt 08bb
      // 00b8: goto 08d9
      // 00bb: iload 4
      // 00bd: aload 0
      // 00be: getfield com/nnpg/aliceclient/access/b/ba.c Lnet/minecraft/client/MinecraftClient;
      // 00c1: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 00c4: getfield net/minecraft/client/network/ClientPlayerEntity.playerScreenHandler Lnet/minecraft/screen/PlayerScreenHandler;
      // 00c7: getfield net/minecraft/screen/PlayerScreenHandler.slots Lnet/minecraft/util/collection/DefaultedList;
      // 00ca: invokevirtual net/minecraft/util/collection/DefaultedList.size ()I
      // 00cd: if_icmpge 08fc
      // 00d0: goto 091a
      // 00d3: aload 0
      // 00d4: getfield com/nnpg/aliceclient/access/b/ba.c Lnet/minecraft/client/MinecraftClient;
      // 00d7: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 00da: getfield net/minecraft/client/network/ClientPlayerEntity.playerScreenHandler Lnet/minecraft/screen/PlayerScreenHandler;
      // 00dd: iload 4
      // 00df: invokevirtual net/minecraft/screen/PlayerScreenHandler.getSlot (I)Lnet/minecraft/screen/slot/Slot;
      // 00e2: invokevirtual net/minecraft/screen/slot/Slot.getStack ()Lnet/minecraft/item/ItemStack;
      // 00e5: aload 1
      // 00e6: getfield com/nnpg/aliceclient/access/b/mp.a Lnet/minecraft/item/Item;
      // 00e9: invokevirtual net/minecraft/item/ItemStack.isOf (Lnet/minecraft/item/Item;)Z
      // 00ec: ifne 0951
      // 00ef: goto 098f
      // 00f2: aload 0
      // 00f3: invokevirtual com/nnpg/aliceclient/access/b/ba.m ()V
      // 00f6: return
      // 00f7: nop
      // 00f8: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 00fb: bipush 34
      // 00fd: aaload
      // 00fe: bipush 32
      // 0100: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0103: ldc2_w 894190673301190345
      // 0106: lxor
      // 0107: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 010a: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 010d: bipush 38
      // 010f: aaload
      // 0110: bipush 32
      // 0112: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0115: ldc2_w -8342345130647750592
      // 0118: lxor
      // 0119: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 011c: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 011f: bipush 33
      // 0121: aaload
      // 0122: bipush 32
      // 0124: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0127: ldc2_w -7685159377060691498
      // 012a: lxor
      // 012b: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 012e: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 0131: bipush 41
      // 0133: aaload
      // 0134: bipush 32
      // 0136: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0139: ldc2_w -3625199314880570007
      // 013c: lxor
      // 013d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0140: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 0143: bipush 30
      // 0145: aaload
      // 0146: bipush 32
      // 0148: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 014b: ldc2_w 5386964495399956319
      // 014e: lxor
      // 014f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0152: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 0155: bipush 35
      // 0157: aaload
      // 0158: bipush 32
      // 015a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 015d: ldc2_w -7958777395036456785
      // 0160: lxor
      // 0161: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0164: invokestatic com/nnpg/aliceclient/access/b/ap.g (DDDDDD)[I
      // 0167: pop
      // 0168: aload 1
      // 0169: getfield com/nnpg/aliceclient/access/b/mp.b I
      // 016c: istore 5
      // 016e: aload 1
      // 016f: getfield com/nnpg/aliceclient/access/b/mp.d Z
      // 0172: ifne 09b5
      // 0175: goto 09d5
      // 0178: aload 0
      // 0179: getfield com/nnpg/aliceclient/access/b/ba.c Lnet/minecraft/client/MinecraftClient;
      // 017c: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 017f: invokestatic com/nnpg/aliceclient/access/b/w.a (Lnet/minecraft/client/network/ClientPlayerEntity;)Z
      // 0182: ifeq 09f1
      // 0185: goto 0a0f
      // 0188: ldc2_w 195306732
      // 018b: l2i
      // 018c: ldc_w 195306733
      // 018f: ixor
      // 0190: goto 0a2d
      // 0193: ldc2_w -903480686
      // 0196: l2i
      // 0197: ldc_w -903480686
      // 019a: ixor
      // 019b: goto 0a46
      // 019e: istore 6
      // 01a0: iload 6
      // 01a2: ifeq 0a62
      // 01a5: goto 0a82
      // 01a8: aload 0
      // 01a9: getfield com/nnpg/aliceclient/access/b/ba.d Ljava/lang/Object;
      // 01ac: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.claimLegacyInventoryEpoch (Ljava/lang/Object;)Z
      // 01af: goto 0aa7
      // 01b2: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.claimCleanExternalInventoryEpoch ()Z
      // 01b5: ifne 0ac5
      // 01b8: goto 0ae5
      // 01bb: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.claimRotationFreeInventoryEpoch ()Z
      // 01be: ifeq 0b22
      // 01c1: goto 0b5b
      // 01c4: ldc_w -341290300
      // 01c7: i2l
      // 01c8: ldc_w -341290299
      // 01cb: i2l
      // 01cc: lxor
      // 01cd: l2i
      // 01ce: goto 0b87
      // 01d1: ldc_w -919296572
      // 01d4: i2l
      // 01d5: ldc_w -919296572
      // 01d8: i2l
      // 01d9: lxor
      // 01da: l2i
      // 01db: goto 0ba7
      // 01de: istore 7
      // 01e0: iload 7
      // 01e2: ifne 0bc7
      // 01e5: goto 0bf5
      // 01e8: return
      // 01e9: aload 0
      // 01ea: getfield com/nnpg/aliceclient/access/b/ba.c Lnet/minecraft/client/MinecraftClient;
      // 01ed: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 01f0: getfield net/minecraft/client/network/ClientPlayerEntity.playerScreenHandler Lnet/minecraft/screen/PlayerScreenHandler;
      // 01f3: astore 8
      // 01f5: aload 8
      // 01f7: invokevirtual net/minecraft/screen/PlayerScreenHandler.getRevision ()I
      // 01fa: istore 9
      // 01fc: new java/util/ArrayList
      // 01ff: dup
      // 0200: aload 8
      // 0202: getfield net/minecraft/screen/PlayerScreenHandler.slots Lnet/minecraft/util/collection/DefaultedList;
      // 0205: invokevirtual net/minecraft/util/collection/DefaultedList.size ()I
      // 0208: invokespecial java/util/ArrayList.<init> (I)V
      // 020b: astore 10
      // 020d: aload 8
      // 020f: getfield net/minecraft/screen/PlayerScreenHandler.slots Lnet/minecraft/util/collection/DefaultedList;
      // 0212: invokevirtual net/minecraft/util/collection/DefaultedList.iterator ()Ljava/util/Iterator;
      // 0215: astore 11
      // 0217: goto 0c11
      // 021a: aload 11
      // 021c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0221: ifeq 0c4f
      // 0224: goto 0c8c
      // 0227: aload 11
      // 0229: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 022e: checkcast net/minecraft/screen/slot/Slot
      // 0231: astore 12
      // 0233: aload 10
      // 0235: aload 12
      // 0237: invokevirtual net/minecraft/screen/slot/Slot.getStack ()Lnet/minecraft/item/ItemStack;
      // 023a: invokevirtual net/minecraft/item/ItemStack.copy ()Lnet/minecraft/item/ItemStack;
      // 023d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0242: pop
      // 0243: goto 0cac
      // 0246: aload 8
      // 0248: invokevirtual net/minecraft/screen/PlayerScreenHandler.getCursorStack ()Lnet/minecraft/item/ItemStack;
      // 024b: invokevirtual net/minecraft/item/ItemStack.copy ()Lnet/minecraft/item/ItemStack;
      // 024e: astore 11
      // 0250: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.sentClickSlotCount ()I
      // 0253: istore 12
      // 0255: ldc_w -1838101632
      // 0258: i2l
      // 0259: ldc_w -1838101632
      // 025c: i2l
      // 025d: lxor
      // 025e: l2i
      // 025f: istore 13
      // 0261: goto 0ce7
      // 0264: aload 0
      // 0265: getfield com/nnpg/aliceclient/access/b/ba.c Lnet/minecraft/client/MinecraftClient;
      // 0268: getfield net/minecraft/client/MinecraftClient.interactionManager Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 026b: aload 8
      // 026d: getfield net/minecraft/screen/PlayerScreenHandler.syncId I
      // 0270: iload 4
      // 0272: iload 5
      // 0274: getstatic net/minecraft/screen/slot/SlotActionType.SWAP Lnet/minecraft/screen/slot/SlotActionType;
      // 0277: aload 0
      // 0278: getfield com/nnpg/aliceclient/access/b/ba.c Lnet/minecraft/client/MinecraftClient;
      // 027b: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 027e: invokevirtual net/minecraft/client/network/ClientPlayerInteractionManager.clickSlot (IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V
      // 0281: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.sentClickSlotCount ()I
      // 0284: iload 12
      // 0286: if_icmple 0d05
      // 0289: goto 0d1c
      // 028c: ldc2_w 1520627472
      // 028f: l2i
      // 0290: ldc_w 1520627473
      // 0293: ixor
      // 0294: goto 0d4f
      // 0297: bipush 0
      // 0298: goto 0d83
      // 029b: istore 13
      // 029d: iload 13
      // 029f: ifne 0dc7
      // 02a2: goto 0de5
      // 02a5: aload 8
      // 02a7: iload 9
      // 02a9: aload 10
      // 02ab: aload 11
      // 02ad: invokevirtual net/minecraft/screen/PlayerScreenHandler.updateSlotStacks (ILjava/util/List;Lnet/minecraft/item/ItemStack;)V
      // 02b0: goto 0e03
      // 02b3: iload 6
      // 02b5: ifne 0e3a
      // 02b8: goto 0e73
      // 02bb: iload 13
      // 02bd: ifne 0e93
      // 02c0: goto 0ec1
      // 02c3: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.releaseCleanExternalInventoryEpoch ()V
      // 02c6: goto 0eda
      // 02c9: astore 14
      // 02cb: goto 0f06
      // 02ce: iload 6
      // 02d0: ifne 0f3a
      // 02d3: goto 0f5d
      // 02d6: iload 13
      // 02d8: ifne 0f7d
      // 02db: goto 0fc1
      // 02de: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.releaseCleanExternalInventoryEpoch ()V
      // 02e1: goto 0fe4
      // 02e4: aload 14
      // 02e6: athrow
      // 02e7: iload 13
      // 02e9: ifne 1000
      // 02ec: goto 1021
      // 02ef: return
      // 02f0: aload 0
      // 02f1: invokevirtual com/nnpg/aliceclient/access/b/ba.m ()V
      // 02f4: aload 0
      // 02f5: iload 5
      // 02f7: putfield com/nnpg/aliceclient/access/b/ba.f I
      // 02fa: return
      // 02fb: iload 15
      // 02fd: tableswitch -735 -1481677653 -1481677652 487 -735
      // 0314: iload 15
      // 0316: tableswitch -748 -808295825 -808295819 465 -714 -748 -739 -729 -695 -724
      // 0340: iload 15
      // 0342: tableswitch -728 1844298727 1844298728 -728 520
      // 0358: iload 15
      // 035a: tableswitch -744 904470370 904470372 -734 -744 500
      // 0374: iload 15
      // 0376: tableswitch -724 -1266260516 -1266260510 -644 -526 -675 -639 -724 -707 -699
      // 03a0: iload 15
      // 03a2: tableswitch -554 1956797928 1956797931 325 -527 -554 -538
      // 03c0: iload 15
      // 03c2: tableswitch -548 1745898304 1745898305 -548 399
      // 03d8: iload 15
      // 03da: tableswitch -562 161210157 161210162 -552 -562 -534 -543 -521 443
      // 0400: iload 15
      // 0402: tableswitch -548 -352636319 -352636318 406 -548
      // 0418: iload 15
      // 041a: tableswitch -562 1459681280 1459681282 -561 -562 384
      // 0434: iload 15
      // 0436: tableswitch -540 -381246454 -381246451 -496 -527 420 -540
      // 0454: iload 15
      // 0456: tableswitch -498 -1468406954 -1468406944 -433 -458 -403 -359 -447 -498 -411 -367 -358 -419 145
      // 0490: iload 15
      // 0492: tableswitch -503 -979644947 -979644946 462 -503
      // 04a8: iload 15
      // 04aa: tableswitch -481 -533025825 -533025824 -481 440
      // 04c0: iload 15
      // 04c2: tableswitch -500 1817320088 1817320092 211 -478 -500 -492 -484
      // 04e4: nop
      // 04e5: aconst_null
      // 04e6: athrow
      // 04e7: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 04ea: bipush 40
      // 04ec: aaload
      // 04ed: bipush 32
      // 04ef: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 04f2: ldc2_w -8927895780151736499
      // 04f5: lxor
      // 04f6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 04f9: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 04fc: bipush 39
      // 04fe: aaload
      // 04ff: bipush 32
      // 0501: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0504: ldc2_w -9093457697346991242
      // 0507: lxor
      // 0508: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 050b: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 050e: bipush 42
      // 0510: aaload
      // 0511: bipush 32
      // 0513: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0516: ldc2_w 6513109690260986777
      // 0519: lxor
      // 051a: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 051d: ldc2_w -1073976459
      // 0520: l2i
      // 0521: ldc_w -2139329675
      // 0524: ixor
      // 0525: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0528: ldc2_w -1777026727
      // 052b: l2i
      // 052c: ldc_w -684410535
      // 052f: ixor
      // 0530: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0533: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 0536: bipush 36
      // 0538: aaload
      // 0539: bipush 32
      // 053b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 053e: ldc2_w -7005533793702812929
      // 0541: lxor
      // 0542: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0545: invokestatic com/nnpg/aliceclient/access/b/ci.v (DDDFFD)[D
      // 0548: pop
      // 0549: return
      // 054a: nop
      // 054b: pop
      // 054c: aconst_null
      // 054d: athrow
      // 054e: nop
      // 054f: aconst_null
      // 0550: athrow
      // 0551: nop
      // 0552: ldc2_w -1646612958
      // 0555: l2i
      // 0556: ldc_w -1646612957
      // 0559: ixor
      // 055a: bipush 1
      // 055b: ldc2_w 1761558893
      // 055e: l2i
      // 055f: ldc_w -1761558891
      // 0562: ixor
      // 0563: invokestatic com/nnpg/aliceclient/access/b/tm.t (III)Z
      // 0566: pop
      // 0567: ldc_w -1772408613
      // 056a: i2l
      // 056b: ldc_w -37235224
      // 056e: i2l
      // 056f: lxor
      // 0570: l2i
      // 0571: ldc2_w -528700209
      // 0574: l2i
      // 0575: ldc_w 584748450
      // 0578: ixor
      // 0579: imul
      // 057a: ldc2_w 1874749112
      // 057d: l2i
      // 057e: ldc_w -1373678834
      // 0581: ixor
      // 0582: invokestatic java/lang/Math.max (II)I
      // 0585: ldc_w 400689436
      // 0588: i2l
      // 0589: ldc_w -714070215
      // 058c: i2l
      // 058d: lxor
      // 058e: l2i
      // 058f: ixor
      // 0590: istore 15
      // 0592: goto 03c0
      // 0595: nop
      // 0596: aconst_null
      // 0597: athrow
      // 0598: pop
      // 0599: return
      // 059a: nop
      // 059b: ldc2_w 777720109
      // 059e: l2i
      // 059f: ldc_w 777720060
      // 05a2: ixor
      // 05a3: invokestatic com/nnpg/aliceclient/access/b/kM.l (I)Ljava/util/Comparator;
      // 05a6: pop
      // 05a7: ldc2_w -1187086315
      // 05aa: l2i
      // 05ab: ldc_w 1040997825
      // 05ae: ixor
      // 05af: ldc_w -162502180
      // 05b2: i2l
      // 05b3: ldc_w -302854726
      // 05b6: i2l
      // 05b7: lxor
      // 05b8: l2i
      // 05b9: isub
      // 05ba: ldc2_w -1989849789
      // 05bd: l2i
      // 05be: ldc_w -810831565
      // 05c1: ixor
      // 05c2: isub
      // 05c3: ldc2_w 1021705200
      // 05c6: l2i
      // 05c7: ldc_w 1374012041
      // 05ca: ixor
      // 05cb: ixor
      // 05cc: ldc2_w -196625466
      // 05cf: l2i
      // 05d0: ldc_w 1750546185
      // 05d3: ixor
      // 05d4: ixor
      // 05d5: istore 15
      // 05d7: goto 0418
      // 05da: nop
      // 05db: ldc_w -1778804462
      // 05de: i2l
      // 05df: ldc_w -1778804461
      // 05e2: i2l
      // 05e3: lxor
      // 05e4: l2i
      // 05e5: ldc2_w 1116401085
      // 05e8: l2i
      // 05e9: ldc_w 1116401084
      // 05ec: ixor
      // 05ed: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 05f0: bipush 31
      // 05f2: aaload
      // 05f3: bipush 32
      // 05f5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 05f8: ldc2_w -5958954817220459966
      // 05fb: lxor
      // 05fc: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 05ff: bipush 32
      // 0601: aaload
      // 0602: bipush 32
      // 0604: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0607: ldc2_w -1883256625567284153
      // 060a: lxor
      // 060b: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 060e: bipush 37
      // 0610: aaload
      // 0611: bipush 32
      // 0613: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0616: ldc2_w 7563778843390662267
      // 0619: lxor
      // 061a: invokestatic com/nnpg/aliceclient/access/b/fI.w (ZZJJJ)I
      // 061d: pop
      // 061e: ldc_w -1234327730
      // 0621: i2l
      // 0622: ldc_w -1877044930
      // 0625: i2l
      // 0626: lxor
      // 0627: l2i
      // 0628: ldc2_w 2091835511
      // 062b: l2i
      // 062c: ldc_w -357028166
      // 062f: ixor
      // 0630: isub
      // 0631: ldc_w 1382549557
      // 0634: i2l
      // 0635: ldc_w 700125431
      // 0638: i2l
      // 0639: lxor
      // 063a: l2i
      // 063b: isub
      // 063c: ldc_w 2060917771
      // 063f: i2l
      // 0640: ldc_w -844406684
      // 0643: i2l
      // 0644: lxor
      // 0645: l2i
      // 0646: iadd
      // 0647: ldc_w -1401268506
      // 064a: i2l
      // 064b: ldc_w 455098470
      // 064e: i2l
      // 064f: lxor
      // 0650: l2i
      // 0651: iadd
      // 0652: ldc2_w 58428442
      // 0655: l2i
      // 0656: ldc_w -813363610
      // 0659: ixor
      // 065a: isub
      // 065b: istore 15
      // 065d: goto 0434
      // 0660: pop
      // 0661: return
      // 0662: nop
      // 0663: pop
      // 0664: aconst_null
      // 0665: athrow
      // 0666: ldc2_w 2060542465
      // 0669: l2i
      // 066a: ldc_w -960024585
      // 066d: ixor
      // 066e: istore 15
      // 0670: iload 15
      // 0672: ldc_w 371328875
      // 0675: i2l
      // 0676: ldc_w -1957586621
      // 0679: i2l
      // 067a: lxor
      // 067b: l2i
      // 067c: invokestatic com/nnpg/aliceclient/access/b/dH.aP (II)I
      // 067f: istore 15
      // 0681: goto 0314
      // 0684: ldc_w 1584881556
      // 0687: i2l
      // 0688: ldc_w -191209044
      // 068b: i2l
      // 068c: lxor
      // 068d: l2i
      // 068e: ldc_w 2065151193
      // 0691: i2l
      // 0692: ldc_w -1685361843
      // 0695: i2l
      // 0696: lxor
      // 0697: l2i
      // 0698: iadd
      // 0699: ldc_w 2112164231
      // 069c: i2l
      // 069d: ldc_w -967660836
      // 06a0: i2l
      // 06a1: lxor
      // 06a2: l2i
      // 06a3: isub
      // 06a4: istore 15
      // 06a6: goto 0314
      // 06a9: ldc2_w -808637692
      // 06ac: l2i
      // 06ad: ldc_w 1943758578
      // 06b0: ixor
      // 06b1: ldc_w -688868214
      // 06b4: i2l
      // 06b5: ldc_w -688868218
      // 06b8: i2l
      // 06b9: lxor
      // 06ba: l2i
      // 06bb: idiv
      // 06bc: ldc_w 1258518075
      // 06bf: i2l
      // 06c0: ldc_w -1570661180
      // 06c3: i2l
      // 06c4: lxor
      // 06c5: l2i
      // 06c6: iadd
      // 06c7: ldc2_w -1687708703
      // 06ca: l2i
      // 06cb: ldc_w -1687708689
      // 06ce: ixor
      // 06cf: idiv
      // 06d0: ldc2_w 1887609878
      // 06d3: l2i
      // 06d4: ldc_w -2032701014
      // 06d7: ixor
      // 06d8: ixor
      // 06d9: ldc_w 135324005
      // 06dc: i2l
      // 06dd: ldc_w 869045289
      // 06e0: i2l
      // 06e1: lxor
      // 06e2: l2i
      // 06e3: isub
      // 06e4: istore 15
      // 06e6: goto 0314
      // 06e9: ldc2_w 2045078377
      // 06ec: l2i
      // 06ed: ldc_w -547787690
      // 06f0: ixor
      // 06f1: istore 15
      // 06f3: iload 15
      // 06f5: ldc2_w 1793257802
      // 06f8: l2i
      // 06f9: ldc_w 717656780
      // 06fc: ixor
      // 06fd: invokestatic com/nnpg/aliceclient/access/b/dH.aQ (II)I
      // 0700: istore 15
      // 0702: goto 0314
      // 0705: ldc2_w 1652693632
      // 0708: l2i
      // 0709: ldc_w -1039239118
      // 070c: ixor
      // 070d: ldc2_w -83667278
      // 0710: l2i
      // 0711: ldc_w 1054355419
      // 0714: ixor
      // 0715: imul
      // 0716: ldc_w 16486949
      // 0719: i2l
      // 071a: ldc_w 16486951
      // 071d: i2l
      // 071e: lxor
      // 071f: l2i
      // 0720: idiv
      // 0721: ldc_w 26356980
      // 0724: ixor
      // 0725: istore 15
      // 0727: goto 0314
      // 072a: ldc_w -1139388938
      // 072d: istore 15
      // 072f: iload 15
      // 0731: ldc2_w 765105957
      // 0734: l2i
      // 0735: ldc_w -1506094994
      // 0738: ixor
      // 0739: invokestatic com/nnpg/aliceclient/access/b/dH.aR (II)I
      // 073c: istore 15
      // 073e: goto 0314
      // 0741: ldc2_w 2083762867
      // 0744: l2i
      // 0745: ldc_w 2144484763
      // 0748: ixor
      // 0749: istore 15
      // 074b: iload 15
      // 074d: ldc_w -192724694
      // 0750: invokestatic com/nnpg/aliceclient/access/b/dH.aS (II)I
      // 0753: istore 15
      // 0755: goto 0314
      // 0758: ldc_w 454176872
      // 075b: i2l
      // 075c: ldc_w 98272654
      // 075f: i2l
      // 0760: lxor
      // 0761: l2i
      // 0762: ldc_w 1768173795
      // 0765: i2l
      // 0766: ldc_w -20370756
      // 0769: i2l
      // 076a: lxor
      // 076b: l2i
      // 076c: isub
      // 076d: ldc2_w -173756143
      // 0770: l2i
      // 0771: ldc_w -796591484
      // 0774: ixor
      // 0775: invokestatic java/lang/Math.max (II)I
      // 0778: ldc2_w 564083104
      // 077b: l2i
      // 077c: ldc_w 1940377191
      // 077f: ixor
      // 0780: iadd
      // 0781: ldc2_w 402857015
      // 0784: l2i
      // 0785: ldc_w -1318912326
      // 0788: ixor
      // 0789: imul
      // 078a: ldc2_w 630377118
      // 078d: l2i
      // 078e: ldc_w 566745690
      // 0791: ixor
      // 0792: iadd
      // 0793: istore 15
      // 0795: goto 0314
      // 0798: ldc2_w -870582753
      // 079b: l2i
      // 079c: ldc_w 606122453
      // 079f: ixor
      // 07a0: ldc_w -1431677199
      // 07a3: i2l
      // 07a4: ldc_w 217301438
      // 07a7: i2l
      // 07a8: lxor
      // 07a9: l2i
      // 07aa: imul
      // 07ab: ldc2_w -281035503
      // 07ae: l2i
      // 07af: ldc_w -281035498
      // 07b2: ixor
      // 07b3: idiv
      // 07b4: ldc2_w -61635119
      // 07b7: l2i
      // 07b8: ldc_w 1641449438
      // 07bb: ixor
      // 07bc: ixor
      // 07bd: istore 15
      // 07bf: goto 0340
      // 07c2: ldc2_w -1597634496
      // 07c5: l2i
      // 07c6: ldc_w 1224560522
      // 07c9: ixor
      // 07ca: ldc2_w -374780675
      // 07cd: l2i
      // 07ce: ldc_w 1341184946
      // 07d1: ixor
      // 07d2: imul
      // 07d3: ldc2_w -405870448
      // 07d6: l2i
      // 07d7: ldc_w -405870441
      // 07da: ixor
      // 07db: idiv
      // 07dc: ldc2_w 41743321
      // 07df: l2i
      // 07e0: ldc_w -1611009578
      // 07e3: ixor
      // 07e4: ixor
      // 07e5: istore 15
      // 07e7: goto 0340
      // 07ea: ldc_w -775877820
      // 07ed: i2l
      // 07ee: ldc_w 199386251
      // 07f1: i2l
      // 07f2: lxor
      // 07f3: l2i
      // 07f4: istore 15
      // 07f6: iload 15
      // 07f8: ldc_w -1011732014
      // 07fb: i2l
      // 07fc: ldc_w -746695494
      // 07ff: i2l
      // 0800: lxor
      // 0801: l2i
      // 0802: invokestatic com/nnpg/aliceclient/access/b/dH.aT (II)I
      // 0805: istore 15
      // 0807: goto 0358
      // 080a: ldc2_w 1381528264
      // 080d: l2i
      // 080e: ldc_w -159876037
      // 0811: ixor
      // 0812: istore 15
      // 0814: iload 15
      // 0816: ldc2_w 190605147
      // 0819: l2i
      // 081a: ldc_w 944210719
      // 081d: ixor
      // 081e: invokestatic com/nnpg/aliceclient/access/b/dH.aU (II)I
      // 0821: istore 15
      // 0823: goto 0358
      // 0826: ldc_w -55138630
      // 0829: i2l
      // 082a: ldc_w 604585944
      // 082d: i2l
      // 082e: lxor
      // 082f: l2i
      // 0830: istore 15
      // 0832: iload 15
      // 0834: ldc2_w 359779388
      // 0837: l2i
      // 0838: ldc_w 2116861562
      // 083b: ixor
      // 083c: invokestatic com/nnpg/aliceclient/access/b/dH.aV (II)I
      // 083f: istore 15
      // 0841: goto 0374
      // 0844: ldc_w -997702086
      // 0847: i2l
      // 0848: ldc_w -1005814376
      // 084b: i2l
      // 084c: lxor
      // 084d: l2i
      // 084e: istore 15
      // 0850: iload 15
      // 0852: ldc_w -1731092032
      // 0855: i2l
      // 0856: ldc_w -1425346616
      // 0859: i2l
      // 085a: lxor
      // 085b: l2i
      // 085c: invokestatic com/nnpg/aliceclient/access/b/dH.aW (II)I
      // 085f: istore 15
      // 0861: goto 0374
      // 0864: ldc_w 1430582808
      // 0867: i2l
      // 0868: ldc_w -1912901766
      // 086b: i2l
      // 086c: lxor
      // 086d: l2i
      // 086e: istore 15
      // 0870: iload 15
      // 0872: ldc_w 110737576
      // 0875: i2l
      // 0876: ldc_w -1857919936
      // 0879: i2l
      // 087a: lxor
      // 087b: l2i
      // 087c: invokestatic com/nnpg/aliceclient/access/b/dH.aX (II)I
      // 087f: istore 15
      // 0881: goto 0374
      // 0884: ldc2_w -1237011769
      // 0887: l2i
      // 0888: ldc_w -649449463
      // 088b: ixor
      // 088c: ldc_w 71535420
      // 088f: i2l
      // 0890: ldc_w 71535404
      // 0893: i2l
      // 0894: lxor
      // 0895: l2i
      // 0896: idiv
      // 0897: ldc_w 1903593769
      // 089a: i2l
      // 089b: ldc_w 988889279
      // 089e: i2l
      // 089f: lxor
      // 08a0: l2i
      // 08a1: ixor
      // 08a2: ldc2_w -838325431
      // 08a5: l2i
      // 08a6: ldc_w -1277052696
      // 08a9: ixor
      // 08aa: isub
      // 08ab: ldc_w -1116730935
      // 08ae: i2l
      // 08af: ldc_w -964959695
      // 08b2: i2l
      // 08b3: lxor
      // 08b4: l2i
      // 08b5: ixor
      // 08b6: istore 15
      // 08b8: goto 0374
      // 08bb: ldc_w -150540331
      // 08be: i2l
      // 08bf: ldc_w 800683703
      // 08c2: i2l
      // 08c3: lxor
      // 08c4: l2i
      // 08c5: istore 15
      // 08c7: iload 15
      // 08c9: ldc2_w 2025984372
      // 08cc: l2i
      // 08cd: ldc_w -1903490973
      // 08d0: ixor
      // 08d1: invokestatic com/nnpg/aliceclient/access/b/dH.aY (II)I
      // 08d4: istore 15
      // 08d6: goto 0374
      // 08d9: ldc_w -1758410111
      // 08dc: i2l
      // 08dd: ldc_w -121275975
      // 08e0: i2l
      // 08e1: lxor
      // 08e2: l2i
      // 08e3: ldc2_w 1592757390
      // 08e6: l2i
      // 08e7: ldc_w 1592757381
      // 08ea: ixor
      // 08eb: idiv
      // 08ec: ldc_w -175261017
      // 08ef: i2l
      // 08f0: ldc_w -1607824212
      // 08f3: i2l
      // 08f4: lxor
      // 08f5: l2i
      // 08f6: isub
      // 08f7: istore 15
      // 08f9: goto 0374
      // 08fc: ldc2_w -569265276
      // 08ff: l2i
      // 0900: ldc_w 112077542
      // 0903: ixor
      // 0904: istore 15
      // 0906: iload 15
      // 0908: ldc_w 1331819949
      // 090b: i2l
      // 090c: ldc_w 1753231557
      // 090f: i2l
      // 0910: lxor
      // 0911: l2i
      // 0912: invokestatic com/nnpg/aliceclient/access/b/dH.aZ (II)I
      // 0915: istore 15
      // 0917: goto 0374
      // 091a: ldc_w -574220979
      // 091d: i2l
      // 091e: ldc_w -453289267
      // 0921: i2l
      // 0922: lxor
      // 0923: l2i
      // 0924: ldc_w 709485873
      // 0927: i2l
      // 0928: ldc_w -936785405
      // 092b: i2l
      // 092c: lxor
      // 092d: l2i
      // 092e: isub
      // 092f: ldc2_w 940380033
      // 0932: l2i
      // 0933: ldc_w 940380045
      // 0936: ixor
      // 0937: idiv
      // 0938: ldc_w 748169876
      // 093b: i2l
      // 093c: ldc_w -179212876
      // 093f: i2l
      // 0940: lxor
      // 0941: l2i
      // 0942: ixor
      // 0943: ldc2_w 1368251166
      // 0946: l2i
      // 0947: ldc_w 1006625254
      // 094a: ixor
      // 094b: ixor
      // 094c: istore 15
      // 094e: goto 0374
      // 0951: ldc_w -5453983
      // 0954: i2l
      // 0955: ldc_w 1093587510
      // 0958: i2l
      // 0959: lxor
      // 095a: l2i
      // 095b: ldc2_w 1607250530
      // 095e: l2i
      // 095f: ldc_w -1768471533
      // 0962: ixor
      // 0963: ixor
      // 0964: ldc_w -2035013334
      // 0967: i2l
      // 0968: ldc_w -258667664
      // 096b: i2l
      // 096c: lxor
      // 096d: l2i
      // 096e: ixor
      // 096f: ldc2_w -1775641746
      // 0972: l2i
      // 0973: ldc_w 684586882
      // 0976: ixor
      // 0977: ixor
      // 0978: ldc2_w -991833184
      // 097b: l2i
      // 097c: ldc_w 845073438
      // 097f: ixor
      // 0980: ixor
      // 0981: ldc2_w 751879619
      // 0984: l2i
      // 0985: ldc_w 1177728620
      // 0988: ixor
      // 0989: iadd
      // 098a: istore 15
      // 098c: goto 0374
      // 098f: ldc2_w -416090875
      // 0992: l2i
      // 0993: ldc_w 1066232935
      // 0996: ixor
      // 0997: bipush 6
      // 0999: idiv
      // 099a: ldc_w -215100412
      // 099d: i2l
      // 099e: ldc_w -215100408
      // 09a1: i2l
      // 09a2: lxor
      // 09a3: l2i
      // 09a4: idiv
      // 09a5: ldc_w -267411948
      // 09a8: i2l
      // 09a9: ldc_w -1141011565
      // 09ac: i2l
      // 09ad: lxor
      // 09ae: l2i
      // 09af: ixor
      // 09b0: istore 15
      // 09b2: goto 0374
      // 09b5: ldc_w 60082220
      // 09b8: i2l
      // 09b9: ldc_w 781920345
      // 09bc: i2l
      // 09bd: lxor
      // 09be: l2i
      // 09bf: istore 15
      // 09c1: iload 15
      // 09c3: ldc_w -1061155827
      // 09c6: i2l
      // 09c7: ldc_w -1863030241
      // 09ca: i2l
      // 09cb: lxor
      // 09cc: l2i
      // 09cd: invokestatic com/nnpg/aliceclient/access/b/dH.ba (II)I
      // 09d0: istore 15
      // 09d2: goto 03a0
      // 09d5: ldc2_w -1423135365
      // 09d8: l2i
      // 09d9: ldc_w -1397048526
      // 09dc: ixor
      // 09dd: istore 15
      // 09df: iload 15
      // 09e1: ldc2_w -1481222885
      // 09e4: l2i
      // 09e5: ldc_w 497409960
      // 09e8: ixor
      // 09e9: invokestatic com/nnpg/aliceclient/access/b/dH.bb (II)I
      // 09ec: istore 15
      // 09ee: goto 03a0
      // 09f1: ldc2_w 112314572
      // 09f4: l2i
      // 09f5: ldc_w 733882553
      // 09f8: ixor
      // 09f9: istore 15
      // 09fb: iload 15
      // 09fd: ldc_w 1673630250
      // 0a00: i2l
      // 0a01: ldc_w -1619539333
      // 0a04: i2l
      // 0a05: lxor
      // 0a06: l2i
      // 0a07: invokestatic com/nnpg/aliceclient/access/b/dH.bc (II)I
      // 0a0a: istore 15
      // 0a0c: goto 03a0
      // 0a0f: ldc2_w 1826987232
      // 0a12: l2i
      // 0a13: ldc_w 665737807
      // 0a16: ixor
      // 0a17: istore 15
      // 0a19: iload 15
      // 0a1b: ldc_w 361125577
      // 0a1e: i2l
      // 0a1f: ldc_w -505781090
      // 0a22: i2l
      // 0a23: lxor
      // 0a24: l2i
      // 0a25: invokestatic com/nnpg/aliceclient/access/b/dH.bd (II)I
      // 0a28: istore 15
      // 0a2a: goto 03a0
      // 0a2d: ldc_w 990122601
      // 0a30: istore 15
      // 0a32: iload 15
      // 0a34: ldc_w 1701539745
      // 0a37: i2l
      // 0a38: ldc_w -902945091
      // 0a3b: i2l
      // 0a3c: lxor
      // 0a3d: l2i
      // 0a3e: invokestatic com/nnpg/aliceclient/access/b/dH.be (II)I
      // 0a41: istore 15
      // 0a43: goto 03c0
      // 0a46: ldc2_w -1939699307
      // 0a49: l2i
      // 0a4a: ldc_w -1218012164
      // 0a4d: ixor
      // 0a4e: istore 15
      // 0a50: iload 15
      // 0a52: ldc2_w 1880515751
      // 0a55: l2i
      // 0a56: ldc_w 950272650
      // 0a59: ixor
      // 0a5a: invokestatic com/nnpg/aliceclient/access/b/dH.bf (II)I
      // 0a5d: istore 15
      // 0a5f: goto 03c0
      // 0a62: ldc_w -285055077
      // 0a65: i2l
      // 0a66: ldc_w 862208834
      // 0a69: i2l
      // 0a6a: lxor
      // 0a6b: l2i
      // 0a6c: istore 15
      // 0a6e: iload 15
      // 0a70: ldc_w 912918561
      // 0a73: i2l
      // 0a74: ldc_w 1057345979
      // 0a77: i2l
      // 0a78: lxor
      // 0a79: l2i
      // 0a7a: invokestatic com/nnpg/aliceclient/access/b/dH.bg (II)I
      // 0a7d: istore 15
      // 0a7f: goto 03d8
      // 0a82: ldc_w 661305023
      // 0a85: i2l
      // 0a86: ldc_w -697593860
      // 0a89: i2l
      // 0a8a: lxor
      // 0a8b: l2i
      // 0a8c: ldc_w -2145262334
      // 0a8f: i2l
      // 0a90: ldc_w 503224555
      // 0a93: i2l
      // 0a94: lxor
      // 0a95: l2i
      // 0a96: imul
      // 0a97: ldc_w 146675566
      // 0a9a: i2l
      // 0a9b: ldc_w -378674525
      // 0a9e: i2l
      // 0a9f: lxor
      // 0aa0: l2i
      // 0aa1: isub
      // 0aa2: istore 15
      // 0aa4: goto 03d8
      // 0aa7: ldc2_w -308778664
      // 0aaa: l2i
      // 0aab: ldc_w -1171925684
      // 0aae: ixor
      // 0aaf: istore 15
      // 0ab1: iload 15
      // 0ab3: ldc_w 1439137896
      // 0ab6: i2l
      // 0ab7: ldc_w -28310595
      // 0aba: i2l
      // 0abb: lxor
      // 0abc: l2i
      // 0abd: invokestatic com/nnpg/aliceclient/access/b/dH.bh (II)I
      // 0ac0: istore 15
      // 0ac2: goto 0400
      // 0ac5: ldc_w 1804014213
      // 0ac8: i2l
      // 0ac9: ldc_w -1771111695
      // 0acc: i2l
      // 0acd: lxor
      // 0ace: l2i
      // 0acf: istore 15
      // 0ad1: iload 15
      // 0ad3: ldc_w -997376588
      // 0ad6: i2l
      // 0ad7: ldc_w -784759965
      // 0ada: i2l
      // 0adb: lxor
      // 0adc: l2i
      // 0add: invokestatic com/nnpg/aliceclient/access/b/dH.bi (II)I
      // 0ae0: istore 15
      // 0ae2: goto 03d8
      // 0ae5: ldc2_w 1135818604
      // 0ae8: l2i
      // 0ae9: ldc_w -2053530051
      // 0aec: ixor
      // 0aed: ldc_w 24978952
      // 0af0: invokestatic java/lang/Math.max (II)I
      // 0af3: ldc2_w 802493044
      // 0af6: l2i
      // 0af7: ldc_w 802493053
      // 0afa: ixor
      // 0afb: idiv
      // 0afc: ldc_w 1240866623
      // 0aff: i2l
      // 0b00: ldc_w 1912209558
      // 0b03: i2l
      // 0b04: lxor
      // 0b05: l2i
      // 0b06: invokestatic java/lang/Math.max (II)I
      // 0b09: ldc_w 186547232
      // 0b0c: i2l
      // 0b0d: ldc_w -1164321162
      // 0b10: i2l
      // 0b11: lxor
      // 0b12: l2i
      // 0b13: isub
      // 0b14: ldc2_w -811020424
      // 0b17: l2i
      // 0b18: ldc_w 1085762843
      // 0b1b: ixor
      // 0b1c: ixor
      // 0b1d: istore 15
      // 0b1f: goto 03d8
      // 0b22: ldc_w -590609880
      // 0b25: i2l
      // 0b26: ldc_w 1099988346
      // 0b29: i2l
      // 0b2a: lxor
      // 0b2b: l2i
      // 0b2c: ldc2_w 1585030229
      // 0b2f: l2i
      // 0b30: ldc_w -354838521
      // 0b33: ixor
      // 0b34: ixor
      // 0b35: ldc_w 1360739868
      // 0b38: i2l
      // 0b39: ldc_w 79701978
      // 0b3c: i2l
      // 0b3d: lxor
      // 0b3e: l2i
      // 0b3f: invokestatic java/lang/Math.max (II)I
      // 0b42: ldc2_w 1520706353
      // 0b45: l2i
      // 0b46: ldc_w -608237581
      // 0b49: ixor
      // 0b4a: invokestatic java/lang/Math.max (II)I
      // 0b4d: ldc2_w 935856904
      // 0b50: l2i
      // 0b51: ldc_w 1804127743
      // 0b54: ixor
      // 0b55: ixor
      // 0b56: istore 15
      // 0b58: goto 03d8
      // 0b5b: ldc2_w 34541364
      // 0b5e: l2i
      // 0b5f: ldc_w -1644736
      // 0b62: ixor
      // 0b63: ldc_w -1054145585
      // 0b66: i2l
      // 0b67: ldc_w -1054145595
      // 0b6a: i2l
      // 0b6b: lxor
      // 0b6c: l2i
      // 0b6d: idiv
      // 0b6e: ldc2_w 555191574
      // 0b71: l2i
      // 0b72: ldc_w 2056632825
      // 0b75: ixor
      // 0b76: iadd
      // 0b77: ldc_w 283597289
      // 0b7a: i2l
      // 0b7b: ldc_w 1110461160
      // 0b7e: i2l
      // 0b7f: lxor
      // 0b80: l2i
      // 0b81: ixor
      // 0b82: istore 15
      // 0b84: goto 03d8
      // 0b87: ldc_w 1287276705
      // 0b8a: i2l
      // 0b8b: ldc_w 453506229
      // 0b8e: i2l
      // 0b8f: lxor
      // 0b90: l2i
      // 0b91: istore 15
      // 0b93: iload 15
      // 0b95: ldc_w -1191423184
      // 0b98: i2l
      // 0b99: ldc_w 800080038
      // 0b9c: i2l
      // 0b9d: lxor
      // 0b9e: l2i
      // 0b9f: invokestatic com/nnpg/aliceclient/access/b/dH.bj (II)I
      // 0ba2: istore 15
      // 0ba4: goto 0400
      // 0ba7: ldc_w -1130694575
      // 0baa: i2l
      // 0bab: ldc_w -349748155
      // 0bae: i2l
      // 0baf: lxor
      // 0bb0: l2i
      // 0bb1: istore 15
      // 0bb3: iload 15
      // 0bb5: ldc_w -1078281624
      // 0bb8: i2l
      // 0bb9: ldc_w 1016952711
      // 0bbc: i2l
      // 0bbd: lxor
      // 0bbe: l2i
      // 0bbf: invokestatic com/nnpg/aliceclient/access/b/dH.bk (II)I
      // 0bc2: istore 15
      // 0bc4: goto 0400
      // 0bc7: ldc_w 1434897696
      // 0bca: i2l
      // 0bcb: ldc_w 1722440454
      // 0bce: i2l
      // 0bcf: lxor
      // 0bd0: l2i
      // 0bd1: ldc2_w 213552717
      // 0bd4: l2i
      // 0bd5: ldc_w 127977066
      // 0bd8: ixor
      // 0bd9: imul
      // 0bda: ldc_w -2055203534
      // 0bdd: i2l
      // 0bde: ldc_w -1342445943
      // 0be1: i2l
      // 0be2: lxor
      // 0be3: l2i
      // 0be4: iadd
      // 0be5: ldc_w 1519489092
      // 0be8: i2l
      // 0be9: ldc_w 1372396481
      // 0bec: i2l
      // 0bed: lxor
      // 0bee: l2i
      // 0bef: isub
      // 0bf0: istore 15
      // 0bf2: goto 0418
      // 0bf5: ldc_w 405673107
      // 0bf8: ldc2_w 1594136357
      // 0bfb: l2i
      // 0bfc: ldc_w -211705114
      // 0bff: ixor
      // 0c00: imul
      // 0c01: ldc_w 1780093997
      // 0c04: i2l
      // 0c05: ldc_w -364775723
      // 0c08: i2l
      // 0c09: lxor
      // 0c0a: l2i
      // 0c0b: ixor
      // 0c0c: istore 15
      // 0c0e: goto 0418
      // 0c11: ldc2_w 1961932184
      // 0c14: l2i
      // 0c15: ldc_w -1543884653
      // 0c18: ixor
      // 0c19: ldc2_w 1725149292
      // 0c1c: l2i
      // 0c1d: ldc_w 1725149282
      // 0c20: ixor
      // 0c21: idiv
      // 0c22: ldc_w 1924877937
      // 0c25: i2l
      // 0c26: ldc_w -268748857
      // 0c29: i2l
      // 0c2a: lxor
      // 0c2b: l2i
      // 0c2c: ixor
      // 0c2d: ldc2_w -204785486
      // 0c30: l2i
      // 0c31: ldc_w 1227794012
      // 0c34: ixor
      // 0c35: iadd
      // 0c36: ldc_w -763989247
      // 0c39: i2l
      // 0c3a: ldc_w 1554926320
      // 0c3d: i2l
      // 0c3e: lxor
      // 0c3f: l2i
      // 0c40: imul
      // 0c41: ldc2_w 1221132281
      // 0c44: l2i
      // 0c45: ldc_w 62924065
      // 0c48: ixor
      // 0c49: ixor
      // 0c4a: istore 15
      // 0c4c: goto 0434
      // 0c4f: ldc2_w -182625838
      // 0c52: l2i
      // 0c53: ldc_w -1256808552
      // 0c56: ixor
      // 0c57: ldc2_w 800877127
      // 0c5a: l2i
      // 0c5b: ldc_w 2055561805
      // 0c5e: ixor
      // 0c5f: invokestatic java/lang/Math.max (II)I
      // 0c62: ldc2_w 580064343
      // 0c65: l2i
      // 0c66: ldc_w 580064341
      // 0c69: ixor
      // 0c6a: idiv
      // 0c6b: ldc_w 650054571
      // 0c6e: iadd
      // 0c6f: ldc_w 2140004104
      // 0c72: i2l
      // 0c73: ldc_w -437234442
      // 0c76: i2l
      // 0c77: lxor
      // 0c78: l2i
      // 0c79: invokestatic java/lang/Math.max (II)I
      // 0c7c: ldc_w -1562758167
      // 0c7f: i2l
      // 0c80: ldc_w 449255507
      // 0c83: i2l
      // 0c84: lxor
      // 0c85: l2i
      // 0c86: ixor
      // 0c87: istore 15
      // 0c89: goto 0434
      // 0c8c: ldc_w -1271887363
      // 0c8f: i2l
      // 0c90: ldc_w -1539265398
      // 0c93: i2l
      // 0c94: lxor
      // 0c95: l2i
      // 0c96: istore 15
      // 0c98: iload 15
      // 0c9a: ldc_w 1923301034
      // 0c9d: i2l
      // 0c9e: ldc_w -1510002745
      // 0ca1: i2l
      // 0ca2: lxor
      // 0ca3: l2i
      // 0ca4: invokestatic com/nnpg/aliceclient/access/b/dH.bl (II)I
      // 0ca7: istore 15
      // 0ca9: goto 0434
      // 0cac: ldc2_w 343593309
      // 0caf: l2i
      // 0cb0: ldc_w -1016048554
      // 0cb3: ixor
      // 0cb4: ldc_w 1113366467
      // 0cb7: i2l
      // 0cb8: ldc_w 1113366477
      // 0cbb: i2l
      // 0cbc: lxor
      // 0cbd: l2i
      // 0cbe: idiv
      // 0cbf: ldc_w -1656718922
      // 0cc2: ixor
      // 0cc3: ldc_w -1448425871
      // 0cc6: i2l
      // 0cc7: ldc_w 323967135
      // 0cca: i2l
      // 0ccb: lxor
      // 0ccc: l2i
      // 0ccd: iadd
      // 0cce: ldc_w -663494467
      // 0cd1: i2l
      // 0cd2: ldc_w 1454102860
      // 0cd5: i2l
      // 0cd6: lxor
      // 0cd7: l2i
      // 0cd8: imul
      // 0cd9: ldc2_w 141770718
      // 0cdc: l2i
      // 0cdd: ldc_w 1132193030
      // 0ce0: ixor
      // 0ce1: ixor
      // 0ce2: istore 15
      // 0ce4: goto 0434
      // 0ce7: ldc2_w -49083571
      // 0cea: l2i
      // 0ceb: ldc_w -1711526310
      // 0cee: ixor
      // 0cef: istore 15
      // 0cf1: iload 15
      // 0cf3: ldc_w -1426331881
      // 0cf6: i2l
      // 0cf7: ldc_w -845754750
      // 0cfa: i2l
      // 0cfb: lxor
      // 0cfc: l2i
      // 0cfd: invokestatic com/nnpg/aliceclient/access/b/dH.bm (II)I
      // 0d00: istore 15
      // 0d02: goto 0454
      // 0d05: ldc_w -1289917154
      // 0d08: istore 15
      // 0d0a: iload 15
      // 0d0c: ldc2_w -1574060526
      // 0d0f: l2i
      // 0d10: ldc_w -1801347203
      // 0d13: ixor
      // 0d14: invokestatic com/nnpg/aliceclient/access/b/dH.bn (II)I
      // 0d17: istore 15
      // 0d19: goto 0454
      // 0d1c: ldc2_w 1291188171
      // 0d1f: l2i
      // 0d20: ldc_w -209301835
      // 0d23: ixor
      // 0d24: ldc_w -1074010850
      // 0d27: i2l
      // 0d28: ldc_w -497574562
      // 0d2b: i2l
      // 0d2c: lxor
      // 0d2d: l2i
      // 0d2e: iadd
      // 0d2f: ldc2_w -633300907
      // 0d32: l2i
      // 0d33: ldc_w -1416429788
      // 0d36: ixor
      // 0d37: isub
      // 0d38: ldc2_w 231597554
      // 0d3b: l2i
      // 0d3c: ldc_w -1691087591
      // 0d3f: ixor
      // 0d40: imul
      // 0d41: ldc2_w -1830774901
      // 0d44: l2i
      // 0d45: ldc_w -1758007005
      // 0d48: ixor
      // 0d49: iadd
      // 0d4a: istore 15
      // 0d4c: goto 0454
      // 0d4f: ldc2_w -1644447518
      // 0d52: l2i
      // 0d53: ldc_w -376349039
      // 0d56: ixor
      // 0d57: ldc_w -2130402041
      // 0d5a: imul
      // 0d5b: ldc_w -1426998274
      // 0d5e: i2l
      // 0d5f: ldc_w 1859194215
      // 0d62: i2l
      // 0d63: lxor
      // 0d64: l2i
      // 0d65: isub
      // 0d66: ldc_w -1401292154
      // 0d69: isub
      // 0d6a: ldc2_w -1500518288
      // 0d6d: l2i
      // 0d6e: ldc_w 1093900253
      // 0d71: ixor
      // 0d72: iadd
      // 0d73: ldc_w -1902139809
      // 0d76: i2l
      // 0d77: ldc_w 581317988
      // 0d7a: i2l
      // 0d7b: lxor
      // 0d7c: l2i
      // 0d7d: iadd
      // 0d7e: istore 15
      // 0d80: goto 0490
      // 0d83: ldc2_w -342825385
      // 0d86: l2i
      // 0d87: ldc_w -1611005916
      // 0d8a: ixor
      // 0d8b: ldc_w -967315807
      // 0d8e: i2l
      // 0d8f: ldc_w 1196641190
      // 0d92: i2l
      // 0d93: lxor
      // 0d94: l2i
      // 0d95: imul
      // 0d96: ldc_w -549427701
      // 0d99: i2l
      // 0d9a: ldc_w 459329682
      // 0d9d: i2l
      // 0d9e: lxor
      // 0d9f: l2i
      // 0da0: isub
      // 0da1: ldc_w 1829009685
      // 0da4: i2l
      // 0da5: ldc_w -1048738925
      // 0da8: i2l
      // 0da9: lxor
      // 0daa: l2i
      // 0dab: isub
      // 0dac: ldc_w -2086678328
      // 0daf: i2l
      // 0db0: ldc_w 1680060261
      // 0db3: i2l
      // 0db4: lxor
      // 0db5: l2i
      // 0db6: iadd
      // 0db7: ldc_w 2046561563
      // 0dba: i2l
      // 0dbb: ldc_w -708469216
      // 0dbe: i2l
      // 0dbf: lxor
      // 0dc0: l2i
      // 0dc1: iadd
      // 0dc2: istore 15
      // 0dc4: goto 0490
      // 0dc7: ldc2_w 1657769163
      // 0dca: l2i
      // 0dcb: ldc_w -722591090
      // 0dce: ixor
      // 0dcf: istore 15
      // 0dd1: iload 15
      // 0dd3: ldc_w -1547926000
      // 0dd6: i2l
      // 0dd7: ldc_w 642871731
      // 0dda: i2l
      // 0ddb: lxor
      // 0ddc: l2i
      // 0ddd: invokestatic com/nnpg/aliceclient/access/b/dH.bo (II)I
      // 0de0: istore 15
      // 0de2: goto 0454
      // 0de5: ldc_w -1715858297
      // 0de8: i2l
      // 0de9: ldc_w 87050764
      // 0dec: i2l
      // 0ded: lxor
      // 0dee: l2i
      // 0def: istore 15
      // 0df1: iload 15
      // 0df3: ldc2_w -307938793
      // 0df6: l2i
      // 0df7: ldc_w 988026441
      // 0dfa: ixor
      // 0dfb: invokestatic com/nnpg/aliceclient/access/b/dH.bp (II)I
      // 0dfe: istore 15
      // 0e00: goto 0454
      // 0e03: ldc_w 523867329
      // 0e06: i2l
      // 0e07: ldc_w -1458029948
      // 0e0a: i2l
      // 0e0b: lxor
      // 0e0c: l2i
      // 0e0d: ldc2_w -1286127132
      // 0e10: l2i
      // 0e11: ldc_w -1286127136
      // 0e14: ixor
      // 0e15: idiv
      // 0e16: ldc2_w -778216382
      // 0e19: l2i
      // 0e1a: ldc_w 1651672827
      // 0e1d: ixor
      // 0e1e: imul
      // 0e1f: ldc2_w 1366247550
      // 0e22: l2i
      // 0e23: ldc_w -856825990
      // 0e26: ixor
      // 0e27: invokestatic java/lang/Math.max (II)I
      // 0e2a: ldc_w 1781108306
      // 0e2d: i2l
      // 0e2e: ldc_w 1003641999
      // 0e31: i2l
      // 0e32: lxor
      // 0e33: l2i
      // 0e34: iadd
      // 0e35: istore 15
      // 0e37: goto 0454
      // 0e3a: ldc_w -1389347690
      // 0e3d: i2l
      // 0e3e: ldc_w 1927679391
      // 0e41: i2l
      // 0e42: lxor
      // 0e43: l2i
      // 0e44: ldc2_w -1958672703
      // 0e47: l2i
      // 0e48: ldc_w 132573048
      // 0e4b: ixor
      // 0e4c: iadd
      // 0e4d: ldc_w -476616771
      // 0e50: i2l
      // 0e51: ldc_w 453737126
      // 0e54: i2l
      // 0e55: lxor
      // 0e56: l2i
      // 0e57: imul
      // 0e58: ldc_w 1948144339
      // 0e5b: i2l
      // 0e5c: ldc_w -1482647232
      // 0e5f: i2l
      // 0e60: lxor
      // 0e61: l2i
      // 0e62: imul
      // 0e63: ldc_w 2092978982
      // 0e66: i2l
      // 0e67: ldc_w -472294068
      // 0e6a: i2l
      // 0e6b: lxor
      // 0e6c: l2i
      // 0e6d: isub
      // 0e6e: istore 15
      // 0e70: goto 0454
      // 0e73: ldc_w -1946902206
      // 0e76: i2l
      // 0e77: ldc_w -1414538802
      // 0e7a: i2l
      // 0e7b: lxor
      // 0e7c: l2i
      // 0e7d: istore 15
      // 0e7f: iload 15
      // 0e81: ldc_w 1580428143
      // 0e84: i2l
      // 0e85: ldc_w 449682930
      // 0e88: i2l
      // 0e89: lxor
      // 0e8a: l2i
      // 0e8b: invokestatic com/nnpg/aliceclient/access/b/dH.bq (II)I
      // 0e8e: istore 15
      // 0e90: goto 0454
      // 0e93: ldc_w -1455273155
      // 0e96: i2l
      // 0e97: ldc_w -542229061
      // 0e9a: i2l
      // 0e9b: lxor
      // 0e9c: l2i
      // 0e9d: ldc2_w 1320890355
      // 0ea0: l2i
      // 0ea1: ldc_w 963534428
      // 0ea4: ixor
      // 0ea5: imul
      // 0ea6: ldc_w -1361470103
      // 0ea9: i2l
      // 0eaa: ldc_w 1231688577
      // 0ead: i2l
      // 0eae: lxor
      // 0eaf: l2i
      // 0eb0: iadd
      // 0eb1: ldc_w -955556726
      // 0eb4: i2l
      // 0eb5: ldc_w -363236271
      // 0eb8: i2l
      // 0eb9: lxor
      // 0eba: l2i
      // 0ebb: iadd
      // 0ebc: istore 15
      // 0ebe: goto 0454
      // 0ec1: ldc_w -539610871
      // 0ec4: istore 15
      // 0ec6: iload 15
      // 0ec8: ldc_w -458589841
      // 0ecb: i2l
      // 0ecc: ldc_w 1949810584
      // 0ecf: i2l
      // 0ed0: lxor
      // 0ed1: l2i
      // 0ed2: invokestatic com/nnpg/aliceclient/access/b/dH.br (II)I
      // 0ed5: istore 15
      // 0ed7: goto 0454
      // 0eda: ldc_w -409409309
      // 0edd: i2l
      // 0ede: ldc_w -1854628251
      // 0ee1: i2l
      // 0ee2: lxor
      // 0ee3: l2i
      // 0ee4: ldc_w -1271585171
      // 0ee7: i2l
      // 0ee8: ldc_w -1008707646
      // 0eeb: i2l
      // 0eec: lxor
      // 0eed: l2i
      // 0eee: imul
      // 0eef: ldc2_w -1802594003
      // 0ef2: l2i
      // 0ef3: ldc_w 1933383621
      // 0ef6: ixor
      // 0ef7: iadd
      // 0ef8: ldc2_w -251703184
      // 0efb: l2i
      // 0efc: ldc_w -575833941
      // 0eff: ixor
      // 0f00: iadd
      // 0f01: istore 15
      // 0f03: goto 0454
      // 0f06: ldc_w 1043889883
      // 0f09: i2l
      // 0f0a: ldc_w 933990654
      // 0f0d: i2l
      // 0f0e: lxor
      // 0f0f: l2i
      // 0f10: ldc_w 487254819
      // 0f13: iadd
      // 0f14: ldc_w 319787396
      // 0f17: i2l
      // 0f18: ldc_w 1110112083
      // 0f1b: i2l
      // 0f1c: lxor
      // 0f1d: l2i
      // 0f1e: invokestatic java/lang/Math.max (II)I
      // 0f21: ldc_w 1261603320
      // 0f24: i2l
      // 0f25: ldc_w -657754543
      // 0f28: i2l
      // 0f29: lxor
      // 0f2a: l2i
      // 0f2b: imul
      // 0f2c: ldc2_w 975464052
      // 0f2f: l2i
      // 0f30: ldc_w -657877983
      // 0f33: ixor
      // 0f34: isub
      // 0f35: istore 15
      // 0f37: goto 04c0
      // 0f3a: ldc_w 1237194597
      // 0f3d: i2l
      // 0f3e: ldc_w -1838204463
      // 0f41: i2l
      // 0f42: lxor
      // 0f43: l2i
      // 0f44: ldc_w 685847397
      // 0f47: i2l
      // 0f48: ldc_w 685847393
      // 0f4b: i2l
      // 0f4c: lxor
      // 0f4d: l2i
      // 0f4e: idiv
      // 0f4f: ldc2_w 1646744394
      // 0f52: l2i
      // 0f53: ldc_w 393911717
      // 0f56: ixor
      // 0f57: iadd
      // 0f58: istore 15
      // 0f5a: goto 04c0
      // 0f5d: ldc_w 1019340686
      // 0f60: i2l
      // 0f61: ldc_w -1368381824
      // 0f64: i2l
      // 0f65: lxor
      // 0f66: l2i
      // 0f67: istore 15
      // 0f69: iload 15
      // 0f6b: ldc_w 1244839448
      // 0f6e: i2l
      // 0f6f: ldc_w -813756804
      // 0f72: i2l
      // 0f73: lxor
      // 0f74: l2i
      // 0f75: invokestatic com/nnpg/aliceclient/access/b/dH.bs (II)I
      // 0f78: istore 15
      // 0f7a: goto 04c0
      // 0f7d: ldc_w -696709455
      // 0f80: i2l
      // 0f81: ldc_w 1758465073
      // 0f84: i2l
      // 0f85: lxor
      // 0f86: l2i
      // 0f87: ldc_w -1810937404
      // 0f8a: i2l
      // 0f8b: ldc_w -1234442741
      // 0f8e: i2l
      // 0f8f: lxor
      // 0f90: l2i
      // 0f91: iadd
      // 0f92: ldc_w 308876220
      // 0f95: i2l
      // 0f96: ldc_w 1326075572
      // 0f99: i2l
      // 0f9a: lxor
      // 0f9b: l2i
      // 0f9c: iadd
      // 0f9d: ldc_w -957134543
      // 0fa0: i2l
      // 0fa1: ldc_w 305679666
      // 0fa4: i2l
      // 0fa5: lxor
      // 0fa6: l2i
      // 0fa7: iadd
      // 0fa8: ldc_w 1261516473
      // 0fab: i2l
      // 0fac: ldc_w -1707898376
      // 0faf: i2l
      // 0fb0: lxor
      // 0fb1: l2i
      // 0fb2: imul
      // 0fb3: ldc2_w 1604813060
      // 0fb6: l2i
      // 0fb7: ldc_w 1229622203
      // 0fba: ixor
      // 0fbb: iadd
      // 0fbc: istore 15
      // 0fbe: goto 04c0
      // 0fc1: ldc_w 1874929408
      // 0fc4: i2l
      // 0fc5: ldc_w -1274017356
      // 0fc8: i2l
      // 0fc9: lxor
      // 0fca: l2i
      // 0fcb: ldc2_w 1532111881
      // 0fce: l2i
      // 0fcf: ldc_w 1532111885
      // 0fd2: ixor
      // 0fd3: idiv
      // 0fd4: ldc_w -754450326
      // 0fd7: i2l
      // 0fd8: ldc_w -1504326011
      // 0fdb: i2l
      // 0fdc: lxor
      // 0fdd: l2i
      // 0fde: iadd
      // 0fdf: istore 15
      // 0fe1: goto 04c0
      // 0fe4: ldc2_w 657993848
      // 0fe7: l2i
      // 0fe8: ldc_w -1718537480
      // 0feb: ixor
      // 0fec: istore 15
      // 0fee: iload 15
      // 0ff0: ldc2_w 2106048639
      // 0ff3: l2i
      // 0ff4: ldc_w -1441932791
      // 0ff7: ixor
      // 0ff8: invokestatic com/nnpg/aliceclient/access/b/dH.bt (II)I
      // 0ffb: istore 15
      // 0ffd: goto 04c0
      // 1000: ldc_w -1397496851
      // 1003: i2l
      // 1004: ldc_w -895882304
      // 1007: i2l
      // 1008: lxor
      // 1009: l2i
      // 100a: ldc2_w 1714229922
      // 100d: l2i
      // 100e: ldc_w -1724592664
      // 1011: ixor
      // 1012: ixor
      // 1013: ldc2_w 716275654
      // 1016: l2i
      // 1017: ldc_w 469453823
      // 101a: ixor
      // 101b: ixor
      // 101c: istore 15
      // 101e: goto 0454
      // 1021: ldc2_w 1269641900
      // 1024: l2i
      // 1025: ldc_w 1386959488
      // 1028: ixor
      // 1029: ldc2_w 1158182160
      // 102c: l2i
      // 102d: ldc_w 41101023
      // 1030: ixor
      // 1031: invokestatic java/lang/Math.max (II)I
      // 1034: ldc_w -129348448
      // 1037: i2l
      // 1038: ldc_w -1059968765
      // 103b: i2l
      // 103c: lxor
      // 103d: l2i
      // 103e: imul
      // 103f: ldc_w -1951921469
      // 1042: i2l
      // 1043: ldc_w 1144838064
      // 1046: i2l
      // 1047: lxor
      // 1048: l2i
      // 1049: ixor
      // 104a: ldc_w 1368537575
      // 104d: ixor
      // 104e: istore 15
      // 1050: goto 0454
      // 1053: ldc_w -1510301757
      // 1056: i2l
      // 1057: ldc_w 591872320
      // 105a: i2l
      // 105b: lxor
      // 105c: l2i
      // 105d: ldc_w -367407455
      // 1060: i2l
      // 1061: ldc_w -367407454
      // 1064: i2l
      // 1065: lxor
      // 1066: l2i
      // 1067: idiv
      // 1068: ldc_w 641934986
      // 106b: i2l
      // 106c: ldc_w 1139194729
      // 106f: i2l
      // 1070: lxor
      // 1071: l2i
      // 1072: ixor
      // 1073: ldc_w 568464987
      // 1076: i2l
      // 1077: ldc_w -1612797978
      // 107a: i2l
      // 107b: lxor
      // 107c: l2i
      // 107d: imul
      // 107e: ldc_w -305666031
      // 1081: i2l
      // 1082: ldc_w -1238251628
      // 1085: i2l
      // 1086: lxor
      // 1087: l2i
      // 1088: ixor
      // 1089: istore 15
      // 108b: goto 04a8
      // try (270 -> 303): 1950 null
      // try (311 -> 313): 1950 null
   }

   private boolean s() {
      int var1 = ((-1025979386) + -219072656 ^ 599406285) + 15280447;

      int var10000;
      label45:
      while (true) {
         switch (var1) {
            case -1755750668:
               var10000 = 0;
               var1 = ((1482600067) / 14 - (1083628935)) * -243563093
                  + (-563679115);
               break label45;
            case -1755750667:
               if (this.c.currentScreen == null) {
                  var1 = 227241021;
                  var1 = dH.t(var1, -1497227412);
               } else {
                  var1 = -1298010003;
                  var1 = dH.s(var1, -1383170181);
               }
               break;
            case -1755750666:
               if (this.c.interactionManager != null) {
                  var1 = 1260330306 / 13 * 1719006655
                     + -2117000384;
               } else {
                  var1 = Math.max((-1298010003) + (-1611492041), 184267345)
                        / (10)
                        / 4
                     - (1790387299);
               }
               break;
            case -1755750665:
               eT.a();
               ol.o(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4apc2dtqrke9v", 32) ^ 388860358065535295L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("28rq3mhketi9", 32) ^ 4693729504362198601L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bgo3r050hmo9e", 32) ^ -560281433313418962L),
                  2,
                  2,
                  14
               );
            case -1755750660:
               if (!this.c.player.isSpectator()) {
                  var1 = ((2058460970) - (610914963) + -2030791708 - (-6320599))
                        / (5)
                     ^ 1850082225;
               } else {
                  var1 = Math.max(-1298010003 + (-1611492041), 184267345)
                        / 10
                        / (4)
                     - (1790387299);
               }
               break;
            case -1755750664:
               if (this.c.player.currentScreenHandler == this.c.player.playerScreenHandler) {
                  var1 = (-1037745260 + -1772099540) / (6)
                     - 2003271079;
               } else {
                  var1 = Math.max(-1298010003 + (-1611492041), 184267345)
                        / 10
                        / 4
                     - 1790387299;
               }
               break;
            case -1755750663:
               var10000 = 1;
               var1 = (1482600067 / 14 - (1083628935)) * (-243563093)
                  + (-563679115);
               break label45;
            case -1755750662:
            default:
               if (this.c.player != null) {
                  var1 = Math.max(-238412358, -1675521636) - 1517338308;
               } else {
                  var1 = Math.max((-1298010003) + (-1611492041), 184267345)
                        / (10)
                        / (4)
                     - (1790387299);
               }
               break;
            case -1755750661:
               if (!this.c.player.isCreative()) {
                  var1 = (17394738) + (653475371) - -1868346527;
               } else {
                  var1 = -1298010003;
                  var1 = dH.r(var1, 1131271261);
               }
         }
      }

      switch (var1) {
         case -1693307500:
         default:
            return (boolean)var10000;
         case -1693307499:
            p.s(0, -1);
            bX.t(
               16,
               1,
               1,
               -1,
               9
            );
            return (boolean)tk.S(-1, 0);
      }
   }

   private int t(Item var1) {
      int var3 = 30954242;
      var3 = dH.ac(var3, -788684408);

      while (true) {
         switch (var3) {
            case -1689392278:
               int var2 = 0;
               var3 = 1944857853;
               var3 = dH.aa(var3, 171019523);

               while (true) {
                  switch (var3) {
                     case -1947121597:
                        if (this.c.player.getInventory().getStack(var2).isOf(var1)) {
                           var3 = (260411862) + 1980147817 ^ 243102328;
                        } else {
                           var3 = 961552829;
                           var3 = dH.ab(var3, -2112934615);
                        }
                        break;
                     case -1947121595:
                        nQ.w(
                           Double.longBitsToDouble(Long.parseUnsignedLong("7a850pppo9ser", 32) ^ 5390985562524283355L),
                           -7,
                           1
                        );
                        jE.n(
                           Double.longBitsToDouble(Long.parseUnsignedLong("5be3rinrfg08u", 32) ^ 1576677228580176158L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("atbf6lsgs10mn", 32) ^ 1246906311711425239L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8s0mjvutedchb", 32) ^ -5624199889326525909L),
                           (boolean)(1),
                           13
                        );
                     case -1947121596:
                        return -1;
                     case -1947121594:
                     default:
                        if (var2 < (9)) {
                           var3 = (1353654982 - (-1539334477))
                                 * -1039529947
                                 / (2)
                              + (-1871515421);
                        } else {
                           var3 = 1338500387 / 15
                              ^ -1902059637;
                        }
                        break;
                     case -1947121593:
                        return var2;
                     case -1947121592:
                        var2++;
                        var3 = (1944857853) / 9 * -255269913
                           - 686332269;
                  }
               }
            case -1689392277:
            default:
               if (this.c.player == null) {
                  var3 = -1709286327;
                  var3 = dH.Z(var3, -337368597);
               } else {
                  var3 = 1776024796;
                  var3 = dH.Y(var3, -1728914243);
               }
               break;
            case -1689392276:
               dz.u(
                  Double.longBitsToDouble(Long.parseUnsignedLong("pba45kcupquh", 32) ^ -5522182607587185711L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4rb1q2ik3jakv", 32) ^ 975093179721820831L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a2oknrfdpb166", 32) ^ -2206033896920480570L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("58fao9o962d2l", 32) ^ 1448285847515378773L)
               );
               cg.c(7);
               var3 = -1490327188;
               var3 = dH.X(var3, -551313026);
               break;
            case -1689392275:
               return -1;
         }
      }
   }

   private int u(Item var1, int var2, int var3) {
      int var5 = Math.max(1373302840 + (890052154), 1806118252)
         + (-567793813);

      while (true) {
         switch (var5) {
            case 1238324437:
               if (var2 > 8) {
                  var5 = -593496573 + 1831821011;
               } else {
                  var5 = -1438471383;
                  var5 = dH.N(var5, -2120658453);
               }
               break;
            case 1238324438:
               return -1;
            case 1238324439:
            default:
               if (this.c.player != null) {
                  var5 = Math.max((570261037) - (1505372518), -839181550)
                     ^ 1434085905
                     ^ -783407655;
               } else {
                  var5 = 613247105;
                  var5 = dH.L(var5, -2062594886);
               }
               break;
            case 1238324440:
               ItemStack var4 = this.c.player.getInventory().getStack(var2);
               if (var4.isOf(var1)) {
                  var5 = -1734648470;
                  var5 = dH.O(var5, -693785404);
               } else {
                  var5 = (1567202549 + (423657346) ^ -1952177597)
                     - (1133974768);
               }

               int var10000;
               label43:
               while (true) {
                  switch (var5) {
                     case -1183372989:
                     default:
                        if (var4.getCount() >= var3) {
                           var5 = (1168344548 - -1163482122) / (2)
                              - (201802674);
                        } else {
                           var5 = (
                                 1567202549 + 423657346
                                    ^ -1952177597
                              )
                              - (1133974768);
                        }
                        break;
                     case -1183372988:
                        var10000 = -1;
                        var5 = 1294036568 + (1598042697);
                        break label43;
                     case -1183372987:
                        var10000 = var2;
                        var5 = 1294036568 + 1598042697;
                        break label43;
                     case -1183372986:
                        py.q(2, 0);
                        tj.u(
                           1,
                           1,
                           0,
                           10,
                           (boolean)(0)
                        );
                        var5 = 460070742;
                        var5 = dH.K(var5, -94777506);
                  }
               }

               switch (var5) {
                  case -1402888031:
                  default:
                     return var10000;
                  case -1402888030:
                     return VelocityBridge.shouldCancelPush();
               }
            case 1238324441:
               return -5;
            case 1238324442:
               if (var2 >= 0) {
                  var5 = Math.max(636226772, -1123492151) ^ 1814255617;
               } else {
                  var5 = 613247105;
                  var5 = dH.M(var5, -821527390);
               }
         }
      }
   }

   private int v(Item var1, int var2, int var3) {
      int var9 = -897752157;
      var9 = dH.bP(var9, 2751798);

      while (true) {
         switch (var9) {
            case 129905198:
               return this.w(var1);
            case 129905199:
               ItemStack var4 = this.c.player.getInventory().getStack(var2);
               if (var4.isOf(var1)) {
                  var9 = (-1207195835 * (-1079237225) ^ -530988893) + (-1011989523);
               } else {
                  var9 = Math.max(
                           Math.max(Math.max(718784974, 930182142), 217500893),
                           -364577896
                        )
                        * (-1188154695)
                     ^ 563596146;
               }

               int var10000;
               label63:
               while (true) {
                  switch (var9) {
                     case -1092639236:
                        var10000 = 0;
                        var9 = 823273091;
                        var9 = dH.bJ(var9, 2106814098);
                        break label63;
                     case -1092639235:
                     default:
                        var10000 = var4.getCount();
                        var9 = 823273091;
                        var9 = dH.bI(var9, 1077463586);
                        break label63;
                     case -1092639234:
                        oY.v(
                           -8,
                           Double.longBitsToDouble(Long.parseUnsignedLong("96f44tuo2uvuh", 32) ^ -3225557068116164655L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("288rbpohdkcqm", 32) ^ 7207848261721928534L),
                           (boolean)(1),
                           2,
                           9542,
                           (boolean)((int)-448744700L ^ true)
                        );
                        var9 = Math.max(
                                 ((1043541187) - 343039916) / (15),
                                 -1290776655
                              )
                              + -823053924
                           ^ -818016177;
                  }
               }

               switch (var9) {
                  case -1622506339:
                  default:
                     int var5 = var10000;
                     int var6 = -1;
                     int var7 = 9;
                     var9 = -1508709581;
                     var9 = dH.bK(var9, -2026017719);

                     label58:
                     while (true) {
                        ItemStack var8;
                        switch (var9) {
                           case 1220544519:
                              return var6;
                           case 1220544520:
                              kz.m(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("coben4nd1pdgg", 32) ^ -878809794694302192L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3dqvcmicstpi2", 32) ^ 656378431131280962L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6scrohdhfkm9t", 32) ^ 5891685277587102013L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("c0v363umj011o", 32) ^ -32538811062811592L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6nfg8chsqjqsq", 32) ^ -6083227969039766630L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cals3pb6jng0i", 32) ^ -4226764818214043630L)
                              );
                              bR.a();
                              var9 = -1605367107;
                              var9 = dH.bH(var9, 665471693);
                              continue;
                           case 1220544521:
                           default:
                              if (var7 < (36)) {
                                 var9 = -1413762929;
                                 var9 = dH.bL(var9, -1578077158);
                              } else {
                                 var9 = Math.max(928144480 * 580050851, 267947369)
                                    + -501770521;
                              }
                              continue;
                           case 1220544522:
                              var8 = this.c.player.getInventory().getStack(var7);
                              if (var8.isOf(var1)) {
                                 var9 = ((1272776199) - (1025720394)) * 1839019241
                                    - (-965480446)
                                    - 2082810048;
                              } else {
                                 var9 = (
                                          Math.max(-654662878, -1173685470)
                                             - 1800419622
                                             - 535910694
                                       )
                                       * (-683119411)
                                    ^ 1492354844;
                              }
                        }

                        while (true) {
                           switch (var9) {
                              case -1634778045:
                              default:
                                 if (var8.getCount() > var5) {
                                    var9 = Math.max(
                                             Math.max(-696271078 / 14, 1121727680),
                                             -535324961
                                          )
                                          + (-149883179)
                                       ^ -1486721071;
                                 } else {
                                    var9 = -654662878;
                                    var9 = dH.bM(var9, -2106066911);
                                 }
                                 break;
                              case -1634778044:
                                 var5 = var8.getCount();
                                 var6 = var7;
                                 var9 = -654662878;
                                 var9 = dH.bN(var9, 315250052);
                                 break;
                              case -1634778043:
                                 eH.o(
                                    8,
                                    (boolean)(0),
                                    -1,
                                    -1,
                                    (boolean)(0),
                                    -6
                                 );
                              case -1634778046:
                                 var7++;
                                 var9 = -1508709581;
                                 var9 = dH.bO(var9, -1656125287);
                                 continue label58;
                           }
                        }
                     }
                  case -1622506338:
                     throw null;
               }
            case 129905200:
               ey.l(0, 1, 2, 1000);
               var9 = (-577408401) * (1293303267) / 6 ^ -1409764611;
               break;
            case 129905201:
            default:
               if (var3 <= (1)) {
                  var9 = (221768544 + 1053627729 + 567606736) / (12)
                     ^ 244927950;
               } else {
                  var9 = ((1950399495) - -860069893) / 9 * 703820305
                        + 1236775568
                     ^ 481290707;
               }
         }
      }
   }

   private int w(Item var1) {
      int var3 = (-277229089)
         + -6053568
         - 664964222
         + (-465549460)
         + -764727900
         - (-510243254);

      while (true) {
         switch (var3) {
            case -1668280988:
               return -1;
            case -1668280987:
               throw null;
            case -1668280986:
               int var2 = 9;
               var3 = 50687027 - (-309070814) + 217414872 + 1845804503;

               while (true) {
                  switch (var3) {
                     case -1871990081:
                        return -1;
                     case -1871990080:
                     default:
                        if (var2 < 36) {
                           var3 = (Math.max(268415682, -1284177100) ^ -691639813)
                                 / (11)
                              + -1812851917;
                        } else {
                           var3 = Math.max(81854304 / (13), 297599438)
                              ^ -2116635791;
                        }
                        break;
                     case -1871990079:
                        return var2;
                     case -1871990078:
                        GrimCombatCoordinator.finishEmergencyMainhandBridgeAuthority(Long.parseUnsignedLong("a70p0pm6co205", 32) ^ 6664446956375635957L);
                     case -1871990077:
                        var2++;
                        var3 = 50687027;
                        var3 = dH.ai(var3, 2081111527);
                        break;
                     case -1871990076:
                        if (this.c.player.getInventory().getStack(var2).isOf(var1)) {
                           var3 = 1152357641;
                           var3 = dH.ah(var3, -1839155269);
                        } else {
                           var3 = ((1727653543) - (-872455746) + (698319528))
                                 / (7)
                              - (1729627438);
                        }
                  }
               }
            case -1668280985:
            default:
               if (this.c.player == null) {
                  var3 = 594409806
                        * (1359544915)
                        / (6)
                        * (-1189953587)
                     + (-1550694422);
               } else {
                  var3 = -1659361435;
                  var3 = dH.ag(var3, -1271826051);
               }
         }
      }
   }

   private boolean x() {
      int var5 = 1328000804 - 1341295334;
      ClientPlayerEntity var1;

      var5 = switch (var5) {
         default -> {
            var1 = this.c.player;
            if (var1 != null) {
               var5 = -1751340051;
               yield dH.bv(var5, -2111412477);
            } else {
               yield -270984221 - (-220039740) ^ -1287486879;
            }
         }
         case -13294529 -> throw null;
      };

      while (true) {
         switch (var5) {
            case 1337205884:
               throw null;
            case 1337205885:
            default:
               if (var1.isSprinting()) {
                  var5 = -270984221 - (-220039740) ^ -1287486879;
               } else {
                  var5 = 1093266604;
                  var5 = dH.bw(var5, -92198337);
               }
               break;
            case 1337205886:
               return (boolean)((int)-936617837L ^ true);
            case 1337205887:
               Input var2 = var1.input;
               if (var2 == null) {
                  var5 = (-2023370332) - (600844452) + (-1326619205) - (1189742136);
               } else {
                  var5 = (1408926805 / 9 + -621163886) / (9)
                     + -793984780;
               }

               Vec2f var3;
               switch (var5) {
                  case -845608831:
                     var3 = var2.getMovementInput();
                     if (var3 != null) {
                        var5 = -970127262 + 1626134073
                           ^ -1827127614;
                     } else {
                        var5 = -1450373399;
                        var5 = dH.bx(var5, -1528946509);
                     }
                     break;
                  case -845608830:
                     throw null;
                  case -845608829:
                  default:
                     return (boolean)((int)1598609876L ^ true);
               }

               while (true) {
                  switch (var5) {
                     case -1274945447:
                     default:
                        if (var3.lengthSquared() > Float.intBitsToFloat(925353388)) {
                           var5 = (-18192869) / (4) + (-1270397229);
                        } else {
                           var5 = -1450373399;
                           var5 = dH.by(var5, 368410044);
                        }
                        break;
                     case -1274945446:
                        return (boolean)((int)-1981081834L ^ true);
                     case -1274945445:
                        PlayerInput var4 = var2.playerInput;
                        if (var4 != null) {
                           var5 = Math.max(
                                 Math.max(-1201487139 + (2109352399), -439725997),
                                 -1617289231
                              )
                              - (1582881322)
                              + 1018914117;
                        } else {
                           var5 = (-631774580 * (-219767625) ^ 2074570347)
                              + (359680836);
                        }

                        while (true) {
                           int var10000;
                           switch (var5) {
                              case 343898051:
                                 var10000 = 1;
                                 var5 = (2019583206) + (629771191) - -1971373144;
                                 break;
                              case 343898052:
                                 if (!var4.left()) {
                                    var5 = -763734781;
                                    var5 = dH.bB(var5, -647939613);
                                 } else {
                                    var5 = (473975292 - (-557488424)) / 10
                                          + (1347631790)
                                          - (953078499)
                                       ^ 164969608;
                                 }
                                 continue;
                              case 343898053:
                                 if (!var4.right()) {
                                    var5 = (-631774580 * (-219767625) ^ 2074570347)
                                       + 359680836;
                                 } else {
                                    var5 = 473975292;
                                    var5 = dH.bC(var5, 691080102);
                                 }
                                 continue;
                              case 343898054:
                                 var10000 = 0;
                                 var5 = 2019583206 + (629771191) - -1971373144;
                                 break;
                              case 343898055:
                              default:
                                 if (!var4.forward()) {
                                    var5 = (-2090537191) / (15) ^ -473034097;
                                 } else {
                                    var5 = 473975292;
                                    var5 = dH.bz(var5, 1382047270);
                                 }
                                 continue;
                              case 343898056:
                                 U.a();
                                 oY.q(-3, (boolean)(0), (boolean)(0));
                                 return (boolean)((int)613787775L ^ true);
                              case 343898057:
                                 if (!var4.backward()) {
                                    var5 = (
                                          ((532131699) - -334127602) * -38459139
                                             ^ -2132490408
                                       )
                                       - (-758585565)
                                       + -275177634;
                                 } else {
                                    var5 = 473975292;
                                    var5 = dH.bA(var5, -1778259756);
                                 }
                                 continue;
                           }

                           switch (var5) {
                              case 325760245:
                              default:
                                 return (boolean)var10000;
                              case 325760246:
                                 dq.k(4, -1);
                                 return (boolean)iQ.o(
                                    (boolean)((int)-396534600L ^ true),
                                    10,
                                    (boolean)((int)869485912L ^ true),
                                    0,
                                    1
                                 );
                           }
                        }
                     case -1274945444:
                        throw null;
                  }
               }
         }
      }
   }

   private void y() {
      int var2 = Math.max(562349473 ^ -1505223752, 1178328422)
         + (2086528501)
         + 549919537;
      ClientPlayerEntity var1;

      var2 = switch (var2) {
         case -480190837 -> throw null;
         default -> {
            var1 = this.c.player;
            if (var1 != null) {
               yield (-1608373169) - 1795096361 ^ -1427281254;
            } else {
               yield (((-983616987) + (-1962211066)) * -1954472507 + 1317723369)
                     / (4)
                  + -2027686215;
            }
         }
      };

      while (true) {
         switch (var2) {
            case -1613871176:
               this.i = var1;
               this.j = new ca(this, var1.input);
               var1.input = this.j;
               return;
            case -1613871175:
               return;
            case -1613871174:
               return;
            case -1613871173:
               throw null;
            case -1613871172:
            default:
               if (var1.hasVehicle()) {
                  var2 = (
                           ((-983616987) + -1962211066) * (-1954472507)
                              + (1317723369)
                        )
                        / (4)
                     + -2027686215;
               } else {
                  var2 = Math.max(
                           (1762707192) - (1875227331) + (-403089161), 1592073675
                        )
                        / (9)
                     + (-1790768246);
               }
               break;
            case -1613871171:
               if (this.j != null) {
                  var2 = Math.max(747003771 + -1914786890, 1216352185)
                     + (1464743937);
               } else {
                  var2 = 1696926247;
                  var2 = dH.G(var2, 1089065800);
               }
         }
      }
   }

   private void z() {
      this.A(this.j, this.i);
   }

   private void A(ca param1, ClientPlayerEntity param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:576)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 000: ldc_w -862194588
      // 003: i2l
      // 004: ldc_w 833713889
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w -2135516728
      // 00d: i2l
      // 00e: ldc_w -501866742
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: invokestatic java/lang/Math.max (II)I
      // 017: ldc_w 1104520002
      // 01a: i2l
      // 01b: ldc_w 530996759
      // 01e: i2l
      // 01f: lxor
      // 020: l2i
      // 021: invokestatic java/lang/Math.max (II)I
      // 024: ldc_w -854407530
      // 027: i2l
      // 028: ldc_w -218777882
      // 02b: i2l
      // 02c: lxor
      // 02d: l2i
      // 02e: iadd
      // 02f: istore 4
      // 031: goto 0f5
      // 034: aload 1
      // 035: ifnull 155
      // 038: goto 171
      // 03b: aload 2
      // 03c: aload 1
      // 03d: invokestatic com/nnpg/aliceclient/modules/DelegatingInput.spliceOut (Lnet/minecraft/client/network/ClientPlayerEntity;Lcom/nnpg/aliceclient/modules/DelegatingInput;)Z
      // 040: pop
      // 041: goto 194
      // 044: nop
      // 045: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 048: bipush 25
      // 04a: aaload
      // 04b: bipush 32
      // 04d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 050: ldc2_w -5896163219591481557
      // 053: lxor
      // 054: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 057: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 05a: bipush 23
      // 05c: aaload
      // 05d: bipush 32
      // 05f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 062: ldc2_w 4116642976704043534
      // 065: lxor
      // 066: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 069: invokestatic com/nnpg/aliceclient/access/b/ja.e (DD)Ljava/lang/Double;
      // 06c: pop
      // 06d: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 070: bipush 21
      // 072: aaload
      // 073: bipush 32
      // 075: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 078: ldc2_w 91730414040322291
      // 07b: lxor
      // 07c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 07f: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 082: bipush 22
      // 084: aaload
      // 085: bipush 32
      // 087: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08a: ldc2_w -1738820914189584674
      // 08d: lxor
      // 08e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 091: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 094: bipush 24
      // 096: aaload
      // 097: bipush 32
      // 099: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 09c: ldc2_w -392917179499068836
      // 09f: lxor
      // 0a0: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0a3: getstatic com/nnpg/aliceclient/access/b/ba.k [Ljava/lang/String;
      // 0a6: bipush 26
      // 0a8: aaload
      // 0a9: bipush 32
      // 0ab: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0ae: ldc2_w 957130883789038486
      // 0b1: lxor
      // 0b2: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0b5: ldc2_w -20573385
      // 0b8: l2i
      // 0b9: ldc_w -20573386
      // 0bc: ixor
      // 0bd: invokestatic com/nnpg/aliceclient/access/b/jk.g (DDDDZ)Z
      // 0c0: pop
      // 0c1: aload 0
      // 0c2: getfield com/nnpg/aliceclient/access/b/ba.j Lcom/nnpg/aliceclient/access/b/ca;
      // 0c5: aload 1
      // 0c6: if_acmpne 1c0
      // 0c9: goto 1fe
      // 0cc: aload 0
      // 0cd: aconst_null
      // 0ce: putfield com/nnpg/aliceclient/access/b/ba.j Lcom/nnpg/aliceclient/access/b/ca;
      // 0d1: aload 0
      // 0d2: aconst_null
      // 0d3: putfield com/nnpg/aliceclient/access/b/ba.i Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0d6: goto 242
      // 0d9: astore 3
      // 0da: aload 0
      // 0db: getfield com/nnpg/aliceclient/access/b/ba.j Lcom/nnpg/aliceclient/access/b/ca;
      // 0de: aload 1
      // 0df: if_acmpne 283
      // 0e2: goto 2a1
      // 0e5: aload 0
      // 0e6: aconst_null
      // 0e7: putfield com/nnpg/aliceclient/access/b/ba.j Lcom/nnpg/aliceclient/access/b/ca;
      // 0ea: aload 0
      // 0eb: aconst_null
      // 0ec: putfield com/nnpg/aliceclient/access/b/ba.i Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ef: goto 2bd
      // 0f2: aload 3
      // 0f3: athrow
      // 0f4: return
      // 0f5: iload 4
      // 0f7: tableswitch -195 -1568147665 -1568147660 -54 -43 -179 -195 -3 -188
      // 11c: iload 4
      // 11e: tableswitch -69 1616447297 1616447298 -69 50
      // 134: iload 4
      // 136: tableswitch -81 -1807604525 -1807604523 30 -68 -81
      // 150: nop
      // 151: pop
      // 152: aconst_null
      // 153: athrow
      // 154: return
      // 155: ldc2_w 1240298280
      // 158: l2i
      // 159: ldc_w -1145547027
      // 15c: ixor
      // 15d: istore 4
      // 15f: iload 4
      // 161: ldc2_w 152652282
      // 164: l2i
      // 165: ldc_w -15946087
      // 168: ixor
      // 169: invokestatic com/nnpg/aliceclient/access/b/dH.b (II)I
      // 16c: istore 4
      // 16e: goto 0f5
      // 171: ldc_w -1558757461
      // 174: i2l
      // 175: ldc_w 2012017395
      // 178: i2l
      // 179: lxor
      // 17a: l2i
      // 17b: ldc_w -416583228
      // 17e: i2l
      // 17f: ldc_w 1749193079
      // 182: i2l
      // 183: lxor
      // 184: l2i
      // 185: imul
      // 186: ldc2_w 1258764718
      // 189: l2i
      // 18a: ldc_w 1253399298
      // 18d: ixor
      // 18e: iadd
      // 18f: istore 4
      // 191: goto 0f5
      // 194: ldc_w -279269124
      // 197: i2l
      // 198: ldc_w 487560505
      // 19b: i2l
      // 19c: lxor
      // 19d: l2i
      // 19e: ldc_w 627752984
      // 1a1: i2l
      // 1a2: ldc_w -376602477
      // 1a5: i2l
      // 1a6: lxor
      // 1a7: l2i
      // 1a8: imul
      // 1a9: ldc2_w -250680661
      // 1ac: l2i
      // 1ad: ldc_w -1595039839
      // 1b0: ixor
      // 1b1: ixor
      // 1b2: ldc2_w -765601114
      // 1b5: l2i
      // 1b6: ldc_w -816224408
      // 1b9: ixor
      // 1ba: isub
      // 1bb: istore 4
      // 1bd: goto 0f5
      // 1c0: ldc2_w 2050305384
      // 1c3: l2i
      // 1c4: ldc_w 725068459
      // 1c7: ixor
      // 1c8: ldc2_w 1939516240
      // 1cb: l2i
      // 1cc: ldc_w 1595394265
      // 1cf: ixor
      // 1d0: invokestatic java/lang/Math.max (II)I
      // 1d3: ldc2_w -2049320720
      // 1d6: l2i
      // 1d7: ldc_w 1207202680
      // 1da: ixor
      // 1db: iadd
      // 1dc: ldc2_w -1039347458
      // 1df: l2i
      // 1e0: ldc_w 1891971725
      // 1e3: ixor
      // 1e4: imul
      // 1e5: ldc2_w 616719985
      // 1e8: l2i
      // 1e9: ldc_w -1797276864
      // 1ec: ixor
      // 1ed: imul
      // 1ee: ldc_w 1222507685
      // 1f1: i2l
      // 1f2: ldc_w 1170093303
      // 1f5: i2l
      // 1f6: lxor
      // 1f7: l2i
      // 1f8: iadd
      // 1f9: istore 4
      // 1fb: goto 0f5
      // 1fe: ldc_w -510257928
      // 201: i2l
      // 202: ldc_w -1510649808
      // 205: i2l
      // 206: lxor
      // 207: l2i
      // 208: ldc_w 207995001
      // 20b: i2l
      // 20c: ldc_w 207995006
      // 20f: i2l
      // 210: lxor
      // 211: l2i
      // 212: idiv
      // 213: ldc2_w 1471241377
      // 216: l2i
      // 217: ldc_w -1416534516
      // 21a: ixor
      // 21b: imul
      // 21c: ldc_w -1808640861
      // 21f: i2l
      // 220: ldc_w -508071538
      // 223: i2l
      // 224: lxor
      // 225: l2i
      // 226: iadd
      // 227: ldc_w 644703706
      // 22a: i2l
      // 22b: ldc_w -1404978275
      // 22e: i2l
      // 22f: lxor
      // 230: l2i
      // 231: isub
      // 232: ldc_w -1160323098
      // 235: i2l
      // 236: ldc_w -817422677
      // 239: i2l
      // 23a: lxor
      // 23b: l2i
      // 23c: isub
      // 23d: istore 4
      // 23f: goto 0f5
      // 242: ldc_w 82349032
      // 245: i2l
      // 246: ldc_w 1441401899
      // 249: i2l
      // 24a: lxor
      // 24b: l2i
      // 24c: ldc_w 1894598760
      // 24f: i2l
      // 250: ldc_w 1549806561
      // 253: i2l
      // 254: lxor
      // 255: l2i
      // 256: invokestatic java/lang/Math.max (II)I
      // 259: ldc_w -775369672
      // 25c: i2l
      // 25d: ldc_w 333801392
      // 260: i2l
      // 261: lxor
      // 262: l2i
      // 263: iadd
      // 264: ldc_w -2004681155
      // 267: i2l
      // 268: ldc_w 978000974
      // 26b: i2l
      // 26c: lxor
      // 26d: l2i
      // 26e: imul
      // 26f: ldc_w 763971758
      // 272: i2l
      // 273: ldc_w -1651206753
      // 276: i2l
      // 277: lxor
      // 278: l2i
      // 279: imul
      // 27a: ldc_w 224643154
      // 27d: iadd
      // 27e: istore 4
      // 280: goto 0f5
      // 283: ldc2_w -1933148497
      // 286: l2i
      // 287: ldc_w -1635921085
      // 28a: ixor
      // 28b: istore 4
      // 28d: iload 4
      // 28f: ldc_w -896849791
      // 292: i2l
      // 293: ldc_w -1257215951
      // 296: i2l
      // 297: lxor
      // 298: l2i
      // 299: invokestatic com/nnpg/aliceclient/access/b/dH.c (II)I
      // 29c: istore 4
      // 29e: goto 134
      // 2a1: ldc2_w -819221276
      // 2a4: l2i
      // 2a5: ldc_w 1225925093
      // 2a8: ixor
      // 2a9: istore 4
      // 2ab: iload 4
      // 2ad: ldc2_w -1855000330
      // 2b0: l2i
      // 2b1: ldc_w -2061536593
      // 2b4: ixor
      // 2b5: invokestatic com/nnpg/aliceclient/access/b/dH.d (II)I
      // 2b8: istore 4
      // 2ba: goto 134
      // 2bd: ldc_w -1042757645
      // 2c0: i2l
      // 2c1: ldc_w -748459489
      // 2c4: i2l
      // 2c5: lxor
      // 2c6: l2i
      // 2c7: istore 4
      // 2c9: iload 4
      // 2cb: ldc_w 1837521450
      // 2ce: i2l
      // 2cf: ldc_w -1171608098
      // 2d2: i2l
      // 2d3: lxor
      // 2d4: l2i
      // 2d5: invokestatic com/nnpg/aliceclient/access/b/dH.e (II)I
      // 2d8: istore 4
      // 2da: goto 134
      // 2dd: ldc2_w -1941004644
      // 2e0: l2i
      // 2e1: ldc_w 992313754
      // 2e4: ixor
      // 2e5: ldc2_w -1541363962
      // 2e8: l2i
      // 2e9: ldc_w 1609593889
      // 2ec: ixor
      // 2ed: iadd
      // 2ee: ldc_w 888266203
      // 2f1: i2l
      // 2f2: ldc_w -409786185
      // 2f5: i2l
      // 2f6: lxor
      // 2f7: l2i
      // 2f8: ixor
      // 2f9: istore 4
      // 2fb: goto 11c
      // try (29 -> 37): 348 null
   }

}
