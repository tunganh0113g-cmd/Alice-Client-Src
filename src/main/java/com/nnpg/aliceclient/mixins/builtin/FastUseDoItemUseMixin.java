package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.sugar.Local;
import com.nnpg.aliceclient.bridge.builtin.FastUseBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class FastUseDoItemUseMixin {
   @Inject(method = "doItemUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isItemEnabled(Lnet/minecraft/resource/featuretoggle/FeatureSet;)Z"))
   private void aliceclient$fastUseCooldown(CallbackInfo ci, @Local ItemStack stack) {
      FastUseBridge.onHandItem((MinecraftClient)this, stack);
   }
}
