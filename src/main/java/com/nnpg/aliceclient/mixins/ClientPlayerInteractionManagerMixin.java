package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.AttackEntityEvent;
import com.nnpg.aliceclient.core.event.events.InteractBlockEvent;
import com.nnpg.aliceclient.core.event.events.InteractItemEvent;
import com.nnpg.aliceclient.core.event.events.StartBreakingBlockEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
   @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
      if (AliceClient.EVENT_BUS.post(AttackEntityEvent.get(target)).isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onInteractBlock(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult, CallbackInfoReturnable<ActionResult> cir) {
      Hand eventHand = player.getMainHandStack().isEmpty() ? Hand.OFF_HAND : hand;
      if (AliceClient.EVENT_BUS.post(InteractBlockEvent.get(eventHand, hitResult)).isCancelled()) {
         cir.setReturnValue(ActionResult.FAIL);
      }
   }

   @Inject(method = "interactItem", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onInteractItem(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
      InteractItemEvent event = AliceClient.EVENT_BUS.post(InteractItemEvent.get(hand));
      if (event.toReturn != null) {
         cir.setReturnValue(event.toReturn);
      }
   }

   @Inject(method = "attackBlock", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onAttackBlock(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
      if (AliceClient.EVENT_BUS.post(StartBreakingBlockEvent.get(pos, direction)).isCancelled()) {
         cir.setReturnValue(false);
      }
   }
}
