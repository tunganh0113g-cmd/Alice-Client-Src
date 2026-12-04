package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.Widget;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil.Type;

public final class sP extends Widget {
   private static final double a = 0.005235987755982988;
   private final Supplier<Keybind> b;
   private final iv c;
   private Keybind d;
public sP(Supplier<Keybind> var1, iv var2) {
      this.b = Objects.requireNonNull(var1, "value");
      this.c = Objects.requireNonNull(var2, "onBound");
   }

   private boolean a() {
      int var1 = 1954511923;
      var1 = kL.b(var1, -389945847);

      int var10000;
      label29:
      while (true) {
         switch (var1) {
            case -359436047:
               if (hQ.a().g(this.d)) {
                  var1 = Math.max((-510048977) - (780500230), 1018900986)
                        / (5)
                        / 10
                     + -379814064;
               } else {
                  var1 = Math.max(Math.max(-164636926, -1142938747), -770166144)
                        / (16)
                     + -1496681053
                     - (-1147534814);
               }
               break;
            case -359436046:
               var10000 = 0;
               var1 = Math.max(1209141722 * -1709450391, -677332553)
                     / 16
                  ^ 907480618;
               break label29;
            case -359436045:
               var10000 = 1;
               var1 = Math.max((1209141722) * (-1709450391), -677332553) / (16)
                  ^ 907480618;
               break label29;
            case -359436044:
               vl.i(0, -1);
               ClickGuiKey.open();
               var1 = (-1560554720) * 107790927 - (-1670487189) ^ 1135243160;
               break;
            case -359436043:
            default:
               if (this.d != null) {
                  var1 = 935674944;
                  var1 = kL.a(var1, -263212861);
               } else {
                  var1 = Math.max(Math.max(-164636926, -1142938747), -770166144)
                        / (16)
                     + -1496681053
                     - -1147534814;
               }
         }
      }

      while (true) {
         switch (var1) {
            case 883562156:
            default:
               return (boolean)var10000;
            case 883562157:
               vS.w((boolean)((int)-173965235L ^ true), (boolean)(0), (boolean)(1));
               vS.B(
                  Double.longBitsToDouble(Long.parseUnsignedLong("aoq1i2qvcg049", 32) ^ 1411933556452098185L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8271f2vduscsg", 32) ^ -4538450744962042992L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("62rh9qalc5ua7", 32) ^ 6817932870670285127L),
                  1,
                  0,
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("3hb8i4rd0drbk", 32) ^ 8695626413598240116L)
               );
               var1 = ((1546603695 ^ -362486731 ^ -1075015000) - -421657701)
                     / (8)
                  + (1797125766);
         }
      }
   }

   @Override
   public boolean isFocused() {
      return this.a();
   }

