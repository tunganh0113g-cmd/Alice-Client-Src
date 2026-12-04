package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FishingBobberEntity.class)
public abstract class VelocityFishingHookMixin {
   @WrapOperation(method = "handleStatus", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/projectile/FishingBobberEntity;pullHookedEntity(Lnet/minecraft/entity/Entity;)V"))
   private void aliceclient$preventFishingRodPull(FishingBobberEntity instance, Entity entity, Operation<Void> original) {
      if (entity != MinecraftClient.getInstance().player || !VelocityPlusPlusBridge.shouldCancelFishingRod()) {
         original.call(new Object[]{instance, entity});
      }
   }
}
