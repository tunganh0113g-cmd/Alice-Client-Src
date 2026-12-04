package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FlightBridge;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class FlightPlayerEntityMixin {
   @Inject(method = "getOffGroundSpeed", at = @At("HEAD"), cancellable = true)
   private void aliceclient$flightOffGroundSpeed(CallbackInfoReturnable<Float> cir) {
      float speed = FlightBridge.offGroundSpeed((PlayerEntity)this);
      if (speed >= 0.0F) {
         cir.setReturnValue(speed);
      }
   }
}
