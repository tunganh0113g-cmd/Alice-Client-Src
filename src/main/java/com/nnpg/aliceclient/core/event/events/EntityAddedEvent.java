package com.nnpg.aliceclient.core.event.events;

import net.minecraft.entity.Entity;

public final class EntityAddedEvent {
   private static final EntityAddedEvent INSTANCE = new EntityAddedEvent();
   public Entity entity;

   private EntityAddedEvent() {
   }

   public static EntityAddedEvent get(Entity var0) {
      INSTANCE.entity = var0;
      return INSTANCE;
   }
}
