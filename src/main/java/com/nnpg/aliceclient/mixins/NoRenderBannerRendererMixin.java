package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.render.block.entity.model.BannerBlockModel;
import net.minecraft.client.render.block.entity.state.BannerBlockEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerBlockEntityRenderer.class)
public abstract class NoRenderBannerRendererMixin {
   @Shadow
   @Final
   private SpriteHolder materials;
   @Shadow
   @Final
   private BannerBlockModel standingModel;
   @Shadow
   @Final
   private BannerBlockModel wallModel;

   @Inject(
      method = "render(Lnet/minecraft/client/render/block/entity/state/BannerBlockEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void aliceclient$bannerMode(
      BannerBlockEntityRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState camera, CallbackInfo ci
   ) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      if (module != null) {
         switch (module.getBannerRenderMode()) {
            case None:
               ci.cancel();
               break;
            case Pillar:
               module.drawBannerPillar(this.materials, matrices, queue, state, state.standing ? this.standingModel : this.wallModel);
               ci.cancel();
         }
      }
   }
}
