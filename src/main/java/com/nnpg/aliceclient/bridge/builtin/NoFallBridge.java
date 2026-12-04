package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.entity.Entity;

public final class NoFallBridge {
   private static volatile NoFallBridge.Owner owner;

   private NoFallBridge() {
   }

   public static void install(NoFallBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static void uninstall(NoFallBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean cancelsBounce(Entity var0) {
      NoFallBridge.Owner var1 = owner;
      return var1 != null && var1.cancelsBounce(var0);
   }

   public interface Owner {
      boolean cancelsBounce(Entity var1);
   }
}
