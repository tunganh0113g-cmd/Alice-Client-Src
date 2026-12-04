package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.JesusBridge;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class JesusLivingEntityMixin {
   @Inject(method = "canWalkOnFluid", at = @At("RETURN"), cancellable = true)
   private void aliceclient$jesusCanWalkOnFluid(FluidState fluid, CallbackInfoReturnable<Boolean> cir) {
      cir.setReturnValue(JesusBridge.canWalkOnFluid((LivingEntity)this, fluid, cir.getReturnValueZ()));
   }
}
