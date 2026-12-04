package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.MouseClickEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
   @Shadow
   @Final
   private MinecraftClient client;

   @Shadow
   public abstract double getScaledX(Window var1);

   @Shadow
   public abstract double getScaledY(Window var1);

   @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onMouseButton(long window, MouseInput input, int action, CallbackInfo ci) {
      Window gameWindow = this.client.getWindow();
      Click click = new Click(this.getScaledX(gameWindow), this.getScaledY(gameWindow), input);
      if (AliceClient.EVENT_BUS.post(MouseClickEvent.get(click, KeyAction.get(action))).isCancelled()) {
         ci.cancel();
      }
   }
}
