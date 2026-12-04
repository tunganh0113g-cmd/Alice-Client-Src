package com.nnpg.aliceclient.mixins.builtin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerEntity.class)
public interface NukerPlayerAnglesMixin {
   @Accessor("lastYawClient")
   float aliceclient$nukerLastSentYaw();

   @Accessor("lastPitchClient")
   float aliceclient$nukerLastSentPitch();
}
