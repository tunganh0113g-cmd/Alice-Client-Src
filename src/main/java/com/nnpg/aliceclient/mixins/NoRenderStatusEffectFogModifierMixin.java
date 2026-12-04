package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.fog.StatusEffectFogModifier;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(StatusEffectFogModifier.class)
public abstract class NoRenderStatusEffectFogModifierMixin {
   @Shadow
   public abstract RegistryEntry<StatusEffect> getStatusEffect();

   @ModifyReturnValue(method = "shouldApply(Lnet/minecraft/block/enums/CameraSubmersionType;Lnet/minecraft/entity/Entity;)Z", at = @At("RETURN"))
   private boolean aliceclient$noEffectFog(boolean original) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      return module == null ? original : module.fogApplies(original, this.getStatusEffect());
   }
}
