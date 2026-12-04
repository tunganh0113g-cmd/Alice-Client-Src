package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FlightBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public abstract class FlightClientPlayerEntityMixin {
   @Inject(method = "isSneaking", at = @At("HEAD"), cancellable = true)
   private void aliceclient$flightNoSneak(CallbackInfoReturnable<Boolean> cir) {
      if (FlightBridge.noSneak()) {
         cir.setReturnValue(false);
      }
   }
}
