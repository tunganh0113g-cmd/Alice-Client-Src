package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.KeyEvent;
import com.nnpg.aliceclient.core.event.events.MouseClickEvent;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.GuiSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;

public final class pt {
   private static final int a = 199;
   private qC b;
   private boolean c;
   private boolean d;
   private int e;
public static List<Module> a() {
      int var3 = Math.max(-1627246533, 754551397) / (4) / (16)
         + (-1832300717);

      while (true) {
         switch (var3) {
            case -1820510853:
               aG.g(Long.parseUnsignedLong("8essbp11haomb", 32) ^ -8686445564032359743L, Long.parseUnsignedLong("6dfo977d4ciae", 32) ^ 7403646456500209996L);
               var3 = -2056437414;
               var3 = il.h(var3, 59835918);
               break;
            case -1820510852:
            default:
               ArrayList var0 = new ArrayList();
               Iterator var1 = Modules.get().getAll().iterator();
               var3 = 615927550;
               var3 = il.j(var3, -1528213797);

               label35:
               while (true) {
                  Module var2;
                  switch (var3) {
                     case 1717969637:
                     default:
                        if (var1.hasNext()) {
                           var3 = 1296209722;
                           var3 = il.l(var3, 1018285711);
                        } else {
                           var3 = 1205111138;
                           var3 = il.k(var3, -1882405973);
                        }
                        continue;
                     case 1717969638:
                        var2 = (Module)var1.next();
                        if (var2.favorite) {
                           var3 = 1535896272 * -645483771 * (-1802303461)
                                 - -165494068
                              ^ -1876975319;
                        } else {
                           var3 = 802499731;
                           var3 = il.m(var3, 469710170);
                        }
                        break;
                     case 1717969639:
                        var0.sort(nM.q(GuiSettings.get().sort.get()));
                        return var0;
                     case 1717969640:
                        rX.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("ed515ksqt98me", 32) ^ 6445818366766916302L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9n1dbgt91j76b", 32) ^ -7240192228241859381L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d9mtkv1kfqvns", 32) ^ -1496403472164225284L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fkvutcaj9un67", 32) ^ -4210903710796129081L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("f5vndap0340kp", 32) ^ -5557743935428623719L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a9hmeobctuoak", 32) ^ -7262390012814073516L),
                           0,
                           15,
                           2,
                           1
                        );
                        ob.c(
                           2,
                           -1,
                           0,
                           16,
                           -6,
                           100,
                           2
                        );
                        var3 = 334207948;
                        var3 = il.i(var3, -1232309505);
                        continue;
                  }

