package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.Category;
import net.minecraft.item.ItemStack;

public record mV(Category category, String label, ItemStack icon) {
   private final Category a;
   private final String b;
   private final ItemStack c;

   private mV(Category category, String label, ItemStack icon) {
      this.a = category;
      this.b = label;
      this.c = icon;
   }
}
