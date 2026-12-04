package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientPlayerInteractionManager.class, priority = 1100)
public abstract class BuildRepairInteractionManagerMixin {
   @Inject(method = "<init>", at = @At("RETURN"))
   private void aliceclient$markMiningHook(CallbackInfo ci) {
      BuildRepairBridge.managerHookInstalled();
   }

   @Inject(method = {"attackBlock", "updateBlockBreakingProgress"}, at = @At("HEAD"), cancellable = true)
   private void aliceclient$gateOwnedMining(BlockPos pos, Direction face, CallbackInfoReturnable<Boolean> cir) {
      if (BuildRepairBridge.rejectMining(pos)) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "cancelBlockBreaking", at = @At("HEAD"), cancellable = true)
   private void aliceclient$preserveOwnedProgress(CallbackInfo ci) {
      if (BuildRepairBridge.suppressVanillaMining()) {
         ci.cancel();
      }
   }
}
