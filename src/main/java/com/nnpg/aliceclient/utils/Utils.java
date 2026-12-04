package com.nnpg.aliceclient.utils;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;

public final class Utils {
   private Utils() {
   }

   public static void getEnchantments(ItemStack var0, Object2IntMap<RegistryEntry<Enchantment>> var1) {
      var1.clear();
      if (!var0.isEmpty()) {
         for (Entry var3 : enchantmentsOf(var0).getEnchantmentEntries()) {
            var1.put((RegistryEntry)var3.getKey(), var3.getIntValue());
         }
      }
   }

   public static int getEnchantmentLevel(ItemStack var0, RegistryKey<Enchantment> var1) {
      if (var0.isEmpty()) {
         return 0;
      }

      for (Entry var3 : enchantmentsOf(var0).getEnchantmentEntries()) {
         if (((RegistryEntry)var3.getKey()).matchesKey(var1)) {
            return var3.getIntValue();
         }
      }

      return 0;
   }

   public static int getEnchantmentLevel(Object2IntMap<RegistryEntry<Enchantment>> var0, RegistryKey<Enchantment> var1) {
      ObjectIterator var2 = Object2IntMaps.fastIterable(var0).iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (((RegistryEntry)var3.getKey()).matchesKey(var1)) {
            return var3.getIntValue();
         }
      }

      return 0;
   }

   public static boolean hasEnchantment(ItemStack var0, RegistryKey<Enchantment> var1) {
      return getEnchantmentLevel(var0, var1) > 0;
   }

   private static ItemEnchantmentsComponent enchantmentsOf(ItemStack var0) {
      return var0.isOf(Items.ENCHANTED_BOOK)
         ? (ItemEnchantmentsComponent)var0.getOrDefault(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)
         : var0.getEnchantments();
   }
}
