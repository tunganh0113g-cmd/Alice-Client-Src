package com.nnpg.aliceclient.mixins;

import java.util.Optional;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ExplosionS2CPacket.class)
public interface ExplosionS2CPacketAccessor {
   @Mutable
   @Accessor("comp_2884")
   void aliceclient$setPlayerKnockback(Optional<Vec3d> var1);
}