   @Override
   public void unfocus() {
      int var1 = -821223316 - (477833903) + (1409661887) ^ 2095050191;

      while (true) {
         switch (var1) {
            case 2051562673:
               return;
            case 2051562674:
               hQ.a().h();
               var1 = (1598730179 + (-987934525)) / 10
                  ^ 2045533369;
               break;
            case 2051562675:
            default:
               if (this.a()) {
                  var1 = -1898108055;
                  var1 = kL.d(var1, 1524011562);
               } else {
                  var1 = -1366184937;
                  var1 = kL.c(var1, 883866501);
               }
               break;
            case 2051562676:
               this.d = null;
               return;
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var7 = -976759770;
      var7 = kL.u(var7, -1991409341);

      while (true) {
         switch (var7) {
            case -1163284864:
               if (var5 == (1)) {
                  var7 = (-1350668673) / (15) + (-1073240278);
               } else {
                  var7 = Math.max(607338552, 29348841)
                        * (1849420621)
                        * -1308021853
                     + (1151382783);
               }
               break;
            case -1163284863:
               if (!this.a()) {
                  var7 = -1742424054;
                  var7 = kL.r(var7, -1130523538);
               } else {
                  var7 = (1006387934 ^ -1136677792 ^ 95884179) / 14
                        + 1331095449
                     ^ -50926508;
               }
               break;
            case -1163284862:
            default:
               if (!this.isHovered(var1, var3)) {
                  var7 = 1810334335 * (601981391) ^ 1295658293;
               } else {
                  var7 = 1134143464;
                  var7 = kL.p(var7, 1392369168);
               }
               break;
            case -1163284861:
               Keybind var6 = this.b.get().copy();
               this.d = var6;
               hQ.a().e(var6, () -> {
                  this.c.accept(var6);
                  this.d = null;
               });
               return (boolean)((int)965197615L ^ true);
            case -1163284860:
               return (boolean)((int)-1567623988L ^ true);
            case -1163284859:
               if (var5 == 0) {
                  var7 = (Math.max(1546567766, -2083598449) ^ -133245024)
                        / 2
                     ^ 1756996986;
               } else {
                  var7 = 1006387934;
                  var7 = kL.q(var7, -1930039800);
               }
               break;
            case -1163284858:
               t.i(
                  100,
                  Double.longBitsToDouble(Long.parseUnsignedLong("6skvudei1gpsr", 32) ^ 3338291487079688091L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3u95k06nf2p0q", 32) ^ -9163501422469094374L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e65s36c0a1cmt", 32) ^ -6686856766637952291L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7ol1o7fms4voc", 32) ^ -4349289510089883892L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c8bb4eig36u5j", 32) ^ -4310678816256984909L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cu0crpk9cahuc", 32) ^ -8142055346223626292L),
                  (boolean)((int)-56468616L ^ true),
                  2
               );
               jA.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dvne2bbhautff", 32) ^ -6931670555847330321L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8od5geip5l8dn", 32) ^ -8343850194355707465L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("acrdqf0llpf9q", 32) ^ -1852744746399908550L)
               );
               return (boolean)(0);
            case -1163284857:
               return (boolean)(0);
            case -1163284856:
               if (!this.a()) {
                  var7 = 1410142008;
                  var7 = kL.t(var7, 1822573095);
               } else {
                  var7 = 607338552;
                  var7 = kL.s(var7, -147186833);
               }
               break;
            case -1163284855:
               this.c.accept(Keybind.none());
               return (boolean)((int)1481078955L ^ true);
         }
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      label117: {
         int var12 = (
               (971819259 + -1638935521) / (16) ^ 2130215303 ^ -1985537867
            )
            - (499112365);
         boolean var6;
         int var7;
         switch (var12) {
            case -316901581:
            default:
               boolean var5 = this.isHovered(var2, var3);
               var6 = this.a();
               var7 = var4.controlRadius();
               GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var7, var4.surface());
               if (var5) {
                  var12 = -1526224709;
                  var12 = kL.v(var12, -1585659615);
               } else {
                  var12 = Math.max(
                        (-1430564132 + (-1833892978)) * -1405314169, -245572179
                     )
                     ^ -1322332851;
               }
               break;
            case -316901580:
               break label117;
         }