                  while (true) {
                     switch (var3) {
                        case 1337508300:
                           var3 = (
                                    ((615927550) * (45132345) ^ 716410236)
                                       - (-2051099493)
                                 )
                                 / 7
                              + 1623587435;
                           continue label35;
                        case 1337508301:
                        default:
                           var0.add(var2);
                           var3 = 802499731
                              - (-663122960)
                              + 1876435762
                              - -343633898
                              - (-1946783245);
                           break;
                        case 1337508302:
                           iC.l(
                              Double.longBitsToDouble(Long.parseUnsignedLong("bpjkchlaf5ri6", 32) ^ -4841778010733220282L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("f5cf10ihqjc3a", 32) ^ 5571481624075939946L),
                              6,
                              1,
                              7,
                              10,
                              32,
                              0
                           );
                           G.m(1);
                           var3 = Math.max(224775002, 1150259149) - (-108850985)
                              ^ -40469021;
                     }
                  }
               }
         }
      }
   }

   @AliceHandler(priority = 199, order = 0)
   private void b(KeyEvent var1) {
      int var2 = 1777646633;
      var2 = il.t(var2, 1358372524);

      while (true) {
         switch (var2) {
            case 1411031790:
               if (var1.action == KeyAction.Repeat) {
                  var2 = (-624636503 + (-428505854)) * 1007869981 / (10)
                     - -1491621485;
               } else {
                  var2 = 1712433244;
                  var2 = il.q(var2, 1478921119);
               }
               break;
            case 1411031791:
               if (this.e((boolean)((int)6721543L ^ true), var1.key(), var1.modifiers())) {
                  var2 = ((-369024896) + (647510372)) / 7 - (-54986309)
                     ^ 1302785694
                     ^ 471490422;
               } else {
                  var2 = 2116087660 + -1362947157 - -657891292;
               }
               break;
            case 1411031792:
               if (this.d) {
                  var2 = (473601583 - -237598282) / 8
                     ^ 1364599674;
               } else {
                  var2 = 2116087660 + -1362947157 - (-657891292);
               }
               break;
            case 1411031793:
               var1.cancel();
               var2 = 2116087660;
               var2 = il.s(var2, -683242439);
               break;
            case 1411031794:
               this.f((boolean)((int)122467645L ^ true), var1.key());
               var2 = 2116087660;
               var2 = il.p(var2, -1647413931);
               break;
            case 1411031795:
               return;
            case 1411031796:
               var1.cancel();
               var2 = 2116087660 + -1362947157 - -657891292;
               break;
            case 1411031797:
               if (var1.key() == this.e) {
                  var2 = 57814084 * (-322417391) + 1538203668 - (30704857)
                     ^ 1690656078;
               } else {
                  var2 = (2116087660) + -1362947157 - (-657891292);
               }
               break;
            case 1411031798:
               iz.r(Double.longBitsToDouble(Long.parseUnsignedLong("2fjiibd76q620", 32) ^ 1746924257577605184L), -1);
               p.k(-6, 0);
               return;
            case 1411031799:
               if (this.c) {
                  var2 = (Math.max(348107264, 1715877494) - -1203721523) * (91266067)
                     ^ 1676086040
                     ^ -2054557597;
               } else {
                  var2 = 2116087660;
                  var2 = il.r(var2, -1290685581);
               }
               break;
            case 1411031800:
            default:
               if (var1.action == KeyAction.Release) {
                  var2 = 626265479;
                  var2 = il.o(var2, 1848066042);
               } else {
                  var2 = 269245047;
                  var2 = il.n(var2, -1670314966);
               }
         }
      }
   }

   @AliceHandler(priority = 199, order = 1)
   private void c(MouseClickEvent var1) {
      int var2 = -1740489386;
      var2 = il.y(var2, -258800804);

      while (true) {
         switch (var2) {
            case -922746181:
               jU.f(
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(-1082130432),
                  0,
                  (boolean)((int)-39130711L ^ true)
               );
            case -922746176:
               this.f((boolean)((int)-1853011064L ^ true), var1.button());
               var2 = ((-784921932) - -1345119662) * 2111943873 ^ 1484727075;
               break;
            case -922746180:
               if (var1.action == KeyAction.Press) {
                  var2 = ((609391384) - -2062484625 + 980822979) * 838736743
                     + 1028390474;
               } else {
                  var2 = ((-784921932) - -1345119662) * 2111943873 ^ 1484727075;
               }
               break;
            case -922746179:
               var1.cancel();
               var2 = ((-784921932) - (-1345119662)) * (2111943873) ^ 1484727075;
               break;
            case -922746178:
               if (this.e((boolean)((int)-1283564386L ^ true), var1.button(), 0)) {
                  var2 = ((-1598023056) / 6 - (-1224325890) - 1192908578)
                        / (7)
                     + (-889186199);
               } else {
                  var2 = ((-784921932) - (-1345119662)) * (2111943873) ^ 1484727075;
               }
               break;
            case -922746177:
            default:
               if (var1.action == KeyAction.Release) {
                  var2 = -802038635;
                  var2 = il.x(var2, -1329327634);
               } else {
                  var2 = 127741355 / 15 + 25956877 - 957219147;
               }
               break;
            case -922746175:
               return;
         }
      }
   }

   @AliceHandler(order = 2)
   private void d(TickEvent.Post var1) {
      int var3 = Math.max(-2004279119, -499304975) + 692392324;

      while (true) {
         switch (var3) {
            case 193087347:
               return;
            case 193087348:
               return;
            case 193087349:
            default:
               if (!this.c) {
                  var3 = -1075567949 * (640072673) / 14 ^ 199326720;
               } else {
                  var3 = 1427904929;
                  var3 = il.u(var3, 1316674806);
               }
               continue;
            case 193087350:
               Window var2 = MinecraftClient.getInstance().getWindow();
               if (!h(var2, this.d, this.e)) {
                  var3 = 211493598;
                  var3 = il.v(var3, 425217625);
               } else {
                  var3 = (-1840376819) * (1659680139) * (-225371607) + -648588727;
               }
         }

         while (true) {
            switch (var3) {
               case 312544944:
                  return;
               case 312544945:
               default:
                  this.f(this.d, this.e);
                  var3 = -1840376819;
                  var3 = il.w(var3, 1475108772);
                  break;
               case 312544946:
                  return;
            }
         }
      }
   }

   private boolean e(boolean var1, int var2, int var3) {
      int var7 = -1309499939;
      var7 = il.M(var7, -695360628);

      label64:
      while (true) {
         GuiSettings var4;
         switch (var7) {
            case 1718659933:
               if (this.b != null) {
                  var7 = (-1918160847 ^ 2086184561 ^ 1027111281)
                     - (-2092421510)
                     - (-1087387438)
                     - 602098823;
               } else {
                  var7 = 305816952;
                  var7 = il.H(var7, -1524308005);
               }
               continue;
            case 1718659934:
               return (boolean)((int)431839135L ^ true);
            case 1718659935:
               break label64;
            case 1718659936:
            default:
               if (!this.c) {
                  var7 = Math.max(1071343835 + (2048077309), -249320726)
                        * 1658176361
                     + (-1964158109);
               } else {
                  var7 = -1918160847;
                  var7 = il.G(var7, 967562478);
               }
               continue;
            case 1718659937:
               var4 = GuiSettings.get();
               if (var4.radial.get()) {
                  var7 = 1005125283;
                  var7 = il.I(var7, -904465673);
               } else {
                  var7 = 612275607 - 1468785449 - 1267655937;
               }
         }

         while (true) {
            switch (var7) {
               case -2124165781:
               default:
                  if (!var4.radialKey.get().matches(var1, var2, var3)) {
                     var7 = (612275607) - (1468785449) - 1267655937;
                  } else {
                     var7 = 347763422;
                     var7 = il.J(var7, 1416847054);
                  }
                  break;
               case -2124165780:
                  break label64;
               case -2124165779:
                  return (boolean)((int)-90096936L ^ true);
               case -2124165778:
                  MinecraftClient var5 = MinecraftClient.getInstance();
                  if (var5.currentScreen != null) {
                     var7 = -1996392324;
                     var7 = il.L(var7, 96442849);
                  } else {
                     var7 = -1272682497;
                     var7 = il.K(var7, -616935132);
                  }

                  switch (var7) {
                     case -172642208:
                        qC var6 = new qC(this::g);
                        this.b = var6;
                        var5.setScreen(var6);
                        if (var5.currentScreen != var6) {
                           var7 = 1857129550 + 1779646015
                              ^ 546294780
                              ^ 591925511;
                        } else {
                           var7 = Math.max(882211487 ^ -204590423, -1519249595)
                              - -2116243917
                              - (1929391291)
                              + (142910255);
                        }

                        switch (var7) {
                           case -620556171:
                              uL.c(
                                 255,
                                 127,
                                 -2,
                                 10,
                                 10,
                                 Float.intBitsToFloat(1092616192),
                                 Float.intBitsToFloat(1065353216)
                              );
                              vE.g(
                                 6,
                                 0,
                                 2,
                                 14,
                                 0,
                                 14,
                                 -1
                              );
                              return (boolean)((int)-25539309L ^ true);
                           case -620556170:
                           default:
                              this.b = null;
                              return (boolean)((int)-1610047457L ^ true);
                           case -620556169:
                              this.c = (boolean)(1);
                              this.d = var1;
                              this.e = var2;
                              return (boolean)((int)-1623709527L ^ true);
                        }
                     case -172642207:
                        break label64;
                     case -172642206:
                     default:
                        return (boolean)(0);
                  }
            }
         }
      }

      ed.p(
         Double.longBitsToDouble(Long.parseUnsignedLong("2hoomr9fftefr", 32) ^ 7546369252765121019L),
         Double.longBitsToDouble(Long.parseUnsignedLong("827eehdkth3qd", 32) ^ -9142924570320662707L)
      );
      gT.i(
         1,
         -12466,
         1000,
         Double.longBitsToDouble(Long.parseUnsignedLong("3j7cn0qukd3ve", 32) ^ -466800931161862162L),
         Double.longBitsToDouble(Long.parseUnsignedLong("b42sfdtbqbkci", 32) ^ -995419284250963566L)
      );
      return (boolean)((int)-596259496L ^ true);
   }

   private void f(boolean var1, int var2) {
      int var7 = Math.max(
            Math.max(-1841777207 / (13), 337647618), 998247687
         )
         - 1304971908;

      while (true) {
         switch (var7) {
            case -306724222:
               if (this.e != var2) {
                  var7 = 79566108;
                  var7 = il.b(var7, -257012224);
               } else {
                  var7 = Math.max(
                        -1161546522 / 14 ^ 441544684, 1007107636
                     )
                     - 1313831855;
               }
               break;
            case -306724221:
            default:
               if (this.c) {
                  var7 = -2026141429 / 13 + -150867187;
               } else {
                  var7 = ((79566108) + -1629989218 ^ -1494375435 ^ 920297370)
                     - (1172936015);
               }
               break;
            case -306724220:
               if (this.d == var1) {
                  var7 = ((815722499) - (691610300)) * (-1657074047)
                     ^ -933982139;
               } else {
                  var7 = (79566108 + -1629989218 ^ -1494375435 ^ 920297370)
                     - 1172936015;
               }
               break;
            case -306724219:
               this.c = (boolean)(0);
               qC var3 = this.b;
               if (var3 == null) {
                  var7 = 1342517367;
                  var7 = il.d(var7, 2035877425);
               } else {
                  var7 = -1808571792;
                  var7 = il.c(var7, -1401895144);
               }

               switch (var7) {
                  case -1989474120:
                  default:
                     return;
                  case -1989474119:
                     break;
                  case -1989474118:
                     MinecraftClient var4 = MinecraftClient.getInstance();
                     Window var5 = var4.getWindow();
                     Module var6 = var3.a(var4.mouse.getScaledX(var5), var4.mouse.getScaledY(var5));
                     if (var4.currentScreen == var3) {
                        var7 = -69317122;
                        var7 = il.e(var7, -2027789981);
                     } else {
                        var7 = -1881612366
                           + -1150860825
                           + (360000198)
                           - (474680129);
                     }

                     while (true) {
                        switch (var7) {
                           case 1147814173:
                              var6.toggle();
                              var7 = Math.max(-1050526076 - 1046905011 ^ -961429475, 1863361097)
                                    / (14)
                                 + (1014716955);
                              break;
                           case 1147814174:
                              if (var6 != null) {
                                 var7 = 291650770 ^ -1732758647 ^ -844083642;
                              } else {
                                 var7 = -1050526076;
                                 var7 = il.g(var7, -1442759022);
                              }
                              break;
                           case 1147814175:
                           default:
                              var4.setScreen(null);
                              var7 = -1881612366;
                              var7 = il.f(var7, -1069123610);
                              break;
                           case 1147814176:
                              return;
                           case 1147814177:
                              eJ.h(Double.longBitsToDouble(Long.parseUnsignedLong("5ofdnp3lg0ghs", 32) ^ -2031765783310220740L));
                              var7 = -1480541;
                              var7 = il.a(var7, 2050566698);
                        }
                     }
               }
            case -306724217:
               cg.o(
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("cqabgm51qvdjt", 32) ^ -947602339937667459L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("lg9l1s4g5jm3", 32) ^ 5386644968003784387L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("s9vsapqlb56c", 32) ^ 5631747307316024524L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("sgs3a1473nhh", 32) ^ -5646525126956425679L)
               );
               return;
            case -306724218:
               return;
         }
      }
   }

   private void g(qC var1) {
      int var2 = -365618334 * (1933508299) + -587873634;

      while (true) {
         switch (var2) {
            case -302402223:
               this.b = null;
               var2 = 1847247898;
               var2 = il.F(var2, 2010680604);
               break;
            case -302402222:
               throw null;
            case -302402221:
               return;
            case -302402220:
            default:
               if (this.b == var1) {
                  var2 = Math.max(1962871183 * 1599660723, -1831407108)
                     ^ -1559078484;
               } else {
                  var2 = 1847247898;
                  var2 = il.E(var2, -974774698);
               }
         }
      }
   }

   private static boolean h(Window var0, boolean var1, int var2) {
      int var3 = (-1926340083 ^ -991672484 ^ 1059176220) / 8
         ^ -614010902;

      while (true) {
         int var10000;
         switch (var3) {
            case -709124962:
               if (GLFW.glfwGetMouseButton(var0.getHandle(), var2) == 1) {
                  var3 = 677973670 - 1387098629;
               } else {
                  var3 = -2134585734;
                  var3 = il.C(var3, -1576192774);
               }
               continue;
            case -709124961:
               return InputUtil.isKeyPressed(var0, var2);
            case -709124960:
               return (boolean)(0);
            case -709124959:
               var10000 = 1;
               var3 = (-611751147 - -1481693814) / (16) * 1122681397
                  - (376773925)
                  + 1211589608;
               break;
            case -709124958:
               var10000 = 0;
               var3 = -611751147;
               var3 = il.D(var3, -1967263567);
               break;
            case -709124957:
            default:
               if (var1) {
                  var3 = -60044875;
                  var3 = il.B(var3, 111165549);
               } else {
                  var3 = -1540154207;
                  var3 = il.A(var3, 507042504);
               }
               continue;
         }

         while (true) {
            switch (var3) {
               case 2088762619:
               default:
                  return (boolean)var10000;
               case 2088762620:
                  jn.w(Long.parseUnsignedLong("3fo0v5mkn7ku3", 32) ^ 4026252347846152235L, 32L);
                  pG.T((boolean)(1), 2, -5);
                  var3 = -719064559;
                  var3 = il.z(var3, -2008541440);
            }
         }
      }
   }

}
