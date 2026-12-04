package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockRenderLayers.class)
public abstract class SmpTextureBlockLayersMixin {
   @Unique
   private static boolean aliceclient$resolving;

   @Inject(method = "getBlockLayer", at = @At("HEAD"), cancellable = true)
   private static void aliceclient$smpLayer(BlockState state, CallbackInfoReturnable<BlockRenderLayer> cir) {
      if (!aliceclient$resolving) {
         BlockState swapped = SmpTextureBridge.block(state);
         if (swapped != state) {
            aliceclient$resolving = true;

            try {
               cir.setReturnValue(BlockRenderLayers.getBlockLayer(swapped));
            } finally {
               aliceclient$resolving = false;
            }
         }
      }
   }
}
