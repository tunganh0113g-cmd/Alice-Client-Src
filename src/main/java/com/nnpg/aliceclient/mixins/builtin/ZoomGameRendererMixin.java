package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.builtin.FovBridge;
import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class ZoomGameRendererMixin {
   @ModifyReturnValue(method = "getFov(Lnet/minecraft/client/render/Camera;FZ)F", at = @At("RETURN"))
   private float aliceclient$zoomFov(float original, Camera camera, float tickDelta, boolean changingFov) {
      return ZoomBridge.fov(FovBridge.fov(original, tickDelta, changingFov));
   }

   @Inject(method = "renderHand(FZLorg/joml/Matrix4f;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$zoomHideHand(float tickDelta, boolean sleeping, Matrix4f matrix, CallbackInfo ci) {
      if (!ZoomBridge.renderHands()) {
         ci.cancel();
      }
   }
}
