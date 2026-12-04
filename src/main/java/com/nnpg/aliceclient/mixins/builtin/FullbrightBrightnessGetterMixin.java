package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import net.minecraft.client.render.WorldRenderer.BrightnessGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BrightnessGetter.class)
public interface FullbrightBrightnessGetterMixin {
   @ModifyExpressionValue(
      method = "method_68890",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/BlockRenderView;getLightLevel(Lnet/minecraft/world/LightType;Lnet/minecraft/util/math/BlockPos;)I", ordinal = 0)
   )
   private static int aliceclient$brightenSky(int original) {
      return FullbrightBridge.sky(original);
   }

   @ModifyExpressionValue(
      method = "method_68890",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/BlockRenderView;getLightLevel(Lnet/minecraft/world/LightType;Lnet/minecraft/util/math/BlockPos;)I", ordinal = 1)
   )
   private static int aliceclient$brightenBlock(int original) {
      return FullbrightBridge.block(original);
   }
}
