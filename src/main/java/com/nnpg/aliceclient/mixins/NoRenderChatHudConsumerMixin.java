package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.gui.hud.MessageIndicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net/minecraft/client/gui/hud/ChatHud$1")
public abstract class NoRenderChatHudConsumerMixin {
   @ModifyExpressionValue(
      method = "accept(Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;IF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;comp_897()Lnet/minecraft/client/gui/hud/MessageIndicator;")
   )
   private MessageIndicator aliceclient$noSignatureIndicator(MessageIndicator original) {
      return NoRenderBridge.is(NoRenderBridge.Owner::noMessageSignatureIndicator) ? null : original;
   }
}
