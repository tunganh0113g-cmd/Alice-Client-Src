package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;

public final class DoAttackEvent extends Cancellable {
   private static final DoAttackEvent INSTANCE = new DoAttackEvent();

   private DoAttackEvent() {
   }

   public static DoAttackEvent get() {
      return INSTANCE;
   }
}
