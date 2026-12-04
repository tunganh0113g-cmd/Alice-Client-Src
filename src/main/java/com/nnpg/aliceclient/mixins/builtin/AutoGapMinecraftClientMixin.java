package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.builtin.AutoGapBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MinecraftClient.class)
public abstract class AutoGapMinecraftClientMixin {
   @ModifyExpressionValue(
      method = "doItemUse",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;crosshairTarget:Lnet/minecraft/util/hit/HitResult;", ordinal = 1)
   )
   private HitResult aliceclient$autoGapUseTarget(HitResult original) {
      return AutoGapBridge.useCrosshairTarget(original);
   }
}
