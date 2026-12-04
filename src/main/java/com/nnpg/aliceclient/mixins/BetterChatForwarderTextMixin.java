package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(targets = "net/minecraft/client/gui/hud/ChatHud$Forwarder")
public abstract class BetterChatForwarderTextMixin {
   @ModifyArg(
      method = "text(IFLnet/minecraft/text/OrderedText;)Z",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/DrawnTextConsumer;text(Lnet/minecraft/client/font/Alignment;IILnet/minecraft/text/OrderedText;)V"),
      index = 1
   )
   private int aliceclient$textOffset(int x) {
      return BetterChatBridge.modifyChatWidth(x);
   }
}
