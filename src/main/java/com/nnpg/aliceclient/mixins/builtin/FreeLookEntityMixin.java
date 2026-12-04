package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class FreeLookEntityMixin {
   @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onChangeLookDirection(double dx, double dy, CallbackInfo ci) {
      if (FreeLookBridge.onChangeLookDirection((Entity)this, dx, dy)) {
         ci.cancel();
      }
   }
}
