package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class SmpSpawnerInteractionMixin {
   @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
   private void aliceclient$smpSpawner(ClientPlayerEntity player, Hand hand, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
      if (SmpTextureBridge.interact(player, hit)) {
         cir.setReturnValue(ActionResult.SUCCESS);
      }
   }
}
