package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.block.BlockModels;
import net.minecraft.client.render.model.BlockStateModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockModels.class)
public abstract class SmpTextureBlockModelsMixin {
   @Unique
   private static boolean aliceclient$resolving;

   @Inject(method = "getModel", at = @At("HEAD"), cancellable = true)
   private void aliceclient$smpModel(BlockState state, CallbackInfoReturnable<BlockStateModel> cir) {
      if (!aliceclient$resolving) {
         BlockState swapped = SmpTextureBridge.block(state);
         if (swapped != state) {
            aliceclient$resolving = true;

            try {
               cir.setReturnValue(((BlockModels)this).getModel(swapped));
            } finally {
               aliceclient$resolving = false;
            }
         }
      }
   }
}
