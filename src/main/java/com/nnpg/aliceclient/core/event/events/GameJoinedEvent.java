package com.nnpg.aliceclient.core.event.events;

public final class GameJoinedEvent {
   private static final GameJoinedEvent INSTANCE = new GameJoinedEvent();

   private GameJoinedEvent() {
   }

   public static GameJoinedEvent get() {
      return INSTANCE;
   }
}
