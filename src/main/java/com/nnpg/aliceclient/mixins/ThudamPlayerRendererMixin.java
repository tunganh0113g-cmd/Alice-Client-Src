package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.ThudamBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class ThudamPlayerRendererMixin {
   @Inject(method = "setupTransforms(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;FF)V", at = @At("TAIL"))
   private void aliceclient$thudamLieDown(PlayerEntityRenderState state, MatrixStack matrices, float bodyYaw, float baseHeight, CallbackInfo ci) {
      if (state != null && matrices != null && ThudamBridge.isActive()) {
         MinecraftClient client = MinecraftClient.getInstance();
         ClientPlayerEntity player = client.player;
         if (player != null && player.getId() == state.id) {
            float[] pose = ThudamBridge.pose(state.id);
            if (pose != null && pose.length >= 34 && !(pose[30] <= 0.02F)) {
               matrices.translate(0.0F, 0.92F, 0.0F);
               matrices.multiply(RotationAxis.POSITIVE_X.rotation(pose[30]));
               matrices.translate(pose[31], pose[32], pose[33]);
            }
         }
      }
   }
}
