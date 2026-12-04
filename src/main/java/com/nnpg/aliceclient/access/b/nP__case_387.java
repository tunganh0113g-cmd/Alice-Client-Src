package com.nnpg.aliceclient.access.b;

import net.minecraft.item.Item;

public record nP(Item item, int needed, int done, boolean unknown, Item fluidItem, int fluidNeeded) {
   private final Item a;
   private final int b;
   private final int c;
   private final boolean d;
   private final Item e;
   private final int f;

   private nP(Item item, int needed, int done, boolean unknown, Item fluidItem, int fluidNeeded) {
      this.a = item;
      this.b = needed;
      this.c = done;
      this.d = unknown;
      this.e = fluidItem;
      this.f = fluidNeeded;
   }
}
