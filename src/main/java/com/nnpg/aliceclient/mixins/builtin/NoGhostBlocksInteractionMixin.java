package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.NoGhostBlocksBridge;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class NoGhostBlocksInteractionMixin {
   @Inject(method = "breakBlock", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noGhostBreak(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
      if (NoGhostBlocksBridge.onBreak(pos)) {
         cir.setReturnValue(false);
      }
   }
}
