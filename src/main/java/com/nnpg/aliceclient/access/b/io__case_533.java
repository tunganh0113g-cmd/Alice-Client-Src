package com.nnpg.aliceclient.access.b;

import java.util.Map;
import net.minecraft.util.math.BlockPos;

public record io(String player, BlockPos pos, BlockPos target, long time, Map<String, Integer> carried) {
   private final String a;
   private final BlockPos b;
   private final BlockPos c;
   private final long d;
   private final Map<String, Integer> e;

   public io(String var1, BlockPos var2, BlockPos var3, long var4) {
      this(var1, var2, var3, var4, Map.of());
   }

   public io(String player, BlockPos pos, BlockPos target, long time, Map<String, Integer> carried) {
      this.a = player;
      this.b = pos;
      this.c = target;
      this.d = time;
      this.e = carried;
   }
}
