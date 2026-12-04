package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import io.netty.channel.ChannelFutureListener;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public abstract class ClientConnectionMixin {
   @Shadow
   public abstract NetworkSide getSide();

   private boolean aliceclient$isClient() {
      return this.getSide() == NetworkSide.CLIENTBOUND;
   }

   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onSend(Packet<?> packet, @Nullable ChannelFutureListener listener, CallbackInfo ci) {
      if (this.aliceclient$isClient()) {
         if (AliceClient.EVENT_BUS.post(new PacketEvent.Send(packet, (ClientConnection)this)).isCancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;)V", at = @At("TAIL"))
   private void aliceclient$onSent(Packet<?> packet, @Nullable ChannelFutureListener listener, CallbackInfo ci) {
      if (this.aliceclient$isClient()) {
         AliceClient.EVENT_BUS.post(new PacketEvent.Sent(packet, (ClientConnection)this));
      }
   }

   @WrapOperation(
      method = "channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/packet/Packet;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/ClientConnection;handlePacket(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;)V")
   )
   private void aliceclient$onReceive(Packet<?> packet, PacketListener listener, Operation<Void> original) {
      if (!this.aliceclient$isClient()) {
         original.call(new Object[]{packet, listener});
      } else {
         ClientConnection connection = (ClientConnection)this;
         if (packet instanceof BundleS2CPacket bundle) {
            List<Packet<? super ClientPlayPacketListener>> kept = new ArrayList<>();
            boolean dropped = false;

            for (Packet<? super ClientPlayPacketListener> inner : bundle.getPackets()) {
               if (AliceClient.EVENT_BUS.post(new PacketEvent.Receive(inner, connection)).isCancelled()) {
                  dropped = true;
               } else {
                  kept.add(inner);
               }
            }

            original.call(new Object[]{dropped ? new BundleS2CPacket(kept) : packet, listener});
         } else {
            if (!AliceClient.EVENT_BUS.post(new PacketEvent.Receive(packet, connection)).isCancelled()) {
               original.call(new Object[]{packet, listener});
            }
         }
      }
   }
}
