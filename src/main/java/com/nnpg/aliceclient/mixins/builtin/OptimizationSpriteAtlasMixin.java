package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.OptimizationBridge;
import net.minecraft.client.texture.SpriteAtlasTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpriteAtlasTexture.class)
public abstract class OptimizationSpriteAtlasMixin {
   @Inject(method = "tickAnimatedSprites()V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$freezeAnimations(CallbackInfo ci) {
      if (OptimizationBridge.freezeAnimations()) {
         ci.cancel();
      }
   }
}
