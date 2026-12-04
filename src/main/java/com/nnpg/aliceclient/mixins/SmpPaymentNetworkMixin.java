package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpPaymentBridge;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class SmpPaymentNetworkMixin {
   @Inject(method = {"sendChatCommand", "sendChatMessage"}, at = @At("HEAD"), cancellable = true)
   private void aliceclient$localPayment(String content, CallbackInfo ci) {
      if (SmpPaymentBridge.consume(content)) {
         ci.cancel();
      }
   }

   @Inject(method = "onCommandSuggestions", at = @At("HEAD"), cancellable = true)
   private void aliceclient$ownedSuggestions(CommandSuggestionsS2CPacket packet, CallbackInfo ci) {
      if (SmpPaymentBridge.suggestions((ClientPlayNetworkHandler)this, packet)) {
         ci.cancel();
      }
   }
}
