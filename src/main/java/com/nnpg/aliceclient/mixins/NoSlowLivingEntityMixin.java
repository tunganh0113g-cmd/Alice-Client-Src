package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.nnpg.aliceclient.bridge.NoSlowBridge;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class NoSlowLivingEntityMixin {
   @WrapOperation(method = "travelMidAir", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;getSlipperiness()F"))
   private float aliceclient$slimeFriction(Block block, Operation<Float> original) {
      return NoSlowBridge.slimeFriction((Entity)this, block, (Float)original.call(new Object[]{block}));
   }
}
