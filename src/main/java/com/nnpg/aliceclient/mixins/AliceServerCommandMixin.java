package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.AliceServerBridge;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class AliceServerCommandMixin {
   @Inject(method = "sendChatCommand", at = @At("HEAD"), cancellable = true)
   private void aliceclient$communityCommand(String command, CallbackInfo callback) {
      if (AliceServerBridge.handleCommand(command)) {
         callback.cancel();
      }
   }
}
