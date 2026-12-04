package com.nnpg.aliceclient.mixins.builtin;

import net.minecraft.entity.effect.StatusEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(StatusEffectInstance.class)
public interface FullbrightStatusEffectInstanceMixin {
   @Accessor("duration")
   void aliceclient$setDuration(int var1);
}
