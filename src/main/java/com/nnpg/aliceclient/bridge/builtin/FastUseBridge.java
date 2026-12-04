package com.nnpg.aliceclient.bridge.builtin;

import com.nnpg.aliceclient.mixins.builtin.FastUseMinecraftClientMixin;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;

public final class FastUseBridge {
   public static final int NO_WRITE = -1;
   private static volatile FastUseBridge.Owner owner;

   private FastUseBridge() {
   }

   public static synchronized void install(FastUseBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static synchronized void uninstall(FastUseBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static void onHandItem(MinecraftClient var0, ItemStack var1) {
      FastUseBridge.Owner var2 = owner;
      if (var2 != null) {
         int var3 = var2.cooldownToWrite(var1);
         if (var3 != -1) {
            ((FastUseMinecraftClientMixin)var0).aliceclient$setItemUseCooldown(var3);
         }
      }
   }

   public interface Owner {
      int cooldownToWrite(ItemStack var1);
   }
}
