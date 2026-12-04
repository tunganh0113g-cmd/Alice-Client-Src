package com.nnpg.aliceclient.bridge.builtin;

import net.minecraft.item.ItemStack;

public final class ItemReplacementBridge {
   private static volatile ItemReplacementBridge.Owner owner;

   private ItemReplacementBridge() {
   }

   public static synchronized void install(ItemReplacementBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(ItemReplacementBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static ItemStack shown(ItemStack var0) {
      ItemReplacementBridge.Owner var1 = owner;
      return var1 == null ? var0 : var1.replace(var0);
   }

   public interface Owner {
      ItemStack replace(ItemStack var1);
   }
}
