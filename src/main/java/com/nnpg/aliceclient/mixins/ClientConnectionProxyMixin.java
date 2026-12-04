package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.core.proxy.ProxyHandlers;
import io.netty.channel.ChannelPipeline;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.handler.PacketSizeLogger;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public abstract class ClientConnectionProxyMixin {
   @Inject(method = "addHandlers(Lio/netty/channel/ChannelPipeline;Lnet/minecraft/network/NetworkSide;ZLnet/minecraft/network/handler/PacketSizeLogger;)V", at = @At("RETURN"))
   private static void aliceclient$addProxyHandler(
      ChannelPipeline pipeline, NetworkSide side, boolean local, @Nullable PacketSizeLogger packetSizeLogger, CallbackInfo ci
   ) {
      if (side == NetworkSide.CLIENTBOUND && !local) {
         ProxyHandlers.installIfEnabled(pipeline);
      }
   }
}
