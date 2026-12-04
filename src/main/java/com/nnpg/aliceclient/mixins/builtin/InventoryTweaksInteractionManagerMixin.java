package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.InventoryTweaksBridge;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class InventoryTweaksInteractionManagerMixin {
   @Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true)
   private void aliceclient$antiDropClick(int syncId, int slotId, int button, SlotActionType actionType, PlayerEntity player, CallbackInfo ci) {
      ScreenHandler handler = player.currentScreenHandler;
      ItemStack slotStack = slotId >= 0 && slotId < handler.slots.size() ? handler.getSlot(slotId).getStack() : ItemStack.EMPTY;
      if (InventoryTweaksBridge.blockClick(slotId, actionType, slotStack, handler.getCursorStack())) {
         ci.cancel();
      }
   }

   @Inject(method = "dropCreativeStack", at = @At("HEAD"), cancellable = true)
   private void aliceclient$antiDropCreative(ItemStack stack, CallbackInfo ci) {
      if (InventoryTweaksBridge.blockDrop(stack)) {
         ci.cancel();
      }
   }

   @Inject(method = "interactEntity", at = @At("HEAD"), cancellable = true)
   private void aliceclient$antiDropFrame(PlayerEntity player, Entity entity, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
      if (InventoryTweaksBridge.blockFrame(entity, player.getStackInHand(hand))) {
         cir.setReturnValue(ActionResult.FAIL);
      }
   }
}
