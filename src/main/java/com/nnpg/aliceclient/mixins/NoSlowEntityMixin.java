package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class NoSlowEntityMixin {
   @Inject(method = "isTouchingWater", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noWater(CallbackInfoReturnable<Boolean> cir) {
      if (NoSlowBridge.ignoresFluids((Entity)this)) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "isInLava", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noLava(CallbackInfoReturnable<Boolean> cir) {
      if (NoSlowBridge.ignoresFluids((Entity)this)) {
         cir.setReturnValue(false);
      }
   }

   @ModifyExpressionValue(method = "updateSwimming", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;isSubmergedInWater()Z"))
   private boolean aliceclient$noSubmerged(boolean submerged) {
      return submerged && !NoSlowBridge.ignoresFluids((Entity)this);
   }

   @ModifyExpressionValue(method = "getVelocityMultiplier", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockState;getBlock()Lnet/minecraft/block/Block;"))
   private Block aliceclient$velocityBlock(Block block) {
      return NoSlowBridge.velocityBlock((Entity)this, block);
   }
}
