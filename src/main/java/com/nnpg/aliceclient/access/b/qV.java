package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.utils.ChatUtils;
import net.minecraft.client.MinecraftClient;

public final class qV {
   public static final qV INSTANCE = new qV();
   private final aK a = new aK();
private qV() {
   }

   @AliceHandler(order = 0)
   private void a(GameJoinedEvent var1) {
      this.a.a();
      this.c();
   }

   @AliceHandler(order = 1)
   private void b(TickEvent.Post var1) {
      int var2 = 1481882203;
      var2 = eY.f(var2, 1765777022);

      while (true) {
         switch (var2) {
            case 1491051037:
               this.c();
               return;
            case 1491051038:
            default:
               if (MinecraftClient.getInstance().world == null) {
                  var2 = -140155812 / (2) + -732512544
                     ^ 698769281
                     ^ -1588556625;
               } else {
                  var2 = 1941525555;
                  var2 = eY.e(var2, -697163090);
               }
               break;
            case 1491051039:
               return;
            case 1491051040:
               this.a.a();
               return;
         }
      }
   }

   private void c() {
      int var2 = -318263676;
      var2 = eY.d(var2, -1926605509);

      while (true) {
         switch (var2) {
            case -26017264:
               ai.y(4, 2, -1);
               var2 = 1093713218;
               var2 = eY.a(var2, -1817698622);
               break;
            case -26017263:
            default:
               lF var1 = rg.a();
               if (this.a.b(var1)) {
                  var2 = 501786453;
                  var2 = eY.c(var2, -1286903477);
               } else {
                  var2 = 251491704;
                  var2 = eY.b(var2, -709568847);
               }

               while (true) {
                  switch (var2) {
                     case 1955270060:
                        GuiSettings.SortMode.values();
                        hu.case 1955270059:
                     default:
                        ChatUtils.warning(rg.f(var1) + " Type .access for details.");
                        var2 = Math.max(
                              (996743057 - 106415072)
                                 * (816256049),
                              531940009
                           )
                           + (691614924);
                        break;
                     case 1955270061:
                        return;
                  }
               }
         }
      }
   }

}
