package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.NukerBridge;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.MouseClickEvent;
import com.nnpg.aliceclient.core.event.events.Render2DEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.gui.GuiDraw;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.UiFont;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.hud.HudDraw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;

public final class sm {
   private static final int a = 20;
   private static final int b = 6;
   private static final int c = 4;
   private static final int d = 6;
   private static final int e = 54;
   private List<tK> f = List.o@AliceHandler(order = 0)
   private void a(Render2DEvent var1) {
      int var15 = Math.max(-506229801 / (5), -805157598)
         + (-1151370406);

      List var10000;
      label73:
      while (true) {
         switch (var15) {
            case -1252616369:
               rj.i(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1065353216),
                  5,
                  Float.intBitsToFloat(1065353216),
                  255
               );
               HudDraw.inset(-1, -1, 2);
               var15 = 1963832675 - 1198101958 ^ -1391004972;
               break;
            case -1252616368:
               var10000 = pt.a();
               var15 = 1382413400;
               var15 = pT.a(var15, 475132179);
               break label73;
            case -1252616367:
               var10000 = List.ovar15 = 1382413400 ^ -99779084 ^ -1314530894 ^ 1663113505;
               break label73;
            case -1252616366:
            default:
               if (GuiSettings.get().dock.get()) {
                  var15 = Math.max((839386088) * (327681043), 1502354748)
                     - (-1539996180);
               } else {
                  var15 = ((1537815073) * 1447437117 + (-1252834201))
                        * 2050255379
                     - 1715305986
                     - (-406072647);
               }
         }
      }

