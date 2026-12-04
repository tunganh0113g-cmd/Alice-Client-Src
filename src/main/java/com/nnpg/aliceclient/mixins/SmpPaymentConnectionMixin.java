package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpPaymentBridge;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public abstract class SmpPaymentConnectionMixin {
   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$blockPaymentPacket(Packet<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo ci) {
      String content = switch (packet) {
         case ChatCommandSignedC2SPacket command -> command.command();
         case CommandExecutionC2SPacket command -> command.command();
         case ChatMessageC2SPacket message -> message.chatMessage();
         default -> null;
      };
      if (SmpPaymentBridge.blocks(content)) {
         ci.cancel();
      }
   }
}
