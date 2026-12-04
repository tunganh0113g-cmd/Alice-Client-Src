package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.PlayerMoveEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @Inject(method = "move", at = @At("HEAD"))
   private void aliceclient$onMove(MovementType type, Vec3d movement, CallbackInfo ci, @Local(argsOnly = true) LocalRef<Vec3d> movementRef) {
      if (this == MinecraftClient.getInstance().player) {
         PlayerMoveEvent event = AliceClient.EVENT_BUS.post(PlayerMoveEvent.get(type, movement));
         if (event.movement != null && event.movement != movement) {
            movementRef.set(event.movement);
         }
      }
   }
}
