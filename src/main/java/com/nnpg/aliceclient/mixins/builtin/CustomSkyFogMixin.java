package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.builtin.SkyBridge;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.dimension.DimensionType.Skybox;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FogRenderer.class)
public abstract class CustomSkyFogMixin {
   @ModifyReturnValue(method = "getFogColor(Lnet/minecraft/client/render/Camera;FLnet/minecraft/client/world/ClientWorld;IF)Lorg/joml/Vector4f;", at = @At("RETURN"))
   private Vector4f aliceclient$customFog(Vector4f original, Camera camera, float tickDelta, ClientWorld world, int viewDistance, float skyDarkness) {
      if (original != null && world != null && camera.getSubmersionType() == CameraSubmersionType.NONE && world.getDimension().skybox() == Skybox.OVERWORLD) {
         int vanilla = Math.round(original.x * 255.0F) << 16 | Math.round(original.y * 255.0F) << 8 | Math.round(original.z * 255.0F);
         int rgb = SkyBridge.fog(vanilla);
         return rgb < 0 ? original : new Vector4f((rgb >> 16 & 0xFF) / 255.0F, (rgb >> 8 & 0xFF) / 255.0F, (rgb & 0xFF) / 255.0F, original.w);
      } else {
         return original;
      }
   }
}
