package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class VelocityClientPlayerEntityMixin {
   @Inject(method = "pushOutOfBlocks", at = @At("HEAD"), cancellable = true)
   private void aliceclient$cancelPushOutOfBlocks(double x, double z, CallbackInfo ci) {
      if (VelocityPlusPlusBridge.shouldCancelPushOutOfBlocks()) {
         ci.cancel();
      }
   }
}
