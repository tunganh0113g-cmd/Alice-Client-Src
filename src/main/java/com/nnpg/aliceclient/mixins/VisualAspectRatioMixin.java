package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.VisualBridge;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GameRenderer.class)
public abstract class VisualAspectRatioMixin {
   @ModifyArg(method = "getBasicProjectionMatrix", at = @At(value = "INVOKE", target = "Lorg/joml/Matrix4f;perspective(FFFF)Lorg/joml/Matrix4f;"), index = 1)
   private float aliceclient$visualAspectRatio(float aspect) {
      float custom = VisualBridge.aspectRatio();
      return custom > 0.0F ? custom : aspect;
   }
}
