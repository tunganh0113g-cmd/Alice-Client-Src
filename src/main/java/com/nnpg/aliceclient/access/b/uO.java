package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public record uO(cC source, bJ geometry, L cache) implements cC {
   private final cC a;
   private final bJ b;
   private final L c;

   private uO(cC source, bJ geometry, L cache) {
      this.a = source;
      this.b = geometry;
      this.c = cache;
   }

   @Override
   public boolean loaded(BlockPos var1) {
      return this.a.loaded(var1);
   }

   @Override
   public boolean support(BlockPos var1) {
      return this.a.support(var1);
   }

   @Override
   public VoxelShape outline(BlockPos var1) {
      return this.c.a.computeIfAbsent(var1.toImmutable(), this.a::outline);
   }

   @Override
   public List<Box> outlineBoxes(BlockPos var1) {
      return this.c.b.computeIfAbsent(var1.toImmutable(), var1x -> this.outline(var1x).getBoundingBoxes());
   }

   @Override
   public boolean hasPlacementFace(BlockPos var1, Direction var2, Vec3d var3, double var4) {
      return this.c.c.computeIfAbsent(new li(var1.toImmutable(), var2, var3, var4), var6 -> kq.x(this, var1, var2, var3, var4));
   }

   @Override
   public boolean blocksTarget(BlockPos var1, Box var2) {
      return this.a.blocksTarget(var1, var2);
   }

   @Override
   public boolean allowsSupport(BlockPos var1, BlockPos var2, BlockPos var3) {
      return this.a.allowsSupport(var1, var2, var3);
   }

   @Override
   public boolean allowsPlacementHit(BlockPos var1, Vec3d var2, Vec3d var3) {
      return this.a.allowsPlacementHit(var1, var2, var3);
   }

   @Override
   public BlockHitResult raycast(Vec3d var1, Vec3d var2) {
      return this.a.raycast(var1, var2);
   }

   @Override
   public boolean hopper(BlockPos var1) {
      return this.a.hopper(var1);
   }

   @Override
   public bJ geometry() {
      return this.b;
   }

   public L b() {
      return this.c;
   }
}
