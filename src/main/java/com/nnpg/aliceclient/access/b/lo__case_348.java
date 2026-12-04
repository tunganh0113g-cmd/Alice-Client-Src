package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.ThudamBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.core.event.events.Render2DEvent;
import com.nnpg.aliceclient.core.keybind.KeyModifiers;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.sketch.SketchDraw;
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import org.joml.Matrix3x2fStack;

public final class lo {
   public static final int a = 24;
   public static final float b = (float) (-Math.PI / 2);
   public static final int c = 160;
   public static final int d = 205;
   public static final int e = -11185589;
   public static final int f = -2131759383;
   public static final int g = -1717001062;
private lo() {
   }

   public static int a() {
      int var0 = 2078871273;
      var0 = pY.ap(var0, -404426002);

      while (true) {
         int var10000;
         switch (var0) {
            case 1568084204:
               var10000 = 1119515;
               var0 = Math.max(613838090, -638433946) - (-679204447);
               break;
            case 1568084205:
               if (fh.g()) {
                  var0 = -776507660 ^ 1734033768 ^ 1775257207 ^ -2108983036;
               } else {
                  var0 = 1577175944;
                  var0 = pY.an(var0, 282220531);
               }
               continue;
            case 1568084206:
               return 16777215;
            case 1568084207:
               var10000 = GuiSettings.get().panel.get().getPacked() & (16777215);
               var0 = 613838090;
               var0 = pY.ao(var0, -102493109);
               break;
            case 1568084208:
            default:
               if (fh.e()) {
                  var0 = -1931207331 / 16 ^ -1514581704;
               } else {
                  var0 = (Math.max(-744853085, 389057150) ^ 778640611)
                     - (-605911632);
               }
               continue;
            case 1568084209:
               return 0;
         }

         while (true) {
            switch (var0) {
               case 1293042537:
               default:
                  return var10000;
               case 1293042538:
                  hQ.a();
                  var0 = 1697924941 * -1268144145 - 167465354;
            }
         }
      }
   }

   public static int b(int var0) {
      int var2 = 1036224291;
      var2 = pY.z(var2, 901243679);

      while (true) {
         switch (var2) {
            case 326883722:
               ThudamBridge.pose(-4563);
               dz.v(1, 1);
            case 326883724:
               return E(-3553862, var0);
            case 326883723:
               int var1 = GuiSettings.get().border.get().getPacked();
               return E(
                  var1,
                  (var1 >>> (24) & (255))
                     * Math.max(0, Math.min(255, var0))
                     / (255)
               );
            case 326883725:
         }

         if (fh.e()) {
            var2 = -2061335639
                  + (-2123251620)
                  + (-1201032141)
                  + (-1177022535)
               ^ 1806556797;
         } else {
            var2 = -34567897;
            var2 = pY.y(var2, -930265874);
         }
      }
   }

   public static int c(int var0) {
      int var1 = -1233294104;
      var1 = pY.ae(var1, -714077161);

      while (true) {
         switch (var1) {
            case -1487441960:
               return E(GuiSettings.get().text.get().getPacked(), var0);
            case -1487441959:
               return ln.a();
            case -1487441958:
            default:
               if (fh.e()) {
                  var1 = -1298517067;
                  var1 = pY.ad(var1, 507606468);
               } else {
                  var1 = -1824678735;
                  var1 = pY.ac(var1, 98236232);
               }
               break;
            case -1487441957:
               return E(-14737633, var0);
         }
      }
   }

