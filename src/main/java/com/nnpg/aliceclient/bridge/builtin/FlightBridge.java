package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public final class FlightBridge {
   private static volatile FlightBridge.Owner owner;

   private FlightBridge() {
   }

   public static void install(FlightBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static void uninstall(FlightBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean noSneak() {
      FlightBridge.Owner var0 = owner;
      return var0 != null && var0.noSneak();
   }

   public static float offGroundSpeed(PlayerEntity var0) {
      FlightBridge.Owner var1 = owner;
      return var1 != null && var0 == MinecraftClient.getInstance().player ? var1.offGroundSpeed(var0.isSprinting()) : -1.0F;
   }

   public static boolean ignoresFluids(Entity var0) {
      return owner != null && var0 == MinecraftClient.getInstance().player;
   }

   public interface Owner {
      boolean noSneak();

      float offGroundSpeed(boolean var1);
   }
}
