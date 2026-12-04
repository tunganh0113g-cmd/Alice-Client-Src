package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.CameraTweaksBridge;
import net.minecraft.client.option.GameOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameOptions.class)
public abstract class CameraTweaksGameOptionsMixin {
   @Inject(method = "setPerspective", at = @At("HEAD"))
   private void aliceclient$onSetPerspective(CallbackInfo ci) {
      CameraTweaksBridge.onPerspectiveChanged();
   }
}
