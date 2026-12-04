package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public record bE(BlockPos goal, Vec3d feet, boolean creep) {
   private final BlockPos a;
   private final Vec3d b;
   private final boolean c;

   public bE(BlockPos goal, Vec3d feet, boolean creep) {
      this.a = goal;
      this.b = feet;
      this.c = creep;
   }
}
