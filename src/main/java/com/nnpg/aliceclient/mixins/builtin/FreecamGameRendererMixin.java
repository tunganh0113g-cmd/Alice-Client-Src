package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class FreecamGameRendererMixin {
   @Inject(method = "updateCrosshairTarget(F)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$freecamCrosshair(float tickProgress, CallbackInfo ci) {
      if (FreecamBridge.pickCrosshair(tickProgress)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderHand(FZLorg/joml/Matrix4f;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$freecamHideHand(float tickProgress, boolean sleeping, Matrix4f matrix, CallbackInfo ci) {
      if (FreecamBridge.hidesHands()) {
         ci.cancel();
      }
   }
}
