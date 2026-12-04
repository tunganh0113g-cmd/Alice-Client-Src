package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/client/gui/hud/ChatHud$Interactable")
public abstract class BetterChatInteractableTextMixin {
   @Shadow
   @Final
   private DrawContext context;

   @Inject(method = "text(IFLnet/minecraft/text/OrderedText;)Z", at = @At("HEAD"))
   private void aliceclient$beforeText(int y, float opacity, OrderedText text, CallbackInfoReturnable<Boolean> cir) {
      BetterChatBridge.beforeDraw(this.context, text, y, opacity);
   }

   @ModifyArg(
      method = "text(IFLnet/minecraft/text/OrderedText;)Z",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/font/DrawnTextConsumer;text(Lnet/minecraft/client/font/Alignment;IILnet/minecraft/client/font/DrawnTextConsumer$Transformation;Lnet/minecraft/text/OrderedText;)V"
      ),
      index = 1
   )
   private int aliceclient$textOffset(int x) {
      return BetterChatBridge.modifyChatWidth(x);
   }
}
