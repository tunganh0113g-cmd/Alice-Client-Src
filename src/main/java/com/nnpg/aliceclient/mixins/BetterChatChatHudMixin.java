package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ChatHud.class)
public abstract class BetterChatChatHudMixin {
   @ModifyConstant(method = "addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", constant = @Constant(intValue = 100))
   private int aliceclient$messageLimit(int limit) {
      return BetterChatBridge.chatLimit(limit);
   }

   @ModifyConstant(method = "addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", constant = @Constant(intValue = 100))
   private int aliceclient$rowLimit(int limit) {
      return BetterChatBridge.chatLimit(limit);
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/gui/hud/ChatHud$Backend;IIZ)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;ceil(F)I")
   )
   private int aliceclient$backgroundWidth(int width) {
      return BetterChatBridge.modifyChatWidth(width);
   }
}
