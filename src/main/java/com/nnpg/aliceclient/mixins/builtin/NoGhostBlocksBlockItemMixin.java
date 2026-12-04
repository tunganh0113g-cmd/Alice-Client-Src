package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.builtin.NoGhostBlocksBridge;
import net.minecraft.block.BlockState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public abstract class NoGhostBlocksBlockItemMixin {
   @Shadow
   protected abstract BlockState getPlacementState(ItemPlacementContext var1);

   @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;Lnet/minecraft/block/BlockState;)Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noGhostPlace(ItemPlacementContext context, BlockState state, CallbackInfoReturnable<Boolean> cir) {
      if (NoGhostBlocksBridge.ghostPlacement(context)) {
         cir.setReturnValue(true);
      }
   }

   @ModifyExpressionValue(
      method = "place(Lnet/minecraft/item/ItemPlacementContext;)Lnet/minecraft/util/ActionResult;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getBlockState(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;")
   )
   private BlockState aliceclient$noGhostPlacedState(BlockState worldState, ItemPlacementContext context) {
      if (!NoGhostBlocksBridge.ghostPlacement(context)) {
         return worldState;
      }

      BlockState placed = this.getPlacementState(context);
      return placed == null ? worldState : placed;
   }
}
