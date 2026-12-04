package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class FreecamMouseMixin {
   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
   private void aliceclient$freecamScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      if (FreecamBridge.onScroll(vertical)) {
         ci.cancel();
      }
   }
}
