package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.GuiState;
import com.nnpg.aliceclient.gui.SettingsPanel;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.screens.ModuleScreen;
import com.nnpg.aliceclient.gui.sketch.SketchDraw;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WList;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.hud.HudEditorScreen;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class bO extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int a = 440;
   private static final int b = 620;
   private static final int c = 250;
   private static final int d = 380;
   private static final int e = 11;
   private static final int f = 40;
   private static final int g = 10;
   private static final int h = 28;
   private static final int i = 32;
   private static final int j = 7;
   private static final int k = 9;
   private static final int l = 27;
   private static final int m = 39;
   private static final int n = 6;
   private static final int o = 10;
   private static final int p = 24;
   private static final int q = 14;
   private static final float r = 0.15F;
   private static final int s = 20;
   private static final int t = 190;
   private static final int u = 12;
   private static final float v = 1.5F;
   private static final float w = 0.55F;
   private static final int x = -8054;
   private static final int y = -1192825611;
   private static final int z = 1894182133;
   private static final int A = -856887049;
   private static final String B;
   private static final String C;
   private static final String[] D;
   private static final String[][] E;
public bO(Modules var1, GuiTheme var2, GuiSettings var3) {
      super(Text.literal("ALICE"));
      this.H = Objects.requireNonNull(var1, "modules");
      this.I = Objects.requireNonNull(var2, "theme");
      this.J = Objects.requireNonNull(var3, "guiSettings");
      this.L = new SettingsPanel(var3.settings, var2);
      this.M = new WTextBox(() -> this.T, var1x -> {
         this.T = var1x;
         this.X = 0;
         return (boolean)(1);
      }, (boolean)(1), "T\u00ecm module, setting\u2026").leadingInset(18).radius(10).bare();
      this.U = this.s();
      this.a();
   }

   private void a() {
      int var3 = -1949139849;
      var3 = nz.dQ(var3, -2032023572);

      while (true) {
         switch (var3) {
            case -599974042:
               gn.i(14);
               bY.c(-1, 9, -8, 11322, false);
               var3 = 1246495861;
               var3 = nz.dL(var3, 1871108385);
               break;
            case -599974041:
            default:
               GuiState var1 = this.J.state;
               if (var1.query == null) {
                  var3 = (1819349644) / 13 / 7 ^ 305935288;
               } else {
                  var3 = (118577118 / 9 - (1900133400) ^ 1035416713)
                        / 14
                     + (412874098);
               }

               String var10001;
               switch (var3) {
                  case 319627947:
                     throw null;
                  case 319627948:
                     var10001 = var1.query;
                     var3 = -1729379658;
                     var3 = nz.dM(var3, -1270803024);
                     break;
                  case 319627949:
                  default:
                     var10001 = "";
                     var3 = -1729379658 ^ 1698721582 ^ -1650687887;
               }

               Module var10000;
               label53:
               switch (var3) {
                  case 1614228969:
                  default:
                     this.T = var10001;
                     this.X = var1.moduleScroll;
                     this.L.list().setScroll(var1.guiScroll);
                     if (var1.module == null) {
                        var3 = (828736917) - (902348889) - -1669629197;
                     } else {
                        var3 = -1473218137 / (6) * -1980104939 / (16)
                           ^ 1610140310;
                     }

                     switch (var3) {
                        case 1596017225:
                        default:
                           var10000 = null;
                           var3 = 288809770 + -58341516
                              ^ -929392794;
                           break label53;
                        case 1596017227:
                           ua.k(2, 0);
                        case 1596017226:
                           var10000 = this.H.get(var1.module);
                           var3 = 288809770 + (-58341516)
                              ^ -929392794;
                           break label53;
                     }
                  case 1614228970:
                     nq.n(
                        Long.parseUnsignedLong("bmtbvq0v4sovm", 32) ^ -4938900883966630922L,
                        Long.parseUnsignedLong("26ik83se93csa", 32) ^ 2542994606808740746L,
                        1
                     );
                     return;
               }

               while (true) {
                  switch (var3) {
                     case -987349513:
                        nQ.y(
                           Double.longBitsToDouble(Long.parseUnsignedLong("853npih38kc0n", 32) ^ 4431253498613084183L),
                           5,
                           10,
                           Double.longBitsToDouble(Long.parseUnsignedLong("c05m4b53jujln", 32) ^ -9216963699640676681L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6oo0796umsu47", 32) ^ 3189682449377294471L),
                           -7
                        );
                        var3 = Math.max(996679203, -1097356977) + (373046752)
                           ^ 1852692494;
                        break;
                     case -987349512:
                     default:
                        Module var2 = var10000;
                        if (var2 != null) {
                           var3 = -1466562147
                              ^ -134686912
                              ^ -1554463355
                              ^ 747493977;
                        } else {
                           var3 = (-410937529) / (12) / (15)
                              - (1305859690)
                              + (515140947);
                        }

                        while (true) {
                           switch (var3) {
                              case -793001729:
                                 return;
                              case -793001728:
                                 if (this.m().contains(var2)) {
                                    var3 = -1120732485;
                                    var3 = nz.dO(var3, -289278662);
                                 } else {
                                    var3 = -410937529 / (12) / (15)
                                       - (1305859690)
                                       + (515140947);
                                 }
                                 break;
                              case -793001727:
                              default:
                                 if (this.U != G) {
                                    var3 = -439262747;
                                    var3 = nz.dN(var3, -1453299626);
                                 } else {
                                    var3 = (-410937529) / (12) / 15
                                       - 1305859690
                                       + 515140947;
                                 }
                                 break;
                              case -793001726:
                                 this.V = var2;
                                 this.j(var2).list().setScroll(var1.settingsScroll);
                                 var3 = -410937529;
                                 var3 = nz.dP(var3, -692545035);
                                 break;
                              case -793001725:
                                 throw null;
                           }
                        }
                  }
               }
         }
      }
   }

   private void b() {
      int var2 = 343571123 / (2) + (1915207390);
      GuiState var1;
      GuiState var10000;
      switch (var2) {
         case 2086992951:
         default:
            var1 = this.J.state;
            var10000 = var1;
            if (this.U == null) {
               var2 = -939507616;
               var2 = nz.cF(var2, -1481370238);
            } else {
               var2 = -1923774091;
               var2 = nz.cE(var2, 578500418);
            }
            break;
         case 2086992952:
            return;
      }

      int var10001;
      label45:
      while (true) {
         String var13;
         switch (var2) {
            case -702583700:
               var10001 = 0;
               var2 = -1485745394;
               var2 = nz.cJ(var2, 1556200679);
               break label45;
            case -702583699:
               var13 = null;
               var2 = -1024693604;
               var2 = nz.cI(var2, -1037216312);
               break;
            case -702583698:
            default:
               var13 = null;
               var2 = -338733403;
               var2 = nz.cG(var2, -2005694260);
               break;
            case -702583697:
               var13 = this.U.b();
               var2 = -338733403 + 811182920 + 1115862488;
               break;
            case -702583696:
               var13 = this.V.name;
               var2 = Math.max(
                     589276415 - -467535831 - (-868908427),
                     1183634532
                  )
                  - 337408669;
               break;
            case -702583695:
               var10001 = this.j(this.V).list().getScroll();
               var2 = -1485745394;
               var2 = nz.cK(var2, -1116457964);
               break label45;
            case -702583694:
               fH.d(8, 2, 3);
               gn.B(100, 0, 1);
               var2 = Math.max((-1960371280) * 749666759 / (12), -746443309)
                     / 12
                  + -143055388;
               continue;
         }

         switch (var2) {
            case 1588312004:
               var10000.module = var13;
               var1.query = this.T;
               var1.moduleScroll = this.X;
               var10000 = var1;
               if (this.V == null) {
                  var2 = (232234398 + (1601336551)) * -1676945489
                     ^ 351811463;
               } else {
                  var2 = (
                        Math.max(351712720 + 1033762446, -41230573)
                           ^ -1620255119
                     )
                     - 1351117073
                     + 1487889235;
               }
               break;
            case 1588312005:
            default:
               var10000.page = var13;
               var10000 = var1;
               if (this.V == null) {
                  var2 = -115657586;
                  var2 = nz.cH(var2, -841180663);
               } else {
                  var2 = -1990108828 / (2) * -23828827
                     + (948515254);
               }
               break;
            case 1588312006:
               kk.j(
                  2,
                  1,
                  0,
                  2,
                  0,
                  256
               );
               return;
         }
      }

      switch (var2) {
         case -656468410:
            ma.a();
         case -656468411:
         default:
            var10000.settingsScroll = var10001;
            var1.guiScroll = this.L.list().getScroll();
      }
   }

   public void init() {
      int var2 = 1531278658;
      var2 = nz.ek(var2, 2061139668);
      switch (var2) {
         case -1099481765:
            throw null;
         case -1099481764:
         default:
            int[] var1 = kx.d(this.width, this.height);
            this.ab = var1[0];
            this.ac = var1[1];
            this.ad = var1[2];
            this.ae = var1[3];
            if (!this.Z) {
               var2 = 1878782783;
               var2 = nz.ei(var2, 1318850038);
            } else {
               var2 = 113562817;
               var2 = nz.eh(var2, 1284433639);
            }
      }

      while (true) {
         switch (var2) {
            case -952869160:
               return;
            case -952869159:
            default:
               this.Z = (boolean)(1);
               this.N.b(Float.intBitsToFloat(0));
               var2 = 113562817;
               var2 = nz.ej(var2, 2107557406);
               break;
            case -952869158:
               gT.d(Long.parseUnsignedLong("85dimor7p4f7a", 32) ^ -9027932991131599638L);
               return;
         }
      }
   }

   public boolean shouldPause() {
      return (boolean)((int)1027098352L ^ true);
   }

   public void tick() {
      int var1 = Math.max(
            Math.max(-640836346 - -1335934663, 624678139), 1467153862
         )
         - 1842176328
         + (-15582787);

      while (true) {
         switch (var1) {
            case -390605253:
            default:
               if (this.J == GuiSettings.get()) {
                  var1 = -1389041209;
                  var1 = nz.fj(var1, -824419626);
               } else {
                  var1 = 76413654;
                  var1 = nz.fi(var1, 245986492);
               }
               break;
            case -390605252:
               if (this.J.theme.get() != GuiSettings.Theme.Frost) {
                  var1 = 503254403;
                  var1 = nz.fl(var1, -668895873);
               } else {
                  var1 = 76413654;
                  var1 = nz.fk(var1, 1201061972);
               }
               break;
            case -390605251:
               bi.z(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(1092616192));
               return;
            case -390605250:
               ClickGuiKey.open();
               var1 = (76413654) / (8) - 400156955;
               break;
            case -390605249:
               return;
         }
      }
   }

   public void removed() {
      this.O();
      this.b();
   }

   private static int c(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public Category d() {
      int var1 = (1858552968) + (-1677874247) ^ -602926364;

      while (true) {
         Category var10000;
         switch (var1) {
            case -690691421:
               var10000 = this.U.a();
               var1 = 1154487503;
               var1 = nz.dH(var1, -382181052);
               break;
            case -690691420:
               throw null;
            case -690691419:
            default:
               if (this.U == null) {
                  var1 = (468122930 - 475662347) * (-386756231) / (5)
                     ^ 665637868;
               } else {
                  var1 = -1164137922;
                  var1 = nz.dF(var1, -196680226);
               }
               continue;
            case -690691418:
               var10000 = null;
               var1 = 1154487503;
               var1 = nz.dG(var1, 1616868293);
         }

         while (true) {
            switch (var1) {
               case -1659966753:
                  hF.c();
                  rW.a();
                  var1 = (1979165222 / (11) ^ -1071744580 ^ -2019510036)
                     + (25991603);
                  break;
               case -1659966752:
               default:
                  return var10000;
            }
         }
      }
   }

   public void e(Category var1) {
      int var2 = (
            Math.max(Math.max(1312753887, 559792089), -705261668) ^ 823324930
         )
         + 69276739
         + (-468603094);

      while (true) {
         switch (var2) {
            case 1734393162:
            default:
               if (var1 != null) {
                  var2 = 1922310013;
                  var2 = nz.gg(var2, 1283789094);
               } else {
                  var2 = -1325426911;
                  var2 = nz.gf(var2, -2066322043);
               }
               break;
            case 1734393163:
               return;
            case 1734393164:
               this.q(new ak(var1, var1.name));
               var2 = -1325426911;
               var2 = nz.gh(var2, -1262031645);
               break;
            case 1734393165:
               return;
         }
      }
   }

   public void f() {
      this.q(G);
   }

   public boolean g() {
      int var1 = 1360199245;
      var1 = nz.fF(var1, -159064022);

      int var10000;
      label20:
      while (true) {
         switch (var1) {
            case 1580816256:
               var10000 = 0;
               var1 = 1231551648;
               var1 = nz.fE(var1, 661639576);
               break label20;
            case 1580816257:
               ed.o(
                  Double.longBitsToDouble(Long.parseUnsignedLong("frcul5nev6503", 32) ^ 4779398022544167939L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("csc4m5s6qqkr0", 32) ^ 1016289794762560352L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("92spa9g20vj7b", 32) ^ -7965976809914250005L)
               );
            case 1580816255:
               var10000 = 1;
               var1 = (1231551648) - 2106874698 - (1398091778);
               break label20;
            case 1580816258:
            default:
               if (this.U == G) {
                  var1 = Math.max(-2104960490, -43664328) / 12
                     - -1584454949;
               } else {
                  var1 = 1118814982 - (451211757) + 913213031;
               }
         }
      }

      switch (var1) {
         case 2021552467:
            eH.T(16, -8, 1);
            kk.h(Double.longBitsToDouble(Long.parseUnsignedLong("7trhtsampbim2", 32) ^ 4534629918592846530L));
         case 2021552468:
         default:
            return (boolean)var10000;
      }
   }

   public Module h() {
      return this.V;
   }

   public void i(Module var1) {
      int var2 = -941125049;
      var2 = nz.dE(var2, -1536463979);

      while (true) {
         switch (var2) {
            case -300920627:
               jE.n(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4or8ebspfhef1", 32) ^ 5507073721383827937L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8qgdmog3tsrui", 32) ^ -3667980943431405614L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("csu6726jk7tld", 32) ^ 8181007601753126573L),
                  (boolean)(1),
                  14
               );
            case -300920624:
            default:
               this.V = var1;
               if (var1 != null) {
                  var2 = Math.max(
                           -960525135 + (-1437016648), -1948199588
                        )
                        * -1003673389
                     + -841272253;
               } else {
                  var2 = 2001301110;
                  var2 = nz.dC(var2, -1099151722);
               }
               break;
            case -300920626:
               this.j(var1).list().setScroll(0);
               this.Y = (boolean)(1);
               var2 = 2001301110;
               var2 = nz.dD(var2, 1989568247);
               break;
            case -300920625:
               return;
         }
      }
   }

   public SettingsPanel j(Module var1) {
      return this.K.computeIfAbsent(var1, var1x -> new SettingsPanel(var1x, this.I));
   }

   public String k() {
      return this.T;
   }

   public void l(String var1) {
      int var2 = 490037277;
      var2 = nz.L(var2, 3486701);
      switch (var2) {
         case -1218738847:
         default:
            if (var1 == null) {
               var2 = -118164928;
               var2 = nz.J(var2, -719387713);
            } else {
               var2 = 1288232604 + 1013507554 ^ -276374900;
            }
            break;
         case -1218738846:
            iu.c(Double.longBitsToDouble(Long.parseUnsignedLong("423tbigni97an", 32) ^ -72150416080200361L));
            return;
      }

      String var10001;
      label23:
      while (true) {
         switch (var2) {
            case 1723277040:
               bi.v(Long.parseUnsignedLong("ck5de7dtb4tks", 32) ^ 3885007533052365155L, Long.parseUnsignedLong("69af859lbbas4", 32) ^ 7253583943733455812L);
               wa.e(Double.longBitsToDouble(Long.parseUnsignedLong("bdt35n21gdpq9", 32) ^ -651784202915223735L));
               var2 = 881277371;
               var2 = nz.I(var2, -107083730);
               break;
            case 1723277041:
            default:
               var10001 = "";
               var2 = ((1427105519) - (2045063807) - -603177070)
                     * (617711033)
                  - (-803249446);
               break label23;
            case 1723277042:
               var10001 = var1;
               var2 = 1427105519;
               var2 = nz.K(var2, -481391009);
               break label23;
         }
      }

      switch (var2) {
         case 14182291:
            return;
         case 14182292:
         default:
            this.T = var10001;
            this.X = 0;
      }
   }

   public List<Module> m() {
      int var5 = ((-112607245) + -879594088)
            * (-1552689407)
            * (85262285)
            * 1410247173
         - (1553736712);
      ArrayList var1;
      String var2;
      switch (var5) {
         case 2093726082:
            ly.v(13, Float.intBitsToFloat(0));
            uA.a();
            return null;
         case 2093726083:
         default:
            var1 = new ArrayList();
            var2 = this.T.trim().toLowerCase(Locale.ROOT);
            if (!var2.isEmpty()) {
               var5 = (-1959433716 ^ -2082814217 ^ 531432594) + -899299566;
            } else {
               var5 = 2114029981;
               var5 = nz.cr(var5, -1409151932);
            }
      }

      label96:
      while (true) {
         Iterator var3;
         switch (var5) {
            case -509055112:
               if (this.W == cu.c) {
                  var5 = Math.max(Math.max(307655035, -1739378446), 935129105)
                     + -1444184206;
               } else {
                  var5 = -1731567061 + 1676445587 ^ 488539843;
               }
               continue;
            case -509055111:
               var1.removeIf(var0 -> (boolean)(!var0.isActive() ? 1 : 0));
               var5 = (
                        Math.max(Math.max(-1937636987, -1476071078), 438743634)
                           - (721975840)
                     )
                     / (7)
                  ^ 473888041;
               continue;
            case -509055109:
            default:
               var3 = this.H.getAll().iterator();
               var5 = -59035926;
               var5 = nz.cs(var5, -342167231);
               break;
            case -509055108:
               iO.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5pncb57g288v0", 32) ^ 7151024795304600544L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("603u3fc2tu7a0", 32) ^ 2330264790357712192L)
               );
               sW.t(1, 100);
            case -509055110:
               var3 = this.H.getAll().iterator();
               var5 = ((776667310) * -239924141 - -1996720850) / 10
                  + -437104192;
               break;
            case -509055107:
               var1.sort(nM.q(this.J.sort.get()));
               return var1;
            case -509055106:
               if (this.W == cu.b) {
                  var5 = (-194121787 ^ 879358250 ^ 1699735734)
                     - 1474696417
                     - 463280600
                     - (1344296999);
               } else {
                  var5 = (
                           Math.max(Math.max(-1937636987, -1476071078), 438743634)
                              - 721975840
                        )
                        / (7)
                     ^ 473888041;
               }
               continue;
            case -509055105:
               var1.addAll(this.H.getGroup(this.U.a()));
               var5 = (-686511882) + (1320805316) + (-1143348540);
               continue;
            case -509055104:
               if (this.U != null) {
                  var5 = 1518167549
                     + 461064645
                     - (1545382136)
                     + (-942905160);
               } else {
                  var5 = -686511882;
                  var5 = nz.cA(var5, -842761815);
               }
               continue;
            case -509055103:
               if (this.U == F) {
                  var5 = (311837011) * -2131045113 ^ 808171327;
               } else {
                  var5 = -538873310 - (1072892346) + (1102710552);
               }
               continue;
            case -509055102:
               if (this.U.a() != null) {
                  var5 = -222483191;
                  var5 = nz.cC(var5, 549646884);
               } else {
                  var5 = -686511882;
                  var5 = nz.cB(var5, 455293285);
               }
               continue;
            case -509055101:
               var1.removeIf(var0 -> (boolean)(!var0.favorite ? (int)-1095303977L ^ true : 0));
               var5 = -1731567061;
               var5 = nz.cD(var5, 1274830081);
               continue;
         }

         label94:
         while (true) {
            Module var4;
            switch (var5) {
               case -321296062:
                  var5 = (-686511882) + 1320805316 + -1143348540;
                  continue label96;
               case -321296061:
                  var4 = (Module)var3.next();
                  if (o(var4, var2)) {
                     var5 = 13243686 * (1206265273) / (16)
                           + -398903286
                        ^ 458292494;
                  } else {
                     var5 = 835643932;
                     var5 = nz.cv(var5, 2120807643);
                  }
                  break;
               case -321296060:
                  var5 = (-686511882) + 1320805316 + -1143348540;
                  continue label96;
               case -321296059:
               default:
                  if (var3.hasNext()) {
                     var5 = 1518922838;
                     var5 = nz.cu(var5, 1401756632);
                  } else {
                     var5 = 652907575;
                     var5 = nz.ct(var5, -2041199688);
                  }
                  continue;
               case -321296057:
                  var4 = (Module)var3.next();
                  if (var4.favorite) {
                     var5 = 1484451159;
                     var5 = nz.cy(var5, -766935709);
                  } else {
                     var5 = (Math.max(2089829998, -1941961121) ^ -1765251616)
                        - (-993770769)
                        - (796383007);
                  }
                  break;
               case -321296056:
                  com.nnpg.aliceclient.access.b.af.h();
                  fH.u(
                     13,
                     7,
                     0,
                     (boolean)((int)-717858568L ^ true),
                     0,
                     (boolean)((int)1510802150L ^ true),
                     -1,
                     -1,
                     -1,
                     -1,
                     (boolean)((int)-1664949259L ^ true),
                     (boolean)(1),
                     13393,
                     3,
                     -1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("4742aut1o7msh", 32) ^ 8962245684317379473L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("386ash031oqih", 32) ^ 3754133503677852241L),
                     (boolean)((int)321217427L ^ true),
                     1,
                     -1,
                     10
                  );
               case -321296058:
                  if (var3.hasNext()) {
                     var5 = -249640017;
                     var5 = nz.cx(var5, 1791447587);
                  } else {
                     var5 = -778025529 / (11) + -250566469;
                  }
                  continue;
            }

            while (true) {
               switch (var5) {
                  case -165934724:
                     var5 = Math.max(
                           (-59035926) / (4) - 1871399274, -939430244
                        )
                        - -618134185;
                     continue label94;
                  case -165934723:
                     fI.w(
                        (boolean)(0),
                        (boolean)(0),
                        Long.parseUnsignedLong("8sr2p6m00elmr", 32) ^ -8184068336522930471L,
                        Long.parseUnsignedLong("8bjqrbvt1v5n", 32) ^ -301313306093747384L,
                        Long.parseUnsignedLong("bbmeufjqlj4qk", 32) ^ -5342994854624783596L
                     );
                     return null;
                  case -165934722:
                     var1.add(var4);
                     var5 = (Math.max(2089829998, -1941961121) ^ -1765251616)
                        - -993770769
                        - 796383007;
                     break;
                  case -165934721:
                  default:
                     var1.add(var4);
                     var5 = 835643932;
                     var5 = nz.cw(var5, 136880733);
                     break;
                  case -165934720:
                     var5 = 776667310;
                     var5 = nz.cz(var5, -426882877);
                     continue label94;
               }
            }
         }
      }
   }

   public int[] n(Module var1) {
      int var5 = Math.max(-608805882 ^ -1397451525, -206050979) ^ -1169889100;
      switch (var5) {
         case -851042232:
            return new int[0];
         case -851042231:
         default:
            this.L();
            Iterator var2 = this.R.iterator();
            var5 = -206683575;
            var5 = nz.dw(var5, 1098747639);

            label60:
            while (true) {
               switch (var5) {
                  case 846209672:
                     nl var3 = (nl)var2.next();
                     if (var3.a() != var1) {
                        var5 = -1056438499 + (1956525079)
                           ^ 82603544
                           ^ -606786392;
                     } else {
                        var5 = -438600709;
                        var5 = nz.dy(var5, 1038921172);
                     }

                     while (true) {
                        switch (var5) {
                           case -358647421:
                              int var4 = this.ah() + var3.c() - this.X;
                              if (var4 >= this.ah()) {
                                 var5 = (2102879345 * (1586523) ^ -291454721)
                                       * (-1071603821)
                                       / 13
                                    ^ -1311875352;
                              } else {
                                 var5 = -900956686
                                    + (-1449660644)
                                    - (686778784);
                              }

                              while (true) {
                                 switch (var5) {
                                    case 1257571182:
                                       return null;
                                    case 1257571183:
                                       ap.e(1, 1);
                                       hU.e(Double.longBitsToDouble(Long.parseUnsignedLong("64f1esvl617vp", 32) ^ 6758828714380795897L));
                                       var5 = -1777397831;
                                       var5 = nz.dv(var5, 18617053);
                                       break;
                                    case 1257571184:
                                       int[] var10000 = new int[2];
                                       var10000[0] = var3.b() + var3.d() / (2);
                                       var10000[1] = var4 + 19;
                                       return var10000;
                                    case 1257571185:
                                    default:
                                       if (var4 + (39) > this.ai()) {
                                          var5 = -1825647376;
                                          var5 = nz.dB(var5, 1648823188);
                                       } else {
                                          var5 = -1491185884;
                                          var5 = nz.dA(var5, -501279653);
                                       }
                                 }
                              }
                           case -358647420:
                           default:
                              var5 = -206683575;
                              var5 = nz.dz(var5, -506473767);
                              continue label60;
                           case -358647419:
                              kk.i(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6ghg37t2m0prm", 32) ^ 2909891879516530550L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("54g05g2ead0qi", 32) ^ -1319548640877444270L),
                                 -1,
                                 1,
                                 100,
                                 0
                              );
                              pP.d(-1);
                              var5 = 2009773119;
                              var5 = nz.du(var5, 2080309273);
                        }
                     }
                  case 846209673:
                  default:
                     if (var2.hasNext()) {
                        var5 = Math.max(376520768 / (8), 546143198)
                              / 4
                           ^ 978549887;
                     } else {
                        var5 = -1675474282;
                        var5 = nz.dx(var5, -418662008);
                     }
                     break;
                  case 846209674:
                     return null;
                  case 846209675:
                     return new int[0];
               }
            }
      }
   }

   private static boolean o(Module var0, String var1) {
      int var2 = 796036098 + 233604641 - 603848402
         ^ -1553112188;

      int var10000;
      label30:
      while (true) {
         switch (var2) {
            case -1173589804:
               var10000 = 0;
               var2 = (1970379473) * (-12930075) / 3 / 14
                  ^ 1389067571;
               break label30;
            case -1173589803:
            default:
               if (!var0.name.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = 466327316;
                  var2 = nz.b(var2, 944453436);
               } else {
                  var2 = 1010484887;
                  var2 = nz.a(var2, -542518594);
               }
               break;
            case -1173589802:
               iw.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4cnot5q1jk4c3", 32) ^ -8772135563580272253L),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1065353216),
                  8
               );
            case -1173589799:
               var10000 = 1;
               var2 = 1970379473 * (-12930075) / (3) / (14)
                  ^ 1389067571;
               break label30;
            case -1173589801:
               if (!var0.title.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = 470234473 / (3) * (1636256553) - 1417668192;
               } else {
                  var2 = Math.max(
                        ((1010484887) / 16 - -340009983) / (9),
                        2056960996
                     )
                     - -1064416501;
               }
               break;
            case -1173589800:
               if (var0.description.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = 1010484887;
                  var2 = nz.d(var2, -341944396);
               } else {
                  var2 = -1774109514;
                  var2 = nz.c(var2, 1582836614);
               }
         }
      }

      switch (var2) {
         case -1397736466:
            return (boolean)gQ.g();
         case -1397736465:
         default:
            return (boolean)var10000;
      }
   }

   private List<ak> p() {
      int var4 = -528352679;
      var4 = nz.fo(var4, -828599682);
      switch (var4) {
         case -1527869697:
            rK.a();
            return null;
         case -1527869696:
         default:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.H.getCategories().iterator();
            var4 = (1203511081 - -868559305 ^ -1931390385)
               - (2120242133);

            while (true) {
               switch (var4) {
                  case 2030028520:
                  default:
                     if (var2.hasNext()) {
                        var4 = -1006260632;
                        var4 = nz.fn(var4, -2055349128);
                     } else {
                        var4 = -256284450;
                        var4 = nz.fm(var4, -942367734);
                     }
                     break;
                  case 2030028521:
                     return var1;
                  case 2030028522:
                     Category var3 = (Category)var2.next();
                     var1.add(new ak(var3, var3.name));
                     var4 = (
                           1203511081 - -868559305 ^ -1931390385
                        )
                        - 2120242133;
                     break;
                  case 2030028523:
                     return null;
               }
            }
      }
   }

   private void q(ak var1) {
      int var2 = -1478281499;
      var2 = nz.gk(var2, 159364142);

      while (true) {
         switch (var2) {
            case 1525027308:
               mK.c(Double.longBitsToDouble(Long.parseUnsignedLong("58ef4ntnbmpef", 32) ^ 6069133483706115535L));
            case 1525027312:
               this.U = var1;
               this.V = null;
               this.X = 0;
               this.W = cu.a;
               this.l("");
               return;
            case 1525027309:
               if (r(var1, this.U)) {
                  var2 = Math.max(-1585894224, 365084552)
                     ^ 840202428
                     ^ 2100352731;
               } else {
                  var2 = 423224029;
                  var2 = nz.gj(var2, 1024203418);
               }
               break;
            case 1525027310:
            default:
               if (var1 != null) {
                  var2 = (-476917850 * (-525462147) * -1422537347 ^ -1617851386)
                        / (5)
                     + (1432834807);
               } else {
                  var2 = -1585894224;
                  var2 = nz.gi(var2, -1521242691);
               }
               break;
            case 1525027311:
               return;
         }
      }
   }

   private static boolean r(ak var0, ak var1) {
      int var2 = -254144346;
      var2 = nz.v(var2, -226041239);

      int var10000;
      label45:
      while (true) {
         switch (var2) {
            case 688396437:
               var10000 = 0;
               var2 = Math.max(1463814396 * (-688678923) - -516049547, 688428569)
                     / (11)
                  ^ 1042338737;
               break label45;
            case 688396438:
               if (var0.b().equals(var1.b())) {
                  var2 = (693818659 + (1515630650)) * (-2004356751) ^ -755272809;
               } else {
                  var2 = (548562434 * (260454529) ^ -748261579)
                        * 121876915
                     + 1870611232;
               }
               break;
            case 688396439:
            default:
               if (var0 != null) {
                  var2 = 1181239536;
                  var2 = nz.p(var2, 1835369959);
               } else {
                  var2 = ((-2007038534) - (-1262859108)) * 873802921
                     + (2006582603)
                     - -1651029635;
               }
               break;
            case 688396440:
               if (var0.a() == var1.a()) {
                  var2 = 1501651706 / (3) * (-1466681323) ^ 490630238;
               } else {
                  var2 = -1319407063;
                  var2 = nz.t(var2, 1065533477);
               }
               break;
            case 688396441:
               ob.p(
                  7,
                  -1,
                  2,
                  0,
                  0
               );
               iC.v(-1, 255, 1, 0);
            case 688396445:
               if (var1 == null) {
                  var2 = -2007038534;
                  var2 = nz.q(var2, 1957292765);
               } else {
                  var2 = ((-1818621219) + 2005534064) * 1952017911 + 2139526477;
               }
               break;
            case 688396442:
               var10000 = 1;
               var2 = 1463814396;
               var2 = nz.u(var2, 2132262950);
               break label45;
            case 688396443:
               var10000 = 1;
               var2 = -325559540;
               var2 = nz.s(var2, -1694017590);
               break label45;
            case 688396444:
               if (var0 == var1) {
                  var2 = -102039183;
                  var2 = nz.r(var2, -1352702095);
               } else {
                  var2 = Math.max(-1595966358, -946023305) ^ -292238103;
               }
               break;
            case 688396446:
               var10000 = 0;
               var2 = (-325559540) + 1188807116 ^ 250493237;
               break label45;
         }
      }

      switch (var2) {
         case 1033512429:
         default:
            return (boolean)var10000;
         case 1033512430:
            return (boolean)var10000;
         case 1033512431:
            throw null;
      }
   }

   private ak s() {
      int var5 = -1959757655;
      var5 = nz.eb(var5, -2092943305);

      while (true) {
         switch (var5) {
            case -1269063508:
            default:
               List var1 = this.p();
               var1.add(F);
               var1.add(G);
               String var2 = this.J.state.page;
               if (var2 != null) {
                  var5 = 1017682856;
                  var5 = nz.dU(var5, 715662805);
               } else {
                  var5 = 710070121;
                  var5 = nz.dT(var5, -1031848575);
               }

               label60:
               while (true) {
                  ak var10000;
                  switch (var5) {
                     case -980225956:
                     default:
                        Iterator var3 = var1.iterator();
                        var5 = -562257137 - 1661720097 - -100263985;

                        label56:
                        while (true) {
                           ak var4;
                           switch (var5) {
                              case -2123713250:
                                 var4 = (ak)var3.next();
                                 if (var4.b().equals(var2)) {
                                    var5 = 300909816;
                                    var5 = nz.dX(var5, -27167196);
                                 } else {
                                    var5 = Math.max(
                                             Math.max(Math.max(986138758, -497944349), 204772259),
                                             2076169340
                                          )
                                          * (-750054953)
                                       ^ -565424429;
                                 }
                                 break;
                              case -2123713249:
                              default:
                                 if (!var3.hasNext()) {
                                    var5 = 710070121;
                                    var5 = nz.dV(var5, 1865644676);
                                    continue label60;
                                 }

                                 var5 = -1939639189;
                                 var5 = nz.dW(var5, -715306274);
                                 continue;
                              case -2123713248:
                                 throw null;
                           }

                           while (true) {
                              switch (var5) {
                                 case -1043857673:
                                    var5 = -562257137;
                                    var5 = nz.dY(var5, 1233800419);
                                    continue label56;
                                 case -1043857672:
                                    nX.b();
                                    var5 = Math.max((1946987469) - 311932850, 427594204)
                                       - (787682298);
                                    break;
                                 case -1043857671:
                                 default:
                                    return var4;
                              }
                           }
                        }
                     case -980225955:
                        rg.a();
                        ct.s(-1, 12, 2);
                        return null;
                     case -980225954:
                        var10000 = null;
                        var5 = -662758463;
                        var5 = nz.ea(var5, 77211392);
                        break;
                     case -980225953:
                        var10000 = (ak)var1.get(0);
                        var5 = (-662758463 ^ 2125978855 ^ 206586296)
                           - -1999075096;
                        break;
                     case -980225952:
                        if (var1.isEmpty()) {
                           var5 = (
                                 929280324 - (89969776)
                                    ^ 1067708764
                                    ^ 808946993
                              )
                              + (-2013245531);
                        } else {
                           var5 = -373967849;
                           var5 = nz.dZ(var5, 283053235);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var5) {
                        case 566230454:
                        default:
                           return var10000;
                        case 566230455:
                           CrystalAuraPlusPlusContract.cancelDtapMelee();
                           var5 = -855623470;
                           var5 = nz.dS(var5, 1623695315);
                     }
                  }
               }
            case -1269063507:
               FreeLookBridge.overridesCamera();
               var5 = -1419862506;
               var5 = nz.dR(var5, -861980312);
         }
      }
   }

   private String t(ak var1) {
      int var6 = Math.max(502251422, -1453038848) ^ -697585438;

      while (true) {
         switch (var6) {
            case -880537734:
               int var2 = 0;
               int var3 = 0;
               Iterator var4 = this.H.getGroup(var1.a()).iterator();
               var6 = 1313856341 ^ 5493750 ^ -503059837;

               label40:
               while (true) {
                  switch (var6) {
                     case -1407196642:
                        return var2 + "/" + var3;
                     case -1407196641:
                        Module var5 = (Module)var4.next();
                        var3++;
                        if (var5.isActive()) {
                           var6 = 426685133;
                           var6 = nz.fA(var6, 1670920314);
                        } else {
                           var6 = -784415662;
                           var6 = nz.fz(var6, -1483711025);
                        }
                        break;
                     case -1407196640:
                     default:
                        if (var4.hasNext()) {
                           var6 = -2069931683;
                           var6 = nz.fy(var6, -140246717);
                        } else {
                           var6 = (-233330376 / 4 - -68181190)
                                 / 6
                              + -1408838074;
                        }
                        continue;
                     case -1407196639:
                        throw null;
                  }

                  while (true) {
                     switch (var6) {
                        case 1741111838:
                        default:
                           var2++;
                           var6 = -784415662;
                           var6 = nz.fB(var6, 1005413247);
                           break;
                        case 1741111839:
                           ey.x(-3170, 6);
                           jE.i(2, -8);
                           return "false";
                        case 1741111840:
                           var6 = 1313856341 ^ 5493750 ^ -503059837;
                           continue label40;
                     }
                  }
               }
            case -880537733:
               return "";
            case -880537732:
            default:
               if (var1.a() == null) {
                  var6 = 1303050231;
                  var6 = nz.fx(var6, -1091106804);
               } else {
                  var6 = 772202474;
                  var6 = nz.fw(var6, -1723066833);
               }
               break;
            case -880537731:
               throw null;
         }
      }
   }

   private static String u(ak var0) {
      int var1 = 1464096253;
      var1 = nz.fS(var1, 875559920);

      while (true) {
         switch (var1) {
            case 1195965926:
               py.G(1, 1000);
            case 1195965931:
            default:
               if (var0 == F) {
                  var1 = (-527691798) + (1369792528) ^ 1970901520;
               } else {
                  var1 = -129461883;
                  var1 = nz.fR(var1, -1904161543);
               }
               break;
            case 1195965927:
               return var0.b();
            case 1195965928:
               return "Giao di\u1ec7n";
            case 1195965929:
               if (var0 == G) {
                  var1 = 1628529514 / 7 / (7)
                     + -1615811493
                     + (-1516425171);
               } else {
                  var1 = -1412655919 * (244218143) + -851562600;
               }
               break;
            case 1195965930:
               return "Y\u00eau th\u00edch";
         }
      }
   }

   private int v(int var1) {
      return GuiDraw.fade(var1, this.aa);
   }

   private void w(DrawContext var1, String var2, int var3, int var4, int var5) {
      this.x(var1, var2, var3, var4, var5, (boolean)(0));
   }

   private void x(DrawContext var1, String var2, int var3, int var4, int var5, boolean var6) {
      label39: {
         int var8 = -1603165986
            + -975993779
            - -1478901747
            + (-636938883)
            - (-683171543)
            + -1256688046;
         int var7;
         switch (var8) {
            case 1984253892:
            default:
               var7 = this.v(var5);
               if (var2 != null) {
                  var8 = (Math.max(1493720445, 1884407825) ^ -983517242)
                     + (227905952)
                     - 209412047;
               } else {
                  var8 = Math.max(701509217, -880406651) ^ -1617190971;
               }
               break;
            case 1984253893:
               break label39;
         }

         label38:
         while (true) {
            switch (var8) {
               case -1236553308:
                  return;
               case -1236553307:
                  if (var7 >>> (24) < (8)) {
                     var8 = Math.max(701509217, -880406651) ^ -1617190971;
                  } else {
                     var8 = ((703429963) * (-1558915749) ^ 1319546196)
                        + 1898664874;
                  }
                  break;
               case -1236553306:
                  break label38;
               case -1236553305:
                  UiFont.draw(var1, var2, var3, var4, var7, (boolean)((int)-1215736879L ^ true), var6);
                  return;
               case -1236553304:
               default:
                  if (!var2.isEmpty()) {
                     var8 = -1161977949;
                     var8 = nz.fv(var8, -1385111310);
                  } else {
                     var8 = 701509217;
                     var8 = nz.fu(var8, 783613182);
                  }
            }
         }
      }

      rO.f(
         0,
         Float.intBitsToFloat(-1090519040),
         Float.intBitsToFloat(1065353216),
         Double.longBitsToDouble(Long.parseUnsignedLong("dbp6h1oa5ld0c", 32) ^ -1579407710898965492L),
         Double.longBitsToDouble(Long.parseUnsignedLong("kk59bb4ijp8k", 32) ^ 743280145903248660L),
         (boolean)((int)1505782861L ^ true),
         Float.intBitsToFloat(1094713344),
         -2,
         Float.intBitsToFloat(1096810496),
         Float.intBitsToFloat(-1082130432),
         Double.longBitsToDouble(Long.parseUnsignedLong("67ekhbq61dkpv", 32) ^ 2574529972258919231L),
         Double.longBitsToDouble(Long.parseUnsignedLong("dherup69lmdm9", 32) ^ 7443182213385631433L),
         (boolean)(0),
         Float.intBitsToFloat(1077936128),
         10
      );
      rj.h(
         Float.intBitsToFloat(0),
         Double.longBitsToDouble(Long.parseUnsignedLong("7k5hdsu7dm4oc", 32) ^ 4193464675592770316L),
         Double.longBitsToDouble(Long.parseUnsignedLong("8s7ors7gej2l2", 32) ^ 5629248716191402658L),
         (boolean)(1),
         -1,
         2,
         (boolean)((int)-1312588139L ^ true),
         Float.intBitsToFloat(1056964608),
         Float.intBitsToFloat(1065353216),
         (boolean)(1),
         0,
         1000,
         (boolean)((int)-1825494132L ^ true),
         Float.intBitsToFloat(1073741824)
      );
   }

   private void y(DrawContext var1, String var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = 1720298203;
      var8 = nz.aU(var8, -1690336107);

      while (true) {
         switch (var8) {
            case -275521795:
            default:
               int var10005 = this.v(var6);
               if (var7 == 0) {
                  var8 = (-628665412 + -888401316)
                        / (9)
                     ^ 1885658538;
               } else {
                  var8 = (
                           Math.max(-1517946138, 1489310084) / (6)
                              - -1727323673
                        )
                        * (-766618003)
                     - (354513766);
               }

               int var10006;
               switch (var8) {
                  case -2053688499:
                  default:
                     var10006 = 0;
                     var8 = (-1896773019) - (-2060294794) - -798626291;
                     break;
                  case -2053688498:
                     var10006 = this.v(var7);
                     var8 = -1896773019;
                     var8 = nz.aT(var8, 716285328);
                     break;
                  case -2053688497:
                     throw null;
               }

               switch (var8) {
                  case 962148065:
                     throw null;
                  case 962148066:
                  default:
                     SketchDraw.icon(var1, var2, var3, var4, var5, var10005, var10006, Float.intBitsToFloat(1066192077));
                     return;
               }
            case -275521794:
               tk.a(-1);
               var8 = (22060749) / 10 - 2032704465;
         }
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w -628961550
      // 003: l2i
      // 004: ldc_w -1531051872
      // 007: ixor
      // 008: istore 13
      // 00a: iload 13
      // 00c: ldc_w -353297286
      // 00f: i2l
      // 010: ldc_w 673450272
      // 013: i2l
      // 014: lxor
      // 015: l2i
      // 016: invokestatic com/nnpg/aliceclient/access/b/nz.fh (II)I
      // 019: istore 13
      // 01b: goto 363
      // 01e: nop
      // 01f: ldc2_w -150935523
      // 022: l2i
      // 023: ldc_w -150935523
      // 026: ixor
      // 027: ldc_w 294463732
      // 02a: i2l
      // 02b: ldc_w 294463732
      // 02e: i2l
      // 02f: lxor
      // 030: l2i
      // 031: ldc2_w 1329044528
      // 034: l2i
      // 035: ldc_w 1329044528
      // 038: ixor
      // 039: ldc_w 1211606401
      // 03c: i2l
      // 03d: ldc_w 1211606400
      // 040: i2l
      // 041: lxor
      // 042: l2i
      // 043: ldc2_w 354790244
      // 046: l2i
      // 047: ldc_w 354790245
      // 04a: ixor
      // 04b: ldc_w 2114579682
      // 04e: i2l
      // 04f: ldc_w 2114579682
      // 052: i2l
      // 053: lxor
      // 054: l2i
      // 055: invokestatic com/nnpg/aliceclient/access/b/nV.g (ZZZZZZ)I
      // 058: pop
      // 059: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 05c: bipush 90
      // 05e: aaload
      // 05f: bipush 32
      // 061: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 064: ldc2_w -1420432880165424286
      // 067: lxor
      // 068: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 06b: ldc2_w 2.0
      // 06e: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 071: bipush 88
      // 073: aaload
      // 074: bipush 32
      // 076: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 079: ldc2_w 1394633765787778807
      // 07c: lxor
      // 07d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 080: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 083: bipush 85
      // 085: aaload
      // 086: bipush 32
      // 088: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08b: ldc2_w 7246716138633109123
      // 08e: lxor
      // 08f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 092: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 095: bipush 93
      // 097: aaload
      // 098: bipush 32
      // 09a: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 09d: ldc2_w -5689726895244783244
      // 0a0: lxor
      // 0a1: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0a4: invokestatic com/nnpg/aliceclient/access/b/fg.g (DDDDD)D
      // 0a7: pop2
      // 0a8: aload 0
      // 0a9: aload 0
      // 0aa: getfield com/nnpg/aliceclient/access/b/bO.N Lcom/nnpg/aliceclient/access/b/nZ;
      // 0ad: ldc2_w 161893033
      // 0b0: l2i
      // 0b1: ldc_w 908479145
      // 0b4: ixor
      // 0b5: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0b8: invokevirtual com/nnpg/aliceclient/access/b/nZ.a (F)F
      // 0bb: putfield com/nnpg/aliceclient/access/b/bO.aa F
      // 0be: aload 0
      // 0bf: getfield com/nnpg/aliceclient/access/b/bO.I Lcom/nnpg/aliceclient/gui/theme/GuiTheme;
      // 0c2: invokestatic com/nnpg/aliceclient/gui/GuiDraw.useStyle (Lcom/nnpg/aliceclient/gui/theme/GuiTheme;)Z
      // 0c5: istore 5
      // 0c7: goto 579
      // 0ca: aload 1
      // 0cb: ldc2_w 175353855
      // 0ce: l2i
      // 0cf: ldc_w 175353855
      // 0d2: ixor
      // 0d3: ldc_w 1646663102
      // 0d6: i2l
      // 0d7: ldc_w 1646663102
      // 0da: i2l
      // 0db: lxor
      // 0dc: l2i
      // 0dd: aload 0
      // 0de: getfield com/nnpg/aliceclient/access/b/bO.width I
      // 0e1: aload 0
      // 0e2: getfield com/nnpg/aliceclient/access/b/bO.height I
      // 0e5: aload 0
      // 0e6: ldc2_w -672207298
      // 0e9: l2i
      // 0ea: ldc_w -404292058
      // 0ed: ixor
      // 0ee: invokevirtual com/nnpg/aliceclient/access/b/bO.v (I)I
      // 0f1: invokevirtual net/minecraft/client/gui/DrawContext.fill (IIIII)V
      // 0f4: aload 0
      // 0f5: getfield com/nnpg/aliceclient/access/b/bO.ad I
      // 0f8: ifle 597
      // 0fb: goto 5b3
      // 0fe: nop
      // 0ff: ldc2_w -1292634748
      // 102: l2i
      // 103: ldc_w -1292634747
      // 106: ixor
      // 107: ldc2_w 2019889129
      // 10a: l2i
      // 10b: ldc_w 2019889129
      // 10e: ixor
      // 10f: ldc2_w -1463092871
      // 112: l2i
      // 113: ldc_w -1463092591
      // 116: ixor
      // 117: bipush 100
      // 119: ldc2_w 977647593
      // 11c: l2i
      // 11d: ldc_w 977646593
      // 120: ixor
      // 121: ldc2_w -42511716
      // 124: l2i
      // 125: ldc_w -42511716
      // 128: ixor
      // 129: ldc2_w 383452093
      // 12c: l2i
      // 12d: ldc_w -383452093
      // 130: ixor
      // 131: ldc2_w 951134885
      // 134: l2i
      // 135: ldc_w 951134884
      // 138: ixor
      // 139: ldc2_w -1618967792
      // 13c: l2i
      // 13d: ldc_w -1618967782
      // 140: ixor
      // 141: invokestatic com/nnpg/aliceclient/access/b/mJ.i (IIIIIIIII)Z
      // 144: pop
      // 145: aload 0
      // 146: getfield com/nnpg/aliceclient/access/b/bO.ae I
      // 149: ifgt 5d1
      // 14c: goto 5ef
      // 14f: iload 5
      // 151: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 154: return
      // 155: aload 0
      // 156: getfield com/nnpg/aliceclient/access/b/bO.aa F
      // 159: ldc_w 1700399601
      // 15c: i2l
      // 15d: ldc_w 1512354211
      // 160: i2l
      // 161: lxor
      // 162: l2i
      // 163: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 166: fcmpg
      // 167: ifge 61d
      // 16a: goto 63d
      // 16d: ldc_w 101308253
      // 170: i2l
      // 171: ldc_w 101308252
      // 174: i2l
      // 175: lxor
      // 176: l2i
      // 177: goto 674
      // 17a: ldc_w -814456658
      // 17d: i2l
      // 17e: ldc_w -814456658
      // 181: i2l
      // 182: lxor
      // 183: l2i
      // 184: goto 693
      // 187: istore 6
      // 189: aload 1
      // 18a: invokevirtual net/minecraft/client/gui/DrawContext.getMatrices ()Lorg/joml/Matrix3x2fStack;
      // 18d: astore 7
      // 18f: iload 6
      // 191: ifeq 6b3
      // 194: goto 6e5
      // 197: ldc2_w -1452617582
      // 19a: l2i
      // 19b: ldc_w -1777172098
      // 19e: ixor
      // 19f: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1a2: ldc2_w 1019828868
      // 1a5: l2i
      // 1a6: ldc_w 3971083
      // 1a9: ixor
      // 1aa: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1ad: aload 0
      // 1ae: getfield com/nnpg/aliceclient/access/b/bO.aa F
      // 1b1: fmul
      // 1b2: fadd
      // 1b3: fstore 8
      // 1b5: aload 0
      // 1b6: getfield com/nnpg/aliceclient/access/b/bO.ab I
      // 1b9: i2f
      // 1ba: aload 0
      // 1bb: getfield com/nnpg/aliceclient/access/b/bO.ad I
      // 1be: i2f
      // 1bf: ldc_w -1188654853
      // 1c2: i2l
      // 1c3: ldc_w -114913029
      // 1c6: i2l
      // 1c7: lxor
      // 1c8: l2i
      // 1c9: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1cc: fdiv
      // 1cd: fadd
      // 1ce: fstore 9
      // 1d0: aload 0
      // 1d1: getfield com/nnpg/aliceclient/access/b/bO.ac I
      // 1d4: i2f
      // 1d5: aload 0
      // 1d6: getfield com/nnpg/aliceclient/access/b/bO.ae I
      // 1d9: i2f
      // 1da: ldc_w -1791361694
      // 1dd: i2l
      // 1de: ldc_w -717619870
      // 1e1: i2l
      // 1e2: lxor
      // 1e3: l2i
      // 1e4: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1e7: fdiv
      // 1e8: fadd
      // 1e9: fstore 10
      // 1eb: aload 7
      // 1ed: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1f0: pop
      // 1f1: aload 7
      // 1f3: fload 9
      // 1f5: fload 10
      // 1f7: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 1fa: pop
      // 1fb: aload 7
      // 1fd: fload 8
      // 1ff: fload 8
      // 201: invokevirtual org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
      // 204: pop
      // 205: aload 7
      // 207: fload 9
      // 209: fneg
      // 20a: fload 10
      // 20c: fneg
      // 20d: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 210: pop
      // 211: goto 71e
      // 214: nop
      // 215: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 218: bipush 87
      // 21a: aaload
      // 21b: bipush 32
      // 21d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 220: ldc2_w 3941919774243418303
      // 223: lxor
      // 224: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 227: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 22a: bipush 92
      // 22c: aaload
      // 22d: bipush 32
      // 22f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 232: ldc2_w 5350865632885438728
      // 235: lxor
      // 236: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 239: ldc2_w 1664078525
      // 23c: l2i
      // 23d: ldc_w 1664078527
      // 240: ixor
      // 241: ldc2_w 1844297999
      // 244: l2i
      // 245: ldc_w 1844297984
      // 248: ixor
      // 249: ldc_w -1453748271
      // 24c: i2l
      // 24d: ldc_w -1453748272
      // 250: i2l
      // 251: lxor
      // 252: l2i
      // 253: ldc2_w 549105876
      // 256: l2i
      // 257: ldc_w 549105885
      // 25a: ixor
      // 25b: ldc2_w 838188284
      // 25e: l2i
      // 25f: ldc_w 838188281
      // 262: ixor
      // 263: ldc_w 1373673496
      // 266: i2l
      // 267: ldc_w -1373673497
      // 26a: i2l
      // 26b: lxor
      // 26c: l2i
      // 26d: ldc2_w 1756191077
      // 270: l2i
      // 271: ldc_w 1756191002
      // 274: ixor
      // 275: invokestatic com/nnpg/aliceclient/access/b/U.m (DDIIIIIII)I
      // 278: pop
      // 279: invokestatic com/nnpg/aliceclient/utils/Rotations$Target.values ()[Lcom/nnpg/aliceclient/utils/Rotations$Target;
      // 27c: pop
      // 27d: aload 0
      // 27e: aload 1
      // 27f: iload 2
      // 280: iload 3
      // 281: invokevirtual com/nnpg/aliceclient/access/b/bO.z (Lnet/minecraft/client/gui/DrawContext;II)Ljava/lang/String;
      // 284: astore 8
      // 286: goto 73a
      // 289: iload 6
      // 28b: ifeq 75b
      // 28e: goto 77c
      // 291: aload 7
      // 293: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 296: pop
      // 297: goto 79a
      // 29a: astore 11
      // 29c: goto 7b1
      // 29f: iload 6
      // 2a1: ifeq 7df
      // 2a4: goto 7fb
      // 2a7: aload 7
      // 2a9: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 2ac: pop
      // 2ad: goto 827
      // 2b0: aload 11
      // 2b2: athrow
      // 2b3: aload 0
      // 2b4: aload 1
      // 2b5: invokevirtual com/nnpg/aliceclient/access/b/bO.K (Lnet/minecraft/client/gui/DrawContext;)V
      // 2b8: aload 0
      // 2b9: getfield com/nnpg/aliceclient/access/b/bO.aa F
      // 2bc: ldc2_w 1079095213
      // 2bf: l2i
      // 2c0: ldc_w 2136826720
      // 2c3: ixor
      // 2c4: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2c7: fcmpg
      // 2c8: ifge 865
      // 2cb: goto 885
      // 2ce: nop
      // 2cf: ldc2_w -759391269
      // 2d2: l2i
      // 2d3: ldc_w -759391270
      // 2d6: ixor
      // 2d7: ldc2_w 1830942741
      // 2da: l2i
      // 2db: ldc_w 1830942740
      // 2de: ixor
      // 2df: ldc_w -1949843662
      // 2e2: i2l
      // 2e3: ldc_w -1949843661
      // 2e6: i2l
      // 2e7: lxor
      // 2e8: l2i
      // 2e9: ldc_w 1517454793
      // 2ec: i2l
      // 2ed: ldc_w 1517454792
      // 2f0: i2l
      // 2f1: lxor
      // 2f2: l2i
      // 2f3: ldc2_w -408281637
      // 2f6: l2i
      // 2f7: ldc_w -408281638
      // 2fa: ixor
      // 2fb: ldc_w 348695533
      // 2fe: i2l
      // 2ff: ldc_w 348695533
      // 302: i2l
      // 303: lxor
      // 304: l2i
      // 305: invokestatic com/nnpg/aliceclient/access/b/nV.l (ZZZZZZ)Z
      // 308: pop
      // 309: invokestatic com/nnpg/aliceclient/access/b/dt.o ()V
      // 30c: iload 5
      // 30e: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 311: return
      // 312: aload 0
      // 313: iload 2
      // 314: i2d
      // 315: iload 3
      // 316: i2d
      // 317: invokevirtual com/nnpg/aliceclient/access/b/bO.B (DD)I
      // 31a: istore 9
      // 31c: iload 9
      // 31e: iflt 8a8
      // 321: goto 8cb
      // 324: aload 0
      // 325: aload 1
      // 326: iload 9
      // 328: invokevirtual com/nnpg/aliceclient/access/b/bO.C (Lnet/minecraft/client/gui/DrawContext;I)V
      // 32b: goto 8e4
      // 32e: aload 8
      // 330: ifnull 902
      // 333: goto 91b
      // 336: aload 1
      // 337: aload 8
      // 339: iload 2
      // 33a: iload 3
      // 33b: aload 0
      // 33c: getfield com/nnpg/aliceclient/access/b/bO.width I
      // 33f: aload 0
      // 340: getfield com/nnpg/aliceclient/access/b/bO.height I
      // 343: aload 0
      // 344: getfield com/nnpg/aliceclient/access/b/bO.I Lcom/nnpg/aliceclient/gui/theme/GuiTheme;
      // 347: invokestatic com/nnpg/aliceclient/gui/GuiDraw.tooltip (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;IIIILcom/nnpg/aliceclient/gui/theme/GuiTheme;)V
      // 34a: goto 935
      // 34d: iload 5
      // 34f: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 352: goto 953
      // 355: astore 12
      // 357: goto 973
      // 35a: iload 5
      // 35c: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 35f: aload 12
      // 361: athrow
      // 362: return
      // 363: iload 13
      // 365: tableswitch -701 -1616187864 -1616187863 -839 -701
      // 37c: iload 13
      // 37e: tableswitch -692 -782012005 -782011999 -692 -559 -529 -516 -553 -569 -640
      // 3a8: iload 13
      // 3aa: tableswitch -547 995350201 995350202 -547 234
      // 3c0: iload 13
      // 3c2: tableswitch -555 805697529 805697531 -430 -555 -325
      // 3dc: iload 13
      // 3de: tableswitch -341 1546897546 1546897551 -210 -341 -299 -204 -333 -272
      // 404: iload 13
      // 406: tableswitch -364 -1613992443 -1613992442 -364 152
      // 41c: iload 13
      // 41e: tableswitch -383 -1349593773 -1349593770 130 -366 -375 -383
      // 43c: iload 13
      // 43e: tableswitch -282 1717536824 1717536829 -241 -220 -282 -272 -264 106
      // 464: iload 13
      // 466: tableswitch -273 1309588977 1309588978 -273 101
      // 47c: iload 13
      // 47e: tableswitch -292 -1908534993 -1908534992 250 -292
      // 494: pop
      // 495: invokestatic com/nnpg/aliceclient/access/b/kR.a ()Z
      // 498: pop
      // 499: invokestatic com/nnpg/aliceclient/access/b/hu.d ()F
      // 49c: pop
      // 49d: return
      // 49e: pop
      // 49f: return
      // 4a0: nop
      // 4a1: invokestatic com/nnpg/aliceclient/access/b/rH.values ()[Lcom/nnpg/aliceclient/access/b/rH;
      // 4a4: pop
      // 4a5: goto 29f
      // 4a8: invokestatic com/nnpg/aliceclient/access/b/cR.a ()Z
      // 4ab: pop
      // 4ac: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 4af: bipush 91
      // 4b1: aaload
      // 4b2: bipush 32
      // 4b4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4b7: ldc2_w 4090055134726053129
      // 4ba: lxor
      // 4bb: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4be: ldc2_w -461198493
      // 4c1: l2i
      // 4c2: ldc_w -461198493
      // 4c5: ixor
      // 4c6: invokestatic com/nnpg/aliceclient/access/b/vS.g (DZ)Ljava/lang/Boolean;
      // 4c9: pop
      // 4ca: return
      // 4cb: nop
      // 4cc: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 4cf: bipush 89
      // 4d1: aaload
      // 4d2: bipush 32
      // 4d4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4d7: ldc2_w 8404883408387765141
      // 4da: lxor
      // 4db: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4de: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 4e1: bipush 86
      // 4e3: aaload
      // 4e4: bipush 32
      // 4e6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4e9: ldc2_w -2513514465035254123
      // 4ec: lxor
      // 4ed: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4f0: ldc2_w 222043230
      // 4f3: l2i
      // 4f4: ldc_w 222043222
      // 4f7: ixor
      // 4f8: ldc_w 951455660
      // 4fb: i2l
      // 4fc: ldc_w 951454788
      // 4ff: i2l
      // 500: lxor
      // 501: l2i
      // 502: invokestatic com/nnpg/aliceclient/access/b/ai.e (DDII)Ljava/lang/Boolean;
      // 505: pop
      // 506: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 509: bipush 84
      // 50b: aaload
      // 50c: bipush 32
      // 50e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 511: ldc2_w 3281312835040460385
      // 514: lxor
      // 515: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 518: ldc_w -713212437
      // 51b: i2l
      // 51c: ldc_w -713212437
      // 51f: i2l
      // 520: lxor
      // 521: l2i
      // 522: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 525: ldc2_w 1197950110
      // 528: l2i
      // 529: ldc_w 1197950110
      // 52c: ixor
      // 52d: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 530: ldc_w 1699081378
      // 533: i2l
      // 534: ldc_w 610659490
      // 537: i2l
      // 538: lxor
      // 539: l2i
      // 53a: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 53d: invokestatic com/nnpg/aliceclient/access/b/gt.s (DFFF)[D
      // 540: pop
      // 541: ldc2_w -952882487
      // 544: l2i
      // 545: ldc_w -422297936
      // 548: ixor
      // 549: ldc2_w -360165678
      // 54c: l2i
      // 54d: ldc_w -1770032032
      // 550: ixor
      // 551: iadd
      // 552: ldc_w -774268666
      // 555: i2l
      // 556: ldc_w 624708049
      // 559: i2l
      // 55a: lxor
      // 55b: l2i
      // 55c: isub
      // 55d: ldc_w 1702206656
      // 560: i2l
      // 561: ldc_w -1246241380
      // 564: i2l
      // 565: lxor
      // 566: l2i
      // 567: isub
      // 568: ldc_w 712081536
      // 56b: i2l
      // 56c: ldc_w -499177986
      // 56f: i2l
      // 570: lxor
      // 571: l2i
      // 572: iadd
      // 573: istore 13
      // 575: goto 464
      // 578: return
      // 579: ldc2_w 780010901
      // 57c: l2i
      // 57d: ldc_w 1365822339
      // 580: ixor
      // 581: istore 13
      // 583: iload 13
      // 585: ldc_w -2045825867
      // 588: i2l
      // 589: ldc_w 1893401352
      // 58c: i2l
      // 58d: lxor
      // 58e: l2i
      // 58f: invokestatic com/nnpg/aliceclient/access/b/nz.eQ (II)I
      // 592: istore 13
      // 594: goto 37c
      // 597: ldc2_w 1465608696
      // 59a: l2i
      // 59b: ldc_w 2069073570
      // 59e: ixor
      // 59f: istore 13
      // 5a1: iload 13
      // 5a3: ldc2_w 395819030
      // 5a6: l2i
      // 5a7: ldc_w 1134382200
      // 5aa: ixor
      // 5ab: invokestatic com/nnpg/aliceclient/access/b/nz.eR (II)I
      // 5ae: istore 13
      // 5b0: goto 37c
      // 5b3: ldc2_w 315882559
      // 5b6: l2i
      // 5b7: ldc_w 1706262475
      // 5ba: ixor
      // 5bb: istore 13
      // 5bd: iload 13
      // 5bf: ldc_w -423748614
      // 5c2: i2l
      // 5c3: ldc_w 1695837662
      // 5c6: i2l
      // 5c7: lxor
      // 5c8: l2i
      // 5c9: invokestatic com/nnpg/aliceclient/access/b/nz.eS (II)I
      // 5cc: istore 13
      // 5ce: goto 37c
      // 5d1: ldc_w 627534927
      // 5d4: i2l
      // 5d5: ldc_w 2081688315
      // 5d8: i2l
      // 5d9: lxor
      // 5da: l2i
      // 5db: istore 13
      // 5dd: iload 13
      // 5df: ldc2_w -1618761838
      // 5e2: l2i
      // 5e3: ldc_w -1109638780
      // 5e6: ixor
      // 5e7: invokestatic com/nnpg/aliceclient/access/b/nz.eT (II)I
      // 5ea: istore 13
      // 5ec: goto 37c
      // 5ef: ldc_w 813427406
      // 5f2: i2l
      // 5f3: ldc_w 477302164
      // 5f6: i2l
      // 5f7: lxor
      // 5f8: l2i
      // 5f9: ldc2_w 1337769370
      // 5fc: l2i
      // 5fd: ldc_w 688562614
      // 600: ixor
      // 601: isub
      // 602: ldc_w 346062021
      // 605: i2l
      // 606: ldc_w -1951875908
      // 609: i2l
      // 60a: lxor
      // 60b: l2i
      // 60c: ixor
      // 60d: ldc_w 2074919161
      // 610: i2l
      // 611: ldc_w -258622926
      // 614: i2l
      // 615: lxor
      // 616: l2i
      // 617: ixor
      // 618: istore 13
      // 61a: goto 37c
      // 61d: ldc_w 714388464
      // 620: i2l
      // 621: ldc_w -505047737
      // 624: i2l
      // 625: lxor
      // 626: l2i
      // 627: istore 13
      // 629: iload 13
      // 62b: ldc_w 1436640292
      // 62e: i2l
      // 62f: ldc_w 894679564
      // 632: i2l
      // 633: lxor
      // 634: l2i
      // 635: invokestatic com/nnpg/aliceclient/access/b/nz.eU (II)I
      // 638: istore 13
      // 63a: goto 37c
      // 63d: ldc_w 1637141949
      // 640: i2l
      // 641: ldc_w -2023090343
      // 644: i2l
      // 645: lxor
      // 646: l2i
      // 647: ldc_w 1872620599
      // 64a: i2l
      // 64b: ldc_w -1140901517
      // 64e: i2l
      // 64f: lxor
      // 650: l2i
      // 651: iadd
      // 652: ldc2_w -1347763860
      // 655: l2i
      // 656: ldc_w 1445584636
      // 659: ixor
      // 65a: ixor
      // 65b: ldc2_w 1431548336
      // 65e: l2i
      // 65f: ldc_w 1170787295
      // 662: ixor
      // 663: imul
      // 664: ldc_w -1838908644
      // 667: i2l
      // 668: ldc_w -1352078775
      // 66b: i2l
      // 66c: lxor
      // 66d: l2i
      // 66e: ixor
      // 66f: istore 13
      // 671: goto 37c
      // 674: ldc2_w 714600280
      // 677: l2i
      // 678: ldc_w -1202672404
      // 67b: ixor
      // 67c: ldc2_w 141965948
      // 67f: l2i
      // 680: ldc_w -1529096497
      // 683: ixor
      // 684: ixor
      // 685: ldc2_w -1158764411
      // 688: l2i
      // 689: ldc_w 1174900535
      // 68c: ixor
      // 68d: iadd
      // 68e: istore 13
      // 690: goto 3a8
      // 693: ldc_w -771886417
      // 696: i2l
      // 697: ldc_w 1127919899
      // 69a: i2l
      // 69b: lxor
      // 69c: l2i
      // 69d: istore 13
      // 69f: iload 13
      // 6a1: ldc_w 88670367
      // 6a4: i2l
      // 6a5: ldc_w 1691932520
      // 6a8: i2l
      // 6a9: lxor
      // 6aa: l2i
      // 6ab: invokestatic com/nnpg/aliceclient/access/b/nz.eV (II)I
      // 6ae: istore 13
      // 6b0: goto 3a8
      // 6b3: ldc_w -482670601
      // 6b6: i2l
      // 6b7: ldc_w 1288534658
      // 6ba: i2l
      // 6bb: lxor
      // 6bc: l2i
      // 6bd: ldc_w -1370115961
      // 6c0: i2l
      // 6c1: ldc_w -627253645
      // 6c4: i2l
      // 6c5: lxor
      // 6c6: l2i
      // 6c7: isub
      // 6c8: ldc_w -1378837125
      // 6cb: i2l
      // 6cc: ldc_w 456982342
      // 6cf: i2l
      // 6d0: lxor
      // 6d1: l2i
      // 6d2: isub
      // 6d3: ldc2_w 1310966374
      // 6d6: l2i
      // 6d7: ldc_w -698979739
      // 6da: ixor
      // 6db: iadd
      // 6dc: ldc_w 749970364
      // 6df: ixor
      // 6e0: istore 13
      // 6e2: goto 3c0
      // 6e5: ldc_w -1776532989
      // 6e8: i2l
      // 6e9: ldc_w -912126855
      // 6ec: i2l
      // 6ed: lxor
      // 6ee: l2i
      // 6ef: ldc_w 702185401
      // 6f2: i2l
      // 6f3: ldc_w -2102957836
      // 6f6: i2l
      // 6f7: lxor
      // 6f8: l2i
      // 6f9: imul
      // 6fa: ldc_w 646675529
      // 6fd: i2l
      // 6fe: ldc_w 289982705
      // 701: i2l
      // 702: lxor
      // 703: l2i
      // 704: iadd
      // 705: ldc2_w 1681084430
      // 708: l2i
      // 709: ldc_w 1499412375
      // 70c: ixor
      // 70d: imul
      // 70e: ldc_w -1180786766
      // 711: i2l
      // 712: ldc_w 67652114
      // 715: i2l
      // 716: lxor
      // 717: l2i
      // 718: iadd
      // 719: istore 13
      // 71b: goto 3c0
      // 71e: ldc2_w 789706565
      // 721: l2i
      // 722: ldc_w -2132309456
      // 725: ixor
      // 726: istore 13
      // 728: iload 13
      // 72a: ldc2_w -1621794666
      // 72d: l2i
      // 72e: ldc_w -224708354
      // 731: ixor
      // 732: invokestatic com/nnpg/aliceclient/access/b/nz.eW (II)I
      // 735: istore 13
      // 737: goto 3c0
      // 73a: ldc2_w -1737276180
      // 73d: l2i
      // 73e: ldc_w -1154846651
      // 741: ixor
      // 742: ldc2_w 1522740751
      // 745: l2i
      // 746: ldc_w 795858456
      // 749: ixor
      // 74a: ixor
      // 74b: ldc_w -1404024171
      // 74e: i2l
      // 74f: ldc_w 1452428966
      // 752: i2l
      // 753: lxor
      // 754: l2i
      // 755: isub
      // 756: istore 13
      // 758: goto 3dc
      // 75b: ldc2_w -1178446702
      // 75e: l2i
      // 75f: ldc_w -2102004789
      // 762: ixor
      // 763: ldc2_w 1401723105
      // 766: l2i
      // 767: ldc_w -523252160
      // 76a: ixor
      // 76b: imul
      // 76c: ldc_w 2057744996
      // 76f: i2l
      // 770: ldc_w -959049225
      // 773: i2l
      // 774: lxor
      // 775: l2i
      // 776: iadd
      // 777: istore 13
      // 779: goto 3dc
      // 77c: ldc_w 946233431
      // 77f: ldc_w 1482256400
      // 782: i2l
      // 783: ldc_w 1382272093
      // 786: i2l
      // 787: lxor
      // 788: l2i
      // 789: imul
      // 78a: ldc_w -133630150
      // 78d: i2l
      // 78e: ldc_w -83500377
      // 791: i2l
      // 792: lxor
      // 793: l2i
      // 794: isub
      // 795: istore 13
      // 797: goto 3dc
      // 79a: ldc_w 997697369
      // 79d: istore 13
      // 79f: iload 13
      // 7a1: ldc2_w -442068241
      // 7a4: l2i
      // 7a5: ldc_w 756727973
      // 7a8: ixor
      // 7a9: invokestatic com/nnpg/aliceclient/access/b/nz.eX (II)I
      // 7ac: istore 13
      // 7ae: goto 3dc
      // 7b1: ldc2_w -371310894
      // 7b4: l2i
      // 7b5: ldc_w 726164444
      // 7b8: ixor
      // 7b9: ldc2_w -1728811299
      // 7bc: l2i
      // 7bd: ldc_w 1263914748
      // 7c0: ixor
      // 7c1: isub
      // 7c2: ldc_w 232108506
      // 7c5: i2l
      // 7c6: ldc_w 251918037
      // 7c9: i2l
      // 7ca: lxor
      // 7cb: l2i
      // 7cc: ixor
      // 7cd: ldc_w -1250644854
      // 7d0: iadd
      // 7d1: ldc2_w 198774715
      // 7d4: l2i
      // 7d5: ldc_w -103686995
      // 7d8: ixor
      // 7d9: isub
      // 7da: istore 13
      // 7dc: goto 41c
      // 7df: ldc2_w -2038195715
      // 7e2: l2i
      // 7e3: ldc_w -1017413284
      // 7e6: ixor
      // 7e7: istore 13
      // 7e9: iload 13
      // 7eb: ldc2_w 27715591
      // 7ee: l2i
      // 7ef: ldc_w 1956651309
      // 7f2: ixor
      // 7f3: invokestatic com/nnpg/aliceclient/access/b/nz.eY (II)I
      // 7f6: istore 13
      // 7f8: goto 41c
      // 7fb: ldc2_w -1474468329
      // 7fe: l2i
      // 7ff: ldc_w 997302856
      // 802: ixor
      // 803: ldc_w 104021545
      // 806: i2l
      // 807: ldc_w -208690525
      // 80a: i2l
      // 80b: lxor
      // 80c: l2i
      // 80d: isub
      // 80e: ldc2_w -108660481
      // 811: l2i
      // 812: ldc_w 88727587
      // 815: ixor
      // 816: invokestatic java/lang/Math.max (II)I
      // 819: ldc2_w 745722021
      // 81c: l2i
      // 81d: ldc_w 2133859628
      // 820: ixor
      // 821: ixor
      // 822: istore 13
      // 824: goto 41c
      // 827: ldc_w -1763173725
      // 82a: i2l
      // 82b: ldc_w -751828478
      // 82e: i2l
      // 82f: lxor
      // 830: l2i
      // 831: ldc2_w -698966503
      // 834: l2i
      // 835: ldc_w -698966519
      // 838: ixor
      // 839: idiv
      // 83a: ldc2_w 2099620845
      // 83d: l2i
      // 83e: ldc_w 926604139
      // 841: ixor
      // 842: iadd
      // 843: ldc_w 306754186
      // 846: i2l
      // 847: ldc_w 1255741122
      // 84a: i2l
      // 84b: lxor
      // 84c: l2i
      // 84d: ixor
      // 84e: ldc2_w -314350073
      // 851: l2i
      // 852: ldc_w -977241172
      // 855: ixor
      // 856: iadd
      // 857: ldc2_w -678197619
      // 85a: l2i
      // 85b: ldc_w -1483872292
      // 85e: ixor
      // 85f: iadd
      // 860: istore 13
      // 862: goto 41c
      // 865: ldc_w -219968804
      // 868: i2l
      // 869: ldc_w -826218675
      // 86c: i2l
      // 86d: lxor
      // 86e: l2i
      // 86f: istore 13
      // 871: iload 13
      // 873: ldc_w 160698266
      // 876: i2l
      // 877: ldc_w 208274202
      // 87a: i2l
      // 87b: lxor
      // 87c: l2i
      // 87d: invokestatic com/nnpg/aliceclient/access/b/nz.eZ (II)I
      // 880: istore 13
      // 882: goto 3dc
      // 885: ldc2_w 691151227
      // 888: l2i
      // 889: ldc_w 2020451035
      // 88c: ixor
      // 88d: ldc_w -2038553862
      // 890: i2l
      // 891: ldc_w -190776965
      // 894: i2l
      // 895: lxor
      // 896: l2i
      // 897: iadd
      // 898: ldc_w -2084355072
      // 89b: i2l
      // 89c: ldc_w -339094889
      // 89f: i2l
      // 8a0: lxor
      // 8a1: l2i
      // 8a2: isub
      // 8a3: istore 13
      // 8a5: goto 3dc
      // 8a8: ldc2_w 542541092
      // 8ab: l2i
      // 8ac: ldc_w 522870981
      // 8af: ixor
      // 8b0: ldc_w 1921420687
      // 8b3: i2l
      // 8b4: ldc_w -1972660576
      // 8b7: i2l
      // 8b8: lxor
      // 8b9: l2i
      // 8ba: isub
      // 8bb: ldc_w 1295189233
      // 8be: i2l
      // 8bf: ldc_w 1843611256
      // 8c2: i2l
      // 8c3: lxor
      // 8c4: l2i
      // 8c5: ixor
      // 8c6: istore 13
      // 8c8: goto 43c
      // 8cb: ldc_w -1836720551
      // 8ce: i2l
      // 8cf: ldc_w -248652721
      // 8d2: i2l
      // 8d3: lxor
      // 8d4: l2i
      // 8d5: istore 13
      // 8d7: iload 13
      // 8d9: ldc_w -1815996000
      // 8dc: invokestatic com/nnpg/aliceclient/access/b/nz.fa (II)I
      // 8df: istore 13
      // 8e1: goto 43c
      // 8e4: ldc2_w -1248562232
      // 8e7: l2i
      // 8e8: ldc_w -1559337792
      // 8eb: ixor
      // 8ec: istore 13
      // 8ee: iload 13
      // 8f0: ldc_w -479805855
      // 8f3: i2l
      // 8f4: ldc_w -851895652
      // 8f7: i2l
      // 8f8: lxor
      // 8f9: l2i
      // 8fa: invokestatic com/nnpg/aliceclient/access/b/nz.fb (II)I
      // 8fd: istore 13
      // 8ff: goto 43c
      // 902: ldc_w 379197192
      // 905: istore 13
      // 907: iload 13
      // 909: ldc_w 868422049
      // 90c: i2l
      // 90d: ldc_w -228549295
      // 910: i2l
      // 911: lxor
      // 912: l2i
      // 913: invokestatic com/nnpg/aliceclient/access/b/nz.fc (II)I
      // 916: istore 13
      // 918: goto 43c
      // 91b: ldc_w 1415871960
      // 91e: ldc2_w 1266144107
      // 921: l2i
      // 922: ldc_w -819642909
      // 925: ixor
      // 926: ixor
      // 927: ldc2_w -1226866147
      // 92a: l2i
      // 92b: ldc_w 553088753
      // 92e: ixor
      // 92f: iadd
      // 930: istore 13
      // 932: goto 43c
      // 935: ldc2_w -2002588439
      // 938: l2i
      // 939: ldc_w -1640432671
      // 93c: ixor
      // 93d: istore 13
      // 93f: iload 13
      // 941: ldc_w -1062823305
      // 944: i2l
      // 945: ldc_w -202162276
      // 948: i2l
      // 949: lxor
      // 94a: l2i
      // 94b: invokestatic com/nnpg/aliceclient/access/b/nz.fd (II)I
      // 94e: istore 13
      // 950: goto 43c
      // 953: ldc_w 1262582835
      // 956: i2l
      // 957: ldc_w 1502481366
      // 95a: i2l
      // 95b: lxor
      // 95c: l2i
      // 95d: istore 13
      // 95f: iload 13
      // 961: ldc_w -1564443904
      // 964: i2l
      // 965: ldc_w -497557099
      // 968: i2l
      // 969: lxor
      // 96a: l2i
      // 96b: invokestatic com/nnpg/aliceclient/access/b/nz.fe (II)I
      // 96e: istore 13
      // 970: goto 43c
      // 973: ldc_w -1416777081
      // 976: i2l
      // 977: ldc_w -504745940
      // 97a: i2l
      // 97b: lxor
      // 97c: l2i
      // 97d: istore 13
      // 97f: iload 13
      // 981: ldc2_w -1077941845
      // 984: l2i
      // 985: ldc_w 1216754498
      // 988: ixor
      // 989: invokestatic com/nnpg/aliceclient/access/b/nz.ff (II)I
      // 98c: istore 13
      // 98e: goto 47c
      // 991: ldc_w -2130155559
      // 994: i2l
      // 995: ldc_w -888976439
      // 998: i2l
      // 999: lxor
      // 99a: l2i
      // 99b: istore 13
      // 99d: iload 13
      // 99f: ldc2_w 1527883350
      // 9a2: l2i
      // 9a3: ldc_w 556830059
      // 9a6: ixor
      // 9a7: invokestatic com/nnpg/aliceclient/access/b/nz.fg (II)I
      // 9aa: istore 13
      // 9ac: goto 404
      // 9af: ldc_w 1284881793
      // 9b2: i2l
      // 9b3: ldc_w -1623094403
      // 9b6: i2l
      // 9b7: lxor
      // 9b8: l2i
      // 9b9: ldc_w 267496823
      // 9bc: i2l
      // 9bd: ldc_w 2014329597
      // 9c0: i2l
      // 9c1: lxor
      // 9c2: l2i
      // 9c3: isub
      // 9c4: ldc_w -921753255
      // 9c7: i2l
      // 9c8: ldc_w 163794755
      // 9cb: i2l
      // 9cc: lxor
      // 9cd: l2i
      // 9ce: invokestatic java/lang/Math.max (II)I
      // 9d1: ldc2_w 516087295
      // 9d4: l2i
      // 9d5: ldc_w 516087279
      // 9d8: ixor
      // 9d9: idiv
      // 9da: ldc2_w 1203688096
      // 9dd: l2i
      // 9de: ldc_w 1203688110
      // 9e1: ixor
      // 9e2: idiv
      // 9e3: ldc_w -1479809301
      // 9e6: i2l
      // 9e7: ldc_w 361869756
      // 9ea: i2l
      // 9eb: lxor
      // 9ec: l2i
      // 9ed: isub
      // 9ee: istore 13
      // 9f0: goto 464
      // try (321 -> 328): 1134 null
      // try (335 -> 337): 1134 null
      // try (98 -> 124): 1149 null
      // try (160 -> 164): 1149 null
      // try (167 -> 268): 1149 null
      // try (321 -> 359): 1149 null
      // try (396 -> 426): 1149 null
      // try (429 -> 431): 1149 null
   }

   private String z(DrawContext var1, int var2, int var3) {
      HudDraw.roundedRect(
         var1,
         this.ab,
         this.ac + 10,
         this.ad,
         this.ae,
         this.I.radius() + (4),
         this.v(805306368)
      );
      mb.a(
         var1,
         this.ab,
         this.ac,
         this.ad,
         this.ae,
         this.I.radius() + 4,
         Float.intBitsToFloat(1061158912),
         this.aa
      );
      this.A(var1, var2, var3);
      this.D(var1, var2, var3);
      this.E(var1, var2, var3);
      return this.F(var1, var2, var3);
   }

   private void A(DrawContext var1, int var2, int var3) {
      int var20 = (7572639) / 3 + -820503666 ^ 671703163;

      while (true) {
         switch (var20) {
            case -415760456:
            default:
               int[] var4 = this.V();
               if (var4[3] <= 0) {
                  var20 = 1311086663;
                  var20 = nz.S(var20, -1345587485);
               } else {
                  var20 = -910340304;
                  var20 = nz.R(var20, -1023006088);
               }

               while (true) {
                  switch (var20) {
                     case 2030348518:
                        HudDraw.roundedRect(
                           var1,
                           var4[0],
                           var4[1] + 8,
                           var4[2],
                           var4[3],
                           var4[2] / (2),
                           this.v(637534208)
                        );
                        mb.a(
                           var1,
                           var4[0],
                           var4[1],
                           var4[2],
                           var4[3],
                           var4[2] / 2,
                           Float.intBitsToFloat(1061158912),
                           this.aa
                        );
                        int var5 = this.U();
                        int[] var6 = this.W();
                        HudDraw.roundedRect(
                           var1,
                           var6[0],
                           var6[1],
                           var5,
                           var5,
                           var5 / 2,
                           this.v(536870911)
                        );
                        this.x(
                           var1,
                           "A",
                           var6[0]
                              + (var5 - UiFont.width("A", (boolean)(1))) / (2),
                           var6[1] + (var5 - 7) / 2,
                           -1,
                           true
                        );
                        int var7 = var4[0] + var4[2] / (2);
                        var1.fill(
                           var7 - (8),
                           this.X(0),
                           var7 + 8,
                           this.X(0) + (1),
                           this.v(788529151)
                        );
                        var1.fill(
                           var7 - 8,
                           this.X(1),
                           var7 + 8,
                           this.X(1) + (1),
                           this.v(788529151)
                        );
                        List var8 = this.S();
                        int var9 = -1;
                        int var10 = 0;
                        var20 = (Math.max(1567215498 ^ 1849928269, 1542066626) + (2045366227))
                              * -1724675611
                           - 1529435231;

                        label180:
                        while (true) {
                           switch (var20) {
                              case 1288123107:
                                 if (this.T.isBlank()) {
                                    var20 = -290642648;
                                    var20 = nz.U(var20, 257665706);
                                 } else {
                                    var20 = Math.max((100769320) + 2042186838, 417561638)
                                       + (-854833045);
                                 }
                                 break;
                              case 1288123108:
                                 ai.q(
                                    14,
                                    (boolean)((int)1650297815L ^ true),
                                    0,
                                    -1,
                                    -1,
                                    16,
                                    -4
                                 );
                              case 1288123111:
                                 if (r((ak)var8.get(var10), this.U)) {
                                    var20 = -1968711803 / 7 - 343022084 + (-2006977480)
                                       ^ 804082774;
                                 } else {
                                    var20 = Math.max(100769320 + 2042186838, 417561638)
                                       + (-854833045);
                                 }
                                 break;
                              case 1288123109:
                                 var9 = var10;
                                 var20 = Math.max(100769320 + 2042186838, 417561638)
                                    + -854833045;
                                 break;
                              case 1288123110:
                                 int[] var21 = this.Y(var9);
                                 int var11 = Math.round(this.O.a(var21[1]));
                                 HudDraw.roundedRect(
                                    var1,
                                    var21[0] - 2,
                                    var11 - (1),
                                    var5 + 4,
                                    var5 + 4,
                                    (var5 + 4) / (2),
                                    this.v(781120976)
                                 );
                                 mb.f(
                                    var1,
                                    var21[0],
                                    var11,
                                    var5,
                                    var5,
                                    var5 / (2),
                                    this.v(-7408176),
                                    this.v(-7354113)
                                 );
                                 var20 = -1030599512;
                                 var20 = nz.W(var20, -279037362);
                                 break label180;
                              case 1288123112:
                                 if (var9 >= 0) {
                                    var20 = Math.max(-2124832117, -509163620) ^ -1386089094;
                                    break;
                                 }

                                 var20 = -1030599512
                                    - 1937023321
                                    + (-406553344)
                                    + -449011424
                                    + (-536234492);
                                 break label180;
                              case 1288123113:
                                 var10++;
                                 var20 = 1567215498;
                                 var20 = nz.V(var20, -732935206);
                                 break;
                              case 1288123114:
                              default:
                                 if (var10 < var8.size()) {
                                    var20 = -1167316921;
                                    var20 = nz.T(var20, -1613627478);
                                 } else {
                                    var20 = (
                                          (1983022201) - (1936630229) - (867143904)
                                             ^ -651974265
                                       )
                                       - -915356325;
                                 }
                           }
                        }

                        switch (var20) {
                           case -64454796:
                              vE.m(
                                 14,
                                 1,
                                 10,
                                 0,
                                 8478,
                                 100,
                                 16
                              );
                           case -64454797:
                           default:
                              float var22 = var5 * Float.intBitsToFloat(1056964608);
                              int var23 = 0;
                              var20 = -583518251;
                              var20 = nz.X(var20, 245698519);

                              label174:
                              while (true) {
                                 switch (var20) {
                                    case 233721343:
                                       return;
                                    case 233721344:
                                       dt.a();
                                    case 233721345:
                                       ak var12 = (ak)var8.get(var23);
                                       int[] var13 = this.Y(var23);
                                       if (var23 == var9) {
                                          var20 = -949114633 + 605502097;
                                       } else {
                                          var20 = Math.max(
                                                7037848
                                                   - (531718312)
                                                   - (1796810818)
                                                   + 858697825,
                                                198128598
                                             )
                                             ^ -531902384;
                                       }

                                       int var10000;
                                       switch (var20) {
                                          case -343612538:
                                             var10000 = 0;
                                             var20 = (
                                                   -991004616 / 7
                                                      ^ 445207246
                                                      ^ -2023693983
                                                )
                                                - 1353196655
                                                - 1914667002;
                                             break;
                                          case -343612537:
                                             return;
                                          case -343612536:
                                          default:
                                             var10000 = 1;
                                             var20 = -991004616;
                                             var20 = nz.aa(var20, 1532431682);
                                       }

                                       int var14;
                                       switch (var20) {
                                          case -1482762433:
                                             tz.e(
                                                31,
                                                -1,
                                                Long.parseUnsignedLong("cvkh3cgjhvk42", 32) ^ -3471673449689132920L
                                             );
                                             py.B(11, 2115);
                                          case -1482762434:
                                          default:
                                             var14 = var10000;
                                             if (var14 == 0) {
                                                var20 = 2120409910;
                                                var20 = nz.ab(var20, -54110324);
                                             } else {
                                                var20 = (-1453765463) / 10 * (802144461)
                                                   + 1362816917;
                                             }
                                       }

                                       label168:
                                       while (true) {
                                          switch (var20) {
                                             case -2004216999:
                                                var10000 = 1;
                                                var20 = -1600183282;
                                                var20 = nz.ae(var20, 329763137);
                                                break label168;
                                             case -2004216998:
                                             default:
                                                if (R(var2, var3, var13)) {
                                                   var20 = 2044013168;
                                                   var20 = nz.ad(var20, -1336103782);
                                                } else {
                                                   var20 = -1453765463;
                                                   var20 = nz.ac(var20, 2069811865);
                                                }
                                                break;
                                             case -2004216997:
                                                var10000 = 0;
                                                var20 = -1600183282;
                                                var20 = nz.af(var20, 1093452297);
                                                break label168;
                                             case -2004216996:
                                                return;
                                          }
                                       }

                                       nZ var64;
                                       switch (var20) {
                                          case -1968665191:
                                             return;
                                          case -1968665190:
                                          default:
                                             int var15 = var10000;
                                             var64 = this.P.computeIfAbsent(var12.b(), var0 -> new nZ(Float.intBitsToFloat(1096810496)));
                                             if (var15 != 0) {
                                                var20 = Math.max(
                                                      Math.max(-156272519, 1388736124), -1824417978
                                                   )
                                                   - 1146533701;
                                             } else {
                                                var20 = Math.max(
                                                      ((-1888483831) + (845900109)) / 5,
                                                      -325168743
                                                   )
                                                   + 450719168;
                                             }
                                       }

                                       float var10001;
                                       label157:
                                       while (true) {
                                          switch (var20) {
                                             case 242202422:
                                                he.b();
                                                lZ.k(
                                                   -4,
                                                   31,
                                                   8,
                                                   2,
                                                   14,
                                                   1,
                                                   12,
                                                   10,
                                                   -3
                                                );
                                                var20 = 784159056;
                                                var20 = nz.P(var20, -924426850);
                                                break;
                                             case 242202423:
                                             default:
                                                var10001 = Float.intBitsToFloat(1065353216);
                                                var20 = -683293280;
                                                var20 = nz.ag(var20, 1888506907);
                                                break label157;
                                             case 242202424:
                                                var10001 = Float.intBitsToFloat(0);
                                                var20 = 344858243 + (-743481275);
                                                break label157;
                                          }
                                       }

                                       float var16;
                                       switch (var20) {
                                          case -398623032:
                                          default:
                                             var16 = var64.a(var10001);
                                             if (var16 > Float.intBitsToFloat(1017370378)) {
                                                var20 = 1604379234;
                                                var20 = nz.ai(var20, 274534490);
                                             } else {
                                                var20 = -846750698;
                                                var20 = nz.ah(var20, 188461195);
                                             }
                                             break;
                                          case -398623031:
                                             throw null;
                                       }

                                       while (true) {
                                          switch (var20) {
                                             case -1432566370:
                                                if (var14 != 0) {
                                                   var20 = (-2062366383 - (1480396936))
                                                         * -93595875
                                                      ^ -1292535718;
                                                } else {
                                                   var20 = ((478345532) * 981939095 ^ -2132238729)
                                                      - -993615247;
                                                }
                                                continue;
                                             case -1432566369:
                                                var10000 = -14998992;
                                                var20 = 463123953 * (-284661035) + 1879681607;
                                                break;
                                             case -1432566368:
                                             default:
                                                HudDraw.roundedRect(
                                                   var1,
                                                   var13[0],
                                                   var13[1],
                                                   var5,
                                                   var5,
                                                   var5 / 2,
                                                   this.v(GuiDraw.fade(620756991, var16))
                                                );
                                                var20 = (-846750698) - (-1854722923) + 1854428701;
                                                continue;
                                             case -1432566367:
                                                throw null;
                                             case -1432566366:
                                                var10000 = GuiDraw.mix(-1276711691, -1, var16);
                                                var20 = 463123953 * (-284661035) + 1879681607;
                                          }

                                          int var17;
                                          switch (var20) {
                                             case 631297485:
                                                ln.w(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("44glmsb984ql5", 32) ^ 151916097757670053L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("hp4jo92hli83", 32) ^ -3968634709027927805L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("ansvpuqf06ht9", 32) ^ -1465083891147389015L)
                                                );
                                                NoSlowBridge.forceInteractSneak((boolean)((int)762623327L ^ true));
                                             case 631297484:
                                             default:
                                                var17 = var10000;
                                                if (var12 == F) {
                                                   var20 = -265856118;
                                                   var20 = nz.ak(var20, -316243402);
                                                } else {
                                                   var20 = -94872770;
                                                   var20 = nz.aj(var20, -1879821160);
                                                }
                                          }

                                          label147:
                                          while (true) {
                                             switch (var20) {
                                                case 1020584686:
                                                   var10000 = -8054;
                                                   var20 = -1056104918;
                                                   var20 = nz.am(var20, 96887187);
                                                   break label147;
                                                case 1020584687:
                                                   dO.a();
                                                   var20 = ((-1266219998) * (-1167148839) ^ -744451799)
                                                      - (-166908722);
                                                   break;
                                                case 1020584688:
                                                   var10000 = 0;
                                                   var20 = (
                                                            Math.max(
                                                                  -1056104918 * (335083173), -193859079
                                                               )
                                                               + (-80463750)
                                                         )
                                                         / 5
                                                      - (1553799138);
                                                   break label147;
                                                case 1020584689:
                                                default:
                                                   if (var14 != 0) {
                                                      var20 = (914793999)
                                                            / 6
                                                            * 50022515
                                                            / 8
                                                         - (1510041919)
                                                         - (1877220943);
                                                   } else {
                                                      var20 = -94872770;
                                                      var20 = nz.al(var20, 1789165190);
                                                   }
                                             }
                                          }

                                          while (true) {
                                             switch (var20) {
                                                case -1250694854:
                                                default:
                                                   int var18 = var10000;
                                                   float var19 = (var5 - var22) / Float.intBitsToFloat(1073741824);
                                                   this.y(
                                                      var1,
                                                      hS.c(var12.b()),
                                                      var13[0] + var19,
                                                      var13[1] + var19,
                                                      var22,
                                                      var17,
                                                      var18
                                                   );
                                                   var23++;
                                                   var20 = (
                                                         (-583518251)
                                                               + 1839376523
                                                               - (1268531008)
                                                               + 1065285861
                                                            ^ 406306084
                                                      )
                                                      + -412866847;
                                                   continue label174;
                                                case -1250694853:
                                                   rb.e(
                                                      2,
                                                      Float.intBitsToFloat(-1082130432),
                                                      -1
                                                   );
                                                   var20 = 2084161632;
                                                   var20 = nz.Q(var20, -1349880643);
                                             }
                                          }
                                       }
                                    case 233721346:
                                    default:
                                       if (var23 < var8.size()) {
                                          var20 = 590386662;
                                          var20 = nz.Z(var20, 826586802);
                                       } else {
                                          var20 = -435873128;
                                          var20 = nz.Y(var20, -1927514109);
                                       }
                                 }
                              }
                        }
                     case 2030348519:
                        cg.n(
                           2,
                           (boolean)(1),
                           Double.longBitsToDouble(Long.parseUnsignedLong("blfinp1cmde1s", 32) ^ -388901899809146820L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b24e7sognkt3n", 32) ^ 1072357977508967543L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("79mf8h5mjn73a", 32) ^ 3808330636859251818L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("84dki3dbukl04", 32) ^ -4767462509388344316L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8uomgncmsla7b", 32) ^ 3495585763138644203L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dn94ca7h1qab4", 32) ^ -1998318051331856028L)
                        );
                        fg.q(1);
                        var20 = 1071298519;
                        var20 = nz.O(var20, -1434160467);
                        break;
                     case 2030348520:
                     default:
                        return;
                  }
               }
            case -415760455:
               pG.S(1);
               var20 = Math.max(-381136244 - 312426713, -1766775187)
                  ^ -1846690437
                  ^ 152555516;
         }
      }
   }

   private int B(double var1, double var3) {
      int var7 = 528854575;
      var7 = nz.i(var7, 682088774);
      switch (var7) {
         case 803102581:
         default:
            int var5 = this.S().size();
            if (var5 > (1024)) {
               var7 = -2011217288;
               var7 = nz.e(var7, 1338445692);
            } else {
               var7 = (-1716480848) / 13 / 13 - 1054492933;
            }

            switch (var7) {
               case -1064649624:
                  return kx.h(var1, var3, this.ab, this.ac, this.ae, var5);
               case -1064649623:
                  ow.v(1, 2);
                  return -2;
               case -1064649622:
               default:
                  int var6 = 0;
                  var7 = 415425908;
                  var7 = nz.f(var7, 1417774295);

                  while (true) {
                     switch (var7) {
                        case 993129638:
                           return var6;
                        case 993129639:
                           uK.c(1);
                           as.J(
                              (boolean)((int)599488018L ^ true),
                              10,
                              (boolean)((int)-2072485074L ^ true),
                              Float.intBitsToFloat(-1090519040),
                              (boolean)((int)232285793L ^ true)
                           );
                           return tj.m(-1, 5);
                        case 993129640:
                           return -1;
                        case 993129641:
                           var6++;
                           var7 = 415425908;
                           var7 = nz.h(var7, -2122853393);
                           break;
                        case 993129642:
                           if (R(var1, var3, this.Y(var6))) {
                              var7 = -1735929277;
                              var7 = nz.g(var7, -471896530);
                           } else {
                              var7 = (
                                       (183202010 - (-899380392)) * 1899259159
                                          ^ 1665522892
                                    )
                                    / 3
                                 - (-420799283);
                           }
                           break;
                        case 993129643:
                        default:
                           if (var6 < var5) {
                              var7 = -204005681
                                    - -1703256659
                                    + 1240930651
                                 ^ -1738395945;
                           } else {
                              var7 = (953789869) * (-1624448297) / (15)
                                 + (931754796);
                           }
                     }
                  }
            }
         case 803102582:
            throw null;
      }
   }

   private void C(DrawContext var1, int var2) {
      String var4;
      String var5;
      int var6;
      int var10;
      int var11;
      int var20;
      var20 = -2030961295;
      var20 = nz.ft(var20, -1107307616);
      label48:
      switch (var20) {
         case 1979438849:
         default:
            ak var3 = this.S().get(var2);
            var4 = u(var3);
            var5 = this.t(var3);
            if (var5.isEmpty()) {
               var20 = (-295176801) * (1868733353) + -545745223;
            } else {
               var20 = ((-924467005) + (-1922116968)) / (3)
                  - -250095077;
            }

            int var10000;
            switch (var20) {
               case 732889518:
                  var10000 = 8;
                  var20 = -173058820;
                  var20 = nz.fq(var20, 89782607);
                  break;
               case 732889519:
                  uJ.k(
                     Double.longBitsToDouble(Long.parseUnsignedLong("65iid74ab48ff", 32) ^ -2505605335122566673L),
                     (boolean)(1),
                     Double.longBitsToDouble(Long.parseUnsignedLong("23va4cie16kb3", 32) ^ 2165462194741006691L),
                     Float.intBitsToFloat(1120403456),
                     (boolean)(1),
                     Double.longBitsToDouble(Long.parseUnsignedLong("5b3t76ki41593", 32) ^ -1549335900108843741L)
                  );
                  return;
               case 732889520:
               default:
                  var10000 = 0;
                  var20 = Math.max(-173058820, -441632213) ^ 1914073116;
            }

            switch (var20) {
               case -2017909537:
                  return;
               case -2017909536:
               default:
                  var6 = var10000;
                  int var7 = UiFont.width(var4, (boolean)(1)) + var6 + UiFont.width(var5) + 16;
                  int var8 = 18;
                  int[] var9 = this.Y(var2);
                  var10 = this.V()[0] + 40 + 6;
                  var11 = c(
                     var9[1] + (var9[3] - var8) / 2,
                     2,
                     this.height - var8 - (2)
                  );
                  var1.createNewRootLayer();
                  HudDraw.roundedRect(var1, var10, var11, var7, var8, 7, this.v(-351004124));
                  HudDraw.roundedBorder(
                     var1, var10, var11, var7, var8, 7, 1, this.v(788529151)
                  );
                  this.x(
                     var1,
                     var4,
                     var10 + 8,
                     var11 + (5),
                     -1,
                     (boolean)(1)
                  );
                  if (!var5.isEmpty()) {
                     var20 = Math.max(
                           Math.max(1890922482, -774562914) / (3),
                           -178677774
                        )
                        + (901610177);
                  } else {
                     var20 = Math.max((643798459) - 1814394438, -756497430)
                        - 2006552197;
                  }
                  break label48;
            }
         case 1979438850:
            throw null;
      }

      while (true) {
         switch (var20) {
            case 1531917669:
               return;
            case 1531917670:
               bX.E(Long.parseUnsignedLong("591fogca1dugd", 32) ^ 6090547312949918221L);
               GrimCombatCoordinator.emergencyMainhandBridgePending(Long.parseUnsignedLong("eksfisoltvf6u", 32) ^ -1553193326073627429L);
               var20 = 1924727363;
               var20 = nz.fp(var20, -323314443);
               break;
            case 1531917671:
            default:
               int var12 = var10 + (8) + UiFont.width(var4, (boolean)((int)988846471L ^ true)) + var6;
               int var13 = var5.indexOf(47);
               String var14 = var5.substring(0, var13);
               int var10004 = var11 + (5);
               if ("0".equals(var14)) {
                  var20 = 1597444735;
                  var20 = nz.fr(var20, 520453120);
               } else {
                  var20 = (Math.max(-1566782601, -925545505) ^ 1515692334)
                     + -71878371;
               }

               int var10005;
               switch (var20) {
                  case -1908792308:
                  default:
                     var10005 = -1192825611;
                     var20 = 2063590859;
                     var20 = nz.fs(var20, -1710685058);
                     break;
                  case -1908792307:
                     uL.q(
                        -6,
                        1,
                        1,
                        2,
                        100,
                        1,
                        -4
                     );
                     iO.p(
                        (boolean)(0),
                        Long.parseUnsignedLong("f2tvc2gks51d", 32) ^ 543738601772291105L,
                        Long.parseUnsignedLong("4qie4639b5tqf", 32) ^ -5569198128192747344L
                     );
                  case -1908792306:
                     var10005 = -7408176;
                     var20 = (2063590859) * (435778445)
                        + (159624974)
                        - 189054757;
               }

               switch (var20) {
                  case 115192247:
                     hQ.b();
                     return;
                  case 115192248:
                  default:
                     this.w(var1, var14, var12, var10004, var10005);
                     this.w(var1, var5.substring(var13), var12 + UiFont.width(var14), var11 + 5, -1192825611);
                     var20 = Math.max((643798459) - (1814394438), -756497430)
                        - (2006552197);
               }
         }
      }
   }

   private void D(DrawContext var1, int var2, int var3) {
      int var10 = Math.max(-223942730 * -1749600991, 960726370) / 9
         ^ -661557004
         ^ 1793208739;
      int[] var4;

      var10 = switch (var10) {
         default -> {
            var4 = this.ac();
            if (this.aa >= Float.intBitsToFloat(1057803469)) {
               yield Math.max(-1279219141, -928157220) + (-1819554294);
            } else {
               yield ((-244351719) - (1036778489)) / 16 ^ -1492973577;
            }
         }
         case -1271950150 -> throw null;
      };

      label184:
      while (true) {
         boolean var5;
         int var10001;
         int var10002;
         int var10003;
         int var10004;
         int var10005;
         switch (var10) {
            case 1547255780:
               throw null;
            case 1547255781:
               String[] var10000 = new String[2];
               var10000[0] = "star";
               var10000[1] = "layout";
               String[] var11 = var10000;
               int var12 = 0;
               var10 = 1688914735;
               var10 = nz.bc(var10, 802005539);

               label161:
               while (true) {
                  boolean var8;
                  int[] var13;
                  switch (var10) {
                     case 1533147022:
                     default:
                        if (var12 < 2) {
                           var10 = Math.max(
                                 (-583878197) * (-2006533759) + -1772210114,
                                 292801832
                              )
                              ^ 1242708664;
                        } else {
                           var10 = 110312573;
                           var10 = nz.bd(var10, -1404030384);
                        }
                        continue;
                     case 1533147023:
                        return;
                     case 1533147024:
                        var13 = this.ad(var12);
                        var8 = R(var2, var3, var13);
                        if (var12 == 0) {
                           var10 = -625814713 * -1466484517
                              - (782272220)
                              - (-1333359164);
                        } else {
                           var10 = 1630280911 + 226774676 + 507233721;
                        }
                        break;
                     case 1533147025:
                        vF.values();
                        var10 = (362320442) * 424771669 + -326091765 ^ -1644453955;
                        continue;
                  }

                  label158:
                  while (true) {
                     switch (var10) {
                        case -1930677988:
                           var48 = 0;
                           var10 = -520212439 * -1207041269 - (-1702590785);
                           break label158;
                        case -1930677987:
                        default:
                           if (this.U == F) {
                              var10 = 2087396954;
                              var10 = nz.bf(var10, -1707146209);
                           } else {
                              var10 = -709905091;
                              var10 = nz.be(var10, -1576901124);
                           }
                           break;
                        case -1930677986:
                           var48 = 1;
                           var10 = -520212439;
                           var10 = nz.bg(var10, -1165962472);
                           break label158;
                        case -1930677985:
                           jn.B(
                              1,
                              0,
                              4,
                              (boolean)(0),
                              2,
                              1000
                           );
                           ny.e(
                              Double.longBitsToDouble(Long.parseUnsignedLong("epkv581dg5828", 32) ^ -3232488042954317752L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("ekmiun46fdldh", 32) ^ -6171516190478379599L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("cd3coblbn8e8r", 32) ^ -473554859137418981L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("dgh3lnab87352", 32) ^ 7468223526336695458L)
                           );
                           var10 = 2034720582;
                           var10 = nz.aV(var10, 802494227);
                     }
                  }

                  int var9;
                  label132:
                  switch (var10) {
                     case 624297476:
                     default:
                        var9 = var48;
                        var10001 = var13[0];
                        var10002 = var13[1];
                        var10003 = var13[2];
                        var10004 = var13[3];
                        var10005 = 10;
                        if (var8) {
                           var10 = 1565275848;
                           var10 = nz.bh(var10, -261033007);
                        } else {
                           var10 = ((29425598) + -1900507097 - (-2087202864))
                                 / 3
                              ^ 2097790364;
                        }

                        float var58;
                        switch (var10) {
                           case 2034433433:
                              my.b(-7);
                           case 2034433434:
                           default:
                              var58 = Float.intBitsToFloat(1065353216);
                              var10 = -1986432374;
                              var10 = nz.bi(var10, -78922854);
                              break;
                           case 2034433435:
                              var58 = Float.intBitsToFloat(0);
                              var10 = Math.max(-1986432374, -1093998878) ^ -1207425873;
                        }

                        switch (var10) {
                           case 113427020:
                              sk.g(1);
                              Keybind.fromKey(10);
                              return;
                           case 113427021:
                           default:
                              mb.c(var1, var10001, var10002, var10003, var10004, var10005, var58, this.aa);
                              if (var9 != 0) {
                                 var10 = Math.max(
                                       Math.max(-62855147, 1954765035) - (496609255) + (1104741436),
                                       -1802327300
                                    )
                                    - 1692187757;
                              } else {
                                 var10 = -1393215993;
                                 var10 = nz.bj(var10, -711377736);
                              }
                              break label132;
                        }
                     case 624297477:
                        throw null;
                  }

                  while (true) {
                     switch (var10) {
                        case 870709458:
                           String var51 = var11[var12];
                           float var53 = var13[0] + Float.intBitsToFloat(1089470464);
                           float var55 = var13[1] + Float.intBitsToFloat(1089470464);
                           float var57 = Float.intBitsToFloat(1094713344);
                           if (var9 != 0) {
                              var10 = -1015925226;
                              var10 = nz.bm(var10, -1640676414);
                           } else {
                              var10 = -1395846939;
                              var10 = nz.bl(var10, -1732265569);
                           }

                           int var59;
                           label149:
                           while (true) {
                              switch (var10) {
                                 case -1884189390:
                                    var59 = -639177483;
                                    var10 = Math.max(
                                          (2012185499) + -521753255 + 811359902,
                                          -1959858287
                                       )
                                       + 1076195840;
                                    break label149;
                                 case -1884189389:
                                    BetterChatBridge.keepHistory();
                                    var10 = -1256482136;
                                    var10 = nz.aW(var10, 1153383376);
                                    break;
                                 case -1884189388:
                                 default:
                                    var59 = -14998992;
                                    var10 = Math.max(
                                          2012185499 + -521753255 + 811359902, -1959858287
                                       )
                                       + (1076195840);
                                    break label149;
                              }
                           }

                           while (true) {
                              int var10007;
                              switch (var10) {
                                 case -883662447:
                                 default:
                                    if (var9 != 0) {
                                       var10 = -872827076;
                                       var10 = nz.bn(var10, -320247550);
                                    } else {
                                       var10 = 1636271240 - 2136568244 ^ 695890752;
                                    }
                                    continue;
                                 case -883662446:
                                    mK.g(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("7bvvi0poagnhd", 32) ^ -5344099273331417555L),
                                       (boolean)(0),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("7hgv2pkfjtg5k", 32) ^ 4090362257202921652L)
                                    );
                                    py.c(0);
                                    var10 = Math.max(
                                          Math.max(Math.max(-1706828435, 2012017844), -1981962825),
                                          330191839
                                       )
                                       + -1097963725;
                                    continue;
                                 case -883662445:
                                    var10007 = -8054;
                                    var10 = 1982073770;
                                    var10 = nz.bo(var10, -1176361109);
                                    break;
                                 case -883662444:
                                    var10007 = 0;
                                    var10 = (1982073770) * (-188489423) / 8
                                       ^ 1607470980;
                              }

                              switch (var10) {
                                 case 1499765557:
                                 default:
                                    this.y(var1, var51, var53, var55, var57, var59, var10007);
                                    var12++;
                                    var10 = 1688914735;
                                    var10 = nz.bp(var10, -1968887131);
                                    continue label161;
                                 case 1499765558:
                                    tz.e(100, -1, 0L);
                                    mJ.f(
                                       2,
                                       -1,
                                       -1,
                                       -1,
                                       2,
                                       1,
                                       1000,
                                       10,
                                       2,
                                       10
                                    );
                                    return;
                              }
                           }
                        case 870709459:
                        default:
                           HudDraw.roundedRect(
                              var1,
                              var13[0] + (1),
                              var13[1] + (1),
                              var13[2] - 2,
                              var13[3] - (2),
                              9,
                              this.v(-335544321)
                           );
                           var10 = -1393215993;
                           var10 = nz.bk(var10, -1003396548);
                           break;
                        case 870709460:
                           nV.k(
                              (boolean)(0),
                              (boolean)(0),
                              (boolean)((int)156507683L ^ true),
                              true,
                              (boolean)(0)
                           );
                           qk.C(1);
                           return;
                     }
                  }
               }
            case 1547255782:
            default:
               if (var4[2] > 40) {
                  var10 = Math.max(-2108491076, -1374334931) + -1373376582;
               } else {
                  var10 = -244351719;
                  var10 = nz.aX(var10, 1674763882);
               }
               continue;
            case 1547255783:
               var5 = R(var2, var3, var4);
               var10001 = var4[0];
               var10002 = var4[1];
               var10003 = var4[2];
               var10004 = var4[3];
               var10005 = 10;
               if (this.M.isFocused()) {
                  var10 = Math.max(
                        -1356206737 + (1544887741) - -637883218, -521118161
                     )
                     ^ -666245020;
               } else {
                  var10 = (1655071040) / 8 * (1318207903)
                     - (-1111834326)
                     - (680033687);
               }
         }

         float var10006;
         label181:
         while (true) {
            switch (var10) {
               case -384977386:
                  dt.i(
                     Float.intBitsToFloat(-1082130432),
                     Float.intBitsToFloat(1073741824),
                     (boolean)((int)-440134818L ^ true)
                  );
               case -384977382:
               default:
                  var10006 = Float.intBitsToFloat(1065353216);
                  var10 = Math.max(Math.max(1695755953, -1909080250), -113469718)
                     + (-1549806495);
                  break label181;
               case -384977385:
                  if (var5) {
                     var10 = ((-1200502716) + 1254421782) * (-1817880209) - 1015328238;
                  } else {
                     var10 = ((-2117106338) / 6 - (-1219940268) ^ 1937185828)
                        + (-1472983295);
                  }
                  break;
               case -384977384:
                  var10006 = Float.intBitsToFloat(1056964608);
                  var10 = Math.max(Math.max(1695755953, -1909080250), -113469718) + -1549806495;
                  break label181;
               case -384977383:
                  var10006 = Float.intBitsToFloat(0);
                  var10 = 1695755953;
                  var10 = nz.aY(var10, -810855258);
                  break label181;
            }
         }

         switch (var10) {
            case 145949457:
               bX.s(-3, (boolean)((int)-309804572L ^ true));
               tm.t(-1, 1, 2);
               return;
            case 145949458:
            default:
               mb.c(var1, var10001, var10002, var10003, var10004, var10005, var10006, this.aa);
               if (this.M.isFocused()) {
                  var10 = -180773739;
                  var10 = nz.aZ(var10, -2076887116);
               } else {
                  var10 = (-1748677872) / 16 ^ -836190558;
               }
         }

         while (true) {
            switch (var10) {
               case 928311826:
                  throw null;
               case 928311827:
                  this.M
                     .setBounds(var4[0], var4[1], var4[2], var4[3]);
                  this.M.render(var1, var2, var3, this.I);
                  this.y(
                     var1,
                     "search",
                     var4[0] + (9),
                     var4[1] + (9),
                     Float.intBitsToFloat(1092616192),
                     -687865857,
                     0
                  );
                  if (this.M.isFocused()) {
                     var10 = ((-244351719) - 1036778489) / (16) ^ -1492973577;
                     continue label184;
                  }

                  var10 = ((1543885850) * (-298732623) ^ -1866007629) * 789251877
                        + -1089750049
                     ^ 172975992;
                  break;
               case 928311828:
                  if (!this.T.isEmpty()) {
                     var10 = (-244351719 - (1036778489)) / 16
                        ^ -1492973577;
                     continue label184;
                  }

                  var10 = 875657198 / 13 / (11) ^ 923370945;
                  break;
               case 928311829:
                  if (var4[2] <= UiFont.width("T\u00ecm module, setting\u2026") + GuiDraw.keycapWidth("Ctrl F") + 40) {
                     var10 = -244351719;
                     var10 = nz.ba(var10, 371052173);
                     continue label184;
                  }

                  var10 = (571543794) * (1939966197) + (203975198) ^ 585423790;
                  break;
               case 928311830:
                  int var6 = GuiDraw.keycapWidth("Ctrl F");
                  int var7 = var4[0] + var4[2] - (8) - var6;
                  HudDraw.roundedRect(
                     var1,
                     var7,
                     var4[1] + 7,
                     var6,
                     var4[3] - (14),
                     4,
                     this.v(352321535)
                  );
                  this.w(
                     var1,
                     "Ctrl F",
                     var7 + 3,
                     var4[1] + (var4[3] - (7)) / (2),
                     -1192825611
                  );
                  var10 = -244351719;
                  var10 = nz.bb(var10, -978068744);
                  continue label184;
               case 928311831:
               default:
                  HudDraw.roundedBorder(
                     var1,
                     var4[0],
                     var4[1],
                     var4[2],
                     var4[3],
                     10,
                     1,
                     this.v(-1718684208)
                  );
                  var10 = (-1748677872) / (16) ^ -836190558;
            }
         }
      }
   }

   private void E(DrawContext var1, int var2, int var3) {
      int var20 = Math.max(
            Math.max((1447944609 - 93824429) / 7, -398318835),
            1917955156
         )
         + (1553407795);

      String var10000;
      label238:
      while (true) {
         switch (var20) {
            case -823604352:
               var10000 = "Giao di\u1ec7n";
               var20 = Math.max(
                     Math.max(-1020073027 / 9, 284689467), -1033138407
                  )
                  - -1966987516;
               break label238;
            case -823604351:
               var10000 = "K\u1ebft qu\u1ea3 t\u00ecm";
               var20 = Math.max(
                     Math.max(-1020073027 / (9), 284689467),
                     -1033138407
                  )
                  - (-1966987516);
               break label238;
            case -823604350:
               var10000 = "Modules";
               var20 = -1020073027;
               var20 = nz.eq(var20, -1946145338);
               break label238;
            case -823604349:
               var10000 = this.U.b();
               var20 = Math.max(Math.max(-1020073027 / 9, 284689467), -1033138407)
                  - -1966987516;
               break label238;
            case -823604348:
               if (this.U == G) {
                  var20 = Math.max(
                        1512321059 * 1453454171 + -1536886309,
                        -2025284716
                     )
                     + -1108181964;
               } else {
                  var20 = -1010187390;
                  var20 = nz.er(var20, 1237741359);
               }
               break;
            case -823604347:
               InvUtils.quickSwap();
               var20 = -9085235;
               var20 = nz.el(var20, 1591527356);
               break;
            case -823604346:
               if (this.U == null) {
                  var20 = Math.max(209782332, -684497364) ^ -1033253442;
               } else {
                  var20 = 2128963277;
                  var20 = nz.ep(var20, 480464756);
               }
               break;
            case -823604345:
            default:
               if (!this.T.isBlank()) {
                  var20 = -352438934;
                  var20 = nz.eo(var20, -2007479845);
               } else {
                  var20 = (1385939759) * (-603049841) - 997874122 + -1607053809;
               }
         }
      }

      while (true) {
         switch (var20) {
            case -2043290314:
               iD.c(2, (boolean)((int)1480918473L ^ true), 0, 0);
               dO.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dnrs9bric31bj", 32) ^ -2013239467753503373L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("du5ahsvvs26hr", 32) ^ 6982076854177962555L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6e97f7r586sdb", 32) ^ -2822368013489835605L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8t678lbsu20ur", 32) ^ -3548299210356882469L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b6dqlnmtsinor", 32) ^ -931306424547844325L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("birlrr76ufaqa", 32) ^ -488715490409600182L)
               );
               var20 = -909754513;
               var20 = nz.em(var20, 1735486330);
               break;
            case -2043290313:
            default:
               String var4 = var10000;
               int var5 = this.aa();
               int var6 = this.ae();
               int[] var7 = this.af();
               if (this.U == G) {
                  var20 = (
                        Math.max(-1033695979, 1212500559) ^ 1118970199 ^ 183811430
                     )
                     - (-522499756)
                     + (-1190577642);
               } else {
                  var20 = -835086866 + 167260497;
               }

               while (true) {
                  int var65;
                  switch (var20) {
                     case -667826369:
                        var65 = var7[0] - (10);
                        var20 = -1336812060
                           - -713957756
                           + (-498408089)
                           + (1770628050);
                        break;
                     case -667826368:
                     default:
                        if (this.T.isBlank()) {
                           var20 = -2095844668;
                           var20 = nz.es(var20, 1678461441);
                        } else {
                           var20 = -835086866 + (167260497);
                        }
                        continue;
                     case -667826367:
                        var65 = this.ab();
                        var20 = -1336812060;
                        var20 = nz.et(var20, -1032963357);
                        break;
                     case -667826366:
                        rp.t(1);
                        return;
                  }

                  label223: {
                     Matrix3x2fStack var9;
                     String var10;
                     int var11;
                     switch (var20) {
                        case 649365657:
                        default:
                           int var8 = var65 - var5;
                           var9 = var1.getMatrices();
                           var9.pushMatrix();
                           var9.translate(var5, var6);
                           var9.scale(Float.intBitsToFloat(1069547520), Float.intBitsToFloat(1069547520));
                           var10 = GuiDraw.ellipsize(
                              var4,
                              Math.round(var8 * Float.intBitsToFloat(1060320051) / Float.intBitsToFloat(1069547520)),
                              true
                           );
                           var11 = this.v(-1);
                           if (var11 >>> (24) >= (8)) {
                              var20 = 1293213301;
                              var20 = nz.eu(var20, -188620266);
                           } else {
                              var20 = Math.max(
                                    Math.max(-411831125, 333620136) + -1395697091,
                                    -1842033035
                                 )
                                 + (19608295)
                                 - (426185602);
                           }
                           break;
                        case 649365658:
                           break label223;
                     }

                     label222:
                     while (true) {
                        label219:
                        while (true) {
                           switch (var20) {
                              case -1468654267:
                                 if (!this.T.isBlank()) {
                                    var20 = (
                                          Math.max(862538304 ^ 2016739189, -1928253874)
                                                / 16
                                             ^ 151854849
                                       )
                                       - (1698866956);
                                 } else {
                                    var20 = 2003903770;
                                    var20 = nz.ex(var20, 466019549);
                                 }
                                 break;
                              case -1468654266:
                                 List var12 = this.m();
                                 int var13 = 0;
                                 Iterator var14 = var12.iterator();
                                 var20 = 1583953997;
                                 var20 = nz.ey(var20, 829453142);

                                 label216:
                                 while (true) {
                                    switch (var20) {
                                       case -541783582:
                                          Module var22 = (Module)var14.next();
                                          if (var22.isActive()) {
                                             var20 = Math.max(-1521073041, 1751935508) - (-16659827);
                                          } else {
                                             var20 = -1271123694;
                                             var20 = nz.ez(var20, 1343664723);
                                          }
                                          break;
                                       case -541783581:
                                          String var21 = Integer.toString(var13);
                                          String var15 = " / " + var12.size() + " \u0111ang b\u1eadt";
                                          int var16 = var5
                                             + Math.round(
                                                UiFont.width(var10, (boolean)((int)2117588606L ^ true))
                                                   * Float.intBitsToFloat(1069547520)
                                             )
                                             + (8);
                                          if (var16 + UiFont.width(var21 + var15) < var7[0] - 6) {
                                             var20 = -510406190;
                                             var20 = nz.eB(var20, 865651549);
                                          } else {
                                             var20 = -646268739 / 16
                                                + (-1613314822)
                                                + (-2044920910);
                                          }

                                          label200:
                                          while (true) {
                                             int var67;
                                             int var68;
                                             label192:
                                             switch (var20) {
                                                case 596339767:
                                                default:
                                                   var67 = var6 + 4;
                                                   if (var13 == 0) {
                                                      var20 = Math.max(1912515407, 474408197)
                                                            + 50655255
                                                            - (1060647968)
                                                            - (258710840)
                                                         ^ 1110932407;
                                                   } else {
                                                      var20 = (
                                                               Math.max(
                                                                     (937279620) * (2066364605),
                                                                     -1500685883
                                                                  )
                                                                  ^ -1481249696
                                                            )
                                                            * 2012945603
                                                         - (-118418302);
                                                   }

                                                   switch (var20) {
                                                      case 1684582840:
                                                         fI.B(
                                                            (boolean)((int)1880638105L ^ true),
                                                            (boolean)(1),
                                                            (boolean)((int)-323690524L ^ true),
                                                            Long.parseUnsignedLong("1njrcf834c3c7", 32) ^ 2003939630550224262L,
                                                            31,
                                                            Long.parseUnsignedLong("cpkne1qafu2tn", 32) ^ -3687623398466319427L
                                                         );
                                                      case 1684582842:
                                                         var68 = -7408176;
                                                         var20 = -353817885;
                                                         var20 = nz.eC(var20, -282636506);
                                                         break label192;
                                                      case 1684582841:
                                                      default:
                                                         var68 = -1192825611;
                                                         var20 = (
                                                               -353817885
                                                                     / (4)
                                                                     / 3
                                                                     / (13)
                                                                  ^ 1662214718
                                                            )
                                                            + (2026741010);
                                                         break label192;
                                                   }
                                                case 596339769:
                                                   as.E(
                                                      -6,
                                                      (boolean)((int)-1965256361L ^ true),
                                                      (boolean)(1),
                                                      (boolean)((int)333579809L ^ true),
                                                      (boolean)(1),
                                                      1
                                                   );
                                                case 596339768:
                                                   HudDraw.roundedRect(
                                                      var1,
                                                      var7[0],
                                                      var7[1],
                                                      var7[2],
                                                      var7[3],
                                                      8,
                                                      this.v(771751936)
                                                   );
                                                   int var17 = 0;
                                                   var20 = Math.max(
                                                         (1976616360) / (3) ^ 1262265355,
                                                         1581515213
                                                      )
                                                      + (-207970838);

                                                   label189:
                                                   while (true) {
                                                      int[] var18;
                                                      int var19;
                                                      label176:
                                                      switch (var20) {
                                                         case 1611911453:
                                                         default:
                                                            if (var17 >= D.length) {
                                                               var20 = Math.max(
                                                                     Math.max(
                                                                        2003903770 * -1865512059,
                                                                        2051591010
                                                                     ),
                                                                     1553217580
                                                                  )
                                                                  - -774722022;
                                                               continue label219;
                                                            }

                                                            var20 = -1959057452 * 1503046961 ^ -899206518;
                                                            continue;
                                                         case 1611911454:
                                                            var18 = this.ag(var17);
                                                            if (this.W.ordinal() == var17) {
                                                               var20 = -1437704733;
                                                               var20 = nz.eE(var20, -953096928);
                                                            } else {
                                                               var20 = 1093066018 * (-1995758471) - 1713005251;
                                                            }

                                                            int var66;
                                                            switch (var20) {
                                                               case -1898780081:
                                                                  var66 = 0;
                                                                  var20 = -856015615;
                                                                  var20 = nz.eF(var20, -32771279);
                                                                  break;
                                                               case -1898780080:
                                                                  qk.B(15, -3);
                                                               case -1898780079:
                                                               default:
                                                                  var66 = 1;
                                                                  var20 = Math.max(
                                                                        Math.max(
                                                                              (-856015615) * 440642667,
                                                                              896520735
                                                                           )
                                                                           * (1210543499),
                                                                        -938165423
                                                                     )
                                                                     + 74063371;
                                                            }

                                                            switch (var20) {
                                                               case 1599170528:
                                                               default:
                                                                  var19 = var66;
                                                                  if (var19 != 0) {
                                                                     var20 = -215556160;
                                                                     var20 = nz.eG(var20, 159704826);
                                                                  } else {
                                                                     var20 = Math.max(
                                                                              -674685706 - (-327827131), -2056805300
                                                                           )
                                                                           / 11
                                                                        + -292575846
                                                                        + 148764748;
                                                                  }
                                                                  break label176;
                                                               case 1599170529:
                                                                  break label222;
                                                            }
                                                         case 1611911455:
                                                            throw null;
                                                      }

                                                      while (true) {
                                                         switch (var20) {
                                                            case -175343698:
                                                               HudDraw.roundedRect(
                                                                  var1,
                                                                  var18[0],
                                                                  var18[1],
                                                                  var18[2],
                                                                  var18[3],
                                                                  6,
                                                                  this.v(452984831)
                                                               );
                                                               var20 = -1862090241;
                                                               var20 = nz.eI(var20, 2127964799);
                                                               break;
                                                            case -175343697:
                                                            default:
                                                               HudDraw.roundedRect(
                                                                  var1,
                                                                  var18[0],
                                                                  var18[1],
                                                                  var18[2],
                                                                  var18[3],
                                                                  6,
                                                                  this.v(-419430401)
                                                               );
                                                               var20 = -1862090241 / 15 + -26812220
                                                                  ^ 1752045182
                                                                  ^ 1793247393;
                                                               break;
                                                            case -175343696:
                                                               String var10002 = D[var17];
                                                               int var10003 = var18[0] + (7);
                                                               var67 = var18[1]
                                                                  + (var18[3] - (8))
                                                                     / 2;
                                                               if (var19 != 0) {
                                                                  var20 = 1723547974
                                                                     - -716721386;
                                                               } else {
                                                                  var20 = -1872251507;
                                                                  var20 = nz.eJ(var20, -664162207);
                                                               }

                                                               while (true) {
                                                                  switch (var20) {
                                                                     case -1854697938:
                                                                        hI.g(10);
                                                                        iB.g(
                                                                           Double.longBitsToDouble(Long.parseUnsignedLong("92dlvm7j5afs5", 32) ^ -5848276295299547259L),
                                                                           Double.longBitsToDouble(Long.parseUnsignedLong("8jmb983gomq85", 32) ^ -3901971874756990715L),
                                                                           -1,
                                                                           Double.longBitsToDouble(Long.parseUnsignedLong("cuslgfnmb7q8g", 32) ^ -3498539905624839920L)
                                                                        );
                                                                        var20 = (
                                                                                 Math.max(154411082, -400729517)
                                                                                    ^ 1333128842
                                                                              )
                                                                              * (-1639975311)
                                                                           ^ 274232209;
                                                                        continue;
                                                                     case -1854697937:
                                                                        var68 = -922746881;
                                                                        var20 = 1054639331;
                                                                        var20 = nz.eL(var20, -1071418184);
                                                                        break;
                                                                     case -1854697936:
                                                                     default:
                                                                        var68 = -14998992;
                                                                        var20 = 1054639331;
                                                                        var20 = nz.eK(var20, 1193230126);
                                                                  }

                                                                  switch (var20) {
                                                                     case -615403185:
                                                                        fK.values();
                                                                        EventBus.pp$a4d8f9a5$isPowerOfTen(
                                                                           Long.parseUnsignedLong("dc45lo2qjkr29", 32) ^ -3021715510686749621L
                                                                        );
                                                                     case -615403184:
                                                                     default:
                                                                        this.w(var1, var10002, var10003, var67, var68);
                                                                        var17++;
                                                                        var20 = Math.max(
                                                                              1976616360 / (3)
                                                                                 ^ 1262265355,
                                                                              1581515213
                                                                           )
                                                                           + -207970838;
                                                                        continue label189;
                                                                  }
                                                               }
                                                            case -175343694:
                                                               oV.e(
                                                                  2,
                                                                  -1,
                                                                  1
                                                               );
                                                               dP.w(
                                                                  5,
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("916a2hr8dr2jd", 32) ^ -5802533463733204371L)
                                                               );
                                                            case -175343695:
                                                               if (R(var2, var3, var18)) {
                                                                  var20 = Math.max(
                                                                        1455682623 / 7,
                                                                        -1614038166
                                                                     )
                                                                     + (-370174912)
                                                                     - 13123446;
                                                               } else {
                                                                  var20 = -1862090241;
                                                                  var20 = nz.eH(var20, -80754780);
                                                               }
                                                         }
                                                      }
                                                   }
                                             }

                                             while (true) {
                                                switch (var20) {
                                                   case 362521457:
                                                   default:
                                                      this.x(var1, var21, var16, var67, var68, (boolean)((int)-56605923L ^ true));
                                                      this.w(
                                                         var1,
                                                         var15,
                                                         var16 + UiFont.width(var21, (boolean)((int)-1620395896L ^ true)),
                                                         var6 + 4,
                                                         -1192825611
                                                      );
                                                      var20 = 1350445592;
                                                      var20 = nz.eD(var20, -2140479827);
                                                      continue label200;
                                                   case 362521458:
                                                      kN.t(2, 8, 10, -7610);
                                                      var20 = -831100496;
                                                      var20 = nz.en(var20, -1923405152);
                                                }
                                             }
                                          }
                                       case -541783580:
                                          break label219;
                                       case -541783579:
                                       default:
                                          if (var14.hasNext()) {
                                             var20 = (-531283786) - (-2120590693) + (-2131090489);
                                          } else {
                                             var20 = (-2137234986 - 1324462342) * -161945559
                                                - 1818085229;
                                          }
                                          continue;
                                    }

                                    while (true) {
                                       switch (var20) {
                                          case 1768595335:
                                          default:
                                             var13++;
                                             var20 = -1271123694;
                                             var20 = nz.eA(var20, 73011698);
                                             break;
                                          case 1768595336:
                                             ln.v(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("d2vct595kbjr6", 32) ^ -3351349742716727450L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("2qoq68jkpr6uu", 32) ^ 3270535016192252894L)
                                             );
                                          case 1768595334:
                                             var20 = Math.max(
                                                   (1583953997) - (206743348), 1824840268
                                                )
                                                ^ -1284385879;
                                             continue label216;
                                       }
                                    }
                                 }
                              case -1468654265:
                                 break label219;
                              case -1468654264:
                                 return;
                              case -1468654263:
                              default:
                                 UiFont.drawMagnified(
                                    var1,
                                    var10,
                                    0,
                                    0,
                                    var11,
                                    (boolean)((int)-1606024570L ^ true),
                                    Float.intBitsToFloat(1069547520)
                                 );
                                 var20 = Math.max(
                                       Math.max(-411831125, 333620136) + -1395697091,
                                       -1842033035
                                    )
                                    + 19608295
                                    - (426185602);
                                 break;
                              case -1468654262:
                                 var9.popMatrix();
                                 if (this.U == G) {
                                    var20 = -845462333;
                                    var20 = nz.ew(var20, -1778297813);
                                 } else {
                                    var20 = 862538304;
                                    var20 = nz.ev(var20, -1458959155);
                                 }
                           }
                        }

                        GrimCombatCoordinator.install();
                        return;
                     }
                  }

                  hW.m(
                     0,
                     1,
                     64,
                     12983,
                     14
                  );
                  return;
               }
         }
      }
   }

   private String F(DrawContext param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: ldc2_w 717272861
      // 003: l2i
      // 004: ldc_w 840279453
      // 007: ixor
      // 008: istore 14
      // 00a: iload 14
      // 00c: ldc_w 294447608
      // 00f: i2l
      // 010: ldc_w 340836677
      // 013: i2l
      // 014: lxor
      // 015: l2i
      // 016: invokestatic com/nnpg/aliceclient/access/b/nz.H (II)I
      // 019: istore 14
      // 01b: goto 1bd
      // 01e: aload 0
      // 01f: getfield com/nnpg/aliceclient/access/b/bO.U Lcom/nnpg/aliceclient/access/b/ak;
      // 022: getstatic com/nnpg/aliceclient/access/b/bO.G Lcom/nnpg/aliceclient/access/b/ak;
      // 025: if_acmpne 420
      // 028: goto 459
      // 02b: aload 0
      // 02c: getfield com/nnpg/aliceclient/access/b/bO.T Ljava/lang/String;
      // 02f: invokevirtual java/lang/String.isBlank ()Z
      // 032: ifeq 477
      // 035: goto 4ac
      // 038: aload 0
      // 039: aload 1
      // 03a: iload 2
      // 03b: iload 3
      // 03c: invokevirtual com/nnpg/aliceclient/access/b/bO.H (Lnet/minecraft/client/gui/DrawContext;II)Ljava/lang/String;
      // 03f: areturn
      // 040: aload 0
      // 041: invokevirtual com/nnpg/aliceclient/access/b/bO.L ()V
      // 044: aload 0
      // 045: invokevirtual com/nnpg/aliceclient/access/b/bO.ah ()I
      // 048: istore 4
      // 04a: aload 0
      // 04b: invokevirtual com/nnpg/aliceclient/access/b/bO.ai ()I
      // 04e: istore 5
      // 050: aload 0
      // 051: getfield com/nnpg/aliceclient/access/b/bO.R Ljava/util/List;
      // 054: invokeinterface java/util/List.isEmpty ()Z 1
      // 059: ifeq 4cd
      // 05c: goto 4eb
      // 05f: aload 0
      // 060: aload 1
      // 061: invokevirtual com/nnpg/aliceclient/access/b/bO.J (Lnet/minecraft/client/gui/DrawContext;)V
      // 064: aconst_null
      // 065: areturn
      // 066: aconst_null
      // 067: astore 6
      // 069: aload 1
      // 06a: aload 0
      // 06b: invokevirtual com/nnpg/aliceclient/access/b/bO.aa ()I
      // 06e: bipush 2
      // 06f: isub
      // 070: iload 4
      // 072: ldc_w 621497160
      // 075: i2l
      // 076: ldc_w 621497162
      // 079: i2l
      // 07a: lxor
      // 07b: l2i
      // 07c: isub
      // 07d: aload 0
      // 07e: invokevirtual com/nnpg/aliceclient/access/b/bO.ab ()I
      // 081: ldc2_w -1032940430
      // 084: l2i
      // 085: ldc_w -1032940432
      // 088: ixor
      // 089: iadd
      // 08a: iload 5
      // 08c: ldc2_w -1022122399
      // 08f: l2i
      // 090: ldc_w -1022122397
      // 093: ixor
      // 094: iadd
      // 095: invokevirtual net/minecraft/client/gui/DrawContext.enableScissor (IIII)V
      // 098: goto 52b
      // 09b: aload 0
      // 09c: getfield com/nnpg/aliceclient/access/b/bO.aa F
      // 09f: fstore 7
      // 0a1: aload 0
      // 0a2: getfield com/nnpg/aliceclient/access/b/bO.R Ljava/util/List;
      // 0a5: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0aa: astore 8
      // 0ac: goto 549
      // 0af: aload 8
      // 0b1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b6: ifeq 569
      // 0b9: goto 587
      // 0bc: aload 8
      // 0be: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c3: checkcast com/nnpg/aliceclient/access/b/nl
      // 0c6: astore 9
      // 0c8: iload 4
      // 0ca: aload 9
      // 0cc: invokevirtual com/nnpg/aliceclient/access/b/nl.c ()I
      // 0cf: iadd
      // 0d0: aload 0
      // 0d1: getfield com/nnpg/aliceclient/access/b/bO.X I
      // 0d4: isub
      // 0d5: istore 10
      // 0d7: iload 10
      // 0d9: aload 9
      // 0db: invokevirtual com/nnpg/aliceclient/access/b/nl.e ()I
      // 0de: iadd
      // 0df: iload 4
      // 0e1: ldc_w 914236516
      // 0e4: i2l
      // 0e5: ldc_w 914236518
      // 0e8: i2l
      // 0e9: lxor
      // 0ea: l2i
      // 0eb: isub
      // 0ec: if_icmplt 5aa
      // 0ef: goto 5c6
      // 0f2: iload 10
      // 0f4: iload 5
      // 0f6: ldc_w 1176269554
      // 0f9: i2l
      // 0fa: ldc_w 1176269552
      // 0fd: i2l
      // 0fe: lxor
      // 0ff: l2i
      // 100: iadd
      // 101: if_icmple 604
      // 104: goto 63b
      // 107: goto 67d
      // 10a: aload 9
      // 10c: invokevirtual com/nnpg/aliceclient/access/b/nl.a ()Lcom/nnpg/aliceclient/core/module/Module;
      // 10f: aload 0
      // 110: getfield com/nnpg/aliceclient/access/b/bO.V Lcom/nnpg/aliceclient/core/module/Module;
      // 113: if_acmpeq 69b
      // 116: goto 6dd
      // 119: aload 0
      // 11a: iload 10
      // 11c: aload 9
      // 11e: invokevirtual com/nnpg/aliceclient/access/b/nl.e ()I
      // 121: iload 4
      // 123: iload 5
      // 125: fload 7
      // 127: invokestatic com/nnpg/aliceclient/access/b/kx.r (IIIIF)F
      // 12a: putfield com/nnpg/aliceclient/access/b/bO.aa F
      // 12d: goto 6fb
      // 130: aload 0
      // 131: aload 1
      // 132: aload 9
      // 134: iload 10
      // 136: iload 2
      // 137: iload 3
      // 138: iload 4
      // 13a: iload 5
      // 13c: invokevirtual com/nnpg/aliceclient/access/b/bO.G (Lnet/minecraft/client/gui/DrawContext;Lcom/nnpg/aliceclient/access/b/nl;IIIII)Ljava/lang/String;
      // 13f: astore 11
      // 141: aload 11
      // 143: ifnull 73d
      // 146: goto 76b
      // 149: aload 11
      // 14b: astore 6
      // 14d: goto 7a0
      // 150: aload 0
      // 151: fload 7
      // 153: putfield com/nnpg/aliceclient/access/b/bO.aa F
      // 156: goto 7bc
      // 159: astore 12
      // 15b: goto 800
      // 15e: nop
      // 15f: ldc_w -1579920546
      // 162: i2l
      // 163: ldc_w -1579920545
      // 166: i2l
      // 167: lxor
      // 168: l2i
      // 169: invokestatic com/nnpg/aliceclient/access/b/sk.p (I)I
      // 16c: pop
      // 16d: aload 0
      // 16e: fload 7
      // 170: putfield com/nnpg/aliceclient/access/b/bO.aa F
      // 173: aload 12
      // 175: athrow
      // 176: goto 827
      // 179: aload 1
      // 17a: invokevirtual net/minecraft/client/gui/DrawContext.disableScissor ()V
      // 17d: goto 86d
      // 180: astore 13
      // 182: goto 89b
      // 185: aload 1
      // 186: invokevirtual net/minecraft/client/gui/DrawContext.disableScissor ()V
      // 189: aload 13
      // 18b: athrow
      // 18c: aload 1
      // 18d: aload 0
      // 18e: invokevirtual com/nnpg/aliceclient/access/b/bO.ab ()I
      // 191: ldc2_w 423423974
      // 194: l2i
      // 195: ldc_w 423423973
      // 198: ixor
      // 199: iadd
      // 19a: iload 4
      // 19c: iload 5
      // 19e: iload 4
      // 1a0: isub
      // 1a1: aload 0
      // 1a2: getfield com/nnpg/aliceclient/access/b/bO.S I
      // 1a5: aload 0
      // 1a6: getfield com/nnpg/aliceclient/access/b/bO.X I
      // 1a9: aload 0
      // 1aa: ldc_w 1417965343
      // 1ad: i2l
      // 1ae: ldc_w 226201824
      // 1b1: i2l
      // 1b2: lxor
      // 1b3: l2i
      // 1b4: invokevirtual com/nnpg/aliceclient/access/b/bO.v (I)I
      // 1b7: invokestatic com/nnpg/aliceclient/gui/GuiDraw.scrollbar (Lnet/minecraft/client/gui/DrawContext;IIIIII)V
      // 1ba: aload 6
      // 1bc: areturn
      // 1bd: iload 14
      // 1bf: tableswitch -417 -1529672490 -1529672486 289 -383 -391 -417 -404
      // 1e0: iload 14
      // 1e2: tableswitch -387 -2100670439 -2100670437 -380 254 -387
      // 1fc: iload 14
      // 1fe: tableswitch -355 363897095 363897096 230 -355
      // 214: iload 14
      // 216: tableswitch -359 -604594268 -604594264 -346 -157 -138 209 -359
      // 238: iload 14
      // 23a: tableswitch -328 1834026268 1834026273 166 -289 -307 -304 -328 -266
      // 260: iload 14
      // 262: tableswitch -281 352527521 352527524 136 -236 -274 -281
      // 280: iload 14
      // 282: tableswitch -297 977934387 977934388 -297 227
      // 298: iload 14
      // 29a: tableswitch -301 55802740 55802741 -301 -316
      // 2b0: iload 14
      // 2b2: tableswitch -306 -910261258 -910261257 -306 183
      // 2c8: iload 14
      // 2ca: tableswitch -325 93279462 93279463 208 -325
      // 2e0: invokestatic com/nnpg/aliceclient/access/b/eG.a ()Ljava/lang/String;
      // 2e3: areturn
      // 2e4: nop
      // 2e5: aconst_null
      // 2e6: athrow
      // 2e7: nop
      // 2e8: aconst_null
      // 2e9: athrow
      // 2ea: nop
      // 2eb: ldc2_w 2089310382
      // 2ee: l2i
      // 2ef: ldc_w -2089310383
      // 2f2: ixor
      // 2f3: ldc2_w -114193883
      // 2f6: l2i
      // 2f7: ldc_w 114193885
      // 2fa: ixor
      // 2fb: ldc2_w 792329336
      // 2fe: l2i
      // 2ff: ldc_w 792329330
      // 302: ixor
      // 303: ldc_w 2081238708
      // 306: i2l
      // 307: ldc_w 2081238710
      // 30a: i2l
      // 30b: lxor
      // 30c: l2i
      // 30d: ldc2_w -493934620
      // 310: l2i
      // 311: ldc_w -493934620
      // 314: ixor
      // 315: ldc_w 1366938896
      // 318: i2l
      // 319: ldc_w 1366938898
      // 31c: i2l
      // 31d: lxor
      // 31e: l2i
      // 31f: invokestatic com/nnpg/aliceclient/access/b/jV.p (IIIIII)Z
      // 322: pop
      // 323: ldc2_w 795775958
      // 326: l2i
      // 327: ldc_w 1408917564
      // 32a: ixor
      // 32b: ldc_w 1118112353
      // 32e: i2l
      // 32f: ldc_w 907500276
      // 332: i2l
      // 333: lxor
      // 334: l2i
      // 335: iadd
      // 336: ldc_w -298202013
      // 339: i2l
      // 33a: ldc_w -298202004
      // 33d: i2l
      // 33e: lxor
      // 33f: l2i
      // 340: idiv
      // 341: ldc_w -480648206
      // 344: i2l
      // 345: ldc_w -174771223
      // 348: i2l
      // 349: lxor
      // 34a: l2i
      // 34b: iadd
      // 34c: ldc2_w 271661182
      // 34f: l2i
      // 350: ldc_w 1368992184
      // 353: ixor
      // 354: iadd
      // 355: ldc_w -449873515
      // 358: i2l
      // 359: ldc_w -1337784537
      // 35c: i2l
      // 35d: lxor
      // 35e: l2i
      // 35f: isub
      // 360: istore 14
      // 362: goto 260
      // 365: nop
      // 366: pop
      // 367: aconst_null
      // 368: athrow
      // 369: nop
      // 36a: ldc2_w -1121731355
      // 36d: l2i
      // 36e: ldc_w -1121731356
      // 371: ixor
      // 372: ldc2_w 1207914624
      // 375: l2i
      // 376: ldc_w 1207914625
      // 379: ixor
      // 37a: invokestatic com/nnpg/aliceclient/access/b/oY.k (ZZ)Ljava/lang/Boolean;
      // 37d: pop
      // 37e: ldc2_w 1204921859
      // 381: l2i
      // 382: ldc_w -1956041251
      // 385: ixor
      // 386: istore 14
      // 388: iload 14
      // 38a: ldc2_w 58595980
      // 38d: l2i
      // 38e: ldc_w 1850723531
      // 391: ixor
      // 392: invokestatic com/nnpg/aliceclient/access/b/nz.w (II)I
      // 395: istore 14
      // 397: goto 2b0
      // 39a: nop
      // 39b: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 39e: bipush 69
      // 3a0: aaload
      // 3a1: bipush 32
      // 3a3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3a6: ldc2_w -3621579363079975794
      // 3a9: lxor
      // 3aa: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3ad: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 3b0: bipush 71
      // 3b2: aaload
      // 3b3: bipush 32
      // 3b5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3b8: ldc2_w -4722941713558798665
      // 3bb: lxor
      // 3bc: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3bf: getstatic com/nnpg/aliceclient/access/b/bO.af [Ljava/lang/String;
      // 3c2: bipush 70
      // 3c4: aaload
      // 3c5: bipush 32
      // 3c7: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3ca: ldc2_w -2163592217392177084
      // 3cd: lxor
      // 3ce: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3d1: ldc2_w -170680328
      // 3d4: l2i
      // 3d5: ldc_w -170680328
      // 3d8: ixor
      // 3d9: ldc_w 509102314
      // 3dc: i2l
      // 3dd: ldc_w 509102315
      // 3e0: i2l
      // 3e1: lxor
      // 3e2: l2i
      // 3e3: bipush 10
      // 3e5: invokestatic com/nnpg/aliceclient/access/b/ol.o (DDDIII)I
      // 3e8: pop
      // 3e9: ldc_w -66554943
      // 3ec: i2l
      // 3ed: ldc_w 413648182
      // 3f0: i2l
      // 3f1: lxor
      // 3f2: l2i
      // 3f3: ldc2_w 1182236719
      // 3f6: l2i
      // 3f7: ldc_w 1182236705
      // 3fa: ixor
      // 3fb: idiv
      // 3fc: ldc_w 403713132
      // 3ff: i2l
      // 400: ldc_w 33974401
      // 403: i2l
      // 404: lxor
      // 405: l2i
      // 406: iadd
      // 407: ldc_w 641879140
      // 40a: i2l
      // 40b: ldc_w 1120183535
      // 40e: i2l
      // 40f: lxor
      // 410: l2i
      // 411: isub
      // 412: ldc2_w -1882594883
      // 415: l2i
      // 416: ldc_w -1867226607
      // 419: ixor
      // 41a: ixor
      // 41b: istore 14
      // 41d: goto 2c8
      // 420: ldc_w 1478690049
      // 423: i2l
      // 424: ldc_w 260836675
      // 427: i2l
      // 428: lxor
      // 429: l2i
      // 42a: ldc_w 1382823855
      // 42d: i2l
      // 42e: ldc_w 1640479754
      // 431: i2l
      // 432: lxor
      // 433: l2i
      // 434: isub
      // 435: ldc_w 259728153
      // 438: i2l
      // 439: ldc_w 259728149
      // 43c: i2l
      // 43d: lxor
      // 43e: l2i
      // 43f: idiv
      // 440: ldc_w 1034357041
      // 443: i2l
      // 444: ldc_w 1879616951
      // 447: i2l
      // 448: lxor
      // 449: l2i
      // 44a: iadd
      // 44b: ldc2_w -334545547
      // 44e: l2i
      // 44f: ldc_w -1205067622
      // 452: ixor
      // 453: iadd
      // 454: istore 14
      // 456: goto 1bd
      // 459: ldc_w 1994137980
      // 45c: i2l
      // 45d: ldc_w -1940822722
      // 460: i2l
      // 461: lxor
      // 462: l2i
      // 463: istore 14
      // 465: iload 14
      // 467: ldc2_w 906575853
      // 46a: l2i
      // 46b: ldc_w -1145962098
      // 46e: ixor
      // 46f: invokestatic com/nnpg/aliceclient/access/b/nz.x (II)I
      // 472: istore 14
      // 474: goto 1bd
      // 477: ldc_w 1075440884
      // 47a: i2l
      // 47b: ldc_w 397862070
      // 47e: i2l
      // 47f: lxor
      // 480: l2i
      // 481: ldc2_w 781346193
      // 484: l2i
      // 485: ldc_w 490335796
      // 488: ixor
      // 489: isub
      // 48a: ldc2_w 1133709683
      // 48d: l2i
      // 48e: ldc_w 1133709695
      // 491: ixor
      // 492: idiv
      // 493: ldc2_w -1980543310
      // 496: l2i
      // 497: ldc_w -1000543692
      // 49a: ixor
      // 49b: iadd
      // 49c: ldc_w 473195647
      // 49f: i2l
      // 4a0: ldc_w 1209498000
      // 4a3: i2l
      // 4a4: lxor
      // 4a5: l2i
      // 4a6: iadd
      // 4a7: istore 14
      // 4a9: goto 1bd
      // 4ac: ldc2_w -764733653
      // 4af: l2i
      // 4b0: ldc_w -174037600
      // 4b3: ixor
      // 4b4: ldc_w -380630978
      // 4b7: i2l
      // 4b8: ldc_w -343569701
      // 4bb: i2l
      // 4bc: lxor
      // 4bd: l2i
      // 4be: ixor
      // 4bf: ldc2_w -2003169940
      // 4c2: l2i
      // 4c3: ldc_w -147975930
      // 4c6: ixor
      // 4c7: iadd
      // 4c8: istore 14
      // 4ca: goto 1bd
      // 4cd: ldc_w -2075438112
      // 4d0: i2l
      // 4d1: ldc_w 1007729619
      // 4d4: i2l
      // 4d5: lxor
      // 4d6: l2i
      // 4d7: istore 14
      // 4d9: iload 14
      // 4db: ldc2_w -1531097658
      // 4de: l2i
      // 4df: ldc_w 1091325092
      // 4e2: ixor
      // 4e3: invokestatic com/nnpg/aliceclient/access/b/nz.y (II)I
      // 4e6: istore 14
      // 4e8: goto 1e0
      // 4eb: ldc2_w -1188191811
      // 4ee: l2i
      // 4ef: ldc_w 1649401650
      // 4f2: ixor
      // 4f3: ldc_w -1748639425
      // 4f6: i2l
      // 4f7: ldc_w 393320672
      // 4fa: i2l
      // 4fb: lxor
      // 4fc: l2i
      // 4fd: isub
      // 4fe: ldc_w -490070701
      // 501: i2l
      // 502: ldc_w 1384018689
      // 505: i2l
      // 506: lxor
      // 507: l2i
      // 508: ixor
      // 509: ldc_w 1824351255
      // 50c: i2l
      // 50d: ldc_w -1414255962
      // 510: i2l
      // 511: lxor
      // 512: l2i
      // 513: imul
      // 514: ldc2_w 1328182639
      // 517: l2i
      // 518: ldc_w -882501382
      // 51b: ixor
      // 51c: imul
      // 51d: ldc2_w 651261676
      // 520: l2i
      // 521: ldc_w 1541647523
      // 524: ixor
      // 525: isub
      // 526: istore 14
      // 528: goto 1e0
      // 52b: ldc_w -196330365
      // 52e: i2l
      // 52f: ldc_w 1870558753
      // 532: i2l
      // 533: lxor
      // 534: l2i
      // 535: istore 14
      // 537: iload 14
      // 539: ldc2_w -650064711
      // 53c: l2i
      // 53d: ldc_w -1629482566
      // 540: ixor
      // 541: invokestatic com/nnpg/aliceclient/access/b/nz.z (II)I
      // 544: istore 14
      // 546: goto 1fc
      // 549: ldc_w 1361029398
      // 54c: i2l
      // 54d: ldc_w 1740258408
      // 550: i2l
      // 551: lxor
      // 552: l2i
      // 553: istore 14
      // 555: iload 14
      // 557: ldc_w -862679578
      // 55a: i2l
      // 55b: ldc_w -1401149734
      // 55e: i2l
      // 55f: lxor
      // 560: l2i
      // 561: invokestatic com/nnpg/aliceclient/access/b/nz.A (II)I
      // 564: istore 14
      // 566: goto 214
      // 569: ldc2_w 1822460253
      // 56c: l2i
      // 56d: ldc_w -1202130833
      // 570: ixor
      // 571: istore 14
      // 573: iload 14
      // 575: ldc_w -1505767615
      // 578: i2l
      // 579: ldc_w -1032230975
      // 57c: i2l
      // 57d: lxor
      // 57e: l2i
      // 57f: invokestatic com/nnpg/aliceclient/access/b/nz.B (II)I
      // 582: istore 14
      // 584: goto 214
      // 587: ldc_w -1621541486
      // 58a: i2l
      // 58b: ldc_w -1537245852
      // 58e: i2l
      // 58f: lxor
      // 590: l2i
      // 591: ldc2_w -819759554
      // 594: l2i
      // 595: ldc_w 829026144
      // 598: ixor
      // 599: ixor
      // 59a: ldc_w -1868134041
      // 59d: i2l
      // 59e: ldc_w 2045817699
      // 5a1: i2l
      // 5a2: lxor
      // 5a3: l2i
      // 5a4: isub
      // 5a5: istore 14
      // 5a7: goto 214
      // 5aa: ldc2_w 596500346
      // 5ad: l2i
      // 5ae: ldc_w 354961924
      // 5b1: ixor
      // 5b2: istore 14
      // 5b4: iload 14
      // 5b6: ldc2_w -1069245693
      // 5b9: l2i
      // 5ba: ldc_w 485153374
      // 5bd: ixor
      // 5be: invokestatic com/nnpg/aliceclient/access/b/nz.C (II)I
      // 5c1: istore 14
      // 5c3: goto 214
      // 5c6: ldc_w 1608959164
      // 5c9: i2l
      // 5ca: ldc_w -2061856457
      // 5cd: i2l
      // 5ce: lxor
      // 5cf: l2i
      // 5d0: ldc2_w 2013625429
      // 5d3: l2i
      // 5d4: ldc_w 2013625432
      // 5d7: ixor
      // 5d8: idiv
      // 5d9: ldc2_w -631844891
      // 5dc: l2i
      // 5dd: ldc_w 1783589042
      // 5e0: ixor
      // 5e1: isub
      // 5e2: ldc2_w 1244996644
      // 5e5: l2i
      // 5e6: ldc_w 791910219
      // 5e9: ixor
      // 5ea: imul
      // 5eb: ldc2_w 1153931729
      // 5ee: l2i
      // 5ef: ldc_w 1687664386
      // 5f2: ixor
      // 5f3: imul
      // 5f4: ldc_w 700185134
      // 5f7: i2l
      // 5f8: ldc_w -552920643
      // 5fb: i2l
      // 5fc: lxor
      // 5fd: l2i
      // 5fe: isub
      // 5ff: istore 14
      // 601: goto 238
      // 604: ldc2_w 124095648
      // 607: l2i
      // 608: ldc_w -1599468576
      // 60b: ixor
      // 60c: ldc_w 686210238
      // 60f: i2l
      // 610: ldc_w 1376408119
      // 613: i2l
      // 614: lxor
      // 615: l2i
      // 616: iadd
      // 617: ldc_w 16901355
      // 61a: i2l
      // 61b: ldc_w -1248295539
      // 61e: i2l
      // 61f: lxor
      // 620: l2i
      // 621: invokestatic java/lang/Math.max (II)I
      // 624: ldc2_w 388366204
      // 627: l2i
      // 628: ldc_w 206991507
      // 62b: ixor
      // 62c: isub
      // 62d: ldc2_w -1238592224
      // 630: l2i
      // 631: ldc_w -802911643
      // 634: ixor
      // 635: iadd
      // 636: istore 14
      // 638: goto 238
      // 63b: ldc2_w -1320121026
      // 63e: l2i
      // 63f: ldc_w 268127800
      // 642: ixor
      // 643: ldc2_w -1490053869
      // 646: l2i
      // 647: ldc_w 2135483580
      // 64a: ixor
      // 64b: iadd
      // 64c: ldc_w 983796957
      // 64f: i2l
      // 650: ldc_w 523525702
      // 653: i2l
      // 654: lxor
      // 655: l2i
      // 656: isub
      // 657: ldc_w 1041452897
      // 65a: i2l
      // 65b: ldc_w 974563287
      // 65e: i2l
      // 65f: lxor
      // 660: l2i
      // 661: ixor
      // 662: ldc_w 1800211613
      // 665: i2l
      // 666: ldc_w 1800211603
      // 669: i2l
      // 66a: lxor
      // 66b: l2i
      // 66c: idiv
      // 66d: ldc_w -1898091061
      // 670: i2l
      // 671: ldc_w 365829963
      // 674: i2l
      // 675: lxor
      // 676: l2i
      // 677: isub
      // 678: istore 14
      // 67a: goto 238
      // 67d: ldc_w 1576282702
      // 680: i2l
      // 681: ldc_w 1800519472
      // 684: i2l
      // 685: lxor
      // 686: l2i
      // 687: istore 14
      // 689: iload 14
      // 68b: ldc2_w -178338479
      // 68e: l2i
      // 68f: ldc_w 1413221223
      // 692: ixor
      // 693: invokestatic com/nnpg/aliceclient/access/b/nz.D (II)I
      // 696: istore 14
      // 698: goto 214
      // 69b: ldc_w 1672211635
      // 69e: i2l
      // 69f: ldc_w 277889916
      // 6a2: i2l
      // 6a3: lxor
      // 6a4: l2i
      // 6a5: ldc2_w 1616784569
      // 6a8: l2i
      // 6a9: ldc_w -1221139441
      // 6ac: ixor
      // 6ad: iadd
      // 6ae: ldc2_w -1950932827
      // 6b1: l2i
      // 6b2: ldc_w -911658121
      // 6b5: ixor
      // 6b6: ixor
      // 6b7: ldc_w -154017620
      // 6ba: i2l
      // 6bb: ldc_w -154017632
      // 6be: i2l
      // 6bf: lxor
      // 6c0: l2i
      // 6c1: idiv
      // 6c2: ldc_w 720777745
      // 6c5: i2l
      // 6c6: ldc_w 1910097960
      // 6c9: i2l
      // 6ca: lxor
      // 6cb: l2i
      // 6cc: isub
      // 6cd: ldc_w -1803848411
      // 6d0: i2l
      // 6d1: ldc_w 1404944027
      // 6d4: i2l
      // 6d5: lxor
      // 6d6: l2i
      // 6d7: iadd
      // 6d8: istore 14
      // 6da: goto 238
      // 6dd: ldc2_w 2007249699
      // 6e0: l2i
      // 6e1: ldc_w -640776283
      // 6e4: ixor
      // 6e5: istore 14
      // 6e7: iload 14
      // 6e9: ldc_w 584875811
      // 6ec: i2l
      // 6ed: ldc_w -1191245760
      // 6f0: i2l
      // 6f1: lxor
      // 6f2: l2i
      // 6f3: invokestatic com/nnpg/aliceclient/access/b/nz.E (II)I
      // 6f6: istore 14
      // 6f8: goto 238
      // 6fb: ldc2_w -1724807914
      // 6fe: l2i
      // 6ff: ldc_w -368432423
      // 702: ixor
      // 703: ldc2_w 1380878768
      // 706: l2i
      // 707: ldc_w -2061090554
      // 70a: ixor
      // 70b: iadd
      // 70c: ldc_w -1307054055
      // 70f: i2l
      // 710: ldc_w -267787317
      // 713: i2l
      // 714: lxor
      // 715: l2i
      // 716: ixor
      // 717: ldc_w -102589499
      // 71a: i2l
      // 71b: ldc_w -102589495
      // 71e: i2l
      // 71f: lxor
      // 720: l2i
      // 721: idiv
      // 722: ldc_w -2096864752
      // 725: i2l
      // 726: ldc_w -668231639
      // 729: i2l
      // 72a: lxor
      // 72b: l2i
      // 72c: isub
      // 72d: ldc_w -292359258
      // 730: i2l
      // 731: ldc_w 693385240
      // 734: i2l
      // 735: lxor
      // 736: l2i
      // 737: iadd
      // 738: istore 14
      // 73a: goto 238
      // 73d: ldc_w -419727528
      // 740: i2l
      // 741: ldc_w 1032926877
      // 744: i2l
      // 745: lxor
      // 746: l2i
      // 747: ldc2_w -249751294
      // 74a: l2i
      // 74b: ldc_w -1306265303
      // 74e: ixor
      // 74f: imul
      // 750: ldc2_w -2089947870
      // 753: l2i
      // 754: ldc_w -1142711194
      // 757: ixor
      // 758: invokestatic java/lang/Math.max (II)I
      // 75b: ldc_w -1607326262
      // 75e: i2l
      // 75f: ldc_w -1674943810
      // 762: i2l
      // 763: lxor
      // 764: l2i
      // 765: isub
      // 766: istore 14
      // 768: goto 260
      // 76b: ldc_w 1238750352
      // 76e: i2l
      // 76f: ldc_w 1828114632
      // 772: i2l
      // 773: lxor
      // 774: l2i
      // 775: ldc2_w 1779466847
      // 778: l2i
      // 779: ldc_w -838416894
      // 77c: ixor
      // 77d: imul
      // 77e: ldc_w 1795402450
      // 781: i2l
      // 782: ldc_w -1484066918
      // 785: i2l
      // 786: lxor
      // 787: l2i
      // 788: ixor
      // 789: ldc2_w -352299599
      // 78c: l2i
      // 78d: ldc_w 1594212096
      // 790: ixor
      // 791: imul
      // 792: ldc2_w -1846373098
      // 795: l2i
      // 796: ldc_w -1256415718
      // 799: ixor
      // 79a: isub
      // 79b: istore 14
      // 79d: goto 260
      // 7a0: ldc2_w -722147093
      // 7a3: l2i
      // 7a4: ldc_w 262056238
      // 7a7: ixor
      // 7a8: istore 14
      // 7aa: iload 14
      // 7ac: ldc2_w 1579211518
      // 7af: l2i
      // 7b0: ldc_w 28917463
      // 7b3: ixor
      // 7b4: invokestatic com/nnpg/aliceclient/access/b/nz.F (II)I
      // 7b7: istore 14
      // 7b9: goto 260
      // 7bc: ldc_w -1753640401
      // 7bf: i2l
      // 7c0: ldc_w 1723809470
      // 7c3: i2l
      // 7c4: lxor
      // 7c5: l2i
      // 7c6: ldc_w 193693288
      // 7c9: i2l
      // 7ca: ldc_w 193693286
      // 7cd: i2l
      // 7ce: lxor
      // 7cf: l2i
      // 7d0: idiv
      // 7d1: ldc2_w -639874512
      // 7d4: l2i
      // 7d5: ldc_w 1033460770
      // 7d8: ixor
      // 7d9: ixor
      // 7da: ldc_w 322868730
      // 7dd: i2l
      // 7de: ldc_w 409422685
      // 7e1: i2l
      // 7e2: lxor
      // 7e3: l2i
      // 7e4: isub
      // 7e5: ldc_w 2051051750
      // 7e8: i2l
      // 7e9: ldc_w 2051051753
      // 7ec: i2l
      // 7ed: lxor
      // 7ee: l2i
      // 7ef: idiv
      // 7f0: ldc_w -895201727
      // 7f3: i2l
      // 7f4: ldc_w -559818783
      // 7f7: i2l
      // 7f8: lxor
      // 7f9: l2i
      // 7fa: ixor
      // 7fb: istore 14
      // 7fd: goto 260
      // 800: ldc_w -1234628396
      // 803: i2l
      // 804: ldc_w -731818530
      // 807: i2l
      // 808: lxor
      // 809: l2i
      // 80a: ldc_w -1255063852
      // 80d: i2l
      // 80e: ldc_w -878212448
      // 811: i2l
      // 812: lxor
      // 813: l2i
      // 814: invokestatic java/lang/Math.max (II)I
      // 817: ldc_w 1329199627
      // 81a: i2l
      // 81b: ldc_w -880460533
      // 81e: i2l
      // 81f: lxor
      // 820: l2i
      // 821: iadd
      // 822: istore 14
      // 824: goto 298
      // 827: ldc_w 970122652
      // 82a: i2l
      // 82b: ldc_w 259485922
      // 82e: i2l
      // 82f: lxor
      // 830: l2i
      // 831: ldc_w -185366184
      // 834: i2l
      // 835: ldc_w 1889450150
      // 838: i2l
      // 839: lxor
      // 83a: l2i
      // 83b: isub
      // 83c: ldc_w 1688961607
      // 83f: i2l
      // 840: ldc_w -297054213
      // 843: i2l
      // 844: lxor
      // 845: l2i
      // 846: iadd
      // 847: ldc_w 1964023344
      // 84a: i2l
      // 84b: ldc_w 1829093761
      // 84e: i2l
      // 84f: lxor
      // 850: l2i
      // 851: isub
      // 852: ldc_w 587039318
      // 855: i2l
      // 856: ldc_w -1593510964
      // 859: i2l
      // 85a: lxor
      // 85b: l2i
      // 85c: iadd
      // 85d: ldc_w 410789178
      // 860: i2l
      // 861: ldc_w 713390521
      // 864: i2l
      // 865: lxor
      // 866: l2i
      // 867: iadd
      // 868: istore 14
      // 86a: goto 214
      // 86d: ldc_w 720744171
      // 870: i2l
      // 871: ldc_w -1605871420
      // 874: i2l
      // 875: lxor
      // 876: l2i
      // 877: ldc2_w -967782125
      // 87a: l2i
      // 87b: ldc_w 1878785153
      // 87e: ixor
      // 87f: invokestatic java/lang/Math.max (II)I
      // 882: ldc2_w 1643622856
      // 885: l2i
      // 886: ldc_w 807460885
      // 889: ixor
      // 88a: invokestatic java/lang/Math.max (II)I
      // 88d: ldc2_w 1284404785
      // 890: l2i
      // 891: ldc_w -963560456
      // 894: ixor
      // 895: iadd
      // 896: istore 14
      // 898: goto 214
      // 89b: ldc2_w -883011240
      // 89e: l2i
      // 89f: ldc_w -475204301
      // 8a2: ixor
      // 8a3: ldc_w 661575725
      // 8a6: i2l
      // 8a7: ldc_w 612877324
      // 8aa: i2l
      // 8ab: lxor
      // 8ac: l2i
      // 8ad: ixor
      // 8ae: ldc2_w -825426088
      // 8b1: l2i
      // 8b2: ldc_w 1924595122
      // 8b5: ixor
      // 8b6: iadd
      // 8b7: ldc2_w -1257146749
      // 8ba: l2i
      // 8bb: ldc_w -1461129424
      // 8be: ixor
      // 8bf: iadd
      // 8c0: istore 14
      // 8c2: goto 2c8
      // 8c5: ldc_w -1637399016
      // 8c8: i2l
      // 8c9: ldc_w 1625347726
      // 8cc: i2l
      // 8cd: lxor
      // 8ce: l2i
      // 8cf: ldc2_w 316990920
      // 8d2: l2i
      // 8d3: ldc_w 2078753452
      // 8d6: ixor
      // 8d7: isub
      // 8d8: ldc_w 1641257028
      // 8db: i2l
      // 8dc: ldc_w 367060163
      // 8df: i2l
      // 8e0: lxor
      // 8e1: l2i
      // 8e2: iadd
      // 8e3: ldc2_w -128311669
      // 8e6: l2i
      // 8e7: ldc_w -128311671
      // 8ea: ixor
      // 8eb: idiv
      // 8ec: ldc2_w 134986284
      // 8ef: l2i
      // 8f0: ldc_w 299296438
      // 8f3: ixor
      // 8f4: isub
      // 8f5: ldc2_w 1223419375
      // 8f8: l2i
      // 8f9: ldc_w -127935520
      // 8fc: ixor
      // 8fd: isub
      // 8fe: istore 14
      // 900: goto 280
      // 903: ldc_w -1533660106
      // 906: i2l
      // 907: ldc_w 558259300
      // 90a: i2l
      // 90b: lxor
      // 90c: l2i
      // 90d: istore 14
      // 90f: iload 14
      // 911: ldc2_w 1869445923
      // 914: l2i
      // 915: ldc_w -1494274142
      // 918: ixor
      // 919: invokestatic com/nnpg/aliceclient/access/b/nz.G (II)I
      // 91c: istore 14
      // 91e: goto 2b0
      // try (145 -> 161): 1075 null
      // try (165 -> 167): 1075 null
      // try (79 -> 167): 1110 null
      // try (176 -> 182): 1110 null
      // try (185 -> 187): 1110 null
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String G(DrawContext var1, nl var2, int var3, int var4, int var5, int var6, int var7) {
      int var35 = 1665330122;
      var35 = nz.bC(var35, -2011979146);
      Module var8;
      dG var9;
      switch (var35) {
         case -906262265:
            tr.a();
            tm.j(
               (boolean)((int)2060874688L ^ true),
               0,
               9,
               -1,
               255,
               (boolean)(0),
               1,
               8,
               -1,
               (boolean)(1),
               100,
               -7,
               2
            );
         case -906262266:
         default:
            var8 = var2.a();
            var9 = this.Q.computeIfAbsent(var8, var0 -> new dG());
            if (var5 >= var6) {
               var35 = -314356567 * (-1916149825) + 1494347144;
            } else {
               var35 = 1411116534;
               var35 = nz.bA(var35, 1240144183);
            }
      }

      int var10000;
      label667:
      while (true) {
         switch (var35) {
            case 1136678559:
            default:
               if (var5 < var7) {
                  var35 = (1947037529) * (-1932487529) - 417057502;
               } else {
                  var35 = 1411116534;
                  var35 = nz.bD(var35, 1379321691);
               }
               break;
            case 1136678560:
               var10000 = 0;
               var35 = -1933158019;
               var35 = nz.bE(var35, 890033249);
               break label667;
            case 1136678561:
               var10000 = 1;
               var35 = ((-1933158019 / (12) ^ 43252607) + -1484012963)
                     / 4
                  ^ 1578774483;
               break label667;
            case 1136678562:
               GrimCombatCoordinator.pp$2ef9c39d$externalActionAvailable();
               dA.A((boolean)((int)894549402L ^ true), 1);
               var35 = -36107142;
               var35 = nz.bz(var35, -1279086670);
         }
      }

      while (true) {
         switch (var35) {
            case -1187359403:
               eT.z(64, 32, 3);
               ny.x(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e2r923og12r5m", 32) ^ -6814753148359316298L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1fev2v5qbdcpm", 32) ^ 1710210044550099766L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3grfr81qj6fnt", 32) ^ -8674501052982935811L)
               );
               var35 = ((1757830056) + (1277896572) + -18296088) * 474950295
                  + (-2131271513);
               break;
            case -1187359402:
            default:
               int var10 = var10000;
               if (var10 != 0) {
                  var35 = 1253189700 / 14 + (-1645797655);
               } else {
                  var35 = (((-1300290765) - 2040802255) * -403907301 ^ 1021192246)
                     - -892713343;
               }

               label656:
               while (true) {
                  switch (var35) {
                     case -1556284105:
                     default:
                        double var127 = var4;
                        double var130 = var5;
                        int[] var131 = new int[4];
                        var131[0] = var2.b();
                        var131[1] = var3;
                        var131[2] = var2.d();
                        var131[3] = 39;
                        if (R(var127, var130, var131)) {
                           var35 = -1215715663 + (84485856) - (425054295);
                        } else {
                           var35 = -1300290765;
                           var35 = nz.bF(var35, 606338834);
                        }
                        continue;
                     case -1556284104:
                        break label656;
                     case -1556284103:
                        var10000 = 0;
                        var35 = 927730512;
                        var35 = nz.bG(var35, 1112595941);
                        break;
                     case -1556284102:
                        var10000 = 1;
                        var35 = (927730512 - -845029656) / 7 ^ -1233043618;
                  }

                  float var12;
                  float var13;
                  switch (var35) {
                     case -1181126623:
                        throw null;
                     case -1181126622:
                     default:
                        int var11 = var10000;
                        nZ var119 = var9.a;
                        if (var11 != 0) {
                           var35 = 924219390;
                           var35 = nz.bH(var35, -1184878033);
                        } else {
                           var35 = ((226816278) - (1692771011) ^ 1104100953)
                              + (-1756607560);
                        }

                        float var10001;
                        switch (var35) {
                           case -2137211967:
                           default:
                              var10001 = Float.intBitsToFloat(1065353216);
                              var35 = Math.max(1001571560, 668547205) ^ 1147742458;
                              break;
                           case -2137211966:
                              var10001 = Float.intBitsToFloat(0);
                              var35 = Math.max(1001571560, 668547205) ^ 1147742458;
                              break;
                           case -2137211965:
                              throw null;
                        }

                        switch (var35) {
                           case 2145119249:
                              ed.e(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6r89kae2junoq", 32) ^ 3287966736279625498L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("b4282o9nig8h3", 32) ^ -8221036610676317661L),
                                 (boolean)(0),
                                 (boolean)((int)761346285L ^ true)
                              );
                              mD.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ddtq3tj5tjigd", 32) ^ -1655279653723977203L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ug8rki17pn4", 32) ^ -4644890319793166620L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("10ura9bqbutdf", 32) ^ 5799345815335957935L),
                                 0.0
                              );
                           case 2145119250:
                           default:
                              var12 = var119.a(var10001);
                              nZ var120 = var9.b;
                              if (var8.isActive()) {
                                 var35 = Math.max(122292128 * (-1740447689), -619033765)
                                       * (-536066267)
                                    - -1199200974;
                              } else {
                                 var35 = -1346155873 * 702908817 + -1088865123;
                              }

                              switch (var35) {
                                 case 115382188:
                                    var10001 = Float.intBitsToFloat(0);
                                    var35 = 2116697856 * (-1744655387) * -1879158841 / 12
                                       ^ 836513991;
                                    break;
                                 case 115382189:
                                    return kl.c(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("f69njn4e4jjdo", 32) ^ 5536880768267701688L), 0
                                    );
                                 case 115382190:
                                 default:
                                    var10001 = 1.0F;
                                    var35 = 2116697856 * (-1744655387) * -1879158841 / 12 ^ 836513991;
                              }

                              switch (var35) {
                                 case -965192239:
                                 default:
                                    var13 = var120.a(var10001);
                                    if (var8 == this.V) {
                                       var35 = (
                                             (-1411510833 / (2) ^ 1330785206) + 1184101499
                                                ^ -2005748372
                                          )
                                          - 1558755960;
                                    } else {
                                       var35 = ((-1905428361) + 2039291487) * (1012718859)
                                          ^ 81388302;
                                    }
                                    break;
                                 case -965192238:
                                    throw null;
                              }
                        }
                  }

                  label651:
                  while (true) {
                     switch (var35) {
                        case 205183547:
                           BuildRepairBridge.suppressVanillaMining();
                           var35 = 1997623443
                                 / (12)
                                 / (9)
                              - 161822926;
                           break;
                        case 205183548:
                           var10000 = 0;
                           var35 = (472058683) - (-1409310666) + (897235695);
                           break label651;
                        case 205183549:
                        default:
                           var10000 = 1;
                           var35 = (472058683) - -1409310666 + (897235695);
                           break label651;
                     }
                  }

                  int var14;
                  int var15;
                  int var16;
                  int var17;
                  int var10005;
                  float var10007;
                  switch (var35) {
                     case -1516362253:
                        GuiDraw.sketch();
                        BetterChatBridge.modifyChatWidth(-1);
                     case -1516362252:
                     default:
                        var14 = var10000;
                        var15 = var2.b();
                        var16 = var2.d();
                        var17 = var2.e();
                        var10005 = 10;
                        if (var14 != 0) {
                           var35 = -748752375;
                           var35 = nz.bJ(var35, -1367292408);
                        } else {
                           var35 = -1145136859;
                           var35 = nz.bI(var35, -1352935850);
                        }

                        switch (var35) {
                           case -399039104:
                              pq.o(
                                 2,
                                 -12503,
                                 (boolean)(0),
                                 4,
                                 2,
                                 1,
                                 9,
                                 Float.intBitsToFloat(1073741824)
                              );
                           case -399039102:
                           default:
                              var10007 = Float.intBitsToFloat(1065353216);
                              var35 = -444465720;
                              var35 = nz.bK(var35, -383827597);
                              break;
                           case -399039103:
                              var10007 = var12;
                              var35 = -444465720;
                              var35 = nz.bL(var35, 2062070056);
                        }
                  }

                  while (true) {
                     switch (var35) {
                        case -1508285857:
                        default:
                           mb.d(var1, var15, var3, var16, var17, var10005, var13, var10007, this.aa);
                           int var18 = var15 + var16 - (11) - 24;
                           mb.h(var1, var18, var3 + (12), 24, 14, var13, this.aa);
                           int var19 = var18 - 6;
                           if (var8.keybind.isSet()) {
                              var35 = (248703715) - 40073746 ^ 1161789759;
                           } else {
                              var35 = Math.max(2084983209, 548466533)
                                 ^ 1991445302
                                 ^ -198505542
                                 ^ -1215389496;
                           }

                           while (true) {
                              switch (var35) {
                                 case 1230041581:
                                    int var43 = var15 + 12;
                                    if (!var8.description.isEmpty()) {
                                       var35 = -1109368860;
                                       var35 = nz.bN(var35, -1873959318);
                                    } else {
                                       var35 = (
                                                ((579210932) - (-1576741878)) / (6)
                                                   ^ 57136616
                                             )
                                             / (14)
                                          ^ 1719801146;
                                    }

                                    while (true) {
                                       switch (var35) {
                                          case -1729790287:
                                             var10000 = 0;
                                             var35 = Math.max(
                                                   ((-4194795) + (-1115057702)) / (11),
                                                   -1201435666
                                                )
                                                + -120101350;
                                             break;
                                          case -1729790286:
                                             throw null;
                                          case -1729790285:
                                             var10000 = 1;
                                             var35 = -4194795;
                                             var35 = nz.bP(var35, -1185077949);
                                             break;
                                          case -1729790284:
                                          default:
                                             if (var14 == 0) {
                                                var35 = 1791700734;
                                                var35 = nz.bO(var35, 1036463976);
                                             } else {
                                                var35 = ((579210932 - -1576741878) / (6) ^ 57136616) / 14
                                                   ^ 1719801146;
                                             }
                                             continue;
                                       }

                                       switch (var35) {
                                          case -221851578:
                                             ow.e(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("6akbl8j8j1d8b", 32) ^ 6535133472719156491L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("fuj0dg6l42hfd", 32) ^ -4558753872247437843L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("91su6a4kpsn1b", 32) ^ -3390148042586956757L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("54aumnuspc4ck", 32) ^ 5921062254049366420L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("j43dcv2gk3of", 32) ^ 689171035442515727L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("c0tc11mjtsjih", 32) ^ -9197052968369762735L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("7bfr5jv2bvdi6", 32) ^ -3868761818012862906L),
                                                (boolean)(0),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("1k8lpvhuh62gl", 32) ^ 2725445218593868309L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("a9m2bh5ljonkr", 32) ^ -1956730984510759269L),
                                                (boolean)((int)1165334083L ^ true)
                                             );
                                             fl.h(
                                                Float.intBitsToFloat(-1082130432),
                                                Float.intBitsToFloat(1065353216),
                                                -1.0F,
                                                Float.intBitsToFloat(0)
                                             );
                                          case -221851577:
                                          default:
                                             int var44 = var10000;
                                             if (var44 != 0) {
                                                var35 = -1393208901 * (1528308303) ^ 748729229;
                                             } else {
                                                var35 = 1630786812;
                                                var35 = nz.bQ(var35, 2052967221);
                                             }

                                             switch (var35) {
                                                case 1001897270:
                                                   break label656;
                                                case 1001897271:
                                                   var10000 = var3 + (16);
                                                   var35 = (-1936984735) / 5 - (-847948163);
                                                   break;
                                                case 1001897272:
                                                default:
                                                   var10000 = var3 + 9;
                                                   var35 = -1936984735;
                                                   var35 = nz.bR(var35, -2043478866);
                                             }

                                             switch (var35) {
                                                case 460551216:
                                                default:
                                                   int var45 = var10000;
                                                   String var124 = var8.title;
                                                   int var129 = 0;
                                                   int var10002 = var19 - var43;
                                                   if (var8.favorite) {
                                                      var35 = -1761894926;
                                                      var35 = nz.bT(var35, 1120798733);
                                                   } else {
                                                      var35 = -2112186553;
                                                      var35 = nz.bS(var35, 1863853351);
                                                   }

                                                   int var10003;
                                                   switch (var35) {
                                                      case 371018085:
                                                         var10003 = 0;
                                                         var35 = (Math.max(210764197, -1845426715) + 1225685753)
                                                               * -1291992419
                                                            + -820877691
                                                            + 186800010;
                                                         break;
                                                      case 371018086:
                                                         throw null;
                                                      case 371018087:
                                                      default:
                                                         var10003 = 12;
                                                         var35 = (Math.max(210764197, -1845426715) + 1225685753)
                                                               * (-1291992419)
                                                            + -820877691
                                                            + (186800010);
                                                   }

                                                   int var24;
                                                   switch (var35) {
                                                      case 2063394548:
                                                         rQ.c(31, 0);
                                                      case 2063394549:
                                                      default:
                                                         String var23 = GuiDraw.ellipsize(
                                                            var124, Math.max(var129, var10002 - var10003), (boolean)((int)1332274300L ^ true)
                                                         );
                                                         this.x(
                                                            var1,
                                                            var23,
                                                            var43,
                                                            var45,
                                                            GuiDraw.mix(-856887049, -1, var13),
                                                            (boolean)((int)1642383991L ^ true)
                                                         );
                                                         var24 = var43
                                                            + UiFont.width(var23, (boolean)(1))
                                                            + (5);
                                                         if (var8.favorite) {
                                                            var35 = (
                                                                     -1296314260
                                                                        + (-1815970652)
                                                                        - -350426426
                                                                  )
                                                                  * (-65422461)
                                                               - -1848874833;
                                                         } else {
                                                            var35 = Math.max(
                                                                  976053069 + 1651157552,
                                                                  -915822585
                                                               )
                                                               + (-73053911);
                                                         }
                                                   }

                                                   while (true) {
                                                      switch (var35) {
                                                         case -988876498:
                                                            break label656;
                                                         case -988876497:
                                                         default:
                                                            this.y(
                                                               var1,
                                                               "star",
                                                               var24,
                                                               var45 - 1,
                                                               Float.intBitsToFloat(1090519040),
                                                               -8054,
                                                               -8054
                                                            );
                                                            var24 += 12;
                                                            var35 = Math.max(976053069 + 1651157552, -915822585)
                                                               + -73053911;
                                                            break;
                                                         case -988876496:
                                                            String var25 = var8.getInfoString();
                                                            if (var25 != null) {
                                                               var35 = 1047487029;
                                                               var35 = nz.bU(var35, -1030450006);
                                                            } else {
                                                               var35 = (1591675701) / (9) / 2
                                                                  ^ -1045841409;
                                                            }

                                                            while (true) {
                                                               switch (var35) {
                                                                  case -991101380:
                                                                     if (var14 == 0) {
                                                                        var35 = (-111627309) / (12)
                                                                           + (-844968138)
                                                                           + -136830961;
                                                                     } else {
                                                                        var35 = 1514879966;
                                                                        var35 = nz.cb(var35, 2039990154);
                                                                     }
                                                                     break;
                                                                  case -991101379:
                                                                     if (var19 - var24 > 24) {
                                                                        var35 = 275887561;
                                                                        var35 = nz.bY(var35, -165998628);
                                                                     } else {
                                                                        var35 = 1591675701;
                                                                        var35 = nz.bX(var35, -2032349659);
                                                                     }
                                                                     break;
                                                                  case -991101378:
                                                                  default:
                                                                     if (!var25.isBlank()) {
                                                                        var35 = -164943439;
                                                                        var35 = nz.bW(var35, -611437416);
                                                                     } else {
                                                                        var35 = 1591675701;
                                                                        var35 = nz.bV(var35, -447713441);
                                                                     }
                                                                     break;
                                                                  case -991101377:
                                                                     int var46 = var15 + (12);
                                                                     int var27 = var16 - (24);
                                                                     int var28 = var3 + 39;
                                                                     var1.fill(
                                                                        var46,
                                                                        var28,
                                                                        var46 + var27,
                                                                        var28 + 1,
                                                                        this.v(654311423)
                                                                     );
                                                                     var28 += 6;
                                                                     Iterator var29 = this.I(var8, var27).iterator();
                                                                     var35 = -889424969;
                                                                     var35 = nz.cc(var35, 1308958846);

                                                                     label575:
                                                                     while (true) {
                                                                        switch (var35) {
                                                                           case 860909185:
                                                                              String var49 = (String)var29.next();
                                                                              this.w(var1, var49, var46, var28, -1192825611);
                                                                              var28 += UiFont.lineHeight() + (2);
                                                                              var35 = Math.max(
                                                                                    -889424969 ^ -1500625120,
                                                                                    -1634845919
                                                                                 )
                                                                                 + -958514708;
                                                                              break;
                                                                           case 860909186:
                                                                              ny.f(
                                                                                 Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("62mcd8cqdhn9k", 32) ^ -2402233606436496076L
                                                                                 ),
                                                                                 1
                                                                              );
                                                                              vO.a();
                                                                              break label575;
                                                                           case 860909187:
                                                                           default:
                                                                              if (var29.hasNext()) {
                                                                                 var35 = -285989812;
                                                                                 var35 = nz.ce(var35, -1154885664);
                                                                              } else {
                                                                                 var35 = 1581330880;
                                                                                 var35 = nz.cd(var35, 1016326850);
                                                                              }
                                                                              break;
                                                                           case 860909188:
                                                                              break label575;
                                                                        }
                                                                     }

                                                                     SettingsPanel var48 = this.j(var8);
                                                                     int var30 = Math.max(
                                                                        0,
                                                                        var3
                                                                           + var17
                                                                           - 12
                                                                           + 4
                                                                           - var28
                                                                           - (4)
                                                                     );
                                                                     int var31 = var28 + (4);
                                                                     int var32 = Math.max(var31, var6);
                                                                     int var33 = Math.min(var31 + var30, var7);
                                                                     var48.layout(var46, var31, var27, var30);
                                                                     if (!(this.aa < Float.intBitsToFloat(1057803469))) {
                                                                        var35 = 944637571;
                                                                        var35 = nz.cg(var35, 1954094683);
                                                                     } else {
                                                                        var35 = 1430351917;
                                                                        var35 = nz.cf(var35, 467430712);
                                                                     }

                                                                     while (true) {
                                                                        String var126;
                                                                        switch (var35) {
                                                                           case -1917165348:
                                                                              var1.enableScissor(
                                                                                 var46 - 2,
                                                                                 var32,
                                                                                 var46 + var27 + 2,
                                                                                 var33
                                                                              );
                                                                              var35 = 1409919622;
                                                                              var35 = nz.ci(var35, -355552556);
                                                                              continue;
                                                                           case -1917165347:
                                                                              var126 = var48.list().tooltip(var4, var5);
                                                                              var35 = 862822977;
                                                                              var35 = nz.ck(var35, -146059703);
                                                                              break;
                                                                           case -1917165346:
                                                                              com.nnpg.aliceclient.access.b.af.s(-5);
                                                                              bI.values();
                                                                              var35 = Math.max(-1082810153, 1580399583)
                                                                                 - 1395844621;
                                                                              continue;
                                                                           case -1917165345:
                                                                              var1.disableScissor();
                                                                              var35 = -1631138923
                                                                                    * 901195541
                                                                                    * -1524337873
                                                                                 ^ -811122795;
                                                                              continue;
                                                                           case -1917165344:
                                                                              var126 = null;
                                                                              var35 = 862822977;
                                                                              var35 = nz.bB(var35, 790939085);
                                                                              break;
                                                                           case -1917165343:
                                                                              if (var5 < var33) {
                                                                                 var35 = (339903035) / 3
                                                                                    ^ 423814788
                                                                                    ^ -1841803190;
                                                                              } else {
                                                                                 var35 = (
                                                                                          Math.max(
                                                                                                628760906
                                                                                                   - 1136566552,
                                                                                                959179393
                                                                                             )
                                                                                             ^ -1726047224
                                                                                       )
                                                                                       * (1545822451)
                                                                                    ^ 39290091;
                                                                              }
                                                                              continue;
                                                                           case -1917165342:
                                                                              if (var5 >= var32) {
                                                                                 var35 = Math.max(842735369, 1523786489)
                                                                                    + 854015464;
                                                                              } else {
                                                                                 var35 = (
                                                                                          Math.max(
                                                                                                628760906 - (1136566552),
                                                                                                959179393
                                                                                             )
                                                                                             ^ -1726047224
                                                                                       )
                                                                                       * 1545822451
                                                                                    ^ 39290091;
                                                                              }
                                                                              continue;
                                                                           case -1917165341:
                                                                           default:
                                                                              if (var33 <= var32) {
                                                                                 var35 = 1430351917;
                                                                                 var35 = nz.ch(var35, 625659182);
                                                                              } else {
                                                                                 var35 = Math.max(
                                                                                       -2127780658
                                                                                          / 8,
                                                                                       -1301187308
                                                                                    )
                                                                                    + (-1651192766);
                                                                              }
                                                                              continue;
                                                                           case -1917165340:
                                                                              try {
                                                                                 var48.render(var1, var4, var5);
                                                                              } catch (Throwable var42) {
                                                                                 Throwable var125 = var42;
                                                                                 var35 = Math.max(
                                                                                       -1229197705 + (-1365719522),
                                                                                       -747392382
                                                                                    )
                                                                                    + 2102249030;
                                                                                 switch (var35) {
                                                                                    case -492668197:
                                                                                    default:
                                                                                       label593:
                                                                                       while (true) {
                                                                                          boolean var38 = false /* VF: Semaphore variable */;

                                                                                          Throwable var34;
                                                                                          try {
                                                                                             var38 = true;
                                                                                             var34 = var125;
                                                                                             var38 = false;
                                                                                          } finally {
                                                                                             if (var38) {
                                                                                                var35 = Math.max(
                                                                                                      -1229197705
                                                                                                         + (-1365719522),
                                                                                                      -747392382
                                                                                                   )
                                                                                                   + 2102249030;
                                                                                                switch (var35) {
                                                                                                   case -492668197:
                                                                                                   default:
                                                                                                      continue;
                                                                                                   case -492668196:
                                                                                                      break label593;
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          var35 = 164559088;
                                                                                          var35 = nz.cj(var35, 1293813004);
                                                                                          switch (var35) {
                                                                                             case 1433690996:
                                                                                             default:
                                                                                                var1.disableScissor();
                                                                                                throw var34;
                                                                                             case 1433690997:
                                                                                                break label656;
                                                                                          }
                                                                                       }
                                                                                    case -492668196:
                                                                                       wk.i(0);
                                                                                       ue.f(-1);
                                                                                       return "value";
                                                                                 }
                                                                              }

                                                                              var35 = -1683102000 - -1628473924
                                                                                 ^ 1142815013
                                                                                 ^ 890890478;
                                                                              continue;
                                                                           case -1917165339:
                                                                              return null;
                                                                        }

                                                                        switch (var35) {
                                                                           case 724316132:
                                                                              my.C(
                                                                                 1,
                                                                                 Long.parseUnsignedLong("dq5tfmd5da9sa", 32) ^ 2515348682273642613L,
                                                                                 Long.parseUnsignedLong("30pm97nqs8ch3", 32) ^ 3487696229398491681L,
                                                                                 Long.parseUnsignedLong("dgqh82ebaamor", 32) ^ -2852423349388879079L,
                                                                                 Long.parseUnsignedLong("63jd0sgp4lt03", 32) ^ -7047465893861454859L
                                                                              );
                                                                              ei.b(
                                                                                 Double.longBitsToDouble(
                                                                                    Long.parseUnsignedLong("8vddd8tcoi1c7", 32) ^ 3478376809170011527L
                                                                                 ),
                                                                                 10.0
                                                                              );
                                                                           case 724316131:
                                                                           default:
                                                                              return var126;
                                                                        }
                                                                     }
                                                                  case -991101376:
                                                                     String var26 = GuiDraw.ellipsize(
                                                                        var8.description,
                                                                        Math.max(
                                                                           0, var18 - (8) - var43
                                                                        )
                                                                     );
                                                                     this.w(
                                                                        var1,
                                                                        var26,
                                                                        var43,
                                                                        var3 + (22),
                                                                        GuiDraw.mix(1894182133, -1712917008, var13)
                                                                     );
                                                                     var35 = -1332029114
                                                                        ^ 329332896
                                                                        ^ 1742151642;
                                                                     break;
                                                                  case -991101375:
                                                                     break label656;
                                                                  case -991101374:
                                                                     return null;
                                                                  case -991101373:
                                                                     this.w(
                                                                        var1,
                                                                        GuiDraw.ellipsize(var25, var19 - var24),
                                                                        var24,
                                                                        var45,
                                                                        -7354113
                                                                     );
                                                                     var35 = 1591675701;
                                                                     var35 = nz.bZ(var35, -647623477);
                                                                     break;
                                                                  case -991101372:
                                                                     if (var44 != 0) {
                                                                        var35 = 1235447436;
                                                                        var35 = nz.ca(var35, 56584323);
                                                                     } else {
                                                                        var35 = -1332029114
                                                                           ^ 329332896
                                                                           ^ 1742151642;
                                                                     }
                                                               }
                                                            }
                                                      }
                                                   }
                                                case 460551217:
                                                   throw null;
                                             }
                                       }
                                    }
                                 case 1230041582:
                                 default:
                                    String var20 = sP.b(var8.keybind);
                                    int var21 = UiFont.width(var20) + (8);
                                    if (var21 < var16 / 3) {
                                       var35 = 947157461;
                                       var35 = nz.bM(var35, -1517033825);
                                       switch (var35) {
                                          case 1043087559:
                                          default:
                                             int var22 = var19 - var21;
                                             HudDraw.roundedRect(
                                                var1,
                                                var22,
                                                var3 + (7),
                                                var21,
                                                12,
                                                4,
                                                this.v(402653183)
                                             );
                                             this.w(
                                                var1,
                                                var20,
                                                var22 + (4),
                                                var3 + (9),
                                                -1192825611
                                             );
                                             var19 = var22 - (5);
                                             var35 = Math.max(2084983209, 548466533)
                                                ^ 1991445302
                                                ^ -198505542
                                                ^ -1215389496;
                                             continue;
                                          case 1043087560:
                                       }
                                    } else {
                                       var35 = Math.max(2084983209, 548466533)
                                          ^ 1991445302
                                          ^ -198505542
                                          ^ -1215389496;
                                       break;
                                    }
                                 case 1230041583:
                                    break label656;
                              }
                           }
                        case -1508285856:
                           uJ.u(
                              6,
                              0,
                              1,
                              2,
                              1,
                              Float.intBitsToFloat(-1090519040)
                           );
                           var35 = -1611783277 / (13) + 1320944679
                              ^ -739508604;
                     }
                  }
               }

               lO.l(-1);
               return "null";
         }
      }
   }

   private String H(DrawContext var1, int var2, int var3) {
      int var8 = Math.max(1309599855, -1372982844) * (236788465) + -743419237
         ^ -690583067;
      switch (var8) {
         case -281943810:
            return "0";
         case -281943809:
         default:
            int var4 = this.aa();
            int var5 = this.ah();
            int var6 = this.ab() - var4;
            int var7 = this.ai() - var5;
            mb.d(
               var1,
               var4,
               var5,
               var6,
               var7,
               10,
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(0),
               this.aa
            );
            this.L
               .layout(
                  var4 + 12,
                  var5 + (10),
                  var6 - (24),
                  var7 - 20
               );
            if (this.aa < Float.intBitsToFloat(1057803469)) {
               var8 = (1482162604 / 6 ^ -1083635198)
                     / (12)
                     * (543498099)
                  - 1607047564;
            } else {
               var8 = (-72829905 + 798257706 ^ -1699662483)
                  - -738070796
                  + (-13443429);
            }

            switch (var8) {
               case -591592741:
                  this.L.render(var1, var2, var3);
                  return this.L.list().tooltip(var2, var3);
               case -591592740:
               default:
                  return null;
               case -591592739:
                  throw null;
            }
      }
   }

   private List<String> I(Module var1, int var2) {
      int var5 = -1428555453;
      var5 = nz.cq(var5, -17868949);

      while (true) {
         switch (var5) {
            case -1854263538:
            default:
               if (var1.description.isEmpty()) {
                  var5 = 894895632;
                  var5 = nz.cn(var5, 1666329907);
               } else {
                  var5 = (-763599482) / (5) * 1107793667 + -1579332265;
               }
               break;
            case -1854263537:
               List var3 = UiFont.wrap(var1.description, var2);
               if (var3.size() <= 2) {
                  var5 = -1028871650;
                  var5 = nz.cp(var5, 1307516199);
               } else {
                  var5 = -1136087669;
                  var5 = nz.co(var5, 1299899953);
               }

               switch (var5) {
                  case 1942967437:
                     ArrayList var4 = new ArrayList(var3.subList(0, 2));
                     var4.set(
                        1, GuiDraw.ellipsize(((String)var4.get(1)).stripTrailing() + "\u2026", var2)
                     );
                     return var4;
                  case 1942967438:
                  default:
                     return var3;
                  case 1942967439:
                     throw null;
               }
            case -1854263536:
               uL.c(
                  -7,
                  1,
                  10,
                  -1,
                  -1,
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1073741824)
               );
               return null;
            case -1854263535:
               return List.of();
         }
      }
   }

   private void J(DrawContext var1) {
      int var6 = Math.max(
            Math.max((852372406) * -839984315, -1086567594), -2129345317
         )
         - -666897827;

      String var2;
      label55:
      while (true) {
         switch (var6) {
            case -1712683095:
               var2 = "Kh\u00f4ng c\u00f3 module n\u00e0o kh\u1edbp.";
               var6 = 526898161;
               var6 = nz.fM(var6, -75408655);
               break label55;
            case -1712683093:
               var2 = "Ch\u01b0a b\u1eadt module n\u00e0o \u1edf trang n\u00e0y.";
               var6 = (526898161 / 11 ^ 1246065795) + (-729767370);
               break label55;
            case -1712683092:
               var2 = "Kh\u00f4ng c\u00f3 module.";
               var6 = (526898161 / 11 ^ 1246065795) + -729767370;
               break label55;
            case -1712683091:
               if (this.W == cu.b) {
                  var6 = -2112398586;
                  var6 = nz.fN(var6, -1018525058);
               } else {
                  var6 = Math.max(
                        2074627361 * (262305101) * 1489322691, 202169917
                     )
                     + 1388618792;
               }
               break;
            case -1712683090:
               var2 = "Ch\u01b0a c\u00f3 module y\u00eau th\u00edch. B\u1ea5m chu\u1ed9t gi\u1eefa v\u00e0o m\u1ed9t th\u1ebb \u0111\u1ec3 th\u00eam.";
               var6 = (526898161 / 11 ^ 1246065795) + -729767370;
               break label55;
            case -1712683089:
               if (this.U != F) {
                  var6 = -453253661;
                  var6 = nz.fP(var6, 1278782926);
               } else {
                  var6 = -1146512301;
                  var6 = nz.fO(var6, -1782631032);
               }
               break;
            case -1712683088:
               com.nnpg.aliceclient.access.b.b.values();
               FluidWork.demandChoice(
                  (boolean)(1),
                  (boolean)((int)1224828022L ^ true),
                  (boolean)((int)-829085559L ^ true),
                  (boolean)((int)1285655614L ^ true)
               );
            case -1712683094:
               if (this.W == cu.c) {
                  var6 = Math.max(-1146512301, -1978154805) / 5
                     ^ 1807718634;
               } else {
                  var6 = ((-1252506094) * -989002683 - (398313075) ^ 2095626098)
                     - 1442663273;
               }
               break;
            case -1712683087:
            default:
               if (!this.T.isBlank()) {
                  var6 = -1940431532;
                  var6 = nz.fL(var6, -235396960);
               } else {
                  var6 = 387938459;
                  var6 = nz.fK(var6, 956944569);
               }
         }
      }

      switch (var6) {
         case 488649328:
            throw null;
         case 488649329:
         default:
            int var3 = this.ah() + (8);
            Iterator var4 = UiFont.wrap(var2, this.ab() - this.aa() - (8)).iterator();
            var6 = Math.max(-49181501, -708116457) / 3 ^ -1368555491;

            while (true) {
               switch (var6) {
                  case 1365793160:
                     String var5 = (String)var4.next();
                     this.w(var1, var5, this.aa() + 4, var3, -1192825611);
                     var3 += UiFont.lineHeight() + 2;
                     var6 = Math.max(-49181501, -708116457) / (3)
                        ^ -1368555491;
                     break;
                  case 1365793161:
                     return;
                  case 1365793162:
                  default:
                     if (var4.hasNext()) {
                        var6 = -617096501 * 678379473 + (66176205);
                     } else {
                        var6 = 1703222923;
                        var6 = nz.fQ(var6, 135594775);
                     }
                     break;
                  case 1365793163:
                     return;
               }
            }
      }
   }

   private void K(DrawContext var1) {
      int var7 = 1751314143;
      var7 = nz.ge(var7, -1418505030);
      switch (var7) {
         case -725075262:
            return;
         case -725075261:
         default:
            String var2 = "  \u00b7  ";
            int var3 = 0;
            int var4 = 0;
            var7 = (42638881) / 10 ^ -337705033;

            label72:
            while (true) {
               int var10001;
               int var10002;
               switch (var7) {
                  case -341964697:
                  default:
                     if (var4 < E.length) {
                        var7 = -1395537837;
                        var7 = nz.fT(var7, -1044295795);
                     } else {
                        var7 = (418643172) + -45585948 ^ -39686495;
                     }
                     continue;
                  case -341964696:
                     kF.l(
                        Float.intBitsToFloat(0),
                        Float.intBitsToFloat(-1090519040),
                        100
                     );
                     cb.f(
                        Double.longBitsToDouble(Long.parseUnsignedLong("fenudc4uct03s", 32) ^ -3981237728056541060L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("dg5hes8dlk4ck", 32) ^ -7487745781800496748L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("crurs6tnhb8jq", 32) ^ -8215836517678603654L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("39nshg4apmd5j", 32) ^ 810526441549280435L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7ue5mu4fgg24u", 32) ^ 4668182160493512862L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4a5shqoi1ikki", 32) ^ -367164495692737902L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("157l1r6v2ad4g", 32) ^ 5953373714000458896L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("bstd582mvbu78", 32) ^ 114179062782884072L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6ssufb091k72t", 32) ^ -3349605720665744291L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7jgtpgocne6p8", 32) ^ 4150833992179325736L)
                     );
                  case -341964691:
                     int var5 = this.ab + (this.ad - var3) / 2;
                     int var6 = 0;
                     var7 = 912742421;
                     var7 = nz.ga(var7, -969527557);

                     while (true) {
                        switch (var7) {
                           case -1115216760:
                              throw null;
                           case -1115216759:
                           default:
                              if (var6 < E.length) {
                                 var7 = 1629741945;
                                 var7 = nz.gc(var7, 1715675355);
                              } else {
                                 var7 = -2030723770;
                                 var7 = nz.gb(var7, -1734499116);
                              }
                              break;
                           case -1115216758:
                              this.w(var1, E[var6][0], var5, var4, -639177483);
                              var5 += UiFont.width(E[var6][0]);
                              this.w(var1, " " + E[var6][1], var5, var4, -1931023115);
                              var5 += UiFont.width(" " + E[var6][1]);
                              var6++;
                              var7 = Math.max(
                                    (912742421) * (-265195319) / 10
                                       ^ -156021431,
                                    -1585091614
                                 )
                                 ^ 1193215743;
                              break;
                           case -1115216757:
                              this.w(var1, var2, var5, var4, 1894182133);
                              var5 += UiFont.width(var2);
                              var7 = 2005317483 * (-522793939) * (-866187337)
                                 - -916304017;
                              break;
                           case -1115216756:
                              return;
                           case -1115216755:
                              if (var6 > 0) {
                                 var7 = (
                                          ((-448981396) - 851401327) * (1656118495)
                                             + (-129970809)
                                       )
                                       * -1844093579
                                    + (212989337);
                              } else {
                                 var7 = 2005317483;
                                 var7 = nz.gd(var7, 239242160);
                              }
                        }
                     }
                  case -341964695:
                     var4 = this.ac + this.ae + 12;
                     if (var4 + 9 <= this.height - (2)) {
                        var7 = -1880068231;
                        var7 = nz.fX(var7, -964195494);
                     } else {
                        var7 = (
                              (Math.max(1496772911, -1336251866) - (-1240384813))
                                    / 12
                                 ^ 71065425
                           )
                           - (283210606);
                     }
                     continue;
                  case -341964694:
                     if (var3 > this.width - 20) {
                        var7 = 1496772911;
                        var7 = nz.fZ(var7, 1003129982);
                     } else {
                        var7 = -1357946870;
                        var7 = nz.fY(var7, -1681538107);
                     }
                     continue;
                  case -341964693:
                     return;
                  case -341964692:
                     var10001 = UiFont.width(E[var4][0]) + UiFont.width(" " + E[var4][1]);
                     if (var4 > 0) {
                        var7 = Math.max(
                              Math.max(357681022 + 437913789, 188192097)
                                 ^ -90990256,
                              -624550880
                           )
                           ^ -1863696015;
                     } else {
                        var7 = -223489840;
                        var7 = nz.fU(var7, -1437852415);
                     }

                     switch (var7) {
                        case 1244421457:
                        default:
                           var10002 = UiFont.width(var2);
                           var7 = -1113313913;
                           var7 = nz.fV(var7, 1336763609);
                           break;
                        case 1244421458:
                           var10002 = 0;
                           var7 = -1113313913;
                           var7 = nz.fW(var7, -1865228634);
                           break;
                        case 1244421459:
                           bY.i(Double.longBitsToDouble(Long.parseUnsignedLong("3kh7ph922viob", 32) ^ 411227838242343691L), 10);
                           gn.t(
                              15888,
                              0,
                              Double.longBitsToDouble(Long.parseUnsignedLong("6fc6kp9548pcr", 32) ^ 6359316639141619099L)
                           );
                           return;
                     }
               }

               while (true) {
                  switch (var7) {
                     case 2097572007:
                     default:
                        var3 += var10001 + var10002;
                        var4++;
                        var7 = (42638881) / 10 ^ -337705033;
                        continue label72;
                     case 2097572008:
                        FreeLookBridge.cameraPitch();
                        var7 = (
                                 1360707829 * -2040350883
                                    - (-864337468)
                              )
                              / 10
                           - (-957987395);
                  }
               }
            }
      }
   }

   private void L() {
      int var13 = (-1335981350) - 701041959 + 130915388;

      while (true) {
         switch (var13) {
            case -1906107922:
               ny.a();
               eT.z(14, 4, 100);
               var13 = 1033589505;
               var13 = nz.bt(var13, -1185467056);
               break;
            case -1906107921:
            default:
               List var1 = this.m();
               int var2 = this.aa();
               int var3 = this.ab();
               if (var3 - var2 >= (300)) {
                  var13 = 2085616546;
                  var13 = nz.bu(var13, -1834299810);
               } else {
                  var13 = ((676884554) + (-1089060583)) / 4
                        - -797867460
                        + -915483821
                     ^ -2094895874;
               }

               int var10000;
               switch (var13) {
                  case 1912246668:
                     lo.a();
                  case 1912246669:
                  default:
                     var10000 = 2;
                     var13 = Math.max((93105465) / 4, -542299467)
                        + (-1981462610)
                        + -1209799010;
                     break;
                  case 1912246670:
                     var10000 = 1;
                     var13 = 93105465;
                     var13 = nz.bv(var13, 1859934110);
               }

               switch (var13) {
                  case 1126982043:
                     ai.v(-1, 12598);
                  case 1126982042:
                  default:
                     int var4 = var10000;
                     int var5 = (var3 - var2 - 6 * (var4 - (1))) / var4;
                     int[] var6 = new int[var1.size()];
                     int var7 = -1;
                     int var8 = 0;
                     var13 = Math.max(-1583461707, -669085624) / (10)
                        + 811185955
                        - 669429969;

                     label74:
                     while (true) {
                        Module var15;
                        switch (var13) {
                           case 74847422:
                              var15 = (Module)var1.get(var8);
                              if (var15 == this.V) {
                                 var13 = (
                                       ((1543400840) + (-1236319126) ^ -73275592)
                                             * -1529911189
                                          ^ 270129070
                                    )
                                    - 1896927031;
                              } else {
                                 var13 = (
                                          Math.max(-571622620 ^ 2039433599, -198346567)
                                             ^ 1510126248
                                       )
                                       * (470106193)
                                    ^ 9477611;
                              }
                              break;
                           case 74847423:
                              boolean var14 = this.Y;
                              int[] var9 = kx.j(var2, var3, this.ah(), this.ai(), var6, var7, var14, this.X);
                              ArrayList var10 = new ArrayList(var1.size());
                              int var11 = 0;
                              var13 = (
                                    933902484 / (4) / 5
                                       ^ -1870784847
                                 )
                                 + 1166514983
                                 + -1400129472;

                              while (true) {
                                 switch (var13) {
                                    case -2067142708:
                                    default:
                                       if (var11 < var1.size()) {
                                          var13 = 1410658240;
                                          var13 = nz.by(var13, 1856008730);
                                       } else {
                                          var13 = Math.max(-1231562393 - -357632775, -406005782)
                                             - (1661136925);
                                       }
                                       break;
                                    case -2067142707:
                                       this.S = var9[0];
                                       this.R = var10;
                                       if (var14) {
                                          var13 = (-25480455)
                                             - 2048740761
                                             - (-900311325)
                                             + -893232814;
                                       } else {
                                          var13 = (1736010577) - 1541074994 + (2032889007);
                                       }
                                       break;
                                    case -2067142706:
                                       this.X = var9[1];
                                       return;
                                    case -2067142705:
                                       this.Y = (boolean)(0);
                                       var13 = (1736010577) - 1541074994 + (2032889007);
                                       break;
                                    case -2067142704:
                                       throw null;
                                    case -2067142703:
                                       int var12 = (2) + 4 * var11;
                                       var10.add(
                                          new nl(
                                             (Module)var1.get(var11),
                                             var9[var12],
                                             var9[var12 + (1)],
                                             var9[var12 + 2],
                                             var9[var12 + 3]
                                          )
                                       );
                                       var11++;
                                       var13 = (
                                             933902484 / 4 / (5)
                                                ^ -1870784847
                                          )
                                          + (1166514983)
                                          + -1400129472;
                                 }
                              }
                           case 74847424:
                           default:
                              if (var8 < var1.size()) {
                                 var13 = 1607790682;
                                 var13 = nz.bx(var13, 1458433568);
                              } else {
                                 var13 = -2065410353;
                                 var13 = nz.bw(var13, -1596954391);
                              }
                              continue;
                           case 74847425:
                              throw null;
                        }

                        while (true) {
                           switch (var13) {
                              case -580341113:
                                 return;
                              case -580341112:
                                 var8++;
                                 var13 = Math.max(-1583461707, -669085624) / (10)
                                    + 811185955
                                    - (669429969);
                                 continue label74;
                              case -580341111:
                              default:
                                 var7 = var8;
                                 var6[var8] = this.M(var15, var5);
                                 var13 = -738983381 / (7)
                                    ^ 618501738;
                                 break;
                              case -580341110:
                                 var6[var8] = 39;
                                 var13 = -738983381 / 7
                                    ^ 618501738;
                           }
                        }
                     }
               }
         }
      }
   }

   private int M(Module var1, int var2) {
      int var3 = var2 - 24;
      SettingsPanel var4 = this.j(var1);
      var4.layout(this.aa() + 12, 0, var3, 4000);
      int var5 = Math.min(190, var4.list().getContentHeight());
      int var6 = this.I(var1, var3).size() * (UiFont.lineHeight() + (2));
      return 45 + var6 + 4 + var5 + 12;
   }

   private WList N() {
      int var1 = (2114144939) / (9) / (2)
         ^ -1326016991
         ^ 1156200367;

      while (true) {
         WList var10000;
         switch (var1) {
            case -216232104:
               var10000 = this.j(this.V).list();
               var1 = 827894329;
               var1 = nz.eg(var1, -679474117);
               break;
            case -216232103:
               var10000 = null;
               var1 = 827894329;
               var1 = nz.ef(var1, -1714751473);
               break;
            case -216232102:
               return this.L.list();
            case -216232101:
               if (this.T.isBlank()) {
                  var1 = (-1970803235 * -945756433 - (-47993191)) / (16)
                     ^ 232124502;
               } else {
                  var1 = -957398103;
                  var1 = nz.ee(var1, -1657146267);
               }
               continue;
            case -216232100:
               ai.a();
               com.nnpg.aliceclient.access.b.t.p(
                  16,
                  Double.longBitsToDouble(Long.parseUnsignedLong("dins8c49n4nou", 32) ^ -2783356094172209378L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("atha7hg1elat4", 32) ^ 1235472339452996516L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6p52i469lcmfk", 32) ^ -3214353929876383244L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1kkc8glf8q36k", 32) ^ 1896447024498019540L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("38790atjjfc1r", 32) ^ 859378663663579195L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bd1o5ecahtgvm", 32) ^ -8541352176451140618L),
                  (boolean)(1),
                  1000
               );
               var1 = 1828829318;
               var1 = nz.ec(var1, -688068748);
               continue;
            case -216232099:
               if (this.V == null) {
                  var1 = (-1410712359 / (15) - (-1719503074)) * -1244306829
                     + (1217604025);
               } else {
                  var1 = (-61133951) + 247331135 ^ 2123671470 ^ -2037314506;
               }
               continue;
            case -216232098:
            default:
               if (this.U == G) {
                  var1 = -1459360590;
                  var1 = nz.ed(var1, -601604280);
               } else {
                  var1 = Math.max(-957398103, 1255143950) / (15)
                     ^ -136297670;
               }
               continue;
         }

         switch (var1) {
            case -743178062:
               kk.a();
               bi.H(0);
            case -743178063:
            default:
               return var10000;
         }
      }
   }

   private void O() {
      int var3 = -1641283684;
      var3 = nz.fJ(var3, -1639621475);

      while (true) {
         switch (var3) {
            case -1824341754:
            default:
               this.M.unfocus();
               Iterator var1 = this.K.values().iterator();
               var3 = -1220760032 / 4 * -1718018315
                  + (1996039908)
                  - (-2005220118)
                  - (-40327500);

               while (true) {
                  switch (var3) {
                     case 462181486:
                     default:
                        if (var1.hasNext()) {
                           var3 = 1409811678 * (-1884445341)
                                 - (-1675751802)
                                 - -1414402266
                              ^ -1241600417;
                        } else {
                           var3 = -2131367830;
                           var3 = nz.fH(var3, 908032690);
                        }
                        break;
                     case 462181487:
                        this.L.list().unfocus();
                        return;
                     case 462181488:
                        throw null;
                     case 462181489:
                        SettingsPanel var2 = (SettingsPanel)var1.next();
                        var2.list().unfocus();
                        var3 = -1220760032;
                        var3 = nz.fI(var3, 743236039);
                  }
               }
            case -1824341753:
               vS.m(Double.longBitsToDouble(Long.parseUnsignedLong("a191qvsdp748o", 32) ^ -6965877856281587432L), 7);
               var3 = -411219489;
               var3 = nz.fG(var3, -1929385084);
         }
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      double var3;
      double var5;
      int var7;
      int var8;
      WList var9;
      int var22;
      var22 = -630469329;
      var22 = nz.dt(var22, -760970320);
      label200:
      switch (var22) {
         case 1820763491:
         default:
            var3 = click.x();
            var5 = click.y();
            var7 = click.button();
            if (var7 == 0) {
               var22 = -1739478677;
               var22 = nz.cN(var22, -1332699580);
            } else {
               var22 = (965613856) + (-1454447816) - 1820638110;
            }

            int var10000;
            switch (var22) {
               case 1985495225:
               default:
                  var10000 = 1;
                  var22 = 2062885204;
                  var22 = nz.cO(var22, 1567632826);
                  break;
               case 1985495226:
                  var10000 = 0;
                  var22 = Math.max((2062885204) + (867488800) + 504012359, 706573738)
                     - (-928626416)
                     + -1648350830;
                  break;
               case 1985495227:
                  mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("2t6io13c6dmkq", 32) ^ 7969779285599115930L));
                  return (boolean)((int)-1351621182L ^ true);
            }

            switch (var22) {
               case -13150677:
                  aq.i(100, 255, (boolean)((int)-506097265L ^ true));
                  return (boolean)(1);
               case -13150676:
               default:
                  var8 = var10000;
                  this.M.mouseClicked(var3, var5, var7);
                  var9 = this.N();
                  if (var9 != null) {
                     var22 = 2060470422;
                     var22 = nz.cP(var22, -733789539);
                  } else {
                     var22 = -1314271628 + -976706726 ^ 783311919;
                  }
                  break label200;
            }
         case 1820763492:
            ap.g(
               -1.0,
               0.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("aev00610qd4em", 32) ^ -1791025069550038570L),
               Double.longBitsToDouble(Long.parseUnsignedLong("6a7bhsjtcq74v", 32) ^ 2674418982002171039L),
               Double.longBitsToDouble(Long.parseUnsignedLong("aavilni8mo2er", 32) ^ -1909994923576522277L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7qklja513ip50", 32) ^ 4806100913942520992L)
            );
            return (boolean)((int)-1744675261L ^ true);
      }

      int var62;
      label228:
      while (true) {
         switch (var22) {
            case 1505891810:
            default:
               if (var9.mouseClicked(var3, var5, var7)) {
                  var22 = (969838641) + -161144274 + 697197445;
               } else {
                  var22 = -1314271628 + -976706726 ^ 783311919;
               }
               break;
            case 1505891811:
               kx.c(100, 6, 10);
               GrimCombatCoordinator.combatOwnsCurrentEpoch();
            case 1505891809:
               var62 = 0;
               var22 = -951817562;
               var22 = nz.cR(var22, -1355676068);
               break label228;
            case 1505891812:
               var62 = 1;
               var22 = -951817562;
               var22 = nz.cQ(var22, 290745430);
               break label228;
         }
      }

      int var10;
      int var11;
      switch (var22) {
         case 761292882:
            return (boolean)((int)-1682913450L ^ true);
         case 761292883:
         default:
            var10 = var62;
            var11 = this.B(var3, var5);
            if (var11 >= 0) {
               var22 = 1304675727;
               var22 = nz.cT(var22, -1944643078);
            } else {
               var22 = -2047268898;
               var22 = nz.cS(var22, -1404609855);
            }
      }

      label224:
      while (true) {
         switch (var22) {
            case -909041283:
               if (var10 != 0) {
                  var22 = -352435530;
                  var22 = nz.cV(var22, 814179218);
               } else {
                  var22 = Math.max(
                        Math.max(-97828122 * (-320662435) / (13), 203624093),
                        -1230270200
                     )
                     + (-1112665367);
               }
               break;
            case -909041282:
               int var15 = 0;
               var22 = Math.max(
                     193938657 * (1317321277) - 1539149462, -876508805
                  )
                  - (-385754742);

               while (true) {
                  switch (var22) {
                     case -490754066:
                        if (var15 >= D.length) {
                           var22 = 1022231645;
                           var22 = nz.df(var22, -1497760184);
                           continue label224;
                        }

                        var22 = 2112108106;
                        var22 = nz.dg(var22, -1790026405);
                        break;
                     case -490754065:
                        if (R(var3, var5, this.ag(var15))) {
                           var22 = -1201710311;
                           var22 = nz.dh(var22, 1048151693);
                        } else {
                           var22 = Math.max(-159778952, 1690240182) + (2113973061);
                        }
                        break;
                     case -490754064:
                        if (var15 == 0) {
                           var22 = -1458751750;
                           var22 = nz.cY(var22, 1763427692);
                        } else {
                           var22 = 240071444 * (-1067610867) ^ 97793022;
                        }
                        break;
                     case -490754063:
                     default:
                        if (var15 < (2)) {
                           var22 = -974525541 + 991087870 ^ -498919584;
                        } else {
                           var22 = -1866427767;
                           var22 = nz.cX(var22, -686610879);
                        }
                        break;
                     case -490754062:
                        if (this.U == G) {
                           var22 = (-1792831647) * 1740238269 / 8 + -312681720;
                        } else {
                           var22 = (-2086545966) - (1351691722) - (1347483666);
                        }
                        break;
                     case -490754061:
                        var15++;
                        var22 = Math.max(
                              193938657 * 1317321277 - (1539149462), -876508805
                           )
                           - (-385754742);
                        break;
                     case -490754060:
                        this.q(F);
                        var22 = -1559192020;
                        var22 = nz.cZ(var22, 541433507);
                        break;
                     case -490754059:
                        this.client.setScreen(new HudEditorScreen(this));
                        var22 = -1559192020;
                        var22 = nz.dc(var22, 715747778);
                        break;
                     case -490754058:
                        var15 = 0;
                        var22 = 1638659461;
                        var22 = nz.de(var22, 646416927);
                        break;
                     case -490754057:
                        throw null;
                     case -490754056:
                        this.W = cu.values()[var15];
                        this.X = 0;
                        return (boolean)((int)-799108432L ^ true);
                     case -490754055:
                        if (R(var3, var5, this.ad(var15))) {
                           var22 = (
                                 -734908531 ^ 1466831800 ^ -390359225 ^ 253682969
                              )
                              + 2110153093;
                        } else {
                           var22 = (
                                    Math.max((-1388434370) / (10), 1881145110)
                                       ^ 932588856
                                 )
                                 / 14
                              ^ -408711489;
                        }
                        break;
                     case -490754054:
                        this.O();
                        if (this.client != null) {
                           var22 = -1225011501;
                           var22 = nz.db(var22, 1832232171);
                        } else {
                           var22 = -1559192020;
                           var22 = nz.da(var22, -568271838);
                        }
                        break;
                     case -490754053:
                        var15++;
                        var22 = 1638659461 / 11 / 2 ^ -422632250;
                        break;
                     case -490754052:
                        if (this.T.isBlank()) {
                           var22 = Math.max(1022231645, -569206989) ^ -180410919;
                           continue label224;
                        }

                        var22 = -2086545966;
                        var22 = nz.dd(var22, 101124433);
                        break;
                     case -490754051:
                        return (boolean)(1);
                  }
               }
            case -909041280:
               return (boolean)((int)-2046264354L ^ true);
            case -909041279:
               this.q(this.S().get(var11));
               var22 = -572350100;
               var22 = nz.cU(var22, -1037001055);
               break;
            case -909041278:
               return (boolean)(1);
            case -909041277:
               return (boolean)(1);
            case -909041276:
               Module var12 = this.Q(var3, var5);
               if (var12 == null) {
                  var22 = (148698613 * 849045247 + (391001221)) / 6 ^ 1319384299;
               } else {
                  var22 = -1795722345;
                  var22 = nz.di(var22, -111613418);
               }

               while (true) {
                  switch (var22) {
                     case -1160721242:
                        var62 = 0;
                        var22 = Math.max(((1001772083) - (1620880610)) * 745648835, 1103561423)
                           - -928350135;
                        break;
                     case -1160721241:
                        var62 = 1;
                        var22 = 1001772083;
                        var22 = nz.dk(var22, -2017658713);
                        break;
                     case -1160721239:
                        if ((click.modifiers() & 1) != 0) {
                           var22 = 739816219;
                           var22 = nz.dj(var22, 1257034384);
                        } else {
                           var22 = -167844702
                                 / 13
                                 * 1492268531
                              - (-735391060);
                        }
                        continue;
                     case -1160721238:
                        GrimCombatCoordinator.pp$2ef9c39d$externalActionAvailable();
                     case -1160721240:
                     default:
                        return (boolean)(1);
                  }

                  int var13;
                  switch (var22) {
                     case 2031911557:
                        gC.n(256);
                        bR.d(1, Double.longBitsToDouble(Long.parseUnsignedLong("7c40o28d4ltp9", 32) ^ -5327731893149698263L));
                     case 2031911558:
                     default:
                        var13 = var62;
                        switch (var7) {
                           case 0:
                              var22 = 368345890;
                              var22 = nz.dl(var22, 1843607685);
                              break;
                           case 1:
                              var22 = 156121065 * (1437211915)
                                 - 589662363
                                 - (1724361372);
                              break;
                           case 2:
                              var22 = 800723595;
                              var22 = nz.dm(var22, -363115547);
                              break;
                           default:
                              var22 = Math.max(-864006081, 940376205) + (-26109893);
                        }
                  }

                  label207:
                  while (true) {
                     Module var10001;
                     label202:
                     switch (var22) {
                        case 914266311:
                           if (!var12.favorite) {
                              var22 = 947465479;
                              var22 = nz.dr(var22, 536089940);
                           } else {
                              var22 = Math.max(
                                    Math.max(2010426061 * (-1233988185), 470056508)
                                       / (13),
                                    1198063326
                                 )
                                 ^ 559835747;
                           }

                           int var64;
                           switch (var22) {
                              case 1714853051:
                              default:
                                 var64 = 1;
                                 var22 = (
                                          1923719889
                                             + 1920577435
                                             + -2118648974
                                             - -1086571043
                                       )
                                       / (13)
                                    - -1798468611;
                                 break;
                              case 1714853052:
                                 oY.s(1, 2, Float.intBitsToFloat(1065353216));
                                 az.b(
                                    -4,
                                    1,
                                    -1,
                                    6,
                                    15
                                 );
                              case 1714853053:
                                 var64 = 0;
                                 var22 = 1923719889;
                                 var22 = nz.ds(var22, -597788853);
                           }

                           switch (var22) {
                              case 1684411079:
                                 return (boolean)((int)-785319013L ^ true);
                              case 1684411080:
                              default:
                                 var12.favorite = (boolean)var64;
                                 var22 = Math.max(-864006081, 940376205) + -26109893;
                                 continue;
                           }
                        case 914266312:
                           return true;
                        case 914266313:
                        default:
                           var12.toggle();
                           var22 = Math.max(-864006081, 940376205) + (-26109893);
                           continue;
                        case 914266314:
                           if (var12 == this.V) {
                              var22 = Math.max(-380119829 - -591658622, 211942408)
                                 - -680780491;
                           } else {
                              var22 = Math.max(1040497965 ^ 1321549544, 1819940004)
                                    + (1599793297)
                                    + -935647332
                                 ^ -1386066656;
                           }

                           switch (var22) {
                              case 892722898:
                                 var10001 = var12;
                                 var22 = -441342800;
                                 var22 = nz.dq(var22, -1984422222);
                                 break label202;
                              case 892722899:
                              default:
                                 var10001 = null;
                                 var22 = Math.max(-441342800 + (484032926), -1562194431)
                                    + -247330624;
                                 break label202;
                              case 892722900:
                                 return qY.f();
                           }
                        case 914266315:
                           throw null;
                        case 914266316:
                           if (var13 != 0) {
                              var22 = 2031335450;
                              var22 = nz.do(var22, 1151600290);
                           } else {
                              var22 = -603233848;
                              var22 = nz.dn(var22, 1558174072);
                           }
                           continue;
                        case 914266317:
                           this.P(var12);
                           var22 = -864006081;
                           var22 = nz.dp(var22, -663327130);
                           continue;
                     }

                     while (true) {
                        switch (var22) {
                           case -204640498:
                           default:
                              this.i(var10001);
                              var22 = Math.max(-864006081, 940376205) + -26109893;
                              continue label207;
                           case -204640497:
                              gt.t(1);
                              BuildRepairBridge.clientHookInstalled();
                              var22 = (1899426732)
                                    * (-1470984483)
                                    * -33073095
                                    * (1711147695)
                                 - -1171988293;
                        }
                     }
                  }
               }
            case -909041275:
               bB.r(
                  6,
                  2,
                  (boolean)((int)-1277156393L ^ true),
                  Float.intBitsToFloat(-1082130432),
                  10
               );
               sC.O();
            case -909041281:
               int[] var10002 = new int[4];
               var10002[0] = this.ab;
               var10002[1] = this.ac;
               var10002[2] = this.ad;
               var10002[3] = this.ae;
               if (!R(var3, var5, var10002)) {
                  var22 = (-1159812154) / (14) - 2044104906 + 1217907351;
               } else {
                  var22 = (-1179242128) / (15) - 830425142;
               }
               break;
            case -909041274:
               if (var8 != 0) {
                  var22 = (714143870)
                        * 1292724837
                        * (-1681462115)
                        / (2)
                        / 10
                     ^ -900837665;
               } else {
                  var22 = 1022231645;
                  var22 = nz.cW(var22, 1264658838);
               }
               break;
            case -909041273:
            default:
               if (var8 != 0) {
                  var22 = -1422844497 + (-1317211929) ^ -1318100115 ^ 605047930;
               } else {
                  var22 = Math.max(-572350100 - 1095602829, -33839858)
                        * (-422942881)
                        / 10
                     - 1044667266;
               }
         }
      }
   }

   public void P(Module var1) {
      int var2 = 1706376113;
      var2 = nz.aG(var2, 2114868726);

      while (true) {
         switch (var2) {
            case 28919705:
               this.client.setScreen(new ModuleScreen(var1, this, this.I));
               var2 = (
                        ((695243221) + (-1647721618)) * (-1509782233)
                           - (231061685)
                     )
                     * (-1954956329)
                  ^ -2142023908;
               break;
            case 28919706:
               uA.k(
                  7883,
                  Double.longBitsToDouble(Long.parseUnsignedLong("80q266b4kvlcf", 32) ^ 4582489804789241231L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("ejen46b0qsj8g", 32) ^ 6218033142187314448L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("a22u1ecv92n86", 32) ^ -2230476489716835066L)
               );
               com.nnpg.aliceclient.access.b.ab.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f4to9bbc8pjk4", 32) ^ -975300508517609852L), 1
               );
               var2 = Math.max(-1653942192, 1173329096) - -1581566841;
               break;
            case 28919707:
            default:
               this.O();
               if (this.client != null) {
                  var2 = ((1712984863) + 1300489785) / (10) ^ -102375575;
               } else {
                  var2 = ((695243221 + (-1647721618)) * (-1509782233) - 231061685)
                        * -1954956329
                     ^ -2142023908;
               }
               break;
            case 28919708:
               return;
         }
      }
   }

   public boolean mouseReleased(Click click) {
      int var3 = -406328397;
      var3 = nz.cm(var3, 941382610);

      while (true) {
         switch (var3) {
            case -971353015:
               as.D(-8, 255, 7);
               bt.i(1, Float.intBitsToFloat(1065353216));
               var3 = 579955005;
               var3 = nz.cl(var3, 217321690);
               break;
            case -971353014:
            default:
               WList var2 = this.N();
               if (var2 != null) {
                  var3 = (1306841803) * (-985154423) - 206585950;
               } else {
                  var3 = Math.max(-730183320, -1712049997) * 581823073
                     ^ -276282836;
               }

               while (true) {
                  switch (var3) {
                     case 1530831428:
                        return (boolean)(1);
                     case 1530831429:
                     default:
                        var2.mouseReleased(click.x(), click.y(), click.button());
                        var3 = Math.max(-730183320, -1712049997) * (581823073)
                           ^ -276282836;
                        break;
                     case 1530831430:
                        throw null;
                  }
               }
         }
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      int var7 = -1543034554;
      var7 = nz.eP(var7, 35248565);

      while (true) {
         switch (var7) {
            case 689643258:
            default:
               WList var6 = this.N();
               if (var6 != null) {
                  var7 = 1964456657;
                  var7 = nz.eO(var7, 1581412950);
               } else {
                  var7 = 1509520966;
                  var7 = nz.eN(var7, -400290267);
               }

               while (true) {
                  switch (var7) {
                     case -502860681:
                     default:
                        var6.mouseDragged(click.x(), click.y(), click.button());
                        var7 = ((1509520966) + 218204230) * 1819916331
                           ^ -246442500;
                        break;
                     case -502860680:
                        return (boolean)((int)-1096776806L ^ true);
                     case -502860679:
                        mK.e(
                           9,
                           100,
                           Double.longBitsToDouble(Long.parseUnsignedLong("5ab5mjrovq200", 32) ^ 1525795167552735232L),
                           7
                        );
                        pq.v(Double.longBitsToDouble(Long.parseUnsignedLong("1uopkfafhf66q", 32) ^ 2261709139129899226L));
                        return (boolean)py.B(2, 0);
                  }
               }
            case 689643259:
               mD.n(
                  (boolean)((int)-1917523905L ^ true),
                  (boolean)((int)2106386077L ^ true),
                  (boolean)((int)-1845038227L ^ true),
                  (boolean)(1),
                  (boolean)(1),
                  Float.intBitsToFloat(-1049624576)
               );
               var7 = -496561966;
               var7 = nz.eM(var7, -456879234);
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      int var10 = (2053476800) / (16) ^ 711421510;
      WList var9;
      switch (var10) {
         case 767637337:
            return (boolean)(1);
         case 767637338:
         default:
            var9 = this.N();
            if (var9 != null) {
               var10 = Math.max(
                     Math.max(1183384987 ^ -1414622067, 385378861) - (-1682596284),
                     1823815701
                  )
                  - (918980689);
            } else {
               var10 = (1443178207) / 8 / (11) + 1102213431
                  ^ 114355499;
            }
      }

      while (true) {
         switch (var10) {
            case 1148994448:
               if (mouseY >= this.ah()) {
                  var10 = 1953725712;
                  var10 = nz.dK(var10, 839812003);
               } else {
                  var10 = Math.max(
                        ((-16318690) / 16 - -1874588637) / (5),
                        -2139496914
                     )
                     - (-774280711);
               }
               break;
            case 1148994449:
               if (mouseX < this.ab() + (4)) {
                  var10 = -1247581189 + (1965762573) - -430813064;
               } else {
                  var10 = Math.max(
                        (-16318690 / 16 - (-1874588637)) / 5,
                        -2139496914
                     )
                     - (-774280711);
               }
               break;
            case 1148994450:
               this.L();
               this.X = kx.p(this.X, verticalAmount, this.S, this.ah(), this.ai());
               return (boolean)((int)320652380L ^ true);
            case 1148994451:
               if (mouseY < this.ai()) {
                  var10 = 1117515106 ^ 1254623052 ^ 1278192060;
               } else {
                  var10 = Math.max(
                        (-16318690 / 16 - (-1874588637))
                           / 5,
                        -2139496914
                     )
                     - (-774280711);
               }
               break;
            case 1148994452:
               if (mouseX >= this.aa()) {
                  var10 = Math.max(
                        (2048643605) * -1022975065 - 844095806 ^ -649898261,
                        -1345754367
                     )
                     - (2094570509);
               } else {
                  var10 = -16318690;
                  var10 = nz.dJ(var10, 9754889);
               }
               break;
            case 1148994453:
               return var9.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
            case 1148994454:
               return (boolean)((int)-1915042749L ^ true);
            case 1148994455:
               if (var9.isHovered(mouseX, mouseY)) {
                  var10 = -1980199127;
                  var10 = nz.dI(var10, -1289017075);
               } else {
                  var10 = (1443178207) / 8 / (11) + (1102213431)
                     ^ 114355499;
               }
               break;
            case 1148994456:
            default:
               if (var9.getMaxScroll() > 0) {
                  var10 = (1386781603) * -277998905 ^ 1836069410;
               } else {
                  var10 = (1443178207) / (8) / 11 + 1102213431
                     ^ 114355499;
               }
               break;
            case 1148994457:
               return (boolean)((int)502974980L ^ true);
         }
      }
   }

   public boolean keyPressed(KeyInput input) {
      int var6 = -99652538 + (-2060695729) ^ -865421973;

      while (true) {
         switch (var6) {
            case -1286535427:
               ap.a();
               var6 = (-508259435 / 10 ^ -1336019974) * (-1784121451)
                  + -995686538;
               break;
            case -1286535426:
            default:
               int var2 = input.key();
               int var3 = input.modifiers();
               WList var4 = this.N();
               if (!this.M.isFocused()) {
                  var6 = -823801271 - (-662957738);
               } else {
                  var6 = 1561641328;
                  var6 = nz.aI(var6, -1312214183);
               }

               int var10000;
               label93:
               while (true) {
                  switch (var6) {
                     case -160843535:
                        if (var4.isFocused()) {
                           var6 = -436323968
                                 * -2069394919
                                 / 12
                              - (165489025);
                        } else {
                           var6 = (297636236) - (571493355)
                              ^ -101542628
                              ^ -533305272;
                        }
                        break;
                     case -160843534:
                        mZ.values();
                        HudDraw.withAlpha(-4, 2);
                        var6 = (
                              Math.max(-1781882209, -1251244171) - (1778398722)
                                 ^ 565388505
                           )
                           + (-1244627053)
                           - (-390048012);
                        break;
                     case -160843533:
                     default:
                        if (var4 != null) {
                           var6 = 1820634576 * (2037544839) + 1493590081;
                        } else {
                           var6 = 297636236;
                           var6 = nz.aJ(var6, 789353757);
                        }
                        break;
                     case -160843532:
                        var10000 = 1;
                        var6 = Math.max(
                              Math.max(
                                 ((1038943129) + (806737448)) * 1563622153,
                                 -2138491635
                              ),
                              -30412345
                           )
                           ^ -1442642499;
                        break label93;
                     case -160843531:
                        var10000 = 0;
                        var6 = Math.max(
                              Math.max(
                                 (1038943129 + (806737448)) * (1563622153),
                                 -2138491635
                              ),
                              -30412345
                           )
                           ^ -1442642499;
                        break label93;
                  }
               }

               int var5;
               switch (var6) {
                  case -464984204:
                  default:
                     var5 = var10000;
                     if (var2 == (256)) {
                        var6 = 487413181;
                        var6 = nz.aL(var6, -1048442055);
                     } else {
                        var6 = 599123837;
                        var6 = nz.aK(var6, -308888910);
                     }
                     break;
                  case -464984203:
                     return (boolean)(0);
               }

               while (true) {
                  switch (var6) {
                     case 1913391161:
                        return (boolean)(1);
                     case 1913391162:
                        var4.keyPressed(var2, var3);
                        var4.unfocus();
                        var6 = -1268350593;
                        var6 = nz.aO(var6, 1286645863);
                        break;
                     case 1913391163:
                        ny.u(
                           Double.longBitsToDouble(Long.parseUnsignedLong("b8ptaaps5g4ce", 32) ^ -835511917490990706L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("eqi6amnooisoe", 32) ^ -5960291224034643186L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("f684g7cjdaeb7", 32) ^ 5535082525767317863L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8gp6tt4d0t6v", 32) ^ 4918818027179373791L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7aj42gggktln7", 32) ^ 3840588086246299367L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a8f0ehc2mlgkb", 32) ^ 2007495524154524299L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bvegbolcgkskn", 32) ^ -9202529946347867497L),
                           5,
                           Float.intBitsToFloat(1092616192)
                        );
                        var6 = -46554438;
                        var6 = nz.aH(var6, -1616469138);
                        break;
                     case 1913391164:
                        if (var2 == (70)) {
                           var6 = 1302271656 / 7 + (1727352366);
                        } else {
                           var6 = -782058556;
                           var6 = nz.aP(var6, -1935183481);
                        }
                        break;
                     case 1913391165:
                        this.M.keyPressed(var2, var3);
                        if (var4 != null) {
                           var6 = 1658675398;
                           var6 = nz.aN(var6, -1810111915);
                        } else {
                           var6 = Math.max(
                                 -1268350593 / (8) ^ 1655753004, -100028479
                              )
                              + -2145457759
                              - 136089897;
                        }
                        break;
                     case 1913391166:
                        if (this.M.keyPressed(var2, var3)) {
                           var6 = (
                                 Math.max(-2054277471 - -1371608484, -138471443)
                                    ^ 1820753366
                              )
                              + (-1958200153)
                              + 1267360096;
                        } else {
                           var6 = -1149710216;
                           var6 = nz.aR(var6, -75977779);
                        }
                        break;
                     case 1913391167:
                        if (var4.keyPressed(var2, var3)) {
                           var6 = (
                                    1041081443 * -1594408017
                                       ^ 1121988976
                                 )
                                 * (-373363101)
                              ^ 1081515572;
                        } else {
                           var6 = (-1604536648) / (13) + (2036817068);
                        }
                        break;
                     case 1913391168:
                     default:
                        if (var5 != 0) {
                           var6 = Math.max(-832769619, -2086039036)
                              + (-1104893593)
                              - 443912919;
                        } else {
                           var6 = 599123837;
                           var6 = nz.aM(var6, -237386488);
                        }
                        break;
                     case 1913391169:
                        this.M.focus();
                        return (boolean)((int)-1189752848L ^ true);
                     case 1913391170:
                        return (boolean)(1);
                     case 1913391171:
                        return (boolean)(1);
                     case 1913391172:
                        return super.keyPressed(input);
                     case 1913391173:
                        var4.unfocus();
                        var6 = Math.max(
                              Math.max(Math.max(-752069175, -2093208342), 2021658711),
                              -1290310528
                           )
                           ^ 176953366;
                        break;
                     case 1913391174:
                        if ((var3 & (2)) != 0) {
                           var6 = -526839045;
                           var6 = nz.aQ(var6, -2064351665);
                        } else {
                           var6 = -782058556
                                 * 314528163
                                 * 1008934107
                                 / (10)
                              - (-2100397898);
                        }
                        break;
                     case 1913391175:
                        if (var4 != null) {
                           var6 = (
                                 862103272 / 10 * -1041726427
                                    ^ 2067436231
                              )
                              - (-1102153649);
                        } else {
                           var6 = Math.max(
                                 Math.max(Math.max(-752069175, -2093208342), 2021658711),
                                 -1290310528
                              )
                              ^ 176953366;
                        }
                        break;
                     case 1913391176:
                        if (var4 != null) {
                           var6 = -164167625 - 1879957864 + -337450640;
                        } else {
                           var6 = -1604536648;
                           var6 = nz.aS(var6, -1961951468);
                        }
                  }
               }
         }
      }
   }

   public boolean charTyped(CharInput input) {
      int var3 = (2023908125) + -1677161354 - -1892971721;
      WList var2;
      switch (var3) {
         case -2055248805:
            qk.j(Double.longBitsToDouble(Long.parseUnsignedLong("5hi8dunotuoj0", 32) ^ 1785974077205209696L));
         case -2055248804:
         default:
            var2 = this.N();
            if (var2 != null) {
               var3 = (163369082) - -266913112 + (-50448201) + (-571038605)
                  ^ 626561635
                  ^ -70433321;
            } else {
               var3 = 359669023;
               var3 = nz.k(var3, -791718624);
            }
      }

      while (true) {
         switch (var3) {
            case 705668424:
            default:
               if (var2.isFocused()) {
                  var3 = -1837708269;
                  var3 = nz.m(var3, 369443475);
               } else {
                  var3 = 359669023;
                  var3 = nz.l(var3, 1351630487);
               }
               break;
            case 705668425:
               if (!this.M.isFocused()) {
                  var3 = -568805706;
                  var3 = nz.o(var3, -2049118778);
               } else {
                  var3 = -2121397112;
                  var3 = nz.n(var3, 1217489631);
               }
               break;
            case 705668426:
               this.M.focus();
               var3 = Math.max(-2121397112, -826986010) * (459756337)
                  ^ -1888896440;
               break;
            case 705668427:
               return var2.charTyped(input.codepoint(), input.modifiers());
            case 705668428:
               dq.p(
                  1,
                  -7,
                  14,
                  10,
                  11,
                  100,
                  -4
               );
               var3 = 951016330;
               var3 = nz.j(var3, 289159765);
               break;
            case 705668429:
               if (!Character.isISOControl(input.codepoint())) {
                  var3 = Math.max(
                           (-813422426) * 1925665119 ^ -912851204, 2084046256
                        )
                        * (-1098440213)
                     ^ -168342054;
               } else {
                  var3 = Math.max(-2121397112, -826986010) * (459756337)
                     ^ -1888896440;
               }
               break;
            case 705668430:
               return this.M.charTyped(input.codepoint(), input.modifiers());
         }
      }
   }

   private Module Q(double var1, double var3) {
      int var9 = -240268853 * 1416889847 ^ -1598243705;

      while (true) {
         switch (var9) {
            case 1059460439:
               if (var3 >= this.ai()) {
                  var9 = -1613084115;
                  var9 = nz.az(var9, 379768852);
               } else {
                  var9 = Math.max(745658076, 391850772) + 313802364;
               }
               break;
            case 1059460440:
               this.L();
               int[] var5 = new int[2 + 4 * this.R.size()];
               var5[0] = this.S;
               var5[1] = this.X;
               int var6 = 0;
               var9 = 835057630;
               var9 = nz.aA(var9, -1467383407);

               while (true) {
                  Module var10000;
                  switch (var9) {
                     case 933594018:
                        var10000 = this.R.get(var6).a();
                        var9 = (
                              Math.max(-1715237749, 2076321615) / 16
                                    + (2069841601)
                                 ^ -1334333068
                           )
                           + 1882561907;
                        break;
                     case 933594019:
                     default:
                        if (var6 < this.R.size()) {
                           var9 = -2087709442;
                           var9 = nz.aC(var9, 1940091977);
                        } else {
                           var9 = 1281564335;
                           var9 = nz.aB(var9, -1560646164);
                        }
                        continue;
                     case 933594020:
                        throw null;
                     case 933594021:
                        nl var7 = this.R.get(var6);
                        int var8 = (2) + 4 * var6;
                        var5[var8] = var7.b();
                        var5[var8 + 1] = var7.c();
                        var5[var8 + (2)] = var7.d();
                        var5[var8 + 3] = var7.e();
                        var6++;
                        var9 = 835057630;
                        var9 = nz.aD(var9, -1841244069);
                        continue;
                     case 933594022:
                        var10000 = null;
                        var9 = -1715237749;
                        var9 = nz.aF(var9, -600222795);
                        break;
                     case 933594023:
                        if (var6 < this.R.size()) {
                           var9 = Math.max(-170207509, -1998237232) + 1103801527;
                        } else {
                           var9 = 794969619;
                           var9 = nz.aE(var9, -1799029518);
                        }
                        continue;
                     case 933594024:
                        var6 = kx.l(var1, var3, this.ah(), this.ai(), this.X, var5, this.R.size());
                        if (var6 >= 0) {
                           var9 = -577440926 ^ 2078490841 ^ -1848496100;
                        } else {
                           var9 = Math.max(
                                    794969619 - (-1314432837) + (150901312),
                                    1188081777
                                 )
                                 / (8)
                              ^ 1065325992;
                        }
                        continue;
                  }

                  switch (var9) {
                     case -1549634125:
                        ap.p(
                           -3,
                           1,
                           10,
                           Double.longBitsToDouble(Long.parseUnsignedLong("3pu6l393oc8mg", 32) ^ 9005181763773145808L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("503lvdss7os71", 32) ^ 1177620311990628577L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5lf8pu4kh40m9", 32) ^ 7299519094604301001L)
                        );
                        gt.f(
                           (boolean)((int)472308169L ^ true),
                           (boolean)((int)165830067L ^ true),
                           (boolean)((int)-66523109L ^ true),
                           (boolean)((int)1641594094L ^ true),
                           (boolean)(0),
                           (boolean)(0)
                        );
                        return AutoTotemContract.module();
                     case -1549634124:
                     default:
                        return var10000;
                  }
               }
            case 1059460441:
               throw null;
            case 1059460442:
            default:
               if (!(var3 < this.ah())) {
                  var9 = Math.max(1453312784, 1151669307) / 5
                     - 1986935374
                     + 1487470649
                     - -1268262608;
               } else {
                  var9 = -1613084115;
                  var9 = nz.ay(var9, -831785918);
               }
               break;
            case 1059460443:
               return null;
         }
      }
   }

   private static boolean R(double var0, double var2, int[] var4) {
      int var5 = 1312154252;
      var5 = nz.au(var5, 507757155);

      while (true) {
         int var10000;
         switch (var5) {
            case -278195749:
               var10000 = 0;
               var5 = -48394517;
               var5 = nz.at(var5, -409507153);
               break;
            case -278195748:
               if (var2 < var4[1] + var4[3]) {
                  var5 = Math.max(1253685410, -1782367416) ^ -1512920707;
               } else {
                  var5 = ((341562309) / 14 + (432450598)) / (9)
                        - -1906398613
                     ^ -1681067112;
               }
               continue;
            case -278195747:
               throw null;
            case -278195746:
            default:
               if (var0 >= var4[0]) {
                  var5 = -1879595029;
                  var5 = nz.ao(var5, 1745947703);
               } else {
                  var5 = 341562309;
                  var5 = nz.an(var5, -1161949336);
               }
               continue;
            case -278195745:
               var10000 = 1;
               var5 = -48394517;
               var5 = nz.as(var5, 1715035708);
               break;
            case -278195744:
               if (var2 >= var4[1]) {
                  var5 = -1357669304;
                  var5 = nz.ar(var5, -1665604434);
               } else {
                  var5 = (341562309 / (14) + (432450598)) / 9
                        - (-1906398613)
                     ^ -1681067112;
               }
               continue;
            case -278195743:
               if (var0 < var4[0] + var4[2]) {
                  var5 = -2002342447;
                  var5 = nz.aq(var5, -208325165);
               } else {
                  var5 = 341562309;
                  var5 = nz.ap(var5, 1948970810);
               }
               continue;
         }

         switch (var5) {
            case -1915908580:
               dz.q(2, 15, 15, 0);
               mD.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7i6qtklunu04q", 32) ^ 4114985649889542298L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4rg1ig06sd2v3", 32) ^ 5602533462017215459L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a2tafre8juj8k", 32) ^ -2221312711747220204L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3l93vuknhgv95", 32) ^ 8840706759562132773L)
               );
            case -1915908581:
            default:
               return (boolean)var10000;
         }
      }
   }

   private List<ak> S() {
      List var1 = this.p();
      var1.add(F);
      var1.add(G);
      return var1;
   }

   private int T() {
      int var1 = this.S().size() + (1);
      int var2 = this.ae - (14) - (18);
      return c(var2 / Math.max(1, var1), 18, 32);
   }

   private int U() {
      return Math.min(28, this.T() - 2);
   }

   private int[] V() {
      int var1 = (14) + (this.S().size() + 1) * this.T() + (18);
      var1 = Math.min(var1, this.ae);
      int[] var10000 = new int[4];
      var10000[0] = this.ab - 10 - 40;
      var10000[1] = this.ac + (this.ae - var1) / (2);
      var10000[2] = 40;
      var10000[3] = var1;
      return var10000;
   }

   private int[] W() {
      int[] var1 = this.V();
      int var2 = this.U();
      int[] var10000 = new int[2];
      var10000[0] = var1[0] + (40 - var2) / 2;
      var10000[1] = var1[1]
         + (7)
         + (this.T() - var2) / (2);
      return var10000;
   }

   private int X(int var1) {
      int var6 = 2041949271 * (-1190679067) / (5) + 31846748;
      switch (var6) {
         case 227654636:
         default:
            int[] var2 = this.V();
            int var3 = this.T();
            int var4 = this.S().size() - 2;
            int var5 = var2[1] + (7) + var3 + (4);
            if (var1 == 0) {
               var6 = 993486341;
               var6 = nz.fC(var6, -1028807852);
            } else {
               var6 = Math.max(
                     -1809570951 * 564587727 * (-394985957) * (1925851487),
                     981667615
                  )
                  ^ 729067030;
            }

            int var10000;
            switch (var6) {
               case 1778909475:
               default:
                  var10000 = var5;
                  var6 = 264935960;
                  var6 = nz.fD(var6, 978400588);
                  break;
               case 1778909476:
                  return 256;
               case 1778909477:
                  var10000 = var5 + 9 + var4 * var3;
                  var6 = 504427169 * (1961723595)
                     - 1050865556
                     - (-2105962689)
                     + (-208431705);
            }

            switch (var6) {
               case 2079638142:
                  PathManagerFactory.goalNavigator();
                  return 1000;
               case 2079638143:
               default:
                  return var10000;
            }
         case 227654637:
            return 256;
      }
   }

   private int[] Y(int var1) {
      int var7 = 1850803192;
      var7 = nz.ax(var7, -2105895685);
      int[] var2;
      int var3;
      int var4;
      int var6;
      switch (var7) {
         case -27971281:
         default:
            var2 = this.V();
            var3 = this.T();
            var4 = this.U();
            int var5 = this.S().size() - 2;
            var6 = var2[1] + 7 + var3 + 9 + var1 * var3;
            if (var1 >= var5) {
               var7 = -1547667563;
               var7 = nz.av(var7, -598459330);
            } else {
               var7 = Math.max(
                     (1600150545) * -978761697 * (681948537) + (82064642),
                     -1474722063
                  )
                  ^ 544653690;
            }
            break;
         case -27971280:
            sC.g();
            return ai.s(
               0,
               0,
               0,
               0,
               (boolean)(1),
               7,
               (boolean)((int)-1864597560L ^ true),
               0,
               2,
               (boolean)(0),
               0
            );
      }

      while (true) {
         switch (var7) {
            case -1917938590:
               qN.g(
                  2,
                  1000,
                  Double.longBitsToDouble(Long.parseUnsignedLong("7jgtq3bkn5ds9", 32) ^ 4162375105368995721L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1b37hrop9nuk6", 32) ^ -6166287853142934906L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3f60b55dhup6l", 32) ^ -595588778469399339L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("g49km00f1gs0", 32) ^ 581303757442171776L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ld45pht9o830", 32) ^ 3068224359423025248L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bqg27t76ijc87", 32) ^ -209056838201003769L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eb6i9s4ts5opq", 32) ^ -6505368430017584326L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ggj6ckmprj6n", 32) ^ -2904146224957502249L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("44m490i890acm", 32) ^ 169035638724635030L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dj5fjh5pk91fl", 32) ^ -7364243518987663883L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4sdifeieocm5h", 32) ^ 1040137401223502001L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ctu0eedla2qos", 32) ^ 8149279414599904028L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6sihfbj69i5ou", 32) ^ 5889071538356426526L)
               );
               gC.n(31);
            case -1917938588:
            default:
               var6 += 9;
               var7 = 1600150545;
               var7 = nz.aw(var7, 150601350);
               break;
            case -1917938589:
               int[] var10000 = new int[4];
               var10000[0] = var2[0]
                  + ((40) - var4) / 2;
               var10000[1] = var6 + (var3 - var4) / (2);
               var10000[2] = var4;
               var10000[3] = var4;
               return var10000;
         }
      }
   }

   public int[] Z(int var1) {
      int[] var2 = this.Y(var1);
      int[] var10000 = new int[2];
      var10000[0] = var2[0] + var2[2] / (2);
      var10000[1] = var2[1] + var2[3] / (2);
      return var10000;
   }

   private int aa() {
      return this.ab + 11;
   }

   private int ab() {
      return this.ab + this.ad - (11) - 4;
   }

   private int[] ac() {
      int var1 = this.aa();
      int[] var10000 = new int[4];
      var10000[0] = var1;
      var10000[1] = this.ac + 11;
      var10000[2] = Math.max(
         0, this.ad(0)[0] - (6) - var1
      );
      var10000[3] = 27;
      return var10000;
   }

   private int[] ad(int var1) {
      int[] var10000 = new int[4];
      var10000[0] = this.ab()
         - 27
         - (1 - var1) * 33;
      var10000[1] = this.ac + 11;
      var10000[2] = 27;
      var10000[3] = 27;
      return var10000;
   }

   private int ae() {
      return this.ac + (11) + 27 + 12;
   }

   private int[] af() {
      int var6 = (-142031265 + 1388956292 - (-437846282) + 216786988)
            * -848796425
         - (-1817669894);

      while (true) {
         switch (var6) {
            case -1835531483:
            default:
               int var1 = 4;
               String[] var2 = D;
               int var3 = var2.length;
               int var4 = 0;
               var6 = 208758437;
               var6 = nz.cL(var6, -331499717);

               while (true) {
                  switch (var6) {
                     case -624206970:
                        int[] var10000 = new int[4];
                        var10000[0] = this.ab() - var1;
                        var10000[1] = this.ae() - (3);
                        var10000[2] = var1;
                        var10000[3] = 20;
                        return var10000;
                     case -624206969:
                     default:
                        if (var4 < var3) {
                           var6 = Math.max(-308822533 * -889659039, -1545281456)
                                 * -272896201
                              ^ 1518399556;
                        } else {
                           var6 = (1040668746 - (578318033))
                                 / (16)
                              + (-357848981)
                              - 295254908;
                        }
                        break;
                     case -624206968:
                        return new int[0];
                     case -624206967:
                        String var5 = var2[var4];
                        var1 += UiFont.width(var5) + 14;
                        var4++;
                        var6 = 208758437;
                        var6 = nz.cM(var6, 1854644430);
                  }
               }
            case -1835531482:
               gZ.i();
               ly.H((boolean)(0), 1, Float.intBitsToFloat(0));
               var6 = -1077961271 * (-861752919) * 432063019 * 141841999
                  - (1892797846);
         }
      }
   }

   private int[] ag(int var1) {
      int var5 = -1733165008 + (-1487854047);
      switch (var5) {
         case 1073948240:
            return new int[0];
         case 1073948241:
         default:
            int[] var2 = this.af();
            int var3 = var2[0] + 2;
            int var4 = 0;
            var5 = -1949175633;
            var5 = nz.bq(var5, -1592710643);

            while (true) {
               switch (var5) {
                  case -1191771605:
                     sC.a();
                     pK.f(1, Float.intBitsToFloat(1065353216));
                     var5 = Math.max(-48119141, -116962329) / 9
                        ^ 895231551
                        ^ 1948612408;
                     break;
                  case -1191771604:
                  default:
                     if (var4 < var1) {
                        var5 = -2057405768;
                        var5 = nz.br(var5, 205758365);
                     } else {
                        var5 = (1180846060) + (-398459073) - 1974158590;
                     }
                     break;
                  case -1191771603:
                     int[] var10000 = new int[4];
                     var10000[0] = var3;
                     var10000[1] = var2[1] + (2);
                     var10000[2] = UiFont.width(D[var1]) + 14;
                     var10000[3] = var2[3] - 4;
                     return var10000;
                  case -1191771602:
                     var3 += UiFont.width(D[var4]) + (14);
                     var4++;
                     var5 = -1949175633;
                     var5 = nz.bs(var5, 567944339);
               }
            }
      }
   }

   private int ah() {
      return this.ae() + (20) + (8);
   }

   private int ai() {
      return this.ac + this.ae - (11);
   }

   private int aj() {
      int var1 = Math.max(112620901 / 10 / 8, 625160309)
         ^ 1475724652;

      int var10000;
      label20:
      while (true) {
         switch (var1) {
            case 1924592920:
               GrimCombatCoordinator.sentActionCount();
               bY.h(
                  8,
                  0,
                  8,
                  100,
                  (boolean)((int)1902945781L ^ true)
               );
               var1 = (288971319) * (64236399) / 8
                  - -409576790
                  + -1598962057;
               break;
            case 1924592921:
            default:
               if (this.ab() - this.aa() >= (300)) {
                  var1 = 1292037907;
                  var1 = nz.N(var1, -156698689);
               } else {
                  var1 = 1107127747;
                  var1 = nz.M(var1, -997365770);
               }
               break;
            case 1924592922:
               var10000 = 2;
               var1 = ((-1406391138) + -1516622552 ^ 34145645) - 1264408842;
               break label20;
            case 1924592923:
               var10000 = 1;
               var1 = (-1406391138 + -1516622552 ^ 34145645) - 1264408842;
               break label20;
         }
      }

      switch (var1) {
         case 141689760:
            rj.j(
               Double.longBitsToDouble(Long.parseUnsignedLong("2g06qascdbgqf", 32) ^ -7498253311958203569L),
               Double.longBitsToDouble(Long.parseUnsignedLong("44mpk5lgebek6", 32) ^ -163479591965050234L),
               Double.longBitsToDouble(Long.parseUnsignedLong("elg5k48bb2lt0", 32) ^ -6153689357322463328L),
               (boolean)(0),
               (boolean)(0),
               2
            );
            oY.u((boolean)((int)1559621359L ^ true), Double.longBitsToDouble(Long.parseUnsignedLong("3jlch5h865n2l", 32) ^ -446541168526566315L));
         case 141689761:
         default:
            return var10000;
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("בݑ\u0601ԟغ٧ڒվۣՅЉӬъؑݢх߯ٱգЕ❮ڃђܹуЅؽٮ", var10000, 0, 2, -1093300374);
      _s = var10000;
      B = _s[0];
      C = _s[1];
var10000 = new String[3];
      var10000[0] = "T\u1ea5t c\u1ea3";
      var10000[1] = "\u0110ang b\u1eadt";
      var10000[2] = "Y\u00eau th\u00edch";
      D = var10000;
      String[][] var1 = new String[5][];
      int var10002 = 0;
      String[] var10003 = new String[2];
      var10003[0] = "Chu\u1ed9t tr\u00e1i";
      var10003[1] = "b\u1eadt/t\u1eaft";
      var1[var10002] = var10003;
      var10002 = 1;
      var10003 = new String[2];
      var10003[0] = "Chu\u1ed9t ph\u1ea3i";
      var10003[1] = "m\u1edf c\u00e0i \u0111\u1eb7t";
      var1[var10002] = var10003;
      var10002 = 2;
      var10003 = new String[2];
      var10003[0] = "Chu\u1ed9t gi\u1eefa";
      var10003[1] = "y\u00eau th\u00edch";
      var1[var10002] = var10003;
      var10002 = 3;
      var10003 = new String[2];
      var10003[0] = "Ctrl F";
      var10003[1] = "t\u00ecm";
      var1[var10002] = var10003;
      var10002 = 4;
      var10003 = new String[2];
      var10003[0] = "Esc";
      var10003[1] = "\u0111\u00f3ng";
      var1[var10002] = var10003;
      E = var1;
   }

}
