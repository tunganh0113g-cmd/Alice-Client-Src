package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.SprintBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ClientPlayerEntity.class)
public abstract class SprintClientPlayerEntityMixin {
   @ModifyExpressionValue(method = "canStartSprinting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/input/Input;hasForwardMovement()Z"))
   private boolean aliceclient$sprintCanStart(boolean original) {
      return SprintBridge.canStart((LivingEntity)this, original);
   }

   @ModifyExpressionValue(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/input/Input;hasForwardMovement()Z"))
   private boolean aliceclient$sprintDoubleTap(boolean original) {
      return SprintBridge.doubleTapGate((LivingEntity)this, original);
   }

   @ModifyArg(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;setSprinting(Z)V", ordinal = 3))
   private boolean aliceclient$sprintStopFlag(boolean requested) {
      return SprintBridge.stopSprintFlag((ClientPlayerEntity)this, requested);
   }
}
