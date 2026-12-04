package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class SmpTexturePlayerRendererMixin {
   @Inject(method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("RETURN"))
   private void aliceclient$smpChest(PlayerLikeEntity entity, PlayerEntityRenderState state, float delta, CallbackInfo ci) {
      state.equippedChestStack = SmpTextureBridge.item(state.equippedChestStack);
   }
}
