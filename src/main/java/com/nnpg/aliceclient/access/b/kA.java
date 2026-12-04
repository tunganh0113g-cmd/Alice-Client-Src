package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.event.events.DoAttackEvent;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.screens.ModuleScreen;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.theme.GuiThemes;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public final class kA extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int a = -1879048192;
   private static final int b = 3;
   private static final int c = 8;
   private static final int d = 220;
   private static final int e = 6;
   private static final int f = 4;
   private static final int g = 6;
   private static final long h = 120000000L;
   private static final float i = 0.1F;
   private static final String j;
   private static final int k = 8;
   private static final String l;
   private static final String m;
   private static final String n;
   private static final String[] o;
   private static final int p = GuiSettings.Theme.Classic.ordinal();
   private static final int q = 58;
   private static final int r = 20;
   private static final String s;
   private static final String t;
   private static final String u;
   private final Modules v;
   private final GuiTheme w;
   private final GuiSettings x;
   private final kQ y;
   private final long z = System.nanoTime();
   private final List<iH> A = new ArrayList<>();
   private final List<iH> B = new ArrayList<>();
   private final WTextBox C;
   private String D = "";
   private iH E;
   private int F;
   private int G;
public kA(Modules var1, GuiTheme var2) {
      this(var1, var2, GuiSettings.get(), kQ.a());
   }

   public kA(Modules var1, GuiTheme var2, GuiSettings var3, kQ var4) {
      super(Text.literal("ALICE"));
      this.v = Objects.requireNonNull(var1, "modules");
      this.w = Objects.requireNonNull(var2, "theme");
      this.x = Objects.requireNonNull(var3, "guiSettings");
      this.y = Objects.requireNonNull(var4, "config");
      this.C = new WTextBox(() -> this.D, var1x -> {
         this.D = var1x;
         return (boolean)(1);
      }, (boolean)((int)-627530081L ^ true), "Search\u2026");
      String var5 = var3.state.classicQuery;
      this.D = var5 == null ? "" : var5;
   }

   public void init() {
      int var4 = Math.max(1705985440, 1496242677) ^ -1792870268;

      while (true) {
         switch (var4) {
            case -259146460:
            default:
               Iterator var1 = this.v.getCategories().iterator();
               var4 = 1831615277;
               var4 = rt.aE(var4, -2016449427);

               label49:
               while (true) {
                  Category var2;
                  switch (var4) {
                     case 174610383:
                     default:
                        if (var1.hasNext()) {
                           var4 = Math.max(
                                 (514214151) - (-1763816256) - 2102900417,
                                 2064564772
                              )
                              + -1889954387;
                        } else {
                           var4 = (
                                    (1324822973) / 13
                                       ^ -1559956267
                                       ^ 561470552
                                 )
                                 * 184069193
                              ^ 1806455324;
                        }
                        continue;
                     case 174610384:
                        throw null;
                     case 174610385:
                        var2 = (Category)var1.next();
                        if (this.u(var2) == null) {
                           var4 = Math.max(
                                 Math.max(-2035926185 ^ 1234678147, -1844259626)
                                    * (959863507),
                                 -895488632
                              )
                              - (1098528954);
                        } else {
                           var4 = (857007142 - -803536747)
                                 / 15
                              ^ -1883470462;
                        }
                        break;
                     case 174610386:
                        Map var5 = this.a();
                        this.y.b().d(var5.keySet());
                        this.y.b().l(this.width, this.height);
                        if (this.y.b().e()) {
                           var4 = 641793231;
                           var4 = rt.aH(var4, -1655121532);
                        } else {
                           var4 = -607003638 - (1377715789) + -1195549451;
                        }

                        while (true) {
                           switch (var4) {
                              case 1114698416:
                                 DoAttackEvent.get();
                                 ol.k(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1qfp6207bk102", 32) ^ 2107445001041085442L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5f0159n3csios", 32) ^ -1702319643167929572L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("bpv28kbbng4jr", 32) ^ -9003741690783591813L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f94ao0kd45icd", 32) ^ 5431719404524194189L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("8vigrh3o37fj0", 32) ^ -3473933887603491232L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5ire8h1707r5c", 32) ^ 1832341111159647404L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("20d62vp9q0h8b", 32) ^ 6932380124010530059L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6kbqt26933se0", 32) ^ -3035605293775851072L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("e14rgdbvkjgof", 32) ^ -6876028601212746993L),
                                    2
                                 );
                                 return;
                              case 1114698417:
                                 return;
                              case 1114698418:
                                 this.y.b().m(var5, this.width, this.height);
                                 var4 = 1728873817;
                                 var4 = rt.aI(var4, 2136937355);
                                 break;
                              case 1114698419:
                              default:
                                 this.b(var5);
                                 var4 = Math.max(1728873817, 1102261785)
                                    + -955974649
                                    + (341799249);
                           }
                        }
                  }

                  while (true) {
                     switch (var4) {
                        case -1994017587:
                           iO.m(
                              Double.longBitsToDouble(Long.parseUnsignedLong("2eprfusn0n2ii", 32) ^ -7455867550668453294L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("t4l03h7kcfv9", 32) ^ 5671896824169250793L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("4mv18nsghfkrj", 32) ^ -8403672103314271373L)
                           );
                           return;
                        case -1994017586:
                        default:
                           iH var3 = new iH(var2);
                           var3.f(this.x.state.classicScroll.getOrDefault(var3.b(), 0));
                           this.A.add(var3);
                           var4 = 206372542;
                           var4 = rt.aF(var4, 307442678);
                           break;
                        case -1994017585:
                           var4 = 1831615277;
                           var4 = rt.aG(var4, -844516643);
                           continue label49;
                     }
                  }
               }
            case -259146459:
               gC.a();
               dM.a();
               var4 = ((-2080405079 + (-1816398240)) / 11 ^ -662782947)
                  - (1999097065);
         }
      }
   }

   private Map<String, Integer> a() {
      int var7 = 999043399 / (5) ^ 283013013;
      switch (var7) {
         case 456571186:
         default:
            LinkedHashMap var1 = new LinkedHashMap();
            int var2 = this.A.size();
            int[] var3 = new int[var2];
            int var4 = 0;
            var7 = 79639080;
            var7 = rt.ba(var7, -1781923401);

            while (true) {
               switch (var7) {
                  case 121948055:
                     return null;
                  case 121948056:
                  default:
                     if (var4 < var2) {
                        var7 = 1910529600;
                        var7 = rt.bc(var7, -1866837762);
                     } else {
                        var7 = 1662724021;
                        var7 = rt.bb(var7, 187575516);
                     }
                     break;
                  case 121948057:
                     var3[var4] = this.v.getGroup(this.A.get(var4).a()).size();
                     var4++;
                     var7 = 79639080;
                     var7 = rt.bd(var7, 1514360936);
                     break;
                  case 121948058:
                     int[] var8 = gT.q(var3, this.w.rowHeight());
                     int var5 = 0;
                     var7 = 2108870396
                           / 14
                           * (-1444386639)
                           * 1066604669
                           * -1834819815
                        + (1975385298);

                     while (true) {
                        switch (var7) {
                           case -1378682963:
                           default:
                              if (var5 < var2) {
                                 var7 = (-1101240945) * -68965901 + (-1169806861);
                              } else {
                                 var7 = Math.max(
                                       Math.max(
                                          739625557 / (15) - 294872967,
                                          1638464055
                                       ),
                                       -228502623
                                    )
                                    ^ -864416359;
                              }
                              break;
                           case -1378682962:
                              return var1;
                           case -1378682961:
                              return null;
                           case -1378682960:
                              iH var6 = this.A.get(var5);
                              var1.put(var6.b(), var8[var5]);
                              var5++;
                              var7 = 2108870396;
                              var7 = rt.be(var7, -156548725);
                        }
                     }
               }
            }
         case 456571187:
            AutoReconnectBridge.reconnect();
            return null;
      }
   }

   private void b(Map<String, Integer> var1) {
      int var7 = -2097227875;
      var7 = rt.i(var7, 796239390);
      switch (var7) {
         case 889203343:
            throw null;
         case 889203344:
         default:
            ArrayList var2 = new ArrayList();
            this.y.b().b().forEach((var1x, var2x) -> {
               if (var2x.c()) {
                  var2.add(var1x);
               }
            });
            LinkedHashMap var3 = new LinkedHashMap(var1);
            Iterator var4 = var2.iterator();
            var7 = Math.max(-1902861492 + (1677386072), 625092324) - (-721418915);

            label49:
            while (true) {
               hd var6;
               switch (var7) {
                  case 1346511239:
                  default:
                     if (var4.hasNext()) {
                        var7 = -831120586;
                        var7 = rt.a(var7, -1759943912);
                     } else {
                        var7 = (1620481884) * (1615361037) ^ 1717141024;
                     }
                     continue;
                  case 1346511240:
                     if (var4.hasNext()) {
                        var7 = -255442355;
                        var7 = rt.e(var7, -534564673);
                     } else {
                        var7 = -1627956649;
                        var7 = rt.d(var7, 151521154);
                     }
                     continue;
                  case 1346511241:
                     return;
                  case 1346511242:
                     String var8 = (String)var4.next();
                     var6 = this.y.b().a(var8);
                     if (var6 != null) {
                        var7 = -674898239;
                        var7 = rt.f(var7, 1505369566);
                     } else {
                        var7 = 1665783786 * (-48645245) ^ -1099820601;
                     }
                     break;
                  case 1346511243:
                     String var5 = (String)var4.next();
                     var3.computeIfPresent(var5, (var0, var1x) -> 25);
                     var7 = -1902861492;
                     var7 = rt.b(var7, -88784027);
                     continue;
                  case 1346511244:
                     this.y.b().i();
                     this.y.b().m(var3, this.width, this.height);
                     var4 = var2.iterator();
                     var7 = 1200542054;
                     var7 = rt.c(var7, -1918413722);
                     continue;
                  case 1346511245:
                     throw null;
               }

               while (true) {
                  switch (var7) {
                     case -1456899209:
                        kF.k(3, -7, -1);
                        cb.a(Double.longBitsToDouble(Long.parseUnsignedLong("9d64mlmdfeap0", 32) ^ -7595155099186943200L));
                     case -1456899206:
                        var6.d();
                        var7 = (1665783786) * (-48645245) ^ -1099820601;
                        break;
                     case -1456899208:
                     default:
                        if (!var6.c()) {
                           var7 = 924303289;
                           var7 = rt.g(var7, 1661798238);
                        } else {
                           var7 = 1665783786 * (-48645245) ^ -1099820601;
                        }
                        break;
                     case -1456899207:
                        var7 = 1200542054;
                        var7 = rt.h(var7, 937858178);
                        continue label49;
                  }
               }
            }
      }
   }

   public boolean shouldPause() {
      return (boolean)((int)1286858953L ^ true);
   }

   public void removed() {
      int var3 = -1946075241 * -357558789 - (597258998) + 1547915951;
      switch (var3) {
         case 1441438662:
         default:
            this.C.unfocus();
            this.E = null;
            this.x.state.classicQuery = this.D;
            Iterator var1 = this.A.iterator();
            var3 = 1767623517;
            var3 = rt.aK(var3, 1251890967);

            label37:
            while (true) {
               iH var2;
               switch (var3) {
                  case -1901670649:
                     var2 = (iH)var1.next();
                     if (var2.e() > 0) {
                        var3 = -1082668657;
                        var3 = rt.aM(var3, -1626598752);
                     } else {
                        var3 = -1699114002;
                        var3 = rt.aL(var3, -1281834866);
                     }
                     break;
                  case -1901670648:
                     vE.p(256, 1, 100);
                  case -1901670650:
                  default:
                     if (var1.hasNext()) {
                        var3 = ((1532669033) * -1112562483 ^ 689381028)
                           + -689601450;
                     } else {
                        var3 = 359805106 * -354628843 / 11
                           ^ 1914686557;
                     }
                     continue;
                  case -1901670647:
                     return;
               }

               while (true) {
                  switch (var3) {
                     case 738936424:
                        ow.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("bllmk36a09gmf", 32) ^ -371876712888876337L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fp8fpk7vujv7r", 32) ^ 4850932747833310459L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ajbc3d75u1215", 32) ^ -1618618100647688155L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6qer8970no9no", 32) ^ 3259313421320726264L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1og3h2gl3rulq", 32) ^ -6651692318204233030L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3ie7empmm168g", 32) ^ 8721483145689471248L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("an5oq6lbk9blm", 32) ^ -1455196813194383690L),
                           (boolean)(0),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3rt7jtkteurd6", 32) ^ 9056162625933503910L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("53jgv6nrc0kg8", 32) ^ 7943821109361660424L),
                           (boolean)(0)
                        );
                        return;
                     case 738936425:
                        var3 = (
                              1767623517 - (-1346675279) + 1639632305 - -1251927544
                                 ^ -216690311
                           )
                           + -138993958;
                        continue label37;
                     case 738936426:
                        this.x.state.classicScroll.remove(var2.b());
                        var3 = (863901623) / 13 + (672482454);
                        break;
                     case 738936427:
                     default:
                        this.x.state.classicScroll.put(var2.b(), var2.e());
                        var3 = (863901623) / (13) + (672482454);
                  }
               }
            }
         case 1441438663:
            throw null;
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var11 = -1443820801 - 1453577445 ^ -645286;
      switch (var11) {
         case -1397026496:
         default:
            float var5 = this.c();
            context.fill(
               0, 0, this.width, this.height, GuiDraw.fade(-1879048192, var5)
            );
            this.g(context, mouseX, mouseY);
            this.B.clear();
            Comparator var6 = nM.q(this.x.sort.get());
            Iterator var7 = this.A.iterator();
            var11 = Math.max((1227197010) / 5, -575499879)
               + -1940008793
               + 1138578728
               + (-352032750);

            label74:
            while (true) {
               iH var8;
               hd var9;
               List var10;
               label69:
               switch (var11) {
                  case -908023418:
                     throw null;
                  case -908023417:
                     var8 = (iH)var7.next();
                     var8.r(context, this.w, mouseX, mouseY, var5);
                     var11 = ((293587189) + (-462041170) ^ -787389151) * 615736825
                        + -333890245
                        - (-421695197);
                     continue;
                  case -908023416:
                     var8 = (iH)var7.next();
                     var9 = this.v(var8);
                     if (var9 == null) {
                        var11 = 1996681391;
                        var11 = rt.bi(var11, 640105068);
                     } else {
                        var11 = 1634758715;
                        var11 = rt.bh(var11, 1424118644);
                     }

                     switch (var11) {
                        case -1858909835:
                           var10 = iH.C(this.v.getGroup(var8.a()), this.D, var6);
                           if (!this.D.isBlank()) {
                              var11 = -1828420671 / 7 + 1012573549;
                           } else {
                              var11 = 215748577;
                              var11 = rt.bj(var11, -451791610);
                           }
                           break label69;
                        case -1858909834:
                           throw null;
                        case -1858909833:
                        default:
                           var11 = Math.max(1227197010 / 5, -575499879)
                              + -1940008793
                              + 1138578728
                              + (-352032750);
                           continue;
                     }
                  case -908023415:
                     this.d(context, mouseX, mouseY);
                     String var12 = this.j(mouseX, mouseY);
                     if (var12 != null) {
                        var11 = -329386563;
                        var11 = rt.bp(var11, -335613851);
                     } else {
                        var11 = -2021935306;
                        var11 = rt.bo(var11, 995663321);
                     }

                     while (true) {
                        switch (var11) {
                           case -1669855841:
                              return;
                           case -1669855840:
                              fH.s(
                                 -1,
                                 2,
                                 12063,
                                 1,
                                 31,
                                 2,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("a2tb61bg6j7h0", 32) ^ -7024095846913696224L)
                              );
                              gc.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("6lb52dahiect3", 32) ^ 6150969769968743331L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("e43ftvu8p1rca", 32) ^ -2450523348118999670L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8h44r6n4q3jm0", 32) ^ -3978478140486725952L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("ceg940oe88oe1", 32) ^ -8700633396436246079L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("j447hf1rd4h", 32) ^ 4633223511469307025L)
                              );
                              return;
                           case -1669855839:
                           default:
                              GuiDraw.tooltip(context, var12, mouseX, mouseY, this.width, this.height, this.w);
                              var11 = -2021935306 + 1930723631 + -1578644166;
                        }
                     }
                  case -908023414:
                     if (var7.hasNext()) {
                        var11 = 1764386296;
                        var11 = rt.bn(var11, 682413549);
                     } else {
                        var11 = Math.max(Math.max(813697275, 1025949830), 1215590528)
                           + (-2123613943);
                     }
                     continue;
                  case -908023413:
                  default:
                     if (var7.hasNext()) {
                        var11 = -1113319224;
                        var11 = rt.bg(var11, -970001101);
                     } else {
                        var11 = (
                                 (-1188165736 / (9) ^ -1059034400)
                                    - 1212545312
                              )
                              * -1620295199
                           + 1051227355;
                     }
                     continue;
                  case -908023412:
                     var7 = this.B.iterator();
                     var11 = ((293587189) + -462041170 ^ -787389151)
                           * (615736825)
                        + (-333890245)
                        - (-421695197);
                     continue;
               }

               while (true) {
                  switch (var11) {
                     case 751370594:
                        var8.j(var9, var10, this.w.rowHeight(), this.height, this.y.b().o(var9, this.height));
                        this.B.add(var8);
                        var11 = 1227197010;
                        var11 = rt.bm(var11, 1750964422);
                        continue label74;
                     case 751370595:
                        var11 = 1227197010;
                        var11 = rt.bl(var11, -197604854);
                        continue label74;
                     case 751370596:
                     default:
                        if (var10.isEmpty()) {
                           var11 = 1868580489;
                           var11 = rt.bk(var11, -1859991244);
                        } else {
                           var11 = 215748577 + (-357741464) - (-893363481);
                        }
                        break;
                     case 751370597:
                        Keybind.fromKey(0);
                        var11 = -699655437;
                        var11 = rt.bf(var11, -310682823);
                  }
               }
            }
         case -1397026495:
            throw null;
      }
   }

   private float c() {
      return gT.c(System.nanoTime() - this.z);
   }

   private void d(DrawContext var1, int var2, int var3) {
      int var4;
      int var5;
      int[] var11;
      int var12;
      int var13;
      int var14;
      int var15;
      int var16;
      int var17;
      int var29;
      int var10000;
      var29 = 1202815119;
      var29 = rt.aY(var29, 469339265);
      label48:
      switch (var29) {
         case 1027576586:
         default:
            var4 = 32;
            var1.fill(0, 0, this.width, var4, this.w.titleBar());
            var1.fill(0, var4 - 1, this.width, var4, this.w.border());
            var5 = (var4 - UiFont.lineHeight()) / (2);
            int var6 = UiFont.width("ALICE", (boolean)((int)-1009854948L ^ true));
            int var7 = UiFont.width("000 active");
            int[] var8 = q();
            int var9 = UiFont.width("Search\u2026");
            int var10 = GuiDraw.keycapWidth("Ctrl F");
            var11 = gT.e(this.width, var6, var7, var8, var9, var10, this.D.isEmpty(), this.C.isFocused());
            var12 = var11[1];
            var13 = var11[3];
            var14 = var11[4];
            var15 = var11[7];
            var16 = var11[8];
            var17 = var11[9];
            if (var11[10] != 0) {
               var29 = (-905368700) / (14) / (9) - (-1498551099);
            } else {
               var29 = Math.max(
                        ((-1223668874) - (-695232269)) / 10, -1607256129
                     )
                     * -1673635769
                  + (796787159);
            }

            switch (var29) {
               case 1491365634:
               default:
                  var10000 = 1;
                  var29 = (((1288870235) * (2076874507) ^ -2042944965) + 1976111871)
                        * -727822971
                     - (-879830738);
                  break label48;
               case 1491365635:
                  var10000 = 0;
                  var29 = (((1288870235) * 2076874507 ^ -2042944965) + 1976111871)
                        * (-727822971)
                     - -879830738;
                  break label48;
               case 1491365636:
                  ai.j(
                     3,
                     -5,
                     255,
                     4,
                     0
                  );
                  return;
            }
         case 1027576587:
            Keybind.fromButton(127);
            return;
      }

      while (true) {
         switch (var29) {
            case 696235110:
               jU.c(
                  Float.intBitsToFloat(1092616192),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1096810496)
               );
               qi.values();
               var29 = -234170079;
               var29 = rt.aR(var29, -994188372);
               break;
            case 696235111:
            default:
               int var18 = var10000;
               int var19 = var11[11];
               int var20 = var11[12];
               int var21 = var11[13];
               int var22 = (var4 - 20) / (2);
               GuiDraw.roundedRect(
                  var1,
                  6,
                  var22,
                  20,
                  20,
                  6,
                  GuiDraw.mix(this.w.surface(), this.w.accent(), Float.intBitsToFloat(1042536202))
               );
               GuiDraw.brandMark(var1, 11, var22 + (5), this.w.accent());
               UiFont.draw(
                  var1,
                  "ALICE",
                  32,
                  var5,
                  this.w.text(),
                  (boolean)((int)1847658276L ^ true),
                  (boolean)(1)
               );
               int var23 = 0;
               Iterator var24 = this.v.getAll().iterator();
               var29 = Math.max(1194350940 ^ -436838999, -392323320)
                  + (479837636)
                  + 392018730;

               label66:
               while (true) {
                  switch (var29) {
                     case 479533046:
                     default:
                        if (var24.hasNext()) {
                           var29 = -1813199583;
                           var29 = rt.aT(var29, -1274325250);
                        } else {
                           var29 = -1477504299;
                           var29 = rt.aS(var29, 1027550151);
                        }
                        continue;
                     case 479533047:
                        UiFont.draw(var1, var23 + " active", var12, var5, this.w.textMuted(), (boolean)((int)-1696853014L ^ true));
                        this.e(var1, var13, 3, var14, var2, var3);
                        this.C.setBounds(var15, var16, var17, var14);
                        this.C.render(var1, var2, var3, this.w);
                        if (var18 != 0) {
                           var29 = 202884676;
                           var29 = rt.aW(var29, -481413155);
                        } else {
                           var29 = 1079432894;
                           var29 = rt.aV(var29, -1988357231);
                        }
                        continue;
                     case 479533048:
                        throw null;
                     case 479533049:
                        GuiDraw.keycap(var1, "Ctrl F", var19, var20, var21, this.w, Float.intBitsToFloat(1065353216));
                        var29 = 1079432894;
                        var29 = rt.aX(var29, 273068529);
                        continue;
                     case 479533050:
                        Module var25 = (Module)var24.next();
                        if (var25.isActive()) {
                           var29 = Math.max((910240194) * (-1773605671), -390770949)
                              - -1644533724;
                        } else {
                           var29 = (
                                 Math.max(Math.max(-1136305754, 1081254021), -1575860193) - 2108843447
                                    ^ -1051118169
                              )
                              + -659044890;
                        }
                        break;
                     case 479533051:
                        return;
                  }

                  while (true) {
                     switch (var29) {
                        case -598682290:
                        default:
                           var23++;
                           var29 = -1136305754;
                           var29 = rt.aU(var29, 893653811);
                           break;
                        case -598682289:
                           var29 = Math.max(1194350940 ^ -436838999, -392323320)
                              + (479837636)
                              + 392018730;
                           continue label66;
                        case -598682288:
                           throw null;
                     }
                  }
               }
         }
      }
   }

   private void e(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      int var16 = Math.max(
            Math.max(11029721 * -1230368025, -371048708), 913597389
         )
         + (419434958);
      switch (var16) {
         case 1333032346:
            FluidWork.configure((boolean)(1), (boolean)(0), (boolean)(0));
         case 1333032347:
         default:
            int var7 = this.w.controlRadius();
            int var8 = Math.max(0, var7 - 1);
            int var9 = p();
            GuiDraw.roundedRect(var1, var2, var3, var9, var4, var7, this.w.surface());
            GuiDraw.roundedBorder(var1, var2, var3, var9, var4, var7, this.w.border());
            int var10 = var3 + (var4 - UiFont.lineHeight()) / 2;
            int var11 = this.r(var5, var6);
            int var12 = var2;
            int var13 = 0;
            var16 = -1805589358 / 16 * (236983969) - 589291225
               ^ -1220968758
               ^ 268979099;

            label57:
            while (true) {
               int var14;
               switch (var16) {
                  case -614970146:
                     return;
                  case -614970145:
                     bt.a();
                     return;
                  case -614970144:
                  default:
                     if (var13 < o.length) {
                        var16 = -740477754 / (4)
                           + 1125172009
                           + 593890665
                           + 2146053917;
                     } else {
                        var16 = -1830896017;
                        var16 = rt.aj(var16, 2053306657);
                     }
                     continue;
                  case -614970143:
                     var14 = o(var13);
                     if (var13 == p) {
                        var16 = -405379567;
                        var16 = rt.ak(var16, 28293960);
                     } else {
                        var16 = Math.max(1308691403, 435403649) / 15
                           ^ 38325698;
                     }
               }

               while (true) {
                  int var10000;
                  switch (var16) {
                     case 125536459:
                        throw null;
                     case 125536460:
                        if (var13 == var11) {
                           var16 = 662985167;
                           var16 = rt.ap(var16, -1784960954);
                        } else {
                           var16 = 1321221502;
                           var16 = rt.ao(var16, -365795277);
                        }
                        continue;
                     case 125536461:
                     default:
                        GuiDraw.roundedRect(
                           var1,
                           var12 + 1,
                           var3 + 1,
                           var14 - (2),
                           var4 - 2,
                           var8,
                           GuiDraw.mix(this.w.surface(), this.w.text(), Float.intBitsToFloat(1036831949))
                        );
                        var16 = Math.max(-974735771, -87156391) - (-212692855);
                        continue;
                     case 125536462:
                        GuiDraw.roundedRect(
                           var1,
                           var12 + 1,
                           var3 + 1,
                           var14 - 2,
                           var4 - (2),
                           var8,
                           this.w.rowHover()
                        );
                        var16 = Math.max(-974735771, -87156391) - -212692855;
                        continue;
                     case 125536463:
                        if (var13 == var11) {
                           var16 = -1367634985;
                           var16 = rt.am(var16, -39353969);
                        } else {
                           var16 = -974735771;
                           var16 = rt.al(var16, -1935128028);
                        }
                        continue;
                     case 125536464:
                        if (var13 != p) {
                           var16 = 235712388;
                           var16 = rt.an(var16, -486110641);
                        } else {
                           var16 = (662985167) - -577227333 + -380382010 + -734294024;
                        }
                        continue;
                     case 125536465:
                        var10000 = this.w.textMuted();
                        var16 = -1615405783;
                        var16 = rt.aq(var16, 1671636318);
                        break;
                     case 125536466:
                        var10000 = this.w.text();
                        var16 = 562711665 - (-628947377);
                  }

                  switch (var16) {
                     case 1191659041:
                        return;
                     case 1191659042:
                     default:
                        int var15 = var10000;
                        this.f(var1, o[var13], var12, var14, var10, var15, (boolean)(0));
                        var12 += var14;
                        var13++;
                        var16 = -1805589358;
                        var16 = rt.ar(var16, 1408887286);
                        continue label57;
                  }
               }
            }
      }
   }

   private void f(DrawContext var1, String var2, int var3, int var4, int var5, int var6, boolean var7) {
      UiFont.draw(
         var1, var2, var3 + (var4 - UiFont.width(var2, var7)) / (2), var5, var6, (boolean)(0), var7
      );
   }

   private void g(DrawContext var1, int var2, int var3) {
      int var18 = -1898257539 / 14 ^ 2146073609;

      while (true) {
         switch (var18) {
            case -2013172663:
            default:
               int var4 = gT.m(this.width);
               String var5 = GuiDraw.ellipsize("Drag header: move \u00b7 Right-click header: fold \u00b7 Click module: toggle", var4);
               int var6 = UiFont.width(var5);
               int[] var7 = gT.i(this.width, this.height, var6, var2, var3);
               int var8 = var7[0];
               int var9 = var7[1];
               int var10 = var7[2];
               int var11 = var7[3];
               if (var7[4] != 0) {
                  var18 = -526673851;
                  var18 = rt.k(var18, 1710927155);
               } else {
                  var18 = 959842057;
                  var18 = rt.j(var18, 1899889465);
               }

               int var10000;
               switch (var18) {
                  case -1354690601:
                     jn.I(
                        Long.parseUnsignedLong("5987qq5lppnst", 32) ^ -6098149672820203421L,
                        Long.parseUnsignedLong("i6rpqua8bebf", 32) ^ -656252137529260387L,
                        Long.parseUnsignedLong("b3ge2p56qti8t", 32) ^ -5638011088643634443L,
                        Long.parseUnsignedLong("1tqkp7jvld3q8", 32) ^ 2227761452949081924L
                     );
                     eD.a();
                  case -1354690599:
                  default:
                     var10000 = 1;
                     var18 = ((-1331036951) - (-1316729373)) * (1994702949)
                        - 943167241
                        + (1503091259);
                     break;
                  case -1354690600:
                     var10000 = 0;
                     var18 = -1331036951;
                     var18 = rt.l(var18, -2105147513);
               }

               switch (var18) {
                  case -1277538161:
                     throw null;
                  case -1277538160:
                  default:
                     int var12 = var10000;
                     int var13 = var7[6];
                     int var14 = var7[7];
                     int var15 = var7[8];
                     int var16 = var7[9];
                     GuiDraw.roundedRect(
                        var1,
                        var13,
                        var14,
                        var15,
                        var16,
                        var16 / (2),
                        GuiDraw.fade(this.w.titleBar(), Float.intBitsToFloat(1062836634))
                     );
                     int var17 = var14 + (var16 - UiFont.lineHeight()) / (2);
                     UiFont.draw(var1, var5, var13 + 6, var17, this.w.textMuted(), (boolean)((int)1421682939L ^ true));
                     int var10005 = this.w.controlRadius();
                     if (var12 != 0) {
                        var18 = (2039485935 ^ 15012988 ^ 1731723664)
                              * 59849803
                              * -460292583
                           + 1481702712;
                     } else {
                        var18 = 1238920246;
                        var18 = rt.m(var18, 604275456);
                     }

                     int var10006;
                     switch (var18) {
                        case 1969972527:
                           throw null;
                        case 1969972528:
                           var10006 = this.w.surface();
                           var18 = -1790829157;
                           var18 = rt.o(var18, -767022095);
                           break;
                        case 1969972529:
                        default:
                           var10006 = GuiDraw.mix(this.w.surface(), this.w.text(), Float.intBitsToFloat(1036831949));
                           var18 = -1790829157;
                           var18 = rt.n(var18, -335771353);
                     }

                     switch (var18) {
                        case 1589444132:
                           uJ.d(
                              0,
                              1,
                              -1,
                              10,
                              0,
                              -5
                           );
                           return;
                        case 1589444133:
                        default:
                           GuiDraw.roundedRect(var1, var8, var9, var10, var11, var10005, var10006);
                           GuiDraw.roundedBorder(var1, var8, var9, var10, var11, this.w.controlRadius(), this.w.border());
                           this.f(var1, "Arrange", var8, var10, var17, this.w.text(), (boolean)(0));
                           return;
                     }
               }
            case -2013172662:
               I.values();
               com.nnpg.aliceclient.access.b.G.o(-1);
               var18 = Math.max(
                        Math.max(2068740174, -158342809) / (5), 1502743069
                     )
                     * 1924695133
                  + -1897260990;
         }
      }
   }

   private int[] h() {
      return gT.k(this.width, this.height);
   }

   private static boolean i(double var0, double var2, int[] var4) {
      return gT.l(
         var0,
         var2,
         var4[0],
         var4[1],
         var4[2],
         var4[3]
      );
   }

   private String j(double var1, double var3) {
      int var11 = (1178611482 - (93518695)) / (7)
            + 73786052
            + (-588816805)
         ^ -668741184;

      while (true) {
         switch (var11) {
            case 849952870:
            default:
               int[] var5 = gT.i(this.width, this.height, 0, var1, var3);
               if (var5[10] == 1) {
                  var11 = 1044845061;
                  var11 = rt.bz(var11, 2004384452);
               } else {
                  var11 = -80699285 - (-418211259);
               }

               while (true) {
                  switch (var11) {
                     case 337511973:
                        my.v(
                           1,
                           1,
                           256,
                           0,
                           1000,
                           -2,
                           3
                        );
                     case 337511974:
                        if (var5[10] == (2)) {
                           var11 = (-475193496) - (1274999829) + 2087705302;
                        } else {
                           var11 = 618277305;
                           var11 = rt.bA(var11, 31281882);
                        }
                        break;
                     case 337511975:
                     default:
                        return "Arrange panels to fit this window. Keeps folded panels folded.";
                     case 337511976:
                        int var6 = this.B.size() - 1;
                        var11 = Math.max(-938563609, -1583986719) * (-1141012511)
                           + -396884719;

                        label98:
                        while (true) {
                           iH var7;
                           switch (var11) {
                              case 604989463:
                                 ey.y(
                                    -1,
                                    -8,
                                    2,
                                    -1
                                 );
                                 gT.l(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("evmqd7op8hpuq", 32) ^ 5781299476191307738L),
                                    2.0,
                                    1,
                                    -8,
                                    -1,
                                    -1
                                 );
                              case 604989465:
                                 return null;
                              case 604989464:
                              default:
                                 if (var6 >= 0) {
                                    var11 = Math.max(-755764470, 109171868)
                                       + (120867955)
                                       + (-413216438)
                                       + (788166081);
                                 } else {
                                    var11 = Math.max(374737187 + (454642941), 1981981070)
                                       + -1376991605;
                                 }
                                 continue;
                              case 604989466:
                                 var7 = this.B.get(var6);
                                 if (!var7.o(var1, var3)) {
                                    var11 = Math.max(-1924058125, -1977729438)
                                          * (160669177)
                                          * (-697160133)
                                       ^ -81105564
                                       ^ 1278596106;
                                 } else {
                                    var11 = (-1004134944 + 528263049 - (-1468621584)) / (11)
                                       - 1499814872
                                       - (985083267);
                                 }
                           }

                           while (true) {
                              switch (var11) {
                                 case 1900319124:
                                    Module var8 = var7.p(var1, var3);
                                    if (var8 == null) {
                                       var11 = 490598720;
                                       var11 = rt.bD(var11, 1924739982);
                                    } else {
                                       var11 = 1511876457;
                                       var11 = rt.bC(var11, -232475773);
                                    }

                                    while (true) {
                                       switch (var11) {
                                          case -1947410300:
                                             String var9 = var7.h(var8);
                                             String var10 = var8.description;
                                             if (var9 == null) {
                                                var11 = Math.max(
                                                         (-278687301) / 8 / (9),
                                                         -531599441
                                                      )
                                                      * -24252143
                                                   ^ 347454640;
                                             } else {
                                                var11 = Math.max(1468605737, -1838798050)
                                                      * -992871219
                                                   - -372706325
                                                   - (-924737287);
                                             }

                                             String var10000;
                                             label85:
                                             while (true) {
                                                switch (var11) {
                                                   case 557156590:
                                                      pc.c(
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("e8bi0j1bkmrm", 32) ^ -5129193135825855626L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("20svp4kdoi8qt", 32) ^ 6950172587733885789L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("52bcvsf32m382", 32) ^ 1237821273227857154L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("atnfhdek3el7k", 32) ^ -1259616551070903052L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("1b75m5ptv2qdb", 32) ^ 6176887199702804907L),
                                                         Double.longBitsToDouble(Long.parseUnsignedLong("7l85pt12nts7h", 32) ^ 4994696394003378417L),
                                                         Float.intBitsToFloat(-1090519040),
                                                         Float.intBitsToFloat(1065353216)
                                                      );
                                                      var11 = (
                                                               (1380611725) * (-994119443)
                                                                  - (-1562158770)
                                                            )
                                                            / (3)
                                                         - 1358424673;
                                                      break;
                                                   case 557156591:
                                                      var10000 = null;
                                                      var11 = 13321381;
                                                      var11 = rt.bF(var11, -876296230);
                                                      break label85;
                                                   case 557156592:
                                                   default:
                                                      if (var10.isEmpty()) {
                                                         var11 = -918031944;
                                                         var11 = rt.bE(var11, -176521792);
                                                      } else {
                                                         var11 = Math.max(-1206259336, -581730970)
                                                               - (1560696912)
                                                            ^ 372517482
                                                            ^ -1219721336;
                                                      }
                                                      break;
                                                   case 557156593:
                                                      if (var10.isEmpty()) {
                                                         var11 = Math.max(1944576610, 1848941178)
                                                            + -1387420015;
                                                      } else {
                                                         var11 = -67732458;
                                                         var11 = rt.bG(var11, 1788428176);
                                                      }
                                                      break;
                                                   case 557156594:
                                                      var10000 = var9 + "\n" + var10;
                                                      var11 = (25032037)
                                                         - (-1628497500)
                                                         + (244019166);
                                                      break label85;
                                                   case 557156595:
                                                      var10000 = var9;
                                                      var11 = 25032037;
                                                      var11 = rt.bH(var11, 451190154);
                                                      break label85;
                                                   case 557156596:
                                                      var10000 = var10;
                                                      var11 = (
                                                            (13321381) / (6)
                                                                  + -1948470034
                                                               ^ 505159767
                                                         )
                                                         - 617114179;
                                                      break label85;
                                                }
                                             }

                                             switch (var11) {
                                                case 1897548702:
                                                   throw null;
                                                case 1897548703:
                                                   return var10000;
                                                case 1897548704:
                                                default:
                                                   return var10000;
                                             }
                                          case -1947410299:
                                          default:
                                             return null;
                                          case -1947410298:
                                             dp.a();
                                             var11 = 694977279;
                                             var11 = rt.by(var11, 467244976);
                                       }
                                    }
                                 case 1900319125:
                                    var6--;
                                    var11 = -938563609;
                                    var11 = rt.bI(var11, -667267331);
                                    continue label98;
                                 case 1900319126:
                                    return "Drag to move. Right click to fold or unfold.";
                                 case 1900319127:
                                 default:
                                    var11 = -1620990385 - (773657786);
                                    break;
                                 case 1900319128:
                                    if (var7.m(var1, var3)) {
                                       var11 = (1142308436) / 16
                                          + (-144241735)
                                          + (1973166584);
                                    } else {
                                       var11 = -1720600832;
                                       var11 = rt.bB(var11, -152843768);
                                    }
                                    break;
                                 case 1900319129:
                                    rb.a();
                                    wa.i(Double.longBitsToDouble(Long.parseUnsignedLong("5upbktfnoj2ho", 32) ^ 6874028962935835192L));
                                    return iu.R(Double.longBitsToDouble(Long.parseUnsignedLong("fcj14c4g6ur8e", 32) ^ -699143842574668530L));
                              }
                           }
                        }
                     case 337511977:
                        return "Drag a header to move it. Right click a header to fold it. Left click a module to toggle it, right click for its settings, middle click to favourite it.";
                  }
               }
            case 849952871:
               vE.d(
                  2,
                  0,
                  11,
                  0,
                  -8
               );
               qk.v(Double.longBitsToDouble(Long.parseUnsignedLong("c6dr9fj2q1spp", 32) ^ 8995774765308375865L));
               var11 = -590678443;
               var11 = rt.bx(var11, -123254188);
         }
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      int var15 = 1486014333;
      var15 = rt.I(var15, -2050502761);
      double var3;
      double var5;
      int var7;

      var15 = switch (var15) {
         case 1120816206 -> throw null;
         default -> {
            var3 = click.var5 = click.y();
            var7 = click.button();
            if (var7 == 0) {
               yield ((-1700493345) - (-1328003195)) * -336430431
                  - (-478339733)
                  + 1134508260;
            } else {
               var15 = 1328932663;
               yield rt.p(var15, -1433330820);
            }
         }
      };

      while (true) {
         switch (var15) {
            case 861239310:
               as.J(
                  (boolean)(1),
                  2,
                  (boolean)(1),
                  Float.intBitsToFloat(-1082130432),
                  (boolean)(0)
               );
               ow.g(2.0, Double.longBitsToDouble(Long.parseUnsignedLong("60g79p9u6cjqo", 32) ^ 2324114463602921304L));
            case 861239313:
               int var16 = this.r(var3, var5);
               if (var7 == 0) {
                  var15 = -733468846 + (979832203) - (770839374);
               } else {
                  var15 = -2085481595;
                  var15 = rt.r(var15, 1268867206);
               }

               while (true) {
                  switch (var15) {
                     case -524476020:
                        this.m(GuiSettings.Theme.values()[var16]);
                        var15 = -2085481595 / (13) ^ 382536046;
                        break;
                     case -524476019:
                        return (boolean)(1);
                     case -524476018:
                        vS.g(Double.longBitsToDouble(Long.parseUnsignedLong("78211cto6m1ch", 32) ^ 5469658475592877457L), (boolean)((int)1483891690L ^ true));
                        return (boolean)(1);
                     case -524476017:
                     default:
                        if (var16 >= 0) {
                           var15 = -426174212;
                           var15 = rt.s(var15, -39124607);
                        } else {
                           var15 = (-2085481595) / 13 ^ 382536046;
                        }
                        break;
                     case -524476016:
                        if (var16 != p) {
                           var15 = Math.max(257681526 ^ -954370344, -289082001)
                                 * 1114345011
                              + (-604525969);
                        } else {
                           var15 = -2085481595;
                           var15 = rt.t(var15, -2087254179);
                        }
                  }
               }
            case 861239311:
               this.n();
               return (boolean)((int)-988828998L ^ true);
            case 861239312:
               int[] var8 = this.s(var3, var5);
               int var9 = var8[0];
               int var10 = var8[1];
               int var11 = var8[2];
               if (var9 >= 0) {
                  var15 = -1513843718;
                  var15 = rt.u(var15, -1477409165);
               } else {
                  var15 = Math.max(449019381 - -1789331277, -1294507817)
                     + 560361627;
               }

               label142:
               while (true) {
                  iH var12;
                  switch (var15) {
                     case -734146192:
                     default:
                        if (var9 < this.B.size()) {
                           var15 = 1403450459;
                           var15 = rt.w(var15, -1075207141);
                        } else {
                           var15 = 449019381;
                           var15 = rt.v(var15, 223742857);
                        }
                        continue;
                     case -734146191:
                        break label142;
                     case -734146190:
                        return (boolean)(1);
                     case -734146189:
                        var12 = this.B.get(var9);
                        this.t(var12);
                        if (var10 == (1)) {
                           var15 = -1001349033;
                           var15 = rt.x(var15, 616266248);
                        } else {
                           var15 = -982679472 / 2 - (219412513) + -1459559484;
                        }
                  }

                  while (true) {
                     switch (var15) {
                        case 2124655556:
                           hd var17 = this.v(var12);
                           if (var17 != null) {
                              var15 = ((-581044392) + (458973459) + 1650363743)
                                    * -1563102367
                                    / (6)
                                 + (-644123793);
                              switch (var15) {
                                 case -413559291:
                                    break label142;
                                 case -413559290:
                                 default:
                                    var17.d();
                                    var15 = (-1117122293 - 80293184)
                                          / 3
                                          * (356207749)
                                       - -809153394;
                              }
                           } else {
                              var15 = (-1117122293 - (80293184))
                                    / (3)
                                    * 356207749
                                 - -809153394;
                           }
                           break;
                        case 2124655557:
                           if (var7 == (1)) {
                              var15 = (1799669625) / 5 ^ 1809288225;
                           } else {
                              var15 = (-1117122293 - 80293184)
                                    / 3
                                    * 356207749
                                 - -809153394;
                           }
                           break;
                        case 2124655558:
                           return (boolean)(1);
                        case 2124655559:
                           List var13 = var12.g();
                           if (var11 >= 0) {
                              var15 = (-1147597853 - 1804325802) * 64831513
                                 ^ -255696924;
                           } else {
                              var15 = 2119065760;
                              var15 = rt.C(var15, -125824240);
                           }

                           while (true) {
                              switch (var15) {
                                 case -1555045774:
                                    return (boolean)(1);
                                 case -1555045773:
                                    Module var14 = (Module)var13.get(var11);
                                    if (var14 != null) {
                                       var15 = -1121979161;
                                       var15 = rt.G(var15, -302507194);
                                       switch (var15) {
                                          case 574948256:
                                             tm.u(2, 2, (boolean)(1), 10);
                                          case 574948255:
                                          default:
                                             this.k(var14, var7);
                                             var15 = 2119065760;
                                             var15 = rt.H(var15, -1783375209);
                                       }
                                    } else {
                                       var15 = 2119065760;
                                       var15 = rt.F(var15, -1681758139);
                                    }
                                    break;
                                 case -1555045772:
                                    throw null;
                                 case -1555045771:
                                 default:
                                    if (var11 < var13.size()) {
                                       var15 = -1815476258;
                                       var15 = rt.E(var15, 234457635);
                                    } else {
                                       var15 = 2119065760;
                                       var15 = rt.D(var15, -107710789);
                                    }
                              }
                           }
                        case 2124655560:
                           this.E = var12;
                           this.F = (int)var3 - var12.c();
                           this.G = (int)var5 - var12.d();
                           var15 = 562110855;
                           var15 = rt.A(var15, 256730422);
                           break;
                        case 2124655561:
                        default:
                           if (var7 == 0) {
                              var15 = -1243454108;
                              var15 = rt.z(var15, -1908063546);
                           } else {
                              var15 = 568507205;
                              var15 = rt.y(var15, -1893243447);
                           }
                           break;
                        case 2124655562:
                           throw null;
                        case 2124655563:
                           if (var10 != (2)) {
                              var15 = Math.max(449019381 - (-1789331277), -1294507817)
                                 + 560361627;
                              continue label142;
                           }

                           var15 = 1186543516;
                           var15 = rt.B(var15, 1092813327);
                     }
                  }
               }

               vS.j((boolean)(0), false);
               return (boolean)nV.g(
                  (boolean)((int)1157516779L ^ true),
                  true,
                  (boolean)((int)-1256485599L ^ true),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)1232603913L ^ true)
               );
            case 861239314:
               this.C.mouseClicked(var3, var5, var7);
               if (var5 < Double.longBitsToDouble(Long.parseUnsignedLong("e1ee7774apfe9", 32) ^ -6847222707446301239L)) {
                  var15 = 1986674384 ^ -412752361 ^ -1571118890;
               } else {
                  var15 = Math.max((2012082333) + (1898653589) - -923625897, -14736794)
                     + 321844789;
               }
               break;
            case 861239315:
            default:
               if (i(var3, var5, this.h())) {
                  var15 = -883737800;
                  var15 = rt.q(var15, 1699282670);
               } else {
                  var15 = (1328932663) - 1692175518 - -1224482169;
               }
         }
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      int var7 = Math.max(1433519680, 121697149) - 152689256;

      while (true) {
         switch (var7) {
            case 1280830423:
               hd var6 = this.v(this.E);
               if (var6 != null) {
                  var7 = -1140502071;
                  var7 = rt.U(var7, 369192950);
               } else {
                  var7 = (2022026522) * (809070671) / 9
                        - (878665256)
                     ^ 795455045;
               }

               while (true) {
                  switch (var7) {
                     case -517113187:
                        return (boolean)((int)1293733970L ^ true);
                     case -517113186:
                     default:
                        this.y.b().j(var6, this.F, this.G, (int)click.x(), (int)click.y(), this.width, this.height);
                        var7 = 2022026522;
                        var7 = rt.V(var7, 491685618);
                        break;
                     case -517113185:
                        HudDraw.withAlpha(-1, 1000);
                        var7 = 126325392;
                        var7 = rt.R(var7, -1065513978);
                  }
               }
            case 1280830424:
            default:
               if (this.E == null) {
                  var7 = 922079168;
                  var7 = rt.T(var7, 154242315);
               } else {
                  var7 = -1096413173;
                  var7 = rt.S(var7, 1180180139);
               }
               break;
            case 1280830425:
               throw null;
            case 1280830426:
               return (boolean)((int)548545333L ^ true);
         }
      }
   }

   public boolean mouseReleased(Click click) {
      int var3 = ((2078893859) + (1953147084) + -1595564636 ^ -1934662930)
            * (488070741)
         ^ -1408497117;

      while (true) {
         switch (var3) {
            case -1401831262:
            default:
               if (this.E != null) {
                  var3 = 716200982;
                  var3 = rt.aZ(var3, -1515204995);
               } else {
                  var3 = Math.max(-2063681652 - 1266563017 ^ -968303062, -2133875911)
                     ^ 1404657996;
               }
               break;
            case -1401831261:
               return (boolean)lO.l(0);
            case -1401831260:
               hd var2 = this.v(this.E);
               if (var2 != null) {
                  var3 = ((-1189671033) / (10) + 320329808)
                        * 1063745009
                        / (13)
                     + -2141976232;
                  switch (var3) {
                     case -1979585232:
                     default:
                        this.y.b().h(var2, this.a(), this.width, this.height);
                        var3 = Math.max(
                              (-2063681652) - (1266563017) ^ -968303062,
                              -2133875911
                           )
                           ^ 1404657996;
                        continue;
                     case -1979585231:
                        hW.a(Double.longBitsToDouble(Long.parseUnsignedLong("3gv4bb72u5ac6", 32) ^ 8669582500376521094L), 13);
                        vS.p(
                           -3,
                           13,
                           -1,
                           Double.longBitsToDouble(Long.parseUnsignedLong("f6g2krc2f2ga1", 32) ^ -5520193943591894719L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("65pjitrg93frm", 32) ^ 6707675065310363510L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e096ldc3nbohn", 32) ^ -2295475254388727241L)
                        );
                        return (boolean)((int)-1133121000L ^ true);
                  }
               } else {
                  var3 = Math.max(
                        -2063681652 - (1266563017) ^ -968303062, -2133875911
                     )
                     ^ 1404657996;
                  break;
               }
            case -1401831259:
               this.E = null;
               return (boolean)(1);
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      int var11 = 1126528706;
      var11 = rt.ae(var11, -946924964);
      int[] var9;
      switch (var11) {
         case 499139007:
         default:
            var9 = this.s(mouseX, mouseY);
            if (var9[0] >= 0) {
               var11 = -2045624749;
               var11 = rt.X(var11, 6614214);
            } else {
               var11 = -1440958217;
               var11 = rt.W(var11, 266560304);
            }
            break;
         case 499139008:
            throw null;
      }

      while (true) {
         switch (var11) {
            case -526360529:
               if (var9[1] != 2) {
                  var11 = -1440958217;
                  var11 = rt.Z(var11, -1638652466);
               } else {
                  var11 = Math.max(45765959, -1766576939)
                     + 735063401
                     + (1945934742)
                     - -1041842666;
               }
               break;
            case -526360528:
               iH var10 = this.B.get(var9[0]);
               if (verticalAmount > Double.longBitsToDouble(Long.parseUnsignedLong("6gugnotf0c9n4", 32) ^ 7528355872146597604L)) {
                  var11 = 1043377249;
                  var11 = rt.ab(var11, -926051400);
               } else {
                  var11 = -728474443;
                  var11 = rt.aa(var11, 1534331512);
               }

               while (true) {
                  switch (var11) {
                     case 665091984:
                        return (boolean)((int)833818122L ^ true);
                     case 665091985:
                        if (verticalAmount < Double.longBitsToDouble(Long.parseUnsignedLong("3c5idusu7r8eb", 32) ^ 3897388251802870219L)) {
                           var11 = -407312784;
                           var11 = rt.ad(var11, -1007159581);
                        } else {
                           var11 = 1957390105 * -477905553 ^ 698242887;
                        }
                        break;
                     case 665091986:
                        lN.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("aepphuglk426o", 32) ^ -1783933477624608552L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("426asr3cho0iq", 32) ^ 79196554880877146L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("uop9pt42ha4j", 32) ^ 3495683706015230099L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("f9abotmptqbi0", 32) ^ -5428674913498223040L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7hngkuvg732dg", 32) ^ 4073247442834917808L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4160jikugubia", 32) ^ 38302128528109130L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("atv00sap6i9a8", 32) ^ -7990510665206258360L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3edcffi6okirs", 32) ^ 632069087828790140L)
                        );
                        return ZoomBridge.onScroll(Double.longBitsToDouble(Long.parseUnsignedLong("98c2lm0lf74am", 32) ^ -3156929123663507114L));
                     case 665091987:
                     default:
                        var10.l(-this.w.rowHeight());
                        var11 = 1957390105;
                        var11 = rt.ac(var11, 205499608);
                        break;
                     case 665091988:
                        var10.l(this.w.rowHeight());
                        var11 = (1957390105) * -477905553 ^ 698242887;
                  }
               }
            case -526360527:
               throw null;
            case -526360526:
            default:
               if (var9[0] < this.B.size()) {
                  var11 = -478327379;
                  var11 = rt.Y(var11, 1690171282);
               } else {
                  var11 = (-1440958217) * 282173217 ^ -694411036;
               }
               break;
            case -526360525:
               return (boolean)((int)349439872L ^ true);
         }
      }
   }

   public boolean keyPressed(KeyInput input) {
      int var4 = 356065107;
      var4 = rt.bt(var4, 687834490);
      int var2;
      int var3;
      switch (var4) {
         case 690219432:
         default:
            var2 = input.key();
            var3 = input.modifiers();
            if (this.C.isFocused()) {
               var4 = -909544879;
               var4 = rt.bq(var4, -589099373);
            } else {
               var4 = Math.max(587557009 - -572039342, -1860436459)
                     / 6
                  - (672984753);
            }
            break;
         case 690219433:
            ct.d(0, 15);
            br.s(-3020, Double.longBitsToDouble(Long.parseUnsignedLong("fk7nhms51vonr", 32) ^ -5027440265554566405L));
            return (boolean)(0);
      }

      while (true) {
         switch (var4) {
            case -479718701:
               return (boolean)((int)1498148057L ^ true);
            case -479718700:
               throw null;
            case -479718699:
               if ((var3 & (2)) != 0) {
                  var4 = Math.max(2048798056 - 1173239001, 1757134182)
                     + (2058114418);
               } else {
                  var4 = -536807605 + 1223609043 - 1166520135;
               }
               break;
            case -479718698:
            default:
               if (this.C.keyPressed(var2, var3)) {
                  var4 = 716444190;
                  var4 = rt.br(var4, -1642599207);
               } else {
                  var4 = Math.max((587557009) - (-572039342), -1860436459)
                        / 6
                     - 672984753;
               }
               break;
            case -479718697:
               return super.keyPressed(input);
            case -479718696:
               this.C.focus();
               return (boolean)((int)-1964383034L ^ true);
            case -479718695:
               if (var2 == (70)) {
                  var4 = Math.max(
                        Math.max(Math.max(242252075, -833049644), 612497851),
                        -814849387
                     )
                     ^ -940971154;
               } else {
                  var4 = -1679541932;
                  var4 = rt.bs(var4, 1104836910);
               }
         }
      }
   }

   public boolean charTyped(CharInput input) {
      int var2 = 192055942;
      var2 = rt.bw(var2, -1437428735);

      while (true) {
         switch (var2) {
            case 795149430:
               return this.C.charTyped(input.codepoint(), input.modifiers());
            case 795149431:
            default:
               if (!this.C.isFocused()) {
                  var2 = (
                        (-1414373090) / 11 / 16 - (-59022775)
                           ^ 100908140
                     )
                     + (710591057);
               } else {
                  var2 = 84818910;
                  var2 = rt.bu(var2, -216589085);
               }
               break;
            case 795149432:
               this.C.focus();
               var2 = ((84818910) + (165915521) + -56958173)
                        / 14
                     + -1054079919
                  ^ -291884244;
               break;
            case 795149433:
               eT.A((boolean)(1), 3, -5);
            case 795149434:
               if (Character.isISOControl(input.codepoint())) {
                  var2 = -1454653604;
                  var2 = rt.bv(var2, 1083920496);
               } else {
                  var2 = (Math.max(-1897521436, -1441724983) * (2130771831) ^ 1214877523)
                     + (2104255612)
                     - (1070385216);
               }
               break;
            case 795149435:
               return (boolean)((int)-196648143L ^ true);
         }
      }
   }

   private void k(Module var1, int var2) {
      int var3 = -986112561;
      var3 = rt.aD(var3, -245433691);

      while (true) {
         switch (var3) {
            case 260809677:
            default:
               switch (var2) {
                  case 0:
                     var3 = ((2113505552) + (-720808486) ^ -947945073) / 12
                        ^ -125710000;
                     continue;
                  case 1:
                     var3 = 692382199;
                     var3 = rt.ax(var3, 348464572);
                     continue;
                  case 2:
                     var3 = (1405280148) * (286872503) - (79781961) ^ -1124676270;
                     continue;
                  default:
                     var3 = -1799613150;
                     var3 = rt.ay(var3, 612268304);
                     continue;
               }
            case 260809678:
               var1.toggle();
               var3 = ((-1799613150) - (809263197)) / (3) / (3)
                  + 73466244;
               break;
            case 260809679:
               this.l(var1);
               var3 = (-1799613150 - 809263197) / (3) / (3)
                  + 73466244;
               break;
            case 260809680:
               GuiThemes.current();
               var3 = 861158923;
               var3 = rt.aw(var3, 1737464637);
               break;
            case 260809681:
               if (!var1.favorite) {
                  var3 = 127529214;
                  var3 = rt.aA(var3, -1830009492);
               } else {
                  var3 = 1696230124;
                  var3 = rt.az(var3, -1770366939);
               }

               int var10001;
               switch (var3) {
                  case -1507037176:
                  default:
                     var10001 = 1;
                     var3 = ((-46201834) - (1753116604)) / 10 ^ -1187732908;
                     break;
                  case -1507037175:
                     var10001 = 0;
                     var3 = -46201834;
                     var3 = rt.aB(var3, 1538868621);
                     break;
                  case -1507037174:
                     throw null;
               }

               switch (var3) {
                  case 1282594665:
                  default:
                     var1.favorite = (boolean)var10001;
                     var3 = -1799613150;
                     var3 = rt.aC(var3, -612636557);
                     continue;
                  case 1282594666:
                     return;
               }
            case 260809682:
               return;
         }
      }
   }

   private void l(Module var1) {
      int var2 = (Math.max(-1070210361 + (-307633323), -2051221560) ^ -2044540882)
            / (10)
         + 1818635305;

      while (true) {
         switch (var2) {
            case 1892435758:
            default:
               this.C.unfocus();
               if (this.client != null) {
                  var2 = 554551747;
                  var2 = rt.aQ(var2, -1200190007);
               } else {
                  var2 = 1233083844;
                  var2 = rt.aP(var2, 311267137);
               }
               break;
            case 1892435759:
               return;
            case 1892435760:
               this.client.setScreen(new ModuleScreen(var1, this, this.w));
               var2 = Math.max(1233083844, -742971594) / (4) / (10)
                  - (-1861608663);
               break;
            case 1892435761:
               nk.s(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7t2ig9b7b04io", 32) ^ 4516635758524633688L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5dn39mdidf6i6", 32) ^ 1647307782922672710L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4ucpbi0g54f3u", 32) ^ 5706953050826095742L)
               );
               CrystalAuraPlusPlusContract.provider();
               return;
         }
      }
   }

   private void m(GuiSettings.Theme var1) {
      this.x.theme.set(var1);
      ClickGuiKey.open();
   }

   public void n() {
      this.E = null;
      this.b(this.a());
   }

   private static int o(int var0) {
      return UiFont.width(o[var0]) + 12;
   }

   private static int p() {
      int var2 = 865316721;
      var2 = rt.aO(var2, -1563690779);
      switch (var2) {
         case -101473800:
            throw null;
         case -101473799:
         default:
            int var0 = 0;
            int var1 = 0;
            var2 = 1500600173;
            var2 = rt.aN(var2, 1543804493);

            while (true) {
               switch (var2) {
                  case -130260312:
                  default:
                     if (var1 < o.length) {
                        var2 = (-809180499) + 1035144095 ^ -179598107;
                     } else {
                        var2 = (
                              630203693
                                 ^ -731769526
                                 ^ 1071572083
                                 ^ 2022787826
                           )
                           - -1098826692;
                     }
                     break;
                  case -130260311:
                     var0 += o(var1);
                     var1++;
                     var2 = (1500600173 - 1449580175) / 3
                        - (1546275677)
                        - -1399008699;
                     break;
                  case -130260310:
                     return var0;
                  case -130260309:
                     throw null;
               }
            }
      }
   }

   private static int[] q() {
      int var2 = 1847954347;
      var2 = rt.ai(var2, -1843429096);
      switch (var2) {
         case -412447114:
         default:
            int[] var0 = new int[o.length];
            int var1 = 0;
            var2 = 2124530914;
            var2 = rt.af(var2, 646512494);

            while (true) {
               switch (var2) {
                  case -1909211887:
                     return var0;
                  case -1909211886:
                  default:
                     if (var1 < o.length) {
                        var2 = -1303670248;
                        var2 = rt.ag(var2, -852373128);
                     } else {
                        var2 = 1376963244 * 217372629
                           - (-339454929)
                           - -741276708;
                     }
                     break;
                  case -1909211885:
                     var0[var1] = UiFont.width(o[var1]);
                     var1++;
                     var2 = 2124530914;
                     var2 = rt.ah(var2, 587076393);
                     break;
                  case -1909211884:
                     throw null;
               }
            }
         case -412447113:
            dP.t(
               -1,
               1,
               0,
               Double.longBitsToDouble(Long.parseUnsignedLong("cqrd3m80ljsm4", 32) ^ -964434760265239868L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2dddu88f9lahe", 32) ^ 2789344735416461870L),
               Double.longBitsToDouble(Long.parseUnsignedLong("ealc477edcj6r", 32) ^ 6531772218623806683L)
            );
            return dz.p(-7, 0, -1);
      }
   }

   private int r(double var1, double var3) {
      return gT.g(var1, var3, this.width, q());
   }

   private int[] s(double var1, double var3) {
      int var14 = -1666770017;
      var14 = rt.Q(var14, -1973018939);
      switch (var14) {
         case 1351088089:
            throw null;
         case 1351088090:
         default:
            int var5 = this.B.size();
            if (var5 == 0) {
               var14 = 995922170 - (1499957999) ^ 997078511;
            } else {
               var14 = 220388858 * 723251553 + (2089975959) + 696008085;
            }

            switch (var14) {
               case -627362844:
               default:
                  int[] var10000 = new int[3];
                  var10000[0] = -1;
                  var10000[1] = 0;
                  var10000[2] = -1;
                  return var10000;
               case -627362843:
                  qD.values();
                  bB.p(
                     (boolean)(1),
                     Float.intBitsToFloat(0),
                     2,
                     0
                  );
                  return new int[0];
               case -627362842:
                  int[] var6 = new int[var5];
                  int[] var7 = new int[var5];
                  int[] var8 = new int[var5];
                  int[] var9 = new int[var5];
                  int[] var10 = new int[var5];
                  int var11 = 0;
                  var14 = Math.max(
                        901820804 / (15) * (-1936417401) / (14),
                        1970260983
                     )
                     + (-40115816);

                  label53:
                  while (true) {
                     iH var12;
                     hd var13;
                     switch (var14) {
                        case 1930145167:
                        default:
                           if (var11 < var5) {
                              var14 = (465931220) / 16 ^ 1924658479;
                           } else {
                              var14 = 188411665;
                              var14 = rt.J(var14, 750153274);
                           }
                           continue;
                        case 1930145168:
                           return gT.o(var6, var7, var8, var9, var10, this.w.rowHeight(), var1, var3);
                        case 1930145169:
                           tj.p(4, 16);
                           return uJ.h(
                              12,
                              1,
                              -2,
                              1,
                              -3,
                              1,
                              (boolean)((int)-378197189L ^ true)
                           );
                        case 1930145170:
                           var12 = this.B.get(var11);
                           var6[var11] = var12.c();
                           var7[var11] = var12.d();
                           var13 = this.v(var12);
                           if (var13 != null) {
                              var14 = -1300751135;
                              var14 = rt.K(var14, 1044785353);
                           } else {
                              var14 = 618510981 / 14 - 59656612;
                           }
                     }

                     while (true) {
                        int var10002;
                        switch (var14) {
                           case -15477258:
                           default:
                              if (var13.c()) {
                                 var14 = -357724155;
                                 var14 = rt.M(var14, -528918629);
                              } else {
                                 var14 = 618510981;
                                 var14 = rt.L(var14, -220821948);
                              }
                              continue;
                           case -15477257:
                              var10002 = Math.max(0, var12.k() - 25);
                              var14 = 1646473629;
                              var14 = rt.O(var14, -1163762180);
                              break;
                           case -15477256:
                              var10002 = 0;
                              var14 = 1646473629;
                              var14 = rt.N(var14, -43803208);
                              break;
                           case -15477255:
                              throw null;
                        }

                        switch (var14) {
                           case -252303263:
                           default:
                              var8[var11] = var10002;
                              var9[var11] = var12.e();
                              var10[var11] = var12.g().size();
                              var11++;
                              var14 = 901820804;
                              var14 = rt.P(var14, -1035761223);
                              continue label53;
                           case -252303262:
                              jI.n(
                                 (boolean)((int)1671513301L ^ true),
                                 (boolean)(0),
                                 (boolean)((int)1103967484L ^ true),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f6vprbeetoiuc", 32) ^ -5512622154201674804L),
                                 0
                              );
                              return new int[0];
                        }
                     }
                  }
            }
      }
   }

   private void t(iH var1) {
      int var2 = (1006279600 - (-1347209372)) * 2094320361 - 947065198;

      while (true) {
         switch (var2) {
            case -1466224709:
               this.B.add(var1);
               var2 = ((-207895233 + 1344761440) / 3 + -1270955507)
                     * -815695055
                  + (-250159658);
               break;
            case -1466224708:
               jV.t(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4pm7usojpg1fo", 32) ^ 8298162577890346488L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("friulablp7ect", 32) ^ -4450729254609241699L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1mstnut0831q", 32) ^ -4671466741681615814L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bu2cmbmpgtj3k", 32) ^ -9153119438473606028L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9tkbs10a2eunq", 32) ^ -7002679571444696326L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7mlnb72i5jaqr", 32) ^ -4276472167633671333L),
                  0,
                  0,
                  -1
               );
               ct.u(
                  12,
                  13,
                  1,
                  -1,
                  -1,
                  2
               );
               return;
            case -1466224707:
               return;
            case -1466224706:
            default:
               this.A.remove(var1);
               this.A.add(var1);
               if (this.B.remove(var1)) {
                  var2 = -1702639986;
                  var2 = rt.aJ(var2, 900212197);
               } else {
                  var2 = ((-207895233 + 1344761440) / 3 + (-1270955507))
                        * -815695055
                     + -250159658;
               }
         }
      }
   }

   private iH u(Category var1) {
      int var4 = 1375479660 / (4) ^ -1755501017;

      while (true) {
         switch (var4) {
            case -2094913541:
               uC.d();
               var4 = 1036449324;
               var4 = rt.as(var4, 40722902);
               break;
            case -2094913540:
            default:
               Iterator var2 = this.A.iterator();
               var4 = ((-1183924794 - (-1265837578)) * 1933293567 ^ -425256116)
                  + 1971400888;

               while (true) {
                  switch (var4) {
                     case 384677939:
                        iH var3 = (iH)var2.next();
                        if (var3.a() == var1) {
                           var4 = -265723099;
                           var4 = rt.av(var4, 776622840);
                        } else {
                           var4 = Math.max(
                                 1506503630
                                    / (15)
                                    / 7
                                    / 8,
                                 504081396
                              )
                              - (440105158);
                        }

                        switch (var4) {
                           case 63976236:
                           default:
                              return var3;
                           case 63976237:
                              break;
                           case 63976238:
                              var4 = (
                                    (-1183924794 - (-1265837578)) * 1933293567
                                       ^ -425256116
                                 )
                                 + 1971400888;
                              continue;
                        }
                     case 384677938:
                        bX.g(
                           127,
                           10,
                           0,
                           2,
                           -6
                        );
                        return null;
                     case 384677940:
                     default:
                        if (var2.hasNext()) {
                           var4 = -782557764;
                           var4 = rt.au(var4, -927729524);
                        } else {
                           var4 = -1108398320;
                           var4 = rt.at(var4, 83993276);
                        }
                        break;
                     case 384677941:
                        return null;
                  }
               }
         }
      }
   }

   private hd v(iH var1) {
      return this.y.b().a(var1.b());
   }

   static {
      String[] var10000 = new String[7];
      _u(
         "װնנԫ؍Ѡӕݻؖ\u05cbڗѪ֬ߌԒۘނޖҟܺܫةߘؙ♤ԯٟוݳݝԺߝվ\u07b2ݾם\u05ebցۼѷӨߜӘߋر\u05fbۊݤ\u0600ݱ܂Ԡغՙ\u05f9ـӮЎԇأԁܢҰӧӍֆЃՑ݊҄ИҠ׀عԤߌܝؘъҨۑתڔڽЈ߂ֻؕԚӬؗцާ\u07b6ҙޕмޥދט؛ٟނޛ؊ܘл۵Ӹݲܸڇ܇ԚߵߙݑҀѧߤА٦ܔݒИԱ֘\u0603הԍԵҰؐ܄۾ݴӝҨܻ֜۳ڥݰӹݖרڣ߬ќݟ݂֤Րܛ٣دҁчє\u05ceҺѢ۠Ӥ\u0605՞\u05f6ԛْ݃Ձһԥ֪ۚՔӉߍ׃ؙѣؑ܀ՄތҐӽыޖ\u07b3ޟ\u07fbٖѶެٝԂӸ؛ЌҺ҄ܧկիբּѸۚݜӆޕޒԻ߯ڐ߸աҥأ߳ӬֻӡݹֹݬҢۡۙ۸ځԒݞݰѠشЕւӶ߄ہҴކԗڒݹ֛ѽӆҨԗփ\u0602؆َѫօ\u074bГՀӿ܇ڗ۠ߎԽސўֳ߸ג؇ޝ\u074b؆҅ةׯܑՏٞ\u05c9؋ԾԂԮ\u05cfԁճސ\u07b7щ݅ٻڞԇޑ",
         var10000,
         0,
         7,
         1671813705
      );
      _s = var10000;
      j = _s[0];
      l = _s[1];
      m = _s[2];
      n = _s[3];
      s = _s[4];
      t = _s[5];
      u = _s[6];
var10000 = new String[4];
      var10000[0] = "Sidebar";
      var10000[1] = "Classic";
      var10000[2] = "Sketch";
      var10000[3] = "Frost";
      o = var10000;
   }

}
