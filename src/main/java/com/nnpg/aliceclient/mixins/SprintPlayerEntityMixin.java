package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SprintBridge;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(PlayerEntity.class)
public abstract class SprintPlayerEntityMixin {
   @ModifyArg(method = "knockbackTarget", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V"))
   private Vec3d aliceclient$sprintKnockbackVelocity(Vec3d requested) {
      return SprintBridge.knockbackVelocity((Entity)this, requested);
   }

   @ModifyArg(method = "knockbackTarget", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setSprinting(Z)V"))
   private boolean aliceclient$sprintKnockbackSprint(boolean requested) {
      return SprintBridge.knockbackSprint((Entity)this, requested);
   }
}
