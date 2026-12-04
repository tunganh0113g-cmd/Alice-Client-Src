package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.BlockPos;

public record pg(String player, BlockPos pos, long time, List<String> slots) {
   private final String a;
   private final BlockPos b;
   private final long c;
   private final List<String> d;

   public pg(String player, BlockPos pos, long time, List<String> slots) {
      this.a = player;
      this.b = pos;
      this.c = time;
      this.d = slots;
   }
}