         Keybind var10000;
         label113:
         while (true) {
            switch (var12) {
               case -999984471:
                  if (var6) {
                     var12 = 1346098171;
                     var12 = kL.A(var12, 940786439);
                  } else {
                     var12 = 1989293922;
                     var12 = kL.z(var12, -1794037335);
                  }
                  break;
               case -999984470:
                  var10000 = this.b.get();
                  var12 = 2041003463 + (15628962) + (-1573761624);
                  break label113;
               case -999984469:
                  if (var6) {
                     var12 = -878805072;
                     var12 = kL.x(var12, -2114756481);
                  } else {
                     var12 = 662050657;
                     var12 = kL.w(var12, 2100185933);
                  }
                  break;
               case -999984468:
                  cR.o(1, 1000, true);
                  gM.h(0);
               case -999984467:
                  float var8 = Float.intBitsToFloat(1055286886)
                     + Float.intBitsToFloat(1057803469)
                        * (
                           Float.intBitsToFloat(1056964608)
                              + Float.intBitsToFloat(1056964608)
                                 * (float)Math.sin(
                                    System.currentTimeMillis() * Double.longBitsToDouble(Long.parseUnsignedLong("egu3bk8looj2d", 32) ^ -2950673632591493830L)
                                 )
                        );
                  GuiDraw.roundedBorder(var1, this.x, this.y, this.width, this.height, var7, GuiDraw.fade(var4.accent(), var8));
                  var12 = (1352784102) - -1797563955 + 144634768;
                  break;
               case -999984466:
                  GuiDraw.roundedBorder(var1, this.x, this.y, this.width, this.height, var7, var4.border());
                  var12 = 1352784102;
                  var12 = kL.y(var12, 1484235305);
                  break;
               case -999984465:
                  var10000 = null;
                  var12 = 2041003463;
                  var12 = kL.B(var12, -58939675);
                  break label113;
               case -999984464:
               default:
                  GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var7, var4.rowHover());
                  var12 = Math.max(
                        (-1430564132 + (-1833892978)) * (-1405314169), -245572179
                     )
                     ^ -1322332851;
            }
         }

         Keybind var13;
         switch (var12) {
            case 482870800:
               uR.b(
                  16,
                  2,
                  2,
                  64,
                  -1,
                  -1
               );
               return;
            case 482870801:
            default:
               var13 = var10000;
               if (!var6) {
                  var12 = -754475782;
                  var12 = kL.D(var12, -351873580);
               } else {
                  var12 = -1689317270;
                  var12 = kL.C(var12, -1724840170);
               }
         }

         label108:
         while (true) {
            switch (var12) {
               case 164671803:
                  var39 = 1;
                  var12 = -1495506446;
                  var12 = kL.G(var12, 353792309);
                  break label108;
               case 164671804:
                  var39 = 0;
                  var12 = (-1495506446 - 475266840 ^ 927694358) + 1754889199;
                  break label108;
               case 164671805:
               default:
                  if (var13 != null) {
                     var12 = -398263502;
                     var12 = kL.E(var12, -888527080);
                  } else {
                     var12 = Math.max(1376947798, -697987503) - 1212275995;
                  }
                  break;
               case 164671806:
                  break label117;
               case 164671807:
                  if (!var13.isSet()) {
                     var12 = 1376947798;
                     var12 = kL.F(var12, 122911274);
                  } else {
                     var12 = (-1689317270) * (826150319) ^ 2069703498;
                  }
            }
         }

         int var9;
         String var14;
         switch (var12) {
            case 643602618:
               gn.n(
                  2,
                  4,
                  0,
                  1,
                  -1,
                  3
               );
            case 643602619:
            default:
               var9 = var39;
               if (var6) {
                  var12 = -1779397930;
                  var12 = kL.H(var12, 503701922);
               } else {
                  var12 = Math.max(-137850003, -806734240) ^ -1566608246;
               }

               String var40;
               switch (var12) {
                  case 1431824358:
                  default:
                     var40 = "Press a key\u2026";
                     var12 = 325724068;
                     var12 = kL.I(var12, 955799477);
                     break;
                  case 1431824359:
                     var40 = b(var13);
                     var12 = Math.max((325724068) / (3), -1179403442)
                           * -1531311163
                        ^ -514148756
                        ^ 545343568;
                     break;
                  case 1431824360:
                     throw null;
               }

               switch (var12) {
                  case 698209561:
                  default:
                     var14 = var40;
                     var14 = GuiDraw.ellipsize(var14, Math.max(0, this.width - 8));
                     if (var6) {
                        var12 = -1470201262;
                        var12 = kL.J(var12, 1066032247);
                     } else {
                        var12 = (-138275314) * 1422935901 + 457414340;
                     }
                     break;
                  case 698209562:
                     return;
               }
         }

         label102:
         while (true) {
            switch (var12) {
               case 1950579671:
               default:
                  var41 = var4.accent();
                  var12 = Math.max(
                        Math.max(2142418510 * (-932248267), -1393198662), 536891185
                     )
                     ^ 1314916558
                     ^ -1738031702;
                  break label102;
               case 1950579672:
                  var41 = var4.textMutevar12 = Math.max(
                        Math.max(2142418510 * (-932248267), -1393198662),
                        536891185
                     )
                     ^ 1314916558
                     ^ -1738031702;
                  break label102;
               case 1950579673:
                  var41 = var4.text();
                  var12 = 2142418510;
                  var12 = kL.K(var12, -218605768);
                  break label102;
               case 1950579674:
                  if (var9 != 0) {
                     var12 = 1340774817 + (176354624) + (433450231);
                  } else {
                     var12 = Math.max((-1869994798) + -1397181096, 1598181042)
                              / (7)
                           - (2109460625)
                        ^ -73627055;
                  }
                  break;
               case 1950579675:
                  break label117;
            }
         }

         switch (var12) {
            case -167249323:
            default:
               int var11 = var41;
               UiFont.draw(
                  var1,
                  var14,
                  this.x + (this.width - UiFont.width(var14)) / 2,
                  this.y + (this.height - UiFont.lineHeight()) / (2) + 1,
                  var11,
                  (boolean)(0)
               );
               return;
            case -167249322:
               as.f(0);
               return;
         }
      }

      ha.b(
         Double.longBitsToDouble(Long.parseUnsignedLong("2amnm7kuinlvj", 32) ^ -7301753102948116493L),
         Double.longBitsToDouble(Long.parseUnsignedLong("edcpipja6vu4q", 32) ^ 2788628449591294106L),
         Double.longBitsToDouble(Long.parseUnsignedLong("7i3pto8i73rpo", 32) ^ 5111372006133198648L)
      );
      rX.e(
         Double.longBitsToDouble(Long.parseUnsignedLong("4tfe2m8skqp18", 32) ^ 5673905176278033448L),
         Double.longBitsToDouble(Long.parseUnsignedLong("aprjmsuoqki9d", 32) ^ -5985716117238560467L),
         Double.longBitsToDouble(Long.parseUnsignedLong("5ri2ta8u280t6", 32) ^ 7077509422190429094L),
         Double.longBitsToDouble(Long.parseUnsignedLong("7v3ia5mq9lf6i", 32) ^ 9191365449673784530L),
         Double.longBitsToDouble(Long.parseUnsignedLong("boh0j9bkh54ai", 32) ^ -280046389368286894L),
         Double.longBitsToDouble(Long.parseUnsignedLong("dd24he4fmqkt2", 32) ^ 7599984286232302498L),
         Double.longBitsToDouble(Long.parseUnsignedLong("6opn64sh80o1d", 32) ^ 3188520116958552109L),
         Double.longBitsToDouble(Long.parseUnsignedLong("f7h0o5k118e5l", 32) ^ -3732331609595823947L),
         Double.longBitsToDouble(Long.parseUnsignedLong("7f12pe79jb6n4", 32) ^ 5220896213438929636L),
         Double.longBitsToDouble(Long.parseUnsignedLong("5ugd3rn9s7lsc", 32) ^ -2255841765199980660L),
         Double.longBitsToDouble(Long.parseUnsignedLong("ejmc2ka4m2v6k", 32) ^ -1596100958324949804L),
         Double.longBitsToDouble(Long.parseUnsignedLong("9llie9sq76tmc", 32) ^ -2697851549682272564L)
      );
   }

   @Override
   public String tooltip(double var1, double var3) {
      return "Left click to bind, Escape while binding or right click to clear.";
   }

   public static String b(Keybind var0) {
      int var3 = -128305811;
      var3 = kL.o(var3, -236317686);

      while (true) {
         switch (var3) {
            case 433586236:
               if (!var0.isSet()) {
                  var3 = -543310479;
                  var3 = kL.g(var3, -135194832);
               } else {
                  var3 = 1855893537;
                  var3 = kL.f(var3, 1701488918);
               }
               break;
            case 433586237:
               bX.h(1000, 1, 1);
               var3 = -813719763;
               var3 = kL.e(var3, -523919574);
               break;
            case 433586238:
               if (!var0.isKey()) {
                  var3 = Math.max(
                        -1528373840 * -1639245117, -2107396284
                     )
                     - (-2028553007);
               } else {
                  var3 = (-598140865) * -637195549 ^ -581149702 ^ -458125721;
               }
               break;
            case 433586239:
               return "Mouse " + (var0.getValue() + 1);
            case 433586240:
               StringBuilder var1 = new StringBuilder();
               int var2 = var0.getModifiers();
               if ((var2 & 2) != 0) {
                  var3 = (
                           Math.max((1965093058) * (395331291), 318805541)
                              + 576385478
                        )
                        * 1728790735
                     - 3759303;
               } else {
                  var3 = -729492296 - -226671752 + (-1999259390);
               }

               while (true) {
                  switch (var3) {
                     case 1792887356:
                        if ((var2 & 8) != 0) {
                           var3 = 676437875;
                           var3 = kL.m(var3, -198259455);
                        } else {
                           var3 = 327248254;
                           var3 = kL.l(var3, -178367125);
                        }
                        break;
                     case 1792887357:
                        var1.append(Type.KEYSYM.createFromCode(var0.getValue()).getLocalizedText().getString());
                        return var1.toString();
                     case 1792887358:
                     default:
                        var1.append("Ctrl+");
                        var3 = 2039098694;
                        var3 = kL.h(var3, -482739162);
                        break;
                     case 1792887359:
                        var1.append("Shift+");
                        var3 = 1409371663;
                        var3 = kL.k(var3, 1933809101);
                        break;
                     case 1792887360:
                        var1.append("Super+");
                        var3 = 327248254;
                        var3 = kL.n(var3, 1989906267);
                        break;
                     case 1792887361:
                        var1.append("Alt+");
                        var3 = ((197221296) - (758019319)) / 11 + 1843868994;
                        break;
                     case 1792887362:
                        if ((var2 & (1)) != 0) {
                           var3 = 530768168;
                           var3 = kL.j(var3, 1553850398);
                        } else {
                           var3 = 1409371663;
                           var3 = kL.i(var3, 675225776);
                        }
                        break;
                     case 1792887363:
                        jV.z(
                           100,
                           (boolean)(1),
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("asagjlh8gqnq7", 32) ^ -7937009762471944377L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("efudc4dcvtecr", 32) ^ 6343790817961752987L),
                           1.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("c328j6l5klloc", 32) ^ 9108832840950929164L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2emmdhbj7vkt5", 32) ^ -1782636506028977243L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2ki03bkjikop2", 32) ^ 1565004569135178530L),
                           (boolean)((int)-1087782188L ^ true),
                           1,
                           -4,
                           1,
                           -1
                        );
                        return kl.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3fvnqiosd1v3c", 32) ^ 580676925082631276L),
                           -6,
                           2
                        );
                     case 1792887364:
                        if ((var2 & 4) != 0) {
                           var3 = -1025271526 / (10)
                              + (1181449321)
                              + (713965192);
                        } else {
                           var3 = (197221296 - 758019319) / 11
                              + 1843868994;
                        }
                  }
               }
            case 433586241:
               return "None";
            case 433586242:
            default:
               if (var0 != null) {
                  var3 = (-646056913 - (-392314307)) / 5
                     + 484334757;
               } else {
                  var3 = -543310479 / 6 / 16 / (11)
                     + (434100739);
               }
         }
      }
   }

}
