package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.Box;

public record ii(List<Box> support, List<Box> obstacles) {
   private final List<Box> a;
   private final List<Box> b;

   public ii(List<Box> support, List<Box> obstacles) {
      this.a = support;
      this.b = obstacles;
   }
}
