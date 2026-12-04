package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FlightBridge;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.core.keybind.KeyModifiers;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WContainer;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.gui.widgets.Widget;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;
import java.util.function.Predicate;
import net.minecraft.client.gui.DrawContext;

public final class kl extends WContainer {
   private static final int a = 40;
   private static final int b = 4;
   private static final int c = 4;
   private final lV d;
   private final WTextBox e;
   private final List<Widget> f = new ArrayList<>();
public kl(DoubleSupplier var1, int var2, boolean var3, double var4, double var6, DoubleConsumer var8, Predicate<String> var9) {
      this.d = var3 ? new lV(var1, var4, var6, var2, var8) : null;
      this.e = new WTextBox(
         () -> c(var1.getAsDouble(), var2),
         () -> d(var1.getAsDouble(), var2, Math.max(0, this.b().width - 8)),
         var9,
         (boolean)(0),
         ""
      );
      if (this.d != null) {
         this.f.add(this.d);
      }

      this.f.add(this.e);
   }

   public lV a() {
      return this.d;
   }

   public WTextBox b() {
      return this.e;
   }

   @Override
   public Iterable<Widget> children() {
      return this.f;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var7 = -498686030 * (718073385) ^ -698911286;
      boolean var6;
      switch (var7) {
         case 356983369:
            gn.i(-1);
         case 356983368:
         default:
            var6 = this.e.mouseClicked(var1, var3, var5);
            if (this.d != null) {
               var7 = -1023918286;
               var7 = rq.v(var7, 2133132449);
            } else {
               var7 = -770031655 / (5) ^ -1125988306 ^ -27868206;
            }
      }

      while (true) {
         switch (var7) {
            case -1268381896:
            default:
               var6 |= this.d.mouseClicked(var1, var3, var5);
               var7 = -770031655 / 5 ^ -1125988306 ^ -27868206;
               break;
            case -1268381895:
               return var6;
            case -1268381894:
               mK.a();
               return (boolean)((int)1920213158L ^ true);
         }
      }
   }

