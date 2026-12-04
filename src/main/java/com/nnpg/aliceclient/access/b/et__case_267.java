package com.nnpg.aliceclient.access.b;

import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public record et(
   List<BlockPos> cells,
   int lowestMissingY,
   int missingCount,
   boolean discoveryComplete,
   boolean complete,
   BlockPos unloadedTarget,
   boolean available,
   long revision,
   sA<BlockState> waitingCell,
   int deferredCount,
   sA<BlockState> deferredCell,
   List<BlockPos> deferredCells,
   Map<BlockState, Integer> missingMaterialStates,
   boolean materialCensusComplete,
   int materialLayerY,
   boolean fluidPhase,
   int itemShortCount,
   boolean redstonePhase,
   int containShortCount
) {
   private final List<BlockPos> a;
   private final int b;
   private final int c;
   private final boolean d;
   private final boolean e;
   private final BlockPos f;
   private final boolean g;
   private final long h;
   private final sA<BlockState> i;
   private final int j;
   private final sA<BlockState> k;
   private final List<BlockPos> l;
   private final Map<BlockState, Integer> m;
   private final boolean n;
   private final int o;
   private final boolean p;
   private final int q;
   private final boolean r;
   private final int s;

   public et(
      List<BlockPos> var1,
      int var2,
      int var3,
      boolean var4,
      boolean var5,
      BlockPos var6,
      boolean var7,
      long var8,
      sA<BlockState> var10,
      int var11,
      sA<BlockState> var12,
      List<BlockPos> var13,
      Map<BlockState, Integer> var14,
      boolean var15,
      int var16,
      boolean var17,
      int var18,
      boolean var19
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, 0);
   }

   public et(
      List<BlockPos> var1,
      int var2,
      int var3,
      boolean var4,
      boolean var5,
      BlockPos var6,
      boolean var7,
      long var8,
      sA<BlockState> var10,
      int var11,
      sA<BlockState> var12,
      List<BlockPos> var13,
      Map<BlockState, Integer> var14,
      boolean var15,
      int var16,
      boolean var17,
      int var18
   ) {
      this(
         var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var14, var15, var16, var17, var18, (boolean)(0)
      );
   }

   public et(List<BlockPos> var1, int var2, int var3, boolean var4, boolean var5, BlockPos var6, boolean var7, long var8, sA<BlockState> var10) {
      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var10,
         0,
         null,
         List.of(),
         Map.of(),
         (boolean)(0),
         Integer.MAX_VALUE,
         (boolean)(0)
      );
   }

   public et(
      List<BlockPos> var1,
      int var2,
      int var3,
      boolean var4,
      boolean var5,
      BlockPos var6,
      boolean var7,
      long var8,
      sA<BlockState> var10,
      int var11,
      sA<BlockState> var12,
      List<BlockPos> var13,
      Map<BlockState, Integer> var14,
      boolean var15,
      int var16,
      boolean var17
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var14, var15, var16, var17, 0);
   }

   public et(
      List<BlockPos> cells,
      int lowestMissingY,
      int missingCount,
      boolean discoveryComplete,
      boolean complete,
      BlockPos unloadedTarget,
      boolean available,
      long revision,
      sA<BlockState> waitingCell,
      int deferredCount,
      sA<BlockState> deferredCell,
      List<BlockPos> deferredCells,
      Map<BlockState, Integer> missingMaterialStates,
      boolean materialCensusComplete,
      int materialLayerY,
      boolean fluidPhase,
      int itemShortCount,
      boolean redstonePhase,
      int containShortCount
   ) {
      this.a = cells;
      this.b = lowestMissingY;
      this.c = missingCount;
      this.d = discoveryComplete;
      this.e = complete;
      this.f = unloadedTarget;
      this.g = available;
      this.h = revision;
      this.i = waitingCell;
      this.j = deferredCount;
      this.k = deferredCell;
      this.l = deferredCells;
      this.m = missingMaterialStates;
      this.n = materialCensusComplete;
      this.o = materialLayerY;
      this.p = fluidPhase;
      this.q = itemShortCount;
      this.r = redstonePhase;
      this.s = containShortCount;
   }
}
