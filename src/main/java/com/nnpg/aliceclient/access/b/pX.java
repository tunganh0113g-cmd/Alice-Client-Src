package com.nnpg.aliceclient.access.b;

import java.util.Map;
import net.minecraft.item.Item;

public record pX(
   boolean available,
   int layerY,
   int missingCount,
   int totalCount,
   Map<Item, Integer> missingAll,
   Map<Item, Integer> missingLayer,
   Map<Item, Integer> doneAll,
   Map<Item, Integer> doneLayer
) {
   private final boolean a;
   private final int b;
   private final int c;
   private final int d;
   private final Map<Item, Integer> e;
   private final Map<Item, Integer> f;
   private final Map<Item, Integer> g;
   private final Map<Item, Integer> h;

   public pX(
      boolean available,
      int layerY,
      int missingCount,
      int totalCount,
      Map<Item, Integer> missingAll,
      Map<Item, Integer> missingLayer,
      Map<Item, Integer> doneAll,
      Map<Item, Integer> doneLayer
   ) {
      this.a = available;
      this.b = layerY;
      this.c = missingCount;
      this.d = totalCount;
      this.e = missingAll;
      this.f = missingLayer;
      this.g = doneAll;
      this.h = doneLayer;
   }
}
