package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.StrafeOmniBridge;
import net.minecraft.client.input.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Input.class)
public abstract class StrafeOmniInputMixin {
   @Inject(method = "hasForwardMovement", at = @At("RETURN"), cancellable = true)
   private void aliceclient$omniTreatAnyMoveAsForward(CallbackInfoReturnable<Boolean> cir) {
      if (!cir.getReturnValueZ()) {
         if (StrafeOmniBridge.omniCountsAsForward((Input)this)) {
            cir.setReturnValue(true);
         }
      }
   }
}
