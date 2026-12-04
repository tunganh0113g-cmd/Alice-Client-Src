package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;

public final class PacketEvent {
   private PacketEvent() {
   }

   public static final class Receive extends Cancellable {
      public final Packet<?> packet;
      public final ClientConnection connection;

      public Receive(Packet<?> var1, ClientConnection var2) {
         this.packet = var1;
         this.connection = var2;
      }
   }

   public static final class Send extends Cancellable {
      public final Packet<?> packet;
      public final ClientConnection connection;

      public Send(Packet<?> var1, ClientConnection var2) {
         this.packet = var1;
         this.connection = var2;
      }

      public void sendSilently(Packet<?> var1) {
         this.connection.send(var1, null, true);
      }
   }

   public static final class Sent {
      public final Packet<?> packet;
      public final ClientConnection connection;

      public Sent(Packet<?> var1, ClientConnection var2) {
         this.packet = var1;
         this.connection = var2;
      }

      public void sendSilently(Packet<?> var1) {
         this.connection.send(var1, null, true);
      }
   }
}
