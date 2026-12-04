package com.nnpg.aliceclient.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;

public final class PlayerUtils {
   private PlayerUtils() {
   }

   public static int getPing() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.player != null) {
         ClientPlayNetworkHandler var1 = var0.getNetworkHandler();
         if (var1 == null) {
            return 0;
         }

         PlayerListEntry var2 = var1.getPlayerListEntry(var0.player.getUuid());
         return var2 == null ? 0 : var2.getLatency();
      } else {
         return 0;
      }
   }
}
