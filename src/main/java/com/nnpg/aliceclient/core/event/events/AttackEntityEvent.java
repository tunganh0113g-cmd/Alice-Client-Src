package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import net.minecraft.entity.Entity;

public final class AttackEntityEvent extends Cancellable {
   private static final AttackEntityEvent INSTANCE = new AttackEntityEvent();
   public Entity entity;

   private AttackEntityEvent() {
   }

   public static AttackEntityEvent get(Entity var0) {
      INSTANCE.entity = var0;
      return INSTANCE;
   }
}
