package com.nnpg.aliceclient.bridge.builtin;

public final class BlockSelectionBridge {
   private static volatile BlockSelectionBridge.Owner owner;

   private BlockSelectionBridge() {
   }

   public static synchronized void install(BlockSelectionBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(BlockSelectionBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean cancelsVanillaOutline() {
      BlockSelectionBridge.Owner var0 = owner;
      return var0 != null && var0.isActive();
   }

   public interface Owner {
      boolean isActive();
   }
}
