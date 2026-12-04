package com.nnpg.aliceclient.core.event.events;

public final class ResourcePacksReloadedEvent {
   private static final ResourcePacksReloadedEvent INSTANCE = new ResourcePacksReloadedEvent();

   private ResourcePacksReloadedEvent() {
   }

   public static ResourcePacksReloadedEvent get() {
      return INSTANCE;
   }
}
