package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FogRenderer.class)
public abstract class NoRenderFogRendererMixin {
   @ModifyExpressionValue(
      method = "getFogBuffer(Lnet/minecraft/client/render/fog/FogRenderer$FogType;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/fog/FogRenderer;fogEnabled:Z")
   )
   private static boolean aliceclient$noFog(boolean original) {
      return !NoRenderBridge.is(NoRenderBridge.Owner::noFog) && original;
   }
}
