package com.nnpg.aliceclient.mixins.builtin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MinecraftClient.class)
public interface FastUseMinecraftClientMixin {
   @Accessor("itemUseCooldown")
   void aliceclient$setItemUseCooldown(int var1);
}
