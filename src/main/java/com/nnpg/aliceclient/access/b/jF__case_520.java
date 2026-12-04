package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WContainer;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.gui.widgets.Widget;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;

public final class jF extends WContainer {
   private static final int a = 12;
   private final Supplier<List<String>> b;
   private final Predicate<List<String>> c;
   private final WTextBox d;
   private int e = 14;
public jF(Supplier<List<String>> var1, Predicate<List<String>> var2) {
      this.b = Objects.requireNonNull(var1, "value");
      this.c = Objects.requireNonNull(var2, "onSet");
      this.d = new WTextBox(() -> "", this::a, (boolean)((int)-1031146604L ^ true), "+ Add\u2026");
   }

   private boolean a(String var1) {
      int var4 = -967947160;
      var4 = uP.v(var4, 547730976);
      switch (var4) {
         case -1621078067:
            eH.K(
               Long.parseUnsignedLong("cevmenjh0l7a6", 32) ^ -4071589702454829748L,
               Long.parseUnsignedLong("emmgngt442j6r", 32) ^ 1487850857092264743L,
               Long.parseUnsignedLong("cgsvc00v6473g", 32) ^ -4002596158011466638L
            );
         case -1621078068:
         default:
            String var2 = var1.trim();
            if (var2.isEmpty()) {
               var4 = 88479526 / (9) + (-720226425)
                  ^ 1187872803;
            } else {
               var4 = (1726891881 / (14) - -689526507) * -2102079445
                  - (-2136502492);
            }

            switch (var4) {
               case -1822049736:
                  my.u(
                     1,
                     1,
                     256,
                     2,
                     0,
                     1,
                     14
                  );
               case -1822049735:
                  ArrayList var3 = new ArrayList<>(this.b.get());
                  var3.add(var2);
                  return this.c.test(var3);
               case -1822049734:
               default:
                  return (boolean)(1);
            }
      }
   }

