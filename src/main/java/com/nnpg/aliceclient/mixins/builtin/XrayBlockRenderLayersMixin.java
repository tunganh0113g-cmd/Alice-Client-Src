package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import net.minecraft.fluid.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockRenderLayers.class)
public abstract class XrayBlockRenderLayersMixin {
   @Inject(method = "getBlockLayer(Lnet/minecraft/block/BlockState;)Lnet/minecraft/client/render/BlockRenderLayer;", at = @At("HEAD"), cancellable = true)
   private static void aliceclient$xrayBlockLayer(BlockState state, CallbackInfoReturnable<BlockRenderLayer> cir) {
      BlockRenderLayer layer = XrayBridge.blockLayer(state);
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }

   @Inject(method = "getFluidLayer(Lnet/minecraft/fluid/FluidState;)Lnet/minecraft/client/render/BlockRenderLayer;", at = @At("HEAD"), cancellable = true)
   private static void aliceclient$xrayFluidLayer(FluidState state, CallbackInfoReturnable<BlockRenderLayer> cir) {
      BlockRenderLayer layer = XrayBridge.fluidLayer(state);
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }
}
