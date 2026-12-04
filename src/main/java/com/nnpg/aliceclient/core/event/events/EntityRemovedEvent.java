package com.nnpg.aliceclient.core.event.events;

import net.minecraft.entity.Entity;

public final class EntityRemovedEvent {
   private static final EntityRemovedEvent INSTANCE = new EntityRemovedEvent();
   public Entity entity;

   private EntityRemovedEvent() {
   }

   public static EntityRemovedEvent get(Entity var0) {
      INSTANCE.entity = var0;
      return INSTANCE;
   }
}
