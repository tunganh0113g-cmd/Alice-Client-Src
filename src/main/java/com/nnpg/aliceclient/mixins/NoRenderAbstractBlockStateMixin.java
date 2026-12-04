package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlockState.class)
public abstract class NoRenderAbstractBlockStateMixin {
   @Inject(method = "getModelOffset(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/Vec3d;", at = @At("HEAD"), cancellable = true)
   private void aliceclient$zeroModelOffset(BlockPos pos, CallbackInfoReturnable<Vec3d> cir) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noTextureRotations)) {
         cir.setReturnValue(Vec3d.ZERO);
         cir.cancel();
      }
   }
}
