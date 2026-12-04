package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class NoRenderEntityMixin {
   @ModifyReturnValue(method = "isInvisibleTo(Lnet/minecraft/entity/player/PlayerEntity;)Z", at = @At("RETURN"))
   private boolean aliceclient$revealInvisible(boolean original, PlayerEntity viewer) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      return module == null ? original : module.revealInvisible(original);
   }

   @Inject(method = "isGlowing()Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noGlowing(CallbackInfoReturnable<Boolean> cir) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noGlowing)) {
         cir.setReturnValue(false);
         cir.cancel();
      }
   }
}
