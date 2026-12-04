package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.InventoryTweaksBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class InventoryTweaksHandledScreenMixin extends Screen {
   @Shadow
   protected int x;
   @Shadow
   protected int y;
   @Shadow
   private boolean doubleClicking;

   protected InventoryTweaksHandledScreenMixin(Text title) {
      super(title);
   }

   @Shadow
   private Slot getSlotAt(double mouseX, double mouseY) {
      throw new AssertionError();
   }

   @Shadow
   protected abstract void onMouseClick(Slot var1, int var2, int var3, SlotActionType var4);

   @Inject(method = "init()V", at = @At("TAIL"))
   private void aliceclient$addStealDumpButtons(CallbackInfo ci) {
      InventoryTweaksBridge.addButtons(
         (HandledScreen<?>)this,
         this.x,
         this.y,
         (label, bx, by, width, height, onPress) -> this.addDrawableChild(
            ButtonWidget.builder(Text.literal(label), button -> onPress.run()).dimensions(bx, by, width, height).build()
         )
      );
   }

   @Inject(method = "mouseDragged(Lnet/minecraft/client/gui/Click;DD)Z", at = @At("TAIL"))
   private void aliceclient$shiftDragMove(Click click, double deltaX, double deltaY, CallbackInfoReturnable<Boolean> cir) {
      if (click.button() == 0 && !this.doubleClicking && InventoryTweaksBridge.shiftDragMove()) {
         if (MinecraftClient.getInstance().isShiftPressed()) {
            Slot slot = this.getSlotAt(click.x(), click.y());
            if (slot != null && slot.hasStack()) {
               this.onMouseClick(slot, slot.id, 0, SlotActionType.QUICK_MOVE);
            }
         }
      }
   }
}
