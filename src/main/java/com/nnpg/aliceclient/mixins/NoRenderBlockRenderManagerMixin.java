package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockRenderManager.class)
public abstract class NoRenderBlockRenderManagerMixin {
   @Inject(
      method = "renderDamage(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void aliceclient$noBreakOverlay(
      BlockState state, BlockPos pos, BlockRenderView world, MatrixStack matrices, VertexConsumer consumer, CallbackInfo ci
   ) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noBlockBreakOverlay)) {
         ci.cancel();
      }
   }
}
