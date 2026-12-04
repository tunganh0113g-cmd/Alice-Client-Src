package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class VelocityEntityMixin {
   @Inject(method = "pushAwayFrom", at = @At("HEAD"), cancellable = true)
   private void aliceclient$cancelEntityPush(Entity entity, CallbackInfo info) {
      if (VelocityPlusPlusBridge.shouldCancelPush() && this == MinecraftClient.getInstance().player) {
         info.cancel();
      }
   }

   @Redirect(
      method = "updateMovementInFluid",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/fluid/FluidState;getVelocity(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/Vec3d;"
      )
   )
   private Vec3d aliceclient$cancelLiquidVelocity(FluidState state, BlockView world, BlockPos pos) {
      return VelocityPlusPlusBridge.shouldCancelLiquids() && this == MinecraftClient.getInstance().player ? Vec3d.ZERO : state.getVelocity(world, pos);
   }
}
