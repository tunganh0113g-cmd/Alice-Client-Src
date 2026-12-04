package com.nnpg.aliceclient.core.event.events;

import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;

public final class PlayerMoveEvent {
   private static final PlayerMoveEvent INSTANCE = new PlayerMoveEvent();
   public MovementType type;
   public Vec3d movement;

   private PlayerMoveEvent() {
   }

   public static PlayerMoveEvent get(MovementType var0, Vec3d var1) {
      INSTANCE.type = var0;
      INSTANCE.movement = var1;
      return INSTANCE;
   }
}
