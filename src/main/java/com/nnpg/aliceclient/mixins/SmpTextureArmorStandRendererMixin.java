package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.client.render.entity.ArmorStandEntityRenderer;
import net.minecraft.client.render.entity.state.ArmorStandEntityRenderState;
import net.minecraft.entity.decoration.ArmorStandEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorStandEntityRenderer.class)
public abstract class SmpTextureArmorStandRendererMixin {
   @Inject(method = "updateRenderState(Lnet/minecraft/entity/decoration/ArmorStandEntity;Lnet/minecraft/client/render/entity/state/ArmorStandEntityRenderState;F)V", at = @At("RETURN"))
   private void aliceclient$smpChest(ArmorStandEntity entity, ArmorStandEntityRenderState state, float delta, CallbackInfo ci) {
      state.equippedChestStack = SmpTextureBridge.item(state.equippedChestStack);
   }
}
