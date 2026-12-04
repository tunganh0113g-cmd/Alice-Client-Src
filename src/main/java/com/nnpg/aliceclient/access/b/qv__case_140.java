package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.Widget;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

public final class qv<T> extends Widget {
   private final Supplier<List<T>> a;
   private final Function<T, ItemStack> b;
   private final Function<T, String> c;
   private final Runnable d;
public qv(Supplier<List<T>> var1, Function<T, ItemStack> var2, Function<T, String> var3, Runnable var4) {
      this.a = Objects.requireNonNull(var1, "chosen");
      this.b = Objects.requireNonNull(var2, "icon");
      this.c = Objects.requireNonNull(var3, "name");
      this.d = Objects.requireNonNull(var4, "open");
   }

   @Override
   public int preferredHeight(GuiTheme var1) {
      return Math.max(var1.rowHeight(), 18);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var6 = Math.max(-816613269 + 2108360906, -887764599) ^ 1583447689;

      while (true) {
         switch (var6) {
            case 312475578:
               this.d.run();
               return (boolean)((int)-1055119980L ^ true);
            case 312475579:
               if (!this.isHovered(var1, var3)) {
                  var6 = 283381236;
                  var6 = so.t(var6, 790423332);
               } else {
                  var6 = -1241297589;
                  var6 = so.s(var6, -1435868705);
               }
               break;
            case 312475580:
            default:
               if (var5 == 0) {
                  var6 = (1020147851 / 13 ^ 1977466404)
                        + 1842378004
                     ^ -841043388;
               } else {
                  var6 = 283381236;
                  var6 = so.r(var6, 550411575);
               }
               break;
            case 312475581:
               cg.g(
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("143piv7s5ldf6", 32) ^ 3314423899962914278L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("625o7bd4bhgoj", 32) ^ 2384382616359453459L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d36q6iiprhif8", 32) ^ 7956530771164449256L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("armaibc5q9c12", 32) ^ -7910200719508721630L)
               );
               var6 = 75995628 * 2110203157 * 1650748655 - 1775705183;
               break;
            case 312475582:
               return (boolean)((int)43103057L ^ true);
         }
      }
   }

