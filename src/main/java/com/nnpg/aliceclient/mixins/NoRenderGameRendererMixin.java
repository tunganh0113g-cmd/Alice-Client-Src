package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class NoRenderGameRendererMixin {
   @ModifyExpressionValue(method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(FF)F"))
   private float aliceclient$noNauseaWobble(float original) {
      return NoRenderBridge.is(NoRenderBridge.Owner::noNausea) ? 0.0F : original;
   }

   @Inject(method = "showFloatingItem(Lnet/minecraft/item/ItemStack;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noTotemAnimation(ItemStack stack, CallbackInfo ci) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      if (module != null && module.hidesTotemAnimation(stack)) {
         ci.cancel();
      }
   }
}
