package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.SmpPaymentBridge;
import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.NukerBridge;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.bridge.port18.CrystalAuraPlusPlusContract;
import com.nnpg.aliceclient.core.keybind.KeyAction;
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
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WList;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.hud.HudEditorScreen;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.render.Color;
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

public final class kb extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int a = -251921674;
   private static final int b = 400;
   private static final int c = 720;
   private static final int d = 230;
   private static final int e = 410;
   private static final int f = 12;
   private static final int g = 40;
   private static final int h = 20;
   private static final int i = 16;
   private static final int j = 11;
   private static final int k = 30;
   private static final int l = 7;
   private static final int m = 8;
   private static final int n = 14;
   private static final int o = 22;
   private static final int p = 20;
   private static final int q = 11;
   private static final int r = 24;
   private static final int s = 13;
   private static final float t = 1.3F;
   private static final float u = 1.6F;
   private static final float v = 0.55F;
   private static final String w;
   private static final String x;
   private static final String y;
   private static final String z;
   private static final String[] A;
   private static final String[][] B;
   private static final String C;
   private static final Object[][] D;
   private static final e E = new e(null, "Favourites");
   private static final e F = new e(null, "GUI");
   private final Modules G;
   private final GuiTheme H;
   private final GuiSettings I;
   private final Map<Module, SettingsPanel> J = new IdentityHashMap<>();
   private final SettingsPanel K;
   private final WTextBox L;
   private final nZ M = new nZ(Float.intBitsToFloat(1101004800));
   private final nZ N = new nZ(Float.intBitsToFloat(1099956224));
   private final nZ O = new nZ(Float.intBitsToFloat(1098907648));
   private final Map<String, nZ> P = new HashMap<>();
   private final Map<Module, cK> Q = new IdentityHashMap<>();
   private String R = "";
   private e S;
   private Module T;
   private Module U;
   private ph V = ph.a;
   private int W;
   private int X;
   private boolean Y;
   private float Z = Float.intBitsToFloat(1065353216);
   private int aa;
   private int ab;
   private int ac;
   private int ad;
public kb(Modules var1, GuiTheme var2) {
      this(var1, var2, GuiSettings.get());
   }

   public kb(Modules var1, GuiTheme var2, GuiSettings var3) {
      super(Text.literal("ALICE"));
      this.G = Objects.requireNonNull(var1, "modules");
      this.H = Objects.requireNonNull(var2, "theme");
      this.I = Objects.requireNonNull(var3, "guiSettings");
      this.K = new SettingsPanel(var3.settings, var2);
      this.L = new WTextBox(() -> this.R, var1x -> {
         this.R = var1x;
         this.W = 0;
         return (boolean)(1);
      }, (boolean)((int)-1861941005L ^ true), "t\u00ecm module, setting\u2026").leadingInset(15).radius(11);
      this.S = this.s();
      this.a();
   }

   private void a() {
      int var3 = -1036053857;
      var3 = com.nnpg.aliceclient.access.b.aa.at(var3, 910862022);
      GuiState var1;
      switch (var3) {
         case -844853105:
            eM.e(-2);
            tS.m();
         case -844853106:
         default:
            var1 = this.I.state;
            if (var1.query == null) {
               var3 = (1917500862) * 1334752091 * 525742163
                     + (550210019)
                     - (-473047891)
                  ^ 834496869;
            } else {
               var3 = 648510516;
               var3 = com.nnpg.aliceclient.access.b.aa.al(var3, -84982180);
            }
      }

      String var10001;
      label72:
      while (true) {
         switch (var3) {
            case -1774046064:
               var10001 = var1.query;
               var3 = 1892669642 + 749830060;
               break label72;
            case -1774046063:
            default:
               var10001 = "";
               var3 = 1892669642 + 749830060;
               break label72;
            case -1774046062:
               oY.m(
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("beileuvhhej5i", 32) ^ -8594364559193060174L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1nl91m4pr8m1t", 32) ^ -6618847032390690755L),
                  (boolean)((int)-315306650L ^ true),
                  2,
                  0,
                  (boolean)(1)
               );
               sZ.F(0);
               var3 = -1356700164;
               var3 = com.nnpg.aliceclient.access.b.aa.aj(var3, 519696163);
         }
      }

      while (true) {
         switch (var3) {
            case -1652467595:
               ow.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fuhre5m556d5h", 32) ^ 4570993288677635249L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a24mrf9g99rln", 32) ^ -6840163565369495881L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3up0a1rcia59f", 32) ^ 41669355442083119L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dbdn264b2sdps", 32) ^ -3046999397416159428L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("baek45b8m49un", 32) ^ -8445792831743580201L),
                  (boolean)(0)
               );
               nu.m(0, -1, 2);
               var3 = (-890705861 + 438443252) / (15)
                  - 343933102
                  - 692438961;
               break;
            case -1652467594:
            default:
               this.R = var10001;
               this.X = var1.sidebarScroll;
               this.W = var1.moduleScroll;
               this.K.list().setScroll(var1.guiScroll);
               if (var1.module == null) {
                  var3 = -321817582;
                  var3 = com.nnpg.aliceclient.access.b.aa.am(var3, -11932013);
               } else {
                  var3 = -190997822 / (12) - -1120765700 ^ -864738174;
               }

               Module var10000;
               label62:
               while (true) {
                  switch (var3) {
                     case -1917874755:
                        var10000 = this.G.get(var1.module);
                        var3 = 1842012748;
                        var3 = com.nnpg.aliceclient.access.b.aa.ao(var3, 1068672814);
                        break label62;
                     case -1917874754:
                     default:
                        var10000 = null;
                        var3 = 1842012748;
                        var3 = com.nnpg.aliceclient.access.b.aa.an(var3, -77703999);
                        break label62;
                     case -1917874753:
                        bi.c(0);
                        var3 = 593005221
                              + (1036383121)
                              + (-680592292)
                              + -1791621944
                              + (-1987778121)
                           ^ 511801215;
                  }
               }

               Module var2;

               var3 = switch (var3) {
                  case 1013242198 -> throw null;
                  default -> {
                     var2 = var10000;
                     if (var2 != null) {
                        var3 = -2136818422;
                        yield com.nnpg.aliceclient.access.b.aa.ap(var3, -1837646284);
                     } else {
                        yield ((2145814149) - 2142728286) * 1398446269
                           + (-1703579898)
                           - (769380994);
                     }
                  }
               };

               while (true) {
                  switch (var3) {
                     case -214294708:
                        this.T = var2;
                        this.i(var2).list().setScroll(var1.settingsScroll);
                        var3 = (2145814149 - (2142728286)) * (1398446269)
                           + -1703579898
                           - 769380994;
                        break;
                     case -214294707:
                     default:
                        if (this.S != F) {
                           var3 = -1448563353;
                           var3 = com.nnpg.aliceclient.access.b.aa.ar(var3, 610057038);
                        } else {
                           var3 = 2145814149;
                           var3 = com.nnpg.aliceclient.access.b.aa.aq(var3, 1922938790);
                        }
                        break;
                     case -214294706:
                        if (this.m().contains(var2)) {
                           var3 = -272595740;
                           var3 = com.nnpg.aliceclient.access.b.aa.as(var3, -2123678599);
                        } else {
                           var3 = (2145814149 - (2142728286)) * 1398446269
                              + (-1703579898)
                              - 769380994;
                        }
                        break;
                     case -214294705:
                        return;
                     case -214294704:
                        jT.h(2, 9);
                        as.x((boolean)((int)-860268750L ^ true), (boolean)(1), (boolean)(0));
                        var3 = 1504046396;
                        var3 = com.nnpg.aliceclient.access.b.aa.ak(var3, 596700974);
                  }
               }
         }
      }
   }

   private void b() {
      int var2 = -891762211;
      var2 = com.nnpg.aliceclient.access.b.aa.gS(var2, -465731836);
      GuiState var1;
      GuiState var10000;
      switch (var2) {
         case -1665458976:
            pa.c(
               Double.longBitsToDouble(Long.parseUnsignedLong("22e0mt7fkvpqc", 32) ^ 2393688395677165388L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2oojm6eb9utmh", 32) ^ 7809934667756304081L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7elkm3ke1tvqd", 32) ^ 8599225590280552269L)
            );
         case -1665458975:
         default:
            var1 = this.I.state;
            var10000 = var1;
            if (this.S == null) {
               var2 = -1022363425;
               var2 = com.nnpg.aliceclient.access.b.aa.gL(var2, 363099436);
            } else {
               var2 = 314459456;
               var2 = com.nnpg.aliceclient.access.b.aa.gK(var2, 1319012857);
            }
      }

      while (true) {
         String var10001;
         label57: {
            int var16;
            switch (var2) {
               case 1640886147:
                  var16 = 0;
                  var2 = 1491588193;
                  var2 = com.nnpg.aliceclient.access.b.aa.gQ(var2, 1619507936);
                  break;
               case 1640886148:
                  oV.a();
                  return;
               case 1640886149:
                  var16 = this.i(this.T).list().getScroll();
                  var2 = 1491588193;
                  var2 = com.nnpg.aliceclient.access.b.aa.gR(var2, -2046400732);
                  break;
               case 1640886150:
                  var10001 = null;
                  var2 = (120821637) + 2143460140 ^ -2077976996;
                  break label57;
               case 1640886151:
               default:
                  var10001 = null;
                  var2 = (-1172245700) - (2016928091) - 1058434294;
                  break label57;
               case 1640886152:
                  var10001 = this.S.b();
                  var2 = -1172245700;
                  var2 = com.nnpg.aliceclient.access.b.aa.gM(var2, 1958455626);
                  break label57;
               case 1640886153:
                  var10001 = this.T.name;
                  var2 = 120821637 + 2143460140 ^ -2077976996;
                  break label57;
            }

            while (true) {
               switch (var2) {
                  case 306676753:
                  default:
                     var10000.settingsScroll = var16;
                     var1.guiScroll = this.K.list().getScroll();
                     return;
                  case 306676754:
                     uz.h(-1, 64);
                     ed.r(
                        -1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("7b8qe5mv1k12t", 32) ^ 3889507186557715549L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7uutfpdu744u7", 32) ^ -4572367708163533881L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("b6lamiu48vghr", 32) ^ -5524414159068872133L),
                        (boolean)(0),
                        (boolean)(1)
                     );
                     var2 = 813030033;
                     var2 = com.nnpg.aliceclient.access.b.aa.gJ(var2, -1201540320);
               }
            }
         }

         switch (var2) {
            case 47359211:
            default:
               var10000.page = var10001;
               var10000 = var1;
               if (this.T == null) {
                  var2 = 1593250349;
                  var2 = com.nnpg.aliceclient.access.b.aa.gN(var2, -724026510);
               } else {
                  var2 = -1246592513 * -1463488737 - 1336444722 ^ 1447274534;
               }
               break;
            case 47359212:
               qk.C(9);
               return;
            case 47359213:
               var10000.module = var10001;
               var1.query = this.R;
               var1.sidebarScroll = this.X;
               var1.moduleScroll = this.W;
               var10000 = var1;
               if (this.T == null) {
                  var2 = -10493378;
                  var2 = com.nnpg.aliceclient.access.b.aa.gP(var2, -687492154);
               } else {
                  var2 = -1800070159;
                  var2 = com.nnpg.aliceclient.access.b.aa.gO(var2, 2012872863);
               }
         }
      }
   }

   public void init() {
      int var2 = -1479593975 - -1170934561;
      switch (var2) {
         case -308659415:
            throw null;
         case -308659414:
         default:
            int[] var1 = iC.e(this.width, this.height);
            this.aa = var1[0];
            this.ab = var1[1];
            this.ac = var1[2];
            this.ad = var1[3];
            if (!this.Y) {
               var2 = -1029385035;
               var2 = com.nnpg.aliceclient.access.b.aa.dg(var2, 1527138858);
            } else {
               var2 = -1823717674;
               var2 = com.nnpg.aliceclient.access.b.aa.df(var2, 1137526860);
            }
      }

      while (true) {
         switch (var2) {
            case -1176934391:
            default:
               this.Y = (boolean)(1);
               this.M.b(Float.intBitsToFloat(0));
               var2 = Math.max(-1823717674, -1643546493) + 466612104;
               break;
            case -1176934390:
               return;
            case -1176934389:
               return;
         }
      }
   }

   public boolean shouldPause() {
      return (boolean)((int)-749972698L ^ true);
   }

   public void tick() {
      int var1 = (Math.max(-1306982546, -928338744) - (-418412232))
            * -792023155
            * -1908080979
         ^ -850210328;

      while (true) {
         switch (var1) {
            case 160658934:
               throw null;
            case 160658935:
               return;
            case 160658936:
            default:
               if (this.I == GuiSettings.get()) {
                  var1 = -2122171941;
                  var1 = com.nnpg.aliceclient.access.b.aa.bW(var1, 1636915630);
               } else {
                  var1 = 53440178 / 16 * -1375008675 * 747843725
                     + (1033527972);
               }
               break;
            case 160658937:
               ClickGuiKey.open();
               var1 = 53440178 / (16) * (-1375008675) * (747843725)
                  + 1033527972;
               break;
            case 160658938:
               if (this.I.theme.get() != GuiSettings.Theme.Sketch) {
                  var1 = -723669435;
                  var1 = com.nnpg.aliceclient.access.b.aa.bX(var1, -1389627509);
               } else {
                  var1 = (53440178) / 16 * (-1375008675) * (747843725)
                     + (1033527972);
               }
         }
      }
   }

   public void removed() {
      this.M();
      this.b();
   }

   public Category c() {
      int var1 = -1308770982;
      var1 = com.nnpg.aliceclient.access.b.aa.v(var1, -178483734);

      while (true) {
         Category var10000;
         switch (var1) {
            case 1268682993:
               throw null;
            case 1268682994:
               var10000 = this.S.a();
               var1 = -1571189241 + (-1844241529) ^ -1034129906;
               break;
            case 1268682995:
               var10000 = null;
               var1 = (-1571189241) + (-1844241529) ^ -1034129906;
               break;
            case 1268682996:
            default:
               if (this.S == null) {
                  var1 = 1593873212;
                  var1 = com.nnpg.aliceclient.access.b.aa.u(var1, -2066702252);
               } else {
                  var1 = -390127902;
                  var1 = com.nnpg.aliceclient.access.b.aa.t(var1, -27374990);
               }
               continue;
         }

         switch (var1) {
            case -164575361:
               iC.r(-1, 1, 0, 1);
               kz.o(
                  Double.longBitsToDouble(Long.parseUnsignedLong("cn7252ogal504", 32) ^ 8389156167224038404L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dif3kjjmd766c", 32) ^ -7415048569128511284L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5e76ftli2njtm", 32) ^ 6277120599142420406L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8kgl6v1gcn5pk", 32) ^ -8484035162306537676L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7mrp37uehd24r", 32) ^ 8894366545205430427L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8c33tpfd58s72", 32) ^ -5045019168066998046L)
               );
               return null;
            case -164575360:
            default:
               return var10000;
         }
      }
   }

   public void d(Category var1) {
      int var2 = 1033437463;
      var2 = com.nnpg.aliceclient.access.b.aa.av(var2, -1210750861);

      while (true) {
         switch (var2) {
            case -316587823:
               dz.j(
                  Double.longBitsToDouble(Long.parseUnsignedLong("8cbd149ermv1p", 32) ^ -4166496911274312647L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bg14fcn4e9qml", 32) ^ -550125912144418091L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("79guvcak7k3vp", 32) ^ 3790587651212054521L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cp8vvk8ead6qi", 32) ^ 8310266809159162706L)
               );
               kM.p(Long.parseUnsignedLong("4bpmqc51legab", 32) ^ -5036953344536953164L, Long.parseUnsignedLong("955em3muljv5f", 32) ^ -7884160149422998354L);
            case -316587822:
               this.q(new e(var1, var1.name));
               return;
            case -316587821:
            default:
               if (var1 == null) {
                  var2 = 1944630517;
                  var2 = com.nnpg.aliceclient.access.b.aa.au(var2, -1561649020);
               } else {
                  var2 = (920765428) / 5 + -500740907;
               }
               break;
            case -316587820:
               return;
         }
      }
   }

   public void e() {
      this.q(F);
   }

   public boolean f() {
      int var1 = -345568585;
      var1 = com.nnpg.aliceclient.access.b.aa.s(var1, -358351222);

      while (true) {
         int var10000;
         switch (var1) {
            case 1745086500:
               var10000 = 1;
               var1 = ((1678342872 + 336595352) / 5 ^ 1377742243)
                  - (1384849093)
                  + 2103360397;
               break;
            case 1745086501:
               var10000 = 0;
               var1 = 1678342872;
               var1 = com.nnpg.aliceclient.access.b.aa.r(var1, -23390904);
               break;
            case 1745086502:
            default:
               if (this.S == F) {
                  var1 = Math.max(969062954 + 323854620, -1496451006)
                        - -1821856863
                        - (-1936266677)
                     ^ 1158884734;
               } else {
                  var1 = -1032172706;
                  var1 = com.nnpg.aliceclient.access.b.aa.q(var1, -1945263074);
               }
               continue;
            case 1745086503:
               CrystalAuraPlusPlusContract.dtapEnabledForMelee();
               iD.f(
                  (boolean)(0),
                  0,
                  -7,
                  -1,
                  10,
                  3,
                  2,
                  9,
                  10,
                  -2,
                  -1
               );
               return (boolean)((int)1912361828L ^ true);
         }

         while (true) {
            switch (var1) {
               case 1961841830:
                  bp.k(
                     Double.longBitsToDouble(Long.parseUnsignedLong("11e377tkji58h", 32) ^ 5808631141447046417L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("6dtnf12j81llm", 32) ^ 7419380256571709110L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("57h71d1m80adv", 32) ^ 7797104693498358207L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("aobtj3410g4kj", 32) ^ 1432060126516744851L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9a5brgi9tea4i", 32) ^ -7704115778201114478L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("el5j0ejvtutbj", 32) ^ -3069660040381106829L)
                  );
                  var1 = -267980257;
                  var1 = com.nnpg.aliceclient.access.b.aa.p(var1, -714335803);
                  break;
               case 1961841831:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   public Module g() {
      return this.T;
   }

   public void h(Module var1) {
      int var2 = (1329576754 / 12 ^ -1020871247)
         + -307572616
         + (2104234996);

      while (true) {
         switch (var2) {
            case 819133898:
               return;
            case 819133899:
            default:
               this.T = var1;
               if (var1 != null) {
                  var2 = -1000655029;
                  var2 = com.nnpg.aliceclient.access.b.aa.w(var2, -1254454400);
               } else {
                  var2 = 1701142900 + -882009002;
               }
               break;
            case 819133900:
               this.i(var1).list().setScroll(0);
               var2 = 1701142900 + (-882009002);
               break;
            case 819133901:
               jV.f(9, -7, (boolean)(1));
               return;
         }
      }
   }

   public SettingsPanel i(Module var1) {
      return this.J.computeIfAbsent(var1, var1x -> new SettingsPanel(var1x, this.H));
   }

   public SettingsPanel j() {
      return this.K;
   }

   public String k() {
      return this.R;
   }

   public void l(String var1) {
      int var2 = ((-672634494) + (299118617)) * -2029981611 - (826207334);
      switch (var2) {
         case -144612335:
         default:
            if (var1 == null) {
               var2 = -2145872712 * (1167008329) - (780483259);
            } else {
               var2 = Math.max(1853231242 * (201662713), 234174932)
                  ^ 1257284712;
            }
            break;
         case -144612334:
            sZ.K();
            eM.m(-4, 1000);
            return;
      }

      String var10001;
      label23:
      while (true) {
         switch (var2) {
            case 1191550395:
               ei.a();
               mu.a();
               var2 = 1207050382;
               var2 = com.nnpg.aliceclient.access.b.aa.bU(var2, 1443968225);
               break;
            case 1191550396:
               var10001 = var1;
               var2 = (
                     1038856701 + (-588982677) + (957303097)
                        ^ 60959799
                        ^ -765733620
                  )
                  + (502848532);
               break label23;
            case 1191550397:
            default:
               var10001 = "";
               var2 = 1038856701;
               var2 = com.nnpg.aliceclient.access.b.aa.bV(var2, 1832399426);
               break label23;
         }
      }

      switch (var2) {
         case -1608579922:
         default:
            this.R = var10001;
            this.W = 0;
            return;
         case -1608579921:
            throw null;
      }
   }

   public List<Module> m() {
      int var5 = -750833928;
      var5 = com.nnpg.aliceclient.access.b.aa.dx(var5, 588038623);

      while (true) {
         switch (var5) {
            case 371463135:
               rp.m(-2);
               var5 = 1655877430 * (238911791) * (1715050421) + -1941780340;
               break;
            case 371463136:
            default:
               ArrayList var1 = new ArrayList();
               String var2 = this.R.trim().toLowerCase(Locale.ROOT);
               if (!var2.isEmpty()) {
                  var5 = -1309127503 + -482234440;
               } else {
                  var5 = Math.max(1261299330, -14361012) - -1242306022;
               }

               label95:
               while (true) {
                  Iterator var3;
                  switch (var5) {
                     case -1791361946:
                        if (this.S != null) {
                           var5 = -618535879;
                           var5 = com.nnpg.aliceclient.access.b.aa.dp(var5, 1106499081);
                        } else {
                           var5 = (1183790057 * 176088821 ^ -1387076010)
                              - -439162556;
                        }
                        continue;
                     case -1791361945:
                        if (this.V == ph.b) {
                           var5 = 1945516321;
                           var5 = com.nnpg.aliceclient.access.b.aa.dt(var5, -197827623);
                        } else {
                           var5 = 1452245663;
                           var5 = com.nnpg.aliceclient.access.b.aa.ds(var5, 364613683);
                        }
                        continue;
                     case -1791361944:
                        if (this.S == E) {
                           var5 = (Math.max(-375759421, -1934320969) - -497149747)
                                 * (-1875746213)
                              - (-408636665);
                        } else {
                           var5 = (527565406 ^ 917508936 ^ 236091666)
                              - (-1847523683)
                              - -577051469
                              - 588939342;
                        }
                        continue;
                     case -1791361943:
                     default:
                        var3 = this.G.getAll().iterator();
                        var5 = (-1567707342 * -32829881 - 1797147837)
                              / (12)
                           ^ 1237385114
                           ^ 369607522;
                        break;
                     case -1791361942:
                        var1.addAll(this.G.getGroup(this.S.a()));
                        var5 = 1183790057;
                        var5 = com.nnpg.aliceclient.access.b.aa.dr(var5, 1740789821);
                        continue;
                     case -1791361941:
                        var3 = this.G.getAll().iterator();
                        var5 = -746133856 / (11) / (16)
                           - (1465963360);
                        break;
                     case -1791361940:
                        var1.removeIf(var0 -> (boolean)(!var0.favorite ? (int)-2119861448L ^ true : 0));
                        var5 = 1406352862;
                        var5 = com.nnpg.aliceclient.access.b.aa.dw(var5, -1430434913);
                        continue;
                     case -1791361939:
                        var1.removeIf(var0 -> (boolean)(!var0.isActive() ? 1 : (int)1284023026L ^ true));
                        var5 = 1452245663;
                        var5 = com.nnpg.aliceclient.access.b.aa.du(var5, -1316114037);
                        continue;
                     case -1791361938:
                        if (this.V == ph.c) {
                           var5 = Math.max(
                                 ((639688683) * (748797359) - -1153596092)
                                    / (9),
                                 2093423755
                              )
                              ^ -369172249;
                        } else {
                           var5 = 1406352862;
                           var5 = com.nnpg.aliceclient.access.b.aa.dv(var5, -475267739);
                        }
                        continue;
                     case -1791361937:
                        var1.sort(nM.q(this.I.sort.get()));
                        return var1;
                     case -1791361936:
                        return null;
                     case -1791361935:
                        if (this.S.a() != null) {
                           var5 = -1462143272;
                           var5 = com.nnpg.aliceclient.access.b.aa.dq(var5, 1746241672);
                        } else {
                           var5 = (1183790057 * 176088821 ^ -1387076010)
                              - (-439162556);
                        }
                        continue;
                  }

                  label93:
                  while (true) {
                     Module var4;
                     switch (var5) {
                        case -1470202761:
                           var5 = ((1183790057) * 176088821 ^ -1387076010)
                              - -439162556;
                           continue label95;
                        case -1470202760:
                           NoSlowBridge.items();
                           var5 = -1945839591;
                           var5 = com.nnpg.aliceclient.access.b.aa.dh(var5, 995934605);
                           continue;
                        case -1470202759:
                           var4 = (Module)var3.next();
                           if (var4.favorite) {
                              var5 = (
                                    925276161 ^ 1766864228 ^ 1980526627 ^ 58274653
                                 )
                                 + 1514843570
                                 + -1503221795;
                           } else {
                              var5 = (
                                       (-1829516007) * 153500887
                                          + (305477605)
                                          - 1599801242
                                    )
                                    * -1067952961
                                 + 656871542;
                           }
                           break;
                        case -1470202758:
                           var5 = 1183790057;
                           var5 = com.nnpg.aliceclient.access.b.aa.dm(var5, 540759508);
                           continue label95;
                        case -1470202757:
                        default:
                           if (var3.hasNext()) {
                              var5 = -1210728764 + (-1654652799) - (-1395178808);
                           } else {
                              var5 = 74545859;
                              var5 = com.nnpg.aliceclient.access.b.aa.di(var5, 2115257714);
                           }
                           continue;
                        case -1470202756:
                           if (var3.hasNext()) {
                              var5 = (422230837 - -2109056970) * 517377563
                                 ^ -1411146084;
                           } else {
                              var5 = -634180699
                                 + 1640748602
                                 - -1937711168
                                 - 119514536;
                           }
                           continue;
                        case -1470202755:
                           var4 = (Module)var3.next();
                           if (o(var4, var2)) {
                              var5 = -1476802674;
                              var5 = com.nnpg.aliceclient.access.b.aa.dk(var5, -741389029);
                           } else {
                              var5 = 498231012;
                              var5 = com.nnpg.aliceclient.access.b.aa.dj(var5, -1207360414);
                           }
                     }

                     while (true) {
                        switch (var5) {
                           case 733299626:
                              var1.add(var4);
                              var5 = -1829516007;
                              var5 = com.nnpg.aliceclient.access.b.aa.dn(var5, 950872589);
                              break;
                           case 733299627:
                           default:
                              var1.add(var4);
                              var5 = 498231012;
                              var5 = com.nnpg.aliceclient.access.b.aa.dl(var5, 1185787590);
                              break;
                           case 733299628:
                              var5 = -746133856;
                              var5 = com.nnpg.aliceclient.access.b.aa.do(var5, -1855303473);
                              continue label93;
                           case 733299629:
                              var5 = (-1567707342 * (-32829881) - 1797147837)
                                    / (12)
                                 ^ 1237385114
                                 ^ 369607522;
                              continue label93;
                           case 733299630:
                              throw null;
                        }
                     }
                  }
               }
         }
      }
   }

   public int[] n(Module var1) {
      int var3 = -127002833;
      var3 = com.nnpg.aliceclient.access.b.aa.aM(var3, 1176774174);
      switch (var3) {
         case -1946444377:
            throw null;
         case -1946444376:
         default:
            int var2 = this.m().indexOf(var1);
            if (var2 < 0) {
               var3 = 1374937325;
               var3 = com.nnpg.aliceclient.access.b.aa.aL(var3, -1476372261);
            } else {
               var3 = -2093444136;
               var3 = com.nnpg.aliceclient.access.b.aa.aK(var3, -136588084);
            }

            switch (var3) {
               case 1900149897:
                  oX.r((boolean)(1), 2, 2757, 1);
                  return new int[0];
               case 1900149898:
               default:
                  return null;
               case 1900149899:
                  return iC.i(var2, this.aa, this.ab, this.ac, this.ad, this.W);
            }
      }
   }

   private static boolean o(Module var0, String var1) {
      int var2 = -6981489 + -1823738819 - -305300658;

      while (true) {
         int var10000;
         switch (var2) {
            case -1525419652:
               var10000 = 0;
               var2 = 545005059 / (15) / (13) ^ -2070897372;
               break;
            case -1525419651:
               var10000 = 1;
               var2 = (545005059) / 15 / 13 ^ -2070897372;
               break;
            case -1525419650:
            default:
               if (!var0.name.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = (-815739969 - (856726855)) * -2022719857
                     - (1818430214)
                     + -802687106;
               } else {
                  var2 = 138184651;
                  var2 = com.nnpg.aliceclient.access.b.aa.l(var2, 1550056544);
               }
               continue;
            case -1525419649:
               if (var0.description.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = 138184651;
                  var2 = com.nnpg.aliceclient.access.b.aa.o(var2, -1846711519);
               } else {
                  var2 = -763755810;
                  var2 = com.nnpg.aliceclient.access.b.aa.n(var2, 1609441068);
               }
               continue;
            case -1525419648:
               if (!var0.title.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = -211872519;
                  var2 = com.nnpg.aliceclient.access.b.aa.m(var2, 1574190958);
               } else {
                  var2 = Math.max(138184651, -21569161)
                        + -1058552195
                        + (-1247866945)
                        - -898427856
                     ^ 289650858;
               }
               continue;
            case -1525419647:
               qk.C(0);
               qk.k(Double.longBitsToDouble(Long.parseUnsignedLong("6bsfqgda83nge", 32) ^ 2726360591408160270L));
               return (boolean)kx.c(255, 10, 2);
         }

         while (true) {
            switch (var2) {
               case -2068170571:
               default:
                  return (boolean)var10000;
               case -2068170570:
                  eD.a();
                  var2 = 1015869235;
                  var2 = com.nnpg.aliceclient.access.b.aa.k(var2, 1109651513);
            }
         }
      }
   }

   private List<e> p() {
      int var4 = -1545902695;
      var4 = com.nnpg.aliceclient.access.b.aa.ch(var4, 640677859);
      switch (var4) {
         case 1432849296:
         default:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.G.getCategories().iterator();
            var4 = -1867319466;
            var4 = com.nnpg.aliceclient.access.b.aa.cf(var4, -596255013);

            while (true) {
               switch (var4) {
                  case 2104283476:
                     Category var3 = (Category)var2.next();
                     var1.add(new e(var3, var3.name));
                     var4 = (-1867319466) - (-1366948068) - (1690312419);
                     break;
                  case 2104283477:
                     var1.add(E);
                     var1.add(F);
                     return var1;
                  case 2104283478:
                     ny.x(
                        Double.longBitsToDouble(Long.parseUnsignedLong("5ioivm89b244f", 32) ^ 1829129617088254095L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2654e2fuuub0q", 32) ^ 7139487525804911642L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("802fln53ffvu3", 32) ^ -4598749468366995517L)
                     );
                     var4 = (1205911549 / 2 * -335455465 - 489210471)
                           * (464196235)
                        + (244821438);
                     break;
                  case 2104283479:
                  default:
                     if (var2.hasNext()) {
                        var4 = -1305505876;
                        var4 = com.nnpg.aliceclient.access.b.aa.cg(var4, 1995258630);
                     } else {
                        var4 = (634009555 / 14 ^ -597224558)
                              + -1849638861
                           ^ 234357236;
                     }
               }
            }
         case 1432849297:
            throw null;
      }
   }

   private void q(e var1) {
      int var2 = Math.max((-721039292) * 907837351 + (-547479055), -1666268797)
            * (148988513)
         + (-491215981);

      while (true) {
         switch (var2) {
            case -1280854851:
               this.S = var1;
               this.T = null;
               this.W = 0;
               this.V = ph.a;
               this.l("");
               return;
            case -1280854850:
               return;
            case -1280854849:
               return;
            case -1280854848:
            default:
               if (var1 != null) {
                  var2 = -516379125;
                  var2 = com.nnpg.aliceclient.access.b.aa.dU(var2, 1133196840);
               } else {
                  var2 = 1016390686;
                  var2 = com.nnpg.aliceclient.access.b.aa.dT(var2, -1843071877);
               }
               break;
            case -1280854847:
               if (r(var1, this.S)) {
                  var2 = 1016390686;
                  var2 = com.nnpg.aliceclient.access.b.aa.dV(var2, 1748434185);
               } else {
                  var2 = 1541962669 ^ 623637054 ^ -849068754;
               }
         }
      }
   }

   private static boolean r(e var0, e var1) {
      int var2 = 265794307;
      var2 = com.nnpg.aliceclient.access.b.aa.dM(var2, 1738123381);

      while (true) {
         int var10000;
         switch (var2) {
            case 1684753223:
               if (var1 == null) {
                  var2 = 1878181341 - 193428113;
               } else {
                  var2 = 1728343638;
                  var2 = com.nnpg.aliceclient.access.b.aa.dI(var2, 1118630132);
               }
               continue;
            case 1684753224:
               if (var0.a() == var1.a()) {
                  var2 = 481849370;
                  var2 = com.nnpg.aliceclient.access.b.aa.dK(var2, 1274232491);
               } else {
                  var2 = 656137033 - (-1028616199);
               }
               continue;
            case 1684753225:
               var10000 = 1;
               var2 = Math.max(792501150 / (8), -418288313)
                  - (-429854367)
                  + (-807888619);
               break;
            case 1684753226:
               var10000 = 0;
               var2 = Math.max(
                     Math.max((-407377088) / (10) + 1768267499, -2009146506),
                     -1374169377
                  )
                  + -2006501402;
               break;
            case 1684753227:
               var10000 = 1;
               var2 = Math.max(
                     Math.max(-407377088 / (10) + 1768267499, -2009146506),
                     -1374169377
                  )
                  + -2006501402;
               break;
            case 1684753228:
               if (var0 == var1) {
                  var2 = -1893899290;
                  var2 = com.nnpg.aliceclient.access.b.aa.dJ(var2, -1697651616);
               } else {
                  var2 = (546537312) - 134289876 ^ 2096705222;
               }
               continue;
            case 1684753229:
               ci.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("94d6i2if34qpp", 32) ^ -5925380223717446855L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2iimg88506n89", 32) ^ 7587105504313433353L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("82mb9d42l2n2j", 32) ^ -4514461251680510893L),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1065353216),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4ubadj18ambur", 32) ^ 1083482501943078875L)
               );
               KeyAction.get(1);
               return (boolean)(0);
            case 1684753230:
               if (var0.b().equals(var1.b())) {
                  var2 = (-502618309) - 364440296 + -179344738 ^ -1513460296;
               } else {
                  var2 = -2126459549;
                  var2 = com.nnpg.aliceclient.access.b.aa.dL(var2, 1387828495);
               }
               continue;
            case 1684753231:
            default:
               if (var0 != null) {
                  var2 = 218062750;
                  var2 = com.nnpg.aliceclient.access.b.aa.dH(var2, -1837084146);
               } else {
                  var2 = 2056740795;
                  var2 = com.nnpg.aliceclient.access.b.aa.dG(var2, 1305976511);
               }
               continue;
            case 1684753232:
               var10000 = 0;
               var2 = Math.max((792501150) / 8, -418288313)
                  - -429854367
                  + (-807888619);
         }

         switch (var2) {
            case -278971611:
            default:
               return (boolean)var10000;
            case -278971610:
               rO.h(
                  Float.intBitsToFloat(-1053818880),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(0),
                  (boolean)(0)
               );
               bX.a();
            case -278971609:
               return (boolean)var10000;
         }
      }
   }

   private e s() {
      int var5 = 352582481;
      var5 = com.nnpg.aliceclient.access.b.aa.g(var5, 1135929718);
      List var1;
      String var2;
      switch (var5) {
         case 2093835727:
            com.nnpg.aliceclient.access.b.x.a();
            ua.s(Long.parseUnsignedLong("61d0rlpbh1tbt", 32) ^ 6968224959047988573L, Long.parseUnsignedLong("4d2fsgtgoblb8", 32) ^ 5082871312851260774L);
         case 2093835728:
         default:
            var1 = this.p();
            var2 = this.I.state.page;
            if (var2 != null) {
               var5 = 581037546;
               var5 = com.nnpg.aliceclient.access.b.aa.c(var5, 2124006694);
            } else {
               var5 = 10108596;
               var5 = com.nnpg.aliceclient.access.b.aa.b(var5, -1348896525);
            }
      }

      label59:
      while (true) {
         e var10000;
         switch (var5) {
            case 574555610:
               var10000 = null;
               var5 = (
                     Math.max(-1774487753, -987553991) + 201454389
                        ^ -445892129
                  )
                  + (-1123178272)
                  - (996408255);
               break;
            case 574555611:
               var10000 = (e)var1.get(0);
               var5 = (
                     Math.max(-1774487753, -987553991) + 201454389
                        ^ -445892129
                  )
                  + -1123178272
                  - (996408255);
               break;
            case 574555612:
               mK.a();
            case 574555609:
            default:
               Iterator var3 = var1.iterator();
               var5 = (773933320 + -1220406190 ^ -175287017) + (33039432)
                  ^ 1603932950;

               while (true) {
                  switch (var5) {
                     case 1299988355:
                     default:
                        if (!var3.hasNext()) {
                           var5 = 10108596;
                           var5 = com.nnpg.aliceclient.access.b.aa.d(var5, -932506540);
                           continue label59;
                        }

                        var5 = 1474310633;
                        var5 = com.nnpg.aliceclient.access.b.aa.e(var5, -1050951235);
                        break;
                     case 1299988357:
                        e var4 = (e)var3.next();
                        if (var4.b().equals(var2)) {
                           var5 = 1875124388
                              - (-2125556361)
                              + (1266915313);
                        } else {
                           var5 = Math.max(2145607934 ^ -806398738, 1402912305)
                              - 430283538;
                        }

                        switch (var5) {
                           case 972628766:
                           default:
                              return var4;
                           case 972628767:
                              var5 = (773933320 + (-1220406190) ^ -175287017)
                                    + (33039432)
                                 ^ 1603932950;
                              continue;
                           case 972628768:
                        }
                     case 1299988356:
                        fI.a();
                        as.k(2);
                        return null;
                  }
               }
            case 574555613:
               if (var1.isEmpty()) {
                  var5 = 1975423881;
                  var5 = com.nnpg.aliceclient.access.b.aa.f(var5, 1091014865);
               } else {
                  var5 = (1786089455 + (-1954590370) ^ -1010505126) + -334562620;
               }
               continue;
         }

         while (true) {
            switch (var5) {
               case -1242375983:
                  sk.f(-5, 8);
                  as.k(32);
                  var5 = 831128624;
                  var5 = com.nnpg.aliceclient.access.b.aa.a(var5, -639867501);
                  break;
               case -1242375982:
               default:
                  return var10000;
            }
         }
      }
   }

   private int t(int var1) {
      return GuiDraw.fade(var1, this.Z);
   }

   private void u(DrawContext var1, String var2, int var3, int var4, int var5) {
      this.v(var1, var2, var3, var4, var5, (boolean)((int)-562982959L ^ true));
   }

   private void v(DrawContext var1, String var2, int var3, int var4, int var5, boolean var6) {
      int var8 = Math.max(
            Math.max(-69756127 + -1606169920, 1265806960), -1337236062
         )
         + (-1778792337)
         - 2088753461;
      int var7;
      switch (var8) {
         case 1693228457:
            mJ.c(
               6,
               0,
               -3750,
               -1,
               12,
               16,
               -6,
               0,
               9
            );
         case 1693228458:
         default:
            var7 = this.t(var5);
            if (var2 != null) {
               var8 = Math.max((1932428830) * (-511979137), 1745653132)
                     / (6)
                     / (8)
                  + 906266464;
            } else {
               var8 = (-1174962189 + -2132407634) * (-468625151)
                  - 359996787
                  + (1961103053);
            }
      }

      while (true) {
         switch (var8) {
            case 942634233:
               if (var7 >>> (24) < 8) {
                  var8 = -1174962189;
                  var8 = com.nnpg.aliceclient.access.b.aa.eL(var8, -146910367);
               } else {
                  var8 = -728443211;
                  var8 = com.nnpg.aliceclient.access.b.aa.eK(var8, -2107927043);
               }
               break;
            case 942634235:
               return;
            case 942634236:
               ly.F(Double.longBitsToDouble(Long.parseUnsignedLong("2iq3i8902gblh", 32) ^ 2983760382002736817L));
               bB.i(
                  (boolean)((int)1959484059L ^ true),
                  Float.intBitsToFloat(-1090519040),
                  1,
                  0
               );
            case 942634234:
               UiFont.draw(var1, var2, var3, var4, var7, (boolean)((int)968959376L ^ true), var6);
               return;
            case 942634237:
            default:
               if (!var2.isEmpty()) {
                  var8 = 1978165153;
                  var8 = com.nnpg.aliceclient.access.b.aa.eJ(var8, 1882990465);
               } else {
                  var8 = -1174962189;
                  var8 = com.nnpg.aliceclient.access.b.aa.eI(var8, 7556068);
               }
         }
      }
   }

   private void w(DrawContext var1, String var2) {
      int var4 = 440438872;
      var4 = com.nnpg.aliceclient.access.b.aa.dF(var4, 414891613);
      int var3;
      switch (var4) {
         case 1005244726:
            gA.a();
            return;
         case 1005244727:
         default:
            var3 = this.t(-14737633);
            if (var2 != null) {
               var4 = -779160999;
               var4 = com.nnpg.aliceclient.access.b.aa.dD(var4, 1022191182);
            } else {
               var4 = 1184047140 / 15 * (-1080514069) / (16)
                  - (1668771582);
            }
      }

      while (true) {
         switch (var4) {
            case -1653486877:
               bX.j(Long.parseUnsignedLong("5tufr2t6ef6n5", 32) ^ 6843777186259245802L, 0, 100);
               var4 = -1545539834;
               var4 = com.nnpg.aliceclient.access.b.aa.dC(var4, -1302026228);
               break;
            case -1653486876:
               UiFont.drawMagnified(
                  var1,
                  var2,
                  0,
                  0,
                  var3,
                  (boolean)((int)-1846788047L ^ true),
                  Float.intBitsToFloat(1067869798)
               );
               return;
            case -1653486875:
               return;
            case -1653486874:
            default:
               if (!var2.isEmpty()) {
                  var4 = ((1361847298) / (16) ^ 546978971) + 2011745292;
               } else {
                  var4 = (1184047140)
                        / 15
                        * (-1080514069)
                        / (16)
                     - (1668771582);
               }
               break;
            case -1653486873:
               if (var3 >>> 24 < 8) {
                  var4 = (1184047140) / (15) * -1080514069 / (16)
                     - 1668771582;
               } else {
                  var4 = 185593979;
                  var4 = com.nnpg.aliceclient.access.b.aa.dE(var4, 1687896280);
               }
         }
      }
   }

   private void x(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      SketchDraw.box(var1, var2, var3, var4, var5, var6, this.t(var7), this.t(-14737633), var8, this.t(-14737633), var9);
   }

   private void y(DrawContext var1, String var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      int var9 = (1978803507) - -223517399 - (385362759) + 2122614602;
      int var10005;
      int var10006;
      switch (var9) {
         case -355394548:
            ma.d(Long.parseUnsignedLong("4d4k766dvk2op", 32) ^ 5085275576394713883L, -1);
            kM.p(Long.parseUnsignedLong("bbq8a4shp5rt2", 32) ^ 5338724720054177886L, Long.parseUnsignedLong("78a0kk1q36td2", 32) ^ 8369962586844919200L);
            return;
         case -355394547:
         default:
            var10005 = this.t(var6);
            if (var7 == 0) {
               var9 = 799715035 ^ 176702495 ^ 1001067633;
            } else {
               var9 = 675461422;
               var9 = com.nnpg.aliceclient.access.b.aa.bJ(var9, 1978254569);
            }

            switch (var9) {
               case 512360115:
                  return;
               case 512360116:
                  var10006 = this.t(var7);
                  var9 = 51251558;
                  var9 = com.nnpg.aliceclient.access.b.aa.bK(var9, 1386713729);
                  break;
               case 512360117:
               default:
                  var10006 = 0;
                  var9 = (51251558) / 3 * 1412646843
                     - 768382650
                     + 9732527;
            }
      }

      while (true) {
         float var10007;
         switch (var9) {
            case 1829401334:
               var10007 = Float.intBitsToFloat(1061997773);
               var9 = Math.max(-529444485, 502659625) / (9)
                  - -993453055
                  - (-670904431);
               break;
            case 1829401335:
               throw null;
            case 1829401336:
               var10007 = Float.intBitsToFloat(1062836634);
               var9 = -529444485;
               var9 = com.nnpg.aliceclient.access.b.aa.bM(var9, -1161663788);
               break;
            case 1829401337:
            default:
               if (var5 < Float.intBitsToFloat(1098907648)) {
                  var9 = 512818862;
                  var9 = com.nnpg.aliceclient.access.b.aa.bL(var9, 1331301835);
               } else {
                  var9 = -1921265821 * -1560315167 + -658047243;
               }
               continue;
         }

         switch (var9) {
            case 1720208555:
            default:
               SketchDraw.doodle(var1, var2, var3, var4, var5, var10005, var10006, var10007, var8);
               return;
            case 1720208556:
               bB.k(
                  2,
                  1,
                  (boolean)(0),
                  Float.intBitsToFloat(1073741824),
                  3
               );
               jT.h(0, 1);
               return;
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
      // 000: ldc2_w 1714357892
      // 003: l2i
      // 004: ldc_w 375548802
      // 007: ixor
      // 008: istore 13
      // 00a: iload 13
      // 00c: ldc_w -876603041
      // 00f: i2l
      // 010: ldc_w 291374155
      // 013: i2l
      // 014: lxor
      // 015: l2i
      // 016: invokestatic com/nnpg/aliceclient/access/b/aa.gz (II)I
      // 019: istore 13
      // 01b: goto 23b
      // 01e: nop
      // 01f: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 022: bipush 33
      // 024: aaload
      // 025: bipush 32
      // 027: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 02a: ldc2_w 8177421462535015798
      // 02d: lxor
      // 02e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 031: invokestatic com/nnpg/aliceclient/access/b/aG.e (D)Ljava/lang/Double;
      // 034: pop
      // 035: ldc2_w -1300628270
      // 038: l2i
      // 039: ldc_w -1300628271
      // 03c: ixor
      // 03d: ldc2_w 1001766259
      // 040: l2i
      // 041: ldc_w -1001766260
      // 044: ixor
      // 045: ldc_w 1066026505
      // 048: i2l
      // 049: ldc_w 1066026505
      // 04c: i2l
      // 04d: lxor
      // 04e: l2i
      // 04f: ldc2_w 468365155
      // 052: l2i
      // 053: ldc_w -468365156
      // 056: ixor
      // 057: ldc2_w 836719415
      // 05a: l2i
      // 05b: ldc_w 836719414
      // 05e: ixor
      // 05f: ldc_w 729781428
      // 062: i2l
      // 063: ldc_w -729781429
      // 066: i2l
      // 067: lxor
      // 068: l2i
      // 069: ldc2_w 767567661
      // 06c: l2i
      // 06d: ldc_w 767567658
      // 070: ixor
      // 071: invokestatic com/nnpg/aliceclient/access/b/my.F (IIIIIII)Z
      // 074: pop
      // 075: aload 0
      // 076: aload 0
      // 077: getfield com/nnpg/aliceclient/access/b/kb.M Lcom/nnpg/aliceclient/access/b/nZ;
      // 07a: ldc_w -990948672
      // 07d: i2l
      // 07e: ldc_w -76590400
      // 081: i2l
      // 082: lxor
      // 083: l2i
      // 084: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 087: invokevirtual com/nnpg/aliceclient/access/b/nZ.a (F)F
      // 08a: putfield com/nnpg/aliceclient/access/b/kb.Z F
      // 08d: aload 0
      // 08e: getfield com/nnpg/aliceclient/access/b/kb.H Lcom/nnpg/aliceclient/gui/theme/GuiTheme;
      // 091: invokestatic com/nnpg/aliceclient/gui/GuiDraw.useStyle (Lcom/nnpg/aliceclient/gui/theme/GuiTheme;)Z
      // 094: istore 5
      // 096: goto 46c
      // 099: aload 1
      // 09a: ldc2_w -1612575474
      // 09d: l2i
      // 09e: ldc_w -1612575474
      // 0a1: ixor
      // 0a2: ldc_w 1104876566
      // 0a5: i2l
      // 0a6: ldc_w 1104876566
      // 0a9: i2l
      // 0aa: lxor
      // 0ab: l2i
      // 0ac: aload 0
      // 0ad: getfield com/nnpg/aliceclient/access/b/kb.width I
      // 0b0: aload 0
      // 0b1: getfield com/nnpg/aliceclient/access/b/kb.height I
      // 0b4: aload 0
      // 0b5: ldc2_w -1674043611
      // 0b8: l2i
      // 0b9: ldc_w 1824777683
      // 0bc: ixor
      // 0bd: invokevirtual com/nnpg/aliceclient/access/b/kb.t (I)I
      // 0c0: invokevirtual net/minecraft/client/gui/DrawContext.fill (IIIII)V
      // 0c3: aload 0
      // 0c4: aload 1
      // 0c5: invokevirtual com/nnpg/aliceclient/access/b/kb.z (Lnet/minecraft/client/gui/DrawContext;)V
      // 0c8: aload 0
      // 0c9: getfield com/nnpg/aliceclient/access/b/kb.ac I
      // 0cc: ifle 4ae
      // 0cf: goto 4da
      // 0d2: aload 0
      // 0d3: getfield com/nnpg/aliceclient/access/b/kb.ad I
      // 0d6: ifgt 4f3
      // 0d9: goto 533
      // 0dc: iload 5
      // 0de: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 0e1: return
      // 0e2: aload 0
      // 0e3: getfield com/nnpg/aliceclient/access/b/kb.Z F
      // 0e6: ldc2_w -1469338612
      // 0e9: l2i
      // 0ea: ldc_w -1760226210
      // 0ed: ixor
      // 0ee: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0f1: fcmpg
      // 0f2: ifge 55f
      // 0f5: goto 57d
      // 0f8: nop
      // 0f9: invokestatic com/nnpg/aliceclient/access/b/ab.a ()Z
      // 0fc: pop
      // 0fd: ldc_w 472596939
      // 100: i2l
      // 101: ldc_w 472596938
      // 104: i2l
      // 105: lxor
      // 106: l2i
      // 107: goto 5bb
      // 10a: ldc_w 456188882
      // 10d: i2l
      // 10e: ldc_w 456188882
      // 111: i2l
      // 112: lxor
      // 113: l2i
      // 114: goto 5d9
      // 117: istore 6
      // 119: aload 1
      // 11a: invokevirtual net/minecraft/client/gui/DrawContext.getMatrices ()Lorg/joml/Matrix3x2fStack;
      // 11d: astore 7
      // 11f: iload 6
      // 121: ifeq 5f5
      // 124: goto 61a
      // 127: ldc2_w 544228621
      // 12a: l2i
      // 12b: ldc_w 520623329
      // 12e: ixor
      // 12f: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 132: ldc2_w 1292705040
      // 135: l2i
      // 136: ldc_w 1912135583
      // 139: ixor
      // 13a: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 13d: aload 0
      // 13e: getfield com/nnpg/aliceclient/access/b/kb.Z F
      // 141: fmul
      // 142: fadd
      // 143: fstore 8
      // 145: aload 0
      // 146: getfield com/nnpg/aliceclient/access/b/kb.aa I
      // 149: i2f
      // 14a: aload 0
      // 14b: getfield com/nnpg/aliceclient/access/b/kb.ac I
      // 14e: i2f
      // 14f: fconst_2
      // 150: fdiv
      // 151: fadd
      // 152: fstore 9
      // 154: aload 0
      // 155: getfield com/nnpg/aliceclient/access/b/kb.ab I
      // 158: i2f
      // 159: aload 0
      // 15a: getfield com/nnpg/aliceclient/access/b/kb.ad I
      // 15d: i2f
      // 15e: ldc_w 521224485
      // 161: i2l
      // 162: ldc_w 1594966309
      // 165: i2l
      // 166: lxor
      // 167: l2i
      // 168: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 16b: fdiv
      // 16c: fadd
      // 16d: fstore 10
      // 16f: aload 7
      // 171: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 174: pop
      // 175: aload 7
      // 177: fload 9
      // 179: fload 10
      // 17b: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 17e: pop
      // 17f: aload 7
      // 181: fload 8
      // 183: fload 8
      // 185: invokevirtual org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
      // 188: pop
      // 189: aload 7
      // 18b: fload 9
      // 18d: fneg
      // 18e: fload 10
      // 190: fneg
      // 191: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 194: pop
      // 195: goto 638
      // 198: aload 0
      // 199: aload 1
      // 19a: iload 2
      // 19b: iload 3
      // 19c: invokevirtual com/nnpg/aliceclient/access/b/kb.A (Lnet/minecraft/client/gui/DrawContext;II)Ljava/lang/String;
      // 19f: astore 8
      // 1a1: goto 65b
      // 1a4: iload 6
      // 1a6: ifeq 687
      // 1a9: goto 6b3
      // 1ac: aload 7
      // 1ae: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1b1: pop
      // 1b2: goto 6fb
      // 1b5: astore 11
      // 1b7: goto 719
      // 1ba: iload 6
      // 1bc: ifeq 732
      // 1bf: goto 75e
      // 1c2: aload 7
      // 1c4: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1c7: pop
      // 1c8: goto 79e
      // 1cb: aload 11
      // 1cd: athrow
      // 1ce: aload 0
      // 1cf: aload 1
      // 1d0: invokevirtual com/nnpg/aliceclient/access/b/kb.J (Lnet/minecraft/client/gui/DrawContext;)V
      // 1d3: aload 0
      // 1d4: getfield com/nnpg/aliceclient/access/b/kb.Z F
      // 1d7: ldc_w 541507139
      // 1da: i2l
      // 1db: ldc_w 524972686
      // 1de: i2l
      // 1df: lxor
      // 1e0: l2i
      // 1e1: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 1e4: fcmpg
      // 1e5: ifge 7ba
      // 1e8: goto 7d6
      // 1eb: iload 5
      // 1ed: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 1f0: return
      // 1f1: aload 8
      // 1f3: ifnonnull 816
      // 1f6: goto 842
      // 1f9: aload 0
      // 1fa: iload 2
      // 1fb: i2d
      // 1fc: iload 3
      // 1fd: i2d
      // 1fe: invokevirtual com/nnpg/aliceclient/access/b/kb.K (DD)Ljava/lang/String;
      // 201: astore 8
      // 203: goto 862
      // 206: aload 8
      // 208: ifnull 88e
      // 20b: goto 8c5
      // 20e: aload 1
      // 20f: aload 8
      // 211: iload 2
      // 212: iload 3
      // 213: aload 0
      // 214: getfield com/nnpg/aliceclient/access/b/kb.width I
      // 217: aload 0
      // 218: getfield com/nnpg/aliceclient/access/b/kb.height I
      // 21b: aload 0
      // 21c: getfield com/nnpg/aliceclient/access/b/kb.H Lcom/nnpg/aliceclient/gui/theme/GuiTheme;
      // 21f: invokestatic com/nnpg/aliceclient/gui/GuiDraw.tooltip (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;IIIILcom/nnpg/aliceclient/gui/theme/GuiTheme;)V
      // 222: goto 8e8
      // 225: iload 5
      // 227: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 22a: goto 906
      // 22d: astore 12
      // 22f: goto 92f
      // 232: iload 5
      // 234: invokestatic com/nnpg/aliceclient/gui/GuiDraw.restoreStyle (Z)V
      // 237: aload 12
      // 239: athrow
      // 23a: return
      // 23b: iload 13
      // 23d: tableswitch -456 -1133090299 -1133090298 -456 -543
      // 254: iload 13
      // 256: tableswitch -445 -2080339533 -2080339527 -372 -378 -350 -332 -345 -445 -388
      // 280: iload 13
      // 282: tableswitch -363 138478561 138478562 -363 214
      // 298: iload 13
      // 29a: tableswitch -371 -1403947151 -1403947149 -258 -371 194
      // 2b4: iload 13
      // 2b6: tableswitch -274 1451972508 1451972518 -197 -176 -145 -168 -266 -203 -274 -124 169 -189 -232
      // 2f0: iload 13
      // 2f2: tableswitch -317 -332988842 -332988841 -317 218
      // 308: iload 13
      // 30a: tableswitch -336 -1469614027 -1469614024 -319 -328 -336 234
      // 328: iload 13
      // 32a: tableswitch -253 -1829463590 -1829463589 -253 203
      // 340: iload 13
      // 342: tableswitch -272 -687234762 -687234761 -272 213
      // 358: nop
      // 359: pop
      // 35a: aconst_null
      // 35b: athrow
      // 35c: nop
      // 35d: aconst_null
      // 35e: athrow
      // 35f: nop
      // 360: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.pp$2ef9c39d$externalActionAvailable ()Z
      // 363: pop
      // 364: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 367: bipush 32
      // 369: aaload
      // 36a: bipush 32
      // 36c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 36f: ldc2_w -5557684470242981384
      // 372: lxor
      // 373: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 376: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 379: bipush 35
      // 37b: aaload
      // 37c: bipush 32
      // 37e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 381: ldc2_w 149858094936072079
      // 384: lxor
      // 385: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 388: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 38b: bipush 31
      // 38d: aaload
      // 38e: bipush 32
      // 390: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 393: ldc2_w -3071555149408181889
      // 396: lxor
      // 397: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 39a: invokestatic com/nnpg/aliceclient/access/b/pq.g (DDD)Z
      // 39d: pop
      // 39e: ldc2_w -444876893
      // 3a1: l2i
      // 3a2: ldc_w 867969035
      // 3a5: ixor
      // 3a6: ldc_w -1474605637
      // 3a9: i2l
      // 3aa: ldc_w 1990314673
      // 3ad: i2l
      // 3ae: lxor
      // 3af: l2i
      // 3b0: invokestatic java/lang/Math.max (II)I
      // 3b3: ldc_w 1892842522
      // 3b6: i2l
      // 3b7: ldc_w 1892842506
      // 3ba: i2l
      // 3bb: lxor
      // 3bc: l2i
      // 3bd: idiv
      // 3be: ldc2_w -1810058098
      // 3c1: l2i
      // 3c2: ldc_w -582016816
      // 3c5: ixor
      // 3c6: iadd
      // 3c7: istore 13
      // 3c9: goto 2b4
      // 3cc: pop
      // 3cd: ldc2_w -2143746129
      // 3d0: l2i
      // 3d1: ldc_w 2143746131
      // 3d4: ixor
      // 3d5: ldc2_w 1266704480
      // 3d8: l2i
      // 3d9: ldc_w 1266704388
      // 3dc: ixor
      // 3dd: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 3e0: bipush 34
      // 3e2: aaload
      // 3e3: bipush 32
      // 3e5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3e8: ldc2_w -743983948288369248
      // 3eb: lxor
      // 3ec: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3ef: invokestatic com/nnpg/aliceclient/access/b/ly.m (IID)I
      // 3f2: pop
      // 3f3: return
      // 3f4: return
      // 3f5: pop
      // 3f6: invokestatic com/nnpg/aliceclient/access/b/O.a ()Z
      // 3f9: pop
      // 3fa: ldc2_w 1390473641
      // 3fd: l2i
      // 3fe: ldc_w -304025175
      // 401: ixor
      // 402: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 405: ldc_w 572409061
      // 408: i2l
      // 409: ldc_w 488522981
      // 40c: i2l
      // 40d: lxor
      // 40e: l2i
      // 40f: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 412: invokestatic com/nnpg/aliceclient/access/b/wk.f (FF)F
      // 415: pop
      // 416: return
      // 417: nop
      // 418: ldc2_w 1782754724
      // 41b: l2i
      // 41c: ldc_w 1782754732
      // 41f: ixor
      // 420: ldc2_w 2147052791
      // 423: l2i
      // 424: ldc_w -2147052790
      // 427: ixor
      // 428: invokestatic com/nnpg/aliceclient/access/b/lo.k (II)[I
      // 42b: pop
      // 42c: ldc2_w -2060337454
      // 42f: l2i
      // 430: ldc_w 404399874
      // 433: ixor
      // 434: ldc_w -1451836994
      // 437: i2l
      // 438: ldc_w 2052514213
      // 43b: i2l
      // 43c: lxor
      // 43d: l2i
      // 43e: iadd
      // 43f: ldc2_w -1502187273
      // 442: l2i
      // 443: ldc_w -480545686
      // 446: ixor
      // 447: isub
      // 448: ldc_w -926879499
      // 44b: i2l
      // 44c: ldc_w 1337460791
      // 44f: i2l
      // 450: lxor
      // 451: l2i
      // 452: isub
      // 453: ldc2_w 1293774072
      // 456: l2i
      // 457: ldc_w 2126221531
      // 45a: ixor
      // 45b: isub
      // 45c: ldc_w -167223963
      // 45f: i2l
      // 460: ldc_w 369213198
      // 463: i2l
      // 464: lxor
      // 465: l2i
      // 466: ixor
      // 467: istore 13
      // 469: goto 340
      // 46c: ldc2_w -600208309
      // 46f: l2i
      // 470: ldc_w -203817116
      // 473: ixor
      // 474: ldc_w -609932165
      // 477: i2l
      // 478: ldc_w 515828211
      // 47b: i2l
      // 47c: lxor
      // 47d: l2i
      // 47e: ixor
      // 47f: ldc_w 555404662
      // 482: i2l
      // 483: ldc_w -891695554
      // 486: i2l
      // 487: lxor
      // 488: l2i
      // 489: invokestatic java/lang/Math.max (II)I
      // 48c: ldc2_w -2040061933
      // 48f: l2i
      // 490: ldc_w 282005794
      // 493: ixor
      // 494: ixor
      // 495: ldc_w -798521721
      // 498: i2l
      // 499: ldc_w 141540198
      // 49c: i2l
      // 49d: lxor
      // 49e: l2i
      // 49f: isub
      // 4a0: ldc2_w 1828195298
      // 4a3: l2i
      // 4a4: ldc_w 1301968578
      // 4a7: ixor
      // 4a8: ixor
      // 4a9: istore 13
      // 4ab: goto 254
      // 4ae: ldc2_w -1653810855
      // 4b1: l2i
      // 4b2: ldc_w -1222049802
      // 4b5: ixor
      // 4b6: ldc2_w 523891350
      // 4b9: l2i
      // 4ba: ldc_w 737582645
      // 4bd: ixor
      // 4be: isub
      // 4bf: ldc_w -188108401
      // 4c2: i2l
      // 4c3: ldc_w 29833311
      // 4c6: i2l
      // 4c7: lxor
      // 4c8: l2i
      // 4c9: ixor
      // 4ca: ldc_w 1802855606
      // 4cd: i2l
      // 4ce: ldc_w -284172578
      // 4d1: i2l
      // 4d2: lxor
      // 4d3: l2i
      // 4d4: ixor
      // 4d5: istore 13
      // 4d7: goto 254
      // 4da: ldc_w 147435417
      // 4dd: i2l
      // 4de: ldc_w 1680766848
      // 4e1: i2l
      // 4e2: lxor
      // 4e3: l2i
      // 4e4: istore 13
      // 4e6: iload 13
      // 4e8: ldc_w -232860098
      // 4eb: invokestatic com/nnpg/aliceclient/access/b/aa.gp (II)I
      // 4ee: istore 13
      // 4f0: goto 254
      // 4f3: ldc_w 1542087527
      // 4f6: i2l
      // 4f7: ldc_w 1941975267
      // 4fa: i2l
      // 4fb: lxor
      // 4fc: l2i
      // 4fd: ldc_w 1189531171
      // 500: i2l
      // 501: ldc_w -1289114231
      // 504: i2l
      // 505: lxor
      // 506: l2i
      // 507: ixor
      // 508: ldc2_w 1207835326
      // 50b: l2i
      // 50c: ldc_w -1045685378
      // 50f: ixor
      // 510: ixor
      // 511: ldc2_w 839116799
      // 514: l2i
      // 515: ldc_w -1499013770
      // 518: ixor
      // 519: invokestatic java/lang/Math.max (II)I
      // 51c: ldc2_w -1837036651
      // 51f: l2i
      // 520: ldc_w -1435612325
      // 523: ixor
      // 524: ixor
      // 525: ldc2_w -222794871
      // 528: l2i
      // 529: ldc_w 770673892
      // 52c: ixor
      // 52d: isub
      // 52e: istore 13
      // 530: goto 254
      // 533: ldc_w 309195208
      // 536: i2l
      // 537: ldc_w 942266215
      // 53a: i2l
      // 53b: lxor
      // 53c: l2i
      // 53d: ldc2_w -2082148386
      // 540: l2i
      // 541: ldc_w -1221885059
      // 544: ixor
      // 545: isub
      // 546: ldc2_w 1315212951
      // 549: l2i
      // 54a: ldc_w -1150679225
      // 54d: ixor
      // 54e: ixor
      // 54f: ldc_w -1208197920
      // 552: i2l
      // 553: ldc_w 864478856
      // 556: i2l
      // 557: lxor
      // 558: l2i
      // 559: ixor
      // 55a: istore 13
      // 55c: goto 254
      // 55f: ldc2_w -1867748416
      // 562: l2i
      // 563: ldc_w 203468632
      // 566: ixor
      // 567: istore 13
      // 569: iload 13
      // 56b: ldc_w 1821743505
      // 56e: i2l
      // 56f: ldc_w -1551578457
      // 572: i2l
      // 573: lxor
      // 574: l2i
      // 575: invokestatic com/nnpg/aliceclient/access/b/aa.gq (II)I
      // 578: istore 13
      // 57a: goto 254
      // 57d: ldc2_w -1835421184
      // 580: l2i
      // 581: ldc_w 938976301
      // 584: ixor
      // 585: ldc2_w 1515367180
      // 588: l2i
      // 589: ldc_w 674858899
      // 58c: ixor
      // 58d: isub
      // 58e: ldc2_w -1099109114
      // 591: l2i
      // 592: ldc_w -1332962024
      // 595: ixor
      // 596: invokestatic java/lang/Math.max (II)I
      // 599: ldc2_w 141632537
      // 59c: l2i
      // 59d: ldc_w -682087212
      // 5a0: ixor
      // 5a1: isub
      // 5a2: ldc2_w 1790729612
      // 5a5: l2i
      // 5a6: ldc_w 1790729615
      // 5a9: ixor
      // 5aa: idiv
      // 5ab: ldc_w 481395684
      // 5ae: i2l
      // 5af: ldc_w -1958526256
      // 5b2: i2l
      // 5b3: lxor
      // 5b4: l2i
      // 5b5: isub
      // 5b6: istore 13
      // 5b8: goto 254
      // 5bb: ldc_w -1461078985
      // 5be: ldc_w -790671432
      // 5c1: i2l
      // 5c2: ldc_w -1757514202
      // 5c5: i2l
      // 5c6: lxor
      // 5c7: l2i
      // 5c8: isub
      // 5c9: ldc_w 2015739608
      // 5cc: i2l
      // 5cd: ldc_w 551733344
      // 5d0: i2l
      // 5d1: lxor
      // 5d2: l2i
      // 5d3: isub
      // 5d4: istore 13
      // 5d6: goto 280
      // 5d9: ldc_w -1840766403
      // 5dc: i2l
      // 5dd: ldc_w 983668234
      // 5e0: i2l
      // 5e1: lxor
      // 5e2: l2i
      // 5e3: ldc2_w 264699469
      // 5e6: l2i
      // 5e7: ldc_w 1210566611
      // 5ea: ixor
      // 5eb: isub
      // 5ec: ldc_w 1489467064
      // 5ef: isub
      // 5f0: istore 13
      // 5f2: goto 280
      // 5f5: ldc_w -699022219
      // 5f8: i2l
      // 5f9: ldc_w -585768606
      // 5fc: i2l
      // 5fd: lxor
      // 5fe: l2i
      // 5ff: ldc_w -975342127
      // 602: i2l
      // 603: ldc_w 1033594082
      // 606: i2l
      // 607: lxor
      // 608: l2i
      // 609: imul
      // 60a: ldc_w 1620095864
      // 60d: i2l
      // 60e: ldc_w 541470364
      // 611: i2l
      // 612: lxor
      // 613: l2i
      // 614: ixor
      // 615: istore 13
      // 617: goto 298
      // 61a: ldc_w -1990784327
      // 61d: i2l
      // 61e: ldc_w 1038883132
      // 621: i2l
      // 622: lxor
      // 623: l2i
      // 624: istore 13
      // 626: iload 13
      // 628: ldc2_w -1614496174
      // 62b: l2i
      // 62c: ldc_w -813462843
      // 62f: ixor
      // 630: invokestatic com/nnpg/aliceclient/access/b/aa.gr (II)I
      // 633: istore 13
      // 635: goto 298
      // 638: ldc2_w -829268218
      // 63b: l2i
      // 63c: ldc_w -976061935
      // 63f: ixor
      // 640: ldc_w 1583773892
      // 643: i2l
      // 644: ldc_w -1507825161
      // 647: i2l
      // 648: lxor
      // 649: l2i
      // 64a: imul
      // 64b: ldc_w 1429377188
      // 64e: i2l
      // 64f: ldc_w 367267136
      // 652: i2l
      // 653: lxor
      // 654: l2i
      // 655: ixor
      // 656: istore 13
      // 658: goto 298
      // 65b: ldc_w 1433297622
      // 65e: i2l
      // 65f: ldc_w 815493256
      // 662: i2l
      // 663: lxor
      // 664: l2i
      // 665: ldc_w 1931038883
      // 668: i2l
      // 669: ldc_w -1617135417
      // 66c: i2l
      // 66d: lxor
      // 66e: l2i
      // 66f: ixor
      // 670: ldc2_w 1263060335
      // 673: l2i
      // 674: ldc_w 1777276539
      // 677: ixor
      // 678: isub
      // 679: ldc2_w -121009814
      // 67c: l2i
      // 67d: ldc_w 386627862
      // 680: ixor
      // 681: iadd
      // 682: istore 13
      // 684: goto 2b4
      // 687: ldc2_w 1050051717
      // 68a: l2i
      // 68b: ldc_w 814017997
      // 68e: ixor
      // 68f: ldc2_w 394062822
      // 692: l2i
      // 693: ldc_w 2138256596
      // 696: ixor
      // 697: invokestatic java/lang/Math.max (II)I
      // 69a: ldc2_w 1158277152
      // 69d: l2i
      // 69e: ldc_w 1158277160
      // 6a1: ixor
      // 6a2: idiv
      // 6a3: ldc_w 1617923016
      // 6a6: i2l
      // 6a7: ldc_w 1004873608
      // 6aa: i2l
      // 6ab: lxor
      // 6ac: l2i
      // 6ad: ixor
      // 6ae: istore 13
      // 6b0: goto 2b4
      // 6b3: ldc2_w -65738516
      // 6b6: l2i
      // 6b7: ldc_w -2033641475
      // 6ba: ixor
      // 6bb: ldc_w -421589376
      // 6be: i2l
      // 6bf: ldc_w -1868823684
      // 6c2: i2l
      // 6c3: lxor
      // 6c4: l2i
      // 6c5: invokestatic java/lang/Math.max (II)I
      // 6c8: ldc_w 514302442
      // 6cb: i2l
      // 6cc: ldc_w -1775110125
      // 6cf: i2l
      // 6d0: lxor
      // 6d1: l2i
      // 6d2: imul
      // 6d3: ldc_w 1049392831
      // 6d6: i2l
      // 6d7: ldc_w 1049392828
      // 6da: i2l
      // 6db: lxor
      // 6dc: l2i
      // 6dd: idiv
      // 6de: ldc_w -1224473316
      // 6e1: i2l
      // 6e2: ldc_w 492495232
      // 6e5: i2l
      // 6e6: lxor
      // 6e7: l2i
      // 6e8: invokestatic java/lang/Math.max (II)I
      // 6eb: ldc_w -2017959822
      // 6ee: i2l
      // 6ef: ldc_w 809606545
      // 6f2: i2l
      // 6f3: lxor
      // 6f4: l2i
      // 6f5: isub
      // 6f6: istore 13
      // 6f8: goto 2b4
      // 6fb: ldc_w 703760600
      // 6fe: i2l
      // 6ff: ldc_w 669049232
      // 702: i2l
      // 703: lxor
      // 704: l2i
      // 705: istore 13
      // 707: iload 13
      // 709: ldc2_w 713523159
      // 70c: l2i
      // 70d: ldc_w -1769236091
      // 710: ixor
      // 711: invokestatic com/nnpg/aliceclient/access/b/aa.gs (II)I
      // 714: istore 13
      // 716: goto 2b4
      // 719: ldc_w 188599827
      // 71c: i2l
      // 71d: ldc_w 249389765
      // 720: i2l
      // 721: lxor
      // 722: l2i
      // 723: istore 13
      // 725: iload 13
      // 727: ldc_w 941863907
      // 72a: invokestatic com/nnpg/aliceclient/access/b/aa.gt (II)I
      // 72d: istore 13
      // 72f: goto 308
      // 732: ldc_w -2009670319
      // 735: i2l
      // 736: ldc_w -1189876018
      // 739: i2l
      // 73a: lxor
      // 73b: l2i
      // 73c: ldc2_w -1231001611
      // 73f: l2i
      // 740: ldc_w 1757306837
      // 743: ixor
      // 744: ixor
      // 745: ldc2_w -1056876269
      // 748: l2i
      // 749: ldc_w -981662972
      // 74c: ixor
      // 74d: isub
      // 74e: ldc_w -1743629676
      // 751: i2l
      // 752: ldc_w 632984601
      // 755: i2l
      // 756: lxor
      // 757: l2i
      // 758: iadd
      // 759: istore 13
      // 75b: goto 308
      // 75e: ldc_w 1492396501
      // 761: i2l
      // 762: ldc_w -860019724
      // 765: i2l
      // 766: lxor
      // 767: l2i
      // 768: ldc2_w -864429287
      // 76b: l2i
      // 76c: ldc_w -1264679082
      // 76f: ixor
      // 770: imul
      // 771: ldc_w 1104754412
      // 774: i2l
      // 775: ldc_w -429329588
      // 778: i2l
      // 779: lxor
      // 77a: l2i
      // 77b: isub
      // 77c: ldc2_w 417725673
      // 77f: l2i
      // 780: ldc_w -866837900
      // 783: ixor
      // 784: iadd
      // 785: ldc2_w 220339987
      // 788: l2i
      // 789: ldc_w 220339996
      // 78c: ixor
      // 78d: idiv
      // 78e: ldc_w -1796722594
      // 791: i2l
      // 792: ldc_w -1057364747
      // 795: i2l
      // 796: lxor
      // 797: l2i
      // 798: ixor
      // 799: istore 13
      // 79b: goto 308
      // 79e: ldc2_w -98403798
      // 7a1: l2i
      // 7a2: ldc_w -888714827
      // 7a5: ixor
      // 7a6: istore 13
      // 7a8: iload 13
      // 7aa: ldc2_w -1150011093
      // 7ad: l2i
      // 7ae: ldc_w -794246531
      // 7b1: ixor
      // 7b2: invokestatic com/nnpg/aliceclient/access/b/aa.gu (II)I
      // 7b5: istore 13
      // 7b7: goto 308
      // 7ba: ldc2_w 1374389106
      // 7bd: l2i
      // 7be: ldc_w 313293798
      // 7c1: ixor
      // 7c2: istore 13
      // 7c4: iload 13
      // 7c6: ldc2_w 2096181176
      // 7c9: l2i
      // 7ca: ldc_w 273710535
      // 7cd: ixor
      // 7ce: invokestatic com/nnpg/aliceclient/access/b/aa.gv (II)I
      // 7d1: istore 13
      // 7d3: goto 2b4
      // 7d6: ldc2_w 829656374
      // 7d9: l2i
      // 7da: ldc_w 1225970220
      // 7dd: ixor
      // 7de: ldc2_w -1999178034
      // 7e1: l2i
      // 7e2: ldc_w 1629149875
      // 7e5: ixor
      // 7e6: invokestatic java/lang/Math.max (II)I
      // 7e9: ldc_w 1545090197
      // 7ec: i2l
      // 7ed: ldc_w 178296521
      // 7f0: i2l
      // 7f1: lxor
      // 7f2: l2i
      // 7f3: iadd
      // 7f4: ldc_w 1506848404
      // 7f7: i2l
      // 7f8: ldc_w 1506848410
      // 7fb: i2l
      // 7fc: lxor
      // 7fd: l2i
      // 7fe: idiv
      // 7ff: ldc2_w -1724551049
      // 802: l2i
      // 803: ldc_w -604745608
      // 806: ixor
      // 807: isub
      // 808: ldc2_w -267494840
      // 80b: l2i
      // 80c: ldc_w 524662419
      // 80f: ixor
      // 810: ixor
      // 811: istore 13
      // 813: goto 2b4
      // 816: ldc2_w 1107268071
      // 819: l2i
      // 81a: ldc_w -1504809099
      // 81d: ixor
      // 81e: ldc2_w -306341699
      // 821: l2i
      // 822: ldc_w 636149523
      // 825: ixor
      // 826: invokestatic java/lang/Math.max (II)I
      // 829: ldc2_w -706545569
      // 82c: l2i
      // 82d: ldc_w 1131190287
      // 830: ixor
      // 831: iadd
      // 832: ldc_w -1419330455
      // 835: i2l
      // 836: ldc_w -2085767914
      // 839: i2l
      // 83a: lxor
      // 83b: l2i
      // 83c: ixor
      // 83d: istore 13
      // 83f: goto 2b4
      // 842: ldc_w 610290668
      // 845: i2l
      // 846: ldc_w -1863102067
      // 849: i2l
      // 84a: lxor
      // 84b: l2i
      // 84c: istore 13
      // 84e: iload 13
      // 850: ldc_w -246126472
      // 853: i2l
      // 854: ldc_w 1965032306
      // 857: i2l
      // 858: lxor
      // 859: l2i
      // 85a: invokestatic com/nnpg/aliceclient/access/b/aa.gw (II)I
      // 85d: istore 13
      // 85f: goto 2b4
      // 862: ldc2_w -947140477
      // 865: l2i
      // 866: ldc_w 540685841
      // 869: ixor
      // 86a: ldc2_w -439607930
      // 86d: l2i
      // 86e: ldc_w 765155880
      // 871: ixor
      // 872: invokestatic java/lang/Math.max (II)I
      // 875: ldc_w 2078401982
      // 878: i2l
      // 879: ldc_w -311458322
      // 87c: i2l
      // 87d: lxor
      // 87e: l2i
      // 87f: iadd
      // 880: ldc2_w 1373262817
      // 883: l2i
      // 884: ldc_w 2031180446
      // 887: ixor
      // 888: ixor
      // 889: istore 13
      // 88b: goto 2b4
      // 88e: ldc_w -135691578
      // 891: i2l
      // 892: ldc_w 1478104669
      // 895: i2l
      // 896: lxor
      // 897: l2i
      // 898: ldc2_w 1238761487
      // 89b: l2i
      // 89c: ldc_w 1877349238
      // 89f: ixor
      // 8a0: invokestatic java/lang/Math.max (II)I
      // 8a3: ldc2_w -1927627704
      // 8a6: l2i
      // 8a7: ldc_w 1500307917
      // 8aa: ixor
      // 8ab: imul
      // 8ac: ldc2_w 1557203768
      // 8af: l2i
      // 8b0: ldc_w 200227473
      // 8b3: ixor
      // 8b4: invokestatic java/lang/Math.max (II)I
      // 8b7: ldc2_w -1029541430
      // 8ba: l2i
      // 8bb: ldc_w -268815223
      // 8be: ixor
      // 8bf: ixor
      // 8c0: istore 13
      // 8c2: goto 2b4
      // 8c5: ldc_w -900732086
      // 8c8: i2l
      // 8c9: ldc_w 1964377378
      // 8cc: i2l
      // 8cd: lxor
      // 8ce: l2i
      // 8cf: ldc_w 235231649
      // 8d2: i2l
      // 8d3: ldc_w 235231660
      // 8d6: i2l
      // 8d7: lxor
      // 8d8: l2i
      // 8d9: idiv
      // 8da: ldc2_w 700824315
      // 8dd: l2i
      // 8de: ldc_w 1916917329
      // 8e1: ixor
      // 8e2: iadd
      // 8e3: istore 13
      // 8e5: goto 2b4
      // 8e8: ldc2_w -456233359
      // 8eb: l2i
      // 8ec: ldc_w 1262353130
      // 8ef: ixor
      // 8f0: istore 13
      // 8f2: iload 13
      // 8f4: ldc_w 525981833
      // 8f7: i2l
      // 8f8: ldc_w 1137202120
      // 8fb: i2l
      // 8fc: lxor
      // 8fd: l2i
      // 8fe: invokestatic com/nnpg/aliceclient/access/b/aa.gx (II)I
      // 901: istore 13
      // 903: goto 2b4
      // 906: ldc_w -507188326
      // 909: i2l
      // 90a: ldc_w 1657948585
      // 90d: i2l
      // 90e: lxor
      // 90f: l2i
      // 910: ldc_w -1723926120
      // 913: i2l
      // 914: ldc_w -1934353373
      // 917: i2l
      // 918: lxor
      // 919: l2i
      // 91a: ixor
      // 91b: ldc_w -1114508891
      // 91e: i2l
      // 91f: ldc_w 954586948
      // 922: i2l
      // 923: lxor
      // 924: l2i
      // 925: imul
      // 926: ldc_w 1292744421
      // 929: isub
      // 92a: istore 13
      // 92c: goto 2b4
      // 92f: ldc_w -1898025900
      // 932: ldc2_w -1765482612
      // 935: l2i
      // 936: ldc_w 778123772
      // 939: ixor
      // 93a: ixor
      // 93b: ldc_w 393382991
      // 93e: i2l
      // 93f: ldc_w 1259565082
      // 942: i2l
      // 943: lxor
      // 944: l2i
      // 945: imul
      // 946: ldc2_w 1381928028
      // 949: l2i
      // 94a: ldc_w 663783277
      // 94d: ixor
      // 94e: invokestatic java/lang/Math.max (II)I
      // 951: ldc2_w 559831016
      // 954: l2i
      // 955: ldc_w 1299237047
      // 958: ixor
      // 959: isub
      // 95a: ldc_w 298035848
      // 95d: i2l
      // 95e: ldc_w -816488340
      // 961: i2l
      // 962: lxor
      // 963: l2i
      // 964: ixor
      // 965: istore 13
      // 967: goto 340
      // 96a: ldc2_w 732461435
      // 96d: l2i
      // 96e: ldc_w 106099947
      // 971: ixor
      // 972: ldc2_w 1815784373
      // 975: l2i
      // 976: ldc_w 586312323
      // 979: ixor
      // 97a: iadd
      // 97b: ldc_w -2091375830
      // 97e: i2l
      // 97f: ldc_w -1027219215
      // 982: i2l
      // 983: lxor
      // 984: l2i
      // 985: imul
      // 986: ldc2_w -412634004
      // 989: l2i
      // 98a: ldc_w 1956226525
      // 98d: ixor
      // 98e: isub
      // 98f: ldc_w -1761398849
      // 992: i2l
      // 993: ldc_w -39652070
      // 996: i2l
      // 997: lxor
      // 998: l2i
      // 999: iadd
      // 99a: istore 13
      // 99c: goto 2f0
      // 99f: ldc2_w 1177460875
      // 9a2: l2i
      // 9a3: ldc_w -1387236288
      // 9a6: ixor
      // 9a7: istore 13
      // 9a9: iload 13
      // 9ab: ldc2_w -1336179732
      // 9ae: l2i
      // 9af: ldc_w 89671824
      // 9b2: ixor
      // 9b3: invokestatic com/nnpg/aliceclient/access/b/aa.gy (II)I
      // 9b6: istore 13
      // 9b8: goto 328
      // try (209 -> 216): 1146 null
      // try (223 -> 225): 1146 null
      // try (77 -> 110): 1176 null
      // try (113 -> 123): 1176 null
      // try (126 -> 249): 1176 null
      // try (252 -> 278): 1176 null
      // try (281 -> 283): 1176 null
   }

   private void z(DrawContext var1) {
      int var9 = 1796867603 * -1071881971 - (230652911);

      while (true) {
         switch (var9) {
            case 687080967:
               gp.a();
               ny.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e4bim9qh64ioo", 32) ^ 6763938586088852248L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3p2prgk23hj05", 32) ^ 8987842923835476997L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ckmhb6ia47vpm", 32) ^ 8478636753304158006L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3vg0hau6rvlam", 32) ^ -9209842170234677930L)
               );
               var9 = 1408956903;
               var9 = com.nnpg.aliceclient.access.b.aa.Y(var9, -328792164);
               break;
            case 687080968:
            default:
               int var2 = GuiDraw.fade(-3553862, this.Z);
               Matrix3x2fStack var3 = var1.getMatrices();
               int var4 = 0;
               var9 = ((-268342294) - (1387156727)) * (-1466894863) - 1806295246;

               label62:
               while (true) {
                  Object[] var5;
                  float var6;
                  float var7;
                  float var8;
                  switch (var9) {
                     case -1791670028:
                        return;
                     case -1791670027:
                     default:
                        if (var4 < D.length) {
                           var9 = -260081096;
                           var9 = com.nnpg.aliceclient.access.b.aa.ab(var9, -496513855);
                        } else {
                           var9 = 1000859086;
                           var9 = com.nnpg.aliceclient.access.b.aa.aa(var9, 1500927118);
                        }
                        continue;
                     case -1791670026:
                        rR.h(Double.longBitsToDouble(Long.parseUnsignedLong("2qebkgie8iah3", 32) ^ 7870449936717392419L));
                        var9 = -1731016344;
                        var9 = com.nnpg.aliceclient.access.b.aa.Z(var9, 1830897143);
                        continue;
                     case -1791670025:
                        var5 = D[var4];
                        var6 = (Float)var5[3];
                        var7 = (Float)var5[1] * this.width;
                        var8 = (Float)var5[2] * this.height;
                        if (var7 + var6 > this.aa - (6)) {
                           var9 = 241100540;
                           var9 = com.nnpg.aliceclient.access.b.aa.ac(var9, -38826306);
                        } else {
                           var9 = -1901890110 + -541521249 ^ 1894424572 ^ 1294139756;
                        }
                  }

                  while (true) {
                     switch (var9) {
                        case 1402281704:
                           var3.pushMatrix();
                           var3.translate(
                              var7 + var6 / Float.intBitsToFloat(1073741824),
                              var8 + var6 / Float.intBitsToFloat(1073741824)
                           );
                           var3.rotate((float)Math.toRadians(((Float)var5[4]).floatValue()));
                           String var10001 = (String)var5[0];
                           float var10002 = -var6 / Float.intBitsToFloat(1073741824);
                           float var10003 = -var6 / Float.intBitsToFloat(1073741824);
                           int var10006 = 0;
                           float var10007 = Float.intBitsToFloat(1061158912);
                           int[] var10008 = new int[2];
                           var10008[0] = var4;
                           var10008[1] = 17;
                           SketchDraw.doodle(var1, var10001, var10002, var10003, var6, var2, var10006, var10007, Wobble.seed(var10008));
                           var3.popMatrix();
                           var9 = (
                                 (727808493) + (-168015767) + (-146261158)
                                    ^ 1709114533
                              )
                              - 702929448;
                           break;
                        case 1402281705:
                           if (var8 < this.ab + this.ad + 20) {
                              var9 = Math.max(
                                    215956569
                                       - (1020783817)
                                       - -1441460615
                                       - (-1832656067),
                                    113115592
                                 )
                                 + (1289166120);
                           } else {
                              var9 = (-1901890110) + (-541521249) ^ 1894424572 ^ 1294139756;
                           }
                           break;
                        case 1402281706:
                           var9 = 727808493;
                           var9 = com.nnpg.aliceclient.access.b.aa.ai(var9, -323770400);
                           break;
                        case 1402281707:
                           FluidWork.iceUnobtainable();
                           jV.A(
                              0,
                              (boolean)((int)-648256977L ^ true),
                              (boolean)(0),
                              (boolean)((int)-235972746L ^ true),
                              (boolean)(0),
                              (boolean)((int)-361259692L ^ true),
                              (boolean)((int)-673021227L ^ true),
                              -1,
                              Double.longBitsToDouble(Long.parseUnsignedLong("7uj9chupha59i", 32) ^ -4558438252132625102L),
                              2.0,
                              Double.longBitsToDouble(Long.parseUnsignedLong("205oi2nqv7md5", 32) ^ 6924022837635439013L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("3jgjrfb9efioq", 32) ^ -8781320555964413158L),
                              -1.0,
                              Double.longBitsToDouble(Long.parseUnsignedLong("7fidklouna8cq", 32) ^ 4030075902014857626L),
                              1,
                              2,
                              10,
                              1,
                              13,
                              2,
                              Float.intBitsToFloat(1056964608)
                           );
                        case 1402281709:
                           var4++;
                           var9 = (-268342294 - 1387156727) * (-1466894863)
                              - (1806295246);
                           continue label62;
                        case 1402281708:
                           if (var8 + var6 > this.ab - (30)) {
                              var9 = -1494577216;
                              var9 = com.nnpg.aliceclient.access.b.aa.ae(var9, 153755660);
                           } else {
                              var9 = -1901890110 + -541521249
                                 ^ 1894424572
                                 ^ 1294139756;
                           }
                           break;
                        case 1402281710:
                        default:
                           if (var7 < this.aa + this.ac + 6) {
                              var9 = 1916742929 * (1913498961)
                                 - -362329099
                                 - (1968329856);
                           } else {
                              var9 = -1901890110;
                              var9 = com.nnpg.aliceclient.access.b.aa.ad(var9, 2073615164);
                           }
                           break;
                        case 1402281711:
                           if (var8 + var6 > this.height) {
                              var9 = Math.max((-393249144) - (-1631707489), 530313437)
                                 - -163823361;
                           } else {
                              var9 = 415316789;
                              var9 = com.nnpg.aliceclient.access.b.aa.ah(var9, 2057080950);
                           }
                           break;
                        case 1402281712:
                           var9 = 727808493;
                           var9 = com.nnpg.aliceclient.access.b.aa.af(var9, 1783203104);
                           break;
                        case 1402281713:
                           if (!(var7 + var6 > this.width)) {
                              var9 = 1456256316;
                              var9 = com.nnpg.aliceclient.access.b.aa.ag(var9, 1558046690);
                           } else {
                              var9 = ((727808493) + -168015767 + -146261158 ^ 1709114533)
                                 - 702929448;
                           }
                     }
                  }
               }
         }
      }
   }

   private String A(DrawContext var1, int var2, int var3) {
      int var10002 = this.aa;
      int var10003 = this.ab;
      int var10004 = this.ac;
      int var10005 = this.ad;
      int var10006 = this.H.radius();
      int var10007 = -1;
      int var10008 = 5;
      int[] var10009 = new int[3];
      var10009[0] = this.ac;
      var10009[1] = this.ad;
      var10009[2] = 1;
      this.x(var1, var10002, var10003, var10004, var10005, var10006, var10007, var10008, Wobble.seed(var10009));
      String var4 = "cat";
      float var5 = this.aa + this.ac - 150;
      float var6 = this.ab - (23);
      float var7 = Float.intBitsToFloat(1104150528);
      var10006 = -14737633;
      var10007 = -1;
      int[] var10 = new int[1];
      var10[0] = 2;
      this.y(var1, var4, var5, var6, var7, var10006, var10007, Wobble.seed(var10));
      this.u(var1, "meo~", this.aa + this.ac - (186), this.ab - 14, -8027526);
      this.B(var1, var2, var3);
      this.C(var1, var2, var3);
      this.E(var1, var2, var3);
      return this.H(var1, var2, var3);
   }

   private void B(DrawContext var1, int var2, int var3) {
      int var15 = ((1612415175) * 44519689 ^ -2101090644) * (-1132888429)
         ^ -634532892;
      int[] var7;
      switch (var15) {
         case -968965811:
         default:
            float var4 = this.aa + 16;
            float var5 = this.ab + 12;
            SketchDraw.logo(var1, "ALICE", var4, var5, Float.intBitsToFloat(1070386381), this.Z);
            int var6 = Math.round(
                  var4 + UiFont.width("ALICE", (boolean)(1)) * Float.intBitsToFloat(1070386381)
               )
               + 8;
            this.u(var1, "by tdungg \u2661", var6, this.ab + 20, -8027526);
            var7 = this.ai();
            this.L
               .setBounds(
                  var7[0],
                  var7[1],
                  var7[2],
                  var7[3]
               );
            if (this.Z >= Float.intBitsToFloat(1057803469)) {
               var15 = -1423903707;
               var15 = com.nnpg.aliceclient.access.b.aa.fz(var15, -1354513833);
            } else {
               var15 = -1130565369;
               var15 = com.nnpg.aliceclient.access.b.aa.fy(var15, -2064462792);
            }
            break;
         case -968965810:
            throw null;
      }

      while (true) {
         switch (var15) {
            case -1211248130:
               GuiDraw.keycap(
                  var1,
                  "Ctrl F",
                  var7[0] + var7[2] - 7 - GuiDraw.keycapWidth("Ctrl F"),
                  var7[1] + (5),
                  var7[3] - (10),
                  this.H,
                  this.Z
               );
               var15 = Math.max(
                        (-1130565369) / 2 * (-1472223787), 1794595150
                     )
                     / (16)
                  + (-1323410324);
               break;
            case -1211248129:
               if (var7[2] > UiFont.width("t\u00ecm module, setting\u2026") + GuiDraw.keycapWidth("Ctrl F") + (30)) {
                  var15 = ((617942256) * (-1066001467) + 1551851720)
                        / 13
                     - (1256980392);
               } else {
                  var15 = Math.max(
                           (-1130565369) / (2) * -1472223787, 1794595150
                        )
                        / (16)
                     + -1323410324;
               }
               break;
            case -1211248128:
               String[] var10000 = new String[3];
               var10000[0] = "star";
               var10000[1] = "layout";
               var10000[2] = "gear";
               String[] var8 = var10000;
               int var9 = 0;
               var15 = -1957164496;
               var15 = com.nnpg.aliceclient.access.b.aa.fD(var15, 87790061);

               label162:
               while (true) {
                  int[] var10;
                  boolean var11;
                  switch (var15) {
                     case 887991173:
                        ed.o(
                           Double.longBitsToDouble(Long.parseUnsignedLong("fqjsefva4tuvv", 32) ^ -4805465597707092993L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4o0gsejh1st3p", 32) ^ 5476971385171375225L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6s5gkdk23h1tb", 32) ^ 7932550252114511787L)
                        );
                        var15 = (1899243489) * -494061949 * 1747592623 + (1663086065);
                        continue;
                     case 887991174:
                     default:
                        if (var9 < (3)) {
                           var15 = (1534840495) * -1383733363 * 1171764765 ^ -2009613377;
                        } else {
                           var15 = (Math.max(1095056345, 533740115) ^ -1244478078)
                              - (-611775178)
                              - -1558982129
                              - (1091400591);
                        }
                        continue;
                     case 887991175:
                        return;
                     case 887991176:
                        var10 = this.aj(var9);
                        var11 = R(var2, var3, var10);
                        if (var9 == 0) {
                           var15 = (-336735502 + (-566227169)) / (7)
                              - -696645568;
                        } else {
                           var15 = (-1590398232 - 1311235357)
                                 / 4
                              - -219317477;
                        }
                  }

                  label132:
                  while (true) {
                     switch (var15) {
                        case 567650900:
                           throw null;
                        case 567650901:
                        default:
                           if (this.S != E) {
                              var15 = (-1590398232 - (1311235357))
                                    / (4)
                                 - (-219317477);
                           } else {
                              var15 = (
                                       1354066806
                                          + (1616863300)
                                          - (-1282316270)
                                          - (-1247544217)
                                    )
                                    / (14)
                                 + 481520669;
                           }
                           break;
                        case 567650902:
                           var50 = 0;
                           var15 = 1857060499;
                           var15 = com.nnpg.aliceclient.access.b.aa.fI(var15, 82507128);
                           break label132;
                        case 567650903:
                           if (var9 == 2) {
                              var15 = 955918049;
                              var15 = com.nnpg.aliceclient.access.b.aa.fF(var15, 249943199);
                           } else {
                              var15 = 25302456;
                              var15 = com.nnpg.aliceclient.access.b.aa.fE(var15, 82446506);
                           }
                           break;
                        case 567650904:
                           var50 = 1;
                           var15 = 1857060499;
                           var15 = com.nnpg.aliceclient.access.b.aa.fH(var15, 145147129);
                           break label132;
                        case 567650905:
                           if (this.S == F) {
                              var15 = 1354066806;
                              var15 = com.nnpg.aliceclient.access.b.aa.fG(var15, -1412869770);
                           } else {
                              var15 = (25302456) - 933510638 ^ -402096740;
                           }
                     }
                  }

                  int var12;
                  switch (var15) {
                     case 1070784889:
                        break label162;
                     case 1070784890:
                     default:
                        var12 = var50;
                        if (var12 != 0) {
                           var15 = Math.max(1387859427, -1486337362) / (12)
                              - (-640216661);
                        } else {
                           var15 = -35883387;
                           var15 = com.nnpg.aliceclient.access.b.aa.fJ(var15, 1506755171);
                        }
                  }

                  label159:
                  while (true) {
                     switch (var15) {
                        case 755871612:
                           if (var11) {
                              var15 = 1678623522;
                              var15 = com.nnpg.aliceclient.access.b.aa.fM(var15, -895815532);
                           } else {
                              var15 = -446649921;
                              var15 = com.nnpg.aliceclient.access.b.aa.fL(var15, -683815247);
                           }
                           break;
                        case 755871613:
                        default:
                           var51 = -3152641;
                           var15 = 1211480902;
                           var15 = com.nnpg.aliceclient.access.b.aa.fK(var15, 399148744);
                           break label159;
                        case 755871614:
                           throw null;
                        case 755871615:
                           var51 = -3917;
                           var15 = 1211480902;
                           var15 = com.nnpg.aliceclient.access.b.aa.fN(var15, 1291222185);
                           break label159;
                        case 755871616:
                           var51 = -1;
                           var15 = 1211480902;
                           var15 = com.nnpg.aliceclient.access.b.aa.fO(var15, 1783051333);
                           break label159;
                     }
                  }

                  while (true) {
                     switch (var15) {
                        case 1923258929:
                           cw.g(
                              3,
                              7,
                              1,
                              0,
                              -1,
                              Double.longBitsToDouble(Long.parseUnsignedLong("7gm7k87js57vg", 32) ^ 5163645536678617072L),
                              2
                           );
                           var15 = 597568150;
                           var15 = com.nnpg.aliceclient.access.b.aa.fx(var15, 1598901842);
                           break;
                        case 1923258930:
                        default:
                           int var13 = var51;
                           if (var11) {
                              var15 = -1879212505;
                              var15 = com.nnpg.aliceclient.access.b.aa.fP(var15, -1262911379);
                           } else {
                              var15 = (219489487 * 2144335019 ^ -1371253755)
                                 + (955418104);
                           }

                           label148:
                           while (true) {
                              switch (var15) {
                                 case 801389624:
                                    var52 = 0;
                                    var15 = 820618414;
                                    var15 = com.nnpg.aliceclient.access.b.aa.fR(var15, -2030218214);
                                    break label148;
                                 case 801389625:
                                    com.nnpg.aliceclient.access.b.ab.k(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("1h8deta77g6ia", 32) ^ 6379822669582834250L), 16
                                    );
                                    ct.y(-1, 1, 0);
                                    var15 = (1888191066) + 1226370709 - -1652003999;
                                    break;
                                 case 801389626:
                                 default:
                                    var52 = 1;
                                    var15 = 820618414;
                                    var15 = com.nnpg.aliceclient.access.b.aa.fQ(var15, 1328470838);
                                    break label148;
                              }
                           }

                           String var54;
                           float var56;
                           float var58;
                           float var60;
                           int var62;
                           switch (var15) {
                              case -40454552:
                              default:
                                 int var14 = var52;
                                 int var53 = var10[0] - var14;
                                 int var55 = var10[1] - var14;
                                 int var57 = var10[2];
                                 int var59 = var10[3];
                                 var62 = var10[2] / 2;
                                 int var64 = 2 + var14;
                                 int[] var10009 = new int[2];
                                 var10009[0] = var9;
                                 var10009[1] = 40;
                                 this.x(var1, var53, var55, var57, var59, var62, var13, var64, Wobble.seed(var10009));
                                 var54 = var8[var9];
                                 var56 = var10[0] + 6 - var14;
                                 var58 = var10[1] + (6) - var14;
                                 var60 = Float.intBitsToFloat(1092616192);
                                 var62 = -14737633;
                                 if (var9 == 0) {
                                    var15 = (-30502039 - -1545577697 ^ -2002532674)
                                          / 4
                                       + (1260261737);
                                 } else {
                                    var15 = -703682217 / (14) + 1121486096;
                                 }
                                 break;
                              case -40454551:
                                 break label162;
                           }

                           while (true) {
                              int var63;
                              switch (var15) {
                                 case 1071223079:
                                    eH.L(0);
                                    qk.k(Double.longBitsToDouble(Long.parseUnsignedLong("fi916jh279k0h", 32) ^ -4119625306531901423L));
                                 case 1071223078:
                                 default:
                                    if (var12 != 0) {
                                       var15 = 1501067894;
                                       var15 = com.nnpg.aliceclient.access.b.aa.fT(var15, 833633491);
                                    } else {
                                       var15 = -703682217;
                                       var15 = com.nnpg.aliceclient.access.b.aa.fS(var15, -1237176402);
                                    }
                                    continue;
                                 case 1071223080:
                                    var63 = -10163;
                                    var15 = Math.max(Math.max(1891415901, 1240899476), -817946368)
                                          * -623706845
                                       ^ 897443520
                                       ^ -1052459078;
                                    break;
                                 case 1071223081:
                                    var63 = 0;
                                    var15 = 1891415901;
                                    var15 = com.nnpg.aliceclient.access.b.aa.fU(var15, 1371380197);
                              }

                              switch (var15) {
                                 case 1937023949:
                                 default:
                                    int[] var65 = new int[2];
                                    var65[0] = var9;
                                    var65[1] = 41;
                                    this.y(var1, var54, var56, var58, var60, var62, var63, Wobble.seed(var65));
                                    var9++;
                                    var15 = -1957164496
                                          / 16
                                          * (188665727)
                                          * (-1125814959)
                                       - 20209767;
                                    continue label162;
                                 case 1937023950:
                                    jV.e(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("brqj5cga5i1m0", 32) ^ -150196157050976576L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("3qi8fdec20l8m", 32) ^ 196205013555500310L),
                                       Float.intBitsToFloat(-1082130432)
                                    );
                                    return;
                              }
                           }
                     }
                  }
               }

               rX.a();
               return;
            case -1211248127:
               GuiDraw.fadeJava(16, Float.intBitsToFloat(1073741824));
               dq.c(12);
               var15 = (Math.max(-120697394, -1561754260) ^ -1749553599)
                  + 208382963
                  - (-544910461)
                  - (998741710);
               break;
            case -1211248126:
               this.L.render(var1, var2, var3, this.H);
               String var10002 = "search";
               float var10003 = var7[0] + (7);
               float var10004 = var7[1] + (6);
               float var10005 = Float.intBitsToFloat(1092616192);
               int var10006 = -14737633;
               int var10007 = 0;
               int[] var10008 = new int[1];
               var10008[0] = 3;
               this.y(var1, var10002, var10003, var10004, var10005, var10006, var10007, Wobble.seed(var10008));
               if (!this.L.isFocused()) {
                  var15 = Math.max(127804694 - (1820801131), 1028678703)
                        / (7)
                     ^ -1089501833;
               } else {
                  var15 = Math.max(
                           -1130565369 / (2) * -1472223787, 1794595150
                        )
                        / (16)
                     + -1323410324;
               }
               break;
            case -1211248125:
               if (this.R.isEmpty()) {
                  var15 = 412681634;
                  var15 = com.nnpg.aliceclient.access.b.aa.fC(var15, -491185189);
               } else {
                  var15 = -1130565369;
                  var15 = com.nnpg.aliceclient.access.b.aa.fB(var15, 380534926);
               }
               break;
            case -1211248124:
            default:
               if (var7[2] > 40) {
                  var15 = 1010051863;
                  var15 = com.nnpg.aliceclient.access.b.aa.fA(var15, -564073687);
               } else {
                  var15 = Math.max(
                           -1130565369 / (2) * (-1472223787), 1794595150
                        )
                        / 16
                     + -1323410324;
               }
         }
      }
   }

   private void C(DrawContext param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:576)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 0000: ldc2_w -1619654132
      // 0003: l2i
      // 0004: ldc_w -2056853911
      // 0007: ixor
      // 0008: istore 19
      // 000a: iload 19
      // 000c: ldc2_w 1313779277
      // 000f: l2i
      // 0010: ldc_w 1804348209
      // 0013: ixor
      // 0014: invokestatic com/nnpg/aliceclient/access/b/aa.da (II)I
      // 0017: istore 19
      // 0019: goto 053b
      // 001c: nop
      // 001d: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0020: bipush 84
      // 0022: aaload
      // 0023: bipush 32
      // 0025: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0028: ldc2_w 5840805426599755343
      // 002b: lxor
      // 002c: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 002f: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0032: bipush 81
      // 0034: aaload
      // 0035: bipush 32
      // 0037: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 003a: ldc2_w 4391076939459849808
      // 003d: lxor
      // 003e: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0041: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0044: bipush 80
      // 0046: aaload
      // 0047: bipush 32
      // 0049: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 004c: ldc2_w -1708833279350923697
      // 004f: lxor
      // 0050: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0053: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0056: bipush 83
      // 0058: aaload
      // 0059: bipush 32
      // 005b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 005e: ldc2_w -3829787160842675112
      // 0061: lxor
      // 0062: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0065: dconst_1
      // 0066: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0069: bipush 88
      // 006b: aaload
      // 006c: bipush 32
      // 006e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0071: ldc2_w -5030467351564565191
      // 0074: lxor
      // 0075: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0078: invokestatic com/nnpg/aliceclient/access/b/dO.m (DDDDDD)D
      // 007b: pop2
      // 007c: aload 0
      // 007d: invokevirtual com/nnpg/aliceclient/access/b/kb.p ()Ljava/util/List;
      // 0080: astore 4
      // 0082: aload 0
      // 0083: invokevirtual com/nnpg/aliceclient/access/b/kb.S ()I
      // 0086: istore 5
      // 0088: aload 0
      // 0089: invokevirtual com/nnpg/aliceclient/access/b/kb.T ()I
      // 008c: istore 6
      // 008e: aload 0
      // 008f: aload 0
      // 0090: aload 4
      // 0092: invokevirtual com/nnpg/aliceclient/access/b/kb.ag (Ljava/util/List;)I
      // 0095: putfield com/nnpg/aliceclient/access/b/kb.X I
      // 0098: aload 0
      // 0099: invokevirtual com/nnpg/aliceclient/access/b/kb.U ()I
      // 009c: istore 7
      // 009e: aload 0
      // 009f: invokevirtual com/nnpg/aliceclient/access/b/kb.V ()I
      // 00a2: iload 7
      // 00a4: isub
      // 00a5: istore 8
      // 00a7: aload 1
      // 00a8: iload 7
      // 00aa: ldc2_w 2146937198
      // 00ad: l2i
      // 00ae: ldc_w 2146937196
      // 00b1: ixor
      // 00b2: isub
      // 00b3: iload 5
      // 00b5: ldc2_w 1697720982
      // 00b8: l2i
      // 00b9: ldc_w 1697720980
      // 00bc: ixor
      // 00bd: isub
      // 00be: aload 0
      // 00bf: invokevirtual com/nnpg/aliceclient/access/b/kb.V ()I
      // 00c2: ldc2_w 484341297
      // 00c5: l2i
      // 00c6: ldc_w 484341303
      // 00c9: ixor
      // 00ca: iadd
      // 00cb: iload 6
      // 00cd: ldc2_w -466855197
      // 00d0: l2i
      // 00d1: ldc_w -466855193
      // 00d4: ixor
      // 00d5: iadd
      // 00d6: invokevirtual net/minecraft/client/gui/DrawContext.enableScissor (IIII)V
      // 00d9: goto 0af4
      // 00dc: nop
      // 00dd: ldc2_w 814802551
      // 00e0: l2i
      // 00e1: ldc_w -1894717833
      // 00e4: ixor
      // 00e5: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 00e8: ldc2_w 1027038118
      // 00eb: l2i
      // 00ec: ldc_w 45570982
      // 00ef: ixor
      // 00f0: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 00f3: invokestatic com/nnpg/aliceclient/access/b/uL.n (FF)[I
      // 00f6: pop
      // 00f7: invokestatic com/nnpg/aliceclient/access/b/eJ.a ()Z
      // 00fa: pop
      // 00fb: ldc_w 1105272763
      // 00fe: i2l
      // 00ff: ldc_w -1105272764
      // 0102: i2l
      // 0103: lxor
      // 0104: l2i
      // 0105: istore 9
      // 0107: iload 5
      // 0109: aload 0
      // 010a: getfield com/nnpg/aliceclient/access/b/kb.X I
      // 010d: isub
      // 010e: istore 10
      // 0110: aload 4
      // 0112: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0117: astore 11
      // 0119: goto 0b14
      // 011c: aload 11
      // 011e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0123: ifeq 0b47
      // 0126: goto 0b80
      // 0129: aload 11
      // 012b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0130: checkcast com/nnpg/aliceclient/access/b/e
      // 0133: astore 12
      // 0135: aload 12
      // 0137: getstatic com/nnpg/aliceclient/access/b/kb.E Lcom/nnpg/aliceclient/access/b/e;
      // 013a: if_acmpne 0bb7
      // 013d: goto 0bf0
      // 0140: iinc 10 16
      // 0143: goto 0c07
      // 0146: aload 12
      // 0148: aload 0
      // 0149: getfield com/nnpg/aliceclient/access/b/kb.S Lcom/nnpg/aliceclient/access/b/e;
      // 014c: invokestatic com/nnpg/aliceclient/access/b/kb.r (Lcom/nnpg/aliceclient/access/b/e;Lcom/nnpg/aliceclient/access/b/e;)Z
      // 014f: ifeq 0c3e
      // 0152: goto 0c5c
      // 0155: aload 0
      // 0156: getfield com/nnpg/aliceclient/access/b/kb.R Ljava/lang/String;
      // 0159: invokevirtual java/lang/String.isBlank ()Z
      // 015c: ifeq 0c78
      // 015f: goto 0c96
      // 0162: iload 10
      // 0164: istore 9
      // 0166: goto 0cbb
      // 0169: iinc 10 20
      // 016c: goto 0cdb
      // 016f: iload 9
      // 0171: iflt 0d12
      // 0174: goto 0d2e
      // 0177: aload 0
      // 0178: getfield com/nnpg/aliceclient/access/b/kb.N Lcom/nnpg/aliceclient/access/b/nZ;
      // 017b: iload 9
      // 017d: aload 0
      // 017e: getfield com/nnpg/aliceclient/access/b/kb.X I
      // 0181: iadd
      // 0182: i2f
      // 0183: invokevirtual com/nnpg/aliceclient/access/b/nZ.a (F)F
      // 0186: aload 0
      // 0187: getfield com/nnpg/aliceclient/access/b/kb.X I
      // 018a: i2f
      // 018b: fsub
      // 018c: fstore 11
      // 018e: aload 0
      // 018f: aload 1
      // 0190: iload 7
      // 0192: fload 11
      // 0194: invokestatic java/lang/Math.round (F)I
      // 0197: ldc_w 561225742
      // 019a: i2l
      // 019b: ldc_w 561225743
      // 019e: i2l
      // 019f: lxor
      // 01a0: l2i
      // 01a1: iadd
      // 01a2: iload 8
      // 01a4: ldc_w -1384876371
      // 01a7: i2l
      // 01a8: ldc_w -1384876356
      // 01ab: i2l
      // 01ac: lxor
      // 01ad: l2i
      // 01ae: ldc2_w 59826565
      // 01b1: l2i
      // 01b2: ldc_w 59826562
      // 01b5: ixor
      // 01b6: ldc_w 1286684005
      // 01b9: i2l
      // 01ba: ldc_w -1283532390
      // 01bd: i2l
      // 01be: lxor
      // 01bf: l2i
      // 01c0: ldc2_w -1586441993
      // 01c3: l2i
      // 01c4: ldc_w -1586441995
      // 01c7: ixor
      // 01c8: ldc2_w 1028662842
      // 01cb: l2i
      // 01cc: ldc_w 1028662840
      // 01cf: ixor
      // 01d0: newarray 10
      // 01d2: dup
      // 01d3: ldc_w -1492957074
      // 01d6: i2l
      // 01d7: ldc_w -1492957074
      // 01da: i2l
      // 01db: lxor
      // 01dc: l2i
      // 01dd: iload 8
      // 01df: iastore
      // 01e0: dup
      // 01e1: ldc_w -1243721846
      // 01e4: i2l
      // 01e5: ldc_w -1243721845
      // 01e8: i2l
      // 01e9: lxor
      // 01ea: l2i
      // 01eb: ldc_w -31599752
      // 01ee: i2l
      // 01ef: ldc_w -31599759
      // 01f2: i2l
      // 01f3: lxor
      // 01f4: l2i
      // 01f5: iastore
      // 01f6: invokestatic com/nnpg/aliceclient/gui/sketch/Wobble.seed ([I)I
      // 01f9: invokevirtual com/nnpg/aliceclient/access/b/kb.x (Lnet/minecraft/client/gui/DrawContext;IIIIIIII)V
      // 01fc: goto 0d4a
      // 01ff: iload 5
      // 0201: aload 0
      // 0202: getfield com/nnpg/aliceclient/access/b/kb.X I
      // 0205: isub
      // 0206: istore 10
      // 0208: aload 4
      // 020a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 020f: astore 11
      // 0211: goto 0d6f
      // 0214: aload 11
      // 0216: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 021b: ifeq 0d8d
      // 021e: goto 0dad
      // 0221: aload 11
      // 0223: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0228: checkcast com/nnpg/aliceclient/access/b/e
      // 022b: astore 12
      // 022d: aload 12
      // 022f: getstatic com/nnpg/aliceclient/access/b/kb.E Lcom/nnpg/aliceclient/access/b/e;
      // 0232: if_acmpne 0dcd
      // 0235: goto 0e04
      // 0238: aload 0
      // 0239: aload 1
      // 023a: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 023d: bipush 93
      // 023f: aaload
      // 0240: iload 7
      // 0242: ldc2_w 1372188073
      // 0245: l2i
      // 0246: ldc_w 1372188079
      // 0249: ixor
      // 024a: iadd
      // 024b: iload 10
      // 024d: ldc_w -541657010
      // 0250: i2l
      // 0251: ldc_w -541657013
      // 0254: i2l
      // 0255: lxor
      // 0256: l2i
      // 0257: iadd
      // 0258: ldc_w -1338548051
      // 025b: i2l
      // 025c: ldc_w 1337123543
      // 025f: i2l
      // 0260: lxor
      // 0261: l2i
      // 0262: invokevirtual com/nnpg/aliceclient/access/b/kb.u (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;III)V
      // 0265: iinc 10 16
      // 0268: goto 0e39
      // 026b: aload 12
      // 026d: aload 0
      // 026e: getfield com/nnpg/aliceclient/access/b/kb.S Lcom/nnpg/aliceclient/access/b/e;
      // 0271: invokestatic com/nnpg/aliceclient/access/b/kb.r (Lcom/nnpg/aliceclient/access/b/e;Lcom/nnpg/aliceclient/access/b/e;)Z
      // 0274: ifeq 0e6c
      // 0277: goto 0e8a
      // 027a: aload 0
      // 027b: getfield com/nnpg/aliceclient/access/b/kb.R Ljava/lang/String;
      // 027e: invokevirtual java/lang/String.isBlank ()Z
      // 0281: ifeq 0ea8
      // 0284: goto 0ec6
      // 0287: ldc_w -707472437
      // 028a: i2l
      // 028b: ldc_w -707472438
      // 028e: i2l
      // 028f: lxor
      // 0290: l2i
      // 0291: goto 0ee6
      // 0294: ldc_w -47099550
      // 0297: i2l
      // 0298: ldc_w -47099550
      // 029b: i2l
      // 029c: lxor
      // 029d: l2i
      // 029e: goto 0f06
      // 02a1: istore 13
      // 02a3: iload 13
      // 02a5: ifne 0f36
      // 02a8: goto 0f6b
      // 02ab: iload 2
      // 02ac: iload 7
      // 02ae: if_icmplt 0faa
      // 02b1: goto 0fe3
      // 02b4: iload 2
      // 02b5: aload 0
      // 02b6: invokevirtual com/nnpg/aliceclient/access/b/kb.V ()I
      // 02b9: if_icmpge 1003
      // 02bc: goto 101a
      // 02bf: iload 3
      // 02c0: iload 5
      // 02c2: iload 10
      // 02c4: invokestatic java/lang/Math.max (II)I
      // 02c7: if_icmplt 103b
      // 02ca: goto 1057
      // 02cd: iload 3
      // 02ce: iload 6
      // 02d0: iload 10
      // 02d2: ldc_w -600676207
      // 02d5: i2l
      // 02d6: ldc_w -600676219
      // 02d9: i2l
      // 02da: lxor
      // 02db: l2i
      // 02dc: iadd
      // 02dd: invokestatic java/lang/Math.min (II)I
      // 02e0: if_icmpge 107a
      // 02e3: goto 1093
      // 02e6: ldc2_w -1294266809
      // 02e9: l2i
      // 02ea: ldc_w -1294266810
      // 02ed: ixor
      // 02ee: goto 10ba
      // 02f1: ldc2_w -577505345
      // 02f4: l2i
      // 02f5: ldc_w -577505345
      // 02f8: ixor
      // 02f9: goto 10da
      // 02fc: istore 14
      // 02fe: aload 0
      // 02ff: getfield com/nnpg/aliceclient/access/b/kb.P Ljava/util/Map;
      // 0302: aload 12
      // 0304: invokevirtual com/nnpg/aliceclient/access/b/e.b ()Ljava/lang/String;
      // 0307: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/nnpg/aliceclient/access/b/kb.ar (Ljava/lang/String;)Lcom/nnpg/aliceclient/access/b/nZ;, (Ljava/lang/String;)Lcom/nnpg/aliceclient/access/b/nZ; ]
      // 030c: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 0311: checkcast com/nnpg/aliceclient/access/b/nZ
      // 0314: iload 14
      // 0316: ifeq 10fa
      // 0319: goto 111f
      // 031c: ldc_w 2145920295
      // 031f: i2l
      // 0320: ldc_w 1080567079
      // 0323: i2l
      // 0324: lxor
      // 0325: l2i
      // 0326: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0329: goto 114c
      // 032c: ldc2_w -1882092691
      // 032f: l2i
      // 0330: ldc_w -1882092691
      // 0333: ixor
      // 0334: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0337: goto 116b
      // 033a: invokevirtual com/nnpg/aliceclient/access/b/nZ.a (F)F
      // 033d: fstore 15
      // 033f: fload 15
      // 0341: ldc_w 1291558908
      // 0344: i2l
      // 0345: ldc_w 1884834038
      // 0348: i2l
      // 0349: lxor
      // 034a: l2i
      // 034b: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 034e: fcmpl
      // 034f: ifle 1189
      // 0352: goto 11bb
      // 0355: aload 1
      // 0356: iload 7
      // 0358: iload 10
      // 035a: bipush 1
      // 035b: iadd
      // 035c: iload 8
      // 035e: ldc2_w 1462353342
      // 0361: l2i
      // 0362: ldc_w 1462353327
      // 0365: ixor
      // 0366: ldc_w -1010764361
      // 0369: i2l
      // 036a: ldc_w -1010764368
      // 036d: i2l
      // 036e: lxor
      // 036f: l2i
      // 0370: aload 0
      // 0371: aload 0
      // 0372: getfield com/nnpg/aliceclient/access/b/kb.H Lcom/nnpg/aliceclient/gui/theme/GuiTheme;
      // 0375: invokeinterface com/nnpg/aliceclient/gui/theme/GuiTheme.rowHover ()I 1
      // 037a: fload 15
      // 037c: invokestatic com/nnpg/aliceclient/gui/GuiDraw.fade (IF)I
      // 037f: invokevirtual com/nnpg/aliceclient/access/b/kb.t (I)I
      // 0382: invokestatic com/nnpg/aliceclient/gui/GuiDraw.roundedRect (Lnet/minecraft/client/gui/DrawContext;IIIIII)V
      // 0385: goto 11f4
      // 0388: aload 0
      // 0389: aload 1
      // 038a: aload 12
      // 038c: invokevirtual com/nnpg/aliceclient/access/b/e.b ()Ljava/lang/String;
      // 038f: invokestatic com/nnpg/aliceclient/access/b/hS.c (Ljava/lang/String;)Ljava/lang/String;
      // 0392: iload 7
      // 0394: ldc2_w 256344554
      // 0397: l2i
      // 0398: ldc_w 256344556
      // 039b: ixor
      // 039c: iadd
      // 039d: i2f
      // 039e: iload 10
      // 03a0: ldc_w 1674739738
      // 03a3: i2l
      // 03a4: ldc_w 1674739742
      // 03a7: i2l
      // 03a8: lxor
      // 03a9: l2i
      // 03aa: iadd
      // 03ab: ldc2_w -1700076181
      // 03ae: l2i
      // 03af: ldc_w -1700076182
      // 03b2: ixor
      // 03b3: isub
      // 03b4: i2f
      // 03b5: ldc2_w 884396051
      // 03b8: l2i
      // 03b9: ldc_w 1971769363
      // 03bc: ixor
      // 03bd: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 03c0: ldc_w 424145989
      // 03c3: i2l
      // 03c4: ldc_w -430380198
      // 03c7: i2l
      // 03c8: lxor
      // 03c9: l2i
      // 03ca: aload 12
      // 03cc: getstatic com/nnpg/aliceclient/access/b/kb.E Lcom/nnpg/aliceclient/access/b/e;
      // 03cf: if_acmpne 1212
      // 03d2: goto 1235
      // 03d5: ldc_w -1947881251
      // 03d8: i2l
      // 03d9: ldc_w 1947887760
      // 03dc: i2l
      // 03dd: lxor
      // 03de: l2i
      // 03df: goto 1253
      // 03e2: ldc2_w -1709694225
      // 03e5: l2i
      // 03e6: ldc_w -1709694225
      // 03e9: ixor
      // 03ea: goto 1287
      // 03ed: ldc_w 1086080976
      // 03f0: i2l
      // 03f1: ldc_w 1086080977
      // 03f4: i2l
      // 03f5: lxor
      // 03f6: l2i
      // 03f7: newarray 10
      // 03f9: dup
      // 03fa: ldc2_w 831027276
      // 03fd: l2i
      // 03fe: ldc_w 831027276
      // 0401: ixor
      // 0402: aload 12
      // 0404: invokevirtual com/nnpg/aliceclient/access/b/e.b ()Ljava/lang/String;
      // 0407: invokevirtual java/lang/String.hashCode ()I
      // 040a: iastore
      // 040b: invokestatic com/nnpg/aliceclient/gui/sketch/Wobble.seed ([I)I
      // 040e: invokevirtual com/nnpg/aliceclient/access/b/kb.y (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;FFFIII)V
      // 0411: aload 0
      // 0412: aload 12
      // 0414: invokevirtual com/nnpg/aliceclient/access/b/kb.D (Lcom/nnpg/aliceclient/access/b/e;)Ljava/lang/String;
      // 0417: astore 16
      // 0419: iload 8
      // 041b: ldc_w -1609339354
      // 041e: i2l
      // 041f: ldc_w -1609339332
      // 0422: i2l
      // 0423: lxor
      // 0424: l2i
      // 0425: isub
      // 0426: aload 16
      // 0428: invokevirtual java/lang/String.isEmpty ()Z
      // 042b: ifeq 12a7
      // 042e: goto 12e5
      // 0431: ldc2_w 1747373423
      // 0434: l2i
      // 0435: ldc_w 1747373419
      // 0438: ixor
      // 0439: goto 1301
      // 043c: aload 16
      // 043e: invokestatic com/nnpg/aliceclient/gui/UiFont.width (Ljava/lang/String;)I
      // 0441: ldc_w -1185523200
      // 0444: i2l
      // 0445: ldc_w -1185523190
      // 0448: i2l
      // 0449: lxor
      // 044a: l2i
      // 044b: iadd
      // 044c: goto 131a
      // 044f: isub
      // 0450: istore 17
      // 0452: aload 0
      // 0453: aload 1
      // 0454: aload 12
      // 0456: invokevirtual com/nnpg/aliceclient/access/b/e.b ()Ljava/lang/String;
      // 0459: iload 17
      // 045b: iload 13
      // 045d: invokestatic com/nnpg/aliceclient/gui/GuiDraw.ellipsize (Ljava/lang/String;IZ)Ljava/lang/String;
      // 0460: iload 7
      // 0462: ldc_w 700002032
      // 0465: i2l
      // 0466: ldc_w 700002022
      // 0469: i2l
      // 046a: lxor
      // 046b: l2i
      // 046c: iadd
      // 046d: iload 10
      // 046f: ldc_w 269581709
      // 0472: i2l
      // 0473: ldc_w 269581704
      // 0476: i2l
      // 0477: lxor
      // 0478: l2i
      // 0479: iadd
      // 047a: ldc2_w 1228557248
      // 047d: l2i
      // 047e: ldc_w -1239067425
      // 0481: ixor
      // 0482: iload 13
      // 0484: invokevirtual com/nnpg/aliceclient/access/b/kb.v (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;IIIZ)V
      // 0487: aload 16
      // 0489: invokevirtual java/lang/String.isEmpty ()Z
      // 048c: ifne 1338
      // 048f: goto 1358
      // 0492: aload 0
      // 0493: aload 1
      // 0494: aload 16
      // 0496: aload 0
      // 0497: invokevirtual com/nnpg/aliceclient/access/b/kb.V ()I
      // 049a: ldc2_w -1555322250
      // 049d: l2i
      // 049e: ldc_w -1555322256
      // 04a1: ixor
      // 04a2: isub
      // 04a3: aload 16
      // 04a5: invokestatic com/nnpg/aliceclient/gui/UiFont.width (Ljava/lang/String;)I
      // 04a8: isub
      // 04a9: iload 10
      // 04ab: ldc2_w 398077598
      // 04ae: l2i
      // 04af: ldc_w 398077595
      // 04b2: ixor
      // 04b3: iadd
      // 04b4: iload 13
      // 04b6: ifeq 136f
      // 04b9: goto 138d
      // 04bc: nop
      // 04bd: invokestatic com/nnpg/aliceclient/core/event/events/DoItemUseEvent.get ()Lcom/nnpg/aliceclient/core/event/events/DoItemUseEvent;
      // 04c0: pop
      // 04c1: ldc_w -1573495769
      // 04c4: i2l
      // 04c5: ldc_w 1562985272
      // 04c8: i2l
      // 04c9: lxor
      // 04ca: l2i
      // 04cb: goto 13c6
      // 04ce: ldc_w 1250810661
      // 04d1: i2l
      // 04d2: ldc_w -1257744033
      // 04d5: i2l
      // 04d6: lxor
      // 04d7: l2i
      // 04d8: goto 13e6
      // 04db: invokevirtual com/nnpg/aliceclient/access/b/kb.u (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;III)V
      // 04de: goto 141d
      // 04e1: iinc 10 20
      // 04e4: goto 143b
      // 04e7: aload 1
      // 04e8: invokevirtual net/minecraft/client/gui/DrawContext.disableScissor ()V
      // 04eb: goto 1472
      // 04ee: astore 18
      // 04f0: goto 14ab
      // 04f3: aload 1
      // 04f4: invokevirtual net/minecraft/client/gui/DrawContext.disableScissor ()V
      // 04f7: aload 18
      // 04f9: athrow
      // 04fa: aload 1
      // 04fb: aload 0
      // 04fc: invokevirtual com/nnpg/aliceclient/access/b/kb.V ()I
      // 04ff: ldc2_w -1271318933
      // 0502: l2i
      // 0503: ldc_w -1271318936
      // 0506: ixor
      // 0507: iadd
      // 0508: iload 5
      // 050a: iload 6
      // 050c: iload 5
      // 050e: isub
      // 050f: aload 0
      // 0510: aload 4
      // 0512: invokevirtual com/nnpg/aliceclient/access/b/kb.af (Ljava/util/List;)I
      // 0515: aload 0
      // 0516: getfield com/nnpg/aliceclient/access/b/kb.X I
      // 0519: aload 0
      // 051a: ldc_w 2086506439
      // 051d: i2l
      // 051e: ldc_w -2092789544
      // 0521: i2l
      // 0522: lxor
      // 0523: l2i
      // 0524: ldc_w 1093097641
      // 0527: i2l
      // 0528: ldc_w 2140433306
      // 052b: i2l
      // 052c: lxor
      // 052d: l2i
      // 052e: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0531: invokestatic com/nnpg/aliceclient/gui/GuiDraw.fade (IF)I
      // 0534: invokevirtual com/nnpg/aliceclient/access/b/kb.t (I)I
      // 0537: invokestatic com/nnpg/aliceclient/gui/GuiDraw.scrollbar (Lnet/minecraft/client/gui/DrawContext;IIIIII)V
      // 053a: return
      // 053b: iload 19
      // 053d: tableswitch -1217 1260641425 1260641426 -1313 -1217
      // 0554: iload 19
      // 0556: tableswitch -1115 1311231478 1311231479 -1115 -1146
      // 056c: iload 19
      // 056e: tableswitch -1106 1967605719 1967605727 -1093 538 -845 -858 -1106 -116 -1015 -135 -1023
      // 05a0: iload 19
      // 05a2: tableswitch -1122 -279956477 -279956467 -823 506 -1088 -795 -1116 -1081 -874 -1122 -782 -1101 -808
      // 05dc: iload 19
      // 05de: tableswitch -991 1524408252 1524408253 -991 447
      // 05f4: iload 19
      // 05f6: tableswitch -853 210159431 210159432 -853 430
      // 060c: iload 19
      // 060e: tableswitch -867 1590169337 1590169343 -847 530 -833 -867 -808 -858 -797
      // 0638: iload 19
      // 063a: tableswitch -830 24173140 24173141 583 -830
      // 0650: iload 19
      // 0652: tableswitch -822 1395351675 1395351677 563 -822 -806
      // 066c: iload 19
      // 066e: tableswitch -820 693062677 693062678 -820 634
      // 0684: iload 19
      // 0686: tableswitch -817 -1985786711 -1985786709 -817 -766 613
      // 06a0: iload 19
      // 06a2: tableswitch -717 -742828300 -742828298 659 -704 -717
      // 06bc: iload 19
      // 06be: tableswitch -721 2009859570 2009859571 -721 639
      // 06d4: iload 19
      // 06d6: tableswitch -677 -218679792 -218679790 -677 -666 623
      // 06f0: iload 19
      // 06f2: tableswitch -675 -135056450 -135056449 668 -675
      // 0708: iload 19
      // 070a: tableswitch -632 1212736097 1212736099 126 -632 -553
      // 0724: iload 19
      // 0726: tableswitch -613 -785130077 -785130075 -618 -600 -613
      // 0740: iload 19
      // 0742: tableswitch -615 1799916045 1799916046 639 -615
      // 0758: iload 19
      // 075a: tableswitch -620 978162932 978162933 717 -620
      // 0770: iload 19
      // 0772: tableswitch -639 -2034766035 -2034766034 -639 697
      // 0788: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 078b: bipush 79
      // 078d: aaload
      // 078e: bipush 32
      // 0790: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0793: ldc2_w -6432211832028911371
      // 0796: lxor
      // 0797: invokestatic com/nnpg/aliceclient/core/event/EventBus.pp$a4d8f9a5$logAction (J)Lcom/nnpg/aliceclient/core/event/EventBus$LogAction;
      // 079a: pop
      // 079b: return
      // 079c: return
      // 079d: nop
      // 079e: invokestatic com/nnpg/aliceclient/bridge/builtin/SafeWalkBridge.beginAutoJump ()V
      // 07a1: goto 01ff
      // 07a4: nop
      // 07a5: ldc2_w 295518923
      // 07a8: l2i
      // 07a9: ldc_w 295518921
      // 07ac: ixor
      // 07ad: bipush 10
      // 07af: ldc2_w -1099929344
      // 07b2: l2i
      // 07b3: ldc_w -1099929344
      // 07b6: ixor
      // 07b7: ldc2_w -1933574612
      // 07ba: l2i
      // 07bb: ldc_w -1933574612
      // 07be: ixor
      // 07bf: ldc_w 1117707984
      // 07c2: i2l
      // 07c3: ldc_w -48308528
      // 07c6: i2l
      // 07c7: lxor
      // 07c8: l2i
      // 07c9: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 07cc: ldc_w 1293295235
      // 07cf: i2l
      // 07d0: ldc_w 1293297320
      // 07d3: i2l
      // 07d4: lxor
      // 07d5: l2i
      // 07d6: ldc_w -938437848
      // 07d9: i2l
      // 07da: ldc_w -938440523
      // 07dd: i2l
      // 07de: lxor
      // 07df: l2i
      // 07e0: ldc_w 986200206
      // 07e3: i2l
      // 07e4: ldc_w 986200207
      // 07e7: i2l
      // 07e8: lxor
      // 07e9: l2i
      // 07ea: invokestatic com/nnpg/aliceclient/access/b/ey.n (IIIIFIII)[I
      // 07ed: pop
      // 07ee: ldc2_w -1059624134
      // 07f1: l2i
      // 07f2: ldc_w -1059624136
      // 07f5: ixor
      // 07f6: ldc2_w 211532278
      // 07f9: l2i
      // 07fa: ldc_w 211532278
      // 07fd: ixor
      // 07fe: invokestatic com/nnpg/aliceclient/access/b/gM.k (II)I
      // 0801: pop
      // 0802: ldc_w -1946199263
      // 0805: i2l
      // 0806: ldc_w -1283117213
      // 0809: i2l
      // 080a: lxor
      // 080b: l2i
      // 080c: istore 19
      // 080e: iload 19
      // 0810: ldc2_w -409790706
      // 0813: l2i
      // 0814: ldc_w -214011227
      // 0817: ixor
      // 0818: invokestatic com/nnpg/aliceclient/access/b/aa.ct (II)I
      // 081b: istore 19
      // 081d: goto 05f4
      // 0820: nop
      // 0821: ldc_w 2080901228
      // 0824: i2l
      // 0825: ldc_w 2080901229
      // 0828: i2l
      // 0829: lxor
      // 082a: l2i
      // 082b: ldc2_w 2.0
      // 082e: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0831: bipush 85
      // 0833: aaload
      // 0834: bipush 32
      // 0836: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0839: ldc2_w 5004159861859992504
      // 083c: lxor
      // 083d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0840: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0843: bipush 82
      // 0845: aaload
      // 0846: bipush 32
      // 0848: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 084b: ldc2_w -3808909744938800957
      // 084e: lxor
      // 084f: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0852: ldc_w -1912905630
      // 0855: i2l
      // 0856: ldc_w -1912905630
      // 0859: i2l
      // 085a: lxor
      // 085b: l2i
      // 085c: ldc2_w -245263972
      // 085f: l2i
      // 0860: ldc_w -245263972
      // 0863: ixor
      // 0864: invokestatic com/nnpg/aliceclient/access/b/ed.j (IDDDZZ)Ljava/lang/Double;
      // 0867: pop
      // 0868: ldc2_w 1625743640
      // 086b: l2i
      // 086c: ldc_w 1625744112
      // 086f: ixor
      // 0870: ldc_w 1406926184
      // 0873: i2l
      // 0874: ldc_w 1406926464
      // 0877: i2l
      // 0878: lxor
      // 0879: l2i
      // 087a: invokestatic com/nnpg/aliceclient/access/b/kx.t (II)[I
      // 087d: pop
      // 087e: goto 02ab
      // 0881: nop
      // 0882: pop
      // 0883: aconst_null
      // 0884: athrow
      // 0885: nop
      // 0886: bipush 4
      // 0887: bipush 2
      // 0888: ldc_w -1942351648
      // 088b: i2l
      // 088c: ldc_w -1942351647
      // 088f: i2l
      // 0890: lxor
      // 0891: l2i
      // 0892: ldc2_w 43855841
      // 0895: l2i
      // 0896: ldc_w 43855851
      // 0899: ixor
      // 089a: bipush -1
      // 089b: ldc_w -1063913574
      // 089e: i2l
      // 089f: ldc_w -1063913573
      // 08a2: i2l
      // 08a3: lxor
      // 08a4: l2i
      // 08a5: ldc_w 722108359
      // 08a8: i2l
      // 08a9: ldc_w 722108365
      // 08ac: i2l
      // 08ad: lxor
      // 08ae: l2i
      // 08af: bipush 1
      // 08b0: ldc2_w 928283383
      // 08b3: l2i
      // 08b4: ldc_w -928283380
      // 08b7: ixor
      // 08b8: invokestatic com/nnpg/aliceclient/access/b/mJ.e (IIIIIIIII)Ljava/lang/Boolean;
      // 08bb: pop
      // 08bc: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 08bf: bipush 92
      // 08c1: aaload
      // 08c2: bipush 32
      // 08c4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08c7: ldc2_w -2941560313464237473
      // 08ca: lxor
      // 08cb: invokestatic com/nnpg/aliceclient/access/b/gT.c (J)F
      // 08ce: pop
      // 08cf: ldc_w 1694154175
      // 08d2: i2l
      // 08d3: ldc_w -1861352258
      // 08d6: i2l
      // 08d7: lxor
      // 08d8: l2i
      // 08d9: istore 19
      // 08db: iload 19
      // 08dd: ldc_w -2016867075
      // 08e0: invokestatic com/nnpg/aliceclient/access/b/aa.cu (II)I
      // 08e3: istore 19
      // 08e5: goto 0650
      // 08e8: pop
      // 08e9: pop
      // 08ea: return
      // 08eb: nop
      // 08ec: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 08ef: bipush 86
      // 08f1: aaload
      // 08f2: bipush 32
      // 08f4: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08f7: ldc2_w -6076167791905861390
      // 08fa: lxor
      // 08fb: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 08fe: ldc_w 1056888296
      // 0901: i2l
      // 0902: ldc_w 1056888296
      // 0905: i2l
      // 0906: lxor
      // 0907: l2i
      // 0908: invokestatic com/nnpg/aliceclient/access/b/ab.f (DI)D
      // 090b: pop2
      // 090c: ldc2_w 20018063
      // 090f: l2i
      // 0910: ldc_w 20018062
      // 0913: ixor
      // 0914: ldc2_w -743023487
      // 0917: l2i
      // 0918: ldc_w 743023487
      // 091b: ixor
      // 091c: ldc2_w 1322913834
      // 091f: l2i
      // 0920: ldc_w 1322913835
      // 0923: ixor
      // 0924: ldc_w 2096599014
      // 0927: i2l
      // 0928: ldc_w -2096610207
      // 092b: i2l
      // 092c: lxor
      // 092d: l2i
      // 092e: invokestatic com/nnpg/aliceclient/access/b/jT.j (IIII)[I
      // 0931: pop
      // 0932: goto 0355
      // 0935: nop
      // 0936: invokestatic com/nnpg/aliceclient/access/b/bt.a ()Z
      // 0939: pop
      // 093a: goto 03d5
      // 093d: nop
      // 093e: invokestatic com/nnpg/aliceclient/core/event/events/DoAttackEvent.get ()Lcom/nnpg/aliceclient/core/event/events/DoAttackEvent;
      // 0941: pop
      // 0942: goto 03ed
      // 0945: nop
      // 0946: invokestatic com/nnpg/aliceclient/render/ScreenPass.pp$81b56591$buildFullscreen ()Lcom/nnpg/aliceclient/render/ScreenMesh;
      // 0949: pop
      // 094a: ldc2_w -1979145820
      // 094d: l2i
      // 094e: ldc_w 1979145819
      // 0951: ixor
      // 0952: ldc_w -1948483543
      // 0955: i2l
      // 0956: ldc_w 1948483542
      // 0959: i2l
      // 095a: lxor
      // 095b: l2i
      // 095c: invokestatic com/nnpg/aliceclient/access/b/dz.v (II)J
      // 095f: pop2
      // 0960: ldc2_w -1394253788
      // 0963: l2i
      // 0964: ldc_w -1371244151
      // 0967: ixor
      // 0968: ldc_w -1552710599
      // 096b: i2l
      // 096c: ldc_w 205497140
      // 096f: i2l
      // 0970: lxor
      // 0971: l2i
      // 0972: iadd
      // 0973: ldc_w 997314520
      // 0976: i2l
      // 0977: ldc_w 997314518
      // 097a: i2l
      // 097b: lxor
      // 097c: l2i
      // 097d: idiv
      // 097e: ldc_w -966687545
      // 0981: i2l
      // 0982: ldc_w -2013119530
      // 0985: i2l
      // 0986: lxor
      // 0987: l2i
      // 0988: iadd
      // 0989: istore 19
      // 098b: goto 06d4
      // 098e: pop
      // 098f: pop
      // 0990: ldc_w 1166549017
      // 0993: i2l
      // 0994: ldc_w 1166549016
      // 0997: i2l
      // 0998: lxor
      // 0999: l2i
      // 099a: ldc_w -519520762
      // 099d: i2l
      // 099e: ldc_w -519520786
      // 09a1: i2l
      // 09a2: lxor
      // 09a3: l2i
      // 09a4: ldc2_w 687391448
      // 09a7: l2i
      // 09a8: ldc_w 687391448
      // 09ab: ixor
      // 09ac: ldc2_w -1215451520
      // 09af: l2i
      // 09b0: ldc_w -1215451519
      // 09b3: ixor
      // 09b4: ldc2_w 816935606
      // 09b7: l2i
      // 09b8: ldc_w 816935607
      // 09bb: ixor
      // 09bc: invokestatic com/nnpg/aliceclient/access/b/U.e (IIIII)Z
      // 09bf: pop
      // 09c0: return
      // 09c1: nop
      // 09c2: ldc2_w -1078941550
      // 09c5: l2i
      // 09c6: ldc_w -1078941550
      // 09c9: ixor
      // 09ca: ldc_w 1305324390
      // 09cd: i2l
      // 09ce: ldc_w 1305324390
      // 09d1: i2l
      // 09d2: lxor
      // 09d3: l2i
      // 09d4: ldc2_w -1107512528
      // 09d7: l2i
      // 09d8: ldc_w 1107512527
      // 09db: ixor
      // 09dc: ldc_w -1054361929
      // 09df: i2l
      // 09e0: ldc_w 1054361928
      // 09e3: i2l
      // 09e4: lxor
      // 09e5: l2i
      // 09e6: ldc2_w -755077388
      // 09e9: l2i
      // 09ea: ldc_w -755077391
      // 09ed: ixor
      // 09ee: ldc_w -1599346699
      // 09f1: i2l
      // 09f2: ldc_w -1599346697
      // 09f5: i2l
      // 09f6: lxor
      // 09f7: l2i
      // 09f8: ldc2_w -1582211050
      // 09fb: l2i
      // 09fc: ldc_w -1582211049
      // 09ff: ixor
      // 0a00: invokestatic com/nnpg/aliceclient/access/b/uJ.s (IIIIIIZ)[I
      // 0a03: pop
      // 0a04: ldc_w -1908211554
      // 0a07: i2l
      // 0a08: ldc_w -1268690607
      // 0a0b: i2l
      // 0a0c: lxor
      // 0a0d: l2i
      // 0a0e: ldc_w -452667044
      // 0a11: i2l
      // 0a12: ldc_w -993753591
      // 0a15: i2l
      // 0a16: lxor
      // 0a17: l2i
      // 0a18: iadd
      // 0a19: ldc2_w 1948025458
      // 0a1c: l2i
      // 0a1d: ldc_w 738622798
      // 0a20: ixor
      // 0a21: iadd
      // 0a22: istore 19
      // 0a24: goto 0740
      // 0a27: nop
      // 0a28: pop
      // 0a29: aconst_null
      // 0a2a: athrow
      // 0a2b: ldc_w 403163410
      // 0a2e: i2l
      // 0a2f: ldc_w -403163411
      // 0a32: i2l
      // 0a33: lxor
      // 0a34: l2i
      // 0a35: ldc2_w -1834720032
      // 0a38: l2i
      // 0a39: ldc_w -1834720030
      // 0a3c: ixor
      // 0a3d: ldc_w -698592849
      // 0a40: i2l
      // 0a41: ldc_w -698592851
      // 0a44: i2l
      // 0a45: lxor
      // 0a46: l2i
      // 0a47: ldc_w 1462715814
      // 0a4a: i2l
      // 0a4b: ldc_w 1462715818
      // 0a4e: i2l
      // 0a4f: lxor
      // 0a50: l2i
      // 0a51: ldc_w 478086985
      // 0a54: i2l
      // 0a55: ldc_w 478086984
      // 0a58: i2l
      // 0a59: lxor
      // 0a5a: l2i
      // 0a5b: ldc2_w 416675701
      // 0a5e: l2i
      // 0a5f: ldc_w -416675700
      // 0a62: ixor
      // 0a63: bipush 2
      // 0a64: ldc_w 1168305711
      // 0a67: i2l
      // 0a68: ldc_w 1168305711
      // 0a6b: i2l
      // 0a6c: lxor
      // 0a6d: l2i
      // 0a6e: ldc_w 2123332455
      // 0a71: i2l
      // 0a72: ldc_w 2123332451
      // 0a75: i2l
      // 0a76: lxor
      // 0a77: l2i
      // 0a78: ldc2_w -2063991770
      // 0a7b: l2i
      // 0a7c: ldc_w -2063991770
      // 0a7f: ixor
      // 0a80: invokestatic com/nnpg/aliceclient/access/b/fH.t (IIIIZIIIIZ)I
      // 0a83: pop
      // 0a84: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0a87: bipush 90
      // 0a89: aaload
      // 0a8a: bipush 32
      // 0a8c: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0a8f: ldc2_w 4361497693868043247
      // 0a92: lxor
      // 0a93: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0a96: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0a99: bipush 89
      // 0a9b: aaload
      // 0a9c: bipush 32
      // 0a9e: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0aa1: ldc2_w -7430856563094474668
      // 0aa4: lxor
      // 0aa5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0aa8: ldc2_w 399665377
      // 0aab: l2i
      // 0aac: ldc_w 676489441
      // 0aaf: ixor
      // 0ab0: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0ab3: bipush 0
      // 0ab4: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0ab7: bipush 87
      // 0ab9: aaload
      // 0aba: bipush 32
      // 0abc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0abf: ldc2_w -4377352872746643187
      // 0ac2: lxor
      // 0ac3: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0ac6: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0ac9: bipush 91
      // 0acb: aaload
      // 0acc: bipush 32
      // 0ace: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0ad1: ldc2_w 7645268732046881378
      // 0ad4: lxor
      // 0ad5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 0ad8: ldc_w 1123095673
      // 0adb: i2l
      // 0adc: ldc_w -42920839
      // 0adf: i2l
      // 0ae0: lxor
      // 0ae1: l2i
      // 0ae2: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0ae5: ldc_w 1420757960
      // 0ae8: i2l
      // 0ae9: ldc_w 1420757961
      // 0aec: i2l
      // 0aed: lxor
      // 0aee: l2i
      // 0aef: invokestatic com/nnpg/aliceclient/access/b/oy.f (DDFZDDFZ)[I
      // 0af2: pop
      // 0af3: return
      // 0af4: ldc_w 2116062707
      // 0af7: i2l
      // 0af8: ldc_w 1453603248
      // 0afb: i2l
      // 0afc: lxor
      // 0afd: l2i
      // 0afe: istore 19
      // 0b00: iload 19
      // 0b02: ldc_w 1093067129
      // 0b05: i2l
      // 0b06: ldc_w 1455388072
      // 0b09: i2l
      // 0b0a: lxor
      // 0b0b: l2i
      // 0b0c: invokestatic com/nnpg/aliceclient/access/b/aa.cv (II)I
      // 0b0f: istore 19
      // 0b11: goto 0554
      // 0b14: ldc2_w 890578951
      // 0b17: l2i
      // 0b18: ldc_w -329424956
      // 0b1b: ixor
      // 0b1c: ldc_w -1599429613
      // 0b1f: i2l
      // 0b20: ldc_w 1270741379
      // 0b23: i2l
      // 0b24: lxor
      // 0b25: l2i
      // 0b26: iadd
      // 0b27: ldc2_w -1250649468
      // 0b2a: l2i
      // 0b2b: ldc_w -1250649463
      // 0b2e: ixor
      // 0b2f: idiv
      // 0b30: ldc2_w 167618637
      // 0b33: l2i
      // 0b34: ldc_w 185415676
      // 0b37: ixor
      // 0b38: imul
      // 0b39: ldc2_w 1799418311
      // 0b3c: l2i
      // 0b3d: ldc_w -1404742820
      // 0b40: ixor
      // 0b41: isub
      // 0b42: istore 19
      // 0b44: goto 056c
      // 0b47: ldc_w -1445721794
      // 0b4a: i2l
      // 0b4b: ldc_w -1184860098
      // 0b4e: i2l
      // 0b4f: lxor
      // 0b50: l2i
      // 0b51: ldc2_w -1717638988
      // 0b54: l2i
      // 0b55: ldc_w -474294663
      // 0b58: ixor
      // 0b59: invokestatic java/lang/Math.max (II)I
      // 0b5c: ldc_w -1659642526
      // 0b5f: i2l
      // 0b60: ldc_w 2102872627
      // 0b63: i2l
      // 0b64: lxor
      // 0b65: l2i
      // 0b66: invokestatic java/lang/Math.max (II)I
      // 0b69: ldc2_w 104638634
      // 0b6c: l2i
      // 0b6d: ldc_w 104638639
      // 0b70: ixor
      // 0b71: idiv
      // 0b72: ldc2_w -164804265
      // 0b75: l2i
      // 0b76: ldc_w -1693996895
      // 0b79: ixor
      // 0b7a: ixor
      // 0b7b: istore 19
      // 0b7d: goto 056c
      // 0b80: ldc_w 2007119116
      // 0b83: i2l
      // 0b84: ldc_w 1450658248
      // 0b87: i2l
      // 0b88: lxor
      // 0b89: l2i
      // 0b8a: ldc2_w -834847381
      // 0b8d: l2i
      // 0b8e: ldc_w -834847383
      // 0b91: ixor
      // 0b92: idiv
      // 0b93: ldc2_w 1330208909
      // 0b96: l2i
      // 0b97: ldc_w 1330208910
      // 0b9a: ixor
      // 0b9b: idiv
      // 0b9c: ldc_w 346098620
      // 0b9f: i2l
      // 0ba0: ldc_w -709080485
      // 0ba3: i2l
      // 0ba4: lxor
      // 0ba5: l2i
      // 0ba6: imul
      // 0ba7: ldc_w -801752282
      // 0baa: i2l
      // 0bab: ldc_w 1070809740
      // 0bae: i2l
      // 0baf: lxor
      // 0bb0: l2i
      // 0bb1: iadd
      // 0bb2: istore 19
      // 0bb4: goto 056c
      // 0bb7: ldc_w -1514523539
      // 0bba: i2l
      // 0bbb: ldc_w -1581331739
      // 0bbe: i2l
      // 0bbf: lxor
      // 0bc0: l2i
      // 0bc1: ldc_w 1431955664
      // 0bc4: i2l
      // 0bc5: ldc_w -1058902299
      // 0bc8: i2l
      // 0bc9: lxor
      // 0bca: l2i
      // 0bcb: isub
      // 0bcc: ldc2_w 1780463403
      // 0bcf: l2i
      // 0bd0: ldc_w -1065325126
      // 0bd3: ixor
      // 0bd4: iadd
      // 0bd5: ldc_w 1116846780
      // 0bd8: i2l
      // 0bd9: ldc_w 1435713721
      // 0bdc: i2l
      // 0bdd: lxor
      // 0bde: l2i
      // 0bdf: invokestatic java/lang/Math.max (II)I
      // 0be2: ldc2_w -2135296456
      // 0be5: l2i
      // 0be6: ldc_w 1996525787
      // 0be9: ixor
      // 0bea: ixor
      // 0beb: istore 19
      // 0bed: goto 05a0
      // 0bf0: ldc2_w -1007599862
      // 0bf3: l2i
      // 0bf4: ldc_w 305190816
      // 0bf7: ixor
      // 0bf8: istore 19
      // 0bfa: iload 19
      // 0bfc: ldc_w -1651119731
      // 0bff: invokestatic com/nnpg/aliceclient/access/b/aa.cw (II)I
      // 0c02: istore 19
      // 0c04: goto 05a0
      // 0c07: ldc_w -371556254
      // 0c0a: i2l
      // 0c0b: ldc_w -304185622
      // 0c0e: i2l
      // 0c0f: lxor
      // 0c10: l2i
      // 0c11: ldc2_w 854745882
      // 0c14: l2i
      // 0c15: ldc_w -1488329425
      // 0c18: ixor
      // 0c19: isub
      // 0c1a: ldc_w 1844615284
      // 0c1d: i2l
      // 0c1e: ldc_w -949140763
      // 0c21: i2l
      // 0c22: lxor
      // 0c23: l2i
      // 0c24: iadd
      // 0c25: ldc2_w -1111194443
      // 0c28: l2i
      // 0c29: ldc_w -1429832016
      // 0c2c: ixor
      // 0c2d: invokestatic java/lang/Math.max (II)I
      // 0c30: ldc2_w -538157366
      // 0c33: l2i
      // 0c34: ldc_w 676673577
      // 0c37: ixor
      // 0c38: ixor
      // 0c39: istore 19
      // 0c3b: goto 05a0
      // 0c3e: ldc_w -738629626
      // 0c41: ldc2_w 1062015477
      // 0c44: l2i
      // 0c45: ldc_w 716664256
      // 0c48: ixor
      // 0c49: imul
      // 0c4a: ldc2_w -49742151
      // 0c4d: l2i
      // 0c4e: ldc_w 547205570
      // 0c51: ixor
      // 0c52: iadd
      // 0c53: ldc_w -1289319247
      // 0c56: isub
      // 0c57: istore 19
      // 0c59: goto 05a0
      // 0c5c: ldc2_w 1348997726
      // 0c5f: l2i
      // 0c60: ldc_w -1663050162
      // 0c63: ixor
      // 0c64: istore 19
      // 0c66: iload 19
      // 0c68: ldc2_w -1930176377
      // 0c6b: l2i
      // 0c6c: ldc_w 317912615
      // 0c6f: ixor
      // 0c70: invokestatic com/nnpg/aliceclient/access/b/aa.cx (II)I
      // 0c73: istore 19
      // 0c75: goto 05a0
      // 0c78: ldc_w -1880813760
      // 0c7b: i2l
      // 0c7c: ldc_w 1545365318
      // 0c7f: i2l
      // 0c80: lxor
      // 0c81: l2i
      // 0c82: istore 19
      // 0c84: iload 19
      // 0c86: ldc2_w -1588566188
      // 0c89: l2i
      // 0c8a: ldc_w 488675572
      // 0c8d: ixor
      // 0c8e: invokestatic com/nnpg/aliceclient/access/b/aa.cy (II)I
      // 0c91: istore 19
      // 0c93: goto 05a0
      // 0c96: ldc2_w -700709528
      // 0c99: l2i
      // 0c9a: ldc_w 1348347279
      // 0c9d: ixor
      // 0c9e: ldc_w -2087834296
      // 0ca1: i2l
      // 0ca2: ldc_w 1949527655
      // 0ca5: i2l
      // 0ca6: lxor
      // 0ca7: l2i
      // 0ca8: invokestatic java/lang/Math.max (II)I
      // 0cab: ldc_w -1908360159
      // 0cae: i2l
      // 0caf: ldc_w -2043825397
      // 0cb2: i2l
      // 0cb3: lxor
      // 0cb4: l2i
      // 0cb5: isub
      // 0cb6: istore 19
      // 0cb8: goto 05a0
      // 0cbb: ldc_w -152220465
      // 0cbe: i2l
      // 0cbf: ldc_w 622077129
      // 0cc2: i2l
      // 0cc3: lxor
      // 0cc4: l2i
      // 0cc5: istore 19
      // 0cc7: iload 19
      // 0cc9: ldc_w 1744538783
      // 0ccc: i2l
      // 0ccd: ldc_w -1476747137
      // 0cd0: i2l
      // 0cd1: lxor
      // 0cd2: l2i
      // 0cd3: invokestatic com/nnpg/aliceclient/access/b/aa.cz (II)I
      // 0cd6: istore 19
      // 0cd8: goto 05a0
      // 0cdb: ldc_w -388007421
      // 0cde: i2l
      // 0cdf: ldc_w 831983040
      // 0ce2: i2l
      // 0ce3: lxor
      // 0ce4: l2i
      // 0ce5: ldc_w 460933572
      // 0ce8: i2l
      // 0ce9: ldc_w -261221292
      // 0cec: i2l
      // 0ced: lxor
      // 0cee: l2i
      // 0cef: iadd
      // 0cf0: ldc2_w 945155493
      // 0cf3: l2i
      // 0cf4: ldc_w 945155496
      // 0cf7: ixor
      // 0cf8: idiv
      // 0cf9: ldc2_w 1718622778
      // 0cfc: l2i
      // 0cfd: ldc_w 1686144395
      // 0d00: ixor
      // 0d01: imul
      // 0d02: ldc_w -1559455515
      // 0d05: i2l
      // 0d06: ldc_w 1678326398
      // 0d09: i2l
      // 0d0a: lxor
      // 0d0b: l2i
      // 0d0c: isub
      // 0d0d: istore 19
      // 0d0f: goto 056c
      // 0d12: ldc_w 929966969
      // 0d15: i2l
      // 0d16: ldc_w -892929784
      // 0d19: i2l
      // 0d1a: lxor
      // 0d1b: l2i
      // 0d1c: ldc2_w 1379710768
      // 0d1f: l2i
      // 0d20: ldc_w 1379710771
      // 0d23: ixor
      // 0d24: idiv
      // 0d25: ldc_w -1511728742
      // 0d28: ixor
      // 0d29: istore 19
      // 0d2b: goto 05dc
      // 0d2e: ldc_w 1774332813
      // 0d31: i2l
      // 0d32: ldc_w 813596398
      // 0d35: i2l
      // 0d36: lxor
      // 0d37: l2i
      // 0d38: ldc2_w -501179610
      // 0d3b: l2i
      // 0d3c: ldc_w -1307707135
      // 0d3f: ixor
      // 0d40: isub
      // 0d41: ldc_w 2093593825
      // 0d44: ixor
      // 0d45: istore 19
      // 0d47: goto 056c
      // 0d4a: ldc_w -1130919494
      // 0d4d: i2l
      // 0d4e: ldc_w 1094671307
      // 0d51: i2l
      // 0d52: lxor
      // 0d53: l2i
      // 0d54: ldc_w -1683850314
      // 0d57: i2l
      // 0d58: ldc_w -1683850315
      // 0d5b: i2l
      // 0d5c: lxor
      // 0d5d: l2i
      // 0d5e: idiv
      // 0d5f: ldc_w -1769946572
      // 0d62: i2l
      // 0d63: ldc_w 862198702
      // 0d66: i2l
      // 0d67: lxor
      // 0d68: l2i
      // 0d69: ixor
      // 0d6a: istore 19
      // 0d6c: goto 05dc
      // 0d6f: ldc_w -1598645886
      // 0d72: i2l
      // 0d73: ldc_w 1133721431
      // 0d76: i2l
      // 0d77: lxor
      // 0d78: l2i
      // 0d79: istore 19
      // 0d7b: iload 19
      // 0d7d: ldc2_w -1946470225
      // 0d80: l2i
      // 0d81: ldc_w 677773351
      // 0d84: ixor
      // 0d85: invokestatic com/nnpg/aliceclient/access/b/aa.cA (II)I
      // 0d88: istore 19
      // 0d8a: goto 056c
      // 0d8d: ldc_w -1233730907
      // 0d90: i2l
      // 0d91: ldc_w 1838856112
      // 0d94: i2l
      // 0d95: lxor
      // 0d96: l2i
      // 0d97: istore 19
      // 0d99: iload 19
      // 0d9b: ldc_w 8796616
      // 0d9e: i2l
      // 0d9f: ldc_w 1464909651
      // 0da2: i2l
      // 0da3: lxor
      // 0da4: l2i
      // 0da5: invokestatic com/nnpg/aliceclient/access/b/aa.cB (II)I
      // 0da8: istore 19
      // 0daa: goto 056c
      // 0dad: ldc_w -412456308
      // 0db0: i2l
      // 0db1: ldc_w 1899288843
      // 0db4: i2l
      // 0db5: lxor
      // 0db6: l2i
      // 0db7: istore 19
      // 0db9: iload 19
      // 0dbb: ldc_w -46641092
      // 0dbe: i2l
      // 0dbf: ldc_w 1367742067
      // 0dc2: i2l
      // 0dc3: lxor
      // 0dc4: l2i
      // 0dc5: invokestatic com/nnpg/aliceclient/access/b/aa.cC (II)I
      // 0dc8: istore 19
      // 0dca: goto 056c
      // 0dcd: ldc_w 425418773
      // 0dd0: i2l
      // 0dd1: ldc_w -1946450171
      // 0dd4: i2l
      // 0dd5: lxor
      // 0dd6: l2i
      // 0dd7: ldc2_w -321186111
      // 0dda: l2i
      // 0ddb: ldc_w 1705257510
      // 0dde: ixor
      // 0ddf: imul
      // 0de0: ldc_w -719056669
      // 0de3: i2l
      // 0de4: ldc_w -719056661
      // 0de7: i2l
      // 0de8: lxor
      // 0de9: l2i
      // 0dea: idiv
      // 0deb: ldc2_w 166103402
      // 0dee: l2i
      // 0def: ldc_w 1467020605
      // 0df2: ixor
      // 0df3: isub
      // 0df4: ldc_w 1011845122
      // 0df7: i2l
      // 0df8: ldc_w 2068979822
      // 0dfb: i2l
      // 0dfc: lxor
      // 0dfd: l2i
      // 0dfe: iadd
      // 0dff: istore 19
      // 0e01: goto 05a0
      // 0e04: ldc_w 1380573208
      // 0e07: i2l
      // 0e08: ldc_w -1407534804
      // 0e0b: i2l
      // 0e0c: lxor
      // 0e0d: l2i
      // 0e0e: ldc2_w -1197938763
      // 0e11: l2i
      // 0e12: ldc_w 818923552
      // 0e15: ixor
      // 0e16: imul
      // 0e17: ldc2_w 802171834
      // 0e1a: l2i
      // 0e1b: ldc_w 612843064
      // 0e1e: ixor
      // 0e1f: isub
      // 0e20: ldc_w -1114076716
      // 0e23: i2l
      // 0e24: ldc_w 755419903
      // 0e27: i2l
      // 0e28: lxor
      // 0e29: l2i
      // 0e2a: imul
      // 0e2b: ldc2_w 2087351406
      // 0e2e: l2i
      // 0e2f: ldc_w -1743549981
      // 0e32: ixor
      // 0e33: isub
      // 0e34: istore 19
      // 0e36: goto 05a0
      // 0e39: ldc2_w 300754396
      // 0e3c: l2i
      // 0e3d: ldc_w -2092055860
      // 0e40: ixor
      // 0e41: ldc_w -998096046
      // 0e44: i2l
      // 0e45: ldc_w 1308458933
      // 0e48: i2l
      // 0e49: lxor
      // 0e4a: l2i
      // 0e4b: imul
      // 0e4c: ldc2_w 779684608
      // 0e4f: l2i
      // 0e50: ldc_w 779684616
      // 0e53: ixor
      // 0e54: idiv
      // 0e55: ldc2_w 1479875815
      // 0e58: l2i
      // 0e59: ldc_w 111370416
      // 0e5c: ixor
      // 0e5d: isub
      // 0e5e: ldc2_w -2089953542
      // 0e61: l2i
      // 0e62: ldc_w -999260522
      // 0e65: ixor
      // 0e66: iadd
      // 0e67: istore 19
      // 0e69: goto 05a0
      // 0e6c: ldc_w -439605089
      // 0e6f: i2l
      // 0e70: ldc_w 638284932
      // 0e73: i2l
      // 0e74: lxor
      // 0e75: l2i
      // 0e76: istore 19
      // 0e78: iload 19
      // 0e7a: ldc2_w 238277783
      // 0e7d: l2i
      // 0e7e: ldc_w 1109491122
      // 0e81: ixor
      // 0e82: invokestatic com/nnpg/aliceclient/access/b/aa.cD (II)I
      // 0e85: istore 19
      // 0e87: goto 05a0
      // 0e8a: ldc_w 126819699
      // 0e8d: i2l
      // 0e8e: ldc_w -1589108550
      // 0e91: i2l
      // 0e92: lxor
      // 0e93: l2i
      // 0e94: istore 19
      // 0e96: iload 19
      // 0e98: ldc2_w 123255240
      // 0e9b: l2i
      // 0e9c: ldc_w -298783207
      // 0e9f: ixor
      // 0ea0: invokestatic com/nnpg/aliceclient/access/b/aa.cE (II)I
      // 0ea3: istore 19
      // 0ea5: goto 05a0
      // 0ea8: ldc2_w -1773164447
      // 0eab: l2i
      // 0eac: ldc_w 1435038842
      // 0eaf: ixor
      // 0eb0: istore 19
      // 0eb2: iload 19
      // 0eb4: ldc_w -1016557642
      // 0eb7: i2l
      // 0eb8: ldc_w 1220559645
      // 0ebb: i2l
      // 0ebc: lxor
      // 0ebd: l2i
      // 0ebe: invokestatic com/nnpg/aliceclient/access/b/aa.cF (II)I
      // 0ec1: istore 19
      // 0ec3: goto 05a0
      // 0ec6: ldc_w 182155233
      // 0ec9: i2l
      // 0eca: ldc_w 1783594121
      // 0ecd: i2l
      // 0ece: lxor
      // 0ecf: l2i
      // 0ed0: istore 19
      // 0ed2: iload 19
      // 0ed4: ldc_w 1370353725
      // 0ed7: i2l
      // 0ed8: ldc_w -1463962164
      // 0edb: i2l
      // 0edc: lxor
      // 0edd: l2i
      // 0ede: invokestatic com/nnpg/aliceclient/access/b/aa.cG (II)I
      // 0ee1: istore 19
      // 0ee3: goto 05a0
      // 0ee6: ldc_w 2099870076
      // 0ee9: i2l
      // 0eea: ldc_w 699415316
      // 0eed: i2l
      // 0eee: lxor
      // 0eef: l2i
      // 0ef0: istore 19
      // 0ef2: iload 19
      // 0ef4: ldc_w -865274745
      // 0ef7: i2l
      // 0ef8: ldc_w 130726788
      // 0efb: i2l
      // 0efc: lxor
      // 0efd: l2i
      // 0efe: invokestatic com/nnpg/aliceclient/access/b/aa.cH (II)I
      // 0f01: istore 19
      // 0f03: goto 05f4
      // 0f06: ldc2_w 2051186727
      // 0f09: l2i
      // 0f0a: ldc_w 786162255
      // 0f0d: ixor
      // 0f0e: ldc_w 1675335444
      // 0f11: i2l
      // 0f12: ldc_w -488142994
      // 0f15: i2l
      // 0f16: lxor
      // 0f17: l2i
      // 0f18: iadd
      // 0f19: ldc_w 375805177
      // 0f1c: i2l
      // 0f1d: ldc_w -1213001935
      // 0f20: i2l
      // 0f21: lxor
      // 0f22: l2i
      // 0f23: iadd
      // 0f24: ldc2_w 799031172
      // 0f27: l2i
      // 0f28: ldc_w -1812543316
      // 0f2b: ixor
      // 0f2c: isub
      // 0f2d: ldc_w 1362300869
      // 0f30: iadd
      // 0f31: istore 19
      // 0f33: goto 05f4
      // 0f36: ldc2_w 1957658929
      // 0f39: l2i
      // 0f3a: ldc_w -1206046735
      // 0f3d: ixor
      // 0f3e: ldc2_w 279743528
      // 0f41: l2i
      // 0f42: ldc_w -2138430217
      // 0f45: ixor
      // 0f46: iadd
      // 0f47: ldc2_w 576174952
      // 0f4a: l2i
      // 0f4b: ldc_w -764037017
      // 0f4e: ixor
      // 0f4f: imul
      // 0f50: ldc2_w -1862818952
      // 0f53: l2i
      // 0f54: ldc_w -1862818947
      // 0f57: ixor
      // 0f58: idiv
      // 0f59: ldc2_w 1594525091
      // 0f5c: l2i
      // 0f5d: ldc_w 1594525095
      // 0f60: ixor
      // 0f61: idiv
      // 0f62: ldc_w -1523155500
      // 0f65: ixor
      // 0f66: istore 19
      // 0f68: goto 060c
      // 0f6b: ldc_w -155742940
      // 0f6e: i2l
      // 0f6f: ldc_w 831842586
      // 0f72: i2l
      // 0f73: lxor
      // 0f74: l2i
      // 0f75: ldc_w 2071819063
      // 0f78: i2l
      // 0f79: ldc_w 2071819058
      // 0f7c: i2l
      // 0f7d: lxor
      // 0f7e: l2i
      // 0f7f: idiv
      // 0f80: ldc_w 374250973
      // 0f83: i2l
      // 0f84: ldc_w -1222522354
      // 0f87: i2l
      // 0f88: lxor
      // 0f89: l2i
      // 0f8a: invokestatic java/lang/Math.max (II)I
      // 0f8d: ldc2_w 1549385967
      // 0f90: l2i
      // 0f91: ldc_w -1641799222
      // 0f94: ixor
      // 0f95: isub
      // 0f96: ldc_w 1456258620
      // 0f99: i2l
      // 0f9a: ldc_w 797573559
      // 0f9d: i2l
      // 0f9e: lxor
      // 0f9f: l2i
      // 0fa0: iadd
      // 0fa1: ldc_w -1285651728
      // 0fa4: iadd
      // 0fa5: istore 19
      // 0fa7: goto 060c
      // 0faa: ldc2_w -182538790
      // 0fad: l2i
      // 0fae: ldc_w 967574298
      // 0fb1: ixor
      // 0fb2: ldc_w 574979286
      // 0fb5: i2l
      // 0fb6: ldc_w -1302080503
      // 0fb9: i2l
      // 0fba: lxor
      // 0fbb: l2i
      // 0fbc: iadd
      // 0fbd: ldc2_w -2137419949
      // 0fc0: l2i
      // 0fc1: ldc_w 1891339356
      // 0fc4: ixor
      // 0fc5: imul
      // 0fc6: bipush 5
      // 0fc7: idiv
      // 0fc8: ldc_w -1005577212
      // 0fcb: i2l
      // 0fcc: ldc_w -1005577216
      // 0fcf: i2l
      // 0fd0: lxor
      // 0fd1: l2i
      // 0fd2: idiv
      // 0fd3: ldc_w -344213645
      // 0fd6: i2l
      // 0fd7: ldc_w 1313720999
      // 0fda: i2l
      // 0fdb: lxor
      // 0fdc: l2i
      // 0fdd: ixor
      // 0fde: istore 19
      // 0fe0: goto 060c
      // 0fe3: ldc_w -1862283455
      // 0fe6: i2l
      // 0fe7: ldc_w -770079644
      // 0fea: i2l
      // 0feb: lxor
      // 0fec: l2i
      // 0fed: istore 19
      // 0fef: iload 19
      // 0ff1: ldc_w -1126004437
      // 0ff4: i2l
      // 0ff5: ldc_w 1786458418
      // 0ff8: i2l
      // 0ff9: lxor
      // 0ffa: l2i
      // 0ffb: invokestatic com/nnpg/aliceclient/access/b/aa.cI (II)I
      // 0ffe: istore 19
      // 1000: goto 060c
      // 1003: ldc2_w -2101206853
      // 1006: l2i
      // 1007: ldc_w 1315999355
      // 100a: ixor
      // 100b: istore 19
      // 100d: iload 19
      // 100f: ldc_w -871718616
      // 1012: invokestatic com/nnpg/aliceclient/access/b/aa.cJ (II)I
      // 1015: istore 19
      // 1017: goto 060c
      // 101a: ldc2_w -404845707
      // 101d: l2i
      // 101e: ldc_w -1204302428
      // 1021: ixor
      // 1022: ldc2_w 1447960453
      // 1025: l2i
      // 1026: ldc_w 1447960449
      // 1029: ixor
      // 102a: idiv
      // 102b: ldc_w 1514465706
      // 102e: i2l
      // 102f: ldc_w 478762223
      // 1032: i2l
      // 1033: lxor
      // 1034: l2i
      // 1035: iadd
      // 1036: istore 19
      // 1038: goto 060c
      // 103b: ldc2_w 215023046
      // 103e: l2i
      // 103f: ldc_w -1067298042
      // 1042: ixor
      // 1043: istore 19
      // 1045: iload 19
      // 1047: ldc2_w 2014481964
      // 104a: l2i
      // 104b: ldc_w -1368510919
      // 104e: ixor
      // 104f: invokestatic com/nnpg/aliceclient/access/b/aa.cK (II)I
      // 1052: istore 19
      // 1054: goto 060c
      // 1057: ldc_w 1869186642
      // 105a: i2l
      // 105b: ldc_w 412749705
      // 105e: i2l
      // 105f: lxor
      // 1060: l2i
      // 1061: ldc_w -965531801
      // 1064: i2l
      // 1065: ldc_w -1746090176
      // 1068: i2l
      // 1069: lxor
      // 106a: l2i
      // 106b: iadd
      // 106c: ldc2_w -1664684708
      // 106f: l2i
      // 1070: ldc_w -166873509
      // 1073: ixor
      // 1074: isub
      // 1075: istore 19
      // 1077: goto 060c
      // 107a: ldc_w -860705088
      // 107d: istore 19
      // 107f: iload 19
      // 1081: ldc_w -1718590356
      // 1084: i2l
      // 1085: ldc_w 1763573101
      // 1088: i2l
      // 1089: lxor
      // 108a: l2i
      // 108b: invokestatic com/nnpg/aliceclient/access/b/aa.cL (II)I
      // 108e: istore 19
      // 1090: goto 060c
      // 1093: ldc_w -612754268
      // 1096: ldc2_w -730536514
      // 1099: l2i
      // 109a: ldc_w -730536517
      // 109d: ixor
      // 109e: idiv
      // 109f: ldc_w 1365196223
      // 10a2: i2l
      // 10a3: ldc_w 1353184708
      // 10a6: i2l
      // 10a7: lxor
      // 10a8: l2i
      // 10a9: invokestatic java/lang/Math.max (II)I
      // 10ac: ldc2_w -1692934904
      // 10af: l2i
      // 10b0: ldc_w 942105718
      // 10b3: ixor
      // 10b4: isub
      // 10b5: istore 19
      // 10b7: goto 060c
      // 10ba: ldc_w -20719365
      // 10bd: i2l
      // 10be: ldc_w -1482312830
      // 10c1: i2l
      // 10c2: lxor
      // 10c3: l2i
      // 10c4: istore 19
      // 10c6: iload 19
      // 10c8: ldc_w 476015575
      // 10cb: i2l
      // 10cc: ldc_w 1005619221
      // 10cf: i2l
      // 10d0: lxor
      // 10d1: l2i
      // 10d2: invokestatic com/nnpg/aliceclient/access/b/aa.cM (II)I
      // 10d5: istore 19
      // 10d7: goto 0638
      // 10da: ldc_w 1861638166
      // 10dd: i2l
      // 10de: ldc_w 932197231
      // 10e1: i2l
      // 10e2: lxor
      // 10e3: l2i
      // 10e4: istore 19
      // 10e6: iload 19
      // 10e8: ldc_w 648828744
      // 10eb: i2l
      // 10ec: ldc_w 609696616
      // 10ef: i2l
      // 10f0: lxor
      // 10f1: l2i
      // 10f2: invokestatic com/nnpg/aliceclient/access/b/aa.cN (II)I
      // 10f5: istore 19
      // 10f7: goto 0638
      // 10fa: ldc_w 463074139
      // 10fd: i2l
      // 10fe: ldc_w -646644852
      // 1101: i2l
      // 1102: lxor
      // 1103: l2i
      // 1104: ldc_w 2047842613
      // 1107: i2l
      // 1108: ldc_w 204664876
      // 110b: i2l
      // 110c: lxor
      // 110d: l2i
      // 110e: imul
      // 110f: ldc_w 1819465142
      // 1112: i2l
      // 1113: ldc_w 1336376884
      // 1116: i2l
      // 1117: lxor
      // 1118: l2i
      // 1119: isub
      // 111a: istore 19
      // 111c: goto 0650
      // 111f: ldc_w 1716074552
      // 1122: i2l
      // 1123: ldc_w 229972616
      // 1126: i2l
      // 1127: lxor
      // 1128: l2i
      // 1129: ldc2_w 841063295
      // 112c: l2i
      // 112d: ldc_w -1400007181
      // 1130: ixor
      // 1131: ixor
      // 1132: ldc2_w 1762783088
      // 1135: l2i
      // 1136: ldc_w 1163877784
      // 1139: ixor
      // 113a: isub
      // 113b: bipush 8
      // 113d: idiv
      // 113e: ldc2_w -76378580
      // 1141: l2i
      // 1142: ldc_w 1585856643
      // 1145: ixor
      // 1146: isub
      // 1147: istore 19
      // 1149: goto 0650
      // 114c: ldc_w -632348058
      // 114f: i2l
      // 1150: ldc_w -2072246504
      // 1153: i2l
      // 1154: lxor
      // 1155: l2i
      // 1156: bipush 11
      // 1158: idiv
      // 1159: ldc2_w 473028611
      // 115c: l2i
      // 115d: ldc_w -443089097
      // 1160: ixor
      // 1161: iadd
      // 1162: ldc_w 729300091
      // 1165: ixor
      // 1166: istore 19
      // 1168: goto 066c
      // 116b: ldc_w 386621471
      // 116e: i2l
      // 116f: ldc_w 1228424545
      // 1172: i2l
      // 1173: lxor
      // 1174: l2i
      // 1175: istore 19
      // 1177: iload 19
      // 1179: ldc2_w -1947227263
      // 117c: l2i
      // 117d: ldc_w 2104427345
      // 1180: ixor
      // 1181: invokestatic com/nnpg/aliceclient/access/b/aa.cO (II)I
      // 1184: istore 19
      // 1186: goto 066c
      // 1189: ldc_w 953078587
      // 118c: ldc_w 1373366157
      // 118f: i2l
      // 1190: ldc_w 685593205
      // 1193: i2l
      // 1194: lxor
      // 1195: l2i
      // 1196: ixor
      // 1197: ldc2_w -1109695332
      // 119a: l2i
      // 119b: ldc_w -1891779445
      // 119e: ixor
      // 119f: iadd
      // 11a0: ldc_w 1877497308
      // 11a3: i2l
      // 11a4: ldc_w 796102946
      // 11a7: i2l
      // 11a8: lxor
      // 11a9: l2i
      // 11aa: isub
      // 11ab: ldc_w 904060677
      // 11ae: i2l
      // 11af: ldc_w -2007831949
      // 11b2: i2l
      // 11b3: lxor
      // 11b4: l2i
      // 11b5: ixor
      // 11b6: istore 19
      // 11b8: goto 0684
      // 11bb: ldc_w -247939831
      // 11be: i2l
      // 11bf: ldc_w 1729577507
      // 11c2: i2l
      // 11c3: lxor
      // 11c4: l2i
      // 11c5: ldc2_w 606167589
      // 11c8: l2i
      // 11c9: ldc_w -181797286
      // 11cc: ixor
      // 11cd: ixor
      // 11ce: ldc_w 1819224987
      // 11d1: i2l
      // 11d2: ldc_w 215505864
      // 11d5: i2l
      // 11d6: lxor
      // 11d7: l2i
      // 11d8: iadd
      // 11d9: ldc2_w -1778804589
      // 11dc: l2i
      // 11dd: ldc_w -1600907860
      // 11e0: ixor
      // 11e1: invokestatic java/lang/Math.max (II)I
      // 11e4: ldc_w 274310417
      // 11e7: i2l
      // 11e8: ldc_w -1147935353
      // 11eb: i2l
      // 11ec: lxor
      // 11ed: l2i
      // 11ee: isub
      // 11ef: istore 19
      // 11f1: goto 0684
      // 11f4: ldc2_w 22426128
      // 11f7: l2i
      // 11f8: ldc_w 966320427
      // 11fb: ixor
      // 11fc: istore 19
      // 11fe: iload 19
      // 1200: ldc_w -674349344
      // 1203: i2l
      // 1204: ldc_w -1265754189
      // 1207: i2l
      // 1208: lxor
      // 1209: l2i
      // 120a: invokestatic com/nnpg/aliceclient/access/b/aa.cP (II)I
      // 120d: istore 19
      // 120f: goto 0684
      // 1212: ldc_w -197180488
      // 1215: i2l
      // 1216: ldc_w -1739862525
      // 1219: i2l
      // 121a: lxor
      // 121b: l2i
      // 121c: ldc2_w 1694770897
      // 121f: l2i
      // 1220: ldc_w 1694770907
      // 1223: ixor
      // 1224: idiv
      // 1225: ldc_w 171671943
      // 1228: i2l
      // 1229: ldc_w 1025809434
      // 122c: i2l
      // 122d: lxor
      // 122e: l2i
      // 122f: isub
      // 1230: istore 19
      // 1232: goto 06a0
      // 1235: ldc_w -1155705777
      // 1238: i2l
      // 1239: ldc_w -881275533
      // 123c: i2l
      // 123d: lxor
      // 123e: l2i
      // 123f: istore 19
      // 1241: iload 19
      // 1243: ldc2_w 768431312
      // 1246: l2i
      // 1247: ldc_w 2009051217
      // 124a: ixor
      // 124b: invokestatic com/nnpg/aliceclient/access/b/aa.cQ (II)I
      // 124e: istore 19
      // 1250: goto 06a0
      // 1253: ldc2_w 602452739
      // 1256: l2i
      // 1257: ldc_w 1188465689
      // 125a: ixor
      // 125b: ldc_w 1127886555
      // 125e: i2l
      // 125f: ldc_w -56964294
      // 1262: i2l
      // 1263: lxor
      // 1264: l2i
      // 1265: invokestatic java/lang/Math.max (II)I
      // 1268: ldc_w 1107036923
      // 126b: i2l
      // 126c: ldc_w -139902561
      // 126f: i2l
      // 1270: lxor
      // 1271: l2i
      // 1272: invokestatic java/lang/Math.max (II)I
      // 1275: ldc2_w -1694438493
      // 1278: l2i
      // 1279: ldc_w -391952947
      // 127c: ixor
      // 127d: isub
      // 127e: ldc_w 2043579066
      // 1281: isub
      // 1282: istore 19
      // 1284: goto 06bc
      // 1287: ldc_w -1595300281
      // 128a: i2l
      // 128b: ldc_w -975726243
      // 128e: i2l
      // 128f: lxor
      // 1290: l2i
      // 1291: istore 19
      // 1293: iload 19
      // 1295: ldc_w 1538883949
      // 1298: i2l
      // 1299: ldc_w -801853812
      // 129c: i2l
      // 129d: lxor
      // 129e: l2i
      // 129f: invokestatic com/nnpg/aliceclient/access/b/aa.cR (II)I
      // 12a2: istore 19
      // 12a4: goto 06bc
      // 12a7: ldc2_w -703944998
      // 12aa: l2i
      // 12ab: ldc_w 872844004
      // 12ae: ixor
      // 12af: ldc2_w -2066900511
      // 12b2: l2i
      // 12b3: ldc_w 1732463447
      // 12b6: ixor
      // 12b7: isub
      // 12b8: ldc2_w -1364712113
      // 12bb: l2i
      // 12bc: ldc_w -1475609240
      // 12bf: ixor
      // 12c0: imul
      // 12c1: ldc2_w 1654265698
      // 12c4: l2i
      // 12c5: ldc_w 972460299
      // 12c8: ixor
      // 12c9: iadd
      // 12ca: ldc_w -2050549016
      // 12cd: i2l
      // 12ce: ldc_w 993608595
      // 12d1: i2l
      // 12d2: lxor
      // 12d3: l2i
      // 12d4: iadd
      // 12d5: ldc_w 314252084
      // 12d8: i2l
      // 12d9: ldc_w -216787265
      // 12dc: i2l
      // 12dd: lxor
      // 12de: l2i
      // 12df: isub
      // 12e0: istore 19
      // 12e2: goto 06d4
      // 12e5: ldc2_w 270319292
      // 12e8: l2i
      // 12e9: ldc_w -2088740814
      // 12ec: ixor
      // 12ed: istore 19
      // 12ef: iload 19
      // 12f1: ldc2_w 1722920491
      // 12f4: l2i
      // 12f5: ldc_w 1442982380
      // 12f8: ixor
      // 12f9: invokestatic com/nnpg/aliceclient/access/b/aa.cS (II)I
      // 12fc: istore 19
      // 12fe: goto 06d4
      // 1301: ldc_w -1699690114
      // 1304: i2l
      // 1305: ldc_w 309853417
      // 1308: i2l
      // 1309: lxor
      // 130a: l2i
      // 130b: istore 19
      // 130d: iload 19
      // 130f: ldc_w 420377752
      // 1312: invokestatic com/nnpg/aliceclient/access/b/aa.cT (II)I
      // 1315: istore 19
      // 1317: goto 06f0
      // 131a: ldc_w -419574505
      // 131d: i2l
      // 131e: ldc_w 1849358464
      // 1321: i2l
      // 1322: lxor
      // 1323: l2i
      // 1324: istore 19
      // 1326: iload 19
      // 1328: ldc2_w 1495486480
      // 132b: l2i
      // 132c: ldc_w 356619734
      // 132f: ixor
      // 1330: invokestatic com/nnpg/aliceclient/access/b/aa.cU (II)I
      // 1333: istore 19
      // 1335: goto 06f0
      // 1338: ldc_w 1367941541
      // 133b: i2l
      // 133c: ldc_w 1186522668
      // 133f: i2l
      // 1340: lxor
      // 1341: l2i
      // 1342: istore 19
      // 1344: iload 19
      // 1346: ldc_w -356211025
      // 1349: i2l
      // 134a: ldc_w 707073999
      // 134d: i2l
      // 134e: lxor
      // 134f: l2i
      // 1350: invokestatic com/nnpg/aliceclient/access/b/aa.cV (II)I
      // 1353: istore 19
      // 1355: goto 0708
      // 1358: ldc_w -67963097
      // 135b: istore 19
      // 135d: iload 19
      // 135f: ldc2_w 762108025
      // 1362: l2i
      // 1363: ldc_w 263082073
      // 1366: ixor
      // 1367: invokestatic com/nnpg/aliceclient/access/b/aa.cW (II)I
      // 136a: istore 19
      // 136c: goto 0708
      // 136f: ldc_w -290710691
      // 1372: i2l
      // 1373: ldc_w 850222975
      // 1376: i2l
      // 1377: lxor
      // 1378: l2i
      // 1379: istore 19
      // 137b: iload 19
      // 137d: ldc2_w 255349417
      // 1380: l2i
      // 1381: ldc_w -966485845
      // 1384: ixor
      // 1385: invokestatic com/nnpg/aliceclient/access/b/aa.cX (II)I
      // 1388: istore 19
      // 138a: goto 0724
      // 138d: ldc_w 1255067225
      // 1390: i2l
      // 1391: ldc_w 1736471265
      // 1394: i2l
      // 1395: lxor
      // 1396: l2i
      // 1397: ldc_w 178720220
      // 139a: i2l
      // 139b: ldc_w -1517106406
      // 139e: i2l
      // 139f: lxor
      // 13a0: l2i
      // 13a1: invokestatic java/lang/Math.max (II)I
      // 13a4: ldc2_w -465691774
      // 13a7: l2i
      // 13a8: ldc_w -669657267
      // 13ab: ixor
      // 13ac: imul
      // 13ad: ldc_w 1720931805
      // 13b0: i2l
      // 13b1: ldc_w 153498723
      // 13b4: i2l
      // 13b5: lxor
      // 13b6: l2i
      // 13b7: isub
      // 13b8: ldc2_w -2009599122
      // 13bb: l2i
      // 13bc: ldc_w -2067532299
      // 13bf: ixor
      // 13c0: iadd
      // 13c1: istore 19
      // 13c3: goto 0724
      // 13c6: ldc_w 1756660213
      // 13c9: i2l
      // 13ca: ldc_w 2088488256
      // 13cd: i2l
      // 13ce: lxor
      // 13cf: l2i
      // 13d0: istore 19
      // 13d2: iload 19
      // 13d4: ldc_w 1007970503
      // 13d7: i2l
      // 13d8: ldc_w 450026768
      // 13db: i2l
      // 13dc: lxor
      // 13dd: l2i
      // 13de: invokestatic com/nnpg/aliceclient/access/b/aa.cY (II)I
      // 13e1: istore 19
      // 13e3: goto 0740
      // 13e6: ldc2_w 669417117
      // 13e9: l2i
      // 13ea: ldc_w 858337832
      // 13ed: ixor
      // 13ee: ldc_w 527252055
      // 13f1: i2l
      // 13f2: ldc_w 1328015061
      // 13f5: i2l
      // 13f6: lxor
      // 13f7: l2i
      // 13f8: ixor
      // 13f9: ldc2_w 385469353
      // 13fc: l2i
      // 13fd: ldc_w -1118543154
      // 1400: ixor
      // 1401: imul
      // 1402: ldc_w 194676131
      // 1405: i2l
      // 1406: ldc_w -2038761700
      // 1409: i2l
      // 140a: lxor
      // 140b: l2i
      // 140c: isub
      // 140d: ldc_w -422302040
      // 1410: i2l
      // 1411: ldc_w -271021820
      // 1414: i2l
      // 1415: lxor
      // 1416: l2i
      // 1417: iadd
      // 1418: istore 19
      // 141a: goto 0740
      // 141d: ldc2_w 386328478
      // 1420: l2i
      // 1421: ldc_w 3612695
      // 1424: ixor
      // 1425: istore 19
      // 1427: iload 19
      // 1429: ldc_w -360725311
      // 142c: i2l
      // 142d: ldc_w 109216782
      // 1430: i2l
      // 1431: lxor
      // 1432: l2i
      // 1433: invokestatic com/nnpg/aliceclient/access/b/aa.cZ (II)I
      // 1436: istore 19
      // 1438: goto 0708
      // 143b: ldc_w -539933034
      // 143e: i2l
      // 143f: ldc_w 1022683203
      // 1442: i2l
      // 1443: lxor
      // 1444: l2i
      // 1445: ldc2_w 392647977
      // 1448: l2i
      // 1449: ldc_w -321660212
      // 144c: ixor
      // 144d: ixor
      // 144e: ldc2_w -1105862670
      // 1451: l2i
      // 1452: ldc_w -1105862661
      // 1455: ixor
      // 1456: idiv
      // 1457: ldc_w -1221818786
      // 145a: i2l
      // 145b: ldc_w -725598881
      // 145e: i2l
      // 145f: lxor
      // 1460: l2i
      // 1461: isub
      // 1462: ldc_w 167871964
      // 1465: i2l
      // 1466: ldc_w -596066861
      // 1469: i2l
      // 146a: lxor
      // 146b: l2i
      // 146c: iadd
      // 146d: istore 19
      // 146f: goto 056c
      // 1472: ldc_w 722881551
      // 1475: i2l
      // 1476: ldc_w -1909523703
      // 1479: i2l
      // 147a: lxor
      // 147b: l2i
      // 147c: ldc_w -1139180119
      // 147f: isub
      // 1480: ldc2_w 1132158274
      // 1483: l2i
      // 1484: ldc_w 943119597
      // 1487: ixor
      // 1488: imul
      // 1489: ldc2_w 577704641
      // 148c: l2i
      // 148d: ldc_w -209764175
      // 1490: ixor
      // 1491: ixor
      // 1492: ldc_w -697302344
      // 1495: i2l
      // 1496: ldc_w -697302340
      // 1499: i2l
      // 149a: lxor
      // 149b: l2i
      // 149c: idiv
      // 149d: ldc2_w -1116789943
      // 14a0: l2i
      // 14a1: ldc_w -1013722070
      // 14a4: ixor
      // 14a5: iadd
      // 14a6: istore 19
      // 14a8: goto 056c
      // 14ab: ldc2_w -1105026819
      // 14ae: l2i
      // 14af: ldc_w -335637187
      // 14b2: ixor
      // 14b3: ldc2_w -389635245
      // 14b6: l2i
      // 14b7: ldc_w -513621840
      // 14ba: ixor
      // 14bb: invokestatic java/lang/Math.max (II)I
      // 14be: ldc_w 2113024484
      // 14c1: i2l
      // 14c2: ldc_w 1381544858
      // 14c5: i2l
      // 14c6: lxor
      // 14c7: l2i
      // 14c8: ixor
      // 14c9: ldc_w -99820376
      // 14cc: iadd
      // 14cd: ldc2_w 418579723
      // 14d0: l2i
      // 14d1: ldc_w 262084418
      // 14d4: ixor
      // 14d5: imul
      // 14d6: ldc2_w 533016174
      // 14d9: l2i
      // 14da: ldc_w 1484676217
      // 14dd: ixor
      // 14de: iadd
      // 14df: istore 19
      // 14e1: goto 0770
      // 14e4: ldc2_w -1421922527
      // 14e7: l2i
      // 14e8: ldc_w 1701762126
      // 14eb: ixor
      // 14ec: ldc_w 1922056600
      // 14ef: i2l
      // 14f0: ldc_w 64076516
      // 14f3: i2l
      // 14f4: lxor
      // 14f5: l2i
      // 14f6: invokestatic java/lang/Math.max (II)I
      // 14f9: ldc_w 282617956
      // 14fc: invokestatic java/lang/Math.max (II)I
      // 14ff: ldc_w -1387626035
      // 1502: i2l
      // 1503: ldc_w -1681987766
      // 1506: i2l
      // 1507: lxor
      // 1508: l2i
      // 1509: isub
      // 150a: istore 19
      // 150c: goto 0758
      // try (122 -> 586): 2535 null
      // try (589 -> 607): 2535 null
      // try (610 -> 612): 2535 null
   }

   private String D(e var1) {
      int var5 = Math.max(((-289559101) - -1274506356) * 1951860531, 1267389378)
         + (546460962);
      int var2;
      switch (var5) {
         case -1693511914:
            fI.e(Long.parseUnsignedLong("1vp7pu3pdceol", 32) ^ 2298236523127388949L);
         case -1693511913:
         default:
            var2 = 0;
            if (var1.a() != null) {
               var5 = Math.max(
                     Math.max((-209118758) / 9, -192237496) * (-419180913),
                     766701663
                  )
                  - 1125632216;
            } else {
               var5 = -773643492;
               var5 = com.nnpg.aliceclient.access.b.aa.F(var5, -144249216);
            }
      }

      String var10000;
      label86:
      while (true) {
         Iterator var3;
         switch (var5) {
            case -358930555:
               GrimCombatCoordinator.pp$2ef9c39d$swapHotbarItemToOffhand(
                  0, Long.parseUnsignedLong("ap390o4ipnggj", 32) ^ 6013113913538002412L
               );
            case -358930553:
            default:
               var3 = this.G.getGroup(var1.a()).iterator();
               var5 = 1532103970;
               var5 = com.nnpg.aliceclient.access.b.aa.G(var5, 1983823558);
               break;
            case -358930554:
               var10000 = Integer.toString(var2);
               var5 = 1331189556 - (461931268)
                  ^ 55586626
                  ^ 133095601;
               break label86;
            case -358930552:
               var10000 = "";
               var5 = 1331189556 - (461931268)
                  ^ 55586626
                  ^ 133095601;
               break label86;
            case -358930551:
               if (var1 == E) {
                  var5 = Math.max(
                        Math.max(-1522786879, -1237702434) / (16), -1842951205
                     )
                     + -1278433577
                     - -996859429;
               } else {
                  var5 = -1249390830;
                  var5 = com.nnpg.aliceclient.access.b.aa.L(var5, -1010292151);
               }
               continue;
            case -358930550:
               var3 = this.G.getAll().iterator();
               var5 = -1145553949;
               var5 = com.nnpg.aliceclient.access.b.aa.M(var5, 847705187);
               break;
            case -358930549:
               if (var2 == 0) {
                  var5 = (-81393047) * -1816922955 + 1152188069 ^ 1081231722;
               } else {
                  var5 = 747671396;
                  var5 = com.nnpg.aliceclient.access.b.aa.R(var5, 1809636971);
               }
               continue;
         }

         label82:
         while (true) {
            Module var4;
            switch (var5) {
               case -274930028:
                  my.d(
                     0,
                     10,
                     -2,
                     8,
                     10,
                     -1,
                     14
                  );
                  mJ.d(
                     -1,
                     8,
                     2,
                     -1,
                     0,
                     1,
                     -1,
                     4
                  );
                  return "false";
               case -274930027:
                  var5 = -1249390830;
                  var5 = com.nnpg.aliceclient.access.b.aa.K(var5, 1477015956);
                  continue label86;
               case -274930026:
                  if (!var3.hasNext()) {
                     var5 = (-1249390830) * (-837524219) + (551158321);
                     continue label86;
                  }

                  var5 = (912242707) + 295686904 ^ -1469878893;
                  continue;
               case -274930025:
                  var4 = (Module)var3.next();
                  if (var4.isActive()) {
                     var5 = (-984414417 - -1059647564) / 9
                        - 1332222313;
                  } else {
                     var5 = Math.max(-890694889, -1792604140) ^ 2080268492;
                  }
                  break;
               case -274930024:
                  var4 = (Module)var3.next();
                  if (var4.favorite) {
                     var5 = 36026406;
                     var5 = com.nnpg.aliceclient.access.b.aa.N(var5, -1349075941);
                  } else {
                     var5 = (-1814891892) / (5) - (-304203634) + -1265088335;
                  }
                  break;
               case -274930023:
               default:
                  if (var3.hasNext()) {
                     var5 = -1000724754 / 2 ^ 229766624;
                  } else {
                     var5 = -486333478;
                     var5 = com.nnpg.aliceclient.access.b.aa.H(var5, 985168998);
                  }
                  continue;
            }

            while (true) {
               switch (var5) {
                  case -1323863080:
                     if (var4.isActive()) {
                        var5 = 1883050762;
                        var5 = com.nnpg.aliceclient.access.b.aa.O(var5, 264936374);
                     } else {
                        var5 = (-1814891892) / 5
                           - (-304203634)
                           + (-1265088335);
                     }
                     break;
                  case -1323863079:
                     var5 = -1145553949;
                     var5 = com.nnpg.aliceclient.access.b.aa.Q(var5, -301653086);
                     continue label82;
                  case -1323863078:
                     mJ.i(
                        -1,
                        9,
                        -1,
                        1000,
                        1000,
                        -1,
                        2,
                        1,
                        -6
                     );
                     jU.f(
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(0),
                        -1,
                        (boolean)((int)591303530L ^ true)
                     );
                  case -1323863076:
                     var2++;
                     var5 = -1814891892;
                     var5 = com.nnpg.aliceclient.access.b.aa.P(var5, 88112696);
                     break;
                  case -1323863077:
                     var5 = 1532103970;
                     var5 = com.nnpg.aliceclient.access.b.aa.J(var5, -1067984935);
                     continue label82;
                  case -1323863075:
                  default:
                     var2++;
                     var5 = -890694889;
                     var5 = com.nnpg.aliceclient.access.b.aa.I(var5, -741698558);
               }
            }
         }
      }

      switch (var5) {
         case 930159556:
            GrimCombatCoordinator.pp$2ef9c39d$swapHotbarItemToOffhand(0, Long.parseUnsignedLong("87rcejm10f5b6", 32) ^ -8940332878118021786L);
         case 930159555:
         default:
            return var10000;
      }
   }

   private void E(DrawContext param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:576)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 0000: ldc2_w 249124467
      // 0003: l2i
      // 0004: ldc_w 2001607067
      // 0007: ixor
      // 0008: ldc2_w 1483688883
      // 000b: l2i
      // 000c: ldc_w -1647397778
      // 000f: ixor
      // 0010: imul
      // 0011: ldc_w -793363792
      // 0014: i2l
      // 0015: ldc_w -1215997093
      // 0018: i2l
      // 0019: lxor
      // 001a: l2i
      // 001b: imul
      // 001c: ldc2_w -539169721
      // 001f: l2i
      // 0020: ldc_w -815188804
      // 0023: ixor
      // 0024: iadd
      // 0025: ldc2_w -305535452
      // 0028: l2i
      // 0029: ldc_w 301539632
      // 002c: ixor
      // 002d: isub
      // 002e: istore 19
      // 0030: goto 057a
      // 0033: aload 0
      // 0034: invokevirtual com/nnpg/aliceclient/access/b/kb.Y ()I
      // 0037: istore 4
      // 0039: aload 0
      // 003a: invokevirtual com/nnpg/aliceclient/access/b/kb.Z ()I
      // 003d: istore 5
      // 003f: aload 0
      // 0040: invokevirtual com/nnpg/aliceclient/access/b/kb.S ()I
      // 0043: istore 6
      // 0045: aload 0
      // 0046: getfield com/nnpg/aliceclient/access/b/kb.R Ljava/lang/String;
      // 0049: invokevirtual java/lang/String.isBlank ()Z
      // 004c: ifne 0afd
      // 004f: goto 0b17
      // 0052: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0055: bipush 42
      // 0057: aaload
      // 0058: goto 0b54
      // 005b: aload 0
      // 005c: getfield com/nnpg/aliceclient/access/b/kb.S Lcom/nnpg/aliceclient/access/b/e;
      // 005f: ifnonnull 0b80
      // 0062: goto 0b97
      // 0065: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0068: bipush 39
      // 006a: aaload
      // 006b: goto 0bb5
      // 006e: aload 0
      // 006f: getfield com/nnpg/aliceclient/access/b/kb.S Lcom/nnpg/aliceclient/access/b/e;
      // 0072: getstatic com/nnpg/aliceclient/access/b/kb.F Lcom/nnpg/aliceclient/access/b/e;
      // 0075: if_acmpne 0bda
      // 0078: goto 0bf1
      // 007b: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 007e: bipush 41
      // 0080: aaload
      // 0081: goto 0c12
      // 0084: aload 0
      // 0085: getfield com/nnpg/aliceclient/access/b/kb.S Lcom/nnpg/aliceclient/access/b/e;
      // 0088: invokevirtual com/nnpg/aliceclient/access/b/e.b ()Ljava/lang/String;
      // 008b: goto 0c32
      // 008e: astore 7
      // 0090: aload 0
      // 0091: invokevirtual com/nnpg/aliceclient/access/b/kb.m ()Ljava/util/List;
      // 0094: astore 8
      // 0096: ldc2_w 1441145604
      // 0099: l2i
      // 009a: ldc_w 1441145604
      // 009d: ixor
      // 009e: istore 9
      // 00a0: aload 8
      // 00a2: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 00a7: astore 10
      // 00a9: goto 0c5a
      // 00ac: aload 10
      // 00ae: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 00b3: ifeq 0c91
      // 00b6: goto 0caf
      // 00b9: aload 10
      // 00bb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 00c0: checkcast com/nnpg/aliceclient/core/module/Module
      // 00c3: astore 11
      // 00c5: aload 11
      // 00c7: invokevirtual com/nnpg/aliceclient/core/module/Module.isActive ()Z
      // 00ca: ifeq 0cea
      // 00cd: goto 0d08
      // 00d0: iinc 9 1
      // 00d3: goto 0d3e
      // 00d6: goto 0d6a
      // 00d9: aload 0
      // 00da: getfield com/nnpg/aliceclient/access/b/kb.S Lcom/nnpg/aliceclient/access/b/e;
      // 00dd: getstatic com/nnpg/aliceclient/access/b/kb.F Lcom/nnpg/aliceclient/access/b/e;
      // 00e0: if_acmpne 0d83
      // 00e3: goto 0da2
      // 00e6: aload 0
      // 00e7: getfield com/nnpg/aliceclient/access/b/kb.R Ljava/lang/String;
      // 00ea: invokevirtual java/lang/String.isBlank ()Z
      // 00ed: ifeq 0db4
      // 00f0: goto 0dd2
      // 00f3: ldc ""
      // 00f5: goto 0df0
      // 00f8: new java/lang/StringBuilder
      // 00fb: dup
      // 00fc: invokespecial java/lang/StringBuilder.<init> ()V
      // 00ff: iload 9
      // 0101: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0104: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 0107: bipush 47
      // 0109: aaload
      // 010a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 010d: aload 8
      // 010f: invokeinterface java/util/List.size ()I 1
      // 0114: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0117: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 011a: bipush 44
      // 011c: aaload
      // 011d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0120: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0123: goto 0e10
      // 0126: astore 10
      // 0128: aload 10
      // 012a: invokestatic com/nnpg/aliceclient/gui/UiFont.width (Ljava/lang/String;)I
      // 012d: istore 11
      // 012f: aload 1
      // 0130: invokevirtual net/minecraft/client/gui/DrawContext.getMatrices ()Lorg/joml/Matrix3x2fStack;
      // 0133: astore 12
      // 0135: aload 12
      // 0137: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 013a: pop
      // 013b: aload 12
      // 013d: iload 4
      // 013f: i2f
      // 0140: iload 6
      // 0142: i2f
      // 0143: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 0146: pop
      // 0147: aload 12
      // 0149: ldc2_w -1049026122
      // 014c: l2i
      // 014d: ldc_w -18921520
      // 0150: ixor
      // 0151: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0154: ldc_w 944265682
      // 0157: i2l
      // 0158: ldc_w 133054388
      // 015b: i2l
      // 015c: lxor
      // 015d: l2i
      // 015e: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0161: invokevirtual org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
      // 0164: pop
      // 0165: aload 0
      // 0166: aload 1
      // 0167: aload 7
      // 0169: iload 5
      // 016b: iload 4
      // 016d: isub
      // 016e: iload 11
      // 0170: isub
      // 0171: bipush 8
      // 0173: isub
      // 0174: i2f
      // 0175: ldc2_w -251062897
      // 0178: l2i
      // 0179: ldc_w -827362327
      // 017c: ixor
      // 017d: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0180: fdiv
      // 0181: invokestatic java/lang/Math.round (F)I
      // 0184: ldc_w -1172988396
      // 0187: i2l
      // 0188: ldc_w -1172988395
      // 018b: i2l
      // 018c: lxor
      // 018d: l2i
      // 018e: invokestatic com/nnpg/aliceclient/gui/GuiDraw.ellipsize (Ljava/lang/String;IZ)Ljava/lang/String;
      // 0191: invokevirtual com/nnpg/aliceclient/access/b/kb.w (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;)V
      // 0194: aload 12
      // 0196: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 0199: pop
      // 019a: aload 0
      // 019b: aload 1
      // 019c: aload 10
      // 019e: iload 5
      // 01a0: iload 11
      // 01a2: isub
      // 01a3: iload 6
      // 01a5: ldc2_w 223131005
      // 01a8: l2i
      // 01a9: ldc_w 223131006
      // 01ac: ixor
      // 01ad: iadd
      // 01ae: ldc2_w -1520745556
      // 01b1: l2i
      // 01b2: ldc_w 1524548054
      // 01b5: ixor
      // 01b6: invokevirtual com/nnpg/aliceclient/access/b/kb.u (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;III)V
      // 01b9: aload 0
      // 01ba: getfield com/nnpg/aliceclient/access/b/kb.S Lcom/nnpg/aliceclient/access/b/e;
      // 01bd: getstatic com/nnpg/aliceclient/access/b/kb.F Lcom/nnpg/aliceclient/access/b/e;
      // 01c0: if_acmpne 0e46
      // 01c3: goto 0e61
      // 01c6: aload 0
      // 01c7: getfield com/nnpg/aliceclient/access/b/kb.R Ljava/lang/String;
      // 01ca: invokevirtual java/lang/String.isBlank ()Z
      // 01cd: ifne 0ea1
      // 01d0: goto 0ec2
      // 01d3: ldc2_w -1022866581
      // 01d6: l2i
      // 01d7: ldc_w -1022866581
      // 01da: ixor
      // 01db: istore 13
      // 01dd: goto 0eeb
      // 01e0: iload 13
      // 01e2: getstatic com/nnpg/aliceclient/access/b/kb.A [Ljava/lang/String;
      // 01e5: arraylength
      // 01e6: if_icmpge 0f09
      // 01e9: goto 0f2e
      // 01ec: aload 0
      // 01ed: iload 13
      // 01ef: invokevirtual com/nnpg/aliceclient/access/b/kb.ah (I)[I
      // 01f2: astore 14
      // 01f4: aload 0
      // 01f5: getfield com/nnpg/aliceclient/access/b/kb.V Lcom/nnpg/aliceclient/access/b/ph;
      // 01f8: invokevirtual com/nnpg/aliceclient/access/b/ph.ordinal ()I
      // 01fb: iload 13
      // 01fd: if_icmpne 0f4c
      // 0200: goto 0f6a
      // 0203: ldc2_w -1456968383
      // 0206: l2i
      // 0207: ldc_w -1456968384
      // 020a: ixor
      // 020b: goto 0fac
      // 020e: ldc_w -925482209
      // 0211: i2l
      // 0212: ldc_w -925482209
      // 0215: i2l
      // 0216: lxor
      // 0217: l2i
      // 0218: goto 0fcc
      // 021b: istore 15
      // 021d: iload 2
      // 021e: i2d
      // 021f: iload 3
      // 0220: i2d
      // 0221: aload 14
      // 0223: invokestatic com/nnpg/aliceclient/access/b/kb.R (DD[I)Z
      // 0226: istore 16
      // 0228: iload 15
      // 022a: ifeq 0fec
      // 022d: goto 1008
      // 0230: ldc2_w 1063384808
      // 0233: l2i
      // 0234: ldc_w -1063385509
      // 0237: ixor
      // 0238: goto 1050
      // 023b: iload 16
      // 023d: ifeq 107a
      // 0240: goto 109a
      // 0243: ldc_w -965069941
      // 0246: i2l
      // 0247: ldc_w 965527163
      // 024a: i2l
      // 024b: lxor
      // 024c: l2i
      // 024d: goto 10c6
      // 0250: ldc_w 237812549
      // 0253: i2l
      // 0254: ldc_w -237812550
      // 0257: i2l
      // 0258: lxor
      // 0259: l2i
      // 025a: goto 10df
      // 025d: istore 17
      // 025f: iload 15
      // 0261: ifeq 110b
      // 0264: goto 1129
      // 0267: aload 0
      // 0268: aload 1
      // 0269: aload 14
      // 026b: ldc2_w 1425010377
      // 026e: l2i
      // 026f: ldc_w 1425010377
      // 0272: ixor
      // 0273: iaload
      // 0274: aload 14
      // 0276: ldc_w 1986232932
      // 0279: i2l
      // 027a: ldc_w 1986232933
      // 027d: i2l
      // 027e: lxor
      // 027f: l2i
      // 0280: iaload
      // 0281: aload 14
      // 0283: ldc2_w -1059270585
      // 0286: l2i
      // 0287: ldc_w -1059270587
      // 028a: ixor
      // 028b: iaload
      // 028c: aload 14
      // 028e: bipush 3
      // 028f: iaload
      // 0290: aload 14
      // 0292: ldc2_w -347111792
      // 0295: l2i
      // 0296: ldc_w -347111789
      // 0299: ixor
      // 029a: iaload
      // 029b: ldc2_w 159119441
      // 029e: l2i
      // 029f: ldc_w 159119443
      // 02a2: ixor
      // 02a3: idiv
      // 02a4: iload 17
      // 02a6: ldc_w -927591984
      // 02a9: i2l
      // 02aa: ldc_w -927591984
      // 02ad: i2l
      // 02ae: lxor
      // 02af: l2i
      // 02b0: bipush 2
      // 02b1: newarray 10
      // 02b3: dup
      // 02b4: bipush 0
      // 02b5: iload 13
      // 02b7: iastore
      // 02b8: dup
      // 02b9: ldc_w -1096565338
      // 02bc: i2l
      // 02bd: ldc_w -1096565337
      // 02c0: i2l
      // 02c1: lxor
      // 02c2: l2i
      // 02c3: bipush 60
      // 02c5: iastore
      // 02c6: invokestatic com/nnpg/aliceclient/gui/sketch/Wobble.seed ([I)I
      // 02c9: invokevirtual com/nnpg/aliceclient/access/b/kb.x (Lnet/minecraft/client/gui/DrawContext;IIIIIIII)V
      // 02cc: goto 1160
      // 02cf: aload 1
      // 02d0: aload 14
      // 02d2: bipush 0
      // 02d3: iaload
      // 02d4: aload 14
      // 02d6: ldc2_w -1074962578
      // 02d9: l2i
      // 02da: ldc_w -1074962577
      // 02dd: ixor
      // 02de: iaload
      // 02df: aload 14
      // 02e1: bipush 2
      // 02e2: iaload
      // 02e3: aload 14
      // 02e5: ldc_w 998954331
      // 02e8: i2l
      // 02e9: ldc_w 998954328
      // 02ec: i2l
      // 02ed: lxor
      // 02ee: l2i
      // 02ef: iaload
      // 02f0: aload 14
      // 02f2: ldc2_w 370116301
      // 02f5: l2i
      // 02f6: ldc_w 370116302
      // 02f9: ixor
      // 02fa: iaload
      // 02fb: ldc2_w -847408291
      // 02fe: l2i
      // 02ff: ldc_w -847408289
      // 0302: ixor
      // 0303: idiv
      // 0304: aload 0
      // 0305: iload 17
      // 0307: invokevirtual com/nnpg/aliceclient/access/b/kb.t (I)I
      // 030a: invokestatic com/nnpg/aliceclient/gui/GuiDraw.roundedRect (Lnet/minecraft/client/gui/DrawContext;IIIIII)V
      // 030d: aload 1
      // 030e: aload 14
      // 0310: ldc2_w 400520255
      // 0313: l2i
      // 0314: ldc_w 400520255
      // 0317: ixor
      // 0318: iaload
      // 0319: i2f
      // 031a: aload 14
      // 031c: ldc_w -1146793217
      // 031f: i2l
      // 0320: ldc_w -1146793218
      // 0323: i2l
      // 0324: lxor
      // 0325: l2i
      // 0326: iaload
      // 0327: i2f
      // 0328: aload 14
      // 032a: ldc2_w 1463186135
      // 032d: l2i
      // 032e: ldc_w 1463186133
      // 0331: ixor
      // 0332: iaload
      // 0333: i2f
      // 0334: aload 14
      // 0336: bipush 3
      // 0337: iaload
      // 0338: i2f
      // 0339: aload 14
      // 033b: ldc_w -658050393
      // 033e: i2l
      // 033f: ldc_w -658050396
      // 0342: i2l
      // 0343: lxor
      // 0344: l2i
      // 0345: iaload
      // 0346: i2f
      // 0347: ldc_w -335008243
      // 034a: i2l
      // 034b: ldc_w -1408750067
      // 034e: i2l
      // 034f: lxor
      // 0350: l2i
      // 0351: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0354: fdiv
      // 0355: aload 0
      // 0356: ldc_w -51148711
      // 0359: i2l
      // 035a: ldc_w 54152675
      // 035d: i2l
      // 035e: lxor
      // 035f: l2i
      // 0360: invokevirtual com/nnpg/aliceclient/access/b/kb.t (I)I
      // 0363: ldc2_w -358894874
      // 0366: l2i
      // 0367: ldc_w -707022106
      // 036a: ixor
      // 036b: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 036e: ldc2_w 1515049953
      // 0371: l2i
      // 0372: ldc_w 1515049955
      // 0375: ixor
      // 0376: newarray 10
      // 0378: dup
      // 0379: ldc_w -992584006
      // 037c: i2l
      // 037d: ldc_w -992584006
      // 0380: i2l
      // 0381: lxor
      // 0382: l2i
      // 0383: iload 13
      // 0385: iastore
      // 0386: dup
      // 0387: ldc2_w 148419675
      // 038a: l2i
      // 038b: ldc_w 148419674
      // 038e: ixor
      // 038f: bipush 61
      // 0391: iastore
      // 0392: invokestatic com/nnpg/aliceclient/gui/sketch/Wobble.seed ([I)I
      // 0395: invokestatic com/nnpg/aliceclient/gui/sketch/SketchDraw.outline (Lnet/minecraft/client/gui/DrawContext;FFFFFIFI)V
      // 0398: goto 117c
      // 039b: aload 0
      // 039c: aload 1
      // 039d: getstatic com/nnpg/aliceclient/access/b/kb.A [Ljava/lang/String;
      // 03a0: iload 13
      // 03a2: aaload
      // 03a3: aload 14
      // 03a5: ldc2_w -1214762170
      // 03a8: l2i
      // 03a9: ldc_w -1214762170
      // 03ac: ixor
      // 03ad: iaload
      // 03ae: ldc2_w -761592663
      // 03b1: l2i
      // 03b2: ldc_w -761592658
      // 03b5: ixor
      // 03b6: iadd
      // 03b7: aload 14
      // 03b9: ldc_w 1211206052
      // 03bc: i2l
      // 03bd: ldc_w 1211206053
      // 03c0: i2l
      // 03c1: lxor
      // 03c2: l2i
      // 03c3: iaload
      // 03c4: ldc2_w 1937575515
      // 03c7: l2i
      // 03c8: ldc_w 1937575512
      // 03cb: ixor
      // 03cc: iadd
      // 03cd: iload 15
      // 03cf: ifeq 119f
      // 03d2: goto 11df
      // 03d5: ldc2_w 782229989
      // 03d8: l2i
      // 03d9: ldc_w -780075270
      // 03dc: ixor
      // 03dd: goto 11f6
      // 03e0: ldc2_w 1296462725
      // 03e3: l2i
      // 03e4: ldc_w -1295781377
      // 03e7: ixor
      // 03e8: goto 1212
      // 03eb: invokevirtual com/nnpg/aliceclient/access/b/kb.u (Lnet/minecraft/client/gui/DrawContext;Ljava/lang/String;III)V
      // 03ee: iinc 13 1
      // 03f1: goto 122e
      // 03f4: aload 0
      // 03f5: invokevirtual com/nnpg/aliceclient/access/b/kb.aa ()I
      // 03f8: istore 13
      // 03fa: aload 0
      // 03fb: invokevirtual com/nnpg/aliceclient/access/b/kb.T ()I
      // 03fe: istore 14
      // 0400: aload 0
      // 0401: aload 0
      // 0402: aload 8
      // 0404: invokeinterface java/util/List.size ()I 1
      // 0409: invokevirtual com/nnpg/aliceclient/access/b/kb.ae (I)I
      // 040c: putfield com/nnpg/aliceclient/access/b/kb.W I
      // 040f: aload 8
      // 0411: invokeinterface java/util/List.isEmpty ()Z 1
      // 0416: ifeq 1247
      // 0419: goto 126c
      // 041c: aload 0
      // 041d: aload 1
      // 041e: iload 4
      // 0420: iload 13
      // 0422: ldc_w 2005251610
      // 0425: i2l
      // 0426: ldc_w 2005251614
      // 0429: i2l
      // 042a: lxor
      // 042b: l2i
      // 042c: iadd
      // 042d: iload 5
      // 042f: iload 4
      // 0431: isub
      // 0432: invokevirtual com/nnpg/aliceclient/access/b/kb.G (Lnet/minecraft/client/gui/DrawContext;III)V
      // 0435: return
      // 0436: aload 1
      // 0437: iload 4
      // 0439: ldc_w -2076697461
      // 043c: i2l
      // 043d: ldc_w -2076697464
      // 0440: i2l
      // 0441: lxor
      // 0442: l2i
      // 0443: isub
      // 0444: iload 13
      // 0446: ldc_w 606310455
      // 0449: i2l
      // 044a: ldc_w 606310452
      // 044d: i2l
      // 044e: lxor
      // 044f: l2i
      // 0450: isub
      // 0451: iload 5
      // 0453: ldc_w 961600982
      // 0456: i2l
      // 0457: ldc_w 961600976
      // 045a: i2l
      // 045b: lxor
      // 045c: l2i
      // 045d: iadd
      // 045e: iload 14
      // 0460: ldc2_w -286582938
      // 0463: l2i
      // 0464: ldc_w -286582944
      // 0467: ixor
      // 0468: iadd
      // 0469: invokevirtual net/minecraft/client/gui/DrawContext.enableScissor (IIII)V
      // 046c: goto 1293
      // 046f: ldc_w -1473649426
      // 0472: i2l
      // 0473: ldc_w -1473649426
      // 0476: i2l
      // 0477: lxor
      // 0478: l2i
      // 0479: istore 15
      // 047b: goto 12ac
      // 047e: iload 15
      // 0480: aload 8
      // 0482: invokeinterface java/util/List.size ()I 1
      // 0487: if_icmpge 12d6
      // 048a: goto 1304
      // 048d: nop
      // 048e: invokestatic com/nnpg/aliceclient/bridge/builtin/FreecamBridge.blocksBreaking ()Z
      // 0491: pop
      // 0492: invokestatic com/nnpg/aliceclient/access/b/vS.a ()Z
      // 0495: pop
      // 0496: aload 0
      // 0497: iload 15
      // 0499: invokevirtual com/nnpg/aliceclient/access/b/kb.ac (I)[I
      // 049c: astore 16
      // 049e: aload 16
      // 04a0: ldc2_w -2127750017
      // 04a3: l2i
      // 04a4: ldc_w -2127750018
      // 04a7: ixor
      // 04a8: iaload
      // 04a9: aload 16
      // 04ab: ldc2_w -841009560
      // 04ae: l2i
      // 04af: ldc_w -841009557
      // 04b2: ixor
      // 04b3: iaload
      // 04b4: iadd
      // 04b5: ldc2_w -1215541170
      // 04b8: l2i
      // 04b9: ldc_w -1215541174
      // 04bc: ixor
      // 04bd: iadd
      // 04be: iload 13
      // 04c0: if_icmpgt 132b
      // 04c3: goto 1349
      // 04c6: goto 137d
      // 04c9: aload 16
      // 04cb: ldc2_w -1776970006
      // 04ce: l2i
      // 04cf: ldc_w -1776970005
      // 04d2: ixor
      // 04d3: iaload
      // 04d4: iload 14
      // 04d6: bipush 4
      // 04d7: iadd
      // 04d8: if_icmplt 1399
      // 04db: goto 13b7
      // 04de: goto 13dc
      // 04e1: aload 0
      // 04e2: aload 1
      // 04e3: aload 8
      // 04e5: iload 15
      // 04e7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 04ec: checkcast com/nnpg/aliceclient/core/module/Module
      // 04ef: aload 16
      // 04f1: iload 2
      // 04f2: iload 3
      // 04f3: iload 13
      // 04f5: iload 14
      // 04f7: invokevirtual com/nnpg/aliceclient/access/b/kb.F (Lnet/minecraft/client/gui/DrawContext;Lcom/nnpg/aliceclient/core/module/Module;[IIIII)V
      // 04fa: goto 13fc
      // 04fd: iinc 15 1
      // 0500: goto 141a
      // 0503: aload 1
      // 0504: invokevirtual net/minecraft/client/gui/DrawContext.disableScissor ()V
      // 0507: goto 1438
      // 050a: astore 18
      // 050c: goto 1456
      // 050f: nop
      // 0510: invokestatic com/nnpg/aliceclient/bridge/port18/CrystalAuraPlusPlusContract.provider ()Lcom/nnpg/aliceclient/bridge/port18/CrystalAuraPlusPlusContract$Provider;
      // 0513: pop
      // 0514: ldc_w -1407394532
      // 0517: i2l
      // 0518: ldc_w 1407394531
      // 051b: i2l
      // 051c: lxor
      // 051d: l2i
      // 051e: ldc_w -1177780573
      // 0521: i2l
      // 0522: ldc_w -1177780573
      // 0525: i2l
      // 0526: lxor
      // 0527: l2i
      // 0528: ldc_w 1756268132
      // 052b: i2l
      // 052c: ldc_w 1756268141
      // 052f: i2l
      // 0530: lxor
      // 0531: l2i
      // 0532: invokestatic com/nnpg/aliceclient/access/b/gZ.M (III)J
      // 0535: pop2
      // 0536: aload 1
      // 0537: invokevirtual net/minecraft/client/gui/DrawContext.disableScissor ()V
      // 053a: aload 18
      // 053c: athrow
      // 053d: aload 1
      // 053e: iload 5
      // 0540: ldc2_w 297232047
      // 0543: l2i
      // 0544: ldc_w 297232044
      // 0547: ixor
      // 0548: iadd
      // 0549: iload 13
      // 054b: iload 14
      // 054d: iload 13
      // 054f: isub
      // 0550: aload 0
      // 0551: aload 8
      // 0553: invokeinterface java/util/List.size ()I 1
      // 0558: invokevirtual com/nnpg/aliceclient/access/b/kb.ad (I)I
      // 055b: aload 0
      // 055c: getfield com/nnpg/aliceclient/access/b/kb.W I
      // 055f: aload 0
      // 0560: ldc_w -14737633
      // 0563: ldc_w 224957178
      // 0566: i2l
      // 0567: ldc_w 870031817
      // 056a: i2l
      // 056b: lxor
      // 056c: l2i
      // 056d: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0570: invokestatic com/nnpg/aliceclient/gui/GuiDraw.fade (IF)I
      // 0573: invokevirtual com/nnpg/aliceclient/access/b/kb.t (I)I
      // 0576: invokestatic com/nnpg/aliceclient/gui/GuiDraw.scrollbar (Lnet/minecraft/client/gui/DrawContext;IIIIII)V
      // 0579: return
      // 057a: iload 19
      // 057c: tableswitch -1353 1000148222 1000148223 600 -1353
      // 0594: iload 19
      // 0596: tableswitch -1348 1610535978 1610535984 -1320 -1298 -1339 -1307 -1348 699 -1329
      // 05c0: iload 19
      // 05c2: tableswitch -1332 1970927493 1970927494 -1332 691
      // 05d8: iload 19
      // 05da: tableswitch -1326 -1499332490 -1499332484 -1250 -1268 -1326 683 -1313 -1281 -1255
      // 0604: iload 19
      // 0606: tableswitch -1334 -224173430 -224173428 -1328 644 -1334
      // 0620: iload 19
      // 0622: tableswitch -1276 964714539 964714540 635 -1276
      // 0638: iload 19
      // 063a: tableswitch -1140 1884430298 1884430301 -1140 410 -1127 -582
      // 0658: iload 19
      // 065a: tableswitch -1146 -912570907 -912570905 -1134 -1146 653
      // 0674: iload 19
      // 0676: tableswitch -1139 1423579410 1423579412 350 -1128 -1139
      // 0690: iload 19
      // 0692: tableswitch -1143 1526537535 1526537536 648 -1143
      // 06a8: iload 19
      // 06aa: tableswitch -1146 1979842516 1979842520 -1127 -1114 -1146 -1135 716
      // 06cc: iload 19
      // 06ce: tableswitch -1137 -1144733539 -1144733538 -1137 774
      // 06e4: iload 19
      // 06e6: tableswitch -1151 742246669 742246672 -1151 807 -1047 -843
      // 0704: iload 19
      // 0706: tableswitch -817 -758665977 -758665975 778 -806 -817
      // 0720: iload 19
      // 0722: tableswitch -823 590180654 590180655 -823 936
      // 0738: iload 19
      // 073a: tableswitch -798 -378081720 -378081717 -772 -715 919 -798
      // 0758: iload 19
      // 075a: tableswitch -732 -872159907 -872159903 -599 -541 -708 -717 -732
      // 077c: iload 19
      // 077e: tableswitch -696 160412574 160412579 -696 86 -672 -693 -669 -641
      // 07a4: iload 19
      // 07a6: tableswitch -668 1939388838 1939388839 -668 851
      // 07bc: iload 19
      // 07be: tableswitch -648 -1255680534 -1255680533 -687 -648
      // 07d4: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 07d7: bipush 43
      // 07d9: aaload
      // 07da: bipush 32
      // 07dc: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 07df: ldc2_w 3653288315586505072
      // 07e2: lxor
      // 07e3: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 07e6: ldc_w -1456181964
      // 07e9: i2l
      // 07ea: ldc_w -1456181963
      // 07ed: i2l
      // 07ee: lxor
      // 07ef: l2i
      // 07f0: ldc2_w -508708437
      // 07f3: l2i
      // 07f4: ldc_w 508708436
      // 07f7: ixor
      // 07f8: ldc2_w 2460624
      // 07fb: l2i
      // 07fc: ldc_w 2460626
      // 07ff: ixor
      // 0800: ldc2_w 1824326776
      // 0803: l2i
      // 0804: ldc_w 1824326776
      // 0807: ixor
      // 0808: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 080b: bipush 40
      // 080d: aaload
      // 080e: bipush 32
      // 0810: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0813: ldc2_w 7120916163225559845
      // 0816: lxor
      // 0817: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 081a: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 081d: bipush 37
      // 081f: aaload
      // 0820: bipush 32
      // 0822: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0825: ldc2_w 3001897293010646228
      // 0828: lxor
      // 0829: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 082c: invokestatic com/nnpg/aliceclient/access/b/nQ.r (DIIIIDD)[D
      // 082f: pop
      // 0830: ldc_w -1627356522
      // 0833: i2l
      // 0834: ldc_w -1627356519
      // 0837: i2l
      // 0838: lxor
      // 0839: l2i
      // 083a: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 083d: bipush 36
      // 083f: aaload
      // 0840: bipush 32
      // 0842: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0845: ldc2_w 7830839754956213614
      // 0848: lxor
      // 0849: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 084c: invokestatic com/nnpg/aliceclient/access/b/bR.d (ID)Z
      // 084f: pop
      // 0850: return
      // 0851: nop
      // 0852: invokestatic com/nnpg/aliceclient/bridge/port18/CrystalAuraPlusPlusContract.cancelDtapMelee ()V
      // 0855: ldc_w -446650016
      // 0858: i2l
      // 0859: ldc_w 423137139
      // 085c: i2l
      // 085d: lxor
      // 085e: l2i
      // 085f: istore 19
      // 0861: iload 19
      // 0863: ldc_w 1596459723
      // 0866: i2l
      // 0867: ldc_w -1766063647
      // 086a: i2l
      // 086b: lxor
      // 086c: l2i
      // 086d: invokestatic com/nnpg/aliceclient/access/b/aa.eM (II)I
      // 0870: istore 19
      // 0872: goto 0594
      // 0875: pop
      // 0876: ldc_w 796376659
      // 0879: i2l
      // 087a: ldc_w 796376659
      // 087d: i2l
      // 087e: lxor
      // 087f: l2i
      // 0880: invokestatic com/nnpg/aliceclient/gui/UiFont.fontId (Z)Lnet/minecraft/util/Identifier;
      // 0883: pop
      // 0884: return
      // 0885: invokestatic com/nnpg/aliceclient/access/b/cJ.values ()[Lcom/nnpg/aliceclient/access/b/cJ;
      // 0888: pop
      // 0889: return
      // 088a: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 088d: bipush 45
      // 088f: aaload
      // 0890: bipush 32
      // 0892: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 0895: ldc2_w -756204246555859342
      // 0898: lxor
      // 0899: invokestatic com/nnpg/aliceclient/modules/GrimCombatCoordinator.finishEmergencyMainhandBridgeAuthority (J)V
      // 089c: return
      // 089d: pop
      // 089e: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 08a1: bipush 48
      // 08a3: aaload
      // 08a4: bipush 32
      // 08a6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08a9: ldc2_w 4370902313824755603
      // 08ac: lxor
      // 08ad: invokestatic com/nnpg/aliceclient/access/b/mj.d (J)J
      // 08b0: pop2
      // 08b1: ldc_w 2120559475
      // 08b4: i2l
      // 08b5: ldc_w 1061497715
      // 08b8: i2l
      // 08b9: lxor
      // 08ba: l2i
      // 08bb: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 08be: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 08c1: bipush 46
      // 08c3: aaload
      // 08c4: bipush 32
      // 08c6: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08c9: ldc2_w -4977154124339844254
      // 08cc: lxor
      // 08cd: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 08d0: getstatic com/nnpg/aliceclient/access/b/kb.ae [Ljava/lang/String;
      // 08d3: bipush 38
      // 08d5: aaload
      // 08d6: bipush 32
      // 08d8: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 08db: ldc2_w 8772999329152576646
      // 08de: lxor
      // 08df: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 08e2: invokestatic com/nnpg/aliceclient/access/b/jA.d (FDD)Ljava/lang/Float;
      // 08e5: pop
      // 08e6: return
      // 08e7: nop
      // 08e8: ldc_w 1758015320
      // 08eb: i2l
      // 08ec: ldc_w 1758015321
      // 08ef: i2l
      // 08f0: lxor
      // 08f1: l2i
      // 08f2: ldc2_w 254199119
      // 08f5: l2i
      // 08f6: ldc_w -254199120
      // 08f9: ixor
      // 08fa: invokestatic com/nnpg/aliceclient/access/b/ey.w (II)I
      // 08fd: pop
      // 08fe: ldc2_w 1386110549
      // 0901: l2i
      // 0902: ldc_w -1827965416
      // 0905: ixor
      // 0906: istore 19
      // 0908: iload 19
      // 090a: ldc2_w -1827198019
      // 090d: l2i
      // 090e: ldc_w -781994603
      // 0911: ixor
      // 0912: invokestatic com/nnpg/aliceclient/access/b/aa.eN (II)I
      // 0915: istore 19
      // 0917: goto 0658
      // 091a: pop
      // 091b: ldc_w 1925401227
      // 091e: i2l
      // 091f: ldc_w 1925401226
      // 0922: i2l
      // 0923: lxor
      // 0924: l2i
      // 0925: ldc_w -1068602785
      // 0928: i2l
      // 0929: ldc_w -1068602786
      // 092c: i2l
      // 092d: lxor
      // 092e: l2i
      // 092f: ldc_w -1101764708
      // 0932: i2l
      // 0933: ldc_w -1101764708
      // 0936: i2l
      // 0937: lxor
      // 0938: l2i
      // 0939: ldc2_w 1616509767
      // 093c: l2i
      // 093d: ldc_w 1616509767
      // 0940: ixor
      // 0941: ldc_w -677568047
      // 0944: i2l
      // 0945: ldc_w -677568048
      // 0948: i2l
      // 0949: lxor
      // 094a: l2i
      // 094b: bipush 0
      // 094c: ldc_w 848683268
      // 094f: i2l
      // 0950: ldc_w 848683269
      // 0953: i2l
      // 0954: lxor
      // 0955: l2i
      // 0956: invokestatic com/nnpg/aliceclient/access/b/gt.e (ZZZZZZZ)Ljava/lang/Boolean;
      // 0959: pop
      // 095a: ldc_w 1204670804
      // 095d: i2l
      // 095e: ldc_w -120729260
      // 0961: i2l
      // 0962: lxor
      // 0963: l2i
      // 0964: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0967: ldc_w -0.5
      // 096a: ldc2_w 121525293
      // 096d: l2i
      // 096e: ldc_w 121525292
      // 0971: ixor
      // 0972: invokestatic com/nnpg/aliceclient/access/b/dt.i (FFZ)V
      // 0975: return
      // 0976: ldc2_w -5608754
      // 0979: l2i
      // 097a: ldc_w -5608764
      // 097d: ixor
      // 097e: ldc_w 1871015119
      // 0981: i2l
      // 0982: ldc_w 1871015119
      // 0985: i2l
      // 0986: lxor
      // 0987: l2i
      // 0988: invokestatic com/nnpg/aliceclient/access/b/jT.h (II)I
      // 098b: pop
      // 098c: ldc_w 685976309
      // 098f: i2l
      // 0990: ldc_w 685976308
      // 0993: i2l
      // 0994: lxor
      // 0995: l2i
      // 0996: ldc_w 828727666
      // 0999: i2l
      // 099a: ldc_w 828727666
      // 099d: i2l
      // 099e: lxor
      // 099f: l2i
      // 09a0: ldc2_w 1352536746
      // 09a3: l2i
      // 09a4: ldc_w 1352536751
      // 09a7: ixor
      // 09a8: ldc_w 1091582772
      // 09ab: i2l
      // 09ac: ldc_w 1091582773
      // 09af: i2l
      // 09b0: lxor
      // 09b1: l2i
      // 09b2: ldc2_w -51452538
      // 09b5: l2i
      // 09b6: ldc_w -51452540
      // 09b9: ixor
      // 09ba: ldc_w 1315743818
      // 09bd: i2l
      // 09be: ldc_w 1315743819
      // 09c1: i2l
      // 09c2: lxor
      // 09c3: l2i
      // 09c4: ldc_w -1701244158
      // 09c7: i2l
      // 09c8: ldc_w -1701244155
      // 09cb: i2l
      // 09cc: lxor
      // 09cd: l2i
      // 09ce: bipush 0
      // 09cf: invokestatic com/nnpg/aliceclient/access/b/p.i (ZIIIIIII)Ljava/lang/Boolean;
      // 09d2: pop
      // 09d3: return
      // 09d4: nop
      // 09d5: ldc_w 1853283317
      // 09d8: i2l
      // 09d9: ldc_w 1853283313
      // 09dc: i2l
      // 09dd: lxor
      // 09de: l2i
      // 09df: bipush 100
      // 09e1: ldc_w 1819714330
      // 09e4: i2l
      // 09e5: ldc_w -1819714331
      // 09e8: i2l
      // 09e9: lxor
      // 09ea: l2i
      // 09eb: invokestatic com/nnpg/aliceclient/access/b/uC.b (III)Z
      // 09ee: pop
      // 09ef: ldc_w -308742644
      // 09f2: i2l
      // 09f3: ldc_w -384034656
      // 09f6: i2l
      // 09f7: lxor
      // 09f8: l2i
      // 09f9: istore 19
      // 09fb: iload 19
      // 09fd: ldc2_w -496141556
      // 0a00: l2i
      // 0a01: ldc_w 1897323197
      // 0a04: ixor
      // 0a05: invokestatic com/nnpg/aliceclient/access/b/aa.eP (II)I
      // 0a08: istore 19
      // 0a0a: goto 06cc
      // 0a0d: nop
      // 0a0e: aconst_null
      // 0a0f: athrow
      // 0a10: nop
      // 0a11: ldc2_w 1129245326
      // 0a14: l2i
      // 0a15: ldc_w 1129245326
      // 0a18: ixor
      // 0a19: ldc_w -261870947
      // 0a1c: i2l
      // 0a1d: ldc_w -261870948
      // 0a20: i2l
      // 0a21: lxor
      // 0a22: l2i
      // 0a23: ldc2_w 120243651
      // 0a26: l2i
      // 0a27: ldc_w 120243683
      // 0a2a: ixor
      // 0a2b: bipush -1
      // 0a2c: ldc_w 1845981751
      // 0a2f: i2l
      // 0a30: ldc_w 1845981751
      // 0a33: i2l
      // 0a34: lxor
      // 0a35: l2i
      // 0a36: ldc2_w -998381167
      // 0a39: l2i
      // 0a3a: ldc_w -998381167
      // 0a3d: ixor
      // 0a3e: ldc_w 1487143385
      // 0a41: i2l
      // 0a42: ldc_w 1487143385
      // 0a45: i2l
      // 0a46: lxor
      // 0a47: l2i
      // 0a48: ldc_w 224900471
      // 0a4b: i2l
      // 0a4c: ldc_w 224900767
      // 0a4f: i2l
      // 0a50: lxor
      // 0a51: l2i
      // 0a52: ldc_w -2006228402
      // 0a55: i2l
      // 0a56: ldc_w -2006228409
      // 0a59: i2l
      // 0a5a: lxor
      // 0a5b: l2i
      // 0a5c: ldc_w -1553195330
      // 0a5f: i2l
      // 0a60: ldc_w -1553195330
      // 0a63: i2l
      // 0a64: lxor
      // 0a65: l2i
      // 0a66: ldc_w 1377833409
      // 0a69: i2l
      // 0a6a: ldc_w 1377833381
      // 0a6d: i2l
      // 0a6e: lxor
      // 0a6f: l2i
      // 0a70: ldc2_w 1289607451
      // 0a73: l2i
      // 0a74: ldc_w 1289607435
      // 0a77: ixor
      // 0a78: ldc_w -2037936917
      // 0a7b: i2l
      // 0a7c: ldc_w -2037936917
      // 0a7f: i2l
      // 0a80: lxor
      // 0a81: l2i
      // 0a82: invokestatic com/nnpg/aliceclient/access/b/tm.q (ZIIIIZIIIZIII)Z
      // 0a85: pop
      // 0a86: ldc2_w 1727402693
      // 0a89: l2i
      // 0a8a: ldc_w 1727402703
      // 0a8d: ixor
      // 0a8e: ldc2_w 147637414
      // 0a91: l2i
      // 0a92: ldc_w 147637414
      // 0a95: ixor
      // 0a96: ldc_w -105321211
      // 0a99: i2l
      // 0a9a: ldc_w -105321201
      // 0a9d: i2l
      // 0a9e: lxor
      // 0a9f: l2i
      // 0aa0: ldc2_w 2112260482
      // 0aa3: l2i
      // 0aa4: ldc_w 2112260482
      // 0aa7: ixor
      // 0aa8: invokestatic com/nnpg/aliceclient/access/b/fg.u (IIII)I
      // 0aab: pop
      // 0aac: ldc_w -1178246295
      // 0aaf: i2l
      // 0ab0: ldc_w 586374045
      // 0ab3: i2l
      // 0ab4: lxor
      // 0ab5: l2i
      // 0ab6: istore 19
      // 0ab8: iload 19
      // 0aba: ldc2_w 1118288334
      // 0abd: l2i
      // 0abe: ldc_w -546168234
      // 0ac1: ixor
      // 0ac2: invokestatic com/nnpg/aliceclient/access/b/aa.eQ (II)I
      // 0ac5: istore 19
      // 0ac7: goto 0704
      // 0aca: pop
      // 0acb: pop
      // 0acc: pop
      // 0acd: pop
      // 0ace: pop
      // 0acf: pop
      // 0ad0: return
      // 0ad1: nop
      // 0ad2: ldc_w -1480384675
      // 0ad5: i2l
      // 0ad6: ldc_w 1480384674
      // 0ad9: i2l
      // 0ada: lxor
      // 0adb: l2i
      // 0adc: invokestatic com/nnpg/aliceclient/access/b/rp.o (I)Z
      // 0adf: pop
      // 0ae0: ldc_w 88588470
      // 0ae3: istore 19
      // 0ae5: iload 19
      // 0ae7: ldc_w -536852686
      // 0aea: i2l
      // 0aeb: ldc_w -1948167330
      // 0aee: i2l
      // 0aef: lxor
      // 0af0: l2i
      // 0af1: invokestatic com/nnpg/aliceclient/access/b/aa.eR (II)I
      // 0af4: istore 19
      // 0af6: goto 0738
      // 0af9: nop
      // 0afa: pop
      // 0afb: aconst_null
      // 0afc: athrow
      // 0afd: ldc2_w 1912305672
      // 0b00: l2i
      // 0b01: ldc_w -86259945
      // 0b04: ixor
      // 0b05: ldc2_w 260538107
      // 0b08: l2i
      // 0b09: ldc_w -472985085
      // 0b0c: ixor
      // 0b0d: ixor
      // 0b0e: ldc_w 124403643
      // 0b11: isub
      // 0b12: istore 19
      // 0b14: goto 0594
      // 0b17: ldc_w 410541039
      // 0b1a: i2l
      // 0b1b: ldc_w -493946507
      // 0b1e: i2l
      // 0b1f: lxor
      // 0b20: l2i
      // 0b21: ldc2_w 1537264392
      // 0b24: l2i
      // 0b25: ldc_w 702384289
      // 0b28: ixor
      // 0b29: imul
      // 0b2a: ldc_w 175256381
      // 0b2d: i2l
      // 0b2e: ldc_w 345728558
      // 0b31: i2l
      // 0b32: lxor
      // 0b33: l2i
      // 0b34: ixor
      // 0b35: ldc_w -72200644
      // 0b38: i2l
      // 0b39: ldc_w 1094377909
      // 0b3c: i2l
      // 0b3d: lxor
      // 0b3e: l2i
      // 0b3f: imul
      // 0b40: ldc_w -431222424
      // 0b43: ixor
      // 0b44: ldc_w 496154095
      // 0b47: i2l
      // 0b48: ldc_w 1638873768
      // 0b4b: i2l
      // 0b4c: lxor
      // 0b4d: l2i
      // 0b4e: ixor
      // 0b4f: istore 19
      // 0b51: goto 0594
      // 0b54: ldc_w -1493678324
      // 0b57: i2l
      // 0b58: ldc_w -159103807
      // 0b5b: i2l
      // 0b5c: lxor
      // 0b5d: l2i
      // 0b5e: ldc2_w -480236113
      // 0b61: l2i
      // 0b62: ldc_w -480236119
      // 0b65: ixor
      // 0b66: idiv
      // 0b67: ldc_w 695223555
      // 0b6a: i2l
      // 0b6b: ldc_w 1804017526
      // 0b6e: i2l
      // 0b6f: lxor
      // 0b70: l2i
      // 0b71: imul
      // 0b72: ldc2_w -73949074
      // 0b75: l2i
      // 0b76: ldc_w 1259825633
      // 0b79: ixor
      // 0b7a: ixor
      // 0b7b: istore 19
      // 0b7d: goto 05c0
      // 0b80: ldc2_w -121602807
      // 0b83: l2i
      // 0b84: ldc_w 2112582348
      // 0b87: ixor
      // 0b88: istore 19
      // 0b8a: iload 19
      // 0b8c: ldc_w -1711329318
      // 0b8f: invokestatic com/nnpg/aliceclient/access/b/aa.eS (II)I
      // 0b92: istore 19
      // 0b94: goto 0594
      // 0b97: ldc_w -1274282908
      // 0b9a: i2l
      // 0b9b: ldc_w 1516093741
      // 0b9e: i2l
      // 0b9f: lxor
      // 0ba0: l2i
      // 0ba1: istore 19
      // 0ba3: iload 19
      // 0ba5: ldc2_w -544329358
      // 0ba8: l2i
      // 0ba9: ldc_w 1639168591
      // 0bac: ixor
      // 0bad: invokestatic com/nnpg/aliceclient/access/b/aa.eT (II)I
      // 0bb0: istore 19
      // 0bb2: goto 0594
      // 0bb5: ldc2_w 1885111048
      // 0bb8: l2i
      // 0bb9: ldc_w 539001029
      // 0bbc: ixor
      // 0bbd: ldc_w 8090726
      // 0bc0: i2l
      // 0bc1: ldc_w 8090720
      // 0bc4: i2l
      // 0bc5: lxor
      // 0bc6: l2i
      // 0bc7: idiv
      // 0bc8: ldc_w 1123506805
      // 0bcb: imul
      // 0bcc: ldc2_w -640519431
      // 0bcf: l2i
      // 0bd0: ldc_w 1767029622
      // 0bd3: ixor
      // 0bd4: ixor
      // 0bd5: istore 19
      // 0bd7: goto 05c0
      // 0bda: ldc2_w -1354105983
      // 0bdd: l2i
      // 0bde: ldc_w -515246242
      // 0be1: ixor
      // 0be2: istore 19
      // 0be4: iload 19
      // 0be6: ldc_w 1159354923
      // 0be9: invokestatic com/nnpg/aliceclient/access/b/aa.eU (II)I
      // 0bec: istore 19
      // 0bee: goto 0594
      // 0bf1: ldc2_w -2133843399
      // 0bf4: l2i
      // 0bf5: ldc_w 580021369
      // 0bf8: ixor
      // 0bf9: ldc2_w 1783008168
      // 0bfc: l2i
      // 0bfd: ldc_w 1783008170
      // 0c00: ixor
      // 0c01: idiv
      // 0c02: ldc_w -1446005188
      // 0c05: i2l
      // 0c06: ldc_w 655377713
      // 0c09: i2l
      // 0c0a: lxor
      // 0c0b: l2i
      // 0c0c: ixor
      // 0c0d: istore 19
      // 0c0f: goto 0594
      // 0c12: ldc_w -1269172670
      // 0c15: i2l
      // 0c16: ldc_w -467274353
      // 0c19: i2l
      // 0c1a: lxor
      // 0c1b: l2i
      // 0c1c: istore 19
      // 0c1e: iload 19
      // 0c20: ldc_w -1655696349
      // 0c23: i2l
      // 0c24: ldc_w 783197802
      // 0c27: i2l
      // 0c28: lxor
      // 0c29: l2i
      // 0c2a: invokestatic com/nnpg/aliceclient/access/b/aa.eV (II)I
      // 0c2d: istore 19
      // 0c2f: goto 05c0
      // 0c32: ldc2_w 755856590
      // 0c35: l2i
      // 0c36: ldc_w 2104588035
      // 0c39: ixor
      // 0c3a: ldc2_w 2124669424
      // 0c3d: l2i
      // 0c3e: ldc_w 2124669430
      // 0c41: ixor
      // 0c42: idiv
      // 0c43: ldc2_w -1330120672
      // 0c46: l2i
      // 0c47: ldc_w -230645163
      // 0c4a: ixor
      // 0c4b: imul
      // 0c4c: ldc2_w -501750207
      // 0c4f: l2i
      // 0c50: ldc_w 1385639886
      // 0c53: ixor
      // 0c54: ixor
      // 0c55: istore 19
      // 0c57: goto 05c0
      // 0c5a: ldc2_w -145692400
      // 0c5d: l2i
      // 0c5e: ldc_w 1056255188
      // 0c61: ixor
      // 0c62: ldc2_w -779651071
      // 0c65: l2i
      // 0c66: ldc_w 1767025627
      // 0c69: ixor
      // 0c6a: ixor
      // 0c6b: ldc2_w 1345099530
      // 0c6e: l2i
      // 0c6f: ldc_w 17281155
      // 0c72: ixor
      // 0c73: imul
      // 0c74: ldc2_w -1088641005
      // 0c77: l2i
      // 0c78: ldc_w -1009007709
      // 0c7b: ixor
      // 0c7c: isub
      // 0c7d: ldc_w 1708414074
      // 0c80: i2l
      // 0c81: ldc_w 396496518
      // 0c84: i2l
      // 0c85: lxor
      // 0c86: l2i
      // 0c87: isub
      // 0c88: ldc_w 1736745194
      // 0c8b: isub
      // 0c8c: istore 19
      // 0c8e: goto 05d8
      // 0c91: ldc2_w 345055054
      // 0c94: l2i
      // 0c95: ldc_w 211649917
      // 0c98: ixor
      // 0c99: istore 19
      // 0c9b: iload 19
      // 0c9d: ldc_w -1188874135
      // 0ca0: i2l
      // 0ca1: ldc_w -1521718072
      // 0ca4: i2l
      // 0ca5: lxor
      // 0ca6: l2i
      // 0ca7: invokestatic com/nnpg/aliceclient/access/b/aa.eW (II)I
      // 0caa: istore 19
      // 0cac: goto 05d8
      // 0caf: ldc2_w 1742828124
      // 0cb2: l2i
      // 0cb3: ldc_w 1675267778
      // 0cb6: ixor
      // 0cb7: ldc2_w 2012096560
      // 0cba: l2i
      // 0cbb: ldc_w 1957314493
      // 0cbe: ixor
      // 0cbf: iadd
      // 0cc0: ldc_w 958177396
      // 0cc3: i2l
      // 0cc4: ldc_w -1882756139
      // 0cc7: i2l
      // 0cc8: lxor
      // 0cc9: l2i
      // 0cca: isub
      // 0ccb: ldc_w -556479663
      // 0cce: i2l
      // 0ccf: ldc_w -1368021366
      // 0cd2: i2l
      // 0cd3: lxor
      // 0cd4: l2i
      // 0cd5: imul
      // 0cd6: ldc_w -572609414
      // 0cd9: invokestatic java/lang/Math.max (II)I
      // 0cdc: ldc2_w 2061536968
      // 0cdf: l2i
      // 0ce0: ldc_w 846487228
      // 0ce3: ixor
      // 0ce4: ixor
      // 0ce5: istore 19
      // 0ce7: goto 05d8
      // 0cea: ldc2_w -661772079
      // 0ced: l2i
      // 0cee: ldc_w 1213656504
      // 0cf1: ixor
      // 0cf2: istore 19
      // 0cf4: iload 19
      // 0cf6: ldc_w 303682537
      // 0cf9: i2l
      // 0cfa: ldc_w -849218551
      // 0cfd: i2l
      // 0cfe: lxor
      // 0cff: l2i
      // 0d00: invokestatic com/nnpg/aliceclient/access/b/aa.eX (II)I
      // 0d03: istore 19
      // 0d05: goto 0604
      // 0d08: ldc_w 877207781
      // 0d0b: i2l
      // 0d0c: ldc_w -1028766746
      // 0d0f: i2l
      // 0d10: lxor
      // 0d11: l2i
      // 0d12: ldc_w 650982633
      // 0d15: i2l
      // 0d16: ldc_w 650982637
      // 0d19: i2l
      // 0d1a: lxor
      // 0d1b: l2i
      // 0d1c: idiv
      // 0d1d: ldc_w 411061405
      // 0d20: i2l
      // 0d21: ldc_w -1281884755
      // 0d24: i2l
      // 0d25: lxor
      // 0d26: l2i
      // 0d27: invokestatic java/lang/Math.max (II)I
      // 0d2a: ldc2_w -1470095248
      // 0d2d: l2i
      // 0d2e: ldc_w -1193391757
      // 0d31: ixor
      // 0d32: invokestatic java/lang/Math.max (II)I
      // 0d35: ldc_w -505087607
      // 0d38: iadd
      // 0d39: istore 19
      // 0d3b: goto 0604
      // 0d3e: ldc_w -1234764695
      // 0d41: i2l
      // 0d42: ldc_w 650000640
      // 0d45: i2l
      // 0d46: lxor
      // 0d47: l2i
      // 0d48: ldc_w 2105069248
      // 0d4b: i2l
      // 0d4c: ldc_w -687604650
      // 0d4f: i2l
      // 0d50: lxor
      // 0d51: l2i
      // 0d52: isub
      // 0d53: ldc2_w 2058161447
      // 0d56: l2i
      // 0d57: ldc_w 221262581
      // 0d5a: ixor
      // 0d5b: ixor
      // 0d5c: ldc2_w 1323849681
      // 0d5f: l2i
      // 0d60: ldc_w -772465242
      // 0d63: ixor
      // 0d64: isub
      // 0d65: istore 19
      // 0d67: goto 0604
      // 0d6a: ldc_w -1213432460
      // 0d6d: i2l
      // 0d6e: ldc_w 2114566320
      // 0d71: i2l
      // 0d72: lxor
      // 0d73: l2i
      // 0d74: istore 19
      // 0d76: iload 19
      // 0d78: ldc_w 506181283
      // 0d7b: invokestatic com/nnpg/aliceclient/access/b/aa.eY (II)I
      // 0d7e: istore 19
      // 0d80: goto 05d8
      // 0d83: ldc2_w -859268597
      // 0d86: l2i
      // 0d87: ldc_w 218534939
      // 0d8a: ixor
      // 0d8b: ldc2_w 1989627067
      // 0d8e: l2i
      // 0d8f: ldc_w -1512830846
      // 0d92: ixor
      // 0d93: isub
      // 0d94: ldc2_w -1595355341
      // 0d97: l2i
      // 0d98: ldc_w 419428780
      // 0d9b: ixor
      // 0d9c: iadd
      // 0d9d: istore 19
      // 0d9f: goto 05d8
      // 0da2: ldc_w -1581341364
      // 0da5: istore 19
      // 0da7: iload 19
      // 0da9: ldc_w -329756371
      // 0dac: invokestatic com/nnpg/aliceclient/access/b/aa.eZ (II)I
      // 0daf: istore 19
      // 0db1: goto 05d8
      // 0db4: ldc_w -1043460592
      // 0db7: ldc_w 1879560405
      // 0dba: i2l
      // 0dbb: ldc_w -1555786516
      // 0dbe: i2l
      // 0dbf: lxor
      // 0dc0: l2i
      // 0dc1: isub
      // 0dc2: ldc_w 430510696
      // 0dc5: i2l
      // 0dc6: ldc_w -1581374217
      // 0dc9: i2l
      // 0dca: lxor
      // 0dcb: l2i
      // 0dcc: iadd
      // 0dcd: istore 19
      // 0dcf: goto 05d8
      // 0dd2: ldc2_w 1293555962
      // 0dd5: l2i
      // 0dd6: ldc_w 1577224982
      // 0dd9: ixor
      // 0dda: istore 19
      // 0ddc: iload 19
      // 0dde: ldc_w 52044367
      // 0de1: i2l
      // 0de2: ldc_w -1571600007
      // 0de5: i2l
      // 0de6: lxor
      // 0de7: l2i
      // 0de8: invokestatic com/nnpg/aliceclient/access/b/aa.fa (II)I
      // 0deb: istore 19
      // 0ded: goto 05d8
      // 0df0: ldc_w 653072767
      // 0df3: i2l
      // 0df4: ldc_w 1492663681
      // 0df7: i2l
      // 0df8: lxor
      // 0df9: l2i
      // 0dfa: istore 19
      // 0dfc: iload 19
      // 0dfe: ldc_w -682314429
      // 0e01: i2l
      // 0e02: ldc_w -1388174626
      // 0e05: i2l
      // 0e06: lxor
      // 0e07: l2i
      // 0e08: invokestatic com/nnpg/aliceclient/access/b/aa.fb (II)I
      // 0e0b: istore 19
      // 0e0d: goto 0620
      // 0e10: ldc2_w -1006655756
      // 0e13: l2i
      // 0e14: ldc_w -1108704758
      // 0e17: ixor
      // 0e18: bipush 15
      // 0e1a: idiv
      // 0e1b: ldc_w 2046545926
      // 0e1e: i2l
      // 0e1f: ldc_w 2025563214
      // 0e22: i2l
      // 0e23: lxor
      // 0e24: l2i
      // 0e25: isub
      // 0e26: ldc2_w -895120557
      // 0e29: l2i
      // 0e2a: ldc_w -895120546
      // 0e2d: ixor
      // 0e2e: idiv
      // 0e2f: ldc2_w -749177549
      // 0e32: l2i
      // 0e33: ldc_w 1215496360
      // 0e36: ixor
      // 0e37: imul
      // 0e38: ldc2_w -359959070
      // 0e3b: l2i
      // 0e3c: ldc_w -2032783167
      // 0e3f: ixor
      // 0e40: ixor
      // 0e41: istore 19
      // 0e43: goto 0620
      // 0e46: ldc_w -1600176503
      // 0e49: ldc_w 62454041
      // 0e4c: imul
      // 0e4d: ldc_w -462253615
      // 0e50: isub
      // 0e51: ldc_w -1842936552
      // 0e54: i2l
      // 0e55: ldc_w 1580511148
      // 0e58: i2l
      // 0e59: lxor
      // 0e5a: l2i
      // 0e5b: isub
      // 0e5c: istore 19
      // 0e5e: goto 0638
      // 0e61: ldc_w -2105682274
      // 0e64: i2l
      // 0e65: ldc_w -687974621
      // 0e68: i2l
      // 0e69: lxor
      // 0e6a: l2i
      // 0e6b: ldc2_w -1803872673
      // 0e6e: l2i
      // 0e6f: ldc_w -1892902160
      // 0e72: ixor
      // 0e73: imul
      // 0e74: ldc2_w -651089744
      // 0e77: l2i
      // 0e78: ldc_w -1370912303
      // 0e7b: ixor
      // 0e7c: iadd
      // 0e7d: ldc2_w -1344824015
      // 0e80: l2i
      // 0e81: ldc_w -1344824013
      // 0e84: ixor
      // 0e85: idiv
      // 0e86: ldc_w 1988736369
      // 0e89: i2l
      // 0e8a: ldc_w 1366715289
      // 0e8d: i2l
      // 0e8e: lxor
      // 0e8f: l2i
      // 0e90: iadd
      // 0e91: ldc_w 2112161657
      // 0e94: i2l
      // 0e95: ldc_w 1290726737
      // 0e98: i2l
      // 0e99: lxor
      // 0e9a: l2i
      // 0e9b: iadd
      // 0e9c: istore 19
      // 0e9e: goto 0638
      // 0ea1: ldc_w 184148131
      // 0ea4: i2l
      // 0ea5: ldc_w 541668794
      // 0ea8: i2l
      // 0ea9: lxor
      // 0eaa: l2i
      // 0eab: ldc2_w -1500112754
      // 0eae: l2i
      // 0eaf: ldc_w 735475072
      // 0eb2: ixor
      // 0eb3: isub
      // 0eb4: ldc2_w -776208774
      // 0eb7: l2i
      // 0eb8: ldc_w -56248748
      // 0ebb: ixor
      // 0ebc: isub
      // 0ebd: istore 19
      // 0ebf: goto 0638
      // 0ec2: ldc_w -1600176503
      // 0ec5: ldc_w 1614368577
      // 0ec8: i2l
      // 0ec9: ldc_w 1669445208
      // 0ecc: i2l
      // 0ecd: lxor
      // 0ece: l2i
      // 0ecf: imul
      // 0ed0: ldc_w -773890317
      // 0ed3: i2l
      // 0ed4: ldc_w 900583202
      // 0ed7: i2l
      // 0ed8: lxor
      // 0ed9: l2i
      // 0eda: isub
      // 0edb: ldc_w -1959412884
      // 0ede: i2l
      // 0edf: ldc_w 1193677272
      // 0ee2: i2l
      // 0ee3: lxor
      // 0ee4: l2i
      // 0ee5: isub
      // 0ee6: istore 19
      // 0ee8: goto 0638
      // 0eeb: ldc2_w -193280122
      // 0eee: l2i
      // 0eef: ldc_w -180748823
      // 0ef2: ixor
      // 0ef3: istore 19
      // 0ef5: iload 19
      // 0ef7: ldc_w -2108387528
      // 0efa: i2l
      // 0efb: ldc_w 546745751
      // 0efe: i2l
      // 0eff: lxor
      // 0f00: l2i
      // 0f01: invokestatic com/nnpg/aliceclient/access/b/aa.fc (II)I
      // 0f04: istore 19
      // 0f06: goto 0658
      // 0f09: ldc_w 354003365
      // 0f0c: i2l
      // 0f0d: ldc_w 1068072124
      // 0f10: i2l
      // 0f11: lxor
      // 0f12: l2i
      // 0f13: ldc_w -630780774
      // 0f16: i2l
      // 0f17: ldc_w 1462198676
      // 0f1a: i2l
      // 0f1b: lxor
      // 0f1c: l2i
      // 0f1d: isub
      // 0f1e: ldc_w -1031062492
      // 0f21: i2l
      // 0f22: ldc_w -275418102
      // 0f25: i2l
      // 0f26: lxor
      // 0f27: l2i
      // 0f28: isub
      // 0f29: istore 19
      // 0f2b: goto 0638
      // 0f2e: ldc2_w 143101685
      // 0f31: l2i
      // 0f32: ldc_w -686781011
      // 0f35: ixor
      // 0f36: istore 19
      // 0f38: iload 19
      // 0f3a: ldc_w 864368387
      // 0f3d: i2l
      // 0f3e: ldc_w 769544783
      // 0f41: i2l
      // 0f42: lxor
      // 0f43: l2i
      // 0f44: invokestatic com/nnpg/aliceclient/access/b/aa.fd (II)I
      // 0f47: istore 19
      // 0f49: goto 0658
      // 0f4c: ldc2_w 1170917033
      // 0f4f: l2i
      // 0f50: ldc_w 136135739
      // 0f53: ixor
      // 0f54: istore 19
      // 0f56: iload 19
      // 0f58: ldc_w 830419301
      // 0f5b: i2l
      // 0f5c: ldc_w -920369329
      // 0f5f: i2l
      // 0f60: lxor
      // 0f61: l2i
      // 0f62: invokestatic com/nnpg/aliceclient/access/b/aa.fe (II)I
      // 0f65: istore 19
      // 0f67: goto 0674
      // 0f6a: ldc_w 82195028
      // 0f6d: i2l
      // 0f6e: ldc_w -1235295485
      // 0f71: i2l
      // 0f72: lxor
      // 0f73: l2i
      // 0f74: ldc_w -187978246
      // 0f77: i2l
      // 0f78: ldc_w 996074307
      // 0f7b: i2l
      // 0f7c: lxor
      // 0f7d: l2i
      // 0f7e: iadd
      // 0f7f: ldc_w -862567880
      // 0f82: i2l
      // 0f83: ldc_w -862567881
      // 0f86: i2l
      // 0f87: lxor
      // 0f88: l2i
      // 0f89: idiv
      // 0f8a: ldc2_w -1789201493
      // 0f8d: l2i
      // 0f8e: ldc_w 783703521
      // 0f91: ixor
      // 0f92: iadd
      // 0f93: ldc2_w -1146976285
      // 0f96: l2i
      // 0f97: ldc_w -1146976282
      // 0f9a: ixor
      // 0f9b: idiv
      // 0f9c: ldc_w -1629402760
      // 0f9f: i2l
      // 0fa0: ldc_w -87699238
      // 0fa3: i2l
      // 0fa4: lxor
      // 0fa5: l2i
      // 0fa6: iadd
      // 0fa7: istore 19
      // 0fa9: goto 0674
      // 0fac: ldc_w -1339882914
      // 0faf: i2l
      // 0fb0: ldc_w -1072268426
      // 0fb3: i2l
      // 0fb4: lxor
      // 0fb5: l2i
      // 0fb6: istore 19
      // 0fb8: iload 19
      // 0fba: ldc_w -272427147
      // 0fbd: i2l
      // 0fbe: ldc_w 119998510
      // 0fc1: i2l
      // 0fc2: lxor
      // 0fc3: l2i
      // 0fc4: invokestatic com/nnpg/aliceclient/access/b/aa.ff (II)I
      // 0fc7: istore 19
      // 0fc9: goto 0690
      // 0fcc: ldc_w 458939384
      // 0fcf: i2l
      // 0fd0: ldc_w 1802478288
      // 0fd3: i2l
      // 0fd4: lxor
      // 0fd5: l2i
      // 0fd6: istore 19
      // 0fd8: iload 19
      // 0fda: ldc_w 1532750527
      // 0fdd: i2l
      // 0fde: ldc_w 276330795
      // 0fe1: i2l
      // 0fe2: lxor
      // 0fe3: l2i
      // 0fe4: invokestatic com/nnpg/aliceclient/access/b/aa.fg (II)I
      // 0fe7: istore 19
      // 0fe9: goto 0690
      // 0fec: ldc2_w -781227004
      // 0fef: l2i
      // 0ff0: ldc_w -1551169103
      // 0ff3: ixor
      // 0ff4: istore 19
      // 0ff6: iload 19
      // 0ff8: ldc2_w -1408753937
      // 0ffb: l2i
      // 0ffc: ldc_w -347432618
      // 0fff: ixor
      // 1000: invokestatic com/nnpg/aliceclient/access/b/aa.fh (II)I
      // 1003: istore 19
      // 1005: goto 06a8
      // 1008: ldc_w -1400542322
      // 100b: i2l
      // 100c: ldc_w -1255291440
      // 100f: i2l
      // 1010: lxor
      // 1011: l2i
      // 1012: ldc_w -1989795254
      // 1015: i2l
      // 1016: ldc_w 1119245267
      // 1019: i2l
      // 101a: lxor
      // 101b: l2i
      // 101c: iadd
      // 101d: ldc_w 1550527719
      // 1020: i2l
      // 1021: ldc_w -718434173
      // 1024: i2l
      // 1025: lxor
      // 1026: l2i
      // 1027: invokestatic java/lang/Math.max (II)I
      // 102a: ldc_w -1912659818
      // 102d: i2l
      // 102e: ldc_w -1912659815
      // 1031: i2l
      // 1032: lxor
      // 1033: l2i
      // 1034: idiv
      // 1035: ldc_w 203524814
      // 1038: i2l
      // 1039: ldc_w -1765512214
      // 103c: i2l
      // 103d: lxor
      // 103e: l2i
      // 103f: isub
      // 1040: ldc_w -2089253200
      // 1043: i2l
      // 1044: ldc_w -1775494108
      // 1047: i2l
      // 1048: lxor
      // 1049: l2i
      // 104a: ixor
      // 104b: istore 19
      // 104d: goto 06a8
      // 1050: ldc2_w 12059971
      // 1053: l2i
      // 1054: ldc_w 104913939
      // 1057: ixor
      // 1058: ldc2_w -1588117508
      // 105b: l2i
      // 105c: ldc_w -560291795
      // 105f: ixor
      // 1060: ixor
      // 1061: ldc2_w -1762320649
      // 1064: l2i
      // 1065: ldc_w 1035538016
      // 1068: ixor
      // 1069: iadd
      // 106a: ldc_w 1851249669
      // 106d: i2l
      // 106e: ldc_w -250461312
      // 1071: i2l
      // 1072: lxor
      // 1073: l2i
      // 1074: ixor
      // 1075: istore 19
      // 1077: goto 06cc
      // 107a: ldc_w -1599512346
      // 107d: i2l
      // 107e: ldc_w -445615314
      // 1081: i2l
      // 1082: lxor
      // 1083: l2i
      // 1084: istore 19
      // 1086: iload 19
      // 1088: ldc_w 1512491514
      // 108b: i2l
      // 108c: ldc_w 265592884
      // 108f: i2l
      // 1090: lxor
      // 1091: l2i
      // 1092: invokestatic com/nnpg/aliceclient/access/b/aa.fi (II)I
      // 1095: istore 19
      // 1097: goto 06a8
      // 109a: ldc2_w -839148423
      // 109d: l2i
      // 109e: ldc_w -621585255
      // 10a1: ixor
      // 10a2: ldc2_w -1110502611
      // 10a5: l2i
      // 10a6: ldc_w -881710461
      // 10a9: ixor
      // 10aa: invokestatic java/lang/Math.max (II)I
      // 10ad: ldc2_w -182001407
      // 10b0: l2i
      // 10b1: ldc_w -182001398
      // 10b4: ixor
      // 10b5: idiv
      // 10b6: ldc_w 1535420566
      // 10b9: i2l
      // 10ba: ldc_w 659436823
      // 10bd: i2l
      // 10be: lxor
      // 10bf: l2i
      // 10c0: ixor
      // 10c1: istore 19
      // 10c3: goto 06a8
      // 10c6: ldc_w 116971856
      // 10c9: ldc_w 2144182225
      // 10cc: ixor
      // 10cd: ldc2_w -776188424
      // 10d0: l2i
      // 10d1: ldc_w 2062572911
      // 10d4: ixor
      // 10d5: iadd
      // 10d6: ldc_w -1622829179
      // 10d9: ixor
      // 10da: istore 19
      // 10dc: goto 06cc
      // 10df: ldc2_w 1057901948
      // 10e2: l2i
      // 10e3: ldc_w 972461100
      // 10e6: ixor
      // 10e7: ldc_w -1876076718
      // 10ea: i2l
      // 10eb: ldc_w -270481277
      // 10ee: i2l
      // 10ef: lxor
      // 10f0: l2i
      // 10f1: ixor
      // 10f2: ldc_w 194750884
      // 10f5: i2l
      // 10f6: ldc_w -1596475085
      // 10f9: i2l
      // 10fa: lxor
      // 10fb: l2i
      // 10fc: iadd
      // 10fd: ldc2_w 1819107767
      // 1100: l2i
      // 1101: ldc_w -215419342
      // 1104: ixor
      // 1105: ixor
      // 1106: istore 19
      // 1108: goto 06cc
      // 110b: ldc_w 200239083
      // 110e: i2l
      // 110f: ldc_w -1447672514
      // 1112: i2l
      // 1113: lxor
      // 1114: l2i
      // 1115: istore 19
      // 1117: iload 19
      // 1119: ldc2_w -87923824
      // 111c: l2i
      // 111d: ldc_w -559936415
      // 1120: ixor
      // 1121: invokestatic com/nnpg/aliceclient/access/b/aa.fj (II)I
      // 1124: istore 19
      // 1126: goto 06e4
      // 1129: ldc2_w -1847737897
      // 112c: l2i
      // 112d: ldc_w -397139018
      // 1130: ixor
      // 1131: ldc2_w -1481787364
      // 1134: l2i
      // 1135: ldc_w -17704995
      // 1138: ixor
      // 1139: imul
      // 113a: ldc2_w 887815770
      // 113d: l2i
      // 113e: ldc_w 887815764
      // 1141: ixor
      // 1142: idiv
      // 1143: ldc2_w 1083772885
      // 1146: l2i
      // 1147: ldc_w 1083772889
      // 114a: ixor
      // 114b: idiv
      // 114c: ldc_w -122616951
      // 114f: imul
      // 1150: ldc_w 1940219058
      // 1153: i2l
      // 1154: ldc_w -1859141317
      // 1157: i2l
      // 1158: lxor
      // 1159: l2i
      // 115a: ixor
      // 115b: istore 19
      // 115d: goto 06e4
      // 1160: ldc2_w -2028711487
      // 1163: l2i
      // 1164: ldc_w -383660702
      // 1167: ixor
      // 1168: istore 19
      // 116a: iload 19
      // 116c: ldc2_w 230328591
      // 116f: l2i
      // 1170: ldc_w -875884500
      // 1173: ixor
      // 1174: invokestatic com/nnpg/aliceclient/access/b/aa.fk (II)I
      // 1177: istore 19
      // 1179: goto 06e4
      // 117c: ldc_w 671514535
      // 117f: i2l
      // 1180: ldc_w 1177805572
      // 1183: i2l
      // 1184: lxor
      // 1185: l2i
      // 1186: ldc2_w 1734476492
      // 1189: l2i
      // 118a: ldc_w -1945693804
      // 118d: ixor
      // 118e: isub
      // 118f: ldc_w 799153434
      // 1192: i2l
      // 1193: ldc_w -2125505215
      // 1196: i2l
      // 1197: lxor
      // 1198: l2i
      // 1199: ixor
      // 119a: istore 19
      // 119c: goto 06e4
      // 119f: ldc2_w -640995823
      // 11a2: l2i
      // 11a3: ldc_w -982774643
      // 11a6: ixor
      // 11a7: ldc2_w -1057390462
      // 11aa: l2i
      // 11ab: ldc_w 1813758166
      // 11ae: ixor
      // 11af: invokestatic java/lang/Math.max (II)I
      // 11b2: ldc2_w -254560919
      // 11b5: l2i
      // 11b6: ldc_w -254560918
      // 11b9: ixor
      // 11ba: idiv
      // 11bb: ldc2_w -2106179404
      // 11be: l2i
      // 11bf: ldc_w 95986800
      // 11c2: ixor
      // 11c3: invokestatic java/lang/Math.max (II)I
      // 11c6: ldc_w 762875414
      // 11c9: i2l
      // 11ca: ldc_w -1845329193
      // 11cd: i2l
      // 11ce: lxor
      // 11cf: l2i
      // 11d0: isub
      // 11d1: ldc2_w -1822365764
      // 11d4: l2i
      // 11d5: ldc_w 466897404
      // 11d8: ixor
      // 11d9: iadd
      // 11da: istore 19
      // 11dc: goto 0704
      // 11df: ldc_w 574889139
      // 11e2: istore 19
      // 11e4: iload 19
      // 11e6: ldc2_w -2055274282
      // 11e9: l2i
      // 11ea: ldc_w -1090621635
      // 11ed: ixor
      // 11ee: invokestatic com/nnpg/aliceclient/access/b/aa.fl (II)I
      // 11f1: istore 19
      // 11f3: goto 0704
      // 11f6: ldc2_w 755317285
      // 11f9: l2i
      // 11fa: ldc_w 523657401
      // 11fd: ixor
      // 11fe: ldc_w -341614784
      // 1201: iadd
      // 1202: ldc_w 1880461920
      // 1205: i2l
      // 1206: ldc_w 1324243602
      // 1209: i2l
      // 120a: lxor
      // 120b: l2i
      // 120c: ixor
      // 120d: istore 19
      // 120f: goto 0720
      // 1212: ldc2_w -1176817879
      // 1215: l2i
      // 1216: ldc_w -1947699787
      // 1219: ixor
      // 121a: istore 19
      // 121c: iload 19
      // 121e: ldc2_w -790389344
      // 1221: l2i
      // 1222: ldc_w 977162407
      // 1225: ixor
      // 1226: invokestatic com/nnpg/aliceclient/access/b/aa.fm (II)I
      // 1229: istore 19
      // 122b: goto 0720
      // 122e: ldc_w 21183087
      // 1231: istore 19
      // 1233: iload 19
      // 1235: ldc_w -182319079
      // 1238: i2l
      // 1239: ldc_w -198712566
      // 123c: i2l
      // 123d: lxor
      // 123e: l2i
      // 123f: invokestatic com/nnpg/aliceclient/access/b/aa.fn (II)I
      // 1242: istore 19
      // 1244: goto 0658
      // 1247: ldc_w -1612859890
      // 124a: i2l
      // 124b: ldc_w 1924582942
      // 124e: i2l
      // 124f: lxor
      // 1250: l2i
      // 1251: ldc_w 1086377789
      // 1254: i2l
      // 1255: ldc_w 746702970
      // 1258: i2l
      // 1259: lxor
      // 125a: l2i
      // 125b: isub
      // 125c: ldc_w -1835799556
      // 125f: i2l
      // 1260: ldc_w 86010237
      // 1263: i2l
      // 1264: lxor
      // 1265: l2i
      // 1266: isub
      // 1267: istore 19
      // 1269: goto 0738
      // 126c: ldc2_w 494845724
      // 126f: l2i
      // 1270: ldc_w -845134844
      // 1273: ixor
      // 1274: ldc_w 2100924619
      // 1277: i2l
      // 1278: ldc_w 2100924613
      // 127b: i2l
      // 127c: lxor
      // 127d: l2i
      // 127e: idiv
      // 127f: ldc_w -1047634767
      // 1282: i2l
      // 1283: ldc_w -1728935306
      // 1286: i2l
      // 1287: lxor
      // 1288: l2i
      // 1289: imul
      // 128a: ldc_w 1423303485
      // 128d: iadd
      // 128e: istore 19
      // 1290: goto 0738
      // 1293: ldc_w -780580467
      // 1296: i2l
      // 1297: ldc_w 385741950
      // 129a: i2l
      // 129b: lxor
      // 129c: l2i
      // 129d: istore 19
      // 129f: iload 19
      // 12a1: ldc_w 1137433380
      // 12a4: invokestatic com/nnpg/aliceclient/access/b/aa.fo (II)I
      // 12a7: istore 19
      // 12a9: goto 0738
      // 12ac: ldc2_w 597920342
      // 12af: l2i
      // 12b0: ldc_w -607517991
      // 12b3: ixor
      // 12b4: ldc_w -1901902623
      // 12b7: i2l
      // 12b8: ldc_w 337060386
      // 12bb: i2l
      // 12bc: lxor
      // 12bd: l2i
      // 12be: imul
      // 12bf: ldc2_w 751573498
      // 12c2: l2i
      // 12c3: ldc_w 487199057
      // 12c6: ixor
      // 12c7: imul
      // 12c8: ldc2_w -1802059502
      // 12cb: l2i
      // 12cc: ldc_w 278500412
      // 12cf: ixor
      // 12d0: ixor
      // 12d1: istore 19
      // 12d3: goto 0758
      // 12d6: ldc_w -1015245851
      // 12d9: i2l
      // 12da: ldc_w -1614268491
      // 12dd: i2l
      // 12de: lxor
      // 12df: l2i
      // 12e0: ldc_w 658251569
      // 12e3: i2l
      // 12e4: ldc_w -929565523
      // 12e7: i2l
      // 12e8: lxor
      // 12e9: l2i
      // 12ea: isub
      // 12eb: ldc2_w 1046413654
      // 12ee: l2i
      // 12ef: ldc_w 704644495
      // 12f2: ixor
      // 12f3: isub
      // 12f4: ldc_w -706343403
      // 12f7: i2l
      // 12f8: ldc_w 1497612395
      // 12fb: i2l
      // 12fc: lxor
      // 12fd: l2i
      // 12fe: isub
      // 12ff: istore 19
      // 1301: goto 0758
      // 1304: ldc2_w 279069612
      // 1307: l2i
      // 1308: ldc_w 1008338909
      // 130b: ixor
      // 130c: ldc_w -417440881
      // 130f: i2l
      // 1310: ldc_w -1912094768
      // 1313: i2l
      // 1314: lxor
      // 1315: l2i
      // 1316: iadd
      // 1317: ldc_w 2141213201
      // 131a: invokestatic java/lang/Math.max (II)I
      // 131d: ldc2_w 870702877
      // 1320: l2i
      // 1321: ldc_w -2142869421
      // 1324: ixor
      // 1325: ixor
      // 1326: istore 19
      // 1328: goto 0758
      // 132b: ldc_w -119130237
      // 132e: i2l
      // 132f: ldc_w -846088384
      // 1332: i2l
      // 1333: lxor
      // 1334: l2i
      // 1335: istore 19
      // 1337: iload 19
      // 1339: ldc2_w -1374624189
      // 133c: l2i
      // 133d: ldc_w 1254658570
      // 1340: ixor
      // 1341: invokestatic com/nnpg/aliceclient/access/b/aa.fp (II)I
      // 1344: istore 19
      // 1346: goto 077c
      // 1349: ldc_w 722538183
      // 134c: i2l
      // 134d: ldc_w -383437000
      // 1350: i2l
      // 1351: lxor
      // 1352: l2i
      // 1353: ldc_w -1027818639
      // 1356: i2l
      // 1357: ldc_w -1027818655
      // 135a: i2l
      // 135b: lxor
      // 135c: l2i
      // 135d: idiv
      // 135e: ldc2_w 76207933
      // 1361: l2i
      // 1362: ldc_w 1521254882
      // 1365: ixor
      // 1366: iadd
      // 1367: ldc_w -1287024933
      // 136a: invokestatic java/lang/Math.max (II)I
      // 136d: ldc_w -780894559
      // 1370: i2l
      // 1371: ldc_w -2117232576
      // 1374: i2l
      // 1375: lxor
      // 1376: l2i
      // 1377: isub
      // 1378: istore 19
      // 137a: goto 077c
      // 137d: ldc2_w -2098978654
      // 1380: l2i
      // 1381: ldc_w -1117539391
      // 1384: ixor
      // 1385: istore 19
      // 1387: iload 19
      // 1389: ldc2_w -482294353
      // 138c: l2i
      // 138d: ldc_w 1142111729
      // 1390: ixor
      // 1391: invokestatic com/nnpg/aliceclient/access/b/aa.fq (II)I
      // 1394: istore 19
      // 1396: goto 077c
      // 1399: ldc2_w -232138628
      // 139c: l2i
      // 139d: ldc_w -1143897086
      // 13a0: ixor
      // 13a1: istore 19
      // 13a3: iload 19
      // 13a5: ldc_w 124989376
      // 13a8: i2l
      // 13a9: ldc_w -781183885
      // 13ac: i2l
      // 13ad: lxor
      // 13ae: l2i
      // 13af: invokestatic com/nnpg/aliceclient/access/b/aa.fr (II)I
      // 13b2: istore 19
      // 13b4: goto 077c
      // 13b7: ldc_w 712812115
      // 13ba: ldc2_w -15632220
      // 13bd: l2i
      // 13be: ldc_w -15632218
      // 13c1: ixor
      // 13c2: idiv
      // 13c3: ldc2_w 15536509
      // 13c6: l2i
      // 13c7: ldc_w 509301307
      // 13ca: ixor
      // 13cb: isub
      // 13cc: ldc_w -1024850266
      // 13cf: i2l
      // 13d0: ldc_w 1038990053
      // 13d3: i2l
      // 13d4: lxor
      // 13d5: l2i
      // 13d6: ixor
      // 13d7: istore 19
      // 13d9: goto 077c
      // 13dc: ldc_w 957090437
      // 13df: i2l
      // 13e0: ldc_w 1706602197
      // 13e3: i2l
      // 13e4: lxor
      // 13e5: l2i
      // 13e6: istore 19
      // 13e8: iload 19
      // 13ea: ldc_w 1541304442
      // 13ed: i2l
      // 13ee: ldc_w 282033237
      // 13f1: i2l
      // 13f2: lxor
      // 13f3: l2i
      // 13f4: invokestatic com/nnpg/aliceclient/access/b/aa.fs (II)I
      // 13f7: istore 19
      // 13f9: goto 0758
      // 13fc: ldc_w 1860931540
      // 13ff: i2l
      // 1400: ldc_w 1366039735
      // 1403: i2l
      // 1404: lxor
      // 1405: l2i
      // 1406: istore 19
      // 1408: iload 19
      // 140a: ldc2_w 1399003752
      // 140d: l2i
      // 140e: ldc_w -1542550230
      // 1411: ixor
      // 1412: invokestatic com/nnpg/aliceclient/access/b/aa.ft (II)I
      // 1415: istore 19
      // 1417: goto 077c
      // 141a: ldc2_w -1572820666
      // 141d: l2i
      // 141e: ldc_w 1512645065
      // 1421: ixor
      // 1422: istore 19
      // 1424: iload 19
      // 1426: ldc_w -384223400
      // 1429: i2l
      // 142a: ldc_w -1109534907
      // 142d: i2l
      // 142e: lxor
      // 142f: l2i
      // 1430: invokestatic com/nnpg/aliceclient/access/b/aa.fu (II)I
      // 1433: istore 19
      // 1435: goto 0758
      // 1438: ldc2_w -116329774
      // 143b: l2i
      // 143c: ldc_w 1138755984
      // 143f: ixor
      // 1440: istore 19
      // 1442: iload 19
      // 1444: ldc_w 240856380
      // 1447: i2l
      // 1448: ldc_w -1310927798
      // 144b: i2l
      // 144c: lxor
      // 144d: l2i
      // 144e: invokestatic com/nnpg/aliceclient/access/b/aa.fv (II)I
      // 1451: istore 19
      // 1453: goto 0758
      // 1456: ldc2_w -264238098
      // 1459: l2i
      // 145a: ldc_w 1594633816
      // 145d: ixor
      // 145e: istore 19
      // 1460: iload 19
      // 1462: ldc_w 1807395845
      // 1465: i2l
      // 1466: ldc_w -427823873
      // 1469: i2l
      // 146a: lxor
      // 146b: l2i
      // 146c: invokestatic com/nnpg/aliceclient/access/b/aa.fw (II)I
      // 146f: istore 19
      // 1471: goto 07bc
      // 1474: ldc_w 884022334
      // 1477: istore 19
      // 1479: iload 19
      // 147b: ldc_w 207633988
      // 147e: i2l
      // 147f: ldc_w 1403892055
      // 1482: i2l
      // 1483: lxor
      // 1484: l2i
      // 1485: invokestatic com/nnpg/aliceclient/access/b/aa.eO (II)I
      // 1488: istore 19
      // 148a: goto 07a4
      // try (572 -> 585): 2474 null
      // try (590 -> 643): 2474 null
      // try (646 -> 648): 2474 null
   }

   private void F(DrawContext var1, Module var2, int[] var3, int var4, int var5, int var6, int var7) {
      int var26 = 1529492523;
      var26 = com.nnpg.aliceclient.access.b.aa.eB(var26, -926784401);
      cK var8;
      switch (var26) {
         case -1528071634:
         default:
            var8 = this.Q.computeIfAbsent(var2, var0 -> new cK());
            if (var5 >= var6) {
               var26 = -954162803;
               var26 = com.nnpg.aliceclient.access.b.aa.dZ(var26, 1697407853);
            } else {
               var26 = -117348792;
               var26 = com.nnpg.aliceclient.access.b.aa.dY(var26, 97660159);
            }
            break;
         case -1528071633:
            return;
      }

      while (true) {
         int var10000;
         switch (var26) {
            case 1115894543:
            default:
               if (var5 < var7) {
                  var26 = -1171876001;
                  var26 = com.nnpg.aliceclient.access.b.aa.eb(var26, 321570980);
               } else {
                  var26 = -117348792;
                  var26 = com.nnpg.aliceclient.access.b.aa.ea(var26, -660981969);
               }
               continue;
            case 1115894544:
               var10000 = 0;
               var26 = 377997780;
               var26 = com.nnpg.aliceclient.access.b.aa.ed(var26, -266600110);
               break;
            case 1115894545:
               var10000 = 1;
               var26 = ((377997780) - (-1739939583)) / 15 / (4)
                  - (-516591673)
                  + 1986315129;
               break;
            case 1115894546:
               throw null;
            case 1115894547:
               if (R(var4, var5, var3)) {
                  var26 = (-1041683013 + 1274684436 ^ 1783161023)
                        * (1245519523)
                        / (16)
                     - -1173774700;
               } else {
                  var26 = -117348792;
                  var26 = com.nnpg.aliceclient.access.b.aa.ec(var26, 173688133);
               }
               continue;
         }

         while (true) {
            switch (var26) {
               case -1756761539:
                  dt.e((boolean)((int)1709959940L ^ true));
                  cF.f(
                     Double.longBitsToDouble(Long.parseUnsignedLong("a36ufd2dt68ht", 32) ^ -6801614764015148483L),
                     5,
                     Double.longBitsToDouble(Long.parseUnsignedLong("7uihr0jqda75o", 32) ^ 9172208483566951608L),
                     (boolean)((int)-839277146L ^ true),
                     Double.longBitsToDouble(Long.parseUnsignedLong("6j21cp9h0evar", 32) ^ 6230779332206755163L)
                  );
                  var26 = Math.max(1972035942, 1667927395) + (-306206916)
                     ^ 580313640
                     ^ 1857931444;
                  break;
               case -1756761538:
               default:
                  int var9 = var10000;
                  nZ var81 = var8.a;
                  if (var9 != 0) {
                     var26 = 1442925697 / (15) - -836884029 - 1717425355;
                  } else {
                     var26 = (
                           -1062967854 * (1990362333) - -2085968696 - (1324953377)
                              ^ 633453330
                        )
                        - -1909584358;
                  }

                  float var10001;
                  label233:
                  while (true) {
                     switch (var26) {
                        case -784346280:
                        default:
                           var10001 = Float.intBitsToFloat(1065353216);
                           var26 = Math.max(
                                 -814420894 - -522269149,
                                 -1474755916
                              )
                              + (1057187853)
                              - 2042976749;
                           break label233;
                        case -784346279:
                           var10001 = Float.intBitsToFloat(0);
                           var26 = Math.max(
                                 -814420894 - -522269149,
                                 -1474755916
                              )
                              + 1057187853
                              - (2042976749);
                           break label233;
                        case -784346278:
                           com.nnpg.aliceclient.access.b.p.a();
                           var26 = 458136664;
                           var26 = com.nnpg.aliceclient.access.b.aa.dW(var26, 919853511);
                     }
                  }

                  switch (var26) {
                     case -1277940641:
                     default:
                        float var10 = var81.a(var10001);
                        nZ var82 = var8.b;
                        if (var2.isActive()) {
                           var26 = -598227044;
                           var26 = com.nnpg.aliceclient.access.b.aa.ef(var26, 563920854);
                        } else {
                           var26 = 2115214744;
                           var26 = com.nnpg.aliceclient.access.b.aa.ee(var26, 497115069);
                        }

                        label227:
                        while (true) {
                           switch (var26) {
                              case 1833905579:
                                 var10001 = Float.intBitsToFloat(0);
                                 var26 = ((-1265175663) + -1300056029)
                                       * 1083930933
                                       * 671778757
                                       / (7)
                                    - (-1816885434);
                                 break label227;
                              case 1833905580:
                              default:
                                 var10001 = Float.intBitsToFloat(1065353216);
                                 var26 = -1265175663;
                                 var26 = com.nnpg.aliceclient.access.b.aa.eg(var26, -896061478);
                                 break label227;
                              case 1833905581:
                                 ai.m(4, 1);
                                 var26 = 1956563505 / 8
                                    ^ -615379328;
                           }
                        }

                        switch (var26) {
                           case 1771152436:
                           default:
                              float var11 = var82.a(var10001);
                              if (var2 == this.T) {
                                 var26 = (-1385223121)
                                       + (-551943738)
                                       - -364577455
                                       + 1772374052
                                    ^ 1312689821;
                              } else {
                                 var26 = Math.max(2139305854, -373130964)
                                    - (1464869101)
                                    + (497246149);
                              }

                              label219:
                              while (true) {
                                 switch (var26) {
                                    case 1171682901:
                                    default:
                                       var10000 = 1;
                                       var26 = -1146922533;
                                       var26 = com.nnpg.aliceclient.access.b.aa.eh(var26, 1899678099);
                                       break label219;
                                    case 1171682902:
                                       var10000 = 0;
                                       var26 = (-1146922533)
                                             + 2067882139
                                             - 341647626
                                             + (-1140919423)
                                          ^ 53215421;
                                       break label219;
                                    case 1171682903:
                                       VelocityPlusPlusBridge.shouldScaleExplosionKnockback();
                                       var26 = ((2015791155) + (776007893))
                                             / (9)
                                             * -1434191381
                                          - 743479236;
                                 }
                              }

                              int var12;
                              int var13;
                              int var14;
                              int var15;
                              int var16;
                              int var17;
                              switch (var26) {
                                 case -576025521:
                                    return;
                                 case -576025520:
                                 default:
                                    var12 = var10000;
                                    var13 = Math.round(var10);
                                    var14 = var3[0] - var13;
                                    var15 = var3[1] - var13;
                                    var16 = var3[2];
                                    var17 = var3[3];
                                    if (var12 != 0) {
                                       var26 = 1377041154;
                                       var26 = com.nnpg.aliceclient.access.b.aa.ei(var26, 1459034224);
                                    } else {
                                       var26 = Math.max(1612763747 - (-286897123), 947161206)
                                          - -844030106;
                                    }
                              }

                              label213:
                              while (true) {
                                 switch (var26) {
                                    case -1551276320:
                                       var10000 = -1;
                                       var26 = Math.max(
                                                Math.max(-959463615, -2060533461) / (16),
                                                -765474375
                                             )
                                             / 12
                                          ^ 1467849763;
                                       break label213;
                                    case -1551276319:
                                    default:
                                       var10000 = -3917;
                                       var26 = -959463615;
                                       var26 = com.nnpg.aliceclient.access.b.aa.ej(var26, 2044357801);
                                       break label213;
                                    case -1551276318:
                                       ci.v(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("5i08ijh1lj8n8", 32) ^ 1801741788279055080L),
                                          3.0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("bi7k458qu28o3", 32) ^ -503694891484634365L),
                                          Float.intBitsToFloat(1065353216),
                                          Float.intBitsToFloat(1065353216),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("1rgjsh5341a50", 32) ^ -6759203161698686816L)
                                       );
                                       nX.f(14);
                                       var26 = -1901391870;
                                       var26 = com.nnpg.aliceclient.access.b.aa.dX(var26, 1713029211);
                                 }
                              }

                              while (true) {
                                 switch (var26) {
                                    case -1462885495:
                                    default:
                                       int var18 = var10000;
                                       int var10006 = 8;
                                       if (var12 != 0) {
                                          var26 = -731047962;
                                          var26 = com.nnpg.aliceclient.access.b.aa.el(var26, 692634346);
                                       } else {
                                          var26 = 1194839478;
                                          var26 = com.nnpg.aliceclient.access.b.aa.ek(var26, -349965337);
                                       }

                                       int var10008;
                                       label203:
                                       while (true) {
                                          switch (var26) {
                                             case -1948064337:
                                             default:
                                                var10008 = 3;
                                                var26 = 1497496373;
                                                var26 = com.nnpg.aliceclient.access.b.aa.em(var26, 1434446045);
                                                break label203;
                                             case -1948064336:
                                                var10008 = 2;
                                                var26 = Math.max(
                                                      1497496373 * (2035768939), 619790314
                                                   )
                                                   - (898840823);
                                                break label203;
                                             case -1948064335:
                                                af.a();
                                                fh.m(Double.longBitsToDouble(Long.parseUnsignedLong("3g741qgc6g6ng", 32) ^ -8647894436515669264L));
                                                var26 = (841407050) * -583622051 * 2002118637
                                                   ^ 1033913835;
                                          }
                                       }

                                       switch (var26) {
                                          case -279050509:
                                          default:
                                             var10008 += var13;
                                             int[] var10009 = new int[1];
                                             var10009[0] = var2.name.hashCode();
                                             this.x(var1, var14, var15, var16, var17, var10006, var18, var10008, Wobble.seed(var10009));
                                             if (var12 != 0) {
                                                var26 = 1162924492;
                                                var26 = com.nnpg.aliceclient.access.b.aa.en(var26, 1792895599);
                                             } else {
                                                var26 = -462121311 / 3 ^ 1091372094;
                                             }
                                             break;
                                          case -279050508:
                                             VelocityPlusPlusBridge.shouldCancelExplosionKnockback();
                                             hU.d(11, 1);
                                             return;
                                       }

                                       while (true) {
                                          switch (var26) {
                                             case -1210285133:
                                                gn.s(0);
                                                sk.k(
                                                   Float.intBitsToFloat(-1082130432),
                                                   Float.intBitsToFloat(1120403456),
                                                   Float.intBitsToFloat(1073741824),
                                                   Float.intBitsToFloat(0)
                                                );
                                             case -1210285132:
                                             default:
                                                var10001 = var14 + Float.intBitsToFloat(1058642330);
                                                float var90 = var15 + Float.intBitsToFloat(1058642330);
                                                float var92 = var16 - Float.intBitsToFloat(1067030938);
                                                float var94 = var17 - Float.intBitsToFloat(1067030938);
                                                var10006 = this.t(-14737633);
                                                int[] var103 = new int[2];
                                                var103[0] = var2.name.hashCode();
                                                var103[1] = 2;
                                                SketchDraw.outline(var1, var10001, var90, var92, var94, 8.0F, var10006, 0.6F, Wobble.seed(var103));
                                                var26 = -462121311;
                                                var26 = com.nnpg.aliceclient.access.b.aa.eo(var26, 1624171662);
                                                break;
                                             case -1210285131:
                                                int var19 = var14 + var16 - 8 - 20;
                                                GuiDraw.toggle(
                                                   var1,
                                                   var19,
                                                   var15 + (var17 - 11) / (2),
                                                   20,
                                                   11,
                                                   var11,
                                                   this.H,
                                                   this.Z
                                                );
                                                int var20 = var19 - 5;
                                                if (var2.keybind.isSet()) {
                                                   var26 = -104564771;
                                                   var26 = com.nnpg.aliceclient.access.b.aa.eq(var26, 682354908);
                                                } else {
                                                   var26 = -425752545;
                                                   var26 = com.nnpg.aliceclient.access.b.aa.ep(var26, -1525873290);
                                                }

                                                label193:
                                                while (true) {
                                                   switch (var26) {
                                                      case 1328775175:
                                                      default:
                                                         String var27 = sP.b(var2.keybind);
                                                         int var28 = UiFont.width(var27) + (6);
                                                         if (var28 < var16 / (3)) {
                                                            var26 = 773945337;
                                                            var26 = com.nnpg.aliceclient.access.b.aa.es(var26, 679532443);

                                                            while (true) {
                                                               switch (var26) {
                                                                  case -1060454971:
                                                                  default:
                                                                     int var29 = var20 - var28;
                                                                     var10001 = var29;
                                                                     float var89 = var15
                                                                        + (var17 - (12))
                                                                           / Float.intBitsToFloat(1073741824);
                                                                     float var91 = var28;
                                                                     float var93 = Float.intBitsToFloat(1094713344);
                                                                     float var95 = Float.intBitsToFloat(1077936128);
                                                                     var10006 = this.t(-8027526);
                                                                     float var99 = Float.intBitsToFloat(1060320051);
                                                                     int[] var102 = new int[3];
                                                                     var102[0] = var28;
                                                                     var102[1] = 12;
                                                                     var102[2] = 7;
                                                                     SketchDraw.outline(
                                                                        var1, var10001, var89, var91, var93, var95, var10006, var99, Wobble.seed(var102)
                                                                     );
                                                                     this.u(
                                                                        var1,
                                                                        var27,
                                                                        var29 + 3,
                                                                        var15
                                                                           + (var17 - (12)) / 2
                                                                           + 2,
                                                                        -8027526
                                                                     );
                                                                     var20 = var29 - 4;
                                                                     var26 = -425752545;
                                                                     var26 = com.nnpg.aliceclient.access.b.aa.et(var26, -2015275644);
                                                                     continue label193;
                                                                  case -1060454970:
                                                                     kx.g(
                                                                        10,
                                                                        2,
                                                                        10,
                                                                        2
                                                                     );
                                                                     py.I(
                                                                        (boolean)(1),
                                                                        (boolean)(1),
                                                                        Long.parseUnsignedLong("dtudl4hdajeqg", 32) ^ 2379671760344073385L,
                                                                        Long.parseUnsignedLong("cvhhdp97rm73n", 32) ^ 3475039715525452682L,
                                                                        10,
                                                                        16
                                                                     );
                                                                     var26 = -496769185
                                                                           - -872746596
                                                                           + (-730836582)
                                                                           + (-1108862618)
                                                                           + (146531476)
                                                                        ^ 1242727706;
                                                               }
                                                            }
                                                         }

                                                         var26 = -425752545;
                                                         var26 = com.nnpg.aliceclient.access.b.aa.er(var26, 897389980);
                                                         break;
                                                      case 1328775176:
                                                         int var21 = var14 + (9);
                                                         if (var2.favorite) {
                                                            var26 = -1972514572;
                                                            var26 = com.nnpg.aliceclient.access.b.aa.eu(var26, 912369100);
                                                         } else {
                                                            var26 = (
                                                                     Math.max(-1812484922, 964953146)
                                                                        + (-2126430776)
                                                                  )
                                                                  / (5)
                                                               + (701593167);
                                                         }

                                                         while (true) {
                                                            switch (var26) {
                                                               case 469297641:
                                                                  int var22 = Math.max(0, var20 - var21);
                                                                  String var23 = var2.getInfoString();
                                                                  if (var23 != null) {
                                                                     var26 = -610695271;
                                                                     var26 = com.nnpg.aliceclient.access.b.aa.ew(var26, 1670887521);
                                                                  } else {
                                                                     var26 = (
                                                                              (564344352)
                                                                                    / (4)
                                                                                    / (3)
                                                                                 + (568345770)
                                                                           )
                                                                           * 1132277887
                                                                        ^ -1751862100;
                                                                  }

                                                                  label167:
                                                                  while (true) {
                                                                     switch (var26) {
                                                                        case -521701680:
                                                                           var10000 = 1;
                                                                           var26 = -434785653;
                                                                           var26 = com.nnpg.aliceclient.access.b.aa.ey(var26, -1950976330);
                                                                           break label167;
                                                                        case -521701679:
                                                                           tB.c();
                                                                           var26 = (-37657059 + (1314208838))
                                                                                    / 10
                                                                                 + -1482070380
                                                                              ^ -1008026095
                                                                              ^ -1016334222;
                                                                           break;
                                                                        case -521701678:
                                                                           var10000 = 0;
                                                                           var26 = 1133604747
                                                                              + (-1946350036);
                                                                           break label167;
                                                                        case -521701677:
                                                                        default:
                                                                           if (!var23.isBlank()) {
                                                                              var26 = 1313655878
                                                                                    / 14
                                                                                    * (298363759)
                                                                                 - (-1076212834);
                                                                           } else {
                                                                              var26 = 564344352;
                                                                              var26 = com.nnpg.aliceclient.access.b.aa.ex(
                                                                                 var26, 1269318620
                                                                              );
                                                                           }
                                                                     }
                                                                  }

                                                                  switch (var26) {
                                                                     case -812745290:
                                                                        return;
                                                                     case -812745289:
                                                                     default:
                                                                        int var24 = var10000;
                                                                        int var25 = GuiDraw.mix(
                                                                           -8027526,
                                                                           -14737633,
                                                                           Float.intBitsToFloat(1059481190)
                                                                              + Float.intBitsToFloat(1051931443) * var11
                                                                        );
                                                                        if (var24 != 0) {
                                                                           var26 = 1298894489;
                                                                           var26 = com.nnpg.aliceclient.access.b.aa.eA(var26, -518880477);
                                                                        } else {
                                                                           var26 = -1205724791;
                                                                           var26 = com.nnpg.aliceclient.access.b.aa.ez(var26, -50122613);
                                                                        }

                                                                        while (true) {
                                                                           switch (var26) {
                                                                              case 2136754143:
                                                                                 ci.t(
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("89srhsi1ir9mc", 32) ^ -4254931996667697460L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("1am7blutkb09l", 32) ^ 1538238412740722997L
                                                                                    ),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("7i1mtc6ei6054", 32) ^ 5113517838243659940L
                                                                                    ),
                                                                                    Float.intBitsToFloat(1065353216),
                                                                                    Float.intBitsToFloat(1056964608),
                                                                                    Double.longBitsToDouble(
                                                                                       Long.parseUnsignedLong("4lpt4nuj4rfhe", 32) ^ 5397463821462650414L
                                                                                    )
                                                                                 );
                                                                                 dt.n(
                                                                                    Float.intBitsToFloat(1073741824),
                                                                                    Float.intBitsToFloat(-1082130432)
                                                                                 );
                                                                              case 2136754145:
                                                                                 this.u(
                                                                                    var1,
                                                                                    GuiDraw.ellipsize(var2.title, var22),
                                                                                    var21,
                                                                                    var15
                                                                                       + (var17 - 8)
                                                                                          / (2),
                                                                                    var25
                                                                                 );
                                                                                 var26 = (
                                                                                       (-280200456) * (497919715)
                                                                                          ^ 1812351032
                                                                                    )
                                                                                    - -209364288
                                                                                    - 591523632;
                                                                                 break;
                                                                              case 2136754144:
                                                                                 return;
                                                                              case 2136754146:
                                                                              default:
                                                                                 this.u(
                                                                                    var1,
                                                                                    GuiDraw.ellipsize(var2.title, var22),
                                                                                    var21,
                                                                                    var15 + (5),
                                                                                    var25
                                                                                 );
                                                                                 this.u(
                                                                                    var1,
                                                                                    GuiDraw.ellipsize(
                                                                                       var23,
                                                                                       Math.max(
                                                                                          0,
                                                                                          var20 - var14 - (9)
                                                                                       )
                                                                                    ),
                                                                                    var14 + 9,
                                                                                    var15 + 16,
                                                                                    -8027526
                                                                                 );
                                                                                 var26 = (
                                                                                       (-280200456) * 497919715
                                                                                          ^ 1812351032
                                                                                    )
                                                                                    - (-209364288)
                                                                                    - 591523632;
                                                                           }
                                                                        }
                                                                  }
                                                               case 469297642:
                                                                  return;
                                                               case 469297643:
                                                               default:
                                                                  String var10002 = "star";
                                                                  float var10003 = var21;
                                                                  float var10004 = var15 + 5;
                                                                  float var10005 = Float.intBitsToFloat(1090519040);
                                                                  var10006 = -14737633;
                                                                  int var10007 = -10163;
                                                                  int[] var101 = new int[2];
                                                                  var101[0] = var2.name.hashCode();
                                                                  var101[1] = 3;
                                                                  this.y(var1, var10002, var10003, var10004, var10005, var10006, var10007, Wobble.seed(var101));
                                                                  var21 += 11;
                                                                  var26 = -1812484922;
                                                                  var26 = com.nnpg.aliceclient.access.b.aa.ev(var26, 2139898595);
                                                            }
                                                         }
                                                      case 1328775177:
                                                         throw null;
                                                   }
                                                }
                                          }
                                       }
                                    case -1462885494:
                                       pq.k(Double.longBitsToDouble(Long.parseUnsignedLong("5ahtdf511c83l", 32) ^ -1533566411784970123L));
                                       fV.k(
                                          (boolean)((int)-496494365L ^ true),
                                          (boolean)(1),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("4gmt8hie4349i", 32) ^ 5213946315481911602L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("7993ds6r7tgkp", 32) ^ -3795287769769655655L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("4ifgah5jg599d", 32) ^ 8560791526932915501L),
                                          -1.0,
                                          Double.longBitsToDouble(Long.parseUnsignedLong("80anqjmids2s3", 32) ^ -4622106512559567997L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("cvckbmoh6cl9", 32) ^ 4147133962001789609L),
                                          256,
                                          -1,
                                          2
                                       );
                                       var26 = Math.max((1832564318) * 224411053, -45956217)
                                          ^ -1824590439;
                                 }
                              }
                           case 1771152437:
                        }
                     case -1277940642:
                        return;
                  }
            }
         }
      }
   }

   private void G(DrawContext var1, int var2, int var3, int var4) {
      int var9 = (1017573652) * -1561428169 + -1690400335 + -1182140956;

      String var5;
      label66:
      while (true) {
         switch (var9) {
            case -153667874:
               var5 = "Kh\u00f4ng c\u00f3 module.";
               var9 = 670722473 / 2
                  + (2104705974)
                  + 2121449449
                  - 298983212;
               break label66;
            case -153667873:
               if (this.S != E) {
                  var9 = ((1265075628) - -1162340123 - (2098820260)) / 2
                     - 317965612;
               } else {
                  var9 = (1286332072 + -1156792888 - (-200528621) - (712826493))
                        / 10
                     - (115392004);
               }
               break;
            case -153667872:
               var5 = "Ch\u01b0a c\u00f3 module y\u00eau th\u00edch. B\u1ea5m chu\u1ed9t gi\u1eefa v\u00e0o m\u1ed9t th\u1ebb \u0111\u1ec3 th\u00eam.";
               var9 = -762011570;
               var9 = com.nnpg.aliceclient.access.b.aa.gF(var9, 848315082);
               break label66;
            case -153667871:
            default:
               if (!this.R.isBlank()) {
                  var9 = (-522096107) / 14 + -116375285;
               } else {
                  var9 = (-84896397 - (1402625208)) / 8
                     + 219030814
                     + (53812376)
                     - 240570859;
               }
               break;
            case -153667870:
               bY.d(Double.longBitsToDouble(Long.parseUnsignedLong("eqs5212673oqe", 32) ^ 5944929665728766798L), -4);
               jI.e(
                  (boolean)((int)-1264673697L ^ true),
                  (boolean)(0),
                  (boolean)((int)1675176095L ^ true),
                  (boolean)((int)-1174281098L ^ true),
                  1,
                  -1,
                  Long.parseUnsignedLong("6ftfpgh6tv03k", 32) ^ 7491167901838180469L,
                  Long.parseUnsignedLong("94kqqm8qglhh5", 32) ^ 7902873199664511450L,
                  Double.longBitsToDouble(Long.parseUnsignedLong("676khsg4r1k6q", 32) ^ 6663799007249223898L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b4ujsj54p4agt", 32) ^ -982210670914033123L)
               );
               var9 = 1496702734;
               var9 = com.nnpg.aliceclient.access.b.aa.gA(var9, -1115639219);
               break;
            case -153667869:
               if (this.S == F) {
                  var9 = 293475630;
                  var9 = com.nnpg.aliceclient.access.b.aa.gC(var9, -1131766988);
               } else {
                  var9 = ((-124279367) + -1220116182)
                        / 3
                        * (-1179034583)
                     + -1009557672;
               }
               break;
            case -153667868:
               var5 = "C\u00e0i \u0111\u1eb7t giao di\u1ec7n \u1edf b\u00ean ph\u1ea3i n\u00e8.";
               var9 = 670722473 / 2
                  + (2104705974)
                  + 2121449449
                  - 298983212;
               break label66;
            case -153667867:
               if (this.V == ph.c) {
                  var9 = ((1286332072) + -1156792888 - -200528621 - 712826493)
                        / (10)
                     - 115392004;
               } else {
                  var9 = Math.max((1827174273) / (9), 964150559)
                        + (932960320)
                     ^ 641305474
                     ^ -1577246717;
               }
               break;
            case -153667866:
               var5 = "Ch\u01b0a b\u1eadt module n\u00e0o \u1edf trang n\u00e0y.";
               var9 = -762011570;
               var9 = com.nnpg.aliceclient.access.b.aa.gE(var9, -1466615050);
               break label66;
            case -153667865:
               if (this.V == ph.b) {
                  var9 = Math.max(
                        753780194 - (1438688360) + (1499451798), -1302970998
                     )
                     - (968211498);
               } else {
                  var9 = -1858460390;
                  var9 = com.nnpg.aliceclient.access.b.aa.gD(var9, -1168904525);
               }
               break;
            case -153667864:
               var5 = "Kh\u00f4ng c\u00f3 module n\u00e0o kh\u1edbp.";
               var9 = 670722473 / 2
                  + 2104705974
                  + (2121449449)
                  - 298983212;
               break label66;
         }
      }

      while (true) {
         switch (var9) {
            case -32433849:
            default:
               String var10002 = "cloud";
               float var10003 = var2 + 4;
               float var10004 = var3 + 2;
               float var10005 = Float.intBitsToFloat(1107820544);
               int var10006 = -3553862;
               int var10007 = 0;
               int[] var10008 = new int[1];
               var10008[0] = 5;
               this.y(var1, var10002, var10003, var10004, var10005, var10006, var10007, Wobble.seed(var10008));
               int var6 = var3 + (34);
               Iterator var7 = UiFont.wrap(var5, Math.max(40, var4 - (8))).iterator();
               var9 = (1664529691) + (-1944336017) + 1748028858 ^ -536858281;

               while (true) {
                  switch (var9) {
                     case -1216119533:
                     default:
                        if (var7.hasNext()) {
                           var9 = -178547944;
                           var9 = com.nnpg.aliceclient.access.b.aa.gH(var9, 2050387704);
                        } else {
                           var9 = -890583331;
                           var9 = com.nnpg.aliceclient.access.b.aa.gG(var9, -1703664962);
                        }
                        break;
                     case -1216119532:
                        return;
                     case -1216119531:
                        throw null;
                     case -1216119530:
                        String var8 = (String)var7.next();
                        this.u(var1, var8, var2 + 4, var6, -8027526);
                        var6 += UiFont.lineHeight() + (2);
                        var9 = 1664529691 + -1944336017 + 1748028858 ^ -536858281;
                  }
               }
            case -32433848:
               com.nnpg.aliceclient.access.b.t.p(
                  13,
                  Double.longBitsToDouble(Long.parseUnsignedLong("2rm4jj2uoeq0", 32) ^ 103236019090635584L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dk611vb20k53m", 32) ^ -2731395813085670282L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("mvc8vqdduii3", 32) ^ 5439654552034822723L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("20agbls0dmp9q", 32) ^ 2295159806360249658L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3g82aun7flapt", 32) ^ -8664843263460857027L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6eotihod2f6be", 32) ^ -2840730616546748050L),
                  (boolean)((int)285177266L ^ true),
                  12
               );
               bt.g(0, 100, Float.intBitsToFloat(0));
               var9 = -1241398861;
               var9 = com.nnpg.aliceclient.access.b.aa.gB(var9, 1111738264);
         }
      }
   }

   private String H(DrawContext var1, int var2, int var3) {
      int var21 = Math.max(
            Math.max(1775040583 * -1255289725, 1996611931),
            2142921569
         )
         ^ -1049827933;
      switch (var21) {
         case -1093237053:
            eH.n(100, -1, 2);
            uL.n(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1092616192));
         case -1093237054:
         default:
            int var4 = this.X();
            int var5 = this.S();
            int var6 = this.W() - var4;
            int var7 = this.T() - var5;
            if (var6 <= (40)) {
               var21 = 522158928;
               var21 = com.nnpg.aliceclient.access.b.aa.fV(var21, -858128440);
            } else {
               var21 = -1817967982 + (-8636131) - -1187785562;
            }

            label196: {
               int var8;
               int var9;
               int var10;
               switch (var21) {
                  case -638818552:
                  default:
                     return null;
                  case -638818551:
                     int var10006 = 10;
                     int var10007 = -1;
                     int var10008 = 4;
                     int[] var10009 = new int[3];
                     var10009[0] = var6;
                     var10009[1] = var7;
                     var10009[2] = 11;
                     this.x(var1, var4, var5, var6, var7, var10006, var10007, var10008, Wobble.seed(var10009));
                     var8 = var4 + (10);
                     var9 = var6 - 20;
                     var10 = var5 + 10;
                     if (this.T != null) {
                        var21 = 1824123157;
                        var21 = com.nnpg.aliceclient.access.b.aa.fW(var21, 593837360);
                     } else {
                        var21 = -103236814 * 277363413 * (324725423)
                           - (-2030349905);
                     }
                     break;
                  case -638818550:
                     break label196;
               }

               SettingsPanel var11;
               label172:
               while (true) {
                  int[] var13;
                  Module var23;
                  label144:
                  switch (var21) {
                     case -525432940:
                        this.I(var1, var8, var10, var9, var5 + var7 - (10));
                        return null;
                     case -525432939:
                     default:
                        var23 = this.T;
                        var13 = this.ak();
                        int var14 = Math.round(
                           (var9 - (24) - 22) / Float.intBitsToFloat(1067869798)
                        );
                        String var15 = GuiDraw.ellipsize(var23.title, var14, (boolean)((int)-1867997931L ^ true));
                        Matrix3x2fStack var16 = var1.getMatrices();
                        var16.pushMatrix();
                        var16.translate(var8, var10);
                        var16.scale(Float.intBitsToFloat(1067869798), Float.intBitsToFloat(1067869798));
                        this.w(var1, var15);
                        var16.popMatrix();
                        int[] var17 = this.al(var15);
                        String var10002 = "star";
                        float var10003 = var17[0];
                        float var10004 = var17[1];
                        float var10005 = var17[2];
                        int var66 = -14737633;
                        if (var23.favorite) {
                           var21 = 1140707820;
                           var21 = com.nnpg.aliceclient.access.b.aa.fY(var21, -953661176);
                        } else {
                           var21 = -434708642;
                           var21 = com.nnpg.aliceclient.access.b.aa.fX(var21, 1039886907);
                        }

                        int var69;
                        switch (var21) {
                           case 1033375746:
                              dP.c(0);
                              return "null";
                           case 1033375747:
                              var69 = 0;
                              var21 = Math.max(1333413052, 1477732316) - -1882788854;
                              break;
                           case 1033375748:
                           default:
                              var69 = -10163;
                              var21 = Math.max(1333413052, 1477732316) - (-1882788854);
                        }

                        switch (var21) {
                           case -934446126:
                           default:
                              int[] var70 = new int[2];
                              var70[0] = var23.name.hashCode();
                              var70[1] = 9;
                              this.y(var1, var10002, var10003, var10004, var10005, var66, var69, Wobble.seed(var70));
                              if (var13 != null) {
                                 var21 = (-1037058800 + (-1582685389)) / 8 ^ 270128483;
                              } else {
                                 var21 = -1401141569
                                    - (681164958)
                                    - 1914760392
                                    - 737487058
                                    + 915831009;
                              }
                              break label144;
                           case -934446125:
                              throw null;
                        }
                     case -525432938:
                        Matrix3x2fStack var12 = var1.getMatrices();
                        var12.pushMatrix();
                        var12.translate(var8, var10);
                        var12.scale(Float.intBitsToFloat(1067869798), Float.intBitsToFloat(1067869798));
                        this.w(var1, "Giao di\u1ec7n");
                        var12.popMatrix();
                        var10 += 21;
                        var11 = this.K;
                        var21 = 1550010207 - (934100194)
                           ^ -433777744
                           ^ -998190429
                           ^ -705415652;
                        break label172;
                     case -525432937:
                        if (this.S == F) {
                           var21 = -1642713021;
                           var21 = com.nnpg.aliceclient.access.b.aa.gm(var21, 1142266051);
                        } else {
                           var21 = 946925761 / (15) - 588561324;
                        }
                        continue;
                     case -525432936:
                        break label196;
                  }

                  label170:
                  while (true) {
                     List var18;
                     switch (var21) {
                        case 476244327:
                           int var57 = var13[0];
                           int var59 = var13[1];
                           int var61 = var13[2];
                           int var63 = var13[3];
                           nZ var65 = this.O;
                           if (var23.isActive()) {
                              var21 = -1117724821;
                              var21 = com.nnpg.aliceclient.access.b.aa.gb(var21, -1606271117);
                           } else {
                              var21 = -1089586237;
                              var21 = com.nnpg.aliceclient.access.b.aa.ga(var21, 1872921518);
                           }

                           float var68;
                           switch (var21) {
                              case 2081426310:
                                 var68 = Float.intBitsToFloat(0);
                                 var21 = -1542760226;
                                 var21 = com.nnpg.aliceclient.access.b.aa.gc(var21, 1876550164);
                                 break;
                              case 2081426311:
                              default:
                                 var68 = Float.intBitsToFloat(1065353216);
                                 var21 = ((-1542760226) + 990597573) / 11
                                    + -277168652;
                                 break;
                              case 2081426312:
                                 throw null;
                           }

                           switch (var21) {
                              case -327365257:
                                 XrayBridge.withAlpha(2, 2);
                                 sC.N();
                              case -327365256:
                              default:
                                 GuiDraw.toggle(var1, var57, var59, var61, var63, var65.a(var68), this.H, this.Z);
                                 var21 = -1401141569;
                                 var21 = com.nnpg.aliceclient.access.b.aa.gd(var21, -2021868499);
                                 continue;
                           }
                        case 476244328:
                           var10 += 18;
                           if (!var23.description.isEmpty()) {
                              var21 = 607133550;
                              var21 = com.nnpg.aliceclient.access.b.aa.gf(var21, 911807143);
                           } else {
                              var21 = 134908284;
                              var21 = com.nnpg.aliceclient.access.b.aa.ge(var21, 1827826224);
                           }
                           continue;
                        case 476244329:
                           var18 = UiFont.wrap(var23.description, var9);
                           if (var18.size() > (2)) {
                              var21 = Math.max(
                                    1801943484 + -957977362 + (-1801677075),
                                    1797553994
                                 )
                                 + 604698239;
                           } else {
                              var21 = -646467089;
                              var21 = com.nnpg.aliceclient.access.b.aa.gg(var21, 765918870);
                           }
                           break;
                        case 476244330:
                           var10 += 3;
                           var11 = this.i(var23);
                           var21 = -1834065497;
                           var21 = com.nnpg.aliceclient.access.b.aa.gl(var21, 816076729);
                           break label172;
                        case 476244331:
                        default:
                           if (this.U != var23) {
                              var21 = -1571562954 / (16) - -574467017;
                           } else {
                              var21 = -1493940224;
                              var21 = com.nnpg.aliceclient.access.b.aa.fZ(var21, -50656871);
                           }
                           continue;
                        case 476244332:
                           GuiSettings.SortMode.values();
                        case 476244333:
                           this.U = var23;
                           nZ var10000 = this.O;
                           if (var23.isActive()) {
                              var21 = -1450051638 * -1549103599 ^ 1051184462;
                           } else {
                              var21 = (
                                    ((110804848) - (36349403)) * (-423362227)
                                       ^ -1435169762
                                 )
                                 + -951057834;
                           }

                           float var10001;
                           switch (var21) {
                              case 1524649251:
                                 tB.l(Long.parseUnsignedLong("2j1g2a4cjbe16", 32) ^ -2992081549772830759L);
                                 as.z(
                                    (boolean)((int)-1952269410L ^ true),
                                    32,
                                    (boolean)(1),
                                    Float.intBitsToFloat(0),
                                    (boolean)((int)-1639186173L ^ true)
                                 );
                                 return "1";
                              case 1524649252:
                              default:
                                 var10001 = Float.intBitsToFloat(1065353216);
                                 var21 = (
                                       691013523
                                          ^ -98193322
                                          ^ -1872800039
                                          ^ 1943888656
                                    )
                                    - 1788115425;
                                 break;
                              case 1524649253:
                                 var10001 = Float.intBitsToFloat(0);
                                 var21 = (691013523 ^ -98193322 ^ -1872800039 ^ 1943888656)
                                    - (1788115425);
                           }

                           while (true) {
                              switch (var21) {
                                 case -972879829:
                                 default:
                                    var10000.b(var10001);
                                    var21 = (-1493940224 ^ 1577279852 ^ -122069368)
                                       + 471101827;
                                    continue label170;
                                 case -972879828:
                                    jE.e(
                                       0,
                                       2,
                                       10,
                                       -7287,
                                       2
                                    );
                                    wa.i(Double.longBitsToDouble(Long.parseUnsignedLong("8n3ng8s6rnk4d", 32) ^ -3770937550005612403L));
                                    var21 = -184416514 / 9 + (-598550519);
                              }
                           }
                     }

                     while (true) {
                        switch (var21) {
                           case -1892715063:
                           default:
                              var18 = new ArrayList(var18.subList(0, 2));
                              var18.set(
                                 1,
                                 GuiDraw.ellipsize(((String)var18.get(1)).stripTrailing() + "\u2026", var9)
                              );
                              var21 = -646467089;
                              var21 = com.nnpg.aliceclient.access.b.aa.gh(var21, 628292309);
                              break;
                           case -1892715062:
                              throw null;
                           case -1892715061:
                              Iterator var19 = var18.iterator();
                              var21 = -584861682;
                              var21 = com.nnpg.aliceclient.access.b.aa.gi(var21, -1850016608);

                              while (true) {
                                 switch (var21) {
                                    case 576518568:
                                       ed.l(Double.longBitsToDouble(Long.parseUnsignedLong("7o5koj6nkf2ad", 32) ^ 4892765831022741837L));
                                       nf.a();
                                       return "value";
                                    case 576518569:
                                       String var20 = (String)var19.next();
                                       this.u(var1, var20, var8, var10, -8027526);
                                       var10 += UiFont.lineHeight() + (2);
                                       var21 = -584861682;
                                       var21 = com.nnpg.aliceclient.access.b.aa.gk(var21, 784420526);
                                       break;
                                    case 576518570:
                                    default:
                                       if (!var19.hasNext()) {
                                          var21 = (134908284) * 996046177 ^ -264689002;
                                          continue label170;
                                       }

                                       var21 = 796212672;
                                       var21 = com.nnpg.aliceclient.access.b.aa.gj(var21, 99195076);
                                 }
                              }
                        }
                     }
                  }
               }

               while (true) {
                  switch (var21) {
                     case -739771023:
                        return null;
                     case -739771022:
                     default:
                        float var56 = var8;
                        float var58 = var10;
                        float var60 = var9;
                        float var62 = Float.intBitsToFloat(1060320051);
                        int var64 = this.t(-3553862);
                        int[] var67 = new int[2];
                        var67[0] = var9;
                        var67[1] = 13;
                        SketchDraw.wave(var1, var56, var58, var60, var62, var64, Wobble.seed(var67));
                        var10 += 6;
                        var11.layout(var8, var10, var9, Math.max(0, var5 + var7 - (8) - var10));
                        if (this.Z < Float.intBitsToFloat(1057803469)) {
                           var21 = 1456648653;
                           var21 = com.nnpg.aliceclient.access.b.aa.go(var21, -1055531490);
                        } else {
                           var21 = 248039458;
                           var21 = com.nnpg.aliceclient.access.b.aa.gn(var21, 1959907611);
                        }
                        break;
                     case -739771021:
                        return "0";
                     case -739771020:
                        var11.render(var1, var2, var3);
                        return var11.list().tooltip(var2, var3);
                  }
               }
            }

            com.nnpg.aliceclient.access.b.J.n(
               -1, 3, 12, -1
            );
            ob.a();
            return SmpPaymentBridge.completionCommand();
      }
   }

   private void I(DrawContext var1, int var2, int var3, int var4, int var5) {
      int var11 = 1506143977;
      var11 = com.nnpg.aliceclient.access.b.aa.ce(var11, -1382662123);
      switch (var11) {
         case -293430002:
            ar.i(
               Double.longBitsToDouble(Long.parseUnsignedLong("7h25oqep781bg", 32) ^ 5150069393269720432L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c50bhl9b1q8c7", 32) ^ -9042821600380116601L),
               Double.longBitsToDouble(Long.parseUnsignedLong("51g7kvs8t47vs", 32) ^ 1217367175649697788L),
               Double.longBitsToDouble(Long.parseUnsignedLong("d6e5c9fkhcqjl", 32) ^ 7838704593471433333L),
               Double.longBitsToDouble(Long.parseUnsignedLong("a3o1qut0pdnel", 32) ^ -7057075782457827883L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9a3ntk3of0jp9", 32) ^ -3073709352978198743L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8dem38din7u4q", 32) ^ -4115230940254177126L),
               Double.longBitsToDouble(Long.parseUnsignedLong("b7fhp8cpu4s1f", 32) ^ -883205516121968593L),
               16.0
            );
            NukerBridge.keepsBreaking();
            return;
         case -293430001:
         default:
            String var10002 = "cat";
            float var10003 = var2 + var4 / Float.intBitsToFloat(1073741824) - Float.intBitsToFloat(1099956224);
            float var10004 = var3 + (4);
            float var10005 = Float.intBitsToFloat(1108344832);
            int var10006 = -14737633;
            int var10007 = -1;
            int[] var10008 = new int[1];
            var10008[0] = 77;
            this.y(var1, var10002, var10003, var10004, var10005, var10006, var10007, Wobble.seed(var10008));
            var3 += 46;
            Iterator var6 = UiFont.wrap("Chu\u1ed9t ph\u1ea3i v\u00e0o m\u1ed9t th\u1ebb \u0111\u1ec3 m\u1edf c\u00e0i \u0111\u1eb7t c\u1ee7a module \u0111\u00f3 nha.", var4).iterator();
            var11 = -10851056;
            var11 = com.nnpg.aliceclient.access.b.aa.cb(var11, 1038233698);

            while (true) {
               switch (var11) {
                  case 1399485152:
                     String var16 = (String)var6.next();
                     this.u(var1, var16, var2, var3, -14737633);
                     var3 += UiFont.lineHeight() + (2);
                     var11 = -10851056;
                     var11 = com.nnpg.aliceclient.access.b.aa.cd(var11, -1819660392);
                     break;
                  case 1399485153:
                     var3 += 6;
                     float var10001 = var2;
                     float var25 = var3;
                     var10003 = var4;
                     var10004 = Float.intBitsToFloat(1060320051);
                     int var28 = this.t(-3553862);
                     int[] var29 = new int[2];
                     var29[0] = var4;
                     var29[1] = 14;
                     SketchDraw.wave(var1, var10001, var25, var10003, var10004, var28, Wobble.seed(var29));
                     var3 += 8;
                     int var15 = Math.min(84, var4 / 2);
                     String[][] var7 = B;
                     int var8 = var7.length;
                     int var9 = 0;
                     var11 = Math.max(
                           (1663140786) / 2 ^ 417952597, 665147881
                        )
                        - (-1678541188)
                        + -1222280328;

                     while (true) {
                        switch (var11) {
                           case 1152102278:
                              return;
                           case 1152102279:
                              sZ.K();
                              return;
                           case 1152102280:
                           default:
                              if (var9 < var8) {
                                 var11 = Math.max(480587925, -698699206) + 671514356;
                              } else {
                                 var11 = (
                                       Math.max(1171811725, -457667598) + (742866142)
                                          ^ -1548157349
                                    )
                                    - (1096981806)
                                    + -1268320124;
                              }
                              break;
                           case 1152102281:
                              String[] var10 = var7[var9];
                              if (var3 + UiFont.lineHeight() > var5) {
                                 var11 = -1562619810 * -287339137
                                       - (239488278)
                                       - (-735325028)
                                    ^ -1944963554;
                              } else {
                                 var11 = (Math.max(-62607390, -71395718) + 1543352835)
                                       * 417542641
                                    + (430159707);
                              }

                              switch (var11) {
                                 case 720221422:
                                 default:
                                    var11 = (
                                          Math.max(1171811725, -457667598) + (742866142)
                                             ^ -1548157349
                                       )
                                       - (1096981806)
                                       + (-1268320124);
                                    break;
                                 case 720221423:
                                    throw null;
                                 case 720221424:
                                    this.u(
                                       var1,
                                       GuiDraw.ellipsize(var10[0], var15 - 4),
                                       var2,
                                       var3,
                                       -14737633
                                    );
                                    this.u(
                                       var1,
                                       GuiDraw.ellipsize(var10[1], var4 - var15),
                                       var2 + var15,
                                       var3,
                                       -8027526
                                    );
                                    var3 += UiFont.lineHeight() + (5);
                                    var9++;
                                    var11 = Math.max(
                                          1663140786 / 2 ^ 417952597,
                                          665147881
                                       )
                                       - (-1678541188)
                                       + -1222280328;
                              }
                        }
                     }
                  case 1399485154:
                     nu.g(
                        0,
                        15,
                        2,
                        4,
                        -2698,
                        2,
                        256
                     );
                     cR.g(1, -1, (boolean)((int)-342138243L ^ true));
                     var11 = -1826716022;
                     var11 = com.nnpg.aliceclient.access.b.aa.ca(var11, -625790210);
                     break;
                  case 1399485155:
                  default:
                     if (var6.hasNext()) {
                        var11 = 1337367181
                              * (-26717049)
                              * 113667947
                           + 386919383;
                     } else {
                        var11 = 686013826;
                        var11 = com.nnpg.aliceclient.access.b.aa.cc(var11, -1533770955);
                     }
               }
            }
      }
   }

   private void J(DrawContext var1) {
      int var4 = (
            Math.max((-550018694) * (83126457) * 832521385, 1279430247)
               ^ -1084639090
         )
         - -634322877;

      while (true) {
         switch (var4) {
            case 418002598:
            default:
               int var2 = this.ab + this.ad + (9);
               if (var2 + UiFont.lineHeight() > this.height - (2)) {
                  var4 = (-2039591016) / (5) * (2029026469) ^ -968066648;
               } else {
                  var4 = -589771662;
                  var4 = com.nnpg.aliceclient.access.b.aa.gI(var4, -442225959);
               }

               while (true) {
                  switch (var4) {
                     case 1766381328:
                        pc.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("gt5ndtdo797v", 32) ^ 609313538506466559L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a7ohncfbpuutq", 32) ^ -2025995980404458566L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4jdckambgf6tg", 32) ^ 692310063058492336L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ea9fsf0tu3pcr", 32) ^ -6546548889982212709L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("36nlhgh6mbma", 32) ^ -4725694876750238006L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2jsrr81lglmrm", 32) ^ 1586247010368543606L)
                        );
                        lo.c(32);
                        var4 = -794924884
                              * (-1567199741)
                              / (8)
                              / (5)
                           + (-1800009574);
                        break;
                     case 1766381329:
                     default:
                        return;
                     case 1766381330:
                        String var3 = GuiDraw.ellipsize("chu\u1ed9t tr\u00e1i: b\u1eadt/t\u1eaft \u00b7 chu\u1ed9t ph\u1ea3i: c\u00e0i \u0111\u1eb7t \u00b7 chu\u1ed9t gi\u1eefa: y\u00eau th\u00edch \u00b7 Ctrl F: t\u00ecm \u00b7 Esc: \u0111\u00f3ng", this.width - 20);
                        this.u(var1, var3, (this.width - UiFont.width(var3)) / (2), var2, -8027526);
                        return;
                  }
               }
            case 418002599:
               iC.f(256, -1, 1, 2);
               pq.z(
                  Double.longBitsToDouble(Long.parseUnsignedLong("aor8pu14qgrhi", 32) ^ -6022128606905864654L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("eclhrib4tdjjn", 32) ^ -2758952220080288137L)
               );
               var4 = (1643965675) * 441788719 + (895410561);
         }
      }
   }

   private String K(double var1, double var3) {
      int var6 = 85902955;
      var6 = com.nnpg.aliceclient.access.b.aa.gZ(var6, 474429681);
      Module var5;
      switch (var6) {
         case 75173765:
            ol.p(
               Double.longBitsToDouble(Long.parseUnsignedLong("nsl3t9apqa2r", 32) ^ 3747738066779711579L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bk2eurdpl6c8p", 32) ^ -429567255323135719L),
               Double.longBitsToDouble(Long.parseUnsignedLong("645ed8h0avhh", 32) ^ 220868152601706033L),
               1,
               0,
               2
            );
            bB.n(1, 2);
            return "0";
         case 75173766:
         default:
            var5 = this.Q(var1, var3);
            if (var5 != null) {
               var6 = -1768508816;
               var6 = com.nnpg.aliceclient.access.b.aa.gY(var6, -1931065462);
            } else {
               var6 = -1766264093 - -1979549523 - 214506696;
            }
      }

      while (true) {
         switch (var6) {
            case -1221269:
               vS.e(
                  (boolean)(1),
                  (boolean)((int)-1782417858L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("83gd13t2e9f0d", 32) ^ 4477036660254882829L)
               );
               var6 = 1183739745;
               var6 = com.nnpg.aliceclient.access.b.aa.gX(var6, 733903096);
               break;
            case -1221268:
               return var5.title + "\n" + var5.description;
            case -1221267:
            default:
               if (var5.description.isEmpty()) {
                  var6 = -1766264093 - -1979549523 - (214506696);
               } else {
                  var6 = ((-229001569) - -1869274583) / (10) - 165248569;
               }
               break;
            case -1221266:
               return null;
         }
      }
   }

   private WList L() {
      int var1 = (-697064893 / 4 ^ -1787789425)
            * -828968671
         - (-1019033627);

      while (true) {
         WList var10000;
         switch (var1) {
            case 622063863:
               return this.i(this.T).list();
            case 622063864:
               lw.c(100);
               bB.p(
                  (boolean)((int)-739954202L ^ true),
                  Float.intBitsToFloat(0),
                  0,
                  4
               );
               var1 = -1400550686;
               var1 = com.nnpg.aliceclient.access.b.aa.bY(var1, 163908543);
               continue;
            case 622063865:
            default:
               if (this.T != null) {
                  var1 = 1370451910;
                  var1 = com.nnpg.aliceclient.access.b.aa.bZ(var1, -1856300278);
               } else {
                  var1 = (-1217335963) / (7) / 5 + 656844893;
               }
               continue;
            case 622063866:
               if (this.S == F) {
                  var1 = (1026639538) * -285738421 * (-1042910755) ^ -22874062;
               } else {
                  var1 = (-1461808256) + (-1196497151) + -1665901011 + (2067101220)
                     ^ 1550106153;
               }
               continue;
            case 622063867:
               var10000 = null;
               var1 = 1009188708 / 3 ^ -1892482664;
               break;
            case 622063868:
               var10000 = this.K.list();
               var1 = (1009188708) / (3) ^ -1892482664;
         }

         switch (var1) {
            case -1690304941:
               hD.f(31);
               oC.values();
               return null;
            case -1690304940:
            default:
               return var10000;
         }
      }
   }

   private void M() {
      int var3 = 859439072;
      var3 = com.nnpg.aliceclient.access.b.aa.cs(var3, 52078585);
      switch (var3) {
         case -474470559:
            throw null;
         case -474470558:
         default:
            this.L.unfocus();
            Iterator var1 = this.J.values().iterator();
            var3 = (-1929121759 + (1690270189)) / (11) + (1304850251);

            while (true) {
               switch (var3) {
                  case 1283136469:
                     uw.u(
                        Float.intBitsToFloat(-1090519040),
                        Float.intBitsToFloat(1056964608),
                        Float.intBitsToFloat(1056964608),
                        0
                     );
                     qY.h();
                     return;
                  case 1283136470:
                     this.K.list().unfocus();
                     return;
                  case 1283136471:
                     SettingsPanel var2 = (SettingsPanel)var1.next();
                     var2.list().unfocus();
                     var3 = -1929121759;
                     var3 = com.nnpg.aliceclient.access.b.aa.cr(var3, 1079637854);
                     break;
                  case 1283136472:
                  default:
                     if (var1.hasNext()) {
                        var3 = 229419972;
                        var3 = com.nnpg.aliceclient.access.b.aa.cq(var3, 1216769121);
                     } else {
                        var3 = -1637484398;
                        var3 = com.nnpg.aliceclient.access.b.aa.cp(var3, -312528956);
                     }
               }
            }
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      int var13 = 1547839340;
      var13 = com.nnpg.aliceclient.access.b.aa.ba(var13, 1705424933);

      while (true) {
         switch (var13) {
            case -2082768306:
               dP.u(Double.longBitsToDouble(Long.parseUnsignedLong("6rb3kanc8cun6", 32) ^ 3291133339754724070L), 0.5);
               var13 = ((1884985947) * 1352665369 + -2012985027 - -1625006535) / 2
                  - (1815724209);
               break;
            case -2082768305:
            default:
               double var3 = click.x();
               double var5 = click.y();
               int var7 = click.button();
               if (var7 == 0) {
                  var13 = 367003916;
                  var13 = com.nnpg.aliceclient.access.b.aa.bd(var13, 1214746207);
               } else {
                  var13 = Math.max(-1968090644 / 10, 1442175220) ^ 429648;
               }

               int var10000;
               switch (var13) {
                  case 1442010787:
                  default:
                     var10000 = 1;
                     var13 = 560257706;
                     var13 = com.nnpg.aliceclient.access.b.aa.be(var13, 1144038440);
                     break;
                  case 1442010789:
                     iQ.h(
                        (boolean)(1),
                        0,
                        (boolean)((int)1667089739L ^ true),
                        7,
                        0
                     );
                  case 1442010788:
                     var10000 = 0;
                     var13 = 560257706;
                     var13 = com.nnpg.aliceclient.access.b.aa.bf(var13, -1522862904);
               }

               int var8;
               WList var9;
               switch (var13) {
                  case 915936342:
                  default:
                     var8 = var10000;
                     this.L.mouseClicked(var3, var5, var7);
                     var9 = this.L();
                     if (var9 != null) {
                        var13 = -1284699382;
                        var13 = com.nnpg.aliceclient.access.b.aa.bh(var13, -340314135);
                     } else {
                        var13 = -1658688721;
                        var13 = com.nnpg.aliceclient.access.b.aa.bg(var13, 1884536515);
                     }
                     break;
                  case 915936343:
                     throw null;
               }

               label243:
               while (true) {
                  int var10;
                  switch (var13) {
                     case 448534508:
                        pP.d(2);
                        var13 = (645412637) / (3) ^ 231293556 ^ 1827877297;
                        continue;
                     case 448534509:
                        if (var8 != 0) {
                           var13 = 1909579705;
                           var13 = com.nnpg.aliceclient.access.b.aa.bk(var13, -1397235035);
                        } else {
                           var13 = -1785563894 + (-2060868881);
                        }
                        continue;
                     case 448534510:
                        e var16 = this.P(var5);
                        if (var16 != null) {
                           var13 = ((1279295718) * 1419494471 - (-677409394))
                                 / 10
                                 / 7
                              ^ -1806926645;
                        } else {
                           var13 = 1024788738 / 3 - (2137639344);
                        }

                        while (true) {
                           switch (var13) {
                              case -1796043101:
                                 this.q(var16);
                                 var13 = (1024788738) / 3 - 2137639344;
                                 break;
                              case -1796043100:
                                 qN.a();
                                 gn.t(
                                    8,
                                    16,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("3mnedn52uii06", 32) ^ 4277801416697399302L)
                                 );
                                 var13 = 1522632846;
                                 var13 = com.nnpg.aliceclient.access.b.aa.aR(var13, 1952042950);
                                 break;
                              case -1796043099:
                              default:
                                 if (var8 != 0) {
                                    var13 = 630044853;
                                    var13 = com.nnpg.aliceclient.access.b.aa.bE(var13, 59317420);
                                 } else {
                                    var13 = 1024788738;
                                    var13 = com.nnpg.aliceclient.access.b.aa.bD(var13, 1083241556);
                                 }
                                 break;
                              case -1796043098:
                                 return (boolean)((int)-972227628L ^ true);
                           }
                        }
                     case 448534511:
                     default:
                        var9.mouseClicked(var3, var5, var7);
                        var13 = -1658688721;
                        var13 = com.nnpg.aliceclient.access.b.aa.bi(var13, 746018853);
                        continue;
                     case 448534512:
                        if (this.S == F) {
                           var13 = -497351059;
                           var13 = com.nnpg.aliceclient.access.b.aa.bx(var13, 842799914);
                        } else {
                           var13 = -1445559876;
                           var13 = com.nnpg.aliceclient.access.b.aa.bw(var13, -683473694);
                        }
                        continue;
                     case 448534513:
                        if (this.an(var3, var5)) {
                           var13 = -523521161;
                           var13 = com.nnpg.aliceclient.access.b.aa.bF(var13, 1086848032);
                        } else {
                           var13 = (-1518316111) + -1936482495 - (391634174);
                        }
                        continue;
                     case 448534514:
                        if (!this.R.isBlank()) {
                           var13 = -1445559876;
                           var13 = com.nnpg.aliceclient.access.b.aa.by(var13, 1695202024);
                        } else {
                           var13 = -1785563894 + (-2060868881);
                        }
                        continue;
                     case 448534515:
                        return (boolean)((int)1614356275L ^ true);
                     case 448534516:
                        return (boolean)(1);
                     case 448534517:
                        Module var15 = this.Q(var3, var5);
                        if (var15 == null) {
                           var13 = (-1505886557) * (-1171953669) * -989203077 + 966165975 ^ -618732598;
                        } else {
                           var13 = -1281627286;
                           var13 = com.nnpg.aliceclient.access.b.aa.bG(var13, -1931649323);
                        }

                        while (true) {
                           switch (var13) {
                              case 178936453:
                                 var10000 = 0;
                                 var13 = -1427989887 - 2867558 ^ 998563887 ^ -208746447;
                                 break;
                              case 178936454:
                                 lo.y(10, 1);
                                 var13 = -1030224107;
                                 var13 = com.nnpg.aliceclient.access.b.aa.bb(var13, -575749798);
                                 continue;
                              case 178936455:
                                 if ((click.modifiers() & (1)) != 0) {
                                    var13 = -662935625;
                                    var13 = com.nnpg.aliceclient.access.b.aa.bH(var13, -1968740185);
                                 } else {
                                    var13 = Math.max(Math.max(457218887, 225925481), -220918080)
                                       - 278282434;
                                 }
                                 continue;
                              case 178936456:
                              default:
                                 return (boolean)(1);
                              case 178936457:
                                 var10000 = 1;
                                 var13 = -1427989887;
                                 var13 = com.nnpg.aliceclient.access.b.aa.bI(var13, 1926387096);
                           }

                           switch (var13) {
                              case 1656549637:
                              default:
                                 int var17 = var10000;
                                 switch (var7) {
                                    case 0:
                                       var13 = -1227537806;
                                       var13 = com.nnpg.aliceclient.access.b.aa.aS(var13, 19687315);
                                       break;
                                    case 1:
                                       var13 = 1249268381
                                             / (16)
                                             / 5
                                             / 15
                                          - -1970790294
                                          + -594345060;
                                       break;
                                    case 2:
                                       var13 = (-1016248673) / (16)
                                          + 1297249807
                                          + 143752028;
                                       break;
                                    default:
                                       var13 = -1518316111;
                                       var13 = com.nnpg.aliceclient.access.b.aa.aT(var13, -530648111);
                                       continue label243;
                                 }

                                 while (true) {
                                    switch (var13) {
                                       case 1377486288:
                                          bX.j(
                                             Long.parseUnsignedLong("2d31t07oi81nr", 32) ^ 2777662148730685177L,
                                             -16013,
                                             0
                                          );
                                       case 1377486293:
                                          if (!var15.favorite) {
                                             var13 = 1300212338;
                                             var13 = com.nnpg.aliceclient.access.b.aa.aY(var13, 1365763209);
                                          } else {
                                             var13 = (Math.max(-895463942, 524198748) ^ 1998742325)
                                                - (1014964419);
                                          }

                                          int var79;
                                          switch (var13) {
                                             case 731750309:
                                                bi.c(0);
                                             case 731750310:
                                                var79 = 0;
                                                var13 = -770292084;
                                                var13 = com.nnpg.aliceclient.access.b.aa.aZ(var13, -61776946);
                                                break;
                                             case 731750311:
                                             default:
                                                var79 = 1;
                                                var13 = ((-770292084) + (-950701335)) * 563105413
                                                   + (-630355518)
                                                   + (1783846752);
                                          }

                                          while (true) {
                                             switch (var13) {
                                                case 856285419:
                                                default:
                                                   var15.favorite = (boolean)var79;
                                                   var13 = -1518316111 + (-1936482495) - 391634174;
                                                   continue label243;
                                                case 856285420:
                                                   vS.D(
                                                      -7556,
                                                      1,
                                                      2,
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("foh31diqq92ha", 32) ^ 4878631415880911402L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("1cgfqfvldu24u", 32) ^ -6218914183113668450L),
                                                      0.0
                                                   );
                                                   aG.d(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("bgl7uotkft9q3", 32) ^ -8672526849995266237L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("1o5qd19d4q1mm", 32) ^ 2587121217807648470L)
                                                   );
                                                   var13 = -1226849253;
                                                   var13 = com.nnpg.aliceclient.access.b.aa.bc(var13, 1118214045);
                                             }
                                          }
                                       case 1377486289:
                                          this.h(var15);
                                          var13 = -1518316111;
                                          var13 = com.nnpg.aliceclient.access.b.aa.aX(var13, 1636502643);
                                          continue label243;
                                       case 1377486290:
                                          if (var17 != 0) {
                                             var13 = 657664529;
                                             var13 = com.nnpg.aliceclient.access.b.aa.aV(var13, -1877153807);
                                          } else {
                                             var13 = -1612304537;
                                             var13 = com.nnpg.aliceclient.access.b.aa.aU(var13, 2126111709);
                                          }
                                          break;
                                       case 1377486291:
                                          this.O(var15);
                                          var13 = -1518316111;
                                          var13 = com.nnpg.aliceclient.access.b.aa.aW(var13, 727655842);
                                          continue label243;
                                       case 1377486292:
                                       default:
                                          var15.toggle();
                                          var13 = -1518316111 + (-1936482495) - 391634174;
                                          continue label243;
                                    }
                                 }
                              case 1656549638:
                                 return false;
                           }
                        }
                     case 448534518:
                        int[] var80 = new int[4];
                        var80[0] = this.aa;
                        var80[1] = this.ab;
                        var80[2] = this.ac;
                        var80[3] = this.ad;
                        if (!R(var3, var5, var80)) {
                           var13 = -604880349;
                           var13 = com.nnpg.aliceclient.access.b.aa.bj(var13, 1220151140);
                        } else {
                           var13 = (-85564742) * (1712314483) - (-487247455);
                        }
                        continue;
                     case 448534519:
                        var10 = 0;
                        var13 = -916179206
                           - (-399335389)
                           - -1700009423
                           - (-1226116237)
                           + (-1456291);
                        break;
                     case 448534520:
                        var10 = 0;
                        var13 = -1096615448;
                        var13 = com.nnpg.aliceclient.access.b.aa.bl(var13, -777447623);
                        break;
                     case 448534521:
                        if (this.am(var3, var5)) {
                           var13 = Math.max(-1726451133 + (-1543575790) + (-2042128397), 97352334)
                              - (-351182176);
                        } else {
                           var13 = (
                                 Math.max(-671513711, 254081583)
                                    ^ -88962426
                                    ^ -460889704
                              )
                              - (-1374563788)
                              - 1212360460;
                        }
                        continue;
                  }

                  while (true) {
                     switch (var13) {
                        case -1887141747:
                           this.N(var10);
                           return (boolean)(1);
                        case -1887141746:
                           var10++;
                           var13 = -916179206;
                           var13 = com.nnpg.aliceclient.access.b.aa.bC(var13, 1019713788);
                           break;
                        case -1887141745:
                           int[] var14 = this.ak();
                           if (var14 != null) {
                              var13 = (
                                       Math.max((-1692924480) + (-226864319), -1654602494)
                                          - (250522639)
                                    )
                                    * -819888019
                                 - -553102781;
                           } else {
                              var13 = -1293537491;
                              var13 = com.nnpg.aliceclient.access.b.aa.br(var13, 1636745902);
                           }

                           while (true) {
                              switch (var13) {
                                 case -2007446222:
                                    String var11 = GuiDraw.ellipsize(
                                       this.T.title,
                                       Math.round(
                                          (
                                                this.W()
                                                   - this.X()
                                                   - (20)
                                                   - 24
                                                   - (22)
                                             )
                                             / Float.intBitsToFloat(1067869798)
                                       ),
                                       (boolean)(1)
                                    );
                                    int[] var12 = this.al(var11);
                                    int[] var10002 = new int[4];
                                    var10002[0] = var12[0] - 2;
                                    var10002[1] = var12[1] - (2);
                                    var10002[2] = var12[2] + 4;
                                    var10002[3] = var12[2] + 4;
                                    if (R(var3, var5, var10002)) {
                                       var13 = -1207043158;
                                       var13 = com.nnpg.aliceclient.access.b.aa.bt(var13, -510534458);
                                       switch (var13) {
                                          case -1698804275:
                                             ci.t(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("87qrpb8ceicrk", 32) ^ -4892183142335958156L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("dcabkogdk1lap", 32) ^ -7606451385009121959L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("756gu9vkis7jm", 32) ^ 3657800650918338166L),
                                                Float.intBitsToFloat(1065353216),
                                                Float.intBitsToFloat(-1082130432),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("71vl6231tofrd", 32) ^ 3530441748840726381L)
                                             );
                                          case -1698804274:
                                          default:
                                             Module var77 = this.T;
                                             if (!this.T.favorite) {
                                                var13 = 672439647;
                                                var13 = com.nnpg.aliceclient.access.b.aa.bv(var13, -1212839993);
                                             } else {
                                                var13 = -1869356087;
                                                var13 = com.nnpg.aliceclient.access.b.aa.bu(var13, 1907597001);
                                             }

                                             int var10001;
                                             switch (var13) {
                                                case -2029681463:
                                                   var10001 = 0;
                                                   var13 = -287164712
                                                         * -1008290897
                                                         / (12)
                                                         * 613618417
                                                      - (-277874231);
                                                   break;
                                                case -2029681462:
                                                   uj.a();
                                                   fg.e(2);
                                                case -2029681464:
                                                default:
                                                   var10001 = 1;
                                                   var13 = (-287164712)
                                                         * (-1008290897)
                                                         / 12
                                                         * (613618417)
                                                      - (-277874231);
                                             }

                                             switch (var13) {
                                                case -1819760346:
                                                   eH.o(
                                                      2,
                                                      (boolean)((int)151680964L ^ true),
                                                      0,
                                                      -4027,
                                                      (boolean)(0),
                                                      -1
                                                   );
                                                   mD.g(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("cak7na8huvda6", 32) ^ -8860278859712449210L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("e13dfh2a8ji6k", 32) ^ 6880848806834456788L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("adig2k9n4cred", 32) ^ -7405603740599292467L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("e6btuajtj4o4o", 32) ^ 6687773243869388952L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("eflschvnvq929", 32) ^ -1740768181120850871L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("9daovhhj62mth", 32) ^ -7589938059129300047L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("flt28pjfgqf8d", 32) ^ -4245688503950820083L)
                                                   );
                                                case -1819760347:
                                                default:
                                                   var77.favorite = (boolean)var10001;
                                                   return (boolean)(1);
                                             }
                                       }
                                    }

                                    var13 = -193531278;
                                    var13 = com.nnpg.aliceclient.access.b.aa.bs(var13, -418899224);
                                    continue label243;
                                 case -2007446221:
                                    ly.u(Double.longBitsToDouble(Long.parseUnsignedLong("8kra4uq051hau", 32) ^ -3862605279894911650L));
                                 case -2007446223:
                                    this.T.toggle();
                                    return (boolean)((int)-1025944208L ^ true);
                                 case -2007446220:
                                 default:
                                    if (R(var3, var5, var14)) {
                                       var13 = (617543118) * (-1175335061) + -2010612201;
                                    } else {
                                       var13 = (-1293537491)
                                          + -1700499309
                                          - 1935064764
                                          + -991205669
                                          + -382106285;
                                    }
                              }
                           }
                        case -1887141744:
                           if (var10 >= A.length) {
                              var13 = 276737764;
                              var13 = com.nnpg.aliceclient.access.b.aa.bz(var13, -449589558);
                              continue label243;
                           }

                           var13 = Math.max(-807306794, 846460195) * -805590953 + -1427359312;
                           break;
                        case -1887141743:
                           this.V = ph.values()[var10];
                           this.W = 0;
                           return true;
                        case -1887141742:
                           ly.v(2, Float.intBitsToFloat(-1082130432));
                           var13 = 401567707;
                           var13 = com.nnpg.aliceclient.access.b.aa.aQ(var13, 429172673);
                           break;
                        case -1887141741:
                           if (R(var3, var5, this.aj(var10))) {
                              var13 = -1725324457;
                              var13 = com.nnpg.aliceclient.access.b.aa.bo(var13, -303354761);
                           } else {
                              var13 = Math.max((-1380037540) + 511005547, -1896836043)
                                    + (471592280)
                                 ^ 1741360520;
                           }
                           break;
                        case -1887141740:
                           if (this.T == null) {
                              var13 = -193531278;
                              var13 = com.nnpg.aliceclient.access.b.aa.bp(var13, 599760054);
                              continue label243;
                           }

                           var13 = 1034835687;
                           var13 = com.nnpg.aliceclient.access.b.aa.bq(var13, 828087531);
                           break;
                        case -1887141739:
                           if (R(var3, var5, this.ah(var10))) {
                              var13 = -419730111;
                              var13 = com.nnpg.aliceclient.access.b.aa.bB(var13, 1836527097);
                           } else {
                              var13 = -815593419;
                              var13 = com.nnpg.aliceclient.access.b.aa.bA(var13, 578355480);
                           }
                           break;
                        case -1887141738:
                        default:
                           if (var10 < (3)) {
                              var13 = 2135177834;
                              var13 = com.nnpg.aliceclient.access.b.aa.bn(var13, 568568157);
                           } else {
                              var13 = 675970957;
                              var13 = com.nnpg.aliceclient.access.b.aa.bm(var13, -1531617142);
                           }
                           break;
                        case -1887141737:
                           var10++;
                           var13 = -1096615448 / 2 ^ 1356201058;
                     }
                  }
               }
         }
      }
   }

   private void N(int var1) {
      int var2 = -481079081;
      var2 = com.nnpg.aliceclient.access.b.aa.eH(var2, -1336407401);

      while (true) {
         switch (var2) {
            case 1104698475:
               this.client.setScreen(new HudEditorScreen(this));
               var2 = 1026871025;
               var2 = com.nnpg.aliceclient.access.b.aa.eG(var2, -1392194103);
               break;
            case 1104698476:
               Keybind.fromKeys(-1, 0);
               jA.a();
               return;
            case 1104698477:
               return;
            case 1104698478:
            default:
               switch (var1) {
                  case 0:
                     var2 = 2042366745;
                     var2 = com.nnpg.aliceclient.access.b.aa.eC(var2, 1541312532);
                     continue;
                  case 1:
                     var2 = Math.max(
                           -220280927
                              / (13)
                              / 7
                              * 532197771,
                           1329809486
                        )
                        - 225111005;
                     continue;
                  default:
                     var2 = -1351878200;
                     var2 = com.nnpg.aliceclient.access.b.aa.eD(var2, -1420487980);
                     continue;
               }
            case 1104698479:
               this.q(E);
               var2 = (1026871025) + (-726604002) ^ 1346234978;
               break;
            case 1104698480:
               this.q(F);
               var2 = (1026871025) + -726604002 ^ 1346234978;
               break;
            case 1104698481:
               this.M();
               if (this.client != null) {
                  var2 = -737331200;
                  var2 = com.nnpg.aliceclient.access.b.aa.eF(var2, 1036063656);
               } else {
                  var2 = 1026871025;
                  var2 = com.nnpg.aliceclient.access.b.aa.eE(var2, 1727148648);
               }
         }
      }
   }

   public void O(Module var1) {
      int var2 = -28682632 / 9 * -167828983 ^ -828183176;

      while (true) {
         switch (var2) {
            case 1901573374:
               ln.v(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ad5277kjvaa3g", 32) ^ -7389202760619186064L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7sqjfsokslnqr", 32) ^ -4496158243641696421L)
               );
               return;
            case 1901573375:
               return;
            case 1901573376:
               this.client.setScreen(new ModuleScreen(var1, this, this.H));
               var2 = (-1546514785 ^ 735975477 ^ -1625211504 ^ -1501498535)
                     / 15
                  + (1989173837);
               break;
            case 1901573377:
            default:
               this.M();
               if (this.client != null) {
                  var2 = Math.max(
                           -922781931 ^ -1508454594 ^ 1564466919, 1628957686
                        )
                        / 12
                     ^ 2034296489;
               } else {
                  var2 = (-1546514785 ^ 735975477 ^ -1625211504 ^ -1501498535)
                        / 15
                     + 1989173837;
               }
         }
      }
   }

   public boolean mouseReleased(Click click) {
      int var3 = -2047873532;
      var3 = com.nnpg.aliceclient.access.b.aa.U(var3, -428728953);
      WList var2;
      switch (var3) {
         case 601329190:
         default:
            var2 = this.L();
            if (var2 != null) {
               var3 = Math.max(
                     Math.max(-78282652 - (-517070167), -715312847),
                     -1568221978
                  )
                  ^ 1005567677;
            } else {
               var3 = -725224576;
               var3 = com.nnpg.aliceclient.access.b.aa.S(var3, 1777681605);
            }
            break;
         case 601329191:
            return (boolean)dz.h(
               Double.longBitsToDouble(Long.parseUnsignedLong("5t3kdppv1tjdr", 32) ^ 2201853185849478587L),
               Double.longBitsToDouble(Long.parseUnsignedLong("5aakajstmbpdg", 32) ^ -1523753107410524752L),
               5
            );
      }

      while (true) {
         switch (var3) {
            case 566813444:
               ua.e(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1281ej71d98j5", 32) ^ 3373247358834090597L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8lskh0jhuq4h8", 32) ^ 3819774884153463336L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("81734a6ovq93t", 32) ^ 4570138023915496573L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cskvp07v91ugo", 32) ^ 8193165934078261784L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f84did1emm2et", 32) ^ -859709892537415203L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d2d5tum1gjpht", 32) ^ 7981713301770462781L)
               );
               eJ.a();
            case 566813446:
            default:
               var2.mouseReleased(click.x(), click.y(), click.button());
               var3 = -725224576;
               var3 = com.nnpg.aliceclient.access.b.aa.T(var3, 127345770);
               break;
            case 566813445:
               return (boolean)(1);
         }
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      int var7 = -1388463570;
      var7 = com.nnpg.aliceclient.access.b.aa.X(var7, -2015131323);
      WList var6;

      var7 = switch (var7) {
         default -> {
            var6 = this.L();
            if (var6 != null) {
               var7 = 1029089482;
               yield com.nnpg.aliceclient.access.b.aa.V(var7, 1032403735);
            } else {
               yield (-1478503440 + -1865001568) / 13
                     + 629961140
                     - -1203125471
                  ^ 1438083930;
            }
         }
         case 1622305814 -> throw null;
      };

      while (true) {
         switch (var7) {
            case 606608875:
               return (boolean)((int)-1806087800L ^ true);
            case 606608876:
               VelocityBridge.shouldCancelFishingRod();
               rb.j(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(1073741824));
            case 606608874:
            default:
               var6.mouseDragged(click.x(), click.y(), click.button());
               var7 = -1478503440;
               var7 = com.nnpg.aliceclient.access.b.aa.W(var7, -521277744);
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      int var11 = 1263835738;
      var11 = com.nnpg.aliceclient.access.b.aa.E(var11, -1860806136);

      while (true) {
         int var10000;
         switch (var11) {
            case -1587827815:
               throw null;
            case -1587827814:
               var10000 = 0;
               var11 = (-282710060) * 533128935 - 483300769;
               break;
            case -1587827813:
            default:
               if (verticalAmount > Double.longBitsToDouble(Long.parseUnsignedLong("6a93qtv583tcg", 32) ^ 7288085267305592208L)) {
                  var11 = (
                           (-338540011)
                              + (-543908012)
                              - 112800076
                              + (1062006224)
                        )
                        / (11)
                     + -1593896731;
               } else {
                  var11 = 1311557439 / (13) ^ -1487349161;
               }
               continue;
            case -1587827812:
               var10000 = 1;
               var11 = -282710060 * (533128935) - 483300769;
               break;
            case -1587827811:
               var10000 = -1;
               var11 = -282710060 * 533128935 - (483300769);
               break;
            case -1587827810:
               if (verticalAmount < Double.longBitsToDouble(Long.parseUnsignedLong("1iof5bbuut4ng", 32) ^ 1828995102659220208L)) {
                  var11 = (-79164624) * -1583618735 ^ 1216795052;
               } else {
                  var11 = 1255372602;
                  var11 = com.nnpg.aliceclient.access.b.aa.x(var11, 704993378);
               }
               continue;
         }

         int var9;

         var11 = switch (var11) {
            default -> {
               var9 = var10000;
               if (this.an(mouseX, mouseY)) {
                  yield Math.max(
                           ((-914618748) - (-916933736)) * 271963949,
                           665551815
                        )
                        / (9)
                     ^ 1527120050;
               } else {
                  var11 = 1852375100;
                  yield com.nnpg.aliceclient.access.b.aa.y(var11, -1670773496);
               }
            }
            case -1483273556 -> throw null;
         };

         while (true) {
            switch (var11) {
               case 1601069897:
                  WList var12 = this.L();
                  if (var12 != null) {
                     var11 = -1204428123;
                     var11 = com.nnpg.aliceclient.access.b.aa.A(var11, 1573284919);
                  } else {
                     var11 = -1541504349;
                     var11 = com.nnpg.aliceclient.access.b.aa.z(var11, 147041133);
                  }

                  while (true) {
                     switch (var11) {
                        case -921088978:
                           var10000 = 1;
                           var11 = -899576814;
                           var11 = com.nnpg.aliceclient.access.b.aa.C(var11, 1274960049);
                           break;
                        case -921088977:
                           return vS.t(
                              (boolean)((int)-594309863L ^ true),
                              Double.longBitsToDouble(Long.parseUnsignedLong("e4l28nhlueq19", 32) ^ -2138003948992763863L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("b39lav6qcqct0", 32) ^ -5645637093405412448L)
                           );
                        case -921088976:
                        default:
                           if (var12.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount)) {
                              var11 = -688537493;
                              var11 = com.nnpg.aliceclient.access.b.aa.B(var11, -565652193);
                           } else {
                              var11 = Math.max(-1541504349, -1752829257) / (6)
                                 ^ 968264768;
                           }
                           continue;
                        case -921088975:
                           var10000 = 0;
                           var11 = -899576814;
                           var11 = com.nnpg.aliceclient.access.b.aa.D(var11, -146623375);
                     }

                     switch (var11) {
                        case 32039404:
                        default:
                           return (boolean)var10000;
                        case 32039405:
                           throw null;
                     }
                  }
               case 1601069898:
                  if (this.am(mouseX, mouseY)) {
                     var11 = (384120986 * (-369960531) ^ 1214308552)
                        - -906880156
                        + (-263498793);
                  } else {
                     var11 = (-1546001879) / (10) ^ -1448698292;
                  }
                  break;
               case 1601069899:
               default:
                  int var10 = this.m().size();
                  this.W = iC.g(
                     this.ac, this.ad, 0, var10, 0, this.W + var9 * 37
                  )[3];
                  return (boolean)(1);
               case 1601069900:
                  eJ.c(Double.longBitsToDouble(Long.parseUnsignedLong("anag9ji6b031s", 32) ^ -7756876840212362180L));
                  uC.b(-1, 10, 0);
                  return (boolean)(1);
               case 1601069901:
                  this.X = iC.g(
                     this.ac,
                     this.ad,
                     this.p().size(),
                     0,
                     this.X + var9 * (20),
                     0
                  )[0];
                  return (boolean)(1);
            }
         }
      }
   }

   public boolean keyPressed(KeyInput input) {
      int var6 = 1928039178 / 13 + (-1966170021) - 53523808
         ^ -336346106;

      while (true) {
         switch (var6) {
            case 2072457642:
               bi.y(
                  15,
                  1000,
                  (boolean)((int)-1787639826L ^ true),
                  (boolean)((int)1430908403L ^ true),
                  (boolean)(1),
                  (boolean)((int)-290614212L ^ true),
                  false,
                  16
               );
               var6 = 1986788392;
               var6 = com.nnpg.aliceclient.access.b.aa.aw(var6, 661544142);
               break;
            case 2072457643:
            default:
               int var2 = input.key();
               int var3 = input.modifiers();
               WList var4 = this.L();
               if (!this.L.isFocused()) {
                  var6 = -1052166638;
                  var6 = com.nnpg.aliceclient.access.b.aa.ax(var6, 670849970);
               } else {
                  var6 = (
                        Math.max(
                              ((-1080054333) - (1869619713)) * (-1100362061),
                              -303429735
                           )
                           ^ -1054710396
                     )
                     + (-1555112228);
               }

               while (true) {
                  int var10000;
                  switch (var6) {
                     case -803782408:
                     default:
                        if (var4 != null) {
                           var6 = -1526639469;
                           var6 = com.nnpg.aliceclient.access.b.aa.ay(var6, -1954565274);
                        } else {
                           var6 = Math.max(Math.max(546598636, -994245736), 2034789461)
                              - -1456395429;
                        }
                        continue;
                     case -803782407:
                        var10000 = 1;
                        var6 = -222522955;
                        var6 = com.nnpg.aliceclient.access.b.aa.az(var6, 1252322188);
                        break;
                     case -803782406:
                        var10000 = 0;
                        var6 = (-222522955) * 1498702909
                           + 2110094979
                           - (523028462)
                           + -1284425635;
                        break;
                     case -803782405:
                        if (var4.isFocused()) {
                           var6 = (
                                 Math.max(
                                       ((-1080054333) - 1869619713) * -1100362061,
                                       -303429735
                                    )
                                    ^ -1054710396
                              )
                              + (-1555112228);
                        } else {
                           var6 = Math.max(Math.max(546598636, -994245736), 2034789461)
                              - -1456395429;
                        }
                        continue;
                     case -803782404:
                        lo.c(0);
                        return (boolean)NukerBridge.breakCooldown(2);
                  }

                  int var5;
                  switch (var6) {
                     case 1313299218:
                        throw null;
                     case 1313299219:
                     default:
                        var5 = var10000;
                        if (var2 == (256)) {
                           var6 = -716893773;
                           var6 = com.nnpg.aliceclient.access.b.aa.aB(var6, 1658193506);
                        } else {
                           var6 = -204374948;
                           var6 = com.nnpg.aliceclient.access.b.aa.aA(var6, 2066926095);
                        }
                  }

                  while (true) {
                     switch (var6) {
                        case 1660834260:
                           if (var4.keyPressed(var2, var3)) {
                              var6 = 261725822;
                              var6 = com.nnpg.aliceclient.access.b.aa.aJ(var6, -1910751834);
                           } else {
                              var6 = Math.max(1560937609 * -1223400199, -2107733432)
                                 - (1329175393);
                           }
                           break;
                        case 1660834261:
                           if (this.L.keyPressed(var2, var3)) {
                              var6 = Math.max(
                                    Math.max(-217974133 + (-390821735), -1431663217)
                                       / (13),
                                    396760754
                                 )
                                 ^ 1968719717;
                           } else {
                              var6 = -567284977;
                              var6 = com.nnpg.aliceclient.access.b.aa.aG(var6, -1718585914);
                           }
                           break;
                        case 1660834262:
                           var4.keyPressed(var2, var3);
                           var4.unfocus();
                           var6 = Math.max(-1633194659, 448101616)
                                    * (-1182118487)
                                    / 10
                                 + (2079992243)
                              ^ 517539208;
                           break;
                        case 1660834263:
                           return (boolean)((int)-1210123417L ^ true);
                        case 1660834264:
                           return (boolean)(1);
                        case 1660834265:
                           var4.unfocus();
                           var6 = -78170528 / 14 - (-1666417884);
                           break;
                        case 1660834266:
                           ob.a();
                           my.E(
                              0,
                              Long.parseUnsignedLong("bfjehfb985ns5", 32) ^ -5202271669095047291L,
                              Long.parseUnsignedLong("78dv3m5hjnl1h", 32) ^ 8374412383132309465L,
                              Long.parseUnsignedLong("240ktlv2q795d", 32) ^ 2450694525503644873L,
                              Long.parseUnsignedLong("5o213gdo5fsl5", 32) ^ 6631589498735555236L,
                              false
                           );
                           var6 = (1248078399) - 570598764 - -1022962653;
                           break;
                        case 1660834267:
                           if ((var3 & (2)) != 0) {
                              var6 = Math.max(
                                       Math.max((1919653532) / 12, 369286463),
                                       -1495537564
                                    )
                                    / (5)
                                 + 1586976976;
                           } else {
                              var6 = -1985314057;
                              var6 = com.nnpg.aliceclient.access.b.aa.aF(var6, 1532053947);
                           }
                           break;
                        case 1660834268:
                           if (var4 != null) {
                              var6 = (
                                    (-1957815208) / 8 - -220306666
                                       ^ -2126192805
                                 )
                                 + (-483487061);
                           } else {
                              var6 = -78170528 / (14) - (-1666417884);
                           }
                           break;
                        case 1660834269:
                           if (var4 != null) {
                              var6 = -736965721;
                              var6 = com.nnpg.aliceclient.access.b.aa.aI(var6, -1405344098);
                           } else {
                              var6 = 1560937609;
                              var6 = com.nnpg.aliceclient.access.b.aa.aH(var6, -724549994);
                           }
                           break;
                        case 1660834270:
                           if (var2 == 70) {
                              var6 = (Math.max(1208569380 - 503094371, -751477707) + -1489457830)
                                    * -864426943
                                 ^ 32137216;
                           } else {
                              var6 = ((-1985314057) + (-2013095066)) / 14
                                 - -493137512
                                 + (1146514023);
                           }
                           break;
                        case 1660834271:
                           return (boolean)((int)-1418694673L ^ true);
                        case 1660834272:
                           return super.keyPressed(input);
                        case 1660834273:
                           this.L.keyPressed(var2, var3);
                           if (var4 != null) {
                              var6 = 498246169;
                              var6 = com.nnpg.aliceclient.access.b.aa.aE(var6, -1126860582);
                           } else {
                              var6 = -1633194659;
                              var6 = com.nnpg.aliceclient.access.b.aa.aD(var6, -1554385987);
                           }
                           break;
                        case 1660834274:
                        default:
                           if (var5 != 0) {
                              var6 = 1838405549
                                    + 924948514
                                    + (-155458948)
                                 ^ -108067926;
                           } else {
                              var6 = -204374948;
                              var6 = com.nnpg.aliceclient.access.b.aa.aC(var6, 1153804425);
                           }
                           break;
                        case 1660834275:
                           this.L.focus();
                           return true;
                     }
                  }
               }
         }
      }
   }

   public boolean charTyped(CharInput input) {
      int var3 = -1571205580;
      var3 = com.nnpg.aliceclient.access.b.aa.gW(var3, -326112901);

      while (true) {
         switch (var3) {
            case 489193516:
               Color.clamp(5);
               var3 = Math.max(1142261316, 1517869132) * (-1705404455)
                     - -762024965
                  ^ 1110263811;
               break;
            case 489193517:
            default:
               WList var2 = this.L();
               if (var2 != null) {
                  var3 = Math.max((1123172514) * (167022835), -2066295333)
                     - (-1558759578);
               } else {
                  var3 = -2146313840;
                  var3 = com.nnpg.aliceclient.access.b.aa.gT(var3, -941669302);
               }

               while (true) {
                  switch (var3) {
                     case 2040480350:
                        if (!this.L.isFocused()) {
                           var3 = -893924582;
                           var3 = com.nnpg.aliceclient.access.b.aa.gU(var3, -631922462);
                        } else {
                           var3 = 2109975676 + 953997331 ^ -817903892;
                        }
                        break;
                     case 2040480352:
                     default:
                        if (var2.isFocused()) {
                           var3 = (-1877472077)
                                 + (1415491372)
                                 + (951998036)
                                 - -5677746
                              ^ 1679095425;
                        } else {
                           var3 = 133860651
                                 / (7)
                                 / 6
                                 * 569105523
                              + 1933616956;
                        }
                        break;
                     case 2040480353:
                        eM.m(-1, 8);
                     case 2040480351:
                        if (!Character.isISOControl(input.codepoint())) {
                           var3 = Math.max(
                                 Math.max((-131267244) / (9), 1711256130)
                                    * (1527505361),
                                 722671245
                              )
                              - (-1317809109);
                        } else {
                           var3 = 2109975676;
                           var3 = com.nnpg.aliceclient.access.b.aa.gV(var3, 1341459429);
                        }
                        break;
                     case 2040480354:
                        this.L.focus();
                        var3 = (2109975676) + 953997331 ^ -817903892;
                        break;
                     case 2040480355:
                        return this.L.charTyped(input.codepoint(), input.modifiers());
                     case 2040480356:
                        return var2.charTyped(input.codepoint(), input.modifiers());
                  }
               }
         }
      }
   }

   private e P(double var1) {
      int var6 = (1333129308) * (-722176099) - 611502965;

      while (true) {
         switch (var6) {
            case -1320394505:
            default:
               int var3 = this.S() - this.X;
               Iterator var4 = this.p().iterator();
               var6 = 128891592 - 1558041333 ^ -135272994;

               label44:
               while (true) {
                  e var5;
                  switch (var6) {
                     case 1564410379:
                        rR.h(Double.longBitsToDouble(Long.parseUnsignedLong("39miojkcftrf2", 32) ^ 3808453866647645666L));
                     case 1564410381:
                     default:
                        if (var4.hasNext()) {
                           var6 = Math.max(
                                 Math.max(-664794637, 714731033) * (1098166111),
                                 -825752915
                              )
                              + 403214279;
                        } else {
                           var6 = (743458991) / 6 + 1440500549;
                        }
                        continue;
                     case 1564410380:
                        return null;
                     case 1564410382:
                        var5 = (e)var4.next();
                        if (var5 == E) {
                           var6 = 988851204;
                           var6 = com.nnpg.aliceclient.access.b.aa.dO(var6, 1705646411);
                        } else {
                           var6 = (716911007) / (15) * (1779604665)
                                 - (1176586352)
                              ^ -1350755740;
                        }
                  }

                  while (true) {
                     switch (var6) {
                        case -1180033365:
                           if (var1 < var3 + (20)) {
                              var6 = 1047254774;
                              var6 = com.nnpg.aliceclient.access.b.aa.dR(var6, 223935241);
                           } else {
                              var6 = 1385391898 / 5 + 1136909171
                                 ^ -303193486;
                           }
                           break;
                        case -1180033364:
                           var3 += 20;
                           var6 = 128891592;
                           var6 = com.nnpg.aliceclient.access.b.aa.dS(var6, 434253120);
                           continue label44;
                        case -1180033363:
                           return var5;
                        case -1180033362:
                           gt.j(
                              Double.longBitsToDouble(Long.parseUnsignedLong("c8ofgdpohi9qt", 32) ^ -319209741432051875L),
                              Float.intBitsToFloat(0),
                              Float.intBitsToFloat(1056964608),
                              Float.intBitsToFloat(-1082130432)
                           );
                           return null;
                        case -1180033361:
                           if (var1 >= var3) {
                              var6 = -259061935;
                              var6 = com.nnpg.aliceclient.access.b.aa.dQ(var6, 217374332);
                           } else {
                              var6 = 1385391898;
                              var6 = com.nnpg.aliceclient.access.b.aa.dP(var6, 669085704);
                           }
                           break;
                        case -1180033360:
                        default:
                           var3 += 16;
                           var6 = (716911007) / 15 * 1779604665
                                 - (1176586352)
                              ^ -1350755740;
                     }
                  }
               }
            case -1320394504:
               jA.k(-1);
               GrimCombatCoordinator.pp$2ef9c39d$externalActionAvailable();
               var6 = 334298572;
               var6 = com.nnpg.aliceclient.access.b.aa.dN(var6, -201337896);
         }
      }
   }

   private Module Q(double var1, double var3) {
      int var7 = (1327921126) * (-1807771695) + (417019795) ^ -1534481667;

      while (true) {
         switch (var7) {
            case 1159491236:
            default:
               if (!this.an(var1, var3)) {
                  var7 = -1662319599;
                  var7 = com.nnpg.aliceclient.access.b.aa.dy(var7, 927659144);
               } else {
                  var7 = 76291909 * (-1964140239) ^ -2021697648;
               }
               break;
            case 1159491238:
               sk.h(Float.intBitsToFloat(1120403456), Float.intBitsToFloat(-1049624576));
               cg.g(
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("5mesv58lcjdqp", 32) ^ 1962337066105288537L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("291aj73p12dni", 32) ^ -7244792921511086350L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("21ut5plf6gdjq", 32) ^ 2237063941390349946L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7f4onu38djin3", 32) ^ -5206416321153479965L)
               );
            case 1159491237:
               List var5 = this.m();
               int var6 = iC.l(var1, var3, var5.size(), this.aa, this.ab, this.ac, this.ad, this.W);
               if (var6 >= 0) {
                  var7 = -1809544353;
                  var7 = com.nnpg.aliceclient.access.b.aa.dA(var7, -966522961);
               } else {
                  var7 = -982472722;
                  var7 = com.nnpg.aliceclient.access.b.aa.dz(var7, 564349600);
               }

               while (true) {
                  switch (var7) {
                     case 210923973:
                        return (Module)var5.get(var6);
                     case 210923974:
                        return AutoTotemContract.module();
                     case 210923975:
                        return null;
                     case 210923976:
                  }

                  if (var6 >= var5.size()) {
                     var7 = -982472722;
                     var7 = com.nnpg.aliceclient.access.b.aa.dB(var7, 150172618);
                  } else {
                     var7 = -1888385191 * (1530116197) / (16)
                        - (-266705891);
                  }
               }
            case 1159491239:
               return null;
         }
      }
   }

   private static boolean R(double var0, double var2, int[] var4) {
      int var5 = Math.max(
            (-1356753131 + -2006402412 + -2085725040) * 851086925,
            1887098431
         )
         + -148712949;

      while (true) {
         int var10000;
         switch (var5) {
            case 1866258224:
            default:
               if (var0 >= var4[0]) {
                  var5 = 1881943053;
                  var5 = com.nnpg.aliceclient.access.b.aa.bO(var5, 1249286108);
               } else {
                  var5 = -1207994295;
                  var5 = com.nnpg.aliceclient.access.b.aa.bN(var5, 1308244857);
               }
               continue;
            case 1866258225:
               var10000 = 0;
               var5 = (
                     Math.max(
                           (-358863560) * (2032631053) - 551055409, 1474496771
                        )
                        ^ 1315056596
                  )
                  + (-40587206);
               break;
            case 1866258226:
               var10000 = 1;
               var5 = -358863560;
               var5 = com.nnpg.aliceclient.access.b.aa.bT(var5, 594714197);
               break;
            case 1866258227:
               if (var0 < var4[0] + var4[2]) {
                  var5 = Math.max(-1059973357, 937792382) * (518578949)
                     + 1878504095
                     - -1501220240
                     - 1906984047;
               } else {
                  var5 = -1207994295;
                  var5 = com.nnpg.aliceclient.access.b.aa.bP(var5, 398808540);
               }
               continue;
            case 1866258228:
               if (var2 < var4[1] + var4[3]) {
                  var5 = Math.max(
                        -616778728 / 5 * (-1200493639), 307586550
                     )
                     - (-1558671676);
               } else {
                  var5 = -1207994295;
                  var5 = com.nnpg.aliceclient.access.b.aa.bS(var5, 43080267);
               }
               continue;
            case 1866258229:
               as.I((boolean)((int)-848164266L ^ true), (boolean)(0), 3, 1);
               cR.g(-1, -1, (boolean)(0));
               return vS.A(Double.longBitsToDouble(Long.parseUnsignedLong("asupsuta66c50", 32) ^ -5874034256004304736L), -6);
            case 1866258230:
               if (var2 >= var4[1]) {
                  var5 = -230939711;
                  var5 = com.nnpg.aliceclient.access.b.aa.bR(var5, -1332690369);
               } else {
                  var5 = -1207994295;
                  var5 = com.nnpg.aliceclient.access.b.aa.bQ(var5, 1651154729);
               }
               continue;
         }

         switch (var5) {
            case 644139181:
            default:
               return (boolean)var10000;
            case 644139182:
               throw null;
         }
      }
   }

   private int S() {
      return this.ab + 40 + (4);
   }

   private int T() {
      return this.ab + this.ad - 12 - (2);
   }

   private int U() {
      return this.aa + (12);
   }

   private int V() {
      return this.U()
         + Math.clamp(
            this.ac * 16 / 100, 88, 122
         );
   }

   private int W() {
      return this.aa + this.ac - (12) - (4);
   }

   private int X() {
      return this.W()
         - Math.clamp(this.ac * (35) / 100, 160, 252);
   }

   private int Y() {
      return this.V() + (14);
   }

   private int Z() {
      return this.X() - (16);
   }

   private int aa() {
      return this.S() + (40);
   }

   private int ab() {
      int var1 = (1925254456) / (4)
            - 836622782
            + (-625548368)
            - -1533823984
         ^ 1108039620;

      while (true) {
         int var10000;
         switch (var1) {
            case 1660866290:
               throw null;
            case 1660866291:
               var10000 = 2;
               var1 = 252792951;
               var1 = com.nnpg.aliceclient.access.b.aa.aO(var1, -1175962884);
               break;
            case 1660866292:
            default:
               if (this.Z() - this.Y() >= (220)) {
                  var1 = (-2101463870) * (1162787627) - (-526793821);
               } else {
                  var1 = 233442974;
                  var1 = com.nnpg.aliceclient.access.b.aa.aN(var1, 432639078);
               }
               continue;
            case 1660866293:
               var10000 = 1;
               var1 = 252792951;
               var1 = com.nnpg.aliceclient.access.b.aa.aP(var1, 2070023152);
         }

         switch (var1) {
            case -1985738230:
               pv.a();
            case -1985738229:
            default:
               return var10000;
         }
      }
   }

   private int[] ac(int var1) {
      return iC.h(var1, this.aa, this.ab, this.ac, this.ad, this.W);
   }

   private int ad(int var1) {
      return iC.g(this.ac, this.ad, 0, var1, 0, 0)[5];
   }

   private int ae(int var1) {
      return iC.g(this.ac, this.ad, 0, var1, 0, this.W)[3];
   }

   private int af(List<e> var1) {
      return iC.g(this.ac, this.ad, var1.size(), 0, 0, 0)[2];
   }

   private int ag(List<e> var1) {
      return iC.g(this.ac, this.ad, var1.size(), 0, this.X, 0)[0];
   }

   private int[] ah(int var1) {
      int var4 = (-1442837410 + 1815698317 + 429621946 ^ 648213010)
         - (1549123188);

      while (true) {
         switch (var4) {
            case -1390388670:
               gZ.i();
               cu.values();
               var4 = -1252643427;
               var4 = com.nnpg.aliceclient.access.b.aa.db(var4, -1157430853);
               break;
            case -1390388669:
            default:
               int var2 = this.Y();
               int var3 = 0;
               var4 = (Math.max(1335418784, 306378194) + (74661255))
                     / (13)
                  ^ 1244509720;

               while (true) {
                  switch (var4) {
                     case 1281008629:
                        int[] var10000 = new int[4];
                        var10000[0] = var2;
                        var10000[1] = this.S() + (19);
                        var10000[2] = UiFont.width(A[var1]) + (14);
                        var10000[3] = 14;
                        return var10000;
                     case 1281008630:
                        throw null;
                     case 1281008631:
                     default:
                        if (var3 < var1) {
                           var4 = 902202426;
                           var4 = com.nnpg.aliceclient.access.b.aa.dd(var4, 1447258047);
                        } else {
                           var4 = -1445677344;
                           var4 = com.nnpg.aliceclient.access.b.aa.dc(var4, -1397026842);
                        }
                        break;
                     case 1281008632:
                        var2 += UiFont.width(A[var3]) + (14) + 6;
                        var3++;
                        var4 = 1335418784;
                        var4 = com.nnpg.aliceclient.access.b.aa.de(var4, 2089535010);
                  }
               }
         }
      }
   }

   private int[] ai() {
      int var1 = this.aa
         + (16)
         + Math.round(UiFont.width("ALICE", (boolean)((int)-1229795933L ^ true)) * Float.intBitsToFloat(1070386381))
         + 16
         + UiFont.width("by tdungg \u2661")
         + (14);
      int var2 = this.aj(0)[0] - 10;
      int[] var10000 = new int[4];
      var10000[0] = var1;
      var10000[1] = this.ab + 10;
      var10000[2] = Math.max(0, var2 - var1);
      var10000[3] = 22;
      return var10000;
   }

   private int[] aj(int var1) {
      return iC.j(var1, this.aa, this.ab, this.ac);
   }

   private int[] ak() {
      int var1 = 400484148;
      var1 = com.nnpg.aliceclient.access.b.aa.hb(var1, -778383215);

      while (true) {
         switch (var1) {
            case 678640075:
            default:
               if (this.T == null) {
                  var1 = 1393845338;
                  var1 = com.nnpg.aliceclient.access.b.aa.ha(var1, 2134619990);
               } else {
                  var1 = -1721633639 + (-4976551) - 1840305598 - 49411430;
               }
               break;
            case 678640076:
               return null;
            case 678640077:
               throw null;
            case 678640078:
               return iC.k(this.aa, this.ab, this.ac);
         }
      }
   }

   private int[] al(String var1) {
      int var2 = this.X()
         + 10
         + Math.round(UiFont.width(var1, (boolean)((int)309895997L ^ true)) * Float.intBitsToFloat(1067869798))
         + 6;
      int[] var10000 = new int[3];
      var10000[0] = var2;
      var10000[1] = this.S() + 10;
      var10000[2] = 11;
      return var10000;
   }

   private boolean am(double var1, double var3) {
      int var5 = -1022052641;
      var5 = com.nnpg.aliceclient.access.b.aa.co(var5, -1355662554);

      while (true) {
         int var10000;
         switch (var5) {
            case -1017431079:
               var10000 = 1;
               var5 = (Math.max(831963756, 1430287874) ^ 321995212)
                  + -1865736133;
               break;
            case -1017431078:
               throw null;
            case -1017431077:
               if (var1 < this.V()) {
                  var5 = ((918552585) * (-2005951335) ^ 676497286 ^ 683330849)
                     + (1058435097);
               } else {
                  var5 = -189637034 * -1684638433 + (1145078130);
               }
               continue;
            case -1017431076:
               var10000 = 0;
               var5 = 831963756;
               var5 = com.nnpg.aliceclient.access.b.aa.cn(var5, -1088182336);
               break;
            case -1017431075:
               if (var3 < this.T()) {
                  var5 = -82148188;
                  var5 = com.nnpg.aliceclient.access.b.aa.cm(var5, 394076489);
               } else {
                  var5 = 246854963;
                  var5 = com.nnpg.aliceclient.access.b.aa.cl(var5, -240037294);
               }
               continue;
            case -1017431074:
            default:
               if (var1 >= this.U()) {
                  var5 = -1375985672;
                  var5 = com.nnpg.aliceclient.access.b.aa.cj(var5, -321798990);
               } else {
                  var5 = 246854963;
                  var5 = com.nnpg.aliceclient.access.b.aa.ci(var5, -1175146100);
               }
               continue;
            case -1017431073:
               if (var3 >= this.S()) {
                  var5 = Math.max(-1273892030 / (15), 1363105327)
                     - (-1844421638)
                     - -70009256;
               } else {
                  var5 = 246854963;
                  var5 = com.nnpg.aliceclient.access.b.aa.ck(var5, 574036008);
               }
               continue;
         }

         switch (var5) {
            case -683911159:
            default:
               return (boolean)var10000;
            case -683911158:
               throw null;
         }
      }
   }

   private boolean an(double var1, double var3) {
      int var5 = Math.max(935123700 ^ -1938815153 ^ 1638267375, 665538976)
         - 1613275101
         + (-608910747);

      while (true) {
         int var10000;
         switch (var5) {
            case -1556646878:
               var10000 = 1;
               var5 = Math.max(1884766906, -1196107510) / (6)
                     + (1801312285)
                     + 1471283314
                  ^ -1519985853;
               break;
            case -1556646877:
               var10000 = 0;
               var5 = Math.max(1884766906, -1196107510) / (6)
                     + 1801312285
                     + 1471283314
                  ^ -1519985853;
               break;
            case -1556646876:
               if (var1 < this.Z() + 2) {
                  var5 = ((-1186791898) - (1039049161)) * 515959405
                        - (-1374382733)
                     ^ 1957472235
                     ^ -896003093;
               } else {
                  var5 = Math.max((596332592) / (2), -1917356583)
                        * -1993164073
                     - (-1835390971);
               }
               continue;
            case -1556646875:
               dt.s(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(1065353216));
               return (boolean)bt.g(100, -1, Float.intBitsToFloat(-1069547520));
            case -1556646874:
               if (var3 >= this.aa()) {
                  var5 = 1841324270 + 896996153;
               } else {
                  var5 = 596332592;
                  var5 = com.nnpg.aliceclient.access.b.aa.h(var5, -378239529);
               }
               continue;
            case -1556646873:
               if (var3 < this.T()) {
                  var5 = -712870929;
                  var5 = com.nnpg.aliceclient.access.b.aa.j(var5, 319225415);
               } else {
                  var5 = 596332592;
                  var5 = com.nnpg.aliceclient.access.b.aa.i(var5, 379667249);
               }
               continue;
            case -1556646872:
            default:
               if (var1 >= this.Y()) {
                  var5 = Math.max(
                        Math.max(-1499229878, 1107084937) + (-1384893386),
                        1048511878
                     )
                     - -1689808542;
               } else {
                  var5 = Math.max((596332592) / (2), -1917356583)
                        * (-1993164073)
                     - (-1835390971);
               }
               continue;
         }

         switch (var5) {
            case 1890571546:
               my.B(1000);
               bp.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5q1ttukr50cod", 32) ^ 7131377395840332557L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5o6cvn1i96094", 32) ^ -2023910943216172764L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d4eh38as1673r", 32) ^ 7911174464892771451L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dlcrp66jh7ojs", 32) ^ -7299357316873985412L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("634rtv9ffh6t6", 32) ^ 6801418376548228006L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("63ivjf8eegk6b", 32) ^ 2435307729320431819L)
               );
            case 1890571547:
            default:
               return (boolean)var10000;
         }
      }
   }

   static {
      String[] var10000 = new String[5];
      _u(
         "ߣعҙզؓݦܬ߾ۆֹ߰Жաۜ҆ܦ݁ℽԐޞխ݊ՠޥޅզЖݿך٩\u05cd۱ُބ۷\u0558҄ٔ▃ۅ٪لӮֱָ֥۬\u0601ӷڛᡡՑЗ٦\u05f8ۜԓۆؖҶ᭸ұܺۇᣴԻѧҐٶگ܍ѝᯀ܋єӆݱᥠѳ\u07be؝بߵڰՓ\u07b8ᡝۀޤڤ\u07fbٓՂ᫄ؗՓفܻСᣴښ؎ԯЪڒܺؒضݾڧۑцЄҍ٤ݍߨцѥޕڴشٝٚ߄܈ҍןЄڥӝݷݹ֓ٝܿՀ\u070f",
         var10000,
         0,
         5,
         -1123151717
      );
      _s = var10000;
      w = _s[0];
      x = _s[1];
      y = _s[2];
      z = _s[3];
      C = _s[4];
var10000 = new String[3];
      var10000[0] = "t\u1ea5t c\u1ea3";
      var10000[1] = "\u0111ang b\u1eadt";
      var10000[2] = "\u2606 y\u00eau th\u00edch";
      A = var10000;
      String[][] var1 = new String[5][];
      int var10002 = 0;
      String[] var10003 = new String[2];
      var10003[0] = "chu\u1ed9t tr\u00e1i";
      var10003[1] = "b\u1eadt / t\u1eaft";
      var1[var10002] = var10003;
      var10002 = 1;
      var10003 = new String[2];
      var10003[0] = "chu\u1ed9t ph\u1ea3i";
      var10003[1] = "m\u1edf c\u00e0i \u0111\u1eb7t";
      var1[var10002] = var10003;
      var10002 = 2;
      var10003 = new String[2];
      var10003[0] = "chu\u1ed9t gi\u1eefa";
      var10003[1] = "y\u00eau th\u00edch";
      var1[var10002] = var10003;
      var10003 = new String[2];
      var10003[0] = "Shift + ph\u1ea3i";
      var10003[1] = "c\u1eeda s\u1ed5 ri\u00eang";
      var1[3] = var10003;
      var10002 = 4;
      var10003 = new String[2];
      var10003[0] = "Ctrl F";
      var10003[1] = "t\u00ecm";
      var1[var10002] = var10003;
      B = var1;
      Object[][] var2 = new Object[13][];
      var10002 = 0;
      var10003 = new Object[5];
      var10003[0] = "creeper";
      var10003[1] = Float.intBitsToFloat(1025758986);
      var10003[2] = Float.intBitsToFloat(1031127695);
      var10003[3] = Float.intBitsToFloat(1108869120);
      var10003[4] = Float.intBitsToFloat(-1056964608);
      var2[var10002] = var10003;
      var10002 = 1;
      var10003 = new Object[5];
      var10003[0] = "star";
      var10003[1] = Float.intBitsToFloat(1048576000);
      var10003[2] = Float.intBitsToFloat(1028443341);
      var10003[3] = Float.intBitsToFloat(1102053376);
      var10003[4] = Float.intBitsToFloat(1094713344);
      var2[var10002] = var10003;
      var10002 = 2;
      var10003 = new Object[5];
      var10003[0] = "cloud";
      var10003[1] = Float.intBitsToFloat(1054280253);
      var10003[2] = Float.intBitsToFloat(1017370378);
      var10003[3] = Float.intBitsToFloat(1112014848);
      var10003[4] = Float.intBitsToFloat(0);
      var2[var10002] = var10003;
      var10002 = 3;
      var10003 = new Object[5];
      var10003[0] = "sparkle";
      var10003[1] = Float.intBitsToFloat(1058977874);
      var10003[2] = Float.intBitsToFloat(1031127695);
      var10003[3] = Float.intBitsToFloat(1098907648);
      var10003[4] = Float.intBitsToFloat(0);
      var2[var10002] = var10003;
      var10002 = 4;
      var10003 = new Object[5];
      var10003[0] = "sun";
      var10003[1] = Float.intBitsToFloat(1064011039);
      var10003[2] = Float.intBitsToFloat(1031127695);
      var10003[3] = Float.intBitsToFloat(1107820544);
      var10003[4] = Float.intBitsToFloat(0);
      var2[var10002] = var10003;
      var10002 = 5;
      var10003 = new Object[5];
      var10003[0] = "fish";
      var10003[1] = Float.intBitsToFloat(1025758986);
      var10003[2] = Float.intBitsToFloat(1054280253);
      var10003[3] = Float.intBitsToFloat(1112014848);
      var10003[4] = Float.intBitsToFloat(-1061158912);
      var2[var10002] = var10003;
      var10002 = 6;
      var10003 = new Object[5];
      var10003[0] = "pickaxe";
      var10003[1] = Float.intBitsToFloat(1031127695);
      var10003[2] = Float.intBitsToFloat(1060991140);
      var10003[3] = Float.intBitsToFloat(1108869120);
      var10003[4] = Float.intBitsToFloat(-1046478848);
      var2[var10002] = var10003;
      var10002 = 7;
      var10003 = new Object[5];
      var10003[0] = "heart";
      var10003[1] = Float.intBitsToFloat(1064178811);
      var10003[2] = Float.intBitsToFloat(1051260355);
      var10003[3] = Float.intBitsToFloat(1102053376);
      var10003[4] = Float.intBitsToFloat(1092616192);
      var2[var10002] = var10003;
      var10002 = 8;
      var10003 = new Object[5];
      var10003[0] = "swirl";
      var10003[1] = Float.intBitsToFloat(1064011039);
      var10003[2] = Float.intBitsToFloat(1057803469);
      var10003[3] = Float.intBitsToFloat(1105199104);
      var10003[4] = Float.intBitsToFloat(0);
      var2[var10002] = var10003;
      var10002 = 9;
      var10003 = new Object[5];
      var10003[0] = "cube";
      var10003[1] = Float.intBitsToFloat(1063843267);
      var10003[2] = Float.intBitsToFloat(1043878380);
      var10003[3] = Float.intBitsToFloat(1107820544);
      var10003[4] = Float.intBitsToFloat(1086324736);
      var2[var10002] = var10003;
      var10002 = 10;
      var10003 = new Object[5];
      var10003[0] = "sword";
      var10003[1] = Float.intBitsToFloat(1064011039);
      var10003[2] = Float.intBitsToFloat(1061662228);
      var10003[3] = Float.intBitsToFloat(1108869120);
      var10003[4] = Float.intBitsToFloat(1090519040);
      var2[var10002] = var10003;
      var10002 = 11;
      var10003 = new Object[5];
      var10003[0] = "star";
      var10003[1] = Float.intBitsToFloat(1050589266);
      var10003[2] = Float.intBitsToFloat(1064178811);
      var10003[3] = Float.intBitsToFloat(1096810496);
      var10003[4] = Float.intBitsToFloat(0);
      var2[var10002] = var10003;
      var10002 = 12;
      var10003 = new Object[5];
      var10003[0] = "apple";
      var10003[1] = Float.intBitsToFloat(1060655596);
      var10003[2] = Float.intBitsToFloat(1064011039);
      var10003[3] = Float.intBitsToFloat(1103101952);
      var10003[4] = Float.intBitsToFloat(-1054867456);
      var2[var10002] = var10003;
      D = var2;
   }

}
