package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpItemBridge;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(DrawContext.class)
public abstract class SmpItemDrawContextMixin {
   @ModifyVariable(method = "drawStackCount", at = @At("HEAD"), argsOnly = true)
   private String aliceclient$smpCount(String label, TextRenderer renderer, ItemStack stack, int x, int y, String original) {
      return SmpItemBridge.countLabel(stack, label);
   }
}
