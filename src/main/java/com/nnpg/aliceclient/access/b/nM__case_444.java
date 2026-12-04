package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.bridge.SmpPaymentBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.bridge.port18.AutoTotemContract;
import com.nnpg.aliceclient.core.account.AccountType;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.core.friend.Friends;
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
import com.nnpg.aliceclient.gui.sketch.Wobble;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WList;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.hud.HudDraw;
import com.nnpg.aliceclient.hud.HudEditorScreen;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.render.Color;
import com.nnpg.aliceclient.render.Dir;
import com.nnpg.aliceclient.utils.InvUtils;
import com.nnpg.aliceclient.utils.PathManagers;
import com.nnpg.aliceclient.utils.Rotations;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class nM extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int a = -2013265920;
   private static final int b = 380;
   private static final int c = 760;
   private static final int d = 220;
   private static final int e = 430;
   private static final int f = 36;
   private static final int g = 38;
   private static final int h = 25;
   private static final int i = 12;
   private static final int j = 24;
   private static final int k = 34;
   private static final int l = 4;
   private static final int m = 16;
   private static final int n = 9;
   private static final float o = 0.08F;
   private static final int p = 5;
   private static final int q = 4;
   private static final int r = 40;
   private static final int s = 6;
   private static final int t = 14;
   private static final int u = 6;
   private static final int v = 22;
   private static final int w = 18;
   private static final int x = 10;
   private static final int y = 7;
   private static final int z = 1;
   private static final int A = 4;
   private static final int B = 48;
   private static final float C = 0.55F;
   private static final float D = 0.1F;
   private static final float E = 1.3F;
   private static final int F = 52;
   private static final int G = 14;
   private static final int H = 7;
   private static final int I = 24;
   private static final String J;
   private static final String K;
   private static final String L;
   private static final String[] M;
   private static final String[][] N;
   private static final String O;
   private static final ItemStack P = new ItemStack(Items.NETHER_STAR);
   private static final ItemStack Q = new ItemStack(Items.PAINTING);
   private static final mV R = new mV(null, "Favourites", P);
   private static final mV S = new mV(null, "GUI", Q);
   private final Modules T;
   private final GuiTheme U;
   private final GuiSettings V;
   private final Map<Module, SettingsPanel> W = new IdentityHashMap<>();
   private final SettingsPanel X;
   private final WTextBox Y;
   private final nZ Z = new nZ(Float.intBitsToFloat(1102053376));
   private final nZ aa = new nZ(Float.intBitsToFloat(1099956224));
   private final nZ ab = new nZ(Float.intBitsToFloat(1096810496));
   private final nZ[] ac;
   private final nZ ad;
   private final nZ ae;
   private final Map<String, nZ> af;
   private final Map<Module, pC> ag;
   private String ah;
   private mV ai;
   private Module aj;
   private Module ak;
   private int al;
   private int am;
   private boolean an;
   private boolean ao;
   private float ap;
   private int aq;
   private int ar;
   private int as;
   private int at;
   private int[] au;
   private int av;
   private int aw;
   private int ax;
   private int ay;
   private int az;
   private boolean aA;
