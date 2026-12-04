package com.nnpg.aliceclient.access.b;

import net.minecraft.util.math.BlockPos;

public record tC(BlockPos from, BlockPos to, b kind) {
   private final BlockPos a;
   private final BlockPos b;
   private final b c;

   public tC(BlockPos from, BlockPos to, b kind) {
      this.a = from;
      this.b = to;
      this.c = kind;
   }

   public static tC a(sv var0) {
      return new tC(var0.a(), var0.b(), var0.c());
   }

   public BlockPos b() {
      return this.a;
   }

   public BlockPos c() {
      return this.b;
   }

   public b d() {
      return this.c;
   }
}