   @Override
   public void setBounds(int var1, int var2, int var3, int var4) {
      int var7 = Math.max(-731188387, -29088941) / (8)
         - 1376058368
         + (59255207);
      int[] var5;
      switch (var7) {
         case -1320439277:
            ow.r(
               Double.longBitsToDouble(Long.parseUnsignedLong("7a988ouna4340", 32) ^ -5393895324984931200L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f540hue3rcjte", 32) ^ -3643392360891134034L)
            );
            fI.B(
               (boolean)(0),
               (boolean)(0),
               (boolean)(0),
               Long.parseUnsignedLong("faiqhm4npmrmp", 32) ^ 771433089714131247L,
               4,
               Long.parseUnsignedLong("erslq0s4074aq", 32) ^ -1300772802994663080L
            );
         case -1320439278:
         default:
            super.setBounds(var1, var2, var3, var4);
            if (this.d != null) {
               var7 = 1224229858;
               var7 = rq.b(var7, 1269334193);
            } else {
               var7 = -1819099584;
               var7 = rq.a(var7, -6703137);
            }

            int var10004;
            switch (var7) {
               case 537010761:
               default:
                  var10004 = 1;
                  var7 = (-2118026086) * -692660619 / 4 - -44592655;
                  break;
               case 537010763:
                  fI.l(
                     (boolean)((int)233813009L ^ true),
                     (boolean)(1),
                     Long.parseUnsignedLong("1b42ldefa115d", 32) ^ -1553835792154002607L,
                     Long.parseUnsignedLong("bdbe64ofh13hj", 32) ^ -5283348920803488200L,
                     Long.parseUnsignedLong("4frk0ochk2f3m", 32) ^ 5183221796748475508L
                  );
                  gt.i(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1065353216));
               case 537010762:
                  var10004 = 0;
                  var7 = -2118026086;
                  var7 = rq.c(var7, -174043864);
            }

            switch (var7) {
               case 434968998:
                  return;
               case 434968999:
               default:
                  var5 = bY.c(var1, var2, var3, var4, (boolean)var10004);
                  if (var5 != null) {
                     var7 = -100130920;
                     var7 = rq.e(var7, 1578864239);
                  } else {
                     var7 = -1836413782;
                     var7 = rq.d(var7, 1985944197);
                  }
            }
      }

      while (true) {
         switch (var7) {
            case -1887513017:
               if (this.d == null) {
                  var7 = -715813200;
                  var7 = rq.i(var7, 2137888629);
               } else {
                  var7 = -1106719592;
                  var7 = rq.h(var7, 160512332);
               }
               break;
            case -1887513016:
               this.e
                  .setBounds(
                     var5[4],
                     var5[5],
                     var5[6],
                     var5[7]
                  );
               return;
            case -1887513015:
               throw null;
            case -1887513014:
               int var6 = Math.min(40, var3 / (2));
               this.d
                  .setBounds(
                     var1, var2, Math.max(0, var3 - var6 - 4), var4 - 1
                  );
               this.e.setBounds(var1 + var3 - var6, var2, var6, var4 - 1);
               return;
            case -1887513013:
               this.d
                  .setBounds(
                     var5[0],
                     var5[1],
                     var5[2],
                     var5[3]
                  );
               var7 = ((-317598489) * (1795513409) + (-1168639685)) / (4)
                  - (1929014448);
               break;
            case -1887513012:
               this.e.setBounds(var1, var2, var3, var4 - (1));
               return;
            case -1887513011:
            default:
               if (this.d != null) {
                  var7 = 120461322;
                  var7 = rq.g(var7, -1865571352);
               } else {
                  var7 = -317598489;
                  var7 = rq.f(var7, -1662441089);
               }
         }
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var5 = 1317387100 - 1187221284 + (-123590880);

      while (true) {
         switch (var5) {
            case 6574935:
               this.d.render(var1, var2, var3, var4);
               var5 = -1604998962;
               var5 = rq.u(var5, 1496374416);
               break;
            case 6574936:
            default:
               if (this.d != null) {
                  var5 = Math.max(204867609 / 16, 1825344413)
                     + (-1818769478);
               } else {
                  var5 = (-1604998962) + -1461532535 - 1221860861;
               }
               break;
            case 6574937:
               return;
            case 6574938:
               this.e.render(var1, var2, var3, var4);
               return;
         }
      }
   }

   public static String c(double var0, int var2) {
      int var4 = -875786049;
      var4 = rq.D(var4, -753925262);

      while (true) {
         switch (var4) {
            case 765893343:
            default:
               if (var2 <= 0) {
                  var4 = ((1597643231) - (-1656642655)) / 16 ^ -776397436;
               } else {
                  var4 = 1832961319;
                  var4 = rq.A(var4, -907600817);
               }
               break;
            case 765893344:
               Long var3 = bY.e(var0);
               if (var3 != null) {
                  var4 = 1987336936;
                  var4 = rq.B(var4, 401810321);
               } else {
                  var4 = (1761064604 / 3 + (913132557)) / 2
                     ^ -2020662982
                     ^ -511001876;
               }

               long var11;
               switch (var4) {
                  case 1253105569:
                  default:
                     var11 = var3;
                     var4 = -1587732030;
                     var4 = rq.C(var4, -869413725);
                     break;
                  case 1253105570:
                     throw null;
                  case 1253105571:
                     var11 = Math.round(var0);
                     var4 = (
                           Math.max(
                                 Math.max(-1587732030, 237148987) + (1370492754),
                                 -298496842
                              )
                              ^ 1861278280
                        )
                        - (-12997350);
               }

               while (true) {
                  switch (var4) {
                     case 837338027:
                     default:
                        return Long.toString(var11);
                     case 837338028:
                        qD.values();
                        GrimCombatCoordinator.abortEmergencyMainhandBridge(Long.parseUnsignedLong("1iev7vneff42k", 32) ^ 1818301952094081109L);
                        var4 = (-1482178044) / (6) * -1769832573 - -238634020
                           ^ -1487732352
                           ^ -1005183223;
                  }
               }
            case 765893345:
               Locale var10000 = Locale.ROOT;
               String var10001 = "%." + var2 + "f";
               Object[] var10002 = new Object[1];
               var10002[0] = var0;
               return String.format(var10000, var10001, var10002);
            case 765893346:
               throw null;
         }
      }
   }

   public static String d(double var0, int var2, int var3) {
      label94: {
         int var9 = Math.max(Math.max(-1283153076, 176925591), 1671341566)
            + -1166694667;
         Boolean var4;
         switch (var9) {
            case 504646899:
            default:
               var4 = bY.g(var0);
               if (var4 != null) {
                  var9 = Math.max(-491749951, -1993503770) * 631312413
                     - -1602176153;
               } else {
                  var9 = (1634027732 ^ -1401051180 ^ 1531380227)
                     - -484463685
                     + 1568297513;
               }
               break;
            case 504646900:
               break label94;
         }

         int var10000;
         label90:
         while (true) {
            switch (var9) {
               case 280662897:
                  if (Double.isFinite(var0)) {
                     var9 = Math.max((1763458790) / (16), -1848072740)
                        + (701195562)
                        - 530748836;
                  } else {
                     var9 = 968897218;
                     var9 = rq.o(var9, -2028069711);
                  }
                  break;
               case 280662898:
                  var10000 = 0;
                  var9 = Math.max(
                        Math.max(
                           -174924120 + -1562652510, -1936038656
                        ),
                        1630613229
                     )
                     + (-1618009622);
                  break label90;
               case 280662899:
                  var10000 = 0;
                  var9 = Math.max(
                        Math.max(
                           -174924120 + (-1562652510), -1936038656
                        ),
                        1630613229
                     )
                     + -1618009622;
                  break label90;
               case 280662900:
                  if (Math.abs(var0) >= Double.longBitsToDouble(Long.parseUnsignedLong("5t14jf7mf1q1o", 32) ^ 2128224107513571384L)) {
                     var9 = Math.max(
                           ((968897218) - (1089960610)) * 244256229
                              ^ 1419718306,
                           -124904187
                        )
                        ^ 316926327;
                  } else {
                     var9 = Math.max(1849358616 ^ 1488890782, 118865194)
                           / (3)
                        ^ 43419888;
                  }
                  break;
               case 280662901:
                  var10000 = 1;
                  var9 = -682459538;
                  var9 = rq.p(var9, 12333228);
                  break label90;
               case 280662902:
               default:
                  if (!var4) {
                     var9 = -931571033;
                     var9 = rq.m(var9, -1653675542);
                  } else {
                     var9 = 935688261;
                     var9 = rq.l(var9, 1160451328);
                  }
                  break;
               case 280662903:
                  break label94;
               case 280662904:
                  var10000 = 1;
                  var9 = -682459538;
                  var9 = rq.n(var9, 576716817);
                  break label90;
            }
         }

         String var7;
         switch (var9) {
            case 12603608:
               nu.l(
                  0,
                  1,
                  13,
                  2,
                  Float.intBitsToFloat(1065353216)
               );
            case 12603607:
            default:
               int var5 = var10000;
               if (var5 != 0) {
                  var9 = Math.max(
                        Math.max(-403960716, -900442819) / 2 ^ 473214165,
                        -1412548800
                     )
                     + 2076163251;
               } else {
                  var9 = -1978857737;
                  var9 = rq.q(var9, -2101597541);
               }

               switch (var9) {
                  case 1803708321:
                     ny.r(Double.longBitsToDouble(Long.parseUnsignedLong("87acsuua71hc7", 32) ^ -4358467427203234425L), 14);
                     df.g(
                        (boolean)((int)46989406L ^ true),
                        (boolean)(0),
                        (boolean)((int)2138442580L ^ true),
                        -1
                     );
                  case 1803708322:
                  default:
                     return Double.toString(var0);
                  case 1803708323:
                     String var6 = c(var0, var2);
                     if (e(var6, var3)) {
                        var9 = -1697328417
                              - (1207083360)
                              + 408354024
                           ^ 273858971;
                     } else {
                        var9 = -838893311;
                        var9 = rq.r(var9, -575643232);
                     }

                     switch (var9) {
                        case 2070671354:
                           tn.e(
                              1,
                              3,
                              6,
                              (boolean)(0)
                           );
                           ed.c(
                              Double.longBitsToDouble(Long.parseUnsignedLong("98q1e03g705ni", 32) ^ -6082060715463534862L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("7it8ljc5odia8", 32) ^ 5081491510214969672L)
                           );
                           return "true";
                        case 2070671355:
                           var7 = f(var6);
                           if (e(var7, var3)) {
                              var9 = Math.max(1183830660 ^ -443918240, 1025488319)
                                    / 10
                                 - -540977419;
                           } else {
                              var9 = ((1262758772) + 2026595657) / 11
                                 + (734945599);
                           }
                           break;
                        case 2070671356:
                        default:
                           return var6;
                     }
               }
         }

         while (true) {
            switch (var9) {
               case 643526248:
                  String var8 = g(var0, 1);
                  if (e(var8, var3)) {
                     var9 = -918970993;
                     var9 = rq.t(var9, 1770313761);
                  } else {
                     var9 = -835182315;
                     var9 = rq.s(var9, 1516311419);
                  }

                  while (true) {
                     switch (var9) {
                        case -1583231796:
                           return g(var0, 0);
                        case -1583231795:
                           bI.values();
                           oX.j((boolean)((int)-778271280L ^ true), 1, 100, -2);
                           var9 = 1914745593;
                           var9 = rq.k(var9, -1296540695);
                           break;
                        case -1583231794:
                        default:
                           return var8;
                     }
                  }
               case 643526249:
                  eM.a();
                  var9 = 588549837;
                  var9 = rq.j(var9, -748001811);
                  break;
               case 643526250:
               default:
                  return var7;
            }
         }
      }

      GrimCombatCoordinator.pp$2ef9c39d$bridgeSlot(-1);
      return mK.d(Double.longBitsToDouble(Long.parseUnsignedLong("bh4snlk2f8tsg", 32) ^ 532435950328117136L));
   }

   private static boolean e(String var0, int var1) {
      int var2 = 1214103090;
      var2 = rq.z(var2, -1333363253);

      int var10000;
      label20:
      while (true) {
         switch (var2) {
            case 1354312877:
               var10000 = 1;
               var2 = 827881422;
               var2 = rq.x(var2, 664127078);
               break label20;
            case 1354312878:
               SendMovementPacketsEvent.Post.get();
            case 1354312876:
            default:
               if (UiFont.width(var0) <= var1) {
                  var2 = -479706770;
                  var2 = rq.w(var2, -2090241140);
               } else {
                  var2 = -1539993763 - (2028714909) - (-58310079) + -591243493
                     ^ 1530709045;
               }
               break;
            case 1354312879:
               var10000 = 0;
               var2 = 827881422;
               var2 = rq.y(var2, 909933604);
               break label20;
         }
      }

      switch (var2) {
         case -871912696:
            ct.l(
               3,
               15,
               9,
               1,
               -5,
               64,
               -6,
               13,
               -8,
               2
            );
            sC.Z();
            return (boolean)((int)1072014204L ^ true);
         case -871912695:
         default:
            return (boolean)var10000;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static String f(String var0) {
      int var3 = 1904049405;
      var3 = rq.J(var3, -380816990);

      while (true) {
         switch (var3) {
            case 1688277618:
               iC.x(
                  1,
                  -1,
                  7,
                  -8,
                  1,
                  10
               );
               dk.a();
               var3 = 1365026939;
               var3 = rq.E(var3, 406825226);
               break;
            case 1688277619:
            default:
               String var1 = bY.f(var0);
               if (var1 != null) {
                  var3 = Math.max(-23168917, 661126076)
                     ^ -2089875222
                     ^ -2039736440;
               } else {
                  var3 = (-487217553 - -1522062805 - -268952698) / 12
                     ^ 605895096;
               }

               switch (var3) {
                  case 577037532:
                     ha.b(
                        Double.longBitsToDouble(Long.parseUnsignedLong("edd4j00do411d", 32) ^ 2781697348525491245L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8b8gvec24457d", 32) ^ 4202455981143233773L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3hl9cgepd8p8b", 32) ^ 4095228380315936011L)
                     );
                     return "key";
                  case 577037533:
                     String var10000;
                     label73: {
                        label62: {
                           String var2;
                           label61: {
                              label60: {
                                 try {
                                    var2 = new BigDecimal(var0).stripTrailingZeros().toPlainString();
                                    if (!var2.equals("-0")) {
                                       break label60;
                                    }
                                 } catch (NumberFormatException var6) {
                                    var3 = -1938355587;
                                    var3 = rq.I(var3, -2131451583);
                                    break label62;
                                 }

                                 var3 = Math.max(1108827458, -1794162830)
                                    + -1836288619
                                    - -593282236;
                                 break label61;
                              }

                              var3 = -594280627;
                              var3 = rq.G(var3, -842850912);
                           }

                           label55:
                           while (true) {
                              switch (var3) {
                                 case -134178926:
                                    jA.e(
                                       Float.intBitsToFloat(1120403456),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("67cqmqd64okg0", 32) ^ 7184181296104231424L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1v5q7af0smnag", 32) ^ 2339416956501450064L)
                                    );
                                    KeyModifiers.bitOf(1);
                                    var3 = Math.max(Math.max(1303406596, -1288357995), 680657681)
                                       - -2007845720;
                                    break;
                                 case -134178925:
                                 default:
                                    try {
                                       var10000 = "0";
                                    } catch (NumberFormatException var5) {
                                       var3 = -1938355587;
                                       var3 = rq.I(var3, -2131451583);
                                       break label55;
                                    }

                                    var3 = (Math.max(1339467297, 178643905) - -1058219123)
                                          / (6)
                                       - (1067025787);
                                    break label73;
                                 case -134178924:
                                    try {
                                       var10000 = var2;
                                    } catch (NumberFormatException var4) {
                                       var3 = -1938355587;
                                       var3 = rq.I(var3, -2131451583);
                                       break label55;
                                    }

                                    var3 = 1339467297;
                                    var3 = rq.H(var3, 511010400);
                                    break label73;
                              }
                           }
                        }

                        while (true) {
                           switch (var3) {
                              case 1541838923:
                              default:
                                 return var0;
                              case 1541838924:
                                 iO.q(
                                    Float.intBitsToFloat(1082130432),
                                    Float.intBitsToFloat(0),
                                    Float.intBitsToFloat(0)
                                 );
                                 mK.c(Double.longBitsToDouble(Long.parseUnsignedLong("9l40t9qliopag", 32) ^ -2681579879405951664L));
                                 var3 = 1620444395;
                                 var3 = rq.F(var3, 332311843);
                           }
                        }
                     }

                     switch (var3) {
                        case -1383239266:
                        default:
                           return var10000;
                        case -1383239265:
                           throw null;
                     }
                  case 577037534:
                  default:
                     return var1;
               }
         }
      }
   }

   public static String g(double var0, int var2) {
      int var13 = 676635369;
      var13 = rq.ab(var13, 684438911);
      switch (var13) {
         case -1306298165:
            pq.v(Double.longBitsToDouble(Long.parseUnsignedLong("9hor4c4llkuj", 32) ^ 4262405409624216531L));
            sY.b();
         case -1306298166:
         default:
            double[] var3 = bY.d(var0, var2);
            if (var3 != null) {
               var13 = 528995142;
               var13 = rq.L(var13, 914970059);
            } else {
               var13 = -647106204;
               var13 = rq.K(var13, 1413442620);
            }

            switch (var13) {
               case 1923626797:
                  lw.c(2);
               case 1923626799:
               default:
                  double var14 = var3[0];
                  int var15 = (int)var3[1];
                  if (var3[2] > Double.longBitsToDouble(Long.parseUnsignedLong("c7tuks1fro2ee", 32) ^ -281522391543445042L)) {
                     var13 = Math.max((1666761007) - (-653383414), -574156434)
                           * (223869517)
                        - 565476170;
                  } else {
                     var13 = -420353770;
                     var13 = rq.M(var13, 497548448);
                  }

                  int var47;
                  switch (var13) {
                     case 2090020554:
                        throw null;
                     case 2090020555:
                        var47 = 0;
                        var13 = 185803080;
                        var13 = rq.N(var13, -1104667835);
                        break;
                     case 2090020556:
                     default:
                        var47 = 1;
                        var13 = Math.max(185803080, -1134363704) ^ -148751214;
                  }

                  switch (var13) {
                     case -63889958:
                     default:
                        int var16 = var47;
                        Locale var48 = Locale.ROOT;
                        String var52 = "%." + Math.max(0, var2) + "f";
                        Object[] var54 = new Object[1];
                        var54[0] = var14;
                        String var17 = f(String.format(var48, var52, var54));
                        String[] var49 = new Strin"0";
                        var49[0] = "";
                        var49[1] = "K";
                        var49[2] = "M";
                        var49[3] = "B";
                        var49[4] = "T";
                        String[] var9 = var49;
                        StringBuilder var50 = new StringBuilder();
                        if (var16 != 0) {
                           var13 = -261625672 * -1112695535
                              - -1395344574
                              - (1134952982);
                        } else {
                           var13 = -1127096208
                                 - (742390482)
                                 + (-232225568)
                                 - (61665229)
                              ^ -1552812976;
                        }

                        switch (var13) {
                           case -595816736:
                           default:
                              var52 = "-";
                              var13 = ((-1180864055) - 673373709 ^ 555264701)
                                    + (2134439009)
                                 ^ 842491046;
                              break;
                           case -595816735:
                              var52 = "";
                              var13 = -1180864055;
                              var13 = rq.O(var13, 359773889);
                              break;
                           case -595816734:
                              throw null;
                        }

                        switch (var13) {
                           case 497830339:
                              qk.g(Double.longBitsToDouble(Long.parseUnsignedLong("65k7p4fli2bq7", 32) ^ 6710637377446031175L));
                              return iu.E(Double.longBitsToDouble(Long.parseUnsignedLong("523g6qs48gqra", 32) ^ 7997837508887473002L));
                           case 497830340:
                           default:
                              return var50.append(var52).append(var17).append(var9[var15]).toString();
                        }
                     case -63889957:
                        throw null;
                  }
               case 1923626798:
                  double var4 = Math.abs(var0);
                  String[] var10000 = new String[5];
                  var10000[0] = "";
                  var10000[1] = "K";
                  var10000[2] = "M";
                  var10000[3] = "B";
                  var10000[4] = "T";
                  String[] var6 = var10000;
                  int var7 = 0;
                  var13 = -219431972;
                  var13 = rq.P(var13, 1968060276);

                  while (true) {
                     switch (var13) {
                        case -1335218451:
                           if (var4 >= Double.longBitsToDouble(Long.parseUnsignedLong("kv58al1tvre8", 32) ^ 5400915831055969736L)) {
                              var13 = 1614808058;
                              var13 = rq.T(var13, 1917617974);
                           } else {
                              var13 = 127538890;
                              var13 = rq.S(var13, -1741172166);
                           }
                           break;
                        case -1335218450:
                           double var8 = Math.pow(Double.longBitsToDouble(Long.parseUnsignedLong("ci2d6q3er5m6j", 32) ^ -8562003900558550829L), var2);
                           double var10 = Math.rint(var4 * var8) / var8;
                           if (var10 >= Double.longBitsToDouble(Long.parseUnsignedLong("89mgaaintvqm5", 32) ^ -4299448541666874683L)) {
                              var13 = ((569279409) + 109652376) / (9) + 398513281;
                           } else {
                              var13 = ((156212294) * (-492114131) + 602071821)
                                    / (9)
                                 ^ 1056283027
                                 ^ -730305929;
                           }

                           while (true) {
                              switch (var13) {
                                 case 473950144:
                                    FlightBridge.noSneak();
                                    iC.n(
                                       -6,
                                       -5,
                                       1,
                                       -7
                                    );
                                    var13 = (Math.max(-1902454801, -431475308) + (-1389213962))
                                          / (10)
                                       ^ 1194431487;
                                    break;
                                 case 473950145:
                                    var10 = Math.rint(var10 / Double.longBitsToDouble(Long.parseUnsignedLong("cd4lbhckcg6jb", 32) ^ -8782604715385415061L) * var8) / var8;
                                    var7++;
                                    var13 = (156212294 * (-492114131) + (602071821)) / (9)
                                       ^ 1056283027
                                       ^ -730305929;
                                    break;
                                 case 473950146:
                                 default:
                                    if (var7 < var6.length - (1)) {
                                       var13 = 1864981439 - (1391031294);
                                    } else {
                                       var13 = 156212294;
                                       var13 = rq.V(var13, -750599174);
                                    }
                                    break;
                                 case 473950147:
                                    Locale var45 = Locale.ROOT;
                                    String var10001 = "%." + Math.max(0, var2) + "f";
                                    Object[] var10002 = new Object[1];
                                    var10002[0] = var10;
                                    String var12 = f(String.format(var45, var10001, var10002));
                                    StringBuilder var46 = new StringBuilder();
                                    if (var0 < Double.longBitsToDouble(Long.parseUnsignedLong("7v1v2qot8kha7", 32) ^ 9189562974405805383L)) {
                                       var13 = 1920278815;
                                       var13 = rq.X(var13, -733414494);
                                    } else {
                                       var13 = -917555934;
                                       var13 = rq.W(var13, 1093109542);
                                    }

                                    while (true) {
                                       switch (var13) {
                                          case 1568893087:
                                             return "false";
                                          case 1568893088:
                                          default:
                                             if (var10 > Double.longBitsToDouble(Long.parseUnsignedLong("d7kgokitpult7", 32) ^ -3183454890796034137L)) {
                                                var13 = (1143681802) * 1792274899 + 1302195556;
                                             } else {
                                                var13 = -917555934;
                                                var13 = rq.Y(var13, -1751382924);
                                             }
                                             continue;
                                          case 1568893089:
                                             var10001 = "";
                                             var13 = -1122717697;
                                             var13 = rq.aa(var13, 1636362198);
                                             break;
                                          case 1568893090:
                                             var10001 = "-";
                                             var13 = -1122717697;
                                             var13 = rq.Z(var13, 1949606288);
                                       }

                                       while (true) {
                                          switch (var13) {
                                             case -1723470990:
                                             default:
                                                return var46.append(var10001).append(var12).append(var6[var7]).toString();
                                             case -1723470989:
                                                wg.a();
                                                tB.c();
                                                var13 = 1671133750 * 1845085533
                                                   + (142974407);
                                          }
                                       }
                                    }
                              }
                           }
                        case -1335218449:
                           var4 /= Double.longBitsToDouble(Long.parseUnsignedLong("64l12chq4oi3u", 32) ^ 2511709400776591486L);
                           var7++;
                           var13 = -219431972;
                           var13 = rq.U(var13, -1228209623);
                           break;
                        case -1335218448:
                           uJ.i(
                              Double.longBitsToDouble(Long.parseUnsignedLong("db3ghiokg641i", 32) ^ -1549781885138038734L),
                              (boolean)((int)-1845969746L ^ true),
                              Double.longBitsToDouble(Long.parseUnsignedLong("artck1pjcj9k1", 32) ^ 1298606857141200513L),
                              Float.intBitsToFloat(1056964608),
                              (boolean)(1),
                              Double.longBitsToDouble(Long.parseUnsignedLong("8upjer0tfm9vh", 32) ^ 3501107635308668913L)
                           );
                           dq.c(10);
                           var13 = Math.max(-207630825, 211628979) ^ -690362809;
                           break;
                        case -1335218447:
                        default:
                           if (var7 < var6.length - 1) {
                              var13 = 556128035;
                              var13 = rq.R(var13, -462386790);
                           } else {
                              var13 = 127538890;
                              var13 = rq.Q(var13, -430226455);
                           }
                     }
                  }
            }
      }
   }

}
