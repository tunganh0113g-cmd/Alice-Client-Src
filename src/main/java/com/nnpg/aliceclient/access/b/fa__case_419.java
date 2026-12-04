package com.nnpg.aliceclient.access.b;

import java.util.Map;
import net.minecraft.item.Item;

public record fa(Map<Item, Integer> items, int layerY) {
   private final Map<Item, Integer> a;
   private final int b;

   public fa(Map<Item, Integer> items, int layerY) {
      this.a = items;
      this.b = layerY;
   }
}
