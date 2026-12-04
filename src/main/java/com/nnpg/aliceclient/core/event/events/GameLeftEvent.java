package com.nnpg.aliceclient.core.event.events;

public final class GameLeftEvent {
   private static final GameLeftEvent INSTANCE = new GameLeftEvent();

   private GameLeftEvent() {
   }

   public static GameLeftEvent get() {
      return INSTANCE;
   }
}
