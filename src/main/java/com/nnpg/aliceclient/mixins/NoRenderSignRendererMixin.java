package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.block.entity.AbstractSignBlockEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AbstractSignBlockEntityRenderer.class)
public abstract class NoRenderSignRendererMixin {
   @ModifyConstant(
      method = "renderText(Lnet/minecraft/client/render/block/entity/state/SignBlockEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Z)V",
      constant = @Constant(intValue = 4, ordinal = 1)
   )
   private int aliceclient$noSignText(int original) {
      return NoRenderBridge.is(NoRenderBridge.Owner::noSignText) ? 0 : original;
   }
}
