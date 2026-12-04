package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.AliceServerBridge;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class AliceServerNametagMixin {
   @Inject(method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("RETURN"))
   private void aliceclient$communityName(PlayerLikeEntity player, PlayerEntityRenderState state, float delta, CallbackInfo callback) {
      state.displayName = AliceServerBridge.nametag(player.getUuid(), state.displayName);
   }
}
