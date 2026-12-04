package com.nnpg.aliceclient.access.b;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;

public interface tX {
   boolean isActive();

   boolean defersAttack(PlayerEntity var1);

   boolean isTransientLook(Packet<?> var1);

   boolean crystalBaseDestination();

   double crystalBaseRange();
}
