package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.nnpg.aliceclient.bridge.builtin.NoMiningTraceBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
public abstract class NoMiningTraceClientPlayerEntityMixin {
   @ModifyReturnValue(method = "getCrosshairTarget(Lnet/minecraft/entity/Entity;DDF)Lnet/minecraft/util/hit/HitResult;", at = @At("RETURN"), require = 1)
   private static HitResult aliceclient$blockBehindEntity(
      HitResult original, @Local(ordinal = 0) HitResult block, @Local(argsOnly = true) Entity camera, @Local(argsOnly = true) float tickProgress
   ) {
      return NoMiningTraceBridge.target(original, block, camera, tickProgress);
   }
}
