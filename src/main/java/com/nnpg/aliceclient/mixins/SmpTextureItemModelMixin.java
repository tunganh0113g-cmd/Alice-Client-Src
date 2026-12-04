package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelManager.class)
public abstract class SmpTextureItemModelMixin {
   @ModifyVariable(method = "update", at = @At("HEAD"), argsOnly = true)
   private ItemStack aliceclient$smpItem(ItemStack stack) {
      return SmpTextureBridge.item(stack);
   }
}
