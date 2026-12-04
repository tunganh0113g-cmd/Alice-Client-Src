package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class SmpTextureItemStackMixin {
   @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
   private void aliceclient$smpName(CallbackInfoReturnable<Text> cir) {
      cir.setReturnValue(SmpTextureBridge.name((ItemStack)this, (Text)cir.getReturnValue()));
   }

   @Inject(method = "getTooltip", at = @At("RETURN"), cancellable = true)
   private void aliceclient$smpTooltip(CallbackInfoReturnable<List<Text>> cir) {
      cir.setReturnValue(SmpTextureBridge.tooltip((ItemStack)this, (List<Text>)cir.getReturnValue()));
   }
}
