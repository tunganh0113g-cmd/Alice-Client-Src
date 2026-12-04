package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.render.debug.ChunkBorderDebugRenderer;
import net.minecraft.util.math.ChunkSectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ChunkBorderDebugRenderer.class)
public abstract class FreecamChunkBorderDebugRendererMixin {
   @ModifyExpressionValue(
      method = "render(DDDLnet/minecraft/world/debug/DebugDataStore;Lnet/minecraft/client/render/Frustum;F)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/ChunkSectionPos;from(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/ChunkSectionPos;")
   )
   private ChunkSectionPos aliceclient$freecamSection(ChunkSectionPos original) {
      return FreecamBridge.debugSection(original);
   }
}
