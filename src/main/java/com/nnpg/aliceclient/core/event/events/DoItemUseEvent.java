package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;

public final class DoItemUseEvent extends Cancellable {
   private static final DoItemUseEvent INSTANCE = new DoItemUseEvent();

   private DoItemUseEvent() {
   }

   public static DoItemUseEvent get() {
      return INSTANCE;
   }
}
