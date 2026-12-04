package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.font.TextRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TextRenderer.class)
public abstract class NoRenderTextRendererMixin {
   @ModifyExpressionValue(
      method = "getGlyph(ILnet/minecraft/text/Style;)Lnet/minecraft/client/font/BakedGlyph;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/text/Style;isObfuscated()Z")
   )
   private boolean aliceclient$noObfuscation(boolean original) {
      return !NoRenderBridge.is(NoRenderBridge.Owner::noObfuscation) && original;
   }
}