   public void b(int var1) {
      int var3 = -756760865;
      var3 = uP.N(var3, 1352828864);
      ArrayList var2;
      switch (var3) {
         case -1339509704:
            CrystalAuraPlusPlusContract.cancelDtapMelee();
            mD.p(
               Double.longBitsToDouble(Long.parseUnsignedLong("evsf8jvl2gba5", 32) ^ -5768573874158949051L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7rf7uln4amide", 32) ^ 4781976926710090158L),
               Double.longBitsToDouble(Long.parseUnsignedLong("84nnsv6hk5gdm", 32) ^ -4465322356398440010L)
            );
         case -1339509703:
         default:
            var2 = new ArrayList<>(this.b.get());
            if (var1 >= 0) {
               var3 = 1558805820;
               var3 = uP.K(var3, -1030591523);
            } else {
               var3 = (942670597) + -889674537 ^ -1675539277;
            }
      }

      while (true) {
         switch (var3) {
            case -1626739858:
               var2.remove(var1);
               this.c.test(var2);
               return;
            case -1626739857:
               return;
            case -1626739856:
               td.e(
                  Float.intBitsToFloat(1056964608),
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(1096810496),
                  Float.intBitsToFloat(-1082130432),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3inkc7k6upg93", 32) ^ -8737392033197670109L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ru7d1pd1i01i", 32) ^ -2459267700600799182L),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1082130432),
                  0,
                  100
               );
               var3 = (
                     (-672199689 - 2056638997) / 10 + (2110437121)
                        ^ 1193867146
                  )
                  + -762909546;
               break;
            case -1626739855:
            default:
               if (var1 >= var2.size()) {
                  var3 = 942670597;
                  var3 = uP.M(var3, -611485487);
               } else {
                  var3 = 816957882;
                  var3 = uP.L(var3, 1213600217);
               }
         }
      }
   }

   @Override
   public Iterable<Widget> children() {
      return List.of(this.d);
   }

   @Override
   public int preferredHeight(GuiTheme var1) {
      int var4 = 1689939260;
      var4 = uP.u(var4, 2141159252);
      switch (var4) {
         case 1963907776:
            as.s(
               2,
               (boolean)((int)-1886161418L ^ true),
               (boolean)(0),
               (boolean)((int)-594765174L ^ true),
               (boolean)((int)1743045296L ^ true),
               0
            );
            ai.c(
               0,
               (boolean)(0),
               2,
               0,
               2,
               2,
               -3
            );
         case 1963907775:
         default:
            this.e = var1.rowHeight();
            int var2 = this.b.get().size();
            int var3 = U.h(this.e, var2);
            if (var3 != -2) {
               var4 = 510929901;
               var4 = uP.t(var4, -224869861);
            } else {
               var4 = -1091723132;
               var4 = uP.s(var4, -1615066163);
            }

            switch (var4) {
               case 135804232:
                  return this.c(var2);
               case 135804233:
               default:
                  return var3;
               case 135804234:
                  throw null;
            }
      }
   }

   private int c(int var1) {
      return this.e * (var1 + 1);
   }

   @Override
   public void setBounds(int var1, int var2, int var3, int var4) {
      int var7 = 233529954 / 4 ^ -528945384;
      int var5;
      int[] var6;
      switch (var7) {
         case -486393985:
            as.e(1);
            as.k(12);
            return;
         case -486393984:
         default:
            super.setBounds(var1, var2, var3, var4);
            var5 = this.b.get().size();
            var6 = U.g(var1, var2, var3, this.e, var5);
            if (var6 != null) {
               var7 = Math.max((-588953866) / 4, -575937352) / 15
                  ^ 1989133494;
            } else {
               var7 = Math.max(-372809105 / 3 + (-1748921294), 344283915)
                  ^ -1654610172;
            }
      }

      while (true) {
         switch (var7) {
            case -1981416434:
               throw null;
            case -1981416433:
               this.d.setBounds(var1, var2 + var5 * this.e, var3, this.e - (1));
               var7 = Math.max((-964440233) + (-84864134), 363158258)
                     / (4)
                     / (15)
                  ^ -1984321779;
               break;
            case -1981416432:
               return;
            case -1981416431:
            default:
               this.d.setBounds(var1, var6[1], var3, var6[2]);
               var7 = Math.max(-964440233 + -84864134, 363158258)
                     / 4
                     / 15
                  ^ -1984321779;
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var9 = (-264385822) * (-499251211) ^ -2112477164;
      List var6;
      int var7;
      int var8;
      switch (var9) {
         case -1065521059:
            throw null;
         case -1065521058:
         default:
            var6 = this.b.get();
            var7 = var6.size();
            var8 = U.j(var1, var3, this.x, this.y, this.width, this.height, this.e, var7, var5);
            if (var8 >= 0) {
               var9 = -1352774547;
               var9 = uP.P(var9, 841868328);
            } else {
               var9 = 1056986980;
               var9 = uP.O(var9, -295811806);
            }
      }

      while (true) {
         switch (var9) {
            case -1694418422:
               this.b(var8);
               return (boolean)((int)-1597832633L ^ true);
            case -1694418421:
               return super.mouseClicked(var1, var3, var5);
            case -1694418420:
               CrystalAuraPlusPlusContract.provider();
               return (boolean)gT.m(-3);
            case -1694418419:
               return this.d(var1, var3, var5, var6);
            case -1694418418:
               if (var8 == (-1)) {
                  var9 = 885687375;
                  var9 = uP.Q(var9, 1443290475);
               } else {
                  var9 = (-2031344669 - -2129196327) * 447901973 * (-249492491)
                     + (-1028839136)
                     + -2130878733;
               }
               break;
            case -1694418417:
            default:
               if (var8 < var7) {
                  var9 = Math.max(1265200655, -1511123107) - -1335348219;
               } else {
                  var9 = (1056986980) / (6) - (1870582914);
               }
         }
      }
   }

   private boolean d(double var1, double var3, int var5, List<String> var6) {
      int var8 = Math.max(-1245123324, -370828403) * (-2009676297) - (639253005);

      label41:
      while (true) {
         switch (var8) {
            case -287286274:
            default:
               if (var5 == 0) {
                  var8 = -2100460656;
                  var8 = uP.q(var8, 1476032521);
               } else {
                  var8 = -1318634588;
                  var8 = uP.p(var8, -820293710);
               }
               break;
            case -287286273:
               if (this.isHovered(var1, var3)) {
                  var8 = (-742010262 / (15) * -1745603599 - (-807252966))
                        / (2)
                     ^ 854878392;
               } else {
                  var8 = -1318634588 - (-1101454060) + (541713909) ^ -38297465;
               }
               break;
            case -287286271:
               eH.U(
                  -1,
                  (boolean)((int)1627367942L ^ true),
                  1,
                  1,
                  (boolean)((int)2133142536L ^ true),
                  12
               );
            case -287286272:
               int var7 = (int)((var3 - this.y) / this.e);
               if (var7 < var6.size()) {
                  var8 = 611921496 / (7)
                        - (-223760596)
                        - (-1926702277)
                     ^ 551233145;

                  while (true) {
                     switch (var8) {
                        case -1514638886:
                           throw null;
                        case -1514638885:
                           this.b(var7);
                           return (boolean)(1);
                        case -1514638884:
                     }

                     if (!(var1 >= this.x + this.width - (12))) {
                        var8 = -1318634588 - -1101454060 + (541713909) ^ -38297465;
                        continue label41;
                     }

                     var8 = -1981711023 + -671680544 + 1138752682;
                  }
               }

               var8 = -1318634588;
               var8 = uP.r(var8, 547934333);
               break;
            case -287286270:
               return super.mouseClicked(var1, var3, var5);
         }
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var20 = 1820030837;
      var20 = uP.J(var20, -909817076);

      while (true) {
         switch (var20) {
            case -420996166:
               hu.he.a();
               var20 = -158737544;
               var20 = uP.w(var20, 1670870628);
               break;
            case -420996165:
            default:
               int var5 = var4.controlRadius();
               List var6 = this.b.get();
               int var7 = var6.size();
               int[] var8 = U.i(this.x, this.y, this.width, this.height, this.e, UiFont.lineHeight(), var2, var3, var7);
               if (var8 != null) {
                  var20 = -1454346794 + -1014813350 + (-609161858);
               } else {
                  var20 = -1638210179;
                  var20 = uP.x(var20, 1401559442);
               }

               label95:
               while (true) {
                  switch (var20) {
                     case 1216645292:
                        return;
                     case 1216645293:
                        this.e(var1, var2, var3, var4, var6);
                        var20 = 264810650;
                        var20 = uP.I(var20, -9778489);
                        break;
                     case 1216645294:
                     default:
                        int var9 = var8[3];
                        int var10 = var8[4];
                        int var11 = var8[5];
                        int var12 = var8[6];
                        int var13 = 0;
                        var20 = 1909879187;
                        var20 = uP.y(var20, 1328078528);

                        label93:
                        while (true) {
                           int var15;
                           int var16;
                           int var18;
                           label88:
                           switch (var20) {
                              case 878568258:
                              default:
                                 if (var13 < var7) {
                                    var20 = 621889616;
                                    var20 = uP.A(var20, -1063532378);
                                 } else {
                                    var20 = 789974995;
                                    var20 = uP.z(var20, 1588309651);
                                 }
                                 continue;
                              case 878568259:
                                 int var22 = 7 + var13 * (4);
                                 var15 = var8[var22 + 0];
                                 var16 = var8[var22 + (1)];
                                 if (var8[var22 + 2] != 0) {
                                    var20 = 1454899717;
                                    var20 = uP.B(var20, -108695137);
                                 } else {
                                    var20 = Math.max(1132221940, 1371252991) + -318557452;
                                 }

                                 int var10000;
                                 switch (var20) {
                                    case 1052695539:
                                       var10000 = 0;
                                       var20 = (660390036) * -1738272351 + (725360028)
                                          ^ 1435874154;
                                       break;
                                    case 1052695540:
                                    default:
                                       var10000 = 1;
                                       var20 = (660390036) * (-1738272351) + (725360028)
                                          ^ 1435874154;
                                       break;
                                    case 1052695541:
                                       throw null;
                                 }

                                 switch (var20) {
                                    case 2059320794:
                                    default:
                                       int var17 = var10000;
                                       if (var8[var22 + (3)] != 0) {
                                          var20 = Math.max(
                                                   (957891944 + -927103353) / (16),
                                                   900010944
                                                )
                                                + 599432681
                                             ^ 362511851;
                                       } else {
                                          var20 = -229768029;
                                          var20 = uP.C(var20, 1667416426);
                                       }

                                       switch (var20) {
                                          case 1287965761:
                                             throw null;
                                          case 1287965762:
                                          default:
                                             var10000 = 1;
                                             var20 = 387604699;
                                             var20 = uP.D(var20, -2050144176);
                                             break;
                                          case 1287965763:
                                             var10000 = 0;
                                             var20 = 387604699;
                                             var20 = uP.E(var20, -1217566677);
                                       }

                                       switch (var20) {
                                          case 175261064:
                                             mD.g(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("2tt6fnockas38", 32) ^ -7997038622928441240L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("5v639ofhq5cc6", 32) ^ -2276453321577156218L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("212ika07b91h5", 32) ^ 2268218065155294757L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("8eeu80014emhq", 32) ^ -5130787448094762438L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("8h5sbdorc31cu", 32) ^ 3992312900168549790L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("4pjtmqm85aaha", 32) ^ 8304557266260273706L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("ns0v9ov58ffs", 32) ^ 3751532910513241596L)
                                             );
                                             rg.a();
                                          case 175261063:
                                          default:
                                             var18 = var10000;
                                             GuiDraw.roundedRect(
                                                var1, this.x, var15 + (1), this.width, var9, var5, var4.surface()
                                             );
                                             if (var17 != 0) {
                                                var20 = Math.max(
                                                         306383226 + 138134026,
                                                         -9131067
                                                      )
                                                      / 16
                                                   - (-131375773);
                                             } else {
                                                var20 = -183178501
                                                      / 9
                                                      * (-1421962797)
                                                      / (11)
                                                   + (68012864);
                                             }
                                             break label88;
                                       }
                                    case 2059320795:
                                       fV.i(
                                          (boolean)(1),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("89ggcq86paboq", 32) ^ -4268835400483262694L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("49t75gjbfdbk2", 32) ^ 8864462325276913282L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("eit7brmptba5t", 32) ^ 6238870721252403389L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("fehfqumm64b7p", 32) ^ -628820639882269447L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("2mpcbc3rbt8ti", 32) ^ 1478741301233886130L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("19bo7n2bra845", 32) ^ 1490418491083530373L),
                                          1,
                                          0,
                                          2
                                       );
                                       ar.n(
                                          Float.intBitsToFloat(0),
                                          Float.intBitsToFloat(1073741824),
                                          (boolean)(1),
                                          Float.intBitsToFloat(1065353216),
                                          Float.intBitsToFloat(-1082130432),
                                          Float.intBitsToFloat(1073741824)
                                       );
                                       return;
                                 }
                              case 878568260:
                                 ei.c(Double.longBitsToDouble(Long.parseUnsignedLong("7l21l43s0a85a", 32) ^ 5005809401538617514L));
                                 jE.g(1);
                                 return;
                              case 878568261:
                                 var13 = var8[1];
                                 int var14 = var8[2];
                                 this.d.setBounds(this.x, var13, this.width, var14);
                                 this.d.render(var1, var2, var3, var4);
                                 var20 = 1423560985
                                    + (-1661524248)
                                    + (1454608555);
                                 continue label95;
                           }

                           while (true) {
                              switch (var20) {
                                 case 159158100:
                                    sC.Z();
                                    oh.a();
                                    return;
                                 case 159158101:
                                 default:
                                    GuiDraw.roundedRect(var1, this.x, var15 + (1), this.width, var9, var5, var4.rowHover());
                                    var20 = -183178501;
                                    var20 = uP.F(var20, -316284910);
                                    break;
                                 case 159158102:
                                    String var19 = GuiDraw.ellipsize((String)var6.get(var13), var10);
                                    UiFont.draw(var1, var19, var11, var16, var4.text(), (boolean)((int)925379951L ^ true));
                                    String var10001 = "x";
                                    if (var18 != 0) {
                                       var20 = 57052365;
                                       var20 = uP.G(var20, -744880552);
                                    } else {
                                       var20 = (1654401496) * -739736291 + -293409811
                                          ^ -493951953;
                                    }

                                    int var10004;
                                    switch (var20) {
                                       case -851573432:
                                          nd.i(
                                             (boolean)(1),
                                             Long.parseUnsignedLong("5k9i0d7p01dgq", 32) ^ 6495950336304395802L,
                                             Long.parseUnsignedLong("2jlshj1s1vpe6", 32) ^ -3015038559584249287L,
                                             Long.parseUnsignedLong("cks56r0gqm9b2", 32) ^ -3859401433448503965L
                                          );
                                          return;
                                       case -851573431:
                                       default:
                                          var10004 = var4.accent();
                                          var20 = 1088870972 ^ -38023575 ^ 908506359;
                                          break;
                                       case -851573430:
                                          var10004 = var4.textMuted();
                                          var20 = 1088870972 ^ -38023575 ^ 908506359;
                                    }

                                    switch (var20) {
                                       case -1954832222:
                                       default:
                                          UiFont.draw(var1, var10001, var12, var16, var10004, (boolean)((int)-1571906331L ^ true));
                                          var13++;
                                          var20 = 1909879187;
                                          var20 = uP.H(var20, -1605669373);
                                          continue label93;
                                       case -1954832221:
                                          iB.g(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("bijckmq635d7o", 32) ^ -5094252091729070856L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7v81fauo3e61e", 32) ^ -4589115966625474514L),
                                             1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("deec85o49ajs2", 32) ^ 7550715981557223298L)
                                          );
                                          return;
                                    }
                              }
                           }
                        }
                     case 1216645295:
                        eM.a();
                        var20 = Math.max(
                              552728389 * (1124019877), 1749581161
                           )
                           ^ 2089763064;
                  }
               }
         }
      }
   }

   private void e(DrawContext var1, int var2, int var3, GuiTheme var4, List<String> var5) {
      int var14 = -582739899;
      var14 = uP.o(var14, 26618129);
      switch (var14) {
         case -1315807022:
            dt.p();
            pG.S(-5363);
         case -1315807021:
         default:
            int var6 = var4.controlRadius();
            int var7 = this.e - (2);
            int var8 = 0;
            var14 = 878054244;
            var14 = uP.a(var14, 1494038381);

            label109:
            while (true) {
               int var9;
               switch (var14) {
                  case 1668742623:
                  default:
                     if (var8 < var5.size()) {
                        var14 = 573538144;
                        var14 = uP.c(var14, 112468004);
                     } else {
                        var14 = -467041584;
                        var14 = uP.b(var14, -1846526152);
                     }
                     continue;
                  case 1668742624:
                     throw null;
                  case 1668742625:
                     var9 = this.y + var8 * this.e;
                     if (var2 >= this.x) {
                        var14 = ((-160385572) + -1815750444) * (-2040271809) ^ -1452121589;
                     } else {
                        var14 = ((1286045451) + 456279980 ^ -457820680)
                           + -1325052917;
                     }
                     break;
                  case 1668742626:
                     this.d.setBounds(this.x, this.y + var5.size() * this.e, this.width, this.e - 1);
                     this.d.render(var1, var2, var3, var4);
                     return;
               }

               int var10000;
               label106:
               while (true) {
                  switch (var14) {
                     case 880099160:
                        if (var3 >= var9) {
                           var14 = (Math.max(-224429103, -1733320891) - (1008542888))
                                 / 7
                              - (-1264904445)
                              - 208666431;
                        } else {
                           var14 = (1286045451 + 456279980 ^ -457820680) + -1325052917;
                        }
                        break;
                     case 880099161:
                        var10000 = 1;
                        var14 = 1283960207;
                        var14 = uP.e(var14, 796471103);
                        break label106;
                     case 880099162:
                        var10000 = 0;
                        var14 = 1283960207;
                        var14 = uP.f(var14, -1153667387);
                        break label106;
                     case 880099163:
                     default:
                        if (var2 < this.x + this.width) {
                           var14 = ((665115691) - (20111711)) / 2
                                 - (-1654785367)
                                 - -1456837433
                              ^ -121263442;
                        } else {
                           var14 = ((1286045451) + 456279980 ^ -457820680)
                              + (-1325052917);
                        }
                        break;
                     case 880099164:
                        nq.g(
                           Long.parseUnsignedLong("dfdq7rf4o2ut0", 32) ^ 2902772425512879199L,
                           Long.parseUnsignedLong("1v96e68ea9pas", 32) ^ 2280174025980568925L,
                           (boolean)(0),
                           -6,
                           8,
                           -1,
                           2,
                           6,
                           0
                        );
                        bB.f(
                           1000,
                           0,
                           (boolean)(1),
                           (boolean)(0),
                           (boolean)((int)-1176300506L ^ true),
                           (boolean)(1)
                        );
                     case 880099159:
                        if (var3 < var9 + this.e) {
                           var14 = (157947026) - -933857632 + -211705497;
                        } else {
                           var14 = 1286045451;
                           var14 = uP.d(var14, 1223303593);
                        }
                  }
               }

               int var10;

               var14 = switch (var14) {
                  case -1605562062 -> throw null;
                  default -> {
                     var10 = var10000;
                     GuiDraw.roundedRect(var1, this.x, var9 + 1, this.width, var7, var6, var4.surface());
                     if (var10 != 0) {
                        var14 = 1531542245;
                        yield uP.g(var14, 180811092);
                     } else {
                        yield Math.max(-513824652, 1430404112) - (805519918);
                     }
                  }
               };

               while (true) {
                  switch (var14) {
                     case 624884192:
                        throw null;
                     case 624884193:
                     default:
                        GuiDraw.roundedRect(var1, this.x, var9 + (1), this.width, var7, var6, var4.rowHover());
                        var14 = Math.max(-513824652, 1430404112) - (805519918);
                        break;
                     case 624884194:
                        int var11 = var9 + (this.e - UiFont.lineHeight()) / 2 + 1;
                        String var12 = GuiDraw.ellipsize(
                           (String)var5.get(var8), Math.max(0, this.width - 12 - (8))
                        );
                        UiFont.draw(var1, var12, this.x + (4), var11, var4.text(), (boolean)((int)-1543097811L ^ true));
                        if (var10 != 0) {
                           var14 = -2084250629;
                           var14 = uP.i(var14, 230157797);
                        } else {
                           var14 = 26870744;
                           var14 = uP.h(var14, -463322605);
                        }

                        while (true) {
                           switch (var14) {
                              case -240530670:
                                 return;
                              case -240530669:
                              default:
                                 if (var2 >= this.x + this.width - (12)) {
                                    var14 = 243033468;
                                    var14 = uP.k(var14, -1392643028);
                                 } else {
                                    var14 = 26870744;
                                    var14 = uP.j(var14, 1196843925);
                                 }
                                 continue;
                              case -240530668:
                                 var10000 = 0;
                                 var14 = 1956844707;
                                 var14 = uP.l(var14, -258807534);
                                 break;
                              case -240530667:
                                 var10000 = 1;
                                 var14 = Math.max(1956844707, 1709287756)
                                    + 1930149796
                                    + (-1517636328)
                                    + (780539014);
                           }

                           String var10001;
                           int var10002;
                           int var10004;
                           switch (var14) {
                              case -1145070108:
                                 br.a();
                              case -1145070107:
                              default:
                                 int var13 = var10000;
                                 var10001 = "x";
                                 var10002 = this.x + this.width - 12 + (3);
                                 if (var13 != 0) {
                                    var14 = -2038047026;
                                    var14 = uP.m(var14, -447227357);
                                 } else {
                                    var14 = ((645306087) / 4 + 854301469)
                                          * 1991880389
                                       - 879454309;
                                 }

                                 switch (var14) {
                                    case 703262793:
                                       var10004 = var4.textMuted();
                                       var14 = ((476027503) * (1702563383) ^ -410740371)
                                             * -468756597
                                             / 12
                                          - (-1291961525);
                                       break;
                                    case 703262794:
                                       throw null;
                                    case 703262795:
                                    default:
                                       var10004 = var4.accent();
                                       var14 = 476027503;
                                       var14 = uP.n(var14, -705055370);
                                 }
                           }

                           while (true) {
                              switch (var14) {
                                 case 1278268249:
                                    w.b();
                                    sZ.B();
                                    var14 = Math.max(1180640271, -1174890293)
                                       + (-840535749)
                                       + (931739175);
                                    break;
                                 case 1278268250:
                                 default:
                                    UiFont.draw(var1, var10001, var10002, var11, var10004, false);
                                    var8++;
                                    var14 = 878054244 ^ -1461767458 ^ -15259;
                                    continue label109;
                              }
                           }
                        }
                  }
               }
            }
      }
   }

}
