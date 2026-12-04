package com.nnpg.aliceclient.mixins;

import com.mojang.authlib.GameProfile;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import java.time.Instant;
import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.network.message.MessageType.Parameters;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MessageHandler.class)
public abstract class BetterChatMessageHandlerMixin {
   @Inject(
      method = "processChatMessageInternal(Lnet/minecraft/network/message/MessageType$Parameters;Lnet/minecraft/network/message/SignedMessage;Lnet/minecraft/text/Text;Lcom/mojang/authlib/GameProfile;ZLjava/time/Instant;)Z",
      at = @At("HEAD")
   )
   private void aliceclient$beginChat(
      Parameters params,
      SignedMessage message,
      Text decorated,
      GameProfile sender,
      boolean onlyShowSecureChat,
      Instant receptionTimestamp,
      CallbackInfoReturnable<Boolean> cir
   ) {
      BetterChatBridge.beginChat(sender);
   }

   @Inject(
      method = "processChatMessageInternal(Lnet/minecraft/network/message/MessageType$Parameters;Lnet/minecraft/network/message/SignedMessage;Lnet/minecraft/text/Text;Lcom/mojang/authlib/GameProfile;ZLjava/time/Instant;)Z",
      at = @At("RETURN")
   )
   private void aliceclient$endChat(CallbackInfoReturnable<Boolean> cir) {
      BetterChatBridge.endChat();
   }
}
