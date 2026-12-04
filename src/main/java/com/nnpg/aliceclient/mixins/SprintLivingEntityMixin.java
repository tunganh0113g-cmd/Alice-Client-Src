package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.SprintBridge;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class SprintLivingEntityMixin {
   @ModifyExpressionValue(method = "jump", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getYaw()F"))
   private float aliceclient$sprintJumpYaw(float yaw) {
      return SprintBridge.jumpYaw((LivingEntity)this, yaw);
   }

   @ModifyExpressionValue(method = "jump", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isSprinting()Z"))
   private boolean aliceclient$sprintJumpBoost(boolean original) {
      return SprintBridge.jumpBoost((LivingEntity)this, original);
   }
}