   @Override
   public String tooltip(double var1, double var3) {
      int var8 = (
            Math.max(Math.max(800398092, -1202687413), -1469315484) ^ 629773480
         )
         - 183100967;
      switch (var8) {
         case -11359874:
            pq.v(Double.longBitsToDouble(Long.parseUnsignedLong("5mc98011nh7bo", 32) ^ -7266232542188495496L));
            as.B(-1, Float.intBitsToFloat(1073741824));
         case -11359875:
         default:
            List var5 = this.a.get();
            if (var5.isEmpty()) {
               var8 = ((2091834164) + (1151901021)) / (9) + (-924344354);
            } else {
               var8 = 967258679;
               var8 = so.u(var8, 165837411);
            }

            switch (var8) {
               case -1041147920:
                  ow.v(2, 0);
                  dq.l(
                     1,
                     2,
                     3,
                     -1,
                     Double.longBitsToDouble(Long.parseUnsignedLong("c8ulnsrljj8r0", 32) ^ -8908480810475478176L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("9l9v3l8pqlvou", 32) ^ -6532502414326825186L)
                  );
               case -1041147921:
               default:
                  return "Click to choose.";
               case -1041147919:
                  StringBuilder var6 = new StringBuilder();
                  int var7 = 0;
                  var8 = 1166122319;
                  var8 = so.v(var8, 873684288);

                  while (true) {
                     switch (var8) {
                        case 1280953641:
                           return var6.toString();
                        case 1280953642:
                           var6.append("\n... ").append(var5.size() - (12)).append(" more");
                           var8 = (1881471464) / 10
                              ^ 1875652388
                              ^ 681772999;
                           break;
                        case 1280953643:
                           if (var5.size() > (12)) {
                              var8 = Math.max(1117771417 / (15) ^ -12757814, 819881914)
                                 + (461071728);
                           } else {
                              var8 = 1881471464;
                              var8 = so.A(var8, 2007049434);
                           }
                           break;
                        case 1280953644:
                           if (var7 > 0) {
                              var8 = (-720722170) * 1195015373 / 3
                                 ^ 1522610091;
                           } else {
                              var8 = -395083072;
                              var8 = so.x(var8, -308002962);
                           }
                           break;
                        case 1280953646:
                           bi.B(
                              1,
                              2,
                              Double.longBitsToDouble(Long.parseUnsignedLong("8jm2er27dpq1a", 32) ^ -3926770708073617366L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("60bf8ej1dai40", 32) ^ 2318764971348281472L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("6d23cmi6kcr0u", 32) ^ 2776588692994026526L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("7tfd2pkh3hthv", 32) ^ 4520948602875999807L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("53dk9l0nosrf", 32) ^ 4430895852306592623L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("3p125uo93u8cr", 32) ^ -248746956241821285L)
                           );
                           bi.s(
                              12,
                              2,
                              Double.longBitsToDouble(Long.parseUnsignedLong("5q6g0a8pgcda", 32) ^ 4821332110551298474L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("94k25plsisuv1", 32) ^ -3292054578804130847L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("f3cc05dqo6ml7", 32) ^ -5650469233322927449L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("ajgrvob5p0rs7", 32) ^ 1599762767262281607L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("7omjgaitjbnag", 32) ^ 4324423576426241360L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("d0im03360in1p", 32) ^ -8049410171236426695L)
                           );
                        case 1280953645:
                           if (var7 < 12) {
                              var8 = (-1659788347 * 2126215287 + -1677908349)
                                    / 2
                                    * -1900732901
                                 ^ 2088231045;
                           } else {
                              var8 = -1608071950;
                              var8 = so.w(var8, 624840827);
                           }
                           break;
                        case 1280953647:
                           var6.append(this.c.apply((T)var5.get(var7)));
                           var7++;
                           var8 = 1166122319;
                           var8 = so.z(var8, 566709840);
                           break;
                        case 1280953648:
                        default:
                           if (var7 < var5.size()) {
                              var8 = (-977205304)
                                    - -885816610
                                    - 1143022542
                                    + 863481468
                                 ^ -1514290507;
                           } else {
                              var8 = (-1608071950) / 14 - (-1395815925);
                           }
                           break;
                        case 1280953649:
                           var6.append((char)(10));
                           var8 = -395083072;
                           var8 = so.y(var8, 365320634);
                     }
                  }
            }
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var16 = (-851978476 - 1449867920 ^ -1164178914) - -166464510;

      while (true) {
         switch (var16) {
            case -700669289:
               kN.o(2);
               fh.m(Double.longBitsToDouble(Long.parseUnsignedLong("ftjket30ujpc3", 32) ^ -4689778931616062077L));
               var16 = -1239010415;
               var16 = so.a(var16, 1516600019);
               break;
            case -700669288:
            default:
               int var5 = var4.controlRadius();
               GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var5, var4.surface());
               if (this.isHovered(var2, var3)) {
                  var16 = -1152762846;
                  var16 = so.c(var16, 501789102);
               } else {
                  var16 = (-640938749 + 1849128682) * (-307338217) - 129556639;
               }

               while (true) {
                  switch (var16) {
                     case -466186838:
                        cG.g();
                     case -466186837:
                     default:
                        GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var5, var4.rowHover());
                        var16 = (-640938749 + (1849128682)) * -307338217
                           - (129556639);
                        break;
                     case -466186836:
                        GuiDraw.roundedBorder(var1, this.x, this.y, this.width, this.height, var5, var4.border());
                        List var6 = this.a.get();
                        int var7 = this.y + (this.height - UiFont.lineHeight()) / (2) + (1);
                        if (var6.isEmpty()) {
                           var16 = 557842378;
                           var16 = so.e(var16, -1961128524);
                        } else {
                           var16 = 1110160655;
                           var16 = so.d(var16, 524135629);
                        }

                        switch (var16) {
                           case -2076727912:
                              throw null;
                           case -2076727911:
                           default:
                              UiFont.draw(
                                 var1, "None", this.x + 4, var7, var4.textMuted(), (boolean)(0)
                              );
                              return;
                           case -2076727910:
                              String var8 = Integer.toString(var6.size());
                              int var9 = UiFont.width(var8);
                              int var10 = this.width - var9 - (8);
                              int var11 = this.x + 2;
                              int var12 = this.y + (this.height - 16) / 2;
                              if (var6.size() == 1) {
                                 var16 = Math.max(1665720305, -585476068) - 2146743011;
                              } else {
                                 var16 = 222879054;
                                 var16 = so.f(var16, 872688430);
                              }

                              switch (var16) {
                                 case -481022706:
                                 default:
                                    ItemStack var17 = this.b.apply((T)var6.get(0));
                                    if (var17 != null) {
                                       var16 = -1722251860;
                                       var16 = so.g(var16, 1875841842);
                                    } else {
                                       var16 = Math.max(1967680861 / (8), 341455282)
                                             * (-277248149)
                                          ^ -215866595;
                                    }

                                    while (true) {
                                       switch (var16) {
                                          case 1311473786:
                                          default:
                                             if (!var17.isEmpty()) {
                                                var16 = -443926274;
                                                var16 = so.i(var16, -2041607313);
                                             } else {
                                                var16 = 1967680861;
                                                var16 = so.h(var16, -1292949678);
                                             }
                                             break;
                                          case 1311473787:
                                             String var18 = GuiDraw.ellipsize(
                                                this.c.apply((T)var6.get(0)),
                                                Math.max(0, this.x + this.width - var11 - 4)
                                             );
                                             UiFont.draw(var1, var18, var11, var7, var4.text(), (boolean)((int)622993594L ^ true));
                                             return;
                                          case 1311473788:
                                             var1.drawItem(var17, var11, var12);
                                             var11 += 18;
                                             var16 = 1967680861;
                                             var16 = so.j(var16, 1652048489);
                                             break;
                                          case 1311473789:
                                             ct.n(0, 100, 1);
                                             PathManagerFactory.backendName();
                                             var16 = Math.max(1875773380, 1559218842) ^ -673800361;
                                       }
                                    }
                                 case -481022705:
                                    ny.w(
                                       (boolean)(1),
                                       (boolean)((int)-267928798L ^ true),
                                       (boolean)(1),
                                       (boolean)(0),
                                       (boolean)(1),
                                       Float.intBitsToFloat(1065353216)
                                    );
                                 case -481022704:
                                    var1.enableScissor(
                                       this.x + (1),
                                       this.y + 1,
                                       this.x + this.width - (1),
                                       this.y + this.height - 1
                                    );
                                    Iterator var13 = var6.iterator();
                                    var16 = Math.max(362323871, -682178462) - (-1548469443);

                                    label113:
                                    while (true) {
                                       Object var14;
                                       switch (var16) {
                                          case 1910793311:
                                             var1.disableScissor();
                                             UiFont.draw(
                                                var1,
                                                var8,
                                                this.x + this.width - var9 - (4),
                                                var7,
                                                var4.textMuted(),
                                                (boolean)(0)
                                             );
                                             return;
                                          case 1910793312:
                                             eH.J(
                                                Long.parseUnsignedLong("7agkto1rm6nft", 32) ^ 8449489300862754303L,
                                                Long.parseUnsignedLong("daggtkimkcsfr", 32) ^ -3079866602049080837L
                                             );
                                             var16 = -1047864749;
                                             var16 = so.b(var16, -1179159437);
                                             continue;
                                          case 1910793313:
                                             var14 = var13.next();
                                             if (var11 + 16 > this.x + var10) {
                                                var16 = Math.max(
                                                      (-765536321) + 1961124766 ^ -1513185413,
                                                      229784766
                                                   )
                                                   + (1838850153);
                                             } else {
                                                var16 = (
                                                         Math.max(1953505322, -848426263)
                                                            - (506361872)
                                                            + -1575617468
                                                      )
                                                      * 285111425
                                                   ^ -1264273800;
                                             }
                                             break;
                                          case 1910793314:
                                          default:
                                             if (var13.hasNext()) {
                                                var16 = (1908267513 + -167105593)
                                                      / (8)
                                                      * (-505094669)
                                                   - (804659783);
                                             } else {
                                                var16 = 881615530;
                                                var16 = so.k(var16, -701736921);
                                             }
                                             continue;
                                       }

                                       while (true) {
                                          switch (var16) {
                                             case 2068634917:
                                                ar.k(Double.longBitsToDouble(Long.parseUnsignedLong("cv4hovcgt0q0m", 32) ^ 8098097731220826134L), 2.0);
                                                py.M(0, 0, -11631);
                                                var16 = (
                                                      Math.max(
                                                            -1595405577 / 5 * (-1273177131),
                                                            308100760
                                                         )
                                                         ^ 618096651
                                                   )
                                                   - 113322407;
                                                break;
                                             case 2068634918:
                                                ItemStack var15 = this.b.apply((T)var14);
                                                if (var15 != null) {
                                                   var16 = 311131126;
                                                   var16 = so.n(var16, -1886906208);
                                                } else {
                                                   var16 = -1782073013;
                                                   var16 = so.m(var16, 718095328);
                                                }

                                                while (true) {
                                                   switch (var16) {
                                                      case 1590485102:
                                                         var1.drawItem(var15, var11, var12);
                                                         var11 += 17;
                                                         var16 = (-1782073013) + (-912265400)
                                                            ^ -1359073379
                                                            ^ -1353357471;
                                                         break;
                                                      case 1590485103:
                                                         var16 = 362323871;
                                                         var16 = so.q(var16, -170432763);
                                                         continue label113;
                                                      case 1590485104:
                                                      default:
                                                         if (!var15.isEmpty()) {
                                                            var16 = -1707341445;
                                                            var16 = so.p(var16, -1511820377);
                                                         } else {
                                                            var16 = -1782073013;
                                                            var16 = so.o(var16, 808820044);
                                                         }
                                                         break;
                                                      case 1590485105:
                                                         throw null;
                                                   }
                                                }
                                             case 2068634919:
                                             default:
                                                var16 = 881615530;
                                                var16 = so.l(var16, 1872627235);
                                                continue label113;
                                          }
                                       }
                                    }
                              }
                        }
                  }
               }
         }
      }
   }

}
