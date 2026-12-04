package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.CameraTweaksBridge;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class CameraTweaksMouseMixin {
   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onMouseScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      if (CameraTweaksBridge.onScroll(vertical)) {
         ci.cancel();
      }
   }
}
