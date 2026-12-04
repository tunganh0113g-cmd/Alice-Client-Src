package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.particle.BillboardParticleSubmittable;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/client/particle/FireworksSparkParticle$Explosion")
public abstract class NoRenderFireworkExplosionMixin {
   @Inject(method = "render(Lnet/minecraft/client/particle/BillboardParticleSubmittable;Lnet/minecraft/client/render/Camera;F)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noExplosion(BillboardParticleSubmittable submittable, Camera camera, float tickProgress, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noFireworkExplosions)) {
         ci.cancel();
      }
   }
}
