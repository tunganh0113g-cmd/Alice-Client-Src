package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.builtin.FlightBridge;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class FlightEntityMixin {
   @Inject(method = "isTouchingWater", at = @At("HEAD"), cancellable = true)
   private void aliceclient$flightWater(CallbackInfoReturnable<Boolean> cir) {
      if (FlightBridge.ignoresFluids((Entity)this)) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "isInLava", at = @At("HEAD"), cancellable = true)
   private void aliceclient$flightLava(CallbackInfoReturnable<Boolean> cir) {
      if (FlightBridge.ignoresFluids((Entity)this)) {
         cir.setReturnValue(false);
      }
   }

   @ModifyExpressionValue(method = "updateSwimming", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;isSubmergedInWater()Z"))
   private boolean aliceclient$flightSubmerged(boolean submerged) {
      return submerged && !FlightBridge.ignoresFluids((Entity)this);
   }
}
