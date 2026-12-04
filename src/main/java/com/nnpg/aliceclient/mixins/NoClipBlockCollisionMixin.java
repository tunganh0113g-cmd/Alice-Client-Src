package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.nnpg.aliceclient.bridge.NoClipBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockCollisionSpliterator;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BlockCollisionSpliterator.class, priority = 1100)
public abstract class NoClipBlockCollisionMixin {
   @WrapOperation(
      method = "computeNext",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/BlockView;getBlockState(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;")
   )
   private BlockState aliceclient$noClipCollision(BlockView instance, BlockPos blockPos, Operation<BlockState> original) {
      BlockState state = (BlockState)original.call(new Object[]{instance, blockPos});
      return NoClipBridge.shouldIgnoreCollision(blockPos) ? Blocks.AIR.getDefaultState() : state;
   }
}
