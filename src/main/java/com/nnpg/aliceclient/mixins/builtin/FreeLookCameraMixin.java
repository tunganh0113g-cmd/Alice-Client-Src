package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreeLookBridge;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class FreeLookCameraMixin {
   @ModifyArgs(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
   private void aliceclient$overrideRotation(Args args) {
      if (FreeLookBridge.overridesCamera()) {
         args.set(0, FreeLookBridge.cameraYaw());
         args.set(1, FreeLookBridge.cameraPitch());
      }
   }
}
