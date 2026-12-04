package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ChatScreen.class)
public abstract class BetterChatChatScreenMixin {
   @ModifyArg(method = "init()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/TextFieldWidget;setMaxLength(I)V"), index = 0)
   private int aliceclient$inputLength(int length) {
      return BetterChatBridge.chatInputLimit(length);
   }
}
