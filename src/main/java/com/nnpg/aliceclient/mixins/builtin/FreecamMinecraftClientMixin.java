package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MinecraftClient.class)
public abstract class FreecamMinecraftClientMixin {
   @ModifyVariable(method = "handleBlockBreaking(Z)V", at = @At("HEAD"), argsOnly = true)
   private boolean aliceclient$freecamNoBreaking(boolean breaking) {
      return breaking && !FreecamBridge.blocksBreaking();
   }
}
