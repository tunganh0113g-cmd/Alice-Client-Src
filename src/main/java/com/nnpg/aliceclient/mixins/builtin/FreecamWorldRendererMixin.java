package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WorldRenderer.class)
public abstract class FreecamWorldRendererMixin {
   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isSpectator()Z")
   )
   private boolean aliceclient$spectatorTerrain(boolean original) {
      return original || FreecamBridge.isRunning();
   }
}
