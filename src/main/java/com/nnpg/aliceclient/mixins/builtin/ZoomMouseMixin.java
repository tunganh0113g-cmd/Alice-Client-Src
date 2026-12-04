package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class ZoomMouseMixin {
   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
   private void aliceclient$zoomScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      if (ZoomBridge.onScroll(vertical)) {
         ci.cancel();
      }
   }
}
