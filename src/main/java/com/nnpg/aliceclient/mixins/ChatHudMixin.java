package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.ReceiveMessageEvent;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public abstract class ChatHudMixin {
   @Inject(method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onAddMessage(
      Text message,
      @Nullable MessageSignatureData signature,
      @Nullable MessageIndicator indicator,
      CallbackInfo ci,
      @Local(argsOnly = true) LocalRef<Text> messageRef,
      @Local(argsOnly = true) LocalRef<MessageIndicator> indicatorRef
   ) {
      ReceiveMessageEvent event = AliceClient.EVENT_BUS.post(ReceiveMessageEvent.get(message, indicator, 0));
      if (event.isCancelled()) {
         ci.cancel();
      } else {
         if (event.isModified()) {
            messageRef.set(event.getMessage());
            indicatorRef.set(event.getIndicator());
         }
      }
   }
}
