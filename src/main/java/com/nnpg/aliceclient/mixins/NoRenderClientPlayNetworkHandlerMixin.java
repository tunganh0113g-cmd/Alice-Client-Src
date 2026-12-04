package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class NoRenderClientPlayNetworkHandlerMixin {
   @Inject(method = "onEntitySpawn(Lnet/minecraft/network/packet/s2c/play/EntitySpawnS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$dropSpawnPacket(EntitySpawnS2CPacket packet, CallbackInfo ci) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      if (module != null && packet != null && module.dropsSpawnPacket(packet.getEntityType())) {
         ci.cancel();
      }
   }
}
