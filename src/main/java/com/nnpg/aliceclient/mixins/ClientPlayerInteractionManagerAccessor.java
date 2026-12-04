package com.nnpg.aliceclient.mixins;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerAccessor {
   @Invoker("syncSelectedSlot")
   void aliceclient$syncSelectedSlot();

   @Accessor("currentBreakingProgress")
   float aliceclient$getBreakingProgress();

   @Accessor("currentBreakingProgress")
   void aliceclient$setBreakingProgress(float var1);

   @Accessor("currentBreakingPos")
   BlockPos aliceclient$getBreakingPos();
}
