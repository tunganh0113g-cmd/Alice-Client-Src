package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.ItemReplacementBridge;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelManager.class)
public abstract class ItemReplacementItemModelMixin {
   @ModifyVariable(method = "update", at = @At("HEAD"), argsOnly = true)
   private ItemStack aliceclient$replacedItem(ItemStack stack) {
      return ItemReplacementBridge.shown(stack);
   }
}
