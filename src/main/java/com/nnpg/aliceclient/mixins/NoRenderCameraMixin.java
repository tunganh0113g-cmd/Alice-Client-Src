package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class NoRenderCameraMixin {
   @Inject(method = "getSubmersionType()Lnet/minecraft/block/enums/CameraSubmersionType;", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noLiquidSubmersion(CallbackInfoReturnable<CameraSubmersionType> cir) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noLiquidOverlay)) {
         cir.setReturnValue(CameraSubmersionType.NONE);
         cir.cancel();
      }
   }
}
