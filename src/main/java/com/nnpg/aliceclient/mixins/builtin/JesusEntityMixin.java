package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.JesusBridge;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class JesusEntityMixin {
   @Inject(method = "onBubbleColumnSurfaceCollision", at = @At("HEAD"))
   private void aliceclient$jesusBubbleSurface(boolean drag, BlockPos pos, CallbackInfo ci) {
      JesusBridge.onBubbleColumn((Entity)this);
   }

   @Inject(method = "onBubbleColumnCollision", at = @At("HEAD"))
   private void aliceclient$jesusBubble(boolean drag, CallbackInfo ci) {
      JesusBridge.onBubbleColumn((Entity)this);
   }
}
