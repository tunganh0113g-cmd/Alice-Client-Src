package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoSlowBridge;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(PlayerInteractEntityC2SPacket.class)
public abstract class NoSlowPlayerInteractEntityC2SPacketMixin {
   @ModifyVariable(method = "<init>(IZLnet/minecraft/network/packet/c2s/play/PlayerInteractEntityC2SPacket$InteractTypeHandler;)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private static boolean aliceclient$airStrictSneak(boolean playerSneaking) {
      return NoSlowBridge.forceInteractSneak(playerSneaking);
   }
}
