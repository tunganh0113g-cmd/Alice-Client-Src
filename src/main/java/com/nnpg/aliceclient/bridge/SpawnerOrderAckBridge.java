package com.nnpg.aliceclient.bridge;

import java.util.function.BiConsumer;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;

public final class SpawnerOrderAckBridge {
   private static Object owner;
   private static BiConsumer<ClientPlayNetworkHandler, CloseScreenS2CPacket> listener;

   private SpawnerOrderAckBridge() {
   }

   public static void install(Object var0, BiConsumer<ClientPlayNetworkHandler, CloseScreenS2CPacket> var1) {
      owner = var0;
      listener = var1;
   }

   public static void remove(Object var0) {
      if (owner == var0) {
         owner = null;
         listener = null;
      }
   }

   public static void closed(ClientPlayNetworkHandler var0, CloseScreenS2CPacket var1) {
      BiConsumer var2 = listener;
      if (var2 != null) {
         var2.accept(var0, var1);
      }
   }
}
