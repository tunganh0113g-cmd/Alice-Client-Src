package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.proxy.Proxy;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class qC extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   public static final double a = 20.0;
   private static final double b = Math.PI * 2;
   private static final int c = 232;
   private static final double d = 2.0;
   private static final int e = 11;
   private static final int f = 12;
   private static final int g = 6;
   private static final int h = 3;
   private final Consumer<qC> i;
public qC(Consumer<qC> var1) {
      super(Text.literal("ALICE radial menu"));
      this.i = Objects.requireNonNull(var1, "onRemoved");
   }

   public boolean shouldPause() {
      return (boolean)(0);
   }

   public void tick() {
      int var1 = -2020196743;
      var1 = ff.E(var1, 1658659349);

      while (true) {
         switch (var1) {
            case 1602337980:
               this.close();
               var1 = 1334147177;
               var1 = ff.D(var1, -1877131450);
               break;
            case 1602337981:
               throw null;
            case 1602337982:
            default:
               if (!GuiSettings.get().radial.get()) {
                  var1 = Math.max(-889835432 - (346093942), 62737821)
                     + 1539600159;
               } else {
                  var1 = (1334147177 - (1569614907) - -1695729412 ^ -2102999388)
                     - 1982683351;
               }
               break;
            case 1602337983:
               return;
         }
      }
   }

   public void removed() {
      this.i.accept(this);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      return (boolean)((int)526437579L ^ true);
   }

   public Module a(double var1, double var3) {
      int var7 = Math.max(532694946, -1800806532) - (-1885260599);

      while (true) {
         switch (var7) {
            case -1877011752:
               Proxy.Status.values();
               var7 = 272944198 / (12) ^ -371108759;
               break;
            case -1877011751:
            default:
               List var5 = pt.a();
               int var6 = bp.h(
                  var1 - this.width / Double.longBitsToDouble(Long.parseUnsignedLong("e631atka1666q", 32) ^ -6697931348074358566L),
                  var3 - this.height / Double.longBitsToDouble(Long.parseUnsignedLong("58s33ddrjpneg", 32) ^ 1472786391363280336L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6h691ken1mr2b", 32) ^ 2931035919372479563L),
                  var5.size()
               );
               if (var6 < 0) {
                  var7 = ((2040177056) * (1846219205) ^ 875468237) + (1817642966);
               } else {
                  var7 = Math.max(
                           -1767298878 - (387710892), 1154985292
                        )
                        * 1712553677
                     ^ 1173301084;
               }

               Module var10000;
               switch (var7) {
                  case 722181569:
                     return AutoTotemContract.module();
                  case 722181570:
                     var10000 = (Module)var5.get(var6);
                     var7 = ((-746120025) - 545128043 ^ -1727272668)
                        - (-385129736)
                        - (1387818229);
                     break;
                  case 722181571:
                  default:
                     var10000 = null;
                     var7 = -746120025;
                     var7 = ff.p(var7, 196247254);
               }

               switch (var7) {
                  case -297851093:
                  default:
                     return var10000;
                  case -297851092:
                     vS.g(Double.longBitsToDouble(Long.parseUnsignedLong("5gd9qlheuoer7", 32) ^ 6356050961087871847L), (boolean)(0));
                     return AutoTotemContract.module();
               }
         }
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      label104: {
         int var28 = -162141499;
         var28 = ff.C(var28, 841055191);
         mx var5;
         List var6;
         int var7;
         double var8;
         double var10;
         double var12;
         int var14;
         switch (var28) {
            case 179483655:
            default:
               var5 = new mx();
               var6 = pt.a();
               var7 = var6.size();
               var8 = this.width / Double.longBitsToDouble(Long.parseUnsignedLong("466khv1h7uuk9", 32) ^ 223651627498699401L);
               var10 = this.height / Double.longBitsToDouble(Long.parseUnsignedLong("37pcei5bptf43", 32) ^ 8351237838919875715L);
               var12 = this.h(var7);
               var14 = bp.h(mouseX - var8, mouseY - var10, Double.longBitsToDouble(Long.parseUnsignedLong("36ngnj2lk8ghb", 32) ^ 8316485606368887339L), var7);
               i(
                  context,
                  var8,
                  var10,
                  Double.longBitsToDouble(Long.parseUnsignedLong("4qrndre0r9om2", 32) ^ 5579658515388359362L),
                  var12,
                  Double.longBitsToDouble(Long.parseUnsignedLong("ffjr85eh734ka", 32) ^ -590138489544011126L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("10pa4pds883c0", 32) ^ 5799621677729980568L),
                  j(var5.panel(), 232)
               );
               i(
                  context,
                  var8,
                  var10,
                  var12 - Double.longBitsToDouble(Long.parseUnsignedLong("4d4kd8nqfecrb", 32) ^ 8746708757909025643L),
                  var12,
                  Double.longBitsToDouble(Long.parseUnsignedLong("d2la39fp6n5tt", 32) ^ -3362707553293461571L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9lgsab4b5mc46", 32) ^ -2676638315135951458L),
                  var5.border()
               );
               if (var14 >= 0) {
                  var28 = -1938329866;
                  var28 = ff.s(var28, 759214573);
               } else {
                  var28 = Math.max(
                        (-1862313241) - -1529809817 - -1907314801 - 470727147,
                        950643678
                     )
                     - -1208812518;
               }
               break;
            case 179483656:
               break label104;
         }

         label100:
         while (true) {
            switch (var28) {
               case -1982070549:
                  kz.o(
                     Double.longBitsToDouble(Long.parseUnsignedLong("3ik7mu1du12pt", 32) ^ 8721773665573702461L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("cn5t3skl5rl9d", 32) ^ -8372574452581542611L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("b5jvbsctmf671", 32) ^ -950281635165136671L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("t0l5r4pah57a", 32) ^ 5657266434207159530L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("dj3n2a85eavjq", 32) ^ -7361166223915778438L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("1hmoes8kcvsp5", 32) ^ -6401006080866913499L)
                  );
                  var28 = 1676937834;
                  var28 = ff.q(var28, -60746530);
                  break;
               case -1982070548:
                  i(
                     context,
                     var8,
                     var10,
                     Double.longBitsToDouble(Long.parseUnsignedLong("403ii4s4afcfs", 32) ^ 4615716995703747068L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("fso6s29kebtd0", 32) ^ -4731915336832125536L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("5do3mpo60pbt0", 32) ^ 6260134109382487968L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("2ccmhsj8mq04d", 32) ^ 7362242034035928469L),
                     var5.windowBackground()
                  );
                  i(
                     context,
                     var8,
                     var10,
                     Double.longBitsToDouble(Long.parseUnsignedLong("7tgds6q0br77", 32) ^ 4883324633992260839L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("fe1o032m532ut", 32) ^ -5245849034986255395L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("7nejsoqus40nf", 32) ^ 8915575605362295535L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("a90kila222j9q", 32) ^ -1973786847701802974L),
                     var5.border()
                  );
                  double var15 = Math.min(
                     var10 + var12 + Double.longBitsToDouble(Long.parseUnsignedLong("ri8th7bb3v9b", 32) ^ 5607295488902692139L),
                     this.height - 24
                  );
                  double var17 = (Double.longBitsToDouble(Long.parseUnsignedLong("bmkok4i7oofum", 32) ^ -331273900328730666L) + var12)
                     / Double.longBitsToDouble(Long.parseUnsignedLong("flq5ub52ptik4", 32) ^ -4978520097428682108L);
                  int var19 = g(var7, var17);
                  int var20 = 0;
                  var28 = 463025135 * (-1935659485) - (-954041329);

                  label94:
                  while (true) {
                     Module var21;
                     switch (var28) {
                        case -1350266978:
                        default:
                           if (var20 < var7) {
                              var28 = -730076816;
                              var28 = ff.t(var28, -511829303);
                           } else {
                              var28 = (Math.max(-996298949, 1009041362) ^ 467544995)
                                    * (2049834811)
                                 - 318059884;
                           }
                           continue;
                        case -1350266977:
                           if (var14 >= 0) {
                              var28 = -1768395779;
                              var28 = ff.B(var28, 235781297);
                           } else {
                              var28 = 1773441199;
                              var28 = ff.A(var28, -1610523062);
                           }

                           String var10002;
                           label73:
                           while (true) {
                              switch (var28) {
                                 case 1915783232:
                                 default:
                                    var10002 = ((Module)var6.get(var14)).title;
                                    var28 = Math.max(-1722787275, -889409297) * 1040679587
                                       + (1031003902);
                                    break label73;
                                 case 1915783233:
                                    lo.e(Double.longBitsToDouble(Long.parseUnsignedLong("45hgefc4l8h21", 32) ^ 188885630973133889L), -1);
                                    hI.a();
                                    var28 = ((5372351) * 950051739 + (-60530483))
                                          / 14
                                          / 12
                                       - (-1244637546);
                                    break;
                                 case 1915783234:
                                    var10002 = null;
                                    var28 = Math.max(-1722787275, -889409297) * 1040679587
                                       + 1031003902;
                                    break label73;
                              }
                           }

                           switch (var28) {
                              case -2034571989:
                              default:
                                 c(context, var5, var10002, var8, var10);
                                 e(context, var5, var6, var14, var8, var15);
                                 return;
                              case -2034571988:
                                 return;
                           }
                        case -1350266976:
                           var21 = (Module)var6.get(var20);
                           if (var20 == var14) {
                              var28 = 442235728;
                              var28 = ff.v(var28, -1103135632);
                           } else {
                              var28 = -368093437;
                              var28 = ff.u(var28, 595571000);
                           }
                           break;
                        case -1350266975:
                           break label100;
                     }

                     int var10000;
                     label91:
                     while (true) {
                        switch (var28) {
                           case 2133771325:
                              rR.a();
                              var28 = 1072554885;
                              var28 = ff.r(var28, 1362706559);
                              break;
                           case 2133771326:
                           default:
                              var10000 = 1;
                              var28 = 1480050397;
                              var28 = ff.w(var28, 843928613);
                              break label91;
                           case 2133771327:
                              var10000 = 0;
                              var28 = Math.max(1480050397, -1413338327)
                                    + (1163649745)
                                    - 1085470652
                                 ^ -1273159184;
                              break label91;
                        }
                     }

                     double[] var23;
                     switch (var28) {
                        case -386035711:
                           G.l(0);
                        case -386035710:
                        default:
                           int var22 = var10000;
                           var23 = bp.j(var20, var7, var17);
                           if (var22 == 0) {
                              var28 = (-1549680503 - (399579454) ^ -1230109709)
                                 - (1350016782)
                                 + (731711072);
                           } else {
                              var28 = Math.max(
                                    1722152116 / (10),
                                    -1860425119
                                 )
                                 + (241188960);
                           }
                     }

                     while (true) {
                        switch (var28) {
                           case 413404170:
                           default:
                              if (var21.isActive()) {
                                 var28 = Math.max(
                                       1722152116 / (10),
                                       -1860425119
                                    )
                                    + (241188960);
                              } else {
                                 var28 = (-2021918238 - (550541242))
                                          / (14)
                                       + 1402965252
                                    ^ 1112597369;
                              }
                              continue;
                           case 413404171:
                              var10000 = var5.text();
                              var28 = -568246416;
                              var28 = ff.x(var28, -248663624);
                              break;
                           case 413404172:
                              break label100;
                           case 413404173:
                              var10000 = var5.textMuted();
                              var28 = -568246416;
                              var28 = ff.y(var28, 820674625);
                        }

                        switch (var28) {
                           case 871076069:
                              py.H(2, -1);
                              aG.f(Long.parseUnsignedLong("4ir2egb5o40oh", 32) ^ -5290689985920500498L, Long.parseUnsignedLong("b9u8bfq7rpb7l", 32) ^ 5406277239476278026L);
                              return;
                           case 871076070:
                           default:
                              int var24 = var10000;
                              String var25 = GuiDraw.ellipsize(var21.title, var19);
                              int var26 = (int)Math.round(
                                 var8
                                    + var23[0]
                                    - UiFont.width(var25) / Double.longBitsToDouble(Long.parseUnsignedLong("cf150offjmt3", 32) ^ 5060960789477317539L)
                              );
                              int var27 = (int)Math.round(
                                 var10
                                    + var23[1]
                                    - UiFont.lineHeight() / Double.longBitsToDouble(Long.parseUnsignedLong("8fo93nfontrr0", 32) ^ -4043911700284510368L)
                              );
                              UiFont.draw(context, var25, var26, var27, var24, (boolean)((int)1227394335L ^ true));
                              var20++;
                              var28 = 463025135;
                              var28 = ff.z(var28, 888682739);
                              continue label94;
                        }
                     }
                  }
               case -1982070547:
               default:
                  b(context, var8, var10, var12, var14, var7, var5);
                  var28 = Math.max(
                        (-1862313241) - (-1529809817) - -1907314801 - 470727147,
                        950643678
                     )
                     - (-1208812518);
            }
         }
      }

      ClickGuiKey.open();
      wa.a();
   }

   private static void b(DrawContext var0, double var1, double var3, double var5, int var7, int var8, GuiTheme var9) {
      double var10 = bp.e(var7, var8);
      double var12 = bp.d(var8);
      i(
         var0,
         var1,
         var3,
         Double.longBitsToDouble(Long.parseUnsignedLong("htcvvrisrfs5", 32) ^ 5242647358361943941L),
         var5 - Double.longBitsToDouble(Long.parseUnsignedLong("64s84ei2c1bej", 32) ^ 6737671416012910035L),
         var10,
         var12,
         var9.sidebarSelected()
      );
      i(var0, var1, var3, var5 - Double.longBitsToDouble(Long.parseUnsignedLong("13fi6k2s60l3s", 32) ^ 5890223018749219964L), var5, var10, var12, var9.accent());
   }

   private static void c(DrawContext var0, GuiTheme var1, String var2, double var3, double var5) {
      int var16 = -731904261;
      var16 = ff.P(var16, 2005783369);

      while (true) {
         List var10000;
         switch (var16) {
            case 791791435:
               var10000 = d(var2, 32);
               var16 = -1665703810;
               var16 = ff.I(var16, -411686422);
               break;
            case 791791436:
            default:
               if (var2 == null) {
                  var16 = (
                        Math.max(
                              Math.max(-742411706, -337545240) - (1171513816),
                              -1630084154
                           )
                           ^ -1520124107
                     )
                     - (-734567977);
               } else {
                  var16 = Math.max(1814219071, -1441406249) / 6
                     - (970607700)
                     - -1460029290;
               }
               continue;
            case 791791437:
               throw null;
            case 791791438:
               var10000 = List.of("ALICE");
               var16 = (448981967 - -433200309) * -708802117
                  + (318745716);
         }

         switch (var16) {
            case 1953204447:
               throw null;
            case 1953204448:
            default:
               List var7 = var10000;
               if (var2 == null) {
                  var16 = 355871319;
                  var16 = ff.K(var16, -894899231);
               } else {
                  var16 = -1201547722;
                  var16 = ff.J(var16, 1766786991);
               }

               int var30;
               switch (var16) {
                  case -2093744769:
                     qh.values();
                  case -2093744768:
                     var30 = var1.text();
                     var16 = (1254310395) + (-397628845) + -226361834 ^ -1568964999;
                     break;
                  case -2093744767:
                  default:
                     var30 = var1.textMuted();
                     var16 = 1254310395;
                     var16 = ff.L(var16, -603348416);
               }

               switch (var16) {
                  case -2014669796:
                     throw null;
                  case -2014669795:
                  default:
                     int var8 = var30;
                     double var9 = UiFont.lineHeight();
                     double var11 = var5 - var7.size() * var9 / Double.longBitsToDouble(Long.parseUnsignedLong("7aen3tr31nm5", 32) ^ 4875664601732144837L);
                     int var13 = 0;
                     var16 = ((-1170776590) + (1076743129) - (1399206015))
                           / 4
                        - 1586568524
                        + -772302968;

                     while (true) {
                        switch (var16) {
                           case 1562785932:
                              jI.e(
                                 (boolean)((int)417159867L ^ true),
                                 (boolean)(1),
                                 (boolean)(0),
                                 (boolean)(1),
                                 1,
                                 2,
                                 Long.parseUnsignedLong("b9hkonbq1vbgc", 32) ^ -5420477172766757362L,
                                 Long.parseUnsignedLong("bu5utr8i67btg", 32) ^ 4677025759017848900L,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("35k6lja1a4n6g", 32) ^ 950494380968533200L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("bsnqkfvl9il5u", 32) ^ -4728968175342234434L)
                              );
                              gA.a();
                              var16 = 302048537;
                              var16 = ff.H(var16, -68367304);
                              break;
                           case 1562785933:
                              return;
                           case 1562785934:
                              String var14 = (String)var7.get(var13);
                              int var15 = (int)Math.round(
                                 var3
                                    - UiFont.width(var14, (boolean)((int)-1915807232L ^ true))
                                       / Double.longBitsToDouble(Long.parseUnsignedLong("ffm480dkbal5e", 32) ^ -5199256221576244050L)
                              );
                              UiFont.draw(
                                 var0,
                                 var14,
                                 var15,
                                 (int)Math.round(var11 + var13 * var9),
                                 var8,
                                 (boolean)(0),
                                 (boolean)(1)
                              );
                              var13++;
                              var16 = -1170776590;
                              var16 = ff.O(var16, 1348559436);
                              break;
                           case 1562785935:
                           default:
                              if (var13 < var7.size()) {
                                 var16 = -159680655;
                                 var16 = ff.N(var16, 1218358321);
                              } else {
                                 var16 = 557196277;
                                 var16 = ff.M(var16, -129374130);
                              }
                        }
                     }
               }
         }
      }
   }

   private static List<String> d(String var0, int var1) {
      int var8 = Math.max(-271588111 - -880642905 - 1347514850, 1227222998)
         - (1425460145);
      switch (var8) {
         case -198237148:
            eH.g(Long.parseUnsignedLong("7gjomeu8hgnp8", 32) ^ 8669172510502706985L, Long.parseUnsignedLong("5jr5iipvv2i35", 32) ^ -6479750323340658793L);
            return null;
         case -198237147:
         default:
            ArrayList var2 = new ArrayList();
            String var3 = null;
            String[] var4 = var0.strip().split("\\s+");
            int var5 = var4.length;
            int var6 = 0;
            var8 = 1623747730;
            var8 = ff.b(var8, 67005690);

            label61:
            while (true) {
               String var7;
               switch (var8) {
                  case -817025863:
                  default:
                     if (var6 < var5) {
                        var8 = (
                              ((1226869968) / (3) - (2102604710))
                                    / 7
                                 ^ -1589632615
                           )
                           - (-2121869885);
                     } else {
                        var8 = 1944875338;
                        var8 = ff.c(var8, 1797789701);
                     }
                     continue;
                  case -817025862:
                     if (var3 != null) {
                        var8 = (
                              (588836961) + (892133554)
                                 ^ -1550223749
                                 ^ 1344680592
                           )
                           - -592615110;
                     } else {
                        var8 = 394461610;
                        var8 = ff.i(var8, 13004342);
                     }
                     continue;
                  case -817025861:
                     SlotUtils.pp$5e1649ef$survivalId(100);
                     var8 = (
                           1338738307 / 11 + -1547508443 + (801798629)
                              ^ -1607025501
                        )
                        - -1463609472;
                     continue;
                  case -817025860:
                     var7 = var4[var6];
                     if (var3 == null) {
                        var8 = (167768025 - 1218163853 + -1216272049)
                              / (14)
                           ^ 1786706727;
                     } else {
                        var8 = 57426153;
                        var8 = ff.d(var8, -1694752646);
                     }
                     break;
                  case -817025859:
                     if (var2.size() > (3)) {
                        var8 = 1537407;
                        var8 = ff.l(var8, 985104097);
                        continue;
                     }

                     var8 = -894851445;
                     var8 = ff.k(var8, -1990042694);
                     break label61;
                  case -817025858:
                     var2.add(var3);
                     var8 = 394461610;
                     var8 = ff.j(var8, -542844662);
                     continue;
                  case -817025857:
                     String var9 = String.join(" ", var2.subList(2, var2.size()));
                     var2 = new ArrayList(var2.subList(0, 2));
                     var2.add(GuiDraw.ellipsize(var9, var1, (boolean)(1)));
                     var8 = -894851445;
                     var8 = ff.m(var8, -699384680);
                     break label61;
               }

               while (true) {
                  switch (var8) {
                     case 1658605793:
                        py.H(-3, -10204);
                        fH.t(
                           -7,
                           3,
                           1000,
                           1,
                           (boolean)((int)-207191090L ^ true),
                           -1,
                           2,
                           1,
                           2,
                           (boolean)((int)-375060128L ^ true)
                        );
                        var8 = 424421860;
                        var8 = ff.a(var8, -745175036);
                        break;
                     case 1658605794:
                        var2.add(var3);
                        var3 = var7;
                        var8 = -1032170643;
                        var8 = ff.g(var8, 272903808);
                        break;
                     case 1658605795:
                        if (UiFont.width(var3 + " " + var7, (boolean)((int)-1740647080L ^ true)) <= var1) {
                           var8 = 355044224;
                           var8 = ff.f(var8, -1888373237);
                        } else {
                           var8 = -1902857263;
                           var8 = ff.e(var8, 174137216);
                        }
                        break;
                     case 1658605796:
                        var6++;
                        var8 = 1623747730;
                        var8 = ff.h(var8, 895144836);
                        continue label61;
                     case 1658605797:
                        var3 = var3 + " " + var7;
                        var8 = -1032170643 / 14 * -707629619 - (-1415761126);
                        break;
                     case 1658605798:
                     default:
                        var3 = var7;
                        var8 = -1032170643 / (14) * (-707629619)
                           - (-1415761126);
                  }
               }
            }

            switch (var8) {
               case 486936973:
                  uY.e(-13490, 1000);
                  iB.a();
               case 486936974:
               default:
                  return var2;
            }
      }
   }

   private static void e(DrawContext var0, GuiTheme var1, List<Module> var2, int var3, double var4, double var6) {
      int var18 = (-1177287930) + (-905252678) - -1650817771;
      int var9;
      String var10;
      switch (var18) {
         case -431722838:
            rp.y((boolean)((int)-305351590L ^ true), false, (boolean)((int)-288561625L ^ true), (boolean)(1));
         case -431722837:
         default:
            var9 = var1.text();
            var10 = null;
            if (var2.isEmpty()) {
               var18 = 2066885348;
               var18 = ff.S(var18, -395126892);
            } else {
               var18 = -1858740216;
               var18 = ff.R(var18, 951988335);
            }
      }

      String var8;
      label87:
      while (true) {
         switch (var18) {
            case 600377190:
            default:
               var8 = "No favourite modules.";
               var10 = "Middle-click a module in the ALICE window to add one.";
               var18 = -1098203249;
               var18 = ff.T(var18, 846064696);
               break label87;
            case 600377191:
               if (var3 >= 0) {
                  var18 = -903717829;
                  var18 = ff.U(var18, 201581724);
               } else {
                  var18 = (-552350931) / 10 ^ -545510782;
               }
               break;
            case 600377192:
               vI.values();
               var18 = 682806573;
               var18 = ff.Q(var18, -1399828134);
               break;
            case 600377193:
               var8 = "Point at a slice. Release in the centre to cancel.";
               var9 = var1.textMuted();
               var18 = (-1098203249) * (-1813963801) ^ 1205342566 ^ 466996130;
               break label87;
            case 600377194:
               StringBuilder var10000 = new StringBuilder().append("Release to ");
               if (((Module)var2.get(var3)).isActive()) {
                  var18 = -1337504483;
                  var18 = ff.W(var18, 878048837);
               } else {
                  var18 = -1179614202;
                  var18 = ff.V(var18, 201646196);
               }

               String var10001;
               switch (var18) {
                  case -1075459315:
                     throw null;
                  case -1075459314:
                  default:
                     var10001 = "turn off";
                     var18 = -675666303;
                     var18 = ff.X(var18, -1392701572);
                     break;
                  case -1075459313:
                     var10001 = "turn on";
                     var18 = -675666303;
                     var18 = ff.Y(var18, -1262162100);
               }

               switch (var18) {
                  case 492394649:
                     dt.a();
                     ow.x(2, 1);
                  case 492394648:
                  default:
                     var8 = var10000.append(var10001).toString();
                     var18 = -1098203249;
                     var18 = ff.Z(var18, 1282192823);
                     break label87;
               }
         }
      }

      double var11;
      switch (var18) {
         case 1461204430:
            G.r(256, 2, (boolean)(0), 1);
            jI.l((boolean)(1), (boolean)(0), 7);
         case 1461204429:
         default:
            var11 = UiFont.width(var8);
            if (var10 != null) {
               var18 = -86227632;
               var18 = ff.ab(var18, -820255135);
            } else {
               var18 = -282819200;
               var18 = ff.aa(var18, 1958574486);
            }
      }

      while (true) {
         int var43;
         switch (var18) {
            case 1917394462:
               var43 = 1;
               var18 = 18211392 * 1852850275 * (-789845917) - 1568615381;
               break;
            case 1917394463:
               lG.a();
               fg.h(
                  1.0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("bpeubtopbsclb", 32) ^ -8981360807946341717L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("17rmsrdeoqp0i", 32) ^ 3179221221695644690L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9trj0pf616phr", 32) ^ 2381947681344022075L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("28nnotcrea6po", 32) ^ 7208003417751755576L)
               );
               return;
            case 1917394464:
            default:
               var11 = Math.max(var11, UiFont.width(var10));
               var18 = ((-282819200) + 1887561474 ^ -1787519092) - (1485427948);
               continue;
            case 1917394465:
               var43 = 2;
               var18 = 18211392;
               var18 = ff.ad(var18, -357844486);
               break;
            case 1917394466:
               if (var10 == null) {
                  var18 = (
                           Math.max(-575013153 - 374850112, 1559813349)
                              + 1018622906
                        )
                        / (6)
                     + -2091484328;
               } else {
                  var18 = 48390264;
                  var18 = ff.ac(var18, -525776731);
               }
               continue;
         }

         switch (var18) {
            case 35772522:
               bX.C(
                  100,
                  -1,
                  1,
                  2,
                  0
               );
               qD.values();
            case 35772523:
            default:
               int var13 = var43;
               int var14 = var13 * 11 + 4;
               int var15 = (int)Math.ceil(var11) + 12;
               int var16 = (int)Math.round(var4 - var15 / Double.longBitsToDouble(Long.parseUnsignedLong("bn1vfmv06r1pm", 32) ^ -322025275847243978L));
               int var17 = (int)Math.round(var6) - (2);
               GuiDraw.roundedRect(
                  var0,
                  var16,
                  var17,
                  var15,
                  var14,
                  var14 / 2,
                  GuiDraw.fade(var1.windowBackground(), Float.intBitsToFloat(1061997773))
               );
               f(var0, var8, var4, var6, var9);
               if (var10 != null) {
                  var18 = -1042713384;
                  var18 = ff.af(var18, 1154553368);
               } else {
                  var18 = 2097360552;
                  var18 = ff.ae(var18, 930284806);
               }
         }

         while (true) {
            switch (var18) {
               case 1576091536:
               default:
                  f(var0, var10, var4, var6 + Double.longBitsToDouble(Long.parseUnsignedLong("8in0v8jc9qr0i", 32) ^ -3928793344374903790L), var1.textMuted());
                  var18 = 2097360552;
                  var18 = ff.ag(var18, 1706969790);
                  break;
               case 1576091537:
                  return;
               case 1576091538:
                  cR.m(31, 1, 1, 1);
                  GuiSettings.get();
                  return;
            }
         }
      }
   }

   private static void f(DrawContext var0, String var1, double var2, double var4, int var6) {
      UiFont.draw(
         var0,
         var1,
         (int)Math.round(var2 - UiFont.width(var1) / Double.longBitsToDouble(Long.parseUnsignedLong("elea8tq6mtjbq", 32) ^ -6144800027158065798L)),
         (int)Math.round(var4),
         var6,
         (boolean)(0)
      );
   }

   private static int g(int var0, double var1) {
      int var5 = 657192190;
      var5 = ff.G(var5, -2023588616);

      while (true) {
         double var10000;
         switch (var5) {
            case -1309015797:
            default:
               if (var0 <= 1) {
                  var5 = Math.max(22264880, -952316695) * (739471301)
                        + -933399199
                     ^ -502524068;
               } else {
                  var5 = -84784062;
                  var5 = ff.F(var5, -384480402);
               }
               continue;
            case -1309015796:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("fapv5ufo2gq4e", 32) ^ -5375074794374403954L)
                  * var1
                  * Math.sin(Double.longBitsToDouble(Long.parseUnsignedLong("46ubdp315bpuk", 32) ^ 247781763950168780L) / var0);
               var5 = -1366145249 - -114317416 + (1761362648);
               break;
            case -1309015795:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong("77sgi7m0q69k7", 32) ^ 3743074295675561607L) * var1;
               var5 = (-1366145249) - (-114317416) + (1761362648);
               break;
            case -1309015794:
               throw null;
         }

         switch (var5) {
            case 509534815:
            default:
               double var3 = var10000;
               return (int)Math.floor(var3) - (6);
            case 509534816:
               return 1;
         }
      }
   }

   private double h(int var1) {
      double var2 = Math.min(this.width, this.height) / Double.longBitsToDouble(Long.parseUnsignedLong("51mo5c39sckbb", 32) ^ 1214570437934469483L)
         - Double.longBitsToDouble(Long.parseUnsignedLong("9vmvhamnqpl70", 32) ^ -2309236833589078816L);
      double var4 = Double.longBitsToDouble(Long.parseUnsignedLong("b9bh36lhskbll", 32) ^ -801039071504093515L)
         + Double.longBitsToDouble(Long.parseUnsignedLong("su9hbpv5rrl9", 32) ^ 5647849689616084649L) * var1;
      return Math.max(Double.longBitsToDouble(Long.parseUnsignedLong("elgesrlbvq9h8", 32) ^ -6159837022090615256L), Math.min(var4, var2));
   }

   private static void i(DrawContext var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      int var16 = Math.max(-1152335735 + (643167206), 1946383026) ^ 341370273;
      switch (var16) {
         case 1616615186:
            sk.u(
               (boolean)((int)440220419L ^ true),
               (boolean)(1),
               Float.intBitsToFloat(-1082130432),
               Double.longBitsToDouble(Long.parseUnsignedLong("459a20hveqnb7", 32) ^ 190631146309901671L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ahqjs3q8m4k9h", 32) ^ -1663380641629974223L)
            );
         case 1616615187:
         default:
            Iterator var14 = bp.k(var1, var3, var5, var7, var9, var11).iterator();
            var16 = Math.max(-627104825 / (2), 1525253773)
               + -1568513509;

            while (true) {
               switch (var16) {
                  case -43259736:
                  default:
                     if (var14.hasNext()) {
                        var16 = -556903865;
                        var16 = ff.o(var16, -1576136226);
                     } else {
                        var16 = 209395949;
                        var16 = ff.n(var16, 245838383);
                     }
                     break;
                  case -43259735:
                     int[] var15 = (int[])var14.next();
                     var0.fill(
                        var15[1],
                        var15[0],
                        var15[2],
                        var15[0] + (1),
                        var13
                     );
                     var16 = Math.max(
                           -627104825 / (2), 1525253773
                        )
                        + (-1568513509);
                     break;
                  case -43259734:
                     qk.g(Double.longBitsToDouble(Long.parseUnsignedLong("c55htcs3k6qjg", 32) ^ -4425282071132149136L));
                     as.F(
                        (boolean)(0),
                        Long.parseUnsignedLong("4it5t2bsei1k2", 32) ^ 5293063351250257551L,
                        Long.parseUnsignedLong("fta0osb8ml7lj", 32) ^ -96800029533364558L,
                        -8
                     );
                     return;
                  case -43259733:
                     return;
               }
            }
      }
   }

   private static int j(int var0, int var1) {
      return var1 << 24 | var0 & 16777215;
   }

}
