package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.SmpPlayerBridge;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.Widget;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.render.Color;
import com.nnpg.aliceclient.utils.DamageUtils;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;

public final class ru<T> extends Widget {
   public static final int a = 8;
   private final Supplier<T> b;
   private final Supplier<List<T>> c;
   private final Function<T, String> d;
   private final Consumer<T> e;
   private boolean f;
   private int g;
   private int h = 14;
public ru(Supplier<T> var1, Supplier<List<T>> var2, Function<T, String> var3, Consumer<T> var4) {
      this.b = Objects.requireNonNull(var1, "value");
      this.c = Objects.requireNonNull(var2, "options");
      this.d = Objects.requireNonNull(var3, "name");
      this.e = Objects.requireNonNull(var4, "onPick");
   }

   public boolean a() {
      return this.f;
   }

   public void b(boolean var1) {
      this.f = var1;
      this.g = 0;
   }

   @Override
   public int preferredHeight(GuiTheme var1) {
      int var4 = 2048254448;
      var4 = nE.X(var4, -31503515);

      while (true) {
         switch (var4) {
            case 1153828915:
               ar.a();
               var4 = (1603930762 - 856567743 ^ 115326078)
                     / (13)
                     * (-1369485)
                  + (1728166597);
               break;
            case 1153828916:
               return this.h;
            case 1153828917:
               int var2 = this.c.get().size();
               int var3 = iD.c(this.h, (boolean)((int)297810112L ^ true), var2, 8);
               if (var3 != -2147483648) {
                  var4 = -1028976956;
                  var4 = nE.S(var4, 960214912);
               } else {
                  var4 = Math.max(1461733077, 1871884570) * 427048453
                     + 425440224;
               }

               int var10000;
               int var10001;
               int var10002;
               switch (var4) {
                  case -1746569888:
                  default:
                     return var3;
                  case -1746569887:
                     ow.m(10, 1);
                     return nq.c(-1);
                  case -1746569886:
                     var10000 = this.h;
                     var10001 = 1;
                     if (this.f) {
                        var4 = 803922935;
                        var4 = nE.U(var4, -2144536608);
                     } else {
                        var4 = 1681703732;
                        var4 = nE.T(var4, 1720685208);
                     }

                     switch (var4) {
                        case 1688826400:
                        default:
                           var10002 = Math.min(8, var2);
                           var4 = -820932701;
                           var4 = nE.V(var4, -1664563425);
                           break;
                        case 1688826401:
                           throw null;
                        case 1688826402:
                           var10002 = 0;
                           var4 = -820932701;
                           var4 = nE.W(var4, -1853070393);
                     }
               }

               while (true) {
                  switch (var4) {
                     case -1662252537:
                     default:
                        return var10000 * (var10001 + var10002);
                     case -1662252536:
                        uw.p(
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(1092616192),
                           Float.intBitsToFloat(0),
                           Float.intBitsToFloat(1073741824),
                           1000,
                           (boolean)((int)2042077066L ^ true)
                        );
                        gt.k(0);
                        var4 = 605041312 / 16 / 2
                           ^ 385361555
                           ^ -1550301571;
                  }
               }
            case 1153828918:
            default:
               this.h = var1.rowHeight();
               if (!this.f) {
                  var4 = -1460858815;
                  var4 = nE.R(var4, 1719452549);
               } else {
                  var4 = ((-1438385113) - (-2110176405)) / 13
                     - -1102152664;
               }
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var16 = -1955259384;
      var16 = nE.aE(var16, 2032437435);

      while (true) {
         switch (var16) {
            case -1608130336:
               return (boolean)(0);
            case -1608130335:
               int var6 = (int)((var3 - this.y) / this.h);
               List var7 = this.c.get();
               int var8 = var7.size();
               int var9 = -1;
               if (var6 == 0) {
                  var16 = 65529511;
                  var16 = nE.ab(var16, -279601765);
               } else {
                  var16 = Math.max(1777350712, -1505818000) + (-1045369095);
               }

               while (true) {
                  switch (var16) {
                     case 731981616:
                        if (var8 > 0) {
                           var16 = 195772321;
                           var16 = nE.ae(var16, 318721339);
                        } else {
                           var16 = 1777350712;
                           var16 = nE.ad(var16, 1287594853);
                        }
                        break;
                     case 731981617:
                        int[] var10 = iD.e(this.f, this.g, this.x, this.y, this.width, this.height, this.h, var1, var3, var5, var8, var9);
                        if (var10 != null) {
                           var16 = (-1682661102) + 344723021 + (2061815076);
                        } else {
                           var16 = 953287917;
                           var16 = nE.ag(var16, -2101100021);
                        }

                        while (true) {
                           switch (var16) {
                              case 723876991:
                                 if (var5 == 0) {
                                    var16 = -852257164;
                                    var16 = nE.ay(var16, 513633869);
                                 } else {
                                    var16 = -103478395;
                                    var16 = nE.ax(var16, -1126164454);
                                 }
                                 break;
                              case 723876992:
                                 return (boolean)((int)-1699830429L ^ true);
                              case 723876993:
                                 int var17 = this.g + var6 - (1);
                                 if (this.f) {
                                    var16 = 937158390 + 1306196461 - -1332939286;
                                 } else {
                                    var16 = (-156781577) / (13) / (8)
                                       + (1384610252)
                                       - 394226000
                                       - 1707549897;
                                 }

                                 while (true) {
                                    switch (var16) {
                                       case -718673162:
                                          if (var17 < var7.size()) {
                                             var16 = -819299778 / 11
                                                + (-644191363);
                                          } else {
                                             var16 = (-156781577) / (13) / 8
                                                + (1384610252)
                                                - 394226000
                                                - (1707549897);
                                          }
                                          break;
                                       case -718673161:
                                          this.e.accept((T)var7.get(var17));
                                          this.b((boolean)(0));
                                          var16 = (-156781577) / (13) / 8
                                             + (1384610252)
                                             - 394226000
                                             - (1707549897);
                                          break;
                                       case -718673160:
                                          return (boolean)((int)1694684824L ^ true);
                                       case -718673159:
                                       default:
                                          if (var5 == 0) {
                                             var16 = Math.max(2048440175, 849647415) - (-1527853964);
                                          } else {
                                             var16 = -156781577 / 13 / 8
                                                + (1384610252)
                                                - 394226000
                                                - 1707549897;
                                          }
                                          break;
                                       case -718673158:
                                          GuiDraw.fadeJava(2, Float.intBitsToFloat(0));
                                          kR.a();
                                          var16 = -293829094
                                                + (-234924574)
                                                + 58733937
                                                - -730275826
                                                + 1932753218
                                             ^ 1432402673;
                                          break;
                                       case -718673157:
                                          if (var17 >= 0) {
                                             var16 = -744676402;
                                             var16 = nE.aD(var16, 2076747446);
                                          } else {
                                             var16 = -156781577;
                                             var16 = nE.aC(var16, -409969279);
                                          }
                                    }
                                 }
                              case 723876994:
                                 this.e.accept((T)var7.get((var9 + (1)) % var7.size()));
                                 var16 = (1812494731 + 187901291 ^ 485260770) + (-1085433492);
                                 break;
                              case 723876995:
                              default:
                                 int var11 = var10[0];
                                 int var12 = var10[1];
                                 int var13 = var10[2];
                                 int var14 = var10[3];
                                 int var15 = var10[4];
                                 if (var14 == (1)) {
                                    var16 = Math.max(
                                          1590053613 / 15,
                                          1423051300
                                       )
                                       ^ 1159125535;
                                 } else {
                                    var16 = -1959647831;
                                    var16 = nE.ah(var16, 547955443);
                                 }

                                 int var10000;
                                 label201:
                                 while (true) {
                                    int var60;
                                    label196:
                                    switch (var16) {
                                       case 298111027:
                                          if (var14 == (2)) {
                                             var16 = (1151237873 - 1994224948 ^ 630635612)
                                                - -695016021;
                                          } else {
                                             var16 = Math.max(
                                                   Math.max(-1062344800 - (-1191640459), -1961630784)
                                                      * (-1923812283),
                                                   -228440298
                                                )
                                                + -1300623448;
                                          }
                                          continue;
                                       case 298111028:
                                          this.g = var13;
                                          var16 = (1437642429 + 1560838487 + (714244766))
                                                   / (4)
                                                - 1022713678
                                             ^ -1416012442;
                                          continue;
                                       case 298111029:
                                          if (var15 < var7.size()) {
                                             var16 = -1284248630 / (3) + (726193916);
                                          } else {
                                             var16 = (653361796) / (15)
                                                - (138606441)
                                                - (-1566081651)
                                                + -1172921632;
                                          }
                                          continue;
                                       case 298111030:
                                          this.b((boolean)(0));
                                          var16 = 1437642429;
                                          var16 = nE.an(var16, 2145327204);
                                          continue;
                                       case 298111032:
                                          this.b((boolean)((int)211741893L ^ true));
                                          var16 = 1437642429;
                                          var16 = nE.au(var16, -1683393462);
                                          continue;
                                       case 298111033:
                                          if (var11 != 0) {
                                             var16 = (-1963141927) / 16 + (420807408);
                                          } else {
                                             var16 = (196617243) * 1512720851
                                                + -1069239316
                                                + -1140807920;
                                          }
                                          continue;
                                       case 298111034:
                                          if (var15 >= 0) {
                                             var16 = -1790574217;
                                             var16 = nE.as(var16, -1127802750);
                                          } else {
                                             var16 = 653361796;
                                             var16 = nE.ar(var16, -1945055771);
                                          }
                                          continue;
                                       case 298111035:
                                       default:
                                          if (var12 != 0) {
                                             var16 = -962991263;
                                             var16 = nE.aj(var16, -538111124);
                                          } else {
                                             var16 = 1231117740;
                                             var16 = nE.ai(var16, -934134203);
                                          }

                                          switch (var16) {
                                             case -2040557052:
                                             default:
                                                var60 = 1;
                                                var16 = -395415331;
                                                var16 = nE.ak(var16, -1059297194);
                                                break label196;
                                             case -2040557051:
                                                var60 = 0;
                                                var16 = -395415331;
                                                var16 = nE.al(var16, -930398644);
                                                break label196;
                                             case -2040557050:
                                                return (boolean)kx.v(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("80p03u1oe2set", 32) ^ -9195220207962852899L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("4otchaqfjkshf", 32) ^ 5509469520382292527L),
                                                   1,
                                                   -7,
                                                   -1,
                                                   255
                                                );
                                          }
                                       case 298111036:
                                          if (var7 != null) {
                                             var16 = 214428825;
                                             var16 = nE.aq(var16, 558891746);
                                          } else {
                                             var16 = 653361796;
                                             var16 = nE.ap(var16, 515578730);
                                          }
                                          continue;
                                       case 298111037:
                                          var10000 = 0;
                                          var16 = 201529420 - (1187800170);
                                          break label201;
                                       case 298111038:
                                          var10000 = 1;
                                          var16 = 201529420 - (1187800170);
                                          break label201;
                                       case 298111039:
                                          if (var14 == (3)) {
                                             var16 = Math.max(-111653013, -1274861417) / 7
                                                - (1489504425)
                                                - (-1803565891);
                                          } else {
                                             var16 = 1412048115;
                                             var16 = nE.ao(var16, 1089804271);
                                          }
                                          continue;
                                       case 298111040:
                                          this.e.accept((T)var7.get(var15));
                                          var16 = 653361796 / (15)
                                             - 138606441
                                             - -1566081651
                                             + (-1172921632);
                                          continue;
                                       case 298111041:
                                          iD.j(
                                             (boolean)((int)-1104229178L ^ true),
                                             11,
                                             100,
                                             0,
                                             8,
                                             -1,
                                             3,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("dn6ehbrgarsk4", 32) ^ 7235544481774039684L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8u742k2mn7i98", 32) ^ -5698035801914095320L),
                                             8,
                                             2,
                                             1
                                          );
                                       case 298111031:
                                          if (var12 == 0) {
                                             var16 = -1173188450;
                                             var16 = nE.at(var16, -506394237);
                                          } else {
                                             var16 = (1194426180 + (1141093259) - -2006307966) / (11)
                                                ^ 293982365;
                                          }
                                          continue;
                                       case 298111042:
                                          this.g = var13;
                                          var16 = 1437642429;
                                          var16 = nE.av(var16, 189498802);
                                          continue;
                                    }

                                    while (true) {
                                       switch (var16) {
                                          case 1979149468:
                                             cF.d(
                                                -1,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("2rhebd2goj783", 32) ^ -1299909267179332349L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("8olosoef9td3r", 32) ^ -3722474940493024133L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("cnukk1hrcftbv", 32) ^ -3748520958579182209L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("a5q2b1dq2nc8a", 32) ^ -7126863897748066038L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5sqs2679v7uuk", 32) ^ 7028854793962781652L)
                                             );
                                             var16 = Math.max(
                                                      Math.max(-1631167875, -611644947), 769380577
                                                   )
                                                   * (-662550501)
                                                   / (15)
                                                ^ -663766843;
                                             break;
                                          case 1979149469:
                                          default:
                                             this.b((boolean)var60);
                                             var16 = 1437642429;
                                             var16 = nE.am(var16, 1834784091);
                                             continue label201;
                                       }
                                    }
                                 }

                                 switch (var16) {
                                    case -986270750:
                                    default:
                                       return (boolean)var10000;
                                    case -986270749:
                                       throw null;
                                 }
                              case 723876996:
                                 return (boolean)(1);
                              case 723876997:
                                 if (var6 == 0) {
                                    var16 = ((-571010483) - -864779963)
                                          * 1375070665
                                          / (14)
                                       ^ -715808189;
                                 } else {
                                    var16 = 1488262499;
                                    var16 = nE.aw(var16, -1175162306);
                                 }
                                 break;
                              case 723876998:
                                 if (!this.f) {
                                    var16 = (
                                             660527622
                                                + -1996462474
                                                + 1116576336
                                          )
                                          * 1294483657
                                       ^ 1160462316;
                                 } else {
                                    var16 = 1740511779 - (738783703) + (-1258126);
                                 }

                                 int var10001;
                                 switch (var16) {
                                    case 1000469951:
                                       ol.k(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5qpjtsqar3gai", 32) ^ -2123871744951205550L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("a033mr6bjf2do", 32) ^ 2300344186596460984L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("d0uba4br2q56o", 32) ^ -1186300328443833128L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("dvnhvgceevfo8", 32) ^ 2291839092736900872L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("48rpcj4igsj2f", 32) ^ 319523134829907023L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("d0179vihghl4p", 32) ^ -8061186061716892519L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("ej2l8ofgvcg8l", 32) ^ -2991893443171172075L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("ibd2m5pt012m", 32) ^ 661363603329254486L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("jp40467k48", 32) ^ 696128440094856L),
                                          4
                                       );
                                    case 1000469950:
                                       var10001 = 0;
                                       var16 = (
                                             Math.max(-988496967 - (-125611690), -199315760)
                                                ^ -879058782
                                          )
                                          - 1903273336
                                          - -1306067117;
                                       break;
                                    case 1000469952:
                                    default:
                                       var10001 = 1;
                                       var16 = -988496967;
                                       var16 = nE.az(var16, -1047309659);
                                 }

                                 switch (var16) {
                                    case 468412839:
                                    default:
                                       this.b((boolean)var10001);
                                       var16 = (1812494731 + (187901291) ^ 485260770)
                                          + -1085433492;
                                       continue;
                                    case 468412840:
                                       return FreecamBridge.onScroll(Double.longBitsToDouble(Long.parseUnsignedLong("8of0avb4ktq9p", 32) ^ -3730094319134119623L));
                                 }
                              case 723876999:
                                 if (var5 == (1)) {
                                    var16 = Math.max(80954184, -904778730) ^ 804667328;
                                 } else {
                                    var16 = 1812494731;
                                    var16 = nE.aA(var16, -795947462);
                                 }
                                 break;
                              case 723877000:
                                 if (!var7.isEmpty()) {
                                    var16 = 1192731523;
                                    var16 = nE.aB(var16, -980316406);
                                 } else {
                                    var16 = (1812494731 + 187901291 ^ 485260770)
                                       + (-1085433492);
                                 }
                           }
                        }
                     case 731981619:
                     default:
                        if (var5 == (1)) {
                           var16 = 640669033;
                           var16 = nE.ac(var16, -2037002170);
                        } else {
                           var16 = Math.max(1777350712, -1505818000) + (-1045369095);
                        }
                        break;
                     case 731981620:
                        eK.a();
                     case 731981618:
                        var9 = var7.indexOf(this.b.get());
                        var16 = 1777350712;
                        var16 = nE.af(var16, -1789872876);
                  }
               }
            case -1608130334:
               Friends.get();
               sZ.z();
            case -1608130337:
            default:
               if (!this.isHovered(var1, var3)) {
                  var16 = -2143824278 + (535693946);
               } else {
                  var16 = 1447558888 * -1496221613 ^ 1039345900 ^ -638931659;
               }
               break;
            case -1608130333:
               this.b((boolean)((int)-1233705358L ^ true));
               var16 = -1740904854;
               var16 = nE.aa(var16, -1693983709);
               break;
            case -1608130332:
               if (this.f) {
                  var16 = -239773014;
                  var16 = nE.Z(var16, -1629697205);
               } else {
                  var16 = -1740904854;
                  var16 = nE.Y(var16, -1187099142);
               }
         }
      }
   }

   public boolean c(double var1, double var3, double var5) {
      int var11 = 4198902;
      var11 = nE.bu(var11, -1900959676);

      while (true) {
         switch (var11) {
            case -223970351:
               List var7 = this.c.get();
               int var8 = var7.size();
               int var9 = iD.d(this.g, var5, var8, 8);
               if (var9 != -2147483648) {
                  var11 = -731208605;
                  var11 = nE.bt(var11, -957411546);
               } else {
                  var11 = 228462337;
                  var11 = nE.bs(var11, 242714830);
               }

               switch (var11) {
                  case -1915040701:
                  default:
                     this.g = var9;
                     return (boolean)(1);
                  case -1915040700:
                     int var10 = Math.max(0, var8 - 8);
                     this.g = Math.max(0, Math.min(var10, this.g - (int)Math.signum(var5)));
                     return (boolean)(1);
                  case -1915040699:
                     throw null;
               }
            case -223970350:
               return (boolean)((int)133318285L ^ true);
            case -223970349:
            default:
               if (this.f) {
                  var11 = Math.max(
                        Math.max(1101461454 - -175923500, -171168441), -1289891822
                     )
                     + (-1605248290)
                     + (103892988);
               } else {
                  var11 = -255459938
                     - -210145727
                     + -461627055
                     + (282970916);
               }
               break;
            case -223970348:
               if (!this.isHovered(var1, var3)) {
                  var11 = -255459938
                     - (-210145727)
                     + (-461627055)
                     + (282970916);
               } else {
                  var11 = -1241549199;
                  var11 = nE.br(var11, 1567708412);
               }
               break;
            case -223970347:
               ly.F(Double.longBitsToDouble(Long.parseUnsignedLong("b0864qav8d9be", 32) ^ -1143697895933434514L));
               return (boolean)ev.f(
                  (boolean)((int)716063472L ^ true),
                  -1,
                  -3,
                  Double.longBitsToDouble(Long.parseUnsignedLong("1duloi07e6n4", 32) ^ 4559848187681512164L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("c2b55t6n9nqvj", 32) ^ -82008270124094477L),
                  12
               );
         }
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var10 = -1429585999;
      var10 = nE.M(var10, 1400776323);

      while (true) {
         switch (var10) {
            case -1513804768:
            default:
               int var5 = var4.rowHeight();
               int var6 = var4.controlRadius();
               List var7 = this.c.get();
               int var8 = var7.size();
               int[] var9 = iD.f(this.f, this.g, this.x, this.y, this.width, var5, UiFont.lineHeight(), var2, var3, var8, 8);
               if (var9 != null) {
                  var10 = 305692849;
                  var10 = nE.L(var10, 114787750);
               } else {
                  var10 = 330693013;
                  var10 = nE.K(var10, -571151614);
               }

               switch (var10) {
                  case -12110395:
                     throw null;
                  case -12110394:
                     this.e(var1, var2, var3, var4, var5, var6, var7);
                     return;
                  case -12110393:
                  default:
                     this.d(var1, var2, var3, var4, var5, var6, var7, var9);
                     return;
               }
            case -1513804767:
               kk.k(Double.longBitsToDouble(Long.parseUnsignedLong("7gios61chiv16", 32) ^ 8668052901783501862L));
               var10 = 1561542882;
               var10 = nE.J(var10, 1311467661);
         }
      }
   }

   private void d(DrawContext var1, int var2, int var3, GuiTheme var4, int var5, int var6, List<T> var7, int[] var8) {
      int var16;
      int var17;
      int var18;
      int var19;
      int var20;
      label186: {
         label188: {
            int var10;
            int var36;
            int var10000;
            var36 = (1353246424 + 269747021) / (12) ^ 1935686383;
            label142:
            switch (var36) {
               case 2070906050:
               default:
                  int var9 = var8[0];
                  var10 = var8[1];
                  if (var8[2] != 0) {
                     var36 = -38861298 * 1916428079 - (-492367245);
                  } else {
                     var36 = 2048757995;
                     var36 = nE.l(var36, 555370430);
                  }

                  switch (var36) {
                     case 1055276062:
                        var10000 = 0;
                        var36 = Math.max(-1981057235, -1041262260) - (51539635);
                        break label142;
                     case 1055276063:
                     default:
                        var10000 = 1;
                        var36 = -1981057235;
                        var36 = nE.m(var36, 1270154916);
                        break label142;
                     case 1055276064:
                  }
               case 2070906051:
                  break label188;
            }

            label183:
            while (true) {
               switch (var36) {
                  case -1092801896:
                     cg.n(
                        -1,
                        false,
                        Double.longBitsToDouble(Long.parseUnsignedLong("82glcpk21905i", 32) ^ 4709266356906000562L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("9on75lrt9c54g", 32) ^ -7179611166244203376L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("br0r3s4v08ica", 32) ^ 176594629456841098L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1dhk0thuuof47", 32) ^ 2969702757510691975L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3ft7pg426lu0d", 32) ^ -8641007452496922611L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7secg57o03s09", 32) ^ 9095459432246145033L)
                     );
                     var36 = Math.max(
                           Math.max(534206295 / 10, 1140375876) * 94773435, 852061963
                        )
                        + (717318755);
                     break;
                  case -1092801895:
                  default:
                     int var11 = var10000;
                     int var12 = var8[3];
                     int var13 = var8[4];
                     int var14 = var8[5];
                     int var15 = var8[6];
                     var16 = var8[7];
                     var17 = var8[8];
                     var18 = var8[9];
                     var19 = var8[10];
                     var20 = var8[11];
                     if (this.f) {
                        var36 = -1196579980;
                        var36 = nE.o(var36, -1588395205);
                     } else {
                        var36 = 596214962;
                        var36 = nE.n(var36, -114357333);
                     }

                     while (true) {
                        switch (var36) {
                           case -313183745:
                              int var10001 = this.x;
                              int var10002 = this.y;
                              int var10003 = this.width;
                              if (this.f) {
                                 var36 = -1469822527;
                                 var36 = nE.t(var36, 818051235);
                              } else {
                                 var36 = 163367639;
                                 var36 = nE.s(var36, 932852515);
                              }

                              int var10006;
                              label171:
                              while (true) {
                                 switch (var36) {
                                    case -939483453:
                                    default:
                                       var10006 = var4.accent();
                                       var36 = -367633190;
                                       var36 = nE.u(var36, -885942841);
                                       break label171;
                                    case -939483452:
                                       wa.c(Long.parseUnsignedLong("epoup7uqmk5kj", 32) ^ -1377018193395444078L);
                                       var36 = -1543931354 / (8) ^ 197906936;
                                       break;
                                    case -939483451:
                                       var10006 = var4.border();
                                       var36 = (
                                             -367633190
                                                ^ -1017199895
                                                ^ 308869407
                                                ^ -1423557749
                                          )
                                          - (-1227755832);
                                       break label171;
                                 }
                              }

                              Object var22;
                              int var23;
                              int var24;
                              switch (var36) {
                                 case -650875424:
                                    bp.h(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1e4p9v1e3qk06", 32) ^ 6278908452160753670L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("57temi56h5f2i", 32) ^ -1439508586323329966L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6fhi6og6cqb7q", 32) ^ 2866056020710206714L),
                                       2
                                    );
                                    pc.h(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("3fernnljkq7pd", 32) ^ -602506269771882707L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("b8mte03n6otci", 32) ^ -8382414962396727918L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8ea6iqe89rsjg", 32) ^ -4095792054987263376L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("b25i45fjji39h", 32) ^ -1058552432055218895L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("bvoojp7duuuif", 32) ^ -4619827035052737969L),
                                       -3.0
                                    );
                                 case -650875425:
                                 default:
                                    GuiDraw.roundedBorder(var1, var10001, var10002, var10003, var10, var6, var10006);
                                    String var21 = GuiDraw.ellipsize(this.g(this.b.get()), var13);
                                    UiFont.draw(var1, var21, this.x + 5, var12, var4.text(), (boolean)((int)-943672010L ^ true));
                                    boolean var73 = this.f;
                                    if (this.f) {
                                       var36 = 2106061749;
                                       var36 = nE.v(var36, -858932419);
                                    } else {
                                       var36 = (-19681936) * 1801832213 + -1512894997;
                                    }

                                    int var10004;
                                    switch (var36) {
                                       case 1446139929:
                                       default:
                                          var10004 = var4.accent();
                                          var36 = 759360626;
                                          var36 = nE.w(var36, 966597714);
                                          break;
                                       case 1446139930:
                                          throw null;
                                       case 1446139931:
                                          var10004 = var4.textMuted();
                                          var36 = 759360626 ^ 1216063969 ^ -1135070100;
                                    }

                                    switch (var36) {
                                       case -647925250:
                                          pc.l(
                                             Float.intBitsToFloat(1092616192),
                                             Float.intBitsToFloat(-1090519040),
                                             Float.intBitsToFloat(1073741824),
                                             Float.intBitsToFloat(-1090519040)
                                          );
                                          SmpPlayerBridge.ownSkin();
                                       case -647925249:
                                       default:
                                          f(var1, var14, var15, var73, var10004);
                                          if (!this.f) {
                                             var36 = Math.max(
                                                   Math.max((-55951140) / (5), 1048883508)
                                                      - (1495587638),
                                                   462261570
                                                )
                                                + (-253804320);
                                          } else {
                                             var36 = -779732302;
                                             var36 = nE.x(var36, -2099936325);
                                          }

                                          switch (var36) {
                                             case 208457248:
                                                an.a();
                                             case 208457250:
                                             default:
                                                return;
                                             case 208457249:
                                                var22 = this.b.get();
                                                var23 = (var8.length - 12) / 4;
                                                var24 = 0;
                                                var36 = Math.max(-37254271 * 580366261, 508237186)
                                                   + (-1711960457);
                                          }
                                    }
                              }

                              label167:
                              while (true) {
                                 int var25;
                                 int var26;
                                 int var27;
                                 switch (var36) {
                                    case -612409430:
                                       ev.d(
                                          (boolean)(1),
                                          5,
                                          0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("6i5vp2hmkdrbj", 32) ^ -2961124363844784781L),
                                          2,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("b1196705j6gkg", 32) ^ -1115443310556396912L),
                                          -2
                                       );
                                    case -612409429:
                                       break label186;
                                    case -612409428:
                                    default:
                                       if (var24 < var23) {
                                          var36 = -1927475940 * (-911793097) / (8)
                                             - -473911662
                                             - (1053501922);
                                       } else {
                                          var36 = Math.max(511812819, -425420860) - (1124222248);
                                       }
                                       continue;
                                    case -612409427:
                                       var25 = (12) + var24 * (4);
                                       var26 = var8[var25];
                                       var27 = var8[var25 + (1)];
                                       if (var8[var25 + 2] != 0) {
                                          var36 = (
                                                (-1304893271) * (-1677885229) * 1497585911
                                                   ^ -1395713170
                                             )
                                             + (664701871);
                                       } else {
                                          var36 = (-1167667412) - -529805963 + -1810286548;
                                       }

                                       switch (var36) {
                                          case 1846819297:
                                             throw null;
                                          case 1846819298:
                                          default:
                                             var10000 = 1;
                                             var36 = 1658227032;
                                             var36 = nE.y(var36, -1816976778);
                                             break;
                                          case 1846819299:
                                             var10000 = 0;
                                             var36 = 1658227032;
                                             var36 = nE.z(var36, -302910756);
                                       }
                                 }

                                 while (true) {
                                    switch (var36) {
                                       case 425760327:
                                          vS.a();
                                          uz.m(1, -1);
                                          var36 = (-1563826730 + (1697063960))
                                                * -1348342445
                                             - -372707321;
                                          break;
                                       case 425760328:
                                       default:
                                          int var28 = var10000;
                                          int var29 = var8[var25 + 3];
                                          if (var7 == null) {
                                             var36 = 511812819;
                                             var36 = nE.A(var36, 734424669);
                                             continue label167;
                                          } else {
                                             var36 = 2096453416;
                                             var36 = nE.B(var36, -2074817240);

                                             while (true) {
                                                switch (var36) {
                                                   case -896844071:
                                                      if (var26 >= var7.size()) {
                                                         var36 = 410628388
                                                            - (1167162615)
                                                            - 140309840;
                                                      } else {
                                                         var36 = 1506845399;
                                                         var36 = nE.D(var36, -1868403427);
                                                      }
                                                      break;
                                                   case -896844070:
                                                      gt.t(11);
                                                   case -896844069:
                                                      Object var30 = var7.get(var26);
                                                      if (var28 != 0) {
                                                         var36 = -370891090;
                                                         var36 = nE.F(var36, -440855968);
                                                      } else {
                                                         var36 = 497919328
                                                            - -327182481
                                                            - -1988780709;
                                                      }

                                                      while (true) {
                                                         switch (var36) {
                                                            case -1481084781:
                                                               var10000 = var4.text();
                                                               var36 = 702092041;
                                                               var36 = nE.I(var36, -412442395);
                                                               break;
                                                            case -1481084780:
                                                               break label183;
                                                            case -1481084779:
                                                            default:
                                                               GuiDraw.roundedRect(
                                                                  var1,
                                                                  this.x + 2,
                                                                  var27 + (1),
                                                                  this.width - 4,
                                                                  var5 - (2),
                                                                  var6,
                                                                  GuiDraw.mix(
                                                                     var4.windowBackground(), var4.text(), Float.intBitsToFloat(1039516303)
                                                                  )
                                                               );
                                                               var36 = 497919328;
                                                               var36 = nE.G(var36, -1120219553);
                                                               continue;
                                                            case -1481084778:
                                                               if (Objects.equals(var30, var22)) {
                                                                  var36 = 503463877;
                                                                  var36 = nE.H(var36, -1309838766);
                                                               } else {
                                                                  var36 = 1373182347 + (-2004968972)
                                                                     ^ -1743578968
                                                                     ^ -436413628;
                                                               }
                                                               continue;
                                                            case -1481084777:
                                                               var10000 = var4.accent();
                                                               var36 = Math.max(
                                                                     1441156407
                                                                        - (-1553422415),
                                                                     -92035978
                                                                  )
                                                                  - 852382800;
                                                         }

                                                         switch (var36) {
                                                            case -944418778:
                                                            default:
                                                               int var31 = var10000;
                                                               UiFont.draw(
                                                                  var1,
                                                                  GuiDraw.ellipsize(
                                                                     this.g((T)var30),
                                                                     Math.max(0, this.width - (14))
                                                                  ),
                                                                  this.x + 6,
                                                                  var29,
                                                                  var31,
                                                                  (boolean)(0)
                                                               );
                                                               var24++;
                                                               var36 = Math.max((-37254271) * (580366261), 508237186)
                                                                  + (-1711960457);
                                                               continue label167;
                                                            case -944418777:
                                                               return;
                                                         }
                                                      }
                                                   case -896844068:
                                                   default:
                                                      if (var26 < 0) {
                                                         var36 = Math.max(511812819, -425420860) - 1124222248;
                                                         continue label167;
                                                      }

                                                      var36 = 276857312;
                                                      var36 = nE.C(var36, -934835533);
                                                      break;
                                                   case -896844067:
                                                      var36 = 511812819;
                                                      var36 = nE.E(var36, -1508673451);
                                                      continue label167;
                                                }
                                             }
                                          }
                                    }
                                 }
                              }
                           case -313183744:
                              GuiDraw.roundedRect(var1, this.x, this.y, this.width, var5, var6, var4.surface());
                              if (var11 != 0) {
                                 var36 = 681452946;
                                 var36 = nE.q(var36, -113130455);
                              } else {
                                 var36 = Math.max(
                                       1880502291
                                          * (797690135)
                                          * (-1917132241),
                                       62677244
                                    )
                                    ^ -689709372;
                              }
                              break;
                           case -313183743:
                           default:
                              GuiDraw.shadow(var1, this.x, this.y, this.width, var10, var6, Float.intBitsToFloat(1058642330));
                              GuiDraw.roundedRect(var1, this.x, this.y, this.width, var10, var6, var4.windowBackground());
                              var36 = 596214962;
                              var36 = nE.p(var36, -1345554422);
                              break;
                           case -313183742:
                              AutoTotemContract.ownsPriority();
                              bi.c(7);
                           case -313183746:
                              GuiDraw.roundedRect(var1, this.x, this.y, this.width, var5, var6, var4.rowHover());
                              var36 = 1945409037;
                              var36 = nE.r(var36, 996346207);
                        }
                     }
               }
            }
         }