   public static int d(int var0) {
      int var1 = -1396174840;
      var1 = pY.aq(var1, 1450204460);

      while (true) {
         switch (var1) {
            case -820143755:
               return E(-11185589, var0);
            case -820143754:
               qk.x(Double.longBitsToDouble(Long.parseUnsignedLong("c4068tkr8en0v", 32) ^ -148397866555581409L));
               sk.j(
                  100,
                  0,
                  10,
                  Double.longBitsToDouble(Long.parseUnsignedLong("284dlhuom4geg", 32) ^ 2009086537544909264L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3d10eo1hhpqti", 32) ^ 3928280994433264562L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8eop5qfk6dead", 32) ^ -8691061263827551923L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7ohp9jei5nmkr", 32) ^ 4331945640031148699L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("an1kt7mm23eri", 32) ^ -7748833220637901966L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6mq1ca4so6jve", 32) ^ 6091167223387475950L)
               );
               return sZ.L();
            case -820143753:
            default:
               if (fh.e()) {
                  var1 = (-709518311) + (-1151402295) ^ 1577649047;
               } else {
                  var1 = ((1472102888) + (1597612435)) * (150478919) * (-1605321639)
                     + -1227726254
                     + (1814938129);
               }
               break;
            case -820143752:
               return E(GuiSettings.get().textMuted.get().getPacked(), var0);
         }
      }
   }

   public static int e(double var0, int var2) {
      int var3 = 1333805099;
      var3 = pY.aR(var3, 500344419);

      while (true) {
         int var10000;
         switch (var3) {
            case 578273272:
               if (fh.e()) {
                  var3 = 447532161;
                  var3 = pY.aP(var3, 921351640);
               } else {
                  var3 = Math.max(-2024584024, -559849827) / 9
                     ^ 1700484258
                     ^ -1150928136;
               }
               continue;
            case 578273273:
            default:
               if (!fh.d()) {
                  var3 = 1210582641;
                  var3 = pY.aO(var3, -893104020);
               } else {
                  var3 = 447532161;
                  var3 = pY.aN(var3, -1641283240);
               }
               continue;
            case 578273274:
               var10000 = D(var0, var2);
               var3 = -349720469;
               var3 = pY.aQ(var3, 1862660285);
               break;
            case 578273275:
               throw null;
            case 578273276:
               var10000 = c(var2);
               var3 = (-349720469) / 16 - -1553173857 + 850482266
                  ^ -485362440
                  ^ -1299859359;
         }

         switch (var3) {
            case -597487526:
               hD.k(
                  (boolean)((int)-455409616L ^ true), (boolean)((int)871516586L ^ true), (boolean)((int)1387661969L ^ true), (boolean)((int)-311473964L ^ true)
               );
               ow.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("90mnb76bn763p", 32) ^ -3433173133329983367L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9m5l4nshjql92", 32) ^ 2663497370473157922L)
               );
            case -597487525:
            default:
               return var10000;
         }
      }
   }

   public static int f(int var0, double var1) {
      int var3 = 326005443;
      var3 = pY.e(var3, -377353662);

      while (true) {
         int var10000;
         switch (var3) {
            case 759018729:
               throw null;
            case 759018730:
               var10000 = b(255);
               var3 = 1980361733;
               var3 = pY.c(var3, -1415522310);
               break;
            case 759018731:
               var10000 = D(var1, var0);
               var3 = 1980361733;
               var3 = pY.d(var3, 162489685);
               break;
            case 759018732:
               if (fh.g()) {
                  var3 = Math.max(-1288692940 * (2088771411), -306370221)
                     + (1065388951);
               } else {
                  var3 = 856205962;
                  var3 = pY.b(var3, -166627469);
               }
               continue;
            case 759018733:
               return b(255);
            case 759018734:
            default:
               if (fh.e()) {
                  var3 = -1752820761;
                  var3 = pY.a(var3, 1794668093);
               } else {
                  var3 = Math.max(2112922761, 70046386) + -1353904029;
               }
               continue;
         }

         switch (var3) {
            case -752860239:
            default:
               return var10000;
            case -752860238:
               throw null;
         }
      }
   }

   public static void g(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8) {
      int var10 = (1813725885) * (-1153232313) ^ -1406102066;

      while (true) {
         switch (var10) {
            case -1064871519:
               return;
            case -1064871518:
               if (fh.g()) {
                  var10 = Math.max(
                           Math.max(-765932750 + (-1364552718), 1287361972),
                           239576222
                        )
                        + 689996942
                     ^ -1252310044;
               } else {
                  var10 = -360777074 * -401063897 - -456896001;
               }
               break;
            case -1064871517:
               n(var0, var1, var2, var3, var4, var5, var6, var7 * (90) / 255, var8);
               var10 = 959641670;
               var10 = pY.p(var10, 1321185205);
               break;
            case -1064871516:
               sL.b(
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)1287437663L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)-1954953061L ^ true),
                  (boolean)(0)
               );
               sO.a();
               var10 = 1752492552;
               var10 = pY.o(var10, 1383976473);
               break;
            case -1064871515:
            default:
               if (fh.e()) {
                  var10 = Math.max(181143314 ^ -1811085140, -1329270035)
                     ^ 1883482954;
               } else {
                  var10 = -139736209
                     - -1641006660
                     + (1404050356)
                     - -1052158695
                     - 727383724;
               }
               break;
            case -1064871514:
               HudDraw.roundedBorder(var0, var1, var2, var3, var4, var5, var6, b(var7));
               var10 = 959641670 + -1085424732 + (-939088457);
               break;
            case -1064871513:
               float var10001 = var1;
               float var10002 = var2;
               float var10003 = var3;
               float var10004 = var4;
               float var10005 = var5;
               int var10006 = E(-14737633, var7);
               float var10007 = Float.intBitsToFloat(1062836634);
               int[] var10008 = new int[3];
               var10008[0] = var3;
               var10008[1] = var4;
               var10008[2] = var5;
               SketchDraw.outline(var0, var10001, var10002, var10003, var10004, var10005, var10006, var10007, Wobble.seed(var10008));
               return;
         }
      }
   }

   public static int h(Render2DEvent var0) {
      return var0.screenWidth;
   }

   public static int i(Render2DEvent var0) {
      return var0.screenHeight;
   }

   public static int j(int var0, int var1, int var2) {
      int var4 = 339425914 * 1353769191 + 1473235777;

      while (true) {
         switch (var4) {
            case -1068740781:
               Integer var3 = ur.c(var0, var1, var2);
               if (var3 != null) {
                  var4 = (Math.max(-710723556, -1468782272) - (1118981216))
                        / 2
                     - (221997966);
                  switch (var4) {
                     case -1136850351:
                        SafeWalkBridge.beginAutoJump();
                     case -1136850352:
                     default:
                        return var3;
                  }
               }

               var4 = 490013319;
               var4 = pY.aH(var4, 676925560);
               break;
            case -1068740780:
               if (var2 <= (4096)) {
                  var4 = -1121353216;
                  var4 = pY.aG(var4, 83513773);
               } else {
                  var4 = 490013319;
                  var4 = pY.aF(var4, 771138087);
               }
               break;
            case -1068740779:
               return l(var0, var1, var2);
            case -1068740778:
               my.q(0);
               return -14205;
            case -1068740777:
            default:
               if (var2 > 0) {
                  var4 = ((-1838955846) * (462035209) ^ -166445834) + 812519640;
               } else {
                  var4 = Math.max(
                        Math.max(490013319, 1802201733) * -103906277, -541716028
                     )
                     - 527024751;
               }
         }
      }
   }

   public static int[] k(int var0, int var1) {
      int var4 = 1826119107;
      var4 = pY.n(var4, 529146050);

      while (true) {
         switch (var4) {
            case -166565171:
               int[] var5 = new int[var0];
               int var3 = 0;
               var4 = -512275788;
               var4 = pY.l(var4, 918934302);

               while (true) {
                  switch (var4) {
                     case 1834528789:
                     default:
                        if (var3 < var0) {
                           var4 = 261012734;
                           var4 = pY.m(var4, 93748286);
                        } else {
                           var4 = ((-110311477) + -1951907301 ^ -1615303457)
                              + (1386957533);
                        }
                        break;
                     case 1834528790:
                        return var5;
                     case 1834528791:
                        var5[var3] = j(var3, var0, var1);
                        var3++;
                        var4 = (
                                 Math.max(-512275788 ^ -1854408248, 31445097)
                                    + (1206450417)
                              )
                              * (-1430030295)
                           ^ -618789536;
                        break;
                     case 1834528792:
                        return new int[0];
                  }
               }
            case -166565170:
               return new int[0];
            case -166565169:
               int[] var2 = ur.d(var0, var1);
               if (var2 == null) {
                  var4 = -1616682517;
                  var4 = pY.k(var4, -1923563972);
                  break;
               }

               var4 = 1650148657 * -1782462921 * 1881458883 * (1160915051)
                  ^ -1186731827;
               switch (var4) {
                  case 1377257161:
                     return new int[0];
                  case 1377257162:
                  default:
                     return var2;
               }
            case -166565168:
               if (var1 <= 4096) {
                  var4 = 843515710;
                  var4 = pY.i(var4, 2046003294);
               } else {
                  var4 = -1616682517;
                  var4 = pY.h(var4, 418216407);
               }
               break;
            case -166565167:
               if (var1 >= 0) {
                  var4 = Math.max((-813020067) - (79313078), 1062776916)
                     + -787269520
                     + (242908804)
                     - 684981368;
               } else {
                  var4 = Math.max(
                           Math.max((-1616682517) + -1054317727, -498519532),
                           -940483283
                        )
                        + (-1482709514)
                     ^ -25624177;
               }
               break;
            case -166565166:
            default:
               if (var0 < 0) {
                  var4 = 1122746069;
                  var4 = pY.g(var4, -1122207094);
               } else {
                  var4 = 566250689;
                  var4 = pY.f(var4, 1394270353);
               }
               break;
            case -166565165:
               ct.A(
                  -0.5,
                  Double.longBitsToDouble(Long.parseUnsignedLong("e9bc0rqp5cmat", 32) ^ 6579056324621261149L),
                  0,
                  5,
                  0,
                  -1,
                  0,
                  0,
                  0
               );
               return new int[0];
            case -166565164:
               if (var0 <= (65536)) {
                  var4 = 1822999570;
                  var4 = pY.j(var4, 492404629);
               } else {
                  var4 = Math.max(
                           Math.max(-1616682517 + -1054317727, -498519532),
                           -940483283
                        )
                        + -1482709514
                     ^ -25624177;
               }
         }
      }
   }

   public static int l(int var0, int var1, int var2) {
      int var6 = Math.max(1080426396, 939224377) ^ 2096484297;

      while (true) {
         int var3;
         switch (var6) {
            case 1016082512:
               var3 = var0 - (var1 - var2) + 1;
               var6 = -1231664016;
               var6 = pY.aM(var6, -2113583864);
               break;
            case 1016082513:
               if (var1 <= 0) {
                  var6 = (-520575836 * (930736681) ^ 1009357738) - 728606106;
               } else {
                  var6 = ((249511022 + 476975635) / (4) ^ -1994767813)
                        / (6)
                     + (1363411640);
               }
               continue;
            case 1016082514:
               var2 = Math.min(var2, var1 / 2);
               if (var0 < var2) {
                  var6 = 756026579 + (-1811780165) - (-2071836101);
               } else {
                  var6 = 853264849;
                  var6 = pY.aK(var6, 576821183);
               }
               continue;
            case 1016082515:
               var3 = var2 - var0;
               var6 = ((-1231664016) + -697828176) / 9 ^ -1533197138;
               break;
            case 1016082516:
               return 0;
            case 1016082517:
            default:
               if (var2 > 0) {
                  var6 = 487359093;
                  var6 = pY.aJ(var6, 524452091);
               } else {
                  var6 = -520575836;
                  var6 = pY.aI(var6, -946148950);
               }
               continue;
            case 1016082518:
               throw null;
            case 1016082519:
               if (var0 >= var1 - var2) {
                  var6 = -155274064 * (2039922705) - 1019072352;
               } else {
                  var6 = -278768922;
                  var6 = pY.aL(var6, 1381069064);
               }
               continue;
            case 1016082520:
               return 0;
         }

         switch (var6) {
            case 1470494310:
               vE.l(
                  -1,
                  1,
                  0,
                  -1,
                  0,
                  0,
                  0,
                  -7,
                  0,
                  0
               );
            case 1470494309:
            default:
               double var4 = var2
                  - Math.sqrt(
                     Math.max(
                        Double.longBitsToDouble(Long.parseUnsignedLong("i8ftbh61o9m", 32) ^ 20565174794641718L),
                        var2 * var2
                           - (var3 - Double.longBitsToDouble(Long.parseUnsignedLong("866lve08uknup", 32) ^ -4829337162343620647L))
                              * (var3 - Double.longBitsToDouble(Long.parseUnsignedLong("fekg2oikbovlv", 32) ^ -3985119676601696577L))
                     )
                  );
               return (int)Math.round(var4);
         }
      }
   }

   public static void m(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var10 = -363143846 / (13) / (4) ^ -803760372;

      while (true) {
         switch (var10) {
            case 797108120:
               if (var4 > 0) {
                  var10 = Math.max(1270408738 - (1154649672), -1024836039)
                        + (-164813900)
                     ^ -762209263;
               } else {
                  var10 = Math.max(
                        (-935270744) - (224751078) + 1342572125, 1231602644
                     )
                     ^ 1726620744;
               }
               break;
            case 797108121:
               var0.fill(var1, var2, var1 + var3, var2 + var4, var6);
               return;
            case 797108122:
               var5 = Math.min(var5, Math.min(var3, var4) / 2);
               if (var5 <= 0) {
                  var10 = 1381512490;
                  var10 = pY.at(var10, 580221506);
               } else {
                  var10 = 367483104 - (18492903) + 448117922;
               }
               break;
            case 797108123:
               int var7 = 0;
               var10 = (1672055428 + (-1418247697)) / (5)
                  ^ -2035724967;

               label80:
               while (true) {
                  switch (var10) {
                     case -2052079085:
                     default:
                        if (var7 < var5) {
                           var10 = -1859305699;
                           var10 = pY.av(var10, -1970713740);
                        } else {
                           var10 = 79637855;
                           var10 = pY.au(var10, 1529766148);
                        }
                        break;
                     case -2052079084:
                        var0.fill(var1, var2 + var7, var1 + var3, var2 + var4 - var7, var6);
                        var10 = -313266529;
                        var10 = pY.aD(var10, -714397851);
                        break;
                     case -2052079083:
                        int var8 = j(var7, var4, var5);
                        if (var8 == 0) {
                           var10 = 578791049;
                           var10 = pY.ax(var10, 1635737173);
                        } else {
                           var10 = 845351067;
                           var10 = pY.aw(var10, -1014201397);
                        }

                        switch (var10) {
                           case 80260253:
                           default:
                              var10 = Math.max(79637855, 1981288514) + 261599701;
                              continue;
                           case 80260254:
                              int var9 = var7 + (1);
                              var10 = -795552091;
                              var10 = pY.ay(var10, 190715750);

                              while (true) {
                                 switch (var10) {
                                    case -1400687712:
                                       bp.k(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("mjqsrst8f9gg", 32) ^ -5422513312501357040L),
                                          1.0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("e8mvtel93lpkb", 32) ^ -2613216478425848181L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("bc419p24aht81", 32) ^ 716118282014881025L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("43jsm092htpsr", 32) ^ 138369150058686363L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("37sqpnpeoi4ib", 32) ^ 3743434389422936651L)
                                       );
                                       return;
                                    case -1400687711:
                                    default:
                                       if (var9 < var5) {
                                          var10 = -2000195198;
                                          var10 = pY.aA(var10, 1068703008);
                                       } else {
                                          var10 = 764709428;
                                          var10 = pY.az(var10, -1488765762);
                                       }
                                       break;
                                    case -1400687710:
                                       var9++;
                                       var10 = -795552091 ^ 1315092785 ^ 846552117;
                                       break;
                                    case -1400687709:
                                       var0.fill(var1 + var8, var2 + var7, var1 + var3 - var8, var2 + var9, var6);
                                       var0.fill(var1 + var8, var2 + var4 - var9, var1 + var3 - var8, var2 + var4 - var7, var6);
                                       var7 = var9;
                                       var10 = 1927750662;
                                       var10 = pY.aC(var10, 836682440);
                                       continue label80;
                                    case -1400687708:
                                       if (j(var9, var4, var5) == var8) {
                                          var10 = 1185034790 * (734224697) + (-395074772);
                                       } else {
                                          var10 = 764709428;
                                          var10 = pY.aB(var10, 1101846588);
                                       }
                                 }
                              }
                           case 80260255:
                              return;
                        }
                     case -2052079081:
                        if (var4 - 2 * var7 > 0) {
                           var10 = (
                                 Math.max(-1146662186, -1310782707) - (1934952410)
                                    ^ 514531356
                              )
                              + 783701812;
                        } else {
                           var10 = Math.max(-313266529 / 4, 449033423)
                                 * 1121013783
                                 / 16
                              - 1929481428;
                        }
                        break;
                     case -2052079080:
                        wa.j(Long.parseUnsignedLong("bmv82na4ve99o", 32) ^ -4936786616326347428L);
                        pG.J(
                           100.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("2nn5la459e1no", 32) ^ 1453736139408475896L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cqrha1u8n01t7", 32) ^ -964287023857793113L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5853erq6e1itd", 32) ^ 1446903282418109357L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1fjcolfehlo7", 32) ^ -4661668969325209849L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("33fkbehpp0qup", 32) ^ 8196141704132193241L)
                        );
                     case -2052079082:
                        return;
                  }
               }
            case 797108124:
               return;
            case 797108125:
            default:
               if (var3 > 0) {
                  var10 = 1133159627 - (1569858331) + 1233806824;
               } else {
                  var10 = Math.max(
                        -935270744 - (224751078) + (1342572125),
                        1231602644
                     )
                     ^ 1726620744;
               }
               break;
            case 797108126:
               qk.j(Double.longBitsToDouble(Long.parseUnsignedLong("dv4cvtck6127o", 32) ^ -6948596917712418568L));
               var10 = 1175769739;
               var10 = pY.ar(var10, -253226083);
               break;
            case 797108127:
               if (var6 >>> (24) == 0) {
                  var10 = -935270744;
                  var10 = pY.as(var10, -1733804370);
               } else {
                  var10 = (
                           -1543054055
                              + (-603777117)
                              + 77822074
                              + (-196302261)
                        )
                        * (662842169)
                     + (-1486946079);
               }
         }
      }
   }

   public static void n(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8) {
      int var19 = 297582680;
      var19 = pY.bp(var19, -354253495);

      while (true) {
         switch (var19) {
            case -1536623353:
               var5 = Math.min(var5, Math.min(var3, var4) / (2));
               int var10 = Math.max(0, var5 - var6);
               int var11 = var4 - 2 * var6;
               if (var11 <= 0) {
                  var19 = 28351188;
                  var19 = pY.ba(var19, 384492185);
               } else {
                  var19 = -760447847;
                  var19 = pY.aZ(var19, -424633705);
               }

               label114:
               switch (var19) {
                  case -206599713:
                     break;
                  case -206599712:
                     int var12 = 0;
                     var19 = -1323375495 - (-534843059) ^ -1314147439;

                     while (true) {
                        switch (var19) {
                           case 1632911546:
                              iu.g(-1, 3);
                              var19 = Math.max(-1998246018, 1431270550) - (1530409626);
                              break;
                           case 1632911547:
                              int var22 = j(var12, var4, var5);
                              o(var0, var1 + var22, var2 + var12, var1 + var3 - var22, var2 + var12 + (1), var1, var3, var7, var8);
                              int var23 = var4 - (1) - var12;
                              int var24 = j(var23, var4, var5);
                              o(var0, var1 + var24, var2 + var23, var1 + var3 - var24, var2 + var23 + 1, var1, var3, var7, var8);
                              var12++;
                              var19 = -1323375495 - (-534843059) ^ -1314147439;
                              break;
                           case 1632911548:
                              var12 = r(0, var3, var7, var8);
                              int var13 = r(var3 - (1), var3, var7, var8);
                              int var14 = Math.max(var6, var5);
                              int var15 = var6;
                              var19 = 1468183143;
                              var19 = pY.bd(var19, -417265924);

                              label131:
                              while (true) {
                                 switch (var19) {
                                    case 1388157399:
                                       FluidWork.preferIce();
                                       var19 = -217937966;
                                       var19 = pY.aU(var19, -947422563);
                                       break;
                                    case 1388157400:
                                    default:
                                       if (var15 < var4 - var6) {
                                          var19 = (
                                                ((-1828969889) + -1928446601) * (-870529515)
                                                   ^ 1787811673
                                             )
                                             + 1202956467
                                             - (-1243298127);
                                       } else {
                                          var19 = (416250737 * 2064504935 ^ 1909858569)
                                             + -1371095764
                                             - (1175602896);
                                       }
                                       break;
                                    case 1388157401:
                                       int var16 = j(var15, var4, var5);
                                       int var17 = var6 + j(var15 - var6, var11, var10);
                                       int var18 = var15 + 1;
                                       var19 = 1608488305;
                                       var19 = pY.be(var19, 1299829976);

                                       while (true) {
                                          switch (var19) {
                                             case -1055804912:
                                                if (var17 > var16) {
                                                   var19 = 185179778;
                                                   var19 = pY.bo(var19, 1220600977);
                                                } else {
                                                   var19 = -1714085152;
                                                   var19 = pY.bn(var19, 868130109);
                                                }
                                                break;
                                             case -1055804911:
                                                var0.fill(var1 + var16, var2 + var15, var1 + var17, var2 + var18, var12);
                                                var0.fill(var1 + var3 - var17, var2 + var15, var1 + var3 - var16, var2 + var18, var13);
                                                var19 = -1714085152 ^ 976813244 ^ 1660709958;
                                                break;
                                             case -1055804910:
                                                if (var17 != var6) {
                                                   var19 = (1923629036 + (1946143339) ^ 762974974)
                                                      - 477121208
                                                      - (-296739879);
                                                } else {
                                                   var19 = Math.max(
                                                         Math.max(-571142039, 2015097830),
                                                         1354943887
                                                      )
                                                      ^ 254285023
                                                      ^ -1239263956;
                                                }
                                                break;
                                             case -1055804909:
                                                if (var16 == 0) {
                                                   var19 = -120361589;
                                                   var19 = pY.bi(var19, 2046443080);
                                                } else {
                                                   var19 = -1262302630;
                                                   var19 = pY.bh(var19, -454017924);
                                                }
                                                break;
                                             case -1055804908:
                                                var18++;
                                                var19 = 1608488305;
                                                var19 = pY.bm(var19, -439146081);
                                                break;
                                             case -1055804907:
                                                var18 = var4 - var14;
                                                var19 = Math.max(1608488305, 869704465)
                                                   ^ -2035390759
                                                   ^ 408961457;
                                                break;
                                             case -1055804906:
                                                if (var18 >= var14) {
                                                   var19 = (
                                                         Math.max(-661337712, 1012861307) ^ 1087782778
                                                      )
                                                      - -1149795355;
                                                } else {
                                                   var19 = 1288253990;
                                                   var19 = pY.bf(var19, 1006659579);
                                                }
                                                break;
                                             case -1055804905:
                                                var19 = Math.max(
                                                      -129167045
                                                         / (13)
                                                         * -1975409407,
                                                      430964996
                                                   )
                                                   + (-1486769908);
                                                break;
                                             case -1055804904:
                                                var19 = Math.max(
                                                      -129167045
                                                         / 13
                                                         * -1975409407,
                                                      430964996
                                                   )
                                                   + (-1486769908);
                                                break;
                                             case -1055804903:
                                             default:
                                                if (var18 < var4 - var6) {
                                                   var19 = (-996686325)
                                                         / (2)
                                                         * (-920392849)
                                                      - -955367548;
                                                } else {
                                                   var19 = Math.max(
                                                         -129167045
                                                            / (13)
                                                            * (-1975409407),
                                                         430964996
                                                      )
                                                      + -1486769908;
                                                }
                                                break;
                                             case -1055804902:
                                                var15 = var18;
                                                var19 = (
                                                      Math.max(1468183143, 878750279) / (8)
                                                         ^ -120735397
                                                   )
                                                   + 1618979521;
                                                continue label131;
                                             case -1055804901:
                                                if (var6 + j(var18 - var6, var11, var10) != var17) {
                                                   var19 = (333190429 + 59237918) / (16)
                                                      + (-1080331676);
                                                } else {
                                                   var19 = -783244947;
                                                   var19 = pY.bl(var19, -556746115);
                                                }
                                                break;
                                             case -1055804900:
                                                if (var18 < var4 - var14) {
                                                   var19 = -1346769375;
                                                   var19 = pY.bg(var19, 355566731);
                                                } else {
                                                   var19 = 1288253990 ^ 1882716821 ^ -34637138;
                                                }
                                                break;
                                             case -1055804899:
                                                if (j(var18, var4, var5) == var16) {
                                                   var19 = 498427945;
                                                   var19 = pY.bk(var19, 2033291800);
                                                } else {
                                                   var19 = -1262302630;
                                                   var19 = pY.bj(var19, -1486895657);
                                                }
                                                break;
                                             case -1055804898:
                                                break label114;
                                          }
                                       }
                                    case 1388157402:
                                       return;
                                 }
                              }
                           case 1632911549:
                           default:
                              if (var12 < var6) {
                                 var19 = 1031730090;
                                 var19 = pY.bc(var19, 949269611);
                              } else {
                                 var19 = 786150723;
                                 var19 = pY.bb(var19, -637306681);
                              }
                        }
                     }
                  case -206599711:
                  default:
                     o(var0, var1, var2, var1 + var3, var2 + var4, var1, var3, var7, var8);
                     return;
               }

               O.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fs3u9dckmghlp", 32) ^ -4751357619759200583L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fs6q90e290lic", 32) ^ 4749970511450101324L),
                  -0.5,
                  Double.longBitsToDouble(Long.parseUnsignedLong("edj7015tcouhp", 32) ^ -2793111337557001671L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1bpgbqqgvmgm9", 32) ^ 6189647754335830729L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2d59b8g55tmkn", 32) ^ 1829916394827733655L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2frm8gsff4f32", 32) ^ 1738046988876921954L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4lut2f2lfuq15", 32) ^ -789358670524749787L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a506miks29j5h", 32) ^ -7101940675982865231L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bg3j271o9bj66", 32) ^ 576005796896558278L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("249nke98og7tg", 32) ^ 2150174643947315120L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5uda1d01garuv", 32) ^ 6860461522351910879L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cgf9v8826a29c", 32) ^ -590746423341545172L)
               );
               mj.g(
                  8,
                  Double.longBitsToDouble(Long.parseUnsignedLong("47al2nn65koec", 32) ^ 255758214914269644L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9cuvs68gjpb9l", 32) ^ -2999401534569272011L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8n3k6p1f3mn35", 32) ^ -5440763104684450715L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("21u25ajica93u", 32) ^ -6987258590947629954L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("aua0af941gno6", 32) ^ -1213708579264504058L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b9pqtsc9k3pm0", 32) ^ 799210688743597760L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2kvk31gr2afau", 32) ^ 1553323009960656222L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9lb8fs6kdien6", 32) ^ -2689475940595451162L)
               );
               return;
            case -1536623352:
            default:
               if (var3 > 0) {
                  var19 = -1677607934 / (14) - 1416794209;
               } else {
                  var19 = -1976546871;
                  var19 = pY.aV(var19, -887240461);
               }
               break;
            case -1536623351:
               if (var6 > 0) {
                  var19 = 1480036912
                     - 870186690
                     - (-1006174917)
                     + 2035902275
                     + (-893583467);
               } else {
                  var19 = Math.max(-1976546871, -918527889)
                     - -995235771
                     + (-1582370043)
                     + -30961187;
               }
               break;
            case -1536623350:
               throw null;
            case -1536623349:
               if (var7 <= 0) {
                  var19 = -1976546871;
                  var19 = pY.aY(var19, -2107959043);
               } else {
                  var19 = -1426418704;
                  var19 = pY.aX(var19, 2031549566);
               }
               break;
            case -1536623348:
               return;
            case -1536623347:
               if (var4 > 0) {
                  var19 = 888992825 + (1869351120);
               } else {
                  var19 = -1976546871;
                  var19 = pY.aW(var19, -1290856267);
               }
         }
      }
   }

   public static void o(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8) {
      int var14 = 408097779;
      var14 = pY.bC(var14, 1893749626);

      while (true) {
         switch (var14) {
            case -2001232691:
            default:
               if (var3 > var1) {
                  var14 = -1562150441;
                  var14 = pY.bv(var14, -285306464);
               } else {
                  var14 = (Math.max(1087873663, -871962525) ^ 843333226)
                     + -124089200
                     - -109299462
                     + (386247973);
               }
               break;
            case -2001232690:
               an.l();
               ua.p(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e7apaugf2ufr9", 32) ^ -6653176796542976151L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c53b133ugjr7i", 32) ^ -9039462117110321934L),
                  (boolean)(1)
               );
               return;
            case -2001232689:
               int var10 = Math.max(
                  1,
                  (var3 - var1 + 24 - 1) / (24)
               );
               int var11 = var1;
               int var12 = 1;
               var14 = (-712655238 * (-1292764939) ^ -290948814)
                  + 206722946
                  + 1399977478;

               while (true) {
                  int var10000;
                  switch (var14) {
                     case 1086017912:
                     default:
                        if (var12 <= var10) {
                           var14 = (
                                 (-907712952) - (75840949) + (843183909)
                                    ^ -1860078211
                              )
                              - 633870667;
                        } else {
                           var14 = -341276964;
                           var14 = pY.by(var14, 1365174114);
                        }
                        continue;
                     case 1086017913:
                        var10000 = var1 + (var3 - var1) * var12 / var10;
                        var14 = -694895963;
                        var14 = pY.bA(var14, 1263996650);
                        break;
                     case 1086017914:
                        if (var12 == var10) {
                           var14 = Math.max(
                                 759859287 / (3) * -489569797
                                    + (292352768),
                                 -1247708899
                              )
                              - (1961240481);
                        } else {
                           var14 = 2110458582;
                           var14 = pY.bz(var14, -1223475322);
                        }
                        continue;
                     case 1086017915:
                        throw null;
                     case 1086017916:
                        var10000 = var3;
                        var14 = Math.max(-694895963, 111135239) - -891644957;
                        break;
                     case 1086017917:
                        return;
                  }

                  switch (var14) {
                     case 1002780196:
                     default:
                        int var13 = var10000;
                        p(
                           var0,
                           var11,
                           var2,
                           var13,
                           var4,
                           r(var11 - var5, var6, var7, var8),
                           r(var13 - (1) - var5, var6, var7, var8)
                        );
                        var11 = var13;
                        var12++;
                        var14 = -712655238;
                        var14 = pY.bB(var14, -1671095896);
                        break;
                     case 1002780197:
                        throw null;
                  }
               }
            case -2001232688:
               return;
            case -2001232687:
               if (var4 <= var2) {
                  var14 = 1087873663;
                  var14 = pY.bx(var14, -876715791);
               } else {
                  var14 = 581714001;
                  var14 = pY.bw(var14, 69560220);
               }
         }
      }
   }

   public static void p(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var8 = -526681225;
      var8 = pY.S(var8, 1378315667);

      while (true) {
         switch (var8) {
            case 1293142992:
               if (var5 == var6) {
                  var8 = 215673381;
                  var8 = pY.R(var8, 297747482);
               } else {
                  var8 = 514753609;
                  var8 = pY.Q(var8, -251048962);
               }
               break;
            case 1293142993:
            default:
               if (var3 > var1) {
                  var8 = -7001503;
                  var8 = pY.N(var8, -115576103);
               } else {
                  var8 = 880793700;
                  var8 = pY.M(var8, -1270596109);
               }
               break;
            case 1293142994:
               if (var4 <= var2) {
                  var8 = 880793700;
                  var8 = pY.P(var8, 610533891);
               } else {
                  var8 = -1187569298;
                  var8 = pY.O(var8, -627480452);
               }
               break;
            case 1293142995:
               var0.fill(var1, var2, var3, var4, var5);
               return;
            case 1293142996:
               Matrix3x2fStack var7 = var0.getMatrices();
               var7.pushMatrix();
               var7.translate(var1, var4);
               var7.rotate(Float.intBitsToFloat(-1077342245));
               var0.fillGradient(0, 0, var4 - var2, var3 - var1, var5, var6);
               var7.popMatrix();
               return;
            case 1293142997:
               return;
            case 1293142998:
               throw null;
         }
      }
   }

   public static void q(DrawContext var0, int var1, int var2, int var3, int var4, double var5) {
      int var7 = -702269059;
      var7 = pY.ab(var7, 42175160);

      while (true) {
         switch (var7) {
            case -487903023:
               throw null;
            case -487903022:
            default:
               if (fh.e()) {
                  var7 = 1835945028;
                  var7 = pY.U(var7, -1613511649);
               } else {
                  var7 = 856569770;
                  var7 = pY.T(var7, 1562938933);
               }
               break;
            case -487903021:
               return;
            case -487903020:
               if (fh.g()) {
                  var7 = -74224543;
                  var7 = pY.X(var7, 1532019975);
               } else {
                  var7 = (-1516115192 - -1858794519 ^ 739293024) * 594650595
                     - -540126523;
               }
               break;
            case -487903019:
               return;
            case -487903018:
               float var10001 = var1;
               float var10002 = var3;
               float var10003 = var2 - var1;
               float var10004 = Float.intBitsToFloat(1060320051);
               int var10005 = b(255);
               int[] var10006 = new int[2];
               var10006[0] = var2 - var1;
               var10006[1] = 21;
               SketchDraw.wave(var0, var10001, var10002, var10003, var10004, var10005, Wobble.seed(var10006));
               var7 = (-1768198718) / 11 + -327157681;
               break;
            case -487903017:
               if (var2 > var1) {
                  var7 = -2145704659;
                  var7 = pY.W(var7, 1103792690);
               } else {
                  var7 = -1768198718;
                  var7 = pY.V(var7, 1160763101);
               }
               break;
            case -487903016:
               o(var0, var1, var3, var2, var3 + 1, var1, Math.max(1, var2 - var1), var4, var5);
               return;
            case -487903015:
               if (var2 > var1) {
                  var7 = 546904064;
                  var7 = pY.Z(var7, 901407843);
               } else {
                  var7 = -1156445091;
                  var7 = pY.Y(var7, -1014204936);
               }
               break;
            case -487903014:
               var0.fill(var1, var3, var2, var3 + 1, b(255));
               var7 = -1156445091;
               var7 = pY.aa(var7, 31461255);
         }
      }
   }

   private static int r(int var0, int var1, int var2, double var3) {
      int var5 = fh.c(var3 + (double)var0 / Math.max(1, var1)) & 16777215;
      return Math.max(0, Math.min(255, var2)) << (24) | var5;
   }

   public static void s(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, double var7) {
      int var14 = 257543016 + 301394907 + 1939845375 ^ 498587856;

      while (true) {
         switch (var14) {
            case -1991790450:
               int var9 = Math.min(var4 / (2), var5 / 2);
               int var10 = r(0, var3, var6, var7);
               int var11 = r(var5 - 1, var3, var6, var7);
               o(var0, var1 + var9, var2, var1 + var5 - var9, var2 + var4, var1, var3, var6, var7);
               int var12 = 0;
               var14 = 1742029972;
               var14 = pY.ak(var14, 2075527594);

               while (true) {
                  switch (var14) {
                     case 220686470:
                        throw null;
                     case 220686471:
                        return;
                     case 220686472:
                     default:
                        if (var12 < var9) {
                           var14 = ((1810825891) / (10) ^ 1600155206)
                              - 1216614162;
                        } else {
                           var14 = -1656330449;
                           var14 = pY.al(var14, -90180278);
                        }
                        break;
                     case 220686473:
                        int var13 = j(var12, 2 * var9, var9);
                        var0.fill(var1 + var12, var2 + var13, var1 + var12 + (1), var2 + var4 - var13, var10);
                        var0.fill(var1 + var5 - 1 - var12, var2 + var13, var1 + var5 - var12, var2 + var4 - var13, var11);
                        var12++;
                        var14 = 1742029972;
                        var14 = pY.am(var14, -1903559342);
                  }
               }
            case -1991790449:
               hE.a();
               vS.y(-1, (boolean)(0));
               return;
            case -1991790448:
               return;
            case -1991790447:
               if (var4 <= 0) {
                  var14 = Math.max(825425266, 885849531) ^ 1246126190 ^ -137548475;
               } else {
                  var14 = -416478397;
                  var14 = pY.aj(var14, 1858408893);
               }
               break;
            case -1991790446:
            default:
               if (fh.e()) {
                  var14 = 191057709;
                  var14 = pY.ag(var14, -1196617388);
               } else {
                  var14 = Math.max(147880925 ^ 2030875927, -1412632208)
                     + -553975252
                     - -946855838;
               }
               break;
            case -1991790445:
               x(var0, var1, var2, var3, var4, var5, -6501889, var6);
               return;
            case -1991790444:
               var5 = Math.max(0, Math.min(var3, var5));
               if (var5 > 0) {
                  var14 = 948621098;
                  var14 = pY.ai(var14, -2094586785);
               } else {
                  var14 = 825425266;
                  var14 = pY.ah(var14, -1319008815);
               }
         }
      }
   }

   public static void t(DrawContext var0, int var1, int var2, int var3, int var4, boolean var5, int var6, boolean var7, int var8, double var9) {
      int var12 = 1072083633;
      var12 = pY.x(var12, 652620534);

      while (true) {
         switch (var12) {
            case -879670822:
               kN.a();
            case -879670821:
               v(var0, 0, 0, var1, var2, Math.max(var3, 6), w(var4), var7, var8);
               return;
            case -879670820:
            default:
               if (fh.e()) {
                  var12 = -1127261678;
                  var12 = pY.q(var12, 1238390364);
               } else {
                  var12 = (-1184247417) * (1045108917) - (1282507414);
               }
               break;
            case -879670819:
               int var11 = var8 * Math.max(0, Math.min(255, var4)) / 255;
               if (var7) {
                  var12 = 1397321024 - -1800133827 + -768023655 + 217173503;
               } else {
                  var12 = 330177707 * (-215422373) ^ 1836025173;
               }

               while (true) {
                  switch (var12) {
                     case -1648362602:
                        HudDraw.roundedBorder(
                           var0,
                           1,
                           1,
                           var1 - (2),
                           var2 - 2,
                           Math.max(0, var3 - 1),
                           1,
                           E(16777215, var11 * 12 / (255))
                        );
                        var12 = 759904048;
                        var12 = pY.v(var12, -1648366527);
                        break;
                     case -1648362601:
                        gT.d(Long.parseUnsignedLong("50c9j5f2bumt6", 32) ^ 5778456059970542530L);
                     case -1648362600:
                        if (var5) {
                           var12 = ((743467039) + 1139802787 + (-344551194))
                                 * (-31983635)
                                 / (5)
                              - (1437992988);
                        } else {
                           var12 = Math.max(132582871, -831825907) - (1780945466);
                        }
                        break;
                     case -1648362599:
                        g(var0, 0, 0, var1, var2, var3, var6, var8, var9);
                        var12 = 132582871;
                        var12 = pY.w(var12, -1524489411);
                        break;
                     case -1648362598:
                        GuiDraw.shadow(
                           var0,
                           0,
                           1,
                           var1,
                           var2,
                           var3,
                           var11 / Float.intBitsToFloat(1132396544) * 0.7F
                        );
                        var12 = 330177707;
                        var12 = pY.s(var12, -774149856);
                        break;
                     case -1648362597:
                     default:
                        if (var11 > 0) {
                           var12 = (-5966957 * -466830033 - (-1448341518))
                                 * 612384397
                              - (1482856309);
                        } else {
                           var12 = 330177707;
                           var12 = pY.r(var12, -1703242946);
                        }
                        break;
                     case -1648362596:
                        m(var0, 0, 0, var1, var2, var3, E(a(), var11));
                        if (var11 > 0) {
                           var12 = -2047508146;
                           var12 = pY.u(var12, 340454915);
                        } else {
                           var12 = 759904048;
                           var12 = pY.t(var12, -350172121);
                        }
                        break;
                     case -1648362595:
                        return;
                  }
               }
         }
      }
   }

   public static int u(DrawContext var0, TextRenderer var1, String var2, int var3, int var4, int var5, double var6) {
      int var11 = (599050792 - (1041227306) - -1566807748 + (1786615130))
            / 15
         ^ 1419898277;
      int var8;
      switch (var11) {
         case -1373534810:
            ny.w(
               (boolean)(1),
               (boolean)((int)1151835153L ^ true),
               (boolean)((int)-889814966L ^ true),
               (boolean)((int)-1275361239L ^ true),
               (boolean)((int)1894061161L ^ true),
               Float.intBitsToFloat(1065353216)
            );
            pk.i(9, -1, 0);
            return 0;
         case -1373534809:
         default:
            var8 = var2.codePointCount(0, var2.length());
            if (var8 == 0) {
               var11 = (1090758067 * -1687588125 ^ -2109856992)
                  - (-1752907140)
                  + (-1607371770)
                  - 1785806379;
            } else {
               var11 = -1745583445;
               var11 = pY.bH(var11, 499166553);
            }
      }

      while (true) {
         switch (var11) {
            case -1115032587:
               if (fh.e()) {
                  var11 = -821475695 / 8 + (1378480) ^ 1149223540;
               } else {
                  var11 = 1259678844;
                  var11 = pY.bJ(var11, 2067138983);
               }
               break;
            case -1115032586:
               if (!fh.d()) {
                  var11 = (-81041218) / 6 / 13
                     - 1113993598;
               } else {
                  var11 = -821475695;
                  var11 = pY.bI(var11, -684302097);
               }
               break;
            case -1115032585:
               UiFont.draw(var0, var2, var3, var4, c(var5), (boolean)((int)186052073L ^ true));
               return UiFont.width(var2);
            case -1115032584:
            default:
               return 0;
            case -1115032582:
               gA.a();
               py.z(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5krgae8c1q2bv", 32) ^ 7317797929670740351L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cjnk1gmibhctu", 32) ^ -8512223834689457218L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cr0ss10ioadap", 32) ^ -8249578533609458343L),
                  1,
                  10,
                  7
               );
            case -1115032583:
               Style[] var9 = new Style[var8];
               int var10 = 0;
               var11 = 1289393194 - (1159986149) - 970753151;

               label56:
               while (true) {
                  switch (var11) {
                     case -841346107:
                        iC.h(
                           6,
                           1,
                           -1,
                           0,
                           11,
                           -1
                        );
                        nu.q(
                           -1,
                           2,
                           -1,
                           0,
                           Float.intBitsToFloat(-1082130432)
                        );
                        break label56;
                     case -841346106:
                     default:
                        if (var10 < var8) {
                           var11 = 1544206521
                                    / (16)
                                    / 8
                                    / 3
                                 + -981646905
                              ^ 140545418;
                        } else {
                           var11 = 172919306;
                           var11 = pY.bK(var11, 2122026233);
                        }
                        break;
                     case -841346105:
                        break label56;
                     case -841346104:
                        var9[var10] = UiFont.text("", (boolean)((int)-734772518L ^ true))
                           .getStyle()
                           .withColor(
                              fh.c(var6 + (double)var10 / var8 * Double.longBitsToDouble(Long.parseUnsignedLong("34rdjr6mq3250", 32) ^ 976859914357095315L))
                                 & 16777215
                           );
                        var10++;
                        var11 = (1289393194) - (1159986149) - 970753151;
                  }
               }

               OrderedText var12 = var2x -> {
                  int var3x = 0;

                  for (int var4x = 0; var3x < var2.length(); var4x++) {
                     int var5x = var2.codePointAt(var3x);
                     if (!var2x.accept(var3x, var9[var4x], var5x)) {
                        return (boolean)(0);
                     }

                     var3x += Character.charCount(var5x);
                  }

                  return (boolean)(1);
               };
               if (var5 >= 8) {
                  var11 = (
                           Math.max(-679534061, -1648273197) + (-1524477529)
                              ^ 1404059728
                        )
                        / 11
                     - -50100806;
               } else {
                  var11 = Math.max(
                        1304146928 * -510906407 + (-905330730), 2025113011
                     )
                     - (1948940847);
               }

               while (true) {
                  switch (var11) {
                     case 121887765:
                     default:
                        var0.drawText(var1, var12, var3, var4, E(16777215, var5), (boolean)((int)-863721552L ^ true));
                        var11 = 1304146928;
                        var11 = pY.bL(var11, -1605243506);
                        break;
                     case 121887766:
                        gc.a();
                        kN.g(-3, 255, 0, 15);
                        var11 = -484618214;
                        var11 = pY.bG(var11, -673484337);
                        break;
                     case 121887767:
                        return var1.getWidth(var12);
                  }
               }
         }
      }
   }

   public static void v(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7, int var8) {
      int var12 = 899782339;
      var12 = pY.H(var12, -998590491);
      int var9;

      var12 = switch (var12) {
         default -> {
            var9 = Math.max(0, Math.min(255, var8));
            if (var9 != 0) {
               yield Math.max(
                     1872089637 - (-1260268669) ^ 334048481,
                     -601654934
                  )
                  + 1938874498;
            } else {
               yield Math.max(1510714655 ^ -655523501, -687163464) - -2024383027;
            }
         }
         case -45194739 -> throw null;
      };

      while (true) {
         switch (var12) {
            case 1337219563:
               return;
            case 1337219564:
            default:
               if (var3 > 0) {
                  var12 = (-1831791019) + (942695519) - (2068652231);
               } else {
                  var12 = Math.max(1510714655 ^ -655523501, -687163464)
                     - (-2024383027);
               }
               break;
            case 1337219565:
               if (var4 <= 0) {
                  var12 = 1510714655;
                  var12 = pY.B(var12, 2070016531);
               } else {
                  var12 = 1023865719;
                  var12 = pY.A(var12, 1578835470);
               }
               break;
            case 1337219567:
               ki.d(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(0)
               );
               eH.v(
                  Long.parseUnsignedLong("6p5r77d5j14ct", 32) ^ -7824836381941731742L,
                  Long.parseUnsignedLong("3mlalq61o8opt", 32) ^ 4275417779601171260L,
                  Long.parseUnsignedLong("95vhhsac7td9q", 32) ^ -7854785850796755656L
               );
            case 1337219566:
               int var10 = var6 >>> 24;
               int var11 = var9 * var10 / (255) * (2) / (5);
               int var10006 = E(var6, var9 * var10 / 255);
               int var10007 = E(-14737633, var9);
               if (var7) {
                  var12 = -1372537449;
                  var12 = pY.D(var12, 1374503898);
               } else {
                  var12 = -1740996506;
                  var12 = pY.C(var12, -557205925);
               }

               int var10008;
               label46:
               while (true) {
                  switch (var12) {
                     case -1410624947:
                     default:
                        if (var11 > 0) {
                           var12 = -378731484;
                           var12 = pY.E(var12, -1710380995);
                        } else {
                           var12 = -1740996506 * (-1446557587) - (-1100756704);
                        }
                        break;
                     case -1410624946:
                        var10008 = 0;
                        var12 = 797307844;
                        var12 = pY.G(var12, 1975527915);
                        break label46;
                     case -1410624945:
                        qk.q(2, 4);
                        vS.p(
                           0,
                           5,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("7t1lgl3162jmu", 32) ^ -4506220138275451170L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("68l6plt8lv6ec", 32) ^ 2617956630416824780L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("caljffaca54h", 32) ^ -4176891309954100079L)
                        );
                        var12 = Math.max(
                                 -1042371868 / 9 ^ -597125743, -427626313
                              )
                              + 984014433
                           ^ 1816871819;
                        break;
                     case -1410624944:
                        var10008 = 2;
                        var12 = 797307844;
                        var12 = pY.F(var12, -553802901);
                        break label46;
                  }
               }

               switch (var12) {
                  case 313924192:
                  default:
                     int var10009 = E(-14737633, var11);
                     int[] var10010 = new int[3];
                     var10010[0] = var3;
                     var10010[1] = var4;
                     var10010[2] = var5;
                     SketchDraw.box(var0, var1, var2, var3, var4, var5, var10006, var10007, var10008, var10009, Wobble.seed(var10010));
                     return;
                  case 313924193:
                     return;
               }
         }
      }
   }

   public static int w(int var0) {
      int var1 = -1565137623;
      var1 = pY.bF(var1, -1382212229);

      while (true) {
         switch (var1) {
            case 599631868:
            default:
               if (var0 <= 0) {
                  var1 = -263019512 / (3) * 1161448925 ^ 1195781577;
               } else {
                  var1 = -1386184515;
                  var1 = pY.bE(var1, -1997454582);
               }
               break;
            case 599631869:
               sC.B();
               ap.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9vbgcpm3tu97o", 32) ^ 2332315733911872760L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("47m06sppfqf74", 32) ^ 8946408246612933860L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9fj3hmjf3fgoj", 32) ^ 6332749047672587027L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2ccncr7258ch1", 32) ^ 7380252834422600225L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fo5a6nigcngp0", 32) ^ -282241625675283680L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e5ps0ege1ajll", 32) ^ -6708251883769344331L)
               );
               var1 = -386406748;
               var1 = pY.bD(var1, -1254594709);
               break;
            case 599631870:
               return E(
                  16777215,
                  Math.max(
                     160,
                     Math.min(205, var0 * 3 / (4))
                  )
               );
            case 599631871:
               return 0;
         }
      }
   }

   public static void x(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var11 = ((-1531389064) - (-734372523) + (-1944113714) ^ -1178984479)
         + (290943495);
      int var8;
      switch (var11) {
         case -159439338:
            return;
         case -159439337:
         default:
            var8 = Math.max(0, Math.min(255, var7));
            if (var8 != 0) {
               var11 = 2142911019;
               var11 = pY.br(var11, -162291741);
            } else {
               var11 = 275529533;
               var11 = pY.bq(var11, 1317558306);
            }
      }

      while (true) {
         switch (var11) {
            case -1307664465:
               int var9 = var4 / 2;
               HudDraw.roundedRect(var0, var1, var2, var3, var4, var9, E(-1052951, var8));
               int var10 = Math.max(0, Math.min(var3, var5));
               if (var10 > 0) {
                  var11 = 992629131;
                  var11 = pY.bu(var11, 1058241050);
               } else {
                  var11 = -921955534;
                  var11 = pY.bt(var11, 734155694);
               }

               while (true) {
                  switch (var11) {
                     case 1235960275:
                     default:
                        HudDraw.roundedRect(var0, var1, var2, var10, var4, Math.min(var9, var10 / 2), E(var6, var8));
                        var11 = -921955534
                           - -487976563
                           + -1113420173
                           - 405958943
                           - (1105648932);
                        break;
                     case 1235960276:
                        nX.b();
                        ol.a();
                        var11 = (1255486140) * (-92222281) ^ -1725356933;
                        break;
                     case 1235960277:
                        float var10001 = var1;
                        float var10002 = var2;
                        float var10003 = var3;
                        float var10004 = var4;
                        float var10005 = var9;
                        int var10006 = E(-14737633, var8);
                        float var10007 = Float.intBitsToFloat(1061158912);
                        int[] var10008 = new int[3];
                        var10008[0] = var3;
                        var10008[1] = var4;
                        var10008[2] = 31;
                        SketchDraw.outline(var0, var10001, var10002, var10003, var10004, var10005, var10006, var10007, Wobble.seed(var10008));
                        return;
                  }
               }
            case -1307664464:
               KeyModifiers.bitOf(2);
               S.values();
               return;
            case -1307664463:
               return;
            case -1307664462:
            default:
               if (var3 > 0) {
                  var11 = (Math.max(-1948222389, -1259809490) + 1077220108)
                        * (-1844091097)
                     - -2118118359
                     + (-1290863354);
               } else {
                  var11 = 275529533;
                  var11 = pY.bs(var11, 2114406590);
               }
               break;
            case -1307664461:
               if (var4 <= 0) {
                  var11 = ((275529533 - 2028134308) * 1621887057 ^ -862267018)
                        * (-1398140871)
                     ^ 356383574;
               } else {
                  var11 = (657181724) + (803123623) - -1526997484;
               }
         }
      }
   }

   public static int y(int var0, int var1) {
      int var2 = Math.max(-686313118, -118392659) * (404141271)
         + (-739986078)
         + -584163324;

      while (true) {
         switch (var2) {
            case 597103280:
               return E(var0, var1);
            case 597103281:
            default:
               if (!fh.e()) {
                  var2 = ((-1461656102) - (-1606869966)) * 515306923 ^ 1242982796;
               } else {
                  var2 = (1239002452) / (8) ^ 715925272;
               }
               break;
            case 597103282:
               return c(var1);
            case 597103283:
               oY.l((boolean)((int)290747191L ^ true), Double.longBitsToDouble(Long.parseUnsignedLong("a58burtp17hbc", 32) ^ 2108105598742807916L));
               FluidWork.Step.values();
               var2 = 1167400680;
               var2 = pY.bM(var2, -68251833);
               break;
            case 597103284:
               if (fh.d()) {
                  var2 = (1239002452) / 8 ^ 715925272;
               } else {
                  var2 = -204964022;
                  var2 = pY.bN(var2, 1834478680);
               }
         }
      }
   }

   public static int z(int var0, int var1) {
      int var2 = -1469404855;
      var2 = pY.aE(var2, -1832342144);

      while (true) {
         switch (var2) {
            case 1643783042:
               return dp.a();
            case 1643783043:
            default:
               if (!fh.e()) {
                  var2 = (1223517659) * -1135278741
                     ^ -964295707
                     ^ 530504172
                     ^ 2064588806;
               } else {
                  var2 = Math.max(-196296098, 372985725) + (1856489435)
                     ^ -451332899;
               }
               break;
            case 1643783044:
               return E(var0, var1);
            case 1643783045:
               return d(var1);
            case 1643783046:
               if (fh.d()) {
                  var2 = Math.max(-196296098, 372985725) + 1856489435
                     ^ -451332899;
               } else {
                  var2 = Math.max((-2081619138) - -735551270, -1345074481)
                     - (1306109771);
               }
         }
      }
   }

   public static OrderedText A(Text var0) {
      int var2 = 2120750755;
      var2 = pY.af(var2, 799090918);
      switch (var2) {
         case 368018976:
         default:
            OrderedText var1 = var0.asOrderedText();
            if (!fh.e()) {
               var2 = 1748039856 / (3) ^ 976502793;
            } else {
               var2 = (
                     (-1246605258) - -2078031950 + (925471669) + (-1823238908)
                        ^ 1478786167
                  )
                  - -1952381008;
            }

            switch (var2) {
               case 412007833:
               default:
                  return var1;
               case 412007834:
                  return var1x -> var1.accept((var1xx, var2x, var3x) -> var1x.accept(var1xx, B(var2x), var3x));
               case 412007835:
                  jn.B(
                     1,
                     2,
                     -1,
                     (boolean)(1),
                     100,
                     3
                  );
                  fH.s(
                     14,
                     100,
                     -1,
                     0,
                     0,
                     10,
                     Double.longBitsToDouble(Long.parseUnsignedLong("56cosvm9296b9", 32) ^ 1376163036542572905L)
                  );
                  return null;
            }
         case 368018977:
            throw null;
      }
   }

   private static Style B(Style var0) {
      int var2 = Math.max(-41266942, 2048038327)
         ^ -1390771001
         ^ -1099161656
         ^ 438205296;
      switch (var2) {
         case 1936356807:
            aX.m(
               (boolean)((int)-464461555L ^ true),
               1000,
               (boolean)(0),
               -1,
               -1,
               Double.longBitsToDouble(Long.parseUnsignedLong("70h66gql3l7vb", 32) ^ 3486004393268649963L),
               Double.longBitsToDouble(Long.parseUnsignedLong("72046663lr97", 32) ^ -4866134786521240281L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2s0n6qissr9fh", 32) ^ 3315466077022823921L),
               Double.longBitsToDouble(Long.parseUnsignedLong("el9ithvvukdfv", 32) ^ -3074166822578539009L),
               (boolean)((int)-1627150094L ^ true)
            );
         case 1936356808:
         default:
            TextColor var1 = var0.getColor();
            if (var1 == null) {
               var2 = -910693763;
               var2 = pY.J(var2, 542514096);
            } else {
               var2 = 681752081;
               var2 = pY.I(var2, 170968237);
            }

            int var10001;
            switch (var2) {
               case 144814908:
               default:
                  var10001 = 16777215;
                  var2 = -2037910931;
                  var2 = pY.K(var2, -355754);
                  break;
               case 144814909:
                  var10001 = var1.getRgb();
                  var2 = -2037910931;
                  var2 = pY.L(var2, -1540283826);
                  break;
               case 144814910:
                  sZ.G();
                  bR.m(
                     Double.longBitsToDouble(Long.parseUnsignedLong("7piomoiodvq5", 32) ^ 4325242031472836421L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("1vspe1crhu2km", 32) ^ 2311241659475495574L)
                  );
                  return null;
            }

            switch (var2) {
               case -582084348:
               default:
                  return var0.withColor(C(var10001));
               case -582084347:
                  throw null;
            }
      }
   }

   public static int C(int var0) {
      int var8 = (-2132715688 ^ 1374144224 ^ -1105121933) / 5
         - -984147532
         - -1771964022;
      switch (var8) {
         case -1165880701:
            throw null;
         case -1165880700:
         default:
            int var1 = var0 >> 16 & (255);
            int var2 = var0 >> 8 & 255;
            int var3 = var0 & (255);
            double var4 = (
                  Double.longBitsToDouble(Long.parseUnsignedLong("bont9scblj6rc", 32) ^ -8967639702778029339L) * var1
                     + Double.longBitsToDouble(Long.parseUnsignedLong("8g7b7d0mu2g9e", 32) ^ -5188234885932166836L) * var2
                     + Double.longBitsToDouble(Long.parseUnsignedLong("rreog3tk6flr", 32) ^ 3625669942524594290L) * var3
               )
               / Double.longBitsToDouble(Long.parseUnsignedLong("6h0v9inj6gpjq", 32) ^ 2948742395441211002L);
            if (var4 > Double.longBitsToDouble(Long.parseUnsignedLong("ch699goh6igtj", 32) ^ -616400834013794176L)) {
               var8 = (-1274856752) / (10) / (16) * 1415498465
                  - 961956442;
            } else {
               var8 = -1449638367;
               var8 = pY.aS(var8, 1038608293);
            }

            while (true) {
               switch (var8) {
                  case -733252364:
                     return 13;
                  case -733252363:
                     if (var4 <= Double.longBitsToDouble(Long.parseUnsignedLong("4o48vlmr1ntu2", 32) ^ 8354493614694070210L)) {
                        var8 = 2000441009;
                        var8 = pY.aT(var8, 654356896);
                     } else {
                        var8 = (
                              Math.max(2098469793 - (846681340), -321240714) / (4)
                                 ^ 705308753
                           )
                           - 1684120833;
                     }
                     break;
                  case -733252362:
                     return var0 & (16777215);
                  case -733252361:
                     double var6 = Double.longBitsToDouble(Long.parseUnsignedLong("fk4vbjm5mq84j", 32) ^ -4182740567015481197L) / var4;
                     return (int)Math.round(var1 * var6) << 16
                        | (int)Math.round(var2 * var6) << (8)
                        | (int)Math.round(var3 * var6);
                  case -733252360:
                  default:
                     return 2039583;
               }
            }
      }
   }

   public static int D(double var0, int var2) {
      return E(fh.c(var0), var2);
   }

   public static int E(int var0, int var1) {
      return Math.max(0, Math.min(255, var1)) << (24)
         | var0 & (16777215);
   }

   public static double F() {
      return System.nanoTime()
         / Double.longBitsToDouble(Long.parseUnsignedLong("9cg512c6da0as", 32) ^ -2914554129561616036L)
         * Double.longBitsToDouble(Long.parseUnsignedLong("e7ehm6rq28uh1", 32) ^ -2560009390810248942L)
         * fh.i();
   }

}
