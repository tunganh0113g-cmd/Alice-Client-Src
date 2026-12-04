package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.builtin.NoFallBridge;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class NoFallEntityMixin {
   @ModifyReturnValue(method = "bypassesLandingEffects", at = @At("RETURN"))
   private boolean aliceclient$noFallCancelBounce(boolean vanilla) {
      return vanilla || NoFallBridge.cancelsBounce((Entity)this);
   }
}
