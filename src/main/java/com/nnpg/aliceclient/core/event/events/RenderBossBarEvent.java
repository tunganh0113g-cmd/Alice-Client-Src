package com.nnpg.aliceclient.core.event.events;

import java.util.Iterator;
import net.minecraft.client.gui.hud.ClientBossBar;

public final class RenderBossBarEvent {
   private RenderBossBarEvent() {
   }

   public static final class BossIterator {
      private static final RenderBossBarEvent.BossIterator INSTANCE = new RenderBossBarEvent.BossIterator();
      public Iterator<ClientBossBar> iterator;

      private BossIterator() {
      }

      public static RenderBossBarEvent.BossIterator get(Iterator<ClientBossBar> var0) {
         INSTANCE.iterator = var0;
         return INSTANCE;
      }
   }
}