public nM(Modules var1, GuiTheme var2) {
      this(var1, var2, GuiSettings.get());
   }

   public nM(Modules var1, GuiTheme var2, GuiSettings var3) {
      super(Text.literal("ALICE"));
      nZ[] var10001 = new nZ[4];
      var10001[0] = new nZ(Float.intBitsToFloat(1096810496));
      var10001[1] = new nZ(Float.intBitsToFloat(1096810496));
      var10001[2] = new nZ(Float.intBitsToFloat(1096810496));
      var10001[3] = new nZ(Float.intBitsToFloat(1096810496));
      this.ac = var10001;
      this.ad = new nZ(Float.intBitsToFloat(1096810496));
      this.ae = new nZ(Float.intBitsToFloat(1098907648));
      this.af = new HashMap<>();
      this.ag = new IdentityHashMap<>();
      this.ah = "";
      this.an = (boolean)(1);
      this.ap = Float.intBitsToFloat(1065353216);
      this.av = -2147483648;
      this.T = Objects.requireNonNull(var1, "modules");
      this.U = Objects.requireNonNull(var2, "theme");
      this.V = Objects.requireNonNull(var3, "guiSettings");
      this.X = new SettingsPanel(var3.settings, var2);
      this.Y = new WTextBox(() -> this.ah, var1x -> {
         this.ah = var1x;
         this.al = 0;
         return (boolean)((int)41396726L ^ true);
      }, (boolean)((int)96491318L ^ true), "Search modules");
      this.ai = this.w();
      this.a();
   }

   private void a() {
      int var3 = (Math.max(-2143746495 - 491023422, 576547909) + (132406768))
            / (10)
         + (-1474528857);
      GuiState var1;
      Module var2;
      switch (var3) {
         case -1295268444:
            throw null;
         case -1295268443:
         default:
            var1 = this.V.state;
            if (var1.query == null) {
               var3 = Math.max(
                     -1083572533 + (1371482037) ^ 1163388024, 1297850078
                  )
                  ^ 1609712843;
            } else {
               var3 = Math.max(397524356 + 1115914431 + -2110538661, 1478407048)
                  - (1284648278);
            }

            String var10001;
            switch (var3) {
               case 193758769:
                  rg.a();
                  return;
               case 193758770:
                  var10001 = var1.query;
                  var3 = (
                        Math.max(268913562 - 430763193, -1896789005)
                           ^ -14163834
                     )
                     + (-854418090);
                  break;
               case 193758771:
               default:
                  var10001 = "";
                  var3 = (
                        Math.max(268913562 - 430763193, -1896789005)
                           ^ -14163834
                     )
                     + -854418090;
            }

            label55:
            switch (var3) {
               case -695182403:
               default:
                  this.ah = var10001;
                  this.am = var1.sidebarScroll;
                  this.al = var1.moduleScroll;
                  this.X.list().setScroll(var1.guiScroll);
                  if (var1.module == null) {
                     var3 = 1269059806;
                     var3 = fY.ga(var3, 746014496);
                  } else {
                     var3 = 1340399607;
                     var3 = fY.fZ(var3, -291553085);
                  }

                  Module var10000;
                  switch (var3) {
                     case -1654021211:
                        lo.E(10, 4);
                        jT.a();
                     case -1654021209:
                        var10000 = this.T.get(var1.module);
                        var3 = 1883527208;
                        var3 = fY.gc(var3, -1536894120);
                        break;
                     case -1654021210:
                     default:
                        var10000 = null;
                        var3 = 1883527208;
                        var3 = fY.gb(var3, -1615100127);
                  }

                  switch (var3) {
                     case -1495361633:
                        rS.a();
                        com.nnpg.aliceclient.access.b.ai.f(
                           Double.longBitsToDouble(Long.parseUnsignedLong("amhjkcq8amkmi", 32) ^ -7735367326099615022L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e0rp0pps6ncu0", 32) ^ 6890262026055824320L),
                           16,
                           0,
                           1000
                        );
                     case -1495361632:
                     default:
                        var2 = var10000;
                        if (var2 != null) {
                           var3 = Math.max(1553952875, 60409081) / (4)
                              + 632028599;
                        } else {
                           var3 = Math.max(Math.max(-661648337, 782542763), 2088289021)
                              + (-1067772205);
                        }
                        break label55;
                  }
               case -695182402:
                  throw null;
            }
      }

      while (true) {
         switch (var3) {
            case 1020516816:
               return;
            case 1020516817:
            default:
               if (this.ai != S) {
                  var3 = -1993658164;
                  var3 = fY.ge(var3, 868235923);
               } else {
                  var3 = -661648337;
                  var3 = fY.gd(var3, -1767215120);
               }
               break;
            case 1020516818:
               rp.e(
                  (boolean)((int)1365418235L ^ true),
                  (boolean)((int)-1459123396L ^ true),
                  (boolean)(1),
                  (boolean)((int)436458971L ^ true),
                  (boolean)((int)707571505L ^ true),
                  (boolean)((int)-1977975090L ^ true)
               );
               cv.a();
               return;
            case 1020516819:
               if (this.n().contains(var2)) {
                  var3 = -1270409384;
                  var3 = fY.gg(var3, 635917352);
               } else {
                  var3 = -661648337;
                  var3 = fY.gf(var3, 189318020);
               }
               break;
            case 1020516820:
               this.aj = var2;
               this.j(var2).list().setScroll(var1.settingsScroll);
               var3 = Math.max(Math.max(-661648337, 782542763), 2088289021)
                  + (-1067772205);
         }
      }
   }

   private void b() {
      int var2 = -1921675898 * 1881571237 + -312241374 + 1811131314
         ^ 907793919
         ^ -377496082;
      GuiState var1;
      GuiState var10000;
      switch (var2) {
         case -1504643036:
            tS.l();
         case -1504643037:
         default:
            var1 = this.V.state;
            var10000 = var1;
            if (this.ai == null) {
               var2 = (((-334456433) - -734634783 ^ 46542571) - -1758087683)
                     * (1052588351)
                  + (-1719427814);
            } else {
               var2 = 404437340 - (-937053945)
                  ^ -126616395
                  ^ -2004227904
                  ^ 1340589807;
            }
      }

      int var12;
      label49:
      while (true) {
         String var10001;
         switch (var2) {
            case 1894275789:
               var12 = this.j(this.aj).list().getScroll();
               var2 = (1337991323 - (2091421948)) / 7 ^ 179102221;
               break label49;
            case 1894275790:
               ua.s(Long.parseUnsignedLong("9ulpi17dfh7v7", 32) ^ 6965043280795361304L, Long.parseUnsignedLong("f7gvufqc0u1k6", 32) ^ -881581282364029299L);
               var2 = -1759194639;
               var2 = fY.fG(var2, 909010201);
               continue;
            case 1894275791:
               var10001 = this.ai.b();
               var2 = -1835394136;
               var2 = fY.fI(var2, -749058729);
               break;
            case 1894275792:
               var12 = 0;
               var2 = 1337991323;
               var2 = fY.fL(var2, 2033955108);
               break label49;
            case 1894275793:
               var10001 = this.aj.name;
               var2 = -2057080949;
               var2 = fY.fJ(var2, -860747);
               break;
            case 1894275794:
            default:
               var10001 = null;
               var2 = -1835394136;
               var2 = fY.fH(var2, 1466127825);
               break;
            case 1894275795:
               var10001 = null;
               var2 = Math.max(-2057080949 ^ -374519556, -1861988063) + 1468529611;
         }

         switch (var2) {
            case -1000987838:
               var10000.module = var10001;
               var1.query = this.ah;
               var1.sidebarScroll = this.am;
               var1.moduleScroll = this.al;
               var10000 = var1;
               if (this.aj == null) {
                  var2 = 1562876661;
                  var2 = fY.fK(var2, 374599191);
               } else {
                  var2 = 1052060435 / (11) / 11 - (-1885581075);
               }
               break;
            case -1000987836:
               lo.w(12);
            case -1000987837:
            default:
               var10000.page = var10001;
               var10000 = var1;
               if (this.aj == null) {
                  var2 = (
                        -2135756740 * (-128001357) + (1440920822)
                           ^ -1880792207
                     )
                     - 362171080;
               } else {
                  var2 = (713565251) - -1622811707 - (442101165);
               }
         }
      }

      while (true) {
         switch (var2) {
            case -214350654:
               uJ.h(
                  64,
                  10,
                  2,
                  -5,
                  0,
                  -1,
                  false
               );
               var2 = (-1488846746) * (403665511) ^ 1274788881;
               break;
            case -214350653:
            default:
               var10000.settingsScroll = var12;
               var1.guiScroll = this.X.list().getScroll();
               return;
         }
      }
   }

   public void init() {
      int var2 = -437744607;
      var2 = fY.dy(var2, -1926937950);
      int[] var1;
      switch (var2) {
         case -632238633:
            return;
         case -632238632:
         default:
            var1 = new int[4];
            if (com.nnpg.aliceclient.access.b.J.d(this.width, this.height, var1)) {
               var2 = 2074640458;
               var2 = fY.dt(var2, -1851811990);
            } else {
               var2 = -2051824374 / 5 - 1895808862
                  ^ 229181842;
            }
      }

      while (true) {
         switch (var2) {
            case 2065931593:
               this.ao = (boolean)(1);
               this.Z.b(Float.intBitsToFloat(0));
               var2 = -1013527584;
               var2 = fY.dx(var2, -654113452);
               break;
            case 2065931594:
               this.as = Math.max(
                  0, Math.min(this.width, c(this.width - (36), 380, 760))
               );
               this.at = Math.max(
                  0,
                  Math.min(this.height, c(this.height - (36), 220, 430))
               );
               this.aq = (this.width - this.as) / (2);
               this.ar = (this.height - this.at) / 2;
               var2 = Math.max(
                     Math.max(-1192442616, -200359273) / 13, 1969829188
                  )
                  ^ 757889075
                  ^ 593940537;
               break;
            case 2065931595:
               return;
            case 2065931596:
            default:
               this.aq = var1[0];
               this.ar = var1[1];
               this.as = var1[2];
               this.at = var1[3];
               var2 = -1192442616;
               var2 = fY.du(var2, 1032697536);
               break;
            case 2065931597:
               throw null;
            case 2065931598:
               if (!this.ao) {
                  var2 = 1098864701;
                  var2 = fY.dw(var2, 1411846386);
               } else {
                  var2 = -1013527584;
                  var2 = fY.dv(var2, 33320376);
               }
         }
      }
   }

   public boolean shouldPause() {
      return (boolean)(0);
   }

   public void removed() {
      this.am();
      this.b();
   }

   private static int c(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public Category d() {
      int var1 = Math.max(1186261732 * (-1403192217), 568747304)
            * (-1802785797)
         - 1302943133;

      Category var10000;
      label20:
      while (true) {
         switch (var1) {
            case 706101684:
               var10000 = null;
               var1 = Math.max(-971672459 ^ 801384632, -1250178269) ^ 1344971759;
               break label20;
            case 706101685:
               kx.f(1, 3, 2, -1);
               var1 = -1285642088;
               var1 = fY.by(var1, 1346873433);
               break;
            case 706101686:
               var10000 = this.ai.a();
               var1 = Math.max(-971672459 ^ 801384632, -1250178269) ^ 1344971759;
               break label20;
            case 706101687:
            default:
               if (this.ai == null) {
                  var1 = Math.max(Math.max(912714298, 1783518372), -614236359)
                     ^ 1079514384;
               } else {
                  var1 = (-1756053580 / (12) - -616208769)
                        / 7
                     - -638977262;
               }
         }
      }

      switch (var1) {
         case -1174667486:
         default:
            return var10000;
         case -1174667485:
            my.C(
               6,
               Long.parseUnsignedLong("7s6ni7oaepgph", 32) ^ 9086841546626351920L,
               Long.parseUnsignedLong("bb8mavgjkhbus", 32) ^ -5358497422277824548L,
               Long.parseUnsignedLong("9nk7rl4lkreke", 32) ^ 7218993498680345974L,
               Long.parseUnsignedLong("mmigtejvitk3", 32) ^ 818055255386846849L
            );
            iC.h(
               16,
               14,
               2,
               -5949,
               3,
               0
            );
            return null;
      }
   }

   public void e(Category var1) {
      int var2 = 110249984 / 3 - (-2126853695);

      while (true) {
         switch (var2) {
            case -2131363608:
               oX.a();
               return;
            case -2131363607:
            default:
               if (var1 == null) {
                  var2 = 1671592221;
                  var2 = fY.bx(var2, 1879845584);
               } else {
                  var2 = 898884777 + (-2068240453) - (-664367327) - (1626375257);
               }
               break;
            case -2131363606:
               this.t(s(var1));
               return;
            case -2131363605:
               return;
         }
      }
   }

   public void f() {
      this.t(S);
   }

   public boolean g() {
      int var1 = (669964) * (1203134823) - -2071301236 + -130386117;

      while (true) {
         int var10000;
         switch (var1) {
            case 972194689:
               cg.g(
                  16,
                  Double.longBitsToDouble(Long.parseUnsignedLong("4p3mgpqs3fonl", 32) ^ 912208510815036149L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3cc1scn2j3gno", 32) ^ 702627949667533560L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3kccfbp7ioiq0", 32) ^ 8804976381704031040L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("agra4bifmu1s6", 32) ^ -7526284237663697018L)
               );
               sp.a();
               return (boolean)((int)-377357257L ^ true);
            case 972194690:
               var10000 = 1;
               var1 = 303576588 * -353182241 - (-1337530051) + (58567477);
               break;
            case 972194691:
            default:
               if (this.ai == S) {
                  var1 = (1989063372) / (16) - -847878230;
               } else {
                  var1 = 1918383035;
                  var1 = fY.ds(var1, 1788983798);
               }
               continue;
            case 972194692:
               var10000 = 0;
               var1 = 303576588 * (-353182241) - (-1337530051) + (58567477);
         }

         switch (var1) {
            case 206451309:
               gp.d(0, 2, -6, -1);
               SendMovementPacketsEvent.Post.get();
            case 206451308:
            default:
               return (boolean)var10000;
         }
      }
   }

   public Module h() {
      return this.aj;
   }

   public void i(Module var1) {
      int var2 = -1729136677;
      var2 = fY.co(var2, 1221193245);

      while (true) {
         switch (var2) {
            case -1788619132:
               this.j(var1).list().setScroll(0);
               var2 = -650865076;
               var2 = fY.cn(var2, -2047408146);
               break;
            case -1788619131:
               com.nnpg.aliceclient.access.b.as.x(
                  (boolean)(1), (boolean)(1), (boolean)((int)-2094517389L ^ true)
               );
               return;
            case -1788619130:
               return;
            case -1788619129:
            default:
               this.aj = var1;
               if (var1 != null) {
                  var2 = (396956933) * (289157707) - 840614487 - (1867614620);
               } else {
                  var2 = -650865076;
                  var2 = fY.cm(var2, 1680327392);
               }
         }
      }
   }

   public SettingsPanel j(Module var1) {
      return this.W.computeIfAbsent(var1, var1x -> new SettingsPanel(var1x, this.U));
   }

   public SettingsPanel k() {
      return this.X;
   }

   public String l() {
      return this.ah;
   }

   public void m(String var1) {
      int var2 = -229814440 / (7) ^ -1478753269;
      switch (var2) {
         case 1507266396:
            return;
         case 1507266397:
         default:
            if (var1 == null) {
               var2 = -565845767;
               var2 = fY.hd(var2, 1403407623);
            } else {
               var2 = -1562272053 + (-1682653422) ^ 1350220304;
            }

            String var10001;
            switch (var2) {
               case 1861019597:
                  var10001 = var1;
                  var2 = 33695815;
                  var2 = fY.hf(var2, -1445147856);
                  break;
               case 1861019598:
               default:
                  var10001 = "";
                  var2 = 33695815;
                  var2 = fY.he(var2, 81262706);
                  break;
               case 1861019599:
                  return;
            }

            switch (var2) {
               case 1911307868:
                  throw null;
               case 1911307869:
               default:
                  this.ah = var10001;
                  this.al = 0;
            }
      }
   }

   public List<Module> n() {
      int var5 = Math.max(
            Math.max(635340403, -564513825) - (108749928), -532543842
         )
         + (344105649);
      ArrayList var1;
      String var2;
      switch (var5) {
         case 870696123:
            jE.n(
               Double.longBitsToDouble(Long.parseUnsignedLong("4hced0jrs0ip4", 32) ^ 8593374985219754788L),
               Double.longBitsToDouble(Long.parseUnsignedLong("cnfbpstnk2hom", 32) ^ -8377405696928299242L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8tgms7k70f2ll", 32) ^ 5686036684341742261L),
               (boolean)(1),
               2
            );
            GuiDraw.mix(2, 2, Float.intBitsToFloat(1073741824));
         case 870696124:
         default:
            var1 = new ArrayList();
            var2 = this.ah.trim().toLowerCase(Locale.ROOT);
            if (!var2.isEmpty()) {
               var5 = 1622258025;
               var5 = fY.aB(var5, 358849195);
            } else {
               var5 = Math.max(
                     ((-1491998704) + 1914008819) * (-946708559), -337737766
                  )
                  + 970326822;
            }
      }

      label82:
      while (true) {
         Iterator var3;
         switch (var5) {
            case -1706594507:
               var3 = this.T.getAll().iterator();
               var5 = (-278791741) / (6) / 12 + (-763955218);
               break;
            case -1706594506:
               var1.sort(q(this.V.sort.get()));
               return var1;
            case -1706594505:
               return null;
            case -1706594504:
               var1.addAll(this.T.getGroup(this.ai.a()));
               var5 = -1071078195 / (13) + (-1624203876);
               continue;
            case -1706594503:
               if (this.ai == R) {
                  var5 = -746183403 / 13 ^ 1725121800;
               } else {
                  var5 = -411377280;
                  var5 = fY.aF(var5, -2098634924);
               }
               continue;
            case -1706594502:
               if (this.ai != null) {
                  var5 = (-850970651) * (2049986945)
                     + (-1194605939)
                     + (-686042797)
                     + 1943878646;
               } else {
                  var5 = -1204420550;
                  var5 = fY.aK(var5, -329265837);
               }
               continue;
            case -1706594501:
               if (this.ai.a() != null) {
                  var5 = (-615751644 * 1678174431 / 10 ^ -1530516090)
                        + (-1585108535)
                     ^ 1808540397;
               } else {
                  var5 = -1204420550;
                  var5 = fY.aL(var5, 1432740661);
               }
               continue;
            case -1706594500:
            default:
               var3 = this.T.getAll().iterator();
               var5 = Math.max(
                     Math.max(1797350471 ^ 1528911186, 348893209), -760094520
                  )
                  + -1573146260;
         }

         label80:
         while (true) {
            Module var4;
            switch (var5) {
               case -767827327:
               default:
                  if (var3.hasNext()) {
                     var5 = (Math.max(-48577270, 658654563) ^ -2121436528)
                        + (728541841);
                  } else {
                     var5 = Math.max(-820412222 ^ -1153794812, -1020882788)
                        - (-1578624193);
                  }
                  continue;
               case -767827326:
                  var4 = (Module)var3.next();
                  if (var4.favorite) {
                     var5 = Math.max((2074574482) + -719079816, -58816259)
                        ^ -70330915
                        ^ 866588713;
                  } else {
                     var5 = 1570054455;
                     var5 = fY.aI(var5, -1112675492);
                  }
                  break;
               case -767827325:
                  if (var3.hasNext()) {
                     var5 = -533403053;
                     var5 = fY.aH(var5, -1997551439);
                  } else {
                     var5 = -304203593;
                     var5 = fY.aG(var5, -1197966359);
                  }
                  continue;
               case -767827324:
                  var4 = (Module)var3.next();
                  if (p(var4, var2)) {
                     var5 = 2019906739;
                     var5 = fY.aC(var5, 416403108);
                  } else {
                     var5 = Math.max((1294793563) * (-1939689273), 1993891700)
                           / (16)
                           / 12
                        ^ -1740862168;
                  }
                  break;
               case -767827322:
                  jT.l(-1, 2, 2);
               case -767827323:
                  var5 = -1071078195 / 13 + -1624203876;
                  continue label82;
               case -767827321:
                  var5 = -1204420550;
                  var5 = fY.aE(var5, 850764268);
                  continue label82;
            }

            while (true) {
               switch (var5) {
                  case -1734149894:
                     GrimCombatCoordinator.claimRotationFreeInventoryEpoch();
                     return null;
                  case -1734149893:
                  default:
                     var1.add(var4);
                     var5 = Math.max(1294793563 * (-1939689273), 1993891700)
                           / 16
                           / 12
                        ^ -1740862168;
                     break;
                  case -1734149892:
                     var5 = 1797350471;
                     var5 = fY.aD(var5, -1198800574);
                     continue label80;
                  case -1734149891:
                     var5 = (-278791741) / (6) / (12) + -763955218;
                     continue label80;
                  case -1734149890:
                     var1.add(var4);
                     var5 = 1570054455;
                     var5 = fY.aJ(var5, -923059695);
               }
            }
         }
      }
   }

   public int[] o(Module var1) {
      int var8 = 470509453;
      var8 = fY.hN(var8, 582099275);

      while (true) {
         switch (var8) {
            case -1363566767:
               ol.s(
                  Double.longBitsToDouble(Long.parseUnsignedLong("demtaarbgcv8p", 32) ^ -1681062745941312231L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("63nd0uq8e7qmu", 32) ^ 2440283553957931742L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("esbhrm2d28k7e", 32) ^ 5894714591960912110L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2tfchs77adfcf", 32) ^ 3368008495363702159L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("akocaa1hn9rhn", 32) ^ -1569352392267993545L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cflp4ftrqff6p", 32) ^ -565443098324779815L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8cb4cu62dmm5q", 32) ^ -4176933685442160454L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ecs6clm8klemm", 32) ^ -6473417943529375018L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c3jrnpehhvrd1", 32) ^ -9092917406138896991L),
                  1
               );
               ey.u(-1, 100, Float.intBitsToFloat(-1082130432));
               var8 = Math.max(
                     ((-809555095) + -1948835763 + -1600157375) * 84002067,
                     -1277957435
                  )
                  - 651113352;
               break;
            case -1363566766:
            default:
               List var2 = this.n();
               int var3 = var2.indexOf(var1);
               if (var3 < 0) {
                  var8 = 404809648;
                  var8 = fY.hI(var8, 596628789);
               } else {
                  var8 = Math.max(-927003723 * -661864927, 731280908)
                     - -582454308
                     + (-238923954);
               }

               label52: {
                  int var6;
                  int var7;
                  label43:
                  switch (var8) {
                     case 1074811261:
                        break label52;
                     case 1074811262:
                        int[] var4 = new int[2];
                        int var5 = this.as(var2);
                        if (com.nnpg.aliceclient.access.b.J.p(var3, this.aG(), this.aH(), this.aO(), this.aP(), var5, var4)) {
                           var8 = 700934522;
                           var8 = fY.hJ(var8, 830546988);
                        } else {
                           var8 = (-1333085540 - (-1569245148) ^ 1991465470)
                                 * 1439253481
                                 * -1647133453
                              ^ -1371048523;
                        }

                        switch (var8) {
                           case -533184971:
                           default:
                              return var4;
                           case -533184970:
                              throw null;
                           case -533184969:
                              var6 = 34;
                              var7 = this.aG() + var3 * var6 - var5;
                              if (var7 >= this.aG()) {
                                 var8 = 351818774;
                                 var8 = fY.hL(var8, -1225436492);
                              } else {
                                 var8 = 150217444;
                                 var8 = fY.hK(var8, 1520696935);
                              }
                              break label43;
                        }
                     case 1074811263:
                     default:
                        return null;
                  }

                  label51:
                  while (true) {
                     switch (var8) {
                        case 1694070348:
                        default:
                           if (var7 + var6 > this.aH()) {
                              var8 = 150217444;
                              var8 = fY.hM(var8, -2128988153);
                           } else {
                              var8 = ((821175465) - (1606771814)) / (11) + 1765488198;
                           }
                           break;
                        case 1694070349:
                           int[] var10000 = new int[2];
                           var10000[0] = (this.aO() + this.aP()) / 2;
                           var10000[1] = var7 + var6 / 2;
                           return var10000;
                        case 1694070350:
                           break label51;
                        case 1694070351:
                           return null;
                     }
                  }
               }

               ct.c(-1);
               return new int[0];
         }
      }
   }

   private static boolean p(Module var0, String var1) {
      int var2 = Math.max(-1823210934, 702330958) + (1228907742) + (-1561895075);

      while (true) {
         int var10000;
         switch (var2) {
            case 369343622:
               var10000 = 1;
               var2 = -1764901428;
               var2 = fY.dU(var2, 996370880);
               break;
            case 369343623:
               if (var0.description.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = 844554010;
                  var2 = fY.dT(var2, -207766633);
               } else {
                  var2 = Math.max(1627049935, 506662474) + (-1257706308);
               }
               continue;
            case 369343624:
               throw null;
            case 369343625:
            default:
               if (!var0.name.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = (-1755820524 - (1107205415)) / 9
                     - (2069257135)
                     - (2015471130);
               } else {
                  var2 = 844554010;
                  var2 = fY.dS(var2, 1286915209);
               }
               continue;
            case 369343626:
               if (!var0.title.toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = ((70290358 + 690291898) / 14 ^ 1617961963)
                     - (1296637788);
               } else {
                  var2 = 1647724241 / (2) + (-454518498);
               }
               continue;
            case 369343627:
               var10000 = 0;
               var2 = Math.max(
                     Math.max((-1764901428) + (1093581220), -1586073987), 275187841
                  )
                  - 837671654;
         }

         switch (var2) {
            case -562483814:
               throw null;
            case -562483813:
            default:
               return (boolean)var10000;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Comparator<Module> q(GuiSettings.SortMode var0) {
      int var3 = 1942178624 / 12 / 4 - (1559623570);
      switch (var3) {
         case -1519161516:
         default:
            Comparator var1 = Comparator.comparing(
               var0x -> Boolean.valueOf((boolean)(!var0x.favorite ? 1 : 0))
            );
            Comparator var2 = Comparator.comparing(var0x -> var0x.title.toLowerCase(Locale.ROOT));

            Comparator var10000;
            switch (switch (<unrepresentable>.a[var0.ordinal()]) {
               case 1 -> (129044727)
                  + (1271673345)
                  + -1948155358
                  + 1289306504
                  + (-1395896873);
               case 2 -> {
                  var3 = 2039744764;
                  yield fY.hG(var3, 782080550);
               }
               case 3 -> -1818979755
                     * (266224719)
                     * (644125501)
                     / 6
                     * 1635213571
                  + 2074438133;
               default -> (-1363600009 / 16 ^ 1617364168)
                  + (-1337117401)
                  - 1909814717;
            }) {
               case -654027655:
                  var10000 = var1;
                  var3 = Math.max(-2031631465, -1154851218)
                        - -526515488
                        - 1770214478
                     ^ 1608778671;
                  break;
               case -654027654:
               default:
                  throw new MatchException(null, null);
               case -654027653:
                  var10000 = var1.thenComparing(var2);
                  var3 = Math.max(-2031631465, -1154851218)
                        - (-526515488)
                        - (1770214478)
                     ^ 1608778671;
                  break;
               case -654027652:
                  var10000 = var1.thenComparing(
                        var0x -> Boolean.valueOf((boolean)(!var0x.isActive() ? 1 : 0))
                     )
                     .thenComparing(var2);
                  var3 = -2031631465;
                  var3 = fY.hH(var3, 396282868);
                  break;
               case -654027651:
                  throw null;
            }

            switch (var3) {
               case 787285230:
                  vS.w((boolean)(0), (boolean)((int)-2077471803L ^ true), (boolean)((int)-301831987L ^ true));
                  return kM.m(10);
               case 787285231:
               default:
                  return var10000;
            }
         case -1519161515:
            UiFont.Choice.values();
            Wobble.lattice(-1, 2);
            return kM.k();
      }
   }

   private List<mV> r() {
      int var4 = (2131664292 + (-36943015) ^ -1549572281) + (-2145939018);
      switch (var4) {
         case 1603346799:
            ju.values();
            return gQ.l();
         case 1603346800:
         default:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.T.getAll().iterator();
            var4 = -775979941;
            var4 = fY.cN(var4, 524028877);

            while (true) {
               switch (var4) {
                  case -1661909016:
                     if (var2.hasNext()) {
                        var4 = (1721793629 / 7 - (1150132259))
                              * -413543789
                           - (1322700125);
                     } else {
                        var4 = ((1082724213) - (-1603999286)) * (632168343)
                           - (-1976916753);
                     }
                     break;
                  case -1661909015:
                     Module var5 = (Module)var2.next();
                     if (var5.favorite) {
                        var4 = 1226801435;
                        var4 = fY.cQ(var4, 270282273);
                     } else {
                        var4 = -1042684056;
                        var4 = fY.cP(var4, -800630111);
                     }

                     switch (var4) {
                        case 591970609:
                           var4 = (-775979941) / 12 + -1597244019;
                           continue;
                        case 591970610:
                        default:
                           var1.add(R);
                           var4 = -529969571 - 1131115126 ^ 826380;
                           continue;
                        case 591970611:
                           throw null;
                     }
                  case -1661909014:
                  default:
                     if (var2.hasNext()) {
                        var4 = -55561260;
                        var4 = fY.cO(var4, 1333345003);
                     } else {
                        var4 = (-529969571) - 1131115126 ^ 826380;
                     }
                     break;
                  case -1661909013:
                     var2 = this.T.getCategories().iterator();
                     var4 = -844189664;
                     var4 = fY.cR(var4, 1417365632);
                     break;
                  case -1661909012:
                     Category var3 = (Category)var2.next();
                     var1.add(s(var3));
                     var4 = (-844189664 / 8 ^ 1174478645)
                        + 1012847744
                        - 1596085705;
                     break;
                  case -1661909011:
                     nu.c(
                        -1,
                        100,
                        -8,
                        -1,
                        14,
                        4,
                        Double.longBitsToDouble(Long.parseUnsignedLong("eaqb1koc6q4r9", 32) ^ -2695015536002264215L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5teo1tppu2s3c", 32) ^ 7010699368590307436L)
                     );
                     Rotations.claimsNextLook();
                     var4 = (-476825789 / 11 ^ 779902827)
                           * -174383021
                        + 1343409587;
                     break;
                  case -1661909010:
                     var1.add(S);
                     return var1;
               }
            }
      }
   }

   private static mV s(Category var0) {
      return new mV(var0, var0.name, var0.getIcon());
   }

   private void t(mV var1) {
      int var2 = 687878581;
      var2 = fY.gS(var2, -1944709152);

      while (true) {
         switch (var2) {
            case -634017087:
            default:
               if (var1 != null) {
                  var2 = 431436177;
                  var2 = fY.gP(var2, -1472017217);
               } else {
                  var2 = -279679880 + 1746351636 - 2100688840;
               }
               break;
            case -634017086:
               if (u(var1, this.ai)) {
                  var2 = -279679880;
                  var2 = fY.gR(var2, 2119665422);
               } else {
                  var2 = -1366056604;
                  var2 = fY.gQ(var2, 1805605355);
               }
               break;
            case -634017085:
               pG.af(Float.intBitsToFloat(-1082130432), Float.intBitsToFloat(0));
               cF.s(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5mb4s5s7n2l36", 32) ^ 1958111663935804518L),
                  2,
                  Double.longBitsToDouble(Long.parseUnsignedLong("a2h4odrlamre4", 32) ^ -2225455038700229180L),
                  (boolean)((int)1897666903L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5pl6b1hkhcj4n", 32) ^ 6689194600715144343L)
               );
               return;
            case -634017084:
               return;
            case -634017083:
               this.ai = var1;
               this.aj = null;
               this.al = 0;
               this.an = (boolean)(1);
               this.m("");
               return;
         }
      }
   }

   private static boolean u(mV var0, mV var1) {
      int var2 = (-2133388663 - (-800048183) + -1970569324 - (-2131583489))
            / 6
         ^ 1723425977;

      while (true) {
         int var10000;
         switch (var2) {
            case -1830553093:
               throw null;
            case -1830553092:
               var10000 = 0;
               var2 = -412545082;
               var2 = fY.hU(var2, -672936467);
               break;
            case -1830553091:
               var10000 = 1;
               var2 = -412545082;
               var2 = fY.hT(var2, -627465841);
               break;
            case -1830553090:
               if (var0.b().equals(var1.b())) {
                  var2 = (973007738 + (-1923029044) ^ 26679071) + -870632021;
               } else {
                  var2 = 987441684 - (-1357756915) ^ 422256133;
               }
               continue;
            case -1830553089:
               if (var0 == var1) {
                  var2 = -499059212;
                  var2 = fY.hS(var2, 1217610166);
               } else {
                  var2 = -1459873759;
                  var2 = fY.hR(var2, 2045633383);
               }
               continue;
            case -1830553088:
            default:
               if (var0 != null) {
                  var2 = 681215926;
                  var2 = fY.hO(var2, -1037828609);
               } else {
                  var2 = (1894673713) - (-416286007) ^ 459115415;
               }
               continue;
            case -1830553087:
               if (var1 == null) {
                  var2 = 1894673713;
                  var2 = fY.hQ(var2, -1054784673);
               } else {
                  var2 = -1970823868;
                  var2 = fY.hP(var2, 1600562377);
               }
               continue;
            case -1830553086:
               var10000 = 0;
               var2 = (1387377791 - -187371796) * (-1773008981)
                  - 423810688;
               break;
            case -1830553085:
               if (var0.a() == var1.a()) {
                  var2 = -1565327448;
                  var2 = fY.hV(var2, -233988981);
               } else {
                  var2 = 987441684 - (-1357756915) ^ 422256133;
               }
               continue;
            case -1830553084:
               var10000 = 1;
               var2 = (1387377791 - (-187371796)) * (-1773008981)
                  - 423810688;
         }

         switch (var2) {
            case 229779377:
               return (boolean)var10000;
            case 229779378:
            default:
               return (boolean)var10000;
            case 229779379:
               nq.e(
                  -2,
                  256,
                  2,
                  -8,
                  -1,
                  2
               );
               ob.c(
                  64,
                  -1,
                  -1,
                  2,
                  0,
                  0,
                  1
               );
               return (boolean)(1);
         }
      }
   }

   private static int v(List<mV> var0, mV var1) {
      int var3 = 1294140639 * 1510786829 - -1457149161;
      switch (var3) {
         case 450817339:
            ol.o(
               Double.longBitsToDouble(Long.parseUnsignedLong("88qihusdod3dl", 32) ^ -4933040320070382155L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dar7lsppdapu2", 32) ^ 7677781834877724610L),
               Double.longBitsToDouble(Long.parseUnsignedLong("85j103u0r2fho", 32) ^ 4820575770838646328L),
               31,
               -1,
               -1
            );
            return 2;
         case 450817340:
         default:
            int var2 = 0;
            var3 = 480175363;
            var3 = fY.dn(var3, -230709538);

            while (true) {
               switch (var3) {
                  case 895948174:
                  default:
                     if (var2 < var0.size()) {
                        var3 = -1050500771;
                        var3 = fY.do(var3, -612483911);
                     } else {
                        var3 = (-1687006928) + -684866063 + (-1027146126);
                     }
                     break;
                  case 895948175:
                     return var2;
                  case 895948177:
                     hI.g(13);
                  case 895948176:
                     var2++;
                     var3 = 480175363;
                     var3 = fY.dr(var3, -968471656);
                     break;
                  case 895948178:
                     if (u((mV)var0.get(var2), var1)) {
                        var3 = 954965863;
                        var3 = fY.dq(var3, 35346077);
                     } else {
                        var3 = -343738309;
                        var3 = fY.dp(var3, -454366418);
                     }
                     break;
                  case 895948179:
                     return -1;
               }
            }
      }
   }

   private mV w() {
      int var5 = 715955618;
      var5 = fY.gM(var5, -918022651);

      while (true) {
         switch (var5) {
            case 145720655:
            default:
               List var1 = this.r();
               String var2 = this.V.state.page;
               if (var2 != null) {
                  var5 = (621627467 * (-1285106729) - (839542721) ^ -1895879437)
                     - 2075394130;
               } else {
                  var5 = Math.max(1163559903, -1703114855) + -765753184;
               }

               mV var10000;
               label68:
               while (true) {
                  Iterator var3;
                  switch (var5) {
                     case 397806717:
                     default:
                        var3 = var1.iterator();
                        var5 = Math.max(
                              (-1421184833) / 8 + (1853202163), 1043026173
                           )
                           - 903879219
                           - 1997319399;
                        break;
                     case 397806718:
                        bR.l(Double.longBitsToDouble(Long.parseUnsignedLong("bmaje7pikdp3", 32) ^ -5032399359733778653L));
                        return null;
                     case 397806719:
                        var3 = var1.iterator();
                        var5 = Math.max(
                              -2081687366 / 16 / (12),
                              -964830091
                           )
                           + -1214802439;
                  }

                  while (true) {
                     mV var4;
                     switch (var5) {
                        case -1225644566:
                           var4 = (mV)var3.next();
                           if (var4.a() != null) {
                              var5 = 1208187227;
                              var5 = fY.gI(var5, 1192506393);
                           } else {
                              var5 = -279045181;
                              var5 = fY.gH(var5, -1093770702);
                           }
                           break;
                        case -1225644564:
                           var4 = (mV)var3.next();
                           if (var4.b().equals(var2)) {
                              var5 = Math.max(
                                    -1591167451
                                       + (-1935188100)
                                       - -612264324,
                                    1295744986
                                 )
                                 ^ -1294925409;
                           } else {
                              var5 = Math.max(
                                    Math.max(
                                       -24169591 * (1528495639) + (-1377230063),
                                       -1958900917
                                    ),
                                    2021921560
                                 )
                                 - -1746627494;
                           }
                           break;
                        case -1225644563:
                           lZ.k(
                              2,
                              1,
                              0,
                              2,
                              7,
                              2,
                              0,
                              2,
                              0
                           );
                        case -1225644565:
                           var10000 = (mV)var1.get(0);
                           var5 = 850212223;
                           var5 = fY.gL(var5, -1111312056);
                           break label68;
                        case -1225644562:
                           var10000 = null;
                           var5 = (850212223) * (-1926734199) / (2)
                              - 1028490376
                              + -463205519;
                           break label68;
                        case -1225644561:
                           if (var1.isEmpty()) {
                              var5 = -942298574;
                              var5 = fY.gK(var5, 1730252707);
                           } else {
                              var5 = 919644293;
                              var5 = fY.gJ(var5, 1586391808);
                           }
                           continue;
                        case -1225644560:
                           if (var3.hasNext()) {
                              var5 = 891972936 * 893856837 * (447420411)
                                 ^ 142654482;
                           } else {
                              var5 = 1525381360;
                              var5 = fY.gG(var5, 1508296746);
                           }
                           continue;
                        case -1225644559:
                        default:
                           if (!var3.hasNext()) {
                              var5 = 1163559903;
                              var5 = fY.gD(var5, -1478540352);
                              continue label68;
                           }

                           var5 = 1760973304;
                           var5 = fY.gE(var5, 2030291768);
                           continue;
                     }

                     switch (var5) {
                        case -526418246:
                        default:
                           return var4;
                        case -526418245:
                           ej.a();
                           fI.w(
                              (boolean)((int)-770759710L ^ true),
                              (boolean)(1),
                              Long.parseUnsignedLong("6n4ht28et63a4", 32) ^ -7751325056677121349L,
                              Long.parseUnsignedLong("trlp1mis0o4u", 32) ^ 1076000829254688926L,
                              Long.parseUnsignedLong("f558l52ts6qct", 32) ^ -966843280308082275L
                           );
                           return null;
                        case -526418244:
                           var5 = Math.max(
                                 -2081687366 / (16) / 12,
                                 -964830091
                              )
                              + -1214802439;
                           break;
                        case -526418243:
                           return var4;
                        case -526418242:
                           var5 = -1421184833;
                           var5 = fY.gF(var5, -971619468);
                     }
                  }
               }

               switch (var5) {
                  case -1431459739:
                     cw.i(
                        0,
                        10,
                        1,
                        -5,
                        0,
                        0.0,
                        1000
                     );
                     eT.D(
                        0,
                        2,
                        9,
                        -1,
                        100,
                        2,
                        100,
                        2,
                        7,
                        -1,
                        1
                     );
                  case -1431459740:
                  default:
                     return var10000;
               }
            case 145720656:
               FullbrightBridge.gamma();
               var5 = -2112652098 / 9
                  + (2003260782)
                  - -1169015453;
         }
      }
   }

   private int x(int var1) {
      return GuiDraw.fade(var1, this.ap);
   }

   private void y(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      GuiDraw.roundedRect(var1, var2, var3, var4, var5, var6, this.x(var7));
   }

   private void z(DrawContext var1, int var2, int var3, int var4) {
      int var5 = 933121713;
      var5 = fY.U(var5, -221865748);

      while (true) {
         switch (var5) {
            case -1647150569:
            default:
               if (var4 > 0) {
                  var5 = 1519529645;
                  var5 = fY.S(var5, -963935162);
               } else {
                  var5 = -2135401092 * (915604867) * -1136921239
                     ^ 1303723917;
               }
               break;
            case -1647150568:
               return;
            case -1647150567:
               return;
            case -1647150566:
               var1.fill(var2, var3, var2 + var4, var3 + 1, this.x(this.U.border()));
               var5 = -2134782257;
               var5 = fY.T(var5, 401196087);
         }
      }
   }

   private void A(DrawContext var1, String var2, int var3, int var4, int var5) {
      this.B(var1, var2, var3, var4, var5, (boolean)(0));
   }

   private void B(DrawContext var1, String var2, int var3, int var4, int var5, boolean var6) {
      int var8 = -81217900;
      var8 = fY.eu(var8, 215259156);
      int var7;
      switch (var8) {
         case 1941601462:
            nV.a();
            jA.c(2);
            return;
         case 1941601463:
         default:
            var7 = this.x(var5);
            if (var2 != null) {
               var8 = -1136425744;
               var8 = fY.er(var8, 1543333311);
            } else {
               var8 = (Math.max(-1853278629, -1650357905) ^ -38686281)
                  + 600470853;
            }
      }

      while (true) {
         switch (var8) {
            case -2082820579:
               return;
            case -2082820578:
               gn.w(
                  1000,
                  -1,
                  (boolean)((int)-377886277L ^ true),
                  (boolean)((int)-700717427L ^ true),
                  (boolean)(0),
                  (boolean)((int)-1053749289L ^ true),
                  (boolean)((int)-269439599L ^ true),
                  (boolean)((int)693096391L ^ true),
                  (boolean)((int)-1904342310L ^ true),
                  (boolean)(1)
               );
            case -2082820576:
               if (var7 >>> (24) < (8)) {
                  var8 = (Math.max(-1853278629, -1650357905) ^ -38686281)
                     + (600470853);
               } else {
                  var8 = (-242175772) * (-1950620911) * 2076155649 ^ -986453701;
               }
               break;
            case -2082820577:
               UiFont.draw(var1, var2, var3, var4, var7, (boolean)(0), var6);
               return;
            case -2082820575:
            default:
               if (!var2.isEmpty()) {
                  var8 = -1552614810;
                  var8 = fY.et(var8, 259202568);
               } else {
                  var8 = -1853278629;
                  var8 = fY.es(var8, -2017827179);
               }
         }
      }
   }

   private static int C(int var0, int var1) {
      return var0 + (var1 - 7) / (2);
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var12 = -1813861553;
      var12 = fY.bY(var12, -1391938728);

      while (true) {
         switch (var12) {
            case -244192824:
            default:
               float var5 = this.Z.a(1.0F);
               this.ap = var5;
               context.fill(0, 0, this.width, this.height, this.x(-2013265920));
               if (this.as > 0) {
                  var12 = (1781303475) * -1665279841 * 504383673
                     - -1299903327
                     + (1050578686);
               } else {
                  var12 = -987290098;
                  var12 = fY.bH(var12, -1334332784);
               }

               while (true) {
                  int var10000;
                  switch (var12) {
                     case -246349346:
                        if (this.r().indexOf(R) < 0) {
                           var12 = 192139828;
                           var12 = fY.bL(var12, -1085284414);
                        } else {
                           var12 = 553173307;
                           var12 = fY.bK(var12, -1080899564);
                        }
                        continue;
                     case -246349344:
                        if (var5 < Float.intBitsToFloat(1065269330)) {
                           var12 = Math.max(
                                 -1934873132 * 258202295
                                    + (-669931426),
                                 743283798
                              )
                              + -989633137;
                        } else {
                           var12 = (-2134089368) + 955900628 ^ 1217873373;
                        }
                        continue;
                     case -246349343:
                        var10000 = 0;
                        var12 = -1788733387;
                        var12 = fY.bM(var12, -1496205517);
                        break;
                     case -246349342:
                     default:
                        if (this.at <= 0) {
                           var12 = Math.max(
                                 (-987290098 + 1501070440) * (1732417555),
                                 -952779358
                              )
                              + (1909803812);
                        } else {
                           var12 = -671501792;
                           var12 = fY.bI(var12, 1675439221);
                        }
                        continue;
                     case -246349341:
                        eK.a();
                     case -246349345:
                        if (this.ai == R) {
                           var12 = 407499145;
                           var12 = fY.bJ(var12, 663635814);
                        } else {
                           var12 = Math.max(553173307, 2054534895)
                              + -341216735
                              - 2092136993
                              - (-132469489);
                        }
                        continue;
                     case -246349340:
                        this.ai = this.w();
                        var12 = Math.max(553173307, 2054534895)
                           + (-341216735)
                           - 2092136993
                           - (-132469489);
                        continue;
                     case -246349339:
                        var10000 = 1;
                        var12 = ((-1788733387) - (1693412646) + (-1678543487))
                              / 16
                           + -430337341;
                        break;
                     case -246349338:
                        return;
                  }

                  int var6;
                  Matrix3x2fStack var7;

                  var12 = switch (var12) {
                     default -> {
                        var6 = var10000;
                        var7 = context.getMatrices();
                        if (var6 != 0) {
                           yield ((1901041397 - -764799053) / 7 ^ 1290336514)
                              - (-1652320620)
                              + (-1795782754);
                        } else {
                           yield (-2009797246) + 148750701 ^ 657035260;
                        }
                     }
                     case -484444979 -> throw null;
                  };

                  while (true) {
                     switch (var12) {
                        case -1237638895:
                           throw null;
                        case -1237638894:
                        default:
                           float var20 = Float.intBitsToFloat(1064682127) + Float.intBitsToFloat(1025758986) * var5;
                           float var9 = this.aq + this.as / Float.intBitsToFloat(1073741824);
                           float var10 = this.ar + this.at / Float.intBitsToFloat(1073741824);
                           var7.pushMatrix();
                           var7.translate(var9, var10);
                           var7.scale(var20, var20);
                           var7.translate(-var9, -var10);
                           var12 = -2009797246 + (148750701) ^ 657035260;
                           break;
                        case -1237638893:
                           String var8;
                           try {
                              var8 = this.D(context, mouseX, mouseY);
                           } catch (Throwable var19) {
                              Throwable var50 = var19;
                              var12 = -1607029108;
                              var12 = fY.bX(var12, 802781222);
                              switch (var12) {
                                 case 329353342:
                                 default:
                                    while (true) {
                                       boolean var15 = false /* VF: Semaphore variable */;

                                       Throwable var11;
                                       try {
                                          var15 = true;
                                          var11 = var50;
                                          var15 = false;
                                       } finally {
                                          if (var15) {
                                             var12 = -1607029108;
                                             var12 = fY.bX(var12, 802781222);
                                             switch (var12) {
                                                case 329353341:
                                                   return;
                                                case 329353342:
                                                default:
                                                   continue;
                                             }
                                          }
                                       }

                                       var12 = -136438739;
                                       var12 = fY.bN(var12, 1220562919);

                                       while (true) {
                                          switch (var12) {
                                             case -256181079:
                                                throw var11;
                                             case -256181077:
                                                oX.g(
                                                   (boolean)((int)-1487693611L ^ true),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("f484l1lvgv38c", 32) ^ -3620730215207039732L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("l0r5totv5vm7", 32) ^ -5371837856640467257L),
                                                   -1
                                                );
                                             case -256181078:
                                                var7.popMatrix();
                                                var12 = 216430869;
                                                var12 = fY.bQ(var12, -548633602);
                                                break;
                                             case -256181076:
                                             default:
                                                if (var6 != 0) {
                                                   var12 = 209471425;
                                                   var12 = fY.bP(var12, 1353528934);
                                                } else {
                                                   var12 = 216430869;
                                                   var12 = fY.bO(var12, -668542903);
                                                }
                                          }
                                       }
                                    }
                                 case 329353341:
                                    return;
                              }
                           }

                           var12 = Math.max(1453871871, -1272155339) - (1021108571);

                           while (true) {
                              switch (var12) {
                                 case 432763300:
                                 default:
                                    if (var6 != 0) {
                                       var12 = Math.max(
                                             (2103435651) + (1185924780) - 543360025,
                                             -1208796395
                                          )
                                          ^ -1372042564;
                                    } else {
                                       var12 = (-1995376127) * 1724796629 ^ -741269121;
                                    }
                                    break;
                                 case 432763301:
                                    var8 = this.ah(mouseX, mouseY);
                                    var12 = 518352522;
                                    var12 = fY.bT(var12, -7032242);
                                    break;
                                 case 432763302:
                                    if (var8 == null) {
                                       var12 = Math.max(832764000, -771601342) - (400000693);
                                    } else {
                                       var12 = 2082650460;
                                       var12 = fY.bU(var12, -1446529253);
                                    }
                                    break;
                                 case 432763303:
                                    return;
                                 case 432763304:
                                    if (var8 != null) {
                                       var12 = -1052520678
                                          + (-792469617)
                                          - 1253963158
                                          - (763250535);
                                    } else {
                                       var12 = 2021710020;
                                       var12 = fY.bW(var12, -387849467);
                                    }
                                    break;
                                 case 432763305:
                                    var7.popMatrix();
                                    var12 = (-1995376127) * 1724796629 ^ -741269121;
                                    break;
                                 case 432763306:
                                    if (var5 < Float.intBitsToFloat(1057803469)) {
                                       var12 = Math.max(
                                                (-1364301588 - (1073170774)) * (2080157727),
                                                94379497
                                             )
                                             + -650528375
                                          ^ 1225710876;
                                    } else {
                                       var12 = -1062298576;
                                       var12 = fY.bR(var12, 620628259);
                                    }
                                    break;
                                 case 432763307:
                                    var8 = this.ai(mouseX, mouseY);
                                    var12 = 2082650460;
                                    var12 = fY.bV(var12, -931625468);
                                    break;
                                 case 432763308:
                                    GuiDraw.tooltip(context, var8, mouseX, mouseY, this.width, this.height, this.U);
                                    var12 = (
                                          Math.max(2021710020, 744325008) + -381690491
                                             ^ 100839763
                                             ^ 472275052
                                       )
                                       - (1645800905);
                                    break;
                                 case 432763309:
                                    return;
                                 case 432763310:
                                    if (var8 == null) {
                                       var12 = 1186737044;
                                       var12 = fY.bS(var12, -1494638236);
                                    } else {
                                       var12 = ((518352522) + -296058798 + (-1584606267))
                                             * (963522741)
                                          - 1537628719;
                                    }
                                    break;
                                 case 432763311:
                                    return;
                              }
                           }
                     }
                  }
               }
            case -244192823:
               dX.a();
               var12 = -1435276099;
               var12 = fY.bG(var12, 1819139514);
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String D(DrawContext var1, int var2, int var3) {
      int var10 = ((Math.max(589377143, 922769197) ^ 1074639654) + 817123042)
            / 7
         - (2066784843);
      switch (var10) {
         case 2016690282:
         default:
            int var4 = this.U.radius();
            GuiDraw.shadow(var1, this.aq, this.ar, this.as, this.at, var4, this.ap);
            this.y(var1, this.aq, this.ar, this.as, this.at, var4, this.U.windowBackground());
            this.E(var1, this.aq, this.aN(), this.U.sidebar());
            this.E(var1, this.aO(), this.aP(), this.U.panel());
            int[] var10000 = new int[2];
            var10000[0] = this.aN();
            var10000[1] = this.aP();
            int[] var5 = var10000;
            int var6 = var5.length;
            int var7 = 0;
            var10 = 259126942 * (1806116321) / 15
               + (2141324389);

            label157:
            while (true) {
               int var8;
               switch (var10) {
                  case 2131120826:
                     var8 = var5[var7];
                     if (var8 < this.av()) {
                        var10 = (1566466879) - (-363474105) + (1240069890);
                     } else {
                        var10 = -432774947;
                        var10 = fY.fO(var10, -788503074);
                     }
                     break;
                  case 2131120827:
                     ol.i(
                        Double.longBitsToDouble(Long.parseUnsignedLong("e3cpsd95aon70", 32) ^ 6792339090221849824L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3stgsdc1n59mm", 32) ^ -9113565549992696106L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("e1h5g8vi691ug", 32) ^ -2250480090957445168L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("66q0ui27jt6of", 32) ^ 7163008813560142607L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("cqjkc2oclb39f", 32) ^ -8256632940288176849L),
                        -8.0,
                        Double.longBitsToDouble(Long.parseUnsignedLong("9vdfl0cd9p6ev", 32) ^ -6897837860567868961L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("bppcb2clf5v2a", 32) ^ 217733071438543946L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("7a61i341v6bgh", 32) ^ 8437548984900464145L)
                     );
                  case 2131120825:
                  default:
                     if (var7 < var6) {
                        var10 = Math.max(503855216, -2133448441)
                           - 896790269
                           + -1097520505
                           - (673390912);
                     } else {
                        var10 = 1926411135;
                        var10 = fY.fN(var10, -556888928);
                     }
                     continue;
                  case 2131120828:
                     this.F(var1, var2, var3);
                     this.N(var1, var2, var3);
                     this.T(var1, var2, var3);
                     var1.enableScissor(this.aP(), this.ax(), this.av(), Math.max(this.ax(), this.aw() - 24));
                     var10 = (-1517111657) * (1667969319) ^ 2070932156;
                     continue;
                  case 2131120829:
                     try {
                        var18 = this.Y(var1, var2, var3);
                     } catch (Throwable var17) {
                        Throwable var35 = var17;
                        var10 = (1086495313) / (3) - -1768879940;
                        switch (var10) {
                           case 2131045044:
                           default:
                              while (true) {
                                 boolean var13 = false /* VF: Semaphore variable */;

                                 Throwable var9;
                                 try {
                                    var13 = true;
                                    var9 = var35;
                                    var13 = false;
                                 } finally {
                                    if (var13) {
                                       var10 = (1086495313) / (3) - -1768879940;
                                       switch (var10) {
                                          case 2131045043:
                                             throw null;
                                          case 2131045044:
                                          default:
                                             continue;
                                       }
                                    }
                                 }

                                 var10 = 898642919;
                                 var10 = fY.fT(var10, -1251653953);
                                 switch (var10) {
                                    case 137000540:
                                    default:
                                       var1.disableScissor();
                                       throw var9;
                                    case 137000541:
                                       return "value";
                                 }
                              }
                           case 2131045043:
                              throw null;
                        }
                     }

                     var10 = -2099101472;
                     var10 = fY.fR(var10, -461806496);

                     while (true) {
                        switch (var10) {
                           case -226336890:
                              pq.f(
                                 -1,
                                 -1,
                                 10,
                                 0,
                                 8,
                                 -1,
                                 Float.intBitsToFloat(1120403456)
                              );
                              var10 = 934422112;
                              var10 = fY.fM(var10, -535395854);
                              break;
                           case -226336889:
                              this.H(var1, var2, var3);
                              GuiDraw.roundedBorder(var1, this.aq, this.ar, this.as, this.at, var4, this.x(this.U.border()));
                              return var18;
                           case -226336888:
                           default:
                              var1.disableScissor();
                              var10 = 1247510578;
                              var10 = fY.fS(var10, 1471376454);
                        }
                     }
               }

               while (true) {
                  switch (var10) {
                     case -1124956423:
                        break label157;
                     case -1124956422:
                     default:
                        var1.fill(var8 - (1), this.ax(), var8, this.aw() - 24, this.x(this.U.border()));
                        var10 = -432774947;
                        var10 = fY.fP(var10, 348154972);
                        break;
                     case -1124956421:
                        var7++;
                        var10 = -677194407;
                        var10 = fY.fQ(var10, 395171643);
                        continue label157;
                  }
               }
            }
         case 2016690283:
      }

      ua.c(Long.parseUnsignedLong("7uuhc0b55jfec", 32) ^ 9185702780471983566L, Long.parseUnsignedLong("alps5u25khs5h", 32) ^ -6131785099466182473L);
      kF.g(
         (boolean)(0),
         (boolean)((int)1522464634L ^ true),
         (boolean)(1),
         (boolean)(0)
      );
      return SmpPaymentBridge.completionCommand();
   }

   private void E(DrawContext var1, int var2, int var3, int var4) {
      int var5 = -1528051308;
      var5 = fY.gC(var5, -825936128);

      while (true) {
         switch (var5) {
            case 1124202840:
               throw null;
            case 1124202841:
            default:
               if (var3 <= var2) {
                  var5 = 788011169 - 1790437610 - (-2126629283);
               } else {
                  var5 = -1175688745;
                  var5 = fY.gB(var5, -1952671238);
               }
               break;
            case 1124202842:
               return;
            case 1124202843:
               var1.enableScissor(var2, this.ax(), var3, this.aw() - (24));
               this.y(var1, this.aq, this.ar, this.as, this.at, this.U.radius(), var4);
               var1.disableScissor();
               return;
         }
      }
   }

   private void F(DrawContext var1, int var2, int var3) {
      int var4 = this.U.radius();
      var1.enableScissor(this.aq, this.ar, this.av(), this.ar + 38);
      this.y(var1, this.aq, this.ar, this.as, 38 + var4, var4, this.U.titleBar());
      var1.disableScissor();
      this.z(var1, this.aq + 1, this.ar + (38), this.as - 2);
      int var5 = this.aq + (12);
      this.y(
         var1,
         var5,
         this.ar + (9),
         20,
         20,
         6,
         GuiDraw.mix(this.U.surface(), this.U.accent(), Float.intBitsToFloat(1042536202))
      );
      GuiDraw.brandMark(var1, var5 + (5), this.ar + 14, this.x(this.U.accent()));
      this.B(var1, "ALICE", var5 + 28, this.ar + 10, this.U.text(), (boolean)((int)1743869022L ^ true));
      this.A(var1, "by tdungg", var5 + 28, this.ar + 22, this.U.textMuted());
      this.L(var1, this.I(), var2, var3);
   }

   private int[] G() {
      int var2 = ((-1500537576) - (2052289106) ^ -480315257) + 1052924420
         ^ 194842185;
      switch (var2) {
         case 95953420:
         default:
            int[] var1 = this.at();
            if (var1 != null) {
               var2 = 720182387;
               var2 = fY.gO(var2, 1477516073);
            } else {
               var2 = 13787393;
               var2 = fY.gN(var2, -1828182495);
            }

            switch (var2) {
               case 1167714720:
                  int[] var6 = new int[4];
                  var6[0] = this.av() - (88);
                  var6[1] = this.aw() - 24 + (4);
                  var6[2] = 78;
                  var6[3] = 16;
                  return var6;
               case 1167714721:
                  break;
               case 1167714722:
               default:
                  int[] var10000 = new int[4];
                  var10000[0] = var1[25];
                  var10000[1] = var1[26];
                  var10000[2] = var1[27];
                  var10000[3] = var1[28];
                  return var10000;
            }
         case 95953419:
            AutoTotemContract.wantsReserveRefill();
            return new int[0];
      }
   }

   private void H(DrawContext var1, int var2, int var3) {
      int var8 = 934902614;
      var8 = fY.r(var8, 118089976);
      switch (var8) {
         case -159795114:
         default:
            int var4 = this.aw() - (24);
            this.z(var1, this.aq + (1), var4, this.as - (2));
            int var5 = 0;
            Iterator var6 = this.T.getAll().iterator();
            var8 = ((-934278100 ^ -1748894337 ^ -212556851) - 257591881)
                  / (7)
               - (-1640069996);

            label59:
            while (true) {
               switch (var8) {
                  case 1403791952:
                     this.A(var1, "LMB toggle   /   RMB settings   /   Ctrl F search", this.aq + 105, var4 + 8, this.U.textMuted());
                     var8 = -1172763945;
                     var8 = fY.p(var8, -1691399887);
                     continue;
                  case 1403791953:
                     this.y(
                        var1,
                        this.aq + (12),
                        var4 + (10),
                        4,
                        4,
                        2,
                        this.U.accent()
                     );
                     this.A(var1, var5 + " enabled", this.aq + (23), var4 + 8, this.U.textMuted());
                     if (this.as > 530) {
                        var8 = 1812235996;
                        var8 = fY.o(var8, 1801423924);
                     } else {
                        var8 = Math.max(-1172763945, 1591061440) / (11)
                           ^ 1530078670;
                     }
                     continue;
                  case 1403791954:
                     Module var7 = (Module)var6.next();
                     if (var7.isActive()) {
                        var8 = -1448184934;
                        var8 = fY.m(var8, -877373858);
                     } else {
                        var8 = ((1946784988) - 63969545) / 9
                           ^ -2048696667;
                     }
                     break;
                  case 1403791955:
                     int[] var9 = this.G();
                     int var10002 = var9[0];
                     int var10003 = var9[1];
                     int var10004 = var9[2];
                     int var10005 = var9[3];
                     int var10006 = 4;
                     if (M(var2, var3, var9)) {
                        var8 = Math.max(-1449630357 ^ -1761066704, -353968007)
                           - (-435349843);
                     } else {
                        var8 = Math.max(1285885730, -1653819747)
                              / (2)
                              * (-1776069285)
                              * 1876523147
                           ^ -2038589482;
                     }

                     int var10007;
                     label50:
                     while (true) {
                        switch (var8) {
                           case 1484983726:
                           default:
                              var10007 = this.U.sidebarSelected();
                              var8 = -1991928474 / 6 ^ -1453727655;
                              break label50;
                           case 1484983727:
                              var10007 = this.U.surface();
                              var8 = -1991928474;
                              var8 = fY.q(var8, -2070885537);
                              break label50;
                           case 1484983728:
                              ClickGuiKey.open();
                              AccountType.values();
                              var8 = Math.max(-427258453 * -1872379715, -1603963980)
                                 ^ -1508882539;
                        }
                     }

                     switch (var8) {
                        case 1164944327:
                           throw null;
                        case 1164944328:
                        default:
                           this.y(var1, var10002, var10003, var10004, var10005, var10006, var10007);
                           this.A(
                              var1,
                              "HUD editor",
                              var9[0] + 10,
                              var9[1] + (4),
                              this.U.text()
                           );
                           return;
                     }
                  case 1403791956:
                  default:
                     if (var6.hasNext()) {
                        var8 = -1736135975;
                        var8 = fY.l(var8, 983085730);
                     } else {
                        var8 = ((-86421384) * -95376797 ^ 1362281684) - (-1541480341);
                     }
                     continue;
                  case 1403791957:
                     return;
               }

               while (true) {
                  switch (var8) {
                     case -1986300778:
                        var8 = -934278100;
                        var8 = fY.n(var8, -1164425660);
                        continue label59;
                     case -1986300776:
                        GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
                        cw.j(
                           -1,
                           0,
                           -1,
                           64,
                           0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("3kjtqhd68arrq", 32) ^ -405400333993021574L),
                           2
                        );
                     case -1986300777:
                     default:
                        var5++;
                        var8 = ((1946784988) - 63969545) / 9
                           ^ -2048696667;
                  }
               }
            }
         case -159795113:
            throw null;
      }
   }

   private int[] I() {
      int var5 = 1023893631;
      var5 = fY.as(var5, -1161258102);

      while (true) {
         switch (var5) {
            case -929167515:
            default:
               int[] var1 = new int[M.length];
               int var2 = 0;
               var5 = Math.max(-1641409839 / 14, -482206326)
                  - (460064255);

               while (true) {
                  switch (var5) {
                     case -577307817:
                        int[] var6 = new int[4 + M.length];
                        if (com.nnpg.aliceclient.access.b.J.h(this.av(), this.U.padding(), this.ar, var1, var6)) {
                           var5 = -327421583
                                 * 1350950689
                                 * 132408519
                                 / (3)
                              - (1390837578);
                        } else {
                           var5 = -1412131909;
                           var5 = fY.ap(var5, -1879524484);
                        }

                        while (true) {
                           switch (var5) {
                              case -1674576484:
                                 int var3 = 2;
                                 int var4 = 0;
                                 var5 = ((1211515158) + -1474173467) * (1649071415)
                                    - -68505466;

                                 while (true) {
                                    switch (var5) {
                                       case 1510114917:
                                          jT.k(
                                             1,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7j93butquac19", 32) ^ 4147371017433853993L),
                                             64,
                                             -1,
                                             2
                                          );
                                          SlotUtils.pp$5e1649ef$containerId(-2, -1);
                                          return kx.g(100, 13, 12, 0);
                                       case 1510114918:
                                          var4 = 20;
                                          var6[0] = this.av() - this.U.padding() - var3;
                                          var6[1] = this.ar
                                             + ((38) - var4) / (2);
                                          var6[2] = var3;
                                          var6[3] = var4;
                                          return var6;
                                       case 1510114919:
                                       default:
                                          if (var4 < M.length) {
                                             var5 = 207665289;
                                             var5 = fY.aq(var5, 1352613212);
                                          } else {
                                             var5 = 166119986 + (702018683)
                                                ^ 1773942987;
                                          }
                                          break;
                                       case 1510114920:
                                          var6[4 + var4] = var1[var4] + (14);
                                          var3 += var6[4 + var4];
                                          var4++;
                                          var5 = 1211515158;
                                          var5 = fY.ar(var5, -1661329007);
                                    }
                                 }
                              case -1674576483:
                                 bY.h(
                                    7289,
                                    5,
                                    0,
                                    12,
                                    (boolean)(1)
                                 );
                                 var5 = 1463822167;
                                 var5 = fY.ao(var5, -18538068);
                                 break;
                              case -1674576482:
                              default:
                                 return var6;
                           }
                        }
                     case -577307816:
                        var1[var2] = UiFont.width(M[var2]);
                        var2++;
                        var5 = Math.max(-1641409839 / 14, -482206326) - (460064255);
                        break;
                     case -577307815:
                        return new int[0];
                     case -577307814:
                     default:
                        if (var2 < M.length) {
                           var5 = (
                                 Math.max(1819570413, -180442709) - (1508936047)
                                    ^ 1931597911
                              )
                              + 2079636527;
                        } else {
                           var5 = ((928394360) * (-377696753) - -236623907)
                                 / (3)
                              + (-1148077495);
                        }
                  }
               }
            case -929167514:
               nu.n(
                  -5997,
                  0,
                  10,
                  1,
                  2,
                  0,
                  13
               );
               var5 = (1961287910 + (-817424645) + 62194522 - (-1245043206))
                     / (16)
                  + (1846772966);
         }
      }
   }

   private int J() {
      int var2 = -1892156894 * 1219626685 / 4
         + (668751241);
      switch (var2) {
         case 164721487:
            throw null;
         case 164721488:
         default:
            int var1 = 0;
            var2 = -808791203;
            var2 = fY.hB(var2, 112138826);

            while (true) {
               switch (var2) {
                  case 1262798538:
                     var1++;
                     var2 = -808791203;
                     var2 = fY.hD(var2, 1447789083);
                     break;
                  case 1262798539:
                     if (M[var1].equals(this.U.name())) {
                        var2 = 1035743232;
                        var2 = fY.hC(var2, 512794533);
                     } else {
                        var2 = -188127631 / (11) - (-1279901049);
                     }
                     break;
                  case 1262798540:
                  default:
                     if (var1 < M.length) {
                        var2 = -861024234 / (11) - (-1341073469);
                     } else {
                        var2 = Math.max(
                              ((-266470189) + -637256131) * 1379386557 ^ -1531933043,
                              1993761099
                           )
                           ^ 1033021318;
                     }
                     break;
                  case 1262798541:
                     return 0;
                  case 1262798542:
                     sZ.O();
                     return 2;
                  case 1262798543:
                     return var1;
               }
            }
      }
   }

   private int[] K(int[] var1, int var2) {
      int var5 = 224904378;
      var5 = fY.hF(var5, -787997285);

      while (true) {
         switch (var5) {
            case 999583673:
            default:
               int var3 = var1[0] + 1;
               int var4 = 0;
               var5 = (-1943857489) - (-960718568) - (2008343296);

               while (true) {
                  switch (var5) {
                     case 1303485077:
                        var3 += var1[4 + var4];
                        var4++;
                        var5 = -1943857489 - -960718568 - 2008343296;
                        break;
                     case 1303485078:
                        int[] var10000 = new int[4];
                        var10000[0] = var3;
                        var10000[1] = var1[1] + 1;
                        var10000[2] = var1[(4) + var2];
                        var10000[3] = var1[3] - 2;
                        return var10000;
                     case 1303485079:
                     default:
                        if (var4 < var2) {
                           var5 = (-1621915297 - (-426533135) ^ -1138261944 ^ 158452144)
                              + 1070069503;
                        } else {
                           var5 = -1628120413 * 1071121405 ^ -1063098751;
                        }
                        break;
                     case 1303485080:
                        rp.p(-1);
                        com.nnpg.aliceclient.access.b.aq.k(1);
                        return com.nnpg.aliceclient.access.b.Y.m(
                           14,
                           7,
                           10,
                           Double.longBitsToDouble(Long.parseUnsignedLong("a92ulcd8ci1cf", 32) ^ -1978252988765370993L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("82mgfau4g7s6h", 32) ^ -4504145708688609071L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4i7aadikofcej", 32) ^ 656762951227126227L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9m6teea3c2nc8", 32) ^ 2664915411430104456L)
                        );
                  }
               }
            case 999583674:
               qk.p(Double.longBitsToDouble(Long.parseUnsignedLong("4nuine4th6gqn", 32) ^ 8366095401628156759L));
               var5 = 800524494;
               var5 = fY.hE(var5, -2137047287);
         }
      }
   }

   private void L(DrawContext var1, int[] var2, int var3, int var4) {
      int var14 = -621775682;
      var14 = fY.dL(var14, -1786538346);

      while (true) {
         switch (var14) {
            case 547000370:
               gn.B(-1, -8239, 11);
               var14 = (-1473615292 * -460292255 ^ -171941839)
                  - (957799512)
                  + (-1915679101);
               break;
            case 547000371:
            default:
               int var5 = this.U.controlRadius();
               int var6 = Math.max(0, var5 - (1));
               this.y(
                  var1,
                  var2[0],
                  var2[1],
                  var2[2],
                  var2[3],
                  var5,
                  this.U.surface()
               );
               GuiDraw.roundedBorder(
                  var1,
                  var2[0],
                  var2[1],
                  var2[2],
                  var2[3],
                  var5,
                  this.x(this.U.border())
               );
               int var7 = this.J();
               int var8 = 0;
               var14 = -1765702938;
               var14 = fY.dA(var14, -613438038);

               label85:
               while (true) {
                  int[] var9;
                  switch (var14) {
                     case 1536771669:
                     default:
                        if (var8 < M.length) {
                           var14 = (-1558351362 - (818989060))
                                 / 4
                                 * -1554348029
                              + (-1457379654)
                              + (64925732);
                        } else {
                           var14 = -519155921;
                           var14 = fY.dB(var14, 1530297593);
                        }
                        continue;
                     case 1536771670:
                        ob.b(1, 2, 12, 12, 16);
                        bB.n(-1, 2);
                        var14 = (355040159) / (15)
                           + -677655467
                           - (299086040);
                        continue;
                     case 1536771671:
                        return;
                     case 1536771672:
                        var9 = this.K(var2, var8);
                        if (var8 != var7) {
                           var14 = (1155891725) / 11 + (327804477);
                        } else {
                           var14 = -1004992283;
                           var14 = fY.dC(var14, 1043807588);
                        }
                  }

                  int var10000;
                  label82:
                  while (true) {
                     switch (var14) {
                        case 432885542:
                        default:
                           if (M(var3, var4, var9)) {
                              var14 = -318075362;
                              var14 = fY.dE(var14, -12611751);
                           } else {
                              var14 = -1004992283;
                              var14 = fY.dD(var14, -1542998410);
                           }
                           break;
                        case 432885543:
                           var10000 = 0;
                           var14 = 515066075 + -2102267466;
                           break label82;
                        case 432885544:
                           var10000 = 1;
                           var14 = 1136718113;
                           var14 = fY.dF(var14, 25368015);
                           break label82;
                        case 432885545:
                           fI.d(2, -1);
                           lO.l(-1);
                           var14 = -433329614;
                           var14 = fY.dz(var14, 1412428485);
                     }
                  }

                  float var11;
                  label70:
                  switch (var14) {
                     case -1587201391:
                     default:
                        int var10 = var10000;
                        nZ var35 = this.ac[var8];
                        if (var10 != 0) {
                           var14 = Math.max(93444420 * -2069951837, 1665335615)
                              + (1963436831);
                        } else {
                           var14 = Math.max(
                                 Math.max(524044478 ^ -395704558, -817837960),
                                 -140208097
                              )
                              - (-1565440977)
                              - (2091427729);
                        }

                        float var10001;
                        switch (var14) {
                           case -666194851:
                              fU.a();
                              return;
                           case -666194850:
                           default:
                              var10001 = Float.intBitsToFloat(1065353216);
                              var14 = 1834287448;
                              var14 = fY.dG(var14, -496147628);
                              break;
                           case -666194849:
                              var10001 = Float.intBitsToFloat(0);
                              var14 = (
                                    Math.max(1834287448 + (124997464), 1720906588)
                                       ^ 515942910
                                 )
                                 + 1225537377;
                        }

                        switch (var14) {
                           case -1290456912:
                              ur.a();
                           case -1290456913:
                           default:
                              var11 = var35.a(var10001);
                              if (var8 == var7) {
                                 var14 = 1307781641;
                                 var14 = fY.dH(var14, -1219291472);
                              } else {
                                 var14 = Math.max(
                                       (-1789084940 - 49669364 - (-1457555916))
                                          / (10),
                                       1246493926
                                    )
                                    ^ -346710529;
                              }
                              break label70;
                        }
                     case -1587201390:
                        return;
                  }

                  while (true) {
                     int var12;
                     switch (var14) {
                        case -1591844584:
                           var12 = GuiDraw.mix(this.U.textMuted(), this.U.text(), var11);
                           var14 = 599615864;
                           var14 = fY.dJ(var14, -1966950155);
                           break;
                        case -1591844583:
                           if (var11 > Float.intBitsToFloat(1008981770)) {
                              var14 = Math.max(
                                    (192547602) / (8) - -657987184,
                                    340624579
                                 )
                                 + (2021067080);
                           } else {
                              var14 = 799390396;
                              var14 = fY.dI(var14, -1268923332);
                           }
                           continue;
                        case -1591844582:
                           this.y(
                              var1,
                              var9[0],
                              var9[1],
                              var9[2],
                              var9[3],
                              var6,
                              GuiDraw.fade(this.U.rowHover(), var11)
                           );
                           var14 = 799390396
                              + -772954038
                              - (-462002546)
                              - (-1488728493)
                              - -725955315;
                           continue;
                        case -1591844581:
                        default:
                           this.y(
                              var1,
                              var9[0],
                              var9[1],
                              var9[2],
                              var9[3],
                              var6,
                              GuiDraw.mix(this.U.surface(), this.U.text(), Float.intBitsToFloat(1036831949))
                           );
                           var12 = this.U.text();
                           var14 = (599615864) / 6 - (729206439);
                           break;
                        case -1591844580:
                           throw null;
                     }

                     switch (var14) {
                        case -629270463:
                           throw null;
                        case -629270462:
                        default:
                           int var13 = var9[0]
                              + (var9[2] - UiFont.width(M[var8])) / 2;
                           this.A(var1, M[var8], var13, C(var9[1], var9[3]), var12);
                           var8++;
                           var14 = -1765702938;
                           var14 = fY.dK(var14, 174608948);
                           continue label85;
                     }
                  }
               }
         }
      }
   }

   private static boolean M(double var0, double var2, int[] var4) {
      int var5 = 1667742857;
      var5 = fY.hl(var5, -578332190);

      while (true) {
         int var10000;
         switch (var5) {
            case -1596155778:
               if (var0 < var4[0] + var4[2]) {
                  var5 = 1922271046;
                  var5 = fY.hh(var5, 1544973598);
               } else {
                  var5 = -1596207626;
                  var5 = fY.hg(var5, 1057438875);
               }
               continue;
            case -1596155777:
               if (var2 >= var4[1]) {
                  var5 = 43695843;
                  var5 = fY.hj(var5, -365558590);
               } else {
                  var5 = -1596207626;
                  var5 = fY.hi(var5, 1808045220);
               }
               continue;
            case -1596155776:
               throw null;
            case -1596155775:
            default:
               if (var0 >= var4[0]) {
                  var5 = ((-740404882) - 1858536343) / 13 * 675017217
                     - 331201926
                     + (32809165);
               } else {
                  var5 = -1596207626 - (-606846528) + -606794674;
               }
               continue;
            case -1596155774:
               var10000 = 1;
               var5 = (Math.max(2013768010, 542874438) ^ -737936267)
                  - (1619539558)
                  + (-1961795937);
               break;
            case -1596155773:
               if (var2 < var4[1] + var4[3]) {
                  var5 = 2089824863;
                  var5 = fY.hk(var5, 325719792);
               } else {
                  var5 = (-1596207626) - (-606846528) + -606794674;
               }
               continue;
            case -1596155772:
               var10000 = 0;
               var5 = (Math.max(2013768010, 542874438) ^ -737936267)
                  - 1619539558
                  + (-1961795937);
         }

         switch (var5) {
            case -695370377:
               throw null;
            case -695370376:
            default:
               return (boolean)var10000;
         }
      }
   }

   private void N(DrawContext var1, int var2, int var3) {
      int var23 = -1988375399 / (15) - (-1235215314)
         ^ 1372980998;

      while (true) {
         switch (var23) {
            case 275722940:
               com.nnpg.aliceclient.access.b.aB.c(
                  0,
                  0,
                  4,
                  1,
                  -8,
                  -8
               );
               kD.f(2);
               var23 = (877625388 / 8 * -1641990481 ^ 1943260903)
                  - -1059695571
                  - (-1599200445);
               break;
            case 275722941:
            default:
               List var4 = this.r();
               this.S(var4);
               this.A(var1, "WORKSPACE", this.aq + 11, this.ax() + 10, this.U.textMuted());
               int var5 = this.ay();
               int var6 = this.az();
               this.am = com.nnpg.aliceclient.access.b.J.n(this.am, var4.size(), 25, var6 - var5);
               int var7 = this.aA();
               int var8 = this.aB() - var7;
               int var9 = this.U.controlRadius();
               if (this.ah.isBlank()) {
                  var23 = -1608143285 * (-831739833) / 10 / (2)
                     + -904714797;
               } else {
                  var23 = -857333999;
                  var23 = fY.s(var23, -1420984452);
               }

               int var10000;
               switch (var23) {
                  case -899286591:
                     throw null;
                  case -899286590:
                     var10000 = -1;
                     var23 = (1066179705 + 1814427705 ^ -1025962691) + -512875384;
                     break;
                  case -899286589:
                  default:
                     var10000 = v(var4, this.ai);
                     var23 = (1066179705 + (1814427705) ^ -1025962691) + (-512875384);
               }

               int var10;
               float var11;
               float var12;
               switch (var23) {
                  case 1255783958:
                     return;
                  case 1255783959:
                  default:
                     var10 = var10000;
                     nZ var73 = this.ab;
                     if (var10 >= 0) {
                        var23 = 173480466;
                        var23 = fY.t(var23, 198023189);
                     } else {
                        var23 = ((110405731) * -1612837209 + (-61178801))
                              * 1856199905
                           ^ -1942323659
                           ^ -242633168;
                     }

                     float var10001;
                     switch (var23) {
                        case 1136885343:
                        default:
                           var10001 = Float.intBitsToFloat(1065353216);
                           var23 = Math.max(
                                 Math.max((-2057884092) * -928173809, 1000589684), -158127518
                              )
                              + 2144460648;
                           break;
                        case 1136885344:
                           return;
                        case 1136885345:
                           var10001 = Float.intBitsToFloat(0);
                           var23 = -2057884092;
                           var23 = fY.u(var23, -2003102458);
                     }

                     switch (var23) {
                        case -1149916965:
                           nu.r(0, 1, 2);
                           uC.e(2, 2);
                           return;
                        case -1149916964:
                        default:
                           var11 = var73.a(var10001);
                           if (var10 >= 0) {
                              var23 = (
                                    (1129520389 + 15010690 - 2128571250)
                                          / (6)
                                       ^ 2143249900
                                 )
                                 - 688067547;
                           } else {
                              var23 = (-450181620) / (10) + (1664215438);
                           }

                           float var74;
                           switch (var23) {
                              case 1619197275:
                                 gt.p(
                                    (boolean)(1),
                                    (boolean)((int)476917091L ^ true),
                                    -1,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("cp622jn5i4n9f", 32) ^ -902898479802458833L)
                                 );
                                 pc.m(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("473sj5s5i1oaj", 32) ^ 8971050813004767571L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("fh1l7mm6pg95v", 32) ^ 5144984022523847871L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5j2fvb9bhbc3p", 32) ^ 1840282686230737017L)
                                 );
                              case 1619197274:
                              default:
                                 var74 = this.aa.a(var10 * (25));
                                 var23 = -825679077;
                                 var23 = fY.v(var23, 1148221866);
                                 break;
                              case 1619197276:
                                 var74 = this.aa.c();
                                 var23 = -45999652
                                       - -10601972
                                       - (-271617459)
                                    ^ -1644232746;
                           }

                           switch (var23) {
                              case -1813343658:
                                 kQ.a();
                                 com.nnpg.aliceclient.access.b.J.B(
                                    -1, 1000, -5, 0
                                 );
                              case -1813343659:
                              default:
                                 var12 = var74;
                                 var1.enableScissor(this.aq, var5, this.aN() - 1, var6);
                                 if (var11 > Float.intBitsToFloat(1008981770)) {
                                    var23 = Math.max(
                                             -1977882274 - -520822572 ^ 371234900,
                                             1024789154
                                          )
                                          / (14)
                                       ^ 1004403133;
                                 } else {
                                    var23 = Math.max(-1149319771, 622108775) / (6) * -1885542365 + (-536479695);
                                 }
                           }
                     }
               }

               while (true) {
                  switch (var23) {
                     case 1065424834:
                        int var24 = 0;
                        var23 = -1042817869;
                        var23 = fY.w(var23, -738678881);

                        label258:
                        while (true) {
                           int var25;
                           switch (var23) {
                              case -1355775358:
                              default:
                                 if (var24 < var4.size()) {
                                    var23 = -581598127;
                                    var23 = fY.y(var23, -1500184400);
                                 } else {
                                    var23 = -1053242153;
                                    var23 = fY.x(var23, -881477016);
                                 }
                                 continue;
                              case -1355775357:
                                 mC.a();
                                 var23 = Math.max(-806118701 / (13), -1185173063)
                                    ^ 2072727674;
                                 continue;
                              case -1355775356:
                                 var25 = var5 + var24 * (25) - this.am;
                                 if (var25 + 25 <= var5) {
                                    var23 = 208488036;
                                    var23 = fY.z(var23, -1532234687);
                                 } else {
                                    var23 = (-1779419794 - (-802591018) + 1469704843)
                                          * -1964353765
                                          * 416019373
                                       ^ -754032599;
                                 }
                                 break;
                              case -1355775355:
                                 var1.disableScissor();
                                 GuiDraw.scrollbar(
                                    var1,
                                    this.aN() - 3,
                                    var5,
                                    var6 - var5,
                                    var4.size() * 25,
                                    this.am,
                                    this.x(GuiDraw.fade(this.U.text(), Float.intBitsToFloat(1045220557)))
                                 );
                                 return;
                           }

                           label256:
                           while (true) {
                              mV var15;
                              int var16;
                              label235:
                              switch (var23) {
                                 case -438783568:
                                    var24++;
                                    var23 = Math.max(
                                          Math.max(-1042817869 * 837443325, -617204119),
                                          -1701919446
                                       )
                                       + (-738571239);
                                    continue label258;
                                 case -438783567:
                                    ma.h(
                                       (boolean)((int)-644224141L ^ true),
                                       (boolean)(1),
                                       (boolean)((int)-1555823667L ^ true),
                                       (boolean)((int)-146820649L ^ true),
                                       (boolean)((int)-696396579L ^ true),
                                       true
                                    );
                                    var23 = -599298492 - -446737100 ^ -1831748220;
                                    continue;
                                 case -438783566:
                                    var15 = (mV)var4.get(var24);
                                    if (var24 == var10) {
                                       var23 = -1989131922;
                                       var23 = fY.C(var23, -16011635);
                                    } else {
                                       var23 = Math.max(-1775087073, -1952501324) ^ 41602472;
                                    }

                                    switch (var23) {
                                       case -1807179849:
                                          var10000 = 0;
                                          var23 = Math.max(
                                                Math.max(829465862 * (1459131589), 1875914591)
                                                   ^ 1997740829,
                                                -535928623
                                             )
                                             - (1886142473);
                                          break;
                                       case -1807179848:
                                          return;
                                       case -1807179847:
                                       default:
                                          var10000 = 1;
                                          var23 = 829465862;
                                          var23 = fY.D(var23, 1131785810);
                                    }

                                    switch (var23) {
                                       case -1470696391:
                                       default:
                                          var16 = var10000;
                                          if (var2 >= this.aq) {
                                             var23 = Math.max((-1205143623) / 10, -1952235644)
                                                + (1424211527);
                                          } else {
                                             var23 = 301680901;
                                             var23 = fY.E(var23, -420010099);
                                          }
                                          break label235;
                                       case -1470696390:
                                          throw null;
                                    }
                                 case -438783565:
                                 default:
                                    var23 = Math.max(1659340029, 377814555) ^ -2025900723;
                                    continue;
                                 case -438783564:
                                    if (var25 >= var6) {
                                       var23 = ((-1691670560) + (1184694206) ^ 304915229) - 235655886;
                                    } else {
                                       var23 = -102569437;
                                       var23 = fY.A(var23, 723711646);
                                    }
                                    continue;
                                 case -438783563:
                                    var23 = -1053242153;
                                    var23 = fY.B(var23, 1558402416);
                                    continue label258;
                              }

                              label253:
                              while (true) {
                                 switch (var23) {
                                    case 1303697162:
                                       if (var3 >= Math.max(var5, var25)) {
                                          var23 = 269536231;
                                          var23 = fY.F(var23, 1692828661);
                                       } else {
                                          var23 = Math.max(
                                                Math.max(301680901, -222448322)
                                                   - 878699060
                                                   - -1796551528,
                                                994156566
                                             )
                                             + (84163798);
                                       }
                                       break;
                                    case 1303697163:
                                       if (var3 < Math.min(var6, var25 + (25))) {
                                          var23 = Math.max(-2046676687 ^ 1512299264, 76071144)
                                             - 1358728844
                                             - 2003969238
                                             + 295356806;
                                       } else {
                                          var23 = 301680901;
                                          var23 = fY.G(var23, -1848652535);
                                       }
                                       break;
                                    case 1303697164:
                                       var76 = true;
                                       var23 = 1106091961;
                                       var23 = fY.H(var23, 416991723);
                                       break label253;
                                    case 1303697165:
                                    default:
                                       if (var2 < this.aN()) {
                                          var23 = 947546825 / (8)
                                             + 1329209892
                                             - 143956083;
                                       } else {
                                          var23 = Math.max(
                                                Math.max(301680901, -222448322)
                                                   - (878699060)
                                                   - -1796551528,
                                                994156566
                                             )
                                             + 84163798;
                                       }
                                       break;
                                    case 1303697166:
                                       gt.a();
                                       nu.l(
                                          10,
                                          1000,
                                          0,
                                          256,
                                          Float.intBitsToFloat(1073741824)
                                       );
                                       var23 = 2036527841 * 332794885
                                          - (-1869816575)
                                          - (-1638962317)
                                          + (-908860145);
                                       break;
                                    case 1303697167:
                                       var76 = false;
                                       var23 = 1106091961;
                                       var23 = fY.I(var23, -429067940);
                                       break label253;
                                 }
                              }

                              float var18;
                              switch (var23) {
                                 case -237290101:
                                    PathManagerFactory.isPathing();
                                    return;
                                 case -237290100:
                                 default:
                                    boolean var17 = var76;
                                    nZ var77 = this.af.computeIfAbsent(var15.b(), var0 -> new nZ(Float.intBitsToFloat(1096810496)));
                                    if (var17) {
                                       var23 = Math.max(-1513967013 ^ -660720056, 1644214320)
                                          - -1823034947
                                          + -1109403254;
                                    } else {
                                       var23 = -1948635840 + (1009458443) + -538943082;
                                    }

                                    float var79;
                                    switch (var23) {
                                       case -1478120480:
                                       default:
                                          var79 = Float.intBitsToFloat(1065353216);
                                          var23 = -1280363790;
                                          var23 = fY.J(var23, 986928142);
                                          break;
                                       case -1478120478:
                                          gC.i(
                                             -3,
                                             (boolean)((int)-63787749L ^ true),
                                             -1,
                                             16
                                          );
                                          lO.i(
                                             0,
                                             (boolean)((int)412827963L ^ true),
                                             100,
                                             2
                                          );
                                       case -1478120479:
                                          var79 = Float.intBitsToFloat(0);
                                          var23 = -1280363790;
                                          var23 = fY.K(var23, -1160499641);
                                    }

                                    switch (var23) {
                                       case 1671552629:
                                          throw null;
                                       case 1671552630:
                                       default:
                                          var18 = var77.a(var79);
                                          if (var16 == 0) {
                                             var23 = (
                                                      Math.max(950890776, -2111549418) * 1682222325
                                                         ^ -1418620477
                                                   )
                                                   / 13
                                                - 452373161;
                                          } else {
                                             var23 = (-525338140) + -1926918710 ^ -1332605980;
                                          }
                                    }
                              }

                              label248:
                              while (true) {
                                 String var80;
                                 int var10002;
                                 int var10003;
                                 int var10005;
                                 label241:
                                 switch (var23) {
                                    case -582513596:
                                       throw null;
                                    case -582513595:
                                       this.y(
                                          var1,
                                          var7,
                                          var25 + (1),
                                          var8,
                                          23,
                                          var9,
                                          GuiDraw.fade(this.U.rowHover(), var18)
                                       );
                                       var23 = -525338140 + -1926918710 ^ -1332605980;
                                       continue;
                                    case -582513594:
                                       if (var8 > 0) {
                                          var23 = 279236172;
                                          var23 = fY.N(var23, 1110795671);
                                       } else {
                                          var23 = (-525338140) + -1926918710 ^ -1332605980;
                                       }
                                       continue;
                                    case -582513593:
                                       var80 = var15.b();
                                       var10002 = var7 + 7;
                                       var10003 = var25 + (6);
                                       if (var16 != 0) {
                                          var23 = Math.max(-1818236060, -867104026) - -300528708;
                                       } else {
                                          var23 = -348590735;
                                          var23 = fY.O(var23, 954907557);
                                       }

                                       switch (var23) {
                                          case -566575318:
                                          default:
                                             var10005 = this.U.accent();
                                             var23 = Math.max(
                                                   (172749497) - (205664358) ^ -1938318998,
                                                   249889434
                                                )
                                                - -1127054206
                                                - 934374972;
                                             break label241;
                                          case -566575317:
                                             wk.e(10.0F, 1);
                                             pq.a();
                                             return;
                                          case -566575316:
                                             var10005 = this.U.textMuted();
                                             var23 = Math.max(
                                                   172749497 - (205664358) ^ -1938318998, 249889434
                                                )
                                                - (-1127054206)
                                                - (934374972);
                                             break label241;
                                       }
                                    case -582513592:
                                    default:
                                       if (var18 > Float.intBitsToFloat(1008981770)) {
                                          var23 = -1144713889;
                                          var23 = fY.M(var23, -1122635488);
                                       } else {
                                          var23 = -525338140;
                                          var23 = fY.L(var23, -1686239824);
                                       }
                                       continue;
                                    case -582513591:
                                       int var19 = C(var25, 25);
                                       String var20 = this.Q(var15);
                                       if (!var20.isEmpty()) {
                                          var23 = 967217684 * -97550447
                                             ^ 845090742;
                                       } else {
                                          var23 = Math.max(1087350741 ^ 390820529, 180141153)
                                             - -966709629;
                                       }

                                       while (true) {
                                          switch (var23) {
                                             case -1859934496:
                                                fh.i();
                                                lN.h(13, 4);
                                             case -1859934494:
                                             default:
                                                this.P(var1, var20, this.aB() - (5) - UiFont.width(var20), var19);
                                                var23 = Math.max(1087350741 ^ 390820529, 180141153)
                                                   - (-966709629);
                                                break;
                                             case -1859934495:
                                                String var21 = GuiDraw.ellipsize(var15.b(), this.R(var15));
                                                if (var16 != 0) {
                                                   var23 = -400397447;
                                                   var23 = fY.R(var23, 53608384);
                                                } else {
                                                   var23 = 420520194;
                                                   var23 = fY.Q(var23, 1582539223);
                                                }

                                                switch (var23) {
                                                   case 815361408:
                                                      var10000 = GuiDraw.mix(
                                                         this.U.textMuted(), this.U.text(), Float.intBitsToFloat(1051931443) + var18 * 0.5F
                                                      );
                                                      var23 = 1425756993
                                                         + (712870027);
                                                      break;
                                                   case 815361409:
                                                      return;
                                                   case 815361410:
                                                   default:
                                                      var10000 = this.U.text();
                                                      var23 = 1425756993 + (712870027);
                                                }

                                                switch (var23) {
                                                   case 2138627021:
                                                      fd.m(
                                                         (boolean)((int)-1213777588L ^ true), (boolean)((int)1190763369L ^ true), 3
                                                      );
                                                   case 2138627020:
                                                   default:
                                                      int var22 = var10000;
                                                      this.A(var1, var21, this.aC(), var19, var22);
                                                      var23 = Math.max(1659340029, 377814555)
                                                         ^ -2025900723;
                                                      continue label256;
                                                }
                                          }
                                       }
                                    case -582513590:
                                       if (this.ap >= Float.intBitsToFloat(1057803469)) {
                                          var23 = Math.max(2060375112, 110006503) - (-248587577)
                                             ^ -237935464
                                             ^ -1526132386;
                                       } else {
                                          var23 = -1725916219
                                                + (-730885103)
                                                + (238619599)
                                                + (-1893518453)
                                             ^ -676600967;
                                       }
                                       continue;
                                 }

                                 while (true) {
                                    switch (var23) {
                                       case 2113562746:
                                          pk.i(100, 6, 1);
                                          var23 = (
                                                (Math.max(917397691, 1732470006) - 1046940330)
                                                      / (2)
                                                   ^ -1577636730
                                             )
                                             + (-289392312);
                                          break;
                                       case 2113562747:
                                       default:
                                          GuiDraw.categoryIcon(var1, var80, var10002, var10003, this.x(var10005));
                                          var23 = -1725916219;
                                          var23 = fY.P(var23, 899433663);
                                          continue label248;
                                    }
                                 }
                              }
                           }
                        }
                     case 1065424835:
                        return;
                     case 1065424836:
                     default:
                        if (var8 > 0) {
                           var23 = Math.max(1805205328 ^ 1899703999, 1098580703)
                              ^ 2130318618;
                        } else {
                           var23 = Math.max(-1149319771, 622108775)
                                 / (6)
                                 * -1885542365
                              + (-536479695);
                        }
                        break;
                     case 1065424837:
                        int var13 = var5 + Math.round(var12) - this.am + 1;
                        int var14 = 23;
                        this.y(var1, var7, var13, var8, var14, var9, GuiDraw.fade(this.U.sidebarSelected(), var11));
                        this.y(
                           var1,
                           var7,
                           var13 + 5,
                           2,
                           var14 - (10),
                           1,
                           GuiDraw.fade(this.U.accent(), var11)
                        );
                        var23 = Math.max(-1149319771, 622108775)
                              / 6
                              * -1885542365
                           + -536479695;
                  }
               }
         }
      }
   }

   private String O(mV var1) {
      int var6 = Math.max(-553934589, -393774031) + -1161703816 - -592367663;
      int var2;
      int var3;
      switch (var6) {
         case -963110185:
            ct.a();
         case -963110184:
         default:
            var2 = 0;
            var3 = 0;
            if (var1.a() != null) {
               var6 = -589978574;
               var6 = fY.gr(var6, 1817062074);
            } else {
               var6 = -1028119738 * 1236292869 * -1646572721
                  - 742315813;
            }
      }

      String var10000;
      label90:
      while (true) {
         Iterator var4;
         switch (var6) {
            case 255607260:
               var4 = this.T.getAll().iterator();
               var6 = -119046937;
               var6 = fY.gw(var6, -1994161650);
               break;
            case 255607261:
               if (var1 == R) {
                  var6 = 1856297089;
                  var6 = fY.gv(var6, -481629907);
               } else {
                  var6 = 1023685965;
                  var6 = fY.gu(var6, 1714307850);
               }
               continue;
            case 255607262:
               var10000 = "";
               var6 = -1589813667;
               var6 = fY.gA(var6, -1543616909);
               break label90;
            case 255607263:
               if (var3 == 0) {
                  var6 = Math.max((1794169067) / 11, 124529326)
                     + 92500984;
               } else {
                  var6 = -892559285 * -1461754567 + 1394211375;
               }
               continue;
            case 255607264:
               return "1";
            case 255607265:
            default:
               var4 = this.T.getGroup(var1.a()).iterator();
               var6 = 1915036945 + 310368336 + (2110623070);
               break;
            case 255607266:
               var10000 = var2 + "/" + var3;
               var6 = (-1589813667)
                  - -886066369
                  - 1387543152
                  + 1541572062
                  - 1566667087
                  - 553532558;
               break label90;
         }

         label85:
         while (true) {
            Module var5;
            switch (var6) {
               case 41061052:
                  Color.fromPacked(-7);
                  mD.e(Double.longBitsToDouble(Long.parseUnsignedLong("ffk3qljbtt3lp", 32) ^ -5201522686838272327L), -1);
                  var6 = Math.max(
                        Math.max(
                           (1988281647) / (3) / 4, 3782062
                        ),
                        1704658228
                     )
                     ^ 363207766;
                  continue;
               case 41061053:
                  var5 = (Module)var4.next();
                  if (!var5.favorite) {
                     var6 = 420608040 / 10 - (413310911);
                  } else {
                     var6 = Math.max(
                           Math.max(1285356404 * 1316683573, 554270498)
                              * -388975387,
                           -1225582348
                        )
                        - (1479167571);
                  }
                  break;
               case 41061054:
                  if (!var4.hasNext()) {
                     var6 = Math.max(
                           (1023685965)
                              - 1221913992
                              + (-676593818)
                              - -953873794,
                           -1033028886
                        )
                        ^ 193625458;
                     continue label90;
                  }

                  var6 = -593380101;
                  var6 = fY.gx(var6, 657772914);
                  continue;
               case 41061055:
               default:
                  if (var4.hasNext()) {
                     var6 = Math.max(-1815624475, 1066440875) * (-1664140031) ^ 1480908139;
                  } else {
                     var6 = -106713264 / (7) * 618677173 * -775405171
                        + 1350424465;
                  }
                  continue;
               case 41061056:
                  var5 = (Module)var4.next();
                  var3++;
                  if (var5.isActive()) {
                     var6 = 1426940053;
                     var6 = fY.gs(var6, 2064952511);
                  } else {
                     var6 = ((1062051050) * -1530389781 * (-1472223061) ^ -755111081)
                           / (4)
                        ^ -272170381;
                  }
                  break;
               case 41061057:
                  var6 = Math.max(
                        1023685965 - 1221913992 + (-676593818) - -953873794,
                        -1033028886
                     )
                     ^ 193625458;
                  continue label90;
            }

            while (true) {
               switch (var6) {
                  case -371250112:
                     var6 = (1915036945) + (310368336) + (2110623070);
                     continue label85;
                  case -371250111:
                     var3++;
                     if (var5.isActive()) {
                        var6 = -1980200346;
                        var6 = fY.gy(var6, 228984344);
                     } else {
                        var6 = 949871255 * -130819725 ^ 1506600087;
                     }
                     break;
                  case -371250110:
                     var6 = (-119046937) / (13)
                        + (1760467361)
                        + -1710248851;
                     continue label85;
                  case -371250109:
                     return "1";
                  case -371250108:
                     var2++;
                     var6 = 949871255;
                     var6 = fY.gz(var6, 79401016);
                     break;
                  case -371250107:
                     var6 = (-119046937) / (13)
                        + (1760467361)
                        + -1710248851;
                     continue label85;
                  case -371250106:
                  default:
                     var2++;
                     var6 = 1062051050;
                     var6 = fY.gt(var6, 995404875);
               }
            }
         }
      }

      switch (var6) {
         case 1625049263:
         default:
            return var10000;
         case 1625049264:
            com.nnpg.aliceclient.access.b.J.n(
               1, -1, 2, 2
            );
            return "";
      }
   }

   private void P(DrawContext var1, String var2, int var3, int var4) {
      int var8 = -532953335;
      var8 = fY.hu(var8, -558216257);
      String var6;
      String var7;
      switch (var8) {
         case -1848653246:
            tU.values();
         case -1848653247:
         default:
            int var5 = var2.indexOf(47);
            if (var5 < 0) {
               var8 = Math.max(1914888254 + (-962492923), -170077930) / (11)
                  + 855425284;
            } else {
               var8 = 1727527080;
               var8 = fY.hn(var8, 423656966);
            }

            String var10000;
            switch (var8) {
               case 942006678:
                  mJ.f(
                     -8,
                     0,
                     1,
                     5,
                     1,
                     0,
                     0,
                     2,
                     -7,
                     1000
                  );
                  hW.k(-5, 13);
               case 942006677:
               default:
                  var10000 = var2;
                  var8 = ((-381467016) - -845228726 - -1680187263) * 196524113
                     - (77977661)
                     - -1394896024;
                  break;
               case 942006679:
                  var10000 = var2.substring(0, var5);
                  var8 = ((-381467016) - (-845228726) - (-1680187263)) * 196524113
                     - (77977661)
                     - (-1394896024);
            }

            switch (var8) {
               case 1130902295:
                  ua.x(Double.longBitsToDouble(Long.parseUnsignedLong("dauhk2l07r3ub", 32) ^ -7675765349018660917L));
                  return;
               case 1130902296:
               default:
                  var6 = var10000;
                  if (var5 < 0) {
                     var8 = 749190665;
                     var8 = fY.hp(var8, 2139331827);
                  } else {
                     var8 = -874778649;
                     var8 = fY.ho(var8, -1866107762);
                  }

                  switch (var8) {
                     case -1222122010:
                        throw null;
                     case -1222122009:
                        var10000 = var2.substring(var5);
                        var8 = -1276811721;
                        var8 = fY.hr(var8, -27939300);
                        break;
                     case -1222122008:
                     default:
                        var10000 = "";
                        var8 = -1276811721;
                        var8 = fY.hq(var8, -65850767);
                  }

                  switch (var8) {
                     case -1886880360:
                        throw null;
                     case -1886880359:
                     default:
                        var7 = var10000;
                        if ("0".equals(var6)) {
                           var8 = Math.max(-1124998587, -2115413664) ^ -513997694;
                        } else {
                           var8 = -1018599538;
                           var8 = fY.hs(var8, -290136479);
                        }
                  }
            }
      }

      int var10005;
      label57:
      while (true) {
         switch (var8) {
            case 1571612359:
            default:
               var10005 = this.U.textMuted();
               var8 = 749108265;
               var8 = fY.ht(var8, 1066701435);
               break label57;
            case 1571612360:
               GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
               var8 = 1887063409;
               var8 = fY.hm(var8, -1014877009);
               break;
            case 1571612361:
               var10005 = this.U.accent();
               var8 = ((749108265 + (-1445971376)) / 13 - 1619781438)
                     * (397517091)
                  + (-135683225);
               break label57;
         }
      }

      switch (var8) {
         case 375864651:
         default:
            this.A(var1, var6, var3, var4, var10005);
            this.A(var1, var7, var3 + UiFont.width(var6), var4, GuiDraw.fade(this.U.textMuted(), Float.intBitsToFloat(1061158912)));
            return;
         case 375864652:
            throw null;
      }
   }

   private String Q(mV var1) {
      int var5 = -710714093;
      var5 = fY.hA(var5, 848578123);
      String var2;
      int[] var3;
      switch (var5) {
         case 1679546708:
            ka.values();
            return "false";
         case 1679546709:
         default:
            var2 = this.O(var1);
            if (var2.isEmpty()) {
               var5 = 890228725 / 11 * (-1064840199) - -1050563195;
            } else {
               var5 = Math.max(1941163938, -438737242) ^ 1573489755;
            }

            switch (var5) {
               case 779764727:
               default:
                  return var2;
               case 779764728:
                  throw null;
               case 779764729:
                  var3 = new int[2];
                  if (com.nnpg.aliceclient.access.b.J.r(UiFont.width(var1.b()), UiFont.width(var2), this.aD(), var3)) {
                     var5 = -384103869;
                     var5 = fY.hx(var5, -700465822);
                  } else {
                     var5 = 2132196985;
                     var5 = fY.hw(var5, -995853748);
                  }
            }
      }

      while (true) {
         String var10000;
         switch (var5) {
            case 1851597864:
               HudDraw.background();
               tM.m(
                  Double.longBitsToDouble(Long.parseUnsignedLong("c3tvhmu8eoreb", 32) ^ -9081524352856592949L),
                  8,
                  Double.longBitsToDouble(Long.parseUnsignedLong("b8im40gareea2", 32) ^ -833513359193720510L)
               );
               var5 = -30522296;
               var5 = fY.hv(var5, 290486732);
               continue;
            case 1851597865:
            default:
               if (var3[0] == 1) {
                  var5 = (
                        Math.max(((891174499) + -2100417844) * (137369009), 1146811632)
                           ^ 1666903521
                     )
                     - -1197280026;
               } else {
                  var5 = -120510547 / (9) - (-1864987928);
               }
               continue;
            case 1851597866:
               int var4 = UiFont.width(var1.b()) + 6 + UiFont.width(var2);
               if (var4 <= this.aD()) {
                  var5 = (1133755482 ^ -725383051 ^ -889187388 ^ -1043015916)
                     - -1411462706;
               } else {
                  var5 = 1606614830 / 5 / 9 ^ -209264603;
               }

               switch (var5) {
                  case -240769231:
                  default:
                     var10000 = var2;
                     var5 = 344686759 + -2399371;
                     break;
                  case -240769230:
                     var10000 = "";
                     var5 = 344686759 + (-2399371);
                     break;
                  case -240769229:
                     eT.y(-1, -1);
                     oY.l((boolean)((int)2063905687L ^ true), Double.longBitsToDouble(Long.parseUnsignedLong("6l0qt598n9irr", 32) ^ -3066004484972557445L));
                     return "key";
               }

               switch (var5) {
                  case 342287388:
                  default:
                     return var10000;
                  case 342287389:
                     uz.c(
                        -15072,
                        2,
                        (boolean)((int)1336521113L ^ true),
                        2,
                        (boolean)((int)-537092198L ^ true),
                        2
                     );
                     InvUtils.shiftClick();
                     return kM.p(Long.parseUnsignedLong("9mo7kijqqrg8e", 32) ^ 7250526479452356337L, Long.parseUnsignedLong("12m57lgstbmgn", 32) ^ 1249933254741842453L);
               }
            case 1851597867:
               var10000 = var2;
               var5 = -1695893018;
               var5 = fY.hy(var5, 11968743);
               break;
            case 1851597868:
               var10000 = "";
               var5 = -1695893018;
               var5 = fY.hz(var5, -1489628747);
         }

         switch (var5) {
            case -1646645944:
               ja.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1lgr1bkfs41c7", 32) ^ -6547282380673907321L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c7dqngh1tr1nh", 32) ^ -8961222607951264015L)
               );
               rp.e(
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)723337744L ^ true),
                  (boolean)(0),
                  (boolean)((int)1197217851L ^ true),
                  (boolean)((int)-638264454L ^ true)
               );
            case -1646645945:
            default:
               return var10000;
         }
      }
   }

   private int R(mV var1) {
      int var3 = 456511198;
      var3 = fY.eq(var3, -1096162727);
      switch (var3) {
         case -1614406069:
            dz.n(
               1000,
               -4,
               0,
               -1,
               -1
            );
            wa.f(Long.parseUnsignedLong("1id8dsvevhfo5", 32) ^ 1816373314226536196L);
            return gp.f(10, 2);
         case -1614406068:
         default:
            String var2 = this.Q(var1);
            int var10000 = 0;
            int var10001 = this.aD();
            if (var2.isEmpty()) {
               var3 = 613729839;
               var3 = fY.en(var3, -1899659466);
            } else {
               var3 = -236833756;
               var3 = fY.em(var3, 539955197);
            }

            int var10002;
            switch (var3) {
               case 1111019902:
                  throw null;
               case 1111019903:
               default:
                  var10002 = 0;
                  var3 = 1354436215;
                  var3 = fY.eo(var3, -1550762576);
                  break;
               case 1111019904:
                  var10002 = UiFont.width(var2) + 6;
                  var3 = 1354436215;
                  var3 = fY.ep(var3, -2053311678);
            }

            switch (var3) {
               case 66235624:
               default:
                  return Math.max(var10000, var10001 - var10002);
               case 66235625:
                  throw null;
            }
      }
   }

   private void S(List<mV> var1) {
      int var4 = -396212640;
      var4 = fY.ha(var4, 901450367);

      while (true) {
         switch (var4) {
            case 395859158:
               return;
            case 395859159:
               kx.a();
               kN.g(2, -1, 13, 2);
               return;
            case 395859160:
            default:
               if (!this.an) {
                  var4 = ((-580260849) + 2049119819 ^ -496792562) - (-1638516354);
               } else {
                  var4 = -1707172161 ^ -1712038672 ^ 340956822;
               }
               break;
            case 395859161:
               this.an = (boolean)(0);
               int var2 = v(var1, this.ai);
               if (var2 < 0) {
                  var4 = 1824710933;
                  var4 = fY.gZ(var4, -636439488);
               } else {
                  var4 = (-872514587 + 2099844760) * -1015108999
                     - (132579078)
                     - (834238821);
               }

               switch (var4) {
                  case -236927320:
                     oX.d(
                        (boolean)((int)997471626L ^ true),
                        (boolean)((int)2102549773L ^ true),
                        (boolean)((int)-595296277L ^ true),
                        (boolean)((int)203734518L ^ true)
                     );
                     gn.s(1);
                     return;
                  case -236927319:
                  default:
                     return;
                  case -236927318:
                     int var3 = this.az() - this.ay();
                     this.am = com.nnpg.aliceclient.access.b.J.o(var2, this.am, var3);
                     return;
               }
         }
      }
   }

   private void T(DrawContext var1, int var2, int var3) {
      int var30 = (1535710498) * (1897938317) - -448157492;

      label292:
      while (true) {
         int var4;
         int var5;
         int var6;
         int var7;
         switch (var30) {
            case -713026325:
               break label292;
            case -713026324:
               var4 = this.aO();
               var5 = this.aP();
               var6 = this.U.controlRadius();
               var7 = this.U.padding();
               if (this.ah.isBlank()) {
                  var30 = 1854823755;
                  var30 = fY.aM(var30, -465731402);
               } else {
                  var30 = Math.max(-111797980, 130390884) - -523091062 ^ -616037932;
               }
               break;
            case -713026323:
               this.Y.setBounds(0, 0, 0, 0);
               return;
            case -713026322:
            default:
               if (!this.aQ()) {
                  var30 = ((1654527333 - -194943219) * 1842007523 ^ 1072585055)
                     + 1931547241
                     - (-53066029);
               } else {
                  var30 = -18164904 / (3) / (5) + -711815331;
               }
               continue;
         }

         String var10000;
         label289:
         while (true) {
            switch (var30) {
               case -38054389:
                  var10000 = this.ai.b();
                  var30 = (-1906419098 * (1784083879) - -1916721074) * -360903097
                     ^ 1220977009;
                  break label289;
               case -38054388:
                  var10000 = "Modules";
                  var30 = ((-1906419098) * (1784083879) - -1916721074) * (-360903097)
                     ^ 1220977009;
                  break label289;
               case -38054387:
               default:
                  if (this.ai == null) {
                     var30 = (31656072) * (900177863) - (885310380);
                  } else {
                     var30 = -423412770 + (-1295726414) ^ 1378696359 ^ 907963964;
                  }
                  break;
               case -38054386:
                  var10000 = "Search results";
                  var30 = -1906419098;
                  var30 = fY.aN(var30, 273425723);
                  break label289;
               case -38054385:
                  break label292;
            }
         }

         switch (var30) {
            case 619740116:
               mK.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5j8aoadgi83qn", 32) ^ -1850600856737280169L),
                  (boolean)((int)375963039L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("39904n9i7tut7", 32) ^ 816282631057374119L)
               );
               lw.b(2);
               return;
            case 619740117:
            default:
               String var8 = var10000;
               this.aa(var1, var8, var4 + var7, this.ax() + (8), var5 - var4 - var7 * (2));
               this.Y
                  .setBounds(
                     var4 + var7,
                     this.aE(),
                     Math.max(0, var5 - var4 - 2 * var7 - (1)),
                     this.aF()
                  );
               if (this.ap >= Float.intBitsToFloat(1057803469)) {
                  var30 = 148304968;
                  var30 = fY.aO(var30, -1315493210);
               } else {
                  var30 = Math.max(
                        ((-700124485) - -277612784 ^ 1913768587) + 594670323,
                        -1876521669
                     )
                     + 1618861186;
               }
         }

         label283:
         while (true) {
            switch (var30) {
               case 414253203:
               default:
                  this.Y.render(var1, var2, var3, this.U);
                  this.V(var1);
                  var30 = -700124485;
                  var30 = fY.aP(var30, 1955001546);
                  break;
               case 414253204:
                  dP.l(
                     Double.longBitsToDouble(Long.parseUnsignedLong("6m13hip6r5pbm", 32) ^ -3101729352988826250L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("92efkv69362gq", 32) ^ 5849600843760994842L)
                  );
                  kx.g(1, 1, 0, 1);
               case 414253205:
                  break label283;
            }
         }

         int var9 = this.aG();
         int var10 = this.aH();
         int var11 = 34;
         List var12 = this.n();
         this.al = this.as(var12);
         if (var12.isEmpty()) {
            var30 = -1959991153;
            var30 = fY.aQ(var30, 1304478567);
         } else {
            var30 = (Math.max(-1714808039, -1526906894) + 91424554 ^ -452368950)
               - -1471778075
               - -1105278645;
         }

         switch (var30) {
            case -384571738:
               int var13 = this.aI();
               int var14 = this.aJ() - var13;
               int var15 = this.aK();
               int var16 = this.aL() - var15;
               var1.enableScissor(var4, var9, var5 - 1, var10);
               int var17 = 0;
               var30 = 769824711 / 16 * 1985772443 - 699857552;

               label278:
               while (true) {
                  int var18;
                  switch (var30) {
                     case 1632286595:
                        var1.disableScissor();
                        GuiDraw.scrollbar(
                           var1,
                           var5 - (3),
                           var9,
                           var10 - var9,
                           var12.size() * var11,
                           this.al,
                           this.x(GuiDraw.fade(this.U.text(), 0.2F))
                        );
                        return;
                     case 1632286597:
                        kx.y(
                           1,
                           5,
                           -1,
                           -7,
                           0,
                           100
                        );
                     case 1632286596:
                     default:
                        if (var17 < var12.size()) {
                           var30 = -2049281394;
                           var30 = fY.aR(var30, 1452268403);
                        } else {
                           var30 = Math.max(510576259 + -1125071502, 1503255562)
                                 / (14)
                              - (-1524911198);
                        }
                        continue;
                     case 1632286598:
                        var18 = var9 + var17 * var11 - this.al;
                        if (var18 + var11 <= var9) {
                           var30 = (-978476290) + -118236589 ^ 390632476;
                        } else {
                           var30 = 342567870;
                           var30 = fY.aS(var30, -906058974);
                        }
                  }

                  label274:
                  while (true) {
                     Module var19;
                     pC var20;
                     switch (var30) {
                        case -1444288184:
                           var30 = 510576259;
                           var30 = fY.aU(var30, 1116165880);
                           continue label278;
                        case -1444288183:
                           var17++;
                           var30 = 769824711 / (16) * 1985772443 - (699857552);
                           continue label278;
                        case -1444288182:
                           throw null;
                        case -1444288181:
                           var19 = (Module)var12.get(var17);
                           var20 = this.ag.computeIfAbsent(var19, var0 -> new pC());
                           if (this.aT(var2, var3)) {
                              var30 = -1914534425;
                              var30 = fY.aV(var30, 216781884);
                           } else {
                              var30 = Math.max(987438888, -1084387063)
                                 + 1117948849
                                 - (-1457085892)
                                 - (-274077599);
                           }
                           break;
                        case -1444288180:
                           if (var18 >= var10) {
                              var30 = 1813264647 / (10)
                                 - 1625614648;
                           } else {
                              var30 = -1976525487;
                              var30 = fY.aT(var30, -692560157);
                           }
                           continue;
                        case -1444288179:
                        default:
                           var30 = (-900991858 + (-1303160017) + (-1281068384) ^ -538883256)
                                 - -1951526041
                              ^ -904028953;
                           continue;
                     }

                     label271:
                     while (true) {
                        switch (var30) {
                           case -458416070:
                              throw null;
                           case -458416069:
                              var84 = 1;
                              var30 = Math.max(1001281635, -1636025814) + 762748167;
                              break label271;
                           case -458416068:
                              var84 = 0;
                              var30 = 1001281635;
                              var30 = fY.aZ(var30, 5159256);
                              break label271;
                           case -458416067:
                              if (var3 < var18 + var11) {
                                 var30 = -425128609;
                                 var30 = fY.aY(var30, -2110056462);
                              } else {
                                 var30 = 987438888;
                                 var30 = fY.aX(var30, 1584082896);
                              }
                              break;
                           case -458416066:
                           default:
                              if (var3 >= var18) {
                                 var30 = -944504133
                                    - 205428388
                                    - -691516454;
                              } else {
                                 var30 = 987438888;
                                 var30 = fY.aW(var30, -1006504356);
                              }
                        }
                     }

                     while (true) {
                        switch (var30) {
                           case 1764029801:
                              ow.m(3, -3);
                              var30 = (1096756730) + -388811586 - (1156835726);
                              break;
                           case 1764029802:
                           default:
                              int var21 = var84;
                              nZ var85 = var20.a;
                              if (var21 != 0) {
                                 var30 = -1478090778;
                                 var30 = fY.ba(var30, 366040644);
                              } else {
                                 var30 = (
                                          ((1885881684) - (1335832727)) * -1506209601
                                             + 1674176365
                                       )
                                       / 4
                                    ^ -1723030723;
                              }

                              float var10001;
                              switch (var30) {
                                 case 2088824609:
                                    var10001 = Float.intBitsToFloat(0);
                                    var30 = -1026965466;
                                    var30 = fY.bb(var30, 344331194);
                                    break;
                                 case 2088824610:
                                 default:
                                    var10001 = Float.intBitsToFloat(1065353216);
                                    var30 = Math.max(-1026965466 / 9, -2006051256)
                                       - (-2022224660);
                                    break;
                                 case 2088824611:
                                    throw null;
                              }

                              while (true) {
                                 switch (var30) {
                                    case 1908117385:
                                       ei.f(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("48hciqm7k5pof", 32) ^ 296273121428825871L), (boolean)((int)-921042041L ^ true)
                                       );
                                       var30 = Math.max(Math.max((-1920747614) / 9, -1843063587), -340298765)
                                          ^ -364425523;
                                       break;
                                    case 1908117386:
                                    default:
                                       float var22 = var85.a(var10001);
                                       nZ var86 = var20.b;
                                       if (var19 == this.aj) {
                                          var30 = 126125373;
                                          var30 = fY.bd(var30, 1857612907);
                                       } else {
                                          var30 = -842361670;
                                          var30 = fY.bc(var30, 21869617);
                                       }

                                       switch (var30) {
                                          case 2063432135:
                                          default:
                                             var10001 = Float.intBitsToFloat(1065353216);
                                             var30 = -604152054;
                                             var30 = fY.be(var30, 1852440666);
                                             break;
                                          case 2063432136:
                                             throw null;
                                          case 2063432137:
                                             var10001 = Float.intBitsToFloat(0);
                                             var30 = -604152054;
                                             var30 = fY.bf(var30, -2147083589);
                                       }

                                       while (true) {
                                          switch (var30) {
                                             case 1695223100:
                                             default:
                                                float var23 = var86.a(var10001);
                                                nZ var87 = var20.c;
                                                if (var19.isActive()) {
                                                   var30 = (1582975686) + -1320727417 - (-1787796000);
                                                } else {
                                                   var30 = -1144200766;
                                                   var30 = fY.bg(var30, -1931310110);
                                                }

                                                switch (var30) {
                                                   case 2050044268:
                                                      UiFont.fontId((boolean)((int)1511429330L ^ true));
                                                   case 2050044269:
                                                   default:
                                                      var10001 = Float.intBitsToFloat(1065353216);
                                                      var30 = -730888045
                                                         + -2041633005
                                                         - (2069448800);
                                                      break;
                                                   case 2050044270:
                                                      var10001 = Float.intBitsToFloat(0);
                                                      var30 = 1981625671;
                                                      var30 = fY.bh(var30, 253348799);
                                                }

                                                float var24;
                                                int var25;
                                                int var26;

                                                var30 = switch (var30) {
                                                   default -> {
                                                      var24 = var87.a(var10001);
                                                      var25 = var18 + 1;
                                                      var26 = var11 - 2;
                                                      if (var24 > Float.intBitsToFloat(1008981770)) {
                                                         yield (
                                                               Math.max(
                                                                     296847470 - 1454385632,
                                                                     1546073322
                                                                  )
                                                                  ^ 1130776920
                                                            )
                                                            - (531779237);
                                                      } else {
                                                         yield -178855025
                                                               * -189549759
                                                               * (739770933)
                                                            ^ 1863937367;
                                                      }
                                                   }
                                                   case -547002553 -> throw null;
                                                };

                                                label234:
                                                while (true) {
                                                   switch (var30) {
                                                      case -7393533:
                                                         var88 = 0;
                                                         var30 = 69784994;
                                                         var30 = fY.bp(var30, -306802118);
                                                         break label234;
                                                      case -7393532:
                                                         this.y(var1, var13, var25, var14, var26, var6, GuiDraw.fade(this.U.rowHover(), var22));
                                                         var30 = 1044152022;
                                                         var30 = fY.bl(var30, -1804351076);
                                                         break;
                                                      case -7393531:
                                                         this.y(
                                                            var1,
                                                            var13 + (1),
                                                            var25 + 7,
                                                            2,
                                                            var26 - 14,
                                                            1,
                                                            GuiDraw.fade(this.U.accent(), var23)
                                                         );
                                                         var30 = Math.max(
                                                               (
                                                                     (-2070850707) / 14
                                                                        + (-2093330460)
                                                                  )
                                                                  / (12),
                                                               844524805
                                                            )
                                                            + (-851918334);
                                                         break;
                                                      case -7393530:
                                                         this.y(var1, var13, var25, var14, var26, var6, GuiDraw.fade(this.U.sidebarSelected(), var23));
                                                         var30 = 1236352312;
                                                         var30 = fY.bk(var30, 736171144);
                                                         break;
                                                      case -7393529:
                                                         GuiDraw.toggle(
                                                            var1,
                                                            this.aJ() - 16 - 7,
                                                            var18 + (var11 - 9) / 2,
                                                            16,
                                                            9,
                                                            var24,
                                                            this.U,
                                                            this.ap
                                                         );
                                                         if (var19.favorite) {
                                                            var30 = 304735702;
                                                            var30 = fY.bo(var30, 1355047201);
                                                         } else {
                                                            var30 = ((1104220338) + (794388739))
                                                                     / (5)
                                                                  - (-437752045)
                                                               ^ -818510265;
                                                         }
                                                         break;
                                                      case -7393528:
                                                         break label292;
                                                      case -7393527:
                                                         var88 = 9;
                                                         var30 = (
                                                                  (69784994 + (-1195135124))
                                                                        / (15)
                                                                     + 1479074641
                                                               )
                                                               * (574864305)
                                                            ^ -2059200020;
                                                         break label234;
                                                      case -7393526:
                                                         if (var22 > Float.intBitsToFloat(1008981770)) {
                                                            var30 = (690116001)
                                                               + (1783360617)
                                                               + 1814097146;
                                                         } else {
                                                            var30 = 933687593
                                                               + (-941081118);
                                                         }
                                                         break;
                                                      case -7393525:
                                                         if (var23 > Float.intBitsToFloat(1008981770)) {
                                                            var30 = 551620841;
                                                            var30 = fY.bn(var30, -548585524);
                                                         } else {
                                                            var30 = -2070850707;
                                                            var30 = fY.bm(var30, 1144766339);
                                                         }
                                                         break;
                                                      case -7393524:
                                                         if (var23 > Float.intBitsToFloat(1008981770)) {
                                                            var30 = (-2144934961 - -266739085)
                                                                  / (8)
                                                               ^ 956168606
                                                               ^ 896759476;
                                                         } else {
                                                            var30 = 1236352312;
                                                            var30 = fY.bj(var30, 1808785876);
                                                         }
                                                         break;
                                                      case -7393523:
                                                      default:
                                                         this.y(
                                                            var1,
                                                            var13,
                                                            var25,
                                                            var14,
                                                            var26,
                                                            var6,
                                                            GuiDraw.fade(this.U.accent(), Float.intBitsToFloat(1034147594) * var24)
                                                         );
                                                         var30 = -178855025;
                                                         var30 = fY.bi(var30, 1374126483);
                                                   }
                                                }

                                                int var27;
                                                switch (var30) {
                                                   case 1709120926:
                                                      throw null;
                                                   case 1709120927:
                                                   default:
                                                      var27 = var88;
                                                      if (var27 > 0) {
                                                         var30 = -1463416406;
                                                         var30 = fY.br(var30, -1944027651);
                                                      } else {
                                                         var30 = 450649306;
                                                         var30 = fY.bq(var30, 1269037806);
                                                      }
                                                }

                                                while (true) {
                                                   switch (var30) {
                                                      case -1149328934:
                                                         sW.t(1, -1);
                                                         eT.z(-1, -1, 8);
                                                         return;
                                                      case -1149328933:
                                                         this.B(
                                                            var1,
                                                            GuiDraw.ellipsize(var19.title, var16 - var27, (boolean)(1)),
                                                            var15 + var27,
                                                            var18 + 6,
                                                            GuiDraw.mix(
                                                               this.U.textMuted(),
                                                               this.U.text(),
                                                               Float.intBitsToFloat(1060320051)
                                                                  + var24 * Float.intBitsToFloat(1050253722)
                                                            ),
                                                            (boolean)((int)1772331513L ^ true)
                                                         );
                                                         String var28 = var19.getInfoString();
                                                         if (var28 != null) {
                                                            var30 = 1500295585
                                                               + 104655370;
                                                         } else {
                                                            var30 = -1632759535
                                                                  / (2)
                                                                  * 1149312227
                                                               - -1334119982;
                                                         }

                                                         while (true) {
                                                            switch (var30) {
                                                               case 1604950953:
                                                                  var10000 = var19.description;
                                                                  var30 = (1101213483)
                                                                        - (1255493449)
                                                                        - (861510788)
                                                                     ^ 1290569060;
                                                                  break;
                                                               case 1604950954:
                                                                  var10000 = var28;
                                                                  var30 = 1101213483;
                                                                  var30 = fY.bt(var30, -828425548);
                                                                  break;
                                                               case 1604950955:
                                                               default:
                                                                  if (var28.isBlank()) {
                                                                     var30 = -1632759535
                                                                           / 2
                                                                           * (1149312227)
                                                                        - -1334119982;
                                                                  } else {
                                                                     var30 = -961791270;
                                                                     var30 = fY.bs(var30, -1553832806);
                                                                  }
                                                                  continue;
                                                               case 1604950956:
                                                                  VelocityPlusPlusBridge.shouldCancelExplosionKnockback();
                                                                  tS.l();
                                                                  return;
                                                            }

                                                            switch (var30) {
                                                               case -1885813190:
                                                               default:
                                                                  String var29 = var10000;
                                                                  this.A(
                                                                     var1,
                                                                     GuiDraw.ellipsize(var29, var16),
                                                                     var15,
                                                                     var18 + (20),
                                                                     this.U.textMuted()
                                                                  );
                                                                  var30 = (
                                                                           (-900991858)
                                                                                 + -1303160017
                                                                                 + (-1281068384)
                                                                              ^ -538883256
                                                                        )
                                                                        - (-1951526041)
                                                                     ^ -904028953;
                                                                  continue label274;
                                                               case -1885813189:
                                                                  com.nnpg.aliceclient.access.b.G.m(2);
                                                                  mu.f(1L, Long.parseUnsignedLong("81aj5deh85pht", 32) ^ 9175409777851570626L);
                                                                  return;
                                                            }
                                                         }
                                                      case -1149328932:
                                                      default:
                                                         this.U(var1, var15, var18 + 11);
                                                         var30 = ((450649306) - 931700802)
                                                                  * 1594987695
                                                               + (-668120362)
                                                            ^ 352074320
                                                            ^ 973704501;
                                                   }
                                                }
                                             case 1695223101:
                                                qk.m(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("4638uo0en6jcn", 32) ^ 239850490634128791L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("f8e6k5etmn3s5", 32) ^ -3758020604747608187L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("1ahejvk7if45h", 32) ^ -3075443986682900303L)
                                                );
                                                var30 = -1592692144 + 570140490 - (1624822715);
                                          }
                                       }
                                 }
                              }
                        }
                     }
                  }
               }
            case -384571737:
            default:
               this.X(
                  var1,
                  var4 + var7 + 2,
                  var9 + (2),
                  var5 - var4 - 2 * var7 - 5
               );
               return;
            case -384571736:
               return;
         }
      }

      jI.m(
         (boolean)((int)803416401L ^ true),
         (boolean)(0),
         (boolean)((int)1950298892L ^ true),
         (boolean)(1),
         -1,
         -1,
         Long.parseUnsignedLong("clt6rs5j6m7b1", 32) ^ -3822188422598288032L,
         Long.parseUnsignedLong("3kd1j2jmqe5jp", 32) ^ 4194033317968287352L,
         Double.longBitsToDouble(Long.parseUnsignedLong("bdk7g5pbvra9i", 32) ^ -651069014273054414L),
         Double.longBitsToDouble(Long.parseUnsignedLong("fii0t7rr83eca", 32) ^ -5095790822108841590L)
      );
   }

   private void U(DrawContext var1, int var2, int var3) {
      int var8 = (-458459932) - (-389980398) + (-741062878);

      while (true) {
         switch (var8) {
            case -809542412:
            default:
               int var4 = this.x(-1920952);
               int var5 = 2;
               int var6 = -var5;
               var8 = Math.max(-41834078 - -22315057 ^ 1459649842, 841309212)
                  - 236904828;

               while (true) {
                  switch (var8) {
                     case 604404383:
                        return;
                     case 604404384:
                     default:
                        if (var6 <= var5) {
                           var8 = -1736052869;
                           var8 = fY.aA(var8, -309522525);
                        } else {
                           var8 = -704703910;
                           var8 = fY.az(var8, 1761589550);
                        }
                        break;
                     case 604404385:
                        int var7 = Math.abs(var6);
                        var1.fill(
                           var2 + var7, var3 + var6, var2 + (5) - var7, var3 + var6 + 1, var4
                        );
                        var6++;
                        var8 = Math.max(
                              -41834078 - -22315057 ^ 1459649842, 841309212
                           )
                           - (236904828);
                        break;
                     case 604404386:
                        kz.g(
                           Double.longBitsToDouble(Long.parseUnsignedLong("eopogtla5ftqb", 32) ^ -1412141346649016501L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("aecn0bs597btv", 32) ^ -1789371203122384961L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("232s4o7fo0ht6", 32) ^ 7028857611655071654L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dl2ktp03h4911", 32) ^ -1915545209055075295L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("51qe0q1g11ekc", 32) ^ 5830403193805257356L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("e8haco81umiah", 32) ^ -6621332955968353967L)
                        );
                        uz.m(0, 0);
                        var8 = -564316528 - 2050972726
                           ^ -1508147704;
                  }
               }
            case -809542411:
               it.a();
               rp.A(-5);
               var8 = Math.max(
                     (305366295) + (2123678147) + (1828833494), 895842467
                  )
                  - (-278743485)
                  + (-1594530722);
         }
      }
   }

   private void V(DrawContext var1) {
      int var3 = Math.max(653462450 - (-736094466), -16049801) / (6)
         ^ 1424051089;

      while (true) {
         switch (var3) {
            case 1496094946:
            default:
               if (!this.Y.isFocused()) {
                  var3 = (2077816724) / (8) / 7 - -1458991078;
               } else {
                  var3 = Math.max(-271882910, 2074789143) * (-1702441183)
                     - -857943583
                     + (530475472);
               }
               break;
            case 1496094947:
               eH.I(Long.parseUnsignedLong("bi92qm38qliai", 32) ^ 5105856362052925101L);
               kN.r(5);
               var3 = -23497645;
               var3 = fY.cK(var3, 1912774941);
               break;
            case 1496094948:
               if (!this.ah.isEmpty()) {
                  var3 = -271882910;
                  var3 = fY.cL(var3, 409199968);
               } else {
                  var3 = 1631205940 + (2048608728) - (-2111247577);
               }
               break;
            case 1496094949:
               int var2 = GuiDraw.keycapWidth("Ctrl F");
               if (this.Y.width < UiFont.width("Search modules") + var2 + (16)) {
                  var3 = (615533655 / 2 ^ 751760617) + -894536013;
               } else {
                  var3 = 2074827461;
                  var3 = fY.cM(var3, 1151352808);
               }

               switch (var3) {
                  case 155535733:
                  default:
                     return;
                  case 155535734:
                     GrimCombatCoordinator.observedServerSlot();
                  case 155535735:
                     GuiDraw.keycap(
                        var1,
                        "Ctrl F",
                        this.Y.x + this.Y.width - 3 - var2,
                        this.Y.y + (2),
                        this.Y.height - (4),
                        this.U,
                        this.ap
                     );
                     return;
               }
            case 1496094950:
               return;
         }
      }
   }

   private fL W(Module var1, int var2) {
      int var11 = (((-269583143) + (-653857906)) / 6 ^ -1260891687)
            / 3
         - 1270626273;
      String var3;

      var11 = switch (var11) {
         default -> {
            var3 = var1.getInfoString();
            if (var3 == null) {
               var11 = -276055370;
               yield fY.ct(var11, -1801058180);
            } else {
               yield (-1549790759) + (-1239882702) - -709330331;
            }
         }
         case -901270774 -> throw null;
      };

      while (true) {
         switch (var11) {
            case -2080343132:
               pq.B(
                  1,
                  1,
                  (boolean)(0),
                  2,
                  -1,
                  0,
                  0,
                  Float.intBitsToFloat(1056964608)
               );
               vl.j(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(0),
                  2.0F,
                  Float.intBitsToFloat(0)
               );
               var11 = 725582749;
               var11 = fY.cs(var11, -20566041);
               break;
            case -2080343131:
            default:
               var3 = "";
               var11 = -1549790759;
               var11 = fY.cu(var11, -920006721);
               break;
            case -2080343130:
               int[] var4 = new int[3];
               boolean var10001 = var1.favorite;
               if (var3.isEmpty()) {
                  var11 = ((-2005971473) - (-565941807)) / 4 + 835848944;
               } else {
                  var11 = -674207735;
                  var11 = fY.cv(var11, 1693561055);
               }

               int var10002;
               label198:
               while (true) {
                  switch (var11) {
                     case 475841528:
                     default:
                        var10002 = 0;
                        var11 = 2098291129;
                        var11 = fY.cw(var11, 135742752);
                        break label198;
                     case 475841529:
                        var10002 = UiFont.width(var1.title);
                        var11 = (2098291129 ^ -10238196 ^ 618232893) - 130211433;
                        break label198;
                     case 475841530:
                        eJ.k(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(1065353216));
                        var11 = -311674682 - (-258401722) + (-568477837);
                  }
               }

               while (true) {
                  int var10003;
                  switch (var11) {
                     case -1628898273:
                     default:
                        if (!var3.isEmpty()) {
                           var11 = (-1535506092) * (2137480249)
                              - (-1753642092)
                              + 1326466050;
                        } else {
                           var11 = ((1511220450) - -1678334042 - -1556455915)
                                 / (8)
                              + -1685278660;
                        }
                        continue;
                     case -1628898272:
                        var10003 = 0;
                        var11 = 114143878;
                        var11 = fY.cx(var11, -2141135908);
                        break;
                     case -1628898271:
                        bi.I(
                           -1,
                           -1,
                           (boolean)((int)430759110L ^ true),
                           (boolean)((int)-99163074L ^ true),
                           (boolean)(0),
                           (boolean)(0),
                           (boolean)(1),
                           255
                        );
                        tS.l();
                        return null;
                     case -1628898270:
                        var10003 = 1;
                        var11 = (
                              (-76350439 - -1371434605) * (-1731898535)
                                 ^ 1834156743
                           )
                           + -1997888744;
                  }

                  while (true) {
                     int var10004;
                     switch (var11) {
                        case -1838081178:
                           var10004 = 0;
                           var11 = 1071845776 * (-1777144205) * (-1558842295)
                              - (-337908346)
                              + (541121789);
                           break;
                        case -1838081177:
                           rX.c(
                              Double.longBitsToDouble(Long.parseUnsignedLong("ah947aivg69gs", 32) ^ -7542254677887080932L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("1big48nnc1be5", 32) ^ -6180622840207725115L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("e3hidg2st79kn", 32) ^ -2439176932905736553L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("a2ou0ujnkig3q", 32) ^ -7020055235921362822L)
                           );
                           return null;
                        case -1838081176:
                           var10004 = 1;
                           var11 = 1071845776;
                           var11 = fY.cy(var11, 83695963);
                           break;
                        case -1838081175:
                        default:
                           if (var3.isEmpty()) {
                              var11 = Math.max(Math.max(781502310, -528775410), 1005403924)
                                    / (10)
                                 + -1938621570;
                           } else {
                              var11 = (-2046076374 - (29472787))
                                    * 288468925
                                    / (4)
                                 - (1358118295);
                           }
                           continue;
                     }

                     while (true) {
                        switch (var11) {
                           case -1364951898:
                              eT.C(
                                 1,
                                 (boolean)((int)-852315682L ^ true),
                                 (boolean)(1),
                                 true,
                                 (boolean)((int)-1861473072L ^ true),
                                 (boolean)(0)
                              );
                              var11 = 399516244 * 1759370073 - (1354693761);
                              break;
                           case -1364951897:
                           default:
                              boolean var5 = com.nnpg.aliceclient.access.b.J.q(var2, var10001, var10002, (boolean)var10003, var10004, var4);
                              if (var5) {
                                 var11 = -2072306500 * (-1098087541) - -962920532;
                              } else {
                                 var11 = -394874139;
                                 var11 = fY.cz(var11, 98647471);
                              }

                              int var10000;
                              label180:
                              while (true) {
                                 switch (var11) {
                                    case 1723977317:
                                       throw null;
                                    case 1723977318:
                                       var10000 = 0;
                                       var11 = (
                                             (-1420741899) * (-1855806431)
                                                ^ 452692298
                                                ^ 157502555
                                          )
                                          + (-801581031);
                                       break label180;
                                    case 1723977319:
                                       if (var1.favorite) {
                                          var11 = -391194524 - -1346913003
                                             ^ -1675364727
                                             ^ -1038802001;
                                       } else {
                                          var11 = 964186893 * (1891312431) ^ 1009829893;
                                       }
                                       break;
                                    case 1723977320:
                                    default:
                                       var10000 = var4[0];
                                       var11 = -1420741899;
                                       var11 = fY.cA(var11, -1730066919);
                                       break label180;
                                    case 1723977321:
                                       var10000 = 9;
                                       var11 = (
                                             (-1420741899) * (-1855806431)
                                                ^ 452692298
                                                ^ 157502555
                                          )
                                          + (-801581031);
                                       break label180;
                                 }
                              }

                              label175: {
                                 int var6;
                                 int var7;
                                 String var8;
                                 switch (var11) {
                                    case 1136072860:
                                       break label175;
                                    case 1136072861:
                                    default:
                                       var6 = var10000;
                                       if (var5) {
                                          var11 = (-1629297131 - 1166257322) / (15)
                                             - (-2105276515);
                                       } else {
                                          var11 = 1272990153;
                                          var11 = fY.cB(var11, 1862447007);
                                       }

                                       switch (var11) {
                                          case -2089729927:
                                             var10000 = Math.max(0, var2 - var6);
                                             var11 = Math.max(
                                                   (389051861 + (-1895827627)) * -1257569953
                                                      + 1064489077,
                                                   1177464334
                                                )
                                                - (-645400167);
                                             break;
                                          case -2089729926:
                                             throw null;
                                          case -2089729925:
                                          default:
                                             var10000 = var4[1];
                                             var11 = Math.max(
                                                   ((389051861) + (-1895827627)) * -1257569953
                                                      + (1064489077),
                                                   1177464334
                                                )
                                                - (-645400167);
                                       }

                                       switch (var11) {
                                          case -1524726926:
                                          default:
                                             var7 = var10000;
                                             var8 = "";
                                             if (!var3.isEmpty()) {
                                                var11 = (
                                                         Math.max(-1660069053, 1504068573)
                                                            ^ 1337631883
                                                      )
                                                      / 16
                                                      / (6)
                                                   - (-96557552);
                                             } else {
                                                var11 = (
                                                      Math.max(
                                                            ((1716523801) - (759468439))
                                                               * -403502573,
                                                            -1362494407
                                                         )
                                                         ^ 1499556861
                                                   )
                                                   - (-1405974101);
                                             }
                                             break;
                                          case -1524726925:
                                             throw null;
                                       }
                                 }

                                 label174:
                                 while (true) {
                                    switch (var11) {
                                       case 100422060:
                                          var10000 = var4[2];
                                          var11 = Math.max(1259757199, -17761073) ^ -685110138;
                                          break;
                                       case 100422061:
                                          qY.f();
                                          fH.o(
                                             1000,
                                             -1,
                                             10,
                                             1,
                                             0,
                                             100,
                                             Double.longBitsToDouble(Long.parseUnsignedLong("djm9ntk64akr7", 32) ^ 7361476557166433127L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("bpvc05v6si16s", 32) ^ -9003399137239431972L)
                                          );
                                       case 100422059:
                                          var10000 = var7 - UiFont.width(var8) - 6;
                                          var11 = -215365507;
                                          var11 = fY.cG(var11, 138017003);
                                          break;
                                       case 100422062:
                                       default:
                                          if (var5) {
                                             var11 = Math.max(523260249, 423808145)
                                                ^ 1714881144
                                                ^ 2096824973;
                                          } else {
                                             var11 = (
                                                   Math.max(954013432, -1802706958)
                                                      ^ -1669384669
                                                      ^ -906098469
                                                )
                                                - 1734334033;
                                          }
                                          continue;
                                       case 100422063:
                                          var10000 = Math.min(
                                             var7 * (40) / 100,
                                             var7 - UiFont.width(var1.title) - 6
                                          );
                                          var11 = 1259757199;
                                          var11 = fY.cC(var11, 1678639423);
                                          break;
                                       case 100422064:
                                          if (var8.isEmpty()) {
                                             var11 = -762454814
                                                   * 1537840777
                                                   * -1650752907
                                                   / (2)
                                                + 1147705444;
                                          } else {
                                             var11 = 362538502;
                                             var11 = fY.cE(var11, -1834544622);
                                          }
                                          continue;
                                       case 100422065:
                                          var10000 = var7;
                                          var11 = -215365507;
                                          var11 = fY.cF(var11, 1195275296);
                                    }

                                    switch (var11) {
                                       case -1673768441:
                                          int var12 = var10000;
                                          String var10 = GuiDraw.ellipsize(var1.title, var12);
                                          fL var48 = new fL;
                                          if (!var10.equals(var1.title)) {
                                             var11 = Math.max((1468364128) * (1832889719), 2000264793)
                                                   / (16)
                                                ^ 114465584;
                                          } else {
                                             var11 = -1732072815;
                                             var11 = fY.cH(var11, 1961280725);
                                          }

                                          switch (var11) {
                                             case 27329236:
                                                dA.u(100, 2);
                                                PathManagers.getPathManager();
                                             case 27329238:
                                                var10004 = 0;
                                                var11 = (1739812238) * -356026675
                                                   + 899425044
                                                   + -1352051946;
                                                break;
                                             case 27329237:
                                             default:
                                                var10004 = 1;
                                                var11 = 1739812238 * -356026675
                                                   + 899425044
                                                   + (-1352051946);
                                          }

                                          int var10005;
                                          label152:
                                          while (true) {
                                             switch (var11) {
                                                case -1718246177:
                                                   gp.c(2, -1);
                                                   uY.e(2, 100);
                                                case -1718246173:
                                                   var10005 = 0;
                                                   var11 = -311218200;
                                                   var11 = fY.cJ(var11, -1405051405);
                                                   break label152;
                                                case -1718246176:
                                                default:
                                                   if (!var3.isEmpty()) {
                                                      var11 = (1585457505 ^ 361066218 ^ 1216174741)
                                                            * 1268351983
                                                            * (1363997847)
                                                         ^ -759554865;
                                                   } else {
                                                      var11 = (-787177514) + (-929779274) - 1289385;
                                                   }
                                                   break;
                                                case -1718246175:
                                                   if (!var8.equals(var3)) {
                                                      var11 = (
                                                            Math.max(
                                                                  -1703102959
                                                                     - 238505026,
                                                                  -1681525713
                                                               )
                                                               ^ -147588882
                                                         )
                                                         + 748656673;
                                                   } else {
                                                      var11 = -787177514 + (-929779274) - (1289385);
                                                   }
                                                   break;
                                                case -1718246174:
                                                   var10005 = 1;
                                                   var11 = -311218200;
                                                   var11 = fY.cI(var11, 1167832256);
                                                   break label152;
                                             }
                                          }

                                          switch (var11) {
                                             case 217749827:
                                             default:
                                                var48./* $VF: Unable to resugar constructor */<init>(var10, var8, (boolean)var10004, (boolean)var10005, var6);
                                                return var48;
                                             case 217749828:
                                                com.nnpg.aliceclient.access.b.aA.f(
                                                   100,
                                                   2,
                                                   0,
                                                   1000,
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("d259dl6k02dpd", 32) ^ -3380745738580314323L),
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("ds3agd54hjqgs", 32) ^ -2166987432567117284L)
                                                );
                                                return null;
                                          }
                                       case -1673768440:
                                          break label174;
                                       case -1673768439:
                                       default:
                                          int var9 = var10000;
                                          if (var9 >= (14)) {
                                             var11 = (377667227 - 81328300) / (13)
                                                + (-530534402);
                                             switch (var11) {
                                                case -507739099:
                                                   aG.h(2);
                                                   ua.h(10, -1);
                                                case -507739100:
                                                default:
                                                   var8 = GuiDraw.ellipsize(var3, var9);
                                                   var11 = 1716523801;
                                                   var11 = fY.cD(var11, -807584302);
                                             }
                                          } else {
                                             var11 = (
                                                   Math.max(
                                                         ((1716523801) - (759468439)) * (-403502573),
                                                         -1362494407
                                                      )
                                                      ^ 1499556861
                                                )
                                                - -1405974101;
                                          }
                                    }
                                 }
                              }

                              vK.c(Double.longBitsToDouble(Long.parseUnsignedLong("4pjif5tscmkae", 32) ^ -923713808255725234L));
                              return null;
                        }
                     }
                  }
               }
         }
      }
   }

   private void X(DrawContext var1, int var2, int var3, int var4) {
      int var6 = 77284456;
      var6 = fY.ay(var6, -1358400930);

      String var5;
      label34:
      while (true) {
         switch (var6) {
            case 1222705976:
               if (this.ai == R) {
                  var6 = 78500330 - -1144205651;
               } else {
                  var6 = 626223257;
                  var6 = fY.aw(var6, -1722302449);
               }
               break;
            case 1222705977:
               var5 = "No modules.";
               var6 = 394875308;
               var6 = fY.ax(var6, -1659049117);
               break label34;
            case 1222705978:
               var5 = "No modules match.";
               var6 = 394875308;
               var6 = fY.au(var6, 228197918);
               break label34;
            case 1222705979:
               var5 = "Type to search every module.";
               var6 = 394875308;
               var6 = fY.av(var6, 1723293822);
               break label34;
            case 1222705980:
               if (this.ai == S) {
                  var6 = (Math.max(-1621424647, 713280371) ^ 1975260257)
                     - 375315415;
               } else {
                  var6 = Math.max(885001071, -950346771) * (-217864955)
                     - 92979443;
               }
               break;
            case 1222705981:
               var5 = "No favourites yet. Middle click a module to add one.";
               var6 = (394875308) * (-1494485733) / 2
                  + (273543082)
                  + (1798417761)
                  + -1309902279;
               break label34;
            case 1222705982:
               iO.r(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1082130432)
               );
               var6 = Math.max(465471585, 236428482) ^ 1386522951;
               break;
            case 1222705983:
            default:
               if (!this.ah.isBlank()) {
                  var6 = Math.max(2118306964, -469007326) + -1384354571
                     ^ 1667119795;
               } else {
                  var6 = 1621902476;
                  var6 = fY.at(var6, 527644058);
               }
         }
      }

      switch (var6) {
         case 1630581717:
            throw null;
         case 1630581718:
         default:
            this.ak(var1, UiFont.wrap(var5, Math.max(20, var4)), var2, var3, this.U.textMuted());
      }
   }

   private String Y(DrawContext var1, int var2, int var3) {
      int var16 = -982800095;
      var16 = fY.el(var16, 1790269738);

      while (true) {
         switch (var16) {
            case 730033012:
            default:
               int var4 = this.aP();
               int var5 = this.U.padding();
               int var6 = var4 + var5;
               int var7 = this.av() - var5 - var6;
               if (var7 <= 0) {
                  var16 = (
                           Math.max(38339088, -1805749369)
                              ^ -1855809392
                              ^ 1066872340
                        )
                        * 71275519
                     + (-1924319816);
               } else {
                  var16 = (
                        Math.max((2143151008) * (-853903173), 113743742)
                              - 1889946710
                           ^ -1268950963
                     )
                     - 1763312191;
               }

               int var8;
               switch (var16) {
                  case -1184755420:
                  default:
                     return null;
                  case -1184755419:
                     return eH.s(Long.parseUnsignedLong("fur249otrqv46", 32) ^ 41583193752765305L);
                  case -1184755418:
                     var8 = this.ax() + var5 + 4;
                     if (this.aj != null) {
                        var16 = 1011929265 ^ -1539721992 ^ 90130396;
                     } else {
                        var16 = -1217816050;
                        var16 = fY.dX(var16, -824895336);
                     }
               }

               while (true) {
                  switch (var16) {
                     case -1657396331:
                     default:
                        Module var20 = this.aj;
                        int[] var11 = this.ae();
                        if (var11 == null) {
                           var16 = Math.max(Math.max(1767011085, 184404598), 1372425882)
                              + 870265118;
                        } else {
                           var16 = 1376195835;
                           var16 = fY.dY(var16, -235376550);
                        }

                        int var10001;
                        switch (var16) {
                           case -1657691095:
                              gC.c(2, -1, -1);
                              return kM.p(
                                 Long.parseUnsignedLong("3ohliafo5ih1r", 32) ^ 4343354964229833851L, Long.parseUnsignedLong("do3q5rah93b4o", 32) ^ -2589774455382102887L
                              );
                           case -1657691094:
                              var10001 = var11[2] + (8);
                              var16 = (
                                    Math.max(
                                          (-1098021415) * (-1874709813) * -439790311,
                                          -1855977891
                                       )
                                       ^ -1398159776
                                 )
                                 + (-318193029);
                              break;
                           case -1657691093:
                           default:
                              var10001 = 0;
                              var16 = (
                                    Math.max(-1098021415 * -1874709813 * -439790311, -1855977891)
                                       ^ -1398159776
                                 )
                                 + -318193029;
                        }

                        switch (var16) {
                           case 41963062:
                           default:
                              int var12 = var7 - var10001;
                              this.aa(var1, var20.title, var6, Z(var8), var12);
                              if (var11 != null) {
                                 var16 = 1796319437;
                                 var16 = fY.ea(var16, 316880715);
                              } else {
                                 var16 = 194733030;
                                 var16 = fY.dZ(var16, 1992625197);
                              }
                              break;
                           case 41963063:
                              throw null;
                        }

                        while (true) {
                           switch (var16) {
                              case -537521623:
                                 var8 += 24;
                                 if (!var20.description.isEmpty()) {
                                    var16 = 1584959706;
                                    var16 = fY.ec(var16, 1165708304);
                                 } else {
                                    var16 = 1586251576;
                                    var16 = fY.eb(var16, 264251154);
                                 }
                                 break;
                              case -537521622:
                                 SettingsPanel var9 = this.j(var20);
                                 var16 = 1716883101;
                                 var16 = fY.ee(var16, -515754918);

                                 while (true) {
                                    switch (var16) {
                                       case 599256091:
                                          return null;
                                       case 599256092:
                                          var9.render(var1, var2, var3);
                                          return var9.list().tooltip(var2, var3);
                                       case 599256093:
                                          return "1";
                                       case 599256094:
                                    }

                                    this.z(var1, var6, var8, var7);
                                    var8 += 4;
                                    var9.layout(
                                       var6, var8, var7, Math.max(0, this.aw() - (24) - var5 - var8)
                                    );
                                    if (this.ap < Float.intBitsToFloat(1057803469)) {
                                       var16 = (161785539 - (-1240806143) ^ 1778158574)
                                             * -1046471173
                                          ^ 1620140351;
                                    } else {
                                       var16 = 1027941061 - (-1576835475) - (2005520444);
                                    }
                                 }
                              case -537521621:
                              default:
                                 this.af(var1, var2, var3, var20, var11);
                                 var16 = 194733030 / 11
                                    - 115963066
                                    - 439261559;
                                 break;
                              case -537521620:
                                 int var13 = UiFont.lineHeight() + 1;
                                 int var14 = com.nnpg.aliceclient.access.b.J.s(this.aw(), var5, var8, var13);
                                 List var15 = this.aj(var20.description, var7, var14);
                                 var8 = this.ak(var1, var15, var6, var8, this.U.textMuted()) + 2;
                                 var16 = 1586251576;
                                 var16 = fY.ed(var16, 405253330);
                                 break;
                              case -537521619:
                                 he.b();
                                 NoSlowBridge.items();
                                 var16 = Math.max(
                                       Math.max((-776848026) / (12), 1524212157),
                                       -736813067
                                    )
                                    - 1342433791;
                           }
                        }
                     case -1657396330:
                        this.aa(var1, "GUI settings", var6, Z(var8), var7);
                        var8 += 24;
                        String var10 = this.ad(var1, var6, var8, var2, var3);
                        var8 += 24;
                        this.z(var1, var6, var8, var7);
                        var8 += 4;
                        this.X.layout(var6, var8, var7, Math.max(0, this.aw() - (24) - var5 - var8));
                        if (this.ap < Float.intBitsToFloat(1057803469)) {
                           var16 = 1786905338;
                           var16 = fY.eh(var16, 701754959);
                        } else {
                           var16 = -396871524;
                           var16 = fY.eg(var16, -919700939);
                        }

                        while (true) {
                           String var10000;
                           switch (var16) {
                              case -1065888620:
                                 throw null;
                              case -1065888619:
                                 var10000 = var10;
                                 var16 = 557694936;
                                 var16 = fY.ej(var16, -2064497048);
                                 break;
                              case -1065888618:
                                 var10000 = this.X.list().tooltip(var2, var3);
                                 var16 = 557694936;
                                 var16 = fY.ek(var16, 1057267588);
                                 break;
                              case -1065888617:
                                 this.X.render(var1, var2, var3);
                                 if (var10 != null) {
                                    var16 = 766998823;
                                    var16 = fY.ei(var16, -753148335);
                                 } else {
                                    var16 = (-1379858011) - 795667561
                                       ^ -908242383
                                       ^ 2013174683;
                                 }
                                 continue;
                              case -1065888616:
                              default:
                                 return null;
                           }

                           while (true) {
                              switch (var16) {
                                 case 1533913322:
                                 default:
                                    return var10000;
                                 case 1533913323:
                                    BetterChatBridge.chatLimit(1000);
                                    var16 = -906198683;
                                    var16 = fY.dW(var16, -1849383238);
                              }
                           }
                        }
                     case -1657396329:
                        if (this.ai == S) {
                           var16 = -1043329138 / 16
                              - 1621258277
                              + (-1157470568)
                              + (1554282485)
                              + -367741899;
                        } else {
                           var16 = -129486289;
                           var16 = fY.ef(var16, -181964144);
                        }
                        break;
                     case -1657396328:
                        throw null;
                     case -1657396327:
                        this.ag(var1, var6, var8, var7);
                        return null;
                  }
               }
            case 730033013:
               vS.A(Double.longBitsToDouble(Long.parseUnsignedLong("79pb6767tfpd8", 32) ^ 3811565057051452840L), 6);
               br.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5q1fg0lpp7f2t", 32) ^ 6703027526615415901L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1vroi1gjpi3se", 32) ^ 2314588576904974222L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7lon15umi647a", 32) ^ 4972784533454917866L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("al6ctbvt87icq", 32) ^ -1542028361847289446L),
                  10,
                  1,
                  2,
                  0
               );
               var16 = -1037051253;
               var16 = fY.dV(var16, -1938625983);
         }
      }
   }

   private static int Z(int var0) {
      return var0 + ((22) - Math.round(Float.intBitsToFloat(1091672473))) / (2);
   }

   private void aa(DrawContext var1, String var2, int var3, int var4, int var5) {
      int var9 = Math.max((1836664398) + (1481189374), -729629361) - (2050840196);

      while (true) {
         switch (var9) {
            case 1514497739:
            default:
               int var6 = this.x(this.U.text());
               if (var2 != null) {
                  var9 = (-1368154055) - -1734028219 ^ 1572130571;
               } else {
                  var9 = Math.max((-989168185) - (588878272), 376985753)
                        / 5
                     + (495470530)
                     - -645088545;
               }

               while (true) {
                  switch (var9) {
                     case 1215956223:
                     default:
                        if (!var2.isEmpty()) {
                           var9 = Math.max(
                                 (1409371263) - -1707615591 + 1253162325,
                                 -1101709612
                              )
                              - (-1209296247)
                              - (68521906);
                        } else {
                           var9 = -989168185;
                           var9 = fY.bC(var9, -774094551);
                        }
                        break;
                     case 1215956224:
                        if (var6 >>> (24) >= 8) {
                           var9 = -916290168;
                           var9 = fY.bD(var9, 1713745042);
                        } else {
                           var9 = Math.max((-989168185) - 588878272, 376985753)
                                 / 5
                              + 495470530
                              - (-645088545);
                        }
                        break;
                     case 1215956225:
                        return;
                     case 1215956226:
                        if (var5 <= 0) {
                           var9 = -989168185;
                           var9 = fY.bF(var9, 657041412);
                        } else {
                           var9 = 1451148260;
                           var9 = fY.bE(var9, -371802816);
                        }
                        break;
                     case 1215956227:
                        GuiDraw.withAlpha(2, 0);
                        var9 = -987280915;
                        var9 = fY.bB(var9, 485960714);
                        break;
                     case 1215956228:
                        String var7 = GuiDraw.ellipsize(
                           var2, Math.round(var5 / Float.intBitsToFloat(1067869798)), (boolean)(1)
                        );
                        Matrix3x2fStack var8 = var1.getMatrices();
                        var8.pushMatrix();
                        var8.translate(var3, var4);
                        var8.scale(Float.intBitsToFloat(1067869798), Float.intBitsToFloat(1067869798));
                        UiFont.drawMagnified(
                           var1,
                           var7,
                           0,
                           0,
                           var6,
                           (boolean)(1),
                           Float.intBitsToFloat(1067869798)
                        );
                        var8.popMatrix();
                        return;
                  }
               }
            case 1514497740:
               ci.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("f9jumer7egg8c", 32) ^ -5433920094610112244L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5314a124lonra", 32) ^ -1264233826115362966L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8ehlbhc9ftr6h", 32) ^ -4098368522076361519L),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8k7jfc9en6m8f", 32) ^ -5332702440494769905L)
               );
               ki.e(Double.longBitsToDouble(Long.parseUnsignedLong("6fdfb7oe0r8gl", 32) ^ -2862623336132926955L));
               var9 = -264744493;
               var9 = fY.bA(var9, -2033218109);
         }
      }
   }

   private static int[] ab(int var0, int var1, int var2) {
      int var4 = 2096480003 / (12) - -1299321471 - 911984428;
      switch (var4) {
         case 562043709:
         default:
            int[] var3 = new int[4];
            if (com.nnpg.aliceclient.access.b.J.k(var0, var1, var2, var3)) {
               var4 = Math.max(
                     Math.max(-26903378 + (2023928870), -2101804232) ^ 1955421580,
                     -1348215688
                  )
                  + 1740470120;
            } else {
               var4 = (
                     Math.max(691398485 ^ 302584056, -366833888) / 7
                        ^ 88322856
                  )
                  + 1577911571;
            }

            switch (var4) {
               case 1799546047:
                  throw null;
               case 1799546048:
               default:
                  return var3;
               case 1799546049:
                  int[] var10000 = new int[4];
                  var10000[0] = var1 + (52) + var0 * (21);
                  var10000[1] = var2 + 5 - (1);
                  var10000[2] = 14;
                  var10000[3] = 14;
                  return var10000;
            }
         case 562043710:
            nA.b();
            return new int[0];
      }
   }

   private int ac() {
      return this.ax() + this.U.padding() + 4 + (22) + 2;
   }

   private String ad(DrawContext var1, int var2, int var3, int var4, int var5) {
      int var13 = -1263817056 / (16) ^ 463982266;
      switch (var13) {
         case -521309103:
            dt.s(Float.intBitsToFloat(1056964608), Float.intBitsToFloat(-1082130432));
            uJ.s(
               0,
               -1,
               0,
               1,
               -1,
               2,
               (boolean)(0)
            );
         case -521309104:
         default:
            this.A(var1, "Accent", var2, C(var3 - 1, 24), this.U.textMuted());
            String var6 = null;
            int var7 = this.U.accent() | -16777216;
            int var8 = 0;
            var13 = -1648669955;
            var13 = fY.gi(var13, -423252784);

            label77:
            while (true) {
               Entry var9;
               int[] var10;
               boolean var11;
               int var12;
               label72:
               switch (var13) {
                  case -1416208584:
                     return var6;
                  case -1416208583:
                     var9 = GuiSettings.ACCENTS.get(var8);
                     var10 = ab(var8, var2, var3);
                     var11 = M(var4, var5, var10);
                     if (var7 == (Integer)var9.getValue()) {
                        var13 = (1988119279 * (-1502408853) ^ -949008803)
                           - (-2016224626);
                     } else {
                        var13 = 628082124;
                        var13 = fY.gj(var13, -1629791026);
                     }

                     int var10000;
                     switch (var13) {
                        case -532923863:
                           var10000 = 0;
                           var13 = 1445617584;
                           var13 = fY.gk(var13, 514457222);
                           break;
                        case -532923862:
                        default:
                           var10000 = 1;
                           var13 = Math.max(1445617584, 717632371) + -90165582;
                           break;
                        case -532923861:
                           ed.e(
                              Double.longBitsToDouble(Long.parseUnsignedLong("b8n194ra2n78o", 32) ^ -8382279559698211560L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("d9g00e1im87k0", 32) ^ 7723673843677798016L),
                              (boolean)((int)-1474357796L ^ true),
                              (boolean)(0)
                           );
                           vS.x((boolean)((int)12341871L ^ true), (boolean)(0));
                           return dn.d();
                     }

                     switch (var13) {
                        case 1355452002:
                        default:
                           var12 = var10000;
                           if (var11) {
                              var13 = (198616110 * 188434339 ^ -1759455482) * (-1852903587)
                                 - (1863070033);
                           } else {
                              var13 = -99277779;
                              var13 = fY.gl(var13, 248022678);
                           }
                           break label72;
                        case 1355452003:
                           throw null;
                     }
                  case -1416208582:
                  default:
                     if (var8 < GuiSettings.ACCENTS.size()) {
                        var13 = 1233464669
                           + -449561789
                           + (2094855833);
                     } else {
                        var13 = (-1010233774) / 4 + -1163650141;
                     }
                     continue;
                  case -1416208581:
                     cb.f(
                        2.0,
                        Double.longBitsToDouble(Long.parseUnsignedLong("1c5vatuuu55mp", 32) ^ 6211566626477872857L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ar5ul09sack07", 32) ^ -1326357358646505465L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("77flep7091dh6", 32) ^ -3724847660246452698L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2rl84od5i335r", 32) ^ 7922118456347036859L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3vvj2le8l55ia", 32) ^ 4611231557491005002L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("34d91c8rqpdn5", 32) ^ 3617834581386639077L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("flebku471bmn5", 32) ^ -4991830133291230491L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("egh0rrjdqvpgq", 32) ^ -2903665224354634214L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("4b4p8s6a9lb8b", 32) ^ 406213340719394059L)
                     );
                     com.nnpg.aliceclient.access.b.aw.i(1, 0);
                     var13 = -813942181;
                     var13 = fY.gh(var13, 1341443059);
                     continue;
               }

               while (true) {
                  switch (var13) {
                     case 1482197574:
                        if (var11) {
                           var13 = (-32790925) * -1239545847 ^ -682690495;
                        } else {
                           var13 = (-831331619) / (15) - -1537619683;
                        }
                        break;
                     case 1482197575:
                        ey.p(2);
                        com.nnpg.aliceclient.access.b.an.l();
                        return "null";
                     case 1482197576:
                        this.y(
                           var1,
                           var10[0],
                           var10[1],
                           var10[2],
                           var10[3],
                           var10[2] / 2,
                           (Integer)var9.getValue()
                        );
                        var8++;
                        var13 = -1648669955;
                        var13 = fY.go(var13, 506809270);
                        continue label77;
                     case 1482197577:
                        if (var12 == 0) {
                           var13 = Math.max(1741391619, 1504190662) * -710948463
                              + (1731376787);
                        } else {
                           var13 = (-32790925) * -1239545847 ^ -682690495;
                        }
                        break;
                     case 1482197578:
                        int var10001 = var10[0] - (2);
                        int var10002 = var10[1] - (2);
                        int var10003 = var10[2] + 4;
                        int var10004 = var10[3] + 4;
                        int var10005 = (var10[2] + (4)) / (2);
                        if (var12 != 0) {
                           var13 = (Math.max(-1937387710, 1011112042) ^ -390554103) * -262030909
                              ^ -460652673
                              ^ -2139659858;
                        } else {
                           var13 = -1452845280 - (567353447);
                        }

                        int var10007;
                        switch (var13) {
                           case -2020198728:
                           default:
                              var10007 = this.U.text();
                              var13 = Math.max(-1859976954, 137219166) + 807361370;
                              break;
                           case -2020198727:
                              var10007 = this.U.textMuted();
                              var13 = Math.max(-1859976954, 137219166) + (807361370);
                              break;
                           case -2020198726:
                              XrayBridge.blockAlpha();
                              return "value";
                        }

                        switch (var13) {
                           case 944580536:
                           default:
                              GuiDraw.roundedBorder(var1, var10001, var10002, var10003, var10004, var10005, this.x(var10007));
                              var13 = -831331619;
                              var13 = fY.gn(var13, 274720891);
                              continue;
                           case 944580537:
                              kF.b(1);
                              GrimCombatCoordinator.selectEmergencyMainhandBridge(
                                 1, Long.parseUnsignedLong("9mhja0pvu5dt1", 32) ^ -7257997173313063003L
                              );
                              return "0";
                        }
                     case 1482197579:
                     default:
                        var6 = (String)var9.getKey();
                        var13 = -99277779;
                        var13 = fY.gm(var13, -1998722088);
                  }
               }
            }
      }
   }

   private int[] ae() {
      int var4 = -572551796;
      var4 = fY.an(var4, -1540221852);

      while (true) {
         switch (var4) {
            case 323021896:
               return null;
            case 323021897:
               int var1 = this.U.padding();
               int[] var2 = new int[4];
               if (com.nnpg.aliceclient.access.b.J.m(this.av(), var1, this.aP(), this.ax(), var2)) {
                  var4 = ((-1221409003) * (238548969) - (1662687191) ^ -237876256)
                        / (5)
                     - -90315370;
               } else {
                  var4 = 1266275127;
                  var4 = fY.am(var4, -2113855678);
               }

               while (true) {
                  switch (var4) {
                     case -170064552:
                     default:
                        return var2;
                     case -170064551:
                        int var3 = this.av() - var1 - (18);
                        if (var3 < this.aP() + var1 + (20)) {
                           var4 = (-929302240) / (11) + (363116793);
                        } else {
                           var4 = (
                                    ((-2133092297) + -113040529) / (9)
                                       - (-1331144554)
                                 )
                                 * 1410384995
                              ^ -228254489;
                        }

                        switch (var4) {
                           case 278634771:
                              int[] var10000 = new int[4];
                              var10000[0] = var3;
                              var10000[1] = this.ax() + var1 + (4) + (6);
                              var10000[2] = 18;
                              var10000[3] = 10;
                              return var10000;
                           case 278634773:
                              lN.c(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("a95ih9jvn3n1m", 32) ^ -1967983646015890378L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4vi682tdf5l12", 32) ^ -1136938903275383774L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5e3upp7spipv8", 32) ^ 6273472267449624552L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9vgejvk0lvjd", 32) ^ -4262078017397129619L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4advqm7oa97ue", 32) ^ 4987730754489589710L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9qn3hmecjqp2o", 32) ^ 2498496909467804760L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4s2f4do963h00", 32) ^ 8212846556892742656L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("42m969vu0iik4", 32) ^ -96503792039015804L)
                              );
                              cF.r(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("49ebinkfjqabn", 32) ^ 8883757896563501431L),
                                 0,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3dn1c1jg107qg", 32) ^ -8557916758100402352L),
                                 (boolean)(0),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f8c0qon2060tf", 32) ^ 5458392185072452527L)
                              );
                           case 278634772:
                           default:
                              return null;
                        }
                     case -170064550:
                        Dir.is(-1, -1);
                        kq.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("4p5ck02im15sh", 32) ^ 5518479648907892625L),
                           16,
                           Double.longBitsToDouble(Long.parseUnsignedLong("84saikatu3dst", 32) ^ 4781506288274225053L)
                        );
                        var4 = -673372168;
                        var4 = fY.aj(var4, -990833458);
                  }
               }
            case 323021898:
               jE.e(
                  1,
                  0,
                  1000,
                  1,
                  -1
               );
            case 323021895:
            default:
               if (this.aj == null) {
                  var4 = -551045747;
                  var4 = fY.al(var4, -1126690933);
               } else {
                  var4 = 1008129891;
                  var4 = fY.ak(var4, 606746738);
               }
         }
      }
   }

   private void af(DrawContext var1, int var2, int var3, Module var4, int[] var5) {
      int var8 = ((41623012) * -107799917 - 789615180) * (2119856779)
         + 1313465198;

      while (true) {
         nZ var10000;
         switch (var8) {
            case 1136209742:
            default:
               if (this.ak != var4) {
                  var8 = 251026325 * (-930484287) * -1417513729
                     - (300983199)
                     - (1253336748)
                     - (1431861521);
               } else {
                  var8 = Math.max((18345906) * (654573929), 1159977277)
                        / (6)
                     ^ -221040530
                     ^ -1607753878;
               }
               continue;
            case 1136209744:
               aC.a();
               GrimCombatCoordinator.pp$2ef9c39d$miningCooperationActive();
            case 1136209743:
               this.ak = var4;
               var10000 = this.ae;
               if (var4.isActive()) {
                  var8 = (-1631011722) - (-1214966611) - 1345448639;
               } else {
                  var8 = -800437855 + (-1521252567) + 1891381646 - (1331184975);
               }
               break;
            case 1136209745:
               var10000 = this.ae;
               if (var4.isActive()) {
                  var8 = 201362681;
                  var8 = fY.di(var8, 1087546847);
               } else {
                  var8 = 702480003;
                  var8 = fY.dh(var8, -1470033541);
               }
         }

         float var10001;
         switch (var8) {
            case -1761493752:
               GrimCombatCoordinator.combatOwnsCurrentEpoch();
               return;
            case -1761493751:
               var10001 = Float.intBitsToFloat(0);
               var8 = 627106090;
               var8 = fY.df(var8, -1118626292);
               break;
            case -1761493750:
            default:
               var10001 = Float.intBitsToFloat(1065353216);
               var8 = (
                     627106090 * (-49987487) - (-1814610623) - 172030511
                        ^ -789542056
                  )
                  + -1857567529;
               break;
            case -1761493749:
               var10001 = Float.intBitsToFloat(1065353216);
               var8 = 555762664 - 1831003967 ^ -1083340205;
               break;
            case -1761493748:
               var10001 = Float.intBitsToFloat(0);
               var8 = -1759189640;
               var8 = fY.dj(var8, -1047005195);
         }

         switch (var8) {
            case 210818808:
               iQ.g(
                  (boolean)(0),
                  0,
                  1,
                  (boolean)((int)1596519633L ^ true),
                  (boolean)((int)375585594L ^ true),
                  14,
                  (boolean)(0)
               );
               iC.m(-1, 1);
               return;
            case 210818809:
            default:
               var10000.b(var10001);
               var8 = 18345906;
               var8 = fY.dg(var8, -1354977025);
               break;
            case 210818810:
               float var6 = var10000.a(var10001);
               var10000 = this.ad;
               if (M(var2, var3, var5)) {
                  var8 = 1772862390;
                  var8 = fY.dk(var8, -2126631560);
               } else {
                  var8 = Math.max(-761070686, 1656854460) / (3)
                     - (-286265404);
               }

               label70:
               while (true) {
                  switch (var8) {
                     case 838550224:
                        var10001 = Float.intBitsToFloat(0);
                        var8 = -1607975697 / 2
                           + (-1953750430)
                           + (1317307973)
                           + (218238976)
                           - (224668632);
                        break label70;
                     case 838550225:
                     default:
                        var10001 = Float.intBitsToFloat(1065353216);
                        var8 = -1607975697;
                        var8 = fY.dl(var8, 382726856);
                        break label70;
                     case 838550226:
                        bt.c(10, 0, Float.intBitsToFloat(1073741824));
                        var8 = -731668221;
                        var8 = fY.de(var8, -321201184);
                  }
               }

               while (true) {
                  switch (var8) {
                     case -1446859962:
                        pc.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3khp39952g3bk", 32) ^ 8818931297300254068L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7kvi2ndsdgd2d", 32) ^ 4202494775243846733L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2o3eftgbdkeu4", 32) ^ 7786107943696088004L)
                        );
                        jT.p(0, 10);
                        var8 = -952288659 + (-36301780) - (489362087);
                        break;
                     case -1446859961:
                     default:
                        float var7 = var10000.a(var10001);
                        if (var7 > Float.intBitsToFloat(1008981770)) {
                           var8 = 472600379;
                           var8 = fY.dm(var8, 1877010672);
                        } else {
                           var8 = 267410468 + (15147688);
                        }

                        while (true) {
                           switch (var8) {
                              case 282558155:
                              default:
                                 GuiDraw.roundedBorder(
                                    var1,
                                    var5[0] - (1),
                                    var5[1] - 1,
                                    var5[2] + (2),
                                    var5[3] + (2),
                                    (var5[3] + (2)) / 2,
                                    this.x(GuiDraw.fade(this.U.text(), Float.intBitsToFloat(1050253722) * var7))
                                 );
                                 var8 = 267410468 + 15147688;
                                 break;
                              case 282558156:
                                 GuiDraw.toggle(
                                    var1,
                                    var5[0],
                                    var5[1],
                                    var5[2],
                                    var5[3],
                                    var6,
                                    this.U,
                                    this.ap
                                 );
                                 return;
                              case 282558157:
                                 throw null;
                           }
                        }
                  }
               }
         }
      }
   }

   private void ag(DrawContext var1, int var2, int var3, int var4) {
      int var10 = -937019713 - (-1790449871);
      switch (var10) {
         case 853430157:
            return;
         case 853430158:
         default:
            GuiDraw.brandMark(var1, var2 + 4, var3 + 8, this.x(this.U.accent()));
            this.B(var1, "Make it yours.", var2, var3 + (30), this.U.text(), (boolean)(1));
            var3 = this.ak(var1, UiFont.wrap("Choose a module to explore its settings. Every detail, in one place.", var4), var2, var3 + 46, this.U.textMuted())
               + 14;
            this.z(var1, var2, var3, var4);
            var3 += 12;
            int var5 = Math.min(88, var4 * (3) / 5);
            String[][] var6 = N;
            int var7 = var6.length;
            int var8 = 0;
            var10 = -2014869459;
            var10 = fY.cp(var10, 427393207);

            while (true) {
               switch (var10) {
                  case -1451336232:
                     if (var3 + (24) < this.aw() - (24)) {
                        var10 = 1187096264;
                        var10 = fY.cq(var10, 1554732070);
                     } else {
                        var10 = (1559192316 - (-222036223)) / (2)
                           - (1266736171)
                           + -1971372458
                           - -896158130;
                     }
                     continue;
                  case -1451336231:
                  default:
                     if (var8 < var7) {
                        var10 = 1628468574 - -733729171 + (481433324);
                     } else {
                        var10 = (
                              (1966368381) / (6) * (617612125)
                                    + -2116952881
                                 ^ -210324840
                           )
                           + (1088839982);
                     }
                     continue;
                  case -1451336230:
                     return;
                  case -1451336229:
                     return;
                  case -1451336228:
                     this.ak(var1, UiFont.wrap("Right click a setting's name to reset it.", var4), var2, var3 + (6), this.U.textMuted());
                     var10 = 1559192316;
                     var10 = fY.cr(var10, -439759632);
                     continue;
                  case -1451336227:
               }

               String[] var9 = var6[var8];
               this.A(var1, GuiDraw.ellipsize(var9[0], var5 - 4), var2, var3, this.U.text());
               this.A(var1, GuiDraw.ellipsize(var9[1], var4 - var5), var2 + var5, var3, this.U.textMuted());
               var3 += 19;
               var8++;
               var10 = ((-2014869459) - (2011634540))
                     / 2
                     / (7)
                  ^ -1470445612;
            }
      }
   }

   private String ah(double var1, double var3) {
      int var8 = 1436448368;
      var8 = fY.db(var8, 1992359349);

      while (true) {
         switch (var8) {
            case 296723933:
            default:
               Module var5 = this.ar(var1, var3);
               if (var5 == null) {
                  var8 = -671754876;
                  var8 = fY.cT(var8, -1820953941);
               } else {
                  var8 = 356280058;
                  var8 = fY.cS(var8, -196073494);
               }

               fL var6;
               ArrayList var7;
               switch (var8) {
                  case 488816290:
                  default:
                     return null;
                  case 488816291:
                     fl.h(
                        Float.intBitsToFloat(-1082130432),
                        Float.intBitsToFloat(0),
                        Float.intBitsToFloat(-1082130432),
                        Float.intBitsToFloat(1065353216)
                     );
                     hu.e();
                  case 488816289:
                     var6 = this.W(var5, this.aL() - this.aK());
                     var7 = new ArrayList();
                     if (var6.c()) {
                        var8 = -13639686;
                        var8 = fY.cV(var8, -263142629);
                     } else {
                        var8 = 893093305;
                        var8 = fY.cU(var8, 2000439326);
                     }
               }

               while (true) {
                  String var10000;
                  switch (var8) {
                     case -2077747904:
                        if (!var5.description.isEmpty()) {
                           var8 = 278079534;
                           var8 = fY.cW(var8, 604031222);
                        } else {
                           var8 = 683220353 + 1533999046;
                        }
                        continue;
                     case -2077747903:
                        var7.add(var5.description);
                        var8 = 683220353 + (1533999046);
                        continue;
                     case -2077747902:
                        var10000 = String.join("\n", var7);
                        var8 = 535711870
                              / 7
                              / 7
                              / 11
                              * (1840176521)
                           - -1714283434;
                        break;
                     case -2077747901:
                        kM.p(Long.parseUnsignedLong("3322r54vrn8ok", 32) ^ 3569202937412166416L, Long.parseUnsignedLong("f25idejl7502s", 32) ^ -1074586296536367011L);
                        iQ.f(
                           (boolean)((int)1876771211L ^ true),
                           8,
                           (boolean)(0),
                           1,
                           0
                        );
                        return eN.a();
                     case -2077747900:
                        if (var7.isEmpty()) {
                           var8 = 1841437832;
                           var8 = fY.cZ(var8, 592693803);
                        } else {
                           var8 = -1042211631;
                           var8 = fY.cY(var8, 1510919232);
                        }
                        continue;
                     case -2077747899:
                     default:
                        var7.add(var5.title);
                        var8 = Math.max(893093305, 1629146938) + (588072454);
                        continue;
                     case -2077747898:
                        var10000 = null;
                        var8 = 535711870;
                        var8 = fY.da(var8, -571348067);
                        break;
                     case -2077747897:
                        if (var6.d()) {
                           var8 = 134399942;
                           var8 = fY.cX(var8, 1398939890);
                        } else {
                           var8 = Math.max(
                                    Math.max(1144971853, -162127422) / (5),
                                    1452625654
                                 )
                                 * (1860120135)
                              - -809827082;
                        }
                        continue;
                     case -2077747896:
                        var7.add(var5.getInfoString());
                        var8 = Math.max(
                                 Math.max(1144971853, -162127422) / 5,
                                 1452625654
                              )
                              * (1860120135)
                           - -809827082;
                        continue;
                  }

                  switch (var8) {
                     case -375130644:
                        return "0";
                     case -375130643:
                     default:
                        return var10000;
                  }
               }
            case 296723934:
               GuiSettings.Theme.values();
               var8 = ((-264401694) + (973560789)) / 9 * (-237528175)
                  + (489747283);
         }
      }
   }

   private String ai(double var1, double var3) {
      int var6 = 241046602;
      var6 = fY.Z(var6, 1876370977);
      mV var5;
      switch (var6) {
         case 167630505:
            throw null;
         case 167630506:
         default:
            var5 = this.aq(var1, var3);
            if (var5 == null) {
               var6 = -1643563228;
               var6 = fY.W(var6, 347842435);
            } else {
               var6 = -2078219392;
               var6 = fY.V(var6, -959791815);
            }
      }

      while (true) {
         String var10000;
         switch (var6) {
            case 1293120062:
            default:
               return null;
            case 1293120063:
               var10000 = null;
               var6 = ((1722237165) - 1755705669) / 14
                  - (1860843707)
                  + -2007633621;
               break;
            case 1293120064:
               if (UiFont.width(var5.b()) > this.R(var5)) {
                  var6 = 1269252393;
                  var6 = fY.Y(var6, -1796679267);
               } else {
                  var6 = 595444075;
                  var6 = fY.X(var6, 838974343);
               }
               continue;
            case 1293120065:
               dn.d();
            case 1293120061:
               var10000 = var5.b();
               var6 = (1722237165 - 1755705669) / 14
                  - (1860843707)
                  + -2007633621;
         }

         switch (var6) {
            case 424099361:
            default:
               return var10000;
            case 424099362:
               throw null;
         }
      }
   }

   private List<String> aj(String var1, int var2, int var3) {
      int var7 = 425638510 * (-1205376433) ^ -204964916;
      switch (var7) {
         case 2011654205:
            throw null;
         case 2011654206:
         default:
            ArrayList var4 = new ArrayList();
            if (var3 <= 0) {
               var7 = 866794566 / (2) + -1925200066 - -1020484856;
            } else {
               var7 = -939220183 ^ 234712412 ^ 638684205;
            }

            while (true) {
               switch (var7) {
                  case -471317931:
                     return var4;
                  case -471317930:
                     throw null;
                  case -471317929:
                     ArrayList var5 = new ArrayList(var4.subList(0, var3));
                     int var6 = var3 - 1;
                     var5.set(var6, GuiDraw.ellipsize(((String)var5.get(var6)).stripTrailing() + "\u2026", var2));
                     return var5;
                  case -471317928:
                     var4.addAll(UiFont.wrap(var1, var2));
                     if (var4.size() <= var3) {
                        var7 = 1216105626;
                        var7 = fY.dd(var7, 221824480);
                     } else {
                        var7 = -1132913793;
                        var7 = fY.dc(var7, -1747523516);
                     }
                     break;
                  case -471317927:
                  default:
                     return var4;
               }
            }
      }
   }

   private int ak(DrawContext var1, List<String> var2, int var3, int var4, int var5) {
      int var9 = 1027444557;
      var9 = fY.eA(var9, -1653443798);

      while (true) {
         switch (var9) {
            case -1314552462:
            default:
               int var6 = var4;
               Iterator var7 = var2.iterator();
               var9 = 1244474268;
               var9 = fY.ew(var9, 647906373);

               while (true) {
                  switch (var9) {
                     case -632018429:
                        return var6;
                     case -632018428:
                     default:
                        if (var7.hasNext()) {
                           var9 = 948991597;
                           var9 = fY.ey(var9, 484103850);
                        } else {
                           var9 = 936256344;
                           var9 = fY.ex(var9, -934796648);
                        }
                        break;
                     case -632018427:
                        return 1;
                     case -632018426:
                        String var8 = (String)var7.next();
                        this.A(var1, var8, var3, var6, var5);
                        var6 += UiFont.lineHeight() + 1;
                        var9 = 1244474268;
                        var9 = fY.ez(var9, -1292350450);
                  }
               }
            case -1314552461:
               kN.g(0, 5, 127, 3);
               var9 = -426366158;
               var9 = fY.ev(var9, -336555299);
         }
      }
   }

   private WList al() {
      int var1 = -1648461247;
      var1 = fY.hZ(var1, 606141109);

      while (true) {
         WList var10000;
         switch (var1) {
            case 1080965066:
               var10000 = this.X.list();
               var1 = Math.max(
                     (-116661377 / 13 ^ 809603698) * (359024965),
                     4884975
                  )
                  ^ -1832787899;
               break;
            case 1080965067:
               return this.j(this.aj).list();
            case 1080965068:
               var10000 = null;
               var1 = Math.max(
                     (-116661377 / 13 ^ 809603698) * 359024965, 4884975
                  )
                  ^ -1832787899;
               break;
            case 1080965069:
            default:
               if (this.aj != null) {
                  var1 = -1500042694;
                  var1 = fY.hX(var1, 815036660);
               } else {
                  var1 = -1237659623;
                  var1 = fY.hW(var1, -1607297264);
               }
               continue;
            case 1080965070:
               if (this.ai == S) {
                  var1 = 739600169;
                  var1 = fY.hY(var1, 1343506142);
               } else {
                  var1 = (
                           Math.max(1698755424, 125497532)
                              - -402862972
                              - (-529773385)
                        )
                        / 9
                     + 1265806791;
               }
               continue;
            case 1080965071:
               uY.g(100, 0);
               return null;
         }

         while (true) {
            switch (var1) {
               case -1836357206:
               default:
                  return var10000;
               case -1836357205:
                  ma.h(
                     (boolean)(0),
                     (boolean)((int)-835551546L ^ true),
                     (boolean)(1),
                     (boolean)((int)1532524394L ^ true),
                     (boolean)((int)-522049761L ^ true),
                     (boolean)(0)
                  );
                  iB.g(
                     Double.longBitsToDouble(Long.parseUnsignedLong("3qc86qjc1n74k", 32) ^ 202950969436904596L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ena68sh06dpr5", 32) ^ -1465700796050512027L),
                     -2,
                     Double.longBitsToDouble(Long.parseUnsignedLong("3e0k14isssbfj", 32) ^ 3963872616775560691L)
                  );
                  var1 = ((-1263252865) * -1117816159 + 756687724)
                        * -607706769
                        * (-1802653805)
                     ^ -1867276079;
            }
         }
      }
   }

   private void am() {
      int var3 = 314731515;
      var3 = fY.f(var3, -872056391);

      while (true) {
         switch (var3) {
            case -1897068551:
            default:
               this.Y.unfocus();
               Iterator var1 = this.W.values().iterator();
               var3 = -1775065396;
               var3 = fY.b(var3, 440292697);

               while (true) {
                  switch (var3) {
                     case -1537146364:
                        SettingsPanel var2 = (SettingsPanel)var1.next();
                        var2.list().unfocus();
                        var3 = -1775065396;
                        var3 = fY.e(var3, 170303901);
                        break;
                     case -1537146363:
                        this.X.list().unfocus();
                        return;
                     case -1537146362:
                     default:
                        if (var1.hasNext()) {
                           var3 = 220112603;
                           var3 = fY.d(var3, 1478588979);
                        } else {
                           var3 = 714608006;
                           var3 = fY.c(var3, -136027640);
                        }
                        break;
                     case -1537146361:
                        throw null;
                  }
               }
            case -1897068550:
               com.nnpg.aliceclient.access.b.af.i();
               var3 = -275951521;
               var3 = fY.a(var3, 1764263208);
         }
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      int var12 = -1997708620;
      var12 = fY.eJ(var12, 627887295);

      while (true) {
         switch (var12) {
            case -576801938:
            default:
               double var3 = click.x();
               double var5 = click.y();
               int var7 = click.button();
               if (var7 == 0) {
                  var12 = 1125459964;
                  var12 = fY.eL(var12, 1357938209);
               } else {
                  var12 = Math.max(-891860124, 1716338714) + (-1112278588);
               }

               label244:
               while (true) {
                  switch (var12) {
                     case 604060122:
                        dz.u(
                           Double.longBitsToDouble(Long.parseUnsignedLong("8q5ujb4u42ndu", 32) ^ -3660349691905614402L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3vvs42qhmnh6b", 32) ^ 8870957043926219L),
                           10.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("evpmg9so3sjjd", 32) ^ 3442668003701706349L)
                        );
                        vi.d(2);
                        var12 = (-887152456 - (1129825787)) * (204221677)
                           - (-2054585341);
                        break;
                     case 604060123:
                        this.Y.mouseClicked(var3, var5, var7);
                        WList var14 = this.al();
                        if (var14 != null) {
                           var12 = Math.max((-120082188) + 296125929, 548981396)
                                    / 8
                                 + 874515121
                              ^ -1423653406;
                        } else {
                           var12 = Math.max(-1966569053, -194730412) - 1632683122;
                        }

                        while (true) {
                           switch (var12) {
                              case -1827413536:
                                 int[] var15 = this.ae();
                                 if (var15 != null) {
                                    var12 = -723793284;
                                    var12 = fY.fb(var12, -388127147);
                                 } else {
                                    var12 = -1086950122;
                                    var12 = fY.fa(var12, -1198584695);
                                 }

                                 label222:
                                 while (true) {
                                    Module var10;
                                    switch (var12) {
                                       case -1111120900:
                                          this.aj.toggle();
                                          return (boolean)(1);
                                       case -1111120899:
                                          if (var3 < this.aN()) {
                                             var12 = 1294765406 + -701296372 + (-1704589929);
                                          } else {
                                             var12 = 1345227018 + 1858151896
                                                ^ 53087516;
                                          }
                                          continue;
                                       case -1111120898:
                                          if (this.aT(var3, var5)) {
                                             var12 = (
                                                   Math.max(
                                                         Math.max(-1523860408, 1424165477) + -517768941,
                                                         1895545735
                                                      )
                                                      ^ 339109482
                                                )
                                                - -1492633110;
                                          } else {
                                             var12 = 1910717346;
                                             var12 = fY.fg(var12, 969382655);
                                          }
                                          continue;
                                       case -1111120897:
                                       default:
                                          if (var7 == 0) {
                                             var12 = -601904964;
                                             var12 = fY.fd(var12, -2138695226);
                                          } else {
                                             var12 = -1086950122;
                                             var12 = fY.fc(var12, 1043220368);
                                          }
                                          continue;
                                       case -1111120896:
                                          dj.e();
                                          com.nnpg.aliceclient.access.b.x.m(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("7cnep14qh3jso", 32) ^ -3914233867546800232L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("alct21gjorv9g", 32) ^ 1532246471323024688L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("363pob9vg8r1d", 32) ^ 936529208845560877L)
                                          );
                                          var12 = (774356768) - (1831157407) + -1918594822
                                             ^ -1441664313;
                                          continue;
                                       case -1111120895:
                                          mV var16 = this.aq(var3, var5);
                                          if (var16 != null) {
                                             var12 = 1838503828 * (-1635587107) ^ -150165352;
                                          } else {
                                             var12 = -518008548 - 1806299841;
                                          }

                                          while (true) {
                                             switch (var12) {
                                                case 1970658906:
                                                   bR.m(
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("41t3n1n574rv5", 32) ^ 58677696270594021L),
                                                      Double.longBitsToDouble(Long.parseUnsignedLong("2es568i876otm", 32) ^ 1765593867340702646L)
                                                   );
                                                   jn.v(
                                                      Long.parseUnsignedLong("e40kas70ovrfg", 32) ^ -2161012168964706832L,
                                                      -1L,
                                                      Long.parseUnsignedLong("5fufoaphspj18", 32) ^ 6339371000425925672L,
                                                      Long.parseUnsignedLong("dphp825a5ld8o", 32) ^ 2538015810105199333L
                                                   );
                                                case 1970658909:
                                                   this.t(var16);
                                                   var12 = 1388626918;
                                                   var12 = fY.ff(var12, -1991346625);
                                                   break;
                                                case 1970658907:
                                                   return (boolean)((int)-856080600L ^ true);
                                                case 1970658908:
                                                default:
                                                   if (var7 == 0) {
                                                      var12 = ((75331903) * (1386382999) - 1627944401)
                                                               / 3
                                                            - -1394388880
                                                         ^ 871990110;
                                                   } else {
                                                      var12 = -518008548
                                                         - (1806299841);
                                                   }
                                             }
                                          }
                                       case -1111120894:
                                          return (boolean)(1);
                                       case -1111120893:
                                          var10 = this.ar(var3, var5);
                                          if (var10 == null) {
                                             var12 = -821401029;
                                             var12 = fY.fi(var12, -1817763017);
                                          } else {
                                             var12 = -1685792994;
                                             var12 = fY.fh(var12, 1265145810);
                                          }
                                          break;
                                       case -1111120892:
                                          if (M(var3, var5, var15)) {
                                             var12 = (1951324026 ^ -33168254 ^ -773557381)
                                                + 1645634425;
                                          } else {
                                             var12 = -1086950122;
                                             var12 = fY.fe(var12, -233393433);
                                          }
                                          continue;
                                    }

                                    while (true) {
                                       int var10000;
                                       switch (var12) {
                                          case 486402315:
                                             var10000 = 1;
                                             var12 = 780111256;
                                             var12 = fY.fk(var12, -1050864630);
                                             break;
                                          case 486402316:
                                          default:
                                             return (boolean)(1);
                                          case 486402317:
                                             if ((click.modifiers() & (1)) != 0) {
                                                var12 = Math.max(-1408000300, -364620205)
                                                   - -1513114264
                                                   - 662091744;
                                             } else {
                                                var12 = -966006429;
                                                var12 = fY.fj(var12, 130563609);
                                             }
                                             continue;
                                          case 486402318:
                                             mK.j(
                                                1,
                                                1,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("fqmkjhm0g693g", 32) ^ -4795045467278597008L),
                                                10
                                             );
                                             pq.x(Double.longBitsToDouble(Long.parseUnsignedLong("56n0t9h9v4ioc", 32) ^ 1403466447542438668L));
                                             return (boolean)bR.h(
                                                11.0,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("4p04um6hric34", 32) ^ -8310092726612184988L),
                                                Double.longBitsToDouble(Long.parseUnsignedLong("82upm5slh0432", 32) ^ 4511259027955519586L),
                                                8
                                             );
                                          case 486402319:
                                             var10000 = 0;
                                             var12 = 780111256 * -876024811 - -1438364013;
                                       }

                                       switch (var12) {
                                          case -478515484:
                                             gn.x(
                                                14,
                                                0,
                                                (boolean)(0),
                                                (boolean)((int)-460372065L ^ true),
                                                false,
                                                (boolean)((int)759929784L ^ true),
                                                (boolean)((int)1525277683L ^ true),
                                                (boolean)((int)-908905227L ^ true),
                                                (boolean)(1),
                                                (boolean)((int)-899050932L ^ true),
                                                (boolean)(0),
                                                (boolean)(0),
                                                (boolean)((int)-805183165L ^ true)
                                             );
                                          case -478515483:
                                       }

                                       int var11 = var10000;
                                       switch (var7) {
                                          case 0:
                                             var12 = 577181830;
                                             var12 = fY.fl(var12, -875367134);
                                             break;
                                          case 1:
                                             var12 = Math.max(
                                                   -1950097178 + -591482275,
                                                   -1426666126
                                                )
                                                - -1967363501
                                                - (1034697997);
                                             break;
                                          case 2:
                                             var12 = 2022478838;
                                             var12 = fY.fm(var12, -1788012997);
                                             break;
                                          default:
                                             var12 = 1910717346;
                                             var12 = fY.fn(var12, 607354601);
                                             continue label222;
                                       }

                                       while (true) {
                                          switch (var12) {
                                             case -1608913954:
                                                this.i(var10);
                                                var12 = (1910717346)
                                                   + (1320698445)
                                                   + (1973619106)
                                                   + (1660487963)
                                                   + 613290838;
                                                continue label222;
                                             case -1608913953:
                                                this.ao(var10);
                                                var12 = (1910717346) + 1320698445 + (1973619106) + 1660487963 + 613290838;
                                                continue label222;
                                             case -1608913952:
                                                if (!var10.favorite) {
                                                   var12 = Math.max(1238650439, -668897498) / (3)
                                                      ^ -610972034;
                                                } else {
                                                   var12 = (
                                                            (-1092965960)
                                                               + 680278017
                                                               + (211574120)
                                                         )
                                                         * (1499258369)
                                                      ^ 1623811059
                                                      ^ 1314777784;
                                                }

                                                int var10001;
                                                switch (var12) {
                                                   case -1022798744:
                                                      hU.e(Double.longBitsToDouble(Long.parseUnsignedLong("8c7cjpnlmgirj", 32) ^ -4160037643156436109L));
                                                      kx.g(
                                                         2,
                                                         -7240,
                                                         -3,
                                                         7
                                                      );
                                                   case -1022798742:
                                                      var10001 = 0;
                                                      var12 = -55139418;
                                                      var12 = fY.fq(var12, -963987417);
                                                      break;
                                                   case -1022798743:
                                                   default:
                                                      var10001 = 1;
                                                      var12 = -55139418;
                                                      var12 = fY.fp(var12, -389815735);
                                                }

                                                switch (var12) {
                                                   case 1652481748:
                                                      GrimCombatCoordinator.pp$2ef9c39d$managedSlotSendInProgress();
                                                   case 1652481747:
                                                   default:
                                                      var10.favorite = (boolean)var10001;
                                                      var12 = 1910717346;
                                                      var12 = fY.fr(var12, 225955611);
                                                      continue label222;
                                                }
                                             case -1608913951:
                                                oX.q(
                                                   -1,
                                                   -4,
                                                   -1,
                                                   0,
                                                   2,
                                                   3963
                                                );
                                                my.s(2, Long.parseUnsignedLong("60ucurs6ndn83", 32) ^ 6951762180663860483L);
                                                var12 = -438626643;
                                                var12 = fY.eK(var12, 1906833628);
                                                break;
                                             case -1608913950:
                                             default:
                                                var10.toggle();
                                                var12 = (1910717346)
                                                   + (1320698445)
                                                   + (1973619106)
                                                   + (1660487963)
                                                   + (613290838);
                                                continue label222;
                                             case -1608913949:
                                                if (var11 != 0) {
                                                   var12 = Math.max(-617696332, -1007022746) * -1205148737
                                                      + (-1964479302)
                                                      + 196604072
                                                      + (1019273009);
                                                } else {
                                                   var12 = -865961287;
                                                   var12 = fY.fo(var12, -264036015);
                                                }
                                          }
                                       }
                                    }
                                 }
                              case -1827413534:
                                 if (!this.aR(var3, var5)) {
                                    var12 = (2122894832 - (-2071842638))
                                          / (5)
                                          / (16)
                                          * -204205187
                                       ^ -2015600644;
                                 } else {
                                    var12 = Math.max(
                                          Math.max(1122022596, -849554349) - (1086232485),
                                          267097265
                                       )
                                       - 2094510801;
                                 }
                                 break;
                              case -1827413533:
                                 GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
                              case -1827413535:
                              default:
                                 var14.mouseClicked(var3, var5, var7);
                                 var12 = Math.max(-1966569053, -194730412) - 1632683122;
                                 break;
                              case -1827413532:
                                 return (boolean)(0);
                           }
                        }
                     case 604060124:
                        if (this.client != null) {
                           var12 = Math.max(1397066764 - (-1216884065), 2088041793)
                              - 1817082423
                              - -333100758;
                        } else {
                           var12 = -2117825308;
                           var12 = fY.eZ(var12, 588067204);
                        }
                        break;
                     case 604060125:
                        if (this.aj == null) {
                           var12 = -168564931;
                           var12 = fY.eT(var12, -1991260839);
                        } else {
                           var12 = -1351614338;
                           var12 = fY.eS(var12, 902394439);
                        }
                        break;
                     case 604060126:
                        if (var7 == 0) {
                           var12 = Math.max((948737315) + 778219403, -878893078)
                              ^ 897966323
                              ^ -1261850252
                              ^ -1012781880;
                        } else {
                           var12 = ((-1351614338) * (-1872529799) + (-1310236892))
                                 * 1778011721
                                 / 4
                              + (456685234);
                        }
                        break;
                     case 604060127:
                        if (M(var3, var5, this.G())) {
                           var12 = 1975953787;
                           var12 = fY.eY(var12, 155566082);
                        } else {
                           var12 = 1733642308;
                           var12 = fY.eX(var12, -1736735428);
                        }
                        break;
                     case 604060128:
                        this.client.setScreen(new HudEditorScreen(this));
                        var12 = (-2117825308 - -1943805744) * -1354483413
                           - 1161669626
                           + 1272221190
                           + -1278411650;
                        break;
                     case 604060129:
                        if (this.ai == S) {
                           var12 = Math.max(23345123, -736212339) ^ 627379774;
                        } else {
                           var12 = (-1351614338 * -1872529799 + -1310236892)
                                 * 1778011721
                                 / 4
                              + (456685234);
                        }
                        break;
                     case 604060130:
                        if (var7 == 0) {
                           var12 = (-48881669) * (207062141) - 1449137666
                              ^ 1815530066;
                        } else {
                           var12 = Math.max(Math.max(1733642308, 45021012), 235995485)
                                 + -1789050329
                              ^ -659311696;
                        }
                        break;
                     case 604060131:
                        int[] var13 = this.I();
                        int var9 = 0;
                        var12 = 1784050414;
                        var12 = fY.eO(var12, -2094646576);

                        while (true) {
                           switch (var12) {
                              case 2024609440:
                              default:
                                 if (var9 >= M.length) {
                                    var12 = -891860124;
                                    var12 = fY.eP(var12, 2091454802);
                                    continue label244;
                                 }

                                 var12 = 2068587961 ^ 759707364 ^ 782829055;
                                 break;
                              case 2024609441:
                                 if (M(var3, var5, this.K(var13, var9))) {
                                    var12 = ((1061658169) * (1223140065) + 997512040)
                                          / (14)
                                          * 914457983
                                       - (821644408);
                                 } else {
                                    var12 = ((-921511094) + -1601362903 ^ -135970043)
                                          / (5)
                                       ^ -1798052646;
                                 }
                                 break;
                              case 2024609442:
                                 if (var9 != this.J()) {
                                    var12 = -1149919358;
                                    var12 = fY.eR(var12, 341428035);
                                 } else {
                                    var12 = -921511094;
                                    var12 = fY.eQ(var12, 133622119);
                                 }
                                 break;
                              case 2024609443:
                                 this.an(GuiSettings.Theme.values()[var9]);
                                 return (boolean)(1);
                              case 2024609444:
                                 var9++;
                                 var12 = (Math.max(1784050414, -1150800086) ^ -1298251498)
                                          * 862745011
                                       + -1565664139
                                    ^ -1835549571;
                                 break;
                              case 2024609445:
                                 py.p(2, -5);
                                 return (boolean)(1);
                           }
                        }
                     case 604060132:
                        int var8 = 0;
                        var12 = Math.max(1226829484 + (-440675486), -1161702133)
                           ^ 67360843;

                        while (true) {
                           switch (var12) {
                              case 718805570:
                                 var8++;
                                 var12 = 1226829484;
                                 var12 = fY.eW(var12, 761356923);
                                 break;
                              case 718805571:
                                 this.V.applyAccent(GuiSettings.ACCENTS.get(var8).getValue());
                                 return (boolean)((int)-674579435L ^ true);
                              case 718805572:
                                 if (M(var3, var5, ab(var8, this.aP() + this.U.padding(), this.ac()))) {
                                    var12 = 375079227;
                                    var12 = fY.eV(var12, 647668831);
                                 } else {
                                    var12 = -1387755694 * (-714914781) ^ -1454747020;
                                 }
                                 break;
                              case 718805573:
                              default:
                                 if (var8 >= GuiSettings.ACCENTS.size()) {
                                    var12 = -1351614338;
                                    var12 = fY.eU(var12, -459786757);
                                    continue label244;
                                 }

                                 var12 = Math.max(-1007930533, 965853016) / 4
                                    - -477342318;
                                 break;
                              case 718805574:
                                 pq.p(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("19njlf5432buk", 32) ^ 6115454507778387924L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("aekjlakfqshb2", 32) ^ -1768096795232156318L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1sggoc8n5ca85", 32) ^ 6792017997991389445L)
                                 );
                                 var12 = 73916898;
                                 var12 = fY.eI(var12, -1328964545);
                           }
                        }
                     case 604060133:
                     default:
                        if (this.as > 0) {
                           var12 = -548127272;
                           var12 = fY.eN(var12, 184978561);
                        } else {
                           var12 = -891860124;
                           var12 = fY.eM(var12, -1720433697);
                        }
                        break;
                     case 604060134:
                        return (boolean)((int)663055002L ^ true);
                  }
               }
            case -576801937:
               kk.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("2hsn19pcm8tn3", 32) ^ -7565236697405557021L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dqe2jo3scnf9d", 32) ^ -2100837137895408339L),
                  100,
                  0,
                  0,
                  10
               );
               var12 = -198184858;
               var12 = fY.eH(var12, 848567415);
         }
      }
   }

   private void an(GuiSettings.Theme var1) {
      this.V.theme.set(var1);
      ClickGuiKey.open();
   }

   public void ao(Module var1) {
      int var2 = (-873399295) * (728731609) - (129656693);

      while (true) {
         switch (var2) {
            case -474037149:
               return;
            case -474037148:
            default:
               this.am();
               if (this.client != null) {
                  var2 = (Math.max(1113478510, 1100327423) - -1667745888) / 5
                     ^ 239773755;
               } else {
                  var2 = -2016450276;
                  var2 = fY.gp(var2, 1215468134);
               }
               break;
            case -474037147:
               oh.g(
                  Double.longBitsToDouble(Long.parseUnsignedLong("fklvj57554h22", 32) ^ -407589880440142782L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b5fes5ssb75qi", 32) ^ -8264707645782124718L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c0abm1j01f0kl", 32) ^ 9212524309897511573L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("12b78d2j329nr", 32) ^ 5839172453048329979L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a3d78i4nfuju1", 32) ^ -7042248207044227135L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("edrheebspbjss", 32) ^ -2801750846829375588L)
               );
               cU.b((boolean)((int)1056105759L ^ true), (boolean)(0));
               return;
            case -474037146:
               this.client.setScreen(new ModuleScreen(var1, this, this.U));
               var2 = -2016450276;
               var2 = fY.gq(var2, 955302395);
         }
      }
   }

   public boolean mouseReleased(Click click) {
      int var3 = 1104607701;
      var3 = fY.bz(var3, 672282649);
      WList var2;

      var3 = switch (var3) {
         default -> {
            var2 = this.al();
            if (var2 != null) {
               yield Math.max(1315115996 - (1808260417), 2026798922) / 6
                  - (1122647390);
            } else {
               yield (
                     ((1281400996) - -937443932) * (-1589210235)
                        ^ 2037952937
                        ^ -1125558370
                  )
                  - -26813433;
            }
         }
         case 549715374 -> throw null;
      };

      while (true) {
         switch (var3) {
            case -784847570:
            default:
               var2.mouseReleased(click.x(), click.y(), click.button());
               var3 = (
                     ((1281400996) - -937443932) * -1589210235
                        ^ 2037952937
                        ^ -1125558370
                  )
                  - -26813433;
               break;
            case -784847569:
               throw null;
            case -784847568:
               return (boolean)((int)-1954253541L ^ true);
         }
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      int var7 = Math.max(-1475382358 ^ 818897110, 1496870153) - (1900408955)
         ^ -410043387;
      WList var6;
      switch (var7) {
         case 8208523:
         default:
            var6 = this.al();
            if (var6 != null) {
               var7 = Math.max(-1956379139 - -818184256 + -762016426, -1310945202)
                  ^ 1914305584;
            } else {
               var7 = (
                     (-1698722259) / 15 / (15) - -2104191220
                        ^ 1973878216
                  )
                  - (1167678475);
            }
            break;
         case 8208524:
            return (boolean)com.nnpg.aliceclient.access.b.C.h();
      }

      while (true) {
         switch (var7) {
            case -1010471811:
               return (boolean)(1);
            case -1010471810:
            default:
               var6.mouseDragged(click.x(), click.y(), click.button());
               var7 = -1698722259;
               var7 = fY.ig(var7, -443061861);
               break;
            case -1010471809:
               return pk.a();
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      int var10 = -637113196;
      var10 = fY.fF(var10, -1073148134);

      while (true) {
         switch (var10) {
            case 1043157289:
               if (verticalAmount < Double.longBitsToDouble(Long.parseUnsignedLong("6he52k703gsmj", 32) ^ 7545959991257625299L)) {
                  var10 = -256047664;
                  var10 = fY.fz(var10, -755681071);
               } else {
                  var10 = (-1944946781) * (-9164701) - (1652845275);
               }
               break;
            case 1043157290:
               this.al -= 34;
               var10 = 1731984607;
               var10 = fY.fw(var10, 109631284);
               break;
            case 1043157291:
            default:
               if (this.aT(mouseX, mouseY)) {
                  var10 = -730709298;
                  var10 = fY.ft(var10, 1359978965);
               } else {
                  var10 = 2041312905;
                  var10 = fY.fs(var10, -1599371004);
               }
               break;
            case 1043157292:
               throw null;
            case 1043157293:
               if (this.aS(mouseX, mouseY)) {
                  var10 = ((-1532653713) + (1715449590) + (-1337496342) ^ -1763817994)
                     - -272261753;
               } else {
                  var10 = 214698412
                        / 8
                        / 9
                        / 9
                        / 13
                     ^ 1043149498;
               }
               break;
            case 1043157294:
               this.am = com.nnpg.aliceclient.access.b.J.n(this.am, this.r().size(), 25, this.az() - this.ay());
               return (boolean)(1);
            case 1043157295:
               this.al += 34;
               var10 = Math.max(
                     (1731984607) * 270258809 - (-1283619826), -759825878
                  )
                  ^ -688013719;
               break;
            case 1043157296:
               this.al = this.as(this.n());
               return (boolean)(1);
            case 1043157297:
               if (verticalAmount < Double.longBitsToDouble(Long.parseUnsignedLong("7nvdgvn9595mh", 32) ^ 8934491839974905553L)) {
                  var10 = (-723376251) + -184495238 + (135078053) ^ -270710133;
               } else {
                  var10 = 1731984607;
                  var10 = fY.fx(var10, 1754945817);
               }
               break;
            case 1043157298:
               if (verticalAmount > Double.longBitsToDouble(Long.parseUnsignedLong("dt51og88v4ik7", 32) ^ -2408237769438377337L)) {
                  var10 = Math.max(11807679, 1904502664) ^ 1336489662;
               } else {
                  var10 = Math.max(705199297 ^ 1148852969, 1762003683)
                     + -809833727;
               }
               break;
            case 1043157299:
               this.am += 25;
               var10 = -1944946781;
               var10 = fY.fA(var10, -1180896875);
               break;
            case 1043157300:
               WList var9 = this.al();
               if (var9 != null) {
                  var10 = (-1280965099) / (8) + (856838378);
               } else {
                  var10 = 731142599 / (12) ^ 707175307;
               }

               while (true) {
                  int var10000;
                  switch (var10) {
                     case 696717741:
                     default:
                        if (ap(var9, mouseX, mouseY, horizontalAmount, verticalAmount)) {
                           var10 = -911385382;
                           var10 = fY.fC(var10, 1013828758);
                        } else {
                           var10 = 731142599;
                           var10 = fY.fB(var10, -1740427979);
                        }
                        continue;
                     case 696717742:
                        var10000 = 0;
                        var10 = -1396429824;
                        var10 = fY.fE(var10, 265917047);
                        break;
                     case 696717743:
                        var10000 = 1;
                        var10 = -1396429824;
                        var10 = fY.fD(var10, -195391292);
                        break;
                     case 696717744:
                        throw null;
                  }

                  switch (var10) {
                     case -2035125668:
                        cF.d(
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("5mic7q4totdfv", 32) ^ -1965390429653387777L),
                           2.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("bocld292pvhlh", 32) ^ -8952402815270009167L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1d4udlc08b1tr", 32) ^ -6240918524273522757L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a758ac16kfj1h", 32) ^ -2039837747492434895L)
                        );
                        com.nnpg.aliceclient.access.b.ar.i(
                           Double.longBitsToDouble(Long.parseUnsignedLong("27kbkoo60bo94", 32) ^ 2027029701247492388L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("an0fu5ljc34fj", 32) ^ -1476619731849866765L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("8u938bhupklh0", 32) ^ 3518551955336746528L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("eqfhm7r3f46i0", 32) ^ 5966766199566113344L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4rra6u81t2hb9", 32) ^ 5615222315660952937L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bpb3eug0rleb2", 32) ^ -239694685877388958L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4lb3bddom7ovt", 32) ^ -766619727351782403L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cu86hajq5061h", 32) ^ -1094144546644682703L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2qjae74dnr0m4", 32) ^ -7873050566392446268L)
                        );
                     case -2035125667:
                     default:
                        return (boolean)var10000;
                  }
               }
            case 1043157301:
               if (verticalAmount > Double.longBitsToDouble(Long.parseUnsignedLong("9iujjnm2ekg3e", 32) ^ -7387464980931919762L)) {
                  var10 = -723628253;
                  var10 = fY.fv(var10, 1724863728);
               } else {
                  var10 = -344908500;
                  var10 = fY.fu(var10, 1155421029);
               }
               break;
            case 1043157302:
               this.am -= 25;
               var10 = -1944946781;
               var10 = fY.fy(var10, -116893990);
         }
      }
   }

   public static boolean ap(WList var0, double var1, double var3, double var5, double var7) {
      return var0.mouseScrolled(var1, var3, var5, var7);
   }

   public boolean keyPressed(KeyInput input) {
      int var6 = -204450204;
      var6 = fY.cl(var6, 362133876);
      int var2;
      int var3;
      WList var4;
      switch (var6) {
         case 84336609:
            com.nnpg.aliceclient.access.b.b.values();
            GrimCombatCoordinator.claimEmergencyMainhandBridgeInventoryEpoch(Long.parseUnsignedLong("h62v7s9g50m", 32) ^ 19354677289686038L);
         case 84336608:
         default:
            var2 = input.key();
            var3 = input.modifiers();
            var4 = this.al();
            if (!this.Y.isFocused()) {
               var6 = 2011765170 / 16
                  - 634974825
                  + (1647849835)
                  - -138080365;
            } else {
               var6 = 1946602640;
               var6 = fY.bZ(var6, -183124594);
            }
      }

      int var10000;
      label94:
      while (true) {
         switch (var6) {
            case 1276690694:
               if (var4.isFocused()) {
                  var6 = Math.max(
                           Math.max(1946602640, -1908378071) - (-2021519785), 464522981
                        )
                        + (-831850216)
                     ^ -1509701894;
               } else {
                  var6 = 1653702351;
                  var6 = fY.cb(var6, 1759991078);
               }
               break;
            case 1276690695:
               var10000 = 1;
               var6 = -1637222087 - 2108202733 - -328085887;
               break label94;
            case 1276690696:
               var10000 = 0;
               var6 = -1637222087;
               var6 = fY.cc(var6, 1495371312);
               break label94;
            case 1276690697:
               oy.a();
               ed.o(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3lg8hk0pvodtc", 32) ^ 8851000022431184812L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("br8e9pbi4i9p5", 32) ^ -4782319456040179931L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b984qma27oaj5", 32) ^ -5431171059091232155L)
               );
               var6 = ((-173350294) - (-847552358)) * (-679805169) - 986734327;
               break;
            case 1276690698:
            default:
               if (var4 != null) {
                  var6 = Math.max((1491567642) / 16, -168405737) - -1133355808
                     ^ 84204135;
               } else {
                  var6 = 1653702351;
                  var6 = fY.ca(var6, 783573077);
               }
         }
      }

      int var5;
      switch (var6) {
         case 877628362:
            fV.e(
               (boolean)(0),
               (boolean)(0),
               (boolean)((int)835489663L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("9rqmd0ojk1u8", 32) ^ 4956024920446994376L),
               Double.longBitsToDouble(Long.parseUnsignedLong("raq4kik9t3r5", 32) ^ 5616627159278718821L),
               Double.longBitsToDouble(Long.parseUnsignedLong("49p1dj6pgofde", 32) ^ -359111932125626962L),
               Double.longBitsToDouble(Long.parseUnsignedLong("48es68qb6r3pr", 32) ^ 8920371124666994491L),
               Double.longBitsToDouble(Long.parseUnsignedLong("pmlsbbgqgtco", 32) ^ 3686966343475164568L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9l9e3bom5r9hv", 32) ^ -2667042070071499201L),
               100,
               13,
               1
            );
            uL.m(
               1,
               0,
               -1,
               0,
               2,
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1073741824)
            );
            return (boolean)gC.b(2);
         case 877628363:
         default:
            var5 = var10000;
            if (var2 == (256)) {
               var6 = 760103499;
               var6 = fY.cd(var6, 1098767731);
            } else {
               var6 = (-170629154 - (2071481153)) * 985371697 - (676423859);
            }
      }

      while (true) {
         switch (var6) {
            case -58075826:
               if (var4 != null) {
                  var6 = (
                        (189357263 - -116618095) * (31295555) - -1006983344
                           ^ -240375539
                     )
                     + (1456403308);
               } else {
                  var6 = 1609840791;
                  var6 = fY.cj(var6, 1941177768);
               }
               break;
            case -58075825:
               Friends.get();
               wa.b(Double.longBitsToDouble(Long.parseUnsignedLong("7i780qp77kcua", 32) ^ 4115446554926134218L));
            case -58075815:
               return (boolean)(1);
            case -58075824:
               var4.keyPressed(var2, var3);
               var4.unfocus();
               var6 = 1932879316;
               var6 = fY.cf(var6, -1924732966);
               break;
            case -58075823:
            default:
               if (var5 != 0) {
                  var6 = 1249550639;
                  var6 = fY.ce(var6, -1917267469);
               } else {
                  var6 = ((-170629154) - 2071481153) * (985371697)
                     - 676423859;
               }
               break;
            case -58075822:
               var4.unfocus();
               var6 = (2081146281) - (1287910392) ^ -741473046;
               break;
            case -58075821:
               if (var4.keyPressed(var2, var3)) {
                  var6 = (1121498764) / 8 + (-1199248325) - (-1000985164);
               } else {
                  var6 = 1609840791;
                  var6 = fY.ck(var6, -316370346);
               }
               break;
            case -58075820:
               if ((var3 & 2) != 0) {
                  var6 = -1435597063;
                  var6 = fY.cg(var6, 1537483041);
               } else {
                  var6 = (1374170822) * 2026472111 / 7 + -323950885;
               }
               break;
            case -58075819:
               if (this.Y.keyPressed(var2, var3)) {
                  var6 = (1740921582) / (11) + (-216341409);
               } else {
                  var6 = 188493771;
                  var6 = fY.ci(var6, -1180051739);
               }
               break;
            case -58075818:
               if (var4 != null) {
                  var6 = 1652161587 - (-1498895249) + 1085834638;
               } else {
                  var6 = 2081146281;
                  var6 = fY.ch(var6, 787810274);
               }
               break;
            case -58075817:
               this.Y.keyPressed(var2, var3);
               if (var4 != null) {
                  var6 = Math.max(
                        Math.max(-1259347043, 425621574) / (10), 407787664
                     )
                     - (465863488);
               } else {
                  var6 = Math.max(1932879316 ^ 1201703344, 784339310) + -940316427;
               }
               break;
            case -58075816:
               return (boolean)(1);
            case -58075814:
               if (var2 == 70) {
                  var6 = (-1949434193 * (-1331718383) ^ 1934538490) - (1061994257);
               } else {
                  var6 = 1374170822 * (2026472111) / (7) + -323950885;
               }
               break;
            case -58075813:
               this.Y.focus();
               return (boolean)(1);
            case -58075812:
               return super.keyPressed(input);
            case -58075811:
               return (boolean)((int)1266604586L ^ true);
         }
      }
   }

   public boolean charTyped(CharInput input) {
      int var3 = -93242315;
      var3 = fY.eG(var3, 1201950857);
      WList var2;
      switch (var3) {
         case 1911191964:
         default:
            var2 = this.al();
            if (var2 != null) {
               var3 = Math.max(
                     779989216 / 12, -1895623458
                  )
                  ^ 90837459;
            } else {
               var3 = 467077898;
               var3 = fY.eB(var3, 2118595193);
            }
            break;
         case 1911191965:
            nq.m(
               Long.parseUnsignedLong("8j37b9qi2r2md", 32) ^ -8535188470779508029L,
               Long.parseUnsignedLong("angf25po5v2ee", 32) ^ -6070322133637035575L,
               2
            );
            mZ.values();
            return (boolean)((int)1574051602L ^ true);
      }

      while (true) {
         switch (var3) {
            case 112582509:
               fI.g(Long.parseUnsignedLong("1d4kfa12lho0k", 32) ^ 1626519990357778452L);
               jU.d(
                  Float.intBitsToFloat(1056964608),
                  Float.intBitsToFloat(1120403456),
                  -4766,
                  (boolean)(1)
               );
            case 112582508:
               this.Y.focus();
               var3 = (-1787085659) * 182858841 / (13) - -135290238;
               break;
            case 112582510:
            default:
               if (var2.isFocused()) {
                  var3 = 1546743263;
                  var3 = fY.eC(var3, -2051850300);
               } else {
                  var3 = (
                           Math.max(467077898 ^ 644170910, 289035236)
                              + 1892336081
                        )
                        * (1460443793)
                     - 777239750;
               }
               break;
            case 112582511:
               if (!this.Y.isFocused()) {
                  var3 = 503942624;
                  var3 = fY.eE(var3, -128492805);
               } else {
                  var3 = -1787085659;
                  var3 = fY.eD(var3, 181915194);
               }
               break;
            case 112582512:
               return var2.charTyped(input.codepoint(), input.modifiers());
            case 112582513:
               if (!Character.isISOControl(input.codepoint())) {
                  var3 = -1100469982;
                  var3 = fY.eF(var3, -1886316671);
               } else {
                  var3 = -1787085659 * 182858841 / 13 - (-135290238);
               }
               break;
            case 112582514:
               return this.Y.charTyped(input.codepoint(), input.modifiers());
         }
      }
   }

   private mV aq(double var1, double var3) {
      int var7 = Math.max(-2047030667, 1410710744)
            / 5
            / (10)
         ^ -604563413;

      while (true) {
         switch (var7) {
            case -631661588:
               int var5 = (int)Math.floor((var3 - this.ay() + this.am) / Double.longBitsToDouble(Long.parseUnsignedLong("1lri1p35i53aq", 32) ^ 6545772914063609178L));
               List var6 = this.r();
               if (var5 >= 0) {
                  var7 = -1900394393;
                  var7 = fY.ie(var7, 1936527536);
               } else {
                  var7 = (-1019216871) - (-1804301851) + 762270684;
               }

               while (true) {
                  mV var10000;
                  switch (var7) {
                     case 1547355663:
                        var10000 = (mV)var6.get(var5);
                        var7 = -1705984440;
                        var7 = fY.if(var7, -1669299462);
                        break;
                     case 1547355664:
                        var10000 = null;
                        var7 = -1705984440 ^ -565508871 ^ -895998210;
                        break;
                     case 1547355665:
                     default:
                        if (var5 < var6.size()) {
                           var7 = Math.max(-1891091955, 565186136) ^ 2106247255;
                        } else {
                           var7 = -1019216871 - -1804301851 + (762270684);
                        }
                        continue;
                     case 1547355666:
                        throw null;
                  }

                  while (true) {
                     switch (var7) {
                        case -1903977394:
                           vK.c(Double.longBitsToDouble(Long.parseUnsignedLong("4kn070o473kcf", 32) ^ 5358165379156922767L));
                           var7 = -1649721080;
                           var7 = fY.ib(var7, -1419312093);
                           break;
                        case -1903977393:
                        default:
                           return var10000;
                     }
                  }
               }
            case -631661587:
            default:
               if (!this.aS(var1, var3)) {
                  var7 = -1247859692;
                  var7 = fY.id(var7, 1619537095);
               } else {
                  var7 = 173329754;
                  var7 = fY.ic(var7, -396293804);
               }
               break;
            case -631661586:
               return null;
            case -631661585:
               ln.m(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6r8q08irvdtq0", 32) ^ 7900228835226351424L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5c6678nhjuutq", 32) ^ 1592241571254729658L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ep54vr061b0tg", 32) ^ -6011003852368280656L)
               );
               eT.a();
               var7 = 801659334;
               var7 = fY.ia(var7, -232195661);
         }
      }
   }

   private Module ar(double var1, double var3) {
      int var7 = -902111765;
      var7 = fY.fY(var7, 169330326);

      while (true) {
         switch (var7) {
            case 935963944:
               List var5 = this.n();
               int var6 = (int)Math.floor(
                  (var3 - this.aG() + this.as(var5)) / Double.longBitsToDouble(Long.parseUnsignedLong("du8gu5a5d5m11", 32) ^ -6961687430918121439L)
               );
               if (var6 >= 0) {
                  var7 = -1912109798;
                  var7 = fY.fU(var7, 1162383920);
               } else {
                  var7 = (603968937) - 1218015786 + -1320270274;
               }

               while (true) {
                  Module var10000;
                  switch (var7) {
                     case -1934317124:
                        var10000 = (Module)var5.get(var6);
                        var7 = (1667517503) - 1296503357 + -866639203 - -9033955;
                        break;
                     case -1934317123:
                        var10000 = null;
                        var7 = 1667517503;
                        var7 = fY.fX(var7, 1547438830);
                        break;
                     case -1934317122:
                     default:
                        if (var6 < var5.size()) {
                           var7 = 85862774;
                           var7 = fY.fW(var7, 1664709379);
                        } else {
                           var7 = 603968937;
                           var7 = fY.fV(var7, 439762121);
                        }
                        continue;
                     case -1934317121:
                        hW.m(
                           -1,
                           0,
                           10,
                           13,
                           -6
                        );
                        return null;
                  }

                  switch (var7) {
                     case -486591102:
                     default:
                        return var10000;
                     case -486591101:
                        fU.a();
                        return null;
                  }
               }
            case 935963945:
               return null;
            case 935963947:
               com.nnpg.aliceclient.access.b.J.n(
                  -1, 2, 0, 8
               );
            case 935963946:
            default:
               if (!this.aT(var1, var3)) {
                  var7 = -1378505852 * (-1487686533) - 1111788355;
               } else {
                  var7 = (-895085857) - (-78811267) ^ -124711350;
               }
         }
      }
   }

   private int as(List<Module> var1) {
      return com.nnpg.aliceclient.access.b.J.n(this.al, var1.size(), 34, this.aH() - this.aG());
   }

   private int[] at() {
      int var4 = 825680928 / (10) * -919413715
         - 1702709567
         + -2076604120
         - -1255501155;
      boolean var1;
      int var2;
      switch (var4) {
         case -283459657:
            throw null;
         case -283459656:
         default:
            var1 = this.aQ();
            var2 = this.U.padding();
            if (this.au != null) {
               var4 = 497827119;
               var4 = fY.h(var4, 443477141);
            } else {
               var4 = -1957222020;
               var4 = fY.g(var4, -1114947533);
            }
      }

      while (true) {
         switch (var4) {
            case 1061862092:
               wk.b(
                  Float.intBitsToFloat(-1090519040),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dkrmiauafm93l", 32) ^ -1900850719100296075L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e285sm5lmnmut", 32) ^ -2224570745723560995L)
               );
               Rotations.rotate(1.0, Double.longBitsToDouble(Long.parseUnsignedLong("863m91a76g00u", 32) ^ -4828200703318556642L));
            case 1061862096:
               if (this.az == var2) {
                  var4 = 1246260401 / 7 - (-883824897);
               } else {
                  var4 = (-1957222020 - (-1011229072)) / (11)
                        - (50920019)
                     ^ -929268613;
               }
               break;
            case 1061862093:
               if (this.aw == this.ar) {
                  var4 = (
                        -1854673690 + 699425958 + (-1725648459)
                           ^ -791990137
                     )
                     - 1161263351;
               } else {
                  var4 = ((-1957222020) - -1011229072) / 11 - (50920019)
                     ^ -929268613;
               }
               break;
            case 1061862094:
            default:
               if (this.av == this.aq) {
                  var4 = Math.max(
                           (879176287) * (103252129) * (1694337673), 39415924
                        )
                        + -1150032001
                     ^ -2105021122;
               } else {
                  var4 = ((-1957222020) - (-1011229072)) / (11) - (50920019)
                     ^ -929268613;
               }
               break;
            case 1061862095:
               if (this.ax == this.as) {
                  var4 = Math.max(
                        Math.max(611975037 * (-1427211105), 1302957622)
                           ^ 1465559156,
                        521614011
                     )
                     + (540248088);
               } else {
                  var4 = -1957222020;
                  var4 = fY.i(var4, -1530531675);
               }
               break;
            case 1061862097:
               if (this.aA == var1) {
                  var4 = (683898872) + (995088548) - (617125322);
               } else {
                  var4 = ((-1957222020) - -1011229072) / 11 - (50920019)
                     ^ -929268613;
               }
               break;
            case 1061862098:
               return this.au;
            case 1061862099:
               if (this.ay == this.at) {
                  var4 = Math.max(
                        ((-1464757033) - (582074002) ^ 1671103857) - 155242791,
                        -1226656998
                     )
                     ^ -496060195;
               } else {
                  var4 = -1957222020;
                  var4 = fY.j(var4, -942168011);
               }
               break;
            case 1061862100:
               int[] var3 = new int[29];
               if (!com.nnpg.aliceclient.access.b.J.f(this.aq, this.ar, this.as, this.at, var2, var1, var3)) {
                  var4 = ((2018405477) + -878827784) / (3) ^ 1767077238;
               } else {
                  var4 = -1125779391;
                  var4 = fY.k(var4, -757347811);
               }

               switch (var4) {
                  case 2146911335:
                     this.au = var3;
                     this.av = this.aq;
                     this.aw = this.ar;
                     this.ax = this.as;
                     this.ay = this.at;
                     this.az = var2;
                     this.aA = var1;
                     return var3;
                  case 2146911336:
                     iO.g(
                        Double.longBitsToDouble(Long.parseUnsignedLong("5vaq2aa043sun", 32) ^ -2280155864226466857L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("5c6e3otskf84m", 32) ^ -7620156782986944362L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2jgqv9pniecmr", 32) ^ 7631172884079522523L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8fu02a7un0nq9", 32) ^ -4061962837743870135L)
                     );
                     ma.d(Long.parseUnsignedLong("76nhiii7cha82", 32) ^ -8313137575804578051L, 920);
                  case 2146911337:
                  default:
                     this.au = null;
                     return null;
               }
         }
      }
   }

   private int au(int var1, int var2) {
      int var4 = -1624788042;
      var4 = fY.ai(var4, 259941731);
      switch (var4) {
         case 1042470552:
         default:
            int[] var3 = this.at();
            if (var3 == null) {
               var4 = -1304146509;
               var4 = fY.af(var4, -565196419);
            } else {
               var4 = 421193486;
               var4 = fY.ae(var4, 1427579436);
            }

            int var10000;
            switch (var4) {
               case 1986026580:
                  mD.n(
                     (boolean)((int)-388551521L ^ true),
                     (boolean)((int)-1420008045L ^ true),
                     (boolean)(0),
                     (boolean)((int)-1273080920L ^ true),
                     (boolean)((int)-2056854501L ^ true),
                     Float.intBitsToFloat(1092616192)
                  );
                  dP.t(
                     2,
                     1,
                     -1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("s4q58v96bsk3", 32) ^ 3594793102346678915L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("565nv21t6i2d1", 32) ^ -1376132189876844127L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("8ue70lrvc0vpv", 32) ^ -3514812466959712449L)
                  );
               case 1986026582:
                  var10000 = var3[var1];
                  var4 = 2071349587;
                  var4 = fY.ah(var4, -1105790927);
                  break;
               case 1986026581:
               default:
                  var10000 = var2;
                  var4 = 2071349587;
                  var4 = fY.ag(var4, -1502152452);
            }

            switch (var4) {
               case 97212402:
                  hu.d();
                  ja.f(
                     2.0,
                     Double.longBitsToDouble(Long.parseUnsignedLong("6061bd4f86kr8", 32) ^ 2324186613183370088L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("31dp3i9q1t7f4", 32) ^ -1103624271762121244L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("519auqeohm14g", 32) ^ 8022422574532854928L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("aplq714nlr3vq", 32) ^ -7843222121267490822L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ej818qmif327u", 32) ^ -3003856053395683074L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("3tg4uufjab8ug", 32) ^ 9133474814691222480L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ethsaunu05jtb", 32) ^ -3371073006963863637L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("esbjnk40rq2nr", 32) ^ -5900146928406164741L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("30bisaruhfgl1", 32) ^ -8079919152772955487L)
                  );
               case 97212401:
               default:
                  return var10000;
            }
         case 1042470553:
            gt.r(Float.intBitsToFloat(0), Float.intBitsToFloat(-1082130432));
            return sZ.N();
      }
   }

   private int av() {
      return this.au(4, this.aq + this.as);
   }

   private int aw() {
      return this.au(5, this.ar + this.at);
   }

   private int ax() {
      return this.au(6, this.ar + 38 + 1);
   }

   private int ay() {
      return this.au(10, this.ax() + this.U.padding() + 19);
   }

   private int az() {
      return this.au(11, this.aw() - 24 - this.U.padding());
   }

   private int aA() {
      return this.au(12, this.aq + (4));
   }

   private int aB() {
      return this.au(13, this.aN() - (1) - (4));
   }

   private int aC() {
      return this.au(
         14, this.aA() + (6) + 12 + (4)
      );
   }

   private int aD() {
      return this.au(15, Math.max(0, this.aB() - 5 - this.aC()));
   }

   private int aE() {
      return this.au(16, this.ax() + this.U.padding() + 19);
   }

   private int aF() {
      return this.au(17, 23);
   }

   private int aG() {
      return this.au(18, this.aE() + this.aF() + (8));
   }

   private int aH() {
      return this.au(19, this.aw() - (24) - this.U.padding());
   }

   private int aI() {
      return this.au(20, this.aO() + 4);
   }

   private int aJ() {
      return this.au(21, this.aP() - (1) - (4));
   }

   private int aK() {
      return this.au(22, this.aI() + (10));
   }

   private int aL() {
      return this.au(23, this.aJ() - (16) - 14);
   }

   private int aM(int var1, int var2, int var3) {
      return c(this.as * var1 / (100), var2, var3);
   }

   private int aN() {
      return this.au(
         7,
         Math.min(this.av(), this.aq + this.aM(22, 86, 142))
      );
   }

   private int aO() {
      return this.au(8, this.aN());
   }

   private int aP() {
      int var1 = -1739709195;
      var1 = fY.bw(var1, -728076714);

      while (true) {
         switch (var1) {
            case -1487899680:
               return this.aO();
            case -1487899679:
               return this.au(
                  9,
                  Math.min(this.av(), this.aO() + this.aM(36, 132, 264))
               );
            case -1487899678:
               GrimCombatCoordinator.pp$2ef9c39d$finishEmergencyOffhandCorrection(Long.parseUnsignedLong("2m8od3su1c254", 32) ^ 3108342595618999116L);
               ua.B(-1, 11);
               var1 = -146225813;
               var1 = fY.bu(var1, -183591544);
               break;
            case -1487899677:
            default:
               if (!this.aQ()) {
                  var1 = Math.max(
                        (-1980439113 - (150355088)) / (2), -933293002
                     )
                     - (554606678);
               } else {
                  var1 = -833127391;
                  var1 = fY.bv(var1, 202690894);
               }
         }
      }
   }

   private boolean aQ() {
      int var1 = -440240962;
      var1 = fY.ad(var1, 1296754103);

      int var10000;
      label30:
      while (true) {
         switch (var1) {
            case -35475487:
            default:
               if (this.ai == S) {
                  var1 = (-696778731) * -2065454501 ^ 783701649;
               } else {
                  var1 = Math.max(
                        (835190607) / (3) + 1549330935, 1417612695
                     )
                     ^ -1861073314;
               }
               break;
            case -35475486:
               var10000 = 1;
               var1 = (1212725169) * (629152885) / (12) ^ -1887097807;
               break label30;
            case -35475485:
               if (this.Y.isFocused()) {
                  var1 = Math.max(
                        (835190607) / (3) + (1549330935), 1417612695
                     )
                     ^ -1861073314;
               } else {
                  var1 = 226861987 - (262337471);
               }
               break;
            case -35475484:
               var10000 = 0;
               var1 = 1212725169;
               var1 = fY.ac(var1, 308970591);
               break label30;
            case -35475483:
               com.nnpg.aliceclient.access.b.ar.f(
                  Long.parseUnsignedLong("8hcf5hk3baut6", 32) ^ 8596837819807859804L,
                  Long.parseUnsignedLong("1q5ejn48tcc94", 32) ^ 2095813993432494374L,
                  (boolean)((int)1691381840L ^ true),
                  (boolean)(0)
               );
               ny.r(Double.longBitsToDouble(Long.parseUnsignedLong("1aggcv770hikl", 32) ^ 1531801090302462613L), 2);
               var1 = -266417835;
               var1 = fY.aa(var1, -247830280);
               break;
            case -35475482:
               if (this.ah.isEmpty()) {
                  var1 = -720306750 / (6) * 1213175957
                     ^ 46565910
                     ^ -1422524334;
               } else {
                  var1 = 835190607;
                  var1 = fY.ab(var1, -1945238466);
               }
         }
      }

      switch (var1) {
         case -2023498397:
            FluidWork.Found.values();
            fI.f(Long.parseUnsignedLong("b4egb1ldlj5g3", 32) ^ -5604154634314082802L);
         case -2023498398:
         default:
            return (boolean)var10000;
      }
   }

   private boolean aR(double var1, double var3) {
      int var5 = Math.max(-1986859923, -506261856) + -176800389 ^ -2025550630;

      while (true) {
         int var10000;
         switch (var5) {
            case 1343078593:
            default:
               if (var1 >= this.aq) {
                  var5 = -965868775;
                  var5 = fY.dN(var5, 2087290248);
               } else {
                  var5 = -1966108723;
                  var5 = fY.dM(var5, -1531582248);
               }
               continue;
            case 1343078594:
               var10000 = 1;
               var5 = ((883136419) - (-140601330)) * -867941717
                  + -206859078
                  - (1937972432);
               break;
            case 1343078595:
               var10000 = 0;
               var5 = (883136419 - (-140601330)) * -867941717
                  + -206859078
                  - 1937972432;
               break;
            case 1343078596:
               if (var3 >= this.ar) {
                  var5 = -2144909629;
                  var5 = fY.dQ(var5, 1139185726);
               } else {
                  var5 = -1966108723 - (-473592541) - -406012315 - (1865384834);
               }
               continue;
            case 1343078597:
               if (var3 < this.aw()) {
                  var5 = ((1099653004) * (948341159) ^ -1082911962) * (-1546335979)
                     + 950488354
                     + -1514268346;
               } else {
                  var5 = -1966108723;
                  var5 = fY.dR(var5, -2101538225);
               }
               continue;
            case 1343078598:
               if (var1 < this.av()) {
                  var5 = -1917943563;
                  var5 = fY.dP(var5, -1219846609);
               } else {
                  var5 = -1966108723;
                  var5 = fY.dO(var5, -2033221970);
               }
               continue;
            case 1343078599:
               throw null;
         }

         switch (var5) {
            case 737647216:
               throw null;
            case 737647217:
            default:
               return (boolean)var10000;
         }
      }
   }

   private boolean aS(double var1, double var3) {
      int var5 = Math.max(
            (Math.max(1041316982, -551180843) ^ 859114422) + -1352766545,
            486281167
         )
         ^ 548224484;

      int var10000;
      label39:
      while (true) {
         switch (var5) {
            case 1011954219:
            default:
               if (var1 >= this.aq) {
                  var5 = 1490550796;
                  var5 = fY.hb(var5, -1408181083);
               } else {
                  var5 = 753164306 - 659055350 + (1848540807) ^ 1335576974;
               }
               break;
            case 1011954220:
               jA.i(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(1092616192));
            case 1011954221:
               var10000 = 0;
               var5 = Math.max(1420200772 ^ 989003326, -1677017933)
                     + -21501488
                     + -241416589
                  ^ 1620275283;
               break label39;
            case 1011954222:
               if (var3 >= this.ay()) {
                  var5 = 802087866 - (1194221762) + 1404088121;
               } else {
                  var5 = 753164306 - (659055350) + (1848540807) ^ 1335576974;
               }
               break;
            case 1011954223:
               var10000 = 1;
               var5 = 1420200772;
               var5 = fY.hc(var5, 592103878);
               break label39;
            case 1011954224:
               if (var1 < this.aN()) {
                  var5 = -2028767059
                        / 2
                        * 1312194087
                     + (1799925485);
               } else {
                  var5 = 753164306 - 659055350 + (1848540807) ^ 1335576974;
               }
               break;
            case 1011954225:
               if (var3 < this.az()) {
                  var5 = Math.max(
                        708689179 - (-1397292885) - 1838520398, 609713469
                     )
                     + 402240754;
               } else {
                  var5 = (753164306) - (659055350) + 1848540807 ^ 1335576974;
               }
         }
      }

      while (true) {
         switch (var5) {
            case 1044108782:
            default:
               return (boolean)var10000;
            case 1044108783:
               pq.k(Double.longBitsToDouble(Long.parseUnsignedLong("lj79ve460jmu", 32) ^ 778254102162329310L));
               kx.u(2, -1, 0, 1);
               var5 = 655991267 * -154263629 - -948632801 ^ -158126709;
         }
      }
   }

   private boolean aT(double var1, double var3) {
      int var5 = -1027739319;
      var5 = fY.gY(var5, -2051364358);

      while (true) {
         int var10000;
         switch (var5) {
            case 1296760564:
               if (var3 < this.aH()) {
                  var5 = 473090933;
                  var5 = fY.gW(var5, 491158818);
               } else {
                  var5 = Math.max(1050050193 / (13), 604453088)
                     ^ 1766704661;
               }
               continue;
            case 1296760565:
               var10000 = 0;
               var5 = 610577474;
               var5 = fY.gX(var5, 2135068613);
               break;
            case 1296760566:
               if (var1 < this.aP()) {
                  var5 = 556815612;
                  var5 = fY.gU(var5, 770252818);
               } else {
                  var5 = Math.max(1050050193 / 13, 604453088)
                     ^ 1766704661;
               }
               continue;
            case 1296760567:
               return (boolean)hD.e(
                  (boolean)((int)1438481081L ^ true),
                  (boolean)((int)-740807243L ^ true),
                  (boolean)(0),
                  (boolean)((int)-433670199L ^ true)
               );
            case 1296760568:
               if (var3 >= this.aG()) {
                  var5 = -1798872815;
                  var5 = fY.gV(var5, -2022061757);
               } else {
                  var5 = Math.max(1050050193 / 13, 604453088)
                     ^ 1766704661;
               }
               continue;
            case 1296760569:
            default:
               if (var1 >= this.aO()) {
                  var5 = (-657795651 / (9) ^ 731515205 ^ 1788082597)
                     + -1835152277;
               } else {
                  var5 = 1050050193;
                  var5 = fY.gT(var5, -220812735);
               }
               continue;
            case 1296760570:
               var10000 = 1;
               var5 = ((610577474) + 221445740 + (-1497004457)) * 96565221
                  - (-899607255);
         }

         while (true) {
            switch (var5) {
               case 545920848:
               default:
                  return (boolean)var10000;
               case 545920849:
                  qM.a();
                  bp.k(
                     Double.longBitsToDouble(Long.parseUnsignedLong("6tsusib2ohht4", 32) ^ -3385619971915069532L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("dbicgbj41j3d9", 32) ^ -7643294264409354839L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("44fuo543adimt", 32) ^ 9065702245636950749L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("b63joeps3q1i1", 32) ^ -932675622600374719L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("2tkne96k45o24", 32) ^ -7988560788878860220L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ahuf5chirgcu2", 32) ^ -1684094041270504510L)
                  );
                  var5 = Math.max(
                        -1613689429 - -1494482578 + -661650343,
                        -624255951
                     )
                     + (37670915);
            }
         }
      }
   }

   static {
      String[] var10000 = new String[4];
      _u("ܴ֫ړ\u05cdўޖФдӇۥڂԕй\u05f8ѧәޚяܮ\u07b5ܟדӧܭַؕԳؐݢ߬ٴޜХܜ\u0530ߖԱ٢Ԯ܂ӡ֑\u05feޏՍٌذѺ\u05ceاڳծۥԫڢ۽ՙ٩ՋܟՀфӚ٤ўضսٙ\u05cdҽ", var10000, 0, 4, 258572045);
      _s = var10000;
      J = _s[0];
      K = _s[1];
      L = _s[2];
      O = _s[3];
var10000 = new String[4];
      var10000[0] = "Sidebar";
      var10000[1] = "Classic";
      var10000[2] = "Sketch";
      var10000[3] = "Frost";
      M = var10000;
      String[][] var1 = new String[5][];
      int var10002 = 0;
      String[] var10003 = new String[2];
      var10003[0] = "Left click";
      var10003[1] = "Toggle";
      var1[var10002] = var10003;
      var10002 = 1;
      var10003 = new String[2];
      var10003[0] = "Right click";
      var10003[1] = "Settings";
      var1[var10002] = var10003;
      var10002 = 2;
      var10003 = new String[2];
      var10003[0] = "Middle click";
      var10003[1] = "Favourite";
      var1[var10002] = var10003;
      var10002 = 3;
      var10003 = new String[2];
      var10003[0] = "Shift+Right";
      var10003[1] = "Own window";
      var1[var10002] = var10003;
      var10002 = 4;
      var10003 = new String[2];
      var10003[0] = "Ctrl+F";
      var10003[1] = "Search";
      var1[var10002] = var10003;
      N = var1;
   }

}
