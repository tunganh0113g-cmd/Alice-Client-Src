package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.render.item.property.numeric.CompassState;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CompassState.class)
public abstract class FreecamCompassStateMixin {
   @ModifyExpressionValue(
      method = "getBodyYaw(Lnet/minecraft/util/HeldItemContext;)F",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/HeldItemContext;getBodyYaw()F")
   )
   private static float aliceclient$cameraYaw(float original, HeldItemContext context) {
      return FreecamBridge.compassYaw(original, context);
   }

   @ModifyReturnValue(method = "getAngleTo(Lnet/minecraft/util/HeldItemContext;Lnet/minecraft/util/math/BlockPos;)D", at = @At("RETURN"))
   private static double aliceclient$cameraAngle(double original, HeldItemContext context, BlockPos target) {
      return FreecamBridge.compassAngle(original, context, target);
   }
}
