package com.nnpg.aliceclient.mixins.builtin;

import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerMoveC2SPacket.class)
public interface JesusPlayerMoveC2SPacketAccessorMixin {
   @Mutable
   @Accessor("y")
   void aliceclient$jesusSetY(double var1);

   @Mutable
   @Accessor("onGround")
   void aliceclient$jesusSetOnGround(boolean var1);
}
