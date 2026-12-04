package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public record dw(BlockPos support, List<Box> boxes) {
   private final BlockPos a;
   private final List<Box> b;

   private dw(BlockPos support, List<Box> boxes) {
      this.a = support;
      this.b = boxes;
   }
}
