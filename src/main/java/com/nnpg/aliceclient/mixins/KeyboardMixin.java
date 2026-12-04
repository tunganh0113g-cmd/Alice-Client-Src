package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.KeyEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.keybind.KeyModifiers;
import net.minecraft.client.Keyboard;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
   @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onKey(long window, int action, KeyInput input, CallbackInfo ci) {
      if (input.key() != -1) {
         int modifiers = KeyModifiers.normalize(input.key(), action, input.modifiers());
         KeyEvent event = KeyEvent.get(new KeyInput(input.key(), input.scancode(), modifiers), KeyAction.get(action));
         if (AliceClient.EVENT_BUS.post(event).isCancelled()) {
            ci.cancel();
         }
      }
   }
}
