package com.nnpg.aliceclient.mixins.builtin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerEntity.class)
public interface FlightClientPlayerEntityAccessorMixin {
   @Accessor("ticksSinceLastPositionPacketSent")
   void aliceclient$setTicksSinceLastPositionPacketSent(int var1);
}
