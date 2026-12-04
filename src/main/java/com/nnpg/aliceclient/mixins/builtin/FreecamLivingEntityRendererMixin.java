package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
public abstract class FreecamLivingEntityRendererMixin {
   @ModifyExpressionValue(
      method = "hasLabel(Lnet/minecraft/entity/LivingEntity;D)Z",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;getCameraEntity()Lnet/minecraft/entity/Entity;")
   )
   private Entity aliceclient$labelCamera(Entity original) {
      return FreecamBridge.labelCamera(original);
   }
}
