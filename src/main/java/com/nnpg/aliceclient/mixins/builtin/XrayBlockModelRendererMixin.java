package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockModelRenderer.class)
public abstract class XrayBlockModelRendererMixin {
   @Inject(
      method = {
            "renderSmooth(Lnet/minecraft/world/BlockRenderView;Ljava/util/List;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;ZI)V",
            "renderFlat(Lnet/minecraft/world/BlockRenderView;Ljava/util/List;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;ZI)V"
      },
      at = @At("HEAD"),
      cancellable = true
   )
   private void aliceclient$xrayBlockAlpha(
      BlockRenderView world,
      List<BlockModelPart> parts,
      BlockState state,
      BlockPos pos,
      MatrixStack matrices,
      VertexConsumer consumer,
      boolean cull,
      int overlay,
      CallbackInfo ci
   ) {
      if (XrayBridge.beginBlock(world, state, pos)) {
         ci.cancel();
      }
   }

   @ModifyArg(
      method = "renderQuad(Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/util/math/MatrixStack$Entry;Lnet/minecraft/client/render/model/BakedQuad;Lnet/minecraft/client/render/block/BlockModelRenderer$LightmapCache;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;quad(Lnet/minecraft/client/util/math/MatrixStack$Entry;Lnet/minecraft/client/render/model/BakedQuad;[FFFFF[II)V"),
      index = 6
   )
   private float aliceclient$xrayQuadAlpha(float alpha) {
      return XrayBridge.quadAlpha(alpha);
   }

   @ModifyReturnValue(
      method = "shouldDrawFace(Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/block/BlockState;ZLnet/minecraft/util/math/Direction;Lnet/minecraft/util/math/BlockPos;)Z",
      at = @At("RETURN")
   )
   private static boolean aliceclient$xrayDrawFace(
      boolean original, BlockRenderView world, BlockState state, boolean cull, Direction face, BlockPos neighbourPos
   ) {
      return XrayBridge.drawSideFromNeighbour(state, world, neighbourPos, face, original);
   }
}
