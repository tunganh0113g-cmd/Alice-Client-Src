package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.CameraTweaksBridge;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class CameraTweaksCameraMixin {
   @ModifyVariable(method = "clipToSpace", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private float aliceclient$desiredDistance(float desired) {
      return CameraTweaksBridge.distance(desired);
   }

   @Inject(method = "clipToSpace", at = @At("HEAD"), cancellable = true)
   private void aliceclient$skipBlockSweep(float desired, CallbackInfoReturnable<Float> cir) {
      if (CameraTweaksBridge.skipsClip()) {
         cir.setReturnValue(CameraTweaksBridge.distance(desired));
         cir.cancel();
      }
   }
}
