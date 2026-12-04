package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.KeyEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.theme.GuiThemes;
import net.minecraft.client.MinecraftClient;

public final class tp {
public static void a() {
      int var1 = -724501928;
      var1 = mv.a(var1, 86341359);
      switch (var1) {
         case -1852921040:
            aX.m(
               (boolean)(0),
               14,
               (boolean)(0),
               2,
               -1,
               Double.longBitsToDouble(Long.parseUnsignedLong("f7hucu1520tho", 32) ^ -880509869719783880L),
               Double.longBitsToDouble(Long.parseUnsignedLong("85qe2eq1ld2df", 32) ^ -4820608111857989201L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f62o1026li8uh", 32) ^ -5545337414293576751L),
               Double.longBitsToDouble(Long.parseUnsignedLong("l1er4dj7b1j7", 32) ^ 3852226001374643815L),
               (boolean)(1)
            );
            dz.a();
            return;
         case -1852921039:
         default:
            MinecraftClient var0 = MinecraftClient.getInstance();
            if (var0 != null) {
               var1 = (1850220963) - -809485140 + -787079134 - -998244739;
            } else {
               var1 = (219610735 + (-259524044) ^ -1162081840) + (2063673315)
                  ^ 1765416907;
            }

            while (true) {
               switch (var1) {
                  case -1424095589:
                     nJ.a();
                     lo.w(1);
                     return;
                  case -1424095588:
                  default:
                     if (var0.currentScreen != null) {
                        var1 = ((219610735) + -259524044 ^ -1162081840)
                              + 2063673315
                           ^ 1765416907;
                     } else {
                        var1 = (-291905222 - -1304925620)
                              / (2)
                              / (3)
                           + -1592932319;
                     }
                     break;
                  case -1424095587:
                     return;
                  case -1424095586:
                     var0.setScreen(new dZ(Modules.get(), Commands.get(), GuiThemes.current()));
                     return;
               }
            }
      }
   }

   @AliceHandler(order = 0)
   private void b(KeyEvent var1) {
      int var4 = -140799498 * (795972451) / (2)
         ^ -840422899;

      while (true) {
         switch (var4) {
            case 456126491:
               iC.u(-5, 0);
               gn.o(0, true);
            case 456126493:
               return;
            case 456126492:
            default:
               if (var1.action != KeyAction.Press) {
                  var4 = -23617590;
                  var4 = mv.c(var4, 599681541);
               } else {
                  var4 = 562250749;
                  var4 = mv.b(var4, 328711895);
               }
               break;
            case 456126494:
               GuiSettings var2 = GuiSettings.get();
               if (!var2.palette.get()) {
                  var4 = (2075437270) / 13 + 803258544 + (2008250439);
               } else {
                  var4 = -1863676091;
                  var4 = mv.d(var4, 163711933);
               }

               while (true) {
                  switch (var4) {
                     case -1323809293:
                     default:
                        return;
                     case -1323809292:
                        if (!var2.paletteKey.get().matches((boolean)((int)-1378415623L ^ true), var1.key(), var1.modifiers())) {
                           var4 = -1939895166;
                           var4 = mv.f(var4, 935707017);
                        } else {
                           var4 = 267426999;
                           var4 = mv.e(var4, 1562334006);
                        }
                        break;
                     case -1323809291:
                        MinecraftClient var3 = MinecraftClient.getInstance();
                        if (var3 != null) {
                           var4 = -88376280;
                           var4 = mv.h(var4, -518502892);
                        } else {
                           var4 = -1642228453;
                           var4 = mv.g(var4, -1430541794);
                        }

                        while (true) {
                           switch (var4) {
                              case -598325399:
                              default:
                                 if (var3.currentScreen != null) {
                                    var4 = -1642228453;
                                    var4 = mv.j(var4, -1756190648);
                                 } else {
                                    var4 = -550753889;
                                    var4 = mv.i(var4, -911698373);
                                 }
                                 break;
                              case -598325398:
                                 tm.c(1);
                              case -598325397:
                                 a();
                                 var1.cancel();
                                 return;
                              case -598325396:
                                 return;
                           }
                        }
                     case -1323809290:
                        mD.a(Float.intBitsToFloat(1065353216));
                        return;
                     case -1323809289:
                        return;
                  }
               }
         }
      }
   }

}
