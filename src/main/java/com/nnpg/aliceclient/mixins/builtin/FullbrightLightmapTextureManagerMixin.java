package com.nnpg.aliceclient.mixins.builtin;

import com.mojang.blaze3d.textures.GpuTexture;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.util.profiler.Profilers;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapTextureManager.class)
public abstract class FullbrightLightmapTextureManagerMixin {
   @Shadow
   @Final
   private GpuTexture glTexture;

   @Inject(
      method = "update(F)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiler/Profiler;push(Ljava/lang/String;)V", shift = Shift.AFTER),
      cancellable = true
   )
   private void aliceclient$whiteLightmap(CallbackInfo ci) {
      if (FullbrightBridge.whiteLightmap(this.glTexture)) {
         Profilers.get().pop();
         ci.cancel();
      }
   }
}
