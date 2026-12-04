package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.item.ItemPlacementContext;
import net.minecraft.util.math.BlockPos;

public final class NoGhostBlocksBridge {
   private static volatile NoGhostBlocksBridge.Owner owner;

   private NoGhostBlocksBridge() {
   }

   public static synchronized void install(NoGhostBlocksBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(NoGhostBlocksBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static boolean onBreak(BlockPos var0) {
      NoGhostBlocksBridge.Owner var1 = owner;
      return var1 != null && var1.takeBreak(var0);
   }

   public static boolean ghostPlacement(ItemPlacementContext var0) {
      NoGhostBlocksBridge.Owner var1 = owner;
      return var1 != null && var1.ghostPlacement(var0);
   }

   public interface Owner {
      boolean takeBreak(BlockPos var1);

      boolean ghostPlacement(ItemPlacementContext var1);
   }
}
