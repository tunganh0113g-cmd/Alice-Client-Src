package com.nnpg.aliceclient.core.event.events;

public final class PlayerTickMovementEvent {
   private static final PlayerTickMovementEvent INSTANCE = new PlayerTickMovementEvent();

   private PlayerTickMovementEvent() {
   }

   public static PlayerTickMovementEvent get() {
      return INSTANCE;
   }
}
