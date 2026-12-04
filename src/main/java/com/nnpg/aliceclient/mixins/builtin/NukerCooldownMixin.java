package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.NukerBridge;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class NukerCooldownMixin {
   @ModifyConstant(method = "attackBlock", constant = @Constant(intValue = 5), require = 1)
   private int aliceclient$nukerAttackCooldown(int vanilla) {
      return NukerBridge.breakCooldown(vanilla);
   }

   @ModifyConstant(method = "updateBlockBreakingProgress", constant = @Constant(intValue = 5), require = 2)
   private int aliceclient$nukerProgressCooldown(int vanilla) {
      return NukerBridge.breakCooldown(vanilla);
   }
}
