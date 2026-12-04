package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.TimerBridge;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WContainer;
import com.nnpg.aliceclient.gui.widgets.Widget;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.DrawContext;

public final class hy extends WContainer {
   private final GuiTheme a;
   private final List<Widget[]> b = new ArrayList<>();
   private int[] c = new int[0];
public hy(GuiTheme var1) {
      this.a = Objects.requireNonNull(var1, "theme");
   }

   public void a(Widget... var1) {
      int var7 = -95764716;
      var7 = iX.t(var7, -1219134224);

      while (true) {
         switch (var7) {
            case 728664653:
               kx.v(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8fmbkk299jcc", 32) ^ 4907458653580479884L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("364si6m9h6vdj", 32) ^ -8294625329887871565L),
                  2,
                  1,
                  8,
                  100
               );
               TimerBridge.baseMultiplier();
               var7 = ((-1220648731) / 7 ^ -490875328) - (-1116468716)
                  ^ 1629391013;
               break;
            case 728664654:
            default:
               Widget[] var2 = (Widget[])Objects.requireNonNull(var1, "cells").clone();
               Widget[] var3 = var2;
               int var4 = var3.length;
               int var5 = 0;
               var7 = (1611609188) - (1082952913) ^ 729097270;

               while (true) {
                  switch (var7) {
                     case 888636325:
                     default:
                        if (var5 < var4) {
                           var7 = (678795637) * -1577638015 + (1114725555);
                        } else {
                           var7 = Math.max((-922971141) / 15, -1728318719)
                              + (-1201403160)
                              - 2143396400;
                        }
                        break;
                     case 888636326:
                        eT.B(-1, (boolean)(0), (boolean)(1));
                        bt.f(-1, 1, Float.intBitsToFloat(-1090519040));
                        return;
                     case 888636327:
                        this.b.add(var2);
                        this.d();
                        return;
                     case 888636328:
                        Widget var6 = var3[var5];
                        Objects.requireNonNull(var6, "cell");
                        var5++;
                        var7 = 1611609188;
                        var7 = iX.s(var7, 1361633215);
                  }
               }
         }
      }
   }

   public void b(int... var1) {
      this.c = (int[])Objects.requireNonNull(var1, "widths").clone();
      this.d();
   }

   @Override
   public void setBounds(int var1, int var2, int var3, int var4) {
      super.setBounds(var1, var2, var3, var4);
      this.d();
   }

   public int c(int var1, int var2, int var3) {
      this.setBounds(var1, var2, var3, this.preferredHeight(this.a));
      return this.height;
   }

   @Override
   public int preferredHeight(GuiTheme var1) {
      return aw.i(this.b.size(), var1.rowHeight());
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var11 = (-699784505) / 3 * (-753205785) * (-573017561)
            + (899629817)
         ^ 1039594582;
      switch (var11) {
         case 1114848666:
         default:
            Iterator var5 = this.b.iterator();
            var11 = 1525831693;
            var11 = iX.a(var11, 1822251871);

            label37:
            while (true) {
               switch (var11) {
                  case -1833172732:
                     return;
                  case -1833172731:
                     Widget[] var6 = (Widget[])var5.next();
                     Widget[] var7 = var6;
                     int var8 = var7.length;
                     int var9 = 0;
                     var11 = -1821414962;
                     var11 = iX.c(var11, 1388850288);

                     while (true) {
                        switch (var11) {
                           case -1996427585:
                              tj.m(5, 127);
                              return;
                           case -1996427584:
                              var11 = 1525831693;
                              var11 = iX.d(var11, 1485271052);
                              continue label37;
                           case -1996427583:
                              Widget var10 = var7[var9];
                              var10.render(var1, var2, var3, var4);
                              var9++;
                              var11 = -1821414962
                                 ^ -1899484352
                                 ^ 423783414
                                 ^ -1914320966;
                              break;
                           case -1996427582:
                           default:
                              if (var9 < var8) {
                                 var11 = (1418662123) / (4) + 1943874183;
                              } else {
                                 var11 = Math.max(-79886566 + 620981599, -1146517657)
                                    ^ -1705566819
                                    ^ -600880068
                                    ^ -281490664;
                              }
                        }
                     }
                  case -1833172729:
                     rg.a();
                  case -1833172730:
                  default:
                     if (var5.hasNext()) {
                        var11 = -1210702497 - (622470234);
                     } else {
                        var11 = -1756979868;
                        var11 = iX.b(var11, 278994423);
                     }
               }
            }
         case 1114848667:
            throw null;
      }
   }

