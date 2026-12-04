package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.JesusBridge;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PowderSnowBlock.class)
public abstract class JesusPowderSnowBlockMixin {
   @Inject(method = "canWalkOnPowderSnow", at = @At("RETURN"), cancellable = true)
   private static void aliceclient$jesusCanWalkOnPowderSnow(Entity entity, CallbackInfoReturnable<Boolean> cir) {
      cir.setReturnValue(JesusBridge.walksOnPowderSnow(entity, cir.getReturnValueZ()));
   }
}
