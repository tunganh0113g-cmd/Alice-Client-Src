package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.Direction;

public record ra(Direction direction, double distSq) {
   private final Direction a;
   private final double b;

   private ra(Direction direction, double distSq) {
      this.a = direction;
      this.b = distSq;
   }
}
