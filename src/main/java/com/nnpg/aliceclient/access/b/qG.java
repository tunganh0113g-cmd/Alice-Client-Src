package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class qG extends Screen implements AliceOwnedScreen {
   private final uu a;
   private final Screen b;
   private boolean c;
   private boolean d;
   private double e;
   private double f;
   private int g;
public qG(uu var1, Screen var2) {
      super(Text.literal("Player HUD Editor"));
      this.a = var1;
      this.b = var2;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var14 = -1864724197;
      var14 = bA.J(var14, 323122394);

      while (true) {
         switch (var14) {
            case 2118255599:
               br.a();
               var14 = Math.max(-1896194725, 1963659513) ^ 1379515690;
               break;
            case 2118255600:
            default:
               X var5 = this.a.a();
               if (var5 == null) {
                  var14 = -362094780;
                  var14 = bA.f(var14, 1967029307);
               } else {
                  var14 = 2115457278;
                  var14 = bA.e(var14, 710222207);
               }

               int[] var6;
               switch (var14) {
                  case 607350270:
                     pa.m(
                        Double.longBitsToDouble(Long.parseUnsignedLong("a60n0ei3omvjo", 32) ^ -6700546504478982536L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("9ia14vktb25bs", 32) ^ 2799027838440772988L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("45942ur2hhqvc", 32) ^ -9041958155472802836L)
                     );
                     return;
                  case 607350271:
                  default:
                     return;
                  case 607350272:
                     super.render(context, mouseX, mouseY, deltaTicks);
                     var5.renderPanel(context, this.width, this.height, (boolean)((int)1239032776L ^ true));
                     var6 = var5.lastBounds();
                     if (this.client != null) {
                        var14 = -1857497418;
                        var14 = bA.h(var14, -507275035);
                     } else {
                        var14 = -841240511;
                        var14 = bA.g(var14, -1857955842);
                     }
               }

               while (true) {
                  int var10000;
                  switch (var14) {
                     case 63041595:
                        var10000 = 1;
                        var14 = 2147476442 + 1938861274 ^ 1896858345;
                        break;
                     case 63041596:
                        var10000 = 0;
                        var14 = 2147476442;
                        var14 = bA.j(var14, -454388771);
                        break;
                     case 63041597:
                        iu.F(2L);
                        return;
                     case 63041598:
                     default:
                        if (GLFW.glfwGetMouseButton(this.client.getWindow().getHandle(), 0) == (1)) {
                           var14 = -2096921374;
                           var14 = bA.i(var14, 691143683);
                        } else {
                           var14 = Math.max(Math.max(-841240511, 1605261506), 313542795)
                              - (1542219910);
                        }
                        continue;
                  }

                  int var7;
                  int[] var8;
                  int[] var9;
                  switch (var14) {
                     case -2103487908:
                        iC.e(10, -12128);
                     case -2103487907:
                     default:
                        var7 = var10000;
                        var8 = var5.itemBounds((boolean)((int)-1280585364L ^ true));
                        var9 = var5.itemBounds((boolean)((int)-886206646L ^ true));
                        if (var7 != 0) {
                           var14 = -2058230243;
                           var14 = bA.k(var14, 1346914524);
                        } else {
                           var14 = Math.max(
                                 670430805 + (-969679360) - (-814292295), 1399595914
                              )
                              ^ -229172201;
                        }
                  }

                  while (true) {
                     switch (var14) {
                        case -1589952617:
                           this.c = (boolean)(0);
                           var14 = -1718800691;
                           var14 = bA.A(var14, 1568303207);
                           break;
                        case -1589952616:
                           if (this.c) {
                              var14 = -1436655650;
                              var14 = bA.B(var14, 605781382);
                           } else {
                              var14 = Math.max(-1145111892 + 1802098801, -1002637202)
                                 ^ -2045514617;
                           }
                           break;
                        case -1589952615:
                           if (!this.d) {
                              var14 = 374882055;
                              var14 = bA.x(var14, -1150003335);
                           } else {
                              var14 = 80328637;
                              var14 = bA.w(var14, 440316157);
                           }
                           break;
                        case -1589952614:
                           this.d = (boolean)var7;
                           uT.a(context, this.width, this.height, var6, this.c, "PLAYER HUD", "Drag panel, armor or totem to arrange  /  Esc to save");
                           return;
                        case -1589952613:
                           if (this.g != 0) {
                              var14 = 2120085432;
                              var14 = bA.D(var14, 941311413);
                           } else {
                              var14 = -16073638;
                              var14 = bA.C(var14, 437233603);
                           }
                           break;
                        case -1589952612:
                           var5.setTopLeft((int)Math.round(mouseX - this.e), (int)Math.round(mouseY - this.f), this.width, this.height);
                           var14 = -501249076;
                           var14 = bA.I(var14, 698722645);
                           break;
                        case -1589952611:
                           if (var7 != 0) {
                              var14 = -1297558579;
                              var14 = bA.q(var14, -1277476455);
                           } else {
                              var14 = 1239363423;
                              var14 = bA.p(var14, 748174005);
                           }
                           break;
                        case -1589952610:
                           if (var7 != 0) {
                              var14 = Math.max(-1668444034 ^ 1210225241, 1579258596)
                                 + 1125756085;
                           } else {
                              var14 = 80328637;
                              var14 = bA.v(var14, -943003708);
                           }
                           break;
                        case -1589952609:
                           throw null;
                        case -1589952608:
                           if (a(mouseX, mouseY, b(var9, var6))) {
                              var14 = 438013042;
                              var14 = bA.u(var14, -1046480694);
                           } else {
                              var14 = 1239363423;
                              var14 = bA.t(var14, -789115676);
                           }
                           break;
                        case -1589952607:
                           if (a(mouseX, mouseY, var6)) {
                              var14 = (-2107551162) / (14) * (1676066297) ^ -1424942735;
                           } else {
                              var14 = 80328637;
                              var14 = bA.y(var14, -911878184);
                           }
                           break;
                        case -1589952606:
                           this.c = (boolean)(1);
                           this.g = 2;
                           this.e = mouseX - (var6[0] + var9[0]);
                           this.f = mouseY - (var6[1] + var9[1]);
                           var14 = (-606129024 + (1771610002))
                                    / 4
                                 - 1267102953
                              ^ 1693237171;
                           break;
                        case -1589952605:
                        default:
                           if (!this.d) {
                              var14 = -77409011;
                              var14 = bA.m(var14, -1263220251);
                           } else {
                              var14 = 670430805;
                              var14 = bA.l(var14, 1257103646);
                           }
                           break;
                        case -1589952604:
                           int var10 = (int)Math.round(mouseX - var6[0] - this.e);
                           int var11 = (int)Math.round(mouseY - var6[1] - this.f);
                           double var12 = var5.hudScale();
                           if (this.g == 2) {
                              var14 = 1534164712;
                              var14 = bA.E(var14, -1173062368);
                           } else {
                              var14 = ((1921662580) - 1486289922 ^ -940621244) + (-1133198759);
                           }

                           int var10001;
                           switch (var14) {
                              case -1701789042:
                              default:
                                 var10001 = 1;
                                 var14 = -1441502365;
                                 var14 = bA.F(var14, 775599705);
                                 break;
                              case -1701789041:
                                 var10001 = 0;
                                 var14 = -1441502365;
                                 var14 = bA.G(var14, -1125491300);
                                 break;
                              case -1701789040:
                                 throw null;
                           }

                           switch (var14) {
                              case 2112617320:
                                 bB.a();
                                 bR.o(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("vntkvm20gp3m", 32) ^ 3472192838660809846L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8ekha0bdgamlh", 32) ^ -4084155720318756175L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("70tgcb8ocqmvv", 32) ^ -3493090879473886209L),
                                    -1
                                 );
                                 return;
                              case 2112617321:
                              default:
                                 var5.setItemTopLeft((boolean)var10001, (int)Math.round(var10 / var12), (int)Math.round(var11 / var12));
                                 var14 = -501249076;
                                 var14 = bA.H(var14, 1454013215);
                                 continue;
                           }
                        case -1589952603:
                           this.c = (boolean)(1);
                           this.g = 1;
                           this.e = mouseX - (var6[0] + var8[0]);
                           this.f = mouseY - (var6[1] + var8[1]);
                           var14 = 80328637;
                           var14 = bA.o(var14, 192818186);
                           break;
                        case -1589952602:
                           if (a(mouseX, mouseY, b(var8, var6))) {
                              var14 = 466870966;
                              var14 = bA.n(var14, 1236575198);
                           } else {
                              var14 = Math.max(
                                    (670430805) + (-969679360) - -814292295,
                                    1399595914
                                 )
                                 ^ -229172201;
                           }
                           break;
                        case -1589952601:
                           if (!this.d) {
                              var14 = -1062648141;
                              var14 = bA.s(var14, -1416405152);
                           } else {
                              var14 = 1239363423;
                              var14 = bA.r(var14, 1299438700);
                           }
                           break;
                        case -1589952600:
                           if (var7 == 0) {
                              var14 = Math.max(1993013085, 1564061011) + (712001594);
                           } else {
                              var14 = -1718800691;
                              var14 = bA.z(var14, 1299646864);
                           }
                           break;
                        case -1589952599:
                           this.c = (boolean)(1);
                           this.g = 0;
                           this.e = mouseX - var6[0];
                           this.f = mouseY - var6[1];
                           var14 = (-606129024 + (1771610002))
                                    / 4
                                 - 1267102953
                              ^ 1693237171;
                     }
                  }
               }
         }
      }
   }

   private static boolean a(int var0, int var1, int[] var2) {
      int var3 = Math.max(Math.max(1170202062, 1052812966), -1728071765)
         - -1477386079;

      while (true) {
         int var10000;
         switch (var3) {
            case -1647379157:
               var10000 = 0;
               var3 = Math.max(Math.max(-185607119, -947176843) ^ 1429874403, -1520943227)
                  + (354795318);
               break;
            case -1647379156:
               if (var1 < var2[1] + var2[3]) {
                  var3 = -1526385455;
                  var3 = bA.N(var3, 1647519936);
               } else {
                  var3 = ((-154444400) / 11 + 343799634 ^ 417786395)
                        * (1709994483)
                     ^ -1431769712;
               }
               continue;
            case -1647379155:
            default:
               if (var0 >= var2[0]) {
                  var3 = 205688136 / (15) + -1661091695;
               } else {
                  var3 = -154444400;
                  var3 = bA.K(var3, -790995836);
               }
               continue;
            case -1647379154:
               throw null;
            case -1647379153:
               if (var0 < var2[0] + var2[2]) {
                  var3 = 841913797;
                  var3 = bA.L(var3, 1752923374);
               } else {
                  var3 = (-154444400 / 11 + (343799634) ^ 417786395)
                        * 1709994483
                     ^ -1431769712;
               }
               continue;
            case -1647379152:
               if (var1 >= var2[1]) {
                  var3 = 563399857;
                  var3 = bA.M(var3, 1702775653);
               } else {
                  var3 = ((-154444400) / (11) + (343799634) ^ 417786395)
                        * (1709994483)
                     ^ -1431769712;
               }
               continue;
            case -1647379151:
               var10000 = 1;
               var3 = Math.max(
                     Math.max(-185607119, -947176843) ^ 1429874403, -1520943227
                  )
                  + (354795318);
         }

         switch (var3) {
            case -1166147910:
               throw null;
            case -1166147909:
            default:
               return (boolean)var10000;
         }
      }
   }

   private static int[] b(int[] var0, int[] var1) {
      int[] var10000 = new int[4];
      var10000[0] = var1[0] + var0[0];
      var10000[1] = var1[1] + var0[1];
      var10000[2] = var0[2];
      var10000[3] = var0[3];
      return var10000;
   }

   public boolean shouldPause() {
      return (boolean)((int)-2101107192L ^ true);
   }

   public void close() {
      int var1 = 734582260;
      var1 = bA.d(var1, -930025939);

      while (true) {
         switch (var1) {
            case -2063274531:
               this.client.setScreen(this.b);
               var1 = -366691790;
               var1 = bA.c(var1, 2129508487);
               break;
            case -2063274530:
               return;
            case -2063274529:
            default:
               if (this.client != null) {
                  var1 = 1445303475;
                  var1 = bA.b(var1, 600234565);
               } else {
                  var1 = -366691790;
                  var1 = bA.a(var1, 1967126830);
               }
               break;
            case -2063274528:
               throw null;
         }
      }
   }

}
