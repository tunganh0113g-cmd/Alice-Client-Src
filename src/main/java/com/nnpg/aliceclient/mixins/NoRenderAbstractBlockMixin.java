package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.class)
public abstract class NoRenderAbstractBlockMixin {
   @Inject(method = "getRenderingSeed(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;)J", at = @At("HEAD"), cancellable = true)
   private void aliceclient$fixedRenderingSeed(BlockState state, BlockPos pos, CallbackInfoReturnable<Long> cir) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noTextureRotations)) {
         cir.setReturnValue(0L);
         cir.cancel();
      }
   }
}
