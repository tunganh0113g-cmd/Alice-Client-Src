package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import java.util.List;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class BetterChatNetworkHandlerMixin {
   @Inject(method = "sendChatMessage(Ljava/lang/String;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onSendChat(String content, CallbackInfo ci, @Local(argsOnly = true) LocalRef<String> textRef) {
      if (!BetterChatBridge.bypassing()) {
         List<String> parts = BetterChatBridge.transformOutgoing(content);
         if (parts == null) {
            ci.cancel();
         } else if (parts.size() == 1) {
            if (!parts.get(0).equals(content)) {
               textRef.set(parts.get(0));
            }
         } else {
            ci.cancel();
            BetterChatBridge.sendUnfiltered((ClientPlayNetworkHandler)this, parts);
         }
      }
   }
}