         Color.clamp(10);
         gn.i(1);
         return;
      }

      GuiDraw.scrollbar(var1, var16, var17, var18, var19, var20, GuiDraw.fade(var4.text(), Float.intBitsToFloat(1048576000)));
   }

   private void e(DrawContext var1, int var2, int var3, GuiTheme var4, int var5, int var6, List<T> var7) {
      int var20 = Math.max(-395057382, 383175205) ^ 932058933;

      int var10000;
      label230:
      while (true) {
         switch (var20) {
            case 559471886:
               ZoomBridge.fov(Float.intBitsToFloat(1073741824));
            case 559471889:
               var10000 = Math.min(8, var7.size());
               var20 = -59430735;
               var20 = nE.aL(var20, 1373138729);
               break label230;
            case 559471887:
               var10000 = 0;
               var20 = -59430735;
               var20 = nE.aM(var20, 1045796894);
               break label230;
            case 559471888:
            default:
               if (this.f) {
                  var20 = -1211766907;
                  var20 = nE.aK(var20, -992343821);
               } else {
                  var20 = 580726290;
                  var20 = nE.aJ(var20, -568630224);
               }
         }
      }

      int var8;
      int var9;
      switch (var20) {
         case 1109840115:
         default:
            var8 = var10000;
            var9 = var5 * (1 + var8);
            if (var2 >= this.x) {
               var20 = -1635436771 + -1053560220;
            } else {
               var20 = 892845270;
               var20 = nE.aN(var20, 1677491297);
            }
            break;
         case 1109840116:
            aB.c(
               -1,
               1,
               255,
               -1,
               2,
               0
            );
            bB.n(-1, 2);
            return;
      }

      while (true) {
         switch (var20) {
            case 1605970303:
               if (var3 < this.y + var5) {
                  var20 = 1758795101;
                  var20 = nE.aQ(var20, -209157839);
               } else {
                  var20 = 892845270;
                  var20 = nE.aP(var20, 1236700736);
               }
               continue;
            case 1605970304:
               var10000 = 0;
               var20 = 389577773;
               var20 = nE.aR(var20, -1376342868);
               break;
            case 1605970305:
            default:
               if (var2 < this.x + this.width) {
                  var20 = (-706759585) * (1066003865) - 1959564867;
               } else {
                  var20 = 892845270;
                  var20 = nE.aO(var20, -1303265583);
               }
               continue;
            case 1605970306:
               throw null;
            case 1605970307:
               var10000 = 1;
               var20 = ((389577773) + (549553611) ^ -1629163810) + -2136304677;
               break;
            case 1605970308:
               if (var3 >= this.y) {
                  var20 = ((1070392657) * 2116218293 ^ -1205159202) - 1192066076;
               } else {
                  var20 = (892845270 + -434466423) / 14
                     - (550449155)
                     - (-1035263734)
                     - -1088414379;
               }
               continue;
         }

         while (true) {
            switch (var20) {
               case 701072129:
               default:
                  int var10 = var10000;
                  if (this.f) {
                     var20 = -1525583997;
                     var20 = nE.aT(var20, 749222973);
                  } else {
                     var20 = -871980384;
                     var20 = nE.aS(var20, 336252385);
                  }

                  while (true) {
                     switch (var20) {
                        case -1606235709:
                           GuiDraw.roundedRect(var1, this.x, this.y, this.width, var5, var6, var4.surface());
                           if (var10 != 0) {
                              var20 = 1886729539;
                              var20 = nE.aW(var20, 1085388523);
                           } else {
                              var20 = 1830157576;
                              var20 = nE.aV(var20, 1048010394);
                           }
                           break;
                        case -1606235708:
                           GuiDraw.roundedRect(var1, this.x, this.y, this.width, var5, var6, var4.rowHover());
                           var20 = Math.max(1830157576, 1615105599)
                                 - (-1218649493)
                                 - (276369005)
                              ^ 84067829;
                           break;
                        case -1606235707:
                           int var10001 = this.x;
                           int var10002 = this.y;
                           int var10003 = this.width;
                           if (this.f) {
                              var20 = 1854592358 / 5 / (5) + -388771444;
                           } else {
                              var20 = Math.max(589695579 * 2085316865 / 14, 482475838)
                                 - (797063587);
                           }

                           int var10006;
                           label210:
                           while (true) {
                              switch (var20) {
                                 case -314587751:
                                    iz.m(Double.longBitsToDouble(Long.parseUnsignedLong("3sga4b1h2lcbl", 32) ^ 121953811310489973L), 0);
                                    var20 = 309509036;
                                    var20 = nE.aF(var20, 1378150459);
                                    break;
                                 case -314587750:
                                 default:
                                    var10006 = var4.accent();
                                    var20 = 2076031293;
                                    var20 = nE.aX(var20, 961009644);
                                    break label210;
                                 case -314587749:
                                    var10006 = var4.border();
                                    var20 = ((2076031293) + 1454459893) / (14)
                                       + (2024366299)
                                       - 980933445;
                                    break label210;
                              }
                           }

                           while (true) {
                              switch (var20) {
                                 case 988827417:
                                    oh.g(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("pmu5i0b5aqtj", 32) ^ 5538237389422816179L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("eoanarfen020v", 32) ^ -3185475556377360353L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("cbd933o4gf0k4", 32) ^ -8822231583134612860L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("5bco7d270k8tm", 32) ^ 7661475536728368054L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("9lcs1uqrfacsg", 32) ^ 2689636299101778832L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("16apbe03kjolu", 32) ^ 1381245470877803198L)
                                    );
                                    var20 = (-1116196017) * 2134436819 - 123162635;
                                    break;
                                 case 988827418:
                                 default:
                                    GuiDraw.roundedBorder(var1, var10001, var10002, var10003, var9, var6, var10006);
                                    int var11 = this.y + (var5 - UiFont.lineHeight()) / (2) + (1);
                                    String var12 = GuiDraw.ellipsize(
                                       this.g(this.b.get()),
                                       Math.max(
                                          0, this.width - (5) - 12
                                       )
                                    );
                                    UiFont.draw(var1, var12, this.x + 5, var11, var4.text(), (boolean)((int)-1434389307L ^ true));
                                    var10001 = this.x + this.width - 7;
                                    var10002 = this.y + var5 / (2);
                                    boolean var79 = this.f;
                                    if (this.f) {
                                       var20 = Math.max(
                                                1343890375 * -1651092511 ^ 1067888081,
                                                1833420888
                                             )
                                             / (11)
                                          - (768347057);
                                    } else {
                                       var20 = -1392355382;
                                       var20 = nE.aY(var20, 1367171767);
                                    }

                                    int var10004;
                                    switch (var20) {
                                       case -601672431:
                                       default:
                                          var10004 = var4.accent();
                                          var20 = 1723617042;
                                          var20 = nE.aZ(var20, -673023374);
                                          break;
                                       case -601672429:
                                          pq.q(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("edau5182q2saa", 32) ^ -6436834595561180854L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9k17f5iqfmib3", 32) ^ -2711748425313203869L),
                                             -11.0
                                          );
                                       case -601672430:
                                          var10004 = var4.textMuted();
                                          var20 = 1723617042;
                                          var20 = nE.ba(var20, 1543309030);
                                    }

                                    switch (var20) {
                                       case -1784928408:
                                          qL.a();
                                          iu.S(Long.parseUnsignedLong("ejrs1omv5q629", 32) ^ 1589909457136183222L);
                                       case -1784928407:
                                       default:
                                          f(var1, var10001, var10002, var79, var10004);
                                          if (!this.f) {
                                             var20 = -940575851;
                                             var20 = nE.bb(var20, 976319091);
                                          } else {
                                             var20 = Math.max(-828659912, -1108931499) - (1372056436);
                                          }
                                    }

                                    while (true) {
                                       switch (var20) {
                                          case 2094250947:
                                             gn.g(0);
                                             var20 = 1653526575 * -278756259 + (-608011905);
                                             break;
                                          case 2094250948:
                                             Object var13 = this.b.get();
                                             int var14 = 0;
                                             var20 = -547074132;
                                             var20 = nE.bc(var20, -1750671140);

                                             label193:
                                             while (true) {
                                                int var16;
                                                Object var17;
                                                label175:
                                                switch (var20) {
                                                   case -1092907413:
                                                      it.a();
                                                      nq.m(
                                                         Long.parseUnsignedLong("eg6apclngla1e", 32) ^ -1722247090302965714L,
                                                         Long.parseUnsignedLong("35vostf1t6ae0", 32) ^ 3674687619885902274L,
                                                         31
                                                      );
                                                      return;
                                                   case -1092907412:
                                                      int var15 = this.g + var14;
                                                      if (var15 >= var7.size()) {
                                                         var20 = 1110813495;
                                                         var20 = nE.bf(var20, -1797552003);
                                                      } else {
                                                         var20 = Math.max(-1541330152, -1320697059)
                                                            - 967621543
                                                            + 1870886645
                                                            - 411926814;
                                                      }

                                                      switch (var20) {
                                                         case -829358772:
                                                            iu.F(Long.parseUnsignedLong("jckq4m7t72j6", 32) ^ 698790378313321060L);
                                                            ul.e(3, 1, -1);
                                                         case -829358773:
                                                         default:
                                                            var20 = 1253399199;
                                                            var20 = nE.bg(var20, -1632889127);
                                                            continue;
                                                         case -829358771:
                                                            var16 = this.y + var5 * (var14 + (1));
                                                            var17 = var7.get(var15);
                                                            if (var2 >= this.x) {
                                                               var20 = ((245911289) + (1423179908))
                                                                     / 10
                                                                     * 870235963
                                                                  - (-1656024439);
                                                            } else {
                                                               var20 = -1081698197;
                                                               var20 = nE.bh(var20, -1527427515);
                                                            }
                                                            break label175;
                                                      }
                                                   case -1092907411:
                                                      GuiDraw.scrollbar(
                                                         var1,
                                                         this.x + this.width - 4,
                                                         this.y + var5,
                                                         var5 * var8,
                                                         var7.size() * var5,
                                                         this.g * var5,
                                                         GuiDraw.fade(var4.text(), Float.intBitsToFloat(1048576000))
                                                      );
                                                      return;
                                                   case -1092907410:
                                                   default:
                                                      if (var14 < var8) {
                                                         var20 = 2102101468;
                                                         var20 = nE.be(var20, 481244747);
                                                      } else {
                                                         var20 = 1253399199;
                                                         var20 = nE.bd(var20, 1527890611);
                                                      }
                                                      continue;
                                                }

                                                label190:
                                                while (true) {
                                                   switch (var20) {
                                                      case 1695053433:
                                                         throw null;
                                                      case 1695053434:
                                                         var10000 = 0;
                                                         var20 = 1767799177;
                                                         var20 = nE.bm(var20, -1246934059);
                                                         break label190;
                                                      case 1695053435:
                                                         if (var3 < var16 + var5) {
                                                            var20 = (-1755983905)
                                                               - -1575295680
                                                               - 754907651
                                                               - 1664317982;
                                                         } else {
                                                            var20 = -1081698197;
                                                            var20 = nE.bk(var20, -1666031051);
                                                         }
                                                         break;
                                                      case 1695053436:
                                                      default:
                                                         if (var2 < this.x + this.width) {
                                                            var20 = 1989537205 / (9) * -1259090163
                                                               ^ 1817724968;
                                                         } else {
                                                            var20 = -1081698197;
                                                            var20 = nE.bi(var20, -1522871911);
                                                         }
                                                         break;
                                                      case 1695053437:
                                                         if (var3 >= var16) {
                                                            var20 = 238205136;
                                                            var20 = nE.bj(var20, 1520685833);
                                                         } else {
                                                            var20 = (
                                                                  -1081698197 * -1048655441
                                                                     ^ 1312426398
                                                                     ^ -1431673832
                                                               )
                                                               + (-1237312297);
                                                         }
                                                         break;
                                                      case 1695053438:
                                                         var10000 = 1;
                                                         var20 = 1767799177;
                                                         var20 = nE.bl(var20, 1716986292);
                                                         break label190;
                                                   }
                                                }

                                                switch (var20) {
                                                   case 943019766:
                                                   default:
                                                      int var18 = var10000;
                                                      if (var18 != 0) {
                                                         var20 = -930826600;
                                                         var20 = nE.bo(var20, 1528843389);
                                                      } else {
                                                         var20 = 2137910925;
                                                         var20 = nE.bn(var20, 182830747);
                                                      }
                                                      break;
                                                   case 943019767:
                                                      throw null;
                                                }

                                                label184:
                                                while (true) {
                                                   switch (var20) {
                                                      case -221532969:
                                                         throw null;
                                                      case -221532968:
                                                         var10000 = var4.text();
                                                         var20 = -1692855641;
                                                         var20 = nE.aI(var20, -664516164);
                                                         break label184;
                                                      case -221532967:
                                                         var10000 = var4.accent();
                                                         var20 = -1692855641;
                                                         var20 = nE.aH(var20, -209655602);
                                                         break label184;
                                                      case -221532966:
                                                      default:
                                                         GuiDraw.roundedRect(
                                                            var1,
                                                            this.x + 2,
                                                            var16 + 1,
                                                            this.width - 4,
                                                            var5 - 2,
                                                            var6,
                                                            GuiDraw.mix(
                                                               var4.windowBackground(), var4.text(), Float.intBitsToFloat(1039516303)
                                                            )
                                                         );
                                                         var20 = 2137910925;
                                                         var20 = nE.bp(var20, -1457145410);
                                                         break;
                                                      case -221532965:
                                                         if (Objects.equals(var17, var13)) {
                                                            var20 = -731040783 / (10) - (148428889);
                                                         } else {
                                                            var20 = 314313501;
                                                            var20 = nE.bq(var20, 2040313751);
                                                         }
                                                   }
                                                }

                                                while (true) {
                                                   switch (var20) {
                                                      case 363504067:
                                                      default:
                                                         int var19 = var10000;
                                                         UiFont.draw(
                                                            var1,
                                                            GuiDraw.ellipsize(
                                                               this.g((T)var17),
                                                               Math.max(0, this.width - (14))
                                                            ),
                                                            this.x + (6),
                                                            var16
                                                               + (var5 - UiFont.lineHeight()) / (2)
                                                               + (1),
                                                            var19,
                                                            (boolean)((int)1548125038L ^ true)
                                                         );
                                                         var14++;
                                                         var20 = Math.max(-547074132, -2045489206)
                                                            - 545833278;
                                                         continue label193;
                                                      case 363504068:
                                                         aG.g(
                                                            Long.parseUnsignedLong("cj63tc1ctllso", 32) ^ -3920245622848170086L,
                                                            Long.parseUnsignedLong("303qead0mpn42", 32) ^ -3463072757958106245L
                                                         );
                                                         var20 = 1560037674;
                                                         var20 = nE.aG(var20, -145771520);
                                                   }
                                                }
                                             }
                                          case 2094250949:
                                          default:
                                             return;
                                       }
                                    }
                              }
                           }
                        case -1606235706:
                        default:
                           GuiDraw.shadow(var1, this.x, this.y, this.width, var9, var6, Float.intBitsToFloat(1058642330));
                           GuiDraw.roundedRect(var1, this.x, this.y, this.width, var9, var6, var4.windowBackground());
                           var20 = -871980384;
                           var20 = nE.aU(var20, 103195162);
                           break;
                        case -1606235705:
                           vS.t(
                              (boolean)(0),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6icuip4tclrig", 32) ^ 2984429464803012176L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8sthev1ltq42r", 32) ^ -8181300028575510437L)
                           );
                           GrimCombatCoordinator.claimEmergencyExternalInventoryEpoch();
                           return;
                     }
                  }
               case 701072130:
                  ab.a();
                  var20 = Math.max(
                        Math.max(-412260943 ^ -122323805, 1290712974),
                        -666260938
                     )
                     - 390217996;
            }
         }
      }
   }

   private static void f(DrawContext var0, int var1, int var2, boolean var3, int var4) {
      int var8 = Math.max(126691877, -824798053) ^ 917459253 ^ -256906204;
      int[] var5;
      switch (var8) {
         case -1047685325:
            ol.q(
               Double.longBitsToDouble(Long.parseUnsignedLong("42m1d3mqfpm40", 32) ^ 4708563016029624448L),
               Double.longBitsToDouble(Long.parseUnsignedLong("mc2359o3i33", 32) ^ 4587340740740368483L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fgiee09iq8688", 32) ^ -5167372587740423928L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c9f99dj24luoj", 32) ^ -4270211324550907117L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dbbvm8nakje24", 32) ^ 7665115870599428164L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f1jc75f0vhtd1", 32) ^ -3518007111898827359L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6cbmh46ote158", 32) ^ 2741233265856152744L),
               Double.longBitsToDouble(Long.parseUnsignedLong("aqm3g5e905oin", 32) ^ 1344447821205660247L),
               Double.longBitsToDouble(Long.parseUnsignedLong("e25q0l4kgpgge", 32) ^ 6838505654467740174L)
            );
            return;
         case -1047685324:
         default:
            var5 = iD.g(var1, var2, var3);
            if (var5 != null) {
               var8 = 422380842;
               var8 = nE.a(var8, -346040519);
            } else {
               var8 = ((1724123874) + 1452532181 - (-782697653)) / 15
                  ^ -2106124161;
            }
      }

      while (true) {
         int var6;
         switch (var8) {
            case 2094891230:
               var6 = 0;
               var8 = -1065240672;
               var8 = nE.e(var8, 2002164915);
               break;
            case 2094891231:
               var6 = 0;
               var8 = -2041894942;
               var8 = nE.c(var8, -21425871);
               break;
            case 2094891232:
            default:
               if (var5.length == 12) {
                  var8 = (-2057014840 * -1223048383 + -2029671141 ^ 607142699)
                     - 1538009833;
               } else {
                  var8 = 1724123874;
                  var8 = nE.b(var8, -903057864);
               }
               continue;
            case 2094891233:
               return;
         }

         while (true) {
            int var10000;
            switch (var8) {
               case 936214052:
               default:
                  if (var6 < 3) {
                     var8 = 1492442004;
                     var8 = nE.d(var8, 142259552);
                  } else {
                     var8 = (744792191) + (696489658) ^ 1646610718;
                  }
                  continue;
               case 936214053:
                  var10000 = var2 + 1 - var6;
                  var8 = Math.max(-890290693, -255734860)
                        - (1718767492)
                        - -531374793
                     ^ -619063450;
                  break;
               case 936214054:
                  int var7 = var6 * (4);
                  var0.fill(
                     var5[var7],
                     var5[var7 + 1],
                     var5[var7 + 2],
                     var5[var7 + (3)],
                     var4
                  );
                  var6++;
                  var8 = -2041894942 + (-793444373) - (523413929);
                  continue;
               case 936214055:
                  return;
               case 936214056:
                  return;
               case 936214057:
                  uL.r(
                     6,
                     2,
                     -1,
                     1,
                     11,
                     Float.intBitsToFloat(0),
                     Float.intBitsToFloat(1065353216)
                  );
                  var8 = 863834357 - (1389954224) ^ -701194618;
                  continue;
               case 936214058:
                  if (var3) {
                     var8 = 983797017;
                     var8 = nE.i(var8, -1978331867);
                  } else {
                     var8 = -689337875;
                     var8 = nE.h(var8, 1228080733);
                  }
                  continue;
               case 936214059:
                  if (var6 < (3)) {
                     var8 = 308029970;
                     var8 = nE.g(var8, 33916498);
                  } else {
                     var8 = 1485663890;
                     var8 = nE.f(var8, 808654248);
                  }
                  continue;
               case 936214060:
                  var10000 = var2 - 1 + var6;
                  var8 = -890290693;
                  var8 = nE.j(var8, 34018509);
            }

            switch (var8) {
               case 1927432607:
               default:
                  int var9 = var10000;
                  var0.fill(
                     var1 - (2) + var6,
                     var9,
                     var1 + 3 - var6,
                     var9 + (1),
                     var4
                  );
                  var6++;
                  var8 = -1065240672;
                  var8 = nE.k(var8, 514262421);
                  break;
               case 1927432608:
                  p.a();
                  DamageUtils.Model.values();
                  return;
            }
         }
      }
   }

   private String g(T var1) {
      int var2 = Math.max(-1308514230, 372245515) * -696056771
         + (-860535894)
         + -1127689325;

      String var10000;
      label24:
      while (true) {
         switch (var2) {
            case -694142503:
               var10000 = "";
               var2 = 1110163814;
               var2 = nE.P(var2, 589100550);
               break label24;
            case -694142501:
               iB.b(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5kmv1gr7dkoto", 32) ^ -1892671249266875464L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8sqc408rpnfpa", 32) ^ -3581060983631921366L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b40jdlifp77k", 32) ^ 5012527745830001908L)
               );
               ct.g(
                  2,
                  6,
                  -1,
                  9,
                  8,
                  4,
                  0,
                  1,
                  2
               );
            case -694142502:
               var10000 = this.d.apply((T)var1);
               var2 = 1110163814;
               var2 = nE.Q(var2, -1279003539);
               break label24;
            case -694142500:
            default:
               if (var1 == null) {
                  var2 = 739372626;
                  var2 = nE.O(var2, -305923528);
               } else {
                  var2 = 617893404;
                  var2 = nE.N(var2, -410974158);
               }
         }
      }

      while (true) {
         switch (var2) {
            case -1767238822:
               sk.u(
                  (boolean)(0),
                  (boolean)(1),
                  Float.intBitsToFloat(1092616192),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c56aem8kru6ke", 32) ^ -9036104650230654322L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3c1p04tpa0jol", 32) ^ 718078019387805461L)
               );
               in.a(Long.parseUnsignedLong("8luqftl7bun2d", 32) ^ -8432057996674114489L, (boolean)(0));
               var2 = (Math.max(-217951302, -143312360) ^ -1695750406)
                     * (576526461)
                  - (1910549987);
               break;
            case -1767238821:
            default:
               return var10000;
         }
      }
   }

}
