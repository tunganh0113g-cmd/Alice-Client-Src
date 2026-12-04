package com.nnpg.aliceclient.core.event;

import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;

public final class GameSession {
   private final EventBus bus;
   private boolean inGame;

   public GameSession(EventBus var1) {
      this.bus = var1;
   }

   public void joined() {
      if (this.inGame) {
         this.inGame = false;
         this.bus.post(GameLeftEvent.get());
      }

      this.inGame = true;
      this.bus.post(GameJoinedEvent.get());
   }

   public void left() {
      if (this.inGame) {
         this.inGame = false;
         this.bus.post(GameLeftEvent.get());
      }
   }

   public boolean inGame() {
      return this.inGame;
   }
}
