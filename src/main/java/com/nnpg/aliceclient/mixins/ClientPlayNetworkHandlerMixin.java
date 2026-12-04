package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.ChunkDataEvent;
import com.nnpg.aliceclient.core.event.events.ContainerSlotUpdateEvent;
import com.nnpg.aliceclient.core.event.events.InventoryEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "onGameJoin", at = @At("TAIL"))
   private void aliceclient$onGameJoin(GameJoinS2CPacket packet, CallbackInfo ci) {
      AliceClient.GAME_SESSION.joined();
   }

   @Inject(method = "onChunkData", at = @At("TAIL"))
   private void aliceclient$onChunkData(ChunkDataS2CPacket packet, CallbackInfo ci) {
      ClientWorld world = MinecraftClient.getInstance().world;
      if (world != null) {
         WorldChunk chunk = world.getChunk(packet.getChunkX(), packet.getChunkZ());
         if (chunk != null) {
            AliceClient.EVENT_BUS.post(new ChunkDataEvent(chunk));
         }
      }
   }

   @Inject(method = "onInventory", at = @At("TAIL"))
   private void aliceclient$onInventory(InventoryS2CPacket packet, CallbackInfo ci) {
      AliceClient.EVENT_BUS.post(InventoryEvent.get(packet));
   }

   @Inject(method = "onScreenHandlerSlotUpdate", at = @At("TAIL"))
   private void aliceclient$onSlotUpdate(ScreenHandlerSlotUpdateS2CPacket packet, CallbackInfo ci) {
      AliceClient.EVENT_BUS.post(ContainerSlotUpdateEvent.get(packet));
   }
}
