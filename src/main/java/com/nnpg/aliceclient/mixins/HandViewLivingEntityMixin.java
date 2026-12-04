package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.HandViewBridge;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class HandViewLivingEntityMixin {
   @ModifyVariable(method = "swingHand(Lnet/minecraft/util/Hand;Z)V", at = @At("HEAD"), argsOnly = true, require = 1)
   private Hand aliceclient$swingHand(Hand hand) {
      return HandViewBridge.swingHand((LivingEntity)this, hand);
   }

   @ModifyExpressionValue(method = "getHandSwingDuration()I", at = @At(value = "INVOKE", target = "Lnet/minecraft/component/type/SwingAnimationComponent;comp_4976()I"), require = 1)
   private int aliceclient$swingDuration(int original) {
      return HandViewBridge.swingDuration((LivingEntity)this, original);
   }

   @ModifyReturnValue(method = "getHandSwingDuration()I", at = @At("RETURN"), require = 1)
   private int aliceclient$clampSwingDuration(int original) {
      return HandViewBridge.clampSwingDuration((LivingEntity)this, original);
   }
}
