package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoSlowBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.SlimeBlock;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlimeBlock.class)
public abstract class NoSlowSlimeBlockMixin {
   @Inject(method = "onSteppedOn", at = @At("HEAD"), cancellable = true)
   private void aliceclient$skipStep(World world, BlockPos pos, BlockState state, Entity entity, CallbackInfo ci) {
      if (NoSlowBridge.skipsSlimeStep(entity)) {
         ci.cancel();
      }
   }
}
