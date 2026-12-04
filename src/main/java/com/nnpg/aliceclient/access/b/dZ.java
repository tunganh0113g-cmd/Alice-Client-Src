package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.command.CommandResult;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.screens.ModuleScreen;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.render.ScreenPass;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class dZ extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int a = 1342177280;
   private static final int b = -2076592;
   private static final int c = 6;
   private static final int d = 8;
   private static final int e = 4;
   private static final int f = 400;
   private static final int g = 8;
   private static final int h = 3;
   private static final int i = 9;
   private static final int j = 6;
   private static final int k = 30;
   private static final int l = 12;
   private static final int m = 7;
   private static final float n = 16.0F;
   private static final int o = 4;
   private static final float p = 25.0F;
   private static final float q = 0.96F;
   private static final String r;
   private static final String s;
   private final Commands t;
   private final GuiTheme u;
   private final List<mT> v;
   private final WTextBox w;
   private final nZ x = new nZ(Float.intBitsToFloat(1103626240));
   private final nZ y = new nZ(Float.intBitsToFloat(1096810496));
   private final Map<AttachmentScope.Reference<Module>, nZ> z = new HashMap<>();
   private String A = "";
   private List<mT> B;
   private int C;
   private int D = -1;
   private String E;
   private float F = Float.intBitsToFloat(1065353216);
