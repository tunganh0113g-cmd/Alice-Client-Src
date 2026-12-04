package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BaseDiggerBridge;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MinecraftClient.class)
public abstract class BaseDiggerMinecraftClientMixin {
   @ModifyVariable(method = "handleBlockBreaking(Z)V", at = @At("HEAD"), argsOnly = true)
   private boolean aliceclient$baseDiggerOwnsBreaking(boolean breaking) {
      return breaking && !BaseDiggerBridge.blocksHeldMining();
   }
}
