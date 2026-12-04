package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import net.minecraft.client.gui.screen.Screen;

public final class OpenScreenEvent extends Cancellable {
   private static final OpenScreenEvent INSTANCE = new OpenScreenEvent();
   public Screen screen;

   private OpenScreenEvent() {
   }

   public static OpenScreenEvent get(Screen var0) {
      INSTANCE.screen = var0;
      return INSTANCE;
   }
}
