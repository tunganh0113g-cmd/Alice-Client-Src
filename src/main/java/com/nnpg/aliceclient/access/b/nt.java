package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record nt(long serial, long atMillis, BlockPos start, boolean reached, cW stop, int expanded, boolean healthLimited) {
   private final long a;
   private final long b;
   private final BlockPos c;
   private final boolean d;
   private final cW e;
   private final int f;
   private final boolean g;

   public nt(long serial, long atMillis, BlockPos start, boolean reached, cW stop, int expanded, boolean healthLimited) {
      this.a = serial;
      this.b = atMillis;
      this.c = start;
      this.d = reached;
      this.e = stop;
      this.f = expanded;
      this.g = healthLimited;
   }
}
