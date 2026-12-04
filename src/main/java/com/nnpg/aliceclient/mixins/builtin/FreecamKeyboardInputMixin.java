package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class FreecamKeyboardInputMixin {
   @Inject(method = "tick", at = @At("TAIL"))
   private void aliceclient$staySneaking(CallbackInfo ci) {
      if (FreecamBridge.staySneaking()) {
         Input input = (Input)this;
         PlayerInput current = input.playerInput;
         if (!current.sneak()) {
            input.playerInput = new PlayerInput(current.forward(), current.backward(), current.left(), current.right(), current.jump(), true, current.sprint());
         }
      }
   }
}
