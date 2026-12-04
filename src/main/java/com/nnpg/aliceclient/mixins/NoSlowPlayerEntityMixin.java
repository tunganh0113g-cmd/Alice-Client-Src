package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class NoSlowPlayerEntityMixin {
   @Inject(method = "canSprintOrFly()Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$hungerSprint(CallbackInfoReturnable<Boolean> cir) {
      if (NoSlowBridge.skipsHungerLimit((Entity)this)) {
         cir.setReturnValue(true);
      }
   }

   @ModifyReturnValue(method = "getMovementSpeed()F", at = @At("RETURN"))
   private float aliceclient$slownessFloor(float original) {
      return NoSlowBridge.movementSpeed((PlayerEntity)this, original);
   }
}
