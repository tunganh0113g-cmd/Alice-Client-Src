package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InGameHud.class)
public abstract class BetterChatInGameHudMixin {
   @WrapOperation(method = "clear()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V"))
   private void aliceclient$clearChat(ChatHud chat, boolean clearHistory, Operation<Void> original) {
      if (!BetterChatBridge.keepHistory()) {
         original.call(new Object[]{chat, clearHistory});
      }
   }
}
