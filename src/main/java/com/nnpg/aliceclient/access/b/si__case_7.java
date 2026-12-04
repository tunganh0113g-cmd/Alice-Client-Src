package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.events.DoItemUseEvent;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.utils.SlotUtils;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class si extends Screen implements AliceOwnedScreen {
   private static final int a = 9;
   private static final int b = 18;
   private static final int c = 8;
   private static final int d = 22;
   private static final int e = 16;
   private static final int f = 178;
   private final Setting<Keybind> g;
   private final Screen h;
   private final List<ItemStack> i;
   private ItemStack j = ItemStack.EMPTY;
public si(Setting<Keybind> var1, ItemStack var2, Screen var3) {
      super(Text.literal("Bundle Contents"));
      this.g = var1;
      this.h = var3;
      this.i = a(var2);
   }

   private static List<ItemStack> a(ItemStack var0) {
      int var3 = (-430079886) * (687502789) ^ 517475424 ^ -1590630649;
      switch (var3) {
         case -15525155:
         default:
            BundleContentsComponent var1 = (BundleContentsComponent)var0.get(DataComponentTypes.BUNDLE_CONTENTS);
            if (var1 != null) {
               var3 = Math.max(
                     (Math.max(1348496936, -1605854232) ^ -392451010) * 304771141,
                     956935999
                  )
                  - (-774142252);
            } else {
               var3 = (1592332496 - (1438669676)) / (6) ^ -1828478467;
            }

            while (true) {
               switch (var3) {
                  case -1836750566:
                  default:
                     if (var1.isEmpty()) {
                        var3 = 1592332496;
                        var3 = P.o(var3, 1917340774);
                     } else {
                        var3 = -415551147 + 1996190103
                           ^ -1139149348
                           ^ 1890205228;
                     }
                     break;
                  case -1836750565:
                     return List.of();
                  case -1836750564:
                     ArrayList var2 = new ArrayList(var1.size());
                     var1.stream().map(ItemStack::copy).forEach(var2::add);
                     return List.copyOf(var2);
                  case -1836750563:
                     throw null;
               }
            }
         case -15525154:
            throw null;
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var14 = 730691963;
      var14 = P.n(var14, 431728255);
      int var6;
      int var7;
      int var8;
      int var9;
      switch (var14) {
         case -1757315254:
            qk.C(2);
            DoItemUseEvent.get();
         case -1757315255:
         default:
            int var5 = Math.max(
               1,
               (this.i.size() + (9) - (1)) / (9)
            );
            var6 = (38) + var5 * 18 + (16);
            var7 = (this.width - (178)) / 2;
            var8 = (this.height - var6) / (2);
            context.fill(var7, var8, var7 + (178), var8 + var6, -535818224);
            context.fill(var7, var8, var7 + (178), var8 + 2, -11141206);
            context.drawCenteredTextWithShadow(
               this.textRenderer,
               this.title,
               this.width / 2,
               var8 + 8,
               -1
            );
            this.j = ItemStack.EMPTY;
            var9 = var8 + (8) + (22);
            if (this.i.isEmpty()) {
               var14 = 1447180410;
               var14 = P.d(var14, -293343269);
            } else {
               var14 = 255910939 - (-336059717);
            }
      }

      label98:
      while (true) {
         ArrayList var10;
         switch (var14) {
            case 591970656:
               int var15 = 0;
               var14 = (
                     (-105818982 - (277606444)) * 800202161 + (1330067217)
                        ^ 1995271935
                  )
                  - -1736090224;

               label75:
               while (true) {
                  int var11;
                  int var12;
                  ItemStack var13;
                  switch (var14) {
                     case 428742222:
                        throw null;
                     case 428742223:
                        var11 = var7 + 8 + var15 % (9) * (18);
                        var12 = var9 + var15 / (9) * 18;
                        var13 = this.i.get(var15);
                        context.fill(
                           var11, var12, var11 + (18), var12 + 18, -7631989
                        );
                        context.fill(
                           var11 + 1,
                           var12 + (1),
                           var11 + (17),
                           var12 + (17),
                           -13158601
                        );
                        context.drawItem(var13, var11 + 1, var12 + 1);
                        context.drawStackOverlay(this.textRenderer, var13, var11 + 1, var12 + (1));
                        if (mouseX >= var11) {
                           var14 = (-558175136) / (5) / (10)
                              ^ -292991191
                              ^ 2001342916;
                        } else {
                           var14 = (Math.max(-1304371341, -1194158296) ^ -495557041)
                                 * (905145879)
                                 * -194234863
                              - 357488084;
                        }
                        break;
                     case 428742224:
                     default:
                        if (var15 >= this.i.size()) {
                           var14 = -1757294561 - (1956378341) + (1801127532)
                              ^ -1387782461;
                           continue label98;
                        }

                        var14 = -1997037200;
                        var14 = P.e(var14, -1650937710);
                        continue;
                  }

                  while (true) {
                     switch (var14) {
                        case 1721169533:
                           var15++;
                           var14 = -105818982;
                           var14 = P.j(var14, 967159019);
                           continue label75;
                        case 1721169534:
                           context.fill(
                              var11, var12, var11 + 18, var12 + (18), 1728053247
                           );
                           this.j = var13;
                           var14 = -1304371341;
                           var14 = P.i(var14, -986787212);
                           break;
                        case 1721169535:
                        default:
                           if (mouseX < var11 + (18)) {
                              var14 = 946877795 * (-724203461) ^ 1661014865;
                           } else {
                              var14 = -1304371341;
                              var14 = P.f(var14, -1629368564);
                           }
                           break;
                        case 1721169536:
                           if (mouseY >= var12) {
                              var14 = 1902839450;
                              var14 = P.g(var14, 316396379);
                           } else {
                              var14 = (Math.max(-1304371341, -1194158296) ^ -495557041)
                                    * 905145879
                                    * -194234863
                                 - 357488084;
                           }
                           break;
                        case 1721169537:
                           tp.a();
                           eH.L(10);
                        case 1721169538:
                           if (mouseY < var12 + 18) {
                              var14 = -685651228;
                              var14 = P.h(var14, 166491984);
                           } else {
                              var14 = (Math.max(-1304371341, -1194158296) ^ -495557041)
                                    * (905145879)
                                    * -194234863
                                 - 357488084;
                           }
                     }
                  }
               }
            case 591970657:
            default:
               context.drawCenteredTextWithShadow(
                  this.textRenderer,
                  Text.literal("Bundle is empty").formatted(Formatting.GRAY),
                  this.width / (2),
                  var9 + (5),
                  -5592406
               );
               var14 = (-1757294561) - 1956378341 + (1801127532) ^ -1387782461;
               continue;
            case 591970658:
               return;
            case 591970659:
               var10 = new ArrayList(Screen.getTooltipFromItem(this.client, this.j));
               if (this.j.getItem() instanceof BundleItem) {
                  var14 = 707539967 * 1189436737 + (1772391439);
               } else {
                  var14 = (-135530358 - -873267136) / (11)
                     ^ 1763917484;
               }
               break;
            case 591970660:
               return;
            case 591970661:
               context.drawCenteredTextWithShadow(
                  this.textRenderer,
                  Text.literal("Press " + this.g.get().toString() + " on a nested Bundle").formatted(Formatting.DARK_GRAY),
                  this.width / (2),
                  var8 + var6 - (16) + (3),
                  -8947849
               );
               super.render(context, mouseX, mouseY, deltaTicks);
               if (!this.j.isEmpty()) {
                  var14 = -940247788;
                  var14 = P.l(var14, -944093808);
               } else {
                  var14 = 144277372;
                  var14 = P.k(var14, -1665763158);
               }
               continue;
         }

         while (true) {
            switch (var14) {
               case 1792828109:
                  return;
               case 1792828110:
               default:
                  var10.add(Text.literal("Press " + this.g.get().toString() + " to open").formatted(Formatting.GRAY));
                  var14 = -135530358;
                  var14 = P.m(var14, -447545393);
                  break;
               case 1792828111:
                  context.drawTooltip(this.textRenderer, var10, mouseX, mouseY);
                  var14 = ((144277372) - 1189199599) * -1349090593
                     - (-1824627212)
                     + (1913705091);
                  continue label98;
            }
         }
      }
   }

   public boolean b() {
      int var1 = Math.max(
            (-2010581079 - -755916164) * -1658530203 * 1300622829,
            -785775354
         )
         - 2015837506;

      while (true) {
         switch (var1) {
            case -1643578777:
               return (boolean)(0);
            case -1643578776:
               this.client.setScreen(new si(this.g, this.j, this));
               return (boolean)(1);
            case -1643578775:
               gC.i(
                  3, (boolean)(1), -1, -1
               );
               return (boolean)((int)1777802944L ^ true);
            case -1643578774:
               if (this.client == null) {
                  var1 = 1443708165 * (1886306043) ^ 73560960;
               } else {
                  var1 = -801879150;
                  var1 = P.q(var1, -1530291947);
               }
               break;
            case -1643578773:
            default:
               if (this.j.getItem() instanceof BundleItem) {
                  var1 = -1698815999;
                  var1 = P.p(var1, -1955405861);
               } else {
                  var1 = 1443708165 * (1886306043) ^ 73560960;
               }
         }
      }
   }

   public void close() {
      int var1 = 1772121280;
      var1 = P.c(var1, 1297446972);

      while (true) {
         switch (var1) {
            case 1007188026:
               SlotUtils.pp$5e1649ef$survivalId(0);
               return;
            case 1007188027:
            default:
               if (this.client != null) {
                  var1 = Math.max(920813957 + -1776476684, 662296326) - (-344891703);
               } else {
                  var1 = -1040383858;
                  var1 = P.a(var1, -663490756);
               }
               break;
            case 1007188028:
               return;
            case 1007188029:
               this.client.setScreen(this.h);
               var1 = -1040383858;
               var1 = P.b(var1, -2079765166);
         }
      }
   }

   public boolean shouldPause() {
      return (boolean)(0);
   }

}
