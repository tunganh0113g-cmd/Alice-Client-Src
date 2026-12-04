package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.gui.widgets.Widget;
import com.nnpg.aliceclient.hud.HudDraw;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public final class pE extends Widget {
   private static final float a = 0.07F;
   private final Supplier<String> b;
   private final Runnable c;
   private final nZ d = new nZ(Float.intBitsToFloat(1096810496));
public pE(Supplier<String> var1, Runnable var2) {
      this.b = Objects.requireNonNull(var1, "label");
      this.c = Objects.requireNonNull(var2, "onPress");
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, GuiTheme var4) {
      int var15 = -2105024522;
      var15 = oE.m(var15, -959841312);

      while (true) {
         switch (var15) {
            case -1832576550:
            default:
               boolean var5 = this.isHovered(var2, var3);
               nZ var10000 = this.d;
               if (var5) {
                  var15 = 1960600341;
                  var15 = oE.b(var15, 2129563904);
               } else {
                  var15 = -1591101729;
                  var15 = oE.a(var15, -427177926);
               }

               float var10001;
               switch (var15) {
                  case -419489968:
                     throw null;
                  case -419489967:
                  default:
                     var10001 = Float.intBitsToFloat(1065353216);
                     var15 = 127076486;
                     var15 = oE.c(var15, 432559668);
                     break;
                  case -419489966:
                     var10001 = Float.intBitsToFloat(0);
                     var15 = 127076486;
                     var15 = oE.d(var15, -340431769);
               }

               float var6;
               switch (var15) {
                  case 52706035:
                     sY.f(Long.parseUnsignedLong("urtf3bqo7u8a", 32) ^ 1112300163306879238L);
                     jn.v(
                        Long.parseUnsignedLong("a3neg4vfd6nji", 32) ^ -6783036594089402760L,
                        Long.parseUnsignedLong("6j9ffeo4s39ss", 32) ^ 7612754035388557212L,
                        Long.parseUnsignedLong("e5uavv8n5sdvi", 32) ^ -2091535023812495367L,
                        Long.parseUnsignedLong("o0fii2scghta", 32) ^ 865239306821191585L
                     );
                  case 52706034:
                  default:
                     var6 = var10000.a(var10001);
                     if (var5) {
                        var15 = -1572227541;
                        var15 = oE.e(var15, -968574208);
                     } else {
                        var15 = ((-1684320510) / (7) ^ 1781869320)
                           + (-1083443651)
                           - (682745429);
                     }
               }

               label98:
               while (true) {
                  switch (var15) {
                     case 844589554:
                        var37 = 1;
                        var15 = -686304256;
                        var15 = oE.f(var15, 768009789);
                        break label98;
                     case 844589555:
                        GuiDraw.fade(-1, Float.intBitsToFloat(-1082130432));
                        rR.e(Double.longBitsToDouble(Long.parseUnsignedLong("bq374kt2fns5l", 32) ^ -206914175791009611L));
                     case 844589553:
                        var37 = 0;
                        var15 = -686304256;
                        var15 = oE.g(var15, 1493198675);
                        break label98;
                     case 844589556:
                     default:
                        if (GLFW.glfwGetMouseButton(MinecraftClient.getInstance().getWindow().getHandle(), 0)
                           == (1)) {
                           var15 = 1890604898 * (1112000129)
                              + (-2051566192);
                        } else {
                           var15 = ((-1684320510) / 7 ^ 1781869320)
                              + -1083443651
                              - 682745429;
                        }
                  }
               }

               int var7;
               int var8;
               int var9;
               switch (var15) {
                  case 279960542:
                     oX.m(
                        (boolean)((int)-486883569L ^ true),
                        (boolean)(0),
                        (boolean)((int)938795975L ^ true),
                        (boolean)(0)
                     );
                     ka.values();
                     return;
                  case 279960543:
                  default:
                     var7 = var37;
                     var8 = var4.controlRadius();
                     var9 = GuiDraw.mix(var4.surface(), var4.text(), Float.intBitsToFloat(1032805417) * var6);
                     if (var7 != 0) {
                        var15 = Math.max(1768324289, 1441444302) / 11 * -2028237665
                           ^ 1253869420;
                     } else {
                        var15 = -603974289;
                        var15 = oE.h(var15, 100879357);
                     }
               }

               while (true) {
                  switch (var15) {
                     case 1467704802:
                        throw null;
                     case 1467704803:
                     default:
                        var9 = GuiDraw.mix(var4.surface(), var4.windowBackground(), Float.intBitsToFloat(1056964608));
                        var15 = -603974289;
                        var15 = oE.i(var15, 82405479);
                        break;
                     case 1467704804:
                        GuiDraw.roundedRect(var1, this.x, this.y, this.width, this.height, var8, var9);
                        int var10 = GuiDraw.mix(var4.border(), var4.accent(), Float.intBitsToFloat(1056964608) * var6);
                        if (var7 != 0) {
                           var15 = ((-1538946003) + -832817153 + 1753957624)
                                 * 2036336697
                              + 1503127598;
                        } else {
                           var15 = Math.max(248383115, -939403958)
                              - -1156907478
                              + -1398470448;
                        }

                        int var10006;
                        switch (var15) {
                           case 6820145:
                              var10006 = var10;
                              var15 = ((1450248135) - 370341076) / 2 ^ 653003986;
                              break;
                           case 6820147:
                              oX.d(
                                 (boolean)((int)-1671987023L ^ true),
                                 (boolean)((int)508762492L ^ true),
                                 (boolean)(0),
                                 (boolean)((int)-1718057197L ^ true)
                              );
                           case 6820146:
                           default:
                              var10006 = var4.accent();
                              var15 = (1450248135 - 370341076) / 2
                                 ^ 653003986;
                        }

                        while (true) {
                           switch (var15) {
                              case 113444267:
                              default:
                                 GuiDraw.roundedBorder(var1, this.x, this.y, this.width, this.height, var8, var10006);
                                 String var11 = this.b.get();
                                 if (var11 != null) {
                                    var15 = 82674827;
                                    var15 = oE.k(var15, -1369688028);
                                 } else {
                                    var15 = 1319585205;
                                    var15 = oE.j(var15, 1655846185);
                                 }

                                 while (true) {
                                    switch (var15) {
                                       case -1587249089:
                                       default:
                                          break;
                                       case -1587249088:
                                          HudDraw.inset(2, -1, 2);
                                          break;
                                       case -1587249087:
                                          return;
                                       case -1587249086:
                                          String var12 = GuiDraw.ellipsize(
                                             var11, Math.max(0, this.width - 6)
                                          );
                                          int var13 = this.x + (this.width - UiFont.width(var12)) / (2);
                                          int var14 = this.y
                                             + (this.height - UiFont.lineHeight()) / (2)
                                             + 1;
                                          UiFont.draw(var1, var12, var13, var14, var4.text(), (boolean)((int)-1910433663L ^ true));
                                          return;
                                    }

                                    if (var11.isEmpty()) {
                                       var15 = 1319585205;
                                       var15 = oE.l(var15, -2110736505);
                                    } else {
                                       var15 = Math.max(1962623366 ^ -1185296671, -1023708952)
                                          - (742264613);
                                    }
                                 }
                              case 113444268:
                                 oU.e(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("eujj9qjtcuoc7", 32) ^ -3405167904783638137L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("525n8vdd1ssc1", 32) ^ 5843113732806177153L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("ae1kkkl5eitd5", 32) ^ -1799587563440605787L),
                                    -0.5
                                 );
                                 cJ.values();
                                 var15 = Math.max(1914245628, 214259315) + (1915660678);
                           }
                        }
                  }
               }
            case -1832576549:
               uJ.t(
                  Double.longBitsToDouble(Long.parseUnsignedLong("42pui307pqsgp", 32) ^ 9121990571045253657L),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ariutuefut3s2", 32) ^ -5923396846445752446L),
                  Float.intBitsToFloat(0),
                  (boolean)((int)1520824989L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("d391vo9m0e9mj", 32) ^ -7958916337201895725L)
               );
               var15 = ((-2118152636 + (-1644293184)) / 14 ^ -874550163)
                     * 1136853177
                  ^ 1293482968;
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var6 = Math.max((-1762523716) + (3289415) - (-157852420), -1550174075)
         ^ -261822842;

      while (true) {
         switch (var6) {
            case 1409211907:
            default:
               if (var5 == 0) {
                  var6 = 1892608629 ^ -1795008688 ^ -1238211808;
               } else {
                  var6 = -549577135;
                  var6 = oE.n(var6, -738937614);
               }
               break;
            case 1409211908:
               throw null;
            case 1409211909:
               if (!this.isHovered(var1, var3)) {
                  var6 = -549577135;
                  var6 = oE.o(var6, -441956267);
               } else {
                  var6 = (-1409768781) / 12 ^ -1425949469;
               }
               break;
            case 1409211910:
               this.c.run();
               return (boolean)((int)956018883L ^ true);
            case 1409211911:
               return (boolean)((int)1493415389L ^ true);
         }
      }
   }

}
