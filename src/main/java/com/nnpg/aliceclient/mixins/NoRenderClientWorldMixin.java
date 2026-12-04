package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class NoRenderClientWorldMixin {
   @Inject(method = "addBlockBreakParticles(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noBreakParticles(BlockPos pos, BlockState state, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noBlockBreakParticles)) {
         ci.cancel();
      }
   }

   @Inject(method = "spawnBlockBreakingParticle(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noBreakingParticle(BlockPos pos, Direction direction, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noBlockBreakParticles)) {
         ci.cancel();
      }
   }

   @ModifyArg(
      method = "doRandomBlockDisplayTicks(III)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/world/ClientWorld;randomBlockDisplayTick(IIIILnet/minecraft/util/math/random/Random;Lnet/minecraft/block/Block;Lnet/minecraft/util/math/BlockPos$Mutable;)V"
      ),
      index = 5
   )
   private Block aliceclient$barrierMarkers(Block original) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      return module == null ? original : module.barrierBlock(original);
   }
}
