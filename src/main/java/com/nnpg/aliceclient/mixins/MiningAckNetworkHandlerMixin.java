package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.MiningAckBridge;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerActionResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class MiningAckNetworkHandlerMixin {
   @Inject(method = "onBlockUpdate", at = @At("TAIL"))
   private void aliceclient$miningBlockApplied(BlockUpdateS2CPacket packet, CallbackInfo info) {
      MiningAckBridge.applied((ClientPlayNetworkHandler)this, packet);
   }

   @Inject(method = "onChunkDeltaUpdate", at = @At("TAIL"))
   private void aliceclient$miningChunkApplied(ChunkDeltaUpdateS2CPacket packet, CallbackInfo info) {
      MiningAckBridge.applied((ClientPlayNetworkHandler)this, packet);
   }

   @Inject(method = "onPlayerActionResponse", at = @At("TAIL"))
   private void aliceclient$miningResponseApplied(PlayerActionResponseS2CPacket packet, CallbackInfo info) {
      MiningAckBridge.applied((ClientPlayNetworkHandler)this, packet);
   }

   @Inject(method = "onUpdateSelectedSlot", at = @At("TAIL"))
   private void aliceclient$miningSlotApplied(UpdateSelectedSlotS2CPacket packet, CallbackInfo info) {
      MiningAckBridge.applied((ClientPlayNetworkHandler)this, packet);
   }
}
