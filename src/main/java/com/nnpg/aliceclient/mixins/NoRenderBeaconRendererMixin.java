package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.block.entity.BeaconBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BeaconBlockEntityRenderer.class)
public abstract class NoRenderBeaconRendererMixin {
   @Inject(method = "renderBeam(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;FFIII)V", at = @At("HEAD"), cancellable = true)
   private static void aliceclient$noBeam(
      MatrixStack matrices, OrderedRenderCommandQueue queue, float scale, float rotationDegrees, int minHeight, int maxHeight, int color, CallbackInfo ci
   ) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noBeaconBeams)) {
         ci.cancel();
      }
   }

   @Inject(
      method = "renderBeam(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/util/Identifier;FFIIIFF)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void aliceclient$noTexturedBeam(
      MatrixStack matrices,
      OrderedRenderCommandQueue queue,
      Identifier texture,
      float scale,
      float rotationDegrees,
      int minHeight,
      int maxHeight,
      int color,
      float innerRadius,
      float outerRadius,
      CallbackInfo ci
   ) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noBeaconBeams)) {
         ci.cancel();
      }
   }
}
