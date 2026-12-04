package com.nnpg.aliceclient.core.event.events;

public final class RenderAfterWorldEvent {
   private static final RenderAfterWorldEvent INSTANCE = new RenderAfterWorldEvent();

   private RenderAfterWorldEvent() {
   }

   public static RenderAfterWorldEvent get() {
      return INSTANCE;
   }
}
