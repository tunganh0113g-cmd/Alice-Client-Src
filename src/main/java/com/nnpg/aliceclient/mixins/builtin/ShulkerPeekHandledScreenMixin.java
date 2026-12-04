package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.ShulkerPeekBridge;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class ShulkerPeekHandledScreenMixin {
   @Shadow
   protected int x;
   @Shadow
   protected int y;
   @Shadow
   protected int backgroundWidth;
   @Shadow
   protected int backgroundHeight;
   @Shadow
   protected Slot focusedSlot;

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"))
   private void aliceclient$drawShulkerPeek(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
      ShulkerPeekBridge.render((HandledScreen<?>)this, ctx, mouseX, mouseY, this.x, this.y, this.backgroundWidth, this.backgroundHeight, this.focusedSlot);
   }

   @Inject(method = "mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$clickShulkerPeek(Click click, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
      if (ShulkerPeekBridge.click((HandledScreen<?>)this, click.x(), click.y(), click.button())) {
         cir.setReturnValue(true);
      }
   }
}
