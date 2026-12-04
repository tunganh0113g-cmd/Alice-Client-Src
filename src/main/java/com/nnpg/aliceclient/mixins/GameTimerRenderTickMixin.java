package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.GameTimerBridge;
import net.minecraft.client.render.RenderTickCounter.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Dynamic.class)
public abstract class GameTimerRenderTickMixin {
   @Shadow
   private float dynamicDeltaTicks;

   @Inject(method = "beginRenderTick(J)I", at = @At(value = "FIELD", opcode = 181, target = "Lnet/minecraft/client/render/RenderTickCounter$Dynamic;lastTimeMillis:J"))
   private void aliceclient$scaleDeltaTicks(long timeMillis, CallbackInfoReturnable<Integer> cir) {
      double multiplier = GameTimerBridge.multiplier();
      if (multiplier != 1.0) {
         this.dynamicDeltaTicks = (float)(this.dynamicDeltaTicks * multiplier);
      }
   }
}
