package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.EntityAddedEvent;
import com.nnpg.aliceclient.core.event.events.EntityRemovedEvent;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class ClientWorldMixin {
   @Shadow
   public abstract Entity getEntityById(int var1);

   @Inject(method = "addEntity", at = @At("TAIL"))
   private void aliceclient$onAddEntity(Entity entity, CallbackInfo ci) {
      if (entity != null) {
         AliceClient.EVENT_BUS.post(EntityAddedEvent.get(entity));
      }
   }

   @Inject(method = "removeEntity", at = @At("HEAD"))
   private void aliceclient$onRemoveEntity(int entityId, RemovalReason reason, CallbackInfo ci) {
      Entity entity = this.getEntityById(entityId);
      if (entity != null) {
         AliceClient.EVENT_BUS.post(EntityRemovedEvent.get(entity));
      }
   }
}
