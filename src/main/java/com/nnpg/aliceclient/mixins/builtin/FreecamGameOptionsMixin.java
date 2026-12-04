package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameOptions.class)
public abstract class FreecamGameOptionsMixin {
   @Inject(method = "setPerspective", at = @At("HEAD"), cancellable = true)
   private void aliceclient$lockPerspective(Perspective perspective, CallbackInfo ci) {
      if (FreecamBridge.isRunning()) {
         ci.cancel();
      }
   }
}
