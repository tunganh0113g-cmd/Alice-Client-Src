package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SpawnerOrderAckBridge;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class SpawnerOrderNetworkHandlerMixin {
   @Inject(method = "onCloseScreen", at = @At("TAIL"))
   private void aliceclient$spawnerOrderClosed(CloseScreenS2CPacket packet, CallbackInfo info) {
      SpawnerOrderAckBridge.closed((ClientPlayNetworkHandler)this, packet);
   }
}
