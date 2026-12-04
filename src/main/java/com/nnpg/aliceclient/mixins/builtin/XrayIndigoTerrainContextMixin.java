package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import net.fabricmc.fabric.impl.client.indigo.renderer.mesh.MutableQuadViewImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net/fabricmc/fabric/impl/client/indigo/renderer/render/AbstractTerrainRenderContext", remap = false)
public abstract class XrayIndigoTerrainContextMixin {
   @Inject(
      method = "bufferQuad(Lnet/fabricmc/fabric/impl/client/indigo/renderer/mesh/MutableQuadViewImpl;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0,
      remap = false
   )
   private void aliceclient$xrayQuadAlpha(MutableQuadViewImpl quad, CallbackInfo ci) {
      int alpha = XrayBridge.blockAlpha();
      if (alpha != -1) {
         if (alpha == 0) {
            ci.cancel();
         } else {
            for (int vertex = 0; vertex < 4; vertex++) {
               quad.color(vertex, XrayBridge.withAlpha(quad.color(vertex), alpha));
            }
         }
      }
   }
}
