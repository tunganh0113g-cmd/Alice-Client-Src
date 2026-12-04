package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class NoRenderLivingEntityMixin {
   @Inject(method = "spawnItemParticles(Lnet/minecraft/item/ItemStack;I)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noEatParticles(ItemStack stack, int count, CallbackInfo ci) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      if (module != null && module.hidesEatParticles(stack)) {
         ci.cancel();
      }
   }
}
