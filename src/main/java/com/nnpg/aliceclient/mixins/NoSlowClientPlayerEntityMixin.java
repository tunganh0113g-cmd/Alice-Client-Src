package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public abstract class NoSlowClientPlayerEntityMixin {
   @ModifyExpressionValue(method = "applyMovementSpeedFactors", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
   private boolean aliceclient$itemSlowdown(boolean usingItem) {
      return usingItem && !NoSlowBridge.items();
   }

   @ModifyExpressionValue(
      method = "tick()V",
      at = @At(value = "FIELD", opcode = 180, target = "Lnet/minecraft/client/input/Input;playerInput:Lnet/minecraft/util/PlayerInput;")
   )
   private PlayerInput aliceclient$airStrictInput(PlayerInput input) {
      return NoSlowBridge.packetInput(input);
   }

   @Inject(method = "shouldSlowDown()Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$crouchSlowdown(CallbackInfoReturnable<Boolean> cir) {
      if (NoSlowBridge.crouchSlowdownSkipped()) {
         cir.setReturnValue(((ClientPlayerEntity)this).isCrawling());
      }
   }
}
