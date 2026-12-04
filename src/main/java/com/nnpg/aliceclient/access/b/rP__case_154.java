package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.Box;

public record rP(dL start, List<Box> added, double exteriorDistance) {
   private final dL a;
   private final List<Box> b;
   private final double c;

   private rP(dL start, List<Box> added, double exteriorDistance) {
      this.a = start;
      this.b = added;
      this.c = exteriorDistance;
   }
}
