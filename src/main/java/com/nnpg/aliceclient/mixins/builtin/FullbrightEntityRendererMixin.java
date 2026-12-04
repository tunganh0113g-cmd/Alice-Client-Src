package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import net.minecraft.client.render.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityRenderer.class)
public abstract class FullbrightEntityRendererMixin {
   @ModifyReturnValue(method = "getSkyLight(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/BlockPos;)I", at = @At("RETURN"))
   private int aliceclient$skyLight(int original) {
      return FullbrightBridge.sky(original);
   }

   @ModifyReturnValue(method = "getBlockLight(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/BlockPos;)I", at = @At("RETURN"))
   private int aliceclient$blockLight(int original) {
      return FullbrightBridge.block(original);
   }

   @ModifyExpressionValue(
      method = "updateRenderState(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;F)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getLightLevel(Lnet/minecraft/world/LightType;Lnet/minecraft/util/math/BlockPos;)I")
   )
   private int aliceclient$renderStateLight(int original) {
      return FullbrightBridge.block(original);
   }
}
