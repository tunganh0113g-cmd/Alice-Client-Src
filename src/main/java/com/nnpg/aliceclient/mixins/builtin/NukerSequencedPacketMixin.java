package com.nnpg.aliceclient.mixins.builtin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
public interface NukerSequencedPacketMixin {
   @Invoker("sendSequencedPacket")
   void aliceclient$nukerSendSequenced(ClientWorld var1, SequencedPacketCreator var2);
}
