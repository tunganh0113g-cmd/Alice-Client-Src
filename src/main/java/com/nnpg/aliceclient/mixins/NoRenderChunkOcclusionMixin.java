package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.chunk.ChunkOcclusionDataBuilder;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkOcclusionDataBuilder.class)
public abstract class NoRenderChunkOcclusionMixin {
   @Inject(method = "markClosed(Lnet/minecraft/util/math/BlockPos;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noCaveCulling(BlockPos pos, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noCaveCulling)) {
         ci.cancel();
      }
   }
}