public dZ(Modules var1, Commands var2, GuiTheme var3) {
      super(Text.literal("Command palette"));
      this.t = Objects.requireNonNull(var2, "commands");
      this.u = Objects.requireNonNull(var3, "theme");
      this.v = a(Objects.requireNonNull(var1, "modules"), var2);
      this.w = new WTextBox(() -> this.A, var1x -> {
         this.b(var1x);
         return (boolean)(1);
      }, (boolean)((int)1721838107L ^ true), "Search modules and commands");
      this.B = hJ.b("", this.v, mT::f);
      this.x.b(Float.intBitsToFloat(0));
   }

   public void init() {
      this.w.focus();
   }

   public boolean shouldPause() {
      return (boolean)((int)679083193L ^ true);
   }

   public void removed() {
      this.w.unfocus();
   }

   private static List<mT> a(Modules var0, Commands var1) {
      int var5 = Math.max((-1438318697) + -131270183, 1706550023)
         + (-1402434227)
         + (-469650241);
      switch (var5) {
         case -165534445:
         default:
            ArrayList var2 = new ArrayList();
            Iterator var3 = var0.getAll().iterator();
            var5 = 1305956095;
            var5 = hL.cx(var5, 1454345887);

            while (true) {
               switch (var5) {
                  case -984000718:
                     if (var3.hasNext()) {
                        var5 = -454466567;
                        var5 = hL.cB(var5, 1241045847);
                     } else {
                        var5 = 579620893;
                        var5 = hL.cA(var5, 614425683);
                     }
                     break;
                  case -984000717:
                     return List.copyOf(var2);
                  case -984000716:
                     FluidWork.Supply.values();
                     var5 = 459857472;
                     var5 = hL.cw(var5, -1358112674);
                     break;
                  case -984000715:
                     Command var6 = (Command)var3.next();
                     var2.add(mT.b(var6));
                     var5 = Math.max(1660113468, 1375094369) / 16
                        - (1087757809);
                     break;
                  case -984000714:
                     Module var4 = (Module)var3.next();
                     var2.add(mT.a(var4));
                     var5 = 1305956095;
                     var5 = hL.cy(var5, -1686106652);
                     break;
                  case -984000713:
                     var3 = var1.getAll().iterator();
                     var5 = 1660113468;
                     var5 = hL.cz(var5, -1458053739);
                     break;
                  case -984000712:
                  default:
                     if (var3.hasNext()) {
                        var5 = -1093930020 + -1067002593
                           ^ -1167351859;
                     } else {
                        var5 = Math.max(
                              Math.max(
                                 -1710667458 / (16) * -882738541,
                                 -1505468204
                              ),
                              2031292981
                           )
                           + (1279673602);
                     }
               }
            }
         case -165534444:
            as.s(
               -1,
               (boolean)(0),
               (boolean)(0),
               (boolean)((int)-1848817789L ^ true),
               (boolean)(1),
               8
            );
            ed.m(
               Double.longBitsToDouble(Long.parseUnsignedLong("8bghkqvbnsl0j", 32) ^ -5029899732181429229L),
               Double.longBitsToDouble(Long.parseUnsignedLong("er2keb8b1i3dd", 32) ^ -5941780240793006675L),
               (boolean)(0),
               (boolean)((int)1467876416L ^ true)
            );
            return null;
      }
   }

   private void b(String var1) {
      int var2 = 1107620760;
      var2 = hL.aM(var2, -1014003601);
      switch (var2) {
         case -1155113991:
         default:
            if (var1 == null) {
               var2 = Math.max(1704183140, -1334551747) ^ 1220848732;
            } else {
               var2 = (281976757 - (1593131520) - -855262632) / 12
                  - -798694299;
            }

            String var10001;
            switch (var2) {
               case 760703287:
                  tn.c(1000, 0, 0, (boolean)((int)-1324578850L ^ true));
                  return;
               case 760703288:
               default:
                  var10001 = "";
                  var2 = 50662985;
                  var2 = hL.aL(var2, 1545546895);
                  break;
               case 760703289:
                  var10001 = var1;
                  var2 = 50662985 + 90660325 + (1915659369);
            }

            switch (var2) {
               case 2056982678:
                  return;
               case 2056982679:
               default:
                  this.A = var10001;
                  this.E = null;
                  this.C = 0;
                  this.D = -1;
                  this.B = hJ.b(this.d(), this.v, mT::f);
                  return;
            }
         case -1155113990:
            throw null;
      }
   }

   private void c(int var1) {
      int var2 = -1311617742;
      var2 = hL.ba(var2, -1485635060);

      while (true) {
         switch (var2) {
            case -626406963:
               FluidWork.fluidObtainable(
                  (boolean)(0), (boolean)((int)1542824817L ^ true), (boolean)(1)
               );
               return;
            case -626406962:
               return;
            case -626406961:
            default:
               if (this.B.isEmpty()) {
                  var2 = -1713311278;
                  var2 = hL.aZ(var2, -1928890075);
               } else {
                  var2 = -436893890;
                  var2 = hL.aY(var2, 945756576);
               }
               break;
            case -626406960:
               this.C = nu.m(this.C, var1, this.B.size());
               return;
         }
      }
   }

   private String d() {
      int var4 = 655752995;
      var4 = hL.ck(var4, -761065495);
      int[] var1;
      switch (var4) {
         case -1487961218:
            pG.P(
               Double.longBitsToDouble(Long.parseUnsignedLong("2pj818uq7hbmi", 32) ^ -1377255653563126062L),
               Double.longBitsToDouble(Long.parseUnsignedLong("91nk0cvf9ddue", 32) ^ -8007821903813756978L),
               Double.longBitsToDouble(Long.parseUnsignedLong("236she8rhjqls", 32) ^ -7031366473472152900L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c4p1hq2nmsssp", 32) ^ -9051054578741644391L)
            );
            uw.f(
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(1056964608),
               Float.intBitsToFloat(1056964608),
               Float.intBitsToFloat(1065353216)
            );
         case -1487961219:
         default:
            var1 = nu.o(this.A, this.t.getPrefix());
            if (var1 != null) {
               var4 = Math.max(-1916914750, 21148526) ^ 1660248869;
            } else {
               var4 = -993148702;
               var4 = hL.cg(var4, 911487693);
            }
      }

      while (true) {
         switch (var4) {
            case 1672990795:
            default:
               int var5 = var1[0];
               int var6 = var1[1];
               if (var5 == 0) {
                  var4 = 1467015637;
                  var4 = hL.ch(var4, 341717980);
               } else {
                  var4 = 208335925 * (-544925371) + (-1637818473);
               }

               while (true) {
                  String var10000;
                  switch (var4) {
                     case 1939267294:
                        var10000 = "";
                        var4 = -122180576;
                        var4 = hL.ci(var4, -1374197841);
                        break;
                     case 1939267295:
                        throw null;
                     case 1939267296:
                        var10000 = this.A.substring(var5, var6);
                        var4 = (-122180576 / (2) - 366571374)
                              / 5
                           ^ 213173930;
                        break;
                     case 1939267297:
                     default:
                        if (var6 == 0) {
                           var4 = (
                                 -101842448 * 1254531793 - (-121309643)
                                    ^ 691089488
                              )
                              - 851341325;
                        } else {
                           var4 = (208335925) * (-544925371) + -1637818473;
                        }
                        continue;
                  }

                  switch (var4) {
                     case -162387971:
                        dq.j(-1, -1, 64);
                        return do.g(1000);
                     case -162387970:
                     default:
                        return var10000;
                  }
               }
            case 1672990796:
               bN.a();
               var4 = ((475334905) + (-1673888193) - (-407129805)) * (287555709)
                  - (-1901015544);
               break;
            case 1672990797:
               String var2 = this.A.strip();
               String var3 = this.t.getPrefix();
               if (var2.startsWith(var3)) {
                  var4 = 773168349;
                  var4 = hL.cj(var4, -2068405739);
               } else {
                  var4 = (
                        Math.max(449390116 - -86028136, -1163010573)
                           ^ -1888881744
                     )
                     - (-474103982);
               }

               while (true) {
                  switch (var4) {
                     case -1396545815:
                        ar.h(1, (boolean)((int)-1112803404L ^ true), (boolean)((int)471556101L ^ true));
                        return kM.n(Long.parseUnsignedLong("d3ehebe3dr1gn", 32) ^ -3334301603474864609L);
                     case -1396545814:
                        return var2;
                     case -1396545813:
                     default:
                        var2 = var2.substring(var3.length()).strip();
                        var4 = (
                              Math.max((449390116) - -86028136, -1163010573)
                                 ^ -1888881744
                           )
                           - (-474103982);
                  }
               }
         }
      }
   }

   private String e() {
      int var8;
      int var9;
      int var10;
      int var19;
      var19 = Math.max(-611251740 - (960284497), -1236175750) ^ 286074865;
      label87:
      switch (var19) {
         case -1487121525:
         default:
            int[] var1 = nu.o(this.A, this.t.getPrefix());
            if (var1 != null) {
               var19 = (-1281634301) / 10 + 417901534 ^ 184992597;
            } else {
               var19 = -1106367641;
               var19 = hL.y(var19, 1887655833);
            }

            switch (var19) {
               case 440651308:
                  nu.q(
                     3,
                     1,
                     2,
                     2,
                     Float.intBitsToFloat(1073741824)
                  );
               case 440651309:
               default:
                  var8 = var1[0];
                  var9 = var1[1];
                  var10 = var1[2];
                  if (var8 == 0) {
                     var19 = (
                              (-646214628) * (1962388253) * 1944162719
                                 + -1800987839
                           )
                           / 7
                        - (-259366882);
                  } else {
                     var19 = (-1105329280) - -735898005 + 643341868;
                  }
                  break label87;
               case 440651310:
                  String var2 = this.d();
                  var9 = f(var2);
                  if (var9 == var2.length()) {
                     var19 = (515588712) / (2) - (1215912460) ^ 496884509;
                  } else {
                     var19 = -984163834;
                     var19 = hL.C(var19, -1428908774);
                  }

                  switch (var19) {
                     case -612787147:
                     default:
                        return null;
                     case -612787146:
                        wk.h(12325);
                     case -612787148:
                        String var4 = var2.substring(0, var9);
                        if (this.t.get(var4) == null) {
                           var19 = Math.max(
                                 (572544268 + (-321561253)) / (3),
                                 -223938199
                              )
                              + -86002635;
                        } else {
                           var19 = -540129075;
                           var19 = hL.D(var19, 2064668556);
                        }

                        String var10000;
                        switch (var19) {
                           case -2341632:
                              FreeLookBridge.cameraPitch();
                              return "false";
                           case -2341631:
                              var10000 = var2;
                              var19 = -1214112557;
                              var19 = hL.E(var19, -2147474032);
                              break;
                           case -2341630:
                           default:
                              var10000 = null;
                              var19 = (-1214112557) * (519034317) - (567455741)
                                 ^ 931148412;
                        }

                        switch (var19) {
                           case 1484177798:
                           default:
                              return var10000;
                           case 1484177799:
                              return "value";
                        }
                  }
            }
         case -1487121524:
            return "false";
      }

      label93:
      while (true) {
         switch (var19) {
            case 273910590:
               ScreenPass.pp$81b56591$buildFullscreen();
               aG.g(Long.parseUnsignedLong("c03servq4gagq", 32) ^ 4607306801249506799L, Long.parseUnsignedLong("4sjkqevv7jc12", 32) ^ -5642617223302983715L);
               break label93;
            case 273910591:
               return null;
            case 273910592:
            default:
               if (var9 == 0) {
                  var19 = (-1157675983) + -170423305 + (1602009879);
               } else {
                  var19 = -1105329280;
                  var19 = hL.z(var19, 448688673);
               }
               break;
            case 273910593:
               break label93;
         }
      }

      String var5 = this.A.substring(var8, var9);
      if (var10 == var5.length()) {
         var19 = ((-1918350897 - (1302124176)) * 1705093227 ^ -432989740)
               / 16
            + 2043010037;
      } else {
         var19 = 2107168670 ^ 1188250456 ^ -1174212262;
      }

      switch (var19) {
         case -2125896292:
            String var6 = var5.substring(0, var10);
            if (this.t.get(var6) == null) {
               var19 = -540262298;
               var19 = hL.B(var19, -2137084525);
            } else {
               var19 = 1507162088;
               var19 = hL.A(var19, 992333226);
            }

            String var26;
            switch (var19) {
               case 1037080504:
                  var26 = var5;
                  var19 = (510182672) - (386222598) + 749080428;
                  break;
               case 1037080505:
               default:
                  var26 = null;
                  var19 = 510182672 - (386222598) + 749080428;
                  break;
               case 1037080506:
                  return "false";
            }

            switch (var19) {
               case 873040501:
                  oX.j((boolean)((int)-332110430L ^ true), 2, 100, 0);
               case 873040502:
               default:
                  return var26;
            }
         case -2125896291:
         default:
            return null;
         case -2125896290:
            return "false";
      }
   }

   private static int f(String var0) {
      int var2 = -187291007 * -426225539 - (450179999);
      switch (var2) {
         case -2120360611:
            bR.d(11, Double.longBitsToDouble(Long.parseUnsignedLong("5ksu7ajorcmt3", 32) ^ 6517772253381680035L));
         case -2120360610:
         default:
            int var1 = 0;
            var2 = (-349610019 ^ -1468504785 ^ 637959138) + (-2075147821);

            while (true) {
               switch (var2) {
                  case -374930719:
                     var1++;
                     var2 = (-349610019 ^ -1468504785 ^ 637959138)
                        + -2075147821;
                     break;
                  case -374930718:
                     return var1;
                  case -374930717:
                  default:
                     if (var1 < var0.length()) {
                        var2 = 1187526537;
                        var2 = hL.ae(var2, -1272832468);
                     } else {
                        var2 = 2094898868 + (1825137710);
                     }
                     break;
                  case -374930716:
                     if (!Character.isWhitespace(var0.charAt(var1))) {
                        var2 = Math.max(Math.max(320730431, 1824054247), -1754496483)
                           ^ -2061510394;
                     } else {
                        var2 = 2144432380;
                        var2 = hL.af(var2, 1202373445);
                     }
                     break;
                  case -374930715:
                     sZ.J(
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(-1090519040),
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(-1090519040)
                     );
                     oy.l(Float.intBitsToFloat(0), 2, 0);
                     var2 = 1334116387;
                     var2 = hL.ad(var2, -1563724248);
               }
            }
      }
   }

   private int g() {
      int var1 = Math.max(-2096616094, 1178668167) ^ -492347837;

      while (true) {
         switch (var1) {
            case -1528409405:
               if (this.B.isEmpty()) {
                  var1 = Math.max(Math.max(356306923, -1251412875), -1384133912)
                     + (-1884716326);
               } else {
                  var1 = Math.max(2029172061, 1077848733) + 737385834;
               }
               break;
            case -1528409404:
            default:
               if (this.e() == null) {
                  var1 = -410663706;
                  var1 = hL.br(var1, 362838550);
               } else {
                  var1 = Math.max(Math.max(356306923, -1251412875), -1384133912)
                     + (-1884716326);
               }
               break;
            case -1528409403:
               return 1;
            case -1528409402:
               vE.k(
                  0,
                  1,
                  1,
                  100,
                  255,
                  255,
                  4,
                  0,
                  10
               );
               var1 = Math.max(-16628721 - -55971721, 401672890)
                     * -2036701377
                     / 2
                  - -1389575477;
               break;
            case -1528409401:
               return Math.min(8, this.B.size());
         }
      }
   }

   private int h(int var1) {
      return Math.max(0, Math.min(this.C - var1 + (1), this.B.size() - var1));
   }

   private void i(boolean var1) {
      int var6 = 508623832;
      var6 = hL.aX(var6, 2025832117);
      String var2;

      var6 = switch (var6) {
         case -2069179884 -> throw null;
         default -> {
            var2 = this.e();
            if (var2 != null) {
               var6 = 446234317;
               yield hL.aP(var6, -643150676);
            } else {
               yield Math.max(1178600314, 1806755541) - 277664768;
            }
         }
      };

      while (true) {
         switch (var6) {
            case 1529090773:
               if (this.B.isEmpty()) {
                  var6 = -1978630063;
                  var6 = hL.aR(var6, -205685744);
               } else {
                  var6 = 1476771467;
                  var6 = hL.aQ(var6, 877786976);
               }
               break;
            case 1529090774:
               mT var3 = this.B.get(this.C);
               if (!var3.e()) {
                  var6 = Math.max((360455750) + -959852034, 2120106000) * 921555201
                        - (282548434)
                     ^ -1574304318;
               } else {
                  var6 = 1032551863;
                  var6 = hL.aS(var6, -724673574);
               }

               Module var4;
               switch (var6) {
                  case -1400245508:
                  default:
                     this.j(var3.d().getName());
                     return;
                  case -1400245507:
                     var4 = var3.c();
                     if (var4 == null) {
                        var6 = -2018561020;
                        var6 = hL.aU(var6, 1247686061);
                     } else {
                        var6 = 1671098098;
                        var6 = hL.aT(var6, -977488661);
                     }
                     break;
                  case -1400245506:
                     throw null;
               }

               while (true) {
                  switch (var6) {
                     case 670303665:
                        MinecraftClient var5 = MinecraftClient.getInstance();
                        if (var5 != null) {
                           var6 = -528677554 - -63803285
                              ^ -1739054257;
                        } else {
                           var6 = ((35586869) + 1980397376) * (-1878578227)
                              + (571932922);
                        }

                        while (true) {
                           switch (var6) {
                              case 2081601451:
                                 return;
                              case 2081601452:
                              default:
                                 var5.setScreen(new ModuleScreen(var4, this, this.u));
                                 var6 = 35586869;
                                 var6 = hL.aW(var6, -1559210961);
                                 break;
                              case 2081601453:
                                 vS.p(
                                    2,
                                    1,
                                    0,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("a66n2ltev2lbf", 32) ^ -7139645016419248785L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3n9pk0b1s52l", 32) ^ 134326923619603541L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("84v6q4co9rrfe", 32) ^ 4439663177354833390L)
                                 );
                                 var6 = 2104199075 - 210914656 ^ 245970153;
                           }
                        }
                     case 670303666:
                        if (var1) {
                           var6 = 676510469;
                           var6 = hL.aV(var6, -1131856378);
                        } else {
                           var6 = (Math.max(-1051832959, 1845063688) ^ 718848808)
                              - 523087211;
                        }
                        break;
                     case 670303667:
                        throw null;
                     case 670303668:
                     default:
                        return;
                     case 670303669:
                        var4.toggle();
                        this.k();
                        return;
                  }
               }
            case 1529090775:
               ct.n(2, 6, 1);
               jI.g(
                  12,
                  2,
                  10,
                  1,
                  6,
                  2
               );
               return;
            case 1529090776:
               return;
            case 1529090777:
            default:
               this.j(var2);
               return;
         }
      }
   }

   private void j(String var1) {
      int var3 = (1003672548 + 380856818) / (11) - 554816252;
      CommandResult var2;

      var3 = switch (var3) {
         default -> {
            var2 = this.t.dispatch(var1);
            if (var2.ok()) {
               yield (508926013 ^ -1724404536 ^ 603205392)
                  + 746756973
                  - 894409003;
            } else {
               var3 = -30225340;
               yield hL.v(var3, 1286725613);
            }
         }
         case -428949945 -> throw null;
      };

      while (true) {
         switch (var3) {
            case -1681318363:
               this.E = var2.error();
               var3 = 107029880;
               var3 = hL.x(var3, 910712382);
               break;
            case -1681318362:
               return;
            case -1681318360:
               InvUtils.move();
            case -1681318361:
            default:
               this.E = null;
               this.k();
               var3 = 107029880;
               var3 = hL.w(var3, -1155411452);
         }
      }
   }

   private void k() {
      int var2 = (-992741303) * 260040083 - -762954809;
      MinecraftClient var1;

      var2 = switch (var2) {
         default -> {
            var1 = MinecraftClient.getInstance();
            if (var1 != null) {
               yield (-958638470) / 2
                  - (979334469)
                  + -703300766
                  + (-1686749451);
            } else {
               yield ((-713637187) - -2032327412 - (-236096500)) * (709929069)
                  + (-1805161203);
            }
         }
         case 1132569381 -> throw null;
      };

      while (true) {
         switch (var2) {
            case 446263372:
               eJ.l(Float.intBitsToFloat(1065353216));
            case 446263375:
            default:
               if (var1.currentScreen == this) {
                  var2 = (374591200 * 769255563 + -500354939) * (605628137)
                     + 1941286048;
               } else {
                  var2 = (-713637187 - (-2032327412) - (-236096500))
                        * 709929069
                     + -1805161203;
               }
               break;
            case 446263373:
               this.close();
               var2 = ((-713637187) - -2032327412 - -236096500) * (709929069)
                  + (-1805161203);
               break;
            case 446263374:
               return;
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var7 = -1257073382;
      var7 = hL.cv(var7, -412093692);

      while (true) {
         switch (var7) {
            case -1707691234:
            default:
               boolean var5 = GuiDraw.useStyle(this.u);
               var7 = 857808906 * 1516933631 ^ -2070944263;

               while (true) {
                  switch (var7) {
                     case -37259762:
                        return;
                     case -37259761:
                     default:
                        try {
                           this.l(context, mouseX, mouseY, deltaTicks);
                        } catch (Throwable var14) {
                           Throwable var10000 = var14;
                           var7 = -848215531;
                           var7 = hL.cu(var7, -647861594);
                           switch (var7) {
                              case -1568631148:
                              default:
                                 label111:
                                 while (true) {
                                    boolean var10 = false /* VF: Semaphore variable */;

                                    Throwable var6;
                                    try {
                                       var10 = true;
                                       var6 = var10000;
                                       var10 = false;
                                    } finally {
                                       if (var10) {
                                          var7 = -848215531;
                                          var7 = hL.cu(var7, -647861594);
                                          switch (var7) {
                                             case -1568631149:
                                                break label111;
                                             case -1568631148:
                                             default:
                                                continue;
                                          }
                                       }
                                    }

                                    var7 = -1117570720;
                                    var7 = hL.ct(var7, 1435379039);

                                    while (true) {
                                       switch (var7) {
                                          case 1179184812:
                                          default:
                                             GuiDraw.restoreStyle(var5);
                                             throw var6;
                                          case 1179184813:
                                             dt.a();
                                             aX.l(
                                                Float.intBitsToFloat(1073741824),
                                                (boolean)(0),
                                                (boolean)(0),
                                                (boolean)(0),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("9hg2103rmm22d", 32) ^ -2823685493954508723L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("9e8lmjp07nvnd", 32) ^ -2951345814984982803L),
                                                (boolean)(1),
                                                (boolean)(1)
                                             );
                                             var7 = (-499165946 ^ 1130846121 ^ -1146842049)
                                                   + (-1799983819)
                                                ^ -1668419734;
                                       }
                                    }
                                 }
                              case -1568631149:
                                 tm.t(-15336, 10, 0);
                                 uw.d(
                                    Float.intBitsToFloat(1073741824),
                                    Float.intBitsToFloat(1056964608),
                                    Float.intBitsToFloat(-1082130432)
                                 );
                                 return;
                           }
                        }

                        var7 = 1463529312;
                        var7 = hL.cr(var7, 1590559473);
                        break;
                     case -37259760:
                        ua.r(
                           Double.longBitsToDouble(Long.parseUnsignedLong("auqnl0omeo9p", 32) ^ 5006691790647419193L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cvs9vihjsk7bb", 32) ^ -1152570123001127573L)
                        );
                        var7 = 1515525915;
                        var7 = hL.cq(var7, 226200223);
                        break;
                     case -37259759:
                        GuiDraw.restoreStyle(var5);
                        var7 = 2068515878;
                        var7 = hL.cs(var7, -979093707);
                  }
               }
            case -1707691233:
               pq.f(
                  3,
                  11,
                  -5,
                  1000,
                  2,
                  1,
                  Float.intBitsToFloat(1073741824)
               );
               var7 = -412906739;
               var7 = hL.cp(var7, -2143580836);
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void l(DrawContext var1, int var2, int var3, float var4) {
      int var18 = Math.max(
            ((-69701110) * 1424806675 - 91824844) * (2082073085), 1197778906
         )
         ^ 1289112886;

      while (true) {
         switch (var18) {
            case 196274922:
               float var5 = this.x.a(Float.intBitsToFloat(1065353216));
               this.F = var5;
               var1.fill(
                  0, 0, this.width, this.height, GuiDraw.fade(1342177280, var5)
               );
               if (this.e() != null) {
                  var18 = -2012092615;
                  var18 = hL.c(var18, -333390306);
               } else {
                  var18 = (1994000443) - 810329787 + -995014764;
               }

               int var10000;
               switch (var18) {
                  case 188655892:
                     var10000 = 0;
                     var18 = -1000725653;
                     var18 = hL.d(var18, 2101422934);
                     break;
                  case 188655893:
                     return;
                  case 188655894:
                  default:
                     var10000 = 1;
                     var18 = Math.max((-1000725653) + 1817186419, -1956080199)
                        - (2117654411);
               }

               int[] var7;
               switch (var18) {
                  case -1301193644:
                     vS.g(Double.longBitsToDouble(Long.parseUnsignedLong("8b9rfl7ca3d5h", 32) ^ -4204268951852436303L), (boolean)((int)-327845930L ^ true));
                  case -1301193645:
                  default:
                     int var6 = var10000;
                     var7 = nu.k(this.width, this.height, this.u.rowHeight(), UiFont.lineHeight(), this.B.size(), this.C, (boolean)var6, var2, var3);
                     if (var7 != null) {
                        var18 = Math.max(
                              ((-1735950544) + -1342341834 ^ 783106438)
                                 + 13646232,
                              1780539617
                           )
                           ^ 2053141120;
                     } else {
                        var18 = -1027736352;
                        var18 = hL.e(var18, -238119464);
                     }
               }

               label409:
               while (true) {
                  switch (var18) {
                     case 272667232:
                        var10000 = this.s();
                        var18 = 1809923338 / 5 + -2049120631;
                        break label409;
                     case 272667233:
                     default:
                        var10000 = var7[0];
                        var18 = (1809923338) / 5 + (-2049120631);
                        break label409;
                     case 272667234:
                        nf.f(4, (boolean)((int)799534064L ^ true));
                        uC.c();
                        var18 = (873006832 / 5 ^ 38610306)
                           + -1013907123
                           - (1830304936)
                           - -965705677;
                  }
               }

               switch (var18) {
                  case -1687135964:
                  default:
                     int var8 = var10000;
                     if (var7 != null) {
                        var18 = -1049086688;
                        var18 = hL.g(var18, 526013194);
                     } else {
                        var18 = -323401236;
                        var18 = hL.f(var18, -979038346);
                     }

                     switch (var18) {
                        case 1567697907:
                           throw null;
                        case 1567697908:
                           var10000 = this.t();
                           var18 = -1635654252;
                           var18 = hL.h(var18, 2033397073);
                           break;
                        case 1567697909:
                        default:
                           var10000 = var7[1];
                           var18 = (-1635654252 ^ 345296523 ^ -237987246)
                              + (-419867282);
                     }

                     while (true) {
                        switch (var18) {
                           case 1656686266:
                              fh.e();
                              var18 = -123651832;
                              var18 = hL.a(var18, 1897503469);
                              break;
                           case 1656686267:
                           default:
                              int var9 = var10000;
                              if (var8 > 0) {
                                 var18 = (-1876540589) - 972112458 - 1811169433;
                              } else {
                                 var18 = 171228670;
                                 var18 = hL.i(var18, 1830205225);
                              }

                              while (true) {
                                 switch (var18) {
                                    case -364855189:
                                       var10000 = this.u();
                                       var18 = ((1173194039) + (-787226783) ^ 1438826471)
                                          - -337460149
                                          - (-1593855606)
                                          - -2091359292;
                                       break;
                                    case -364855188:
                                       return;
                                    case -364855187:
                                       br.h(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("1av9hmos077ur", 32) ^ 1548448505578889179L),
                                          -12.0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("9ru697dc2bieu", 32) ^ -6766437183405045282L),
                                          -0.5,
                                          (boolean)(1),
                                          (boolean)((int)359597282L ^ true),
                                          -1,
                                          32
                                       );
                                       tS.n();
                                       var18 = (220086480 * 1609800841 - 1579004118)
                                             / 3
                                          - (-1864229385);
                                       continue;
                                    case -364855186:
                                       var10000 = var7[2];
                                       var18 = 1173194039;
                                       var18 = hL.m(var18, -853902148);
                                       break;
                                    case -364855185:
                                       if (var7 != null) {
                                          var18 = 231829618;
                                          var18 = hL.l(var18, 158416251);
                                       } else {
                                          var18 = 1532712198;
                                          var18 = hL.k(var18, -1159197082);
                                       }
                                       continue;
                                    case -364855184:
                                    default:
                                       if (var9 <= 0) {
                                          var18 = 171228670;
                                          var18 = hL.j(var18, 1595159107);
                                       } else {
                                          var18 = 20727915 + (-390591298)
                                             ^ 1880873588
                                             ^ 1940868914;
                                       }
                                       continue;
                                 }

                                 switch (var18) {
                                    case 847839717:
                                       ln.l(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("48l6v914r73ga", 32) ^ 320001075110448650L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("9817tktvvcv6n", 32) ^ -3169129341913760553L)
                                       );
                                       return;
                                    case 847839718:
                                    default:
                                       int var10 = var10000;
                                       if (var7 != null) {
                                          var18 = -1782049284 - (921171017) - -731244520;
                                       } else {
                                          var18 = 477664200;
                                          var18 = hL.n(var18, 1121166265);
                                       }

                                       switch (var18) {
                                          case -1971975781:
                                          default:
                                             var10000 = var7[3];
                                             var18 = Math.max(-630815736, 451790101) ^ -217082388;
                                             break;
                                          case -1971975780:
                                             return;
                                          case -1971975779:
                                             var10000 = this.v();
                                             var18 = -630815736;
                                             var18 = hL.o(var18, -1451450078);
                                       }

                                       switch (var18) {
                                          case -371044104:
                                             throw null;
                                          case -371044103:
                                          default:
                                             int var11 = var10000;
                                             float[] var12 = nu.l(var10, var11, var8, var9, var5);
                                             if (var12 != null) {
                                                var18 = (-1228431605) / (6) * (439066397)
                                                   ^ 2099934908;
                                             } else {
                                                var18 = Math.max(
                                                      -1254667205 + (-487872985), 1262675815
                                                   )
                                                   - (1322238369);
                                             }

                                             float var73;
                                             switch (var18) {
                                                case -59562556:
                                                default:
                                                   var73 = var12[0];
                                                   var18 = Math.max((-1296495287) - -1918784121, -595694815)
                                                         * 329079393
                                                      + 269149368;
                                                   break;
                                                case -59562555:
                                                   fh.n(100);
                                                   lo.e(2.0, 2);
                                                   return;
                                                case -59562554:
                                                   var73 = Float.intBitsToFloat(1064682127)
                                                      + Float.intBitsToFloat(1025758992) * var5;
                                                   var18 = -1296495287;
                                                   var18 = hL.p(var18, -1351130820);
                                             }

                                             switch (var18) {
                                                case 1972003131:
                                                   mK.g(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("fpa6hb7a1tnau", 32) ^ -4852398414750622370L),
                                                      (boolean)((int)302330195L ^ true),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("2h5iflgt7p118", 32) ^ 2924612609157923880L)
                                                   );
                                                case 1972003130:
                                                default:
                                                   float var13 = var73;
                                                   if (var12 != null) {
                                                      var18 = -352332625;
                                                      var18 = hL.q(var18, -1893419183);
                                                   } else {
                                                      var18 = (Math.max(-488353747, 1602233954) ^ -984571731)
                                                            * (799082193)
                                                         - -36337923;
                                                   }

                                                   float var74;
                                                   switch (var18) {
                                                      case 314597889:
                                                         throw null;
                                                      case 314597890:
                                                         var74 = var10 + var8 / Float.intBitsToFloat(1073741824);
                                                         var18 = -1959010988;
                                                         var18 = hL.r(var18, 157973400);
                                                         break;
                                                      case 314597891:
                                                      default:
                                                         var74 = var12[1];
                                                         var18 = 1688419255
                                                            - -163447009;
                                                   }

                                                   switch (var18) {
                                                      case 1851866264:
                                                      default:
                                                         float var14 = var74;
                                                         if (var12 != null) {
                                                            var18 = Math.max(
                                                                     (21424866) * (-1950555479),
                                                                     178222309
                                                                  )
                                                                  / (14)
                                                               ^ 931692450;
                                                         } else {
                                                            var18 = (-1703672603)
                                                                  * (182046381)
                                                                  * (-1999684813)
                                                               - (-901325604);
                                                         }

                                                         float var75;
                                                         switch (var18) {
                                                            case 927613077:
                                                               return;
                                                            case 927613078:
                                                            default:
                                                               var75 = var12[2];
                                                               var18 = Math.max(
                                                                     (532812820 + 2012825512) / 15,
                                                                     -225180351
                                                                  )
                                                                  + 1193682019;
                                                               break;
                                                            case 927613079:
                                                               var75 = var11 + var9 / Float.intBitsToFloat(1073741824);
                                                               var18 = Math.max(
                                                                     (532812820 + 2012825512) / (15),
                                                                     -225180351
                                                                  )
                                                                  + (1193682019);
                                                         }

                                                         switch (var18) {
                                                            case 1077060088:
                                                               as.c(1);
                                                               return;
                                                            case 1077060089:
                                                            default:
                                                               float var15 = var75;
                                                               Matrix3x2fStack var16 = var1.getMatrices();
                                                               var16.pushMatrix();
                                                               var18 = 1032965878;
                                                               var18 = hL.s(var18, -977022108);

                                                               while (true) {
                                                                  switch (var18) {
                                                                     case 652628367:
                                                                        return;
                                                                     case 652628368:
                                                                        bp.c(
                                                                           Double.longBitsToDouble(Long.parseUnsignedLong("1s3p26fag8cqe", 32) ^ -6778161308156808370L),
                                                                           Double.longBitsToDouble(Long.parseUnsignedLong("5jclohq96dehm", 32) ^ 6463431337711155766L)
                                                                        );
                                                                        gn.t(
                                                                           100,
                                                                           -5,
                                                                           Double.longBitsToDouble(Long.parseUnsignedLong("ef34blfl0bb89", 32) ^ -2847247293923087095L)
                                                                        );
                                                                     case 652628369:
                                                                     default:
                                                                        break;
                                                                     case 652628370:
                                                                        var16.popMatrix();
                                                                        var18 = 1613584923;
                                                                        var18 = hL.t(var18, 1437873956);
                                                                        continue;
                                                                  }

                                                                  try {
                                                                     var16.translate(var14, var15);
                                                                     var16.scale(var13, var13);
                                                                     var16.translate(-var14, -var15);
                                                                     this.m(var1, var2, var3, var10, var11, var8, var9, var7);
                                                                  } catch (Throwable var25) {
                                                                     Throwable var76 = var25;
                                                                     var18 = (
                                                                           (280973851) + (-1127358305)
                                                                              ^ 1677853886
                                                                        )
                                                                        - (-990549027);
                                                                     switch (var18) {
                                                                        case -459683289:
                                                                        default:
                                                                           while (true) {
                                                                              boolean var21 = false /* VF: Semaphore variable */;

                                                                              Throwable var17;
                                                                              try {
                                                                                 var21 = true;
                                                                                 var17 = var76;
                                                                                 var21 = false;
                                                                              } finally {
                                                                                 if (var21) {
                                                                                    var18 = (
                                                                                          (280973851) + (-1127358305)
                                                                                             ^ 1677853886
                                                                                       )
                                                                                       - (-990549027);
                                                                                    switch (var18) {
                                                                                       case -459683289:
                                                                                       default:
                                                                                          continue;
                                                                                       case -459683288:
                                                                                          return;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              var18 = -1366189259;
                                                                              var18 = hL.u(var18, -1877517048);
                                                                              switch (var18) {
                                                                                 case 614109366:
                                                                                    throw null;
                                                                                 case 614109367:
                                                                                 default:
                                                                                    var16.popMatrix();
                                                                                    throw var17;
                                                                              }
                                                                           }
                                                                        case -459683288:
                                                                           return;
                                                                     }
                                                                  }

                                                                  var18 = (1827511416)
                                                                        / 9
                                                                        / (5)
                                                                     ^ 613285814;
                                                               }
                                                         }
                                                      case 1851866265:
                                                         qN.h(Long.parseUnsignedLong("29hk34j7b0gfs", 32) ^ 2649949624863834621L);
                                                         iQ.o(
                                                            (boolean)((int)-1078866109L ^ true),
                                                            -1,
                                                            (boolean)(0),
                                                            -1,
                                                            -6
                                                         );
                                                         return;
                                                   }
                                             }
                                       }
                                 }
                              }
                        }
                     }
                  case -1687135963:
                     return;
               }
            case 196274923:
               this.close();
               return;
            case 196274924:
            default:
               if (!GuiSettings.get().palette.get()) {
                  var18 = (-1140436689 + (1123834215) ^ 1855317515) * (1794815937)
                     - (-1414794094)
                     - 113778144;
               } else {
                  var18 = 465050920;
                  var18 = hL.b(var18, -1508786009);
               }
               break;
            case 196274925:
               qk.g(Double.longBitsToDouble(Long.parseUnsignedLong("5hjsmmb87r21l", 32) ^ 1787813271835609141L));
               eH.M(Long.parseUnsignedLong("b2u43o7jklmjr", 32) ^ -5658628062958658950L, Long.parseUnsignedLong("1jr4isi4ha0o7", 32) ^ 1868029455701967622L);
               var18 = Math.max(
                     -519405424 - 1384834726, -467264071
                  )
                  + -1526770682;
         }
      }
   }

   private void m(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, int[] var8) {
      int var22 = -2055525419;
      var22 = hL.bx(var22, -1618633544);

      while (true) {
         switch (var22) {
            case 990744071:
            default:
               int var9 = this.u.rowHeight();
               int var10 = this.u.radius();
               GuiDraw.shadow(var1, var4, var5, var6, var7, var10, Float.intBitsToFloat(1058642330) * this.F);
               GuiDraw.roundedRect(var1, var4, var5, var6, var7, var10, this.n(this.u.windowBackground()));
               if (var8 != null) {
                  var22 = ((789644308 - -480321550) * (-149703783) ^ -1346890901)
                     + (695105569);
               } else {
                  var22 = -55518796;
                  var22 = hL.bA(var22, 1958749986);
               }

               int var10000;
               switch (var22) {
                  case 275236185:
                     gM.a();
                  case 275236186:
                  default:
                     var10000 = var8[4];
                     var22 = 17878505;
                     var22 = hL.bB(var22, -1827552649);
                     break;
                  case 275236187:
                     var10000 = this.w();
                     var22 = 17878505;
                     var22 = hL.bC(var22, 720452551);
               }

               int var11;
               String var12;
               switch (var22) {
                  case 1334183399:
                  default:
                     var11 = var10000;
                     var12 = this.e();
                     if (var12 != null) {
                        var22 = 1805078908 + (622467752);
                     } else {
                        var22 = Math.max(-1019891330 ^ 1757238827, -124134878)
                           ^ 1747498496;
                     }
                     break;
                  case 1334183400:
                     CrystalAuraPlusPlusContract.hvhTarget();
                     return;
               }

               label368:
               while (true) {
                  label377: {
                     switch (var22) {
                        case -1867420638:
                           if (this.B.isEmpty()) {
                              var22 = 1354888508 - (-1072658155);
                           } else {
                              var22 = (1999536381 * -493176239 - (1737430459))
                                    / (5)
                                 + (-1901205070);
                           }
                           continue;
                        case -1867420637:
                           var10000 = var8[7];
                           var22 = 570414919
                                 * -785039381
                                 * (-135081139)
                              - 1651715963;
                           break;
                        case -1867420636:
                        default:
                           this.q(var1, var12, var4, var11, var6);
                           var22 = (-592808149 - -2045827367)
                                 * (324165373)
                                 / (4)
                              ^ -1956547740;
                           continue;
                        case -1867420635:
                           var10000 = var4 + 8;
                           var22 = 639980122;
                           var22 = hL.bV(var22, -1269980311);
                           break;
                        case -1867420634:
                           if (var8 != null) {
                              var22 = Math.max(
                                    -1877211769 + (161795220),
                                    -598181040
                                 )
                                 - 1269239597;
                           } else {
                              var22 = ((-184080781 - (1058956644)) / 7 / 9 ^ 883201309)
                                 + (-969215928);
                           }
                           continue;
                        case -1867420633:
                           int var13 = var11 + (var9 - UiFont.lineHeight()) / (2);
                           UiFont.draw(
                              var1,
                              "No match",
                              var4 + 9,
                              var13,
                              this.n(this.u.textMuted()),
                              (boolean)(0)
                           );
                           var22 = -592808149;
                           var22 = hL.bD(var22, -537413165);
                           continue;
                        case -1867420632:
                           if (var8 != null) {
                              var22 = (
                                    521057687 * -1566601827 * -1316567811 ^ 1941288171
                                 )
                                 - (-1161122407);
                           } else {
                              var22 = Math.max(744546784 ^ 701188422, 1786704606)
                                 - -30347161
                                 + -1211806950
                                 - -1822301848;
                           }
                           continue;
                        case -1867420631:
                           var10000 = this.g();
                           var22 = -131818795;
                           var22 = hL.bE(var22, 419178543);
                           break;
                        case -1867420630:
                           break label377;
                        case -1867420629:
                           var10000 = var8[5];
                           var22 = Math.max(
                                 -131818795 - (-259940673) - -528108206,
                                 -1116189142
                              )
                              ^ 1308796628;
                     }

                     int var23;
                     label360:
                     while (true) {
                        switch (var22) {
                           case 1763696654:
                              var23 = var10000;
                              if (var8 != null) {
                                 var22 = -1903040026;
                                 var22 = hL.bX(var22, -1845013198);
                              } else {
                                 var22 = 370347984;
                                 var22 = hL.bW(var22, 613257427);
                              }
                              break label360;
                           case 1763696655:
                              fh.m(Double.longBitsToDouble(Long.parseUnsignedLong("2o1t017vhjafk", 32) ^ -7784577466091591180L));
                              vi.a();
                              var22 = (-1193591183 ^ 1088801416 ^ -1706976553)
                                 - 1248245827
                                 - -628736258
                                 - -752920874;
                              break;
                           case 1763696656:
                           default:
                              var23 = var10000;
                              if (var8 != null) {
                                 var22 = -402048621;
                                 var22 = hL.bG(var22, -1368699076);
                              } else {
                                 var22 = -821910314;
                                 var22 = hL.bF(var22, -289327215);
                              }
                              break label360;
                        }
                     }

                     label356:
                     while (true) {
                        switch (var22) {
                           case 241120884:
                              var10000 = var8[8];
                              var22 = 1227667758;
                              var22 = hL.bY(var22, -965692072);
                              break label356;
                           case 241120885:
                              var10000 = this.h(var23);
                              var22 = (
                                    97060925 - -683653021
                                       ^ -1736874436
                                       ^ -1992670755
                                 )
                                 + 377585351
                                 + 1976359394;
                              break label356;
                           case 241120886:
                              var10000 = var5 + 8;
                              var22 = 1227667758;
                              var22 = hL.bZ(var22, -976490194);
                              break label356;
                           case 241120887:
                              nq.a();
                              var22 = -1135856253;
                              var22 = hL.bt(var22, 133699918);
                              break;
                           case 241120888:
                           default:
                              var10000 = var8[6];
                              var22 = (
                                    97060925 - (-683653021)
                                       ^ -1736874436
                                       ^ -1992670755
                                 )
                                 + 377585351
                                 + 1976359394;
                              break label356;
                        }
                     }

                     int var14;
                     int var15;
                     label352:
                     switch (var22) {
                        case -870715164:
                        default:
                           var14 = var10000;
                           var15 = -1;
                           if (var8 != null) {
                              var22 = Math.max(272353784 + 1372369047, 440843091)
                                    * -316236235
                                 + 1386550090;
                           } else {
                              var22 = -1383673569;
                              var22 = hL.bH(var22, -1186674684);
                           }
                           break;
                        case -870715163:
                           var14 = var10000;
                           if (var8 != null) {
                              var22 = 214843136;
                              var22 = hL.cb(var22, -1716533822);
                           } else {
                              var22 = -381479707;
                              var22 = hL.ca(var22, -934470494);
                           }

                           switch (var22) {
                              case 932110408:
                                 var10000 = var6 - 16;
                                 var22 = 492928009;
                                 var22 = hL.cd(var22, 1956720123);
                                 break;
                              case 932110409:
                                 vS.A(5.0, 1);
                              case 932110410:
                              default:
                                 var10000 = var8[9];
                                 var22 = 492928009;
                                 var22 = hL.cc(var22, -1776887155);
                           }

                           while (true) {
                              switch (var22) {
                                 case -127367567:
                                    nQ.f(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("527fh32bgupkh", 32) ^ 7997813601195746961L),
                                       1000,
                                       4,
                                       Double.longBitsToDouble(Long.parseUnsignedLong("csk6tq8cl5qh6", 32) ^ -1035584019857479130L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("cui8kfhcmtm47", 32) ^ -8137982002349549433L)
                                    );
                                    vE.m(
                                       2,
                                       2,
                                       8,
                                       2,
                                       0,
                                       9675,
                                       -1
                                    );
                                    var22 = -465451889;
                                    var22 = hL.bz(var22, 676215136);
                                    break;
                                 case -127367566:
                                 default:
                                    var15 = var10000;
                                    if (var8 != null) {
                                       var22 = Math.max(956142293, -1461327810)
                                             * 306561323
                                             * (-45495011)
                                          + 197067858
                                          - 1271711477;
                                    } else {
                                       var22 = (-721474923) / (4) ^ -1686405568;
                                    }
                                    break label352;
                              }
                           }
                        case -870715162:
                           nq.h(
                              Long.parseUnsignedLong("28bo0m7ovtba", 32) ^ 81478233548125544L,
                              Long.parseUnsignedLong("c9c2l434t4kat", 32) ^ -4273822447061282477L,
                              (boolean)(1),
                              100,
                              0,
                              10,
                              0,
                              0,
                              1
                           );
                           nA.c();
                           return;
                     }

                     label344:
                     while (true) {
                        int var24;
                        label332: {
                           switch (var22) {
                              case 1849996515:
                                 this.D = var15;
                                 this.y.b(0.0F);
                                 var22 = 1836600731;
                                 var22 = hL.bM(var22, -1691436406);
                                 continue;
                              case 1849996516:
                                 if (var15 >= 0) {
                                    var22 = Math.max((1724310841) - -1727115832, 771004934)
                                       + 1078991585;
                                 } else {
                                    var22 = ((1836600731) / 16 ^ -939073520)
                                       - (226480294)
                                       - 1393352504;
                                 }
                                 continue;
                              case 1849996517:
                              default:
                                 var15 = var8[13];
                                 var22 = ((20112238) - 823736284 ^ -1193627973)
                                    - -92385211;
                                 continue;
                              case 1849996518:
                                 var10000 = 30;
                                 var22 = 519972825
                                       / (6)
                                       / 7
                                       / 11
                                    + (-1002779963);
                                 break;
                              case 1849996519:
                                 if (var15 != this.D) {
                                    var22 = Math.max((-1206104771) - 366889697, 1361756293)
                                          / (8)
                                       ^ 1684139251;
                                 } else {
                                    var22 = ((1836600731) / (16) ^ -939073520)
                                       - 226480294
                                       - 1393352504;
                                 }
                                 continue;
                              case 1849996520:
                                 var10000 = var8[10];
                                 var22 = 519972825
                                       / 6
                                       / 7
                                       / (11)
                                    + (-1002779963);
                                 break;
                              case 1849996521:
                                 var24 = 0;
                                 var22 = Math.max(-1633397825, -354988456) / 16
                                    + (-934258688)
                                    - (1440221049);
                                 break label332;
                              case 1849996522:
                                 throw null;
                              case 1849996523:
                                 nZ var96 = this.y;
                                 if (var15 >= 0) {
                                    var22 = 484635368;
                                    var22 = hL.bO(var22, 259641407);
                                 } else {
                                    var22 = -976135275;
                                    var22 = hL.bN(var22, -1125320344);
                                 }

                                 float var10001;
                                 label288:
                                 while (true) {
                                    switch (var22) {
                                       case -1389967839:
                                          gp.f(10, 1);
                                          var22 = -1495321151 / 2 ^ -1297459677;
                                          break;
                                       case -1389967838:
                                       default:
                                          var10001 = Float.intBitsToFloat(1065353216);
                                          var22 = -1039592999;
                                          var22 = hL.bP(var22, 1634492430);
                                          break label288;
                                       case -1389967837:
                                          var10001 = Float.intBitsToFloat(0);
                                          var22 = -1039592999;
                                          var22 = hL.bQ(var22, -1002447606);
                                          break label288;
                                    }
                                 }

                                 switch (var22) {
                                    case -1057855222:
                                    default:
                                       float var16 = var96.a(var10001);
                                       int var17 = 0;
                                       var22 = Math.max(
                                             775759124 + -76922764 - (554636156), -1384117896
                                          )
                                          - 240523242;

                                       label283:
                                       while (true) {
                                          switch (var22) {
                                             case -96323038:
                                             default:
                                                if (var17 >= var23) {
                                                   var22 = -592808149;
                                                   var22 = hL.bR(var22, 199803998);
                                                   continue label368;
                                                }

                                                var22 = -2022258042 + 1647243903 + 278691103;
                                                continue;
                                             case -96323037:
                                                GrimCombatCoordinator.sentActionCount();
                                             case -96323036:
                                          }

                                          int var18 = var14 + var17;
                                          mT var10002 = this.B.get(var18);
                                          if (var18 == this.C) {
                                             var22 = -519281288;
                                             var22 = hL.bS(var22, 772877678);
                                          } else {
                                             var22 = (
                                                      Math.max(-1145187426, 1633871046) / (13)
                                                         - 538957597
                                                   )
                                                   / 7
                                                + (-995392259);
                                          }

                                          int var10003;
                                          switch (var22) {
                                             case -1054431574:
                                                var10003 = 0;
                                                var22 = 693559614 * -1066241333 ^ 1665876697;
                                                break;
                                             case -1054431572:
                                                dt.n(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(1092616192));
                                                dt.o();
                                             case -1054431573:
                                             default:
                                                var10003 = 1;
                                                var22 = 693559614 * (-1066241333)
                                                   ^ 1665876697;
                                          }

                                          while (true) {
                                             float var10004;
                                             switch (var22) {
                                                case 646281971:
                                                default:
                                                   if (var18 == this.D) {
                                                      var22 = ((604979543) - (105404915))
                                                            / (2)
                                                            * -685827645
                                                         ^ -168560307
                                                         ^ -580058833;
                                                   } else {
                                                      var22 = Math.max(
                                                               (-1628829212) + -89177548, -105054188
                                                            )
                                                            - 2132990768
                                                            - (-2106579035)
                                                         ^ -559118391;
                                                   }
                                                   continue;
                                                case 646281972:
                                                   var10004 = var16;
                                                   var22 = 1206122123 - (1844279628) + (-1317343807)
                                                      ^ 1432459068;
                                                   break;
                                                case 646281973:
                                                   throw null;
                                                case 646281974:
                                                   var10004 = Float.intBitsToFloat(0);
                                                   var22 = 1206122123;
                                                   var22 = hL.bT(var22, 2065962225);
                                             }

                                             switch (var22) {
                                                case -569312197:
                                                   throw null;
                                                case -569312196:
                                                default:
                                                   this.r(var1, var10002, (boolean)var10003, var10004, var11 + var17 * var9, var4, var6);
                                                   var17++;
                                                   var22 = 775759124;
                                                   var22 = hL.bU(var22, 70536304);
                                                   continue label283;
                                             }
                                          }
                                       }
                                    case -1057855221:
                                       throw null;
                                 }
                           }

                           switch (var22) {
                              case -1001654482:
                                 eJ.j(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1mgnu2c1mfks5", 32) ^ 2644455288834872197L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("f776m6ltg3m7m", 32) ^ -3711856467674801930L)
                                 );
                                 oX.s(0, -2);
                                 return;
                              case -1001654481:
                              default:
                                 var24 = var10000;
                                 this.w.setBounds(var23, var14, var15, var24);
                                 this.w.render(var1, var2, var3, this.u);
                                 if (this.E != null) {
                                    var22 = 1754885874;
                                    var22 = hL.ce(var22, 1331121434);
                                 } else {
                                    var22 = Math.max(-1920808847, -1755386896) + (-641279620);
                                 }
                           }
                        }

                        label317:
                        while (true) {
                           String var98;
                           switch (var22) {
                              case 1898300777:
                                 throw null;
                              case 1898300778:
                                 var98 = this.E;
                                 var22 = 1209202998;
                                 var22 = hL.cf(var22, -1764973775);
                                 break;
                              case 1898300779:
                                 int var25 = var11 + var24 * var9;
                                 if (var2 >= var4) {
                                    var22 = (-1040579805 + (-2060430707))
                                          * -365063703
                                          * 81582161
                                          * 653018077
                                       + 398278082;
                                 } else {
                                    var22 = 1732420464 * (-157713481) - -1181806113;
                                 }

                                 while (true) {
                                    switch (var22) {
                                       case 1770689328:
                                          if (var3 < var25 + var9) {
                                             var22 = 524558803;
                                             var22 = hL.bK(var22, 962113190);
                                          } else {
                                             var22 = 1732420464;
                                             var22 = hL.bJ(var22, 1823010512);
                                          }
                                          break;
                                       case 1770689329:
                                          var24++;
                                          var22 = Math.max(-1633397825, -354988456) / (16)
                                             + -934258688
                                             - (1440221049);
                                          continue label317;
                                       case 1770689330:
                                       default:
                                          if (var2 < var4 + var6) {
                                             var22 = (-800633049) * 379416977 - -306939676;
                                          } else {
                                             var22 = 1732420464 * -157713481 - -1181806113;
                                          }
                                          break;
                                       case 1770689331:
                                          if (var3 >= var25) {
                                             var22 = Math.max(637529368 / 12 * (-520385137), -1521104622)
                                                + 1007121495;
                                          } else {
                                             var22 = 1732420464 * (-157713481) - -1181806113;
                                          }
                                          break;
                                       case 1770689332:
                                          iO.p((boolean)((int)-193195593L ^ true), 6L, Long.parseUnsignedLong("dnmun8iacp5eg", 32) ^ -2604251269949516336L);
                                          eH.f(10);
                                          var22 = -418920559;
                                          var22 = hL.by(var22, 1614990734);
                                          break;
                                       case 1770689333:
                                          var15 = var14 + var24;
                                          var22 = 1732420464;
                                          var22 = hL.bL(var22, -1977357581);
                                    }
                                 }
                              case 1898300780:
                                 var98 = "Enter: run  Shift+Enter: settings  Esc: close";
                                 var22 = 1209202998;
                                 var22 = hL.bu(var22, -288887184);
                                 break;
                              case 1898300781:
                              default:
                                 if (var24 >= var23) {
                                    var22 = (20112238 - (823736284) ^ -1193627973)
                                       - -92385211;
                                    continue label344;
                                 }

                                 var22 = -1713129883;
                                 var22 = hL.bI(var22, -1491575453);
                                 continue;
                           }

                           switch (var22) {
                              case 1197251035:
                              default:
                                 String var26 = var98;
                                 if (this.E != null) {
                                    var22 = (
                                             (1695151899) + (-203621072)
                                                ^ 2132763759
                                                ^ -1283938137
                                          )
                                          * (-994744289)
                                       + (344065876);
                                 } else {
                                    var22 = (-1115915317) - 296919057 + 603077494;
                                 }

                                 int var101;
                                 switch (var22) {
                                    case -809756881:
                                       pc.m(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("49qiot1tmcnll", 32) ^ 4965879294655356597L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5ehupc0hkk3go", 32) ^ 7545738707614699032L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("ecginglaept7n", 32) ^ -1854823866356140809L)
                                       );
                                       sL.b(
                                          (boolean)((int)571043801L ^ true),
                                          (boolean)((int)464695742L ^ true),
                                          (boolean)((int)1353229056L ^ true),
                                          (boolean)(1),
                                          (boolean)(1),
                                          (boolean)(0),
                                          (boolean)((int)1767614482L ^ true)
                                       );
                                    case -809756879:
                                    default:
                                       var101 = -2076592;
                                       var22 = ((445687115) / (15) ^ 400626229)
                                          - (-1133699558)
                                          - 813028903;
                                       break;
                                    case -809756880:
                                       var101 = this.u.textMuted();
                                       var22 = (445687115 / (15) ^ 400626229)
                                          - -1133699558
                                          - (813028903);
                                 }

                                 switch (var22) {
                                    case 692157997:
                                       throw null;
                                    case 692157998:
                                    default:
                                       int var27 = this.n(var101);
                                       if (var8 != null) {
                                          var22 = 99209803 / (5) ^ -2055716321;
                                       } else {
                                          var22 = 1089084005
                                             ^ -1634535224
                                             ^ -1225849092
                                             ^ -322869783;
                                       }

                                       switch (var22) {
                                          case -2074705482:
                                             GuiDraw.fade(-1, Float.intBitsToFloat(1065353216));
                                             return;
                                          case -2074705481:
                                          default:
                                             var10000 = var8[11];
                                             var22 = -2066993709;
                                             var22 = hL.bv(var22, 10142290);
                                             break;
                                          case -2074705480:
                                             var10000 = var11 + this.g() * var9 + 4;
                                             var22 = (
                                                   Math.max(-2066993709 * -260917269, 919519742)
                                                      ^ 285176952
                                                )
                                                - (1102820601);
                                       }

                                       switch (var22) {
                                          case -462028659:
                                          default:
                                             int var19 = var10000;
                                             if (var8 != null) {
                                                var22 = ((762831057) - (-1531993918)) * -1319115485
                                                   ^ 1691758719;
                                             } else {
                                                var22 = (-896398636 - -1213251108 + -1535171308)
                                                      / 15
                                                      / 16
                                                   ^ 1650169832;
                                             }

                                             switch (var22) {
                                                case -1645666960:
                                                   var10000 = var6 - 9 - (8);
                                                   var22 = (
                                                            Math.max(1188577078, 981102807)
                                                               - (1781708033)
                                                         )
                                                         / 7
                                                      ^ 787087844;
                                                   break;
                                                case -1645666959:
                                                   break label344;
                                                case -1645666958:
                                                default:
                                                   var10000 = var8[12];
                                                   var22 = 1188577078;
                                                   var22 = hL.bw(var22, 1045236147);
                                             }

                                             switch (var22) {
                                                case -736554405:
                                                default:
                                                   int var20 = var10000;
                                                   String var21 = GuiDraw.ellipsize(var26, var20);
                                                   UiFont.draw(
                                                      var1,
                                                      var21,
                                                      var4 + 9,
                                                      var19,
                                                      var27,
                                                      (boolean)(0)
                                                   );
                                                   GuiDraw.roundedBorder(var1, var4, var5, var6, var7, var10, this.n(this.u.border()));
                                                   return;
                                                case -736554404:
                                             }
                                          case -462028660:
                                             return;
                                       }
                                 }
                              case 1197251036:
                                 bY.l(Double.longBitsToDouble(Long.parseUnsignedLong("2sutk9b9vscsb", 32) ^ 7954399600343659403L));
                                 eH.K(8L, Long.parseUnsignedLong("6gu19q8r1d75h", 32) ^ -7527812759977106615L, Long.parseUnsignedLong("8c5cksov9cdon", 32) ^ -8784951781502863587L);
                                 return;
                           }
                        }
                     }
                  }

                  iO.a();
                  mK.k(
                     Double.longBitsToDouble(Long.parseUnsignedLong("79vojcsa1c160", 32) ^ 8430478360900404416L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("vi2a6gdu5utl", 32) ^ -5748763336671822923L),
                     (boolean)(1),
                     -1
                  );
                  return;
               }
            case 990744072:
               ZoomBridge.fov(Float.intBitsToFloat(0));
               uK.a();
               var22 = 947034716;
               var22 = hL.bs(var22, 1936452764);
         }
      }
   }

   private int n(int var1) {
      return GuiDraw.fade(var1, this.F);
   }

   private void o(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      GuiDraw.roundedRect(
         var1, var2 + (3), var3, var4 - (6), var5, this.u.controlRadius(), this.n(var6)
      );
   }

   private void p(DrawContext var1, int var2, int var3, int var4, int var5) {
      this.o(var1, var2, var3, var4, var5, this.u.sidebarSelected());
      GuiDraw.roundedRect(
         var1,
         var2 + 3,
         var3 + 4,
         2,
         var5 - (8),
         1,
         this.n(this.u.accent())
      );
   }

   private void q(DrawContext var1, String var2, int var3, int var4, int var5) {
      int var6 = this.u.rowHeight();
      this.p(var1, var3, var4, var5, var6);
      int var7 = var4 + (var6 - UiFont.lineHeight()) / (2);
      String var8 = GuiDraw.ellipsize("Enter runs: " + var2, var5 - 9 - (8));
      UiFont.draw(var1, var8, var3 + 9, var7, this.n(this.u.text()), (boolean)(0));
   }

   private void r(DrawContext var1, mT var2, boolean var3, float var4, int var5, int var6, int var7) {
      int var22 = 1544548218;
      var22 = hL.aK(var22, -756438226);
      int var8;
      switch (var22) {
         case -249479632:
            bR.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("cnomflqq7be6i", 32) ^ -3755210790014699310L),
               10.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("bgb4akbun9ke5", 32) ^ -8656891951071309371L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7kksasq8r9qd1", 32) ^ 8814541618585856417L),
               7.0,
               Double.longBitsToDouble(Long.parseUnsignedLong("f0b1eqkb501oc", 32) ^ -1140485112894322932L)
            );
            iC.j(0, 0, 256, -1);
         case -249479631:
         default:
            var8 = this.u.rowHeight();
            if (var3) {
               var22 = -1377645957;
               var22 = hL.ak(var22, -571394728);
            } else {
               var22 = -1215220980 - -129755845 - 1847945690;
            }
      }

      while (true) {
         label264: {
            int var9;
            int var10;
            int var11;
            Command var24;
            int[] var25;
            label243:
            switch (var22) {
               case 1361556471:
                  if (var4 > Float.intBitsToFloat(0)) {
                     var22 = 738841805 / 4 * -1990965287 - (1915406656);
                  } else {
                     var22 = 362203592;
                     var22 = hL.al(var22, 1279927208);
                  }
                  continue;
               case 1361556472:
                  var9 = var5 + (var8 - UiFont.lineHeight()) / 2;
                  var10 = var6 + 9;
                  var11 = var6 + var7 - 9;
                  if (var2.e()) {
                     var22 = -2051705324;
                     var22 = hL.am(var22, -1185673084);
                  } else {
                     var22 = (-980090411) * 1053937801 + 964368227;
                  }

                  switch (var22) {
                     case 479928928:
                        var24 = var2.d();
                        var25 = nu.n(var5, var8, UiFont.lineHeight(), var6, var7, 0, 0);
                        if (var25 != null) {
                           var22 = (1398239923) - -2010963562 ^ -1179562984;
                        } else {
                           var22 = 2026397909;
                           var22 = hL.aA(var22, -717536255);
                        }
                        break label243;
                     case 479928929:
                        break label264;
                     case 479928930:
                     default:
                        Module var12 = var2.c();
                        if (var12 == null) {
                           var22 = -1951979582;
                           var22 = hL.ao(var22, 2099862);
                        } else {
                           var22 = 542734697;
                           var22 = hL.an(var22, 1907261958);
                        }

                        while (true) {
                           switch (var22) {
                              case 1389448186:
                                 boolean var13 = var12.isActive();
                                 int var14 = var5 + (var8 - (7)) / 2;
                                 nZ var10000 = this.z
                                    .computeIfAbsent(var12.attachmentReference(), var0 -> new nZ(Float.intBitsToFloat(1098907648)));
                                 if (var13) {
                                    var22 = -1997239818 / 6 ^ 165514639;
                                 } else {
                                    var22 = 1323404085;
                                    var22 = hL.ap(var22, 366729221);
                                 }

                                 float var10001;
                                 switch (var22) {
                                    case -436909019:
                                       tn.c(10, 16, 0, (boolean)((int)1098275488L ^ true));
                                    case -436909018:
                                    default:
                                       var10001 = Float.intBitsToFloat(1065353216);
                                       var22 = Math.max(1122239058, -1478186725) - (-1361087983);
                                       break;
                                    case -436909017:
                                       var10001 = Float.intBitsToFloat(0);
                                       var22 = 1122239058;
                                       var22 = hL.aq(var22, 55367182);
                                 }

                                 String var16;
                                 label182:
                                 switch (var22) {
                                    case -1811640255:
                                    default:
                                       float var15 = var10000.a(var10001);
                                       GuiDraw.toggle(var1, var10, var14, 12, 7, var15, this.u, this.F);
                                       var10 += 16;
                                       if (var12.keybind.isSet()) {
                                          var22 = -886006522 + (2136719412);
                                       } else {
                                          var22 = Math.max(
                                                295116689 / (7)
                                                   + (-1123715192)
                                                   - -1862528705,
                                                -524973582
                                             )
                                             + (469739849);
                                       }

                                       String var87;
                                       switch (var22) {
                                          case 1250712890:
                                          default:
                                             var87 = GuiDraw.ellipsize(sP.b(var12.keybind), var7 * 2 / 5);
                                             var22 = Math.max((1533686627) / 14, -1716929706)
                                                   / 13
                                                ^ -2092538274
                                                ^ 45672331;
                                             break;
                                          case 1250712891:
                                             pq.k(Double.longBitsToDouble(Long.parseUnsignedLong("1kev3hd3lr8q1", 32) ^ 2723520587012875073L));
                                             uj.a();
                                          case 1250712889:
                                             var87 = "";
                                             var22 = 1533686627;
                                             var22 = hL.ar(var22, -662744055);
                                       }

                                       switch (var22) {
                                          case -2122443597:
                                             bB.k(
                                                2,
                                                -14801,
                                                (boolean)(0),
                                                Float.intBitsToFloat(1120403456),
                                                1000
                                             );
                                             cg.c(2);
                                          case -2122443596:
                                          default:
                                             var16 = var87;
                                             if (var16.isEmpty()) {
                                                var22 = 100389292
                                                   - (902937819)
                                                   + -1985922446
                                                   + (-1032991447);
                                             } else {
                                                var22 = (-511454820) / 14 * (1310494957)
                                                   + (250138634)
                                                   + (532275164);
                                             }
                                             break label182;
                                       }
                                    case -1811640254:
                                       fO.a();
                                       return;
                                 }

                                 label220:
                                 while (true) {
                                    switch (var22) {
                                       case 473504875:
                                          var88 = UiFont.width(var16);
                                          var22 = (-1333732444 / (14) ^ -1999290654)
                                             - (-1839868892);
                                          break label220;
                                       case 473504876:
                                       default:
                                          var88 = 0;
                                          var22 = (-1333732444 / 14 ^ -1999290654) - (-1839868892);
                                          break label220;
                                       case 473504877:
                                          cF.d(
                                             -1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("2ml5chh9r21h9", 32) ^ 1487503495638615593L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("3l4c8man90gqn", 32) ^ 387741343944819543L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("9fqqsd7puun6j", 32) ^ 2890005196022176979L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("aoli6rsms59un", 32) ^ -7807474979640793129L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("43l6jratngo6g", 32) ^ 4743649243929534672L)
                                          );
                                          uA.k(
                                             256,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("636re59qtt5sv", 32) ^ 7033336371714365343L),
                                             -8,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("5lrjot6o84aai", 32) ^ -1941481444266071726L),
                                             -1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("b6sm0gvdgckku", 32) ^ -904448885420305762L)
                                          );
                                          var22 = (141951411 + (356520521)) * 1119144665
                                             - 1663154407
                                             + (-1183936645);
                                    }
                                 }

                                 int var17;
                                 int[] var18;
                                 switch (var22) {
                                    case -533622254:
                                       eT.d(0, 2, 1);
                                       iu.a();
                                    case -533622253:
                                    default:
                                       var17 = var88;
                                       var18 = nu.n(var5, var8, UiFont.lineHeight(), var6, var7, var17, 0);
                                       if (var18 != null) {
                                          var22 = (1523110224 ^ -1270602831 ^ 935149876)
                                                * 1005101669
                                             ^ -392507568;
                                       } else {
                                          var22 = -1024882249;
                                          var22 = hL.as(var22, 983173142);
                                       }
                                 }

                                 label215:
                                 while (true) {
                                    switch (var22) {
                                       case -588615081:
                                          eH.g(Long.parseUnsignedLong("98mge6149abc9", 32) ^ -7756871807653302901L, 2L);
                                          gt.t(2);
                                          var22 = 1384738885;
                                          var22 = hL.ag(var22, 1805834551);
                                          break;
                                       case -588615080:
                                          var89 = var11 - var10;
                                          if (var17 == 0) {
                                             var22 = -681105116 * -1943456119 * (-2124601591)
                                                - (-1715210741);
                                          } else {
                                             var22 = (((-357170171) - 240966609) / 15 ^ -1631761084)
                                                + (2100178017)
                                                - 1119293052;
                                          }
                                          break label215;
                                       case -588615079:
                                       default:
                                          var89 = var18[3];
                                          var22 = 1456947797;
                                          var22 = hL.at(var22, 579803892);
                                          break label215;
                                    }
                                 }

                                 while (true) {
                                    int var94;
                                    switch (var22) {
                                       case -1650858921:
                                          aw.a();
                                          sZ.u();
                                          var22 = 1796027205;
                                          var22 = hL.ah(var22, -195874735);
                                          continue;
                                       case -1650858920:
                                          var94 = var17 + 6;
                                          var22 = -1272095137;
                                          var22 = hL.av(var22, 1293253439);
                                          break;
                                       case -1650858919:
                                       default:
                                          var94 = 0;
                                          var22 = -1272095137;
                                          var22 = hL.au(var22, -2092303648);
                                          break;
                                       case -1650858918:
                                          int var19 = var89;
                                          String var20 = GuiDraw.ellipsize(var12.title, var19);
                                          if (!var13) {
                                             var22 = (
                                                   (614477897) * 299118949
                                                         - -1397963367
                                                         + -652712712
                                                      ^ -1689690145
                                                )
                                                + -1207099183;
                                          } else {
                                             var22 = 1143646861;
                                             var22 = hL.aw(var22, -1278645883);
                                          }

                                          while (true) {
                                             int var90;
                                             switch (var22) {
                                                case 1025973188:
                                                default:
                                                   if (var3) {
                                                      var22 = Math.max(
                                                            (1143646861) * 1465363031 ^ -1008291907,
                                                            -1222934819
                                                         )
                                                         ^ -1975753448;
                                                   } else {
                                                      var22 = (1054359995)
                                                            / 10
                                                            * (-1671407103)
                                                            * 1695946419
                                                         + -4271015;
                                                   }
                                                   continue;
                                                case 1025973189:
                                                   var90 = this.u.text();
                                                   var22 = -1851298128;
                                                   var22 = hL.ax(var22, -120845922);
                                                   break;
                                                case 1025973190:
                                                   var90 = this.u.textMuted();
                                                   var22 = -1851298128;
                                                   var22 = hL.ay(var22, -2016210531);
                                                   break;
                                                case 1025973191:
                                                   throw null;
                                             }
                                             var22 = switch (var22) {
                                                default -> {
                                                   int var21 = var90;
                                                   UiFont.draw(var1, var20, var10, var9, this.n(var21), (boolean)(0));
                                                   if (var17 > 0) {
                                                      var22 = -1153265899;
                                                      yield hL.az(var22, -735474203);
                                                   } else {
                                                      yield Math.max(
                                                            1498134863
                                                               * -994431131
                                                               * 1658798707
                                                               / (16),
                                                            -1869618007
                                                         )
                                                         + (-1711087819);
                                                   }
                                                }
                                                case 1459662776 -> throw null;
                                             };

                                             while (true) {
                                                switch (var22) {
                                                   case -1658717640:
                                                      throw null;
                                                   case -1658717639:
                                                   default:
                                                      UiFont.draw(
                                                         var1, var16, var11 - var17, var9, this.n(this.u.textMuted()), (boolean)((int)-2064593714L ^ true)
                                                      );
                                                      var22 = Math.max(
                                                            (1498134863)
                                                               * -994431131
                                                               * 1658798707
                                                               / (16),
                                                            -1869618007
                                                         )
                                                         + -1711087819;
                                                      break;
                                                   case -1658717638:
                                                      return;
                                                }
                                             }
                                          }
                                    }

                                    switch (var22) {
                                       case 1292707189:
                                       default:
                                          var89 -= var94;
                                          var22 = Math.max(1456947797, -1160025815) + 1187160581;
                                          break;
                                       case 1292707190:
                                          return;
                                    }
                                 }
                              case 1389448187:
                                 J.c(10, 2, 10);
                                 jA.b(2);
                                 var22 = Math.max(
                                       (1501080012 + 1332251430)
                                          / (7)
                                          / (2),
                                       -1083897443
                                    )
                                    ^ -1032351131;
                                 break;
                              case 1389448188:
                              default:
                                 return;
                           }
                        }
                  }
               case 1361556473:
               default:
                  this.p(var1, var6, var5, var7, var8);
                  var22 = Math.max(
                        Math.max(Math.max(362203592, 366552632), -653637952),
                        -60910483
                     )
                     ^ 1157535168;
                  continue;
               case 1361556474:
                  break label264;
               case 1361556475:
                  this.o(var1, var6, var5, var7, var8, GuiDraw.fade(this.u.rowHover(), var4));
                  var22 = Math.max(
                        Math.max(Math.max(362203592, 366552632), -653637952),
                        -60910483
                     )
                     ^ 1157535168;
                  continue;
            }

            int var91;
            label254:
            while (true) {
               switch (var22) {
                  case 1921326341:
                  default:
                     var91 = var25[4];
                     var22 = (-2106729801 * 874580367 + 1756763107 ^ 1406381194)
                        + -529222381;
                     break label254;
                  case 1921326342:
                     var91 = var11 - var10;
                     var22 = -2106729801;
                     var22 = hL.aB(var22, -974404352);
                     break label254;
                  case 1921326343:
                     oh.a();
                     ab.c(Double.longBitsToDouble(Long.parseUnsignedLong("5htd77djroeqj", 32) ^ 7423523434375428947L), 3);
                     var22 = -1498753412;
                     var22 = hL.ai(var22, 1166252581);
               }
            }

            label250:
            while (true) {
               switch (var22) {
                  case 234731689:
                  default:
                     int var26 = var91;
                     String var27 = GuiDraw.ellipsize(this.t.getPrefix() + var24.getName(), var26);
                     UiFont.draw(var1, var27, var10, var9, this.n(this.u.text()), (boolean)(0));
                     int var28 = UiFont.width(var27);
                     int[] var29 = nu.n(var5, var8, UiFont.lineHeight(), var6, var7, 0, var28);
                     if (var29 != null) {
                        var22 = -636278387;
                        var22 = hL.aC(var22, -241598322);
                     } else {
                        var22 = (
                                 Math.max(1128741508, 1290966898) / (8)
                                    - (-45732596)
                              )
                              * 1519210907
                           - 2027436630;
                     }

                     switch (var22) {
                        case 905787262:
                        default:
                           var91 = var29[5];
                           var22 = (-513273950) * (-1307930259) * 685725101
                              ^ 1325603944;
                           break;
                        case 905787263:
                           break label250;
                        case 905787264:
                           var91 = var10 + var28 + (6);
                           var22 = -513273950;
                           var22 = hL.aD(var22, -2044629790);
                     }

                     switch (var22) {
                        case -189430887:
                           throw null;
                        case -189430886:
                        default:
                           int var30 = var91;
                           if (var29 != null) {
                              var22 = 104473882;
                              var22 = hL.aF(var22, -405332950);
                           } else {
                              var22 = 274779673;
                              var22 = hL.aE(var22, 1006915190);
                           }

                           switch (var22) {
                              case -780828331:
                              default:
                                 var91 = var29[6];
                                 var22 = (-1667301222 / (9) ^ 1440172861)
                                    + 1367023636
                                    - -582883572;
                                 break;
                              case -780828330:
                                 break label250;
                              case -780828329:
                                 var91 = var11 - var30;
                                 var22 = (
                                       -1667301222 / 9
                                          ^ 1440172861
                                    )
                                    + (1367023636)
                                    - (-582883572);
                           }

                           int var31;
                           String var32;
                           switch (var22) {
                              case 358329553:
                                 ct.q(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("l350bf90c7vv", 32) ^ 5369592971958558719L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6m550of5m8isp", 32) ^ 6117190956667390873L),
                                    4,
                                    1000,
                                    3,
                                    9,
                                    1,
                                    15,
                                    1
                                 );
                                 nq.o(
                                    (boolean)((int)-205795381L ^ true),
                                    -1,
                                    1,
                                    -6,
                                    8,
                                    1,
                                    10,
                                    (boolean)((int)-327230060L ^ true),
                                    (boolean)(1),
                                    1,
                                    1,
                                    10,
                                    0,
                                    2,
                                    100,
                                    Long.parseUnsignedLong("edqr6iui02coj", 32) ^ -1807238023981485295L,
                                    Long.parseUnsignedLong("6d5lpnqem382p", 32) ^ 7392300066710593624L
                                 );
                              case 358329552:
                              default:
                                 var31 = var91;
                                 var32 = var24.getDescription();
                                 if (!var32.isEmpty()) {
                                    var22 = 1417951262;
                                    var22 = hL.aG(var22, 1863249960);
                                 } else {
                                    var22 = Math.max(
                                             1926480974 + 78563509 ^ -235368464, 1959769641
                                          )
                                          / (10)
                                       ^ 1693526600;
                                 }
                           }

                           while (true) {
                              switch (var22) {
                                 case 1868526923:
                                    fh.g();
                                    mD.n(
                                       (boolean)((int)968419941L ^ true),
                                       (boolean)(1),
                                       (boolean)(0),
                                       (boolean)((int)565561628L ^ true),
                                       (boolean)((int)-2004534148L ^ true),
                                       Float.intBitsToFloat(-1090519040)
                                    );
                                    return;
                                 case 1868526924:
                                    return;
                                 case 1868526925:
                                 default:
                                    if (var31 > 0) {
                                       var22 = 909431345;
                                       var22 = hL.aI(var22, 2095802810);
                                    } else {
                                       var22 = 1926480974;
                                       var22 = hL.aH(var22, -1741632594);
                                    }
                                    break;
                                 case 1868526926:
                                    String var33 = GuiDraw.ellipsize(var32, var31);
                                    UiFont.draw(var1, var33, var11 - UiFont.width(var33), var9, this.n(this.u.textMuted()), (boolean)((int)-1517012975L ^ true));
                                    var22 = 1926480974;
                                    var22 = hL.aJ(var22, 761672342);
                              }
                           }
                     }
                  case 234731690:
                     aw.i(2, 10);
                     ey.e(1, Float.intBitsToFloat(-1090519040));
                     var22 = 1676075574;
                     var22 = hL.aj(var22, -1440543660);
               }
            }
         }

         dq.d(-1, -1);
         return;
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      int var14 = 883940551;
      var14 = hL.ac(var14, -1860860208);

      while (true) {
         switch (var14) {
            case -1619555281:
            default:
               double var3 = click.x();
               double var5 = click.y();
               if (this.e() != null) {
                  var14 = 875026124 + (1425641959) - (-1035491538);
               } else {
                  var14 = 925241997;
                  var14 = hL.J(var14, 1060534926);
               }

               int var10000;
               label198:
               while (true) {
                  switch (var14) {
                     case -958807676:
                        var10000 = 0;
                        var14 = Math.max(-1077117784, 776351957) ^ 1285044882;
                        break label198;
                     case -958807675:
                     default:
                        var10000 = 1;
                        var14 = -1077117784;
                        var14 = hL.K(var14, -295952578);
                        break label198;
                     case -958807674:
                        fH.u(
                           -1,
                           -1,
                           5,
                           (boolean)(1),
                           -5,
                           (boolean)((int)-893974222L ^ true),
                           -1,
                           1,
                           -1,
                           15,
                           (boolean)(1),
                           (boolean)((int)-2021726743L ^ true),
                           -3,
                           0,
                           0,
                           2.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("259pb59pjpstj", 32) ^ -7113669625086413901L),
                           (boolean)((int)1993586177L ^ true),
                           10,
                           6,
                           16
                        );
                        bB.l(15);
                        var14 = Math.max(
                                 -756146322 - 538488199 + 1517612559,
                                 -1401410262
                              )
                              + (-1771631948)
                           ^ -324879518;
                  }
               }

               int var7;
               int[] var8;
               switch (var14) {
                  case 1658718791:
                  default:
                     var7 = var10000;
                     var8 = nu.k(this.width, this.height, this.u.rowHeight(), UiFont.lineHeight(), this.B.size(), this.C, (boolean)var7, var3, var5);
                     if (var8 != null) {
                        var14 = -1786551216;
                        var14 = hL.M(var14, -1124595415);
                     } else {
                        var14 = -2136320550;
                        var14 = hL.L(var14, 946251135);
                     }
                     break;
                  case 1658718792:
                     throw null;
               }

               label186:
               while (true) {
                  switch (var14) {
                     case -1350778758:
                        var10000 = this.x(var3, var5);
                        var14 = -59399878;
                        var14 = hL.Q(var14, 1701577648);
                        break label186;
                     case -1350778757:
                        oh.d(Double.longBitsToDouble(Long.parseUnsignedLong("edttdinuq4o9k", 32) ^ -1803782266021584588L), -1.0);
                     case -1350778759:
                     default:
                        if (var8[15] != 0) {
                           var14 = 1081841650;
                           var14 = hL.N(var14, -1966963527);
                        } else {
                           var14 = -257413353 * (443004797)
                              ^ 244672278
                              ^ -1511995311;
                        }
                        break;
                     case -1350778756:
                        var10000 = 0;
                        var14 = -59399878;
                        var14 = hL.P(var14, -2083323635);
                        break label186;
                     case -1350778755:
                        var10000 = 1;
                        var14 = -59399878;
                        var14 = hL.O(var14, -2073236554);
                        break label186;
                  }
               }

               while (true) {
                  switch (var14) {
                     case 611234201:
                        ci.t(
                           Double.longBitsToDouble(Long.parseUnsignedLong("c8cg3db92grlo", 32) ^ -4309378136112861512L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8vmknerub5oam", 32) ^ -3469294025634029226L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1c3hsaf4vg5rd", 32) ^ 1589274049076795245L),
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(-1082130432),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1kv5k09ocmijt", 32) ^ 1908598264673553021L)
                        );
                        var14 = -1660673593;
                        var14 = hL.G(var14, -2076176954);
                        break;
                     case 611234202:
                     default:
                        int var9 = var10000;
                        if (var9 == 0) {
                           var14 = (
                                    676777247 * (-1431607871)
                                       - (1484087268)
                                       + -1142315535
                                 )
                                 * (1521410757)
                              - 1690233646;
                        } else {
                           var14 = ((834880586) * -287023629 ^ -370016591)
                              - 1898910116;
                        }

                        while (true) {
                           switch (var14) {
                              case -1296942869:
                                 if (click.button() != 0) {
                                    var14 = -1073100831;
                                    var14 = hL.R(var14, -988616602);
                                 } else {
                                    var14 = (-1018243343 + (681889648) + (405273987))
                                          * -426526825
                                       ^ -1442638618
                                       ^ 986745718;
                                 }
                                 continue;
                              case -1296942868:
                                 if (var8 != null) {
                                    var14 = (-466500811) / 7 / 6
                                       - (1285835701);
                                 } else {
                                    var14 = 566821333 - 1863764197;
                                 }
                                 continue;
                              case -1296942867:
                                 throw null;
                              case -1296942866:
                              default:
                                 this.close();
                                 return (boolean)((int)1852282939L ^ true);
                              case -1296942865:
                                 return (boolean)(1);
                              case -1296942864:
                                 var10000 = this.w();
                                 var14 = Math.max(
                                       Math.max(1260797488 - (-301874608), 1245436734)
                                          + (-1168084728),
                                       343843304
                                    )
                                    ^ -784413213;
                                 break;
                              case -1296942863:
                                 var10000 = var8[4];
                                 var14 = 1260797488;
                                 var14 = hL.S(var14, 1736123222);
                           }

                           while (true) {
                              switch (var14) {
                                 case -960880374:
                                    sk.o(2, -1);
                                    var14 = 166345578;
                                    var14 = hL.H(var14, -646147009);
                                    break;
                                 case -960880373:
                                 default:
                                    int var10 = var10000;
                                    if (var5 < var10) {
                                       var14 = 1090080627;
                                       var14 = hL.T(var14, -1755639089);
                                    } else {
                                       var14 = (-1495750542 + -246477800)
                                             * 1620413679
                                             * 1526572459
                                          + (-2026282628);
                                    }

                                    label167:
                                    while (true) {
                                       switch (var14) {
                                          case 630033005:
                                             var10000 = var8[5];
                                             var14 = 1272523602;
                                             var14 = hL.V(var14, 765761031);
                                             break label167;
                                          case 630033006:
                                             if (var8 != null) {
                                                var14 = -632151166;
                                                var14 = hL.U(var14, 1915401006);
                                             } else {
                                                var14 = ((1900121838) - -811508400) * (-778087383)
                                                   ^ 1738293281;
                                             }
                                             break;
                                          case 630033007:
                                             var10000 = this.g();
                                             var14 = 1272523602;
                                             var14 = hL.W(var14, 780255553);
                                             break label167;
                                          case 630033008:
                                             com.nnpg.aliceclient.access.b.G.n(32);
                                             nQ.q(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("92ngeiiuorgo", 32) ^ -4937369657667719656L),
                                                1000,
                                                -8,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("en6k53e58nren", 32) ^ -3140551436802462249L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("fkra8pmts8qi0", 32) ^ -4207126428438468032L),
                                                -8
                                             );
                                             var14 = -1845034052 / (15) * (-1727864273)
                                                + (-835000519);
                                             break;
                                          case 630033009:
                                          default:
                                             this.w.focus();
                                             return (boolean)(1);
                                       }
                                    }

                                    int var11;
                                    switch (var14) {
                                       case -777135387:
                                          ey.c(
                                             -15121,
                                             -3,
                                             Float.intBitsToFloat(-1082130432)
                                          );
                                          ja.j(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("29bhnnfakoora", 32) ^ 7254797329617412970L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("88pnsl94vh41e", 32) ^ -8906153404762910674L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("8ktokf8ogge9b", 32) ^ -5366297915947468501L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("4ut4mtlfjkdfl", 32) ^ 5725366972543809013L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("eq1otq7ogtdn5", 32) ^ -1367091174354012443L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("acopmkj3328qv", 32) ^ -1857111815009262753L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("d30hh0garoam", 32) ^ 5083457355755938134L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("6vqc806iucrto", 32) ^ 8064126148443271096L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("204c4hf8c2dsm", 32) ^ 2297263020973307798L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1p3jb2grvcpsr", 32) ^ -6665772663879342181L)
                                          );
                                          return (boolean)(1);
                                       case -777135386:
                                       default:
                                          var11 = var10000;
                                          if (var8 != null) {
                                             var14 = (-123079157) - 1522529564 ^ -160087139;
                                          } else {
                                             var14 = -322445203;
                                             var14 = hL.X(var14, -1957011103);
                                          }
                                    }

                                    label161:
                                    while (true) {
                                       switch (var14) {
                                          case 1805599602:
                                          default:
                                             var10000 = var8[14];
                                             var14 = -230739643 + (1841263603) ^ 660300570;
                                             break label161;
                                          case 1805599603:
                                             var10000 = (int)((var5 - var10) / this.u.rowHeight());
                                             var14 = -230739643 + 1841263603 ^ 660300570;
                                             break label161;
                                          case 1805599604:
                                             GuiDraw.mix(
                                                -4,
                                                1000,
                                                Float.intBitsToFloat(0)
                                             );
                                             var14 = 446761095;
                                             var14 = hL.I(var14, 631757704);
                                       }
                                    }

                                    int var12;

                                    var14 = switch (var14) {
                                       default -> {
                                          var12 = var10000;
                                          if (var12 >= 0) {
                                             yield Math.max((-1521961530) - (833052964), 1452526022)
                                                + (808482515);
                                          } else {
                                             yield Math.max(
                                                      (-1327416758) * -315365571 + (793058105),
                                                      -1911340277
                                                   )
                                                   - (-798559433)
                                                ^ 2098076375;
                                          }
                                       }
                                       case 2024130083 -> throw null;
                                    };

                                    label156:
                                    while (true) {
                                       switch (var14) {
                                          case -1546531988:
                                             return (boolean)(1);
                                          case -1546531987:
                                             var10000 = var8[6];
                                             var14 = -1481204213;
                                             var14 = hL.ab(var14, 1816016313);
                                             break label156;
                                          case -1546531986:
                                             var10000 = this.h(var11);
                                             var14 = -1481204213 * -2029494617 - -544146243;
                                             break label156;
                                          case -1546531985:
                                             this.i((boolean)(0));
                                             return (boolean)(1);
                                          case -1546531984:
                                             if (this.B.isEmpty()) {
                                                var14 = 233400773
                                                      / (16)
                                                      * 484797711
                                                      * 1156353831
                                                   + -1569582864;
                                             } else {
                                                var14 = -346405918;
                                                var14 = hL.Z(var14, 385370658);
                                             }
                                             break;
                                          case -1546531983:
                                             if (var8 != null) {
                                                var14 = 621061176;
                                                var14 = hL.aa(var14, 701891771);
                                             } else {
                                                var14 = 553568086 * -1542548069 - (-1624640604);
                                             }
                                             break;
                                          case -1546531982:
                                             throw null;
                                          case -1546531981:
                                             return (boolean)(1);
                                          case -1546531980:
                                             if (var7 != 0) {
                                                var14 = -1064664014 / (4) + (-1280365982);
                                             } else {
                                                var14 = (808374511 - -826877370 ^ 620823326)
                                                   - -1599788473;
                                             }
                                             break;
                                          case -1546531979:
                                          default:
                                             if (var12 >= var11) {
                                                var14 = Math.max(
                                                         -1327416758 * (-315365571) + (793058105),
                                                         -1911340277
                                                      )
                                                      - (-798559433)
                                                   ^ 2098076375;
                                             } else {
                                                var14 = 819439146;
                                                var14 = hL.Y(var14, -2086428576);
                                             }
                                       }
                                    }

                                    switch (var14) {
                                       case 1408247408:
                                       default:
                                          int var13 = var10000;
                                          this.C = var13 + var12;
                                          this.i((boolean)((int)921485790L ^ true));
                                          return (boolean)(1);
                                       case 1408247409:
                                          sZ.a(
                                             Float.intBitsToFloat(-1082130432),
                                             Float.intBitsToFloat(-1082130432),
                                             (boolean)((int)-2020395307L ^ true)
                                          );
                                          aJ.a();
                                          return (boolean)((int)1001925990L ^ true);
                                    }
                              }
                           }
                        }
                  }
               }
            case -1619555280:
               sC.q(2);
               var14 = -790848352;
               var14 = hL.F(var14, 47829824);
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      int var9 = -1127872488 / (16) - -450325230;

      while (true) {
         switch (var9) {
            case 379833198:
               return sO.a();
            case 379833199:
               this.c(1);
               var9 = 741590870;
               var9 = hL.co(var9, -1731944763);
               break;
            case 379833200:
            default:
               if (verticalAmount > Double.longBitsToDouble(Long.parseUnsignedLong("8598tdd98hat7", 32) ^ -9032781130838266969L)) {
                  var9 = -448494783;
                  var9 = hL.cm(var9, 1655561633);
               } else {
                  var9 = 66887265;
                  var9 = hL.cl(var9, 283841829);
               }
               break;
            case 379833201:
               return (boolean)((int)946198816L ^ true);
            case 379833202:
               if (verticalAmount < Double.longBitsToDouble(Long.parseUnsignedLong("f6tntgeeogff8", 32) ^ -903255933515711000L)) {
                  var9 = -1418221681 * -643392113 * (410086119)
                     - 845016034
                     - 1726212790;
               } else {
                  var9 = 741590870;
                  var9 = hL.cn(var9, -1713636915);
               }
               break;
            case 379833203:
               this.c(-1);
               var9 = Math.max(741590870, -521321246) - 361757669;
         }
      }
   }

   public boolean keyPressed(KeyInput input) {
      int var5 = (((-509955317) - (-147669101)) * (-1829839951) + 23393054)
            * (1539481265)
         + -421717395;
      int var2;
      int var3;
      switch (var5) {
         case 1738956450:
            gD.X(0.0);
            cg.b(-8);
            return (boolean)((int)-47843574L ^ true);
         case 1738956451:
         default:
            var2 = input.key();
            var3 = input.modifiers();
            switch (var2) {
               case 256:
                  var5 = -1657522750;
                  var5 = hL.bd(var5, 856878737);
                  break;
               case 257:
                  var5 = 837869205 - 1834237697
                     ^ 1650108203
                     ^ -1170562569;
                  break;
               case 259:
                  var5 = ((1663266339) * (585709267) + (-893454494))
                        * (-272868943)
                     ^ 1814778511;
                  break;
               case 261:
                  var5 = ((1663266339) * (585709267) + -893454494) * (-272868943)
                     ^ 1814778511;
                  break;
               case 262:
                  var5 = 1663266339;
                  var5 = hL.be(var5, -1291796019);
                  break;
               case 263:
                  var5 = 1663266339;
                  var5 = hL.bf(var5, -1744795148);
                  break;
               case 264:
                  var5 = -593350495;
                  var5 = hL.bg(var5, -2086099003);
                  break;
               case 265:
                  var5 = -1892800554 / (14) / (9) * (977144797)
                     ^ -2052097357;
                  break;
               case 268:
                  var5 = 1663266339;
                  var5 = hL.bh(var5, 55520760);
                  break;
               case 269:
                  var5 = (1663266339 * 585709267 + -893454494) * (-272868943)
                     ^ 1814778511;
                  break;
               case 335:
                  var5 = 837869205 - 1834237697
                     ^ 1650108203
                     ^ -1170562569;
                  break;
               default:
                  var5 = Math.max(1598352715 ^ -647575981 ^ -1092579774, 1818026732)
                     + (-1331710374);
            }
      }

      while (true) {
         int var10000;
         switch (var5) {
            case 486316355:
               J.e(5510, 1000, 2, 13);
               var5 = -2001936235;
               var5 = hL.bb(var5, -1696614472);
               continue;
            case 486316356:
               return this.w.keyPressed(var2, var3);
            case 486316357:
               this.c(-1);
               return (boolean)((int)-261967767L ^ true);
            case 486316358:
               if ((var3 & 2) != 0) {
                  var5 = (419176026 + 359932796 ^ 952623690) * -193316303 + (-2140344210);
               } else {
                  var5 = 2061161384;
                  var5 = hL.bk(var5, -1210898564);
               }
               continue;
            case 486316359:
            default:
               this.close();
               return (boolean)(1);
            case 486316360:
               if ((var3 & 1) != 0) {
                  var5 = -100082861;
                  var5 = hL.bj(var5, 2016827196);
               } else {
                  var5 = -423651932;
                  var5 = hL.bi(var5, 641246990);
               }

               int var10001;
               switch (var5) {
                  case -1344825767:
                  default:
                     var10001 = 1;
                     var5 = (1661386638)
                        + (1143524602)
                        + -798990866
                        - (2035553676)
                        + (1069566775);
                     break;
                  case -1344825766:
                     return jk.g(
                        Double.longBitsToDouble(Long.parseUnsignedLong("37qab9kc99s9t", 32) ^ 8344408479084376381L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2oqtf4v4a6taa", 32) ^ 7812530564008998218L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ambgvqehflu20", 32) ^ -1500226632034879424L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("96u1n59kjf8bb", 32) ^ 3208875389794885995L),
                        (boolean)((int)392575736L ^ true)
                     );
                  case -1344825765:
                     var10001 = 0;
                     var5 = 1661386638 + 1143524602 + -798990866 - (2035553676) + 1069566775;
               }

               switch (var5) {
                  case 1039933472:
                     ua.z(Long.parseUnsignedLong("1pnhtaqacbe1v", 32) ^ 2080167519964215359L, Long.parseUnsignedLong("1mom3as00rgj1", 32) ^ -1973354365172171372L);
                     return (boolean)(0);
                  case 1039933473:
                  default:
                     this.i((boolean)var10001);
                     return (boolean)((int)-831214378L ^ true);
               }
            case 486316361:
               this.c(1);
               return (boolean)(1);
            case 486316362:
               var10000 = 1;
               var5 = 1341236747;
               var5 = hL.bl(var5, -1198169667);
               break;
            case 486316363:
               var10000 = 0;
               var5 = 1341236747;
               var5 = hL.bm(var5, 1105930995);
         }

         switch (var5) {
            case -1049217757:
            default:
               int var4 = var10000;
               if (var4 != 0) {
                  var5 = -177952726;
                  var5 = hL.bo(var5, 1667258913);
               } else {
                  var5 = 1535068485;
                  var5 = hL.bn(var5, -191496271);
               }
               break;
            case -1049217756:
               return oY.t((boolean)(0), (boolean)((int)-252782638L ^ true));
         }

         while (true) {
            switch (var5) {
               case 2052700219:
               default:
                  if (var2 != (65)) {
                     var5 = -1880751432;
                     var5 = hL.bp(var5, 829460176);
                  } else {
                     var5 = ((-248200833) + (-1878855964) + -13537986)
                           / 12
                        - (2063884175);
                  }
                  break;
               case 2052700220:
                  return super.keyPressed(input);
               case 2052700221:
                  if (var2 == 86) {
                     var5 = -248200833;
                     var5 = hL.bq(var5, -1489603428);
                  } else {
                     var5 = (1535068485 + (1228450777))
                           / (16)
                           * 1443310603
                        + (-1208277066);
                  }
                  break;
               case 2052700222:
                  py.o(8);
                  kM.q(Long.parseUnsignedLong("3vo1t9grsaijk", 32) ^ 4602746216735132276L);
                  var5 = 225679237;
                  var5 = hL.bc(var5, 790303675);
                  break;
               case 2052700223:
                  return this.w.keyPressed(var2, var3);
            }
         }
      }
   }

   public boolean charTyped(CharInput input) {
      int var2 = -1193889904;
      var2 = hL.aO(var2, -2099671065);

      while (true) {
         switch (var2) {
            case -712300154:
               this.w.focus();
               var2 = Math.max(-603656955, 1748382545) * 1890715401
                     + (106673051)
                     + (726225522)
                  ^ -1597168785;
               break;
            case -712300153:
            default:
               if (!this.w.isFocused()) {
                  var2 = 1484875759;
                  var2 = hL.aN(var2, -1832501396);
               } else {
                  var2 = Math.max(-603656955, 1748382545) * 1890715401
                        + (106673051)
                        + (726225522)
                     ^ -1597168785;
               }
               break;
            case -712300152:
               return (boolean)(0);
            case -712300151:
               return this.w.charTyped(input.codepoint(), input.modifiers());
         }
      }
   }

   private int s() {
      return Math.max(0, Math.min(400, this.width - 12));
   }

   private int t() {
      return (42)
         + this.g() * this.u.rowHeight()
         + 4
         + UiFont.lineHeight()
         + (8);
   }

   private int u() {
      return (this.width - this.s()) / 2;
   }

   private int v() {
      return Math.max(6, this.height / 5);
   }

   private int w() {
      return this.v() + 8 + 30 + (4);
   }

   private boolean x(double var1, double var3) {
      int var7 = Math.max((-601311398) - -249510820, -630610845) + -809182133;
      int var5;
      int var6;
      switch (var7) {
         case -1160982712:
            nd.f(Long.parseUnsignedLong("72lm858saiof1", 32) ^ -8166935057947779554L);
            return (boolean)((int)-592144069L ^ true);
         case -1160982711:
         default:
            var5 = this.u();
            var6 = this.v();
            if (var1 >= var5) {
               var7 = Math.max(
                     (-386306420) / 8 / (15), -1614790385
                  )
                  ^ -1384063730;
            } else {
               var7 = 953306423;
               var7 = hL.cC(var7, -1749312533);
            }
      }

      while (true) {
         int var10000;
         switch (var7) {
            case 1380859358:
               return (boolean)((int)-1381682922L ^ true);
            case 1380859359:
               if (var3 < var6 + this.t()) {
                  var7 = -1230878325;
                  var7 = hL.cE(var7, -567730750);
               } else {
                  var7 = 953306423;
                  var7 = hL.cD(var7, -2088525979);
               }
               continue;
            case 1380859360:
               var10000 = 1;
               var7 = -1916000784;
               var7 = hL.cF(var7, 1510653922);
               break;
            case 1380859361:
               if (var3 >= var6) {
                  var7 = 159271368 - (-646853698) + (-1072209386) - (-1646943679);
               } else {
                  var7 = 953306423 ^ -2077845965 ^ -289741081;
               }
               continue;
            case 1380859362:
            default:
               if (var1 < var5 + this.s()) {
                  var7 = Math.max(27162758, -1889209686) - 275577092
                     ^ -1551941021;
               } else {
                  var7 = 953306423 ^ -2077845965 ^ -289741081;
               }
               continue;
            case 1380859363:
               var10000 = 0;
               var7 = (-1916000784) * (164678639) * -1996588239
                  ^ 993901413
                  ^ -2075363319;
         }

         switch (var7) {
            case 1637989757:
               rp.e(
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)-303042313L ^ true),
                  (boolean)(1)
               );
               com.nnpg.aliceclient.access.b.t.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7b6mreedlrqai", 32) ^ 3874181394043103570L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("akaeaj8fdgtrh", 32) ^ -1573503831498000527L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9nnaanv1vsebh", 32) ^ 2606821946804812145L),
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6a1snubooopiq", 32) ^ 6554874852351436378L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4gbptcgg8sg4a", 32) ^ 8633186510944747658L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7fo1cmila4815", 32) ^ 8637953239765098533L),
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("90il6i9u2972p", 32) ^ -8049438235893130151L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5o556cp3tve6m", 32) ^ 2023425090818914518L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4c64t4piphfi7", 32) ^ 5050959770334838343L)
               );
            case 1637989756:
            default:
               return (boolean)var10000;
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("ԕځޔޮޛرЮлխהܯڸٗ׃ٙӀփӥҞւӸԟׁٖҹۀڈЙтӯح݂ҵԝԚҡؖۈۈٮزՒ߲һ߾ۜҿӭ܈\u0590\u07b5чӘԴ٢", var10000, 0, 2, -1353823398);
      _s = var10000;
      r = _s[0];
      s = _s[1];
}

}
