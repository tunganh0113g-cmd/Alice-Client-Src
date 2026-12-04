package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public record qA(BlockPos goal, Vec3d feet) {
   private final BlockPos a;
   private final Vec3d b;

   private qA(BlockPos goal, Vec3d feet) {
      this.a = goal;
      this.b = feet;
   }
}
