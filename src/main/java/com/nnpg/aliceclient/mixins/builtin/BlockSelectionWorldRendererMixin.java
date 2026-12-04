package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.BlockSelectionBridge;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class BlockSelectionWorldRendererMixin {
   @Inject(method = "drawBlockOutline", at = @At("HEAD"), cancellable = true)
   private void aliceclient$cancelVanillaOutline(CallbackInfo ci) {
      if (BlockSelectionBridge.cancelsVanillaOutline()) {
         ci.cancel();
      }
   }
}
