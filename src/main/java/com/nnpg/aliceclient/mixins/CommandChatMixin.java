package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.core.command.CommandResult;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.utils.ChatUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public abstract class CommandChatMixin {
   @Inject(method = "sendMessage(Ljava/lang/String;Z)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$runCommand(String chatText, boolean addToHistory, CallbackInfo ci) {
      Commands commands = Commands.get();
      String prefix = commands.getPrefix();
      String text = chatText == null ? "" : chatText.trim();
      if (text.startsWith(prefix)) {
         ci.cancel();
         MinecraftClient client = MinecraftClient.getInstance();
         if (addToHistory && client.inGameHud != null) {
            client.inGameHud.getChatHud().addToMessageHistory(text);
         }

         CommandResult result = commands.dispatch(text.substring(prefix.length()));
         if (!result.ok()) {
            ChatUtils.error(result.error());
         }
      }
   }
}
