package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.core.event.events.SafeWalkClipAtLedgeEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class SafeWalkPlayerEntityMixin {
   @Inject(method = "clipAtLedge", at = @At("HEAD"), cancellable = true)
   private void aliceclient$clipAtLedge(CallbackInfoReturnable<Boolean> cir) {
      if (this == MinecraftClient.getInstance().player) {
         SafeWalkClipAtLedgeEvent event = AliceClient.EVENT_BUS.post(SafeWalkClipAtLedgeEvent.get(SafeWalkBridge.inPreMove()));
         if (event.isSet()) {
            cir.setReturnValue(event.clip());
         }
      }
   }
}
