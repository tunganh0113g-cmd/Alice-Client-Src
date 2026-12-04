package com.nnpg.aliceclient.bridge;

import java.util.function.ToIntFunction;
import net.minecraft.item.ItemStack;

public final class SmpItemBridge {
   private static volatile SmpItemBridge.Binding binding;

   private SmpItemBridge() {
   }

   public static synchronized void install(Object var0, ToIntFunction<ItemStack> var1) {
      if (var0 != null && var1 != null) {
         binding = new SmpItemBridge.Binding(var0, var1);
      }
   }

   public static synchronized void uninstall(Object var0) {
      if (binding != null && binding.owner == var0) {
         binding = null;
      }
   }

   public static String countLabel(ItemStack var0, String var1) {
      SmpItemBridge.Binding var2 = binding;
      if (var2 != null && var0 != null && !var0.isEmpty()) {
         int var3 = var2.counter.applyAsInt(var0);
         return var3 > 0 ? Integer.toString(Math.min(9999999, var3)) : var1;
      } else {
         return var1;
      }
   }

   private record Binding(Object owner, ToIntFunction<ItemStack> counter) {
   }
}
