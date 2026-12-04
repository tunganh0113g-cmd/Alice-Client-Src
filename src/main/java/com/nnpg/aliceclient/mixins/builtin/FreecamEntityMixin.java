package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class FreecamEntityMixin {
   @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
   private void aliceclient$freecamLook(double dx, double dy, CallbackInfo ci) {
      if (FreecamBridge.onChangeLookDirection((Entity)this, dx, dy)) {
         ci.cancel();
      }
   }
}
