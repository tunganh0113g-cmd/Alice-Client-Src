package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.FluidRenderer;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FluidRenderer.class)
public abstract class XrayFluidRendererMixin {
   @Inject(
      method = "render(Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/block/BlockState;Lnet/minecraft/fluid/FluidState;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void aliceclient$xrayFluidAlpha(
      BlockRenderView world, BlockPos pos, VertexConsumer consumer, BlockState blockState, FluidState fluidState, CallbackInfo ci
   ) {
      if (XrayBridge.beginFluid(world, fluidState, pos)) {
         ci.cancel();
      }
   }

   @Inject(method = "vertex(Lnet/minecraft/client/render/VertexConsumer;FFFFFFFFI)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$xrayFluidVertex(
      VertexConsumer consumer, float x, float y, float z, float red, float green, float blue, float u, float v, int light, CallbackInfo ci
   ) {
      if (XrayBridge.fluidVertex(consumer, x, y, z, red, green, blue, u, v, light)) {
         ci.cancel();
      }
   }
}
