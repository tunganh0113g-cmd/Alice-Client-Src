package com.nnpg.aliceclient.core.module;

import java.util.Objects;
import net.minecraft.item.ItemStack;
public final class Category {
   public final String name;
   private final ItemStack icon;
public Category(String var1) {
      this(var1, null);
   }

   public Category(String var1, ItemStack var2) {
      this.name = Objects.requireNonNull(var1, "name");
      if (var1.isBlank()) {
         throw new IllegalArgumentException("Category name must not be blank");
      }

      this.icon = var2;
   }

   public ItemStack getIcon() {
      return this.icon;
   }

   @Override
   public String toString() {
      return this.name;
   }

}
