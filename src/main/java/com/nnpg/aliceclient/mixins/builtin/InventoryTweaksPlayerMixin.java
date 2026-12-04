package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.InventoryTweaksBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public abstract class InventoryTweaksPlayerMixin {
   @Inject(method = "dropSelectedItem(Z)Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$antiDropKey(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
      if (InventoryTweaksBridge.blockDrop(((ClientPlayerEntity)this).getMainHandStack())) {
         cir.setReturnValue(false);
      }
   }
}
