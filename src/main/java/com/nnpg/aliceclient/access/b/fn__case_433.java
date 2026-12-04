package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.BlockPos;

public record fn<S>(
   List<BlockPos> cells,
   int lowestY,
   int missingCount,
   boolean discoveryComplete,
   boolean complete,
   BlockPos unloadedTarget,
   sA<S> waitingCell,
   int deferredCount,
   sA<S> deferredCell,
   List<BlockPos> deferredCells,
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
   private final sA<S> g;
   private final int h;
   private final sA<S> i;
   private final List<BlockPos> j;
   private final boolean k;
   private final int l;
   private final boolean m;
   private final int n;

   public fn(
      List<BlockPos> var1,
      int var2,
      int var3,
      boolean var4,
      boolean var5,
      BlockPos var6,
      sA<S> var7,
      int var8,
      sA<S> var9,
      List<BlockPos> var10,
      boolean var11,
      int var12,
      boolean var13
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, 0);
   }

   public fn(
      List<BlockPos> var1,
      int var2,
      int var3,
      boolean var4,
      boolean var5,
      BlockPos var6,
      sA<S> var7,
      int var8,
      sA<S> var9,
      List<BlockPos> var10,
      boolean var11,
      int var12
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, (boolean)(0));
   }

   public fn(
      List<BlockPos> var1, int var2, int var3, boolean var4, boolean var5, BlockPos var6, sA<S> var7, int var8, sA<S> var9, List<BlockPos> var10, boolean var11
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, 0);
   }

   public fn(List<BlockPos> var1, int var2, int var3, boolean var4, boolean var5, BlockPos var6, sA<S> var7) {
      this(var1, var2, var3, var4, var5, var6, var7, 0, null, List.of(), (boolean)((int)1983367540L ^ true));
   }

   public fn(List<BlockPos> var1, int var2, int var3, boolean var4, boolean var5, BlockPos var6, sA<S> var7, int var8, sA<S> var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, List.of(), (boolean)((int)-2029768035L ^ true));
   }

   public fn(
      List<BlockPos> cells,
      int lowestY,
      int missingCount,
      boolean discoveryComplete,
      boolean complete,
      BlockPos unloadedTarget,
      sA<S> waitingCell,
      int deferredCount,
      sA<S> deferredCell,
      List<BlockPos> deferredCells,
      boolean fluidPhase,
      int itemShortCount,
      boolean redstonePhase,
      int containShortCount
   ) {
      this.a = cells;
      this.b = lowestY;
      this.c = missingCount;
      this.d = discoveryComplete;
      this.e = complete;
      this.f = unloadedTarget;
      this.g = waitingCell;
      this.h = deferredCount;
      this.i = deferredCell;
      this.j = deferredCells;
      this.k = fluidPhase;
      this.l = itemShortCount;
      this.m = redstonePhase;
      this.n = containShortCount;
   }
}
