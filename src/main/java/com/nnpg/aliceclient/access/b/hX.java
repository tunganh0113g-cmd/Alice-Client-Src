package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.WTextBox;
import com.nnpg.aliceclient.hud.HudDraw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public final class hX<T> extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private static final int a = 18;
   private static final int b = -1610612736;
   private static final int c = 20;
   private static final int d = 4;
   private static final int e = 46;
   private static final int f = 56;
   private final Screen g;
   private final GuiTheme h;
   private final List<T> i;
   private final Function<T, ItemStack> j;
   private final Function<T, String> k;
   private final Predicate<T> l;
   private final Consumer<T> m;
   private final boolean n;
   private final WTextBox o;
   private final pE p;
   private String q = "";
   private List<T> r;
   private int s;
   private int t;
   private int u;
   private int v;
   private int w;
   private int x;
   private int y;
public hX(
      Text var1,
      Screen var2,
      GuiTheme var3,
      List<T> var4,
      Function<T, ItemStack> var5,
      Function<T, String> var6,
      Predicate<T> var7,
      Consumer<T> var8,
      boolean var9
   ) {
      super(var1);
      this.g = var2;
      this.h = Objects.requireNonNull(var3, "theme");
      this.i = List.copyOf(var4);
      this.j = var5;
      this.k = var6;
      this.l = var7;
      this.m = var8;
      this.n = var9;
      this.o = new WTextBox(() -> this.q, var1x -> {
         this.q = var1x;
         this.a();
         return (boolean)((int)171583486L ^ true);
      }, (boolean)(1), "Search...");
      this.p = new pE(() -> "Done", this::close);
      this.r = this.i;
   }

   public void init() {
      int var1 = this.h.padding();
      int var2 = this.h.rowHeight();
      this.v = Math.max(0, Math.min(this.width - (40), 360));
      this.w = Math.max(0, Math.min(this.height - 40, 280));
      this.t = (this.width - this.v) / 2;
      this.u = (this.height - this.w) / 2;
      int var3 = this.u + (20) + 4;
      this.o
         .setBounds(
            this.t + var1,
            var3,
            Math.max(
               0, this.v - 2 * var1 - 46 - (4)
            ),
            var2
         );
      this.p.setBounds(this.t + this.v - var1 - 46, var3, 46, var2);
      int var4 = Math.max(1, (this.v - (2) * var1) / 18);
      this.x = var4 * (18);
      int var5 = var1;
      this.y = Math.max(
         18, (this.w - (this.d() - this.u) - var5) / (18) * (18)
      );
      this.o.focus();
   }

   public boolean shouldPause() {
      return (boolean)((int)1474699075L ^ true);
   }

   public void close() {
      int var1 = -2009742028;
      var1 = cL.S(var1, -1919283342);

      while (true) {
         switch (var1) {
            case -1635422873:
               this.client.setScreen(this.g);
               var1 = (1694003744 - (-239722545) ^ -471468732 ^ -1216234827)
                     * (155229909)
                  ^ -1099297975;
               break;
            case -1635422872:
            default:
               this.o.unfocus();
               if (this.client != null) {
                  var1 = ((1546555425) * -1663216875 + (-278363058) ^ 427720216)
                     + (-1620571160)
                     + -971969180;
               } else {
                  var1 = (1694003744 - (-239722545) ^ -471468732 ^ -1216234827)
                        * (155229909)
                     ^ -1099297975;
               }
               break;
            case -1635422871:
               return;
            case -1635422870:
               aA.h(
                  5,
                  8,
                  10,
                  8,
                  (boolean)((int)154899834L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5d5bmhp44hurt", 32) ^ -1628765336754390147L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bsj6erchlnja5", 32) ^ -114614349911569083L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ah2o1s2r7j768", 32) ^ -7535927486828667704L),
                  (boolean)(1)
               );
               U.a();
               return;
         }
      }
   }

   private void a() {
      int var5 = (-1997993248 - (1451543285)) * (421967085) - (1248650451);

      while (true) {
         switch (var5) {
            case 1228243900:
            default:
               String var1 = this.q.trim().toLowerCase(Locale.ROOT);
               if (var1.isEmpty()) {
                  var5 = (-1604933672)
                     - (1045058327)
                     - (-1327928721)
                     - (-1359800692);
               } else {
                  var5 = (139355756 + -1548190690 ^ 102041164)
                     - (-1479274239);
               }

               label48:
               while (true) {
                  switch (var5) {
                     case 37737411:
                        this.s = 0;
                        return;
                     case 37737412:
                        rO.h(
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(0),
                           (boolean)((int)1411925505L ^ true)
                        );
                        var5 = 1028312416 - 1355503688
                           ^ 1890931228
                           ^ 1450869381;
                        break;
                     case 37737413:
                        ArrayList var2 = new ArrayList();
                        Iterator var3 = this.i.iterator();
                        var5 = (-542915981)
                           + (1876035459)
                           + 106131508
                           + 198358956;

                        label46:
                        while (true) {
                           Object var4;
                           switch (var5) {
                              case 1637609941:
                                 var4 = var3.next();
                                 if (this.k.apply((T)var4).toLowerCase(Locale.ROOT).contains(var1)) {
                                    var5 = Math.max(
                                          Math.max(
                                             (-371661242 + 610666216) * -616183361,
                                             1886408780
                                          ),
                                          -167104913
                                       )
                                       - -1318108257;
                                 } else {
                                    var5 = 1154584174;
                                    var5 = cL.L(var5, -1823377689);
                                 }
                                 break;
                              case 1637609943:
                                 jE.n(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("dnrk1l7evpf5j", 32) ^ -2009025817186878285L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("csjt1jlencu93", 32) ^ -8192151499913660125L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("5ad5c4g82sevi", 32) ^ 1514524645593594866L),
                                    (boolean)((int)1706342935L ^ true),
                                    1
                                 );
                                 ey.y(
                                    0, -7, 2, 10
                                 );
                              case 1637609942:
                              default:
                                 if (var3.hasNext()) {
                                    var5 = Math.max(
                                          ((418004905) - (558257719)) * 755878531,
                                          1843181557
                                       )
                                       + -205571616;
                                 } else {
                                    var5 = (399842792) / 4
                                       - (-724831490)
                                       + (-1732957804)
                                       - (1749191736);
                                 }
                                 continue;
                              case 1637609944:
                                 this.r = var2;
                                 var5 = (2106042558) / (8)
                                    + -1848875535
                                    - (-1042837804)
                                    + -179372760
                                    - (-759892583);
                                 continue label48;
                           }

                           while (true) {
                              switch (var5) {
                                 case -1090450259:
                                 default:
                                    var2.add(var4);
                                    var5 = 1154584174;
                                    var5 = cL.M(var5, 1087750913);
                                    break;
                                 case -1090450258:
                                    var5 = -542915981;
                                    var5 = cL.N(var5, 244274704);
                                    continue label46;
                                 case -1090450257:
                                    return;
                              }
                           }
                        }
                     case 37737414:
                     default:
                        this.r = this.i;
                        var5 = 2106042558;
                        var5 = cL.K(var5, 131051736);
                  }
               }
            case 1228243901:
               kk.h(Double.longBitsToDouble(Long.parseUnsignedLong("520seratf4jor", 32) ^ 7994890833603219227L));
               var5 = (Math.max(-869164601, 1575037992) + -1603276997)
                     / 16
                  + 2050365817;
         }
      }
   }

   private int b() {
      return Math.max(1, this.x / 18);
   }

   private int c() {
      return this.t + (this.v - this.x) / (2);
   }

   private int d() {
      return this.u + (20) + 4 + this.h.rowHeight() + 4;
   }

   private int e() {
      int var1 = (this.r.size() + this.b() - 1) / this.b();
      return Math.max(0, var1 - this.y / (18));
   }

   private T f(double var1, double var3) {
      int var8 = 851777867;
      var8 = cL.k(var8, 1653876156);

      while (true) {
         switch (var8) {
            case -1000559276:
               if (var3 >= this.d() + this.y) {
                  var8 = 155176003;
                  var8 = cL.g(var8, -2019131718);
               } else {
                  var8 = 285016054;
                  var8 = cL.f(var8, -2060495335);
               }
               break;
            case -1000559275:
               jV.A(
                  2,
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)((int)597978020L ^ true),
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)((int)-457705157L ^ true),
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ea5g4voqsjlo", 32) ^ 2811565752990977720L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4nm4rsiq8lb8q", 32) ^ -853260722802873062L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5vgj08iajvebn", 32) ^ 2288497408335657335L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("35cs00epk1mgh", 32) ^ 3653404476108233233L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("191gtpenf18jd", 32) ^ 6115639579642995309L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c929tfss6te5r", 32) ^ -4284825953849395013L),
                  0,
                  10,
                  2,
                  2,
                  13,
                  0,
                  Float.intBitsToFloat(-1090519040)
               );
               var8 = Math.max((-1936127818) * -478841435, 1254696401)
                     + -1037551061
                     - (-395292477)
                  ^ 1058694048;
               break;
            case -1000559274:
               if (!(var1 >= this.c() + this.x)) {
                  var8 = 1243482710;
                  var8 = cL.c(var8, 1777634250);
               } else {
                  var8 = 155176003;
                  var8 = cL.b(var8, -1423241115);
               }
               break;
            case -1000559273:
               int var5 = (int)((var1 - this.c()) / Double.longBitsToDouble(Long.parseUnsignedLong("6crpum8egjqu5", 32) ^ 2764434680987642821L));
               int var6 = (int)((var3 - this.d()) / Double.longBitsToDouble(Long.parseUnsignedLong("clrp120ntnc02", 32) ^ -8440553773216321534L)) + this.s;
               int var7 = var6 * this.b() + var5;
               if (var7 >= 0) {
                  var8 = ((-384417802) * (633746165) - (130320169))
                        * (1801200311)
                     ^ 492377553;
               } else {
                  var8 = -109910251;
                  var8 = cL.h(var8, -1339899309);
               }

               while (true) {
                  Object var10000;
                  switch (var8) {
                     case 317726080:
                        var10000 = this.r.get(var7);
                        var8 = (-1613560432)
                           - -1175766119
                           + (-1717349266)
                           + (407946192);
                        break;
                     case 317726081:
                        var10000 = null;
                        var8 = -1613560432;
                        var8 = cL.j(var8, -140651928);
                        break;
                     case 317726082:
                     default:
                        if (var7 < this.r.size()) {
                           var8 = Math.max(
                                 (1284517668 / 6 ^ 601810106)
                                    + -1338589071,
                                 -1473685021
                              )
                              - (-865928915);
                        } else {
                           var8 = -109910251;
                           var8 = cL.i(var8, -1333791627);
                        }
                        continue;
                     case 317726083:
                        return (T)-5;
                  }

                  switch (var8) {
                     case -1747197388:
                        fg.s(
                           Double.longBitsToDouble(Long.parseUnsignedLong("e762dpcjru7a2", 32) ^ -2564714452846961342L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c3vh78uerfb3n", 32) ^ -4468090591762731913L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("edgo2jitrdrie", 32) ^ -1818606952340066738L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6eebn78tiahs1", 32) ^ 6402279437267978113L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7q19apkri14ji", 32) ^ 4396967672078701170L)
                        );
                        return (T)Boolean.FALSE;
                     case -1747197387:
                     default:
                        return (T)var10000;
                  }
               }
            case -1000559272:
            default:
               if (!(var1 < this.c())) {
                  var8 = (714347565 ^ 166708195 ^ 1283568048) * 96042451
                     + (-1377784452);
               } else {
                  var8 = 155176003;
                  var8 = cL.a(var8, -553254213);
               }
               break;
            case -1000559271:
               if (!(var3 < this.d())) {
                  var8 = -126778655;
                  var8 = cL.e(var8, 1954867715);
               } else {
                  var8 = 155176003;
                  var8 = cL.d(var8, -650094671);
               }
               break;
            case -1000559270:
               return null;
         }
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var7 = Math.max((473473429 - 759881458) / 12, -1032127361)
            * (-69192581)
         - (1048430823);

      while (true) {
         switch (var7) {
            case 766695036:
            default:
               boolean var5 = GuiDraw.useStyle(this.h);
               var7 = (-1411318207) / (15) * -1570467677 + (1213789806);

               while (true) {
                  switch (var7) {
                     case -536168173:
                        GuiDraw.restoreStyle(var5);
                        var7 = Math.max((860596356) - (468894833), -523293725)
                           - (-1632148603)
                           + (2133071033)
                           - 398122034;
                        break;
                     case -536168172:
                        throw null;
                     case -536168171:
                        return;
                     case -536168170:
                     default:
                        try {
                           this.g(context, mouseX, mouseY, deltaTicks);
                        } catch (Throwable var14) {
                           Throwable var10000 = var14;
                           var7 = (1876102592) / 6 ^ 417227278;
                           switch (var7) {
                              case 175984379:
                              default:
                                 label91:
                                 while (true) {
                                    boolean var10 = false /* VF: Semaphore variable */;

                                    Throwable var6;
                                    try {
                                       var10 = true;
                                       var6 = var10000;
                                       var10 = false;
                                    } finally {
                                       if (var10) {
                                          var7 = (1876102592) / 6 ^ 417227278;
                                          switch (var7) {
                                             case 175984378:
                                                break label91;
                                             case 175984379:
                                             default:
                                                continue;
                                          }
                                       }
                                    }

                                    var7 = (
                                             (2104707899) * (-795383035) / 5
                                                - 1621852061
                                          )
                                          * (1063160109)
                                       + (-1078906647);
                                    switch (var7) {
                                       case 1727745746:
                                          ma.c(
                                             Long.parseUnsignedLong("eh2djvadncstr", 32) ^ 1690622296169483336L,
                                             1,
                                             (boolean)(1)
                                          );
                                          tk.w(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("dvq46h7g30n4t", 32) ^ 6924432353812044957L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("admvmq6th3pqh", 32) ^ -7409557381260908719L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("650ri8ddg0to9", 32) ^ 2511445375827605257L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1t0oc7fnu635b", 32) ^ 2198614494654172331L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("15b91il6506pg", 32) ^ -3270420829286950096L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("cl8jon5t0bah8", 32) ^ -3845378393809507800L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("ab4q98k85emc1", 32) ^ -7321928008198563455L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("87oos5le4plr1", 32) ^ -4339468734800537759L)
                                          );
                                          return;
                                       case 1727745747:
                                       default:
                                          GuiDraw.restoreStyle(var5);
                                          throw var6;
                                    }
                                 }
                              case 175984378:
                                 qk.a();
                                 ct.t(
                                    1,
                                    2,
                                    100,
                                    5387,
                                    -6,
                                    0,
                                    1
                                 );
                                 return;
                           }
                        }

                        var7 = -2126338397;
                        var7 = cL.l(var7, 1672207579);
                  }
               }
            case 766695037:
               mj.g(
                  -8,
                  Double.longBitsToDouble(Long.parseUnsignedLong("bagr28oev85e1", 32) ^ 771068014500255169L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5i6i3as76m4dn", 32) ^ 1808832241525789111L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("74ujoil5u48ln", 32) ^ 5591914469952463543L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1sigt3f9ep82m", 32) ^ 2182588974754472022L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("fuarkh0cidrjp", 32) ^ -4549914870641398151L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7vag6hdb0apb3", 32) ^ 9199172384371074403L),
                  2.0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("8ebv5k5n36k8b", 32) ^ 4098246667431792907L)
               );
               bi.L(
                  1,
                  1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("4adr00k8fa1ni", 32) ^ 375874668784322290L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9da3q0jfaauoh", 32) ^ 2979265314839427857L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4m1vu49qec54k", 32) ^ 794883283197760660L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6rojsbr4m65s3", 32) ^ 5913926007238367107L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("13l1euucig5gl", 32) ^ 3329337665494980117L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("14s6i2to24an3", 32) ^ 3278851526833089251L)
               );
               var7 = (
                        Math.max(36291355, -1623688280)
                           ^ 2044602569
                           ^ 55990947
                     )
                     * -1667979225
                  - (-729085026);
         }
      }
   }

   private void g(DrawContext var1, int var2, int var3, float var4) {
      int var23 = 1675238734;
      var23 = cL.A(var23, 120581769);

      while (true) {
         switch (var23) {
            case 209041910:
               return;
            case 209041911:
            default:
               var1.fill(0, 0, this.width, this.height, -1610612736);
               if (this.v > 0) {
                  var23 = -1799553899;
                  var23 = cL.o(var23, -756566214);
               } else {
                  var23 = 946695709;
                  var23 = cL.n(var23, -402322828);
               }
               break;
            case 209041912:
               if (this.w <= 0) {
                  var23 = 946695709;
                  var23 = cL.q(var23, 1741073504);
               } else {
                  var23 = -1128196991;
                  var23 = cL.p(var23, 1225055977);
               }
               break;
            case 209041913:
               throw null;
            case 209041914:
               int var5 = this.h.padding();
               int var6 = this.h.radius();
               int var7 = this.t + this.v;
               GuiDraw.shadow(var1, this.t, this.u, this.v, this.w, var6, Float.intBitsToFloat(1065353216));
               GuiDraw.roundedRect(var1, this.t, this.u, this.v, this.w, var6, this.h.windowBackground());
               this.h(var1, 20, var6, this.h.titleBar());
               var1.fill(
                  this.t + (1),
                  this.u + (20),
                  var7 - 1,
                  this.u + 20 + 1,
                  this.h.border()
               );
               String var8 = this.r.size() + " / " + this.i.size();
               int var9 = this.u + (20 - UiFont.lineHeight()) / (2);
               int var10 = var7 - var5 - UiFont.width(var8);
               String var11 = GuiDraw.ellipsize(
                  this.getTitle().getString(), var10 - (this.t + var5) - 6, (boolean)((int)475146083L ^ true)
               );
               UiFont.draw(var1, var11, this.t + var5, var9, this.h.text(), (boolean)((int)-662864319L ^ true), (boolean)((int)1718518767L ^ true));
               UiFont.draw(var1, var8, var10, var9, this.h.textMuted(), (boolean)(0));
               this.o.render(var1, var2, var3, this.h);
               this.p.render(var1, var2, var3, this.h);
               Object var12 = this.f(var2, var3);
               var1.enableScissor(this.c(), this.d(), this.c() + this.x, this.d() + this.y);
               int var13 = this.b();
               int var14 = this.s * var13;
               int var15 = this.y / (18) * var13;
               int var16 = this.h.controlRadius();
               int var17 = 0;
               var23 = 1311043010;
               var23 = cL.r(var23, -630777175);

               label85:
               while (true) {
                  Object var18;
                  int var19;
                  int var20;
                  switch (var23) {
                     case -415500122:
                        return;
                     case -415500121:
                        GuiDraw.tooltip(var1, this.k.apply((T)var12), var2, var3, this.width, this.height, this.h);
                        var23 = -1277593220;
                        var23 = cL.z(var23, 1616416528);
                        continue;
                     case -415500120:
                        bi.v(Long.parseUnsignedLong("a2tq7j9ep0jev", 32) ^ -6811897183054311971L, Long.parseUnsignedLong("7nmqljbmba2rq", 32) ^ 8924821210449382267L);
                        var23 = Math.max((9488754) / (8), -88533864)
                              * 550749001
                           + (94629734);
                        continue;
                     case -415500119:
                        var1.disableScissor();
                        var17 = (this.r.size() + var13 - (1)) / var13;
                        GuiDraw.scrollbar(
                           var1,
                           this.c() + this.x + 2,
                           this.d(),
                           this.y,
                           var17 * (18),
                           this.s * 18,
                           GuiDraw.fade(this.h.text(), Float.intBitsToFloat(1048576000))
                        );
                        GuiDraw.roundedBorder(var1, this.t, this.u, this.v, this.w, var6, this.h.border());
                        if (var12 != null) {
                           var23 = -1427613967;
                           var23 = cL.y(var23, -605209198);
                        } else {
                           var23 = -1277593220;
                           var23 = cL.x(var23, 1722562232);
                        }
                        continue;
                     case -415500118:
                        var18 = this.r.get(var14 + var17);
                        var19 = this.c() + var17 % var13 * (18);
                        var20 = this.d() + var17 / var13 * 18;
                        if (this.l.test((T)var18)) {
                           var23 = Math.max(Math.max(-2117838169, -2086058037), -903825181)
                              ^ -295688631;
                        } else {
                           var23 = -2142053583 * (1052234639) ^ -1564979724;
                        }
                        break;
                     case -415500117:
                     default:
                        if (var17 < var15) {
                           var23 = Math.max((-177996488) * -1508518043, -1853292996)
                                 - (-205175825)
                                 - (-1158759760)
                              ^ -700774187;
                        } else {
                           var23 = 1781792212 * (-1336361615) + (-1560057323);
                        }
                        continue;
                     case -415500116:
                        if (var14 + var17 < this.r.size()) {
                           var23 = Math.max(1485119602, 741311016)
                                 / 12
                                 / (14)
                                 / 13
                              ^ -416180075;
                        } else {
                           var23 = 1781792212;
                           var23 = cL.s(var23, 495526877);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var23) {
                        case 608214697:
                           ItemStack var21 = this.j.apply((T)var18);
                           if (var21 != null) {
                              var23 = Math.max(-1141706017 + (-334122668), -1340038005)
                                 + -152593547;
                           } else {
                              var23 = Math.max(-118016960, -292812301)
                                 - -732653502
                                 + (-2107268096);
                           }

                           while (true) {
                              switch (var23) {
                                 case -1492631554:
                                    String var22 = this.k.apply((T)var18).substring(0, 1);
                                    UiFont.draw(
                                       var1,
                                       var22,
                                       var19 + (6),
                                       var20 + (5),
                                       this.h.textMuted(),
                                       (boolean)(0)
                                    );
                                    var23 = 552215054 + -2044846604;
                                    break;
                                 case -1492631553:
                                    oZ.c();
                                    return;
                                 case -1492631552:
                                 default:
                                    if (!var21.isEmpty()) {
                                       var23 = -833900986;
                                       var23 = cL.v(var23, -356133447);
                                    } else {
                                       var23 = Math.max(-118016960, -292812301)
                                          - (-732653502)
                                          + (-2107268096);
                                    }
                                    break;
                                 case -1492631551:
                                    var1.drawItem(var21, var19 + (1), var20 + (1));
                                    var23 = 552215054 + (-2044846604);
                                    break;
                                 case -1492631550:
                                    var17++;
                                    var23 = 1311043010;
                                    var23 = cL.w(var23, 2145335905);
                                    continue label85;
                              }
                           }
                        case 608214698:
                        default:
                           GuiDraw.roundedRect(
                              var1,
                              var19,
                              var20,
                              18,
                              18,
                              var16,
                              GuiDraw.withAlpha(this.h.accent(), 56)
                           );
                           GuiDraw.roundedBorder(var1, var19, var20, 18, 18, var16, this.h.accent());
                           var23 = -2142053583;
                           var23 = cL.t(var23, 685238895);
                           break;
                        case 608214699:
                           if (var18 == var12) {
                              var23 = 1973270851 - (535072042) - (829984109);
                           } else {
                              var23 = 1945011145 - -1557847895 - (-1400322953);
                           }
                           break;
                        case 608214700:
                           GuiDraw.roundedRect(var1, var19, var20, 18, 18, var16, this.h.sidebarSelected());
                           var23 = 1945011145;
                           var23 = cL.u(var23, -2079325860);
                           break;
                        case 608214701:
                           uJ.r(
                              Double.longBitsToDouble(Long.parseUnsignedLong("9odnc8cjeac28", 32) ^ -6645364426979069880L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("2tsf9vu9g83j6", 32) ^ 1225517857513934438L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("cevmpgj6b2ig9", 32) ^ -536252141217428983L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("5j5ia1jl5154q", 32) ^ 1851623816133907610L)
                           );
                           bY.e(Double.longBitsToDouble(Long.parseUnsignedLong("bm8n8b17sr5ub", 32) ^ -8880280049227556917L));
                           var23 = 765344908;
                           var23 = cL.m(var23, -1885582306);
                     }
                  }
               }
         }
      }
   }

   private void h(DrawContext var1, int var2, int var3, int var4) {
      int var7 = -1397381317;
      var7 = cL.R(var7, 726112008);

      while (true) {
         switch (var7) {
            case 614729196:
            default:
               int var5 = 0;
               var7 = -1868164537;
               var7 = cL.P(var7, -392890377);

               while (true) {
                  switch (var7) {
                     case -111349901:
                        return;
                     case -111349900:
                        kF.q(
                           0,
                           -1,
                           -1,
                           Float.intBitsToFloat(1065353216),
                           Float.intBitsToFloat(1097859072),
                           100,
                           11,
                           7,
                           -1,
                           6,
                           13
                        );
                     case -111349902:
                        int var6 = HudDraw.inset(var5, this.w, var3);
                        var1.fill(this.t + var6, this.u + var5, this.t + this.v - var6, this.u + var5 + (1), var4);
                        var5++;
                        var7 = -1868164537 * (-972719363) - (1692137142);
                        break;
                     case -111349899:
                     default:
                        if (var5 < var2) {
                           var7 = 1342278867;
                           var7 = cL.Q(var7, 1335680191);
                        } else {
                           var7 = -1587339491 * (1056179219) ^ -853070764;
                        }
                  }
               }
            case 614729197:
               fH.u(
                  2,
                  1,
                  0,
                  (boolean)((int)1961817223L ^ true),
                  2,
                  (boolean)(0),
                  -14581,
                  2,
                  1,
                  0,
                  (boolean)(1),
                  (boolean)(0),
                  6,
                  0,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("93300ovj2i6ip", 32) ^ -5873818955438024103L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b60v0h57q5s1v", 32) ^ 8296721818897805375L),
                  (boolean)(0),
                  0,
                  1,
                  0
               );
               var7 = (-1473363373) - -331502979 + (337427454);
         }
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      int var8 = 1942510921;
      var8 = cL.I(var8, -1443738997);
      Object var7;
      switch (var8) {
         case 102934816:
            throw null;
         case 102934817:
         default:
            double var3 = click.x();
            double var5 = click.y();
            this.o.mouseClicked(var3, var5, click.button());
            if (this.p.mouseClicked(var3, var5, click.button())) {
               var8 = 1747097552;
               var8 = cL.C(var8, -1002813050);
            } else {
               var8 = 1556999099;
               var8 = cL.B(var8, 9690647);
            }

            switch (var8) {
               case -1412846115:
               default:
                  return (boolean)((int)136955526L ^ true);
               case -1412846114:
                  var7 = this.f(var3, var5);
                  if (var7 != null) {
                     var8 = -828333684 - (-1327803528);
                  } else {
                     var8 = -1523144119;
                     var8 = cL.D(var8, -1714348753);
                  }
                  break;
               case -1412846113:
                  return FreecamBridge.blocksBreaking();
            }
      }

      while (true) {
         switch (var8) {
            case 499469844:
            default:
               if (click.button() == 0) {
                  var8 = -1366377574;
                  var8 = cL.F(var8, -299791491);
               } else {
                  var8 = -1523144119;
                  var8 = cL.E(var8, 1493849616);
               }
               break;
            case 499469845:
               bp.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("e5a9aaqb40mcg", 32) ^ -6705813293778314864L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5jr5370oegna6", 32) ^ 6479733425613331782L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1psc4r6o9beaa", 32) ^ 6697280191382010186L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("25rr33aomvt72", 32) ^ 2517339683020600546L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d91gro4q8kijm", 32) ^ -7744471992592872842L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8euhb2nks00lg", 32) ^ -4072895539887209808L)
               );
               return as.c(-2);
            case 499469846:
               this.close();
               var8 = -1523144119;
               var8 = cL.H(var8, 695572015);
               break;
            case 499469847:
               this.m.accept((T)var7);
               if (this.n) {
                  var8 = 222931032;
                  var8 = cL.G(var8, 188014925);
               } else {
                  var8 = Math.max(Math.max(-1523144119, -1066099584), 812292768)
                     + (-312822920);
               }
               break;
            case 499469848:
               return (boolean)((int)1076460871L ^ true);
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      this.s = Math.max(0, Math.min(this.e(), this.s - (int)Math.signum(verticalAmount)));
      return (boolean)((int)607379031L ^ true);
   }

   public boolean keyPressed(KeyInput input) {
      int var2 = 1632606688 * 450347375 * 1373323553 * -1332160199
         - (-2145550451);

      while (true) {
         switch (var2) {
            case 421233553:
               if (this.o.keyPressed(input.key(), input.modifiers())) {
                  var2 = -1509234951;
                  var2 = cL.O(var2, -101504837);
               } else {
                  var2 = Math.max(1656521724, -1985936547)
                     + 1536277524
                     - (-1523401602);
               }
               break;
            case 421233554:
               return super.keyPressed(input);
            case 421233555:
            default:
               if (input.key() == 256) {
                  var2 = Math.max(-346076789 ^ 26704107, 274447229)
                        / 8
                     ^ 454096123;
               } else {
                  var2 = Math.max(402134054, -1537264056) - -474512160 ^ 760941783;
               }
               break;
            case 421233556:
               this.close();
               return (boolean)(1);
            case 421233557:
               throw null;
            case 421233558:
               return (boolean)((int)-324855464L ^ true);
         }
      }
   }

   public boolean charTyped(CharInput input) {
      int var2 = -1806096608;
      var2 = cL.J(var2, -418153134);

      while (true) {
         switch (var2) {
            case -1925166449:
               mj.g(
                  -9675,
                  Double.longBitsToDouble(Long.parseUnsignedLong("2kl5i9kht2c0", 32) ^ -4710020212028700288L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2e12dqrifkha5", 32) ^ 1798147736587617605L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6jfbjm4d2pugm", 32) ^ 6223257464581454358L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7uh7o4lbkru6k", 32) ^ 9170727580495378644L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4v193h5l4e4f4", 32) ^ 1142827478545797604L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6aah4vcn8o4t2", 32) ^ 7289679608088892322L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("63ssi0759p810", 32) ^ 7058145577411584032L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2sjv5irvv9fk6", 32) ^ 7949950203941142150L)
               );
               as.K(
                  (boolean)((int)-1415505412L ^ true),
                  (boolean)(1),
                  (boolean)(1),
                  (boolean)((int)388957080L ^ true)
               );
               return this.o.charTyped(input.codepoint(), input.modifiers());
            case -1925166448:
            default:
               if (!this.o.isFocused()) {
                  var2 = Math.max(
                        (Math.max(973240573, -679345255) - (1397429476))
                           / (12),
                        637520088
                     )
                     ^ -1463844279;
               } else {
                  var2 = ((144060722) / 16 - 301164690 ^ 282873369)
                     + (-1896442374);
               }
               break;
            case -1925166447:
               this.o.focus();
               var2 = (144060722 / 16 - 301164690 ^ 282873369)
                  + -1896442374;
               break;
            case -1925166446:
               return this.o.charTyped(input.codepoint(), input.modifiers());
         }
      }
   }

}
