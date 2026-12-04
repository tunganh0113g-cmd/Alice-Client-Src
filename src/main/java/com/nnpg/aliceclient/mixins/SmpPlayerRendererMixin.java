package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpPlayerBridge;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntityRenderer.class)
public abstract class SmpPlayerRendererMixin {
   @Inject(method = "hasLabel(Lnet/minecraft/entity/PlayerLikeEntity;D)Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$smpShowLabel(PlayerLikeEntity player, double distance, CallbackInfoReturnable<Boolean> cir) {
      Boolean override = SmpPlayerBridge.labelVisible(player, distance);
      if (override != null) {
         cir.setReturnValue(override);
      }
   }

   @Inject(method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("RETURN"))
   private void aliceclient$smpRenderState(PlayerLikeEntity player, PlayerEntityRenderState state, float delta, CallbackInfo ci) {
      state.displayName = SmpPlayerBridge.label(player, state.displayName);
      if (SmpPlayerBridge.isDummy(player)) {
         state.hatVisible = true;
         state.jacketVisible = true;
         state.leftPantsLegVisible = true;
         state.rightPantsLegVisible = true;
         state.leftSleeveVisible = true;
         state.rightSleeveVisible = true;
      }
   }
}
