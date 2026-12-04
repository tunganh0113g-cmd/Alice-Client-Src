package com.nnpg.aliceclient.core.event.events;

import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;

public final class ContainerSlotUpdateEvent {
   private static final ContainerSlotUpdateEvent INSTANCE = new ContainerSlotUpdateEvent();
   public ScreenHandlerSlotUpdateS2CPacket packet;

   private ContainerSlotUpdateEvent() {
   }

   public static ContainerSlotUpdateEvent get(ScreenHandlerSlotUpdateS2CPacket var0) {
      INSTANCE.packet = var0;
      return INSTANCE;
   }
}
