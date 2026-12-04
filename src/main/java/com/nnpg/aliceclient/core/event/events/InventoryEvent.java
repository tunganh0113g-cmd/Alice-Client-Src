package com.nnpg.aliceclient.core.event.events;

import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;

public final class InventoryEvent {
   private static final InventoryEvent INSTANCE = new InventoryEvent();
   public InventoryS2CPacket packet;

   private InventoryEvent() {
   }

   public static InventoryEvent get(InventoryS2CPacket var0) {
      INSTANCE.packet = var0;
      return INSTANCE;
   }
}
