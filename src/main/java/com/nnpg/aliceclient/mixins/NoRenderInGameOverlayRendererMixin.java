package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public abstract class NoRenderInGameOverlayRendererMixin {
   @Inject(method = "renderFireOverlay(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/texture/Sprite;)V", at = @At("HEAD"), cancellable = true)
   private static void aliceclient$noFireOverlay(MatrixStack matrices, VertexConsumerProvider consumers, Sprite sprite, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noFireOverlay)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderUnderwaterOverlay(Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V", at = @At("HEAD"), cancellable = true)
   private static void aliceclient$noUnderwaterOverlay(MinecraftClient client, MatrixStack matrices, VertexConsumerProvider consumers, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noLiquidOverlay)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderInWallOverlay(Lnet/minecraft/client/texture/Sprite;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V", at = @At("HEAD"), cancellable = true)
   private static void aliceclient$noInWallOverlay(Sprite sprite, MatrixStack matrices, VertexConsumerProvider consumers, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noInWallOverlay)) {
         ci.cancel();
      }
   }
}
