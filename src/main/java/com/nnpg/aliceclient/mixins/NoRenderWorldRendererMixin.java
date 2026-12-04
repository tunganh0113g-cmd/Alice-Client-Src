package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.client.render.WorldBorderRendering;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.state.WeatherRenderState;
import net.minecraft.client.render.state.WorldBorderRenderState;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WorldRenderer.class)
public abstract class NoRenderWorldRendererMixin {
   @WrapOperation(
      method = "method_62216(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;IF)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WeatherRendering;renderPrecipitation(Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/client/render/state/WeatherRenderState;)V"
      )
   )
   private void aliceclient$noWeather(WeatherRendering weather, VertexConsumerProvider consumers, Vec3d pos, WeatherRenderState state, Operation<Void> original) {
      if (!NoRenderBridge.is(NoRenderBridge.Owner::noWeather)) {
         original.call(new Object[]{weather, consumers, pos, state});
      }
   }

   @WrapOperation(
      method = "method_62216(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;IF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/WorldBorderRendering;render(Lnet/minecraft/client/render/state/WorldBorderRenderState;Lnet/minecraft/util/math/Vec3d;DD)V")
   )
   private void aliceclient$noWorldBorder(
      WorldBorderRendering border, WorldBorderRenderState state, Vec3d pos, double distance, double warning, Operation<Void> original
   ) {
      if (!NoRenderBridge.is(NoRenderBridge.Owner::noWorldBorder)) {
         original.call(new Object[]{border, state, pos, distance, warning});
      }
   }

   @ModifyReturnValue(method = "hasBlindnessOrDarkness(Lnet/minecraft/client/render/Camera;)Z", at = @At("RETURN"))
   private boolean aliceclient$skyWithEffects(boolean original, Camera camera) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      return module == null ? original : module.skyHidden(original, camera.getFocusedEntity());
   }
}
