package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BuildInventoryBridge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = {"baritone/behavior/InventoryBehavior", "baritone/d"}, remap = false)
public abstract class BuildInventoryBehaviorMixin {
   @Inject(method = "<init>", at = @At("RETURN"), require = 0, remap = false)
   private void aliceclient$markNativeInventoryHook(CallbackInfo ci) {
      BuildInventoryBridge.hookInstalled();
   }

   @Inject(method = {"requestSwapWithHotBar(II)Z", "a(II)Z"}, at = @At("HEAD"), cancellable = true, require = 0, remap = false)
   private void aliceclient$guardNativeInventoryTransfer(int source, int destination, CallbackInfoReturnable<Boolean> cir) {
      if (BuildInventoryBridge.rejectNativeTransfer()) {
         cir.setReturnValue(false);
      }
   }
}
