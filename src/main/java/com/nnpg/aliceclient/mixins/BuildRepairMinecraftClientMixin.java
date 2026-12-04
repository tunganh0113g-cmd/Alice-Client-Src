package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class BuildRepairMinecraftClientMixin {
   @Inject(method = "<init>", at = @At("RETURN"))
   private void aliceclient$markMiningHook(CallbackInfo ci) {
      BuildRepairBridge.clientHookInstalled();
   }

   @Inject(method = "handleBlockBreaking", at = @At("HEAD"), cancellable = true)
   private void aliceclient$preserveOwnedMining(boolean breaking, CallbackInfo ci) {
      if (BuildRepairBridge.suppressVanillaMining()) {
         ci.cancel();
      }
   }
}
