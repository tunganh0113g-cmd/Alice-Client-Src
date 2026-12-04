package com.nnpg.aliceclient.access.b;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public record kW(md placement, String name, Object container, rT bounds, vY transform, cP<BlockState> source) {
   private final md a;
   private final String b;
   private final Object c;
   private final rT d;
   private final vY e;
   private final cP<BlockState> f;

   private kW(md placement, String name, Object container, rT bounds, vY transform, cP<BlockState> source) {
      this.a = placement;
      this.b = name;
      this.c = container;
      this.d = bounds;
      this.e = transform;
      this.f = source;
   }

   public BlockState a(BlockPos var1) throws ReflectiveOperationException {
      return this.f.get(this.e.b(var1.getX(), var1.getZ()), var1.getY() - this.e.d().getY(), this.e.c(var1.getX(), var1.getZ()));
   }

   public md b() {
      return this.a;
   }

   public String c() {
      return this.b;
   }

   public Object d() {
      return this.c;
   }

   public rT e() {
      return this.d;
   }

   public vY f() {
      return this.e;
   }

   public cP<BlockState> g() {
      return this.f;
   }
}