   @Override
   public Iterable<Widget> children() {
      int var4 = Math.max(-1534188821 * (-1073893767) ^ 1582439829, 249460186)
         - (-365765251)
         + 1671305136;

      while (true) {
         switch (var4) {
            case -572104519:
            default:
               ArrayList var1 = new ArrayList();
               Iterator var2 = this.b.iterator();
               var4 = Math.max(394174057, 80128843) / (15)
                  + (1053640123)
                  - (2135175831);

               while (true) {
                  switch (var4) {
                     case -1055257438:
                     default:
                        if (var2.hasNext()) {
                           var4 = Math.max(1539406783, -1478142416)
                              ^ 1495917414
                              ^ -1007512454;
                        } else {
                           var4 = Math.max(1413450811, -1790163865) + (-1266780940)
                              ^ -911995510;
                        }
                        break;
                     case -1055257437:
                        Widget[] var3 = (Widget[])var2.next();
                        var1.addAll(Arrays.asList(var3));
                        var4 = 394174057;
                        var4 = iX.u(var4, -1756482613);
                        break;
                     case -1055257436:
                        return null;
                     case -1055257435:
                        return var1;
                  }
               }
            case -572104518:
               dY.a(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6vnlng7gtic25", 32) ^ 3449396133080150085L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8p804ba8bl9m5", 32) ^ -3676902833749580091L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1jg9opnnrc70g", 32) ^ 2747539704813853712L)
               );
               var4 = (-1455672726) * (1047988303) + -2141623787;
         }
      }
   }

   private void d() {
      int var13 = 1654077212;
      var13 = iX.r(var13, -2081225508);
      switch (var13) {
         case 1812560441:
            return;
         case 1812560442:
         default:
            int var1 = this.b.size();
            if (var1 == 0) {
               var13 = -1167407260;
               var13 = iX.i(var13, 2005810871);
            } else {
               var13 = -939399421;
               var13 = iX.h(var13, -625435151);
            }

            switch (var13) {
               case -178761401:
                  int var2 = this.a.rowHeight();
                  int[] var3 = new int[var1];
                  int var4 = 0;
                  int var5 = 0;
                  var13 = 715056418;
                  var13 = iX.j(var13, 151979202);

                  while (true) {
                     switch (var13) {
                        case -1238324716:
                           int[] var14 = aw.e(this.x, this.y, this.width, var2, this.c, var3);
                           if (var14 != null) {
                              var13 = 605503402;
                              var13 = iX.m(var13, -1564155107);
                           } else {
                              var13 = -1601239664 / (6)
                                 - (-2096847513)
                                 - -358498223;
                           }

                           while (true) {
                              switch (var13) {
                                 case -2106494840:
                                 default:
                                    if (var14.length == var4 * (4)) {
                                       var13 = -1663202484;
                                       var13 = iX.n(var13, 1298164627);
                                    } else {
                                       var13 = (-1601239664) / (6)
                                          - (-2096847513)
                                          - (-358498223);
                                    }
                                    break;
                                 case -2106494839:
                                    int var15 = 0;
                                    Iterator var7 = this.b.iterator();
                                    var13 = -1557781394;
                                    var13 = iX.o(var13, 1678611380);

                                    label78:
                                    while (true) {
                                       switch (var13) {
                                          case -1318401322:
                                             Widget[] var8 = (Widget[])var7.next();
                                             Widget[] var9 = var8;
                                             int var10 = var9.length;
                                             int var11 = 0;
                                             var13 = (
                                                   1755619070 + 1646420104 - (1197777778)
                                                      ^ 2053998664
                                                )
                                                + (-1954170506);

                                             while (true) {
                                                switch (var13) {
                                                   case -2070573616:
                                                      var13 = (-1557781394)
                                                         + (1075990931)
                                                         - 1288812648
                                                         + (-1790882196)
                                                         + (-2051883310);
                                                      continue label78;
                                                   case -2070573615:
                                                      Widget var12 = var9[var11];
                                                      var12.setBounds(
                                                         var14[var15],
                                                         var14[var15 + (1)],
                                                         var14[var15 + (2)],
                                                         var14[var15 + (3)]
                                                      );
                                                      var15 += 4;
                                                      var11++;
                                                      var13 = 1755619070;
                                                      var13 = iX.q(var13, -2046907703);
                                                      break;
                                                   case -2070573614:
                                                   default:
                                                      if (var11 < var10) {
                                                         var13 = 1069700841
                                                                  * (602496259)
                                                                  / (16)
                                                               - 614701155
                                                            ^ 1689165801;
                                                      } else {
                                                         var13 = 1271924430;
                                                         var13 = iX.p(var13, -1087882726);
                                                      }
                                                      break;
                                                   case -2070573613:
                                                      rj.d(
                                                         Float.intBitsToFloat(1065353216),
                                                         Float.intBitsToFloat(0),
                                                         Float.intBitsToFloat(0),
                                                         Float.intBitsToFloat(1090519040),
                                                         Float.intBitsToFloat(1073741824),
                                                         0,
                                                         Float.intBitsToFloat(1065353216),
                                                         1
                                                      );
                                                      var13 = 2145937000
                                                         ^ -1071147811
                                                         ^ -1565386232
                                                         ^ -1953698770
                                                         ^ 857267467;
                                                }
                                             }
                                          case -1318401321:
                                          default:
                                             if (var7.hasNext()) {
                                                var13 = (
                                                      1923316311 * 1458121249
                                                            - 632067404
                                                            - (1500587310)
                                                         ^ 149298795
                                                   )
                                                   - -194673664;
                                             } else {
                                                var13 = (
                                                      Math.max(-1015198802, 1994034888)
                                                               * (1929383553)
                                                            + (-902716751)
                                                         ^ 501931625
                                                   )
                                                   - -1235382217;
                                             }
                                             break;
                                          case -1318401320:
                                             hE.a();
                                             pG.Z(
                                                Float.intBitsToFloat(1073741824),
                                                -1,
                                                2,
                                                Float.intBitsToFloat(1073741824)
                                             );
                                             var13 = -1010135601;
                                             var13 = iX.g(var13, -1902912472);
                                             break;
                                          case -1318401319:
                                             return;
                                       }
                                    }
                                 case -2106494838:
                                    uJ.h(
                                       3,
                                       0,
                                       -5,
                                       -5,
                                       12,
                                       12,
                                       (boolean)((int)-1257833951L ^ true)
                                    );
                                    ct.y(1, 0, -5);
                                    var13 = 971479402;
                                    var13 = iX.f(var13, -544106567);
                                    break;
                                 case -2106494837:
                                    this.e();
                                    return;
                              }
                           }
                        case -1238324715:
                           ly.F(Double.longBitsToDouble(Long.parseUnsignedLong("4829biiut6jhe", 32) ^ -290152783148790226L));
                           mC.c(Double.longBitsToDouble(Long.parseUnsignedLong("2jki10h07pj0o", 32) ^ 3013542587181878296L));
                           var13 = -1202666428;
                           var13 = iX.e(var13, 1508635818);
                           break;
                        case -1238324714:
                           if (var4 == 0) {
                              var13 = 414081886 ^ -136557184 ^ 1497531590;
                           } else {
                              var13 = Math.max(-489796761, 1091366641)
                                 - (-654100838)
                                 - (-1311175101);
                           }
                           break;
                        case -1238324713:
                        default:
                           if (var5 < var1) {
                              var13 = Math.max(
                                    1935785070 * -1687272967 - 1680317642,
                                    -1754209054
                                 )
                                 + (2116817381);
                           } else {
                              var13 = 2055132946;
                              var13 = iX.k(var13, 653666293);
                           }
                           break;
                        case -1238324712:
                           return;
                        case -1238324711:
                           int var6 = this.b.get(var5).length;
                           var3[var5] = var6;
                           var4 += var6;
                           var5++;
                           var13 = 715056418;
                           var13 = iX.l(var13, 464505683);
                     }
                  }
               case -178761400:
                  tS.m();
                  G.g(256);
                  return;
               case -178761399:
            }
      }
   }

   private void e() {
      int var7 = 565422785;
      var7 = iX.z(var7, -645124602);
      switch (var7) {
         case 1171705926:
            gc.d(
               Double.longBitsToDouble(Long.parseUnsignedLong("b92mqu7g6ssa2", 32) ^ -825606849281756862L),
               Double.longBitsToDouble(Long.parseUnsignedLong("chq8qg9vaiejd", 32) ^ -3969612448777291155L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1bovoqi8rkacq", 32) ^ -6195835070470018662L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ekilf7er9bsoi", 32) ^ -1564245249556614382L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bs2lc5uobr986", 32) ^ -4752797135907478266L),
               Double.longBitsToDouble(Long.parseUnsignedLong("end7r5b01tn44", 32) ^ -6073953836385510268L)
            );
            mu.d(
               Long.parseUnsignedLong("btnosg8vh3q3b", 32) ^ -4693000940967303062L,
               Long.parseUnsignedLong("51264nnrr5nq2", 32) ^ 5803104440050442066L,
               Long.parseUnsignedLong("6st79jvl074sn", 32) ^ 7959243314505683862L
            );
            return;
         case 1171705927:
         default:
            int var1 = this.y;
            Iterator var2 = this.b.iterator();
            var7 = -328937720 / (2) + 1295682973;

            label48:
            while (true) {
               switch (var7) {
                  case 1131214113:
                  default:
                     if (var2.hasNext()) {
                        var7 = -337675865;
                        var7 = iX.w(var7, 430923751);
                     } else {
                        var7 = -1465025575;
                        var7 = iX.v(var7, -398086082);
                     }
                     break;
                  case 1131214114:
                     throw null;
                  case 1131214115:
                     Widget[] var3 = (Widget[])var2.next();
                     int var4 = this.x;
                     int var5 = 0;
                     var7 = (1030602014 * (-2065273849) ^ -1077173849) - 1751584718;

                     while (true) {
                        switch (var7) {
                           case 2098225831:
                           default:
                              if (var5 < var3.length) {
                                 var7 = Math.max(Math.max(1353010162, 1325510056), -1937070657)
                                    ^ 766847323;
                              } else {
                                 var7 = -614951818;
                                 var7 = iX.x(var7, 560453755);
                              }
                              break;
                           case 2098225832:
                              var1 += this.a.rowHeight();
                              var7 = -328937720;
                              var7 = iX.y(var7, 1482301778);
                              continue label48;
                           case 2098225833:
                              int var6 = this.f(var5, var3.length);
                              var3[var5].setBounds(var4, var1, var6, this.a.rowHeight());
                              var4 += var6;
                              var5++;
                              var7 = (1030602014 * (-2065273849) ^ -1077173849)
                                 - (1751584718);
                              break;
                           case 2098225834:
                              throw null;
                        }
                     }
                  case 1131214116:
                     return;
               }
            }
      }
   }

   private int f(int var1, int var2) {
      return aw.g(var1, var2, this.width, this.c);
   }

}
