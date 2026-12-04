package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class SafeWalkClientPlayerEntityMixin {
   @Inject(method = "move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V", at = @At("HEAD"))
   private void aliceclient$beginMove(MovementType movementType, Vec3d movement, CallbackInfo ci) {
      SafeWalkBridge.beginMove();
   }

   @Inject(
      method = "move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;autoJump(FF)V")
   )
   private void aliceclient$beginAutoJump(MovementType movementType, Vec3d movement, CallbackInfo ci) {
      SafeWalkBridge.beginAutoJump();
   }

   @Inject(method = "move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V", at = @At("RETURN"))
   private void aliceclient$endMove(MovementType movementType, Vec3d movement, CallbackInfo ci) {
      SafeWalkBridge.endMove();
   }
}