      switch (var15) {
         case 2062305599:
         default:
            List var2 = var10000;
            if (var2.isEmpty()) {
               var15 = -1790806783;
               var15 = pT.c(var15, -794180734);
            } else {
               var15 = -1359759247;
               var15 = pT.b(var15, -313633299);
            }

            switch (var15) {
               case 1287195916:
               default:
                  this.f = List.oreturn;
               case 1287195917:
                  throw null;
               case 1287195918:
                  mx var3 = new mx();
                  ArrayList var4 = new ArrayList(var2.size());
                  Iterator var5 = var2.iterator();
                  var15 = 497049046;
                  var15 = pT.d(var15, -1217215572);

                  while (true) {
                     switch (var15) {
                        case 1439465134:
                        default:
                           if (var5.hasNext()) {
                              var15 = (-127007937) / 6 - -1460633125;
                           } else {
                              var15 = -117599378;
                              var15 = pT.e(var15, -1298600663);
                           }
                           break;
                        case 1439465135:
                           return;
                        case 1439465136:
                           Module var17 = (Module)var5.next();
                           var4.add(var17.title);
                           var15 = 497049046;
                           var15 = pT.f(var15, -1302142180);
                           break;
                        case 1439465137:
                           int var16 = var1.screenWidth - 12;
                           hN var6 = do.a(var4, UiFont::width, var16);
                           int var7 = (var1.screenWidth - var6.f()) / 2;
                           int var8 = var1.screenHeight - (54) - 20;
                           ArrayList var9 = new ArrayList(var6.a().size());
                           c(var1.drawContext, var3, var7, var8, var6.f());
                           Iterator var10 = var6.a().iterator();
                           var15 = Math.max(
                                 (Math.max(-1175104771, 770552443) - 1797582894)
                                    / 15,
                                 894390376
                              )
                              - (241548306);

                           while (true) {
                              switch (var15) {
                                 case 652842066:
                                    if (var6.c() != null) {
                                       var15 = (366682731) / 15 ^ 664573471;
                                       continue;
                                    }

                                    var15 = -1799808684;
                                    var15 = pT.j(var15, 1058065646);
                                    break;
                                 case 652842067:
                                    kh var11 = (kh)var10.next();
                                    Module var12 = (Module)var2.get(var11.a());
                                    int var13 = var7 + var11.c();
                                    int var14 = var13 + var11.d();
                                    d(var1.drawContext, var3, var13, var8, var14, var11.b(), var12.isActive());
                                    var9.add(new tK(var12.attachmentReference(), var13, var8, var14, var8 + 20));
                                    var15 = -1175104771;
                                    var15 = pT.i(var15, -332894591);
                                    continue;
                                 case 652842068:
                                    int var18 = var7 + var6.d();
                                    d(var1.drawContext, var3, var18, var8, var18 + var6.e(), var6.c(), (boolean)(0));
                                    var15 = -1799808684;
                                    var15 = pT.k(var15, 425344355);
                                    break;
                                 case 652842069:
                                    td.a();
                                    return;
                                 case 652842070:
                                 default:
                                    if (var10.hasNext()) {
                                       var15 = -447133600;
                                       var15 = pT.h(var15, -1407047972);
                                    } else {
                                       var15 = -575650134;
                                       var15 = pT.g(var15, -1130307588);
                                    }
                                    continue;
                              }

                              switch (var15) {
                                 case -220324481:
                                    cR.a();
                                    return;
                                 case -220324480:
                                 default:
                                    this.f = List.copyOf(var9);
                                    return;
                              }
                           }
                     }
                  }
            }
         case 2062305600:
            ey.o(
               -1,
               0,
               0,
               1000,
               -8,
               Float.intBitsToFloat(1120403456)
            );
            ul.e(1, 16, 1);
      }
   }

   @AliceHandler(order = 1)
   private void b(MouseClickEvent var1) {
      int var9 = (-17903606 * (742440591) + -1606286735 ^ -2078790775)
         - (1036289083);

      label89:
      while (true) {
         switch (var9) {
            case 1188236109:
               return;
            case 1188236110:
               break label89;
            case 1188236111:
               double var2 = var1.click.x();
               double var4 = var1.click.y();
               Iterator var6 = this.f.iterator();
               var9 = (1499417966 / 16 ^ -1408284456)
                  + 1292996836
                  + (-1433848585);

               label87:
               while (true) {
                  tK var7;
                  switch (var9) {
                     case -1590328857:
                        return;
                     case -1590328856:
                        var7 = (tK)var6.next();
                        if (var2 >= var7.b()) {
                           var9 = (-1242167566) * (1854498163) + (1807179581)
                              ^ -135326342
                              ^ -931089707
                              ^ -1951033640;
                        } else {
                           var9 = -1644872395;
                           var9 = pT.z(var9, -394522547);
                        }
                        break;
                     case -1590328855:
                     default:
                        if (var6.hasNext()) {
                           var9 = -38152753
                              - (1144070513)
                              + (-1360503916)
                              - (-952398326);
                        } else {
                           var9 = 1577492304 ^ -1378642816 ^ 1390447159;
                        }
                        continue;
                     case -1590328854:
                        throw null;
                  }

                  while (true) {
                     switch (var9) {
                        case 1503774337:
                           if (var4 < var7.e()) {
                              var9 = (691103392) - (1381368298) + (-2100928051);
                           } else {
                              var9 = (-1644872395) + (1201388062) ^ -1137626671;
                           }
                           break;
                        case 1503774338:
                           var9 = 1499417966;
                           var9 = pT.B(var9, -697903462);
                           continue label87;
                        case 1503774339:
                           Module var8 = var7.a().get();
                           if (var8 == null) {
                              var9 = -1410538476 * (-141563987) * 525893115
                                 - 1115397359;
                           } else {
                              var9 = (1260783204 - (-847629219)) * (-41910363)
                                    - 1216246935
                                 ^ -1039460976;
                           }

                           while (true) {
                              switch (var9) {
                                 case 553285499:
                                    ai.d(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("eosnq0212bu50", 32) ^ 6017646932210874528L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("8miik5mr53svn", 32) ^ -5423930245905255433L),
                                       6,
                                       3,
                                       11,
                                       3,
                                       1,
                                       0
                                    );
                                    var9 = 1903242323 / (7) * (457233917)
                                          - (-69025583)
                                          - 1390709235
                                       ^ -561698053;
                                    break;
                                 case 553285500:
                                    var8.toggle();
                                    var1.cancel();
                                    return;
                                 case 553285501:
                                 default:
                                    return;
                              }
                           }
                        case 1503774340:
                        default:
                           if (var2 < var7.d()) {
                              var9 = -1197297279;
                              var9 = pT.A(var9, 1133286815);
                           } else {
                              var9 = -1644872395 + (1201388062) ^ -1137626671;
                           }
                           break;
                        case 1503774341:
                           break label89;
                        case 1503774342:
                           if (var4 >= var7.c()) {
                              var9 = (390568689) + 1608335784 - (765616841)
                                 ^ 270778193;
                           } else {
                              var9 = -1644872395 + 1201388062 ^ -1137626671;
                           }
                     }
                  }
               }
            case 1188236112:
               if (var1.button() != 0) {
                  var9 = 1686145633;
                  var9 = pT.w(var9, 1805654100);
               } else {
                  var9 = Math.max((-739923386) + -261357164, 2058809603)
                        / (2)
                     + (158831313);
               }
               break;
            case 1188236113:
               return;
            case 1188236114:
               if (!(MinecraftClient.getInstance().currentScreen instanceof ChatScreen)) {
                  var9 = 1282554691;
                  var9 = pT.y(var9, 1885097749);
               } else {
                  var9 = 1668250559;
                  var9 = pT.x(var9, -307384977);
               }
               break;
            case 1188236115:
            default:
               if (var1.action == KeyAction.Press) {
                  var9 = (-1349747185 * (-1828054077) ^ -1277125428) + -1513225041;
               } else {
                  var9 = 1686145633;
                  var9 = pT.v(var9, 1725382820);
               }
         }
      }

      NukerBridge.keepsBreaking();
      jI.g(
         -1,
         8,
         10,
         2,
         8,
         0
      );
   }

   private static void c(DrawContext var0, GuiTheme var1, int var2, int var3, int var4) {
      int var5 = 28;
      int var6 = var4 + 12;
      int var7 = var2 - (6);
      int var8 = var3 - (4);
      int var9 = var1.radius();
      GuiDraw.roundedRect(var0, var7, var8, var6, var5, var9, GuiDraw.fade(var1.windowBackground(), Float.intBitsToFloat(1062836634)));
      GuiDraw.roundedBorder(var0, var7, var8, var6, var5, var9, var1.border());
   }

   private static void d(DrawContext var0, GuiTheme var1, int var2, int var3, int var4, String var5, boolean var6) {
      int var12 = 1040028882;
      var12 = pT.u(var12, 1874905503);

      while (true) {
         switch (var12) {
            case 569314038:
            default:
               int var7 = var4 - var2;
               int var8 = var1.controlRadius();
               int var10004 = 20;
               if (var6) {
                  var12 = 1386978901;
                  var12 = pT.n(var12, 1925540546);
               } else {
                  var12 = (
                           Math.max(2023000650, -1123951337) * (-158042523)
                              - (-285245442)
                        )
                        * 47168809
                     - (609045479);
               }

               int var10006;
               label55:
               while (true) {
                  switch (var12) {
                     case 1861485420:
                     default:
                        var10006 = GuiDraw.mix(var1.surface(), var1.text(), Float.intBitsToFloat(1034147594));
                        var12 = (-807966054) - (-308244879) - -882413028;
                        break label55;
                     case 1861485421:
                        var10006 = var1.surface();
                        var12 = -807966054 - (-308244879) - (-882413028);
                        break label55;
                     case 1861485422:
                        pI.c(
                           -2,
                           0,
                           (boolean)(1),
                           (boolean)((int)1245973433L ^ true),
                           0
                        );
                        sZ.L();
                        var12 = 729696598;
                        var12 = pT.l(var12, -1186753686);
                  }
               }

               label45:
               switch (var12) {
                  case 382691853:
                  default:
                     GuiDraw.roundedRect(var0, var2, var3, var7, var10004, var8, var10006);
                     int var9 = var2 + (var7 - UiFont.width(var5)) / (2);
                     int var10 = var3 + (20 - UiFont.lineHeight()) / (2);
                     if (var6) {
                        var12 = -1943553205;
                        var12 = pT.p(var12, 1051213791);
                     } else {
                        var12 = -1605239060;
                        var12 = pT.o(var12, -650861445);
                     }

                     switch (var12) {
                        case -1795384431:
                        default:
                           var10004 = var1.text();
                           var12 = 909327546;
                           var12 = pT.q(var12, 966542914);
                           break;
                        case -1795384430:
                           iQ.o(
                              (boolean)(1),
                              2,
                              (boolean)(0),
                              1,
                              31
                           );
                        case -1795384429:
                           var10004 = var1.textMuted();
                           var12 = 909327546;
                           var12 = pT.r(var12, 2099169156);
                     }

                     switch (var12) {
                        case -136927323:
                        default:
                           UiFont.draw(var0, var5, var9, var10, var10004, (boolean)((int)297960974L ^ true));
                           if (var6) {
                              var12 = ((-1964462181) + (-625471186)) * (1575716035)
                                    - 1407248679
                                    + (876283352)
                                 ^ 1304393611;
                           } else {
                              var12 = 1685446176;
                              var12 = pT.s(var12, 572668464);
                           }
                           break label45;
                        case -136927322:
                           dt.q();
                           return;
                     }
                  case 382691854:
                     ow.h(
                        0,
                        -1,
                        (boolean)((int)-227726739L ^ true),
                        (boolean)(0)
                     );
                     oy.l(Float.intBitsToFloat(1065353216), -1, -1);
                     return;
               }

               while (true) {
                  switch (var12) {
                     case 1728638535:
                     default:
                        int var11 = Math.min(10, var7 - 6);
                        GuiDraw.roundedRect(
                           var0,
                           var2 + (var7 - var11) / (2),
                           var3 + 20 - (3),
                           var11,
                           2,
                           1,
                           var1.accent()
                        );
                        var12 = 1685446176;
                        var12 = pT.t(var12, 1506585216);
                        break;
                     case 1728638536:
                        oh.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("eq577ubqn5lfk", 32) ^ 5977657636113536500L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bvvmi9dmr6cff", 32) ^ -331728548580881L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4s8cmtmrlj6is", 32) ^ 8201502344145902172L)
                        );
                        hW.l(100, 2, 100, 1);
                        var12 = -1026378996;
                        var12 = pT.m(var12, 460666899);
                        break;
                     case 1728638537:
                        return;
                  }
               }
            case 569314039:
               Keybind.fromButton(0);
               lZ.k(
                  -1,
                  12,
                  12,
                  10,
                  2,
                  64,
                  10,
                  11286,
                  1000
               );
               var12 = (77394514) / 4
                  - (1017776316)
                  + 1593493682
                  + (1797893245)
                  + -953853945;
         }
      }
   }

}
