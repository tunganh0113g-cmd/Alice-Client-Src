package com.nnpg.aliceclient.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.GameMode;

public final class EntityUtils {
   private EntityUtils() {
   }

   public static GameMode getGameMode(PlayerEntity var0) {
      if (var0 == null) {
         return null;
      } else {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.getNetworkHandler() != null) {
            PlayerListEntry var2 = var1.getNetworkHandler().getPlayerListEntry(var0.getUuid());
            return var2 == null ? null : var2.getGameMode();
         } else {
            return null;
         }
      }
   }
}
