package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import java.util.List;
import net.minecraft.client.render.MapRenderState;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.MapRenderState.Decoration;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MapRenderer.class)
public abstract class NoRenderMapRendererMixin {
   @Inject(method = "draw(Lnet/minecraft/client/render/MapRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ZI)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noMapContents(
      MapRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, boolean renderDecorations, int light, CallbackInfo ci
   ) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noMapContents)) {
         ci.cancel();
      }
   }

   @ModifyExpressionValue(
      method = "draw(Lnet/minecraft/client/render/MapRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ZI)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/MapRenderState;decorations:Ljava/util/List;")
   )
   private List<Decoration> aliceclient$noMapMarkers(List<Decoration> original) {
      return NoRenderBridge.is(NoRenderBridge.Owner::noMapMarkers) ? List.of() : original;
   }
}
