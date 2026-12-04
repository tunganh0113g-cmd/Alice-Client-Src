package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.NukerBridge;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class NukerCancelBreakingMixin {
   @Inject(method = "cancelBlockBreaking", at = @At("HEAD"), cancellable = true)
   private void aliceclient$nukerKeepBreaking(CallbackInfo ci) {
      if (NukerBridge.keepsBreaking()) {
         ci.cancel();
      }
   }
}
