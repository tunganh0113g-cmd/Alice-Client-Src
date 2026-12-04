package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.InventoryTweaksBridge;
import net.minecraft.client.gui.tooltip.BundleTooltipSubmenuHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BundleTooltipSubmenuHandler.class)
public abstract class InventoryTweaksBundleMixin {
   @Redirect(
      method = {"onScroll", "sendPacket"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/item/BundleItem;getNumberOfStacksShown(Lnet/minecraft/item/ItemStack;)I")
   )
   private int aliceclient$uncapBundle(ItemStack stack) {
      if (!InventoryTweaksBridge.uncapBundleScroll()) {
         return BundleItem.getNumberOfStacksShown(stack);
      }

      BundleContentsComponent contents = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
      return contents == null ? 0 : contents.size();
   }
}
