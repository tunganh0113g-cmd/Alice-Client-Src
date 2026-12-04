package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoSlowBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SweetBerryBushBlock.class)
public abstract class NoSlowSweetBerryBushBlockMixin {
   @Inject(method = "onEntityCollision", at = @At("HEAD"), cancellable = true)
   private void aliceclient$skipSlowdown(
      BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl, CallbackInfo ci
   ) {
      if (NoSlowBridge.skipsBerryBushSlowdown(entity)) {
         ci.cancel();
      }
   }
}
