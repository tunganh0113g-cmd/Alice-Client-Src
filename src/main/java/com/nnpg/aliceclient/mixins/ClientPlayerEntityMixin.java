package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.PlayerTickMovementEvent;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
   @Inject(method = "sendMovementPackets", at = @At("HEAD"))
   private void aliceclient$preMovementPackets(CallbackInfo ci) {
      AliceClient.EVENT_BUS.post(SendMovementPacketsEvent.Pre.get());
   }

   @Inject(method = "sendMovementPackets", at = @At("TAIL"))
   private void aliceclient$postMovementPackets(CallbackInfo ci) {
      AliceClient.EVENT_BUS.post(SendMovementPacketsEvent.Post.get());
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V", ordinal = 1))
   private void aliceclient$preRidingLook(CallbackInfo ci) {
      AliceClient.EVENT_BUS.post(SendMovementPacketsEvent.Pre.get());
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V", ordinal = 1, shift = Shift.AFTER)
   )
   private void aliceclient$postRidingLook(CallbackInfo ci) {
      AliceClient.EVENT_BUS.post(SendMovementPacketsEvent.Post.get());
   }

   @Inject(method = "tickMovement", at = @At("HEAD"))
   private void aliceclient$preTickMovement(CallbackInfo ci) {
      AliceClient.EVENT_BUS.post(PlayerTickMovementEvent.get());
   }
}
