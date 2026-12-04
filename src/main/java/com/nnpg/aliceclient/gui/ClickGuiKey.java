package com.nnpg.aliceclient.gui;

import com.nnpg.aliceclient.access.b.bO;
import com.nnpg.aliceclient.access.b.kA;
import com.nnpg.aliceclient.access.b.kb;
import com.nnpg.aliceclient.access.b.mx;
import com.nnpg.aliceclient.access.b.nD;
import com.nnpg.aliceclient.access.b.nM;
import com.nnpg.aliceclient.access.b.og;
import com.nnpg.aliceclient.access.b.sG;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.KeyEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.module.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

public final class ClickGuiKey {
   public static void open() {
      MinecraftClient.getInstance().setScreen(createScreen());
   }

   public static Screen createScreen() {
      Modules var0 = Modules.get();

      return switch ((GuiSettings.Theme)GuiSettings.get().theme.get()) {
         case Sidebar -> new nM(var0, new mx());
         case Classic -> new kA(var0, new nD());
         case Sketch -> new kb(var0, new sG());
         case Frost -> new bO(var0, new og());
      };
   }

   @AliceHandler(order = 0)
   private void onKey(KeyEvent var1) {
      if (var1.action == KeyAction.Press && var1.key() == 344) {
         if (MinecraftClient.getInstance().currentScreen == null) {
            open();
            var1.cancel();
         }
      }
   }
}
